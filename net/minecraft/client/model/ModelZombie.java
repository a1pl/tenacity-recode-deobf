package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelZombie extends ModelBiped {
    public ModelZombie() {
        this(0.0F, false);
    }

    protected ModelZombie(float par0, float par1, int par2, int par3) {
        super(par0, par1, par2, par3);
    }

    public ModelZombie(float par0, boolean par1) {
        super(par0, 0.0F, 64, par1 ? 32 : 64);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        super.setRotationAngles(par0, par1, par2, par3, par4, par5, par6);
        float var8 = MathHelper.sin(this.swingProgress * (float) Math.PI);
        float var9 = MathHelper.sin(
            (1.0F - (1.0F - this.swingProgress) * (1.0F - this.swingProgress)) * (float) Math.PI
        );
        this.bipedRightArm.rotateAngleZ = 0.0F;
        this.bipedLeftArm.rotateAngleZ = 0.0F;
        this.bipedRightArm.rotateAngleY = -(0.1F - var8 * 0.6F);
        this.bipedLeftArm.rotateAngleY = 0.1F - var8 * 0.6F;
        this.bipedRightArm.rotateAngleX = (float) (-Math.PI / 2);
        this.bipedLeftArm.rotateAngleX = (float) (-Math.PI / 2);
        this.bipedRightArm.rotateAngleX -= var8 * 1.2F - var9 * 0.4F;
        this.bipedLeftArm.rotateAngleX -= var8 * 1.2F - var9 * 0.4F;
        this.bipedRightArm.rotateAngleZ = this.bipedRightArm.rotateAngleZ
            + (MathHelper.cos(par2 * 0.09F) * 0.05F + 0.05F);
        this.bipedLeftArm.rotateAngleZ = this.bipedLeftArm.rotateAngleZ
            - (MathHelper.cos(par2 * 0.09F) * 0.05F + 0.05F);
        this.bipedRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX + MathHelper.sin(par2 * 0.067F) * 0.05F;
        this.bipedLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX - MathHelper.sin(par2 * 0.067F) * 0.05F;
    }
}
