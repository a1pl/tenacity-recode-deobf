package dev.tenacity;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.gui.Gui;

public class C20 implements C294 {
    public float x;
    public float y;
    public float rectWidth;
    public float rectHeight;
    public C16 currentCat;
    public List<C147> moduleRects;
    private HashMap<C16, C434> f77;
    private boolean f78;
    public boolean typing;

    @Override
    public void initGui() {
        this.f77 = new HashMap<>();

        for (C16 var4 : C16.values()) {
            this.f77.put(var4, new C434());
        }

        this.f77.put(null, new C434());
    }

    @Override
    public void keyTyped(char par0, int par1) {
        this.moduleRects.forEach(par2 -> par2.keyTyped(par0, par1));
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.typing = false;
        if (C344.reloadModules) {
            this.initGui();
            C344.reloadModules = false;
        } else {
            int var3 = 0;
            float var4 = 0.0F;
            float var5 = 0.0F;
            float var6 = this.rectHeight - 10.0F;
            C434 var7 = this.f77.get(this.currentCat);
            if (!C361.INSTANCE.getSideGui().isFocused()) {
                var7.onScroll(35);
            }

            for (C147 var9 : this.moduleRects) {
                boolean var10 = var3 % 2 == 1;
                var9.rectWidth = (this.rectWidth - 130.0F) / 2.0F;
                var9.width = this.rectWidth;
                var9.height = this.rectHeight;
                var9.x = this.x + 100.0F + (var10 ? var9.rectWidth + 10.0F : 0.0F);
                var9.y = (float)(this.y + 10.0F + (var10 ? var5 : var4) + C42.roundToHalf(var7.getScroll()));
                var9.drawScreen(par0, par1);
                if (!this.typing) {
                    this.typing = var9.typing;
                }

                if (var10) {
                    var5 += var9.rectHeight + 30.0F;
                } else {
                    var4 += var9.rectHeight + 30.0F;
                }

                var3++;
            }

            var7.setMaxScroll(Math.max(0.0F, Math.max(var4, var5) - 100.0F));
            float var13 = var6 * (this.rectHeight / var7.getMaxScroll());
            var13 = Math.min(this.rectHeight - 10.0F, var13);
            float var15 = -var7.getScroll() / var7.getMaxScroll() * (var6 - var13);
            boolean var16 = C427.isHovering(
                this.x + this.rectWidth - 10.0F, this.y + 5.0F + var15, 5.0F, var13, par0, par1
            );
            C441.drawRound(this.x + this.rectWidth - 10.0F, this.y + 5.0F, 5.0F, var6, 2.0F, new Color(32, 32, 32));
            Color var11 = new Color(41, 43, 47);
            C441.drawRound(
                this.x + this.rectWidth - 10.0F,
                this.y + 5.0F + var15,
                5.0F,
                var13,
                2.0F,
                !var16 && !this.f78 ? var11 : C132.brighter(var11, 0.8F)
            );
            Gui.drawRect2(
                this.x + this.rectWidth - 9.0F,
                this.y + 5.0F + var15 + var13 / 2.0F - 2.0F,
                3.0,
                0.5,
                new Color(64, 68, 75).getRGB()
            );
            Gui.drawRect2(
                this.x + this.rectWidth - 9.0F,
                this.y + 5.0F + var15 + var13 / 2.0F - 0.5,
                3.0,
                0.5,
                new Color(64, 68, 75).getRGB()
            );
            Gui.drawRect2(
                this.x + this.rectWidth - 9.0F,
                this.y + 5.0F + var15 + var13 / 2.0F + 1.0F,
                3.0,
                0.5,
                new Color(64, 68, 75).getRGB()
            );
            if (this.f78) {
                float var12 = (this.y + 5.0F - par1) / var6;
                var7.setRawScroll(Math.max(Math.min(0.0F, var7.getMaxScroll() * var12), -var7.getMaxScroll()));
            }
        }
    }

    public void drawTooltips(int par0, int par1) {
        this.moduleRects.forEach(par2 -> par2.tooltipObject.drawScreen(par0, par1));
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        float var4 = this.rectHeight - 10.0F;
        C434 var5 = this.f77.get(this.currentCat);
        float var6 = var4 * (this.rectHeight / var5.getMaxScroll());
        float var7 = -var5.getScroll() / var5.getMaxScroll() * (var4 - var6);
        boolean var8 = C427.isHovering(this.x + this.rectWidth - 10.0F, this.y + 5.0F + var7, 5.0F, var6, par0, par1);
        if (var8 && par2 == 0) {
            this.f78 = true;
        }

        this.moduleRects.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        if (this.f78) {
            this.f78 = false;
        }

        this.moduleRects.forEach(par3 -> par3.mouseReleased(par0, par1, par2));
    }
}
