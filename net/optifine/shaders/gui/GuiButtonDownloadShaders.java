package net.optifine.shaders.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public class GuiButtonDownloadShaders extends GuiButton {
    public GuiButtonDownloadShaders(int par0, int par1, int par2) {
        super(par0, par1, par2, 22, 20, "");
    }

    @Override
    public void drawButton(Minecraft par0, int par1, int par2) {
        if (this.visible) {
            super.drawButton(par0, par1, par2);
            ResourceLocation var4 = new ResourceLocation("optifine/textures/icons.png");
            par0.getTextureManager().bindTexture(var4);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.drawTexturedModalRect(this.xPosition + 3, this.yPosition + 2, 0, 0, 16, 16);
        }
    }
}
