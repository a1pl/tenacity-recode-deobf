package dev.tenacity;

import java.awt.Font;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class C150 implements C389 {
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
    private static final HashMap<C150.FontType, Map<Integer, C215>> f1607 = new HashMap<>();

    public static void setupFonts() {
        for (C150.FontType var3 : C150.FontType.values()) {
            var3.setup();
            HashMap var4 = new HashMap();
            if (var3.hasBold()) {
                for (int var13 : var3.getSizes()) {
                    C215 var9 = new C215(var3.fromSize(var13));
                    var9.setBoldFont(new C215(var3.m733(var13)));
                    var4.put(var13, var9);
                }
            } else {
                for (int var8 : var3.getSizes()) {
                    var4.put(var8, new C215(var3.fromSize(var8)));
                }
            }

            f1607.put(var3, var4);
        }
    }

    private static Font m1403(ResourceLocation par0) {
        try {
            InputStream var1 = Minecraft.getMinecraft().getResourceManager().getResource(par0).getInputStream();
            return Font.createFont(0, var1);
        } catch (Exception var2) {
            var2.printStackTrace();
            System.out.println("Error loading font");
            return new Font("default", 0, 10);
        }
    }

    public enum FontType {
        TENACITY("tenacity", "tenacity-bold", 12, 14, 16, 18, 20, 22, 24, 26, 28, 32, 40, 80),
        TAHOMA("tahoma", "tahoma-bold", 10, 12, 14, 16, 18, 27),
        RUBIK("rubik", "rubik-bold", 13, 18),
        NEVERLOSE("neverlose", 12, 18, 22),
        ICON("icon", 16, 20, 26, 35, 40);

        private final ResourceLocation f876;
        private final ResourceLocation f877;
        private Font f878;
        private Font f879;
        private final int[] f880;

        FontType(String par2, String par3, int... par4) {
            this.f876 = new ResourceLocation("Tenacity/Fonts/" + par2 + ".ttf");
            this.f877 = new ResourceLocation("Tenacity/Fonts/" + par3 + ".ttf");
            this.f880 = par4;
        }

        FontType(String par2, int... par3) {
            this.f876 = new ResourceLocation("Tenacity/Fonts/" + par2 + ".ttf");
            this.f877 = null;
            this.f880 = par3;
        }

        public boolean hasBold() {
            return this.f877 != null;
        }

        public Font fromSize(int par0) {
            return this.f878.deriveFont(0, par0);
        }

        private Font m733(int par0) {
            return this.f879.deriveFont(0, par0);
        }

        public void setup() {
            this.f878 = C150.m1403(this.f876);
            if (this.f877 != null) {
                this.f879 = C150.m1403(this.f877);
            }
        }

        public C215 size(int par0) {
            return C150.f1607.get(this).computeIfAbsent(par0, par0x -> null);
        }

        public C215 boldSize(int par0) {
            return C150.f1607.get(this).get(par0).getBoldFont();
        }

        public ResourceLocation getLocation() {
            return this.f876;
        }

        public ResourceLocation getBoldLocation() {
            return this.f877;
        }

        public Font getFont() {
            return this.f878;
        }

        public Font getBoldFont() {
            return this.f879;
        }

        public int[] getSizes() {
            return this.f880;
        }
    }
}
