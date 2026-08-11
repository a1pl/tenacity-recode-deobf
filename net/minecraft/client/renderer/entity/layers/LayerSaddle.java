package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelPig;
import net.minecraft.client.renderer.entity.RenderPig;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.util.ResourceLocation;

public class LayerSaddle implements LayerRenderer<EntityPig> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/entity/pig/pig_saddle.png");
    private final RenderPig pigRenderer;
    private final ModelPig pigModel = new ModelPig(0.5F);

    public LayerSaddle(RenderPig par0) {
        this.pigRenderer = par0;
    }

    public void doRenderLayer(
        EntityPig par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        if (par0.getSaddled()) {
            this.pigRenderer.bindTexture(TEXTURE);
            this.pigModel.setModelAttributes(this.pigRenderer.getMainModel());
            this.pigModel.render(par0, par1, par2, par4, par5, par6, par7);
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }
}
