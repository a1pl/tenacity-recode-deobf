package dev.tenacity.event.impl.render;

import dev.tenacity.event.impl.CancellableEvent;
import net.minecraft.entity.EntityLivingBase;

public class RenderModelEvent extends CancellableEvent.StateEvent {
    private final EntityLivingBase f950;
    private final Runnable f951;
    private final Runnable f952;

    public RenderModelEvent(EntityLivingBase par0, Runnable par1, Runnable par2) {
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
