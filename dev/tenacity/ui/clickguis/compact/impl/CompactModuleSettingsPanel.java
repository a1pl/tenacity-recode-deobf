package dev.tenacity.ui.clickguis.compact.impl;
import dev.tenacity.utils.animations.impl.EaseBackIn;
import dev.tenacity.utils.objects.TextField;


import dev.tenacity.ui.MouseAction;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.animations.impl.EaseOutQuadAnimation;
import dev.tenacity.utils.misc.HoveringUtil;
import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.render.RoundedUtil;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.ui.Screen;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.KeybindSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import dev.tenacity.module.settings.impl.StringSetting;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjglx.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class CompactModuleSettingsPanel implements Screen {
    private final Module f453;
    public Animation settingHeightScissor;
    private final HashMap<KeybindSetting, Animation[]> f454 = new HashMap<>();
    private final HashMap<NumberSetting, Float> f455 = new HashMap<>();
    private final HashMap<NumberSetting, Animation[]> f456 = new HashMap<>();
    private final HashMap<BooleanSetting, Animation[]> f457 = new HashMap<>();
    private final HashMap<ModeSetting, Animation[]> f458 = new HashMap<>();
    private final HashMap<ModeSetting, Boolean> f459 = new HashMap<>();
    private final HashMap<ModeSetting, HashMap<String, Animation>> f460 = new HashMap<>();
    private final HashMap<ColorSetting, Animation[]> f461 = new HashMap<>();
    private final HashMap<MultipleBoolSetting, Animation[]> f462 = new HashMap<>();
    private final HashMap<MultipleBoolSetting, HashMap<BooleanSetting, Animation[]>> f463 = new HashMap<>();
    public Module binding;
    public Setting draggingNumber;
    public float x;
    public float y;
    public float width;
    public float rectHeight;
    public float panelLimitY;
    public int alphaAnimation;
    public double settingSize;
    private final HashMap<StringSetting, TextField> f464 = new HashMap<>();
    private boolean f465;
    private boolean f466;
    private static final String f467 = "o";

    public CompactModuleSettingsPanel(Module par0) {
        this.f453 = par0;

        for (Setting var3 : par0.getSettingsList()) {
            if (var3 instanceof KeybindSetting) {
                this.f454
                    .put((KeybindSetting)var3, new Animation[]{new C75(250, 1.0, Direction.BACKWARDS), new EaseOutQuadAnimation(225, 1.0, Direction.BACKWARDS)});
            }

            if (var3 instanceof NumberSetting) {
                this.f455.put((NumberSetting)var3, 0.0F);
                this.f456
                    .put((NumberSetting)var3, new Animation[]{new EaseOutQuadAnimation(250, 1.0, Direction.BACKWARDS), new EaseOutQuadAnimation(200, 1.0, Direction.BACKWARDS)});
            }

            if (var3 instanceof BooleanSetting) {
                this.f457
                    .put((BooleanSetting)var3, new Animation[]{new EaseOutQuadAnimation(225, 1.0, Direction.BACKWARDS), new EaseOutQuadAnimation(200, 1.0, Direction.BACKWARDS)});
            }

            if (var3 instanceof ModeSetting) {
                ModeSetting var4 = (ModeSetting)var3;
                this.f459.put(var4, false);
                this.f458.put(var4, new Animation[]{new EaseOutQuadAnimation(225, 1.0, Direction.BACKWARDS), new C75(250, 1.0, Direction.BACKWARDS)});
                HashMap var5 = new HashMap();

                for (String var7 : var4.modes) {
                    var5.put(var7, new EaseOutQuadAnimation(225, 1.0, Direction.BACKWARDS));
                }

                this.f460.put(var4, var5);
            }

            if (var3 instanceof ColorSetting) {
                this.f461
                    .put((ColorSetting)var3, new Animation[]{new EaseOutQuadAnimation(250, 1.0, Direction.BACKWARDS), new EaseOutQuadAnimation(250, 1.0, Direction.BACKWARDS)});
            }

            if (var3 instanceof MultipleBoolSetting) {
                MultipleBoolSetting var8 = (MultipleBoolSetting)var3;
                this.f462.put(var8, new Animation[]{new EaseOutQuadAnimation(225, 1.0, Direction.BACKWARDS), new EaseOutQuadAnimation(250, 1.0, Direction.BACKWARDS)});
                HashMap var10 = new HashMap();

                for (BooleanSetting var12 : var8.getBoolSettings()) {
                    var10.put(var12, new Animation[]{new EaseOutQuadAnimation(225, 1.0), new EaseBackIn(300, 1.0, 2.0F)});
                }

                this.f463.put(var8, var10);
            }

            if (var3 instanceof StringSetting) {
                TextField var9 = new TextField(tenacityFont18);
                var9.setText(((StringSetting)var3).getString());
                var9.setCursorPositionZero();
                this.f464.put((StringSetting)var3, var9);
            }
        }
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (this.binding == null) {
            for (Entry var4 : this.f464.entrySet()) {
                if (((TextField)var4.getValue()).isFocused()) {
                    if (par1 == 1) {
                        ((TextField)var4.getValue()).setFocused(false);
                        return;
                    }

                    ((TextField)var4.getValue()).keyTyped(par0, par1);
                    ((StringSetting)var4.getKey()).setString(((TextField)var4.getValue()).getText());
                }
            }
        } else {
            if (par1 != 57 && par1 != 1 && par1 != 211) {
                this.binding.getKeybind().setCode(par1);
            } else {
                this.binding.getKeybind().setCode(0);
            }

            this.binding = null;
        }
    }

    public void handle(int par0, int par1, int par2, MouseAction par3) {
        float var5 = this.alphaAnimation / 255.0F;
        Color var6 = new Color(255, 255, 255, this.alphaAnimation);
        Color var7 = new Color(48, 50, 55, this.alphaAnimation);
        Color var8 = ColorUtil.brighter(var7, 0.8F);
        Pair var9 = HUDMod.getClientColors();
        Color var10 = ColorUtil.applyOpacity((Color)var9.getFirst(), var5);
        Color var11 = ColorUtil.applyOpacity((Color)var9.getSecond(), var5);
        double var12 = 0.0;
        this.f466 = this.binding != null || this.f464.values().stream().anyMatch(TextField::isFocused);

        for (Setting var15 : this.f453.getSettingsList()) {
            if (!var15.cannotBeShown()) {
                float var16 = (float)MathUtils.roundToHalf(this.y + var12 * this.rectHeight);
                if (var15 instanceof KeybindSetting) {
                    KeybindSetting var17 = (KeybindSetting)var15;
                    String var18 = Keyboard.getKeyName(var17.getCode());
                    float var19 = tenacityBoldFont18.getStringWidth(var18);
                    float var20 = this.x + this.width - (var19 + 7.0F);
                    float var21 = var16 + tenacityBoldFont18.getMiddleOfBox(this.rectHeight) - 1.0F;
                    boolean var22 = this.isClickable(var21 + tenacityBoldFont18.getHeight() + 4.0F)
                        && HoveringUtil.isHovering(var20, var21, var19 + 4.0F, tenacityBoldFont18.getHeight() + 4, par0, par1);
                    if (par3 == MouseAction.CLICK && var22 && par2 == 0) {
                        this.binding = this.f453;
                        return;
                    }

                    Animation[] var23 = this.f454.get(var17);
                    var23[0].setDirection(var22 ? Direction.FORWARDS : Direction.BACKWARDS);
                    var23[1].setDirection(this.binding == this.f453 ? Direction.FORWARDS : Direction.BACKWARDS);
                    tenacityFont18.drawString(
                        "Bind",
                        this.x + 5.0F,
                        var16 + tenacityFont18.getMiddleOfBox(this.rectHeight) + 1.0F,
                        var6.getRGB()
                    );
                    RoundedUtil.drawRound(
                        var20 - 2.0F,
                        var21 - 1.0F,
                        var19 + 4.0F,
                        tenacityBoldFont18.getHeight() + 3.5F,
                        5.0F,
                        ColorUtil.applyOpacity(var8, (float)(0.4 + 0.2 * var23[0].getOutput()))
                    );
                    tenacityBoldFont18.drawString(
                        var18,
                        var20,
                        var16 + tenacityBoldFont18.getMiddleOfBox(this.rectHeight) + 1.0F,
                        ColorUtil.interpolateColor(var6, var11, var23[1].getOutput().floatValue())
                    );
                }

                if (var15 instanceof NumberSetting) {
                    NumberSetting var41 = (NumberSetting)var15;
                    String var47 = Double.toString(MathUtils.round(var41.getValue(), 2));
                    float var53 = tenacityFont18.getStringWidth(var41.name + ": ");
                    float var58 = tenacityBoldFont18.getStringWidth(var47);
                    float var63 = this.x + this.width / 2.0F - (var53 + var58) / 2.0F;
                    float var68 = var16
                        + tenacityFont18.getMiddleOfBox(this.rectHeight)
                        - tenacityFont18.getMiddleOfBox(this.rectHeight) / 2.0F
                        + 1.0F;
                    GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                    tenacityFont18.drawString(var41.name + ": ", var63, var68, var6.getRGB());
                    tenacityBoldFont18.drawString(var47, var63 + var53, var68, var6.getRGB());
                    float var73 = this.width - 10.0F;
                    float var24 = var16 + 18.0F;
                    boolean var25 = this.isClickable(var24 + 6.0F)
                        && HoveringUtil.isHovering(this.x + 5.0F, var24, var73, 6.0F, par0, par1);
                    Animation var26 = this.f456.get(var41)[0];
                    Animation var27 = this.f456.get(var41)[1];
                    if (par3 == MouseAction.RELEASE) {
                        this.draggingNumber = null;
                    }

                    var26.setDirection(!var25 && this.draggingNumber != var41 ? Direction.BACKWARDS : Direction.FORWARDS);
                    var27.setDirection(this.draggingNumber == var41 ? Direction.FORWARDS : Direction.BACKWARDS);
                    if (par3 == MouseAction.CLICK && var25 && par2 == 0) {
                        this.draggingNumber = var41;
                    }

                    if (this.draggingNumber == var41) {
                        float var28 = Math.min(1.0F, Math.max(0.0F, (par0 - (this.x + 5.0F)) / var73));
                        var41.setValue(var28 * (var41.getMaxValue() - var41.getMinValue()) + var41.getMinValue());
                    }

                    double var92 = var41.getValue();
                    float var30 = (float)((var92 - var41.getMinValue()) / (var41.getMaxValue() - var41.getMinValue()));
                    float var31 = (float)RenderUtil.animate(var73 * var30, this.f455.get(var41).floatValue(), 0.1);
                    this.f455.put(var41, var31);
                    RoundedUtil.drawRound(
                        this.x + 5.0F,
                        var24,
                        var73,
                        3.0F,
                        1.5F,
                        ColorUtil.applyOpacity(var8, (float)(0.4F + 0.2 * var26.getOutput()))
                    );
                    RoundedUtil.drawRound(this.x + 5.0F, var24, Math.max(4.0F, var31), 3.0F, 1.5F, var11);
                    RenderUtil.drawGoodCircle(this.x + 4.0F + Math.max(4.0F, var31), var24 + 1.5F, 3.75F, var11.getRGB());
                    var12 += 0.5;
                }

                if (var15 instanceof BooleanSetting) {
                    BooleanSetting var42 = (BooleanSetting)var15;
                    Animation var48 = this.f457.get(var42)[0];
                    Animation var54 = this.f457.get(var42)[1];
                    RenderUtil.resetColor();
                    GlStateManager.enableBlend();
                    tenacityFont18.drawString(
                        var42.name, (float)MathUtils.roundToHalf(this.x + 4.0F), var16 + 5.0F, var6.getRGB()
                    );
                    float var59 = 16.0F;
                    float var64 = this.x + this.width - (var59 + 6.0F);
                    float var69 = var16 + tenacityFont18.getMiddleOfBox(this.rectHeight) - 1.0F;
                    boolean var74 = this.isClickable(var69 + 8.0F)
                        && HoveringUtil.isHovering(var64, var69, var59, 8.0F, par0, par1);
                    var54.setDirection(var74 ? Direction.FORWARDS : Direction.BACKWARDS);
                    if (par3 == MouseAction.CLICK && var74 && par2 == 0) {
                        var42.toggle();
                    }

                    var48.setDirection(var42.isEnabled() ? Direction.FORWARDS : Direction.BACKWARDS);
                    Color var78 = ColorUtil.interpolateColorC(
                        ColorUtil.applyOpacity(var8, 0.5F), ColorUtil.applyOpacity(var10, 0.8F), var48.getOutput().floatValue()
                    );
                    RoundedUtil.drawRound(var64, var69 + 2.0F, var59, 4.5F, 2.0F, var78);
                    float var82 = (float)(this.x + this.width - (var59 + 6.0F) + (var59 - 5.0F) * var48.getOutput());
                    RoundedUtil.drawRound(var82, var69 + 1.0F, 6.5F, 6.5F, 3.0F, var6);
                }

                if (var15 instanceof ModeSetting) {
                    ModeSetting var43 = (ModeSetting)var15;
                    Animation var49 = this.f458.get(var43)[0];
                    Animation var55 = this.f458.get(var43)[1];
                    float var60 = this.x + 5.0F;
                    float var65 = var16 + 5.0F;
                    float var70 = this.width - 10.0F;
                    float var75 = this.rectHeight + 7.0F;
                    boolean var79 = this.isClickable(var65 + var75)
                        && HoveringUtil.isHovering(var60, var65, var70, var75, par0, par1);
                    if (par3 == MouseAction.CLICK && var79 && par2 == 1) {
                        this.f459.put(var43, !this.f459.get(var43));
                    }

                    var49.setDirection(var79 ? Direction.FORWARDS : Direction.BACKWARDS);
                    var55.setDirection(this.f459.get(var43) ? Direction.FORWARDS : Direction.BACKWARDS);
                    float var83 = (var43.modes.size() - 1) * this.rectHeight;
                    float var86 = var55.getOutput().floatValue();
                    RoundedUtil.drawRound(
                        var60,
                        var16 + this.rectHeight + 2.0F + 12.0F * var86,
                        var70,
                        var83 * var86,
                        3.0F,
                        ColorUtil.applyOpacity(var8, 0.35F * var86)
                    );
                    if (!var55.isDone() && par3 == MouseAction.DRAW) {
                        GL11.glEnable(3089);
                        RenderUtil.scissorStart(var60, var16 + 7.0F + this.rectHeight + 3.0F * var86, var70, var83 * var86);
                    }

                    float var89 = 0.0F;

                    for (String var29 : var43.modes) {
                        if (!var29.equals(var43.getMode())) {
                            float var99 = var16 + this.rectHeight + 11.0F + (8.0F + var89 * this.rectHeight) * var86;
                            RenderUtil.resetColor();
                            boolean var102 = this.isClickable(var99)
                                && var55.getDirection() == Direction.FORWARDS
                                && HoveringUtil.isHovering(var60, var99 - 5.0F, var70, this.rectHeight, par0, par1);
                            Animation var32 = this.f460.get(var43).get(var29);
                            if (par3 == MouseAction.CLICK && par2 == 0 && var102) {
                                this.f459.put(var43, false);
                                var43.setCurrentMode(var29);
                            }

                            var32.setDirection(var102 ? Direction.FORWARDS : Direction.BACKWARDS);
                            if (var32.finished(Direction.FORWARDS) || !var32.isDone()) {
                                RoundedUtil.drawRound(
                                    var60,
                                    var99 - 5.0F,
                                    var70,
                                    this.rectHeight,
                                    3.0F,
                                    ColorUtil.applyOpacity(var6, (float)(0.2F * var32.getOutput()))
                                );
                            }

                            tenacityFont18.drawString(
                                var29, this.x + 13.0F, var99, ColorUtil.applyOpacity(var6, var86).getRGB()
                            );
                            var89++;
                        }
                    }

                    if (!var55.isDone() && par3 == MouseAction.DRAW) {
                        RenderUtil.scissorEnd();
                    }

                    RoundedUtil.drawRound(var60, var65, var70, var75, 3.0F, ColorUtil.applyOpacity(var8, 0.45F));
                    if (!var49.isDone() || var49.finished(Direction.FORWARDS)) {
                        RoundedUtil.drawRound(
                            var60,
                            var65,
                            var70,
                            var75,
                            3.0F,
                            ColorUtil.applyOpacity(var6, (float)(0.2F * var49.getOutput()))
                        );
                    }

                    float var94 = var70 * var86;
                    if (var55.finished(Direction.FORWARDS) || !var55.isDone()) {
                        RoundedUtil.drawRound(
                            var60 + (var70 / 2.0F - var94 / 2.0F),
                            var16 + this.rectHeight + 10.5F,
                            Math.max(2.0F, var94),
                            1.5F,
                            0.5F,
                            var11
                        );
                    }

                    tenacityFont14.drawString(var43.name, this.x + 13.0F, var16 + 9.0F, var6.getRGB());
                    RenderUtil.resetColor();
                    tenacityBoldFont18.drawString(var43.getMode(), this.x + 13.0F, (float)(var16 + 17.5), var6.getRGB());
                    RenderUtil.resetColor();
                    RenderUtil.drawClickGuiArrow(this.x + this.width - 15.0F, var16 + 17.0F, 5.0F, var55, var6.getRGB());
                    var12 += 1.0F + var83 / this.rectHeight * var86;
                }

                if (var15 instanceof ColorSetting) {
                    ColorSetting var44 = (ColorSetting)var15;
                    tenacityFont18.drawString(
                        var44.name,
                        this.x + 5.0F,
                        var16 + tenacityFont18.getMiddleOfBox(this.rectHeight),
                        var6.getRGB()
                    );
                    float var50 = (float)MathUtils.roundToHalf(
                        this.width - 45.0F - (5.0F + tenacityFont18.getStringWidth(var44.name))
                    );
                    Animation var56 = this.f461.get(var44)[0];
                    Animation var61 = this.f461.get(var44)[1];
                    float var66 = (float)(35.0 + var50 * var61.getOutput());
                    float var71 = 9.0F;
                    float var76 = this.x + this.width - (var66 + 5.0F);
                    float var80 = var16 + 4.5F;
                    boolean var84 = this.isClickable(var80 + var71)
                        && HoveringUtil.isHovering(var76, var80, var66, var71, par0, par1);
                    if (par3 == MouseAction.CLICK && var84 && par2 == 1) {
                        var61.changeDirection();
                    }

                    var56.setDirection(var84 ? Direction.FORWARDS : Direction.BACKWARDS);
                    Color var87 = var44.getColor();
                    Color var90 = new Color(var87.getRed(), var87.getGreen(), var87.getBlue(), this.alphaAnimation);
                    RenderUtil.renderRoundedRect(
                        var76,
                        var80,
                        var66,
                        var71,
                        3.0F,
                        ColorUtil.interpolateColor(var90, ColorUtil.darker(var90, 0.8F), var56.getOutput().floatValue())
                    );
                    if (!var61.isDone() || var61.getDirection() == Direction.FORWARDS) {
                        float var95 = var61.getOutput().floatValue();
                        float var97 = var95 * (this.alphaAnimation / 255.0F);
                        float[] var100 = new float[]{
                            (float)var44.getHue(), (float)var44.getSaturation(), (float)var44.getBrightness()
                        };
                        float var103 = this.x + 5.0F;
                        float var105 = var16 + 22.0F;
                        float var33 = this.width - 10.0F;
                        float var34 = 15.0F + 50.0F * var95;
                        if (par3 == MouseAction.CLICK && var61.getDirection() == Direction.FORWARDS && par2 == 0) {
                            if (this.isClickable(var105 + var34 + 5.0F)
                                && HoveringUtil.isHovering(var103, var105 + var34 + 5.0F, var33, 5.0F, par0, par1)) {
                                this.draggingNumber = var15;
                                this.f465 = true;
                            }

                            if (this.isClickable(var105) && HoveringUtil.isHovering(var103, var105, var33, var34, par0, par1)) {
                                this.draggingNumber = var15;
                                this.f465 = false;
                            }
                        }

                        if (par3 == MouseAction.RELEASE) {
                            this.draggingNumber = null;
                        }

                        if (this.draggingNumber != null && this.draggingNumber.equals(var15)) {
                            if (this.f465) {
                                var44.setHue(Math.min(1.0F, Math.max(0.0F, (par0 - var103) / 100.0F)));
                            } else {
                                var44.setBrightness(Math.min(1.0F, Math.max(0.0F, 1.0F - (par1 - var105) / var34)));
                                var44.setSaturation(Math.min(1.0F, Math.max(0.0F, (par0 - var103) / var33)));
                            }
                        }

                        RenderUtil.setAlphaLimit(0.0F);
                        Color var35 = ColorUtil.applyOpacity(Color.getHSBColor(var100[0], 1.0F, 1.0F), var97);
                        Color var36 = ColorUtil.applyOpacity(Color.getHSBColor(var100[0], 0.0F, 1.0F), var97);
                        Color var37 = ColorUtil.applyOpacity(Color.getHSBColor(var100[0], 1.0F, 0.0F), var97);
                        Gui.drawRect2(var103, var105, var33, var34, var35.getRGB());
                        Gui.drawGradientRectSideways2(
                            var103,
                            var105,
                            var33,
                            var34,
                            var36.getRGB(),
                            ColorUtil.applyOpacity(Color.getHSBColor(var100[0], 0.0F, 1.0F).getRGB(), 0.0F)
                        );
                        Gui.drawGradientRect2(
                            var103,
                            var105,
                            var33,
                            var34,
                            ColorUtil.applyOpacity(Color.getHSBColor(var100[0], 1.0F, 0.0F).getRGB(), 0.0F),
                            var37.getRGB()
                        );
                        float var38 = Math.max(
                            Math.min(var105 + var34 - 2.0F, var105 + var34 * (1.0F - var100[2])), var105
                        );
                        float var39 = Math.max(
                            Math.min(var103 + var33 - 2.0F, var103 + var33 * var100[1] - 1.0F), var103
                        );
                        int var40 = ColorUtil.applyOpacity(-1, var97);
                        GL11.glEnable(3042);
                        RenderUtil.color(var40);
                        mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/colorpicker2.png"));
                        Gui.drawModalRectWithCustomSizedTexture(var39, var38, 0.0F, 0.0F, 4.0F, 4.0F, 4.0F, 4.0F);
                        RenderUtil.resetColor();
                        mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/hue.png"));
                        RoundedUtil.drawRoundTextured(var103, var105 + var34 + 5.0F, var33, 5.0F, 2.0F, var97);
                        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                        RenderUtil.drawGoodCircle(var103 + var33 * var100[0], var105 + var34 + 7.5F, 4.0F, var40);
                        RenderUtil.resetColor();
                        RenderUtil.drawGoodCircle(var103 + var33 * var100[0], var105 + var34 + 7.5F, 2.5F, var35.getRGB());
                    }

                    var12 += 5.0 * var61.getOutput();
                }

                if (var15 instanceof StringSetting) {
                    StringSetting var45 = (StringSetting)var15;
                    TextField var51 = this.f464.get(var45);
                    if (var51 == null) {
                        var51 = new TextField(tenacityFont18);
                        var51.setText(var45.getString());
                        var51.setCursorPositionZero();
                        this.f464.put(var45, var51);
                    }

                    RenderUtil.resetColor();
                    tenacityFont16.drawString(var45.name, this.x + 5.0F, var16 + 2.0F, var6.getRGB());
                    var51.setXPosition(this.x + 5.0F);
                    var51.setYPosition(var16 + 15.0F);
                    var51.setWidth(this.width - 10.0F);
                    var51.setHeight(10.0F);
                    var51.setOutline(ColorUtil.brighter(var7, 0.7F));
                    var51.setFill(var7);
                    if (par3 == MouseAction.CLICK) {
                        var51.mouseClicked(par0, par1, par2);
                    }

                    var51.drawTextBox();
                    var45.setString(var51.getText());
                    if (var51.isFocused()) {
                        this.f466 = true;
                    }

                    var12++;
                }

                if (var15 instanceof MultipleBoolSetting) {
                    MultipleBoolSetting var46 = (MultipleBoolSetting)var15;
                    Animation var52 = this.f462.get(var46)[0];
                    Animation var57 = this.f462.get(var46)[1];
                    float var62 = this.x + 5.0F;
                    float var67 = var16 + 5.0F;
                    float var72 = this.width - 10.0F;
                    float var77 = this.rectHeight + 7.0F;
                    boolean var81 = this.isClickable(var67 + var77)
                        && HoveringUtil.isHovering(var62, var67, var72, var77, par0, par1);
                    if (par3 == MouseAction.CLICK && var81 && par2 == 1) {
                        var57.changeDirection();
                    }

                    var52.setDirection(var81 ? Direction.FORWARDS : Direction.BACKWARDS);
                    float var85 = var46.getBoolSettings().size() * this.rectHeight;
                    float var88 = var57.getOutput().floatValue();
                    RoundedUtil.drawRound(
                        var62,
                        var16 + 5.0F + this.rectHeight + 10.0F * var88,
                        var72,
                        var85 * var88,
                        3.0F,
                        ColorUtil.applyOpacity(var8, 0.45F * var88)
                    );
                    if (!var57.isDone() && par3 == MouseAction.DRAW) {
                        GL11.glEnable(3089);
                        RenderUtil.scissorStart(var62, var16 + this.rectHeight + 7.0F + 4.0F * var88, var72, var85 * var88);
                    }

                    int var91 = 0;

                    for (BooleanSetting var98 : var46.getBoolSettings()) {
                        float var101 = var16 + this.rectHeight + 8.0F + (12.0F + var91 * this.rectHeight) * var88;
                        boolean var104 = var57.getDirection() == Direction.FORWARDS
                            && this.isClickable(var101)
                            && HoveringUtil.isHovering(var62, var101 - 5.0F, var72, this.rectHeight, par0, par1);
                        if (par3 == MouseAction.CLICK && var104 && par2 == 0) {
                            var98.toggle();
                        }

                        Animation var106 = this.f463.get(var46).get(var98)[0];
                        Animation var107 = this.f463.get(var46).get(var98)[1];
                        var107.setDirection(var98.isEnabled() ? Direction.FORWARDS : Direction.BACKWARDS);
                        var106.setDirection(var104 ? Direction.FORWARDS : Direction.BACKWARDS);
                        RenderUtil.resetColor();
                        if (var106.finished(Direction.FORWARDS) || !var106.isDone()) {
                            RoundedUtil.drawRound(
                                var62,
                                var101 - 5.0F,
                                var72,
                                this.rectHeight,
                                3.0F,
                                ColorUtil.applyOpacity(var6, (float)(0.2F * var106.getOutput()))
                            );
                        }

                        tenacityFont18.drawString(
                            var98.name,
                            this.x + 10.0F,
                            var101,
                            ColorUtil.interpolateColor(new Color(255, 255, 255, 0), var6, var88)
                        );
                        RenderUtil.setAlphaLimit(0.0F);
                        RenderUtil.resetColor();
                        if (!var107.isDone() || var107.getDirection() == Direction.FORWARDS) {
                            float var108 = var107.getOutput().floatValue();
                            float var109 = this.x + (this.width - 17.0F);
                            float var110 = var101 + 4.0F;
                            float var111 = iconFont20.getStringWidth("o");
                            float var112 = iconFont20.getHeight();
                            GlStateManager.pushMatrix();
                            GlStateManager.translate(var109 + var111 / 2.0F, var110 + var112 / 2.0F, 0.0F);
                            GlStateManager.scale(var108, var108, 1.0F);
                            GlStateManager.translate(-(var109 + var111 / 2.0F), -(var110 + var112 / 2.0F), 0.0F);
                            iconFont20.drawSmoothString(
                                "o",
                                this.x + (this.width - 20.0F),
                                var101 + 2.0F,
                                ColorUtil.interpolateColor(new Color(255, 255, 255, 0), var11, var88)
                            );
                            GlStateManager.popMatrix();
                        }

                        RenderUtil.setAlphaLimit(1.0F);
                        var91++;
                    }

                    if (!var57.isDone() && par3 == MouseAction.DRAW) {
                        RenderUtil.scissorEnd();
                    }

                    RoundedUtil.drawRound(var62, var67, var72, var77, 3.0F, ColorUtil.applyOpacity(var8, 0.45F));
                    if (!var52.isDone() || var52.finished(Direction.FORWARDS)) {
                        RoundedUtil.drawRound(
                            var62,
                            var67,
                            var72,
                            var77,
                            3.0F,
                            ColorUtil.applyOpacity(var6, (float)(0.2F * var52.getOutput()))
                        );
                    }

                    tenacityFont18.drawCenteredString(
                        var46.name,
                        this.x + this.width / 2.0F,
                        var16 + 5.0F + tenacityFont18.getMiddleOfBox(var77),
                        var6.getRGB()
                    );
                    RenderUtil.drawClickGuiArrow(
                        this.x + this.width - 15.0F,
                        var16 + 7.5F + tenacityFont18.getMiddleOfBox(var77),
                        5.0F,
                        var57,
                        var6.getRGB()
                    );
                    var12 += 1.0F + var85 / this.rectHeight * var88;
                }

                var12++;
            }
        }

        this.settingSize = var12;
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.handle(par0, par1, -1, MouseAction.DRAW);
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        this.handle(par0, par1, par2, MouseAction.CLICK);
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        this.handle(par0, par1, par2, MouseAction.RELEASE);
    }

    public boolean isClickable(float par0) {
        return par0 > this.panelLimitY && par0 < this.panelLimitY + 17.0F + Module.allowedClickGuiHeight;
    }

    public boolean isTyping() {
        return this.f466;
    }
}
