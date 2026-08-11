package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.BlockPos;

public class S28PacketEffect implements Packet<INetHandlerPlayClient> {
    private int soundType;
    private BlockPos soundPos;
    private int soundData;
    private boolean serverWide;

    public S28PacketEffect() {
    }

    public S28PacketEffect(int par0, BlockPos par1, int par2, boolean par3) {
        this.soundType = par0;
        this.soundPos = par1;
        this.soundData = par2;
        this.serverWide = par3;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.soundType = par0.readInt();
        this.soundPos = par0.readBlockPos();
        this.soundData = par0.readInt();
        this.serverWide = par0.readBoolean();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeInt(this.soundType);
        par0.writeBlockPos(this.soundPos);
        par0.writeInt(this.soundData);
        par0.writeBoolean(this.serverWide);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleEffect(this);
    }

    public boolean isSoundServerwide() {
        return this.serverWide;
    }

    public int getSoundType() {
        return this.soundType;
    }

    public int getSoundData() {
        return this.soundData;
    }

    public BlockPos getSoundPos() {
        return this.soundPos;
    }
}
