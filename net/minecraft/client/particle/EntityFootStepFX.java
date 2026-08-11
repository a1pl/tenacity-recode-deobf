package net.minecraft.client.particle;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class EntityFootStepFX extends EntityFX {
    private static final ResourceLocation FOOTPRINT_TEXTURE = new ResourceLocation("textures/particle/footprint.png");
    private int footstepAge;
    private int footstepMaxAge;
    private TextureManager currentFootSteps;

    protected EntityFootStepFX(TextureManager par0, World par1, double par2, double par3, double par4) {
        super(par1, par2, par4, par4, 0.0, 0.0, 0.0);
        this.currentFootSteps = par0;
        this.motionX = this.motionY = this.motionZ = 0.0;
        this.footstepMaxAge = 200;
    }

    @Override
    public void renderParticle(
        WorldRenderer par0, Entity par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var9 = (this.footstepAge + par2) / this.footstepMaxAge;
        var9 *= var9;
        float var10 = 2.0F - var9 * 2.0F;
        if (var10 > 1.0F) {
            var10 = 1.0F;
        }

        var10 *= 0.2F;
        GlStateManager.disableLighting();
        float var11 = 0.125F;
        float var12 = (float)(this.posX - interpPosX);
        float var13 = (float)(this.posY - interpPosY);
        float var14 = (float)(this.posZ - interpPosZ);
        float var15 = this.worldObj.getLightBrightness(new BlockPos(this));
        this.currentFootSteps.bindTexture(FOOTPRINT_TEXTURE);
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(770, 771);
        par0.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        par0.pos(var12 - 0.125F, var13, var14 + 0.125F).tex(0.0, 1.0).color(var15, var15, var15, var10).endVertex();
        par0.pos(var12 + 0.125F, var13, var14 + 0.125F).tex(1.0, 1.0).color(var15, var15, var15, var10).endVertex();
        par0.pos(var12 + 0.125F, var13, var14 - 0.125F).tex(1.0, 0.0).color(var15, var15, var15, var10).endVertex();
        par0.pos(var12 - 0.125F, var13, var14 - 0.125F).tex(0.0, 0.0).color(var15, var15, var15, var10).endVertex();
        Tessellator.getInstance().draw();
        GlStateManager.disableBlend();
        GlStateManager.enableLighting();
    }

    @Override
    public void onUpdate() {
        this.footstepAge++;
        if (this.footstepAge == this.footstepMaxAge) {
            this.setDead();
        }
    }

    @Override
    public int getFXLayer() {
        return 3;
    }

    public static class Factory implements IParticleFactory {
        @Override
        public EntityFX getEntityFX(
            int par0,
            World par1,
            double par2,
            double par3,
            double par4,
            double par5,
            double par6,
            double par7,
            int... par8
        ) {
            return new EntityFootStepFX(Minecraft.getMinecraft().getTextureManager(), par1, par2, par4, par6);
        }
    }
}
