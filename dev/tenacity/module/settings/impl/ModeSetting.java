package dev.tenacity.module.settings.impl;


import dev.tenacity.config.ConfigManager;
import dev.tenacity.module.settings.Setting;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ModeSetting extends Setting {
    public final List<String> modes;
    private final HashMap<String, ArrayList<Setting>> f278 = new HashMap<>();
    private String f279;
    private int f280;
    @Expose
    @SerializedName("value")
    private String currentMode;

    public ModeSetting(String par0, String par1, String... par2) {
        this.name = par0;
        this.modes = Arrays.asList(par2);
        this.f280 = this.modes.indexOf(par1);
        if (this.currentMode == null) {
            this.currentMode = par1;
        }
    }

    public String getMode() {
        return this.currentMode;
    }

    public boolean is(String par0) {
        return this.currentMode.equalsIgnoreCase(par0);
    }

    public void cycleForwards() {
        this.f280++;
        if (this.f280 > this.modes.size() - 1) {
            this.f280 = 0;
        }

        this.currentMode = this.modes.get(this.f280);
        ConfigManager.notifyChange();
    }

    public void cycleBackwards() {
        this.f280--;
        if (this.f280 < 0) {
            this.f280 = this.modes.size() - 1;
        }

        this.currentMode = this.modes.get(this.f280);
        ConfigManager.notifyChange();
    }

    public void setCurrentMode(String par0) {
        this.currentMode = par0;
        ConfigManager.notifyChange();
    }

    public String getConfigValue() {
        return this.currentMode;
    }

    // .get()/.set() aliases - many UI files call these instead of the specific-named accessors.
    public String get() { return getMode(); }
    public void set(String value) { setCurrentMode(value); }
}
