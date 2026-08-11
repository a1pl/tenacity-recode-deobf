package net.minecraft.client.renderer.tileentity;

import dev.tenacity.event.impl.render.RenderChestEvent;
import dev.tenacity.Client;
import java.util.Calendar;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.model.ModelLargeChest;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.ResourceLocation;

public class TileEntityChestRenderer extends TileEntitySpecialRenderer<TileEntityChest> {
    private static final ResourceLocation textureTrappedDouble = new ResourceLocation(
        "textures/entity/chest/trapped_double.png"
    );
    private static final ResourceLocation textureChristmasDouble = new ResourceLocation(
        "textures/entity/chest/christmas_double.png"
    );
    private static final ResourceLocation textureNormalDouble = new ResourceLocation(
        "textures/entity/chest/normal_double.png"
    );
    private static final ResourceLocation textureTrapped = new ResourceLocation("textures/entity/chest/trapped.png");
    private static final ResourceLocation textureChristmas = new ResourceLocation("textures/entity/chest/christmas.png");
    private static final ResourceLocation textureNormal = new ResourceLocation("textures/entity/chest/normal.png");
    private ModelChest simpleChest = new ModelChest();
    private ModelChest largeChest = new ModelLargeChest();
    private boolean isChristmas;
    public static boolean renderingInInventory = false;

    public TileEntityChestRenderer() {
        Calendar var1 = Calendar.getInstance();
        if (var1.get(2) + 1 == 12 && var1.get(5) >= 24 && var1.get(5) <= 26) {
            this.isChristmas = true;
        }
    }

    public void renderTileEntityAt(TileEntityChest par0, double par1, double par2, double par3, float par4, int par5) {
        GlStateManager.enableDepth();
        GlStateManager.depthFunc(515);
        GlStateManager.depthMask(true);
        int var10;
        if (!par0.hasWorldObj()) {
            var10 = 0;
        } else {
            Block var11 = par0.getBlockType();
            var10 = par0.getBlockMetadata();
            if (var11 instanceof BlockChest && var10 == 0) {
                ((BlockChest)var11)
                    .checkForSurroundingChests(
                        par0.getWorld(), par0.getPos(), par0.getWorld().getBlockState(par0.getPos())
                    );
                var10 = par0.getBlockMetadata();
            }

            par0.checkForAdjacentChests();
        }

        if (par0.adjacentChestZNeg == null && par0.adjacentChestXNeg == null) {
            ModelChest var15;
            if (par0.adjacentChestXPos == null && par0.adjacentChestZPos == null) {
                var15 = this.simpleChest;
                if (par5 >= 0) {
                    this.bindTexture(DESTROY_STAGES[par5]);
                    GlStateManager.matrixMode(5890);
                    GlStateManager.pushMatrix();
                    GlStateManager.scale(4.0F, 4.0F, 1.0F);
                    GlStateManager.translate(0.0625F, 0.0625F, 0.0625F);
                    GlStateManager.matrixMode(5888);
                } else if (this.isChristmas) {
                    this.bindTexture(textureChristmas);
                } else if (par0.getChestType() == 1) {
                    this.bindTexture(textureTrapped);
                } else {
                    this.bindTexture(textureNormal);
                }
            } else {
                var15 = this.largeChest;
                if (par5 >= 0) {
                    this.bindTexture(DESTROY_STAGES[par5]);
                    GlStateManager.matrixMode(5890);
                    GlStateManager.pushMatrix();
                    GlStateManager.scale(8.0F, 4.0F, 1.0F);
                    GlStateManager.translate(0.0625F, 0.0625F, 0.0625F);
                    GlStateManager.matrixMode(5888);
                } else if (this.isChristmas) {
                    this.bindTexture(textureChristmasDouble);
                } else if (par0.getChestType() == 1) {
                    this.bindTexture(textureTrappedDouble);
                } else {
                    this.bindTexture(textureNormalDouble);
                }
            }

            GlStateManager.pushMatrix();
            GlStateManager.enableRescaleNormal();
            if (par5 < 0) {
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            }

            GlStateManager.translate((float)par1, (float)par3 + 1.0F, (float)par5 + 1.0F);
            GlStateManager.scale(1.0F, -1.0F, -1.0F);
            GlStateManager.translate(0.5F, 0.5F, 0.5F);
            short var12 = 0;
            if (var10 == 2) {
                var12 = 180;
            }

            if (var10 == 3) {
                var12 = 0;
            }

            if (var10 == 4) {
                var12 = 90;
            }

            if (var10 == 5) {
                var12 = -90;
            }

            if (var10 == 2 && par0.adjacentChestXPos != null) {
                GlStateManager.translate(1.0F, 0.0F, 0.0F);
            }

            if (var10 == 5 && par0.adjacentChestZPos != null) {
                GlStateManager.translate(0.0F, 0.0F, -1.0F);
            }

            GlStateManager.rotate(var12, 0.0F, 1.0F, 0.0F);
            GlStateManager.translate(-0.5F, -0.5F, -0.5F);
            float var13 = par0.prevLidAngle + (par0.lidAngle - par0.prevLidAngle) * par4;
            if (par0.adjacentChestZNeg != null) {
                float var14 = par0.adjacentChestZNeg.prevLidAngle
                    + (par0.adjacentChestZNeg.lidAngle - par0.adjacentChestZNeg.prevLidAngle) * par4;
                if (var14 > var13) {
                    var13 = var14;
                }
            }

            if (par0.adjacentChestXNeg != null) {
                float var18 = par0.adjacentChestXNeg.prevLidAngle
                    + (par0.adjacentChestXNeg.lidAngle - par0.adjacentChestXNeg.prevLidAngle) * par4;
                if (var18 > var13) {
                    var13 = var18;
                }
            }

            var13 = 1.0F - var13;
            var13 = 1.0F - var13 * var13 * var13;
            var15.chestLid.rotateAngleX = -(var13 * (float) Math.PI / 2.0F);
            if (!renderingInInventory) {
                RenderChestEvent var19 = new RenderChestEvent(par0, var15::renderAll);
                Client.INSTANCE.getEventProtocol().handleEvent(var19);
                if (!var19.isCancelled()) {
                    var19.drawChest();
                }
            } else {
                var15.renderAll();
            }

            GlStateManager.disableRescaleNormal();
            GlStateManager.popMatrix();
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (par5 >= 0) {
                GlStateManager.matrixMode(5890);
                GlStateManager.popMatrix();
                GlStateManager.matrixMode(5888);
            }
        }
    }
}
