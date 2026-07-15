package a.core.enum;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;

public final class C36 {
   private static final Minecraft f1573 = Minecraft.getMinecraft();
   private static final List<C36.Entry> f1574 = new ArrayList<>();
   private static C36.Rotation f1575 = new C36.Rotation(0.0F, 0.0F);
   private static C36.Rotation f1576 = f1575;
   private static boolean f1577;

   private C36() {
   }

   public static C36.Request request(C36.Rotation var0) {
      return new C36.Request(var0);
   }

   public static C36.Request request(float var0, float var1) {
      return request(new C36.Rotation(var0, var1));
   }

   public static C36.Rotation lookAt(Vec3 var0, Vec3 var1) {
      double var2 = var1.xCoord - var0.xCoord;
      double var4 = var1.yCoord - var0.yCoord;
      double var6 = var1.zCoord - var0.zCoord;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      return new C36.Rotation((float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F, (float)(-Math.toDegrees(Math.atan2(var4, var8))));
   }

   public static C36.Rotation step(C36.Rotation var0, C36.Rotation var1, float var2) {
      float var3 = MathHelper.wrapAngleTo180_float(var1.f1844 - var0.f1844);
      float var4 = var1.f1845 - var0.f1845;
      float var5 = (float)Math.hypot(var3, var4);
      if (var5 <= 1.0E-4F || var2 >= var5) {
         return new C36.Rotation(var0.f1844 + var3, var1.f1845);
      } else if (var2 <= 0.0F) {
         return var0;
      } else {
         float var6 = var2 / var5;
         return new C36.Rotation(var0.f1844 + var3 * var6, var0.f1845 + var4 * var6);
      }
   }

   public static C36.Rotation snapToSensitivity(C36.Rotation var0, C36.Rotation var1, float var2) {
      float var3 = var2 * 0.6F + 0.2F;
      float var4 = var3 * var3 * var3 * 1.2F;
      if (var4 <= 0.0F) {
         return var1;
      } else {
         float var5 = MathHelper.wrapAngleTo180_float(var1.f1844 - var0.f1844);
         float var6 = var1.f1845 - var0.f1845;
         return new C36.Rotation(var0.f1844 + var5 - var5 % var4, var0.f1845 + var6 - var6 % var4);
      }
   }

   public static C36.Rotation resolve(C36.Rotation var0, C36.Rotation var1, float var2, boolean var3) {
      C36.Rotation var4 = step(var0, var1, MathHelper.clamp_float(var2, 0.0F, 180.0F));
      return var3 ? snapToSensitivity(var0, var4, f1573.gameSettings.mouseSensitivity) : var4;
   }

   public static C36.Rotation calculate(C36.Request var0) {
      return resolve(f1575, var0.f2331, var0.f2336, var0.f2337);
   }

   public static C36.Rotation submit(C36.Request var0) {
      if (var0.f2334 == C36.ApplyMode.CALCULATE_ONLY) {
         return calculate(var0);
      } else {
         C36.Rotation var1 = calculate(var0);
         if (var0.f2332 != null) {
            for (int var2 = 0; var2 < f1574.size(); var2++) {
               if (f1574.get(var2).f1502.f2332 == var0.f2332) {
                  f1574.set(var2, new C36.Entry(var0, var1));
                  return var1;
               }
            }
         }

         f1574.add(new C36.Entry(var0, var1));
         return var1;
      }
   }

   public static C36.Rotation getServerRotation() {
      return f1575;
   }

   public static void beginTick(float var0, float var1) {
      f1574.clear();
      f1576 = new C36.Rotation(var0, var1);
      if (!f1577) {
         f1575 = f1576;
      }
   }

   public static C36.Result resolve() {
      C36.Entry var0 = null;

      for (C36.Entry var2 : f1574) {
         if (var0 == null || var2.f1502.f2333 > var0.f1502.f2333) {
            var0 = var2;
         } else if (var2.f1502.f2333 == var0.f1502.f2333 && var2.f1502.f2332 != var0.f1502.f2332) {
            C359.LOGGER.warn("Rotation priority conflict at {} between {} and {}", var2.f1502.f2333, m1374(var0.f1502), m1374(var2.f1502));
         }
      }

      if (var0 == null) {
         f1577 = false;
         f1575 = f1576;
         return null;
      } else {
         f1577 = true;
         f1575 = var0.f1503;
         float var3 = var0.f1502.f2335 == C36.MovementMode.FOLLOW_ROTATION ? var0.f1503.f1844 : f1576.f1844;
         return new C36.Result(var0.f1503, var3, var0.f1502.f2333, var0.f1502.f2334);
      }
   }

   public static void reset() {
      f1574.clear();
      f1577 = false;
   }

   private static String m1374(C36.Request var0) {
      return var0.f2332 == null ? "anonymous" : var0.f2332.getClass().getSimpleName();
   }

   public static enum ApplyMode {
      CALCULATE_ONLY,
      SILENT,
      VISIBLE;
   }

   private static final class Entry {
      private final C36.Request f1502;
      private final C36.Rotation f1503;

      private Entry(C36.Request var1, C36.Rotation var2) {
         this.f1502 = var1;
         this.f1503 = var2;
      }
   }

   public static enum MovementMode {
      FOLLOW_ROTATION,
      KEEP_CLIENT;
   }

   public static final class Request {
      private final C36.Rotation f2331;
      private Object f2332;
      private int f2333;
      private C36.ApplyMode f2334 = C36.ApplyMode.SILENT;
      private C36.MovementMode f2335 = C36.MovementMode.FOLLOW_ROTATION;
      private float f2336 = 180.0F;
      private boolean f2337 = true;

      private Request(C36.Rotation var1) {
         if (var1 == null) {
            throw new IllegalArgumentException("target");
         } else {
            this.f2331 = var1;
         }
      }

      public C36.Request owner(Object var1) {
         this.f2332 = var1;
         return this;
      }

      public C36.Request priority(int var1) {
         this.f2333 = var1;
         return this;
      }

      public C36.Request mode(C36.ApplyMode var1) {
         this.f2334 = var1;
         return this;
      }

      public C36.Request movement(C36.MovementMode var1) {
         this.f2335 = var1;
         return this;
      }

      public C36.Request speed(float var1) {
         this.f2336 = var1;
         return this;
      }

      public C36.Request sensitivityFix(boolean var1) {
         this.f2337 = var1;
         return this;
      }

      public C36.Rotation getTarget() {
         return this.f2331;
      }

      public Object getOwner() {
         return this.f2332;
      }

      public int getPriority() {
         return this.f2333;
      }

      public C36.ApplyMode getApplyMode() {
         return this.f2334;
      }

      public C36.MovementMode getMovementMode() {
         return this.f2335;
      }

      public float getSpeed() {
         return this.f2336;
      }

      public boolean isSensitivityFix() {
         return this.f2337;
      }
   }

   public static final class Result {
      private final C36.Rotation f2117;
      private final float f2118;
      private final int f2119;
      private final C36.ApplyMode f2120;

      private Result(C36.Rotation var1, float var2, int var3, C36.ApplyMode var4) {
         this.f2117 = var1;
         this.f2118 = var2;
         this.f2119 = var3;
         this.f2120 = var4;
      }

      public C36.Rotation getRotation() {
         return this.f2117;
      }

      public float getMovementYaw() {
         return this.f2118;
      }

      public int getPriority() {
         return this.f2119;
      }

      public C36.ApplyMode getApplyMode() {
         return this.f2120;
      }
   }

   public static final class Rotation {
      private final float f1844;
      private final float f1845;

      public Rotation(float var1, float var2) {
         this.f1844 = var1;
         this.f1845 = MathHelper.clamp_float(var2, -90.0F, 90.0F);
      }

      public float getYaw() {
         return this.f1844;
      }

      public float getPitch() {
         return this.f1845;
      }

      public C36.Rotation add(float var1, float var2) {
         return new C36.Rotation(this.f1844 + var1, this.f1845 + var2);
      }
   }
}
