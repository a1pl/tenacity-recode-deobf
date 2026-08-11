package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;

public class S21PacketChunkData implements Packet<INetHandlerPlayClient> {
    private int chunkX;
    private int chunkZ;
    private S21PacketChunkData.Extracted extractedData;
    private boolean field_149279_g;

    public S21PacketChunkData() {
    }

    public S21PacketChunkData(Chunk par0, boolean par1, int par2) {
        this.chunkX = par0.xPosition;
        this.chunkZ = par0.zPosition;
        this.field_149279_g = par1;
        this.extractedData = getExtractedData(par0, par1, !par0.getWorld().provider.getHasNoSky(), par2);
    }

    @Override
    public void readPacketData(PacketBuffer par0) throws IOException {
        this.chunkX = par0.readInt();
        this.chunkZ = par0.readInt();
        this.field_149279_g = par0.readBoolean();
        this.extractedData = new S21PacketChunkData.Extracted();
        this.extractedData.dataSize = par0.readShort();
        this.extractedData.data = par0.readByteArray();
    }

    @Override
    public void writePacketData(PacketBuffer par0) throws IOException {
        par0.writeInt(this.chunkX);
        par0.writeInt(this.chunkZ);
        par0.writeBoolean(this.field_149279_g);
        par0.writeShort((short)(this.extractedData.dataSize & 65535));
        par0.writeByteArray(this.extractedData.data);
    }

    public void processPacket(INetHandlerPlayClient par0) {
        par0.handleChunkData(this);
    }

    public byte[] getExtractedDataBytes() {
        return this.extractedData.data;
    }

    protected static int func_180737_a(int par0, boolean par1, boolean par2) {
        int var3 = par0 * 2 * 16 * 16 * 16;
        int var4 = par0 * 16 * 16 * 16 / 2;
        int var5 = par1 ? par0 * 16 * 16 * 16 / 2 : 0;
        int var6 = par2 ? 256 : 0;
        return var3 + var4 + var5 + var6;
    }

    public static S21PacketChunkData.Extracted getExtractedData(Chunk par0, boolean par1, boolean par2, int par3) {
        ExtendedBlockStorage[] var4 = par0.getBlockStorageArray();
        S21PacketChunkData.Extracted var5 = new S21PacketChunkData.Extracted();
        ArrayList var6 = Lists.newArrayList();

        for (int var7 = 0; var7 < var4.length; var7++) {
            ExtendedBlockStorage var8 = var4[var7];
            if (var8 != null && (!par1 || !var8.isEmpty()) && (par3 & 1 << var7) != 0) {
                var5.dataSize |= 1 << var7;
                var6.add(var8);
            }
        }

        var5.data = new byte[func_180737_a(Integer.bitCount(var5.dataSize), par2, par1)];
        int var15 = 0;

        for (ExtendedBlockStorage var9 : var6) {
            char[] var10 = var9.getData();

            for (char var14 : var10) {
                var5.data[var15++] = (byte)(var14 & 0xFF);
                var5.data[var15++] = (byte)(var14 >> '\b' & 0xFF);
            }
        }

        for (ExtendedBlockStorage var20 : var6) {
            var15 = func_179757_a(var20.getBlocklightArray().getData(), var5.data, var15);
        }

        if (par2) {
            for (ExtendedBlockStorage var21 : var6) {
                var15 = func_179757_a(var21.getSkylightArray().getData(), var5.data, var15);
            }
        }

        if (par1) {
            func_179757_a(par0.getBiomeArray(), var5.data, var15);
        }

        return var5;
    }

    private static int func_179757_a(byte[] par0, byte[] par1, int par2) {
        System.arraycopy(par0, 0, par1, par2, par0.length);
        return par2 + par0.length;
    }

    public int getChunkX() {
        return this.chunkX;
    }

    public int getChunkZ() {
        return this.chunkZ;
    }

    public int getExtractedSize() {
        return this.extractedData.dataSize;
    }

    public boolean func_149274_i() {
        return this.field_149279_g;
    }

    public static class Extracted {
        public byte[] data;
        public int dataSize;
    }
}
