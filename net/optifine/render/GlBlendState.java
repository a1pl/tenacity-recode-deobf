package net.optifine.render;

public class GlBlendState {
    private boolean enabled;
    private int srcFactor;
    private int dstFactor;
    private int srcFactorAlpha;
    private int dstFactorAlpha;

    public GlBlendState() {
        this(false, 1, 0);
    }

    public GlBlendState(boolean par0) {
        this(par0, 1, 0);
    }

    public GlBlendState(boolean par0, int par1, int par2, int par3, int par4) {
        this.enabled = par0;
        this.srcFactor = par1;
        this.dstFactor = par2;
        this.srcFactorAlpha = par3;
        this.dstFactorAlpha = par4;
    }

    public GlBlendState(boolean par0, int par1, int par2) {
        this(par0, par1, par2, par1, par2);
    }

    public void setState(boolean par0, int par1, int par2, int par3, int par4) {
        this.enabled = par0;
        this.srcFactor = par1;
        this.dstFactor = par2;
        this.srcFactorAlpha = par3;
        this.dstFactorAlpha = par4;
    }

    public void setState(GlBlendState par0) {
        this.enabled = par0.enabled;
        this.srcFactor = par0.srcFactor;
        this.dstFactor = par0.dstFactor;
        this.srcFactorAlpha = par0.srcFactorAlpha;
        this.dstFactorAlpha = par0.dstFactorAlpha;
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

    public void setFactors(int par0, int par1) {
        this.srcFactor = par0;
        this.dstFactor = par1;
        this.srcFactorAlpha = par0;
        this.dstFactorAlpha = par1;
    }

    public void setFactors(int par0, int par1, int par2, int par3) {
        this.srcFactor = par0;
        this.dstFactor = par1;
        this.srcFactorAlpha = par2;
        this.dstFactorAlpha = par3;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public int getSrcFactor() {
        return this.srcFactor;
    }

    public int getDstFactor() {
        return this.dstFactor;
    }

    public int getSrcFactorAlpha() {
        return this.srcFactorAlpha;
    }

    public int getDstFactorAlpha() {
        return this.dstFactorAlpha;
    }

    public boolean isSeparate() {
        return this.srcFactor != this.srcFactorAlpha || this.dstFactor != this.dstFactorAlpha;
    }

    @Override
    public String toString() {
        return "enabled: "
            + this.enabled
            + ", src: "
            + this.srcFactor
            + ", dst: "
            + this.dstFactor
            + ", srcAlpha: "
            + this.srcFactorAlpha
            + ", dstAlpha: "
            + this.dstFactorAlpha;
    }
}
