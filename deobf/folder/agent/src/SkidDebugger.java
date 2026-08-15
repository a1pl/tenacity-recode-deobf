import com.sun.jdi.Bootstrap;
import com.sun.jdi.IntegerValue;
import com.sun.jdi.Location;
import com.sun.jdi.Method;
import com.sun.jdi.ReferenceType;
import com.sun.jdi.StackFrame;
import com.sun.jdi.StringReference;
import com.sun.jdi.ThreadReference;
import com.sun.jdi.Value;
import com.sun.jdi.VirtualMachine;
import com.sun.jdi.VirtualMachineManager;
import com.sun.jdi.connect.Connector;
import com.sun.jdi.connect.LaunchingConnector;
import com.sun.jdi.event.BreakpointEvent;
import com.sun.jdi.event.ClassPrepareEvent;
import com.sun.jdi.event.Event;
import com.sun.jdi.event.EventQueue;
import com.sun.jdi.event.EventSet;
import com.sun.jdi.event.MethodExitEvent;
import com.sun.jdi.event.VMDeathEvent;
import com.sun.jdi.event.VMDisconnectEvent;
import com.sun.jdi.request.BreakpointRequest;
import com.sun.jdi.request.ClassPrepareRequest;
import com.sun.jdi.request.EventRequest;
import com.sun.jdi.request.MethodExitRequest;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.Manifest;

/**
 * Runtime deobfuscation via JDI - no bytecode modification, no javaagent.
 *
 * Skidfuscator's injected string decryptors and BitwiseHashTransformer's
 * predicate helper are ordinary static methods once loaded. JDI can hook a
 * method's entry and exit directly off the live stack frame - arguments via
 * getArgumentValues(), the return value via MethodExitEvent.returnValue() -
 * which sidesteps every question this toolkit's static passes have to answer
 * carefully (which XOR is the encryption site, where the predicate expression
 * ends, whether the guard hasher is invertible at all). The JVM already
 * evaluates all of that on every real run; this just reads the answer off
 * the frame instead of re-deriving it from bytecode.
 *
 * Candidate methods are found by statically pre-scanning the jar with the
 * SAME fingerprints SkidStatic already uses (SkidStatic.matchesBitwiseHelper,
 * the decryptor descriptor set) - so a class only gets instrumented if it
 * actually contains something worth watching, keeping JDI's per-event
 * overhead low even though it's launching and single-stepping nothing.
 *
 * IPC: one JSON object per line on stdout - trivial for the companion Python
 * script (debug/skid_debug.py) to consume, and trivial to consume from
 * anything else that can read a pipe. The target's own stdout/stderr are
 * redirected to OUR stderr (prefixed) so they never interleave with the
 * JSON-lines protocol on stdout.
 *
 * Usage:
 *   java -cp skid-agent.jar SkidDebugger <target.jar> [mainClass] [-- args...]
 *
 * This RUNS the target program (under debugger control, but it executes
 * normally otherwise). Only point this at something you have the right to run.
 */
public final class SkidDebugger {

    private SkidDebugger() {}

    static final Set<String> DECRYPTOR_DESCS = new HashSet<>(java.util.Arrays.asList(
            "([BI)Ljava/lang/String;",
            "([B[BI)Ljava/lang/String;"
    ));

    enum Kind { STRING_DECRYPTOR, BITWISE_PREDICATE }

    static final class Target {
        final String owner, name, desc;
        final Kind kind;
        Target(String owner, String name, String desc, Kind kind) {
            this.owner = owner; this.name = name; this.desc = desc; this.kind = kind;
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("usage: SkidDebugger <target.jar> [mainClass] [-- args...]");
            System.exit(2);
        }
        Path jarPath = Paths.get(args[0]);

        String mainClass = null;
        List<String> progArgs = new ArrayList<>();
        int i = 1;
        if (i < args.length && !args[i].equals("--")) {
            mainClass = args[i++];
        }
        if (i < args.length && args[i].equals("--")) i++;
        for (; i < args.length; i++) progArgs.add(args[i]);

        if (mainClass == null) mainClass = mainClassFromManifest(jarPath);
        if (mainClass == null) {
            System.err.println("[!] no Main-Class in manifest and none given on the command line");
            System.exit(2);
        }

        Map<String, List<Target>> byClass = prescan(jarPath);
        int total = byClass.values().stream().mapToInt(List::size).sum();
        System.err.println("[*] prescanned " + jarPath.getFileName() + ": " + total
                + " candidate method(s) across " + byClass.size() + " class(es)");

        VirtualMachine vm = launch(jarPath, mainClass, progArgs);
        pump(vm.process().getInputStream(), "[out] ");
        pump(vm.process().getErrorStream(), "[err] ");

        PrintStream ipc = System.out;

        ClassPrepareRequest cpr = vm.eventRequestManager().createClassPrepareRequest();
        cpr.enable();
        vm.resume();

        Map<Method, Target> hooked = new HashMap<>();
        Set<ReferenceType> exitHookedTypes = new HashSet<>();

        EventQueue queue = vm.eventQueue();
        boolean running = true;
        while (running) {
            EventSet set;
            try {
                set = queue.remove();
            } catch (InterruptedException e) {
                continue;
            }

            for (Event event : set) {
                if (event instanceof ClassPrepareEvent) {
                    onClassPrepare(vm, (ClassPrepareEvent) event, byClass, hooked, exitHookedTypes);
                } else if (event instanceof MethodExitEvent) {
                    onMethodExit((MethodExitEvent) event, hooked, ipc);
                } else if (event instanceof BreakpointEvent) {
                    onBreakpoint((BreakpointEvent) event, hooked, ipc);
                } else if (event instanceof VMDeathEvent || event instanceof VMDisconnectEvent) {
                    running = false;
                }
            }
            if (running) set.resume();
        }

        int code = vm.process().waitFor();
        ipc.println("{\"type\":\"exit\",\"code\":" + code + "}");
        ipc.flush();
    }

    static void onClassPrepare(VirtualMachine vm, ClassPrepareEvent event, Map<String, List<Target>> byClass,
                               Map<Method, Target> hooked, Set<ReferenceType> exitHookedTypes) {
        ReferenceType refType = event.referenceType();
        String internalName = refType.name().replace('.', '/');
        List<Target> wanted = byClass.get(internalName);
        if (wanted == null || wanted.isEmpty()) return;

        boolean needsExitHook = false;
        for (Target t : wanted) {
            List<Method> methods = refType.methodsByName(t.name, t.desc);
            if (methods.isEmpty()) continue; // renamed/stripped between scan and load - skip quietly
            Method m = methods.get(0);
            hooked.put(m, t);

            if (t.kind == Kind.STRING_DECRYPTOR) {
                needsExitHook = true;
            } else {
                Location entry = m.location();
                if (entry == null) continue;
                BreakpointRequest bp = vm.eventRequestManager().createBreakpointRequest(entry);
                bp.setSuspendPolicy(EventRequest.SUSPEND_EVENT_THREAD);
                bp.enable();
            }
        }

        if (needsExitHook && exitHookedTypes.add(refType)) {
            MethodExitRequest mer = vm.eventRequestManager().createMethodExitRequest();
            mer.addClassFilter(refType);
            mer.setSuspendPolicy(EventRequest.SUSPEND_EVENT_THREAD);
            mer.enable();
        }
    }

    static void onMethodExit(MethodExitEvent event, Map<Method, Target> hooked, PrintStream ipc) {
        Target t = hooked.get(event.method());
        if (t == null || t.kind != Kind.STRING_DECRYPTOR) return;

        Value ret = event.returnValue();
        String plain = (ret instanceof StringReference) ? ((StringReference) ret).value() : null;
        if (plain == null) return;

        String[] caller = callerLocation(event.thread());
        ipc.println("{\"type\":\"string\",\"owner\":\"" + jsonEscape(t.owner)
                + "\",\"method\":\"" + jsonEscape(t.name)
                + "\",\"desc\":\"" + jsonEscape(t.desc)
                + "\",\"value\":\"" + jsonEscape(plain)
                + "\",\"caller\":\"" + jsonEscape(caller[0])
                + "\",\"callerBci\":" + caller[1] + "}");
        ipc.flush();
    }

    static void onBreakpoint(BreakpointEvent event, Map<Method, Target> hooked, PrintStream ipc) {
        Target t = hooked.get(event.location().method());
        if (t == null || t.kind != Kind.BITWISE_PREDICATE) return;

        try {
            StackFrame frame = event.thread().frame(0);
            List<Value> args = frame.getArgumentValues();
            if (args.isEmpty() || !(args.get(0) instanceof IntegerValue)) return;
            int predicate = ((IntegerValue) args.get(0)).value();

            String[] caller = callerLocation(event.thread());
            ipc.println("{\"type\":\"predicate\",\"owner\":\"" + jsonEscape(t.owner)
                    + "\",\"method\":\"" + jsonEscape(t.name)
                    + "\",\"desc\":\"" + jsonEscape(t.desc)
                    + "\",\"value\":" + predicate
                    + ",\"caller\":\"" + jsonEscape(caller[0])
                    + "\",\"callerBci\":" + caller[1] + "}");
            ipc.flush();
        } catch (Exception ignored) {
            // Frame gone / thread raced ahead - drop this one sample rather than crash the session.
        }
    }

    /** [declaringClass.method+desc, bytecode-index] of whoever called the hooked method, or ["?", -1]. */
    static String[] callerLocation(ThreadReference thread) {
        try {
            if (thread.frameCount() < 2) return new String[]{"?", "-1"};
            StackFrame caller = thread.frame(1);
            Location loc = caller.location();
            String id = loc.declaringType().name().replace('.', '/') + "." + loc.method().name() + loc.method().signature();
            return new String[]{id, String.valueOf(loc.codeIndex())};
        } catch (Exception e) {
            return new String[]{"?", "-1"};
        }
    }

    static String jsonEscape(String s) {
        StringBuilder sb = new StringBuilder(s.length() + 8);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
                    else sb.append(c);
            }
        }
        return sb.toString();
    }

    static VirtualMachine launch(Path jarPath, String mainClass, List<String> progArgs) throws Exception {
        VirtualMachineManager vmm = Bootstrap.virtualMachineManager();
        LaunchingConnector connector = vmm.defaultConnector();
        Map<String, Connector.Argument> cargs = connector.defaultArguments();

        StringBuilder main = new StringBuilder(mainClass);
        for (String a : progArgs) main.append(' ').append(a); // classic connector has no arg quoting - avoid spaces in args
        cargs.get("main").setValue(main.toString());
        cargs.get("options").setValue("-cp " + jarPath.toAbsolutePath());
        cargs.get("suspend").setValue("true");

        return connector.launch(cargs);
    }

    static void pump(InputStream in, String prefix) {
        Thread t = new Thread(() -> {
            try (BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                String line;
                while ((line = r.readLine()) != null) {
                    System.err.println(prefix + line);
                }
            } catch (IOException ignored) {
            }
        }, "pump-" + prefix.trim());
        t.setDaemon(true);
        t.start();
    }

    static String mainClassFromManifest(Path jarPath) throws IOException {
        try (JarFile jar = new JarFile(jarPath.toFile())) {
            Manifest mf = jar.getManifest();
            if (mf == null) return null;
            return mf.getMainAttributes().getValue("Main-Class");
        }
    }

    /** Reuses SkidStatic's proven, zero-execution fingerprints to decide what to hook. */
    static Map<String, List<Target>> prescan(Path jarPath) throws IOException {
        Map<String, List<Target>> result = new HashMap<>();
        try (JarFile jar = new JarFile(jarPath.toFile())) {
            Enumeration<JarEntry> entries = jar.entries();
            while (entries.hasMoreElements()) {
                JarEntry entry = entries.nextElement();
                if (!entry.getName().endsWith(".class")) continue;

                ClassNode cn = new ClassNode();
                try {
                    new ClassReader(SkidStatic.readAll(jar, entry)).accept(cn, 0);
                } catch (Throwable t) {
                    continue; // not every entry need parse cleanly; skip rather than abort the scan
                }

                for (MethodNode mn : cn.methods) {
                    if ((mn.access & Opcodes.ACC_STATIC) == 0) continue;

                    if (DECRYPTOR_DESCS.contains(mn.desc) && !"<clinit>".equals(mn.name)) {
                        result.computeIfAbsent(cn.name, k -> new ArrayList<>())
                                .add(new Target(cn.name, mn.name, mn.desc, Kind.STRING_DECRYPTOR));
                    } else if (SkidStatic.matchesBitwiseHelper(mn)) {
                        result.computeIfAbsent(cn.name, k -> new ArrayList<>())
                                .add(new Target(cn.name, mn.name, mn.desc, Kind.BITWISE_PREDICATE));
                    }
                }
            }
        }
        return result;
    }
}
