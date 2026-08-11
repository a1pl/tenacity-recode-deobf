package net.optifine;

import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.config.ConnectedParser;

public class RandomEntityProperties {
    public String name = null;
    public String basePath = null;
    public ResourceLocation[] resourceLocations = null;
    public RandomEntityRule[] rules = null;

    public RandomEntityProperties(String par0, ResourceLocation[] par1) {
        ConnectedParser var3 = new ConnectedParser("RandomEntities");
        this.name = var3.parseName(par0);
        this.basePath = var3.parseBasePath(par0);
        this.resourceLocations = par1;
    }

    public RandomEntityProperties(Properties par0, String par1, ResourceLocation par2) {
        ConnectedParser var4 = new ConnectedParser("RandomEntities");
        this.name = var4.parseName(par1);
        this.basePath = var4.parseBasePath(par1);
        this.rules = this.parseRules(par0, par1, par2, var4);
    }

    public ResourceLocation getTextureLocation(ResourceLocation par0, IRandomEntity par1) {
        if (this.rules != null) {
            for (int var3 = 0; var3 < this.rules.length; var3++) {
                RandomEntityRule var4 = this.rules[var3];
                if (var4.matches(par1)) {
                    return var4.getTextureLocation(par0, par1.getId());
                }
            }
        }

        if (this.resourceLocations != null) {
            int var5 = par1.getId();
            int var6 = var5 % this.resourceLocations.length;
            return this.resourceLocations[var6];
        } else {
            return par0;
        }
    }

    private RandomEntityRule[] parseRules(Properties par0, String par1, ResourceLocation par2, ConnectedParser par3) {
        ArrayList var5 = new ArrayList();
        int var6 = par0.size();

        for (int var7 = 0; var7 < var6; var7++) {
            int var8 = var7 + 1;
            String var9 = par0.getProperty("textures." + var8);
            if (var9 == null) {
                var9 = par0.getProperty("skins." + var8);
            }

            if (var9 != null) {
                RandomEntityRule var10 = new RandomEntityRule(par0, par1, par2, var8, var9, par3);
                if (var10.isValid(par1)) {
                    var5.add(var10);
                }
            }
        }

        return var5.toArray(new RandomEntityRule[var5.size()]);
    }

    public boolean isValid(String par0) {
        if (this.resourceLocations == null && this.rules == null) {
            Config.warn("No skins specified: " + par0);
            return false;
        }

        if (this.rules != null) {
            for (int var2 = 0; var2 < this.rules.length; var2++) {
                RandomEntityRule var3 = this.rules[var2];
                if (!var3.isValid(par0)) {
                    return false;
                }
            }
        }

        if (this.resourceLocations != null) {
            for (int var4 = 0; var4 < this.resourceLocations.length; var4++) {
                ResourceLocation var5 = this.resourceLocations[var4];
                if (!Config.hasResource(var5)) {
                    Config.warn("Texture not found: " + var5.getResourcePath());
                    return false;
                }
            }
        }

        return true;
    }

    public boolean isDefault() {
        return this.rules != null ? false : this.resourceLocations == null;
    }
}
