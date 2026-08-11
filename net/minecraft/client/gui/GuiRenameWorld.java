package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.resources.I18n;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.WorldInfo;
import org.lwjglx.input.Keyboard;

public class GuiRenameWorld extends GuiScreen {
    private GuiScreen parentScreen;
    private GuiTextField field_146583_f;
    private final String saveName;

    public GuiRenameWorld(GuiScreen par0, String par1) {
        this.parentScreen = par0;
        this.saveName = par1;
    }

    @Override
    public void updateScreen() {
        this.field_146583_f.updateCursorCounter();
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.buttonList.clear();
        this.buttonList
            .add(
                new GuiButton(
                    0, this.width / 2 - 100, this.height / 4 + 96 + 12, I18n.format("selectWorld.renameButton")
                )
            );
        this.buttonList
            .add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + 12, I18n.format("gui.cancel")));
        ISaveFormat var1 = this.mc2.getSaveLoader();
        WorldInfo var2 = var1.getWorldInfo(this.saveName);
        String var3 = var2.getWorldName();
        this.field_146583_f = new GuiTextField(2, this.fontRendererObj, this.width / 2 - 100, 60, 200, 20);
        this.field_146583_f.setFocused(true);
        this.field_146583_f.setText(var3);
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            if (par0.id == 1) {
                this.mc2.displayGuiScreen(this.parentScreen);
            } else if (par0.id == 0) {
                ISaveFormat var2 = this.mc2.getSaveLoader();
                var2.renameWorld(this.saveName, this.field_146583_f.getText().trim());
                this.mc2.displayGuiScreen(this.parentScreen);
            }
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        this.field_146583_f.textboxKeyTyped(par0, par1);
        this.buttonList.get(0).enabled = this.field_146583_f.getText().trim().length() > 0;
        if (par1 == 28 || par1 == 156) {
            this.actionPerformed(this.buttonList.get(0));
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        super.mouseClicked(par0, par1, par2);
        this.field_146583_f.mouseClicked(par0, par1, par2);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(
            this.fontRendererObj, I18n.format("selectWorld.renameTitle"), this.width / 2, 20, 16777215
        );
        this.drawString(this.fontRendererObj, I18n.format("selectWorld.enterName"), this.width / 2 - 100, 47, 10526880);
        this.field_146583_f.drawTextBox();
        super.drawScreen(par0, par1, par2);
    }
}
