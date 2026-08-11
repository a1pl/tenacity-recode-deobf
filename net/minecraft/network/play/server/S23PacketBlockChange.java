package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class S23PacketBlockChange implements Packet<INetHandlerPlayClient> {
    private BlockPos blockPosition;
    private IBlockState blockState;

    public S23PacketBlockChange() {
    }

    public S23PacketBlockChange(World par0, BlockPos par1) {
        this.blockPosition = par1;
        this.blockState = par0.getBlockState(par1);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.blockPosition = par0.readBlockPos();
        this.blockState = Block.BLOCK_STATE_IDS.getByValue(par0.readVarIntFromBuffer());
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeBlockPos(this.blockPosition);
        par0.writeVarIntToBuffer(Block.BLOCK_STATE_IDS.get(this.blockState));
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleBlockChange(this);
    }

    public IBlockState getBlockState() {
        return this.blockState;
    }

    public BlockPos getBlockPosition() {
        return this.blockPosition;
    }
}
