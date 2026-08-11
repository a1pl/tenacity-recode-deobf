package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class MapGenStronghold extends MapGenStructure {
    private List<BiomeGenBase> field_151546_e;
    private boolean ranBiomeCheck;
    private ChunkCoordIntPair[] structureCoords = new ChunkCoordIntPair[3];
    private double field_82671_h = 32.0;
    private int field_82672_i = 3;

    public MapGenStronghold() {
        this.field_151546_e = Lists.newArrayList();

        for (BiomeGenBase var4 : BiomeGenBase.getBiomeGenArray()) {
            if (var4 != null && var4.minHeight > 0.0F) {
                this.field_151546_e.add(var4);
            }
        }
    }

    public MapGenStronghold(Map<String, String> par0) {
        this();

        for (Entry var3 : par0.entrySet()) {
            if (((String)var3.getKey()).equals("distance")) {
                this.field_82671_h = MathHelper.parseDoubleWithDefaultAndMax(
                    (String)var3.getValue(), this.field_82671_h, 1.0
                );
            } else if (((String)var3.getKey()).equals("count")) {
                this.structureCoords = new ChunkCoordIntPair[MathHelper.parseIntWithDefaultAndMax(
                    (String)var3.getValue(), this.structureCoords.length, 1
                )];
            } else if (((String)var3.getKey()).equals("spread")) {
                this.field_82672_i = MathHelper.parseIntWithDefaultAndMax(
                    (String)var3.getValue(), this.field_82672_i, 1
                );
            }
        }
    }

    @Override
    public String getStructureName() {
        return "Stronghold";
    }

    @Override
    protected boolean canSpawnStructureAtCoords(int par0, int par1) {
        if (!this.ranBiomeCheck) {
            Random var3 = new Random();
            var3.setSeed(this.worldObj.getSeed());
            double var4 = var3.nextDouble() * Math.PI * 2.0;
            int var6 = 1;

            for (int var7 = 0; var7 < this.structureCoords.length; var7++) {
                double var8 = (1.25 * var6 + var3.nextDouble()) * this.field_82671_h * var6;
                int var10 = (int)Math.round(Math.cos(var4) * var8);
                int var11 = (int)Math.round(Math.sin(var4) * var8);
                BlockPos var12 = this.worldObj
                    .getWorldChunkManager()
                    .findBiomePosition((var10 << 4) + 8, (var11 << 4) + 8, 112, this.field_151546_e, var3);
                if (var12 != null) {
                    var10 = var12.getX() >> 4;
                    var11 = var12.getZ() >> 4;
                }

                this.structureCoords[var7] = new ChunkCoordIntPair(var10, var11);
                var4 += (Math.PI * 2) * var6 / this.field_82672_i;
                if (var7 == this.field_82672_i) {
                    var6 += 2 + var3.nextInt(5);
                    this.field_82672_i = this.field_82672_i + 1 + var3.nextInt(2);
                }
            }

            this.ranBiomeCheck = true;
        }

        for (ChunkCoordIntPair var15 : this.structureCoords) {
            if (par0 == var15.chunkXPos && par1 == var15.chunkZPos) {
                return true;
            }
        }

        return false;
    }

    @Override
    protected List<BlockPos> getCoordList() {
        ArrayList var1 = Lists.newArrayList();

        for (ChunkCoordIntPair var5 : this.structureCoords) {
            if (var5 != null) {
                var1.add(var5.getCenterBlock(64));
            }
        }

        return var1;
    }

    @Override
    protected StructureStart getStructureStart(int par0, int par1) {
        MapGenStronghold.Start var3 = new MapGenStronghold.Start(this.worldObj, this.rand, par0, par1);

        while (
            var3.getComponents().isEmpty()
                || ((StructureStrongholdPieces.Stairs2)var3.getComponents().get(0)).strongholdPortalRoom == null
        ) {
            var3 = new MapGenStronghold.Start(this.worldObj, this.rand, par0, par1);
        }

        return var3;
    }

    public static class Start extends StructureStart {
        public Start() {
        }

        public Start(World par0, Random par1, int par2, int par3) {
            super(par2, par3);
            StructureStrongholdPieces.prepareStructurePieces();
            StructureStrongholdPieces.Stairs2 var5 = new StructureStrongholdPieces.Stairs2(
                0, par1, (par2 << 4) + 2, (par3 << 4) + 2
            );
            this.components.add(var5);
            var5.buildComponent(var5, this.components, par1);
            List var6 = var5.field_75026_c;

            while (!var6.isEmpty()) {
                int var7 = par1.nextInt(var6.size());
                StructureComponent var8 = (StructureComponent)var6.remove(var7);
                var8.buildComponent(var5, this.components, par1);
            }

            this.updateBoundingBox();
            this.markAvailableHeight(par0, par1, 10);
        }
    }
}
