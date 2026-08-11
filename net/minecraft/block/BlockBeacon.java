package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.HttpUtil;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;

public class BlockBeacon extends BlockContainer {
    public BlockBeacon() {
        super(Material.glass, MapColor.diamondColor);
        this.setHardness(3.0F);
        this.setCreativeTab(CreativeTabs.tabMisc);
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityBeacon();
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
        if (var9 instanceof TileEntityBeacon) {
            par3.displayGUIChest((TileEntityBeacon)var9);
            par3.triggerAchievement(StatList.field_181730_N);
        }

        return true;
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
    public int getRenderType() {
        return 3;
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        super.onBlockPlacedBy(par0, par1, par2, par3, par4);
        if (par4.hasDisplayName()) {
            TileEntity var6 = par0.getTileEntity(par1);
            if (var6 instanceof TileEntityBeacon) {
                ((TileEntityBeacon)var6).setName(par4.getDisplayName());
            }
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        TileEntity var5 = par0.getTileEntity(par1);
        if (var5 instanceof TileEntityBeacon) {
            ((TileEntityBeacon)var5).updateBeacon();
            par0.addBlockEvent(par1, this, 1, 0);
        }
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    public static void updateColorAsync(World par0, BlockPos par1) {
        HttpUtil.field_180193_dev.tenacity.submit(new Runnable() {
            @Override
            public void run() {
                Chunk var1 = par0.getChunkFromBlockCoords(par1);

                for (int var2 = par1.getY() - 1; var2 >= 0; var2--) {
                    final BlockPos var3 = new BlockPos(par1.getX(), var2, par1.getZ());
                    if (!var1.canSeeSky(var3)) {
                        break;
                    }

                    IBlockState var4 = par0.getBlockState(var3);
                    if (var4.getBlock() == Blocks.beacon) {
                        ((WorldServer)par0).addScheduledTask(new Runnable() {
                            @Override
                            public void run() {
                                TileEntity var1 = par0.getTileEntity(var3);
                                if (var1 instanceof TileEntityBeacon) {
                                    ((TileEntityBeacon)var1).updateBeacon();
                                    par0.addBlockEvent(var3, Blocks.beacon, 1, 0);
                                }
                            }
                        });
                    }
                }
            }
        });
    }
}
