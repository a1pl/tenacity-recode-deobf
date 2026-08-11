package dev.tenacity;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class C216 extends C41 {
    private final Map<String, C297> f1275;

    public C216(String par0, String... par1) {
        this.name = par0;
        this.f1275 = new HashMap<>();
        Arrays.stream(par1).forEach(par0x -> {
            C297 var10000 = this.f1275.put(par0x.toLowerCase(), new C297(par0x, false));
        });
    }

    public C216(String par0, C297... par1) {
        this.name = par0;
        this.f1275 = new HashMap<>();
        Arrays.stream(par1).forEach(par0x -> {
            C297 var10000 = this.f1275.put(par0x.name.toLowerCase(), par0x);
        });
    }

    public C297 getSetting(String par0) {
        return this.f1275.computeIfAbsent(par0.toLowerCase(), par0x -> null);
    }

    public boolean isEnabled(String par0) {
        return this.f1275.get(par0.toLowerCase()).isEnabled();
    }

    public Collection<C297> getBoolSettings() {
        return this.f1275.values();
    }

    public HashMap<String, Boolean> getConfigValue() {
        HashMap var1 = new HashMap();

        for (C297 var3 : this.f1275.values()) {
            var1.put(var3.name, var3.isEnabled());
        }

        return var1;
    }
}
