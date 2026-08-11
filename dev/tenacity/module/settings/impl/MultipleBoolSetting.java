package dev.tenacity.module.settings.impl;


import dev.tenacity.module.settings.Setting;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class MultipleBoolSetting extends Setting {
    private final Map<String, BooleanSetting> f1275;

    public MultipleBoolSetting(String par0, String... par1) {
        this.name = par0;
        this.f1275 = new HashMap<>();
        Arrays.stream(par1).forEach(par0x -> {
            BooleanSetting var10000 = this.f1275.put(par0x.toLowerCase(), new BooleanSetting(par0x, false));
        });
    }

    public MultipleBoolSetting(String par0, BooleanSetting... par1) {
        this.name = par0;
        this.f1275 = new HashMap<>();
        Arrays.stream(par1).forEach(par0x -> {
            BooleanSetting var10000 = this.f1275.put(par0x.name.toLowerCase(), par0x);
        });
    }

    public BooleanSetting getSetting(String par0) {
        return this.f1275.computeIfAbsent(par0.toLowerCase(), par0x -> null);
    }

    public boolean isEnabled(String par0) {
        return this.f1275.get(par0.toLowerCase()).isEnabled();
    }

    public Collection<BooleanSetting> getBoolSettings() {
        return this.f1275.values();
    }

    public HashMap<String, Boolean> getConfigValue() {
        HashMap var1 = new HashMap();

        for (BooleanSetting var3 : this.f1275.values()) {
            var1.put(var3.name, var3.isEnabled());
        }

        return var1;
    }
}
