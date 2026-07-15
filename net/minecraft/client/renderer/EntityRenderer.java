package net.minecraft.client.renderer;

import a.modules.impl.render.C10;
import a.core.util.C216;
import a.modules.impl.render.C217;
import a.modules.impl.render.C223;
import a.modules.impl.render.C225;
import a.modules.impl.render.C359;
import a.core.event.C363;
import a.core.event.C372;
import a.core.util.C428;
import a.modules.impl.movement.C5;
import com.google.common.base.Predicates;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.MapItemRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.client.renderer.culling.ClippingHelperImpl;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderLinkHelper;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.ClickEvent;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.src.Config;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MouseFilter;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.CustomColors;
import net.optifine.GlErrors;
import net.optifine.Lagometer;
import net.optifine.RandomEntities;
import net.optifine.gui.GuiChatOF;
import net.optifine.reflect.Reflector;
import net.optifine.reflect.ReflectorForge;
import net.optifine.reflect.ReflectorResolver;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersRender;
import net.optifine.util.MemoryMonitor;
import net.optifine.util.TextureUtils;
import net.optifine.util.TimedEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.Project;

public class EntityRenderer implements IResourceManagerReloadListener {
   private static final Logger logger = LogManager.getLogger();
   private static final ResourceLocation locationRainPng = new ResourceLocation("textures/environment/rain.png");
   private static final ResourceLocation locationSnowPng = new ResourceLocation("textures/environment/snow.png");
   public static boolean anaglyphEnable;
   public static int anaglyphField;
   private final Minecraft mc;
   private final IResourceManager resourceManager;
   private final Random random = new Random();
   private float farPlaneDistance;
   public ItemRenderer itemRenderer;
   private final MapItemRenderer theMapItemRenderer;
   private int rendererUpdateCount;
   private Entity pointedEntity;
   private MouseFilter mouseFilterXAxis = new MouseFilter();
   private MouseFilter mouseFilterYAxis = new MouseFilter();
   private final float thirdPersonDistance = 4.0F;
   private float thirdPersonDistanceTemp = 4.0F;
   private float smoothCamYaw;
   private float smoothCamPitch;
   private float smoothCamFilterX;
   private float smoothCamFilterY;
   private float smoothCamPartialTicks;
   private float fovModifierHand;
   private float fovModifierHandPrev;
   private float bossColorModifier;
   private float bossColorModifierPrev;
   private boolean cloudFog;
   private final boolean renderHand = true;
   private final boolean drawBlockOutline = true;
   private long prevFrameTime = Minecraft.getSystemTime();
   private final DynamicTexture lightmapTexture;
   private final int[] lightmapColors;
   private final ResourceLocation locationLightMap;
   private boolean lightmapUpdateNeeded;
   private float torchFlickerX;
   private float torchFlickerDX;
   private int rainSoundCounter;
   private final float[] rainXCoords = new float[1024];
   private final float[] rainYCoords = new float[1024];
   private final FloatBuffer fogColorBuffer = GLAllocation.createDirectFloatBuffer(16);
   public float fogColorRed;
   public float fogColorGreen;
   public float fogColorBlue;
   private float fogColor2;
   private float fogColor1;
   private final boolean debugView = false;
   private ShaderGroup theShaderGroup;
   private static final ResourceLocation[] shaderResourceLocations = new ResourceLocation[]{
      new ResourceLocation("shaders/post/notch.json"),
      new ResourceLocation("shaders/post/fxaa.json"),
      new ResourceLocation("shaders/post/art.json"),
      new ResourceLocation("shaders/post/bumpy.json"),
      new ResourceLocation("shaders/post/blobs2.json"),
      new ResourceLocation("shaders/post/pencil.json"),
      new ResourceLocation("shaders/post/color_convolve.json"),
      new ResourceLocation("shaders/post/deconverge.json"),
      new ResourceLocation("shaders/post/flip.json"),
      new ResourceLocation("shaders/post/invert.json"),
      new ResourceLocation("shaders/post/ntsc.json"),
      new ResourceLocation("shaders/post/outline.json"),
      new ResourceLocation("shaders/post/phosphor.json"),
      new ResourceLocation("shaders/post/scan_pincushion.json"),
      new ResourceLocation("shaders/post/sobel.json"),
      new ResourceLocation("shaders/post/bits.json"),
      new ResourceLocation("shaders/post/desaturate.json"),
      new ResourceLocation("shaders/post/green.json"),
      new ResourceLocation("shaders/post/blur.json"),
      new ResourceLocation("shaders/post/wobble.json"),
      new ResourceLocation("shaders/post/blobs.json"),
      new ResourceLocation("shaders/post/antialias.json"),
      new ResourceLocation("shaders/post/creeper.json"),
      new ResourceLocation("shaders/post/spider.json")
   };
   public static final int shaderCount = shaderResourceLocations.length;
   private int shaderIndex;
   private boolean useShader;
   public int frameCount;
   private boolean initialized = false;
   private World updatedWorld = null;
   public boolean fogStandard = false;
   private float clipDistance = 128.0F;
   private long lastServerTime = 0L;
   private int lastServerTicks = 0;
   private int serverWaitTime = 0;
   private final ShaderGroup[] fxaaShaders = new ShaderGroup[10];
   private boolean loadVisibleChunks = false;

   public EntityRenderer(Minecraft var1, IResourceManager var2) {
      this.shaderIndex = shaderCount;
      this.useShader = false;
      this.frameCount = 0;
      this.mc = var1;
      this.resourceManager = var2;
      this.itemRenderer = var1.getItemRenderer();
      this.theMapItemRenderer = new MapItemRenderer(var1.getTextureManager());
      this.lightmapTexture = new DynamicTexture(16, 16);
      this.locationLightMap = var1.getTextureManager().getDynamicTextureLocation("lightMap", this.lightmapTexture);
      this.lightmapColors = this.lightmapTexture.getTextureData();
      this.theShaderGroup = null;

      for (int var3 = 0; var3 < 32; var3++) {
         for (int var4 = 0; var4 < 32; var4++) {
            float var5 = var4 - 16;
            float var6 = var3 - 16;
            float var7 = MathHelper.sqrt_float(var5 * var5 + var6 * var6);
            this.rainXCoords[var3 << 5 | var4] = -var6 / var7;
            this.rainYCoords[var3 << 5 | var4] = var5 / var7;
         }
      }
   }

   public boolean isShaderActive() {
      return OpenGlHelper.shadersSupported && (this.theShaderGroup != null || C225.isShaderActive() || C217.isPhosphorActive());
   }

   public void stopUseShader() {
      if (this.theShaderGroup != null) {
         this.theShaderGroup.deleteShaderGroup();
      }

      this.theShaderGroup = null;
      this.shaderIndex = shaderCount;
   }

   public void switchUseShader() {
      this.useShader = !this.useShader;
   }

   public void loadEntityShader(Entity var1) {
      if (OpenGlHelper.shadersSupported) {
         if (C428.keepShadersOnPerspectiveChange && this.theShaderGroup != null) {
            return;
         }

         if (this.theShaderGroup != null) {
            this.theShaderGroup.deleteShaderGroup();
         }

         this.theShaderGroup = null;
         if (var1 instanceof EntityCreeper) {
            this.loadShader(new ResourceLocation("shaders/post/creeper.json"));
         } else if (var1 instanceof EntitySpider) {
            this.loadShader(new ResourceLocation("shaders/post/spider.json"));
         } else if (var1 instanceof EntityEnderman) {
            this.loadShader(new ResourceLocation("shaders/post/invert.json"));
         }
      }
   }

   public void activateNextShader() {
      if (OpenGlHelper.shadersSupported && this.mc.getRenderViewEntity() instanceof EntityPlayer) {
         if (this.theShaderGroup != null) {
            this.theShaderGroup.deleteShaderGroup();
         }

         this.shaderIndex = (this.shaderIndex + 1) % (shaderResourceLocations.length + 1);
         if (this.shaderIndex != shaderCount) {
            this.loadShader(shaderResourceLocations[this.shaderIndex]);
         } else {
            this.theShaderGroup = null;
         }
      }
   }

   public void loadShader(ResourceLocation var1) {
      if (OpenGlHelper.isFramebufferEnabled()) {
         try {
            this.theShaderGroup = new ShaderGroup(this.mc.getTextureManager(), this.resourceManager, this.mc.getFramebuffer(), var1);
            this.theShaderGroup.createBindFramebuffers(this.mc.displayWidth, this.mc.displayHeight);
            this.useShader = true;
         } catch (JsonSyntaxException | IOException var3) {
            logger.warn("Failed to load shader: " + var1, var3);
            this.shaderIndex = shaderCount;
            this.useShader = false;
         }
      }
   }

   @Override
   public void onResourceManagerReload(IResourceManager var1) {
      C225.reloadShader();
      C217.reloadShader();
      if (this.theShaderGroup != null) {
         this.theShaderGroup.deleteShaderGroup();
      }

      this.theShaderGroup = null;
      if (this.shaderIndex != shaderCount) {
         this.loadShader(shaderResourceLocations[this.shaderIndex]);
      } else {
         this.loadEntityShader(this.mc.getRenderViewEntity());
      }
   }

   public void updateRenderer() {
      if (OpenGlHelper.shadersSupported && ShaderLinkHelper.getStaticShaderLinkHelper() == null) {
         ShaderLinkHelper.setNewStaticShaderLinkHelper();
      }

      int var1 = -1;
      if (this.mc.thePlayer != null) {
         C5 var2 = C359.INSTANCE.getModuleCollection().getModule(C5.class);
         if (var2 != null && var2.isEnabled() && var2.itemSpoof.isEnabled()) {
            int var3 = var2.getSlot();
            if (var3 >= 0 && var3 != this.mc.thePlayer.inventory.currentItem) {
               var1 = this.mc.thePlayer.inventory.currentItem;
               this.mc.thePlayer.inventory.currentItem = var3;
            }
         }
      }

      this.updateFovModifierHand();
      this.updateTorchFlicker();
      this.fogColor2 = this.fogColor1;
      this.thirdPersonDistanceTemp = 4.0F;
      if (this.mc.gameSettings.smoothCamera) {
         float var12 = this.mc.gameSettings.mouseSensitivity * 0.6F + 0.2F;
         float var14 = var12 * var12 * var12 * 8.0F;
         this.smoothCamFilterX = this.mouseFilterXAxis.smooth(this.smoothCamYaw, 0.05F * var14);
         this.smoothCamFilterY = this.mouseFilterYAxis.smooth(this.smoothCamPitch, 0.05F * var14);
         this.smoothCamPartialTicks = 0.0F;
         this.smoothCamYaw = 0.0F;
         this.smoothCamPitch = 0.0F;
      } else {
         this.smoothCamFilterX = 0.0F;
         this.smoothCamFilterY = 0.0F;
         this.mouseFilterXAxis.reset();
         this.mouseFilterYAxis.reset();
      }

      if (this.mc.getRenderViewEntity() == null) {
         this.mc.setRenderViewEntity(this.mc.thePlayer);
      }

      Entity var13 = this.mc.getRenderViewEntity();
      double var15 = var13.posX;
      double var5 = var13.posY + var13.getEyeHeight();
      double var7 = var13.posZ;
      float var9 = this.mc.theWorld.getLightBrightness(new BlockPos(var15, var5, var7));
      float var10 = this.mc.gameSettings.renderDistanceChunks / 16.0F;
      var10 = MathHelper.clamp_float(var10, 0.0F, 1.0F);
      float var11 = var9 * (1.0F - var10) + var10;
      this.fogColor1 = this.fogColor1 + (var11 - this.fogColor1) * 0.1F;
      this.rendererUpdateCount++;
      this.itemRenderer.updateEquippedItem();
      this.addRainParticles();
      this.bossColorModifierPrev = this.bossColorModifier;
      if (BossStatus.hasColorModifier) {
         this.bossColorModifier += 0.05F;
         if (this.bossColorModifier > 1.0F) {
            this.bossColorModifier = 1.0F;
         }

         BossStatus.hasColorModifier = false;
      } else if (this.bossColorModifier > 0.0F) {
         this.bossColorModifier -= 0.0125F;
      }

      if (var1 != -1) {
         this.mc.thePlayer.inventory.currentItem = var1;
      }
   }

   public ShaderGroup getShaderGroup() {
      if (this.theShaderGroup != null) {
         return this.theShaderGroup;
      } else {
         ShaderGroup var1 = C225.getShaderGroup();
         return var1 != null ? var1 : C217.getPhosphorShader();
      }
   }

   public void updateShaderGroupSize(int var1, int var2) {
      if (OpenGlHelper.shadersSupported) {
         if (this.theShaderGroup != null) {
            this.theShaderGroup.createBindFramebuffers(var1, var2);
         }

         C225.resize(var1, var2);
         C217.onResize(var1, var2);
         this.mc.renderGlobal.createBindEntityOutlineFbs(var1, var2);
      }
   }

   public void getMouseOver(float var1) {
      Entity var2 = this.mc.getRenderViewEntity();
      if (var2 != null && this.mc.theWorld != null) {
         this.mc.mcProfiler.startSection("pick");
         this.mc.pointedEntity = null;
         double var3 = this.mc.playerController.getBlockReachDistance();
         this.mc.objectMouseOver = var2.rayTrace(var3, var1);
         double var7 = var3;
         Vec3 var9 = var2.getPositionEyes(var1);
         boolean var10 = false;
         if (this.mc.playerController.extendedReach()) {
            var7 = 6.0;
         } else if (var3 > 3.0) {
            var10 = true;
         }

         if (this.mc.objectMouseOver != null) {
            var7 = this.mc.objectMouseOver.hitVec.distanceTo(var9);
         }

         Vec3 var11 = var2.getLook(var1);
         Vec3 var12 = var9.addVector(var11.xCoord * var3, var11.yCoord * var3, var11.zCoord * var3);
         this.pointedEntity = null;
         Vec3 var13 = null;
         List var15 = this.mc
            .theWorld
            .getEntitiesInAABBexcluding(
               var2,
               var2.getEntityBoundingBox().addCoord(var11.xCoord * var3, var11.yCoord * var3, var11.zCoord * var3).expand(1.0, 1.0, 1.0),
               Predicates.and(EntitySelectors.NOT_SPECTATING, Entity::canBeCollidedWith)
            );
         double var16 = var7;

         for (Entity var19 : var15) {
            float var20 = var19.getCollisionBorderSize();
            AxisAlignedBB var21 = var19.getEntityBoundingBox().expand(var20, var20, var20);
            MovingObjectPosition var22 = var21.calculateIntercept(var9, var12);
            if (var21.isVecInside(var9)) {
               if (var16 >= 0.0) {
                  this.pointedEntity = var19;
                  var13 = var22 == null ? var9 : var22.hitVec;
                  var16 = 0.0;
               }
            } else if (var22 != null) {
               double var23 = var9.distanceTo(var22.hitVec);
               if (var23 < var16 || var16 == 0.0) {
                  if (var19 == var2.ridingEntity) {
                     if (var16 == 0.0) {
                        this.pointedEntity = var19;
                        var13 = var22.hitVec;
                     }
                  } else {
                     this.pointedEntity = var19;
                     var13 = var22.hitVec;
                     var16 = var23;
                  }
               }
            }
         }

         if (this.pointedEntity != null && var10 && var9.distanceTo(var13) > 3.0) {
            this.pointedEntity = null;
            this.mc.objectMouseOver = new MovingObjectPosition(MovingObjectPosition.MovingObjectType.MISS, var13, null, new BlockPos(var13));
         }

         if (this.pointedEntity != null && (var16 < var7 || this.mc.objectMouseOver == null)) {
            this.mc.objectMouseOver = new MovingObjectPosition(this.pointedEntity, var13);
            if (this.pointedEntity instanceof EntityLivingBase || this.pointedEntity instanceof EntityItemFrame) {
               this.mc.pointedEntity = this.pointedEntity;
            }
         }

         this.mc.mcProfiler.endSection();
      }
   }

   private void updateFovModifierHand() {
      float var1 = 1.0F;
      if (this.mc.getRenderViewEntity() instanceof AbstractClientPlayer) {
         AbstractClientPlayer var2 = (AbstractClientPlayer)this.mc.getRenderViewEntity();
         var1 = var2.getFovModifier();
      }

      this.fovModifierHandPrev = this.fovModifierHand;
      this.fovModifierHand = this.fovModifierHand + (var1 - this.fovModifierHand) * 0.5F;
      if (this.fovModifierHand > 1.5F) {
         this.fovModifierHand = 1.5F;
      }

      if (this.fovModifierHand < 0.1F) {
         this.fovModifierHand = 0.1F;
      }
   }

   private float getFOVModifier(float var1, boolean var2) {
      this.getClass();
      Entity var3 = this.mc.getRenderViewEntity();
      float var4 = 70.0F;
      if (var2) {
         var4 = this.mc.gameSettings.fovSetting;
         if (Config.isDynamicFov()) {
            var4 *= this.fovModifierHandPrev + (this.fovModifierHand - this.fovModifierHandPrev) * var1;
         }
      }

      boolean var5 = false;
      if (this.mc.currentScreen == null) {
         var5 = GameSettings.isKeyDown(this.mc.gameSettings.ofKeyBindZoom);
      }

      if (var5) {
         if (!Config.zoomMode) {
            Config.zoomMode = true;
            Config.zoomSmoothCamera = this.mc.gameSettings.smoothCamera;
            this.mc.gameSettings.smoothCamera = true;
            this.mc.renderGlobal.displayListEntitiesDirty = true;
         }

         var4 /= 4.0F;
      } else if (Config.zoomMode) {
         Config.zoomMode = false;
         this.mc.gameSettings.smoothCamera = Config.zoomSmoothCamera;
         this.mouseFilterXAxis = new MouseFilter();
         this.mouseFilterYAxis = new MouseFilter();
         this.mc.renderGlobal.displayListEntitiesDirty = true;
      }

      if (var3 instanceof EntityLivingBase && ((EntityLivingBase)var3).getHealth() <= 0.0F) {
         float var6 = ((EntityLivingBase)var3).deathTime + var1;
         var4 /= (1.0F - 500.0F / (var6 + 500.0F)) * 2.0F + 1.0F;
      }

      Block var7 = ActiveRenderInfo.getBlockAtEntityViewpoint(this.mc.theWorld, var3, var1);
      if (var7.getMaterial() == Material.water) {
         var4 = var4 * 60.0F / 70.0F;
      }

      return var4;
   }

   private void hurtCameraEffect(float var1) {
      if (this.mc.getRenderViewEntity() instanceof EntityLivingBase) {
         C372 var2 = new C372();
         C359.INSTANCE.getEventProtocol().handleEvent(var2);
         if (!var2.isCancelled()) {
            EntityLivingBase var3 = (EntityLivingBase)this.mc.getRenderViewEntity();
            float var4 = var3.hurtTime - var1;
            if (var3.getHealth() <= 0.0F) {
               float var5 = var3.deathTime + var1;
               GlStateManager.rotate(40.0F - 8000.0F / (var5 + 200.0F), 0.0F, 0.0F, 1.0F);
            }

            if (var4 < 0.0F) {
               return;
            }

            var4 /= var3.maxHurtTime;
            var4 = MathHelper.sin(var4 * var4 * var4 * var4 * (float) Math.PI);
            float var8 = var3.attackedAtYaw;
            GlStateManager.rotate(-var8, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(-var4 * 14.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.rotate(var8, 0.0F, 1.0F, 0.0F);
         }
      }
   }

   private void setupViewBobbing(float var1) {
      if (this.mc.getRenderViewEntity() instanceof EntityPlayer) {
         EntityPlayer var2 = (EntityPlayer)this.mc.getRenderViewEntity();
         float var3 = var2.distanceWalkedModified - var2.prevDistanceWalkedModified;
         float var4 = -(var2.distanceWalkedModified + var3 * var1);
         float var5 = var2.prevCameraYaw + (var2.cameraYaw - var2.prevCameraYaw) * var1;
         float var6 = var2.prevCameraPitch + (var2.cameraPitch - var2.prevCameraPitch) * var1;
         GlStateManager.translate(MathHelper.sin(var4 * (float) Math.PI) * var5 * 0.5F, -Math.abs(MathHelper.cos(var4 * (float) Math.PI) * var5), 0.0F);
         GlStateManager.rotate(MathHelper.sin(var4 * (float) Math.PI) * var5 * 3.0F, 0.0F, 0.0F, 1.0F);
         GlStateManager.rotate(Math.abs(MathHelper.cos(var4 * (float) Math.PI - 0.2F) * var5) * 5.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.rotate(var6, 1.0F, 0.0F, 0.0F);
      }
   }

   public void orientCamera(float var1) {
      Entity var2 = this.mc.getRenderViewEntity();
      float var3 = var2.getEyeHeight();
      double var4 = var2.prevPosX + (var2.posX - var2.prevPosX) * var1;
      double var6 = var2.prevPosY + (var2.posY - var2.prevPosY) * var1 + var3;
      double var8 = var2.prevPosZ + (var2.posZ - var2.prevPosZ) * var1;
      if (var2 instanceof EntityLivingBase && ((EntityLivingBase)var2).isPlayerSleeping()) {
         var3 = (float)(var3 + 1.0);
         GlStateManager.translate(0.0F, 0.3F, 0.0F);
         if (!this.mc.gameSettings.debugCamEnable) {
            BlockPos var30 = new BlockPos(var2);
            IBlockState var11 = this.mc.theWorld.getBlockState(var30);
            int var32 = var11.getValue(BlockBed.FACING).getHorizontalIndex();
            GlStateManager.rotate(var32 * 90, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(var2.prevRotationYaw + (var2.rotationYaw - var2.prevRotationYaw) * var1 + 180.0F, 0.0F, -1.0F, 0.0F);
            GlStateManager.rotate(var2.prevRotationPitch + (var2.rotationPitch - var2.prevRotationPitch) * var1, -1.0F, 0.0F, 0.0F);
         }
      } else if (this.mc.gameSettings.thirdPersonView > 0) {
         double var10 = this.thirdPersonDistanceTemp + (4.0F - this.thirdPersonDistanceTemp) * var1;
         if (this.mc.gameSettings.debugCamEnable) {
            GlStateManager.translate(0.0F, 0.0F, (float)(-var10));
         } else {
            float var12 = var2.rotationYaw;
            float var13 = var2.rotationPitch;
            if (this.mc.gameSettings.thirdPersonView == 2) {
               var13 += 180.0F;
            }

            double var14 = -MathHelper.sin(var12 / 180.0F * (float) Math.PI) * MathHelper.cos(var13 / 180.0F * (float) Math.PI) * var10;
            double var16 = MathHelper.cos(var12 / 180.0F * (float) Math.PI) * MathHelper.cos(var13 / 180.0F * (float) Math.PI) * var10;
            double var18 = -MathHelper.sin(var13 / 180.0F * (float) Math.PI) * var10;

            for (int var20 = 0; var20 < 8; var20++) {
               float var21 = (var20 & 1) * 2 - 1;
               float var22 = (var20 >> 1 & 1) * 2 - 1;
               float var23 = (var20 >> 2 & 1) * 2 - 1;
               var21 *= 0.1F;
               var22 *= 0.1F;
               var23 *= 0.1F;
               MovingObjectPosition var24 = this.mc
                  .theWorld
                  .rayTraceBlocks(
                     new Vec3(var4 + var21, var6 + var22, var8 + var23), new Vec3(var4 - var14 + var21 + var23, var6 - var18 + var22, var8 - var16 + var23)
                  );
               if (var24 != null) {
                  double var25 = var24.hitVec.distanceTo(new Vec3(var4, var6, var8));
                  if (var25 < var10) {
                     var10 = var25;
                  }
               }
            }

            if (this.mc.gameSettings.thirdPersonView == 2) {
               GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
            }

            GlStateManager.rotate(var2.rotationPitch - var13, 1.0F, 0.0F, 0.0F);
            GlStateManager.rotate(var2.rotationYaw - var12, 0.0F, 1.0F, 0.0F);
            GlStateManager.translate(0.0F, 0.0F, (float)(-var10));
            GlStateManager.rotate(var12 - var2.rotationYaw, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(var13 - var2.rotationPitch, 1.0F, 0.0F, 0.0F);
         }
      } else if (!C428.parallaxFix) {
         GlStateManager.translate(0.0F, 0.0F, -0.1F);
      }

      GlStateManager.rotate(var2.prevRotationPitch + (var2.rotationPitch - var2.prevRotationPitch) * var1, 1.0F, 0.0F, 0.0F);
      if (var2 instanceof EntityAnimal) {
         EntityAnimal var31 = (EntityAnimal)var2;
         GlStateManager.rotate(var31.prevRotationYawHead + (var31.rotationYawHead - var31.prevRotationYawHead) * var1 + 180.0F, 0.0F, 1.0F, 0.0F);
      } else {
         GlStateManager.rotate(var2.prevRotationYaw + (var2.rotationYaw - var2.prevRotationYaw) * var1 + 180.0F, 0.0F, 1.0F, 0.0F);
      }

      GlStateManager.translate(0.0F, -var3, 0.0F);
      var4 = var2.prevPosX + (var2.posX - var2.prevPosX) * var1;
      var6 = var2.prevPosY + (var2.posY - var2.prevPosY) * var1 + var3;
      var8 = var2.prevPosZ + (var2.posZ - var2.prevPosZ) * var1;
      this.cloudFog = this.mc.renderGlobal.hasCloudFog(var4, var6, var8, var1);
   }

   public void setupCameraTransform(float var1, int var2) {
      this.farPlaneDistance = this.mc.gameSettings.renderDistanceChunks * 16;
      if (Config.isFogFancy()) {
         this.farPlaneDistance *= 0.95F;
      }

      if (Config.isFogFast()) {
         this.farPlaneDistance *= 0.83F;
      }

      GlStateManager.matrixMode(5889);
      GlStateManager.loadIdentity();
      if (this.mc.gameSettings.anaglyph) {
         GlStateManager.translate(-(var2 * 2 - 1) * 0.07F, 0.0F, 0.0F);
      }

      this.clipDistance = this.farPlaneDistance * 2.0F;
      if (this.clipDistance < 173.0F) {
         this.clipDistance = 173.0F;
      }

      Project.gluPerspective(this.getFOVModifier(var1, true), (float)this.mc.displayWidth / this.mc.displayHeight, 0.05F, this.clipDistance);
      GlStateManager.matrixMode(5888);
      GlStateManager.loadIdentity();
      if (this.mc.gameSettings.anaglyph) {
         GlStateManager.translate((var2 * 2 - 1) * 0.1F, 0.0F, 0.0F);
      }

      this.hurtCameraEffect(var1);
      if (this.mc.gameSettings.viewBobbing) {
         this.setupViewBobbing(var1);
      }

      float var4 = this.mc.thePlayer.prevTimeInPortal + (this.mc.thePlayer.timeInPortal - this.mc.thePlayer.prevTimeInPortal) * var1;
      if (var4 > 0.0F) {
         byte var5 = 20;
         if (this.mc.thePlayer.isPotionActive(Potion.confusion)) {
            var5 = 7;
         }

         float var6 = 5.0F / (var4 * var4 + 5.0F) - var4 * 0.04F;
         var6 *= var6;
         GlStateManager.rotate((this.rendererUpdateCount + var1) * var5, 0.0F, 1.0F, 1.0F);
         GlStateManager.scale(1.0F / var6, 1.0F, 1.0F);
         GlStateManager.rotate(-(this.rendererUpdateCount + var1) * var5, 0.0F, 1.0F, 1.0F);
      }

      this.orientCamera(var1);
      this.getClass();
   }

   private void renderHand(float var1, int var2) {
      this.renderHand(var1, var2, true, true, false);
   }

   public void renderHand(float var1, int var2, boolean var3, boolean var4, boolean var5) {
      GlStateManager.matrixMode(5889);
      GlStateManager.loadIdentity();
      if (this.mc.gameSettings.anaglyph) {
         GlStateManager.translate(-(var2 * 2 - 1) * 0.07F, 0.0F, 0.0F);
      }

      if (Config.isShaders()) {
         Shaders.applyHandDepth();
      }

      Project.gluPerspective(this.getFOVModifier(var1, false), (float)this.mc.displayWidth / this.mc.displayHeight, 0.05F, this.farPlaneDistance * 2.0F);
      GlStateManager.matrixMode(5888);
      GlStateManager.loadIdentity();
      if (this.mc.gameSettings.anaglyph) {
         GlStateManager.translate((var2 * 2 - 1) * 0.1F, 0.0F, 0.0F);
      }

      boolean var7 = false;
      if (var3) {
         GlStateManager.pushMatrix();
         this.hurtCameraEffect(var1);
         if (this.mc.gameSettings.viewBobbing) {
            this.setupViewBobbing(var1);
         }

         var7 = this.mc.getRenderViewEntity() instanceof EntityLivingBase && ((EntityLivingBase)this.mc.getRenderViewEntity()).isPlayerSleeping();
         boolean var8 = !ReflectorForge.renderFirstPersonHand(this.mc.renderGlobal, var1, var2);
         if (var8 && this.mc.gameSettings.thirdPersonView == 0 && !var7 && !this.mc.gameSettings.hideGUI && !this.mc.playerController.isSpectator()) {
            this.enableLightmap();
            if (Config.isShaders()) {
               ShadersRender.renderItemFP(this.itemRenderer, var1, var5);
            } else {
               this.itemRenderer.renderItemInFirstPerson(var1);
            }

            this.disableLightmap();
         }

         GlStateManager.popMatrix();
      }

      if (var4) {
         this.disableLightmap();
         if (this.mc.gameSettings.thirdPersonView == 0 && !var7) {
            this.itemRenderer.renderOverlays(var1);
            this.hurtCameraEffect(var1);
         }

         if (this.mc.gameSettings.viewBobbing) {
            this.setupViewBobbing(var1);
         }
      }
   }

   public void disableLightmap() {
      GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
      GlStateManager.disableTexture2D();
      GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
      if (Config.isShaders()) {
         Shaders.disableLightmap();
      }
   }

   public void enableLightmap() {
      GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
      GlStateManager.matrixMode(5890);
      GlStateManager.loadIdentity();
      GlStateManager.scale(0.00390625F, 0.00390625F, 0.00390625F);
      GlStateManager.translate(8.0F, 8.0F, 8.0F);
      GlStateManager.matrixMode(5888);
      this.mc.getTextureManager().bindTexture(this.locationLightMap);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.enableTexture2D();
      GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
      if (Config.isShaders()) {
         Shaders.enableLightmap();
      }
   }

   private void updateTorchFlicker() {
      this.torchFlickerDX = (float)(this.torchFlickerDX + (Math.random() - Math.random()) * Math.random() * Math.random());
      this.torchFlickerDX = (float)(this.torchFlickerDX * 0.9);
      this.torchFlickerX = this.torchFlickerX + (this.torchFlickerDX - this.torchFlickerX);
      this.lightmapUpdateNeeded = true;
   }

   private void updateLightmap(float var1) {
      if (this.lightmapUpdateNeeded) {
         this.mc.mcProfiler.startSection("lightTex");
         WorldClient var2 = this.mc.theWorld;
         if (var2 != null) {
            if (Config.isCustomColors()
               && CustomColors.updateLightmap(var2, this.torchFlickerX, this.lightmapColors, this.mc.thePlayer.isPotionActive(Potion.nightVision), var1)) {
               this.lightmapTexture.updateDynamicTexture();
               this.lightmapUpdateNeeded = false;
               this.mc.mcProfiler.endSection();
               return;
            }

            float var3 = var2.getSunBrightness(1.0F);
            float var4 = var3 * 0.95F + 0.05F;

            for (int var5 = 0; var5 < 256; var5++) {
               float var6 = var2.provider.getLightBrightnessTable()[var5 / 16] * var4;
               float var7 = var2.provider.getLightBrightnessTable()[var5 % 16] * (this.torchFlickerX * 0.1F + 1.5F);
               if (var2.getLastLightningBolt() > 0) {
                  var6 = var2.provider.getLightBrightnessTable()[var5 / 16];
               }

               float var8 = var6 * (var3 * 0.65F + 0.35F);
               float var9 = var6 * (var3 * 0.65F + 0.35F);
               float var10 = var7 * ((var7 * 0.6F + 0.4F) * 0.6F + 0.4F);
               float var11 = var7 * (var7 * var7 * 0.6F + 0.4F);
               float var12 = var8 + var7;
               float var13 = var9 + var10;
               float var14 = var6 + var11;
               var12 = var12 * 0.96F + 0.03F;
               var13 = var13 * 0.96F + 0.03F;
               var14 = var14 * 0.96F + 0.03F;
               if (this.bossColorModifier > 0.0F) {
                  float var15 = this.bossColorModifierPrev + (this.bossColorModifier - this.bossColorModifierPrev) * var1;
                  var12 = var12 * (1.0F - var15) + var12 * 0.7F * var15;
                  var13 = var13 * (1.0F - var15) + var13 * 0.6F * var15;
                  var14 = var14 * (1.0F - var15) + var14 * 0.6F * var15;
               }

               if (var2.provider.getDimensionId() == 1) {
                  var12 = 0.22F + var7 * 0.75F;
                  var13 = 0.28F + var10 * 0.75F;
                  var14 = 0.25F + var11 * 0.75F;
               }

               if (this.mc.thePlayer.isPotionActive(Potion.nightVision)) {
                  float var32 = this.getNightVisionBrightness(this.mc.thePlayer, var1);
                  float var16 = 1.0F / var12;
                  if (var16 > 1.0F / var13) {
                     var16 = 1.0F / var13;
                  }

                  if (var16 > 1.0F / var14) {
                     var16 = 1.0F / var14;
                  }

                  var12 = var12 * (1.0F - var32) + var12 * var16 * var32;
                  var13 = var13 * (1.0F - var32) + var13 * var16 * var32;
                  var14 = var14 * (1.0F - var32) + var14 * var16 * var32;
               }

               if (var12 > 1.0F) {
                  var12 = 1.0F;
               }

               if (var13 > 1.0F) {
                  var13 = 1.0F;
               }

               if (var14 > 1.0F) {
                  var14 = 1.0F;
               }

               float var33 = this.mc.gameSettings.gammaSetting;
               float var34 = 1.0F - var12;
               float var17 = 1.0F - var13;
               float var18 = 1.0F - var14;
               var34 = 1.0F - var34 * var34 * var34 * var34;
               var17 = 1.0F - var17 * var17 * var17 * var17;
               var18 = 1.0F - var18 * var18 * var18 * var18;
               var12 = var12 * (1.0F - var33) + var34 * var33;
               var13 = var13 * (1.0F - var33) + var17 * var33;
               var14 = var14 * (1.0F - var33) + var18 * var33;
               var12 = var12 * 0.96F + 0.03F;
               var13 = var13 * 0.96F + 0.03F;
               var14 = var14 * 0.96F + 0.03F;
               if (var12 > 1.0F) {
                  var12 = 1.0F;
               }

               if (var13 > 1.0F) {
                  var13 = 1.0F;
               }

               if (var14 > 1.0F) {
                  var14 = 1.0F;
               }

               if (var12 < 0.0F) {
                  var12 = 0.0F;
               }

               if (var13 < 0.0F) {
                  var13 = 0.0F;
               }

               if (var14 < 0.0F) {
                  var14 = 0.0F;
               }

               int var20 = (int)(var12 * 255.0F);
               int var21 = (int)(var13 * 255.0F);
               int var22 = (int)(var14 * 255.0F);
               this.lightmapColors[var5] = 0xFF000000 | var20 << 16 | var21 << 8 | var22;
            }

            this.lightmapTexture.updateDynamicTexture();
            this.lightmapUpdateNeeded = false;
            this.mc.mcProfiler.endSection();
         }
      }
   }

   public float getNightVisionBrightness(EntityLivingBase var1, float var2) {
      int var3 = var1.getActivePotionEffect(Potion.nightVision).getDuration();
      return var3 > 200 ? 1.0F : 0.7F + MathHelper.sin((var3 - var2) * (float) Math.PI * 0.2F) * 0.3F;
   }

   public void updateCameraAndRender(float var1, long var2) {
      Config.renderPartialTicks = var1;
      this.frameInit();
      boolean var4 = Display.isActive();
      if (!var4 && this.mc.gameSettings.pauseOnLostFocus && (!this.mc.gameSettings.touchscreen || !Mouse.isButtonDown(1))) {
         if (Minecraft.getSystemTime() - this.prevFrameTime > 500L) {
            this.mc.displayInGameMenu();
         }
      } else {
         this.prevFrameTime = Minecraft.getSystemTime();
      }

      this.mc.mcProfiler.startSection("mouse");
      if (var4) {
      }

      if (this.mc.inGameHasFocus && var4) {
         this.mc.mouseHelper.mouseXYChange();
         float var5 = this.mc.gameSettings.mouseSensitivity * 0.6F + 0.2F;
         float var6 = var5 * var5 * var5 * (C223.canSteal() ? 10.0F : 8.0F);
         float var7 = this.mc.mouseHelper.deltaX * var6;
         float var8 = this.mc.mouseHelper.deltaY * var6;
         byte var9 = 1;
         if (this.mc.gameSettings.invertMouse) {
            var9 = -1;
         }

         if (this.mc.gameSettings.smoothCamera) {
            this.smoothCamYaw += var7;
            this.smoothCamPitch += var8;
            float var10 = var1 - this.smoothCamPartialTicks;
            this.smoothCamPartialTicks = var1;
            var7 = this.smoothCamFilterX * var10;
            var8 = this.smoothCamFilterY * var10;
            this.mc.thePlayer.setAngles(var7, var8 * var9);
         } else {
            this.smoothCamYaw = 0.0F;
            this.smoothCamPitch = 0.0F;
            this.mc.thePlayer.setAngles(var7, var8 * var9);
         }
      }

      this.mc.mcProfiler.endSection();
      if (!this.mc.skipRenderWorld) {
         anaglyphEnable = this.mc.gameSettings.anaglyph;
         ScaledResolution var17 = new ScaledResolution(this.mc);
         int var18 = var17.getScaledWidth();
         int var20 = var17.getScaledHeight();
         int var22 = Mouse.getX() * var18 / this.mc.displayWidth;
         int var23 = var20 - Mouse.getY() * var20 / this.mc.displayHeight - 1;
         int var24 = this.mc.gameSettings.limitFramerate;
         if (this.mc.theWorld != null) {
            this.mc.mcProfiler.startSection("level");
            int var11 = Math.min(Minecraft.getDebugFPS(), var24);
            var11 = Math.max(var11, 60);
            long var12 = System.nanoTime() - var2;
            long var14 = Math.max(1000000000 / var11 / 4 - var12, 0L);
            this.renderWorld(var1, System.nanoTime() + var14);
            if (OpenGlHelper.shadersSupported) {
               this.mc.renderGlobal.renderEntityOutlineFramebuffer();
               C217.renderPhosphor(var1);
               C225.render(var1);
               if (this.theShaderGroup != null && this.useShader) {
                  GlStateManager.matrixMode(5890);
                  GlStateManager.pushMatrix();
                  GlStateManager.loadIdentity();
                  this.theShaderGroup.loadShaderGroup(var1);
                  GlStateManager.popMatrix();
               }

               this.mc.getFramebuffer().bindFramebuffer(true);
            }

            this.mc.mcProfiler.endStartSection("gui");
            if (!this.mc.gameSettings.hideGUI || this.mc.currentScreen != null) {
               if (this.mc.currentScreen != null) {
                  this.mc.currentScreen.onDrag(var22, var23);
               }

               GlStateManager.alphaFunc(516, 0.1F);
               this.mc.ingameGUI.renderGameOverlay(var1);
               if (this.mc.gameSettings.ofShowFps && !this.mc.gameSettings.showDebugInfo) {
                  Config.drawFps();
               }

               if (this.mc.gameSettings.showDebugInfo) {
                  Lagometer.showLagometer(var17);
               }
            }

            this.mc.mcProfiler.endSection();
         } else {
            GlStateManager.viewport(0, 0, this.mc.displayWidth, this.mc.displayHeight);
            GlStateManager.matrixMode(5889);
            GlStateManager.loadIdentity();
            GlStateManager.matrixMode(5888);
            GlStateManager.loadIdentity();
            this.setupOverlayRendering();
            TileEntityRendererDispatcher.instance.renderEngine = this.mc.getTextureManager();
            TileEntityRendererDispatcher.instance.fontRenderer = this.mc.fontRendererObj;
         }

         if (this.mc.currentScreen != null) {
            GlStateManager.clear(256);

            try {
               this.mc.currentScreen.drawScreen(var22, var23, var1);
            } catch (Throwable var16) {
               CrashReport var26 = CrashReport.makeCrashReport(var16, "Rendering screen");
               CrashReportCategory var13 = var26.makeCategory("Screen render details");
               var13.addCrashSectionCallable("Screen name", () -> this.mc.currentScreen.getClass().getCanonicalName());
               var13.addCrashSectionCallable(
                  "Mouse location", () -> String.format("Scaled: (%d, %d). Absolute: (%d, %d)", var22, var23, Mouse.getX(), Mouse.getY())
               );
               var13.addCrashSectionCallable(
                  "Screen size",
                  () -> String.format(
                     "Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %d",
                     var17.getScaledWidth(),
                     var17.getScaledHeight(),
                     this.mc.displayWidth,
                     this.mc.displayHeight,
                     var17.getScaleFactor()
                  )
               );
               throw new ReportedException(var26);
            }
         }
      }

      this.frameFinish();
      this.waitForServerThread();
      MemoryMonitor.update();
      Lagometer.updateLagometer();
      if (this.mc.gameSettings.ofProfiler) {
         this.mc.gameSettings.showDebugProfilerChart = true;
      }
   }

   private boolean isDrawBlockOutline() {
      this.getClass();
      Entity var1 = this.mc.getRenderViewEntity();
      boolean var2 = var1 instanceof EntityPlayer && !this.mc.gameSettings.hideGUI;
      if (var2 && !((EntityPlayer)var1).capabilities.allowEdit) {
         ItemStack var3 = ((EntityPlayer)var1).getCurrentEquippedItem();
         if (this.mc.objectMouseOver != null && this.mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            BlockPos var4 = this.mc.objectMouseOver.getBlockPos();
            IBlockState var5 = this.mc.theWorld.getBlockState(var4);
            Block var6 = var5.getBlock();
            if (this.mc.playerController.getCurrentGameType() == WorldSettings.GameType.SPECTATOR) {
               var2 = ReflectorForge.blockHasTileEntity(var5) && this.mc.theWorld.getTileEntity(var4) instanceof IInventory;
            } else {
               var2 = var3 != null && (var3.canDestroy(var6) || var3.canPlaceOn(var6));
            }
         }
      }

      return var2;
   }

   private void renderWorldDirections(float var1) {
      if (this.mc.gameSettings.showDebugInfo && !this.mc.gameSettings.hideGUI && !this.mc.thePlayer.hasReducedDebug() && !this.mc.gameSettings.reducedDebugInfo
         )
       {
         Entity var2 = this.mc.getRenderViewEntity();
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GL11.glLineWidth(1.0F);
         GlStateManager.disableTexture2D();
         GlStateManager.depthMask(false);
         GlStateManager.pushMatrix();
         GlStateManager.matrixMode(5888);
         GlStateManager.loadIdentity();
         this.orientCamera(var1);
         GlStateManager.translate(0.0F, var2.getEyeHeight(), 0.0F);
         RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(0.0, 0.0, 0.0, 0.005, 1.0E-4, 1.0E-4), 255, 0, 0, 255);
         RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0E-4, 1.0E-4, 0.005), 0, 0, 255, 255);
         RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0E-4, 0.0033, 1.0E-4), 0, 255, 0, 255);
         GlStateManager.popMatrix();
         GlStateManager.depthMask(true);
         GlStateManager.enableTexture2D();
         GlStateManager.disableBlend();
      }
   }

   public void renderWorld(float var1, long var2) {
      this.updateLightmap(var1);
      if (this.mc.getRenderViewEntity() == null) {
         this.mc.setRenderViewEntity(this.mc.thePlayer);
      }

      this.getMouseOver(var1);
      if (Config.isShaders()) {
         Shaders.beginRender(this.mc, var1, var2);
      }

      GlStateManager.enableDepth();
      GlStateManager.enableAlpha();
      GlStateManager.alphaFunc(516, 0.1F);
      this.mc.mcProfiler.startSection("center");
      if (this.mc.gameSettings.anaglyph) {
         anaglyphField = 0;
         GlStateManager.colorMask(false, true, true, false);
         this.renderWorldPass(0, var1, var2);
         anaglyphField = 1;
         GlStateManager.colorMask(true, false, false, false);
         this.renderWorldPass(1, var1, var2);
         GlStateManager.colorMask(true, true, true, false);
      } else {
         this.renderWorldPass(2, var1, var2);
      }

      this.mc.mcProfiler.endSection();
   }

   private void renderWorldPass(int var1, float var2, long var3) {
      C217.beginWorldFrame();
      boolean var5 = Config.isShaders();
      if (var5) {
         Shaders.beginRenderPass(var1, var2, var3);
      }

      RenderGlobal var6 = this.mc.renderGlobal;
      EffectRenderer var7 = this.mc.effectRenderer;
      boolean var8 = this.isDrawBlockOutline();
      GlStateManager.enableCull();
      this.mc.mcProfiler.endStartSection("clear");
      if (var5) {
         Shaders.setViewport(0, 0, this.mc.displayWidth, this.mc.displayHeight);
      } else {
         GlStateManager.viewport(0, 0, this.mc.displayWidth, this.mc.displayHeight);
      }

      this.updateFogColor(var2);
      GlStateManager.clear(16640);
      if (var5) {
         Shaders.clearRenderBuffer();
      }

      this.mc.mcProfiler.endStartSection("camera");
      this.setupCameraTransform(var2, var1);
      if (var5) {
         Shaders.setCamera(var2);
      }

      ActiveRenderInfo.updateRenderInfo(this.mc.thePlayer, this.mc.gameSettings.thirdPersonView == 2);
      C217.captureCamera(var2);
      this.mc.mcProfiler.endStartSection("frustum");
      ClippingHelper var9 = ClippingHelperImpl.getInstance();
      this.mc.mcProfiler.endStartSection("culling");
      var9.disabled = Config.isShaders() && !Shaders.isFrustumCulling();
      Frustum var10 = new Frustum(var9);
      Entity var11 = this.mc.getRenderViewEntity();
      double var12 = var11.lastTickPosX + (var11.posX - var11.lastTickPosX) * var2;
      double var14 = var11.lastTickPosY + (var11.posY - var11.lastTickPosY) * var2;
      double var16 = var11.lastTickPosZ + (var11.posZ - var11.lastTickPosZ) * var2;
      if (var5) {
         ShadersRender.setFrustrumPosition(var10, var12, var14, var16);
      } else {
         var10.setPosition(var12, var14, var16);
      }

      if ((Config.isSkyEnabled() || Config.isSunMoonEnabled() || Config.isStarsEnabled()) && !Shaders.isShadowPass) {
         this.setupFog(-1, var2);
         this.mc.mcProfiler.endStartSection("sky");
         GlStateManager.matrixMode(5889);
         GlStateManager.loadIdentity();
         Project.gluPerspective(this.getFOVModifier(var2, true), (float)this.mc.displayWidth / this.mc.displayHeight, 0.05F, this.clipDistance);
         GlStateManager.matrixMode(5888);
         if (var5) {
            Shaders.beginSky();
         }

         var6.renderSky(var2, var1);
         if (var5) {
            Shaders.endSky();
         }

         GlStateManager.matrixMode(5889);
         GlStateManager.loadIdentity();
         Project.gluPerspective(this.getFOVModifier(var2, true), (float)this.mc.displayWidth / this.mc.displayHeight, 0.05F, this.clipDistance);
         GlStateManager.matrixMode(5888);
      } else {
         GlStateManager.disableBlend();
      }

      this.setupFog(0, var2);
      GlStateManager.shadeModel(7425);
      if (var11.posY + var11.getEyeHeight() < 128.0 + this.mc.gameSettings.ofCloudsHeight * 128.0F) {
         this.renderCloudsCheck(var6, var2, var1);
      }

      this.mc.mcProfiler.endStartSection("prepareterrain");
      this.setupFog(0, var2);
      this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
      RenderHelper.disableStandardItemLighting();
      this.mc.mcProfiler.endStartSection("terrain_setup");
      this.checkLoadVisibleChunks(var11, var2, var10, this.mc.thePlayer.isSpectator());
      if (var5) {
         ShadersRender.setupTerrain(var6, var11, var2, var10, this.frameCount++, this.mc.thePlayer.isSpectator());
      } else {
         var6.setupTerrain(var11, var2, var10, this.frameCount++, this.mc.thePlayer.isSpectator());
      }

      if (var1 == 0 || var1 == 2) {
         this.mc.mcProfiler.endStartSection("updatechunks");
         Lagometer.timerChunkUpload.start();
         this.mc.renderGlobal.updateChunks(var3);
         Lagometer.timerChunkUpload.end();
      }

      this.mc.mcProfiler.endStartSection("terrain");
      Lagometer.timerTerrain.start();
      if (this.mc.gameSettings.ofSmoothFps && var1 > 0) {
         this.mc.mcProfiler.endStartSection("finish");
         GL11.glFinish();
         this.mc.mcProfiler.endStartSection("terrain");
      }

      GlStateManager.matrixMode(5888);
      GlStateManager.pushMatrix();
      GlStateManager.disableAlpha();
      if (var5) {
         ShadersRender.beginTerrainSolid();
      }

      var6.renderBlockLayer(EnumWorldBlockLayer.SOLID, var2, var1, var11);
      GlStateManager.enableAlpha();
      if (var5) {
         ShadersRender.beginTerrainCutoutMipped();
      }

      this.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, this.mc.gameSettings.mipmapLevels > 0);
      var6.renderBlockLayer(EnumWorldBlockLayer.CUTOUT_MIPPED, var2, var1, var11);
      this.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
      this.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
      if (var5) {
         ShadersRender.beginTerrainCutout();
      }

      var6.renderBlockLayer(EnumWorldBlockLayer.CUTOUT, var2, var1, var11);
      this.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
      if (var5) {
         ShadersRender.endTerrain();
      }

      Lagometer.timerTerrain.end();
      GlStateManager.shadeModel(7424);
      GlStateManager.alphaFunc(516, 0.1F);
      GlStateManager.matrixMode(5888);
      GlStateManager.popMatrix();
      GlStateManager.pushMatrix();
      RenderHelper.enableStandardItemLighting();
      this.mc.mcProfiler.endStartSection("entities");
      C10.shouldPerformCulling = true;
      var6.renderEntities(var11, var10, var2);
      C10.shouldPerformCulling = false;
      RenderHelper.disableStandardItemLighting();
      this.disableLightmap();
      GlStateManager.matrixMode(5888);
      GlStateManager.popMatrix();
      GlStateManager.pushMatrix();
      if (this.mc.objectMouseOver != null && var11.isInsideOfMaterial(Material.water) && var8) {
         EntityPlayer var18 = (EntityPlayer)var11;
         GlStateManager.disableAlpha();
         this.mc.mcProfiler.endStartSection("outline");
         var6.drawSelectionBox(var18, this.mc.objectMouseOver, 0, var2);
         GlStateManager.enableAlpha();
      }

      GlStateManager.matrixMode(5888);
      GlStateManager.popMatrix();
      if (var8 && this.mc.objectMouseOver != null && !var11.isInsideOfMaterial(Material.water)) {
         EntityPlayer var19 = (EntityPlayer)var11;
         GlStateManager.disableAlpha();
         this.mc.mcProfiler.endStartSection("outline");
         if (!this.mc.gameSettings.hideGUI) {
            var6.drawSelectionBox(var19, this.mc.objectMouseOver, 0, var2);
         }

         GlStateManager.enableAlpha();
      }

      if (!var6.damagedBlocks.isEmpty()) {
         this.mc.mcProfiler.endStartSection("destroyProgress");
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
         this.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
         var6.drawBlockDamageTexture(Tessellator.getInstance(), Tessellator.getInstance().getWorldRenderer(), var11, var2);
         this.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
         GlStateManager.disableBlend();
      }

      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.disableBlend();
      this.getClass();
      this.enableLightmap();
      this.mc.mcProfiler.endStartSection("litParticles");
      if (var5) {
         Shaders.beginLitParticles();
      }

      var7.renderLitParticles(var11, var2);
      RenderHelper.disableStandardItemLighting();
      this.setupFog(0, var2);
      this.mc.mcProfiler.endStartSection("particles");
      if (var5) {
         Shaders.beginParticles();
      }

      var7.renderParticles(var11, var2);
      if (var5) {
         Shaders.endParticles();
      }

      this.disableLightmap();
      GlStateManager.depthMask(false);
      if (Config.isShaders()) {
         GlStateManager.depthMask(Shaders.isRainDepth());
      }

      GlStateManager.enableCull();
      this.mc.mcProfiler.endStartSection("weather");
      if (var5) {
         Shaders.beginWeather();
      }

      this.renderRainSnow(var2);
      if (var5) {
         Shaders.endWeather();
      }

      GlStateManager.depthMask(true);
      var6.renderWorldBorder(var11, var2);
      if (var5) {
         ShadersRender.renderHand0(this, var2, var1);
         Shaders.preWater();
      }

      GlStateManager.disableBlend();
      GlStateManager.enableCull();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.alphaFunc(516, 0.1F);
      this.setupFog(0, var2);
      GlStateManager.enableBlend();
      GlStateManager.depthMask(false);
      this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
      GlStateManager.shadeModel(7425);
      this.mc.mcProfiler.endStartSection("translucent");
      if (var5) {
         Shaders.beginWater();
      }

      var6.renderBlockLayer(EnumWorldBlockLayer.TRANSLUCENT, var2, var1, var11);
      if (var5) {
         Shaders.endWater();
      }

      GlStateManager.shadeModel(7424);
      GlStateManager.depthMask(true);
      GlStateManager.enableCull();
      GlStateManager.disableBlend();
      GlStateManager.disableFog();
      if (var11.posY + var11.getEyeHeight() >= 128.0 + this.mc.gameSettings.ofCloudsHeight * 128.0F) {
         this.mc.mcProfiler.endStartSection("aboveClouds");
         this.renderCloudsCheck(var6, var2, var1);
      }

      C359.INSTANCE.getEventProtocol().handleEvent(new C363(var2));
      C217.endWorldFrame();
      this.mc.mcProfiler.endStartSection("hand");
      this.getClass();
      if (!Shaders.isShadowPass) {
         if (var5) {
            ShadersRender.renderHand1(this, var2, var1);
            Shaders.renderCompositeFinal();
         }

         GlStateManager.clear(256);
         if (var5) {
            ShadersRender.renderFPOverlay(this, var2, var1);
         } else {
            this.renderHand(var2, var1);
         }

         this.renderWorldDirections(var2);
      }

      if (var5) {
         Shaders.endRender();
      }

      C217.endMoulberryFrame();
   }

   private void renderCloudsCheck(RenderGlobal var1, float var2, int var3) {
      if (this.mc.gameSettings.renderDistanceChunks >= 4 && !Config.isCloudsOff() && Shaders.shouldRenderClouds(this.mc.gameSettings)) {
         this.mc.mcProfiler.endStartSection("clouds");
         GlStateManager.matrixMode(5889);
         GlStateManager.loadIdentity();
         Project.gluPerspective(this.getFOVModifier(var2, true), (float)this.mc.displayWidth / this.mc.displayHeight, 0.05F, this.clipDistance * 4.0F);
         GlStateManager.matrixMode(5888);
         GlStateManager.pushMatrix();
         this.setupFog(0, var2);
         var1.renderClouds(var2, var3);
         GlStateManager.disableFog();
         GlStateManager.popMatrix();
         GlStateManager.matrixMode(5889);
         GlStateManager.loadIdentity();
         Project.gluPerspective(this.getFOVModifier(var2, true), (float)this.mc.displayWidth / this.mc.displayHeight, 0.05F, this.clipDistance);
         GlStateManager.matrixMode(5888);
      }
   }

   private void addRainParticles() {
      float var1 = this.mc.theWorld.getRainStrength(1.0F);
      if (!Config.isRainFancy()) {
         var1 /= 2.0F;
      }

      if (var1 != 0.0F && Config.isRainSplash() && !C216.overrideSnow) {
         this.random.setSeed(this.rendererUpdateCount * 312987231L);
         Entity var2 = this.mc.getRenderViewEntity();
         WorldClient var3 = this.mc.theWorld;
         BlockPos var4 = new BlockPos(var2);
         double var6 = 0.0;
         double var8 = 0.0;
         double var10 = 0.0;
         int var12 = 0;
         int var13 = (int)(100.0F * var1 * var1);
         if (this.mc.gameSettings.particleSetting == 1) {
            var13 >>= 1;
         } else if (this.mc.gameSettings.particleSetting == 2) {
            var13 = 0;
         }

         for (int var14 = 0; var14 < var13; var14++) {
            BlockPos var15 = var3.getPrecipitationHeight(
               var4.add(this.random.nextInt(10) - this.random.nextInt(10), 0, this.random.nextInt(10) - this.random.nextInt(10))
            );
            BiomeGenBase var16 = var3.getBiomeGenForCoords(var15);
            BlockPos var17 = var15.down();
            Block var18 = var3.getBlockState(var17).getBlock();
            if (var15.getY() <= var4.getY() + 10 && var15.getY() >= var4.getY() - 10 && var16.canRain() && var16.getFloatTemperature(var15) >= 0.15F) {
               double var19 = this.random.nextDouble();
               double var21 = this.random.nextDouble();
               if (var18.getMaterial() == Material.lava) {
                  this.mc
                     .theWorld
                     .spawnParticle(
                        EnumParticleTypes.SMOKE_NORMAL,
                        var15.getX() + var19,
                        var15.getY() + 0.1F - var18.getBlockBoundsMinY(),
                        var15.getZ() + var21,
                        0.0,
                        0.0,
                        0.0
                     );
               } else if (var18.getMaterial() != Material.air) {
                  var18.setBlockBoundsBasedOnState(var3, var17);
                  if (this.random.nextInt(++var12) == 0) {
                     var6 = var17.getX() + var19;
                     var8 = var17.getY() + 0.1F + var18.getBlockBoundsMaxY() - 1.0;
                     var10 = var17.getZ() + var21;
                  }

                  this.mc
                     .theWorld
                     .spawnParticle(
                        EnumParticleTypes.WATER_DROP,
                        var17.getX() + var19,
                        var17.getY() + 0.1F + var18.getBlockBoundsMaxY(),
                        var17.getZ() + var21,
                        0.0,
                        0.0,
                        0.0
                     );
               }
            }
         }

         if (var12 > 0 && this.random.nextInt(3) < this.rainSoundCounter++) {
            this.rainSoundCounter = 0;
            if (var8 > var4.getY() + 1 && var3.getPrecipitationHeight(var4).getY() > MathHelper.floor_float(var4.getY())) {
               this.mc.theWorld.playSound(var6, var8, var10, "ambient.weather.rain", 0.1F, 0.5F, false);
            } else {
               this.mc.theWorld.playSound(var6, var8, var10, "ambient.weather.rain", 0.2F, 1.0F, false);
            }
         }
      }
   }

   protected void renderRainSnow(float var1) {
      float var2 = this.mc.theWorld.getRainStrength(var1);
      if (var2 > 0.0F) {
         if (Config.isRainOff()) {
            return;
         }

         this.enableLightmap();
         Entity var3 = this.mc.getRenderViewEntity();
         WorldClient var4 = this.mc.theWorld;
         int var5 = MathHelper.floor_double(var3.posX);
         int var6 = MathHelper.floor_double(var3.posY);
         int var7 = MathHelper.floor_double(var3.posZ);
         Tessellator var8 = Tessellator.getInstance();
         WorldRenderer var9 = var8.getWorldRenderer();
         GlStateManager.disableCull();
         GL11.glNormal3f(0.0F, 1.0F, 0.0F);
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.alphaFunc(516, 0.1F);
         double var10 = var3.lastTickPosX + (var3.posX - var3.lastTickPosX) * var1;
         double var12 = var3.lastTickPosY + (var3.posY - var3.lastTickPosY) * var1;
         double var14 = var3.lastTickPosZ + (var3.posZ - var3.lastTickPosZ) * var1;
         int var16 = MathHelper.floor_double(var12);
         byte var17 = 5;
         if (Config.isRainFancy()) {
            var17 = 10;
         }

         byte var18 = -1;
         float var19 = this.rendererUpdateCount + var1;
         var9.setTranslation(-var10, -var12, -var14);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         BlockPos.MutableBlockPos var20 = new BlockPos.MutableBlockPos();

         for (int var21 = var7 - var17; var21 <= var7 + var17; var21++) {
            for (int var22 = var5 - var17; var22 <= var5 + var17; var22++) {
               int var23 = (var21 - var7 + 16) * 32 + var22 - var5 + 16;
               double var24 = this.rainXCoords[var23] * 0.5;
               double var26 = this.rainYCoords[var23] * 0.5;
               var20.set(var22, 0, var21);
               BiomeGenBase var28 = var4.getBiomeGenForCoords(var20);
               if (var28.canRain() || var28.getEnableSnow()) {
                  int var29 = var4.getPrecipitationHeight(var20).getY();
                  int var30 = var6 - var17;
                  int var31 = var6 + var17;
                  if (var30 < var29) {
                     var30 = var29;
                  }

                  if (var31 < var29) {
                     var31 = var29;
                  }

                  int var32 = Math.max(var29, var16);
                  if (var30 != var31) {
                     this.random.setSeed((long)var22 * var22 * 3121L + var22 * 45238971L ^ (long)var21 * var21 * 418711L + var21 * 13761L);
                     var20.set(var22, var30, var21);
                     float var33 = var28.getFloatTemperature(var20);
                     if (var4.getWorldChunkManager().getTemperatureAtHeight(var33, var29) >= 0.15F && !C216.overrideSnow) {
                        if (var18 != 0) {
                           if (var18 >= 0) {
                              var8.draw();
                           }

                           var18 = 0;
                           this.mc.getTextureManager().bindTexture(locationRainPng);
                           var9.begin(7, DefaultVertexFormats.PARTICLE_POSITION_TEX_COLOR_LMAP);
                        }

                        double var49 = (
                              (double)(this.rendererUpdateCount + var22 * var22 * 3121 + var22 * 45238971 + var21 * var21 * 418711 + var21 * 13761 & 31) + var1
                           )
                           / 32.0
                           * (3.0 + this.random.nextDouble());
                        double var50 = var22 + 0.5F - var3.posX;
                        double var51 = var21 + 0.5F - var3.posZ;
                        float var52 = MathHelper.sqrt_double(var50 * var50 + var51 * var51) / var17;
                        float var41 = ((1.0F - var52 * var52) * 0.5F + 0.5F) * var2;
                        var20.set(var22, var32, var21);
                        int var53 = var4.getCombinedLight(var20, 0);
                        int var43 = var53 >> 16 & 65535;
                        int var54 = var53 & 65535;
                        var9.pos(var22 - var24 + 0.5, var30, var21 - var26 + 0.5)
                           .tex(0.0, var30 * 0.25 + var49)
                           .color(1.0F, 1.0F, 1.0F, var41)
                           .lightmap(var43, var54)
                           .endVertex();
                        var9.pos(var22 + var24 + 0.5, var30, var21 + var26 + 0.5)
                           .tex(1.0, var30 * 0.25 + var49)
                           .color(1.0F, 1.0F, 1.0F, var41)
                           .lightmap(var43, var54)
                           .endVertex();
                        var9.pos(var22 + var24 + 0.5, var31, var21 + var26 + 0.5)
                           .tex(1.0, var31 * 0.25 + var49)
                           .color(1.0F, 1.0F, 1.0F, var41)
                           .lightmap(var43, var54)
                           .endVertex();
                        var9.pos(var22 - var24 + 0.5, var31, var21 - var26 + 0.5)
                           .tex(0.0, var31 * 0.25 + var49)
                           .color(1.0F, 1.0F, 1.0F, var41)
                           .lightmap(var43, var54)
                           .endVertex();
                     } else {
                        if (var18 != 1) {
                           if (var18 >= 0) {
                              var8.draw();
                           }

                           var18 = 1;
                           this.mc.getTextureManager().bindTexture(locationSnowPng);
                           var9.begin(7, DefaultVertexFormats.PARTICLE_POSITION_TEX_COLOR_LMAP);
                        }

                        double var34 = ((this.rendererUpdateCount & 511) + var1) / 512.0F;
                        double var36 = this.random.nextDouble() + var19 * 0.01 * (float)this.random.nextGaussian();
                        double var38 = this.random.nextDouble() + var19 * (float)this.random.nextGaussian() * 0.001;
                        double var40 = var22 + 0.5F - var3.posX;
                        double var42 = var21 + 0.5F - var3.posZ;
                        float var44 = MathHelper.sqrt_double(var40 * var40 + var42 * var42) / var17;
                        float var45 = ((1.0F - var44 * var44) * 0.3F + 0.5F) * var2;
                        var20.set(var22, var32, var21);
                        int var46 = (var4.getCombinedLight(var20, 0) * 3 + 15728880) / 4;
                        int var47 = var46 >> 16 & 65535;
                        int var48 = var46 & 65535;
                        var9.pos(var22 - var24 + 0.5, var30, var21 - var26 + 0.5)
                           .tex(0.0 + var36, var30 * 0.25 + var34 + var38)
                           .color(1.0F, 1.0F, 1.0F, var45)
                           .lightmap(var47, var48)
                           .endVertex();
                        var9.pos(var22 + var24 + 0.5, var30, var21 + var26 + 0.5)
                           .tex(1.0 + var36, var30 * 0.25 + var34 + var38)
                           .color(1.0F, 1.0F, 1.0F, var45)
                           .lightmap(var47, var48)
                           .endVertex();
                        var9.pos(var22 + var24 + 0.5, var31, var21 + var26 + 0.5)
                           .tex(1.0 + var36, var31 * 0.25 + var34 + var38)
                           .color(1.0F, 1.0F, 1.0F, var45)
                           .lightmap(var47, var48)
                           .endVertex();
                        var9.pos(var22 - var24 + 0.5, var31, var21 - var26 + 0.5)
                           .tex(0.0 + var36, var31 * 0.25 + var34 + var38)
                           .color(1.0F, 1.0F, 1.0F, var45)
                           .lightmap(var47, var48)
                           .endVertex();
                     }
                  }
               }
            }
         }

         if (var18 >= 0) {
            var8.draw();
         }

         var9.setTranslation(0.0, 0.0, 0.0);
         GlStateManager.enableCull();
         GlStateManager.disableBlend();
         GlStateManager.alphaFunc(516, 0.1F);
         this.disableLightmap();
      }
   }

   public void setupOverlayRendering() {
      ScaledResolution var1 = new ScaledResolution(this.mc);
      GlStateManager.clear(256);
      GlStateManager.matrixMode(5889);
      GlStateManager.loadIdentity();
      GlStateManager.ortho(0.0, var1.getScaledWidth_double(), var1.getScaledHeight_double(), 0.0, 1000.0, 3000.0);
      GlStateManager.matrixMode(5888);
      GlStateManager.loadIdentity();
      GlStateManager.translate(0.0F, 0.0F, -2000.0F);
   }

   private void updateFogColor(float var1) {
      WorldClient var2 = this.mc.theWorld;
      Entity var3 = this.mc.getRenderViewEntity();
      float var4 = 0.25F + 0.75F * this.mc.gameSettings.renderDistanceChunks / 32.0F;
      var4 = 1.0F - (float)Math.pow(var4, 0.25);
      Vec3 var5 = var2.getSkyColor(this.mc.getRenderViewEntity(), var1);
      var5 = CustomColors.getWorldSkyColor(var5, var2, this.mc.getRenderViewEntity(), var1);
      float var6 = (float)var5.xCoord;
      float var7 = (float)var5.yCoord;
      float var8 = (float)var5.zCoord;
      Vec3 var9 = var2.getFogColor(var1);
      var9 = CustomColors.getWorldFogColor(var9, var2, this.mc.getRenderViewEntity(), var1);
      this.fogColorRed = (float)var9.xCoord;
      this.fogColorGreen = (float)var9.yCoord;
      this.fogColorBlue = (float)var9.zCoord;
      if (this.mc.gameSettings.renderDistanceChunks >= 4) {
         Vec3 var12 = MathHelper.sin(var2.getCelestialAngleRadians(var1)) > 0.0F ? new Vec3(-1.0, 0.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
         float var13 = (float)var3.getLook(var1).dotProduct(var12);
         if (var13 < 0.0F) {
            var13 = 0.0F;
         }

         if (var13 > 0.0F) {
            float[] var14 = var2.provider.calcSunriseSunsetColors(var2.getCelestialAngle(var1), var1);
            if (var14 != null) {
               var13 *= var14[3];
               this.fogColorRed = this.fogColorRed * (1.0F - var13) + var14[0] * var13;
               this.fogColorGreen = this.fogColorGreen * (1.0F - var13) + var14[1] * var13;
               this.fogColorBlue = this.fogColorBlue * (1.0F - var13) + var14[2] * var13;
            }
         }
      }

      this.fogColorRed = this.fogColorRed + (var6 - this.fogColorRed) * var4;
      this.fogColorGreen = this.fogColorGreen + (var7 - this.fogColorGreen) * var4;
      this.fogColorBlue = this.fogColorBlue + (var8 - this.fogColorBlue) * var4;
      float var10 = var2.getRainStrength(var1);
      if (var10 > 0.0F) {
         float var11 = 1.0F - var10 * 0.5F;
         float var23 = 1.0F - var10 * 0.4F;
         this.fogColorRed *= var11;
         this.fogColorGreen *= var11;
         this.fogColorBlue *= var23;
      }

      float var22 = var2.getThunderStrength(var1);
      if (var22 > 0.0F) {
         float var24 = 1.0F - var22 * 0.5F;
         this.fogColorRed *= var24;
         this.fogColorGreen *= var24;
         this.fogColorBlue *= var24;
      }

      Block var25 = ActiveRenderInfo.getBlockAtEntityViewpoint(this.mc.theWorld, var3, var1);
      if (this.cloudFog) {
         Vec3 var27 = var2.getCloudColour(var1);
         this.fogColorRed = (float)var27.xCoord;
         this.fogColorGreen = (float)var27.yCoord;
         this.fogColorBlue = (float)var27.zCoord;
      } else if (var25.getMaterial() == Material.water) {
         float var28 = EnchantmentHelper.getRespiration(var3) * 0.2F;
         var28 = Config.limit(var28, 0.0F, 0.6F);
         if (var3 instanceof EntityLivingBase && ((EntityLivingBase)var3).isPotionActive(Potion.waterBreathing)) {
            var28 = var28 * 0.3F + 0.6F;
         }

         this.fogColorRed = 0.02F + var28;
         this.fogColorGreen = 0.02F + var28;
         this.fogColorBlue = 0.2F + var28;
         Vec3 var32 = CustomColors.getUnderwaterColor(
            this.mc.theWorld, this.mc.getRenderViewEntity().posX, this.mc.getRenderViewEntity().posY + 1.0, this.mc.getRenderViewEntity().posZ
         );
         if (var32 != null) {
            this.fogColorRed = (float)var32.xCoord;
            this.fogColorGreen = (float)var32.yCoord;
            this.fogColorBlue = (float)var32.zCoord;
         }
      } else if (var25.getMaterial() == Material.lava) {
         this.fogColorRed = 0.6F;
         this.fogColorGreen = 0.1F;
         this.fogColorBlue = 0.0F;
         Vec3 var30 = CustomColors.getUnderlavaColor(
            this.mc.theWorld, this.mc.getRenderViewEntity().posX, this.mc.getRenderViewEntity().posY + 1.0, this.mc.getRenderViewEntity().posZ
         );
         if (var30 != null) {
            this.fogColorRed = (float)var30.xCoord;
            this.fogColorGreen = (float)var30.yCoord;
            this.fogColorBlue = (float)var30.zCoord;
         }
      }

      float var31 = this.fogColor2 + (this.fogColor1 - this.fogColor2) * var1;
      this.fogColorRed *= var31;
      this.fogColorGreen *= var31;
      this.fogColorBlue *= var31;
      double var33 = (var3.lastTickPosY + (var3.posY - var3.lastTickPosY) * var1) * var2.provider.getVoidFogYFactor();
      if (var3 instanceof EntityLivingBase && ((EntityLivingBase)var3).isPotionActive(Potion.blindness)) {
         int var16 = ((EntityLivingBase)var3).getActivePotionEffect(Potion.blindness).getDuration();
         if (var16 < 20) {
            var33 *= 1.0F - var16 / 20.0F;
         } else {
            var33 = 0.0;
         }
      }

      if (var33 < 1.0) {
         if (var33 < 0.0) {
            var33 = 0.0;
         }

         var33 *= var33;
         this.fogColorRed = (float)(this.fogColorRed * var33);
         this.fogColorGreen = (float)(this.fogColorGreen * var33);
         this.fogColorBlue = (float)(this.fogColorBlue * var33);
      }

      if (this.bossColorModifier > 0.0F) {
         float var35 = this.bossColorModifierPrev + (this.bossColorModifier - this.bossColorModifierPrev) * var1;
         this.fogColorRed = this.fogColorRed * (1.0F - var35) + this.fogColorRed * 0.7F * var35;
         this.fogColorGreen = this.fogColorGreen * (1.0F - var35) + this.fogColorGreen * 0.6F * var35;
         this.fogColorBlue = this.fogColorBlue * (1.0F - var35) + this.fogColorBlue * 0.6F * var35;
      }

      if (var3 instanceof EntityLivingBase && ((EntityLivingBase)var3).isPotionActive(Potion.nightVision)) {
         float var36 = this.getNightVisionBrightness((EntityLivingBase)var3, var1);
         float var17 = 1.0F / this.fogColorRed;
         if (var17 > 1.0F / this.fogColorGreen) {
            var17 = 1.0F / this.fogColorGreen;
         }

         if (var17 > 1.0F / this.fogColorBlue) {
            var17 = 1.0F / this.fogColorBlue;
         }

         if (Float.isInfinite(var17)) {
            var17 = Math.nextAfter(var17, 0.0);
         }

         this.fogColorRed = this.fogColorRed * (1.0F - var36) + this.fogColorRed * var17 * var36;
         this.fogColorGreen = this.fogColorGreen * (1.0F - var36) + this.fogColorGreen * var17 * var36;
         this.fogColorBlue = this.fogColorBlue * (1.0F - var36) + this.fogColorBlue * var17 * var36;
      }

      if (this.mc.gameSettings.anaglyph) {
         float var37 = (this.fogColorRed * 30.0F + this.fogColorGreen * 59.0F + this.fogColorBlue * 11.0F) / 100.0F;
         float var38 = (this.fogColorRed * 30.0F + this.fogColorGreen * 70.0F) / 100.0F;
         float var18 = (this.fogColorRed * 30.0F + this.fogColorBlue * 70.0F) / 100.0F;
         this.fogColorRed = var37;
         this.fogColorGreen = var38;
         this.fogColorBlue = var18;
      }

      Shaders.setClearColor(this.fogColorRed, this.fogColorGreen, this.fogColorBlue, 0.0F);
   }

   private void setupFog(int var1, float var2) {
      this.fogStandard = false;
      Entity var3 = this.mc.getRenderViewEntity();
      GL11.glFog(2918, this.setFogColorBuffer(this.fogColorRed, this.fogColorGreen, this.fogColorBlue));
      GL11.glNormal3f(0.0F, -1.0F, 0.0F);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      Block var4 = ActiveRenderInfo.getBlockAtEntityViewpoint(this.mc.theWorld, var3, var2);
      if (var3 instanceof EntityLivingBase && ((EntityLivingBase)var3).isPotionActive(Potion.blindness)) {
         float var8 = 5.0F;
         int var9 = ((EntityLivingBase)var3).getActivePotionEffect(Potion.blindness).getDuration();
         if (var9 < 20) {
            var8 = 5.0F + (this.farPlaneDistance - 5.0F) * (1.0F - var9 / 20.0F);
         }

         GlStateManager.setFog(9729);
         if (var1 == -1) {
            GlStateManager.setFogStart(0.0F);
            GlStateManager.setFogEnd(var8 * 0.8F);
         } else {
            GlStateManager.setFogStart(var8 * 0.25F);
            GlStateManager.setFogEnd(var8);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance && Config.isFogFancy()) {
            GL11.glFogi(34138, 34139);
         }
      } else if (this.cloudFog) {
         GlStateManager.setFog(2048);
         GlStateManager.setFogDensity(0.1F);
      } else if (var4.getMaterial() == Material.water) {
         GlStateManager.setFog(2048);
         float var5 = Config.isClearWater() ? 0.02F : 0.1F;
         if (var3 instanceof EntityLivingBase && ((EntityLivingBase)var3).isPotionActive(Potion.waterBreathing)) {
            GlStateManager.setFogDensity(0.01F);
         } else {
            float var6 = 0.1F - EnchantmentHelper.getRespiration(var3) * 0.03F;
            GlStateManager.setFogDensity(Config.limit(var6, 0.0F, var5));
         }
      } else if (var4.getMaterial() == Material.lava) {
         GlStateManager.setFog(2048);
         GlStateManager.setFogDensity(2.0F);
      } else {
         float var7 = this.farPlaneDistance;
         this.fogStandard = true;
         GlStateManager.setFog(9729);
         if (var1 == -1) {
            GlStateManager.setFogStart(0.0F);
            GlStateManager.setFogEnd(var7);
         } else {
            GlStateManager.setFogStart(var7 * Config.getFogStart());
            GlStateManager.setFogEnd(var7);
         }

         if (GLContext.getCapabilities().GL_NV_fog_distance) {
            if (Config.isFogFancy()) {
               GL11.glFogi(34138, 34139);
            }

            if (Config.isFogFast()) {
               GL11.glFogi(34138, 34140);
            }
         }

         if (this.mc.theWorld.provider.doesXZShowFog((int)var3.posX, (int)var3.posZ)) {
            GlStateManager.setFogStart(var7 * 0.05F);
            GlStateManager.setFogEnd(var7);
         }
      }

      GlStateManager.enableColorMaterial();
      GlStateManager.enableFog();
      GlStateManager.colorMaterial(1028, 4608);
   }

   private FloatBuffer setFogColorBuffer(float var1, float var2, float var3) {
      if (Config.isShaders()) {
         Shaders.setFogColor(var1, var2, var3);
      }

      ((Buffer)this.fogColorBuffer).clear();
      this.fogColorBuffer.put(var1).put(var2).put(var3).put(1.0F);
      ((Buffer)this.fogColorBuffer).flip();
      return this.fogColorBuffer;
   }

   public MapItemRenderer getMapItemRenderer() {
      return this.theMapItemRenderer;
   }

   private void waitForServerThread() {
      if (!Config.isSmoothWorld() || !Config.isSingleProcessor()) {
         this.lastServerTime = 0L;
         this.lastServerTicks = 0;
      } else if (this.mc.isIntegratedServerRunning()) {
         IntegratedServer var1 = this.mc.getIntegratedServer();
         if (var1 != null) {
            boolean var2 = this.mc.isGamePaused();
            if (!var2 && !(this.mc.currentScreen instanceof GuiDownloadTerrain)) {
               if (this.serverWaitTime > 0) {
                  Lagometer.timerServer.start();
                  Config.sleep(this.serverWaitTime);
                  Lagometer.timerServer.end();
               }

               long var3 = System.nanoTime() / 1000000L;
               if (this.lastServerTime != 0L && this.lastServerTicks != 0) {
                  long var5 = var3 - this.lastServerTime;
                  if (var5 < 0L) {
                     this.lastServerTime = var3;
                     var5 = 0L;
                  }

                  if (var5 >= 50L) {
                     this.lastServerTime = var3;
                     int var7 = var1.getTickCounter();
                     int var8 = var7 - this.lastServerTicks;
                     if (var8 < 0) {
                        var8 = 0;
                     }

                     if (var8 < 1 && this.serverWaitTime < 100) {
                        this.serverWaitTime += 2;
                     }

                     if (var8 > 1 && this.serverWaitTime > 0) {
                        this.serverWaitTime--;
                     }

                     this.lastServerTicks = var7;
                  }
               } else {
                  this.lastServerTime = var3;
                  this.lastServerTicks = var1.getTickCounter();
               }
            } else {
               if (this.mc.currentScreen instanceof GuiDownloadTerrain) {
                  Config.sleep(20L);
               }

               this.lastServerTime = 0L;
               this.lastServerTicks = 0;
            }
         }
      }
   }

   private void frameInit() {
      GlErrors.frameStart();
      if (!this.initialized) {
         ReflectorResolver.resolve();
         TextureUtils.registerResourceListener();
         if (Config.getBitsOs() == 64 && Config.getBitsJre() == 32) {
            Config.setNotify64BitJava(true);
         }

         this.initialized = true;
      }

      Config.checkDisplayMode();
      WorldClient var1 = this.mc.theWorld;
      if (var1 != null) {
         if (Config.getNewRelease() != null) {
            String var2 = "HD_U".replace("HD_U", "HD Ultra").replace("L", "Light");
            String var3 = var2 + " " + Config.getNewRelease();
            ChatComponentText var4 = new ChatComponentText(I18n.format("of.message.newVersion", "§n" + var3 + "§r"));
            var4.setChatStyle(new ChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://optifine.net/downloads")));
            this.mc.ingameGUI.getChatGUI().printChatMessage(var4);
            Config.setNewRelease(null);
         }

         if (Config.isNotify64BitJava()) {
            Config.setNotify64BitJava(false);
            ChatComponentText var5 = new ChatComponentText(I18n.format("of.message.java64Bit"));
            this.mc.ingameGUI.getChatGUI().printChatMessage(var5);
         }
      }

      if (this.mc.currentScreen instanceof GuiMainMenu) {
         this.updateMainMenu((GuiMainMenu)this.mc.currentScreen);
      }

      if (this.updatedWorld != var1) {
         RandomEntities.worldChanged(this.updatedWorld, var1);
         Config.updateThreadPriorities();
         this.lastServerTime = 0L;
         this.lastServerTicks = 0;
         this.updatedWorld = var1;
      }

      if (!this.setFxaaShader(Shaders.configAntialiasingLevel)) {
         Shaders.configAntialiasingLevel = 0;
      }

      if (this.mc.currentScreen != null && this.mc.currentScreen.getClass() == GuiChat.class) {
         this.mc.displayGuiScreen(new GuiChatOF((GuiChat)this.mc.currentScreen));
      }
   }

   private void frameFinish() {
      if (this.mc.theWorld != null && Config.isShowGlErrors() && TimedEvent.isActive("CheckGlErrorFrameFinish", 10000L)) {
         int var1 = GlStateManager.glGetError();
         if (var1 != 0 && GlErrors.isEnabled(var1)) {
            String var2 = Config.getGlErrorString(var1);
            ChatComponentText var3 = new ChatComponentText(I18n.format("of.message.openglError", var1, var2));
            this.mc.ingameGUI.getChatGUI().printChatMessage(var3);
         }
      }
   }

   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   private void updateMainMenu(GuiMainMenu var1) {
      String var2;
      int var4;
      int var5;
      label31: {
         try {
            var2 = null;
            Calendar var3 = Calendar.getInstance();
            var3.setTime(new Date());
            var4 = var3.get(5);
            var5 = var3.get(2) + 1;
            if (var4 != 8) {
               break label31;
            }
         } catch (Throwable var7) {
            return;
         }

         if (var5 == 4) {
            var2 = "Happy birthday, OptiFine!";
         }
      }

      if (var4 == 14 && var5 == 8) {
         var2 = "Happy birthday, sp614x!";
      }

      if (var2 != null) {
         try {
            Reflector.setFieldValue(var1, Reflector.GuiMainMenu_splashText, var2);
         } catch (Throwable var6) {
         }
      }
   }

   public boolean setFxaaShader(int var1) {
      if (!OpenGlHelper.isFramebufferEnabled()) {
         return false;
      } else if (this.theShaderGroup != null && this.theShaderGroup != this.fxaaShaders[2] && this.theShaderGroup != this.fxaaShaders[4]) {
         return true;
      } else if (var1 != 2 && var1 != 4) {
         if (this.theShaderGroup != null) {
            this.theShaderGroup.deleteShaderGroup();
            this.theShaderGroup = null;
         }

         return true;
      } else if (this.theShaderGroup != null && this.theShaderGroup == this.fxaaShaders[var1]) {
         return true;
      } else if (this.mc.theWorld == null) {
         return true;
      } else {
         this.loadShader(new ResourceLocation("shaders/post/fxaa_of_" + var1 + "x.json"));
         this.fxaaShaders[var1] = this.theShaderGroup;
         return this.useShader;
      }
   }

   private void checkLoadVisibleChunks(Entity var1, float var2, ICamera var3, boolean var4) {
      if (this.loadVisibleChunks) {
         this.loadVisibleChunks = false;
         this.loadAllVisibleChunks(var1, var2, var3, var4);
         this.mc.ingameGUI.getChatGUI().deleteChatLine(201435902);
      }

      if (Keyboard.isKeyDown(61) && Keyboard.isKeyDown(38)) {
         if (this.mc.currentScreen != null) {
            return;
         }

         this.loadVisibleChunks = true;
         ChatComponentText var6 = new ChatComponentText(I18n.format("of.message.loadingVisibleChunks"));
         this.mc.ingameGUI.getChatGUI().printChatMessageWithOptionalDeletion(var6, 201435902);
      }
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   // CFNOTE: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void loadAllVisibleChunks(Entity var1, double var2, ICamera var4, boolean var5) {
      int var6 = this.mc.gameSettings.ofChunkUpdates;
      boolean var7 = this.mc.gameSettings.ofLazyChunkLoading;
      boolean var44 = false /* VF: Semaphore variable */;

      RenderGlobal var8;
      int var9;
      long var10;
      int var12;
      try {
         var44 = true;
         this.mc.gameSettings.ofChunkUpdates = 1000;
         this.mc.gameSettings.ofLazyChunkLoading = false;
         var8 = Config.getRenderGlobal();
         var9 = var8.getCountLoadedChunks();
         Config.dbg("Loading visible chunks");
         var10 = System.currentTimeMillis() + 5000L;
         var12 = 0;
         var44 = false;
      } finally {
         if (var44) {
            this.mc.gameSettings.ofChunkUpdates = var6;
            this.mc.gameSettings.ofLazyChunkLoading = var7;
         }
      }

      boolean var13;
      do {
         var13 = false;

         for (int var14 = 0; var14 < 100; var14++) {
            boolean var38 = false /* VF: Semaphore variable */;

            label279: {
               try {
                  var38 = true;
                  var8.displayListEntitiesDirty = true;
                  var8.setupTerrain(var1, var2, var4, this.frameCount++, var5);
                  if (var8.hasNoChunkUpdates()) {
                     var38 = false;
                     break label279;
                  }

                  var38 = false;
               } finally {
                  if (var38) {
                     this.mc.gameSettings.ofChunkUpdates = var6;
                     this.mc.gameSettings.ofLazyChunkLoading = var7;
                  }
               }

               var13 = true;
            }

            boolean var32 = false /* VF: Semaphore variable */;

            try {
               var32 = true;
               var12 += var8.getCountChunksToUpdate();

               while (!var8.hasNoChunkUpdates()) {
                  var8.updateChunks(System.nanoTime() + 1000000000L);
               }

               var12 -= var8.getCountChunksToUpdate();
               if (!var13) {
                  var32 = false;
                  break;
               }

               var32 = false;
            } finally {
               if (var32) {
                  this.mc.gameSettings.ofChunkUpdates = var6;
                  this.mc.gameSettings.ofLazyChunkLoading = var7;
               }
            }
         }

         boolean var26 = false /* VF: Semaphore variable */;

         try {
            var26 = true;
            if (var8.getCountLoadedChunks() != var9) {
               var13 = true;
               var9 = var8.getCountLoadedChunks();
            }

            if (System.currentTimeMillis() > var10) {
               Config.log("Chunks loaded: " + var12);
               var10 = System.currentTimeMillis() + 5000L;
               var26 = false;
            } else {
               var26 = false;
            }
         } finally {
            if (var26) {
               this.mc.gameSettings.ofChunkUpdates = var6;
               this.mc.gameSettings.ofLazyChunkLoading = var7;
            }
         }
      } while (var13);

      try {
         Config.log("Chunks loaded: " + var12);
         Config.log("Finished loading visible chunks");
         RenderChunk.renderChunksUpdated = 0;
      } finally {
         this.mc.gameSettings.ofChunkUpdates = var6;
         this.mc.gameSettings.ofLazyChunkLoading = var7;
      }
   }
}
