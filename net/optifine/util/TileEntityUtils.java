package net.optifine.util;

import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityBrewingStand;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.IWorldNameable;
import net.optifine.reflect.Reflector;

public class TileEntityUtils {
    public static String getTileEntityName(IBlockAccess par0, BlockPos par1) {
        TileEntity var2 = par0.getTileEntity(par1);
        return getTileEntityName(var2);
    }

    public static String getTileEntityName(TileEntity par0) {
        if (!(par0 instanceof IWorldNameable)) {
            return null;
        }

        IWorldNameable var1 = (IWorldNameable)par0;
        updateTileEntityName(par0);
        return !var1.hasCustomName() ? null : var1.getName();
    }

    public static void updateTileEntityName(TileEntity par0) {
        BlockPos var1 = par0.getPos();
        String var2 = getTileEntityRawName(par0);
        if (var2 == null) {
            String var3 = getServerTileEntityRawName(var1);
            var3 = Config.normalize(var3);
            setTileEntityRawName(par0, var3);
        }
    }

    public static String getServerTileEntityRawName(BlockPos par0) {
        TileEntity var1 = IntegratedServerUtils.getTileEntity(par0);
        return var1 == null ? null : getTileEntityRawName(var1);
    }

    public static String getTileEntityRawName(TileEntity par0) {
        if (par0 instanceof TileEntityBeacon) {
            return (String)Reflector.getFieldValue(par0, Reflector.TileEntityBeacon_customName);
        }

        if (par0 instanceof TileEntityBrewingStand) {
            return (String)Reflector.getFieldValue(par0, Reflector.TileEntityBrewingStand_customName);
        }

        if (par0 instanceof TileEntityEnchantmentTable) {
            return (String)Reflector.getFieldValue(par0, Reflector.TileEntityEnchantmentTable_customName);
        }

        if (par0 instanceof TileEntityFurnace) {
            return (String)Reflector.getFieldValue(par0, Reflector.TileEntityFurnace_customName);
        }

        if (par0 instanceof IWorldNameable) {
            IWorldNameable var1 = (IWorldNameable)par0;
            if (var1.hasCustomName()) {
                return var1.getName();
            }
        }

        return null;
    }

    public static boolean setTileEntityRawName(TileEntity par0, String par1) {
        if (par0 instanceof TileEntityBeacon) {
            return Reflector.setFieldValue(par0, Reflector.TileEntityBeacon_customName, par1);
        } else if (par0 instanceof TileEntityBrewingStand) {
            return Reflector.setFieldValue(par0, Reflector.TileEntityBrewingStand_customName, par1);
        } else if (par0 instanceof TileEntityEnchantmentTable) {
            return Reflector.setFieldValue(par0, Reflector.TileEntityEnchantmentTable_customName, par1);
        } else if (par0 instanceof TileEntityFurnace) {
            return Reflector.setFieldValue(par0, Reflector.TileEntityFurnace_customName, par1);
        } else if (par0 instanceof TileEntityChest) {
            ((TileEntityChest)par0).setCustomName(par1);
            return true;
        } else if (par0 instanceof TileEntityDispenser) {
            ((TileEntityDispenser)par0).setCustomName(par1);
            return true;
        } else if (par0 instanceof TileEntityHopper) {
            ((TileEntityHopper)par0).setCustomName(par1);
            return true;
        } else {
            return false;
        }
    }
}
