package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFence;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemLead extends Item {
    public ItemLead() {
        this.setCreativeTab(CreativeTabs.tabTools);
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
        Block var9 = par2.getBlockState(par3).getBlock();
        if (var9 instanceof BlockFence) {
            if (par2.isRemote) {
                return true;
            }

            attachToFence(par1, par2, par3);
            return true;
        } else {
            return false;
        }
    }

    public static boolean attachToFence(EntityPlayer par0, World par1, BlockPos par2) {
        EntityLeashKnot var3 = EntityLeashKnot.getKnotForPosition(par1, par2);
        boolean var4 = false;
        double var5 = 7.0;
        int var7 = par2.getX();
        int var8 = par2.getY();
        int var9 = par2.getZ();

        for (EntityLiving var11 : par1.getEntitiesWithinAABB(
            EntityLiving.class,
            new AxisAlignedBB(var7 - var5, var8 - var5, var9 - var5, var7 + var5, var8 + var5, var9 + var5)
        )) {
            if (var11.getLeashed() && var11.getLeashedToEntity() == par0) {
                if (var3 == null) {
                    var3 = EntityLeashKnot.createKnot(par1, par2);
                }

                var11.setLeashedToEntity(var3, true);
                var4 = true;
            }
        }

        return var4;
    }
}
