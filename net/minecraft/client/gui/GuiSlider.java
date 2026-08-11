package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;

public class GuiSlider extends GuiButton {
    private float sliderPosition = 1.0F;
    public boolean isMouseDown;
    private String name;
    private final float min;
    private final float max;
    private final GuiPageButtonList.GuiResponder responder;
    private GuiSlider.FormatHelper formatHelper;

    public GuiSlider(
        GuiPageButtonList.GuiResponder par0,
        int par1,
        int par2,
        int par3,
        String par4,
        float par5,
        float par6,
        float par7,
        GuiSlider.FormatHelper par8
    ) {
        super(par1, par2, par3, 150, 20, "");
        this.name = par4;
        this.min = par5;
        this.max = par6;
        this.sliderPosition = (par7 - par5) / (par6 - par5);
        this.formatHelper = par8;
        this.responder = par0;
        this.displayString = this.getDisplayString();
    }

    public float func_175220_c() {
        return this.min + (this.max - this.min) * this.sliderPosition;
    }

    public void func_175218_a(float par0, boolean par1) {
        this.sliderPosition = (par0 - this.min) / (this.max - this.min);
        this.displayString = this.getDisplayString();
        if (par1) {
            this.responder.onTick(this.id, this.func_175220_c());
        }
    }

    public float func_175217_d() {
        return this.sliderPosition;
    }

    private String getDisplayString() {
        return this.formatHelper == null
            ? I18n.format(this.name) + ": " + this.func_175220_c()
            : this.formatHelper.getText(this.id, I18n.format(this.name), this.func_175220_c());
    }

    @Override
    protected int getHoverState(boolean par0) {
        return 0;
    }

    @Override
    protected void mouseDragged(Minecraft par0, int par1, int par2) {
        if (this.visible) {
            if (this.isMouseDown) {
                this.sliderPosition = (float)(par1 - (this.xPosition + 4)) / (this.width - 8);
                if (this.sliderPosition < 0.0F) {
                    this.sliderPosition = 0.0F;
                }

                if (this.sliderPosition > 1.0F) {
                    this.sliderPosition = 1.0F;
                }

                this.displayString = this.getDisplayString();
                this.responder.onTick(this.id, this.func_175220_c());
            }

            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            this.drawTexturedModalRect(
                this.xPosition + (int)(this.sliderPosition * (this.width - 8)), this.yPosition, 0, 66, 4, 20
            );
            this.drawTexturedModalRect(
                this.xPosition + (int)(this.sliderPosition * (this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20
            );
        }
    }

    public void func_175219_a(float par0) {
        this.sliderPosition = par0;
        this.displayString = this.getDisplayString();
        this.responder.onTick(this.id, this.func_175220_c());
    }

    @Override
    public boolean mousePressed(Minecraft par0, int par1, int par2) {
        if (super.mousePressed(par0, par1, par2)) {
            this.sliderPosition = (float)(par1 - (this.xPosition + 4)) / (this.width - 8);
            if (this.sliderPosition < 0.0F) {
                this.sliderPosition = 0.0F;
            }

            if (this.sliderPosition > 1.0F) {
                this.sliderPosition = 1.0F;
            }

            this.displayString = this.getDisplayString();
            this.responder.onTick(this.id, this.func_175220_c());
            this.isMouseDown = true;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void mouseReleased(int par0, int par1) {
        this.isMouseDown = false;
    }

    public interface FormatHelper {
        String getText(int par0, String par1, float par2);
    }
}
