package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockStaticLiquid extends BlockLiquid {
    protected BlockStaticLiquid(Material par0) {
        super(par0);
        this.setTickRandomly(false);
        if (par0 == Material.lava) {
            this.setTickRandomly(true);
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!this.checkForMixing(par0, par1, par2)) {
            this.updateLiquid(par0, par1, par2);
        }
    }

    private void updateLiquid(World par0, BlockPos par1, IBlockState par2) {
        BlockDynamicLiquid var4 = getFlowingBlock(this.blockMaterial);
        par0.setBlockState(par1, var4.getDefaultState().withProperty(LEVEL, par2.getValue(LEVEL)), 2);
        par0.scheduleUpdate(par1, var4, this.tickRate(par0));
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (this.blockMaterial == Material.lava && par0.getGameRules().getBoolean("doFireTick")) {
            int var5 = par3.nextInt(3);
            if (var5 > 0) {
                BlockPos var6 = par1;

                for (int var7 = 0; var7 < var5; var7++) {
                    var6 = var6.add(par3.nextInt(3) - 1, 1, par3.nextInt(3) - 1);
                    Block var8 = par0.getBlockState(var6).getBlock();
                    if (var8.blockMaterial == Material.air) {
                        if (this.isSurroundingBlockFlammable(par0, var6)) {
                            par0.setBlockState(var6, Blocks.fire.getDefaultState());
                            return;
                        }
                    } else if (var8.blockMaterial.blocksMovement()) {
                        return;
                    }
                }
            } else {
                for (int var9 = 0; var9 < 3; var9++) {
                    BlockPos var10 = par1.add(par3.nextInt(3) - 1, 0, par3.nextInt(3) - 1);
                    if (par0.isAirBlock(var10.up()) && this.getCanBlockBurn(par0, var10)) {
                        par0.setBlockState(var10.up(), Blocks.fire.getDefaultState());
                    }
                }
            }
        }
    }

    protected boolean isSurroundingBlockFlammable(World par0, BlockPos par1) {
        for (EnumFacing var6 : EnumFacing.values()) {
            if (this.getCanBlockBurn(par0, par1.offset(var6))) {
                return true;
            }
        }

        return false;
    }

    private boolean getCanBlockBurn(World par0, BlockPos par1) {
        return par0.getBlockState(par1).getBlock().getMaterial().getCanBurn();
    }
}
