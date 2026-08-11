package net.optifine.shaders;

import net.minecraft.src.Config;
import net.optifine.shaders.config.ShaderOption;
import net.optifine.shaders.config.ShaderProfile;

public class ShaderUtils {
    public static ShaderOption getShaderOption(String par0, ShaderOption[] par1) {
        if (par1 == null) {
            return null;
        }

        for (int var2 = 0; var2 < par1.length; var2++) {
            ShaderOption var3 = par1[var2];
            if (var3.getName().equals(par0)) {
                return var3;
            }
        }

        return null;
    }

    public static ShaderProfile detectProfile(ShaderProfile[] par0, ShaderOption[] par1, boolean par2) {
        if (par0 == null) {
            return null;
        }

        for (int var3 = 0; var3 < par0.length; var3++) {
            ShaderProfile var4 = par0[var3];
            if (matchProfile(var4, par1, par2)) {
                return var4;
            }
        }

        return null;
    }

    public static boolean matchProfile(ShaderProfile par0, ShaderOption[] par1, boolean par2) {
        if (par0 == null) {
            return false;
        }

        if (par1 == null) {
            return false;
        }

        String[] var3 = par0.getOptions();

        for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var3[var4];
            ShaderOption var6 = getShaderOption(var5, par1);
            if (var6 != null) {
                String var7 = par2 ? var6.getValueDefault() : var6.getValue();
                String var8 = par0.getValue(var5);
                if (!Config.equals(var7, var8)) {
                    return false;
                }
            }
        }

        return true;
    }
}
