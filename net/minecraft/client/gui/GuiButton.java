package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public class GuiButton extends Gui {
    protected static final ResourceLocation buttonTextures = new ResourceLocation("textures/gui/widgets.png");
    protected int width = 200;
    protected int height = 20;
    public int xPosition;
    public int yPosition;
    public String displayString;
    public int id;
    public boolean enabled = true;
    public boolean visible = true;
    protected boolean hovered;

    public GuiButton(int par0, int par1, int par2, String par3) {
        this(par0, par1, par2, 200, 20, par3);
    }

    public GuiButton(int par0, int par1, int par2, int par3, int par4, String par5) {
        this.id = par0;
        this.xPosition = par1;
        this.yPosition = par2;
        this.width = par3;
        this.height = par4;
        this.displayString = par5;
    }

    protected int getHoverState(boolean par0) {
        byte var2 = 1;
        if (!this.enabled) {
            var2 = 0;
        } else if (par0) {
            var2 = 2;
        }

        return var2;
    }

    public void drawButton(Minecraft par0, int par1, int par2) {
        if (this.visible) {
            IFontRenderer var4 = par0.fontRendererObj;
            par0.getTextureManager().bindTexture(buttonTextures);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.hovered = par1 >= this.xPosition
                && par2 >= this.yPosition
                && par1 < this.xPosition + this.width
                && par2 < this.yPosition + this.height;
            int var5 = this.getHoverState(this.hovered);
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.blendFunc(770, 771);
            this.drawTexturedModalRect(this.xPosition, this.yPosition, 0, 46 + var5 * 20, this.width / 2, this.height);
            this.drawTexturedModalRect(
                this.xPosition + this.width / 2,
                this.yPosition,
                200 - this.width / 2,
                46 + var5 * 20,
                this.width / 2,
                this.height
            );
            this.mouseDragged(par0, par1, par2);
            int var6 = 14737632;
            if (!this.enabled) {
                var6 = 10526880;
            } else if (this.hovered) {
                var6 = 16777120;
            }

            this.drawCenteredString(
                var4, this.displayString, this.xPosition + this.width / 2, this.yPosition + (this.height - 8) / 2, var6
            );
        }
    }

    protected void mouseDragged(Minecraft par0, int par1, int par2) {
    }

    public void mouseReleased(int par0, int par1) {
    }

    public boolean mousePressed(Minecraft par0, int par1, int par2) {
        return this.enabled
            && this.visible
            && par1 >= this.xPosition
            && par2 >= this.yPosition
            && par1 < this.xPosition + this.width
            && par2 < this.yPosition + this.height;
    }

    public boolean isMouseOver() {
        return this.hovered;
    }

    public void drawButtonForegroundLayer(int par0, int par1) {
    }

    public void playPressSound(SoundHandler par0) {
        par0.playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0F));
    }

    public int getButtonWidth() {
        return this.width;
    }

    public void setWidth(int par0) {
        this.width = par0;
    }
}
