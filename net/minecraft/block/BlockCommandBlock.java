package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockCommandBlock extends BlockContainer {
    public static final PropertyBool TRIGGERED = PropertyBool.create("triggered");

    public BlockCommandBlock() {
        super(Material.iron, MapColor.adobeColor);
        this.setDefaultState(this.blockState.getBaseState().withProperty(TRIGGERED, false));
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityCommandBlock();
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!par0.isRemote) {
            boolean var5 = par0.isBlockPowered(par1);
            boolean var6 = par2.getValue(TRIGGERED);
            if (var5 && !var6) {
                par0.setBlockState(par1, par2.withProperty(TRIGGERED, true), 4);
                par0.scheduleUpdate(par1, this, this.tickRate(par0));
            } else if (!var5 && var6) {
                par0.setBlockState(par1, par2.withProperty(TRIGGERED, false), 4);
            }
        }
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        TileEntity var5 = par0.getTileEntity(par1);
        if (var5 instanceof TileEntityCommandBlock) {
            ((TileEntityCommandBlock)var5).getCommandBlockLogic().trigger(par0);
            par0.updateComparatorOutputLevel(par1, this);
        }
    }

    @Override
    public int tickRate(World par0) {
        return 1;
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
        TileEntity var9 = par0.getTileEntity(par1);
        return var9 instanceof TileEntityCommandBlock
            ? ((TileEntityCommandBlock)var9).getCommandBlockLogic().tryOpenEditCommandBlock(par3)
            : false;
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World par0, BlockPos par1) {
        TileEntity var3 = par0.getTileEntity(par1);
        return var3 instanceof TileEntityCommandBlock
            ? ((TileEntityCommandBlock)var3).getCommandBlockLogic().getSuccessCount()
            : 0;
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        TileEntity var6 = par0.getTileEntity(par1);
        if (var6 instanceof TileEntityCommandBlock) {
            CommandBlockLogic var7 = ((TileEntityCommandBlock)var6).getCommandBlockLogic();
            if (par4.hasDisplayName()) {
                var7.setName(par4.getDisplayName());
            }

            if (!par0.isRemote) {
                var7.setTrackOutput(par0.getGameRules().getBoolean("sendCommandFeedback"));
            }
        }
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public int getRenderType() {
        return 3;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(TRIGGERED, (par0 & 1) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        byte var2 = 0;
        if (par0.getValue(TRIGGERED)) {
            var2 |= 1;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, TRIGGERED);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getDefaultState().withProperty(TRIGGERED, false);
    }
}
