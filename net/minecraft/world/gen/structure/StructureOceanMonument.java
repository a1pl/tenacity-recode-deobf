package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class StructureOceanMonument extends MapGenStructure {
    private int field_175800_f = 32;
    private int field_175801_g = 5;
    public static final List<BiomeGenBase> field_175802_d = Arrays.asList(
        BiomeGenBase.ocean,
        BiomeGenBase.deepOcean,
        BiomeGenBase.river,
        BiomeGenBase.frozenOcean,
        BiomeGenBase.frozenRiver
    );
    private static final List<BiomeGenBase.SpawnListEntry> field_175803_h = Lists.newArrayList();

    public StructureOceanMonument() {
    }

    public StructureOceanMonument(Map<String, String> par0) {
        this();

        for (Entry var3 : par0.entrySet()) {
            if (((String)var3.getKey()).equals("spacing")) {
                this.field_175800_f = MathHelper.parseIntWithDefaultAndMax(
                    (String)var3.getValue(), this.field_175800_f, 1
                );
            } else if (((String)var3.getKey()).equals("separation")) {
                this.field_175801_g = MathHelper.parseIntWithDefaultAndMax(
                    (String)var3.getValue(), this.field_175801_g, 1
                );
            }
        }
    }

    @Override
    public String getStructureName() {
        return "Monument";
    }

    @Override
    protected boolean canSpawnStructureAtCoords(int par0, int par1) {
        int var3 = par0;
        int var4 = par1;
        if (par0 < 0) {
            par0 -= this.field_175800_f - 1;
        }

        if (par1 < 0) {
            par1 -= this.field_175800_f - 1;
        }

        int var5 = par0 / this.field_175800_f;
        int var6 = par1 / this.field_175800_f;
        Random var7 = this.worldObj.setRandomSeed(var5, var6, 10387313);
        var5 *= this.field_175800_f;
        var6 *= this.field_175800_f;
        var5 += (
                var7.nextInt(this.field_175800_f - this.field_175801_g)
                    + var7.nextInt(this.field_175800_f - this.field_175801_g)
            )
            / 2;
        var6 += (
                var7.nextInt(this.field_175800_f - this.field_175801_g)
                    + var7.nextInt(this.field_175800_f - this.field_175801_g)
            )
            / 2;
        if (var3 == var5 && var4 == var6) {
            if (this.worldObj
                    .getWorldChunkManager()
                    .getBiomeGenerator(new BlockPos(var3 * 16 + 8, 64, var4 * 16 + 8), (BiomeGenBase)null)
                != BiomeGenBase.deepOcean) {
                return false;
            }

            boolean var8 = this.worldObj
                .getWorldChunkManager()
                .areBiomesViable(var3 * 16 + 8, var4 * 16 + 8, 29, field_175802_d);
            if (var8) {
                return true;
            }
        }

        return false;
    }

    @Override
    protected StructureStart getStructureStart(int par0, int par1) {
        return new StructureOceanMonument.StartMonument(this.worldObj, this.rand, par0, par1);
    }

    public List<BiomeGenBase.SpawnListEntry> getScatteredFeatureSpawnList() {
        return field_175803_h;
    }

    static {
        field_175803_h.add(new BiomeGenBase.SpawnListEntry(EntityGuardian.class, 1, 2, 4));
    }

    public static class StartMonument extends StructureStart {
        private Set<ChunkCoordIntPair> field_175791_c = Sets.newHashSet();
        private boolean field_175790_d;

        public StartMonument() {
        }

        public StartMonument(World par0, Random par1, int par2, int par3) {
            super(par2, par3);
            this.func_175789_b(par0, par1, par2, par3);
        }

        private void func_175789_b(World par0, Random par1, int par2, int par3) {
            par1.setSeed(par0.getSeed());
            long var5 = par1.nextLong();
            long var7 = par1.nextLong();
            long var9 = par2 * var5;
            long var11 = par3 * var7;
            par1.setSeed(var9 ^ var11 ^ par0.getSeed());
            int var13 = par2 * 16 + 8 - 29;
            int var14 = par3 * 16 + 8 - 29;
            EnumFacing var15 = EnumFacing.Plane.HORIZONTAL.random(par1);
            this.components.add(new StructureOceanMonumentPieces.MonumentBuilding(par1, var13, var14, var15));
            this.updateBoundingBox();
            this.field_175790_d = true;
        }

        @Override
        public void generateStructure(World par0, Random par1, StructureBoundingBox par2) {
            if (!this.field_175790_d) {
                this.components.clear();
                this.func_175789_b(par0, par1, this.getChunkPosX(), this.getChunkPosZ());
            }

            super.generateStructure(par0, par1, par2);
        }

        @Override
        public boolean func_175788_a(ChunkCoordIntPair par0) {
            return this.field_175791_c.contains(par0) ? false : super.func_175788_a(par0);
        }

        @Override
        public void func_175787_b(ChunkCoordIntPair par0) {
            super.func_175787_b(par0);
            this.field_175791_c.add(par0);
        }

        @Override
        public void writeToNBT(NBTTagCompound par0) {
            super.writeToNBT(par0);
            NBTTagList var2 = new NBTTagList();

            for (ChunkCoordIntPair var4 : this.field_175791_c) {
                NBTTagCompound var5 = new NBTTagCompound();
                var5.setInteger("X", var4.chunkXPos);
                var5.setInteger("Z", var4.chunkZPos);
                var2.appendTag(var5);
            }

            par0.setTag("Processed", var2);
        }

        @Override
        public void readFromNBT(NBTTagCompound par0) {
            super.readFromNBT(par0);
            if (par0.hasKey("Processed", 9)) {
                NBTTagList var2 = par0.getTagList("Processed", 10);

                for (int var3 = 0; var3 < var2.tagCount(); var3++) {
                    NBTTagCompound var4 = var2.getCompoundTagAt(var3);
                    this.field_175791_c.add(new ChunkCoordIntPair(var4.getInteger("X"), var4.getInteger("Z")));
                }
            }
        }
    }
}
