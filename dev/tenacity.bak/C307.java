package dev.tenacity;

import java.awt.Color;

public class C307 implements C294 {
    private float f1852;
    private float f1853;
    private float f1854;
    private float f1855;
    private float f1856;
    private boolean f1857 = false;
    private final String f1858;
    private boolean f1859 = false;
    private C215 f1860;
    private Color f1861 = C132.tripleColor(55);
    private Runnable f1862;
    private final C148 f1863 = new C326(250, 1.0);

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        boolean var3 = C165.isHovering(this.f1852, this.f1853, this.f1854, this.f1855, par0, par1);
        if (this.f1857) {
            var3 = C427.isHovering(this.f1852, this.f1853, this.f1854, this.f1855, par0, par1);
        }

        this.f1863.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
        Color var4 = C132.interpolateColorC(this.f1861, this.f1861.brighter(), this.f1863.getOutput().floatValue());
        C441.drawRound(this.f1852, this.f1853, this.f1854, this.f1855, 5.0F, C132.applyOpacity(var4, this.f1856));
        if (this.f1860 != null) {
            this.f1860
                .drawCenteredString(
                    this.f1858,
                    this.f1852 + this.f1854 / 2.0F,
                    this.f1853 + this.f1860.getMiddleOfBox(this.f1855),
                    C132.applyOpacity(-1, this.f1856)
                );
        } else if (this.f1859) {
            tenacityBoldFont18.drawCenteredString(
                this.f1858,
                this.f1852 + this.f1854 / 2.0F,
                this.f1853 + tenacityFont18.getMiddleOfBox(this.f1855),
                C132.applyOpacity(-1, this.f1856)
            );
        } else {
            tenacityFont18.drawCenteredString(
                this.f1858,
                this.f1852 + this.f1854 / 2.0F,
                this.f1853 + tenacityFont18.getMiddleOfBox(this.f1855),
                C132.applyOpacity(-1, this.f1856)
            );
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = C165.isHovering(this.f1852, this.f1853, this.f1854, this.f1855, par0, par1);
        if (this.f1857) {
            var4 = C427.isHovering(this.f1852, this.f1853, this.f1854, this.f1855, par0, par1);
        }

        if (var4 && par2 == 0 && this.f1862 != null) {
            this.f1862.run();
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public void setX(float par0) {
        this.f1852 = par0;
    }

    public void setY(float par0) {
        this.f1853 = par0;
    }

    public void setWidth(float par0) {
        this.f1854 = par0;
    }

    public void setHeight(float par0) {
        this.f1855 = par0;
    }

    public void setAlpha(float par0) {
        this.f1856 = par0;
    }

    public void setBypass(boolean par0) {
        this.f1857 = par0;
    }

    public void setBold(boolean par0) {
        this.f1859 = par0;
    }

    public void setFont(C215 par0) {
        this.f1860 = par0;
    }

    public void setColor(Color par0) {
        this.f1861 = par0;
    }

    public void setClickAction(Runnable par0) {
        this.f1862 = par0;
    }

    public float getX() {
        return this.f1852;
    }

    public float getY() {
        return this.f1853;
    }

    public float getWidth() {
        return this.f1854;
    }

    public float getHeight() {
        return this.f1855;
    }

    public float getAlpha() {
        return this.f1856;
    }

    public boolean isBypass() {
        return this.f1857;
    }

    public String getName() {
        return this.f1858;
    }

    public boolean isBold() {
        return this.f1859;
    }

    public C215 getFont() {
        return this.f1860;
    }

    public Color getColor() {
        return this.f1861;
    }

    public Runnable getClickAction() {
        return this.f1862;
    }

    public C148 getHoverAnimation() {
        return this.f1863;
    }

    public C307(String par0) {
        this.f1858 = par0;
    }
}
