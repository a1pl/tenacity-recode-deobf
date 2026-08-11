package net.optifine.shaders;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.config.ConnectedParser;
import net.optifine.config.MatchBlock;
import net.optifine.reflect.ReflectorForge;
import net.optifine.shaders.config.MacroProcessor;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.StrUtils;

public class BlockAliases {
    private static BlockAlias[][] blockAliases = (BlockAlias[][])null;
    private static PropertiesOrdered blockLayerPropertes = null;
    private static boolean updateOnResourcesReloaded;

    public static int getBlockAliasId(int par0, int par1) {
        if (blockAliases == null) {
            return par0;
        }

        if (par0 >= 0 && par0 < blockAliases.length) {
            BlockAlias[] var2 = blockAliases[par0];
            if (var2 == null) {
                return par0;
            }

            for (int var3 = 0; var3 < var2.length; var3++) {
                BlockAlias var4 = var2[var3];
                if (var4.matches(par0, par1)) {
                    return var4.getBlockAliasId();
                }
            }

            return par0;
        } else {
            return par0;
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
            String var2 = "/shaders/block.properties";
            InputStream var3 = par0.getResourceAsStream(var2);
            if (var3 != null) {
                loadBlockAliases(var3, var2, var1);
            }

            loadModBlockAliases(var1);
            if (var1.size() > 0) {
                blockAliases = toArrays(var1);
            }
        }
    }

    private static void loadModBlockAliases(List<List<BlockAlias>> par0) {
        String[] var1 = ReflectorForge.getForgeModIds();

        for (int var2 = 0; var2 < var1.length; var2++) {
            String var3 = var1[var2];

            try {
                ResourceLocation var4 = new ResourceLocation(var3, "shaders/block.properties");
                InputStream var5 = Config.getResourceStream(var4);
                loadBlockAliases(var5, var4.toString(), par0);
            } catch (IOException var6) {
            }
        }
    }

    private static void loadBlockAliases(InputStream par0, String par1, List<List<BlockAlias>> par2) {
        if (par0 != null) {
            try {
                par0 = MacroProcessor.process(par0, par1);
                PropertiesOrdered var3 = new PropertiesOrdered();
                var3.load(par0);
                par0.close();
                Config.dbg("[Shaders] Parsing block mappings: " + par1);
                ConnectedParser var4 = new ConnectedParser("Shaders");

                for (Object var6 : var3.keySet()) {
                    String var7 = (String)var6;
                    String var8 = var3.getProperty(var7);
                    if (var7.startsWith("layer.")) {
                        if (blockLayerPropertes == null) {
                            blockLayerPropertes = new PropertiesOrdered();
                        }

                        blockLayerPropertes.put(var7, var8);
                    } else {
                        String var9 = "block.";
                        if (!var7.startsWith(var9)) {
                            Config.warn("[Shaders] Invalid block ID: " + var7);
                        } else {
                            String var10 = StrUtils.removePrefix(var7, var9);
                            int var11 = Config.parseInt(var10, -1);
                            if (var11 < 0) {
                                Config.warn("[Shaders] Invalid block ID: " + var7);
                            } else {
                                MatchBlock[] var12 = var4.parseMatchBlocks(var8);
                                if (var12 != null && var12.length >= 1) {
                                    BlockAlias var13 = new BlockAlias(var11, var12);
                                    addToList(par2, var13);
                                } else {
                                    Config.warn("[Shaders] Invalid block ID mapping: " + var7 + "=" + var8);
                                }
                            }
                        }
                    }
                }
            } catch (IOException var14) {
                Config.warn("[Shaders] Error reading: " + par1);
            }
        }
    }

    private static void addToList(List<List<BlockAlias>> par0, BlockAlias par1) {
        int[] var2 = par1.getMatchBlockIds();

        for (int var3 = 0; var3 < var2.length; var3++) {
            int var4 = var2[var3];

            while (var4 >= par0.size()) {
                par0.add(null);
            }

            List var5 = (List)par0.get(var4);
            if (var5 == null) {
                var5 = new ArrayList();
                par0.set(var4, var5);
            }

            BlockAlias var6 = new BlockAlias(par1.getBlockAliasId(), par1.getMatchBlocks(var4));
            var5.add(var6);
        }
    }

    private static BlockAlias[][] toArrays(List<List<BlockAlias>> par0) {
        BlockAlias[][] var1 = new BlockAlias[par0.size()][];

        for (int var2 = 0; var2 < var1.length; var2++) {
            List var3 = (List)par0.get(var2);
            if (var3 != null) {
                var1[var2] = var3.toArray(new BlockAlias[var3.size()]);
            }
        }

        return var1;
    }

    public static PropertiesOrdered getBlockLayerPropertes() {
        return blockLayerPropertes;
    }

    public static void reset() {
        blockAliases = (BlockAlias[][])null;
        blockLayerPropertes = null;
    }
}
