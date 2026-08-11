package net.minecraft.world;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;

public class ChunkCache implements IBlockAccess {
    protected int chunkX;
    protected int chunkZ;
    protected Chunk[][] chunkArray;
    protected boolean hasExtendedLevels;
    protected World worldObj;

    public ChunkCache(World par0, BlockPos par1, BlockPos par2, int par3) {
        this.worldObj = par0;
        this.chunkX = par1.getX() - par3 >> 4;
        this.chunkZ = par1.getZ() - par3 >> 4;
        int var5 = par2.getX() + par3 >> 4;
        int var6 = par2.getZ() + par3 >> 4;
        this.chunkArray = new Chunk[var5 - this.chunkX + 1][var6 - this.chunkZ + 1];
        this.hasExtendedLevels = true;

        for (int var7 = this.chunkX; var7 <= var5; var7++) {
            for (int var8 = this.chunkZ; var8 <= var6; var8++) {
                this.chunkArray[var7 - this.chunkX][var8 - this.chunkZ] = par0.getChunkFromChunkCoords(var7, var8);
            }
        }

        for (int var10 = par1.getX() >> 4; var10 <= par2.getX() >> 4; var10++) {
            for (int var11 = par1.getZ() >> 4; var11 <= par2.getZ() >> 4; var11++) {
                Chunk var9 = this.chunkArray[var10 - this.chunkX][var11 - this.chunkZ];
                if (var9 != null && !var9.getAreLevelsEmpty(par1.getY(), par2.getY())) {
                    this.hasExtendedLevels = false;
                }
            }
        }
    }

    @Override
    public boolean extendedLevelsInChunkCache() {
        return this.hasExtendedLevels;
    }

    @Override
    public TileEntity getTileEntity(BlockPos par0) {
        int var2 = (par0.getX() >> 4) - this.chunkX;
        int var3 = (par0.getZ() >> 4) - this.chunkZ;
        return this.chunkArray[var2][var3].getTileEntity(par0, Chunk.EnumCreateEntityType.IMMEDIATE);
    }

    @Override
    public int getCombinedLight(BlockPos par0, int par1) {
        int var3 = this.getLightForExt(EnumSkyBlock.SKY, par0);
        int var4 = this.getLightForExt(EnumSkyBlock.BLOCK, par0);
        if (var4 < par1) {
            var4 = par1;
        }

        return var3 << 20 | var4 << 4;
    }

    @Override
    public IBlockState getBlockState(BlockPos par0) {
        if (par0.getY() >= 0 && par0.getY() < 256) {
            int var2 = (par0.getX() >> 4) - this.chunkX;
            int var3 = (par0.getZ() >> 4) - this.chunkZ;
            if (var2 >= 0 && var2 < this.chunkArray.length && var3 >= 0 && var3 < this.chunkArray[var2].length) {
                Chunk var4 = this.chunkArray[var2][var3];
                if (var4 != null) {
                    return var4.getBlockState(par0);
                }
            }
        }

        return Blocks.air.getDefaultState();
    }

    @Override
    public BiomeGenBase getBiomeGenForCoords(BlockPos par0) {
        return this.worldObj.getBiomeGenForCoords(par0);
    }

    private int getLightForExt(EnumSkyBlock par0, BlockPos par1) {
        if (par0 == EnumSkyBlock.SKY && this.worldObj.provider.getHasNoSky()) {
            return 0;
        }

        if (par1.getY() >= 0 && par1.getY() < 256) {
            if (this.getBlockState(par1).getBlock().getUseNeighborBrightness()) {
                int var9 = 0;

                for (EnumFacing var7 : EnumFacing.values()) {
                    int var8 = this.getLightFor(par0, par1.offset(var7));
                    if (var8 > var9) {
                        var9 = var8;
                    }

                    if (var9 >= 15) {
                        return var9;
                    }
                }

                return var9;
            } else {
                int var3 = (par1.getX() >> 4) - this.chunkX;
                int var4 = (par1.getZ() >> 4) - this.chunkZ;
                return this.chunkArray[var3][var4].getLightFor(par0, par1);
            }
        } else {
            return par0.defaultLightValue;
        }
    }

    @Override
    public boolean isAirBlock(BlockPos par0) {
        return this.getBlockState(par0).getBlock().getMaterial() == Material.air;
    }

    public int getLightFor(EnumSkyBlock par0, BlockPos par1) {
        if (par1.getY() >= 0 && par1.getY() < 256) {
            int var3 = (par1.getX() >> 4) - this.chunkX;
            int var4 = (par1.getZ() >> 4) - this.chunkZ;
            return this.chunkArray[var3][var4].getLightFor(par0, par1);
        } else {
            return par0.defaultLightValue;
        }
    }

    @Override
    public int getStrongPower(BlockPos par0, EnumFacing par1) {
        IBlockState var3 = this.getBlockState(par0);
        return var3.getBlock().getStrongPower(this, par0, var3, par1);
    }

    @Override
    public WorldType getWorldType() {
        return this.worldObj.getWorldType();
    }
}
