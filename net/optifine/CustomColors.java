package net.optifine;

import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import javax.imageio.ImageIO;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.BlockStem;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.config.ConnectedParser;
import net.optifine.config.MatchBlock;
import net.optifine.render.RenderEnv;
import net.optifine.util.EntityUtils;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;
import net.optifine.util.StrUtils;
import net.optifine.util.TextureUtils;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

public class CustomColors {
    private static String paletteFormatDefault = "vanilla";
    private static CustomColormap waterColors = null;
    private static CustomColormap foliagePineColors = null;
    private static CustomColormap foliageBirchColors = null;
    private static CustomColormap swampFoliageColors = null;
    private static CustomColormap swampGrassColors = null;
    private static CustomColormap[] colorsBlockColormaps = null;
    private static CustomColormap[][] blockColormaps = (CustomColormap[][])null;
    private static CustomColormap skyColors = null;
    private static CustomColorFader skyColorFader = new CustomColorFader();
    private static CustomColormap fogColors = null;
    private static CustomColorFader fogColorFader = new CustomColorFader();
    private static CustomColormap underwaterColors = null;
    private static CustomColorFader underwaterColorFader = new CustomColorFader();
    private static CustomColormap underlavaColors = null;
    private static CustomColorFader underlavaColorFader = new CustomColorFader();
    private static LightMapPack[] lightMapPacks = null;
    private static int lightmapMinDimensionId = 0;
    private static CustomColormap redstoneColors = null;
    private static CustomColormap xpOrbColors = null;
    private static int xpOrbTime = -1;
    private static CustomColormap durabilityColors = null;
    private static CustomColormap stemColors = null;
    private static CustomColormap stemMelonColors = null;
    private static CustomColormap stemPumpkinColors = null;
    private static CustomColormap myceliumParticleColors = null;
    private static boolean useDefaultGrassFoliageColors = true;
    private static int particleWaterColor = -1;
    private static int particlePortalColor = -1;
    private static int lilyPadColor = -1;
    private static int expBarTextColor = -1;
    private static int bossTextColor = -1;
    private static int signTextColor = -1;
    private static Vec3 fogColorNether = null;
    private static Vec3 fogColorEnd = null;
    private static Vec3 skyColorEnd = null;
    private static int[] spawnEggPrimaryColors = null;
    private static int[] spawnEggSecondaryColors = null;
    private static float[][] wolfCollarColors = (float[][])null;
    private static float[][] sheepColors = (float[][])null;
    private static int[] textColors = null;
    private static int[] mapColorsOriginal = null;
    private static int[] potionColors = null;
    private static final IBlockState BLOCK_STATE_DIRT = Blocks.dirt.getDefaultState();
    private static final IBlockState BLOCK_STATE_WATER = Blocks.water.getDefaultState();
    public static Random random = new Random();
    private static final CustomColors.IColorizer COLORIZER_GRASS = new CustomColors.IColorizer() {
        @Override
        public int getColor(IBlockState par0, IBlockAccess par1, BlockPos par2) {
            BiomeGenBase var4 = CustomColors.getColorBiome(par1, par2);
            return CustomColors.swampGrassColors != null && var4 == BiomeGenBase.swampland
                ? CustomColors.swampGrassColors.getColor(var4, par2)
                : var4.getGrassColorAtPos(par2);
        }

        @Override
        public boolean isColorConstant() {
            return false;
        }
    };
    private static final CustomColors.IColorizer COLORIZER_FOLIAGE = new CustomColors.IColorizer() {
        @Override
        public int getColor(IBlockState par0, IBlockAccess par1, BlockPos par2) {
            BiomeGenBase var4 = CustomColors.getColorBiome(par1, par2);
            return CustomColors.swampFoliageColors != null && var4 == BiomeGenBase.swampland
                ? CustomColors.swampFoliageColors.getColor(var4, par2)
                : var4.getFoliageColorAtPos(par2);
        }

        @Override
        public boolean isColorConstant() {
            return false;
        }
    };
    private static final CustomColors.IColorizer COLORIZER_FOLIAGE_PINE = new CustomColors.IColorizer() {
        @Override
        public int getColor(IBlockState par0, IBlockAccess par1, BlockPos par2) {
            return CustomColors.foliagePineColors != null
                ? CustomColors.foliagePineColors.getColor(par1, par2)
                : ColorizerFoliage.getFoliageColorPine();
        }

        @Override
        public boolean isColorConstant() {
            return CustomColors.foliagePineColors == null;
        }
    };
    private static final CustomColors.IColorizer COLORIZER_FOLIAGE_BIRCH = new CustomColors.IColorizer() {
        @Override
        public int getColor(IBlockState par0, IBlockAccess par1, BlockPos par2) {
            return CustomColors.foliageBirchColors != null
                ? CustomColors.foliageBirchColors.getColor(par1, par2)
                : ColorizerFoliage.getFoliageColorBirch();
        }

        @Override
        public boolean isColorConstant() {
            return CustomColors.foliageBirchColors == null;
        }
    };
    private static final CustomColors.IColorizer COLORIZER_WATER = new CustomColors.IColorizer() {
        @Override
        public int getColor(IBlockState par0, IBlockAccess par1, BlockPos par2) {
            BiomeGenBase var4 = CustomColors.getColorBiome(par1, par2);
            return CustomColors.waterColors != null
                ? CustomColors.waterColors.getColor(var4, par2)
                : var4.waterColorMultiplier;
        }

        @Override
        public boolean isColorConstant() {
            return false;
        }
    };

    public static void update() {
        paletteFormatDefault = "vanilla";
        waterColors = null;
        foliageBirchColors = null;
        foliagePineColors = null;
        swampGrassColors = null;
        swampFoliageColors = null;
        skyColors = null;
        fogColors = null;
        underwaterColors = null;
        underlavaColors = null;
        redstoneColors = null;
        xpOrbColors = null;
        xpOrbTime = -1;
        durabilityColors = null;
        stemColors = null;
        myceliumParticleColors = null;
        lightMapPacks = null;
        particleWaterColor = -1;
        particlePortalColor = -1;
        lilyPadColor = -1;
        expBarTextColor = -1;
        bossTextColor = -1;
        signTextColor = -1;
        fogColorNether = null;
        fogColorEnd = null;
        skyColorEnd = null;
        colorsBlockColormaps = null;
        blockColormaps = (CustomColormap[][])null;
        useDefaultGrassFoliageColors = true;
        spawnEggPrimaryColors = null;
        spawnEggSecondaryColors = null;
        wolfCollarColors = (float[][])null;
        sheepColors = (float[][])null;
        textColors = null;
        setMapColors(mapColorsOriginal);
        potionColors = null;
        paletteFormatDefault = getValidProperty(
            "mcpatcher/color.properties", "palette.format", CustomColormap.FORMAT_STRINGS, "vanilla"
        );
        String var0 = "mcpatcher/colormap/";
        String[] var1 = new String[]{"water.png", "watercolorX.png"};
        waterColors = getCustomColors(var0, var1, 256, 256);
        updateUseDefaultGrassFoliageColors();
        if (Config.isCustomColors()) {
            String[] var2 = new String[]{"pine.png", "pinecolor.png"};
            foliagePineColors = getCustomColors(var0, var2, 256, 256);
            String[] var3 = new String[]{"birch.png", "birchcolor.png"};
            foliageBirchColors = getCustomColors(var0, var3, 256, 256);
            String[] var4 = new String[]{"swampgrass.png", "swampgrasscolor.png"};
            swampGrassColors = getCustomColors(var0, var4, 256, 256);
            String[] var5 = new String[]{"swampfoliage.png", "swampfoliagecolor.png"};
            swampFoliageColors = getCustomColors(var0, var5, 256, 256);
            String[] var6 = new String[]{"sky0.png", "skycolor0.png"};
            skyColors = getCustomColors(var0, var6, 256, 256);
            String[] var7 = new String[]{"fog0.png", "fogcolor0.png"};
            fogColors = getCustomColors(var0, var7, 256, 256);
            String[] var8 = new String[]{"underwater.png", "underwatercolor.png"};
            underwaterColors = getCustomColors(var0, var8, 256, 256);
            String[] var9 = new String[]{"underlava.png", "underlavacolor.png"};
            underlavaColors = getCustomColors(var0, var9, 256, 256);
            String[] var10 = new String[]{"redstone.png", "redstonecolor.png"};
            redstoneColors = getCustomColors(var0, var10, 16, 1);
            xpOrbColors = getCustomColors(var0 + "xporb.png", -1, -1);
            durabilityColors = getCustomColors(var0 + "durability.png", -1, -1);
            String[] var11 = new String[]{"stem.png", "stemcolor.png"};
            stemColors = getCustomColors(var0, var11, 8, 1);
            stemPumpkinColors = getCustomColors(var0 + "pumpkinstem.png", 8, 1);
            stemMelonColors = getCustomColors(var0 + "melonstem.png", 8, 1);
            String[] var12 = new String[]{"myceliumparticle.png", "myceliumparticlecolor.png"};
            myceliumParticleColors = getCustomColors(var0, var12, -1, -1);
            Pair var13 = parseLightMapPacks();
            lightMapPacks = (LightMapPack[])var13.getLeft();
            lightmapMinDimensionId = (Integer)var13.getRight();
            readColorProperties("mcpatcher/color.properties");
            blockColormaps = readBlockColormaps(
                new String[]{var0 + "custom/", var0 + "blocks/"}, colorsBlockColormaps, 256, 256
            );
            updateUseDefaultGrassFoliageColors();
        }
    }

    private static String getValidProperty(String par0, String par1, String[] par2, String par3) {
        try {
            ResourceLocation var4 = new ResourceLocation(par0);
            InputStream var5 = Config.getResourceStream(var4);
            if (var5 == null) {
                return par3;
            } else {
                PropertiesOrdered var6 = new PropertiesOrdered();
                var6.load(var5);
                var5.close();
                String var7 = var6.getProperty(par1);
                if (var7 == null) {
                    return par3;
                } else {
                    List var8 = Arrays.asList(par2);
                    if (!var8.contains(var7)) {
                        warn("Invalid value: " + par1 + "=" + var7);
                        warn("Expected values: " + Config.arrayToString(par2));
                        return par3;
                    } else {
                        dbg("" + par1 + "=" + var7);
                        return var7;
                    }
                }
            }
        } catch (FileNotFoundException var9) {
            return par3;
        } catch (IOException var10) {
            var10.printStackTrace();
            return par3;
        }
    }

    private static Pair<LightMapPack[], Integer> parseLightMapPacks() {
        String var0 = "mcpatcher/lightmap/world";
        String var1 = ".png";
        String[] var2 = ResUtils.collectFiles(var0, var1);
        HashMap var3 = new HashMap();

        for (int var4 = 0; var4 < var2.length; var4++) {
            String var5 = var2[var4];
            String var6 = StrUtils.removePrefixSuffix(var5, var0, var1);
            int var7 = Config.parseInt(var6, Integer.MIN_VALUE);
            if (var7 == Integer.MIN_VALUE) {
                warn("Invalid dimension ID: " + var6 + ", path: " + var5);
            } else {
                var3.put(var7, var5);
            }
        }

        Set var21 = var3.keySet();
        Integer[] var22 = var21.toArray(new Integer[var21.size()]);
        Arrays.sort(var22);
        if (var22.length <= 0) {
            return new ImmutablePair(null, 0);
        }

        int var23 = var22[0];
        int var24 = var22[var22.length - 1];
        int var8 = var24 - var23 + 1;
        CustomColormap[] var9 = new CustomColormap[var8];

        for (int var10 = 0; var10 < var22.length; var10++) {
            Integer var11 = var22[var10];
            String var12 = (String)var3.get(var11);
            CustomColormap var13 = getCustomColors(var12, -1, -1);
            if (var13 != null) {
                if (var13.getWidth() < 16) {
                    warn("Invalid lightmap width: " + var13.getWidth() + ", path: " + var12);
                } else {
                    int var14 = var11 - var23;
                    var9[var14] = var13;
                }
            }
        }

        LightMapPack[] var25 = new LightMapPack[var9.length];

        for (int var26 = 0; var26 < var9.length; var26++) {
            CustomColormap var27 = var9[var26];
            if (var27 != null) {
                String var28 = var27.name;
                String var29 = var27.basePath;
                CustomColormap var15 = getCustomColors(var29 + "/" + var28 + "_rain.png", -1, -1);
                CustomColormap var16 = getCustomColors(var29 + "/" + var28 + "_thunder.png", -1, -1);
                LightMap var17 = new LightMap(var27);
                LightMap var18 = var15 != null ? new LightMap(var15) : null;
                LightMap var19 = var16 != null ? new LightMap(var16) : null;
                LightMapPack var20 = new LightMapPack(var17, var18, var19);
                var25[var26] = var20;
            }
        }

        return new ImmutablePair(var25, var23);
    }

    private static int getTextureHeight(String par0, int par1) {
        try {
            InputStream var2 = Config.getResourceStream(new ResourceLocation(par0));
            if (var2 == null) {
                return par1;
            }

            BufferedImage var3 = ImageIO.read(var2);
            var2.close();
            return var3 == null ? par1 : var3.getHeight();
        } catch (IOException var4) {
            return par1;
        }
    }

    private static void readColorProperties(String par0) {
        try {
            ResourceLocation var1 = new ResourceLocation(par0);
            InputStream var2 = Config.getResourceStream(var1);
            if (var2 == null) {
                return;
            }

            dbg("Loading " + par0);
            PropertiesOrdered var3 = new PropertiesOrdered();
            var3.load(var2);
            var2.close();
            particleWaterColor = readColor(var3, new String[]{"particle.water", "drop.water"});
            particlePortalColor = readColor(var3, "particle.portal");
            lilyPadColor = readColor(var3, "lilypad");
            expBarTextColor = readColor(var3, "text.xpbar");
            bossTextColor = readColor(var3, "text.boss");
            signTextColor = readColor(var3, "text.sign");
            fogColorNether = readColorVec3(var3, "fog.nether");
            fogColorEnd = readColorVec3(var3, "fog.end");
            skyColorEnd = readColorVec3(var3, "sky.end");
            colorsBlockColormaps = readCustomColormaps(var3, par0);
            spawnEggPrimaryColors = readSpawnEggColors(var3, par0, "egg.shell.", "Spawn egg shell");
            spawnEggSecondaryColors = readSpawnEggColors(var3, par0, "egg.spots.", "Spawn egg spot");
            wolfCollarColors = readDyeColors(var3, par0, "collar.", "Wolf collar");
            sheepColors = readDyeColors(var3, par0, "sheep.", "Sheep");
            textColors = readTextColors(var3, par0, "text.code.", "Text");
            int[] var4 = readMapColors(var3, par0, "map.", "Map");
            if (var4 != null) {
                if (mapColorsOriginal == null) {
                    mapColorsOriginal = getMapColors();
                }

                setMapColors(var4);
            }

            potionColors = readPotionColors(var3, par0, "potion.", "Potion");
            xpOrbTime = Config.parseInt(var3.getProperty("xporb.time"), -1);
        } catch (FileNotFoundException var5) {
            return;
        } catch (IOException var6) {
            var6.printStackTrace();
        }
    }

    private static CustomColormap[] readCustomColormaps(Properties par0, String par1) {
        ArrayList var2 = new ArrayList();
        String var3 = "palette.block.";
        HashMap var4 = new HashMap();

        for (Object var6 : par0.keySet()) {
            String var7 = (String)var6;
            String var8 = par0.getProperty(var7);
            if (var7.startsWith(var3)) {
                var4.put(var7, var8);
            }
        }

        String[] var16 = var4.keySet().toArray(new String[var4.size()]);

        for (int var17 = 0; var17 < var16.length; var17++) {
            String var18 = var16[var17];
            String var19 = par0.getProperty(var18);
            dbg("Block palette: " + var18 + " = " + var19);
            String var9 = var18.substring(var3.length());
            String var10 = TextureUtils.getBasePath(par1);
            var9 = TextureUtils.fixResourcePath(var9, var10);
            CustomColormap var11 = getCustomColors(var9, 256, 256);
            if (var11 == null) {
                warn("Colormap not found: " + var9);
            } else {
                ConnectedParser var12 = new ConnectedParser("CustomColors");
                MatchBlock[] var13 = var12.parseMatchBlocks(var19);
                if (var13 != null && var13.length > 0) {
                    for (int var14 = 0; var14 < var13.length; var14++) {
                        MatchBlock var15 = var13[var14];
                        var11.addMatchBlock(var15);
                    }

                    var2.add(var11);
                } else {
                    warn("Invalid match blocks: " + var19);
                }
            }
        }

        return var2.size() <= 0 ? null : var2.toArray(new CustomColormap[var2.size()]);
    }

    private static CustomColormap[][] readBlockColormaps(String[] par0, CustomColormap[] par1, int par2, int par3) {
        String[] var4 = ResUtils.collectFiles(par0, new String[]{".properties"});
        Arrays.sort(var4);
        ArrayList var5 = new ArrayList();

        for (int var6 = 0; var6 < var4.length; var6++) {
            String var7 = var4[var6];
            dbg("Block colormap: " + var7);

            try {
                ResourceLocation var8 = new ResourceLocation("minecraft", var7);
                InputStream var9 = Config.getResourceStream(var8);
                if (var9 == null) {
                    warn("File not found: " + var7);
                } else {
                    PropertiesOrdered var10 = new PropertiesOrdered();
                    var10.load(var9);
                    var9.close();
                    CustomColormap var11 = new CustomColormap(var10, var7, par2, par3, paletteFormatDefault);
                    if (var11.isValid(var7) && var11.isValidMatchBlocks(var7)) {
                        addToBlockList(var11, var5);
                    }
                }
            } catch (FileNotFoundException var12) {
                warn("File not found: " + var7);
            } catch (Exception var13) {
                var13.printStackTrace();
            }
        }

        if (par1 != null) {
            for (int var14 = 0; var14 < par1.length; var14++) {
                CustomColormap var15 = par1[var14];
                addToBlockList(var15, var5);
            }
        }

        return var5.size() <= 0 ? (CustomColormap[][])null : blockListToArray(var5);
    }

    private static void addToBlockList(CustomColormap par0, List par1) {
        int[] var2 = par0.getMatchBlockIds();
        if (var2 != null && var2.length > 0) {
            for (int var3 = 0; var3 < var2.length; var3++) {
                int var4 = var2[var3];
                if (var4 < 0) {
                    warn("Invalid block ID: " + var4);
                } else {
                    addToList(par0, par1, var4);
                }
            }
        } else {
            warn("No match blocks: " + Config.arrayToString(var2));
        }
    }

    private static void addToList(CustomColormap par0, List par1, int par2) {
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

    private static CustomColormap[][] blockListToArray(List par0) {
        CustomColormap[][] var1 = new CustomColormap[par0.size()][];

        for (int var2 = 0; var2 < par0.size(); var2++) {
            List var3 = (List)par0.get(var2);
            if (var3 != null) {
                CustomColormap[] var4 = var3.toArray(new CustomColormap[var3.size()]);
                var1[var2] = var4;
            }
        }

        return var1;
    }

    private static int readColor(Properties par0, String[] par1) {
        for (int var2 = 0; var2 < par1.length; var2++) {
            String var3 = par1[var2];
            int var4 = readColor(par0, var3);
            if (var4 >= 0) {
                return var4;
            }
        }

        return -1;
    }

    private static int readColor(Properties par0, String par1) {
        String var2 = par0.getProperty(par1);
        if (var2 == null) {
            return -1;
        } else {
            var2 = var2.trim();
            int var3 = parseColor(var2);
            if (var3 < 0) {
                warn("Invalid color: " + par1 + " = " + var2);
                return var3;
            } else {
                dbg(par1 + " = " + var2);
                return var3;
            }
        }
    }

    private static int parseColor(String par0) {
        if (par0 == null) {
            return -1;
        }

        par0 = par0.trim();

        try {
            return Integer.parseInt(par0, 16) & 16777215;
        } catch (NumberFormatException var2) {
            return -1;
        }
    }

    private static Vec3 readColorVec3(Properties par0, String par1) {
        int var2 = readColor(par0, par1);
        if (var2 < 0) {
            return null;
        }

        int var3 = var2 >> 16 & 0xFF;
        int var4 = var2 >> 8 & 0xFF;
        int var5 = var2 & 0xFF;
        float var6 = var3 / 255.0F;
        float var7 = var4 / 255.0F;
        float var8 = var5 / 255.0F;
        return new Vec3(var6, var7, var8);
    }

    private static CustomColormap getCustomColors(String par0, String[] par1, int par2, int par3) {
        for (int var4 = 0; var4 < par1.length; var4++) {
            String var5 = par1[var4];
            var5 = par0 + var5;
            CustomColormap var6 = getCustomColors(var5, par2, par3);
            if (var6 != null) {
                return var6;
            }
        }

        return null;
    }

    public static CustomColormap getCustomColors(String par0, int par1, int par2) {
        try {
            ResourceLocation var3 = new ResourceLocation(par0);
            if (!Config.hasResource(var3)) {
                return null;
            }

            dbg("Colormap " + par0);
            PropertiesOrdered var4 = new PropertiesOrdered();
            String var5 = StrUtils.replaceSuffix(par0, ".png", ".properties");
            ResourceLocation var6 = new ResourceLocation(var5);
            if (Config.hasResource(var6)) {
                InputStream var7 = Config.getResourceStream(var6);
                var4.load(var7);
                var7.close();
                dbg("Colormap properties: " + var5);
            } else {
                var4.put("format", paletteFormatDefault);
                var4.put("source", par0);
                var5 = par0;
            }

            CustomColormap var9 = new CustomColormap(var4, var5, par1, par2, paletteFormatDefault);
            return !var9.isValid(var5) ? null : var9;
        } catch (Exception var8) {
            var8.printStackTrace();
            return null;
        }
    }

    public static void updateUseDefaultGrassFoliageColors() {
        useDefaultGrassFoliageColors = foliageBirchColors == null
            && foliagePineColors == null
            && swampGrassColors == null
            && swampFoliageColors == null
            && Config.isSwampColors()
            && Config.isSmoothBiomes();
    }

    public static int getColorMultiplier(
        BakedQuad par0, IBlockState par1, IBlockAccess par2, BlockPos par3, RenderEnv par4
    ) {
        Block var5 = par1.getBlock();
        IBlockState var6 = par4.getBlockState();
        if (blockColormaps != null) {
            if (!par0.hasTintIndex()) {
                if (var5 == Blocks.grass) {
                    var6 = BLOCK_STATE_DIRT;
                }

                if (var5 == Blocks.redstone_wire) {
                    return -1;
                }
            }

            if (var5 == Blocks.double_plant && par4.getMetadata() >= 8) {
                par3 = par3.down();
                var6 = par2.getBlockState(par3);
            }

            CustomColormap var7 = getBlockColormap(var6);
            if (var7 != null) {
                if (Config.isSmoothBiomes() && !var7.isColorConstant()) {
                    return getSmoothColorMultiplier(par1, par2, par3, var7, par4.getColorizerBlockPosM());
                }

                return var7.getColor(par2, par3);
            }
        }

        if (!par0.hasTintIndex()) {
            return -1;
        }

        if (var5 == Blocks.waterlily) {
            return getLilypadColorMultiplier(par2, par3);
        }

        if (var5 == Blocks.redstone_wire) {
            return getRedstoneColor(par4.getBlockState());
        }

        if (var5 instanceof BlockStem) {
            return getStemColorMultiplier(var5, par2, par3, par4);
        }

        if (useDefaultGrassFoliageColors) {
            return -1;
        }

        int var9 = par4.getMetadata();
        CustomColors.IColorizer var8;
        if (var5 == Blocks.grass || var5 == Blocks.tallgrass || var5 == Blocks.double_plant) {
            var8 = COLORIZER_GRASS;
        } else if (var5 == Blocks.double_plant) {
            var8 = COLORIZER_GRASS;
            if (var9 >= 8) {
                par3 = par3.down();
            }
        } else if (var5 == Blocks.leaves) {
            switch (var9 & 3) {
                case 0:
                    var8 = COLORIZER_FOLIAGE;
                    break;
                case 1:
                    var8 = COLORIZER_FOLIAGE_PINE;
                    break;
                case 2:
                    var8 = COLORIZER_FOLIAGE_BIRCH;
                    break;
                default:
                    var8 = COLORIZER_FOLIAGE;
            }
        } else if (var5 == Blocks.leaves2) {
            var8 = COLORIZER_FOLIAGE;
        } else {
            if (var5 != Blocks.vine) {
                return -1;
            }

            var8 = COLORIZER_FOLIAGE;
        }

        return Config.isSmoothBiomes() && !var8.isColorConstant()
            ? getSmoothColorMultiplier(par1, par2, par3, var8, par4.getColorizerBlockPosM())
            : var8.getColor(var6, par2, par3);
    }

    protected static BiomeGenBase getColorBiome(IBlockAccess par0, BlockPos par1) {
        BiomeGenBase var2 = par0.getBiomeGenForCoords(par1);
        if (var2 == BiomeGenBase.swampland && !Config.isSwampColors()) {
            var2 = BiomeGenBase.plains;
        }

        return var2;
    }

    private static CustomColormap getBlockColormap(IBlockState par0) {
        if (blockColormaps == null) {
            return null;
        }

        if (!(par0 instanceof BlockStateBase)) {
            return null;
        }

        BlockStateBase var1 = (BlockStateBase)par0;
        int var2 = var1.getBlockId();
        if (var2 >= 0 && var2 < blockColormaps.length) {
            CustomColormap[] var3 = blockColormaps[var2];
            if (var3 == null) {
                return null;
            }

            for (int var4 = 0; var4 < var3.length; var4++) {
                CustomColormap var5 = var3[var4];
                if (var5.matchesBlock(var1)) {
                    return var5;
                }
            }

            return null;
        } else {
            return null;
        }
    }

    private static int getSmoothColorMultiplier(
        IBlockState par0, IBlockAccess par1, BlockPos par2, CustomColors.IColorizer par3, BlockPosM par4
    ) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = par2.getX();
        int var9 = par2.getY();
        int var10 = par2.getZ();
        BlockPosM var11 = par4;

        for (int var12 = var8 - 1; var12 <= var8 + 1; var12++) {
            for (int var13 = var10 - 1; var13 <= var10 + 1; var13++) {
                var11.setXyz(var12, var9, var13);
                int var14 = par3.getColor(par0, par1, var11);
                var5 += var14 >> 16 & 0xFF;
                var6 += var14 >> 8 & 0xFF;
                var7 += var14 & 0xFF;
            }
        }

        int var15 = var5 / 9;
        int var16 = var6 / 9;
        int var17 = var7 / 9;
        return var15 << 16 | var16 << 8 | var17;
    }

    public static int getFluidColor(IBlockAccess par0, IBlockState par1, BlockPos par2, RenderEnv par3) {
        Block var4 = par1.getBlock();
        CustomColors.IColorizer var5 = getBlockColormap(par1);
        if (var5 == null && par1.getBlock().getMaterial() == Material.water) {
            var5 = COLORIZER_WATER;
        }

        return var5 == null
            ? var4.colorMultiplier(par0, par2, 0)
            : (
                Config.isSmoothBiomes() && !var5.isColorConstant()
                    ? getSmoothColorMultiplier(par1, par0, par2, var5, par3.getColorizerBlockPosM())
                    : var5.getColor(par1, par0, par2)
            );
    }

    public static void updatePortalFX(EntityFX par0) {
        if (particlePortalColor >= 0) {
            int var1 = particlePortalColor;
            int var2 = var1 >> 16 & 0xFF;
            int var3 = var1 >> 8 & 0xFF;
            int var4 = var1 & 0xFF;
            float var5 = var2 / 255.0F;
            float var6 = var3 / 255.0F;
            float var7 = var4 / 255.0F;
            par0.setRBGColorF(var5, var6, var7);
        }
    }

    public static void updateMyceliumFX(EntityFX par0) {
        if (myceliumParticleColors != null) {
            int var1 = myceliumParticleColors.getColorRandom();
            int var2 = var1 >> 16 & 0xFF;
            int var3 = var1 >> 8 & 0xFF;
            int var4 = var1 & 0xFF;
            float var5 = var2 / 255.0F;
            float var6 = var3 / 255.0F;
            float var7 = var4 / 255.0F;
            par0.setRBGColorF(var5, var6, var7);
        }
    }

    private static int getRedstoneColor(IBlockState par0) {
        if (redstoneColors == null) {
            return -1;
        }

        int var1 = getRedstoneLevel(par0, 15);
        return redstoneColors.getColor(var1);
    }

    public static void updateReddustFX(EntityFX par0, IBlockAccess par1, double par2, double par3, double par4) {
        if (redstoneColors != null) {
            IBlockState var8 = par1.getBlockState(new BlockPos(par2, par4, par4));
            int var9 = getRedstoneLevel(var8, 15);
            int var10 = redstoneColors.getColor(var9);
            int var11 = var10 >> 16 & 0xFF;
            int var12 = var10 >> 8 & 0xFF;
            int var13 = var10 & 0xFF;
            float var14 = var11 / 255.0F;
            float var15 = var12 / 255.0F;
            float var16 = var13 / 255.0F;
            par0.setRBGColorF(var14, var15, var16);
        }
    }

    private static int getRedstoneLevel(IBlockState par0, int par1) {
        Block var2 = par0.getBlock();
        if (!(var2 instanceof BlockRedstoneWire)) {
            return par1;
        }

        Comparable var3 = par0.getValue(BlockRedstoneWire.POWER);
        if (!(var3 instanceof Integer)) {
            return par1;
        }

        Integer var4 = (Integer)var3;
        return var4;
    }

    public static float getXpOrbTimer(float par0) {
        if (xpOrbTime <= 0) {
            return par0;
        }

        float var1 = 628.0F / xpOrbTime;
        return par0 * var1;
    }

    public static int getXpOrbColor(float par0) {
        if (xpOrbColors == null) {
            return -1;
        }

        int var1 = (int)Math.round((MathHelper.sin(par0) + 1.0F) * (xpOrbColors.getLength() - 1) / 2.0);
        return xpOrbColors.getColor(var1);
    }

    public static int getDurabilityColor(int par0) {
        if (durabilityColors == null) {
            return -1;
        }

        int var1 = par0 * durabilityColors.getLength() / 255;
        return durabilityColors.getColor(var1);
    }

    public static void updateWaterFX(
        EntityFX par0, IBlockAccess par1, double par2, double par3, double par4, RenderEnv par5
    ) {
        if (waterColors != null || blockColormaps != null || particleWaterColor >= 0) {
            BlockPos var9 = new BlockPos(par2, par4, par4);
            par5.reset(BLOCK_STATE_WATER, var9);
            int var10 = getFluidColor(par1, BLOCK_STATE_WATER, var9, par5);
            int var11 = var10 >> 16 & 0xFF;
            int var12 = var10 >> 8 & 0xFF;
            int var13 = var10 & 0xFF;
            float var14 = var11 / 255.0F;
            float var15 = var12 / 255.0F;
            float var16 = var13 / 255.0F;
            if (particleWaterColor >= 0) {
                int var17 = particleWaterColor >> 16 & 0xFF;
                int var18 = particleWaterColor >> 8 & 0xFF;
                int var19 = particleWaterColor & 0xFF;
                var14 *= var17 / 255.0F;
                var15 *= var18 / 255.0F;
                var16 *= var19 / 255.0F;
            }

            par0.setRBGColorF(var14, var15, var16);
        }
    }

    private static int getLilypadColorMultiplier(IBlockAccess par0, BlockPos par1) {
        return lilyPadColor < 0 ? Blocks.waterlily.colorMultiplier(par0, par1) : lilyPadColor;
    }

    private static Vec3 getFogColorNether(Vec3 par0) {
        return fogColorNether == null ? par0 : fogColorNether;
    }

    private static Vec3 getFogColorEnd(Vec3 par0) {
        return fogColorEnd == null ? par0 : fogColorEnd;
    }

    private static Vec3 getSkyColorEnd(Vec3 par0) {
        return skyColorEnd == null ? par0 : skyColorEnd;
    }

    public static Vec3 getSkyColor(Vec3 par0, IBlockAccess par1, double par2, double par3, double par4) {
        if (skyColors == null) {
            return par0;
        }

        int var8 = skyColors.getColorSmooth(par1, par2, par4, par4, 3);
        int var9 = var8 >> 16 & 0xFF;
        int var10 = var8 >> 8 & 0xFF;
        int var11 = var8 & 0xFF;
        float var12 = var9 / 255.0F;
        float var13 = var10 / 255.0F;
        float var14 = var11 / 255.0F;
        float var15 = (float)par0.xCoord / 0.5F;
        float var16 = (float)par0.yCoord / 0.66275F;
        float var17 = (float)par0.zCoord;
        var12 *= var15;
        var13 *= var16;
        var14 *= var17;
        return skyColorFader.getColor(var12, var13, var14);
    }

    private static Vec3 getFogColor(Vec3 par0, IBlockAccess par1, double par2, double par3, double par4) {
        if (fogColors == null) {
            return par0;
        }

        int var8 = fogColors.getColorSmooth(par1, par2, par4, par4, 3);
        int var9 = var8 >> 16 & 0xFF;
        int var10 = var8 >> 8 & 0xFF;
        int var11 = var8 & 0xFF;
        float var12 = var9 / 255.0F;
        float var13 = var10 / 255.0F;
        float var14 = var11 / 255.0F;
        float var15 = (float)par0.xCoord / 0.753F;
        float var16 = (float)par0.yCoord / 0.8471F;
        float var17 = (float)par0.zCoord;
        var12 *= var15;
        var13 *= var16;
        var14 *= var17;
        return fogColorFader.getColor(var12, var13, var14);
    }

    public static Vec3 getUnderwaterColor(IBlockAccess par0, double par1, double par2, double par3) {
        return getUnderFluidColor(par0, par1, par3, par3, underwaterColors, underwaterColorFader);
    }

    public static Vec3 getUnderlavaColor(IBlockAccess par0, double par1, double par2, double par3) {
        return getUnderFluidColor(par0, par1, par3, par3, underlavaColors, underlavaColorFader);
    }

    public static Vec3 getUnderFluidColor(
        IBlockAccess par0, double par1, double par2, double par3, CustomColormap par4, CustomColorFader par5
    ) {
        if (par4 == null) {
            return null;
        }

        int var9 = par4.getColorSmooth(par0, par1, par3, (double)par5, 3);
        int var10 = var9 >> 16 & 0xFF;
        int var11 = var9 >> 8 & 0xFF;
        int var12 = var9 & 0xFF;
        float var13 = var10 / 255.0F;
        float var14 = var11 / 255.0F;
        float var15 = var12 / 255.0F;
        return par5.getColor(var13, var14, var15);
    }

    private static int getStemColorMultiplier(Block par0, IBlockAccess par1, BlockPos par2, RenderEnv par3) {
        CustomColormap var4 = stemColors;
        if (par0 == Blocks.pumpkin_stem && stemPumpkinColors != null) {
            var4 = stemPumpkinColors;
        }

        if (par0 == Blocks.melon_stem && stemMelonColors != null) {
            var4 = stemMelonColors;
        }

        if (var4 == null) {
            return -1;
        }

        int var5 = par3.getMetadata();
        return var4.getColor(var5);
    }

    public static boolean updateLightmap(World par0, float par1, int[] par2, boolean par3, float par4) {
        if (par0 == null) {
            return false;
        } else if (lightMapPacks == null) {
            return false;
        } else {
            int var5 = par0.provider.getDimensionId();
            int var6 = var5 - lightmapMinDimensionId;
            if (var6 >= 0 && var6 < lightMapPacks.length) {
                LightMapPack var7 = lightMapPacks[var6];
                return var7 == null ? false : var7.updateLightmap(par0, par1, par2, par3, par4);
            } else {
                return false;
            }
        }
    }

    public static Vec3 getWorldFogColor(Vec3 par0, World par1, Entity par2, float par3) {
        int var4 = par1.provider.getDimensionId();
        switch (var4) {
            case -1:
                par0 = getFogColorNether(par0);
                break;
            case 0:
                Minecraft var5 = Minecraft.getMinecraft();
                par0 = getFogColor(par0, var5.theWorld, par2.posX, par2.posY + 1.0, par2.posZ);
                break;
            case 1:
                par0 = getFogColorEnd(par0);
        }

        return par0;
    }

    public static Vec3 getWorldSkyColor(Vec3 par0, World par1, Entity par2, float par3) {
        int var4 = par1.provider.getDimensionId();
        switch (var4) {
            case 0:
                Minecraft var5 = Minecraft.getMinecraft();
                par0 = getSkyColor(par0, var5.theWorld, par2.posX, par2.posY + 1.0, par2.posZ);
                break;
            case 1:
                par0 = getSkyColorEnd(par0);
        }

        return par0;
    }

    private static int[] readSpawnEggColors(Properties par0, String par1, String par2, String par3) {
        ArrayList var4 = new ArrayList();
        Set var5 = par0.keySet();
        int var6 = 0;

        for (Object var8 : var5) {
            String var9 = (String)var8;
            String var10 = par0.getProperty(var9);
            if (var9.startsWith(par2)) {
                String var11 = StrUtils.removePrefix(var9, par2);
                int var12 = EntityUtils.getEntityIdByName(var11);
                if (var12 < 0) {
                    warn("Invalid spawn egg name: " + var9);
                } else {
                    int var13 = parseColor(var10);
                    if (var13 < 0) {
                        warn("Invalid spawn egg color: " + var9 + " = " + var10);
                    } else {
                        while (var4.size() <= var12) {
                            var4.add(-1);
                        }

                        var4.set(var12, var13);
                        var6++;
                    }
                }
            }
        }

        if (var6 <= 0) {
            return null;
        }

        dbg(par3 + " colors: " + var6);
        int[] var14 = new int[var4.size()];

        for (int var15 = 0; var15 < var14.length; var15++) {
            var14[var15] = (Integer)var4.get(var15);
        }

        return var14;
    }

    private static int getSpawnEggColor(ItemMonsterPlacer par0, ItemStack par1, int par2, int par3) {
        int var4 = par1.getMetadata();
        int[] var5 = par2 == 0 ? spawnEggPrimaryColors : spawnEggSecondaryColors;
        if (var5 == null) {
            return par3;
        } else if (var4 >= 0 && var4 < var5.length) {
            int var6 = var5[var4];
            return var6 < 0 ? par3 : var6;
        } else {
            return par3;
        }
    }

    public static int getColorFromItemStack(ItemStack par0, int par1, int par2) {
        if (par0 == null) {
            return par2;
        }

        Item var3 = par0.getItem();
        return var3 == null
            ? par2
            : (var3 instanceof ItemMonsterPlacer ? getSpawnEggColor((ItemMonsterPlacer)var3, par0, par1, par2) : par2);
    }

    private static float[][] readDyeColors(Properties par0, String par1, String par2, String par3) {
        EnumDyeColor[] var4 = EnumDyeColor.values();
        HashMap var5 = new HashMap();

        for (int var6 = 0; var6 < var4.length; var6++) {
            EnumDyeColor var7 = var4[var6];
            var5.put(var7.getName(), var7);
        }

        float[][] var16 = new float[var4.length][];
        int var17 = 0;

        for (Object var9 : par0.keySet()) {
            String var10 = (String)var9;
            String var11 = par0.getProperty(var10);
            if (var10.startsWith(par2)) {
                String var12 = StrUtils.removePrefix(var10, par2);
                if (var12.equals("lightBlue")) {
                    var12 = "light_blue";
                }

                EnumDyeColor var13 = (EnumDyeColor)var5.get(var12);
                int var14 = parseColor(var11);
                if (var13 != null && var14 >= 0) {
                    float[] var15 = new float[]{
                        (var14 >> 16 & 0xFF) / 255.0F, (var14 >> 8 & 0xFF) / 255.0F, (var14 & 0xFF) / 255.0F
                    };
                    var16[var13.ordinal()] = var15;
                    var17++;
                } else {
                    warn("Invalid color: " + var10 + " = " + var11);
                }
            }
        }

        if (var17 <= 0) {
            return (float[][])null;
        }

        dbg(par3 + " colors: " + var17);
        return var16;
    }

    private static float[] getDyeColors(EnumDyeColor par0, float[][] par1, float[] par2) {
        if (par1 == null) {
            return par2;
        }

        if (par0 == null) {
            return par2;
        }

        float[] var3 = par1[par0.ordinal()];
        return var3 == null ? par2 : var3;
    }

    public static float[] getWolfCollarColors(EnumDyeColor par0, float[] par1) {
        return getDyeColors(par0, wolfCollarColors, par1);
    }

    public static float[] getSheepColors(EnumDyeColor par0, float[] par1) {
        return getDyeColors(par0, sheepColors, par1);
    }

    private static int[] readTextColors(Properties par0, String par1, String par2, String par3) {
        int[] var4 = new int[32];
        Arrays.fill(var4, -1);
        int var5 = 0;

        for (Object var7 : par0.keySet()) {
            String var8 = (String)var7;
            String var9 = par0.getProperty(var8);
            if (var8.startsWith(par2)) {
                String var10 = StrUtils.removePrefix(var8, par2);
                int var11 = Config.parseInt(var10, -1);
                int var12 = parseColor(var9);
                if (var11 >= 0 && var11 < var4.length && var12 >= 0) {
                    var4[var11] = var12;
                    var5++;
                } else {
                    warn("Invalid color: " + var8 + " = " + var9);
                }
            }
        }

        if (var5 <= 0) {
            return null;
        }

        dbg(par3 + " colors: " + var5);
        return var4;
    }

    public static int getTextColor(int par0, int par1) {
        if (textColors == null) {
            return par1;
        } else if (par0 >= 0 && par0 < textColors.length) {
            int var2 = textColors[par0];
            return var2 < 0 ? par1 : var2;
        } else {
            return par1;
        }
    }

    private static int[] readMapColors(Properties par0, String par1, String par2, String par3) {
        int[] var4 = new int[MapColor.mapColorArray.length];
        Arrays.fill(var4, -1);
        int var5 = 0;

        for (Object var7 : par0.keySet()) {
            String var8 = (String)var7;
            String var9 = par0.getProperty(var8);
            if (var8.startsWith(par2)) {
                String var10 = StrUtils.removePrefix(var8, par2);
                int var11 = getMapColorIndex(var10);
                int var12 = parseColor(var9);
                if (var11 >= 0 && var11 < var4.length && var12 >= 0) {
                    var4[var11] = var12;
                    var5++;
                } else {
                    warn("Invalid color: " + var8 + " = " + var9);
                }
            }
        }

        if (var5 <= 0) {
            return null;
        }

        dbg(par3 + " colors: " + var5);
        return var4;
    }

    private static int[] readPotionColors(Properties par0, String par1, String par2, String par3) {
        int[] var4 = new int[Potion.potionTypes.length];
        Arrays.fill(var4, -1);
        int var5 = 0;

        for (Object var7 : par0.keySet()) {
            String var8 = (String)var7;
            String var9 = par0.getProperty(var8);
            if (var8.startsWith(par2)) {
                int var10 = getPotionId(var8);
                int var11 = parseColor(var9);
                if (var10 >= 0 && var10 < var4.length && var11 >= 0) {
                    var4[var10] = var11;
                    var5++;
                } else {
                    warn("Invalid color: " + var8 + " = " + var9);
                }
            }
        }

        if (var5 <= 0) {
            return null;
        }

        dbg(par3 + " colors: " + var5);
        return var4;
    }

    private static int getPotionId(String par0) {
        if (par0.equals("potion.water")) {
            return 0;
        }

        Potion[] var1 = Potion.potionTypes;

        for (int var2 = 0; var2 < var1.length; var2++) {
            Potion var3 = var1[var2];
            if (var3 != null && var3.getName().equals(par0)) {
                return var3.getId();
            }
        }

        return -1;
    }

    public static int getPotionColor(int par0, int par1) {
        if (potionColors == null) {
            return par1;
        } else if (par0 >= 0 && par0 < potionColors.length) {
            int var2 = potionColors[par0];
            return var2 < 0 ? par1 : var2;
        } else {
            return par1;
        }
    }

    private static int getMapColorIndex(String par0) {
        return par0 == null
            ? -1
            : (
                par0.equals("air")
                    ? MapColor.airColor.colorIndex
                    : (
                        par0.equals("grass")
                            ? MapColor.grassColor.colorIndex
                            : (
                                par0.equals("sand")
                                    ? MapColor.sandColor.colorIndex
                                    : (
                                        par0.equals("cloth")
                                            ? MapColor.clothColor.colorIndex
                                            : (
                                                par0.equals("tnt")
                                                    ? MapColor.tntColor.colorIndex
                                                    : (
                                                        par0.equals("ice")
                                                            ? MapColor.iceColor.colorIndex
                                                            : (
                                                                par0.equals("iron")
                                                                    ? MapColor.ironColor.colorIndex
                                                                    : (
                                                                        par0.equals("foliage")
                                                                            ? MapColor.foliageColor.colorIndex
                                                                            : (
                                                                                par0.equals("clay")
                                                                                    ? MapColor.clayColor.colorIndex
                                                                                    : (
                                                                                        par0.equals("dirt")
                                                                                            ? MapColor.dirtColor.colorIndex
                                                                                            : (
                                                                                                par0.equals("stone")
                                                                                                    ? MapColor.stoneColor
                                                                                                        .colorIndex
                                                                                                    : (
                                                                                                        par0.equals(
                                                                                                                "water"
                                                                                                            )
                                                                                                            ? MapColor.waterColor
                                                                                                                .colorIndex
                                                                                                            : (
                                                                                                                par0.equals(
                                                                                                                        "wood"
                                                                                                                    )
                                                                                                                    ? MapColor.woodColor
                                                                                                                        .colorIndex
                                                                                                                    : (
                                                                                                                        par0.equals(
                                                                                                                                "quartz"
                                                                                                                            )
                                                                                                                            ? MapColor.quartzColor
                                                                                                                                .colorIndex
                                                                                                                            : (
                                                                                                                                par0.equals(
                                                                                                                                        "gold"
                                                                                                                                    )
                                                                                                                                    ? MapColor.goldColor
                                                                                                                                        .colorIndex
                                                                                                                                    : (
                                                                                                                                        par0.equals(
                                                                                                                                                "diamond"
                                                                                                                                            )
                                                                                                                                            ? MapColor.diamondColor
                                                                                                                                                .colorIndex
                                                                                                                                            : (
                                                                                                                                                par0.equals(
                                                                                                                                                        "lapis"
                                                                                                                                                    )
                                                                                                                                                    ? MapColor.lapisColor
                                                                                                                                                        .colorIndex
                                                                                                                                                    : (
                                                                                                                                                        par0.equals(
                                                                                                                                                                "emerald"
                                                                                                                                                            )
                                                                                                                                                            ? MapColor.emeraldColor
                                                                                                                                                                .colorIndex
                                                                                                                                                            : (
                                                                                                                                                                par0.equals(
                                                                                                                                                                        "podzol"
                                                                                                                                                                    )
                                                                                                                                                                    ? MapColor.obsidianColor
                                                                                                                                                                        .colorIndex
                                                                                                                                                                    : (
                                                                                                                                                                        par0.equals(
                                                                                                                                                                                "netherrack"
                                                                                                                                                                            )
                                                                                                                                                                            ? MapColor.netherrackColor
                                                                                                                                                                                .colorIndex
                                                                                                                                                                            : (
                                                                                                                                                                                par0.equals(
                                                                                                                                                                                            "snow"
                                                                                                                                                                                        )
                                                                                                                                                                                        || par0.equals(
                                                                                                                                                                                            "white"
                                                                                                                                                                                        )
                                                                                                                                                                                    ? MapColor.snowColor
                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                    : (
                                                                                                                                                                                        par0.equals(
                                                                                                                                                                                                    "adobe"
                                                                                                                                                                                                )
                                                                                                                                                                                                || par0.equals(
                                                                                                                                                                                                    "orange"
                                                                                                                                                                                                )
                                                                                                                                                                                            ? MapColor.adobeColor
                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                            : (
                                                                                                                                                                                                par0.equals(
                                                                                                                                                                                                        "magenta"
                                                                                                                                                                                                    )
                                                                                                                                                                                                    ? MapColor.magentaColor
                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                    : (
                                                                                                                                                                                                        !par0.equals(
                                                                                                                                                                                                                    "light_blue"
                                                                                                                                                                                                                )
                                                                                                                                                                                                                && !par0.equals(
                                                                                                                                                                                                                    "lightBlue"
                                                                                                                                                                                                                )
                                                                                                                                                                                                            ? (
                                                                                                                                                                                                                par0.equals(
                                                                                                                                                                                                                        "yellow"
                                                                                                                                                                                                                    )
                                                                                                                                                                                                                    ? MapColor.yellowColor
                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                        par0.equals(
                                                                                                                                                                                                                                "lime"
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                            ? MapColor.limeColor
                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                par0.equals(
                                                                                                                                                                                                                                        "pink"
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                    ? MapColor.pinkColor
                                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                        par0.equals(
                                                                                                                                                                                                                                                "gray"
                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                            ? MapColor.grayColor
                                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                par0.equals(
                                                                                                                                                                                                                                                        "silver"
                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                    ? MapColor.silverColor
                                                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                        par0.equals(
                                                                                                                                                                                                                                                                "cyan"
                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                            ? MapColor.cyanColor
                                                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                par0.equals(
                                                                                                                                                                                                                                                                        "purple"
                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                    ? MapColor.purpleColor
                                                                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                        par0.equals(
                                                                                                                                                                                                                                                                                "blue"
                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                            ? MapColor.blueColor
                                                                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                par0.equals(
                                                                                                                                                                                                                                                                                        "brown"
                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                                    ? MapColor.brownColor
                                                                                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                        par0.equals(
                                                                                                                                                                                                                                                                                                "green"
                                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                                            ? MapColor.greenColor
                                                                                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                par0.equals(
                                                                                                                                                                                                                                                                                                        "red"
                                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                                                    ? MapColor.redColor
                                                                                                                                                                                                                                                                                                        .colorIndex
                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                        par0.equals(
                                                                                                                                                                                                                                                                                                                "black"
                                                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                                                            ? MapColor.blackColor
                                                                                                                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                                                                                                                            : -1
                                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                            )
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                    )
                                                                                                                                                                                                            )
                                                                                                                                                                                                            : MapColor.lightBlueColor
                                                                                                                                                                                                                .colorIndex
                                                                                                                                                                                                    )
                                                                                                                                                                                            )
                                                                                                                                                                                    )
                                                                                                                                                                            )
                                                                                                                                                                    )
                                                                                                                                                            )
                                                                                                                                                    )
                                                                                                                                            )
                                                                                                                                    )
                                                                                                                            )
                                                                                                                    )
                                                                                                            )
                                                                                                    )
                                                                                            )
                                                                                    )
                                                                            )
                                                                    )
                                                            )
                                                    )
                                            )
                                    )
                            )
                    )
            );
    }

    private static int[] getMapColors() {
        MapColor[] var0 = MapColor.mapColorArray;
        int[] var1 = new int[var0.length];
        Arrays.fill(var1, -1);

        for (int var2 = 0; var2 < var0.length && var2 < var1.length; var2++) {
            MapColor var3 = var0[var2];
            if (var3 != null) {
                var1[var2] = var3.colorValue;
            }
        }

        return var1;
    }

    private static void setMapColors(int[] par0) {
        if (par0 != null) {
            MapColor[] var1 = MapColor.mapColorArray;
            boolean var2 = false;

            for (int var3 = 0; var3 < var1.length && var3 < par0.length; var3++) {
                MapColor var4 = var1[var3];
                if (var4 != null) {
                    int var5 = par0[var3];
                    if (var5 >= 0 && var4.colorValue != var5) {
                        var4.colorValue = var5;
                        var2 = true;
                    }
                }
            }

            if (var2) {
                Minecraft.getMinecraft().getTextureManager().reloadBannerTextures();
            }
        }
    }

    private static void dbg(String par0) {
        Config.dbg("CustomColors: " + par0);
    }

    private static void warn(String par0) {
        Config.warn("CustomColors: " + par0);
    }

    public static int getExpBarTextColor(int par0) {
        return expBarTextColor < 0 ? par0 : expBarTextColor;
    }

    public static int getBossTextColor(int par0) {
        return bossTextColor < 0 ? par0 : bossTextColor;
    }

    public static int getSignTextColor(int par0) {
        return signTextColor < 0 ? par0 : signTextColor;
    }

    public interface IColorizer {
        int getColor(IBlockState par0, IBlockAccess par1, BlockPos par2);

        boolean isColorConstant();
    }
}
