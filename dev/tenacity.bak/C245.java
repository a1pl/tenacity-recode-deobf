package dev.tenacity;

import java.awt.Color;
import net.minecraft.client.gui.Gui;

public class C245 implements C389 {
    private final C134 f1467;
    private final String f1468;
    private final String f1469;
    private final float f1470;
    private final C313 f1471;
    private final C148 f1472;

    public C245(C134 par0, String par1, String par2) {
        this(par0, par1, par2, C435.getToggleTime());
    }

    public C245(C134 par0, String par1, String par2, float par3) {
        this.f1468 = par1;
        this.f1469 = par2;
        this.f1470 = (float)((long)(par3 * 1000.0F));
        this.f1471 = new C313();
        this.f1467 = par0;
        this.f1472 = new C326(250, 1.0);
    }

    public void drawDefault(float par0, float par1, float par2, float par3, float par4, boolean par5) {
        Color var7 = C132.applyOpacity(
            C132.interpolateColorC(Color.BLACK, this.getNotificationType().getColor(), 0.65F), 0.7F * par4
        );
        C441.drawRound(par0, par1, par2, par3, 4.0F, var7);
        Color var8 = C132.applyOpacity(this.getNotificationType().getColor(), par4);
        Color var9 = C132.applyOpacity(Color.WHITE, par4);
        String var10 = this.getNotificationType().getIcon();
        C150.iconFont35
            .drawString(
                this.getNotificationType().getIcon(),
                par0 + 5.0F,
                par1 + C150.iconFont35.getMiddleOfBox(par3) + 1.0F,
                var8
            );
        if (par5) {
            tenacityBoldFont22.drawString(
                this.getTitle(),
                par0 + 10.0F + C150.iconFont35.getStringWidth(this.getNotificationType().getIcon()),
                par1 + tenacityBoldFont22.getMiddleOfBox(par3),
                var9
            );
        } else {
            tenacityBoldFont22.drawString(
                this.getTitle(),
                par0 + 10.0F + C150.iconFont35.getStringWidth(this.getNotificationType().getIcon()),
                par1 + 4.0F,
                var9
            );
            tenacityFont18.drawString(
                this.getDescription(),
                par0 + 10.0F + C150.iconFont35.getStringWidth(this.getNotificationType().getIcon()),
                par1 + 7.0F + tenacityBoldFont22.getHeight(),
                var9
            );
        }
    }

    public void blurDefault(float par0, float par1, float par2, float par3, float par4, boolean par5) {
        Color var7 = C132.applyOpacity(
            C132.interpolateColorC(Color.BLACK, this.getNotificationType().getColor(), par5 ? 0.65F : 0.0F), par4
        );
        C441.drawRound(par0, par1, par2, par3, 4.0F, var7);
    }

    public void drawExhi(float par0, float par1, float par2, float par3) {
        boolean var5 = C361.INSTANCE.getModuleCollection().getModule(C217.class).isEnabled();
        Gui.drawRect2(par0, par1, par2, par3, new Color(0.1F, 0.1F, 0.1F, var5 ? 0.4F : 0.75F).getRGB());
        float var6 = Math.min((float)this.f1471.getTime() / this.getTime(), 1.0F);
        Gui.drawRect2(
            par0 + par2 * var6,
            par1 + par3 - 1.0F,
            par2 - par2 * var6,
            1.0,
            this.getNotificationType().getColor().getRGB()
        );
        C150.iconFont40
            .drawString(
                this.getNotificationType().getIcon(),
                par0 + 3.0F,
                par1 + C150.iconFont40.getMiddleOfBox(par3) + 1.0F,
                this.getNotificationType().getColor()
            );
        C215 var7 = tahomaFont.size(18);
        var7.drawString(
            this.getTitle(),
            par0 + 7.0F + C150.iconFont40.getStringWidth(this.getNotificationType().getIcon()),
            par1 + 4.0F,
            Color.WHITE
        );
        tahomaFont.size(14)
            .drawString(
                this.getDescription(),
                par0 + 7.0F + C150.iconFont40.getStringWidth(this.getNotificationType().getIcon()),
                par1 + 8.5F + var7.getHeight(),
                Color.WHITE
            );
    }

    public void blurExhi(float par0, float par1, float par2, float par3) {
        Gui.drawRect2(par0, par1, par2, par3, Color.BLACK.getRGB());
        C335.resetColor();
    }

    public void drawSuicideX(float par0, float par1, float par2, float par3, float par4) {
        float var6 = par3 * par4 <= 6.0F ? 0.0F : par3 * par4;
        float var7 = par1 + par3 - var6;
        String var8 = this.getTitle()
            + (!this.getTitle().endsWith(".") && !this.getTitle().endsWith("/") ? ". " : " ")
            + this.getDescription();
        tenacityBoldFont22.drawCenteredString(
            var8,
            par0 + par2 / 2.0F,
            var7 + tenacityBoldFont22.getMiddleOfBox(var6),
            C132.applyOpacity(Color.WHITE, par4 - 0.5F)
        );
    }

    public void blurSuicideX(float par0, float par1, float par2, float par3, float par4) {
        float var6 = par3 * par4 <= 6.0F ? 0.0F : par3 * par4;
        float var7 = par1 + par3 - var6;
        C441.drawRound(par0, var7, par2, var6, 4.0F, Color.BLACK);
    }

    public C134 getNotificationType() {
        return this.f1467;
    }

    public String getTitle() {
        return this.f1468;
    }

    public String getDescription() {
        return this.f1469;
    }

    public float getTime() {
        return this.f1470;
    }

    public C313 getTimerUtil() {
        return this.f1471;
    }

    public C148 getAnimation() {
        return this.f1472;
    }
}
