package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.EntityLivingBase;

public class C199 extends C477 {
   public C199() {
      super("Exhibition");
   }

   @Override
   public void render(float var1, float var2, float var3, EntityLivingBase var4) {
      this.setWidth(Math.max(135.0F, tenacityFont20.getStringWidth("Name: bruh") + 60.0F));
      this.setHeight(46.0F);
      Color var5 = C132.applyOpacity(new Color(10, 10, 10), var3);
      Color var6 = C132.applyOpacity(new Color(22, 22, 22), var3);
      Color var7 = C132.applyOpacity(new Color(44, 44, 44), var3);
      Color var8 = C132.applyOpacity(new Color(34, 34, 34), var3);
      Color var9 = C132.applyOpacity(Color.WHITE, var3);
      Gui.drawRect2(var1 - 3.5, var2 - 3.5, this.getWidth() + 7.0F, this.getHeight() + 7.0F, var5.getRGB());
      Gui.drawRect2(var1 - 3.0F, var2 - 3.0F, this.getWidth() + 6.0F, this.getHeight() + 6.0F, var8.getRGB());
      Gui.drawRect2(var1 - 1.0F, var2 - 1.0F, this.getWidth() + 2.0F, this.getHeight() + 2.0F, var7.getRGB());
      Gui.drawRect2(var1, var2, this.getWidth(), this.getHeight(), var6.getRGB());
      float var10 = this.getHeight() - 6.0F;
      Gui.drawRect2(var1 + 3.0F, var2 + 3.0F, 0.5, var10, var7.getRGB());
      Gui.drawRect2(var1 + 3.0F, var2 + 3.0F + var10, var10, 0.5, var7.getRGB());
      Gui.drawRect2(var1 + 3.0F + var10, var2 + 3.0F, 0.5, var10 + 0.5F, var7.getRGB());
      Gui.drawRect2(var1 + 3.0F, var2 + 3.0F, var10, 0.5, var7.getRGB());
      int var10000 = (int)(255.0F * var3);
      tahomaFont.boldSize(16).drawString(var4.getName(), var1 + 8.0F + var10, var2 + 6.0F, var9.getRGB());
      float var12 = (var4.getHealth() + var4.getAbsorptionAmount()) / (var4.getMaxHealth() + var4.getAbsorptionAmount());
      Color var13 = var12 > 0.5F
         ? C132.interpolateColorC(new Color(255, 255, 10), new Color(10, 255, 10), (var12 - 0.5F) / 0.5F)
         : C132.interpolateColorC(new Color(255, 10, 10), new Color(255, 255, 10), var12 * 2.0F);
      var13 = C132.applyOpacity(var13, var3);
      float var14 = this.getWidth() - (var10 + 12.0F);
      Gui.drawRect2(var1 + 8.0F + var10, var2 + 15.0F, var14, 5.0, var5.getRGB());
      Gui.drawRect2(var1 + 8.0F + var10 + 0.5, var2 + 15.5F, var14 - 1.0F, 4.0, C132.interpolateColor(var5, var13, 0.2F));
      float var15 = var14 - 1.0F;
      Gui.drawRect2(var1 + 8.0F + var10 + 0.5, var2 + 15.5F, var15 * var12, 4.0, var13.getRGB());
      float var16 = var15 / 11.0F;

      for (int var17 = 1; var17 < 11; var17++) {
         Gui.drawRect2(var1 + 8.0F + var10 + var16 * var17, var2 + 15.5F, 0.5, 4.0, var5.getRGB());
      }

      tahomaFont.size(12)
         .drawString(
            "HP: "
               + C42.round((double)(var4.getHealth() + var4.getAbsorptionAmount()), 1)
               + " | Dist: "
               + C42.round((double)mc.thePlayer.getDistanceToEntity(var4), 1),
            var1 + 8.0F + var10,
            var2 + 25.0F,
            var9.getRGB()
         );
      float var20 = var14 / 5.0F;
      C258.startBlend();
      C333.color(var9.getRGB());
      GuiInventory.drawEntityOnScreen((int)(var1 + 3.0F + var10 / 2.0F), (int)(var2 + var10 + 1.0F), 18, var4.rotationYaw, -var4.rotationPitch, var4);
      RenderHelper.enableGUIStandardItemLighting();

      for (int var18 = 0; var18 <= 3; var18++) {
         if (var4.getCurrentArmor(var18) != null) {
            C333.resetColor();
            C258.startBlend();
            C333.color(var9.getRGB());
            mc.getRenderItem().renderItemAndEffectIntoGUI(var4.getCurrentArmor(var18), (int)(var1 + var10 + 7.0F + var20 * (3 - var18)), (int)(var2 + 28.0F));
            C258.endBlend();
         }
      }

      if (var4.getHeldItem() != null) {
         C258.startBlend();
         C333.resetColor();
         C333.color(var9.getRGB());
         mc.getRenderItem().renderItemAndEffectIntoGUI(var4.getHeldItem(), (int)(var1 + var10 + 7.0F + var20 * 4.0F), (int)(var2 + 28.0F));
         C258.endBlend();
      }

      RenderHelper.disableStandardItemLighting();
   }

   @Override
   public void renderEffects(float var1, float var2, float var3, boolean var4) {
      Gui.drawRect2(var1 - 3.5, var2 - 3.5, this.getWidth() + 7.0F, this.getHeight() + 7.0F, C132.applyOpacity(Color.BLACK.getRGB(), var3));
   }
}
