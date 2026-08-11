package net.minecraft.client.renderer.entity.layers;

import net.minecraft.client.model.ModelSheep1;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderSheep;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.CustomColors;

public class LayerSheepWool implements LayerRenderer<EntitySheep> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/entity/sheep/sheep_fur.png");
    private final RenderSheep sheepRenderer;
    public ModelSheep1 sheepModel = new ModelSheep1();

    public LayerSheepWool(RenderSheep par0) {
        this.sheepRenderer = par0;
    }

    public void doRenderLayer(
        EntitySheep par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        if (!par0.getSheared() && !par0.isInvisible()) {
            this.sheepRenderer.bindTexture(TEXTURE);
            if (par0.hasCustomName() && "jeb_".equals(par0.getCustomNameTag())) {
                byte var17 = 25;
                int var10 = par0.ticksExisted / 25 + par0.getEntityId();
                int var11 = EnumDyeColor.values().length;
                int var12 = var10 % var11;
                int var13 = (var10 + 1) % var11;
                float var14 = (par0.ticksExisted % 25 + par3) / 25.0F;
                float[] var15 = EntitySheep.getDyeRgb(EnumDyeColor.byMetadata(var12));
                float[] var16 = EntitySheep.getDyeRgb(EnumDyeColor.byMetadata(var13));
                if (Config.isCustomColors()) {
                    var15 = CustomColors.getSheepColors(EnumDyeColor.byMetadata(var12), var15);
                    var16 = CustomColors.getSheepColors(EnumDyeColor.byMetadata(var13), var16);
                }

                GlStateManager.color(
                    var15[0] * (1.0F - var14) + var16[0] * var14,
                    var15[1] * (1.0F - var14) + var16[1] * var14,
                    var15[2] * (1.0F - var14) + var16[2] * var14
                );
            } else {
                float[] var9 = EntitySheep.getDyeRgb(par0.getFleeceColor());
                if (Config.isCustomColors()) {
                    var9 = CustomColors.getSheepColors(par0.getFleeceColor(), var9);
                }

                GlStateManager.color(var9[0], var9[1], var9[2]);
            }

            this.sheepModel.setModelAttributes(this.sheepRenderer.getMainModel());
            this.sheepModel.setLivingAnimations(par0, par1, par2, par3);
            this.sheepModel.render(par0, par1, par2, par4, par5, par6, par7);
        }
    }

    @Override
    public boolean shouldCombineTextures() {
        return true;
    }
}
