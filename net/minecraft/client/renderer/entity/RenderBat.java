package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBat;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderBat extends RenderLiving<EntityBat> {
    private static final ResourceLocation batTextures = new ResourceLocation("textures/entity/bat.png");

    public RenderBat(RenderManager par0) {
        super(par0, new ModelBat(), 0.25F);
    }

    protected ResourceLocation getEntityTexture(EntityBat par0) {
        return batTextures;
    }

    protected void preRenderCallback(EntityBat par0, float par1) {
        GlStateManager.scale(0.35F, 0.35F, 0.35F);
    }

    protected void rotateCorpse(EntityBat par0, float par1, float par2, float par3) {
        if (!par0.getIsBatHanging()) {
            GlStateManager.translate(0.0F, MathHelper.cos(par1 * 0.3F) * 0.1F, 0.0F);
        } else {
            GlStateManager.translate(0.0F, -0.1F, 0.0F);
        }

        super.rotateCorpse(par0, par1, par2, par3);
    }
}
