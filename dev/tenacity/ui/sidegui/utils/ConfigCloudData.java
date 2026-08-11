package dev.tenacity.ui.sidegui.utils;

import dev.tenacity.ui.sidegui.utils.CloudData;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class ConfigCloudData extends CloudData {
    private final String f3010;
    private static int f3011;
    private transient int f3012;
    private static byte[] f3013 = m3154();
    private static String[] f3014 = new String[19];

    public ConfigCloudData(String par0, String par1, String par2, String par3, String par4, String par5, String par6, boolean par7) {
        super(par0, par1, par2, par3, par4, par5, par7);
        int var21 = 667796184 ^ 184568756;
        
        String var10 = par0;
        String var11 = par1;
        String var12 = par2;
        String var13 = par3;
        String var14 = par4;
        String var15 = par5;
        boolean var16 = par7;
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var21)) {
                case 114169484:
                    var21 = 163179885 ^ var21;
                case 1051215036:
                    var21 = 446723544 ^ 1605329092 ^ Integer.parseInt("1618702621");
                    this.f3012 = 88016322 ^ f3011;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var21)) {
                            case 143762613:
                                var21 ^= 6918288;
                                break label25;
                            case 561025591:
                                break;
                            case 736043008:
                                break label25;
                            case 1057525887:
                            default:
                                throw new RuntimeException();
                        }
                    }
                case 638764156:
                default:
                    throw new RuntimeException();
                case 1934884828:
            }
        }

        var21 = 1190067496 ^ var21;
        ConfigCloudData var17 = this;
        String var18 = par6;
        var17.f3010 = var18;
        var21 = 1257228826 ^ var21;
    }

    public String getServer() {
        int var5 = 1015638388 ^ 935151462 ^ 748869719;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1018671657) {
            var5 = 690915744 ^ var5;
            ConfigCloudData var1 = this;
            return var1.f3010;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1018671657) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1766098593 ^ var5)) {
                int var10000 = 1161678433 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1975779112
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (517482707 ^ var5)) {
                    var10000 = 60668571 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f3014[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f3014[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f3014[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f3014[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f3014[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f3014[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f3014[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f3014[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f3014[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f3014[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f3014[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f3014[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f3014[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f3014[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f3014[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f3014[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f3014[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f3014[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f3014[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-630707783768661782L).nextInt();
        f3011 = 186825711 ^ var3;
    }

    public static String mnuqcxgbwy(byte[] par0, int par1) {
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
            byte[] var27 = f3013;
            int var31 = var7;
            byte[] var34 = f3013;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m3154() {
        return new byte[]{
            55,
            45,
            56,
            43,
            9,
            118,
            114,
            33,
            41,
            5,
            126,
            125,
            104,
            85,
            35,
            56,
            58,
            108,
            52,
            101,
            88,
            14,
            13,
            117,
            107,
            12,
            90,
            108,
            121,
            85,
            81,
            126,
            74,
            55,
            37,
            64,
            43,
            104,
            1,
            37,
            4,
            20,
            79,
            44,
            72,
            36,
            96,
            7,
            97,
            17,
            110,
            82,
            27,
            40,
            1,
            74,
            102,
            92,
            46,
            122,
            118,
            56,
            92,
            46,
            69,
            20,
            85,
            42,
            23,
            127,
            15,
            20,
            33,
            52,
            51,
            48,
            118,
            92,
            8,
            19,
            82,
            108,
            24,
            43,
            65,
            120,
            54,
            21,
            51,
            7,
            87,
            14,
            126,
            95,
            22,
            15,
            56,
            3,
            40,
            28
        };
    }
}
