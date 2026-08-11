package net.minecraft.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelQuadruped extends ModelBase {
    public ModelRenderer head = new ModelRenderer(this, 0, 0);
    public ModelRenderer body;
    public ModelRenderer leg1;
    public ModelRenderer leg2;
    public ModelRenderer leg3;
    public ModelRenderer leg4;
    protected float childYOffset = 8.0F;
    protected float childZOffset = 4.0F;

    public ModelQuadruped(int par0, float par1) {
        this.head.addBox(-4.0F, -4.0F, -8.0F, 8, 8, 8, par1);
        this.head.setRotationPoint(0.0F, 18 - par0, -6.0F);
        this.body = new ModelRenderer(this, 28, 8);
        this.body.addBox(-5.0F, -10.0F, -7.0F, 10, 16, 8, par1);
        this.body.setRotationPoint(0.0F, 17 - par0, 2.0F);
        this.leg1 = new ModelRenderer(this, 0, 16);
        this.leg1.addBox(-2.0F, 0.0F, -2.0F, 4, par0, 4, par1);
        this.leg1.setRotationPoint(-3.0F, 24 - par0, 7.0F);
        this.leg2 = new ModelRenderer(this, 0, 16);
        this.leg2.addBox(-2.0F, 0.0F, -2.0F, 4, par0, 4, par1);
        this.leg2.setRotationPoint(3.0F, 24 - par0, 7.0F);
        this.leg3 = new ModelRenderer(this, 0, 16);
        this.leg3.addBox(-2.0F, 0.0F, -2.0F, 4, par0, 4, par1);
        this.leg3.setRotationPoint(-3.0F, 24 - par0, -5.0F);
        this.leg4 = new ModelRenderer(this, 0, 16);
        this.leg4.addBox(-2.0F, 0.0F, -2.0F, 4, par0, 4, par1);
        this.leg4.setRotationPoint(3.0F, 24 - par0, -5.0F);
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        if (this.isChild) {
            float var8 = 2.0F;
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0F, this.childYOffset * par6, this.childZOffset * par6);
            this.head.render(par6);
            GlStateManager.popMatrix();
            GlStateManager.pushMatrix();
            GlStateManager.scale(1.0F / var8, 1.0F / var8, 1.0F / var8);
            GlStateManager.translate(0.0F, 24.0F * par6, 0.0F);
            this.body.render(par6);
            this.leg1.render(par6);
            this.leg2.render(par6);
            this.leg3.render(par6);
            this.leg4.render(par6);
            GlStateManager.popMatrix();
        } else {
            this.head.render(par6);
            this.body.render(par6);
            this.leg1.render(par6);
            this.leg2.render(par6);
            this.leg3.render(par6);
            this.leg4.render(par6);
        }
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        float var8 = 180.0F / (float)Math.PI;
        this.head.rotateAngleX = par4 / (180.0F / (float)Math.PI);
        this.head.rotateAngleY = par3 / (180.0F / (float)Math.PI);
        this.body.rotateAngleX = (float) (Math.PI / 2);
        this.leg1.rotateAngleX = MathHelper.cos(par0 * 0.6662F) * 1.4F * par1;
        this.leg2.rotateAngleX = MathHelper.cos(par0 * 0.6662F + (float) Math.PI) * 1.4F * par1;
        this.leg3.rotateAngleX = MathHelper.cos(par0 * 0.6662F + (float) Math.PI) * 1.4F * par1;
        this.leg4.rotateAngleX = MathHelper.cos(par0 * 0.6662F) * 1.4F * par1;
    }
}
