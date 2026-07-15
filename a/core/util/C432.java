package a.core.util;

import java.util.concurrent.CopyOnWriteArrayList;

public class C432 {
   private static float f2645 = 2.0F;
   private static final CopyOnWriteArrayList<C242> f2646 = new CopyOnWriteArrayList<>();

   public static void post(C134 var0, String var1, String var2) {
      m2704(new C242(var0, var1, var2));
   }

   public static void post(C134 var0, String var1, String var2, float var3) {
      m2704(new C242(var0, var1, var2, var3));
   }

   private static void m2704(C242 var0) {
      if (C359.INSTANCE.isEnabled(C386.class)) {
         f2646.add(var0);
      }
   }

   public static float getToggleTime() {
      return f2645;
   }

   public static void setToggleTime(float var0) {
      f2645 = var0;
   }

   public static CopyOnWriteArrayList<C242> getNotifications() {
      return f2646;
   }
}
