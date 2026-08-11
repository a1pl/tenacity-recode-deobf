package dev.tenacity.utils.client.addons.api.packets.clientbound;

import dev.tenacity.utils.client.addons.api.objects.ItemStack;
import net.minecraft.network.play.server.S04PacketEntityEquipment;

public class S04 extends SPacket {

    public int entityId;
    public int slot;
    public ItemStack item;

    public S04(S04PacketEntityEquipment e) {
        super(e);
        this.entityId = e.getEntityID();
        this.slot = e.getEquipmentSlot();
        this.item = ItemStack.convert(e.getItemStack());
    }

    public S04(int entityId, int slot, ItemStack item) {
        super(new S04PacketEntityEquipment(entityId, slot, item != null ? item.itemStack : null));
        this.entityId = entityId;
        this.slot = slot;
        this.item = item;
    }
}
