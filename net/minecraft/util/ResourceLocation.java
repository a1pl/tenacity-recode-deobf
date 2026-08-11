package net.minecraft.util;

import org.apache.commons.lang3.Validate;

public class ResourceLocation {
    protected final String resourceDomain;
    protected final String resourcePath;

    protected ResourceLocation(int par0, String... par1) {
        this.resourceDomain = org.apache.commons.lang3.StringUtils.isEmpty(par1[0])
            ? "minecraft"
            : par1[0].toLowerCase();
        this.resourcePath = par1[1];
        Validate.notNull(this.resourcePath);
    }

    public ResourceLocation(String par0) {
        this(0, splitObjectName(par0));
    }

    public ResourceLocation(String par0, String par1) {
        this(0, par0, par1);
    }

    protected static String[] splitObjectName(String par0) {
        String[] var1 = new String[]{null, par0};
        int var2 = par0.indexOf(58);
        if (var2 >= 0) {
            var1[1] = par0.substring(var2 + 1);
            if (var2 > 1) {
                var1[0] = par0.substring(0, var2);
            }
        }

        return var1;
    }

    public String getResourcePath() {
        return this.resourcePath;
    }

    public String getResourceDomain() {
        return this.resourceDomain;
    }

    @Override
    public String toString() {
        return this.resourceDomain + ':' + this.resourcePath;
    }

    @Override
    public boolean equals(Object par0) {
        if (this == par0) {
            return true;
        }

        if (!(par0 instanceof ResourceLocation)) {
            return false;
        }

        ResourceLocation var2 = (ResourceLocation)par0;
        return this.resourceDomain.equals(var2.resourceDomain) && this.resourcePath.equals(var2.resourcePath);
    }

    @Override
    public int hashCode() {
        return 31 * this.resourceDomain.hashCode() + this.resourcePath.hashCode();
    }
}
