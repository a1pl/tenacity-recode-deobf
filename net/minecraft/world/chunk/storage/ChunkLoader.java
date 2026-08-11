package net.minecraft.world.chunk.storage;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.BlockPos;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.chunk.NibbleArray;

public class ChunkLoader {
    public static ChunkLoader.AnvilConverterData load(NBTTagCompound par0) {
        int var1 = par0.getInteger("xPos");
        int var2 = par0.getInteger("zPos");
        ChunkLoader.AnvilConverterData var3 = new ChunkLoader.AnvilConverterData(var1, var2);
        var3.blocks = par0.getByteArray("Blocks");
        var3.data = new NibbleArrayReader(par0.getByteArray("Data"), 7);
        var3.skyLight = new NibbleArrayReader(par0.getByteArray("SkyLight"), 7);
        var3.blockLight = new NibbleArrayReader(par0.getByteArray("BlockLight"), 7);
        var3.heightmap = par0.getByteArray("HeightMap");
        var3.terrainPopulated = par0.getBoolean("TerrainPopulated");
        var3.entities = par0.getTagList("Entities", 10);
        var3.tileEntities = par0.getTagList("TileEntities", 10);
        var3.tileTicks = par0.getTagList("TileTicks", 10);

        try {
            var3.lastUpdated = par0.getLong("LastUpdate");
        } catch (ClassCastException var5) {
            var3.lastUpdated = par0.getInteger("LastUpdate");
        }

        return var3;
    }

    public static void convertToAnvilFormat(
        ChunkLoader.AnvilConverterData par0, NBTTagCompound par1, WorldChunkManager par2
    ) {
        par1.setInteger("xPos", par0.x);
        par1.setInteger("zPos", par0.z);
        par1.setLong("LastUpdate", par0.lastUpdated);
        int[] var3 = new int[par0.heightmap.length];

        for (int var4 = 0; var4 < par0.heightmap.length; var4++) {
            var3[var4] = par0.heightmap[var4];
        }

        par1.setIntArray("HeightMap", var3);
        par1.setBoolean("TerrainPopulated", par0.terrainPopulated);
        NBTTagList var16 = new NBTTagList();

        for (int var5 = 0; var5 < 8; var5++) {
            boolean var6 = true;

            for (int var7 = 0; var7 < 16 && var6; var7++) {
                for (int var8 = 0; var8 < 16 && var6; var8++) {
                    for (int var9 = 0; var9 < 16; var9++) {
                        int var10 = var7 << 11 | var9 << 7 | var8 + (var5 << 4);
                        byte var11 = par0.blocks[var10];
                        if (var11 != 0) {
                            var6 = false;
                            break;
                        }
                    }
                }
            }

            if (!var6) {
                byte[] var19 = new byte[4096];
                NibbleArray var21 = new NibbleArray();
                NibbleArray var23 = new NibbleArray();
                NibbleArray var24 = new NibbleArray();

                for (int var25 = 0; var25 < 16; var25++) {
                    for (int var12 = 0; var12 < 16; var12++) {
                        for (int var13 = 0; var13 < 16; var13++) {
                            int var14 = var25 << 11 | var13 << 7 | var12 + (var5 << 4);
                            byte var15 = par0.blocks[var14];
                            var19[var12 << 8 | var13 << 4 | var25] = (byte)(var15 & 0xFF);
                            var21.set(var25, var12, var13, par0.data.get(var25, var12 + (var5 << 4), var13));
                            var23.set(var25, var12, var13, par0.skyLight.get(var25, var12 + (var5 << 4), var13));
                            var24.set(var25, var12, var13, par0.blockLight.get(var25, var12 + (var5 << 4), var13));
                        }
                    }
                }

                NBTTagCompound var26 = new NBTTagCompound();
                var26.setByte("Y", (byte)(var5 & 0xFF));
                var26.setByteArray("Blocks", var19);
                var26.setByteArray("Data", var21.getData());
                var26.setByteArray("SkyLight", var23.getData());
                var26.setByteArray("BlockLight", var24.getData());
                var16.appendTag(var26);
            }
        }

        par1.setTag("Sections", var16);
        byte[] var17 = new byte[256];
        BlockPos.MutableBlockPos var18 = new BlockPos.MutableBlockPos();

        for (int var20 = 0; var20 < 16; var20++) {
            for (int var22 = 0; var22 < 16; var22++) {
                var18.set(par0.x << 4 | var20, 0, par0.z << 4 | var22);
                var17[var22 << 4 | var20] = (byte)(
                    par2.getBiomeGenerator(var18, BiomeGenBase.field_180279_ad).biomeID & 0xFF
                );
            }
        }

        par1.setByteArray("Biomes", var17);
        par1.setTag("Entities", par0.entities);
        par1.setTag("TileEntities", par0.tileEntities);
        if (par0.tileTicks != null) {
            par1.setTag("TileTicks", par0.tileTicks);
        }
    }

    public static class AnvilConverterData {
        public long lastUpdated;
        public boolean terrainPopulated;
        public byte[] heightmap;
        public NibbleArrayReader blockLight;
        public NibbleArrayReader skyLight;
        public NibbleArrayReader data;
        public byte[] blocks;
        public NBTTagList entities;
        public NBTTagList tileEntities;
        public NBTTagList tileTicks;
        public final int x;
        public final int z;

        public AnvilConverterData(int par0, int par1) {
            this.x = par0;
            this.z = par1;
        }
    }
}
