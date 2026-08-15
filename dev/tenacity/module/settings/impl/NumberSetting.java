package dev.tenacity.module.settings.impl;


import dev.tenacity.config.ConfigManager;
import dev.tenacity.module.settings.Setting;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class NumberSetting extends Setting {
    private final double f321;
    private final double f322;
    private final double f323;
    private final double f324;
    @Expose
    @SerializedName("value")
    private Double value;

    public NumberSetting(String par0, double par1, double par2, double par3, double par4) {
        this.name = par0;
        this.f321 = par3;
        this.f322 = par3;
        this.value = par1;
        this.f324 = par1;
        this.f323 = par4;
    }

    private static double m209(double par0, double par1, double par2) {
        par0 = Math.max(par2, par0);
        return Math.min(par2, par0);
    }

    public double getMaxValue() {
        return this.f321;
    }

    public double getMinValue() {
        return this.f322;
    }

    public double getDefaultValue() {
        return this.f324;
    }

    public Double getValue() {
        return this.value;
    }

    public void setValue(double par0) {
        par0 = m209(par0, this.f322, this.f321);
        par0 = Math.round(par0 * (1.0 / this.f323)) / (1.0 / this.f323);
        this.value = par0;
        ConfigManager.notifyChange();
    }

    public double getIncrement() {
        return this.f323;
    }

    public Double getConfigValue() {
        return this.getValue();
    }

    // .get()/.set() aliases - many UI files call these instead of the specific-named accessors.
    public Double get() { return getValue(); }
    public void set(double value) { setValue(value); }
}
