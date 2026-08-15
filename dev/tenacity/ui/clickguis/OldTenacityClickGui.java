package dev.tenacity.ui.clickguis;


import dev.tenacity.module.Category;
import dev.tenacity.utils.animations.impl.EaseBackIn;
import dev.tenacity.Client;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.module.impl.display.ClickGUIMod;
import dev.tenacity.module.impl.movement.InventoryMove;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class OldTenacityClickGui extends GuiScreen {
    private Animation f821;
    private EaseBackIn f822;
    private List<OldTenacityCategoryPanel> f823;
    public boolean binding;

    @Override
    public void initGui() {
        if (this.f823 == null) {
            this.f823 = new ArrayList<>();

            for (Category var4 : Category.values()) {
                this.f823.add(new OldTenacityCategoryPanel(var4));
            }
        }

        this.f822 = new EaseBackIn(400, 1.0, 2.0F);
        this.f821 = new EaseBackIn(400, 0.4F, 2.0F);

        for (OldTenacityCategoryPanel var6 : this.f823) {
            var6.animation = this.f822;
            var6.openingAnimation = this.f821;
            var6.initGui();
        }

        Client.INSTANCE.getSideGui().initGui();
    }

    @Override
    protected void keyTyped(char par0, int par1) {
        if (par1 == 1 && !this.binding) {
            this.f821.setDirection(Direction.BACKWARDS);
            this.f822.setDirection(Direction.BACKWARDS);
            Client.INSTANCE.getSideGui().setFocused(false);
        }

        Client.INSTANCE.getSideGui().keyTyped(par0, par1);
        this.f823.forEach(par2 -> par2.keyTyped(par0, par1));
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        this.binding = this.f823.stream().anyMatch(OldTenacityCategoryPanel::isTyping);
        if (ClickGUIMod.walk.isEnabled() && !this.binding) {
            InventoryMove.updateStates();
        }

        if (this.f821.finished(Direction.BACKWARDS)) {
            mc.displayGuiScreen(null);
        } else {
            boolean var4 = Client.INSTANCE.getSideGui().isFocused();
            int var5 = var4 ? 0 : par0;
            int var6 = var4 ? 0 : par1;
            ScaledResolution var7 = new ScaledResolution(mc);
            RenderUtil.scaleStart(
                var7.getScaledWidth() / 2.0F, var7.getScaledHeight() / 2.0F, this.f821.getOutput().floatValue() + 0.6F
            );

            for (OldTenacityCategoryPanel var9 : this.f823) {
                var9.drawScreen(var5, var6);
            }

            RenderUtil.scaleEnd();
            C165 var10 = Client.INSTANCE.getSideGui();
            var10.getOpenAnimation().setDirection(this.f822.getDirection());
            var10.drawScreen(par0, par1);
        }
    }

    @Override
    protected void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = Client.INSTANCE.getSideGui().isFocused();
        Client.INSTANCE.getSideGui().mouseClicked(par0, par1, par2);
        if (!var4) {
            this.f823.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        }
    }

    @Override
    protected void mouseReleased(int par0, int par1, int par2) {
        boolean var4 = Client.INSTANCE.getSideGui().isFocused();
        Client.INSTANCE.getSideGui().mouseReleased(par0, par1, par2);
        if (!var4) {
            this.f823.forEach(par3 -> par3.mouseReleased(par0, par1, par2));
        }
    }

    @Override
    public void onGuiClosed() {
        if (ClickGUIMod.rescale.isEnabled()) {
            mc.gameSettings.guiScale = ClickGUIMod.prevGuiScale;
        }
    }
}
