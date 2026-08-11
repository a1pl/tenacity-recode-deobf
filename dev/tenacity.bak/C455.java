package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;

public class C455 extends C444 {
    public final C148 fadeAnimation = new C326(150, 1.0, C155.FORWARDS);
    private final C148 f2901 = new C326(450, 1.0);

    public C455() {
        this.fadeAnimation.setDirection(C155.FORWARDS);
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        if (this.fadeAnimation.isDone() && this.fadeAnimation.getDirection().equals(C155.FORWARDS)) {
            this.fadeAnimation.setDirection(C155.BACKWARDS);
            this.fadeAnimation.setDuration(300);
        }

        GlStateManager.alphaFunc(516, 0.15F);
        int var3 = C132.interpolateColor(
            new Color(249, 249, 249, 28), new Color(255, 255, 240), this.fadeAnimation.getOutput().floatValue()
        );
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        C335.drawUnfilledCircle(this.x, this.y, 1.0F + 6.0F * this.f2901.getOutput().floatValue(), 4.0F, var3);
        GlStateManager.alphaFunc(516, 0.1F);
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
