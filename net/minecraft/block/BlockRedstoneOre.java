package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class BlockRedstoneOre extends Block {
    private final boolean isOn;

    public BlockRedstoneOre(boolean par0) {
        super(Material.rock);
        if (par0) {
            this.setTickRandomly(true);
        }

        this.isOn = par0;
    }

    @Override
    public int tickRate(World par0) {
        return 30;
    }

    @Override
    public void onBlockClicked(World par0, BlockPos par1, EntityPlayer par2) {
        this.activate(par0, par1);
        super.onBlockClicked(par0, par1, par2);
    }

    @Override
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, Entity par2) {
        this.activate(par0, par1);
        super.onEntityCollidedWithBlock(par0, par1, par2);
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
        this.activate(par0, par1);
        return super.onBlockActivated(par0, par1, par2, par3, par4, par5, par6, par7);
    }

    private void activate(World par0, BlockPos par1) {
        this.spawnParticles(par0, par1);
        if (this == Blocks.redstone_ore) {
            par0.setBlockState(par1, Blocks.lit_redstone_ore.getDefaultState());
        }
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (this == Blocks.lit_redstone_ore) {
            par0.setBlockState(par1, Blocks.redstone_ore.getDefaultState());
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.redstone;
    }

    @Override
    public int quantityDroppedWithBonus(int par0, Random par1) {
        return this.quantityDropped(par1) + par1.nextInt(par0 + 1);
    }

    @Override
    public int quantityDropped(Random par0) {
        return 4 + par0.nextInt(2);
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        super.dropBlockAsItemWithChance(par0, par1, par2, par3, par4);
        if (this.getItemDropped(par2, par0.rand, par4) != Item.getItemFromBlock(this)) {
            int var6 = 1 + par0.rand.nextInt(5);
            this.dropXpOnBlockBreak(par0, par1, var6);
        }
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (this.isOn) {
            this.spawnParticles(par0, par1);
        }
    }

    private void spawnParticles(World par0, BlockPos par1) {
        Random var3 = par0.rand;
        double var4 = 0.0625;

        for (int var6 = 0; var6 < 6; var6++) {
            double var7 = par1.getX() + var3.nextFloat();
            double var9 = par1.getY() + var3.nextFloat();
            double var11 = par1.getZ() + var3.nextFloat();
            if (var6 == 0 && !par0.getBlockState(par1.up()).getBlock().isOpaqueCube()) {
                var9 = par1.getY() + var4 + 1.0;
            }

            if (var6 == 1 && !par0.getBlockState(par1.down()).getBlock().isOpaqueCube()) {
                var9 = par1.getY() - var4;
            }

            if (var6 == 2 && !par0.getBlockState(par1.south()).getBlock().isOpaqueCube()) {
                var11 = par1.getZ() + var4 + 1.0;
            }

            if (var6 == 3 && !par0.getBlockState(par1.north()).getBlock().isOpaqueCube()) {
                var11 = par1.getZ() - var4;
            }

            if (var6 == 4 && !par0.getBlockState(par1.east()).getBlock().isOpaqueCube()) {
                var7 = par1.getX() + var4 + 1.0;
            }

            if (var6 == 5 && !par0.getBlockState(par1.west()).getBlock().isOpaqueCube()) {
                var7 = par1.getX() - var4;
            }

            if (var7 < par1.getX()
                || var7 > par1.getX() + 1
                || var9 < 0.0
                || var9 > par1.getY() + 1
                || var11 < par1.getZ()
                || var11 > par1.getZ() + 1) {
                par0.spawnParticle(EnumParticleTypes.REDSTONE, var7, var9, var11, 0.0, 0.0, 0.0);
            }
        }
    }

    @Override
    protected ItemStack createStackedBlock(IBlockState par0) {
        return new ItemStack(Blocks.redstone_ore);
    }
}
