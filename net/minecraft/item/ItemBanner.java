package net.minecraft.item;

import java.util.List;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.BlockWallSign;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemBanner extends ItemBlock {
    public ItemBanner() {
        super(Blocks.standing_banner);
        this.maxStackSize = 16;
        this.setCreativeTab(CreativeTabs.tabDecorations);
        this.setHasSubtypes(true);
        this.setMaxDamage(0);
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
        if (par4 == EnumFacing.DOWN) {
            return false;
        }

        if (!par2.getBlockState(par3).getBlock().getMaterial().isSolid()) {
            return false;
        }

        par3 = par3.offset(par4);
        if (!par1.canPlayerEdit(par3, par4, par0)) {
            return false;
        }

        if (!Blocks.standing_banner.canPlaceBlockAt(par2, par3)) {
            return false;
        }

        if (par2.isRemote) {
            return true;
        }

        if (par4 == EnumFacing.UP) {
            int var9 = MathHelper.floor_double((par1.rotationYaw + 180.0F) * 16.0F / 360.0F + 0.5) & 15;
            par2.setBlockState(
                par3, Blocks.standing_banner.getDefaultState().withProperty(BlockStandingSign.ROTATION, var9), 3
            );
        } else {
            par2.setBlockState(par3, Blocks.wall_banner.getDefaultState().withProperty(BlockWallSign.FACING, par4), 3);
        }

        par0.stackSize--;
        TileEntity var11 = par2.getTileEntity(par3);
        if (var11 instanceof TileEntityBanner) {
            ((TileEntityBanner)var11).setItemValues(par0);
        }

        return true;
    }

    @Override
    public String getItemStackDisplayName(ItemStack par0) {
        String var2 = "item.banner.";
        EnumDyeColor var3 = this.getBaseColor(par0);
        var2 = var2 + var3.getUnlocalizedName() + ".name";
        return StatCollector.translateToLocal(var2);
    }

    @Override
    public void addInformation(ItemStack par0, EntityPlayer par1, List<String> par2, boolean par3) {
        NBTTagCompound var5 = par0.getSubCompound("BlockEntityTag", false);
        if (var5 != null && var5.hasKey("Patterns")) {
            NBTTagList var6 = var5.getTagList("Patterns", 10);

            for (int var7 = 0; var7 < var6.tagCount() && var7 < 6; var7++) {
                NBTTagCompound var8 = var6.getCompoundTagAt(var7);
                EnumDyeColor var9 = EnumDyeColor.byDyeDamage(var8.getInteger("Color"));
                TileEntityBanner.EnumBannerPattern var10 = TileEntityBanner.EnumBannerPattern.getPatternByID(
                    var8.getString("Pattern")
                );
                if (var10 != null) {
                    par2.add(
                        StatCollector.translateToLocal(
                            "item.banner." + var10.getPatternName() + "." + var9.getUnlocalizedName()
                        )
                    );
                }
            }
        }
    }

    @Override
    public int getColorFromItemStack(ItemStack par0, int par1) {
        if (par1 == 0) {
            return 16777215;
        }

        EnumDyeColor var3 = this.getBaseColor(par0);
        return var3.getMapColor().colorValue;
    }

    @Override
    public void getSubItems(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (EnumDyeColor var7 : EnumDyeColor.values()) {
            NBTTagCompound var8 = new NBTTagCompound();
            TileEntityBanner.setBaseColorAndPatterns(var8, var7.getDyeDamage(), (NBTTagList)null);
            NBTTagCompound var9 = new NBTTagCompound();
            var9.setTag("BlockEntityTag", var8);
            ItemStack var10 = new ItemStack(par0, 1, var7.getDyeDamage());
            var10.setTagCompound(var9);
            par2.add(var10);
        }
    }

    @Override
    public CreativeTabs getCreativeTab() {
        return CreativeTabs.tabDecorations;
    }

    private EnumDyeColor getBaseColor(ItemStack par0) {
        NBTTagCompound var2 = par0.getSubCompound("BlockEntityTag", false);
        EnumDyeColor var3 = null;
        if (var2 != null && var2.hasKey("Base")) {
            var3 = EnumDyeColor.byDyeDamage(var2.getInteger("Base"));
        } else {
            var3 = EnumDyeColor.byDyeDamage(par0.getMetadata());
        }

        return var3;
    }
}
