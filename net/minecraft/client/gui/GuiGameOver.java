package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.EnumChatFormatting;

public class GuiGameOver extends GuiScreen implements GuiYesNoCallback {
    private int enableButtonsTimer;
    private boolean field_146346_f = false;

    @Override
    public void initGui() {
        this.buttonList.clear();
        if (this.mc2.theWorld.getWorldInfo().isHardcoreModeEnabled()) {
            if (this.mc2.isIntegratedServerRunning()) {
                this.buttonList
                    .add(
                        new GuiButton(
                            1, this.width / 2 - 100, this.height / 4 + 96, I18n.format("deathScreen.deleteWorld")
                        )
                    );
            } else {
                this.buttonList
                    .add(
                        new GuiButton(
                            1, this.width / 2 - 100, this.height / 4 + 96, I18n.format("deathScreen.leaveServer")
                        )
                    );
            }
        } else {
            this.buttonList
                .add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 72, I18n.format("deathScreen.respawn")));
            this.buttonList
                .add(
                    new GuiButton(1, this.width / 2 - 100, this.height / 4 + 96, I18n.format("deathScreen.titleScreen"))
                );
            if (this.mc2.getSession() == null) {
                this.buttonList.get(1).enabled = false;
            }
        }

        for (GuiButton var2 : this.buttonList) {
            var2.enabled = false;
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) throws IOException {
    }

    @Override
    protected void actionPerformed(GuiButton par0) throws IOException {
        switch (par0.id) {
            case 0:
                this.mc2.thePlayer.respawnPlayer();
                this.mc2.displayGuiScreen((GuiScreen)null);
                break;
            case 1:
                if (this.mc2.theWorld.getWorldInfo().isHardcoreModeEnabled()) {
                    this.mc2.displayGuiScreen(new GuiMainMenu());
                } else {
                    GuiYesNo var2 = new GuiYesNo(
                        this,
                        I18n.format("deathScreen.quit.confirm"),
                        "",
                        I18n.format("deathScreen.titleScreen"),
                        I18n.format("deathScreen.respawn"),
                        0
                    );
                    this.mc2.displayGuiScreen(var2);
                    var2.setButtonDelay(20);
                }
        }
    }

    @Override
    public void confirmClicked(boolean par0, int par1) {
        if (par0) {
            this.mc2.theWorld.sendQuittingDisconnectingPacket();
            this.mc2.loadWorld((WorldClient)null);
            this.mc2.displayGuiScreen(new GuiMainMenu());
        } else {
            this.mc2.thePlayer.respawnPlayer();
            this.mc2.displayGuiScreen((GuiScreen)null);
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        drawGradientRect(0.0, 0.0, this.width, this.height, 1615855616, -1602211792);
        GlStateManager.pushMatrix();
        GlStateManager.scale(2.0F, 2.0F, 2.0F);
        boolean var4 = this.mc2.theWorld.getWorldInfo().isHardcoreModeEnabled();
        String var5 = var4 ? I18n.format("deathScreen.title.hardcore") : I18n.format("deathScreen.title");
        this.drawCenteredString(this.fontRendererObj, var5, this.width / 2 / 2, 30, 16777215);
        GlStateManager.popMatrix();
        if (var4) {
            this.drawCenteredString(
                this.fontRendererObj, I18n.format("deathScreen.hardcoreInfo"), this.width / 2, 144, 16777215
            );
        }

        this.drawCenteredString(
            this.fontRendererObj,
            I18n.format("deathScreen.score") + ": " + EnumChatFormatting.YELLOW + this.mc2.thePlayer.getScore(),
            this.width / 2,
            100,
            16777215
        );
        super.drawScreen(par0, par1, par2);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    public void updateScreen() {
        super.updateScreen();
        this.enableButtonsTimer++;
        if (this.enableButtonsTimer == 20) {
            for (GuiButton var2 : this.buttonList) {
                var2.enabled = true;
            }
        }
    }
}
