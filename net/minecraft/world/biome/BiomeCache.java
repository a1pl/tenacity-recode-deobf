package net.minecraft.world.biome;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.LongHashMap;

public class BiomeCache {
    private final WorldChunkManager chunkManager;
    private long lastCleanupTime;
    private LongHashMap<BiomeCache.Block> cacheMap = new LongHashMap<>();
    private List<BiomeCache.Block> cache = Lists.newArrayList();

    public BiomeCache(WorldChunkManager par0) {
        this.chunkManager = par0;
    }

    public BiomeCache.Block getBiomeCacheBlock(int par0, int par1) {
        par0 >>= 4;
        par1 >>= 4;
        long var3 = par0 & 4294967295L | (par1 & 4294967295L) << 32;
        BiomeCache.Block var5 = this.cacheMap.getValueByKey(var3);
        if (var5 == null) {
            var5 = new BiomeCache.Block(par0, par1);
            this.cacheMap.add(var3, var5);
            this.cache.add(var5);
        }

        var5.lastAccessTime = MinecraftServer.getCurrentTimeMillis();
        return var5;
    }

    public BiomeGenBase func_180284_a(int par0, int par1, BiomeGenBase par2) {
        BiomeGenBase var4 = this.getBiomeCacheBlock(par0, par1).getBiomeGenAt(par0, par1);
        return var4 == null ? par2 : var4;
    }

    public void cleanupCache() {
        long var1 = MinecraftServer.getCurrentTimeMillis();
        long var3 = var1 - this.lastCleanupTime;
        if (var3 > 7500L || var3 < 0L) {
            this.lastCleanupTime = var1;

            for (int var5 = 0; var5 < this.cache.size(); var5++) {
                BiomeCache.Block var6 = this.cache.get(var5);
                long var7 = var1 - var6.lastAccessTime;
                if (var7 > 30000L || var7 < 0L) {
                    this.cache.remove(var5--);
                    long var9 = var6.xPosition & 4294967295L | (var6.zPosition & 4294967295L) << 32;
                    this.cacheMap.remove(var9);
                }
            }
        }
    }

    public BiomeGenBase[] getCachedBiomes(int par0, int par1) {
        return this.getBiomeCacheBlock(par0, par1).biomes;
    }

    public class Block {
        public float[] rainfallValues = new float[256];
        public BiomeGenBase[] biomes = new BiomeGenBase[256];
        public int xPosition;
        public int zPosition;
        public long lastAccessTime;

        public Block(int par1, int par2) {
            this.xPosition = par1;
            this.zPosition = par2;
            BiomeCache.this.chunkManager.getRainfall(this.rainfallValues, par1 << 4, par2 << 4, 16, 16);
            BiomeCache.this.chunkManager.getBiomeGenAt(this.biomes, par1 << 4, par2 << 4, 16, 16, false);
        }

        public BiomeGenBase getBiomeGenAt(int par0, int par1) {
            return this.biomes[par0 & 15 | (par1 & 15) << 4];
        }
    }
}
