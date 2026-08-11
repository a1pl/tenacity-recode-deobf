package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class C318 implements C294 {
    public float x;
    public float y;
    public float width;
    public float height;
    public float alpha;
    public final List<C400> faqButtons;
    private C434 f1966 = new C434();

    public C318() {
        this.faqButtons = new ArrayList<>();
    }

    @Override
    public void initGui() {
    }

    @Override
    public void keyTyped(char par0, int par1) {
    }

    @Override
    public void drawScreen(int par0, int par1) {
        C441.drawRound(this.x, this.y, this.width, this.height, 5.0F, C132.tripleColor(27, this.alpha));
        if (C427.isHovering(this.x, this.y, this.width, this.height, par0, par1)) {
            this.f1966.onScroll(35);
        }

        C417.initStencilToWrite();
        C441.drawRound(this.x, this.y, this.width, this.height, 5.0F, Color.WHITE);
        C417.readStencilBuffer(1);
        float var3 = 0.0F;

        for (C400 var5 : this.faqButtons) {
            var5.setX(this.x + 5.0F);
            var5.setWidth(this.width - 10.0F);
            var5.setHeight(20.0F);
            var5.setY((float)(this.y + 5.0F + var3 * var5.getHeight() + C42.roundToHalf(this.f1966.getScroll())));
            var5.setAlpha(this.alpha);
            var5.drawScreen(par0, par1);
            var3 += var5.getCount() + 0.25F;
        }

        float var6 = var3 * 20.0F - (this.height - 5.0F);
        this.f1966.setMaxScroll(Math.max(0.0F, var6));
        C417.uninitStencilBuffer();
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        this.faqButtons.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
    }
}
