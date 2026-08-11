package net.minecraft.client.renderer.tileentity;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.tileentity.TileEntityEndPortal;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.tileentity.TileEntityPiston;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ReportedException;
import net.minecraft.world.World;
import net.optifine.EmissiveTextures;

public class TileEntityRendererDispatcher {
    public Map<Class, TileEntitySpecialRenderer> mapSpecialRenderers = Maps.newHashMap();
    public static TileEntityRendererDispatcher instance = new TileEntityRendererDispatcher();
    public IFontRenderer fontRenderer;
    public static double staticPlayerX;
    public static double staticPlayerY;
    public static double staticPlayerZ;
    public TextureManager renderEngine;
    public World worldObj;
    public Entity entity;
    public float entityYaw;
    public float entityPitch;
    public double entityX;
    public double entityY;
    public double entityZ;
    public TileEntity tileEntityRendered;
    private Tessellator batchBuffer = new Tessellator(2097152);
    private boolean drawingBatch = false;

    private TileEntityRendererDispatcher() {
        this.mapSpecialRenderers.put(TileEntitySign.class, new TileEntitySignRenderer());
        this.mapSpecialRenderers.put(TileEntityMobSpawner.class, new TileEntityMobSpawnerRenderer());
        this.mapSpecialRenderers.put(TileEntityPiston.class, new TileEntityPistonRenderer());
        this.mapSpecialRenderers.put(TileEntityChest.class, new TileEntityChestRenderer());
        this.mapSpecialRenderers.put(TileEntityEnderChest.class, new TileEntityEnderChestRenderer());
        this.mapSpecialRenderers.put(TileEntityEnchantmentTable.class, new TileEntityEnchantmentTableRenderer());
        this.mapSpecialRenderers.put(TileEntityEndPortal.class, new TileEntityEndPortalRenderer());
        this.mapSpecialRenderers.put(TileEntityBeacon.class, new TileEntityBeaconRenderer());
        this.mapSpecialRenderers.put(TileEntitySkull.class, new TileEntitySkullRenderer());
        this.mapSpecialRenderers.put(TileEntityBanner.class, new TileEntityBannerRenderer());

        for (TileEntitySpecialRenderer var2 : this.mapSpecialRenderers.values()) {
            var2.setRendererDispatcher(this);
        }
    }

    public <T extends TileEntity> TileEntitySpecialRenderer<T> getSpecialRendererByClass(
        Class<? extends TileEntity> par0
    ) {
        TileEntitySpecialRenderer var2 = this.mapSpecialRenderers.get(par0);
        if (var2 == null && par0 != TileEntity.class) {
            var2 = this.getSpecialRendererByClass(par0.getSuperclass());
            this.mapSpecialRenderers.put(par0, var2);
        }

        return var2;
    }

    public <T extends TileEntity> TileEntitySpecialRenderer<T> getSpecialRenderer(TileEntity par0) {
        return par0 != null && !par0.isInvalid()
            ? this.getSpecialRendererByClass((Class<? extends TileEntity>)par0.getClass())
            : null;
    }

    public void cacheActiveRenderInfo(World par0, TextureManager par1, IFontRenderer par2, Entity par3, float par4) {
        if (this.worldObj != par0) {
            this.setWorld(par0);
        }

        this.renderEngine = par1;
        this.entity = par3;
        this.fontRenderer = par2;
        this.entityYaw = par3.prevRotationYaw + (par3.rotationYaw - par3.prevRotationYaw) * par4;
        this.entityPitch = par3.prevRotationPitch + (par3.rotationPitch - par3.prevRotationPitch) * par4;
        this.entityX = par3.lastTickPosX + (par3.posX - par3.lastTickPosX) * par4;
        this.entityY = par3.lastTickPosY + (par3.posY - par3.lastTickPosY) * par4;
        this.entityZ = par3.lastTickPosZ + (par3.posZ - par3.lastTickPosZ) * par4;
    }

    public void renderTileEntity(TileEntity par0, float par1, int par2) {
        if (par0.getDistanceSq(this.entityX, this.entityY, this.entityZ) < par0.getMaxRenderDistanceSquared()) {
            boolean var4 = true;
            if (var4) {
                RenderHelper.enableStandardItemLighting();
                int var5 = this.worldObj.getCombinedLight(par0.getPos(), 0);
                int var6 = var5 % 65536;
                int var7 = var5 / 65536;
                OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, var6 / 1.0F, var7 / 1.0F);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            }

            BlockPos var8 = par0.getPos();
            if (!this.worldObj.isBlockLoaded(var8, false)) {
                return;
            }

            if (EmissiveTextures.isActive()) {
                EmissiveTextures.beginRender();
            }

            this.renderTileEntityAt(
                par0, var8.getX() - staticPlayerX, var8.getY() - staticPlayerY, var8.getZ() - staticPlayerZ, par1, par2
            );
            if (EmissiveTextures.isActive()) {
                if (EmissiveTextures.hasEmissive()) {
                    EmissiveTextures.beginRenderEmissive();
                    this.renderTileEntityAt(
                        par0,
                        var8.getX() - staticPlayerX,
                        var8.getY() - staticPlayerY,
                        var8.getZ() - staticPlayerZ,
                        par1,
                        par2
                    );
                    EmissiveTextures.endRenderEmissive();
                }

                EmissiveTextures.endRender();
            }
        }
    }

    public void renderTileEntityAt(TileEntity par0, double par1, double par2, double par3, float par4) {
        this.renderTileEntityAt(par0, par1, par3, par3, par4, -1);
    }

    public void renderTileEntityAt(TileEntity par0, double par1, double par2, double par3, float par4, int par5) {
        TileEntitySpecialRenderer var10 = this.getSpecialRenderer(par0);
        if (var10 != null) {
            try {
                this.tileEntityRendered = par0;
                var10.renderTileEntityAt(par0, par1, par3, (double)par5, par4, par5);
                this.tileEntityRendered = null;
            } catch (Throwable var14) {
                CrashReport var12 = CrashReport.makeCrashReport(var14, "Rendering Block Entity");
                CrashReportCategory var13 = var12.makeCategory("Block Entity Details");
                par0.addInfoToCrashReport(var13);
                throw new ReportedException(var12);
            }
        }
    }

    public void setWorld(World par0) {
        this.worldObj = par0;
    }

    public IFontRenderer getFontRenderer() {
        return this.fontRenderer;
    }

    public void preDrawBatch() {
        this.batchBuffer.getWorldRenderer().begin(7, DefaultVertexFormats.BLOCK);
        this.drawingBatch = true;
    }

    public void drawBatch(int par0) {
        this.renderEngine.bindTexture(TextureMap.locationBlocksTexture);
        RenderHelper.disableStandardItemLighting();
        GlStateManager.blendFunc(770, 771);
        GlStateManager.enableBlend();
        GlStateManager.disableCull();
        if (Minecraft.isAmbientOcclusionEnabled()) {
            GlStateManager.shadeModel(7425);
        } else {
            GlStateManager.shadeModel(7424);
        }

        if (par0 > 0) {
            this.batchBuffer
                .getWorldRenderer()
                .sortVertexData((float)staticPlayerX, (float)staticPlayerY, (float)staticPlayerZ);
        }

        this.batchBuffer.draw();
        RenderHelper.enableStandardItemLighting();
        this.drawingBatch = false;
    }
}
