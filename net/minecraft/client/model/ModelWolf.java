package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.util.MathHelper;

public class ModelWolf extends ModelBase {
    public ModelRenderer wolfHeadMain;
    public ModelRenderer wolfBody;
    public ModelRenderer wolfLeg1;
    public ModelRenderer wolfLeg2;
    public ModelRenderer wolfLeg3;
    public ModelRenderer wolfLeg4;
    ModelRenderer wolfTail;
    ModelRenderer wolfMane;

    public ModelWolf() {
        float var1 = 0.0F;
        float var2 = 13.5F;
        this.wolfHeadMain = new ModelRenderer(this, 0, 0);
        this.wolfHeadMain.addBox(-3.0F, -3.0F, -2.0F, 6, 6, 4, var1);
        this.wolfHeadMain.setRotationPoint(-1.0F, var2, -7.0F);
        this.wolfBody = new ModelRenderer(this, 18, 14);
        this.wolfBody.addBox(-4.0F, -2.0F, -3.0F, 6, 9, 6, var1);
        this.wolfBody.setRotationPoint(0.0F, 14.0F, 2.0F);
        this.wolfMane = new ModelRenderer(this, 21, 0);
        this.wolfMane.addBox(-4.0F, -3.0F, -3.0F, 8, 6, 7, var1);
        this.wolfMane.setRotationPoint(-1.0F, 14.0F, 2.0F);
        this.wolfLeg1 = new ModelRenderer(this, 0, 18);
        this.wolfLeg1.addBox(-1.0F, 0.0F, -1.0F, 2, 8, 2, var1);
        this.wolfLeg1.setRotationPoint(-2.5F, 16.0F, 7.0F);
        this.wolfLeg2 = new ModelRenderer(this, 0, 18);
        this.wolfLeg2.addBox(-1.0F, 0.0F, -1.0F, 2, 8, 2, var1);
        this.wolfLeg2.setRotationPoint(0.5F, 16.0F, 7.0F);
        this.wolfLeg3 = new ModelRenderer(this, 0, 18);
        this.wolfLeg3.addBox(-1.0F, 0.0F, -1.0F, 2, 8, 2, var1);
        this.wolfLeg3.setRotationPoint(-2.5F, 16.0F, -4.0F);
        this.wolfLeg4 = new ModelRenderer(this, 0, 18);
        this.wolfLeg4.addBox(-1.0F, 0.0F, -1.0F, 2, 8, 2, var1);
        this.wolfLeg4.setRotationPoint(0.5F, 16.0F, -4.0F);
        this.wolfTail = new ModelRenderer(this, 9, 18);
        this.wolfTail.addBox(-1.0F, 0.0F, -1.0F, 2, 8, 2, var1);
        this.wolfTail.setRotationPoint(-1.0F, 12.0F, 8.0F);
        this.wolfHeadMain.setTextureOffset(16, 14).addBox(-3.0F, -5.0F, 0.0F, 2, 2, 1, var1);
        this.wolfHeadMain.setTextureOffset(16, 14).addBox(1.0F, -5.0F, 0.0F, 2, 2, 1, var1);
        this.wolfHeadMain.setTextureOffset(0, 10).addBox(-1.5F, 0.0F, -5.0F, 3, 3, 4, var1);
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        super.render(par0, par1, par2, par3, par4, par5, par6);
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        if (this.isChild) {
            float var8 = 2.0F;
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0F, 5.0F * par6, 2.0F * par6);
            this.wolfHeadMain.renderWithRotation(par6);
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
            GlStateManager.scale(1.0F / var8, 1.0F / var8, 1.0F / var8);
            GlStateManager.translate(0.0F, 24.0F * par6, 0.0F);
            this.wolfBody.render(par6);
            this.wolfLeg1.render(par6);
            this.wolfLeg2.render(par6);
            this.wolfLeg3.render(par6);
            this.wolfLeg4.render(par6);
            this.wolfTail.renderWithRotation(par6);
            this.wolfMane.render(par6);
            GlStateManager.popMatrix();
        } else {
            this.wolfHeadMain.renderWithRotation(par6);
            this.wolfBody.render(par6);
            this.wolfLeg1.render(par6);
            this.wolfLeg2.render(par6);
            this.wolfLeg3.render(par6);
            this.wolfLeg4.render(par6);
            this.wolfTail.renderWithRotation(par6);
            this.wolfMane.render(par6);
        }
    }

    @Override
    public void setLivingAnimations(EntityLivingBase par0, float par1, float par2, float par3) {
        EntityWolf var5 = (EntityWolf)par0;
        if (var5.isAngry()) {
            this.wolfTail.rotateAngleY = 0.0F;
        } else {
            this.wolfTail.rotateAngleY = MathHelper.cos(par1 * 0.6662F) * 1.4F * par2;
        }

        if (var5.isSitting()) {
            this.wolfMane.setRotationPoint(-1.0F, 16.0F, -3.0F);
            this.wolfMane.rotateAngleX = (float) (Math.PI * 2.0 / 5.0);
            this.wolfMane.rotateAngleY = 0.0F;
            this.wolfBody.setRotationPoint(0.0F, 18.0F, 0.0F);
            this.wolfBody.rotateAngleX = (float) (Math.PI / 4);
            this.wolfTail.setRotationPoint(-1.0F, 21.0F, 6.0F);
            this.wolfLeg1.setRotationPoint(-2.5F, 22.0F, 2.0F);
            this.wolfLeg1.rotateAngleX = (float) (Math.PI * 3.0 / 2.0);
            this.wolfLeg2.setRotationPoint(0.5F, 22.0F, 2.0F);
            this.wolfLeg2.rotateAngleX = (float) (Math.PI * 3.0 / 2.0);
            this.wolfLeg3.rotateAngleX = 5.811947F;
            this.wolfLeg3.setRotationPoint(-2.49F, 17.0F, -4.0F);
            this.wolfLeg4.rotateAngleX = 5.811947F;
            this.wolfLeg4.setRotationPoint(0.51F, 17.0F, -4.0F);
        } else {
            this.wolfBody.setRotationPoint(0.0F, 14.0F, 2.0F);
            this.wolfBody.rotateAngleX = (float) (Math.PI / 2);
            this.wolfMane.setRotationPoint(-1.0F, 14.0F, -3.0F);
            this.wolfMane.rotateAngleX = this.wolfBody.rotateAngleX;
            this.wolfTail.setRotationPoint(-1.0F, 12.0F, 8.0F);
            this.wolfLeg1.setRotationPoint(-2.5F, 16.0F, 7.0F);
            this.wolfLeg2.setRotationPoint(0.5F, 16.0F, 7.0F);
            this.wolfLeg3.setRotationPoint(-2.5F, 16.0F, -4.0F);
            this.wolfLeg4.setRotationPoint(0.5F, 16.0F, -4.0F);
            this.wolfLeg1.rotateAngleX = MathHelper.cos(par1 * 0.6662F) * 1.4F * par2;
            this.wolfLeg2.rotateAngleX = MathHelper.cos(par1 * 0.6662F + (float) Math.PI) * 1.4F * par2;
            this.wolfLeg3.rotateAngleX = MathHelper.cos(par1 * 0.6662F + (float) Math.PI) * 1.4F * par2;
            this.wolfLeg4.rotateAngleX = MathHelper.cos(par1 * 0.6662F) * 1.4F * par2;
        }

        this.wolfHeadMain.rotateAngleZ = var5.getInterestedAngle(par3) + var5.getShakeAngle(par3, 0.0F);
        this.wolfMane.rotateAngleZ = var5.getShakeAngle(par3, -0.08F);
        this.wolfBody.rotateAngleZ = var5.getShakeAngle(par3, -0.16F);
        this.wolfTail.rotateAngleZ = var5.getShakeAngle(par3, -0.2F);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        super.setRotationAngles(par0, par1, par2, par3, par4, par5, par6);
        this.wolfHeadMain.rotateAngleX = par4 / (180.0F / (float)Math.PI);
        this.wolfHeadMain.rotateAngleY = par3 / (180.0F / (float)Math.PI);
        this.wolfTail.rotateAngleX = par2;
    }
}
