package net.optifine.reflect;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;

public class ReflectorForge {
   public static boolean renderFirstPersonHand(RenderGlobal var0, float var1, int var2) {
      return false;
   }

   public static InputStream getOptiFineResourceStream(String var0) {
      if (!Reflector.OptiFineClassTransformer_instance.exists()) {
         return null;
      } else {
         Object var1 = Reflector.getFieldValue(Reflector.OptiFineClassTransformer_instance);
         if (var1 == null) {
            return null;
         } else {
            if (var0.startsWith("/")) {
               var0 = var0.substring(1);
            }

            byte[] var2 = (byte[])Reflector.call(var1, Reflector.OptiFineClassTransformer_getOptiFineResource, var0);
            return var2 == null ? null : new ByteArrayInputStream(var2);
         }
      }
   }

   public static boolean blockHasTileEntity(IBlockState var0) {
      Block var1 = var0.getBlock();
      return var1.hasTileEntity();
   }

   public static boolean isItemDamaged(ItemStack var0) {
      return var0.isItemDamaged();
   }

   public static boolean armorHasOverlay(ItemArmor var0, ItemStack var1) {
      int var2 = var0.getColor(var1);
      return var2 != -1;
   }

   public static MapData getMapData(ItemMap var0, ItemStack var1, World var2) {
      return var0.getMapData(var1, var2);
   }

   public static String[] getForgeModIds() {
      return new String[0];
   }
}
