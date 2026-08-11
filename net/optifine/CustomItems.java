package net.optifine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.config.NbtTagValue;
import net.optifine.render.Blender;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersRender;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;
import net.optifine.util.StrUtils;

public class CustomItems {
    private static CustomItemProperties[][] itemProperties = (CustomItemProperties[][])null;
    private static CustomItemProperties[][] enchantmentProperties = (CustomItemProperties[][])null;
    private static Map mapPotionIds = null;
    private static ItemModelGenerator itemModelGenerator = new ItemModelGenerator();
    private static boolean useGlint = true;
    private static boolean renderOffHand = false;
    public static final int MASK_POTION_SPLASH = 16384;
    public static final int MASK_POTION_NAME = 63;
    public static final int MASK_POTION_EXTENDED = 64;
    public static final String KEY_TEXTURE_OVERLAY = "texture.potion_overlay";
    public static final String KEY_TEXTURE_SPLASH = "texture.potion_bottle_splash";
    public static final String KEY_TEXTURE_DRINKABLE = "texture.potion_bottle_drinkable";
    public static final String DEFAULT_TEXTURE_OVERLAY = "items/potion_overlay";
    public static final String DEFAULT_TEXTURE_SPLASH = "items/potion_bottle_splash";
    public static final String DEFAULT_TEXTURE_DRINKABLE = "items/potion_bottle_drinkable";
    private static final int[][] EMPTY_INT2_ARRAY = new int[0][];
    private static final String TYPE_POTION_NORMAL = "normal";
    private static final String TYPE_POTION_SPLASH = "splash";
    private static final String TYPE_POTION_LINGER = "linger";

    public static void update() {
        itemProperties = (CustomItemProperties[][])null;
        enchantmentProperties = (CustomItemProperties[][])null;
        useGlint = true;
        if (Config.isCustomItems()) {
            readCitProperties("mcpatcher/cit.properties");
            IResourcePack[] var0 = Config.getResourcePacks();

            for (int var1 = var0.length - 1; var1 >= 0; var1--) {
                IResourcePack var2 = var0[var1];
                update(var2);
            }

            update(Config.getDefaultResourcePack());
            if (itemProperties.length <= 0) {
                itemProperties = (CustomItemProperties[][])null;
            }

            if (enchantmentProperties.length <= 0) {
                enchantmentProperties = (CustomItemProperties[][])null;
            }
        }
    }

    private static void readCitProperties(String par0) {
        try {
            ResourceLocation var1 = new ResourceLocation(par0);
            InputStream var2 = Config.getResourceStream(var1);
            if (var2 == null) {
                return;
            }

            Config.dbg("CustomItems: Loading " + par0);
            PropertiesOrdered var3 = new PropertiesOrdered();
            var3.load(var2);
            var2.close();
            useGlint = Config.parseBoolean(var3.getProperty("useGlint"), true);
        } catch (FileNotFoundException var4) {
            return;
        } catch (IOException var5) {
            var5.printStackTrace();
        }
    }

    private static void update(IResourcePack par0) {
        String[] var1 = ResUtils.collectFiles(par0, "mcpatcher/cit/", ".properties", (String[])null);
        Map var2 = makeAutoImageProperties(par0);
        if (var2.size() > 0) {
            Set var3 = var2.keySet();
            String[] var4 = var3.toArray(new String[var3.size()]);
            var1 = (String[])Config.addObjectsToArray(var1, var4);
        }

        Arrays.sort(var1);
        List var13 = makePropertyList(itemProperties);
        List var14 = makePropertyList(enchantmentProperties);

        for (int var5 = 0; var5 < var1.length; var5++) {
            String var6 = var1[var5];
            Config.dbg("CustomItems: " + var6);

            try {
                CustomItemProperties var7 = null;
                if (var2.containsKey(var6)) {
                    var7 = (CustomItemProperties)var2.get(var6);
                }

                if (var7 == null) {
                    ResourceLocation var8 = new ResourceLocation(var6);
                    InputStream var9 = par0.getInputStream(var8);
                    if (var9 == null) {
                        Config.warn("CustomItems file not found: " + var6);
                        continue;
                    }

                    PropertiesOrdered var10 = new PropertiesOrdered();
                    var10.load(var9);
                    var9.close();
                    var7 = new CustomItemProperties(var10, var6);
                }

                if (var7.isValid(var6)) {
                    addToItemList(var7, var13);
                    addToEnchantmentList(var7, var14);
                }
            } catch (FileNotFoundException var11) {
                Config.warn("CustomItems file not found: " + var6);
            } catch (Exception var12) {
                var12.printStackTrace();
            }
        }

        itemProperties = propertyListToArray(var13);
        enchantmentProperties = propertyListToArray(var14);
        Comparator var15 = getPropertiesComparator();

        for (int var16 = 0; var16 < itemProperties.length; var16++) {
            CustomItemProperties[] var18 = itemProperties[var16];
            if (var18 != null) {
                Arrays.sort(var18, var15);
            }
        }

        for (int var17 = 0; var17 < enchantmentProperties.length; var17++) {
            CustomItemProperties[] var19 = enchantmentProperties[var17];
            if (var19 != null) {
                Arrays.sort(var19, var15);
            }
        }
    }

    private static Comparator getPropertiesComparator() {
        return new Comparator() {
            @Override
            public int compare(Object par0, Object par1) {
                CustomItemProperties var3 = (CustomItemProperties)par0;
                CustomItemProperties var4 = (CustomItemProperties)par1;
                return var3.layer != var4.layer
                    ? var3.layer - var4.layer
                    : (
                        var3.weight != var4.weight
                            ? var4.weight - var3.weight
                            : (
                                !var3.basePath.equals(var4.basePath)
                                    ? var3.basePath.compareTo(var4.basePath)
                                    : var3.name.compareTo(var4.name)
                            )
                    );
            }
        };
    }

    public static void updateIcons(TextureMap par0) {
        for (CustomItemProperties var2 : getAllProperties()) {
            var2.updateIcons(par0);
        }
    }

    public static void loadModels(ModelBakery par0) {
        for (CustomItemProperties var2 : getAllProperties()) {
            var2.loadModels(par0);
        }
    }

    public static void updateModels() {
        for (CustomItemProperties var1 : getAllProperties()) {
            if (var1.type == 1) {
                TextureMap var2 = Minecraft.getMinecraft().getTextureMapBlocks();
                var1.updateModelTexture(var2, itemModelGenerator);
                var1.updateModelsFull();
            }
        }
    }

    private static List<CustomItemProperties> getAllProperties() {
        ArrayList var0 = new ArrayList();
        addAll(itemProperties, var0);
        addAll(enchantmentProperties, var0);
        return var0;
    }

    private static void addAll(CustomItemProperties[][] par0, List<CustomItemProperties> par1) {
        if (par0 != null) {
            for (int var2 = 0; var2 < par0.length; var2++) {
                CustomItemProperties[] var3 = par0[var2];
                if (var3 != null) {
                    for (int var4 = 0; var4 < var3.length; var4++) {
                        CustomItemProperties var5 = var3[var4];
                        if (var5 != null) {
                            par1.add(var5);
                        }
                    }
                }
            }
        }
    }

    private static Map makeAutoImageProperties(IResourcePack par0) {
        HashMap var1 = new HashMap();
        var1.putAll(makePotionImageProperties(par0, "normal", Item.getIdFromItem(Items.potionitem)));
        var1.putAll(makePotionImageProperties(par0, "splash", Item.getIdFromItem(Items.potionitem)));
        var1.putAll(makePotionImageProperties(par0, "linger", Item.getIdFromItem(Items.potionitem)));
        return var1;
    }

    private static Map makePotionImageProperties(IResourcePack par0, String par1, int par2) {
        HashMap var3 = new HashMap();
        String var4 = par1 + "/";
        String[] var5 = new String[]{"mcpatcher/cit/potion/" + var4, "mcpatcher/cit/Potion/" + var4};
        String[] var6 = new String[]{".png"};
        String[] var7 = ResUtils.collectFiles(par0, var5, var6);

        for (int var8 = 0; var8 < var7.length; var8++) {
            String var9 = var7[var8];
            String var10 = StrUtils.removePrefixSuffix(var9, var5, var6);
            Properties var11 = makePotionProperties(var10, par1, par2, var9);
            if (var11 != null) {
                String var12 = StrUtils.removeSuffix(var9, var6) + ".properties";
                CustomItemProperties var13 = new CustomItemProperties(var11, var12);
                var3.put(var12, var13);
            }
        }

        return var3;
    }

    private static Properties makePotionProperties(String par0, String par1, int par2, String par3) {
        if (StrUtils.endsWith(par0, new String[]{"_n", "_s"})) {
            return null;
        }

        if (par0.equals("empty") && par1.equals("normal")) {
            par2 = Item.getIdFromItem(Items.glass_bottle);
            PropertiesOrdered var9 = new PropertiesOrdered();
            var9.put("type", "item");
            var9.put("items", "" + par2);
            return var9;
        }

        int[] var4 = (int[])getMapPotionIds().get(par0);
        if (var4 == null) {
            Config.warn("Potion not found for image: " + par3);
            return null;
        }

        StringBuffer var5 = new StringBuffer();

        for (int var6 = 0; var6 < var4.length; var6++) {
            int var7 = var4[var6];
            if (par1.equals("splash")) {
                var7 |= 16384;
            }

            if (var6 > 0) {
                var5.append(" ");
            }

            var5.append(var7);
        }

        int var10 = 16447;
        if (par0.equals("water") || par0.equals("mundane")) {
            var10 |= 64;
        }

        PropertiesOrdered var11 = new PropertiesOrdered();
        var11.put("type", "item");
        var11.put("items", "" + par2);
        var11.put("damage", "" + var5.toString());
        var11.put("damageMask", "" + var10);
        if (par1.equals("splash")) {
            var11.put("texture.potion_bottle_splash", par0);
        } else {
            var11.put("texture.potion_bottle_drinkable", par0);
        }

        return var11;
    }

    private static Map getMapPotionIds() {
        if (mapPotionIds == null) {
            mapPotionIds = new LinkedHashMap();
            mapPotionIds.put("water", getPotionId(0, 0));
            mapPotionIds.put("awkward", getPotionId(0, 1));
            mapPotionIds.put("thick", getPotionId(0, 2));
            mapPotionIds.put("potent", getPotionId(0, 3));
            mapPotionIds.put("regeneration", getPotionIds(1));
            mapPotionIds.put("movespeed", getPotionIds(2));
            mapPotionIds.put("fireresistance", getPotionIds(3));
            mapPotionIds.put("poison", getPotionIds(4));
            mapPotionIds.put("heal", getPotionIds(5));
            mapPotionIds.put("nightvision", getPotionIds(6));
            mapPotionIds.put("clear", getPotionId(7, 0));
            mapPotionIds.put("bungling", getPotionId(7, 1));
            mapPotionIds.put("charming", getPotionId(7, 2));
            mapPotionIds.put("rank", getPotionId(7, 3));
            mapPotionIds.put("weakness", getPotionIds(8));
            mapPotionIds.put("damageboost", getPotionIds(9));
            mapPotionIds.put("moveslowdown", getPotionIds(10));
            mapPotionIds.put("leaping", getPotionIds(11));
            mapPotionIds.put("harm", getPotionIds(12));
            mapPotionIds.put("waterbreathing", getPotionIds(13));
            mapPotionIds.put("invisibility", getPotionIds(14));
            mapPotionIds.put("thin", getPotionId(15, 0));
            mapPotionIds.put("debonair", getPotionId(15, 1));
            mapPotionIds.put("sparkling", getPotionId(15, 2));
            mapPotionIds.put("stinky", getPotionId(15, 3));
            mapPotionIds.put("mundane", getPotionId(0, 4));
            mapPotionIds.put("speed", mapPotionIds.get("movespeed"));
            mapPotionIds.put("fire_resistance", mapPotionIds.get("fireresistance"));
            mapPotionIds.put("instant_health", mapPotionIds.get("heal"));
            mapPotionIds.put("night_vision", mapPotionIds.get("nightvision"));
            mapPotionIds.put("strength", mapPotionIds.get("damageboost"));
            mapPotionIds.put("slowness", mapPotionIds.get("moveslowdown"));
            mapPotionIds.put("instant_damage", mapPotionIds.get("harm"));
            mapPotionIds.put("water_breathing", mapPotionIds.get("waterbreathing"));
        }

        return mapPotionIds;
    }

    private static int[] getPotionIds(int par0) {
        return new int[]{par0, par0 + 16, par0 + 32, par0 + 48};
    }

    private static int[] getPotionId(int par0, int par1) {
        return new int[]{par0 + par1 * 16};
    }

    private static int getPotionNameDamage(String par0) {
        String var1 = "potion." + par0;
        Potion[] var2 = Potion.potionTypes;

        for (int var3 = 0; var3 < var2.length; var3++) {
            Potion var4 = var2[var3];
            if (var4 != null) {
                String var5 = var4.getName();
                if (var1.equals(var5)) {
                    return var4.getId();
                }
            }
        }

        return -1;
    }

    private static List makePropertyList(CustomItemProperties[][] par0) {
        ArrayList var1 = new ArrayList();
        if (par0 != null) {
            for (int var2 = 0; var2 < par0.length; var2++) {
                CustomItemProperties[] var3 = par0[var2];
                ArrayList var4 = null;
                if (var3 != null) {
                    var4 = new ArrayList<>(Arrays.asList(var3));
                }

                var1.add(var4);
            }
        }

        return var1;
    }

    private static CustomItemProperties[][] propertyListToArray(List par0) {
        CustomItemProperties[][] var1 = new CustomItemProperties[par0.size()][];

        for (int var2 = 0; var2 < par0.size(); var2++) {
            List var3 = (List)par0.get(var2);
            if (var3 != null) {
                CustomItemProperties[] var4 = var3.toArray(new CustomItemProperties[var3.size()]);
                Arrays.sort(var4, new CustomItemsComparator());
                var1[var2] = var4;
            }
        }

        return var1;
    }

    private static void addToItemList(CustomItemProperties par0, List par1) {
        if (par0.items != null) {
            for (int var2 = 0; var2 < par0.items.length; var2++) {
                int var3 = par0.items[var2];
                if (var3 <= 0) {
                    Config.warn("Invalid item ID: " + var3);
                } else {
                    addToList(par0, par1, var3);
                }
            }
        }
    }

    private static void addToEnchantmentList(CustomItemProperties par0, List par1) {
        if (par0.type == 2 && par0.enchantmentIds != null) {
            for (int var2 = 0; var2 < 256; var2++) {
                if (par0.enchantmentIds.isInRange(var2)) {
                    addToList(par0, par1, var2);
                }
            }
        }
    }

    private static void addToList(CustomItemProperties par0, List par1, int par2) {
        while (par2 >= par1.size()) {
            par1.add(null);
        }

        List var3 = (List)par1.get(par2);
        if (var3 == null) {
            var3 = new ArrayList();
            par1.set(par2, var3);
        }

        var3.add(par0);
    }

    public static IBakedModel getCustomItemModel(ItemStack par0, IBakedModel par1, ResourceLocation par2, boolean par3) {
        if (!par3 && par1.isGui3d()) {
            return par1;
        }

        if (itemProperties == null) {
            return par1;
        }

        CustomItemProperties var4 = getCustomItemProperties(par0, 1);
        if (var4 == null) {
            return par1;
        }

        IBakedModel var5 = var4.getBakedModel(par2, par3);
        return var5 != null ? var5 : par1;
    }

    public static boolean bindCustomArmorTexture(ItemStack par0, int par1, String par2) {
        if (itemProperties == null) {
            return false;
        }

        ResourceLocation var3 = getCustomArmorLocation(par0, par1, par2);
        if (var3 == null) {
            return false;
        }

        Config.getTextureManager().bindTexture(var3);
        return true;
    }

    private static ResourceLocation getCustomArmorLocation(ItemStack par0, int par1, String par2) {
        CustomItemProperties var3 = getCustomItemProperties(par0, 3);
        if (var3 == null) {
            return null;
        }

        if (var3.mapTextureLocations == null) {
            return var3.textureLocation;
        }

        Item var4 = par0.getItem();
        if (!(var4 instanceof ItemArmor)) {
            return null;
        }

        ItemArmor var5 = (ItemArmor)var4;
        String var6 = var5.getArmorMaterial().getName();
        StringBuffer var7 = new StringBuffer();
        var7.append("texture.");
        var7.append(var6);
        var7.append("_layer_");
        var7.append(par1);
        if (par2 != null) {
            var7.append("_");
            var7.append(par2);
        }

        String var8 = var7.toString();
        ResourceLocation var9 = (ResourceLocation)var3.mapTextureLocations.get(var8);
        return var9 == null ? var3.textureLocation : var9;
    }

    private static CustomItemProperties getCustomItemProperties(ItemStack par0, int par1) {
        if (itemProperties == null) {
            return null;
        }

        if (par0 == null) {
            return null;
        }

        Item var2 = par0.getItem();
        int var3 = Item.getIdFromItem(var2);
        if (var3 >= 0 && var3 < itemProperties.length) {
            CustomItemProperties[] var4 = itemProperties[var3];
            if (var4 != null) {
                for (int var5 = 0; var5 < var4.length; var5++) {
                    CustomItemProperties var6 = var4[var5];
                    if (var6.type == par1 && matchesProperties(var6, par0, (int[][])null)) {
                        return var6;
                    }
                }
            }
        }

        return null;
    }

    private static boolean matchesProperties(CustomItemProperties par0, ItemStack par1, int[][] par2) {
        Item var3 = par1.getItem();
        if (par0.damage != null) {
            int var4 = par1.getItemDamage();
            if (par0.damageMask != 0) {
                var4 &= par0.damageMask;
            }

            if (par0.damagePercent) {
                int var5 = var3.getMaxDamage();
                var4 = (int)((double)(var4 * 100) / var5);
            }

            if (!par0.damage.isInRange(var4)) {
                return false;
            }
        }

        if (par0.stackSize != null && !par0.stackSize.isInRange(par1.stackSize)) {
            return false;
        }

        int[][] var8 = par2;
        if (par0.enchantmentIds != null) {
            if (par2 == null) {
                var8 = getEnchantmentIdLevels(par1);
            }

            boolean var9 = false;

            for (int var6 = 0; var6 < var8.length; var6++) {
                int var7 = var8[var6][0];
                if (par0.enchantmentIds.isInRange(var7)) {
                    var9 = true;
                    break;
                }
            }

            if (!var9) {
                return false;
            }
        }

        if (par0.enchantmentLevels != null) {
            if (var8 == null) {
                var8 = getEnchantmentIdLevels(par1);
            }

            boolean var10 = false;

            for (int var12 = 0; var12 < var8.length; var12++) {
                int var14 = var8[var12][1];
                if (par0.enchantmentLevels.isInRange(var14)) {
                    var10 = true;
                    break;
                }
            }

            if (!var10) {
                return false;
            }
        }

        if (par0.nbtTagValues != null) {
            NBTTagCompound var11 = par1.getTagCompound();

            for (int var13 = 0; var13 < par0.nbtTagValues.length; var13++) {
                NbtTagValue var15 = par0.nbtTagValues[var13];
                if (!var15.matches(var11)) {
                    return false;
                }
            }
        }

        if (par0.hand != 0) {
            if (par0.hand == 1 && renderOffHand) {
                return false;
            }

            if (par0.hand == 2 && !renderOffHand) {
                return false;
            }
        }

        return true;
    }

    private static int[][] getEnchantmentIdLevels(ItemStack par0) {
        Item var1 = par0.getItem();
        NBTTagList var2 = var1 == Items.enchanted_book
            ? Items.enchanted_book.getEnchantments(par0)
            : par0.getEnchantmentTagList();
        if (var2 != null && var2.tagCount() > 0) {
            int[][] var3 = new int[var2.tagCount()][2];

            for (int var4 = 0; var4 < var2.tagCount(); var4++) {
                NBTTagCompound var5 = var2.getCompoundTagAt(var4);
                short var6 = var5.getShort("id");
                short var7 = var5.getShort("lvl");
                var3[var4][0] = var6;
                var3[var4][1] = var7;
            }

            return var3;
        } else {
            return EMPTY_INT2_ARRAY;
        }
    }

    public static boolean renderCustomEffect(RenderItem par0, ItemStack par1, IBakedModel par2) {
        if (enchantmentProperties == null) {
            return false;
        }

        if (par1 == null) {
            return false;
        }

        int[][] var3 = getEnchantmentIdLevels(par1);
        if (var3.length <= 0) {
            return false;
        }

        HashSet var4 = null;
        boolean var5 = false;
        TextureManager var6 = Config.getTextureManager();

        for (int var7 = 0; var7 < var3.length; var7++) {
            int var8 = var3[var7][0];
            if (var8 >= 0 && var8 < enchantmentProperties.length) {
                CustomItemProperties[] var9 = enchantmentProperties[var8];
                if (var9 != null) {
                    for (int var10 = 0; var10 < var9.length; var10++) {
                        CustomItemProperties var11 = var9[var10];
                        if (var4 == null) {
                            var4 = new HashSet();
                        }

                        if (var4.add(var8) && matchesProperties(var11, par1, var3) && var11.textureLocation != null) {
                            var6.bindTexture(var11.textureLocation);
                            float var12 = var11.getTextureWidth(var6);
                            if (!var5) {
                                var5 = true;
                                GlStateManager.depthMask(false);
                                GlStateManager.depthFunc(514);
                                GlStateManager.disableLighting();
                                GlStateManager.matrixMode(5890);
                            }

                            Blender.setupBlend(var11.blend, 1.0F);
                            GlStateManager.pushMatrix();
                            GlStateManager.scale(var12 / 2.0F, var12 / 2.0F, var12 / 2.0F);
                            float var13 = var11.speed * (float)(Minecraft.getSystemTime() % 3000L) / 3000.0F / 8.0F;
                            GlStateManager.translate(var13, 0.0F, 0.0F);
                            GlStateManager.rotate(var11.rotation, 0.0F, 0.0F, 1.0F);
                            par0.renderModel(par2, -1);
                            GlStateManager.popMatrix();
                        }
                    }
                }
            }
        }

        if (var5) {
            GlStateManager.enableAlpha();
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 771);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.matrixMode(5888);
            GlStateManager.enableLighting();
            GlStateManager.depthFunc(515);
            GlStateManager.depthMask(true);
            var6.bindTexture(TextureMap.locationBlocksTexture);
        }

        return var5;
    }

    public static boolean renderCustomArmorEffect(
        EntityLivingBase par0,
        ItemStack par1,
        ModelBase par2,
        float par3,
        float par4,
        float par5,
        float par6,
        float par7,
        float par8,
        float par9
    ) {
        if (enchantmentProperties == null) {
            return false;
        }

        if (Config.isShaders() && Shaders.isShadowPass) {
            return false;
        }

        if (par1 == null) {
            return false;
        }

        int[][] var10 = getEnchantmentIdLevels(par1);
        if (var10.length <= 0) {
            return false;
        }

        HashSet var11 = null;
        boolean var12 = false;
        TextureManager var13 = Config.getTextureManager();

        for (int var14 = 0; var14 < var10.length; var14++) {
            int var15 = var10[var14][0];
            if (var15 >= 0 && var15 < enchantmentProperties.length) {
                CustomItemProperties[] var16 = enchantmentProperties[var15];
                if (var16 != null) {
                    for (int var17 = 0; var17 < var16.length; var17++) {
                        CustomItemProperties var18 = var16[var17];
                        if (var11 == null) {
                            var11 = new HashSet();
                        }

                        if (var11.add(var15) && matchesProperties(var18, par1, var10) && var18.textureLocation != null) {
                            var13.bindTexture(var18.textureLocation);
                            float var19 = var18.getTextureWidth(var13);
                            if (!var12) {
                                var12 = true;
                                if (Config.isShaders()) {
                                    ShadersRender.renderEnchantedGlintBegin();
                                }

                                GlStateManager.enableBlend();
                                GlStateManager.depthFunc(514);
                                GlStateManager.depthMask(false);
                            }

                            Blender.setupBlend(var18.blend, 1.0F);
                            GlStateManager.disableLighting();
                            GlStateManager.matrixMode(5890);
                            GlStateManager.loadIdentity();
                            GlStateManager.rotate(var18.rotation, 0.0F, 0.0F, 1.0F);
                            float var20 = var19 / 8.0F;
                            GlStateManager.scale(var20, var20 / 2.0F, var20);
                            float var21 = var18.speed * (float)(Minecraft.getSystemTime() % 3000L) / 3000.0F / 8.0F;
                            GlStateManager.translate(0.0F, var21, 0.0F);
                            GlStateManager.matrixMode(5888);
                            par2.render(par0, par3, par4, par6, par7, par8, par9);
                        }
                    }
                }
            }
        }

        if (var12) {
            GlStateManager.enableAlpha();
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 771);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.matrixMode(5890);
            GlStateManager.loadIdentity();
            GlStateManager.matrixMode(5888);
            GlStateManager.enableLighting();
            GlStateManager.depthMask(true);
            GlStateManager.depthFunc(515);
            GlStateManager.disableBlend();
            if (Config.isShaders()) {
                ShadersRender.renderEnchantedGlintEnd();
            }
        }

        return var12;
    }

    public static boolean isUseGlint() {
        return useGlint;
    }
}
