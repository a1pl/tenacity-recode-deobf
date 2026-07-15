package a.core.util;

public class C311 {
   public long lastMS = System.currentTimeMillis();

   public C311() {
   }

   public C311(long var1) {
      this.lastMS = var1;
   }

   public void reset() {
      this.lastMS = System.currentTimeMillis();
   }

   public boolean hasTimeElapsed(long var1, boolean var3) {
      if (System.currentTimeMillis() - this.lastMS > var1) {
         if (var3) {
            this.reset();
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean hasTimeElapsed(long var1) {
      return System.currentTimeMillis() - this.lastMS > var1;
   }

   public boolean hasTimeElapsed(double var1) {
      return this.hasTimeElapsed((long)var1);
   }

   public long getTime() {
      return System.currentTimeMillis() - this.lastMS;
   }

   public void setTime(long var1) {
      this.lastMS = var1;
   }

   public long getElapsed() {
      return this.getTime();
   }

   public boolean hasElapsed() {
      return this.hasTimeElapsed(0L);
   }

   public boolean hasElapsed(long var1) {
      return this.hasTimeElapsed(var1);
   }

   public void waitForAtLeast(long var1) {
      this.lastMS = Math.max(this.lastMS, System.currentTimeMillis() + var1);
   }
}
