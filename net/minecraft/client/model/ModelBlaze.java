package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelBlaze extends ModelBase {
    private ModelRenderer[] blazeSticks = new ModelRenderer[12];
    private ModelRenderer blazeHead;

    public ModelBlaze() {
        for (int var1 = 0; var1 < this.blazeSticks.length; var1++) {
            this.blazeSticks[var1] = new ModelRenderer(this, 0, 16);
            this.blazeSticks[var1].addBox(0.0F, 0.0F, 0.0F, 2, 8, 2);
        }

        this.blazeHead = new ModelRenderer(this, 0, 0);
        this.blazeHead.addBox(-4.0F, -4.0F, -4.0F, 8, 8, 8);
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);
        this.blazeHead.render(par6);

        for (int var8 = 0; var8 < this.blazeSticks.length; var8++) {
            this.blazeSticks[var8].render(par6);
        }
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        float var8 = par2 * (float) Math.PI * -0.1F;

        for (int var9 = 0; var9 < 4; var9++) {
            this.blazeSticks[var9].rotationPointY = -2.0F + MathHelper.cos((var9 * 2 + par2) * 0.25F);
            this.blazeSticks[var9].rotationPointX = MathHelper.cos(var8) * 9.0F;
            this.blazeSticks[var9].rotationPointZ = MathHelper.sin(var8) * 9.0F;
            var8++;
        }

        var8 = (float) (Math.PI / 4) + par2 * (float) Math.PI * 0.03F;

        for (int var12 = 4; var12 < 8; var12++) {
            this.blazeSticks[var12].rotationPointY = 2.0F + MathHelper.cos((var12 * 2 + par2) * 0.25F);
            this.blazeSticks[var12].rotationPointX = MathHelper.cos(var8) * 7.0F;
            this.blazeSticks[var12].rotationPointZ = MathHelper.sin(var8) * 7.0F;
            var8++;
        }

        var8 = 0.47123894F + par2 * (float) Math.PI * -0.05F;

        for (int var13 = 8; var13 < 12; var13++) {
            this.blazeSticks[var13].rotationPointY = 11.0F + MathHelper.cos((var13 * 1.5F + par2) * 0.5F);
            this.blazeSticks[var13].rotationPointX = MathHelper.cos(var8) * 5.0F;
            this.blazeSticks[var13].rotationPointZ = MathHelper.sin(var8) * 5.0F;
            var8++;
        }

        this.blazeHead.rotateAngleY = par3 / (180.0F / (float)Math.PI);
        this.blazeHead.rotateAngleX = par4 / (180.0F / (float)Math.PI);
    }
}
