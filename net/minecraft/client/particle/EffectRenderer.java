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

    public EffectRenderer(World par0, TextureManager par1) {
        this.worldObj = par0;
        this.renderer = par1;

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
        this.registerParticle(
            EnumParticleTypes.SPELL_INSTANT.getParticleID(), new EntitySpellParticleFX.InstantFactory()
        );
        this.registerParticle(EnumParticleTypes.SPELL_MOB.getParticleID(), new EntitySpellParticleFX.MobFactory());
        this.registerParticle(
            EnumParticleTypes.SPELL_MOB_AMBIENT.getParticleID(), new EntitySpellParticleFX.AmbientMobFactory()
        );
        this.registerParticle(EnumParticleTypes.SPELL_WITCH.getParticleID(), new EntitySpellParticleFX.WitchFactory());
        this.registerParticle(EnumParticleTypes.DRIP_WATER.getParticleID(), new EntityDropParticleFX.WaterFactory());
        this.registerParticle(EnumParticleTypes.DRIP_LAVA.getParticleID(), new EntityDropParticleFX.LavaFactory());
        this.registerParticle(
            EnumParticleTypes.VILLAGER_ANGRY.getParticleID(), new EntityHeartFX.AngryVillagerFactory()
        );
        this.registerParticle(EnumParticleTypes.VILLAGER_HAPPY.getParticleID(), new EntityAuraFX.HappyVillagerFactory());
        this.registerParticle(EnumParticleTypes.TOWN_AURA.getParticleID(), new EntityAuraFX.Factory());
        this.registerParticle(EnumParticleTypes.NOTE.getParticleID(), new EntityNoteFX.Factory());
        this.registerParticle(EnumParticleTypes.PORTAL.getParticleID(), new EntityPortalFX.Factory());
        this.registerParticle(
            EnumParticleTypes.ENCHANTMENT_TABLE.getParticleID(),
            new EntityEnchantmentTableParticleFX.EnchantmentTable()
        );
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

    public void registerParticle(int par0, IParticleFactory par1) {
        this.particleTypes.put(par0, par1);
    }

    public void emitParticleAtEntity(Entity par0, EnumParticleTypes par1) {
        this.particleEmitters.add(new EntityParticleEmitter(this.worldObj, par0, par1));
    }

    public EntityFX spawnEffectParticle(
        int par0, double par1, double par2, double par3, double par4, double par5, double par6, int... par7
    ) {
        IParticleFactory var15 = this.particleTypes.get(par0);
        if (var15 != null) {
            EntityFX var16 = var15.getEntityFX(par0, this.worldObj, par1, par3, par5, (double)par7, par5, par6, par7);
            if (var16 != null) {
                this.addEffect(var16);
                return var16;
            }
        }

        return null;
    }

    public void addEffect(EntityFX par0) {
        if (par0 != null && (!(par0 instanceof EntityFirework.SparkFX) || Config.isFireworkParticles())) {
            int var2 = par0.getFXLayer();
            int var3 = par0.getAlpha() != 1.0F ? 0 : 1;
            if (this.fxLayers[var2][var3].size() >= 4000) {
                this.fxLayers[var2][var3].remove(0);
            }

            this.fxLayers[var2][var3].add(par0);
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

    private void updateEffectLayer(int par0) {
        for (int var2 = 0; var2 < 2; var2++) {
            this.updateEffectAlphaLayer(this.fxLayers[par0][var2]);
        }
    }

    private void updateEffectAlphaLayer(List<EntityFX> par0) {
        ArrayList var2 = Lists.newArrayList();
        long var3 = System.currentTimeMillis();
        int var5 = par0.size();

        for (int var6 = 0; var6 < par0.size(); var6++) {
            EntityFX var7 = (EntityFX)par0.get(var6);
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

            for (Iterator var10 = par0.iterator(); var10.hasNext() && var9 > 0; var9--) {
                EntityFX var8 = (EntityFX)var10.next();
                var8.setDead();
                var10.remove();
            }
        }

        par0.removeAll(var2);
    }

    private void tickParticle(EntityFX par0) {
        try {
            par0.onUpdate();
        } catch (Throwable var6) {
            CrashReport var3 = CrashReport.makeCrashReport(var6, "Ticking Particle");
            CrashReportCategory var4 = var3.makeCategory("Particle being ticked");
            final int var5 = par0.getFXLayer();
            var4.addCrashSectionCallable("Particle", new Callable<String>() {
                public String call() throws Exception {
                    return par0.toString();
                }
            });
            var4.addCrashSectionCallable(
                "Particle Type",
                new Callable<String>() {
                    public String call() throws Exception {
                        return var5 == 0
                            ? "MISC_TEXTURE"
                            : (
                                var5 == 1
                                    ? "TERRAIN_TEXTURE"
                                    : (var5 == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + var5)
                            );
                    }
                }
            );
            throw new ReportedException(var3);
        }
    }

    public void renderParticles(Entity par0, float par1) {
        float var3 = ActiveRenderInfo.getRotationX();
        float var4 = ActiveRenderInfo.getRotationZ();
        float var5 = ActiveRenderInfo.getRotationYZ();
        float var6 = ActiveRenderInfo.getRotationXY();
        float var7 = ActiveRenderInfo.getRotationXZ();
        EntityFX.interpPosX = par0.lastTickPosX + (par0.posX - par0.lastTickPosX) * par1;
        EntityFX.interpPosY = par0.lastTickPosY + (par0.posY - par0.lastTickPosY) * par1;
        EntityFX.interpPosZ = par0.lastTickPosZ + (par0.posZ - par0.lastTickPosZ) * par1;
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(770, 771);
        GlStateManager.alphaFunc(516, 0.003921569F);
        Block var8 = ActiveRenderInfo.getBlockAtEntityViewpoint(this.worldObj, par0, par1);
        boolean var9 = var8.getMaterial() == Material.water;

        for (int var10 = 0; var10 < 3; var10++) {
            for (int var11 = 0; var11 < 2; var11++) {
                final int var12 = var10;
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

                        try {
                            if (var9 || !(var16 instanceof EntitySuspendFX)) {
                                var16.renderParticle(var14, par0, par1, var3, var7, var4, var5, var6);
                            }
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
                                        return var12 == 0
                                            ? "MISC_TEXTURE"
                                            : (
                                                var12 == 1
                                                    ? "TERRAIN_TEXTURE"
                                                    : (var12 == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + var12)
                                            );
                                    }
                                }
                            );
                            throw new ReportedException(var18);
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

    public void renderLitParticles(Entity par0, float par1) {
        float var3 = (float) (Math.PI / 180.0);
        float var4 = MathHelper.cos(par0.rotationYaw * (float) (Math.PI / 180.0));
        float var5 = MathHelper.sin(par0.rotationYaw * (float) (Math.PI / 180.0));
        float var6 = -var5 * MathHelper.sin(par0.rotationPitch * (float) (Math.PI / 180.0));
        float var7 = var4 * MathHelper.sin(par0.rotationPitch * (float) (Math.PI / 180.0));
        float var8 = MathHelper.cos(par0.rotationPitch * (float) (Math.PI / 180.0));

        for (int var9 = 0; var9 < 2; var9++) {
            List var10 = this.fxLayers[3][var9];
            if (!var10.isEmpty()) {
                Tessellator var11 = Tessellator.getInstance();
                WorldRenderer var12 = var11.getWorldRenderer();

                for (int var13 = 0; var13 < var10.size(); var13++) {
                    EntityFX var14 = (EntityFX)var10.get(var13);
                    var14.renderParticle(var12, par0, par1, var4, var8, var5, var6, var7);
                }
            }
        }
    }

    public void clearEffects(World par0) {
        this.worldObj = par0;

        for (int var2 = 0; var2 < 4; var2++) {
            for (int var3 = 0; var3 < 2; var3++) {
                this.fxLayers[var2][var3].clear();
            }
        }

        this.particleEmitters.clear();
    }

    public void addBlockDestroyEffects(BlockPos par0, IBlockState par1) {
        boolean var3 = par1.getBlock().getMaterial() != Material.air;
        if (var3) {
            par1 = par1.getBlock().getActualState(par1, this.worldObj, par0);
            byte var4 = 4;

            for (int var5 = 0; var5 < var4; var5++) {
                for (int var6 = 0; var6 < var4; var6++) {
                    for (int var7 = 0; var7 < var4; var7++) {
                        double var8 = par0.getX() + (var5 + 0.5) / var4;
                        double var10 = par0.getY() + (var6 + 0.5) / var4;
                        double var12 = par0.getZ() + (var7 + 0.5) / var4;
                        this.addEffect(
                            new EntityDiggingFX(
                                    this.worldObj,
                                    var8,
                                    var10,
                                    var12,
                                    var8 - par0.getX() - 0.5,
                                    var10 - par0.getY() - 0.5,
                                    var12 - par0.getZ() - 0.5,
                                    par1
                                )
                                .setBlockPos(par0)
                        );
                    }
                }
            }
        }
    }

    public void addBlockHitEffects(BlockPos par0, EnumFacing par1) {
        IBlockState var3 = this.worldObj.getBlockState(par0);
        Block var4 = var3.getBlock();
        if (var4.getRenderType() != -1) {
            int var5 = par0.getX();
            int var6 = par0.getY();
            int var7 = par0.getZ();
            float var8 = 0.1F;
            double var9 = var5
                + this.rand.nextDouble() * (var4.getBlockBoundsMaxX() - var4.getBlockBoundsMinX() - var8 * 2.0F)
                + var8
                + var4.getBlockBoundsMinX();
            double var11 = var6
                + this.rand.nextDouble() * (var4.getBlockBoundsMaxY() - var4.getBlockBoundsMinY() - var8 * 2.0F)
                + var8
                + var4.getBlockBoundsMinY();
            double var13 = var7
                + this.rand.nextDouble() * (var4.getBlockBoundsMaxZ() - var4.getBlockBoundsMinZ() - var8 * 2.0F)
                + var8
                + var4.getBlockBoundsMinZ();
            if (par1 == EnumFacing.DOWN) {
                var11 = var6 + var4.getBlockBoundsMinY() - var8;
            }

            if (par1 == EnumFacing.UP) {
                var11 = var6 + var4.getBlockBoundsMaxY() + var8;
            }

            if (par1 == EnumFacing.NORTH) {
                var13 = var7 + var4.getBlockBoundsMinZ() - var8;
            }

            if (par1 == EnumFacing.SOUTH) {
                var13 = var7 + var4.getBlockBoundsMaxZ() + var8;
            }

            if (par1 == EnumFacing.WEST) {
                var9 = var5 + var4.getBlockBoundsMinX() - var8;
            }

            if (par1 == EnumFacing.EAST) {
                var9 = var5 + var4.getBlockBoundsMaxX() + var8;
            }

            this.addEffect(
                new EntityDiggingFX(this.worldObj, var9, var11, var13, 0.0, 0.0, 0.0, var3)
                    .setBlockPos(par0)
                    .multiplyVelocity(0.2F)
                    .multipleParticleScaleBy(0.6F)
            );
        }
    }

    public void moveToAlphaLayer(EntityFX par0) {
        this.moveToLayer(par0, 1, 0);
    }

    public void moveToNoAlphaLayer(EntityFX par0) {
        this.moveToLayer(par0, 0, 1);
    }

    private void moveToLayer(EntityFX par0, int par1, int par2) {
        for (int var4 = 0; var4 < 4; var4++) {
            if (this.fxLayers[var4][par1].contains(par0)) {
                this.fxLayers[var4][par1].remove(par0);
                this.fxLayers[var4][par2].add(par0);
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

    public void addBlockHitEffects(BlockPos par0, MovingObjectPosition par1) {
        IBlockState var3 = this.worldObj.getBlockState(par0);
        if (var3 != null) {
            this.addBlockHitEffects(par0, par1.sideHit);
        }
    }
}
