package a.core.render.effects;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import net.minecraft.client.gui.ScaledResolution;

public class C391 implements C387 {
   private final List<C351> f2402 = new ArrayList<>();
   private C357<Integer, Integer> f2403 = C357.of(0, 0);
   private final List<C177> f2404 = new ArrayList<>();
   private final List<C177> f2405 = new ArrayList<>();
   private static final int f2406 = 2;
   private static final int f2407 = 4;

   public C391() {
      this.f2402.add(new C351(1, C179.of(297, 301)));
      this.f2402.add(new C351(2, C179.of(303, 310)));
      this.f2402.add(new C351(3, C179.of(748, 781)));
      this.f2402.add(new C351(4, C179.of(227, 283)));
      this.f2402.add(new C351(5, C179.of(251, 302)));
      this.f2402.add(new C351(6, C179.of(253, 228)));
      this.f2402.add(new C351(7, C179.of(419, 476)));
      this.f2402.add(new C351(8, C179.of(564, 626)));
   }

   public void render() {
      ScaledResolution var1 = new ScaledResolution(mc);
      if (this.f2404.size() < 6) {
         this.f2404.add(new C177(var1, this.m2413()));
      }

      this.f2404.sort(Comparator.<C177>comparingDouble(var0 -> {
         C351 var1x = var0.getParticleImage();
         return var1x.getDimensions().getFirst() + var1x.getDimensions().getSecond();
      }).reversed());

      for (C177 var3 : this.f2404) {
         var3.setX(var3.getInitialX() - var3.getTicks() * 20.0F);
         var3.setY(var3.getInitialY() + var3.getTicks() * (var3.getTicks() * var3.getSpeed() / 7.0F));
         var3.draw();
         float var10000 = var3.getParticleImage().getDimensions().getSecond().intValue() / 2.0F;
         float var5 = var3.getParticleImage().getDimensions().getFirst().intValue() / 2.0F;
         if (var3.getX() + var5 < 0.0F || var3.getY() > var1.getScaledHeight() || var3.getX() > var1.getScaledWidth()) {
            this.f2405.add(var3);
            if (var3.getParticleImage().getParticleType().equals(C219.BIG)) {
               this.f2403.computeSecond(var0 -> Math.max(0, var0 - 1));
            } else {
               this.f2403.computeFirst(var0 -> Math.max(0, var0 - 1));
            }
         }

         var3.setTicks(var3.getTicks() + 0.03F);
      }

      if (this.f2405.size() > 0) {
         this.f2404.removeAll(this.f2405);
         this.f2405.clear();
      }
   }

   private C351 m2413() {
      C219 var1 = this.m2414();
      List var2 = this.f2402.stream().filter(var1x -> var1x.getParticleType().equals(var1)).collect(Collectors.toList());
      return (C351)var2.get((int)(new Random().nextFloat() * (var2.size() - 1)));
   }

   private C219 m2414() {
      if (this.f2403.getFirst() == 0 && this.f2403.getSecond() == 0) {
         this.f2403.computeSecond(var0 -> var0 + 1);
         return C219.BIG;
      } else if (this.f2403.getFirst() < 4) {
         this.f2403.computeFirst(var0 -> var0 + 1);
         return C219.SMALL;
      } else if (this.f2403.getSecond() < 2) {
         this.f2403.computeSecond(var0 -> var0 + 1);
         return C219.BIG;
      } else {
         System.out.println(this.f2403);
         throw new RuntimeException("pranked gg.");
      }
   }
}
