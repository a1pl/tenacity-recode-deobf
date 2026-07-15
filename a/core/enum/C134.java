package a.core.enum;

import java.awt.Color;

public enum C134 {
   SUCCESS(new Color(20, 250, 90), "o"),
   DISABLE(new Color(255, 30, 30), "p"),
   INFO(Color.WHITE, "m"),
   WARNING(Color.YELLOW, "r");

   private final Color f747;
   private final String f748;

   public Color getColor() {
      return this.f747;
   }

   public String getIcon() {
      return this.f748;
   }

   private C134(Color var3, String var4) {
      this.f747 = var3;
      this.f748 = var4;
   }
}
