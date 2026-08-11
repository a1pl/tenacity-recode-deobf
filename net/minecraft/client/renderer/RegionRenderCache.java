package net.minecraft.client.renderer;

import java.util.ArrayDeque;
import java.util.Arrays;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3i;
import net.minecraft.world.ChunkCache;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.optifine.DynamicLights;

public class RegionRenderCache extends ChunkCache {
    private static final IBlockState DEFAULT_STATE = Blocks.air.getDefaultState();
    private final BlockPos position;
    private int[] combinedLights;
    private IBlockState[] blockStates;
    private static ArrayDeque<int[]> cacheLights = new ArrayDeque<>();
    private static ArrayDeque<IBlockState[]> cacheStates = new ArrayDeque<>();
    private static int maxCacheSize = Config.limit(Runtime.getRuntime().availableProcessors(), 1, 32);

    public RegionRenderCache(World par0, BlockPos par1, BlockPos par2, int par3) {
        super(par0, par1, par2, par3);
        this.position = par1.subtract(new Vec3i(par3, par3, par3));
        short var5 = 8000;
        this.combinedLights = allocateLights(8000);
        Arrays.fill(this.combinedLights, -1);
        this.blockStates = allocateStates(8000);
    }

    @Override
    public TileEntity getTileEntity(BlockPos par0) {
        int var2 = (par0.getX() >> 4) - this.chunkX;
        int var3 = (par0.getZ() >> 4) - this.chunkZ;
        return this.chunkArray[var2][var3].getTileEntity(par0, Chunk.EnumCreateEntityType.QUEUED);
    }

    @Override
    public int getCombinedLight(BlockPos par0, int par1) {
        int var3 = this.getPositionIndex(par0);
        int var4 = this.combinedLights[var3];
        if (var4 == -1) {
            var4 = super.getCombinedLight(par0, par1);
            if (Config.isDynamicLights() && !this.getBlockState(par0).getBlock().isOpaqueCube()) {
                var4 = DynamicLights.getCombinedLight(par0, var4);
            }

            this.combinedLights[var3] = var4;
        }

        return var4;
    }

    @Override
    public IBlockState getBlockState(BlockPos par0) {
        int var2 = this.getPositionIndex(par0);
        IBlockState var3 = this.blockStates[var2];
        if (var3 == null) {
            var3 = this.getBlockStateRaw(par0);
            this.blockStates[var2] = var3;
        }

        return var3;
    }

    private IBlockState getBlockStateRaw(BlockPos par0) {
        return super.getBlockState(par0);
    }

    private int getPositionIndex(BlockPos par0) {
        int var2 = par0.getX() - this.position.getX();
        int var3 = par0.getY() - this.position.getY();
        int var4 = par0.getZ() - this.position.getZ();
        return var2 * 400 + var4 * 20 + var3;
    }

    public void freeBuffers() {
        freeLights(this.combinedLights);
        freeStates(this.blockStates);
    }

    private static int[] allocateLights(int par0) {
        synchronized (cacheLights) {
            int[] var2 = cacheLights.pollLast();
            if (var2 == null || var2.length < par0) {
                var2 = new int[par0];
            }

            return var2;
        }
    }

    public static void freeLights(int[] par0) {
        synchronized (cacheLights) {
            if (cacheLights.size() < maxCacheSize) {
                cacheLights.add(par0);
            }
        }
    }

    private static IBlockState[] allocateStates(int par0) {
        synchronized (cacheStates) {
            IBlockState[] var2 = cacheStates.pollLast();
            if (var2 != null && var2.length >= par0) {
                Arrays.fill(var2, null);
            } else {
                var2 = new IBlockState[par0];
            }

            return var2;
        }
    }

    public static void freeStates(IBlockState[] par0) {
        synchronized (cacheStates) {
            if (cacheStates.size() < maxCacheSize) {
                cacheStates.add(par0);
            }
        }
    }
}
