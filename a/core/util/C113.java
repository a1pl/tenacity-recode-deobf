package a.core.util;

public class C113 {
   public static String getLastEditedTime(String var0) {
      long var1 = Long.parseLong(var0);
      long var3 = System.currentTimeMillis() / 1000L - var1;
      if (var3 < 60L) {
         return "Just now";
      } else {
         var3 = (long)C42.round((double)((float)var3 / 60.0F), 0);
         if (var3 < 60L) {
            return var3 + (var3 > 1L ? " minutes " : " minute ") + "ago";
         } else {
            var3 = (long)C42.round((double)((float)var3 / 60.0F), 0);
            if (var3 < 24L) {
               return var3 + (var3 > 1L ? " hours " : " hour ") + "ago";
            } else {
               var3 = (long)C42.round((double)((float)var3 / 24.0F), 0);
               return var3 + (var3 > 1L ? " days " : " day ") + "ago";
            }
         }
      }
   }

   public static void refreshCloud() {
      if (C359.INSTANCE.getSideGui().getPanels() != null) {
         C360 var0 = (C360)C359.INSTANCE.getSideGui().getPanels().get("Configs");
         var0.refresh();
         C257 var1 = (C257)C359.INSTANCE.getSideGui().getPanels().get("Scripts");
         var1.refresh();
      }
   }
}
