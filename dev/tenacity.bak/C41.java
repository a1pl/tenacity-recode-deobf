package dev.tenacity;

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
    private List<C383<? extends C41>> f205 = new ArrayList<>();

    public boolean hasParent() {
        return !this.f205.isEmpty();
    }

    public List<C383<? extends C41>> getParents() {
        return this.f205;
    }

    public void setParents(List<C383<? extends C41>> par0) {
        this.f205 = par0;
    }

    public void addParent(C383<? extends C41> par0) {
        this.f205.add(par0);
    }

    public <T extends C41> void addParent(T par0, Predicate<T> par1) {
        this.addParent(new C383<>(par0, par1));
    }

    public static <T extends C41> void addParent(T par0, Predicate<T> par1, C41... par2) {
        Arrays.asList(par2).forEach(par2x -> par2x.addParent(new C383<>(par0, par1)));
    }

    public boolean cannotBeShown() {
        return !this.hasParent() ? false : this.getParents().stream().noneMatch(C383::isValid);
    }

    public String getName() {
        return this.name;
    }

    public <T extends C41> void addJSParent(T par0, JSObject par1) {
        Predicate var3;
        try {
            var3 = par1x -> (Boolean)par1.call(null, new Object[]{par1x});
        } catch (Exception var5) {
            throw new RuntimeException("Failed to create predicate for parent");
        }

        this.addParent(new C383<>(par0, var3));
    }

    public abstract <T> T getConfigValue();
}
