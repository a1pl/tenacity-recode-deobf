package net.optifine.render;

public class GlAlphaState {
    private boolean enabled;
    private int func;
    private float ref;

    public GlAlphaState() {
        this(false, 519, 0.0F);
    }

    public GlAlphaState(boolean par0) {
        this(par0, 519, 0.0F);
    }

    public GlAlphaState(boolean par0, int par1, float par2) {
        this.enabled = par0;
        this.func = par1;
        this.ref = par2;
    }

    public void setState(boolean par0, int par1, float par2) {
        this.enabled = par0;
        this.func = par1;
        this.ref = par2;
    }

    public void setState(GlAlphaState par0) {
        this.enabled = par0.enabled;
        this.func = par0.func;
        this.ref = par0.ref;
    }

    public void setFuncRef(int par0, float par1) {
        this.func = par0;
        this.ref = par1;
    }

    public void setEnabled(boolean par0) {
        this.enabled = par0;
    }

    public void setEnabled() {
        this.enabled = true;
    }

    public void setDisabled() {
        this.enabled = false;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public int getFunc() {
        return this.func;
    }

    public float getRef() {
        return this.ref;
    }

    @Override
    public String toString() {
        return "enabled: " + this.enabled + ", func: " + this.func + ", ref: " + this.ref;
    }
}
