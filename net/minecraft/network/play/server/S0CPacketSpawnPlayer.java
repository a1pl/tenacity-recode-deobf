package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.MathHelper;

public class S0CPacketSpawnPlayer implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private UUID playerId;
    private int x;
    private int y;
    private int z;
    private byte yaw;
    private byte pitch;
    private int currentItem;
    private DataWatcher watcher;
    private List<DataWatcher.WatchableObject> field_148958_j;

    public S0CPacketSpawnPlayer() {
    }

    public S0CPacketSpawnPlayer(EntityPlayer par0) {
        this.entityId = par0.getEntityId();
        this.playerId = par0.getGameProfile().getId();
        this.x = MathHelper.floor_double(par0.posX * 32.0);
        this.y = MathHelper.floor_double(par0.posY * 32.0);
        this.z = MathHelper.floor_double(par0.posZ * 32.0);
        this.yaw = (byte)(par0.rotationYaw * 256.0F / 360.0F);
        this.pitch = (byte)(par0.rotationPitch * 256.0F / 360.0F);
        ItemStack var2 = par0.inventory.getCurrentItem();
        this.currentItem = var2 == null ? 0 : Item.getIdFromItem(var2.getItem());
        this.watcher = par0.getDataWatcher();
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readVarIntFromBuffer();
        this.playerId = par0.readUuid();
        this.x = par0.readInt();
        this.y = par0.readInt();
        this.z = par0.readInt();
        this.yaw = par0.readByte();
        this.pitch = par0.readByte();
        this.currentItem = par0.readShort();
        this.field_148958_j = DataWatcher.readWatchedListFromPacketBuffer(par0);
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.entityId);
        par0.writeUuid(this.playerId);
        par0.writeInt(this.x);
        par0.writeInt(this.y);
        par0.writeInt(this.z);
        par0.writeByte(this.yaw);
        par0.writeByte(this.pitch);
        par0.writeShort(this.currentItem);
        this.watcher.writeTo(par0);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleSpawnPlayer(this);
    }

    public List<DataWatcher.WatchableObject> func_148944_c() {
        if (this.field_148958_j == null) {
            this.field_148958_j = this.watcher.getAllWatched();
        }

        return this.field_148958_j;
    }

    public int getEntityID() {
        return this.entityId;
    }

    public UUID getPlayer() {
        return this.playerId;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getZ() {
        return this.z;
    }

    public byte getYaw() {
        return this.yaw;
    }

    public byte getPitch() {
        return this.pitch;
    }

    public int getCurrentItemID() {
        return this.currentItem;
    }
}
