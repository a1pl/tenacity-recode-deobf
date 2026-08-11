package dev.tenacity;

import java.util.function.Predicate;

public class C383<T extends C41> {
    public static final Predicate<C297> BOOLEAN_CONDITION = C297::isEnabled;
    private final T f2383;
    private final Predicate<T> f2384;

    public C383(T par0, Predicate<T> par1) {
        this.f2383 = (T)par0;
        this.f2384 = par1;
    }

    public boolean isValid() {
        return this.f2384.test(this.f2383) && this.f2383.getParents().stream().allMatch(C383::isValid);
    }

    public T getParent() {
        return this.f2383;
    }
}
