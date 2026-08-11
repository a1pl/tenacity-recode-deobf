package net.minecraft.client.multiplayer;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.LongHashMap;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.EmptyChunk;
import net.minecraft.world.chunk.IChunkProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ChunkProviderClient implements IChunkProvider {
    private static final Logger logger = LogManager.getLogger();
    private Chunk blankChunk;
    private LongHashMap<Chunk> chunkMapping = new LongHashMap<>();
    private List<Chunk> chunkListing = Lists.newArrayList();
    private World worldObj;

    public ChunkProviderClient(World par0) {
        this.blankChunk = new EmptyChunk(par0, 0, 0);
        this.worldObj = par0;
    }

    @Override
    public boolean chunkExists(int par0, int par1) {
        return true;
    }

    public void unloadChunk(int par0, int par1) {
        Chunk var3 = this.provideChunk(par0, par1);
        if (!var3.isEmpty()) {
            var3.onChunkUnload();
        }

        this.chunkMapping.remove(ChunkCoordIntPair.chunkXZ2Int(par0, par1));
        this.chunkListing.remove(var3);
    }

    public Chunk loadChunk(int par0, int par1) {
        Chunk var3 = new Chunk(this.worldObj, par0, par1);
        this.chunkMapping.add(ChunkCoordIntPair.chunkXZ2Int(par0, par1), var3);
        this.chunkListing.add(var3);
        var3.setChunkLoaded(true);
        return var3;
    }

    @Override
    public Chunk provideChunk(int par0, int par1) {
        Chunk var3 = this.chunkMapping.getValueByKey(ChunkCoordIntPair.chunkXZ2Int(par0, par1));
        return var3 == null ? this.blankChunk : var3;
    }

    @Override
    public boolean saveChunks(boolean par0, IProgressUpdate par1) {
        return true;
    }

    @Override
    public void saveExtraData() {
    }

    @Override
    public boolean unloadQueuedChunks() {
        long var1 = System.currentTimeMillis();

        for (Chunk var4 : this.chunkListing) {
            var4.func_150804_b(System.currentTimeMillis() - var1 > 5L);
        }

        if (System.currentTimeMillis() - var1 > 100L) {
            logger.info("Warning: Clientside chunk ticking took {} ms", new Object[]{System.currentTimeMillis() - var1});
        }

        return false;
    }

    @Override
    public boolean canSave() {
        return false;
    }

    @Override
    public void populate(IChunkProvider par0, int par1, int par2) {
    }

    @Override
    public boolean populateChunk(IChunkProvider par0, Chunk par1, int par2, int par3) {
        return false;
    }

    @Override
    public String makeString() {
        return "MultiplayerChunkCache: " + this.chunkMapping.getNumHashElements() + ", " + this.chunkListing.size();
    }

    @Override
    public List<BiomeGenBase.SpawnListEntry> getPossibleCreatures(EnumCreatureType par0, BlockPos par1) {
        return null;
    }

    @Override
    public BlockPos getStrongholdGen(World par0, String par1, BlockPos par2) {
        return null;
    }

    @Override
    public int getLoadedChunkCount() {
        return this.chunkListing.size();
    }

    @Override
    public void recreateStructures(Chunk par0, int par1, int par2) {
    }

    @Override
    public Chunk provideChunk(BlockPos par0) {
        return this.provideChunk(par0.getX() >> 4, par0.getZ() >> 4);
    }
}
