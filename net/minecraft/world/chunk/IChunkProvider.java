package net.minecraft.world.chunk;

import java.util.List;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public interface IChunkProvider {
    boolean chunkExists(int par0, int par1);

    Chunk provideChunk(int par0, int par1);

    Chunk provideChunk(BlockPos par0);

    void populate(IChunkProvider par0, int par1, int par2);

    boolean populateChunk(IChunkProvider par0, Chunk par1, int par2, int par3);

    boolean saveChunks(boolean par0, IProgressUpdate par1);

    boolean unloadQueuedChunks();

    boolean canSave();

    String makeString();

    List<BiomeGenBase.SpawnListEntry> getPossibleCreatures(EnumCreatureType par0, BlockPos par1);

    BlockPos getStrongholdGen(World par0, String par1, BlockPos par2);

    int getLoadedChunkCount();

    void recreateStructures(Chunk par0, int par1, int par2);

    void saveExtraData();
}
