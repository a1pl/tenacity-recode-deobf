package a.core.config;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class C295 extends C41 {
   @Expose
   @SerializedName("name")
   private boolean state;

   public C295(String var1, boolean var2) {
      this.name = var1;
      this.state = var2;
   }

   public boolean isEnabled() {
      return this.state;
   }

   public void toggle() {
      this.setState(!this.isEnabled());
   }

   public void setState(boolean var1) {
      this.state = var1;
      C430.notifyChange();
   }

   public Boolean getConfigValue() {
      return this.isEnabled();
   }
}
