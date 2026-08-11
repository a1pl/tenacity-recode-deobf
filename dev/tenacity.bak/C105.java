package dev.tenacity;

import java.awt.Color;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C105 implements C294 {
    private final C73 f624;
    private final HashMap<C61, Float> f625 = new HashMap<>();
    private final HashMap<C469, C62> f626 = new HashMap<>();
    private final HashMap<C97, C148> f627 = new HashMap<>();
    private final HashMap<C53, C148> f628 = new HashMap<>();
    private final HashMap<C216, C148> f629 = new HashMap<>();
    public float size;
    public Color actualColor;
    public float x;
    public float y;
    public float rectWidth;
    public C41 draggingNumber;
    private boolean f630;
    private boolean f631;
    public boolean typing;

    public C105(C73 par0) {
        this.f624 = par0;

        for (C41 var3 : par0.getSettingsList()) {
            if (var3 instanceof C61) {
                this.f625.put((C61)var3, 0.0F);
            }

            if (var3 instanceof C469) {
                C469 var4 = (C469)var3;
                C62 var5 = new C62(tenacityFont14);
                var5.setText(var4.getString());
                var5.setCursorPositionZero();
                this.f626.put(var4, var5);
            }

            if (var3 instanceof C97) {
                C97 var6 = (C97)var3;
                C148 var9 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
                this.f627.put(var6, var9);
            }

            if (var3 instanceof C53) {
                C53 var7 = (C53)var3;
                C148 var10 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
                this.f628.put(var7, var10);
            }

            if (var3 instanceof C216) {
                C216 var8 = (C216)var3;
                C148 var11 = new C326(250, 1.0).setDirection(C155.BACKWARDS);
                this.f629.put(var8, var11);
            }
        }
    }

    @Override
    public void initGui() {
        for (Entry var2 : this.f626.entrySet()) {
            ((C62)var2.getValue()).setText(((C469)var2.getKey()).getString());
            ((C62)var2.getValue()).setCursorPositionZero();
        }
    }

    @Override
    public void keyTyped(char par0, int par1) {
        for (Entry var4 : this.f626.entrySet()) {
            ((C62)var4.getValue()).keyTyped(par0, par1);
        }
    }

    public void handle(int par0, int par1, int par2, C178 par3) {
        this.typing = false;
        float var5 = 16.0F;
        float var6 = 0.0F;
        Color var7 = this.actualColor;
        Color var8 = new Color(64, 68, 75);

        for (C41 var10 : this.f624.getSettingsList()) {
            if (!var10.cannotBeShown() && !(var10 instanceof C371)) {
                float var11 = this.y + var6 * var5;
                float var12 = (float)C42.roundToHalf(this.y + tenacityFont16.getMiddleOfBox(var5) + var6 * var5);
                if (var10 instanceof C61) {
                    C61 var13 = (C61)var10;
                    tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
                    String var14 = String.valueOf(C42.round(var13.getValue(), 2));
                    var14 = var14.contains(".") ? var14.replaceAll("0*$", "").replaceAll("\\.$", "") : var14;
                    String var15 = Double.toString(C42.round(var13.getMaxValue(), 2));
                    float var16 = tenacityFont14.getStringWidth(var15);
                    Gui.drawRect2(
                        this.x + this.rectWidth - (var16 + 7.0F), var11 + 4.0F, var16 + 4.0F, 8.0, var8.getRGB()
                    );
                    tenacityFont14.drawCenteredString(
                        var14, this.x + this.rectWidth - (var16 + 5.0F) + var16 / 2.0F, var11 + 6.0F, -1
                    );
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    float var17 = 50.0F;
                    float var18 = 2.0F;
                    float var19 = this.x + this.rectWidth - (var16 + 4.0F + 10.0F + var17);
                    float var20 = var11 + var5 / 2.0F - var18 / 2.0F;
                    float var21 = 1.0F;
                    boolean var22 = C427.isHovering(var19, var20 - 2.0F, var17, var18 + 4.0F, par0, par1);
                    if (par3 == C178.RELEASE) {
                        this.draggingNumber = null;
                    }

                    if (par3 == C178.CLICK && var22 && par2 == 0) {
                        this.draggingNumber = var13;
                    }

                    double var23 = var13.getValue();
                    if (this.draggingNumber != null && this.draggingNumber == var10) {
                        float var25 = Math.min(1.0F, Math.max(0.0F, (par0 - var19) / var17));
                        double var26 = var25 * (var13.getMaxValue() - var13.getMinValue()) + var13.getMinValue();
                        var13.setValue(var26);
                    }

                    float var90 = (float)((var23 - var13.getMinValue()) / (var13.getMaxValue() - var13.getMinValue()));
                    this.f625.put(var13, (float)C335.animate(var17 * var90, this.f625.get(var13).floatValue(), 0.1));
                    Gui.drawRect2(var19, var20, var17, var18, var8.getRGB());
                    Gui.drawRect2(var19, var20, Math.max(3.0F, this.f625.get(var13)), var18, var7.getRGB());
                    float var93 = 1.5F;
                    float var27 = 6.0F;
                    C335.resetColor();
                    Gui.drawRect2(
                        var19 + Math.max(3.0F, this.f625.get(var13)),
                        var20 + var18 / 2.0F - var27 / 2.0F,
                        var93,
                        var27,
                        -1
                    );
                }

                if (var10 instanceof C297) {
                    C297 var37 = (C297)var10;
                    tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
                    boolean var43 = var37.isEnabled();
                    float var48 = 10.0F;
                    float var53 = this.x + this.rectWidth - (var48 + 6.0F);
                    float var58 = var11 + var5 / 2.0F - var48 / 2.0F;
                    boolean var63 = C427.isHovering(var53 - 2.0F, var58 - 2.0F, var48 + 4.0F, var48 + 4.0F, par0, par1);
                    if (par3 == C178.CLICK && var63 && par2 == 0) {
                        var37.toggle();
                    }

                    Color var68 = var43 ? var7 : var8.brighter();
                    Gui.drawRect2(var53, var58, var48, var48, var68.getRGB());
                    Gui.drawRect2(var53 + 0.5F, var58 + 0.5F, var48 - 1.0F, var48 - 1.0F, var8.getRGB());
                    if (var37.isEnabled()) {
                        iconFont16.drawCenteredString(
                            "o", var53 + var48 / 2.0F, var58 + iconFont16.getMiddleOfBox(var48) + 0.5F, Color.WHITE
                        );
                    }
                }

                if (var10 instanceof C97) {
                    C97 var38 = (C97)var10;
                    C148 var44 = this.f627.get(var38);
                    tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
                    float var49 = 20.0F;
                    boolean var54 = C427.isHovering(
                        this.x + this.rectWidth - (var49 + 5.0F), var12 - 1.0F, var49, 6.0F, par0, par1
                    );
                    if (var54 && par2 == 1 && par3 == C178.CLICK) {
                        var44.changeDirection();
                    }

                    Gui.drawRect2(
                        this.x + this.rectWidth - (var49 + 5.0F),
                        var12 - 1.0F,
                        var49,
                        6.0,
                        var54 ? C132.darker(var38.getColor(), 0.7F).getRGB() : var38.getColor().getRGB()
                    );
                    if (var44.isDone() && var44.getDirection().equals(C155.FORWARDS) || !var44.isDone()) {
                        if (var38.isRainbow()) {
                            Color var59 = var38.getColor();
                            int var64 = var59.getRed();
                            int var69 = var59.getGreen();
                            int var73 = var59.getBlue();
                            float[] var77 = Color.RGBtoHSB(var64, var69, var73, null);
                            var38.setHue(var77[0]);
                            var38.setSaturation(var77[1]);
                            var38.setBrightness(var77[2]);
                        }

                        float[] var60 = new float[]{
                            (float)var38.getHue(), (float)var38.getSaturation(), (float)var38.getBrightness()
                        };
                        float var65 = this.x + 5.0F;
                        float var70 = var11 + 20.0F;
                        float var74 = 115.0F;
                        float var78 = 10.0F + 35.0F * var44.getOutput().floatValue();
                        if (par3 == C178.CLICK && par2 == 0) {
                            if (C427.isHovering(var65 + var74 + 5.0F, var70, 5.0F, var78, par0, par1)) {
                                this.draggingNumber = var10;
                                this.f630 = true;
                            }

                            if (C427.isHovering(var65, var70, var74, var78, par0, par1)) {
                                this.draggingNumber = var10;
                                this.f630 = false;
                            }
                        }

                        if (par3 == C178.RELEASE) {
                            this.draggingNumber = null;
                        }

                        if (this.draggingNumber != null && this.draggingNumber.equals(var10)) {
                            if (this.f630) {
                                var38.setHue(Math.min(1.0F, Math.max(0.0F, (par1 - var70) / var78)));
                            } else {
                                var38.setBrightness(Math.min(1.0F, Math.max(0.0F, 1.0F - (par1 - var70) / var78)));
                                var38.setSaturation(Math.min(1.0F, Math.max(0.0F, (par0 - var65) / var74)));
                            }
                        }

                        int var82 = C132.applyOpacity(
                            Color.getHSBColor(var60[0], 1.0F, 1.0F).getRGB(), var44.getOutput().floatValue()
                        );
                        int var85 = C132.applyOpacity(
                            Color.getHSBColor(var60[0], 0.0F, 1.0F).getRGB(), var44.getOutput().floatValue()
                        );
                        int var24 = C132.applyOpacity(
                            Color.getHSBColor(var60[0], 1.0F, 0.0F).getRGB(), var44.getOutput().floatValue()
                        );
                        int var91 = C132.applyOpacity(
                            Color.getHSBColor(var60[0], 0.0F, 0.0F).getRGB(), var44.getOutput().floatValue()
                        );
                        Gui.drawRect2(var65, var70, var74, var78, var82);
                        Gui.drawGradientRectSideways2(
                            var65,
                            var70,
                            var74,
                            var78,
                            var85,
                            C132.applyOpacity(Color.getHSBColor(var60[0], 0.0F, 1.0F).getRGB(), 0.0F)
                        );
                        Gui.drawGradientRect2(
                            var65,
                            var70,
                            var74,
                            var78,
                            C132.applyOpacity(Color.getHSBColor(var60[0], 1.0F, 0.0F).getRGB(), 0.0F),
                            var24
                        );
                        int var94 = C132.applyOpacity(var8.getRGB(), var44.getOutput().floatValue());
                        int var96 = C132.applyOpacity(-1, var44.getOutput().floatValue());
                        float var28 = tenacityFont14.getStringWidth("R: 255") + 6.0F;
                        Gui.drawRect2(var65, var70 + var78 + 4.0F, var28, 8.0, var94);
                        Gui.drawRect2(var65 + var28 + 5.0F, var70 + var78 + 4.0F, var28, 8.0, var94);
                        Gui.drawRect2(var65 + var28 * 2.0F + 10.0F, var70 + var78 + 4.0F, var28, 8.0, var94);
                        int var29 = new Color(255, 0, 0, (int)(255.0F * var44.getOutput().floatValue())).getRGB();
                        int var30 = new Color(0, 255, 0, (int)(255.0F * var44.getOutput().floatValue())).getRGB();
                        int var31 = new Color(0, 0, 255, (int)(255.0F * var44.getOutput().floatValue())).getRGB();
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        tenacityFont14.drawCenteredString(
                            "R§f: " + var38.getColor().getRed(),
                            var65 + 2.5F + var49 / 2.0F,
                            var70 + var78 + 6.0F,
                            var29
                        );
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        tenacityFont14.drawCenteredString(
                            "G§f: " + var38.getColor().getGreen(),
                            var65 + var28 + 5.0F + var28 / 2.0F,
                            var70 + var78 + 6.0F,
                            var30
                        );
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        tenacityFont14.drawCenteredString(
                            "B§f: " + var38.getColor().getBlue(),
                            var65 + var28 * 2.0F + 12.5F + var49 / 2.0F,
                            var70 + var78 + 6.0F,
                            var31
                        );
                        float var32 = var65 + var28 * 2.0F + 10.0F + var28 + 3.0F;
                        tenacityFont14.drawString("Rainbow: ", var32, var70 + var78 + 6.0F, var96);
                        float var33 = var44.getOutput().floatValue();
                        C441.drawRound(
                            var32 + tenacityFont14.getStringWidth("Rainbow: ") + 4.0F,
                            var70 + var78 + 5.5F,
                            6.0F,
                            6.0F,
                            2.5F,
                            C132.applyOpacity(var38.isRainbow() ? this.actualColor : var8, var33)
                        );
                        if (par3 == C178.CLICK
                            && par2 == 0
                            && C427.isHovering(
                                var32 + tenacityFont14.getStringWidth("Rainbow: ") + 3.0F,
                                var70 + var78 + 5.0F,
                                7.0F,
                                7.0F,
                                par0,
                                par1
                            )) {
                            var38.setRainbow(!var38.isRainbow());
                        }

                        float var34 = var70 + var78 * (1.0F - var60[2]);
                        float var35 = var65 + (var74 * var60[1] - 1.0F);
                        var34 = Math.max(Math.min(var70 + var78 - 2.0F, var34), var70);
                        var35 = Math.max(Math.min(var65 + var74 - 2.0F, var35), var65);
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        GL11.glEnable(3042);
                        C335.color(var96);
                        mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/colorpicker2.png"));
                        Gui.drawModalRectWithCustomSizedTexture(var35, var34, 0.0F, 0.0F, 4.0F, 4.0F, 4.0F, 4.0F);
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        C335.color(var96);
                        mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/hue2.png"));
                        Gui.drawModalRectWithCustomSizedTexture(
                            var65 + var74 + 5.0F, var70, 0.0F, 0.0F, 5.0F, var78, 5.0F, var78
                        );
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        Gui.drawRect2(var65 + var74 + 5.0F, var70 + var78 * var60[0], 5.0, 1.0, var96);
                        if (var38.isRainbow()) {
                            Gui.drawGradientRect2(var65 + var74 + 15.0F, var70, 5.0, var78, var96, Color.RED.getRGB());
                            Gui.drawRect2(
                                var65 + var74 + 15.0F, var70 + var78 * var60[1], 5.0, 1.0, Color.BLACK.getRGB()
                            );
                            boolean var36 = C427.isHovering(var65 + var74 + 15.0F, var70, 5.0F, var78, par0, par1);
                            if (par3 == C178.CLICK && par2 == 0 && var36) {
                                this.f631 = true;
                                this.draggingNumber = var10;
                            }

                            if (par3 == C178.RELEASE && this.f631) {
                                this.f631 = false;
                                this.draggingNumber = null;
                            }

                            if (this.f631) {
                                var38.getRainbow()
                                    .setSaturation(Math.min(1.0F, Math.max(0.0F, (par1 - var70) / var78)));
                            }
                        }
                    }

                    var6 += 4.0F * var44.getOutput().floatValue();
                }

                if (var10 instanceof C469) {
                    C469 var39 = (C469)var10;
                    C335.resetColor();
                    tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
                    C62 var45 = this.f626.get(var39);
                    float var50 = 60.0F;
                    float var55 = 10.0F;
                    var45.setBackgroundText("Type Here...");
                    var45.setXPosition(this.x + this.rectWidth - (var50 + 5.0F));
                    var45.setYPosition(var11 + var5 / 2.0F - var55 / 2.0F);
                    var45.setWidth(var50);
                    var45.setHeight(var55);
                    var45.setDrawingBackground(false);
                    if (par3 == C178.CLICK) {
                        var45.mouseClicked(par0, par1, par2);
                    }

                    var45.drawTextBox();
                    this.typing = var45.isFocused();
                    var39.setString(var45.getText());
                }

                if (var10 instanceof C53) {
                    C53 var40 = (C53)var10;
                    tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
                    float var46 = tenacityFont14.getStringWidth(C18.getLongestModeName(var40.modes)) + 10.0F;
                    float var51 = 10.0F;
                    float var56 = var11 + var5 / 2.0F - var51 / 2.0F;
                    boolean var61 = C427.isHovering(
                        this.x + this.rectWidth - (var46 + 5.0F), var56, var46, var51, par0, par1
                    );
                    C148 var66 = this.f628.get(var40);
                    if (!var66.isDone() || var66.getDirection().equals(C155.FORWARDS)) {
                        Color var71 = C132.darker(var8, 0.8F);
                        Gui.drawRect2(
                            this.x + this.rectWidth - (var46 + 5.0F),
                            var56 + var51,
                            var46,
                            (var40.modes.size() - 1) * var51 * var66.getOutput().floatValue(),
                            var71.getRGB()
                        );
                        float var75 = 0.0F;

                        for (String var83 : var40.modes) {
                            if (!var83.equals(var40.getMode())) {
                                float var86 = var56
                                    + 3.5F
                                    + 6.0F * var66.getOutput().floatValue()
                                    + tenacityFont14.getMiddleOfBox(var51)
                                    + var75;
                                boolean var88 = C427.isHovering(
                                        this.x + this.rectWidth - (var46 + 5.0F),
                                        var86 - tenacityFont14.getMiddleOfBox(var51),
                                        var46,
                                        var51,
                                        par0,
                                        par1
                                    )
                                    && var66.isDone();
                                if (var88 && par2 == 0 && par3 == C178.CLICK) {
                                    var40.setCurrentMode(var83);
                                    var66.setDirection(C155.BACKWARDS);
                                    return;
                                }

                                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                                Gui.drawRect2(
                                    this.x + this.rectWidth - (var46 + 5.0F),
                                    var86 - tenacityFont14.getMiddleOfBox(var51),
                                    var46,
                                    var51,
                                    C132.applyOpacity(var88 ? var7 : var71, var66.getOutput().floatValue()).getRGB()
                                );
                                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                                tenacityFont14.drawString(
                                    var83,
                                    this.x + this.rectWidth - (var46 + 3.0F),
                                    var86,
                                    C132.applyOpacity(-1, var66.getOutput().floatValue())
                                );
                                var75 += var51 * var66.getOutput().floatValue();
                            }
                        }
                    }

                    Gui.drawRect2(this.x + this.rectWidth - (var46 + 5.0F), var56, var46, var51, var8.getRGB());
                    tenacityFont14.drawString(
                        var40.getMode(),
                        this.x + this.rectWidth - (var46 + 5.0F) + 2.0F,
                        var56 + tenacityFont14.getMiddleOfBox(var51),
                        -1
                    );
                    if (var61 && par2 == 1 && par3 == C178.CLICK) {
                        var66.changeDirection();
                    }

                    C335.drawClickGuiArrow(
                        this.x + this.rectWidth - 11.0F, var56 + var51 / 2.0F - 1.0F, 4.0F, var66, -1
                    );
                    var6 += (2.0F + (var40.modes.size() - 1) * var51) / var5 * var66.getOutput().floatValue();
                }

                if (var10 instanceof C216) {
                    C216 var41 = (C216)var10;
                    C148 var47 = this.f629.get(var41);
                    tenacityFont16.drawString(var10.name, this.x + 5.0F, var12, -1);
                    float var52 = 65.0F;
                    float var57 = 10.0F;
                    float var62 = var11 + var5 / 2.0F - var57 / 2.0F;
                    Collection var67 = var41.getBoolSettings();
                    int var72 = var67.size();
                    int var76 = (int)var67.stream().filter(C297::isEnabled).count();
                    if (!var47.isDone() || var47.getDirection().equals(C155.FORWARDS)) {
                        Color var80 = C132.darker(var8, 0.9F);
                        Gui.drawRect2(
                            this.x + this.rectWidth - (var52 + 5.0F),
                            var62 + var57,
                            var52,
                            (1.0F + var72 * var57) * var47.getOutput().floatValue(),
                            var80.getRGB()
                        );
                        float var84 = 0.0F;

                        for (C297 var89 : var67) {
                            boolean var92 = var89.isEnabled();
                            float var95 = var62
                                + 4.0F
                                + 7.0F * var47.getOutput().floatValue()
                                + tenacityFont14.getMiddleOfBox(var57)
                                + var84;
                            boolean var97 = C427.isHovering(
                                this.x + this.rectWidth - (var52 + 5.0F),
                                var95 - tenacityFont14.getMiddleOfBox(var57),
                                var52,
                                var57,
                                par0,
                                par1
                            );
                            if (var97 && par2 == 0 && par3 == C178.CLICK) {
                                var89.toggle();
                            }

                            Color var98 = var92 ? var7 : var80;
                            int var99 = var97 ? C132.darker(var98, 0.8F).getRGB() : var98.getRGB();
                            C335.resetColor();
                            Gui.drawRect2(
                                this.x + this.rectWidth - (var52 + 5.0F),
                                var95 - tenacityFont14.getMiddleOfBox(var57),
                                var52,
                                var57,
                                C132.applyOpacity(var99, var47.getOutput().floatValue())
                            );
                            C335.resetColor();
                            tenacityFont14.drawString(
                                var89.name,
                                this.x + this.rectWidth - (var52 + 2.0F),
                                var95,
                                C132.applyOpacity(-1, var47.getOutput().floatValue())
                            );
                            var84 += var57 * var47.getOutput().floatValue();
                        }
                    }

                    Gui.drawRect2(this.x + this.rectWidth - (var52 + 5.0F), var62, var52, var57, var8.getRGB());
                    tenacityFont14.drawCenteredString(
                        var76 + "/" + var72 + " enabled",
                        this.x + this.rectWidth - (var52 + 5.0F) + var52 / 2.0F,
                        var62 + tenacityFont14.getMiddleOfBox(var57),
                        -1
                    );
                    boolean var81 = C427.isHovering(
                        this.x + this.rectWidth - (var52 + 5.0F), var62, var52, var57, par0, par1
                    );
                    if (var81 && par2 == 1 && par3 == C178.CLICK) {
                        var47.changeDirection();
                    }

                    C335.drawClickGuiArrow(
                        this.x + this.rectWidth - 11.0F, var62 + var57 / 2.0F - 1.0F, 4.0F, var47, -1
                    );
                    var6 += (2.0F + var41.getBoolSettings().size() * var57) / var5 * var47.getOutput().floatValue();
                }

                var6++;
            }
        }

        this.size = var6 * var5;
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.handle(par0, par1, -1, C178.DRAW);
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        this.handle(par0, par1, par2, C178.CLICK);
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        this.handle(par0, par1, par2, C178.RELEASE);
    }
}
