package dev.tenacity.module;


import dev.tenacity.module.Category;
import dev.tenacity.module.impl.display.ArrayListMod;
import dev.tenacity.module.impl.display.NotificationsMod;
import dev.tenacity.module.Module;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class ModuleManager {
    public static boolean reloadModules;
    private HashMap<Object, Module> f2182 = new HashMap<>();
    private final List<Class<? extends Module>> f2183 = new ArrayList<>(Arrays.asList(ArrayListMod.class, NotificationsMod.class));

    public List<Class<? extends Module>> getHiddenModules() {
        return this.f2183;
    }

    public List<Module> getModules() {
        return new ArrayList<>(this.f2182.values());
    }

    public HashMap<Object, Module> getModuleMap() {
        return this.f2182;
    }

    public void setModules(HashMap<Object, Module> par0) {
        this.f2182 = par0;
    }

    public List<Module> getModulesInCategory(Category par0) {
        return this.f2182.values().stream().filter(par1 -> par1.getCategory() == par0).collect(Collectors.toList());
    }

    public Module get(Class<? extends Module> par0) {
        return this.f2182.get(par0);
    }

    public <T extends Module> T getModule(Class<T> par0) {
        return (T)this.f2182.get(par0);
    }

    public List<Module> getModulesThatContainText(String par0) {
        return this.getModules()
            .stream()
            .filter(par1 -> par1.getName().toLowerCase().contains(par0.toLowerCase()))
            .collect(Collectors.toList());
    }

    public Module getModuleByName(String par0) {
        return this.f2182
            .values()
            .stream()
            .filter(par1 -> par1.getName().equalsIgnoreCase(par0))
            .findFirst()
            .orElse(null);
    }

    public List<Module> getModulesContains(String par0) {
        return this.f2182
            .values()
            .stream()
            .filter(par1 -> par1.getName().toLowerCase().contains(par0.toLowerCase()))
            .collect(Collectors.toList());
    }

    public final List<Module> getToggledModules() {
        return this.f2182.values().stream().filter(Module::isEnabled).collect(Collectors.toList());
    }

    public final List<Module> getArraylistModules(ArrayListMod par0, List<Module> par1) {
        return par1.stream()
            .filter(
                par1x -> par1x.isEnabled()
                    && (!par0.importantModules.isEnabled() || !par1x.getCategory().equals(Category.RENDER))
            )
            .collect(Collectors.toList());
    }
}
