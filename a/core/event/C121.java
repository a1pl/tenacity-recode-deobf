package a.core.event;

public class C121 {
   private boolean f1468;

   public void cancel() {
      this.f1468 = true;
   }

   public boolean isCancelled() {
      return this.f1468;
   }

   public static class StateEvent extends C121 {
      private boolean f686 = true;

      public boolean isPre() {
         return this.f686;
      }

      public boolean isPost() {
         return !this.f686;
      }

      public void setPost() {
         this.f686 = false;
      }
   }
}
