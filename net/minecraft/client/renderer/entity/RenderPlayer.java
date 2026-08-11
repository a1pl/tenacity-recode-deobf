package net.minecraft.client.renderer.entity;

import dev.tenacity.module.impl.render.BrightPlayers;
import dev.tenacity.Client;
import dev.tenacity.module.impl.mods.CustomModel;
import dev.tenacity.module.impl.combat.KillAura;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerArrow;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerCape;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerDeadmau5Head;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.ResourceLocation;

public class RenderPlayer extends RendererLivingEntity<AbstractClientPlayer> {
    private boolean smallArms;

    public RenderPlayer(RenderManager par0) {
        this(par0, false);
    }

    public RenderPlayer(RenderManager par0, boolean par1) {
        super(par0, new ModelPlayer(0.0F, par1), 0.5F);
        this.smallArms = par1;
        this.addLayer(new LayerBipedArmor(this));
        this.addLayer(new LayerHeldItem(this));
        this.addLayer(new LayerArrow(this));
        this.addLayer(new LayerDeadmau5Head(this));
        this.addLayer(new LayerCape(this));
        this.addLayer(new LayerCustomHead(this.getMainModel().bipedHead));
    }

    public ModelPlayer getMainModel() {
        return (ModelPlayer)super.getMainModel();
    }

    public void doRender(AbstractClientPlayer par0, double par1, double par2, double par3, float par4, float par5) {
        if (!par0.isUser() || this.renderManager.livingPlayer == par0) {
            double var10 = par3;
            if (Client.INSTANCE.isEnabled(BrightPlayers.class)) {
                GlStateManager.disableLighting();
            }

            if (par0.isSneaking() && !(par0 instanceof EntityPlayerSP)) {
                var10 = par3 - 0.125;
            }

            this.setModelVisibilities(par0);
            super.doRender(par0, par1, var10, (double)par5, par4, par5);
        }
    }

    private void setModelVisibilities(AbstractClientPlayer par0) {
        ModelPlayer var2 = this.getMainModel();
        if (par0.isSpectator()) {
            var2.setInvisible(false);
            var2.bipedHead.showModel = true;
            var2.bipedHeadwear.showModel = true;
        } else {
            ItemStack var3 = par0.inventory.getCurrentItem();
            var2.setInvisible(true);
            var2.bipedHeadwear.showModel = par0.isWearing(EnumPlayerModelParts.HAT);
            var2.bipedBodyWear.showModel = par0.isWearing(EnumPlayerModelParts.JACKET);
            var2.bipedLeftLegwear.showModel = par0.isWearing(EnumPlayerModelParts.LEFT_PANTS_LEG);
            var2.bipedRightLegwear.showModel = par0.isWearing(EnumPlayerModelParts.RIGHT_PANTS_LEG);
            var2.bipedLeftArmwear.showModel = par0.isWearing(EnumPlayerModelParts.LEFT_SLEEVE);
            var2.bipedRightArmwear.showModel = par0.isWearing(EnumPlayerModelParts.RIGHT_SLEEVE);
            var2.heldItemLeft = 0;
            var2.aimedBow = false;
            var2.isSneak = par0.isSneaking();
            if (var3 == null) {
                var2.heldItemRight = 0;
            } else {
                var2.heldItemRight = 1;
                boolean var4 = par0 instanceof EntityPlayerSP && KillAura.blocking;
                if (var4 || par0.getItemInUseCount() > 0) {
                    EnumAction var5 = var3.getItemUseAction();
                    if (var4 || var5 == EnumAction.BLOCK) {
                        var2.heldItemRight = 3;
                    } else if (var5 == EnumAction.BOW) {
                        var2.aimedBow = true;
                    }
                }
            }
        }
    }

    protected ResourceLocation getEntityTexture(AbstractClientPlayer par0) {
        if (CustomModel.enabled) {
            switch (CustomModel.model.getMode()) {
                case "Rabbit":
                    return CustomModel.rabbitModel;
                case "Among Us":
                    return CustomModel.amongusModel;
            }
        }

        return par0.getLocationSkin();
    }

    @Override
    public void transformHeldFull3DItemLayer() {
        GlStateManager.translate(0.0F, 0.1875F, 0.0F);
    }

    protected void preRenderCallback(AbstractClientPlayer par0, float par1) {
        float var3 = 0.9375F;
        GlStateManager.scale(var3, var3, var3);
    }

    protected void renderOffsetLivingLabel(
        AbstractClientPlayer par0, double par1, double par2, double par3, String par4, float par5, double par6
    ) {
        if (par6 < 100.0) {
            Scoreboard var12 = par0.getWorldScoreboard();
            ScoreObjective var13 = var12.getObjectiveInDisplaySlot(2);
            if (var13 != null) {
                Score var14 = var12.getValueFromObjective(par0.getName(), var13);
                this.renderLivingLabel(
                    par0, var14.getScorePoints() + " " + var13.getDisplayName(), par1, par3, (double)par5, 64
                );
                par3 += this.getFontRendererFromRenderManager().FONT_HEIGHT * 1.15F * par5;
            }
        }

        super.renderOffsetLivingLabel(par0, par1, par3, (double)par5, par4, par5, par6);
    }

    public void renderRightArm(AbstractClientPlayer par0) {
        float var2 = 1.0F;
        GlStateManager.color(var2, var2, var2);
        ModelPlayer var3 = this.getMainModel();
        this.setModelVisibilities(par0);
        var3.swingProgress = 0.0F;
        var3.isSneak = false;
        var3.setRotationAngles(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F, par0);
        var3.renderRightArm();
    }

    public void renderLeftArm(AbstractClientPlayer par0) {
        float var2 = 1.0F;
        GlStateManager.color(var2, var2, var2);
        ModelPlayer var3 = this.getMainModel();
        this.setModelVisibilities(par0);
        var3.isSneak = false;
        var3.swingProgress = 0.0F;
        var3.setRotationAngles(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F, par0);
        var3.renderLeftArm();
    }

    protected void renderLivingAt(AbstractClientPlayer par0, double par1, double par2, double par3) {
        if (par0.isEntityAlive() && par0.isPlayerSleeping()) {
            super.renderLivingAt(par0, par1 + par0.renderOffsetX, par3 + par0.renderOffsetY, par3 + par0.renderOffsetZ);
        } else {
            super.renderLivingAt(par0, par1, par3, par3);
        }
    }

    protected void rotateCorpse(AbstractClientPlayer par0, float par1, float par2, float par3) {
        if (par0.isEntityAlive() && par0.isPlayerSleeping()) {
            GlStateManager.rotate(par0.getBedOrientationInDegrees(), 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(this.getDeathMaxRotation(par0), 0.0F, 0.0F, 1.0F);
            GlStateManager.rotate(270.0F, 0.0F, 1.0F, 0.0F);
        } else {
            super.rotateCorpse(par0, par1, par2, par3);
        }
    }
}
