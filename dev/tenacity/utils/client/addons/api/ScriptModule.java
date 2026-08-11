package dev.tenacity.utils.client.addons.api;

import dev.tenacity.module.Category;
import dev.tenacity.event.annotations.EventTarget;
import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.event.impl.player.ChatReceivedEvent;
import dev.tenacity.event.impl.player.MotionEvent;
import dev.tenacity.event.impl.player.UpdateEvent;
import dev.tenacity.event.impl.render.Render3DEvent;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.module.Module;
import dev.tenacity.utils.client.addons.api.objects.PlayerState;
import dev.tenacity.utils.client.addons.rise.Location;

/**
 * Bridges a compiled {@link Script} into Tenacity's module system, dispatching every hook to the
 * script purely by reflection (see {@link Script#invoke}) - a script implements no required
 * interface. Ported from Novoline's {@code ScriptModule}, adapted onto Tenacity's {@link Module}
 * base class and event system (which has no equivalents for Novoline's mouse/GUI/world-join
 * hooks, so those are dropped here rather than guessed).
 */
public final class ScriptModule extends Module {

    private final Script script;

    public ScriptModule(String name, Script script) {
        super(name, Category.SCRIPTS, "Tenacity script");
        this.script = script;
    }

    public Script getScript() {
        return script;
    }

    @Override
    public void onEnable() {
        super.onEnable();
        ScriptManager.getInstance().onEnable(script, this);
    }

    @Override
    public void onDisable() {
        super.onDisable();
        ScriptManager.getInstance().onDisable(script);
    }

    @EventTarget
    public void onChat(ChatReceivedEvent event) {
        String message = event.getRawMessage();
        if (message == null || message.isEmpty()) return;

        if (ScriptManager.getInstance().invokeBoolean("onChat", this, message) == 0) {
            event.setCancelled(true);
        }
    }

    @EventTarget
    public void onSendPacket(SendPacketEvent event) {
        dev.tenacity.utils.client.addons.api.packets.serverbound.CPacket converted =
                dev.tenacity.utils.client.addons.api.packets.PacketHandler.convertServerBound(event.getPacket());
        if (converted != null && ScriptManager.getInstance().invokeBoolean("onPacketSent", this, converted) == 0) {
            event.setCancelled(true);
        }
    }

    @EventTarget
    public void onReceivePacket(ReceivePacketEvent event) {
        dev.tenacity.utils.client.addons.api.packets.clientbound.SPacket converted =
                dev.tenacity.utils.client.addons.api.packets.PacketHandler.convertClientBound(event.getPacket());
        if (converted != null && ScriptManager.getInstance().invokeBoolean("onPacketReceived", this, converted) == 0) {
            event.setCancelled(true);
        }
    }

    @EventTarget
    public void onRenderWorld(Render3DEvent event) {
        ScriptManager.getInstance().invoke("onRenderWorld", this, event.getTicks());
        ScriptManager.getInstance().invoke("onRenderTick", this, event.getTicks());
    }

    @EventTarget
    public void onPlayerUpdate(UpdateEvent event) {
        ScriptManager.getInstance().invoke("onPreUpdate", this);
        ScriptManager.getInstance().invoke("onPostPlayerInput", this);
    }

    @EventTarget
    public void onTick(TickEvent event) {
        if (event.isPre()) {
            ScriptManager.getInstance().invoke("onTick", this);
        }
    }

    // TODO(port): no Tenacity equivalent yet for Novoline's SpawnCheckEvent (world join) - drop until one exists.
    // TODO(port): no Tenacity equivalent yet for Novoline's MouseEvent - drop until one exists.
    // TODO(port): no Tenacity equivalent yet for Novoline's RenderScreenEvent (GUI open/close) - drop until one exists.

    // Tenacity's MotionEvent has no pre/post split (unlike Novoline's MotionUpdateEvent), so this
    // fires once per motion update rather than as separate onPreMotion/onPostMotion hooks.
    @EventTarget
    public void onMotion(MotionEvent event) {
        PlayerState playerState = new PlayerState(event);
        ScriptManager.getInstance().invoke("onPreMotion", this, playerState);

        Location location = event.getMotionEvent();
        location.setX(playerState.x);
        location.setY(playerState.y);
        location.setZ(playerState.z);
        location.setYaw(playerState.yaw);
        location.setPitch(playerState.pitch);
    }
}
