package net.minecraft.client.renderer.entity;

import dev.tenacity.module.impl.display.TargetHUDMod;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.src.Config;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.optifine.entity.model.IEntityRenderer;
import net.optifine.shaders.Shaders;
import org.lwjgl.opengl.GL11;

public abstract class Render<T extends Entity> implements IEntityRenderer {
    private static final ResourceLocation shadowTextures = new ResourceLocation("textures/misc/shadow.png");
    protected final RenderManager renderManager;
    public float shadowSize;
    public boolean shouldRenderNameTags = true;
    protected float shadowOpaque = 1.0F;
    private Class entityClass = null;
    private ResourceLocation locationTextureCustom = null;

    protected Render(RenderManager par0) {
        this.renderManager = par0;
    }

    public boolean shouldRender(T par0, ICamera par1, double par2, double par3, double par4) {
        AxisAlignedBB var9 = par0.getEntityBoundingBox();
        if (var9.hasNaN() || var9.getAverageEdgeLength() == 0.0) {
            var9 = new AxisAlignedBB(
                par0.posX - 2.0, par0.posY - 2.0, par0.posZ - 2.0, par0.posX + 2.0, par0.posY + 2.0, par0.posZ + 2.0
            );
        }

        return par0.isInRangeToRender3d(par2, par4, par4)
            && (par0.ignoreFrustumCheck || par1.isBoundingBoxInFrustum(var9));
    }

    public void doRender(T par0, double par1, double par2, double par3, float par4, float par5) {
        if (this.shouldRenderNameTags && TargetHUDMod.renderLayers) {
            this.renderName((T)par0, par1, par3, (double)par5);
        }
    }

    protected void renderName(T par0, double par1, double par2, double par3) {
        if (this.canRenderName((T)par0)) {
            this.renderLivingLabel((T)par0, par0.getDisplayName().getFormattedText(), par1, par3, par3, 64);
        }
    }

    protected boolean canRenderName(T par0) {
        return par0.getAlwaysRenderNameTagForRender() && par0.hasCustomName();
    }

    protected void renderOffsetLivingLabel(
        T par0, double par1, double par2, double par3, String par4, float par5, double par6
    ) {
        this.renderLivingLabel((T)par0, par4, par1, par3, (double)par5, 64);
    }

    protected abstract ResourceLocation getEntityTexture(T par0);

    protected boolean bindEntityTexture(T par0) {
        ResourceLocation var2 = this.getEntityTexture((T)par0);
        if (this.locationTextureCustom != null) {
            var2 = this.locationTextureCustom;
        }

        if (var2 == null) {
            return false;
        }

        this.bindTexture(var2);
        return true;
    }

    public void bindTexture(ResourceLocation par0) {
        this.renderManager.renderEngine.bindTexture(par0);
    }

    private void renderEntityOnFire(Entity par0, double par1, double par2, double par3, float par4) {
        GlStateManager.disableLighting();
        TextureMap var9 = Minecraft.getMinecraft().getTextureMapBlocks();
        TextureAtlasSprite var10 = var9.getAtlasSprite("minecraft:blocks/fire_layer_0");
        TextureAtlasSprite var11 = var9.getAtlasSprite("minecraft:blocks/fire_layer_1");
        GlStateManager.pushMatrix();
        GlStateManager.translate((float)par1, (float)par3, (float)par3);
        float var12 = par0.width * 1.4F;
        GlStateManager.scale(var12, var12, var12);
        Tessellator var13 = Tessellator.getInstance();
        WorldRenderer var14 = var13.getWorldRenderer();
        float var15 = 0.5F;
        float var16 = 0.0F;
        float var17 = par0.height / var12;
        float var18 = (float)(par0.posY - par0.getEntityBoundingBox().minY);
        GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
        GlStateManager.translate(0.0F, 0.0F, -0.3F + (int)var17 * 0.02F);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        float var19 = 0.0F;
        int var20 = 0;
        boolean var21 = Config.isMultiTexture();
        if (var21) {
            var14.setBlockLayer(EnumWorldBlockLayer.SOLID);
        }

        var14.begin(7, DefaultVertexFormats.POSITION_TEX);

        while (var17 > 0.0F) {
            TextureAtlasSprite var22 = var20 % 2 == 0 ? var10 : var11;
            var14.setSprite(var22);
            this.bindTexture(TextureMap.locationBlocksTexture);
            float var23 = var22.getMinU();
            float var24 = var22.getMinV();
            float var25 = var22.getMaxU();
            float var26 = var22.getMaxV();
            if (var20 / 2 % 2 == 0) {
                float var27 = var25;
                var25 = var23;
                var23 = var27;
            }

            var14.pos(var15 - var16, 0.0F - var18, var19).tex(var25, var26).endVertex();
            var14.pos(-var15 - var16, 0.0F - var18, var19).tex(var23, var26).endVertex();
            var14.pos(-var15 - var16, 1.4F - var18, var19).tex(var23, var24).endVertex();
            var14.pos(var15 - var16, 1.4F - var18, var19).tex(var25, var24).endVertex();
            var17 -= 0.45F;
            var18 -= 0.45F;
            var15 *= 0.9F;
            var19 += 0.03F;
            var20++;
        }

        var13.draw();
        if (var21) {
            var14.setBlockLayer((EnumWorldBlockLayer)null);
            GlStateManager.bindCurrentTexture();
        }

        GlStateManager.popMatrix();
        GlStateManager.enableLighting();
    }

    private void renderShadow(Entity par0, double par1, double par2, double par3, float par4, float par5) {
        if (!Config.isShaders() || !Shaders.shouldSkipDefaultShadow) {
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 771);
            this.renderManager.renderEngine.bindTexture(shadowTextures);
            World var10 = this.getWorldFromRenderManager();
            GlStateManager.depthMask(false);
            float var11 = this.shadowSize;
            if (par0 instanceof EntityLiving) {
                EntityLiving var12 = (EntityLiving)par0;
                var11 *= var12.getRenderSizeModifier();
                if (var12.isChild()) {
                    var11 *= 0.5F;
                }
            }

            double var35 = par0.lastTickPosX + (par0.posX - par0.lastTickPosX) * par5;
            double var14 = par0.lastTickPosY + (par0.posY - par0.lastTickPosY) * par5;
            double var16 = par0.lastTickPosZ + (par0.posZ - par0.lastTickPosZ) * par5;
            int var18 = MathHelper.floor_double(var35 - var11);
            int var19 = MathHelper.floor_double(var35 + var11);
            int var20 = MathHelper.floor_double(var14 - var11);
            int var21 = MathHelper.floor_double(var14);
            int var22 = MathHelper.floor_double(var16 - var11);
            int var23 = MathHelper.floor_double(var16 + var11);
            double var24 = par1 - var35;
            double var26 = par3 - var14;
            double var28 = par5 - var16;
            Tessellator var30 = Tessellator.getInstance();
            WorldRenderer var31 = var30.getWorldRenderer();
            var31.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);

            for (BlockPos var33 : BlockPos.getAllInBoxMutable(
                new BlockPos(var18, var20, var22), new BlockPos(var19, var21, var23)
            )) {
                Block var34 = var10.getBlockState(var33.down()).getBlock();
                if (var34.getRenderType() != -1 && var10.getLightFromNeighbors(var33) > 3) {
                    this.renderShadowBlock(var34, par1, par3, (double)par5, var33, par4, var11, var24, var26, var28);
                }
            }

            var30.draw();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableBlend();
            GlStateManager.depthMask(true);
        }
    }

    private World getWorldFromRenderManager() {
        return this.renderManager.worldObj;
    }

    private void renderShadowBlock(
        Block par0,
        double par1,
        double par2,
        double par3,
        BlockPos par4,
        float par5,
        float par6,
        double par7,
        double par8,
        double par9
    ) {
        if (par0.isFullCube()) {
            Tessellator var17 = Tessellator.getInstance();
            WorldRenderer var18 = var17.getWorldRenderer();
            double var19 = (par8 - (par3 - (par7.getY() + par8)) / 2.0)
                * 0.5
                * this.getWorldFromRenderManager().getLightBrightness(par7);
            if (var19 >= 0.0) {
                if (var19 > 1.0) {
                    var19 = 1.0;
                }

                double var21 = par7.getX() + par0.getBlockBoundsMinX() + par7;
                double var23 = par7.getX() + par0.getBlockBoundsMaxX() + par7;
                double var25 = par7.getY() + par0.getBlockBoundsMinY() + par8 + 0.015625;
                double var27 = par7.getZ() + par0.getBlockBoundsMinZ() + par9;
                double var29 = par7.getZ() + par0.getBlockBoundsMaxZ() + par9;
                float var31 = (float)((par1 - var21) / 2.0 / par9 + 0.5);
                float var32 = (float)((par1 - var23) / 2.0 / par9 + 0.5);
                float var33 = (float)((par5 - var27) / 2.0 / par9 + 0.5);
                float var34 = (float)((par5 - var29) / 2.0 / par9 + 0.5);
                var18.pos(var21, var25, var27).tex(var31, var33).color(1.0F, 1.0F, 1.0F, (float)var19).endVertex();
                var18.pos(var21, var25, var29).tex(var31, var34).color(1.0F, 1.0F, 1.0F, (float)var19).endVertex();
                var18.pos(var23, var25, var29).tex(var32, var34).color(1.0F, 1.0F, 1.0F, (float)var19).endVertex();
                var18.pos(var23, var25, var27).tex(var32, var33).color(1.0F, 1.0F, 1.0F, (float)var19).endVertex();
            }
        }
    }

    public static void renderOffsetAABB(AxisAlignedBB par0, double par1, double par2, double par3) {
        GlStateManager.disableTexture2D();
        Tessellator var7 = Tessellator.getInstance();
        WorldRenderer var8 = var7.getWorldRenderer();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        var8.setTranslation(par1, par3, par3);
        var8.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        var8.pos(par0.minX, par0.maxY, par0.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
        var8.pos(par0.maxX, par0.maxY, par0.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
        var8.pos(par0.maxX, par0.minY, par0.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
        var8.pos(par0.minX, par0.minY, par0.minZ).normal(0.0F, 0.0F, -1.0F).endVertex();
        var8.pos(par0.minX, par0.minY, par0.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
        var8.pos(par0.maxX, par0.minY, par0.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
        var8.pos(par0.maxX, par0.maxY, par0.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
        var8.pos(par0.minX, par0.maxY, par0.maxZ).normal(0.0F, 0.0F, 1.0F).endVertex();
        var8.pos(par0.minX, par0.minY, par0.minZ).normal(0.0F, -1.0F, 0.0F).endVertex();
        var8.pos(par0.maxX, par0.minY, par0.minZ).normal(0.0F, -1.0F, 0.0F).endVertex();
        var8.pos(par0.maxX, par0.minY, par0.maxZ).normal(0.0F, -1.0F, 0.0F).endVertex();
        var8.pos(par0.minX, par0.minY, par0.maxZ).normal(0.0F, -1.0F, 0.0F).endVertex();
        var8.pos(par0.minX, par0.maxY, par0.maxZ).normal(0.0F, 1.0F, 0.0F).endVertex();
        var8.pos(par0.maxX, par0.maxY, par0.maxZ).normal(0.0F, 1.0F, 0.0F).endVertex();
        var8.pos(par0.maxX, par0.maxY, par0.minZ).normal(0.0F, 1.0F, 0.0F).endVertex();
        var8.pos(par0.minX, par0.maxY, par0.minZ).normal(0.0F, 1.0F, 0.0F).endVertex();
        var8.pos(par0.minX, par0.minY, par0.maxZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
        var8.pos(par0.minX, par0.maxY, par0.maxZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
        var8.pos(par0.minX, par0.maxY, par0.minZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
        var8.pos(par0.minX, par0.minY, par0.minZ).normal(-1.0F, 0.0F, 0.0F).endVertex();
        var8.pos(par0.maxX, par0.minY, par0.minZ).normal(1.0F, 0.0F, 0.0F).endVertex();
        var8.pos(par0.maxX, par0.maxY, par0.minZ).normal(1.0F, 0.0F, 0.0F).endVertex();
        var8.pos(par0.maxX, par0.maxY, par0.maxZ).normal(1.0F, 0.0F, 0.0F).endVertex();
        var8.pos(par0.maxX, par0.minY, par0.maxZ).normal(1.0F, 0.0F, 0.0F).endVertex();
        var7.draw();
        var8.setTranslation(0.0, 0.0, 0.0);
        GlStateManager.enableTexture2D();
    }

    public void doRenderShadowAndFire(Entity par0, double par1, double par2, double par3, float par4, float par5) {
        if (this.renderManager.options != null) {
            if (this.renderManager.options.entityShadows
                && this.shadowSize > 0.0F
                && !par0.isInvisible()
                && this.renderManager.isRenderShadow()) {
                double var10 = this.renderManager.getDistanceToCamera(par0.posX, par0.posY, par0.posZ);
                float var12 = (float)((1.0 - var10 / 256.0) * this.shadowOpaque);
                if (var12 > 0.0F) {
                    this.renderShadow(par0, par1, par3, (double)par5, var12, par5);
                }
            }

            if (par0.canRenderOnFire() && (!(par0 instanceof EntityPlayer) || !((EntityPlayer)par0).isSpectator())) {
                this.renderEntityOnFire(par0, par1, par3, (double)par5, par5);
            }
        }
    }

    public IFontRenderer getFontRendererFromRenderManager() {
        return this.renderManager.getFontRenderer();
    }

    protected void renderLivingLabel(T par0, String par1, double par2, double par3, double par4, int par5) {
        double var10 = par0.getDistanceSqToEntity(this.renderManager.livingPlayer);
        if (var10 <= par5 * par5) {
            IFontRenderer var12 = this.getFontRendererFromRenderManager();
            float var13 = 1.6F;
            float var14 = 0.016666668F * var13;
            GlStateManager.pushMatrix();
            GlStateManager.translate((float)par2 + 0.0F, (float)par4 + par0.height + 0.5F, (float)par4);
            GL11.glNormal3f(0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
            GlStateManager.scale(-var14, -var14, var14);
            GlStateManager.disableLighting();
            GlStateManager.depthMask(false);
            GlStateManager.disableDepth();
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            Tessellator var15 = Tessellator.getInstance();
            WorldRenderer var16 = var15.getWorldRenderer();
            byte var17 = 0;
            if (par1.equals("deadmau5")) {
                var17 = -10;
            }

            int var18 = (int)(var12.getStringWidth(par1) / 2.0F);
            GlStateManager.disableTexture2D();
            var16.begin(7, DefaultVertexFormats.POSITION_COLOR);
            var16.pos(-var18 - 1, -1 + var17, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            var16.pos(-var18 - 1, 8 + var17, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            var16.pos(var18 + 1, 8 + var17, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            var16.pos(var18 + 1, -1 + var17, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
            var15.draw();
            GlStateManager.enableTexture2D();
            var12.drawString(par1, -var12.getStringWidth(par1) / 2.0F, var17, 553648127);
            GlStateManager.enableDepth();
            GlStateManager.depthMask(true);
            var12.drawString(par1, -var12.getStringWidth(par1) / 2.0F, var17, -1);
            GlStateManager.enableLighting();
            GlStateManager.disableBlend();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.popMatrix();
        }
    }

    public RenderManager getRenderManager() {
        return this.renderManager;
    }

    public boolean isMultipass() {
        return false;
    }

    public void renderMultipass(T par0, double par1, double par2, double par3, float par4, float par5) {
    }

    @Override
    public Class getEntityClass() {
        return this.entityClass;
    }

    @Override
    public void setEntityClass(Class par0) {
        this.entityClass = par0;
    }

    @Override
    public ResourceLocation getLocationTextureCustom() {
        return this.locationTextureCustom;
    }

    @Override
    public void setLocationTextureCustom(ResourceLocation par0) {
        this.locationTextureCustom = par0;
    }

    public static void setModelBipedMain(RenderBiped par0, ModelBiped par1) {
        par0.modelBipedMain = par1;
    }
}
