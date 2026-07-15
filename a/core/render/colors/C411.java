package a.core.render.colors;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;

public class C411 {
   private Color f2557 = Color.BLACK;
   private Color f2558 = Color.BLACK;
   private Color f2559 = Color.BLACK;
   private Color f2560 = Color.BLACK;
   private C52 f2561;
   private C96 f2562;

   public C52 createModeSetting(String var1, String... var2) {
      ArrayList var3 = new ArrayList();
      var3.add("Sync");
      var3.add("Custom");
      var3.addAll(Arrays.asList(var2));
      this.f2561 = new C52(var1, "Sync", var3.toArray(new String[0]));
      this.f2562 = new C96("Custom Color", Color.PINK);
      this.f2562.addParent(this.f2561, var0 -> var0.is("Custom"));
      return this.f2561;
   }

   public void setColorsForMode(String var1, Color var2) {
      this.setColorsForMode(var1, var2, var2, var2, var2);
   }

   public void setColorsForMode(String var1, Color var2, Color var3, Color var4, Color var5) {
      if (this.f2561.is(var1)) {
         this.f2557 = var2;
         this.f2558 = var3;
         this.f2559 = var4;
         this.f2560 = var5;
      }
   }

   public void setColors() {
      int var1 = C296.drawRadialGradients() ? 90 : 35;
      if (this.f2561.is("Sync")) {
         if (C296.isRainbowTheme()) {
            this.f2557 = C296.color1.getRainbow().getColor(0);
            this.f2558 = C296.color1.getRainbow().getColor(var1);
            this.f2559 = C296.color1.getRainbow().getColor(180);
            this.f2560 = C296.color1.getRainbow().getColor(270);
         } else {
            this.m2651(C296.getClientColors());
         }
      } else if (this.f2561.is("Custom")) {
         if (this.f2562.isRainbow()) {
            this.f2557 = this.f2562.getRainbow().getColor(0);
            this.f2558 = this.f2562.getRainbow().getColor(var1);
            this.f2559 = this.f2562.getRainbow().getColor(180);
            this.f2560 = this.f2562.getRainbow().getColor(270);
         } else {
            this.m2651(C179.of(this.f2562.getColor(), this.f2562.getAltColor()));
         }
      }

      if (!C296.drawRadialGradients()) {
         this.f2560 = this.f2557;
         this.f2559 = this.f2558;
      }
   }

   private void m2651(C179<Color, Color> var1) {
      int var2 = C296.drawRadialGradients() ? 90 : 35;
      this.f2557 = C132.interpolateColorsBackAndForth(15, 0, (Color)var1.getFirst(), (Color)var1.getSecond(), false);
      this.f2558 = C132.interpolateColorsBackAndForth(15, var2, (Color)var1.getFirst(), (Color)var1.getSecond(), false);
      this.f2559 = C132.interpolateColorsBackAndForth(15, 180, (Color)var1.getFirst(), (Color)var1.getSecond(), false);
      this.f2560 = C132.interpolateColorsBackAndForth(15, 270, (Color)var1.getFirst(), (Color)var1.getSecond(), false);
   }

   public Color getColor1() {
      return this.f2557;
   }

   public Color getColor2() {
      return this.f2558;
   }

   public Color getColor3() {
      return this.f2559;
   }

   public Color getColor4() {
      return this.f2560;
   }

   public C52 getColorMode() {
      return this.f2561;
   }

   public C96 getColorSetting() {
      return this.f2562;
   }
}
