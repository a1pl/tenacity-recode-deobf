package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.util.ResourceLocation;

public class RenderSquid extends RenderLiving<EntitySquid> {
    private static final ResourceLocation squidTextures = new ResourceLocation("textures/entity/squid.png");

    public RenderSquid(RenderManager par0, ModelBase par1, float par2) {
        super(par0, par1, par2);
    }

    protected ResourceLocation getEntityTexture(EntitySquid par0) {
        return squidTextures;
    }

    protected void rotateCorpse(EntitySquid par0, float par1, float par2, float par3) {
        float var5 = par0.prevSquidPitch + (par0.squidPitch - par0.prevSquidPitch) * par3;
        float var6 = par0.prevSquidYaw + (par0.squidYaw - par0.prevSquidYaw) * par3;
        GlStateManager.translate(0.0F, 0.5F, 0.0F);
        GlStateManager.rotate(180.0F - par2, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(var5, 1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(var6, 0.0F, 1.0F, 0.0F);
        GlStateManager.translate(0.0F, -1.2F, 0.0F);
    }

    protected float handleRotationFloat(EntitySquid par0, float par1) {
        return par0.lastTentacleAngle + (par0.tentacleAngle - par0.lastTentacleAngle) * par1;
    }
}
