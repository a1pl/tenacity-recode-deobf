package net.optifine.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

public class GuiOtherSettingsOF extends GuiScreen implements GuiYesNoCallback {
    private GuiScreen prevScreen;
    protected String title;
    private GameSettings settings;
    private static GameSettings.Options[] enumOptions = new GameSettings.Options[]{
        GameSettings.Options.LAGOMETER,
        GameSettings.Options.PROFILER,
        GameSettings.Options.SHOW_FPS,
        GameSettings.Options.ADVANCED_TOOLTIPS,
        GameSettings.Options.WEATHER,
        GameSettings.Options.TIME,
        GameSettings.Options.USE_FULLSCREEN,
        GameSettings.Options.FULLSCREEN_MODE,
        GameSettings.Options.ANAGLYPH,
        GameSettings.Options.AUTOSAVE_TICKS,
        GameSettings.Options.SCREENSHOT_SIZE,
        GameSettings.Options.SHOW_GL_ERRORS
    };
    private TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderOptions());

    public GuiOtherSettingsOF(GuiScreen par0, GameSettings par1) {
        this.prevScreen = par0;
        this.settings = par1;
    }

    @Override
    public void initGui() {
        this.title = I18n.format("of.options.otherTitle");
        this.buttonList.clear();

        for (int var1 = 0; var1 < enumOptions.length; var1++) {
            GameSettings.Options var2 = enumOptions[var1];
            int var3 = this.width / 2 - 155 + var1 % 2 * 160;
            int var4 = this.height / 6 + 21 * (var1 / 2) - 12;
            if (!var2.getEnumFloat()) {
                this.buttonList
                    .add(
                        new GuiOptionButtonOF(
                            var2.returnEnumOrdinal(), var3, var4, var2, this.settings.getKeyBinding(var2)
                        )
                    );
            } else {
                this.buttonList.add(new GuiOptionSliderOF(var2.returnEnumOrdinal(), var3, var4, var2));
            }
        }

        this.buttonList
            .add(
                new GuiButton(
                    210, this.width / 2 - 100, this.height / 6 + 168 + 11 - 44, I18n.format("of.options.other.reset")
                )
            );
        this.buttonList
            .add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168 + 11, I18n.format("gui.done")));
    }

    @Override
    protected void actionPerformed(GuiButton par0) {
        if (par0.enabled) {
            if (par0.id < 200 && par0 instanceof GuiOptionButton) {
                this.settings.setOptionValue(((GuiOptionButton)par0).returnEnumOptions(), 1);
                par0.displayString = this.settings.getKeyBinding(GameSettings.Options.getEnumOptions(par0.id));
            }

            if (par0.id == 200) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(this.prevScreen);
            }

            if (par0.id == 210) {
                this.mc2.gameSettings.saveOptions();
                GuiYesNo var2 = new GuiYesNo(this, I18n.format("of.message.other.reset"), "", 9999);
                this.mc2.displayGuiScreen(var2);
            }
        }
    }

    @Override
    public void confirmClicked(boolean par0, int par1) {
        if (par0) {
            this.mc2.gameSettings.resetSettings();
        }

        this.mc2.displayGuiScreen(this);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, 15, 16777215);
        super.drawScreen(par0, par1, par2);
        this.tooltipManager.drawTooltips(par0, par1, this.buttonList);
    }
}
