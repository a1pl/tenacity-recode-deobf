package a.modules.impl.render;

import java.awt.Color;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.StringUtils;

public class C457 extends C72 {
   public final C295 importantModules = new C295("Important", false);
   private final C52 f2910 = new C52("Text Shadow", "Black", "Colored", "Black", "None");
   private final C52 f2911 = new C52("Rectangle", "Top", "None", "Top", "Side", "Outline");
   private final C295 f2912 = new C295("Partial Glow", true);
   private final C295 f2913 = new C295("Minecraft Font", false);
   private final C214 f2914 = new C214("Font Settings", new C295("Bold", false), new C295("Small Font", false), this.f2913);
   public final C60 height = new C60("Height", 11.0, 20.0, 9.0, 0.5);
   private final C52 f2915 = new C52("Animation", "Scale in", "Move in", "Scale in");
   private final C60 f2916 = new C60("Color Seperation", 20.0, 100.0, 5.0, 1.0);
   private final C60 f2917 = new C60("Color Speed", 15.0, 30.0, 2.0, 1.0);
   private final C295 f2918 = new C295("Background", true);
   private final C295 f2919 = new C295("Background Color", false);
   private final C60 f2920 = new C60("Background Alpha", 0.35, 1.0, 0.0, 0.01);
   public C407 font = tenacityFont.size(20);
   public List<C72> modules;
   public C336 arraylistDrag = C359.INSTANCE.createDrag(this, "arraylist", 2.0F, 1.0F);
   public String longest = "";
   C72 lastModule;
   int lastCount;

   public C457() {
      super("ArrayList", C16.RENDER, "Displays your active modules");
      this.addSettings(
         this.importantModules,
         this.f2911,
         this.f2912,
         this.f2910,
         this.f2914,
         this.height,
         this.f2915,
         this.f2916,
         this.f2917,
         this.f2918,
         this.f2919,
         this.f2920
      );
      this.f2920.addParent(this.f2918, C381.BOOLEAN_CONDITION);
      this.f2919.addParent(this.f2918, C381.BOOLEAN_CONDITION);
      this.f2912.addParent(this.f2911, var0 -> !var0.is("None"));
      if (!this.enabled) {
         this.toggleSilent();
      }
   }

   public void getModulesAndSort() {
      if (this.modules == null || C342.reloadModules) {
         List var1 = C359.INSTANCE.getModuleCollection().getHiddenModules();
         List var2 = C359.INSTANCE.getModuleCollection().getModules();
         var2.removeIf(var1x -> var1.stream().anyMatch(var1xx -> var1xx == var1x.getClass()));
         this.modules = var2;
      }

      this.modules.sort(Comparator.<C72>comparingDouble(var1x -> {
         String var2x = C296.get(var1x.getName() + (var1x.hasMode() ? " " + var1x.getSuffix() : ""));
         return this.font.getStringWidth(this.m3062(var2x));
      }).reversed());
   }

   @Override
   public void onShaderEvent(C212 var1) {
      if (this.modules != null) {
         float var2 = 0.0F;
         ScaledResolution var3 = new ScaledResolution(mc);
         int var4 = 0;

         for (C72 var6 : this.modules) {
            if (!this.importantModules.isEnabled() || var6.getCategory() != C16.RENDER) {
               C148 var7 = var6.getAnimation();
               if (var6.isEnabled() || !var7.finished(C155.BACKWARDS)) {
                  String var8 = C296.get(var6.getName() + (var6.hasMode() ? " §7" + var6.getSuffix() : ""));
                  var8 = this.m3062(var8);
                  float var9 = this.font.getStringWidth(var8);
                  float var10 = var3.getScaledWidth() - this.arraylistDrag.getX();
                  boolean var11 = var10 <= var3.getScaledWidth() / 2.0F;
                  float var12 = var11 ? var10 : var3.getScaledWidth() - (var9 + this.arraylistDrag.getX());
                  float var13 = var2 + this.arraylistDrag.getY();
                  float var14 = this.height.getValue().floatValue() + 1.0F;
                  boolean var15 = false;
                  String var16 = this.f2915.getMode();
                  switch (var16) {
                     case "Move in":
                        if (var11) {
                           var12 -= Math.abs((var7.getOutput().floatValue() - 1.0F) * (var3.getScaledWidth() - (this.arraylistDrag.getX() + var9)));
                        } else {
                           var12 += Math.abs((var7.getOutput().floatValue() - 1.0F) * (this.arraylistDrag.getX() + var9));
                        }
                        break;
                     case "Scale in":
                        if (!var7.isDone()) {
                           C333.scaleStart(
                              var12 + this.font.getStringWidth(var8) / 2.0F, var13 + var14 / 2.0F - this.font.getHeight() / 2.0F, var7.getOutput().floatValue()
                           );
                        }

                        var15 = true;
                  }

                  int var26 = (int)(var4 * this.f2916.getValue());
                  C179 var27 = C296.getClientColors();
                  Color var18 = C132.interpolateColorsBackAndForth(
                     this.f2917.getValue().intValue(), var26, (Color)var27.getFirst(), (Color)var27.getSecond(), false
                  );
                  if (C296.isRainbowTheme()) {
                     var18 = C132.rainbow(this.f2917.getValue().intValue(), var26, C296.color1.getRainbow().getSaturation(), 1.0F, 1.0F);
                  }

                  if (this.f2918.isEnabled()) {
                     float var19 = this.f2913.isEnabled() ? 4.0F : 5.0F;
                     int var20 = var1.getBloomOptions().getSetting("Arraylist").isEnabled()
                        ? var18.getRGB()
                        : (this.f2911.getMode().equals("Outline") && this.f2912.isEnabled() ? var18.getRGB() : Color.BLACK.getRGB());
                     Gui.drawRect2(
                        var12 - 2.0F,
                        var13,
                        this.font.getStringWidth(var8) + var19,
                        var14,
                        var15 ? C132.applyOpacity(var20, var7.getOutput().floatValue()) : var20
                     );
                     float var21 = this.f2913.isEnabled() ? 1.0F : 0.0F;
                     int var22 = this.f2912.isEnabled() ? var18.getRGB() : Color.BLACK.getRGB();
                     if (var15) {
                        var22 = C132.applyOpacity(var22, var7.getOutput().floatValue());
                     }

                     String var23 = this.f2911.getMode();
                     switch (var23) {
                        case "Top":
                           if (var4 == 0) {
                              Gui.drawRect2(var12 - 2.0F, var13 - 1.0F, var9 + 5.0F - var21, 9.0, var22);
                           }
                           break;
                        case "Side":
                           if (var11) {
                              Gui.drawRect2(var12 - 3.0F, var13, 9.0, var14, var18.getRGB());
                           } else {
                              Gui.drawRect2(var12 + var9 - 7.0F, var13, 9.0, var14, var22);
                           }
                        case "Outline":
                     }
                  }

                  if (this.f2915.is("Scale in") && !var7.isDone()) {
                     C333.scaleEnd();
                  }

                  var2 += var7.getOutput().floatValue() * var14;
                  var4++;
               }
            }
         }
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      this.font = this.m3063();
      this.getModulesAndSort();
      String var2 = "";
      float var3 = 0.0F;
      double var4 = 0.0;
      ScaledResolution var6 = new ScaledResolution(mc);
      int var7 = 0;

      for (C72 var9 : this.modules) {
         if (!this.importantModules.isEnabled() || var9.getCategory() != C16.RENDER) {
            C148 var10 = var9.getAnimation();
            var10.setDirection(var9.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
            if (var9.isEnabled() || !var10.finished(C155.BACKWARDS)) {
               String var11 = C296.get(var9.getName() + (var9.hasMode() ? (var9.getCategory().equals(C16.SCRIPTS) ? " §c" : " §7") + var9.getSuffix() : ""));
               var11 = this.m3062(var11);
               float var12 = this.font.getStringWidth(var11);
               if (var12 > var3) {
                  var2 = var11;
                  var3 = var12;
               }

               double var13 = var6.getScaledWidth() - this.arraylistDrag.getX();
               boolean var15 = var13 <= var6.getScaledWidth() / 2.0F;
               float var16 = (float)(var15 ? var13 : var6.getScaledWidth() - (var12 + this.arraylistDrag.getX()));
               float var17 = 1.0F;
               float var18 = (float)(var4 + this.arraylistDrag.getY());
               float var19 = (float)(this.height.getValue() + 1.0);
               String var20 = this.f2915.getMode();
               switch (var20) {
                  case "Move in":
                     if (var15) {
                        var16 -= Math.abs((var10.getOutput().floatValue() - 1.0F) * (var6.getScaledWidth() - (this.arraylistDrag.getX() - var12)));
                     } else {
                        var16 += Math.abs((var10.getOutput().floatValue() - 1.0F) * (this.arraylistDrag.getX() + var12));
                     }
                     break;
                  case "Scale in":
                     if (!var10.isDone()) {
                        C333.scaleStart(
                           var16 + this.font.getStringWidth(var11) / 2.0F, var18 + var19 / 2.0F - this.font.getHeight() / 2.0F, var10.getOutput().floatValue()
                        );
                     }

                     var17 = var10.getOutput().floatValue();
               }

               int var31 = (int)(var7 * this.f2916.getValue());
               C179 var32 = C296.getClientColors();
               Color var22 = C132.interpolateColorsBackAndForth(
                  this.f2917.getValue().intValue(), var31, (Color)var32.getFirst(), (Color)var32.getSecond(), false
               );
               if (C296.isRainbowTheme()) {
                  var22 = C132.rainbow(this.f2917.getValue().intValue(), var31, C296.color1.getRainbow().getSaturation(), 1.0F, 1.0F);
               }

               if (this.f2918.isEnabled()) {
                  float var23 = this.f2913.isEnabled() ? 4.0F : 5.0F;
                  Color var24 = this.f2919.isEnabled() ? var22 : new Color(10, 10, 10);
                  Gui.drawRect2(
                     var16 - 2.0F,
                     var18,
                     this.font.getStringWidth(var11) + var23,
                     var19,
                     C132.applyOpacity(var24, this.f2920.getValue().floatValue() * var17).getRGB()
                  );
               }

               float var33 = this.f2913.isEnabled() ? 1.0F : 0.0F;
               String var34 = this.f2911.getMode();
               switch (var34) {
                  case "Top":
                     if (var7 == 0) {
                        Gui.drawRect2(var16 - 2.0F, var18 - 1.0F, var12 + 5.0F - var33, 1.0, var22.getRGB());
                     }
                     break;
                  case "Side":
                     if (var15) {
                        Gui.drawRect2(var16 - 3.0F, var18, 1.0, var19, var22.getRGB());
                     } else {
                        Gui.drawRect2(var16 + var12 + 2.0F, var18, 1.0, var19, var22.getRGB());
                     }
                     break;
                  case "Outline":
                     if (var7 != 0) {
                        String var26 = this.m3062(C296.get(this.lastModule.getName() + (this.lastModule.hasMode() ? " " + this.lastModule.getSuffix() : "")));
                        float var27 = this.font.getStringWidth(var26) - var12;
                        if (var15) {
                           Gui.drawRect2(var16 + var12 + 3.0F, var18, 1.0, var19, var22.getRGB());
                           Gui.drawRect2(var16 + var12 + 3.0F, var18, var27 + 1.0F, 1.0, var22.getRGB());
                        } else {
                           Gui.drawRect2(var16 - (3.0F + var27), var18, var27 + 1.0F, 1.0, var22.getRGB());
                           Gui.drawRect2(var16 - 3.0F, var18, 1.0, var19, var22.getRGB());
                        }

                        if (var7 == this.lastCount - 1) {
                           Gui.drawRect2(var16 - 3.0F, var18 + var19, var12 + 6.0F, 1.0, var22.getRGB());
                        }
                     } else {
                        if (var15) {
                           Gui.drawRect2(var16 + var12 + 3.0F, var18, 1.0, var19, var22.getRGB());
                        } else {
                           Gui.drawRect2(var16 - 3.0F, var18, 1.0, var19, var22.getRGB());
                        }

                        Gui.drawRect2(var16 - 3.0F, var18 - 1.0F, var12 + 6.0F, 1.0, var22.getRGB());
                     }

                     if (var15) {
                        Gui.drawRect2(var16 - 3.0F, var18, 1.0, var19, var22.getRGB());
                     } else {
                        Gui.drawRect2(var16 + var12 + 2.0F, var18, 1.0, var19, var22.getRGB());
                     }
               }

               float var35 = this.f2913.isEnabled() ? 0.5F : 0.0F;
               var18 += var35;
               Color var36 = C132.applyOpacity(var22, var17);
               String var37 = this.f2910.getMode();
               switch (var37) {
                  case "None":
                     this.font.drawString(var11, var16, var18 + this.font.getMiddleOfBox(var19), var36.getRGB());
                     break;
                  case "Colored":
                     C333.resetColor();
                     this.font
                        .drawString(
                           StringUtils.stripColorCodes(var11), var16 + 1.0F, var18 + this.font.getMiddleOfBox(var19) + 1.0F, C132.darker(var36, 0.5F).getRGB()
                        );
                     C333.resetColor();
                     this.font.drawString(var11, var16, var18 + this.font.getMiddleOfBox(var19), var36.getRGB());
                     break;
                  case "Black":
                     C333.resetColor();
                     float var28 = this.f2913.isEnabled() ? 1.0F : 0.5F;
                     this.font
                        .drawString(
                           StringUtils.stripColorCodes(var11),
                           var16 + var28,
                           var18 + this.font.getMiddleOfBox(var19) + var28,
                           C132.applyOpacity(Color.BLACK, var17)
                        );
                     C333.resetColor();
                     this.font.drawString(var11, var16, var18 + this.font.getMiddleOfBox(var19), var36.getRGB());
               }

               if (this.f2915.is("Scale in") && !var10.isDone()) {
                  C333.scaleEnd();
               }

               this.lastModule = var9;
               var4 += var10.getOutput().floatValue() * var19;
               var7++;
            }
         }
      }

      this.lastCount = var7;
      this.longest = var2;
   }

   private String m3062(String var1) {
      return this.f2913.isEnabled() && this.f2914.getSetting("Bold").isEnabled() ? "§l" + var1.replace("§7", "§7§l") : var1;
   }

   private C407 m3063() {
      boolean var1 = this.f2914.getSetting("Small Font").isEnabled();
      if (this.f2913.isEnabled()) {
         return mc.fontRendererObj;
      } else if (this.f2914.getSetting("Bold").isEnabled()) {
         return var1 ? tenacityBoldFont18 : tenacityBoldFont20;
      } else {
         return var1 ? tenacityFont18 : tenacityFont20;
      }
   }
}
