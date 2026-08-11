package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.IChatComponent;

public class S2DPacketOpenWindow implements Packet<INetHandlerPlayClient> {
    private int windowId;
    private String inventoryType;
    private IChatComponent windowTitle;
    private int slotCount;
    private int entityId;

    public S2DPacketOpenWindow() {
    }

    public S2DPacketOpenWindow(int par0, String par1, IChatComponent par2) {
        this(par0, par1, par2, 0);
    }

    public S2DPacketOpenWindow(int par0, String par1, IChatComponent par2, int par3) {
        this.windowId = par0;
        this.inventoryType = par1;
        this.windowTitle = par2;
        this.slotCount = par3;
    }

    public S2DPacketOpenWindow(int par0, String par1, IChatComponent par2, int par3, int par4) {
        this(par0, par1, par2, par3);
        this.entityId = par4;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleOpenWindow(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.windowId = par0.readUnsignedByte();
        this.inventoryType = par0.readStringFromBuffer(32);
        this.windowTitle = par0.readChatComponent();
        this.slotCount = par0.readUnsignedByte();
        if (this.inventoryType.equals("EntityHorse")) {
            this.entityId = par0.readInt();
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.windowId);
        par0.writeString(this.inventoryType);
        par0.writeChatComponent(this.windowTitle);
        par0.writeByte(this.slotCount);
        if (this.inventoryType.equals("EntityHorse")) {
            par0.writeInt(this.entityId);
        }
    }

    public int getWindowId() {
        return this.windowId;
    }

    public String getGuiId() {
        return this.inventoryType;
    }

    public IChatComponent getWindowTitle() {
        return this.windowTitle;
    }

    public int getSlotCount() {
        return this.slotCount;
    }

    public int getEntityId() {
        return this.entityId;
    }

    public boolean hasSlots() {
        return this.slotCount > 0;
    }

    @Override
    public int getID() {
        return 27;
    }
}
