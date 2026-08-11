package dev.tenacity;

import java.awt.Color;
import java.text.DecimalFormat;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class C181 extends C480 {
    private final C459 f1069 = new C459();
    private final DecimalFormat f1070 = new DecimalFormat("0.#");

    public C181() {
        super("Astolfo");
    }

    @Override
    public void render(float par0, float par1, float par2, EntityLivingBase par3) {
        IFontRenderer var5 = mc.fontRendererObj;
        float var6 = Math.max(110.0F, var5.getStringWidth(par3.getName()) + 70.0F);
        double var7 = MathHelper.clamp_float(
            (par3.getHealth() + par3.getAbsorptionAmount()) / (par3.getMaxHealth() + par3.getAbsorptionAmount()),
            0.0F,
            1.0F
        );
        this.setWidth(var6);
        this.setHeight(45.0F);
        Color var9 = C132.applyOpacity(C298.getClientColors().getFirst(), par2);
        Color var10 = C132.applyOpacity(C298.getClientColors().getSecond(), par2);
        int var11 = C132.applyOpacity(-1, par2);
        Gui.drawRect2(par0, par1, var6, 45.0, new Color(0.0F, 0.0F, 0.0F, 0.6F * par2).getRGB());
        C335.drawGradientRect(
            par0 + 34.0F,
            par1 + 33.0F,
            par0 + var6 - 4.0F,
            par1 + 40.0F,
            var9.darker().darker().darker().darker().getRGB(),
            var10.darker().darker().darker().darker().getRGB()
        );
        float var12 = (float)Math.max(0.0, (var6 - 34.0F) * var7);
        this.f1069.animate(var12, 18);
        float var13 = this.f1069.getOutput();
        C335.drawGradientRect(
            par0 + 34.0F,
            par1 + 33.0F,
            par0 + 30.0F + var13,
            par1 + 40.0F,
            var9.darker().darker().getRGB(),
            var10.darker().darker().getRGB()
        );
        C335.drawGradientRect(
            par0 + 34.0F,
            par1 + 33.0F,
            par0 + 30.0F + Math.min(var12, var13),
            par1 + 40.0F,
            var9.getRGB(),
            var10.getRGB()
        );
        C335.resetColor();
        C335.color(-1, par2);
        GuiInventory.drawEntityOnScreen((int)par0 + 17, (int)par1 + 40, 18, par3.rotationYaw, par3.rotationPitch, par3);
        C335.resetColor();
        C261.startBlend();
        var5.drawStringWithShadow(
            par3.getName(), par0 + 34.0F, par1 + 4.0F, C132.applyOpacity(-1, (float)Math.max(0.1, par2))
        );
        float var14 = 1.75F;
        GlStateManager.pushMatrix();
        GlStateManager.scale(var14, var14, var14);
        C335.setAlphaLimit(0.0F);
        C335.resetColor();
        var5.drawStringWithShadow(
            this.f1070.format(par3.getHealth()) + " ❤",
            (par0 + 34.0F) / var14,
            (par1 + 16.0F) / var14,
            C132.applyOpacity(C298.getClientColors().getFirst(), (float)Math.max(0.1, par2))
        );
        GlStateManager.popMatrix();
    }

    @Override
    public void renderEffects(float par0, float par1, float par2, boolean par3) {
        Gui.drawRect2(par0, par1, this.getWidth(), 45.0, C132.applyOpacity(Color.BLACK.getRGB(), par2));
    }
}
