package dev.tenacity.ui.sidegui.utils;

import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.Client;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.impl.EaseOutQuadAnimation;
import dev.tenacity.utils.client.TenacityViaPlatform;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.render.RoundedUtil;
import dev.tenacity.ui.Screen;
import java.awt.Color;

public class VoteWidget implements Screen {
    private final TimerUtil f604 = new TimerUtil();
    private final CloudData f605;
    private float f606;
    private float f607;
    private float f608;
    private float f609;
    private float f610;
    private Color f611;
    private final IconButton f612 = new IconButton("v");
    private final IconButton f613 = new IconButton("x");
    private int f614;
    private Animation f615;

    public VoteWidget(CloudData par0) {
        this.f605 = par0;
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        if (this.f605.getVotes() != null) {
            int var3 = this.f605.getVotes().getTotalVotes();
            this.f608 = 11 + (var3 < 100 && var3 > -100 ? 0 : 5) + (var3 < 1000 && var3 > -1000 ? 0 : 5);
            this.f609 = 30.0F;
            RoundedUtil.drawRound(this.f606, this.f607, this.f608, this.f609, 4.0F, ColorUtil.tripleColor(27, this.f610));
            Color var4 = new Color(191, 191, 191);
            Color var5 = Client.INSTANCE.getSideGui().getGreenEnabledColor();
            Color var6 = new Color(209, 56, 56);
            this.f612.setX(this.f606 + this.f608 / 2.0F - this.f612.getWidth() / 2.0F);
            this.f612.setY(this.f607 + 4.0F);
            this.f612.setAlpha(this.f610);
            this.f612.setAccentColor(var5);
            this.f612.setClickAction(() -> {
                if (this.f604.hasTimeElapsed(300L, true)) {
                    TenacityViaPlatform.runAsync(() -> CloudDataAPI.vote(C22.UP, this.f605));
                }
            });
            this.f612.setIcon(this.f605.isUpvoted() ? "w" : "v");
            this.f612.setTextColor(this.f605.isUpvoted() ? var5 : var4);
            this.f612.drawScreen(par0, par1);
            this.f613.setX(this.f606 + this.f608 / 2.0F - this.f613.getWidth() / 2.0F);
            this.f613.setY(this.f607 + this.f609 - (this.f613.getHeight() + 3.0F));
            this.f613.setAlpha(this.f610);
            this.f613.setAccentColor(var6);
            this.f613.setClickAction(() -> {
                if (this.f604.hasTimeElapsed(300L, true)) {
                    TenacityViaPlatform.runAsync(() -> CloudDataAPI.vote(C22.DOWN, this.f605));
                }
            });
            this.f613.setIcon(this.f605.isDownvoted() ? "y" : "x");
            this.f613.setTextColor(this.f605.isDownvoted() ? var6 : var4);
            this.f613.drawScreen(par0, par1);
            Color var7 = Color.WHITE;
            if (this.f605.isUpvoted()) {
                var7 = var5;
            } else if (this.f605.isDownvoted()) {
                var7 = var6;
            }

            RenderUtil.scissorStart(
                this.f606,
                this.f607 + this.f609 / 2.0F - (tenacityBoldFont16.getHeight() / 2.0F + 1.5),
                this.f608,
                tenacityBoldFont16.getHeight() + 3
            );
            this.drawAnimatedVote(var3, var7);
            RenderUtil.scissorEnd();
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        if (this.f605.getVotes() != null) {
            this.f612.mouseClicked(par0, par1, par2);
            this.f613.mouseClicked(par0, par1, par2);
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }

    public void drawAnimatedVote(int par0, Color par1) {
        if (this.f614 != par0) {
            int var3 = par0 - this.f614;
            if (var3 > 50 || var3 < -50) {
                this.f614 = par0;
                return;
            }

            if (this.f615 == null) {
                this.f615 = new EaseOutQuadAnimation(Math.min(500, 200 * Math.abs(var3)), var3 * (tenacityBoldFont16.getHeight() + 3));
            }

            float var4 = this.f615.getOutput().floatValue();
            int var5 = 0;
            if (var3 > 0) {
                for (int var9 = this.f614; var9 < par0 + 1; var9++) {
                    int var10 = var5 * (tenacityBoldFont16.getHeight() + 3);
                    float var11 = this.f607 + tenacityBoldFont16.getMiddleOfBox(this.f609) + var10;
                    tenacityBoldFont16.drawCenteredString(
                        String.valueOf(var9),
                        this.f606 + this.f608 / 2.0F,
                        var11 - var4,
                        ColorUtil.applyOpacity(par1, this.f610)
                    );
                    var5++;
                }
            } else {
                for (int var6 = this.f614; var6 > par0 - 1; var6--) {
                    int var7 = var5 * (tenacityBoldFont16.getHeight() + 3);
                    float var8 = this.f607 + tenacityBoldFont16.getMiddleOfBox(this.f609) - var7;
                    tenacityBoldFont16.drawCenteredString(
                        String.valueOf(var6),
                        this.f606 + this.f608 / 2.0F,
                        var8 - var4,
                        ColorUtil.applyOpacity(par1, this.f610)
                    );
                    var5++;
                }
            }

            if (this.f615.isDone()) {
                this.f614 = par0;
                this.f615 = null;
            }
        } else {
            tenacityBoldFont16.drawCenteredString(
                String.valueOf(par0),
                this.f606 + this.f608 / 2.0F,
                this.f607 + tenacityBoldFont16.getMiddleOfBox(this.f609),
                ColorUtil.applyOpacity(par1, this.f610)
            );
        }
    }

    public void setX(float par0) {
        this.f606 = par0;
    }

    public void setY(float par0) {
        this.f607 = par0;
    }

    public void setWidth(float par0) {
        this.f608 = par0;
    }

    public void setHeight(float par0) {
        this.f609 = par0;
    }

    public void setAlpha(float par0) {
        this.f610 = par0;
    }

    public void setAccentColor(Color par0) {
        this.f611 = par0;
    }

    public void setLastVote(int par0) {
        this.f614 = par0;
    }

    public void setVoteAnimation(Animation par0) {
        this.f615 = par0;
    }

    public TimerUtil getTimer() {
        return this.f604;
    }

    public CloudData getCloudData() {
        return this.f605;
    }

    public float getX() {
        return this.f606;
    }

    public float getY() {
        return this.f607;
    }

    public float getWidth() {
        return this.f608;
    }

    public float getHeight() {
        return this.f609;
    }

    public float getAlpha() {
        return this.f610;
    }

    public Color getAccentColor() {
        return this.f611;
    }

    public IconButton getUpvoteButton() {
        return this.f612;
    }

    public IconButton getDownvoteButton() {
        return this.f613;
    }

    public int getLastVote() {
        return this.f614;
    }

    public Animation getVoteAnimation() {
        return this.f615;
    }
}
