package net.optifine.shaders.config;

import java.util.Arrays;
import java.util.List;
import net.minecraft.src.Config;
import net.optifine.shaders.Shaders;
import net.optifine.util.StrUtils;

public abstract class ShaderOption {
    private String name = null;
    private String description = null;
    private String value = null;
    private String[] values = null;
    private String valueDefault = null;
    private String[] paths = null;
    private boolean enabled = true;
    private boolean visible = true;
    public static final String COLOR_GREEN = "§a";
    public static final String COLOR_RED = "§c";
    public static final String COLOR_BLUE = "§9";

    public ShaderOption(String par0, String par1, String par2, String[] par3, String par4, String par5) {
        this.name = par0;
        this.description = par1;
        this.value = par2;
        this.values = par3;
        this.valueDefault = par4;
        if (par5 != null) {
            this.paths = new String[]{par5};
        }
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDescriptionText() {
        String var1 = Config.normalize(this.description);
        var1 = StrUtils.removePrefix(var1, "//");
        return Shaders.translate("option." + this.getName() + ".comment", var1);
    }

    public void setDescription(String par0) {
        this.description = par0;
    }

    public String getValue() {
        return this.value;
    }

    public boolean setValue(String par0) {
        int var2 = getIndex(par0, this.values);
        if (var2 < 0) {
            return false;
        }

        this.value = par0;
        return true;
    }

    public String getValueDefault() {
        return this.valueDefault;
    }

    public void resetValue() {
        this.value = this.valueDefault;
    }

    public void nextValue() {
        int var1 = getIndex(this.value, this.values);
        if (var1 >= 0) {
            var1 = (var1 + 1) % this.values.length;
            this.value = this.values[var1];
        }
    }

    public void prevValue() {
        int var1 = getIndex(this.value, this.values);
        if (var1 >= 0) {
            var1 = (var1 - 1 + this.values.length) % this.values.length;
            this.value = this.values[var1];
        }
    }

    private static int getIndex(String par0, String[] par1) {
        for (int var2 = 0; var2 < par1.length; var2++) {
            String var3 = par1[var2];
            if (var3.equals(par0)) {
                return var2;
            }
        }

        return -1;
    }

    public String[] getPaths() {
        return this.paths;
    }

    public void addPaths(String[] par0) {
        List var2 = Arrays.asList(this.paths);

        for (int var3 = 0; var3 < par0.length; var3++) {
            String var4 = par0[var3];
            if (!var2.contains(var4)) {
                this.paths = (String[])Config.addObjectToArray(this.paths, var4);
            }
        }
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void setEnabled(boolean par0) {
        this.enabled = par0;
    }

    public boolean isChanged() {
        return !Config.equals(this.value, this.valueDefault);
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void setVisible(boolean par0) {
        this.visible = par0;
    }

    public boolean isValidValue(String par0) {
        return getIndex(par0, this.values) >= 0;
    }

    public String getNameText() {
        return Shaders.translate("option." + this.name, this.name);
    }

    public String getValueText(String par0) {
        return Shaders.translate("value." + this.name + "." + par0, par0);
    }

    public String getValueColor(String par0) {
        return "";
    }

    public boolean matchesLine(String par0) {
        return false;
    }

    public boolean checkUsed() {
        return false;
    }

    public boolean isUsedInLine(String par0) {
        return false;
    }

    public String getSourceLine() {
        return null;
    }

    public String[] getValues() {
        return (String[])this.values.clone();
    }

    public float getIndexNormalized() {
        if (this.values.length <= 1) {
            return 0.0F;
        }

        int var1 = getIndex(this.value, this.values);
        return var1 < 0 ? 0.0F : 1.0F * var1 / (this.values.length - 1.0F);
    }

    public void setIndexNormalized(float par0) {
        if (this.values.length > 1) {
            par0 = Config.limit(par0, 0.0F, 1.0F);
            int var2 = Math.round(par0 * (this.values.length - 1));
            this.value = this.values[var2];
        }
    }

    @Override
    public String toString() {
        return ""
            + this.name
            + ", value: "
            + this.value
            + ", valueDefault: "
            + this.valueDefault
            + ", paths: "
            + Config.arrayToString(this.paths);
    }
}
