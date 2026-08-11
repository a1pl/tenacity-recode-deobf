package net.minecraft.world.gen.layer;

public class GenLayerFuzzyZoom extends GenLayerZoom {
    public GenLayerFuzzyZoom(long par0, GenLayer par1) {
        super(par0, par1);
    }

    @Override
    protected int selectModeOrRandom(int par0, int par1, int par2, int par3) {
        return this.selectRandom(par0, par1, par2, par3);
    }
}
