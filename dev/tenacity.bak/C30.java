package dev.tenacity;

import java.awt.Color;

public class C30 implements C294 {
    private float f137;
    private float f138;
    private float f139;
    public Color accentColor;
    public Color textColor = new Color(191, 191, 191);
    private Runnable f140;
    private boolean f141 = true;
    private C215 f142 = iconFont16;
    private final C148 f143 = new C326(250, 1.0);
    private String f144;
    private C24 f145;

    public C30(String par0) {
        this.f144 = par0;
    }

    public C30(String par0, String par1) {
        this.f144 = par0;
        this.f145 = new C24(par1);
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        float var3 = this.f142.getStringWidth(this.f144);
        float var4 = this.f142.getHeight();
        boolean var5 = C165.isHovering(this.f137 - 3.0F, this.f138 - 3.0F, var3 + 6.0F, var4 + 6.0F, par0, par1);
        this.f143.setDirection(var5 ? C155.FORWARDS : C155.BACKWARDS);
        Color var6 = C132.interpolateColorC(this.textColor, this.accentColor, this.f143.getOutput().floatValue());
        this.f142.drawString(this.f144, this.f137, this.f138, C132.applyOpacity(var6, this.f139));
        if (this.f145 != null) {
            C361.INSTANCE.getSideGui().addTooltip(this.f145);
            this.f145.setHovering(var5);
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = C165.isHovering(
            this.f137 - 3.0F,
            this.f138 - 3.0F,
            iconFont16.getStringWidth(this.f144) + 6.0F,
            iconFont16.getHeight() + 6,
            par0,
            par1
        );
        if (this.f141 && par2 == 0 && var4 && this.f140 != null) {
            this.f140.run();
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public float getWidth() {
        return this.f142.getStringWidth(this.f144);
    }

    public float getHeight() {
        return this.f142.getHeight();
    }

    public void setTooltip(String par0) {
        if (this.f145 == null) {
            this.f145 = new C24(par0);
        } else {
            this.f145.setTip(par0);
        }
    }

    public void setX(float par0) {
        this.f137 = par0;
    }

    public void setY(float par0) {
        this.f138 = par0;
    }

    public void setAlpha(float par0) {
        this.f139 = par0;
    }

    public void setAccentColor(Color par0) {
        this.accentColor = par0;
    }

    public void setTextColor(Color par0) {
        this.textColor = par0;
    }

    public void setClickAction(Runnable par0) {
        this.f140 = par0;
    }

    public void setClickable(boolean par0) {
        this.f141 = par0;
    }

    public void setIconFont(C215 par0) {
        this.f142 = par0;
    }

    public void setIcon(String par0) {
        this.f144 = par0;
    }

    public float getX() {
        return this.f137;
    }

    public float getY() {
        return this.f138;
    }

    public float getAlpha() {
        return this.f139;
    }

    public String getIcon() {
        return this.f144;
    }
}
