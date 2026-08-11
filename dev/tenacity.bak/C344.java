package dev.tenacity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class C344 {
    public static boolean reloadModules;
    private HashMap<Object, C73> f2182 = new HashMap<>();
    private final List<Class<? extends C73>> f2183 = new ArrayList<>(Arrays.asList(C460.class, C388.class));

    public List<Class<? extends C73>> getHiddenModules() {
        return this.f2183;
    }

    public List<C73> getModules() {
        return new ArrayList<>(this.f2182.values());
    }

    public HashMap<Object, C73> getModuleMap() {
        return this.f2182;
    }

    public void setModules(HashMap<Object, C73> par0) {
        this.f2182 = par0;
    }

    public List<C73> getModulesInCategory(C16 par0) {
        return this.f2182.values().stream().filter(par1 -> par1.getCategory() == par0).collect(Collectors.toList());
    }

    public C73 get(Class<? extends C73> par0) {
        return this.f2182.get(par0);
    }

    public <T extends C73> T getModule(Class<T> par0) {
        return (T)this.f2182.get(par0);
    }

    public List<C73> getModulesThatContainText(String par0) {
        return this.getModules()
            .stream()
            .filter(par1 -> par1.getName().toLowerCase().contains(par0.toLowerCase()))
            .collect(Collectors.toList());
    }

    public C73 getModuleByName(String par0) {
        return this.f2182
            .values()
            .stream()
            .filter(par1 -> par1.getName().equalsIgnoreCase(par0))
            .findFirst()
            .orElse(null);
    }

    public List<C73> getModulesContains(String par0) {
        return this.f2182
            .values()
            .stream()
            .filter(par1 -> par1.getName().toLowerCase().contains(par0.toLowerCase()))
            .collect(Collectors.toList());
    }

    public final List<C73> getToggledModules() {
        return this.f2182.values().stream().filter(C73::isEnabled).collect(Collectors.toList());
    }

    public final List<C73> getArraylistModules(C460 par0, List<C73> par1) {
        return par1.stream()
            .filter(
                par1x -> par1x.isEnabled()
                    && (!par0.importantModules.isEnabled() || !par1x.getCategory().equals(C16.RENDER))
            )
            .collect(Collectors.toList());
    }
}
