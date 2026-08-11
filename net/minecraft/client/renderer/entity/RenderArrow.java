package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class RenderArrow extends Render<EntityArrow> {
    private static final ResourceLocation arrowTextures = new ResourceLocation("textures/entity/arrow.png");

    public RenderArrow(RenderManager par0) {
        super(par0);
    }

    public void doRender(EntityArrow par0, double par1, double par2, double par3, float par4, float par5) {
        this.bindEntityTexture(par0);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)par1, (float)par3, (float)par5);
        GlStateManager.rotate(
            par0.prevRotationYaw + (par0.rotationYaw - par0.prevRotationYaw) * par5 - 90.0F, 0.0F, 1.0F, 0.0F
        );
        GlStateManager.rotate(
            par0.prevRotationPitch + (par0.rotationPitch - par0.prevRotationPitch) * par5, 0.0F, 0.0F, 1.0F
        );
        Tessellator var10 = Tessellator.getInstance();
        WorldRenderer var11 = var10.getWorldRenderer();
        byte var12 = 0;
        float var13 = 0.0F;
        float var14 = 0.5F;
        float var15 = (0 + var12 * 10) / 32.0F;
        float var16 = (5 + var12 * 10) / 32.0F;
        float var17 = 0.0F;
        float var18 = 0.15625F;
        float var19 = (5 + var12 * 10) / 32.0F;
        float var20 = (10 + var12 * 10) / 32.0F;
        float var21 = 0.05625F;
        GlStateManager.enableRescaleNormal();
        float var22 = par0.arrowShake - par5;
        if (var22 > 0.0F) {
            float var23 = -MathHelper.sin(var22 * 3.0F) * var22;
            GlStateManager.rotate(var23, 0.0F, 0.0F, 1.0F);
        }

        GlStateManager.rotate(45.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.scale(var21, var21, var21);
        GlStateManager.translate(-4.0F, 0.0F, 0.0F);
        GL11.glNormal3f(var21, 0.0F, 0.0F);
        var11.begin(7, DefaultVertexFormats.POSITION_TEX);
        var11.pos(-7.0, -2.0, -2.0).tex(var17, var19).endVertex();
        var11.pos(-7.0, -2.0, 2.0).tex(var18, var19).endVertex();
        var11.pos(-7.0, 2.0, 2.0).tex(var18, var20).endVertex();
        var11.pos(-7.0, 2.0, -2.0).tex(var17, var20).endVertex();
        var10.draw();
        GL11.glNormal3f(-var21, 0.0F, 0.0F);
        var11.begin(7, DefaultVertexFormats.POSITION_TEX);
        var11.pos(-7.0, 2.0, -2.0).tex(var17, var19).endVertex();
        var11.pos(-7.0, 2.0, 2.0).tex(var18, var19).endVertex();
        var11.pos(-7.0, -2.0, 2.0).tex(var18, var20).endVertex();
        var11.pos(-7.0, -2.0, -2.0).tex(var17, var20).endVertex();
        var10.draw();

        for (int var24 = 0; var24 < 4; var24++) {
            GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
            GL11.glNormal3f(0.0F, 0.0F, var21);
            var11.begin(7, DefaultVertexFormats.POSITION_TEX);
            var11.pos(-8.0, -2.0, 0.0).tex(var13, var15).endVertex();
            var11.pos(8.0, -2.0, 0.0).tex(var14, var15).endVertex();
            var11.pos(8.0, 2.0, 0.0).tex(var14, var16).endVertex();
            var11.pos(-8.0, 2.0, 0.0).tex(var13, var16).endVertex();
            var10.draw();
        }

        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    protected ResourceLocation getEntityTexture(EntityArrow par0) {
        return arrowTextures;
    }
}
