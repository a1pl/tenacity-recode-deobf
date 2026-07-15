package net.optifine.reflect;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReflectorRaw {
   // CFNOTE: Made invalid labels!
   // $VF: Accidentally destroyed if statement, the decompiled code is not correct!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Field getField(Class var0, Class var1) {
      label12:// Corpseflower: Invalid label!
      Field[] var2 = var0.getDeclaredFields();
      int var3 = 0;
      if (var3 < var2.length)
      Field var4 = var2[var3];
      if (var4.getType() == var1)
      var4.setAccessible(true);
      return var4;
      var3++;
      return null;
      return null;
   }

   public static Field[] getFields(Class var0, Class var1) {
      try {
         Field[] var2 = var0.getDeclaredFields();
         return getFields(var2, var1);
      } catch (Exception var3) {
         return null;
      }
   }

   // $VF: Accidentally destroyed if statement, the decompiled code is not correct!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Field[] getFields(Field[] var0, Class var1) {
      ArrayList var2 = new ArrayList();
      int var3 = 0;
      if (var3 >= var0.length) {
         return var2.toArray(new Field[var2.size()]);
      } else {
         Field var4 = var0[var3];
         if (var4.getType() == var1)
         var4.setAccessible(true);
         var2.add(var4);
         var3++;
         return null;
      }
   }

   public static Field[] getFieldsAfter(Class var0, Field var1, Class var2) {
      try {
         Field[] var3 = var0.getDeclaredFields();
         List var4 = Arrays.asList(var3);
         int var5 = var4.indexOf(var1);
         if (var5 < 0) {
            return new Field[0];
         } else {
            List var6 = var4.subList(var5 + 1, var4.size());
            Field[] var7 = var6.toArray(new Field[var6.size()]);
            return getFields(var7, var2);
         }
      } catch (Exception var8) {
         return null;
      }
   }

   public static Field[] getFields(Object param0, Field[] param1, Class param2, Object param3) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: new java/util/ArrayList
         // Corpseflower: 3: dup
         // Corpseflower: 4: invokespecial java/util/ArrayList.<init> ()V
         // Corpseflower: 7: astore 4
         // Corpseflower: 9: bipush 0
         // Corpseflower: a: istore 5
         // Corpseflower: targets: block_2, exception -> block_19
      // Corpseflower: block_2:
         // Corpseflower: 0c: iload 5
         // Corpseflower: 0e: aload 1
         // Corpseflower: 0f: arraylength
         // Corpseflower: 10: if_icmpge 81
         // Corpseflower: targets: block_15, block_3, exception -> block_20
      // Corpseflower: block_3:
         // Corpseflower: 13: aload 1
         // Corpseflower: 14: iload 5
         // Corpseflower: 16: aaload
         // Corpseflower: 17: astore 6
         // Corpseflower: 19: aload 6
         // Corpseflower: 1b: invokevirtual java/lang/reflect/Field.getType ()Ljava/lang/Class;
         // Corpseflower: 1e: aload 2
         // Corpseflower: 1f: if_acmpne 7b
         // Corpseflower: targets: block_25, block_4, exception -> block_20
      // Corpseflower: block_4:
         // Corpseflower: 22: aload 6
         // Corpseflower: 24: invokevirtual java/lang/reflect/Field.getModifiers ()I
         // Corpseflower: 27: invokestatic java/lang/reflect/Modifier.isStatic (I)Z
         // Corpseflower: 2a: istore 7
         // Corpseflower: 2c: aload 0
         // Corpseflower: 2d: ifnonnull 35
         // Corpseflower: targets: block_24, block_5, exception -> block_20
      // Corpseflower: block_5:
         // Corpseflower: 30: iload 7
         // Corpseflower: 32: ifeq 7b
         // Corpseflower: targets: block_25, block_24
      // Corpseflower: block_6:
         // Corpseflower: 35: aload 0
         // Corpseflower: 36: ifnull 3e
         // Corpseflower: targets: block_8, block_7
      // Corpseflower: block_7:
         // Corpseflower: 39: iload 7
         // Corpseflower: 3b: ifne 7b
         // Corpseflower: targets: block_25, block_8
      // Corpseflower: block_8:
         // Corpseflower: 3e: aload 6
         // Corpseflower: 40: bipush 1
         // Corpseflower: 41: invokevirtual java/lang/reflect/Field.setAccessible (Z)V
         // Corpseflower: 44: aload 6
         // Corpseflower: 46: aload 0
         // Corpseflower: 47: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
         // Corpseflower: 4a: astore 8
         // Corpseflower: 4c: aload 8
         // Corpseflower: 4e: aload 3
         // Corpseflower: 4f: if_acmpne 5f
         // Corpseflower: targets: block_10, block_9, exception -> block_21
      // Corpseflower: block_9:
         // Corpseflower: 52: aload 4
         // Corpseflower: 54: aload 6
         // Corpseflower: 56: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: 5b: pop
         // Corpseflower: targets: block_25, exception -> block_21
      // Corpseflower: block_10:
         // Corpseflower: 5f: aload 8
         // Corpseflower: 61: ifnull 7b
         // Corpseflower: targets: block_25, block_11
      // Corpseflower: block_11:
         // Corpseflower: 64: aload 3
         // Corpseflower: 65: ifnull 7b
         // Corpseflower: targets: block_25, block_12
      // Corpseflower: block_12:
         // Corpseflower: 68: aload 8
         // Corpseflower: 6a: aload 3
         // Corpseflower: 6b: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
         // Corpseflower: 6e: ifeq 7b
         // Corpseflower: targets: block_25, block_13, exception -> block_19
      // Corpseflower: block_13:
         // Corpseflower: 71: aload 4
         // Corpseflower: 73: aload 6
         // Corpseflower: 75: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: 7a: pop
         // Corpseflower: targets: block_25, exception -> block_19
      // Corpseflower: block_14:
         // Corpseflower: 7b: iinc 5 1
         // Corpseflower: targets: block_2
      // Corpseflower: block_15:
         // Corpseflower: 81: aload 4
         // Corpseflower: 83: aload 4
         // Corpseflower: 85: invokeinterface java/util/List.size ()I 1
         // Corpseflower: 8a: anewarray 20
         // Corpseflower: 8d: invokeinterface java/util/List.toArray ([Ljava/lang/Object;)[Ljava/lang/Object; 2
         // Corpseflower: 92: checkcast [Ljava/lang/reflect/Field;
         // Corpseflower: 95: checkcast [Ljava/lang/reflect/Field;
         // Corpseflower: 98: checkcast [Ljava/lang/reflect/Field;
         // Corpseflower: 9b: astore 5
         // Corpseflower: 9d: aload 5
         // Corpseflower: 9f: areturn
         // Corpseflower: targets: exit, exception -> block_20
      // Corpseflower: block_19:
         // Corpseflower: a0: pop
         // Corpseflower: a1: aconst_null
         // Corpseflower: a2: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_20:
         // Corpseflower: 0: pop
         // Corpseflower: 0: aconst_null
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_21:
         // Corpseflower: 0: pop
         // Corpseflower: 0: aconst_null
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_22:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 10
         // Corpseflower: 0: lookupswitch -4 2 0 -3 1 -2
         // Corpseflower: targets: block_23, block_6, block_14
      // Corpseflower: block_23:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_24
      // Corpseflower: block_24:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 10
         // Corpseflower: targets: block_22
      // Corpseflower: block_25:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 10
         // Corpseflower: targets: block_22
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public static Field getField(Class var0, Class var1, int var2) {
      Field[] var3 = getFields(var0, var1);
      return var2 >= 0 && var2 < var3.length ? var3[var2] : null;
   }

   public static Field getFieldAfter(Class var0, Field var1, Class var2, int var3) {
      Field[] var4 = getFieldsAfter(var0, var1, var2);
      return var3 >= 0 && var3 < var4.length ? var4[var3] : null;
   }

   public static Object getFieldValue(Object var0, Class var1, Class var2) {
      ReflectorField var3 = getReflectorField(var1, var2);
      return var3 == null ? null : (!var3.exists() ? null : Reflector.getFieldValue(var0, var3));
   }

   public static Object getFieldValue(Object var0, Class var1, Class var2, int var3) {
      ReflectorField var4 = getReflectorField(var1, var2, var3);
      return var4 == null ? null : (!var4.exists() ? null : Reflector.getFieldValue(var0, var4));
   }

   public static boolean setFieldValue(Object var0, Class var1, Class var2, Object var3) {
      ReflectorField var4 = getReflectorField(var1, var2);
      return var4 == null ? false : (!var4.exists() ? false : Reflector.setFieldValue(var0, var4, var3));
   }

   public static boolean setFieldValue(Object var0, Class var1, Class var2, int var3, Object var4) {
      ReflectorField var5 = getReflectorField(var1, var2, var3);
      return var5 == null ? false : (!var5.exists() ? false : Reflector.setFieldValue(var0, var5, var4));
   }

   public static ReflectorField getReflectorField(Class var0, Class var1) {
      Field var2 = getField(var0, var1);
      if (var2 == null) {
         return null;
      } else {
         ReflectorClass var3 = new ReflectorClass(var0);
         return new ReflectorField(var3, var2.getName());
      }
   }

   public static ReflectorField getReflectorField(Class var0, Class var1, int var2) {
      Field var3 = getField(var0, var1, var2);
      if (var3 == null) {
         return null;
      } else {
         ReflectorClass var4 = new ReflectorClass(var0);
         return new ReflectorField(var4, var3.getName());
      }
   }
}
