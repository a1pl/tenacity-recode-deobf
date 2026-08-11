package dev.tenacity;

public class C358 {
    private float f2231;
    private float f2232;
    private float f2233;
    private float f2234;
    private float f2235;
    private float f2236;
    private boolean f2237;

    public C358(float par0, float par1) {
        this.f2233 = par0;
        this.f2234 = par1;
        this.f2231 = par0;
        this.f2232 = par1;
    }

    public final void onDraw(int par0, int par1) {
        if (this.f2237) {
            this.f2231 = par0 - this.f2235;
            this.f2232 = par1 - this.f2236;
        }
    }

    public final void onClick(int par0, int par1, int par2, boolean par3) {
        if (par2 == 0 && par3) {
            this.f2237 = true;
            this.f2235 = (int)(par0 - this.f2231);
            this.f2236 = (int)(par1 - this.f2232);
        }
    }

    public final void onRelease(int par0) {
        if (par0 == 0) {
            this.f2237 = false;
        }
    }

    public float getX() {
        return this.f2231;
    }

    public float getY() {
        return this.f2232;
    }

    public float getInitialX() {
        return this.f2233;
    }

    public float getInitialY() {
        return this.f2234;
    }

    public float getStartX() {
        return this.f2235;
    }

    public float getStartY() {
        return this.f2236;
    }

    public boolean isDragging() {
        return this.f2237;
    }

    public void setX(float par0) {
        this.f2231 = par0;
    }

    public void setY(float par0) {
        this.f2232 = par0;
    }

    public void setInitialX(float par0) {
        this.f2233 = par0;
    }

    public void setInitialY(float par0) {
        this.f2234 = par0;
    }

    public void setStartX(float par0) {
        this.f2235 = par0;
    }

    public void setStartY(float par0) {
        this.f2236 = par0;
    }

    public void setDragging(boolean par0) {
        this.f2237 = par0;
    }
}
