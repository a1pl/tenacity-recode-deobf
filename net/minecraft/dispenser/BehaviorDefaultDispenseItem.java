package net.minecraft.dispenser;

import net.minecraft.block.BlockDispenser;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BehaviorDefaultDispenseItem implements IBehaviorDispenseItem {
    @Override
    public final ItemStack dispense(IBlockSource par0, ItemStack par1) {
        ItemStack var3 = this.dispenseStack(par0, par1);
        this.playDispenseSound(par0);
        this.spawnDispenseParticles(par0, BlockDispenser.getFacing(par0.getBlockMetadata()));
        return var3;
    }

    protected ItemStack dispenseStack(IBlockSource par0, ItemStack par1) {
        EnumFacing var3 = BlockDispenser.getFacing(par0.getBlockMetadata());
        IPosition var4 = BlockDispenser.getDispensePosition(par0);
        ItemStack var5 = par1.splitStack(1);
        doDispense(par0.getWorld(), var5, 6, var3, var4);
        return par1;
    }

    public static void doDispense(World par0, ItemStack par1, int par2, EnumFacing par3, IPosition par4) {
        double var5 = par4.getX();
        double var7 = par4.getY();
        double var9 = par4.getZ();
        if (par3.getAxis() == EnumFacing.Axis.Y) {
            var7 -= 0.125;
        } else {
            var7 -= 0.15625;
        }

        EntityItem var11 = new EntityItem(par0, var5, var7, var9, par1);
        double var12 = par0.rand.nextDouble() * 0.1 + 0.2;
        var11.motionX = par3.getFrontOffsetX() * var12;
        var11.motionY = 0.2F;
        var11.motionZ = par3.getFrontOffsetZ() * var12;
        var11.motionX = var11.motionX + par0.rand.nextGaussian() * 0.0075F * par2;
        var11.motionY = var11.motionY + par0.rand.nextGaussian() * 0.0075F * par2;
        var11.motionZ = var11.motionZ + par0.rand.nextGaussian() * 0.0075F * par2;
        par0.spawnEntityInWorld(var11);
    }

    protected void playDispenseSound(IBlockSource par0) {
        par0.getWorld().playAuxSFX(1000, par0.getBlockPos(), 0);
    }

    protected void spawnDispenseParticles(IBlockSource par0, EnumFacing par1) {
        par0.getWorld().playAuxSFX(2000, par0.getBlockPos(), this.func_82488_a(par1));
    }

    private int func_82488_a(EnumFacing par0) {
        return par0.getFrontOffsetX() + 1 + (par0.getFrontOffsetZ() + 1) * 3;
    }
}
