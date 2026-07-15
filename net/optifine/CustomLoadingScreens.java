package net.optifine;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Properties;
import java.util.Set;
import net.minecraft.network.PacketThreadUtil;
import net.minecraft.src.Config;
import net.optifine.util.ResUtils;
import net.optifine.util.StrUtils;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

public class CustomLoadingScreens {
   private static CustomLoadingScreen[] screens = null;
   private static int screensMinDimensionId = 0;

   public static CustomLoadingScreen getCustomLoadingScreen() {
      if (screens == null) {
         return null;
      } else {
         int var0 = PacketThreadUtil.lastDimensionId;
         int var1 = var0 - screensMinDimensionId;
         CustomLoadingScreen var2 = null;
         if (var1 >= 0 && var1 < screens.length) {
            var2 = screens[var1];
         }

         return var2;
      }
   }

   public static void update() {
      screens = null;
      screensMinDimensionId = 0;
      Pair var0 = parseScreens();
      screens = (CustomLoadingScreen[])var0.getLeft();
      screensMinDimensionId = (Integer)var0.getRight();
   }

   private static Pair<CustomLoadingScreen[], Integer> parseScreens() {
      String[] var2 = ResUtils.collectFiles("optifine/gui/loading/background", ".png");
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var2.length; var4++) {
         String var5 = var2[var4];
         String var6 = StrUtils.removePrefixSuffix(var5, "optifine/gui/loading/background", ".png");
         int var7 = Config.parseInt(var6, Integer.MIN_VALUE);
         if (var7 == Integer.MIN_VALUE) {
            warn("Invalid dimension ID: " + var6 + ", path: " + var5);
         } else {
            var3.put(var7, var5);
         }
      }

      Set var15 = var3.keySet();
      Integer[] var16 = var15.toArray(new Integer[var15.size()]);
      Arrays.sort(var16);
      if (var16.length <= 0) {
         return new ImmutablePair(null, 0);
      } else {
         Properties var17 = ResUtils.readProperties("optifine/gui/loading/loading.properties", "CustomLoadingScreens");
         int var8 = var16[0];
         int var9 = var16[var16.length - 1];
         int var10 = var9 - var8 + 1;
         CustomLoadingScreen[] var11 = new CustomLoadingScreen[var10];

         for (int var12 = 0; var12 < var16.length; var12++) {
            Integer var13 = var16[var12];
            String var14 = (String)var3.get(var13);
            var11[var13 - var8] = CustomLoadingScreen.parseScreen(var14, var13, var17);
         }

         return new ImmutablePair(var11, var8);
      }
   }

   public static void warn(String var0) {
      Config.warn("CustomLoadingScreen: " + var0);
   }

   public static void dbg(String var0) {
      Config.dbg("CustomLoadingScreen: " + var0);
   }
}
