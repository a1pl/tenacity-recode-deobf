package net.optifine.gui;

import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiVideoSettings;
import net.minecraft.src.Config;
import net.optifine.shaders.Shaders;

public class GuiChatOF extends GuiChat {
    private static final String CMD_RELOAD_SHADERS = "/reloadShaders";
    private static final String CMD_RELOAD_CHUNKS = "/reloadChunks";

    public GuiChatOF(GuiChat par0) {
        super(GuiVideoSettings.getGuiChatText(par0));
    }

    @Override
    public void sendChatMessage(String par0) {
        if (this.checkCustomCommand(par0)) {
            this.mc2.ingameGUI.getChatGUI().addToSentMessages(par0);
        } else {
            super.sendChatMessage(par0);
        }
    }

    private boolean checkCustomCommand(String par0) {
        if (par0 == null) {
            return false;
        }

        par0 = par0.trim();
        if (par0.equals("/reloadShaders")) {
            if (Config.isShaders()) {
                Shaders.uninit();
                Shaders.loadShaderPack();
            }

            return true;
        } else if (par0.equals("/reloadChunks")) {
            this.mc2.renderGlobal.loadRenderers();
            return true;
        } else {
            return false;
        }
    }
}
