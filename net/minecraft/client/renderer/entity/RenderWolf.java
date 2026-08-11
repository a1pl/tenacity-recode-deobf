package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerWolfCollar;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.util.ResourceLocation;

public class RenderWolf extends RenderLiving<EntityWolf> {
    private static final ResourceLocation wolfTextures = new ResourceLocation("textures/entity/wolf/wolf.png");
    private static final ResourceLocation tamedWolfTextures = new ResourceLocation("textures/entity/wolf/wolf_tame.png");
    private static final ResourceLocation anrgyWolfTextures = new ResourceLocation(
        "textures/entity/wolf/wolf_angry.png"
    );

    public RenderWolf(RenderManager par0, ModelBase par1, float par2) {
        super(par0, par1, par2);
        this.addLayer(new LayerWolfCollar(this));
    }

    protected float handleRotationFloat(EntityWolf par0, float par1) {
        return par0.getTailRotation();
    }

    public void doRender(EntityWolf par0, double par1, double par2, double par3, float par4, float par5) {
        if (par0.isWolfWet()) {
            float var10 = par0.getBrightness(par5) * par0.getShadingWhileWet(par5);
            GlStateManager.color(var10, var10, var10);
        }

        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    protected ResourceLocation getEntityTexture(EntityWolf par0) {
        return par0.isTamed() ? tamedWolfTextures : (par0.isAngry() ? anrgyWolfTextures : wolfTextures);
    }
}
