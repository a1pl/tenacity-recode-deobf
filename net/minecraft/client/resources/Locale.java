package net.minecraft.client.resources;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.io.InputStream;
import java.util.IllegalFormatException;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class Locale {
    private static final Splitter splitter = Splitter.on('=').limit(2);
    private static final Pattern pattern = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
    Map<String, String> properties = Maps.newHashMap();
    private boolean unicode;

    public synchronized void loadLocaleDataFiles(IResourceManager par0, List<String> par1) {
        this.properties.clear();

        for (String var4 : par1) {
            String var5 = String.format("lang/%s.lang", var4);

            for (String var7 : par0.getResourceDomains()) {
                try {
                    this.loadLocaleData(par0.getAllResources(new ResourceLocation(var7, var5)));
                } catch (IOException var9) {
                }
            }
        }

        this.checkUnicode();
    }

    public boolean isUnicode() {
        return this.unicode;
    }

    private void checkUnicode() {
        this.unicode = false;
        int var1 = 0;
        int var2 = 0;

        for (String var4 : this.properties.values()) {
            int var5 = var4.length();
            var2 += var5;

            for (int var6 = 0; var6 < var5; var6++) {
                if (var4.charAt(var6) >= 256) {
                    var1++;
                }
            }
        }

        float var7 = (float)var1 / var2;
        this.unicode = var7 > 0.1;
    }

    private void loadLocaleData(List<IResource> par0) throws IOException {
        for (IResource var3 : par0) {
            InputStream var4 = var3.getInputStream();

            try {
                this.loadLocaleData(var4);
            } finally {
                IOUtils.closeQuietly(var4);
            }
        }
    }

    private void loadLocaleData(InputStream par0) throws IOException {
        for (String var3 : IOUtils.readLines(par0, Charsets.UTF_8)) {
            if (!var3.isEmpty() && var3.charAt(0) != '#') {
                String[] var4 = (String[])Iterables.toArray(splitter.split(var3), String.class);
                if (var4 != null && var4.length == 2) {
                    String var5 = var4[0];
                    String var6 = pattern.matcher(var4[1]).replaceAll("%$1s");
                    this.properties.put(var5, var6);
                }
            }
        }
    }

    private String translateKeyPrivate(String par0) {
        String var2 = this.properties.get(par0);
        return var2 == null ? par0 : var2;
    }

    public String formatMessage(String par0, Object[] par1) {
        String var3 = this.translateKeyPrivate(par0);

        try {
            return String.format(var3, par1);
        } catch (IllegalFormatException var5) {
            return "Format error: " + var3;
        }
    }
}
