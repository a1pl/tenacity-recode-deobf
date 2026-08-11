package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class ModelSkeletonHead extends ModelBase {
    public ModelRenderer skeletonHead;

    public ModelSkeletonHead() {
        this(0, 35, 64, 64);
    }

    public ModelSkeletonHead(int par0, int par1, int par2, int par3) {
        this.textureWidth = par2;
        this.textureHeight = par3;
        this.skeletonHead = new ModelRenderer(this, par0, par1);
        this.skeletonHead.addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
        this.skeletonHead.setRotationPoint(0.0F, 0.0F, 0.0F);
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        this.skeletonHead.render(par6);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        super.setRotationAngles(par0, par1, par2, par3, par4, par5, par6);
        this.skeletonHead.rotateAngleY = par3 / (180.0F / (float)Math.PI);
        this.skeletonHead.rotateAngleX = par4 / (180.0F / (float)Math.PI);
    }
}
