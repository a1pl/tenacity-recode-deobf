package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MathHelper;

public class GuiOptionSlider extends GuiButton {
    private float sliderValue = 1.0F;
    public boolean dragging;
    private GameSettings.Options options;
    private final float field_146132_r;
    private final float field_146131_s;

    public GuiOptionSlider(int par0, int par1, int par2, GameSettings.Options par3) {
        this(par0, par1, par2, par3, 0.0F, 1.0F);
    }

    public GuiOptionSlider(int par0, int par1, int par2, GameSettings.Options par3, float par4, float par5) {
        super(par0, par1, par2, 150, 20, "");
        this.options = par3;
        this.field_146132_r = par4;
        this.field_146131_s = par5;
        Minecraft var7 = Minecraft.getMinecraft();
        this.sliderValue = par3.normalizeValue(var7.gameSettings.getOptionFloatValue(par3));
        this.displayString = var7.gameSettings.getKeyBinding(par3);
    }

    @Override
    protected int getHoverState(boolean par0) {
        return 0;
    }

    @Override
    protected void mouseDragged(Minecraft par0, int par1, int par2) {
        if (this.visible) {
            if (this.dragging) {
                this.sliderValue = (float)(par1 - (this.xPosition + 4)) / (this.width - 8);
                this.sliderValue = MathHelper.clamp_float(this.sliderValue, 0.0F, 1.0F);
                float var4 = this.options.denormalizeValue(this.sliderValue);
                par0.gameSettings.setOptionFloatValue(this.options, var4);
                this.sliderValue = this.options.normalizeValue(var4);
                this.displayString = par0.gameSettings.getKeyBinding(this.options);
            }

            par0.getTextureManager().bindTexture(buttonTextures);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.drawTexturedModalRect(
                this.xPosition + (int)(this.sliderValue * (this.width - 8)), this.yPosition, 0, 66, 4, 20
            );
            this.drawTexturedModalRect(
                this.xPosition + (int)(this.sliderValue * (this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20
            );
        }
    }

    @Override
    public boolean mousePressed(Minecraft par0, int par1, int par2) {
        if (super.mousePressed(par0, par1, par2)) {
            this.sliderValue = (float)(par1 - (this.xPosition + 4)) / (this.width - 8);
            this.sliderValue = MathHelper.clamp_float(this.sliderValue, 0.0F, 1.0F);
            par0.gameSettings.setOptionFloatValue(this.options, this.options.denormalizeValue(this.sliderValue));
            this.displayString = par0.gameSettings.getKeyBinding(this.options);
            this.dragging = true;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void mouseReleased(int par0, int par1) {
        this.dragging = false;
    }
}
