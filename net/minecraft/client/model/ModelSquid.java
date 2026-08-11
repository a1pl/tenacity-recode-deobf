package net.minecraft.client.model;

import net.minecraft.entity.Entity;

public class ModelSquid extends ModelBase {
    ModelRenderer squidBody;
    ModelRenderer[] squidTentacles = new ModelRenderer[8];

    public ModelSquid() {
        byte var1 = -16;
        this.squidBody = new ModelRenderer(this, 0, 0);
        this.squidBody.addBox(-6.0F, -8.0F, -6.0F, 12, 16, 12);
        this.squidBody.rotationPointY += 24 + var1;

        for (int var2 = 0; var2 < this.squidTentacles.length; var2++) {
            this.squidTentacles[var2] = new ModelRenderer(this, 48, 0);
            double var3 = var2 * Math.PI * 2.0 / this.squidTentacles.length;
            float var5 = (float)Math.cos(var3) * 5.0F;
            float var6 = (float)Math.sin(var3) * 5.0F;
            this.squidTentacles[var2].addBox(-1.0F, 0.0F, -1.0F, 2, 18, 2);
            this.squidTentacles[var2].rotationPointX = var5;
            this.squidTentacles[var2].rotationPointZ = var6;
            this.squidTentacles[var2].rotationPointY = 31 + var1;
            var3 = var2 * Math.PI * -2.0 / this.squidTentacles.length + (Math.PI / 2);
            this.squidTentacles[var2].rotateAngleY = (float)var3;
        }
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        for (ModelRenderer var11 : this.squidTentacles) {
            var11.rotateAngleX = par2;
        }
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        this.squidBody.render(par6);

        for (int var8 = 0; var8 < this.squidTentacles.length; var8++) {
            this.squidTentacles[var8].render(par6);
        }
    }
}
