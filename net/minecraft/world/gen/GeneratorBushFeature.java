package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.block.BlockBush;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class GeneratorBushFeature extends WorldGenerator {
    private BlockBush field_175908_a;

    public GeneratorBushFeature(BlockBush par0) {
        this.field_175908_a = par0;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        for (int var4 = 0; var4 < 64; var4++) {
            BlockPos var5 = par2.add(
                par1.nextInt(8) - par1.nextInt(8), par1.nextInt(4) - par1.nextInt(4), par1.nextInt(8) - par1.nextInt(8)
            );
            if (par0.isAirBlock(var5)
                && (!par0.provider.getHasNoSky() || var5.getY() < 255)
                && this.field_175908_dev.tenacity.canBlockStay(par0, var5, this.field_175908_dev.tenacity.getDefaultState())) {
                par0.setBlockState(var5, this.field_175908_dev.tenacity.getDefaultState(), 2);
            }
        }

        return true;
    }
}
