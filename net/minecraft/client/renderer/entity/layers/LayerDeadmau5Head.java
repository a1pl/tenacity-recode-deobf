package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;

public class LayerDeadmau5Head implements LayerRenderer<AbstractClientPlayer> {
    private final RenderPlayer playerRenderer;

    public LayerDeadmau5Head(RenderPlayer par0) {
        this.playerRenderer = par0;
    }

    public void doRenderLayer(
        AbstractClientPlayer par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        if (par0.getName().equals("deadmau5") && par0.hasSkin() && !par0.isInvisible()) {
            this.playerRenderer.bindTexture(par0.getLocationSkin());

            for (int var9 = 0; var9 < 2; var9++) {
                float var10 = par0.prevRotationYaw
                    + (par0.rotationYaw - par0.prevRotationYaw) * par3
                    - (par0.prevRenderYawOffset + (par0.renderYawOffset - par0.prevRenderYawOffset) * par3);
                float var11 = par0.prevRotationPitch + (par0.rotationPitch - par0.prevRotationPitch) * par3;
                GlStateManager.pushMatrix();
                GlStateManager.rotate(var10, 0.0F, 1.0F, 0.0F);
                GlStateManager.rotate(var11, 1.0F, 0.0F, 0.0F);
                GlStateManager.translate(0.375F * (var9 * 2 - 1), 0.0F, 0.0F);
                GlStateManager.translate(0.0F, -0.375F, 0.0F);
                GlStateManager.rotate(-var11, 1.0F, 0.0F, 0.0F);
                GlStateManager.rotate(-var10, 0.0F, 1.0F, 0.0F);
                float var12 = 1.3333334F;
                GlStateManager.scale(var12, var12, var12);
                this.playerRenderer.getMainModel().renderDeadmau5Head(0.0625F);
                GlStateManager.popMatrix();
            }
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }
}
