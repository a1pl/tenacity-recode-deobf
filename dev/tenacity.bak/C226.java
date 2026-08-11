package dev.tenacity;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class C226 extends GuiScreen {
    private final C179<C148, C148> f1343 = C179.of(new C44(400, 1.0, 2.0F), new C44(400, 0.4F, 2.0F));
    private List<C461> f1344;
    public boolean binding;
    public static boolean gradient;

    @Override
    public void onDrag(int par0, int par1) {
        for (C461 var4 : this.f1344) {
            var4.onDrag(par0, par1);
        }

        C361.INSTANCE.getSideGui().onDrag(par0, par1);
    }

    @Override
    public void initGui() {
        this.f1343.use((par0, par1) -> {
            par0.setDirection(C155.FORWARDS);
            par1.setDirection(C155.FORWARDS);
        });
        if (this.f1344 == null) {
            this.f1344 = new ArrayList<>();

            for (C16 var4 : C16.values()) {
                this.f1344.add(new C461(var4, this.f1343));
            }
        }

        C361.INSTANCE.getSideGui().initGui();
        C361.INSTANCE.getSearchBar().initGui();

        for (C461 var6 : this.f1344) {
            var6.initGui();
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) {
        if (par1 == 1 && !this.binding) {
            if (C361.INSTANCE.getSearchBar().isFocused()) {
                C361.INSTANCE.getSearchBar().getSearchField().setText("");
                C361.INSTANCE.getSearchBar().getSearchField().setFocused(false);
                return;
            }

            if (C361.INSTANCE.getSideGui().isFocused()) {
                C361.INSTANCE.getSideGui().setFocused(false);
                return;
            }

            C361.INSTANCE.getSearchBar().getOpenAnimation().setDirection(C155.BACKWARDS);
            this.f1343.use((par0x, par1x) -> {
                par0x.setDirection(C155.BACKWARDS);
                par1x.setDirection(C155.BACKWARDS);
            });
        }

        C361.INSTANCE.getSideGui().keyTyped(par0, par1);
        C361.INSTANCE.getSearchBar().keyTyped(par0, par1);
        this.f1344.forEach(par2 -> par2.keyTyped(par0, par1));
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.binding = this.f1344.stream().anyMatch(C461::isTyping)
            || C361.INSTANCE.getSideGui().isFocused() && C361.INSTANCE.getSideGui().typing
            || C361.INSTANCE.getSearchBar().isTyping();
        if (C454.walk.isEnabled() && !this.binding) {
            C232.updateStates();
        }

        if (this.f1343.getSecond().finished(C155.BACKWARDS)) {
            mc.displayGuiScreen(null);
        } else {
            gradient = C432.getCurrentTheme().isGradient() || C454.gradient.isEnabled();
            boolean var4 = C361.INSTANCE.getSideGui().isFocused() || C361.INSTANCE.getSearchBar().isTyping();
            int var5 = var4 ? 0 : par0;
            int var6 = var4 ? 0 : par1;
            ScaledResolution var7 = new ScaledResolution(mc);
            C335.scaleStart(
                var7.getScaledWidth() / 2.0F,
                var7.getScaledHeight() / 2.0F,
                this.f1343.getSecond().getOutput().floatValue() + 0.6F
            );

            for (C461 var9 : this.f1344) {
                var9.drawScreen(var5, var6);
            }

            C335.scaleEnd();
            this.f1344.forEach(par2x -> par2x.drawToolTips(var5, var6));
            C165 var10 = C361.INSTANCE.getSideGui();
            var10.getOpenAnimation().setDirection(this.f1343.getFirst().getDirection());
            var10.drawScreen(par0, par1);
            C4 var11 = C361.INSTANCE.getSearchBar();
            var11.setAlpha(
                this.f1343.getFirst().getOutput().floatValue()
                    * (1.0F - var10.getClickAnimation().getOutput().floatValue())
            );
            var11.drawScreen(var5, var6);
        }
    }

    public void renderEffects() {
        ScaledResolution var1 = new ScaledResolution(mc);
        C335.scaleStart(
            var1.getScaledWidth() / 2.0F,
            var1.getScaledHeight() / 2.0F,
            this.f1343.getSecond().getOutput().floatValue() + 0.6F
        );

        for (C461 var3 : this.f1344) {
            var3.renderEffects();
        }

        C335.scaleEnd();
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = C361.INSTANCE.getSideGui().isFocused();
        C361.INSTANCE.getSideGui().mouseClicked(par0, par1, par2);
        C361.INSTANCE.getSearchBar().mouseClicked(par0, par1, par2);
        if (!var4) {
            this.f1344.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        }
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        boolean var4 = C361.INSTANCE.getSideGui().isFocused();
        C361.INSTANCE.getSideGui().mouseReleased(par0, par1, par2);
        C361.INSTANCE.getSearchBar().mouseReleased(par0, par1, par2);
        if (!var4) {
            this.f1344.forEach(par3 -> par3.mouseReleased(par0, par1, par2));
        }
    }

    @Override
    public void onGuiClosed() {
        if (C454.rescale.isEnabled()) {
            mc.gameSettings.guiScale = C454.prevGuiScale;
        }
    }
}
