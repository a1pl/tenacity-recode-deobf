package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.util.ResourceLocation;

public class RenderCaveSpider extends RenderSpider<EntityCaveSpider> {
    private static final ResourceLocation caveSpiderTextures = new ResourceLocation(
        "textures/entity/spider/cave_spider.png"
    );

    public RenderCaveSpider(RenderManager par0) {
        super(par0);
        this.shadowSize *= 0.7F;
    }

    protected void preRenderCallback(EntityCaveSpider par0, float par1) {
        GlStateManager.scale(0.7F, 0.7F, 0.7F);
    }

    protected ResourceLocation getEntityTexture(EntityCaveSpider par0) {
        return caveSpiderTextures;
    }
}
