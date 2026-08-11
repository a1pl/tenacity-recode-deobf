package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class ModelEnderman extends ModelBiped {
    public boolean isCarrying;
    public boolean isAttacking;

    public ModelEnderman(float par0) {
        super(0.0F, -14.0F, 64, 32);
        float var2 = -14.0F;
        this.bipedHeadwear = new ModelRenderer(this, 0, 16);
        this.bipedHeadwear.addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8, par0 - 0.5F);
        this.bipedHeadwear.setRotationPoint(0.0F, 0.0F + var2, 0.0F);
        this.bipedBody = new ModelRenderer(this, 32, 16);
        this.bipedBody.addBox(-4.0F, 0.0F, -2.0F, 8, 12, 4, par0);
        this.bipedBody.setRotationPoint(0.0F, 0.0F + var2, 0.0F);
        this.bipedRightArm = new ModelRenderer(this, 56, 0);
        this.bipedRightArm.addBox(-1.0F, -2.0F, -1.0F, 2, 30, 2, par0);
        this.bipedRightArm.setRotationPoint(-3.0F, 2.0F + var2, 0.0F);
        this.bipedLeftArm = new ModelRenderer(this, 56, 0);
        this.bipedLeftArm.mirror = true;
        this.bipedLeftArm.addBox(-1.0F, -2.0F, -1.0F, 2, 30, 2, par0);
        this.bipedLeftArm.setRotationPoint(5.0F, 2.0F + var2, 0.0F);
        this.bipedRightLeg = new ModelRenderer(this, 56, 0);
        this.bipedRightLeg.addBox(-1.0F, 0.0F, -1.0F, 2, 30, 2, par0);
        this.bipedRightLeg.setRotationPoint(-2.0F, 12.0F + var2, 0.0F);
        this.bipedLeftLeg = new ModelRenderer(this, 56, 0);
        this.bipedLeftLeg.mirror = true;
        this.bipedLeftLeg.addBox(-1.0F, 0.0F, -1.0F, 2, 30, 2, par0);
        this.bipedLeftLeg.setRotationPoint(2.0F, 12.0F + var2, 0.0F);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        super.setRotationAngles(par0, par1, par2, par3, par4, par5, par6);
        this.bipedHead.showModel = true;
        float var8 = -14.0F;
        this.bipedBody.rotateAngleX = 0.0F;
        this.bipedBody.rotationPointY = var8;
        this.bipedBody.rotationPointZ = -0.0F;
        this.bipedRightLeg.rotateAngleX -= 0.0F;
        this.bipedLeftLeg.rotateAngleX -= 0.0F;
        this.bipedRightArm.rotateAngleX = (float)(this.bipedRightArm.rotateAngleX * 0.5);
        this.bipedLeftArm.rotateAngleX = (float)(this.bipedLeftArm.rotateAngleX * 0.5);
        this.bipedRightLeg.rotateAngleX = (float)(this.bipedRightLeg.rotateAngleX * 0.5);
        this.bipedLeftLeg.rotateAngleX = (float)(this.bipedLeftLeg.rotateAngleX * 0.5);
        float var9 = 0.4F;
        if (this.bipedRightArm.rotateAngleX > var9) {
            this.bipedRightArm.rotateAngleX = var9;
        }

        if (this.bipedLeftArm.rotateAngleX > var9) {
            this.bipedLeftArm.rotateAngleX = var9;
        }

        if (this.bipedRightArm.rotateAngleX < -var9) {
            this.bipedRightArm.rotateAngleX = -var9;
        }

        if (this.bipedLeftArm.rotateAngleX < -var9) {
            this.bipedLeftArm.rotateAngleX = -var9;
        }

        if (this.bipedRightLeg.rotateAngleX > var9) {
            this.bipedRightLeg.rotateAngleX = var9;
        }

        if (this.bipedLeftLeg.rotateAngleX > var9) {
            this.bipedLeftLeg.rotateAngleX = var9;
        }

        if (this.bipedRightLeg.rotateAngleX < -var9) {
            this.bipedRightLeg.rotateAngleX = -var9;
        }

        if (this.bipedLeftLeg.rotateAngleX < -var9) {
            this.bipedLeftLeg.rotateAngleX = -var9;
        }

        if (this.isCarrying) {
            this.bipedRightArm.rotateAngleX = -0.5F;
            this.bipedLeftArm.rotateAngleX = -0.5F;
            this.bipedRightArm.rotateAngleZ = 0.05F;
            this.bipedLeftArm.rotateAngleZ = -0.05F;
        }

        this.bipedRightArm.rotationPointZ = 0.0F;
        this.bipedLeftArm.rotationPointZ = 0.0F;
        this.bipedRightLeg.rotationPointZ = 0.0F;
        this.bipedLeftLeg.rotationPointZ = 0.0F;
        this.bipedRightLeg.rotationPointY = 9.0F + var8;
        this.bipedLeftLeg.rotationPointY = 9.0F + var8;
        this.bipedHead.rotationPointZ = -0.0F;
        this.bipedHead.rotationPointY = var8 + 1.0F;
        this.bipedHeadwear.rotationPointX = this.bipedHead.rotationPointX;
        this.bipedHeadwear.rotationPointY = this.bipedHead.rotationPointY;
        this.bipedHeadwear.rotationPointZ = this.bipedHead.rotationPointZ;
        this.bipedHeadwear.rotateAngleX = this.bipedHead.rotateAngleX;
        this.bipedHeadwear.rotateAngleY = this.bipedHead.rotateAngleY;
        this.bipedHeadwear.rotateAngleZ = this.bipedHead.rotateAngleZ;
        if (this.isAttacking) {
            float var10 = 1.0F;
            this.bipedHead.rotationPointY -= var10 * 5.0F;
        }
    }
}
