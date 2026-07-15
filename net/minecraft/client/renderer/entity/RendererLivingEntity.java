package net.minecraft.client.renderer.entity;

import a.modules.impl.render.C0;
import a.core.event.C101;
import a.core.event.C162;
import a.modules.impl.render.C26;
import a.modules.impl.render.C359;
import a.modules.impl.render.C366;
import a.core.event.C374;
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
   private C26 esp2D;

   public RendererLivingEntity(RenderManager var1, ModelBase var2, float var3) {
      super(var1);
      this.mainModel = var2;
      this.shadowSize = var3;
      this.renderModelPushMatrix = this.mainModel instanceof ModelSpider;
   }

   public <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean addLayer(U var1) {
      return this.layerRenderers.add(var1);
   }

   protected <V extends EntityLivingBase, U extends LayerRenderer<V>> boolean removeLayer(U var1) {
      return this.layerRenderers.remove(var1);
   }

   public ModelBase getMainModel() {
      return this.mainModel;
   }

   protected float interpolateRotation(float var1, float var2, float var3) {
      float var4 = var2 - var1;

      while (var4 < -180.0F) {
         var4 += 360.0F;
      }

      while (var4 >= 180.0F) {
         var4 -= 360.0F;
      }

      return var1 + var3 * var4;
   }

   public void transformHeldFull3DItemLayer() {
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   public void doRender(T var1, double var2, double var4, double var6, float var8, float var9) {
      C374 var10 = new C374(var1, this, var9, var2, var4, var6);
      C359.INSTANCE.getEventProtocol().handleEvent(var10);
      if (!var10.isCancelled()) {
         if (animateModelLiving) {
            var1.limbSwingAmount = 1.0F;
         }

         GlStateManager.pushMatrix();
         GlStateManager.disableCull();
         this.mainModel.swingProgress = this.getSwingProgress((T)var1, var9);
         this.mainModel.isRiding = var1.isRiding();
         this.mainModel.isChild = var1.isChild();

         label136: {
            float var11;
            float var13;
            label137: {
               float var12;
               float var15;
               label127: {
                  try {
                     var11 = this.interpolateRotation(var1.prevRenderYawOffset, var1.renderYawOffset, var9);
                     var12 = this.interpolateRotation(var1.prevRotationYawHead, var1.rotationYawHead, var9);
                     var13 = var12 - var11;
                     if (!this.mainModel.isRiding || !(var1.ridingEntity instanceof EntityLivingBase)) {
                        break label137;
                     }

                     EntityLivingBase var14 = (EntityLivingBase)var1.ridingEntity;
                     var11 = this.interpolateRotation(var14.prevRenderYawOffset, var14.renderYawOffset, var9);
                     var13 = var12 - var11;
                     var15 = MathHelper.wrapAngleTo180_float(var13);
                     if (!(var15 < -85.0F)) {
                        break label127;
                     }
                  } catch (Exception var26) {
                     logger.error("Couldn't render entity", var26);
                     break label136;
                  }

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

            float var17;
            float var18;
            float var29;
            float var30;
            label116: {
               try {
                  var29 = var1 == this.renderManager.livingPlayer
                     ? var1.prevRotationPitchHead + (var1.rotationPitchHead - var1.prevRotationPitchHead) * var9
                     : var1.prevRotationPitch + (var1.rotationPitch - var1.prevRotationPitch) * var9;
                  this.renderLivingAt((T)var1, var2, var4, var6);
                  var30 = this.handleRotationFloat((T)var1, var9);
                  this.rotateCorpse((T)var1, var30, var11, var9);
                  GlStateManager.enableRescaleNormal();
                  GlStateManager.scale(-1.0F, -1.0F, 1.0F);
                  this.preRenderCallback((T)var1, var9);
                  GlStateManager.translate(0.0F, -1.5078125F, 0.0F);
                  var17 = var1.prevLimbSwingAmount + (var1.limbSwingAmount - var1.prevLimbSwingAmount) * var9;
                  var18 = var1.limbSwing - var1.limbSwingAmount * (1.0F - var9);
                  if (!var1.isChild()) {
                     break label116;
                  }
               } catch (Exception var25) {
                  logger.error("Couldn't render entity", var25);
                  break label136;
               }

               var18 *= 3.0F;
            }

            if (var17 > 1.0F) {
               var17 = 1.0F;
            }

            label139: {
               boolean var19;
               try {
                  GlStateManager.enableAlpha();
                  this.mainModel.setLivingAnimations(var1, var18, var17, var9);
                  this.mainModel.setRotationAngles(var18, var17, var30, var13, var29, 0.0625F, var1);
                  if (CustomEntityModels.isActive()) {
                     this.renderEntity = var1;
                     this.renderLimbSwing = var18;
                     this.renderLimbSwingAmount = var17;
                     this.renderAgeInTicks = var30;
                     this.renderHeadYaw = var13;
                     this.renderHeadPitch = var29;
                     this.renderScaleFactor = 0.0625F;
                     this.renderPartialTicks = var9;
                  }

                  if (this.renderOutlines) {
                     var19 = this.setScoreTeamColor((T)var1);
                     this.renderModel((T)var1, var18, var17, var30, var13, var29, 0.0625F, var9);
                     if (var19) {
                        this.unsetScoreTeamColor();
                     }
                     break label139;
                  }

                  var19 = this.setDoRenderBrightness((T)var1, var9);
                  if (EmissiveTextures.isActive()) {
                     EmissiveTextures.beginRender();
                  }

                  if (this.renderModelPushMatrix) {
                     GlStateManager.pushMatrix();
                  }

                  this.renderModel((T)var1, var18, var17, var30, var13, var29, 0.0625F, var9);
                  if (this.renderModelPushMatrix) {
                     GlStateManager.popMatrix();
                  }

                  if (EmissiveTextures.isActive()) {
                     if (EmissiveTextures.hasEmissive()) {
                        this.renderModelPushMatrix = true;
                        EmissiveTextures.beginRenderEmissive();
                        GlStateManager.pushMatrix();
                        this.renderModel((T)var1, var18, var17, var30, var13, var29, 0.0625F, var9);
                        GlStateManager.popMatrix();
                        EmissiveTextures.endRenderEmissive();
                     }

                     EmissiveTextures.endRender();
                  }
               } catch (Exception var24) {
                  logger.error("Couldn't render entity", var24);
                  break label136;
               }

               if (var19) {
                  try {
                     this.unsetBrightness();
                  } catch (Exception var22) {
                     logger.error("Couldn't render entity", var22);
                     break label136;
                  }
               }

               try {
                  GlStateManager.depthMask(true);
                  if (var1 instanceof EntityPlayer && ((EntityPlayer)var1).isSpectator()) {
                     break label139;
                  }
               } catch (Exception var23) {
                  logger.error("Couldn't render entity", var23);
                  break label136;
               }

               if (C0.renderLayers) {
                  try {
                     this.renderLayers((T)var1, var18, var17, var9, var30, var13, var29, 0.0625F);
                  } catch (Exception var21) {
                     logger.error("Couldn't render entity", var21);
                     break label136;
                  }
               }
            }

            try {
               if (CustomEntityModels.isActive()) {
                  this.renderEntity = null;
               }

               GlStateManager.disableRescaleNormal();
            } catch (Exception var20) {
               logger.error("Couldn't render entity", var20);
            }
         }

         GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
         GlStateManager.enableTexture2D();
         GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
         GlStateManager.enableCull();
         GlStateManager.popMatrix();
         if (!this.renderOutlines) {
            super.doRender((T)var1, var2, var4, var6, var8, var9);
         }

         var10.setPost();
         C359.INSTANCE.getEventProtocol().handleEvent(var10);
      }
   }

   protected boolean setScoreTeamColor(T var1) {
      int var2 = 16777215;
      if (var1 instanceof EntityPlayer) {
         ScorePlayerTeam var3 = (ScorePlayerTeam)var1.getTeam();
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

   protected void renderModel(T var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      boolean var9 = !var1.isInvisible();
      boolean var10 = !var9 && !var1.isInvisibleToPlayer(Minecraft.getMinecraft().thePlayer);
      if (var9 || var10) {
         if (var10) {
            GlStateManager.pushMatrix();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 0.15F);
            GlStateManager.depthMask(false);
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 771);
            GlStateManager.alphaFunc(516, 0.003921569F);
         }

         if (!this.bindEntityTexture((T)var1)) {
            return;
         }

         GL11.glDisable(3008);
         C162 var11 = new C162(
            var1,
            () -> this.mainModel.render(var1, var2, var3, var4, var5, var6, var7),
            () -> this.renderLayers((T)var1, var2, var3, var8, var4, var5, var6, var7)
         );
         C359.INSTANCE.getEventProtocol().handleEvent(var11);
         GL11.glEnable(3008);
         var11.drawModel();
         var11.setPost();
         C359.INSTANCE.getEventProtocol().handleEvent(var11);
         if (var10) {
            GlStateManager.disableBlend();
            GlStateManager.alphaFunc(516, 0.1F);
            GlStateManager.popMatrix();
            GlStateManager.depthMask(true);
         }
      }
   }

   protected boolean setDoRenderBrightness(T var1, float var2) {
      return this.setBrightness((T)var1, var2, true);
   }

   protected boolean setBrightness(T var1, float var2, boolean var3) {
      float var4 = var1.getBrightness(var2);
      int var5 = this.getColorMultiplier((T)var1, var4, var2);
      boolean var6 = (var5 >> 24 & 0xFF) > 0;
      boolean var7 = var1.hurtTime > 0 || var1.deathTime > 0;
      if (!var6 && !var7) {
         return false;
      } else if (!var6 && !var3) {
         return false;
      } else {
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

   protected void renderLivingAt(T var1, double var2, double var4, double var6) {
      GlStateManager.translate((float)var2, (float)var4, (float)var6);
   }

   protected void rotateCorpse(T var1, float var2, float var3, float var4) {
      GlStateManager.rotate(180.0F - var3, 0.0F, 1.0F, 0.0F);
      if (var1.deathTime > 0) {
         float var5 = (var1.deathTime + var4 - 1.0F) / 20.0F * 1.6F;
         var5 = MathHelper.sqrt_float(var5);
         if (var5 > 1.0F) {
            var5 = 1.0F;
         }

         GlStateManager.rotate(var5 * this.getDeathMaxRotation((T)var1), 0.0F, 0.0F, 1.0F);
      } else {
         String var7 = EnumChatFormatting.getTextWithoutFormattingCodes(var1.getName());
         if (var7 != null
            && (var7.equals("Dinnerbone") || var7.equals("Grumm"))
            && (!(var1 instanceof EntityPlayer) || ((EntityPlayer)var1).isWearing(EnumPlayerModelParts.CAPE))) {
            GlStateManager.translate(0.0F, var1.height + 0.1F, 0.0F);
            GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
         }
      }
   }

   protected float getSwingProgress(T var1, float var2) {
      return var1.getSwingProgress(var2);
   }

   protected float handleRotationFloat(T var1, float var2) {
      return var1.ticksExisted + var2;
   }

   protected void renderLayers(T var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      for (LayerRenderer var10 : this.layerRenderers) {
         if (!(var1 instanceof EntityPlayer) || !C366.enabled || var10 instanceof LayerHeldItem) {
            boolean var11 = this.setBrightness((T)var1, var4, var10.shouldCombineTextures());
            if (EmissiveTextures.isActive()) {
               EmissiveTextures.beginRender();
            }

            if (this.renderLayersPushMatrix) {
               GlStateManager.pushMatrix();
            }

            var10.doRenderLayer(var1, var2, var3, var4, var5, var6, var7, var8);
            if (this.renderLayersPushMatrix) {
               GlStateManager.popMatrix();
            }

            if (EmissiveTextures.isActive()) {
               if (EmissiveTextures.hasEmissive()) {
                  this.renderLayersPushMatrix = true;
                  EmissiveTextures.beginRenderEmissive();
                  GlStateManager.pushMatrix();
                  var10.doRenderLayer(var1, var2, var3, var4, var5, var6, var7, var8);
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

   protected float getDeathMaxRotation(T var1) {
      return 90.0F;
   }

   protected int getColorMultiplier(T var1, float var2, float var3) {
      return 0;
   }

   protected void preRenderCallback(T var1, float var2) {
   }

   public void renderName(T var1, double var2, double var4, double var6) {
      if (var1 instanceof EntityPlayer) {
         C101 var8 = new C101();
         C359.INSTANCE.getEventProtocol().handleEvent(var8);
         if (var8.isCancelled()) {
            return;
         }
      }

      if (this.esp2D == null) {
         this.esp2D = C359.INSTANCE.getModuleCollection().getModule(C26.class);
      }

      if (this.canRenderName((T)var1)) {
         double var17 = var1.getDistanceSqToEntity(this.renderManager.livingPlayer);
         float var10 = var1.isSneaking() ? 32.0F : 64.0F;
         if (var17 < var10 * var10) {
            String var11 = var1.getDisplayName().getFormattedText();
            GlStateManager.alphaFunc(516, 0.1F);
            if (var1.isSneaking()) {
               IFontRenderer var13 = this.getFontRendererFromRenderManager();
               GlStateManager.pushMatrix();
               GlStateManager.translate((float)var2, (float)var4 + var1.height + 0.5F - (var1.isChild() ? var1.height / 2.0F : 0.0F), (float)var6);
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
                  (T)var1, var2, var4 - ((var1.isChild() ? var1.height / 2.0F : 0.0) - (var18 ? 0.25F : 0.0F)), var6, var11, 0.02666667F, var17
               );
            }
         }
      }
   }

   protected boolean canRenderName(T var1) {
      EntityPlayerSP var2 = Minecraft.getMinecraft().thePlayer;
      if (var1 instanceof EntityPlayer && var1 != var2) {
         Team var3 = var1.getTeam();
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
         && var1 != this.renderManager.livingPlayer
         && (var1 instanceof EntityArmorStand || !var1.isInvisibleToPlayer(var2))
         && var1.riddenByEntity == null;
   }

   public void setRenderOutlines(boolean var1) {
      this.renderOutlines = var1;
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
