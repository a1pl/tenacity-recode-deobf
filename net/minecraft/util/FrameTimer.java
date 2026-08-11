package net.minecraft.util;

public class FrameTimer {
    private final long[] frames = new long[240];
    private int lastIndex;
    private int counter;
    private int index;

    public void addFrame(long par0) {
        this.frames[this.index] = par0;
        this.index++;
        if (this.index == 240) {
            this.index = 0;
        }

        if (this.counter < 240) {
            this.lastIndex = 0;
            this.counter++;
        } else {
            this.lastIndex = this.parseIndex(this.index + 1);
        }
    }

    public int getLagometerValue(long par0, int par1) {
        double var4 = par0 / 1.6666666E7;
        return (int)(var4 * par1);
    }

    public int getLastIndex() {
        return this.lastIndex;
    }

    public int getIndex() {
        return this.index;
    }

    public int parseIndex(int par0) {
        return par0 % 240;
    }

    public long[] getFrames() {
        return this.frames;
    }
}
