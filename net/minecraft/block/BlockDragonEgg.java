package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockDragonEgg extends Block {
    public BlockDragonEgg() {
        super(Material.dragonEgg, MapColor.blackColor);
        this.setBlockBounds(0.0625F, 0.0F, 0.0625F, 0.9375F, 1.0F, 0.9375F);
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
        this.checkFall(par0, par1);
    }

    private void checkFall(World par0, BlockPos par1) {
        if (BlockFalling.canFallInto(par0, par1.down()) && par1.getY() >= 0) {
            byte var3 = 32;
            if (!BlockFalling.fallInstantly
                && par0.isAreaLoaded(par1.add(-var3, -var3, -var3), par1.add(var3, var3, var3))) {
                par0.spawnEntityInWorld(
                    new EntityFallingBlock(
                        par0, par1.getX() + 0.5F, par1.getY(), par1.getZ() + 0.5F, this.getDefaultState()
                    )
                );
            } else {
                par0.setBlockToAir(par1);
                BlockPos var4 = par1;

                while (BlockFalling.canFallInto(par0, var4) && var4.getY() > 0) {
                    var4 = var4.down();
                }

                if (var4.getY() > 0) {
                    par0.setBlockState(var4, this.getDefaultState(), 2);
                }
            }
        }
    }

    @Override
    public boolean onBlockActivated(
        World par0,
        BlockPos par1,
        IBlockState par2,
        EntityPlayer par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        this.teleport(par0, par1);
        return true;
    }

    @Override
    public void onBlockClicked(World par0, BlockPos par1, EntityPlayer par2) {
        this.teleport(par0, par1);
    }

    private void teleport(World par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        if (var3.getBlock() == this) {
            for (int var4 = 0; var4 < 1000; var4++) {
                BlockPos var5 = par1.add(
                    par0.rand.nextInt(16) - par0.rand.nextInt(16),
                    par0.rand.nextInt(8) - par0.rand.nextInt(8),
                    par0.rand.nextInt(16) - par0.rand.nextInt(16)
                );
                if (par0.getBlockState(var5).getBlock().blockMaterial == Material.air) {
                    if (par0.isRemote) {
                        for (int var6 = 0; var6 < 128; var6++) {
                            double var7 = par0.rand.nextDouble();
                            float var9 = (par0.rand.nextFloat() - 0.5F) * 0.2F;
                            float var10 = (par0.rand.nextFloat() - 0.5F) * 0.2F;
                            float var11 = (par0.rand.nextFloat() - 0.5F) * 0.2F;
                            double var12 = var5.getX()
                                + (par1.getX() - var5.getX()) * var7
                                + (par0.rand.nextDouble() - 0.5) * 1.0
                                + 0.5;
                            double var14 = var5.getY()
                                + (par1.getY() - var5.getY()) * var7
                                + par0.rand.nextDouble() * 1.0
                                - 0.5;
                            double var16 = var5.getZ()
                                + (par1.getZ() - var5.getZ()) * var7
                                + (par0.rand.nextDouble() - 0.5) * 1.0
                                + 0.5;
                            par0.spawnParticle(EnumParticleTypes.PORTAL, var12, var14, var16, var9, var10, var11);
                        }
                    } else {
                        par0.setBlockState(var5, var3, 2);
                        par0.setBlockToAir(par1);
                    }

                    return;
                }
            }
        }
    }

    @Override
    public int tickRate(World par0) {
        return 5;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return true;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return null;
    }
}
