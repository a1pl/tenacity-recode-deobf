package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.block.Block;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;

public class S24PacketBlockAction implements Packet<INetHandlerPlayClient> {
    private BlockPos blockPosition;
    private int instrument;
    private int pitch;
    private Block block;

    public S24PacketBlockAction() {
    }

    public S24PacketBlockAction(BlockPos par0, Block par1, int par2, int par3) {
        this.blockPosition = par0;
        this.instrument = par2;
        this.pitch = par3;
        this.block = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.blockPosition = par0.readBlockPos();
        this.instrument = par0.readUnsignedByte();
        this.pitch = par0.readUnsignedByte();
        this.block = Block.getBlockById(par0.readVarIntFromBuffer() & 4095);
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeBlockPos(this.blockPosition);
        par0.writeByte(this.instrument);
        par0.writeByte(this.pitch);
        par0.writeVarIntToBuffer(Block.getIdFromBlock(this.block) & 4095);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleBlockAction(this);
    }

    public BlockPos getBlockPosition() {
        return this.blockPosition;
    }

    public int getData1() {
        return this.instrument;
    }

    public int getData2() {
        return this.pitch;
    }

    public Block getBlockType() {
        return this.block;
    }
}
