package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;

public class C92 extends C480 {
    private boolean f1110;
    public final List<C92.Particle> particles = new ArrayList<>();
    private final C313 f1111 = new C313();
    private final C459 f1112 = new C459();

    public C92() {
        super("Rise");
    }

    @Override
    public void render(float par0, float par1, float par2, EntityLivingBase par3) {
        this.setWidth(Math.max(128.0F, tenacityFont20.getStringWidth("Name: " + par3.getName()) + 60.0F));
        this.setHeight(50.0F);
        int var5 = C132.applyOpacity(-1, par2);
        C441.drawRound(par0, par1, this.getWidth(), this.getHeight(), 6.0F, new Color(0, 0, 0, (int)(110.0F * par2)));
        int var6 = (int)(par3.hurtTime * 0.35F);
        float var7 = (par3.getHealth() + par3.getAbsorptionAmount())
            / (par3.getMaxHealth() + par3.getAbsorptionAmount());
        float var8 = (this.getWidth() - 28.0F) * var7;
        this.f1112.animate(var8, 18);
        C261.startBlend();
        C478.drawGradientLR(
            par0 + 5.0F,
            par1 + 40.0F,
            this.f1112.getOutput(),
            5.0F,
            par2,
            this.colorWheel.getColor1(),
            this.colorWheel.getColor2()
        );

        for (C92.Particle var10 : this.particles) {
            var10.x = par0 + 20.0F;
            var10.y = par1 + 20.0F;
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (var10.opacity > 4.0F) {
                var10.render2D();
            }
        }

        if (par3 instanceof AbstractClientPlayer) {
            double var13 = -(par3.hurtTime * 23);
            C335.color(C132.applyOpacity(new Color(255, (int)(255.0 + var13), (int)(255.0 + var13)), par2).getRGB());
            this.renderPlayer2D(
                par0 + 5.0F + var6 / 2.0F, par1 + 5.0F + var6 / 2.0F, 30 - var6, 30 - var6, (AbstractClientPlayer)par3
            );
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        }

        if (this.f1111.hasTimeElapsed(16L, true)) {
            for (C92.Particle var16 : this.particles) {
                var16.updatePosition();
                if (var16.opacity < 1.0F) {
                    this.particles.remove(var16);
                }
            }
        }

        double var15 = C42.round(par3.getHealth() + par3.getAbsorptionAmount(), 1);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        tenacityFont18.drawString(String.valueOf(var15), par0 + this.f1112.getOutput() + 8.0F, par1 + 38.0F, var5);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        tenacityFont20.drawString("Name: " + par3.getName(), par0 + 40.0F, par1 + 10.0F, var5);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        tenacityFont20.drawString(
            "Distance: " + C42.round(mc.thePlayer.getDistanceToEntity(par3), 1) + " Hurt: " + par3.hurtTime,
            par0 + 40.0F,
            par1 + 22.0F,
            var5
        );
        if (par3.hurtTime == 9 && !this.f1110) {
            for (int var11 = 0; var11 <= 15; var11++) {
                C92.Particle var12 = new C92.Particle();
                var12.init(
                    par0 + 20.0F,
                    par1 + 20.0F,
                    (float)((Math.random() - 0.5) * 2.0 * 1.4),
                    (float)((Math.random() - 0.5) * 2.0 * 1.4),
                    (float)(Math.random() * 4.0),
                    var11 % 2 == 0 ? this.colorWheel.getColor1() : this.colorWheel.getColor2()
                );
                this.particles.add(var12);
            }

            this.f1110 = true;
        }

        if (par3.hurtTime == 8) {
            this.f1110 = false;
        }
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

    public static class Particle {
        public float x;
        public float y;
        public float adjustedX;
        public float adjustedY;
        public float deltaX;
        public float deltaY;
        public float size;
        public float opacity;
        public Color color;

        public void render2D() {
            C441.drawRound(
                this.x + this.adjustedX,
                this.y + this.adjustedY,
                this.size,
                this.size,
                this.size / 2.0F - 0.5F,
                C132.applyOpacity(this.color, this.opacity / 255.0F)
            );
        }

        public void updatePosition() {
            for (int var1 = 1; var1 <= 2; var1++) {
                this.adjustedX = this.adjustedX + this.deltaX;
                this.adjustedY = this.adjustedY + this.deltaY;
                this.deltaY = (float)(this.deltaY * 0.97);
                this.deltaX = (float)(this.deltaX * 0.97);
                this.opacity--;
                if (this.opacity < 1.0F) {
                    this.opacity = 1.0F;
                }
            }
        }

        public void init(float par0, float par1, float par2, float par3, float par4, Color par5) {
            this.x = par0;
            this.y = par1;
            this.deltaX = par2;
            this.deltaY = par3;
            this.size = par4;
            this.opacity = 254.0F;
            this.color = par5;
        }
    }
}
