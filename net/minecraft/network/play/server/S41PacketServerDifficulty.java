package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.EnumDifficulty;

public class S41PacketServerDifficulty implements Packet<INetHandlerPlayClient> {
    private EnumDifficulty difficulty;
    private boolean difficultyLocked;

    public S41PacketServerDifficulty() {
    }

    public S41PacketServerDifficulty(EnumDifficulty par0, boolean par1) {
        this.difficulty = par0;
        this.difficultyLocked = par1;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleServerDifficulty(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.difficulty = EnumDifficulty.getDifficultyEnum(par0.readUnsignedByte());
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeByte(this.difficulty.getDifficultyId());
    }

    public boolean isDifficultyLocked() {
        return this.difficultyLocked;
    }

    public EnumDifficulty getDifficulty() {
        return this.difficulty;
    }
}
