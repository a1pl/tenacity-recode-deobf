package dev.tenacity;

import dev.tenacity.ui.Screen;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.RoundedUtil;
public abstract class C67 implements Screen {
    private float f379;
    private float f380;
    private float f381;
    private float f382;

    @Override
    public void drawScreen(int par0, int par1) {
        RoundedUtil.drawRound(this.f379, this.f380, this.f381, this.f382, 5.0F, ColorUtil.tripleColor(27));
    }

    public float getX() {
        return this.f379;
    }

    public float getY() {
        return this.f380;
    }

    public float getWidth() {
        return this.f381;
    }

    public float getHeight() {
        return this.f382;
    }

    public void setX(float par0) {
        this.f379 = par0;
    }

    public void setY(float par0) {
        this.f380 = par0;
    }

    public void setWidth(float par0) {
        this.f381 = par0;
    }

    public void setHeight(float par0) {
        this.f382 = par0;
    }
}
