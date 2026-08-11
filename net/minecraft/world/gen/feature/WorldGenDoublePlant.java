package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenDoublePlant extends WorldGenerator {
    private BlockDoublePlant.EnumPlantType field_150549_a;

    public void setPlantType(BlockDoublePlant.EnumPlantType par0) {
        this.field_150549_a = par0;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        boolean var4 = false;

        for (int var5 = 0; var5 < 64; var5++) {
            BlockPos var6 = par2.add(
                par1.nextInt(8) - par1.nextInt(8), par1.nextInt(4) - par1.nextInt(4), par1.nextInt(8) - par1.nextInt(8)
            );
            if (par0.isAirBlock(var6)
                && (!par0.provider.getHasNoSky() || var6.getY() < 254)
                && Blocks.double_plant.canPlaceBlockAt(par0, var6)) {
                Blocks.double_plant.placeAt(par0, var6, this.field_150549_a, 2);
                var4 = true;
            }
        }

        return var4;
    }
}
