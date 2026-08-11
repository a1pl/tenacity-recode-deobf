package dev.tenacity;

import net.minecraft.entity.Entity;
import net.minecraft.util.MovingObjectPosition;

public final class C234 extends C121.StateEvent {
    private final C234.Source f1382;
    private final MovingObjectPosition f1383;
    private final Entity f1384;

    private C234(C234.Source par0, MovingObjectPosition par1, Entity par2) {
        this.f1382 = par0;
        this.f1383 = par1;
        this.f1384 = par2;
    }

    public static C234 click(MovingObjectPosition par0) {
        return new C234(C234.Source.CLICK, par0, par0 == null ? null : par0.entityHit);
    }

    public static C234 direct(Entity par0) {
        return new C234(C234.Source.DIRECT, null, par0);
    }

    public C234.Source getSource() {
        return this.f1382;
    }

    public MovingObjectPosition getHitResult() {
        return this.f1383;
    }

    public Entity getTargetEntity() {
        return this.f1384;
    }

    public enum Source {
        CLICK,
        DIRECT;
    }
}
