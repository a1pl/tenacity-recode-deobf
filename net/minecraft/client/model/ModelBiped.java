package net.minecraft.client.model;

import dev.tenacity.module.impl.display.TargetHUDMod;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelBiped extends ModelBase {
    public ModelRenderer bipedHead;
    public ModelRenderer bipedHeadwear;
    public ModelRenderer bipedBody;
    public ModelRenderer bipedRightArm;
    public ModelRenderer bipedLeftArm;
    public ModelRenderer bipedRightLeg;
    public ModelRenderer bipedLeftLeg;
    public int heldItemLeft;
    public int heldItemRight;
    public boolean isSneak;
    public boolean aimedBow;

    public ModelBiped() {
        this(0.0F);
    }

    public ModelBiped(float par0) {
        this(par0, 0.0F, 64, 32);
    }

    public ModelBiped(float par0, float par1, int par2, int par3) {
        this.textureWidth = par2;
        this.textureHeight = par3;
        this.bipedHead = new ModelRenderer(this, 0, 0);
        this.bipedHead.addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8, par0);
        this.bipedHead.setRotationPoint(0.0F, 0.0F + par1, 0.0F);
        this.bipedHeadwear = new ModelRenderer(this, 32, 0);
        this.bipedHeadwear.addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8, par0 + 0.5F);
        this.bipedHeadwear.setRotationPoint(0.0F, 0.0F + par1, 0.0F);
        this.bipedBody = new ModelRenderer(this, 16, 16);
        this.bipedBody.addBox(-4.0F, 0.0F, -2.0F, 8, 12, 4, par0);
        this.bipedBody.setRotationPoint(0.0F, 0.0F + par1, 0.0F);
        this.bipedRightArm = new ModelRenderer(this, 40, 16);
        this.bipedRightArm.addBox(-3.0F, -2.0F, -2.0F, 4, 12, 4, par0);
        this.bipedRightArm.setRotationPoint(-5.0F, 2.0F + par1, 0.0F);
        this.bipedLeftArm = new ModelRenderer(this, 40, 16);
        this.bipedLeftArm.mirror = true;
        this.bipedLeftArm.addBox(-1.0F, -2.0F, -2.0F, 4, 12, 4, par0);
        this.bipedLeftArm.setRotationPoint(5.0F, 2.0F + par1, 0.0F);
        this.bipedRightLeg = new ModelRenderer(this, 0, 16);
        this.bipedRightLeg.addBox(-2.0F, 0.0F, -2.0F, 4, 12, 4, par0);
        this.bipedRightLeg.setRotationPoint(-1.9F, 12.0F + par1, 0.0F);
        this.bipedLeftLeg = new ModelRenderer(this, 0, 16);
        this.bipedLeftLeg.mirror = true;
        this.bipedLeftLeg.addBox(-2.0F, 0.0F, -2.0F, 4, 12, 4, par0);
        this.bipedLeftLeg.setRotationPoint(1.9F, 12.0F + par1, 0.0F);
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        GlStateManager.pushMatrix();
        if (this.isChild) {
            float var8 = 2.0F;
            GlStateManager.scale(1.5F / var8, 1.5F / var8, 1.5F / var8);
            GlStateManager.translate(0.0F, 16.0F * par6, 0.0F);
            this.bipedHead.render(par6);
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
            GlStateManager.scale(1.0F / var8, 1.0F / var8, 1.0F / var8);
            GlStateManager.translate(0.0F, 24.0F * par6, 0.0F);
            this.bipedBody.render(par6);
            this.bipedRightArm.render(par6);
            this.bipedLeftArm.render(par6);
            this.bipedRightLeg.render(par6);
            this.bipedLeftLeg.render(par6);
            this.bipedHeadwear.render(par6);
        } else {
            if (par0.isSneaking()) {
                GlStateManager.translate(0.0F, 0.2F, 0.0F);
            }

            this.bipedHead.render(par6);
            this.bipedBody.render(par6);
            this.bipedRightArm.render(par6);
            this.bipedLeftArm.render(par6);
            this.bipedRightLeg.render(par6);
            this.bipedLeftLeg.render(par6);
            this.bipedHeadwear.render(par6);
        }

        GlStateManager.popMatrix();
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        par0 = TargetHUDMod.renderLayers ? par0 : 0.0F;
        par1 = TargetHUDMod.renderLayers ? par1 : 0.0F;
        this.bipedHead.rotateAngleY = par3 / (180.0F / (float)Math.PI);
        this.bipedHead.rotateAngleX = par4 / (180.0F / (float)Math.PI);
        this.bipedRightArm.rotateAngleX = MathHelper.cos(par0 * 0.6662F + (float) Math.PI) * 2.0F * par1 * 0.5F;
        this.bipedLeftArm.rotateAngleX = MathHelper.cos(par0 * 0.6662F) * 2.0F * par1 * 0.5F;
        this.bipedRightArm.rotateAngleZ = 0.0F;
        this.bipedLeftArm.rotateAngleZ = 0.0F;
        this.bipedRightLeg.rotateAngleX = MathHelper.cos(par0 * 0.6662F) * 1.4F * par1;
        this.bipedLeftLeg.rotateAngleX = MathHelper.cos(par0 * 0.6662F + (float) Math.PI) * 1.4F * par1;
        this.bipedRightLeg.rotateAngleY = 0.0F;
        this.bipedLeftLeg.rotateAngleY = 0.0F;
        if (this.isRiding) {
            this.bipedRightArm.rotateAngleX += (float) (-Math.PI / 5);
            this.bipedLeftArm.rotateAngleX += (float) (-Math.PI / 5);
            this.bipedRightLeg.rotateAngleX = (float) (-Math.PI * 2.0 / 5.0);
            this.bipedLeftLeg.rotateAngleX = (float) (-Math.PI * 2.0 / 5.0);
            this.bipedRightLeg.rotateAngleY = (float) (Math.PI / 10);
            this.bipedLeftLeg.rotateAngleY = (float) (-Math.PI / 10);
        }

        if (this.heldItemLeft != 0) {
            this.bipedLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX * 0.5F
                - (float) (Math.PI / 10) * this.heldItemLeft;
        }

        this.bipedRightArm.rotateAngleY = 0.0F;
        this.bipedRightArm.rotateAngleZ = 0.0F;
        switch (this.heldItemRight) {
            case 0:
            case 2:
            default:
                break;
            case 1:
                this.bipedRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX * 0.5F
                    - (float) (Math.PI / 10) * this.heldItemRight;
                break;
            case 3:
                this.bipedRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX * 0.5F
                    - (float) (Math.PI / 10) * this.heldItemRight;
                this.bipedRightArm.rotateAngleY = (float) (-Math.PI / 6);
        }

        this.bipedLeftArm.rotateAngleY = 0.0F;
        if (this.swingProgress > -9990.0F) {
            float var8 = TargetHUDMod.renderLayers ? this.swingProgress : 0.0F;
            float var9 = var8;
            this.bipedBody.rotateAngleY = MathHelper.sin(MathHelper.sqrt_float(var9) * (float) Math.PI * 2.0F) * 0.2F;
            this.bipedRightArm.rotationPointZ = MathHelper.sin(this.bipedBody.rotateAngleY) * 5.0F;
            this.bipedRightArm.rotationPointX = -MathHelper.cos(this.bipedBody.rotateAngleY) * 5.0F;
            this.bipedLeftArm.rotationPointZ = -MathHelper.sin(this.bipedBody.rotateAngleY) * 5.0F;
            this.bipedLeftArm.rotationPointX = MathHelper.cos(this.bipedBody.rotateAngleY) * 5.0F;
            this.bipedRightArm.rotateAngleY = this.bipedRightArm.rotateAngleY + this.bipedBody.rotateAngleY;
            this.bipedLeftArm.rotateAngleY = this.bipedLeftArm.rotateAngleY + this.bipedBody.rotateAngleY;
            this.bipedLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX + this.bipedBody.rotateAngleY;
            var9 = 1.0F - var8;
            var9 *= var9;
            var9 *= var9;
            var9 = 1.0F - var9;
            float var10 = MathHelper.sin(var9 * (float) Math.PI);
            float var11 = MathHelper.sin(var8 * (float) Math.PI) * -(this.bipedHead.rotateAngleX - 0.7F) * 0.75F;
            this.bipedRightArm.rotateAngleX = (float)(this.bipedRightArm.rotateAngleX - (var10 * 1.2 + var11));
            this.bipedRightArm.rotateAngleY = this.bipedRightArm.rotateAngleY + this.bipedBody.rotateAngleY * 2.0F;
            this.bipedRightArm.rotateAngleZ = this.bipedRightArm.rotateAngleZ
                + MathHelper.sin(var8 * (float) Math.PI) * -0.4F;
        }

        if (this.isSneak) {
            this.bipedBody.rotateAngleX = 0.5F;
            this.bipedRightArm.rotateAngleX += 0.4F;
            this.bipedLeftArm.rotateAngleX += 0.4F;
            this.bipedRightLeg.rotationPointZ = 4.0F;
            this.bipedLeftLeg.rotationPointZ = 4.0F;
            this.bipedRightLeg.rotationPointY = 9.0F;
            this.bipedLeftLeg.rotationPointY = 9.0F;
            this.bipedHead.rotationPointY = 1.0F;
        } else {
            this.bipedBody.rotateAngleX = 0.0F;
            this.bipedRightLeg.rotationPointZ = 0.1F;
            this.bipedLeftLeg.rotationPointZ = 0.1F;
            this.bipedRightLeg.rotationPointY = 12.0F;
            this.bipedLeftLeg.rotationPointY = 12.0F;
            this.bipedHead.rotationPointY = 0.0F;
        }

        this.bipedRightArm.rotateAngleZ = this.bipedRightArm.rotateAngleZ
            + (MathHelper.cos(par2 * 0.09F) * 0.05F + 0.05F);
        this.bipedLeftArm.rotateAngleZ = this.bipedLeftArm.rotateAngleZ
            - (MathHelper.cos(par2 * 0.09F) * 0.05F + 0.05F);
        this.bipedRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX + MathHelper.sin(par2 * 0.067F) * 0.05F;
        this.bipedLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX - MathHelper.sin(par2 * 0.067F) * 0.05F;
        if (this.aimedBow) {
            float var14 = 0.0F;
            float var19 = 0.0F;
            this.bipedRightArm.rotateAngleZ = 0.0F;
            this.bipedLeftArm.rotateAngleZ = 0.0F;
            this.bipedRightArm.rotateAngleY = -(0.1F - var14 * 0.6F) + this.bipedHead.rotateAngleY;
            this.bipedLeftArm.rotateAngleY = 0.1F - var14 * 0.6F + this.bipedHead.rotateAngleY + 0.4F;
            this.bipedRightArm.rotateAngleX = (float) (-Math.PI / 2) + this.bipedHead.rotateAngleX;
            this.bipedLeftArm.rotateAngleX = (float) (-Math.PI / 2) + this.bipedHead.rotateAngleX;
            this.bipedRightArm.rotateAngleX -= var14 * 1.2F - var19 * 0.4F;
            this.bipedLeftArm.rotateAngleX -= var14 * 1.2F - var19 * 0.4F;
            this.bipedRightArm.rotateAngleZ = this.bipedRightArm.rotateAngleZ
                + (MathHelper.cos(par2 * 0.09F) * 0.05F + 0.05F);
            this.bipedLeftArm.rotateAngleZ = this.bipedLeftArm.rotateAngleZ
                - (MathHelper.cos(par2 * 0.09F) * 0.05F + 0.05F);
            this.bipedRightArm.rotateAngleX = this.bipedRightArm.rotateAngleX + MathHelper.sin(par2 * 0.067F) * 0.05F;
            this.bipedLeftArm.rotateAngleX = this.bipedLeftArm.rotateAngleX - MathHelper.sin(par2 * 0.067F) * 0.05F;
        }

        copyModelAngles(this.bipedHead, this.bipedHeadwear);
    }

    @Override
    public void setModelAttributes(ModelBase par0) {
        super.setModelAttributes(par0);
        if (par0 instanceof ModelBiped) {
            ModelBiped var2 = (ModelBiped)par0;
            this.heldItemLeft = var2.heldItemLeft;
            this.heldItemRight = var2.heldItemRight;
            this.isSneak = var2.isSneak;
            this.aimedBow = var2.aimedBow;
        }
    }

    public void setInvisible(boolean par0) {
        this.bipedHead.showModel = par0;
        this.bipedHeadwear.showModel = par0;
        this.bipedBody.showModel = par0;
        this.bipedRightArm.showModel = par0;
        this.bipedLeftArm.showModel = par0;
        this.bipedRightLeg.showModel = par0;
        this.bipedLeftLeg.showModel = par0;
    }

    public void postRenderArm(float par0) {
        this.bipedRightArm.postRender(par0);
    }
}
