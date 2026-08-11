package net.minecraft.world.gen.feature;

import com.google.common.base.Predicates;
import java.util.Random;
import net.minecraft.block.BlockSand;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockStateHelper;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class WorldGenDesertWells extends WorldGenerator {
    private static final BlockStateHelper field_175913_a = BlockStateHelper.forBlock(Blocks.sand)
        .where(BlockSand.VARIANT, Predicates.equalTo(BlockSand.EnumType.SAND));
    private final IBlockState field_175911_b = Blocks.stone_slab
        .getDefaultState()
        .withProperty(BlockStoneSlab.VARIANT, BlockStoneSlab.EnumType.SAND)
        .withProperty(BlockSlab.HALF, BlockSlab.EnumBlockHalf.BOTTOM);
    private final IBlockState field_175912_c = Blocks.sandstone.getDefaultState();
    private final IBlockState field_175910_d = Blocks.flowing_water.getDefaultState();

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        while (par0.isAirBlock(par2) && par2.getY() > 2) {
            par2 = par2.down();
        }

        if (!field_175913_dev.tenacity.apply(par0.getBlockState(par2))) {
            return false;
        }

        for (int var4 = -2; var4 <= 2; var4++) {
            for (int var5 = -2; var5 <= 2; var5++) {
                if (par0.isAirBlock(par2.add(var4, -1, var5)) && par0.isAirBlock(par2.add(var4, -2, var5))) {
                    return false;
                }
            }
        }

        for (int var7 = -1; var7 <= 0; var7++) {
            for (int var12 = -2; var12 <= 2; var12++) {
                for (int var6 = -2; var6 <= 2; var6++) {
                    par0.setBlockState(par2.add(var12, var7, var6), this.field_175912_c, 2);
                }
            }
        }

        par0.setBlockState(par2, this.field_175910_d, 2);

        for (EnumFacing var13 : EnumFacing.Plane.HORIZONTAL) {
            par0.setBlockState(par2.offset(var13), this.field_175910_d, 2);
        }

        for (int var9 = -2; var9 <= 2; var9++) {
            for (int var14 = -2; var14 <= 2; var14++) {
                if (var9 == -2 || var9 == 2 || var14 == -2 || var14 == 2) {
                    par0.setBlockState(par2.add(var9, 1, var14), this.field_175912_c, 2);
                }
            }
        }

        par0.setBlockState(par2.add(2, 1, 0), this.field_175911_b, 2);
        par0.setBlockState(par2.add(-2, 1, 0), this.field_175911_b, 2);
        par0.setBlockState(par2.add(0, 1, 2), this.field_175911_b, 2);
        par0.setBlockState(par2.add(0, 1, -2), this.field_175911_b, 2);

        for (int var10 = -1; var10 <= 1; var10++) {
            for (int var15 = -1; var15 <= 1; var15++) {
                if (var10 == 0 && var15 == 0) {
                    par0.setBlockState(par2.add(var10, 4, var15), this.field_175912_c, 2);
                } else {
                    par0.setBlockState(par2.add(var10, 4, var15), this.field_175911_b, 2);
                }
            }
        }

        for (int var11 = 1; var11 <= 3; var11++) {
            par0.setBlockState(par2.add(-1, var11, -1), this.field_175912_c, 2);
            par0.setBlockState(par2.add(-1, var11, 1), this.field_175912_c, 2);
            par0.setBlockState(par2.add(1, var11, -1), this.field_175912_c, 2);
            par0.setBlockState(par2.add(1, var11, 1), this.field_175912_c, 2);
        }

        return true;
    }
}
