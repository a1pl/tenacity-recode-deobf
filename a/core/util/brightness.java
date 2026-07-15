package a.core.util;

public final class C300 extends C72 {
   @Override
   public void onMotionEvent(C108 var1) {
      mc.gameSettings.gammaSetting = 100.0F;
   }

   @Override
   public void onDisable() {
      mc.gameSettings.gammaSetting = 0.0F;
      super.onDisable();
   }

   public C300() {
      super("Brightness", C16.RENDER, "changes the game brightness");
   }
}
