package net.minecraft.client.resources.data;

public class AnimationFrame {
    private final int frameIndex;
    private final int frameTime;

    public AnimationFrame(int par0) {
        this(par0, -1);
    }

    public AnimationFrame(int par0, int par1) {
        this.frameIndex = par0;
        this.frameTime = par1;
    }

    public boolean hasNoTime() {
        return this.frameTime == -1;
    }

    public int getFrameTime() {
        return this.frameTime;
    }

    public int getFrameIndex() {
        return this.frameIndex;
    }
}
