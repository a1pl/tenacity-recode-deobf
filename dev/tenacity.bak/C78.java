package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;

public class C78 extends C453 {
    private final C191 f423;
    private final boolean f424 = false;
    public C148 expandAnim2;
    C434 settingScroll = new C434();
    private List<C73> f425;
    private List<C137> f426;
    private String f427 = " ";
    private C434 f428;
    private C137 f429;
    private HashMap<C73, C280> f430;
    private boolean f431 = false;

    public C78(C191 par0) {
        this.f423 = par0;
    }

    @Override
    public void initGui() {
        this.expandAnim2 = new C326(300, 1.0, C155.FORWARDS);
        this.expandAnim2.setDirection(C155.BACKWARDS);
        this.f426 = new ArrayList<>();
        this.f425 = C361.INSTANCE.getModuleCollection().getModules();
        if (this.f430 == null) {
            this.f430 = new HashMap<>();

            for (C73 var2 : C361.INSTANCE.getModuleCollection().getModules()) {
                this.f430.put(var2, new C280(var2));
            }
        }
    }

    @Override
    public void keyTyped(char par0, int par1) {
        this.f426.forEach(par2 -> par2.keyTyped(par0, par1));
        if (this.f429 != null) {
            this.f430.get(this.f429.module).keyTyped(par0, par1);
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        if (C6.searching) {
            this.expandAnim2.setDirection(this.f431 ? C155.FORWARDS : C155.BACKWARDS);
            List var3 = C361.INSTANCE.getModuleCollection().getModulesThatContainText(this.f427);
            if (!this.f427.equals(this.f423.getText())) {
                this.f426.clear();
                this.f428 = new C434();
                var3.forEach(par0x -> this.f426.add(new C137(par0x)));
                this.f426.forEach(C137::initGui);
                this.f427 = this.f423.getText();
                return;
            }

            C417.initStencilToWrite();
            Gui.drawRect2(this.x, this.y + 50.0F, 335.0, 190.0, -1);
            C417.readStencilBuffer(1);
            if (C427.isHovering(this.x, this.bigRecty, 370.0F, 225.0F, par0, par1)) {
                this.f428.onScroll(35);
            }

            this.f428.setMaxScroll(Math.max(0, (this.f426.size() - 2) * 50));
            byte var4 = 0;

            for (C137 var6 : this.f426) {
                var6.rectWidth = 305.0F;
                var6.x = this.x + 10.0F;
                var6.y = this.y + 70.0F + var4 + this.f428.getScroll();
                var6.bigRecty = this.bigRecty;
                var6.rectOffset = 70.0F;
                var6.drawSettingThing = this.f429 == var6;
                if (var6.rightClicked) {
                    if (this.f429 == var6) {
                        this.f431 = false;
                        this.f429 = null;
                        var6.rightClicked = false;
                        continue;
                    }

                    this.f431 = true;
                    this.settingScroll = new C434();
                    this.f429 = var6;
                    var6.rightClicked = false;
                }

                var6.drawScreen(par0, par1);
                var4 += 50;
            }

            C417.uninitStencilBuffer();
            if (this.f429 != null) {
                if (C427.isHovering(this.x + 335.0F, this.y, 135.0F, 250.0F, par0, par1)) {
                    this.settingScroll.onScroll(35);
                }

                C417.initStencilToWrite();
                Gui.drawRect2(
                    this.x, this.y - 15.0F, 370.0F + 125.0F * this.expandAnim2.getOutput().floatValue(), 255.0, -1
                );
                C417.readStencilBuffer(1);
                float var7 = this.x + 5.0F + 335.0F;
                C335.renderRoundedRect(var7, this.y - 15.0F, 130.0F, 255.0F, 10.0F, new Color(47, 49, 54).getRGB());
                Gui.drawGradientRect2(
                    var7, this.y + 5.0F, 130.0, 8.0, new Color(0, 0, 0, 70).getRGB(), new Color(0, 0, 0, 1).getRGB()
                );
                tenacityFont24.drawCenteredString(this.f429.module.getName(), var7 + 62.5F, this.y - 10.0F, -1);
                GL11.glEnable(3089);
                C335.scissor(var7, this.y + 5.5, 135.0F * this.expandAnim2.getOutput().floatValue(), 255.0);
                C280 var8 = this.f430.get(this.f429.module);
                this.settingScroll.setMaxScroll(Math.max(0.0F, var8.maxScroll - 100.0F));
                var8.x = this.x + 335.0F;
                var8.y = this.y - 15.0F + this.settingScroll.getScroll();
                var8.drawScreen(par0, par1);
                GL11.glDisable(3089);
                C417.uninitStencilBuffer();
            }

            C454.modernClickGui.adjustWidth(125.0F * this.expandAnim2.getOutput().floatValue());
        } else {
            this.f429 = null;
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        this.f426.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        if (this.f429 != null) {
            this.f430.get(this.f429.module).mouseClicked(par0, par1, par2);
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        this.f426.forEach(par3 -> par3.mouseReleased(par0, par1, par2));
        if (this.f429 != null) {
            this.f430.get(this.f429.module).mouseReleased(par0, par1, par2);
        }
    }
}
