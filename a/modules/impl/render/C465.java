package a.modules.impl.render;

import java.awt.Color;

public class C465 extends C114<C52> {
   private final C148 f3005 = new C324(250, 1.0, C155.BACKWARDS);
   private final C148 f3006 = new C324(250, 1.0, C155.BACKWARDS);
   private final C148 f3007 = new C324(250, 1.0, C155.BACKWARDS);
   private boolean f3008;
   public float realHeight;
   public float normalCount;
   private final C456 f3009 = new C456();
   private String f3010 = "";

   public C465(C52 var1) {
      super(var1);
      this.normalCount = 2.0F;
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      C52 var3 = this.getSetting();
      float var5 = this.y + this.realHeight / 2.0F - 9.0F + 4.0F;
      float var6 = this.x + 5.0F;
      float var7 = this.width - 10.0F;
      boolean var8 = var3.name.equals("Theme Selection");
      boolean var9 = C424.isHovering(var6, var5, var7, 18.0F, var1, var2);
      this.f3005.setDirection(var9 ? C155.FORWARDS : C155.BACKWARDS);
      this.f3006.setDirection(this.f3008 ? C155.FORWARDS : C155.BACKWARDS);
      Color var10 = C132.interpolateColorC(
         this.settingRectColor.brighter().brighter(), this.clientColors.getSecond(), 0.3F * this.f3005.getOutput().floatValue()
      );
      var10 = C132.interpolateColorC(var10, this.clientColors.getSecond(), this.f3006.getOutput().floatValue());
      Color var11 = C132.interpolateColorC(
         this.settingRectColor.brighter(),
         this.settingRectColor.brighter().brighter(),
         0.5F * this.f3005.getOutput().floatValue() + this.f3006.getOutput().floatValue()
      );
      C438.drawRound(var6, var5, var7, 18.0F, 4.0F, var10);
      C438.drawRound(var6 + 1.0F, var5 + 1.0F, var7 - 2.0F, 16.0F, 3.0F, var11);
      tenacityFont14.drawString(var3.name, var6 + 1.0F, this.y + 3.0F, this.textColor);
      tenacityFont16.drawString(var3.getMode(), var6 + 5.0F, var5 + tenacityFont16.getMiddleOfBox(18.0F), this.textColor);
      if (var8) {
         C357 var12 = C429.getThemeColors(var3.getMode()).apply(C357::of);
         var12.computeFirst(var1x -> C132.applyOpacity(var1x, this.alpha));
         var12.computeSecond(var1x -> C132.applyOpacity(var1x, this.alpha));
         float var15 = 5.0F;
         C438.drawRound(var6 + 7.5F + tenacityFont16.getStringWidth(var3.getMode()), var5 + var15, 8.0F, 8.0F, 2.25F, (Color)var12.getFirst());
         C438.drawRound(var6 + 7.5F + tenacityFont16.getStringWidth(var3.getMode()) + 11.0F, var5 + var15, 8.0F, 8.0F, 2.25F, (Color)var12.getSecond());
      }

      C333.resetColor();
      C333.resetColor();
      float var31 = var6 + var7 - 11.0F;
      float var13 = var5 + iconFont20.getMiddleOfBox(18.0F) + 1.0F;
      float var14 = this.f3006.getOutput().floatValue();
      C333.rotateStart(var31, var13, iconFont20.getStringWidth("z"), iconFont20.getHeight(), 180.0F * var14);
      iconFont20.drawString("z", var6 + var7 - 11.0F, var5 + iconFont20.getMiddleOfBox(18.0F) + 1.0F, this.textColor);
      C333.rotateEnd();
      if (!this.f3008 && this.f3006.isDone()) {
         this.countSize = 2.0F;
      } else {
         float var16 = 0.0F;
         float var17 = (var3.modes.size() - 1) * 15.0F;
         float var18 = var5 + 18.0F + 4.0F;
         float var19 = var6 - 0.25F;
         C438.drawRound(var19, var18, var7, Math.max(4.0F, var17 * var14), 4.0F, C132.applyOpacity(this.settingRectColor.brighter(), var14));
         boolean var20 = var2 < var18 || var2 > var18 + var17 || var1 < var19 || var1 > var19 + var7;
         this.f3007.setDirection(var20 ? C155.BACKWARDS : C155.FORWARDS);
         C438.drawRound(
            var19 + 1.5F,
            var18 + 1.5F + this.f3009.getOutput(),
            var7 - 3.0F,
            12.0F,
            2.5F,
            C132.applyOpacity(this.settingRectColor.brighter().brighter(), var14 * this.f3007.getOutput().floatValue())
         );

         for (String var22 : var3.modes) {
            if (!var22.equals(var3.getMode())) {
               boolean var23 = C424.isHovering(var19, var18 + var16 * 15.0F, var7, 15.0F, var1, var2);
               if (var23) {
                  this.f3010 = var22;
               }

               if (var22.equals(this.f3010)) {
                  this.f3009.animate(var16 * 15.0F, 17);
               }

               C333.resetColor();
               tenacityFont16.drawString(
                  var22,
                  var19 + 5.0F,
                  var18 + (tenacityFont16.getMiddleOfBox(15.0F) + 15.0F * var16) * this.f3006.getOutput().floatValue(),
                  C132.applyOpacity(this.textColor, var14)
               );
               if (var8) {
                  C357 var24 = C429.getThemeColors(var22).apply(C357::of);
                  var24.computeFirst(var1x -> C132.applyOpacity(var1x, var14));
                  var24.computeSecond(var1x -> C132.applyOpacity(var1x, var14));
                  float var28 = 3.5F;
                  float var29 = var18 + (var28 + 15.0F * var16) * var14;
                  C438.drawRound(var19 + var7 - 23.0F, var29, 8.0F, 8.0F, 2.25F, (Color)var24.getFirst());
                  C438.drawRound(var19 + var7 - 12.0F, var29, 8.0F, 8.0F, 2.25F, (Color)var24.getSecond());
               }

               var16++;
            }
         }

         this.countSize = 2.0F + (0.25F + var16 * (15.0F / (this.realHeight / this.normalCount))) * this.f3006.getOutput().floatValue();
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      C52 var4 = this.getSetting();
      float var6 = this.y + this.realHeight / 2.0F - 9.0F + 3.0F;
      float var7 = this.x + 6.0F;
      float var8 = this.width - 10.0F;
      if (this.isClickable(var6 + 18.0F) && C424.isHovering(var7, var6, var8, 18.0F, var1, var2) && var3 == 1) {
         this.f3008 = !this.f3008;
      }

      if (this.f3008) {
         float var10 = 0.0F;
         float var11 = var6 + 18.0F + 4.0F;
         float var12 = var7 - 1.0F;

         for (String var14 : var4.modes) {
            if (!var14.equals(var4.getMode())) {
               boolean var15 = C424.isHovering(var12, var11 + var10 * 15.0F, var8, 15.0F, var1, var2);
               if (this.isClickable(var11 + var10 * 15.0F + 15.0F) && var15 && var3 == 0) {
                  var4.setCurrentMode(var14);
                  this.f3008 = false;
                  return;
               }

               var10++;
            }
         }
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
