package dev.tenacity.event.impl.render;

import dev.tenacity.event.impl.CancellableEvent;
import java.util.function.BiConsumer;

public class ItemTransformEvent extends CancellableEvent {
    private final BiConsumer<Float, Float> f2595;
    private final Runnable f2596;
    private final float f2597;
    private final float f2598;

    public float getSwingProgress() {
        return this.f2597;
    }

    public float getEquipProgress() {
        return this.f2598;
    }

    public void transformFirstPersonItem(float par0, float par1) {
        this.f2595.accept(par0, par1);
    }

    public void doBlockTransformations() {
        this.f2596.run();
    }

    public ItemTransformEvent(BiConsumer<Float, Float> par0, Runnable par1, float par2, float par3) {
        this.f2595 = par0;
        this.f2596 = par1;
        this.f2597 = par2;
        this.f2598 = par3;
    }
}
