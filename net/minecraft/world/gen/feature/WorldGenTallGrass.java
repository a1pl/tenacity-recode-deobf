package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenTallGrass extends WorldGenerator {
    private final IBlockState tallGrassState;

    public WorldGenTallGrass(BlockTallGrass.EnumType par0) {
        this.tallGrassState = Blocks.tallgrass.getDefaultState().withProperty(BlockTallGrass.TYPE, par0);
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        Block var4;
        while (
            (
                    (var4 = par0.getBlockState(par2).getBlock()).getMaterial() == Material.air
                        || var4.getMaterial() == Material.leaves
                )
                && par2.getY() > 0
        ) {
            par2 = par2.down();
        }

        for (int var5 = 0; var5 < 128; var5++) {
            BlockPos var6 = par2.add(
                par1.nextInt(8) - par1.nextInt(8), par1.nextInt(4) - par1.nextInt(4), par1.nextInt(8) - par1.nextInt(8)
            );
            if (par0.isAirBlock(var6) && Blocks.tallgrass.canBlockStay(par0, var6, this.tallGrassState)) {
                par0.setBlockState(var6, this.tallGrassState, 2);
            }
        }

        return true;
    }
}
