package net.minecraft.network.play.server;

import java.io.IOException;
import java.util.Collection;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.util.Vec4b;
import net.minecraft.world.storage.MapData;

public class S34PacketMaps implements Packet<INetHandlerPlayClient> {
    private int mapId;
    private byte mapScale;
    private Vec4b[] mapVisiblePlayersVec4b;
    private int mapMinX;
    private int mapMinY;
    private int mapMaxX;
    private int mapMaxY;
    private byte[] mapDataBytes;

    public S34PacketMaps() {
    }

    public S34PacketMaps(
        int par0, byte par1, Collection<Vec4b> par2, byte[] par3, int par4, int par5, int par6, int par7
    ) {
        this.mapId = par0;
        this.mapScale = par1;
        this.mapVisiblePlayersVec4b = par2.toArray(new Vec4b[par2.size()]);
        this.mapMinX = par4;
        this.mapMinY = par5;
        this.mapMaxX = par6;
        this.mapMaxY = par7;
        this.mapDataBytes = new byte[par6 * par7];

        for (int var9 = 0; var9 < par6; var9++) {
            for (int var10 = 0; var10 < par7; var10++) {
                this.mapDataBytes[var9 + var10 * par6] = par3[par4 + var9 + (par5 + var10) * 128];
            }
        }
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.mapId = par0.readVarIntFromBuffer();
        this.mapScale = par0.readByte();
        this.mapVisiblePlayersVec4b = new Vec4b[par0.readVarIntFromBuffer()];

        for (int var2 = 0; var2 < this.mapVisiblePlayersVec4b.length; var2++) {
            short var3 = par0.readByte();
            this.mapVisiblePlayersVec4b[var2] = new Vec4b(
                (byte)(var3 >> 4 & 15), par0.readByte(), par0.readByte(), (byte)(var3 & 15)
            );
        }

        this.mapMaxX = par0.readUnsignedByte();
        if (this.mapMaxX > 0) {
            this.mapMaxY = par0.readUnsignedByte();
            this.mapMinX = par0.readUnsignedByte();
            this.mapMinY = par0.readUnsignedByte();
            this.mapDataBytes = par0.readByteArray();
        }
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeVarIntToBuffer(this.mapId);
        par0.writeByte(this.mapScale);
        par0.writeVarIntToBuffer(this.mapVisiblePlayersVec4b.length);

        for (Vec4b var5 : this.mapVisiblePlayersVec4b) {
            par0.writeByte((var5.func_176110_a() & 15) << 4 | var5.func_176111_d() & 15);
            par0.writeByte(var5.func_176112_b());
            par0.writeByte(var5.func_176113_c());
        }

        par0.writeByte(this.mapMaxX);
        if (this.mapMaxX > 0) {
            par0.writeByte(this.mapMaxY);
            par0.writeByte(this.mapMinX);
            par0.writeByte(this.mapMinY);
            par0.writeByteArray(this.mapDataBytes);
        }
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleMaps(this);
    }

    public int getMapId() {
        return this.mapId;
    }

    public void setMapdataTo(MapData par0) {
        par0.scale = this.mapScale;
        par0.mapDecorations.clear();

        for (int var2 = 0; var2 < this.mapVisiblePlayersVec4b.length; var2++) {
            Vec4b var3 = this.mapVisiblePlayersVec4b[var2];
            par0.mapDecorations.put("icon-" + var2, var3);
        }

        for (int var4 = 0; var4 < this.mapMaxX; var4++) {
            for (int var5 = 0; var5 < this.mapMaxY; var5++) {
                par0.colors[this.mapMinX + var4 + (this.mapMinY + var5) * 128] = this.mapDataBytes[var4
                    + var5 * this.mapMaxX];
            }
        }
    }
}
