package dev.tenacity.event.impl.player;


import dev.tenacity.event.impl.CancellableEvent;
import net.minecraft.entity.Entity;
import net.minecraft.util.MovingObjectPosition;

public final class AttackTargetEvent extends CancellableEvent.StateEvent {
    private final AttackTargetEvent.Source f1382;
    private final MovingObjectPosition f1383;
    private final Entity f1384;

    private AttackTargetEvent(AttackTargetEvent.Source par0, MovingObjectPosition par1, Entity par2) {
        this.f1382 = par0;
        this.f1383 = par1;
        this.f1384 = par2;
    }

    public static AttackTargetEvent click(MovingObjectPosition par0) {
        return new AttackTargetEvent(AttackTargetEvent.Source.CLICK, par0, par0 == null ? null : par0.entityHit);
    }

    public static AttackTargetEvent direct(Entity par0) {
        return new AttackTargetEvent(AttackTargetEvent.Source.DIRECT, null, par0);
    }

    public AttackTargetEvent.Source getSource() {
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
