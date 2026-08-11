package net.optifine.shaders;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.config.ConnectedParser;
import net.optifine.reflect.ReflectorForge;
import net.optifine.shaders.config.MacroProcessor;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.StrUtils;

public class EntityAliases {
    private static int[] entityAliases = null;
    private static boolean updateOnResourcesReloaded;

    public static int getEntityAliasId(int par0) {
        if (entityAliases == null) {
            return -1;
        } else {
            return par0 >= 0 && par0 < entityAliases.length ? entityAliases[par0] : -1;
        }
    }

    public static void resourcesReloaded() {
        if (updateOnResourcesReloaded) {
            updateOnResourcesReloaded = false;
            update(Shaders.getShaderPack());
        }
    }

    public static void update(IShaderPack par0) {
        reset();
        if (par0 != null) {
            ArrayList var1 = new ArrayList();
            String var2 = "/shaders/entity.properties";
            InputStream var3 = par0.getResourceAsStream(var2);
            if (var3 != null) {
                loadEntityAliases(var3, var2, var1);
            }

            loadModEntityAliases(var1);
            if (var1.size() > 0) {
                entityAliases = toArray(var1);
            }
        }
    }

    private static void loadModEntityAliases(List<Integer> par0) {
        String[] var1 = ReflectorForge.getForgeModIds();

        for (int var2 = 0; var2 < var1.length; var2++) {
            String var3 = var1[var2];

            try {
                ResourceLocation var4 = new ResourceLocation(var3, "shaders/entity.properties");
                InputStream var5 = Config.getResourceStream(var4);
                loadEntityAliases(var5, var4.toString(), par0);
            } catch (IOException var6) {
            }
        }
    }

    private static void loadEntityAliases(InputStream par0, String par1, List<Integer> par2) {
        if (par0 != null) {
            try {
                par0 = MacroProcessor.process(par0, par1);
                PropertiesOrdered var3 = new PropertiesOrdered();
                var3.load(par0);
                par0.close();
                Config.dbg("[Shaders] Parsing entity mappings: " + par1);
                ConnectedParser var4 = new ConnectedParser("Shaders");

                for (Object var6 : var3.keySet()) {
                    String var7 = (String)var6;
                    String var8 = var3.getProperty(var7);
                    String var9 = "entity.";
                    if (!var7.startsWith(var9)) {
                        Config.warn("[Shaders] Invalid entity ID: " + var7);
                    } else {
                        String var10 = StrUtils.removePrefix(var7, var9);
                        int var11 = Config.parseInt(var10, -1);
                        if (var11 < 0) {
                            Config.warn("[Shaders] Invalid entity alias ID: " + var11);
                        } else {
                            int[] var12 = var4.parseEntities(var8);
                            if (var12 != null && var12.length >= 1) {
                                for (int var13 = 0; var13 < var12.length; var13++) {
                                    int var14 = var12[var13];
                                    addToList(par2, var14, var11);
                                }
                            } else {
                                Config.warn("[Shaders] Invalid entity ID mapping: " + var7 + "=" + var8);
                            }
                        }
                    }
                }
            } catch (IOException var15) {
                Config.warn("[Shaders] Error reading: " + par1);
            }
        }
    }

    private static void addToList(List<Integer> par0, int par1, int par2) {
        while (par0.size() <= par1) {
            par0.add(-1);
        }

        par0.set(par1, par2);
    }

    private static int[] toArray(List<Integer> par0) {
        int[] var1 = new int[par0.size()];

        for (int var2 = 0; var2 < var1.length; var2++) {
            var1[var2] = (Integer)par0.get(var2);
        }

        return var1;
    }

    public static void reset() {
        entityAliases = null;
    }
}
