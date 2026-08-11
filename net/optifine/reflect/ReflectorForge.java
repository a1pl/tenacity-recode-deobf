package net.optifine.reflect;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;

public class ReflectorForge {
    public static boolean renderFirstPersonHand(RenderGlobal par0, float par1, int par2) {
        return false;
    }

    public static InputStream getOptiFineResourceStream(String par0) {
        if (!Reflector.OptiFineClassTransformer_instance.exists()) {
            return null;
        }

        Object var1 = Reflector.getFieldValue(Reflector.OptiFineClassTransformer_instance);
        if (var1 == null) {
            return null;
        }

        if (par0.startsWith("/")) {
            par0 = par0.substring(1);
        }

        byte[] var2 = (byte[])Reflector.call(var1, Reflector.OptiFineClassTransformer_getOptiFineResource, par0);
        return var2 == null ? null : new ByteArrayInputStream(var2);
    }

    public static boolean blockHasTileEntity(IBlockState par0) {
        Block var1 = par0.getBlock();
        return var1.hasTileEntity();
    }

    public static boolean isItemDamaged(ItemStack par0) {
        return par0.isItemDamaged();
    }

    public static boolean armorHasOverlay(ItemArmor par0, ItemStack par1) {
        int var2 = par0.getColor(par1);
        return var2 != -1;
    }

    public static MapData getMapData(ItemMap par0, ItemStack par1, World par2) {
        return par0.getMapData(par1, par2);
    }

    public static String[] getForgeModIds() {
        return new String[0];
    }
}
