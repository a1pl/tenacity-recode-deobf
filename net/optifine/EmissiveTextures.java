package net.optifine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.util.PropertiesOrdered;

public class EmissiveTextures {
    private static String suffixEmissive = null;
    private static String suffixEmissivePng = null;
    private static boolean active = false;
    private static boolean render = false;
    private static boolean hasEmissive = false;
    private static boolean renderEmissive = false;
    private static float lightMapX;
    private static float lightMapY;
    private static final String SUFFIX_PNG = ".png";
    private static final ResourceLocation LOCATION_EMPTY = new ResourceLocation("mcpatcher/ctm/default/empty.png");

    public static boolean isActive() {
        return active;
    }

    public static String getSuffixEmissive() {
        return suffixEmissive;
    }

    public static void beginRender() {
        render = true;
        hasEmissive = false;
    }

    public static ITextureObject getEmissiveTexture(ITextureObject par0, Map<ResourceLocation, ITextureObject> par1) {
        if (!render) {
            return par0;
        }

        if (!(par0 instanceof SimpleTexture)) {
            return par0;
        }

        SimpleTexture var2 = (SimpleTexture)par0;
        ResourceLocation var3 = var2.locationEmissive;
        if (!renderEmissive) {
            if (var3 != null) {
                hasEmissive = true;
            }

            return par0;
        } else {
            if (var3 == null) {
                var3 = LOCATION_EMPTY;
            }

            ITextureObject var4 = (ITextureObject)par1.get(var3);
            if (var4 == null) {
                var4 = new SimpleTexture(var3);
                TextureManager var5 = Config.getTextureManager();
                var5.loadTexture(var3, var4);
            }

            return var4;
        }
    }

    public static boolean hasEmissive() {
        return hasEmissive;
    }

    public static void beginRenderEmissive() {
        lightMapX = OpenGlHelper.lastBrightnessX;
        lightMapY = OpenGlHelper.lastBrightnessY;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0F, lightMapY);
        renderEmissive = true;
    }

    public static void endRenderEmissive() {
        renderEmissive = false;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, lightMapX, lightMapY);
    }

    public static void endRender() {
        render = false;
        hasEmissive = false;
    }

    public static void update() {
        active = false;
        suffixEmissive = null;
        suffixEmissivePng = null;
        if (Config.isEmissiveTextures()) {
            try {
                String var0 = "optifine/emissive.properties";
                ResourceLocation var1 = new ResourceLocation(var0);
                InputStream var2 = Config.getResourceStream(var1);
                if (var2 == null) {
                    return;
                }

                dbg("Loading " + var0);
                PropertiesOrdered var3 = new PropertiesOrdered();
                var3.load(var2);
                var2.close();
                suffixEmissive = var3.getProperty("suffix.emissive");
                if (suffixEmissive != null) {
                    suffixEmissivePng = suffixEmissive + ".png";
                }

                active = suffixEmissive != null;
            } catch (FileNotFoundException var4) {
                return;
            } catch (IOException var5) {
                var5.printStackTrace();
            }
        }
    }

    private static void dbg(String par0) {
        Config.dbg("EmissiveTextures: " + par0);
    }

    private static void warn(String par0) {
        Config.warn("EmissiveTextures: " + par0);
    }

    public static boolean isEmissive(ResourceLocation par0) {
        return suffixEmissivePng == null ? false : par0.getResourcePath().endsWith(suffixEmissivePng);
    }

    public static void loadTexture(ResourceLocation par0, SimpleTexture par1) {
        if (par0 != null && par1 != null) {
            par1.isEmissive = false;
            par1.locationEmissive = null;
            if (suffixEmissivePng != null) {
                String var2 = par0.getResourcePath();
                if (var2.endsWith(".png")) {
                    if (var2.endsWith(suffixEmissivePng)) {
                        par1.isEmissive = true;
                    } else {
                        String var3 = var2.substring(0, var2.length() - ".png".length()) + suffixEmissivePng;
                        ResourceLocation var4 = new ResourceLocation(par0.getResourceDomain(), var3);
                        if (Config.hasResource(var4)) {
                            par1.locationEmissive = var4;
                        }
                    }
                }
            }
        }
    }
}
