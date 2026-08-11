package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelDragon;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.layers.LayerEnderDragonDeath;
import net.minecraft.client.renderer.entity.layers.LayerEnderDragonEyes;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderDragon extends RenderLiving<EntityDragon> {
    private static final ResourceLocation enderDragonCrystalBeamTextures = new ResourceLocation(
        "textures/entity/endercrystal/endercrystal_beam.png"
    );
    private static final ResourceLocation enderDragonExplodingTextures = new ResourceLocation(
        "textures/entity/enderdragon/dragon_exploding.png"
    );
    private static final ResourceLocation enderDragonTextures = new ResourceLocation(
        "textures/entity/enderdragon/dragon.png"
    );
    protected ModelDragon modelDragon = (ModelDragon)this.mainModel;

    public RenderDragon(RenderManager par0) {
        super(par0, new ModelDragon(0.0F), 0.5F);
        this.addLayer(new LayerEnderDragonEyes(this));
        this.addLayer(new LayerEnderDragonDeath());
    }

    protected void rotateCorpse(EntityDragon par0, float par1, float par2, float par3) {
        float var5 = (float)par0.getMovementOffsets(7, par3)[0];
        float var6 = (float)(par0.getMovementOffsets(5, par3)[1] - par0.getMovementOffsets(10, par3)[1]);
        GlStateManager.rotate(-var5, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(var6 * 10.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.translate(0.0F, 0.0F, 1.0F);
        if (par0.deathTime > 0) {
            float var7 = (par0.deathTime + par3 - 1.0F) / 20.0F * 1.6F;
            var7 = MathHelper.sqrt_float(var7);
            if (var7 > 1.0F) {
                var7 = 1.0F;
            }

            GlStateManager.rotate(var7 * this.getDeathMaxRotation(par0), 0.0F, 0.0F, 1.0F);
        }
    }

    protected void renderModel(
        EntityDragon par0, float par1, float par2, float par3, float par4, float par5, float par6
    ) {
        if (par0.deathTicks > 0) {
            float var8 = par0.deathTicks / 200.0F;
            GlStateManager.depthFunc(515);
            GlStateManager.enableAlpha();
            GlStateManager.alphaFunc(516, var8);
            this.bindTexture(enderDragonExplodingTextures);
            this.mainModel.render(par0, par1, par2, par3, par4, par5, par6);
            GlStateManager.alphaFunc(516, 0.1F);
            GlStateManager.depthFunc(514);
        }

        this.bindEntityTexture(par0);
        this.mainModel.render(par0, par1, par2, par3, par4, par5, par6);
        if (par0.hurtTime > 0) {
            GlStateManager.depthFunc(514);
            GlStateManager.disableTexture2D();
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 771);
            GlStateManager.color(1.0F, 0.0F, 0.0F, 0.5F);
            this.mainModel.render(par0, par1, par2, par3, par4, par5, par6);
            GlStateManager.enableTexture2D();
            GlStateManager.disableBlend();
            GlStateManager.depthFunc(515);
        }
    }

    public void doRender(EntityDragon par0, double par1, double par2, double par3, float par4, float par5) {
        BossStatus.setBossStatus(par0, false);
        super.doRender(par0, par1, par3, (double)par5, par4, par5);
        if (par0.healingEnderCrystal != null) {
            this.drawRechargeRay(par0, par1, par3, (double)par5, par5);
        }
    }

    protected void drawRechargeRay(EntityDragon par0, double par1, double par2, double par3, float par4) {
        float var9 = par0.healingEnderCrystal.innerRotation + par4;
        float var10 = MathHelper.sin(var9 * 0.2F) / 2.0F + 0.5F;
        var10 = (var10 * var10 + var10) * 0.2F;
        float var11 = (float)(par0.healingEnderCrystal.posX - par0.posX - (par0.prevPosX - par0.posX) * (1.0F - par4));
        float var12 = (float)(
            var10 + par0.healingEnderCrystal.posY - 1.0 - par0.posY - (par0.prevPosY - par0.posY) * (1.0F - par4)
        );
        float var13 = (float)(par0.healingEnderCrystal.posZ - par0.posZ - (par0.prevPosZ - par0.posZ) * (1.0F - par4));
        float var14 = MathHelper.sqrt_float(var11 * var11 + var13 * var13);
        float var15 = MathHelper.sqrt_float(var11 * var11 + var12 * var12 + var13 * var13);
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)par1, (float)par3 + 2.0F, (float)par3);
        GlStateManager.rotate((float)(-Math.atan2(var13, var11)) * 180.0F / (float) Math.PI - 90.0F, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate((float)(-Math.atan2(var14, var12)) * 180.0F / (float) Math.PI - 90.0F, 1.0F, 0.0F, 0.0F);
        Tessellator var16 = Tessellator.getInstance();
        WorldRenderer var17 = var16.getWorldRenderer();
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableCull();
        this.bindTexture(enderDragonCrystalBeamTextures);
        GlStateManager.shadeModel(7425);
        float var18 = 0.0F - (par0.ticksExisted + par4) * 0.01F;
        float var19 = MathHelper.sqrt_float(var11 * var11 + var12 * var12 + var13 * var13) / 32.0F
            - (par0.ticksExisted + par4) * 0.01F;
        var17.begin(5, DefaultVertexFormats.POSITION_TEX_COLOR);
        byte var20 = 8;

        for (int var21 = 0; var21 <= 8; var21++) {
            float var22 = MathHelper.sin(var21 % 8 * (float) Math.PI * 2.0F / 8.0F) * 0.75F;
            float var23 = MathHelper.cos(var21 % 8 * (float) Math.PI * 2.0F / 8.0F) * 0.75F;
            float var24 = var21 % 8 * 1.0F / 8.0F;
            var17.pos(var22 * 0.2F, var23 * 0.2F, 0.0).tex(var24, var19).color(0, 0, 0, 255).endVertex();
            var17.pos(var22, var23, var15).tex(var24, var18).color(255, 255, 255, 255).endVertex();
        }

        var16.draw();
        GlStateManager.enableCull();
        GlStateManager.shadeModel(7424);
        RenderHelper.enableStandardItemLighting();
        GlStateManager.popMatrix();
    }

    protected ResourceLocation getEntityTexture(EntityDragon par0) {
        return enderDragonTextures;
    }
}
