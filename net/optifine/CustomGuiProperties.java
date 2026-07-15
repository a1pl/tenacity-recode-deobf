package net.optifine;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.client.gui.GuiHopper;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.gui.inventory.GuiDispenser;
import net.minecraft.client.gui.inventory.GuiFurnace;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.src.Config;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityDropper;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.IWorldNameable;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.config.ConnectedParser;
import net.optifine.config.Matches;
import net.optifine.config.NbtTagValue;
import net.optifine.config.RangeListInt;
import net.optifine.config.VillagerProfession;
import net.optifine.reflect.Reflector;
import net.optifine.reflect.ReflectorField;
import net.optifine.util.StrUtils;
import net.optifine.util.TextureUtils;

public class CustomGuiProperties {
   private String fileName = null;
   private String basePath = null;
   private CustomGuiProperties.EnumContainer container = null;
   private Map<ResourceLocation, ResourceLocation> textureLocations = null;
   private NbtTagValue nbtName = null;
   private BiomeGenBase[] biomes = null;
   private RangeListInt heights = null;
   private Boolean large = null;
   private Boolean trapped = null;
   private Boolean christmas = null;
   private Boolean ender = null;
   private RangeListInt levels = null;
   private VillagerProfession[] professions = null;
   private CustomGuiProperties.EnumVariant[] variants = null;
   private EnumDyeColor[] colors = null;
   private static final CustomGuiProperties.EnumVariant[] VARIANTS_HORSE = new CustomGuiProperties.EnumVariant[]{
      CustomGuiProperties.EnumVariant.HORSE,
      CustomGuiProperties.EnumVariant.DONKEY,
      CustomGuiProperties.EnumVariant.MULE,
      CustomGuiProperties.EnumVariant.LLAMA
   };
   private static final CustomGuiProperties.EnumVariant[] VARIANTS_DISPENSER = new CustomGuiProperties.EnumVariant[]{
      CustomGuiProperties.EnumVariant.DISPENSER, CustomGuiProperties.EnumVariant.DROPPER
   };
   private static final CustomGuiProperties.EnumVariant[] VARIANTS_INVALID = new CustomGuiProperties.EnumVariant[0];
   private static final EnumDyeColor[] COLORS_INVALID = new EnumDyeColor[0];
   private static final ResourceLocation ANVIL_GUI_TEXTURE = new ResourceLocation("textures/gui/container/anvil.png");
   private static final ResourceLocation BEACON_GUI_TEXTURE = new ResourceLocation("textures/gui/container/beacon.png");
   private static final ResourceLocation BREWING_STAND_GUI_TEXTURE = new ResourceLocation("textures/gui/container/brewing_stand.png");
   private static final ResourceLocation CHEST_GUI_TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
   private static final ResourceLocation CRAFTING_TABLE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/crafting_table.png");
   private static final ResourceLocation HORSE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/horse.png");
   private static final ResourceLocation DISPENSER_GUI_TEXTURE = new ResourceLocation("textures/gui/container/dispenser.png");
   private static final ResourceLocation ENCHANTMENT_TABLE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/enchanting_table.png");
   private static final ResourceLocation FURNACE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/furnace.png");
   private static final ResourceLocation HOPPER_GUI_TEXTURE = new ResourceLocation("textures/gui/container/hopper.png");
   private static final ResourceLocation INVENTORY_GUI_TEXTURE = new ResourceLocation("textures/gui/container/inventory.png");
   private static final ResourceLocation SHULKER_BOX_GUI_TEXTURE = new ResourceLocation("textures/gui/container/shulker_box.png");
   private static final ResourceLocation VILLAGER_GUI_TEXTURE = new ResourceLocation("textures/gui/container/villager.png");

   public CustomGuiProperties(Properties var1, String var2) {
      ConnectedParser var3 = new ConnectedParser("CustomGuis");
      this.fileName = var3.parseName(var2);
      this.basePath = var3.parseBasePath(var2);
      this.container = (CustomGuiProperties.EnumContainer)var3.parseEnum(var1.getProperty("container"), CustomGuiProperties.EnumContainer.values(), "container");
      this.textureLocations = parseTextureLocations(var1, "texture", this.container, "textures/gui/", this.basePath);
      this.nbtName = var3.parseNbtTagValue("name", var1.getProperty("name"));
      this.biomes = var3.parseBiomes(var1.getProperty("biomes"));
      this.heights = var3.parseRangeListInt(var1.getProperty("heights"));
      this.large = var3.parseBooleanObject(var1.getProperty("large"));
      this.trapped = var3.parseBooleanObject(var1.getProperty("trapped"));
      this.christmas = var3.parseBooleanObject(var1.getProperty("christmas"));
      this.ender = var3.parseBooleanObject(var1.getProperty("ender"));
      this.levels = var3.parseRangeListInt(var1.getProperty("levels"));
      this.professions = var3.parseProfessions(var1.getProperty("professions"));
      CustomGuiProperties.EnumVariant[] var4 = getContainerVariants(this.container);
      this.variants = (CustomGuiProperties.EnumVariant[])var3.parseEnums(var1.getProperty("variants"), var4, "variants", VARIANTS_INVALID);
      this.colors = parseEnumDyeColors(var1.getProperty("colors"));
   }

   private static CustomGuiProperties.EnumVariant[] getContainerVariants(CustomGuiProperties.EnumContainer var0) {
      return var0 == CustomGuiProperties.EnumContainer.HORSE
         ? VARIANTS_HORSE
         : (var0 == CustomGuiProperties.EnumContainer.DISPENSER ? VARIANTS_DISPENSER : new CustomGuiProperties.EnumVariant[0]);
   }

   private static EnumDyeColor[] parseEnumDyeColors(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0 = var0.toLowerCase();
         String[] var1 = Config.tokenize(var0, " ");
         EnumDyeColor[] var2 = new EnumDyeColor[var1.length];

         for (int var3 = 0; var3 < var1.length; var3++) {
            String var4 = var1[var3];
            EnumDyeColor var5 = parseEnumDyeColor(var4);
            if (var5 == null) {
               warn("Invalid color: " + var4);
               return COLORS_INVALID;
            }

            var2[var3] = var5;
         }

         return var2;
      }
   }

   private static EnumDyeColor parseEnumDyeColor(String var0) {
      if (var0 == null) {
         return null;
      } else {
         EnumDyeColor[] var1 = EnumDyeColor.values();

         for (int var2 = 0; var2 < var1.length; var2++) {
            EnumDyeColor var3 = var1[var2];
            if (var3.getName().equals(var0)) {
               return var3;
            }

            if (var3.getUnlocalizedName().equals(var0)) {
               return var3;
            }
         }

         return null;
      }
   }

   private static ResourceLocation parseTextureLocation(String var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         var0 = var0.trim();
         String var2 = TextureUtils.fixResourcePath(var0, var1);
         if (!var2.endsWith(".png")) {
            var2 = var2 + ".png";
         }

         return new ResourceLocation(var1 + "/" + var2);
      }
   }

   private static Map<ResourceLocation, ResourceLocation> parseTextureLocations(
      Properties var0, String var1, CustomGuiProperties.EnumContainer var2, String var3, String var4
   ) {
      HashMap var5 = new HashMap();
      String var6 = var0.getProperty(var1);
      if (var6 != null) {
         ResourceLocation var7 = getGuiTextureLocation(var2);
         ResourceLocation var8 = parseTextureLocation(var6, var4);
         if (var7 != null && var8 != null) {
            var5.put(var7, var8);
         }
      }

      String var16 = var1 + ".";

      for (Object var9 : var0.keySet()) {
         String var10 = (String)var9;
         if (var10.startsWith(var16)) {
            String var11 = var10.substring(var16.length());
            var11 = var11.replace('\\', '/');
            var11 = StrUtils.removePrefixSuffix(var11, "/", ".png");
            String var12 = var3 + var11 + ".png";
            String var13 = var0.getProperty(var10);
            ResourceLocation var14 = new ResourceLocation(var12);
            ResourceLocation var15 = parseTextureLocation(var13, var4);
            var5.put(var14, var15);
         }
      }

      return var5;
   }

   private static ResourceLocation getGuiTextureLocation(CustomGuiProperties.EnumContainer var0) {
      if (var0 == null) {
         return null;
      } else {
         switch (var0) {
            case ANVIL:
               return ANVIL_GUI_TEXTURE;
            case BEACON:
               return BEACON_GUI_TEXTURE;
            case BREWING_STAND:
               return BREWING_STAND_GUI_TEXTURE;
            case CHEST:
               return CHEST_GUI_TEXTURE;
            case CRAFTING:
               return CRAFTING_TABLE_GUI_TEXTURE;
            case CREATIVE:
               return null;
            case DISPENSER:
               return DISPENSER_GUI_TEXTURE;
            case ENCHANTMENT:
               return ENCHANTMENT_TABLE_GUI_TEXTURE;
            case FURNACE:
               return FURNACE_GUI_TEXTURE;
            case HOPPER:
               return HOPPER_GUI_TEXTURE;
            case HORSE:
               return HORSE_GUI_TEXTURE;
            case INVENTORY:
               return INVENTORY_GUI_TEXTURE;
            case SHULKER_BOX:
               return SHULKER_BOX_GUI_TEXTURE;
            case VILLAGER:
               return VILLAGER_GUI_TEXTURE;
            default:
               return null;
         }
      }
   }

   public boolean isValid(String var1) {
      if (this.fileName == null || this.fileName.length() <= 0) {
         warn("No name found: " + var1);
         return false;
      } else if (this.basePath == null) {
         warn("No base path found: " + var1);
         return false;
      } else if (this.container == null) {
         warn("No container found: " + var1);
         return false;
      } else if (this.textureLocations.isEmpty()) {
         warn("No texture found: " + var1);
         return false;
      } else if (this.professions == ConnectedParser.PROFESSIONS_INVALID) {
         warn("Invalid professions or careers: " + var1);
         return false;
      } else if (this.variants == VARIANTS_INVALID) {
         warn("Invalid variants: " + var1);
         return false;
      } else if (this.colors == COLORS_INVALID) {
         warn("Invalid colors: " + var1);
         return false;
      } else {
         return true;
      }
   }

   private static void warn(String var0) {
      Config.warn("[CustomGuis] " + var0);
   }

   private boolean matchesGeneral(CustomGuiProperties.EnumContainer var1, BlockPos var2, IBlockAccess var3) {
      if (this.container != var1) {
         return false;
      } else {
         if (this.biomes != null) {
            BiomeGenBase var4 = var3.getBiomeGenForCoords(var2);
            if (!Matches.biome(var4, this.biomes)) {
               return false;
            }
         }

         return this.heights == null || this.heights.isInRange(var2.getY());
      }
   }

   public boolean matchesPos(CustomGuiProperties.EnumContainer var1, BlockPos var2, IBlockAccess var3, GuiScreen var4) {
      if (!this.matchesGeneral(var1, var2, var3)) {
         return false;
      } else {
         if (this.nbtName != null) {
            String var5 = getName(var4);
            if (!this.nbtName.matchesValue(var5)) {
               return false;
            }
         }

         switch (var1) {
            case BEACON:
               return this.matchesBeacon(var2, var3);
            case CHEST:
               return this.matchesChest(var2, var3);
            case DISPENSER:
               return this.matchesDispenser(var2, var3);
            default:
               return true;
         }
      }
   }

   public static String getName(GuiScreen var0) {
      IWorldNameable var1 = getWorldNameable(var0);
      return var1 == null ? null : var1.getDisplayName().getUnformattedText();
   }

   private static IWorldNameable getWorldNameable(GuiScreen var0) {
      return (IWorldNameable)(var0 instanceof GuiBeacon
         ? getWorldNameable(var0, Reflector.GuiBeacon_tileBeacon)
         : (
            var0 instanceof GuiBrewingStand
               ? getWorldNameable(var0, Reflector.GuiBrewingStand_tileBrewingStand)
               : (
                  var0 instanceof GuiChest
                     ? getWorldNameable(var0, Reflector.GuiChest_lowerChestInventory)
                     : (
                        var0 instanceof GuiDispenser
                           ? ((GuiDispenser)var0).dispenserInventory
                           : (
                              var0 instanceof GuiEnchantment
                                 ? getWorldNameable(var0, Reflector.GuiEnchantment_nameable)
                                 : (
                                    var0 instanceof GuiFurnace
                                       ? getWorldNameable(var0, Reflector.GuiFurnace_tileFurnace)
                                       : (var0 instanceof GuiHopper ? getWorldNameable(var0, Reflector.GuiHopper_hopperInventory) : null)
                                 )
                           )
                     )
               )
         ));
   }

   private static IWorldNameable getWorldNameable(GuiScreen var0, ReflectorField var1) {
      Object var2 = Reflector.getFieldValue(var0, var1);
      return !(var2 instanceof IWorldNameable) ? null : (IWorldNameable)var2;
   }

   private boolean matchesBeacon(BlockPos var1, IBlockAccess var2) {
      TileEntity var3 = var2.getTileEntity(var1);
      if (!(var3 instanceof TileEntityBeacon)) {
         return false;
      } else {
         TileEntityBeacon var4 = (TileEntityBeacon)var3;
         if (this.levels != null) {
            NBTTagCompound var5 = new NBTTagCompound();
            var4.writeToNBT(var5);
            int var6 = var5.getInteger("Levels");
            if (!this.levels.isInRange(var6)) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean matchesChest(BlockPos var1, IBlockAccess var2) {
      TileEntity var3 = var2.getTileEntity(var1);
      if (var3 instanceof TileEntityChest) {
         TileEntityChest var5 = (TileEntityChest)var3;
         return this.matchesChest(var5, var1, var2);
      } else if (var3 instanceof TileEntityEnderChest) {
         TileEntityEnderChest var4 = (TileEntityEnderChest)var3;
         return this.matchesEnderChest(var4, var1, var2);
      } else {
         return false;
      }
   }

   private boolean matchesChest(TileEntityChest var1, BlockPos var2, IBlockAccess var3) {
      boolean var4 = var1.adjacentChestXNeg != null || var1.adjacentChestXPos != null || var1.adjacentChestZNeg != null || var1.adjacentChestZPos != null;
      boolean var5 = var1.getChestType() == 1;
      boolean var6 = CustomGuis.isChristmas;
      return this.matchesChest(var4, var5, var6, false);
   }

   private boolean matchesEnderChest(TileEntityEnderChest var1, BlockPos var2, IBlockAccess var3) {
      return this.matchesChest(false, false, false, true);
   }

   private boolean matchesChest(boolean var1, boolean var2, boolean var3, boolean var4) {
      return this.large != null && this.large != var1
         ? false
         : (
            this.trapped != null && this.trapped != var2
               ? false
               : (this.christmas != null && this.christmas != var3 ? false : this.ender == null || this.ender == var4)
         );
   }

   private boolean matchesDispenser(BlockPos var1, IBlockAccess var2) {
      TileEntity var3 = var2.getTileEntity(var1);
      if (!(var3 instanceof TileEntityDispenser)) {
         return false;
      } else {
         TileEntityDispenser var4 = (TileEntityDispenser)var3;
         if (this.variants != null) {
            CustomGuiProperties.EnumVariant var5 = this.getDispenserVariant(var4);
            if (!Config.equalsOne(var5, this.variants)) {
               return false;
            }
         }

         return true;
      }
   }

   private CustomGuiProperties.EnumVariant getDispenserVariant(TileEntityDispenser var1) {
      return var1 instanceof TileEntityDropper ? CustomGuiProperties.EnumVariant.DROPPER : CustomGuiProperties.EnumVariant.DISPENSER;
   }

   public boolean matchesEntity(CustomGuiProperties.EnumContainer var1, Entity var2, IBlockAccess var3) {
      if (!this.matchesGeneral(var1, var2.getPosition(), var3)) {
         return false;
      } else {
         if (this.nbtName != null) {
            String var4 = var2.getName();
            if (!this.nbtName.matchesValue(var4)) {
               return false;
            }
         }

         switch (var1) {
            case HORSE:
               return this.matchesHorse(var2, var3);
            case VILLAGER:
               return this.matchesVillager(var2, var3);
            default:
               return true;
         }
      }
   }

   private boolean matchesVillager(Entity var1, IBlockAccess var2) {
      if (!(var1 instanceof EntityVillager)) {
         return false;
      } else {
         EntityVillager var3 = (EntityVillager)var1;
         if (this.professions != null) {
            int var4 = var3.getProfession();
            int var5 = Reflector.getFieldValueInt(var3, Reflector.EntityVillager_careerId, -1);
            if (var5 < 0) {
               return false;
            }

            boolean var6 = false;

            for (int var7 = 0; var7 < this.professions.length; var7++) {
               VillagerProfession var8 = this.professions[var7];
               if (var8.matches(var4, var5)) {
                  var6 = true;
                  break;
               }
            }

            if (!var6) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean matchesHorse(Entity var1, IBlockAccess var2) {
      if (!(var1 instanceof EntityHorse)) {
         return false;
      } else {
         EntityHorse var3 = (EntityHorse)var1;
         if (this.variants != null) {
            CustomGuiProperties.EnumVariant var4 = this.getHorseVariant(var3);
            if (!Config.equalsOne(var4, this.variants)) {
               return false;
            }
         }

         return true;
      }
   }

   private CustomGuiProperties.EnumVariant getHorseVariant(EntityHorse var1) {
      int var2 = var1.getHorseType();
      switch (var2) {
         case 0:
            return CustomGuiProperties.EnumVariant.HORSE;
         case 1:
            return CustomGuiProperties.EnumVariant.DONKEY;
         case 2:
            return CustomGuiProperties.EnumVariant.MULE;
         default:
            return null;
      }
   }

   public CustomGuiProperties.EnumContainer getContainer() {
      return this.container;
   }

   public ResourceLocation getTextureLocation(ResourceLocation var1) {
      ResourceLocation var2 = this.textureLocations.get(var1);
      return var2 == null ? var1 : var2;
   }

   @Override
   public String toString() {
      return "name: " + this.fileName + ", container: " + this.container + ", textures: " + this.textureLocations;
   }

   public static enum EnumContainer {
      ANVIL,
      BEACON,
      BREWING_STAND,
      CHEST,
      CRAFTING,
      DISPENSER,
      ENCHANTMENT,
      FURNACE,
      HOPPER,
      HORSE,
      VILLAGER,
      SHULKER_BOX,
      CREATIVE,
      INVENTORY;

      public static final CustomGuiProperties.EnumContainer[] VALUES = values();
   }

   private static enum EnumVariant {
      HORSE,
      DONKEY,
      MULE,
      LLAMA,
      DISPENSER,
      DROPPER;
   }
}
