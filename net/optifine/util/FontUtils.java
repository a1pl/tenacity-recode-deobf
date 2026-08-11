package net.optifine.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;

public class FontUtils {
    public static Properties readFontProperties(ResourceLocation par0) {
        String var1 = par0.getResourcePath();
        PropertiesOrdered var2 = new PropertiesOrdered();
        String var3 = ".png";
        if (!var1.endsWith(var3)) {
            return var2;
        }

        String var4 = var1.substring(0, var1.length() - var3.length()) + ".properties";

        try {
            ResourceLocation var5 = new ResourceLocation(par0.getResourceDomain(), var4);
            InputStream var6 = Config.getResourceStream(Config.getResourceManager(), var5);
            if (var6 == null) {
                return var2;
            }

            Config.log("Loading " + var4);
            var2.load(var6);
            var6.close();
        } catch (FileNotFoundException var7) {
        } catch (IOException var8) {
            var8.printStackTrace();
        }

        return var2;
    }

    public static void readCustomCharWidths(Properties par0, float[] par1) {
        for (Object var3 : par0.keySet()) {
            String var4 = (String)var3;
            String var5 = "width.";
            if (var4.startsWith(var5)) {
                String var6 = var4.substring(var5.length());
                int var7 = Config.parseInt(var6, -1);
                if (var7 >= 0 && var7 < par1.length) {
                    String var8 = par0.getProperty(var4);
                    float var9 = Config.parseFloat(var8, -1.0F);
                    if (var9 >= 0.0F) {
                        par1[var7] = var9;
                    }
                }
            }
        }
    }

    public static float readFloat(Properties par0, String par1, float par2) {
        String var3 = par0.getProperty(par1);
        if (var3 == null) {
            return par2;
        } else {
            float var4 = Config.parseFloat(var3, Float.MIN_VALUE);
            if (var4 == Float.MIN_VALUE) {
                Config.warn("Invalid value for " + par1 + ": " + var3);
                return par2;
            } else {
                return var4;
            }
        }
    }

    public static boolean readBoolean(Properties par0, String par1, boolean par2) {
        String var3 = par0.getProperty(par1);
        if (var3 == null) {
            return par2;
        } else {
            String var4 = var3.toLowerCase().trim();
            if (var4.equals("true") || var4.equals("on")) {
                return true;
            } else if (!var4.equals("false") && !var4.equals("off")) {
                Config.warn("Invalid value for " + par1 + ": " + var3);
                return par2;
            } else {
                return false;
            }
        }
    }

    public static ResourceLocation getHdFontLocation(ResourceLocation par0) {
        if (!Config.isCustomFonts()) {
            return par0;
        }

        if (par0 == null) {
            return par0;
        }

        if (!Config.isMinecraftThread()) {
            return par0;
        }

        String var1 = par0.getResourcePath();
        String var2 = "textures/";
        String var3 = "mcpatcher/";
        if (!var1.startsWith(var2)) {
            return par0;
        }

        var1 = var1.substring(var2.length());
        var1 = var3 + var1;
        ResourceLocation var4 = new ResourceLocation(par0.getResourceDomain(), var1);
        return Config.hasResource(Config.getResourceManager(), var4) ? var4 : par0;
    }
}
