package net.optifine;

import java.util.Properties;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.config.ConnectedParser;
import net.optifine.config.Matches;
import net.optifine.config.NbtTagValue;
import net.optifine.config.RangeInt;
import net.optifine.config.RangeListInt;
import net.optifine.config.VillagerProfession;
import net.optifine.config.Weather;
import net.optifine.reflect.Reflector;
import net.optifine.util.ArrayUtils;
import net.optifine.util.MathUtils;

public class RandomEntityRule {
    private String pathProps = null;
    private ResourceLocation baseResLoc = null;
    private int index;
    private int[] textures = null;
    private ResourceLocation[] resourceLocations = null;
    private int[] weights = null;
    private BiomeGenBase[] biomes = null;
    private RangeListInt heights = null;
    private RangeListInt healthRange = null;
    private boolean healthPercent = false;
    private NbtTagValue nbtName = null;
    public int[] sumWeights = null;
    public int sumAllWeights = 1;
    private VillagerProfession[] professions = null;
    private EnumDyeColor[] collarColors = null;
    private Boolean baby = null;
    private RangeListInt moonPhases = null;
    private RangeListInt dayTimes = null;
    private Weather[] weatherList = null;

    public RandomEntityRule(
        Properties par0, String par1, ResourceLocation par2, int par3, String par4, ConnectedParser par5
    ) {
        this.pathProps = par1;
        this.baseResLoc = par2;
        this.index = par3;
        this.textures = par5.parseIntList(par4);
        this.weights = par5.parseIntList(par0.getProperty("weights." + par3));
        this.biomes = par5.parseBiomes(par0.getProperty("biomes." + par3));
        this.heights = par5.parseRangeListInt(par0.getProperty("heights." + par3));
        if (this.heights == null) {
            this.heights = this.parseMinMaxHeight(par0, par3);
        }

        String var7 = par0.getProperty("health." + par3);
        if (var7 != null) {
            this.healthPercent = var7.contains("%");
            var7 = var7.replace("%", "");
            this.healthRange = par5.parseRangeListInt(var7);
        }

        this.nbtName = par5.parseNbtTagValue("name", par0.getProperty("name." + par3));
        this.professions = par5.parseProfessions(par0.getProperty("professions." + par3));
        this.collarColors = par5.parseDyeColors(
            par0.getProperty("collarColors." + par3), "collar color", ConnectedParser.DYE_COLORS_INVALID
        );
        this.baby = par5.parseBooleanObject(par0.getProperty("baby." + par3));
        this.moonPhases = par5.parseRangeListInt(par0.getProperty("moonPhase." + par3));
        this.dayTimes = par5.parseRangeListInt(par0.getProperty("dayTime." + par3));
        this.weatherList = par5.parseWeather(par0.getProperty("weather." + par3), "weather." + par3, (Weather[])null);
    }

    private RangeListInt parseMinMaxHeight(Properties par0, int par1) {
        String var3 = par0.getProperty("minHeight." + par1);
        String var4 = par0.getProperty("maxHeight." + par1);
        if (var3 == null && var4 == null) {
            return null;
        }

        int var5 = 0;
        if (var3 != null) {
            var5 = Config.parseInt(var3, -1);
            if (var5 < 0) {
                Config.warn("Invalid minHeight: " + var3);
                return null;
            }
        }

        int var6 = 256;
        if (var4 != null) {
            var6 = Config.parseInt(var4, -1);
            if (var6 < 0) {
                Config.warn("Invalid maxHeight: " + var4);
                return null;
            }
        }

        if (var6 < 0) {
            Config.warn("Invalid minHeight, maxHeight: " + var3 + ", " + var4);
            return null;
        } else {
            RangeListInt var7 = new RangeListInt();
            var7.addRange(new RangeInt(var5, var6));
            return var7;
        }
    }

    public boolean isValid(String par0) {
        if (this.textures == null || this.textures.length == 0) {
            Config.warn("Invalid skins for rule: " + this.index);
            return false;
        }

        if (this.resourceLocations != null) {
            return true;
        }

        this.resourceLocations = new ResourceLocation[this.textures.length];
        boolean var2 = this.pathProps.startsWith("mcpatcher/mob/");
        ResourceLocation var3 = RandomEntities.getLocationRandom(this.baseResLoc, var2);
        if (var3 == null) {
            Config.warn("Invalid path: " + this.baseResLoc.getResourcePath());
            return false;
        }

        for (int var4 = 0; var4 < this.resourceLocations.length; var4++) {
            int var5 = this.textures[var4];
            if (var5 <= 1) {
                this.resourceLocations[var4] = this.baseResLoc;
            } else {
                ResourceLocation var6 = RandomEntities.getLocationIndexed(var3, var5);
                if (var6 == null) {
                    Config.warn("Invalid path: " + this.baseResLoc.getResourcePath());
                    return false;
                }

                if (!Config.hasResource(var6)) {
                    Config.warn("Texture not found: " + var6.getResourcePath());
                    return false;
                }

                this.resourceLocations[var4] = var6;
            }
        }

        if (this.weights != null) {
            if (this.weights.length > this.resourceLocations.length) {
                Config.warn("More weights defined than skins, trimming weights: " + par0);
                int[] var7 = new int[this.resourceLocations.length];
                System.arraycopy(this.weights, 0, var7, 0, var7.length);
                this.weights = var7;
            }

            if (this.weights.length < this.resourceLocations.length) {
                Config.warn("Less weights defined than skins, expanding weights: " + par0);
                int[] var8 = new int[this.resourceLocations.length];
                System.arraycopy(this.weights, 0, var8, 0, this.weights.length);
                int var10 = MathUtils.getAverage(this.weights);

                for (int var12 = this.weights.length; var12 < var8.length; var12++) {
                    var8[var12] = var10;
                }

                this.weights = var8;
            }

            this.sumWeights = new int[this.weights.length];
            int var9 = 0;

            for (int var11 = 0; var11 < this.weights.length; var11++) {
                if (this.weights[var11] < 0) {
                    Config.warn("Invalid weight: " + this.weights[var11]);
                    return false;
                }

                var9 += this.weights[var11];
                this.sumWeights[var11] = var9;
            }

            this.sumAllWeights = var9;
            if (this.sumAllWeights <= 0) {
                Config.warn("Invalid sum of all weights: " + var9);
                this.sumAllWeights = 1;
            }
        }

        if (this.professions == ConnectedParser.PROFESSIONS_INVALID) {
            Config.warn("Invalid professions or careers: " + par0);
            return false;
        } else if (this.collarColors == ConnectedParser.DYE_COLORS_INVALID) {
            Config.warn("Invalid collar colors: " + par0);
            return false;
        } else {
            return true;
        }
    }

    public boolean matches(IRandomEntity par0) {
        if (this.biomes != null && !Matches.biome(par0.getSpawnBiome(), this.biomes)) {
            return false;
        }

        if (this.heights != null) {
            BlockPos var2 = par0.getSpawnPosition();
            if (var2 != null && !this.heights.isInRange(var2.getY())) {
                return false;
            }
        }

        if (this.healthRange != null) {
            int var10 = par0.getHealth();
            if (this.healthPercent) {
                int var3 = par0.getMaxHealth();
                if (var3 > 0) {
                    var10 = (int)((double)(var10 * 100) / var3);
                }
            }

            if (!this.healthRange.isInRange(var10)) {
                return false;
            }
        }

        if (this.nbtName != null) {
            String var11 = par0.getName();
            if (!this.nbtName.matchesValue(var11)) {
                return false;
            }
        }

        if (this.professions != null && par0 instanceof RandomEntity) {
            RandomEntity var12 = (RandomEntity)par0;
            Entity var18 = var12.getEntity();
            if (var18 instanceof EntityVillager) {
                EntityVillager var4 = (EntityVillager)var18;
                int var5 = var4.getProfession();
                int var6 = Reflector.getFieldValueInt(var4, Reflector.EntityVillager_careerId, -1);
                if (var5 < 0 || var6 < 0) {
                    return false;
                }

                boolean var7 = false;

                for (int var8 = 0; var8 < this.professions.length; var8++) {
                    VillagerProfession var9 = this.professions[var8];
                    if (var9.matches(var5, var6)) {
                        var7 = true;
                        break;
                    }
                }

                if (!var7) {
                    return false;
                }
            }
        }

        if (this.collarColors != null && par0 instanceof RandomEntity) {
            RandomEntity var13 = (RandomEntity)par0;
            Entity var19 = var13.getEntity();
            if (var19 instanceof EntityWolf) {
                EntityWolf var24 = (EntityWolf)var19;
                if (!var24.isTamed()) {
                    return false;
                }

                EnumDyeColor var26 = var24.getCollarColor();
                if (!Config.equalsOne(var26, this.collarColors)) {
                    return false;
                }
            }
        }

        if (this.baby != null && par0 instanceof RandomEntity) {
            RandomEntity var14 = (RandomEntity)par0;
            Entity var20 = var14.getEntity();
            if (var20 instanceof EntityLiving) {
                EntityLiving var25 = (EntityLiving)var20;
                if (var25.isChild() != this.baby) {
                    return false;
                }
            }
        }

        if (this.moonPhases != null) {
            WorldClient var15 = Config.getMinecraft().theWorld;
            if (var15 != null) {
                int var21 = var15.getMoonPhase();
                if (!this.moonPhases.isInRange(var21)) {
                    return false;
                }
            }
        }

        if (this.dayTimes != null) {
            WorldClient var16 = Config.getMinecraft().theWorld;
            if (var16 != null) {
                int var22 = (int)var16.getWorldInfo().getWorldTime();
                if (!this.dayTimes.isInRange(var22)) {
                    return false;
                }
            }
        }

        if (this.weatherList != null) {
            WorldClient var17 = Config.getMinecraft().theWorld;
            if (var17 != null) {
                Weather var23 = Weather.getWeather(var17, 0.0F);
                if (!ArrayUtils.contains(this.weatherList, var23)) {
                    return false;
                }
            }
        }

        return true;
    }

    public ResourceLocation getTextureLocation(ResourceLocation par0, int par1) {
        if (this.resourceLocations != null && this.resourceLocations.length != 0) {
            int var3 = 0;
            if (this.weights == null) {
                var3 = par1 % this.resourceLocations.length;
            } else {
                int var4 = par1 % this.sumAllWeights;

                for (int var5 = 0; var5 < this.sumWeights.length; var5++) {
                    if (this.sumWeights[var5] > var4) {
                        var3 = var5;
                        break;
                    }
                }
            }

            return this.resourceLocations[var3];
        } else {
            return par0;
        }
    }
}
