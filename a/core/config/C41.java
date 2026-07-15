package a.core.config;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import jdk.nashorn.api.scripting.JSObject;

public abstract class C41 {
   @Expose
   @SerializedName("name")
   public String name;
   private List<C381<? extends C41>> f207 = new ArrayList<>();

   public boolean hasParent() {
      return !this.f207.isEmpty();
   }

   public List<C381<? extends C41>> getParents() {
      return this.f207;
   }

   public void setParents(List<C381<? extends C41>> var1) {
      this.f207 = var1;
   }

   public void addParent(C381<? extends C41> var1) {
      this.f207.add(var1);
   }

   public <T extends C41> void addParent(T var1, Predicate<T> var2) {
      this.addParent(new C381<>(var1, var2));
   }

   public static <T extends C41> void addParent(T var0, Predicate<T> var1, C41... var2) {
      Arrays.asList(var2).forEach(var2x -> var2x.addParent(new C381<>(var0, var1)));
   }

   public boolean cannotBeShown() {
      return !this.hasParent() ? false : this.getParents().stream().noneMatch(C381::isValid);
   }

   public String getName() {
      return this.name;
   }

   public <T extends C41> void addJSParent(T var1, JSObject var2) {
      Predicate var3;
      try {
         var3 = var1x -> (Boolean)var2.call(null, new Object[]{var1x});
      } catch (Exception var4) {
         throw new RuntimeException("Failed to create predicate for parent");
      }

      this.addParent(new C381<>(var1, var3));
   }

   public abstract <T> T getConfigValue();
}
