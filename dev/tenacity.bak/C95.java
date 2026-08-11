package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.entity.player.PlayerCapabilities;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C95 {
    public boolean disableDamage;
    public boolean isFlying;
    public boolean allowFlying;
    public boolean isCreativeMode;
    public boolean allowEdit;
    private float f548;
    private float f549;
    private static int f550;
    private transient int f551;
    private static String[] f552 = new String[15];

    public C95() {
        super();
        int var10 = 1596765368 ^ 1667985225;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                case 76752476:
                default:
                    throw new IOException();
                case 80414309:
                    var10 = 1943665366 ^ var10;
                case 1971887580:
                    var10 = 926395419 ^ 482513898 ^ Integer.parseInt("1684741846");
                    this.f551 = 1839796159 ^ f550;
                    var10 = m382(var10, 2058802311);
                    var10 = 1077870809 ^ var10;
                    C95 var3 = this;
                    boolean var2 = true;
                    var3.allowEdit = var2;
                    var10 = 1819698515 ^ var10;
                    C95 var4 = this;
                    float var6 = 0.05F;
                    var4.f548 = var6;
                    var10 = 360529100 ^ var10;
                    C95 var5 = this;
                    float var7 = 0.1F;
                    var5.f549 = var7;
                    return;
                case 1536103230:
            }
        }
    }

    public PlayerCapabilities getActualAbilites() {
        int var27 = 1593615885 ^ 48364261 ^ 1559396594;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 125755600) {
            var27 = 2010025576 ^ var27;
            PlayerCapabilities var1 = new PlayerCapabilities();
            PlayerCapabilities var2 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1190489197) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1190489197) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (1750031361 ^ var27));

                int var40 = 2105589155 ^ var27;
                throw new IllegalAccessException("double");
            }

            var27 = 677013092 ^ var27;
            PlayerCapabilities var3 = var2;
            C95 var11 = this;
            float var12 = var11.f548;
            var3.setFlySpeed(var12);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -69623630) {
                var27 ^= 1134943952;
                PlayerCapabilities var4 = var2;
                C95 var13 = this;
                float var14 = var13.f549;
                var4.setPlayerWalkSpeed(var14);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -419998160) {
                    var27 ^= 718903429;
                    PlayerCapabilities var5 = var2;
                    C95 var15 = this;
                    boolean var16 = var15.allowEdit;
                    var5.allowEdit = var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1338273255) {
                        var27 = 1666594437 ^ var27;
                        PlayerCapabilities var6 = var2;
                        C95 var17 = this;
                        boolean var18 = var17.disableDamage;
                        var6.disableDamage = var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1433786830) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1433786830) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1012159008 ^ var27)) {
                                    int var38 = 490362596 ^ var27;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1585987885
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1795246746 ^ var27)) {
                                        var38 = 35978022 ^ var27;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        var27 = 137260914 ^ var27;
                        PlayerCapabilities var7 = var2;
                        C95 var19 = this;
                        boolean var20 = var19.isFlying;
                        var7.isFlying = var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -335979102) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -335979102) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (1994372982 ^ var27));

                            int var37 = 1047021533 ^ var27;
                            throw new IllegalAccessException("double");
                        }

                        var27 = 982873165 ^ var27;
                        PlayerCapabilities var8 = var2;
                        C95 var21 = this;
                        boolean var22 = var21.allowFlying;
                        var8.allowFlying = var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1062404043) {
                            var27 ^= 369410408;
                            PlayerCapabilities var9 = var2;
                            C95 var23 = this;
                            boolean var24 = var23.isCreativeMode;
                            var9.isCreativeMode = var24;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1888160629) {
                                var27 = 96495947 ^ var27;
                                return var2;
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -69623630) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1199993439 ^ var27)) {
                int var10000 = 310416302 ^ var27;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 125755600
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (128264093 ^ var27)) {
                    var10000 = 694867810 ^ var27;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1062404043
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (100533216 ^ var27)) {
                        var10000 = 1806685419 ^ var27;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1338273255
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (2043975906 ^ var27)) {
                            var10000 = 1869755724 ^ var27;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -419998160
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1882471686 ^ var27)) {
                                var10000 = 1733942784 ^ var27;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1888160629
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (574048630 ^ var27)) {
                                    var10000 = 1279042533 ^ var27;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public float getFlySpeed() {
        int var5 = 1845433467 ^ 1926823432 ^ 1559396594;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 514544650) {
            var5 = 112634554 ^ var5;
            C95 var1 = this;
            return var1.f548;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 723386842) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (561018475 ^ var5)) {
                int var10000 = 686348445 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 514544650
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1930308361 ^ var5)) {
                    var10000 = 848323544 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public void setFlySpeed(float par0) {
        int var6 = 1038678119 ^ 819342653 ^ 1559396594;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1906135742) {
            var6 ^= 985667990;
            C95 var2 = this;
            float var3 = par0;
            var2.f548 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1482842611) {
                var6 = 770776033 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1906135742) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (733261184 ^ var6)) {
                int var10000 = 830504540 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1482842611
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1044688068 ^ var6)) {
                    var10000 = 619360528 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 938131194
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (439278956 ^ var6)) {
                        var10000 = 273726936 ^ var6;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public float getWalkSpeed() {
        int var5 = 1291516234 ^ 1664823772 ^ 1559396594;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1717943517) {
            var5 = 1509426022 ^ var5;
            C95 var1 = this;
            return var1.f549;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1448761361) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (843729468 ^ var5)) {
                int var10000 = 1391927414 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1717943517
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1978172490 ^ var5)) {
                    var10000 = 1900984751 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void setPlayerWalkSpeed(float par0) {
        int var6 = 480904737 ^ 234594845 ^ 1559396594;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1830364786) {
            var6 ^= 208387774;
            C95 var2 = this;
            float var3 = par0;
            var2.f549 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 239391618) {
                var6 = 1806638716 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1396449377) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1252088030 ^ var6)) {
                int var10000 = 1859375350 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1830364786
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1846699221 ^ var6)) {
                    var10000 = 906753983 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 239391618
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (284447553 ^ var6)) {
                        var10000 = 1792765273 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    static {
        f552[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f552[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f552[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f552[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f552[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f552[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f552[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f552[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f552[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f552[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f552[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f552[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f552[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f552[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f552[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(-3730684287298079066L).nextInt();
        f550 = 804045882 ^ var3;
    }

    public static String rjyvyafpvv(byte[] par0, byte[] par1, int par2) {
        int var3 = par2;
        String var11 = Integer.toString(var3);
        byte[] var12 = var11.getBytes();
        byte[] var9 = var12;
        byte var13 = 0;
        int var10 = var13;

        while (true) {
            int var14 = var10;
            byte[] var4 = par0;
            int var18 = var4.length;
            if (var14 >= var18) {
                byte[] var5 = par0;
                Charset var6 = StandardCharsets.UTF_16;
                return new String(var5, var6);
            }

            byte[] var16 = par0;
            int var19 = var10;
            byte var21 = var16[var19];
            byte[] var27 = var9;
            int var7 = var10;
            byte[] var8 = var9;
            int var34 = var8.length;
            int var31 = var7 % var34;
            byte var28 = var27[var31];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var16[var19] = var23;
            byte[] var17 = par0;
            int var20 = var10;
            byte var24 = var17[var20];
            byte[] var29 = par1;
            int var32 = var10;
            byte[] var35 = par1;
            int var36 = var35.length;
            int var33 = var32 % var36;
            byte var30 = var29[var33];
            int var25 = var24 ^ var30;
            byte var26 = (byte)var25;
            var17[var20] = var26;
            var10++;
        }
    }

    private static byte[] m381() {
        return new byte[]{
            118,
            94,
            29,
            20,
            75,
            65,
            4,
            68,
            23,
            112,
            35,
            55,
            11,
            9,
            96,
            33,
            96,
            89,
            69,
            105,
            114,
            86,
            33,
            89,
            44,
            18,
            109,
            11,
            109,
            33,
            17,
            105,
            41,
            113,
            24,
            125,
            41,
            125,
            102,
            79,
            42,
            107,
            48,
            103,
            118,
            12,
            20,
            67,
            116,
            5,
            114,
            38,
            80,
            70,
            76,
            25,
            89,
            114,
            113,
            38,
            66,
            38,
            10,
            101,
            85,
            113,
            53,
            110,
            113,
            75,
            69,
            59,
            57,
            97,
            86,
            43,
            21,
            66,
            111,
            52,
            82,
            31,
            95,
            76,
            64,
            110,
            44,
            121,
            92,
            9,
            69,
            98,
            72,
            8,
            32,
            64,
            57,
            47,
            34,
            124,
            47,
            23,
            102,
            25,
            40,
            122,
            98,
            120,
            76,
            36,
            87,
            38,
            22,
            114,
            50,
            1,
            2,
            19,
            9,
            21,
            55
        };
    }

    private static int m382(int par0, int par1) {
        return par1 ^ par0;
    }
}
