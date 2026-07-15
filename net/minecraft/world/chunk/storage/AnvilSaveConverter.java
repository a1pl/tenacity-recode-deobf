package net.minecraft.world.chunk.storage;

import com.google.common.collect.Lists;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.AnvilConverterException;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.SaveFormatComparator;
import net.minecraft.world.storage.SaveFormatOld;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AnvilSaveConverter extends SaveFormatOld {
   private static final Logger logger = LogManager.getLogger();

   public AnvilSaveConverter(File var1) {
      super(var1);
   }

   @Override
   public String getName() {
      return "Anvil";
   }

   @Override
   public List<SaveFormatComparator> getSaveList() throws AnvilConverterException {
      if (this.savesDirectory != null && this.savesDirectory.exists() && this.savesDirectory.isDirectory()) {
         ArrayList var1 = Lists.newArrayList();
         File[] var2 = this.savesDirectory.listFiles();

         for (File var6 : var2) {
            if (var6.isDirectory()) {
               String var7 = var6.getName();
               WorldInfo var8 = this.getWorldInfo(var7);
               if (var8 != null && (var8.getSaveVersion() == 19132 || var8.getSaveVersion() == 19133)) {
                  boolean var9 = var8.getSaveVersion() != this.getSaveVersion();
                  String var10 = var8.getWorldName();
                  if (StringUtils.isEmpty(var10)) {
                     var10 = var7;
                  }

                  var1.add(
                     new SaveFormatComparator(
                        var7, var10, var8.getLastTimePlayed(), 0L, var8.getGameType(), var9, var8.isHardcoreModeEnabled(), var8.areCommandsAllowed()
                     )
                  );
               }
            }
         }

         return var1;
      } else {
         throw new AnvilConverterException("Unable to read or access folder where game worlds are saved!");
      }
   }

   protected int getSaveVersion() {
      return 19133;
   }

   @Override
   public void flushCache() {
      RegionFileCache.clearRegionFileReferences();
   }

   @Override
   public ISaveHandler getSaveLoader(String var1, boolean var2) {
      return new AnvilSaveHandler(this.savesDirectory, var1, var2);
   }

   @Override
   public boolean isConvertible(String var1) {
      WorldInfo var2 = this.getWorldInfo(var1);
      return var2 != null && var2.getSaveVersion() == 19132;
   }

   @Override
   public boolean isOldMapFormat(String var1) {
      WorldInfo var2 = this.getWorldInfo(var1);
      return var2 != null && var2.getSaveVersion() != this.getSaveVersion();
   }

   @Override
   public boolean convertMapFormat(String var1, IProgressUpdate var2) {
      var2.setLoadingProgress(0);
      ArrayList var3 = Lists.newArrayList();
      ArrayList var4 = Lists.newArrayList();
      ArrayList var5 = Lists.newArrayList();
      File var6 = new File(this.savesDirectory, var1);
      File var7 = new File(var6, "DIM-1");
      File var8 = new File(var6, "DIM1");
      logger.info("Scanning folders...");
      this.addRegionFilesToCollection(var6, var3);
      if (var7.exists()) {
         this.addRegionFilesToCollection(var7, var4);
      }

      if (var8.exists()) {
         this.addRegionFilesToCollection(var8, var5);
      }

      int var9 = var3.size() + var4.size() + var5.size();
      logger.info("Total conversion count is " + var9);
      WorldInfo var10 = this.getWorldInfo(var1);
      Object var11;
      if (var10.getTerrainType() == WorldType.FLAT) {
         var11 = new WorldChunkManagerHell(BiomeGenBase.plains, 0.5F);
      } else {
         var11 = new WorldChunkManager(var10.getSeed(), var10.getTerrainType(), var10.getGeneratorOptions());
      }

      this.convertFile(new File(var6, "region"), var3, (WorldChunkManager)var11, 0, var9, var2);
      this.convertFile(new File(var7, "region"), var4, new WorldChunkManagerHell(BiomeGenBase.hell, 0.0F), var3.size(), var9, var2);
      this.convertFile(new File(var8, "region"), var5, new WorldChunkManagerHell(BiomeGenBase.sky, 0.0F), var3.size() + var4.size(), var9, var2);
      var10.setSaveVersion(19133);
      if (var10.getTerrainType() == WorldType.DEFAULT_1_1) {
         var10.setTerrainType(WorldType.DEFAULT);
      }

      this.createFile(var1);
      ISaveHandler var12 = this.getSaveLoader(var1, false);
      var12.saveWorldInfo(var10);
      return true;
   }

   private void createFile(String var1) {
      File var2 = new File(this.savesDirectory, var1);
      if (!var2.exists()) {
         logger.warn("Unable to create level.dat_mcr backup");
      } else {
         File var3 = new File(var2, "level.dat");
         if (!var3.exists()) {
            logger.warn("Unable to create level.dat_mcr backup");
         } else {
            File var4 = new File(var2, "level.dat_mcr");
            if (!var3.renameTo(var4)) {
               logger.warn("Unable to create level.dat_mcr backup");
            }
         }
      }
   }

   private void convertFile(File var1, Iterable<File> var2, WorldChunkManager var3, int var4, int var5, IProgressUpdate var6) {
      for (File var8 : var2) {
         this.convertChunks(var1, var8, var3, var4, var5, var6);
         var4++;
         int var9 = (int)Math.round(100.0 * var4 / var5);
         var6.setLoadingProgress(var9);
      }
   }

   private void convertChunks(File param1, File param2, WorldChunkManager param3, int param4, int param5, IProgressUpdate param6) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 00: aload 2
         // Corpseflower: 01: invokevirtual java/io/File.getName ()Ljava/lang/String;
         // Corpseflower: 04: astore 7
         // Corpseflower: 06: new net/minecraft/world/chunk/storage/RegionFile
         // Corpseflower: 09: dup
         // Corpseflower: 0a: aload 2
         // Corpseflower: 0b: invokespecial net/minecraft/world/chunk/storage/RegionFile.<init> (Ljava/io/File;)V
         // Corpseflower: 0e: astore 8
         // Corpseflower: 10: new net/minecraft/world/chunk/storage/RegionFile
         // Corpseflower: 13: dup
         // Corpseflower: 14: new java/io/File
         // Corpseflower: 17: dup
         // Corpseflower: 18: aload 1
         // Corpseflower: 19: new java/lang/StringBuilder
         // Corpseflower: 1c: dup
         // Corpseflower: 1d: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 20: aload 7
         // Corpseflower: 22: bipush 0
         // Corpseflower: 23: aload 7
         // Corpseflower: 25: invokevirtual java/lang/String.length ()I
         // Corpseflower: 28: bipush 4
         // Corpseflower: 29: isub
         // Corpseflower: 2a: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
         // Corpseflower: 2d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 30: ldc_w ".mca"
         // Corpseflower: 33: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 36: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 39: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
         // Corpseflower: 3c: invokespecial net/minecraft/world/chunk/storage/RegionFile.<init> (Ljava/io/File;)V
         // Corpseflower: 3f: astore 9
         // Corpseflower: 41: bipush 0
         // Corpseflower: 42: istore 10
         // Corpseflower: targets: block_2, exception -> block_19
      // Corpseflower: block_2:
         // Corpseflower: 44: iload 10
         // Corpseflower: 46: bipush 32
         // Corpseflower: 48: if_icmpge 139
         // Corpseflower: targets: block_27, block_3
      // Corpseflower: block_3:
         // Corpseflower: 4b: bipush 0
         // Corpseflower: 4c: istore 11
         // Corpseflower: targets: block_4
      // Corpseflower: block_4:
         // Corpseflower: 4e: iload 11
         // Corpseflower: 50: bipush 32
         // Corpseflower: 52: if_icmpge e9
         // Corpseflower: targets: block_26, block_5
      // Corpseflower: block_5:
         // Corpseflower: 55: aload 8
         // Corpseflower: 57: iload 10
         // Corpseflower: 59: iload 11
         // Corpseflower: 5b: invokevirtual net/minecraft/world/chunk/storage/RegionFile.isChunkSaved (II)Z
         // Corpseflower: 5e: ifeq e3
         // Corpseflower: targets: block_25, block_6, exception -> block_22
      // Corpseflower: block_6:
         // Corpseflower: 61: aload 9
         // Corpseflower: 63: iload 10
         // Corpseflower: 65: iload 11
         // Corpseflower: 67: invokevirtual net/minecraft/world/chunk/storage/RegionFile.isChunkSaved (II)Z
         // Corpseflower: 6a: ifne e3
         // Corpseflower: targets: block_25, block_7, exception -> block_22
      // Corpseflower: block_7:
         // Corpseflower: 6d: aload 8
         // Corpseflower: 6f: iload 10
         // Corpseflower: 71: iload 11
         // Corpseflower: 73: invokevirtual net/minecraft/world/chunk/storage/RegionFile.getChunkDataInputStream (II)Ljava/io/DataInputStream;
         // Corpseflower: 76: astore 12
         // Corpseflower: 78: aload 12
         // Corpseflower: 7a: ifnonnull 8b
         // Corpseflower: targets: block_9, block_8, exception -> block_22
      // Corpseflower: block_8:
         // Corpseflower: 7d: getstatic net/minecraft/world/chunk/storage/AnvilSaveConverter.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 80: ldc_w "Failed to fetch input stream"
         // Corpseflower: 83: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;)V 2
         // Corpseflower: targets: block_25, exception -> block_22
      // Corpseflower: block_9:
         // Corpseflower: 8b: aload 12
         // Corpseflower: 8d: invokestatic net/minecraft/nbt/CompressedStreamTools.read (Ljava/io/DataInputStream;)Lnet/minecraft/nbt/NBTTagCompound;
         // Corpseflower: 90: astore 13
         // Corpseflower: 92: aload 12
         // Corpseflower: 94: invokevirtual java/io/DataInputStream.close ()V
         // Corpseflower: 97: aload 13
         // Corpseflower: 99: ldc_w "Level"
         // Corpseflower: 9c: invokevirtual net/minecraft/nbt/NBTTagCompound.getCompoundTag (Ljava/lang/String;)Lnet/minecraft/nbt/NBTTagCompound;
         // Corpseflower: 9f: astore 14
         // Corpseflower: a1: aload 14
         // Corpseflower: a3: invokestatic net/minecraft/world/chunk/storage/ChunkLoader.load (Lnet/minecraft/nbt/NBTTagCompound;)Lnet/minecraft/world/chunk/storage/ChunkLoader$AnvilConverterData;
         // Corpseflower: a6: astore 15
         // Corpseflower: a8: new net/minecraft/nbt/NBTTagCompound
         // Corpseflower: ab: dup
         // Corpseflower: ac: invokespecial net/minecraft/nbt/NBTTagCompound.<init> ()V
         // Corpseflower: af: astore 16
         // Corpseflower: b1: new net/minecraft/nbt/NBTTagCompound
         // Corpseflower: b4: dup
         // Corpseflower: b5: invokespecial net/minecraft/nbt/NBTTagCompound.<init> ()V
         // Corpseflower: b8: astore 17
         // Corpseflower: ba: aload 16
         // Corpseflower: bc: ldc_w "Level"
         // Corpseflower: bf: aload 17
         // Corpseflower: c1: invokevirtual net/minecraft/nbt/NBTTagCompound.setTag (Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)V
         // Corpseflower: c4: aload 15
         // Corpseflower: c6: aload 17
         // Corpseflower: c8: aload 3
         // Corpseflower: c9: invokestatic net/minecraft/world/chunk/storage/ChunkLoader.convertToAnvilFormat (Lnet/minecraft/world/chunk/storage/ChunkLoader$AnvilConverterData;Lnet/minecraft/nbt/NBTTagCompound;Lnet/minecraft/world/biome/WorldChunkManager;)V
         // Corpseflower: cc: aload 9
         // Corpseflower: ce: iload 10
         // Corpseflower: d0: iload 11
         // Corpseflower: d2: invokevirtual net/minecraft/world/chunk/storage/RegionFile.getChunkDataOutputStream (II)Ljava/io/DataOutputStream;
         // Corpseflower: d5: astore 18
         // Corpseflower: d7: aload 16
         // Corpseflower: d9: aload 18
         // Corpseflower: db: invokestatic net/minecraft/nbt/CompressedStreamTools.write (Lnet/minecraft/nbt/NBTTagCompound;Ljava/io/DataOutput;)V
         // Corpseflower: targets: block_28, exception -> block_22
      // Corpseflower: block_10:
         // Corpseflower: e3: iinc 11 1
         // Corpseflower: targets: block_4
      // Corpseflower: block_11:
         // Corpseflower: 0e9: ldc2_w 100.0
         // Corpseflower: 0ec: iload 4
         // Corpseflower: 0ee: sipush 1024
         // Corpseflower: 0f1: imul
         // Corpseflower: 0f2: i2d
         // Corpseflower: 0f3: dmul
         // Corpseflower: 0f4: iload 5
         // Corpseflower: 0f6: sipush 1024
         // Corpseflower: 0f9: imul
         // Corpseflower: 0fa: i2d
         // Corpseflower: 0fb: ddiv
         // Corpseflower: 0fc: invokestatic java/lang/Math.round (D)J
         // Corpseflower: 0ff: l2i
         // Corpseflower: 100: istore 11
         // Corpseflower: 102: ldc2_w 100.0
         // Corpseflower: 105: iload 10
         // Corpseflower: 107: bipush 1
         // Corpseflower: 108: iadd
         // Corpseflower: 109: bipush 32
         // Corpseflower: 10b: imul
         // Corpseflower: 10c: iload 4
         // Corpseflower: 10e: sipush 1024
         // Corpseflower: 111: imul
         // Corpseflower: 112: iadd
         // Corpseflower: 113: i2d
         // Corpseflower: 114: dmul
         // Corpseflower: 115: iload 5
         // Corpseflower: 117: sipush 1024
         // Corpseflower: 11a: imul
         // Corpseflower: 11b: i2d
         // Corpseflower: 11c: ddiv
         // Corpseflower: 11d: invokestatic java/lang/Math.round (D)J
         // Corpseflower: 120: l2i
         // Corpseflower: 121: istore 12
         // Corpseflower: 123: iload 12
         // Corpseflower: 125: iload 11
         // Corpseflower: 127: if_icmple 133
         // Corpseflower: targets: block_13, block_12, exception -> block_21
      // Corpseflower: block_12:
         // Corpseflower: 12a: aload 6
         // Corpseflower: 12c: iload 12
         // Corpseflower: 12e: invokeinterface net/minecraft/util/IProgressUpdate.setLoadingProgress (I)V 2
         // Corpseflower: targets: block_13, exception -> block_21
      // Corpseflower: block_13:
         // Corpseflower: 133: iinc 10 1
         // Corpseflower: targets: block_2
      // Corpseflower: block_14:
         // Corpseflower: 139: aload 8
         // Corpseflower: 13b: invokevirtual net/minecraft/world/chunk/storage/RegionFile.close ()V
         // Corpseflower: 13e: aload 9
         // Corpseflower: 140: invokevirtual net/minecraft/world/chunk/storage/RegionFile.close ()V
         // Corpseflower: targets: block_17, exception -> block_19
      // Corpseflower: block_17:
         // Corpseflower: 14d: return
         // Corpseflower: targets: exit
      // Corpseflower: block_19:
         // Corpseflower: 146: astore 7
         // Corpseflower: 148: aload 7
         // Corpseflower: 14a: invokevirtual java/io/IOException.printStackTrace ()V
         // Corpseflower: targets: block_17
      // Corpseflower: block_20:
         // Corpseflower: de: aload 18
         // Corpseflower: e0: invokevirtual java/io/DataOutputStream.close ()V
         // Corpseflower: targets: block_25, exception -> block_22
      // Corpseflower: block_21:
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: invokevirtual java/io/IOException.printStackTrace ()V
         // Corpseflower: targets: block_17
      // Corpseflower: block_22:
         // Corpseflower: 0: astore 7
         // Corpseflower: 0: aload 7
         // Corpseflower: 0: invokevirtual java/io/IOException.printStackTrace ()V
         // Corpseflower: targets: block_17
      // Corpseflower: block_23:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 23
         // Corpseflower: 0: lookupswitch -6 4 0 -5 1 -4 2 -3 3 -2
         // Corpseflower: targets: block_24, block_10, block_11, block_14, block_20
      // Corpseflower: block_24:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_25
      // Corpseflower: block_25:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 23
         // Corpseflower: targets: block_23
      // Corpseflower: block_26:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 23
         // Corpseflower: targets: block_23
      // Corpseflower: block_27:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 23
         // Corpseflower: targets: block_23
      // Corpseflower: block_28:
         // Corpseflower: 0: iconst_3
         // Corpseflower: 0: istore 23
         // Corpseflower: targets: block_23
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   private void addRegionFilesToCollection(File var1, Collection<File> var2) {
      File var3 = new File(var1, "region");
      File[] var4 = var3.listFiles(new FilenameFilter() {
         @Override
         public boolean accept(File var1, String var2x) {
            return var2x.endsWith(".mcr");
         }
      });
      if (var4 != null) {
         Collections.addAll(var2, var4);
      }
   }
}
