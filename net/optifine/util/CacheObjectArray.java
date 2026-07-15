package net.optifine.util;

import java.util.ArrayDeque;
import net.minecraft.block.state.IBlockState;
import net.minecraft.src.Config;

public class CacheObjectArray {
   private static ArrayDeque<int[]> arrays = new ArrayDeque<>();

   private static synchronized int[] allocateArray(int var0) {
      int[] var1 = arrays.pollLast();
      if (var1 == null || var1.length < var0) {
         var1 = new int[var0];
      }

      return var1;
   }

   public static synchronized void freeArray(int[] var0) {
      if (arrays.size() < 10) {
         arrays.add(var0);
      }
   }

   public static void main(String[] var0) throws Exception {
      testNew(4096, 500000);
      testClone(4096, 500000);
      testNewObj(4096, 500000);
      testCloneObj(4096, 500000);
      testNewObjDyn(IBlockState.class, 4096, 500000);
      long var3 = testNew(4096, 500000);
      long var5 = testClone(4096, 500000);
      long var7 = testNewObj(4096, 500000);
      long var9 = testCloneObj(4096, 500000);
      long var11 = testNewObjDyn(IBlockState.class, 4096, 500000);
      Config.dbg("New: " + var3);
      Config.dbg("Clone: " + var5);
      Config.dbg("NewObj: " + var7);
      Config.dbg("CloneObj: " + var9);
      Config.dbg("NewObjDyn: " + var11);
   }

   private static long testClone(int var0, int var1) {
      long var2 = System.currentTimeMillis();
      int[] var4 = new int[var0];
      int var5 = 0;

      while (var5 < var1) {
         var5++;
      }

      long var7 = System.currentTimeMillis();
      return var7 - var2;
   }

   private static long testNew(int var0, int var1) {
      long var2 = System.currentTimeMillis();
      int var4 = 0;

      while (var4 < var1) {
         var4++;
      }

      long var6 = System.currentTimeMillis();
      return var6 - var2;
   }

   private static long testCloneObj(int var0, int var1) {
      long var2 = System.currentTimeMillis();
      IBlockState[] var4 = new IBlockState[var0];
      int var5 = 0;

      while (var5 < var1) {
         var5++;
      }

      long var7 = System.currentTimeMillis();
      return var7 - var2;
   }

   private static long testNewObj(int var0, int var1) {
      long var2 = System.currentTimeMillis();

      for (int var4 = 0; var4 < var1; var4++) {
         IBlockState[] var10000 = new IBlockState[var0];
      }

      long var6 = System.currentTimeMillis();
      return var6 - var2;
   }

   private static long testNewObjDyn(Class var0, int var1, int var2) {
      long var3 = System.currentTimeMillis();
      int var5 = 0;

      while (var5 < var2) {
         var5++;
      }

      long var7 = System.currentTimeMillis();
      return var7 - var3;
   }
}
