package dev.tenacity;

import java.awt.Color;

public abstract class C224 implements C294 {
    private float f1322;
    private float f1323;
    private float f1324;
    private float f1325;
    private float f1326;

    public Color getTextColor() {
        return C132.applyOpacity(Color.WHITE, this.f1326);
    }

    public Color getAccentColor() {
        return C132.applyOpacity(C298.getClientColors().getFirst(), this.f1326);
    }

    public float getX() {
        return this.f1322;
    }

    public float getY() {
        return this.f1323;
    }

    public float getWidth() {
        return this.f1324;
    }

    public float getHeight() {
        return this.f1325;
    }

    public float getAlpha() {
        return this.f1326;
    }

    public void setX(float par0) {
        this.f1322 = par0;
    }

    public void setY(float par0) {
        this.f1323 = par0;
    }

    public void setWidth(float par0) {
        this.f1324 = par0;
    }

    public void setHeight(float par0) {
        this.f1325 = par0;
    }

    public void setAlpha(float par0) {
        this.f1326 = par0;
    }
}
