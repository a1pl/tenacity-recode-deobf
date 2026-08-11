package net.minecraft.entity;

import net.minecraft.block.Block;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public abstract class EntityFlying extends EntityLiving {
    public EntityFlying(World par0) {
        super(par0);
    }

    @Override
    public void fall(float par0, float par1) {
    }

    @Override
    protected void updateFallState(double par0, boolean par1, Block par2, BlockPos par3) {
    }

    @Override
    public void moveEntityWithHeading(float par0, float par1) {
        if (this.isInWater()) {
            this.moveFlying(par0, par1, 0.02F);
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.8F;
            this.motionY *= 0.8F;
            this.motionZ *= 0.8F;
        } else if (this.isInLava()) {
            this.moveFlying(par0, par1, 0.02F);
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.5;
            this.motionY *= 0.5;
            this.motionZ *= 0.5;
        } else {
            float var3 = 0.91F;
            if (this.onGround) {
                var3 = this.worldObj
                        .getBlockState(
                            new BlockPos(
                                MathHelper.floor_double(this.posX),
                                MathHelper.floor_double(this.getEntityBoundingBox().minY) - 1,
                                MathHelper.floor_double(this.posZ)
                            )
                        )
                        .getBlock()
                        .slipperiness
                    * 0.91F;
            }

            float var4 = 0.16277136F / (var3 * var3 * var3);
            this.moveFlying(par0, par1, this.onGround ? 0.1F * var4 : 0.02F);
            var3 = 0.91F;
            if (this.onGround) {
                var3 = this.worldObj
                        .getBlockState(
                            new BlockPos(
                                MathHelper.floor_double(this.posX),
                                MathHelper.floor_double(this.getEntityBoundingBox().minY) - 1,
                                MathHelper.floor_double(this.posZ)
                            )
                        )
                        .getBlock()
                        .slipperiness
                    * 0.91F;
            }

            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= var3;
            this.motionY *= var3;
            this.motionZ *= var3;
        }

        this.prevLimbSwingAmount = this.limbSwingAmount;
        double var9 = this.posX - this.prevPosX;
        double var5 = this.posZ - this.prevPosZ;
        float var7 = MathHelper.sqrt_double(var9 * var9 + var5 * var5) * 4.0F;
        if (var7 > 1.0F) {
            var7 = 1.0F;
        }

        this.limbSwingAmount = this.limbSwingAmount + (var7 - this.limbSwingAmount) * 0.4F;
        this.limbSwing = this.limbSwing + this.limbSwingAmount;
    }

    @Override
    public boolean isOnLadder() {
        return false;
    }
}
