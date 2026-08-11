package net.minecraft.client.gui;

import io.netty.buffer.Unpooled;
import java.io.IOException;
import net.minecraft.client.resources.I18n;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.util.IChatComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjglx.input.Keyboard;

public class GuiCommandBlock extends GuiScreen {
    private static final Logger field_146488_a = LogManager.getLogger();
    private GuiTextField commandTextField;
    private GuiTextField previousOutputTextField;
    private final CommandBlockLogic localCommandBlock;
    private GuiButton doneBtn;
    private GuiButton cancelBtn;
    private GuiButton field_175390_s;
    private boolean field_175389_t;

    public GuiCommandBlock(CommandBlockLogic par0) {
        this.localCommandBlock = par0;
    }

    @Override
    public void updateScreen() {
        this.commandTextField.updateCursorCounter();
    }

    @Override
    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.buttonList.clear();
        this.buttonList
            .add(
                this.doneBtn = new GuiButton(
                    0, this.width / 2 - 4 - 150, this.height / 4 + 120 + 12, 150, 20, I18n.format("gui.done")
                )
            );
        this.buttonList
            .add(
                this.cancelBtn = new GuiButton(
                    1, this.width / 2 + 4, this.height / 4 + 120 + 12, 150, 20, I18n.format("gui.cancel")
                )
            );
        this.buttonList.add(this.field_175390_s = new GuiButton(4, this.width / 2 + 150 - 20, 150, 20, 20, "O"));
        this.commandTextField = new GuiTextField(2, this.fontRendererObj, this.width / 2 - 150, 50, 300, 20);
        this.commandTextField.setMaxStringLength(32767);
        this.commandTextField.setFocused(true);
        this.commandTextField.setText(this.localCommandBlock.getCommand());
        this.previousOutputTextField = new GuiTextField(3, this.fontRendererObj, this.width / 2 - 150, 150, 276, 20);
        this.previousOutputTextField.setMaxStringLength(32767);
        this.previousOutputTextField.setEnabled(false);
        this.previousOutputTextField.setText("-");
        this.field_175389_t = this.localCommandBlock.shouldTrackOutput();
        this.func_175388_a();
        this.doneBtn.enabled = this.commandTextField.getText().trim().length() > 0;
    }

    @Override
    public void onGuiClosed() {
        Keyboard.enableRepeatEvents(false);
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.enabled) {
            if (par0.id == 1) {
                this.localCommandBlock.setTrackOutput(this.field_175389_t);
                this.mc2.displayGuiScreen((GuiScreen)null);
            } else if (par0.id == 0) {
                PacketBuffer var2 = new PacketBuffer(Unpooled.buffer());
                var2.writeByte(this.localCommandBlock.func_145751_f());
                this.localCommandBlock.func_145757_a(var2);
                var2.writeString(this.commandTextField.getText());
                var2.writeBoolean(this.localCommandBlock.shouldTrackOutput());
                this.mc2.getNetHandler().addToSendQueue(new C17PacketCustomPayload("MC|AdvCdm", var2));
                if (!this.localCommandBlock.shouldTrackOutput()) {
                    this.localCommandBlock.setLastOutput((IChatComponent)null);
                }

                this.mc2.displayGuiScreen((GuiScreen)null);
            } else if (par0.id == 4) {
                this.localCommandBlock.setTrackOutput(!this.localCommandBlock.shouldTrackOutput());
                this.func_175388_a();
            }
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        this.commandTextField.textboxKeyTyped(par0, par1);
        this.previousOutputTextField.textboxKeyTyped(par0, par1);
        this.doneBtn.enabled = this.commandTextField.getText().trim().length() > 0;
        if (par1 == 28 || par1 == 156) {
            this.actionPerformed(this.doneBtn);
        } else if (par1 == 1) {
            this.actionPerformed(this.cancelBtn);
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) throws IOException {
        super.mouseClicked(par0, par1, par2);
        this.commandTextField.mouseClicked(par0, par1, par2);
        this.previousOutputTextField.mouseClicked(par0, par1, par2);
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, I18n.format("advMode.setCommand"), this.width / 2, 20, 16777215);
        this.drawString(this.fontRendererObj, I18n.format("advMode.command"), this.width / 2 - 150, 37, 10526880);
        this.commandTextField.drawTextBox();
        int var4 = 75;
        int var5 = 0;
        this.drawString(
            this.fontRendererObj,
            I18n.format("advMode.nearestPlayer"),
            this.width / 2 - 150,
            var4 + var5++ * this.fontRendererObj.FONT_HEIGHT,
            10526880
        );
        this.drawString(
            this.fontRendererObj,
            I18n.format("advMode.randomPlayer"),
            this.width / 2 - 150,
            var4 + var5++ * this.fontRendererObj.FONT_HEIGHT,
            10526880
        );
        this.drawString(
            this.fontRendererObj,
            I18n.format("advMode.allPlayers"),
            this.width / 2 - 150,
            var4 + var5++ * this.fontRendererObj.FONT_HEIGHT,
            10526880
        );
        this.drawString(
            this.fontRendererObj,
            I18n.format("advMode.allEntities"),
            this.width / 2 - 150,
            var4 + var5++ * this.fontRendererObj.FONT_HEIGHT,
            10526880
        );
        this.drawString(
            this.fontRendererObj, "", this.width / 2 - 150, var4 + var5++ * this.fontRendererObj.FONT_HEIGHT, 10526880
        );
        if (this.previousOutputTextField.getText().length() > 0) {
            var4 = var4 + var5 * this.fontRendererObj.FONT_HEIGHT + 16;
            this.drawString(
                this.fontRendererObj, I18n.format("advMode.previousOutput"), this.width / 2 - 150, var4, 10526880
            );
            this.previousOutputTextField.drawTextBox();
        }

        super.drawScreen(par0, par1, par2);
    }

    private void func_175388_a() {
        if (this.localCommandBlock.shouldTrackOutput()) {
            this.field_175390_s.displayString = "O";
            if (this.localCommandBlock.getLastOutput() != null) {
                this.previousOutputTextField.setText(this.localCommandBlock.getLastOutput().getUnformattedText());
            }
        } else {
            this.field_175390_s.displayString = "X";
            this.previousOutputTextField.setText("-");
        }
    }
}
