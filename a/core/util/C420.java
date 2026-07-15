package a.core.util;

public class C420 extends C72 {
   public C420() {
      super("NoHurtCam", C16.RENDER, "removes shaking after being hit");
   }

   @Override
   public void onHurtCamEvent(C372 var1) {
      var1.cancel();
   }
}
