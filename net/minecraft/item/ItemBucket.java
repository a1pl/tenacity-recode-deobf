package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public class ItemBucket extends Item {
    private Block isFull;

    public ItemBucket(Block par0) {
        this.maxStackSize = 1;
        this.isFull = par0;
        this.setCreativeTab(CreativeTabs.tabMisc);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        boolean var4 = this.isFull == Blocks.air;
        MovingObjectPosition var5 = this.getMovingObjectPositionFromPlayer(par1, par2, var4);
        if (var5 == null) {
            return par0;
        }

        if (var5.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            BlockPos var6 = var5.getBlockPos();
            if (!par1.isBlockModifiable(par2, var6)) {
                return par0;
            }

            if (var4) {
                if (!par2.canPlayerEdit(var6.offset(var5.sideHit), var5.sideHit, par0)) {
                    return par0;
                }

                IBlockState var7 = par1.getBlockState(var6);
                Material var8 = var7.getBlock().getMaterial();
                if (var8 == Material.water && var7.getValue(BlockLiquid.LEVEL) == 0) {
                    par1.setBlockToAir(var6);
                    par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
                    return this.fillBucket(par0, par2, Items.water_bucket);
                }

                if (var8 == Material.lava && var7.getValue(BlockLiquid.LEVEL) == 0) {
                    par1.setBlockToAir(var6);
                    par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
                    return this.fillBucket(par0, par2, Items.lava_bucket);
                }
            } else {
                if (this.isFull == Blocks.air) {
                    return new ItemStack(Items.bucket);
                }

                BlockPos var9 = var6.offset(var5.sideHit);
                if (!par2.canPlayerEdit(var9, var5.sideHit, par0)) {
                    return par0;
                }

                if (this.tryPlaceContainedLiquid(par1, var9) && !par2.capabilities.isCreativeMode) {
                    par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
                    return new ItemStack(Items.bucket);
                }
            }
        }

        return par0;
    }

    private ItemStack fillBucket(ItemStack par0, EntityPlayer par1, Item par2) {
        if (par1.capabilities.isCreativeMode) {
            return par0;
        }

        if (--par0.stackSize <= 0) {
            return new ItemStack(par2);
        }

        if (!par1.inventory.addItemStackToInventory(new ItemStack(par2))) {
            par1.dropPlayerItemWithRandomChoice(new ItemStack(par2, 1, 0), false);
        }

        return par0;
    }

    public boolean tryPlaceContainedLiquid(World par0, BlockPos par1) {
        if (this.isFull == Blocks.air) {
            return false;
        }

        Material var3 = par0.getBlockState(par1).getBlock().getMaterial();
        boolean var4 = !var3.isSolid();
        if (!par0.isAirBlock(par1) && !var4) {
            return false;
        }

        if (par0.provider.doesWaterVaporize() && this.isFull == Blocks.flowing_water) {
            int var5 = par1.getX();
            int var6 = par1.getY();
            int var7 = par1.getZ();
            par0.playSoundEffect(
                var5 + 0.5F,
                var6 + 0.5F,
                var7 + 0.5F,
                "random.fizz",
                0.5F,
                2.6F + (par0.rand.nextFloat() - par0.rand.nextFloat()) * 0.8F
            );

            for (int var8 = 0; var8 < 8; var8++) {
                par0.spawnParticle(
                    EnumParticleTypes.SMOKE_LARGE,
                    var5 + Math.random(),
                    var6 + Math.random(),
                    var7 + Math.random(),
                    0.0,
                    0.0,
                    0.0
                );
            }
        } else {
            if (!par0.isRemote && var4 && !var3.isLiquid()) {
                par0.destroyBlock(par1, true);
            }

            par0.setBlockState(par1, this.isFull.getDefaultState(), 3);
        }

        return true;
    }
}
