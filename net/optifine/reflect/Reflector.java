package net.optifine.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.client.model.ModelBanner;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBat;
import net.minecraft.client.model.ModelBlaze;
import net.minecraft.client.model.ModelBook;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.model.ModelDragon;
import net.minecraft.client.model.ModelEnderCrystal;
import net.minecraft.client.model.ModelEnderMite;
import net.minecraft.client.model.ModelGhast;
import net.minecraft.client.model.ModelGuardian;
import net.minecraft.client.model.ModelHorse;
import net.minecraft.client.model.ModelHumanoidHead;
import net.minecraft.client.model.ModelLeashKnot;
import net.minecraft.client.model.ModelMagmaCube;
import net.minecraft.client.model.ModelOcelot;
import net.minecraft.client.model.ModelRabbit;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSign;
import net.minecraft.client.model.ModelSilverfish;
import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.client.model.ModelSlime;
import net.minecraft.client.model.ModelSquid;
import net.minecraft.client.model.ModelWitch;
import net.minecraft.client.model.ModelWither;
import net.minecraft.client.model.ModelWolf;
import net.minecraft.client.multiplayer.ChunkProviderClient;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.entity.RenderBoat;
import net.minecraft.client.renderer.entity.RenderLeashKnot;
import net.minecraft.client.renderer.entity.RenderMinecart;
import net.minecraft.client.renderer.tileentity.RenderEnderCrystal;
import net.minecraft.client.renderer.tileentity.RenderWitherSkull;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityChestRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityEnchantmentTableRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityEnderChestRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySignRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityBrewingStand;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.util.LongHashMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IWorldNameable;
import net.optifine.Log;
import net.optifine.util.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Reflector {
    private static final Logger LOGGER = LogManager.getLogger();
    public static ReflectorMethod ForgeHooksClient_applyTransform;
    private static final boolean logForge = logEntry("*** Reflector Forge ***");
    private static final boolean logVanilla = logEntry("*** Reflector Vanilla ***");
    public static ReflectorClass ChunkProviderClient = new ReflectorClass(ChunkProviderClient.class);
    public static ReflectorField ChunkProviderClient_chunkMapping = new ReflectorField(
        ChunkProviderClient, LongHashMap.class
    );
    public static ReflectorClass EntityVillager = new ReflectorClass(EntityVillager.class);
    public static ReflectorField EntityVillager_careerId = new ReflectorField(
        new FieldLocatorTypes(
            EntityVillager.class,
            new Class[0],
            int.class,
            new Class[]{int.class, boolean.class, boolean.class, InventoryBasic.class},
            "EntityVillager.careerId"
        )
    );
    public static ReflectorField EntityVillager_careerLevel = new ReflectorField(
        new FieldLocatorTypes(
            EntityVillager.class,
            new Class[]{int.class},
            int.class,
            new Class[]{boolean.class, boolean.class, InventoryBasic.class},
            "EntityVillager.careerLevel"
        )
    );
    public static ReflectorClass GuiBeacon = new ReflectorClass(GuiBeacon.class);
    public static ReflectorField GuiBeacon_tileBeacon = new ReflectorField(GuiBeacon, IInventory.class);
    public static ReflectorClass GuiBrewingStand = new ReflectorClass(GuiBrewingStand.class);
    public static ReflectorField GuiBrewingStand_tileBrewingStand = new ReflectorField(
        GuiBrewingStand, IInventory.class
    );
    public static ReflectorClass GuiChest = new ReflectorClass(GuiChest.class);
    public static ReflectorField GuiChest_lowerChestInventory = new ReflectorField(GuiChest, IInventory.class, 1);
    public static ReflectorClass GuiEnchantment = new ReflectorClass(GuiEnchantment.class);
    public static ReflectorField GuiEnchantment_nameable = new ReflectorField(GuiEnchantment, IWorldNameable.class);
    public static ReflectorClass GuiFurnace = new ReflectorClass(GuiFurnace.class);
    public static ReflectorField GuiFurnace_tileFurnace = new ReflectorField(GuiFurnace, IInventory.class);
    public static ReflectorClass GuiHopper = new ReflectorClass(GuiHopper.class);
    public static ReflectorField GuiHopper_hopperInventory = new ReflectorField(GuiHopper, IInventory.class, 1);
    public static ReflectorClass GuiMainMenu = new ReflectorClass(GuiMainMenu.class);
    public static ReflectorField GuiMainMenu_splashText = new ReflectorField(GuiMainMenu, String.class);
    public static ReflectorClass Minecraft = new ReflectorClass(Minecraft.class);
    public static ReflectorField Minecraft_defaultResourcePack = new ReflectorField(
        Minecraft, DefaultResourcePack.class
    );
    public static ReflectorClass ModelHumanoidHead = new ReflectorClass(ModelHumanoidHead.class);
    public static ReflectorField ModelHumanoidHead_head = new ReflectorField(ModelHumanoidHead, ModelRenderer.class);
    public static ReflectorClass ModelBat = new ReflectorClass(ModelBat.class);
    public static ReflectorFields ModelBat_ModelRenderers = new ReflectorFields(ModelBat, ModelRenderer.class, 6);
    public static ReflectorClass ModelBlaze = new ReflectorClass(ModelBlaze.class);
    public static ReflectorField ModelBlaze_blazeHead = new ReflectorField(ModelBlaze, ModelRenderer.class);
    public static ReflectorField ModelBlaze_blazeSticks = new ReflectorField(ModelBlaze, ModelRenderer[].class);
    public static ReflectorClass ModelBlock = new ReflectorClass(ModelBlock.class);
    public static ReflectorField ModelBlock_parentLocation = new ReflectorField(ModelBlock, ResourceLocation.class);
    public static ReflectorField ModelBlock_textures = new ReflectorField(ModelBlock, Map.class);
    public static ReflectorClass ModelDragon = new ReflectorClass(ModelDragon.class);
    public static ReflectorFields ModelDragon_ModelRenderers = new ReflectorFields(ModelDragon, ModelRenderer.class, 12);
    public static ReflectorClass ModelEnderCrystal = new ReflectorClass(ModelEnderCrystal.class);
    public static ReflectorFields ModelEnderCrystal_ModelRenderers = new ReflectorFields(
        ModelEnderCrystal, ModelRenderer.class, 3
    );
    public static ReflectorClass RenderEnderCrystal = new ReflectorClass(RenderEnderCrystal.class);
    public static ReflectorField RenderEnderCrystal_modelEnderCrystal = new ReflectorField(
        RenderEnderCrystal, ModelBase.class, 0
    );
    public static ReflectorClass ModelEnderMite = new ReflectorClass(ModelEnderMite.class);
    public static ReflectorField ModelEnderMite_bodyParts = new ReflectorField(ModelEnderMite, ModelRenderer[].class);
    public static ReflectorClass ModelGhast = new ReflectorClass(ModelGhast.class);
    public static ReflectorField ModelGhast_body = new ReflectorField(ModelGhast, ModelRenderer.class);
    public static ReflectorField ModelGhast_tentacles = new ReflectorField(ModelGhast, ModelRenderer[].class);
    public static ReflectorClass ModelGuardian = new ReflectorClass(ModelGuardian.class);
    public static ReflectorField ModelGuardian_body = new ReflectorField(ModelGuardian, ModelRenderer.class, 0);
    public static ReflectorField ModelGuardian_eye = new ReflectorField(ModelGuardian, ModelRenderer.class, 1);
    public static ReflectorField ModelGuardian_spines = new ReflectorField(ModelGuardian, ModelRenderer[].class, 0);
    public static ReflectorField ModelGuardian_tail = new ReflectorField(ModelGuardian, ModelRenderer[].class, 1);
    public static ReflectorClass ModelHorse = new ReflectorClass(ModelHorse.class);
    public static ReflectorFields ModelHorse_ModelRenderers = new ReflectorFields(ModelHorse, ModelRenderer.class, 39);
    public static ReflectorClass RenderLeashKnot = new ReflectorClass(RenderLeashKnot.class);
    public static ReflectorField RenderLeashKnot_leashKnotModel = new ReflectorField(
        RenderLeashKnot, ModelLeashKnot.class
    );
    public static ReflectorClass ModelMagmaCube = new ReflectorClass(ModelMagmaCube.class);
    public static ReflectorField ModelMagmaCube_core = new ReflectorField(ModelMagmaCube, ModelRenderer.class);
    public static ReflectorField ModelMagmaCube_segments = new ReflectorField(ModelMagmaCube, ModelRenderer[].class);
    public static ReflectorClass ModelOcelot = new ReflectorClass(ModelOcelot.class);
    public static ReflectorFields ModelOcelot_ModelRenderers = new ReflectorFields(ModelOcelot, ModelRenderer.class, 8);
    public static ReflectorClass ModelRabbit = new ReflectorClass(ModelRabbit.class);
    public static ReflectorFields ModelRabbit_renderers = new ReflectorFields(ModelRabbit, ModelRenderer.class, 12);
    public static ReflectorClass ModelSilverfish = new ReflectorClass(ModelSilverfish.class);
    public static ReflectorField ModelSilverfish_bodyParts = new ReflectorField(
        ModelSilverfish, ModelRenderer[].class, 0
    );
    public static ReflectorField ModelSilverfish_wingParts = new ReflectorField(
        ModelSilverfish, ModelRenderer[].class, 1
    );
    public static ReflectorClass ModelSlime = new ReflectorClass(ModelSlime.class);
    public static ReflectorFields ModelSlime_ModelRenderers = new ReflectorFields(ModelSlime, ModelRenderer.class, 4);
    public static ReflectorClass ModelSquid = new ReflectorClass(ModelSquid.class);
    public static ReflectorField ModelSquid_body = new ReflectorField(ModelSquid, ModelRenderer.class);
    public static ReflectorField ModelSquid_tentacles = new ReflectorField(ModelSquid, ModelRenderer[].class);
    public static ReflectorClass ModelWitch = new ReflectorClass(ModelWitch.class);
    public static ReflectorField ModelWitch_mole = new ReflectorField(ModelWitch, ModelRenderer.class, 0);
    public static ReflectorField ModelWitch_hat = new ReflectorField(ModelWitch, ModelRenderer.class, 1);
    public static ReflectorClass ModelWither = new ReflectorClass(ModelWither.class);
    public static ReflectorField ModelWither_bodyParts = new ReflectorField(ModelWither, ModelRenderer[].class, 0);
    public static ReflectorField ModelWither_heads = new ReflectorField(ModelWither, ModelRenderer[].class, 1);
    public static ReflectorClass ModelWolf = new ReflectorClass(ModelWolf.class);
    public static ReflectorField ModelWolf_tail = new ReflectorField(ModelWolf, ModelRenderer.class, 6);
    public static ReflectorField ModelWolf_mane = new ReflectorField(ModelWolf, ModelRenderer.class, 7);
    public static ReflectorClass OptiFineClassTransformer = new ReflectorClass("optifine.OptiFineClassTransformer");
    public static ReflectorField OptiFineClassTransformer_instance = new ReflectorField(
        OptiFineClassTransformer, "instance"
    );
    public static ReflectorMethod OptiFineClassTransformer_getOptiFineResource = new ReflectorMethod(
        OptiFineClassTransformer, "getOptiFineResource"
    );
    public static ReflectorClass RenderBoat = new ReflectorClass(RenderBoat.class);
    public static ReflectorField RenderBoat_modelBoat = new ReflectorField(RenderBoat, ModelBase.class);
    public static ReflectorClass RenderMinecart = new ReflectorClass(RenderMinecart.class);
    public static ReflectorField RenderMinecart_modelMinecart = new ReflectorField(RenderMinecart, ModelBase.class);
    public static ReflectorClass RenderWitherSkull = new ReflectorClass(RenderWitherSkull.class);
    public static ReflectorField RenderWitherSkull_model = new ReflectorField(
        RenderWitherSkull, ModelSkeletonHead.class
    );
    public static ReflectorClass TileEntityBannerRenderer = new ReflectorClass(TileEntityBannerRenderer.class);
    public static ReflectorField TileEntityBannerRenderer_bannerModel = new ReflectorField(
        TileEntityBannerRenderer, ModelBanner.class
    );
    public static ReflectorClass TileEntityBeacon = new ReflectorClass(TileEntityBeacon.class);
    public static ReflectorField TileEntityBeacon_customName = new ReflectorField(TileEntityBeacon, String.class);
    public static ReflectorClass TileEntityBrewingStand = new ReflectorClass(TileEntityBrewingStand.class);
    public static ReflectorField TileEntityBrewingStand_customName = new ReflectorField(
        TileEntityBrewingStand, String.class
    );
    public static ReflectorClass TileEntityChestRenderer = new ReflectorClass(TileEntityChestRenderer.class);
    public static ReflectorField TileEntityChestRenderer_simpleChest = new ReflectorField(
        TileEntityChestRenderer, ModelChest.class, 0
    );
    public static ReflectorField TileEntityChestRenderer_largeChest = new ReflectorField(
        TileEntityChestRenderer, ModelChest.class, 1
    );
    public static ReflectorClass TileEntityEnchantmentTable = new ReflectorClass(TileEntityEnchantmentTable.class);
    public static ReflectorField TileEntityEnchantmentTable_customName = new ReflectorField(
        TileEntityEnchantmentTable, String.class
    );
    public static ReflectorClass TileEntityEnchantmentTableRenderer = new ReflectorClass(
        TileEntityEnchantmentTableRenderer.class
    );
    public static ReflectorField TileEntityEnchantmentTableRenderer_modelBook = new ReflectorField(
        TileEntityEnchantmentTableRenderer, ModelBook.class
    );
    public static ReflectorClass TileEntityEnderChestRenderer = new ReflectorClass(TileEntityEnderChestRenderer.class);
    public static ReflectorField TileEntityEnderChestRenderer_modelChest = new ReflectorField(
        TileEntityEnderChestRenderer, ModelChest.class
    );
    public static ReflectorClass TileEntityFurnace = new ReflectorClass(TileEntityFurnace.class);
    public static ReflectorField TileEntityFurnace_customName = new ReflectorField(TileEntityFurnace, String.class);
    public static ReflectorClass TileEntitySignRenderer = new ReflectorClass(TileEntitySignRenderer.class);
    public static ReflectorField TileEntitySignRenderer_model = new ReflectorField(
        TileEntitySignRenderer, ModelSign.class
    );
    public static ReflectorClass TileEntitySkullRenderer = new ReflectorClass(TileEntitySkullRenderer.class);
    public static ReflectorField TileEntitySkullRenderer_skeletonHead = new ReflectorField(
        TileEntitySkullRenderer, ModelSkeletonHead.class, 0
    );
    public static ReflectorField TileEntitySkullRenderer_humanoidHead = new ReflectorField(
        TileEntitySkullRenderer, ModelSkeletonHead.class, 1
    );

    public static void callVoid(ReflectorMethod par0, Object... par1) {
        try {
            Method var2 = par0.getTargetMethod();
            if (var2 == null) {
                return;
            }

            var2.invoke(null, par1);
        } catch (Throwable var3) {
            handleException(var3, null, par0, par1);
        }
    }

    public static boolean callBoolean(ReflectorMethod par0, Object... par1) {
        try {
            Method var2 = par0.getTargetMethod();
            return var2 == null ? false : (Boolean)var2.invoke(null, par1);
        } catch (Throwable var3) {
            handleException(var3, null, par0, par1);
            return false;
        }
    }

    public static int callInt(ReflectorMethod par0, Object... par1) {
        try {
            Method var2 = par0.getTargetMethod();
            return var2 == null ? 0 : (Integer)var2.invoke(null, par1);
        } catch (Throwable var3) {
            handleException(var3, null, par0, par1);
            return 0;
        }
    }

    public static float callFloat(ReflectorMethod par0, Object... par1) {
        try {
            Method var2 = par0.getTargetMethod();
            return var2 == null ? 0.0F : (Float)var2.invoke(null, par1);
        } catch (Throwable var3) {
            handleException(var3, null, par0, par1);
            return 0.0F;
        }
    }

    public static double callDouble(ReflectorMethod par0, Object... par1) {
        try {
            Method var2 = par0.getTargetMethod();
            return var2 == null ? 0.0 : (Double)var2.invoke(null, par1);
        } catch (Throwable var3) {
            handleException(var3, null, par0, par1);
            return 0.0;
        }
    }

    public static String callString(ReflectorMethod par0, Object... par1) {
        try {
            Method var2 = par0.getTargetMethod();
            return var2 == null ? null : (String)var2.invoke(null, par1);
        } catch (Throwable var3) {
            handleException(var3, null, par0, par1);
            return null;
        }
    }

    public static Object call(ReflectorMethod par0, Object... par1) {
        try {
            Method var2 = par0.getTargetMethod();
            return var2 == null ? null : var2.invoke(null, par1);
        } catch (Throwable var3) {
            handleException(var3, null, par0, par1);
            return null;
        }
    }

    public static void callVoid(Object par0, ReflectorMethod par1, Object... par2) {
        try {
            if (par0 == null) {
                return;
            }

            Method var3 = par1.getTargetMethod();
            if (var3 == null) {
                return;
            }

            var3.invoke(par0, par2);
        } catch (Throwable var4) {
            handleException(var4, par0, par1, par2);
        }
    }

    public static boolean callBoolean(Object par0, ReflectorMethod par1, Object... par2) {
        try {
            Method var3 = par1.getTargetMethod();
            return var3 == null ? false : (Boolean)var3.invoke(par0, par2);
        } catch (Throwable var4) {
            handleException(var4, par0, par1, par2);
            return false;
        }
    }

    public static int callInt(Object par0, ReflectorMethod par1, Object... par2) {
        try {
            Method var3 = par1.getTargetMethod();
            return var3 == null ? 0 : (Integer)var3.invoke(par0, par2);
        } catch (Throwable var4) {
            handleException(var4, par0, par1, par2);
            return 0;
        }
    }

    public static float callFloat(Object par0, ReflectorMethod par1, Object... par2) {
        try {
            Method var3 = par1.getTargetMethod();
            return var3 == null ? 0.0F : (Float)var3.invoke(par0, par2);
        } catch (Throwable var4) {
            handleException(var4, par0, par1, par2);
            return 0.0F;
        }
    }

    public static double callDouble(Object par0, ReflectorMethod par1, Object... par2) {
        try {
            Method var3 = par1.getTargetMethod();
            return var3 == null ? 0.0 : (Double)var3.invoke(par0, par2);
        } catch (Throwable var4) {
            handleException(var4, par0, par1, par2);
            return 0.0;
        }
    }

    public static String callString(Object par0, ReflectorMethod par1, Object... par2) {
        try {
            Method var3 = par1.getTargetMethod();
            return var3 == null ? null : (String)var3.invoke(par0, par2);
        } catch (Throwable var4) {
            handleException(var4, par0, par1, par2);
            return null;
        }
    }

    public static Object call(Object par0, ReflectorMethod par1, Object... par2) {
        try {
            Method var3 = par1.getTargetMethod();
            return var3 == null ? null : var3.invoke(par0, par2);
        } catch (Throwable var4) {
            handleException(var4, par0, par1, par2);
            return null;
        }
    }

    public static Object getFieldValue(ReflectorField par0) {
        return getFieldValue(null, par0);
    }

    public static Object getFieldValue(Object par0, ReflectorField par1) {
        try {
            Field var2 = par1.getTargetField();
            return var2 == null ? null : var2.get(par0);
        } catch (Throwable var3) {
            Log.error("", var3);
            return null;
        }
    }

    public static boolean getFieldValueBoolean(ReflectorField par0, boolean par1) {
        try {
            Field var2 = par0.getTargetField();
            return var2 == null ? par1 : var2.getBoolean(null);
        } catch (Throwable var3) {
            Log.error("", var3);
            return par1;
        }
    }

    public static boolean getFieldValueBoolean(Object par0, ReflectorField par1, boolean par2) {
        try {
            Field var3 = par1.getTargetField();
            return var3 == null ? par2 : var3.getBoolean(par0);
        } catch (Throwable var4) {
            Log.error("", var4);
            return par2;
        }
    }

    public static Object getFieldValue(ReflectorFields par0, int par1) {
        ReflectorField var2 = par0.getReflectorField(par1);
        return var2 == null ? null : getFieldValue(var2);
    }

    public static Object getFieldValue(Object par0, ReflectorFields par1, int par2) {
        ReflectorField var3 = par1.getReflectorField(par2);
        return var3 == null ? null : getFieldValue(par0, var3);
    }

    public static float getFieldValueFloat(Object par0, ReflectorField par1, float par2) {
        try {
            Field var3 = par1.getTargetField();
            return var3 == null ? par2 : var3.getFloat(par0);
        } catch (Throwable var4) {
            Log.error("", var4);
            return par2;
        }
    }

    public static int getFieldValueInt(Object par0, ReflectorField par1, int par2) {
        try {
            Field var3 = par1.getTargetField();
            return var3 == null ? par2 : var3.getInt(par0);
        } catch (Throwable var4) {
            Log.error("", var4);
            return par2;
        }
    }

    public static long getFieldValueLong(Object par0, ReflectorField par1, long par2) {
        try {
            Field var4 = par1.getTargetField();
            return var4 == null ? par2 : var4.getLong(par0);
        } catch (Throwable var5) {
            Log.error("", var5);
            return par2;
        }
    }

    public static boolean setFieldValue(ReflectorField par0, Object par1) {
        return setFieldValue(null, par0, par1);
    }

    public static boolean setFieldValue(Object par0, ReflectorField par1, Object par2) {
        try {
            Field var3 = par1.getTargetField();
            if (var3 == null) {
                return false;
            }

            var3.set(par0, par2);
            return true;
        } catch (Throwable var4) {
            Log.error("", var4);
            return false;
        }
    }

    public static boolean setFieldValueInt(ReflectorField par0, int par1) {
        return setFieldValueInt(null, par0, par1);
    }

    public static boolean setFieldValueInt(Object par0, ReflectorField par1, int par2) {
        try {
            Field var3 = par1.getTargetField();
            if (var3 == null) {
                return false;
            }

            var3.setInt(par0, par2);
            return true;
        } catch (Throwable var4) {
            Log.error("", var4);
            return false;
        }
    }

    public static boolean postForgeBusEvent(ReflectorConstructor par0, Object... par1) {
        Object var2 = newInstance(par0, par1);
        return var2 != null && postForgeBusEvent(var2);
    }

    public static boolean postForgeBusEvent(Object par0) {
        return false;
    }

    public static Object newInstance(ReflectorConstructor par0, Object... par1) {
        Constructor var2 = par0.getTargetConstructor();
        if (var2 == null) {
            return null;
        }

        try {
            return var2.newInstance(par1);
        } catch (Throwable var4) {
            handleException(var4, par0, par1);
            return null;
        }
    }

    public static boolean matchesTypes(Class[] par0, Class[] par1) {
        if (par0.length != par1.length) {
            return false;
        }

        for (int var2 = 0; var2 < par1.length; var2++) {
            Class var3 = par0[var2];
            Class var4 = par1[var2];
            if (var3 != var4) {
                return false;
            }
        }

        return true;
    }

    private static void dbgCall(boolean par0, String par1, ReflectorMethod par2, Object[] par3, Object par4) {
        String var5 = par2.getTargetMethod().getDeclaringClass().getName();
        String var6 = par2.getTargetMethod().getName();
        String var7 = "";
        if (par0) {
            var7 = " static";
        }

        Log.dbg(par1 + var7 + " " + var5 + "." + var6 + "(" + ArrayUtils.arrayToString(par3) + ") => " + par4);
    }

    private static void dbgCallVoid(boolean par0, String par1, ReflectorMethod par2, Object[] par3) {
        String var4 = par2.getTargetMethod().getDeclaringClass().getName();
        String var5 = par2.getTargetMethod().getName();
        String var6 = "";
        if (par0) {
            var6 = " static";
        }

        Log.dbg(par1 + var6 + " " + var4 + "." + var5 + "(" + ArrayUtils.arrayToString(par3) + ")");
    }

    private static void dbgFieldValue(boolean par0, String par1, ReflectorField par2, Object par3) {
        String var4 = par2.getTargetField().getDeclaringClass().getName();
        String var5 = par2.getTargetField().getName();
        String var6 = "";
        if (par0) {
            var6 = " static";
        }

        Log.dbg(par1 + var6 + " " + var4 + "." + var5 + " => " + par3);
    }

    private static void handleException(Throwable par0, Object par1, ReflectorMethod par2, Object[] par3) {
        if (par0 instanceof InvocationTargetException) {
            Throwable var4 = par0.getCause();
            if (var4 instanceof RuntimeException) {
                throw (RuntimeException)var4;
            }

            Log.error("", par0);
        } else {
            Log.warn("*** Exception outside of method ***");
            Log.warn("Method deactivated: " + par2.getTargetMethod());
            par2.deactivate();
            if (par0 instanceof IllegalArgumentException) {
                Log.warn("*** IllegalArgumentException ***");
                Log.warn("Method: " + par2.getTargetMethod());
                Log.warn("Object: " + par1);
                Log.warn("Parameter classes: " + ArrayUtils.arrayToString(getClasses(par3)));
                Log.warn("Parameters: " + ArrayUtils.arrayToString(par3));
            }

            Log.warn("", par0);
        }
    }

    private static void handleException(Throwable par0, ReflectorConstructor par1, Object[] par2) {
        if (par0 instanceof InvocationTargetException) {
            Log.error("", par0);
        } else {
            Log.warn("*** Exception outside of constructor ***");
            Log.warn("Constructor deactivated: " + par1.getTargetConstructor());
            par1.deactivate();
            if (par0 instanceof IllegalArgumentException) {
                Log.warn("*** IllegalArgumentException ***");
                Log.warn("Constructor: " + par1.getTargetConstructor());
                Log.warn("Parameter classes: " + ArrayUtils.arrayToString(getClasses(par2)));
                Log.warn("Parameters: " + ArrayUtils.arrayToString(par2));
            }

            Log.warn("", par0);
        }
    }

    private static Object[] getClasses(Object[] par0) {
        if (par0 == null) {
            return new Class[0];
        }

        Class[] var1 = new Class[par0.length];

        for (int var2 = 0; var2 < var1.length; var2++) {
            Object var3 = par0[var2];
            if (var3 != null) {
                var1[var2] = var3.getClass();
            }
        }

        return var1;
    }

    private static ReflectorField[] getReflectorFields(ReflectorClass par0, Class par1, int par2) {
        ReflectorField[] var3 = new ReflectorField[par2];

        for (int var4 = 0; var4 < var3.length; var4++) {
            var3[var4] = new ReflectorField(par0, par1, var4);
        }

        return var3;
    }

    private static boolean logEntry(String par0) {
        LOGGER.info("[OptiFine] " + par0);
        return true;
    }

    private static boolean registerResolvable(String par0) {
        IResolvable var1 = () -> LOGGER.info("[OptiFine] " + par0);
        ReflectorResolver.register(var1);
        return true;
    }
}
