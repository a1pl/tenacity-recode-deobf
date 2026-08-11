package net.optifine.override;

import java.util.Arrays;
import net.minecraft.block.state.IBlockState;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.ChunkCache;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.DynamicLights;
import net.optifine.util.ArrayCache;

public class ChunkCacheOF implements IBlockAccess {
    private final ChunkCache chunkCache;
    private final int posX;
    private final int posY;
    private final int posZ;
    private final int sizeX;
    private final int sizeY;
    private final int sizeZ;
    private final int sizeXY;
    private int[] combinedLights;
    private IBlockState[] blockStates;
    private final int arraySize;
    private final boolean dynamicLights = Config.isDynamicLights();
    private static final ArrayCache cacheCombinedLights = new ArrayCache(int.class, 16);
    private static final ArrayCache cacheBlockStates = new ArrayCache(IBlockState.class, 16);

    public ChunkCacheOF(ChunkCache par0, BlockPos par1, BlockPos par2, int par3) {
        this.chunkCache = par0;
        int var5 = par1.getX() - par3 >> 4;
        int var6 = par1.getY() - par3 >> 4;
        int var7 = par1.getZ() - par3 >> 4;
        int var8 = par2.getX() + par3 >> 4;
        int var9 = par2.getY() + par3 >> 4;
        int var10 = par2.getZ() + par3 >> 4;
        this.sizeX = var8 - var5 + 1 << 4;
        this.sizeY = var9 - var6 + 1 << 4;
        this.sizeZ = var10 - var7 + 1 << 4;
        this.sizeXY = this.sizeX * this.sizeY;
        this.arraySize = this.sizeX * this.sizeY * this.sizeZ;
        this.posX = var5 << 4;
        this.posY = var6 << 4;
        this.posZ = var7 << 4;
    }

    private int getPositionIndex(BlockPos par0) {
        int var2 = par0.getX() - this.posX;
        if (var2 >= 0 && var2 < this.sizeX) {
            int var3 = par0.getY() - this.posY;
            if (var3 >= 0 && var3 < this.sizeY) {
                int var4 = par0.getZ() - this.posZ;
                return var4 >= 0 && var4 < this.sizeZ ? var4 * this.sizeXY + var3 * this.sizeX + var2 : -1;
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    @Override
    public int getCombinedLight(BlockPos par0, int par1) {
        int var3 = this.getPositionIndex(par0);
        if (var3 >= 0 && var3 < this.arraySize && this.combinedLights != null) {
            int var4 = this.combinedLights[var3];
            if (var4 == -1) {
                var4 = this.getCombinedLightRaw(par0, par1);
                this.combinedLights[var3] = var4;
            }

            return var4;
        } else {
            return this.getCombinedLightRaw(par0, par1);
        }
    }

    private int getCombinedLightRaw(BlockPos par0, int par1) {
        int var3 = this.chunkCache.getCombinedLight(par0, par1);
        if (this.dynamicLights && !this.getBlockState(par0).getBlock().isOpaqueCube()) {
            var3 = DynamicLights.getCombinedLight(par0, var3);
        }

        return var3;
    }

    @Override
    public IBlockState getBlockState(BlockPos par0) {
        int var2 = this.getPositionIndex(par0);
        if (var2 >= 0 && var2 < this.arraySize && this.blockStates != null) {
            IBlockState var3 = this.blockStates[var2];
            if (var3 == null) {
                var3 = this.chunkCache.getBlockState(par0);
                this.blockStates[var2] = var3;
            }

            return var3;
        } else {
            return this.chunkCache.getBlockState(par0);
        }
    }

    public void renderStart() {
        if (this.combinedLights == null) {
            this.combinedLights = (int[])cacheCombinedLights.allocate(this.arraySize);
        }

        Arrays.fill(this.combinedLights, -1);
        if (this.blockStates == null) {
            this.blockStates = (IBlockState[])cacheBlockStates.allocate(this.arraySize);
        }

        Arrays.fill(this.blockStates, null);
    }

    public void renderFinish() {
        cacheCombinedLights.free(this.combinedLights);
        this.combinedLights = null;
        cacheBlockStates.free(this.blockStates);
        this.blockStates = null;
    }

    @Override
    public boolean extendedLevelsInChunkCache() {
        return this.chunkCache.extendedLevelsInChunkCache();
    }

    @Override
    public BiomeGenBase getBiomeGenForCoords(BlockPos par0) {
        return this.chunkCache.getBiomeGenForCoords(par0);
    }

    @Override
    public int getStrongPower(BlockPos par0, EnumFacing par1) {
        return this.chunkCache.getStrongPower(par0, par1);
    }

    @Override
    public TileEntity getTileEntity(BlockPos par0) {
        return this.chunkCache.getTileEntity(par0);
    }

    @Override
    public WorldType getWorldType() {
        return this.chunkCache.getWorldType();
    }

    @Override
    public boolean isAirBlock(BlockPos par0) {
        return this.chunkCache.isAirBlock(par0);
    }
}
