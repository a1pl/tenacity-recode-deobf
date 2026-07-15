package a.modules.impl.combat;

public class C451 extends C72 {
   public static final C52 clickguiMode = new C52("ClickGui", "Tenacity", "Tenacity", "OldTenacity", "Modern", "Compact");
   public static final C52 scrollMode = new C52("Scroll Mode", "Screen Height", "Screen Height", "Value");
   public static final C295 gradient = new C295("Gradient", false);
   public static final C295 outlineAccent = new C295("Outline Accent", true);
   public static final C295 transparent = new C295("Transparent", false);
   public static final C295 walk = new C295("Allow Movement", true);
   public static final C60 clickHeight = new C60("Tab Height", 250.0, 500.0, 100.0, 1.0);
   public static final C295 rescale = new C295("Rescale GUI", true);
   public static final C224 dropdownClickGui = new C224();
   public static final C6 modernClickGui = new C6();
   public static final C174 compactClickgui = new C174();
   public static final C139 oldTenacityClickGui = new C139();
   private int f2850 = 0;
   private C16 f2851 = C16.COMBAT;
   public static int prevGuiScale;

   public C451() {
      super("ClickGUI", C16.RENDER, "Displays modules");
      clickHeight.addParent(scrollMode, var0 -> var0.is("Value"));
      gradient.addParent(clickguiMode, var0 -> (var0.is("Tenacity") || var0.is("OldTenacity")) && !C429.getCurrentTheme().isGradient());
      transparent.addParent(clickguiMode, var0 -> var0.is("Tenacity") || var0.is("OldTenacity"));
      outlineAccent.addParent(clickguiMode, var0 -> var0.is("Tenacity") || var0.is("OldTenacity"));
      scrollMode.addParent(clickguiMode, var0 -> var0.is("Tenacity") || var0.is("OldTenacity"));
      this.addSettings(clickguiMode, scrollMode, outlineAccent, gradient, transparent, walk, clickHeight, rescale);
      this.setKey(54);
   }

   @Override
   public void toggle() {
      this.onEnable();
   }

   @Override
   public void onEnable() {
      if (rescale.isEnabled()) {
         prevGuiScale = mc.gameSettings.guiScale;
         mc.gameSettings.guiScale = 2;
      }

      String var1 = clickguiMode.getMode();
      switch (var1) {
         case "Tenacity":
            mc.displayGuiScreen(dropdownClickGui);
            break;
         case "OldTenacity":
            mc.displayGuiScreen(oldTenacityClickGui);
            break;
         case "Modern":
            mc.displayGuiScreen(modernClickGui);
            break;
         case "Compact":
            mc.displayGuiScreen(compactClickgui);
      }
   }

   public int getActiveCategoryy() {
      return this.f2850;
   }

   public C16 getActiveCategory() {
      return this.f2851;
   }

   public void setActiveCategory(int var1) {
      this.f2850 = var1;
   }

   public void setActiveCategory(C16 var1) {
      this.f2851 = var1;
   }
}
