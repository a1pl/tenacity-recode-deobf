package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

public class ScreenChatOptions extends GuiScreen {
    private static final GameSettings.Options[] field_146399_a = new GameSettings.Options[]{
        GameSettings.Options.CHAT_VISIBILITY,
        GameSettings.Options.CHAT_COLOR,
        GameSettings.Options.CHAT_LINKS,
        GameSettings.Options.CHAT_OPACITY,
        GameSettings.Options.CHAT_LINKS_PROMPT,
        GameSettings.Options.CHAT_SCALE,
        GameSettings.Options.CHAT_HEIGHT_FOCUSED,
        GameSettings.Options.CHAT_HEIGHT_UNFOCUSED,
        GameSettings.Options.CHAT_WIDTH,
        GameSettings.Options.REDUCED_DEBUG_INFO
    };
    private final GuiScreen parentScreen;
    private final GameSettings game_settings;
    private String field_146401_i;

    public ScreenChatOptions(GuiScreen par0, GameSettings par1) {
        this.parentScreen = par0;
        this.game_settings = par1;
    }

    @Override
    public void initGui() {
        int var1 = 0;
        this.field_146401_i = I18n.format("options.chat.title");

        for (GameSettings.Options var5 : field_146399_a) {
            if (var5.getEnumFloat()) {
                this.buttonList
                    .add(
                        new GuiOptionSlider(
                            var5.returnEnumOrdinal(),
                            this.width / 2 - 155 + var1 % 2 * 160,
                            this.height / 6 + 24 * (var1 >> 1),
                            var5
                        )
                    );
            } else {
                this.buttonList
                    .add(
                        new GuiOptionButton(
                            var5.returnEnumOrdinal(),
                            this.width / 2 - 155 + var1 % 2 * 160,
                            this.height / 6 + 24 * (var1 >> 1),
                            var5,
                            this.game_settings.getKeyBinding(var5)
                        )
                    );
            }

            var1++;
        }

        this.buttonList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 120, I18n.format("gui.done")));
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            if (par0.id < 100 && par0 instanceof GuiOptionButton) {
                this.game_settings.setOptionValue(((GuiOptionButton)par0).returnEnumOptions(), 1);
                par0.displayString = this.game_settings.getKeyBinding(GameSettings.Options.getEnumOptions(par0.id));
            }

            if (par0.id == 200) {
                this.mc2.gameSettings.saveOptions();
                this.mc2.displayGuiScreen(this.parentScreen);
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, this.field_146401_i, this.width / 2, 20, 16777215);
        super.drawScreen(par0, par1, par2);
    }
}
