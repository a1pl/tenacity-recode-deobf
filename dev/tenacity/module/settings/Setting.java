package dev.tenacity.module.settings;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public abstract class Setting {
    @Expose
    @SerializedName("name")
    public String name;
    private List<ParentAttribute<? extends Setting>> f205 = new ArrayList<>();

    public boolean hasParent() {
        return !this.f205.isEmpty();
    }

    public List<ParentAttribute<? extends Setting>> getParents() {
        return this.f205;
    }

    public void setParents(List<ParentAttribute<? extends Setting>> par0) {
        this.f205 = par0;
    }

    public void addParent(ParentAttribute<? extends Setting> par0) {
        this.f205.add(par0);
    }

    public <T extends Setting> void addParent(T par0, Predicate<T> par1) {
        this.addParent(new ParentAttribute<>(par0, par1));
    }

    public static <T extends Setting> void addParent(T par0, Predicate<T> par1, Setting... par2) {
        Arrays.asList(par2).forEach(par2x -> par2x.addParent(new ParentAttribute<>(par0, par1)));
    }

    public boolean cannotBeShown() {
        return !this.hasParent() ? false : this.getParents().stream().noneMatch(ParentAttribute::isValid);
    }

    public String getName() {
        return this.name;
    }


    public abstract <T> T getConfigValue();
}
