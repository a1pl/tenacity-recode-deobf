package dev.tenacity.utils.client.addons.api.packets.serverbound;

import net.minecraft.client.Minecraft;
import net.minecraft.network.play.client.C0BPacketEntityAction;

public class C0B extends CPacket {

    private static final Minecraft mc = Minecraft.getMinecraft();

    public String action;
    public int horsePower;

    public C0B(String action, int horsePower) {
        super(null);
        this.action = action;
        this.horsePower = horsePower;
    }

    public C0B(C0BPacketEntityAction packet) {
        super(packet);
        this.action = packet.getAction().name();
        this.horsePower = packet.getAuxData();
    }

    @Override
    public C0BPacketEntityAction convert() {
        return new C0BPacketEntityAction(mc.thePlayer, C0BPacketEntityAction.Action.valueOf(this.action), horsePower);
    }
}
