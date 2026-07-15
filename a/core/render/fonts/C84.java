package a.core.render.fonts;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;

public class C84 extends C114<C96> {
   private final C148 f443 = new C324(250, 1.0);
   private final C148 f444 = new C324(250, 1.0);
   private final C148 f445 = new C324(250, 1.0);
   private final C179<C148, C148> f446 = C179.of(new C324(1000, 1.0), new C324(250, 1.0));
   public float realHeight;
   public float openedHeight;
   private boolean f447;
   private final C61 f448 = new C61(C150.tenacityFont16);
   private boolean f449;
   private boolean f450;
   private final C60 f451 = new C60("Speed", 15.0, 40.0, 1.0, 1.0);
   private final C60 f452 = new C60("Saturation", 1.0, 1.0, 0.0, 0.05);
   private List<C261> f453;
   String hexLetters = "abcdef0123456789";

   public C84(C96 var1) {
      super(var1);
      if (var1.isRainbow()) {
         this.f453 = new ArrayList<>();
         this.f453.add(new C261(this.f451));
         this.f453.add(new C261(this.f452));
         this.f451.setValue(var1.getRainbow().getSpeed());
         this.f452.setValue(var1.getRainbow().getSaturation());
      }
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
      char var3 = var1;
      if (!this.hexLetters.contains(Character.toString(var1))) {
         var3 = 167;
      }

      this.f448.keyTyped(var3, var2);
   }

   @Override
   public void drawScreen(int var1, int var2) {
      C96 var3 = this.getSetting();
      this.f444.setDirection(this.f447 ? C155.FORWARDS : C155.BACKWARDS);
      tenacityFont16.drawString(var3.name, this.x + 5.0F, this.y + tenacityFont16.getMiddleOfBox(this.realHeight), this.textColor);
      float var7 = this.x + this.width - 34.0F;
      float var8 = this.y + this.realHeight / 2.0F - 3.25F;
      float var10 = this.f444.getOutput().floatValue();
      float var11 = this.y + this.realHeight - 1.0F;
      float var12 = 5.0F + (!this.f444.finished(C155.FORWARDS) && this.f444.isDone() ? 0.0F : 5.0F * this.f443.getOutput().floatValue());
      var7 = C42.interpolateFloat(var7, this.x + 6.0F, var10);
      var8 = C42.interpolateFloat(var8, var11, var10);
      float var6 = C42.interpolateFloat(30.0F, this.width - 12.0F, var10);
      float var5 = C42.interpolateFloat(6.5F, var12, var10);
      float var9 = C42.interpolateFloat(3.0F, 2.0F, var10);
      boolean var13 = C424.isHovering(var7 - 4.0F, var8 - 4.0F, var6 + 8.0F, var5 + 8.0F, var1, var2);
      this.f443.setDirection(var13 ? C155.FORWARDS : C155.BACKWARDS);
      Color var14 = C132.applyOpacity(var3.getColor(), this.alpha);
      C438.drawRound(var7, var8, var6, var5, var9, C132.interpolateColorC(var14, var14.darker(), this.f443.getOutput().floatValue()));
      String var15 = var3.isRainbow() ? "Shift + Click for picker" : "Shift + Click for rainbow";
      tenacityFont14.drawCenteredStringWithShadow(
         var15, var7 + var6 / 2.0F, var8 + tenacityFont14.getMiddleOfBox(var5), C132.applyOpacity(-1, this.f443.getOutput().floatValue() * (var10 * var10))
      );
      this.f445.setDirection(var3.isRainbow() ? C155.FORWARDS : C155.BACKWARDS);
      float var16 = this.f445.getOutput().floatValue();
      float var17 = 0.0F;
      if (this.f447 || !this.f444.isDone()) {
         if (var3.isRainbow()) {
            Color var18 = var3.getColor();
            int var19 = var18.getRed();
            int var20 = var18.getGreen();
            int var21 = var18.getBlue();
            float[] var22 = Color.RGBtoHSB(var19, var20, var21, null);
            var3.setHue(var22[0]);
            var3.setSaturation(var22[1]);
            var3.setBrightness(var22[2]);
         }

         float[] var49 = new float[]{(float)var3.getHue(), (float)var3.getSaturation(), (float)var3.getBrightness()};
         float var51 = this.x + 6.0F;
         float var52 = var11 + var5 + 4.0F;
         float var53 = this.width - 12.0F;
         float var54 = 10.0F + 55.0F * var10 - 20.0F * var16;
         float var24 = this.alpha * var10;
         if (this.f450) {
            var3.setHue(Math.min(1.0F, Math.max(0.0F, (var1 - var51) / var53)));
         }

         if (this.f449) {
            var3.setBrightness(Math.min(1.0F, Math.max(0.0F, 1.0F - (var2 - var52) / var54)));
            var3.setSaturation(Math.min(1.0F, Math.max(0.0F, (var1 - var51) / var53)));
         }

         Color var25 = C132.applyOpacity(Color.getHSBColor(var49[0], 1.0F, 1.0F), var24);
         C438.drawRound(var51, var52, var53, var54, 2.0F, C132.applyOpacity(var25, var24));
         Color var26 = Color.getHSBColor(var49[0], 0.0F, 1.0F);
         C438.drawGradientHorizontal(var51, var52, var53, var54, 2.5F, C132.applyOpacity(var26, var24), C132.applyOpacity(var26, 0.0F));
         Color var27 = Color.getHSBColor(var49[0], 1.0F, 0.0F);
         C438.drawGradientVertical(var51, var52, var53, var54, 2.0F, C132.applyOpacity(var27, 0.0F), C132.applyOpacity(var27, var24));
         float var28 = var52 - 2.0F + var54 * (1.0F - var49[2]);
         float var29 = var51 + (var53 * var49[1] - 1.0F);
         var28 = Math.max(Math.min(var52 + var54 - 2.0F, var28), var52 - 2.0F);
         var29 = Math.max(Math.min(var51 + var53 - 2.0F, var29), var51 - 2.0F);
         Color var30 = C132.applyOpacity(Color.WHITE, var24);
         C333.color(var30.getRGB());
         C258.startBlend();
         C333.drawImage(new ResourceLocation("Tenacity/colorpicker2.png"), var29, var28, 4.0F, 4.0F);
         C258.endBlend();
         float var31 = var52 + var54 + 5.0F;
         C333.resetColor();
         mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/hue.png"));
         C438.drawRoundTextured(var51, var31, var53, 4.0F, 1.5F, var24);
         float var34 = var51 + var53 * var49[0] - 3.25F;
         C438.drawRound(var34, var31 + -1.25F, 6.5F, 6.5F, 2.75F, var30);
         float var36 = 1.125F;
         C438.drawRound(var34 + var36, var31 + -0.125F, 4.25F, 4.25F, 1.625F, var25);
         C148 var37 = this.f446.getSecond();
         var37.setDirection(var3.isRainbow() ? C155.BACKWARDS : var37.getDirection());
         float var38 = var31 + 4.0F + 4.0F + 5.0F * var37.getOutput().floatValue();
         float var39 = this.height - (var38 - this.y);
         if (!this.f445.finished(C155.FORWARDS)) {
            float var40 = 1.0F - var16;
            var30 = C132.applyOpacity(var30, var40);
            tenacityFont16.drawString("Hex", var51, var38 + tenacityFont16.getMiddleOfBox(var39), var30);
            this.f448.setWidth(50.0F);
            this.f448.setHeight(12.0F);
            this.f448.setXPosition(var51 + (var53 - this.f448.getWidth() - 5.0F));
            this.f448.setYPosition(var38 + var39 / 2.0F - this.f448.getHeight() / 2.0F);
            Color var41 = C132.applyOpacity(this.settingRectColor.brighter(), var10 * var40);
            this.f448.setOutline(var41.brighter().brighter());
            this.f448.setFill(var41);
            this.f448.setTextAlpha(var24 * var40);
            this.f448.setMaxStringLength(6);
            if (!this.f448.isFocused()) {
               this.f448.setText(var3.getHexCode());
               var37.setDirection(C155.BACKWARDS);
            } else {
               try {
                  Color var42 = Color.decode("#" + this.f448.getText());
                  var3.setColor(var42);
                  var37.setDirection(C155.BACKWARDS);
               } catch (Exception var46) {
                  C148 var43 = this.f446.getFirst();
                  var37.setDirection(C155.FORWARDS);
                  if (var43.isDone()) {
                     var43.changeDirection();
                  }

                  tenacityFont14.drawString(
                     "Invalid Hex Code",
                     this.f448.getXPosition() - 0.5F,
                     var38 - (tenacityFont14.getHeight() - 0.5F),
                     C132.applyOpacity(Color.RED, var43.getOutput().floatValue())
                  );
               }
            }

            this.f448.drawTextBox();
         }

         if (!this.f445.isDone() || this.f445.finished(C155.FORWARDS)) {
            Color var58 = C132.applyOpacity(Color.WHITE, var24 * var16);
            if (this.f453 != null) {
               float var59 = this.openedHeight - (var38 - this.y);
               float var60 = var59 / 2.0F;
               var17 = 0.0F;
               int var61 = 0;

               for (C261 var45 : this.f453) {
                  var45.x = var51 - 3.0F;
                  var45.y = var38 + var61 * var60 + var60 * var17;
                  var45.width = var53 + 6.0F;
                  var45.height = var60;
                  var45.settingRectColor = C132.applyOpacity(this.settingRectColor, var24 * var16);
                  var45.textColor = var58;
                  var45.panelLimitY = this.panelLimitY;
                  var45.clientColors = this.clientColors
                     .apply((var2x, var3x) -> C179.of(C132.applyOpacity(var2x, var24 * var16), C132.applyOpacity(var3x, var24 * var16)));
                  var45.alpha = var10 * this.alpha * var16;
                  var45.drawScreen(var1, var2);
                  var61++;
                  var17 += var45.clickCountAdd;
               }

               if (var3.isRainbow()) {
                  var3.getRainbow().setSpeed(this.f451.getValue().intValue());
                  var3.getRainbow().setSaturation(this.f452.getValue().floatValue());
               }
            }
         }
      }

      if (!this.typing) {
         this.typing = this.f448.isFocused();
      }

      C148 var50 = this.f446.getSecond();
      this.openedHeight = this.realHeight * (1.0F + 6.75F * var10);
      this.countSize = 1.0F + 6.75F * var10 + var50.getOutput().floatValue() * 0.25F + Math.max(0.0F, var17 * 2.0F);
   }

   private String m298(C96 var1) {
      Color var2 = var1.getColor();
      return String.format("#%02X%02X%02X", var2.getRed(), var2.getGreen(), var2.getBlue());
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      float var7 = this.x + this.width - 34.0F;
      float var8 = this.y + this.realHeight / 2.0F - 3.25F;
      float var9 = this.y + this.realHeight - 1.0F;
      float var10 = this.f444.getOutput().floatValue();
      var7 = C42.interpolateFloat(var7, this.x + 6.0F, var10);
      var8 = C42.interpolateFloat(var8, var9, var10);
      float var6 = C42.interpolateFloat(30.0F, this.width - 12.0F, var10);
      float var5 = C42.interpolateFloat(6.5F, 5.0F, var10);
      boolean var11 = this.isClickable(var8 + var5) && C424.isHovering(var7 - 4.0F, var8 - 4.0F, var6 + 8.0F, var5 + 8.0F, var1, var2);
      if (var11 && var3 == 1) {
         this.f447 = !this.f447;
         this.f448.mouseClicked(var1, var2, var3);
      }

      if (this.f447) {
         if (var11 && var3 == 0 && Keyboard.isKeyDown(42)) {
            this.getSetting().setRainbow(!this.getSetting().isRainbow());
            if (this.getSetting().isRainbow()) {
               this.f453 = new ArrayList<>();
               this.f453.add(new C261(this.f451));
               this.f453.add(new C261(this.f452));
               this.getSetting().getRainbow().setSpeed(this.f451.getValue().intValue());
               this.getSetting().getRainbow().setSaturation(this.f452.getValue().floatValue());
            }
         }

         if (this.getSetting().isRainbow() && this.f453 != null) {
            for (C261 var21 : this.f453) {
               var21.mouseClicked(var1, var2, var3);
            }

            return;
         }

         float var12 = this.x + 6.0F;
         float var13 = var9 + var5 + 4.0F;
         float var14 = this.width - 12.0F;
         float var15 = 10.0F + 55.0F * var10;
         if (var3 == 0) {
            float var17 = var13 + var15 + 5.0F;
            if (this.isClickable(var17 + 4.0F) && C424.isHovering(var12, var17, var14, 4.0F, var1, var2)) {
               this.f450 = true;
            }

            if (this.isClickable(var13 + var15) && C424.isHovering(var12, var13, var14, var15, var1, var2)) {
               this.f449 = true;
            }
         }

         this.f448.mouseClicked(var1, var2, var3);
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      this.f450 = false;
      this.f449 = false;
      if (this.getSetting().isRainbow() && this.f453 != null) {
         for (C261 var5 : this.f453) {
            var5.mouseReleased(var1, var2, var3);
         }
      }
   }
}
