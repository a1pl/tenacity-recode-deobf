package net.minecraft.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelEnderMite extends ModelBase {
    private static final int[][] field_178716_a = new int[][]{{4, 3, 2}, {6, 4, 5}, {3, 3, 1}, {1, 2, 1}};
    private static final int[][] field_178714_b = new int[][]{{0, 0}, {0, 5}, {0, 14}, {0, 18}};
    private static final int field_178715_c = field_178716_dev.tenacity.length;
    private final ModelRenderer[] field_178713_d = new ModelRenderer[field_178715_c];

    public ModelEnderMite() {
        float var1 = -3.5F;

        for (int var2 = 0; var2 < this.field_178713_d.length; var2++) {
            this.field_178713_d[var2] = new ModelRenderer(this, field_178714_b[var2][0], field_178714_b[var2][1]);
            this.field_178713_d[var2]
                .addBox(
                    field_178716_a[var2][0] * -0.5F,
                    0.0F,
                    field_178716_a[var2][2] * -0.5F,
                    field_178716_a[var2][0],
                    field_178716_a[var2][1],
                    field_178716_a[var2][2]
                );
            this.field_178713_d[var2].setRotationPoint(0.0F, 24 - field_178716_a[var2][1], var1);
            if (var2 < this.field_178713_d.length - 1) {
                var1 += (field_178716_a[var2][2] + field_178716_a[var2 + 1][2]) * 0.5F;
            }
        }
    }

    @Override
    public void render(Entity par0, float par1, float par2, float par3, float par4, float par5, float par6) {
        this.setRotationAngles(par1, par2, par3, par4, par5, par6, par0);

        for (int var8 = 0; var8 < this.field_178713_d.length; var8++) {
            this.field_178713_d[var8].render(par6);
        }
    }

    @Override
    public void setRotationAngles(float par0, float par1, float par2, float par3, float par4, float par5, Entity par6) {
        for (int var8 = 0; var8 < this.field_178713_d.length; var8++) {
            this.field_178713_d[var8].rotateAngleY = MathHelper.cos(par2 * 0.9F + var8 * 0.15F * (float) Math.PI)
                * (float) Math.PI
                * 0.01F
                * (1 + Math.abs(var8 - 2));
            this.field_178713_d[var8].rotationPointX = MathHelper.sin(par2 * 0.9F + var8 * 0.15F * (float) Math.PI)
                * (float) Math.PI
                * 0.1F
                * Math.abs(var8 - 2);
        }
    }
}
