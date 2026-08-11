package net.optifine.shaders.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.src.Config;
import net.minecraft.util.MathHelper;
import net.optifine.Lang;
import net.optifine.gui.GuiScreenOF;
import net.optifine.gui.TooltipManager;
import net.optifine.gui.TooltipProviderShaderOptions;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.config.ShaderOption;
import net.optifine.shaders.config.ShaderOptionProfile;
import net.optifine.shaders.config.ShaderOptionScreen;

public class GuiShaderOptions extends GuiScreenOF {
    private GuiScreen prevScreen;
    protected String title;
    private GameSettings settings;
    private TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderShaderOptions());
    private String screenName = null;
    private String screenText = null;
    private boolean changed = false;
    public static final String OPTION_PROFILE = "<profile>";
    public static final String OPTION_EMPTY = "<empty>";
    public static final String OPTION_REST = "*";

    public GuiShaderOptions(GuiScreen par0, GameSettings par1) {
        this.title = "Shader Options";
        this.prevScreen = par0;
        this.settings = par1;
    }

    public GuiShaderOptions(GuiScreen par0, GameSettings par1, String par2) {
        this(par0, par1);
        this.screenName = par2;
        if (par2 != null) {
            this.screenText = Shaders.translate("screen." + par2, par2);
        }
    }

    @Override
    public void initGui() {
        this.title = I18n.format("of.options.shaderOptionsTitle");
        byte var1 = 100;
        int var2 = 0;
        byte var3 = 30;
        byte var4 = 20;
        byte var5 = 120;
        byte var6 = 20;
        int var7 = Shaders.getShaderPackColumns(this.screenName, 2);
        ShaderOption[] var8 = Shaders.getShaderPackOptions(this.screenName);
        if (var8 != null) {
            int var9 = MathHelper.ceiling_double_int(var8.length / 9.0);
            if (var7 < var9) {
                var7 = var9;
            }

            for (int var10 = 0; var10 < var8.length; var10++) {
                ShaderOption var11 = var8[var10];
                if (var11 != null && var11.isVisible()) {
                    int var12 = var10 % var7;
                    int var13 = var10 / var7;
                    int var14 = Math.min(this.width / var7, 200);
                    var2 = (this.width - var14 * var7) / 2;
                    int var15 = var12 * var14 + 5 + var2;
                    int var16 = var3 + var13 * var4;
                    int var17 = var14 - 10;
                    String var18 = getButtonText(var11, var17);
                    GuiButtonShaderOption var19;
                    if (Shaders.isShaderPackOptionSlider(var11.getName())) {
                        var19 = new GuiSliderShaderOption(var1 + var10, var15, var16, var17, var6, var11, var18);
                    } else {
                        var19 = new GuiButtonShaderOption(var1 + var10, var15, var16, var17, var6, var11, var18);
                    }

                    var19.enabled = var11.isEnabled();
                    this.buttonList.add(var19);
                }
            }
        }

        this.buttonList
            .add(
                new GuiButton(
                    201,
                    this.width / 2 - var5 - 20,
                    this.height / 6 + 168 + 11,
                    var5,
                    var6,
                    I18n.format("controls.reset")
                )
            );
        this.buttonList
            .add(
                new GuiButton(200, this.width / 2 + 20, this.height / 6 + 168 + 11, var5, var6, I18n.format("gui.done"))
            );
    }

    public static String getButtonText(ShaderOption par0, int par1) {
        String var2 = par0.getNameText();
        if (par0 instanceof ShaderOptionScreen) {
            ShaderOptionScreen var6 = (ShaderOptionScreen)par0;
            return var2 + "...";
        }

        IFontRenderer var3 = Config.getMinecraft().fontRendererObj;
        int var4 = (int)(var3.getStringWidth(": " + Lang.getOff()) + 5.0F);

        while (var3.getStringWidth(var2) + var4 >= par1 && var2.length() > 0) {
            var2 = var2.substring(0, var2.length() - 1);
        }

        String var7 = par0.isChanged() ? par0.getValueColor(par0.getValue()) : "";
        String var5 = par0.getValueText(par0.getValue());
        return var2 + ": " + var7 + var5;
    }

    @Override
    protected void actionPerformed(GuiButton par0) {
        if (par0.enabled) {
            if (par0.id < 200 && par0 instanceof GuiButtonShaderOption) {
                GuiButtonShaderOption var2 = (GuiButtonShaderOption)par0;
                ShaderOption var3 = var2.getShaderOption();
                if (var3 instanceof ShaderOptionScreen) {
                    String var8 = var3.getName();
                    GuiShaderOptions var5 = new GuiShaderOptions(this, this.settings, var8);
                    this.mc2.displayGuiScreen(var5);
                    return;
                }

                if (isShiftKeyDown()) {
                    var3.resetValue();
                } else if (var2.isSwitchable()) {
                    var3.nextValue();
                }

                this.updateAllButtons();
                this.changed = true;
            }

            if (par0.id == 201) {
                ShaderOption[] var6 = Shaders.getChangedOptions(Shaders.getShaderPackOptions());

                for (int var7 = 0; var7 < var6.length; var7++) {
                    ShaderOption var4 = var6[var7];
                    var4.resetValue();
                    this.changed = true;
                }

                this.updateAllButtons();
            }

            if (par0.id == 200) {
                if (this.changed) {
                    Shaders.saveShaderPackOptions();
                    this.changed = false;
                    Shaders.uninit();
                }

                this.mc2.displayGuiScreen(this.prevScreen);
            }
        }
    }

    @Override
    protected void actionPerformedRightClick(GuiButton par0) {
        if (par0 instanceof GuiButtonShaderOption) {
            GuiButtonShaderOption var2 = (GuiButtonShaderOption)par0;
            ShaderOption var3 = var2.getShaderOption();
            if (isShiftKeyDown()) {
                var3.resetValue();
            } else if (var2.isSwitchable()) {
                var3.prevValue();
            }

            this.updateAllButtons();
            this.changed = true;
        }
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
        if (this.changed) {
            Shaders.saveShaderPackOptions();
            this.changed = false;
            Shaders.uninit();
        }
    }

    private void updateAllButtons() {
        for (GuiButton var2 : this.buttonList) {
            if (var2 instanceof GuiButtonShaderOption) {
                GuiButtonShaderOption var3 = (GuiButtonShaderOption)var2;
                ShaderOption var4 = var3.getShaderOption();
                if (var4 instanceof ShaderOptionProfile) {
                    ShaderOptionProfile var5 = (ShaderOptionProfile)var4;
                    var5.updateProfile();
                }

                var3.displayString = getButtonText(var4, var3.getButtonWidth());
                var3.valueChanged();
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        if (this.screenText != null) {
            this.drawCenteredString(this.fontRendererObj, this.screenText, this.width / 2, 15, 16777215);
        } else {
            this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, 15, 16777215);
        }

        super.drawScreen(par0, par1, par2);
        this.tooltipManager.drawTooltips(par0, par1, this.buttonList);
    }
}
