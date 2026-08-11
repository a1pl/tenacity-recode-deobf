package dev.tenacity.utils.client.addons.microsoft;

import dev.tenacity.utils.client.addons.microsoft.MicrosoftLogin;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

class MicrosoftLogin$XblXstsResponse$DisplayClaims$Claim {
    @Expose
    @SerializedName("uhs")
    private String uhs;
    private static int f1027;
    private transient int f1028;
    private static byte[] f1029 = m914();
    private static String[] f1030 = new String[17];

    private MicrosoftLogin$XblXstsResponse$DisplayClaims$Claim() {
        super();
        int var4 = 992586345 ^ 399040422;
        MicrosoftLogin$XblXstsResponse$DisplayClaims$
        
        var4 = m915(var4, 1148812598);
        var4 = 271680965 ^ 511898592 ^ Integer.parseInt("1714126556");
        this.f1028 = 18886654 ^ f1027;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 178715130:
                    var4 = 336806285 ^ var4;
                case 1174881188:
                    return;
                case 495733951:
                default:
                    throw new IOException();
                case 1423342573:
            }
        }
    }

    static {
        f1030[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1030[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1030[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1030[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1030[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1030[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1030[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1030[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1030[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1030[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1030[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1030[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1030[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1030[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1030[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1030[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1030[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(-2502309104570226725L).nextInt();
        f1027 = -1672957432 ^ var3;
    }

    public static String igwqgfenxt(byte[] par0, int par1) {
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
            byte[] var28 = f1029;
            int var31 = var9;
            byte[] var34 = f1029;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m914() {
        return new byte[]{
            24,
            85,
            75,
            3,
            81,
            6,
            12,
            22,
            113,
            64,
            3,
            119,
            24,
            57,
            3,
            94,
            92,
            43,
            82,
            45,
            8,
            107,
            3,
            118,
            116,
            108,
            22,
            58,
            19,
            36,
            23,
            118,
            108,
            55,
            17,
            34,
            117,
            68,
            43,
            119,
            108,
            125,
            69,
            34,
            88,
            113,
            60,
            20,
            54,
            27,
            27,
            107,
            93,
            124,
            68,
            51,
            88,
            98,
            69,
            120,
            99,
            112,
            104,
            67,
            102,
            43,
            31,
            53,
            23,
            114,
            110,
            95,
            112,
            52,
            7,
            44,
            73,
            43,
            119,
            64,
            87,
            121,
            73,
            95,
            44,
            66,
            85,
            121,
            39
        };
    }

    private static int m915(int par0, int par1) {
        return par0 ^ par1;
    }
}
