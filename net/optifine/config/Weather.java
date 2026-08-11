package net.optifine.config;

import net.minecraft.world.World;

public enum Weather {
    CLEAR,
    RAIN,
    THUNDER;

    public static Weather getWeather(World par0, float par1) {
        float var2 = par0.getThunderStrength(par1);
        if (var2 > 0.5F) {
            return THUNDER;
        }

        float var3 = par0.getRainStrength(par1);
        return var3 > 0.5F ? RAIN : CLEAR;
    }
}
