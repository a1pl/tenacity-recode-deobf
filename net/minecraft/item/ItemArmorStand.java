package net.minecraft.item;

import java.util.List;
import java.util.Random;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Rotations;
import net.minecraft.world.World;

public class ItemArmorStand extends Item {
    public ItemArmorStand() {
        this.setCreativeTab(CreativeTabs.tabDecorations);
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

        boolean var9 = par2.getBlockState(par3).getBlock().isReplaceable(par2, par3);
        BlockPos var10 = var9 ? par3 : par3.offset(par4);
        if (!par1.canPlayerEdit(var10, par4, par0)) {
            return false;
        }

        BlockPos var11 = var10.up();
        boolean var12 = !par2.isAirBlock(var10) && !par2.getBlockState(var10).getBlock().isReplaceable(par2, var10);
        var12 |= !par2.isAirBlock(var11) && !par2.getBlockState(var11).getBlock().isReplaceable(par2, var11);
        if (var12) {
            return false;
        }

        double var13 = var10.getX();
        double var15 = var10.getY();
        double var17 = var10.getZ();
        List var19 = par2.getEntitiesWithinAABBExcludingEntity(
            (Entity)null, AxisAlignedBB.fromBounds(var13, var15, var17, var13 + 1.0, var15 + 2.0, var17 + 1.0)
        );
        if (var19.size() > 0) {
            return false;
        }

        if (!par2.isRemote) {
            par2.setBlockToAir(var10);
            par2.setBlockToAir(var11);
            EntityArmorStand var20 = new EntityArmorStand(par2, var13 + 0.5, var15, var17 + 0.5);
            float var21 = MathHelper.floor_float(
                    (MathHelper.wrapAngleTo180_float(par1.rotationYaw - 180.0F) + 22.5F) / 45.0F
                )
                * 45.0F;
            var20.setLocationAndAngles(var13 + 0.5, var15, var17 + 0.5, var21, 0.0F);
            this.applyRandomRotations(var20, par2.rand);
            NBTTagCompound var22 = par0.getTagCompound();
            if (var22 != null && var22.hasKey("EntityTag", 10)) {
                NBTTagCompound var23 = new NBTTagCompound();
                var20.writeToNBTOptional(var23);
                var23.merge(var22.getCompoundTag("EntityTag"));
                var20.readFromNBT(var23);
            }

            par2.spawnEntityInWorld(var20);
        }

        par0.stackSize--;
        return true;
    }

    private void applyRandomRotations(EntityArmorStand par0, Random par1) {
        Rotations var3 = par0.getHeadRotation();
        float var4 = par1.nextFloat() * 5.0F;
        float var5 = par1.nextFloat() * 20.0F - 10.0F;
        Rotations var6 = new Rotations(var3.getX() + var4, var3.getY() + var5, var3.getZ());
        par0.setHeadRotation(var6);
        var3 = par0.getBodyRotation();
        var4 = par1.nextFloat() * 10.0F - 5.0F;
        var6 = new Rotations(var3.getX(), var3.getY() + var4, var3.getZ());
        par0.setBodyRotation(var6);
    }
}
