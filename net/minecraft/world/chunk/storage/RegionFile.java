package net.minecraft.world.chunk.storage;

import com.google.common.collect.Lists;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.List;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import net.minecraft.server.MinecraftServer;

public class RegionFile {
    private static final byte[] emptySector = new byte[4096];
    private final File fileName;
    private RandomAccessFile dataFile;
    private final int[] offsets = new int[1024];
    private final int[] chunkTimestamps = new int[1024];
    private List<Boolean> sectorFree;
    private int sizeDelta;
    private long lastModified;

    public RegionFile(File par0) {
        this.fileName = par0;
        this.sizeDelta = 0;

        try {
            if (par0.exists()) {
                this.lastModified = par0.lastModified();
            }

            this.dataFile = new RandomAccessFile(par0, "rw");
            if (this.dataFile.length() < 4096L) {
                for (int var2 = 0; var2 < 1024; var2++) {
                    this.dataFile.writeInt(0);
                }

                for (int var7 = 0; var7 < 1024; var7++) {
                    this.dataFile.writeInt(0);
                }

                this.sizeDelta += 8192;
            }

            if ((this.dataFile.length() & 4095L) != 0L) {
                for (int var8 = 0; var8 < (this.dataFile.length() & 4095L); var8++) {
                    this.dataFile.write(0);
                }
            }

            int var9 = (int)this.dataFile.length() / 4096;
            this.sectorFree = Lists.newArrayListWithCapacity(var9);

            for (int var3 = 0; var3 < var9; var3++) {
                this.sectorFree.add(true);
            }

            this.sectorFree.set(0, false);
            this.sectorFree.set(1, false);
            this.dataFile.seek(0L);

            for (int var10 = 0; var10 < 1024; var10++) {
                int var4 = this.dataFile.readInt();
                this.offsets[var10] = var4;
                if (var4 != 0 && (var4 >> 8) + (var4 & 0xFF) <= this.sectorFree.size()) {
                    for (int var5 = 0; var5 < (var4 & 0xFF); var5++) {
                        this.sectorFree.set((var4 >> 8) + var5, false);
                    }
                }
            }

            for (int var11 = 0; var11 < 1024; var11++) {
                int var12 = this.dataFile.readInt();
                this.chunkTimestamps[var11] = var12;
            }
        } catch (IOException var6) {
            var6.printStackTrace();
        }
    }

    public synchronized DataInputStream getChunkDataInputStream(int par0, int par1) {
        if (this.outOfBounds(par0, par1)) {
            return null;
        }

        try {
            int var3 = this.getOffset(par0, par1);
            if (var3 == 0) {
                return null;
            } else {
                int var4 = var3 >> 8;
                int var5 = var3 & 0xFF;
                if (var4 + var5 > this.sectorFree.size()) {
                    return null;
                } else {
                    this.dataFile.seek(var4 * 4096);
                    int var6 = this.dataFile.readInt();
                    if (var6 > 4096 * var5) {
                        return null;
                    } else if (var6 <= 0) {
                        return null;
                    } else {
                        byte var7 = this.dataFile.readByte();
                        if (var7 == 1) {
                            byte[] var10 = new byte[var6 - 1];
                            this.dataFile.read(var10);
                            return new DataInputStream(
                                new BufferedInputStream(new GZIPInputStream(new ByteArrayInputStream(var10)))
                            );
                        } else if (var7 == 2) {
                            byte[] var8 = new byte[var6 - 1];
                            this.dataFile.read(var8);
                            return new DataInputStream(
                                new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(var8)))
                            );
                        } else {
                            return null;
                        }
                    }
                }
            }
        } catch (IOException var9) {
            return null;
        }
    }

    public DataOutputStream getChunkDataOutputStream(int par0, int par1) {
        return this.outOfBounds(par0, par1)
            ? null
            : new DataOutputStream(new DeflaterOutputStream(new RegionFile.ChunkBuffer(par0, par1)));
    }

    protected synchronized void write(int par0, int par1, byte[] par2, int par3) {
        try {
            int var5 = this.getOffset(par0, par1);
            int var6 = var5 >> 8;
            int var7 = var5 & 0xFF;
            int var8 = (par3 + 5) / 4096 + 1;
            if (var8 >= 256) {
                return;
            }

            if (var6 != 0 && var7 == var8) {
                this.write(var6, par2, par3);
            } else {
                for (int var9 = 0; var9 < var7; var9++) {
                    this.sectorFree.set(var6 + var9, true);
                }

                int var15 = this.sectorFree.indexOf(true);
                int var10 = 0;
                if (var15 != -1) {
                    for (int var11 = var15; var11 < this.sectorFree.size(); var11++) {
                        if (var10 != 0) {
                            if (this.sectorFree.get(var11)) {
                                var10++;
                            } else {
                                var10 = 0;
                            }
                        } else if (this.sectorFree.get(var11)) {
                            var15 = var11;
                            var10 = 1;
                        }

                        if (var10 >= var8) {
                            break;
                        }
                    }
                }

                if (var10 >= var8) {
                    var6 = var15;
                    this.setOffset(par0, par1, var15 << 8 | var8);

                    for (int var17 = 0; var17 < var8; var17++) {
                        this.sectorFree.set(var6 + var17, false);
                    }

                    this.write(var6, par2, par3);
                } else {
                    this.dataFile.seek(this.dataFile.length());
                    var6 = this.sectorFree.size();

                    for (int var16 = 0; var16 < var8; var16++) {
                        this.dataFile.write(emptySector);
                        this.sectorFree.add(false);
                    }

                    this.sizeDelta += 4096 * var8;
                    this.write(var6, par2, par3);
                    this.setOffset(par0, par1, var6 << 8 | var8);
                }
            }

            this.setChunkTimestamp(par0, par1, (int)(MinecraftServer.getCurrentTimeMillis() / 1000L));
        } catch (IOException var12) {
            var12.printStackTrace();
        }
    }

    private void write(int par0, byte[] par1, int par2) throws IOException {
        this.dataFile.seek(par0 * 4096);
        this.dataFile.writeInt(par2 + 1);
        this.dataFile.writeByte(2);
        this.dataFile.write(par1, 0, par2);
    }

    private boolean outOfBounds(int par0, int par1) {
        return par0 < 0 || par0 >= 32 || par1 < 0 || par1 >= 32;
    }

    private int getOffset(int par0, int par1) {
        return this.offsets[par0 + par1 * 32];
    }

    public boolean isChunkSaved(int par0, int par1) {
        return this.getOffset(par0, par1) != 0;
    }

    private void setOffset(int par0, int par1, int par2) throws IOException {
        this.offsets[par0 + par1 * 32] = par2;
        this.dataFile.seek((par0 + par1 * 32) * 4);
        this.dataFile.writeInt(par2);
    }

    private void setChunkTimestamp(int par0, int par1, int par2) throws IOException {
        this.chunkTimestamps[par0 + par1 * 32] = par2;
        this.dataFile.seek(4096 + (par0 + par1 * 32) * 4);
        this.dataFile.writeInt(par2);
    }

    public void close() throws IOException {
        if (this.dataFile != null) {
            this.dataFile.close();
        }
    }

    class ChunkBuffer extends ByteArrayOutputStream {
        private int chunkX;
        private int chunkZ;

        public ChunkBuffer(int par1, int par2) {
            super(8096);
            this.chunkX = par1;
            this.chunkZ = par2;
        }

        @Override
        public void close() throws IOException {
            RegionFile.this.write(this.chunkX, this.chunkZ, this.buf, this.count);
        }
    }
}
