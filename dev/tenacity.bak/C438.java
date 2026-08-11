package dev.tenacity;

import net.minecraft.client.gui.ScaledResolution;

public class C438 extends C121 {
    public ScaledResolution sr;
    private float f2753;
    private float f2754;

    public C438(float par0, float par1) {
        this.f2753 = par0;
        this.f2754 = par1;
    }

    public C438(ScaledResolution par0) {
        this.sr = par0;
    }

    public float getHeight() {
        return this.f2754;
    }

    public void setHeight(float par0) {
        this.f2754 = par0;
    }

    public float getWidth() {
        return this.f2753;
    }

    public void setWidth(float par0) {
        this.f2753 = par0;
    }
}
