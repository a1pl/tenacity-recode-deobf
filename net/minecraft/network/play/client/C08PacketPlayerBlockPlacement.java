package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.BlockPos;

public class C08PacketPlayerBlockPlacement implements Packet<INetHandlerPlayServer> {
    private static final BlockPos NEGATIVE = new BlockPos(-1, -1, -1);
    private BlockPos position;
    private int placedBlockDirection;
    private ItemStack stack;
    private float facingX;
    private float facingY;
    private float facingZ;

    public C08PacketPlayerBlockPlacement() {
    }

    public C08PacketPlayerBlockPlacement(ItemStack par0) {
        this(NEGATIVE, 255, par0, 0.0F, 0.0F, 0.0F);
    }

    public C08PacketPlayerBlockPlacement(BlockPos par0, int par1, ItemStack par2, float par3, float par4, float par5) {
        this.position = par0;
        this.placedBlockDirection = par1;
        this.stack = par2 != null ? par2.copy() : null;
        this.facingX = par3;
        this.facingY = par4;
        this.facingZ = par5;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.position = par0.readBlockPos();
        this.placedBlockDirection = par0.readUnsignedByte();
        this.stack = par0.readItemStackFromBuffer();
        this.facingX = par0.readUnsignedByte() / 16.0F;
        this.facingY = par0.readUnsignedByte() / 16.0F;
        this.facingZ = par0.readUnsignedByte() / 16.0F;
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeBlockPos(this.position);
        par0.writeByte(this.placedBlockDirection);
        par0.writeItemStackToBuffer(this.stack);
        par0.writeByte((int)(this.facingX * 16.0F));
        par0.writeByte((int)(this.facingY * 16.0F));
        par0.writeByte((int)(this.facingZ * 16.0F));
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processPlayerBlockPlacement(this);
    }

    public BlockPos getPosition() {
        return this.position;
    }

    public int getPlacedBlockDirection() {
        return this.placedBlockDirection;
    }

    public ItemStack getStack() {
        return this.stack;
    }

    public float getPlacedBlockOffsetX() {
        return this.facingX;
    }

    public float getPlacedBlockOffsetY() {
        return this.facingY;
    }

    public float getPlacedBlockOffsetZ() {
        return this.facingZ;
    }

    @Override
    public int getID() {
        return 14;
    }
}
