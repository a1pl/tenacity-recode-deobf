package a.core.config;

public class C369 extends C41 {
   private int f2257;

   public C369(int var1) {
      this.name = "Keybind";
      this.f2257 = var1;
   }

   public int getCode() {
      return this.f2257 == -1 ? 0 : this.f2257;
   }

   public void setCode(int var1) {
      this.f2257 = var1;
      C430.notifyChange();
   }

   public Integer getConfigValue() {
      return this.getCode();
   }
}
