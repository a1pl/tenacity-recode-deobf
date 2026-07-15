package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.entity.EntityLivingBase;

public class C440 extends C477 {
   private final C456 f2738 = new C456();
   private float f2739 = 0.0F;

   public C440() {
      super("OldNovoline");
   }

   @Override
   public void render(float var1, float var2, float var3, EntityLivingBase var4) {
      if (var4 != null && !var4.isDead) {
         IFontRenderer var5 = mc.fontRendererObj;
         float var6 = var4.getHealth() / 2.0F;
         float var7 = var4.getMaxHealth() / 2.0F;
         float var8 = Math.min(var6 / var7, 1.0F);
         float var9 = 95.0F * var8;
         this.f2738.animate(var9, 40);
         float var10 = this.f2738.getOutput();
         this.setWidth(146.0F);
         this.setHeight(43.0F);
         int var11 = (int)(var3 * 255.0F);
         Gui.drawRect2(var1, var2, 40.0, this.getHeight(), new Color(59, 59, 59, var11).getRGB());
         Gui.drawRect2(var1 + 40.0F, var2, this.getWidth() - 40.0F, this.getHeight(), new Color(78, 78, 78, var11).getRGB());
         Color var13 = new Color(65, 65, 65, var11);
         Gui.drawRect2(var1, var2, this.getWidth(), 0.95F, var13.getRGB());
         Gui.drawRect2(var1, var2 + this.getHeight() - 0.95F, this.getWidth(), 0.95F, var13.getRGB());
         Gui.drawRect2(var1, var2, 0.95F, this.getHeight(), var13.getRGB());
         Gui.drawRect2(var1 + this.getWidth() - 0.95F, var2, 0.95F, this.getHeight(), var13.getRGB());
         if (var4 instanceof AbstractClientPlayer) {
            GuiInventory.drawEntityOnScreen((int)(var1 + 20.0F), (int)(var2 + this.getHeight() - 3.0F), 18, 0.0F, 0.0F, (AbstractClientPlayer)var4);
         }

         var5.drawStringWithShadow(var4.getName(), var1 + 45.0F, var2 + 7.0F, -1);
         Color var14;
         if (var6 <= 2.0F) {
            var14 = new Color(16711680);
         } else if (var6 <= 3.5) {
            var14 = new Color(15101709);
         } else if (var6 <= 4.9) {
            var14 = new Color(16757001);
         } else if (var6 <= 6.8) {
            var14 = new Color(14548736);
         } else if (var6 <= 8.5) {
            var14 = new Color(10354447);
         } else {
            var14 = new Color(1113870);
         }

         Gui.drawRect2(var1 + 45.0F, var2 + 18.3, 95.0, 8.7, new Color(40, 40, 40, var11).getRGB());
         Gui.drawRect2(var1 + 45.0F, var2 + 18.3, var10, 8.7, C132.applyOpacity(var14.darker().darker().getRGB(), var3 * 0.8F));
         Gui.drawRect2(var1 + 45.0F, var2 + 18.3, var9, 8.7, C132.applyOpacity(var14.getRGB(), var3));
         String var15 = C42.round((double)var6, 0.1) + "";
         var5.drawStringWithShadow(var15, var1 + 45.0F, var2 + 31.0F, -1);
         var5.drawStringWithShadow("❤", var1 + 45.0F + var5.getStringWidth(var15) + 3.0F, var2 + 31.0F, Color.RED.getRGB());
      }
   }

   @Override
   public void renderEffects(float var1, float var2, float var3, boolean var4) {
   }
}
