package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.World;

public class S33PacketUpdateSign implements Packet<INetHandlerPlayClient> {
    private World world;
    private BlockPos blockPos;
    private IChatComponent[] lines;

    public S33PacketUpdateSign() {
    }

    public S33PacketUpdateSign(World par0, BlockPos par1, IChatComponent[] par2) {
        this.world = par0;
        this.blockPos = par1;
        this.lines = new IChatComponent[]{par2[0], par2[1], par2[2], par2[3]};
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.blockPos = par0.readBlockPos();
        this.lines = new IChatComponent[4];

        for (int var2 = 0; var2 < 4; var2++) {
            this.lines[var2] = par0.readChatComponent();
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeBlockPos(this.blockPos);

        for (int var2 = 0; var2 < 4; var2++) {
            par0.writeChatComponent(this.lines[var2]);
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleUpdateSign(this);
    }

    public BlockPos getPos() {
        return this.blockPos;
    }

    public IChatComponent[] getLines() {
        return this.lines;
    }
}
