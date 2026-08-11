package net.minecraft.client.renderer.entity;

import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.util.ResourceLocation;

public class RenderLightningBolt extends Render<EntityLightningBolt> {
    public RenderLightningBolt(RenderManager par0) {
        super(par0);
    }

    public void doRender(EntityLightningBolt par0, double par1, double par2, double par3, float par4, float par5) {
        Tessellator var10 = Tessellator.getInstance();
        WorldRenderer var11 = var10.getWorldRenderer();
        GlStateManager.disableTexture2D();
        GlStateManager.disableLighting();
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(770, 1);
        double[] var12 = new double[8];
        double[] var13 = new double[8];
        double var14 = 0.0;
        double var16 = 0.0;
        Random var18 = new Random(par0.boltVertex);

        for (int var19 = 7; var19 >= 0; var19--) {
            var12[var19] = var14;
            var13[var19] = var16;
            var14 += var18.nextInt(11) - 5;
            var16 += var18.nextInt(11) - 5;
        }

        for (int var50 = 0; var50 < 4; var50++) {
            Random var20 = new Random(par0.boltVertex);

            for (int var21 = 0; var21 < 3; var21++) {
                int var22 = 7;
                int var23 = 0;
                if (var21 > 0) {
                    var22 = 7 - var21;
                }

                if (var21 > 0) {
                    var23 = var22 - 2;
                }

                double var24 = var12[var22] - var14;
                double var26 = var13[var22] - var16;

                for (int var28 = var22; var28 >= var23; var28--) {
                    double var29 = var24;
                    double var31 = var26;
                    if (var21 == 0) {
                        var24 += var20.nextInt(11) - 5;
                        var26 += var20.nextInt(11) - 5;
                    } else {
                        var24 += var20.nextInt(31) - 15;
                        var26 += var20.nextInt(31) - 15;
                    }

                    var11.begin(5, DefaultVertexFormats.POSITION_COLOR);
                    float var33 = 0.5F;
                    float var34 = 0.45F;
                    float var35 = 0.45F;
                    float var36 = 0.5F;
                    double var37 = 0.1 + var50 * 0.2;
                    if (var21 == 0) {
                        var37 *= var28 * 0.1 + 1.0;
                    }

                    double var39 = 0.1 + var50 * 0.2;
                    if (var21 == 0) {
                        var39 *= (var28 - 1) * 0.1 + 1.0;
                    }

                    for (int var41 = 0; var41 < 5; var41++) {
                        double var42 = par1 + 0.5 - var37;
                        double var44 = par5 + 0.5 - var37;
                        if (var41 == 1 || var41 == 2) {
                            var42 += var37 * 2.0;
                        }

                        if (var41 == 2 || var41 == 3) {
                            var44 += var37 * 2.0;
                        }

                        double var46 = par1 + 0.5 - var39;
                        double var48 = par5 + 0.5 - var39;
                        if (var41 == 1 || var41 == 2) {
                            var46 += var39 * 2.0;
                        }

                        if (var41 == 2 || var41 == 3) {
                            var48 += var39 * 2.0;
                        }

                        var11.pos(var46 + var24, par3 + var28 * 16, var48 + var26)
                            .color(0.45F, 0.45F, 0.5F, 0.3F)
                            .endVertex();
                        var11.pos(var42 + var29, par3 + (var28 + 1) * 16, var44 + var31)
                            .color(0.45F, 0.45F, 0.5F, 0.3F)
                            .endVertex();
                    }

                    var10.draw();
                }
            }
        }

        GlStateManager.disableBlend();
        GlStateManager.enableLighting();
        GlStateManager.enableTexture2D();
    }

    protected ResourceLocation getEntityTexture(EntityLightningBolt par0) {
        return null;
    }
}
