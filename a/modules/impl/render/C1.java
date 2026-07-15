package a.modules.impl.render;

import java.awt.Color;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class C1 extends C477 {
   private final C456 f9 = new C456();

   public C1() {
      super("Old Tenacity");
   }

   @Override
   public void render(float var1, float var2, float var3, EntityLivingBase var4) {
      this.setWidth(Math.max(145.0F, C150.tenacityBoldFont26.getStringWidth(var4.getName()) + 40.0F));
      this.setHeight(37.0F);
      Color var5 = C132.applyOpacity(C296.getClientColors().getFirst(), var3);
      Color var6 = C132.applyOpacity(C296.getClientColors().getSecond(), var3);
      Color var7 = new Color(20, 18, 18, (int)(90.0F * var3));
      int var8 = C132.applyOpacity(-1, var3);
      C438.drawRound(var1, var2, this.getWidth(), this.getHeight(), 4.0F, var7);
      if (var4 instanceof AbstractClientPlayer) {
         C414.initStencilToWrite();
         C333.renderRoundedRect(var1 + 3.0F, var2 + 3.0F, 31.0F, 31.0F, 4.0F, -1);
         C414.readStencilBuffer(1);
         C333.color(-1, var3);
         this.renderPlayer2D(var1 + 3.0F, var2 + 3.0F, 31.0F, 31.0F, (AbstractClientPlayer)var4);
         C414.uninitStencilBuffer();
         GlStateManager.disableBlend();
      } else {
         C150.tenacityBoldFont32.drawCenteredStringWithShadow("?", var1 + 20.0F, var2 + 17.0F - C150.tenacityBoldFont32.getHeight() / 2.0F, var8);
      }

      C150.tenacityBoldFont26.drawStringWithShadow(var4.getName(), var1 + 39.0F, var2 + 5.0F, var8);
      float var9 = MathHelper.clamp_float((var4.getHealth() + var4.getAbsorptionAmount()) / (var4.getMaxHealth() + var4.getAbsorptionAmount()), 0.0F, 1.0F);
      float var10 = this.getWidth() - 44.0F;
      this.f9.animate(var10 * var9, 18);
      Color var12 = new Color(0, 0, 0, (int)var3 * 110);
      float var13 = this.f9.getOutput();
      C438.drawRound(var1 + 39.0F, var2 + this.getHeight() - 12.0F, 98.0F, 3.0F, 1.5F, var12);
      C438.drawGradientHorizontal(var1 + 39.0F, var2 + this.getHeight() - 12.0F, var13, 3.0F, 1.5F, var5, var6);
      String var14 = (int)C42.round((double)(var9 * 100.0F), 0.01) + "%";
      C150.tenacityFont16
         .drawStringWithShadow(
            var14, var1 + 34.0F + Math.min(Math.max(1.0F, var13), var10 - 11.0F), var2 + this.getHeight() - (14 + C150.tenacityFont16.getHeight()), var8
         );
   }

   @Override
   public void renderEffects(float var1, float var2, float var3, boolean var4) {
      C438.drawRound(var1, var2, this.getWidth(), this.getHeight(), 4.0F, C132.applyOpacity(Color.BLACK, var3));
   }
}
