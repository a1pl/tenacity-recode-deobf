package net.minecraft.world.chunk.storage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.NextTickListEntry;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.storage.IThreadedFileIO;
import net.minecraft.world.storage.ThreadedFileIOBase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AnvilChunkLoader implements IChunkLoader, IThreadedFileIO {
    private static final Logger logger = LogManager.getLogger();
    private Map<ChunkCoordIntPair, NBTTagCompound> chunksToRemove = new ConcurrentHashMap<>();
    private Set<ChunkCoordIntPair> pendingAnvilChunksCoordinates = Collections.newSetFromMap(new ConcurrentHashMap<>());
    private final File chunkSaveLocation;
    private boolean field_183014_e = false;

    public AnvilChunkLoader(File par0) {
        this.chunkSaveLocation = par0;
    }

    @Override
    public Chunk loadChunk(World par0, int par1, int par2) throws IOException {
        ChunkCoordIntPair var4 = new ChunkCoordIntPair(par1, par2);
        NBTTagCompound var5 = this.chunksToRemove.get(var4);
        if (var5 == null) {
            DataInputStream var6 = RegionFileCache.getChunkInputStream(this.chunkSaveLocation, par1, par2);
            if (var6 == null) {
                return null;
            }

            try {
                var5 = CompressedStreamTools.read(var6);
            } finally {
                var6.close();
            }
        }

        return this.checkedReadChunkFromNBT(par0, par1, par2, var5);
    }

    protected Chunk checkedReadChunkFromNBT(World par0, int par1, int par2, NBTTagCompound par3) {
        if (!par3.hasKey("Level", 10)) {
            logger.error("Chunk file at " + par1 + "," + par2 + " is missing level data, skipping");
            return null;
        }

        NBTTagCompound var5 = par3.getCompoundTag("Level");
        if (!var5.hasKey("Sections", 9)) {
            logger.error("Chunk file at " + par1 + "," + par2 + " is missing block data, skipping");
            return null;
        }

        Chunk var6 = this.readChunkFromNBT(par0, var5);
        if (!var6.isAtLocation(par1, par2)) {
            logger.error(
                "Chunk file at "
                    + par1
                    + ","
                    + par2
                    + " is in the wrong location; relocating. (Expected "
                    + par1
                    + ", "
                    + par2
                    + ", got "
                    + var6.xPosition
                    + ", "
                    + var6.zPosition
                    + ")"
            );
            var5.setInteger("xPos", par1);
            var5.setInteger("zPos", par2);
            var6 = this.readChunkFromNBT(par0, var5);
        }

        return var6;
    }

    @Override
    public void saveChunk(World par0, Chunk par1) throws MinecraftException, IOException {
        par0.checkSessionLock();

        try {
            NBTTagCompound var3 = new NBTTagCompound();
            NBTTagCompound var4 = new NBTTagCompound();
            var3.setTag("Level", var4);
            this.writeChunkToNBT(par1, par0, var4);
            this.addChunkToPending(par1.getChunkCoordIntPair(), var3);
        } catch (Exception var5) {
            logger.error("Failed to save chunk", var5);
        }
    }

    protected void addChunkToPending(ChunkCoordIntPair par0, NBTTagCompound par1) {
        if (!this.pendingAnvilChunksCoordinates.contains(par0)) {
            this.chunksToRemove.put(par0, par1);
        }

        ThreadedFileIOBase.getThreadedIOInstance().queueIO(this);
    }

    @Override
    public boolean writeNextIO() {
        if (this.chunksToRemove.isEmpty()) {
            if (this.field_183014_e) {
                logger.info(
                    "ThreadedAnvilChunkStorage ({}): All chunks are saved",
                    new Object[]{this.chunkSaveLocation.getName()}
                );
            }

            return false;
        } else {
            ChunkCoordIntPair var1 = this.chunksToRemove.keySet().iterator().next();

            boolean var2;
            try {
                this.pendingAnvilChunksCoordinates.add(var1);
                NBTTagCompound var3 = this.chunksToRemove.remove(var1);
                if (var3 != null) {
                    try {
                        this.func_183013_b(var1, var3);
                    } catch (Exception var8) {
                        logger.error("Failed to save chunk", var8);
                    }
                }

                var2 = true;
            } finally {
                this.pendingAnvilChunksCoordinates.remove(var1);
            }

            return var2;
        }
    }

    private void func_183013_b(ChunkCoordIntPair par0, NBTTagCompound par1) throws IOException {
        DataOutputStream var3 = RegionFileCache.getChunkOutputStream(
            this.chunkSaveLocation, par0.chunkXPos, par0.chunkZPos
        );

        try {
            CompressedStreamTools.write(par1, var3);
        } finally {
            var3.close();
        }
    }

    @Override
    public void saveExtraChunkData(World par0, Chunk par1) throws IOException {
    }

    @Override
    public void chunkTick() {
    }

    @Override
    public void saveExtraData() {
        try {
            this.field_183014_e = true;

            while (this.writeNextIO()) {
            }
        } finally {
            this.field_183014_e = false;
        }
    }

    private void writeChunkToNBT(Chunk par0, World par1, NBTTagCompound par2) {
        par2.setByte("V", (byte)1);
        par2.setInteger("xPos", par0.xPosition);
        par2.setInteger("zPos", par0.zPosition);
        par2.setLong("LastUpdate", par1.getTotalWorldTime());
        par2.setIntArray("HeightMap", par0.getHeightMap());
        par2.setBoolean("TerrainPopulated", par0.isTerrainPopulated());
        par2.setBoolean("LightPopulated", par0.isLightPopulated());
        par2.setLong("InhabitedTime", par0.getInhabitedTime());
        ExtendedBlockStorage[] var4 = par0.getBlockStorageArray();
        NBTTagList var5 = new NBTTagList();
        boolean var6 = !par1.provider.getHasNoSky();

        for (ExtendedBlockStorage var10 : var4) {
            if (var10 != null) {
                NBTTagCompound var11 = new NBTTagCompound();
                var11.setByte("Y", (byte)(var10.getYLocation() >> 4 & 0xFF));
                byte[] var12 = new byte[var10.getData().length];
                NibbleArray var13 = new NibbleArray();
                NibbleArray var14 = null;

                for (int var15 = 0; var15 < var10.getData().length; var15++) {
                    char var16 = var10.getData()[var15];
                    int var17 = var15 & 15;
                    int var18 = var15 >> 8 & 15;
                    int var19 = var15 >> 4 & 15;
                    if (var16 >> '\f' != 0) {
                        if (var14 == null) {
                            var14 = new NibbleArray();
                        }

                        var14.set(var17, var18, var19, var16 >> '\f');
                    }

                    var12[var15] = (byte)(var16 >> 4 & 0xFF);
                    var13.set(var17, var18, var19, var16 & 15);
                }

                var11.setByteArray("Blocks", var12);
                var11.setByteArray("Data", var13.getData());
                if (var14 != null) {
                    var11.setByteArray("Add", var14.getData());
                }

                var11.setByteArray("BlockLight", var10.getBlocklightArray().getData());
                if (var6) {
                    var11.setByteArray("SkyLight", var10.getSkylightArray().getData());
                } else {
                    var11.setByteArray("SkyLight", new byte[var10.getBlocklightArray().getData().length]);
                }

                var5.appendTag(var11);
            }
        }

        par2.setTag("Sections", var5);
        par2.setByteArray("Biomes", par0.getBiomeArray());
        par0.setHasEntities(false);
        NBTTagList var20 = new NBTTagList();

        for (int var21 = 0; var21 < par0.getEntityLists().length; var21++) {
            for (Entity var26 : par0.getEntityLists()[var21]) {
                NBTTagCompound var29 = new NBTTagCompound();
                if (var26.writeToNBTOptional(var29)) {
                    par0.setHasEntities(true);
                    var20.appendTag(var29);
                }
            }
        }

        par2.setTag("Entities", var20);
        NBTTagList var22 = new NBTTagList();

        for (TileEntity var27 : par0.getTileEntityMap().values()) {
            NBTTagCompound var30 = new NBTTagCompound();
            var27.writeToNBT(var30);
            var22.appendTag(var30);
        }

        par2.setTag("TileEntities", var22);
        List var25 = par1.getPendingBlockUpdates(par0, false);
        if (var25 != null) {
            long var28 = par1.getTotalWorldTime();
            NBTTagList var31 = new NBTTagList();

            for (NextTickListEntry var33 : var25) {
                NBTTagCompound var34 = new NBTTagCompound();
                ResourceLocation var35 = Block.blockRegistry.getNameForObject(var33.getBlock());
                var34.setString("i", var35 == null ? "" : var35.toString());
                var34.setInteger("x", var33.position.getX());
                var34.setInteger("y", var33.position.getY());
                var34.setInteger("z", var33.position.getZ());
                var34.setInteger("t", (int)(var33.scheduledTime - var28));
                var34.setInteger("p", var33.priority);
                var31.appendTag(var34);
            }

            par2.setTag("TileTicks", var31);
        }
    }

    private Chunk readChunkFromNBT(World par0, NBTTagCompound par1) {
        int var3 = par1.getInteger("xPos");
        int var4 = par1.getInteger("zPos");
        Chunk var5 = new Chunk(par0, var3, var4);
        var5.setHeightMap(par1.getIntArray("HeightMap"));
        var5.setTerrainPopulated(par1.getBoolean("TerrainPopulated"));
        var5.setLightPopulated(par1.getBoolean("LightPopulated"));
        var5.setInhabitedTime(par1.getLong("InhabitedTime"));
        NBTTagList var6 = par1.getTagList("Sections", 10);
        byte var7 = 16;
        ExtendedBlockStorage[] var8 = new ExtendedBlockStorage[var7];
        boolean var9 = !par0.provider.getHasNoSky();

        for (int var10 = 0; var10 < var6.tagCount(); var10++) {
            NBTTagCompound var11 = var6.getCompoundTagAt(var10);
            byte var12 = var11.getByte("Y");
            ExtendedBlockStorage var13 = new ExtendedBlockStorage(var12 << 4, var9);
            byte[] var14 = var11.getByteArray("Blocks");
            NibbleArray var15 = new NibbleArray(var11.getByteArray("Data"));
            NibbleArray var16 = var11.hasKey("Add", 7) ? new NibbleArray(var11.getByteArray("Add")) : null;
            char[] var17 = new char[var14.length];

            for (int var18 = 0; var18 < var17.length; var18++) {
                int var19 = var18 & 15;
                int var20 = var18 >> 8 & 15;
                int var21 = var18 >> 4 & 15;
                int var22 = var16 != null ? var16.get(var19, var20, var21) : 0;
                var17[var18] = (char)(var22 << 12 | (var14[var18] & 255) << 4 | var15.get(var19, var20, var21));
            }

            var13.setData(var17);
            var13.setBlocklightArray(new NibbleArray(var11.getByteArray("BlockLight")));
            if (var9) {
                var13.setSkylightArray(new NibbleArray(var11.getByteArray("SkyLight")));
            }

            var13.removeInvalidBlocks();
            var8[var12] = var13;
        }

        var5.setStorageArrays(var8);
        if (par1.hasKey("Biomes", 7)) {
            var5.setBiomeArray(par1.getByteArray("Biomes"));
        }

        NBTTagList var23 = par1.getTagList("Entities", 10);
        if (var23 != null) {
            for (int var24 = 0; var24 < var23.tagCount(); var24++) {
                NBTTagCompound var26 = var23.getCompoundTagAt(var24);
                Entity var29 = EntityList.createEntityFromNBT(var26, par0);
                var5.setHasEntities(true);
                if (var29 != null) {
                    var5.addEntity(var29);
                    Entity var32 = var29;

                    for (NBTTagCompound var35 = var26;
                        var35.hasKey("Riding", 10);
                        var35 = var35.getCompoundTag("Riding")
                    ) {
                        Entity var37 = EntityList.createEntityFromNBT(var35.getCompoundTag("Riding"), par0);
                        if (var37 != null) {
                            var5.addEntity(var37);
                            var32.mountEntity(var37);
                        }

                        var32 = var37;
                    }
                }
            }
        }

        NBTTagList var25 = par1.getTagList("TileEntities", 10);
        if (var25 != null) {
            for (int var27 = 0; var27 < var25.tagCount(); var27++) {
                NBTTagCompound var30 = var25.getCompoundTagAt(var27);
                TileEntity var33 = TileEntity.createAndLoadEntity(var30);
                if (var33 != null) {
                    var5.addTileEntity(var33);
                }
            }
        }

        if (par1.hasKey("TileTicks", 9)) {
            NBTTagList var28 = par1.getTagList("TileTicks", 10);
            if (var28 != null) {
                for (int var31 = 0; var31 < var28.tagCount(); var31++) {
                    NBTTagCompound var34 = var28.getCompoundTagAt(var31);
                    Block var36;
                    if (var34.hasKey("i", 8)) {
                        var36 = Block.getBlockFromName(var34.getString("i"));
                    } else {
                        var36 = Block.getBlockById(var34.getInteger("i"));
                    }

                    par0.scheduleBlockUpdate(
                        new BlockPos(var34.getInteger("x"), var34.getInteger("y"), var34.getInteger("z")),
                        var36,
                        var34.getInteger("t"),
                        var34.getInteger("p")
                    );
                }
            }
        }

        return var5;
    }
}
