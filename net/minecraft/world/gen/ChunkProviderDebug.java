package net.minecraft.world.gen;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.IChunkProvider;

public class ChunkProviderDebug implements IChunkProvider {
    private static final List<IBlockState> field_177464_a = Lists.newArrayList();
    private static final int field_177462_b;
    private static final int field_181039_c;
    private final World world;

    public ChunkProviderDebug(World par0) {
        this.world = par0;
    }

    @Override
    public Chunk provideChunk(int par0, int par1) {
        ChunkPrimer var3 = new ChunkPrimer();

        for (int var4 = 0; var4 < 16; var4++) {
            for (int var5 = 0; var5 < 16; var5++) {
                int var6 = par0 * 16 + var4;
                int var7 = par1 * 16 + var5;
                var3.setBlockState(var4, 60, var5, Blocks.barrier.getDefaultState());
                IBlockState var8 = func_177461_b(var6, var7);
                if (var8 != null) {
                    var3.setBlockState(var4, 70, var5, var8);
                }
            }
        }

        Chunk var9 = new Chunk(this.world, var3, par0, par1);
        var9.generateSkylightMap();
        BiomeGenBase[] var10 = this.world
            .getWorldChunkManager()
            .loadBlockGeneratorData((BiomeGenBase[])null, par0 * 16, par1 * 16, 16, 16);
        byte[] var11 = var9.getBiomeArray();

        for (int var12 = 0; var12 < var11.length; var12++) {
            var11[var12] = (byte)var10[var12].biomeID;
        }

        var9.generateSkylightMap();
        return var9;
    }

    public static IBlockState func_177461_b(int par0, int par1) {
        IBlockState var2 = null;
        if (par0 > 0 && par1 > 0 && par0 % 2 != 0 && par1 % 2 != 0) {
            par0 /= 2;
            par1 /= 2;
            if (par0 <= field_177462_b && par1 <= field_181039_c) {
                int var3 = MathHelper.abs_int(par0 * field_177462_b + par1);
                if (var3 < field_177464_dev.tenacity.size()) {
                    var2 = field_177464_dev.tenacity.get(var3);
                }
            }
        }

        return var2;
    }

    @Override
    public boolean chunkExists(int par0, int par1) {
        return true;
    }

    @Override
    public void populate(IChunkProvider par0, int par1, int par2) {
    }

    @Override
    public boolean populateChunk(IChunkProvider par0, Chunk par1, int par2, int par3) {
        return false;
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
        return false;
    }

    @Override
    public boolean canSave() {
        return true;
    }

    @Override
    public String makeString() {
        return "DebugLevelSource";
    }

    @Override
    public List<BiomeGenBase.SpawnListEntry> getPossibleCreatures(EnumCreatureType par0, BlockPos par1) {
        BiomeGenBase var3 = this.world.getBiomeGenForCoords(par1);
        return var3.getSpawnableList(par0);
    }

    @Override
    public BlockPos getStrongholdGen(World par0, String par1, BlockPos par2) {
        return null;
    }

    @Override
    public int getLoadedChunkCount() {
        return 0;
    }

    @Override
    public void recreateStructures(Chunk par0, int par1, int par2) {
    }

    @Override
    public Chunk provideChunk(BlockPos par0) {
        return this.provideChunk(par0.getX() >> 4, par0.getZ() >> 4);
    }

    static {
        for (Block var1 : Block.blockRegistry) {
            field_177464_dev.tenacity.addAll(var1.getBlockState().getValidStates());
        }

        field_177462_b = MathHelper.ceiling_float_int(MathHelper.sqrt_float(field_177464_dev.tenacity.size()));
        field_181039_c = MathHelper.ceiling_float_int((float)field_177464_dev.tenacity.size() / field_177462_b);
    }
}
