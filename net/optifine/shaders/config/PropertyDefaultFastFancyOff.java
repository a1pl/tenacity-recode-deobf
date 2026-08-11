package net.optifine.shaders.config;

import net.minecraft.src.Config;

public class PropertyDefaultFastFancyOff extends Property {
    public static final String[] PROPERTY_VALUES = new String[]{"default", "fast", "fancy", "off"};
    public static final String[] USER_VALUES = new String[]{"Default", "Fast", "Fancy", "OFF"};

    public PropertyDefaultFastFancyOff(String par0, String par1, int par2) {
        super(par0, PROPERTY_VALUES, par1, USER_VALUES, par2);
    }

    public boolean isDefault() {
        return this.getValue() == 0;
    }

    public boolean isFast() {
        return this.getValue() == 1;
    }

    public boolean isFancy() {
        return this.getValue() == 2;
    }

    public boolean isOff() {
        return this.getValue() == 3;
    }

    @Override
    public boolean setPropertyValue(String par0) {
        if (Config.equals(par0, "none")) {
            par0 = "off";
        }

        return super.setPropertyValue(par0);
    }
}
