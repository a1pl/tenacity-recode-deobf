package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityMinecartChest;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;

public class StructureMineshaftPieces {
    private static final List<WeightedRandomChestContent> CHEST_CONTENT_WEIGHT_LIST = Lists.newArrayList(
        new WeightedRandomChestContent[]{
            new WeightedRandomChestContent(Items.iron_ingot, 0, 1, 5, 10),
            new WeightedRandomChestContent(Items.gold_ingot, 0, 1, 3, 5),
            new WeightedRandomChestContent(Items.redstone, 0, 4, 9, 5),
            new WeightedRandomChestContent(Items.dye, EnumDyeColor.BLUE.getDyeDamage(), 4, 9, 5),
            new WeightedRandomChestContent(Items.diamond, 0, 1, 2, 3),
            new WeightedRandomChestContent(Items.coal, 0, 3, 8, 10),
            new WeightedRandomChestContent(Items.bread, 0, 1, 3, 15),
            new WeightedRandomChestContent(Items.iron_pickaxe, 0, 1, 1, 1),
            new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.rail), 0, 4, 8, 1),
            new WeightedRandomChestContent(Items.melon_seeds, 0, 2, 4, 10),
            new WeightedRandomChestContent(Items.pumpkin_seeds, 0, 2, 4, 10),
            new WeightedRandomChestContent(Items.saddle, 0, 1, 1, 3),
            new WeightedRandomChestContent(Items.iron_horse_armor, 0, 1, 1, 1)
        }
    );

    public static void registerStructurePieces() {
        MapGenStructureIO.registerStructureComponent(StructureMineshaftPieces.Corridor.class, "MSCorridor");
        MapGenStructureIO.registerStructureComponent(StructureMineshaftPieces.Cross.class, "MSCrossing");
        MapGenStructureIO.registerStructureComponent(StructureMineshaftPieces.Room.class, "MSRoom");
        MapGenStructureIO.registerStructureComponent(StructureMineshaftPieces.Stairs.class, "MSStairs");
    }

    private static StructureComponent func_175892_a(
        List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5, int par6
    ) {
        int var7 = par1.nextInt(100);
        if (var7 >= 80) {
            StructureBoundingBox var8 = StructureMineshaftPieces.Cross.func_175813_a(par0, par1, par2, par3, par4, par5);
            if (var8 != null) {
                return new StructureMineshaftPieces.Cross(par6, par1, var8, par5);
            }
        } else if (var7 >= 70) {
            StructureBoundingBox var9 = StructureMineshaftPieces.Stairs.func_175812_a(
                par0, par1, par2, par3, par4, par5
            );
            if (var9 != null) {
                return new StructureMineshaftPieces.Stairs(par6, par1, var9, par5);
            }
        } else {
            StructureBoundingBox var10 = StructureMineshaftPieces.Corridor.func_175814_a(
                par0, par1, par2, par3, par4, par5
            );
            if (var10 != null) {
                return new StructureMineshaftPieces.Corridor(par6, par1, var10, par5);
            }
        }

        return null;
    }

    private static StructureComponent func_175890_b(
        StructureComponent par0,
        List<StructureComponent> par1,
        Random par2,
        int par3,
        int par4,
        int par5,
        EnumFacing par6,
        int par7
    ) {
        if (par7 > 8) {
            return null;
        }

        if (Math.abs(par3 - par0.getBoundingBox().minX) <= 80 && Math.abs(par5 - par0.getBoundingBox().minZ) <= 80) {
            StructureComponent var8 = func_175892_a(par1, par2, par3, par4, par5, par6, par7 + 1);
            if (var8 != null) {
                par1.add(var8);
                var8.buildComponent(par0, par1, par2);
            }

            return var8;
        } else {
            return null;
        }
    }

    public static class Corridor extends StructureComponent {
        private boolean hasRails;
        private boolean hasSpiders;
        private boolean spawnerPlaced;
        private int sectionCount;

        public Corridor() {
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            par0.setBoolean("hr", this.hasRails);
            par0.setBoolean("sc", this.hasSpiders);
            par0.setBoolean("hps", this.spawnerPlaced);
            par0.setInteger("Num", this.sectionCount);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            this.hasRails = par0.getBoolean("hr");
            this.hasSpiders = par0.getBoolean("sc");
            this.spawnerPlaced = par0.getBoolean("hps");
            this.sectionCount = par0.getInteger("Num");
        }

        public Corridor(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
            this.hasRails = par1.nextInt(3) == 0;
            this.hasSpiders = !this.hasRails && par1.nextInt(23) == 0;
            if (this.coordBaseMode != EnumFacing.NORTH && this.coordBaseMode != EnumFacing.SOUTH) {
                this.sectionCount = par2.getXSize() / 5;
            } else {
                this.sectionCount = par2.getZSize() / 5;
            }
        }

        public static StructureBoundingBox func_175814_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5
        ) {
            StructureBoundingBox var6 = new StructureBoundingBox(par2, par3, par4, par2, par3 + 2, par4);

            int var7;
            for (var7 = par1.nextInt(3) + 2; var7 > 0; var7--) {
                int var8 = var7 * 5;
                switch (par5) {
                    case NORTH:
                        var6.maxX = par2 + 2;
                        var6.minZ = par4 - (var8 - 1);
                        break;
                    case SOUTH:
                        var6.maxX = par2 + 2;
                        var6.maxZ = par4 + (var8 - 1);
                        break;
                    case WEST:
                        var6.minX = par2 - (var8 - 1);
                        var6.maxZ = par4 + 2;
                        break;
                    case EAST:
                        var6.maxX = par2 + (var8 - 1);
                        var6.maxZ = par4 + 2;
                }

                if (StructureComponent.findIntersecting(par0, var6) == null) {
                    break;
                }
            }

            return var7 > 0 ? var6 : null;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            int var4 = this.getComponentType();
            int var5 = par2.nextInt(4);
            if (this.coordBaseMode != null) {
                switch (this.coordBaseMode) {
                    case NORTH:
                        if (var5 <= 1) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.minX,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.minZ - 1,
                                this.coordBaseMode,
                                var4
                            );
                        } else if (var5 == 2) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.minX - 1,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.minZ,
                                EnumFacing.WEST,
                                var4
                            );
                        } else {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.maxX + 1,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.minZ,
                                EnumFacing.EAST,
                                var4
                            );
                        }
                        break;
                    case SOUTH:
                        if (var5 <= 1) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.minX,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.maxZ + 1,
                                this.coordBaseMode,
                                var4
                            );
                        } else if (var5 == 2) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.minX - 1,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.maxZ - 3,
                                EnumFacing.WEST,
                                var4
                            );
                        } else {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.maxX + 1,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.maxZ - 3,
                                EnumFacing.EAST,
                                var4
                            );
                        }
                        break;
                    case WEST:
                        if (var5 <= 1) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.minX - 1,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.minZ,
                                this.coordBaseMode,
                                var4
                            );
                        } else if (var5 == 2) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.minX,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.minZ - 1,
                                EnumFacing.NORTH,
                                var4
                            );
                        } else {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.minX,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.maxZ + 1,
                                EnumFacing.SOUTH,
                                var4
                            );
                        }
                        break;
                    case EAST:
                        if (var5 <= 1) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.maxX + 1,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.minZ,
                                this.coordBaseMode,
                                var4
                            );
                        } else if (var5 == 2) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.maxX - 3,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.minZ - 1,
                                EnumFacing.NORTH,
                                var4
                            );
                        } else {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.maxX - 3,
                                this.boundingBox.minY - 1 + par2.nextInt(3),
                                this.boundingBox.maxZ + 1,
                                EnumFacing.SOUTH,
                                var4
                            );
                        }
                }
            }

            if (var4 < 8) {
                if (this.coordBaseMode != EnumFacing.NORTH && this.coordBaseMode != EnumFacing.SOUTH) {
                    for (int var8 = this.boundingBox.minX + 3; var8 + 3 <= this.boundingBox.maxX; var8 += 5) {
                        int var9 = par2.nextInt(5);
                        if (var9 == 0) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                var8,
                                this.boundingBox.minY,
                                this.boundingBox.minZ - 1,
                                EnumFacing.NORTH,
                                var4 + 1
                            );
                        } else if (var9 == 1) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                var8,
                                this.boundingBox.minY,
                                this.boundingBox.maxZ + 1,
                                EnumFacing.SOUTH,
                                var4 + 1
                            );
                        }
                    }
                } else {
                    for (int var6 = this.boundingBox.minZ + 3; var6 + 3 <= this.boundingBox.maxZ; var6 += 5) {
                        int var7 = par2.nextInt(5);
                        if (var7 == 0) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.minX - 1,
                                this.boundingBox.minY,
                                var6,
                                EnumFacing.WEST,
                                var4 + 1
                            );
                        } else if (var7 == 1) {
                            StructureMineshaftPieces.func_175890_b(
                                par0,
                                par1,
                                par2,
                                this.boundingBox.maxX + 1,
                                this.boundingBox.minY,
                                var6,
                                EnumFacing.EAST,
                                var4 + 1
                            );
                        }
                    }
                }
            }
        }

        @Override
        protected boolean generateChestContents(
            World par0,
            StructureBoundingBox par1,
            Random par2,
            int par3,
            int par4,
            int par5,
            List<WeightedRandomChestContent> par6,
            int par7
        ) {
            BlockPos var9 = new BlockPos(
                this.getXWithOffset(par3, par5), this.getYWithOffset(par4), this.getZWithOffset(par3, par5)
            );
            if (par1.isVecInside(var9) && par0.getBlockState(var9).getBlock().getMaterial() == Material.air) {
                int var10 = par2.nextBoolean() ? 1 : 0;
                par0.setBlockState(
                    var9, Blocks.rail.getStateFromMeta(this.getMetadataWithOffset(Blocks.rail, var10)), 2
                );
                EntityMinecartChest var11 = new EntityMinecartChest(
                    par0, var9.getX() + 0.5F, var9.getY() + 0.5F, var9.getZ() + 0.5F
                );
                WeightedRandomChestContent.generateChestContents(par2, par6, var11, par7);
                par0.spawnEntityInWorld(var11);
                return true;
            } else {
                return false;
            }
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.isLiquidInStructureBoundingBox(par0, par2)) {
                return false;
            }

            boolean var4 = false;
            byte var5 = 2;
            boolean var6 = false;
            byte var7 = 2;
            int var8 = this.sectionCount * 5 - 1;
            this.fillWithBlocks(
                par0, par2, 0, 0, 0, 2, 1, var8, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.func_175805_a(
                par0,
                par2,
                par1,
                0.8F,
                0,
                2,
                0,
                2,
                2,
                var8,
                Blocks.air.getDefaultState(),
                Blocks.air.getDefaultState(),
                false
            );
            if (this.hasSpiders) {
                this.func_175805_a(
                    par0,
                    par2,
                    par1,
                    0.6F,
                    0,
                    0,
                    0,
                    2,
                    1,
                    var8,
                    Blocks.web.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
            }

            for (int var9 = 0; var9 < this.sectionCount; var9++) {
                int var10 = 2 + var9 * 5;
                this.fillWithBlocks(
                    par0,
                    par2,
                    0,
                    0,
                    var10,
                    0,
                    1,
                    var10,
                    Blocks.oak_fence.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    2,
                    0,
                    var10,
                    2,
                    1,
                    var10,
                    Blocks.oak_fence.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
                if (par1.nextInt(4) == 0) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        0,
                        2,
                        var10,
                        0,
                        2,
                        var10,
                        Blocks.planks.getDefaultState(),
                        Blocks.air.getDefaultState(),
                        false
                    );
                    this.fillWithBlocks(
                        par0,
                        par2,
                        2,
                        2,
                        var10,
                        2,
                        2,
                        var10,
                        Blocks.planks.getDefaultState(),
                        Blocks.air.getDefaultState(),
                        false
                    );
                } else {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        0,
                        2,
                        var10,
                        2,
                        2,
                        var10,
                        Blocks.planks.getDefaultState(),
                        Blocks.air.getDefaultState(),
                        false
                    );
                }

                this.randomlyPlaceBlock(par0, par2, par1, 0.1F, 0, 2, var10 - 1, Blocks.web.getDefaultState());
                this.randomlyPlaceBlock(par0, par2, par1, 0.1F, 2, 2, var10 - 1, Blocks.web.getDefaultState());
                this.randomlyPlaceBlock(par0, par2, par1, 0.1F, 0, 2, var10 + 1, Blocks.web.getDefaultState());
                this.randomlyPlaceBlock(par0, par2, par1, 0.1F, 2, 2, var10 + 1, Blocks.web.getDefaultState());
                this.randomlyPlaceBlock(par0, par2, par1, 0.05F, 0, 2, var10 - 2, Blocks.web.getDefaultState());
                this.randomlyPlaceBlock(par0, par2, par1, 0.05F, 2, 2, var10 - 2, Blocks.web.getDefaultState());
                this.randomlyPlaceBlock(par0, par2, par1, 0.05F, 0, 2, var10 + 2, Blocks.web.getDefaultState());
                this.randomlyPlaceBlock(par0, par2, par1, 0.05F, 2, 2, var10 + 2, Blocks.web.getDefaultState());
                this.randomlyPlaceBlock(
                    par0, par2, par1, 0.05F, 1, 2, var10 - 1, Blocks.torch.getStateFromMeta(EnumFacing.UP.getIndex())
                );
                this.randomlyPlaceBlock(
                    par0, par2, par1, 0.05F, 1, 2, var10 + 1, Blocks.torch.getStateFromMeta(EnumFacing.UP.getIndex())
                );
                if (par1.nextInt(100) == 0) {
                    this.generateChestContents(
                        par0,
                        par2,
                        par1,
                        2,
                        0,
                        var10 - 1,
                        WeightedRandomChestContent.func_177629_a(
                            StructureMineshaftPieces.CHEST_CONTENT_WEIGHT_LIST, Items.enchanted_book.getRandom(par1)
                        ),
                        3 + par1.nextInt(4)
                    );
                }

                if (par1.nextInt(100) == 0) {
                    this.generateChestContents(
                        par0,
                        par2,
                        par1,
                        0,
                        0,
                        var10 + 1,
                        WeightedRandomChestContent.func_177629_a(
                            StructureMineshaftPieces.CHEST_CONTENT_WEIGHT_LIST, Items.enchanted_book.getRandom(par1)
                        ),
                        3 + par1.nextInt(4)
                    );
                }

                if (this.hasSpiders && !this.spawnerPlaced) {
                    int var11 = this.getYWithOffset(0);
                    int var12 = var10 - 1 + par1.nextInt(3);
                    int var13 = this.getXWithOffset(1, var12);
                    var12 = this.getZWithOffset(1, var12);
                    BlockPos var14 = new BlockPos(var13, var11, var12);
                    if (par2.isVecInside(var14)) {
                        this.spawnerPlaced = true;
                        par0.setBlockState(var14, Blocks.mob_spawner.getDefaultState(), 2);
                        TileEntity var15 = par0.getTileEntity(var14);
                        if (var15 instanceof TileEntityMobSpawner) {
                            ((TileEntityMobSpawner)var15).getSpawnerBaseLogic().setEntityName("CaveSpider");
                        }
                    }
                }
            }

            for (int var16 = 0; var16 <= 2; var16++) {
                for (int var18 = 0; var18 <= var8; var18++) {
                    byte var20 = -1;
                    IBlockState var22 = this.getBlockStateFromPos(par0, var16, var20, var18, par2);
                    if (var22.getBlock().getMaterial() == Material.air) {
                        byte var23 = -1;
                        this.setBlockState(par0, Blocks.planks.getDefaultState(), var16, var23, var18, par2);
                    }
                }
            }

            if (this.hasRails) {
                for (int var17 = 0; var17 <= var8; var17++) {
                    IBlockState var19 = this.getBlockStateFromPos(par0, 1, -1, var17, par2);
                    if (var19.getBlock().getMaterial() != Material.air && var19.getBlock().isFullBlock()) {
                        this.randomlyPlaceBlock(
                            par0,
                            par2,
                            par1,
                            0.7F,
                            1,
                            0,
                            var17,
                            Blocks.rail.getStateFromMeta(this.getMetadataWithOffset(Blocks.rail, 0))
                        );
                    }
                }
            }

            return true;
        }
    }

    public static class Cross extends StructureComponent {
        private EnumFacing corridorDirection;
        private boolean isMultipleFloors;

        public Cross() {
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            par0.setBoolean("tf", this.isMultipleFloors);
            par0.setInteger("D", this.corridorDirection.getHorizontalIndex());
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            this.isMultipleFloors = par0.getBoolean("tf");
            this.corridorDirection = EnumFacing.getHorizontal(par0.getInteger("D"));
        }

        public Cross(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.corridorDirection = par3;
            this.boundingBox = par2;
            this.isMultipleFloors = par2.getYSize() > 3;
        }

        public static StructureBoundingBox func_175813_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5
        ) {
            StructureBoundingBox var6 = new StructureBoundingBox(par2, par3, par4, par2, par3 + 2, par4);
            if (par1.nextInt(4) == 0) {
                var6.maxY += 4;
            }

            switch (par5) {
                case NORTH:
                    var6.minX = par2 - 1;
                    var6.maxX = par2 + 3;
                    var6.minZ = par4 - 4;
                    break;
                case SOUTH:
                    var6.minX = par2 - 1;
                    var6.maxX = par2 + 3;
                    var6.maxZ = par4 + 4;
                    break;
                case WEST:
                    var6.minX = par2 - 4;
                    var6.minZ = par4 - 1;
                    var6.maxZ = par4 + 3;
                    break;
                case EAST:
                    var6.maxX = par2 + 4;
                    var6.minZ = par4 - 1;
                    var6.maxZ = par4 + 3;
            }

            return StructureComponent.findIntersecting(par0, var6) != null ? null : var6;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            int var4 = this.getComponentType();
            switch (this.corridorDirection) {
                case NORTH:
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX + 1,
                        this.boundingBox.minY,
                        this.boundingBox.minZ - 1,
                        EnumFacing.NORTH,
                        var4
                    );
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX - 1,
                        this.boundingBox.minY,
                        this.boundingBox.minZ + 1,
                        EnumFacing.WEST,
                        var4
                    );
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.maxX + 1,
                        this.boundingBox.minY,
                        this.boundingBox.minZ + 1,
                        EnumFacing.EAST,
                        var4
                    );
                    break;
                case SOUTH:
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX + 1,
                        this.boundingBox.minY,
                        this.boundingBox.maxZ + 1,
                        EnumFacing.SOUTH,
                        var4
                    );
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX - 1,
                        this.boundingBox.minY,
                        this.boundingBox.minZ + 1,
                        EnumFacing.WEST,
                        var4
                    );
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.maxX + 1,
                        this.boundingBox.minY,
                        this.boundingBox.minZ + 1,
                        EnumFacing.EAST,
                        var4
                    );
                    break;
                case WEST:
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX + 1,
                        this.boundingBox.minY,
                        this.boundingBox.minZ - 1,
                        EnumFacing.NORTH,
                        var4
                    );
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX + 1,
                        this.boundingBox.minY,
                        this.boundingBox.maxZ + 1,
                        EnumFacing.SOUTH,
                        var4
                    );
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX - 1,
                        this.boundingBox.minY,
                        this.boundingBox.minZ + 1,
                        EnumFacing.WEST,
                        var4
                    );
                    break;
                case EAST:
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX + 1,
                        this.boundingBox.minY,
                        this.boundingBox.minZ - 1,
                        EnumFacing.NORTH,
                        var4
                    );
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX + 1,
                        this.boundingBox.minY,
                        this.boundingBox.maxZ + 1,
                        EnumFacing.SOUTH,
                        var4
                    );
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.maxX + 1,
                        this.boundingBox.minY,
                        this.boundingBox.minZ + 1,
                        EnumFacing.EAST,
                        var4
                    );
            }

            if (this.isMultipleFloors) {
                if (par2.nextBoolean()) {
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX + 1,
                        this.boundingBox.minY + 3 + 1,
                        this.boundingBox.minZ - 1,
                        EnumFacing.NORTH,
                        var4
                    );
                }

                if (par2.nextBoolean()) {
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX - 1,
                        this.boundingBox.minY + 3 + 1,
                        this.boundingBox.minZ + 1,
                        EnumFacing.WEST,
                        var4
                    );
                }

                if (par2.nextBoolean()) {
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.maxX + 1,
                        this.boundingBox.minY + 3 + 1,
                        this.boundingBox.minZ + 1,
                        EnumFacing.EAST,
                        var4
                    );
                }

                if (par2.nextBoolean()) {
                    StructureMineshaftPieces.func_175890_b(
                        par0,
                        par1,
                        par2,
                        this.boundingBox.minX + 1,
                        this.boundingBox.minY + 3 + 1,
                        this.boundingBox.maxZ + 1,
                        EnumFacing.SOUTH,
                        var4
                    );
                }
            }
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.isLiquidInStructureBoundingBox(par0, par2)) {
                return false;
            }

            if (this.isMultipleFloors) {
                this.fillWithBlocks(
                    par0,
                    par2,
                    this.boundingBox.minX + 1,
                    this.boundingBox.minY,
                    this.boundingBox.minZ,
                    this.boundingBox.maxX - 1,
                    this.boundingBox.minY + 3 - 1,
                    this.boundingBox.maxZ,
                    Blocks.air.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    this.boundingBox.minX,
                    this.boundingBox.minY,
                    this.boundingBox.minZ + 1,
                    this.boundingBox.maxX,
                    this.boundingBox.minY + 3 - 1,
                    this.boundingBox.maxZ - 1,
                    Blocks.air.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    this.boundingBox.minX + 1,
                    this.boundingBox.maxY - 2,
                    this.boundingBox.minZ,
                    this.boundingBox.maxX - 1,
                    this.boundingBox.maxY,
                    this.boundingBox.maxZ,
                    Blocks.air.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    this.boundingBox.minX,
                    this.boundingBox.maxY - 2,
                    this.boundingBox.minZ + 1,
                    this.boundingBox.maxX,
                    this.boundingBox.maxY,
                    this.boundingBox.maxZ - 1,
                    Blocks.air.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    this.boundingBox.minX + 1,
                    this.boundingBox.minY + 3,
                    this.boundingBox.minZ + 1,
                    this.boundingBox.maxX - 1,
                    this.boundingBox.minY + 3,
                    this.boundingBox.maxZ - 1,
                    Blocks.air.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
            } else {
                this.fillWithBlocks(
                    par0,
                    par2,
                    this.boundingBox.minX + 1,
                    this.boundingBox.minY,
                    this.boundingBox.minZ,
                    this.boundingBox.maxX - 1,
                    this.boundingBox.maxY,
                    this.boundingBox.maxZ,
                    Blocks.air.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
                this.fillWithBlocks(
                    par0,
                    par2,
                    this.boundingBox.minX,
                    this.boundingBox.minY,
                    this.boundingBox.minZ + 1,
                    this.boundingBox.maxX,
                    this.boundingBox.maxY,
                    this.boundingBox.maxZ - 1,
                    Blocks.air.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
            }

            this.fillWithBlocks(
                par0,
                par2,
                this.boundingBox.minX + 1,
                this.boundingBox.minY,
                this.boundingBox.minZ + 1,
                this.boundingBox.minX + 1,
                this.boundingBox.maxY,
                this.boundingBox.minZ + 1,
                Blocks.planks.getDefaultState(),
                Blocks.air.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.boundingBox.minX + 1,
                this.boundingBox.minY,
                this.boundingBox.maxZ - 1,
                this.boundingBox.minX + 1,
                this.boundingBox.maxY,
                this.boundingBox.maxZ - 1,
                Blocks.planks.getDefaultState(),
                Blocks.air.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.boundingBox.maxX - 1,
                this.boundingBox.minY,
                this.boundingBox.minZ + 1,
                this.boundingBox.maxX - 1,
                this.boundingBox.maxY,
                this.boundingBox.minZ + 1,
                Blocks.planks.getDefaultState(),
                Blocks.air.getDefaultState(),
                false
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.boundingBox.maxX - 1,
                this.boundingBox.minY,
                this.boundingBox.maxZ - 1,
                this.boundingBox.maxX - 1,
                this.boundingBox.maxY,
                this.boundingBox.maxZ - 1,
                Blocks.planks.getDefaultState(),
                Blocks.air.getDefaultState(),
                false
            );

            for (int var4 = this.boundingBox.minX; var4 <= this.boundingBox.maxX; var4++) {
                for (int var5 = this.boundingBox.minZ; var5 <= this.boundingBox.maxZ; var5++) {
                    if (this.getBlockStateFromPos(par0, var4, this.boundingBox.minY - 1, var5, par2)
                            .getBlock()
                            .getMaterial()
                        == Material.air) {
                        this.setBlockState(
                            par0, Blocks.planks.getDefaultState(), var4, this.boundingBox.minY - 1, var5, par2
                        );
                    }
                }
            }

            return true;
        }
    }

    public static class Room extends StructureComponent {
        private List<StructureBoundingBox> roomsLinkedToTheRoom = Lists.newLinkedList();

        public Room() {
        }

        public Room(int par0, Random par1, int par2, int par3) {
            super(par0);
            this.boundingBox = new StructureBoundingBox(
                par2, 50, par3, par2 + 7 + par1.nextInt(6), 54 + par1.nextInt(6), par3 + 7 + par1.nextInt(6)
            );
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            int var4 = this.getComponentType();
            int var5 = this.boundingBox.getYSize() - 3 - 1;
            if (var5 <= 0) {
                var5 = 1;
            }

            int var6 = 0;

            while (var6 < this.boundingBox.getXSize()) {
                var6 += par2.nextInt(this.boundingBox.getXSize());
                if (var6 + 3 > this.boundingBox.getXSize()) {
                    break;
                }

                StructureComponent var7 = StructureMineshaftPieces.func_175890_b(
                    par0,
                    par1,
                    par2,
                    this.boundingBox.minX + var6,
                    this.boundingBox.minY + par2.nextInt(var5) + 1,
                    this.boundingBox.minZ - 1,
                    EnumFacing.NORTH,
                    var4
                );
                if (var7 != null) {
                    StructureBoundingBox var8 = var7.getBoundingBox();
                    this.roomsLinkedToTheRoom
                        .add(
                            new StructureBoundingBox(
                                var8.minX,
                                var8.minY,
                                this.boundingBox.minZ,
                                var8.maxX,
                                var8.maxY,
                                this.boundingBox.minZ + 1
                            )
                        );
                }

                var6 += 4;
            }

            var6 = 0;

            while (var6 < this.boundingBox.getXSize()) {
                var6 += par2.nextInt(this.boundingBox.getXSize());
                if (var6 + 3 > this.boundingBox.getXSize()) {
                    break;
                }

                StructureComponent var16 = StructureMineshaftPieces.func_175890_b(
                    par0,
                    par1,
                    par2,
                    this.boundingBox.minX + var6,
                    this.boundingBox.minY + par2.nextInt(var5) + 1,
                    this.boundingBox.maxZ + 1,
                    EnumFacing.SOUTH,
                    var4
                );
                if (var16 != null) {
                    StructureBoundingBox var19 = var16.getBoundingBox();
                    this.roomsLinkedToTheRoom
                        .add(
                            new StructureBoundingBox(
                                var19.minX,
                                var19.minY,
                                this.boundingBox.maxZ - 1,
                                var19.maxX,
                                var19.maxY,
                                this.boundingBox.maxZ
                            )
                        );
                }

                var6 += 4;
            }

            var6 = 0;

            while (var6 < this.boundingBox.getZSize()) {
                var6 += par2.nextInt(this.boundingBox.getZSize());
                if (var6 + 3 > this.boundingBox.getZSize()) {
                    break;
                }

                StructureComponent var17 = StructureMineshaftPieces.func_175890_b(
                    par0,
                    par1,
                    par2,
                    this.boundingBox.minX - 1,
                    this.boundingBox.minY + par2.nextInt(var5) + 1,
                    this.boundingBox.minZ + var6,
                    EnumFacing.WEST,
                    var4
                );
                if (var17 != null) {
                    StructureBoundingBox var20 = var17.getBoundingBox();
                    this.roomsLinkedToTheRoom
                        .add(
                            new StructureBoundingBox(
                                this.boundingBox.minX,
                                var20.minY,
                                var20.minZ,
                                this.boundingBox.minX + 1,
                                var20.maxY,
                                var20.maxZ
                            )
                        );
                }

                var6 += 4;
            }

            var6 = 0;

            while (var6 < this.boundingBox.getZSize()) {
                var6 += par2.nextInt(this.boundingBox.getZSize());
                if (var6 + 3 > this.boundingBox.getZSize()) {
                    break;
                }

                StructureComponent var18 = StructureMineshaftPieces.func_175890_b(
                    par0,
                    par1,
                    par2,
                    this.boundingBox.maxX + 1,
                    this.boundingBox.minY + par2.nextInt(var5) + 1,
                    this.boundingBox.minZ + var6,
                    EnumFacing.EAST,
                    var4
                );
                if (var18 != null) {
                    StructureBoundingBox var21 = var18.getBoundingBox();
                    this.roomsLinkedToTheRoom
                        .add(
                            new StructureBoundingBox(
                                this.boundingBox.maxX - 1,
                                var21.minY,
                                var21.minZ,
                                this.boundingBox.maxX,
                                var21.maxY,
                                var21.maxZ
                            )
                        );
                }

                var6 += 4;
            }
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.isLiquidInStructureBoundingBox(par0, par2)) {
                return false;
            }

            this.fillWithBlocks(
                par0,
                par2,
                this.boundingBox.minX,
                this.boundingBox.minY,
                this.boundingBox.minZ,
                this.boundingBox.maxX,
                this.boundingBox.minY,
                this.boundingBox.maxZ,
                Blocks.dirt.getDefaultState(),
                Blocks.air.getDefaultState(),
                true
            );
            this.fillWithBlocks(
                par0,
                par2,
                this.boundingBox.minX,
                this.boundingBox.minY + 1,
                this.boundingBox.minZ,
                this.boundingBox.maxX,
                Math.min(this.boundingBox.minY + 3, this.boundingBox.maxY),
                this.boundingBox.maxZ,
                Blocks.air.getDefaultState(),
                Blocks.air.getDefaultState(),
                false
            );

            for (StructureBoundingBox var5 : this.roomsLinkedToTheRoom) {
                this.fillWithBlocks(
                    par0,
                    par2,
                    var5.minX,
                    var5.maxY - 2,
                    var5.minZ,
                    var5.maxX,
                    var5.maxY,
                    var5.maxZ,
                    Blocks.air.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
            }

            this.randomlyRareFillWithBlocks(
                par0,
                par2,
                this.boundingBox.minX,
                this.boundingBox.minY + 4,
                this.boundingBox.minZ,
                this.boundingBox.maxX,
                this.boundingBox.maxY,
                this.boundingBox.maxZ,
                Blocks.air.getDefaultState(),
                false
            );
            return true;
        }

        @Override
        public void func_181138_a(int par0, int par1, int par2) {
            super.func_181138_a(par0, par1, par2);

            for (StructureBoundingBox var5 : this.roomsLinkedToTheRoom) {
                var5.offset(par0, par1, par2);
            }
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
            NBTTagList var2 = new NBTTagList();

            for (StructureBoundingBox var4 : this.roomsLinkedToTheRoom) {
                var2.appendTag(var4.toNBTTagIntArray());
            }

            par0.setTag("Entrances", var2);
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
            NBTTagList var2 = par0.getTagList("Entrances", 11);

            for (int var3 = 0; var3 < var2.tagCount(); var3++) {
                this.roomsLinkedToTheRoom.add(new StructureBoundingBox(var2.getIntArrayAt(var3)));
            }
        }
    }

    public static class Stairs extends StructureComponent {
        public Stairs() {
        }

        public Stairs(int par0, Random par1, StructureBoundingBox par2, EnumFacing par3) {
            super(par0);
            this.coordBaseMode = par3;
            this.boundingBox = par2;
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
        }

        public static StructureBoundingBox func_175812_a(
            List<StructureComponent> par0, Random par1, int par2, int par3, int par4, EnumFacing par5
        ) {
            StructureBoundingBox var6 = new StructureBoundingBox(par2, par3 - 5, par4, par2, par3 + 2, par4);
            switch (par5) {
                case NORTH:
                    var6.maxX = par2 + 2;
                    var6.minZ = par4 - 8;
                    break;
                case SOUTH:
                    var6.maxX = par2 + 2;
                    var6.maxZ = par4 + 8;
                    break;
                case WEST:
                    var6.minX = par2 - 8;
                    var6.maxZ = par4 + 2;
                    break;
                case EAST:
                    var6.maxX = par2 + 8;
                    var6.maxZ = par4 + 2;
            }

            return StructureComponent.findIntersecting(par0, var6) != null ? null : var6;
        }

        @Override
        public void buildComponent(StructureComponent par0, List<StructureComponent> par1, Random par2) {
            int var4 = this.getComponentType();
            if (this.coordBaseMode != null) {
                switch (this.coordBaseMode) {
                    case NORTH:
                        StructureMineshaftPieces.func_175890_b(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX,
                            this.boundingBox.minY,
                            this.boundingBox.minZ - 1,
                            EnumFacing.NORTH,
                            var4
                        );
                        break;
                    case SOUTH:
                        StructureMineshaftPieces.func_175890_b(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX,
                            this.boundingBox.minY,
                            this.boundingBox.maxZ + 1,
                            EnumFacing.SOUTH,
                            var4
                        );
                        break;
                    case WEST:
                        StructureMineshaftPieces.func_175890_b(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.minX - 1,
                            this.boundingBox.minY,
                            this.boundingBox.minZ,
                            EnumFacing.WEST,
                            var4
                        );
                        break;
                    case EAST:
                        StructureMineshaftPieces.func_175890_b(
                            par0,
                            par1,
                            par2,
                            this.boundingBox.maxX + 1,
                            this.boundingBox.minY,
                            this.boundingBox.minZ,
                            EnumFacing.EAST,
                            var4
                        );
                }
            }
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.isLiquidInStructureBoundingBox(par0, par2)) {
                return false;
            }

            this.fillWithBlocks(
                par0, par2, 0, 5, 0, 2, 7, 1, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );
            this.fillWithBlocks(
                par0, par2, 0, 0, 7, 2, 2, 8, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
            );

            for (int var4 = 0; var4 < 5; var4++) {
                this.fillWithBlocks(
                    par0,
                    par2,
                    0,
                    5 - var4 - (var4 < 4 ? 1 : 0),
                    2 + var4,
                    2,
                    7 - var4,
                    2 + var4,
                    Blocks.air.getDefaultState(),
                    Blocks.air.getDefaultState(),
                    false
                );
            }

            return true;
        }
    }
}
