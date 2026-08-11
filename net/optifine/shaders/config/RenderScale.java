package net.optifine.shaders.config;

public class RenderScale {
    private float scale = 1.0F;
    private float offsetX = 0.0F;
    private float offsetY = 0.0F;

    public RenderScale(float par0, float par1, float par2) {
        this.scale = par0;
        this.offsetX = par1;
        this.offsetY = par2;
    }

    public float getScale() {
        return this.scale;
    }

    public float getOffsetX() {
        return this.offsetX;
    }

    public float getOffsetY() {
        return this.offsetY;
    }

    @Override
    public String toString() {
        return "" + this.scale + ", " + this.offsetX + ", " + this.offsetY;
    }
}
