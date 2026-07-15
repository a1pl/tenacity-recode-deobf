package a.modules.impl.render;

import java.awt.Color;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class C334 extends C477 {
   private final C456 f2067 = new C456();

   public C334() {
      super("Novoline");
   }

   @Override
   public void render(float var1, float var2, float var3, EntityLivingBase var4) {
      IFontRenderer var5 = mc.fontRendererObj;
      double var6 = MathHelper.clamp_float((var4.getHealth() + var4.getAbsorptionAmount()) / (var4.getMaxHealth() + var4.getAbsorptionAmount()), 0.0F, 1.0F);
      Color var8 = C132.applyOpacity(C296.getClientColors().getFirst(), var3);
      Color var9 = C132.applyOpacity(C296.getClientColors().getSecond(), var3);
      this.setWidth(Math.max(120.0F, var5.getStringWidth(var4.getName()) + 50.0F));
      this.setHeight(34.0F);
      int var10 = (int)(var3 * 255.0F);
      Gui.drawRect2(var1, var2, this.getWidth(), this.getHeight(), new Color(29, 29, 29, var10).getRGB());
      Gui.drawRect2(var1 + 1.0F, var2 + 1.0F, this.getWidth() - 2.0F, this.getHeight() - 2.0F, new Color(40, 40, 40, var10).getRGB());
      Gui.drawRect2(var1 + 34.0F, var2 + 15.0F, 83.0, 10.0, C132.applyOpacity(-14213603, var3));
      float var11 = (float)(83.0 * var6);
      this.f2067.animate(var11, 40);
      C333.drawGradientRect(
         var1 + 34.0F, var2 + 15.0F, var1 + 34.0F + this.f2067.getOutput(), var2 + 25.0F, var8.darker().darker().getRGB(), var9.darker().darker().getRGB()
      );
      C333.drawGradientRect(var1 + 34.0F, var2 + 15.0F, var1 + 34.0F + var11, var2 + 25.0F, var8.getRGB(), var9.getRGB());
      int var12 = C132.applyOpacity(-1, var3);
      int var13 = C132.applyOpacity(-1, (float)Math.max(0.1, (double)var3));
      C258.startBlend();
      if (var4 instanceof AbstractClientPlayer) {
         C333.color(var12);
         this.renderPlayer2D(var1 + 3.5F, var2 + 3.0F, 28.0F, 28.0F, (AbstractClientPlayer)var4);
      } else {
         var5.drawStringWithShadow("?", var1 + 17.0F - var5.getStringWidth("?") / 2.0F, var2 + 17.0F - var5.FONT_HEIGHT / 2.0F, var13);
      }

      C258.startBlend();
      var5.drawStringWithShadow(var4.getName(), var1 + 34.0F, var2 + 5.0F, var13);
      String var14 = C42.round(var6 * 100.0, 2) + "%";
      var5.drawStringWithShadow(var14, var1 + 17.0F + this.getWidth() / 2.0F - var5.getStringWidth(var14) / 2.0F, var2 + 16.0F, var13);
   }

   @Override
   public void renderEffects(float var1, float var2, float var3, boolean var4) {
      Gui.drawRect2(var1, var2, this.getWidth(), this.getHeight(), C132.applyOpacity(Color.BLACK.getRGB(), var3));
   }
}
