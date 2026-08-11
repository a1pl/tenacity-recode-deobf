package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockFlowerPot;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockSandStone;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockTripWireHook;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;

public class ComponentScatteredFeaturePieces {
    public static void registerScatteredFeaturePieces() {
        MapGenStructureIO.registerStructureComponent(ComponentScatteredFeaturePieces.DesertPyramid.class, "TeDP");
        MapGenStructureIO.registerStructureComponent(ComponentScatteredFeaturePieces.JunglePyramid.class, "TeJP");
        MapGenStructureIO.registerStructureComponent(ComponentScatteredFeaturePieces.SwampHut.class, "TeSH");
    }

    public static class DesertPyramid extends ComponentScatteredFeaturePieces.Feature {
        private boolean[] hasPlacedChest = new boolean[4];
        private static final List<WeightedRandomChestContent> itemsToGenerateInTemple = Lists.newArrayList(
            new WeightedRandomChestContent[]{
                new WeightedRandomChestContent(Items.diamond, 0, 1, 3, 3),
                new WeightedRandomChestContent(Items.iron_ingot, 0, 1, 5, 10),
                new WeightedRandomChestContent(Items.gold_ingot, 0, 2, 7, 15),
                new WeightedRandomChestContent(Items.emerald, 0, 1, 3, 2),
                new WeightedRandomChestContent(Items.bone, 0, 4, 6, 20),
                new WeightedRandomChestContent(Items.rotten_flesh, 0, 3, 7, 16),
                new WeightedRandomChestContent(Items.saddle, 0, 1, 1, 3),
                new WeightedRandomChestContent(Items.iron_horse_armor, 0, 1, 1, 1),
                new WeightedRandomChestContent(Items.golden_horse_armor, 0, 1, 1, 1),
                new WeightedRandomChestContent(Items.diamond_horse_armor, 0, 1, 1, 1)
            }
        );

        public DesertPyramid() {
        }

        public DesertPyramid(Random par0, int par1, int par2) {
            super(par0, par1, 64, par2, 21, 15, 21);
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setBoolean("hasPlacedChest0", this.hasPlacedChest[0]);
            par0.setBoolean("hasPlacedChest1", this.hasPlacedChest[1]);
            par0.setBoolean("hasPlacedChest2", this.hasPlacedChest[2]);
            par0.setBoolean("hasPlacedChest3", this.hasPlacedChest[3]);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.hasPlacedChest[0] = par0.getBoolean("hasPlacedChest0");
            this.hasPlacedChest[1] = par0.getBoolean("hasPlacedChest1");
            this.hasPlacedChest[2] = par0.getBoolean("hasPlacedChest2");
            this.hasPlacedChest[3] = par0.getBoolean("hasPlacedChest3");
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                0,
                -4,
                0,
                this.scatteredFeatureSizeX - 1,
                0,
                this.scatteredFeatureSizeZ - 1,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );

            for (int var4 = 1; var4 <= 9; var4++) {
                this.fillWithBlocks(
                    par0,
                    par2,
                    var4,
                    var4,
                    var4,
                    this.scatteredFeatureSizeX - 1 - var4,
                    var4,
                    this.scatteredFeatureSizeZ - 1 - var4,
                    Blocks.sandstone.getDefaultState(),
                    Blocks.sandstone.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    var4 + 1,
                    var4,
                    var4 + 1,
                    this.scatteredFeatureSizeX - 2 - var4,
                    var4,
                    this.scatteredFeatureSizeZ - 2 - var4,
                    Blocks.air.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
            }

            for (int var14 = 0; var14 < this.scatteredFeatureSizeX; var14++) {
                for (int var5 = 0; var5 < this.scatteredFeatureSizeZ; var5++) {
                    byte var6 = -5;
                    this.replaceAirAndLiquidDownwards(par0, Blocks.sandstone.getDefaultState(), var14, var6, var5, par2);
                }
            }

            int var15 = this.getMetadataWithOffset(Blocks.sandstone_stairs, 3);
            int var16 = this.getMetadataWithOffset(Blocks.sandstone_stairs, 2);
            int var17 = this.getMetadataWithOffset(Blocks.sandstone_stairs, 0);
            int var7 = this.getMetadataWithOffset(Blocks.sandstone_stairs, 1);
            int var8 = ~EnumDyeColor.ORANGE.getDyeDamage() & 15;
            int var9 = ~EnumDyeColor.BLUE.getDyeDamage() & 15;
            this.fillWithBlocks(
                par0, par2, 0, 0, 0, 4, 9, 4, Blocks.sandstone.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                10,
                1,
                3,
                10,
                3,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.setBlockState(par0, Blocks.sandstone_stairs.getStateFromMeta(var15), 2, 10, 0, par2);
            this.setBlockState(par0, Blocks.sandstone_stairs.getStateFromMeta(var16), 2, 10, 4, par2);
            this.setBlockState(par0, Blocks.sandstone_stairs.getStateFromMeta(var17), 0, 10, 2, par2);
            this.setBlockState(par0, Blocks.sandstone_stairs.getStateFromMeta(var7), 4, 10, 2, par2);
            this.fillWithBlocks(
                par0,
                par2,
                this.scatteredFeatureSizeX - 5,
                0,
                0,
                this.scatteredFeatureSizeX - 1,
                9,
                4,
                Blocks.sandstone.getDefaultState(),
                Blocks.air.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.scatteredFeatureSizeX - 4,
                10,
                1,
                this.scatteredFeatureSizeX - 2,
                10,
                3,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.setBlockState(
                par0, Blocks.sandstone_stairs.getStateFromMeta(var15), this.scatteredFeatureSizeX - 3, 10, 0, par2
            );
            this.setBlockState(
                par0, Blocks.sandstone_stairs.getStateFromMeta(var16), this.scatteredFeatureSizeX - 3, 10, 4, par2
            );
            this.setBlockState(
                par0, Blocks.sandstone_stairs.getStateFromMeta(var17), this.scatteredFeatureSizeX - 5, 10, 2, par2
            );
            this.setBlockState(
                par0, Blocks.sandstone_stairs.getStateFromMeta(var7), this.scatteredFeatureSizeX - 1, 10, 2, par2
            );
            this.fillWithBlocks(
                par0, par2, 8, 0, 0, 12, 4, 4, Blocks.sandstone.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 9, 1, 0, 11, 3, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.setBlockState(
                par0, Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()), 9, 1, 1, par2
            );
            this.setBlockState(
                par0, Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()), 9, 2, 1, par2
            );
            this.setBlockState(
                par0, Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()), 9, 3, 1, par2
            );
            this.setBlockState(
                par0, Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()), 10, 3, 1, par2
            );
            this.setBlockState(
                par0, Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()), 11, 3, 1, par2
            );
            this.setBlockState(
                par0, Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()), 11, 2, 1, par2
            );
            this.setBlockState(
                par0, Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()), 11, 1, 1, par2
            );
            this.fillWithBlocks(
                par0, par2, 4, 1, 1, 8, 3, 3, Blocks.sandstone.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 4, 1, 2, 8, 2, 2, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 12, 1, 1, 16, 3, 3, Blocks.sandstone.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 12, 1, 2, 16, 2, 2, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                4,
                5,
                this.scatteredFeatureSizeX - 6,
                4,
                this.scatteredFeatureSizeZ - 6,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 9, 4, 9, 11, 4, 11, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                1,
                8,
                8,
                3,
                8,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                12,
                1,
                8,
                12,
                3,
                8,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                1,
                12,
                8,
                3,
                12,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                12,
                1,
                12,
                12,
                3,
                12,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                1,
                5,
                4,
                4,
                11,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.scatteredFeatureSizeX - 5,
                1,
                5,
                this.scatteredFeatureSizeX - 2,
                4,
                11,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                7,
                9,
                6,
                7,
                11,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.scatteredFeatureSizeX - 7,
                7,
                9,
                this.scatteredFeatureSizeX - 7,
                7,
                11,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                5,
                9,
                5,
                7,
                11,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.scatteredFeatureSizeX - 6,
                5,
                9,
                this.scatteredFeatureSizeX - 6,
                7,
                11,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                false
            );
            this.setBlockState(par0, Blocks.air.getDefaultState(), 5, 5, 10, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 5, 6, 10, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 6, 6, 10, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), this.scatteredFeatureSizeX - 6, 5, 10, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), this.scatteredFeatureSizeX - 6, 6, 10, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), this.scatteredFeatureSizeX - 7, 6, 10, par2);
            this.fillWithBlocks(
                par0, par2, 2, 4, 4, 2, 6, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.scatteredFeatureSizeX - 3,
                4,
                4,
                this.scatteredFeatureSizeX - 3,
                6,
                4,
                Blocks.air.getDefaultState(),
                Blocks.air.getDefaultState(),
                false
            );
            this.setBlockState(par0, Blocks.sandstone_stairs.getStateFromMeta(var15), 2, 4, 5, par2);
            this.setBlockState(par0, Blocks.sandstone_stairs.getStateFromMeta(var15), 2, 3, 4, par2);
            this.setBlockState(
                par0, Blocks.sandstone_stairs.getStateFromMeta(var15), this.scatteredFeatureSizeX - 3, 4, 5, par2
            );
            this.setBlockState(
                par0, Blocks.sandstone_stairs.getStateFromMeta(var15), this.scatteredFeatureSizeX - 3, 3, 4, par2
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                1,
                3,
                2,
                2,
                3,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.scatteredFeatureSizeX - 3,
                1,
                3,
                this.scatteredFeatureSizeX - 2,
                2,
                3,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.setBlockState(par0, Blocks.sandstone_stairs.getDefaultState(), 1, 1, 2, par2);
            this.setBlockState(
                par0, Blocks.sandstone_stairs.getDefaultState(), this.scatteredFeatureSizeX - 2, 1, 2, par2
            );
            this.setBlockState(
                par0, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.SAND.getMetadata()), 1, 2, 2, par2
            );
            this.setBlockState(
                par0,
                Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.SAND.getMetadata()),
                this.scatteredFeatureSizeX - 2,
                2,
                2,
                par2
            );
            this.setBlockState(par0, Blocks.sandstone_stairs.getStateFromMeta(var7), 2, 1, 2, par2);
            this.setBlockState(
                par0, Blocks.sandstone_stairs.getStateFromMeta(var17), this.scatteredFeatureSizeX - 3, 1, 2, par2
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                3,
                5,
                4,
                3,
                18,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.scatteredFeatureSizeX - 5,
                3,
                5,
                this.scatteredFeatureSizeX - 5,
                3,
                17,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 3, 1, 5, 4, 2, 16, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.scatteredFeatureSizeX - 6,
                1,
                5,
                this.scatteredFeatureSizeX - 5,
                2,
                16,
                Blocks.air.getDefaultState(),
                Blocks.air.getDefaultState(),
                false
            );

            for (byte var10 = 5; var10 <= 17; var10 += 2) {
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    4,
                    1,
                    var10,
                    par2
                );
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                    4,
                    2,
                    var10,
                    par2
                );
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    this.scatteredFeatureSizeX - 5,
                    1,
                    var10,
                    par2
                );
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                    this.scatteredFeatureSizeX - 5,
                    2,
                    var10,
                    par2
                );
            }

            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 10, 0, 7, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 10, 0, 8, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 9, 0, 9, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 11, 0, 9, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 8, 0, 10, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 12, 0, 10, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 7, 0, 10, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 13, 0, 10, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 9, 0, 11, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 11, 0, 11, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 10, 0, 12, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 10, 0, 13, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var9), 10, 0, 10, par2);

            for (int var18 = 0; var18 <= this.scatteredFeatureSizeX - 1; var18 += this.scatteredFeatureSizeX - 1) {
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var18,
                    2,
                    1,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var18, 2, 2, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var18,
                    2,
                    3,
                    par2
                );
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var18,
                    3,
                    1,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var18, 3, 2, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var18,
                    3,
                    3,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var18, 4, 1, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                    var18,
                    4,
                    2,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var18, 4, 3, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var18,
                    5,
                    1,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var18, 5, 2, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var18,
                    5,
                    3,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var18, 6, 1, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                    var18,
                    6,
                    2,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var18, 6, 3, par2);
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var18, 7, 1, par2);
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var18, 7, 2, par2);
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var18, 7, 3, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var18,
                    8,
                    1,
                    par2
                );
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var18,
                    8,
                    2,
                    par2
                );
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var18,
                    8,
                    3,
                    par2
                );
            }

            for (int var19 = 2; var19 <= this.scatteredFeatureSizeX - 3; var19 += this.scatteredFeatureSizeX - 3 - 2) {
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var19 - 1,
                    2,
                    0,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var19, 2, 0, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var19 + 1,
                    2,
                    0,
                    par2
                );
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var19 - 1,
                    3,
                    0,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var19, 3, 0, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var19 + 1,
                    3,
                    0,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var19 - 1, 4, 0, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                    var19,
                    4,
                    0,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var19 + 1, 4, 0, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var19 - 1,
                    5,
                    0,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var19, 5, 0, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var19 + 1,
                    5,
                    0,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var19 - 1, 6, 0, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                    var19,
                    6,
                    0,
                    par2
                );
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var19 + 1, 6, 0, par2);
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var19 - 1, 7, 0, par2);
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var19, 7, 0, par2);
                this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), var19 + 1, 7, 0, par2);
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var19 - 1,
                    8,
                    0,
                    par2
                );
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var19,
                    8,
                    0,
                    par2
                );
                this.setBlockState(
                    par0,
                    Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                    var19 + 1,
                    8,
                    0,
                    par2
                );
            }

            this.fillWithBlocks(
                par0,
                par2,
                8,
                4,
                0,
                12,
                6,
                0,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                false
            );
            this.setBlockState(par0, Blocks.air.getDefaultState(), 8, 6, 0, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 12, 6, 0, par2);
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 9, 5, 0, par2);
            this.setBlockState(
                par0, Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()), 10, 5, 0, par2
            );
            this.setBlockState(par0, Blocks.stained_hardened_clay.getStateFromMeta(var8), 11, 5, 0, par2);
            this.fillWithBlocks(
                par0,
                par2,
                8,
                -14,
                8,
                12,
                -11,
                12,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                -10,
                8,
                12,
                -10,
                12,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                -9,
                8,
                12,
                -9,
                12,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                -8,
                8,
                12,
                -1,
                12,
                Blocks.sandstone.getDefaultState(),
                Blocks.sandstone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 9, -11, 9, 11, -1, 11, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.stone_pressure_plate.getDefaultState(), 10, -11, 10, par2);
            this.fillWithBlocks(
                par0, par2, 9, -13, 9, 11, -13, 11, Blocks.tnt.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.air.getDefaultState(), 8, -11, 10, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 8, -10, 10, par2);
            this.setBlockState(
                par0,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                7,
                -10,
                10,
                par2
            );
            this.setBlockState(
                par0, Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()), 7, -11, 10, par2
            );
            this.setBlockState(par0, Blocks.air.getDefaultState(), 12, -11, 10, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 12, -10, 10, par2);
            this.setBlockState(
                par0,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                13,
                -10,
                10,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                13,
                -11,
                10,
                par2
            );
            this.setBlockState(par0, Blocks.air.getDefaultState(), 10, -11, 8, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 10, -10, 8, par2);
            this.setBlockState(
                par0,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                10,
                -10,
                7,
                par2
            );
            this.setBlockState(
                par0, Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()), 10, -11, 7, par2
            );
            this.setBlockState(par0, Blocks.air.getDefaultState(), 10, -11, 12, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 10, -10, 12, par2);
            this.setBlockState(
                par0,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.CHISELED.getMetadata()),
                10,
                -10,
                13,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata()),
                10,
                -11,
                13,
                par2
            );

            for (EnumFacing var11 : EnumFacing.Plane.HORIZONTAL) {
                if (!this.hasPlacedChest[var11.getHorizontalIndex()]) {
                    int var12 = var11.getFrontOffsetX() * 2;
                    int var13 = var11.getFrontOffsetZ() * 2;
                    this.hasPlacedChest[var11.getHorizontalIndex()] = this.generateChestContents(
                        par0,
                        par2,
                        par1,
                        10 + var12,
                        -11,
                        10 + var13,
                        WeightedRandomChestContent.func_177629_a(
                            itemsToGenerateInTemple, Items.enchanted_book.getRandom(par1)
                        ),
                        2 + par1.nextInt(5)
                    );
                }
            }

            return true;
        }
    }

    abstract static class Feature extends StructureComponent {
        protected int scatteredFeatureSizeX;
        protected int scatteredFeatureSizeY;
        protected int scatteredFeatureSizeZ;
        protected int field_74936_d = -1;

        public Feature() {
        }

        protected Feature(Random par0, int par1, int par2, int par3, int par4, int par5, int par6) {
            super(0);
            this.scatteredFeatureSizeX = par4;
            this.scatteredFeatureSizeY = par5;
            this.scatteredFeatureSizeZ = par6;
            this.coordBaseMode = EnumFacing.Plane.HORIZONTAL.random(par0);
            switch (this.coordBaseMode) {
                case NORTH:
                case SOUTH:
                    this.boundingBox = new StructureBoundingBox(
                        par1, par2, par3, par1 + par4 - 1, par2 + par5 - 1, par3 + par6 - 1
                    );
                    break;
                default:
                    this.boundingBox = new StructureBoundingBox(
                        par1, par2, par3, par1 + par6 - 1, par2 + par5 - 1, par3 + par4 - 1
                    );
            }
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            par0.setInteger("Width", this.scatteredFeatureSizeX);
            par0.setInteger("Height", this.scatteredFeatureSizeY);
            par0.setInteger("Depth", this.scatteredFeatureSizeZ);
            par0.setInteger("HPos", this.field_74936_d);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            this.scatteredFeatureSizeX = par0.getInteger("Width");
            this.scatteredFeatureSizeY = par0.getInteger("Height");
            this.scatteredFeatureSizeZ = par0.getInteger("Depth");
            this.field_74936_d = par0.getInteger("HPos");
        }

        protected boolean func_74935_a(World par0, StructureBoundingBox par1, int par2) {
            if (this.field_74936_d >= 0) {
                return true;
            }

            int var4 = 0;
            int var5 = 0;
            BlockPos.MutableBlockPos var6 = new BlockPos.MutableBlockPos();

            for (int var7 = this.boundingBox.minZ; var7 <= this.boundingBox.maxZ; var7++) {
                for (int var8 = this.boundingBox.minX; var8 <= this.boundingBox.maxX; var8++) {
                    var6.set(var8, 64, var7);
                    if (par1.isVecInside(var6)) {
                        var4 += Math.max(
                            par0.getTopSolidOrLiquidBlock(var6).getY(), par0.provider.getAverageGroundLevel()
                        );
                        var5++;
                    }
                }
            }

            if (var5 == 0) {
                return false;
            }

            this.field_74936_d = var4 / var5;
            this.boundingBox.offset(0, this.field_74936_d - this.boundingBox.minY + par2, 0);
            return true;
        }
    }

    public static class JunglePyramid extends ComponentScatteredFeaturePieces.Feature {
        private boolean placedMainChest;
        private boolean placedHiddenChest;
        private boolean placedTrap1;
        private boolean placedTrap2;
        private static final List<WeightedRandomChestContent> field_175816_i = Lists.newArrayList(
            new WeightedRandomChestContent[]{
                new WeightedRandomChestContent(Items.diamond, 0, 1, 3, 3),
                new WeightedRandomChestContent(Items.iron_ingot, 0, 1, 5, 10),
                new WeightedRandomChestContent(Items.gold_ingot, 0, 2, 7, 15),
                new WeightedRandomChestContent(Items.emerald, 0, 1, 3, 2),
                new WeightedRandomChestContent(Items.bone, 0, 4, 6, 20),
                new WeightedRandomChestContent(Items.rotten_flesh, 0, 3, 7, 16),
                new WeightedRandomChestContent(Items.saddle, 0, 1, 1, 3),
                new WeightedRandomChestContent(Items.iron_horse_armor, 0, 1, 1, 1),
                new WeightedRandomChestContent(Items.golden_horse_armor, 0, 1, 1, 1),
                new WeightedRandomChestContent(Items.diamond_horse_armor, 0, 1, 1, 1)
            }
        );
        private static final List<WeightedRandomChestContent> field_175815_j = Lists.newArrayList(
            new WeightedRandomChestContent[]{new WeightedRandomChestContent(Items.arrow, 0, 2, 7, 30)}
        );
        private static ComponentScatteredFeaturePieces$JunglePyramid$Stones junglePyramidsRandomScatteredStones = new ComponentScatteredFeaturePieces$JunglePyramid$Stones(
            
        );

        public JunglePyramid() {
        }

        public JunglePyramid(Random par0, int par1, int par2) {
            super(par0, par1, 64, par2, 12, 10, 15);
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setBoolean("placedMainChest", this.placedMainChest);
            par0.setBoolean("placedHiddenChest", this.placedHiddenChest);
            par0.setBoolean("placedTrap1", this.placedTrap1);
            par0.setBoolean("placedTrap2", this.placedTrap2);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.placedMainChest = par0.getBoolean("placedMainChest");
            this.placedHiddenChest = par0.getBoolean("placedHiddenChest");
            this.placedTrap1 = par0.getBoolean("placedTrap1");
            this.placedTrap2 = par0.getBoolean("placedTrap2");
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (!this.func_74935_a(par0, par2, 0)) {
                return false;
            }

            int var4 = this.getMetadataWithOffset(Blocks.stone_stairs, 3);
            int var5 = this.getMetadataWithOffset(Blocks.stone_stairs, 2);
            int var6 = this.getMetadataWithOffset(Blocks.stone_stairs, 0);
            int var7 = this.getMetadataWithOffset(Blocks.stone_stairs, 1);
            this.fillWithRandomizedBlocks(
                par0,
                par2,
                0,
                -4,
                0,
                this.scatteredFeatureSizeX - 1,
                0,
                this.scatteredFeatureSizeZ - 1,
                false,
                par1,
                junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 2, 1, 2, 9, 2, 2, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 2, 1, 12, 9, 2, 12, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 2, 1, 3, 2, 2, 11, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 9, 1, 3, 9, 2, 11, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 1, 3, 1, 10, 6, 1, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 1, 3, 13, 10, 6, 13, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 1, 3, 2, 1, 6, 12, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 10, 3, 2, 10, 6, 12, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 2, 3, 2, 9, 3, 12, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 2, 6, 2, 9, 6, 12, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 3, 7, 3, 8, 7, 11, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 4, 8, 4, 7, 8, 10, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithAir(par0, par2, 3, 1, 3, 8, 2, 11);
            this.fillWithAir(par0, par2, 4, 3, 6, 7, 3, 9);
            this.fillWithAir(par0, par2, 2, 4, 2, 9, 5, 12);
            this.fillWithAir(par0, par2, 4, 6, 5, 7, 6, 9);
            this.fillWithAir(par0, par2, 5, 7, 6, 6, 7, 8);
            this.fillWithAir(par0, par2, 5, 1, 2, 6, 2, 2);
            this.fillWithAir(par0, par2, 5, 2, 12, 6, 2, 12);
            this.fillWithAir(par0, par2, 5, 5, 1, 6, 5, 1);
            this.fillWithAir(par0, par2, 5, 5, 13, 6, 5, 13);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 1, 5, 5, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 10, 5, 5, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 1, 5, 9, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 10, 5, 9, par2);

            for (byte var8 = 0; var8 <= 14; var8 += 14) {
                this.fillWithRandomizedBlocks(
                    par0, par2, 2, 4, var8, 2, 5, var8, false, par1, junglePyramidsRandomScatteredStones
                );
                this.fillWithRandomizedBlocks(
                    par0, par2, 4, 4, var8, 4, 5, var8, false, par1, junglePyramidsRandomScatteredStones
                );
                this.fillWithRandomizedBlocks(
                    par0, par2, 7, 4, var8, 7, 5, var8, false, par1, junglePyramidsRandomScatteredStones
                );
                this.fillWithRandomizedBlocks(
                    par0, par2, 9, 4, var8, 9, 5, var8, false, par1, junglePyramidsRandomScatteredStones
                );
            }

            this.fillWithRandomizedBlocks(
                par0, par2, 5, 6, 0, 6, 6, 0, false, par1, junglePyramidsRandomScatteredStones
            );

            for (byte var10 = 0; var10 <= 11; var10 += 11) {
                for (byte var9 = 2; var9 <= 12; var9 += 2) {
                    this.fillWithRandomizedBlocks(
                        par0, par2, var10, 4, var9, var10, 5, var9, false, par1, junglePyramidsRandomScatteredStones
                    );
                }

                this.fillWithRandomizedBlocks(
                    par0, par2, var10, 6, 5, var10, 6, 5, false, par1, junglePyramidsRandomScatteredStones
                );
                this.fillWithRandomizedBlocks(
                    par0, par2, var10, 6, 9, var10, 6, 9, false, par1, junglePyramidsRandomScatteredStones
                );
            }

            this.fillWithRandomizedBlocks(
                par0, par2, 2, 7, 2, 2, 9, 2, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 9, 7, 2, 9, 9, 2, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 2, 7, 12, 2, 9, 12, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 9, 7, 12, 9, 9, 12, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 4, 9, 4, 4, 9, 4, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 7, 9, 4, 7, 9, 4, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 4, 9, 10, 4, 9, 10, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 7, 9, 10, 7, 9, 10, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 5, 9, 7, 6, 9, 7, false, par1, junglePyramidsRandomScatteredStones
            );
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 5, 9, 6, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 6, 9, 6, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var5), 5, 9, 8, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var5), 6, 9, 8, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 4, 0, 0, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 5, 0, 0, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 6, 0, 0, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 7, 0, 0, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 4, 1, 8, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 4, 2, 9, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 4, 3, 10, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 7, 1, 8, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 7, 2, 9, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var4), 7, 3, 10, par2);
            this.fillWithRandomizedBlocks(
                par0, par2, 4, 1, 9, 4, 1, 9, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 7, 1, 9, 7, 1, 9, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 4, 1, 10, 7, 2, 10, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 5, 4, 5, 6, 4, 5, false, par1, junglePyramidsRandomScatteredStones
            );
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var6), 4, 4, 5, par2);
            this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var7), 7, 4, 5, par2);

            for (int var11 = 0; var11 < 4; var11++) {
                this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var5), 5, 0 - var11, 6 + var11, par2);
                this.setBlockState(par0, Blocks.stone_stairs.getStateFromMeta(var5), 6, 0 - var11, 6 + var11, par2);
                this.fillWithAir(par0, par2, 5, 0 - var11, 7 + var11, 6, 0 - var11, 9 + var11);
            }

            this.fillWithAir(par0, par2, 1, -3, 12, 10, -1, 13);
            this.fillWithAir(par0, par2, 1, -3, 1, 3, -1, 13);
            this.fillWithAir(par0, par2, 1, -3, 1, 9, -1, 5);

            for (byte var12 = 1; var12 <= 13; var12 += 2) {
                this.fillWithRandomizedBlocks(
                    par0, par2, 1, -3, var12, 1, -2, var12, false, par1, junglePyramidsRandomScatteredStones
                );
            }

            for (byte var13 = 2; var13 <= 12; var13 += 2) {
                this.fillWithRandomizedBlocks(
                    par0, par2, 1, -1, var13, 3, -1, var13, false, par1, junglePyramidsRandomScatteredStones
                );
            }

            this.fillWithRandomizedBlocks(
                par0, par2, 2, -2, 1, 5, -2, 1, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 7, -2, 1, 9, -2, 1, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 6, -3, 1, 6, -3, 1, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 6, -1, 1, 6, -1, 1, false, par1, junglePyramidsRandomScatteredStones
            );
            this.setBlockState(
                par0,
                Blocks.tripwire_hook
                    .getStateFromMeta(
                        this.getMetadataWithOffset(Blocks.tripwire_hook, EnumFacing.EAST.getHorizontalIndex())
                    )
                    .withProperty(BlockTripWireHook.ATTACHED, true),
                1,
                -3,
                8,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.tripwire_hook
                    .getStateFromMeta(
                        this.getMetadataWithOffset(Blocks.tripwire_hook, EnumFacing.WEST.getHorizontalIndex())
                    )
                    .withProperty(BlockTripWireHook.ATTACHED, true),
                4,
                -3,
                8,
                par2
            );
            this.setBlockState(
                par0, Blocks.tripwire.getDefaultState().withProperty(BlockTripWire.ATTACHED, true), 2, -3, 8, par2
            );
            this.setBlockState(
                par0, Blocks.tripwire.getDefaultState().withProperty(BlockTripWire.ATTACHED, true), 3, -3, 8, par2
            );
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 5, -3, 7, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 5, -3, 6, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 5, -3, 5, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 5, -3, 4, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 5, -3, 3, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 5, -3, 2, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 5, -3, 1, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 4, -3, 1, par2);
            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 3, -3, 1, par2);
            if (!this.placedTrap1) {
                this.placedTrap1 = this.generateDispenserContents(
                    par0, par2, par1, 3, -2, 1, EnumFacing.NORTH.getIndex(), field_175815_j, 2
                );
            }

            this.setBlockState(par0, Blocks.vine.getStateFromMeta(15), 3, -2, 2, par2);
            this.setBlockState(
                par0,
                Blocks.tripwire_hook
                    .getStateFromMeta(
                        this.getMetadataWithOffset(Blocks.tripwire_hook, EnumFacing.NORTH.getHorizontalIndex())
                    )
                    .withProperty(BlockTripWireHook.ATTACHED, true),
                7,
                -3,
                1,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.tripwire_hook
                    .getStateFromMeta(
                        this.getMetadataWithOffset(Blocks.tripwire_hook, EnumFacing.SOUTH.getHorizontalIndex())
                    )
                    .withProperty(BlockTripWireHook.ATTACHED, true),
                7,
                -3,
                5,
                par2
            );
            this.setBlockState(
                par0, Blocks.tripwire.getDefaultState().withProperty(BlockTripWire.ATTACHED, true), 7, -3, 2, par2
            );
            this.setBlockState(
                par0, Blocks.tripwire.getDefaultState().withProperty(BlockTripWire.ATTACHED, true), 7, -3, 3, par2
            );
            this.setBlockState(
                par0, Blocks.tripwire.getDefaultState().withProperty(BlockTripWire.ATTACHED, true), 7, -3, 4, par2
            );
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 8, -3, 6, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 9, -3, 6, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 9, -3, 5, par2);
            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 9, -3, 4, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 9, -2, 4, par2);
            if (!this.placedTrap2) {
                this.placedTrap2 = this.generateDispenserContents(
                    par0, par2, par1, 9, -2, 3, EnumFacing.WEST.getIndex(), field_175815_j, 2
                );
            }

            this.setBlockState(par0, Blocks.vine.getStateFromMeta(15), 8, -1, 3, par2);
            this.setBlockState(par0, Blocks.vine.getStateFromMeta(15), 8, -2, 3, par2);
            if (!this.placedMainChest) {
                this.placedMainChest = this.generateChestContents(
                    par0,
                    par2,
                    par1,
                    8,
                    -3,
                    3,
                    WeightedRandomChestContent.func_177629_a(field_175816_i, Items.enchanted_book.getRandom(par1)),
                    2 + par1.nextInt(5)
                );
            }

            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 9, -3, 2, par2);
            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 8, -3, 1, par2);
            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 4, -3, 5, par2);
            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 5, -2, 5, par2);
            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 5, -1, 5, par2);
            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 6, -3, 5, par2);
            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 7, -2, 5, par2);
            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 7, -1, 5, par2);
            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 8, -3, 5, par2);
            this.fillWithRandomizedBlocks(
                par0, par2, 9, -1, 1, 9, -1, 5, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithAir(par0, par2, 8, -3, 8, 10, -1, 10);
            this.setBlockState(par0, Blocks.stonebrick.getStateFromMeta(BlockStoneBrick.CHISELED_META), 8, -2, 11, par2);
            this.setBlockState(par0, Blocks.stonebrick.getStateFromMeta(BlockStoneBrick.CHISELED_META), 9, -2, 11, par2);
            this.setBlockState(
                par0, Blocks.stonebrick.getStateFromMeta(BlockStoneBrick.CHISELED_META), 10, -2, 11, par2
            );
            this.setBlockState(
                par0,
                Blocks.lever
                    .getStateFromMeta(
                        BlockLever.getMetadataForFacing(
                            EnumFacing.getFront(this.getMetadataWithOffset(Blocks.lever, EnumFacing.NORTH.getIndex()))
                        )
                    ),
                8,
                -2,
                12,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.lever
                    .getStateFromMeta(
                        BlockLever.getMetadataForFacing(
                            EnumFacing.getFront(this.getMetadataWithOffset(Blocks.lever, EnumFacing.NORTH.getIndex()))
                        )
                    ),
                9,
                -2,
                12,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.lever
                    .getStateFromMeta(
                        BlockLever.getMetadataForFacing(
                            EnumFacing.getFront(this.getMetadataWithOffset(Blocks.lever, EnumFacing.NORTH.getIndex()))
                        )
                    ),
                10,
                -2,
                12,
                par2
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 8, -3, 8, 8, -3, 10, false, par1, junglePyramidsRandomScatteredStones
            );
            this.fillWithRandomizedBlocks(
                par0, par2, 10, -3, 8, 10, -3, 10, false, par1, junglePyramidsRandomScatteredStones
            );
            this.setBlockState(par0, Blocks.mossy_cobblestone.getDefaultState(), 10, -2, 9, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 8, -2, 9, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 8, -2, 10, par2);
            this.setBlockState(par0, Blocks.redstone_wire.getDefaultState(), 10, -1, 9, par2);
            this.setBlockState(par0, Blocks.sticky_piston.getStateFromMeta(EnumFacing.UP.getIndex()), 9, -2, 8, par2);
            this.setBlockState(
                par0,
                Blocks.sticky_piston
                    .getStateFromMeta(this.getMetadataWithOffset(Blocks.sticky_piston, EnumFacing.WEST.getIndex())),
                10,
                -2,
                8,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.sticky_piston
                    .getStateFromMeta(this.getMetadataWithOffset(Blocks.sticky_piston, EnumFacing.WEST.getIndex())),
                10,
                -1,
                8,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.unpowered_repeater
                    .getStateFromMeta(
                        this.getMetadataWithOffset(Blocks.unpowered_repeater, EnumFacing.NORTH.getHorizontalIndex())
                    ),
                10,
                -2,
                10,
                par2
            );
            if (!this.placedHiddenChest) {
                this.placedHiddenChest = this.generateChestContents(
                    par0,
                    par2,
                    par1,
                    9,
                    -3,
                    10,
                    WeightedRandomChestContent.func_177629_a(field_175816_i, Items.enchanted_book.getRandom(par1)),
                    2 + par1.nextInt(5)
                );
            }

            return true;
        }
    }

    public static class SwampHut extends ComponentScatteredFeaturePieces.Feature {
        private boolean hasWitch;

        public SwampHut() {
        }

        public SwampHut(Random par0, int par1, int par2) {
            super(par0, par1, 64, par2, 7, 7, 9);
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setBoolean("Witch", this.hasWitch);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.hasWitch = par0.getBoolean("Witch");
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (!this.func_74935_a(par0, par2, 0)) {
                return false;
            }

            this.fillWithBlocks(
                par0,
                par2,
                1,
                1,
                1,
                5,
                1,
                7,
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                4,
                2,
                5,
                4,
                7,
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                1,
                0,
                4,
                1,
                0,
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                2,
                2,
                3,
                3,
                2,
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                2,
                3,
                1,
                3,
                6,
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                2,
                3,
                5,
                3,
                6,
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                2,
                7,
                4,
                3,
                7,
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                Blocks.planks.getStateFromMeta(BlockPlanks.EnumType.SPRUCE.getMetadata()),
                false
            );
            this.fillWithBlocks(
                par0, par2, 1, 0, 2, 1, 3, 2, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 5, 0, 2, 5, 3, 2, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 0, 7, 1, 3, 7, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 5, 0, 7, 5, 3, 7, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 2, 3, 2, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 3, 3, 7, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 1, 3, 4, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 5, 3, 4, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 5, 3, 5, par2);
            this.setBlockState(
                par0,
                Blocks.flower_pot
                    .getDefaultState()
                    .withProperty(BlockFlowerPot.CONTENTS, BlockFlowerPot.EnumFlowerType.MUSHROOM_RED),
                1,
                3,
                5,
                par2
            );
            this.setBlockState(par0, Blocks.crafting_table.getDefaultState(), 3, 2, 6, par2);
            this.setBlockState(par0, Blocks.cauldron.getDefaultState(), 4, 2, 6, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 1, 2, 1, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 5, 2, 1, par2);
            int var4 = this.getMetadataWithOffset(Blocks.oak_stairs, 3);
            int var5 = this.getMetadataWithOffset(Blocks.oak_stairs, 1);
            int var6 = this.getMetadataWithOffset(Blocks.oak_stairs, 0);
            int var7 = this.getMetadataWithOffset(Blocks.oak_stairs, 2);
            this.fillWithBlocks(
                par0,
                par2,
                0,
                4,
                1,
                6,
                4,
                1,
                Blocks.spruce_stairs.getStateFromMeta(var4),
                Blocks.spruce_stairs.getStateFromMeta(var4),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                4,
                2,
                0,
                4,
                7,
                Blocks.spruce_stairs.getStateFromMeta(var6),
                Blocks.spruce_stairs.getStateFromMeta(var6),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                4,
                2,
                6,
                4,
                7,
                Blocks.spruce_stairs.getStateFromMeta(var5),
                Blocks.spruce_stairs.getStateFromMeta(var5),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                4,
                8,
                6,
                4,
                8,
                Blocks.spruce_stairs.getStateFromMeta(var7),
                Blocks.spruce_stairs.getStateFromMeta(var7),
                false
            );

            for (byte var8 = 2; var8 <= 7; var8 += 5) {
                for (byte var9 = 1; var9 <= 5; var9 += 4) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.log.getDefaultState(), var9, -1, var8, par2);
                }
            }

            if (!this.hasWitch) {
                int var12 = this.getXWithOffset(2, 5);
                int var13 = this.getYWithOffset(2);
                int var10 = this.getZWithOffset(2, 5);
                if (par2.isVecInside(new BlockPos(var12, var13, var10))) {
                    this.hasWitch = true;
                    EntityWitch var11 = new EntityWitch(par0);
                    var11.setLocationAndAngles(var12 + 0.5, var13, var10 + 0.5, 0.0F, 0.0F);
                    var11.onInitialSpawn(
                        par0.getDifficultyForLocation(new BlockPos(var12, var13, var10)), (IEntityLivingData)null
                    );
                    par0.spawnEntityInWorld(var11);
                }
            }

            return true;
        }
    }
}
