package dev.tenacity;

import net.minecraft.world.World;

public class C102 extends C121 {
    public final World world;

    public C102(World par0) {
        this.world = par0;
    }

    public static class Load extends C102 {
        public Load(World par0) {
            super(par0);
        }
    }

    public static class Unload extends C102 {
        public Unload(World par0) {
            super(par0);
        }
    }
}
