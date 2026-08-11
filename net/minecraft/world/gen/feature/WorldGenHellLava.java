package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenHellLava extends WorldGenerator {
    private final Block field_150553_a;
    private final boolean field_94524_b;

    public WorldGenHellLava(Block par0, boolean par1) {
        this.field_150553_a = par0;
        this.field_94524_b = par1;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        if (par0.getBlockState(par2.up()).getBlock() != Blocks.netherrack) {
            return false;
        }

        if (par0.getBlockState(par2).getBlock().getMaterial() != Material.air
            && par0.getBlockState(par2).getBlock() != Blocks.netherrack) {
            return false;
        }

        int var4 = 0;
        if (par0.getBlockState(par2.west()).getBlock() == Blocks.netherrack) {
            var4++;
        }

        if (par0.getBlockState(par2.east()).getBlock() == Blocks.netherrack) {
            var4++;
        }

        if (par0.getBlockState(par2.north()).getBlock() == Blocks.netherrack) {
            var4++;
        }

        if (par0.getBlockState(par2.south()).getBlock() == Blocks.netherrack) {
            var4++;
        }

        if (par0.getBlockState(par2.down()).getBlock() == Blocks.netherrack) {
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

        if (par0.isAirBlock(par2.down())) {
            var5++;
        }

        if (!this.field_94524_b && var4 == 4 && var5 == 1 || var4 == 5) {
            par0.setBlockState(par2, this.field_150553_dev.tenacity.getDefaultState(), 2);
            par0.forceBlockUpdateTick(this.field_150553_a, par2, par1);
        }

        return true;
    }
}
