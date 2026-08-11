package net.minecraft.world.gen;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.minecraft.util.JsonUtils;
import net.minecraft.world.biome.BiomeGenBase;

public class ChunkProviderSettings {
    public final float coordinateScale;
    public final float heightScale;
    public final float upperLimitScale;
    public final float lowerLimitScale;
    public final float depthNoiseScaleX;
    public final float depthNoiseScaleZ;
    public final float depthNoiseScaleExponent;
    public final float mainNoiseScaleX;
    public final float mainNoiseScaleY;
    public final float mainNoiseScaleZ;
    public final float baseSize;
    public final float stretchY;
    public final float biomeDepthWeight;
    public final float biomeDepthOffSet;
    public final float biomeScaleWeight;
    public final float biomeScaleOffset;
    public final int seaLevel;
    public final boolean useCaves;
    public final boolean useDungeons;
    public final int dungeonChance;
    public final boolean useStrongholds;
    public final boolean useVillages;
    public final boolean useMineShafts;
    public final boolean useTemples;
    public final boolean useMonuments;
    public final boolean useRavines;
    public final boolean useWaterLakes;
    public final int waterLakeChance;
    public final boolean useLavaLakes;
    public final int lavaLakeChance;
    public final boolean useLavaOceans;
    public final int fixedBiome;
    public final int biomeSize;
    public final int riverSize;
    public final int dirtSize;
    public final int dirtCount;
    public final int dirtMinHeight;
    public final int dirtMaxHeight;
    public final int gravelSize;
    public final int gravelCount;
    public final int gravelMinHeight;
    public final int gravelMaxHeight;
    public final int graniteSize;
    public final int graniteCount;
    public final int graniteMinHeight;
    public final int graniteMaxHeight;
    public final int dioriteSize;
    public final int dioriteCount;
    public final int dioriteMinHeight;
    public final int dioriteMaxHeight;
    public final int andesiteSize;
    public final int andesiteCount;
    public final int andesiteMinHeight;
    public final int andesiteMaxHeight;
    public final int coalSize;
    public final int coalCount;
    public final int coalMinHeight;
    public final int coalMaxHeight;
    public final int ironSize;
    public final int ironCount;
    public final int ironMinHeight;
    public final int ironMaxHeight;
    public final int goldSize;
    public final int goldCount;
    public final int goldMinHeight;
    public final int goldMaxHeight;
    public final int redstoneSize;
    public final int redstoneCount;
    public final int redstoneMinHeight;
    public final int redstoneMaxHeight;
    public final int diamondSize;
    public final int diamondCount;
    public final int diamondMinHeight;
    public final int diamondMaxHeight;
    public final int lapisSize;
    public final int lapisCount;
    public final int lapisCenterHeight;
    public final int lapisSpread;

    private ChunkProviderSettings(ChunkProviderSettings.Factory par0) {
        this.coordinateScale = par0.coordinateScale;
        this.heightScale = par0.heightScale;
        this.upperLimitScale = par0.upperLimitScale;
        this.lowerLimitScale = par0.lowerLimitScale;
        this.depthNoiseScaleX = par0.depthNoiseScaleX;
        this.depthNoiseScaleZ = par0.depthNoiseScaleZ;
        this.depthNoiseScaleExponent = par0.depthNoiseScaleExponent;
        this.mainNoiseScaleX = par0.mainNoiseScaleX;
        this.mainNoiseScaleY = par0.mainNoiseScaleY;
        this.mainNoiseScaleZ = par0.mainNoiseScaleZ;
        this.baseSize = par0.baseSize;
        this.stretchY = par0.stretchY;
        this.biomeDepthWeight = par0.biomeDepthWeight;
        this.biomeDepthOffSet = par0.biomeDepthOffset;
        this.biomeScaleWeight = par0.biomeScaleWeight;
        this.biomeScaleOffset = par0.biomeScaleOffset;
        this.seaLevel = par0.seaLevel;
        this.useCaves = par0.useCaves;
        this.useDungeons = par0.useDungeons;
        this.dungeonChance = par0.dungeonChance;
        this.useStrongholds = par0.useStrongholds;
        this.useVillages = par0.useVillages;
        this.useMineShafts = par0.useMineShafts;
        this.useTemples = par0.useTemples;
        this.useMonuments = par0.useMonuments;
        this.useRavines = par0.useRavines;
        this.useWaterLakes = par0.useWaterLakes;
        this.waterLakeChance = par0.waterLakeChance;
        this.useLavaLakes = par0.useLavaLakes;
        this.lavaLakeChance = par0.lavaLakeChance;
        this.useLavaOceans = par0.useLavaOceans;
        this.fixedBiome = par0.fixedBiome;
        this.biomeSize = par0.biomeSize;
        this.riverSize = par0.riverSize;
        this.dirtSize = par0.dirtSize;
        this.dirtCount = par0.dirtCount;
        this.dirtMinHeight = par0.dirtMinHeight;
        this.dirtMaxHeight = par0.dirtMaxHeight;
        this.gravelSize = par0.gravelSize;
        this.gravelCount = par0.gravelCount;
        this.gravelMinHeight = par0.gravelMinHeight;
        this.gravelMaxHeight = par0.gravelMaxHeight;
        this.graniteSize = par0.graniteSize;
        this.graniteCount = par0.graniteCount;
        this.graniteMinHeight = par0.graniteMinHeight;
        this.graniteMaxHeight = par0.graniteMaxHeight;
        this.dioriteSize = par0.dioriteSize;
        this.dioriteCount = par0.dioriteCount;
        this.dioriteMinHeight = par0.dioriteMinHeight;
        this.dioriteMaxHeight = par0.dioriteMaxHeight;
        this.andesiteSize = par0.andesiteSize;
        this.andesiteCount = par0.andesiteCount;
        this.andesiteMinHeight = par0.andesiteMinHeight;
        this.andesiteMaxHeight = par0.andesiteMaxHeight;
        this.coalSize = par0.coalSize;
        this.coalCount = par0.coalCount;
        this.coalMinHeight = par0.coalMinHeight;
        this.coalMaxHeight = par0.coalMaxHeight;
        this.ironSize = par0.ironSize;
        this.ironCount = par0.ironCount;
        this.ironMinHeight = par0.ironMinHeight;
        this.ironMaxHeight = par0.ironMaxHeight;
        this.goldSize = par0.goldSize;
        this.goldCount = par0.goldCount;
        this.goldMinHeight = par0.goldMinHeight;
        this.goldMaxHeight = par0.goldMaxHeight;
        this.redstoneSize = par0.redstoneSize;
        this.redstoneCount = par0.redstoneCount;
        this.redstoneMinHeight = par0.redstoneMinHeight;
        this.redstoneMaxHeight = par0.redstoneMaxHeight;
        this.diamondSize = par0.diamondSize;
        this.diamondCount = par0.diamondCount;
        this.diamondMinHeight = par0.diamondMinHeight;
        this.diamondMaxHeight = par0.diamondMaxHeight;
        this.lapisSize = par0.lapisSize;
        this.lapisCount = par0.lapisCount;
        this.lapisCenterHeight = par0.lapisCenterHeight;
        this.lapisSpread = par0.lapisSpread;
    }

    public static class Factory {
        static final Gson JSON_ADAPTER = new GsonBuilder()
            .registerTypeAdapter(ChunkProviderSettings.Factory.class, new ChunkProviderSettings.Serializer())
            .create();
        public float coordinateScale = 684.412F;
        public float heightScale = 684.412F;
        public float upperLimitScale = 512.0F;
        public float lowerLimitScale = 512.0F;
        public float depthNoiseScaleX = 200.0F;
        public float depthNoiseScaleZ = 200.0F;
        public float depthNoiseScaleExponent = 0.5F;
        public float mainNoiseScaleX = 80.0F;
        public float mainNoiseScaleY = 160.0F;
        public float mainNoiseScaleZ = 80.0F;
        public float baseSize = 8.5F;
        public float stretchY = 12.0F;
        public float biomeDepthWeight = 1.0F;
        public float biomeDepthOffset = 0.0F;
        public float biomeScaleWeight = 1.0F;
        public float biomeScaleOffset = 0.0F;
        public int seaLevel = 63;
        public boolean useCaves = true;
        public boolean useDungeons = true;
        public int dungeonChance = 8;
        public boolean useStrongholds = true;
        public boolean useVillages = true;
        public boolean useMineShafts = true;
        public boolean useTemples = true;
        public boolean useMonuments = true;
        public boolean useRavines = true;
        public boolean useWaterLakes = true;
        public int waterLakeChance = 4;
        public boolean useLavaLakes = true;
        public int lavaLakeChance = 80;
        public boolean useLavaOceans = false;
        public int fixedBiome = -1;
        public int biomeSize = 4;
        public int riverSize = 4;
        public int dirtSize = 33;
        public int dirtCount = 10;
        public int dirtMinHeight = 0;
        public int dirtMaxHeight = 256;
        public int gravelSize = 33;
        public int gravelCount = 8;
        public int gravelMinHeight = 0;
        public int gravelMaxHeight = 256;
        public int graniteSize = 33;
        public int graniteCount = 10;
        public int graniteMinHeight = 0;
        public int graniteMaxHeight = 80;
        public int dioriteSize = 33;
        public int dioriteCount = 10;
        public int dioriteMinHeight = 0;
        public int dioriteMaxHeight = 80;
        public int andesiteSize = 33;
        public int andesiteCount = 10;
        public int andesiteMinHeight = 0;
        public int andesiteMaxHeight = 80;
        public int coalSize = 17;
        public int coalCount = 20;
        public int coalMinHeight = 0;
        public int coalMaxHeight = 128;
        public int ironSize = 9;
        public int ironCount = 20;
        public int ironMinHeight = 0;
        public int ironMaxHeight = 64;
        public int goldSize = 9;
        public int goldCount = 2;
        public int goldMinHeight = 0;
        public int goldMaxHeight = 32;
        public int redstoneSize = 8;
        public int redstoneCount = 8;
        public int redstoneMinHeight = 0;
        public int redstoneMaxHeight = 16;
        public int diamondSize = 8;
        public int diamondCount = 1;
        public int diamondMinHeight = 0;
        public int diamondMaxHeight = 16;
        public int lapisSize = 7;
        public int lapisCount = 1;
        public int lapisCenterHeight = 16;
        public int lapisSpread = 16;

        public static ChunkProviderSettings.Factory jsonToFactory(String par0) {
            if (par0.length() == 0) {
                return new ChunkProviderSettings.Factory();
            }

            try {
                return (ChunkProviderSettings.Factory)JSON_ADAPTER.fromJson(par0, ChunkProviderSettings.Factory.class);
            } catch (Exception var2) {
                return new ChunkProviderSettings.Factory();
            }
        }

        @Override
        public String toString() {
            return JSON_ADAPTER.toJson(this);
        }

        public Factory() {
            this.func_177863_a();
        }

        public void func_177863_a() {
            this.coordinateScale = 684.412F;
            this.heightScale = 684.412F;
            this.upperLimitScale = 512.0F;
            this.lowerLimitScale = 512.0F;
            this.depthNoiseScaleX = 200.0F;
            this.depthNoiseScaleZ = 200.0F;
            this.depthNoiseScaleExponent = 0.5F;
            this.mainNoiseScaleX = 80.0F;
            this.mainNoiseScaleY = 160.0F;
            this.mainNoiseScaleZ = 80.0F;
            this.baseSize = 8.5F;
            this.stretchY = 12.0F;
            this.biomeDepthWeight = 1.0F;
            this.biomeDepthOffset = 0.0F;
            this.biomeScaleWeight = 1.0F;
            this.biomeScaleOffset = 0.0F;
            this.seaLevel = 63;
            this.useCaves = true;
            this.useDungeons = true;
            this.dungeonChance = 8;
            this.useStrongholds = true;
            this.useVillages = true;
            this.useMineShafts = true;
            this.useTemples = true;
            this.useMonuments = true;
            this.useRavines = true;
            this.useWaterLakes = true;
            this.waterLakeChance = 4;
            this.useLavaLakes = true;
            this.lavaLakeChance = 80;
            this.useLavaOceans = false;
            this.fixedBiome = -1;
            this.biomeSize = 4;
            this.riverSize = 4;
            this.dirtSize = 33;
            this.dirtCount = 10;
            this.dirtMinHeight = 0;
            this.dirtMaxHeight = 256;
            this.gravelSize = 33;
            this.gravelCount = 8;
            this.gravelMinHeight = 0;
            this.gravelMaxHeight = 256;
            this.graniteSize = 33;
            this.graniteCount = 10;
            this.graniteMinHeight = 0;
            this.graniteMaxHeight = 80;
            this.dioriteSize = 33;
            this.dioriteCount = 10;
            this.dioriteMinHeight = 0;
            this.dioriteMaxHeight = 80;
            this.andesiteSize = 33;
            this.andesiteCount = 10;
            this.andesiteMinHeight = 0;
            this.andesiteMaxHeight = 80;
            this.coalSize = 17;
            this.coalCount = 20;
            this.coalMinHeight = 0;
            this.coalMaxHeight = 128;
            this.ironSize = 9;
            this.ironCount = 20;
            this.ironMinHeight = 0;
            this.ironMaxHeight = 64;
            this.goldSize = 9;
            this.goldCount = 2;
            this.goldMinHeight = 0;
            this.goldMaxHeight = 32;
            this.redstoneSize = 8;
            this.redstoneCount = 8;
            this.redstoneMinHeight = 0;
            this.redstoneMaxHeight = 16;
            this.diamondSize = 8;
            this.diamondCount = 1;
            this.diamondMinHeight = 0;
            this.diamondMaxHeight = 16;
            this.lapisSize = 7;
            this.lapisCount = 1;
            this.lapisCenterHeight = 16;
            this.lapisSpread = 16;
        }

        @Override
        public boolean equals(Object par0) {
            if (this == par0) {
                return true;
            } else if (par0 != null && this.getClass() == par0.getClass()) {
                ChunkProviderSettings.Factory var2 = (ChunkProviderSettings.Factory)par0;
                return this.andesiteCount != var2.andesiteCount
                    ? false
                    : (
                        this.andesiteMaxHeight != var2.andesiteMaxHeight
                            ? false
                            : (
                                this.andesiteMinHeight != var2.andesiteMinHeight
                                    ? false
                                    : (
                                        this.andesiteSize != var2.andesiteSize
                                            ? false
                                            : (
                                                Float.compare(var2.baseSize, this.baseSize) != 0
                                                    ? false
                                                    : (
                                                        Float.compare(var2.biomeDepthOffset, this.biomeDepthOffset)
                                                                != 0
                                                            ? false
                                                            : (
                                                                Float.compare(
                                                                            var2.biomeDepthWeight,
                                                                            this.biomeDepthWeight
                                                                        )
                                                                        != 0
                                                                    ? false
                                                                    : (
                                                                        Float.compare(
                                                                                    var2.biomeScaleOffset,
                                                                                    this.biomeScaleOffset
                                                                                )
                                                                                != 0
                                                                            ? false
                                                                            : (
                                                                                Float.compare(
                                                                                            var2.biomeScaleWeight,
                                                                                            this.biomeScaleWeight
                                                                                        )
                                                                                        != 0
                                                                                    ? false
                                                                                    : (
                                                                                        this.biomeSize
                                                                                                != var2.biomeSize
                                                                                            ? false
                                                                                            : (
                                                                                                this.coalCount
                                                                                                        != var2.coalCount
                                                                                                    ? false
                                                                                                    : (
                                                                                                        this.coalMaxHeight
                                                                                                                != var2.coalMaxHeight
                                                                                                            ? false
                                                                                                            : (
                                                                                                                this.coalMinHeight
                                                                                                                        != var2.coalMinHeight
                                                                                                                    ? false
                                                                                                                    : (
                                                                                                                        this.coalSize
                                                                                                                                != var2.coalSize
                                                                                                                            ? false
                                                                                                                            : (
                                                                                                                                Float.compare(
                                                                                                                                            var2.coordinateScale,
                                                                                                                                            this.coordinateScale
                                                                                                                                        )
                                                                                                                                        != 0
                                                                                                                                    ? false
                                                                                                                                    : (
                                                                                                                                        Float.compare(
                                                                                                                                                    var2.depthNoiseScaleExponent,
                                                                                                                                                    this.depthNoiseScaleExponent
                                                                                                                                                )
                                                                                                                                                != 0
                                                                                                                                            ? false
                                                                                                                                            : (
                                                                                                                                                Float.compare(
                                                                                                                                                            var2.depthNoiseScaleX,
                                                                                                                                                            this.depthNoiseScaleX
                                                                                                                                                        )
                                                                                                                                                        != 0
                                                                                                                                                    ? false
                                                                                                                                                    : (
                                                                                                                                                        Float.compare(
                                                                                                                                                                    var2.depthNoiseScaleZ,
                                                                                                                                                                    this.depthNoiseScaleZ
                                                                                                                                                                )
                                                                                                                                                                != 0
                                                                                                                                                            ? false
                                                                                                                                                            : (
                                                                                                                                                                this.diamondCount
                                                                                                                                                                        != var2.diamondCount
                                                                                                                                                                    ? false
                                                                                                                                                                    : (
                                                                                                                                                                        this.diamondMaxHeight
                                                                                                                                                                                != var2.diamondMaxHeight
                                                                                                                                                                            ? false
                                                                                                                                                                            : (
                                                                                                                                                                                this.diamondMinHeight
                                                                                                                                                                                        != var2.diamondMinHeight
                                                                                                                                                                                    ? false
                                                                                                                                                                                    : (
                                                                                                                                                                                        this.diamondSize
                                                                                                                                                                                                != var2.diamondSize
                                                                                                                                                                                            ? false
                                                                                                                                                                                            : (
                                                                                                                                                                                                this.dioriteCount
                                                                                                                                                                                                        != var2.dioriteCount
                                                                                                                                                                                                    ? false
                                                                                                                                                                                                    : (
                                                                                                                                                                                                        this.dioriteMaxHeight
                                                                                                                                                                                                                != var2.dioriteMaxHeight
                                                                                                                                                                                                            ? false
                                                                                                                                                                                                            : (
                                                                                                                                                                                                                this.dioriteMinHeight
                                                                                                                                                                                                                        != var2.dioriteMinHeight
                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                        this.dioriteSize
                                                                                                                                                                                                                                != var2.dioriteSize
                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                this.dirtCount
                                                                                                                                                                                                                                        != var2.dirtCount
                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                        this.dirtMaxHeight
                                                                                                                                                                                                                                                != var2.dirtMaxHeight
                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                this.dirtMinHeight
                                                                                                                                                                                                                                                        != var2.dirtMinHeight
                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                        this.dirtSize
                                                                                                                                                                                                                                                                != var2.dirtSize
                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                this.dungeonChance
                                                                                                                                                                                                                                                                        != var2.dungeonChance
                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                        this.fixedBiome
                                                                                                                                                                                                                                                                                != var2.fixedBiome
                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                this.goldCount
                                                                                                                                                                                                                                                                                        != var2.goldCount
                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                        this.goldMaxHeight
                                                                                                                                                                                                                                                                                                != var2.goldMaxHeight
                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                this.goldMinHeight
                                                                                                                                                                                                                                                                                                        != var2.goldMinHeight
                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                        this.goldSize
                                                                                                                                                                                                                                                                                                                != var2.goldSize
                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                this.graniteCount
                                                                                                                                                                                                                                                                                                                        != var2.graniteCount
                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                        this.graniteMaxHeight
                                                                                                                                                                                                                                                                                                                                != var2.graniteMaxHeight
                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                this.graniteMinHeight
                                                                                                                                                                                                                                                                                                                                        != var2.graniteMinHeight
                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                        this.graniteSize
                                                                                                                                                                                                                                                                                                                                                != var2.graniteSize
                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                this.gravelCount
                                                                                                                                                                                                                                                                                                                                                        != var2.gravelCount
                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                        this.gravelMaxHeight
                                                                                                                                                                                                                                                                                                                                                                != var2.gravelMaxHeight
                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                this.gravelMinHeight
                                                                                                                                                                                                                                                                                                                                                                        != var2.gravelMinHeight
                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                        this.gravelSize
                                                                                                                                                                                                                                                                                                                                                                                != var2.gravelSize
                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                Float.compare(
                                                                                                                                                                                                                                                                                                                                                                                            var2.heightScale,
                                                                                                                                                                                                                                                                                                                                                                                            this.heightScale
                                                                                                                                                                                                                                                                                                                                                                                        )
                                                                                                                                                                                                                                                                                                                                                                                        != 0
                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                        this.ironCount
                                                                                                                                                                                                                                                                                                                                                                                                != var2.ironCount
                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                this.ironMaxHeight
                                                                                                                                                                                                                                                                                                                                                                                                        != var2.ironMaxHeight
                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                        this.ironMinHeight
                                                                                                                                                                                                                                                                                                                                                                                                                != var2.ironMinHeight
                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                this.ironSize
                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.ironSize
                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                        this.lapisCenterHeight
                                                                                                                                                                                                                                                                                                                                                                                                                                != var2.lapisCenterHeight
                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                this.lapisCount
                                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.lapisCount
                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                        this.lapisSize
                                                                                                                                                                                                                                                                                                                                                                                                                                                != var2.lapisSize
                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                this.lapisSpread
                                                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.lapisSpread
                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                        this.lavaLakeChance
                                                                                                                                                                                                                                                                                                                                                                                                                                                                != var2.lavaLakeChance
                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                Float.compare(
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            var2.lowerLimitScale,
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            this.lowerLimitScale
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        )
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != 0
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        Float.compare(
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    var2.mainNoiseScaleX,
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    this.mainNoiseScaleX
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                != 0
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                Float.compare(
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            var2.mainNoiseScaleY,
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            this.mainNoiseScaleY
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        )
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != 0
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        Float.compare(
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    var2.mainNoiseScaleZ,
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    this.mainNoiseScaleZ
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                != 0
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                this.redstoneCount
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.redstoneCount
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        this.redstoneMaxHeight
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                != var2.redstoneMaxHeight
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                this.redstoneMinHeight
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.redstoneMinHeight
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        this.redstoneSize
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                != var2.redstoneSize
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                this.riverSize
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.riverSize
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        this.seaLevel
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                != var2.seaLevel
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                Float.compare(
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            var2.stretchY,
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            this.stretchY
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        )
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != 0
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        Float.compare(
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    var2.upperLimitScale,
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    this.upperLimitScale
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                != 0
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                this.useCaves
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.useCaves
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        this.useDungeons
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                != var2.useDungeons
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                this.useLavaLakes
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.useLavaLakes
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        this.useLavaOceans
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                != var2.useLavaOceans
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                this.useMineShafts
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.useMineShafts
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        this.useRavines
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                != var2.useRavines
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                this.useStrongholds
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.useStrongholds
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        this.useTemples
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                != var2.useTemples
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                this.useMonuments
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.useMonuments
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        this.useVillages
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                != var2.useVillages
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            : (
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                this.useWaterLakes
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        != var2.useWaterLakes
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ? false
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    : this.waterLakeChance
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        == var2.waterLakeChance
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
                                                                    )
                                                            )
                                                    )
                                            )
                                    )
                            )
                    );
            } else {
                return false;
            }
        }

        @Override
        public int hashCode() {
            int var1 = this.coordinateScale != 0.0F ? Float.floatToIntBits(this.coordinateScale) : 0;
            var1 = 31 * var1 + (this.heightScale != 0.0F ? Float.floatToIntBits(this.heightScale) : 0);
            var1 = 31 * var1 + (this.upperLimitScale != 0.0F ? Float.floatToIntBits(this.upperLimitScale) : 0);
            var1 = 31 * var1 + (this.lowerLimitScale != 0.0F ? Float.floatToIntBits(this.lowerLimitScale) : 0);
            var1 = 31 * var1 + (this.depthNoiseScaleX != 0.0F ? Float.floatToIntBits(this.depthNoiseScaleX) : 0);
            var1 = 31 * var1 + (this.depthNoiseScaleZ != 0.0F ? Float.floatToIntBits(this.depthNoiseScaleZ) : 0);
            var1 = 31 * var1
                + (this.depthNoiseScaleExponent != 0.0F ? Float.floatToIntBits(this.depthNoiseScaleExponent) : 0);
            var1 = 31 * var1 + (this.mainNoiseScaleX != 0.0F ? Float.floatToIntBits(this.mainNoiseScaleX) : 0);
            var1 = 31 * var1 + (this.mainNoiseScaleY != 0.0F ? Float.floatToIntBits(this.mainNoiseScaleY) : 0);
            var1 = 31 * var1 + (this.mainNoiseScaleZ != 0.0F ? Float.floatToIntBits(this.mainNoiseScaleZ) : 0);
            var1 = 31 * var1 + (this.baseSize != 0.0F ? Float.floatToIntBits(this.baseSize) : 0);
            var1 = 31 * var1 + (this.stretchY != 0.0F ? Float.floatToIntBits(this.stretchY) : 0);
            var1 = 31 * var1 + (this.biomeDepthWeight != 0.0F ? Float.floatToIntBits(this.biomeDepthWeight) : 0);
            var1 = 31 * var1 + (this.biomeDepthOffset != 0.0F ? Float.floatToIntBits(this.biomeDepthOffset) : 0);
            var1 = 31 * var1 + (this.biomeScaleWeight != 0.0F ? Float.floatToIntBits(this.biomeScaleWeight) : 0);
            var1 = 31 * var1 + (this.biomeScaleOffset != 0.0F ? Float.floatToIntBits(this.biomeScaleOffset) : 0);
            var1 = 31 * var1 + this.seaLevel;
            var1 = 31 * var1 + (this.useCaves ? 1 : 0);
            var1 = 31 * var1 + (this.useDungeons ? 1 : 0);
            var1 = 31 * var1 + this.dungeonChance;
            var1 = 31 * var1 + (this.useStrongholds ? 1 : 0);
            var1 = 31 * var1 + (this.useVillages ? 1 : 0);
            var1 = 31 * var1 + (this.useMineShafts ? 1 : 0);
            var1 = 31 * var1 + (this.useTemples ? 1 : 0);
            var1 = 31 * var1 + (this.useMonuments ? 1 : 0);
            var1 = 31 * var1 + (this.useRavines ? 1 : 0);
            var1 = 31 * var1 + (this.useWaterLakes ? 1 : 0);
            var1 = 31 * var1 + this.waterLakeChance;
            var1 = 31 * var1 + (this.useLavaLakes ? 1 : 0);
            var1 = 31 * var1 + this.lavaLakeChance;
            var1 = 31 * var1 + (this.useLavaOceans ? 1 : 0);
            var1 = 31 * var1 + this.fixedBiome;
            var1 = 31 * var1 + this.biomeSize;
            var1 = 31 * var1 + this.riverSize;
            var1 = 31 * var1 + this.dirtSize;
            var1 = 31 * var1 + this.dirtCount;
            var1 = 31 * var1 + this.dirtMinHeight;
            var1 = 31 * var1 + this.dirtMaxHeight;
            var1 = 31 * var1 + this.gravelSize;
            var1 = 31 * var1 + this.gravelCount;
            var1 = 31 * var1 + this.gravelMinHeight;
            var1 = 31 * var1 + this.gravelMaxHeight;
            var1 = 31 * var1 + this.graniteSize;
            var1 = 31 * var1 + this.graniteCount;
            var1 = 31 * var1 + this.graniteMinHeight;
            var1 = 31 * var1 + this.graniteMaxHeight;
            var1 = 31 * var1 + this.dioriteSize;
            var1 = 31 * var1 + this.dioriteCount;
            var1 = 31 * var1 + this.dioriteMinHeight;
            var1 = 31 * var1 + this.dioriteMaxHeight;
            var1 = 31 * var1 + this.andesiteSize;
            var1 = 31 * var1 + this.andesiteCount;
            var1 = 31 * var1 + this.andesiteMinHeight;
            var1 = 31 * var1 + this.andesiteMaxHeight;
            var1 = 31 * var1 + this.coalSize;
            var1 = 31 * var1 + this.coalCount;
            var1 = 31 * var1 + this.coalMinHeight;
            var1 = 31 * var1 + this.coalMaxHeight;
            var1 = 31 * var1 + this.ironSize;
            var1 = 31 * var1 + this.ironCount;
            var1 = 31 * var1 + this.ironMinHeight;
            var1 = 31 * var1 + this.ironMaxHeight;
            var1 = 31 * var1 + this.goldSize;
            var1 = 31 * var1 + this.goldCount;
            var1 = 31 * var1 + this.goldMinHeight;
            var1 = 31 * var1 + this.goldMaxHeight;
            var1 = 31 * var1 + this.redstoneSize;
            var1 = 31 * var1 + this.redstoneCount;
            var1 = 31 * var1 + this.redstoneMinHeight;
            var1 = 31 * var1 + this.redstoneMaxHeight;
            var1 = 31 * var1 + this.diamondSize;
            var1 = 31 * var1 + this.diamondCount;
            var1 = 31 * var1 + this.diamondMinHeight;
            var1 = 31 * var1 + this.diamondMaxHeight;
            var1 = 31 * var1 + this.lapisSize;
            var1 = 31 * var1 + this.lapisCount;
            var1 = 31 * var1 + this.lapisCenterHeight;
            return 31 * var1 + this.lapisSpread;
        }

        public ChunkProviderSettings func_177864_b() {
            return new ChunkProviderSettings(this);
        }
    }

    public static class Serializer
        implements JsonDeserializer<ChunkProviderSettings.Factory>,
        JsonSerializer<ChunkProviderSettings.Factory> {
        public ChunkProviderSettings.Factory deserialize(JsonElement par0, Type par1, JsonDeserializationContext par2) throws JsonParseException {
            JsonObject var4 = par0.getAsJsonObject();
            ChunkProviderSettings.Factory var5 = new ChunkProviderSettings.Factory();

            try {
                var5.coordinateScale = JsonUtils.getFloat(var4, "coordinateScale", var5.coordinateScale);
                var5.heightScale = JsonUtils.getFloat(var4, "heightScale", var5.heightScale);
                var5.lowerLimitScale = JsonUtils.getFloat(var4, "lowerLimitScale", var5.lowerLimitScale);
                var5.upperLimitScale = JsonUtils.getFloat(var4, "upperLimitScale", var5.upperLimitScale);
                var5.depthNoiseScaleX = JsonUtils.getFloat(var4, "depthNoiseScaleX", var5.depthNoiseScaleX);
                var5.depthNoiseScaleZ = JsonUtils.getFloat(var4, "depthNoiseScaleZ", var5.depthNoiseScaleZ);
                var5.depthNoiseScaleExponent = JsonUtils.getFloat(
                    var4, "depthNoiseScaleExponent", var5.depthNoiseScaleExponent
                );
                var5.mainNoiseScaleX = JsonUtils.getFloat(var4, "mainNoiseScaleX", var5.mainNoiseScaleX);
                var5.mainNoiseScaleY = JsonUtils.getFloat(var4, "mainNoiseScaleY", var5.mainNoiseScaleY);
                var5.mainNoiseScaleZ = JsonUtils.getFloat(var4, "mainNoiseScaleZ", var5.mainNoiseScaleZ);
                var5.baseSize = JsonUtils.getFloat(var4, "baseSize", var5.baseSize);
                var5.stretchY = JsonUtils.getFloat(var4, "stretchY", var5.stretchY);
                var5.biomeDepthWeight = JsonUtils.getFloat(var4, "biomeDepthWeight", var5.biomeDepthWeight);
                var5.biomeDepthOffset = JsonUtils.getFloat(var4, "biomeDepthOffset", var5.biomeDepthOffset);
                var5.biomeScaleWeight = JsonUtils.getFloat(var4, "biomeScaleWeight", var5.biomeScaleWeight);
                var5.biomeScaleOffset = JsonUtils.getFloat(var4, "biomeScaleOffset", var5.biomeScaleOffset);
                var5.seaLevel = JsonUtils.getInt(var4, "seaLevel", var5.seaLevel);
                var5.useCaves = JsonUtils.getBoolean(var4, "useCaves", var5.useCaves);
                var5.useDungeons = JsonUtils.getBoolean(var4, "useDungeons", var5.useDungeons);
                var5.dungeonChance = JsonUtils.getInt(var4, "dungeonChance", var5.dungeonChance);
                var5.useStrongholds = JsonUtils.getBoolean(var4, "useStrongholds", var5.useStrongholds);
                var5.useVillages = JsonUtils.getBoolean(var4, "useVillages", var5.useVillages);
                var5.useMineShafts = JsonUtils.getBoolean(var4, "useMineShafts", var5.useMineShafts);
                var5.useTemples = JsonUtils.getBoolean(var4, "useTemples", var5.useTemples);
                var5.useMonuments = JsonUtils.getBoolean(var4, "useMonuments", var5.useMonuments);
                var5.useRavines = JsonUtils.getBoolean(var4, "useRavines", var5.useRavines);
                var5.useWaterLakes = JsonUtils.getBoolean(var4, "useWaterLakes", var5.useWaterLakes);
                var5.waterLakeChance = JsonUtils.getInt(var4, "waterLakeChance", var5.waterLakeChance);
                var5.useLavaLakes = JsonUtils.getBoolean(var4, "useLavaLakes", var5.useLavaLakes);
                var5.lavaLakeChance = JsonUtils.getInt(var4, "lavaLakeChance", var5.lavaLakeChance);
                var5.useLavaOceans = JsonUtils.getBoolean(var4, "useLavaOceans", var5.useLavaOceans);
                var5.fixedBiome = JsonUtils.getInt(var4, "fixedBiome", var5.fixedBiome);
                if (var5.fixedBiome >= 38 || var5.fixedBiome < -1) {
                    var5.fixedBiome = -1;
                } else if (var5.fixedBiome >= BiomeGenBase.hell.biomeID) {
                    var5.fixedBiome += 2;
                }

                var5.biomeSize = JsonUtils.getInt(var4, "biomeSize", var5.biomeSize);
                var5.riverSize = JsonUtils.getInt(var4, "riverSize", var5.riverSize);
                var5.dirtSize = JsonUtils.getInt(var4, "dirtSize", var5.dirtSize);
                var5.dirtCount = JsonUtils.getInt(var4, "dirtCount", var5.dirtCount);
                var5.dirtMinHeight = JsonUtils.getInt(var4, "dirtMinHeight", var5.dirtMinHeight);
                var5.dirtMaxHeight = JsonUtils.getInt(var4, "dirtMaxHeight", var5.dirtMaxHeight);
                var5.gravelSize = JsonUtils.getInt(var4, "gravelSize", var5.gravelSize);
                var5.gravelCount = JsonUtils.getInt(var4, "gravelCount", var5.gravelCount);
                var5.gravelMinHeight = JsonUtils.getInt(var4, "gravelMinHeight", var5.gravelMinHeight);
                var5.gravelMaxHeight = JsonUtils.getInt(var4, "gravelMaxHeight", var5.gravelMaxHeight);
                var5.graniteSize = JsonUtils.getInt(var4, "graniteSize", var5.graniteSize);
                var5.graniteCount = JsonUtils.getInt(var4, "graniteCount", var5.graniteCount);
                var5.graniteMinHeight = JsonUtils.getInt(var4, "graniteMinHeight", var5.graniteMinHeight);
                var5.graniteMaxHeight = JsonUtils.getInt(var4, "graniteMaxHeight", var5.graniteMaxHeight);
                var5.dioriteSize = JsonUtils.getInt(var4, "dioriteSize", var5.dioriteSize);
                var5.dioriteCount = JsonUtils.getInt(var4, "dioriteCount", var5.dioriteCount);
                var5.dioriteMinHeight = JsonUtils.getInt(var4, "dioriteMinHeight", var5.dioriteMinHeight);
                var5.dioriteMaxHeight = JsonUtils.getInt(var4, "dioriteMaxHeight", var5.dioriteMaxHeight);
                var5.andesiteSize = JsonUtils.getInt(var4, "andesiteSize", var5.andesiteSize);
                var5.andesiteCount = JsonUtils.getInt(var4, "andesiteCount", var5.andesiteCount);
                var5.andesiteMinHeight = JsonUtils.getInt(var4, "andesiteMinHeight", var5.andesiteMinHeight);
                var5.andesiteMaxHeight = JsonUtils.getInt(var4, "andesiteMaxHeight", var5.andesiteMaxHeight);
                var5.coalSize = JsonUtils.getInt(var4, "coalSize", var5.coalSize);
                var5.coalCount = JsonUtils.getInt(var4, "coalCount", var5.coalCount);
                var5.coalMinHeight = JsonUtils.getInt(var4, "coalMinHeight", var5.coalMinHeight);
                var5.coalMaxHeight = JsonUtils.getInt(var4, "coalMaxHeight", var5.coalMaxHeight);
                var5.ironSize = JsonUtils.getInt(var4, "ironSize", var5.ironSize);
                var5.ironCount = JsonUtils.getInt(var4, "ironCount", var5.ironCount);
                var5.ironMinHeight = JsonUtils.getInt(var4, "ironMinHeight", var5.ironMinHeight);
                var5.ironMaxHeight = JsonUtils.getInt(var4, "ironMaxHeight", var5.ironMaxHeight);
                var5.goldSize = JsonUtils.getInt(var4, "goldSize", var5.goldSize);
                var5.goldCount = JsonUtils.getInt(var4, "goldCount", var5.goldCount);
                var5.goldMinHeight = JsonUtils.getInt(var4, "goldMinHeight", var5.goldMinHeight);
                var5.goldMaxHeight = JsonUtils.getInt(var4, "goldMaxHeight", var5.goldMaxHeight);
                var5.redstoneSize = JsonUtils.getInt(var4, "redstoneSize", var5.redstoneSize);
                var5.redstoneCount = JsonUtils.getInt(var4, "redstoneCount", var5.redstoneCount);
                var5.redstoneMinHeight = JsonUtils.getInt(var4, "redstoneMinHeight", var5.redstoneMinHeight);
                var5.redstoneMaxHeight = JsonUtils.getInt(var4, "redstoneMaxHeight", var5.redstoneMaxHeight);
                var5.diamondSize = JsonUtils.getInt(var4, "diamondSize", var5.diamondSize);
                var5.diamondCount = JsonUtils.getInt(var4, "diamondCount", var5.diamondCount);
                var5.diamondMinHeight = JsonUtils.getInt(var4, "diamondMinHeight", var5.diamondMinHeight);
                var5.diamondMaxHeight = JsonUtils.getInt(var4, "diamondMaxHeight", var5.diamondMaxHeight);
                var5.lapisSize = JsonUtils.getInt(var4, "lapisSize", var5.lapisSize);
                var5.lapisCount = JsonUtils.getInt(var4, "lapisCount", var5.lapisCount);
                var5.lapisCenterHeight = JsonUtils.getInt(var4, "lapisCenterHeight", var5.lapisCenterHeight);
                var5.lapisSpread = JsonUtils.getInt(var4, "lapisSpread", var5.lapisSpread);
            } catch (Exception var7) {
            }

            return var5;
        }

        public JsonElement serialize(ChunkProviderSettings.Factory par0, Type par1, JsonSerializationContext par2) {
            JsonObject var4 = new JsonObject();
            var4.addProperty("coordinateScale", par0.coordinateScale);
            var4.addProperty("heightScale", par0.heightScale);
            var4.addProperty("lowerLimitScale", par0.lowerLimitScale);
            var4.addProperty("upperLimitScale", par0.upperLimitScale);
            var4.addProperty("depthNoiseScaleX", par0.depthNoiseScaleX);
            var4.addProperty("depthNoiseScaleZ", par0.depthNoiseScaleZ);
            var4.addProperty("depthNoiseScaleExponent", par0.depthNoiseScaleExponent);
            var4.addProperty("mainNoiseScaleX", par0.mainNoiseScaleX);
            var4.addProperty("mainNoiseScaleY", par0.mainNoiseScaleY);
            var4.addProperty("mainNoiseScaleZ", par0.mainNoiseScaleZ);
            var4.addProperty("baseSize", par0.baseSize);
            var4.addProperty("stretchY", par0.stretchY);
            var4.addProperty("biomeDepthWeight", par0.biomeDepthWeight);
            var4.addProperty("biomeDepthOffset", par0.biomeDepthOffset);
            var4.addProperty("biomeScaleWeight", par0.biomeScaleWeight);
            var4.addProperty("biomeScaleOffset", par0.biomeScaleOffset);
            var4.addProperty("seaLevel", par0.seaLevel);
            var4.addProperty("useCaves", par0.useCaves);
            var4.addProperty("useDungeons", par0.useDungeons);
            var4.addProperty("dungeonChance", par0.dungeonChance);
            var4.addProperty("useStrongholds", par0.useStrongholds);
            var4.addProperty("useVillages", par0.useVillages);
            var4.addProperty("useMineShafts", par0.useMineShafts);
            var4.addProperty("useTemples", par0.useTemples);
            var4.addProperty("useMonuments", par0.useMonuments);
            var4.addProperty("useRavines", par0.useRavines);
            var4.addProperty("useWaterLakes", par0.useWaterLakes);
            var4.addProperty("waterLakeChance", par0.waterLakeChance);
            var4.addProperty("useLavaLakes", par0.useLavaLakes);
            var4.addProperty("lavaLakeChance", par0.lavaLakeChance);
            var4.addProperty("useLavaOceans", par0.useLavaOceans);
            var4.addProperty("fixedBiome", par0.fixedBiome);
            var4.addProperty("biomeSize", par0.biomeSize);
            var4.addProperty("riverSize", par0.riverSize);
            var4.addProperty("dirtSize", par0.dirtSize);
            var4.addProperty("dirtCount", par0.dirtCount);
            var4.addProperty("dirtMinHeight", par0.dirtMinHeight);
            var4.addProperty("dirtMaxHeight", par0.dirtMaxHeight);
            var4.addProperty("gravelSize", par0.gravelSize);
            var4.addProperty("gravelCount", par0.gravelCount);
            var4.addProperty("gravelMinHeight", par0.gravelMinHeight);
            var4.addProperty("gravelMaxHeight", par0.gravelMaxHeight);
            var4.addProperty("graniteSize", par0.graniteSize);
            var4.addProperty("graniteCount", par0.graniteCount);
            var4.addProperty("graniteMinHeight", par0.graniteMinHeight);
            var4.addProperty("graniteMaxHeight", par0.graniteMaxHeight);
            var4.addProperty("dioriteSize", par0.dioriteSize);
            var4.addProperty("dioriteCount", par0.dioriteCount);
            var4.addProperty("dioriteMinHeight", par0.dioriteMinHeight);
            var4.addProperty("dioriteMaxHeight", par0.dioriteMaxHeight);
            var4.addProperty("andesiteSize", par0.andesiteSize);
            var4.addProperty("andesiteCount", par0.andesiteCount);
            var4.addProperty("andesiteMinHeight", par0.andesiteMinHeight);
            var4.addProperty("andesiteMaxHeight", par0.andesiteMaxHeight);
            var4.addProperty("coalSize", par0.coalSize);
            var4.addProperty("coalCount", par0.coalCount);
            var4.addProperty("coalMinHeight", par0.coalMinHeight);
            var4.addProperty("coalMaxHeight", par0.coalMaxHeight);
            var4.addProperty("ironSize", par0.ironSize);
            var4.addProperty("ironCount", par0.ironCount);
            var4.addProperty("ironMinHeight", par0.ironMinHeight);
            var4.addProperty("ironMaxHeight", par0.ironMaxHeight);
            var4.addProperty("goldSize", par0.goldSize);
            var4.addProperty("goldCount", par0.goldCount);
            var4.addProperty("goldMinHeight", par0.goldMinHeight);
            var4.addProperty("goldMaxHeight", par0.goldMaxHeight);
            var4.addProperty("redstoneSize", par0.redstoneSize);
            var4.addProperty("redstoneCount", par0.redstoneCount);
            var4.addProperty("redstoneMinHeight", par0.redstoneMinHeight);
            var4.addProperty("redstoneMaxHeight", par0.redstoneMaxHeight);
            var4.addProperty("diamondSize", par0.diamondSize);
            var4.addProperty("diamondCount", par0.diamondCount);
            var4.addProperty("diamondMinHeight", par0.diamondMinHeight);
            var4.addProperty("diamondMaxHeight", par0.diamondMaxHeight);
            var4.addProperty("lapisSize", par0.lapisSize);
            var4.addProperty("lapisCount", par0.lapisCount);
            var4.addProperty("lapisCenterHeight", par0.lapisCenterHeight);
            var4.addProperty("lapisSpread", par0.lapisSpread);
            return var4;
        }
    }
}
