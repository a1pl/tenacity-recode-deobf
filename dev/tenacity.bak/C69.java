package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.entity.EntityLivingBase;

public class C69 extends C480 {
    private final C459 f387 = new C459();

    public C69() {
        super("Tenacity");
    }

    @Override
    public void render(float par0, float par1, float par2, EntityLivingBase par3) {
        int var5 = C132.applyOpacity(-1, par2);
        this.setWidth(Math.max(155.0F, tenacityBoldFont22.getStringWidth(par3.getName()) + 75.0F));
        this.setHeight(50.0F);
        C335.setAlphaLimit(0.0F);
        float var6 = 0.8F * par2;
        C441.drawGradientRound(
            par0,
            par1,
            this.getWidth(),
            this.getHeight(),
            6.0F,
            C132.applyOpacity(this.colorWheel.getColor1(), var6),
            C132.applyOpacity(this.colorWheel.getColor4(), var6),
            C132.applyOpacity(this.colorWheel.getColor2(), var6),
            C132.applyOpacity(this.colorWheel.getColor3(), var6)
        );
        float var7 = 38.0F;
        if (par3 instanceof AbstractClientPlayer) {
            C417.initStencilToWrite();
            C335.circleNoSmoothRGB(par0 + 10.0F, par1 + this.getHeight() / 2.0F - var7 / 2.0F, var7, -1);
            C417.readStencilBuffer(1);
            C335.resetColor();
            C335.setAlphaLimit(0.0F);
            C335.color(var5);
            this.renderPlayer2D(
                par0 + 10.0F, par1 + this.getHeight() / 2.0F - var7 / 2.0F, var7, var7, (AbstractClientPlayer)par3
            );
            C417.uninitStencilBuffer();
        } else {
            tenacityBoldFont32.drawCenteredStringWithShadow(
                "?", par0 + 30.0F, par1 + 25.0F - tenacityBoldFont32.getHeight() / 2.0F, var5
            );
        }

        tenacityBoldFont22.drawCenteredString(
            par3.getName(), par0 + 10.0F + var7 + (this.getWidth() - (10.0F + var7)) / 2.0F, par1 + 10.0F, var5
        );
        float var8 = (par3.getHealth() + par3.getAbsorptionAmount())
            / (par3.getMaxHealth() + par3.getAbsorptionAmount());
        float var9 = this.getWidth() - (var7 + 30.0F);
        float var10 = var9 * var8;
        this.f387.animate(var10, 18);
        C441.drawRound(par0 + 20.0F + var7, par1 + 25.0F, var9, 4.0F, 2.0F, C132.applyOpacity(Color.BLACK, 0.3F * par2));
        C441.drawRound(
            par0 + 20.0F + var7, par1 + 25.0F, this.f387.getOutput(), 4.0F, 2.0F, C132.applyOpacity(Color.WHITE, par2)
        );
        String var11 = C42.DF_0.format(var8 * 100.0F) + "%";
        tenacityFont18.drawCenteredString(
            var11 + " - " + Math.round(par3.getDistanceToEntity(mc.thePlayer)) + "m",
            par0 + 10.0F + var7 + (this.getWidth() - (10.0F + var7)) / 2.0F,
            par1 + 35.0F,
            var5
        );
    }

    @Override
    public void renderEffects(float par0, float par1, float par2, boolean par3) {
        if (par3) {
            C441.drawGradientRound(
                par0,
                par1,
                this.getWidth(),
                this.getHeight(),
                6.0F,
                C132.applyOpacity(this.colorWheel.getColor1(), par2),
                C132.applyOpacity(this.colorWheel.getColor4(), par2),
                C132.applyOpacity(this.colorWheel.getColor2(), par2),
                C132.applyOpacity(this.colorWheel.getColor3(), par2)
            );
        } else {
            C441.drawRound(par0, par1, this.getWidth(), this.getHeight(), 6.0F, C132.applyOpacity(Color.BLACK, par2));
        }
    }
}
