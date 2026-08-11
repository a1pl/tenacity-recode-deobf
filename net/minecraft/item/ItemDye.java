package net.minecraft.item;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class ItemDye extends Item {
    public static final int[] dyeColors = new int[]{
        1973019,
        11743532,
        3887386,
        5320730,
        2437522,
        8073150,
        2651799,
        11250603,
        4408131,
        14188952,
        4312372,
        14602026,
        6719955,
        12801229,
        15435844,
        15790320
    };

    public ItemDye() {
        this.setHasSubtypes(true);
        this.setMaxDamage(0);
        this.setCreativeTab(CreativeTabs.tabMaterials);
    }

    @Override
    public String getUnlocalizedName(ItemStack par0) {
        int var2 = par0.getMetadata();
        return super.getUnlocalizedName() + "." + EnumDyeColor.byDyeDamage(var2).getUnlocalizedName();
    }

    @Override
    public boolean onItemUse(
        ItemStack par0,
        EntityPlayer par1,
        World par2,
        BlockPos par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        if (!par1.canPlayerEdit(par3.offset(par4), par4, par0)) {
            return false;
        }

        EnumDyeColor var9 = EnumDyeColor.byDyeDamage(par0.getMetadata());
        if (var9 == EnumDyeColor.WHITE) {
            if (applyBonemeal(par0, par2, par3)) {
                if (!par2.isRemote) {
                    par2.playAuxSFX(2005, par3, 0);
                }

                return true;
            }
        } else if (var9 == EnumDyeColor.BROWN) {
            IBlockState var10 = par2.getBlockState(par3);
            Block var11 = var10.getBlock();
            if (var11 == Blocks.log && var10.getValue(BlockPlanks.VARIANT) == BlockPlanks.EnumType.JUNGLE) {
                if (par4 == EnumFacing.DOWN) {
                    return false;
                }

                if (par4 == EnumFacing.UP) {
                    return false;
                }

                par3 = par3.offset(par4);
                if (par2.isAirBlock(par3)) {
                    IBlockState var12 = Blocks.cocoa.onBlockPlaced(par2, par3, par4, par5, par6, par7, 0, par1);
                    par2.setBlockState(par3, var12, 2);
                    if (!par1.capabilities.isCreativeMode) {
                        par0.stackSize--;
                    }
                }

                return true;
            }
        }

        return false;
    }

    public static boolean applyBonemeal(ItemStack par0, World par1, BlockPos par2) {
        IBlockState var3 = par1.getBlockState(par2);
        if (var3.getBlock() instanceof IGrowable) {
            IGrowable var4 = (IGrowable)var3.getBlock();
            if (var4.canGrow(par1, par2, var3, par1.isRemote)) {
                if (!par1.isRemote) {
                    if (var4.canUseBonemeal(par1, par1.rand, par2, var3)) {
                        var4.grow(par1, par1.rand, par2, var3);
                    }

                    par0.stackSize--;
                }

                return true;
            }
        }

        return false;
    }

    public static void spawnBonemealParticles(World par0, BlockPos par1, int par2) {
        if (par2 == 0) {
            par2 = 15;
        }

        Block var3 = par0.getBlockState(par1).getBlock();
        if (var3.getMaterial() != Material.air) {
            var3.setBlockBoundsBasedOnState(par0, par1);

            for (int var4 = 0; var4 < par2; var4++) {
                double var5 = itemRand.nextGaussian() * 0.02;
                double var7 = itemRand.nextGaussian() * 0.02;
                double var9 = itemRand.nextGaussian() * 0.02;
                par0.spawnParticle(
                    EnumParticleTypes.VILLAGER_HAPPY,
                    par1.getX() + itemRand.nextFloat(),
                    par1.getY() + itemRand.nextFloat() * var3.getBlockBoundsMaxY(),
                    par1.getZ() + itemRand.nextFloat(),
                    var5,
                    var7,
                    var9
                );
            }
        }
    }

    @Override
    public boolean itemInteractionForEntity(ItemStack par0, EntityPlayer par1, EntityLivingBase par2) {
        if (par2 instanceof EntitySheep) {
            EntitySheep var4 = (EntitySheep)par2;
            EnumDyeColor var5 = EnumDyeColor.byDyeDamage(par0.getMetadata());
            if (!var4.getSheared() && var4.getFleeceColor() != var5) {
                var4.setFleeceColor(var5);
                par0.stackSize--;
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public void getSubItems(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (int var4 = 0; var4 < 16; var4++) {
            par2.add(new ItemStack(par0, 1, var4));
        }
    }
}
