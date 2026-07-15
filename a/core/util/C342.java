package a.core.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class C342 {
   public static boolean reloadModules;
   private HashMap<Object, C72> f2125 = new HashMap<>();
   private final List<Class<? extends C72>> f2126 = new ArrayList<>(Arrays.asList(C457.class, C386.class));

   public List<Class<? extends C72>> getHiddenModules() {
      return this.f2126;
   }

   public List<C72> getModules() {
      return new ArrayList<>(this.f2125.values());
   }

   public HashMap<Object, C72> getModuleMap() {
      return this.f2125;
   }

   public void setModules(HashMap<Object, C72> var1) {
      this.f2125 = var1;
   }

   public List<C72> getModulesInCategory(C16 var1) {
      return this.f2125.values().stream().filter(var1x -> var1x.getCategory() == var1).collect(Collectors.toList());
   }

   public C72 get(Class<? extends C72> var1) {
      return this.f2125.get(var1);
   }

   public <T extends C72> T getModule(Class<T> var1) {
      return (T)this.f2125.get(var1);
   }

   public List<C72> getModulesThatContainText(String var1) {
      return this.getModules().stream().filter(var1x -> var1x.getName().toLowerCase().contains(var1.toLowerCase())).collect(Collectors.toList());
   }

   public C72 getModuleByName(String var1) {
      return this.f2125.values().stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().orElse(null);
   }

   public List<C72> getModulesContains(String var1) {
      return this.f2125.values().stream().filter(var1x -> var1x.getName().toLowerCase().contains(var1.toLowerCase())).collect(Collectors.toList());
   }

   public final List<C72> getToggledModules() {
      return this.f2125.values().stream().filter(C72::isEnabled).collect(Collectors.toList());
   }

   public final List<C72> getArraylistModules(C457 var1, List<C72> var2) {
      return var2.stream()
         .filter(var1x -> var1x.isEnabled() && (!var1.importantModules.isEnabled() || !var1x.getCategory().equals(C16.RENDER)))
         .collect(Collectors.toList());
   }
}
