package a.modules.impl.render;

import java.awt.Color;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C105 implements C292 {
   private final C72 f595;
   private final HashMap<C60, Float> f596 = new HashMap<>();
   private final HashMap<C466, C61> f597 = new HashMap<>();
   private final HashMap<C96, C148> f598 = new HashMap<>();
   private final HashMap<C52, C148> f599 = new HashMap<>();
   private final HashMap<C214, C148> f600 = new HashMap<>();
   public float size;
   public Color actualColor;
   public float x;
   public float y;
   public float rectWidth;
   public C41 draggingNumber;
   private boolean f601;
   private boolean f602;
   public boolean typing;

   public C105(C72 var1) {
      this.f595 = var1;

      for (C41 var3 : var1.getSettingsList()) {
         if (var3 instanceof C60) {
            this.f596.put((C60)var3, 0.0F);
         }

         if (var3 instanceof C466) {
            C466 var4 = (C466)var3;
            C61 var5 = new C61(tenacityFont14);
            var5.setText(var4.getString());
            var5.setCursorPositionZero();
            this.f597.put(var4, var5);
         }

         if (var3 instanceof C96) {
            C96 var6 = (C96)var3;
            C148 var9 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
            this.f598.put(var6, var9);
         }

         if (var3 instanceof C52) {
            C52 var7 = (C52)var3;
            C148 var10 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
            this.f599.put(var7, var10);
         }

         if (var3 instanceof C214) {
            C214 var8 = (C214)var3;
            C148 var11 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
            this.f600.put(var8, var11);
         }
      }
   }

   @Override
   public void initGui() {
      for (Entry var2 : this.f597.entrySet()) {
         ((C61)var2.getValue()).setText(((C466)var2.getKey()).getString());
         ((C61)var2.getValue()).setCursorPositionZero();
      }
   }

   @Override
   public void keyTyped(char var1, int var2) {
      for (Entry var4 : this.f597.entrySet()) {
         ((C61)var4.getValue()).keyTyped(var1, var2);
      }
   }

   public void handle(int var1, int var2, int var3, C178 var4) {
      this.typing = false;
      float var6 = 0.0F;
      Color var7 = this.actualColor;
      Color var8 = new Color(64, 68, 75);

      for (C41 var10 : this.f595.getSettingsList()) {
         if (!var10.cannotBeShown() && !(var10 instanceof C369)) {
            float var11 = this.y + var6 * 16.0F;
            float var12 = (float)C42.roundToHalf(this.y + tenacityFont16.getMiddleOfBox(16.0F) + var6 * 16.0F);
            if (var10 instanceof C60) {
               C60 var13 = (C60)var10;
               tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
               String var14 = String.valueOf(C42.round(var13.getValue(), 2));
               var14 = var14.contains(".") ? var14.replaceAll("0*$", "").replaceAll("\\.$", "") : var14;
               String var15 = Double.toString(C42.round(var13.getMaxValue(), 2));
               float var16 = tenacityFont14.getStringWidth(var15);
               Gui.drawRect2(this.x + this.rectWidth - (var16 + 7.0F), var11 + 4.0F, var16 + 4.0F, 8.0, var8.getRGB());
               tenacityFont14.drawCenteredString(var14, this.x + this.rectWidth - (var16 + 5.0F) + var16 / 2.0F, var11 + 6.0F, -1);
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               float var19 = this.x + this.rectWidth - (var16 + 4.0F + 10.0F + 50.0F);
               float var20 = var11 + 8.0F - 1.0F;
               boolean var22 = C424.isHovering(var19, var20 - 2.0F, 50.0F, 6.0F, var1, var2);
               if (var4 == C178.RELEASE) {
                  this.draggingNumber = null;
               }

               if (var4 == C178.CLICK && var22 && var3 == 0) {
                  this.draggingNumber = var13;
               }

               double var23 = var13.getValue();
               if (this.draggingNumber != null && this.draggingNumber == var10) {
                  float var25 = Math.min(1.0F, Math.max(0.0F, (var1 - var19) / 50.0F));
                  double var26 = var25 * (var13.getMaxValue() - var13.getMinValue()) + var13.getMinValue();
                  var13.setValue(var26);
               }

               float var79 = (float)((var23 - var13.getMinValue()) / (var13.getMaxValue() - var13.getMinValue()));
               this.f596.put(var13, (float)C333.animate(50.0F * var79, this.f596.get(var13).floatValue(), 0.1));
               Gui.drawRect2(var19, var20, 50.0, 2.0, var8.getRGB());
               Gui.drawRect2(var19, var20, Math.max(3.0F, this.f596.get(var13)), 2.0, var7.getRGB());
               C333.resetColor();
               Gui.drawRect2(var19 + Math.max(3.0F, this.f596.get(var13)), var20 + 1.0F - 3.0F, 1.5, 6.0, -1);
            }

            if (var10 instanceof C295) {
               C295 var37 = (C295)var10;
               tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
               boolean var43 = var37.isEnabled();
               float var48 = this.x + this.rectWidth - 16.0F;
               float var17 = var11 + 8.0F - 5.0F;
               boolean var18 = C424.isHovering(var48 - 2.0F, var17 - 2.0F, 14.0F, 14.0F, var1, var2);
               if (var4 == C178.CLICK && var18 && var3 == 0) {
                  var37.toggle();
               }

               Color var59 = var43 ? var7 : var8.brighter();
               Gui.drawRect2(var48, var17, 10.0, 10.0, var59.getRGB());
               Gui.drawRect2(var48 + 0.5F, var17 + 0.5F, 9.0, 9.0, var8.getRGB());
               if (var37.isEnabled()) {
                  iconFont16.drawCenteredString("o", var48 + 5.0F, var17 + iconFont16.getMiddleOfBox(10.0F) + 0.5F, Color.WHITE);
               }
            }

            if (var10 instanceof C96) {
               C96 var38 = (C96)var10;
               C148 var44 = this.f598.get(var38);
               tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
               boolean var49 = C424.isHovering(this.x + this.rectWidth - 25.0F, var12 - 1.0F, 20.0F, 6.0F, var1, var2);
               if (var49 && var3 == 1 && var4 == C178.CLICK) {
                  var44.changeDirection();
               }

               Gui.drawRect2(
                  this.x + this.rectWidth - 25.0F, var12 - 1.0F, 20.0, 6.0, var49 ? C132.darker(var38.getColor(), 0.7F).getRGB() : var38.getColor().getRGB()
               );
               if (var44.isDone() && var44.getDirection().equals(C155.FORWARDS) || !var44.isDone()) {
                  if (var38.isRainbow()) {
                     Color var51 = var38.getColor();
                     int var55 = var51.getRed();
                     int var60 = var51.getGreen();
                     int var64 = var51.getBlue();
                     float[] var21 = Color.RGBtoHSB(var55, var60, var64, null);
                     var38.setHue(var21[0]);
                     var38.setSaturation(var21[1]);
                     var38.setBrightness(var21[2]);
                  }

                  float[] var52 = new float[]{(float)var38.getHue(), (float)var38.getSaturation(), (float)var38.getBrightness()};
                  float var56 = this.x + 5.0F;
                  float var61 = var11 + 20.0F;
                  float var67 = 10.0F + 35.0F * var44.getOutput().floatValue();
                  if (var4 == C178.CLICK && var3 == 0) {
                     if (C424.isHovering(var56 + 115.0F + 5.0F, var61, 5.0F, var67, var1, var2)) {
                        this.draggingNumber = var10;
                        this.f601 = true;
                     }

                     if (C424.isHovering(var56, var61, 115.0F, var67, var1, var2)) {
                        this.draggingNumber = var10;
                        this.f601 = false;
                     }
                  }

                  if (var4 == C178.RELEASE) {
                     this.draggingNumber = null;
                  }

                  if (this.draggingNumber != null && this.draggingNumber.equals(var10)) {
                     if (this.f601) {
                        var38.setHue(Math.min(1.0F, Math.max(0.0F, (var2 - var61) / var67)));
                     } else {
                        var38.setBrightness(Math.min(1.0F, Math.max(0.0F, 1.0F - (var2 - var61) / var67)));
                        var38.setSaturation(Math.min(1.0F, Math.max(0.0F, (var1 - var56) / 115.0F)));
                     }
                  }

                  int var71 = C132.applyOpacity(Color.getHSBColor(var52[0], 1.0F, 1.0F).getRGB(), var44.getOutput().floatValue());
                  int var74 = C132.applyOpacity(Color.getHSBColor(var52[0], 0.0F, 1.0F).getRGB(), var44.getOutput().floatValue());
                  int var24 = C132.applyOpacity(Color.getHSBColor(var52[0], 1.0F, 0.0F).getRGB(), var44.getOutput().floatValue());
                  C132.applyOpacity(Color.getHSBColor(var52[0], 0.0F, 0.0F).getRGB(), var44.getOutput().floatValue());
                  Gui.drawRect2(var56, var61, 115.0, var67, var71);
                  Gui.drawGradientRectSideways2(var56, var61, 115.0, var67, var74, C132.applyOpacity(Color.getHSBColor(var52[0], 0.0F, 1.0F).getRGB(), 0.0F));
                  Gui.drawGradientRect2(var56, var61, 115.0, var67, C132.applyOpacity(Color.getHSBColor(var52[0], 1.0F, 0.0F).getRGB(), 0.0F), var24);
                  int var81 = C132.applyOpacity(var8.getRGB(), var44.getOutput().floatValue());
                  int var27 = C132.applyOpacity(-1, var44.getOutput().floatValue());
                  float var28 = tenacityFont14.getStringWidth("R: 255") + 6.0F;
                  Gui.drawRect2(var56, var61 + var67 + 4.0F, var28, 8.0, var81);
                  Gui.drawRect2(var56 + var28 + 5.0F, var61 + var67 + 4.0F, var28, 8.0, var81);
                  Gui.drawRect2(var56 + var28 * 2.0F + 10.0F, var61 + var67 + 4.0F, var28, 8.0, var81);
                  int var29 = new Color(255, 0, 0, (int)(255.0F * var44.getOutput().floatValue())).getRGB();
                  int var30 = new Color(0, 255, 0, (int)(255.0F * var44.getOutput().floatValue())).getRGB();
                  int var31 = new Color(0, 0, 255, (int)(255.0F * var44.getOutput().floatValue())).getRGB();
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  tenacityFont14.drawCenteredString("R§f: " + var38.getColor().getRed(), var56 + 2.5F + 10.0F, var61 + var67 + 6.0F, var29);
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  tenacityFont14.drawCenteredString("G§f: " + var38.getColor().getGreen(), var56 + var28 + 5.0F + var28 / 2.0F, var61 + var67 + 6.0F, var30);
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  tenacityFont14.drawCenteredString("B§f: " + var38.getColor().getBlue(), var56 + var28 * 2.0F + 12.5F + 10.0F, var61 + var67 + 6.0F, var31);
                  float var32 = var56 + var28 * 2.0F + 10.0F + var28 + 3.0F;
                  tenacityFont14.drawString("Rainbow: ", var32, var61 + var67 + 6.0F, var27);
                  float var33 = var44.getOutput().floatValue();
                  C438.drawRound(
                     var32 + tenacityFont14.getStringWidth("Rainbow: ") + 4.0F,
                     var61 + var67 + 5.5F,
                     6.0F,
                     6.0F,
                     2.5F,
                     C132.applyOpacity(var38.isRainbow() ? this.actualColor : var8, var33)
                  );
                  if (var4 == C178.CLICK
                     && var3 == 0
                     && C424.isHovering(var32 + tenacityFont14.getStringWidth("Rainbow: ") + 3.0F, var61 + var67 + 5.0F, 7.0F, 7.0F, var1, var2)) {
                     var38.setRainbow(!var38.isRainbow());
                  }

                  float var34 = var61 + var67 * (1.0F - var52[2]);
                  float var35 = var56 + (115.0F * var52[1] - 1.0F);
                  var34 = Math.max(Math.min(var61 + var67 - 2.0F, var34), var61);
                  var35 = Math.max(Math.min(var56 + 115.0F - 2.0F, var35), var56);
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  GL11.glEnable(3042);
                  C333.color(var27);
                  mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/colorpicker2.png"));
                  Gui.drawModalRectWithCustomSizedTexture(var35, var34, 0.0F, 0.0F, 4.0F, 4.0F, 4.0F, 4.0F);
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  C333.color(var27);
                  mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/hue2.png"));
                  Gui.drawModalRectWithCustomSizedTexture(var56 + 115.0F + 5.0F, var61, 0.0F, 0.0F, 5.0F, var67, 5.0F, var67);
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  Gui.drawRect2(var56 + 115.0F + 5.0F, var61 + var67 * var52[0], 5.0, 1.0, var27);
                  if (var38.isRainbow()) {
                     Gui.drawGradientRect2(var56 + 115.0F + 15.0F, var61, 5.0, var67, var27, Color.RED.getRGB());
                     Gui.drawRect2(var56 + 115.0F + 15.0F, var61 + var67 * var52[1], 5.0, 1.0, Color.BLACK.getRGB());
                     boolean var36 = C424.isHovering(var56 + 115.0F + 15.0F, var61, 5.0F, var67, var1, var2);
                     if (var4 == C178.CLICK && var3 == 0 && var36) {
                        this.f602 = true;
                        this.draggingNumber = var10;
                     }

                     if (var4 == C178.RELEASE && this.f602) {
                        this.f602 = false;
                        this.draggingNumber = null;
                     }

                     if (this.f602) {
                        var38.getRainbow().setSaturation(Math.min(1.0F, Math.max(0.0F, (var2 - var61) / var67)));
                     }
                  }
               }

               var6 += 4.0F * var44.getOutput().floatValue();
            }

            if (var10 instanceof C466) {
               C466 var39 = (C466)var10;
               C333.resetColor();
               tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
               C61 var45 = this.f597.get(var39);
               var45.setBackgroundText("Type Here...");
               var45.setXPosition(this.x + this.rectWidth - 65.0F);
               var45.setYPosition(var11 + 8.0F - 5.0F);
               var45.setWidth(60.0F);
               var45.setHeight(10.0F);
               var45.setDrawingBackground(false);
               if (var4 == C178.CLICK) {
                  var45.mouseClicked(var1, var2, var3);
               }

               var45.drawTextBox();
               this.typing = var45.isFocused();
               var39.setString(var45.getText());
            }

            if (var10 instanceof C52) {
               C52 var40 = (C52)var10;
               tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
               float var46 = tenacityFont14.getStringWidth(C18.getLongestModeName(var40.modes)) + 10.0F;
               float var50 = var11 + 8.0F - 5.0F;
               boolean var53 = C424.isHovering(this.x + this.rectWidth - (var46 + 5.0F), var50, var46, 10.0F, var1, var2);
               C148 var57 = this.f599.get(var40);
               if (!var57.isDone() || var57.getDirection().equals(C155.FORWARDS)) {
                  Color var62 = C132.darker(var8, 0.8F);
                  Gui.drawRect2(
                     this.x + this.rectWidth - (var46 + 5.0F),
                     var50 + 10.0F,
                     var46,
                     (var40.modes.size() - 1) * 10.0F * var57.getOutput().floatValue(),
                     var62.getRGB()
                  );
                  float var65 = 0.0F;

                  for (String var72 : var40.modes) {
                     if (!var72.equals(var40.getMode())) {
                        float var75 = var50 + 3.5F + 6.0F * var57.getOutput().floatValue() + tenacityFont14.getMiddleOfBox(10.0F) + var65;
                        boolean var77 = C424.isHovering(
                              this.x + this.rectWidth - (var46 + 5.0F), var75 - tenacityFont14.getMiddleOfBox(10.0F), var46, 10.0F, var1, var2
                           )
                           && var57.isDone();
                        if (var77 && var3 == 0 && var4 == C178.CLICK) {
                           var40.setCurrentMode(var72);
                           var57.setDirection(C155.BACKWARDS);
                           return;
                        }

                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        Gui.drawRect2(
                           this.x + this.rectWidth - (var46 + 5.0F),
                           var75 - tenacityFont14.getMiddleOfBox(10.0F),
                           var46,
                           10.0,
                           C132.applyOpacity(var77 ? var7 : var62, var57.getOutput().floatValue()).getRGB()
                        );
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        tenacityFont14.drawString(var72, this.x + this.rectWidth - (var46 + 3.0F), var75, C132.applyOpacity(-1, var57.getOutput().floatValue()));
                        var65 += 10.0F * var57.getOutput().floatValue();
                     }
                  }
               }

               Gui.drawRect2(this.x + this.rectWidth - (var46 + 5.0F), var50, var46, 10.0, var8.getRGB());
               tenacityFont14.drawString(var40.getMode(), this.x + this.rectWidth - (var46 + 5.0F) + 2.0F, var50 + tenacityFont14.getMiddleOfBox(10.0F), -1);
               if (var53 && var3 == 1 && var4 == C178.CLICK) {
                  var57.changeDirection();
               }

               C333.drawClickGuiArrow(this.x + this.rectWidth - 11.0F, var50 + 5.0F - 1.0F, 4.0F, var57, -1);
               var6 += (2.0F + (var40.modes.size() - 1) * 10.0F) / 16.0F * var57.getOutput().floatValue();
            }

            if (var10 instanceof C214) {
               C214 var41 = (C214)var10;
               C148 var47 = this.f600.get(var41);
               tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
               float var54 = var11 + 8.0F - 5.0F;
               Collection var58 = var41.getBoolSettings();
               int var63 = var58.size();
               int var66 = (int)var58.stream().filter(C295::isEnabled).count();
               if (!var47.isDone() || var47.getDirection().equals(C155.FORWARDS)) {
                  Color var69 = C132.darker(var8, 0.9F);
                  Gui.drawRect2(this.x + this.rectWidth - 70.0F, var54 + 10.0F, 65.0, (1.0F + var63 * 10.0F) * var47.getOutput().floatValue(), var69.getRGB());
                  float var73 = 0.0F;

                  for (C295 var78 : var58) {
                     boolean var80 = var78.isEnabled();
                     float var82 = var54 + 4.0F + 7.0F * var47.getOutput().floatValue() + tenacityFont14.getMiddleOfBox(10.0F) + var73;
                     boolean var83 = C424.isHovering(this.x + this.rectWidth - 70.0F, var82 - tenacityFont14.getMiddleOfBox(10.0F), 65.0F, 10.0F, var1, var2);
                     if (var83 && var3 == 0 && var4 == C178.CLICK) {
                        var78.toggle();
                     }

                     Color var84 = var80 ? var7 : var69;
                     int var85 = var83 ? C132.darker(var84, 0.8F).getRGB() : var84.getRGB();
                     C333.resetColor();
                     Gui.drawRect2(
                        this.x + this.rectWidth - 70.0F,
                        var82 - tenacityFont14.getMiddleOfBox(10.0F),
                        65.0,
                        10.0,
                        C132.applyOpacity(var85, var47.getOutput().floatValue())
                     );
                     C333.resetColor();
                     tenacityFont14.drawString(var78.name, this.x + this.rectWidth - 67.0F, var82, C132.applyOpacity(-1, var47.getOutput().floatValue()));
                     var73 += 10.0F * var47.getOutput().floatValue();
                  }
               }

               Gui.drawRect2(this.x + this.rectWidth - 70.0F, var54, 65.0, 10.0, var8.getRGB());
               tenacityFont14.drawCenteredString(
                  var66 + "/" + var63 + " enabled", this.x + this.rectWidth - 70.0F + 32.5F, var54 + tenacityFont14.getMiddleOfBox(10.0F), -1
               );
               boolean var70 = C424.isHovering(this.x + this.rectWidth - 70.0F, var54, 65.0F, 10.0F, var1, var2);
               if (var70 && var3 == 1 && var4 == C178.CLICK) {
                  var47.changeDirection();
               }

               C333.drawClickGuiArrow(this.x + this.rectWidth - 11.0F, var54 + 5.0F - 1.0F, 4.0F, var47, -1);
               var6 += (2.0F + var41.getBoolSettings().size() * 10.0F) / 16.0F * var47.getOutput().floatValue();
            }

            var6++;
         }
      }

      this.size = var6 * 16.0F;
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
}
