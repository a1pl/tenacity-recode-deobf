package net.minecraft.client.renderer.tileentity;

import dev.tenacity.module.impl.mods.EntityCulling;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureCompass;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemSkull;
import net.minecraft.item.ItemStack;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.MapData;
import net.optifine.shaders.Shaders;
import org.lwjgl.opengl.GL11;

public class RenderItemFrame extends Render<EntityItemFrame> {
    private static final ResourceLocation mapBackgroundTextures = new ResourceLocation(
        "textures/map/map_background.png"
    );
    private final Minecraft mc = Minecraft.getMinecraft();
    private final ModelResourceLocation itemFrameModel = new ModelResourceLocation("item_frame", "normal");
    private final ModelResourceLocation mapModel = new ModelResourceLocation("item_frame", "map");
    private final RenderItem itemRenderer;
    private static double itemRenderDistanceSq = 4096.0;

    public RenderItemFrame(RenderManager par0, RenderItem par1) {
        super(par0);
        this.itemRenderer = par1;
    }

    public void doRender(EntityItemFrame par0, double par1, double par2, double par3, float par4, float par5) {
        if (!EntityCulling.renderItem(par0)) {
            GlStateManager.pushMatrix();
            BlockPos var10 = par0.getHangingPosition();
            double var11 = var10.getX() - par0.posX + par1;
            double var13 = var10.getY() - par0.posY + par3;
            double var15 = var10.getZ() - par0.posZ + par5;
            GlStateManager.translate(var11 + 0.5, var13 + 0.5, var15 + 0.5);
            GlStateManager.rotate(180.0F - par0.rotationYaw, 0.0F, 1.0F, 0.0F);
            this.renderManager.renderEngine.bindTexture(TextureMap.locationBlocksTexture);
            BlockRendererDispatcher var17 = this.mc.getBlockRendererDispatcher();
            ModelManager var18 = var17.getBlockModelShapes().getModelManager();
            IBakedModel var19;
            if (par0.getDisplayedItem() != null && par0.getDisplayedItem().getItem() == Items.filled_map) {
                var19 = var18.getModel(this.mapModel);
            } else {
                var19 = var18.getModel(this.itemFrameModel);
            }

            GlStateManager.pushMatrix();
            GlStateManager.translate(-0.5F, -0.5F, -0.5F);
            var17.getBlockModelRenderer().renderModelBrightnessColor(var19, 1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.popMatrix();
            GlStateManager.translate(0.0F, 0.0F, 0.4375F);
            this.renderItem(par0);
            GlStateManager.popMatrix();
            this.renderName(
                par0,
                par1 + par0.facingDirection.getFrontOffsetX() * 0.3F,
                par3 - 0.25,
                par5 + par0.facingDirection.getFrontOffsetZ() * 0.3F
            );
        }
    }

    protected ResourceLocation getEntityTexture(EntityItemFrame par0) {
        return null;
    }

    private void renderItem(EntityItemFrame par0) {
        ItemStack var2 = par0.getDisplayedItem();
        if (var2 != null) {
            if (!this.isRenderItem(par0)) {
                return;
            }

            if (!Config.zoomMode) {
                EntityPlayerSP var3 = this.mc.thePlayer;
                double var4 = par0.getDistanceSq(var3.posX, var3.posY, var3.posZ);
                if (var4 > 4096.0) {
                    return;
                }
            }

            EntityItem var12 = new EntityItem(par0.worldObj, 0.0, 0.0, 0.0, var2);
            Item var13 = var12.getEntityItem().getItem();
            var12.getEntityItem().stackSize = 1;
            var12.hoverStart = 0.0F;
            GlStateManager.pushMatrix();
            GlStateManager.disableLighting();
            int var5 = par0.getRotation();
            if (var13 instanceof ItemMap) {
                var5 = var5 % 4 * 2;
            }

            GlStateManager.rotate(var5 * 360.0F / 8.0F, 0.0F, 0.0F, 1.0F);
            if (var13 instanceof ItemMap) {
                this.renderManager.renderEngine.bindTexture(mapBackgroundTextures);
                GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
                float var14 = 0.0078125F;
                GlStateManager.scale(var14, var14, var14);
                GlStateManager.translate(-64.0F, -64.0F, 0.0F);
                MapData var15 = Items.filled_map.getMapData(var12.getEntityItem(), par0.worldObj);
                GlStateManager.translate(0.0F, 0.0F, -1.0F);
                if (var15 != null) {
                    this.mc.entityRenderer.getMapItemRenderer().renderMap(var15, true);
                }
            } else {
                TextureAtlasSprite var6 = null;
                if (var13 == Items.compass) {
                    var6 = this.mc.getTextureMapBlocks().getAtlasSprite(TextureCompass.locationSprite);
                    this.mc.getTextureManager().bindTexture(TextureMap.locationBlocksTexture);
                    if (var6 instanceof TextureCompass) {
                        TextureCompass var7 = (TextureCompass)var6;
                        double var8 = var7.currentAngle;
                        double var10 = var7.angleDelta;
                        var7.currentAngle = 0.0;
                        var7.angleDelta = 0.0;
                        var7.updateCompass(
                            par0.worldObj,
                            par0.posX,
                            par0.posZ,
                            MathHelper.wrapAngleTo180_float(180 + par0.facingDirection.getHorizontalIndex() * 90),
                            false,
                            true
                        );
                        var7.currentAngle = var8;
                        var7.angleDelta = var10;
                    } else {
                        var6 = null;
                    }
                }

                GlStateManager.scale(0.5F, 0.5F, 0.5F);
                if (!this.itemRenderer.shouldRenderItemIn3D(var12.getEntityItem()) || var13 instanceof ItemSkull) {
                    GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
                }

                GlStateManager.pushAttrib();
                RenderHelper.enableStandardItemLighting();
                this.itemRenderer.renderItem(var12.getEntityItem(), ItemCameraTransforms.TransformType.FIXED);
                RenderHelper.disableStandardItemLighting();
                GlStateManager.popAttrib();
                if (var6 != null && var6.getFrameCount() > 0) {
                    var6.updateAnimation();
                }
            }

            GlStateManager.enableLighting();
            GlStateManager.popMatrix();
        }
    }

    protected void renderName(EntityItemFrame par0, double par1, double par2, double par3) {
        if (Minecraft.isGuiEnabled()
            && par0.getDisplayedItem() != null
            && par0.getDisplayedItem().hasDisplayName()
            && this.renderManager.pointedEntity == par0) {
            float var8 = 1.6F;
            float var9 = 0.016666668F * var8;
            double var10 = par0.getDistanceSqToEntity(this.renderManager.livingPlayer);
            float var12 = par0.isSneaking() ? 32.0F : 64.0F;
            if (var10 < var12 * var12) {
                String var13 = par0.getDisplayedItem().getDisplayName();
                if (par0.isSneaking()) {
                    IFontRenderer var14 = this.getFontRendererFromRenderManager();
                    GlStateManager.pushMatrix();
                    GlStateManager.translate((float)par1 + 0.0F, (float)par3 + par0.height + 0.5F, (float)par3);
                    GL11.glNormal3f(0.0F, 1.0F, 0.0F);
                    GlStateManager.rotate(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
                    GlStateManager.rotate(this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
                    GlStateManager.scale(-var9, -var9, var9);
                    GlStateManager.disableLighting();
                    GlStateManager.translate(0.0F, 0.25F / var9, 0.0F);
                    GlStateManager.depthMask(false);
                    GlStateManager.enableBlend();
                    GlStateManager.blendFunc(770, 771);
                    Tessellator var15 = Tessellator.getInstance();
                    WorldRenderer var16 = var15.getWorldRenderer();
                    int var17 = (int)(var14.getStringWidth(var13) / 2.0F);
                    GlStateManager.disableTexture2D();
                    var16.begin(7, DefaultVertexFormats.POSITION_COLOR);
                    var16.pos(-var17 - 1, -1.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                    var16.pos(-var17 - 1, 8.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                    var16.pos(var17 + 1, 8.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                    var16.pos(var17 + 1, -1.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
                    var15.draw();
                    GlStateManager.enableTexture2D();
                    GlStateManager.depthMask(true);
                    var14.drawString(var13, -var14.getStringWidth(var13) / 2.0F, 0.0F, 553648127);
                    GlStateManager.enableLighting();
                    GlStateManager.disableBlend();
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    GlStateManager.popMatrix();
                } else {
                    this.renderLivingLabel(par0, var13, par1, par3, par3, 64);
                }
            }
        }
    }

    private boolean isRenderItem(EntityItemFrame par0) {
        if (Shaders.isShadowPass) {
            return false;
        }

        if (!Config.zoomMode) {
            Entity var2 = this.mc.getRenderViewEntity();
            double var3 = par0.getDistanceSq(var2.posX, var2.posY, var2.posZ);
            if (var3 > itemRenderDistanceSq) {
                return false;
            }
        }

        return true;
    }

    public static void updateItemRenderDistance() {
        Minecraft var0 = Config.getMinecraft();
        double var1 = Config.limit(var0.gameSettings.fovSetting, 1.0F, 120.0F);
        double var3 = Math.max(6.0 * var0.displayHeight / var1, 16.0);
        itemRenderDistanceSq = var3 * var3;
    }
}
