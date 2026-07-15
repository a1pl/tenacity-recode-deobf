package net.minecraft.item;

import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class ItemBoat extends Item {
   public ItemBoat() {
      this.maxStackSize = 1;
      this.setCreativeTab(CreativeTabs.tabTransport);
   }

   @Override
   public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer var3) {
      float var5 = var3.prevRotationPitch + (var3.rotationPitch - var3.prevRotationPitch) * 1.0F;
      float var6 = var3.prevRotationYaw + (var3.rotationYaw - var3.prevRotationYaw) * 1.0F;
      double var7 = var3.prevPosX + (var3.posX - var3.prevPosX) * 1.0;
      double var9 = var3.prevPosY + (var3.posY - var3.prevPosY) * 1.0 + var3.getEyeHeight();
      double var11 = var3.prevPosZ + (var3.posZ - var3.prevPosZ) * 1.0;
      Vec3 var13 = new Vec3(var7, var9, var11);
      float var14 = MathHelper.cos(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var15 = MathHelper.sin(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var16 = -MathHelper.cos(-var5 * (float) (Math.PI / 180.0));
      float var17 = MathHelper.sin(-var5 * (float) (Math.PI / 180.0));
      float var18 = var15 * var16;
      float var19 = var14 * var16;
      Vec3 var22 = var13.addVector(var18 * 5.0, var17 * 5.0, var19 * 5.0);
      MovingObjectPosition var23 = var2.rayTraceBlocks(var13, var22, true);
      if (var23 == null) {
         return var1;
      } else {
         Vec3 var24 = var3.getLook(1.0F);
         boolean var25 = false;
         List var27 = var2.getEntitiesWithinAABBExcludingEntity(
            var3, var3.getEntityBoundingBox().addCoord(var24.xCoord * 5.0, var24.yCoord * 5.0, var24.zCoord * 5.0).expand(1.0, 1.0, 1.0)
         );

         for (int var28 = 0; var28 < var27.size(); var28++) {
            Entity var29 = (Entity)var27.get(var28);
            if (var29.canBeCollidedWith()) {
               float var30 = var29.getCollisionBorderSize();
               AxisAlignedBB var31 = var29.getEntityBoundingBox().expand(var30, var30, var30);
               if (var31.isVecInside(var13)) {
                  var25 = true;
               }
            }
         }

         if (var25) {
            return var1;
         } else {
            if (var23.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
               BlockPos var32 = var23.getBlockPos();
               if (var2.getBlockState(var32).getBlock() == Blocks.snow_layer) {
                  var32 = var32.down();
               }

               EntityBoat var33 = new EntityBoat(var2, var32.getX() + 0.5F, var32.getY() + 1.0F, var32.getZ() + 0.5F);
               var33.rotationYaw = ((MathHelper.floor_double(var3.rotationYaw * 4.0F / 360.0F + 0.5) & 3) - 1) * 90;
               if (!var2.getCollidingBoundingBoxes(var33, var33.getEntityBoundingBox().expand(-0.1, -0.1, -0.1)).isEmpty()) {
                  return var1;
               }

               if (!var2.isRemote) {
                  var2.spawnEntityInWorld(var33);
               }

               if (!var3.capabilities.isCreativeMode) {
                  var1.stackSize--;
               }

               var3.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
            }

            return var1;
         }
      }
   }
}
