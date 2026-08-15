import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;

import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.security.ProtectionDomain;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Recovers Skidfuscator-encrypted strings at runtime.
 *
 * Skidfuscator's V3 generators XOR each string against a per-block "predicate"
 * integer that is only materialized by the flattened control flow, so the key is
 * impractical to recover by pure static analysis. Instead of solving it, this
 * agent lets the JVM do the work: it instruments the injected decryptor stubs
 * and records what they return.
 *
 * Decryptor shapes (dev.skidfuscator...string.generator.v3):
 *   ([B[BI)Ljava/lang/String;  BytesV3            - keys passed inline
 *   ([BI)Ljava/lang/String;    BytesClinitV3      - keys in a static field
 *   ([BI)Ljava/lang/String;    ByteBufferClinitV3 - index into a pooled string
 *
 * Usage:
 *   java -javaagent:skid-agent.jar=out=strings.txt,include=com/evil -jar sample.jar
 */
public final class SkidAgent {

    private SkidAgent() {}

    public static void premain(String args, Instrumentation inst) {
        Config cfg = Config.parse(args);
        // Injected callbacks must resolve from every classloader, including ones
        // the sample defines itself, so the agent jar goes on the bootstrap path.
        try {
            java.io.File self = new java.io.File(SkidAgent.class.getProtectionDomain()
                    .getCodeSource().getLocation().toURI());
            if (self.isFile()) {
                inst.appendToBootstrapClassLoaderSearch(new java.util.jar.JarFile(self));
            }
        } catch (Exception e) {
            System.err.println("[skid] could not self-append to bootstrap: " + e);
        }
        SkidLogger.init(cfg.out, cfg.stacks);
        inst.addTransformer(new Hooker(cfg), true);
        Runtime.getRuntime().addShutdownHook(new Thread(SkidLogger::flush, "skid-flush"));
        SkidLogger.note("agent armed; out=" + cfg.out + " include=" + cfg.include);
    }

    public static void agentmain(String args, Instrumentation inst) {
        premain(args, inst);
    }

    static final class Config {
        String out = "skid-strings.txt";
        String include = "";
        boolean stacks = false;
        boolean dumpClasses = false;

        static Config parse(String args) {
            Config c = new Config();
            if (args == null || args.isEmpty()) return c;
            for (String part : args.split(",")) {
                int eq = part.indexOf('=');
                String k = eq < 0 ? part : part.substring(0, eq);
                String v = eq < 0 ? "true" : part.substring(eq + 1);
                switch (k.trim()) {
                    case "out": c.out = v; break;
                    case "include": c.include = v.replace('.', '/'); break;
                    case "stacks": c.stacks = Boolean.parseBoolean(v); break;
                    case "dump": c.dumpClasses = Boolean.parseBoolean(v); break;
                    default: break;
                }
            }
            return c;
        }
    }

    /** Rewrites matching decryptor methods so their return value is reported. */
    static final class Hooker implements ClassFileTransformer {
        private final Config cfg;
        private final Map<String, Boolean> seen = new ConcurrentHashMap<>();

        Hooker(Config cfg) { this.cfg = cfg; }

        @Override
        public byte[] transform(ClassLoader loader, String className, Class<?> classBeingRedefined,
                                ProtectionDomain pd, byte[] buffer) {
            if (className == null) return null;
            // Never instrument the JDK, ASM, or ourselves - that deadlocks the loader.
            if (className.startsWith("java/") || className.startsWith("jdk/")
                    || className.startsWith("sun/") || className.startsWith("javax/")
                    || className.startsWith("org/objectweb/asm/")
                    || className.startsWith("SkidAgent")) {
                return null;
            }
            if (!cfg.include.isEmpty() && !className.startsWith(cfg.include)) return null;

            try {
                ClassReader cr = new ClassReader(buffer);
                Scanner scan = new Scanner();
                cr.accept(scan, ClassReader.SKIP_FRAMES | ClassReader.SKIP_CODE);
                if (!scan.hasCandidate) return null;

                ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
                cr.accept(new Instrumenter(cw, className, cfg), ClassReader.EXPAND_FRAMES);
                seen.put(className, Boolean.TRUE);
                SkidLogger.note("hooked decryptor(s) in " + className);
                return cw.toByteArray();
            } catch (Throwable t) {
                SkidLogger.note("transform failed for " + className + ": " + t);
                return null;
            }
        }
    }

    static boolean isDecryptorDesc(String desc) {
        return "([B[BI)Ljava/lang/String;".equals(desc) || "([BI)Ljava/lang/String;".equals(desc);
    }

    /** Cheap pre-pass so we only rewrite classes that actually contain a stub. */
    static final class Scanner extends ClassVisitor {
        boolean hasCandidate;

        Scanner() { super(Opcodes.ASM9); }

        @Override
        public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
            if ((access & Opcodes.ACC_STATIC) != 0 && isDecryptorDesc(desc)) {
                hasCandidate = true;
            }
            return null;
        }
    }

    static final class Instrumenter extends ClassVisitor {
        private final String className;
        private final Config cfg;

        Instrumenter(ClassVisitor cv, String className, Config cfg) {
            super(Opcodes.ASM9, cv);
            this.className = className;
            this.cfg = cfg;
        }

        @Override
        public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
            MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
            if ((access & Opcodes.ACC_STATIC) == 0 || !isDecryptorDesc(desc)) return mv;

            final boolean threeArg = "([B[BI)Ljava/lang/String;".equals(desc);
            final int keySlot = threeArg ? 2 : 1;

            return new MethodVisitor(Opcodes.ASM9, mv) {
                @Override
                public void visitInsn(int opcode) {
                    // On every return path, report (key, plaintext) before handing it back.
                    if (opcode == Opcodes.ARETURN) {
                        super.visitInsn(Opcodes.DUP);              // ..., str, str
                        super.visitLdcInsn(className);             // ..., str, str, owner
                        super.visitLdcInsn(name);                  // ..., str, str, owner, method
                        super.visitVarInsn(Opcodes.ILOAD, keySlot);// ..., str, str, owner, method, key
                        super.visitMethodInsn(
                                Opcodes.INVOKESTATIC,
                                "SkidLogger",
                                "record",
                                "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V",
                                false);
                    }
                    super.visitInsn(opcode);
                }
            };
        }
    }
}
