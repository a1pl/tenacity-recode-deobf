package net.minecraft.item;

import java.util.List;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemMonsterPlacer extends Item {
    public ItemMonsterPlacer() {
        this.setHasSubtypes(true);
        this.setCreativeTab(CreativeTabs.tabMisc);
    }

    @Override
    public String getItemStackDisplayName(ItemStack par0) {
        String var2 = ("" + StatCollector.translateToLocal(this.getUnlocalizedName() + ".name")).trim();
        String var3 = EntityList.getStringFromID(par0.getMetadata());
        if (var3 != null) {
            var2 = var2 + " " + StatCollector.translateToLocal("entity." + var3 + ".name");
        }

        return var2;
    }

    @Override
    public int getColorFromItemStack(ItemStack par0, int par1) {
        EntityList.EntityEggInfo var3 = EntityList.entityEggs.get(par0.getMetadata());
        return var3 != null ? (par1 == 0 ? var3.primaryColor : var3.secondaryColor) : 16777215;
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
        if (par2.isRemote) {
            return true;
        }

        if (!par1.canPlayerEdit(par3.offset(par4), par4, par0)) {
            return false;
        }

        IBlockState var9 = par2.getBlockState(par3);
        if (var9.getBlock() == Blocks.mob_spawner) {
            TileEntity var10 = par2.getTileEntity(par3);
            if (var10 instanceof TileEntityMobSpawner) {
                MobSpawnerBaseLogic var11 = ((TileEntityMobSpawner)var10).getSpawnerBaseLogic();
                var11.setEntityName(EntityList.getStringFromID(par0.getMetadata()));
                var10.markDirty();
                par2.markBlockForUpdate(par3);
                if (!par1.capabilities.isCreativeMode) {
                    par0.stackSize--;
                }

                return true;
            }
        }

        par3 = par3.offset(par4);
        double var14 = 0.0;
        if (par4 == EnumFacing.UP && var9 instanceof BlockFence) {
            var14 = 0.5;
        }

        Entity var12 = spawnCreature(
            par2, par0.getMetadata(), par3.getX() + 0.5, par3.getY() + var14, par3.getZ() + 0.5
        );
        if (var12 != null) {
            if (var12 instanceof EntityLivingBase && par0.hasDisplayName()) {
                var12.setCustomNameTag(par0.getDisplayName());
            }

            if (!par1.capabilities.isCreativeMode) {
                par0.stackSize--;
            }
        }

        return true;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack par0, World par1, EntityPlayer par2) {
        if (par1.isRemote) {
            return par0;
        }

        MovingObjectPosition var4 = this.getMovingObjectPositionFromPlayer(par1, par2, true);
        if (var4 == null) {
            return par0;
        }

        if (var4.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            BlockPos var5 = var4.getBlockPos();
            if (!par1.isBlockModifiable(par2, var5)) {
                return par0;
            }

            if (!par2.canPlayerEdit(var5, var4.sideHit, par0)) {
                return par0;
            }

            if (par1.getBlockState(var5).getBlock() instanceof BlockLiquid) {
                Entity var6 = spawnCreature(
                    par1, par0.getMetadata(), var5.getX() + 0.5, var5.getY() + 0.5, var5.getZ() + 0.5
                );
                if (var6 != null) {
                    if (var6 instanceof EntityLivingBase && par0.hasDisplayName()) {
                        ((EntityLiving)var6).setCustomNameTag(par0.getDisplayName());
                    }

                    if (!par2.capabilities.isCreativeMode) {
                        par0.stackSize--;
                    }

                    par2.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(this)]);
                }
            }
        }

        return par0;
    }

    public static Entity spawnCreature(World par0, int par1, double par2, double par3, double par4) {
        if (!EntityList.entityEggs.containsKey(par1)) {
            return null;
        }

        Entity var8 = null;

        for (int var9 = 0; var9 < 1; var9++) {
            var8 = EntityList.createEntityByID(par1, par0);
            if (var8 instanceof EntityLivingBase) {
                EntityLiving var10 = (EntityLiving)var8;
                var8.setLocationAndAngles(
                    par2, par4, par4, MathHelper.wrapAngleTo180_float(par0.rand.nextFloat() * 360.0F), 0.0F
                );
                var10.rotationYawHead = var10.rotationYaw;
                var10.renderYawOffset = var10.rotationYaw;
                var10.onInitialSpawn(par0.getDifficultyForLocation(new BlockPos(var10)), (IEntityLivingData)null);
                par0.spawnEntityInWorld(var8);
                var10.playLivingSound();
            }
        }

        return var8;
    }

    @Override
    public void getSubItems(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (EntityList.EntityEggInfo var5 : EntityList.entityEggs.values()) {
            par2.add(new ItemStack(par0, 1, var5.spawnedID));
        }
    }
}
