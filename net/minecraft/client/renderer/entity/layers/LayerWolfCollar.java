package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderWolf;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.CustomColors;

public class LayerWolfCollar implements LayerRenderer<EntityWolf> {
    private static final ResourceLocation WOLF_COLLAR = new ResourceLocation("textures/entity/wolf/wolf_collar.png");
    private final RenderWolf wolfRenderer;

    public LayerWolfCollar(RenderWolf par0) {
        this.wolfRenderer = par0;
    }

    public void doRenderLayer(
        EntityWolf par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        if (par0.isTamed() && !par0.isInvisible()) {
            this.wolfRenderer.bindTexture(WOLF_COLLAR);
            EnumDyeColor var9 = EnumDyeColor.byMetadata(par0.getCollarColor().getMetadata());
            float[] var10 = EntitySheep.getDyeRgb(var9);
            if (Config.isCustomColors()) {
                var10 = CustomColors.getWolfCollarColors(var9, var10);
            }

            GlStateManager.color(var10[0], var10[1], var10[2]);
            this.wolfRenderer.getMainModel().render(par0, par1, par2, par4, par5, par6, par7);
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }
}
