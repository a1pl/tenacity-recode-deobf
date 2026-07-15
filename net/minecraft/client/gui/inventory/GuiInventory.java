package net.minecraft.client.gui.inventory;

import a.modules.impl.render.C203;
import a.modules.impl.render.C296;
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

   public GuiInventory(EntityPlayer var1) {
      super(var1.inventoryContainer);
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
         C296.addButtons(this.buttonList);
      }
   }

   @Override
   protected void drawGuiContainerForegroundLayer(int var1, int var2) {
      this.fontRendererObj.drawString(I18n.format("container.crafting"), 86.0F, 16.0F, 4210752);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      super.drawScreen(var1, var2, var3);
      this.oldMouseX = var1;
      this.oldMouseY = var2;
      C296.updateButtonStatus();
   }

   @Override
   protected void drawGuiContainerBackgroundLayer(float var1, int var2, int var3) {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.mc2.getTextureManager().bindTexture(inventoryBackground);
      int var4 = this.guiLeft;
      int var5 = this.guiTop;
      this.drawTexturedModalRect(var4, var5, 0, 0, this.xSize, this.ySize);
      drawEntityOnScreen(var4 + 51, var5 + 75, 30, var4 + 51 - this.oldMouseX, var5 + 75 - 50 - this.oldMouseY, this.mc2.thePlayer);
   }

   public static void drawEntityOnScreen(int var0, int var1, int var2, float var3, float var4, EntityLivingBase var5) {
      if (C203.renderGlint) {
         GlStateManager.enableColorMaterial();
         GlStateManager.pushMatrix();
         GlStateManager.translate((float)var0, (float)var1, 50.0F);
         GlStateManager.scale((float)(-var2), (float)var2, (float)var2);
         GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
         float var6 = var5.renderYawOffset;
         float var7 = var5.rotationYaw;
         float var8 = var5.rotationPitch;
         float var9 = var5.prevRotationYawHead;
         float var10 = var5.rotationYawHead;
         GlStateManager.rotate(135.0F, 0.0F, 1.0F, 0.0F);
         RenderHelper.enableStandardItemLighting();
         GlStateManager.rotate(-135.0F, 0.0F, 1.0F, 0.0F);
         GlStateManager.rotate(-((float)Math.atan(var4 / 40.0F)) * 20.0F, 1.0F, 0.0F, 0.0F);
         var5.renderYawOffset = (float)Math.atan(var3 / 40.0F) * 20.0F;
         var5.rotationYaw = (float)Math.atan(var3 / 40.0F) * 40.0F;
         var5.rotationPitch = -((float)Math.atan(var4 / 40.0F)) * 20.0F;
         var5.rotationYawHead = var5.rotationYaw;
         var5.prevRotationYawHead = var5.rotationYaw;
         GlStateManager.translate(0.0F, 0.0F, 0.0F);
         RenderManager var11 = Minecraft.getMinecraft().getRenderManager();
         var11.setPlayerViewY(180.0F);
         var11.setRenderShadow(false);
         var11.renderEntityWithPosYaw(var5, 0.0, 0.0, 0.0, 0.0F, 1.0F);
         var11.setRenderShadow(true);
         var5.renderYawOffset = var6;
         var5.rotationYaw = var7;
         var5.rotationPitch = var8;
         var5.prevRotationYawHead = var9;
         var5.rotationYawHead = var10;
         GlStateManager.popMatrix();
         RenderHelper.disableStandardItemLighting();
         GlStateManager.disableRescaleNormal();
         GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
         GlStateManager.disableTexture2D();
         GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) throws IOException {
      if (var1.id == 0) {
         this.mc2.displayGuiScreen(new GuiAchievements(this, this.mc2.thePlayer.getStatFileWriter()));
      }

      if (var1.id == 1) {
         this.mc2.displayGuiScreen(new GuiStats(this, this.mc2.thePlayer.getStatFileWriter()));
      }

      C296.handleActionPerformed(var1);
   }
}
