package net.optifine.util;

import net.minecraft.util.BlockPos;
import net.minecraft.world.chunk.Chunk;
import net.optifine.reflect.Reflector;
import net.optifine.reflect.ReflectorClass;
import net.optifine.reflect.ReflectorField;

public class ChunkUtils {
   private static ReflectorClass chunkClass = new ReflectorClass(Chunk.class);
   private static ReflectorField fieldHasEntities = findFieldHasEntities();
   private static ReflectorField fieldPrecipitationHeightMap = new ReflectorField(chunkClass, int[].class, 0);

   public static boolean hasEntities(Chunk var0) {
      return Reflector.getFieldValueBoolean(var0, fieldHasEntities, true);
   }

   public static int getPrecipitationHeight(Chunk var0, BlockPos var1) {
      int[] var2 = (int[])Reflector.getFieldValue(var0, fieldPrecipitationHeightMap);
      if (var2 != null && var2.length == 256) {
         int var3 = var1.getX() & 15;
         int var4 = var1.getZ() & 15;
         int var5 = var3 | var4 << 4;
         int var6 = var2[var5];
         if (var6 >= 0) {
            return var6;
         } else {
            BlockPos var7 = var0.getPrecipitationHeight(var1);
            return var7.getY();
         }
      } else {
         return -1;
      }
   }

   private static ReflectorField findFieldHasEntities() {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 00: new net/minecraft/world/chunk/Chunk
         // Corpseflower: 03: dup
         // Corpseflower: 04: aconst_null
         // Corpseflower: 05: checkcast net/minecraft/world/World
         // Corpseflower: 08: bipush 0
         // Corpseflower: 09: bipush 0
         // Corpseflower: 0a: invokespecial net/minecraft/world/chunk/Chunk.<init> (Lnet/minecraft/world/World;II)V
         // Corpseflower: 0d: astore 0
         // Corpseflower: 0e: new java/util/ArrayList
         // Corpseflower: 11: dup
         // Corpseflower: 12: invokespecial java/util/ArrayList.<init> ()V
         // Corpseflower: 15: astore 1
         // Corpseflower: 16: new java/util/ArrayList
         // Corpseflower: 19: dup
         // Corpseflower: 1a: invokespecial java/util/ArrayList.<init> ()V
         // Corpseflower: 1d: astore 2
         // Corpseflower: 1e: ldc net/minecraft/world/chunk/Chunk
         // Corpseflower: 20: invokevirtual java/lang/Class.getDeclaredFields ()[Ljava/lang/reflect/Field;
         // Corpseflower: 23: astore 3
         // Corpseflower: 24: bipush 0
         // Corpseflower: 25: istore 4
         // Corpseflower: targets: block_2, exception -> block_25
      // Corpseflower: block_2:
         // Corpseflower: 27: iload 4
         // Corpseflower: 29: aload 3
         // Corpseflower: 2a: arraylength
         // Corpseflower: 2b: if_icmpge 61
         // Corpseflower: targets: block_6, block_3, exception -> block_25
      // Corpseflower: block_3:
         // Corpseflower: 2e: aload 3
         // Corpseflower: 2f: iload 4
         // Corpseflower: 31: aaload
         // Corpseflower: 32: astore 5
         // Corpseflower: 34: aload 5
         // Corpseflower: 36: invokevirtual java/lang/reflect/Field.getType ()Ljava/lang/Class;
         // Corpseflower: 39: getstatic java/lang/Boolean.TYPE Ljava/lang/Class;
         // Corpseflower: 3c: if_acmpne 5b
         // Corpseflower: targets: block_5, block_4, exception -> block_25
      // Corpseflower: block_4:
         // Corpseflower: 3f: aload 5
         // Corpseflower: 41: bipush 1
         // Corpseflower: 42: invokevirtual java/lang/reflect/Field.setAccessible (Z)V
         // Corpseflower: 45: aload 1
         // Corpseflower: 46: aload 5
         // Corpseflower: 48: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: 4d: pop
         // Corpseflower: 4e: aload 2
         // Corpseflower: 4f: aload 5
         // Corpseflower: 51: aload 0
         // Corpseflower: 52: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
         // Corpseflower: 55: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: 5a: pop
         // Corpseflower: targets: block_5, exception -> block_25
      // Corpseflower: block_5:
         // Corpseflower: 5b: iinc 4 1
         // Corpseflower: targets: block_2
      // Corpseflower: block_6:
         // Corpseflower: 61: aload 0
         // Corpseflower: 62: bipush 0
         // Corpseflower: 63: invokevirtual net/minecraft/world/chunk/Chunk.setHasEntities (Z)V
         // Corpseflower: 66: new java/util/ArrayList
         // Corpseflower: 69: dup
         // Corpseflower: 6a: invokespecial java/util/ArrayList.<init> ()V
         // Corpseflower: 6d: astore 4
         // Corpseflower: 6f: aload 1
         // Corpseflower: 70: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
         // Corpseflower: 75: astore 5
         // Corpseflower: targets: block_7, exception -> block_25
      // Corpseflower: block_7:
         // Corpseflower: 77: aload 5
         // Corpseflower: 79: invokeinterface java/util/Iterator.hasNext ()Z 1
         // Corpseflower: 7e: ifeq a2
         // Corpseflower: targets: block_9, block_8, exception -> block_25
      // Corpseflower: block_8:
         // Corpseflower: 81: aload 5
         // Corpseflower: 83: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // Corpseflower: 88: astore 6
         // Corpseflower: 8a: aload 6
         // Corpseflower: 8c: checkcast java/lang/reflect/Field
         // Corpseflower: 8f: astore 7
         // Corpseflower: 91: aload 4
         // Corpseflower: 93: aload 7
         // Corpseflower: 95: aload 0
         // Corpseflower: 96: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
         // Corpseflower: 99: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: 9e: pop
         // Corpseflower: targets: block_7, exception -> block_25
      // Corpseflower: block_9:
         // Corpseflower: a2: aload 0
         // Corpseflower: a3: bipush 1
         // Corpseflower: a4: invokevirtual net/minecraft/world/chunk/Chunk.setHasEntities (Z)V
         // Corpseflower: a7: new java/util/ArrayList
         // Corpseflower: aa: dup
         // Corpseflower: ab: invokespecial java/util/ArrayList.<init> ()V
         // Corpseflower: ae: astore 5
         // Corpseflower: b0: aload 1
         // Corpseflower: b1: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
         // Corpseflower: b6: astore 6
         // Corpseflower: targets: block_10, exception -> block_25
      // Corpseflower: block_10:
         // Corpseflower: b8: aload 6
         // Corpseflower: ba: invokeinterface java/util/Iterator.hasNext ()Z 1
         // Corpseflower: bf: ifeq e3
         // Corpseflower: targets: block_12, block_11, exception -> block_25
      // Corpseflower: block_11:
         // Corpseflower: c2: aload 6
         // Corpseflower: c4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // Corpseflower: c9: astore 7
         // Corpseflower: cb: aload 7
         // Corpseflower: cd: checkcast java/lang/reflect/Field
         // Corpseflower: d0: astore 8
         // Corpseflower: d2: aload 5
         // Corpseflower: d4: aload 8
         // Corpseflower: d6: aload 0
         // Corpseflower: d7: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
         // Corpseflower: da: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: df: pop
         // Corpseflower: targets: block_10, exception -> block_25
      // Corpseflower: block_12:
         // Corpseflower: e3: new java/util/ArrayList
         // Corpseflower: e6: dup
         // Corpseflower: e7: invokespecial java/util/ArrayList.<init> ()V
         // Corpseflower: ea: astore 6
         // Corpseflower: ec: bipush 0
         // Corpseflower: ed: istore 7
         // Corpseflower: targets: block_13, exception -> block_25
      // Corpseflower: block_13:
         // Corpseflower: ef: iload 7
         // Corpseflower: f1: aload 1
         // Corpseflower: f2: invokeinterface java/util/List.size ()I 1
         // Corpseflower: f7: if_icmpge 158
         // Corpseflower: targets: block_18, block_14, exception -> block_26
      // Corpseflower: block_14:
         // Corpseflower: 0fa: aload 1
         // Corpseflower: 0fb: iload 7
         // Corpseflower: 0fd: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // Corpseflower: 102: checkcast java/lang/reflect/Field
         // Corpseflower: 105: astore 8
         // Corpseflower: 107: aload 4
         // Corpseflower: 109: iload 7
         // Corpseflower: 10b: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // Corpseflower: 110: checkcast java/lang/Boolean
         // Corpseflower: 113: astore 9
         // Corpseflower: 115: aload 5
         // Corpseflower: 117: iload 7
         // Corpseflower: 119: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // Corpseflower: 11e: checkcast java/lang/Boolean
         // Corpseflower: 121: astore 10
         // Corpseflower: 123: aload 9
         // Corpseflower: 125: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 128: ifne 152
         // Corpseflower: targets: block_17, block_15, exception -> block_26
      // Corpseflower: block_15:
         // Corpseflower: 12b: aload 10
         // Corpseflower: 12d: invokevirtual java/lang/Boolean.booleanValue ()Z
         // Corpseflower: 130: ifeq 152
         // Corpseflower: targets: block_17, block_16, exception -> block_26
      // Corpseflower: block_16:
         // Corpseflower: 133: aload 6
         // Corpseflower: 135: aload 8
         // Corpseflower: 137: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: 13c: pop
         // Corpseflower: 13d: aload 2
         // Corpseflower: 13e: iload 7
         // Corpseflower: 140: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // Corpseflower: 145: checkcast java/lang/Boolean
         // Corpseflower: 148: astore 11
         // Corpseflower: 14a: aload 8
         // Corpseflower: 14c: aload 0
         // Corpseflower: 14d: aload 11
         // Corpseflower: 14f: invokevirtual java/lang/reflect/Field.set (Ljava/lang/Object;Ljava/lang/Object;)V
         // Corpseflower: targets: block_17, exception -> block_26
      // Corpseflower: block_17:
         // Corpseflower: 152: iinc 7 1
         // Corpseflower: targets: block_13
      // Corpseflower: block_18:
         // Corpseflower: 158: aload 6
         // Corpseflower: 15a: invokeinterface java/util/List.size ()I 1
         // Corpseflower: 15f: bipush 1
         // Corpseflower: 160: if_icmpne 17a
         // Corpseflower: targets: block_23, block_19, exception -> block_26
      // Corpseflower: block_19:
         // Corpseflower: 163: aload 6
         // Corpseflower: 165: bipush 0
         // Corpseflower: 166: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // Corpseflower: 16b: checkcast java/lang/reflect/Field
         // Corpseflower: 16e: astore 7
         // Corpseflower: 170: new net/optifine/reflect/ReflectorField
         // Corpseflower: 173: dup
         // Corpseflower: 174: aload 7
         // Corpseflower: 176: invokespecial net/optifine/reflect/ReflectorField.<init> (Ljava/lang/reflect/Field;)V
         // Corpseflower: 179: areturn
         // Corpseflower: targets: exit, exception -> block_26
      // Corpseflower: block_23:
         // Corpseflower: 1a1: ldc "Error finding Chunk.hasEntities"
         // Corpseflower: 1a3: invokestatic net/minecraft/src/Config.warn (Ljava/lang/String;)V
         // Corpseflower: 1a6: new net/optifine/reflect/ReflectorField
         // Corpseflower: 1a9: dup
         // Corpseflower: 1aa: new net/optifine/reflect/ReflectorClass
         // Corpseflower: 1ad: dup
         // Corpseflower: 1ae: ldc net/minecraft/world/chunk/Chunk
         // Corpseflower: 1b0: invokespecial net/optifine/reflect/ReflectorClass.<init> (Ljava/lang/Class;)V
         // Corpseflower: 1b3: ldc "hasEntities"
         // Corpseflower: 1b5: invokespecial net/optifine/reflect/ReflectorField.<init> (Lnet/optifine/reflect/ReflectorClass;Ljava/lang/String;)V
         // Corpseflower: 1b8: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_25:
         // Corpseflower: 17d: astore 0
         // Corpseflower: 17e: new java/lang/StringBuilder
         // Corpseflower: 181: dup
         // Corpseflower: 182: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 185: aload 0
         // Corpseflower: 186: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
         // Corpseflower: 189: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
         // Corpseflower: 18c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 18f: ldc " "
         // Corpseflower: 191: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 194: aload 0
         // Corpseflower: 195: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 198: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 19b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 19e: invokestatic net/minecraft/src/Config.warn (Ljava/lang/String;)V
         // Corpseflower: targets: block_23
      // Corpseflower: block_26:
         // Corpseflower: 0: astore 0
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
         // Corpseflower: 0: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: ldc " "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: invokestatic net/minecraft/src/Config.warn (Ljava/lang/String;)V
         // Corpseflower: targets: block_23
      throw new IllegalStateException("Corpseflower linearized fallback");
   }
}
