package net.optifine;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiRepair;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.gui.inventory.GuiScreenHorseInventory;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.entity.Entity;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.optifine.override.PlayerControllerOF;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;

public class CustomGuis {
    private static Minecraft mc = Config.getMinecraft();
    private static PlayerControllerOF playerControllerOF = null;
    private static CustomGuiProperties[][] guiProperties = (CustomGuiProperties[][])null;
    public static boolean isChristmas = isChristmas();

    public static ResourceLocation getTextureLocation(ResourceLocation par0) {
        if (guiProperties == null) {
            return par0;
        }

        GuiScreen var1 = mc.currentScreen;
        if (!(var1 instanceof GuiContainer)) {
            return par0;
        }

        if (!par0.getResourceDomain().equals("minecraft") || !par0.getResourcePath().startsWith("textures/gui/")) {
            return par0;
        }

        if (playerControllerOF == null) {
            return par0;
        }

        WorldClient var2 = mc.theWorld;
        if (var2 == null) {
            return par0;
        }

        if (var1 instanceof GuiContainerCreative) {
            return getTexturePos(
                CustomGuiProperties.EnumContainer.CREATIVE, mc.thePlayer.getPosition(), var2, par0, var1
            );
        }

        if (var1 instanceof GuiInventory) {
            return getTexturePos(
                CustomGuiProperties.EnumContainer.INVENTORY, mc.thePlayer.getPosition(), var2, par0, var1
            );
        }

        BlockPos var3 = playerControllerOF.getLastClickBlockPos();
        if (var3 != null) {
            if (var1 instanceof GuiRepair) {
                return getTexturePos(CustomGuiProperties.EnumContainer.ANVIL, var3, var2, par0, var1);
            }

            if (var1 instanceof GuiBeacon) {
                return getTexturePos(CustomGuiProperties.EnumContainer.BEACON, var3, var2, par0, var1);
            }

            if (var1 instanceof GuiBrewingStand) {
                return getTexturePos(CustomGuiProperties.EnumContainer.BREWING_STAND, var3, var2, par0, var1);
            }

            if (var1 instanceof GuiChest) {
                return getTexturePos(CustomGuiProperties.EnumContainer.CHEST, var3, var2, par0, var1);
            }

            if (var1 instanceof GuiCrafting) {
                return getTexturePos(CustomGuiProperties.EnumContainer.CRAFTING, var3, var2, par0, var1);
            }

            if (var1 instanceof GuiDispenser) {
                return getTexturePos(CustomGuiProperties.EnumContainer.DISPENSER, var3, var2, par0, var1);
            }

            if (var1 instanceof GuiEnchantment) {
                return getTexturePos(CustomGuiProperties.EnumContainer.ENCHANTMENT, var3, var2, par0, var1);
            }

            if (var1 instanceof GuiFurnace) {
                return getTexturePos(CustomGuiProperties.EnumContainer.FURNACE, var3, var2, par0, var1);
            }

            if (var1 instanceof GuiHopper) {
                return getTexturePos(CustomGuiProperties.EnumContainer.HOPPER, var3, var2, par0, var1);
            }
        }

        Entity var4 = playerControllerOF.getLastClickEntity();
        if (var4 != null) {
            if (var1 instanceof GuiScreenHorseInventory) {
                return getTextureEntity(CustomGuiProperties.EnumContainer.HORSE, var4, var2, par0);
            }

            if (var1 instanceof GuiMerchant) {
                return getTextureEntity(CustomGuiProperties.EnumContainer.VILLAGER, var4, var2, par0);
            }
        }

        return par0;
    }

    private static ResourceLocation getTexturePos(
        CustomGuiProperties.EnumContainer par0, BlockPos par1, IBlockAccess par2, ResourceLocation par3, GuiScreen par4
    ) {
        CustomGuiProperties[] var5 = guiProperties[par0.ordinal()];
        if (var5 == null) {
            return par3;
        }

        for (int var6 = 0; var6 < var5.length; var6++) {
            CustomGuiProperties var7 = var5[var6];
            if (var7.matchesPos(par0, par1, par2, par4)) {
                return var7.getTextureLocation(par3);
            }
        }

        return par3;
    }

    private static ResourceLocation getTextureEntity(
        CustomGuiProperties.EnumContainer par0, Entity par1, IBlockAccess par2, ResourceLocation par3
    ) {
        CustomGuiProperties[] var4 = guiProperties[par0.ordinal()];
        if (var4 == null) {
            return par3;
        }

        for (int var5 = 0; var5 < var4.length; var5++) {
            CustomGuiProperties var6 = var4[var5];
            if (var6.matchesEntity(par0, par1, par2)) {
                return var6.getTextureLocation(par3);
            }
        }

        return par3;
    }

    public static void update() {
        guiProperties = (CustomGuiProperties[][])null;
        if (Config.isCustomGuis()) {
            ArrayList var0 = new ArrayList();
            IResourcePack[] var1 = Config.getResourcePacks();

            for (int var2 = var1.length - 1; var2 >= 0; var2--) {
                IResourcePack var3 = var1[var2];
                update(var3, var0);
            }

            guiProperties = propertyListToArray(var0);
        }
    }

    private static CustomGuiProperties[][] propertyListToArray(List<List<CustomGuiProperties>> par0) {
        if (par0.isEmpty()) {
            return (CustomGuiProperties[][])null;
        }

        CustomGuiProperties[][] var1 = new CustomGuiProperties[CustomGuiProperties.EnumContainer.VALUES.length][];

        for (int var2 = 0; var2 < var1.length; var2++) {
            if (par0.size() > var2) {
                List var3 = (List)par0.get(var2);
                if (var3 != null) {
                    CustomGuiProperties[] var4 = var3.toArray(new CustomGuiProperties[var3.size()]);
                    var1[var2] = var4;
                }
            }
        }

        return var1;
    }

    private static void update(IResourcePack par0, List<List<CustomGuiProperties>> par1) {
        String[] var2 = ResUtils.collectFiles(par0, "optifine/gui/container/", ".properties", (String[])null);
        Arrays.sort(var2);

        for (int var3 = 0; var3 < var2.length; var3++) {
            String var4 = var2[var3];
            Config.dbg("CustomGuis: " + var4);

            try {
                ResourceLocation var5 = new ResourceLocation(var4);
                InputStream var6 = par0.getInputStream(var5);
                if (var6 == null) {
                    Config.warn("CustomGuis file not found: " + var4);
                } else {
                    PropertiesOrdered var7 = new PropertiesOrdered();
                    var7.load(var6);
                    var6.close();
                    CustomGuiProperties var8 = new CustomGuiProperties(var7, var4);
                    if (var8.isValid(var4)) {
                        addToList(var8, par1);
                    }
                }
            } catch (FileNotFoundException var9) {
                Config.warn("CustomGuis file not found: " + var4);
            } catch (Exception var10) {
                var10.printStackTrace();
            }
        }
    }

    private static void addToList(CustomGuiProperties par0, List<List<CustomGuiProperties>> par1) {
        if (par0.getContainer() == null) {
            warn("Invalid container: " + par0.getContainer());
        } else {
            int var2 = par0.getContainer().ordinal();

            while (par1.size() <= var2) {
                par1.add(null);
            }

            List var3 = (List)par1.get(var2);
            if (var3 == null) {
                var3 = new ArrayList();
                par1.set(var2, var3);
            }

            var3.add(par0);
        }
    }

    public static PlayerControllerOF getPlayerControllerOF() {
        return playerControllerOF;
    }

    public static void setPlayerControllerOF(PlayerControllerOF par0) {
    }

    private static boolean isChristmas() {
        Calendar var0 = Calendar.getInstance();
        return var0.get(2) + 1 == 12 && var0.get(5) >= 24 && var0.get(5) <= 26;
    }

    private static void warn(String par0) {
        Config.warn("[CustomGuis] " + par0);
    }
}
