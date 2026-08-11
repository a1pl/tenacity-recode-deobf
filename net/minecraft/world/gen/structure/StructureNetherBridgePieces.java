package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;

public class StructureNetherBridgePieces {
    private static final StructureNetherBridgePieces.PieceWeight[] primaryComponents = new StructureNetherBridgePieces.PieceWeight[]{
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Straight.class, 30, 0, true),
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Crossing3.class, 10, 4),
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Crossing.class, 10, 4),
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Stairs.class, 10, 3),
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Throne.class, 5, 2),
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Entrance.class, 5, 1)
    };
    private static final StructureNetherBridgePieces.PieceWeight[] secondaryComponents = new StructureNetherBridgePieces.PieceWeight[]{
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Corridor5.class, 25, 0, true),
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Crossing2.class, 15, 5),
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Corridor2.class, 5, 10),
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Corridor.class, 5, 10),
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Corridor3.class, 10, 3, true),
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.Corridor4.class, 7, 2),
        new StructureNetherBridgePieces.PieceWeight(StructureNetherBridgePieces.NetherStalkRoom.class, 5, 2)
    };

    public static void registerNetherFortressPieces() {
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Crossing3.class, "NeBCr");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.End.class, "NeBEF");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Straight.class, "NeBS");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Corridor3.class, "NeCCS");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Corridor4.class, "NeCTB");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Entrance.class, "NeCE");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Crossing2.class, "NeSCSC");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Corridor.class, "NeSCLT");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Corridor5.class, "NeSC");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Corridor2.class, "NeSCRT");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.NetherStalkRoom.class, "NeCSR");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Throne.class, "NeMT");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Crossing.class, "NeRC");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Stairs.class, "NeSR");
        MapGenStructureIO.registerStructureComponent(StructureNetherBridgePieces.Start.class, "NeStart");
    }

    private static StructureNetherBridgePieces.Piece func_175887_b(
        StructureNetherBridgePieces.PieceWeight par0,
        List<StructureComponent> par1,
        Random par2,
        int par3,
        int par4,
        int par5,
        EnumFacing par6,
        int par7
    ) {
        Class var8 = par0.weightClass;
        StructureNetherBridgePieces.Piece var9 = null;
        if (var8 == StructureNetherBridgePieces.Straight.class) {
            var9 = StructureNetherBridgePieces.Straight.func_175882_a(par1, par2, par3, par4, par5, par6, par7);
        } else if (var8 == StructureNetherBridgePieces.Crossing3.class) {
            var9 = StructureNetherBridgePieces.Crossing3.func_175885_a(par1, par2, par3, par4, par5, par6, par7);
        } else if (var8 == StructureNetherBridgePieces.Crossing.class) {
            var9 = StructureNetherBridgePieces.Crossing.func_175873_a(par1, par2, par3, par4, par5, par6, par7);
        } else if (var8 == StructureNetherBridgePieces.Stairs.class) {
            var9 = StructureNetherBridgePieces.Stairs.func_175872_a(par1, par2, par3, par4, par5, par7, par6);
        } else if (var8 == StructureNetherBridgePieces.Throne.class) {
            var9 = StructureNetherBridgePieces.Throne.func_175874_a(par1, par2, par3, par4, par5, par7, par6);
        } else if (var8 == StructureNetherBridgePieces.Entrance.class) {
            var9 = StructureNetherBridgePieces.Entrance.func_175881_a(par1, par2, par3, par4, par5, par6, par7);
        } else if (var8 == StructureNetherBridgePieces.Corridor5.class) {
            var9 = StructureNetherBridgePieces.Corridor5.func_175877_a(par1, par2, par3, par4, par5, par6, par7);
        } else if (var8 == StructureNetherBridgePieces.Corridor2.class) {
            var9 = StructureNetherBridgePieces.Corridor2.func_175876_a(par1, par2, par3, par4, par5, par6, par7);
        } else if (var8 == StructureNetherBridgePieces.Corridor.class) {
            var9 = StructureNetherBridgePieces.Corridor.func_175879_a(par1, par2, par3, par4, par5, par6, par7);
        } else if (var8 == StructureNetherBridgePieces.Corridor3.class) {
            var9 = StructureNetherBridgePieces.Corridor3.func_175883_a(par1, par2, par3, par4, par5, par6, par7);
        } else if (var8 == StructureNetherBridgePieces.Corridor4.class) {
            var9 = StructureNetherBridgePieces.Corridor4.func_175880_a(par1, par2, par3, par4, par5, par6, par7);
        } else if (var8 == StructureNetherBridgePieces.Crossing2.class) {
            var9 = StructureNetherBridgePieces.Crossing2.func_175878_a(par1, par2, par3, par4, par5, par6, par7);
        } else if (var8 == StructureNetherBridgePieces.NetherStalkRoom.class) {
            var9 = StructureNetherBridgePieces.NetherStalkRoom.func_175875_a(par1, par2, par3, par4, par5, par6, par7);
        }

        return var9;
    }

    public static class Corridor extends StructureNetherBridgePieces.Piece {
        private boolean field_111021_b;

        public Corridor() {
        }

        public Corridor(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
            this.field_111021_b = par1.nextInt(3) == 0;
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.field_111021_b = par0.getBoolean("Chest");
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setBoolean("Chest", this.field_111021_b);
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            this.getNextComponentX((StructureNetherBridgePieces.Start)par0, par1, par2, 0, 1, true);
        }

        public static StructureNetherBridgePieces.Corridor func_175879_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -1, 0, 0, 5, 7, 5, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Corridor(par6, par1, var7, par5)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                4,
                1,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 2, 0, 4, 5, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                2,
                0,
                4,
                5,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                3,
                1,
                4,
                4,
                1,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                3,
                3,
                4,
                4,
                3,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                0,
                0,
                5,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                4,
                3,
                5,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                3,
                4,
                1,
                4,
                4,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                3,
                3,
                4,
                3,
                4,
                4,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            if (this.field_111021_b
                && par2.isVecInside(
                    new BlockPos(this.getXWithOffset(3, 3), this.getYWithOffset(2), this.getZWithOffset(3, 3))
                )) {
                this.field_111021_b = false;
                this.generateChestContents(par0, par2, par1, 3, 2, 3, field_111019_a, 2 + par1.nextInt(4));
            }

            this.fillWithBlocks(
                par0,
                par2,
                0,
                6,
                0,
                4,
                6,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );

            for (int var4 = 0; var4 <= 4; var4++) {
                for (int var5 = 0; var5 <= 4; var5++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var4, -1, var5, par2);
                }
            }

            return true;
        }
    }

    public static class Corridor2 extends StructureNetherBridgePieces.Piece {
        private boolean field_111020_b;

        public Corridor2() {
        }

        public Corridor2(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
            this.field_111020_b = par1.nextInt(3) == 0;
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.field_111020_b = par0.getBoolean("Chest");
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setBoolean("Chest", this.field_111020_b);
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            this.getNextComponentZ((StructureNetherBridgePieces.Start)par0, par1, par2, 0, 1, true);
        }

        public static StructureNetherBridgePieces.Corridor2 func_175876_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -1, 0, 0, 5, 7, 5, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Corridor2(par6, par1, var7, par5)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                4,
                1,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 2, 0, 4, 5, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                0,
                0,
                5,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                1,
                0,
                4,
                1,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                3,
                0,
                4,
                3,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                2,
                0,
                4,
                5,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                2,
                4,
                4,
                5,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                3,
                4,
                1,
                4,
                4,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                3,
                3,
                4,
                3,
                4,
                4,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            if (this.field_111020_b
                && par2.isVecInside(
                    new BlockPos(this.getXWithOffset(1, 3), this.getYWithOffset(2), this.getZWithOffset(1, 3))
                )) {
                this.field_111020_b = false;
                this.generateChestContents(par0, par2, par1, 1, 2, 3, field_111019_a, 2 + par1.nextInt(4));
            }

            this.fillWithBlocks(
                par0,
                par2,
                0,
                6,
                0,
                4,
                6,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );

            for (int var4 = 0; var4 <= 4; var4++) {
                for (int var5 = 0; var5 <= 4; var5++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var4, -1, var5, par2);
                }
            }

            return true;
        }
    }

    public static class Corridor3 extends StructureNetherBridgePieces.Piece {
        public Corridor3() {
        }

        public Corridor3(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            this.getNextComponentNormal((StructureNetherBridgePieces.Start)par0, par1, par2, 1, 0, true);
        }

        public static StructureNetherBridgePieces.Corridor3 func_175883_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -1, -7, 0, 5, 14, 10, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Corridor3(par6, par1, var7, par5)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            int var4 = this.getMetadataWithOffset(Blocks.nether_brick_stairs, 2);

            for (int var5 = 0; var5 <= 9; var5++) {
                int var6 = Math.max(1, 7 - var5);
                int var7 = Math.min(Math.max(var6 + 5, 14 - var5), 13);
                int var8 = var5;
                this.fillWithBlocks(
                    par0,
                    par2,
                    0,
                    0,
                    var5,
                    4,
                    var6,
                    var5,
                    Blocks.nether_brick.getDefaultState(),
                    Blocks.nether_brick.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    1,
                    var6 + 1,
                    var5,
                    3,
                    var7 - 1,
                    var5,
                    Blocks.air.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
                if (var5 <= 6) {
                    this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var4), 1, var6 + 1, var5, par2);
                    this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var4), 2, var6 + 1, var5, par2);
                    this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var4), 3, var6 + 1, var5, par2);
                }

                this.fillWithBlocks(
                    par0,
                    par2,
                    0,
                    var7,
                    var5,
                    4,
                    var7,
                    var5,
                    Blocks.nether_brick.getDefaultState(),
                    Blocks.nether_brick.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    0,
                    var6 + 1,
                    var5,
                    0,
                    var7 - 1,
                    var5,
                    Blocks.nether_brick.getDefaultState(),
                    Blocks.nether_brick.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    4,
                    var6 + 1,
                    var5,
                    4,
                    var7 - 1,
                    var5,
                    Blocks.nether_brick.getDefaultState(),
                    Blocks.nether_brick.getDefaultState(),
                    false
                );
                if ((var5 & 1) == 0) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        0,
                        var6 + 2,
                        var5,
                        0,
                        var6 + 3,
                        var5,
                        Blocks.nether_brick_fence.getDefaultState(),
                        Blocks.nether_brick_fence.getDefaultState(),
                        false
                    );
                    this.fillWithBlocks(
                        par0,
                        par2,
                        4,
                        var6 + 2,
                        var5,
                        4,
                        var6 + 3,
                        var5,
                        Blocks.nether_brick_fence.getDefaultState(),
                        Blocks.nether_brick_fence.getDefaultState(),
                        false
                    );
                }

                for (int var9 = 0; var9 <= 4; var9++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var9, -1, var8, par2);
                }
            }

            return true;
        }
    }

    public static class Corridor4 extends StructureNetherBridgePieces.Piece {
        public Corridor4() {
        }

        public Corridor4(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            byte var4 = 1;
            if (this.coordBaseMode == EnumFacing.WEST || this.coordBaseMode == EnumFacing.NORTH) {
                var4 = 5;
            }

            this.getNextComponentX((StructureNetherBridgePieces.Start)par0, par1, par2, 0, var4, par2.nextInt(8) > 0);
            this.getNextComponentZ((StructureNetherBridgePieces.Start)par0, par1, par2, 0, var4, par2.nextInt(8) > 0);
        }

        public static StructureNetherBridgePieces.Corridor4 func_175880_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -3, 0, 0, 9, 7, 9, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Corridor4(par6, par1, var7, par5)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                8,
                1,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 2, 0, 8, 5, 8, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                6,
                0,
                8,
                6,
                5,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                0,
                2,
                5,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                2,
                0,
                8,
                5,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                3,
                0,
                1,
                4,
                0,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                7,
                3,
                0,
                7,
                4,
                0,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                4,
                8,
                2,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 1, 1, 4, 2, 2, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 6, 1, 4, 7, 2, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                8,
                8,
                3,
                8,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                6,
                0,
                3,
                7,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                3,
                6,
                8,
                3,
                7,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                4,
                0,
                5,
                5,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                3,
                4,
                8,
                5,
                5,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                3,
                5,
                2,
                5,
                5,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                3,
                5,
                7,
                5,
                5,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                4,
                5,
                1,
                5,
                5,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                7,
                4,
                5,
                7,
                5,
                5,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );

            for (int var4 = 0; var4 <= 5; var4++) {
                for (int var5 = 0; var5 <= 8; var5++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var5, -1, var4, par2);
                }
            }

            return true;
        }
    }

    public static class Corridor5 extends StructureNetherBridgePieces.Piece {
        public Corridor5() {
        }

        public Corridor5(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            this.getNextComponentNormal((StructureNetherBridgePieces.Start)par0, par1, par2, 1, 0, true);
        }

        public static StructureNetherBridgePieces.Corridor5 func_175877_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -1, 0, 0, 5, 7, 5, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Corridor5(par6, par1, var7, par5)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                4,
                1,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 2, 0, 4, 5, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                0,
                0,
                5,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                2,
                0,
                4,
                5,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                1,
                0,
                4,
                1,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                3,
                0,
                4,
                3,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                3,
                1,
                4,
                4,
                1,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                3,
                3,
                4,
                4,
                3,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                6,
                0,
                4,
                6,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );

            for (int var4 = 0; var4 <= 4; var4++) {
                for (int var5 = 0; var5 <= 4; var5++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var4, -1, var5, par2);
                }
            }

            return true;
        }
    }

    public static class Crossing extends StructureNetherBridgePieces.Piece {
        public Crossing() {
        }

        public Crossing(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            this.getNextComponentNormal((StructureNetherBridgePieces.Start)par0, par1, par2, 2, 0, false);
            this.getNextComponentX((StructureNetherBridgePieces.Start)par0, par1, par2, 0, 2, false);
            this.getNextComponentZ((StructureNetherBridgePieces.Start)par0, par1, par2, 0, 2, false);
        }

        public static StructureNetherBridgePieces.Crossing func_175873_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -2, 0, 0, 7, 9, 7, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Crossing(par6, par1, var7, par5)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                6,
                1,
                6,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 2, 0, 6, 7, 6, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                0,
                1,
                6,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                6,
                1,
                6,
                6,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                2,
                0,
                6,
                6,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                2,
                6,
                6,
                6,
                6,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                0,
                0,
                6,
                1,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                5,
                0,
                6,
                6,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                2,
                0,
                6,
                6,
                1,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                2,
                5,
                6,
                6,
                6,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                6,
                0,
                4,
                6,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                5,
                0,
                4,
                5,
                0,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                6,
                6,
                4,
                6,
                6,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                5,
                6,
                4,
                5,
                6,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                6,
                2,
                0,
                6,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                5,
                2,
                0,
                5,
                4,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                6,
                2,
                6,
                6,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                5,
                2,
                6,
                5,
                4,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );

            for (int var4 = 0; var4 <= 6; var4++) {
                for (int var5 = 0; var5 <= 6; var5++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var4, -1, var5, par2);
                }
            }

            return true;
        }
    }

    public static class Crossing2 extends StructureNetherBridgePieces.Piece {
        public Crossing2() {
        }

        public Crossing2(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            this.getNextComponentNormal((StructureNetherBridgePieces.Start)par0, par1, par2, 1, 0, true);
            this.getNextComponentX((StructureNetherBridgePieces.Start)par0, par1, par2, 0, 1, true);
            this.getNextComponentZ((StructureNetherBridgePieces.Start)par0, par1, par2, 0, 1, true);
        }

        public static StructureNetherBridgePieces.Crossing2 func_175878_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -1, 0, 0, 5, 7, 5, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Crossing2(par6, par1, var7, par5)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                4,
                1,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 2, 0, 4, 5, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                0,
                0,
                5,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                2,
                0,
                4,
                5,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                4,
                0,
                5,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                2,
                4,
                4,
                5,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                6,
                0,
                4,
                6,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );

            for (int var4 = 0; var4 <= 4; var4++) {
                for (int var5 = 0; var5 <= 4; var5++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var4, -1, var5, par2);
                }
            }

            return true;
        }
    }

    public static class Crossing3 extends StructureNetherBridgePieces.Piece {
        public Crossing3() {
        }

        public Crossing3(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        protected Crossing3(Random par0, int par1, int par2) {
            super(0);
            this.coordBaseMode = EnumFacing.Plane.HORIZONTAL.random(par0);
            switch (this.coordBaseMode) {
                case NORTH:
                case SOUTH:
                    this.boundingBox = new StructureBoundingBox(par1, 64, par2, par1 + 19 - 1, 73, par2 + 19 - 1);
                    break;
                default:
                    this.boundingBox = new StructureBoundingBox(par1, 64, par2, par1 + 19 - 1, 73, par2 + 19 - 1);
            }
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            this.getNextComponentNormal((StructureNetherBridgePieces.Start)par0, par1, par2, 8, 3, false);
            this.getNextComponentX((StructureNetherBridgePieces.Start)par0, par1, par2, 3, 8, false);
            this.getNextComponentZ((StructureNetherBridgePieces.Start)par0, par1, par2, 3, 8, false);
        }

        public static StructureNetherBridgePieces.Crossing3 func_175885_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -8, -3, 0, 19, 10, 19, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Crossing3(par6, par1, var7, par5)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                7,
                3,
                0,
                11,
                4,
                18,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                7,
                18,
                4,
                11,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 8, 5, 0, 10, 7, 18, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 5, 8, 18, 7, 10, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                7,
                5,
                0,
                7,
                5,
                7,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                7,
                5,
                11,
                7,
                5,
                18,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                11,
                5,
                0,
                11,
                5,
                7,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                11,
                5,
                11,
                11,
                5,
                18,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                5,
                7,
                7,
                5,
                7,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                11,
                5,
                7,
                18,
                5,
                7,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                5,
                11,
                7,
                5,
                11,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                11,
                5,
                11,
                18,
                5,
                11,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                7,
                2,
                0,
                11,
                2,
                5,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                7,
                2,
                13,
                11,
                2,
                18,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                7,
                0,
                0,
                11,
                1,
                3,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                7,
                0,
                15,
                11,
                1,
                18,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );

            for (int var4 = 7; var4 <= 11; var4++) {
                for (int var5 = 0; var5 <= 2; var5++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var4, -1, var5, par2);
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.nether_brick.getDefaultState(), var4, -1, 18 - var5, par2
                    );
                }
            }

            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                7,
                5,
                2,
                11,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                13,
                2,
                7,
                18,
                2,
                11,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                7,
                3,
                1,
                11,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                15,
                0,
                7,
                18,
                1,
                11,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );

            for (int var6 = 0; var6 <= 2; var6++) {
                for (int var7 = 7; var7 <= 11; var7++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var6, -1, var7, par2);
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.nether_brick.getDefaultState(), 18 - var6, -1, var7, par2
                    );
                }
            }

            return true;
        }
    }

    public static class End extends StructureNetherBridgePieces.Piece {
        private int fillSeed;

        public End() {
        }

        public End(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
            this.fillSeed = par1.nextInt();
        }

        public static StructureNetherBridgePieces.End func_175884_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -1, -3, 0, 5, 10, 8, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.End(par6, par1, var7, par5)
                : null;
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.fillSeed = par0.getInteger("Seed");
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setInteger("Seed", this.fillSeed);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            Random var4 = new Random(this.fillSeed);

            for (int var5 = 0; var5 <= 4; var5++) {
                for (int var6 = 3; var6 <= 4; var6++) {
                    int var7 = var4.nextInt(8);
                    this.fillWithBlocks(
                        par0,
                        par2,
                        var5,
                        var6,
                        0,
                        var5,
                        var6,
                        var7,
                        Blocks.nether_brick.getDefaultState(),
                        Blocks.nether_brick.getDefaultState(),
                        false
                    );
                }
            }

            int var8 = var4.nextInt(8);
            this.fillWithBlocks(
                par0,
                par2,
                0,
                5,
                0,
                0,
                5,
                var8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            var8 = var4.nextInt(8);
            this.fillWithBlocks(
                par0,
                par2,
                4,
                5,
                0,
                4,
                5,
                var8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );

            for (int var10 = 0; var10 <= 4; var10++) {
                int var12 = var4.nextInt(5);
                this.fillWithBlocks(
                    par0,
                    par2,
                    var10,
                    2,
                    0,
                    var10,
                    2,
                    var12,
                    Blocks.nether_brick.getDefaultState(),
                    Blocks.nether_brick.getDefaultState(),
                    false
                );
            }

            for (int var11 = 0; var11 <= 4; var11++) {
                for (int var13 = 0; var13 <= 1; var13++) {
                    int var14 = var4.nextInt(3);
                    this.fillWithBlocks(
                        par0,
                        par2,
                        var11,
                        var13,
                        0,
                        var11,
                        var13,
                        var14,
                        Blocks.nether_brick.getDefaultState(),
                        Blocks.nether_brick.getDefaultState(),
                        false
                    );
                }
            }

            return true;
        }
    }

    public static class Entrance extends StructureNetherBridgePieces.Piece {
        public Entrance() {
        }

        public Entrance(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            this.getNextComponentNormal((StructureNetherBridgePieces.Start)par0, par1, par2, 5, 3, true);
        }

        public static StructureNetherBridgePieces.Entrance func_175881_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -5, -3, 0, 13, 14, 13, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Entrance(par6, par1, var7, par5)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                0,
                12,
                4,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 5, 0, 12, 13, 12, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                5,
                0,
                1,
                12,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                11,
                5,
                0,
                12,
                12,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                5,
                11,
                4,
                12,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                5,
                11,
                10,
                12,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                9,
                11,
                7,
                12,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                5,
                0,
                4,
                12,
                1,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                5,
                0,
                10,
                12,
                1,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                9,
                0,
                7,
                12,
                1,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                11,
                2,
                10,
                12,
                10,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                8,
                0,
                7,
                8,
                0,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );

            for (byte var4 = 1; var4 <= 11; var4 += 2) {
                this.fillWithBlocks(
                    par0,
                    par2,
                    var4,
                    10,
                    0,
                    var4,
                    11,
                    0,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    var4,
                    10,
                    12,
                    var4,
                    11,
                    12,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    0,
                    10,
                    var4,
                    0,
                    11,
                    var4,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    12,
                    10,
                    var4,
                    12,
                    11,
                    var4,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
                this.setBlockState(par0, Blocks.nether_brick.getDefaultState(), var4, 13, 0, par2);
                this.setBlockState(par0, Blocks.nether_brick.getDefaultState(), var4, 13, 12, par2);
                this.setBlockState(par0, Blocks.nether_brick.getDefaultState(), 0, 13, var4, par2);
                this.setBlockState(par0, Blocks.nether_brick.getDefaultState(), 12, 13, var4, par2);
                this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), var4 + 1, 13, 0, par2);
                this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), var4 + 1, 13, 12, par2);
                this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 0, 13, var4 + 1, par2);
                this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 12, 13, var4 + 1, par2);
            }

            this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 0, 13, 0, par2);
            this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 0, 13, 12, par2);
            this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 0, 13, 0, par2);
            this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 12, 13, 0, par2);

            for (byte var6 = 3; var6 <= 9; var6 += 2) {
                this.fillWithBlocks(
                    par0,
                    par2,
                    1,
                    7,
                    var6,
                    1,
                    8,
                    var6,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    11,
                    7,
                    var6,
                    11,
                    8,
                    var6,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
            }

            this.fillWithBlocks(
                par0,
                par2,
                4,
                2,
                0,
                8,
                2,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                4,
                12,
                2,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                0,
                0,
                8,
                1,
                3,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                0,
                9,
                8,
                1,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                4,
                3,
                1,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                9,
                0,
                4,
                12,
                1,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );

            for (int var7 = 4; var7 <= 8; var7++) {
                for (int var5 = 0; var5 <= 2; var5++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var7, -1, var5, par2);
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.nether_brick.getDefaultState(), var7, -1, 12 - var5, par2
                    );
                }
            }

            for (int var8 = 0; var8 <= 2; var8++) {
                for (int var10 = 4; var10 <= 8; var10++) {
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.nether_brick.getDefaultState(), var8, -1, var10, par2
                    );
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.nether_brick.getDefaultState(), 12 - var8, -1, var10, par2
                    );
                }
            }

            this.fillWithBlocks(
                par0,
                par2,
                5,
                5,
                5,
                7,
                5,
                7,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 6, 1, 6, 6, 4, 6, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.setBlockState(par0, Blocks.nether_brick.getDefaultState(), 6, 0, 6, par2);
            this.setBlockState(par0, Blocks.flowing_lava.getDefaultState(), 6, 5, 6, par2);
            BlockPos var9 = new BlockPos(this.getXWithOffset(6, 6), this.getYWithOffset(5), this.getZWithOffset(6, 6));
            if (par2.isVecInside(var9)) {
                par0.forceBlockUpdateTick(Blocks.flowing_lava, var9, par1);
            }

            return true;
        }
    }

    public static class NetherStalkRoom extends StructureNetherBridgePieces.Piece {
        public NetherStalkRoom() {
        }

        public NetherStalkRoom(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            this.getNextComponentNormal((StructureNetherBridgePieces.Start)par0, par1, par2, 5, 3, true);
            this.getNextComponentNormal((StructureNetherBridgePieces.Start)par0, par1, par2, 5, 11, true);
        }

        public static StructureNetherBridgePieces.NetherStalkRoom func_175875_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -5, -3, 0, 13, 14, 13, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.NetherStalkRoom(par6, par1, var7, par5)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                0,
                12,
                4,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 5, 0, 12, 13, 12, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                5,
                0,
                1,
                12,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                11,
                5,
                0,
                12,
                12,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                5,
                11,
                4,
                12,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                5,
                11,
                10,
                12,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                9,
                11,
                7,
                12,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                5,
                0,
                4,
                12,
                1,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                5,
                0,
                10,
                12,
                1,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                9,
                0,
                7,
                12,
                1,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                11,
                2,
                10,
                12,
                10,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );

            for (byte var4 = 1; var4 <= 11; var4 += 2) {
                this.fillWithBlocks(
                    par0,
                    par2,
                    var4,
                    10,
                    0,
                    var4,
                    11,
                    0,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    var4,
                    10,
                    12,
                    var4,
                    11,
                    12,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    0,
                    10,
                    var4,
                    0,
                    11,
                    var4,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    12,
                    10,
                    var4,
                    12,
                    11,
                    var4,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
                this.setBlockState(par0, Blocks.nether_brick.getDefaultState(), var4, 13, 0, par2);
                this.setBlockState(par0, Blocks.nether_brick.getDefaultState(), var4, 13, 12, par2);
                this.setBlockState(par0, Blocks.nether_brick.getDefaultState(), 0, 13, var4, par2);
                this.setBlockState(par0, Blocks.nether_brick.getDefaultState(), 12, 13, var4, par2);
                this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), var4 + 1, 13, 0, par2);
                this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), var4 + 1, 13, 12, par2);
                this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 0, 13, var4 + 1, par2);
                this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 12, 13, var4 + 1, par2);
            }

            this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 0, 13, 0, par2);
            this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 0, 13, 12, par2);
            this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 0, 13, 0, par2);
            this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 12, 13, 0, par2);

            for (byte var9 = 3; var9 <= 9; var9 += 2) {
                this.fillWithBlocks(
                    par0,
                    par2,
                    1,
                    7,
                    var9,
                    1,
                    8,
                    var9,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    11,
                    7,
                    var9,
                    11,
                    8,
                    var9,
                    Blocks.nether_brick_fence.getDefaultState(),
                    Blocks.nether_brick_fence.getDefaultState(),
                    false
                );
            }

            int var10 = this.getMetadataWithOffset(Blocks.nether_brick_stairs, 3);

            for (int var5 = 0; var5 <= 6; var5++) {
                int var6 = var5 + 4;

                for (int var7 = 5; var7 <= 7; var7++) {
                    this.setBlockState(
                        par0, Blocks.nether_brick_stairs.getStateFromMeta(var10), var7, 5 + var5, var6, par2
                    );
                }

                if (var6 >= 5 && var6 <= 8) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        5,
                        5,
                        var6,
                        7,
                        var5 + 4,
                        var6,
                        Blocks.nether_brick.getDefaultState(),
                        Blocks.nether_brick.getDefaultState(),
                        false
                    );
                } else if (var6 >= 9 && var6 <= 10) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        5,
                        8,
                        var6,
                        7,
                        var5 + 4,
                        var6,
                        Blocks.nether_brick.getDefaultState(),
                        Blocks.nether_brick.getDefaultState(),
                        false
                    );
                }

                if (var5 >= 1) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        5,
                        6 + var5,
                        var6,
                        7,
                        9 + var5,
                        var6,
                        Blocks.air.getDefaultState(),
                        Blocks.air.getDefaultState(),
                        false
                    );
                }
            }

            for (int var11 = 5; var11 <= 7; var11++) {
                this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var10), var11, 12, 11, par2);
            }

            this.fillWithBlocks(
                par0,
                par2,
                5,
                6,
                7,
                5,
                7,
                7,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                7,
                6,
                7,
                7,
                7,
                7,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 5, 13, 12, 7, 13, 12, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                5,
                2,
                3,
                5,
                3,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                5,
                9,
                3,
                5,
                10,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                5,
                4,
                2,
                5,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                9,
                5,
                2,
                10,
                5,
                3,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                9,
                5,
                9,
                10,
                5,
                10,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                10,
                5,
                4,
                10,
                5,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            int var12 = this.getMetadataWithOffset(Blocks.nether_brick_stairs, 0);
            int var13 = this.getMetadataWithOffset(Blocks.nether_brick_stairs, 1);
            this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var13), 4, 5, 2, par2);
            this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var13), 4, 5, 3, par2);
            this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var13), 4, 5, 9, par2);
            this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var13), 4, 5, 10, par2);
            this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var12), 8, 5, 2, par2);
            this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var12), 8, 5, 3, par2);
            this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var12), 8, 5, 9, par2);
            this.setBlockState(par0, Blocks.nether_brick_stairs.getStateFromMeta(var12), 8, 5, 10, par2);
            this.fillWithBlocks(
                par0,
                par2,
                3,
                4,
                4,
                4,
                4,
                8,
                Blocks.soul_sand.getDefaultState(),
                Blocks.soul_sand.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                4,
                4,
                9,
                4,
                8,
                Blocks.soul_sand.getDefaultState(),
                Blocks.soul_sand.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                3,
                5,
                4,
                4,
                5,
                8,
                Blocks.nether_wart.getDefaultState(),
                Blocks.nether_wart.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                8,
                5,
                4,
                9,
                5,
                8,
                Blocks.nether_wart.getDefaultState(),
                Blocks.nether_wart.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                2,
                0,
                8,
                2,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                4,
                12,
                2,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                0,
                0,
                8,
                1,
                3,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                0,
                9,
                8,
                1,
                12,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                4,
                3,
                1,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                9,
                0,
                4,
                12,
                1,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );

            for (int var14 = 4; var14 <= 8; var14++) {
                for (int var8 = 0; var8 <= 2; var8++) {
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.nether_brick.getDefaultState(), var14, -1, var8, par2
                    );
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.nether_brick.getDefaultState(), var14, -1, 12 - var8, par2
                    );
                }
            }

            for (int var15 = 0; var15 <= 2; var15++) {
                for (int var16 = 4; var16 <= 8; var16++) {
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.nether_brick.getDefaultState(), var15, -1, var16, par2
                    );
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.nether_brick.getDefaultState(), 12 - var15, -1, var16, par2
                    );
                }
            }

            return true;
        }
    }

    abstract static class Piece extends StructureComponent {
        protected static final List<WeightedRandomChestContent> field_111019_a = Lists.newArrayList(
            new WeightedRandomChestContent[]{
                new WeightedRandomChestContent(Items.diamond, 0, 1, 3, 5),
                new WeightedRandomChestContent(Items.iron_ingot, 0, 1, 5, 5),
                new WeightedRandomChestContent(Items.gold_ingot, 0, 1, 3, 15),
                new WeightedRandomChestContent(Items.golden_sword, 0, 1, 1, 5),
                new WeightedRandomChestContent(Items.golden_chestplate, 0, 1, 1, 5),
                new WeightedRandomChestContent(Items.flint_and_steel, 0, 1, 1, 5),
                new WeightedRandomChestContent(Items.nether_wart, 0, 3, 7, 5),
                new WeightedRandomChestContent(Items.saddle, 0, 1, 1, 10),
                new WeightedRandomChestContent(Items.golden_horse_armor, 0, 1, 1, 8),
                new WeightedRandomChestContent(Items.iron_horse_armor, 0, 1, 1, 5),
                new WeightedRandomChestContent(Items.diamond_horse_armor, 0, 1, 1, 3),
                new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.obsidian), 0, 2, 4, 2)
            }
        );

        public Piece() {
        }

        protected Piece(int par0) {
            super(par0);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
        }

        private int getTotalWeight(List<StructureNetherBridgePieces.PieceWeight> par0) {
            boolean var2 = false;
            int var3 = 0;

            for (StructureNetherBridgePieces.PieceWeight var5 : par0) {
                if (var5.field_78824_d > 0 && var5.field_78827_c < var5.field_78824_d) {
                    var2 = true;
                }

                var3 += var5.field_78826_b;
            }

            return var2 ? var3 : -1;
        }

        private StructureNetherBridgePieces.Piece func_175871_a(
            StructureNetherBridgePieces.Start par0,
            List<StructureNetherBridgePieces.PieceWeight> par1,
            List<StructureComponent> par2,
            Random par3,
            int par4,
            int par5,
            int par6,
            EnumFacing par7,
            int par8
        ) {
            int var10 = this.getTotalWeight(par1);
            boolean var11 = var10 > 0 && par8 <= 30;
            int var12 = 0;

            while (var12 < 5 && var11) {
                var12++;
                int var13 = par3.nextInt(var10);

                for (StructureNetherBridgePieces.PieceWeight var15 : par1) {
                    var13 -= var15.field_78826_b;
                    if (var13 < 0) {
                        if (!var15.func_78822_a(par8)
                            || var15 == par0.theNetherBridgePieceWeight && !var15.field_78825_e) {
                            break;
                        }

                        StructureNetherBridgePieces.Piece var16 = StructureNetherBridgePieces.func_175887_b(
                            var15, par2, par3, par4, par5, par6, par7, par8
                        );
                        if (var16 != null) {
                            var15.field_78827_c++;
                            par0.theNetherBridgePieceWeight = var15;
                            if (!var15.func_78823_a()) {
                                par1.remove(var15);
                            }

                            return var16;
                        }
                    }
                }
            }

            return StructureNetherBridgePieces.End.func_175884_a(par2, par3, par4, par5, par6, par7, par8);
        }

        private StructureComponent func_175870_a(
            StructureNetherBridgePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            EnumFacing par6,
            int par7,
            boolean par8
        ) {
            if (Math.abs(par3 - par0.getBoundingBox().minX) <= 112
                && Math.abs(par5 - par0.getBoundingBox().minZ) <= 112) {
                List var10 = par0.primaryWeights;
                if (par8) {
                    var10 = par0.secondaryWeights;
                }

                StructureNetherBridgePieces.Piece var11 = this.func_175871_a(
                    par0, var10, par1, par2, par3, par4, par5, par6, par7 + 1
                );
                if (var11 != null) {
                    par1.add(var11);
                    par0.field_74967_d.add(var11);
                }

                return var11;
            } else {
                return StructureNetherBridgePieces.End.func_175884_a(par1, par2, par3, par4, par5, par6, par7);
            }
        }

        protected StructureComponent getNextComponentNormal(
            StructureNetherBridgePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            boolean par5
        ) {
            if (this.coordBaseMode != null) {
                switch (this.coordBaseMode) {
                    case NORTH:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX + par3,
                            this.boundingBox.minY + par4,
                            this.boundingBox.minZ - 1,
                            this.coordBaseMode,
                            this.getComponentType(),
                            par5
                        );
                    case SOUTH:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX + par3,
                            this.boundingBox.minY + par4,
                            this.boundingBox.maxZ + 1,
                            this.coordBaseMode,
                            this.getComponentType(),
                            par5
                        );
                    case WEST:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX - 1,
                            this.boundingBox.minY + par4,
                            this.boundingBox.minZ + par3,
                            this.coordBaseMode,
                            this.getComponentType(),
                            par5
                        );
                    case EAST:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.maxX + 1,
                            this.boundingBox.minY + par4,
                            this.boundingBox.minZ + par3,
                            this.coordBaseMode,
                            this.getComponentType(),
                            par5
                        );
                }
            }

            return null;
        }

        protected StructureComponent getNextComponentX(
            StructureNetherBridgePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            boolean par5
        ) {
            if (this.coordBaseMode != null) {
                switch (this.coordBaseMode) {
                    case NORTH:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX - 1,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ + par4,
                            EnumFacing.WEST,
                            this.getComponentType(),
                            par5
                        );
                    case SOUTH:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX - 1,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ + par4,
                            EnumFacing.WEST,
                            this.getComponentType(),
                            par5
                        );
                    case WEST:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX + par4,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ - 1,
                            EnumFacing.NORTH,
                            this.getComponentType(),
                            par5
                        );
                    case EAST:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX + par4,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ - 1,
                            EnumFacing.NORTH,
                            this.getComponentType(),
                            par5
                        );
                }
            }

            return null;
        }

        protected StructureComponent getNextComponentZ(
            StructureNetherBridgePieces.Start par0,
            List<StructureComponent> par1,
            Random par2,
            int par3,
            int par4,
            boolean par5
        ) {
            if (this.coordBaseMode != null) {
                switch (this.coordBaseMode) {
                    case NORTH:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.maxX + 1,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ + par4,
                            EnumFacing.EAST,
                            this.getComponentType(),
                            par5
                        );
                    case SOUTH:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.maxX + 1,
                            this.boundingBox.minY + par3,
                            this.boundingBox.minZ + par4,
                            EnumFacing.EAST,
                            this.getComponentType(),
                            par5
                        );
                    case WEST:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX + par4,
                            this.boundingBox.minY + par3,
                            this.boundingBox.maxZ + 1,
                            EnumFacing.SOUTH,
                            this.getComponentType(),
                            par5
                        );
                    case EAST:
                        return this.func_175870_a(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX + par4,
                            this.boundingBox.minY + par3,
                            this.boundingBox.maxZ + 1,
                            EnumFacing.SOUTH,
                            this.getComponentType(),
                            par5
                        );
                }
            }

            return null;
        }

        protected static boolean isAboveGround(StructureBoundingBox par0) {
            return par0 != null && par0.minY > 10;
        }
    }

    static class PieceWeight {
        public Class<? extends StructureNetherBridgePieces.Piece> weightClass;
        public final int field_78826_b;
        public int field_78827_c;
        public int field_78824_d;
        public boolean field_78825_e;

        public PieceWeight(Class<? extends StructureNetherBridgePieces.Piece> par0, int par1, int par2, boolean par3) {
            this.weightClass = par0;
            this.field_78826_b = par1;
            this.field_78824_d = par2;
            this.field_78825_e = par3;
        }

        public PieceWeight(Class<? extends StructureNetherBridgePieces.Piece> par0, int par1, int par2) {
            this(par0, par1, par2, false);
        }

        public boolean func_78822_a(int par0) {
            return this.field_78824_d == 0 || this.field_78827_c < this.field_78824_d;
        }

        public boolean func_78823_a() {
            return this.field_78824_d == 0 || this.field_78827_c < this.field_78824_d;
        }
    }

    public static class Stairs extends StructureNetherBridgePieces.Piece {
        public Stairs() {
        }

        public Stairs(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            this.getNextComponentZ((StructureNetherBridgePieces.Start)par0, par1, par2, 6, 2, false);
        }

        public static StructureNetherBridgePieces.Stairs func_175872_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, int par5, EnumFacing par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -2, 0, 0, 7, 11, 7, par6
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Stairs(par5, par1, var7, par6)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                6,
                1,
                6,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 0, 2, 0, 6, 10, 6, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                0,
                1,
                8,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                2,
                0,
                6,
                8,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                1,
                0,
                8,
                6,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                2,
                1,
                6,
                8,
                6,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                2,
                6,
                5,
                8,
                6,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                2,
                0,
                5,
                4,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                3,
                2,
                6,
                5,
                2,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                3,
                4,
                6,
                5,
                4,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.setBlockState(par0, Blocks.nether_brick.getDefaultState(), 5, 2, 5, par2);
            this.fillWithBlocks(
                par0,
                par2,
                4,
                2,
                5,
                4,
                3,
                5,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                3,
                2,
                5,
                3,
                4,
                5,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                2,
                5,
                2,
                5,
                5,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                2,
                5,
                1,
                6,
                5,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                7,
                1,
                5,
                7,
                4,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 6, 8, 2, 6, 8, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                6,
                0,
                4,
                8,
                0,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                5,
                0,
                4,
                5,
                0,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );

            for (int var4 = 0; var4 <= 6; var4++) {
                for (int var5 = 0; var5 <= 6; var5++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var4, -1, var5, par2);
                }
            }

            return true;
        }
    }

    public static class Start extends StructureNetherBridgePieces.Crossing3 {
        public StructureNetherBridgePieces.PieceWeight theNetherBridgePieceWeight;
        public List<StructureNetherBridgePieces.PieceWeight> primaryWeights;
        public List<StructureNetherBridgePieces.PieceWeight> secondaryWeights;
        public List<StructureComponent> field_74967_d = Lists.newArrayList();

        public Start() {
        }

        public Start(Random par0, int par1, int par2) {
            super(par0, par1, par2);
            this.primaryWeights = Lists.newArrayList();

            for (StructureNetherBridgePieces.PieceWeight var7 : StructureNetherBridgePieces.primaryComponents) {
                var7.field_78827_c = 0;
                this.primaryWeights.add(var7);
            }

            this.secondaryWeights = Lists.newArrayList();

            for (StructureNetherBridgePieces.PieceWeight var11 : StructureNetherBridgePieces.secondaryComponents) {
                var11.field_78827_c = 0;
                this.secondaryWeights.add(var11);
            }
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
        }
    }

    public static class Straight extends StructureNetherBridgePieces.Piece {
        public Straight() {
        }

        public Straight(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            this.getNextComponentNormal((StructureNetherBridgePieces.Start)par0, par1, par2, 1, 3, false);
        }

        public static StructureNetherBridgePieces.Straight func_175882_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -1, -3, 0, 5, 10, 19, par5
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Straight(par6, par1, var7, par5)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                0,
                4,
                4,
                18,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0, par2, 1, 5, 0, 3, 7, 18, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                5,
                0,
                0,
                5,
                18,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                5,
                0,
                4,
                5,
                18,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                0,
                4,
                2,
                5,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                2,
                13,
                4,
                2,
                18,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                0,
                4,
                1,
                3,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                0,
                15,
                4,
                1,
                18,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );

            for (int var4 = 0; var4 <= 4; var4++) {
                for (int var5 = 0; var5 <= 2; var5++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var4, -1, var5, par2);
                    this.replaceAirAndLiquidDownwards(
                        par0, Blocks.nether_brick.getDefaultState(), var4, -1, 18 - var5, par2
                    );
                }
            }

            this.fillWithBlocks(
                par0,
                par2,
                0,
                1,
                1,
                0,
                4,
                1,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                4,
                0,
                4,
                4,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                3,
                14,
                0,
                4,
                14,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                1,
                17,
                0,
                4,
                17,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                1,
                1,
                4,
                4,
                1,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                3,
                4,
                4,
                4,
                4,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                3,
                14,
                4,
                4,
                14,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                4,
                1,
                17,
                4,
                4,
                17,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            return true;
        }
    }

    public static class Throne extends StructureNetherBridgePieces.Piece {
        private boolean hasSpawner;

        public Throne() {
        }

        public Throne(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            super.readStructureFromNBT(par0);
            this.hasSpawner = par0.getBoolean("Mob");
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            super.writeStructureToNBT(par0);
            par0.setBoolean("Mob", this.hasSpawner);
        }

        public static StructureNetherBridgePieces.Throne func_175874_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, int par5, EnumFacing par6
        ) {
            StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(
                par2, par3, par4, -2, 0, 0, 7, 8, 9, par6
            );
            return isAboveGround(var7) && StructureComponent.findIntersecting(par0, var7) == null
                ? new StructureNetherBridgePieces.Throne(par5, par1, var7, par6)
                : null;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(
                par0, par2, 0, 2, 0, 6, 7, 7, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                0,
                0,
                5,
                1,
                7,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                2,
                1,
                5,
                2,
                7,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                3,
                2,
                5,
                3,
                7,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                4,
                3,
                5,
                4,
                7,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                2,
                0,
                1,
                4,
                2,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                2,
                0,
                5,
                4,
                2,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                5,
                2,
                1,
                5,
                3,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                5,
                5,
                2,
                5,
                5,
                3,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                0,
                5,
                3,
                0,
                5,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                5,
                3,
                6,
                5,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                5,
                8,
                5,
                5,
                8,
                Blocks.nether_brick.getDefaultState(),
                Blocks.nether_brick.getDefaultState(),
                false
            );
            this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 1, 6, 3, par2);
            this.setBlockState(par0, Blocks.nether_brick_fence.getDefaultState(), 5, 6, 3, par2);
            this.fillWithBlocks(
                par0,
                par2,
                0,
                6,
                3,
                0,
                6,
                8,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                6,
                6,
                3,
                6,
                6,
                8,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                1,
                6,
                8,
                5,
                7,
                8,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                2,
                8,
                8,
                4,
                8,
                8,
                Blocks.nether_brick_fence.getDefaultState(),
                Blocks.nether_brick_fence.getDefaultState(),
                false
            );
            if (!this.hasSpawner) {
                BlockPos var4 = new BlockPos(
                    this.getXWithOffset(3, 5), this.getYWithOffset(5), this.getZWithOffset(3, 5)
                );
                if (par2.isVecInside(var4)) {
                    this.hasSpawner = true;
                    par0.setBlockState(var4, Blocks.mob_spawner.getDefaultState(), 2);
                    TileEntity var5 = par0.getTileEntity(var4);
                    if (var5 instanceof TileEntityMobSpawner) {
                        ((TileEntityMobSpawner)var5).getSpawnerBaseLogic().setEntityName("Blaze");
                    }
                }
            }

            for (int var6 = 0; var6 <= 6; var6++) {
                for (int var7 = 0; var7 <= 6; var7++) {
                    this.replaceAirAndLiquidDownwards(par0, Blocks.nether_brick.getDefaultState(), var6, -1, var7, par2);
                }
            }

            return true;
        }
    }
}
