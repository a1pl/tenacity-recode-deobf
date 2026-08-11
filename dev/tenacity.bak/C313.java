package dev.tenacity;

public class C313 {
    public long lastMS = System.currentTimeMillis();

    public C313() {
    }

    public C313(long par0) {
        this.lastMS = par0;
    }

    public void reset() {
        this.lastMS = System.currentTimeMillis();
    }

    public boolean hasTimeElapsed(long par0, boolean par1) {
        if (System.currentTimeMillis() - this.lastMS > par0) {
            if (par1) {
                this.reset();
            }

            return true;
        } else {
            return false;
        }
    }

    public boolean hasTimeElapsed(long par0) {
        return System.currentTimeMillis() - this.lastMS > par0;
    }

    public boolean hasTimeElapsed(double par0) {
        return this.hasTimeElapsed((long)par0);
    }

    public long getTime() {
        return System.currentTimeMillis() - this.lastMS;
    }

    public void setTime(long par0) {
        this.lastMS = par0;
    }

    public long getElapsed() {
        return this.getTime();
    }

    public boolean hasElapsed() {
        return this.hasTimeElapsed(0L);
    }

    public boolean hasElapsed(long par0) {
        return this.hasTimeElapsed(par0);
    }

    public void waitForAtLeast(long par0) {
        this.lastMS = Math.max(this.lastMS, System.currentTimeMillis() + par0);
    }
}
