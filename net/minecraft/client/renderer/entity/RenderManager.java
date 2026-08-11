package net.minecraft.client.renderer.entity;

import dev.tenacity.module.impl.display.TargetHUDMod;
import dev.tenacity.utils.player.FakeRotationUtil;
import dev.tenacity.utils.misc.MathUtils;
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
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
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
import net.minecraft.util.ReportedException;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.optifine.entity.model.CustomEntityModels;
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

    public RenderManager(TextureManager par0, RenderItem par1) {
        this.renderEngine = par0;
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
        this.entityRenderMap.put(EntityItemFrame.class, new RenderItemFrame(this, par1));
        this.entityRenderMap.put(EntityLeashKnot.class, new RenderLeashKnot(this));
        this.entityRenderMap.put(EntityArrow.class, new RenderArrow(this));
        this.entityRenderMap.put(EntitySnowball.class, new RenderSnowball(this, Items.snowball, par1));
        this.entityRenderMap.put(EntityEnderPearl.class, new RenderSnowball(this, Items.ender_pearl, par1));
        this.entityRenderMap.put(EntityEnderEye.class, new RenderSnowball(this, Items.ender_eye, par1));
        this.entityRenderMap.put(EntityEgg.class, new RenderSnowball(this, Items.egg, par1));
        this.entityRenderMap.put(EntityPotion.class, new RenderPotion(this, par1));
        this.entityRenderMap.put(EntityExpBottle.class, new RenderSnowball(this, Items.experience_bottle, par1));
        this.entityRenderMap.put(EntityFireworkRocket.class, new RenderSnowball(this, Items.fireworks, par1));
        this.entityRenderMap.put(EntityLargeFireball.class, new RenderFireball(this, 2.0F));
        this.entityRenderMap.put(EntitySmallFireball.class, new RenderFireball(this, 0.5F));
        this.entityRenderMap.put(EntityWitherSkull.class, new RenderWitherSkull(this));
        this.entityRenderMap.put(EntityItem.class, new RenderEntityItem(this, par1));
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

    public void setRenderPosition(double par0, double par1, double par2) {
        this.renderPosX = par0;
        this.renderPosY = par2;
        this.renderPosZ = par2;
    }

    public <T extends Entity> Render<T> getEntityClassRenderObject(Class<? extends Entity> par0) {
        Render var2 = this.entityRenderMap.get(par0);
        if (var2 == null && par0 != Entity.class) {
            var2 = this.getEntityClassRenderObject(par0.getSuperclass());
            this.entityRenderMap.put(par0, var2);
        }

        return var2;
    }

    public <T extends Entity> Render<T> getEntityRenderObject(Entity par0) {
        if (par0 instanceof AbstractClientPlayer) {
            String var2 = ((AbstractClientPlayer)par0).getSkinType();
            RenderPlayer var3 = this.skinMap.get(var2);
            return var3 != null ? var3 : this.playerRenderer;
        } else {
            return this.getEntityClassRenderObject((Class<? extends Entity>)par0.getClass());
        }
    }

    public void cacheActiveRenderInfo(
        World par0, IFontRenderer par1, Entity par2, Entity par3, GameSettings par4, float par5
    ) {
        this.worldObj = par0;
        this.options = par4;
        this.livingPlayer = par2;
        this.pointedEntity = par3;
        this.textRenderer = par1;
        if (par2 instanceof EntityLivingBase && ((EntityLivingBase)par2).isPlayerSleeping()) {
            IBlockState var7 = par0.getBlockState(new BlockPos(par2));
            Block var8 = var7.getBlock();
            if (var8 == Blocks.bed) {
                int var9 = var7.getValue(BlockBed.FACING).getHorizontalIndex();
                this.playerViewY = var9 * 90 + 180;
                this.playerViewX = 0.0F;
            }
        } else {
            this.playerViewY = par2.prevRotationYaw + (par2.rotationYaw - par2.prevRotationYaw) * par5;
            this.playerViewX = par2.prevRotationPitch + (par2.rotationPitch - par2.prevRotationPitch) * par5;
        }

        if (par4.thirdPersonView == 2) {
            this.playerViewY += 180.0F;
        }

        this.viewerPosX = par2.lastTickPosX + (par2.posX - par2.lastTickPosX) * par5;
        this.viewerPosY = par2.lastTickPosY + (par2.posY - par2.lastTickPosY) * par5;
        this.viewerPosZ = par2.lastTickPosZ + (par2.posZ - par2.lastTickPosZ) * par5;
    }

    public void setPlayerViewY(float par0) {
        this.playerViewY = par0;
    }

    public boolean isRenderShadow() {
        return this.renderShadow;
    }

    public void setRenderShadow(boolean par0) {
        this.renderShadow = par0;
    }

    public void setDebugBoundingBox(boolean par0) {
        this.debugBoundingBox = par0;
    }

    public boolean isDebugBoundingBox() {
        return this.debugBoundingBox;
    }

    public boolean renderEntitySimple(Entity par0, float par1) {
        return this.renderEntityStatic(par0, par1, false);
    }

    public boolean shouldRender(Entity par0, ICamera par1, double par2, double par3, double par4) {
        Render var9 = this.getEntityRenderObject(par0);
        return var9 != null && var9.shouldRender(par0, par1, par2, par4, par4);
    }

    public void renderEntityStaticNoShadow(Entity par0, float par1, boolean par2) {
        if (par0.ticksExisted == 0) {
            par0.lastTickPosX = par0.posX;
            par0.lastTickPosY = par0.posY;
            par0.lastTickPosZ = par0.posZ;
        }

        double var4 = MathUtils.interpolate(par0.lastTickPosX, par0.posX, par1);
        double var6 = MathUtils.interpolate(par0.lastTickPosY, par0.posY, par1);
        double var8 = MathUtils.interpolate(par0.lastTickPosZ, par0.posZ, par1);
        float var10 = MathUtils.interpolateFloat(par0.prevRotationYaw, par0.rotationYaw, par1);
        int var11 = par0.getBrightnessForRender(par1);
        int var12 = var11 % 65536;
        int var13 = var11 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var12 / 1.0F, var13 / 1.0F);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.doRenderEntityNoShadow(
            par0, var4 - this.renderPosX, var6 - this.renderPosY, var8 - this.renderPosZ, var10, par1, par2
        );
    }

    public boolean renderEntityStatic(Entity par0, float par1, boolean par2) {
        if (par0.ticksExisted == 0) {
            par0.lastTickPosX = par0.posX;
            par0.lastTickPosY = par0.posY;
            par0.lastTickPosZ = par0.posZ;
        }

        float var4 = 0.0F;
        float var5 = 0.0F;
        float var6 = 0.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;
        float var9 = 0.0F;
        float var10 = 0.0F;
        float var11 = 0.0F;
        boolean var12 = par0 instanceof EntityPlayerSP && FakeRotationUtil.isRotated(3);
        if (var12) {
            EntityPlayerSP var13 = (EntityPlayerSP)par0;
            float var14 = FakeRotationUtil.getVisualRenderYawOffset(par1);
            float var15 = FakeRotationUtil.getVisualRotationYawHead(par1);
            float var16 = FakeRotationUtil.getVisualRotationPitch(par1);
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

        double var25 = par0.lastTickPosX + (par0.posX - par0.lastTickPosX) * par1;
        double var26 = par0.lastTickPosY + (par0.posY - par0.lastTickPosY) * par1;
        double var17 = par0.lastTickPosZ + (par0.posZ - par0.lastTickPosZ) * par1;
        float var19 = par0.prevRotationYaw + (par0.rotationYaw - par0.prevRotationYaw) * par1;
        int var20 = par0.getBrightnessForRender(par1);
        if (par0.isBurning()) {
            var20 = 15728880;
        }

        int var21 = var20 % 65536;
        int var22 = var20 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var21 / 1.0F, var22 / 1.0F);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        boolean var23 = this.doRenderEntity(
            par0, var25 - this.renderPosX, var26 - this.renderPosY, var17 - this.renderPosZ, var19, par1, par2
        );
        if (var12) {
            EntityPlayerSP var24 = (EntityPlayerSP)par0;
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

    public void renderWitherSkull(Entity par0, float par1) {
        double var3 = par0.lastTickPosX + (par0.posX - par0.lastTickPosX) * par1;
        double var5 = par0.lastTickPosY + (par0.posY - par0.lastTickPosY) * par1;
        double var7 = par0.lastTickPosZ + (par0.posZ - par0.lastTickPosZ) * par1;
        Render var9 = this.getEntityRenderObject(par0);
        if (var9 != null && this.renderEngine != null) {
            int var10 = par0.getBrightnessForRender(par1);
            int var11 = var10 % 65536;
            int var12 = var10 / 65536;
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var11 / 1.0F, var12 / 1.0F);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            var9.renderName(par0, var3 - this.renderPosX, var5 - this.renderPosY, var7 - this.renderPosZ);
        }
    }

    public boolean renderEntityWithPosYaw(Entity par0, double par1, double par2, double par3, float par4, float par5) {
        return this.doRenderEntity(par0, par1, par3, (double)par5, par4, par5, false);
    }

    public boolean doRenderEntityNoShadow(
        Entity par0, double par1, double par2, double par3, float par4, float par5, boolean par6
    ) {
        Render var11 = null;

        try {
            var11 = this.getEntityRenderObject(par0);
            if (var11 != null && this.renderEngine != null) {
                try {
                    if (var11 instanceof RendererLivingEntity) {
                        ((RendererLivingEntity)var11).setRenderOutlines(this.renderOutlines);
                    }

                    if (CustomEntityModels.isActive()) {
                        this.renderRender = var11;
                    }

                    var11.shouldRenderNameTags = false;
                    var11.doRender(par0, par1, par3, (double)par5, par4, par5);
                    var11.shouldRenderNameTags = true;
                } catch (Throwable var17) {
                    throw new ReportedException(CrashReport.makeCrashReport(var17, "Rendering entity in world"));
                }

                if (this.debugBoundingBox && !par0.isInvisible() && !par6) {
                    try {
                        this.renderDebugBoundingBox(par0, par1, par3, (double)par5, par4, par5);
                    } catch (Throwable var16) {
                        throw new ReportedException(
                            CrashReport.makeCrashReport(var16, "Rendering entity hitbox in world")
                        );
                    }
                }
            } else if (this.renderEngine != null) {
                return false;
            }

            return true;
        } catch (Throwable var18) {
            CrashReport var13 = CrashReport.makeCrashReport(var18, "Rendering entity in world");
            CrashReportCategory var14 = var13.makeCategory("Entity being rendered");
            par0.addEntityCrashInfo(var14);
            CrashReportCategory var15 = var13.makeCategory("Renderer details");
            var15.addCrashSection("Assigned renderer", var11);
            var15.addCrashSection("Location", CrashReportCategory.getCoordinateInfo(par1, par3, (double)par5));
            var15.addCrashSection("Rotation", par4);
            var15.addCrashSection("Delta", par5);
            throw new ReportedException(var13);
        }
    }

    public boolean doRenderEntity(
        Entity par0, double par1, double par2, double par3, float par4, float par5, boolean par6
    ) {
        Render var11 = null;

        try {
            var11 = this.getEntityRenderObject(par0);
            if (var11 != null && this.renderEngine != null) {
                try {
                    if (var11 instanceof RendererLivingEntity) {
                        ((RendererLivingEntity)var11).setRenderOutlines(this.renderOutlines);
                    }

                    if (CustomEntityModels.isActive()) {
                        this.renderRender = var11;
                    }

                    var11.doRender(par0, par1, par3, (double)par5, par4, par5);
                } catch (Throwable var18) {
                    throw new ReportedException(CrashReport.makeCrashReport(var18, "Rendering entity in world"));
                }

                try {
                    if (!this.renderOutlines && TargetHUDMod.renderLayers) {
                        var11.doRenderShadowAndFire(par0, par1, par3, (double)par5, par4, par5);
                    }
                } catch (Throwable var17) {
                    throw new ReportedException(CrashReport.makeCrashReport(var17, "Post-rendering entity in world"));
                }

                if (this.debugBoundingBox && !par0.isInvisible() && !par6) {
                    try {
                        this.renderDebugBoundingBox(par0, par1, par3, (double)par5, par4, par5);
                    } catch (Throwable var16) {
                        throw new ReportedException(
                            CrashReport.makeCrashReport(var16, "Rendering entity hitbox in world")
                        );
                    }
                }
            } else if (this.renderEngine != null) {
                return false;
            }

            return true;
        } catch (Throwable var19) {
            CrashReport var13 = CrashReport.makeCrashReport(var19, "Rendering entity in world");
            CrashReportCategory var14 = var13.makeCategory("Entity being rendered");
            par0.addEntityCrashInfo(var14);
            CrashReportCategory var15 = var13.makeCategory("Renderer details");
            var15.addCrashSection("Assigned renderer", var11);
            var15.addCrashSection("Location", CrashReportCategory.getCoordinateInfo(par1, par3, (double)par5));
            var15.addCrashSection("Rotation", par4);
            var15.addCrashSection("Delta", par5);
            throw new ReportedException(var13);
        }
    }

    private void renderDebugBoundingBox(Entity par0, double par1, double par2, double par3, float par4, float par5) {
        if (!Shaders.isShadowPass) {
            GlStateManager.depthMask(false);
            GlStateManager.disableTexture2D();
            GlStateManager.disableLighting();
            GlStateManager.disableCull();
            GlStateManager.disableBlend();
            float var10 = par0.width / 2.0F;
            AxisAlignedBB var11 = par0.getEntityBoundingBox();
            AxisAlignedBB var12 = new AxisAlignedBB(
                var11.minX - par0.posX + par1,
                var11.minY - par0.posY + par3,
                var11.minZ - par0.posZ + par5,
                var11.maxX - par0.posX + par1,
                var11.maxY - par0.posY + par3,
                var11.maxZ - par0.posZ + par5
            );
            RenderGlobal.drawOutlinedBoundingBox(var12, 255, 255, 255, 255);
            if (par0 instanceof EntityLivingBase) {
                float var13 = 0.01F;
                RenderGlobal.drawOutlinedBoundingBox(
                    new AxisAlignedBB(
                        par1 - var10,
                        par3 + par0.getEyeHeight() - 0.01F,
                        par5 - var10,
                        par1 + var10,
                        par3 + par0.getEyeHeight() + 0.01F,
                        par5 + var10
                    ),
                    255,
                    0,
                    0,
                    255
                );
            }

            Tessellator var16 = Tessellator.getInstance();
            WorldRenderer var14 = var16.getWorldRenderer();
            Vec3 var15 = par0.getLook(par5);
            var14.begin(3, DefaultVertexFormats.POSITION_COLOR);
            var14.pos(par1, par3 + par0.getEyeHeight(), (double)par5).color(0, 0, 255, 255).endVertex();
            var14.pos(
                    par1 + var15.xCoord * 2.0,
                    par3 + par0.getEyeHeight() + var15.yCoord * 2.0,
                    par5 + var15.zCoord * 2.0
                )
                .color(0, 0, 255, 255)
                .endVertex();
            var16.draw();
            GlStateManager.enableTexture2D();
            GlStateManager.enableLighting();
            GlStateManager.enableCull();
            GlStateManager.disableBlend();
            GlStateManager.depthMask(true);
        }
    }

    public void set(World par0) {
        this.worldObj = par0;
    }

    public double getDistanceToCamera(double par0, double par1, double par2) {
        double var7 = par0 - this.viewerPosX;
        double var9 = par2 - this.viewerPosY;
        double var11 = par2 - this.viewerPosZ;
        return var7 * var7 + var9 * var9 + var11 * var11;
    }

    public IFontRenderer getFontRenderer() {
        return this.textRenderer;
    }

    public void setRenderOutlines(boolean par0) {
        this.renderOutlines = par0;
    }

    public Map<Class, Render> getEntityRenderMap() {
        return this.entityRenderMap;
    }

    public void setEntityRenderMap(Map par0) {
        this.entityRenderMap = par0;
    }

    public Map<String, RenderPlayer> getSkinMap() {
        return Collections.unmodifiableMap(this.skinMap);
    }
}
