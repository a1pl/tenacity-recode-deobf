package dev.tenacity.utils.client.addons.api.packets.serverbound;

import dev.tenacity.module.impl.mods.EntityCulling;
import dev.tenacity.utils.client.addons.api.objects.ItemStack;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;

public class EntityCulling extends CPacket {

    public int slot;
    public ItemStack itemStack;

    public EntityCulling(int slot, ItemStack itemStack) {
        super(null);
        this.slot = slot;
        this.itemStack = itemStack;
    }

    public EntityCulling(C10PacketCreativeInventoryAction packet) {
        super(packet);
        this.slot = packet.getSlotId();
        this.itemStack = ItemStack.convert(packet.getStack());
    }

    @Override
    public C10PacketCreativeInventoryAction convert() {
        return new C10PacketCreativeInventoryAction(slot, itemStack != null ? itemStack.itemStack : null);
    }
}
