package dev.tenacity.ui.sidegui.panels.infopanel;

import dev.tenacity.ui.Screen;
import dev.tenacity.utils.animations.impl.EaseOutExpo;
import dev.tenacity.utils.misc.HoveringUtil;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.render.RoundedUtil;
import java.awt.Color;
import java.util.List;

public class InfoButton implements Screen {
    private final String f2509;
    private final String f2510;
    private float f2511;
    private float f2512;
    private float f2513;
    private float f2514;
    private float f2515;
    private float f2516 = 1.0F;
    private final Animation f2517 = new EaseOutExpo(250, 1.0).setDirection(Direction.BACKWARDS);
    private final Animation f2518 = new EaseOutExpo(250, 1.0).setDirection(Direction.BACKWARDS);

    public InfoButton(String par0, String par1) {
        this.f2509 = par0;
        this.f2510 = par1;
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        Color var3 = ColorUtil.applyOpacity(Color.WHITE, this.f2515);
        boolean var4 = HoveringUtil.isHovering(this.f2511, this.f2512, this.f2513, this.f2514, par0, par1);
        this.f2518.setDirection(var4 ? Direction.FORWARDS : Direction.BACKWARDS);
        this.f2518.setDuration(var4 ? 200 : 400);
        float var5 = 0.0F;
        if (!this.f2517.isDone() || this.f2517.finished(Direction.FORWARDS)) {
            float var6 = 3.0F;
            float var7 = this.f2517.getOutput().floatValue();
            List var8 = tenacityFont16.getWrappedLines(this.f2510, this.f2511 + 5.0F, this.f2513 - 5.0F, var6);
            byte var9 = 3;
            float var10 = var8.size() * (tenacityFont16.getHeight() + var6) + 4.0F;
            float var11 = this.f2514 + var10 + var9 * 2;
            RenderUtil.scissorStart(this.f2511 - 1.0F, this.f2512 + 5.0F, this.f2513 + 2.0F, var11 - 5.0F);
            float var12 = this.f2512 + this.f2514 + var9 - (var9 + var10) * (1.0F - var7);
            RoundedUtil.drawRound(this.f2511, var12, this.f2513, var10, 5.0F, ColorUtil.tripleColor(55, this.f2515));

            for (String var14 : var8) {
                tenacityFont16.drawString(var14, this.f2511 + 3.0F, var12 + 3.5F, var3);
                var12 += tenacityFont16.getHeight() + var6;
            }

            RenderUtil.scissorEnd();
            var5 = (var10 + var9) * var7 / this.f2514;
        }

        int var15 = (int)(5.0F * this.f2518.getOutput().floatValue());
        RoundedUtil.drawRound(this.f2511, this.f2512, this.f2513, this.f2514, 5.0F, ColorUtil.tripleColor(37 + var15, this.f2515));
        tenacityBoldFont18.drawString(
            this.f2509, this.f2511 + 5.0F, this.f2512 + tenacityBoldFont18.getMiddleOfBox(this.f2514), var3
        );
        float var16 = this.f2511 + this.f2513 - (iconFont20.getStringWidth("z") + 5.0F);
        float var17 = this.f2512 + iconFont20.getMiddleOfBox(this.f2514) + 1.0F;
        RenderUtil.rotateStart(
            var16,
            var17,
            iconFont20.getStringWidth("z"),
            iconFont20.getHeight(),
            180.0F * this.f2517.getOutput().floatValue()
        );
        iconFont20.drawString("z", var16, var17, var3);
        RenderUtil.rotateEnd();
        this.f2516 = 1.0F + var5;
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        if (HoveringUtil.isHovering(this.f2511, this.f2512, this.f2513, this.f2514, par0, par1) && par2 == 1) {
            this.f2517.changeDirection();
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public String getQuestion() {
        return this.f2509;
    }

    public String getAnswer() {
        return this.f2510;
    }

    public float getX() {
        return this.f2511;
    }

    public float getY() {
        return this.f2512;
    }

    public float getWidth() {
        return this.f2513;
    }

    public float getHeight() {
        return this.f2514;
    }

    public float getAlpha() {
        return this.f2515;
    }

    public float getCount() {
        return this.f2516;
    }

    public Animation getOpenAnimation() {
        return this.f2517;
    }

    public Animation getHoverAnimation() {
        return this.f2518;
    }

    public void setX(float par0) {
        this.f2511 = par0;
    }

    public void setY(float par0) {
        this.f2512 = par0;
    }

    public void setWidth(float par0) {
        this.f2513 = par0;
    }

    public void setHeight(float par0) {
        this.f2514 = par0;
    }

    public void setAlpha(float par0) {
        this.f2515 = par0;
    }

    public void setCount(float par0) {
        this.f2516 = par0;
    }
}
