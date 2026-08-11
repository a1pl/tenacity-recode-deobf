package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelCreeper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderCreeper;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.util.ResourceLocation;

public class LayerCreeperCharge implements LayerRenderer<EntityCreeper> {
    private static final ResourceLocation LIGHTNING_TEXTURE = new ResourceLocation(
        "textures/entity/creeper/creeper_armor.png"
    );
    private final RenderCreeper creeperRenderer;
    private final ModelCreeper creeperModel = new ModelCreeper(2.0F);

    public LayerCreeperCharge(RenderCreeper par0) {
        this.creeperRenderer = par0;
    }

    public void doRenderLayer(
        EntityCreeper par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        if (par0.getPowered()) {
            boolean var9 = par0.isInvisible();
            GlStateManager.depthMask(!var9);
            this.creeperRenderer.bindTexture(LIGHTNING_TEXTURE);
            GlStateManager.matrixMode(5890);
            GlStateManager.loadIdentity();
            float var10 = par0.ticksExisted + par3;
            GlStateManager.translate(var10 * 0.01F, var10 * 0.01F, 0.0F);
            GlStateManager.matrixMode(5888);
            GlStateManager.enableBlend();
            float var11 = 0.5F;
            GlStateManager.color(var11, var11, var11, 1.0F);
            GlStateManager.disableLighting();
            GlStateManager.blendFunc(1, 1);
            this.creeperModel.setModelAttributes(this.creeperRenderer.getMainModel());
            this.creeperModel.render(par0, par1, par2, par4, par5, par6, par7);
            GlStateManager.matrixMode(5890);
            GlStateManager.loadIdentity();
            GlStateManager.matrixMode(5888);
            GlStateManager.enableLighting();
            GlStateManager.disableBlend();
            GlStateManager.depthMask(var9);
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}
