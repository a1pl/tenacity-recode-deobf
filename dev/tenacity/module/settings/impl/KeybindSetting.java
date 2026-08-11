package dev.tenacity.module.settings.impl;


import dev.tenacity.config.ConfigManager;
import dev.tenacity.module.settings.Setting;
public class KeybindSetting extends Setting {
    private int f2316;

    public KeybindSetting(int par0) {
        this.name = "Keybind";
        this.f2316 = par0;
    }

    public int getCode() {
        return this.f2316 == -1 ? 0 : this.f2316;
    }

    public void setCode(int par0) {
        this.f2316 = par0;
        ConfigManager.notifyChange();
    }

    public Integer getConfigValue() {
        return this.getCode();
    }
}
