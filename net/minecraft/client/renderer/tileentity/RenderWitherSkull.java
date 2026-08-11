package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.util.ResourceLocation;

public class RenderWitherSkull extends Render<EntityWitherSkull> {
    private static final ResourceLocation invulnerableWitherTextures = new ResourceLocation(
        "textures/entity/wither/wither_invulnerable.png"
    );
    private static final ResourceLocation witherTextures = new ResourceLocation("textures/entity/wither/wither.png");
    private final ModelSkeletonHead skeletonHeadModel = new ModelSkeletonHead();

    public RenderWitherSkull(RenderManager par0) {
        super(par0);
    }

    private float func_82400_a(float par0, float par1, float par2) {
        float var4 = par1 - par0;

        while (var4 < -180.0F) {
            var4 += 360.0F;
        }

        while (var4 >= 180.0F) {
            var4 -= 360.0F;
        }

        return par0 + par2 * var4;
    }

    public void doRender(EntityWitherSkull par0, double par1, double par2, double par3, float par4, float par5) {
        GlStateManager.pushMatrix();
        GlStateManager.disableCull();
        float var10 = this.func_82400_a(par0.prevRotationYaw, par0.rotationYaw, par5);
        float var11 = par0.prevRotationPitch + (par0.rotationPitch - par0.prevRotationPitch) * par5;
        GlStateManager.translate((float)par1, (float)par3, (float)par5);
        float var12 = 0.0625F;
        GlStateManager.enableRescaleNormal();
        GlStateManager.scale(-1.0F, -1.0F, 1.0F);
        GlStateManager.enableAlpha();
        this.bindEntityTexture(par0);
        this.skeletonHeadModel.render(par0, 0.0F, 0.0F, 0.0F, var10, var11, var12);
        GlStateManager.popMatrix();
        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    protected ResourceLocation getEntityTexture(EntityWitherSkull par0) {
        return par0.isInvulnerable() ? invulnerableWitherTextures : witherTextures;
    }
}
