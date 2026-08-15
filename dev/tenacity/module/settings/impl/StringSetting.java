package dev.tenacity.module.settings.impl;


import dev.tenacity.config.ConfigManager;
import dev.tenacity.module.settings.Setting;
public class StringSetting extends Setting {
    private String f3061 = "";

    public StringSetting(String par0) {
        this.name = par0;
    }

    public StringSetting(String par0, String par1) {
        this.name = par0;
        this.f3061 = par1;
    }

    public String getString() {
        return this.f3061;
    }

    public void setString(String par0) {
        this.f3061 = par0;
        ConfigManager.notifyChange();
    }

    public String getConfigValue() {
        return this.f3061;
    }

    // .get()/.set() aliases - many UI files call these instead of the specific-named accessors.
    public String get() { return getString(); }
    public void set(String value) { setString(value); }
}
