package net.minecraft.client.renderer.chunk;

import a.core.enum.C124;
import java.util.ArrayDeque;
import java.util.BitSet;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IntegerCache;

public class VisGraph {
   private static final int field_178616_a = (int)Math.pow(16.0, 0.0);
   private static final int field_178614_b = (int)Math.pow(16.0, 1.0);
   private static final int field_178615_c = (int)Math.pow(16.0, 2.0);
   private final BitSet field_178612_d = new BitSet(4096);
   private static final int[] field_178613_e = new int[1352];
   private int field_178611_f = 4096;

   public void func_178606_a(BlockPos var1) {
      if (!C124.enabled) {
         this.field_178612_d.set(getIndex(var1), true);
         this.field_178611_f--;
      }
   }

   private static int getIndex(BlockPos var0) {
      return getIndex(var0.getX() & 15, var0.getY() & 15, var0.getZ() & 15);
   }

   private static int getIndex(int var0, int var1, int var2) {
      return var0 << 0 | var1 << 8 | var2 << 4;
   }

   public SetVisibility computeVisibility() {
      SetVisibility var1 = new SetVisibility();
      if (C124.enabled) {
         var1.setAllVisible(true);
      } else if (4096 - this.field_178611_f < 256) {
         var1.setAllVisible(true);
      } else if (this.field_178611_f == 0) {
         var1.setAllVisible(false);
      } else {
         for (int var5 : field_178613_e) {
            if (!this.field_178612_d.get(var5)) {
               var1.setManyVisible(this.func_178604_a(var5));
            }
         }
      }

      return var1;
   }

   public Set<EnumFacing> func_178609_b(BlockPos var1) {
      return this.func_178604_a(getIndex(var1));
   }

   private Set<EnumFacing> func_178604_a(int var1) {
      EnumSet var2 = EnumSet.noneOf(EnumFacing.class);
      ArrayDeque var3 = new ArrayDeque(384);
      var3.add(IntegerCache.getInteger(var1));
      this.field_178612_d.set(var1, true);

      while (!var3.isEmpty()) {
         int var4 = (Integer)var3.poll();
         this.func_178610_a(var4, var2);

         for (EnumFacing var8 : EnumFacing.VALUES) {
            int var9 = this.func_178603_a(var4, var8);
            if (var9 >= 0 && !this.field_178612_d.get(var9)) {
               this.field_178612_d.set(var9, true);
               var3.add(IntegerCache.getInteger(var9));
            }
         }
      }

      return var2;
   }

   private void func_178610_a(int var1, Set<EnumFacing> var2) {
      int var3 = var1 >> 0 & 15;
      if (var3 == 0) {
         var2.add(EnumFacing.WEST);
      } else if (var3 == 15) {
         var2.add(EnumFacing.EAST);
      }

      int var4 = var1 >> 8 & 15;
      if (var4 == 0) {
         var2.add(EnumFacing.DOWN);
      } else if (var4 == 15) {
         var2.add(EnumFacing.UP);
      }

      int var5 = var1 >> 4 & 15;
      if (var5 == 0) {
         var2.add(EnumFacing.NORTH);
      } else if (var5 == 15) {
         var2.add(EnumFacing.SOUTH);
      }
   }

   private int func_178603_a(int var1, EnumFacing var2) {
      switch (var2) {
         case DOWN:
            if ((var1 >> 8 & 15) == 0) {
               return -1;
            }

            return var1 - field_178615_c;
         case UP:
            if ((var1 >> 8 & 15) == 15) {
               return -1;
            }

            return var1 + field_178615_c;
         case NORTH:
            if ((var1 >> 4 & 15) == 0) {
               return -1;
            }

            return var1 - field_178614_b;
         case SOUTH:
            if ((var1 >> 4 & 15) == 15) {
               return -1;
            }

            return var1 + field_178614_b;
         case WEST:
            if ((var1 >> 0 & 15) == 0) {
               return -1;
            }

            return var1 - field_178616_a;
         case EAST:
            if ((var1 >> 0 & 15) == 15) {
               return -1;
            }

            return var1 + field_178616_a;
         default:
            return -1;
      }
   }

   static {
      int var0 = 0;

      for (int var1 = 0; var1 < 16; var1++) {
         for (int var2 = 0; var2 < 16; var2++) {
            for (int var3 = 0; var3 < 16; var3++) {
               if (var1 == 0 || var1 == 15 || var2 == 0 || var2 == 15 || var3 == 0 || var3 == 15) {
                  field_178613_e[var0++] = getIndex(var1, var2, var3);
               }
            }
         }
      }
   }
}
