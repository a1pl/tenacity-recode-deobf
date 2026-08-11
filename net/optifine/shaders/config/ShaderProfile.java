package net.optifine.shaders.config;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class ShaderProfile {
    private String name = null;
    private Map<String, String> mapOptionValues = new LinkedHashMap<>();
    private Set<String> disabledPrograms = new LinkedHashSet<>();

    public ShaderProfile(String par0) {
        this.name = par0;
    }

    public String getName() {
        return this.name;
    }

    public void addOptionValue(String par0, String par1) {
        this.mapOptionValues.put(par0, par1);
    }

    public void addOptionValues(ShaderProfile par0) {
        if (par0 != null) {
            this.mapOptionValues.putAll(par0.mapOptionValues);
        }
    }

    public void applyOptionValues(ShaderOption[] par0) {
        for (int var2 = 0; var2 < par0.length; var2++) {
            ShaderOption var3 = par0[var2];
            String var4 = var3.getName();
            String var5 = this.mapOptionValues.get(var4);
            if (var5 != null) {
                var3.setValue(var5);
            }
        }
    }

    public String[] getOptions() {
        Set var1 = this.mapOptionValues.keySet();
        return var1.toArray(new String[var1.size()]);
    }

    public String getValue(String par0) {
        return this.mapOptionValues.get(par0);
    }

    public void addDisabledProgram(String par0) {
        this.disabledPrograms.add(par0);
    }

    public void removeDisabledProgram(String par0) {
        this.disabledPrograms.remove(par0);
    }

    public Collection<String> getDisabledPrograms() {
        return new LinkedHashSet<>(this.disabledPrograms);
    }

    public void addDisabledPrograms(Collection<String> par0) {
        this.disabledPrograms.addAll(par0);
    }

    public boolean isProgramDisabled(String par0) {
        return this.disabledPrograms.contains(par0);
    }
}
