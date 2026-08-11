package net.minecraft.world.gen.structure;

import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ReportedException;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.MapGenBase;

public abstract class MapGenStructure extends MapGenBase {
    private MapGenStructureData structureData;
    protected Map<Long, StructureStart> structureMap = Maps.newHashMap();

    public abstract String getStructureName();

    @Override
    protected final void recursiveGenerate(World par0, int par1, int par2, int par3, int par4, ChunkPrimer par5) {
        this.initializeStructureData(par0);
        if (!this.structureMap.containsKey(ChunkCoordIntPair.chunkXZ2Int(par1, par2))) {
            this.rand.nextInt();

            try {
                if (this.canSpawnStructureAtCoords(par1, par2)) {
                    StructureStart var7 = this.getStructureStart(par1, par2);
                    this.structureMap.put(ChunkCoordIntPair.chunkXZ2Int(par1, par2), var7);
                    this.setStructureStart(par1, par2, var7);
                }
            } catch (Throwable var10) {
                CrashReport var8 = CrashReport.makeCrashReport(var10, "Exception preparing structure feature");
                CrashReportCategory var9 = var8.makeCategory("Feature being prepared");
                var9.addCrashSectionCallable(
                    "Is feature chunk", () -> this.canSpawnStructureAtCoords(par1, par2) ? "True" : "False"
                );
                var9.addCrashSection("Chunk location", String.format("%d,%d", par1, par2));
                var9.addCrashSectionCallable(
                    "Chunk pos hash", () -> String.valueOf(ChunkCoordIntPair.chunkXZ2Int(par1, par2))
                );
                var9.addCrashSectionCallable("Structure type", () -> this.getClass().getCanonicalName());
                throw new ReportedException(var8);
            }
        }
    }

    public boolean generateStructure(World par0, Random par1, ChunkCoordIntPair par2) {
        this.initializeStructureData(par0);
        int var4 = (par2.chunkXPos << 4) + 8;
        int var5 = (par2.chunkZPos << 4) + 8;
        boolean var6 = false;

        for (StructureStart var8 : this.structureMap.values()) {
            if (var8.isSizeableStructure()
                && var8.func_175788_a(par2)
                && var8.getBoundingBox().intersectsWith(var4, var5, var4 + 15, var5 + 15)) {
                var8.generateStructure(par0, par1, new StructureBoundingBox(var4, var5, var4 + 15, var5 + 15));
                var8.func_175787_b(par2);
                var6 = true;
                this.setStructureStart(var8.getChunkPosX(), var8.getChunkPosZ(), var8);
            }
        }

        return var6;
    }

    public boolean func_175795_b(BlockPos par0) {
        this.initializeStructureData(this.worldObj);
        return this.func_175797_c(par0) != null;
    }

    protected StructureStart func_175797_c(BlockPos par0) {
        for (StructureStart var3 : this.structureMap.values()) {
            if (var3.isSizeableStructure() && var3.getBoundingBox().isVecInside(par0)) {
                for (StructureComponent var5 : var3.getComponents()) {
                    if (var5.getBoundingBox().isVecInside(par0)) {
                        return var3;
                    }
                }
            }
        }

        return null;
    }

    public boolean isPositionInStructure(World par0, BlockPos par1) {
        this.initializeStructureData(par0);

        for (StructureStart var4 : this.structureMap.values()) {
            if (var4.isSizeableStructure() && var4.getBoundingBox().isVecInside(par1)) {
                return true;
            }
        }

        return false;
    }

    public BlockPos getClosestStrongholdPos(World par0, BlockPos par1) {
        this.worldObj = par0;
        this.initializeStructureData(par0);
        this.rand.setSeed(par0.getSeed());
        long var3 = this.rand.nextLong();
        long var5 = this.rand.nextLong();
        long var7 = (par1.getX() >> 4) * var3;
        long var9 = (par1.getZ() >> 4) * var5;
        this.rand.setSeed(var7 ^ var9 ^ par0.getSeed());
        this.recursiveGenerate(par0, par1.getX() >> 4, par1.getZ() >> 4, 0, 0, null);
        double var11 = Double.MAX_VALUE;
        BlockPos var13 = null;

        for (StructureStart var15 : this.structureMap.values()) {
            if (var15.isSizeableStructure()) {
                StructureComponent var16 = var15.getComponents().get(0);
                BlockPos var17 = var16.getBoundingBoxCenter();
                double var18 = var17.distanceSq(par1);
                if (var18 < var11) {
                    var11 = var18;
                    var13 = var17;
                }
            }
        }

        if (var13 != null) {
            return var13;
        }

        List var20 = this.getCoordList();
        if (var20 != null) {
            BlockPos var21 = null;

            for (BlockPos var23 : var20) {
                double var24 = var23.distanceSq(par1);
                if (var24 < var11) {
                    var11 = var24;
                    var21 = var23;
                }
            }

            return var21;
        } else {
            return null;
        }
    }

    protected List<BlockPos> getCoordList() {
        return null;
    }

    private void initializeStructureData(World par0) {
        if (this.structureData == null) {
            this.structureData = (MapGenStructureData)par0.loadItemData(
                MapGenStructureData.class, this.getStructureName()
            );
            if (this.structureData == null) {
                this.structureData = new MapGenStructureData(this.getStructureName());
                par0.setItemData(this.getStructureName(), this.structureData);
            } else {
                NBTTagCompound var2 = this.structureData.getTagCompound();

                for (String var4 : var2.getKeySet()) {
                    NBTBase var5 = var2.getTag(var4);
                    if (var5.getId() == 10) {
                        NBTTagCompound var6 = (NBTTagCompound)var5;
                        if (var6.hasKey("ChunkX") && var6.hasKey("ChunkZ")) {
                            int var7 = var6.getInteger("ChunkX");
                            int var8 = var6.getInteger("ChunkZ");
                            StructureStart var9 = MapGenStructureIO.getStructureStart(var6, par0);
                            if (var9 != null) {
                                this.structureMap.put(ChunkCoordIntPair.chunkXZ2Int(var7, var8), var9);
                            }
                        }
                    }
                }
            }
        }
    }

    private void setStructureStart(int par0, int par1, StructureStart par2) {
        this.structureData.writeInstance(par2.writeStructureComponentsToNBT(par0, par1), par0, par1);
        this.structureData.markDirty();
    }

    protected abstract boolean canSpawnStructureAtCoords(int par0, int par1);

    protected abstract StructureStart getStructureStart(int par0, int par1);
}
