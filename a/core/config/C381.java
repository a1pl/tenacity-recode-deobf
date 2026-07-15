package a.core.config;

import java.util.function.Predicate;

public class C381<T extends C41> {
   public static final Predicate<C295> BOOLEAN_CONDITION = C295::isEnabled;
   private final T f2323;
   private final Predicate<T> f2324;

   public C381(T var1, Predicate<T> var2) {
      this.f2323 = (T)var1;
      this.f2324 = var2;
   }

   public boolean isValid() {
      return this.f2324.test(this.f2323) && this.f2323.getParents().stream().allMatch(C381::isValid);
   }

   public T getParent() {
      return this.f2323;
   }
}
