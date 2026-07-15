package net.minecraft.item;

import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemMinecart extends Item {
   private static final IBehaviorDispenseItem dispenserMinecartBehavior = new BehaviorDefaultDispenseItem() {
      private final BehaviorDefaultDispenseItem behaviourDefaultDispenseItem = new BehaviorDefaultDispenseItem();

      @Override
      public ItemStack dispenseStack(IBlockSource var1, ItemStack var2) {
         EnumFacing var3 = BlockDispenser.getFacing(var1.getBlockMetadata());
         World var4 = var1.getWorld();
         double var5 = var1.getX() + var3.getFrontOffsetX() * 1.125;
         double var7 = Math.floor(var1.getY()) + var3.getFrontOffsetY();
         double var9 = var1.getZ() + var3.getFrontOffsetZ() * 1.125;
         BlockPos var11 = var1.getBlockPos().offset(var3);
         IBlockState var12 = var4.getBlockState(var11);
         BlockRailBase.EnumRailDirection var13 = var12.getBlock() instanceof BlockRailBase
            ? var12.getValue(((BlockRailBase)var12.getBlock()).getShapeProperty())
            : BlockRailBase.EnumRailDirection.NORTH_SOUTH;
         double var14;
         if (BlockRailBase.isRailBlock(var12)) {
            if (var13.isAscending()) {
               var14 = 0.6;
            } else {
               var14 = 0.1;
            }
         } else {
            if (var12.getBlock().getMaterial() != Material.air || !BlockRailBase.isRailBlock(var4.getBlockState(var11.down()))) {
               return this.behaviourDefaultDispenseItem.dispense(var1, var2);
            }

            IBlockState var16 = var4.getBlockState(var11.down());
            BlockRailBase.EnumRailDirection var17 = var16.getBlock() instanceof BlockRailBase
               ? var16.getValue(((BlockRailBase)var16.getBlock()).getShapeProperty())
               : BlockRailBase.EnumRailDirection.NORTH_SOUTH;
            if (var3 != EnumFacing.DOWN && var17.isAscending()) {
               var14 = -0.4;
            } else {
               var14 = -0.9;
            }
         }

         EntityMinecart var18 = EntityMinecart.getMinecart(var4, var5, var7 + var14, var9, ((ItemMinecart)var2.getItem()).minecartType);
         if (var2.hasDisplayName()) {
            var18.setCustomNameTag(var2.getDisplayName());
         }

         var4.spawnEntityInWorld(var18);
         var2.splitStack(1);
         return var2;
      }

      @Override
      protected void playDispenseSound(IBlockSource var1) {
         var1.getWorld().playAuxSFX(1000, var1.getBlockPos(), 0);
      }
   };
   private final EntityMinecart.EnumMinecartType minecartType;

   public ItemMinecart(EntityMinecart.EnumMinecartType var1) {
      this.maxStackSize = 1;
      this.minecartType = var1;
      this.setCreativeTab(CreativeTabs.tabTransport);
      BlockDispenser.dispenseBehaviorRegistry.putObject(this, dispenserMinecartBehavior);
   }

   @Override
   public boolean onItemUse(ItemStack var1, EntityPlayer var2, World var3, BlockPos var4, EnumFacing var5, float var6, float var7, float var8) {
      IBlockState var9 = var3.getBlockState(var4);
      if (BlockRailBase.isRailBlock(var9)) {
         if (!var3.isRemote) {
            BlockRailBase.EnumRailDirection var10 = var9.getBlock() instanceof BlockRailBase
               ? var9.getValue(((BlockRailBase)var9.getBlock()).getShapeProperty())
               : BlockRailBase.EnumRailDirection.NORTH_SOUTH;
            double var11 = 0.0;
            if (var10.isAscending()) {
               var11 = 0.5;
            }

            EntityMinecart var13 = EntityMinecart.getMinecart(var3, var4.getX() + 0.5, var4.getY() + 0.0625 + var11, var4.getZ() + 0.5, this.minecartType);
            if (var1.hasDisplayName()) {
               var13.setCustomNameTag(var1.getDisplayName());
            }

            var3.spawnEntityInWorld(var13);
         }

         var1.stackSize--;
         return true;
      } else {
         return false;
      }
   }
}
