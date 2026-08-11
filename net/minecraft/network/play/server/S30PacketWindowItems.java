package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S30PacketWindowItems implements Packet<INetHandlerPlayClient> {
    private int windowId;
    private ItemStack[] itemStacks;

    public S30PacketWindowItems() {
    }

    public S30PacketWindowItems(int par0, List<ItemStack> par1) {
        this.windowId = par0;
        this.itemStacks = new ItemStack[par1.size()];

        for (int var3 = 0; var3 < this.itemStacks.length; var3++) {
            ItemStack var4 = (ItemStack)par1.get(var3);
            this.itemStacks[var3] = var4 == null ? null : var4.copy();
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.windowId = par0.readUnsignedByte();
        short var2 = par0.readShort();
        this.itemStacks = new ItemStack[var2];

        for (int var3 = 0; var3 < var2; var3++) {
            this.itemStacks[var3] = par0.readItemStackFromBuffer();
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.windowId);
        par0.writeShort(this.itemStacks.length);

        for (ItemStack var5 : this.itemStacks) {
            par0.writeItemStackToBuffer(var5);
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleWindowItems(this);
    }

    public int func_148911_c() {
        return this.windowId;
    }

    public ItemStack[] getItemStacks() {
        return this.itemStacks;
    }

    public int getWindowId() {
        return this.windowId;
    }
}
