package a.core.config;

public class C466 extends C41 {
   private String f3011 = "";

   public C466(String var1) {
      this.name = var1;
   }

   public C466(String var1, String var2) {
      this.name = var1;
      this.f3011 = var2;
   }

   public String getString() {
      return this.f3011;
   }

   public void setString(String var1) {
      this.f3011 = var1;
      C430.notifyChange();
   }

   public String getConfigValue() {
      return this.f3011;
   }
}
