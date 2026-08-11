package dev.tenacity;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C280 extends C453 {
    private final C73 f1694;
    private final HashMap<C41, C148> f1695;
    private final HashMap<C41, C148> f1696;
    private final HashMap<C41, Boolean> f1697;
    private final HashMap<C41, HashMap<String, C148>> f1698;
    private final HashMap<C41, C148> f1699;
    private final HashMap<C41, Boolean> f1700;
    private final HashMap<C61, Float> f1701;
    private final HashMap<C41, HashMap<C297, C148>> f1702;
    private final HashMap<C469, C62> f1703;
    public C41 draggingNumber;
    public float maxScroll = 0.0F;
    private boolean f1704;
    private boolean f1705;
    public boolean typing;

    public C280(C73 par0) {
        this.f1694 = par0;
        this.f1695 = new HashMap<>();
        this.f1699 = new HashMap<>();
        this.f1700 = new HashMap<>();
        this.f1702 = new HashMap<>();
        this.f1701 = new HashMap<>();
        this.f1696 = new HashMap<>();
        this.f1697 = new HashMap<>();
        this.f1698 = new HashMap<>();
        this.f1703 = new HashMap<>();

        for (C41 var3 : par0.getSettingsList()) {
            if (var3 instanceof C297) {
                this.f1695.put(var3, new C326(250, 1.0));
            }

            if (var3 instanceof C216) {
                this.f1699.put(var3, new C326(250, 1.0));
                this.f1700.put(var3, false);
                HashMap var4 = new HashMap();

                for (C297 var6 : ((C216)var3).getBoolSettings()) {
                    var4.put(var6, new C326(250, 1.0));
                }

                this.f1702.put(var3, var4);
            }

            if (var3 instanceof C61) {
                this.f1701.put((C61)var3, 0.0F);
            }

            if (var3 instanceof C53) {
                HashMap var8 = new HashMap();
                this.f1696.put(var3, new C326(250, 1.0));
                this.f1697.put(var3, false);
                C53 var10 = (C53)var3;

                for (String var7 : var10.modes) {
                    var8.put(var7, new C326(250, 1.0));
                }

                this.f1698.put(var3, var8);
            }

            if (var3 instanceof C469) {
                C469 var9 = (C469)var3;
                C62 var11 = new C62(tenacityFont18);
                var11.setText(var9.getString());
                var11.setCursorPositionZero();
                this.f1703.put(var9, var11);
            }
        }
    }

    @Override
    public void initGui() {
        if (this.f1703 != null) {
            for (Entry var2 : this.f1703.entrySet()) {
                ((C62)var2.getValue()).setText(((C469)var2.getKey()).getString());
                ((C62)var2.getValue()).setCursorPositionZero();
            }
        }
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (this.f1703 != null) {
            for (Entry var4 : this.f1703.entrySet()) {
                ((C62)var4.getValue()).keyTyped(par0, par1);
            }
        }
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

    public void handle(int par0, int par1, int par2, C178 par3) {
        this.typing = false;
        if (par3 == C178.RELEASE && par2 == 0) {
            this.draggingNumber = null;
        }

        C179 var5 = C298.getClientColors();
        float var6 = 0.0F;
        float var7 = 22.0F;

        for (C41 var9 : this.f1694.getSettingsList()) {
            if (!var9.cannotBeShown() && !(var9 instanceof C371)) {
                float var10 = this.y + 30.0F + var6 * var7;
                boolean var11 = C427.isHovering(this.x + 5.0F, var10, 130.0F, var7 - 2.0F, par0, par1);
                if (var9 instanceof C297) {
                    C297 var12 = (C297)var9;
                    C148 var13 = this.f1695.get(var9);
                    var13.setDirection(var12.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
                    if (par3 == C178.CLICK && var11 && par2 == 0) {
                        var12.toggle();
                    }

                    int var14 = C132.interpolateColor(
                        new Color(30, 31, 35), (Color)var5.getFirst(), var13.getOutput().floatValue()
                    );
                    tenacityFont16.drawString(
                        var9.name, this.x + 13.0F, var10 + tenacityFont16.getMiddleOfBox(8.0F), -1
                    );
                    GL11.glEnable(3042);
                    C441.drawRound(
                        this.x + 109.0F,
                        var10,
                        18.0F,
                        8.0F,
                        4.0F,
                        C132.interpolateColorC(
                            new Color(30, 31, 35), (Color)var5.getFirst(), var13.getOutput().floatValue()
                        )
                    );
                    GlStateManager.color(1.0F, 1.0F, 1.0F);
                    C335.drawGoodCircle(
                        this.x + 113.0F + 10.0F * var13.getOutput().floatValue(), var10 + 4.0F, 4.0F, -1
                    );
                    var6 -= 0.2F;
                }

                if (var9 instanceof C53) {
                    C53 var27 = (C53)var9;
                    C148 var32 = this.f1696.get(var9);
                    if (par3 == C178.CLICK && var11 && par2 == 1) {
                        this.f1697.put(var9, !this.f1697.get(var9));
                    }

                    float var37 = tenacityFont16.getStringWidth(C18.getLongestModeName(var27.modes));
                    var32.setDirection(this.f1697.get(var9) ? C155.FORWARDS : C155.BACKWARDS);
                    float var15 = 15.0F + var37;
                    float var16 = (var27.modes.size() - 1) * 15;
                    float var17 = this.x + 114.0F - var37 - 1.0F;
                    float var18 = tenacityFont16.getStringWidth(var27.name);
                    float var19 = this.x + 13.0F;
                    if (var18 > var17 - var19) {
                        tenacityFont16.drawWrappedText(
                            var27.name,
                            var19,
                            var10 - tenacityFont16.getMiddleOfBox(12.0F) / 2.0F,
                            -1,
                            var17 - var19,
                            2.0F
                        );
                    } else {
                        tenacityFont16.drawString(var27.name, this.x + 13.0F, var10 + 2.0F, -1);
                    }

                    C441.drawRound(
                        var17,
                        var10 - 1.0F,
                        var15 + 2.0F,
                        12.0F + var16 * var32.getOutput().floatValue(),
                        4.0F,
                        new Color(68, 71, 78)
                    );
                    C441.drawRound(
                        this.x + 114.0F - var37,
                        var10,
                        var15,
                        10.0F + var16 * var32.getOutput().floatValue(),
                        3.0F,
                        new Color(30, 31, 35)
                    );
                    float var20 = this.x + 114.0F - var37 + var15 / 2.0F;
                    C335.resetColor();
                    tenacityFont16.drawCenteredString(
                        var27.getMode(), var20, var10 + tenacityFont16.getMiddleOfBox(10.0F), -1
                    );
                    int var21 = 1;

                    for (String var23 : var27.modes) {
                        if (!var23.equalsIgnoreCase(var27.getMode())) {
                            C148 var24 = this.f1698.get(var27).get(var23);
                            boolean var25 = var32.getDirection().equals(C155.FORWARDS)
                                && C427.isHovering(
                                    this.x + 115.0F - var37, var10 + var21 * 15, var15, 11.0F, par0, par1
                                );
                            if (par3 == C178.CLICK && par2 == 0 && var25) {
                                this.f1697.put(var9, !this.f1697.get(var9));
                                var27.setCurrentMode(var23);
                            }

                            var24.setDirection(var25 ? C155.FORWARDS : C155.BACKWARDS);
                            var24.setDuration(var25 ? 200 : 350);
                            int var26 = C132.interpolateColor(
                                new Color(128, 134, 141), (Color)var5.getSecond(), var24.getOutput().floatValue()
                            );
                            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                            tenacityFont16.drawCenteredString(
                                var23,
                                var20,
                                var10 + 2.0F + var21 * 15 * var32.getOutput().floatValue(),
                                C132.interpolateColor(
                                    new Color(40, 40, 40, 10), new Color(var26), var32.getOutput().floatValue()
                                )
                            );
                            var21++;
                        }
                    }

                    var6 += var16 / var7 * var32.getOutput().floatValue();
                }

                if (var9 instanceof C97) {
                    C97 var28 = (C97)var9;
                    float var33 = var28.isRainbow() ? 100 : 90;
                    C441.drawRound(this.x + 12.0F, var10 - 1.0F, 117.0F, var33, 4.0F, new Color(68, 71, 78));
                    C441.drawRound(this.x + 13.0F, var10, 115.0F, var33 - 2.0F, 3.0F, new Color(30, 31, 35));
                    tenacityFont16.drawCenteredString(var28.name, this.x + 13.0F + 57.5F, var10 + 3.0F, -1);
                    if (var28.isRainbow()) {
                        Color var38 = var28.getColor();
                        int var41 = var38.getRed();
                        int var46 = var38.getGreen();
                        int var51 = var38.getBlue();
                        float[] var55 = Color.RGBtoHSB(var41, var46, var51, null);
                        var28.setHue(var55[0]);
                        var28.setSaturation(var55[1]);
                        var28.setBrightness(var55[2]);
                    }

                    float[] var39 = new float[]{
                        (float)var28.getHue(), (float)var28.getSaturation(), (float)var28.getBrightness()
                    };
                    float var42 = this.x + 17.0F;
                    float var47 = var10 + 15.0F;
                    float var52 = 97.0F;
                    float var56 = 50.0F;
                    if (par2 == 0 && par3 == C178.CLICK) {
                        if (C427.isHovering(var42, var47 + var56 + 3.0F, var52 + 10.0F, 6.0F, par0, par1)) {
                            this.draggingNumber = var9;
                            this.f1704 = true;
                        }

                        if (C427.isHovering(var42, var47, var52, var56, par0, par1)) {
                            this.draggingNumber = var9;
                            this.f1704 = false;
                        }
                    }

                    if (this.draggingNumber != null && this.draggingNumber.equals(var9)) {
                        if (this.f1704) {
                            var28.setHue(Math.min(1.0F, Math.max(0.0F, (par0 - var42) / (var52 + 10.0F))));
                        } else {
                            var28.setBrightness(Math.min(1.0F, Math.max(0.0F, 1.0F - (par1 - var47) / var56)));
                            var28.setSaturation(Math.min(1.0F, Math.max(0.0F, (par0 - var42) / var52)));
                        }
                    }

                    Gui.drawRect2(var42, var47, var52, var56, Color.getHSBColor(var39[0], 1.0F, 1.0F).getRGB());
                    Gui.drawGradientRectSideways2(
                        var42,
                        var47,
                        var52,
                        var56,
                        Color.getHSBColor(var39[0], 0.0F, 1.0F).getRGB(),
                        C132.applyOpacity(Color.getHSBColor(var39[0], 0.0F, 1.0F).getRGB(), 0.0F)
                    );
                    Gui.drawGradientRect2(
                        var42,
                        var47,
                        var52,
                        var56,
                        C132.applyOpacity(Color.getHSBColor(var39[0], 1.0F, 0.0F).getRGB(), 0.0F),
                        Color.getHSBColor(var39[0], 1.0F, 0.0F).getRGB()
                    );
                    float var59 = var47 + var56 * (1.0F - var39[2]);
                    float var63 = var42 + (var52 * var39[1] - 1.0F);
                    var59 = Math.max(Math.min(var47 + var56 - 2.0F, var59), var47);
                    var63 = Math.max(Math.min(var42 + var52 - 2.0F, var63), var42);
                    GL11.glEnable(3042);
                    C335.color(-1);
                    mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/colorpicker2.png"));
                    Gui.drawModalRectWithCustomSizedTexture(var63, var59, 0.0F, 0.0F, 4.0F, 4.0F, 4.0F, 4.0F);
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    Gui.drawRect2(var42 + var52 + 5.0F, var47, 5.0, var56, var28.getColor().getRGB());
                    C335.color(-1);
                    mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/hue.png"));
                    Gui.drawModalRectWithCustomSizedTexture(
                        var42, var47 + var56 + 4.5F, 0.0F, 0.0F, var52 + 10.0F, 4.0F, var52 + 10.0F, 4.0F
                    );
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    Gui.drawRect2(var42 + (var52 + 10.0F) * var39[0], var47 + var56 + 3.5, 1.0, 6.0, -1);
                    tenacityFont14.drawString("Rainbow: ", var42, var47 + var56 + 14.0F, -1);
                    String var67 = var28.isRainbow() ? "Enabled" : "Disabled";
                    float var69 = var42 + tenacityFont14.getStringWidth("Rainbow: ") + 4.0F;
                    float var71 = var47 + var56 + 13.0F;
                    boolean var72 = C427.isHovering(
                        var69,
                        var71,
                        tenacityFont14.getStringWidth(var67) + 4.0F,
                        tenacityFont14.getHeight() + 2,
                        par0,
                        par1
                    );
                    if (par3 == C178.CLICK && var72 && par2 == 0) {
                        var28.setRainbow(!var28.isRainbow());
                    }

                    Color var73 = var28.isRainbow() ? new Color(0, 203, 33) : new Color(203, 0, 33);
                    C441.drawRound(
                        var69,
                        var71,
                        tenacityFont14.getStringWidth(var67) + 4.0F,
                        tenacityFont14.getHeight() + 2,
                        3.0F,
                        var72 ? var73.brighter() : var73
                    );
                    tenacityFont14.drawCenteredString(
                        var67,
                        var69 + (tenacityFont14.getStringWidth(var67) + 4.0F) / 2.0F,
                        var71 + tenacityFont14.getMiddleOfBox(tenacityFont14.getHeight() + 2),
                        -1
                    );
                    if (var28.isRainbow()) {
                        Gui.drawGradientRectSideways2(
                            var42, var71 + 12.0F, var52 + 10.0F, 4.0, Color.WHITE.getRGB(), Color.RED.getRGB()
                        );
                        Gui.drawRect2(var42 + (var52 + 10.0F) * var39[1], var71 + 11.0F, 1.0, 6.0, Color.BLACK.getRGB());
                        boolean var74 = C427.isHovering(var42, var71 + 10.0F, var52 + 10.0F, 6.0F, par0, par1);
                        if (par3 == C178.CLICK && var74 && par2 == 0) {
                            this.f1705 = true;
                            this.draggingNumber = var9;
                        }

                        if (par3 == C178.RELEASE && this.f1705) {
                            this.f1705 = false;
                        }

                        if (this.f1705) {
                            var28.getRainbow()
                                .setSaturation(Math.min(1.0F, Math.max(0.0F, (par0 - var42) / (var52 + 10.0F))));
                        }
                    }

                    var6 = (float)(var6 + (3.5 + (var28.isRainbow() ? 0.5F : 0.0F)));
                }

                if (var9 instanceof C61) {
                    C61 var29 = (C61)var9;
                    tenacityFont16.drawString(var9.name, this.x + 13.0F, var10 + 2.0F, -1);
                    if (par3 == C178.CLICK && var11 && par2 == 0) {
                        this.draggingNumber = var29;
                    }

                    double var34 = var29.getValue();
                    if (this.draggingNumber != null && this.draggingNumber == var9) {
                        float var43 = Math.min(1.0F, Math.max(0.0F, (par0 - (this.x + 14.0F)) / 108.0F));
                        double var48 = var43 * (var29.getMaxValue() - var29.getMinValue()) + var29.getMinValue();
                        var29.setValue(var48);
                    }

                    String var44 = Double.toString(C42.round(var34, 2));
                    tenacityFont16.drawString(
                        var44, this.x + 120.0F - tenacityFont16.getStringWidth(var44), var10 + 2.0F, -1
                    );
                    float var49 = (float)((var34 - var29.getMinValue()) / (var29.getMaxValue() - var29.getMinValue()));
                    C441.drawRound(this.x + 12.0F, var10 + 13.0F, 110.0F, 5.0F, 2.0F, new Color(30, 31, 35));
                    Color var53 = (Color)var5.getFirst();
                    float[] var57 = Color.RGBtoHSB(var53.getRed(), var53.getGreen(), var53.getBlue(), null);
                    float var61 = var57[1] * var49;
                    float var65 = 108.0F;
                    this.f1701.put(var29, (float)C335.animate(var65 * var49, this.f1701.get(var29).floatValue(), 0.1));
                    C441.drawRound(
                        this.x + 13.0F,
                        var10 + 14.0F,
                        Math.max(4.0F, this.f1701.get(var29)),
                        3.0F,
                        1.5F,
                        new Color(Color.HSBtoRGB(var57[0], var61, var57[2]))
                    );
                    var6 = (float)(var6 + 0.5);
                }

                if (var9 instanceof C469) {
                    C469 var30 = (C469)var9;
                    tenacityFont16.drawString(var9.name, this.x + 16.0F, var10 + 1.0F, -1);
                    C62 var35 = this.f1703.get(var30);
                    var35.setBackgroundText("Type here...");
                    var35.setXPosition(this.x + 17.0F);
                    var35.setYPosition(var10 + 12.0F);
                    var35.setWidth(100.0F);
                    var35.setHeight(15.0F);
                    var35.setOutline(new Color(68, 71, 78));
                    var35.setFill(new Color(30, 31, 35));
                    var30.setString(var35.getText());
                    if (par3 == C178.CLICK) {
                        var35.mouseClicked(par0, par1, par2);
                    }

                    if (!this.typing) {
                        this.typing = var35.isFocused();
                    }

                    var35.drawTextBox();
                    var6 += 0.5F;
                }

                if (var9 instanceof C216) {
                    C148 var31 = this.f1699.get(var9);
                    C216 var36 = (C216)var9;
                    if (par3 == C178.CLICK && var11 && par2 == 1) {
                        this.f1700.put(var9, !this.f1700.get(var9));
                    }

                    var31.setDirection(this.f1700.get(var9) ? C155.FORWARDS : C155.BACKWARDS);
                    float var40 = var36.getBoolSettings().size() * 15;
                    float var45 = var40 * var31.getOutput().floatValue();
                    C335.renderRoundedRect(
                        this.x + 11.5F, var10 - 4.5F, 118.0F, 19.0F + var45, 4.0F, new Color(68, 71, 78).getRGB()
                    );
                    C335.renderRoundedRect(
                        this.x + 13.0F, var10 - 3.0F, 115.0F, 16.0F + var45, 3.0F, new Color(30, 31, 35).getRGB()
                    );
                    tenacityFont16.drawCenteredString(
                        var36.name, this.x + 70.5F, var10 - 3.0F + 8.0F - tenacityFont16.getHeight() / 2.0F, -1
                    );
                    int var50 = 1;

                    for (C297 var58 : var36.getBoolSettings()) {
                        C148 var62 = this.f1702.get(var36).get(var58);
                        boolean var66 = var31.getDirection().equals(C155.FORWARDS)
                            && C427.isHovering(
                                this.x + 17.0F,
                                var10 + var50 * 15,
                                tenacityFont16.getStringWidth(var58.name) + 13.0F,
                                11.0F,
                                par0,
                                par1
                            );
                        if (par3 == C178.CLICK && par2 == 0 && var66) {
                            var36.getSetting(var58.name).toggle();
                        }

                        var62.setDirection(var66 ? C155.FORWARDS : C155.BACKWARDS);
                        Color var68 = var58.isEnabled() ? (Color)var5.getSecond() : new Color(128, 134, 141);
                        int var70 = C132.interpolateColor(var68, var68.brighter(), var62.getOutput().floatValue());
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        C335.drawGoodCircle(
                            this.x + 20.0F,
                            var10 + 5.0F + var50 * 15 * var31.getOutput().floatValue(),
                            2.0F,
                            C132.interpolateColor(
                                new Color(40, 40, 40, 10), new Color(var70), var31.getOutput().floatValue()
                            )
                        );
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        tenacityFont16.drawString(
                            var58.name,
                            this.x + 28.0F,
                            var10 + 2.0F + var50 * 15 * var31.getOutput().floatValue(),
                            C132.interpolateColor(
                                new Color(40, 40, 40, 10), new Color(var70), var31.getOutput().floatValue()
                            )
                        );
                        var50++;
                    }

                    var6 += var40 / var7 * var31.getOutput().floatValue();
                }

                var6++;
            }
        }

        this.maxScroll = var6 * var7;
    }
}
