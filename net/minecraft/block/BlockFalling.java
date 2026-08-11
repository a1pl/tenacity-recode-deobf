package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockFalling extends Block {
    public static boolean fallInstantly;

    public BlockFalling() {
        super(Material.sand);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    public BlockFalling(Material par0) {
        super(par0);
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        par0.scheduleUpdate(par1, this, this.tickRate(par0));
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        par0.scheduleUpdate(par1, this, this.tickRate(par0));
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote) {
            this.checkFallable(par0, par1);
        }
    }

    private void checkFallable(World par0, BlockPos par1) {
        if (canFallInto(par0, par1.down()) && par1.getY() >= 0) {
            byte var3 = 32;
            if (fallInstantly || !par0.isAreaLoaded(par1.add(-var3, -var3, -var3), par1.add(var3, var3, var3))) {
                par0.setBlockToAir(par1);
                BlockPos var5 = par1.down();

                while (canFallInto(par0, var5) && var5.getY() > 0) {
                    var5 = var5.down();
                }

                if (var5.getY() > 0) {
                    par0.setBlockState(var5.up(), this.getDefaultState());
                }
            } else if (!par0.isRemote) {
                EntityFallingBlock var4 = new EntityFallingBlock(
                    par0, par1.getX() + 0.5, par1.getY(), par1.getZ() + 0.5, par0.getBlockState(par1)
                );
                this.onStartFalling(var4);
                par0.spawnEntityInWorld(var4);
            }
        }
    }

    protected void onStartFalling(EntityFallingBlock par0) {
    }

    @Override
    public int tickRate(World par0) {
        return 2;
    }

    public static boolean canFallInto(World par0, BlockPos par1) {
        Block var2 = par0.getBlockState(par1).getBlock();
        Material var3 = var2.blockMaterial;
        return var2 == Blocks.fire || var3 == Material.air || var3 == Material.water || var3 == Material.lava;
    }

    public void onEndFalling(World par0, BlockPos par1) {
    }
}
