package net.optifine.shaders;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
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

   public static int getBlockAliasId(int var0, int var1) {
      if (blockAliases == null) {
         return var0;
      } else if (var0 >= 0 && var0 < blockAliases.length) {
         BlockAlias[] var2 = blockAliases[var0];
         if (var2 == null) {
            return var0;
         } else {
            for (int var3 = 0; var3 < var2.length; var3++) {
               BlockAlias var4 = var2[var3];
               if (var4.matches(var0, var1)) {
                  return var4.getBlockAliasId();
               }
            }

            return var0;
         }
      } else {
         return var0;
      }
   }

   public static void resourcesReloaded() {
      if (updateOnResourcesReloaded) {
         updateOnResourcesReloaded = false;
         update(Shaders.getShaderPack());
      }
   }

   public static void update(IShaderPack var0) {
      reset();
      if (var0 != null) {
         ArrayList var1 = new ArrayList();
         InputStream var3 = var0.getResourceAsStream("/shaders/block.properties");
         if (var3 != null) {
            loadBlockAliases(var3, "/shaders/block.properties", var1);
         }

         loadModBlockAliases(var1);
         if (var1.size() > 0) {
            blockAliases = toArrays(var1);
         }
      }
   }

   private static void loadModBlockAliases(List<List<BlockAlias>> var0) {
      String[] var1 = ReflectorForge.getForgeModIds();

      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];

         try {
            ResourceLocation var4 = new ResourceLocation(var3, "shaders/block.properties");
            InputStream var5 = Config.getResourceStream(var4);
            loadBlockAliases(var5, var4.toString(), var0);
         } catch (IOException var6) {
         }
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   private static void loadBlockAliases(InputStream var0, String var1, List<List<BlockAlias>> var2) {
      if (var0 != null) {
         PropertiesOrdered var3;
         ConnectedParser var4;
         Iterator var5;
         try {
            var0 = MacroProcessor.process(var0, var1);
            var3 = new PropertiesOrdered();
            var3.load(var0);
            var0.close();
            Config.dbg("[Shaders] Parsing block mappings: " + var1);
            var4 = new ConnectedParser("Shaders");
            var5 = var3.keySet().iterator();
         } catch (IOException var16) {
            Config.warn("[Shaders] Error reading: " + var1);
            return;
         }

         while (true) {
            String var7;
            String var8;
            try {
               while (true) {
                  if (!var5.hasNext()) {
                     return;
                  }

                  Object var6 = var5.next();
                  var7 = (String)var6;
                  var8 = var3.getProperty(var7);
                  if (var7.startsWith("layer.")) {
                     break;
                  }

                  if (!var7.startsWith("block.")) {
                     Config.warn("[Shaders] Invalid block ID: " + var7);
                  } else {
                     String var10 = StrUtils.removePrefix(var7, "block.");
                     int var11 = Config.parseInt(var10, -1);
                     if (var11 < 0) {
                        Config.warn("[Shaders] Invalid block ID: " + var7);
                     } else {
                        MatchBlock[] var12 = var4.parseMatchBlocks(var8);
                        if (var12 != null && var12.length >= 1) {
                           BlockAlias var13 = new BlockAlias(var11, var12);
                           addToList(var2, var13);
                        } else {
                           Config.warn("[Shaders] Invalid block ID mapping: " + var7 + "=" + var8);
                        }
                     }
                  }
               }
            } catch (IOException var17) {
               Config.warn("[Shaders] Error reading: " + var1);
               break;
            }

            if (blockLayerPropertes == null) {
               try {
                  blockLayerPropertes = new PropertiesOrdered();
               } catch (IOException var14) {
                  Config.warn("[Shaders] Error reading: " + var1);
                  break;
               }
            }

            try {
               blockLayerPropertes.put(var7, var8);
            } catch (IOException var15) {
               Config.warn("[Shaders] Error reading: " + var1);
               break;
            }
         }
      }
   }

   private static void addToList(List<List<BlockAlias>> var0, BlockAlias var1) {
      int[] var2 = var1.getMatchBlockIds();

      for (int var3 = 0; var3 < var2.length; var3++) {
         int var4 = var2[var3];

         while (var4 >= var0.size()) {
            var0.add(null);
         }

         Object var5 = (List)var0.get(var4);
         if (var5 == null) {
            var5 = new ArrayList();
            var0.set(var4, var5);
         }

         BlockAlias var6 = new BlockAlias(var1.getBlockAliasId(), var1.getMatchBlocks(var4));
         var5.add(var6);
      }
   }

   private static BlockAlias[][] toArrays(List<List<BlockAlias>> var0) {
      BlockAlias[][] var1 = new BlockAlias[var0.size()][];

      for (int var2 = 0; var2 < var1.length; var2++) {
         List var3 = (List)var0.get(var2);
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
