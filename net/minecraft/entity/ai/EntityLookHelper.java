package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class EntityLookHelper {
    private EntityLiving entity;
    private float deltaLookYaw;
    private float deltaLookPitch;
    private boolean isLooking;
    private double posX;
    private double posY;
    private double posZ;

    public EntityLookHelper(EntityLiving par0) {
        this.entity = par0;
    }

    public void setLookPositionWithEntity(Entity par0, float par1, float par2) {
        this.posX = par0.posX;
        if (par0 instanceof EntityLivingBase) {
            this.posY = par0.posY + par0.getEyeHeight();
        } else {
            this.posY = (par0.getEntityBoundingBox().minY + par0.getEntityBoundingBox().maxY) / 2.0;
        }

        this.posZ = par0.posZ;
        this.deltaLookYaw = par1;
        this.deltaLookPitch = par2;
        this.isLooking = true;
    }

    public void setLookPosition(double par0, double par1, double par2, float par3, float par4) {
        this.posX = par0;
        this.posY = par2;
        this.posZ = (double)par4;
        this.deltaLookYaw = par3;
        this.deltaLookPitch = par4;
        this.isLooking = true;
    }

    public void onUpdateLook() {
        this.entity.rotationPitch = 0.0F;
        if (this.isLooking) {
            this.isLooking = false;
            double var1 = this.posX - this.entity.posX;
            double var3 = this.posY - (this.entity.posY + this.entity.getEyeHeight());
            double var5 = this.posZ - this.entity.posZ;
            double var7 = MathHelper.sqrt_double(var1 * var1 + var5 * var5);
            float var9 = (float)(MathHelper.atan2(var5, var1) * 180.0 / Math.PI) - 90.0F;
            float var10 = (float)(-(MathHelper.atan2(var3, var7) * 180.0 / Math.PI));
            this.entity.rotationPitch = this.updateRotation(this.entity.rotationPitch, var10, this.deltaLookPitch);
            this.entity.rotationYawHead = this.updateRotation(this.entity.rotationYawHead, var9, this.deltaLookYaw);
        } else {
            this.entity.rotationYawHead = this.updateRotation(
                this.entity.rotationYawHead, this.entity.renderYawOffset, 10.0F
            );
        }

        float var11 = MathHelper.wrapAngleTo180_float(this.entity.rotationYawHead - this.entity.renderYawOffset);
        if (!this.entity.getNavigator().noPath()) {
            if (var11 < -75.0F) {
                this.entity.rotationYawHead = this.entity.renderYawOffset - 75.0F;
            }

            if (var11 > 75.0F) {
                this.entity.rotationYawHead = this.entity.renderYawOffset + 75.0F;
            }
        }
    }

    private float updateRotation(float par0, float par1, float par2) {
        float var4 = MathHelper.wrapAngleTo180_float(par1 - par0);
        if (var4 > par2) {
            var4 = par2;
        }

        if (var4 < -par2) {
            var4 = -par2;
        }

        return par0 + var4;
    }

    public boolean getIsLooking() {
        return this.isLooking;
    }

    public double getLookPosX() {
        return this.posX;
    }

    public double getLookPosY() {
        return this.posY;
    }

    public double getLookPosZ() {
        return this.posZ;
    }
}
