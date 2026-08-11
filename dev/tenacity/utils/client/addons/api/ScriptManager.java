package dev.tenacity.utils.client.addons.api;

// TODO(port): import cc.novoline.utils.java.HttpUtils;  -- not yet ported from novoline/

import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import java.awt.Color;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;

/**
 * Compiles and loads scripts (.java files under the scripts folder) and keeps each compiled
 * script paired with the {@link ScriptModule} that owns it. Ported from Novoline's ScriptManager;
 * see {@link ScriptModule} for the note on Tenacity's static (not dynamic) module registry.
 */
public final class ScriptManager {

    private static ScriptManager instance;

    public static ScriptManager getInstance() {
        if (instance == null) {
            instance = new ScriptManager();
        }
        return instance;
    }

    private final LinkedHashMap<Script, ScriptModule> scripts = new LinkedHashMap<>();
    private final JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
    private boolean deleteTempFiles = true;
    private final File directory;
    private final List<String> imports = Arrays.asList(
            Color.class.getName(), java.util.Collections.class.getName(), List.class.getName(), ArrayList.class.getName(),
            Arrays.class.getName(), Map.class.getName(), HashMap.class.getName(), HashSet.class.getName(),
            ConcurrentHashMap.class.getName(), LinkedHashMap.class.getName(), Iterator.class.getName(), Comparator.class.getName(),
            AtomicInteger.class.getName(), AtomicLong.class.getName(), AtomicBoolean.class.getName(), Random.class.getName(),
            Matcher.class.getName());
    private final String compiledDir;
    private final Map<String, String> loadedHashes = new HashMap<>();

    private ScriptManager() {
        File tenacityDir = new File(net.minecraft.client.Minecraft.getMinecraft().mcDataDir, "Tenacity");
        directory = new File(tenacityDir, "scripts");
        compiledDir = new File(tenacityDir, "scripts_compiled").toString();
        directory.mkdirs();
    }

    public File getDirectory() {
        return directory;
    }

    public String getCompiledDir() {
        return compiledDir;
    }

    public List<String> getImports() {
        return imports;
    }

    public ScriptModule getModuleFor(String scriptName) {
        for (Map.Entry<Script, ScriptModule> entry : scripts.entrySet()) {
            if (entry.getKey().name.equals(scriptName)) {
                return entry.getValue();
            }
        }
        return null;
    }

    public void onEnable(Script script, ScriptModule module) {
        script.invoke("onEnable");
    }

    public void onDisable(Script script) {
        script.invoke("onDisable");
    }

    /** Alias expected by Tenacity's ScriptCommand (".scriptreload"). */
    public void reloadScripts() {
        loadScripts();
    }

    public void loadScripts() {
        for (ScriptModule module : this.scripts.values()) {
            if (module.isEnabled()) module.setEnabled(false);
        }

        if (deleteTempFiles) {
            deleteTempFiles = false;
            purgeDirectory(new File(compiledDir));
        } else if (!this.scripts.isEmpty()) {
            Iterator<Map.Entry<Script, ScriptModule>> iterator = scripts.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<Script, ScriptModule> entry = iterator.next();
                String fileName = entry.getKey().file.getName();
                String hash = calculateHash(entry.getKey().file);

                String cachedHash = loadedHashes.get(fileName);
                if (cachedHash != null && cachedHash.equals(hash) && !entry.getKey().error) {
                    continue;
                }

                entry.getKey().delete();
                if (entry.getValue().isEnabled()) entry.getValue().setEnabled(false);
                iterator.remove();
                loadedHashes.remove(fileName);
            }
        } else {
            loadedHashes.clear();
        }

        if (directory.exists() && directory.isDirectory()) {
            final File[] scriptFiles = directory.listFiles();
            if (scriptFiles != null) {
                for (final File scriptFile : scriptFiles) {
                    if (scriptFile.isFile() && scriptFile.getName().endsWith(".java")) {
                        String fileName = scriptFile.getName();
                        String hash = calculateHash(scriptFile);

                        String cachedHash = loadedHashes.get(fileName);
                        if (cachedHash != null && cachedHash.equals(hash)) {
                            continue;
                        }

                        parseFile(scriptFile);
                        loadedHashes.put(fileName, hash);
                    }
                }
            }
        } else if (directory.mkdirs()) {
            DebugUtil.log("Created scripts directory: " + directory.getAbsolutePath());
        }

        purgeDirectory(new File(compiledDir));
    }

    private void purgeDirectory(File dir) {
        if (!dir.exists() || !dir.isDirectory()) return;
        File[] files = dir.listFiles();
        if (files == null) return;

        for (File file : files) {
            if (!file.delete()) {
                DebugUtil.log("Failed to delete temp file: " + file.getAbsolutePath());
            }
        }
    }

    private boolean parseFile(final File file) {
        if (file.getName().startsWith("_") || !file.getName().endsWith(".java")) {
            return false;
        }

        String scriptDisplayName = file.getName().replace(".java", "");
        if (scriptDisplayName.isEmpty()) {
            return false;
        }

        StringBuilder scriptContents = new StringBuilder();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                scriptContents.append(line).append("\n");
            }
        } catch (Exception ex) {
            DebugUtil.log("§cFailed to read script §b" + file.getName());
            return false;
        }

        if (scriptContents.length() == 0) {
            return false;
        }

        for (String line : getTopLevelLines(scriptContents.toString())) {
            if (line.startsWith("load - \"") && line.endsWith("\"")) {
                String url = line.substring("load - \"".length(), line.length() - 1);
                String externalContents = getTextFromURL(url);
                if (externalContents == null || externalContents.isEmpty()) {
                    break;
                }

                int loadIndex = scriptContents.indexOf(line);
                if (loadIndex != -1) {
                    scriptContents.replace(loadIndex, loadIndex + line.length(), externalContents);
                }
            }
        }

        Script script = new Script(scriptDisplayName);
        script.file = file;
        script.setCode(scriptContents.toString());
        script.run();

        ScriptModule module = new ScriptModule(script.name, script);
        this.scripts.put(script, module);
        // TODO(port): Novoline registered the module into its dynamic ModuleManager map here
        // (module.register()); Tenacity's Module set is static, so scripts aren't discoverable
        // as real modules yet - wire this up once Tenacity's module registry is deobfuscated.
        this.invoke("onLoad", module);

        return !script.error;
    }

    public void invoke(String methodName, ScriptModule module, final Object... args) {
        for (Map.Entry<Script, ScriptModule> entry : this.scripts.entrySet()) {
            if (((entry.getValue().isEnabled()) || methodName.equals("onLoad")) && entry.getValue().equals(module)) {
                entry.getKey().invoke(methodName, args);
            }
        }
    }

    public int invokeBoolean(String methodName, ScriptModule module, final Object... args) {
        for (Map.Entry<Script, ScriptModule> entry : this.scripts.entrySet()) {
            if (entry.getValue().isEnabled() && entry.getValue().equals(module)) {
                final int c = entry.getKey().getBoolean(methodName, args);
                if (c != -1) {
                    return c;
                }
            }
        }
        return -1;
    }

    private String calculateHash(File file) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] fileBytes = Files.readAllBytes(Paths.get(file.getPath()));
            byte[] hashBytes = digest.digest(fileBytes);

            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();
        } catch (Exception e) {
            return "";
        }
    }

    private String getTextFromURL(String url) {
        try {
            HttpURLConnection connection = HttpUtils.createConnection(url);
            connection.connect();

            try (InputStream inputStream = connection.getInputStream()) {
                StringBuilder result = new StringBuilder();
                try (InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
                    char[] buffer = new char[512];
                    int read;
                    while ((read = reader.read(buffer)) != -1) {
                        result.append(buffer, 0, read);
                    }
                }
                return result.toString();
            } finally {
                connection.disconnect();
            }
        } catch (IOException e) {
            DebugUtil.log("§cFailed to fetch remote script include: " + e.getMessage());
            return null;
        }
    }

    /**
     * Returns the lines of {@code fileContents} that sit at brace-depth 0 (i.e. not inside any
     * block), skipping comments and string contents - used to find {@code load - "url"} directives
     * without a full parser.
     */
    private List<String> getTopLevelLines(String fileContents) {
        List<String> topLevelLines = new ArrayList<>();
        String[] lines = fileContents.split("\\r?\\n");
        int braceLevel = 0;
        boolean inBlockComment = false;

        for (String line : lines) {
            String originalLine = line;
            String processedLine = line.trim();

            if (inBlockComment) {
                if (processedLine.contains("*/")) {
                    inBlockComment = false;
                    processedLine = processedLine.substring(processedLine.indexOf("*/") + 2).trim();
                } else {
                    continue;
                }
            }

            if (processedLine.startsWith("//")) {
                continue;
            }

            if (processedLine.contains("/*")) {
                inBlockComment = true;
                processedLine = processedLine.substring(0, processedLine.indexOf("/*")).trim();
                if (processedLine.isEmpty()) {
                    continue;
                }
            }

            if (processedLine.contains("//")) {
                processedLine = processedLine.substring(0, processedLine.indexOf("//")).trim();
            }

            if (processedLine.contains("/*") && processedLine.contains("*/")) {
                processedLine = processedLine.substring(0, processedLine.indexOf("/*")) + processedLine.substring(processedLine.indexOf("*/") + 2);
                processedLine = processedLine.trim();
            }

            if (processedLine.isEmpty()) {
                continue;
            }

            String lineWithoutStrings = removeStringLiterals(processedLine);

            int openBraces = 0;
            int closeBraces = 0;
            for (char ch : lineWithoutStrings.toCharArray()) {
                if (ch == '{') {
                    openBraces++;
                } else if (ch == '}') {
                    closeBraces++;
                }
            }
            braceLevel += openBraces - closeBraces;

            if (braceLevel == 0 && !processedLine.contains("{") && !processedLine.contains("}") && !processedLine.startsWith("@")) {
                topLevelLines.add(originalLine.trim());
            }
        }

        return topLevelLines;
    }

    private String removeStringLiterals(String line) {
        StringBuilder sb = new StringBuilder();
        boolean inString = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '\"' && (i == 0 || line.charAt(i - 1) != '\\')) {
                inString = !inString;
                continue;
            }
            if (!inString) {
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    public JavaCompiler getCompiler() {
        return compiler;
    }
}
