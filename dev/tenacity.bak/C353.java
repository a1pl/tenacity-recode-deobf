package dev.tenacity;

import net.minecraft.util.ResourceLocation;

public class C353 {
    private final C179<Integer, Integer> f2215;
    private final ResourceLocation f2216;
    private final C221 f2217;

    public C353(int par0, C179<Integer, Integer> par1) {
        this.f2215 = par1;
        this.f2217 = par1.getFirst() > 350 ? C221.BIG : C221.SMALL;
        this.f2216 = new ResourceLocation("Tenacity/MainMenu/particles" + par0 + ".png");
    }

    public C179<Integer, Integer> getDimensions() {
        return this.f2215;
    }

    public ResourceLocation getLocation() {
        return this.f2216;
    }

    public C221 getParticleType() {
        return this.f2217;
    }
}
