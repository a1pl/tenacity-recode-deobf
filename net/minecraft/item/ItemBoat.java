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
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        float var4 = 1.0F;
        float var5 = par2.prevRotationPitch + (par2.rotationPitch - par2.prevRotationPitch) * var4;
        float var6 = par2.prevRotationYaw + (par2.rotationYaw - par2.prevRotationYaw) * var4;
        double var7 = par2.prevPosX + (par2.posX - par2.prevPosX) * var4;
        double var9 = par2.prevPosY + (par2.posY - par2.prevPosY) * var4 + par2.getEyeHeight();
        double var11 = par2.prevPosZ + (par2.posZ - par2.prevPosZ) * var4;
        Vec3 var13 = new Vec3(var7, var9, var11);
        float var14 = MathHelper.cos(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
        float var15 = MathHelper.sin(-var6 * (float) (Math.PI / 180.0) - (float) Math.PI);
        float var16 = -MathHelper.cos(-var5 * (float) (Math.PI / 180.0));
        float var17 = MathHelper.sin(-var5 * (float) (Math.PI / 180.0));
        float var18 = var15 * var16;
        float var19 = var14 * var16;
        double var20 = 5.0;
        Vec3 var22 = var13.addVector(var18 * var20, var17 * var20, var19 * var20);
        MovingObjectPosition var23 = par1.rayTraceBlocks(var13, var22, true);
        if (var23 == null) {
            return par0;
        }

        Vec3 var24 = par2.getLook(var4);
        boolean var25 = false;
        float var26 = 1.0F;
        List var27 = par1.getEntitiesWithinAABBExcludingEntity(
            par2,
            par2.getEntityBoundingBox()
                .addCoord(var24.xCoord * var20, var24.yCoord * var20, var24.zCoord * var20)
                .expand(var26, var26, var26)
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
            return par0;
        }

        if (var23.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            BlockPos var32 = var23.getBlockPos();
            if (par1.getBlockState(var32).getBlock() == Blocks.snow_layer) {
                var32 = var32.down();
            }

            EntityBoat var33 = new EntityBoat(par1, var32.getX() + 0.5F, var32.getY() + 1.0F, var32.getZ() + 0.5F);
            var33.rotationYaw = ((MathHelper.floor_double(par2.rotationYaw * 4.0F / 360.0F + 0.5) & 3) - 1) * 90;
            if (!par1.getCollidingBoundingBoxes(var33, var33.getEntityBoundingBox().expand(-0.1, -0.1, -0.1)).isEmpty()
                )
             {
                return par0;
            }

            if (!par1.isRemote) {
                par1.spawnEntityInWorld(var33);
            }

            if (!par2.capabilities.isCreativeMode) {
                par0.stackSize--;
            }

            par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
        }

        return par0;
    }
}
