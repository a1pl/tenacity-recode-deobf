package dev.tenacity;

import java.awt.Color;

public class C86 implements C294 {
    private float f487;
    private float f488;
    private float f489;
    private boolean f490;
    private final String f491;
    private boolean f492;
    private final float f493 = 10.0F;
    private final C148 f494 = new C326(250, 1.0);

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        int var3 = C132.applyOpacity(-1, this.f489);
        tenacityFont16.drawString(
            this.f491,
            this.f487 - (tenacityFont16.getStringWidth(this.f491) + 5.0F),
            this.f488 + tenacityFont16.getMiddleOfBox(10.0F),
            var3
        );
        this.f494.setDirection(this.f490 ? C155.FORWARDS : C155.BACKWARDS);
        float var4 = this.f494.getOutput().floatValue();
        Color var5 = C132.interpolateColorC(
            C132.tripleColor(64), C361.INSTANCE.getSideGui().getGreenEnabledColor(), var4
        );
        C441.drawRound(this.f487, this.f488, 10.0F, 10.0F, 4.75F, var5);
        if (this.f490 || !this.f494.isDone()) {
            C335.scaleStart(this.f487 + this.getWH() / 2.0F, this.f488 + this.getWH() / 2.0F, var4);
            iconFont16.drawString("o", this.f487 + 1.0F, this.f488 + 3.5F, C132.applyOpacity(var3, var4));
            C335.scaleEnd();
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        if (par2 == 0) {
            if (this.f492 && C427.isHovering(this.f487, this.f488, 10.0F, 10.0F, par0, par1)) {
                this.f490 = !this.f490;
            } else if (C165.isHovering(this.f487, this.f488, 10.0F, 10.0F, par0, par1)) {
                this.f490 = !this.f490;
            }
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public float getActualX() {
        return this.f487 - (tenacityFont16.getStringWidth(this.f491) + 5.0F);
    }

    public boolean isEnabled() {
        return this.f490;
    }

    public String getName() {
        return this.f491;
    }

    public boolean isBypass() {
        return this.f492;
    }

    public float getWH() {
        return 10.0F;
    }

    public C148 getToggleAnimation() {
        return this.f494;
    }

    public void setEnabled(boolean par0) {
        this.f490 = par0;
    }

    public void setBypass(boolean par0) {
        this.f492 = par0;
    }

    public C86(String par0) {
        this.f491 = par0;
    }

    public float getX() {
        return this.f487;
    }

    public float getY() {
        return this.f488;
    }

    public float getAlpha() {
        return this.f489;
    }

    public void setX(float par0) {
        this.f487 = par0;
    }

    public void setY(float par0) {
        this.f488 = par0;
    }

    public void setAlpha(float par0) {
        this.f489 = par0;
    }
}
