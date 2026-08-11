package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class C1 extends C480 {
    private final C459 f9 = new C459();

    public C1() {
        super("Old Tenacity");
    }

    @Override
    public void render(float par0, float par1, float par2, EntityLivingBase par3) {
        this.setWidth(Math.max(145.0F, C150.tenacityBoldFont26.getStringWidth(par3.getName()) + 40.0F));
        this.setHeight(37.0F);
        Color var5 = C132.applyOpacity(C298.getClientColors().getFirst(), par2);
        Color var6 = C132.applyOpacity(C298.getClientColors().getSecond(), par2);
        Color var7 = new Color(20, 18, 18, (int)(90.0F * par2));
        int var8 = C132.applyOpacity(-1, par2);
        C441.drawRound(par0, par1, this.getWidth(), this.getHeight(), 4.0F, var7);
        if (par3 instanceof AbstractClientPlayer) {
            C417.initStencilToWrite();
            C335.renderRoundedRect(par0 + 3.0F, par1 + 3.0F, 31.0F, 31.0F, 4.0F, -1);
            C417.readStencilBuffer(1);
            C335.color(-1, par2);
            this.renderPlayer2D(par0 + 3.0F, par1 + 3.0F, 31.0F, 31.0F, (AbstractClientPlayer)par3);
            C417.uninitStencilBuffer();
            GlStateManager.disableBlend();
        } else {
            C150.tenacityBoldFont32
                .drawCenteredStringWithShadow(
                    "?", par0 + 20.0F, par1 + 17.0F - C150.tenacityBoldFont32.getHeight() / 2.0F, var8
                );
        }

        C150.tenacityBoldFont26.drawStringWithShadow(par3.getName(), par0 + 39.0F, par1 + 5.0F, var8);
        float var9 = MathHelper.clamp_float(
            (par3.getHealth() + par3.getAbsorptionAmount()) / (par3.getMaxHealth() + par3.getAbsorptionAmount()),
            0.0F,
            1.0F
        );
        float var10 = this.getWidth() - 44.0F;
        float var11 = 3.0F;
        this.f9.animate(var10 * var9, 18);
        Color var12 = new Color(0, 0, 0, (int)par2 * 110);
        float var13 = this.f9.getOutput();
        C441.drawRound(par0 + 39.0F, par1 + this.getHeight() - 12.0F, 98.0F, var11, 1.5F, var12);
        C441.drawGradientHorizontal(par0 + 39.0F, par1 + this.getHeight() - 12.0F, var13, var11, 1.5F, var5, var6);
        String var14 = (int)C42.round(var9 * 100.0F, 0.01) + "%";
        C150.tenacityFont16
            .drawStringWithShadow(
                var14,
                par0 + 34.0F + Math.min(Math.max(1.0F, var13), var10 - 11.0F),
                par1 + this.getHeight() - (14 + C150.tenacityFont16.getHeight()),
                var8
            );
    }

    @Override
    public void renderEffects(float par0, float par1, float par2, boolean par3) {
        C441.drawRound(par0, par1, this.getWidth(), this.getHeight(), 4.0F, C132.applyOpacity(Color.BLACK, par2));
    }
}
