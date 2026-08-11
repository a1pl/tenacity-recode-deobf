package dev.tenacity;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;

public class C306 extends C453 {
    public List<C137> modules;
    public C148 expandAnim;
    public C148 expandAnim2;
    C434 settingScroll = new C434();
    private HashMap<C73, C280> f1847;
    private HashMap<C16, C434> f1848;
    private boolean f1849 = false;
    public C16 currentCategory;
    private boolean f1850 = false;
    private C137 f1851;

    @Override
    public void initGui() {
        this.expandAnim2 = new C326(300, 1.0, C155.FORWARDS);
        this.expandAnim2.setDirection(C155.BACKWARDS);
        if (this.f1848 == null) {
            this.f1848 = new HashMap<>();

            for (C16 var4 : C16.values()) {
                this.f1848.put(var4, new C434());
            }

            this.f1848.put(null, new C434());
        }

        this.refreshSettingMap();
    }

    public void refreshSettingMap() {
        if (this.f1847 != null && !C344.reloadModules) {
            this.f1847.forEach((par0, par1) -> par1.initGui());
        } else {
            this.f1847 = new HashMap<>();

            for (C73 var2 : C361.INSTANCE.getModuleCollection().getModules()) {
                C280 var3 = new C280(var2);
                var3.initGui();
                this.f1847.put(var2, var3);
            }
        }
    }

    @Override
    public void keyTyped(char par0, int par1) {
        this.modules.forEach(par2 -> par2.keyTyped(par0, par1));
        if (this.f1851 != null) {
            this.f1847.get(this.f1851.module).keyTyped(par0, par1);
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        this.f1850 = false;
        if (C344.reloadModules) {
            this.initGui();
            C344.reloadModules = false;
        } else {
            this.expandAnim2.setDirection(this.f1849 ? C155.FORWARDS : C155.BACKWARDS);
            byte var3 = 0;
            C434 var4 = this.f1848.get(this.currentCategory);
            if ((
                    !C427.isHovering(
                            this.x + (250.0F + 55.0F * this.expandAnim.getOutput().floatValue()),
                            this.y,
                            135.0F,
                            250.0F,
                            par0,
                            par1
                        )
                        || this.f1851 == null
                )
                && !C361.INSTANCE.getSideGui().isFocused()) {
                var4.onScroll(25);
            }

            double var5 = C42.roundToHalf(var4.getScroll());
            tenacityFont18.drawCenteredString(
                "Click your scroll wheel while hovering a module to change a keybind",
                this.x + 152.5F,
                (float)(this.y - 15.0F + var5),
                new Color(128, 134, 141, 150)
            );
            var4.setMaxScroll(Math.max(0, (this.modules.size() - 4) * 50));

            for (C137 var8 : this.modules) {
                var8.rectWidth = 305.0F;
                var8.x = this.x;
                var8.y = (float)(this.y + var3 + var5);
                var8.bigRecty = this.bigRecty;
                if (!this.f1850) {
                    this.f1850 = var8.binding != null;
                }

                var8.drawSettingThing = this.f1851 == var8;
                var8.drawScreen(par0, par1);
                var3 += 50;
                if (var8.rightClicked) {
                    if (this.f1851 == var8) {
                        this.f1849 = false;
                        this.f1851 = null;
                        var8.rightClicked = false;
                    } else {
                        this.f1849 = true;
                        this.settingScroll = new C434();
                        this.f1851 = var8;
                        var8.rightClicked = false;
                    }
                }
            }

            if (this.f1851 != null) {
                if (C427.isHovering(this.x + 305.0F, this.y, 135.0F, 250.0F, par0, par1)) {
                    this.settingScroll.onScroll(25);
                }

                float var9 = this.x + 5.0F + 305.0F;
                C441.drawRound(var9, this.y - 20.0F, 130.0F, 255.0F, 8.0F, new Color(47, 49, 54));
                C335.setAlphaLimit(0.0F);
                Gui.drawGradientRect2(
                    var9 - 0.5F, this.y, 130.5, 8.0, new Color(0, 0, 0, 70).getRGB(), new Color(0, 0, 0, 0).getRGB()
                );
                tenacityBoldFont22.drawCenteredString(this.f1851.module.getName(), var9 + 62.5F, this.y - 15.0F, -1);
                GL11.glEnable(3089);
                C335.scissor(var9, this.y + 0.5F, 135.0, 255.0);
                C280 var10 = this.f1847.get(this.f1851.module);
                this.settingScroll.setMaxScroll(Math.max(0.0F, var10.maxScroll - 100.0F));
                var10.x = this.x + 305.0F;
                var10.y = (float)(this.y - 20.0F + C42.roundToHalf(this.settingScroll.getScroll()));
                var10.drawScreen(par0, par1);
                if (!this.f1850) {
                    this.f1850 = var10.typing;
                }

                GL11.glDisable(3089);
            }

            C454.modernClickGui.adjustWidth(125.0F * this.expandAnim2.getOutput().floatValue());
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        this.modules.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        if (this.f1851 != null) {
            this.f1847.get(this.f1851.module).mouseClicked(par0, par1, par2);
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        this.modules.forEach(par3 -> par3.mouseReleased(par0, par1, par2));
        if (this.f1851 != null) {
            this.f1847.get(this.f1851.module).mouseReleased(par0, par1, par2);
        }
    }

    public boolean isTyping() {
        return this.f1850;
    }
}
