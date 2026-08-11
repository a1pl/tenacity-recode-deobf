package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.resources.I18n;
import net.minecraft.network.play.client.C0BPacketEntityAction;

public class GuiSleepMP extends GuiChat {
    @Override
    public void initGui() {
        super.initGui();
        this.buttonList
            .add(new GuiButton(1, this.width / 2 - 100, this.height - 40, I18n.format("multiplayer.stopSleeping")));
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
        if (par1 == 1) {
            this.wakeFromSleep();
        } else if (par1 != 28 && par1 != 156) {
            super.keyTyped(par0, par1);
        } else {
            String var3 = this.inputField.getText().trim();
            if (!var3.isEmpty()) {
                this.mc2.thePlayer.sendChatMessage(var3);
            }

            this.inputField.setText("");
            this.mc2.ingameGUI.getChatGUI().resetScroll();
        }
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        if (par0.id == 1) {
            this.wakeFromSleep();
        } else {
            super.actionPerformed(par0);
        }
    }

    private void wakeFromSleep() {
        NetHandlerPlayClient var1 = this.mc2.thePlayer.sendQueue;
        var1.addToSendQueue(new C0BPacketEntityAction(this.mc2.thePlayer, C0BPacketEntityAction.Action.STOP_SLEEPING));
    }
}
