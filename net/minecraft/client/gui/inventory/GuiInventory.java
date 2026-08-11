package net.minecraft.client.gui.inventory;

import dev.tenacity.module.impl.render.GlowESP;
import dev.tenacity.module.impl.display.HUDMod;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;

public class GuiInventory extends InventoryEffectRenderer {
    private float oldMouseX;
    private float oldMouseY;

    public GuiInventory(EntityPlayer par0) {
        super(par0.inventoryContainer);
        this.allowUserInput = true;
    }

    @Override
    public void updateScreen() {
        if (this.mc2.playerController.isInCreativeMode()) {
            this.mc2.displayGuiScreen(new GuiContainerCreative(this.mc2.thePlayer));
        }

        this.updateActivePotionEffects();
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        if (this.mc2.playerController.isInCreativeMode()) {
            this.mc2.displayGuiScreen(new GuiContainerCreative(this.mc2.thePlayer));
        } else {
            super.initGui();
            HUDMod.addButtons(this.buttonList);
        }
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int par0, int par1) {
        this.fontRendererObj.drawString(I18n.format("container.crafting"), 86.0F, 16.0F, 4210752);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        super.drawScreen(par0, par1, par2);
        this.oldMouseX = par0;
        this.oldMouseY = par1;
        HUDMod.updateButtonStatus();
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float par0, int par1, int par2) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc2.getTextureManager().bindTexture(inventoryBackground);
        int var4 = this.guiLeft;
        int var5 = this.guiTop;
        this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.ySize);
        drawEntityOnScreen(
            var4 + 51, var5 + 75, 30, var4 + 51 - this.oldMouseX, var5 + 75 - 50 - this.oldMouseY, this.mc2.thePlayer
        );
    }

    public static void drawEntityOnScreen(int par0, int par1, int par2, float par3, float par4, EntityLivingBase par5) {
        if (GlowESP.renderGlint) {
            GlStateManager.enableColorMaterial();
            GlStateManager.pushMatrix();
            GlStateManager.translate(par0, par1, 50.0F);
            GlStateManager.scale(-par2, par2, par2);
            GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
            float var6 = par5.renderYawOffset;
            float var7 = par5.rotationYaw;
            float var8 = par5.rotationPitch;
            float var9 = par5.prevRotationYawHead;
            float var10 = par5.rotationYawHead;
            GlStateManager.rotate(135.0F, 0.0F, 1.0F, 0.0F);
            RenderHelper.enableStandardItemLighting();
            GlStateManager.rotate(-135.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(-((float)Math.atan(par4 / 40.0F)) * 20.0F, 1.0F, 0.0F, 0.0F);
            par5.renderYawOffset = (float)Math.atan(par3 / 40.0F) * 20.0F;
            par5.rotationYaw = (float)Math.atan(par3 / 40.0F) * 40.0F;
            par5.rotationPitch = -((float)Math.atan(par4 / 40.0F)) * 20.0F;
            par5.rotationYawHead = par5.rotationYaw;
            par5.prevRotationYawHead = par5.rotationYaw;
            GlStateManager.translate(0.0F, 0.0F, 0.0F);
            RenderManager var11 = Minecraft.getMinecraft().getRenderManager();
            var11.setPlayerViewY(180.0F);
            var11.setRenderShadow(false);
            var11.renderEntityWithPosYaw(par5, 0.0, 0.0, 0.0, 0.0F, 1.0F);
            var11.setRenderShadow(true);
            par5.renderYawOffset = var6;
            par5.rotationYaw = var7;
            par5.rotationPitch = var8;
            par5.prevRotationYawHead = var9;
            par5.rotationYawHead = var10;
            GlStateManager.popMatrix();
            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableRescaleNormal();
            GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
            GlStateManager.disableTexture2D();
            GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
        }
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.id == 0) {
            this.mc2.displayGuiScreen(new GuiAchievements(this, this.mc2.thePlayer.getStatFileWriter()));
        }

        if (par0.id == 1) {
            this.mc2.displayGuiScreen(new GuiStats(this, this.mc2.thePlayer.getStatFileWriter()));
        }

        HUDMod.handleActionPerformed(par0);
    }
}
