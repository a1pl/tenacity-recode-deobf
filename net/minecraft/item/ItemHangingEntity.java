package net.minecraft.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityHanging;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemHangingEntity extends Item {
    private final Class<? extends EntityHanging> hangingEntityClass;

    public ItemHangingEntity(Class<? extends EntityHanging> par0) {
        this.hangingEntityClass = par0;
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

        if (par4 == EnumFacing.UP) {
            return false;
        }

        BlockPos var9 = par3.offset(par4);
        if (!par1.canPlayerEdit(var9, par4, par0)) {
            return false;
        }

        EntityHanging var10 = this.createEntity(par2, var9, par4);
        if (var10 != null && var10.onValidSurface()) {
            if (!par2.isRemote) {
                par2.spawnEntityInWorld(var10);
            }

            par0.stackSize--;
        }

        return true;
    }

    private EntityHanging createEntity(World par0, BlockPos par1, EnumFacing par2) {
        return this.hangingEntityClass == EntityPainting.class
            ? new EntityPainting(par0, par1, par2)
            : (this.hangingEntityClass == EntityItemFrame.class ? new EntityItemFrame(par0, par1, par2) : null);
    }
}
