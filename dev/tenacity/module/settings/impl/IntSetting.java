package dev.tenacity.module.settings.impl;


import dev.tenacity.module.settings.Setting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class IntSetting extends Setting {
    private int f198;
    private final int f199;
    private final int f200;
    private static int f201;
    private transient int f202;
    private static byte[] f203 = m159();
    private static String[] f204 = new String[18];

    public IntSetting(String par0, int par1, int par2, int par3) {
        super();
        int var16 = 1328082781 ^ 1760631364;
        
        
        var16 = 392916777 ^ var16;
        var16 = 70672056 ^ 1996615736 ^ Integer.parseInt("1132803248");
        this.f202 = 1066802471 ^ f201;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                case 240794127:
                    var16 ^= 1055563266;
                case 2013758637:
                    var16 = 771572887 ^ var16;
                    IntSetting var7 = this;
                    String var6 = par0;
                    var7.name = var6;
                    var16 = 581877871 ^ var16;
                    IntSetting var8 = this;
                    int var11 = par1;
                    var8.f198 = var11;
                    var16 = 936040520 ^ var16;
                    IntSetting var9 = this;
                    int var12 = par2;
                    var9.f199 = var12;
                    var16 = 1654636744 ^ var16;
                    IntSetting var10 = this;
                    int var13 = par3;
                    var10.f200 = var13;
                    var16 = 154053167 ^ var16;
                    return;
                case 321899687:
                default:
                    throw new IOException();
                case 1397317137:
            }
        }
    }

    public Integer getValue() {
        int var6 = 110491052 ^ 7907607 ^ 1080377703;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 876670690) {
            var6 = 349716099 ^ var6;
            IntSetting var1 = this;
            int var2 = var1.f198;
            return var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1837032710) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (915921996 ^ var6)) {
                int var10000 = 1896172595 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 876670690
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (739183650 ^ var6)) {
                    var10000 = 2040352380 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void setValue(int par0) {
        int var12 = 79274183 ^ 1960547907 ^ 1080377703;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -2143568103) {
            var12 ^= 1191035368;
            IntSetting var2 = this;
            IntSetting var3 = this;
            int var6 = var3.f199;
            IntSetting var4 = this;
            int var8 = var4.f200;
            int var5 = par0;
            int var9 = Math.min(var8, var5);
            int var7 = Math.max(var6, var9);
            var2.f198 = var7;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1210732453) {
                var12 = 1016823961 ^ var12;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -2143568103) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1127247 ^ var12)) {
                int var10000 = 2014401845 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1210732453
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2067404710 ^ var12)) {
                    var10000 = 1256601386 ^ var12;
                    throw new IOException();
                }
            }
        }
    }

    public int getMin() {
        int var5 = 873302036 ^ 1255823282 ^ 1080377703;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -174787063) {
            var5 = 803681250 ^ var5;
            IntSetting var1 = this;
            return var1.f199;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1968346856) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1010993758 ^ var5)) {
                int var10000 = 1456364252 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -174787063
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (328549135 ^ var5)) {
                    var10000 = 1801274861 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public int getMax() {
        int var5 = 950290630 ^ 1246381073 ^ 1080377703;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1806013055) {
            var5 = 1951344265 ^ var5;
            IntSetting var1 = this;
            return var1.f200;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 908286410) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (336361652 ^ var5)) {
                int var10000 = 1768384621 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1806013055
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1720509457 ^ var5)) {
                    var10000 = 448793483 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public Integer getConfigValue() {
        int var6 = 189590683 ^ 1330278279 ^ 1080377703;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 589173720) {
            var6 = 1451162697 ^ var6;
            IntSetting var1 = this;
            int var2 = var1.f198;
            return var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 589173720) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (463126976 ^ var6)) {
                int var10000 = 509953611 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1863716462
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (476016409 ^ var6)) {
                    var10000 = 560467840 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f204[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f204[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-8042686729599356836L).nextInt();
        f201 = 1193735398 ^ var3;
    }

    public static String zgafpktgoo(byte[] par0, int par1) {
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
            byte[] var27 = f203;
            int var31 = var7;
            byte[] var34 = f203;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m159() {
        return new byte[]{
            111, 28, 69, 84, 102, 123, 119, 106, 31, 9, 94, 76, 107, 74, 101, 35, 41, 10, 86, 88, 31, 67, 77, 2
        };
    }
}
