package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C10PacketCreativeInventoryAction implements Packet<INetHandlerPlayServer> {
    private int slotId;
    private ItemStack stack;

    public C10PacketCreativeInventoryAction() {
    }

    public C10PacketCreativeInventoryAction(int par0, ItemStack par1) {
        this.slotId = par0;
        this.stack = par1 != null ? par1.copy() : null;
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processCreativeInventoryAction(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.slotId = par0.readShort();
        this.stack = par0.readItemStackFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeShort(this.slotId);
        par0.writeItemStackToBuffer(this.stack);
    }

    public int getSlotId() {
        return this.slotId;
    }

    public ItemStack getStack() {
        return this.stack;
    }

    @Override
    public int getID() {
        return 16;
    }
}
