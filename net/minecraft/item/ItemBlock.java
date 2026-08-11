package net.minecraft.item;

import dev.tenacity.utils.player.BlockBreakUtil;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemBlock extends Item {
    protected final Block block;

    public ItemBlock(Block par0) {
        this.block = par0;
    }

    public ItemBlock setUnlocalizedName(String par0) {
        super.setUnlocalizedName(par0);
        return this;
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
        return BlockBreakUtil.onItemUse(this, par0, par1, par2, par3, par4, par5, par6, par7);
    }

    public static boolean setTileEntityNBT(World par0, EntityPlayer par1, BlockPos par2, ItemStack par3) {
        MinecraftServer var4 = MinecraftServer.getServer();
        if (var4 != null && par3.hasTagCompound() && par3.getTagCompound().hasKey("BlockEntityTag", 10)) {
            TileEntity var5 = par0.getTileEntity(par2);
            if (var5 != null) {
                if (!par0.isRemote
                    && var5.func_183000_F()
                    && !var4.getConfigurationManager().canSendCommands(par1.getGameProfile())) {
                    return false;
                }

                NBTTagCompound var6 = new NBTTagCompound();
                NBTTagCompound var7 = (NBTTagCompound)var6.copy();
                var5.writeToNBT(var6);
                NBTTagCompound var8 = (NBTTagCompound)par3.getTagCompound().getTag("BlockEntityTag");
                var6.merge(var8);
                var6.setInteger("x", par2.getX());
                var6.setInteger("y", par2.getY());
                var6.setInteger("z", par2.getZ());
                if (!var6.equals(var7)) {
                    var5.readFromNBT(var6);
                    var5.markDirty();
                    return true;
                }
            }
        }

        return false;
    }

    public boolean canPlaceBlockOnSide(World par0, BlockPos par1, EnumFacing par2, EntityPlayer par3, ItemStack par4) {
        Block var6 = par0.getBlockState(par1).getBlock();
        if (var6 == Blocks.snow_layer) {
            par2 = EnumFacing.UP;
        } else if (!var6.isReplaceable(par0, par1)) {
            par1 = par1.offset(par2);
        }

        return par0.canBlockBePlaced(this.block, par1, false, par2, (Entity)null, par4);
    }

    @Override
    public String getUnlocalizedName(ItemStack par0) {
        return this.block.getUnlocalizedName();
    }

    @Override
    public String getUnlocalizedName() {
        return this.block.getUnlocalizedName();
    }

    @Override
    public CreativeTabs getCreativeTab() {
        return this.block.getCreativeTabToDisplayOn();
    }

    @Override
    public void getSubItems(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        this.block.getSubBlocks(par0, par1, par2);
    }

    public Block getBlock() {
        return this.block;
    }
}
