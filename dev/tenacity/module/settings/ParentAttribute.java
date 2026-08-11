package dev.tenacity.module.settings;


import dev.tenacity.module.settings.impl.BooleanSetting;
import java.util.function.Predicate;

public class ParentAttribute<T extends Setting> {
    public static final Predicate<BooleanSetting> BOOLEAN_CONDITION = BooleanSetting::isEnabled;
    private final T f2383;
    private final Predicate<T> f2384;

    public ParentAttribute(T par0, Predicate<T> par1) {
        this.f2383 = (T)par0;
        this.f2384 = par1;
    }

    public boolean isValid() {
        return this.f2384.test(this.f2383) && this.f2383.getParents().stream().allMatch(ParentAttribute::isValid);
    }

    public T getParent() {
        return this.f2383;
    }
}
