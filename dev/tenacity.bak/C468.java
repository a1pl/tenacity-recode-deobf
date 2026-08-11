package dev.tenacity;

import java.awt.Color;

public class C468 extends C114<C53> {
    private final C148 f3055 = new C326(250, 1.0, C155.BACKWARDS);
    private final C148 f3056 = new C326(250, 1.0, C155.BACKWARDS);
    private final C148 f3057 = new C326(250, 1.0, C155.BACKWARDS);
    private boolean f3058;
    public float realHeight;
    public float normalCount;
    private final C459 f3059 = new C459();
    private String f3060 = "";

    public C468(C53 par0) {
        super(par0);
        this.normalCount = 2.0F;
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        C53 var3 = this.getSetting();
        float var4 = 18.0F;
        float var5 = this.y + this.realHeight / 2.0F - var4 / 2.0F + 4.0F;
        float var6 = this.x + 5.0F;
        float var7 = this.width - 10.0F;
        boolean var8 = var3.name.equals("Theme Selection");
        boolean var9 = C427.isHovering(var6, var5, var7, var4, par0, par1);
        this.f3055.setDirection(var9 ? C155.FORWARDS : C155.BACKWARDS);
        this.f3056.setDirection(this.f3058 ? C155.FORWARDS : C155.BACKWARDS);
        Color var10 = C132.interpolateColorC(
            this.settingRectColor.brighter().brighter(),
            this.clientColors.getSecond(),
            0.3F * this.f3055.getOutput().floatValue()
        );
        var10 = C132.interpolateColorC(var10, this.clientColors.getSecond(), this.f3056.getOutput().floatValue());
        Color var11 = C132.interpolateColorC(
            this.settingRectColor.brighter(),
            this.settingRectColor.brighter().brighter(),
            0.5F * this.f3055.getOutput().floatValue() + this.f3056.getOutput().floatValue()
        );
        C441.drawRound(var6, var5, var7, var4, 4.0F, var10);
        C441.drawRound(var6 + 1.0F, var5 + 1.0F, var7 - 2.0F, var4 - 2.0F, 3.0F, var11);
        tenacityFont14.drawString(var3.name, var6 + 1.0F, this.y + 3.0F, this.textColor);
        tenacityFont16.drawString(
            var3.getMode(), var6 + 5.0F, var5 + tenacityFont16.getMiddleOfBox(var4), this.textColor
        );
        if (var8) {
            C359 var12 = C432.getThemeColors(var3.getMode()).apply(C359::of);
            var12.computeFirst(par0x -> C132.applyOpacity(par0x, this.alpha));
            var12.computeSecond(par0x -> C132.applyOpacity(par0x, this.alpha));
            float var13 = 8.0F;
            float var14 = 8.0F;
            float var15 = var4 / 2.0F - var13 / 2.0F;
            float var16 = 3.0F;
            C441.drawRound(
                var6 + 7.5F + tenacityFont16.getStringWidth(var3.getMode()),
                var5 + var15,
                var14,
                var13,
                2.25F,
                (Color)var12.getFirst()
            );
            C441.drawRound(
                var6 + 7.5F + tenacityFont16.getStringWidth(var3.getMode()) + (var16 + var14),
                var5 + var15,
                var14,
                var13,
                2.25F,
                (Color)var12.getSecond()
            );
        }

        C335.resetColor();
        C335.resetColor();
        float var31 = var6 + var7 - 11.0F;
        float var32 = var5 + iconFont20.getMiddleOfBox(var4) + 1.0F;
        float var33 = this.f3056.getOutput().floatValue();
        C335.rotateStart(var31, var32, iconFont20.getStringWidth("z"), iconFont20.getHeight(), 180.0F * var33);
        iconFont20.drawString("z", var6 + var7 - 11.0F, var5 + iconFont20.getMiddleOfBox(var4) + 1.0F, this.textColor);
        C335.rotateEnd();
        if (!this.f3058 && this.f3056.isDone()) {
            this.countSize = 2.0F;
        } else {
            float var34 = 15.0F;
            float var35 = 0.0F;
            float var17 = (var3.modes.size() - 1) * var34;
            float var18 = var5 + var4 + 4.0F;
            float var19 = var6 - 0.25F;
            C441.drawRound(
                var19,
                var18,
                var7,
                Math.max(4.0F, var17 * var33),
                4.0F,
                C132.applyOpacity(this.settingRectColor.brighter(), var33)
            );
            boolean var20 = par1 < var18 || par1 > var18 + var17 || par0 < var19 || par0 > var19 + var7;
            this.f3057.setDirection(var20 ? C155.BACKWARDS : C155.FORWARDS);
            C441.drawRound(
                var19 + 1.5F,
                var18 + 1.5F + this.f3059.getOutput(),
                var7 - 3.0F,
                var34 - 3.0F,
                2.5F,
                C132.applyOpacity(
                    this.settingRectColor.brighter().brighter(), var33 * this.f3057.getOutput().floatValue()
                )
            );

            for (String var22 : var3.modes) {
                if (!var22.equals(var3.getMode())) {
                    boolean var23 = C427.isHovering(var19, var18 + var35 * var34, var7, var34, par0, par1);
                    if (var23) {
                        this.f3060 = var22;
                    }

                    if (var22.equals(this.f3060)) {
                        this.f3059.animate(var35 * var34, 17);
                    }

                    C335.resetColor();
                    tenacityFont16.drawString(
                        var22,
                        var19 + 5.0F,
                        var18
                            + (tenacityFont16.getMiddleOfBox(var34) + var34 * var35)
                                * this.f3056.getOutput().floatValue(),
                        C132.applyOpacity(this.textColor, var33)
                    );
                    if (var8) {
                        C359 var24 = C432.getThemeColors(var22).apply(C359::of);
                        var24.computeFirst(par1x -> C132.applyOpacity(par1x, var33));
                        var24.computeSecond(par1x -> C132.applyOpacity(par1x, var33));
                        float var25 = 8.0F;
                        float var26 = 8.0F;
                        float var27 = 3.0F;
                        float var28 = var34 / 2.0F - var25 / 2.0F;
                        float var29 = var18 + (var28 + var34 * var35) * var33;
                        C441.drawRound(
                            var19 + var7 - (var26 + 4.0F + (var26 + var27)),
                            var29,
                            var26,
                            var25,
                            2.25F,
                            (Color)var24.getFirst()
                        );
                        C441.drawRound(
                            var19 + var7 - (var26 + 4.0F), var29, var26, var25, 2.25F, (Color)var24.getSecond()
                        );
                    }

                    var35++;
                }
            }

            this.countSize = 2.0F
                + (0.25F + var35 * (var34 / (this.realHeight / this.normalCount)))
                    * this.f3056.getOutput().floatValue();
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        C53 var4 = this.getSetting();
        float var5 = 18.0F;
        float var6 = this.y + this.realHeight / 2.0F - var5 / 2.0F + 3.0F;
        float var7 = this.x + 6.0F;
        float var8 = this.width - 10.0F;
        if (this.isClickable(var6 + var5) && C427.isHovering(var7, var6, var8, var5, par0, par1) && par2 == 1) {
            this.f3058 = !this.f3058;
        }

        if (this.f3058) {
            float var9 = 15.0F;
            float var10 = 0.0F;
            float var11 = var6 + var5 + 4.0F;
            float var12 = var7 - 1.0F;

            for (String var14 : var4.modes) {
                if (!var14.equals(var4.getMode())) {
                    boolean var15 = C427.isHovering(var12, var11 + var10 * var9, var8, var9, par0, par1);
                    if (this.isClickable(var11 + var10 * var9 + var9) && var15 && par2 == 0) {
                        var4.setCurrentMode(var14);
                        this.f3058 = false;
                        return;
                    }

                    var10++;
                }
            }
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
