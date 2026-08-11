package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class S0APacketUseBed implements Packet<INetHandlerPlayClient> {
    private int playerID;
    private BlockPos bedPos;

    public S0APacketUseBed() {
    }

    public S0APacketUseBed(EntityPlayer par0, BlockPos par1) {
        this.playerID = par0.getEntityId();
        this.bedPos = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.playerID = par0.readVarIntFromBuffer();
        this.bedPos = par0.readBlockPos();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.playerID);
        par0.writeBlockPos(this.bedPos);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleUseBed(this);
    }

    public EntityPlayer getPlayer(World par0) {
        return (EntityPlayer)par0.getEntityByID(this.playerID);
    }

    public BlockPos getBedPosition() {
        return this.bedPos;
    }
}
