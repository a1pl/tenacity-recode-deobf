package net.minecraft.block;

import a.core.enum.C124;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.EnumWorldBlockLayer;

public class BlockGlass extends BlockBreakable {
   public BlockGlass(Material var1, boolean var2) {
      super(var1, var2);
      this.setCreativeTab(CreativeTabs.tabBlock);
   }

   @Override
   public int quantityDropped(Random var1) {
      return 0;
   }

   @Override
   public EnumWorldBlockLayer getBlockLayer() {
      return C124.enabled ? EnumWorldBlockLayer.TRANSLUCENT : EnumWorldBlockLayer.CUTOUT;
   }

   @Override
   public boolean isFullCube() {
      return false;
   }

   @Override
   protected boolean canSilkHarvest() {
      return true;
   }
}
