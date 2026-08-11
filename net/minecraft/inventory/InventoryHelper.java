package net.minecraft.inventory;

import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class InventoryHelper {
    private static final Random RANDOM = new Random();

    public static void dropInventoryItems(World par0, BlockPos par1, IInventory par2) {
        dropInventoryItems(par0, par1.getX(), par1.getY(), par1.getZ(), par2);
    }

    public static void dropInventoryItems(World par0, Entity par1, IInventory par2) {
        dropInventoryItems(par0, par1.posX, par1.posY, par1.posZ, par2);
    }

    private static void dropInventoryItems(World par0, double par1, double par2, double par3, IInventory par4) {
        for (int var8 = 0; var8 < par4.getSizeInventory(); var8++) {
            ItemStack var9 = par4.getStackInSlot(var8);
            if (var9 != null) {
                spawnItemStack(par0, par1, par3, par3, var9);
            }
        }
    }

    private static void spawnItemStack(World par0, double par1, double par2, double par3, ItemStack par4) {
        float var8 = RANDOM.nextFloat() * 0.8F + 0.1F;
        float var9 = RANDOM.nextFloat() * 0.8F + 0.1F;
        float var10 = RANDOM.nextFloat() * 0.8F + 0.1F;

        while (par4.stackSize > 0) {
            int var11 = RANDOM.nextInt(21) + 10;
            if (var11 > par4.stackSize) {
                var11 = par4.stackSize;
            }

            par4.stackSize -= var11;
            EntityItem var12 = new EntityItem(
                par0, par1 + var8, par3 + var9, par3 + var10, new ItemStack(par4.getItem(), var11, par4.getMetadata())
            );
            if (par4.hasTagCompound()) {
                var12.getEntityItem().setTagCompound((NBTTagCompound)par4.getTagCompound().copy());
            }

            float var13 = 0.05F;
            var12.motionX = RANDOM.nextGaussian() * var13;
            var12.motionY = RANDOM.nextGaussian() * var13 + 0.2F;
            var12.motionZ = RANDOM.nextGaussian() * var13;
            par0.spawnEntityInWorld(var12);
        }
    }
}
