package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class MapGenScatteredFeature extends MapGenStructure {
    private static final List<BiomeGenBase> biomelist = Arrays.asList(
        BiomeGenBase.desert,
        BiomeGenBase.desertHills,
        BiomeGenBase.jungle,
        BiomeGenBase.jungleHills,
        BiomeGenBase.swampland
    );
    private List<BiomeGenBase.SpawnListEntry> scatteredFeatureSpawnList = Lists.newArrayList();
    private int maxDistanceBetweenScatteredFeatures = 32;
    private int minDistanceBetweenScatteredFeatures = 8;

    public MapGenScatteredFeature() {
        this.scatteredFeatureSpawnList.add(new BiomeGenBase.SpawnListEntry(EntityWitch.class, 1, 1, 1));
    }

    public MapGenScatteredFeature(Map<String, String> par0) {
        this();

        for (Entry var3 : par0.entrySet()) {
            if (((String)var3.getKey()).equals("distance")) {
                this.maxDistanceBetweenScatteredFeatures = MathHelper.parseIntWithDefaultAndMax(
                    (String)var3.getValue(),
                    this.maxDistanceBetweenScatteredFeatures,
                    this.minDistanceBetweenScatteredFeatures + 1
                );
            }
        }
    }

    @Override
    public String getStructureName() {
        return "Temple";
    }

    @Override
    protected boolean canSpawnStructureAtCoords(int par0, int par1) {
        int var3 = par0;
        int var4 = par1;
        if (par0 < 0) {
            par0 -= this.maxDistanceBetweenScatteredFeatures - 1;
        }

        if (par1 < 0) {
            par1 -= this.maxDistanceBetweenScatteredFeatures - 1;
        }

        int var5 = par0 / this.maxDistanceBetweenScatteredFeatures;
        int var6 = par1 / this.maxDistanceBetweenScatteredFeatures;
        Random var7 = this.worldObj.setRandomSeed(var5, var6, 14357617);
        var5 *= this.maxDistanceBetweenScatteredFeatures;
        var6 *= this.maxDistanceBetweenScatteredFeatures;
        var5 += var7.nextInt(this.maxDistanceBetweenScatteredFeatures - this.minDistanceBetweenScatteredFeatures);
        var6 += var7.nextInt(this.maxDistanceBetweenScatteredFeatures - this.minDistanceBetweenScatteredFeatures);
        if (var3 == var5 && var4 == var6) {
            BiomeGenBase var8 = this.worldObj
                .getWorldChunkManager()
                .getBiomeGenerator(new BlockPos(var3 * 16 + 8, 0, var4 * 16 + 8));
            if (var8 == null) {
                return false;
            }

            for (BiomeGenBase var10 : biomelist) {
                if (var8 == var10) {
                    return true;
                }
            }
        }

        return false;
    }

    @Override
    protected StructureStart getStructureStart(int par0, int par1) {
        return new MapGenScatteredFeature.Start(this.worldObj, this.rand, par0, par1);
    }

    public boolean func_175798_a(BlockPos par0) {
        StructureStart var2 = this.func_175797_c(par0);
        if (var2 != null && var2 instanceof MapGenScatteredFeature.Start && !var2.components.isEmpty()) {
            StructureComponent var3 = var2.components.getFirst();
            return var3 instanceof ComponentScatteredFeaturePieces.SwampHut;
        } else {
            return false;
        }
    }

    public List<BiomeGenBase.SpawnListEntry> getScatteredFeatureSpawnList() {
        return this.scatteredFeatureSpawnList;
    }

    public static class Start extends StructureStart {
        public Start() {
        }

        public Start(World par0, Random par1, int par2, int par3) {
            super(par2, par3);
            BiomeGenBase var5 = par0.getBiomeGenForCoords(new BlockPos(par2 * 16 + 8, 0, par3 * 16 + 8));
            if (var5 == BiomeGenBase.jungle || var5 == BiomeGenBase.jungleHills) {
                ComponentScatteredFeaturePieces.JunglePyramid var8 = new ComponentScatteredFeaturePieces.JunglePyramid(
                    par1, par2 * 16, par3 * 16
                );
                this.components.add(var8);
            } else if (var5 == BiomeGenBase.swampland) {
                ComponentScatteredFeaturePieces.SwampHut var6 = new ComponentScatteredFeaturePieces.SwampHut(
                    par1, par2 * 16, par3 * 16
                );
                this.components.add(var6);
            } else if (var5 == BiomeGenBase.desert || var5 == BiomeGenBase.desertHills) {
                ComponentScatteredFeaturePieces.DesertPyramid var7 = new ComponentScatteredFeaturePieces.DesertPyramid(
                    par1, par2 * 16, par3 * 16
                );
                this.components.add(var7);
            }

            this.updateBoundingBox();
        }
    }
}
