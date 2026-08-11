package dev.tenacity;

import java.awt.Color;

public class C445 implements C294 {
    private float f2787;
    private float f2788;
    private float f2789;
    private Color f2790;
    private C215 f2791 = iconFont20;
    private boolean f2792 = false;
    private boolean f2793;
    private final C148 f2794 = new C326(200, 1.0);
    private final String f2795;
    private final String f2796;

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.f2790 = C132.applyOpacity(this.f2790, this.f2789);
        this.f2793 = C427.isHovering(
            this.f2787 - 2.0F, this.f2788 - 2.0F, this.getWidth() + 4.0F, this.getHeight() + 4.0F, par0, par1
        );
        this.f2794.setDirection(this.f2793 ? C155.FORWARDS : C155.BACKWARDS);
        if (this.f2792) {
            if (!this.f2794.isDone() || this.f2793) {
                this.f2791.drawString(this.f2795, this.f2787, this.f2788, C132.applyOpacity(this.f2790, this.f2789));
            }

            this.f2791
                .drawString(
                    this.f2796,
                    this.f2787,
                    this.f2788,
                    C132.applyOpacity(this.f2790, (1.0F - 0.45F * this.f2794.getOutput().floatValue()) * this.f2789)
                );
        } else {
            this.f2791
                .drawString(
                    this.f2795,
                    this.f2787,
                    this.f2788,
                    C132.applyOpacity(
                        C132.interpolateColorC(Color.WHITE, this.f2790, this.f2794.getOutput().floatValue()),
                        this.f2789
                    )
                );
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        if (this.f2793) {
            this.f2792 = !this.f2792;
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public float getWidth() {
        return this.f2791.getStringWidth(this.f2792 ? this.f2796 : this.f2795);
    }

    public float getHeight() {
        return this.f2791.getHeight();
    }

    public float getX() {
        return this.f2787;
    }

    public float getY() {
        return this.f2788;
    }

    public float getAlpha() {
        return this.f2789;
    }

    public Color getAccentColor() {
        return this.f2790;
    }

    public C215 getIconFont() {
        return this.f2791;
    }

    public boolean isEnabled() {
        return this.f2792;
    }

    public boolean isHovering() {
        return this.f2793;
    }

    public C148 getHoverAnimation() {
        return this.f2794;
    }

    public String getDisabledIcon() {
        return this.f2795;
    }

    public String getEnabledIcon() {
        return this.f2796;
    }

    public void setX(float par0) {
        this.f2787 = par0;
    }

    public void setY(float par0) {
        this.f2788 = par0;
    }

    public void setAlpha(float par0) {
        this.f2789 = par0;
    }

    public void setAccentColor(Color par0) {
        this.f2790 = par0;
    }

    public void setIconFont(C215 par0) {
        this.f2791 = par0;
    }

    public void setEnabled(boolean par0) {
        this.f2792 = par0;
    }

    public void setHovering(boolean par0) {
        this.f2793 = par0;
    }

    public C445(String par0, String par1) {
        this.f2795 = par0;
        this.f2796 = par1;
    }
}
