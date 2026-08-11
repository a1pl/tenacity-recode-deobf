package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBoat;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderBoat extends Render<EntityBoat> {
    private static final ResourceLocation boatTextures = new ResourceLocation("textures/entity/boat.png");
    protected ModelBase modelBoat = new ModelBoat();

    public RenderBoat(RenderManager par0) {
        super(par0);
        this.shadowSize = 0.5F;
    }

    public void doRender(EntityBoat par0, double par1, double par2, double par3, float par4, float par5) {
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)par1, (float)par3 + 0.25F, (float)par5);
        GlStateManager.rotate(180.0F - par4, 0.0F, 1.0F, 0.0F);
        float var10 = par0.getTimeSinceHit() - par5;
        float var11 = par0.getDamageTaken() - par5;
        if (var11 < 0.0F) {
            var11 = 0.0F;
        }

        if (var10 > 0.0F) {
            GlStateManager.rotate(
                MathHelper.sin(var10) * var10 * var11 / 10.0F * par0.getForwardDirection(), 1.0F, 0.0F, 0.0F
            );
        }

        float var12 = 0.75F;
        GlStateManager.scale(var12, var12, var12);
        GlStateManager.scale(1.0F / var12, 1.0F / var12, 1.0F / var12);
        this.bindEntityTexture(par0);
        GlStateManager.scale(-1.0F, -1.0F, 1.0F);
        this.modelBoat.render(par0, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
        GlStateManager.popMatrix();
        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    protected ResourceLocation getEntityTexture(EntityBoat par0) {
        return boatTextures;
    }
}
