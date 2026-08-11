package dev.tenacity;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class C139 extends GuiScreen {
    private C148 f821;
    private C44 f822;
    private List<C299> f823;
    public boolean binding;

    @Override
    public void initGui() {
        if (this.f823 == null) {
            this.f823 = new ArrayList<>();

            for (C16 var4 : C16.values()) {
                this.f823.add(new C299(var4));
            }
        }

        this.f822 = new C44(400, 1.0, 2.0F);
        this.f821 = new C44(400, 0.4F, 2.0F);

        for (C299 var6 : this.f823) {
            var6.animation = this.f822;
            var6.openingAnimation = this.f821;
            var6.initGui();
        }

        C361.INSTANCE.getSideGui().initGui();
    }

    @Override
    protected void keyTyped(char par0, int par1) {
        if (par1 == 1 && !this.binding) {
            this.f821.setDirection(C155.BACKWARDS);
            this.f822.setDirection(C155.BACKWARDS);
            C361.INSTANCE.getSideGui().setFocused(false);
        }

        C361.INSTANCE.getSideGui().keyTyped(par0, par1);
        this.f823.forEach(par2 -> par2.keyTyped(par0, par1));
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.binding = this.f823.stream().anyMatch(C299::isTyping);
        if (C454.walk.isEnabled() && !this.binding) {
            C232.updateStates();
        }

        if (this.f821.finished(C155.BACKWARDS)) {
            mc.displayGuiScreen(null);
        } else {
            boolean var4 = C361.INSTANCE.getSideGui().isFocused();
            int var5 = var4 ? 0 : par0;
            int var6 = var4 ? 0 : par1;
            ScaledResolution var7 = new ScaledResolution(mc);
            C335.scaleStart(
                var7.getScaledWidth() / 2.0F, var7.getScaledHeight() / 2.0F, this.f821.getOutput().floatValue() + 0.6F
            );

            for (C299 var9 : this.f823) {
                var9.drawScreen(var5, var6);
            }

            C335.scaleEnd();
            C165 var10 = C361.INSTANCE.getSideGui();
            var10.getOpenAnimation().setDirection(this.f822.getDirection());
            var10.drawScreen(par0, par1);
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = C361.INSTANCE.getSideGui().isFocused();
        C361.INSTANCE.getSideGui().mouseClicked(par0, par1, par2);
        if (!var4) {
            this.f823.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        }
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        boolean var4 = C361.INSTANCE.getSideGui().isFocused();
        C361.INSTANCE.getSideGui().mouseReleased(par0, par1, par2);
        if (!var4) {
            this.f823.forEach(par3 -> par3.mouseReleased(par0, par1, par2));
        }
    }

    @Override
    public void onGuiClosed() {
        if (C454.rescale.isEnabled()) {
            mc.gameSettings.guiScale = C454.prevGuiScale;
        }
    }
}
