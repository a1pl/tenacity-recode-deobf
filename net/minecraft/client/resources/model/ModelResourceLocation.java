package net.minecraft.client.resources.model;

import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.StringUtils;

public class ModelResourceLocation extends ResourceLocation {
    private final String variant;

    protected ModelResourceLocation(int par0, String... par1) {
        super(0, par1[0], par1[1]);
        this.variant = StringUtils.isEmpty(par1[2]) ? "normal" : par1[2].toLowerCase();
    }

    public ModelResourceLocation(String par0) {
        this(0, parsePathString(par0));
    }

    public ModelResourceLocation(ResourceLocation par0, String par1) {
        this(par0.toString(), par1);
    }

    public ModelResourceLocation(String par0, String par1) {
        this(0, parsePathString(par0 + '#' + (par1 == null ? "normal" : par1)));
    }

    protected static String[] parsePathString(String par0) {
        String[] var1 = new String[]{null, par0, null};
        int var2 = par0.indexOf(35);
        String var3 = par0;
        if (var2 >= 0) {
            var1[2] = par0.substring(var2 + 1, par0.length());
            if (var2 > 1) {
                var3 = par0.substring(0, var2);
            }
        }

        System.arraycopy(ResourceLocation.splitObjectName(var3), 0, var1, 0, 2);
        return var1;
    }

    public String getVariant() {
        return this.variant;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        } else if (par0 instanceof ModelResourceLocation && super.equals(par0)) {
            ModelResourceLocation var2 = (ModelResourceLocation)par0;
            return this.variant.equals(var2.variant);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + this.variant.hashCode();
    }

    @Override
    public String toString() {
        return super.toString() + '#' + this.variant;
    }
}
