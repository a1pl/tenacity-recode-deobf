package a.core.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class C254<T extends C72> {
   protected final T parent;
   protected final String name;
   private final List<C41> f1491 = new ArrayList<>();

   public C254(String var1, T var2) {
      this.name = var1;
      this.parent = (T)var2;
   }

   public String getName() {
      return this.name;
   }

   public List<C41> getSettings() {
      return this.f1491;
   }

   protected void addSettings(C41... var1) {
      this.f1491.addAll(Arrays.asList(var1));
      this.parent.addSettings(var1);
   }

   public void onEnable() {
   }

   public void onDisable() {
   }

   public void onMotionEvent(C108 var1) {
   }

   public void onStrafeEvent(C354 var1) {
   }

   public void onMoveInputEvent(C464 var1) {
   }

   public void onSafeWalkEvent(C241 var1) {
   }
}
