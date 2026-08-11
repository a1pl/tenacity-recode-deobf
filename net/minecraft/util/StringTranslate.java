package net.minecraft.util;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.io.InputStream;
import java.util.IllegalFormatException;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class StringTranslate {
    private static final Pattern numericVariablePattern = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
    private static final Splitter equalSignSplitter = Splitter.on('=').limit(2);
    private static StringTranslate instance = new StringTranslate();
    private final Map<String, String> languageList = Maps.newHashMap();
    private long lastUpdateTimeInMilliseconds;

    public StringTranslate() {
        try {
            InputStream var1 = StringTranslate.class.getResourceAsStream("/assets/minecraft/lang/en_US.lang");
            assert var1 != null;

            for (String var3 : IOUtils.readLines(var1, Charsets.UTF_8)) {
                if (!var3.isEmpty() && var3.charAt(0) != '#') {
                    String[] var4 = (String[])Iterables.toArray(equalSignSplitter.split(var3), String.class);
                    if (var4 != null && var4.length == 2) {
                        String var5 = var4[0];
                        String var6 = numericVariablePattern.matcher(var4[1]).replaceAll("%$1s");
                        this.languageList.put(var5, var6);
                    }
                }
            }

            this.lastUpdateTimeInMilliseconds = System.currentTimeMillis();
        } catch (IOException var7) {
            var7.printStackTrace();
        }
    }

    static StringTranslate getInstance() {
        return instance;
    }

    public static synchronized void replaceWith(Map<String, String> par0) {
        instance.languageList.clear();
        instance.languageList.putAll(par0);
        instance.lastUpdateTimeInMilliseconds = System.currentTimeMillis();
    }

    public synchronized String translateKey(String par0) {
        return this.tryTranslateKey(par0);
    }

    public synchronized String translateKeyFormat(String par0, Object... par1) {
        String var3 = this.tryTranslateKey(par0);

        try {
            return String.format(var3, par1);
        } catch (IllegalFormatException var5) {
            return "Format error: " + var3;
        }
    }

    private String tryTranslateKey(String par0) {
        String var2 = this.languageList.get(par0);
        return var2 == null ? par0 : var2;
    }

    public synchronized boolean isKeyTranslated(String par0) {
        return this.languageList.containsKey(par0);
    }

    public long getLastUpdateTimeInMilliseconds() {
        return this.lastUpdateTimeInMilliseconds;
    }
}
