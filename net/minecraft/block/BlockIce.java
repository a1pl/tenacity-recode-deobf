package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;

public class BlockIce extends BlockBreakable {
    public BlockIce() {
        super(Material.ice, false);
        this.slipperiness = 0.98F;
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.TRANSLUCENT;
    }

    @Override
    public void harvestBlock(World par0, EntityPlayer par1, BlockPos par2, IBlockState par3, TileEntity par4) {
        par1.triggerAchievement(StatList.mineBlockStatArray[Block.getIdFromBlock(this)]);
        par1.addExhaustion(0.025F);
        if (this.canSilkHarvest() && EnchantmentHelper.getSilkTouchModifier(par1)) {
            ItemStack var8 = this.createStackedBlock(par3);
            if (var8 != null) {
                spawnAsEntity(par0, par2, var8);
            }
        } else {
            if (par0.provider.doesWaterVaporize()) {
                par0.setBlockToAir(par2);
                return;
            }

            int var6 = EnchantmentHelper.getFortuneModifier(par1);
            this.dropBlockAsItem(par0, par2, par3, var6);
            Material var7 = par0.getBlockState(par2.down()).getBlock().getMaterial();
            if (var7.blocksMovement() || var7.isLiquid()) {
                par0.setBlockState(par2, Blocks.flowing_water.getDefaultState());
            }
        }
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (par0.getLightFor(EnumSkyBlock.BLOCK, par1) > 11 - this.getLightOpacity()) {
            if (par0.provider.doesWaterVaporize()) {
                par0.setBlockToAir(par1);
            } else {
                this.dropBlockAsItem(par0, par1, par0.getBlockState(par1), 0);
                par0.setBlockState(par1, Blocks.water.getDefaultState());
            }
        }
    }

    @Override
    public int getMobilityFlag() {
        return 0;
    }
}
