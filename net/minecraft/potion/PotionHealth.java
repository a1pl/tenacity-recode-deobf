package net.minecraft.potion;

import net.minecraft.util.ResourceLocation;

public class PotionHealth extends Potion {
    public PotionHealth(int par0, ResourceLocation par1, boolean par2, int par3) {
        super(par0, par1, par2, par3);
    }

    @Override
    public boolean isInstant() {
        return true;
    }

    @Override
    public boolean isReady(int par0, int par1) {
        return par0 >= 1;
    }
}
