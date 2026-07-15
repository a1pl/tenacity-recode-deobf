package a.core.render.fonts;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C277 extends C450 {
   private final C72 f1627;
   private final HashMap<C41, C148> f1628;
   private final HashMap<C41, C148> f1629;
   private final HashMap<C41, Boolean> f1630;
   private final HashMap<C41, HashMap<String, C148>> f1631;
   private final HashMap<C41, C148> f1632;
   private final HashMap<C41, Boolean> f1633;
   private final HashMap<C60, Float> f1634;
   private final HashMap<C41, HashMap<C295, C148>> f1635;
   private final HashMap<C466, C61> f1636;
   public C41 draggingNumber;
   public float maxScroll = 0.0F;
   private boolean f1637;
   private boolean f1638;
   public boolean typing;

   public C277(C72 var1) {
      this.f1627 = var1;
      this.f1628 = new HashMap<>();
      this.f1632 = new HashMap<>();
      this.f1633 = new HashMap<>();
      this.f1635 = new HashMap<>();
      this.f1634 = new HashMap<>();
      this.f1629 = new HashMap<>();
      this.f1630 = new HashMap<>();
      this.f1631 = new HashMap<>();
      this.f1636 = new HashMap<>();

      for (C41 var3 : var1.getSettingsList()) {
         if (var3 instanceof C295) {
            this.f1628.put(var3, new C324(250, 1.0));
         }

         if (var3 instanceof C214) {
            this.f1632.put(var3, new C324(250, 1.0));
            this.f1633.put(var3, false);
            HashMap var4 = new HashMap();

            for (C295 var6 : ((C214)var3).getBoolSettings()) {
               var4.put(var6, new C324(250, 1.0));
            }

            this.f1635.put(var3, var4);
         }

         if (var3 instanceof C60) {
            this.f1634.put((C60)var3, 0.0F);
         }

         if (var3 instanceof C52) {
            HashMap var8 = new HashMap();
            this.f1629.put(var3, new C324(250, 1.0));
            this.f1630.put(var3, false);
            C52 var10 = (C52)var3;

            for (String var7 : var10.modes) {
               var8.put(var7, new C324(250, 1.0));
            }

            this.f1631.put(var3, var8);
         }

         if (var3 instanceof C466) {
            C466 var9 = (C466)var3;
            C61 var11 = new C61(tenacityFont18);
            var11.setText(var9.getString());
            var11.setCursorPositionZero();
            this.f1636.put(var9, var11);
         }
      }
   }

   @Override
   public void initGui() {
      if (this.f1636 != null) {
         for (Entry var2 : this.f1636.entrySet()) {
            ((C61)var2.getValue()).setText(((C466)var2.getKey()).getString());
            ((C61)var2.getValue()).setCursorPositionZero();
         }
      }
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (this.f1636 != null) {
         for (Entry var4 : this.f1636.entrySet()) {
            ((C61)var4.getValue()).keyTyped(var1, var2);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.handle(var1, var2, -1, C178.DRAW);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.handle(var1, var2, var3, C178.CLICK);
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      this.handle(var1, var2, var3, C178.RELEASE);
   }

   public void handle(int var1, int var2, int var3, C178 var4) {
      this.typing = false;
      if (var4 == C178.RELEASE && var3 == 0) {
         this.draggingNumber = null;
      }

      C179 var5 = C296.getClientColors();
      float var6 = 0.0F;

      for (C41 var9 : this.f1627.getSettingsList()) {
         if (!var9.cannotBeShown() && !(var9 instanceof C369)) {
            float var10 = this.y + 30.0F + var6 * 22.0F;
            boolean var11 = C424.isHovering(this.x + 5.0F, var10, 130.0F, 20.0F, var1, var2);
            if (var9 instanceof C295) {
               C295 var12 = (C295)var9;
               C148 var13 = this.f1628.get(var9);
               var13.setDirection(var12.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
               if (var4 == C178.CLICK && var11 && var3 == 0) {
                  var12.toggle();
               }

               C132.interpolateColor(new Color(30, 31, 35), (Color)var5.getFirst(), var13.getOutput().floatValue());
               tenacityFont16.drawString(var9.name, this.x + 13.0F, var10 + tenacityFont16.getMiddleOfBox(8.0F), -1);
               GL11.glEnable(3042);
               C438.drawRound(
                  this.x + 109.0F,
                  var10,
                  18.0F,
                  8.0F,
                  4.0F,
                  C132.interpolateColorC(new Color(30, 31, 35), (Color)var5.getFirst(), var13.getOutput().floatValue())
               );
               GlStateManager.color(1.0F, 1.0F, 1.0F);
               C333.drawGoodCircle(this.x + 113.0F + 10.0F * var13.getOutput().floatValue(), var10 + 4.0F, 4.0F, -1);
               var6 -= 0.2F;
            }

            if (var9 instanceof C52) {
               C52 var27 = (C52)var9;
               C148 var32 = this.f1629.get(var9);
               if (var4 == C178.CLICK && var11 && var3 == 1) {
                  this.f1630.put(var9, !this.f1630.get(var9));
               }

               float var14 = tenacityFont16.getStringWidth(C18.getLongestModeName(var27.modes));
               var32.setDirection(this.f1630.get(var9) ? C155.FORWARDS : C155.BACKWARDS);
               float var15 = 15.0F + var14;
               float var16 = (var27.modes.size() - 1) * 15;
               float var17 = this.x + 114.0F - var14 - 1.0F;
               float var18 = tenacityFont16.getStringWidth(var27.name);
               float var19 = this.x + 13.0F;
               if (var18 > var17 - var19) {
                  tenacityFont16.drawWrappedText(var27.name, var19, var10 - tenacityFont16.getMiddleOfBox(12.0F) / 2.0F, -1, var17 - var19, 2.0F);
               } else {
                  tenacityFont16.drawString(var27.name, this.x + 13.0F, var10 + 2.0F, -1);
               }

               C438.drawRound(var17, var10 - 1.0F, var15 + 2.0F, 12.0F + var16 * var32.getOutput().floatValue(), 4.0F, new Color(68, 71, 78));
               C438.drawRound(this.x + 114.0F - var14, var10, var15, 10.0F + var16 * var32.getOutput().floatValue(), 3.0F, new Color(30, 31, 35));
               float var20 = this.x + 114.0F - var14 + var15 / 2.0F;
               C333.resetColor();
               tenacityFont16.drawCenteredString(var27.getMode(), var20, var10 + tenacityFont16.getMiddleOfBox(10.0F), -1);
               int var21 = 1;

               for (String var23 : var27.modes) {
                  if (!var23.equalsIgnoreCase(var27.getMode())) {
                     C148 var24 = this.f1631.get(var27).get(var23);
                     boolean var25 = var32.getDirection().equals(C155.FORWARDS)
                        && C424.isHovering(this.x + 115.0F - var14, var10 + var21 * 15, var15, 11.0F, var1, var2);
                     if (var4 == C178.CLICK && var3 == 0 && var25) {
                        this.f1630.put(var9, !this.f1630.get(var9));
                        var27.setCurrentMode(var23);
                     }

                     var24.setDirection(var25 ? C155.FORWARDS : C155.BACKWARDS);
                     var24.setDuration(var25 ? 200 : 350);
                     int var26 = C132.interpolateColor(new Color(128, 134, 141), (Color)var5.getSecond(), var24.getOutput().floatValue());
                     GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                     tenacityFont16.drawCenteredString(
                        var23,
                        var20,
                        var10 + 2.0F + var21 * 15 * var32.getOutput().floatValue(),
                        C132.interpolateColor(new Color(40, 40, 40, 10), new Color(var26), var32.getOutput().floatValue())
                     );
                     var21++;
                  }
               }

               var6 += var16 / 22.0F * var32.getOutput().floatValue();
            }

            if (var9 instanceof C96) {
               C96 var28 = (C96)var9;
               float var33 = var28.isRainbow() ? 100 : 90;
               C438.drawRound(this.x + 12.0F, var10 - 1.0F, 117.0F, var33, 4.0F, new Color(68, 71, 78));
               C438.drawRound(this.x + 13.0F, var10, 115.0F, var33 - 2.0F, 3.0F, new Color(30, 31, 35));
               tenacityFont16.drawCenteredString(var28.name, this.x + 13.0F + 57.5F, var10 + 3.0F, -1);
               if (var28.isRainbow()) {
                  Color var37 = var28.getColor();
                  int var40 = var37.getRed();
                  int var45 = var37.getGreen();
                  int var50 = var37.getBlue();
                  float[] var53 = Color.RGBtoHSB(var40, var45, var50, null);
                  var28.setHue(var53[0]);
                  var28.setSaturation(var53[1]);
                  var28.setBrightness(var53[2]);
               }

               float[] var38 = new float[]{(float)var28.getHue(), (float)var28.getSaturation(), (float)var28.getBrightness()};
               float var41 = this.x + 17.0F;
               float var46 = var10 + 15.0F;
               if (var3 == 0 && var4 == C178.CLICK) {
                  if (C424.isHovering(var41, var46 + 50.0F + 3.0F, 107.0F, 6.0F, var1, var2)) {
                     this.draggingNumber = var9;
                     this.f1637 = true;
                  }

                  if (C424.isHovering(var41, var46, 97.0F, 50.0F, var1, var2)) {
                     this.draggingNumber = var9;
                     this.f1637 = false;
                  }
               }

               if (this.draggingNumber != null && this.draggingNumber.equals(var9)) {
                  if (this.f1637) {
                     var28.setHue(Math.min(1.0F, Math.max(0.0F, (var1 - var41) / 107.0F)));
                  } else {
                     var28.setBrightness(Math.min(1.0F, Math.max(0.0F, 1.0F - (var2 - var46) / 50.0F)));
                     var28.setSaturation(Math.min(1.0F, Math.max(0.0F, (var1 - var41) / 97.0F)));
                  }
               }

               Gui.drawRect2(var41, var46, 97.0, 50.0, Color.getHSBColor(var38[0], 1.0F, 1.0F).getRGB());
               Gui.drawGradientRectSideways2(
                  var41,
                  var46,
                  97.0,
                  50.0,
                  Color.getHSBColor(var38[0], 0.0F, 1.0F).getRGB(),
                  C132.applyOpacity(Color.getHSBColor(var38[0], 0.0F, 1.0F).getRGB(), 0.0F)
               );
               Gui.drawGradientRect2(
                  var41,
                  var46,
                  97.0,
                  50.0,
                  C132.applyOpacity(Color.getHSBColor(var38[0], 1.0F, 0.0F).getRGB(), 0.0F),
                  Color.getHSBColor(var38[0], 1.0F, 0.0F).getRGB()
               );
               float var56 = var46 + 50.0F * (1.0F - var38[2]);
               float var60 = var41 + (97.0F * var38[1] - 1.0F);
               var56 = Math.max(Math.min(var46 + 50.0F - 2.0F, var56), var46);
               var60 = Math.max(Math.min(var41 + 97.0F - 2.0F, var60), var41);
               GL11.glEnable(3042);
               C333.color(-1);
               mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/colorpicker2.png"));
               Gui.drawModalRectWithCustomSizedTexture(var60, var56, 0.0F, 0.0F, 4.0F, 4.0F, 4.0F, 4.0F);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               Gui.drawRect2(var41 + 97.0F + 5.0F, var46, 5.0, 50.0, var28.getColor().getRGB());
               C333.color(-1);
               mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/hue.png"));
               Gui.drawModalRectWithCustomSizedTexture(var41, var46 + 50.0F + 4.5F, 0.0F, 0.0F, 107.0F, 4.0F, 107.0F, 4.0F);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               Gui.drawRect2(var41 + 107.0F * var38[0], var46 + 50.0F + 3.5, 1.0, 6.0, -1);
               tenacityFont14.drawString("Rainbow: ", var41, var46 + 50.0F + 14.0F, -1);
               String var63 = var28.isRainbow() ? "Enabled" : "Disabled";
               float var65 = var41 + tenacityFont14.getStringWidth("Rainbow: ") + 4.0F;
               float var67 = var46 + 50.0F + 13.0F;
               boolean var68 = C424.isHovering(var65, var67, tenacityFont14.getStringWidth(var63) + 4.0F, tenacityFont14.getHeight() + 2, var1, var2);
               if (var4 == C178.CLICK && var68 && var3 == 0) {
                  var28.setRainbow(!var28.isRainbow());
               }

               Color var69 = var28.isRainbow() ? new Color(0, 203, 33) : new Color(203, 0, 33);
               C438.drawRound(var65, var67, tenacityFont14.getStringWidth(var63) + 4.0F, tenacityFont14.getHeight() + 2, 3.0F, var68 ? var69.brighter() : var69);
               tenacityFont14.drawCenteredString(
                  var63,
                  var65 + (tenacityFont14.getStringWidth(var63) + 4.0F) / 2.0F,
                  var67 + tenacityFont14.getMiddleOfBox(tenacityFont14.getHeight() + 2),
                  -1
               );
               if (var28.isRainbow()) {
                  Gui.drawGradientRectSideways2(var41, var67 + 12.0F, 107.0, 4.0, Color.WHITE.getRGB(), Color.RED.getRGB());
                  Gui.drawRect2(var41 + 107.0F * var38[1], var67 + 11.0F, 1.0, 6.0, Color.BLACK.getRGB());
                  boolean var70 = C424.isHovering(var41, var67 + 10.0F, 107.0F, 6.0F, var1, var2);
                  if (var4 == C178.CLICK && var70 && var3 == 0) {
                     this.f1638 = true;
                     this.draggingNumber = var9;
                  }

                  if (var4 == C178.RELEASE && this.f1638) {
                     this.f1638 = false;
                  }

                  if (this.f1638) {
                     var28.getRainbow().setSaturation(Math.min(1.0F, Math.max(0.0F, (var1 - var41) / 107.0F)));
                  }
               }

               var6 = (float)(var6 + (3.5 + (var28.isRainbow() ? 0.5F : 0.0F)));
            }

            if (var9 instanceof C60) {
               C60 var29 = (C60)var9;
               tenacityFont16.drawString(var9.name, this.x + 13.0F, var10 + 2.0F, -1);
               if (var4 == C178.CLICK && var11 && var3 == 0) {
                  this.draggingNumber = var29;
               }

               double var34 = var29.getValue();
               if (this.draggingNumber != null && this.draggingNumber == var9) {
                  float var42 = Math.min(1.0F, Math.max(0.0F, (var1 - (this.x + 14.0F)) / 108.0F));
                  double var47 = var42 * (var29.getMaxValue() - var29.getMinValue()) + var29.getMinValue();
                  var29.setValue(var47);
               }

               String var43 = Double.toString(C42.round(var34, 2));
               tenacityFont16.drawString(var43, this.x + 120.0F - tenacityFont16.getStringWidth(var43), var10 + 2.0F, -1);
               float var48 = (float)((var34 - var29.getMinValue()) / (var29.getMaxValue() - var29.getMinValue()));
               C438.drawRound(this.x + 12.0F, var10 + 13.0F, 110.0F, 5.0F, 2.0F, new Color(30, 31, 35));
               Color var51 = (Color)var5.getFirst();
               float[] var54 = Color.RGBtoHSB(var51.getRed(), var51.getGreen(), var51.getBlue(), null);
               float var58 = var54[1] * var48;
               this.f1634.put(var29, (float)C333.animate(108.0F * var48, this.f1634.get(var29).floatValue(), 0.1));
               C438.drawRound(
                  this.x + 13.0F, var10 + 14.0F, Math.max(4.0F, this.f1634.get(var29)), 3.0F, 1.5F, new Color(Color.HSBtoRGB(var54[0], var58, var54[2]))
               );
               var6 = (float)(var6 + 0.5);
            }

            if (var9 instanceof C466) {
               C466 var30 = (C466)var9;
               tenacityFont16.drawString(var9.name, this.x + 16.0F, var10 + 1.0F, -1);
               C61 var35 = this.f1636.get(var30);
               var35.setBackgroundText("Type here...");
               var35.setXPosition(this.x + 17.0F);
               var35.setYPosition(var10 + 12.0F);
               var35.setWidth(100.0F);
               var35.setHeight(15.0F);
               var35.setOutline(new Color(68, 71, 78));
               var35.setFill(new Color(30, 31, 35));
               var30.setString(var35.getText());
               if (var4 == C178.CLICK) {
                  var35.mouseClicked(var1, var2, var3);
               }

               if (!this.typing) {
                  this.typing = var35.isFocused();
               }

               var35.drawTextBox();
               var6 += 0.5F;
            }

            if (var9 instanceof C214) {
               C148 var31 = this.f1632.get(var9);
               C214 var36 = (C214)var9;
               if (var4 == C178.CLICK && var11 && var3 == 1) {
                  this.f1633.put(var9, !this.f1633.get(var9));
               }

               var31.setDirection(this.f1633.get(var9) ? C155.FORWARDS : C155.BACKWARDS);
               float var39 = var36.getBoolSettings().size() * 15;
               float var44 = var39 * var31.getOutput().floatValue();
               C333.renderRoundedRect(this.x + 11.5F, var10 - 4.5F, 118.0F, 19.0F + var44, 4.0F, new Color(68, 71, 78).getRGB());
               C333.renderRoundedRect(this.x + 13.0F, var10 - 3.0F, 115.0F, 16.0F + var44, 3.0F, new Color(30, 31, 35).getRGB());
               tenacityFont16.drawCenteredString(var36.name, this.x + 70.5F, var10 - 3.0F + 8.0F - tenacityFont16.getHeight() / 2.0F, -1);
               int var49 = 1;

               for (C295 var55 : var36.getBoolSettings()) {
                  C148 var59 = this.f1635.get(var36).get(var55);
                  boolean var62 = var31.getDirection().equals(C155.FORWARDS)
                     && C424.isHovering(this.x + 17.0F, var10 + var49 * 15, tenacityFont16.getStringWidth(var55.name) + 13.0F, 11.0F, var1, var2);
                  if (var4 == C178.CLICK && var3 == 0 && var62) {
                     var36.getSetting(var55.name).toggle();
                  }

                  var59.setDirection(var62 ? C155.FORWARDS : C155.BACKWARDS);
                  Color var64 = var55.isEnabled() ? (Color)var5.getSecond() : new Color(128, 134, 141);
                  int var66 = C132.interpolateColor(var64, var64.brighter(), var59.getOutput().floatValue());
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  C333.drawGoodCircle(
                     this.x + 20.0F,
                     var10 + 5.0F + var49 * 15 * var31.getOutput().floatValue(),
                     2.0F,
                     C132.interpolateColor(new Color(40, 40, 40, 10), new Color(var66), var31.getOutput().floatValue())
                  );
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  tenacityFont16.drawString(
                     var55.name,
                     this.x + 28.0F,
                     var10 + 2.0F + var49 * 15 * var31.getOutput().floatValue(),
                     C132.interpolateColor(new Color(40, 40, 40, 10), new Color(var66), var31.getOutput().floatValue())
                  );
                  var49++;
               }

               var6 += var39 / 22.0F * var31.getOutput().floatValue();
            }

            var6++;
         }
      }

      this.maxScroll = var6 * 22.0F;
   }
}
