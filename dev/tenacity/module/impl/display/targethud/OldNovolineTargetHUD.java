package dev.tenacity.module.impl.display.targethud;

import dev.tenacity.module.impl.display.targethud.TargetHUD;
import dev.tenacity.utils.animations.ContinualAnimation;
import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.utils.render.ColorUtil;
import java.awt.Color;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.entity.EntityLivingBase;

public class OldNovolineTargetHUD extends TargetHUD {
    private final ContinualAnimation f2785 = new ContinualAnimation();
    private float f2786 = 0.0F;

    public OldNovolineTargetHUD() {
        super("OldNovoline");
    }

    @Override
    public void render(float par0, float par1, float par2, EntityLivingBase par3) {
        if (par3 != null && !par3.isDead) {
            IFontRenderer var5 = mc.fontRendererObj;
            float var6 = par3.getHealth() / 2.0F;
            float var7 = par3.getMaxHealth() / 2.0F;
            float var8 = Math.min(var6 / var7, 1.0F);
            float var9 = 95.0F * var8;
            this.f2785.animate(var9, 40);
            float var10 = this.f2785.getOutput();
            this.setWidth(146.0F);
            this.setHeight(43.0F);
            int var11 = (int)(par2 * 255.0F);
            Gui.drawRect2(par0, par1, 40.0, this.getHeight(), new Color(59, 59, 59, var11).getRGB());
            Gui.drawRect2(
                par0 + 40.0F, par1, this.getWidth() - 40.0F, this.getHeight(), new Color(78, 78, 78, var11).getRGB()
            );
            float var12 = 0.95F;
            Color var13 = new Color(65, 65, 65, var11);
            Gui.drawRect2(par0, par1, this.getWidth(), var12, var13.getRGB());
            Gui.drawRect2(par0, par1 + this.getHeight() - var12, this.getWidth(), var12, var13.getRGB());
            Gui.drawRect2(par0, par1, var12, this.getHeight(), var13.getRGB());
            Gui.drawRect2(par0 + this.getWidth() - var12, par1, var12, this.getHeight(), var13.getRGB());
            if (par3 instanceof AbstractClientPlayer) {
                GuiInventory.drawEntityOnScreen(
                    (int)(par0 + 20.0F),
                    (int)(par1 + this.getHeight() - 3.0F),
                    18,
                    0.0F,
                    0.0F,
                    (AbstractClientPlayer)par3
                );
            }

            var5.drawStringWithShadow(par3.getName(), par0 + 45.0F, par1 + 7.0F, -1);
            Color var14;
            if (var6 <= 2.0F) {
                var14 = new Color(16711680);
            } else if (var6 <= 3.5) {
                var14 = new Color(15101709);
            } else if (var6 <= 4.9) {
                var14 = new Color(16757001);
            } else if (var6 <= 6.8) {
                var14 = new Color(14548736);
            } else if (var6 <= 8.5) {
                var14 = new Color(10354447);
            } else {
                var14 = new Color(1113870);
            }

            Gui.drawRect2(par0 + 45.0F, par1 + 18.3, 95.0, 8.7, new Color(40, 40, 40, var11).getRGB());
            Gui.drawRect2(
                par0 + 45.0F, par1 + 18.3, var10, 8.7, ColorUtil.applyOpacity(var14.darker().darker().getRGB(), par2 * 0.8F)
            );
            Gui.drawRect2(par0 + 45.0F, par1 + 18.3, var9, 8.7, ColorUtil.applyOpacity(var14.getRGB(), par2));
            String var15 = MathUtils.round(var6, 0.1) + "";
            var5.drawStringWithShadow(var15, par0 + 45.0F, par1 + 31.0F, -1);
            var5.drawStringWithShadow(
                "❤", par0 + 45.0F + var5.getStringWidth(var15) + 3.0F, par1 + 31.0F, Color.RED.getRGB()
            );
        }
    }

    @Override
    public void renderEffects(float par0, float par1, float par2, boolean par3) {
    }
}
