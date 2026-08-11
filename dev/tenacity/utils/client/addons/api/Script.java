package dev.tenacity.utils.client.addons.api;


import javax.tools.StandardJavaFileManager;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;

/**
 * A single compiled script: source text in, a loaded {@link #asClass}/{@link #classObject} pair
 * out. Hook methods ({@code onEnable}, {@code onChat}, etc.) are invoked purely by
 * name+arity+return-type reflection - the compiled class implements no required interface.
 */
public class Script {

    private static final String ALPHANUMERIC = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public String name;
    public Class<?> asClass;
    public Object classObject;
    public String scriptName;
    public String codeStr;
    public boolean error = false;
    public int startingLine;
    public File file;

    public Script(String name) {
        this.name = name;
        this.scriptName = "nsc_" + name.replace(" ", "").replace(")", "_").replace("(", "_") + "_" + randomString(5);
    }

    private static String randomString(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(ALPHANUMERIC.charAt(ThreadLocalRandom.current().nextInt(ALPHANUMERIC.length())));
        }
        return sb.toString();
    }

    public boolean run() {
        try {
            if (this.error) {
                return false;
            }
            if (this.scriptName == null || this.codeStr == null) {
                return false;
            }

            final ScriptManager scriptManager = ScriptManager.getInstance();
            final File compiledDir = new File(scriptManager.getCompiledDir());
            if (!compiledDir.exists() || !compiledDir.isDirectory()) {
                compiledDir.mkdir();
            }
            if (scriptManager.getCompiler() == null) {
                DebugUtil.log("§cCompiler error, JDK not found");
                return false;
            }

            final Diagnostic diagnostic = new Diagnostic();
            final StandardJavaFileManager fileManager = scriptManager.getCompiler().getStandardFileManager(diagnostic, null, null);
            final ArrayList<String> compilationOptions = new ArrayList<>();
            compilationOptions.add("-d");
            compilationOptions.add(scriptManager.getCompiledDir());
            compilationOptions.add("-XDuseUnsharedTable");
            compilationOptions.add("-classpath");
            compilationOptions.add(System.getProperty("java.class.path"));

            boolean success = scriptManager.getCompiler()
                    .getTask(null, fileManager, diagnostic, compilationOptions, null,
                            Arrays.asList(new ClassObject(this.scriptName, this.codeStr, this.startingLine)))
                    .call();

            if (!success) {
                this.error = true;
                return false;
            }

            try {
                final SecureClassLoader secureClassLoader = new SecureClassLoader(
                        new URL[]{compiledDir.toURI().toURL()}, Script.class.getClassLoader());
                this.asClass = secureClassLoader.loadClass(this.scriptName);
                this.classObject = this.asClass.newInstance();
                secureClassLoader.close();
                fileManager.close();
            } catch (Throwable e) {
                DebugUtil.log("§7Script §b" + this.name + " §7blocked, §cunsafe code§7 detected!");
                this.error = true;
                return false;
            }

            return true;
        } catch (Exception ex) {
            this.error = true;
            return false;
        }
    }

    public int getBoolean(final String methodName, final Object... args) {
        if (this.asClass == null || this.classObject == null) {
            return -1;
        }

        Method method = findMethod(methodName, args.length, boolean.class);
        if (method == null) {
            return -1;
        }

        try {
            method.setAccessible(true);
            final Object invoke = method.invoke(this.classObject, args);
            if (invoke instanceof Boolean) {
                return ((Boolean) invoke) ? 1 : 0;
            }
        } catch (IllegalAccessException | InvocationTargetException ex) {
            reportRuntimeError(ex);
        }

        return -1;
    }

    public boolean invoke(final String methodName, final Object... args) {
        if (this.asClass == null || this.classObject == null) {
            return false;
        }

        Method method = findMethod(methodName, args.length, void.class);
        if (method == null) {
            return false;
        }

        try {
            method.setAccessible(true);
            method.invoke(this.classObject, args);
            return true;
        } catch (IllegalAccessException | InvocationTargetException ex) {
            reportRuntimeError(ex);
        }

        return false;
    }

    private Method findMethod(String methodName, int arity, Class<?> returnType) {
        for (final Method method : this.asClass.getDeclaredMethods()) {
            if (method.getName().equalsIgnoreCase(methodName) && method.getParameterCount() == arity
                    && method.getReturnType().equals(returnType)) {
                return method;
            }
        }
        return null;
    }

    private void reportRuntimeError(ReflectiveOperationException ex) {
        DebugUtil.log("§7Runtime error during script §b" + this.name);
        Throwable cause = ex.getCause();

        if (cause == null) {
            DebugUtil.log(" §7err: §cThrowable");
            return;
        }

        DebugUtil.log(" §7err: §c" + cause.getClass().getSimpleName());
        final StackTraceElement[] stackTrace = cause.getStackTrace();

        if (stackTrace.length > 0) {
            StackTraceElement element = stackTrace[0];
            for (final StackTraceElement candidate : stackTrace) {
                if (candidate.getClassName().equalsIgnoreCase(this.scriptName)) {
                    element = candidate;
                    break;
                }
            }
            DebugUtil.log(" §7line: §c" + (element.getLineNumber() - startingLine));
            DebugUtil.log(" §7src: §c" + element.getMethodName());
        }
    }

    public void delete() {
        this.asClass = null;
        this.classObject = null;
        final File classFile = new File(ScriptManager.getInstance().getCompiledDir() + File.separator + this.scriptName + ".class");
        if (classFile.exists()) {
            classFile.delete();
        }
    }

    public void setCode(String code) {
        startingLine = 0;
        final StringBuilder sb = new StringBuilder();
        final Iterator<String> iterator = ScriptManager.getInstance().getImports().iterator();
        while (iterator.hasNext()) {
            startingLine++;
            sb.append("import ").append(iterator.next()).append(";\n");
        }
        sb.append("import dev.tenacity.utils.client.addons.api.objects.*;\n");
        sb.append("import dev.tenacity.utils.client.addons.api.packets.clientbound.*;\n");
        sb.append("import dev.tenacity.utils.client.addons.api.packets.serverbound.*;\n");

        StringBuilder codeSb = new StringBuilder();

        if (Manager.allowUnsafeScripts) {
            final String[] lines = code.split("\n");

            int startingLineOffset = 0;
            int curLine = 0;
            int slOffset = startingLine;

            for (final String line : lines) {
                curLine++;
                if (line.startsWith("import ")) {
                    sb.append(String.format("import %s;\n", line.split("import ")[1].split(";")[0]));
                    startingLineOffset = curLine;
                } else if (line.startsWith("static import ")) {
                    sb.append(String.format("static import %s;\n", line.split("static import ")[1].split(";")[0]));
                    startingLineOffset = curLine;
                } else {
                    codeSb.append(line).append('\n');
                }
            }

            startingLine = slOffset + startingLineOffset;
        } else if (code.contains("import")) {
            this.error = true;
            DebugUtil.log("§7Not loading unsafe script §b" + this.name);
            return;
        } else {
            codeSb.append(code);
        }

        this.codeStr = sb + "public class " + this.scriptName + " extends " + ScriptDefaults.class.getName() + " {\n"
                + "public static final " + ScriptDefaults.ScriptModuleSettings.class.getName().replace("$", ".") + " modules = new "
                + ScriptDefaults.ScriptModuleSettings.class.getName().replace("$", ".") + "(\"" + this.name + "\");\n"
                + "public static final String scriptName = \"" + this.name + "\";\n"
                + codeSb + "\n}";

        startingLine += 4;
    }
}
