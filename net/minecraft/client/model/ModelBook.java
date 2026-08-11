package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelBook extends ModelBase {
    public ModelRenderer coverRight = new ModelRenderer(this)
        .setTextureOffset(0, 0)
        .addBox(-6.0F, -5.0F, 0.0F, 6, 10, 0);
    public ModelRenderer coverLeft = new ModelRenderer(this)
        .setTextureOffset(16, 0)
        .addBox(0.0F, -5.0F, 0.0F, 6, 10, 0);
    public ModelRenderer pagesRight = new ModelRenderer(this)
        .setTextureOffset(0, 10)
        .addBox(0.0F, -4.0F, -0.99F, 5, 8, 1);
    public ModelRenderer pagesLeft = new ModelRenderer(this)
        .setTextureOffset(12, 10)
        .addBox(0.0F, -4.0F, -0.01F, 5, 8, 1);
    public ModelRenderer flippingPageRight = new ModelRenderer(this)
        .setTextureOffset(24, 10)
        .addBox(0.0F, -4.0F, 0.0F, 5, 8, 0);
    public ModelRenderer flippingPageLeft = new ModelRenderer(this)
        .setTextureOffset(24, 10)
        .addBox(0.0F, -4.0F, 0.0F, 5, 8, 0);
    public ModelRenderer bookSpine = new ModelRenderer(this)
        .setTextureOffset(12, 0)
        .addBox(-1.0F, -5.0F, 0.0F, 2, 10, 0);

    public ModelBook() {
        this.coverRight.setRotationPoint(0.0F, 0.0F, -1.0F);
        this.coverLeft.setRotationPoint(0.0F, 0.0F, 1.0F);
        this.bookSpine.rotateAngleY = (float) (Math.PI / 2);
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        this.coverRight.render(par6);
        this.coverLeft.render(par6);
        this.bookSpine.render(par6);
        this.pagesRight.render(par6);
        this.pagesLeft.render(par6);
        this.flippingPageRight.render(par6);
        this.flippingPageLeft.render(par6);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        float var8 = (MathHelper.sin(par0 * 0.02F) * 0.1F + 1.25F) * par3;
        this.coverRight.rotateAngleY = (float) Math.PI + var8;
        this.coverLeft.rotateAngleY = -var8;
        this.pagesRight.rotateAngleY = var8;
        this.pagesLeft.rotateAngleY = -var8;
        this.flippingPageRight.rotateAngleY = var8 - var8 * 2.0F * par1;
        this.flippingPageLeft.rotateAngleY = var8 - var8 * 2.0F * par2;
        this.pagesRight.rotationPointX = MathHelper.sin(var8);
        this.pagesLeft.rotationPointX = MathHelper.sin(var8);
        this.flippingPageRight.rotationPointX = MathHelper.sin(var8);
        this.flippingPageLeft.rotationPointX = MathHelper.sin(var8);
    }
}
