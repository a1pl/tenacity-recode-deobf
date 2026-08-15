package dev.tenacity.ui.clickguis.compact.impl;


import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.animations.impl.EaseOutQuadAnimation;
import dev.tenacity.utils.misc.HoveringUtil;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.ui.Screen;
import dev.tenacity.ui.clickguis.compact.impl.CompactModuleSettingsPanel;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.Module;
import java.awt.Color;
import net.minecraft.client.gui.Gui;
import org.lwjglx.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class SettingComponents implements Screen {
    public final Module module;
    private final CompactModuleSettingsPanel f1201;
    private final Animation f1202 = new C75(300, 1.0, Direction.BACKWARDS);
    private final Animation f1203 = new C75(250, 1.0, Direction.BACKWARDS);
    private final Animation f1204 = new EaseOutQuadAnimation(250, 1.0, Direction.BACKWARDS);
    public Animation settingAnimation;
    public Animation openingAnimation;
    public float x;
    public float y;
    public float width;
    public float height;
    public float panelLimitY;
    public int alphaAnimation;
    private boolean f1205;
    private double f1206;

    public SettingComponents(Module par0) {
        this.module = par0;
        this.f1201 = new CompactModuleSettingsPanel(par0);
    }

    @Override
    public void initGui() {
        this.f1202.setDirection(this.module.isEnabled() ? Direction.FORWARDS : Direction.BACKWARDS);
        this.f1201.initGui();
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (this.module.isExpanded()) {
            this.f1201.keyTyped(par0, par1);
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        float var3 = this.alphaAnimation / 255.0F;
        Color var4 = new Color(43, 45, 50, this.alphaAnimation);
        Color var5 = new Color(255, 255, 255, this.alphaAnimation);
        Pair var6 = HUDMod.getClientColors();
        Color var7 = ColorUtil.applyOpacity((Color)var6.getFirst(), var3);
        Color var8 = ColorUtil.applyOpacity((Color)var6.getSecond(), var3);
        boolean var9 = HoveringUtil.isHovering(this.x, this.y, this.width, this.height, par0, par1);
        this.f1204.setDirection(var9 ? Direction.FORWARDS : Direction.BACKWARDS);
        Gui.drawRect2(
            this.x,
            this.y,
            this.width,
            this.height,
            ColorUtil.interpolateColor(var4, ColorUtil.brighter(var4, 0.8F), this.f1204.getOutput().floatValue())
        );
        C478.drawGradientLR(
            this.x, this.y, this.width, this.height, this.f1202.getOutput().floatValue() * var3, var7, var8
        );
        tenacityFont20.drawString(
            this.module.getName(), this.x + 5.0F, this.y + tenacityFont20.getMiddleOfBox(this.height), var5.getRGB()
        );
        if (Keyboard.isKeyDown(15) && this.module.getKeybind().getCode() != 0) {
            String var14 = Keyboard.getKeyName(this.module.getKeybind().getCode());
            tenacityFont20.drawString(
                var14,
                this.x + this.width - tenacityFont20.getStringWidth(var14) - 5.0F,
                this.y + tenacityFont20.getMiddleOfBox(this.height),
                var5.getRGB()
            );
        } else {
            float var10 = 6.0F;
            this.f1203.setDirection(this.module.isExpanded() ? Direction.FORWARDS : Direction.BACKWARDS);
            RenderUtil.resetColor();
            RenderUtil.drawClickGuiArrow(
                this.x + this.width - (var10 + 5.0F),
                this.y + this.height / 2.0F - 2.0F,
                var10,
                this.f1203,
                var5.getRGB()
            );
        }

        Color var15 = new Color(32, 32, 32, this.alphaAnimation);
        double var11 = this.f1201.settingSize * this.settingAnimation.getOutput();
        if (this.module.isExpanded() || !this.settingAnimation.isDone()) {
            Gui.drawRect2(this.x, this.y + this.height, this.width, (float)(var11 * this.height), var15.getRGB());
            float var13 = (float)(0.85 * this.f1202.getOutput()) * var3;
            C478.drawGradientLR(
                this.x, this.y + this.height, this.width, (float)(var11 * this.height), var13, var7, var8
            );
            this.f1201.x = this.x;
            this.f1201.y = this.y + this.height;
            this.f1201.width = this.width;
            this.f1201.rectHeight = this.height;
            this.f1201.panelLimitY = this.panelLimitY;
            this.f1201.alphaAnimation = this.alphaAnimation;
            this.f1201.settingHeightScissor = this.settingAnimation;
            if (!this.settingAnimation.isDone()) {
                GL11.glEnable(3089);
                RenderUtil.scissorStart(this.x, this.y + this.height, this.width, var11 * this.height);
                this.f1201.drawScreen(par0, par1);
                this.m1036(this.x, this.y, var11);
                RenderUtil.scissorEnd();
            } else {
                this.f1201.drawScreen(par0, par1);
                this.m1036(this.x, this.y, var11);
            }

            this.f1205 = this.f1201.isTyping();
        }

        this.f1206 = var11;
    }

    private void m1036(float par0, float par1, double par2) {
        Gui.drawGradientRect2(
            par0, par1 + this.height, this.width, 6.0, new Color(0, 0, 0, 60).getRGB(), new Color(0, 0, 0, 0).getRGB()
        );
        Gui.drawGradientRect2(
            par0,
            par1 + 11.0F + (float)(par2 * this.height),
            this.width,
            6.0,
            new Color(0, 0, 0, 0).getRGB(),
            new Color(0, 0, 0, 60).getRGB()
        );
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = this.isClickable(this.y, this.panelLimitY)
            && HoveringUtil.isHovering(this.x, this.y, this.width, this.height, par0, par1);
        if (var4) {
            switch (par2) {
                case 0:
                    this.f1202.setDirection(!this.module.isEnabled() ? Direction.FORWARDS : Direction.BACKWARDS);
                    this.module.toggleSilent();
                    break;
                case 1:
                    this.module.setExpanded(!this.module.isExpanded());
            }
        }

        if (this.module.isExpanded()) {
            this.f1201.mouseClicked(par0, par1, par2);
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        if (this.module.isExpanded()) {
            this.f1201.mouseReleased(par0, par1, par2);
        }
    }

    public double getSettingSize() {
        return this.f1206;
    }

    public boolean isClickable(float par0, float par1) {
        return par0 > par1 && par0 < par1 + Module.allowedClickGuiHeight + 17.0F;
    }

    public boolean isTyping() {
        return this.f1205;
    }
}
