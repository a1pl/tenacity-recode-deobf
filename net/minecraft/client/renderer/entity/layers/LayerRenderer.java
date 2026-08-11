package net.minecraft.client.renderer.entity.layers;

import net.minecraft.entity.EntityLivingBase;

public interface LayerRenderer<E extends EntityLivingBase> {
    void doRenderLayer(E par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7);

    boolean shouldCombineTextures();
}
