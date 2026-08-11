package net.minecraft.dispenser;

import net.minecraft.block.BlockDispenser;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IProjectile;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public abstract class BehaviorProjectileDispense extends BehaviorDefaultDispenseItem {
    @Override
    public ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
        World var3 = par0.getWorld();
        IPosition var4 = BlockDispenser.getDispensePosition(par0);
        EnumFacing var5 = BlockDispenser.getFacing(par0.getBlockMetadata());
        IProjectile var6 = this.getProjectileEntity(var3, var4);
        var6.setThrowableHeading(
            var5.getFrontOffsetX(),
            var5.getFrontOffsetY() + 0.1F,
            var5.getFrontOffsetZ(),
            this.func_82500_b(),
            this.func_82498_a()
        );
        var3.spawnEntityInWorld((Entity)var6);
        par1.splitStack(1);
        return par1;
    }

    @Override
    protected void playDispenseSound(IBlockSource par0) {
        par0.getWorld().playAuxSFX(1002, par0.getBlockPos(), 0);
    }

    protected abstract IProjectile getProjectileEntity(World par0, IPosition par1);

    protected float func_82498_a() {
        return 6.0F;
    }

    protected float func_82500_b() {
        return 1.1F;
    }
}
