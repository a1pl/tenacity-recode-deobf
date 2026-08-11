package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerSlimeGel;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.util.ResourceLocation;

public class RenderSlime extends RenderLiving<EntitySlime> {
    private static final ResourceLocation slimeTextures = new ResourceLocation("textures/entity/slime/slime.png");

    public RenderSlime(RenderManager par0, ModelBase par1, float par2) {
        super(par0, par1, par2);
        this.addLayer(new LayerSlimeGel(this));
    }

    public void doRender(EntitySlime par0, double par1, double par2, double par3, float par4, float par5) {
        this.shadowSize = 0.25F * par0.getSlimeSize();
        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    protected void preRenderCallback(EntitySlime par0, float par1) {
        float var3 = par0.getSlimeSize();
        float var4 = (par0.prevSquishFactor + (par0.squishFactor - par0.prevSquishFactor) * par1)
            / (var3 * 0.5F + 1.0F);
        float var5 = 1.0F / (var4 + 1.0F);
        GlStateManager.scale(var5 * var3, 1.0F / var5 * var3, var5 * var3);
    }

    protected ResourceLocation getEntityTexture(EntitySlime par0) {
        return slimeTextures;
    }
}
