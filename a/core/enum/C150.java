package a.core.enum;

import java.awt.Font;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class C150 implements C387 {
   public static final String BUG = "a";
   public static final String LIST = "b";
   public static final String BOMB = "c";
   public static final String EYE = "d";
   public static final String PERSON = "e";
   public static final String WHEELCHAIR = "f";
   public static final String SCRIPT = "g";
   public static final String SKIP_LEFT = "h";
   public static final String PAUSE = "i";
   public static final String PLAY = "j";
   public static final String SKIP_RIGHT = "k";
   public static final String SHUFFLE = "l";
   public static final String INFO = "m";
   public static final String SETTINGS = "n";
   public static final String CHECKMARK = "o";
   public static final String XMARK = "p";
   public static final String TRASH = "q";
   public static final String WARNING = "r";
   public static final String FOLDER = "s";
   public static final String LOAD = "t";
   public static final String SAVE = "u";
   public static final String UPVOTE_OUTLINE = "v";
   public static final String UPVOTE = "w";
   public static final String DOWNVOTE_OUTLINE = "x";
   public static final String DOWNVOTE = "y";
   public static final String DROPDOWN_ARROW = "z";
   public static final String PIN = "s";
   public static final String EDIT = "A";
   public static final String SEARCH = "B";
   public static final String UPLOAD = "C";
   public static final String REFRESH = "D";
   public static final String ADD_FILE = "E";
   public static final String STAR_OUTLINE = "F";
   public static final String STAR = "G";
   private static final HashMap<C150.FontType, Map<Integer, C213>> f1542 = new HashMap<>();

   public static void setupFonts() {
      for (C150.FontType var3 : C150.FontType.values()) {
         var3.setup();
         HashMap var4 = new HashMap();
         if (var3.hasBold()) {
            for (int var13 : var3.getSizes()) {
               C213 var9 = new C213(var3.fromSize(var13));
               var9.setBoldFont(new C213(var3.m718(var13)));
               var4.put(var13, var9);
            }
         } else {
            for (int var8 : var3.getSizes()) {
               var4.put(var8, new C213(var3.fromSize(var8)));
            }
         }

         f1542.put(var3, var4);
      }
   }

   private static Font m1336(ResourceLocation var0) {
      try {
         InputStream var1 = Minecraft.getMinecraft().getResourceManager().getResource(var0).getInputStream();
         return Font.createFont(0, var1);
      } catch (Exception var2) {
         var2.printStackTrace();
         System.out.println("Error loading font");
         return new Font("default", 0, 10);
      }
   }

   public static enum FontType {
      TENACITY("tenacity", "tenacity-bold", 12, 14, 16, 18, 20, 22, 24, 26, 28, 32, 40, 80),
      TAHOMA("tahoma", "tahoma-bold", 10, 12, 14, 16, 18, 27),
      RUBIK("rubik", "rubik-bold", 13, 18),
      NEVERLOSE("neverlose", 12, 18, 22),
      ICON("icon", 16, 20, 26, 35, 40);

      private final ResourceLocation f842;
      private final ResourceLocation f843;
      private Font f844;
      private Font f845;
      private final int[] f846;

      private FontType(String var3, String var4, int... var5) {
         this.f842 = new ResourceLocation("Tenacity/Fonts/" + var3 + ".ttf");
         this.f843 = new ResourceLocation("Tenacity/Fonts/" + var4 + ".ttf");
         this.f846 = var5;
      }

      private FontType(String var3, int... var4) {
         this.f842 = new ResourceLocation("Tenacity/Fonts/" + var3 + ".ttf");
         this.f843 = null;
         this.f846 = var4;
      }

      public boolean hasBold() {
         return this.f843 != null;
      }

      public Font fromSize(int var1) {
         return this.f844.deriveFont(0, var1);
      }

      private Font m718(int var1) {
         return this.f845.deriveFont(0, var1);
      }

      public void setup() {
         this.f844 = C150.m1336(this.f842);
         if (this.f843 != null) {
            this.f845 = C150.m1336(this.f843);
         }
      }

      public C213 size(int var1) {
         return C150.f1542.get(this).computeIfAbsent(var1, var0 -> null);
      }

      public C213 boldSize(int var1) {
         return C150.f1542.get(this).get(var1).getBoldFont();
      }

      public ResourceLocation getLocation() {
         return this.f842;
      }

      public ResourceLocation getBoldLocation() {
         return this.f843;
      }

      public Font getFont() {
         return this.f844;
      }

      public Font getBoldFont() {
         return this.f845;
      }

      public int[] getSizes() {
         return this.f846;
      }
   }
}
