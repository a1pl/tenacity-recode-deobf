package dev.tenacity;

import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;

public class C376 extends C121.StateEvent {
    private final EntityLivingBase f2334;
    private final RendererLivingEntity<?> f2335;
    private final float f2336;
    private final double f2337;
    private final double f2338;
    private final double f2339;

    public EntityLivingBase getEntity() {
        return this.f2334;
    }

    public RendererLivingEntity<?> getRenderer() {
        return this.f2335;
    }

    public float getPartialTicks() {
        return this.f2336;
    }

    public double getX() {
        return this.f2337;
    }

    public double getY() {
        return this.f2338;
    }

    public double getZ() {
        return this.f2339;
    }

    public C376(EntityLivingBase par0, RendererLivingEntity<?> par1, float par2, double par3, double par4, double par5) {
        this.f2334 = par0;
        this.f2335 = par1;
        this.f2336 = par2;
        this.f2337 = par3;
        this.f2338 = par5;
        this.f2339 = par51;
    }
}
