package a.core.render.colors;

import java.awt.Color;

public class C233 extends C72 {
   public final C52 colorMode = new C52("Color Mode", "Sync", "Sync", "Custom");
   public final C96 color = new C96("Color", Color.PINK);

   public C233() {
      super("Glint", C16.RENDER, "Colors the enchantment glint");
      this.color.addParent(this.colorMode, var0 -> var0.is("Custom"));
      this.addSettings(this.colorMode, this.color);
   }

   public Color getColor() {
      Color var1 = Color.WHITE;
      String var2 = this.colorMode.getMode();
      switch (var2) {
         case "Sync":
            C179 var4 = C296.getClientColors();
            if (C296.isRainbowTheme()) {
               var1 = (Color)var4.getFirst();
            } else {
               var1 = C132.interpolateColorsBackAndForth(20, 1, (Color)var4.getFirst(), (Color)var4.getSecond(), false);
            }
            break;
         case "Custom":
            var1 = this.color.getColor();
      }

      return var1;
   }
}
