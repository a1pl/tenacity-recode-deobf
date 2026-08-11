package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.util.ResourceLocation;

public class RenderCow extends RenderLiving<EntityCow> {
    private static final ResourceLocation cowTextures = new ResourceLocation("textures/entity/cow/cow.png");

    public RenderCow(RenderManager par0, ModelBase par1, float par2) {
        super(par0, par1, par2);
    }

    protected ResourceLocation getEntityTexture(EntityCow par0) {
        return cowTextures;
    }
}
