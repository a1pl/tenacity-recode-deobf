package a.core.render.colors;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class C366 extends C72 {
   public static final ResourceLocation amongusModel = new ResourceLocation("Tenacity/Models/amogus.png");
   public static final ResourceLocation rabbitModel = new ResourceLocation("Tenacity/Models/rabbit.png");
   public static boolean enabled = false;
   public static final C52 model = new C52("Model", "Among Us", "Among Us", "Rabbit");
   private static final C52 f2242 = new C52("Among Us Mode", "Random", "Random", "Sync", "Custom");
   private static final C96 f2243 = new C96("Among Us Color", Color.RED);
   private static final Map<Object, Color> f2244 = new HashMap<>();

   public C366() {
      super("Custom Model", C16.RENDER, "Renders an custom model on every player");
      f2242.addParent(model, var0 -> var0.is("Among Us"));
      f2243.addParent(f2242, var0 -> var0.is("Custom"));
      this.addSettings(model, f2242, f2243);
   }

   @Override
   public void onDisable() {
      super.onDisable();
      enabled = false;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      f2244.clear();
      enabled = true;
   }

   @Override
   public void onWorldEvent(C102 var1) {
      f2244.clear();
   }

   public static Color getColor(Entity var0) {
      Color var1 = Color.WHITE;
      String var2 = f2242.getMode();
      switch (var2) {
         case "Sync":
            C179 var4 = C296.getClientColors();
            var1 = C132.interpolateColorsBackAndForth(15, 1, (Color)var4.getFirst(), (Color)var4.getSecond(), false);
            break;
         case "Random":
            if (f2244.containsKey(var0)) {
               var1 = f2244.get(var0);
            } else {
               var1 = C132.getRandomColor();
               f2244.put(var0, var1);
            }
            break;
         case "Custom":
            var1 = f2243.getColor();
      }

      return var1;
   }

   public static double getYOffset() {
      String var0 = model.getMode();
      byte var1 = -1;
      switch (var0.hashCode()) {
         case -1445266750:
            if (var0.equals("Among Us")) {
               var1 = 0;
            }
         default:
            switch (var1) {
               case 0:
                  return 0.25;
               default:
                  return 0.0;
            }
      }
   }
}
