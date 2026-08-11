package dev.tenacity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public class C262 extends C480 {
    private boolean f1581;
    public final List<C262.Particle> particles = new ArrayList<>();
    private final C313 f1582 = new C313();
    private final C459 f1583 = new C459();
    private final C459 f1584 = new C459();

    public C262() {
        super("New Tenacity");
    }

    @Override
    public void render(float par0, float par1, float par2, EntityLivingBase par3) {
        double var5 = mc.thePlayer.getHealth() + mc.thePlayer.getAbsorptionAmount();
        double var7 = par3.getHealth() + par3.getAbsorptionAmount();
        double var9 = C42.round(var5 - var7, 1);
        String var11 = (var9 > 0.0 ? "+" : "") + var9;
        int var12 = (int)tenacityFont18.getStringWidth(var11);
        int var13 = (int)(tenacityFont20.getStringWidth("Name: " + par3.getName()) * 0.9);
        byte var14 = 81;
        int var15 = Math.max(var13 + 45, 36 + var14 + 9 + var12 + 9);
        this.setWidth(var15);
        this.setHeight(45.0F);
        int var16 = C132.applyOpacity(-1, par2);
        C441.drawRound(par0, par1, this.getWidth(), this.getHeight(), 6.0F, new Color(0, 0, 0, (int)(110.0F * par2)));
        int var17 = (int)(par3.hurtTime * 0.32F);
        float var18 = (par3.getHealth() + par3.getAbsorptionAmount())
            / (par3.getMaxHealth() + par3.getAbsorptionAmount());
        float var19 = (this.getWidth() - 9.0F) * var18;
        this.f1583.animate(var19, 18);
        this.f1584.animate(var19, 40);
        C261.startBlend();
        if (this.f1584.getOutput() > this.f1583.getOutput()) {
            C441.drawGradientHorizontal(
                par0 + 4.5F,
                par1 + 36.0F,
                this.f1584.getOutput(),
                4.5F,
                2.0F,
                C132.applyOpacity(this.colorWheel.getColor1().darker().darker(), par2 * 0.5F),
                C132.applyOpacity(this.colorWheel.getColor2().darker().darker(), par2 * 0.5F)
            );
        }

        C441.drawGradientHorizontal(
            par0 + 4.5F,
            par1 + 36.0F,
            this.f1583.getOutput(),
            4.5F,
            2.0F,
            C132.applyOpacity(this.colorWheel.getColor1(), par2),
            C132.applyOpacity(this.colorWheel.getColor2(), par2)
        );

        for (C262.Particle var21 : this.particles) {
            var21.x = par0 + 18.0F;
            var21.y = par1 + 18.0F;
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (var21.opacity > 4.0F) {
                var21.render2D();
            }
        }

        if (par3 instanceof AbstractClientPlayer) {
            double var26 = -(par3.hurtTime * 23);
            C335.color(C132.applyOpacity(new Color(255, (int)(255.0 + var26), (int)(255.0 + var26)), par2).getRGB());
            this.renderPlayer2D(
                par0 + 4.5F + var17 / 2.0F,
                par1 + 4.5F + var17 / 2.0F,
                27 - var17,
                27 - var17,
                (AbstractClientPlayer)par3
            );
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        }

        if (this.f1582.hasTimeElapsed(16L, true)) {
            for (C262.Particle var29 : this.particles) {
                var29.updatePosition();
                if (var29.opacity < 1.0F) {
                    this.particles.remove(var29);
                }
            }
        }

        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        tenacityFont20.drawString("Name: " + par3.getName(), par0 + 36.0F, par1 + 7.0F, var16);
        GlStateManager.pushMatrix();
        GlStateManager.scale(0.9F, 0.9F, 0.9F);
        RenderHelper.enableGUIStandardItemLighting();
        float var28 = (par0 + 36.0F) / 0.9F;
        float var30 = (par1 + 16.0F) / 0.9F;
        ItemStack var22 = par3.getHeldItem();
        if (var22 != null) {
            mc.getRenderItem().renderItemAndEffectIntoGUI(var22, (int)var28, (int)var30);
            var28 += 18.0F;
        }

        for (int var23 = 3; var23 >= 0; var23--) {
            ItemStack var24 = par3.getEquipmentInSlot(var23 + 1);
            if (var24 != null) {
                mc.getRenderItem().renderItemAndEffectIntoGUI(var24, (int)var28, (int)var30);
                var28 += 18.0F;
            }
        }

        RenderHelper.disableStandardItemLighting();
        GlStateManager.popMatrix();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        int var31 = var9 > 0.0
            ? C132.applyOpacity(Color.GREEN, par2).getRGB()
            : (var9 < 0.0 ? C132.applyOpacity(Color.RED, par2).getRGB() : var16);
        tenacityFont18.drawString(var11, par0 + this.getWidth() - var12 - 4.5F, par1 + 16.5F, var31);
        if (par3.hurtTime == 9 && !this.f1581) {
            for (int var32 = 0; var32 <= 15; var32++) {
                C262.Particle var25 = new C262.Particle();
                var25.init(
                    par0 + 18.0F,
                    par1 + 18.0F,
                    (float)((Math.random() - 0.5) * 2.0 * 1.26),
                    (float)((Math.random() - 0.5) * 2.0 * 1.26),
                    (float)(Math.random() * 3.6),
                    var32 % 2 == 0 ? this.colorWheel.getColor1() : this.colorWheel.getColor2()
                );
                this.particles.add(var25);
            }

            this.f1581 = true;
        }

        if (par3.hurtTime == 8) {
            this.f1581 = false;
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
