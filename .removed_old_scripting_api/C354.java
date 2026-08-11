package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C354 {
    public C134 success;
    public C134 disable;
    public C134 info;
    public C134 warning;
    private static int f2218;
    private transient int f2219;
    private static byte[] f2220 = m2251();
    private static String[] f2221 = new String[17];

    public C354() {
        int var12 = 1783961754 ^ 174993047;
        C354 var1 = this;
        var1./* $VF: Unable to resugar constructor */<init>();
        var12 = 1575751369 ^ var12;
        var12 = 1165932024 ^ 330238264 ^ Integer.parseInt("1795589124");
        this.f2219 = 1993900671 ^ f2218;
        var12 = 1686583376 ^ var12;
        var12 = 122846816 ^ var12;
        C354 var3 = this;
        C134 var2 = C134.SUCCESS;
        var3.success = var2;
        var12 = 807076076 ^ var12;
        C354 var4 = this;
        C134 var7 = C134.DISABLE;
        var4.disable = var7;
        var12 = 1579892289 ^ var12;
        C354 var5 = this;
        C134 var8 = C134.INFO;
        var5.info = var8;
        var12 = 148056115 ^ var12;
        C354 var6 = this;
        C134 var9 = C134.WARNING;
        var6.warning = var9;
    }

    public void post(C134 par0, String par1, String par2) {
        int var9 = 64585358 ^ 922169615 ^ 1080115658;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1434946981) {
            var9 = 1881427389 ^ var9;
            C134 var4 = par0;
            String var5 = par1;
            String var6 = par2;
            C435.post(var4, var5, var6);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 727326640) {
                var9 = 510689072 ^ var9;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 727326640) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1535023527 ^ var9)) {
                        int var12 = 149140518 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -656808400
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1089551277 ^ var9)) {
                            var12 = 1459117586 ^ var9;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1434946981) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1536261618 ^ var9));

            int var10000 = 1909644640 ^ var9;
            throw new IOException("double");
        }
    }

    public void post(C134 par0, String par1, String par2, long par3) {
        int var14 = 888014546 ^ 532656309 ^ 1080115658;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1502068075) {
            var14 ^= 2094744241;
            C134 var6 = par0;
            String var7 = par1;
            String var8 = par2;
            long var9 = par3;
            float var11 = (float)var9;
            C435.post(var6, var7, var8, var11);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1084380960) {
                var14 = 951442893 ^ var14;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1502068075) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1105806886 ^ var14)) {
                int var10000 = 121392910 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 2062763657
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (461047868 ^ var14)) {
                    var10000 = 791342762 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1084380960
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1310789687 ^ var14)) {
                        var10000 = 161987194 ^ var14;
                        throw new IOException();
                    }
                }
            }
        }
    }

    static {
        f2221[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f2221[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f2221[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f2221[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f2221[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f2221[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f2221[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f2221[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f2221[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f2221[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f2221[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f2221[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f2221[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f2221[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f2221[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f2221[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f2221[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(999221446241969343L).nextInt();
        f2218 = -1087824923 ^ var3;
    }

    public static String kpqmcrzfzx(byte[] par0, int par1) {
        int var2 = par1;
        String var8 = Integer.toString(var2);
        byte[] var9 = var8.getBytes();
        byte[] var6 = var9;
        byte var10 = 0;
        int var7 = var10;

        while (true) {
            int var11 = var7;
            byte[] var3 = par0;
            int var15 = var3.length;
            if (var11 >= var15) {
                byte[] var24 = par0;
                Charset var29 = StandardCharsets.UTF_16;
                return new String(var24, var29);
            }

            byte[] var12 = par0;
            int var16 = var7;
            byte var18 = var12[var16];
            byte[] var25 = var6;
            int var4 = var7;
            byte[] var5 = var6;
            int var33 = var5.length;
            int var30 = var4 % var33;
            byte var26 = var25[var30];
            int var19 = var18 ^ var26;
            byte var20 = (byte)var19;
            var12[var16] = var20;
            byte[] var13 = par0;
            int var17 = var7;
            byte var21 = var13[var17];
            byte[] var27 = f2220;
            int var31 = var7;
            byte[] var34 = f2220;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m2251() {
        return new byte[]{
            42,
            126,
            115,
            82,
            6,
            70,
            19,
            104,
            103,
            119,
            126,
            99,
            121,
            92,
            122,
            63,
            79,
            116,
            63,
            60,
            123,
            123,
            34,
            99,
            78,
            16,
            61,
            60,
            58,
            65,
            47,
            109,
            36,
            58,
            17,
            45,
            117,
            108,
            85,
            99,
            122,
            99,
            74,
            99,
            42,
            43,
            70,
            42,
            20,
            56,
            17,
            28,
            82,
            71,
            55,
            58,
            98,
            45,
            40,
            113,
            20,
            57,
            106,
            109,
            100,
            118,
            123,
            97,
            12,
            125,
            118,
            17,
            113,
            96,
            78,
            89,
            41,
            5,
            109,
            32,
            116,
            55,
            1,
            100,
            126,
            91,
            32,
            60,
            79,
            26,
            67,
            111,
            60,
            106,
            110,
            78,
            65,
            111,
            20,
            80,
            19,
            98,
            7,
            94,
            102,
            78,
            114,
            114,
            100,
            36,
            42,
            47,
            54,
            12,
            73,
            40
        };
    }
}
