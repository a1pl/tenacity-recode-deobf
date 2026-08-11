package net.minecraft.entity;

import net.minecraft.util.MathHelper;

public class EntityBodyHelper {
    private EntityLivingBase theLiving;
    private int rotationTickCounter;
    private float prevRenderYawHead;

    public EntityBodyHelper(EntityLivingBase par0) {
        this.theLiving = par0;
    }

    public void updateRenderAngles() {
        double var1 = this.theLiving.posX - this.theLiving.prevPosX;
        double var3 = this.theLiving.posZ - this.theLiving.prevPosZ;
        if (var1 * var1 + var3 * var3 > 2.5000003E-7F) {
            this.theLiving.renderYawOffset = this.theLiving.rotationYaw;
            this.theLiving.rotationYawHead = this.computeAngleWithBound(
                this.theLiving.renderYawOffset, this.theLiving.rotationYawHead, 75.0F
            );
            this.prevRenderYawHead = this.theLiving.rotationYawHead;
            this.rotationTickCounter = 0;
        } else {
            float var5 = 75.0F;
            if (Math.abs(this.theLiving.rotationYawHead - this.prevRenderYawHead) > 15.0F) {
                this.rotationTickCounter = 0;
                this.prevRenderYawHead = this.theLiving.rotationYawHead;
            } else {
                this.rotationTickCounter++;
                byte var6 = 10;
                if (this.rotationTickCounter > 10) {
                    var5 = Math.max(1.0F - (this.rotationTickCounter - 10) / 10.0F, 0.0F) * 75.0F;
                }
            }

            this.theLiving.renderYawOffset = this.computeAngleWithBound(
                this.theLiving.rotationYawHead, this.theLiving.renderYawOffset, var5
            );
        }
    }

    private float computeAngleWithBound(float par0, float par1, float par2) {
        float var4 = MathHelper.wrapAngleTo180_float(par0 - par1);
        if (var4 < -par2) {
            var4 = -par2;
        }

        if (var4 >= par2) {
            var4 = par2;
        }

        return par0 - var4;
    }
}
