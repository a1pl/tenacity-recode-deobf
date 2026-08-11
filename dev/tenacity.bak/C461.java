package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;

public class C461 implements C294 {
    private final C16 f2974;
    private final float f2975 = 105.0F;
    private final float f2976 = 15.0F;
    private boolean f2977;
    public final C179<C148, C148> openingAnimations;
    private List<C229> f2978;
    float actualHeight = 0.0F;
    private final List<String> f2979 = new ArrayList<>();
    private String f2980;
    private final List<C229> f2981 = new ArrayList<>();

    public C461(C16 par0, C179<C148, C148> par1) {
        this.f2974 = par0;
        this.openingAnimations = par1;
    }

    @Override
    public void initGui() {
        if (this.f2978 == null) {
            this.f2978 = new ArrayList<>();

            for (C73 var2 : C361.INSTANCE
                .getModuleCollection()
                .getModulesInCategory(this.f2974)
                .stream()
                .sorted(Comparator.comparing(C73::getName))
                .collect(Collectors.toList())) {
                this.f2978.add(new C229(var2));
            }
        }

        if (this.f2978 != null) {
            this.f2978.forEach(C229::initGui);
        }
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (this.f2978 != null) {
            this.f2978.forEach(par2 -> par2.keyTyped(par0, par1));
        }
    }

    @Override
    public void onDrag(int par0, int par1) {
        this.f2974.getDrag().onDraw(par0, par1);
    }

    @Override
    public void drawScreen(int par0, int par1) {
        if (this.f2978 != null) {
            if (this.f2974.equals(C16.SCRIPTS) && C344.reloadModules) {
                this.f2978.clear();

                for (C73 var24 : C361.INSTANCE
                    .getModuleCollection()
                    .getModulesInCategory(this.f2974)
                    .stream()
                    .sorted(Comparator.comparing(C73::getName))
                    .collect(Collectors.toList())) {
                    this.f2978.add(new C229(var24));
                }

                C344.reloadModules = false;
            } else if (this.openingAnimations != null) {
                float var3 = Math.min(1.0F, this.openingAnimations.getFirst().getOutput().floatValue());
                C432 var4 = C432.getCurrentTheme();
                C179 var5 = C298.getClientColors();
                float var6 = var3 * var3;
                if (C454.transparent.isEnabled()) {
                    var6 *= 0.75F;
                }

                Color var7 = C132.applyOpacity((Color)var5.getFirst(), var6);
                Color var8 = C132.applyOpacity((Color)var5.getSecond(), var6);
                int var9 = C132.applyOpacity(-1, var3);
                float var10 = this.f2974.getDrag().getX();
                float var11 = this.f2974.getDrag().getY();
                if (C454.scrollMode.getMode().equals("Value")) {
                    C73.allowedClickGuiHeight = C454.clickHeight.getValue().floatValue();
                } else {
                    ScaledResolution var12 = new ScaledResolution(mc);
                    C73.allowedClickGuiHeight = 2 * var12.getScaledHeight() / 3.0F;
                }

                float var25 = C73.allowedClickGuiHeight;
                boolean var13 = C427.isHovering(var10, var11 + 15.0F, 105.0F, var25, par0, par1);
                C335.resetColor();
                float var14 = Math.min(this.actualHeight, C73.allowedClickGuiHeight);
                if (C454.outlineAccent.isEnabled()) {
                    if (var4.equals(C432.RED_COFFEE)) {
                        Color var15 = var7;
                        var7 = var8;
                        var8 = var15;
                    }

                    if (C226.gradient) {
                        C441.drawGradientVertical(
                            var10 - 0.75F, var11 - 0.5F, 106.5F, var14 + 15.0F + 1.5F, 5.0F, var7, var8
                        );
                    } else {
                        C441.drawRound(var10 - 0.75F, var11 - 0.5F, 106.5F, var14 + 15.0F + 1.5F, 5.0F, var7);
                    }
                } else {
                    C441.drawRound(
                        var10 - 0.75F, var11 - 0.5F, 106.5F, var14 + 15.0F + 1.5F, 5.0F, C132.tripleColor(20, var6)
                    );
                    if (!C454.transparent.isEnabled()) {
                        Gui.drawRect2(var10, var11 + 15.0F, 105.0, 3.0, var7.getRGB());
                    }

                    if (C226.gradient) {
                        C441.drawGradientVertical(
                            var10 + 1.0F, var11 + 15.0F + 1.0F, 103.0F, var14 - 2.0F, 4.0F, var7, var8
                        );
                    } else {
                        C441.drawRound(var10 + 0.8F, var11 + 15.0F + 0.8F, 103.4F, var14 - 1.6F, 3.5F, var7);
                    }
                }

                C417.initStencilToWrite();
                C441.drawRound(var10 + 1.0F, var11 + 15.0F + 5.0F, 103.0F, var14 - 6.0F, 3.0F, Color.BLACK);
                Gui.drawRect2(var10, var11 + 15.0F, 105.0, 10.0, Color.BLACK.getRGB());
                C417.readStencilBuffer(1);
                double var26 = this.f2974.getScroll().getScroll();
                double var17 = 0.0;
                float var19 = 14.0F;

                for (C229 var21 : this.getModuleRects()) {
                    var21.alpha = var3;
                    var21.x = var10 - 0.5F;
                    var21.height = var19;
                    var21.panelLimitY = var11 + 15.0F - 2.0F;
                    var21.y = (float)(var11 + 15.0F + var17 * var19 + C42.roundToHalf(var26));
                    var21.width = 106.0F;
                    var21.drawScreen(par0, par1);
                    var17 += 1.0 + var21.getSettingSize() * 1.1428572F;
                }

                this.f2977 = this.getModuleRects().stream().anyMatch(C229::isTyping);
                this.actualHeight = (float)(var17 * var19);
                if (var13) {
                    this.f2974.getScroll().onScroll(25);
                    float var27 = (float)(var17 * var19 - var25);
                    this.f2974.getScroll().setMaxScroll(Math.max(0.0F, var27));
                }

                C417.uninitStencilBuffer();
                C335.resetColor();
                float var28;
                switch (this.f2974.name) {
                    case "Movement":
                    case "Player":
                    case "Misc":
                        var28 = 0.5F;
                        break;
                    case "Render":
                        var28 = 1.0F;
                        break;
                    case "Exploit":
                    case "Scripts":
                        var28 = 1.0F;
                        break;
                    default:
                        var28 = 0.0F;
                }

                C335.resetColor();
                float var30 = tenacityBoldFont22.getStringWidth(this.f2974.name + " ") / 2.0F;
                iconFont20.drawCenteredString(
                    this.f2974.icon, var10 + 52.5F + var30, var11 + iconFont20.getMiddleOfBox(15.0F) + var28, var9
                );
                C335.resetColor();
                tenacityBoldFont22.drawString(
                    this.f2974.name,
                    var10 + (52.5F - var30 - iconFont20.getStringWidth(this.f2974.icon) / 2.0F),
                    var11 + tenacityBoldFont22.getMiddleOfBox(15.0F),
                    var9
                );
            }
        }
    }

    public void renderEffects() {
        float var1 = this.f2974.getDrag().getX();
        float var2 = this.f2974.getDrag().getY();
        float var3 = Math.min(1.0F, this.openingAnimations.getFirst().getOutput().floatValue());
        var3 *= var3;
        C432 var4 = C432.getCurrentTheme();
        C179 var5 = var4.getColors();
        Color var6 = C132.applyOpacity((Color)var5.getFirst(), var3);
        Color var7 = C132.applyOpacity((Color)var5.getSecond(), var3);
        float var8 = Math.min(this.actualHeight, C73.allowedClickGuiHeight);
        boolean var9 = C217.glowOptions.getSetting("ClickGui").isEnabled();
        if (!C454.outlineAccent.isEnabled()) {
            C441.drawRound(var1 - 0.75F, var2 - 0.5F, 106.5F, var8 + 15.0F + 1.5F, 5.0F, Color.BLACK);
        } else {
            if (C226.gradient && var9 && C454.outlineAccent.isEnabled()) {
                if (var4.equals(C432.RED_COFFEE)) {
                    Color var10 = var6;
                    var6 = var7;
                    var7 = var10;
                }

                C441.drawGradientVertical(var1 - 0.75F, var2 - 0.5F, 106.5F, var8 + 15.0F + 1.5F, 5.0F, var6, var7);
            } else {
                C441.drawRound(
                    var1 - 0.75F,
                    var2 - 0.5F,
                    106.5F,
                    var8 + 15.0F + 1.5F,
                    5.0F,
                    var9 && C454.outlineAccent.isEnabled() ? var6 : C132.applyOpacity(Color.BLACK, var3)
                );
            }
        }
    }

    public void drawToolTips(int par0, int par1) {
        if (this.getModuleRects() != null) {
            this.getModuleRects().forEach(par2 -> {
                if (par2.tooltipObject != null) {
                    par2.tooltipObject.drawScreen(par0, par1);
                }
            });
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = C427.isHovering(
            this.f2974.getDrag().getX(), this.f2974.getDrag().getY(), 105.0F, 15.0F, par0, par1
        );
        this.f2974.getDrag().onClick(par0, par1, par2, var4);
        this.getModuleRects().forEach(par3 -> par3.mouseClicked(par0, par1, par2));
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        this.f2974.getDrag().onRelease(par2);
        this.getModuleRects().forEach(par3 -> par3.mouseReleased(par0, par1, par2));
    }

    public List<C229> getModuleRects() {
        if (!C361.INSTANCE.getSearchBar().isFocused()) {
            return this.f2978;
        }

        String var1 = C361.INSTANCE.getSearchBar().getSearchField().getText();
        if (var1.equals(this.f2980)) {
            return this.f2981;
        }

        this.f2980 = var1;
        this.f2981.clear();

        for (C229 var3 : this.f2978) {
            this.f2979.clear();
            C73 var4 = var3.module;
            this.f2979.add(var4.getName());
            this.f2979.add(var4.getCategory().name);
            if (!var4.getAuthor().isEmpty()) {
                this.f2979.add(var4.getAuthor());
            }

            for (C41 var6 : var4.getSettingsList()) {
                this.f2979.add(var6.name);
            }

            var3.setSearchScore(FuzzySearch.extractOne(var1, this.f2979).getScore());
        }

        this.f2981
            .addAll(
                this.f2978
                    .stream()
                    .filter(par0 -> par0.getSearchScore() > 60)
                    .sorted(Comparator.comparingInt(C229::getSearchScore).reversed())
                    .collect(Collectors.toList())
            );
        return this.f2981;
    }

    public boolean isTyping() {
        return this.f2977;
    }
}
