package net.minecraft.item;

import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class ItemEnderEye extends Item {
   public ItemEnderEye() {
      this.setCreativeTab(CreativeTabs.tabMisc);
   }

   @Override
   public boolean onItemUse(ItemStack var1, EntityPlayer var2, World var3, BlockPos var4, EnumFacing var5, float var6, float var7, float var8) {
      IBlockState var9 = var3.getBlockState(var4);
      if (!var2.canPlayerEdit(var4.offset(var5), var5, var1) || var9.getBlock() != Blocks.end_portal_frame || var9.getValue(BlockEndPortalFrame.EYE)) {
         return false;
      } else if (var3.isRemote) {
         return true;
      } else {
         var3.setBlockState(var4, var9.withProperty(BlockEndPortalFrame.EYE, true), 2);
         var3.updateComparatorOutputLevel(var4, Blocks.end_portal_frame);
         var1.stackSize--;

         for (int var10 = 0; var10 < 16; var10++) {
            double var11 = var4.getX() + (5.0F + itemRand.nextFloat() * 6.0F) / 16.0F;
            double var13 = var4.getY() + 0.8125F;
            double var15 = var4.getZ() + (5.0F + itemRand.nextFloat() * 6.0F) / 16.0F;
            var3.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var11, var13, var15, 0.0, 0.0, 0.0);
         }

         EnumFacing var21 = var9.getValue(BlockEndPortalFrame.FACING);
         int var22 = 0;
         int var12 = 0;
         boolean var23 = false;
         boolean var14 = true;
         EnumFacing var24 = var21.rotateY();

         for (int var16 = -2; var16 <= 2; var16++) {
            BlockPos var17 = var4.offset(var24, var16);
            IBlockState var18 = var3.getBlockState(var17);
            if (var18.getBlock() == Blocks.end_portal_frame) {
               if (!var18.getValue(BlockEndPortalFrame.EYE)) {
                  var14 = false;
                  break;
               }

               var12 = var16;
               if (!var23) {
                  var22 = var16;
                  var23 = true;
               }
            }
         }

         if (var14 && var12 == var22 + 2) {
            BlockPos var25 = var4.offset(var21, 4);

            for (int var28 = var22; var28 <= var12; var28++) {
               BlockPos var31 = var25.offset(var24, var28);
               IBlockState var19 = var3.getBlockState(var31);
               if (var19.getBlock() != Blocks.end_portal_frame || !var19.getValue(BlockEndPortalFrame.EYE)) {
                  var14 = false;
                  break;
               }
            }

            for (int var29 = var22 - 1; var29 <= var12 + 1; var29 += 4) {
               var25 = var4.offset(var24, var29);

               for (int var32 = 1; var32 <= 3; var32++) {
                  BlockPos var34 = var25.offset(var21, var32);
                  IBlockState var20 = var3.getBlockState(var34);
                  if (var20.getBlock() != Blocks.end_portal_frame || !var20.getValue(BlockEndPortalFrame.EYE)) {
                     var14 = false;
                     break;
                  }
               }
            }

            if (var14) {
               for (int var30 = var22; var30 <= var12; var30++) {
                  var25 = var4.offset(var24, var30);

                  for (int var33 = 1; var33 <= 3; var33++) {
                     BlockPos var35 = var25.offset(var21, var33);
                     var3.setBlockState(var35, Blocks.end_portal.getDefaultState(), 2);
                  }
               }
            }
         }

         return true;
      }
   }

   @Override
   public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer var3) {
      MovingObjectPosition var4 = this.getMovingObjectPositionFromPlayer(var2, var3, false);
      if (var4 != null
         && var4.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK
         && var2.getBlockState(var4.getBlockPos()).getBlock() == Blocks.end_portal_frame) {
         return var1;
      } else {
         if (!var2.isRemote) {
            BlockPos var5 = var2.getStrongholdPos("Stronghold", new BlockPos(var3));
            if (var5 != null) {
               EntityEnderEye var6 = new EntityEnderEye(var2, var3.posX, var3.posY, var3.posZ);
               var6.moveTowards(var5);
               var2.spawnEntityInWorld(var6);
               var2.playSoundAtEntity(var3, "random.bow", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));
               var2.playAuxSFXAtEntity((EntityPlayer)null, 1002, new BlockPos(var3), 0);
               if (!var3.capabilities.isCreativeMode) {
                  var1.stackSize--;
               }

               var3.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
            }
         }

         return var1;
      }
   }
}
