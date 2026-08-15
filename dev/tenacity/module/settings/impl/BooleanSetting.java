package dev.tenacity.module.settings.impl;


import dev.tenacity.config.ConfigManager;
import dev.tenacity.module.settings.Setting;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class BooleanSetting extends Setting {
    @Expose
    @SerializedName("name")
    private boolean state;

    public BooleanSetting(String par0, boolean par1) {
        this.name = par0;
        this.state = par1;
    }

    public boolean isEnabled() {
        return this.state;
    }

    public void toggle() {
        this.setState(!this.isEnabled());
    }

    public void setState(boolean par0) {
        this.state = par0;
        ConfigManager.notifyChange();
    }

    public Boolean getConfigValue() {
        return this.isEnabled();
    }

    // .get()/.set() aliases - many UI files call these instead of the specific-named accessors.
    public boolean get() { return isEnabled(); }
    public void set(boolean value) { setState(value); }
}
