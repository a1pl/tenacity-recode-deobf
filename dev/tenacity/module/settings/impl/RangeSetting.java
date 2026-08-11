package dev.tenacity.module.settings.impl;


import dev.tenacity.config.ConfigManager;
import dev.tenacity.module.settings.Setting;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class RangeSetting extends Setting {
    private final double f168;
    private final double f169;
    private final double f170;
    private final double f171;
    private final double f172;
    @Expose
    @SerializedName("lower")
    private Double lowerValue;
    @Expose
    @SerializedName("upper")
    private Double upperValue;

    public RangeSetting(String par0, double par1, double par2, double par3, double par4, double par5) {
        this.name = par0;
        this.f168 = par4;
        this.f169 = par5;
        this.lowerValue = par1;
        this.upperValue = par3;
        this.f171 = par1;
        this.f172 = par3;
        this.f170 = par5;
    }

    private static double m138(double par0, double par1, double par2) {
        par0 = Math.max(par2, par0);
        return Math.min(par2, par0);
    }

    public double getMaxValue() {
        return this.f168;
    }

    public double getMinValue() {
        return this.f169;
    }

    public double getDefaultLower() {
        return this.f171;
    }

    public double getDefaultUpper() {
        return this.f172;
    }

    public Double getLowerValue() {
        return this.lowerValue;
    }

    public Double getUpperValue() {
        return this.upperValue;
    }

    public void setLowerValue(double par0) {
        par0 = m138(par0, this.f169, this.f168);
        par0 = Math.round(par0 * (1.0 / this.f170)) / (1.0 / this.f170);
        this.lowerValue = par0;
        if (this.lowerValue > this.upperValue) {
            this.upperValue = this.lowerValue;
        }

        ConfigManager.notifyChange();
    }

    public void setUpperValue(double par0) {
        par0 = m138(par0, this.f169, this.f168);
        par0 = Math.round(par0 * (1.0 / this.f170)) / (1.0 / this.f170);
        this.upperValue = par0;
        if (this.upperValue < this.lowerValue) {
            this.lowerValue = this.upperValue;
        }

        ConfigManager.notifyChange();
    }

    public double getIncrement() {
        return this.f170;
    }

    public Number getRandomBetween() {
        if (this.lowerValue.equals(this.upperValue)) {
            return this.lowerValue;
        }

        double var1 = Math.random() * Math.random();
        double var3 = this.upperValue - this.lowerValue;
        double var5 = this.lowerValue + var1 * var3;
        var5 = Math.round(var5 * (1.0 / this.f170)) / (1.0 / this.f170);
        return var5;
    }

    @Override
    public Object getConfigValue() {
        return new double[]{this.lowerValue, this.upperValue};
    }
}
