package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.util.BlockPos;
import org.apache.commons.lang3.StringUtils;

public class C14PacketTabComplete implements Packet<INetHandlerPlayServer> {
    private String message;
    private BlockPos targetBlock;

    public C14PacketTabComplete() {
    }

    public C14PacketTabComplete(String par0) {
        this(par0, (BlockPos)null);
    }

    public C14PacketTabComplete(String par0, BlockPos par1) {
        this.message = par0;
        this.targetBlock = par1;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.message = par0.readStringFromBuffer(32767);
        boolean var2 = par0.readBoolean();
        if (var2) {
            this.targetBlock = par0.readBlockPos();
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeString(StringUtils.substring(this.message, 0, 32767));
        boolean var2 = this.targetBlock != null;
        par0.writeBoolean(var2);
        if (var2) {
            par0.writeBlockPos(this.targetBlock);
        }
    }

    public void processPacket(INetHandlerPlayServer par0) {
        par0.processTabComplete(this);
    }

    public String getMessage() {
        return this.message;
    }

    public BlockPos getTargetBlock() {
        return this.targetBlock;
    }

    @Override
    public int getID() {
        return 20;
    }
}
