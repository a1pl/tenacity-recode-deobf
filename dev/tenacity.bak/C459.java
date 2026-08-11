package dev.tenacity;

public class C459 {
    private float f2953;
    private float f2954;
    private C148 f2955 = new C477(0, 0.0, C155.BACKWARDS);

    public void animate(float par0, int par1) {
        this.f2953 = this.f2954 - this.f2955.getOutput().floatValue();
        this.f2954 = par0;
        if (this.f2953 != this.f2954 - par0) {
            this.f2955 = new C477(par1, this.f2954 - this.f2953, C155.BACKWARDS);
        }
    }

    public boolean isDone() {
        return this.f2953 == this.f2954 || this.f2955.isDone();
    }

    public float getOutput() {
        this.f2953 = this.f2954 - this.f2955.getOutput().floatValue();
        return this.f2953;
    }

    public C148 getAnimation() {
        return this.f2955;
    }
}
