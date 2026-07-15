package a.core.render.fonts;

import org.lwjgl.input.Keyboard;

public class C261 extends C114<C60> {
   private final C148 f1523 = new C324(250, 1.0, C155.BACKWARDS);
   private final C179<C148, C148> f1524 = C179.of(new C324(250, 1.0), new C324(250, 1.0));
   private boolean f1525;
   private final C456 f1526 = new C456();
   public float clickCountAdd = 0.0F;
   private boolean f1527;

   public C261(C60 var1) {
      super(var1);
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (this.f1527) {
         Keyboard.enableRepeatEvents(true);
         double var3 = this.getSetting().getIncrement();
         switch (var2) {
            case 203:
               this.getSetting().setValue(this.getSetting().getValue() - var3);
               break;
            case 205:
               this.getSetting().setValue(this.getSetting().getValue() + var3);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      C60 var3 = this.getSetting();
      String var4 = String.valueOf(C42.round(this.getSetting().getValue(), 2));
      var4 = var4.contains(".") ? var4.replaceAll("0*$", "").replaceAll("\\.$", "") : var4;
      float var5 = this.x + 5.0F;
      float var6 = this.width - 10.0F;
      float var7 = this.y + 13.0F;
      this.f1524.getFirst().setDirection(this.f1525 ? C155.BACKWARDS : C155.FORWARDS);
      this.f1524.getSecond().setDirection(this.f1527 && !this.f1525 ? C155.FORWARDS : C155.BACKWARDS);
      boolean var9 = C424.isHovering(var5, var7 - 2.0F, var6, 7.0F, var1, var2);
      this.f1523.setDirection(!var9 && !this.f1525 ? C155.BACKWARDS : C155.FORWARDS);
      float var10 = this.f1524.getFirst().getOutput().floatValue();
      float var11 = tenacityFont16.getStringWidth(var3.name) - tenacityFont16.getStringWidth(": " + var4);
      tenacityFont16.drawString(
         ": §l" + var4, var5 + var11 + tenacityFont16.getStringWidth(": " + var4) * var10, this.y + 2.0F, C132.applyOpacity(this.textColor, var10)
      );
      tenacityFont14.drawCenteredString(
         "You can use arrow keys",
         this.x + this.width / 2.0F,
         var7 + 3.0F + 4.5F,
         C132.applyOpacity(-1, this.f1524.getSecond().getOutput().floatValue() * 0.25F)
      );
      tenacityFont16.drawString(var3.name, var5, this.y + 2.0F, this.textColor);
      C438.drawRound(var5, var7, var6, 3.0F, 1.5F, C132.brighter(this.settingRectColor, 0.7F - 0.2F * this.f1523.getOutput().floatValue()));
      double var13 = var3.getValue();
      if (this.f1525) {
         float var15 = Math.min(1.0F, Math.max(0.0F, (var1 - var5) / var6));
         double var16 = C42.interpolate(var3.getMinValue(), var3.getMaxValue(), var15);
         var3.setValue(var16);
      }

      float var24 = (float)((var13 - var3.getMinValue()) / (var3.getMaxValue() - var3.getMinValue()));
      this.f1526.animate(var6 * var24, 20);
      float var25 = this.f1526.getOutput();
      C438.drawRound(var5, var7, var25, 3.0F, 1.5F, this.clientColors.getSecond());
      C438.drawRound(var5 + var25 - 3.5F, var7 - 2.25F, 7.0F, 7.0F, 3.0F, this.settingRectColor);
      C438.drawRound(var5 + var25 - 2.5F, var7 - 1.25F, 5.0F, 5.0F, 2.0F, this.textColor);
      float var18 = 1.0F - this.f1524.getFirst().getOutput().floatValue();
      float var19 = tenacityFont14.getStringWidth("§l" + var4) + 4.0F;
      float var20 = Math.max(this.x, 2.0F + (var5 + var25 - 2.5F) - var19 / 2.0F);
      float var21 = var7 + 3.0F + 4.0F;
      float var22 = tenacityFont14.getHeight() + 2;
      C438.drawRound(var20, var21, var19, var22, 3.0F, C132.applyOpacity(this.settingRectColor.brighter(), var18));
      tenacityFont14.drawString("§l" + var4, var20 + 2.0F, var21 + tenacityFont14.getMiddleOfBox(var22), C132.applyOpacity(this.textColor, var18));
      this.clickCountAdd = 0.3F * var18 + 0.3F * this.f1524.getSecond().getOutput().floatValue();
      this.countSize = (float)(1.5 + this.clickCountAdd);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      float var4 = this.x + 5.0F;
      float var5 = this.width - 10.0F;
      float var6 = this.y + this.height / 2.0F + 2.0F;
      if (!C424.isHovering(this.x, this.y, this.width, this.height, var1, var2)) {
         this.f1527 = false;
      }

      if (this.isClickable(var6 + 3.0F) && C424.isHovering(var4, var6 - 2.0F, var5, 7.0F, var1, var2) && var3 == 0) {
         this.f1527 = true;
         this.f1525 = true;
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      if (this.f1525) {
         this.f1525 = false;
      }
   }
}
