package dev.tenacity.ui.clickguis;


import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.animations.impl.EaseOutQuadAnimation;
import dev.tenacity.utils.misc.HoveringUtil;
import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.ui.clickguis.compact.impl.SettingComponents;
import dev.tenacity.ui.Screen;
import dev.tenacity.module.impl.display.ClickGUIMod;
import dev.tenacity.module.Module;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;

public class OldTenacityCategoryPanel implements Screen {
    private final Category f1813;
    private final float f1814 = 110.0F;
    private final float f1815 = 18.0F;
    public Animation animation;
    public Animation openingAnimation;
    public HashMap<SettingComponents, Animation> moduleAnimMap = new HashMap<>();
    private boolean f1816;
    private List<SettingComponents> f1817;

    public OldTenacityCategoryPanel(Category par0) {
        this.f1813 = par0;
    }

    @Override
    public void initGui() {
        if (this.f1817 == null) {
            this.f1817 = new ArrayList<>();

            for (Module var2 : Client.INSTANCE
                .getModuleCollection()
                .getModulesInCategory(this.f1813)
                .stream()
                .sorted(Comparator.comparing(Module::getName))
                .collect(Collectors.toList())) {
                SettingComponents var3 = new SettingComponents(var2);
                this.f1817.add(var3);
                this.moduleAnimMap.put(var3, new EaseOutQuadAnimation(250, 1.0));
            }
        }

        if (this.f1817 != null) {
            this.f1817.forEach(SettingComponents::initGui);
        }
    }

    @Override
    public void keyTyped(char par0, int par1) {
        if (this.f1817 != null) {
            this.f1817.forEach(par2 -> par2.keyTyped(par0, par1));
            this.f1816 = this.f1817.stream().anyMatch(SettingComponents::isTyping);
        }
    }

    @Override
    public void drawScreen(int par0, int par1) {
        if (this.f1817 != null) {
            float var3 = (float)Math.max(0.0, Math.min(255.0, 255.0 * this.animation.getOutput()));
            int var4 = (int)var3;
            int var5 = new Color(29, 29, 29, var4).getRGB();
            int var6 = new Color(255, 255, 255, var4).getRGB();
            this.f1813.getDrag().onDraw(par0, par1);
            float var7 = this.f1813.getDrag().getX();
            float var8 = this.f1813.getDrag().getY();
            Gui.drawRect2(var7, var8, 110.0, 18.0, var5);
            RenderUtil.resetColor();
            tenacityBoldFont26.drawString(
                this.f1813.name, var7 + 5.0F, var8 + tenacityBoldFont26.getMiddleOfBox(18.0F), var6
            );
            String var9 = this.f1813.icon;
            RenderUtil.resetColor();
            iconFont20.drawString(
                var9,
                (float)((double)(var7 + 110.0F) - (iconFont20.getStringWidth(var9) + 5.0F)),
                var8 + iconFont20.getMiddleOfBox(18.0F),
                var6
            );
            if (ClickGUIMod.scrollMode.getMode().equals("Value")) {
                Module.allowedClickGuiHeight = ClickGUIMod.clickHeight.getValue().floatValue();
            } else {
                ScaledResolution var10 = new ScaledResolution(mc);
                Module.allowedClickGuiHeight = 2 * var10.getScaledHeight() / 3.0F;
            }

            float var19 = Module.allowedClickGuiHeight;
            boolean var11 = HoveringUtil.isHovering(var7, var8 + 18.0F, 110.0F, var19, par0, par1);
            C417.initStencilToWrite();
            Gui.drawRect2(var7 - 100.0F, var8 + 18.0F, 260.0, var19, -1);
            C417.readStencilBuffer(1);
            double var12 = this.f1813.getScroll().getScroll();
            double var14 = 0.0;

            for (SettingComponents var17 : this.f1817) {
                Animation var18 = this.moduleAnimMap.get(var17);
                var18.setDirection(var17.module.isExpanded() ? Direction.FORWARDS : Direction.BACKWARDS);
                var17.settingAnimation = var18;
                var17.alphaAnimation = var4;
                var17.x = var7;
                var17.height = 17.0F;
                var17.panelLimitY = var8;
                var17.openingAnimation = this.openingAnimation;
                var17.y = (float)(var8 + 18.0F + var14 * 17.0 + MathUtils.roundToHalf(var12));
                var17.width = 110.0F;
                var17.drawScreen(par0, par1);
                var14 += 1.0 + var17.getSettingSize();
            }

            this.f1816 = this.f1817.stream().anyMatch(SettingComponents::isTyping);
            if (var11) {
                this.f1813.getScroll().onScroll(30);
                float var20 = (float)(var14 * 17.0 - var19);
                this.f1813.getScroll().setMaxScroll(Math.max(0.0F, var20));
            }

            C417.uninitStencilBuffer();
        }
    }

    @Override
    public void mouseClicked(int par0, int par1, int par2) {
        boolean var4 = HoveringUtil.isHovering(
            this.f1813.getDrag().getX(), this.f1813.getDrag().getY(), 110.0F, 18.0F, par0, par1
        );
        this.f1813.getDrag().onClick(par0, par1, par2, var4);
        if (this.f1817 != null) {
            this.f1817.forEach(par3 -> par3.mouseClicked(par0, par1, par2));
        }
    }

    @Override
    public void mouseReleased(int par0, int par1, int par2) {
        this.f1813.getDrag().onRelease(par2);
        if (this.f1817 != null) {
            this.f1817.forEach(par3 -> par3.mouseReleased(par0, par1, par2));
        }
    }

    public boolean isTyping() {
        return this.f1816;
    }
}
