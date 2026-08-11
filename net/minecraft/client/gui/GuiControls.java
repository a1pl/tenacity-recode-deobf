package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;

public class GuiControls extends GuiScreen {
    private static final GameSettings.Options[] optionsArr = new GameSettings.Options[]{
        GameSettings.Options.INVERT_MOUSE, GameSettings.Options.SENSITIVITY, GameSettings.Options.TOUCHSCREEN
    };
    private GuiScreen parentScreen;
    protected String screenTitle = "Controls";
    private GameSettings options;
    public KeyBinding buttonId = null;
    public long time;
    private GuiKeyBindingList keyBindingList;
    private GuiButton buttonReset;

    public GuiControls(GuiScreen par0, GameSettings par1) {
        this.parentScreen = par0;
        this.options = par1;
    }

    @Override
    public void initGui() {
        this.keyBindingList = new GuiKeyBindingList(this, this.mc2);
        this.buttonList
            .add(new GuiButton(200, this.width / 2 - 155, this.height - 29, 150, 20, I18n.format("gui.done")));
        this.buttonList
            .add(
                this.buttonReset = new GuiButton(
                    201, this.width / 2 - 155 + 160, this.height - 29, 150, 20, I18n.format("controls.resetAll")
                )
            );
        this.screenTitle = I18n.format("controls.title");
        int var1 = 0;

        for (GameSettings.Options var5 : optionsArr) {
            if (var5.getEnumFloat()) {
                this.buttonList
                    .add(
                        new GuiOptionSlider(
                            var5.returnEnumOrdinal(),
                            this.width / 2 - 155 + var1 % 2 * 160,
                            18 + 24 * (var1 >> 1),
                            var5
                        )
                    );
            } else {
                this.buttonList
                    .add(
                        new GuiOptionButton(
                            var5.returnEnumOrdinal(),
                            this.width / 2 - 155 + var1 % 2 * 160,
                            18 + 24 * (var1 >> 1),
                            var5,
                            this.options.getKeyBinding(var5)
                        )
                    );
            }

            var1++;
        }
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        this.keyBindingList.handleMouseInput();
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.id == 200) {
            this.mc2.gameSettings.saveOptions();
            this.mc2.displayGuiScreen(this.parentScreen);
        } else if (par0.id == 201) {
            for (KeyBinding var5 : this.mc2.gameSettings.keyBindings) {
                var5.setKeyCode(var5.getKeyCodeDefault());
            }

            KeyBinding.resetKeyBindingArrayAndHash();
        } else if (par0.id < 100 && par0 instanceof GuiOptionButton) {
            this.options.setOptionValue(((GuiOptionButton)par0).returnEnumOptions(), 1);
            par0.displayString = this.options.getKeyBinding(GameSettings.Options.getEnumOptions(par0.id));
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        if (this.buttonId != null) {
            this.options.setOptionKeyBinding(this.buttonId, -100 + par2);
            this.buttonId = null;
            KeyBinding.resetKeyBindingArrayAndHash();
        } else if (par2 != 0 || !this.keyBindingList.mouseClicked(par0, par1, par2)) {
            super.mouseClicked(par0, par1, par2);
        }
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        if (par2 != 0 || !this.keyBindingList.mouseReleased(par0, par1, par2)) {
            super.mouseReleased(par0, par1, par2);
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        if (this.buttonId != null) {
            if (par1 == 1) {
                this.options.setOptionKeyBinding(this.buttonId, 0);
            } else if (par1 != 0) {
                this.options.setOptionKeyBinding(this.buttonId, par1);
            } else if (par0 > 0) {
                this.options.setOptionKeyBinding(this.buttonId, par0 + 256);
            }

            this.buttonId = null;
            this.time = Minecraft.getSystemTime();
            KeyBinding.resetKeyBindingArrayAndHash();
        } else {
            super.keyTyped(par0, par1);
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.keyBindingList.drawScreen(par0, par1, par2);
        this.drawCenteredString(this.fontRendererObj, this.screenTitle, this.width / 2, 8, 16777215);
        boolean var4 = true;

        for (KeyBinding var8 : this.options.keyBindings) {
            if (var8.getKeyCode() != var8.getKeyCodeDefault()) {
                var4 = false;
                break;
            }
        }

        this.buttonReset.enabled = !var4;
        super.drawScreen(par0, par1, par2);
    }
}
