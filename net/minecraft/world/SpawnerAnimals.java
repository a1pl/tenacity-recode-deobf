package net.minecraft.world;

import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.WeightedRandom;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.chunk.Chunk;
import net.optifine.BlockPosM;

public final class SpawnerAnimals {
    private static final int MOB_COUNT_DIV = (int)Math.pow(17.0, 2.0);
    private final Set<ChunkCoordIntPair> eligibleChunksForSpawning = Sets.newHashSet();
    private Map<Class, EntityLiving> mapSampleEntitiesByClass = new HashMap<>();
    private int lastPlayerChunkX = Integer.MAX_VALUE;
    private int lastPlayerChunkZ = Integer.MAX_VALUE;
    private int countChunkPos;

    public int findChunksForSpawning(WorldServer par0, boolean par1, boolean par2, boolean par3) {
        if (!par1 && !par2) {
            return 0;
        }

        boolean var5 = true;
        EntityPlayer var6 = null;
        if (par0.playerEntities.size() == 1) {
            var6 = par0.playerEntities.get(0);
            if (this.eligibleChunksForSpawning.size() > 0
                && var6 != null
                && var6.chunkCoordX == this.lastPlayerChunkX
                && var6.chunkCoordZ == this.lastPlayerChunkZ) {
                var5 = false;
            }
        }

        if (var5) {
            this.eligibleChunksForSpawning.clear();
            int var7 = 0;

            for (EntityPlayer var9 : par0.playerEntities) {
                if (!var9.isSpectator()) {
                    int var10 = MathHelper.floor_double(var9.posX / 16.0);
                    int var11 = MathHelper.floor_double(var9.posZ / 16.0);
                    byte var12 = 8;

                    for (int var13 = -var12; var13 <= var12; var13++) {
                        for (int var14 = -var12; var14 <= var12; var14++) {
                            boolean var15 = var13 == -var12 || var13 == var12 || var14 == -var12 || var14 == var12;
                            ChunkCoordIntPair var16 = new ChunkCoordIntPair(var13 + var10, var14 + var11);
                            if (!this.eligibleChunksForSpawning.contains(var16)) {
                                var7++;
                                if (!var15 && par0.getWorldBorder().contains(var16)) {
                                    this.eligibleChunksForSpawning.add(var16);
                                }
                            }
                        }
                    }
                }
            }

            this.countChunkPos = var7;
            if (var6 != null) {
                this.lastPlayerChunkX = var6.chunkCoordX;
                this.lastPlayerChunkZ = var6.chunkCoordZ;
            }
        }

        int var40 = 0;
        BlockPos var41 = par0.getSpawnPoint();
        BlockPosM var42 = new BlockPosM(0, 0, 0);
        new BlockPos.MutableBlockPos();

        for (EnumCreatureType var46 : EnumCreatureType.values()) {
            if ((!var46.getPeacefulCreature() || par2)
                && (var46.getPeacefulCreature() || par1)
                && (!var46.getAnimal() || par3)) {
                int var47 = par0.countEntities(var46.getCreatureClass());
                int var48 = var46.getMaxNumberOfCreature() * this.countChunkPos / MOB_COUNT_DIV;
                if (var47 <= var48) {
                    label144:
                    for (ChunkCoordIntPair var18 : this.eligibleChunksForSpawning) {
                        BlockPosM var19 = getRandomChunkPosition(par0, var18.chunkXPos, var18.chunkZPos, var42);
                        int var20 = var19.getX();
                        int var21 = var19.getY();
                        int var22 = var19.getZ();
                        Block var23 = par0.getBlockState(var19).getBlock();
                        if (!var23.isNormalCube()) {
                            int var24 = 0;

                            for (int var25 = 0; var25 < 3; var25++) {
                                int var26 = var20;
                                int var27 = var21;
                                int var28 = var22;
                                byte var29 = 6;
                                BiomeGenBase.SpawnListEntry var30 = null;
                                IEntityLivingData var31 = null;

                                for (int var32 = 0; var32 < 4; var32++) {
                                    var26 += par0.rand.nextInt(var29) - par0.rand.nextInt(var29);
                                    var27 += par0.rand.nextInt(1) - par0.rand.nextInt(1);
                                    var28 += par0.rand.nextInt(var29) - par0.rand.nextInt(var29);
                                    BlockPos var33 = new BlockPos(var26, var27, var28);
                                    float var34 = var26 + 0.5F;
                                    float var35 = var28 + 0.5F;
                                    if (!par0.isAnyPlayerWithinRangeAt(var34, var27, var35, 24.0)
                                        && var41.distanceSq(var34, var27, var35) >= 576.0) {
                                        if (var30 == null) {
                                            var30 = par0.getSpawnListEntryForTypeAt(var46, var33);
                                            if (var30 == null) {
                                                break;
                                            }
                                        }

                                        if (par0.canCreatureTypeSpawnHere(var46, var30, var33)
                                            && canCreatureTypeSpawnAtLocation(
                                                EntitySpawnPlacementRegistry.getPlacementForEntity(var30.entityClass),
                                                par0,
                                                var33
                                            )) {
                                            EntityLiving var36;
                                            try {
                                                var36 = this.mapSampleEntitiesByClass.get(var30.entityClass);
                                                if (var36 == null) {
                                                    var36 = var30.entityClass
                                                        .getConstructor(World.class)
                                                        .newInstance(par0);
                                                    this.mapSampleEntitiesByClass.put(var30.entityClass, var36);
                                                }
                                            } catch (Exception var39) {
                                                var39.printStackTrace();
                                                return var40;
                                            }

                                            var36.setLocationAndAngles(
                                                var34, var27, var35, par0.rand.nextFloat() * 360.0F, 0.0F
                                            );
                                            boolean var37 = var36.getCanSpawnHere() && var36.isNotColliding();
                                            if (var37) {
                                                this.mapSampleEntitiesByClass.remove(var30.entityClass);
                                                var31 = var36.onInitialSpawn(
                                                    par0.getDifficultyForLocation(new BlockPos(var36)), var31
                                                );
                                                if (var36.isNotColliding()) {
                                                    var24++;
                                                    par0.spawnEntityInWorld(var36);
                                                }

                                                int var38 = var36.getMaxSpawnedInChunk();
                                                if (var24 >= var38) {
                                                    continue label144;
                                                }
                                            }

                                            var40 += var24;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return var40;
    }

    protected static BlockPos getRandomChunkPosition(World par0, int par1, int par2) {
        Chunk var3 = par0.getChunkFromChunkCoords(par1, par2);
        int var4 = par1 * 16 + par0.rand.nextInt(16);
        int var5 = par2 * 16 + par0.rand.nextInt(16);
        int var6 = MathHelper.roundUp(var3.getHeight(new BlockPos(var4, 0, var5)) + 1, 16);
        int var7 = par0.rand.nextInt(var6 > 0 ? var6 : var3.getTopFilledSegment() + 16 - 1);
        return new BlockPos(var4, var7, var5);
    }

    private static BlockPosM getRandomChunkPosition(World par0, int par1, int par2, BlockPosM par3) {
        Chunk var4 = par0.getChunkFromChunkCoords(par1, par2);
        int var5 = par1 * 16 + par0.rand.nextInt(16);
        int var6 = par2 * 16 + par0.rand.nextInt(16);
        int var7 = MathHelper.roundUp(var4.getHeightValue(var5 & 15, var6 & 15) + 1, 16);
        int var8 = par0.rand.nextInt(var7 > 0 ? var7 : var4.getTopFilledSegment() + 16 - 1);
        par3.setXyz(var5, var8, var6);
        return par3;
    }

    public static boolean canCreatureTypeSpawnAtLocation(
        EntityLiving.SpawnPlacementType par0, World par1, BlockPos par2
    ) {
        if (!par1.getWorldBorder().contains(par2)) {
            return false;
        }

        if (par0 == null) {
            return false;
        }

        Block var3 = par1.getBlockState(par2).getBlock();
        if (par0 == EntityLiving.SpawnPlacementType.IN_WATER) {
            return var3.getMaterial().isLiquid()
                && par1.getBlockState(par2.down()).getBlock().getMaterial().isLiquid()
                && !par1.getBlockState(par2.up()).getBlock().isNormalCube();
        }

        BlockPos var4 = par2.down();
        IBlockState var5 = par1.getBlockState(var4);
        boolean var6 = World.doesBlockHaveSolidTopSurface(par1, var4);
        if (!var6) {
            return false;
        }

        Block var7 = par1.getBlockState(var4).getBlock();
        boolean var8 = var7 != Blocks.bedrock && var7 != Blocks.barrier;
        return var8
            && !var3.isNormalCube()
            && !var3.getMaterial().isLiquid()
            && !par1.getBlockState(par2.up()).getBlock().isNormalCube();
    }

    public static void performWorldGenSpawning(
        World par0, BiomeGenBase par1, int par2, int par3, int par4, int par5, Random par6
    ) {
        List var7 = par1.getSpawnableList(EnumCreatureType.CREATURE);
        if (!var7.isEmpty()) {
            while (par6.nextFloat() < par1.getSpawningChance()) {
                BiomeGenBase.SpawnListEntry var8 = WeightedRandom.getRandomItem(par0.rand, var7);
                int var9 = var8.minGroupCount + par6.nextInt(1 + var8.maxGroupCount - var8.minGroupCount);
                IEntityLivingData var10 = null;
                int var11 = par2 + par6.nextInt(par4);
                int var12 = par3 + par6.nextInt(par5);
                int var13 = var11;
                int var14 = var12;

                for (int var15 = 0; var15 < var9; var15++) {
                    boolean var16 = false;

                    for (int var17 = 0; !var16 && var17 < 4; var17++) {
                        BlockPos var18 = par0.getTopSolidOrLiquidBlock(new BlockPos(var11, 0, var12));
                        if (canCreatureTypeSpawnAtLocation(EntityLiving.SpawnPlacementType.ON_GROUND, par0, var18)) {
                            EntityLiving var19;
                            try {
                                var19 = var8.entityClass.getConstructor(World.class).newInstance(par0);
                            } catch (Exception var21) {
                                var21.printStackTrace();
                                continue;
                            }

                            var19.setLocationAndAngles(
                                var11 + 0.5F, var18.getY(), var12 + 0.5F, par6.nextFloat() * 360.0F, 0.0F
                            );
                            par0.spawnEntityInWorld(var19);
                            var10 = var19.onInitialSpawn(par0.getDifficultyForLocation(new BlockPos(var19)), var10);
                            var16 = true;
                        }

                        var11 += par6.nextInt(5) - par6.nextInt(5);

                        for (var12 += par6.nextInt(5) - par6.nextInt(5);
                            var11 < par2 || var11 >= par2 + par4 || var12 < par3 || var12 >= par3 + par4;
                            var12 = var14 + par6.nextInt(5) - par6.nextInt(5)
                        ) {
                            var11 = var13 + par6.nextInt(5) - par6.nextInt(5);
                        }
                    }
                }
            }
        }
    }
}
