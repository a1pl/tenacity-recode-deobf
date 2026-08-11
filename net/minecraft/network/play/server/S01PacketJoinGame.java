package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;

public class S01PacketJoinGame implements Packet<INetHandlerPlayClient> {
    private int entityId;
    private boolean hardcoreMode;
    private WorldSettings.GameType gameType;
    private int dimension;
    private EnumDifficulty difficulty;
    private int maxPlayers;
    private WorldType worldType;
    private boolean reducedDebugInfo;

    public S01PacketJoinGame() {
    }

    public S01PacketJoinGame(
        int par0,
        WorldSettings.GameType par1,
        boolean par2,
        int par3,
        EnumDifficulty par4,
        int par5,
        WorldType par6,
        boolean par7
    ) {
        this.entityId = par0;
        this.dimension = par3;
        this.difficulty = par4;
        this.gameType = par1;
        this.maxPlayers = par5;
        this.hardcoreMode = par2;
        this.worldType = par6;
        this.reducedDebugInfo = par7;
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.entityId = par0.readInt();
        int var2 = par0.readUnsignedByte();
        this.hardcoreMode = (var2 & 8) == 8;
        var2 &= -9;
        this.gameType = WorldSettings.GameType.getByID(var2);
        this.dimension = par0.readByte();
        this.difficulty = EnumDifficulty.getDifficultyEnum(par0.readUnsignedByte());
        this.maxPlayers = par0.readUnsignedByte();
        this.worldType = WorldType.parseWorldType(par0.readStringFromBuffer(16));
        if (this.worldType == null) {
            this.worldType = WorldType.DEFAULT;
        }

        this.reducedDebugInfo = par0.readBoolean();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeInt(this.entityId);
        int var2 = this.gameType.getID();
        if (this.hardcoreMode) {
            var2 |= 8;
        }

        par0.writeByte(var2);
        par0.writeByte(this.dimension);
        par0.writeByte(this.difficulty.getDifficultyId());
        par0.writeByte(this.maxPlayers);
        par0.writeString(this.worldType.getWorldTypeName());
        par0.writeBoolean(this.reducedDebugInfo);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleJoinGame(this);
    }

    public int getEntityId() {
        return this.entityId;
    }

    public boolean isHardcoreMode() {
        return this.hardcoreMode;
    }

    public WorldSettings.GameType getGameType() {
        return this.gameType;
    }

    public int getDimension() {
        return this.dimension;
    }

    public EnumDifficulty getDifficulty() {
        return this.difficulty;
    }

    public int getMaxPlayers() {
        return this.maxPlayers;
    }

    public WorldType getWorldType() {
        return this.worldType;
    }

    public boolean isReducedDebugInfo() {
        return this.reducedDebugInfo;
    }
}
