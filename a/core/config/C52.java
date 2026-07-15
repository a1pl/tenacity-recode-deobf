package a.core.config;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class C52 extends C41 {
   public final List<String> modes;
   private final HashMap<String, ArrayList<C41>> f243 = new HashMap<>();
   private String f244;
   private int f245;
   @Expose
   @SerializedName("value")
   private String currentMode;

   public C52(String var1, String var2, String... var3) {
      this.name = var1;
      this.modes = Arrays.asList(var3);
      this.f245 = this.modes.indexOf(var2);
      if (this.currentMode == null) {
         this.currentMode = var2;
      }
   }

   public String getMode() {
      return this.currentMode;
   }

   public boolean is(String var1) {
      return this.currentMode.equalsIgnoreCase(var1);
   }

   public void cycleForwards() {
      this.f245++;
      if (this.f245 > this.modes.size() - 1) {
         this.f245 = 0;
      }

      this.currentMode = this.modes.get(this.f245);
      C430.notifyChange();
   }

   public void cycleBackwards() {
      this.f245--;
      if (this.f245 < 0) {
         this.f245 = this.modes.size() - 1;
      }

      this.currentMode = this.modes.get(this.f245);
      C430.notifyChange();
   }

   public void setCurrentMode(String var1) {
      this.currentMode = var1;
      C430.notifyChange();
   }

   public String getConfigValue() {
      return this.currentMode;
   }
}
