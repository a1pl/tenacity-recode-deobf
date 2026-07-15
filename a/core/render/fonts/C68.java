package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.entity.EntityLivingBase;

public class C68 extends C477 {
   private final C456 f354 = new C456();

   public C68() {
      super("Tenacity");
   }

   @Override
   public void render(float var1, float var2, float var3, EntityLivingBase var4) {
      int var5 = C132.applyOpacity(-1, var3);
      this.setWidth(Math.max(155.0F, tenacityBoldFont22.getStringWidth(var4.getName()) + 75.0F));
      this.setHeight(50.0F);
      C333.setAlphaLimit(0.0F);
      float var6 = 0.8F * var3;
      C438.drawGradientRound(
         var1,
         var2,
         this.getWidth(),
         this.getHeight(),
         6.0F,
         C132.applyOpacity(this.colorWheel.getColor1(), var6),
         C132.applyOpacity(this.colorWheel.getColor4(), var6),
         C132.applyOpacity(this.colorWheel.getColor2(), var6),
         C132.applyOpacity(this.colorWheel.getColor3(), var6)
      );
      if (var4 instanceof AbstractClientPlayer) {
         C414.initStencilToWrite();
         C333.circleNoSmoothRGB(var1 + 10.0F, var2 + this.getHeight() / 2.0F - 19.0F, 38.0, -1);
         C414.readStencilBuffer(1);
         C333.resetColor();
         C333.setAlphaLimit(0.0F);
         C333.color(var5);
         this.renderPlayer2D(var1 + 10.0F, var2 + this.getHeight() / 2.0F - 19.0F, 38.0F, 38.0F, (AbstractClientPlayer)var4);
         C414.uninitStencilBuffer();
      } else {
         tenacityBoldFont32.drawCenteredStringWithShadow("?", var1 + 30.0F, var2 + 25.0F - tenacityBoldFont32.getHeight() / 2.0F, var5);
      }

      tenacityBoldFont22.drawCenteredString(var4.getName(), var1 + 10.0F + 38.0F + (this.getWidth() - 48.0F) / 2.0F, var2 + 10.0F, var5);
      float var8 = (var4.getHealth() + var4.getAbsorptionAmount()) / (var4.getMaxHealth() + var4.getAbsorptionAmount());
      float var9 = this.getWidth() - 68.0F;
      float var10 = var9 * var8;
      this.f354.animate(var10, 18);
      C438.drawRound(var1 + 20.0F + 38.0F, var2 + 25.0F, var9, 4.0F, 2.0F, C132.applyOpacity(Color.BLACK, 0.3F * var3));
      C438.drawRound(var1 + 20.0F + 38.0F, var2 + 25.0F, this.f354.getOutput(), 4.0F, 2.0F, C132.applyOpacity(Color.WHITE, var3));
      String var11 = C42.DF_0.format(var8 * 100.0F) + "%";
      tenacityFont18.drawCenteredString(
         var11 + " - " + Math.round(var4.getDistanceToEntity(mc.thePlayer)) + "m", var1 + 10.0F + 38.0F + (this.getWidth() - 48.0F) / 2.0F, var2 + 35.0F, var5
      );
   }

   @Override
   public void renderEffects(float var1, float var2, float var3, boolean var4) {
      if (var4) {
         C438.drawGradientRound(
            var1,
            var2,
            this.getWidth(),
            this.getHeight(),
            6.0F,
            C132.applyOpacity(this.colorWheel.getColor1(), var3),
            C132.applyOpacity(this.colorWheel.getColor4(), var3),
            C132.applyOpacity(this.colorWheel.getColor2(), var3),
            C132.applyOpacity(this.colorWheel.getColor3(), var3)
         );
      } else {
         C438.drawRound(var1, var2, this.getWidth(), this.getHeight(), 6.0F, C132.applyOpacity(Color.BLACK, var3));
      }
   }
}
