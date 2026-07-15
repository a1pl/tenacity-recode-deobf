package a.core.event;

import net.minecraft.world.World;

public class C102 extends C121 {
   public final World world;

   public C102(World var1) {
      this.world = var1;
   }

   public static class Load extends C102 {
      public Load(World var1) {
         super(var1);
      }
   }

   public static class Unload extends C102 {
      public Unload(World var1) {
         super(var1);
      }
   }
}
