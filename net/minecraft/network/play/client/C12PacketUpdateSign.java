package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IChatComponent;

public class C12PacketUpdateSign implements Packet<INetHandlerPlayServer> {
    private BlockPos pos;
    private IChatComponent[] lines;

    public C12PacketUpdateSign() {
    }

    public C12PacketUpdateSign(BlockPos par0, IChatComponent[] par1) {
        this.pos = par0;
        this.lines = new IChatComponent[]{par1[0], par1[1], par1[2], par1[3]};
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.pos = par0.readBlockPos();
        this.lines = new IChatComponent[4];

        for (int var2 = 0; var2 < 4; var2++) {
            String var3 = par0.readStringFromBuffer(384);
            IChatComponent var4 = IChatComponent.Serializer.jsonToComponent(var3);
            this.lines[var2] = var4;
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeBlockPos(this.pos);

        for (int var2 = 0; var2 < 4; var2++) {
            IChatComponent var3 = this.lines[var2];
            String var4 = IChatComponent.Serializer.componentToJson(var3);
            par0.writeString(var4);
        }
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processUpdateSign(this);
    }

    public BlockPos getPosition() {
        return this.pos;
    }

    public IChatComponent[] getLines() {
        return this.lines;
    }

    @Override
    public int getID() {
        return 18;
    }
}
