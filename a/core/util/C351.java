package a.core.util;

import net.minecraft.util.ResourceLocation;

public class C351 {
   private final C179<Integer, Integer> f2157;
   private final ResourceLocation f2158;
   private final C219 f2159;

   public C351(int var1, C179<Integer, Integer> var2) {
      this.f2157 = var2;
      this.f2159 = var2.getFirst() > 350 ? C219.BIG : C219.SMALL;
      this.f2158 = new ResourceLocation("Tenacity/MainMenu/particles" + var1 + ".png");
   }

   public C179<Integer, Integer> getDimensions() {
      return this.f2157;
   }

   public ResourceLocation getLocation() {
      return this.f2158;
   }

   public C219 getParticleType() {
      return this.f2159;
   }
}
