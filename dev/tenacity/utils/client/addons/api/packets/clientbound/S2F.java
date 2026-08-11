package dev.tenacity.utils.client.addons.api.packets.clientbound;

import dev.tenacity.utils.client.addons.api.objects.ItemStack;
import net.minecraft.network.play.server.S2FPacketSetSlot;

public class S2F extends SPacket {

    public int windowId;
    public int slot;
    public ItemStack itemStack;

    public S2F(S2FPacketSetSlot packet) {
        super(packet);
        this.windowId = packet.getWindowID();
        this.slot = packet.getSlot();
        this.itemStack = ItemStack.convert(packet.getItem());
    }

    public S2F(int windowId, int slot, ItemStack itemStack) {
        super(new S2FPacketSetSlot(windowId, slot, itemStack != null ? itemStack.itemStack : null));
        this.windowId = windowId;
        this.slot = slot;
        this.itemStack = itemStack;
    }
}
