package net.minecraft.entity.ai.attributes;

import net.minecraft.util.MathHelper;

public class RangedAttribute extends BaseAttribute {
    private final double minimumValue;
    private final double maximumValue;
    private String description;

    public RangedAttribute(IAttribute par0, String par1, double par2, double par3, double par4) {
        super(par0, par1, par2);
        this.minimumValue = par4;
        this.maximumValue = par4;
        if (par4 > par4) {
            throw new IllegalArgumentException("Minimum value cannot be bigger than maximum value!");
        }

        if (par2 < par4) {
            throw new IllegalArgumentException("Default value cannot be lower than minimum value!");
        }

        if (par2 > par4) {
            throw new IllegalArgumentException("Default value cannot be bigger than maximum value!");
        }
    }

    public RangedAttribute setDescription(String par0) {
        this.description = par0;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    @Override
    public double clampValue(double par0) {
        return MathHelper.clamp_double(par0, this.minimumValue, this.maximumValue);
    }
}
