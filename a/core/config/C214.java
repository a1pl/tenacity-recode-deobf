package a.core.config;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class C214 extends C41 {
   private final Map<String, C295> f1222;

   public C214(String var1, String... var2) {
      this.name = var1;
      this.f1222 = new HashMap<>();
      Arrays.stream(var2).forEach(var1x -> {
         C295 var10000 = this.f1222.put(var1x.toLowerCase(), new C295(var1x, false));
      });
   }

   public C214(String var1, C295... var2) {
      this.name = var1;
      this.f1222 = new HashMap<>();
      Arrays.stream(var2).forEach(var1x -> {
         C295 var10000 = this.f1222.put(var1x.name.toLowerCase(), var1x);
      });
   }

   public C295 getSetting(String var1) {
      return this.f1222.computeIfAbsent(var1.toLowerCase(), var0 -> null);
   }

   public boolean isEnabled(String var1) {
      return this.f1222.get(var1.toLowerCase()).isEnabled();
   }

   public Collection<C295> getBoolSettings() {
      return this.f1222.values();
   }

   public HashMap<String, Boolean> getConfigValue() {
      HashMap var1 = new HashMap();

      for (C295 var3 : this.f1222.values()) {
         var1.put(var3.name, var3.isEnabled());
      }

      return var1;
   }
}
