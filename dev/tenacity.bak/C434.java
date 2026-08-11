package dev.tenacity;

import org.lwjgl.input.Mouse;

public class C434 {
    private float f2683 = Float.MAX_VALUE;
    private float f2684 = 0.0F;
    private float f2685 = 0.0F;
    private float f2686;
    private C148 f2687 = new C477(0, 0.0, C155.BACKWARDS);

    public void onScroll(int par0) {
        this.f2686 = this.f2685 - this.f2687.getOutput().floatValue();
        this.f2685 = this.f2685 + Mouse.getDWheel() / 4.0F;
        this.f2685 = Math.max(Math.min(this.f2684, this.f2685), -this.f2683);
        this.f2687 = new C477(par0, this.f2685 - this.f2686, C155.BACKWARDS);
    }

    public boolean isScrollAnimationDone() {
        return this.f2687.isDone();
    }

    public float getScroll() {
        this.f2686 = this.f2685 - this.f2687.getOutput().floatValue();
        return this.f2686;
    }

    public float getMaxScroll() {
        return this.f2683;
    }

    public float getMinScroll() {
        return this.f2684;
    }

    public float getRawScroll() {
        return this.f2685;
    }

    public void setMaxScroll(float par0) {
        this.f2683 = par0;
    }

    public void setMinScroll(float par0) {
        this.f2684 = par0;
    }

    public void setRawScroll(float par0) {
        this.f2685 = par0;
    }

    public C148 getScrollAnimation() {
        return this.f2687;
    }
}
