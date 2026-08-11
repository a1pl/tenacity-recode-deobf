package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;

public class C285 extends C444 {
    public final C16 category;
    public C16 currentCategory;
    private C148 f1742;
    private C148 f1743;
    public C148 expandAnimation;

    public C285(C16 par0) {
        this.category = par0;
    }

    @Override
    public void initGui() {
        this.f1742 = new C75(200, 1.0);
        this.f1743 = new C326(250, 1.0);
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        boolean var3 = C427.isHovering(
            this.x, this.y - 3.0F, 83 - (this.expandAnimation.getDirection().forwards() ? 62 : 0), 18.0F, par0, par1
        );
        this.f1742.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
        this.f1742.setDuration(var3 ? 200 : 350);
        this.f1743.setDirection(this.currentCategory == this.category ? C155.FORWARDS : C155.BACKWARDS);
        int var4 = C132.interpolateColor(
            new Color(68, 71, 78), new Color(115, 115, 115), this.f1742.getOutput().floatValue()
        );
        var4 = C132.interpolateColor(new Color(var4), new Color(-1), this.f1743.getOutput().floatValue());
        float var5 = 0.0F;
        if (this.category == C16.COMBAT) {
            var5 = 2.5F;
        }

        GlStateManager.color(1.0F, 1.0F, 1.0F);
        C150.iconFont35.drawCenteredString(this.category.icon, this.x + 10.0F + var5, this.y, var4);
        GlStateManager.color(1.0F, 1.0F, 1.0F);
        float var6 = 10.0F * this.expandAnimation.getOutput().floatValue();
        tenacityFont24.drawString(this.category.name, this.x + 27.0F + var6, this.y, var4);
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = C427.isHovering(
            this.x, this.y - 3.0F, 83 - (this.expandAnimation.getDirection().forwards() ? 62 : 0), 18.0F, par0, par1
        );
        this.hovering = var4 && par2 == 0;
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
