package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.src.Config;
import net.optifine.Lang;
import net.optifine.gui.GuiAnimationSettingsOF;
import net.optifine.gui.GuiDetailSettingsOF;
import net.optifine.gui.GuiOptionButtonOF;
import net.optifine.gui.GuiOptionSliderOF;
import net.optifine.gui.GuiOtherSettingsOF;
import net.optifine.gui.GuiPerformanceSettingsOF;
import net.optifine.gui.GuiQualitySettingsOF;
import net.optifine.gui.GuiScreenOF;
import net.optifine.gui.TooltipManager;
import net.optifine.gui.TooltipProviderOptions;
import net.optifine.shaders.gui.GuiShaders;

public class GuiVideoSettings extends GuiScreenOF {
    private GuiScreen parentGuiScreen;
    protected String screenTitle = "Video Settings";
    private GameSettings guiGameSettings;
    private static GameSettings.Options[] videoOptions = new GameSettings.Options[]{
        GameSettings.Options.GRAPHICS,
        GameSettings.Options.RENDER_DISTANCE,
        GameSettings.Options.AMBIENT_OCCLUSION,
        GameSettings.Options.FRAMERATE_LIMIT,
        GameSettings.Options.AO_LEVEL,
        GameSettings.Options.VIEW_BOBBING,
        GameSettings.Options.GUI_SCALE,
        GameSettings.Options.USE_VBO,
        GameSettings.Options.GAMMA,
        GameSettings.Options.BLOCK_ALTERNATIVES,
        GameSettings.Options.DYNAMIC_LIGHTS,
        GameSettings.Options.DYNAMIC_FOV
    };
    private TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderOptions());

    public GuiVideoSettings(GuiScreen par0, GameSettings par1) {
        this.parentGuiScreen = par0;
        this.guiGameSettings = par1;
    }

    @Override
    public void initGui() {
        this.screenTitle = I18n.format("options.videoTitle");
        this.buttonList.clear();

        for (int var1 = 0; var1 < videoOptions.length; var1++) {
            GameSettings.Options var2 = videoOptions[var1];
            if (var2 != null) {
                int var3 = this.width / 2 - 155 + var1 % 2 * 160;
                int var4 = this.height / 6 + 21 * (var1 / 2) - 12;
                if (var2.getEnumFloat()) {
                    this.buttonList.add(new GuiOptionSliderOF(var2.returnEnumOrdinal(), var3, var4, var2));
                } else {
                    this.buttonList
                        .add(
                            new GuiOptionButtonOF(
                                var2.returnEnumOrdinal(), var3, var4, var2, this.guiGameSettings.getKeyBinding(var2)
                            )
                        );
                }
            }
        }

        int var5 = this.height / 6 + 21 * (videoOptions.length / 2) - 12;
        int var9 = 0;
        var9 = this.width / 2 - 155 + 0;
        this.buttonList.add(new GuiOptionButton(231, var9, var5, Lang.get("of.options.shaders")));
        var9 = this.width / 2 - 155 + 160;
        this.buttonList.add(new GuiOptionButton(202, var9, var5, Lang.get("of.options.quality")));
        var5 += 21;
        var9 = this.width / 2 - 155 + 0;
        this.buttonList.add(new GuiOptionButton(201, var9, var5, Lang.get("of.options.details")));
        var9 = this.width / 2 - 155 + 160;
        this.buttonList.add(new GuiOptionButton(212, var9, var5, Lang.get("of.options.performance")));
        var5 += 21;
        var9 = this.width / 2 - 155 + 0;
        this.buttonList.add(new GuiOptionButton(211, var9, var5, Lang.get("of.options.animations")));
        var9 = this.width / 2 - 155 + 160;
        this.buttonList.add(new GuiOptionButton(222, var9, var5, Lang.get("of.options.other")));
        var5 += 21;
        this.buttonList
            .add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168 + 11, I18n.format("gui.done")));
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        this.actionPerformed(par0, 1);
    }

    @Override
    protected void actionPerformedRightClick(GuiButton par0) {
        if (par0.id == GameSettings.Options.GUI_SCALE.ordinal()) {
            this.actionPerformed(par0, -1);
        }
    }

    private void actionPerformed(GuiButton par0, int par1) {
        if (par0.enabled) {
            int var3 = this.guiGameSettings.guiScale;
            if (par0.id < 200 && par0 instanceof GuiOptionButton) {
                this.guiGameSettings.setOptionValue(((GuiOptionButton)par0).returnEnumOptions(), par1);
                par0.displayString = this.guiGameSettings.getKeyBinding(GameSettings.Options.getEnumOptions(par0.id));
            }

            if (par0.id == 200) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(this.parentGuiScreen);
            }

            if (this.guiGameSettings.guiScale != var3) {
                ScaledResolution var4 = new ScaledResolution(this.mc2);
                int var5 = var4.getScaledWidth();
                int var6 = var4.getScaledHeight();
                this.setWorldAndResolution(this.mc2, var5, var6);
            }

            if (par0.id == 201) {
                this.mc2.gameSettings.saveOptions();
                GuiDetailSettingsOF var7 = new GuiDetailSettingsOF(this, this.guiGameSettings);
                this.mc2.displayGuiScreen(var7);
            }

            if (par0.id == 202) {
                this.mc2.gameSettings.saveOptions();
                GuiQualitySettingsOF var8 = new GuiQualitySettingsOF(this, this.guiGameSettings);
                this.mc2.displayGuiScreen(var8);
            }

            if (par0.id == 211) {
                this.mc2.gameSettings.saveOptions();
                GuiAnimationSettingsOF var9 = new GuiAnimationSettingsOF(this, this.guiGameSettings);
                this.mc2.displayGuiScreen(var9);
            }

            if (par0.id == 212) {
                this.mc2.gameSettings.saveOptions();
                GuiPerformanceSettingsOF var10 = new GuiPerformanceSettingsOF(this, this.guiGameSettings);
                this.mc2.displayGuiScreen(var10);
            }

            if (par0.id == 222) {
                this.mc2.gameSettings.saveOptions();
                GuiOtherSettingsOF var11 = new GuiOtherSettingsOF(this, this.guiGameSettings);
                this.mc2.displayGuiScreen(var11);
            }

            if (par0.id == 231) {
                if (Config.isAntialiasing() || Config.isAntialiasingConfigured()) {
                    Config.showGuiMessage(Lang.get("of.message.shaders.aa1"), Lang.get("of.message.shaders.aa2"));
                    return;
                }

                if (Config.isAnisotropicFiltering()) {
                    Config.showGuiMessage(Lang.get("of.message.shaders.af1"), Lang.get("of.message.shaders.af2"));
                    return;
                }

                if (Config.getGameSettings().anaglyph) {
                    Config.showGuiMessage(Lang.get("of.message.shaders.an1"), Lang.get("of.message.shaders.an2"));
                    return;
                }

                this.mc2.gameSettings.saveOptions();
                GuiShaders var12 = new GuiShaders(this, this.guiGameSettings);
                this.mc2.displayGuiScreen(var12);
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, this.screenTitle, this.width / 2, 15, 16777215);
        String var4 = Config.getVersion();
        String var5 = "HD_U";
        if (var5.equals("HD")) {
            var4 = "OptiFine HD M5";
        }

        if (var5.equals("HD_U")) {
            var4 = "OptiFine HD M5 Ultra";
        }

        if (var5.equals("L")) {
            var4 = "OptiFine M5 Light";
        }

        this.drawString(this.fontRendererObj, var4, 2, this.height - 10, 8421504);
        String var6 = "Minecraft 1.8.9";
        int var7 = (int)this.fontRendererObj.getStringWidth(var6);
        this.drawString(this.fontRendererObj, var6, this.width - var7 - 2, this.height - 10, 8421504);
        super.drawScreen(par0, par1, par2);
        this.tooltipManager.drawTooltips(par0, par1, this.buttonList);
    }

    public static int getButtonWidth(GuiButton par0) {
        return par0.width;
    }

    public static int getButtonHeight(GuiButton par0) {
        return par0.height;
    }

    public static void drawGradientRect(GuiScreen par0, int par1, int par2, int par3, int par4, int par5, int par6) {
        GuiScreen.drawGradientRect(par1, par2, par3, par4, par5, par6);
    }

    public static String getGuiChatText(GuiChat par0) {
        return par0.inputField.getText();
    }
}
