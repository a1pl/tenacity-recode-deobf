package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.chunk.Chunk;

public class S22PacketMultiBlockChange implements Packet<INetHandlerPlayClient> {
    private ChunkCoordIntPair chunkPosCoord;
    private S22PacketMultiBlockChange.BlockUpdateData[] changedBlocks;

    public S22PacketMultiBlockChange() {
    }

    public S22PacketMultiBlockChange(int par0, short[] par1, Chunk par2) {
        this.chunkPosCoord = new ChunkCoordIntPair(par2.xPosition, par2.zPosition);
        this.changedBlocks = new S22PacketMultiBlockChange.BlockUpdateData[par0];

        for (int var4 = 0; var4 < this.changedBlocks.length; var4++) {
            this.changedBlocks[var4] = new S22PacketMultiBlockChange.BlockUpdateData(par1[var4], par2);
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.chunkPosCoord = new ChunkCoordIntPair(par0.readInt(), par0.readInt());
        this.changedBlocks = new S22PacketMultiBlockChange.BlockUpdateData[par0.readVarIntFromBuffer()];

        for (int var2 = 0; var2 < this.changedBlocks.length; var2++) {
            this.changedBlocks[var2] = new S22PacketMultiBlockChange.BlockUpdateData(
                par0.readShort(), Block.BLOCK_STATE_IDS.getByValue(par0.readVarIntFromBuffer())
            );
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeInt(this.chunkPosCoord.chunkXPos);
        par0.writeInt(this.chunkPosCoord.chunkZPos);
        par0.writeVarIntToBuffer(this.changedBlocks.length);

        for (S22PacketMultiBlockChange.BlockUpdateData var5 : this.changedBlocks) {
            par0.writeShort(var5.func_180089_b());
            par0.writeVarIntToBuffer(Block.BLOCK_STATE_IDS.get(var5.getBlockState()));
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleMultiBlockChange(this);
    }

    public S22PacketMultiBlockChange.BlockUpdateData[] getChangedBlocks() {
        return this.changedBlocks;
    }

    public class BlockUpdateData {
        private final short chunkPosCrammed;
        private final IBlockState blockState;

        public BlockUpdateData(short par1, IBlockState par2) {
            this.chunkPosCrammed = par1;
            this.blockState = par2;
        }

        public BlockUpdateData(short par1, Chunk par2) {
            this.chunkPosCrammed = par1;
            this.blockState = par2.getBlockState(this.getPos());
        }

        public BlockPos getPos() {
            return new BlockPos(
                S22PacketMultiBlockChange.this.chunkPosCoord
                    .getBlock(
                        this.chunkPosCrammed >> 12 & 15, this.chunkPosCrammed & 255, this.chunkPosCrammed >> 8 & 15
                    )
            );
        }

        public short func_180089_b() {
            return this.chunkPosCrammed;
        }

        public IBlockState getBlockState() {
            return this.blockState;
        }
    }
}
