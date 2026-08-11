package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;

public class C85 extends C114<C97> {
    private final C148 f476 = new C326(250, 1.0);
    private final C148 f477 = new C326(250, 1.0);
    private final C148 f478 = new C326(250, 1.0);
    private final C179<C148, C148> f479 = C179.of(new C326(1000, 1.0), new C326(250, 1.0));
    public float realHeight;
    public float openedHeight;
    private boolean f480;
    private final C62 f481 = new C62(C150.tenacityFont16);
    private boolean f482;
    private boolean f483;
    private final C61 f484 = new C61("Speed", 15.0, 40.0, 1.0, 1.0);
    private final C61 f485 = new C61("Saturation", 1.0, 1.0, 0.0, 0.05);
    private List<C264> f486;
    String hexLetters = "abcdef0123456789";

    public C85(C97 par0) {
        super(par0);
        if (par0.isRainbow()) {
            this.f486 = new ArrayList<>();
            this.f486.add(new C264(this.f484));
            this.f486.add(new C264(this.f485));
            this.f484.setValue(par0.getRainbow().getSpeed());
            this.f485.setValue(par0.getRainbow().getSaturation());
        }
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
        char var3 = par0;
        if (!this.hexLetters.contains(Character.toString(par0))) {
            var3 = 167;
        }

        this.f481.keyTyped(var3, par1);
    }

    @Override
    public void drawScreen(int par0, int par1) {
        C97 var3 = this.getSetting();
        this.f477.setDirection(this.f480 ? C155.FORWARDS : C155.BACKWARDS);
        tenacityFont16.drawString(
            var3.name, this.x + 5.0F, this.y + tenacityFont16.getMiddleOfBox(this.realHeight), this.textColor
        );
        float var4 = 4.0F;
        float var5 = 6.5F;
        float var6 = 30.0F;
        float var7 = this.x + this.width - (var6 + var4);
        float var8 = this.y + this.realHeight / 2.0F - var5 / 2.0F;
        float var9 = 3.0F;
        float var10 = this.f477.getOutput().floatValue();
        float var11 = this.y + this.realHeight - 1.0F;
        float var12 = 5.0F
            + (
                !this.f477.finished(C155.FORWARDS) && this.f477.isDone()
                    ? 0.0F
                    : 5.0F * this.f476.getOutput().floatValue()
            );
        var7 = C42.interpolateFloat(var7, this.x + 6.0F, var10);
        var8 = C42.interpolateFloat(var8, var11, var10);
        var6 = C42.interpolateFloat(var6, this.width - 12.0F, var10);
        var5 = C42.interpolateFloat(var5, var12, var10);
        var9 = C42.interpolateFloat(var9, 2.0F, var10);
        boolean var13 = C427.isHovering(var7 - 4.0F, var8 - 4.0F, var6 + 8.0F, var5 + 8.0F, par0, par1);
        this.f476.setDirection(var13 ? C155.FORWARDS : C155.BACKWARDS);
        Color var14 = C132.applyOpacity(var3.getColor(), this.alpha);
        C441.drawRound(
            var7,
            var8,
            var6,
            var5,
            var9,
            C132.interpolateColorC(var14, var14.darker(), this.f476.getOutput().floatValue())
        );
        String var15 = var3.isRainbow() ? "Shift + Click for picker" : "Shift + Click for rainbow";
        tenacityFont14.drawCenteredStringWithShadow(
            var15,
            var7 + var6 / 2.0F,
            var8 + tenacityFont14.getMiddleOfBox(var5),
            C132.applyOpacity(-1, this.f476.getOutput().floatValue() * (var10 * var10))
        );
        this.f478.setDirection(var3.isRainbow() ? C155.FORWARDS : C155.BACKWARDS);
        float var16 = this.f478.getOutput().floatValue();
        float var17 = 0.0F;
        if (this.f480 || !this.f477.isDone()) {
            if (var3.isRainbow()) {
                Color var18 = var3.getColor();
                int var19 = var18.getRed();
                int var20 = var18.getGreen();
                int var21 = var18.getBlue();
                float[] var22 = Color.RGBtoHSB(var19, var20, var21, null);
                var3.setHue(var22[0]);
                var3.setSaturation(var22[1]);
                var3.setBrightness(var22[2]);
            }

            float[] var52 = new float[]{(float)var3.getHue(), (float)var3.getSaturation(), (float)var3.getBrightness()};
            float var54 = this.x + 6.0F;
            float var55 = var11 + var5 + 4.0F;
            float var56 = this.width - 12.0F;
            float var57 = 10.0F + 55.0F * var10 - 20.0F * var16;
            float var23 = 2.0F;
            float var24 = this.alpha * var10;
            if (this.f483) {
                var3.setHue(Math.min(1.0F, Math.max(0.0F, (par0 - var54) / var56)));
            }

            if (this.f482) {
                var3.setBrightness(Math.min(1.0F, Math.max(0.0F, 1.0F - (par1 - var55) / var57)));
                var3.setSaturation(Math.min(1.0F, Math.max(0.0F, (par0 - var54) / var56)));
            }

            Color var25 = C132.applyOpacity(Color.getHSBColor(var52[0], 1.0F, 1.0F), var24);
            C441.drawRound(var54, var55, var56, var57, var23, C132.applyOpacity(var25, var24));
            Color var26 = Color.getHSBColor(var52[0], 0.0F, 1.0F);
            C441.drawGradientHorizontal(
                var54,
                var55,
                var56,
                var57,
                var23 + 0.5F,
                C132.applyOpacity(var26, var24),
                C132.applyOpacity(var26, 0.0F)
            );
            Color var27 = Color.getHSBColor(var52[0], 1.0F, 0.0F);
            C441.drawGradientVertical(
                var54, var55, var56, var57, var23, C132.applyOpacity(var27, 0.0F), C132.applyOpacity(var27, var24)
            );
            float var28 = var55 - 2.0F + var57 * (1.0F - var52[2]);
            float var29 = var54 + (var56 * var52[1] - 1.0F);
            var28 = Math.max(Math.min(var55 + var57 - 2.0F, var28), var55 - 2.0F);
            var29 = Math.max(Math.min(var54 + var56 - 2.0F, var29), var54 - 2.0F);
            Color var30 = C132.applyOpacity(Color.WHITE, var24);
            C335.color(var30.getRGB());
            C261.startBlend();
            C335.drawImage(new ResourceLocation("Tenacity/colorpicker2.png"), var29, var28, 4.0F, 4.0F);
            C261.endBlend();
            float var31 = var55 + var57 + 5.0F;
            float var32 = 4.0F;
            C335.resetColor();
            mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/hue.png"));
            C441.drawRoundTextured(var54, var31, var56, var32, 1.5F, var24);
            float var33 = 6.5F;
            float var34 = var54 + var56 * var52[0] - var33 / 2.0F;
            C441.drawRound(var34, var31 + (var32 / 2.0F - var33 / 2.0F), var33, var33, var33 / 2.0F - 0.5F, var30);
            float var35 = 4.25F;
            float var36 = var33 / 2.0F - var35 / 2.0F;
            C441.drawRound(
                var34 + var36, var31 + (var32 / 2.0F - var35 / 2.0F), var35, var35, var35 / 2.0F - 0.5F, var25
            );
            C148 var37 = this.f479.getSecond();
            var37.setDirection(var3.isRainbow() ? C155.BACKWARDS : var37.getDirection());
            float var38 = var31 + var32 + 4.0F + 5.0F * var37.getOutput().floatValue();
            float var39 = this.height - (var38 - this.y);
            if (!this.f478.finished(C155.FORWARDS)) {
                float var40 = 1.0F - var16;
                var30 = C132.applyOpacity(var30, var40);
                tenacityFont16.drawString("Hex", var54, var38 + tenacityFont16.getMiddleOfBox(var39), var30);
                this.f481.setWidth(50.0F);
                this.f481.setHeight(12.0F);
                this.f481.setXPosition(var54 + (var56 - this.f481.getWidth() - 5.0F));
                this.f481.setYPosition(var38 + var39 / 2.0F - this.f481.getHeight() / 2.0F);
                Color var41 = C132.applyOpacity(this.settingRectColor.brighter(), var10 * var40);
                this.f481.setOutline(var41.brighter().brighter());
                this.f481.setFill(var41);
                this.f481.setTextAlpha(var24 * var40);
                this.f481.setMaxStringLength(6);
                if (!this.f481.isFocused()) {
                    this.f481.setText(var3.getHexCode());
                    var37.setDirection(C155.BACKWARDS);
                } else {
                    try {
                        Color var42 = Color.decode("#" + this.f481.getText());
                        var3.setColor(var42);
                        var37.setDirection(C155.BACKWARDS);
                    } catch (Exception var46) {
                        C148 var43 = this.f479.getFirst();
                        var37.setDirection(C155.FORWARDS);
                        if (var43.isDone()) {
                            var43.changeDirection();
                        }

                        tenacityFont14.drawString(
                            "Invalid Hex Code",
                            this.f481.getXPosition() - 0.5F,
                            var38 - (tenacityFont14.getHeight() - 0.5F),
                            C132.applyOpacity(Color.RED, var43.getOutput().floatValue())
                        );
                    }
                }

                this.f481.drawTextBox();
            }

            if (!this.f478.isDone() || this.f478.finished(C155.FORWARDS)) {
                Color var61 = C132.applyOpacity(Color.WHITE, var24 * var16);
                if (this.f486 != null) {
                    float var62 = this.openedHeight - (var38 - this.y);
                    float var63 = var62 / 2.0F;
                    var17 = 0.0F;
                    int var64 = 0;

                    for (C264 var45 : this.f486) {
                        var45.x = var54 - 3.0F;
                        var45.y = var38 + var64 * var63 + var63 * var17;
                        var45.width = var56 + 6.0F;
                        var45.height = var63;
                        var45.settingRectColor = C132.applyOpacity(this.settingRectColor, var24 * var16);
                        var45.textColor = var61;
                        var45.panelLimitY = this.panelLimitY;
                        var45.clientColors = this.clientColors
                            .apply(
                                (par2, par3) -> C179.of(
                                    C132.applyOpacity(par2, var24 * var16), C132.applyOpacity(par3, var24 * var16)
                                )
                            );
                        var45.alpha = var10 * this.alpha * var16;
                        var45.drawScreen(par0, par1);
                        var64++;
                        var17 += var45.clickCountAdd;
                    }

                    if (var3.isRainbow()) {
                        var3.getRainbow().setSpeed(this.f484.getValue().intValue());
                        var3.getRainbow().setSaturation(this.f485.getValue().floatValue());
                    }
                }
            }
        }

        if (!this.typing) {
            this.typing = this.f481.isFocused();
        }

        C148 var53 = this.f479.getSecond();
        this.openedHeight = this.realHeight * (1.0F + 6.75F * var10);
        this.countSize = 1.0F + 6.75F * var10 + var53.getOutput().floatValue() * 0.25F + Math.max(0.0F, var17 * 2.0F);
    }

    private String m321(C97 par0) {
        Color var2 = par0.getColor();
        return String.format("#%02X%02X%02X", var2.getRed(), var2.getGreen(), var2.getBlue());
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        float var4 = 4.0F;
        float var5 = 6.5F;
        float var6 = 30.0F;
        float var7 = this.x + this.width - (var6 + var4);
        float var8 = this.y + this.realHeight / 2.0F - var5 / 2.0F;
        float var9 = this.y + this.realHeight - 1.0F;
        float var10 = this.f477.getOutput().floatValue();
        var7 = C42.interpolateFloat(var7, this.x + 6.0F, var10);
        var8 = C42.interpolateFloat(var8, var9, var10);
        var6 = C42.interpolateFloat(var6, this.width - 12.0F, var10);
        var5 = C42.interpolateFloat(var5, 5.0F, var10);
        boolean var11 = this.isClickable(var8 + var5)
            && C427.isHovering(var7 - 4.0F, var8 - 4.0F, var6 + 8.0F, var5 + 8.0F, par0, par1);
        if (var11 && par2 == 1) {
            this.f480 = !this.f480;
            this.f481.mouseClicked(par0, par1, par2);
        }

        if (this.f480) {
            if (var11 && par2 == 0 && Keyboard.isKeyDown(42)) {
                this.getSetting().setRainbow(!this.getSetting().isRainbow());
                if (this.getSetting().isRainbow()) {
                    this.f486 = new ArrayList<>();
                    this.f486.add(new C264(this.f484));
                    this.f486.add(new C264(this.f485));
                    this.getSetting().getRainbow().setSpeed(this.f484.getValue().intValue());
                    this.getSetting().getRainbow().setSaturation(this.f485.getValue().floatValue());
                }
            }

            if (this.getSetting().isRainbow() && this.f486 != null) {
                for (C264 var23 : this.f486) {
                    var23.mouseClicked(par0, par1, par2);
                }

                return;
            }

            float var12 = this.x + 6.0F;
            float var13 = var9 + var5 + 4.0F;
            float var14 = this.width - 12.0F;
            float var15 = 10.0F + 55.0F * var10;
            float var16 = 2.0F;
            if (par2 == 0) {
                float var17 = var13 + var15 + 5.0F;
                if (this.isClickable(var17 + 4.0F) && C427.isHovering(var12, var17, var14, 4.0F, par0, par1)) {
                    this.f483 = true;
                }

                if (this.isClickable(var13 + var15) && C427.isHovering(var12, var13, var14, var15, par0, par1)) {
                    this.f482 = true;
                }
            }

            this.f481.mouseClicked(par0, par1, par2);
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        this.f483 = false;
        this.f482 = false;
        if (this.getSetting().isRainbow() && this.f486 != null) {
            for (C264 var5 : this.f486) {
                var5.mouseReleased(par0, par1, par2);
            }
        }
    }
}
