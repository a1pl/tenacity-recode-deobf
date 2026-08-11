package dev.tenacity;

import java.awt.Color;
import java.text.DecimalFormat;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class C408 extends C480 {
    private final C459 f2579 = new C459();
    private final DecimalFormat f2580 = new DecimalFormat("0.0");

    public C408() {
        super("Akrien");
    }

    @Override
    public void render(float par0, float par1, float par2, EntityLivingBase par3) {
        C215 var5 = rubikFont.boldSize(18);
        C215 var6 = rubikFont.size(13);
        this.setWidth(Math.max(100.0F, var5.getStringWidth(par3.getName()) + 45.0F));
        this.setHeight(39.5F);
        double var7 = MathHelper.clamp_float(
            (par3.getHealth() + par3.getAbsorptionAmount()) / (par3.getMaxHealth() + par3.getAbsorptionAmount()),
            0.0F,
            1.0F
        );
        int var9 = new Color(0.0F, 0.0F, 0.0F, 0.4F * par2).getRGB();
        Gui.drawRect(par0, par1, par0 + this.getWidth(), par1 + 39.5F, var9);
        Gui.drawRect2(par0 + 2.5, par1 + 31.0F, this.getWidth() - 4.5, 2.5, var9);
        Gui.drawRect2(par0 + 2.5, par1 + 34.5, this.getWidth() - 4.5, 2.5, var9);
        float var10 = (float)Math.max(0.0, (this.getWidth() - 3.5) * var7);
        this.f2579.animate(var10, 18);
        if (this.f2579.getOutput() > 0.0F) {
            C335.drawGradientRectBordered(
                par0 + 2.5,
                par1 + 31.0F,
                par0 + 1.5 + this.f2579.getOutput(),
                par1 + 33.5,
                0.74,
                C132.applyOpacity(-16737215, par2),
                C132.applyOpacity(-7405631, par2),
                var9,
                var9
            );
        }

        double var11 = par3.getTotalArmorValue() / 20.0;
        if (var11 > 0.0) {
            C335.drawGradientRectBordered(
                par0 + 2.5,
                par1 + 34.5,
                par0 + 1.5 + (this.getWidth() - 3.5) * var11,
                par1 + 37.0F,
                0.74,
                C132.applyOpacity(-16750672, par2),
                C132.applyOpacity(-12986881, par2),
                var9,
                var9
            );
        }

        GlStateManager.pushMatrix();
        C335.setAlphaLimit(0.0F);
        int var13 = C132.applyOpacity(-1, par2);
        if (par3 instanceof AbstractClientPlayer) {
            C335.color(var13);
            float var14 = 0.8125F;
            GlStateManager.scale(var14, var14, var14);
            this.renderPlayer2D(par0 / var14 + 3.0F, par1 / var14 + 3.0F, 32.0F, 32.0F, (AbstractClientPlayer)par3);
        } else {
            Gui.drawRect2(par0 + 3.0F, par1 + 3.0F, 25.0, 25.0, var9);
            GlStateManager.scale(2.0F, 2.0F, 2.0F);
            var5.drawStringWithShadow("?", (par0 + 11.0F) / 2.0F, (par1 + 11.0F) / 2.0F, var13);
        }

        GlStateManager.popMatrix();
        var5.drawString(par3.getName(), par0 + 31.0F, par1 + 5.0F, var13);
        var6.drawString("Health: " + this.f2580.format(par3.getHealth()), par0 + 31.0F, par1 + 15.0F, var13);
        var6.drawString(
            "Distance: " + this.f2580.format(mc.thePlayer.getDistanceToEntity(par3)) + "m",
            par0 + 31.0F,
            par1 + 22.0F,
            var13
        );
    }

    @Override
    public void renderEffects(float par0, float par1, float par2, boolean par3) {
        Gui.drawRect(par0, par1, par0 + this.getWidth(), par1 + 39.5F, C132.applyOpacity(Color.BLACK.getRGB(), par2));
    }
}
