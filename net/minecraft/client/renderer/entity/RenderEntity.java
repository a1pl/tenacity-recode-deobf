package net.minecraft.client.renderer.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderEntity extends Render<Entity> {
    public RenderEntity(RenderManager par0) {
        super(par0);
    }

    @Override
    public void doRender(Entity par0, double par1, double par2, double par3, float par4, float par5) {
        GlStateManager.pushMatrix();
        renderOffsetAABB(
            par0.getEntityBoundingBox(), par1 - par0.lastTickPosX, par3 - par0.lastTickPosY, par5 - par0.lastTickPosZ
        );
        GlStateManager.popMatrix();
        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity par0) {
        return null;
    }
}
