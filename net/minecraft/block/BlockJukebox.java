package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockJukebox extends BlockContainer {
    public static final PropertyBool HAS_RECORD = PropertyBool.create("has_record");

    protected BlockJukebox() {
        super(Material.wood, MapColor.dirtColor);
        this.setDefaultState(this.blockState.getBaseState().withProperty(HAS_RECORD, false));
        this.setCreativeTab(CreativeTabs.tabDecorations);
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
        if (par2.getValue(HAS_RECORD)) {
            this.dropRecord(par0, par1, par2);
            par2 = par2.withProperty(HAS_RECORD, false);
            par0.setBlockState(par1, par2, 2);
            return true;
        } else {
            return false;
        }
    }

    public void insertRecord(World par0, BlockPos par1, IBlockState par2, ItemStack par3) {
        if (!par0.isRemote) {
            TileEntity var5 = par0.getTileEntity(par1);
            if (var5 instanceof BlockJukebox.TileEntityJukebox) {
                ((BlockJukebox.TileEntityJukebox)var5).setRecord(new ItemStack(par3.getItem(), 1, par3.getMetadata()));
                par0.setBlockState(par1, par2.withProperty(HAS_RECORD, true), 2);
            }
        }
    }

    private void dropRecord(World par0, BlockPos par1, IBlockState par2) {
        if (!par0.isRemote) {
            TileEntity var4 = par0.getTileEntity(par1);
            if (var4 instanceof BlockJukebox.TileEntityJukebox) {
                BlockJukebox.TileEntityJukebox var5 = (BlockJukebox.TileEntityJukebox)var4;
                ItemStack var6 = var5.getRecord();
                if (var6 != null) {
                    par0.playAuxSFX(1005, par1, 0);
                    par0.playRecord(par1, (String)null);
                    var5.setRecord((ItemStack)null);
                    float var7 = 0.7F;
                    double var8 = par0.rand.nextFloat() * var7 + (1.0F - var7) * 0.5;
                    double var10 = par0.rand.nextFloat() * var7 + (1.0F - var7) * 0.2 + 0.6;
                    double var12 = par0.rand.nextFloat() * var7 + (1.0F - var7) * 0.5;
                    ItemStack var14 = var6.copy();
                    EntityItem var15 = new EntityItem(
                        par0, par1.getX() + var8, par1.getY() + var10, par1.getZ() + var12, var14
                    );
                    var15.setDefaultPickupDelay();
                    par0.spawnEntityInWorld(var15);
                }
            }
        }
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        this.dropRecord(par0, par1, par2);
        super.breakBlock(par0, par1, par2);
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        if (!par0.isRemote) {
            super.dropBlockAsItemWithChance(par0, par1, par2, par3, 0);
        }
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new BlockJukebox.TileEntityJukebox();
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World par0, BlockPos par1) {
        TileEntity var3 = par0.getTileEntity(par1);
        if (var3 instanceof BlockJukebox.TileEntityJukebox) {
            ItemStack var4 = ((BlockJukebox.TileEntityJukebox)var3).getRecord();
            if (var4 != null) {
                return Item.getIdFromItem(var4.getItem()) + 1 - Item.getIdFromItem(Items.record_13);
            }
        }

        return 0;
    }

    @Override
    public int getRenderType() {
        return 3;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(HAS_RECORD, par0 > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(HAS_RECORD) ? 1 : 0;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, HAS_RECORD);
    }

    public static class TileEntityJukebox extends TileEntity {
        private ItemStack record;

        @Override
        public void readFromNBT(NBTTagCompound par0) {
            super.readFromNBT(par0);
            if (par0.hasKey("RecordItem", 10)) {
                this.setRecord(ItemStack.loadItemStackFromNBT(par0.getCompoundTag("RecordItem")));
            } else if (par0.getInteger("Record") > 0) {
                this.setRecord(new ItemStack(Item.getItemById(par0.getInteger("Record")), 1, 0));
            }
        }

        @Override
        public void writeToNBT(NBTTagCompound par0) {
            super.writeToNBT(par0);
            if (this.getRecord() != null) {
                par0.setTag("RecordItem", this.getRecord().writeToNBT(new NBTTagCompound()));
            }
        }

        public ItemStack getRecord() {
            return this.record;
        }

        public void setRecord(ItemStack par0) {
            this.record = par0;
            this.markDirty();
        }
    }
}
