package a.modules.impl.render;

import java.awt.Color;

public class C89 extends C114<C295> {
   private final C148 f501 = new C324(250, 1.0, C155.BACKWARDS);
   private final C148 f502 = new C324(250, 1.0, C155.BACKWARDS);

   public C89(C295 var1) {
      super(var1);
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.f501.setDirection(this.getSetting().isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
      C333.resetColor();
      tenacityFont16.drawString(
         this.getSetting().name,
         this.x + 5.0F,
         this.y + tenacityFont16.getMiddleOfBox(this.height),
         C132.applyOpacity(this.textColor, 0.5F + 0.5F * this.f501.getOutput().floatValue())
      );
      float var5 = this.x + this.width - 22.5F;
      float var6 = this.y + this.height / 2.0F - 3.5F;
      boolean var7 = C424.isHovering(var5 - 2.0F, var6 - 2.0F, 21.0F, 11.0F, var1, var2);
      this.f502.setDirection(var7 ? C155.FORWARDS : C155.BACKWARDS);
      Color var8 = C132.applyOpacity(this.clientColors.getSecond(), this.alpha);
      Color var9 = C132.interpolateColorC(this.settingRectColor.brighter().brighter(), var8, this.f501.getOutput().floatValue());
      var9 = C132.interpolateColorC(var9, C132.brighter(var9, 0.8F), this.f502.getOutput().floatValue());
      C333.resetColor();
      C438.drawRound(var5, var6, 17.0F, 7.0F, 3.0F, var9);
      C333.resetColor();
      C438.drawRound(
         this.x + this.width - 21.0F + 9.0F * this.f501.getOutput().floatValue(),
         this.y + tenacityFont16.getMiddleOfBox(this.height) + 0.5F,
         5.0F,
         5.0F,
         2.0F,
         this.textColor
      );
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      float var6 = this.x + this.width - 22.5F;
      float var7 = this.y + this.height / 2.0F - 3.5F;
      boolean var8 = C424.isHovering(var6 - 2.0F, var7 - 2.0F, 21.0F, 11.0F, var1, var2);
      if (this.isClickable(var7 + 7.0F) && var8 && var3 == 0) {
         this.getSetting().toggle();
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
