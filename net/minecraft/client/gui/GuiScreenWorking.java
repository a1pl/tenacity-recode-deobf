package net.minecraft.client.gui;

import net.minecraft.util.IProgressUpdate;
import net.optifine.CustomLoadingScreen;
import net.optifine.CustomLoadingScreens;

public class GuiScreenWorking extends GuiScreen implements IProgressUpdate {
    private String field_146591_a = "";
    private String field_146589_f = "";
    private int progress;
    private boolean doneWorking;
    private CustomLoadingScreen customLoadingScreen = CustomLoadingScreens.getCustomLoadingScreen();

    @Override
    public void displaySavingString(String par0) {
        this.resetProgressAndMessage(par0);
    }

    @Override
    public void resetProgressAndMessage(String par0) {
        this.field_146591_a = par0;
        this.displayLoadingString("Working...");
    }

    @Override
    public void displayLoadingString(String par0) {
        this.field_146589_f = par0;
        this.setLoadingProgress(0);
    }

    @Override
    public void setLoadingProgress(int par0) {
        this.progress = par0;
    }

    @Override
    public void setDoneWorking() {
        this.doneWorking = true;
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        if (this.doneWorking) {
            this.mc2.displayGuiScreen(null);
        } else {
            if (this.customLoadingScreen != null && this.mc2.theWorld == null) {
                this.customLoadingScreen.drawBackground(this.width, this.height);
            } else {
                this.drawDefaultBackground();
            }

            if (this.progress > 0) {
                this.drawCenteredString(this.fontRendererObj, this.field_146591_a, this.width / 2, 70, 16777215);
                this.drawCenteredString(
                    this.fontRendererObj, this.field_146589_f + " " + this.progress + "%", this.width / 2, 90, 16777215
                );
            }

            super.drawScreen(par0, par1, par2);
        }
    }
}
