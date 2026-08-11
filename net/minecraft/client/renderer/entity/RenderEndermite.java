package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelEnderMite;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.util.ResourceLocation;

public class RenderEndermite extends RenderLiving<EntityEndermite> {
    private static final ResourceLocation ENDERMITE_TEXTURES = new ResourceLocation("textures/entity/endermite.png");

    public RenderEndermite(RenderManager par0) {
        super(par0, new ModelEnderMite(), 0.3F);
    }

    protected float getDeathMaxRotation(EntityEndermite par0) {
        return 180.0F;
    }

    protected ResourceLocation getEntityTexture(EntityEndermite par0) {
        return ENDERMITE_TEXTURES;
    }
}
