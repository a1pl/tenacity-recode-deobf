package a.core.render.fonts;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class C82 implements C292 {
   private final C72 f419;
   public C148 settingHeightScissor;
   private final HashMap<C369, C148[]> f420 = new HashMap<>();
   private final HashMap<C60, Float> f421 = new HashMap<>();
   private final HashMap<C60, C148[]> f422 = new HashMap<>();
   private final HashMap<C295, C148[]> f423 = new HashMap<>();
   private final HashMap<C52, C148[]> f424 = new HashMap<>();
   private final HashMap<C52, Boolean> f425 = new HashMap<>();
   private final HashMap<C52, HashMap<String, C148>> f426 = new HashMap<>();
   private final HashMap<C96, C148[]> f427 = new HashMap<>();
   private final HashMap<C214, C148[]> f428 = new HashMap<>();
   private final HashMap<C214, HashMap<C295, C148[]>> f429 = new HashMap<>();
   public C72 binding;
   public C41 draggingNumber;
   public float x;
   public float y;
   public float width;
   public float rectHeight;
   public float panelLimitY;
   public int alphaAnimation;
   public double settingSize;
   private final HashMap<C466, C61> f430 = new HashMap<>();
   private boolean f431;
   private boolean f432;
   private static final String f433 = "o";

   public C82(C72 var1) {
      this.f419 = var1;

      for (C41 var3 : var1.getSettingsList()) {
         if (var3 instanceof C369) {
            this.f420.put((C369)var3, new C148[]{new C74(250, 1.0, C155.BACKWARDS), new C324(225, 1.0, C155.BACKWARDS)});
         }

         if (var3 instanceof C60) {
            this.f421.put((C60)var3, 0.0F);
            this.f422.put((C60)var3, new C148[]{new C324(250, 1.0, C155.BACKWARDS), new C324(200, 1.0, C155.BACKWARDS)});
         }

         if (var3 instanceof C295) {
            this.f423.put((C295)var3, new C148[]{new C324(225, 1.0, C155.BACKWARDS), new C324(200, 1.0, C155.BACKWARDS)});
         }

         if (var3 instanceof C52) {
            C52 var4 = (C52)var3;
            this.f425.put(var4, false);
            this.f424.put(var4, new C148[]{new C324(225, 1.0, C155.BACKWARDS), new C74(250, 1.0, C155.BACKWARDS)});
            HashMap var5 = new HashMap();

            for (String var7 : var4.modes) {
               var5.put(var7, new C324(225, 1.0, C155.BACKWARDS));
            }

            this.f426.put(var4, var5);
         }

         if (var3 instanceof C96) {
            this.f427.put((C96)var3, new C148[]{new C324(250, 1.0, C155.BACKWARDS), new C324(250, 1.0, C155.BACKWARDS)});
         }

         if (var3 instanceof C214) {
            C214 var8 = (C214)var3;
            this.f428.put(var8, new C148[]{new C324(225, 1.0, C155.BACKWARDS), new C324(250, 1.0, C155.BACKWARDS)});
            HashMap var10 = new HashMap();

            for (C295 var12 : var8.getBoolSettings()) {
               var10.put(var12, new C148[]{new C324(225, 1.0), new C43(300, 1.0, 2.0F)});
            }

            this.f429.put(var8, var10);
         }

         if (var3 instanceof C466) {
            C61 var9 = new C61(tenacityFont18);
            var9.setText(((C466)var3).getString());
            var9.setCursorPositionZero();
            this.f430.put((C466)var3, var9);
         }
      }
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (this.binding == null) {
         for (Entry var4 : this.f430.entrySet()) {
            if (((C61)var4.getValue()).isFocused()) {
               if (var2 == 1) {
                  ((C61)var4.getValue()).setFocused(false);
                  return;
               }

               ((C61)var4.getValue()).keyTyped(var1, var2);
               ((C466)var4.getKey()).setString(((C61)var4.getValue()).getText());
            }
         }
      } else {
         if (var2 != 57 && var2 != 1 && var2 != 211) {
            this.binding.getKeybind().setCode(var2);
         } else {
            this.binding.getKeybind().setCode(0);
         }

         this.binding = null;
      }
   }

   public void handle(int var1, int var2, int var3, C178 var4) {
      float var5 = this.alphaAnimation / 255.0F;
      Color var6 = new Color(255, 255, 255, this.alphaAnimation);
      Color var7 = new Color(48, 50, 55, this.alphaAnimation);
      Color var8 = C132.brighter(var7, 0.8F);
      C179 var9 = C296.getClientColors();
      Color var10 = C132.applyOpacity((Color)var9.getFirst(), var5);
      Color var11 = C132.applyOpacity((Color)var9.getSecond(), var5);
      double var12 = 0.0;
      this.f432 = this.binding != null || this.f430.values().stream().anyMatch(C61::isFocused);

      for (C41 var15 : this.f419.getSettingsList()) {
         if (!var15.cannotBeShown()) {
            float var16 = (float)C42.roundToHalf(this.y + var12 * this.rectHeight);
            if (var15 instanceof C369) {
               C369 var17 = (C369)var15;
               String var18 = Keyboard.getKeyName(var17.getCode());
               float var19 = tenacityBoldFont18.getStringWidth(var18);
               float var20 = this.x + this.width - (var19 + 7.0F);
               float var21 = var16 + tenacityBoldFont18.getMiddleOfBox(this.rectHeight) - 1.0F;
               boolean var22 = this.isClickable(var21 + tenacityBoldFont18.getHeight() + 4.0F)
                  && C424.isHovering(var20, var21, var19 + 4.0F, tenacityBoldFont18.getHeight() + 4, var1, var2);
               if (var4 == C178.CLICK && var22 && var3 == 0) {
                  this.binding = this.f419;
                  return;
               }

               C148[] var23 = this.f420.get(var17);
               var23[0].setDirection(var22 ? C155.FORWARDS : C155.BACKWARDS);
               var23[1].setDirection(this.binding == this.f419 ? C155.FORWARDS : C155.BACKWARDS);
               tenacityFont18.drawString("Bind", this.x + 5.0F, var16 + tenacityFont18.getMiddleOfBox(this.rectHeight) + 1.0F, var6.getRGB());
               C438.drawRound(
                  var20 - 2.0F,
                  var21 - 1.0F,
                  var19 + 4.0F,
                  tenacityBoldFont18.getHeight() + 3.5F,
                  5.0F,
                  C132.applyOpacity(var8, (float)(0.4 + 0.2 * var23[0].getOutput()))
               );
               tenacityBoldFont18.drawString(
                  var18,
                  var20,
                  var16 + tenacityBoldFont18.getMiddleOfBox(this.rectHeight) + 1.0F,
                  C132.interpolateColor(var6, var11, var23[1].getOutput().floatValue())
               );
            }

            if (var15 instanceof C60) {
               C60 var41 = (C60)var15;
               String var47 = Double.toString(C42.round(var41.getValue(), 2));
               float var53 = tenacityFont18.getStringWidth(var41.name + ": ");
               float var58 = tenacityBoldFont18.getStringWidth(var47);
               float var62 = this.x + this.width / 2.0F - (var53 + var58) / 2.0F;
               float var67 = var16 + tenacityFont18.getMiddleOfBox(this.rectHeight) - tenacityFont18.getMiddleOfBox(this.rectHeight) / 2.0F + 1.0F;
               GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
               tenacityFont18.drawString(var41.name + ": ", var62, var67, var6.getRGB());
               tenacityBoldFont18.drawString(var47, var62 + var53, var67, var6.getRGB());
               float var71 = this.width - 10.0F;
               float var24 = var16 + 18.0F;
               boolean var25 = this.isClickable(var24 + 6.0F) && C424.isHovering(this.x + 5.0F, var24, var71, 6.0F, var1, var2);
               C148 var26 = this.f422.get(var41)[0];
               C148 var27 = this.f422.get(var41)[1];
               if (var4 == C178.RELEASE) {
                  this.draggingNumber = null;
               }

               var26.setDirection(!var25 && this.draggingNumber != var41 ? C155.BACKWARDS : C155.FORWARDS);
               var27.setDirection(this.draggingNumber == var41 ? C155.FORWARDS : C155.BACKWARDS);
               if (var4 == C178.CLICK && var25 && var3 == 0) {
                  this.draggingNumber = var41;
               }

               if (this.draggingNumber == var41) {
                  float var28 = Math.min(1.0F, Math.max(0.0F, (var1 - (this.x + 5.0F)) / var71));
                  var41.setValue(var28 * (var41.getMaxValue() - var41.getMinValue()) + var41.getMinValue());
               }

               double var90 = var41.getValue();
               float var30 = (float)((var90 - var41.getMinValue()) / (var41.getMaxValue() - var41.getMinValue()));
               float var31 = (float)C333.animate(var71 * var30, this.f421.get(var41).floatValue(), 0.1);
               this.f421.put(var41, var31);
               C438.drawRound(this.x + 5.0F, var24, var71, 3.0F, 1.5F, C132.applyOpacity(var8, (float)(0.4F + 0.2 * var26.getOutput())));
               C438.drawRound(this.x + 5.0F, var24, Math.max(4.0F, var31), 3.0F, 1.5F, var11);
               C333.drawGoodCircle(this.x + 4.0F + Math.max(4.0F, var31), var24 + 1.5F, 3.75F, var11.getRGB());
               var12 += 0.5;
            }

            if (var15 instanceof C295) {
               C295 var42 = (C295)var15;
               C148 var48 = this.f423.get(var42)[0];
               C148 var54 = this.f423.get(var42)[1];
               C333.resetColor();
               GlStateManager.enableBlend();
               tenacityFont18.drawString(var42.name, (float)C42.roundToHalf(this.x + 4.0F), var16 + 5.0F, var6.getRGB());
               float var63 = this.x + this.width - 22.0F;
               float var68 = var16 + tenacityFont18.getMiddleOfBox(this.rectHeight) - 1.0F;
               boolean var72 = this.isClickable(var68 + 8.0F) && C424.isHovering(var63, var68, 16.0F, 8.0F, var1, var2);
               var54.setDirection(var72 ? C155.FORWARDS : C155.BACKWARDS);
               if (var4 == C178.CLICK && var72 && var3 == 0) {
                  var42.toggle();
               }

               var48.setDirection(var42.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
               Color var76 = C132.interpolateColorC(C132.applyOpacity(var8, 0.5F), C132.applyOpacity(var10, 0.8F), var48.getOutput().floatValue());
               C438.drawRound(var63, var68 + 2.0F, 16.0F, 4.5F, 2.0F, var76);
               float var80 = (float)(this.x + this.width - 22.0F + 11.0 * var48.getOutput());
               C438.drawRound(var80, var68 + 1.0F, 6.5F, 6.5F, 3.0F, var6);
            }

            if (var15 instanceof C52) {
               C52 var43 = (C52)var15;
               C148 var49 = this.f424.get(var43)[0];
               C148 var55 = this.f424.get(var43)[1];
               float var59 = this.x + 5.0F;
               float var64 = var16 + 5.0F;
               float var69 = this.width - 10.0F;
               float var73 = this.rectHeight + 7.0F;
               boolean var77 = this.isClickable(var64 + var73) && C424.isHovering(var59, var64, var69, var73, var1, var2);
               if (var4 == C178.CLICK && var77 && var3 == 1) {
                  this.f425.put(var43, !this.f425.get(var43));
               }

               var49.setDirection(var77 ? C155.FORWARDS : C155.BACKWARDS);
               var55.setDirection(this.f425.get(var43) ? C155.FORWARDS : C155.BACKWARDS);
               float var81 = (var43.modes.size() - 1) * this.rectHeight;
               float var84 = var55.getOutput().floatValue();
               C438.drawRound(var59, var16 + this.rectHeight + 2.0F + 12.0F * var84, var69, var81 * var84, 3.0F, C132.applyOpacity(var8, 0.35F * var84));
               if (!var55.isDone() && var4 == C178.DRAW) {
                  GL11.glEnable(3089);
                  C333.scissorStart(var59, var16 + 7.0F + this.rectHeight + 3.0F * var84, var69, var81 * var84);
               }

               float var87 = 0.0F;

               for (String var29 : var43.modes) {
                  if (!var29.equals(var43.getMode())) {
                     float var97 = var16 + this.rectHeight + 11.0F + (8.0F + var87 * this.rectHeight) * var84;
                     C333.resetColor();
                     boolean var100 = this.isClickable(var97)
                        && var55.getDirection() == C155.FORWARDS
                        && C424.isHovering(var59, var97 - 5.0F, var69, this.rectHeight, var1, var2);
                     C148 var32 = this.f426.get(var43).get(var29);
                     if (var4 == C178.CLICK && var3 == 0 && var100) {
                        this.f425.put(var43, false);
                        var43.setCurrentMode(var29);
                     }

                     var32.setDirection(var100 ? C155.FORWARDS : C155.BACKWARDS);
                     if (var32.finished(C155.FORWARDS) || !var32.isDone()) {
                        C438.drawRound(var59, var97 - 5.0F, var69, this.rectHeight, 3.0F, C132.applyOpacity(var6, (float)(0.2F * var32.getOutput())));
                     }

                     tenacityFont18.drawString(var29, this.x + 13.0F, var97, C132.applyOpacity(var6, var84).getRGB());
                     var87++;
                  }
               }

               if (!var55.isDone() && var4 == C178.DRAW) {
                  C333.scissorEnd();
               }

               C438.drawRound(var59, var64, var69, var73, 3.0F, C132.applyOpacity(var8, 0.45F));
               if (!var49.isDone() || var49.finished(C155.FORWARDS)) {
                  C438.drawRound(var59, var64, var69, var73, 3.0F, C132.applyOpacity(var6, (float)(0.2F * var49.getOutput())));
               }

               float var92 = var69 * var84;
               if (var55.finished(C155.FORWARDS) || !var55.isDone()) {
                  C438.drawRound(var59 + (var69 / 2.0F - var92 / 2.0F), var16 + this.rectHeight + 10.5F, Math.max(2.0F, var92), 1.5F, 0.5F, var11);
               }

               tenacityFont14.drawString(var43.name, this.x + 13.0F, var16 + 9.0F, var6.getRGB());
               C333.resetColor();
               tenacityBoldFont18.drawString(var43.getMode(), this.x + 13.0F, (float)(var16 + 17.5), var6.getRGB());
               C333.resetColor();
               C333.drawClickGuiArrow(this.x + this.width - 15.0F, var16 + 17.0F, 5.0F, var55, var6.getRGB());
               var12 += 1.0F + var81 / this.rectHeight * var84;
            }

            if (var15 instanceof C96) {
               C96 var44 = (C96)var15;
               tenacityFont18.drawString(var44.name, this.x + 5.0F, var16 + tenacityFont18.getMiddleOfBox(this.rectHeight), var6.getRGB());
               float var50 = (float)C42.roundToHalf(this.width - 45.0F - (5.0F + tenacityFont18.getStringWidth(var44.name)));
               C148 var56 = this.f427.get(var44)[0];
               C148 var60 = this.f427.get(var44)[1];
               float var65 = (float)(35.0 + var50 * var60.getOutput());
               float var74 = this.x + this.width - (var65 + 5.0F);
               float var78 = var16 + 4.5F;
               boolean var82 = this.isClickable(var78 + 9.0F) && C424.isHovering(var74, var78, var65, 9.0F, var1, var2);
               if (var4 == C178.CLICK && var82 && var3 == 1) {
                  var60.changeDirection();
               }

               var56.setDirection(var82 ? C155.FORWARDS : C155.BACKWARDS);
               Color var85 = var44.getColor();
               Color var88 = new Color(var85.getRed(), var85.getGreen(), var85.getBlue(), this.alphaAnimation);
               C333.renderRoundedRect(var74, var78, var65, 9.0F, 3.0F, C132.interpolateColor(var88, C132.darker(var88, 0.8F), var56.getOutput().floatValue()));
               if (!var60.isDone() || var60.getDirection() == C155.FORWARDS) {
                  float var93 = var60.getOutput().floatValue();
                  float var95 = var93 * (this.alphaAnimation / 255.0F);
                  float[] var98 = new float[]{(float)var44.getHue(), (float)var44.getSaturation(), (float)var44.getBrightness()};
                  float var101 = this.x + 5.0F;
                  float var103 = var16 + 22.0F;
                  float var33 = this.width - 10.0F;
                  float var34 = 15.0F + 50.0F * var93;
                  if (var4 == C178.CLICK && var60.getDirection() == C155.FORWARDS && var3 == 0) {
                     if (this.isClickable(var103 + var34 + 5.0F) && C424.isHovering(var101, var103 + var34 + 5.0F, var33, 5.0F, var1, var2)) {
                        this.draggingNumber = var15;
                        this.f431 = true;
                     }

                     if (this.isClickable(var103) && C424.isHovering(var101, var103, var33, var34, var1, var2)) {
                        this.draggingNumber = var15;
                        this.f431 = false;
                     }
                  }

                  if (var4 == C178.RELEASE) {
                     this.draggingNumber = null;
                  }

                  if (this.draggingNumber != null && this.draggingNumber.equals(var15)) {
                     if (this.f431) {
                        var44.setHue(Math.min(1.0F, Math.max(0.0F, (var1 - var101) / 100.0F)));
                     } else {
                        var44.setBrightness(Math.min(1.0F, Math.max(0.0F, 1.0F - (var2 - var103) / var34)));
                        var44.setSaturation(Math.min(1.0F, Math.max(0.0F, (var1 - var101) / var33)));
                     }
                  }

                  C333.setAlphaLimit(0.0F);
                  Color var35 = C132.applyOpacity(Color.getHSBColor(var98[0], 1.0F, 1.0F), var95);
                  Color var36 = C132.applyOpacity(Color.getHSBColor(var98[0], 0.0F, 1.0F), var95);
                  Color var37 = C132.applyOpacity(Color.getHSBColor(var98[0], 1.0F, 0.0F), var95);
                  Gui.drawRect2(var101, var103, var33, var34, var35.getRGB());
                  Gui.drawGradientRectSideways2(
                     var101, var103, var33, var34, var36.getRGB(), C132.applyOpacity(Color.getHSBColor(var98[0], 0.0F, 1.0F).getRGB(), 0.0F)
                  );
                  Gui.drawGradientRect2(var101, var103, var33, var34, C132.applyOpacity(Color.getHSBColor(var98[0], 1.0F, 0.0F).getRGB(), 0.0F), var37.getRGB());
                  float var38 = Math.max(Math.min(var103 + var34 - 2.0F, var103 + var34 * (1.0F - var98[2])), var103);
                  float var39 = Math.max(Math.min(var101 + var33 - 2.0F, var101 + var33 * var98[1] - 1.0F), var101);
                  int var40 = C132.applyOpacity(-1, var95);
                  GL11.glEnable(3042);
                  C333.color(var40);
                  mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/colorpicker2.png"));
                  Gui.drawModalRectWithCustomSizedTexture(var39, var38, 0.0F, 0.0F, 4.0F, 4.0F, 4.0F, 4.0F);
                  C333.resetColor();
                  mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/hue.png"));
                  C438.drawRoundTextured(var101, var103 + var34 + 5.0F, var33, 5.0F, 2.0F, var95);
                  GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                  C333.drawGoodCircle(var101 + var33 * var98[0], var103 + var34 + 7.5F, 4.0F, var40);
                  C333.resetColor();
                  C333.drawGoodCircle(var101 + var33 * var98[0], var103 + var34 + 7.5F, 2.5F, var35.getRGB());
               }

               var12 += 5.0 * var60.getOutput();
            }

            if (var15 instanceof C466) {
               C466 var45 = (C466)var15;
               C61 var51 = this.f430.get(var45);
               if (var51 == null) {
                  var51 = new C61(tenacityFont18);
                  var51.setText(var45.getString());
                  var51.setCursorPositionZero();
                  this.f430.put(var45, var51);
               }

               C333.resetColor();
               tenacityFont16.drawString(var45.name, this.x + 5.0F, var16 + 2.0F, var6.getRGB());
               var51.setXPosition(this.x + 5.0F);
               var51.setYPosition(var16 + 15.0F);
               var51.setWidth(this.width - 10.0F);
               var51.setHeight(10.0F);
               var51.setOutline(C132.brighter(var7, 0.7F));
               var51.setFill(var7);
               if (var4 == C178.CLICK) {
                  var51.mouseClicked(var1, var2, var3);
               }

               var51.drawTextBox();
               var45.setString(var51.getText());
               if (var51.isFocused()) {
                  this.f432 = true;
               }

               var12++;
            }

            if (var15 instanceof C214) {
               C214 var46 = (C214)var15;
               C148 var52 = this.f428.get(var46)[0];
               C148 var57 = this.f428.get(var46)[1];
               float var61 = this.x + 5.0F;
               float var66 = var16 + 5.0F;
               float var70 = this.width - 10.0F;
               float var75 = this.rectHeight + 7.0F;
               boolean var79 = this.isClickable(var66 + var75) && C424.isHovering(var61, var66, var70, var75, var1, var2);
               if (var4 == C178.CLICK && var79 && var3 == 1) {
                  var57.changeDirection();
               }

               var52.setDirection(var79 ? C155.FORWARDS : C155.BACKWARDS);
               float var83 = var46.getBoolSettings().size() * this.rectHeight;
               float var86 = var57.getOutput().floatValue();
               C438.drawRound(var61, var16 + 5.0F + this.rectHeight + 10.0F * var86, var70, var83 * var86, 3.0F, C132.applyOpacity(var8, 0.45F * var86));
               if (!var57.isDone() && var4 == C178.DRAW) {
                  GL11.glEnable(3089);
                  C333.scissorStart(var61, var16 + this.rectHeight + 7.0F + 4.0F * var86, var70, var83 * var86);
               }

               int var89 = 0;

               for (C295 var96 : var46.getBoolSettings()) {
                  float var99 = var16 + this.rectHeight + 8.0F + (12.0F + var89 * this.rectHeight) * var86;
                  boolean var102 = var57.getDirection() == C155.FORWARDS
                     && this.isClickable(var99)
                     && C424.isHovering(var61, var99 - 5.0F, var70, this.rectHeight, var1, var2);
                  if (var4 == C178.CLICK && var102 && var3 == 0) {
                     var96.toggle();
                  }

                  C148 var104 = this.f429.get(var46).get(var96)[0];
                  C148 var105 = this.f429.get(var46).get(var96)[1];
                  var105.setDirection(var96.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
                  var104.setDirection(var102 ? C155.FORWARDS : C155.BACKWARDS);
                  C333.resetColor();
                  if (var104.finished(C155.FORWARDS) || !var104.isDone()) {
                     C438.drawRound(var61, var99 - 5.0F, var70, this.rectHeight, 3.0F, C132.applyOpacity(var6, (float)(0.2F * var104.getOutput())));
                  }

                  tenacityFont18.drawString(var96.name, this.x + 10.0F, var99, C132.interpolateColor(new Color(255, 255, 255, 0), var6, var86));
                  C333.setAlphaLimit(0.0F);
                  C333.resetColor();
                  if (!var105.isDone() || var105.getDirection() == C155.FORWARDS) {
                     float var106 = var105.getOutput().floatValue();
                     float var107 = this.x + (this.width - 17.0F);
                     float var108 = var99 + 4.0F;
                     float var109 = iconFont20.getStringWidth("o");
                     float var110 = iconFont20.getHeight();
                     GlStateManager.pushMatrix();
                     GlStateManager.translate(var107 + var109 / 2.0F, var108 + var110 / 2.0F, 0.0F);
                     GlStateManager.scale(var106, var106, 1.0F);
                     GlStateManager.translate(-(var107 + var109 / 2.0F), -(var108 + var110 / 2.0F), 0.0F);
                     iconFont20.drawSmoothString(
                        "o", this.x + (this.width - 20.0F), var99 + 2.0F, C132.interpolateColor(new Color(255, 255, 255, 0), var11, var86)
                     );
                     GlStateManager.popMatrix();
                  }

                  C333.setAlphaLimit(1.0F);
                  var89++;
               }

               if (!var57.isDone() && var4 == C178.DRAW) {
                  C333.scissorEnd();
               }

               C438.drawRound(var61, var66, var70, var75, 3.0F, C132.applyOpacity(var8, 0.45F));
               if (!var52.isDone() || var52.finished(C155.FORWARDS)) {
                  C438.drawRound(var61, var66, var70, var75, 3.0F, C132.applyOpacity(var6, (float)(0.2F * var52.getOutput())));
               }

               tenacityFont18.drawCenteredString(var46.name, this.x + this.width / 2.0F, var16 + 5.0F + tenacityFont18.getMiddleOfBox(var75), var6.getRGB());
               C333.drawClickGuiArrow(this.x + this.width - 15.0F, var16 + 7.5F + tenacityFont18.getMiddleOfBox(var75), 5.0F, var57, var6.getRGB());
               var12 += 1.0F + var83 / this.rectHeight * var86;
            }

            var12++;
         }
      }

      this.settingSize = var12;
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

   public boolean isClickable(float var1) {
      return var1 > this.panelLimitY && var1 < this.panelLimitY + 17.0F + C72.allowedClickGuiHeight;
   }

   public boolean isTyping() {
      return this.f432;
   }
}
