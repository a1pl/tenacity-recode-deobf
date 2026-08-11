package dev.tenacity;

import java.awt.Color;

public class C90 extends C114<C297> {
    private final C148 f533 = new C326(250, 1.0, C155.BACKWARDS);
    private final C148 f534 = new C326(250, 1.0, C155.BACKWARDS);

    public C90(C297 par0) {
        super(par0);
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.f533.setDirection(this.getSetting().isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
        C335.resetColor();
        tenacityFont16.drawString(
            this.getSetting().name,
            this.x + 5.0F,
            this.y + tenacityFont16.getMiddleOfBox(this.height),
            C132.applyOpacity(this.textColor, 0.5F + 0.5F * this.f533.getOutput().floatValue())
        );
        float var3 = 17.0F;
        float var4 = 7.0F;
        float var5 = this.x + this.width - (var3 + 5.5F);
        float var6 = this.y + this.height / 2.0F - var4 / 2.0F;
        boolean var7 = C427.isHovering(var5 - 2.0F, var6 - 2.0F, var3 + 4.0F, var4 + 4.0F, par0, par1);
        this.f534.setDirection(var7 ? C155.FORWARDS : C155.BACKWARDS);
        Color var8 = C132.applyOpacity(this.clientColors.getSecond(), this.alpha);
        Color var9 = C132.interpolateColorC(
            this.settingRectColor.brighter().brighter(), var8, this.f533.getOutput().floatValue()
        );
        var9 = C132.interpolateColorC(var9, C132.brighter(var9, 0.8F), this.f534.getOutput().floatValue());
        C335.resetColor();
        C441.drawRound(var5, var6, var3, var4, 3.0F, var9);
        C335.resetColor();
        C441.drawRound(
            this.x + this.width - (var3 + 4.0F) + (var3 - 8.0F) * this.f533.getOutput().floatValue(),
            this.y + tenacityFont16.getMiddleOfBox(this.height) + 0.5F,
            5.0F,
            5.0F,
            2.0F,
            this.textColor
        );
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        float var4 = 17.0F;
        float var5 = 7.0F;
        float var6 = this.x + this.width - (var4 + 5.5F);
        float var7 = this.y + this.height / 2.0F - var5 / 2.0F;
        boolean var8 = C427.isHovering(var6 - 2.0F, var7 - 2.0F, var4 + 4.0F, var5 + 4.0F, par0, par1);
        if (this.isClickable(var7 + var5) && var8 && par2 == 0) {
            this.getSetting().toggle();
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
