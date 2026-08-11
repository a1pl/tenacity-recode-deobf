package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class ModelLeashKnot extends ModelBase {
    public ModelRenderer field_110723_a;

    public ModelLeashKnot() {
        this(0, 0, 32, 32);
    }

    public ModelLeashKnot(int par0, int par1, int par2, int par3) {
        this.textureWidth = par2;
        this.textureHeight = par3;
        this.field_110723_a = new ModelRenderer(this, par0, par1);
        this.field_110723_dev.tenacity.addBox(-3.0F, -6.0F, -3.0F, 6, 8, 6, 0.0F);
        this.field_110723_dev.tenacity.setRotationPoint(0.0F, 0.0F, 0.0F);
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        this.field_110723_dev.tenacity.render(par6);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        super.setRotationAngles(par0, par1, par2, par3, par4, par5, par6);
        this.field_110723_dev.tenacity.rotateAngleY = par3 / (180.0F / (float)Math.PI);
        this.field_110723_dev.tenacity.rotateAngleX = par4 / (180.0F / (float)Math.PI);
    }
}
