package net.minecraft.item;

import com.mojang.authlib.GameProfile;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemSkull extends Item {
    private static final String[] skullTypes = new String[]{"skeleton", "wither", "zombie", "char", "creeper"};

    public ItemSkull() {
        this.setCreativeTab(CreativeTabs.tabDecorations);
        this.setMaxDamage(0);
        this.setHasSubtypes(true);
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

        IBlockState var9 = par2.getBlockState(par3);
        Block var10 = var9.getBlock();
        boolean var11 = var10.isReplaceable(par2, par3);
        if (!var11) {
            if (!par2.getBlockState(par3).getBlock().getMaterial().isSolid()) {
                return false;
            }

            par3 = par3.offset(par4);
        }

        if (!par1.canPlayerEdit(par3, par4, par0)) {
            return false;
        }

        if (!Blocks.skull.canPlaceBlockAt(par2, par3)) {
            return false;
        }

        if (!par2.isRemote) {
            par2.setBlockState(par3, Blocks.skull.getDefaultState().withProperty(BlockSkull.FACING, par4), 3);
            int var12 = 0;
            if (par4 == EnumFacing.UP) {
                var12 = MathHelper.floor_double(par1.rotationYaw * 16.0F / 360.0F + 0.5) & 15;
            }

            TileEntity var13 = par2.getTileEntity(par3);
            if (var13 instanceof TileEntitySkull) {
                TileEntitySkull var14 = (TileEntitySkull)var13;
                if (par0.getMetadata() == 3) {
                    GameProfile var15 = null;
                    if (par0.hasTagCompound()) {
                        NBTTagCompound var16 = par0.getTagCompound();
                        if (var16.hasKey("SkullOwner", 10)) {
                            var15 = NBTUtil.readGameProfileFromNBT(var16.getCompoundTag("SkullOwner"));
                        } else if (var16.hasKey("SkullOwner", 8) && var16.getString("SkullOwner").length() > 0) {
                            var15 = new GameProfile((UUID)null, var16.getString("SkullOwner"));
                        }
                    }

                    var14.setPlayerProfile(var15);
                } else {
                    var14.setType(par0.getMetadata());
                }

                var14.setSkullRotation(var12);
                Blocks.skull.checkWitherSpawn(par2, par3, var14);
            }

            par0.stackSize--;
        }

        return true;
    }

    @Override
    public void getSubItems(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (int var4 = 0; var4 < skullTypes.length; var4++) {
            par2.add(new ItemStack(par0, 1, var4));
        }
    }

    @Override
    public int getMetadata(int par0) {
        return par0;
    }

    @Override
    public String getUnlocalizedName(ItemStack par0) {
        int var2 = par0.getMetadata();
        if (var2 < 0 || var2 >= skullTypes.length) {
            var2 = 0;
        }

        return super.getUnlocalizedName() + "." + skullTypes[var2];
    }

    @Override
    public String getItemStackDisplayName(ItemStack par0) {
        if (par0.getMetadata() == 3 && par0.hasTagCompound()) {
            if (par0.getTagCompound().hasKey("SkullOwner", 8)) {
                return StatCollector.translateToLocalFormatted(
                    "item.skull.player.name", par0.getTagCompound().getString("SkullOwner")
                );
            }

            if (par0.getTagCompound().hasKey("SkullOwner", 10)) {
                NBTTagCompound var2 = par0.getTagCompound().getCompoundTag("SkullOwner");
                if (var2.hasKey("Name", 8)) {
                    return StatCollector.translateToLocalFormatted("item.skull.player.name", var2.getString("Name"));
                }
            }
        }

        return super.getItemStackDisplayName(par0);
    }

    @Override
    public boolean updateItemStackNBT(NBTTagCompound par0) {
        super.updateItemStackNBT(par0);
        if (par0.hasKey("SkullOwner", 8) && par0.getString("SkullOwner").length() > 0) {
            GameProfile var2 = new GameProfile((UUID)null, par0.getString("SkullOwner"));
            var2 = TileEntitySkull.updateGameprofile(var2);
            par0.setTag("SkullOwner", NBTUtil.writeGameProfile(new NBTTagCompound(), var2));
            return true;
        } else {
            return false;
        }
    }
}
