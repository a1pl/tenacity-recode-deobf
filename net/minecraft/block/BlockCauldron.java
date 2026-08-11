package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBanner;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockCauldron extends Block {
    public static final PropertyInteger LEVEL = PropertyInteger.create("level", 0, 3);

    public BlockCauldron() {
        super(Material.iron, MapColor.stoneColor);
        this.setDefaultState(this.blockState.getBaseState().withProperty(LEVEL, 0));
    }

    @Override
    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.3125F, 1.0F);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        float var7 = 0.125F;
        this.setBlockBounds(0.0F, 0.0F, 0.0F, var7, 1.0F, 1.0F);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var7);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        this.setBlockBounds(1.0F - var7, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        this.setBlockBounds(0.0F, 0.0F, 1.0F - var7, 1.0F, 1.0F, 1.0F);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        this.setBlockBoundsForItemRender();
    }

    @Override
    public void setBlockBoundsForItemRender() {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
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
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, IBlockState par2, Entity par3) {
        int var5 = par2.getValue(LEVEL);
        float var6 = par1.getY() + (6.0F + 3 * var5) / 16.0F;
        if (!par0.isRemote && par3.isBurning() && var5 > 0 && par3.getEntityBoundingBox().minY <= var6) {
            par3.extinguish();
            this.setWaterLevel(par0, par1, par2, var5 - 1);
        }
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

        ItemStack var9 = par3.inventory.getCurrentItem();
        if (var9 == null) {
            return true;
        }

        int var10 = par2.getValue(LEVEL);
        Item var11 = var9.getItem();
        if (var11 == Items.water_bucket) {
            if (var10 < 3) {
                if (!par3.capabilities.isCreativeMode) {
                    par3.inventory.setInventorySlotContents(par3.inventory.currentItem, new ItemStack(Items.bucket));
                }

                par3.triggerAchievement(StatList.field_181725_I);
                this.setWaterLevel(par0, par1, par2, 3);
            }

            return true;
        } else if (var11 == Items.glass_bottle) {
            if (var10 > 0) {
                if (!par3.capabilities.isCreativeMode) {
                    ItemStack var14 = new ItemStack(Items.potionitem, 1, 0);
                    if (!par3.inventory.addItemStackToInventory(var14)) {
                        par0.spawnEntityInWorld(
                            new EntityItem(par0, par1.getX() + 0.5, par1.getY() + 1.5, par1.getZ() + 0.5, var14)
                        );
                    } else if (par3 instanceof EntityPlayerMP) {
                        ((EntityPlayerMP)par3).sendContainerToPlayer(par3.inventoryContainer);
                    }

                    par3.triggerAchievement(StatList.field_181726_J);
                    var9.stackSize--;
                    if (var9.stackSize <= 0) {
                        par3.inventory.setInventorySlotContents(par3.inventory.currentItem, (ItemStack)null);
                    }
                }

                this.setWaterLevel(par0, par1, par2, var10 - 1);
            }

            return true;
        } else {
            if (var10 > 0 && var11 instanceof ItemArmor) {
                ItemArmor var12 = (ItemArmor)var11;
                if (var12.getArmorMaterial() == ItemArmor.ArmorMaterial.LEATHER && var12.hasColor(var9)) {
                    var12.removeColor(var9);
                    this.setWaterLevel(par0, par1, par2, var10 - 1);
                    par3.triggerAchievement(StatList.field_181727_K);
                    return true;
                }
            }

            if (var10 > 0 && var11 instanceof ItemBanner && TileEntityBanner.getPatterns(var9) > 0) {
                ItemStack var13 = var9.copy();
                var13.stackSize = 1;
                TileEntityBanner.removeBannerData(var13);
                if (var9.stackSize <= 1 && !par3.capabilities.isCreativeMode) {
                    par3.inventory.setInventorySlotContents(par3.inventory.currentItem, var13);
                } else {
                    if (!par3.inventory.addItemStackToInventory(var13)) {
                        par0.spawnEntityInWorld(
                            new EntityItem(par0, par1.getX() + 0.5, par1.getY() + 1.5, par1.getZ() + 0.5, var13)
                        );
                    } else if (par3 instanceof EntityPlayerMP) {
                        ((EntityPlayerMP)par3).sendContainerToPlayer(par3.inventoryContainer);
                    }

                    par3.triggerAchievement(StatList.field_181728_L);
                    if (!par3.capabilities.isCreativeMode) {
                        var9.stackSize--;
                    }
                }

                if (!par3.capabilities.isCreativeMode) {
                    this.setWaterLevel(par0, par1, par2, var10 - 1);
                }

                return true;
            } else {
                return false;
            }
        }
    }

    public void setWaterLevel(World par0, BlockPos par1, IBlockState par2, int par3) {
        par0.setBlockState(par1, par2.withProperty(LEVEL, MathHelper.clamp_int(par3, 0, 3)), 2);
        par0.updateComparatorOutputLevel(par1, this);
    }

    @Override
    public void fillWithRain(World par0, BlockPos par1) {
        if (par0.rand.nextInt(20) == 1) {
            IBlockState var3 = par0.getBlockState(par1);
            if (var3.getValue(LEVEL) < 3) {
                par0.setBlockState(par1, var3.cycleProperty(LEVEL), 2);
            }
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.cauldron;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Items.cauldron;
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World par0, BlockPos par1) {
        return par0.getBlockState(par1).getValue(LEVEL);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(LEVEL, par0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(LEVEL);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, LEVEL);
    }
}
