package a.core.enum;

import net.minecraft.entity.Entity;
import net.minecraft.util.MovingObjectPosition;

public final class C232 extends C121.StateEvent {
   private final C232.Source f1331;
   private final MovingObjectPosition f1332;
   private final Entity f1333;

   private C232(C232.Source var1, MovingObjectPosition var2, Entity var3) {
      this.f1331 = var1;
      this.f1332 = var2;
      this.f1333 = var3;
   }

   public static C232 click(MovingObjectPosition var0) {
      return new C232(C232.Source.CLICK, var0, var0 == null ? null : var0.entityHit);
   }

   public static C232 direct(Entity var0) {
      return new C232(C232.Source.DIRECT, null, var0);
   }

   public C232.Source getSource() {
      return this.f1331;
   }

   public MovingObjectPosition getHitResult() {
      return this.f1332;
   }

   public Entity getTargetEntity() {
      return this.f1333;
   }

   public static enum Source {
      CLICK,
      DIRECT;
   }
}
