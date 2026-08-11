package dev.tenacity.utils.misc;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class RandomUtil {
    private static final Random f2627;
    private static int f2628;
    private transient int f2629;
    private static byte[] f2630 = m2714();
    private static String[] f2631 = new String[17];

    public RandomUtil() {
        super();
        int var4 = 1643105133 ^ 19613274;
        
        
        var4 = m2715(var4, 99799833);
        var4 = 497013522 ^ 1645719972 ^ Integer.parseInt("448674968");
        this.f2629 = 1117329111 ^ f2628;
        var4 = m2715(var4, 1017418940);
    }

    public static long nextLong(long par0, long par1) {
        int var21 = 656185170 ^ 896240806 ^ 865072152;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 264732513) {
            var21 = 163489494 ^ var21;
            long var4 = par0;
            double var10 = var4;
            long var6 = par1;
            long var8 = 1L;
            long var16 = var6 + var8;
            double var18 = var16;
            double var12 = nextDouble(var10, var18);
            return (long)var12;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 264732513) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1233888091 ^ var21)) {
                int var10000 = 442670847 ^ var21;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1110591953
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (518846046 ^ var21)) {
                    var10000 = 284944697 ^ var21;
                    throw new IOException();
                }
            }
        }
    }

    public static float nextFloat(float par0, float par1) {
        int var12 = 509302154 ^ 2015308294 ^ 865072152;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1369678686) {
            var12 = 567847808 ^ var12;
            Random var2 = f2627;
            float var5 = var2.nextFloat();
            float var3 = par1;
            float var4 = par0;
            float var8 = var3 - var4;
            float var6 = var5 * var8;
            float var9 = par0;
            return var6 + var9;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1369678686) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (836348535 ^ var12)) {
                int var10000 = 626676052 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1600585565
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1334638272 ^ var12)) {
                    var10000 = 1841230541 ^ var12;
                    throw new IOException();
                }
            }
        }
    }

    public static double nextDouble(double par0, double par1) {
        int var20 = 574643374 ^ 1103495799 ^ 865072152;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -2142415350) {
            var20 = 1593756204 ^ var20;
            Random var4 = f2627;
            double var9 = var4.nextDouble();
            double var5 = par1;
            double var7 = par0;
            double var15 = var5 - var7;
            double var11 = var9 * var15;
            double var17 = par0;
            return var11 + var17;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -2142415350) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (219051415 ^ var20)) {
                int var10000 = 864376656 ^ var20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2008745832
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2119456920 ^ var20)) {
                    var10000 = 574885318 ^ var20;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f2631[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f2631[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f2631[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f2631[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f2631[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f2631[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f2631[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f2631[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f2631[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f2631[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f2631[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f2631[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f2631[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f2631[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f2631[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f2631[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f2631[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var6 = 1064890088 ^ 978729249 ^ Integer.parseInt("448674968");
        int var3 = new Random(-2119072785087331831L).nextInt();
        f2628 = -1982083557 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -58238328) {
            var6 = 1116623747 ^ var6;
            Random var0 = new Random();
            f2627 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -386546030) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1333127744 ^ var6)) {
                    int var10000 = 1308475283 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -58238328
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1491135579 ^ var6)) {
                        var10000 = 1096414765 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static String sshwfpfdlo(byte[] par0, int par1) {
        int var2 = par1;
        String var10 = Integer.toString(var2);
        byte[] var11 = var10.getBytes();
        byte[] var8 = var11;
        byte var12 = 0;
        int var9 = var12;

        while (true) {
            int var13 = var9;
            byte[] var3 = par0;
            int var17 = var3.length;
            if (var13 >= var17) {
                byte[] var4 = par0;
                Charset var5 = StandardCharsets.UTF_16;
                return new String(var4, var5);
            }

            byte[] var15 = par0;
            int var18 = var9;
            byte var20 = var15[var18];
            byte[] var26 = var8;
            int var6 = var9;
            byte[] var7 = var8;
            int var33 = var7.length;
            int var30 = var6 % var33;
            byte var27 = var26[var30];
            int var21 = var20 ^ var27;
            byte var22 = (byte)var21;
            var15[var18] = var22;
            byte[] var16 = par0;
            int var19 = var9;
            byte var23 = var16[var19];
            byte[] var28 = f2630;
            int var31 = var9;
            byte[] var34 = f2630;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m2714() {
        return new byte[]{
            127,
            102,
            127,
            11,
            34,
            121,
            108,
            81,
            24,
            79,
            20,
            73,
            102,
            5,
            31,
            40,
            59,
            65,
            57,
            3,
            124,
            116,
            53,
            110,
            27,
            81,
            55,
            81,
            75,
            34,
            96,
            12,
            123,
            5,
            4,
            76,
            31,
            110,
            50,
            67,
            60,
            122,
            7,
            46,
            104,
            45,
            28,
            59,
            41,
            9,
            47,
            16,
            27,
            32,
            86,
            94,
            50,
            114,
            104,
            37,
            39,
            60,
            32,
            34,
            93,
            29,
            73,
            106,
            20,
            8,
            29,
            96,
            9,
            53,
            74,
            87,
            71,
            108,
            31,
            95,
            33,
            6,
            9,
            99,
            18,
            108,
            115,
            77,
            115,
            4,
            125,
            1,
            1,
            68,
            110,
            57,
            12,
            93,
            127,
            121,
            68,
            25,
            66,
            8,
            124,
            29
        };
    }

    private static int m2715(int par0, int par1) {
        return par1 ^ par0;
    }
}
