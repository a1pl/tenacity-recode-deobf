package net.minecraft.block;

import java.util.EnumSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockDynamicLiquid extends BlockLiquid {
    int adjacentSourceBlocks;

    protected BlockDynamicLiquid(Material par0) {
        super(par0);
    }

    private void placeStaticBlock(World par0, BlockPos par1, IBlockState par2) {
        par0.setBlockState(
            par1, getStaticBlock(this.blockMaterial).getDefaultState().withProperty(LEVEL, par2.getValue(LEVEL)), 2
        );
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        int var5 = par2.getValue(LEVEL);
        byte var6 = 1;
        if (this.blockMaterial == Material.lava && !par0.provider.doesWaterVaporize()) {
            var6 = 2;
        }

        int var7 = this.tickRate(par0);
        if (var5 > 0) {
            int var8 = -100;
            this.adjacentSourceBlocks = 0;

            for (EnumFacing var10 : EnumFacing.Plane.HORIZONTAL) {
                var8 = this.checkAdjacentBlock(par0, par1.offset(var10), var8);
            }

            int var15 = var8 + var6;
            if (var15 >= 8 || var8 < 0) {
                var15 = -1;
            }

            if (this.getLevel(par0, par1.up()) >= 0) {
                int var17 = this.getLevel(par0, par1.up());
                if (var17 >= 8) {
                    var15 = var17;
                } else {
                    var15 = var17 + 8;
                }
            }

            if (this.adjacentSourceBlocks >= 2 && this.blockMaterial == Material.water) {
                IBlockState var18 = par0.getBlockState(par1.down());
                if (var18.getBlock().getMaterial().isSolid()) {
                    var15 = 0;
                } else if (var18.getBlock().getMaterial() == this.blockMaterial && var18.getValue(LEVEL) == 0) {
                    var15 = 0;
                }
            }

            if (this.blockMaterial == Material.lava && var5 < 8 && var15 < 8 && var15 > var5 && par3.nextInt(4) != 0) {
                var7 *= 4;
            }

            if (var15 == var5) {
                this.placeStaticBlock(par0, par1, par2);
            } else {
                var5 = var15;
                if (var15 < 0) {
                    par0.setBlockToAir(par1);
                } else {
                    par2 = par2.withProperty(LEVEL, var15);
                    par0.setBlockState(par1, par2, 2);
                    par0.scheduleUpdate(par1, this, var7);
                    par0.notifyNeighborsOfStateChange(par1, this);
                }
            }
        } else {
            this.placeStaticBlock(par0, par1, par2);
        }

        IBlockState var14 = par0.getBlockState(par1.down());
        if (this.canFlowInto(par0, par1.down(), var14)) {
            if (this.blockMaterial == Material.lava
                && par0.getBlockState(par1.down()).getBlock().getMaterial() == Material.water) {
                par0.setBlockState(par1.down(), Blocks.stone.getDefaultState());
                this.triggerMixEffects(par0, par1.down());
                return;
            }

            if (var5 >= 8) {
                this.tryFlowInto(par0, par1.down(), var14, var5);
            } else {
                this.tryFlowInto(par0, par1.down(), var14, var5 + 8);
            }
        } else if (var5 >= 0 && (var5 == 0 || this.isBlocked(par0, par1.down(), var14))) {
            Set var16 = this.getPossibleFlowDirections(par0, par1);
            int var19 = var5 + var6;
            if (var5 >= 8) {
                var19 = 1;
            }

            if (var19 >= 8) {
                return;
            }

            for (EnumFacing var12 : var16) {
                this.tryFlowInto(par0, par1.offset(var12), par0.getBlockState(par1.offset(var12)), var19);
            }
        }
    }

    private void tryFlowInto(World par0, BlockPos par1, IBlockState par2, int par3) {
        if (this.canFlowInto(par0, par1, par2)) {
            if (par2.getBlock() != Blocks.air) {
                if (this.blockMaterial == Material.lava) {
                    this.triggerMixEffects(par0, par1);
                } else {
                    par2.getBlock().dropBlockAsItem(par0, par1, par2, 0);
                }
            }

            par0.setBlockState(par1, this.getDefaultState().withProperty(LEVEL, par3), 3);
        }
    }

    private int func_176374_a(World par0, BlockPos par1, int par2, EnumFacing par3) {
        int var5 = 1000;

        for (EnumFacing var7 : EnumFacing.Plane.HORIZONTAL) {
            if (var7 != par3) {
                BlockPos var8 = par1.offset(var7);
                IBlockState var9 = par0.getBlockState(var8);
                if (!this.isBlocked(par0, var8, var9)
                    && (var9.getBlock().getMaterial() != this.blockMaterial || var9.getValue(LEVEL) > 0)) {
                    if (!this.isBlocked(par0, var8.down(), var9)) {
                        return par2;
                    }

                    if (par2 < 4) {
                        int var10 = this.func_176374_a(par0, var8, par2 + 1, var7.getOpposite());
                        if (var10 < var5) {
                            var5 = var10;
                        }
                    }
                }
            }
        }

        return var5;
    }

    private Set<EnumFacing> getPossibleFlowDirections(World par0, BlockPos par1) {
        int var3 = 1000;
        EnumSet var4 = EnumSet.noneOf(EnumFacing.class);

        for (EnumFacing var6 : EnumFacing.Plane.HORIZONTAL) {
            BlockPos var7 = par1.offset(var6);
            IBlockState var8 = par0.getBlockState(var7);
            if (!this.isBlocked(par0, var7, var8)
                && (var8.getBlock().getMaterial() != this.blockMaterial || var8.getValue(LEVEL) > 0)) {
                int var9;
                if (this.isBlocked(par0, var7.down(), par0.getBlockState(var7.down()))) {
                    var9 = this.func_176374_a(par0, var7, 1, var6.getOpposite());
                } else {
                    var9 = 0;
                }

                if (var9 < var3) {
                    var4.clear();
                }

                if (var9 <= var3) {
                    var4.add(var6);
                    var3 = var9;
                }
            }
        }

        return var4;
    }

    private boolean isBlocked(World par0, BlockPos par1, IBlockState par2) {
        Block var4 = par0.getBlockState(par1).getBlock();
        return !(var4 instanceof BlockDoor)
                && var4 != Blocks.standing_sign
                && var4 != Blocks.ladder
                && var4 != Blocks.reeds
            ? (var4.blockMaterial == Material.portal ? true : var4.blockMaterial.blocksMovement())
            : true;
    }

    protected int checkAdjacentBlock(World par0, BlockPos par1, int par2) {
        int var4 = this.getLevel(par0, par1);
        if (var4 < 0) {
            return par2;
        }

        if (var4 == 0) {
            this.adjacentSourceBlocks++;
        }

        if (var4 >= 8) {
            var4 = 0;
        }

        return par2 >= 0 && var4 >= par2 ? par2 : var4;
    }

    private boolean canFlowInto(World par0, BlockPos par1, IBlockState par2) {
        Material var4 = par2.getBlock().getMaterial();
        return var4 != this.blockMaterial && var4 != Material.lava && !this.isBlocked(par0, par1, par2);
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        if (!this.checkForMixing(par0, par1, par2)) {
            par0.scheduleUpdate(par1, this, this.tickRate(par0));
        }
    }
}
