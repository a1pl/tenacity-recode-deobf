package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMagmaCube;

public class ModelMagmaCube extends ModelBase {
    ModelRenderer[] segments = new ModelRenderer[8];
    ModelRenderer core;

    public ModelMagmaCube() {
        for (int var1 = 0; var1 < this.segments.length; var1++) {
            byte var2 = 0;
            int var3 = var1;
            if (var1 == 2) {
                var2 = 24;
                var3 = 10;
            } else if (var1 == 3) {
                var2 = 24;
                var3 = 19;
            }

            this.segments[var1] = new ModelRenderer(this, var2, var3);
            this.segments[var1].addBox(-4.0F, 16 + var1, -4.0F, 8, 1, 8);
        }

        this.core = new ModelRenderer(this, 0, 16);
        this.core.addBox(-2.0F, 18.0F, -2.0F, 4, 4, 4);
    }

    @Override
    public void setLivingAnimations(EntityLivingBase par0, float par1, float par2, float par3) {
        EntityMagmaCube var5 = (EntityMagmaCube)par0;
        float var6 = var5.prevSquishFactor + (var5.squishFactor - var5.prevSquishFactor) * par3;
        if (var6 < 0.0F) {
            var6 = 0.0F;
        }

        for (int var7 = 0; var7 < this.segments.length; var7++) {
            this.segments[var7].rotationPointY = -(4 - var7) * var6 * 1.7F;
        }
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        this.core.render(par6);

        for (int var8 = 0; var8 < this.segments.length; var8++) {
            this.segments[var8].render(par6);
        }
    }
}
