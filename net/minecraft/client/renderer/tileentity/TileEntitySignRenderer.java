package net.minecraft.client.renderer.tileentity;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiUtilRenderComponents;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.client.model.ModelSign;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.optifine.CustomColors;
import net.optifine.shaders.Shaders;
import org.lwjgl.opengl.GL11;

public class TileEntitySignRenderer extends TileEntitySpecialRenderer<TileEntitySign> {
    private static final ResourceLocation SIGN_TEXTURE = new ResourceLocation("textures/entity/sign.png");
    private final ModelSign model = new ModelSign();
    private static double textRenderDistanceSq = 4096.0;

    public void renderTileEntityAt(TileEntitySign par0, double par1, double par2, double par3, float par4, int par5) {
        Block var10 = par0.getBlockType();
        GlStateManager.pushMatrix();
        float var11 = 0.6666667F;
        if (var10 == Blocks.standing_sign) {
            GlStateManager.translate((float)par1 + 0.5F, (float)par3 + 0.75F * var11, (float)par5 + 0.5F);
            float var12 = par0.getBlockMetadata() * 360 / 16.0F;
            GlStateManager.rotate(-var12, 0.0F, 1.0F, 0.0F);
            this.model.signStick.showModel = true;
        } else {
            int var19 = par0.getBlockMetadata();
            float var13 = 0.0F;
            if (var19 == 2) {
                var13 = 180.0F;
            }

            if (var19 == 4) {
                var13 = 90.0F;
            }

            if (var19 == 5) {
                var13 = -90.0F;
            }

            GlStateManager.translate((float)par1 + 0.5F, (float)par3 + 0.75F * var11, (float)par5 + 0.5F);
            GlStateManager.rotate(-var13, 0.0F, 1.0F, 0.0F);
            GlStateManager.translate(0.0F, -0.3125F, -0.4375F);
            this.model.signStick.showModel = false;
        }

        if (par5 >= 0) {
            this.bindTexture(DESTROY_STAGES[par5]);
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.scale(4.0F, 2.0F, 1.0F);
            GlStateManager.translate(0.0625F, 0.0625F, 0.0625F);
            GlStateManager.matrixMode(5888);
        } else {
            this.bindTexture(SIGN_TEXTURE);
        }

        GlStateManager.enableRescaleNormal();
        GlStateManager.pushMatrix();
        GlStateManager.scale(var11, -var11, -var11);
        this.model.renderSign();
        GlStateManager.popMatrix();
        if (isRenderText(par0)) {
            IFontRenderer var20 = this.getFontRenderer();
            float var21 = 0.015625F * var11;
            GlStateManager.translate(0.0F, 0.5F * var11, 0.07F * var11);
            GlStateManager.scale(var21, -var21, var21);
            GL11.glNormal3f(0.0F, 0.0F, -1.0F * var21);
            GlStateManager.depthMask(false);
            int var14 = 0;
            if (Config.isCustomColors()) {
                var14 = CustomColors.getSignTextColor(var14);
            }

            if (par5 < 0) {
                for (int var15 = 0; var15 < par0.signText.length; var15++) {
                    if (par0.signText[var15] != null) {
                        IChatComponent var16 = par0.signText[var15];
                        List var17 = GuiUtilRenderComponents.splitText(var16, 90, var20, false, true);
                        String var18 = var17 != null && var17.size() > 0
                            ? ((IChatComponent)var17.get(0)).getFormattedText()
                            : "";
                        if (var15 == par0.lineBeingEdited) {
                            var18 = "> " + var18 + " <";
                            var20.drawString(
                                var18,
                                -var20.getStringWidth(var18) / 2.0F,
                                var15 * 10 - par0.signText.length * 5,
                                var14
                            );
                        } else {
                            var20.drawString(
                                var18,
                                -var20.getStringWidth(var18) / 2.0F,
                                var15 * 10 - par0.signText.length * 5,
                                var14
                            );
                        }
                    }
                }
            }
        }

        GlStateManager.depthMask(true);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.popMatrix();
        if (par5 >= 0) {
            GlStateManager.matrixMode(5890);
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5888);
        }
    }

    private static boolean isRenderText(TileEntitySign par0) {
        if (Shaders.isShadowPass) {
            return false;
        }

        if (Config.getMinecraft().currentScreen instanceof GuiEditSign) {
            return true;
        }

        if (!Config.zoomMode && par0.lineBeingEdited < 0) {
            Entity var1 = Config.getMinecraft().getRenderViewEntity();
            double var2 = par0.getDistanceSq(var1.posX, var1.posY, var1.posZ);
            if (var2 > textRenderDistanceSq) {
                return false;
            }
        }

        return true;
    }

    public static void updateTextRenderDistance() {
        Minecraft var0 = Config.getMinecraft();
        double var1 = Config.limit(var0.gameSettings.fovSetting, 1.0F, 120.0F);
        double var3 = Math.max(1.5 * var0.displayHeight / var1, 16.0);
        textRenderDistanceSq = var3 * var3;
    }
}
