package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C0EPacketClickWindow implements Packet<INetHandlerPlayServer> {
    private int windowId;
    private int slotId;
    private int usedButton;
    private short actionNumber;
    private ItemStack clickedItem;
    private int mode;

    public C0EPacketClickWindow() {
    }

    public C0EPacketClickWindow(int par0, int par1, int par2, int par3, ItemStack par4, short par5) {
        this.windowId = par0;
        this.slotId = par1;
        this.usedButton = par2;
        this.clickedItem = par4 != null ? par4.copy() : null;
        this.actionNumber = par5;
        this.mode = par3;
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processClickWindow(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.windowId = par0.readByte();
        this.slotId = par0.readShort();
        this.usedButton = par0.readByte();
        this.actionNumber = par0.readShort();
        this.mode = par0.readByte();
        this.clickedItem = par0.readItemStackFromBuffer();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.windowId);
        par0.writeShort(this.slotId);
        par0.writeByte(this.usedButton);
        par0.writeShort(this.actionNumber);
        par0.writeByte(this.mode);
        par0.writeItemStackToBuffer(this.clickedItem);
    }

    public int getWindowId() {
        return this.windowId;
    }

    public int getSlotId() {
        return this.slotId;
    }

    public int getUsedButton() {
        return this.usedButton;
    }

    public short getActionNumber() {
        return this.actionNumber;
    }

    public ItemStack getClickedItem() {
        return this.clickedItem;
    }

    public int getMode() {
        return this.mode;
    }

    @Override
    public int getID() {
        return 4;
    }
}
