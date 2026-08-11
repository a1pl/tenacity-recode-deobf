package net.optifine.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

public class GuiQualitySettingsOF extends GuiScreen {
    private GuiScreen prevScreen;
    protected String title;
    private GameSettings settings;
    private static GameSettings.Options[] enumOptions = new GameSettings.Options[]{
        GameSettings.Options.MIPMAP_LEVELS,
        GameSettings.Options.MIPMAP_TYPE,
        GameSettings.Options.AF_LEVEL,
        GameSettings.Options.AA_LEVEL,
        GameSettings.Options.CLEAR_WATER,
        GameSettings.Options.RANDOM_ENTITIES,
        GameSettings.Options.BETTER_GRASS,
        GameSettings.Options.BETTER_SNOW,
        GameSettings.Options.CUSTOM_FONTS,
        GameSettings.Options.CUSTOM_COLORS,
        GameSettings.Options.CONNECTED_TEXTURES,
        GameSettings.Options.NATURAL_TEXTURES,
        GameSettings.Options.CUSTOM_SKY,
        GameSettings.Options.CUSTOM_ITEMS,
        GameSettings.Options.CUSTOM_ENTITY_MODELS,
        GameSettings.Options.CUSTOM_GUIS,
        GameSettings.Options.EMISSIVE_TEXTURES
    };
    private TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderOptions());

    public GuiQualitySettingsOF(GuiScreen par0, GameSettings par1) {
        this.prevScreen = par0;
        this.settings = par1;
    }

    @Override
    public void initGui() {
        this.title = I18n.format("of.options.qualityTitle");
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

            if (par0.id != GameSettings.Options.AA_LEVEL.ordinal()) {
                ScaledResolution var2 = new ScaledResolution(this.mc2);
                this.setWorldAndResolution(this.mc2, var2.getScaledWidth(), var2.getScaledHeight());
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, this.title, this.width / 2, 15, 16777215);
        super.drawScreen(par0, par1, par2);
        this.tooltipManager.drawTooltips(par0, par1, this.buttonList);
    }
}
