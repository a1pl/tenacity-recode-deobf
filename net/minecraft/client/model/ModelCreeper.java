package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelCreeper extends ModelBase {
    public ModelRenderer head;
    public ModelRenderer creeperArmor;
    public ModelRenderer body;
    public ModelRenderer leg1;
    public ModelRenderer leg2;
    public ModelRenderer leg3;
    public ModelRenderer leg4;

    public ModelCreeper() {
        this(0.0F);
    }

    public ModelCreeper(float par0) {
        byte var2 = 6;
        this.head = new ModelRenderer(this, 0, 0);
        this.head.addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8, par0);
        this.head.setRotationPoint(0.0F, var2, 0.0F);
        this.creeperArmor = new ModelRenderer(this, 32, 0);
        this.creeperArmor.addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8, par0 + 0.5F);
        this.creeperArmor.setRotationPoint(0.0F, var2, 0.0F);
        this.body = new ModelRenderer(this, 16, 16);
        this.body.addBox(-4.0F, 0.0F, -2.0F, 8, 12, 4, par0);
        this.body.setRotationPoint(0.0F, var2, 0.0F);
        this.leg1 = new ModelRenderer(this, 0, 16);
        this.leg1.addBox(-2.0F, 0.0F, -2.0F, 4, 6, 4, par0);
        this.leg1.setRotationPoint(-2.0F, 12 + var2, 4.0F);
        this.leg2 = new ModelRenderer(this, 0, 16);
        this.leg2.addBox(-2.0F, 0.0F, -2.0F, 4, 6, 4, par0);
        this.leg2.setRotationPoint(2.0F, 12 + var2, 4.0F);
        this.leg3 = new ModelRenderer(this, 0, 16);
        this.leg3.addBox(-2.0F, 0.0F, -2.0F, 4, 6, 4, par0);
        this.leg3.setRotationPoint(-2.0F, 12 + var2, -4.0F);
        this.leg4 = new ModelRenderer(this, 0, 16);
        this.leg4.addBox(-2.0F, 0.0F, -2.0F, 4, 6, 4, par0);
        this.leg4.setRotationPoint(2.0F, 12 + var2, -4.0F);
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        this.head.render(par6);
        this.body.render(par6);
        this.leg1.render(par6);
        this.leg2.render(par6);
        this.leg3.render(par6);
        this.leg4.render(par6);
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        this.head.rotateAngleY = par3 / (180.0F / (float)Math.PI);
        this.head.rotateAngleX = par4 / (180.0F / (float)Math.PI);
        this.leg1.rotateAngleX = MathHelper.cos(par0 * 0.6662F) * 1.4F * par1;
        this.leg2.rotateAngleX = MathHelper.cos(par0 * 0.6662F + (float) Math.PI) * 1.4F * par1;
        this.leg3.rotateAngleX = MathHelper.cos(par0 * 0.6662F + (float) Math.PI) * 1.4F * par1;
        this.leg4.rotateAngleX = MathHelper.cos(par0 * 0.6662F) * 1.4F * par1;
    }
}
