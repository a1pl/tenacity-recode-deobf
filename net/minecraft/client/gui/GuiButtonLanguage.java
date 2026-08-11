package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;

public class GuiButtonLanguage extends GuiButton {
    public GuiButtonLanguage(int par0, int par1, int par2) {
        super(par0, par1, par2, 20, 20, "");
    }

    @Override
    public void drawButton(Minecraft par0, int par1, int par2) {
        if (this.visible) {
            par0.getTextureManager().bindTexture(GuiButton.buttonTextures);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            boolean var4 = par1 >= this.xPosition
                && par2 >= this.yPosition
                && par1 < this.xPosition + this.width
                && par2 < this.yPosition + this.height;
            int var5 = 106;
            if (var4) {
                var5 += this.height;
            }

            this.drawTexturedModalRect(this.xPosition, this.yPosition, 0, var5, this.width, this.height);
        }
    }
}
