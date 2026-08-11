package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;

public class S07PacketRespawn implements Packet<INetHandlerPlayClient> {
    private int dimensionID;
    private EnumDifficulty difficulty;
    private WorldSettings.GameType gameType;
    private WorldType worldType;

    public S07PacketRespawn() {
    }

    public S07PacketRespawn(int par0, EnumDifficulty par1, WorldType par2, WorldSettings.GameType par3) {
        this.dimensionID = par0;
        this.difficulty = par1;
        this.gameType = par3;
        this.worldType = par2;
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleRespawn(this);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.dimensionID = par0.readInt();
        this.difficulty = EnumDifficulty.getDifficultyEnum(par0.readUnsignedByte());
        this.gameType = WorldSettings.GameType.getByID(par0.readUnsignedByte());
        this.worldType = WorldType.parseWorldType(par0.readStringFromBuffer(16));
        if (this.worldType == null) {
            this.worldType = WorldType.DEFAULT;
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeInt(this.dimensionID);
        par0.writeByte(this.difficulty.getDifficultyId());
        par0.writeByte(this.gameType.getID());
        par0.writeString(this.worldType.getWorldTypeName());
    }

    public int getDimensionID() {
        return this.dimensionID;
    }

    public EnumDifficulty getDifficulty() {
        return this.difficulty;
    }

    public WorldSettings.GameType getGameType() {
        return this.gameType;
    }

    public WorldType getWorldType() {
        return this.worldType;
    }
}
