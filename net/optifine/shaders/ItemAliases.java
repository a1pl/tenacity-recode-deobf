package net.optifine.shaders;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.config.ConnectedParser;
import net.optifine.reflect.ReflectorForge;
import net.optifine.shaders.config.MacroProcessor;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.StrUtils;

public class ItemAliases {
   private static int[] itemAliases = null;
   private static boolean updateOnResourcesReloaded;
   private static final int NO_ALIAS = Integer.MIN_VALUE;

   public static int getItemAliasId(int var0) {
      if (itemAliases == null) {
         return var0;
      } else if (var0 >= 0 && var0 < itemAliases.length) {
         int var1 = itemAliases[var0];
         return var1 == Integer.MIN_VALUE ? var0 : var1;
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
         InputStream var3 = var0.getResourceAsStream("/shaders/item.properties");
         if (var3 != null) {
            loadItemAliases(var3, "/shaders/item.properties", var1);
         }

         loadModItemAliases(var1);
         if (var1.size() > 0) {
            itemAliases = toArray(var1);
         }
      }
   }

   private static void loadModItemAliases(List<Integer> var0) {
      String[] var1 = ReflectorForge.getForgeModIds();

      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];

         try {
            ResourceLocation var4 = new ResourceLocation(var3, "shaders/item.properties");
            InputStream var5 = Config.getResourceStream(var4);
            loadItemAliases(var5, var4.toString(), var0);
         } catch (IOException var6) {
         }
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   private static void loadItemAliases(InputStream var0, String var1, List<Integer> var2) {
      if (var0 != null) {
         PropertiesOrdered var3;
         ConnectedParser var4;
         Iterator var5;
         try {
            var0 = MacroProcessor.process(var0, var1);
            var3 = new PropertiesOrdered();
            var3.load(var0);
            var0.close();
            Config.dbg("[Shaders] Parsing item mappings: " + var1);
            var4 = new ConnectedParser("Shaders");
            var5 = var3.keySet().iterator();
         } catch (IOException var15) {
            Config.warn("[Shaders] Error reading: " + var1);
            return;
         }

         while (true) {
            int var11;
            int[] var12;
            try {
               while (true) {
                  if (!var5.hasNext()) {
                     return;
                  }

                  Object var6 = var5.next();
                  String var7 = (String)var6;
                  String var8 = var3.getProperty(var7);
                  if (var7.startsWith("item.")) {
                     String var10 = StrUtils.removePrefix(var7, "item.");
                     var11 = Config.parseInt(var10, -1);
                     if (var11 >= 0) {
                        var12 = var4.parseItems(var8);
                        if (var12 != null && var12.length >= 1) {
                           break;
                        }

                        Config.warn("[Shaders] Invalid item ID mapping: " + var7 + "=" + var8);
                     } else {
                        Config.warn("[Shaders] Invalid item alias ID: " + var11);
                     }
                  } else {
                     Config.warn("[Shaders] Invalid item ID: " + var7);
                  }
               }
            } catch (IOException var16) {
               Config.warn("[Shaders] Error reading: " + var1);
               break;
            }

            int var13 = 0;

            try {
               while (var13 < var12.length) {
                  int var14 = var12[var13];
                  addToList(var2, var14, var11);
                  var13++;
               }
            } catch (IOException var17) {
               Config.warn("[Shaders] Error reading: " + var1);
               break;
            }
         }
      }
   }

   private static void addToList(List<Integer> var0, int var1, int var2) {
      while (var0.size() <= var1) {
         var0.add(Integer.MIN_VALUE);
      }

      var0.set(var1, var2);
   }

   private static int[] toArray(List<Integer> var0) {
      int[] var1 = new int[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = (Integer)var0.get(var2);
      }

      return var1;
   }

   public static void reset() {
      itemAliases = null;
   }
}
