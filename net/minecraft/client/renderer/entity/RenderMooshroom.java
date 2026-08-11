package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.layers.LayerMooshroomMushroom;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.util.ResourceLocation;

public class RenderMooshroom extends RenderLiving<EntityMooshroom> {
    private static final ResourceLocation mooshroomTextures = new ResourceLocation("textures/entity/cow/mooshroom.png");

    public RenderMooshroom(RenderManager par0, ModelBase par1, float par2) {
        super(par0, par1, par2);
        this.addLayer(new LayerMooshroomMushroom(this));
    }

    protected ResourceLocation getEntityTexture(EntityMooshroom par0) {
        return mooshroomTextures;
    }
}
