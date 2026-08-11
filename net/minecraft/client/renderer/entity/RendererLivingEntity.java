package net.minecraft.client.renderer.entity;

import dev.tenacity.module.impl.display.TargetHUDMod;
import dev.tenacity.event.impl.game.GameCloseEvent;
import dev.tenacity.event.impl.render.RenderModelEvent;
import dev.tenacity.module.impl.render.ESP2D;
import dev.tenacity.Client;
import dev.tenacity.module.impl.mods.CustomModel;
import dev.tenacity.utils.client.addons.api.objects.Entity;
import com.google.common.collect.Lists;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelSpider;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.src.Config;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.optifine.EmissiveTextures;
import net.optifine.entity.model.CustomEntityModels;
import net.optifine.shaders.Shaders;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class RendererLivingEntity<T extends EntityLivingBase> extends Render<T> {
    private static final Logger logger = LogManager.getLogger();
    private static final DynamicTexture textureBrightness = new DynamicTexture(16, 16);
    public ModelBase mainModel;
    protected FloatBuffer brightnessBuffer = GLAllocation.createDirectFloatBuffer(4);
    protected List<LayerRenderer<T>> layerRenderers = Lists.newArrayList();
    protected boolean renderOutlines = false;
    public static float NAME_TAG_RANGE = 64.0F;
    public static float NAME_TAG_RANGE_SNEAK = 32.0F;
    public EntityLivingBase renderEntity;
    public float renderLimbSwing;
    public float renderLimbSwingAmount;
    public float renderAgeInTicks;
    public float renderHeadYaw;
    public float renderHeadPitch;
    public float renderScaleFactor;
    public float renderPartialTicks;
    private boolean renderModelPushMatrix;
    private boolean renderLayersPushMatrix;
    public static final boolean animateModelLiving = Boolean.getBoolean("animate.model.living");
    private ESP2D esp2D;

    public RendererLivingEntity(RenderManager par0, ModelBase par1, float par2) {
        super(par0);
        this.mainModel = par1;
        this.shadowSize = par2;
        this.renderModelPushMatrix = this.mainModel instanceof ModelSpider;
    }

    public <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean addLayer(U par0) {
        return this.layerRenderers.add(par0);
    }

    protected <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean removeLayer(U par0) {
        return this.layerRenderers.remove(par0);
    }

    public ModelBase getMainModel() {
        return this.mainModel;
    }

    protected float interpolateRotation(float par0, float par1, float par2) {
        float var4 = par1 - par0;

        while (var4 < -180.0F) {
            var4 += 360.0F;
        }

        while (var4 >= 180.0F) {
            var4 -= 360.0F;
        }

        return par0 + par2 * var4;
    }

    public void transformHeldFull3DItemLayer() {
    }

    public void doRender(T par0, double par1, double par2, double par3, float par4, float par5) {
        Entity var10 = new Entity(par0, this, par5, par1, par3, (double)par5);
        Client.INSTANCE.getEventProtocol().handleEvent(var10);
        if (!var10.isCancelled()) {
            if (animateModelLiving) {
                par0.limbSwingAmount = 1.0F;
            }

            GlStateManager.pushMatrix();
            GlStateManager.disableCull();
            this.mainModel.swingProgress = this.getSwingProgress((T)par0, par5);
            this.mainModel.isRiding = par0.isRiding();
            this.mainModel.isChild = par0.isChild();

            try {
                float var11 = this.interpolateRotation(par0.prevRenderYawOffset, par0.renderYawOffset, par5);
                float var12 = this.interpolateRotation(par0.prevRotationYawHead, par0.rotationYawHead, par5);
                float var13 = var12 - var11;
                if (this.mainModel.isRiding && par0.ridingEntity instanceof EntityLivingBase) {
                    EntityLivingBase var14 = (EntityLivingBase)par0.ridingEntity;
                    var11 = this.interpolateRotation(var14.prevRenderYawOffset, var14.renderYawOffset, par5);
                    var13 = var12 - var11;
                    float var15 = MathHelper.wrapAngleTo180_float(var13);
                    if (var15 < -85.0F) {
                        var15 = -85.0F;
                    }

                    if (var15 >= 85.0F) {
                        var15 = 85.0F;
                    }

                    var11 = var12 - var15;
                    if (var15 * var15 > 2500.0F) {
                        var11 += var15 * 0.2F;
                    }

                    var13 = var12 - var11;
                }

                float var23 = par0 == this.renderManager.livingPlayer
                    ? par0.prevRotationPitchHead + (par0.rotationPitchHead - par0.prevRotationPitchHead) * par5
                    : par0.prevRotationPitch + (par0.rotationPitch - par0.prevRotationPitch) * par5;
                this.renderLivingAt((T)par0, par1, par3, (double)par5);
                float var24 = this.handleRotationFloat((T)par0, par5);
                this.rotateCorpse((T)par0, var24, var11, par5);
                GlStateManager.enableRescaleNormal();
                GlStateManager.scale(-1.0F, -1.0F, 1.0F);
                this.preRenderCallback((T)par0, par5);
                float var16 = 0.0625F;
                GlStateManager.translate(0.0F, -1.5078125F, 0.0F);
                float var17 = par0.prevLimbSwingAmount + (par0.limbSwingAmount - par0.prevLimbSwingAmount) * par5;
                float var18 = par0.limbSwing - par0.limbSwingAmount * (1.0F - par5);
                if (par0.isChild()) {
                    var18 *= 3.0F;
                }

                if (var17 > 1.0F) {
                    var17 = 1.0F;
                }

                GlStateManager.enableAlpha();
                this.mainModel.setLivingAnimations(par0, var18, var17, par5);
                this.mainModel.setRotationAngles(var18, var17, var24, var13, var23, 0.0625F, par0);
                if (CustomEntityModels.isActive()) {
                    this.renderEntity = par0;
                    this.renderLimbSwing = var18;
                    this.renderLimbSwingAmount = var17;
                    this.renderAgeInTicks = var24;
                    this.renderHeadYaw = var13;
                    this.renderHeadPitch = var23;
                    this.renderScaleFactor = var16;
                    this.renderPartialTicks = par5;
                }

                if (this.renderOutlines) {
                    boolean var25 = this.setScoreTeamColor((T)par0);
                    this.renderModel((T)par0, var18, var17, var24, var13, var23, 0.0625F, par5);
                    if (var25) {
                        this.unsetScoreTeamColor();
                    }
                } else {
                    boolean var19 = this.setDoRenderBrightness((T)par0, par5);
                    if (EmissiveTextures.isActive()) {
                        EmissiveTextures.beginRender();
                    }

                    if (this.renderModelPushMatrix) {
                        GlStateManager.pushMatrix();
                    }

                    this.renderModel((T)par0, var18, var17, var24, var13, var23, 0.0625F, par5);
                    if (this.renderModelPushMatrix) {
                        GlStateManager.popMatrix();
                    }

                    if (EmissiveTextures.isActive()) {
                        if (EmissiveTextures.hasEmissive()) {
                            this.renderModelPushMatrix = true;
                            EmissiveTextures.beginRenderEmissive();
                            GlStateManager.pushMatrix();
                            this.renderModel((T)par0, var18, var17, var24, var13, var23, var16, par5);
                            GlStateManager.popMatrix();
                            EmissiveTextures.endRenderEmissive();
                        }

                        EmissiveTextures.endRender();
                    }

                    if (var19) {
                        this.unsetBrightness();
                    }

                    GlStateManager.depthMask(true);
                    if ((!(par0 instanceof EntityPlayer) || !((EntityPlayer)par0).isSpectator()) && TargetHUDMod.renderLayers) {
                        this.renderLayers((T)par0, var18, var17, par5, var24, var13, var23, 0.0625F);
                    }
                }

                if (CustomEntityModels.isActive()) {
                    this.renderEntity = null;
                }

                GlStateManager.disableRescaleNormal();
            } catch (Exception var20) {
                logger.error("Couldn't render entity", var20);
            }

            GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
            GlStateManager.enableTexture2D();
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
            GlStateManager.enableCull();
            GlStateManager.popMatrix();
            if (!this.renderOutlines) {
                super.doRender((T)par0, par1, par3, (double)par5, par4, par5);
            }

            var10.setPost();
            Client.INSTANCE.getEventProtocol().handleEvent(var10);
        }
    }

    protected boolean setScoreTeamColor(T par0) {
        int var2 = 16777215;
        if (par0 instanceof EntityPlayer) {
            ScorePlayerTeam var3 = (ScorePlayerTeam)par0.getTeam();
            if (var3 != null) {
                String var4 = IFontRenderer.getFormatFromString(var3.getColorPrefix());
                if (var4.length() >= 2) {
                    var2 = this.getFontRendererFromRenderManager().getColorCode(var4.charAt(1));
                }
            }
        }

        float var6 = (var2 >> 16 & 0xFF) / 255.0F;
        float var7 = (var2 >> 8 & 0xFF) / 255.0F;
        float var5 = (var2 & 0xFF) / 255.0F;
        GlStateManager.disableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.color(var6, var7, var5, 1.0F);
        GlStateManager.disableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.disableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        return true;
    }

    protected void unsetScoreTeamColor() {
        GlStateManager.enableLighting();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.enableTexture2D();
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
    }

    protected void renderModel(
        T par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        boolean var9 = !par0.isInvisible();
        boolean var10 = !var9 && !par0.isInvisibleToPlayer(Minecraft.getMinecraft().thePlayer);
        if (var9 || var10) {
            if (var10) {
                GlStateManager.pushMatrix();
                GlStateManager.color(1.0F, 1.0F, 1.0F, 0.15F);
                GlStateManager.depthMask(false);
                GlStateManager.enableBlend();
                GlStateManager.blendFunc(770, 771);
                GlStateManager.alphaFunc(516, 0.003921569F);
            }

            if (!this.bindEntityTexture((T)par0)) {
                return;
            }

            GL11.glDisable(3008);
            RenderModelEvent var11 = new RenderModelEvent(
                par0,
                () -> this.mainModel.render(par0, par1, par2, par3, par4, par5, par6),
                () -> this.renderLayers((T)par0, par1, par2, par7, par3, par4, par5, par6)
            );
            Client.INSTANCE.getEventProtocol().handleEvent(var11);
            GL11.glEnable(3008);
            var11.drawModel();
            var11.setPost();
            Client.INSTANCE.getEventProtocol().handleEvent(var11);
            if (var10) {
                GlStateManager.disableBlend();
                GlStateManager.alphaFunc(516, 0.1F);
                GlStateManager.popMatrix();
                GlStateManager.depthMask(true);
            }
        }
    }

    protected boolean setDoRenderBrightness(T par0, float par1) {
        return this.setBrightness((T)par0, par1, true);
    }

    protected boolean setBrightness(T par0, float par1, boolean par2) {
        float var4 = par0.getBrightness(par1);
        int var5 = this.getColorMultiplier((T)par0, var4, par1);
        boolean var6 = (var5 >> 24 & 0xFF) > 0;
        boolean var7 = par0.hurtTime > 0 || par0.deathTime > 0;
        if (!var6 && !var7) {
            return false;
        }

        if (!var6 && !par2) {
            return false;
        }

        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableTexture2D();
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.GL_PRIMARY_COLOR);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND1_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, 7681);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_ALPHA, OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_ALPHA, 770);
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GlStateManager.enableTexture2D();
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, OpenGlHelper.GL_INTERPOLATE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.GL_CONSTANT);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE2_RGB, OpenGlHelper.GL_CONSTANT);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND1_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND2_RGB, 770);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, 7681);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_ALPHA, OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_ALPHA, 770);
        ((Buffer)this.brightnessBuffer).position(0);
        if (var7) {
            this.brightnessBuffer.put(1.0F);
            this.brightnessBuffer.put(0.0F);
            this.brightnessBuffer.put(0.0F);
            this.brightnessBuffer.put(0.3F);
            if (Config.isShaders()) {
                Shaders.setEntityColor(1.0F, 0.0F, 0.0F, 0.3F);
            }
        } else {
            float var8 = (var5 >> 24 & 0xFF) / 255.0F;
            float var9 = (var5 >> 16 & 0xFF) / 255.0F;
            float var10 = (var5 >> 8 & 0xFF) / 255.0F;
            float var11 = (var5 & 0xFF) / 255.0F;
            this.brightnessBuffer.put(var9);
            this.brightnessBuffer.put(var10);
            this.brightnessBuffer.put(var11);
            this.brightnessBuffer.put(1.0F - var8);
            if (Config.isShaders()) {
                Shaders.setEntityColor(var9, var10, var11, 1.0F - var8);
            }
        }

        ((Buffer)this.brightnessBuffer).flip();
        GL11.glTexEnv(8960, 8705, this.brightnessBuffer);
        GlStateManager.setActiveTexture(OpenGlHelper.GL_TEXTURE2);
        GlStateManager.enableTexture2D();
        GlStateManager.bindTexture(textureBrightness.getGlTextureId());
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.lightmapTexUnit);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND1_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, 7681);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_ALPHA, OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_ALPHA, 770);
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        return true;
    }

    protected void unsetBrightness() {
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        GlStateManager.enableTexture2D();
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.GL_PRIMARY_COLOR);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND1_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_ALPHA, OpenGlHelper.defaultTexUnit);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE1_ALPHA, OpenGlHelper.GL_PRIMARY_COLOR);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_ALPHA, 770);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND1_ALPHA, 770);
        GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND1_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, 5890);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_ALPHA, 770);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_ALPHA, 5890);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.setActiveTexture(OpenGlHelper.GL_TEXTURE2);
        GlStateManager.disableTexture2D();
        GlStateManager.bindTexture(0);
        GL11.glTexEnvi(8960, 8704, OpenGlHelper.GL_COMBINE);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_RGB, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND1_RGB, 768);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_RGB, 5890);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE1_RGB, OpenGlHelper.GL_PREVIOUS);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_COMBINE_ALPHA, 8448);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_OPERAND0_ALPHA, 770);
        GL11.glTexEnvi(8960, OpenGlHelper.GL_SOURCE0_ALPHA, 5890);
        GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        if (Config.isShaders()) {
            Shaders.setEntityColor(0.0F, 0.0F, 0.0F, 0.0F);
        }
    }

    protected void renderLivingAt(T par0, double par1, double par2, double par3) {
        GlStateManager.translate((float)par1, (float)par3, (float)par3);
    }

    protected void rotateCorpse(T par0, float par1, float par2, float par3) {
        GlStateManager.rotate(180.0F - par2, 0.0F, 1.0F, 0.0F);
        if (par0.deathTime > 0) {
            float var5 = (par0.deathTime + par3 - 1.0F) / 20.0F * 1.6F;
            var5 = MathHelper.sqrt_float(var5);
            if (var5 > 1.0F) {
                var5 = 1.0F;
            }

            GlStateManager.rotate(var5 * this.getDeathMaxRotation((T)par0), 0.0F, 0.0F, 1.0F);
        } else {
            String var7 = EnumChatFormatting.getTextWithoutFormattingCodes(par0.getName());
            if (var7 != null
                && (var7.equals("Dinnerbone") || var7.equals("Grumm"))
                && (!(par0 instanceof EntityPlayer) || ((EntityPlayer)par0).isWearing(EnumPlayerModelParts.CAPE))) {
                GlStateManager.translate(0.0F, par0.height + 0.1F, 0.0F);
                GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
            }
        }
    }

    protected float getSwingProgress(T par0, float par1) {
        return par0.getSwingProgress(par1);
    }

    protected float handleRotationFloat(T par0, float par1) {
        return par0.ticksExisted + par1;
    }

    protected void renderLayers(
        T par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        for (LayerRenderer var10 : this.layerRenderers) {
            if (!(par0 instanceof EntityPlayer) || !CustomModel.enabled || var10 instanceof LayerHeldItem) {
                boolean var11 = this.setBrightness((T)par0, par3, var10.shouldCombineTextures());
                if (EmissiveTextures.isActive()) {
                    EmissiveTextures.beginRender();
                }

                if (this.renderLayersPushMatrix) {
                    GlStateManager.pushMatrix();
                }

                var10.doRenderLayer(par0, par1, par2, par3, par4, par5, par6, par7);
                if (this.renderLayersPushMatrix) {
                    GlStateManager.popMatrix();
                }

                if (EmissiveTextures.isActive()) {
                    if (EmissiveTextures.hasEmissive()) {
                        this.renderLayersPushMatrix = true;
                        EmissiveTextures.beginRenderEmissive();
                        GlStateManager.pushMatrix();
                        var10.doRenderLayer(par0, par1, par2, par3, par4, par5, par6, par7);
                        GlStateManager.popMatrix();
                        EmissiveTextures.endRenderEmissive();
                    }

                    EmissiveTextures.endRender();
                }

                if (var11) {
                    this.unsetBrightness();
                }
            }
        }
    }

    protected float getDeathMaxRotation(T par0) {
        return 90.0F;
    }

    protected int getColorMultiplier(T par0, float par1, float par2) {
        return 0;
    }

    protected void preRenderCallback(T par0, float par1) {
    }

    public void renderName(T par0, double par1, double par2, double par3) {
        if (par0 instanceof EntityPlayer) {
            GameCloseEvent var8 = new GameCloseEvent();
            Client.INSTANCE.getEventProtocol().handleEvent(var8);
            if (var8.isCancelled()) {
                return;
            }
        }

        if (this.esp2D == null) {
            this.esp2D = Client.INSTANCE.getModuleCollection().getModule(ESP2D.class);
        }

        if (this.canRenderName((T)par0)) {
            double var17 = par0.getDistanceSqToEntity(this.renderManager.livingPlayer);
            float var10 = par0.isSneaking() ? NAME_TAG_RANGE_SNEAK : NAME_TAG_RANGE;
            if (var17 < var10 * var10) {
                String var11 = par0.getDisplayName().getFormattedText();
                float var12 = 0.02666667F;
                GlStateManager.alphaFunc(516, 0.1F);
                if (par0.isSneaking()) {
                    IFontRenderer var13 = this.getFontRendererFromRenderManager();
                    GlStateManager.pushMatrix();
                    GlStateManager.translate(
                        (float)par1,
                        (float)par3 + par0.height + 0.5F - (par0.isChild() ? par0.height / 2.0F : 0.0F),
                        (float)par3
                    );
                    GL11.glNormal3f(0.0F, 1.0F, 0.0F);
                    GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
                    GlStateManager.rotate(this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
                    GlStateManager.scale(-0.02666667F, -0.02666667F, 0.02666667F);
                    GlStateManager.translate(0.0F, 9.374999F, 0.0F);
                    GlStateManager.disableLighting();
                    GlStateManager.depthMask(false);
                    GlStateManager.enableBlend();
                    GlStateManager.disableTexture2D();
                    GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                    int var14 = (int)(var13.getStringWidth(var11) / 2.0F);
                    Tessellator var15 = Tessellator.getInstance();
                    WorldRenderer var16 = var15.getWorldRenderer();
                    var16.begin(7, DefaultVertexFormats.POSITION_COLOR);
                    var16.pos(-var14 - 1, -1.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                    var16.pos(-var14 - 1, 8.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                    var16.pos(var14 + 1, 8.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                    var16.pos(var14 + 1, -1.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                    var15.draw();
                    GlStateManager.enableTexture2D();
                    GlStateManager.depthMask(true);
                    var13.drawString(var11, -var13.getStringWidth(var11) / 2.0F, 0.0F, 553648127);
                    GlStateManager.enableLighting();
                    GlStateManager.disableBlend();
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    GlStateManager.popMatrix();
                } else {
                    boolean var18 = this.esp2D.isEnabled() && this.esp2D.boxEsp.isEnabled();
                    this.renderOffsetLivingLabel(
                        (T)par0,
                        par1,
                        par3 - ((par0.isChild() ? par0.height / 2.0F : 0.0) - (var18 ? 0.25F : 0.0F)),
                        par3,
                        var11,
                        0.02666667F,
                        var17
                    );
                }
            }
        }
    }

    protected boolean canRenderName(T par0) {
        EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
        if (par0 instanceof EntityPlayer && par0 != var2) {
            Team var3 = par0.getTeam();
            Team var4 = var2.getTeam();
            if (var3 != null) {
                Team.EnumVisible var5 = var3.getNameTagVisibility();
                switch (var5) {
                    case ALWAYS:
                        return true;
                    case NEVER:
                        return false;
                    case HIDE_FOR_OTHER_TEAMS:
                        return var4 == null || var3.isSameTeam(var4);
                    case HIDE_FOR_OWN_TEAM:
                        return var4 == null || !var3.isSameTeam(var4);
                    default:
                        return true;
                }
            }
        }

        return Minecraft.isGuiEnabled()
            && par0 != this.renderManager.livingPlayer
            && (par0 instanceof EntityArmorStand || !par0.isInvisibleToPlayer(var2))
            && par0.riddenByEntity == null;
    }

    public void setRenderOutlines(boolean par0) {
        this.renderOutlines = par0;
    }

    public List<LayerRenderer<T>> getLayerRenderers() {
        return this.layerRenderers;
    }

    static {
        int[] var0 = textureBrightness.getTextureData();

        for (int var1 = 0; var1 < 256; var1++) {
            var0[var1] = -1;
        }

        textureBrightness.updateDynamicTexture();
    }
}
