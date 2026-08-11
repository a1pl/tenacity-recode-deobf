package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenFlowers extends WorldGenerator {
    private BlockFlower flower;
    private IBlockState field_175915_b;

    public WorldGenFlowers(BlockFlower par0, BlockFlower.EnumFlowerType par1) {
        this.setGeneratedBlock(par0, par1);
    }

    public void setGeneratedBlock(BlockFlower par0, BlockFlower.EnumFlowerType par1) {
        this.flower = par0;
        this.field_175915_b = par0.getDefaultState().withProperty(par0.getTypeProperty(), par1);
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        for (int var4 = 0; var4 < 64; var4++) {
            BlockPos var5 = par2.add(
                par1.nextInt(8) - par1.nextInt(8), par1.nextInt(4) - par1.nextInt(4), par1.nextInt(8) - par1.nextInt(8)
            );
            if (par0.isAirBlock(var5)
                && (!par0.provider.getHasNoSky() || var5.getY() < 255)
                && this.flower.canBlockStay(par0, var5, this.field_175915_b)) {
                par0.setBlockState(var5, this.field_175915_b, 2);
            }
        }

        return true;
    }
}
