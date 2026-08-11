package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenLiquids extends WorldGenerator {
    private Block block;

    public WorldGenLiquids(Block par0) {
        this.block = par0;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        if (par0.getBlockState(par2.up()).getBlock() != Blocks.stone) {
            return false;
        }

        if (par0.getBlockState(par2.down()).getBlock() != Blocks.stone) {
            return false;
        }

        if (par0.getBlockState(par2).getBlock().getMaterial() != Material.air
            && par0.getBlockState(par2).getBlock() != Blocks.stone) {
            return false;
        }

        int var4 = 0;
        if (par0.getBlockState(par2.west()).getBlock() == Blocks.stone) {
            var4++;
        }

        if (par0.getBlockState(par2.east()).getBlock() == Blocks.stone) {
            var4++;
        }

        if (par0.getBlockState(par2.north()).getBlock() == Blocks.stone) {
            var4++;
        }

        if (par0.getBlockState(par2.south()).getBlock() == Blocks.stone) {
            var4++;
        }

        int var5 = 0;
        if (par0.isAirBlock(par2.west())) {
            var5++;
        }

        if (par0.isAirBlock(par2.east())) {
            var5++;
        }

        if (par0.isAirBlock(par2.north())) {
            var5++;
        }

        if (par0.isAirBlock(par2.south())) {
            var5++;
        }

        if (var4 == 3 && var5 == 1) {
            par0.setBlockState(par2, this.block.getDefaultState(), 2);
            par0.forceBlockUpdateTick(this.block, par2, par1);
        }

        return true;
    }
}
