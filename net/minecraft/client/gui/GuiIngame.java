package net.minecraft.client.gui;

import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.module.impl.display.ScoreboardMod;
import dev.tenacity.module.impl.display.PostProcessing;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.event.impl.render.PreRenderEvent;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.Client;
import dev.tenacity.module.impl.display.NotificationsMod;
import dev.tenacity.utils.Utils;
import dev.tenacity.utils.font.AbstractFontRenderer;
import dev.tenacity.utils.misc.Fixes;
import dev.tenacity.C67;
import dev.tenacity.module.impl.movement.Scaffold;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.awt.Color;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.src.Config;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.FoodStats;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import net.minecraft.world.border.WorldBorder;
import net.optifine.CustomColors;

public class GuiIngame extends Gui implements Utils {
    private static final ResourceLocation vignetteTexPath = new ResourceLocation("textures/misc/vignette.png");
    private static final ResourceLocation widgetsTexPath = new ResourceLocation("textures/gui/widgets.png");
    private static final ResourceLocation pumpkinBlurTexPath = new ResourceLocation("textures/misc/pumpkinblur.png");
    private final Random rand = new Random();
    private final Minecraft mc;
    private final RenderItem itemRenderer;
    private final GuiNewChat persistantChatGUI;
    private int updateCounter;
    private String recordPlaying = "";
    private int recordPlayingUpFor;
    private boolean recordIsPlaying;
    private boolean skipFadeIn;
    public float prevVignetteBrightness = 1.0F;
    private int remainingHighlightTicks;
    private ItemStack highlightingItemStack;
    private final GuiOverlayDebug overlayDebug;
    private final GuiSpectator spectatorGui;
    private final GuiPlayerTabOverlay overlayPlayerList;
    private int titlesTimer;
    private String displayedTitle = "";
    private String displayedSubTitle = "";
    private int titleFadeIn;
    private int titleDisplayTime;
    private int titleFadeOut;
    private int playerHealth = 0;
    private int lastPlayerHealth = 0;
    private long lastSystemTime = 0L;
    private long healthUpdateCounter = 0L;

    public GuiIngame(Minecraft par0) {
        this.mc = par0;
        this.itemRenderer = par0.getRenderItem();
        this.overlayDebug = new GuiOverlayDebug(par0);
        this.spectatorGui = new GuiSpectator(par0);
        this.persistantChatGUI = new GuiNewChat(par0);
        this.overlayPlayerList = new GuiPlayerTabOverlay(par0, this);
        this.setDefaultTitlesTimes();
    }

    public void setDefaultTitlesTimes() {
        this.titleFadeIn = 10;
        this.titleDisplayTime = 70;
        this.titleFadeOut = 20;
    }

    public void renderGameOverlay(float par0) {
        ScaledResolution var2 = new ScaledResolution(this.mc);
        int var3 = var2.getScaledWidth();
        int var4 = var2.getScaledHeight();
        this.mc.entityRenderer.setupOverlayRendering();
        GLUtil.startBlend();
        if (Config.isVignetteEnabled()) {
            this.renderVignette(this.mc.thePlayer.getBrightness(par0), var2);
        } else {
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        }

        ItemStack var5 = this.mc.thePlayer.inventory.armorItemInSlot(3);
        if (this.mc.gameSettings.thirdPersonView == 0
            && var5 != null
            && var5.getItem() == Item.getItemFromBlock(Blocks.pumpkin)) {
            this.renderPumpkinOverlay(var2);
        }

        if (!this.mc.thePlayer.isPotionActive(Potion.confusion)) {
            float var6 = this.mc.thePlayer.prevTimeInPortal
                + (this.mc.thePlayer.timeInPortal - this.mc.thePlayer.prevTimeInPortal) * par0;
            if (var6 > 0.0F) {
                this.renderPortal(var6, var2);
            }
        }

        Client.INSTANCE.getEventProtocol().handleEvent(new PreRenderEvent());
        PostProcessing var13 = (PostProcessing)Client.INSTANCE.getModuleCollection().get(PostProcessing.class);
        var13.blurScreen();
        Client.INSTANCE.getEventProtocol().handleEvent(new C67(var2.getScaledWidth(), var2.getScaledHeight()));
        NotificationsMod var7 = Client.INSTANCE.getModuleCollection().getModule(NotificationsMod.class);
        if (var7.isEnabled()) {
            var7.render();
        }

        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager().bindTexture(icons);
        if (this.showCrosshair()) {
            GLUtil.startBlend();
            GlStateManager.tryBlendFuncSeparate(775, 769, 1, 0);
            RenderUtil.setAlphaLimit(0.0F);
            this.drawTexturedModalRect(var3 / 2 - 7, var4 / 2 - 7, 0, 0, 16, 16);
        }

        if (this.mc.playerController.isSpectator()) {
            this.spectatorGui.renderTooltip(var2, par0);
        } else {
            this.renderTooltip(var2, par0);
        }

        this.mc.getTextureManager().bindTexture(icons);
        this.mc.mcProfiler.startSection("bossHealth");
        this.renderBossHealth();
        this.mc.mcProfiler.endSection();
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, -15.0F * GuiChat.openingAnimation.getOutput().floatValue(), 0.0F);
        if (this.mc.playerController.shouldDrawHUD()) {
            RenderUtil.resetColor();
            GlStateManager.enableAlpha();
            this.renderPlayerStats(var2);
        }

        GlStateManager.popMatrix();
        if (this.mc.thePlayer.getSleepTimer() > 0) {
            this.mc.mcProfiler.startSection("sleep");
            GlStateManager.disableDepth();
            GlStateManager.disableAlpha();
            int var8 = this.mc.thePlayer.getSleepTimer();
            float var9 = var8 / 100.0F;
            if (var9 > 1.0F) {
                var9 = 1.0F - (var8 - 100) / 10.0F;
            }

            int var10 = (int)(220.0F * var9) << 24 | 1052704;
            drawRect(0.0, 0.0, var3, var4, var10);
            GlStateManager.enableAlpha();
            GlStateManager.enableDepth();
            this.mc.mcProfiler.endSection();
        }

        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        int var14 = var3 / 2 - 91;
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, -15.0F * GuiChat.openingAnimation.getOutput().floatValue(), 0.0F);
        if (this.mc.thePlayer.isRidingHorse()) {
            this.renderHorseJumpBar(var2, var14);
        } else if (this.mc.playerController.gameIsSurvivalOrAdventure()) {
            this.renderExpBar(var2, var14);
        }

        GlStateManager.popMatrix();
        RenderUtil.resetColor();
        if (this.mc.gameSettings.heldItemTooltips && !this.mc.playerController.isSpectator()) {
            this.renderSelectedItem(var2);
        } else if (this.mc.thePlayer.isSpectator()) {
            this.spectatorGui.renderSelectedItem(var2);
        }

        if (this.mc.isDemo()) {
            this.renderDemo(var2);
        }

        if (this.mc.gameSettings.showDebugInfo) {
            this.overlayDebug.renderDebugInfo(var2);
        }

        if (this.recordPlayingUpFor > 0) {
            this.mc.mcProfiler.startSection("overlayMessage");
            float var15 = this.recordPlayingUpFor - par0;
            int var18 = (int)(var15 * 255.0F / 20.0F);
            if (var18 > 255) {
                var18 = 255;
            }

            if (this.recordPlayingUpFor >= 52 && !this.skipFadeIn) {
                var18 = (int)(255.0F * ((60 - this.recordPlayingUpFor) / 8.0F));
            }

            if (var18 > 8) {
                GlStateManager.pushMatrix();
                GlStateManager.translate(var3 / 2, var4 - 68, 0.0F);
                GLUtil.startBlend();
                int var11 = 16777215;
                if (this.recordIsPlaying) {
                    var11 = MathHelper.hsvToRGB(var15 / 50.0F, 0.7F, 0.6F) & 16777215;
                }

                this.getFontRenderer()
                    .drawStringWithShadow(
                        this.recordPlaying,
                        -this.getFontRenderer().getStringWidth(this.recordPlaying) / 2.0F,
                        -4.0F - 15.0F * GuiChat.openingAnimation.getOutput().floatValue(),
                        var11 + (var18 << 24 & 0xFF000000)
                    );
                GLUtil.endBlend();
                GlStateManager.popMatrix();
            }

            this.mc.mcProfiler.endSection();
        }

        if (this.titlesTimer > 0) {
            this.mc.mcProfiler.startSection("titleAndSubtitle");
            float var16 = this.titlesTimer - par0;
            int var19 = 255;
            if (this.titlesTimer > this.titleFadeOut + this.titleDisplayTime) {
                float var22 = this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut - var16;
                var19 = (int)(var22 * 255.0F / this.titleFadeIn);
            }

            if (this.titlesTimer <= this.titleFadeOut) {
                var19 = (int)(var16 * 255.0F / this.titleFadeOut);
            }

            var19 = MathHelper.clamp_int(var19, 0, 255);
            if (var19 > 8) {
                GlStateManager.pushMatrix();
                GlStateManager.translate(var3 / 2, var4 / 2, 0.0F);
                GlStateManager.enableBlend();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                GlStateManager.pushMatrix();
                GlStateManager.scale(4.0F, 4.0F, 4.0F);
                int var23 = var19 << 24 & 0xFF000000;
                this.getFontRenderer()
                    .drawString(
                        this.displayedTitle,
                        -this.getFontRenderer().getStringWidth(this.displayedTitle) / 2.0F,
                        -10.0F,
                        16777215 | var23,
                        true
                    );
                GlStateManager.popMatrix();
                GlStateManager.pushMatrix();
                GlStateManager.scale(2.0F, 2.0F, 2.0F);
                this.getFontRenderer()
                    .drawString(
                        this.displayedSubTitle,
                        -this.getFontRenderer().getStringWidth(this.displayedSubTitle) / 2.0F,
                        5.0F,
                        16777215 | var23,
                        true
                    );
                GlStateManager.popMatrix();
                GlStateManager.disableBlend();
                GlStateManager.popMatrix();
            }

            this.mc.mcProfiler.endSection();
        }

        Scoreboard var17 = this.mc.theWorld.getScoreboard();
        ScoreObjective var21 = null;
        ScorePlayerTeam var24 = var17.getPlayersTeam(this.mc.thePlayer.getName());
        if (var24 != null) {
            int var12 = var24.getChatFormat().getColorIndex();
            if (var12 >= 0) {
                var21 = var17.getObjectiveInDisplaySlot(3 + var12);
            }
        }

        ScoreObjective var25 = var21 != null ? var21 : var17.getObjectiveInDisplaySlot(1);
        if (var25 != null && Client.INSTANCE.isEnabled(ScoreboardMod.class)) {
            this.renderScoreboard(var25, var2);
        }

        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.disableAlpha();
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, var4 - 48, 0.0F);
        this.mc.mcProfiler.startSection("chat");
        this.persistantChatGUI.drawChat(this.updateCounter);
        this.mc.mcProfiler.endSection();
        GlStateManager.popMatrix();
        var25 = var17.getObjectiveInDisplaySlot(0);
        if (!this.mc.gameSettings.keyBindPlayerList.isKeyDown()
            || this.mc.isIntegratedServerRunning()
                && this.mc.thePlayer.sendQueue.getPlayerInfoMap().size() <= 1
                && var25 == null) {
            this.overlayPlayerList.updatePlayerList(false);
        } else {
            this.overlayPlayerList.updatePlayerList(true);
            this.overlayPlayerList.renderPlayerlist(var3, var17, var25);
        }

        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableLighting();
        GlStateManager.enableAlpha();
    }

    protected void renderTooltip(ScaledResolution par0, float par1) {
        if (this.mc.getRenderViewEntity() instanceof EntityPlayer) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.mc.getTextureManager().bindTexture(widgetsTexPath);
            EntityPlayer var3 = (EntityPlayer)this.mc.getRenderViewEntity();
            int var4 = par0.getScaledWidth() / 2;
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            drawTexturedModalRect(
                var4 - 91,
                par0.getScaledHeight() - (22.0F + 15.0F * GuiChat.openingAnimation.getOutput().floatValue()),
                0,
                0,
                182,
                22
            );
            drawTexturedModalRect(
                var4 - 91 - 1 + var3.inventory.currentItem * 20,
                par0.getScaledHeight() - (22.0F + 15.0F * GuiChat.openingAnimation.getOutput().floatValue()),
                0,
                22,
                24,
                22
            );
            GlStateManager.enableRescaleNormal();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            RenderHelper.enableGUIStandardItemLighting();

            for (int var5 = 0; var5 < 9; var5++) {
                int var6 = par0.getScaledWidth() / 2 - 90 + var5 * 20 + 2;
                int var7 = (int)(
                    par0.getScaledHeight() - (19.0F + 15.0F * GuiChat.openingAnimation.getOutput().floatValue())
                );
                this.renderHotbarItem(var5, var6, var7, par1, var3);
            }

            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableRescaleNormal();
            GlStateManager.disableBlend();
        }
    }

    public void renderHorseJumpBar(ScaledResolution par0, int par1) {
        this.mc.mcProfiler.startSection("jumpBar");
        this.mc.getTextureManager().bindTexture(Gui.icons);
        float var3 = this.mc.thePlayer.getHorseJumpPower();
        short var4 = 182;
        int var5 = (int)(var3 * (var4 + 1));
        int var6 = par0.getScaledHeight() - 32 + 3;
        this.drawTexturedModalRect(par1, var6, 0, 84, var4, 5);
        if (var5 > 0) {
            this.drawTexturedModalRect(par1, var6, 0, 89, var5, 5);
        }

        this.mc.mcProfiler.endSection();
    }

    public void renderExpBar(ScaledResolution par0, int par1) {
        this.mc.mcProfiler.startSection("expBar");
        this.mc.getTextureManager().bindTexture(Gui.icons);
        int var3 = this.mc.thePlayer.xpBarCap();
        if (var3 > 0) {
            short var4 = 182;
            int var5 = (int)(this.mc.thePlayer.experience * (var4 + 1));
            int var6 = par0.getScaledHeight() - 32 + 3;
            this.drawTexturedModalRect(par1, var6, 0, 64, var4, 5);
            if (var5 > 0) {
                this.drawTexturedModalRect(par1, var6, 0, 69, var5, 5);
            }
        }

        this.mc.mcProfiler.endSection();
        if (this.mc.thePlayer.experienceLevel > 0) {
            this.mc.mcProfiler.startSection("expLevel");
            int var10 = 8453920;
            if (Config.isCustomColors()) {
                var10 = CustomColors.getExpBarTextColor(var10);
            }

            String var11 = "" + this.mc.thePlayer.experienceLevel;
            AbstractFontRenderer var12 = this.getFontRenderer();
            float var7 = (par0.getScaledWidth() - var12.getStringWidth(var11)) / 2.0F;
            int var8 = par0.getScaledHeight() - 31 - 4;
            float var9 = var12 == this.mc.fontRendererObj ? 1.0F : 0.5F;
            var12.drawString(var11, var7 + var9, var8, -16777216);
            RenderUtil.resetColor();
            var12.drawString(var11, var7 - var9, var8, -16777216);
            RenderUtil.resetColor();
            var12.drawString(var11, var7, var8 + var9, -16777216);
            var12.drawString(var11, var7, var8 - var9, -16777216);
            RenderUtil.resetColor();
            var12.drawString(var11, var7, var8, ColorUtil.applyOpacity(var10, 1.0F));
            this.mc.mcProfiler.endSection();
        }
    }

    public void renderSelectedItem(ScaledResolution par0) {
        this.mc.mcProfiler.startSection("selectedItemName");
        if (this.remainingHighlightTicks > 0 && this.highlightingItemStack != null) {
            Serializable var2 = this.highlightingItemStack.getDisplayName();
            if (this.highlightingItemStack.hasDisplayName()) {
                var2 = EnumChatFormatting.ITALIC + var2;
            }

            float var3 = (par0.getScaledWidth() - this.getFontRenderer().getStringWidth(var2)) / 2.0F;
            int var4 = par0.getScaledHeight() - 59;
            if (!this.mc.playerController.shouldDrawHUD()) {
                var4 += 14;
            }

            int var5 = (int)(this.remainingHighlightTicks * 255.0F / 10.0F);
            if (var5 > 0) {
                this.getFontRenderer()
                    .drawStringWithShadow(
                        var2,
                        var3,
                        var4 - 15.0F * GuiChat.openingAnimation.getOutput().floatValue(),
                        ColorUtil.applyOpacity(Color.WHITE, var5 / 255.0F)
                    );
            }
        }

        this.mc.mcProfiler.endSection();
    }

    public void renderDemo(ScaledResolution par0) {
        this.mc.mcProfiler.startSection("demo");
        String var2 = "";
        if (this.mc.theWorld.getTotalWorldTime() >= 120500L) {
            var2 = I18n.format("demo.demoExpired");
        } else {
            var2 = I18n.format(
                "demo.remainingTime",
                StringUtils.ticksToElapsedTime((int)(120500L - this.mc.theWorld.getTotalWorldTime()))
            );
        }

        float var3 = this.getFontRenderer().getStringWidth(var2);
        this.getFontRenderer().drawStringWithShadow(var2, par0.getScaledWidth() - var3 - 10.0F, 5.0F, 16777215);
        this.mc.mcProfiler.endSection();
    }

    protected boolean showCrosshair() {
        if (this.mc.gameSettings.showDebugInfo
            && !this.mc.thePlayer.hasReducedDebug()
            && !this.mc.gameSettings.reducedDebugInfo) {
            return false;
        }

        if (this.mc.playerController.isSpectator()) {
            if (this.mc.pointedEntity != null) {
                return true;
            } else {
                return this.mc.objectMouseOver != null
                        && this.mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK
                    ? this.mc.theWorld.getTileEntity(this.mc.objectMouseOver.getBlockPos()) instanceof IInventory
                    : false;
            }
        } else {
            return true;
        }
    }

    public void renderScoreboardBlur(ScaledResolution par0) {
        Scoreboard var2 = this.mc.theWorld.getScoreboard();
        ScoreObjective var3 = null;
        ScorePlayerTeam var4 = var2.getPlayersTeam(this.mc.thePlayer.getName());
        if (var4 != null) {
            int var5 = var4.getChatFormat().getColorIndex();
            if (var5 >= 0) {
                var3 = var2.getObjectiveInDisplaySlot(3 + var5);
            }
        }

        ScoreObjective var22 = var3 != null ? var3 : var2.getObjectiveInDisplaySlot(1);
        if (var22 != null && Client.INSTANCE.isEnabled(ScoreboardMod.class)) {
            Scoreboard var6 = var22.getScoreboard();
            ArrayList var7 = var6.getSortedScores(var22);
            ArrayList var8 = Lists.newArrayList(
                Iterables.filter(var7, par0x -> par0x.getPlayerName() != null && !par0x.getPlayerName().startsWith("#"))
            );
            if (var8.size() > 15) {
                var7 = Lists.newArrayList(Iterables.skip(var8, var7.size() - 15));
            } else {
                var7 = var8;
            }

            float var9 = this.getScoreboardFontRenderer().getStringWidth(var22.getDisplayName());

            for (Score var11 : var7) {
                ScorePlayerTeam var12 = var6.getPlayersTeam(var11.getPlayerName());
                String var13 = ScorePlayerTeam.formatPlayerName(var12, var11.getPlayerName())
                    + ": "
                    + EnumChatFormatting.RED
                    + var11.getScorePoints();
                var9 = Math.max(var9, this.getScoreboardFontRenderer().getStringWidth(var13));
            }

            int var24 = var7.size() * this.getScoreboardFontRenderer().getHeight();
            int var25 = par0.getScaledHeight() / 2 + var24 / 3 + ScoreboardMod.yOffset.getValue().intValue();
            byte var26 = 3;
            float var27 = par0.getScaledWidth() - var9 - var26;
            int var14 = 0;

            for (Score var16 : var7) {
                var14++;
                ScorePlayerTeam var17 = var6.getPlayersTeam(var16.getPlayerName());
                String var18 = ScorePlayerTeam.formatPlayerName(var17, var16.getPlayerName());
                int var19 = var25 - var14 * this.getScoreboardFontRenderer().getHeight();
                int var20 = par0.getScaledWidth() - var26 + 2;
                drawRect(
                    var27 - 2.0F,
                    var19,
                    var20,
                    var19 + this.getScoreboardFontRenderer().getHeight(),
                    Color.BLACK.getRGB()
                );
                if (var14 == var7.size()) {
                    String var21 = var22.getDisplayName();
                    drawRect(
                        var27 - 2.0F,
                        var19 - this.getScoreboardFontRenderer().getHeight() - 1,
                        var20,
                        var19 - 1,
                        Color.BLACK.getRGB()
                    );
                    drawRect(var27 - 2.0F, var19 - 1, var20, var19, Color.BLACK.getRGB());
                }
            }
        }
    }

    public void renderScoreboard(ScoreObjective par0, ScaledResolution par1) {
        Scoreboard var3 = par0.getScoreboard();
        ArrayList var4 = var3.getSortedScores(par0);
        ArrayList var5 = Lists.newArrayList(
            Iterables.filter(var4, par0x -> par0x.getPlayerName() != null && !par0x.getPlayerName().startsWith("#"))
        );
        if (var5.size() > 15) {
            var4 = Lists.newArrayList(Iterables.skip(var5, var4.size() - 15));
        } else {
            var4 = var5;
        }

        float var6 = this.getScoreboardFontRenderer().getStringWidth(par0.getDisplayName());

        for (Score var8 : var4) {
            ScorePlayerTeam var9 = var3.getPlayersTeam(var8.getPlayerName());
            String var10 = ScorePlayerTeam.formatPlayerName(var9, var8.getPlayerName())
                + ": "
                + EnumChatFormatting.RED
                + var8.getScorePoints();
            var6 = Math.max(var6, this.getScoreboardFontRenderer().getStringWidth(var10));
        }

        int var20 = var4.size() * this.getScoreboardFontRenderer().getHeight();
        int var21 = par1.getScaledHeight() / 2 + var20 / 3 + ScoreboardMod.yOffset.getValue().intValue();
        float var22 = par1.getScaledWidth() - var6 - 3.0F;
        int var23 = 0;
        Color var11 = ColorUtil.applyOpacity(Color.BLACK, 0.29411766F);

        for (Score var13 : var4) {
            var23++;
            ScorePlayerTeam var14 = var3.getPlayersTeam(var13.getPlayerName());
            String var15 = ScorePlayerTeam.formatPlayerName(var14, var13.getPlayerName());
            int var16 = var21 - var23 * this.getScoreboardFontRenderer().getHeight();
            int var17 = par1.getScaledWidth() - 3 + 2;
            GLUtil.startBlend();
            drawRect(var22 - 2.0F, var16, var17, var16 + this.getScoreboardFontRenderer().getHeight(), var11.getRGB());
            this.getScoreboardFontRenderer().drawString(var15, var22, var16, -1, ScoreboardMod.textShadow.isEnabled());
            if (ScoreboardMod.redNumbers.isEnabled()) {
                String var18 = EnumChatFormatting.RED + "" + var13.getScorePoints();
                this.getScoreboardFontRenderer()
                    .drawString(
                        var18,
                        var17 - this.getScoreboardFontRenderer().getStringWidth(var18),
                        var16,
                        -1,
                        ScoreboardMod.textShadow.isEnabled()
                    );
            }

            if (var23 == var4.size()) {
                String var24 = par0.getDisplayName();
                drawRect(
                    var22 - 2.0F,
                    var16 - this.getScoreboardFontRenderer().getHeight() - 1,
                    var17,
                    var16 - 1,
                    var11.getRGB()
                );
                GLUtil.startBlend();
                drawRect(var22 - 2.0F, var16 - 1, var17, var16, var11.getRGB());
                this.getScoreboardFontRenderer()
                    .drawString(
                        var24,
                        var22 + var6 / 2.0F - this.getScoreboardFontRenderer().getStringWidth(var24) / 2.0F,
                        var16 - this.getScoreboardFontRenderer().getHeight(),
                        -1,
                        ScoreboardMod.textShadow.isEnabled()
                    );
            }
        }
    }

    private void renderPlayerStats(ScaledResolution par0) {
        if (this.mc.getRenderViewEntity() instanceof EntityPlayer) {
            EntityPlayer var2 = (EntityPlayer)this.mc.getRenderViewEntity();
            int var3 = MathHelper.ceiling_float_int(var2.getHealth());
            boolean var4 = this.healthUpdateCounter > this.updateCounter
                && (this.healthUpdateCounter - this.updateCounter) / 3L % 2L == 1L;
            if (var3 < this.playerHealth && var2.hurtResistantTime > 0) {
                this.lastSystemTime = Minecraft.getSystemTime();
                this.healthUpdateCounter = this.updateCounter + 20;
            } else if (var3 > this.playerHealth && var2.hurtResistantTime > 0) {
                this.lastSystemTime = Minecraft.getSystemTime();
                this.healthUpdateCounter = this.updateCounter + 10;
            }

            if (Minecraft.getSystemTime() - this.lastSystemTime > 1000L) {
                this.playerHealth = var3;
                this.lastPlayerHealth = var3;
                this.lastSystemTime = Minecraft.getSystemTime();
            }

            this.playerHealth = var3;
            int var5 = this.lastPlayerHealth;
            this.rand.setSeed(this.updateCounter * 312871L);
            int var6 = par0.getScaledWidth() / 2;
            FoodStats var7 = var2.getFoodStats();
            int var8 = var7.getFoodLevel();
            IAttributeInstance var9 = var2.getEntityAttribute(SharedMonsterAttributes.maxHealth);
            int var10 = var6 - 91;
            int var11 = var6 + 91;
            int var12 = par0.getScaledHeight() - 39;
            float var13 = (float)var9.getAttributeValue();
            int var14 = MathHelper.ceiling_float_int((var13 + var2.getAbsorptionAmount()) / 2.0F / 10.0F);
            int var15 = Math.max(10 - (var14 - 2), 3);
            int var16 = var12 - (var14 - 1) * var15 - 10;
            float var17 = var2.getAbsorptionAmount();
            int var18 = var2.getTotalArmorValue();
            int var19 = -1;
            if (var2.isPotionActive(Potion.regeneration)) {
                var19 = this.updateCounter % MathHelper.ceiling_float_int(var13 + 5.0F);
            }

            this.mc.mcProfiler.startSection("armor");

            for (int var20 = 0; var20 < 10; var20++) {
                if (var18 > 0) {
                    int var21 = var10 + var20 * 8;
                    if (var20 * 2 + 1 < var18) {
                        this.drawTexturedModalRect(var21, var16, 34, 9, 9, 9);
                    }

                    if (var20 * 2 + 1 == var18) {
                        this.drawTexturedModalRect(var21, var16, 25, 9, 9, 9);
                    }

                    if (var20 * 2 + 1 > var18) {
                        this.drawTexturedModalRect(var21, var16, 16, 9, 9, 9);
                    }
                }
            }

            this.mc.mcProfiler.endStartSection("health");

            for (int var31 = MathHelper.ceiling_float_int((var13 + var2.getAbsorptionAmount()) / 2.0F) - 1;
                var31 >= 0;
                var31--
            ) {
                byte var33 = 16;
                if (var2.isPotionActive(Potion.poison)) {
                    var33 += 36;
                } else if (var2.isPotionActive(Potion.wither)) {
                    var33 += 72;
                }

                int var22 = MathHelper.ceiling_float_int((var31 + 1) / 10.0F) - 1;
                int var23 = var10 + var31 % 10 * 8;
                int var24 = var12 - var22 * var15;
                if (var3 <= 4) {
                    var24 += this.rand.nextInt(2);
                }

                if (var31 == var19) {
                    var24 -= 2;
                }

                byte var25 = 0;
                if (var2.worldObj.getWorldInfo().isHardcoreModeEnabled()) {
                    var25 = 5;
                }

                if (var4) {
                    this.drawTexturedModalRect(var23, var24, 25, 9 * var25, 9, 9);
                    if (var31 * 2 + 1 < var5) {
                        this.drawTexturedModalRect(var23, var24, var33 + 54, 9 * var25, 9, 9);
                    }

                    if (var31 * 2 + 1 == var5) {
                        this.drawTexturedModalRect(var23, var24, var33 + 63, 9 * var25, 9, 9);
                    }
                } else {
                    this.drawTexturedModalRect(var23, var24, 16, 9 * var25, 9, 9);
                }

                if (var17 <= 0.0F) {
                    if (var31 * 2 + 1 < var3) {
                        this.drawTexturedModalRect(var23, var24, var33 + 36, 9 * var25, 9, 9);
                    }

                    if (var31 * 2 + 1 == var3) {
                        this.drawTexturedModalRect(var23, var24, var33 + 45, 9 * var25, 9, 9);
                    }
                } else {
                    if (var17 == var2.getAbsorptionAmount() && var2.getAbsorptionAmount() % 2.0F == 1.0F) {
                        this.drawTexturedModalRect(var23, var24, var33 + 153, 9 * var25, 9, 9);
                    } else {
                        this.drawTexturedModalRect(var23, var24, var33 + 144, 9 * var25, 9, 9);
                    }

                    var17 -= 2.0F;
                }
            }

            Entity var32 = var2.ridingEntity;
            if (var32 == null) {
                this.mc.mcProfiler.endStartSection("food");

                for (int var35 = 0; var35 < 10; var35++) {
                    int var38 = var12;
                    byte var41 = 16;
                    byte var45 = 0;
                    if (var2.isPotionActive(Potion.hunger)) {
                        var41 += 36;
                        var45 = 13;
                    }

                    if (var2.getFoodStats().getSaturationLevel() <= 0.0F && this.updateCounter % (var8 * 3 + 1) == 0) {
                        var38 = var12 + (this.rand.nextInt(3) - 1);
                    }

                    int var48 = var11 - var35 * 8 - 9;
                    this.drawTexturedModalRect(var48, var38, 16 + var45 * 9, 27, 9, 9);
                    if (var35 * 2 + 1 < var8) {
                        this.drawTexturedModalRect(var48, var38, var41 + 36, 27, 9, 9);
                    }

                    if (var35 * 2 + 1 == var8) {
                        this.drawTexturedModalRect(var48, var38, var41 + 45, 27, 9, 9);
                    }
                }
            } else if (var32 instanceof EntityLivingBase) {
                this.mc.mcProfiler.endStartSection("mountHealth");
                EntityLivingBase var34 = (EntityLivingBase)var32;
                int var37 = (int)Math.ceil(var34.getHealth());
                float var40 = var34.getMaxHealth();
                int var43 = (int)(var40 + 0.5F) / 2;
                var43 = Math.min(var43, 30);
                int var47 = var12;

                for (byte var26 = 0; var43 > 0; var26 += 20) {
                    int var27 = Math.min(var43, 10);
                    var43 -= var27;

                    for (int var28 = 0; var28 < var27; var28++) {
                        byte var29 = 52;
                        int var30 = var11 - var28 * 8 - 9;
                        this.drawTexturedModalRect(var30, var47, var29, 9, 9, 9);
                        if (var28 * 2 + 1 + var26 < var37) {
                            this.drawTexturedModalRect(var30, var47, var29 + 36, 9, 9, 9);
                        }

                        if (var28 * 2 + 1 + var26 == var37) {
                            this.drawTexturedModalRect(var30, var47, var29 + 45, 9, 9, 9);
                        }
                    }

                    var47 -= 10;
                }
            }

            this.mc.mcProfiler.endStartSection("air");
            if (var2.isInsideOfMaterial(Material.water)) {
                int var36 = this.mc.thePlayer.getAir();
                int var39 = MathHelper.ceiling_double_int((var36 - 2) * 10.0 / 300.0);
                int var42 = MathHelper.ceiling_double_int(var36 * 10.0 / 300.0) - var39;

                for (int var46 = 0; var46 < var39 + var42; var46++) {
                    if (var46 < var39) {
                        this.drawTexturedModalRect(var11 - var46 * 8 - 9, var16, 16, 18, 9, 9);
                    } else {
                        this.drawTexturedModalRect(var11 - var46 * 8 - 9, var16, 25, 18, 9, 9);
                    }
                }
            }

            this.mc.mcProfiler.endSection();
        }
    }

    private void renderBossHealth() {
        if (BossStatus.bossName != null && BossStatus.statusBarTime > 0) {
            BossStatus.statusBarTime--;
            IFontRenderer var1 = this.mc.fontRendererObj;
            ScaledResolution var2 = new ScaledResolution(this.mc);
            int var3 = var2.getScaledWidth();
            short var4 = 182;
            int var5 = var2.getScaledWidth() / 2 - 91;
            int var6 = (int)(BossStatus.healthScale * (var4 + 1));
            byte var7 = 12;
            this.drawTexturedModalRect(var5, var7, 0, 74, var4, 5);
            this.drawTexturedModalRect(var5, var7, 0, 74, var4, 5);
            if (var6 > 0) {
                this.drawTexturedModalRect(var5, var7, 0, 79, var6, 5);
            }

            String var8 = BossStatus.bossName;
            this.getFontRenderer()
                .drawStringWithShadow(
                    var8, var3 / 2.0F - this.getFontRenderer().getStringWidth(var8) / 2.0F, 2.0F, 16777215
                );
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.mc.getTextureManager().bindTexture(icons);
        }
    }

    private void renderPumpkinOverlay(ScaledResolution par0) {
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.disableAlpha();
        this.mc.getTextureManager().bindTexture(pumpkinBlurTexPath);
        Tessellator var2 = Tessellator.getInstance();
        WorldRenderer var3 = var2.getWorldRenderer();
        var3.begin(7, DefaultVertexFormats.POSITION_TEX);
        var3.pos(0.0, par0.getScaledHeight(), -90.0).tex(0.0, 1.0).endVertex();
        var3.pos(par0.getScaledWidth(), par0.getScaledHeight(), -90.0).tex(1.0, 1.0).endVertex();
        var3.pos(par0.getScaledWidth(), 0.0, -90.0).tex(1.0, 0.0).endVertex();
        var3.pos(0.0, 0.0, -90.0).tex(0.0, 0.0).endVertex();
        var2.draw();
        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.enableAlpha();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private void renderVignette(float par0, ScaledResolution par1) {
        if (!Config.isVignetteEnabled()) {
            GlStateManager.enableDepth();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        } else {
            par0 = 1.0F - par0;
            par0 = MathHelper.clamp_float(par0, 0.0F, 1.0F);
            WorldBorder var3 = this.mc.theWorld.getWorldBorder();
            float var4 = (float)var3.getClosestDistance(this.mc.thePlayer);
            double var5 = Math.min(
                var3.getResizeSpeed() * var3.getWarningTime() * 1000.0,
                Math.abs(var3.getTargetSize() - var3.getDiameter())
            );
            double var7 = Math.max(var3.getWarningDistance(), var5);
            if (var4 < var7) {
                var4 = 1.0F - (float)(var4 / var7);
            } else {
                var4 = 0.0F;
            }

            this.prevVignetteBrightness = (float)(
                this.prevVignetteBrightness + (par0 - this.prevVignetteBrightness) * 0.01
            );
            GlStateManager.disableDepth();
            GlStateManager.depthMask(false);
            GlStateManager.tryBlendFuncSeparate(0, 769, 1, 0);
            if (var4 > 0.0F) {
                GlStateManager.color(0.0F, var4, var4, 1.0F);
            } else {
                GlStateManager.color(
                    this.prevVignetteBrightness, this.prevVignetteBrightness, this.prevVignetteBrightness, 1.0F
                );
            }

            this.mc.getTextureManager().bindTexture(vignetteTexPath);
            Tessellator var9 = Tessellator.getInstance();
            WorldRenderer var10 = var9.getWorldRenderer();
            var10.begin(7, DefaultVertexFormats.POSITION_TEX);
            var10.pos(0.0, par1.getScaledHeight(), -90.0).tex(0.0, 1.0).endVertex();
            var10.pos(par1.getScaledWidth(), par1.getScaledHeight(), -90.0).tex(1.0, 1.0).endVertex();
            var10.pos(par1.getScaledWidth(), 0.0, -90.0).tex(1.0, 0.0).endVertex();
            var10.pos(0.0, 0.0, -90.0).tex(0.0, 0.0).endVertex();
            var9.draw();
            GlStateManager.depthMask(true);
            GlStateManager.enableDepth();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        }
    }

    private void renderPortal(float par0, ScaledResolution par1) {
        if (par0 < 1.0F) {
            par0 *= par0;
            par0 *= par0;
            par0 = par0 * 0.8F + 0.2F;
        }

        GlStateManager.disableAlpha();
        GlStateManager.disableDepth();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0F, 1.0F, 1.0F, par0);
        this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
        TextureAtlasSprite var3 = this.mc
            .getBlockRendererDispatcher()
            .getBlockModelShapes()
            .getTexture(Blocks.portal.getDefaultState());
        float var4 = var3.getMinU();
        float var5 = var3.getMinV();
        float var6 = var3.getMaxU();
        float var7 = var3.getMaxV();
        Tessellator var8 = Tessellator.getInstance();
        WorldRenderer var9 = var8.getWorldRenderer();
        var9.begin(7, DefaultVertexFormats.POSITION_TEX);
        var9.pos(0.0, par1.getScaledHeight(), -90.0).tex(var4, var7).endVertex();
        var9.pos(par1.getScaledWidth(), par1.getScaledHeight(), -90.0).tex(var6, var7).endVertex();
        var9.pos(par1.getScaledWidth(), 0.0, -90.0).tex(var6, var5).endVertex();
        var9.pos(0.0, 0.0, -90.0).tex(var4, var5).endVertex();
        var8.draw();
        GlStateManager.depthMask(true);
        GlStateManager.enableDepth();
        GlStateManager.enableAlpha();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
    }

    private void renderHotbarItem(int par0, int par1, int par2, float par3, EntityPlayer par4) {
        ItemStack var6 = par4.inventory.mainInventory[par0];
        if (var6 != null) {
            float var7 = var6.animationsToGo - par3;
            if (var7 > 0.0F) {
                GlStateManager.pushMatrix();
                float var8 = 1.0F + var7 / 5.0F;
                GlStateManager.translate(par1 + 8, par2 + 12, 0.0F);
                GlStateManager.scale(1.0F / var8, (var8 + 1.0F) / 2.0F, 1.0F);
                GlStateManager.translate(-(par1 + 8), -(par2 + 12), 0.0F);
            }

            this.itemRenderer.renderItemAndEffectIntoGUI(var6, par1, par2);
            if (var7 > 0.0F) {
                GlStateManager.popMatrix();
            }

            this.itemRenderer.renderItemOverlays(this.mc.fontRendererObj, var6, par1, par2);
        }
    }

    public void updateTick() {
        if (this.recordPlayingUpFor > 0) {
            this.recordPlayingUpFor--;
        }

        if (this.titlesTimer > 0) {
            this.titlesTimer--;
            if (this.titlesTimer <= 0) {
                this.displayedTitle = "";
                this.displayedSubTitle = "";
            }
        }

        this.updateCounter++;
        if (this.mc.thePlayer != null) {
            Scaffold var2 = Client.INSTANCE.getModuleCollection().getModule(Scaffold.class);
            ItemStack var1;
            if (var2 != null && var2.isEnabled() && var2.itemSpoof.isEnabled()) {
                int var3 = var2.getSlot();
                var1 = var3 >= 0
                    ? this.mc.thePlayer.inventory.getStackInSlot(var3)
                    : this.mc.thePlayer.inventory.getCurrentItem();
            } else {
                var1 = this.mc.thePlayer.inventory.getCurrentItem();
            }

            if (var1 == null) {
                this.remainingHighlightTicks = 0;
            } else if (this.highlightingItemStack != null
                && var1.getItem() == this.highlightingItemStack.getItem()
                && ItemStack.areItemStackTagsEqual(var1, this.highlightingItemStack)
                && (var1.isItemStackDamageable() || var1.getMetadata() == this.highlightingItemStack.getMetadata())) {
                if (this.remainingHighlightTicks > 0) {
                    this.remainingHighlightTicks--;
                }
            } else {
                this.remainingHighlightTicks = 40;
            }

            this.highlightingItemStack = var1;
        }
    }

    public void setRecordPlayingMessage(String par0) {
        this.setRecordPlaying(I18n.format("record.nowPlaying", par0), true);
    }

    public void setRecordPlaying(String par0, boolean par1) {
        this.skipFadeIn = Fixes.skipActionbarFadeInOnRefresh && this.recordPlayingUpFor > 0;
        this.recordPlaying = par0;
        this.recordPlayingUpFor = 60;
        this.recordIsPlaying = par1;
    }

    public void displayTitle(String par0, String par1, int par2, int par3, int par4) {
        if (par0 == null && par1 == null && par2 < 0 && par3 < 0 && par4 < 0) {
            this.displayedTitle = "";
            this.displayedSubTitle = "";
            this.titlesTimer = 0;
        } else if (par0 != null) {
            this.displayedTitle = par0;
            this.titlesTimer = this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut;
        } else if (par1 != null) {
            this.displayedSubTitle = par1;
        } else {
            if (par2 >= 0) {
                this.titleFadeIn = par2;
            }

            if (par3 >= 0) {
                this.titleDisplayTime = par3;
            }

            if (par4 >= 0) {
                this.titleFadeOut = par4;
            }

            if (this.titlesTimer > 0) {
                this.titlesTimer = this.titleFadeIn + this.titleDisplayTime + this.titleFadeOut;
            }
        }
    }

    public void setRecordPlaying(IChatComponent par0, boolean par1) {
        this.setRecordPlaying(par0.getUnformattedText(), par1);
    }

    public GuiNewChat getChatGUI() {
        return this.persistantChatGUI;
    }

    public int getUpdateCounter() {
        return this.updateCounter;
    }

    public AbstractFontRenderer getFontRenderer() {
        return this.mc.fontRendererObj;
    }

    public AbstractFontRenderer getScoreboardFontRenderer() {
        return ScoreboardMod.customFont.isEnabled() ? tenacityFont20 : this.mc.fontRendererObj;
    }

    public GuiSpectator getSpectatorGui() {
        return this.spectatorGui;
    }

    public GuiPlayerTabOverlay getTabList() {
        return this.overlayPlayerList;
    }

    public void resetPlayersOverlayFooterHeader() {
        this.overlayPlayerList.resetFooterHeader();
    }
}
