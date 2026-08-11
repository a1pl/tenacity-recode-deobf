package dev.tenacity.module.impl.display;


import dev.tenacity.utils.font.AbstractFontRenderer;
import dev.tenacity.event.impl.render.ShaderEvent;
import dev.tenacity.module.ModuleManager;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.objects.Dragging;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.StringUtils;

public class ArrayListMod extends Module {
    public final BooleanSetting importantModules = new BooleanSetting("Important", false);
    private final ModeSetting f2959 = new ModeSetting("Text Shadow", "Black", "Colored", "Black", "None");
    private final ModeSetting f2960 = new ModeSetting("Rectangle", "Top", "None", "Top", "Side", "Outline");
    private final BooleanSetting f2961 = new BooleanSetting("Partial Glow", true);
    private final BooleanSetting f2962 = new BooleanSetting("Minecraft Font", false);
    private final MultipleBoolSetting f2963 = new MultipleBoolSetting(
        "Font Settings", new BooleanSetting("Bold", false), new BooleanSetting("Small Font", false), this.f2962
    );
    public final NumberSetting height = new NumberSetting("Height", 11.0, 20.0, 9.0, 0.5);
    private final ModeSetting f2964 = new ModeSetting("Animation", "Scale in", "Move in", "Scale in");
    private final NumberSetting f2965 = new NumberSetting("Color Seperation", 20.0, 100.0, 5.0, 1.0);
    private final NumberSetting f2966 = new NumberSetting("Color Speed", 15.0, 30.0, 2.0, 1.0);
    private final BooleanSetting f2967 = new BooleanSetting("Background", true);
    private final BooleanSetting f2968 = new BooleanSetting("Background Color", false);
    private final NumberSetting f2969 = new NumberSetting("Background Alpha", 0.35, 1.0, 0.0, 0.01);
    public AbstractFontRenderer font = tenacityFont.size(20);
    public List<Module> modules;
    public Dragging arraylistDrag = Client.INSTANCE.createDrag(this, "arraylist", 2.0F, 1.0F);
    public String longest = "";
    Module lastModule;
    int lastCount;

    public ArrayListMod() {
        super("ArrayList", Category.RENDER, "Displays your active modules");
        this.addSettings(
            this.importantModules,
            this.f2960,
            this.f2961,
            this.f2959,
            this.f2963,
            this.height,
            this.f2964,
            this.f2965,
            this.f2966,
            this.f2967,
            this.f2968,
            this.f2969
        );
        this.f2969.addParent(this.f2967, ParentAttribute.BOOLEAN_CONDITION);
        this.f2968.addParent(this.f2967, ParentAttribute.BOOLEAN_CONDITION);
        this.f2961.addParent(this.f2960, par0 -> !par0.is("None"));
        if (!this.enabled) {
            this.toggleSilent();
        }
    }

    public void getModulesAndSort() {
        if (this.modules == null || ModuleManager.reloadModules) {
            List var1 = Client.INSTANCE.getModuleCollection().getHiddenModules();
            List var2 = Client.INSTANCE.getModuleCollection().getModules();
            var2.removeIf(par1 -> var1.stream().anyMatch(par1x -> par1x == par1.getClass()));
            this.modules = var2;
        }

        this.modules.sort(Comparator.<Module>comparingDouble(par0 -> {
            String var2x = HUDMod.get(par0.getName() + (par0.hasMode() ? " " + par0.getSuffix() : ""));
            return this.font.getStringWidth(this.m3121(var2x));
        }).reversed());
    }

    @Override
    public void onShaderEvent(ShaderEvent par0) {
        if (this.modules != null) {
            float var2 = 0.0F;
            ScaledResolution var3 = new ScaledResolution(mc);
            int var4 = 0;

            for (Module var6 : this.modules) {
                if (!this.importantModules.isEnabled() || var6.getCategory() != Category.RENDER) {
                    Animation var7 = var6.getAnimation();
                    if (var6.isEnabled() || !var7.finished(Direction.BACKWARDS)) {
                        String var8 = HUDMod.get(var6.getName() + (var6.hasMode() ? " §7" + var6.getSuffix() : ""));
                        var8 = this.m3121(var8);
                        float var9 = this.font.getStringWidth(var8);
                        float var10 = var3.getScaledWidth() - this.arraylistDrag.getX();
                        boolean var11 = var10 <= var3.getScaledWidth() / 2.0F;
                        float var12 = var11 ? var10 : var3.getScaledWidth() - (var9 + this.arraylistDrag.getX());
                        float var13 = var2 + this.arraylistDrag.getY();
                        float var14 = this.height.getValue().floatValue() + 1.0F;
                        boolean var15 = false;
                        switch (this.f2964.getMode()) {
                            case "Move in":
                                if (var11) {
                                    var12 -= Math.abs(
                                        (var7.getOutput().floatValue() - 1.0F)
                                            * (var3.getScaledWidth() - (this.arraylistDrag.getX() + var9))
                                    );
                                } else {
                                    var12 += Math.abs(
                                        (var7.getOutput().floatValue() - 1.0F) * (this.arraylistDrag.getX() + var9)
                                    );
                                }
                                break;
                            case "Scale in":
                                if (!var7.isDone()) {
                                    RenderUtil.scaleStart(
                                        var12 + this.font.getStringWidth(var8) / 2.0F,
                                        var13 + var14 / 2.0F - this.font.getHeight() / 2.0F,
                                        var7.getOutput().floatValue()
                                    );
                                }

                                var15 = true;
                        }

                        int var26 = (int)(var4 * this.f2965.getValue());
                        Pair var27 = HUDMod.getClientColors();
                        Color var18 = ColorUtil.interpolateColorsBackAndForth(
                            this.f2966.getValue().intValue(),
                            var26,
                            (Color)var27.getFirst(),
                            (Color)var27.getSecond(),
                            false
                        );
                        if (HUDMod.isRainbowTheme()) {
                            var18 = ColorUtil.rainbow(
                                this.f2966.getValue().intValue(),
                                var26,
                                HUDMod.color1.getRainbow().getSaturation(),
                                1.0F,
                                1.0F
                            );
                        }

                        if (this.f2967.isEnabled()) {
                            float var19 = this.f2962.isEnabled() ? 4.0F : 5.0F;
                            int var20 = par0.getBloomOptions().getSetting("Arraylist").isEnabled()
                                ? var18.getRGB()
                                : (
                                    this.f2960.getMode().equals("Outline") && this.f2961.isEnabled()
                                        ? var18.getRGB()
                                        : Color.BLACK.getRGB()
                                );
                            Gui.drawRect2(
                                var12 - 2.0F,
                                var13,
                                this.font.getStringWidth(var8) + var19,
                                var14,
                                var15 ? ColorUtil.applyOpacity(var20, var7.getOutput().floatValue()) : var20
                            );
                            float var21 = this.f2962.isEnabled() ? 1.0F : 0.0F;
                            int var22 = this.f2961.isEnabled() ? var18.getRGB() : Color.BLACK.getRGB();
                            if (var15) {
                                var22 = ColorUtil.applyOpacity(var22, var7.getOutput().floatValue());
                            }

                            switch (this.f2960.getMode()) {
                                case "Top":
                                    if (var4 == 0) {
                                        Gui.drawRect2(var12 - 2.0F, var13 - 1.0F, var9 + 5.0F - var21, 9.0, var22);
                                    }
                                    break;
                                case "Side":
                                    if (var11) {
                                        Gui.drawRect2(var12 - 3.0F, var13, 9.0, var14, var18.getRGB());
                                    } else {
                                        Gui.drawRect2(var12 + var9 - 7.0F, var13, 9.0, var14, var22);
                                    }
                                case "Outline":
                            }
                        }

                        if (this.f2964.is("Scale in") && !var7.isDone()) {
                            RenderUtil.scaleEnd();
                        }

                        var2 += var7.getOutput().floatValue() * var14;
                        var4++;
                    }
                }
            }
        }
    }

    @Override
    public void onRender2DEvent(LockedResolution par0) {
        this.font = this.m3122();
        this.getModulesAndSort();
        String var2 = "";
        float var3 = 0.0F;
        double var4 = 0.0;
        ScaledResolution var6 = new ScaledResolution(mc);
        int var7 = 0;

        for (Module var9 : this.modules) {
            if (!this.importantModules.isEnabled() || var9.getCategory() != Category.RENDER) {
                Animation var10 = var9.getAnimation();
                var10.setDirection(var9.isEnabled() ? Direction.FORWARDS : Direction.BACKWARDS);
                if (var9.isEnabled() || !var10.finished(Direction.BACKWARDS)) {
                    String var11 = HUDMod.get(
                        var9.getName()
                            + (
                                var9.hasMode()
                                    ? (var9.getCategory().equals(Category.SCRIPTS) ? " §c" : " §7") + var9.getSuffix()
                                    : ""
                            )
                    );
                    var11 = this.m3121(var11);
                    float var12 = this.font.getStringWidth(var11);
                    if (var12 > var3) {
                        var2 = var11;
                        var3 = var12;
                    }

                    double var13 = var6.getScaledWidth() - this.arraylistDrag.getX();
                    boolean var15 = var13 <= var6.getScaledWidth() / 2.0F;
                    float var16 = (float)(var15 ? var13 : var6.getScaledWidth() - (var12 + this.arraylistDrag.getX()));
                    float var17 = 1.0F;
                    float var18 = (float)(var4 + this.arraylistDrag.getY());
                    float var19 = (float)(this.height.getValue() + 1.0);
                    switch (this.f2964.getMode()) {
                        case "Move in":
                            if (var15) {
                                var16 -= Math.abs(
                                    (var10.getOutput().floatValue() - 1.0F)
                                        * (var6.getScaledWidth() - (this.arraylistDrag.getX() - var12))
                                );
                            } else {
                                var16 += Math.abs(
                                    (var10.getOutput().floatValue() - 1.0F) * (this.arraylistDrag.getX() + var12)
                                );
                            }
                            break;
                        case "Scale in":
                            if (!var10.isDone()) {
                                RenderUtil.scaleStart(
                                    var16 + this.font.getStringWidth(var11) / 2.0F,
                                    var18 + var19 / 2.0F - this.font.getHeight() / 2.0F,
                                    var10.getOutput().floatValue()
                                );
                            }

                            var17 = var10.getOutput().floatValue();
                    }

                    int var31 = (int)(var7 * this.f2965.getValue());
                    Pair var32 = HUDMod.getClientColors();
                    Color var22 = ColorUtil.interpolateColorsBackAndForth(
                        this.f2966.getValue().intValue(),
                        var31,
                        (Color)var32.getFirst(),
                        (Color)var32.getSecond(),
                        false
                    );
                    if (HUDMod.isRainbowTheme()) {
                        var22 = ColorUtil.rainbow(
                            this.f2966.getValue().intValue(),
                            var31,
                            HUDMod.color1.getRainbow().getSaturation(),
                            1.0F,
                            1.0F
                        );
                    }

                    if (this.f2967.isEnabled()) {
                        float var23 = this.f2962.isEnabled() ? 4.0F : 5.0F;
                        Color var24 = this.f2968.isEnabled() ? var22 : new Color(10, 10, 10);
                        Gui.drawRect2(
                            var16 - 2.0F,
                            var18,
                            this.font.getStringWidth(var11) + var23,
                            var19,
                            ColorUtil.applyOpacity(var24, this.f2969.getValue().floatValue() * var17).getRGB()
                        );
                    }

                    float var33 = this.f2962.isEnabled() ? 1.0F : 0.0F;
                    switch (this.f2960.getMode()) {
                        case "Top":
                            if (var7 == 0) {
                                Gui.drawRect2(var16 - 2.0F, var18 - 1.0F, var12 + 5.0F - var33, 1.0, var22.getRGB());
                            }
                            break;
                        case "Side":
                            if (var15) {
                                Gui.drawRect2(var16 - 3.0F, var18, 1.0, var19, var22.getRGB());
                            } else {
                                Gui.drawRect2(var16 + var12 + 2.0F, var18, 1.0, var19, var22.getRGB());
                            }
                            break;
                        case "Outline":
                            if (var7 != 0) {
                                String var26 = this.m3121(
                                    HUDMod.get(
                                        this.lastModule.getName()
                                            + (this.lastModule.hasMode() ? " " + this.lastModule.getSuffix() : "")
                                    )
                                );
                                float var27 = this.font.getStringWidth(var26) - var12;
                                if (var15) {
                                    Gui.drawRect2(var16 + var12 + 3.0F, var18, 1.0, var19, var22.getRGB());
                                    Gui.drawRect2(var16 + var12 + 3.0F, var18, var27 + 1.0F, 1.0, var22.getRGB());
                                } else {
                                    Gui.drawRect2(var16 - (3.0F + var27), var18, var27 + 1.0F, 1.0, var22.getRGB());
                                    Gui.drawRect2(var16 - 3.0F, var18, 1.0, var19, var22.getRGB());
                                }

                                if (var7 == this.lastCount - 1) {
                                    Gui.drawRect2(var16 - 3.0F, var18 + var19, var12 + 6.0F, 1.0, var22.getRGB());
                                }
                            } else {
                                if (var15) {
                                    Gui.drawRect2(var16 + var12 + 3.0F, var18, 1.0, var19, var22.getRGB());
                                } else {
                                    Gui.drawRect2(var16 - 3.0F, var18, 1.0, var19, var22.getRGB());
                                }

                                Gui.drawRect2(var16 - 3.0F, var18 - 1.0F, var12 + 6.0F, 1.0, var22.getRGB());
                            }

                            if (var15) {
                                Gui.drawRect2(var16 - 3.0F, var18, 1.0, var19, var22.getRGB());
                            } else {
                                Gui.drawRect2(var16 + var12 + 2.0F, var18, 1.0, var19, var22.getRGB());
                            }
                    }

                    float var35 = this.f2962.isEnabled() ? 0.5F : 0.0F;
                    var18 += var35;
                    Color var36 = ColorUtil.applyOpacity(var22, var17);
                    switch (this.f2959.getMode()) {
                        case "None":
                            this.font.drawString(var11, var16, var18 + this.font.getMiddleOfBox(var19), var36.getRGB());
                            break;
                        case "Colored":
                            RenderUtil.resetColor();
                            this.font
                                .drawString(
                                    StringUtils.stripColorCodes(var11),
                                    var16 + 1.0F,
                                    var18 + this.font.getMiddleOfBox(var19) + 1.0F,
                                    ColorUtil.darker(var36, 0.5F).getRGB()
                                );
                            RenderUtil.resetColor();
                            this.font.drawString(var11, var16, var18 + this.font.getMiddleOfBox(var19), var36.getRGB());
                            break;
                        case "Black":
                            RenderUtil.resetColor();
                            float var28 = this.f2962.isEnabled() ? 1.0F : 0.5F;
                            this.font
                                .drawString(
                                    StringUtils.stripColorCodes(var11),
                                    var16 + var28,
                                    var18 + this.font.getMiddleOfBox(var19) + var28,
                                    ColorUtil.applyOpacity(Color.BLACK, var17)
                                );
                            RenderUtil.resetColor();
                            this.font.drawString(var11, var16, var18 + this.font.getMiddleOfBox(var19), var36.getRGB());
                    }

                    if (this.f2964.is("Scale in") && !var10.isDone()) {
                        RenderUtil.scaleEnd();
                    }

                    this.lastModule = var9;
                    var4 += var10.getOutput().floatValue() * var19;
                    var7++;
                }
            }
        }

        this.lastCount = var7;
        this.longest = var2;
    }

    private String m3121(String par0) {
        return this.f2962.isEnabled() && this.f2963.getSetting("Bold").isEnabled()
            ? "§l" + par0.replace("§7", "§7§l")
            : par0;
    }

    private AbstractFontRenderer m3122() {
        boolean var1 = this.f2963.getSetting("Small Font").isEnabled();
        if (this.f2962.isEnabled()) {
            return mc.fontRendererObj;
        } else if (this.f2963.getSetting("Bold").isEnabled()) {
            return var1 ? tenacityBoldFont18 : tenacityBoldFont20;
        } else {
            return var1 ? tenacityFont18 : tenacityFont20;
        }
    }
}
