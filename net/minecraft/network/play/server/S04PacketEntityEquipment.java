package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S04PacketEntityEquipment implements Packet<INetHandlerPlayClient> {
    private int entityID;
    private int equipmentSlot;
    private ItemStack itemStack;

    public S04PacketEntityEquipment() {
    }

    public S04PacketEntityEquipment(int par0, int par1, ItemStack par2) {
        this.entityID = par0;
        this.equipmentSlot = par1;
        this.itemStack = par2 == null ? null : par2.copy();
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityID = par0.readVarIntFromBuffer();
        this.equipmentSlot = par0.readShort();
        this.itemStack = par0.readItemStackFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityID);
        par0.writeShort(this.equipmentSlot);
        par0.writeItemStackToBuffer(this.itemStack);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleEntityEquipment(this);
    }

    public ItemStack getItemStack() {
        return this.itemStack;
    }

    public int getEntityID() {
        return this.entityID;
    }

    public int getEquipmentSlot() {
        return this.equipmentSlot;
    }
}
