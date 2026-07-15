package net.minecraft.client.particle;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class EffectRenderer {
   private static final ResourceLocation particleTextures = new ResourceLocation("textures/particle/particles.png");
   protected World worldObj;
   private List<EntityFX>[][] fxLayers = new List[4][];
   private List<EntityParticleEmitter> particleEmitters = Lists.newArrayList();
   private TextureManager renderer;
   private Random rand = new Random();
   private Map<Integer, IParticleFactory> particleTypes = Maps.newHashMap();

   public EffectRenderer(World var1, TextureManager var2) {
      this.worldObj = var1;
      this.renderer = var2;

      for (int var3 = 0; var3 < 4; var3++) {
         this.fxLayers[var3] = new List[2];

         for (int var4 = 0; var4 < 2; var4++) {
            this.fxLayers[var3][var4] = Lists.newArrayList();
         }
      }

      this.registerVanillaParticles();
   }

   private void registerVanillaParticles() {
      this.registerParticle(EnumParticleTypes.EXPLOSION_NORMAL.getParticleID(), new EntityExplodeFX.Factory());
      this.registerParticle(EnumParticleTypes.WATER_BUBBLE.getParticleID(), new EntityBubbleFX.Factory());
      this.registerParticle(EnumParticleTypes.WATER_SPLASH.getParticleID(), new EntitySplashFX.Factory());
      this.registerParticle(EnumParticleTypes.WATER_WAKE.getParticleID(), new EntityFishWakeFX.Factory());
      this.registerParticle(EnumParticleTypes.WATER_DROP.getParticleID(), new EntityRainFX.Factory());
      this.registerParticle(EnumParticleTypes.SUSPENDED.getParticleID(), new EntitySuspendFX.Factory());
      this.registerParticle(EnumParticleTypes.SUSPENDED_DEPTH.getParticleID(), new EntityAuraFX.Factory());
      this.registerParticle(EnumParticleTypes.CRIT.getParticleID(), new EntityCrit2FX.Factory());
      this.registerParticle(EnumParticleTypes.CRIT_MAGIC.getParticleID(), new EntityCrit2FX.MagicFactory());
      this.registerParticle(EnumParticleTypes.SMOKE_NORMAL.getParticleID(), new EntitySmokeFX.Factory());
      this.registerParticle(EnumParticleTypes.SMOKE_LARGE.getParticleID(), new EntityCritFX.Factory());
      this.registerParticle(EnumParticleTypes.SPELL.getParticleID(), new EntitySpellParticleFX.Factory());
      this.registerParticle(EnumParticleTypes.SPELL_INSTANT.getParticleID(), new EntitySpellParticleFX.InstantFactory());
      this.registerParticle(EnumParticleTypes.SPELL_MOB.getParticleID(), new EntitySpellParticleFX.MobFactory());
      this.registerParticle(EnumParticleTypes.SPELL_MOB_AMBIENT.getParticleID(), new EntitySpellParticleFX.AmbientMobFactory());
      this.registerParticle(EnumParticleTypes.SPELL_WITCH.getParticleID(), new EntitySpellParticleFX.WitchFactory());
      this.registerParticle(EnumParticleTypes.DRIP_WATER.getParticleID(), new EntityDropParticleFX.WaterFactory());
      this.registerParticle(EnumParticleTypes.DRIP_LAVA.getParticleID(), new EntityDropParticleFX.LavaFactory());
      this.registerParticle(EnumParticleTypes.VILLAGER_ANGRY.getParticleID(), new EntityHeartFX.AngryVillagerFactory());
      this.registerParticle(EnumParticleTypes.VILLAGER_HAPPY.getParticleID(), new EntityAuraFX.HappyVillagerFactory());
      this.registerParticle(EnumParticleTypes.TOWN_AURA.getParticleID(), new EntityAuraFX.Factory());
      this.registerParticle(EnumParticleTypes.NOTE.getParticleID(), new EntityNoteFX.Factory());
      this.registerParticle(EnumParticleTypes.PORTAL.getParticleID(), new EntityPortalFX.Factory());
      this.registerParticle(EnumParticleTypes.ENCHANTMENT_TABLE.getParticleID(), new EntityEnchantmentTableParticleFX.EnchantmentTable());
      this.registerParticle(EnumParticleTypes.FLAME.getParticleID(), new EntityFlameFX.Factory());
      this.registerParticle(EnumParticleTypes.LAVA.getParticleID(), new EntityLavaFX.Factory());
      this.registerParticle(EnumParticleTypes.FOOTSTEP.getParticleID(), new EntityFootStepFX.Factory());
      this.registerParticle(EnumParticleTypes.CLOUD.getParticleID(), new EntityCloudFX.Factory());
      this.registerParticle(EnumParticleTypes.REDSTONE.getParticleID(), new EntityReddustFX.Factory());
      this.registerParticle(EnumParticleTypes.SNOWBALL.getParticleID(), new EntityBreakingFX.SnowballFactory());
      this.registerParticle(EnumParticleTypes.SNOW_SHOVEL.getParticleID(), new EntitySnowShovelFX.Factory());
      this.registerParticle(EnumParticleTypes.SLIME.getParticleID(), new EntityBreakingFX.SlimeFactory());
      this.registerParticle(EnumParticleTypes.HEART.getParticleID(), new EntityHeartFX.Factory());
      this.registerParticle(EnumParticleTypes.BARRIER.getParticleID(), new Barrier.Factory());
      this.registerParticle(EnumParticleTypes.ITEM_CRACK.getParticleID(), new EntityBreakingFX.Factory());
      this.registerParticle(EnumParticleTypes.BLOCK_CRACK.getParticleID(), new EntityDiggingFX.Factory());
      this.registerParticle(EnumParticleTypes.BLOCK_DUST.getParticleID(), new EntityBlockDustFX.Factory());
      this.registerParticle(EnumParticleTypes.EXPLOSION_HUGE.getParticleID(), new EntityHugeExplodeFX.Factory());
      this.registerParticle(EnumParticleTypes.EXPLOSION_LARGE.getParticleID(), new EntityLargeExplodeFX.Factory());
      this.registerParticle(EnumParticleTypes.FIREWORKS_SPARK.getParticleID(), new EntityFirework.Factory());
      this.registerParticle(EnumParticleTypes.MOB_APPEARANCE.getParticleID(), new MobAppearance.Factory());
   }

   public void registerParticle(int var1, IParticleFactory var2) {
      this.particleTypes.put(var1, var2);
   }

   public void emitParticleAtEntity(Entity var1, EnumParticleTypes var2) {
      this.particleEmitters.add(new EntityParticleEmitter(this.worldObj, var1, var2));
   }

   public EntityFX spawnEffectParticle(int var1, double var2, double var4, double var6, double var8, double var10, double var12, int... var14) {
      IParticleFactory var15 = this.particleTypes.get(var1);
      if (var15 != null) {
         EntityFX var16 = var15.getEntityFX(var1, this.worldObj, var2, var4, var6, var8, var10, var12, var14);
         if (var16 != null) {
            this.addEffect(var16);
            return var16;
         }
      }

      return null;
   }

   public void addEffect(EntityFX var1) {
      if (var1 != null && (!(var1 instanceof EntityFirework.SparkFX) || Config.isFireworkParticles())) {
         int var2 = var1.getFXLayer();
         int var3 = var1.getAlpha() != 1.0F ? 0 : 1;
         if (this.fxLayers[var2][var3].size() >= 4000) {
            this.fxLayers[var2][var3].remove(0);
         }

         this.fxLayers[var2][var3].add(var1);
      }
   }

   public void updateEffects() {
      for (int var1 = 0; var1 < 4; var1++) {
         this.updateEffectLayer(var1);
      }

      ArrayList var4 = Lists.newArrayList();

      for (EntityParticleEmitter var3 : this.particleEmitters) {
         var3.onUpdate();
         if (var3.isDead) {
            var4.add(var3);
         }
      }

      this.particleEmitters.removeAll(var4);
   }

   private void updateEffectLayer(int var1) {
      for (int var2 = 0; var2 < 2; var2++) {
         this.updateEffectAlphaLayer(this.fxLayers[var1][var2]);
      }
   }

   private void updateEffectAlphaLayer(List<EntityFX> var1) {
      ArrayList var2 = Lists.newArrayList();
      long var3 = System.currentTimeMillis();
      int var5 = var1.size();

      for (int var6 = 0; var6 < var1.size(); var6++) {
         EntityFX var7 = (EntityFX)var1.get(var6);
         this.tickParticle(var7);
         if (var7.isDead) {
            var2.add(var7);
         }

         var5--;
         if (System.currentTimeMillis() > var3 + 20L) {
            break;
         }
      }

      if (var5 > 0) {
         int var9 = var5;

         for (Iterator var10 = var1.iterator(); var10.hasNext() && var9 > 0; var9--) {
            EntityFX var8 = (EntityFX)var10.next();
            var8.setDead();
            var10.remove();
         }
      }

      var1.removeAll(var2);
   }

   private void tickParticle(final EntityFX var1) {
      try {
         var1.onUpdate();
      } catch (Throwable var6) {
         CrashReport var3 = CrashReport.makeCrashReport(var6, "Ticking Particle");
         CrashReportCategory var4 = var3.makeCategory("Particle being ticked");
         final int var5 = var1.getFXLayer();
         var4.addCrashSectionCallable("Particle", new Callable<String>() {
            public String call() throws Exception {
               return var1.toString();
            }
         });
         var4.addCrashSectionCallable("Particle Type", new Callable<String>() {
            public String call() throws Exception {
               return var5 == 0 ? "MISC_TEXTURE" : (var5 == 1 ? "TERRAIN_TEXTURE" : (var5 == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + var5));
            }
         });
         throw new ReportedException(var3);
      }
   }

   public void renderParticles(Entity var1, float var2) {
      float var3 = ActiveRenderInfo.getRotationX();
      float var4 = ActiveRenderInfo.getRotationZ();
      float var5 = ActiveRenderInfo.getRotationYZ();
      float var6 = ActiveRenderInfo.getRotationXY();
      float var7 = ActiveRenderInfo.getRotationXZ();
      EntityFX.interpPosX = var1.lastTickPosX + (var1.posX - var1.lastTickPosX) * var2;
      EntityFX.interpPosY = var1.lastTickPosY + (var1.posY - var1.lastTickPosY) * var2;
      EntityFX.interpPosZ = var1.lastTickPosZ + (var1.posZ - var1.lastTickPosZ) * var2;
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(770, 771);
      GlStateManager.alphaFunc(516, 0.003921569F);
      Block var8 = ActiveRenderInfo.getBlockAtEntityViewpoint(this.worldObj, var1, var2);
      boolean var9 = var8.getMaterial() == Material.water;

      for (final int var10 = 0; var10 < 3; var10++) {
         for (int var11 = 0; var11 < 2; var11++) {
            if (!this.fxLayers[var10][var11].isEmpty()) {
               switch (var11) {
                  case 0:
                     GlStateManager.depthMask(false);
                     break;
                  case 1:
                     GlStateManager.depthMask(true);
               }

               switch (var10) {
                  case 0:
                  default:
                     this.renderer.bindTexture(particleTextures);
                     break;
                  case 1:
                     this.renderer.bindTexture(TextureMap.locationBlocksTexture);
               }

               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               Tessellator var13 = Tessellator.getInstance();
               WorldRenderer var14 = var13.getWorldRenderer();
               var14.begin(7, DefaultVertexFormats.PARTICLE_POSITION_TEX_COLOR_LMAP);

               for (int var15 = 0; var15 < this.fxLayers[var10][var11].size(); var15++) {
                  final EntityFX var16 = this.fxLayers[var10][var11].get(var15);
                  if (var9 || !(var16 instanceof EntitySuspendFX)) {
                     try {
                        var16.renderParticle(var14, var1, var2, var3, var7, var4, var5, var6);
                     } catch (Throwable var20) {
                        CrashReport var18 = CrashReport.makeCrashReport(var20, "Rendering Particle");
                        CrashReportCategory var19 = var18.makeCategory("Particle being rendered");
                        var19.addCrashSectionCallable("Particle", new Callable<String>() {
                           public String call() throws Exception {
                              return var16.toString();
                           }
                        });
                        var19.addCrashSectionCallable(
                           "Particle Type",
                           new Callable<String>() {
                              public String call() throws Exception {
                                 return var10 == 0
                                    ? "MISC_TEXTURE"
                                    : (var10 == 1 ? "TERRAIN_TEXTURE" : (var10 == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + var10));
                              }
                           }
                        );
                        throw new ReportedException(var18);
                     }
                  }
               }

               var13.draw();
            }
         }
      }

      GlStateManager.depthMask(true);
      GlStateManager.disableBlend();
      GlStateManager.alphaFunc(516, 0.1F);
   }

   public void renderLitParticles(Entity var1, float var2) {
      float var4 = MathHelper.cos(var1.rotationYaw * (float) (Math.PI / 180.0));
      float var5 = MathHelper.sin(var1.rotationYaw * (float) (Math.PI / 180.0));
      float var6 = -var5 * MathHelper.sin(var1.rotationPitch * (float) (Math.PI / 180.0));
      float var7 = var4 * MathHelper.sin(var1.rotationPitch * (float) (Math.PI / 180.0));
      float var8 = MathHelper.cos(var1.rotationPitch * (float) (Math.PI / 180.0));

      for (int var9 = 0; var9 < 2; var9++) {
         List var10 = this.fxLayers[3][var9];
         if (!var10.isEmpty()) {
            Tessellator var11 = Tessellator.getInstance();
            WorldRenderer var12 = var11.getWorldRenderer();

            for (int var13 = 0; var13 < var10.size(); var13++) {
               EntityFX var14 = (EntityFX)var10.get(var13);
               var14.renderParticle(var12, var1, var2, var4, var8, var5, var6, var7);
            }
         }
      }
   }

   public void clearEffects(World var1) {
      this.worldObj = var1;

      for (int var2 = 0; var2 < 4; var2++) {
         for (int var3 = 0; var3 < 2; var3++) {
            this.fxLayers[var2][var3].clear();
         }
      }

      this.particleEmitters.clear();
   }

   public void addBlockDestroyEffects(BlockPos var1, IBlockState var2) {
      boolean var3 = var2.getBlock().getMaterial() != Material.air;
      if (var3) {
         var2 = var2.getBlock().getActualState(var2, this.worldObj, var1);

         for (int var5 = 0; var5 < 4; var5++) {
            for (int var6 = 0; var6 < 4; var6++) {
               for (int var7 = 0; var7 < 4; var7++) {
                  double var8 = var1.getX() + (var5 + 0.5) / 4.0;
                  double var10 = var1.getY() + (var6 + 0.5) / 4.0;
                  double var12 = var1.getZ() + (var7 + 0.5) / 4.0;
                  this.addEffect(
                     new EntityDiggingFX(
                           this.worldObj, var8, var10, var12, var8 - var1.getX() - 0.5, var10 - var1.getY() - 0.5, var12 - var1.getZ() - 0.5, var2
                        )
                        .setBlockPos(var1)
                  );
               }
            }
         }
      }
   }

   public void addBlockHitEffects(BlockPos var1, EnumFacing var2) {
      IBlockState var3 = this.worldObj.getBlockState(var1);
      Block var4 = var3.getBlock();
      if (var4.getRenderType() != -1) {
         int var5 = var1.getX();
         int var6 = var1.getY();
         int var7 = var1.getZ();
         double var9 = var5 + this.rand.nextDouble() * (var4.getBlockBoundsMaxX() - var4.getBlockBoundsMinX() - 0.2F) + 0.1F + var4.getBlockBoundsMinX();
         double var11 = var6 + this.rand.nextDouble() * (var4.getBlockBoundsMaxY() - var4.getBlockBoundsMinY() - 0.2F) + 0.1F + var4.getBlockBoundsMinY();
         double var13 = var7 + this.rand.nextDouble() * (var4.getBlockBoundsMaxZ() - var4.getBlockBoundsMinZ() - 0.2F) + 0.1F + var4.getBlockBoundsMinZ();
         if (var2 == EnumFacing.DOWN) {
            var11 = var6 + var4.getBlockBoundsMinY() - 0.1F;
         }

         if (var2 == EnumFacing.UP) {
            var11 = var6 + var4.getBlockBoundsMaxY() + 0.1F;
         }

         if (var2 == EnumFacing.NORTH) {
            var13 = var7 + var4.getBlockBoundsMinZ() - 0.1F;
         }

         if (var2 == EnumFacing.SOUTH) {
            var13 = var7 + var4.getBlockBoundsMaxZ() + 0.1F;
         }

         if (var2 == EnumFacing.WEST) {
            var9 = var5 + var4.getBlockBoundsMinX() - 0.1F;
         }

         if (var2 == EnumFacing.EAST) {
            var9 = var5 + var4.getBlockBoundsMaxX() + 0.1F;
         }

         this.addEffect(
            new EntityDiggingFX(this.worldObj, var9, var11, var13, 0.0, 0.0, 0.0, var3).setBlockPos(var1).multiplyVelocity(0.2F).multipleParticleScaleBy(0.6F)
         );
      }
   }

   public void moveToAlphaLayer(EntityFX var1) {
      this.moveToLayer(var1, 1, 0);
   }

   public void moveToNoAlphaLayer(EntityFX var1) {
      this.moveToLayer(var1, 0, 1);
   }

   private void moveToLayer(EntityFX var1, int var2, int var3) {
      for (int var4 = 0; var4 < 4; var4++) {
         if (this.fxLayers[var4][var2].contains(var1)) {
            this.fxLayers[var4][var2].remove(var1);
            this.fxLayers[var4][var3].add(var1);
         }
      }
   }

   public String getStatistics() {
      int var1 = 0;

      for (int var2 = 0; var2 < 4; var2++) {
         for (int var3 = 0; var3 < 2; var3++) {
            var1 += this.fxLayers[var2][var3].size();
         }
      }

      return "" + var1;
   }

   public void addBlockHitEffects(BlockPos var1, MovingObjectPosition var2) {
      IBlockState var3 = this.worldObj.getBlockState(var1);
      if (var3 != null) {
         this.addBlockHitEffects(var1, var2.sideHit);
      }
   }
}
