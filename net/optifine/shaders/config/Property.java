package net.optifine.shaders.config;

import java.util.Properties;
import net.minecraft.src.Config;
import org.apache.commons.lang3.ArrayUtils;

public class Property {
    private int defaultValue = 0;
    private String propertyName = null;
    private String[] propertyValues = null;
    private String userName = null;
    private String[] userValues = null;
    private int value = 0;

    public Property(String par0, String[] par1, String par2, String[] par3, int par4) {
        this.propertyName = par0;
        this.propertyValues = par1;
        this.userName = par2;
        this.userValues = par3;
        this.defaultValue = par4;
        if (par1.length != par3.length) {
            throw new IllegalArgumentException(
                "Property and user values have different lengths: " + par1.length + " != " + par3.length
            );
        }

        if (par4 >= 0 && par4 < par1.length) {
            this.value = par4;
        } else {
            throw new IllegalArgumentException("Invalid default value: " + par4);
        }
    }

    public boolean setPropertyValue(String par0) {
        if (par0 == null) {
            this.value = this.defaultValue;
            return false;
        }

        this.value = ArrayUtils.indexOf(this.propertyValues, par0);
        if (this.value >= 0 && this.value < this.propertyValues.length) {
            return true;
        }

        this.value = this.defaultValue;
        return false;
    }

    public void nextValue(boolean par0) {
        byte var2 = 0;
        int var3 = this.propertyValues.length - 1;
        this.value = Config.limit(this.value, var2, var3);
        if (par0) {
            this.value++;
            if (this.value > var3) {
                this.value = var2;
            }
        } else {
            this.value--;
            if (this.value < var2) {
                this.value = var3;
            }
        }
    }

    public void setValue(int par0) {
        this.value = par0;
        if (this.value < 0 || this.value >= this.propertyValues.length) {
            this.value = this.defaultValue;
        }
    }

    public int getValue() {
        return this.value;
    }

    public String getUserValue() {
        return this.userValues[this.value];
    }

    public String getPropertyValue() {
        return this.propertyValues[this.value];
    }

    public String getUserName() {
        return this.userName;
    }

    public String getPropertyName() {
        return this.propertyName;
    }

    public void resetValue() {
        this.value = this.defaultValue;
    }

    public boolean loadFrom(Properties par0) {
        this.resetValue();
        if (par0 == null) {
            return false;
        }

        String var2 = par0.getProperty(this.propertyName);
        return var2 == null ? false : this.setPropertyValue(var2);
    }

    public void saveTo(Properties par0) {
        if (par0 != null) {
            par0.setProperty(this.getPropertyName(), this.getPropertyValue());
        }
    }

    @Override
    public String toString() {
        return ""
            + this.propertyName
            + "="
            + this.getPropertyValue()
            + " ["
            + Config.arrayToString(this.propertyValues)
            + "], value: "
            + this.value;
    }
}
