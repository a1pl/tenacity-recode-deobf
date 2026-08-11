package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Optional;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C207 implements C389 {
    private static int f1244;
    private transient int f1245;
    private static String[] f1246 = new String[13];

    public C207() {
        int var4 = 2050664157 ^ 158024150;
        C207 var1 = this;
        var1./* $VF: Unable to resugar constructor */<init>();

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 258923764:
                    var4 = 2111829013 ^ var4;
                case 514476064:
                    var4 = 1982307874 ^ 728402740 ^ Integer.parseInt("1405289992");
                    this.f1245 = 237266736 ^ f1244;
                    var4 = 573579648 ^ var4;
                    return;
                case 1277774933:
                default:
                    throw new RuntimeException();
                case 1488851888:
            }
        }
    }

    public C410 getCustomFont(String par0, int par1) {
        int var18 = 212922957 ^ 249581500 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -819365783) {
            var18 ^= 1372385593;
            C150.FontType[] var3 = C150.FontType.values();
            Stream var6 = Arrays.stream(var3);
            String var4 = par0;
            Predicate var13 = par1x -> {
                int var8x = 117603611 ^ 83753040 ^ 898758092;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == -1284275143) {
                    var8x = 1325163243 ^ var8x;
                    C150.FontType var2 = par1x;
                    String var4x = var2.name();
                    String var3x = var4;
                    return var4x.equals(var3x);
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) != -1284275143) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (128822526 ^ var8x)) {
                        int var10000x = 856211083 ^ var8x;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == -997158045
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (419908640 ^ var8x)) {
                            var10000x = 450190656 ^ var8x;
                            throw new IOException();
                        }
                    }
                }
            };
            Stream var7 = var6.filter(var13);
            Optional var8 = var7.findFirst();
            C150.FontType var14 = C150.FontType.TENACITY;
            Object var9 = var8.orElse(var14);
            C150.FontType var10 = (C150.FontType)var9;
            C150.FontType var5 = var10;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1095692707) {
                var18 = 162892198 ^ var18;
                C150.FontType var11 = var5;
                int var15 = par1;
                return var11.size(var15);
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -819365783) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1899851453 ^ var18)) {
                int var10000 = 1194337951 ^ var18;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1095692707
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (293625263 ^ var18)) {
                    var10000 = 224414519 ^ var18;
                    throw new IOException();
                }
            }
        }
    }

    public C410 getMinecraftFontRenderer() {
        int var5 = 1083447788 ^ 400501677 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1744111083) {
            var5 = 1257815020 ^ var5;
            Minecraft var1 = mc;
            return var1.fontRendererObj;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1744111083) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (548845109 ^ var5)) {
                int var10000 = 566690314 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 808508041
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1970921585 ^ var5)) {
                    var10000 = 1416254559 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C410 getTenacityFont14() {
        int var4 = 1860904858 ^ 609460040 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -2006363789) {
            var4 = 875317907 ^ var4;
            return tenacityFont14;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -2006363789) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (2069182638 ^ var4)) {
                int var10000 = 1727674261 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 688588266
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (486774886 ^ var4)) {
                    var10000 = 773044769 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public C410 getTenacityFont16() {
        int var4 = 910145680 ^ 1517121278 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1086708590) {
            var4 = 81817802 ^ var4;
            return tenacityFont16;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1741053246) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1282661395 ^ var4)) {
                int var10000 = 397589561 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1086708590
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1257480216 ^ var4)) {
                    var10000 = 1139146476 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C410 getTenacityFont18() {
        int var4 = 1712572282 ^ 456815465 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 887175034) {
            var4 = 1059193024 ^ var4;
            return tenacityFont18;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -839831173) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (906023227 ^ var4)) {
                int var10000 = 584689379 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 887175034
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1602927409 ^ var4)) {
                    var10000 = 1768101930 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C410 getTenacityFont20() {
        int var4 = 1819700928 ^ 608643146 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1675189325) {
            var4 = 1103219198 ^ var4;
            return tenacityFont20;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1842811839) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1596665814 ^ var4)) {
                int var10000 = 1360323753 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1675189325
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1464977339 ^ var4)) {
                    var10000 = 725516146 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C410 getTenacityFont22() {
        int var4 = 320645536 ^ 1393313167 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -584321381) {
            var4 = 1764196183 ^ var4;
            return tenacityFont22;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -584321381) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (260810267 ^ var4)) {
                int var10000 = 1199042024 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1810887648
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1828279201 ^ var4)) {
                    var10000 = 2052641304 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public C410 getTenacityFont24() {
        int var4 = 1977717051 ^ 1005571773 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1377932333) {
            var4 = 1474648600 ^ var4;
            return tenacityFont24;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 318028561) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1758688800 ^ var4)) {
                int var10000 = 259093300 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1377932333
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (493458356 ^ var4)) {
                    var10000 = 192875383 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C410 getTenacityFont26() {
        int var4 = 145436803 ^ 2093923889 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 2122375794) {
            var4 = 668889879 ^ var4;
            return tenacityFont26;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 2122375794) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (840047789 ^ var4)) {
                int var10000 = 1912790450 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1081309899
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (369680810 ^ var4)) {
                    var10000 = 1198751040 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public C410 getTenacityFont28() {
        int var4 = 241174281 ^ 1619416143 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1432482350) {
            var4 = 1666381956 ^ var4;
            return tenacityFont28;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1341535759) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1784819161 ^ var4)) {
                int var10000 = 1511564567 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1432482350
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (390436439 ^ var4)) {
                    var10000 = 1681504080 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public C410 getTenacityFont32() {
        int var4 = 236363725 ^ 1025052509 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1171264352) {
            var4 = 645890143 ^ var4;
            return tenacityFont32;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1982599577) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1081654768 ^ var4)) {
                int var10000 = 764220367 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1171264352
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (440013072 ^ var4)) {
                    var10000 = 1080060514 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public C410 getTenacityFont40() {
        int var4 = 110194378 ^ 1288261909 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1888655077) {
            var4 = 564083346 ^ var4;
            return tenacityFont40;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -2087404150) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (403507341 ^ var4)) {
                int var10000 = 2035206049 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1888655077
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1038211266 ^ var4)) {
                    var10000 = 1425278236 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public C410 getTenacityFont80() {
        int var4 = 1984131568 ^ 711117491 ^ 1001755388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1017204219) {
            var4 = 618583221 ^ var4;
            return tenacityFont80;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1017204219) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (476115555 ^ var4)) {
                int var10000 = 1045227663 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 441968722
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1501882780 ^ var4)) {
                    var10000 = 635740055 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f1246[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1246[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f1246[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f1246[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f1246[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f1246[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f1246[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f1246[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f1246[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1246[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f1246[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f1246[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f1246[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(-9047377618209891942L).nextInt();
        f1244 = 1986012669 ^ var3;
    }

    public static String lgnkdtftou(byte[] par0, byte[] par1, int par2) {
        int var3 = par2;
        String var9 = Integer.toString(var3);
        byte[] var10 = var9.getBytes();
        byte[] var7 = var10;
        byte var11 = 0;
        int var8 = var11;

        while (true) {
            int var12 = var8;
            byte[] var4 = par0;
            int var16 = var4.length;
            if (var12 >= var16) {
                byte[] var25 = par0;
                Charset var30 = StandardCharsets.UTF_16;
                return new String(var25, var30);
            }

            byte[] var13 = par0;
            int var17 = var8;
            byte var19 = var13[var17];
            byte[] var26 = var7;
            int var5 = var8;
            byte[] var6 = var7;
            int var34 = var6.length;
            int var31 = var5 % var34;
            byte var27 = var26[var31];
            int var20 = var19 ^ var27;
            byte var21 = (byte)var20;
            var13[var17] = var21;
            byte[] var14 = par0;
            int var18 = var8;
            byte var22 = var14[var18];
            byte[] var28 = par1;
            int var32 = var8;
            byte[] var35 = par1;
            int var36 = var35.length;
            int var33 = var32 % var36;
            byte var29 = var28[var33];
            int var23 = var22 ^ var29;
            byte var24 = (byte)var23;
            var14[var18] = var24;
            var8++;
        }
    }

    private static byte[] m1069() {
        return new byte[]{
            87,
            46,
            113,
            92,
            17,
            83,
            112,
            15,
            62,
            54,
            31,
            75,
            82,
            2,
            64,
            78,
            104,
            85,
            54,
            41,
            39,
            74,
            103,
            37,
            38,
            90,
            87,
            48,
            25,
            116,
            87,
            66,
            71,
            87,
            23,
            3,
            17,
            10,
            81,
            38,
            57,
            125,
            11,
            66,
            75,
            80,
            115,
            100,
            98,
            116,
            79,
            87,
            125,
            81,
            21,
            21,
            67,
            73,
            39,
            11,
            99,
            96,
            85,
            52,
            77,
            62,
            73,
            83,
            74,
            78,
            118,
            85,
            40,
            114,
            106,
            77,
            29,
            46,
            53,
            37,
            30,
            78,
            14,
            86,
            41,
            65,
            56,
            51,
            63,
            120,
            82,
            11,
            76,
            6,
            18,
            53,
            118,
            24,
            90,
            45,
            126,
            25,
            69,
            109,
            35,
            97,
            26,
            88,
            46,
            87,
            5,
            37,
            26,
            78
        };
    }
}
