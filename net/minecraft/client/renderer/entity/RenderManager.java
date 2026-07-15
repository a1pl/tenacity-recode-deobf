package net.minecraft.client.renderer.entity;

import a.modules.impl.render.C31;
import a.core.util.C42;
import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.model.ModelChicken;
import net.minecraft.client.model.ModelCow;
import net.minecraft.client.model.ModelHorse;
import net.minecraft.client.model.ModelOcelot;
import net.minecraft.client.model.ModelPig;
import net.minecraft.client.model.ModelRabbit;
import net.minecraft.client.model.ModelSheep2;
import net.minecraft.client.model.ModelSlime;
import net.minecraft.client.model.ModelSquid;
import net.minecraft.client.model.ModelWolf;
import net.minecraft.client.model.ModelZombie;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.tileentity.RenderEnderCrystal;
import net.minecraft.client.renderer.tileentity.RenderItemFrame;
import net.minecraft.client.renderer.tileentity.RenderWitherSkull;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityMinecartMobSpawner;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityMinecartTNT;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityGiantZombie;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.optifine.player.PlayerItemsLayer;
import net.optifine.shaders.Shaders;

public class RenderManager {
   private Map<Class, Render> entityRenderMap = Maps.newHashMap();
   private Map<String, RenderPlayer> skinMap = Maps.newHashMap();
   private RenderPlayer playerRenderer;
   private IFontRenderer textRenderer;
   public double renderPosX;
   public double renderPosY;
   public double renderPosZ;
   public TextureManager renderEngine;
   public World worldObj;
   public Entity livingPlayer;
   public Entity pointedEntity;
   public float playerViewY;
   public float playerViewX;
   public GameSettings options;
   public double viewerPosX;
   public double viewerPosY;
   public double viewerPosZ;
   private boolean renderOutlines = false;
   private boolean renderShadow = true;
   private boolean debugBoundingBox = false;
   public Render renderRender = null;

   public RenderManager(TextureManager var1, RenderItem var2) {
      this.renderEngine = var1;
      this.entityRenderMap.put(EntityCaveSpider.class, new RenderCaveSpider(this));
      this.entityRenderMap.put(EntitySpider.class, new RenderSpider(this));
      this.entityRenderMap.put(EntityPig.class, new RenderPig(this, new ModelPig(), 0.7F));
      this.entityRenderMap.put(EntitySheep.class, new RenderSheep(this, new ModelSheep2(), 0.7F));
      this.entityRenderMap.put(EntityCow.class, new RenderCow(this, new ModelCow(), 0.7F));
      this.entityRenderMap.put(EntityMooshroom.class, new RenderMooshroom(this, new ModelCow(), 0.7F));
      this.entityRenderMap.put(EntityWolf.class, new RenderWolf(this, new ModelWolf(), 0.5F));
      this.entityRenderMap.put(EntityChicken.class, new RenderChicken(this, new ModelChicken(), 0.3F));
      this.entityRenderMap.put(EntityOcelot.class, new RenderOcelot(this, new ModelOcelot(), 0.4F));
      this.entityRenderMap.put(EntityRabbit.class, new RenderRabbit(this, new ModelRabbit(), 0.3F));
      this.entityRenderMap.put(EntitySilverfish.class, new RenderSilverfish(this));
      this.entityRenderMap.put(EntityEndermite.class, new RenderEndermite(this));
      this.entityRenderMap.put(EntityCreeper.class, new RenderCreeper(this));
      this.entityRenderMap.put(EntityEnderman.class, new RenderEnderman(this));
      this.entityRenderMap.put(EntitySnowman.class, new RenderSnowMan(this));
      this.entityRenderMap.put(EntitySkeleton.class, new RenderSkeleton(this));
      this.entityRenderMap.put(EntityWitch.class, new RenderWitch(this));
      this.entityRenderMap.put(EntityBlaze.class, new RenderBlaze(this));
      this.entityRenderMap.put(EntityPigZombie.class, new RenderPigZombie(this));
      this.entityRenderMap.put(EntityZombie.class, new RenderZombie(this));
      this.entityRenderMap.put(EntitySlime.class, new RenderSlime(this, new ModelSlime(16), 0.25F));
      this.entityRenderMap.put(EntityMagmaCube.class, new RenderMagmaCube(this));
      this.entityRenderMap.put(EntityGiantZombie.class, new RenderGiantZombie(this, new ModelZombie(), 0.5F, 6.0F));
      this.entityRenderMap.put(EntityGhast.class, new RenderGhast(this));
      this.entityRenderMap.put(EntitySquid.class, new RenderSquid(this, new ModelSquid(), 0.7F));
      this.entityRenderMap.put(EntityVillager.class, new RenderVillager(this));
      this.entityRenderMap.put(EntityIronGolem.class, new RenderIronGolem(this));
      this.entityRenderMap.put(EntityBat.class, new RenderBat(this));
      this.entityRenderMap.put(EntityGuardian.class, new RenderGuardian(this));
      this.entityRenderMap.put(EntityDragon.class, new RenderDragon(this));
      this.entityRenderMap.put(EntityEnderCrystal.class, new RenderEnderCrystal(this));
      this.entityRenderMap.put(EntityWither.class, new RenderWither(this));
      this.entityRenderMap.put(Entity.class, new RenderEntity(this));
      this.entityRenderMap.put(EntityPainting.class, new RenderPainting(this));
      this.entityRenderMap.put(EntityItemFrame.class, new RenderItemFrame(this, var2));
      this.entityRenderMap.put(EntityLeashKnot.class, new RenderLeashKnot(this));
      this.entityRenderMap.put(EntityArrow.class, new RenderArrow(this));
      this.entityRenderMap.put(EntitySnowball.class, new RenderSnowball(this, Items.snowball, var2));
      this.entityRenderMap.put(EntityEnderPearl.class, new RenderSnowball(this, Items.ender_pearl, var2));
      this.entityRenderMap.put(EntityEnderEye.class, new RenderSnowball(this, Items.ender_eye, var2));
      this.entityRenderMap.put(EntityEgg.class, new RenderSnowball(this, Items.egg, var2));
      this.entityRenderMap.put(EntityPotion.class, new RenderPotion(this, var2));
      this.entityRenderMap.put(EntityExpBottle.class, new RenderSnowball(this, Items.experience_bottle, var2));
      this.entityRenderMap.put(EntityFireworkRocket.class, new RenderSnowball(this, Items.fireworks, var2));
      this.entityRenderMap.put(EntityLargeFireball.class, new RenderFireball(this, 2.0F));
      this.entityRenderMap.put(EntitySmallFireball.class, new RenderFireball(this, 0.5F));
      this.entityRenderMap.put(EntityWitherSkull.class, new RenderWitherSkull(this));
      this.entityRenderMap.put(EntityItem.class, new RenderEntityItem(this, var2));
      this.entityRenderMap.put(EntityXPOrb.class, new RenderXPOrb(this));
      this.entityRenderMap.put(EntityTNTPrimed.class, new RenderTNTPrimed(this));
      this.entityRenderMap.put(EntityFallingBlock.class, new RenderFallingBlock(this));
      this.entityRenderMap.put(EntityArmorStand.class, new ArmorStandRenderer(this));
      this.entityRenderMap.put(EntityMinecartTNT.class, new RenderTntMinecart(this));
      this.entityRenderMap.put(EntityMinecartMobSpawner.class, new RenderMinecartMobSpawner(this));
      this.entityRenderMap.put(EntityMinecart.class, new RenderMinecart(this));
      this.entityRenderMap.put(EntityBoat.class, new RenderBoat(this));
      this.entityRenderMap.put(EntityFishHook.class, new RenderFish(this));
      this.entityRenderMap.put(EntityHorse.class, new RenderHorse(this, new ModelHorse(), 0.75F));
      this.entityRenderMap.put(EntityLightningBolt.class, new RenderLightningBolt(this));
      this.playerRenderer = new RenderPlayer(this);
      this.skinMap.put("default", this.playerRenderer);
      this.skinMap.put("slim", new RenderPlayer(this, true));
      PlayerItemsLayer.register(this.skinMap);
   }

   public void setRenderPosition(double var1, double var3, double var5) {
      this.renderPosX = var1;
      this.renderPosY = var3;
      this.renderPosZ = var5;
   }

   public <T extends Entity> Render<T> getEntityClassRenderObject(Class<? extends Entity> var1) {
      Render var2 = this.entityRenderMap.get(var1);
      if (var2 == null && var1 != Entity.class) {
         var2 = this.getEntityClassRenderObject(var1.getSuperclass());
         this.entityRenderMap.put(var1, var2);
      }

      return var2;
   }

   public <T extends Entity> Render<T> getEntityRenderObject(Entity var1) {
      if (var1 instanceof AbstractClientPlayer) {
         String var2 = ((AbstractClientPlayer)var1).getSkinType();
         RenderPlayer var3 = this.skinMap.get(var2);
         return var3 != null ? var3 : this.playerRenderer;
      } else {
         return this.getEntityClassRenderObject((Class<? extends Entity>)var1.getClass());
      }
   }

   public void cacheActiveRenderInfo(World var1, IFontRenderer var2, Entity var3, Entity var4, GameSettings var5, float var6) {
      this.worldObj = var1;
      this.options = var5;
      this.livingPlayer = var3;
      this.pointedEntity = var4;
      this.textRenderer = var2;
      if (var3 instanceof EntityLivingBase && ((EntityLivingBase)var3).isPlayerSleeping()) {
         IBlockState var7 = var1.getBlockState(new BlockPos(var3));
         Block var8 = var7.getBlock();
         if (var8 == Blocks.bed) {
            int var9 = var7.getValue(BlockBed.FACING).getHorizontalIndex();
            this.playerViewY = var9 * 90 + 180;
            this.playerViewX = 0.0F;
         }
      } else {
         this.playerViewY = var3.prevRotationYaw + (var3.rotationYaw - var3.prevRotationYaw) * var6;
         this.playerViewX = var3.prevRotationPitch + (var3.rotationPitch - var3.prevRotationPitch) * var6;
      }

      if (var5.thirdPersonView == 2) {
         this.playerViewY += 180.0F;
      }

      this.viewerPosX = var3.lastTickPosX + (var3.posX - var3.lastTickPosX) * var6;
      this.viewerPosY = var3.lastTickPosY + (var3.posY - var3.lastTickPosY) * var6;
      this.viewerPosZ = var3.lastTickPosZ + (var3.posZ - var3.lastTickPosZ) * var6;
   }

   public void setPlayerViewY(float var1) {
      this.playerViewY = var1;
   }

   public boolean isRenderShadow() {
      return this.renderShadow;
   }

   public void setRenderShadow(boolean var1) {
      this.renderShadow = var1;
   }

   public void setDebugBoundingBox(boolean var1) {
      this.debugBoundingBox = var1;
   }

   public boolean isDebugBoundingBox() {
      return this.debugBoundingBox;
   }

   public boolean renderEntitySimple(Entity var1, float var2) {
      return this.renderEntityStatic(var1, var2, false);
   }

   public boolean shouldRender(Entity var1, ICamera var2, double var3, double var5, double var7) {
      Render var9 = this.getEntityRenderObject(var1);
      return var9 != null && var9.shouldRender(var1, var2, var3, var5, var7);
   }

   public void renderEntityStaticNoShadow(Entity var1, float var2, boolean var3) {
      if (var1.ticksExisted == 0) {
         var1.lastTickPosX = var1.posX;
         var1.lastTickPosY = var1.posY;
         var1.lastTickPosZ = var1.posZ;
      }

      double var4 = C42.interpolate(var1.lastTickPosX, var1.posX, var2);
      double var6 = C42.interpolate(var1.lastTickPosY, var1.posY, var2);
      double var8 = C42.interpolate(var1.lastTickPosZ, var1.posZ, var2);
      float var10 = C42.interpolateFloat(var1.prevRotationYaw, var1.rotationYaw, var2);
      int var11 = var1.getBrightnessForRender(var2);
      int var12 = var11 % 65536;
      int var13 = var11 / 65536;
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var12 / 1.0F, var13 / 1.0F);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.doRenderEntityNoShadow(var1, var4 - this.renderPosX, var6 - this.renderPosY, var8 - this.renderPosZ, var10, var2, var3);
   }

   public boolean renderEntityStatic(Entity var1, float var2, boolean var3) {
      if (var1.ticksExisted == 0) {
         var1.lastTickPosX = var1.posX;
         var1.lastTickPosY = var1.posY;
         var1.lastTickPosZ = var1.posZ;
      }

      float var4 = 0.0F;
      float var5 = 0.0F;
      float var6 = 0.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;
      float var9 = 0.0F;
      float var10 = 0.0F;
      float var11 = 0.0F;
      boolean var12 = var1 instanceof EntityPlayerSP && C31.isRotated(3);
      if (var12) {
         EntityPlayerSP var13 = (EntityPlayerSP)var1;
         float var14 = C31.getVisualRenderYawOffset(var2);
         float var15 = C31.getVisualRotationYawHead(var2);
         float var16 = C31.getVisualRotationPitch(var2);
         var4 = var13.prevRenderYawOffset;
         var5 = var13.renderYawOffset;
         var6 = var13.prevRotationYawHead;
         var7 = var13.rotationYawHead;
         var8 = var13.prevRotationPitch;
         var9 = var13.rotationPitch;
         var10 = var13.prevRotationPitchHead;
         var11 = var13.rotationPitchHead;
         var13.prevRenderYawOffset = var14;
         var13.renderYawOffset = var14;
         var13.prevRotationYawHead = var15;
         var13.rotationYawHead = var15;
         var13.prevRotationPitch = var16;
         var13.rotationPitch = var16;
         var13.prevRotationPitchHead = var16;
         var13.rotationPitchHead = var16;
      }

      double var25 = var1.lastTickPosX + (var1.posX - var1.lastTickPosX) * var2;
      double var26 = var1.lastTickPosY + (var1.posY - var1.lastTickPosY) * var2;
      double var17 = var1.lastTickPosZ + (var1.posZ - var1.lastTickPosZ) * var2;
      float var19 = var1.prevRotationYaw + (var1.rotationYaw - var1.prevRotationYaw) * var2;
      int var20 = var1.getBrightnessForRender(var2);
      if (var1.isBurning()) {
         var20 = 15728880;
      }

      int var21 = var20 % 65536;
      int var22 = var20 / 65536;
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var21 / 1.0F, var22 / 1.0F);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      boolean var23 = this.doRenderEntity(var1, var25 - this.renderPosX, var26 - this.renderPosY, var17 - this.renderPosZ, var19, var2, var3);
      if (var12) {
         EntityPlayerSP var24 = (EntityPlayerSP)var1;
         var24.prevRenderYawOffset = var4;
         var24.renderYawOffset = var5;
         var24.prevRotationYawHead = var6;
         var24.rotationYawHead = var7;
         var24.prevRotationPitch = var8;
         var24.rotationPitch = var9;
         var24.prevRotationPitchHead = var10;
         var24.rotationPitchHead = var11;
      }

      return var23;
   }

   public void renderWitherSkull(Entity var1, float var2) {
      double var3 = var1.lastTickPosX + (var1.posX - var1.lastTickPosX) * var2;
      double var5 = var1.lastTickPosY + (var1.posY - var1.lastTickPosY) * var2;
      double var7 = var1.lastTickPosZ + (var1.posZ - var1.lastTickPosZ) * var2;
      Render var9 = this.getEntityRenderObject(var1);
      if (var9 != null && this.renderEngine != null) {
         int var10 = var1.getBrightnessForRender(var2);
         int var11 = var10 % 65536;
         int var12 = var10 / 65536;
         OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var11 / 1.0F, var12 / 1.0F);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         var9.renderName(var1, var3 - this.renderPosX, var5 - this.renderPosY, var7 - this.renderPosZ);
      }
   }

   public boolean renderEntityWithPosYaw(Entity var1, double var2, double var4, double var6, float var8, float var9) {
      return this.doRenderEntity(var1, var2, var4, var6, var8, var9, false);
   }

   public boolean doRenderEntityNoShadow(Entity param1, double param2, double param4, double param6, float param8, float param9, boolean param10) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aconst_null
         // Corpseflower: 1: astore 11
         // Corpseflower: targets: block_2
      // Corpseflower: block_2:
         // Corpseflower: 3: aload 0
         // Corpseflower: 4: aload 1
         // Corpseflower: 5: invokevirtual net/minecraft/client/renderer/entity/RenderManager.getEntityRenderObject (Lnet/minecraft/entity/Entity;)Lnet/minecraft/client/renderer/entity/Render;
         // Corpseflower: 8: astore 11
         // Corpseflower: a: aload 11
         // Corpseflower: c: ifnull 9c
         // Corpseflower: targets: block_17, block_3, exception -> block_29
      // Corpseflower: block_3:
         // Corpseflower: 0f: aload 0
         // Corpseflower: 10: getfield net/minecraft/client/renderer/entity/RenderManager.renderEngine Lnet/minecraft/client/renderer/texture/TextureManager;
         // Corpseflower: 13: ifnull 9c
         // Corpseflower: targets: block_17, block_4, exception -> block_29
      // Corpseflower: block_4:
         // Corpseflower: 16: aload 11
         // Corpseflower: 18: instanceof net/minecraft/client/renderer/entity/RendererLivingEntity
         // Corpseflower: 1b: ifeq 2a
         // Corpseflower: targets: block_6, block_5
      // Corpseflower: block_5:
         // Corpseflower: 1e: aload 11
         // Corpseflower: 20: checkcast net/minecraft/client/renderer/entity/RendererLivingEntity
         // Corpseflower: 23: aload 0
         // Corpseflower: 24: getfield net/minecraft/client/renderer/entity/RenderManager.renderOutlines Z
         // Corpseflower: 27: invokevirtual net/minecraft/client/renderer/entity/RendererLivingEntity.setRenderOutlines (Z)V
         // Corpseflower: targets: block_6, exception -> block_28, exception -> block_31
      // Corpseflower: block_6:
         // Corpseflower: 2a: invokestatic net/optifine/entity/model/CustomEntityModels.isActive ()Z
         // Corpseflower: 2d: ifeq 36
         // Corpseflower: targets: block_8, block_7, exception -> block_24, exception -> block_27
      // Corpseflower: block_7:
         // Corpseflower: 30: aload 0
         // Corpseflower: 31: aload 11
         // Corpseflower: 33: putfield net/minecraft/client/renderer/entity/RenderManager.renderRender Lnet/minecraft/client/renderer/entity/Render;
         // Corpseflower: targets: block_8, exception -> block_24, exception -> block_27
      // Corpseflower: block_8:
         // Corpseflower: 36: aload 11
         // Corpseflower: 38: bipush 0
         // Corpseflower: 39: putfield net/minecraft/client/renderer/entity/Render.shouldRenderNameTags Z
         // Corpseflower: 3c: aload 11
         // Corpseflower: 3e: aload 1
         // Corpseflower: 3f: dload 2
         // Corpseflower: 40: dload 4
         // Corpseflower: 42: dload 6
         // Corpseflower: 44: fload 8
         // Corpseflower: 46: fload 9
         // Corpseflower: 48: invokevirtual net/minecraft/client/renderer/entity/Render.doRender (Lnet/minecraft/entity/Entity;DDDFF)V
         // Corpseflower: 4b: aload 11
         // Corpseflower: 4d: bipush 1
         // Corpseflower: 4e: putfield net/minecraft/client/renderer/entity/Render.shouldRenderNameTags Z
         // Corpseflower: targets: block_11, exception -> block_24, exception -> block_27
      // Corpseflower: block_11:
         // Corpseflower: 66: aload 0
         // Corpseflower: 67: getfield net/minecraft/client/renderer/entity/RenderManager.debugBoundingBox Z
         // Corpseflower: 6a: ifeq a5
         // Corpseflower: targets: block_20, block_12, exception -> block_27
      // Corpseflower: block_12:
         // Corpseflower: 6d: aload 1
         // Corpseflower: 6e: invokevirtual net/minecraft/entity/Entity.isInvisible ()Z
         // Corpseflower: 71: ifne a5
         // Corpseflower: targets: block_20, block_13, exception -> block_27
      // Corpseflower: block_13:
         // Corpseflower: 74: iload 10
         // Corpseflower: 76: ifne a5
         // Corpseflower: targets: block_20, block_14
      // Corpseflower: block_14:
         // Corpseflower: 79: aload 0
         // Corpseflower: 7a: aload 1
         // Corpseflower: 7b: dload 2
         // Corpseflower: 7c: dload 4
         // Corpseflower: 7e: dload 6
         // Corpseflower: 80: fload 8
         // Corpseflower: 82: fload 9
         // Corpseflower: 84: invokespecial net/minecraft/client/renderer/entity/RenderManager.renderDebugBoundingBox (Lnet/minecraft/entity/Entity;DDDFF)V
         // Corpseflower: targets: block_20, exception -> block_25, exception -> block_30
      // Corpseflower: block_17:
         // Corpseflower: 9c: aload 0
         // Corpseflower: 9d: getfield net/minecraft/client/renderer/entity/RenderManager.renderEngine Lnet/minecraft/client/renderer/texture/TextureManager;
         // Corpseflower: a0: ifnull a5
         // Corpseflower: targets: block_20, block_18, exception -> block_29
      // Corpseflower: block_18:
         // Corpseflower: a3: bipush 0
         // Corpseflower: a4: ireturn
         // Corpseflower: targets: exit
      // Corpseflower: block_20:
         // Corpseflower: a5: bipush 1
         // Corpseflower: a6: ireturn
         // Corpseflower: targets: exit
      // Corpseflower: block_24:
         // Corpseflower: 54: astore 12
         // Corpseflower: 56: new net/minecraft/util/ReportedException
         // Corpseflower: 59: dup
         // Corpseflower: 5a: aload 12
         // Corpseflower: 5c: ldc_w "Rendering entity in world"
         // Corpseflower: 5f: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 62: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 65: athrow
         // Corpseflower: targets: exit, exception -> block_27
      // Corpseflower: block_25:
         // Corpseflower: 8a: astore 12
         // Corpseflower: 8c: new net/minecraft/util/ReportedException
         // Corpseflower: 8f: dup
         // Corpseflower: 90: aload 12
         // Corpseflower: 92: ldc_w "Rendering entity hitbox in world"
         // Corpseflower: 95: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 98: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 9b: athrow
         // Corpseflower: targets: exit, exception -> block_30
      // Corpseflower: block_27:
         // Corpseflower: 0a7: astore 12
         // Corpseflower: 0a9: aload 12
         // Corpseflower: 0ab: ldc_w "Rendering entity in world"
         // Corpseflower: 0ae: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0b1: astore 13
         // Corpseflower: 0b3: aload 13
         // Corpseflower: 0b5: ldc_w "Entity being rendered"
         // Corpseflower: 0b8: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0bb: astore 14
         // Corpseflower: 0bd: aload 1
         // Corpseflower: 0be: aload 14
         // Corpseflower: 0c0: invokevirtual net/minecraft/entity/Entity.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0c3: aload 13
         // Corpseflower: 0c5: ldc_w "Renderer details"
         // Corpseflower: 0c8: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0cb: astore 15
         // Corpseflower: 0cd: aload 15
         // Corpseflower: 0cf: ldc_w "Assigned renderer"
         // Corpseflower: 0d2: aload 11
         // Corpseflower: 0d4: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0d7: aload 15
         // Corpseflower: 0d9: ldc_w "Location"
         // Corpseflower: 0dc: dload 2
         // Corpseflower: 0dd: dload 4
         // Corpseflower: 0df: dload 6
         // Corpseflower: 0e1: invokestatic net/minecraft/crash/CrashReportCategory.getCoordinateInfo (DDD)Ljava/lang/String;
         // Corpseflower: 0e4: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0e7: aload 15
         // Corpseflower: 0e9: ldc_w "Rotation"
         // Corpseflower: 0ec: fload 8
         // Corpseflower: 0ee: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0f1: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0f4: aload 15
         // Corpseflower: 0f6: ldc_w "Delta"
         // Corpseflower: 0f9: fload 9
         // Corpseflower: 0fb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0fe: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 101: new net/minecraft/util/ReportedException
         // Corpseflower: 104: dup
         // Corpseflower: 105: aload 13
         // Corpseflower: 107: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 10a: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_28:
         // Corpseflower: 0: astore 12
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 12
         // Corpseflower: 0: ldc_w "Rendering entity in world"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_27
      // Corpseflower: block_29:
         // Corpseflower: 0: astore 12
         // Corpseflower: 0: aload 12
         // Corpseflower: 0: ldc_w "Rendering entity in world"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Entity being rendered"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 14
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: aload 14
         // Corpseflower: 0: invokevirtual net/minecraft/entity/Entity.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Renderer details"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 15
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Assigned renderer"
         // Corpseflower: 0: aload 11
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Location"
         // Corpseflower: 0: dload 2
         // Corpseflower: 0: dload 4
         // Corpseflower: 0: dload 6
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReportCategory.getCoordinateInfo (DDD)Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Rotation"
         // Corpseflower: 0: fload 8
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Delta"
         // Corpseflower: 0: fload 9
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_30:
         // Corpseflower: 0: astore 12
         // Corpseflower: 0: aload 12
         // Corpseflower: 0: ldc_w "Rendering entity in world"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Entity being rendered"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 14
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: aload 14
         // Corpseflower: 0: invokevirtual net/minecraft/entity/Entity.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Renderer details"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 15
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Assigned renderer"
         // Corpseflower: 0: aload 11
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Location"
         // Corpseflower: 0: dload 2
         // Corpseflower: 0: dload 4
         // Corpseflower: 0: dload 6
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReportCategory.getCoordinateInfo (DDD)Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Rotation"
         // Corpseflower: 0: fload 8
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Delta"
         // Corpseflower: 0: fload 9
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_31:
         // Corpseflower: 0: astore 12
         // Corpseflower: 0: aload 12
         // Corpseflower: 0: ldc_w "Rendering entity in world"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Entity being rendered"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 14
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: aload 14
         // Corpseflower: 0: invokevirtual net/minecraft/entity/Entity.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Renderer details"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 15
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Assigned renderer"
         // Corpseflower: 0: aload 11
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Location"
         // Corpseflower: 0: dload 2
         // Corpseflower: 0: dload 4
         // Corpseflower: 0: dload 6
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReportCategory.getCoordinateInfo (DDD)Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Rotation"
         // Corpseflower: 0: fload 8
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Delta"
         // Corpseflower: 0: fload 9
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public boolean doRenderEntity(Entity param1, double param2, double param4, double param6, float param8, float param9, boolean param10) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aconst_null
         // Corpseflower: 1: astore 11
         // Corpseflower: targets: block_2
      // Corpseflower: block_2:
         // Corpseflower: 3: aload 0
         // Corpseflower: 4: aload 1
         // Corpseflower: 5: invokevirtual net/minecraft/client/renderer/entity/RenderManager.getEntityRenderObject (Lnet/minecraft/entity/Entity;)Lnet/minecraft/client/renderer/entity/Render;
         // Corpseflower: 8: astore 11
         // Corpseflower: a: aload 11
         // Corpseflower: c: ifnull c1
         // Corpseflower: targets: block_22, block_3, exception -> block_39
      // Corpseflower: block_3:
         // Corpseflower: 0f: aload 0
         // Corpseflower: 10: getfield net/minecraft/client/renderer/entity/RenderManager.renderEngine Lnet/minecraft/client/renderer/texture/TextureManager;
         // Corpseflower: 13: ifnull c1
         // Corpseflower: targets: block_22, block_4, exception -> block_39
      // Corpseflower: block_4:
         // Corpseflower: 16: aload 11
         // Corpseflower: 18: instanceof net/minecraft/client/renderer/entity/RendererLivingEntity
         // Corpseflower: 1b: ifeq 2a
         // Corpseflower: targets: block_6, block_5
      // Corpseflower: block_5:
         // Corpseflower: 1e: aload 11
         // Corpseflower: 20: checkcast net/minecraft/client/renderer/entity/RendererLivingEntity
         // Corpseflower: 23: aload 0
         // Corpseflower: 24: getfield net/minecraft/client/renderer/entity/RenderManager.renderOutlines Z
         // Corpseflower: 27: invokevirtual net/minecraft/client/renderer/entity/RendererLivingEntity.setRenderOutlines (Z)V
         // Corpseflower: targets: block_6, exception -> block_34, exception -> block_36
      // Corpseflower: block_6:
         // Corpseflower: 2a: invokestatic net/optifine/entity/model/CustomEntityModels.isActive ()Z
         // Corpseflower: 2d: ifeq 36
         // Corpseflower: targets: block_8, block_7, exception -> block_29, exception -> block_37
      // Corpseflower: block_7:
         // Corpseflower: 30: aload 0
         // Corpseflower: 31: aload 11
         // Corpseflower: 33: putfield net/minecraft/client/renderer/entity/RenderManager.renderRender Lnet/minecraft/client/renderer/entity/Render;
         // Corpseflower: targets: block_8, exception -> block_29, exception -> block_37
      // Corpseflower: block_8:
         // Corpseflower: 36: aload 11
         // Corpseflower: 38: aload 1
         // Corpseflower: 39: dload 2
         // Corpseflower: 3a: dload 4
         // Corpseflower: 3c: dload 6
         // Corpseflower: 3e: fload 8
         // Corpseflower: 40: fload 9
         // Corpseflower: 42: invokevirtual net/minecraft/client/renderer/entity/Render.doRender (Lnet/minecraft/entity/Entity;DDDFF)V
         // Corpseflower: targets: block_11, exception -> block_29, exception -> block_37
      // Corpseflower: block_11:
         // Corpseflower: 5a: aload 0
         // Corpseflower: 5b: getfield net/minecraft/client/renderer/entity/RenderManager.renderOutlines Z
         // Corpseflower: 5e: ifne 76
         // Corpseflower: targets: block_16, block_12, exception -> block_30, exception -> block_37
      // Corpseflower: block_12:
         // Corpseflower: 61: getstatic a/C0.renderLayers Z
         // Corpseflower: 64: ifeq 76
         // Corpseflower: targets: block_16, block_13
      // Corpseflower: block_13:
         // Corpseflower: 67: aload 11
         // Corpseflower: 69: aload 1
         // Corpseflower: 6a: dload 2
         // Corpseflower: 6b: dload 4
         // Corpseflower: 6d: dload 6
         // Corpseflower: 6f: fload 8
         // Corpseflower: 71: fload 9
         // Corpseflower: 73: invokevirtual net/minecraft/client/renderer/entity/Render.doRenderShadowAndFire (Lnet/minecraft/entity/Entity;DDDFF)V
         // Corpseflower: targets: block_16, exception -> block_35, exception -> block_38
      // Corpseflower: block_16:
         // Corpseflower: 8b: aload 0
         // Corpseflower: 8c: getfield net/minecraft/client/renderer/entity/RenderManager.debugBoundingBox Z
         // Corpseflower: 8f: ifeq ca
         // Corpseflower: targets: block_25, block_17, exception -> block_40
      // Corpseflower: block_17:
         // Corpseflower: 92: aload 1
         // Corpseflower: 93: invokevirtual net/minecraft/entity/Entity.isInvisible ()Z
         // Corpseflower: 96: ifne ca
         // Corpseflower: targets: block_25, block_18, exception -> block_40
      // Corpseflower: block_18:
         // Corpseflower: 99: iload 10
         // Corpseflower: 9b: ifne ca
         // Corpseflower: targets: block_25, block_19
      // Corpseflower: block_19:
         // Corpseflower: 9e: aload 0
         // Corpseflower: 9f: aload 1
         // Corpseflower: a0: dload 2
         // Corpseflower: a1: dload 4
         // Corpseflower: a3: dload 6
         // Corpseflower: a5: fload 8
         // Corpseflower: a7: fload 9
         // Corpseflower: a9: invokespecial net/minecraft/client/renderer/entity/RenderManager.renderDebugBoundingBox (Lnet/minecraft/entity/Entity;DDDFF)V
         // Corpseflower: targets: block_25, exception -> block_31, exception -> block_33
      // Corpseflower: block_22:
         // Corpseflower: c1: aload 0
         // Corpseflower: c2: getfield net/minecraft/client/renderer/entity/RenderManager.renderEngine Lnet/minecraft/client/renderer/texture/TextureManager;
         // Corpseflower: c5: ifnull ca
         // Corpseflower: targets: block_25, block_23, exception -> block_39
      // Corpseflower: block_23:
         // Corpseflower: c8: bipush 0
         // Corpseflower: c9: ireturn
         // Corpseflower: targets: exit
      // Corpseflower: block_25:
         // Corpseflower: ca: bipush 1
         // Corpseflower: cb: ireturn
         // Corpseflower: targets: exit
      // Corpseflower: block_29:
         // Corpseflower: 48: astore 12
         // Corpseflower: 4a: new net/minecraft/util/ReportedException
         // Corpseflower: 4d: dup
         // Corpseflower: 4e: aload 12
         // Corpseflower: 50: ldc_w "Rendering entity in world"
         // Corpseflower: 53: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 56: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 59: athrow
         // Corpseflower: targets: exit, exception -> block_33
      // Corpseflower: block_30:
         // Corpseflower: 79: astore 12
         // Corpseflower: 7b: new net/minecraft/util/ReportedException
         // Corpseflower: 7e: dup
         // Corpseflower: 7f: aload 12
         // Corpseflower: 81: ldc_w "Post-rendering entity in world"
         // Corpseflower: 84: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 87: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 8a: athrow
         // Corpseflower: targets: exit, exception -> block_37
      // Corpseflower: block_31:
         // Corpseflower: af: astore 12
         // Corpseflower: b1: new net/minecraft/util/ReportedException
         // Corpseflower: b4: dup
         // Corpseflower: b5: aload 12
         // Corpseflower: b7: ldc_w "Rendering entity hitbox in world"
         // Corpseflower: ba: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: bd: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: c0: athrow
         // Corpseflower: targets: exit, exception -> block_33
      // Corpseflower: block_33:
         // Corpseflower: 0cc: astore 12
         // Corpseflower: 0ce: aload 12
         // Corpseflower: 0d0: ldc_w "Rendering entity in world"
         // Corpseflower: 0d3: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0d6: astore 13
         // Corpseflower: 0d8: aload 13
         // Corpseflower: 0da: ldc_w "Entity being rendered"
         // Corpseflower: 0dd: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0e0: astore 14
         // Corpseflower: 0e2: aload 1
         // Corpseflower: 0e3: aload 14
         // Corpseflower: 0e5: invokevirtual net/minecraft/entity/Entity.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0e8: aload 13
         // Corpseflower: 0ea: ldc_w "Renderer details"
         // Corpseflower: 0ed: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0f0: astore 15
         // Corpseflower: 0f2: aload 15
         // Corpseflower: 0f4: ldc_w "Assigned renderer"
         // Corpseflower: 0f7: aload 11
         // Corpseflower: 0f9: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0fc: aload 15
         // Corpseflower: 0fe: ldc_w "Location"
         // Corpseflower: 101: dload 2
         // Corpseflower: 102: dload 4
         // Corpseflower: 104: dload 6
         // Corpseflower: 106: invokestatic net/minecraft/crash/CrashReportCategory.getCoordinateInfo (DDD)Ljava/lang/String;
         // Corpseflower: 109: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 10c: aload 15
         // Corpseflower: 10e: ldc_w "Rotation"
         // Corpseflower: 111: fload 8
         // Corpseflower: 113: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 116: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 119: aload 15
         // Corpseflower: 11b: ldc_w "Delta"
         // Corpseflower: 11e: fload 9
         // Corpseflower: 120: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 123: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 126: new net/minecraft/util/ReportedException
         // Corpseflower: 129: dup
         // Corpseflower: 12a: aload 13
         // Corpseflower: 12c: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 12f: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_34:
         // Corpseflower: 0: astore 12
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 12
         // Corpseflower: 0: ldc_w "Rendering entity in world"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_33
      // Corpseflower: block_35:
         // Corpseflower: 0: astore 12
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 12
         // Corpseflower: 0: ldc_w "Post-rendering entity in world"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit, exception -> block_33
      // Corpseflower: block_36:
         // Corpseflower: 0: astore 12
         // Corpseflower: 0: aload 12
         // Corpseflower: 0: ldc_w "Rendering entity in world"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Entity being rendered"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 14
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: aload 14
         // Corpseflower: 0: invokevirtual net/minecraft/entity/Entity.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Renderer details"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 15
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Assigned renderer"
         // Corpseflower: 0: aload 11
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Location"
         // Corpseflower: 0: dload 2
         // Corpseflower: 0: dload 4
         // Corpseflower: 0: dload 6
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReportCategory.getCoordinateInfo (DDD)Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Rotation"
         // Corpseflower: 0: fload 8
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Delta"
         // Corpseflower: 0: fload 9
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_37:
         // Corpseflower: 0: astore 12
         // Corpseflower: 0: aload 12
         // Corpseflower: 0: ldc_w "Rendering entity in world"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Entity being rendered"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 14
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: aload 14
         // Corpseflower: 0: invokevirtual net/minecraft/entity/Entity.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Renderer details"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 15
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Assigned renderer"
         // Corpseflower: 0: aload 11
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Location"
         // Corpseflower: 0: dload 2
         // Corpseflower: 0: dload 4
         // Corpseflower: 0: dload 6
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReportCategory.getCoordinateInfo (DDD)Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Rotation"
         // Corpseflower: 0: fload 8
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Delta"
         // Corpseflower: 0: fload 9
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_38:
         // Corpseflower: 0: astore 12
         // Corpseflower: 0: aload 12
         // Corpseflower: 0: ldc_w "Rendering entity in world"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Entity being rendered"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 14
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: aload 14
         // Corpseflower: 0: invokevirtual net/minecraft/entity/Entity.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Renderer details"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 15
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Assigned renderer"
         // Corpseflower: 0: aload 11
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Location"
         // Corpseflower: 0: dload 2
         // Corpseflower: 0: dload 4
         // Corpseflower: 0: dload 6
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReportCategory.getCoordinateInfo (DDD)Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Rotation"
         // Corpseflower: 0: fload 8
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Delta"
         // Corpseflower: 0: fload 9
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_39:
         // Corpseflower: 0: astore 12
         // Corpseflower: 0: aload 12
         // Corpseflower: 0: ldc_w "Rendering entity in world"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Entity being rendered"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 14
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: aload 14
         // Corpseflower: 0: invokevirtual net/minecraft/entity/Entity.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Renderer details"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 15
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Assigned renderer"
         // Corpseflower: 0: aload 11
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Location"
         // Corpseflower: 0: dload 2
         // Corpseflower: 0: dload 4
         // Corpseflower: 0: dload 6
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReportCategory.getCoordinateInfo (DDD)Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Rotation"
         // Corpseflower: 0: fload 8
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Delta"
         // Corpseflower: 0: fload 9
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_40:
         // Corpseflower: 0: astore 12
         // Corpseflower: 0: aload 12
         // Corpseflower: 0: ldc_w "Rendering entity in world"
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReport.makeCrashReport (Ljava/lang/Throwable;Ljava/lang/String;)Lnet/minecraft/crash/CrashReport;
         // Corpseflower: 0: astore 13
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Entity being rendered"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 14
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: aload 14
         // Corpseflower: 0: invokevirtual net/minecraft/entity/Entity.addEntityCrashInfo (Lnet/minecraft/crash/CrashReportCategory;)V
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: ldc_w "Renderer details"
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReport.makeCategory (Ljava/lang/String;)Lnet/minecraft/crash/CrashReportCategory;
         // Corpseflower: 0: astore 15
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Assigned renderer"
         // Corpseflower: 0: aload 11
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Location"
         // Corpseflower: 0: dload 2
         // Corpseflower: 0: dload 4
         // Corpseflower: 0: dload 6
         // Corpseflower: 0: invokestatic net/minecraft/crash/CrashReportCategory.getCoordinateInfo (DDD)Ljava/lang/String;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Rotation"
         // Corpseflower: 0: fload 8
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: aload 15
         // Corpseflower: 0: ldc_w "Delta"
         // Corpseflower: 0: fload 9
         // Corpseflower: 0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
         // Corpseflower: 0: invokevirtual net/minecraft/crash/CrashReportCategory.addCrashSection (Ljava/lang/String;Ljava/lang/Object;)V
         // Corpseflower: 0: new net/minecraft/util/ReportedException
         // Corpseflower: 0: dup
         // Corpseflower: 0: aload 13
         // Corpseflower: 0: invokespecial net/minecraft/util/ReportedException.<init> (Lnet/minecraft/crash/CrashReport;)V
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   private void renderDebugBoundingBox(Entity var1, double var2, double var4, double var6, float var8, float var9) {
      if (!Shaders.isShadowPass) {
         GlStateManager.depthMask(false);
         GlStateManager.disableTexture2D();
         GlStateManager.disableLighting();
         GlStateManager.disableCull();
         GlStateManager.disableBlend();
         float var10 = var1.width / 2.0F;
         AxisAlignedBB var11 = var1.getEntityBoundingBox();
         AxisAlignedBB var12 = new AxisAlignedBB(
            var11.minX - var1.posX + var2,
            var11.minY - var1.posY + var4,
            var11.minZ - var1.posZ + var6,
            var11.maxX - var1.posX + var2,
            var11.maxY - var1.posY + var4,
            var11.maxZ - var1.posZ + var6
         );
         RenderGlobal.drawOutlinedBoundingBox(var12, 255, 255, 255, 255);
         if (var1 instanceof EntityLivingBase) {
            RenderGlobal.drawOutlinedBoundingBox(
               new AxisAlignedBB(var2 - var10, var4 + var1.getEyeHeight() - 0.01F, var6 - var10, var2 + var10, var4 + var1.getEyeHeight() + 0.01F, var6 + var10),
               255,
               0,
               0,
               255
            );
         }

         Tessellator var13 = Tessellator.getInstance();
         WorldRenderer var14 = var13.getWorldRenderer();
         Vec3 var15 = var1.getLook(var9);
         var14.begin(3, DefaultVertexFormats.POSITION_COLOR);
         var14.pos(var2, var4 + var1.getEyeHeight(), var6).color(0, 0, 255, 255).endVertex();
         var14.pos(var2 + var15.xCoord * 2.0, var4 + var1.getEyeHeight() + var15.yCoord * 2.0, var6 + var15.zCoord * 2.0).color(0, 0, 255, 255).endVertex();
         var13.draw();
         GlStateManager.enableTexture2D();
         GlStateManager.enableLighting();
         GlStateManager.enableCull();
         GlStateManager.disableBlend();
         GlStateManager.depthMask(true);
      }
   }

   public void set(World var1) {
      this.worldObj = var1;
   }

   public double getDistanceToCamera(double var1, double var3, double var5) {
      double var7 = var1 - this.viewerPosX;
      double var9 = var3 - this.viewerPosY;
      double var11 = var5 - this.viewerPosZ;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   public IFontRenderer getFontRenderer() {
      return this.textRenderer;
   }

   public void setRenderOutlines(boolean var1) {
      this.renderOutlines = var1;
   }

   public Map<Class, Render> getEntityRenderMap() {
      return this.entityRenderMap;
   }

   public void setEntityRenderMap(Map var1) {
      this.entityRenderMap = var1;
   }

   public Map<String, RenderPlayer> getSkinMap() {
      return Collections.unmodifiableMap(this.skinMap);
   }
}
