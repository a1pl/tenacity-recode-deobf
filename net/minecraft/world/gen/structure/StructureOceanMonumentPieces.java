package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockPrismarine;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class StructureOceanMonumentPieces {
    public static void registerOceanMonumentPieces() {
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.MonumentBuilding.class, "OMB");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.MonumentCoreRoom.class, "OMCR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleXRoom.class, "OMDXR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleXYRoom.class, "OMDXYR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleYRoom.class, "OMDYR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleYZRoom.class, "OMDYZR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.DoubleZRoom.class, "OMDZR");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.EntryRoom.class, "OMEntry");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.Penthouse.class, "OMPenthouse");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.SimpleRoom.class, "OMSimple");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonumentPieces.SimpleTopRoom.class, "OMSimpleT");
    }

    public static class DoubleXRoom extends StructureOceanMonumentPieces.Piece {
        public DoubleXRoom() {
        }

        public DoubleXRoom(EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2) {
            super(1, par0, par1, 2, 1, 1);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            StructureOceanMonumentPieces.RoomDefinition var4 = this.field_175830_k.field_175965_b[EnumFacing.EAST
                .getIndex()];
            StructureOceanMonumentPieces.RoomDefinition var5 = this.field_175830_k;
            if (this.field_175830_k.field_175967_a / 25 > 0) {
                this.func_175821_a(par0, par2, 8, 0, var4.field_175966_c[EnumFacing.DOWN.getIndex()]);
                this.func_175821_a(par0, par2, 0, 0, var5.field_175966_c[EnumFacing.DOWN.getIndex()]);
            }

            if (var5.field_175965_b[EnumFacing.UP.getIndex()] == null) {
                this.func_175819_a(par0, par2, 1, 4, 1, 7, 4, 6, field_175828_a);
            }

            if (var4.field_175965_b[EnumFacing.UP.getIndex()] == null) {
                this.func_175819_a(par0, par2, 8, 4, 1, 14, 4, 6, field_175828_a);
            }

            this.fillWithBlocks(par0, par2, 0, 3, 0, 0, 3, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 15, 3, 0, 15, 3, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 3, 0, 15, 3, 0, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 3, 7, 14, 3, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 0, 2, 0, 0, 2, 7, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 15, 2, 0, 15, 2, 7, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 1, 2, 0, 15, 2, 0, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 1, 2, 7, 14, 2, 7, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 0, 1, 0, 0, 1, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 15, 1, 0, 15, 1, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 1, 0, 15, 1, 0, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 1, 7, 14, 1, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 1, 0, 10, 1, 4, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 6, 2, 0, 9, 2, 3, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 5, 3, 0, 10, 3, 4, field_175826_b, field_175826_b, false);
            this.setBlockState(par0, field_175825_e, 6, 2, 3, par2);
            this.setBlockState(par0, field_175825_e, 9, 2, 3, par2);
            if (var5.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 1, 0, 4, 2, 0, false);
            }

            if (var5.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 1, 7, 4, 2, 7, false);
            }

            if (var5.field_175966_c[EnumFacing.WEST.getIndex()]) {
                this.func_181655_a(par0, par2, 0, 1, 3, 0, 2, 4, false);
            }

            if (var4.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                this.func_181655_a(par0, par2, 11, 1, 0, 12, 2, 0, false);
            }

            if (var4.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                this.func_181655_a(par0, par2, 11, 1, 7, 12, 2, 7, false);
            }

            if (var4.field_175966_c[EnumFacing.EAST.getIndex()]) {
                this.func_181655_a(par0, par2, 15, 1, 3, 15, 2, 4, false);
            }

            return true;
        }
    }

    public static class DoubleXYRoom extends StructureOceanMonumentPieces.Piece {
        public DoubleXYRoom() {
        }

        public DoubleXYRoom(EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2) {
            super(1, par0, par1, 2, 2, 1);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            StructureOceanMonumentPieces.RoomDefinition var4 = this.field_175830_k.field_175965_b[EnumFacing.EAST
                .getIndex()];
            StructureOceanMonumentPieces.RoomDefinition var5 = this.field_175830_k;
            StructureOceanMonumentPieces.RoomDefinition var6 = var5.field_175965_b[EnumFacing.UP.getIndex()];
            StructureOceanMonumentPieces.RoomDefinition var7 = var4.field_175965_b[EnumFacing.UP.getIndex()];
            if (this.field_175830_k.field_175967_a / 25 > 0) {
                this.func_175821_a(par0, par2, 8, 0, var4.field_175966_c[EnumFacing.DOWN.getIndex()]);
                this.func_175821_a(par0, par2, 0, 0, var5.field_175966_c[EnumFacing.DOWN.getIndex()]);
            }

            if (var6.field_175965_b[EnumFacing.UP.getIndex()] == null) {
                this.func_175819_a(par0, par2, 1, 8, 1, 7, 8, 6, field_175828_a);
            }

            if (var7.field_175965_b[EnumFacing.UP.getIndex()] == null) {
                this.func_175819_a(par0, par2, 8, 8, 1, 14, 8, 6, field_175828_a);
            }

            for (int var8 = 1; var8 <= 7; var8++) {
                IBlockState var9 = field_175826_b;
                if (var8 == 2 || var8 == 6) {
                    var9 = field_175828_a;
                }

                this.fillWithBlocks(par0, par2, 0, var8, 0, 0, var8, 7, var9, var9, false);
                this.fillWithBlocks(par0, par2, 15, var8, 0, 15, var8, 7, var9, var9, false);
                this.fillWithBlocks(par0, par2, 1, var8, 0, 15, var8, 0, var9, var9, false);
                this.fillWithBlocks(par0, par2, 1, var8, 7, 14, var8, 7, var9, var9, false);
            }

            this.fillWithBlocks(par0, par2, 2, 1, 3, 2, 7, 4, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 3, 1, 2, 4, 7, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 3, 1, 5, 4, 7, 5, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 13, 1, 3, 13, 7, 4, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 11, 1, 2, 12, 7, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 11, 1, 5, 12, 7, 5, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 1, 3, 5, 3, 4, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 10, 1, 3, 10, 3, 4, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 7, 2, 10, 7, 5, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 5, 2, 5, 7, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 10, 5, 2, 10, 7, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 5, 5, 5, 7, 5, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 10, 5, 5, 10, 7, 5, field_175826_b, field_175826_b, false);
            this.setBlockState(par0, field_175826_b, 6, 6, 2, par2);
            this.setBlockState(par0, field_175826_b, 9, 6, 2, par2);
            this.setBlockState(par0, field_175826_b, 6, 6, 5, par2);
            this.setBlockState(par0, field_175826_b, 9, 6, 5, par2);
            this.fillWithBlocks(par0, par2, 5, 4, 3, 6, 4, 4, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 9, 4, 3, 10, 4, 4, field_175826_b, field_175826_b, false);
            this.setBlockState(par0, field_175825_e, 5, 4, 2, par2);
            this.setBlockState(par0, field_175825_e, 5, 4, 5, par2);
            this.setBlockState(par0, field_175825_e, 10, 4, 2, par2);
            this.setBlockState(par0, field_175825_e, 10, 4, 5, par2);
            if (var5.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 1, 0, 4, 2, 0, false);
            }

            if (var5.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 1, 7, 4, 2, 7, false);
            }

            if (var5.field_175966_c[EnumFacing.WEST.getIndex()]) {
                this.func_181655_a(par0, par2, 0, 1, 3, 0, 2, 4, false);
            }

            if (var4.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                this.func_181655_a(par0, par2, 11, 1, 0, 12, 2, 0, false);
            }

            if (var4.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                this.func_181655_a(par0, par2, 11, 1, 7, 12, 2, 7, false);
            }

            if (var4.field_175966_c[EnumFacing.EAST.getIndex()]) {
                this.func_181655_a(par0, par2, 15, 1, 3, 15, 2, 4, false);
            }

            if (var6.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 5, 0, 4, 6, 0, false);
            }

            if (var6.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 5, 7, 4, 6, 7, false);
            }

            if (var6.field_175966_c[EnumFacing.WEST.getIndex()]) {
                this.func_181655_a(par0, par2, 0, 5, 3, 0, 6, 4, false);
            }

            if (var7.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                this.func_181655_a(par0, par2, 11, 5, 0, 12, 6, 0, false);
            }

            if (var7.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                this.func_181655_a(par0, par2, 11, 5, 7, 12, 6, 7, false);
            }

            if (var7.field_175966_c[EnumFacing.EAST.getIndex()]) {
                this.func_181655_a(par0, par2, 15, 5, 3, 15, 6, 4, false);
            }

            return true;
        }
    }

    public static class DoubleYRoom extends StructureOceanMonumentPieces.Piece {
        public DoubleYRoom() {
        }

        public DoubleYRoom(EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2) {
            super(1, par0, par1, 1, 2, 1);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_175830_k.field_175967_a / 25 > 0) {
                this.func_175821_a(par0, par2, 0, 0, this.field_175830_k.field_175966_c[EnumFacing.DOWN.getIndex()]);
            }

            StructureOceanMonumentPieces.RoomDefinition var4 = this.field_175830_k.field_175965_b[EnumFacing.UP
                .getIndex()];
            if (var4.field_175965_b[EnumFacing.UP.getIndex()] == null) {
                this.func_175819_a(par0, par2, 1, 8, 1, 6, 8, 6, field_175828_a);
            }

            this.fillWithBlocks(par0, par2, 0, 4, 0, 0, 4, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 7, 4, 0, 7, 4, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 4, 0, 6, 4, 0, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 4, 7, 6, 4, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 2, 4, 1, 2, 4, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 4, 2, 1, 4, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 4, 1, 5, 4, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 6, 4, 2, 6, 4, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 2, 4, 5, 2, 4, 6, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 4, 5, 1, 4, 5, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 4, 5, 5, 4, 6, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 6, 4, 5, 6, 4, 5, field_175826_b, field_175826_b, false);
            StructureOceanMonumentPieces.RoomDefinition var5 = this.field_175830_k;

            for (byte var6 = 1; var6 <= 5; var6 += 4) {
                byte var7 = 0;
                if (var5.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                    this.fillWithBlocks(
                        par0, par2, 2, var6, var7, 2, var6 + 2, var7, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, 5, var6, var7, 5, var6 + 2, var7, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, 3, var6 + 2, var7, 4, var6 + 2, var7, field_175826_b, field_175826_b, false
                    );
                } else {
                    this.fillWithBlocks(
                        par0, par2, 0, var6, var7, 7, var6 + 2, var7, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, 0, var6 + 1, var7, 7, var6 + 1, var7, field_175828_a, field_175828_a, false
                    );
                }

                var7 = 7;
                if (var5.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                    this.fillWithBlocks(
                        par0, par2, 2, var6, var7, 2, var6 + 2, var7, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, 5, var6, var7, 5, var6 + 2, var7, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, 3, var6 + 2, var7, 4, var6 + 2, var7, field_175826_b, field_175826_b, false
                    );
                } else {
                    this.fillWithBlocks(
                        par0, par2, 0, var6, var7, 7, var6 + 2, var7, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, 0, var6 + 1, var7, 7, var6 + 1, var7, field_175828_a, field_175828_a, false
                    );
                }

                byte var8 = 0;
                if (var5.field_175966_c[EnumFacing.WEST.getIndex()]) {
                    this.fillWithBlocks(
                        par0, par2, var8, var6, 2, var8, var6 + 2, 2, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, var8, var6, 5, var8, var6 + 2, 5, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, var8, var6 + 2, 3, var8, var6 + 2, 4, field_175826_b, field_175826_b, false
                    );
                } else {
                    this.fillWithBlocks(
                        par0, par2, var8, var6, 0, var8, var6 + 2, 7, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, var8, var6 + 1, 0, var8, var6 + 1, 7, field_175828_a, field_175828_a, false
                    );
                }

                var8 = 7;
                if (var5.field_175966_c[EnumFacing.EAST.getIndex()]) {
                    this.fillWithBlocks(
                        par0, par2, var8, var6, 2, var8, var6 + 2, 2, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, var8, var6, 5, var8, var6 + 2, 5, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, var8, var6 + 2, 3, var8, var6 + 2, 4, field_175826_b, field_175826_b, false
                    );
                } else {
                    this.fillWithBlocks(
                        par0, par2, var8, var6, 0, var8, var6 + 2, 7, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, var8, var6 + 1, 0, var8, var6 + 1, 7, field_175828_a, field_175828_a, false
                    );
                }

                var5 = var4;
            }

            return true;
        }
    }

    public static class DoubleYZRoom extends StructureOceanMonumentPieces.Piece {
        public DoubleYZRoom() {
        }

        public DoubleYZRoom(EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2) {
            super(1, par0, par1, 1, 2, 2);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            StructureOceanMonumentPieces.RoomDefinition var4 = this.field_175830_k.field_175965_b[EnumFacing.NORTH
                .getIndex()];
            StructureOceanMonumentPieces.RoomDefinition var5 = this.field_175830_k;
            StructureOceanMonumentPieces.RoomDefinition var6 = var4.field_175965_b[EnumFacing.UP.getIndex()];
            StructureOceanMonumentPieces.RoomDefinition var7 = var5.field_175965_b[EnumFacing.UP.getIndex()];
            if (this.field_175830_k.field_175967_a / 25 > 0) {
                this.func_175821_a(par0, par2, 0, 8, var4.field_175966_c[EnumFacing.DOWN.getIndex()]);
                this.func_175821_a(par0, par2, 0, 0, var5.field_175966_c[EnumFacing.DOWN.getIndex()]);
            }

            if (var7.field_175965_b[EnumFacing.UP.getIndex()] == null) {
                this.func_175819_a(par0, par2, 1, 8, 1, 6, 8, 7, field_175828_a);
            }

            if (var6.field_175965_b[EnumFacing.UP.getIndex()] == null) {
                this.func_175819_a(par0, par2, 1, 8, 8, 6, 8, 14, field_175828_a);
            }

            for (int var8 = 1; var8 <= 7; var8++) {
                IBlockState var9 = field_175826_b;
                if (var8 == 2 || var8 == 6) {
                    var9 = field_175828_a;
                }

                this.fillWithBlocks(par0, par2, 0, var8, 0, 0, var8, 15, var9, var9, false);
                this.fillWithBlocks(par0, par2, 7, var8, 0, 7, var8, 15, var9, var9, false);
                this.fillWithBlocks(par0, par2, 1, var8, 0, 6, var8, 0, var9, var9, false);
                this.fillWithBlocks(par0, par2, 1, var8, 15, 6, var8, 15, var9, var9, false);
            }

            for (int var10 = 1; var10 <= 7; var10++) {
                IBlockState var11 = field_175827_c;
                if (var10 == 2 || var10 == 6) {
                    var11 = field_175825_e;
                }

                this.fillWithBlocks(par0, par2, 3, var10, 7, 4, var10, 8, var11, var11, false);
            }

            if (var5.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 1, 0, 4, 2, 0, false);
            }

            if (var5.field_175966_c[EnumFacing.EAST.getIndex()]) {
                this.func_181655_a(par0, par2, 7, 1, 3, 7, 2, 4, false);
            }

            if (var5.field_175966_c[EnumFacing.WEST.getIndex()]) {
                this.func_181655_a(par0, par2, 0, 1, 3, 0, 2, 4, false);
            }

            if (var4.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 1, 15, 4, 2, 15, false);
            }

            if (var4.field_175966_c[EnumFacing.WEST.getIndex()]) {
                this.func_181655_a(par0, par2, 0, 1, 11, 0, 2, 12, false);
            }

            if (var4.field_175966_c[EnumFacing.EAST.getIndex()]) {
                this.func_181655_a(par0, par2, 7, 1, 11, 7, 2, 12, false);
            }

            if (var7.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 5, 0, 4, 6, 0, false);
            }

            if (var7.field_175966_c[EnumFacing.EAST.getIndex()]) {
                this.func_181655_a(par0, par2, 7, 5, 3, 7, 6, 4, false);
                this.fillWithBlocks(par0, par2, 5, 4, 2, 6, 4, 5, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 6, 1, 2, 6, 3, 2, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 6, 1, 5, 6, 3, 5, field_175826_b, field_175826_b, false);
            }

            if (var7.field_175966_c[EnumFacing.WEST.getIndex()]) {
                this.func_181655_a(par0, par2, 0, 5, 3, 0, 6, 4, false);
                this.fillWithBlocks(par0, par2, 1, 4, 2, 2, 4, 5, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 1, 1, 2, 1, 3, 2, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 1, 1, 5, 1, 3, 5, field_175826_b, field_175826_b, false);
            }

            if (var6.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 5, 15, 4, 6, 15, false);
            }

            if (var6.field_175966_c[EnumFacing.WEST.getIndex()]) {
                this.func_181655_a(par0, par2, 0, 5, 11, 0, 6, 12, false);
                this.fillWithBlocks(par0, par2, 1, 4, 10, 2, 4, 13, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 1, 1, 10, 1, 3, 10, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 1, 1, 13, 1, 3, 13, field_175826_b, field_175826_b, false);
            }

            if (var6.field_175966_c[EnumFacing.EAST.getIndex()]) {
                this.func_181655_a(par0, par2, 7, 5, 11, 7, 6, 12, false);
                this.fillWithBlocks(par0, par2, 5, 4, 10, 6, 4, 13, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 6, 1, 10, 6, 3, 10, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 6, 1, 13, 6, 3, 13, field_175826_b, field_175826_b, false);
            }

            return true;
        }
    }

    public static class DoubleZRoom extends StructureOceanMonumentPieces.Piece {
        public DoubleZRoom() {
        }

        public DoubleZRoom(EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2) {
            super(1, par0, par1, 1, 1, 2);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            StructureOceanMonumentPieces.RoomDefinition var4 = this.field_175830_k.field_175965_b[EnumFacing.NORTH
                .getIndex()];
            StructureOceanMonumentPieces.RoomDefinition var5 = this.field_175830_k;
            if (this.field_175830_k.field_175967_a / 25 > 0) {
                this.func_175821_a(par0, par2, 0, 8, var4.field_175966_c[EnumFacing.DOWN.getIndex()]);
                this.func_175821_a(par0, par2, 0, 0, var5.field_175966_c[EnumFacing.DOWN.getIndex()]);
            }

            if (var5.field_175965_b[EnumFacing.UP.getIndex()] == null) {
                this.func_175819_a(par0, par2, 1, 4, 1, 6, 4, 7, field_175828_a);
            }

            if (var4.field_175965_b[EnumFacing.UP.getIndex()] == null) {
                this.func_175819_a(par0, par2, 1, 4, 8, 6, 4, 14, field_175828_a);
            }

            this.fillWithBlocks(par0, par2, 0, 3, 0, 0, 3, 15, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 7, 3, 0, 7, 3, 15, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 3, 0, 7, 3, 0, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 3, 15, 6, 3, 15, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 0, 2, 0, 0, 2, 15, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 7, 2, 0, 7, 2, 15, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 1, 2, 0, 7, 2, 0, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 1, 2, 15, 6, 2, 15, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 0, 1, 0, 0, 1, 15, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 7, 1, 0, 7, 1, 15, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 1, 0, 7, 1, 0, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 1, 15, 6, 1, 15, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 1, 1, 1, 1, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 6, 1, 1, 6, 1, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 3, 1, 1, 3, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 6, 3, 1, 6, 3, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 1, 13, 1, 1, 14, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 6, 1, 13, 6, 1, 14, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 3, 13, 1, 3, 14, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 6, 3, 13, 6, 3, 14, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 2, 1, 6, 2, 3, 6, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 1, 6, 5, 3, 6, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 2, 1, 9, 2, 3, 9, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 1, 9, 5, 3, 9, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 3, 2, 6, 4, 2, 6, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 3, 2, 9, 4, 2, 9, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 2, 2, 7, 2, 2, 8, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 2, 7, 5, 2, 8, field_175826_b, field_175826_b, false);
            this.setBlockState(par0, field_175825_e, 2, 2, 5, par2);
            this.setBlockState(par0, field_175825_e, 5, 2, 5, par2);
            this.setBlockState(par0, field_175825_e, 2, 2, 10, par2);
            this.setBlockState(par0, field_175825_e, 5, 2, 10, par2);
            this.setBlockState(par0, field_175826_b, 2, 3, 5, par2);
            this.setBlockState(par0, field_175826_b, 5, 3, 5, par2);
            this.setBlockState(par0, field_175826_b, 2, 3, 10, par2);
            this.setBlockState(par0, field_175826_b, 5, 3, 10, par2);
            if (var5.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 1, 0, 4, 2, 0, false);
            }

            if (var5.field_175966_c[EnumFacing.EAST.getIndex()]) {
                this.func_181655_a(par0, par2, 7, 1, 3, 7, 2, 4, false);
            }

            if (var5.field_175966_c[EnumFacing.WEST.getIndex()]) {
                this.func_181655_a(par0, par2, 0, 1, 3, 0, 2, 4, false);
            }

            if (var4.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 1, 15, 4, 2, 15, false);
            }

            if (var4.field_175966_c[EnumFacing.WEST.getIndex()]) {
                this.func_181655_a(par0, par2, 0, 1, 11, 0, 2, 12, false);
            }

            if (var4.field_175966_c[EnumFacing.EAST.getIndex()]) {
                this.func_181655_a(par0, par2, 7, 1, 11, 7, 2, 12, false);
            }

            return true;
        }
    }

    public static class EntryRoom extends StructureOceanMonumentPieces.Piece {
        public EntryRoom() {
        }

        public EntryRoom(EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1) {
            super(1, par0, par1, 1, 1, 1);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(par0, par2, 0, 3, 0, 2, 3, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 3, 0, 7, 3, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 0, 2, 0, 1, 2, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 6, 2, 0, 7, 2, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 0, 1, 0, 0, 1, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 7, 1, 0, 7, 1, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 0, 1, 7, 7, 3, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 1, 0, 2, 3, 0, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 1, 0, 6, 3, 0, field_175826_b, field_175826_b, false);
            if (this.field_175830_k.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 1, 7, 4, 2, 7, false);
            }

            if (this.field_175830_k.field_175966_c[EnumFacing.WEST.getIndex()]) {
                this.func_181655_a(par0, par2, 0, 1, 3, 1, 2, 4, false);
            }

            if (this.field_175830_k.field_175966_c[EnumFacing.EAST.getIndex()]) {
                this.func_181655_a(par0, par2, 6, 1, 3, 7, 2, 4, false);
            }

            return true;
        }
    }

    static class FitSimpleRoomHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
        private FitSimpleRoomHelper() {
        }

        @Override
        public boolean func_175969_a(StructureOceanMonumentPieces.RoomDefinition par0) {
            return true;
        }

        @Override
        public StructureOceanMonumentPieces.Piece func_175968_a(
            EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2
        ) {
            par1.field_175963_d = true;
            return new StructureOceanMonumentPieces.SimpleRoom(par0, par1, par2);
        }
    }

    static class FitSimpleRoomTopHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
        private FitSimpleRoomTopHelper() {
        }

        @Override
        public boolean func_175969_a(StructureOceanMonumentPieces.RoomDefinition par0) {
            return !par0.field_175966_c[EnumFacing.WEST.getIndex()]
                && !par0.field_175966_c[EnumFacing.EAST.getIndex()]
                && !par0.field_175966_c[EnumFacing.NORTH.getIndex()]
                && !par0.field_175966_c[EnumFacing.SOUTH.getIndex()]
                && !par0.field_175966_c[EnumFacing.UP.getIndex()];
        }

        @Override
        public StructureOceanMonumentPieces.Piece func_175968_a(
            EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2
        ) {
            par1.field_175963_d = true;
            return new StructureOceanMonumentPieces.SimpleTopRoom(par0, par1, par2);
        }
    }

    public static class MonumentBuilding extends StructureOceanMonumentPieces.Piece {
        private StructureOceanMonumentPieces.RoomDefinition field_175845_o;
        private StructureOceanMonumentPieces.RoomDefinition field_175844_p;
        private List<StructureOceanMonumentPieces.Piece> field_175843_q = Lists.newArrayList();

        public MonumentBuilding() {
        }

        public MonumentBuilding(Random par0, int par1, int par2, EnumFacing par3) {
            super(0);
            this.coordBaseMode = par3;
            switch (this.coordBaseMode) {
                case NORTH:
                case SOUTH:
                    this.boundingBox = new StructureBoundingBox(par1, 39, par2, par1 + 58 - 1, 61, par2 + 58 - 1);
                    break;
                default:
                    this.boundingBox = new StructureBoundingBox(par1, 39, par2, par1 + 58 - 1, 61, par2 + 58 - 1);
            }

            List var5 = this.func_175836_a(par0);
            this.field_175845_o.field_175963_d = true;
            this.field_175843_q
                .add(new StructureOceanMonumentPieces.EntryRoom(this.coordBaseMode, this.field_175845_o));
            this.field_175843_q
                .add(new StructureOceanMonumentPieces.MonumentCoreRoom(this.coordBaseMode, this.field_175844_p, par0));
            ArrayList var6 = Lists.newArrayList();
            var6.add(new StructureOceanMonumentPieces.XYDoubleRoomFitHelper());
            var6.add(new StructureOceanMonumentPieces.YZDoubleRoomFitHelper());
            var6.add(new StructureOceanMonumentPieces.ZDoubleRoomFitHelper());
            var6.add(new StructureOceanMonumentPieces.XDoubleRoomFitHelper());
            var6.add(new StructureOceanMonumentPieces.YDoubleRoomFitHelper());
            var6.add(new StructureOceanMonumentPieces.FitSimpleRoomTopHelper());
            var6.add(new StructureOceanMonumentPieces.FitSimpleRoomHelper());

            for (StructureOceanMonumentPieces.RoomDefinition var8 : var5) {
                if (!var8.field_175963_d && !var8.func_175961_b()) {
                    for (StructureOceanMonumentPieces.MonumentRoomFitHelper var10 : var6) {
                        if (var10.func_175969_a(var8)) {
                            this.field_175843_q.add(var10.func_175968_a(this.coordBaseMode, var8, par0));
                            break;
                        }
                    }
                }
            }

            int var14 = this.boundingBox.minY;
            int var15 = this.getXWithOffset(9, 22);
            int var16 = this.getZWithOffset(9, 22);

            for (StructureOceanMonumentPieces.Piece var11 : this.field_175843_q) {
                var11.getBoundingBox().offset(var15, var14, var16);
            }

            StructureBoundingBox var18 = StructureBoundingBox.func_175899_a(
                this.getXWithOffset(1, 1),
                this.getYWithOffset(1),
                this.getZWithOffset(1, 1),
                this.getXWithOffset(23, 21),
                this.getYWithOffset(8),
                this.getZWithOffset(23, 21)
            );
            StructureBoundingBox var19 = StructureBoundingBox.func_175899_a(
                this.getXWithOffset(34, 1),
                this.getYWithOffset(1),
                this.getZWithOffset(34, 1),
                this.getXWithOffset(56, 21),
                this.getYWithOffset(8),
                this.getZWithOffset(56, 21)
            );
            StructureBoundingBox var12 = StructureBoundingBox.func_175899_a(
                this.getXWithOffset(22, 22),
                this.getYWithOffset(13),
                this.getZWithOffset(22, 22),
                this.getXWithOffset(35, 35),
                this.getYWithOffset(17),
                this.getZWithOffset(35, 35)
            );
            int var13 = par0.nextInt();
            this.field_175843_q.add(new StructureOceanMonumentPieces.WingRoom(this.coordBaseMode, var18, var13++));
            this.field_175843_q.add(new StructureOceanMonumentPieces.WingRoom(this.coordBaseMode, var19, var13++));
            this.field_175843_q.add(new StructureOceanMonumentPieces.Penthouse(this.coordBaseMode, var12));
        }

        private List<StructureOceanMonumentPieces.RoomDefinition> func_175836_a(Random par0) {
            StructureOceanMonumentPieces.RoomDefinition[] var2 = new StructureOceanMonumentPieces.RoomDefinition[75];

            for (int var3 = 0; var3 < 5; var3++) {
                for (int var4 = 0; var4 < 4; var4++) {
                    byte var5 = 0;
                    int var6 = func_175820_a(var3, var5, var4);
                    var2[var6] = new StructureOceanMonumentPieces.RoomDefinition(var6);
                }
            }

            for (int var15 = 0; var15 < 5; var15++) {
                for (int var19 = 0; var19 < 4; var19++) {
                    byte var23 = 1;
                    int var27 = func_175820_a(var15, var23, var19);
                    var2[var27] = new StructureOceanMonumentPieces.RoomDefinition(var27);
                }
            }

            for (int var16 = 1; var16 < 4; var16++) {
                for (int var20 = 0; var20 < 2; var20++) {
                    byte var24 = 2;
                    int var28 = func_175820_a(var16, var24, var20);
                    var2[var28] = new StructureOceanMonumentPieces.RoomDefinition(var28);
                }
            }

            this.field_175845_o = var2[field_175823_g];

            for (int var17 = 0; var17 < 5; var17++) {
                for (int var21 = 0; var21 < 5; var21++) {
                    for (int var25 = 0; var25 < 3; var25++) {
                        int var29 = func_175820_a(var17, var25, var21);
                        if (var2[var29] != null) {
                            for (EnumFacing var10 : EnumFacing.values()) {
                                int var11 = var17 + var10.getFrontOffsetX();
                                int var12 = var25 + var10.getFrontOffsetY();
                                int var13 = var21 + var10.getFrontOffsetZ();
                                if (var11 >= 0 && var11 < 5 && var13 >= 0 && var13 < 5 && var12 >= 0 && var12 < 3) {
                                    int var14 = func_175820_a(var11, var12, var13);
                                    if (var2[var14] != null) {
                                        if (var13 != var21) {
                                            var2[var29].func_175957_a(var10.getOpposite(), var2[var14]);
                                        } else {
                                            var2[var29].func_175957_a(var10, var2[var14]);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            StructureOceanMonumentPieces.RoomDefinition var18;
            var2[field_175831_h]
                .func_175957_a(EnumFacing.UP, var18 = new StructureOceanMonumentPieces.RoomDefinition(1003));
            StructureOceanMonumentPieces.RoomDefinition var22;
            var2[field_175832_i]
                .func_175957_a(EnumFacing.SOUTH, var22 = new StructureOceanMonumentPieces.RoomDefinition(1001));
            StructureOceanMonumentPieces.RoomDefinition var26;
            var2[field_175829_j]
                .func_175957_a(EnumFacing.SOUTH, var26 = new StructureOceanMonumentPieces.RoomDefinition(1002));
            var18.field_175963_d = true;
            var22.field_175963_d = true;
            var26.field_175963_d = true;
            this.field_175845_o.field_175964_e = true;
            this.field_175844_p = var2[func_175820_a(par0.nextInt(4), 0, 2)];
            this.field_175844_p.field_175963_d = true;
            this.field_175844_p.field_175965_b[EnumFacing.EAST.getIndex()].field_175963_d = true;
            this.field_175844_p.field_175965_b[EnumFacing.NORTH.getIndex()].field_175963_d = true;
            this.field_175844_p.field_175965_b[EnumFacing.EAST.getIndex()].field_175965_b[EnumFacing.NORTH.getIndex()].field_175963_d = true;
            this.field_175844_p.field_175965_b[EnumFacing.UP.getIndex()].field_175963_d = true;
            this.field_175844_p.field_175965_b[EnumFacing.EAST.getIndex()].field_175965_b[EnumFacing.UP.getIndex()].field_175963_d = true;
            this.field_175844_p.field_175965_b[EnumFacing.NORTH.getIndex()].field_175965_b[EnumFacing.UP.getIndex()].field_175963_d = true;
            this.field_175844_p.field_175965_b[EnumFacing.EAST.getIndex()].field_175965_b[EnumFacing.NORTH.getIndex()].field_175965_b[EnumFacing.UP
                    .getIndex()]
                .field_175963_d = true;
            ArrayList var30 = Lists.newArrayList();

            for (StructureOceanMonumentPieces.RoomDefinition var37 : var2) {
                if (var37 != null) {
                    var37.func_175958_a();
                    var30.add(var37);
                }
            }

            var18.func_175958_a();
            Collections.shuffle(var30, par0);
            int var32 = 1;

            for (StructureOceanMonumentPieces.RoomDefinition var36 : var30) {
                int var38 = 0;
                int var39 = 0;

                while (var38 < 2 && var39 < 5) {
                    var39++;
                    int var40 = par0.nextInt(6);
                    if (var36.field_175966_c[var40]) {
                        int var41 = EnumFacing.getFront(var40).getOpposite().getIndex();
                        var36.field_175966_c[var40] = false;
                        var36.field_175965_b[var40].field_175966_c[var41] = false;
                        if (var36.func_175959_a(var32++) && var36.field_175965_b[var40].func_175959_a(var32++)) {
                            var38++;
                        } else {
                            var36.field_175966_c[var40] = true;
                            var36.field_175965_b[var40].field_175966_c[var41] = true;
                        }
                    }
                }
            }

            var30.add(var18);
            var30.add(var22);
            var30.add(var26);
            return var30;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            int var4 = Math.max(par0.getSeaLevel(), 64) - this.boundingBox.minY;
            this.func_181655_a(par0, par2, 0, 0, 0, 58, var4, 58, false);
            this.func_175840_a(false, 0, par0, par1, par2);
            this.func_175840_a(true, 33, par0, par1, par2);
            this.func_175839_b(par0, par1, par2);
            this.func_175837_c(par0, par1, par2);
            this.func_175841_d(par0, par1, par2);
            this.func_175835_e(par0, par1, par2);
            this.func_175842_f(par0, par1, par2);
            this.func_175838_g(par0, par1, par2);

            for (int var5 = 0; var5 < 7; var5++) {
                int var6 = 0;

                while (var6 < 7) {
                    if (var6 == 0 && var5 == 3) {
                        var6 = 6;
                    }

                    int var7 = var5 * 9;
                    int var8 = var6 * 9;

                    for (int var9 = 0; var9 < 4; var9++) {
                        for (int var10 = 0; var10 < 4; var10++) {
                            this.setBlockState(par0, field_175826_b, var7 + var9, 0, var8 + var10, par2);
                            this.replaceAirAndLiquidDownwards(par0, field_175826_b, var7 + var9, -1, var8 + var10, par2);
                        }
                    }

                    if (var5 != 0 && var5 != 6) {
                        var6 += 6;
                    } else {
                        var6++;
                    }
                }
            }

            for (int var11 = 0; var11 < 5; var11++) {
                this.func_181655_a(par0, par2, -1 - var11, 0 + var11 * 2, -1 - var11, -1 - var11, 23, 58 + var11, false);
                this.func_181655_a(par0, par2, 58 + var11, 0 + var11 * 2, -1 - var11, 58 + var11, 23, 58 + var11, false);
                this.func_181655_a(par0, par2, 0 - var11, 0 + var11 * 2, -1 - var11, 57 + var11, 23, -1 - var11, false);
                this.func_181655_a(par0, par2, 0 - var11, 0 + var11 * 2, 58 + var11, 57 + var11, 23, 58 + var11, false);
            }

            for (StructureOceanMonumentPieces.Piece var13 : this.field_175843_q) {
                if (var13.getBoundingBox().intersectsWith(par2)) {
                    var13.addComponentParts(par0, par1, par2);
                }
            }

            return true;
        }

        private void func_175840_a(boolean par0, int par1, World par2, Random par3, StructureBoundingBox par4) {
            byte var6 = 24;
            if (this.func_175818_a(par4, par1, 0, par1 + 23, 20)) {
                this.fillWithBlocks(par2, par4, par1 + 0, 0, 0, par1 + 24, 0, 20, field_175828_a, field_175828_a, false);
                this.func_181655_a(par2, par4, par1 + 0, 1, 0, par1 + 24, 10, 20, false);

                for (int var7 = 0; var7 < 4; var7++) {
                    this.fillWithBlocks(
                        par2,
                        par4,
                        par1 + var7,
                        var7 + 1,
                        var7,
                        par1 + var7,
                        var7 + 1,
                        20,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                    this.fillWithBlocks(
                        par2,
                        par4,
                        par1 + var7 + 7,
                        var7 + 5,
                        var7 + 7,
                        par1 + var7 + 7,
                        var7 + 5,
                        20,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                    this.fillWithBlocks(
                        par2,
                        par4,
                        par1 + 17 - var7,
                        var7 + 5,
                        var7 + 7,
                        par1 + 17 - var7,
                        var7 + 5,
                        20,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                    this.fillWithBlocks(
                        par2,
                        par4,
                        par1 + 24 - var7,
                        var7 + 1,
                        var7,
                        par1 + 24 - var7,
                        var7 + 1,
                        20,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                    this.fillWithBlocks(
                        par2,
                        par4,
                        par1 + var7 + 1,
                        var7 + 1,
                        var7,
                        par1 + 23 - var7,
                        var7 + 1,
                        var7,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                    this.fillWithBlocks(
                        par2,
                        par4,
                        par1 + var7 + 8,
                        var7 + 5,
                        var7 + 7,
                        par1 + 16 - var7,
                        var7 + 5,
                        var7 + 7,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }

                this.fillWithBlocks(par2, par4, par1 + 4, 4, 4, par1 + 6, 4, 20, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par2, par4, par1 + 7, 4, 4, par1 + 17, 4, 6, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(
                    par2, par4, par1 + 18, 4, 4, par1 + 20, 4, 20, field_175828_a, field_175828_a, false
                );
                this.fillWithBlocks(
                    par2, par4, par1 + 11, 8, 11, par1 + 13, 8, 20, field_175828_a, field_175828_a, false
                );
                this.setBlockState(par2, field_175824_d, par1 + 12, 9, 12, par4);
                this.setBlockState(par2, field_175824_d, par1 + 12, 9, 15, par4);
                this.setBlockState(par2, field_175824_d, par1 + 12, 9, 18, par4);
                int var11 = par0 ? par1 + 19 : par1 + 5;
                int var8 = par0 ? par1 + 5 : par1 + 19;

                for (byte var9 = 20; var9 >= 5; var9 -= 3) {
                    this.setBlockState(par2, field_175824_d, var11, 5, var9, par4);
                }

                for (byte var12 = 19; var12 >= 7; var12 -= 3) {
                    this.setBlockState(par2, field_175824_d, var8, 5, var12, par4);
                }

                for (int var13 = 0; var13 < 4; var13++) {
                    int var10 = par0 ? par1 + (24 - (17 - var13 * 3)) : par1 + 17 - var13 * 3;
                    this.setBlockState(par2, field_175824_d, var10, 5, 5, par4);
                }

                this.setBlockState(par2, field_175824_d, var8, 5, 5, par4);
                this.fillWithBlocks(
                    par2, par4, par1 + 11, 1, 12, par1 + 13, 7, 12, field_175828_a, field_175828_a, false
                );
                this.fillWithBlocks(
                    par2, par4, par1 + 12, 1, 11, par1 + 12, 7, 13, field_175828_a, field_175828_a, false
                );
            }
        }

        private void func_175839_b(World par0, Random par1, StructureBoundingBox par2) {
            if (this.func_175818_a(par2, 22, 5, 35, 17)) {
                this.func_181655_a(par0, par2, 25, 0, 0, 32, 8, 20, false);

                for (int var4 = 0; var4 < 4; var4++) {
                    this.fillWithBlocks(
                        par0, par2, 24, 2, 5 + var4 * 4, 24, 4, 5 + var4 * 4, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, 22, 4, 5 + var4 * 4, 23, 4, 5 + var4 * 4, field_175826_b, field_175826_b, false
                    );
                    this.setBlockState(par0, field_175826_b, 25, 5, 5 + var4 * 4, par2);
                    this.setBlockState(par0, field_175826_b, 26, 6, 5 + var4 * 4, par2);
                    this.setBlockState(par0, field_175825_e, 26, 5, 5 + var4 * 4, par2);
                    this.fillWithBlocks(
                        par0, par2, 33, 2, 5 + var4 * 4, 33, 4, 5 + var4 * 4, field_175826_b, field_175826_b, false
                    );
                    this.fillWithBlocks(
                        par0, par2, 34, 4, 5 + var4 * 4, 35, 4, 5 + var4 * 4, field_175826_b, field_175826_b, false
                    );
                    this.setBlockState(par0, field_175826_b, 32, 5, 5 + var4 * 4, par2);
                    this.setBlockState(par0, field_175826_b, 31, 6, 5 + var4 * 4, par2);
                    this.setBlockState(par0, field_175825_e, 31, 5, 5 + var4 * 4, par2);
                    this.fillWithBlocks(
                        par0, par2, 27, 6, 5 + var4 * 4, 30, 6, 5 + var4 * 4, field_175828_a, field_175828_a, false
                    );
                }
            }
        }

        private void func_175837_c(World par0, Random par1, StructureBoundingBox par2) {
            if (this.func_175818_a(par2, 15, 20, 42, 21)) {
                this.fillWithBlocks(par0, par2, 15, 0, 21, 42, 0, 21, field_175828_a, field_175828_a, false);
                this.func_181655_a(par0, par2, 26, 1, 21, 31, 3, 21, false);
                this.fillWithBlocks(par0, par2, 21, 12, 21, 36, 12, 21, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 17, 11, 21, 40, 11, 21, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 16, 10, 21, 41, 10, 21, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 15, 7, 21, 42, 9, 21, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 16, 6, 21, 41, 6, 21, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 17, 5, 21, 40, 5, 21, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 21, 4, 21, 36, 4, 21, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 22, 3, 21, 26, 3, 21, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 31, 3, 21, 35, 3, 21, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 23, 2, 21, 25, 2, 21, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 32, 2, 21, 34, 2, 21, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 28, 4, 20, 29, 4, 21, field_175826_b, field_175826_b, false);
                this.setBlockState(par0, field_175826_b, 27, 3, 21, par2);
                this.setBlockState(par0, field_175826_b, 30, 3, 21, par2);
                this.setBlockState(par0, field_175826_b, 26, 2, 21, par2);
                this.setBlockState(par0, field_175826_b, 31, 2, 21, par2);
                this.setBlockState(par0, field_175826_b, 25, 1, 21, par2);
                this.setBlockState(par0, field_175826_b, 32, 1, 21, par2);

                for (int var4 = 0; var4 < 7; var4++) {
                    this.setBlockState(par0, field_175827_c, 28 - var4, 6 + var4, 21, par2);
                    this.setBlockState(par0, field_175827_c, 29 + var4, 6 + var4, 21, par2);
                }

                for (int var5 = 0; var5 < 4; var5++) {
                    this.setBlockState(par0, field_175827_c, 28 - var5, 9 + var5, 21, par2);
                    this.setBlockState(par0, field_175827_c, 29 + var5, 9 + var5, 21, par2);
                }

                this.setBlockState(par0, field_175827_c, 28, 12, 21, par2);
                this.setBlockState(par0, field_175827_c, 29, 12, 21, par2);

                for (int var6 = 0; var6 < 3; var6++) {
                    this.setBlockState(par0, field_175827_c, 22 - var6 * 2, 8, 21, par2);
                    this.setBlockState(par0, field_175827_c, 22 - var6 * 2, 9, 21, par2);
                    this.setBlockState(par0, field_175827_c, 35 + var6 * 2, 8, 21, par2);
                    this.setBlockState(par0, field_175827_c, 35 + var6 * 2, 9, 21, par2);
                }

                this.func_181655_a(par0, par2, 15, 13, 21, 42, 15, 21, false);
                this.func_181655_a(par0, par2, 15, 1, 21, 15, 6, 21, false);
                this.func_181655_a(par0, par2, 16, 1, 21, 16, 5, 21, false);
                this.func_181655_a(par0, par2, 17, 1, 21, 20, 4, 21, false);
                this.func_181655_a(par0, par2, 21, 1, 21, 21, 3, 21, false);
                this.func_181655_a(par0, par2, 22, 1, 21, 22, 2, 21, false);
                this.func_181655_a(par0, par2, 23, 1, 21, 24, 1, 21, false);
                this.func_181655_a(par0, par2, 42, 1, 21, 42, 6, 21, false);
                this.func_181655_a(par0, par2, 41, 1, 21, 41, 5, 21, false);
                this.func_181655_a(par0, par2, 37, 1, 21, 40, 4, 21, false);
                this.func_181655_a(par0, par2, 36, 1, 21, 36, 3, 21, false);
                this.func_181655_a(par0, par2, 33, 1, 21, 34, 1, 21, false);
                this.func_181655_a(par0, par2, 35, 1, 21, 35, 2, 21, false);
            }
        }

        private void func_175841_d(World par0, Random par1, StructureBoundingBox par2) {
            if (this.func_175818_a(par2, 21, 21, 36, 36)) {
                this.fillWithBlocks(par0, par2, 21, 0, 22, 36, 0, 36, field_175828_a, field_175828_a, false);
                this.func_181655_a(par0, par2, 21, 1, 22, 36, 23, 36, false);

                for (int var4 = 0; var4 < 4; var4++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        21 + var4,
                        13 + var4,
                        21 + var4,
                        36 - var4,
                        13 + var4,
                        21 + var4,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                    this.fillWithBlocks(
                        par0,
                        par2,
                        21 + var4,
                        13 + var4,
                        36 - var4,
                        36 - var4,
                        13 + var4,
                        36 - var4,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                    this.fillWithBlocks(
                        par0,
                        par2,
                        21 + var4,
                        13 + var4,
                        22 + var4,
                        21 + var4,
                        13 + var4,
                        35 - var4,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                    this.fillWithBlocks(
                        par0,
                        par2,
                        36 - var4,
                        13 + var4,
                        22 + var4,
                        36 - var4,
                        13 + var4,
                        35 - var4,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }

                this.fillWithBlocks(par0, par2, 25, 16, 25, 32, 16, 32, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 25, 17, 25, 25, 19, 25, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 32, 17, 25, 32, 19, 25, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 25, 17, 32, 25, 19, 32, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 32, 17, 32, 32, 19, 32, field_175826_b, field_175826_b, false);
                this.setBlockState(par0, field_175826_b, 26, 20, 26, par2);
                this.setBlockState(par0, field_175826_b, 27, 21, 27, par2);
                this.setBlockState(par0, field_175825_e, 27, 20, 27, par2);
                this.setBlockState(par0, field_175826_b, 26, 20, 31, par2);
                this.setBlockState(par0, field_175826_b, 27, 21, 30, par2);
                this.setBlockState(par0, field_175825_e, 27, 20, 30, par2);
                this.setBlockState(par0, field_175826_b, 31, 20, 31, par2);
                this.setBlockState(par0, field_175826_b, 30, 21, 30, par2);
                this.setBlockState(par0, field_175825_e, 30, 20, 30, par2);
                this.setBlockState(par0, field_175826_b, 31, 20, 26, par2);
                this.setBlockState(par0, field_175826_b, 30, 21, 27, par2);
                this.setBlockState(par0, field_175825_e, 30, 20, 27, par2);
                this.fillWithBlocks(par0, par2, 28, 21, 27, 29, 21, 27, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 27, 21, 28, 27, 21, 29, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 28, 21, 30, 29, 21, 30, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 30, 21, 28, 30, 21, 29, field_175828_a, field_175828_a, false);
            }
        }

        private void func_175835_e(World par0, Random par1, StructureBoundingBox par2) {
            if (this.func_175818_a(par2, 0, 21, 6, 58)) {
                this.fillWithBlocks(par0, par2, 0, 0, 21, 6, 0, 57, field_175828_a, field_175828_a, false);
                this.func_181655_a(par0, par2, 0, 1, 21, 6, 7, 57, false);
                this.fillWithBlocks(par0, par2, 4, 4, 21, 6, 4, 53, field_175828_a, field_175828_a, false);

                for (int var4 = 0; var4 < 4; var4++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        var4,
                        var4 + 1,
                        21,
                        var4,
                        var4 + 1,
                        57 - var4,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }

                for (byte var5 = 23; var5 < 53; var5 += 3) {
                    this.setBlockState(par0, field_175824_d, 5, 5, var5, par2);
                }

                this.setBlockState(par0, field_175824_d, 5, 5, 52, par2);

                for (int var6 = 0; var6 < 4; var6++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        var6,
                        var6 + 1,
                        21,
                        var6,
                        var6 + 1,
                        57 - var6,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }

                this.fillWithBlocks(par0, par2, 4, 1, 52, 6, 3, 52, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 5, 1, 51, 5, 3, 53, field_175828_a, field_175828_a, false);
            }

            if (this.func_175818_a(par2, 51, 21, 58, 58)) {
                this.fillWithBlocks(par0, par2, 51, 0, 21, 57, 0, 57, field_175828_a, field_175828_a, false);
                this.func_181655_a(par0, par2, 51, 1, 21, 57, 7, 57, false);
                this.fillWithBlocks(par0, par2, 51, 4, 21, 53, 4, 53, field_175828_a, field_175828_a, false);

                for (int var7 = 0; var7 < 4; var7++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        57 - var7,
                        var7 + 1,
                        21,
                        57 - var7,
                        var7 + 1,
                        57 - var7,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }

                for (byte var8 = 23; var8 < 53; var8 += 3) {
                    this.setBlockState(par0, field_175824_d, 52, 5, var8, par2);
                }

                this.setBlockState(par0, field_175824_d, 52, 5, 52, par2);
                this.fillWithBlocks(par0, par2, 51, 1, 52, 53, 3, 52, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 52, 1, 51, 52, 3, 53, field_175828_a, field_175828_a, false);
            }

            if (this.func_175818_a(par2, 0, 51, 57, 57)) {
                this.fillWithBlocks(par0, par2, 7, 0, 51, 50, 0, 57, field_175828_a, field_175828_a, false);
                this.func_181655_a(par0, par2, 7, 1, 51, 50, 10, 57, false);

                for (int var9 = 0; var9 < 4; var9++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        var9 + 1,
                        var9 + 1,
                        57 - var9,
                        56 - var9,
                        var9 + 1,
                        57 - var9,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }
            }
        }

        private void func_175842_f(World par0, Random par1, StructureBoundingBox par2) {
            if (this.func_175818_a(par2, 7, 21, 13, 50)) {
                this.fillWithBlocks(par0, par2, 7, 0, 21, 13, 0, 50, field_175828_a, field_175828_a, false);
                this.func_181655_a(par0, par2, 7, 1, 21, 13, 10, 50, false);
                this.fillWithBlocks(par0, par2, 11, 8, 21, 13, 8, 53, field_175828_a, field_175828_a, false);

                for (int var4 = 0; var4 < 4; var4++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        var4 + 7,
                        var4 + 5,
                        21,
                        var4 + 7,
                        var4 + 5,
                        54,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }

                for (byte var5 = 21; var5 <= 45; var5 += 3) {
                    this.setBlockState(par0, field_175824_d, 12, 9, var5, par2);
                }
            }

            if (this.func_175818_a(par2, 44, 21, 50, 54)) {
                this.fillWithBlocks(par0, par2, 44, 0, 21, 50, 0, 50, field_175828_a, field_175828_a, false);
                this.func_181655_a(par0, par2, 44, 1, 21, 50, 10, 50, false);
                this.fillWithBlocks(par0, par2, 44, 8, 21, 46, 8, 53, field_175828_a, field_175828_a, false);

                for (int var6 = 0; var6 < 4; var6++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        50 - var6,
                        var6 + 5,
                        21,
                        50 - var6,
                        var6 + 5,
                        54,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }

                for (byte var7 = 21; var7 <= 45; var7 += 3) {
                    this.setBlockState(par0, field_175824_d, 45, 9, var7, par2);
                }
            }

            if (this.func_175818_a(par2, 8, 44, 49, 54)) {
                this.fillWithBlocks(par0, par2, 14, 0, 44, 43, 0, 50, field_175828_a, field_175828_a, false);
                this.func_181655_a(par0, par2, 14, 1, 44, 43, 10, 50, false);

                for (byte var8 = 12; var8 <= 45; var8 += 3) {
                    this.setBlockState(par0, field_175824_d, var8, 9, 45, par2);
                    this.setBlockState(par0, field_175824_d, var8, 9, 52, par2);
                    if (var8 == 12 || var8 == 18 || var8 == 24 || var8 == 33 || var8 == 39 || var8 == 45) {
                        this.setBlockState(par0, field_175824_d, var8, 9, 47, par2);
                        this.setBlockState(par0, field_175824_d, var8, 9, 50, par2);
                        this.setBlockState(par0, field_175824_d, var8, 10, 45, par2);
                        this.setBlockState(par0, field_175824_d, var8, 10, 46, par2);
                        this.setBlockState(par0, field_175824_d, var8, 10, 51, par2);
                        this.setBlockState(par0, field_175824_d, var8, 10, 52, par2);
                        this.setBlockState(par0, field_175824_d, var8, 11, 47, par2);
                        this.setBlockState(par0, field_175824_d, var8, 11, 50, par2);
                        this.setBlockState(par0, field_175824_d, var8, 12, 48, par2);
                        this.setBlockState(par0, field_175824_d, var8, 12, 49, par2);
                    }
                }

                for (int var9 = 0; var9 < 3; var9++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        8 + var9,
                        5 + var9,
                        54,
                        49 - var9,
                        5 + var9,
                        54,
                        field_175828_a,
                        field_175828_a,
                        false
                    );
                }

                this.fillWithBlocks(par0, par2, 11, 8, 54, 46, 8, 54, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 14, 8, 44, 43, 8, 53, field_175828_a, field_175828_a, false);
            }
        }

        private void func_175838_g(World par0, Random par1, StructureBoundingBox par2) {
            if (this.func_175818_a(par2, 14, 21, 20, 43)) {
                this.fillWithBlocks(par0, par2, 14, 0, 21, 20, 0, 43, field_175828_a, field_175828_a, false);
                this.func_181655_a(par0, par2, 14, 1, 22, 20, 14, 43, false);
                this.fillWithBlocks(par0, par2, 18, 12, 22, 20, 12, 39, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 18, 12, 21, 20, 12, 21, field_175826_b, field_175826_b, false);

                for (int var4 = 0; var4 < 4; var4++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        var4 + 14,
                        var4 + 9,
                        21,
                        var4 + 14,
                        var4 + 9,
                        43 - var4,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }

                for (byte var5 = 23; var5 <= 39; var5 += 3) {
                    this.setBlockState(par0, field_175824_d, 19, 13, var5, par2);
                }
            }

            if (this.func_175818_a(par2, 37, 21, 43, 43)) {
                this.fillWithBlocks(par0, par2, 37, 0, 21, 43, 0, 43, field_175828_a, field_175828_a, false);
                this.func_181655_a(par0, par2, 37, 1, 22, 43, 14, 43, false);
                this.fillWithBlocks(par0, par2, 37, 12, 22, 39, 12, 39, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 37, 12, 21, 39, 12, 21, field_175826_b, field_175826_b, false);

                for (int var6 = 0; var6 < 4; var6++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        43 - var6,
                        var6 + 9,
                        21,
                        43 - var6,
                        var6 + 9,
                        43 - var6,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }

                for (byte var7 = 23; var7 <= 39; var7 += 3) {
                    this.setBlockState(par0, field_175824_d, 38, 13, var7, par2);
                }
            }

            if (this.func_175818_a(par2, 15, 37, 42, 43)) {
                this.fillWithBlocks(par0, par2, 21, 0, 37, 36, 0, 43, field_175828_a, field_175828_a, false);
                this.func_181655_a(par0, par2, 21, 1, 37, 36, 14, 43, false);
                this.fillWithBlocks(par0, par2, 21, 12, 37, 36, 12, 39, field_175828_a, field_175828_a, false);

                for (int var8 = 0; var8 < 4; var8++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        15 + var8,
                        var8 + 9,
                        43 - var8,
                        42 - var8,
                        var8 + 9,
                        43 - var8,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }

                for (byte var9 = 21; var9 <= 36; var9 += 3) {
                    this.setBlockState(par0, field_175824_d, var9, 13, 38, par2);
                }
            }
        }
    }

    public static class MonumentCoreRoom extends StructureOceanMonumentPieces.Piece {
        public MonumentCoreRoom() {
        }

        public MonumentCoreRoom(EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2) {
            super(1, par0, par1, 2, 2, 2);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.func_175819_a(par0, par2, 1, 8, 0, 14, 8, 14, field_175828_a);
            byte var4 = 7;
            IBlockState var5 = field_175826_b;
            this.fillWithBlocks(par0, par2, 0, var4, 0, 0, var4, 15, var5, var5, false);
            this.fillWithBlocks(par0, par2, 15, var4, 0, 15, var4, 15, var5, var5, false);
            this.fillWithBlocks(par0, par2, 1, var4, 0, 15, var4, 0, var5, var5, false);
            this.fillWithBlocks(par0, par2, 1, var4, 15, 14, var4, 15, var5, var5, false);

            for (int var7 = 1; var7 <= 6; var7++) {
                var5 = field_175826_b;
                if (var7 == 2 || var7 == 6) {
                    var5 = field_175828_a;
                }

                for (byte var6 = 0; var6 <= 15; var6 += 15) {
                    this.fillWithBlocks(par0, par2, var6, var7, 0, var6, var7, 1, var5, var5, false);
                    this.fillWithBlocks(par0, par2, var6, var7, 6, var6, var7, 9, var5, var5, false);
                    this.fillWithBlocks(par0, par2, var6, var7, 14, var6, var7, 15, var5, var5, false);
                }

                this.fillWithBlocks(par0, par2, 1, var7, 0, 1, var7, 0, var5, var5, false);
                this.fillWithBlocks(par0, par2, 6, var7, 0, 9, var7, 0, var5, var5, false);
                this.fillWithBlocks(par0, par2, 14, var7, 0, 14, var7, 0, var5, var5, false);
                this.fillWithBlocks(par0, par2, 1, var7, 15, 14, var7, 15, var5, var5, false);
            }

            this.fillWithBlocks(par0, par2, 6, 3, 6, 9, 6, 9, field_175827_c, field_175827_c, false);
            this.fillWithBlocks(
                par0,
                par2,
                7,
                4,
                7,
                8,
                5,
                8,
                Blocks.gold_block.getDefaultState(),
                Blocks.gold_block.getDefaultState(),
                false
            );

            for (byte var8 = 3; var8 <= 6; var8 += 3) {
                for (byte var10 = 6; var10 <= 9; var10 += 3) {
                    this.setBlockState(par0, field_175825_e, var10, var8, 6, par2);
                    this.setBlockState(par0, field_175825_e, var10, var8, 9, par2);
                }
            }

            this.fillWithBlocks(par0, par2, 5, 1, 6, 5, 2, 6, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 1, 9, 5, 2, 9, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 10, 1, 6, 10, 2, 6, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 10, 1, 9, 10, 2, 9, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 6, 1, 5, 6, 2, 5, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 9, 1, 5, 9, 2, 5, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 6, 1, 10, 6, 2, 10, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 9, 1, 10, 9, 2, 10, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 2, 5, 5, 6, 5, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 2, 10, 5, 6, 10, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 10, 2, 5, 10, 6, 5, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 10, 2, 10, 10, 6, 10, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 7, 1, 5, 7, 6, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 10, 7, 1, 10, 7, 6, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 5, 7, 9, 5, 7, 14, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 10, 7, 9, 10, 7, 14, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 7, 5, 6, 7, 5, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 7, 10, 6, 7, 10, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 9, 7, 5, 14, 7, 5, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 9, 7, 10, 14, 7, 10, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 2, 1, 2, 2, 1, 3, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 3, 1, 2, 3, 1, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 13, 1, 2, 13, 1, 3, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 12, 1, 2, 12, 1, 2, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 2, 1, 12, 2, 1, 13, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 3, 1, 13, 3, 1, 13, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 13, 1, 12, 13, 1, 13, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 12, 1, 13, 12, 1, 13, field_175826_b, field_175826_b, false);
            return true;
        }
    }

    interface MonumentRoomFitHelper {
        boolean func_175969_a(StructureOceanMonumentPieces.RoomDefinition par0);

        StructureOceanMonumentPieces.Piece func_175968_a(
            EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2
        );
    }

    public static class Penthouse extends StructureOceanMonumentPieces.Piece {
        public Penthouse() {
        }

        public Penthouse(EnumFacing par0, StructureBoundingBox par1) {
            super(par0, par1);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            this.fillWithBlocks(par0, par2, 2, -1, 2, 11, -1, 11, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 0, -1, 0, 1, -1, 11, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 12, -1, 0, 13, -1, 11, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 2, -1, 0, 11, -1, 1, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 2, -1, 12, 11, -1, 13, field_175828_a, field_175828_a, false);
            this.fillWithBlocks(par0, par2, 0, 0, 0, 0, 0, 13, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 13, 0, 0, 13, 0, 13, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 0, 0, 12, 0, 0, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 0, 13, 12, 0, 13, field_175826_b, field_175826_b, false);

            for (byte var4 = 2; var4 <= 11; var4 += 3) {
                this.setBlockState(par0, field_175825_e, 0, 0, var4, par2);
                this.setBlockState(par0, field_175825_e, 13, 0, var4, par2);
                this.setBlockState(par0, field_175825_e, var4, 0, 0, par2);
            }

            this.fillWithBlocks(par0, par2, 2, 0, 3, 4, 0, 9, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 9, 0, 3, 11, 0, 9, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 4, 0, 9, 9, 0, 11, field_175826_b, field_175826_b, false);
            this.setBlockState(par0, field_175826_b, 5, 0, 8, par2);
            this.setBlockState(par0, field_175826_b, 8, 0, 8, par2);
            this.setBlockState(par0, field_175826_b, 10, 0, 10, par2);
            this.setBlockState(par0, field_175826_b, 3, 0, 10, par2);
            this.fillWithBlocks(par0, par2, 3, 0, 3, 3, 0, 7, field_175827_c, field_175827_c, false);
            this.fillWithBlocks(par0, par2, 10, 0, 3, 10, 0, 7, field_175827_c, field_175827_c, false);
            this.fillWithBlocks(par0, par2, 6, 0, 10, 7, 0, 10, field_175827_c, field_175827_c, false);
            byte var7 = 3;

            for (int var5 = 0; var5 < 2; var5++) {
                for (byte var6 = 2; var6 <= 8; var6 += 3) {
                    this.fillWithBlocks(par0, par2, var7, 0, var6, var7, 2, var6, field_175826_b, field_175826_b, false);
                }

                var7 = 10;
            }

            this.fillWithBlocks(par0, par2, 5, 0, 10, 5, 2, 10, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 8, 0, 10, 8, 2, 10, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 6, -1, 7, 7, -1, 8, field_175827_c, field_175827_c, false);
            this.func_181655_a(par0, par2, 6, -1, 3, 7, -1, 4, false);
            this.func_175817_a(par0, par2, 6, 1, 6);
            return true;
        }
    }

    public abstract static class Piece extends StructureComponent {
        protected static final IBlockState field_175828_a = Blocks.prismarine
            .getStateFromMeta(BlockPrismarine.ROUGH_META);
        protected static final IBlockState field_175826_b = Blocks.prismarine
            .getStateFromMeta(BlockPrismarine.BRICKS_META);
        protected static final IBlockState field_175827_c = Blocks.prismarine
            .getStateFromMeta(BlockPrismarine.DARK_META);
        protected static final IBlockState field_175824_d = field_175826_b;
        protected static final IBlockState field_175825_e = Blocks.sea_lantern.getDefaultState();
        protected static final IBlockState field_175822_f = Blocks.water.getDefaultState();
        protected static final int field_175823_g = func_175820_a(2, 0, 0);
        protected static final int field_175831_h = func_175820_a(2, 2, 0);
        protected static final int field_175832_i = func_175820_a(0, 1, 0);
        protected static final int field_175829_j = func_175820_a(4, 1, 0);
        protected StructureOceanMonumentPieces.RoomDefinition field_175830_k;

        protected static final int func_175820_a(int par0, int par1, int par2) {
            return par1 * 25 + par2 * 5 + par0;
        }

        public Piece() {
            super(0);
        }

        public Piece(int par0) {
            super(par0);
        }

        public Piece(EnumFacing par0, StructureBoundingBox par1) {
            super(1);
            this.coordBaseMode = par0;
            this.boundingBox = par1;
        }

        protected Piece(
            int par0, EnumFacing par1, StructureOceanMonumentPieces.RoomDefinition par2, int par3, int par4, int par5
        ) {
            super(par0);
            this.coordBaseMode = par1;
            this.field_175830_k = par2;
            int var7 = par2.field_175967_a;
            int var8 = var7 % 5;
            int var9 = var7 / 5 % 5;
            int var10 = var7 / 25;
            if (par1 != EnumFacing.NORTH && par1 != EnumFacing.SOUTH) {
                this.boundingBox = new StructureBoundingBox(0, 0, 0, par5 * 8 - 1, par4 * 4 - 1, par3 * 8 - 1);
            } else {
                this.boundingBox = new StructureBoundingBox(0, 0, 0, par3 * 8 - 1, par4 * 4 - 1, par5 * 8 - 1);
            }

            switch (par1) {
                case NORTH:
                    this.boundingBox.offset(var8 * 8, var10 * 4, -(var9 + par5) * 8 + 1);
                    break;
                case SOUTH:
                    this.boundingBox.offset(var8 * 8, var10 * 4, var9 * 8);
                    break;
                case WEST:
                    this.boundingBox.offset(-(var9 + par5) * 8 + 1, var10 * 4, var8 * 8);
                    break;
                default:
                    this.boundingBox.offset(var9 * 8, var10 * 4, var8 * 8);
            }
        }

        @Override
        protected void writeStructureToNBT(NBTTagCompound par0) {
        }

        @Override
        protected void readStructureFromNBT(NBTTagCompound par0) {
        }

        protected void func_181655_a(
            World par0,
            StructureBoundingBox par1,
            int par2,
            int par3,
            int par4,
            int par5,
            int par6,
            int par7,
            boolean par8
        ) {
            for (int var10 = par3; var10 <= par6; var10++) {
                for (int var11 = par2; var11 <= par5; var11++) {
                    for (int var12 = par4; var12 <= par7; var12++) {
                        if (!par8
                            || this.getBlockStateFromPos(par0, var11, var10, var12, par1).getBlock().getMaterial()
                                != Material.air) {
                            if (this.getYWithOffset(var10) >= par0.getSeaLevel()) {
                                this.setBlockState(par0, Blocks.air.getDefaultState(), var11, var10, var12, par1);
                            } else {
                                this.setBlockState(par0, field_175822_f, var11, var10, var12, par1);
                            }
                        }
                    }
                }
            }
        }

        protected void func_175821_a(World par0, StructureBoundingBox par1, int par2, int par3, boolean par4) {
            if (par4) {
                this.fillWithBlocks(
                    par0, par1, par2 + 0, 0, par3 + 0, par2 + 2, 0, par3 + 8 - 1, field_175828_a, field_175828_a, false
                );
                this.fillWithBlocks(
                    par0,
                    par1,
                    par2 + 5,
                    0,
                    par3 + 0,
                    par2 + 8 - 1,
                    0,
                    par3 + 8 - 1,
                    field_175828_a,
                    field_175828_a,
                    false
                );
                this.fillWithBlocks(
                    par0, par1, par2 + 3, 0, par3 + 0, par2 + 4, 0, par3 + 2, field_175828_a, field_175828_a, false
                );
                this.fillWithBlocks(
                    par0, par1, par2 + 3, 0, par3 + 5, par2 + 4, 0, par3 + 8 - 1, field_175828_a, field_175828_a, false
                );
                this.fillWithBlocks(
                    par0, par1, par2 + 3, 0, par3 + 2, par2 + 4, 0, par3 + 2, field_175826_b, field_175826_b, false
                );
                this.fillWithBlocks(
                    par0, par1, par2 + 3, 0, par3 + 5, par2 + 4, 0, par3 + 5, field_175826_b, field_175826_b, false
                );
                this.fillWithBlocks(
                    par0, par1, par2 + 2, 0, par3 + 3, par2 + 2, 0, par3 + 4, field_175826_b, field_175826_b, false
                );
                this.fillWithBlocks(
                    par0, par1, par2 + 5, 0, par3 + 3, par2 + 5, 0, par3 + 4, field_175826_b, field_175826_b, false
                );
            } else {
                this.fillWithBlocks(
                    par0,
                    par1,
                    par2 + 0,
                    0,
                    par3 + 0,
                    par2 + 8 - 1,
                    0,
                    par3 + 8 - 1,
                    field_175828_a,
                    field_175828_a,
                    false
                );
            }
        }

        protected void func_175819_a(
            World par0,
            StructureBoundingBox par1,
            int par2,
            int par3,
            int par4,
            int par5,
            int par6,
            int par7,
            IBlockState par8
        ) {
            for (int var10 = par3; var10 <= par6; var10++) {
                for (int var11 = par2; var11 <= par5; var11++) {
                    for (int var12 = par4; var12 <= par7; var12++) {
                        if (this.getBlockStateFromPos(par0, var11, var10, var12, par1) == field_175822_f) {
                            this.setBlockState(par0, par8, var11, var10, var12, par1);
                        }
                    }
                }
            }
        }

        protected boolean func_175818_a(StructureBoundingBox par0, int par1, int par2, int par3, int par4) {
            int var6 = this.getXWithOffset(par1, par2);
            int var7 = this.getZWithOffset(par1, par2);
            int var8 = this.getXWithOffset(par3, par4);
            int var9 = this.getZWithOffset(par3, par4);
            return par0.intersectsWith(
                Math.min(var6, var8), Math.min(var7, var9), Math.max(var6, var8), Math.max(var7, var9)
            );
        }

        protected boolean func_175817_a(World par0, StructureBoundingBox par1, int par2, int par3, int par4) {
            int var6 = this.getXWithOffset(par2, par4);
            int var7 = this.getYWithOffset(par3);
            int var8 = this.getZWithOffset(par2, par4);
            if (par1.isVecInside(new BlockPos(var6, var7, var8))) {
                EntityGuardian var9 = new EntityGuardian(par0);
                var9.setElder(true);
                var9.heal(var9.getMaxHealth());
                var9.setLocationAndAngles(var6 + 0.5, var7, var8 + 0.5, 0.0F, 0.0F);
                var9.onInitialSpawn(par0.getDifficultyForLocation(new BlockPos(var9)), (IEntityLivingData)null);
                par0.spawnEntityInWorld(var9);
                return true;
            } else {
                return false;
            }
        }
    }

    static class RoomDefinition {
        int field_175967_a;
        StructureOceanMonumentPieces.RoomDefinition[] field_175965_b = new StructureOceanMonumentPieces.RoomDefinition[6];
        boolean[] field_175966_c = new boolean[6];
        boolean field_175963_d;
        boolean field_175964_e;
        int field_175962_f;

        public RoomDefinition(int par0) {
            this.field_175967_a = par0;
        }

        public void func_175957_a(EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1) {
            this.field_175965_b[par0.getIndex()] = par1;
            par1.field_175965_b[par0.getOpposite().getIndex()] = this;
        }

        public void func_175958_a() {
            for (int var1 = 0; var1 < 6; var1++) {
                this.field_175966_c[var1] = this.field_175965_b[var1] != null;
            }
        }

        public boolean func_175959_a(int par0) {
            if (this.field_175964_e) {
                return true;
            }

            this.field_175962_f = par0;

            for (int var2 = 0; var2 < 6; var2++) {
                if (this.field_175965_b[var2] != null
                    && this.field_175966_c[var2]
                    && this.field_175965_b[var2].field_175962_f != par0
                    && this.field_175965_b[var2].func_175959_a(par0)) {
                    return true;
                }
            }

            return false;
        }

        public boolean func_175961_b() {
            return this.field_175967_a >= 75;
        }

        public int func_175960_c() {
            int var1 = 0;

            for (int var2 = 0; var2 < 6; var2++) {
                if (this.field_175966_c[var2]) {
                    var1++;
                }
            }

            return var1;
        }
    }

    public static class SimpleRoom extends StructureOceanMonumentPieces.Piece {
        private int field_175833_o;

        public SimpleRoom() {
        }

        public SimpleRoom(EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2) {
            super(1, par0, par1, 1, 1, 1);
            this.field_175833_o = par2.nextInt(3);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_175830_k.field_175967_a / 25 > 0) {
                this.func_175821_a(par0, par2, 0, 0, this.field_175830_k.field_175966_c[EnumFacing.DOWN.getIndex()]);
            }

            if (this.field_175830_k.field_175965_b[EnumFacing.UP.getIndex()] == null) {
                this.func_175819_a(par0, par2, 1, 4, 1, 6, 4, 6, field_175828_a);
            }

            boolean var4 = this.field_175833_o != 0
                && par1.nextBoolean()
                && !this.field_175830_k.field_175966_c[EnumFacing.DOWN.getIndex()]
                && !this.field_175830_k.field_175966_c[EnumFacing.UP.getIndex()]
                && this.field_175830_k.func_175960_c() > 1;
            if (this.field_175833_o == 0) {
                this.fillWithBlocks(par0, par2, 0, 1, 0, 2, 1, 2, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 0, 3, 0, 2, 3, 2, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 0, 2, 0, 0, 2, 2, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 1, 2, 0, 2, 2, 0, field_175828_a, field_175828_a, false);
                this.setBlockState(par0, field_175825_e, 1, 2, 1, par2);
                this.fillWithBlocks(par0, par2, 5, 1, 0, 7, 1, 2, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 5, 3, 0, 7, 3, 2, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 7, 2, 0, 7, 2, 2, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 5, 2, 0, 6, 2, 0, field_175828_a, field_175828_a, false);
                this.setBlockState(par0, field_175825_e, 6, 2, 1, par2);
                this.fillWithBlocks(par0, par2, 0, 1, 5, 2, 1, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 0, 3, 5, 2, 3, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 0, 2, 5, 0, 2, 7, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 1, 2, 7, 2, 2, 7, field_175828_a, field_175828_a, false);
                this.setBlockState(par0, field_175825_e, 1, 2, 6, par2);
                this.fillWithBlocks(par0, par2, 5, 1, 5, 7, 1, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 5, 3, 5, 7, 3, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 7, 2, 5, 7, 2, 7, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 5, 2, 7, 6, 2, 7, field_175828_a, field_175828_a, false);
                this.setBlockState(par0, field_175825_e, 6, 2, 6, par2);
                if (this.field_175830_k.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                    this.fillWithBlocks(par0, par2, 3, 3, 0, 4, 3, 0, field_175826_b, field_175826_b, false);
                } else {
                    this.fillWithBlocks(par0, par2, 3, 3, 0, 4, 3, 1, field_175826_b, field_175826_b, false);
                    this.fillWithBlocks(par0, par2, 3, 2, 0, 4, 2, 0, field_175828_a, field_175828_a, false);
                    this.fillWithBlocks(par0, par2, 3, 1, 0, 4, 1, 1, field_175826_b, field_175826_b, false);
                }

                if (this.field_175830_k.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                    this.fillWithBlocks(par0, par2, 3, 3, 7, 4, 3, 7, field_175826_b, field_175826_b, false);
                } else {
                    this.fillWithBlocks(par0, par2, 3, 3, 6, 4, 3, 7, field_175826_b, field_175826_b, false);
                    this.fillWithBlocks(par0, par2, 3, 2, 7, 4, 2, 7, field_175828_a, field_175828_a, false);
                    this.fillWithBlocks(par0, par2, 3, 1, 6, 4, 1, 7, field_175826_b, field_175826_b, false);
                }

                if (this.field_175830_k.field_175966_c[EnumFacing.WEST.getIndex()]) {
                    this.fillWithBlocks(par0, par2, 0, 3, 3, 0, 3, 4, field_175826_b, field_175826_b, false);
                } else {
                    this.fillWithBlocks(par0, par2, 0, 3, 3, 1, 3, 4, field_175826_b, field_175826_b, false);
                    this.fillWithBlocks(par0, par2, 0, 2, 3, 0, 2, 4, field_175828_a, field_175828_a, false);
                    this.fillWithBlocks(par0, par2, 0, 1, 3, 1, 1, 4, field_175826_b, field_175826_b, false);
                }

                if (this.field_175830_k.field_175966_c[EnumFacing.EAST.getIndex()]) {
                    this.fillWithBlocks(par0, par2, 7, 3, 3, 7, 3, 4, field_175826_b, field_175826_b, false);
                } else {
                    this.fillWithBlocks(par0, par2, 6, 3, 3, 7, 3, 4, field_175826_b, field_175826_b, false);
                    this.fillWithBlocks(par0, par2, 7, 2, 3, 7, 2, 4, field_175828_a, field_175828_a, false);
                    this.fillWithBlocks(par0, par2, 6, 1, 3, 7, 1, 4, field_175826_b, field_175826_b, false);
                }
            } else if (this.field_175833_o == 1) {
                this.fillWithBlocks(par0, par2, 2, 1, 2, 2, 3, 2, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 2, 1, 5, 2, 3, 5, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 5, 1, 5, 5, 3, 5, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 5, 1, 2, 5, 3, 2, field_175826_b, field_175826_b, false);
                this.setBlockState(par0, field_175825_e, 2, 2, 2, par2);
                this.setBlockState(par0, field_175825_e, 2, 2, 5, par2);
                this.setBlockState(par0, field_175825_e, 5, 2, 5, par2);
                this.setBlockState(par0, field_175825_e, 5, 2, 2, par2);
                this.fillWithBlocks(par0, par2, 0, 1, 0, 1, 3, 0, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 0, 1, 1, 0, 3, 1, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 0, 1, 7, 1, 3, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 0, 1, 6, 0, 3, 6, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 6, 1, 7, 7, 3, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 7, 1, 6, 7, 3, 6, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 6, 1, 0, 7, 3, 0, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 7, 1, 1, 7, 3, 1, field_175826_b, field_175826_b, false);
                this.setBlockState(par0, field_175828_a, 1, 2, 0, par2);
                this.setBlockState(par0, field_175828_a, 0, 2, 1, par2);
                this.setBlockState(par0, field_175828_a, 1, 2, 7, par2);
                this.setBlockState(par0, field_175828_a, 0, 2, 6, par2);
                this.setBlockState(par0, field_175828_a, 6, 2, 7, par2);
                this.setBlockState(par0, field_175828_a, 7, 2, 6, par2);
                this.setBlockState(par0, field_175828_a, 6, 2, 0, par2);
                this.setBlockState(par0, field_175828_a, 7, 2, 1, par2);
                if (!this.field_175830_k.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                    this.fillWithBlocks(par0, par2, 1, 3, 0, 6, 3, 0, field_175826_b, field_175826_b, false);
                    this.fillWithBlocks(par0, par2, 1, 2, 0, 6, 2, 0, field_175828_a, field_175828_a, false);
                    this.fillWithBlocks(par0, par2, 1, 1, 0, 6, 1, 0, field_175826_b, field_175826_b, false);
                }

                if (!this.field_175830_k.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                    this.fillWithBlocks(par0, par2, 1, 3, 7, 6, 3, 7, field_175826_b, field_175826_b, false);
                    this.fillWithBlocks(par0, par2, 1, 2, 7, 6, 2, 7, field_175828_a, field_175828_a, false);
                    this.fillWithBlocks(par0, par2, 1, 1, 7, 6, 1, 7, field_175826_b, field_175826_b, false);
                }

                if (!this.field_175830_k.field_175966_c[EnumFacing.WEST.getIndex()]) {
                    this.fillWithBlocks(par0, par2, 0, 3, 1, 0, 3, 6, field_175826_b, field_175826_b, false);
                    this.fillWithBlocks(par0, par2, 0, 2, 1, 0, 2, 6, field_175828_a, field_175828_a, false);
                    this.fillWithBlocks(par0, par2, 0, 1, 1, 0, 1, 6, field_175826_b, field_175826_b, false);
                }

                if (!this.field_175830_k.field_175966_c[EnumFacing.EAST.getIndex()]) {
                    this.fillWithBlocks(par0, par2, 7, 3, 1, 7, 3, 6, field_175826_b, field_175826_b, false);
                    this.fillWithBlocks(par0, par2, 7, 2, 1, 7, 2, 6, field_175828_a, field_175828_a, false);
                    this.fillWithBlocks(par0, par2, 7, 1, 1, 7, 1, 6, field_175826_b, field_175826_b, false);
                }
            } else if (this.field_175833_o == 2) {
                this.fillWithBlocks(par0, par2, 0, 1, 0, 0, 1, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 7, 1, 0, 7, 1, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 1, 1, 0, 6, 1, 0, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 1, 1, 7, 6, 1, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 0, 2, 0, 0, 2, 7, field_175827_c, field_175827_c, false);
                this.fillWithBlocks(par0, par2, 7, 2, 0, 7, 2, 7, field_175827_c, field_175827_c, false);
                this.fillWithBlocks(par0, par2, 1, 2, 0, 6, 2, 0, field_175827_c, field_175827_c, false);
                this.fillWithBlocks(par0, par2, 1, 2, 7, 6, 2, 7, field_175827_c, field_175827_c, false);
                this.fillWithBlocks(par0, par2, 0, 3, 0, 0, 3, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 7, 3, 0, 7, 3, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 1, 3, 0, 6, 3, 0, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 1, 3, 7, 6, 3, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 0, 1, 3, 0, 2, 4, field_175827_c, field_175827_c, false);
                this.fillWithBlocks(par0, par2, 7, 1, 3, 7, 2, 4, field_175827_c, field_175827_c, false);
                this.fillWithBlocks(par0, par2, 3, 1, 0, 4, 2, 0, field_175827_c, field_175827_c, false);
                this.fillWithBlocks(par0, par2, 3, 1, 7, 4, 2, 7, field_175827_c, field_175827_c, false);
                if (this.field_175830_k.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                    this.func_181655_a(par0, par2, 3, 1, 0, 4, 2, 0, false);
                }

                if (this.field_175830_k.field_175966_c[EnumFacing.NORTH.getIndex()]) {
                    this.func_181655_a(par0, par2, 3, 1, 7, 4, 2, 7, false);
                }

                if (this.field_175830_k.field_175966_c[EnumFacing.WEST.getIndex()]) {
                    this.func_181655_a(par0, par2, 0, 1, 3, 0, 2, 4, false);
                }

                if (this.field_175830_k.field_175966_c[EnumFacing.EAST.getIndex()]) {
                    this.func_181655_a(par0, par2, 7, 1, 3, 7, 2, 4, false);
                }
            }

            if (var4) {
                this.fillWithBlocks(par0, par2, 3, 1, 3, 4, 1, 4, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 3, 2, 3, 4, 2, 4, field_175828_a, field_175828_a, false);
                this.fillWithBlocks(par0, par2, 3, 3, 3, 4, 3, 4, field_175826_b, field_175826_b, false);
            }

            return true;
        }
    }

    public static class SimpleTopRoom extends StructureOceanMonumentPieces.Piece {
        public SimpleTopRoom() {
        }

        public SimpleTopRoom(EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2) {
            super(1, par0, par1, 1, 1, 1);
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_175830_k.field_175967_a / 25 > 0) {
                this.func_175821_a(par0, par2, 0, 0, this.field_175830_k.field_175966_c[EnumFacing.DOWN.getIndex()]);
            }

            if (this.field_175830_k.field_175965_b[EnumFacing.UP.getIndex()] == null) {
                this.func_175819_a(par0, par2, 1, 4, 1, 6, 4, 6, field_175828_a);
            }

            for (int var4 = 1; var4 <= 6; var4++) {
                for (int var5 = 1; var5 <= 6; var5++) {
                    if (par1.nextInt(3) != 0) {
                        int var6 = 2 + (par1.nextInt(4) == 0 ? 0 : 1);
                        this.fillWithBlocks(
                            par0,
                            par2,
                            var4,
                            var6,
                            var5,
                            var4,
                            3,
                            var5,
                            Blocks.sponge.getStateFromMeta(1),
                            Blocks.sponge.getStateFromMeta(1),
                            false
                        );
                    }
                }
            }

            this.fillWithBlocks(par0, par2, 0, 1, 0, 0, 1, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 7, 1, 0, 7, 1, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 1, 0, 6, 1, 0, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 1, 7, 6, 1, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 0, 2, 0, 0, 2, 7, field_175827_c, field_175827_c, false);
            this.fillWithBlocks(par0, par2, 7, 2, 0, 7, 2, 7, field_175827_c, field_175827_c, false);
            this.fillWithBlocks(par0, par2, 1, 2, 0, 6, 2, 0, field_175827_c, field_175827_c, false);
            this.fillWithBlocks(par0, par2, 1, 2, 7, 6, 2, 7, field_175827_c, field_175827_c, false);
            this.fillWithBlocks(par0, par2, 0, 3, 0, 0, 3, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 7, 3, 0, 7, 3, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 3, 0, 6, 3, 0, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 1, 3, 7, 6, 3, 7, field_175826_b, field_175826_b, false);
            this.fillWithBlocks(par0, par2, 0, 1, 3, 0, 2, 4, field_175827_c, field_175827_c, false);
            this.fillWithBlocks(par0, par2, 7, 1, 3, 7, 2, 4, field_175827_c, field_175827_c, false);
            this.fillWithBlocks(par0, par2, 3, 1, 0, 4, 2, 0, field_175827_c, field_175827_c, false);
            this.fillWithBlocks(par0, par2, 3, 1, 7, 4, 2, 7, field_175827_c, field_175827_c, false);
            if (this.field_175830_k.field_175966_c[EnumFacing.SOUTH.getIndex()]) {
                this.func_181655_a(par0, par2, 3, 1, 0, 4, 2, 0, false);
            }

            return true;
        }
    }

    public static class WingRoom extends StructureOceanMonumentPieces.Piece {
        private int field_175834_o;

        public WingRoom() {
        }

        public WingRoom(EnumFacing par0, StructureBoundingBox par1, int par2) {
            super(par0, par1);
            this.field_175834_o = par2 & 1;
        }

        @Override
        public boolean addComponentParts(World par0, Random par1, StructureBoundingBox par2) {
            if (this.field_175834_o == 0) {
                for (int var4 = 0; var4 < 4; var4++) {
                    this.fillWithBlocks(
                        par0,
                        par2,
                        10 - var4,
                        3 - var4,
                        20 - var4,
                        12 + var4,
                        3 - var4,
                        20,
                        field_175826_b,
                        field_175826_b,
                        false
                    );
                }

                this.fillWithBlocks(par0, par2, 7, 0, 6, 15, 0, 16, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 6, 0, 6, 6, 3, 20, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 16, 0, 6, 16, 3, 20, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 7, 1, 7, 7, 1, 20, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 15, 1, 7, 15, 1, 20, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 7, 1, 6, 9, 3, 6, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 13, 1, 6, 15, 3, 6, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 8, 1, 7, 9, 1, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 13, 1, 7, 14, 1, 7, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 9, 0, 5, 13, 0, 5, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 10, 0, 7, 12, 0, 7, field_175827_c, field_175827_c, false);
                this.fillWithBlocks(par0, par2, 8, 0, 10, 8, 0, 12, field_175827_c, field_175827_c, false);
                this.fillWithBlocks(par0, par2, 14, 0, 10, 14, 0, 12, field_175827_c, field_175827_c, false);

                for (byte var8 = 18; var8 >= 7; var8 -= 3) {
                    this.setBlockState(par0, field_175825_e, 6, 3, var8, par2);
                    this.setBlockState(par0, field_175825_e, 16, 3, var8, par2);
                }

                this.setBlockState(par0, field_175825_e, 10, 0, 10, par2);
                this.setBlockState(par0, field_175825_e, 12, 0, 10, par2);
                this.setBlockState(par0, field_175825_e, 10, 0, 12, par2);
                this.setBlockState(par0, field_175825_e, 12, 0, 12, par2);
                this.setBlockState(par0, field_175825_e, 8, 3, 6, par2);
                this.setBlockState(par0, field_175825_e, 14, 3, 6, par2);
                this.setBlockState(par0, field_175826_b, 4, 2, 4, par2);
                this.setBlockState(par0, field_175825_e, 4, 1, 4, par2);
                this.setBlockState(par0, field_175826_b, 4, 0, 4, par2);
                this.setBlockState(par0, field_175826_b, 18, 2, 4, par2);
                this.setBlockState(par0, field_175825_e, 18, 1, 4, par2);
                this.setBlockState(par0, field_175826_b, 18, 0, 4, par2);
                this.setBlockState(par0, field_175826_b, 4, 2, 18, par2);
                this.setBlockState(par0, field_175825_e, 4, 1, 18, par2);
                this.setBlockState(par0, field_175826_b, 4, 0, 18, par2);
                this.setBlockState(par0, field_175826_b, 18, 2, 18, par2);
                this.setBlockState(par0, field_175825_e, 18, 1, 18, par2);
                this.setBlockState(par0, field_175826_b, 18, 0, 18, par2);
                this.setBlockState(par0, field_175826_b, 9, 7, 20, par2);
                this.setBlockState(par0, field_175826_b, 13, 7, 20, par2);
                this.fillWithBlocks(par0, par2, 6, 0, 21, 7, 4, 21, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 15, 0, 21, 16, 4, 21, field_175826_b, field_175826_b, false);
                this.func_175817_a(par0, par2, 11, 2, 16);
            } else if (this.field_175834_o == 1) {
                this.fillWithBlocks(par0, par2, 9, 3, 18, 13, 3, 20, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 9, 0, 18, 9, 2, 18, field_175826_b, field_175826_b, false);
                this.fillWithBlocks(par0, par2, 13, 0, 18, 13, 2, 18, field_175826_b, field_175826_b, false);
                byte var9 = 9;
                byte var5 = 20;
                byte var6 = 5;

                for (int var7 = 0; var7 < 2; var7++) {
                    this.setBlockState(par0, field_175826_b, var9, var6 + 1, var5, par2);
                    this.setBlockState(par0, field_175825_e, var9, var6, var5, par2);
                    this.setBlockState(par0, field_175826_b, var9, var6 - 1, var5, par2);
                    var9 = 13;
                }

                this.fillWithBlocks(par0, par2, 7, 3, 7, 15, 3, 14, field_175826_b, field_175826_b, false);
                var9 = 10;

                for (int var12 = 0; var12 < 2; var12++) {
                    this.fillWithBlocks(par0, par2, var9, 0, 10, var9, 6, 10, field_175826_b, field_175826_b, false);
                    this.fillWithBlocks(par0, par2, var9, 0, 12, var9, 6, 12, field_175826_b, field_175826_b, false);
                    this.setBlockState(par0, field_175825_e, var9, 0, 10, par2);
                    this.setBlockState(par0, field_175825_e, var9, 0, 12, par2);
                    this.setBlockState(par0, field_175825_e, var9, 4, 10, par2);
                    this.setBlockState(par0, field_175825_e, var9, 4, 12, par2);
                    var9 = 12;
                }

                var9 = 8;

                for (int var13 = 0; var13 < 2; var13++) {
                    this.fillWithBlocks(par0, par2, var9, 0, 7, var9, 2, 7, field_175826_b, field_175826_b, false);
                    this.fillWithBlocks(par0, par2, var9, 0, 14, var9, 2, 14, field_175826_b, field_175826_b, false);
                    var9 = 14;
                }

                this.fillWithBlocks(par0, par2, 8, 3, 8, 8, 3, 13, field_175827_c, field_175827_c, false);
                this.fillWithBlocks(par0, par2, 14, 3, 8, 14, 3, 13, field_175827_c, field_175827_c, false);
                this.func_175817_a(par0, par2, 11, 5, 13);
            }

            return true;
        }
    }

    static class XDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
        private XDoubleRoomFitHelper() {
        }

        @Override
        public boolean func_175969_a(StructureOceanMonumentPieces.RoomDefinition par0) {
            return par0.field_175966_c[EnumFacing.EAST.getIndex()]
                && !par0.field_175965_b[EnumFacing.EAST.getIndex()].field_175963_d;
        }

        @Override
        public StructureOceanMonumentPieces.Piece func_175968_a(
            EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2
        ) {
            par1.field_175963_d = true;
            par1.field_175965_b[EnumFacing.EAST.getIndex()].field_175963_d = true;
            return new StructureOceanMonumentPieces.DoubleXRoom(par0, par1, par2);
        }
    }

    static class XYDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
        private XYDoubleRoomFitHelper() {
        }

        @Override
        public boolean func_175969_a(StructureOceanMonumentPieces.RoomDefinition par0) {
            if (par0.field_175966_c[EnumFacing.EAST.getIndex()]
                && !par0.field_175965_b[EnumFacing.EAST.getIndex()].field_175963_d
                && par0.field_175966_c[EnumFacing.UP.getIndex()]
                && !par0.field_175965_b[EnumFacing.UP.getIndex()].field_175963_d) {
                StructureOceanMonumentPieces.RoomDefinition var2 = par0.field_175965_b[EnumFacing.EAST.getIndex()];
                return var2.field_175966_c[EnumFacing.UP.getIndex()]
                    && !var2.field_175965_b[EnumFacing.UP.getIndex()].field_175963_d;
            } else {
                return false;
            }
        }

        @Override
        public StructureOceanMonumentPieces.Piece func_175968_a(
            EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2
        ) {
            par1.field_175963_d = true;
            par1.field_175965_b[EnumFacing.EAST.getIndex()].field_175963_d = true;
            par1.field_175965_b[EnumFacing.UP.getIndex()].field_175963_d = true;
            par1.field_175965_b[EnumFacing.EAST.getIndex()].field_175965_b[EnumFacing.UP.getIndex()].field_175963_d = true;
            return new StructureOceanMonumentPieces.DoubleXYRoom(par0, par1, par2);
        }
    }

    static class YDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
        private YDoubleRoomFitHelper() {
        }

        @Override
        public boolean func_175969_a(StructureOceanMonumentPieces.RoomDefinition par0) {
            return par0.field_175966_c[EnumFacing.UP.getIndex()]
                && !par0.field_175965_b[EnumFacing.UP.getIndex()].field_175963_d;
        }

        @Override
        public StructureOceanMonumentPieces.Piece func_175968_a(
            EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2
        ) {
            par1.field_175963_d = true;
            par1.field_175965_b[EnumFacing.UP.getIndex()].field_175963_d = true;
            return new StructureOceanMonumentPieces.DoubleYRoom(par0, par1, par2);
        }
    }

    static class YZDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
        private YZDoubleRoomFitHelper() {
        }

        @Override
        public boolean func_175969_a(StructureOceanMonumentPieces.RoomDefinition par0) {
            if (par0.field_175966_c[EnumFacing.NORTH.getIndex()]
                && !par0.field_175965_b[EnumFacing.NORTH.getIndex()].field_175963_d
                && par0.field_175966_c[EnumFacing.UP.getIndex()]
                && !par0.field_175965_b[EnumFacing.UP.getIndex()].field_175963_d) {
                StructureOceanMonumentPieces.RoomDefinition var2 = par0.field_175965_b[EnumFacing.NORTH.getIndex()];
                return var2.field_175966_c[EnumFacing.UP.getIndex()]
                    && !var2.field_175965_b[EnumFacing.UP.getIndex()].field_175963_d;
            } else {
                return false;
            }
        }

        @Override
        public StructureOceanMonumentPieces.Piece func_175968_a(
            EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2
        ) {
            par1.field_175963_d = true;
            par1.field_175965_b[EnumFacing.NORTH.getIndex()].field_175963_d = true;
            par1.field_175965_b[EnumFacing.UP.getIndex()].field_175963_d = true;
            par1.field_175965_b[EnumFacing.NORTH.getIndex()].field_175965_b[EnumFacing.UP.getIndex()].field_175963_d = true;
            return new StructureOceanMonumentPieces.DoubleYZRoom(par0, par1, par2);
        }
    }

    static class ZDoubleRoomFitHelper implements StructureOceanMonumentPieces.MonumentRoomFitHelper {
        private ZDoubleRoomFitHelper() {
        }

        @Override
        public boolean func_175969_a(StructureOceanMonumentPieces.RoomDefinition par0) {
            return par0.field_175966_c[EnumFacing.NORTH.getIndex()]
                && !par0.field_175965_b[EnumFacing.NORTH.getIndex()].field_175963_d;
        }

        @Override
        public StructureOceanMonumentPieces.Piece func_175968_a(
            EnumFacing par0, StructureOceanMonumentPieces.RoomDefinition par1, Random par2
        ) {
            StructureOceanMonumentPieces.RoomDefinition var4 = par1;
            if (!par1.field_175966_c[EnumFacing.NORTH.getIndex()]
                || par1.field_175965_b[EnumFacing.NORTH.getIndex()].field_175963_d) {
                var4 = par1.field_175965_b[EnumFacing.SOUTH.getIndex()];
            }

            var4.field_175963_d = true;
            var4.field_175965_b[EnumFacing.NORTH.getIndex()].field_175963_d = true;
            return new StructureOceanMonumentPieces.DoubleZRoom(par0, var4, par2);
        }
    }
}
