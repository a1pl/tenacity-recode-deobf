package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class BlockEnchantmentTable extends BlockContainer {
    protected BlockEnchantmentTable() {
        super(Material.rock, MapColor.redColor);
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.75F, 1.0F);
        this.setLightOpacity(0);
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        super.randomDisplayTick(par0, par1, par2, par3);

        for (int var5 = -2; var5 <= 2; var5++) {
            for (int var6 = -2; var6 <= 2; var6++) {
                if (var5 > -2 && var5 < 2 && var6 == -1) {
                    var6 = 2;
                }

                if (par3.nextInt(16) == 0) {
                    for (int var7 = 0; var7 <= 1; var7++) {
                        BlockPos var8 = par1.add(var5, var7, var6);
                        if (par0.getBlockState(var8).getBlock() == Blocks.bookshelf) {
                            if (!par0.isAirBlock(par1.add(var5 / 2, 0, var6 / 2))) {
                                break;
                            }

                            par0.spawnParticle(
                                EnumParticleTypes.ENCHANTMENT_TABLE,
                                par1.getX() + 0.5,
                                par1.getY() + 2.0,
                                par1.getZ() + 0.5,
                                var5 + par3.nextFloat() - 0.5,
                                var7 - par3.nextFloat() - 1.0F,
                                var6 + par3.nextFloat() - 0.5
                            );
                        }
                    }
                }
            }
        }
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public int getRenderType() {
        return 3;
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityEnchantmentTable();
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
        if (par0.isRemote) {
            return true;
        }

        TileEntity var9 = par0.getTileEntity(par1);
        if (var9 instanceof TileEntityEnchantmentTable) {
            par3.displayGui((TileEntityEnchantmentTable)var9);
        }

        return true;
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        super.onBlockPlacedBy(par0, par1, par2, par3, par4);
        if (par4.hasDisplayName()) {
            TileEntity var6 = par0.getTileEntity(par1);
            if (var6 instanceof TileEntityEnchantmentTable) {
                ((TileEntityEnchantmentTable)var6).setCustomName(par4.getDisplayName());
            }
        }
    }
}
