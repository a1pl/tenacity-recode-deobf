package a.core.util;

public final class C392 extends C72 {
   public static final C52 mode = new C52(
      "Mode",
      "Stella",
      "Stella",
      "Middle",
      "1.7",
      "Exhi",
      "Exhi 2",
      "Exhi 3",
      "Exhi 4",
      "Exhi 5",
      "Exhi 6",
      "Exhi 7",
      "Swing",
      "Shred",
      "Smooth",
      "Sigma",
      "Custom",
      "Leaked",
      "Smooth2",
      "Dortware",
      "Butter",
      "Swang",
      "Stab",
      "Slide",
      "Push",
      "Swong",
      "Old",
      "Forward",
      "Fathum"
   );
   public static final C60 slowdown = new C60("Swing Slowdown", 1.0, 15.0, 1.0, 1.0);
   public static final C295 oldDamage = new C295("Old Damage", false);
   public static final C295 smallSwing = new C295("Small Swing", false);
   public static final C295 alwaysShow = new C295("Always Shows", false);
   public static final C60 x = new C60("X", 0.0, 50.0, -50.0, 1.0);
   public static final C60 y = new C60("Y", 0.0, 50.0, -50.0, 1.0);
   public static final C60 size = new C60("Size", 0.0, 50.0, -50.0, 1.0);

   public C392() {
      super("Animations", C16.RENDER, "changes animations");
      this.addSettings(x, y, size, smallSwing, alwaysShow, mode, slowdown, oldDamage);
   }

   @Override
   public void onMotionEvent(C108 var1) {
      this.setSuffix(mode.getMode());
   }
}
