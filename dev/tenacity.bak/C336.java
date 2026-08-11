package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class C336 extends C480 {
    private final C459 f2124 = new C459();

    public C336() {
        super("Novoline");
    }

    @Override
    public void render(float par0, float par1, float par2, EntityLivingBase par3) {
        IFontRenderer var5 = mc.fontRendererObj;
        double var6 = MathHelper.clamp_float(
            (par3.getHealth() + par3.getAbsorptionAmount()) / (par3.getMaxHealth() + par3.getAbsorptionAmount()),
            0.0F,
            1.0F
        );
        Color var8 = C132.applyOpacity(C298.getClientColors().getFirst(), par2);
        Color var9 = C132.applyOpacity(C298.getClientColors().getSecond(), par2);
        this.setWidth(Math.max(120.0F, var5.getStringWidth(par3.getName()) + 50.0F));
        this.setHeight(34.0F);
        int var10 = (int)(par2 * 255.0F);
        Gui.drawRect2(par0, par1, this.getWidth(), this.getHeight(), new Color(29, 29, 29, var10).getRGB());
        Gui.drawRect2(
            par0 + 1.0F,
            par1 + 1.0F,
            this.getWidth() - 2.0F,
            this.getHeight() - 2.0F,
            new Color(40, 40, 40, var10).getRGB()
        );
        Gui.drawRect2(par0 + 34.0F, par1 + 15.0F, 83.0, 10.0, C132.applyOpacity(-14213603, par2));
        float var11 = (float)(83.0 * var6);
        this.f2124.animate(var11, 40);
        C335.drawGradientRect(
            par0 + 34.0F,
            par1 + 15.0F,
            par0 + 34.0F + this.f2124.getOutput(),
            par1 + 25.0F,
            var8.darker().darker().getRGB(),
            var9.darker().darker().getRGB()
        );
        C335.drawGradientRect(
            par0 + 34.0F, par1 + 15.0F, par0 + 34.0F + var11, par1 + 25.0F, var8.getRGB(), var9.getRGB()
        );
        int var12 = C132.applyOpacity(-1, par2);
        int var13 = C132.applyOpacity(-1, (float)Math.max(0.1, par2));
        C261.startBlend();
        if (par3 instanceof AbstractClientPlayer) {
            C335.color(var12);
            this.renderPlayer2D(par0 + 3.5F, par1 + 3.0F, 28.0F, 28.0F, (AbstractClientPlayer)par3);
        } else {
            var5.drawStringWithShadow(
                "?", par0 + 17.0F - var5.getStringWidth("?") / 2.0F, par1 + 17.0F - var5.FONT_HEIGHT / 2.0F, var13
            );
        }

        C261.startBlend();
        var5.drawStringWithShadow(par3.getName(), par0 + 34.0F, par1 + 5.0F, var13);
        String var14 = C42.round(var6 * 100.0, 2) + "%";
        var5.drawStringWithShadow(
            var14, par0 + 17.0F + this.getWidth() / 2.0F - var5.getStringWidth(var14) / 2.0F, par1 + 16.0F, var13
        );
    }

    @Override
    public void renderEffects(float par0, float par1, float par2, boolean par3) {
        Gui.drawRect2(par0, par1, this.getWidth(), this.getHeight(), C132.applyOpacity(Color.BLACK.getRGB(), par2));
    }
}
