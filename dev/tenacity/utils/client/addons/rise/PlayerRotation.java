package dev.tenacity.utils.client.addons.rise;


import dev.tenacity.utils.player.MovementUtils;
import dev.tenacity.event.impl.CancellableEvent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;

public class PlayerRotation extends CancellableEvent {
    private float f1842;
    private float f1843;
    private float f1844;
    private float f1845;
    private float f1846;

    public void setStrafe(float par0) {
        this.f1842 = par0;
    }

    public void setForward(float par0) {
        this.f1843 = par0;
    }

    public void setFriction(float par0) {
        this.f1844 = par0;
    }

    public void setYaw(float par0) {
        this.f1845 = par0;
    }

    public void applyMotion(double par0, float par1) {
        float var4 = 1.0F - par1;
        EntityPlayerSP var5 = Minecraft.getMinecraft().thePlayer;
        par1 = (float)(par1 * 0.91);
        if (var5.onGround) {
            MovementUtils.setSpeed(par0);
        } else {
            var5.motionX = var5.getMotionX() * par1;
            var5.motionZ = var5.getMotionZ() * par1;
            this.f1844 = (float)par0 * var4;
        }
    }

    public float getStrafe() {
        return this.f1842;
    }

    public float getForward() {
        return this.f1843;
    }

    public float getFriction() {
        return this.f1844;
    }

    public float getYaw() {
        return this.f1845;
    }

    public float getPitch() {
        return this.f1846;
    }

    public PlayerRotation(float par0, float par1, float par2, float par3, float par4) {
        this.f1842 = par0;
        this.f1843 = par1;
        this.f1844 = par2;
        this.f1845 = par3;
        this.f1846 = par4;
    }
}
