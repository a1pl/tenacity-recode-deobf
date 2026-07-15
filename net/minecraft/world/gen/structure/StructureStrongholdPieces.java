package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;

public class StructureStrongholdPieces {
   private static final StructureStrongholdPieces.PieceWeight[] pieceWeightArray = new StructureStrongholdPieces.PieceWeight[]{
      new StructureStrongholdPieces.PieceWeight(StructureStrongholdPieces.Straight.class, 40, 0),
      new StructureStrongholdPieces.PieceWeight(StructureStrongholdPieces.Prison.class, 5, 5),
      new StructureStrongholdPieces.PieceWeight(StructureStrongholdPieces.LeftTurn.class, 20, 0),
      new StructureStrongholdPieces.PieceWeight(StructureStrongholdPieces.RightTurn.class, 20, 0),
      new StructureStrongholdPieces.PieceWeight(StructureStrongholdPieces.RoomCrossing.class, 10, 6),
      new StructureStrongholdPieces.PieceWeight(StructureStrongholdPieces.StairsStraight.class, 5, 5),
      new StructureStrongholdPieces.PieceWeight(StructureStrongholdPieces.Stairs.class, 5, 5),
      new StructureStrongholdPieces.PieceWeight(StructureStrongholdPieces.Crossing.class, 5, 4),
      new StructureStrongholdPieces.PieceWeight(StructureStrongholdPieces.ChestCorridor.class, 5, 4),
      new StructureStrongholdPieces.PieceWeight(StructureStrongholdPieces.Library.class, 10, 2) {
         @Override
         public boolean canSpawnMoreStructuresOfType(int var1) {
            return super.canSpawnMoreStructuresOfType(var1) && var1 > 4;
         }
      },
      new StructureStrongholdPieces.PieceWeight(StructureStrongholdPieces.PortalRoom.class, 20, 1) {
         @Override
         public boolean canSpawnMoreStructuresOfType(int var1) {
            return super.canSpawnMoreStructuresOfType(var1) && var1 > 5;
         }
      }
   };
   private static List<StructureStrongholdPieces.PieceWeight> structurePieceList;
   private static Class<? extends StructureStrongholdPieces.Stronghold> strongComponentType;
   static int totalWeight;
   private static final StructureStrongholdPieces.Stones strongholdStones = new StructureStrongholdPieces.Stones();

   public static void registerStrongholdPieces() {
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.ChestCorridor.class, "SHCC");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.Corridor.class, "SHFC");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.Crossing.class, "SH5C");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.LeftTurn.class, "SHLT");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.Library.class, "SHLi");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.PortalRoom.class, "SHPR");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.Prison.class, "SHPH");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.RightTurn.class, "SHRT");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.RoomCrossing.class, "SHRC");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.Stairs.class, "SHSD");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.Stairs2.class, "SHStart");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.Straight.class, "SHS");
      MapGenStructureIO.registerStructureComponent(StructureStrongholdPieces.StairsStraight.class, "SHSSD");
   }

   public static void prepareStructurePieces() {
      structurePieceList = Lists.newArrayList();

      for (StructureStrongholdPieces.PieceWeight var3 : pieceWeightArray) {
         var3.instancesSpawned = 0;
         structurePieceList.add(var3);
      }

      strongComponentType = null;
   }

   private static boolean canAddStructurePieces() {
      boolean var0 = false;
      totalWeight = 0;

      for (StructureStrongholdPieces.PieceWeight var2 : structurePieceList) {
         if (var2.instancesLimit > 0 && var2.instancesSpawned < var2.instancesLimit) {
            var0 = true;
         }

         totalWeight = totalWeight + var2.pieceWeight;
      }

      return var0;
   }

   private static StructureStrongholdPieces.Stronghold func_175954_a(
      Class<? extends StructureStrongholdPieces.Stronghold> var0,
      List<StructureComponent> var1,
      Random var2,
      int var3,
      int var4,
      int var5,
      EnumFacing var6,
      int var7
   ) {
      Object var8 = null;
      if (var0 == StructureStrongholdPieces.Straight.class) {
         var8 = StructureStrongholdPieces.Straight.func_175862_a(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == StructureStrongholdPieces.Prison.class) {
         var8 = StructureStrongholdPieces.Prison.func_175860_a(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == StructureStrongholdPieces.LeftTurn.class) {
         var8 = StructureStrongholdPieces.LeftTurn.func_175867_a(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == StructureStrongholdPieces.RightTurn.class) {
         var8 = StructureStrongholdPieces.RightTurn.func_175867_a(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == StructureStrongholdPieces.RoomCrossing.class) {
         var8 = StructureStrongholdPieces.RoomCrossing.func_175859_a(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == StructureStrongholdPieces.StairsStraight.class) {
         var8 = StructureStrongholdPieces.StairsStraight.func_175861_a(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == StructureStrongholdPieces.Stairs.class) {
         var8 = StructureStrongholdPieces.Stairs.func_175863_a(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == StructureStrongholdPieces.Crossing.class) {
         var8 = StructureStrongholdPieces.Crossing.func_175866_a(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == StructureStrongholdPieces.ChestCorridor.class) {
         var8 = StructureStrongholdPieces.ChestCorridor.func_175868_a(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == StructureStrongholdPieces.Library.class) {
         var8 = StructureStrongholdPieces.Library.func_175864_a(var1, var2, var3, var4, var5, var6, var7);
      } else if (var0 == StructureStrongholdPieces.PortalRoom.class) {
         var8 = StructureStrongholdPieces.PortalRoom.func_175865_a(var1, var2, var3, var4, var5, var6, var7);
      }

      return (StructureStrongholdPieces.Stronghold)var8;
   }

   private static StructureStrongholdPieces.Stronghold func_175955_b(
      StructureStrongholdPieces.Stairs2 var0, List<StructureComponent> var1, Random var2, int var3, int var4, int var5, EnumFacing var6, int var7
   ) {
      if (!canAddStructurePieces()) {
         return null;
      } else {
         if (strongComponentType != null) {
            StructureStrongholdPieces.Stronghold var8 = func_175954_a(strongComponentType, var1, var2, var3, var4, var5, var6, var7);
            strongComponentType = null;
            if (var8 != null) {
               return var8;
            }
         }

         int var13 = 0;

         while (var13 < 5) {
            var13++;
            int var9 = var2.nextInt(totalWeight);

            for (StructureStrongholdPieces.PieceWeight var11 : structurePieceList) {
               var9 -= var11.pieceWeight;
               if (var9 < 0) {
                  if (!var11.canSpawnMoreStructuresOfType(var7) || var11 == var0.strongholdPieceWeight) {
                     break;
                  }

                  StructureStrongholdPieces.Stronghold var12 = func_175954_a(var11.pieceClass, var1, var2, var3, var4, var5, var6, var7);
                  if (var12 != null) {
                     var11.instancesSpawned++;
                     var0.strongholdPieceWeight = var11;
                     if (!var11.canSpawnMoreStructures()) {
                        structurePieceList.remove(var11);
                     }

                     return var12;
                  }
               }
            }
         }

         StructureBoundingBox var14 = StructureStrongholdPieces.Corridor.func_175869_a(var1, var2, var3, var4, var5, var6);
         return var14 != null && var14.minY > 1 ? new StructureStrongholdPieces.Corridor(var7, var2, var14, var6) : null;
      }
   }

   private static StructureComponent func_175953_c(
      StructureStrongholdPieces.Stairs2 var0, List<StructureComponent> var1, Random var2, int var3, int var4, int var5, EnumFacing var6, int var7
   ) {
      if (var7 > 50) {
         return null;
      } else if (Math.abs(var3 - var0.getBoundingBox().minX) <= 112 && Math.abs(var5 - var0.getBoundingBox().minZ) <= 112) {
         StructureStrongholdPieces.Stronghold var8 = func_175955_b(var0, var1, var2, var3, var4, var5, var6, var7 + 1);
         if (var8 != null) {
            var1.add(var8);
            var0.field_75026_c.add(var8);
         }

         return var8;
      } else {
         return null;
      }
   }

   public static class ChestCorridor extends StructureStrongholdPieces.Stronghold {
      private static final List<WeightedRandomChestContent> strongholdChestContents = Lists.newArrayList(
         new WeightedRandomChestContent[]{
            new WeightedRandomChestContent(Items.ender_pearl, 0, 1, 1, 10),
            new WeightedRandomChestContent(Items.diamond, 0, 1, 3, 3),
            new WeightedRandomChestContent(Items.iron_ingot, 0, 1, 5, 10),
            new WeightedRandomChestContent(Items.gold_ingot, 0, 1, 3, 5),
            new WeightedRandomChestContent(Items.redstone, 0, 4, 9, 5),
            new WeightedRandomChestContent(Items.bread, 0, 1, 3, 15),
            new WeightedRandomChestContent(Items.apple, 0, 1, 3, 15),
            new WeightedRandomChestContent(Items.iron_pickaxe, 0, 1, 1, 5),
            new WeightedRandomChestContent(Items.iron_sword, 0, 1, 1, 5),
            new WeightedRandomChestContent(Items.iron_chestplate, 0, 1, 1, 5),
            new WeightedRandomChestContent(Items.iron_helmet, 0, 1, 1, 5),
            new WeightedRandomChestContent(Items.iron_leggings, 0, 1, 1, 5),
            new WeightedRandomChestContent(Items.iron_boots, 0, 1, 1, 5),
            new WeightedRandomChestContent(Items.golden_apple, 0, 1, 1, 1),
            new WeightedRandomChestContent(Items.saddle, 0, 1, 1, 1),
            new WeightedRandomChestContent(Items.iron_horse_armor, 0, 1, 1, 1),
            new WeightedRandomChestContent(Items.golden_horse_armor, 0, 1, 1, 1),
            new WeightedRandomChestContent(Items.diamond_horse_armor, 0, 1, 1, 1)
         }
      );
      private boolean hasMadeChest;

      public ChestCorridor() {
      }

      public ChestCorridor(int var1, Random var2, StructureBoundingBox var3, EnumFacing var4) {
         super(var1);
         this.coordBaseMode = var4;
         this.field_143013_d = this.getRandomDoor(var2);
         this.boundingBox = var3;
      }

      @Override
      protected void writeStructureToNBT(NBTTagCompound var1) {
         super.writeStructureToNBT(var1);
         var1.setBoolean("Chest", this.hasMadeChest);
      }

      @Override
      protected void readStructureFromNBT(NBTTagCompound var1) {
         super.readStructureFromNBT(var1);
         this.hasMadeChest = var1.getBoolean("Chest");
      }

      @Override
      public void buildComponent(StructureComponent var1, List<StructureComponent> var2, Random var3) {
         this.getNextComponentNormal((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 1);
      }

      public static StructureStrongholdPieces.ChestCorridor func_175868_a(
         List<StructureComponent> var0, Random var1, int var2, int var3, int var4, EnumFacing var5, int var6
      ) {
         StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, 7, var5);
         return canStrongholdGoDeeper(var7) && StructureComponent.findIntersecting(var0, var7) == null
            ? new StructureStrongholdPieces.ChestCorridor(var6, var1, var7, var5)
            : null;
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         if (this.isLiquidInStructureBoundingBox(var1, var3)) {
            return false;
         } else {
            this.fillWithRandomizedBlocks(var1, var3, 0, 0, 0, 4, 4, 6, true, var2, StructureStrongholdPieces.strongholdStones);
            this.placeDoor(var1, var2, var3, this.field_143013_d, 1, 1, 0);
            this.placeDoor(var1, var2, var3, StructureStrongholdPieces.Stronghold.Door.OPENING, 1, 1, 6);
            this.fillWithBlocks(var1, var3, 3, 1, 2, 3, 1, 4, Blocks.stonebrick.getDefaultState(), Blocks.stonebrick.getDefaultState(), false);
            this.setBlockState(var1, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.SMOOTHBRICK.getMetadata()), 3, 1, 1, var3);
            this.setBlockState(var1, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.SMOOTHBRICK.getMetadata()), 3, 1, 5, var3);
            this.setBlockState(var1, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.SMOOTHBRICK.getMetadata()), 3, 2, 2, var3);
            this.setBlockState(var1, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.SMOOTHBRICK.getMetadata()), 3, 2, 4, var3);

            for (int var4 = 2; var4 <= 4; var4++) {
               this.setBlockState(var1, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.SMOOTHBRICK.getMetadata()), 2, 1, var4, var3);
            }

            if (!this.hasMadeChest && var3.isVecInside(new BlockPos(this.getXWithOffset(3, 3), this.getYWithOffset(2), this.getZWithOffset(3, 3)))) {
               this.hasMadeChest = true;
               this.generateChestContents(
                  var1,
                  var3,
                  var2,
                  3,
                  2,
                  3,
                  WeightedRandomChestContent.func_177629_a(strongholdChestContents, Items.enchanted_book.getRandom(var2)),
                  2 + var2.nextInt(2)
               );
            }

            return true;
         }
      }
   }

   public static class Corridor extends StructureStrongholdPieces.Stronghold {
      private int field_74993_a;

      public Corridor() {
      }

      public Corridor(int var1, Random var2, StructureBoundingBox var3, EnumFacing var4) {
         super(var1);
         this.coordBaseMode = var4;
         this.boundingBox = var3;
         this.field_74993_a = var4 != EnumFacing.NORTH && var4 != EnumFacing.SOUTH ? var3.getXSize() : var3.getZSize();
      }

      @Override
      protected void writeStructureToNBT(NBTTagCompound var1) {
         super.writeStructureToNBT(var1);
         var1.setInteger("Steps", this.field_74993_a);
      }

      @Override
      protected void readStructureFromNBT(NBTTagCompound var1) {
         super.readStructureFromNBT(var1);
         this.field_74993_a = var1.getInteger("Steps");
      }

      public static StructureBoundingBox func_175869_a(List<StructureComponent> var0, Random var1, int var2, int var3, int var4, EnumFacing var5) {
         StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, 4, var5);
         StructureComponent var8 = StructureComponent.findIntersecting(var0, var7);
         if (var8 == null) {
            return null;
         } else {
            if (var8.getBoundingBox().minY == var7.minY) {
               for (int var9 = 3; var9 >= 1; var9--) {
                  var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, var9 - 1, var5);
                  if (!var8.getBoundingBox().intersectsWith(var7)) {
                     return StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, var9, var5);
                  }
               }
            }

            return null;
         }
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         if (this.isLiquidInStructureBoundingBox(var1, var3)) {
            return false;
         } else {
            for (int var4 = 0; var4 < this.field_74993_a; var4++) {
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 0, 0, var4, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 1, 0, var4, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 2, 0, var4, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 3, 0, var4, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 4, 0, var4, var3);

               for (int var5 = 1; var5 <= 3; var5++) {
                  this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 0, var5, var4, var3);
                  this.setBlockState(var1, Blocks.air.getDefaultState(), 1, var5, var4, var3);
                  this.setBlockState(var1, Blocks.air.getDefaultState(), 2, var5, var4, var3);
                  this.setBlockState(var1, Blocks.air.getDefaultState(), 3, var5, var4, var3);
                  this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 4, var5, var4, var3);
               }

               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 0, 4, var4, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 1, 4, var4, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 2, 4, var4, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 3, 4, var4, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 4, 4, var4, var3);
            }

            return true;
         }
      }
   }

   public static class Crossing extends StructureStrongholdPieces.Stronghold {
      private boolean field_74996_b;
      private boolean field_74997_c;
      private boolean field_74995_d;
      private boolean field_74999_h;

      public Crossing() {
      }

      public Crossing(int var1, Random var2, StructureBoundingBox var3, EnumFacing var4) {
         super(var1);
         this.coordBaseMode = var4;
         this.field_143013_d = this.getRandomDoor(var2);
         this.boundingBox = var3;
         this.field_74996_b = var2.nextBoolean();
         this.field_74997_c = var2.nextBoolean();
         this.field_74995_d = var2.nextBoolean();
         this.field_74999_h = var2.nextInt(3) > 0;
      }

      @Override
      protected void writeStructureToNBT(NBTTagCompound var1) {
         super.writeStructureToNBT(var1);
         var1.setBoolean("leftLow", this.field_74996_b);
         var1.setBoolean("leftHigh", this.field_74997_c);
         var1.setBoolean("rightLow", this.field_74995_d);
         var1.setBoolean("rightHigh", this.field_74999_h);
      }

      @Override
      protected void readStructureFromNBT(NBTTagCompound var1) {
         super.readStructureFromNBT(var1);
         this.field_74996_b = var1.getBoolean("leftLow");
         this.field_74997_c = var1.getBoolean("leftHigh");
         this.field_74995_d = var1.getBoolean("rightLow");
         this.field_74999_h = var1.getBoolean("rightHigh");
      }

      @Override
      public void buildComponent(StructureComponent var1, List<StructureComponent> var2, Random var3) {
         byte var4 = 3;
         byte var5 = 5;
         if (this.coordBaseMode == EnumFacing.WEST || this.coordBaseMode == EnumFacing.NORTH) {
            var4 = 5;
            var5 = 3;
         }

         this.getNextComponentNormal((StructureStrongholdPieces.Stairs2)var1, var2, var3, 5, 1);
         if (this.field_74996_b) {
            this.getNextComponentX((StructureStrongholdPieces.Stairs2)var1, var2, var3, var4, 1);
         }

         if (this.field_74997_c) {
            this.getNextComponentX((StructureStrongholdPieces.Stairs2)var1, var2, var3, var5, 7);
         }

         if (this.field_74995_d) {
            this.getNextComponentZ((StructureStrongholdPieces.Stairs2)var1, var2, var3, var4, 1);
         }

         if (this.field_74999_h) {
            this.getNextComponentZ((StructureStrongholdPieces.Stairs2)var1, var2, var3, var5, 7);
         }
      }

      public static StructureStrongholdPieces.Crossing func_175866_a(
         List<StructureComponent> var0, Random var1, int var2, int var3, int var4, EnumFacing var5, int var6
      ) {
         StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -4, -3, 0, 10, 9, 11, var5);
         return canStrongholdGoDeeper(var7) && StructureComponent.findIntersecting(var0, var7) == null
            ? new StructureStrongholdPieces.Crossing(var6, var1, var7, var5)
            : null;
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         if (this.isLiquidInStructureBoundingBox(var1, var3)) {
            return false;
         } else {
            this.fillWithRandomizedBlocks(var1, var3, 0, 0, 0, 9, 8, 10, true, var2, StructureStrongholdPieces.strongholdStones);
            this.placeDoor(var1, var2, var3, this.field_143013_d, 4, 3, 0);
            if (this.field_74996_b) {
               this.fillWithBlocks(var1, var3, 0, 3, 1, 0, 5, 3, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            }

            if (this.field_74995_d) {
               this.fillWithBlocks(var1, var3, 9, 3, 1, 9, 5, 3, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            }

            if (this.field_74997_c) {
               this.fillWithBlocks(var1, var3, 0, 5, 7, 0, 7, 9, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            }

            if (this.field_74999_h) {
               this.fillWithBlocks(var1, var3, 9, 5, 7, 9, 7, 9, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            }

            this.fillWithBlocks(var1, var3, 5, 1, 10, 7, 3, 10, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            this.fillWithRandomizedBlocks(var1, var3, 1, 2, 1, 8, 2, 6, false, var2, StructureStrongholdPieces.strongholdStones);
            this.fillWithRandomizedBlocks(var1, var3, 4, 1, 5, 4, 4, 9, false, var2, StructureStrongholdPieces.strongholdStones);
            this.fillWithRandomizedBlocks(var1, var3, 8, 1, 5, 8, 4, 9, false, var2, StructureStrongholdPieces.strongholdStones);
            this.fillWithRandomizedBlocks(var1, var3, 1, 4, 7, 3, 4, 9, false, var2, StructureStrongholdPieces.strongholdStones);
            this.fillWithRandomizedBlocks(var1, var3, 1, 3, 5, 3, 3, 6, false, var2, StructureStrongholdPieces.strongholdStones);
            this.fillWithBlocks(var1, var3, 1, 3, 4, 3, 3, 4, Blocks.stone_slab.getDefaultState(), Blocks.stone_slab.getDefaultState(), false);
            this.fillWithBlocks(var1, var3, 1, 4, 6, 3, 4, 6, Blocks.stone_slab.getDefaultState(), Blocks.stone_slab.getDefaultState(), false);
            this.fillWithRandomizedBlocks(var1, var3, 5, 1, 7, 7, 1, 8, false, var2, StructureStrongholdPieces.strongholdStones);
            this.fillWithBlocks(var1, var3, 5, 1, 9, 7, 1, 9, Blocks.stone_slab.getDefaultState(), Blocks.stone_slab.getDefaultState(), false);
            this.fillWithBlocks(var1, var3, 5, 2, 7, 7, 2, 7, Blocks.stone_slab.getDefaultState(), Blocks.stone_slab.getDefaultState(), false);
            this.fillWithBlocks(var1, var3, 4, 5, 7, 4, 5, 9, Blocks.stone_slab.getDefaultState(), Blocks.stone_slab.getDefaultState(), false);
            this.fillWithBlocks(var1, var3, 8, 5, 7, 8, 5, 9, Blocks.stone_slab.getDefaultState(), Blocks.stone_slab.getDefaultState(), false);
            this.fillWithBlocks(var1, var3, 5, 5, 7, 7, 5, 9, Blocks.double_stone_slab.getDefaultState(), Blocks.double_stone_slab.getDefaultState(), false);
            this.setBlockState(var1, Blocks.torch.getDefaultState(), 6, 5, 6, var3);
            return true;
         }
      }
   }

   public static class LeftTurn extends StructureStrongholdPieces.Stronghold {
      public LeftTurn() {
      }

      public LeftTurn(int var1, Random var2, StructureBoundingBox var3, EnumFacing var4) {
         super(var1);
         this.coordBaseMode = var4;
         this.field_143013_d = this.getRandomDoor(var2);
         this.boundingBox = var3;
      }

      @Override
      public void buildComponent(StructureComponent var1, List<StructureComponent> var2, Random var3) {
         if (this.coordBaseMode != EnumFacing.NORTH && this.coordBaseMode != EnumFacing.EAST) {
            this.getNextComponentZ((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 1);
         } else {
            this.getNextComponentX((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 1);
         }
      }

      public static StructureStrongholdPieces.LeftTurn func_175867_a(
         List<StructureComponent> var0, Random var1, int var2, int var3, int var4, EnumFacing var5, int var6
      ) {
         StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, 5, var5);
         return canStrongholdGoDeeper(var7) && StructureComponent.findIntersecting(var0, var7) == null
            ? new StructureStrongholdPieces.LeftTurn(var6, var1, var7, var5)
            : null;
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         if (this.isLiquidInStructureBoundingBox(var1, var3)) {
            return false;
         } else {
            this.fillWithRandomizedBlocks(var1, var3, 0, 0, 0, 4, 4, 4, true, var2, StructureStrongholdPieces.strongholdStones);
            this.placeDoor(var1, var2, var3, this.field_143013_d, 1, 1, 0);
            if (this.coordBaseMode != EnumFacing.NORTH && this.coordBaseMode != EnumFacing.EAST) {
               this.fillWithBlocks(var1, var3, 4, 1, 1, 4, 3, 3, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            } else {
               this.fillWithBlocks(var1, var3, 0, 1, 1, 0, 3, 3, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            }

            return true;
         }
      }
   }

   public static class Library extends StructureStrongholdPieces.Stronghold {
      private static final List<WeightedRandomChestContent> strongholdLibraryChestContents = Lists.newArrayList(
         new WeightedRandomChestContent[]{
            new WeightedRandomChestContent(Items.book, 0, 1, 3, 20),
            new WeightedRandomChestContent(Items.paper, 0, 2, 7, 20),
            new WeightedRandomChestContent(Items.map, 0, 1, 1, 1),
            new WeightedRandomChestContent(Items.compass, 0, 1, 1, 1)
         }
      );
      private boolean isLargeRoom;

      public Library() {
      }

      public Library(int var1, Random var2, StructureBoundingBox var3, EnumFacing var4) {
         super(var1);
         this.coordBaseMode = var4;
         this.field_143013_d = this.getRandomDoor(var2);
         this.boundingBox = var3;
         this.isLargeRoom = var3.getYSize() > 6;
      }

      @Override
      protected void writeStructureToNBT(NBTTagCompound var1) {
         super.writeStructureToNBT(var1);
         var1.setBoolean("Tall", this.isLargeRoom);
      }

      @Override
      protected void readStructureFromNBT(NBTTagCompound var1) {
         super.readStructureFromNBT(var1);
         this.isLargeRoom = var1.getBoolean("Tall");
      }

      public static StructureStrongholdPieces.Library func_175864_a(
         List<StructureComponent> var0, Random var1, int var2, int var3, int var4, EnumFacing var5, int var6
      ) {
         StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -4, -1, 0, 14, 11, 15, var5);
         if (!canStrongholdGoDeeper(var7) || StructureComponent.findIntersecting(var0, var7) != null) {
            var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -4, -1, 0, 14, 6, 15, var5);
            if (!canStrongholdGoDeeper(var7) || StructureComponent.findIntersecting(var0, var7) != null) {
               return null;
            }
         }

         return new StructureStrongholdPieces.Library(var6, var1, var7, var5);
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         if (this.isLiquidInStructureBoundingBox(var1, var3)) {
            return false;
         } else {
            byte var4 = 11;
            if (!this.isLargeRoom) {
               var4 = 6;
            }

            this.fillWithRandomizedBlocks(var1, var3, 0, 0, 0, 13, var4 - 1, 14, true, var2, StructureStrongholdPieces.strongholdStones);
            this.placeDoor(var1, var2, var3, this.field_143013_d, 4, 1, 0);
            this.func_175805_a(var1, var3, var2, 0.07F, 2, 1, 1, 11, 4, 13, Blocks.web.getDefaultState(), Blocks.web.getDefaultState(), false);

            for (int var7 = 1; var7 <= 13; var7++) {
               if ((var7 - 1) % 4 == 0) {
                  this.fillWithBlocks(var1, var3, 1, 1, var7, 1, 4, var7, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false);
                  this.fillWithBlocks(var1, var3, 12, 1, var7, 12, 4, var7, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false);
                  this.setBlockState(var1, Blocks.torch.getDefaultState(), 2, 3, var7, var3);
                  this.setBlockState(var1, Blocks.torch.getDefaultState(), 11, 3, var7, var3);
                  if (this.isLargeRoom) {
                     this.fillWithBlocks(var1, var3, 1, 6, var7, 1, 9, var7, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false);
                     this.fillWithBlocks(var1, var3, 12, 6, var7, 12, 9, var7, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false);
                  }
               } else {
                  this.fillWithBlocks(var1, var3, 1, 1, var7, 1, 4, var7, Blocks.bookshelf.getDefaultState(), Blocks.bookshelf.getDefaultState(), false);
                  this.fillWithBlocks(var1, var3, 12, 1, var7, 12, 4, var7, Blocks.bookshelf.getDefaultState(), Blocks.bookshelf.getDefaultState(), false);
                  if (this.isLargeRoom) {
                     this.fillWithBlocks(var1, var3, 1, 6, var7, 1, 9, var7, Blocks.bookshelf.getDefaultState(), Blocks.bookshelf.getDefaultState(), false);
                     this.fillWithBlocks(var1, var3, 12, 6, var7, 12, 9, var7, Blocks.bookshelf.getDefaultState(), Blocks.bookshelf.getDefaultState(), false);
                  }
               }
            }

            for (byte var8 = 3; var8 < 12; var8 += 2) {
               this.fillWithBlocks(var1, var3, 3, 1, var8, 4, 3, var8, Blocks.bookshelf.getDefaultState(), Blocks.bookshelf.getDefaultState(), false);
               this.fillWithBlocks(var1, var3, 6, 1, var8, 7, 3, var8, Blocks.bookshelf.getDefaultState(), Blocks.bookshelf.getDefaultState(), false);
               this.fillWithBlocks(var1, var3, 9, 1, var8, 10, 3, var8, Blocks.bookshelf.getDefaultState(), Blocks.bookshelf.getDefaultState(), false);
            }

            if (this.isLargeRoom) {
               this.fillWithBlocks(var1, var3, 1, 5, 1, 3, 5, 13, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false);
               this.fillWithBlocks(var1, var3, 10, 5, 1, 12, 5, 13, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false);
               this.fillWithBlocks(var1, var3, 4, 5, 1, 9, 5, 2, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false);
               this.fillWithBlocks(var1, var3, 4, 5, 12, 9, 5, 13, Blocks.planks.getDefaultState(), Blocks.planks.getDefaultState(), false);
               this.setBlockState(var1, Blocks.planks.getDefaultState(), 9, 5, 11, var3);
               this.setBlockState(var1, Blocks.planks.getDefaultState(), 8, 5, 11, var3);
               this.setBlockState(var1, Blocks.planks.getDefaultState(), 9, 5, 10, var3);
               this.fillWithBlocks(var1, var3, 3, 6, 2, 3, 6, 12, Blocks.oak_fence.getDefaultState(), Blocks.oak_fence.getDefaultState(), false);
               this.fillWithBlocks(var1, var3, 10, 6, 2, 10, 6, 10, Blocks.oak_fence.getDefaultState(), Blocks.oak_fence.getDefaultState(), false);
               this.fillWithBlocks(var1, var3, 4, 6, 2, 9, 6, 2, Blocks.oak_fence.getDefaultState(), Blocks.oak_fence.getDefaultState(), false);
               this.fillWithBlocks(var1, var3, 4, 6, 12, 8, 6, 12, Blocks.oak_fence.getDefaultState(), Blocks.oak_fence.getDefaultState(), false);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 9, 6, 11, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 8, 6, 11, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 9, 6, 10, var3);
               int var9 = this.getMetadataWithOffset(Blocks.ladder, 3);
               this.setBlockState(var1, Blocks.ladder.getStateFromMeta(var9), 10, 1, 13, var3);
               this.setBlockState(var1, Blocks.ladder.getStateFromMeta(var9), 10, 2, 13, var3);
               this.setBlockState(var1, Blocks.ladder.getStateFromMeta(var9), 10, 3, 13, var3);
               this.setBlockState(var1, Blocks.ladder.getStateFromMeta(var9), 10, 4, 13, var3);
               this.setBlockState(var1, Blocks.ladder.getStateFromMeta(var9), 10, 5, 13, var3);
               this.setBlockState(var1, Blocks.ladder.getStateFromMeta(var9), 10, 6, 13, var3);
               this.setBlockState(var1, Blocks.ladder.getStateFromMeta(var9), 10, 7, 13, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 6, 9, 7, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 7, 9, 7, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 6, 8, 7, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 7, 8, 7, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 6, 7, 7, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 7, 7, 7, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 5, 7, 7, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 8, 7, 7, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 6, 7, 6, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 6, 7, 8, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 7, 7, 6, var3);
               this.setBlockState(var1, Blocks.oak_fence.getDefaultState(), 7, 7, 8, var3);
               this.setBlockState(var1, Blocks.torch.getDefaultState(), 5, 8, 7, var3);
               this.setBlockState(var1, Blocks.torch.getDefaultState(), 8, 8, 7, var3);
               this.setBlockState(var1, Blocks.torch.getDefaultState(), 6, 8, 6, var3);
               this.setBlockState(var1, Blocks.torch.getDefaultState(), 6, 8, 8, var3);
               this.setBlockState(var1, Blocks.torch.getDefaultState(), 7, 8, 6, var3);
               this.setBlockState(var1, Blocks.torch.getDefaultState(), 7, 8, 8, var3);
            }

            this.generateChestContents(
               var1,
               var3,
               var2,
               3,
               3,
               5,
               WeightedRandomChestContent.func_177629_a(strongholdLibraryChestContents, Items.enchanted_book.getRandom(var2, 1, 5, 2)),
               1 + var2.nextInt(4)
            );
            if (this.isLargeRoom) {
               this.setBlockState(var1, Blocks.air.getDefaultState(), 12, 9, 1, var3);
               this.generateChestContents(
                  var1,
                  var3,
                  var2,
                  12,
                  8,
                  1,
                  WeightedRandomChestContent.func_177629_a(strongholdLibraryChestContents, Items.enchanted_book.getRandom(var2, 1, 5, 2)),
                  1 + var2.nextInt(4)
               );
            }

            return true;
         }
      }
   }

   static class PieceWeight {
      public Class<? extends StructureStrongholdPieces.Stronghold> pieceClass;
      public final int pieceWeight;
      public int instancesSpawned;
      public int instancesLimit;

      public PieceWeight(Class<? extends StructureStrongholdPieces.Stronghold> var1, int var2, int var3) {
         this.pieceClass = var1;
         this.pieceWeight = var2;
         this.instancesLimit = var3;
      }

      public boolean canSpawnMoreStructuresOfType(int var1) {
         return this.instancesLimit == 0 || this.instancesSpawned < this.instancesLimit;
      }

      public boolean canSpawnMoreStructures() {
         return this.instancesLimit == 0 || this.instancesSpawned < this.instancesLimit;
      }
   }

   public static class PortalRoom extends StructureStrongholdPieces.Stronghold {
      private boolean hasSpawner;

      public PortalRoom() {
      }

      public PortalRoom(int var1, Random var2, StructureBoundingBox var3, EnumFacing var4) {
         super(var1);
         this.coordBaseMode = var4;
         this.boundingBox = var3;
      }

      @Override
      protected void writeStructureToNBT(NBTTagCompound var1) {
         super.writeStructureToNBT(var1);
         var1.setBoolean("Mob", this.hasSpawner);
      }

      @Override
      protected void readStructureFromNBT(NBTTagCompound var1) {
         super.readStructureFromNBT(var1);
         this.hasSpawner = var1.getBoolean("Mob");
      }

      @Override
      public void buildComponent(StructureComponent var1, List<StructureComponent> var2, Random var3) {
         if (var1 != null) {
            ((StructureStrongholdPieces.Stairs2)var1).strongholdPortalRoom = this;
         }
      }

      public static StructureStrongholdPieces.PortalRoom func_175865_a(
         List<StructureComponent> var0, Random var1, int var2, int var3, int var4, EnumFacing var5, int var6
      ) {
         StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -4, -1, 0, 11, 8, 16, var5);
         return canStrongholdGoDeeper(var7) && StructureComponent.findIntersecting(var0, var7) == null
            ? new StructureStrongholdPieces.PortalRoom(var6, var1, var7, var5)
            : null;
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         this.fillWithRandomizedBlocks(var1, var3, 0, 0, 0, 10, 7, 15, false, var2, StructureStrongholdPieces.strongholdStones);
         this.placeDoor(var1, var2, var3, StructureStrongholdPieces.Stronghold.Door.GRATES, 4, 1, 0);
         this.fillWithRandomizedBlocks(var1, var3, 1, 6, 1, 1, 6, 14, false, var2, StructureStrongholdPieces.strongholdStones);
         this.fillWithRandomizedBlocks(var1, var3, 9, 6, 1, 9, 6, 14, false, var2, StructureStrongholdPieces.strongholdStones);
         this.fillWithRandomizedBlocks(var1, var3, 2, 6, 1, 8, 6, 2, false, var2, StructureStrongholdPieces.strongholdStones);
         this.fillWithRandomizedBlocks(var1, var3, 2, 6, 14, 8, 6, 14, false, var2, StructureStrongholdPieces.strongholdStones);
         this.fillWithRandomizedBlocks(var1, var3, 1, 1, 1, 2, 1, 4, false, var2, StructureStrongholdPieces.strongholdStones);
         this.fillWithRandomizedBlocks(var1, var3, 8, 1, 1, 9, 1, 4, false, var2, StructureStrongholdPieces.strongholdStones);
         this.fillWithBlocks(var1, var3, 1, 1, 1, 1, 1, 3, Blocks.flowing_lava.getDefaultState(), Blocks.flowing_lava.getDefaultState(), false);
         this.fillWithBlocks(var1, var3, 9, 1, 1, 9, 1, 3, Blocks.flowing_lava.getDefaultState(), Blocks.flowing_lava.getDefaultState(), false);
         this.fillWithRandomizedBlocks(var1, var3, 3, 1, 8, 7, 1, 12, false, var2, StructureStrongholdPieces.strongholdStones);
         this.fillWithBlocks(var1, var3, 4, 1, 9, 6, 1, 11, Blocks.flowing_lava.getDefaultState(), Blocks.flowing_lava.getDefaultState(), false);

         for (byte var5 = 3; var5 < 14; var5 += 2) {
            this.fillWithBlocks(var1, var3, 0, 3, var5, 0, 4, var5, Blocks.iron_bars.getDefaultState(), Blocks.iron_bars.getDefaultState(), false);
            this.fillWithBlocks(var1, var3, 10, 3, var5, 10, 4, var5, Blocks.iron_bars.getDefaultState(), Blocks.iron_bars.getDefaultState(), false);
         }

         for (byte var12 = 2; var12 < 9; var12 += 2) {
            this.fillWithBlocks(var1, var3, var12, 3, 15, var12, 4, 15, Blocks.iron_bars.getDefaultState(), Blocks.iron_bars.getDefaultState(), false);
         }

         int var13 = this.getMetadataWithOffset(Blocks.stone_brick_stairs, 3);
         this.fillWithRandomizedBlocks(var1, var3, 4, 1, 5, 6, 1, 7, false, var2, StructureStrongholdPieces.strongholdStones);
         this.fillWithRandomizedBlocks(var1, var3, 4, 2, 6, 6, 2, 7, false, var2, StructureStrongholdPieces.strongholdStones);
         this.fillWithRandomizedBlocks(var1, var3, 4, 3, 7, 6, 3, 7, false, var2, StructureStrongholdPieces.strongholdStones);

         for (int var6 = 4; var6 <= 6; var6++) {
            this.setBlockState(var1, Blocks.stone_brick_stairs.getStateFromMeta(var13), var6, 1, 4, var3);
            this.setBlockState(var1, Blocks.stone_brick_stairs.getStateFromMeta(var13), var6, 2, 5, var3);
            this.setBlockState(var1, Blocks.stone_brick_stairs.getStateFromMeta(var13), var6, 3, 6, var3);
         }

         int var14 = EnumFacing.NORTH.getHorizontalIndex();
         int var7 = EnumFacing.SOUTH.getHorizontalIndex();
         int var8 = EnumFacing.EAST.getHorizontalIndex();
         int var9 = EnumFacing.WEST.getHorizontalIndex();
         if (this.coordBaseMode != null) {
            switch (this.coordBaseMode) {
               case SOUTH:
                  var14 = EnumFacing.SOUTH.getHorizontalIndex();
                  var7 = EnumFacing.NORTH.getHorizontalIndex();
                  break;
               case WEST:
                  var14 = EnumFacing.WEST.getHorizontalIndex();
                  var7 = EnumFacing.EAST.getHorizontalIndex();
                  var8 = EnumFacing.SOUTH.getHorizontalIndex();
                  var9 = EnumFacing.NORTH.getHorizontalIndex();
                  break;
               case EAST:
                  var14 = EnumFacing.EAST.getHorizontalIndex();
                  var7 = EnumFacing.WEST.getHorizontalIndex();
                  var8 = EnumFacing.SOUTH.getHorizontalIndex();
                  var9 = EnumFacing.NORTH.getHorizontalIndex();
            }
         }

         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var14).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 4, 3, 8, var3);
         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var14).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 5, 3, 8, var3);
         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var14).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 6, 3, 8, var3);
         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var7).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 4, 3, 12, var3);
         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var7).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 5, 3, 12, var3);
         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var7).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 6, 3, 12, var3);
         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var8).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 3, 3, 9, var3);
         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var8).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 3, 3, 10, var3);
         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var8).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 3, 3, 11, var3);
         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var9).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 7, 3, 9, var3);
         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var9).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 7, 3, 10, var3);
         this.setBlockState(var1, Blocks.end_portal_frame.getStateFromMeta(var9).withProperty(BlockEndPortalFrame.EYE, var2.nextFloat() > 0.9F), 7, 3, 11, var3);
         if (!this.hasSpawner) {
            int var4 = this.getYWithOffset(3);
            BlockPos var10 = new BlockPos(this.getXWithOffset(5, 6), var4, this.getZWithOffset(5, 6));
            if (var3.isVecInside(var10)) {
               this.hasSpawner = true;
               var1.setBlockState(var10, Blocks.mob_spawner.getDefaultState(), 2);
               TileEntity var11 = var1.getTileEntity(var10);
               if (var11 instanceof TileEntityMobSpawner) {
                  ((TileEntityMobSpawner)var11).getSpawnerBaseLogic().setEntityName("Silverfish");
               }
            }
         }

         return true;
      }
   }

   public static class Prison extends StructureStrongholdPieces.Stronghold {
      public Prison() {
      }

      public Prison(int var1, Random var2, StructureBoundingBox var3, EnumFacing var4) {
         super(var1);
         this.coordBaseMode = var4;
         this.field_143013_d = this.getRandomDoor(var2);
         this.boundingBox = var3;
      }

      @Override
      public void buildComponent(StructureComponent var1, List<StructureComponent> var2, Random var3) {
         this.getNextComponentNormal((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 1);
      }

      public static StructureStrongholdPieces.Prison func_175860_a(
         List<StructureComponent> var0, Random var1, int var2, int var3, int var4, EnumFacing var5, int var6
      ) {
         StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 9, 5, 11, var5);
         return canStrongholdGoDeeper(var7) && StructureComponent.findIntersecting(var0, var7) == null
            ? new StructureStrongholdPieces.Prison(var6, var1, var7, var5)
            : null;
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         if (this.isLiquidInStructureBoundingBox(var1, var3)) {
            return false;
         } else {
            this.fillWithRandomizedBlocks(var1, var3, 0, 0, 0, 8, 4, 10, true, var2, StructureStrongholdPieces.strongholdStones);
            this.placeDoor(var1, var2, var3, this.field_143013_d, 1, 1, 0);
            this.fillWithBlocks(var1, var3, 1, 1, 10, 3, 3, 10, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            this.fillWithRandomizedBlocks(var1, var3, 4, 1, 1, 4, 3, 1, false, var2, StructureStrongholdPieces.strongholdStones);
            this.fillWithRandomizedBlocks(var1, var3, 4, 1, 3, 4, 3, 3, false, var2, StructureStrongholdPieces.strongholdStones);
            this.fillWithRandomizedBlocks(var1, var3, 4, 1, 7, 4, 3, 7, false, var2, StructureStrongholdPieces.strongholdStones);
            this.fillWithRandomizedBlocks(var1, var3, 4, 1, 9, 4, 3, 9, false, var2, StructureStrongholdPieces.strongholdStones);
            this.fillWithBlocks(var1, var3, 4, 1, 4, 4, 3, 6, Blocks.iron_bars.getDefaultState(), Blocks.iron_bars.getDefaultState(), false);
            this.fillWithBlocks(var1, var3, 5, 1, 5, 7, 3, 5, Blocks.iron_bars.getDefaultState(), Blocks.iron_bars.getDefaultState(), false);
            this.setBlockState(var1, Blocks.iron_bars.getDefaultState(), 4, 3, 2, var3);
            this.setBlockState(var1, Blocks.iron_bars.getDefaultState(), 4, 3, 8, var3);
            this.setBlockState(var1, Blocks.iron_door.getStateFromMeta(this.getMetadataWithOffset(Blocks.iron_door, 3)), 4, 1, 2, var3);
            this.setBlockState(var1, Blocks.iron_door.getStateFromMeta(this.getMetadataWithOffset(Blocks.iron_door, 3) + 8), 4, 2, 2, var3);
            this.setBlockState(var1, Blocks.iron_door.getStateFromMeta(this.getMetadataWithOffset(Blocks.iron_door, 3)), 4, 1, 8, var3);
            this.setBlockState(var1, Blocks.iron_door.getStateFromMeta(this.getMetadataWithOffset(Blocks.iron_door, 3) + 8), 4, 2, 8, var3);
            return true;
         }
      }
   }

   public static class RightTurn extends StructureStrongholdPieces.LeftTurn {
      @Override
      public void buildComponent(StructureComponent var1, List<StructureComponent> var2, Random var3) {
         if (this.coordBaseMode != EnumFacing.NORTH && this.coordBaseMode != EnumFacing.EAST) {
            this.getNextComponentX((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 1);
         } else {
            this.getNextComponentZ((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 1);
         }
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         if (this.isLiquidInStructureBoundingBox(var1, var3)) {
            return false;
         } else {
            this.fillWithRandomizedBlocks(var1, var3, 0, 0, 0, 4, 4, 4, true, var2, StructureStrongholdPieces.strongholdStones);
            this.placeDoor(var1, var2, var3, this.field_143013_d, 1, 1, 0);
            if (this.coordBaseMode != EnumFacing.NORTH && this.coordBaseMode != EnumFacing.EAST) {
               this.fillWithBlocks(var1, var3, 0, 1, 1, 0, 3, 3, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            } else {
               this.fillWithBlocks(var1, var3, 4, 1, 1, 4, 3, 3, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            }

            return true;
         }
      }
   }

   public static class RoomCrossing extends StructureStrongholdPieces.Stronghold {
      private static final List<WeightedRandomChestContent> strongholdRoomCrossingChestContents = Lists.newArrayList(
         new WeightedRandomChestContent[]{
            new WeightedRandomChestContent(Items.iron_ingot, 0, 1, 5, 10),
            new WeightedRandomChestContent(Items.gold_ingot, 0, 1, 3, 5),
            new WeightedRandomChestContent(Items.redstone, 0, 4, 9, 5),
            new WeightedRandomChestContent(Items.coal, 0, 3, 8, 10),
            new WeightedRandomChestContent(Items.bread, 0, 1, 3, 15),
            new WeightedRandomChestContent(Items.apple, 0, 1, 3, 15),
            new WeightedRandomChestContent(Items.iron_pickaxe, 0, 1, 1, 1)
         }
      );
      protected int roomType;

      public RoomCrossing() {
      }

      public RoomCrossing(int var1, Random var2, StructureBoundingBox var3, EnumFacing var4) {
         super(var1);
         this.coordBaseMode = var4;
         this.field_143013_d = this.getRandomDoor(var2);
         this.boundingBox = var3;
         this.roomType = var2.nextInt(5);
      }

      @Override
      protected void writeStructureToNBT(NBTTagCompound var1) {
         super.writeStructureToNBT(var1);
         var1.setInteger("Type", this.roomType);
      }

      @Override
      protected void readStructureFromNBT(NBTTagCompound var1) {
         super.readStructureFromNBT(var1);
         this.roomType = var1.getInteger("Type");
      }

      @Override
      public void buildComponent(StructureComponent var1, List<StructureComponent> var2, Random var3) {
         this.getNextComponentNormal((StructureStrongholdPieces.Stairs2)var1, var2, var3, 4, 1);
         this.getNextComponentX((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 4);
         this.getNextComponentZ((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 4);
      }

      public static StructureStrongholdPieces.RoomCrossing func_175859_a(
         List<StructureComponent> var0, Random var1, int var2, int var3, int var4, EnumFacing var5, int var6
      ) {
         StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -4, -1, 0, 11, 7, 11, var5);
         return canStrongholdGoDeeper(var7) && StructureComponent.findIntersecting(var0, var7) == null
            ? new StructureStrongholdPieces.RoomCrossing(var6, var1, var7, var5)
            : null;
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         if (this.isLiquidInStructureBoundingBox(var1, var3)) {
            return false;
         } else {
            this.fillWithRandomizedBlocks(var1, var3, 0, 0, 0, 10, 6, 10, true, var2, StructureStrongholdPieces.strongholdStones);
            this.placeDoor(var1, var2, var3, this.field_143013_d, 4, 1, 0);
            this.fillWithBlocks(var1, var3, 4, 1, 10, 6, 3, 10, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            this.fillWithBlocks(var1, var3, 0, 1, 4, 0, 3, 6, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            this.fillWithBlocks(var1, var3, 10, 1, 4, 10, 3, 6, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            switch (this.roomType) {
               case 0:
                  this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 5, 1, 5, var3);
                  this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 5, 2, 5, var3);
                  this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 5, 3, 5, var3);
                  this.setBlockState(var1, Blocks.torch.getDefaultState(), 4, 3, 5, var3);
                  this.setBlockState(var1, Blocks.torch.getDefaultState(), 6, 3, 5, var3);
                  this.setBlockState(var1, Blocks.torch.getDefaultState(), 5, 3, 4, var3);
                  this.setBlockState(var1, Blocks.torch.getDefaultState(), 5, 3, 6, var3);
                  this.setBlockState(var1, Blocks.stone_slab.getDefaultState(), 4, 1, 4, var3);
                  this.setBlockState(var1, Blocks.stone_slab.getDefaultState(), 4, 1, 5, var3);
                  this.setBlockState(var1, Blocks.stone_slab.getDefaultState(), 4, 1, 6, var3);
                  this.setBlockState(var1, Blocks.stone_slab.getDefaultState(), 6, 1, 4, var3);
                  this.setBlockState(var1, Blocks.stone_slab.getDefaultState(), 6, 1, 5, var3);
                  this.setBlockState(var1, Blocks.stone_slab.getDefaultState(), 6, 1, 6, var3);
                  this.setBlockState(var1, Blocks.stone_slab.getDefaultState(), 5, 1, 4, var3);
                  this.setBlockState(var1, Blocks.stone_slab.getDefaultState(), 5, 1, 6, var3);
                  break;
               case 1:
                  for (int var8 = 0; var8 < 5; var8++) {
                     this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 3, 1, 3 + var8, var3);
                     this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 7, 1, 3 + var8, var3);
                     this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 3 + var8, 1, 3, var3);
                     this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 3 + var8, 1, 7, var3);
                  }

                  this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 5, 1, 5, var3);
                  this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 5, 2, 5, var3);
                  this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 5, 3, 5, var3);
                  this.setBlockState(var1, Blocks.flowing_water.getDefaultState(), 5, 4, 5, var3);
                  break;
               case 2:
                  for (int var4 = 1; var4 <= 9; var4++) {
                     this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 1, 3, var4, var3);
                     this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 9, 3, var4, var3);
                  }

                  for (int var5 = 1; var5 <= 9; var5++) {
                     this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), var5, 3, 1, var3);
                     this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), var5, 3, 9, var3);
                  }

                  this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 5, 1, 4, var3);
                  this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 5, 1, 6, var3);
                  this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 5, 3, 4, var3);
                  this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 5, 3, 6, var3);
                  this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 4, 1, 5, var3);
                  this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 6, 1, 5, var3);
                  this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 4, 3, 5, var3);
                  this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 6, 3, 5, var3);

                  for (int var6 = 1; var6 <= 3; var6++) {
                     this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 4, var6, 4, var3);
                     this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 6, var6, 4, var3);
                     this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 4, var6, 6, var3);
                     this.setBlockState(var1, Blocks.cobblestone.getDefaultState(), 6, var6, 6, var3);
                  }

                  this.setBlockState(var1, Blocks.torch.getDefaultState(), 5, 3, 5, var3);

                  for (int var7 = 2; var7 <= 8; var7++) {
                     this.setBlockState(var1, Blocks.planks.getDefaultState(), 2, 3, var7, var3);
                     this.setBlockState(var1, Blocks.planks.getDefaultState(), 3, 3, var7, var3);
                     if (var7 <= 3 || var7 >= 7) {
                        this.setBlockState(var1, Blocks.planks.getDefaultState(), 4, 3, var7, var3);
                        this.setBlockState(var1, Blocks.planks.getDefaultState(), 5, 3, var7, var3);
                        this.setBlockState(var1, Blocks.planks.getDefaultState(), 6, 3, var7, var3);
                     }

                     this.setBlockState(var1, Blocks.planks.getDefaultState(), 7, 3, var7, var3);
                     this.setBlockState(var1, Blocks.planks.getDefaultState(), 8, 3, var7, var3);
                  }

                  this.setBlockState(var1, Blocks.ladder.getStateFromMeta(this.getMetadataWithOffset(Blocks.ladder, EnumFacing.WEST.getIndex())), 9, 1, 3, var3);
                  this.setBlockState(var1, Blocks.ladder.getStateFromMeta(this.getMetadataWithOffset(Blocks.ladder, EnumFacing.WEST.getIndex())), 9, 2, 3, var3);
                  this.setBlockState(var1, Blocks.ladder.getStateFromMeta(this.getMetadataWithOffset(Blocks.ladder, EnumFacing.WEST.getIndex())), 9, 3, 3, var3);
                  this.generateChestContents(
                     var1,
                     var3,
                     var2,
                     3,
                     4,
                     8,
                     WeightedRandomChestContent.func_177629_a(strongholdRoomCrossingChestContents, Items.enchanted_book.getRandom(var2)),
                     1 + var2.nextInt(4)
                  );
            }

            return true;
         }
      }
   }

   public static class Stairs extends StructureStrongholdPieces.Stronghold {
      private boolean field_75024_a;

      public Stairs() {
      }

      public Stairs(int var1, Random var2, int var3, int var4) {
         super(var1);
         this.field_75024_a = true;
         this.coordBaseMode = EnumFacing.Plane.HORIZONTAL.random(var2);
         this.field_143013_d = StructureStrongholdPieces.Stronghold.Door.OPENING;
         switch (this.coordBaseMode) {
            case SOUTH:
            case NORTH:
               this.boundingBox = new StructureBoundingBox(var3, 64, var4, var3 + 5 - 1, 74, var4 + 5 - 1);
               break;
            default:
               this.boundingBox = new StructureBoundingBox(var3, 64, var4, var3 + 5 - 1, 74, var4 + 5 - 1);
         }
      }

      public Stairs(int var1, Random var2, StructureBoundingBox var3, EnumFacing var4) {
         super(var1);
         this.field_75024_a = false;
         this.coordBaseMode = var4;
         this.field_143013_d = this.getRandomDoor(var2);
         this.boundingBox = var3;
      }

      @Override
      protected void writeStructureToNBT(NBTTagCompound var1) {
         super.writeStructureToNBT(var1);
         var1.setBoolean("Source", this.field_75024_a);
      }

      @Override
      protected void readStructureFromNBT(NBTTagCompound var1) {
         super.readStructureFromNBT(var1);
         this.field_75024_a = var1.getBoolean("Source");
      }

      @Override
      public void buildComponent(StructureComponent var1, List<StructureComponent> var2, Random var3) {
         if (this.field_75024_a) {
            StructureStrongholdPieces.strongComponentType = StructureStrongholdPieces.Crossing.class;
         }

         this.getNextComponentNormal((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 1);
      }

      public static StructureStrongholdPieces.Stairs func_175863_a(
         List<StructureComponent> var0, Random var1, int var2, int var3, int var4, EnumFacing var5, int var6
      ) {
         StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -1, -7, 0, 5, 11, 5, var5);
         return canStrongholdGoDeeper(var7) && StructureComponent.findIntersecting(var0, var7) == null
            ? new StructureStrongholdPieces.Stairs(var6, var1, var7, var5)
            : null;
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         if (this.isLiquidInStructureBoundingBox(var1, var3)) {
            return false;
         } else {
            this.fillWithRandomizedBlocks(var1, var3, 0, 0, 0, 4, 10, 4, true, var2, StructureStrongholdPieces.strongholdStones);
            this.placeDoor(var1, var2, var3, this.field_143013_d, 1, 7, 0);
            this.placeDoor(var1, var2, var3, StructureStrongholdPieces.Stronghold.Door.OPENING, 1, 1, 4);
            this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 2, 6, 1, var3);
            this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 1, 5, 1, var3);
            this.setBlockState(var1, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.STONE.getMetadata()), 1, 6, 1, var3);
            this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 1, 5, 2, var3);
            this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 1, 4, 3, var3);
            this.setBlockState(var1, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.STONE.getMetadata()), 1, 5, 3, var3);
            this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 2, 4, 3, var3);
            this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 3, 3, 3, var3);
            this.setBlockState(var1, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.STONE.getMetadata()), 3, 4, 3, var3);
            this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 3, 3, 2, var3);
            this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 3, 2, 1, var3);
            this.setBlockState(var1, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.STONE.getMetadata()), 3, 3, 1, var3);
            this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 2, 2, 1, var3);
            this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 1, 1, 1, var3);
            this.setBlockState(var1, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.STONE.getMetadata()), 1, 2, 1, var3);
            this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 1, 1, 2, var3);
            this.setBlockState(var1, Blocks.stone_slab.getStateFromMeta(BlockStoneSlab.EnumType.STONE.getMetadata()), 1, 1, 3, var3);
            return true;
         }
      }
   }

   public static class Stairs2 extends StructureStrongholdPieces.Stairs {
      public StructureStrongholdPieces.PieceWeight strongholdPieceWeight;
      public StructureStrongholdPieces.PortalRoom strongholdPortalRoom;
      public List<StructureComponent> field_75026_c = Lists.newArrayList();

      public Stairs2() {
      }

      public Stairs2(int var1, Random var2, int var3, int var4) {
         super(0, var2, var3, var4);
      }

      @Override
      public BlockPos getBoundingBoxCenter() {
         return this.strongholdPortalRoom != null ? this.strongholdPortalRoom.getBoundingBoxCenter() : super.getBoundingBoxCenter();
      }
   }

   public static class StairsStraight extends StructureStrongholdPieces.Stronghold {
      public StairsStraight() {
      }

      public StairsStraight(int var1, Random var2, StructureBoundingBox var3, EnumFacing var4) {
         super(var1);
         this.coordBaseMode = var4;
         this.field_143013_d = this.getRandomDoor(var2);
         this.boundingBox = var3;
      }

      @Override
      public void buildComponent(StructureComponent var1, List<StructureComponent> var2, Random var3) {
         this.getNextComponentNormal((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 1);
      }

      public static StructureStrongholdPieces.StairsStraight func_175861_a(
         List<StructureComponent> var0, Random var1, int var2, int var3, int var4, EnumFacing var5, int var6
      ) {
         StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -1, -7, 0, 5, 11, 8, var5);
         return canStrongholdGoDeeper(var7) && StructureComponent.findIntersecting(var0, var7) == null
            ? new StructureStrongholdPieces.StairsStraight(var6, var1, var7, var5)
            : null;
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         if (this.isLiquidInStructureBoundingBox(var1, var3)) {
            return false;
         } else {
            this.fillWithRandomizedBlocks(var1, var3, 0, 0, 0, 4, 10, 7, true, var2, StructureStrongholdPieces.strongholdStones);
            this.placeDoor(var1, var2, var3, this.field_143013_d, 1, 7, 0);
            this.placeDoor(var1, var2, var3, StructureStrongholdPieces.Stronghold.Door.OPENING, 1, 1, 7);
            int var4 = this.getMetadataWithOffset(Blocks.stone_stairs, 2);

            for (int var5 = 0; var5 < 6; var5++) {
               this.setBlockState(var1, Blocks.stone_stairs.getStateFromMeta(var4), 1, 6 - var5, 1 + var5, var3);
               this.setBlockState(var1, Blocks.stone_stairs.getStateFromMeta(var4), 2, 6 - var5, 1 + var5, var3);
               this.setBlockState(var1, Blocks.stone_stairs.getStateFromMeta(var4), 3, 6 - var5, 1 + var5, var3);
               if (var5 < 5) {
                  this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 1, 5 - var5, 1 + var5, var3);
                  this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 2, 5 - var5, 1 + var5, var3);
                  this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), 3, 5 - var5, 1 + var5, var3);
               }
            }

            return true;
         }
      }
   }

   static class Stones extends StructureComponent.BlockSelector {
      private Stones() {
      }

      @Override
      public void selectBlocks(Random var1, int var2, int var3, int var4, boolean var5) {
         if (var5) {
            float var6 = var1.nextFloat();
            if (var6 < 0.2F) {
               this.blockstate = Blocks.stonebrick.getStateFromMeta(BlockStoneBrick.CRACKED_META);
            } else if (var6 < 0.5F) {
               this.blockstate = Blocks.stonebrick.getStateFromMeta(BlockStoneBrick.MOSSY_META);
            } else if (var6 < 0.55F) {
               this.blockstate = Blocks.monster_egg.getStateFromMeta(BlockSilverfish.EnumType.STONEBRICK.getMetadata());
            } else {
               this.blockstate = Blocks.stonebrick.getDefaultState();
            }
         } else {
            this.blockstate = Blocks.air.getDefaultState();
         }
      }
   }

   public static class Straight extends StructureStrongholdPieces.Stronghold {
      private boolean expandsX;
      private boolean expandsZ;

      public Straight() {
      }

      public Straight(int var1, Random var2, StructureBoundingBox var3, EnumFacing var4) {
         super(var1);
         this.coordBaseMode = var4;
         this.field_143013_d = this.getRandomDoor(var2);
         this.boundingBox = var3;
         this.expandsX = var2.nextInt(2) == 0;
         this.expandsZ = var2.nextInt(2) == 0;
      }

      @Override
      protected void writeStructureToNBT(NBTTagCompound var1) {
         super.writeStructureToNBT(var1);
         var1.setBoolean("Left", this.expandsX);
         var1.setBoolean("Right", this.expandsZ);
      }

      @Override
      protected void readStructureFromNBT(NBTTagCompound var1) {
         super.readStructureFromNBT(var1);
         this.expandsX = var1.getBoolean("Left");
         this.expandsZ = var1.getBoolean("Right");
      }

      @Override
      public void buildComponent(StructureComponent var1, List<StructureComponent> var2, Random var3) {
         this.getNextComponentNormal((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 1);
         if (this.expandsX) {
            this.getNextComponentX((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 2);
         }

         if (this.expandsZ) {
            this.getNextComponentZ((StructureStrongholdPieces.Stairs2)var1, var2, var3, 1, 2);
         }
      }

      public static StructureStrongholdPieces.Straight func_175862_a(
         List<StructureComponent> var0, Random var1, int var2, int var3, int var4, EnumFacing var5, int var6
      ) {
         StructureBoundingBox var7 = StructureBoundingBox.getComponentToAddBoundingBox(var2, var3, var4, -1, -1, 0, 5, 5, 7, var5);
         return canStrongholdGoDeeper(var7) && StructureComponent.findIntersecting(var0, var7) == null
            ? new StructureStrongholdPieces.Straight(var6, var1, var7, var5)
            : null;
      }

      @Override
      public boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3) {
         if (this.isLiquidInStructureBoundingBox(var1, var3)) {
            return false;
         } else {
            this.fillWithRandomizedBlocks(var1, var3, 0, 0, 0, 4, 4, 6, true, var2, StructureStrongholdPieces.strongholdStones);
            this.placeDoor(var1, var2, var3, this.field_143013_d, 1, 1, 0);
            this.placeDoor(var1, var2, var3, StructureStrongholdPieces.Stronghold.Door.OPENING, 1, 1, 6);
            this.randomlyPlaceBlock(var1, var3, var2, 0.1F, 1, 2, 1, Blocks.torch.getDefaultState());
            this.randomlyPlaceBlock(var1, var3, var2, 0.1F, 3, 2, 1, Blocks.torch.getDefaultState());
            this.randomlyPlaceBlock(var1, var3, var2, 0.1F, 1, 2, 5, Blocks.torch.getDefaultState());
            this.randomlyPlaceBlock(var1, var3, var2, 0.1F, 3, 2, 5, Blocks.torch.getDefaultState());
            if (this.expandsX) {
               this.fillWithBlocks(var1, var3, 0, 1, 2, 0, 3, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            }

            if (this.expandsZ) {
               this.fillWithBlocks(var1, var3, 4, 1, 2, 4, 3, 4, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false);
            }

            return true;
         }
      }
   }

   abstract static class Stronghold extends StructureComponent {
      protected StructureStrongholdPieces.Stronghold.Door field_143013_d = StructureStrongholdPieces.Stronghold.Door.OPENING;

      public Stronghold() {
      }

      protected Stronghold(int var1) {
         super(var1);
      }

      @Override
      protected void writeStructureToNBT(NBTTagCompound var1) {
         var1.setString("EntryDoor", this.field_143013_d.name());
      }

      @Override
      protected void readStructureFromNBT(NBTTagCompound var1) {
         this.field_143013_d = StructureStrongholdPieces.Stronghold.Door.valueOf(var1.getString("EntryDoor"));
      }

      protected void placeDoor(World var1, Random var2, StructureBoundingBox var3, StructureStrongholdPieces.Stronghold.Door var4, int var5, int var6, int var7) {
         switch (var4) {
            case OPENING:
            default:
               this.fillWithBlocks(
                  var1, var3, var5, var6, var7, var5 + 3 - 1, var6 + 3 - 1, var7, Blocks.air.getDefaultState(), Blocks.air.getDefaultState(), false
               );
               break;
            case WOOD_DOOR:
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5, var6, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5, var6 + 1, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5, var6 + 2, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5 + 1, var6 + 2, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5 + 2, var6 + 2, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5 + 2, var6 + 1, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5 + 2, var6, var7, var3);
               this.setBlockState(var1, Blocks.oak_door.getDefaultState(), var5 + 1, var6, var7, var3);
               this.setBlockState(var1, Blocks.oak_door.getStateFromMeta(8), var5 + 1, var6 + 1, var7, var3);
               break;
            case GRATES:
               this.setBlockState(var1, Blocks.air.getDefaultState(), var5 + 1, var6, var7, var3);
               this.setBlockState(var1, Blocks.air.getDefaultState(), var5 + 1, var6 + 1, var7, var3);
               this.setBlockState(var1, Blocks.iron_bars.getDefaultState(), var5, var6, var7, var3);
               this.setBlockState(var1, Blocks.iron_bars.getDefaultState(), var5, var6 + 1, var7, var3);
               this.setBlockState(var1, Blocks.iron_bars.getDefaultState(), var5, var6 + 2, var7, var3);
               this.setBlockState(var1, Blocks.iron_bars.getDefaultState(), var5 + 1, var6 + 2, var7, var3);
               this.setBlockState(var1, Blocks.iron_bars.getDefaultState(), var5 + 2, var6 + 2, var7, var3);
               this.setBlockState(var1, Blocks.iron_bars.getDefaultState(), var5 + 2, var6 + 1, var7, var3);
               this.setBlockState(var1, Blocks.iron_bars.getDefaultState(), var5 + 2, var6, var7, var3);
               break;
            case IRON_DOOR:
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5, var6, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5, var6 + 1, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5, var6 + 2, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5 + 1, var6 + 2, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5 + 2, var6 + 2, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5 + 2, var6 + 1, var7, var3);
               this.setBlockState(var1, Blocks.stonebrick.getDefaultState(), var5 + 2, var6, var7, var3);
               this.setBlockState(var1, Blocks.iron_door.getDefaultState(), var5 + 1, var6, var7, var3);
               this.setBlockState(var1, Blocks.iron_door.getStateFromMeta(8), var5 + 1, var6 + 1, var7, var3);
               this.setBlockState(
                  var1, Blocks.stone_button.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_button, 4)), var5 + 2, var6 + 1, var7 + 1, var3
               );
               this.setBlockState(
                  var1, Blocks.stone_button.getStateFromMeta(this.getMetadataWithOffset(Blocks.stone_button, 3)), var5 + 2, var6 + 1, var7 - 1, var3
               );
         }
      }

      protected StructureStrongholdPieces.Stronghold.Door getRandomDoor(Random var1) {
         int var2 = var1.nextInt(5);
         switch (var2) {
            case 0:
            case 1:
            default:
               return StructureStrongholdPieces.Stronghold.Door.OPENING;
            case 2:
               return StructureStrongholdPieces.Stronghold.Door.WOOD_DOOR;
            case 3:
               return StructureStrongholdPieces.Stronghold.Door.GRATES;
            case 4:
               return StructureStrongholdPieces.Stronghold.Door.IRON_DOOR;
         }
      }

      protected StructureComponent getNextComponentNormal(
         StructureStrongholdPieces.Stairs2 var1, List<StructureComponent> var2, Random var3, int var4, int var5
      ) {
         if (this.coordBaseMode != null) {
            switch (this.coordBaseMode) {
               case SOUTH:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.minX + var4,
                     this.boundingBox.minY + var5,
                     this.boundingBox.maxZ + 1,
                     this.coordBaseMode,
                     this.getComponentType()
                  );
               case WEST:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.minX - 1,
                     this.boundingBox.minY + var5,
                     this.boundingBox.minZ + var4,
                     this.coordBaseMode,
                     this.getComponentType()
                  );
               case EAST:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.maxX + 1,
                     this.boundingBox.minY + var5,
                     this.boundingBox.minZ + var4,
                     this.coordBaseMode,
                     this.getComponentType()
                  );
               case NORTH:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.minX + var4,
                     this.boundingBox.minY + var5,
                     this.boundingBox.minZ - 1,
                     this.coordBaseMode,
                     this.getComponentType()
                  );
            }
         }

         return null;
      }

      protected StructureComponent getNextComponentX(StructureStrongholdPieces.Stairs2 var1, List<StructureComponent> var2, Random var3, int var4, int var5) {
         if (this.coordBaseMode != null) {
            switch (this.coordBaseMode) {
               case SOUTH:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.minX - 1,
                     this.boundingBox.minY + var4,
                     this.boundingBox.minZ + var5,
                     EnumFacing.WEST,
                     this.getComponentType()
                  );
               case WEST:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.minX + var5,
                     this.boundingBox.minY + var4,
                     this.boundingBox.minZ - 1,
                     EnumFacing.NORTH,
                     this.getComponentType()
                  );
               case EAST:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.minX + var5,
                     this.boundingBox.minY + var4,
                     this.boundingBox.minZ - 1,
                     EnumFacing.NORTH,
                     this.getComponentType()
                  );
               case NORTH:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.minX - 1,
                     this.boundingBox.minY + var4,
                     this.boundingBox.minZ + var5,
                     EnumFacing.WEST,
                     this.getComponentType()
                  );
            }
         }

         return null;
      }

      protected StructureComponent getNextComponentZ(StructureStrongholdPieces.Stairs2 var1, List<StructureComponent> var2, Random var3, int var4, int var5) {
         if (this.coordBaseMode != null) {
            switch (this.coordBaseMode) {
               case SOUTH:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.maxX + 1,
                     this.boundingBox.minY + var4,
                     this.boundingBox.minZ + var5,
                     EnumFacing.EAST,
                     this.getComponentType()
                  );
               case WEST:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.minX + var5,
                     this.boundingBox.minY + var4,
                     this.boundingBox.maxZ + 1,
                     EnumFacing.SOUTH,
                     this.getComponentType()
                  );
               case EAST:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.minX + var5,
                     this.boundingBox.minY + var4,
                     this.boundingBox.maxZ + 1,
                     EnumFacing.SOUTH,
                     this.getComponentType()
                  );
               case NORTH:
                  return StructureStrongholdPieces.func_175953_c(
                     var1,
                     var2,
                     var3,
                     this.boundingBox.maxX + 1,
                     this.boundingBox.minY + var4,
                     this.boundingBox.minZ + var5,
                     EnumFacing.EAST,
                     this.getComponentType()
                  );
            }
         }

         return null;
      }

      protected static boolean canStrongholdGoDeeper(StructureBoundingBox var0) {
         return var0 != null && var0.minY > 10;
      }

      public static enum Door {
         OPENING,
         WOOD_DOOR,
         GRATES,
         IRON_DOOR;
      }
   }
}
