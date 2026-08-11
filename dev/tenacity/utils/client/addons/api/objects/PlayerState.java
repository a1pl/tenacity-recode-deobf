package dev.tenacity.utils.client.addons.api.objects;

import dev.tenacity.event.impl.player.MotionEvent;
import dev.tenacity.utils.client.addons.rise.Location;

/**
 * Mutable snapshot of the local player's position/rotation for the {@code onPreMotion} script
 * hook - a script can read and write these fields, and
 * {@link dev.tenacity.utils.client.addons.api.ScriptModule#onMotion} writes any changes back into
 * the real event's {@link Location}.
 *
 * Tenacity's {@link MotionEvent} wraps a single {@link Location} (x/y/z/yaw/pitch only) rather
 * than Novoline's flat MotionUpdateEvent fields, and carries no pre/post state or ground/sprint/
 * sneak flags, so those aren't available here.
 */
public class PlayerState {

    public double x;
    public double y;
    public double z;
    public float yaw;
    public float pitch;

    public PlayerState(MotionEvent event) {
        Location location = event.getMotionEvent();
        this.x = location.getX();
        this.y = location.getY();
        this.z = location.getZ();
        this.yaw = location.getYaw();
        this.pitch = location.getPitch();
    }

    public boolean equals(PlayerState playerState) {
        if (playerState == null) {
            return false;
        }
        return this.x == playerState.x && this.y == playerState.y && this.z == playerState.z
                && this.yaw == playerState.yaw && this.pitch == playerState.pitch;
    }
}
