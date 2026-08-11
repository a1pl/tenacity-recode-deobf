package dev.tenacity.event.impl.render;


import dev.tenacity.event.impl.CancellableEvent;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
public class ShaderEvent extends CancellableEvent {
    private final boolean f1273;
    private final MultipleBoolSetting f1274;

    public ShaderEvent(boolean par0, MultipleBoolSetting par1) {
        this.f1273 = par0;
        this.f1274 = par1;
    }

    public boolean isBloom() {
        return this.f1273;
    }

    public MultipleBoolSetting getBloomOptions() {
        return this.f1274;
    }
}
