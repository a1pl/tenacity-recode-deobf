package net.optifine.shaders;

import java.nio.IntBuffer;
import java.util.Arrays;

public class FlipTextures {
    private IntBuffer textures;
    private int indexFlipped;
    private boolean[] flips;
    private boolean[] changed;

    public FlipTextures(IntBuffer par0, int par1) {
        this.textures = par0;
        this.indexFlipped = par1;
        this.flips = new boolean[par0.capacity()];
        this.changed = new boolean[par0.capacity()];
    }

    public int getA(int par0) {
        return this.get(par0, this.flips[par0]);
    }

    public int getB(int par0) {
        return this.get(par0, !this.flips[par0]);
    }

    private int get(int par0, boolean par1) {
        int var3 = par1 ? this.indexFlipped : 0;
        return this.textures.get(var3 + par0);
    }

    public void flip(int par0) {
        this.flips[par0] = !this.flips[par0];
        this.changed[par0] = true;
    }

    public boolean isChanged(int par0) {
        return this.changed[par0];
    }

    public void reset() {
        Arrays.fill(this.flips, false);
        Arrays.fill(this.changed, false);
    }
}
