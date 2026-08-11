package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelGhast;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.util.ResourceLocation;

public class RenderGhast extends RenderLiving<EntityGhast> {
    private static final ResourceLocation ghastTextures = new ResourceLocation("textures/entity/ghast/ghast.png");
    private static final ResourceLocation ghastShootingTextures = new ResourceLocation(
        "textures/entity/ghast/ghast_shooting.png"
    );

    public RenderGhast(RenderManager par0) {
        super(par0, new ModelGhast(), 0.5F);
    }

    protected ResourceLocation getEntityTexture(EntityGhast par0) {
        return par0.isAttacking() ? ghastShootingTextures : ghastTextures;
    }

    protected void preRenderCallback(EntityGhast par0, float par1) {
        float var3 = 1.0F;
        float var4 = (8.0F + var3) / 2.0F;
        float var5 = (8.0F + 1.0F / var3) / 2.0F;
        GlStateManager.scale(var5, var4, var5);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }
}
