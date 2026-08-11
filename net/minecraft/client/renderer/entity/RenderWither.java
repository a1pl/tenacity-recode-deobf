package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelWither;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerWitherAura;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.util.ResourceLocation;

public class RenderWither extends RenderLiving<EntityWither> {
    private static final ResourceLocation invulnerableWitherTextures = new ResourceLocation(
        "textures/entity/wither/wither_invulnerable.png"
    );
    private static final ResourceLocation witherTextures = new ResourceLocation("textures/entity/wither/wither.png");

    public RenderWither(RenderManager par0) {
        super(par0, new ModelWither(0.0F), 1.0F);
        this.addLayer(new LayerWitherAura(this));
    }

    public void doRender(EntityWither par0, double par1, double par2, double par3, float par4, float par5) {
        BossStatus.setBossStatus(par0, true);
        super.doRender(par0, par1, par3, (double)par5, par4, par5);
    }

    protected ResourceLocation getEntityTexture(EntityWither par0) {
        int var2 = par0.getInvulTime();
        return var2 <= 0 || var2 <= 80 && var2 / 5 % 2 == 1 ? witherTextures : invulnerableWitherTextures;
    }

    protected void preRenderCallback(EntityWither par0, float par1) {
        float var3 = 2.0F;
        int var4 = par0.getInvulTime();
        if (var4 > 0) {
            var3 -= (var4 - par1) / 220.0F * 0.5F;
        }

        GlStateManager.scale(var3, var3, var3);
    }
}
