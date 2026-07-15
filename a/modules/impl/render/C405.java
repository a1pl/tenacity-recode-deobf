package a.modules.impl.render;

import java.awt.Color;
import java.text.DecimalFormat;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class C405 extends C477 {
   private final C456 f2528 = new C456();
   private final DecimalFormat f2529 = new DecimalFormat("0.0");

   public C405() {
      super("Akrien");
   }

   @Override
   public void render(float var1, float var2, float var3, EntityLivingBase var4) {
      C213 var5 = rubikFont.boldSize(18);
      C213 var6 = rubikFont.size(13);
      this.setWidth(Math.max(100.0F, var5.getStringWidth(var4.getName()) + 45.0F));
      this.setHeight(39.5F);
      double var7 = MathHelper.clamp_float((var4.getHealth() + var4.getAbsorptionAmount()) / (var4.getMaxHealth() + var4.getAbsorptionAmount()), 0.0F, 1.0F);
      int var9 = new Color(0.0F, 0.0F, 0.0F, 0.4F * var3).getRGB();
      Gui.drawRect(var1, var2, var1 + this.getWidth(), var2 + 39.5F, var9);
      Gui.drawRect2(var1 + 2.5, var2 + 31.0F, this.getWidth() - 4.5, 2.5, var9);
      Gui.drawRect2(var1 + 2.5, var2 + 34.5, this.getWidth() - 4.5, 2.5, var9);
      float var10 = (float)Math.max(0.0, (this.getWidth() - 3.5) * var7);
      this.f2528.animate(var10, 18);
      if (this.f2528.getOutput() > 0.0F) {
         C333.drawGradientRectBordered(
            var1 + 2.5,
            var2 + 31.0F,
            var1 + 1.5 + this.f2528.getOutput(),
            var2 + 33.5,
            0.74,
            C132.applyOpacity(-16737215, var3),
            C132.applyOpacity(-7405631, var3),
            var9,
            var9
         );
      }

      double var11 = var4.getTotalArmorValue() / 20.0;
      if (var11 > 0.0) {
         C333.drawGradientRectBordered(
            var1 + 2.5,
            var2 + 34.5,
            var1 + 1.5 + (this.getWidth() - 3.5) * var11,
            var2 + 37.0F,
            0.74,
            C132.applyOpacity(-16750672, var3),
            C132.applyOpacity(-12986881, var3),
            var9,
            var9
         );
      }

      GlStateManager.pushMatrix();
      C333.setAlphaLimit(0.0F);
      int var13 = C132.applyOpacity(-1, var3);
      if (var4 instanceof AbstractClientPlayer) {
         C333.color(var13);
         GlStateManager.scale(0.8125F, 0.8125F, 0.8125F);
         this.renderPlayer2D(var1 / 0.8125F + 3.0F, var2 / 0.8125F + 3.0F, 32.0F, 32.0F, (AbstractClientPlayer)var4);
      } else {
         Gui.drawRect2(var1 + 3.0F, var2 + 3.0F, 25.0, 25.0, var9);
         GlStateManager.scale(2.0F, 2.0F, 2.0F);
         var5.drawStringWithShadow("?", (var1 + 11.0F) / 2.0F, (var2 + 11.0F) / 2.0F, var13);
      }

      GlStateManager.popMatrix();
      var5.drawString(var4.getName(), var1 + 31.0F, var2 + 5.0F, var13);
      var6.drawString("Health: " + this.f2529.format(var4.getHealth()), var1 + 31.0F, var2 + 15.0F, var13);
      var6.drawString("Distance: " + this.f2529.format(mc.thePlayer.getDistanceToEntity(var4)) + "m", var1 + 31.0F, var2 + 22.0F, var13);
   }

   @Override
   public void renderEffects(float var1, float var2, float var3, boolean var4) {
      Gui.drawRect(var1, var2, var1 + this.getWidth(), var2 + 39.5F, C132.applyOpacity(Color.BLACK.getRGB(), var3));
   }
}
