package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.EntityLivingBase;

public class C200 extends C480 {
    public C200() {
        super("Exhibition");
    }

    @Override
    public void render(float par0, float par1, float par2, EntityLivingBase par3) {
        this.setWidth(Math.max(135.0F, tenacityFont20.getStringWidth("Name: bruh") + 60.0F));
        this.setHeight(46.0F);
        Color var5 = C132.applyOpacity(new Color(10, 10, 10), par2);
        Color var6 = C132.applyOpacity(new Color(22, 22, 22), par2);
        Color var7 = C132.applyOpacity(new Color(44, 44, 44), par2);
        Color var8 = C132.applyOpacity(new Color(34, 34, 34), par2);
        Color var9 = C132.applyOpacity(Color.WHITE, par2);
        Gui.drawRect2(par0 - 3.5, par1 - 3.5, this.getWidth() + 7.0F, this.getHeight() + 7.0F, var5.getRGB());
        Gui.drawRect2(par0 - 3.0F, par1 - 3.0F, this.getWidth() + 6.0F, this.getHeight() + 6.0F, var8.getRGB());
        Gui.drawRect2(par0 - 1.0F, par1 - 1.0F, this.getWidth() + 2.0F, this.getHeight() + 2.0F, var7.getRGB());
        Gui.drawRect2(par0, par1, this.getWidth(), this.getHeight(), var6.getRGB());
        float var10 = this.getHeight() - 6.0F;
        Gui.drawRect2(par0 + 3.0F, par1 + 3.0F, 0.5, var10, var7.getRGB());
        Gui.drawRect2(par0 + 3.0F, par1 + 3.0F + var10, var10, 0.5, var7.getRGB());
        Gui.drawRect2(par0 + 3.0F + var10, par1 + 3.0F, 0.5, var10 + 0.5F, var7.getRGB());
        Gui.drawRect2(par0 + 3.0F, par1 + 3.0F, var10, 0.5, var7.getRGB());
        int var11 = (int)(255.0F * par2);
        tahomaFont.boldSize(16).drawString(par3.getName(), par0 + 8.0F + var10, par1 + 6.0F, var9.getRGB());
        float var12 = (par3.getHealth() + par3.getAbsorptionAmount())
            / (par3.getMaxHealth() + par3.getAbsorptionAmount());
        Color var13 = var12 > 0.5F
            ? C132.interpolateColorC(new Color(255, 255, 10), new Color(10, 255, 10), (var12 - 0.5F) / 0.5F)
            : C132.interpolateColorC(new Color(255, 10, 10), new Color(255, 255, 10), var12 * 2.0F);
        var13 = C132.applyOpacity(var13, par2);
        float var14 = this.getWidth() - (var10 + 12.0F);
        Gui.drawRect2(par0 + 8.0F + var10, par1 + 15.0F, var14, 5.0, var5.getRGB());
        Gui.drawRect2(
            par0 + 8.0F + var10 + 0.5, par1 + 15.5F, var14 - 1.0F, 4.0, C132.interpolateColor(var5, var13, 0.2F)
        );
        float var15 = var14 - 1.0F;
        Gui.drawRect2(par0 + 8.0F + var10 + 0.5, par1 + 15.5F, var15 * var12, 4.0, var13.getRGB());
        float var16 = var15 / 11.0F;

        for (int var17 = 1; var17 < 11; var17++) {
            Gui.drawRect2(par0 + 8.0F + var10 + var16 * var17, par1 + 15.5F, 0.5, 4.0, var5.getRGB());
        }

        tahomaFont.size(12)
            .drawString(
                "HP: "
                    + C42.round(par3.getHealth() + par3.getAbsorptionAmount(), 1)
                    + " | Dist: "
                    + C42.round(mc.thePlayer.getDistanceToEntity(par3), 1),
                par0 + 8.0F + var10,
                par1 + 25.0F,
                var9.getRGB()
            );
        float var20 = var14 / 5.0F;
        C261.startBlend();
        C335.color(var9.getRGB());
        GuiInventory.drawEntityOnScreen(
            (int)(par0 + 3.0F + var10 / 2.0F),
            (int)(par1 + var10 + 1.0F),
            18,
            par3.rotationYaw,
            -par3.rotationPitch,
            par3
        );
        RenderHelper.enableGUIStandardItemLighting();

        for (int var18 = 0; var18 <= 3; var18++) {
            if (par3.getCurrentArmor(var18) != null) {
                C335.resetColor();
                C261.startBlend();
                C335.color(var9.getRGB());
                mc.getRenderItem()
                    .renderItemAndEffectIntoGUI(
                        par3.getCurrentArmor(var18),
                        (int)(par0 + var10 + 7.0F + var20 * (3 - var18)),
                        (int)(par1 + 28.0F)
                    );
                C261.endBlend();
            }
        }

        if (par3.getHeldItem() != null) {
            C261.startBlend();
            C335.resetColor();
            C335.color(var9.getRGB());
            mc.getRenderItem()
                .renderItemAndEffectIntoGUI(
                    par3.getHeldItem(), (int)(par0 + var10 + 7.0F + var20 * 4.0F), (int)(par1 + 28.0F)
                );
            C261.endBlend();
        }

        RenderHelper.disableStandardItemLighting();
    }

    @Override
    public void renderEffects(float par0, float par1, float par2, boolean par3) {
        Gui.drawRect2(
            par0 - 3.5,
            par1 - 3.5,
            this.getWidth() + 7.0F,
            this.getHeight() + 7.0F,
            C132.applyOpacity(Color.BLACK.getRGB(), par2)
        );
    }
}
