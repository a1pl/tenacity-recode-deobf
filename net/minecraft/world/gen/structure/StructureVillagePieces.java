package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSandStone;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;

public class StructureVillagePieces {
    public static void registerVillagePieces() {
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.House1.class, "ViBH");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.Field1.class, "ViDF");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.Field2.class, "ViF");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.Torch.class, "ViL");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.Hall.class, "ViPH");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.House4Garden.class, "ViSH");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.WoodHut.class, "ViSmH");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.Church.class, "ViST");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.House2.class, "ViS");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.Start.class, "ViStart");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.Path.class, "ViSR");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.House3.class, "ViTRH");
        MapGenStructureIO.registerStructureComponent(StructureVillagePieces.Well.class, "ViW");
    }

    public static List<StructureVillagePieces.PieceWeight> getStructureVillageWeightedPieceList(Random par0, int par1) {
        ArrayList var2 = Lists.newArrayList();
        var2.add(
            new StructureVillagePieces.PieceWeight(
                StructureVillagePieces.House4Garden.class,
                4,
                MathHelper.getRandomIntegerInRange(par0, 2 + par1, 4 + par1 * 2)
            )
        );
        var2.add(
            new StructureVillagePieces.PieceWeight(
                StructureVillagePieces.Church.class, 20, MathHelper.getRandomIntegerInRange(par0, 0 + par1, 1 + par1)
            )
        );
        var2.add(
            new StructureVillagePieces.PieceWeight(
                StructureVillagePieces.House1.class, 20, MathHelper.getRandomIntegerInRange(par0, 0 + par1, 2 + par1)
            )
        );
        var2.add(
            new StructureVillagePieces.PieceWeight(
                StructureVillagePieces.WoodHut.class,
                3,
                MathHelper.getRandomIntegerInRange(par0, 2 + par1, 5 + par1 * 3)
            )
        );
        var2.add(
            new StructureVillagePieces.PieceWeight(
                StructureVillagePieces.Hall.class, 15, MathHelper.getRandomIntegerInRange(par0, 0 + par1, 2 + par1)
            )
        );
        var2.add(
            new StructureVillagePieces.PieceWeight(
                StructureVillagePieces.Field1.class, 3, MathHelper.getRandomIntegerInRange(par0, 1 + par1, 4 + par1)
            )
        );
        var2.add(
            new StructureVillagePieces.PieceWeight(
                StructureVillagePieces.Field2.class,
                3,
                MathHelper.getRandomIntegerInRange(par0, 2 + par1, 4 + par1 * 2)
            )
        );
        var2.add(
            new StructureVillagePieces.PieceWeight(
                StructureVillagePieces.House2.class, 15, MathHelper.getRandomIntegerInRange(par0, 0, 1 + par1)
            )
        );
        var2.add(
            new StructureVillagePieces.PieceWeight(
                StructureVillagePieces.House3.class,
                8,
                MathHelper.getRandomIntegerInRange(par0, 0 + par1, 3 + par1 * 2)
            )
        );
        Iterator var3 = var2.iterator();

        while (var3.hasNext()) {
            if (((StructureVillagePieces.PieceWeight)var3.next()).villagePiecesLimit == 0) {
                var3.remove();
            }
        }

        return var2;
    }

    private static int func_75079_a(List<StructureVillagePieces.PieceWeight> par0) {
        boolean var1 = false;
        int var2 = 0;

        for (StructureVillagePieces.PieceWeight var4 : par0) {
            if (var4.villagePiecesLimit > 0 && var4.villagePiecesSpawned < var4.villagePiecesLimit) {
                var1 = true;
            }

            var2 += var4.villagePieceWeight;
        }

        return var1 ? var2 : -1;
    }

    private static StructureVillagePieces.Village func_176065_a(
        StructureVillagePieces.Start par0,
        StructureVillagePieces.PieceWeight par1,
        List<StructureComponent> par2,
        Random par3,
        int par4,
        int par5,
        int par6,
        EnumFacing par7,
        int par8
    ) {
        Class var9 = par1.villagePieceClass;
        StructureVillagePieces.Village var10 = null;
        if (var9 == StructureVillagePieces.House4Garden.class) {
            var10 = StructureVillagePieces.House4Garden.func_175858_a(par0, par2, par3, par4, par5, par6, par7, par8);
        } else if (var9 == StructureVillagePieces.Church.class) {
            var10 = StructureVillagePieces.Church.func_175854_a(par0, par2, par3, par4, par5, par6, par7, par8);
        } else if (var9 == StructureVillagePieces.House1.class) {
            var10 = StructureVillagePieces.House1.func_175850_a(par0, par2, par3, par4, par5, par6, par7, par8);
        } else if (var9 == StructureVillagePieces.WoodHut.class) {
            var10 = StructureVillagePieces.WoodHut.func_175853_a(par0, par2, par3, par4, par5, par6, par7, par8);
        } else if (var9 == StructureVillagePieces.Hall.class) {
            var10 = StructureVillagePieces.Hall.func_175857_a(par0, par2, par3, par4, par5, par6, par7, par8);
        } else if (var9 == StructureVillagePieces.Field1.class) {
            var10 = StructureVillagePieces.Field1.func_175851_a(par0, par2, par3, par4, par5, par6, par7, par8);
        } else if (var9 == StructureVillagePieces.Field2.class) {
            var10 = StructureVillagePieces.Field2.func_175852_a(par0, par2, par3, par4, par5, par6, par7, par8);
        } else if (var9 == StructureVillagePieces.House2.class) {
            var10 = StructureVillagePieces.House2.func_175855_a(par0, par2, par3, par4, par5, par6, par7, par8);
        } else if (var9 == StructureVillagePieces.House3.class) {
            var10 = StructureVillagePieces.House3.func_175849_a(par0, par2, par3, par4, par5, par6, par7, par8);
        }

        return var10;
    }

    private static StructureVillagePieces.Village func_176067_c(
        StructureVillagePieces.Start par0,
        List<StructureComponent> par1,
        Random par2,
        int par3,
        int par4,
        int par5,
        EnumFacing par6,
        int par7
    ) {
        int var8 = func_75079_a(par0.structureVillageWeightedPieceList);
        if (var8 <= 0) {
            return null;
        }

        int var9 = 0;

        while (var9 < 5) {
            var9++;
            int var10 = par2.nextInt(var8);

            for (StructureVillagePieces.PieceWeight var12 : par0.structureVillageWeightedPieceList) {
                var10 -= var12.villagePieceWeight;
                if (var10 < 0) {
                    if (!var12.canSpawnMoreVillagePiecesOfType(par7)
                        || var12 == par0.structVillagePieceWeight && par0.structureVillageWeightedPieceList.size() > 1) {
                        break;
                    }

                    StructureVillagePieces.Village var13 = func_176065_a(
                        par0, var12, par1, par2, par3, par4, par5, par6, par7
                    );
                    if (var13 != null) {
                        var12.villagePiecesSpawned++;
                        par0.structVillagePieceWeight = var12;
                        if (!var12.canSpawnMoreVillagePieces()) {
                            par0.structureVillageWeightedPieceList.remove(var12);
                        }

                        return var13;
                    }
                }
            }
        }

        StructureBoundingBox var14 = StructureVillagePieces.Torch.func_175856_a(
            par0, par1, par2, par3, par4, par5, par6
        );
        return var14 != null ? new StructureVillagePieces.Torch(par0, par7, par2, var14, par6) : null;
    }

    private static StructureComponent func_176066_d(
        StructureVillagePieces.Start par0,
        List<StructureComponent> par1,
        Random par2,
        int par3,
        int par4,
        int par5,
        EnumFacing par6,
        int par7
    ) {
        if (par7 > 50) {
            return null;
        }

        if (Math.abs(par3 - par0.getBoundingBox().minX) <= 112 && Math.abs(par5 - par0.getBoundingBox().minZ) <= 112) {
            StructureVillagePieces.Village var8 = func_176067_c(par0, par1, par2, par3, par4, par5, par6, par7 + 1);
            if (var8 != null) {
                int var9 = (var8.boundingBox.minX + var8.boundingBox.maxX) / 2;
                int var10 = (var8.boundingBox.minZ + var8.boundingBox.maxZ) / 2;
                int var11 = var8.boundingBox.maxX - var8.boundingBox.minX;
                int var12 = var8.boundingBox.maxZ - var8.boundingBox.minZ;
                int var13 = var11 > var12 ? var11 : var12;
                if (par0.getWorldChunkManager()
                    .areBiomesViable(var9, var10, var13 / 2 + 4, MapGenVillage.villageSpawnBiomes)) {
                    par1.add(var8);
                    par0.field_74932_i.add(var8);
                    return var8;
                }
            }

            return null;
        } else {
            return null;
        }
    }

    private static StructureComponent func_176069_e(
        StructureVillagePieces.Start par0,
        List<StructureComponent> par1,
        Random par2,
        int par3,
        int par4,
        int par5,
        EnumFacing par6,
        int par7
    ) {
        if (par7 > 3 + par0.terrainType) {
            return null;
        }

        if (Math.abs(par3 - par0.getBoundingBox().minX) <= 112 && Math.abs(par5 - par0.getBoundingBox().minZ) <= 112) {
            StructureBoundingBox var8 = StructureVillagePieces.Path.func_175848_a(
                par0, par1, par2, par3, par4, par5, par6
            );
            if (var8 != null && var8.minY > 10) {
                StructureVillagePieces.Path var9 = new StructureVillagePieces.Path(par0, par7, par2, var8, par6);
                int var10 = (var9.boundingBox.minX + var9.boundingBox.maxX) / 2;
                int var11 = (var9.boundingBox.minZ + var9.boundingBox.maxZ) / 2;
                int var12 = var9.boundingBox.maxX - var9.boundingBox.minX;
                int var13 = var9.boundingBox.maxZ - var9.boundingBox.minZ;
                int var14 = var12 > var13 ? var12 : var13;
                if (par0.getWorldChunkManager()
                    .areBiomesViable(var10, var11, var14 / 2 + 4, MapGenVillage.villageSpawnBiomes)) {
                    par1.add(var9);
                    par0.field_74930_j.add(var9);
                    return var9;
                }
            }

            return null;
        } else {
            return null;
        }
    }

    public static class Church extends StructureVillagePieces.Village {
        public Church() {
        }

        public Church(
            StructureVillagePieces.Start par0, int par1, Random par2, StructureBoundingBox par3, EnumFacing par4
        ) {
            super(par0, par1);
            this.coordBaseMode = par4;
            this.boundingBox = par3;
        }

        public static StructureVillagePieces.Church func_175854_a(
            StructureVillagePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6,
            int par7
        ) {
            StructureBoundingBox var8 = StructureBoundingBox.getComponentToAddBoundingBox(
                par3, par4, par5, 0, 0, 0, 5, 12, 9, par6
            );
            return canVillageGoDeeper(var8) && StructureComponent.findIntersecting(par1, var8) == null
                ? new StructureVillagePieces.Church(par0, par7, par2, var8, par6)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_143015_k < 0) {
                this.field_143015_k = this.getAverageGroundLevel(par0, par2);
                if (this.field_143015_k < 0) {
                    return true;
                }

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 12 - 1, 0);
            }

            this.fillWithBlocks(
                par0, par2, 1, 1, 1, 3, 3, 7, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 5, 1, 3, 9, 3, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                0,
                0,
                3,
                0,
                8,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                1,
                0,
                3,
                10,
                0,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                1,
                1,
                0,
                10,
                3,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                1,
                1,
                4,
                10,
                3,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                4,
                0,
                4,
                7,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                0,
                4,
                4,
                4,
                7,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                1,
                8,
                3,
                4,
                8,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                5,
                4,
                3,
                10,
                4,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                5,
                5,
                3,
                5,
                7,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                9,
                0,
                4,
                9,
                4,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                4,
                0,
                4,
                4,
                4,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 0, 11, 2, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 4, 11, 2, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 2, 11, 0, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 2, 11, 4, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 1, 1, 6, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 1, 1, 7, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 2, 1, 7, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 3, 1, 6, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 3, 1, 7, par2);
            this.setBlockState(
                par0,
                Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 3)),
                1,
                1,
                5,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 3)),
                2,
                1,
                6,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 3)),
                3,
                1,
                5,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 1)),
                1,
                2,
                7,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 0)),
                3,
                2,
                7,
                par2
            );
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 2, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 3, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 4, 2, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 4, 3, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 6, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 7, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 4, 6, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 4, 7, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 2, 6, 0, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 2, 7, 0, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 2, 6, 4, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 2, 7, 4, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 3, 6, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 4, 3, 6, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 2, 3, 8, par2);
            this.setBlockState(
                par0,
                Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode.getOpposite()),
                2,
                4,
                7,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode.rotateY()),
                1,
                4,
                6,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode.rotateYCCW()),
                3,
                4,
                6,
                par2
            );
            this.setBlockState(
                par0, Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode), 2, 4, 5, par2
            );
            int var4 = this.getMetadataWithOffset(Blocks.ladder, 4);

            for (int var5 = 1; var5 <= 9; var5++) {
                this.setBlockState(par0, Blocks.ladder.getStateFromMeta(var4), 3, var5, 3, par2);
            }

            this.setBlockState(par0, Blocks.air.getDefaultState(), 2, 1, 0, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 2, 2, 0, par2);
            this.placeDoorCurrentPosition(
                par0, par2, par1, 2, 1, 0, EnumFacing.getHorizontal(this.getMetadataWithOffset(Blocks.oak_door, 1))
            );
            if (this.getBlockStateFromPos(par0, 2, 0, -1, par2).getBlock().getMaterial() == Material.air
                && this.getBlockStateFromPos(par0, 2, -1, -1, par2).getBlock().getMaterial() != Material.air) {
                this.setBlockState(
                    par0,
                    Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 3)),
                    2,
                    0,
                    -1,
                    par2
                );
            }

            for (int var7 = 0; var7 < 9; var7++) {
                for (int var6 = 0; var6 < 5; var6++) {
                    this.clearCurrentPositionBlocksUpwards(par0, var6, 12, var7, par2);
                    this.replaceAirAndLiquidDownwards(par0, Blocks.cobblestone.getDefaultState(), var6, -1, var7, par2);
                }
            }

            this.spawnVillagers(par0, par2, 2, 1, 2, 1);
            return true;
        }

        @Override
        protected int func_180779_c(int par0, int par1) {
            return 2;
        }
    }

    public static class Field1 extends StructureVillagePieces.Village {
        private Block cropTypeA;
        private Block cropTypeB;
        private Block cropTypeC;
        private Block cropTypeD;

        public Field1() {
        }

        public Field1(
            StructureVillagePieces.Start par0, int par1, Random par2, StructureBoundingBox par3, EnumFacing par4
        ) {
            super(par0, par1);
            this.coordBaseMode = par4;
            this.boundingBox = par3;
            this.cropTypeA = this.func_151559_a(par2);
            this.cropTypeB = this.func_151559_a(par2);
            this.cropTypeC = this.func_151559_a(par2);
            this.cropTypeD = this.func_151559_a(par2);
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setInteger("CA", Block.blockRegistry.getIDForObject(this.cropTypeA));
            par0.setInteger("CB", Block.blockRegistry.getIDForObject(this.cropTypeB));
            par0.setInteger("CC", Block.blockRegistry.getIDForObject(this.cropTypeC));
            par0.setInteger("CD", Block.blockRegistry.getIDForObject(this.cropTypeD));
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.cropTypeA = Block.getBlockById(par0.getInteger("CA"));
            this.cropTypeB = Block.getBlockById(par0.getInteger("CB"));
            this.cropTypeC = Block.getBlockById(par0.getInteger("CC"));
            this.cropTypeD = Block.getBlockById(par0.getInteger("CD"));
        }

        private Block func_151559_a(Random par0) {
            switch (par0.nextInt(5)) {
                case 0:
                    return Blocks.carrots;
                case 1:
                    return Blocks.potatoes;
                default:
                    return Blocks.wheat;
            }
        }

        public static StructureVillagePieces.Field1 func_175851_a(
            StructureVillagePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6,
            int par7
        ) {
            StructureBoundingBox var8 = StructureBoundingBox.getComponentToAddBoundingBox(
                par3, par4, par5, 0, 0, 0, 13, 4, 9, par6
            );
            return canVillageGoDeeper(var8) && StructureComponent.findIntersecting(par1, var8) == null
                ? new StructureVillagePieces.Field1(par0, par7, par2, var8, par6)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_143015_k < 0) {
                this.field_143015_k = this.getAverageGroundLevel(par0, par2);
                if (this.field_143015_k < 0) {
                    return true;
                }

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 4 - 1, 0);
            }

            this.fillWithBlocks(
                par0, par2, 0, 1, 0, 12, 4, 8, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                0,
                1,
                2,
                0,
                7,
                Blocks.farmland.getDefaultState(),
                Blocks.farmland.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                0,
                1,
                5,
                0,
                7,
                Blocks.farmland.getDefaultState(),
                Blocks.farmland.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                7,
                0,
                1,
                8,
                0,
                7,
                Blocks.farmland.getDefaultState(),
                Blocks.farmland.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                10,
                0,
                1,
                11,
                0,
                7,
                Blocks.farmland.getDefaultState(),
                Blocks.farmland.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 0, 0, 0, 0, 8, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 6, 0, 0, 6, 0, 8, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 12, 0, 0, 12, 0, 8, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 0, 0, 11, 0, 0, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 0, 8, 11, 0, 8, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 3, 0, 1, 3, 0, 7, Blocks.water.getDefaultState(), Blocks.water.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 9, 0, 1, 9, 0, 7, Blocks.water.getDefaultState(), Blocks.water.getDefaultState(), false
            );

            for (int var4 = 1; var4 <= 7; var4++) {
                this.setBlockState(
                    par0,
                    this.cropTypeA.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    1,
                    1,
                    var4,
                    par2
                );
                this.setBlockState(
                    par0,
                    this.cropTypeA.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    2,
                    1,
                    var4,
                    par2
                );
                this.setBlockState(
                    par0,
                    this.cropTypeB.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    4,
                    1,
                    var4,
                    par2
                );
                this.setBlockState(
                    par0,
                    this.cropTypeB.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    5,
                    1,
                    var4,
                    par2
                );
                this.setBlockState(
                    par0,
                    this.cropTypeC.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    7,
                    1,
                    var4,
                    par2
                );
                this.setBlockState(
                    par0,
                    this.cropTypeC.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    8,
                    1,
                    var4,
                    par2
                );
                this.setBlockState(
                    par0,
                    this.cropTypeD.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    10,
                    1,
                    var4,
                    par2
                );
                this.setBlockState(
                    par0,
                    this.cropTypeD.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    11,
                    1,
                    var4,
                    par2
                );
            }

            for (int var6 = 0; var6 < 9; var6++) {
                for (int var5 = 0; var5 < 13; var5++) {
                    this.clearCurrentPositionBlocksUpwards(par0, var5, 4, var6, par2);
                    this.replaceAirAndLiquidDownwards(par0, Blocks.dirt.getDefaultState(), var5, -1, var6, par2);
                }
            }

            return true;
        }
    }

    public static class Field2 extends StructureVillagePieces.Village {
        private Block cropTypeA;
        private Block cropTypeB;

        public Field2() {
        }

        public Field2(
            StructureVillagePieces.Start par0, int par1, Random par2, StructureBoundingBox par3, EnumFacing par4
        ) {
            super(par0, par1);
            this.coordBaseMode = par4;
            this.boundingBox = par3;
            this.cropTypeA = this.func_151560_a(par2);
            this.cropTypeB = this.func_151560_a(par2);
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setInteger("CA", Block.blockRegistry.getIDForObject(this.cropTypeA));
            par0.setInteger("CB", Block.blockRegistry.getIDForObject(this.cropTypeB));
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.cropTypeA = Block.getBlockById(par0.getInteger("CA"));
            this.cropTypeB = Block.getBlockById(par0.getInteger("CB"));
        }

        private Block func_151560_a(Random par0) {
            switch (par0.nextInt(5)) {
                case 0:
                    return Blocks.carrots;
                case 1:
                    return Blocks.potatoes;
                default:
                    return Blocks.wheat;
            }
        }

        public static StructureVillagePieces.Field2 func_175852_a(
            StructureVillagePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6,
            int par7
        ) {
            StructureBoundingBox var8 = StructureBoundingBox.getComponentToAddBoundingBox(
                par3, par4, par5, 0, 0, 0, 7, 4, 9, par6
            );
            return canVillageGoDeeper(var8) && StructureComponent.findIntersecting(par1, var8) == null
                ? new StructureVillagePieces.Field2(par0, par7, par2, var8, par6)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_143015_k < 0) {
                this.field_143015_k = this.getAverageGroundLevel(par0, par2);
                if (this.field_143015_k < 0) {
                    return true;
                }

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 4 - 1, 0);
            }

            this.fillWithBlocks(
                par0, par2, 0, 1, 0, 6, 4, 8, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                0,
                1,
                2,
                0,
                7,
                Blocks.farmland.getDefaultState(),
                Blocks.farmland.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                0,
                1,
                5,
                0,
                7,
                Blocks.farmland.getDefaultState(),
                Blocks.farmland.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 0, 0, 0, 0, 8, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 6, 0, 0, 6, 0, 8, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 0, 0, 5, 0, 0, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 0, 8, 5, 0, 8, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 3, 0, 1, 3, 0, 7, Blocks.water.getDefaultState(), Blocks.water.getDefaultState(), false
            );

            for (int var4 = 1; var4 <= 7; var4++) {
                this.setBlockState(
                    par0,
                    this.cropTypeA.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    1,
                    1,
                    var4,
                    par2
                );
                this.setBlockState(
                    par0,
                    this.cropTypeA.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    2,
                    1,
                    var4,
                    par2
                );
                this.setBlockState(
                    par0,
                    this.cropTypeB.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    4,
                    1,
                    var4,
                    par2
                );
                this.setBlockState(
                    par0,
                    this.cropTypeB.getStateFromMeta(MathHelper.getRandomIntegerInRange(par1, 2, 7)),
                    5,
                    1,
                    var4,
                    par2
                );
            }

            for (int var6 = 0; var6 < 9; var6++) {
                for (int var5 = 0; var5 < 7; var5++) {
                    this.clearCurrentPositionBlocksUpwards(par0, var5, 4, var6, par2);
                    this.replaceAirAndLiquidDownwards(par0, Blocks.dirt.getDefaultState(), var5, -1, var6, par2);
                }
            }

            return true;
        }
    }

    public static class Hall extends StructureVillagePieces.Village {
        public Hall() {
        }

        public Hall(
            StructureVillagePieces.Start par0, int par1, Random par2, StructureBoundingBox par3, EnumFacing par4
        ) {
            super(par0, par1);
            this.coordBaseMode = par4;
            this.boundingBox = par3;
        }

        public static StructureVillagePieces.Hall func_175857_a(
            StructureVillagePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6,
            int par7
        ) {
            StructureBoundingBox var8 = StructureBoundingBox.getComponentToAddBoundingBox(
                par3, par4, par5, 0, 0, 0, 9, 7, 11, par6
            );
            return canVillageGoDeeper(var8) && StructureComponent.findIntersecting(par1, var8) == null
                ? new StructureVillagePieces.Hall(par0, par7, par2, var8, par6)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_143015_k < 0) {
                this.field_143015_k = this.getAverageGroundLevel(par0, par2);
                if (this.field_143015_k < 0) {
                    return true;
                }

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 7 - 1, 0);
            }

            this.fillWithBlocks(
                par0, par2, 1, 1, 1, 7, 4, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 2, 1, 6, 8, 4, 10, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 2, 0, 6, 8, 0, 10, Blocks.dirt.getDefaultState(), Blocks.dirt.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 6, 0, 6, par2);
            this.fillWithBlocks(
                par0,
                par2,
                2,
                1,
                6,
                2,
                1,
                10,
                Blocks.oak_fence.getDefaultState(),
                Blocks.oak_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                1,
                6,
                8,
                1,
                10,
                Blocks.oak_fence.getDefaultState(),
                Blocks.oak_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                3,
                1,
                10,
                7,
                1,
                10,
                Blocks.oak_fence.getDefaultState(),
                Blocks.oak_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 1, 0, 1, 7, 0, 4, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                0,
                3,
                5,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                0,
                0,
                8,
                3,
                5,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                0,
                0,
                7,
                1,
                0,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                0,
                5,
                7,
                1,
                5,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 1, 2, 0, 7, 3, 0, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 2, 5, 7, 3, 5, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 4, 1, 8, 4, 1, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 4, 4, 8, 4, 4, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 5, 2, 8, 5, 3, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 0, 4, 2, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 0, 4, 3, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 8, 4, 2, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 8, 4, 3, par2);
            int var4 = this.getMetadataWithOffset(Blocks.oak_stairs, 3);
            int var5 = this.getMetadataWithOffset(Blocks.oak_stairs, 2);

            for (int var6 = -1; var6 <= 2; var6++) {
                for (int var7 = 0; var7 <= 8; var7++) {
                    this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var4), var7, 4 + var6, var6, par2);
                    this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var5), var7, 4 + var6, 5 - var6, par2);
                }
            }

            this.setBlockState(par0, Blocks.log.getDefaultState(), 0, 2, 1, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 0, 2, 4, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 8, 2, 1, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 8, 2, 4, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 2, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 2, 3, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 8, 2, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 8, 2, 3, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 2, 2, 5, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 3, 2, 5, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 5, 2, 0, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 6, 2, 5, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 2, 1, 3, par2);
            this.setBlockState(par0, Blocks.wooden_pressure_plate.getDefaultState(), 2, 2, 3, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 1, 1, 4, par2);
            this.setBlockState(
                par0,
                Blocks.oak_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.oak_stairs, 3)),
                2,
                1,
                4,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.oak_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.oak_stairs, 1)),
                1,
                1,
                3,
                par2
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                0,
                1,
                7,
                0,
                3,
                Blocks.double_stone_slab.getDefaultState(),
                Blocks.double_stone_slab.getDefaultState(),
                false
            );
            this.setBlockState(par0, Blocks.double_stone_slab.getDefaultState(), 6, 1, 1, par2);
            this.setBlockState(par0, Blocks.double_stone_slab.getDefaultState(), 6, 1, 2, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 2, 1, 0, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 2, 2, 0, par2);
            this.setBlockState(
                par0, Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode), 2, 3, 1, par2
            );
            this.placeDoorCurrentPosition(
                par0, par2, par1, 2, 1, 0, EnumFacing.getHorizontal(this.getMetadataWithOffset(Blocks.oak_door, 1))
            );
            if (this.getBlockStateFromPos(par0, 2, 0, -1, par2).getBlock().getMaterial() == Material.air
                && this.getBlockStateFromPos(par0, 2, -1, -1, par2).getBlock().getMaterial() != Material.air) {
                this.setBlockState(
                    par0,
                    Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 3)),
                    2,
                    0,
                    -1,
                    par2
                );
            }

            this.setBlockState(par0, Blocks.air.getDefaultState(), 6, 1, 5, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 6, 2, 5, par2);
            this.setBlockState(
                par0,
                Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode.getOpposite()),
                6,
                3,
                4,
                par2
            );
            this.placeDoorCurrentPosition(
                par0, par2, par1, 6, 1, 5, EnumFacing.getHorizontal(this.getMetadataWithOffset(Blocks.oak_door, 1))
            );

            for (int var8 = 0; var8 < 5; var8++) {
                for (int var9 = 0; var9 < 9; var9++) {
                    this.clearCurrentPositionBlocksUpwards(par0, var9, 7, var8, par2);
                    this.replaceAirAndLiquidDownwards(par0, Blocks.cobblestone.getDefaultState(), var9, -1, var8, par2);
                }
            }

            this.spawnVillagers(par0, par2, 4, 1, 2, 2);
            return true;
        }

        @Override
        protected int func_180779_c(int par0, int par1) {
            return par0 == 0 ? 4 : super.func_180779_c(par0, par1);
        }
    }

    public static class House1 extends StructureVillagePieces.Village {
        public House1() {
        }

        public House1(
            StructureVillagePieces.Start par0, int par1, Random par2, StructureBoundingBox par3, EnumFacing par4
        ) {
            super(par0, par1);
            this.coordBaseMode = par4;
            this.boundingBox = par3;
        }

        public static StructureVillagePieces.House1 func_175850_a(
            StructureVillagePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6,
            int par7
        ) {
            StructureBoundingBox var8 = StructureBoundingBox.getComponentToAddBoundingBox(
                par3, par4, par5, 0, 0, 0, 9, 9, 6, par6
            );
            return canVillageGoDeeper(var8) && StructureComponent.findIntersecting(par1, var8) == null
                ? new StructureVillagePieces.House1(par0, par7, par2, var8, par6)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_143015_k < 0) {
                this.field_143015_k = this.getAverageGroundLevel(par0, par2);
                if (this.field_143015_k < 0) {
                    return true;
                }

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 9 - 1, 0);
            }

            this.fillWithBlocks(
                par0, par2, 1, 1, 1, 7, 5, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                8,
                0,
                5,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                5,
                0,
                8,
                5,
                5,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                6,
                1,
                8,
                6,
                4,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                7,
                2,
                8,
                7,
                3,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            int var4 = this.getMetadataWithOffset(Blocks.oak_stairs, 3);
            int var5 = this.getMetadataWithOffset(Blocks.oak_stairs, 2);

            for (int var6 = -1; var6 <= 2; var6++) {
                for (int var7 = 0; var7 <= 8; var7++) {
                    this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var4), var7, 6 + var6, var6, par2);
                    this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var5), var7, 6 + var6, 5 - var6, par2);
                }
            }

            this.fillWithBlocks(
                par0,
                par2,
                0,
                1,
                0,
                0,
                1,
                5,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                1,
                5,
                8,
                1,
                5,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                1,
                0,
                8,
                1,
                4,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                1,
                0,
                7,
                1,
                0,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                0,
                0,
                4,
                0,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                5,
                0,
                4,
                5,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                2,
                5,
                8,
                4,
                5,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                2,
                0,
                8,
                4,
                0,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 2, 1, 0, 4, 4, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 2, 5, 7, 4, 5, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 8, 2, 1, 8, 4, 4, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 2, 0, 7, 4, 0, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 4, 2, 0, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 5, 2, 0, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 6, 2, 0, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 4, 3, 0, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 5, 3, 0, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 6, 3, 0, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 2, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 2, 3, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 3, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 3, 3, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 8, 2, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 8, 2, 3, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 8, 3, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 8, 3, 3, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 2, 2, 5, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 3, 2, 5, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 5, 2, 5, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 6, 2, 5, par2);
            this.fillWithBlocks(
                par0, par2, 1, 4, 1, 7, 4, 1, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 4, 4, 7, 4, 4, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                3,
                4,
                7,
                3,
                4,
                Blocks.bookshelf.getDefaultState(),
                Blocks.bookshelf.getDefaultState(),
                false
            );
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 7, 1, 4, par2);
            this.setBlockState(
                par0,
                Blocks.oak_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.oak_stairs, 0)),
                7,
                1,
                3,
                par2
            );
            int var9 = this.getMetadataWithOffset(Blocks.oak_stairs, 3);
            this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var9), 6, 1, 4, par2);
            this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var9), 5, 1, 4, par2);
            this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var9), 4, 1, 4, par2);
            this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var9), 3, 1, 4, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 6, 1, 3, par2);
            this.setBlockState(par0, Blocks.wooden_pressure_plate.getDefaultState(), 6, 2, 3, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 4, 1, 3, par2);
            this.setBlockState(par0, Blocks.wooden_pressure_plate.getDefaultState(), 4, 2, 3, par2);
            this.setBlockState(par0, Blocks.crafting_table.getDefaultState(), 7, 1, 1, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 1, 1, 0, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 1, 2, 0, par2);
            this.placeDoorCurrentPosition(
                par0, par2, par1, 1, 1, 0, EnumFacing.getHorizontal(this.getMetadataWithOffset(Blocks.oak_door, 1))
            );
            if (this.getBlockStateFromPos(par0, 1, 0, -1, par2).getBlock().getMaterial() == Material.air
                && this.getBlockStateFromPos(par0, 1, -1, -1, par2).getBlock().getMaterial() != Material.air) {
                this.setBlockState(
                    par0,
                    Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 3)),
                    1,
                    0,
                    -1,
                    par2
                );
            }

            for (int var10 = 0; var10 < 6; var10++) {
                for (int var8 = 0; var8 < 9; var8++) {
                    this.clearCurrentPositionBlocksUpwards(par0, var8, 9, var10, par2);
                    this.replaceAirAndLiquidDownwards(par0, Blocks.cobblestone.getDefaultState(), var8, -1, var10, par2);
                }
            }

            this.spawnVillagers(par0, par2, 2, 1, 2, 1);
            return true;
        }

        @Override
        protected int func_180779_c(int par0, int par1) {
            return 1;
        }
    }

    public static class House2 extends StructureVillagePieces.Village {
        private static final List<WeightedRandomChestContent> villageBlacksmithChestContents = Lists.newArrayList(
            new WeightedRandomChestContent[]{
                new WeightedRandomChestContent(Items.diamond, 0, 1, 3, 3),
                new WeightedRandomChestContent(Items.iron_ingot, 0, 1, 5, 10),
                new WeightedRandomChestContent(Items.gold_ingot, 0, 1, 3, 5),
                new WeightedRandomChestContent(Items.bread, 0, 1, 3, 15),
                new WeightedRandomChestContent(Items.apple, 0, 1, 3, 15),
                new WeightedRandomChestContent(Items.iron_pickaxe, 0, 1, 1, 5),
                new WeightedRandomChestContent(Items.iron_sword, 0, 1, 1, 5),
                new WeightedRandomChestContent(Items.iron_chestplate, 0, 1, 1, 5),
                new WeightedRandomChestContent(Items.iron_helmet, 0, 1, 1, 5),
                new WeightedRandomChestContent(Items.iron_leggings, 0, 1, 1, 5),
                new WeightedRandomChestContent(Items.iron_boots, 0, 1, 1, 5),
                new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.obsidian), 0, 3, 7, 5),
                new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.sapling), 0, 3, 7, 5),
                new WeightedRandomChestContent(Items.saddle, 0, 1, 1, 3),
                new WeightedRandomChestContent(Items.iron_horse_armor, 0, 1, 1, 1),
                new WeightedRandomChestContent(Items.golden_horse_armor, 0, 1, 1, 1),
                new WeightedRandomChestContent(Items.diamond_horse_armor, 0, 1, 1, 1)
            }
        );
        private boolean hasMadeChest;

        public House2() {
        }

        public House2(
            StructureVillagePieces.Start par0, int par1, Random par2, StructureBoundingBox par3, EnumFacing par4
        ) {
            super(par0, par1);
            this.coordBaseMode = par4;
            this.boundingBox = par3;
        }

        public static StructureVillagePieces.House2 func_175855_a(
            StructureVillagePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6,
            int par7
        ) {
            StructureBoundingBox var8 = StructureBoundingBox.getComponentToAddBoundingBox(
                par3, par4, par5, 0, 0, 0, 10, 6, 7, par6
            );
            return canVillageGoDeeper(var8) && StructureComponent.findIntersecting(par1, var8) == null
                ? new StructureVillagePieces.House2(par0, par7, par2, var8, par6)
                : null;
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setBoolean("Chest", this.hasMadeChest);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.hasMadeChest = par0.getBoolean("Chest");
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_143015_k < 0) {
                this.field_143015_k = this.getAverageGroundLevel(par0, par2);
                if (this.field_143015_k < 0) {
                    return true;
                }

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 6 - 1, 0);
            }

            this.fillWithBlocks(
                par0, par2, 0, 1, 0, 9, 4, 6, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                9,
                0,
                6,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                4,
                0,
                9,
                4,
                6,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                5,
                0,
                9,
                5,
                6,
                Blocks.stone_slab.getDefaultState(),
                Blocks.stone_slab.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 1, 5, 1, 8, 5, 5, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 1, 0, 2, 3, 0, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 1, 0, 0, 4, 0, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 3, 1, 0, 3, 4, 0, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 1, 6, 0, 4, 6, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 3, 3, 1, par2);
            this.fillWithBlocks(
                par0, par2, 3, 1, 2, 3, 3, 2, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 4, 1, 3, 5, 3, 3, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 1, 1, 0, 3, 5, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 1, 6, 5, 3, 6, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                1,
                0,
                5,
                3,
                0,
                Blocks.oak_fence.getDefaultState(),
                Blocks.oak_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                9,
                1,
                0,
                9,
                3,
                0,
                Blocks.oak_fence.getDefaultState(),
                Blocks.oak_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                1,
                4,
                9,
                4,
                6,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.setBlockState(par0, Blocks.flowing_lava.getDefaultState(), 7, 1, 5, par2);
            this.setBlockState(par0, Blocks.flowing_lava.getDefaultState(), 8, 1, 5, par2);
            this.setBlockState(par0, Blocks.iron_bars.getDefaultState(), 9, 2, 5, par2);
            this.setBlockState(par0, Blocks.iron_bars.getDefaultState(), 9, 2, 4, par2);
            this.fillWithBlocks(
                par0, par2, 7, 2, 4, 8, 2, 5, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 6, 1, 3, par2);
            this.setBlockState(par0, Blocks.furnace.getDefaultState(), 6, 2, 3, par2);
            this.setBlockState(par0, Blocks.furnace.getDefaultState(), 6, 3, 3, par2);
            this.setBlockState(par0, Blocks.double_stone_slab.getDefaultState(), 8, 1, 1, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 2, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 2, 4, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 2, 2, 6, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 4, 2, 6, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 2, 1, 4, par2);
            this.setBlockState(par0, Blocks.wooden_pressure_plate.getDefaultState(), 2, 2, 4, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 1, 1, 5, par2);
            this.setBlockState(
                par0,
                Blocks.oak_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.oak_stairs, 3)),
                2,
                1,
                5,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.oak_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.oak_stairs, 1)),
                1,
                1,
                4,
                par2
            );
            if (!this.hasMadeChest
                && par2.isVecInside(
                    new BlockPos(this.getXWithOffset(5, 5), this.getYWithOffset(1), this.getZWithOffset(5, 5))
                )) {
                this.hasMadeChest = true;
                this.generateChestContents(
                    par0, par2, par1, 5, 1, 5, villageBlacksmithChestContents, 3 + par1.nextInt(6)
                );
            }

            for (int var4 = 6; var4 <= 8; var4++) {
                if (this.getBlockStateFromPos(par0, var4, 0, -1, par2).getBlock().getMaterial() == Material.air
                    && this.getBlockStateFromPos(par0, var4, -1, -1, par2).getBlock().getMaterial() != Material.air) {
                    this.setBlockState(
                        par0,
                        Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 3)),
                        var4,
                        0,
                        -1,
                        par2
                    );
                }
            }

            for (int var6 = 0; var6 < 7; var6++) {
                for (int var5 = 0; var5 < 10; var5++) {
                    this.clearCurrentPositionBlocksUpwards(par0, var5, 6, var6, par2);
                    this.replaceAirAndLiquidDownwards(par0, Blocks.cobblestone.getDefaultState(), var5, -1, var6, par2);
                }
            }

            this.spawnVillagers(par0, par2, 7, 1, 1, 1);
            return true;
        }

        @Override
        protected int func_180779_c(int par0, int par1) {
            return 3;
        }
    }

    public static class House3 extends StructureVillagePieces.Village {
        public House3() {
        }

        public House3(
            StructureVillagePieces.Start par0, int par1, Random par2, StructureBoundingBox par3, EnumFacing par4
        ) {
            super(par0, par1);
            this.coordBaseMode = par4;
            this.boundingBox = par3;
        }

        public static StructureVillagePieces.House3 func_175849_a(
            StructureVillagePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6,
            int par7
        ) {
            StructureBoundingBox var8 = StructureBoundingBox.getComponentToAddBoundingBox(
                par3, par4, par5, 0, 0, 0, 9, 7, 12, par6
            );
            return canVillageGoDeeper(var8) && StructureComponent.findIntersecting(par1, var8) == null
                ? new StructureVillagePieces.House3(par0, par7, par2, var8, par6)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_143015_k < 0) {
                this.field_143015_k = this.getAverageGroundLevel(par0, par2);
                if (this.field_143015_k < 0) {
                    return true;
                }

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 7 - 1, 0);
            }

            this.fillWithBlocks(
                par0, par2, 1, 1, 1, 7, 4, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 2, 1, 6, 8, 4, 10, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 2, 0, 5, 8, 0, 10, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 0, 1, 7, 0, 4, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                0,
                3,
                5,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                0,
                0,
                8,
                3,
                10,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                0,
                0,
                7,
                2,
                0,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                0,
                5,
                2,
                1,
                5,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                0,
                6,
                2,
                3,
                10,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                3,
                0,
                10,
                7,
                3,
                10,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 1, 2, 0, 7, 3, 0, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 2, 5, 2, 3, 5, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 4, 1, 8, 4, 1, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 4, 4, 3, 4, 4, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 5, 2, 8, 5, 3, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 0, 4, 2, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 0, 4, 3, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 8, 4, 2, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 8, 4, 3, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 8, 4, 4, par2);
            int var4 = this.getMetadataWithOffset(Blocks.oak_stairs, 3);
            int var5 = this.getMetadataWithOffset(Blocks.oak_stairs, 2);

            for (int var6 = -1; var6 <= 2; var6++) {
                for (int var7 = 0; var7 <= 8; var7++) {
                    this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var4), var7, 4 + var6, var6, par2);
                    if ((var6 > -1 || var7 <= 1) && (var6 > 0 || var7 <= 3) && (var6 > 1 || var7 <= 4 || var7 >= 6)) {
                        this.setBlockState(
                            par0, Blocks.oak_stairs.getStateFromMeta(var5), var7, 4 + var6, 5 - var6, par2
                        );
                    }
                }
            }

            this.fillWithBlocks(
                par0, par2, 3, 4, 5, 3, 4, 10, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 7, 4, 2, 7, 4, 10, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 4, 5, 4, 4, 5, 10, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 6, 5, 4, 6, 5, 10, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 5, 6, 3, 5, 6, 10, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            int var10 = this.getMetadataWithOffset(Blocks.oak_stairs, 0);

            for (int var11 = 4; var11 >= 1; var11--) {
                this.setBlockState(par0, Blocks.planks.getDefaultState(), var11, 2 + var11, 7 - var11, par2);

                for (int var8 = 8 - var11; var8 <= 10; var8++) {
                    this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var10), var11, 2 + var11, var8, par2);
                }
            }

            int var12 = this.getMetadataWithOffset(Blocks.oak_stairs, 1);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 6, 6, 3, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 7, 5, 4, par2);
            this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var12), 6, 6, 4, par2);

            for (int var13 = 6; var13 <= 8; var13++) {
                for (int var9 = 5; var9 <= 10; var9++) {
                    this.setBlockState(par0, Blocks.oak_stairs.getStateFromMeta(var12), var13, 12 - var13, var9, par2);
                }
            }

            this.setBlockState(par0, Blocks.log.getDefaultState(), 0, 2, 1, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 0, 2, 4, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 2, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 2, 3, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 4, 2, 0, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 5, 2, 0, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 6, 2, 0, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 8, 2, 1, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 8, 2, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 8, 2, 3, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 8, 2, 4, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 8, 2, 5, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 8, 2, 6, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 8, 2, 7, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 8, 2, 8, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 8, 2, 9, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 2, 2, 6, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 2, 2, 7, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 2, 2, 8, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 2, 2, 9, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 4, 4, 10, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 5, 4, 10, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 6, 4, 10, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 5, 5, 10, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 2, 1, 0, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 2, 2, 0, par2);
            this.setBlockState(
                par0, Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode), 2, 3, 1, par2
            );
            this.placeDoorCurrentPosition(
                par0, par2, par1, 2, 1, 0, EnumFacing.getHorizontal(this.getMetadataWithOffset(Blocks.oak_door, 1))
            );
            this.fillWithBlocks(
                par0, par2, 1, 0, -1, 3, 2, -1, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            if (this.getBlockStateFromPos(par0, 2, 0, -1, par2).getBlock().getMaterial() == Material.air
                && this.getBlockStateFromPos(par0, 2, -1, -1, par2).getBlock().getMaterial() != Material.air) {
                this.setBlockState(
                    par0,
                    Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 3)),
                    2,
                    0,
                    -1,
                    par2
                );
            }

            for (int var14 = 0; var14 < 5; var14++) {
                for (int var16 = 0; var16 < 9; var16++) {
                    this.clearCurrentPositionBlocksUpwards(par0, var16, 7, var14, par2);
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.cobblestone.getDefaultState(), var16, -1, var14, par2
                    );
                }
            }

            for (int var15 = 5; var15 < 11; var15++) {
                for (int var17 = 2; var17 < 9; var17++) {
                    this.clearCurrentPositionBlocksUpwards(par0, var17, 7, var15, par2);
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.cobblestone.getDefaultState(), var17, -1, var15, par2
                    );
                }
            }

            this.spawnVillagers(par0, par2, 4, 1, 2, 2);
            return true;
        }
    }

    public static class House4Garden extends StructureVillagePieces.Village {
        private boolean isRoofAccessible;

        public House4Garden() {
        }

        public House4Garden(
            StructureVillagePieces.Start par0, int par1, Random par2, StructureBoundingBox par3, EnumFacing par4
        ) {
            super(par0, par1);
            this.coordBaseMode = par4;
            this.boundingBox = par3;
            this.isRoofAccessible = par2.nextBoolean();
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setBoolean("Terrace", this.isRoofAccessible);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.isRoofAccessible = par0.getBoolean("Terrace");
        }

        public static StructureVillagePieces.House4Garden func_175858_a(
            StructureVillagePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6,
            int par7
        ) {
            StructureBoundingBox var8 = StructureBoundingBox.getComponentToAddBoundingBox(
                par3, par4, par5, 0, 0, 0, 5, 6, 5, par6
            );
            return StructureComponent.findIntersecting(par1, var8) != null
                ? null
                : new StructureVillagePieces.House4Garden(par0, par7, par2, var8, par6);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_143015_k < 0) {
                this.field_143015_k = this.getAverageGroundLevel(par0, par2);
                if (this.field_143015_k < 0) {
                    return true;
                }

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 6 - 1, 0);
            }

            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                4,
                0,
                4,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 4, 0, 4, 4, 4, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 4, 1, 3, 4, 3, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 0, 1, 0, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 0, 2, 0, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 0, 3, 0, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 4, 1, 0, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 4, 2, 0, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 4, 3, 0, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 0, 1, 4, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 0, 2, 4, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 0, 3, 4, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 4, 1, 4, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 4, 2, 4, par2);
            this.setBlockState(par0, Blocks.cobblestone.getDefaultState(), 4, 3, 4, par2);
            this.fillWithBlocks(
                par0, par2, 0, 1, 1, 0, 3, 3, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 4, 1, 1, 4, 3, 3, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 1, 4, 3, 3, 4, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 2, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 2, 2, 4, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 4, 2, 2, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 1, 1, 0, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 1, 2, 0, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 1, 3, 0, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 2, 3, 0, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 3, 3, 0, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 3, 2, 0, par2);
            this.setBlockState(par0, Blocks.planks.getDefaultState(), 3, 1, 0, par2);
            if (this.getBlockStateFromPos(par0, 2, 0, -1, par2).getBlock().getMaterial() == Material.air
                && this.getBlockStateFromPos(par0, 2, -1, -1, par2).getBlock().getMaterial() != Material.air) {
                this.setBlockState(
                    par0,
                    Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 3)),
                    2,
                    0,
                    -1,
                    par2
                );
            }

            this.fillWithBlocks(
                par0, par2, 1, 1, 1, 3, 3, 3, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            if (this.isRoofAccessible) {
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 0, 5, 0, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 1, 5, 0, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 2, 5, 0, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 3, 5, 0, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 4, 5, 0, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 0, 5, 4, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 1, 5, 4, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 2, 5, 4, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 3, 5, 4, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 4, 5, 4, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 4, 5, 1, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 4, 5, 2, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 4, 5, 3, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 0, 5, 1, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 0, 5, 2, par2);
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 0, 5, 3, par2);
            }

            if (this.isRoofAccessible) {
                int var4 = this.getMetadataWithOffset(Blocks.ladder, 3);
                this.setBlockState(par0, Blocks.ladder.getStateFromMeta(var4), 3, 1, 3, par2);
                this.setBlockState(par0, Blocks.ladder.getStateFromMeta(var4), 3, 2, 3, par2);
                this.setBlockState(par0, Blocks.ladder.getStateFromMeta(var4), 3, 3, 3, par2);
                this.setBlockState(par0, Blocks.ladder.getStateFromMeta(var4), 3, 4, 3, par2);
            }

            this.setBlockState(
                par0, Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode), 2, 3, 1, par2
            );

            for (int var6 = 0; var6 < 5; var6++) {
                for (int var5 = 0; var5 < 5; var5++) {
                    this.clearCurrentPositionBlocksUpwards(par0, var5, 6, var6, par2);
                    this.replaceAirAndLiquidDownwards(par0, Blocks.cobblestone.getDefaultState(), var5, -1, var6, par2);
                }
            }

            this.spawnVillagers(par0, par2, 1, 1, 2, 1);
            return true;
        }
    }

    public static class Path extends StructureVillagePieces.Road {
        private int length;

        public Path() {
        }

        public Path(
            StructureVillagePieces.Start par0, int par1, Random par2, StructureBoundingBox par3, EnumFacing par4
        ) {
            super(par0, par1);
            this.coordBaseMode = par4;
            this.boundingBox = par3;
            this.length = Math.max(par3.getXSize(), par3.getZSize());
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setInteger("Length", this.length);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.length = par0.getInteger("Length");
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            boolean var4 = false;

            for (int var5 = par2.nextInt(5); var5 < this.length - 8; var5 += 2 + par2.nextInt(5)) {
                StructureComponent var6 = this.getNextComponentNN(
                    (StructureVillagePieces.Start)par0, par1, par2, 0, var5
                );
                if (var6 != null) {
                    var5 += Math.max(var6.boundingBox.getXSize(), var6.boundingBox.getZSize());
                    var4 = true;
                }
            }

            for (int var7 = par2.nextInt(5); var7 < this.length - 8; var7 += 2 + par2.nextInt(5)) {
                StructureComponent var8 = this.getNextComponentPP(
                    (StructureVillagePieces.Start)par0, par1, par2, 0, var7
                );
                if (var8 != null) {
                    var7 += Math.max(var8.boundingBox.getXSize(), var8.boundingBox.getZSize());
                    var4 = true;
                }
            }

            if (var4 && par2.nextInt(3) > 0 && this.coordBaseMode != null) {
                switch (this.coordBaseMode) {
                    case NORTH:
                        StructureVillagePieces.func_176069_e(
                            (StructureVillagePieces.Start)par0,
                            par1,
                            par2,
                            this.boundingBox.minX - 1,
                            this.boundingBox.minY,
                            this.boundingBox.minZ,
                            EnumFacing.WEST,
                            this.getComponentType()
                        );
                        break;
                    case SOUTH:
                        StructureVillagePieces.func_176069_e(
                            (StructureVillagePieces.Start)par0,
                            par1,
                            par2,
                            this.boundingBox.minX - 1,
                            this.boundingBox.minY,
                            this.boundingBox.maxZ - 2,
                            EnumFacing.WEST,
                            this.getComponentType()
                        );
                        break;
                    case WEST:
                        StructureVillagePieces.func_176069_e(
                            (StructureVillagePieces.Start)par0,
                            par1,
                            par2,
                            this.boundingBox.minX,
                            this.boundingBox.minY,
                            this.boundingBox.minZ - 1,
                            EnumFacing.NORTH,
                            this.getComponentType()
                        );
                        break;
                    case EAST:
                        StructureVillagePieces.func_176069_e(
                            (StructureVillagePieces.Start)par0,
                            par1,
                            par2,
                            this.boundingBox.maxX - 2,
                            this.boundingBox.minY,
                            this.boundingBox.minZ - 1,
                            EnumFacing.NORTH,
                            this.getComponentType()
                        );
                }
            }

            if (var4 && par2.nextInt(3) > 0 && this.coordBaseMode != null) {
                switch (this.coordBaseMode) {
                    case NORTH:
                        StructureVillagePieces.func_176069_e(
                            (StructureVillagePieces.Start)par0,
                            par1,
                            par2,
                            this.boundingBox.maxX + 1,
                            this.boundingBox.minY,
                            this.boundingBox.minZ,
                            EnumFacing.EAST,
                            this.getComponentType()
                        );
                        break;
                    case SOUTH:
                        StructureVillagePieces.func_176069_e(
                            (StructureVillagePieces.Start)par0,
                            par1,
                            par2,
                            this.boundingBox.maxX + 1,
                            this.boundingBox.minY,
                            this.boundingBox.maxZ - 2,
                            EnumFacing.EAST,
                            this.getComponentType()
                        );
                        break;
                    case WEST:
                        StructureVillagePieces.func_176069_e(
                            (StructureVillagePieces.Start)par0,
                            par1,
                            par2,
                            this.boundingBox.minX,
                            this.boundingBox.minY,
                            this.boundingBox.maxZ + 1,
                            EnumFacing.SOUTH,
                            this.getComponentType()
                        );
                        break;
                    case EAST:
                        StructureVillagePieces.func_176069_e(
                            (StructureVillagePieces.Start)par0,
                            par1,
                            par2,
                            this.boundingBox.maxX - 2,
                            this.boundingBox.minY,
                            this.boundingBox.maxZ + 1,
                            EnumFacing.SOUTH,
                            this.getComponentType()
                        );
                }
            }
        }

        public static StructureBoundingBox func_175848_a(
            StructureVillagePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6
        ) {
            for (int var7 = 7 * MathHelper.getRandomIntegerInRange(par2, 3, 5); var7 >= 7; var7 -= 7) {
                StructureBoundingBox var8 = StructureBoundingBox.getComponentToAddBoundingBox(
                    par3, par4, par5, 0, 0, 0, 3, 3, var7, par6
                );
                if (StructureComponent.findIntersecting(par1, var8) == null) {
                    return var8;
                }
            }

            return null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            IBlockState var4 = this.func_175847_a(Blocks.gravel.getDefaultState());
            IBlockState var5 = this.func_175847_a(Blocks.cobblestone.getDefaultState());

            for (int var6 = this.boundingBox.minX; var6 <= this.boundingBox.maxX; var6++) {
                for (int var7 = this.boundingBox.minZ; var7 <= this.boundingBox.maxZ; var7++) {
                    BlockPos var8 = new BlockPos(var6, 64, var7);
                    if (par2.isVecInside(var8)) {
                        var8 = par0.getTopSolidOrLiquidBlock(var8).down();
                        par0.setBlockState(var8, var4, 2);
                        par0.setBlockState(var8.down(), var5, 2);
                    }
                }
            }

            return true;
        }
    }

    public static class PieceWeight {
        public Class<? extends StructureVillagePieces.Village> villagePieceClass;
        public final int villagePieceWeight;
        public int villagePiecesSpawned;
        public int villagePiecesLimit;

        public PieceWeight(Class<? extends StructureVillagePieces.Village> par0, int par1, int par2) {
            this.villagePieceClass = par0;
            this.villagePieceWeight = par1;
            this.villagePiecesLimit = par2;
        }

        public boolean canSpawnMoreVillagePiecesOfType(int par0) {
            return this.villagePiecesLimit == 0 || this.villagePiecesSpawned < this.villagePiecesLimit;
        }

        public boolean canSpawnMoreVillagePieces() {
            return this.villagePiecesLimit == 0 || this.villagePiecesSpawned < this.villagePiecesLimit;
        }
    }

    public abstract static class Road extends StructureVillagePieces.Village {
        public Road() {
        }

        protected Road(StructureVillagePieces.Start par0, int par1) {
            super(par0, par1);
        }
    }

    public static class Start extends StructureVillagePieces.Well {
        public WorldChunkManager worldChunkMngr;
        public boolean inDesert;
        public int terrainType;
        public StructureVillagePieces.PieceWeight structVillagePieceWeight;
        public List<StructureVillagePieces.PieceWeight> structureVillageWeightedPieceList;
        public List<StructureComponent> field_74932_i = Lists.newArrayList();
        public List<StructureComponent> field_74930_j = Lists.newArrayList();

        public Start() {
        }

        public Start(
            WorldChunkManager par0,
            int par1,
            Random par2,
            int par3,
            int par4,
            List<StructureVillagePieces.PieceWeight> par5,
            int par6
        ) {
            super((StructureVillagePieces.Start)null, 0, par2, par3, par4);
            this.worldChunkMngr = par0;
            this.structureVillageWeightedPieceList = par5;
            this.terrainType = par6;
            BiomeGenBase var8 = par0.getBiomeGenerator(new BlockPos(par3, 0, par4), BiomeGenBase.field_180279_ad);
            this.inDesert = var8 == BiomeGenBase.desert || var8 == BiomeGenBase.desertHills;
            this.func_175846_a(this.inDesert);
        }

        public WorldChunkManager getWorldChunkManager() {
            return this.worldChunkMngr;
        }
    }

    public static class Torch extends StructureVillagePieces.Village {
        public Torch() {
        }

        public Torch(
            StructureVillagePieces.Start par0, int par1, Random par2, StructureBoundingBox par3, EnumFacing par4
        ) {
            super(par0, par1);
            this.coordBaseMode = par4;
            this.boundingBox = par3;
        }

        public static StructureBoundingBox func_175856_a(
            StructureVillagePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par3, par4, par5, 0, 0, 0, 3, 4, 2, par6
            );
            return StructureComponent.findIntersecting(par1, var7) != null ? null : var7;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_143015_k < 0) {
                this.field_143015_k = this.getAverageGroundLevel(par0, par2);
                if (this.field_143015_k < 0) {
                    return true;
                }

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 4 - 1, 0);
            }

            this.fillWithBlocks(
                par0, par2, 0, 0, 0, 2, 3, 1, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 1, 0, 0, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 1, 1, 0, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 1, 2, 0, par2);
            this.setBlockState(par0, Blocks.wool.getStateFromMeta(EnumDyeColor.WHITE.getDyeDamage()), 1, 3, 0, par2);
            boolean var4 = this.coordBaseMode == EnumFacing.EAST || this.coordBaseMode == EnumFacing.NORTH;
            this.setBlockState(
                par0,
                Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode.rotateY()),
                var4 ? 2 : 0,
                3,
                0,
                par2
            );
            this.setBlockState(
                par0, Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode), 1, 3, 1, par2
            );
            this.setBlockState(
                par0,
                Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode.rotateYCCW()),
                var4 ? 0 : 2,
                3,
                0,
                par2
            );
            this.setBlockState(
                par0,
                Blocks.torch.getDefaultState().withProperty(BlockTorch.FACING, this.coordBaseMode.getOpposite()),
                1,
                3,
                -1,
                par2
            );
            return true;
        }
    }

    abstract static class Village extends StructureComponent {
        protected int field_143015_k = -1;
        private int villagersSpawned;
        private boolean isDesertVillage;

        public Village() {
        }

        protected Village(StructureVillagePieces.Start par0, int par1) {
            super(par1);
            if (par0 != null) {
                this.isDesertVillage = par0.inDesert;
            }
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            par0.setInteger("HPos", this.field_143015_k);
            par0.setInteger("VCount", this.villagersSpawned);
            par0.setBoolean("Desert", this.isDesertVillage);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            this.field_143015_k = par0.getInteger("HPos");
            this.villagersSpawned = par0.getInteger("VCount");
            this.isDesertVillage = par0.getBoolean("Desert");
        }

        protected StructureComponent getNextComponentNN(
            StructureVillagePieces.Start par0, List<StructureComponent> par1, Random par2, int par3, int par4
        ) {
            if (this.coordBaseMode != null) {
                switch (this.coordBaseMode) {
                    case NORTH:
                        return StructureVillagePieces.func_176066_d(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX - 1,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ + par4,
                            EnumFacing.WEST,
                            this.getComponentType()
                        );
                    case SOUTH:
                        return StructureVillagePieces.func_176066_d(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX - 1,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ + par4,
                            EnumFacing.WEST,
                            this.getComponentType()
                        );
                    case WEST:
                        return StructureVillagePieces.func_176066_d(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX + par4,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ - 1,
                            EnumFacing.NORTH,
                            this.getComponentType()
                        );
                    case EAST:
                        return StructureVillagePieces.func_176066_d(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX + par4,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ - 1,
                            EnumFacing.NORTH,
                            this.getComponentType()
                        );
                }
            }

            return null;
        }

        protected StructureComponent getNextComponentPP(
            StructureVillagePieces.Start par0, List<StructureComponent> par1, Random par2, int par3, int par4
        ) {
            if (this.coordBaseMode != null) {
                switch (this.coordBaseMode) {
                    case NORTH:
                        return StructureVillagePieces.func_176066_d(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.maxX + 1,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ + par4,
                            EnumFacing.EAST,
                            this.getComponentType()
                        );
                    case SOUTH:
                        return StructureVillagePieces.func_176066_d(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.maxX + 1,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ + par4,
                            EnumFacing.EAST,
                            this.getComponentType()
                        );
                    case WEST:
                        return StructureVillagePieces.func_176066_d(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX + par4,
                            this.boundingBox.minY + par3,
                            this.boundingBox.maxZ + 1,
                            EnumFacing.SOUTH,
                            this.getComponentType()
                        );
                    case EAST:
                        return StructureVillagePieces.func_176066_d(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX + par4,
                            this.boundingBox.minY + par3,
                            this.boundingBox.maxZ + 1,
                            EnumFacing.SOUTH,
                            this.getComponentType()
                        );
                }
            }

            return null;
        }

        protected int getAverageGroundLevel(World par0, StructureBoundingBox par1) {
            int var3 = 0;
            int var4 = 0;
            BlockPos.MutableBlockPos var5 = new BlockPos.MutableBlockPos();

            for (int var6 = this.boundingBox.minZ; var6 <= this.boundingBox.maxZ; var6++) {
                for (int var7 = this.boundingBox.minX; var7 <= this.boundingBox.maxX; var7++) {
                    var5.set(var7, 64, var6);
                    if (par1.isVecInside(var5)) {
                        var3 += Math.max(
                            par0.getTopSolidOrLiquidBlock(var5).getY(), par0.provider.getAverageGroundLevel()
                        );
                        var4++;
                    }
                }
            }

            return var4 == 0 ? -1 : var3 / var4;
        }

        protected static boolean canVillageGoDeeper(StructureBoundingBox par0) {
            return par0 != null && par0.minY > 10;
        }

        protected void spawnVillagers(World par0, StructureBoundingBox par1, int par2, int par3, int par4, int par5) {
            if (this.villagersSpawned < par5) {
                for (int var7 = this.villagersSpawned; var7 < par5; var7++) {
                    int var8 = this.getXWithOffset(par2 + var7, par4);
                    int var9 = this.getYWithOffset(par3);
                    int var10 = this.getZWithOffset(par2 + var7, par4);
                    if (!par1.isVecInside(new BlockPos(var8, var9, var10))) {
                        break;
                    }

                    this.villagersSpawned++;
                    EntityVillager var11 = new EntityVillager(par0);
                    var11.setLocationAndAngles(var8 + 0.5, var9, var10 + 0.5, 0.0F, 0.0F);
                    var11.onInitialSpawn(par0.getDifficultyForLocation(new BlockPos(var11)), (IEntityLivingData)null);
                    var11.setProfession(this.func_180779_c(var7, var11.getProfession()));
                    par0.spawnEntityInWorld(var11);
                }
            }
        }

        protected int func_180779_c(int par0, int par1) {
            return par1;
        }

        protected IBlockState func_175847_a(IBlockState par0) {
            if (this.isDesertVillage) {
                if (par0.getBlock() == Blocks.log || par0.getBlock() == Blocks.log2) {
                    return Blocks.sandstone.getDefaultState();
                }

                if (par0.getBlock() == Blocks.cobblestone) {
                    return Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.DEFAULT.getMetadata());
                }

                if (par0.getBlock() == Blocks.planks) {
                    return Blocks.sandstone.getStateFromMeta(BlockSandStone.EnumType.SMOOTH.getMetadata());
                }

                if (par0.getBlock() == Blocks.oak_stairs) {
                    return Blocks.sandstone_stairs
                        .getDefaultState()
                        .withProperty(BlockStairs.FACING, par0.getValue(BlockStairs.FACING));
                }

                if (par0.getBlock() == Blocks.stone_stairs) {
                    return Blocks.sandstone_stairs
                        .getDefaultState()
                        .withProperty(BlockStairs.FACING, par0.getValue(BlockStairs.FACING));
                }

                if (par0.getBlock() == Blocks.gravel) {
                    return Blocks.sandstone.getDefaultState();
                }
            }

            return par0;
        }

        @Override
        protected void setBlockState(
            World par0, IBlockState par1, int par2, int par3, int par4, StructureBoundingBox par5
        ) {
            IBlockState var7 = this.func_175847_a(par1);
            super.setBlockState(par0, var7, par2, par3, par4, par5);
        }

        @Override
        protected void fillWithBlocks(
            World par0,
            StructureBoundingBox par1,
            int par2,
            int par3,
            int par4,
            int par5,
            int par6,
            int par7,
            IBlockState par8,
            IBlockState par9,
            boolean par10
        ) {
            IBlockState var12 = this.func_175847_a(par8);
            IBlockState var13 = this.func_175847_a(par9);
            super.fillWithBlocks(par0, par1, par2, par3, par4, par5, par6, par7, var12, var13, par10);
        }

        @Override
        protected void replaceAirAndLiquidDownwards(
            World par0, IBlockState par1, int par2, int par3, int par4, StructureBoundingBox par5
        ) {
            IBlockState var7 = this.func_175847_a(par1);
            super.replaceAirAndLiquidDownwards(par0, var7, par2, par3, par4, par5);
        }

        protected void func_175846_a(boolean par0) {
            this.isDesertVillage = par0;
        }
    }

    public static class Well extends StructureVillagePieces.Village {
        public Well() {
        }

        public Well(StructureVillagePieces.Start par0, int par1, Random par2, int par3, int par4) {
            super(par0, par1);
            this.coordBaseMode = EnumFacing.Plane.HORIZONTAL.random(par2);
            switch (this.coordBaseMode) {
                case NORTH:
                case SOUTH:
                    this.boundingBox = new StructureBoundingBox(par3, 64, par4, par3 + 6 - 1, 78, par4 + 6 - 1);
                    break;
                default:
                    this.boundingBox = new StructureBoundingBox(par3, 64, par4, par3 + 6 - 1, 78, par4 + 6 - 1);
            }
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            StructureVillagePieces.func_176069_e(
                (StructureVillagePieces.Start)par0,
                par1,
                par2,
                this.boundingBox.minX - 1,
                this.boundingBox.maxY - 4,
                this.boundingBox.minZ + 1,
                EnumFacing.WEST,
                this.getComponentType()
            );
            StructureVillagePieces.func_176069_e(
                (StructureVillagePieces.Start)par0,
                par1,
                par2,
                this.boundingBox.maxX + 1,
                this.boundingBox.maxY - 4,
                this.boundingBox.minZ + 1,
                EnumFacing.EAST,
                this.getComponentType()
            );
            StructureVillagePieces.func_176069_e(
                (StructureVillagePieces.Start)par0,
                par1,
                par2,
                this.boundingBox.minX + 1,
                this.boundingBox.maxY - 4,
                this.boundingBox.minZ - 1,
                EnumFacing.NORTH,
                this.getComponentType()
            );
            StructureVillagePieces.func_176069_e(
                (StructureVillagePieces.Start)par0,
                par1,
                par2,
                this.boundingBox.minX + 1,
                this.boundingBox.maxY - 4,
                this.boundingBox.maxZ + 1,
                EnumFacing.SOUTH,
                this.getComponentType()
            );
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_143015_k < 0) {
                this.field_143015_k = this.getAverageGroundLevel(par0, par2);
                if (this.field_143015_k < 0) {
                    return true;
                }

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 3, 0);
            }

            this.fillWithBlocks(
                par0,
                par2,
                1,
                0,
                1,
                4,
                12,
                4,
                Blocks.cobblestone.getDefaultState(),
                Blocks.flowing_water.getDefaultState(),
                false
            );
            this.setBlockState(par0, Blocks.air.getDefaultState(), 2, 12, 2, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 3, 12, 2, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 2, 12, 3, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 3, 12, 3, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 1, 13, 1, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 1, 14, 1, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 4, 13, 1, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 4, 14, 1, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 1, 13, 4, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 1, 14, 4, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 4, 13, 4, par2);
            this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), 4, 14, 4, par2);
            this.fillWithBlocks(
                par0,
                par2,
                1,
                15,
                1,
                4,
                15,
                4,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );

            for (int var4 = 0; var4 <= 5; var4++) {
                for (int var5 = 0; var5 <= 5; var5++) {
                    if (var5 == 0 || var5 == 5 || var4 == 0 || var4 == 5) {
                        this.setBlockState(par0, Blocks.gravel.getDefaultState(), var5, 11, var4, par2);
                        this.clearCurrentPositionBlocksUpwards(par0, var5, 12, var4, par2);
                    }
                }
            }

            return true;
        }
    }

    public static class WoodHut extends StructureVillagePieces.Village {
        private boolean isTallHouse;
        private int tablePosition;

        public WoodHut() {
        }

        public WoodHut(
            StructureVillagePieces.Start par0, int par1, Random par2, StructureBoundingBox par3, EnumFacing par4
        ) {
            super(par0, par1);
            this.coordBaseMode = par4;
            this.boundingBox = par3;
            this.isTallHouse = par2.nextBoolean();
            this.tablePosition = par2.nextInt(3);
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setInteger("T", this.tablePosition);
            par0.setBoolean("C", this.isTallHouse);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.tablePosition = par0.getInteger("T");
            this.isTallHouse = par0.getBoolean("C");
        }

        public static StructureVillagePieces.WoodHut func_175853_a(
            StructureVillagePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6,
            int par7
        ) {
            StructureBoundingBox var8 = StructureBoundingBox.getComponentToAddBoundingBox(
                par3, par4, par5, 0, 0, 0, 4, 6, 5, par6
            );
            return canVillageGoDeeper(var8) && StructureComponent.findIntersecting(par1, var8) == null
                ? new StructureVillagePieces.WoodHut(par0, par7, par2, var8, par6)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_143015_k < 0) {
                this.field_143015_k = this.getAverageGroundLevel(par0, par2);
                if (this.field_143015_k < 0) {
                    return true;
                }

                this.boundingBox.offset(0, this.field_143015_k - this.boundingBox.maxY + 6 - 1, 0);
            }

            this.fillWithBlocks(
                par0, par2, 1, 1, 1, 3, 5, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                3,
                0,
                4,
                Blocks.cobblestone.getDefaultState(),
                Blocks.cobblestone.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 1, 0, 1, 2, 0, 3, Blocks.dirt.getDefaultState(), Blocks.dirt.getDefaultState(), false
            );
            if (this.isTallHouse) {
                this.fillWithBlocks(
                    par0, par2, 1, 4, 1, 2, 4, 3, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
                );
            } else {
                this.fillWithBlocks(
                    par0, par2, 1, 5, 1, 2, 5, 3, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
                );
            }

            this.setBlockState(par0, Blocks.log.getDefaultState(), 1, 4, 0, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 2, 4, 0, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 1, 4, 4, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 2, 4, 4, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 0, 4, 1, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 0, 4, 2, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 0, 4, 3, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 3, 4, 1, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 3, 4, 2, par2);
            this.setBlockState(par0, Blocks.log.getDefaultState(), 3, 4, 3, par2);
            this.fillWithBlocks(
                par0, par2, 0, 1, 0, 0, 3, 0, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 3, 1, 0, 3, 3, 0, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 1, 4, 0, 3, 4, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 3, 1, 4, 3, 3, 4, Blocks.log.getDefaultState(), Blocks.log.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 1, 1, 0, 3, 3, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 3, 1, 1, 3, 3, 3, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 1, 0, 2, 3, 0, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 1, 1, 4, 2, 3, 4, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 0, 2, 2, par2);
            this.setBlockState(par0, Blocks.glass_pane.getDefaultState(), 3, 2, 2, par2);
            if (this.tablePosition > 0) {
                this.setBlockState(par0, Blocks.oak_fence.getDefaultState(), this.tablePosition, 1, 3, par2);
                this.setBlockState(par0, Blocks.wooden_pressure_plate.getDefaultState(), this.tablePosition, 2, 3, par2);
            }

            this.setBlockState(par0, Blocks.air.getDefaultState(), 1, 1, 0, par2);
            this.setBlockState(par0, Blocks.air.getDefaultState(), 1, 2, 0, par2);
            this.placeDoorCurrentPosition(
                par0, par2, par1, 1, 1, 0, EnumFacing.getHorizontal(this.getMetadataWithOffset(Blocks.oak_door, 1))
            );
            if (this.getBlockStateFromPos(par0, 1, 0, -1, par2).getBlock().getMaterial() == Material.air
                && this.getBlockStateFromPos(par0, 1, -1, -1, par2).getBlock().getMaterial() != Material.air) {
                this.setBlockState(
                    par0,
                    Blocks.stone_stairs.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_stairs, 3)),
                    1,
                    0,
                    -1,
                    par2
                );
            }

            for (int var4 = 0; var4 < 5; var4++) {
                for (int var5 = 0; var5 < 4; var5++) {
                    this.clearCurrentPositionBlocksUpwards(par0, var5, 6, var4, par2);
                    this.replaceAirAndLiquidDownwards(par0, Blocks.cobblestone.getDefaultState(), var5, -1, var4, par2);
                }
            }

            this.spawnVillagers(par0, par2, 1, 1, 2, 1);
            return true;
        }
    }
}
