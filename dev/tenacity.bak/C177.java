package dev.tenacity;

import java.util.Random;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class C177 {
    private C148 f1050;
    private C148 f1051 = new C326(10000, 1.0);
    private float f1052;
    private float f1053;
    private final float f1054;
    private final float f1055;
    private final float f1056;
    private final float f1057;
    private float f1058;
    private final C353 f1059;
    static int seed = 0;

    public C177(ScaledResolution par0, C353 par1) {
        Random var3 = new Random();
        this.f1059 = par1;
        float var4 = par0.getScaledWidth() + var3.nextFloat() * (par0.getScaledWidth() / 2.0F);
        float var5 = var3.nextFloat() * -par0.getScaledHeight();
        this.f1054 = var4 + var4 * (seed * 0.1F);
        this.f1055 = var5 + var5 * (seed * 0.1F);
        this.f1058 = var3.nextFloat() * (par0.getScaledHeight() / 4.0F);
        this.f1056 = par1.getParticleType().equals(C221.BIG) ? 1.5F : 3.0F;
        this.f1057 = var3.nextFloat() * 360.0F;
        seed++;
        if (seed > 7) {
            seed = 0;
        }
    }

    public void draw() {
        if (this.f1050 == null) {
            this.f1050 = new C326(1000, 1.0);
        }

        this.f1051.setDirection(this.f1050.finished(C155.FORWARDS) ? C155.FORWARDS : C155.BACKWARDS);
        float var1 = this.f1059.getDimensions().getFirst().intValue() / 2.0F;
        float var2 = this.f1059.getDimensions().getSecond().intValue() / 2.0F;
        float var3 = this.f1052 + var1 / 2.0F;
        float var4 = this.f1053 + var2 / 2.0F;
        C335.resetColor();
        C335.setAlphaLimit(0.0F);
        C335.color(-1, this.f1050.getOutput().floatValue());
        GlStateManager.enableBlend();
        GL11.glPushMatrix();
        GL11.glTranslatef(var3, var4, 0.0F);
        GL11.glRotatef(this.f1057 * this.f1051.getOutput().floatValue(), 0.0F, 0.0F, 1.0F);
        GL11.glTranslatef(-var3, -var4, 0.0F);
        C335.drawImage(this.f1059.getLocation(), this.f1052, this.f1053, var1, var2);
        GL11.glPopMatrix();
    }

    public C148 getFadeInAnimation() {
        return this.f1050;
    }

    public C148 getRotateAnimation() {
        return this.f1051;
    }

    public float getX() {
        return this.f1052;
    }

    public float getY() {
        return this.f1053;
    }

    public float getInitialX() {
        return this.f1054;
    }

    public float getInitialY() {
        return this.f1055;
    }

    public float getSpeed() {
        return this.f1056;
    }

    public float getRotation() {
        return this.f1057;
    }

    public float getTicks() {
        return this.f1058;
    }

    public C353 getParticleImage() {
        return this.f1059;
    }

    public void setFadeInAnimation(C148 par0) {
        this.f1050 = par0;
    }

    public void setRotateAnimation(C148 par0) {
        this.f1051 = par0;
    }

    public void setX(float par0) {
        this.f1052 = par0;
    }

    public void setY(float par0) {
        this.f1053 = par0;
    }

    public void setTicks(float par0) {
        this.f1058 = par0;
    }
}
