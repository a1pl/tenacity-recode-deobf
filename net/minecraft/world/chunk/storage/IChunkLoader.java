package net.minecraft.world.chunk.storage;

import java.io.IOException;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;

public interface IChunkLoader {
    Chunk loadChunk(World par0, int par1, int par2) throws IOException;

    void saveChunk(World par0, Chunk par1) throws MinecraftException, IOException;

    void saveExtraChunkData(World par0, Chunk par1) throws IOException;

    void chunkTick();

    void saveExtraData();
}
