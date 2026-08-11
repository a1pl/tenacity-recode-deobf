package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.MathHelper;

public class EntityMoveHelper {
    protected EntityLiving entity;
    protected double posX;
    protected double posY;
    protected double posZ;
    protected double speed;
    protected boolean update;

    public EntityMoveHelper(EntityLiving par0) {
        this.entity = par0;
        this.posX = par0.posX;
        this.posY = par0.posY;
        this.posZ = par0.posZ;
    }

    public boolean isUpdating() {
        return this.update;
    }

    public double getSpeed() {
        return this.speed;
    }

    public void setMoveTo(double par0, double par1, double par2, double par3) {
        this.posX = par0;
        this.posY = par2;
        this.posZ = par2;
        this.speed = par3;
        this.update = true;
    }

    public void onUpdateMoveHelper() {
        this.entity.setMoveForward(0.0F);
        if (this.update) {
            this.update = false;
            int var1 = MathHelper.floor_double(this.entity.getEntityBoundingBox().minY + 0.5);
            double var2 = this.posX - this.entity.posX;
            double var4 = this.posZ - this.entity.posZ;
            double var6 = this.posY - var1;
            double var8 = var2 * var2 + var6 * var6 + var4 * var4;
            if (var8 >= 2.5000003E-7F) {
                float var10 = (float)(MathHelper.atan2(var4, var2) * 180.0 / Math.PI) - 90.0F;
                this.entity.rotationYaw = this.limitAngle(this.entity.rotationYaw, var10, 30.0F);
                this.entity
                    .setAIMoveSpeed(
                        (float)(
                            this.speed
                                * this.entity
                                    .getEntityAttribute(SharedMonsterAttributes.movementSpeed)
                                    .getAttributeValue()
                        )
                    );
                if (var6 > 0.0 && var2 * var2 + var4 * var4 < 1.0) {
                    this.entity.getJumpHelper().setJumping();
                }
            }
        }
    }

    protected float limitAngle(float par0, float par1, float par2) {
        float var4 = MathHelper.wrapAngleTo180_float(par1 - par0);
        if (var4 > par2) {
            var4 = par2;
        }

        if (var4 < -par2) {
            var4 = -par2;
        }

        float var5 = par0 + var4;
        if (var5 < 0.0F) {
            var5 += 360.0F;
        } else if (var5 > 360.0F) {
            var5 -= 360.0F;
        }

        return var5;
    }

    public double getX() {
        return this.posX;
    }

    public double getY() {
        return this.posY;
    }

    public double getZ() {
        return this.posZ;
    }
}
