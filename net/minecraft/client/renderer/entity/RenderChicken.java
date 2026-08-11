package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderChicken extends RenderLiving<EntityChicken> {
    private static final ResourceLocation chickenTextures = new ResourceLocation("textures/entity/chicken.png");

    public RenderChicken(RenderManager par0, ModelBase par1, float par2) {
        super(par0, par1, par2);
    }

    protected ResourceLocation getEntityTexture(EntityChicken par0) {
        return chickenTextures;
    }

    protected float handleRotationFloat(EntityChicken par0, float par1) {
        float var3 = par0.field_70888_h + (par0.wingRotation - par0.field_70888_h) * par1;
        float var4 = par0.field_70884_g + (par0.destPos - par0.field_70884_g) * par1;
        return (MathHelper.sin(var3) + 1.0F) * var4;
    }
}
