package dev.tenacity;

import net.minecraft.entity.EntityLivingBase;

public class C162 extends C121.StateEvent {
    private final EntityLivingBase f950;
    private final Runnable f951;
    private final Runnable f952;

    public C162(EntityLivingBase par0, Runnable par1, Runnable par2) {
        this.f950 = par0;
        this.f951 = par1;
        this.f952 = par2;
    }

    public EntityLivingBase getEntity() {
        return this.f950;
    }

    public void drawModel() {
        this.f951.run();
    }

    public void drawLayers() {
        this.f952.run();
    }
}
