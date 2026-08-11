package net.minecraft.world.gen.structure;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class MapGenVillage extends MapGenStructure {
    public static final List<BiomeGenBase> villageSpawnBiomes = Arrays.asList(
        BiomeGenBase.plains, BiomeGenBase.desert, BiomeGenBase.savanna
    );
    private int terrainType;
    private int field_82665_g = 32;
    private int field_82666_h = 8;

    public MapGenVillage() {
    }

    public MapGenVillage(Map<String, String> par0) {
        this();

        for (Entry var3 : par0.entrySet()) {
            if (((String)var3.getKey()).equals("size")) {
                this.terrainType = MathHelper.parseIntWithDefaultAndMax((String)var3.getValue(), this.terrainType, 0);
            } else if (((String)var3.getKey()).equals("distance")) {
                this.field_82665_g = MathHelper.parseIntWithDefaultAndMax(
                    (String)var3.getValue(), this.field_82665_g, this.field_82666_h + 1
                );
            }
        }
    }

    @Override
    public String getStructureName() {
        return "Village";
    }

    @Override
    protected boolean canSpawnStructureAtCoords(int par0, int par1) {
        int var3 = par0;
        int var4 = par1;
        if (par0 < 0) {
            par0 -= this.field_82665_g - 1;
        }

        if (par1 < 0) {
            par1 -= this.field_82665_g - 1;
        }

        int var5 = par0 / this.field_82665_g;
        int var6 = par1 / this.field_82665_g;
        Random var7 = this.worldObj.setRandomSeed(var5, var6, 10387312);
        var5 *= this.field_82665_g;
        var6 *= this.field_82665_g;
        var5 += var7.nextInt(this.field_82665_g - this.field_82666_h);
        var6 += var7.nextInt(this.field_82665_g - this.field_82666_h);
        if (var3 == var5 && var4 == var6) {
            boolean var8 = this.worldObj
                .getWorldChunkManager()
                .areBiomesViable(var3 * 16 + 8, var4 * 16 + 8, 0, villageSpawnBiomes);
            if (var8) {
                return true;
            }
        }

        return false;
    }

    @Override
    protected StructureStart getStructureStart(int par0, int par1) {
        return new MapGenVillage.Start(this.worldObj, this.rand, par0, par1, this.terrainType);
    }

    public static class Start extends StructureStart {
        private boolean hasMoreThanTwoComponents;

        public Start() {
        }

        public Start(World par0, Random par1, int par2, int par3, int par4) {
            super(par2, par3);
            List var6 = StructureVillagePieces.getStructureVillageWeightedPieceList(par1, par4);
            StructureVillagePieces.Start var7 = new StructureVillagePieces.Start(
                par0.getWorldChunkManager(), 0, par1, (par2 << 4) + 2, (par3 << 4) + 2, var6, par4
            );
            this.components.add(var7);
            var7.buildComponent(var7, this.components, par1);
            List var8 = var7.field_74930_j;
            List var9 = var7.field_74932_i;

            while (!var8.isEmpty() || !var9.isEmpty()) {
                if (var8.isEmpty()) {
                    int var10 = par1.nextInt(var9.size());
                    StructureComponent var11 = (StructureComponent)var9.remove(var10);
                    var11.buildComponent(var7, this.components, par1);
                } else {
                    int var13 = par1.nextInt(var8.size());
                    StructureComponent var15 = (StructureComponent)var8.remove(var13);
                    var15.buildComponent(var7, this.components, par1);
                }
            }

            this.updateBoundingBox();
            int var14 = 0;

            for (StructureComponent var12 : this.components) {
                if (!(var12 instanceof StructureVillagePieces.Road)) {
                    var14++;
                }
            }

            this.hasMoreThanTwoComponents = var14 > 2;
        }

        @Override
        public boolean isSizeableStructure() {
            return this.hasMoreThanTwoComponents;
        }

        @Override
        public void writeToNBT(NBTTagCompound par0) {
            super.writeToNBT(par0);
            par0.setBoolean("Valid", this.hasMoreThanTwoComponents);
        }

        @Override
        public void readFromNBT(NBTTagCompound par0) {
            super.readFromNBT(par0);
            this.hasMoreThanTwoComponents = par0.getBoolean("Valid");
        }
    }
}
