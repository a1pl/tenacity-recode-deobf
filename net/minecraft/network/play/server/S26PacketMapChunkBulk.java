package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.List;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.chunk.Chunk;

public class S26PacketMapChunkBulk implements Packet<INetHandlerPlayClient> {
    private int[] xPositions;
    private int[] zPositions;
    private S21PacketChunkData.Extracted[] chunksData;
    private boolean isOverworld;

    public S26PacketMapChunkBulk() {
    }

    public S26PacketMapChunkBulk(List<Chunk> par0) {
        int var2 = par0.size();
        this.xPositions = new int[var2];
        this.zPositions = new int[var2];
        this.chunksData = new S21PacketChunkData.Extracted[var2];
        this.isOverworld = !((Chunk)par0.get(0)).getWorld().provider.getHasNoSky();

        for (int var3 = 0; var3 < var2; var3++) {
            Chunk var4 = (Chunk)par0.get(var3);
            S21PacketChunkData.Extracted var5 = S21PacketChunkData.getExtractedData(var4, true, this.isOverworld, 65535);
            this.xPositions[var3] = var4.xPosition;
            this.zPositions[var3] = var4.zPosition;
            this.chunksData[var3] = var5;
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.isOverworld = par0.readBoolean();
        int var2 = par0.readVarIntFromBuffer();
        this.xPositions = new int[var2];
        this.zPositions = new int[var2];
        this.chunksData = new S21PacketChunkData.Extracted[var2];

        for (int var3 = 0; var3 < var2; var3++) {
            this.xPositions[var3] = par0.readInt();
            this.zPositions[var3] = par0.readInt();
            this.chunksData[var3] = new S21PacketChunkData.Extracted();
            this.chunksData[var3].dataSize = par0.readShort() & '\uffff';
            this.chunksData[var3].data = new byte[S21PacketChunkData.func_180737_a(
                Integer.bitCount(this.chunksData[var3].dataSize), this.isOverworld, true
            )];
        }

        for (int var4 = 0; var4 < var2; var4++) {
            par0.readBytes(this.chunksData[var4].data);
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeBoolean(this.isOverworld);
        par0.writeVarIntToBuffer(this.chunksData.length);

        for (int var2 = 0; var2 < this.xPositions.length; var2++) {
            par0.writeInt(this.xPositions[var2]);
            par0.writeInt(this.zPositions[var2]);
            par0.writeShort((short)(this.chunksData[var2].dataSize & 65535));
        }

        for (int var3 = 0; var3 < this.xPositions.length; var3++) {
            par0.writeBytes(this.chunksData[var3].data);
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleMapChunkBulk(this);
    }

    public int getChunkX(int par0) {
        return this.xPositions[par0];
    }

    public int getChunkZ(int par0) {
        return this.zPositions[par0];
    }

    public int getChunkCount() {
        return this.xPositions.length;
    }

    public byte[] getChunkBytes(int par0) {
        return this.chunksData[par0].data;
    }

    public int getChunkSize(int par0) {
        return this.chunksData[par0].dataSize;
    }
}
