package dev.tenacity;

import org.lwjgl.input.Keyboard;

public class C264 extends C114<C61> {
    private final C148 f1587 = new C326(250, 1.0, C155.BACKWARDS);
    private final C179<C148, C148> f1588 = C179.of(new C326(250, 1.0), new C326(250, 1.0));
    private boolean f1589;
    private final C459 f1590 = new C459();
    public float clickCountAdd = 0.0F;
    private boolean f1591;

    public C264(C61 par0) {
        super(par0);
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (this.f1591) {
            Keyboard.enableRepeatEvents(true);
            double var3 = this.getSetting().getIncrement();
            switch (par1) {
                case 203:
                    this.getSetting().setValue(this.getSetting().getValue() - var3);
                    break;
                case 205:
                    this.getSetting().setValue(this.getSetting().getValue() + var3);
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        C61 var3 = this.getSetting();
        String var4 = String.valueOf(C42.round(this.getSetting().getValue(), 2));
        var4 = var4.contains(".") ? var4.replaceAll("0*$", "").replaceAll("\\.$", "") : var4;
        float var5 = this.x + 5.0F;
        float var6 = this.width - 10.0F;
        float var7 = this.y + 13.0F;
        float var8 = 3.0F;
        this.f1588.getFirst().setDirection(this.f1589 ? C155.BACKWARDS : C155.FORWARDS);
        this.f1588.getSecond().setDirection(this.f1591 && !this.f1589 ? C155.FORWARDS : C155.BACKWARDS);
        boolean var9 = C427.isHovering(var5, var7 - 2.0F, var6, var8 + 4.0F, par0, par1);
        this.f1587.setDirection(!var9 && !this.f1589 ? C155.BACKWARDS : C155.FORWARDS);
        float var10 = this.f1588.getFirst().getOutput().floatValue();
        float var11 = tenacityFont16.getStringWidth(var3.name) - tenacityFont16.getStringWidth(": " + var4);
        tenacityFont16.drawString(
            ": §l" + var4,
            var5 + var11 + tenacityFont16.getStringWidth(": " + var4) * var10,
            this.y + 2.0F,
            C132.applyOpacity(this.textColor, var10)
        );
        String var12 = "You can use arrow keys";
        tenacityFont14.drawCenteredString(
            var12,
            this.x + this.width / 2.0F,
            var7 + var8 + 4.5F,
            C132.applyOpacity(-1, this.f1588.getSecond().getOutput().floatValue() * 0.25F)
        );
        tenacityFont16.drawString(var3.name, var5, this.y + 2.0F, this.textColor);
        C441.drawRound(
            var5,
            var7,
            var6,
            var8,
            1.5F,
            C132.brighter(this.settingRectColor, 0.7F - 0.2F * this.f1587.getOutput().floatValue())
        );
        double var13 = var3.getValue();
        if (this.f1589) {
            float var15 = Math.min(1.0F, Math.max(0.0F, (par0 - var5) / var6));
            double var16 = C42.interpolate(var3.getMinValue(), var3.getMaxValue(), var15);
            var3.setValue(var16);
        }

        float var24 = (float)((var13 - var3.getMinValue()) / (var3.getMaxValue() - var3.getMinValue()));
        this.f1590.animate(var6 * var24, 20);
        float var25 = this.f1590.getOutput();
        C441.drawRound(var5, var7, var25, var8, 1.5F, this.clientColors.getSecond());
        float var17 = 7.0F;
        C441.drawRound(
            var5 + var25 - var17 / 2.0F,
            var7 - (var17 / 4.0F + 0.5F),
            var17,
            var17,
            var17 / 2.0F - 0.5F,
            this.settingRectColor
        );
        var17 = 5.0F;
        C441.drawRound(
            var5 + var25 - var17 / 2.0F, var7 - var17 / 4.0F, var17, var17, var17 / 2.0F - 0.5F, this.textColor
        );
        float var18 = 1.0F - this.f1588.getFirst().getOutput().floatValue();
        float var19 = tenacityFont14.getStringWidth("§l" + var4) + 4.0F;
        float var20 = Math.max(this.x, 2.0F + (var5 + var25 - var17 / 2.0F) - var19 / 2.0F);
        float var21 = var7 + var8 + 4.0F;
        float var22 = tenacityFont14.getHeight() + 2;
        C441.drawRound(var20, var21, var19, var22, 3.0F, C132.applyOpacity(this.settingRectColor.brighter(), var18));
        tenacityFont14.drawString(
            "§l" + var4,
            var20 + 2.0F,
            var21 + tenacityFont14.getMiddleOfBox(var22),
            C132.applyOpacity(this.textColor, var18)
        );
        this.clickCountAdd = 0.3F * var18 + 0.3F * this.f1588.getSecond().getOutput().floatValue();
        this.countSize = (float)(1.5 + this.clickCountAdd);
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        float var4 = this.x + 5.0F;
        float var5 = this.width - 10.0F;
        float var6 = this.y + this.height / 2.0F + 2.0F;
        float var7 = 3.0F;
        if (!C427.isHovering(this.x, this.y, this.width, this.height, par0, par1)) {
            this.f1591 = false;
        }

        if (this.isClickable(var6 + var7)
            && C427.isHovering(var4, var6 - 2.0F, var5, var7 + 4.0F, par0, par1)
            && par2 == 0) {
            this.f1591 = true;
            this.f1589 = true;
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        if (this.f1589) {
            this.f1589 = false;
        }
    }
}
