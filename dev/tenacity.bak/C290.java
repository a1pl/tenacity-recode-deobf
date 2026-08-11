package dev.tenacity;

import java.awt.Color;
import java.util.function.BiConsumer;

public abstract class C290 implements C294 {
    private float f1772;
    private float f1773;
    private float f1774;
    private float f1775;
    private float f1776;
    private final String f1777;
    private BiConsumer<String, String> f1778;
    private C190.TriConsumer<String, String, String> f1779;

    @Override
    public void drawScreen(int par0, int par1) {
        C441.drawRound(this.f1772, this.f1773, this.f1774, this.f1775, 5.0F, C132.tripleColor(37, this.f1776));
        tenacityBoldFont40.drawString(this.f1777, this.f1772 + 5.0F, this.f1773 + 3.0F, this.getTextColor());
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        if (!C427.isHovering(this.f1772, this.f1773, this.f1774, this.f1775, par0, par1)) {
            C361.INSTANCE.getSideGui().displayForm(null);
        }
    }

    public float getSpacing() {
        return 8.0F;
    }

    public Color getTextColor() {
        return C132.applyOpacity(Color.WHITE, this.f1776);
    }

    public Color getAccentColor() {
        return C132.applyOpacity(C298.getClientColors().getFirst(), this.f1776);
    }

    public abstract void clear();

    public float getX() {
        return this.f1772;
    }

    public float getY() {
        return this.f1773;
    }

    public float getWidth() {
        return this.f1774;
    }

    public float getHeight() {
        return this.f1775;
    }

    public float getAlpha() {
        return this.f1776;
    }

    public String getTitle() {
        return this.f1777;
    }

    public BiConsumer<String, String> getUploadAction() {
        return this.f1778;
    }

    public C190.TriConsumer<String, String, String> getTriUploadAction() {
        return this.f1779;
    }

    public void setX(float par0) {
        this.f1772 = par0;
    }

    public void setY(float par0) {
        this.f1773 = par0;
    }

    public void setWidth(float par0) {
        this.f1774 = par0;
    }

    public void setHeight(float par0) {
        this.f1775 = par0;
    }

    public void setAlpha(float par0) {
        this.f1776 = par0;
    }

    public void setUploadAction(BiConsumer<String, String> par0) {
        this.f1778 = par0;
    }

    public void setTriUploadAction(C190.TriConsumer<String, String, String> par0) {
        this.f1779 = par0;
    }

    public C290(String par0) {
        this.f1777 = par0;
    }
}
