package a.core.enum;

import java.awt.Color;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public enum C429 {
   SPEARMINT("Spearmint", new Color(97, 194, 162), new Color(65, 130, 108)),
   JADE_GREEN("Jade Green", new Color(0, 168, 107), new Color(0, 105, 66)),
   GREEN_SPIRIT("Green Spirit", new Color(0, 135, 62), new Color(159, 226, 191), true),
   ROSY_PINK("Rosy Pink", new Color(255, 102, 204), new Color(191, 77, 153)),
   MAGENTA("Magenta", new Color(213, 63, 119), new Color(157, 68, 110)),
   HOT_PINK("Hot Pink", new Color(231, 84, 128), new Color(172, 79, 198), true),
   LAVENDER("Lavender", new Color(219, 166, 247), new Color(152, 115, 172)),
   AMETHYST("Amethyst", new Color(144, 99, 205), new Color(98, 67, 140)),
   PURPLE_FIRE("Purple Fire", new Color(104, 71, 141), new Color(177, 162, 202), true),
   SUNSET_PINK("Sunset Pink", new Color(255, 145, 20), new Color(245, 105, 231), true),
   BLAZE_ORANGE("Blaze Orange", new Color(255, 169, 77), new Color(255, 130, 0)),
   PINK_BLOOD("Pink Blood", new Color(228, 0, 70), new Color(255, 166, 201), true),
   PASTEL("Pastel", new Color(255, 109, 106), new Color(191, 82, 80)),
   NEON_RED("Neon Red", new Color(210, 39, 48), new Color(184, 25, 42)),
   RED_COFFEE("Red Coffee", Color.BLACK, new Color(225, 34, 59)),
   DEEP_OCEAN("Deep Ocean", new Color(60, 82, 145), new Color(0, 20, 64), true),
   CHAMBRAY_BLUE("Chambray Blue", new Color(33, 46, 182), new Color(60, 82, 145)),
   MINT_BLUE("Mint Blue", new Color(66, 158, 157), new Color(40, 94, 93)),
   PACIFIC_BLUE("Pacific Blue", new Color(5, 169, 199), new Color(4, 115, 135)),
   TROPICAL_ICE("Tropical Ice", new Color(102, 255, 209), new Color(6, 149, 255), true),
   TENACITY("Tenacity", C359.INSTANCE.getClientColor(), C359.INSTANCE.getAlternateClientColor(), true),
   RAINBOW("Rainbow", C132.rainbow(15, 1, 0.6F, 1.0F, 1.0F), C132.rainbow(15, 40, 0.6F, 1.0F, 1.0F)),
   ICEBLUE("Ice Blue", new Color(0, 214, 255), new Color(220, 230, 250), true),
   GOTHIC("Gothic", new Color(31, 30, 30), new Color(196, 190, 190), true),
   CREIDA("Creida", new Color(-11644304).brighter().brighter(), new Color(-11644304).darker(), true),
   CREIDA_TWO("Creida Two", new Color(-6632725), new Color(-8406042).darker(), true),
   STEEL_FADE("Steel Fade", new Color(66, 134, 244), new Color(55, 59, 68), true),
   BLOSSOM("Blossom", new Color(226, 208, 249), new Color(49, 119, 115), true),
   BUBBLEGUM("Bubblegum", new Color(243, 145, 216), new Color(152, 165, 243), true),
   CUSTOM_THEME("Custom Theme", C296.color1.getColor(), C296.color2.getColor());

   private static final Map<String, C429> f2625 = new HashMap<>();
   private final String f2626;
   private final C179<Color, Color> f2627;
   private final boolean f2628;

   private C429(String var3, Color var4, Color var5) {
      this(var3, var4, var5, false);
   }

   private C429(String var3, Color var4, Color var5, boolean var6) {
      this.f2626 = var3;
      this.f2627 = C179.of(var4, var5);
      this.f2628 = var6;
   }

   public static void init() {
      Arrays.stream(values()).forEach(var0 -> {
         C429 var10000 = f2625.put(var0.getName(), var0);
      });
   }

   public C179<Color, Color> getColors() {
      if (this.equals(CUSTOM_THEME)) {
         return C296.color1.isRainbow() ? C179.of(C296.color1.getColor(), C296.color1.getAltColor()) : C179.of(C296.color1.getColor(), C296.color2.getColor());
      } else {
         return this.f2627;
      }
   }

   public static C179<Color, Color> getThemeColors(String var0) {
      return get(var0).getColors();
   }

   public static C52 getModeSetting(String var0, String var1) {
      return new C52(var0, var1, Arrays.stream(values()).map(C429::getName).toArray(String[]::new));
   }

   public static C429 get(String var0) {
      return f2625.get(var0);
   }

   public static C429 getCurrentTheme() {
      return get(C296.theme.getMode());
   }

   public String getName() {
      return this.f2626;
   }

   public boolean isGradient() {
      return this.f2628;
   }
}
