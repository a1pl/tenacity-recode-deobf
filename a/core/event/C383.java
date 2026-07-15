package a.core.event;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class C383 {
   private final List<C280> f2328 = new CopyOnWriteArrayList<>();
   private final Map<Class<? extends C121>, List<C280>> f2329 = new ConcurrentHashMap<>();

   public void register(Object var1) {
      if (!(var1 instanceof C280)) {
         throw new IllegalArgumentException("Listener must implement EventListener");
      } else {
         this.f2328.add((C280)var1);
         this.f2329.clear();
      }
   }

   public void unregister(Object var1) {
      if (!(var1 instanceof C280)) {
         throw new IllegalArgumentException("Listener must implement EventListener");
      } else {
         this.f2328.remove((C280)var1);
         this.f2329.clear();
      }
   }

   public void handleEvent(C121 var1) {
      Class var2 = var1.getClass();

      for (C280 var4 : this.m2357(var2)) {
         try {
            if (!var1.isCancelled() || var4.receivesCancelled(var2)) {
               var4.onEvent(var1);
            }
         } catch (Exception var6) {
            var6.printStackTrace();
            System.err.println("Error handling event " + var1.getClass().getSimpleName() + " for listener " + var4.getClass().getSimpleName());
         }
      }
   }

   private List<C280> m2357(Class<? extends C121> var1) {
      List var2 = this.f2329.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         ArrayList var3 = new ArrayList<>(this.f2328);
         var3.sort(Comparator.<C280>comparingInt(var1x -> var1x.priorityFor(var1)).reversed());
         this.f2329.put(var1, var3);
         return var3;
      }
   }
}
