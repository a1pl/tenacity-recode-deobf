package dev.tenacity.module.settings.impl;


import dev.tenacity.module.settings.Setting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class PercentageSetting extends Setting {
    private int f1781;
    private static int f1782;
    private transient int f1783;
    private static String[] f1784 = new String[15];

    public PercentageSetting(String par0, int par1) {
        super();
        int var14 = 1161424931 ^ 2034386033;
        
        
        var14 = 1881094029 ^ var14;
        var14 = 1335412853 ^ 1512995458 ^ Integer.parseInt("1506947368");
        this.f1783 = 406112870 ^ f1782;
        var14 = 1661728243 ^ var14;
        var14 = 1654257137 ^ var14;
        PercentageSetting var7 = this;
        String var4 = par0;
        var7.name = var4;
        var14 = 1018224764 ^ var14;
        PercentageSetting var8 = this;
        byte var9 = 0;
        byte var5 = 100;
        int var6 = par1;
        int var11 = Math.min(var5, var6);
        int var10 = Math.max(var9, var11);
        var8.f1781 = var10;
        var14 = 650899791 ^ var14;
    }

    public Integer getValue() {
        int var6 = 207368258 ^ 384963487 ^ 208344207;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1238779248) {
            var6 = 1725845769 ^ var6;
            PercentageSetting var1 = this;
            int var2 = var1.f1781;
            return var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1238779248) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (593121073 ^ var6)) {
                int var10000 = 409304247 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -2133118245
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1702324474 ^ var6)) {
                    var10000 = 1218159121 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void setValue(int par0) {
        int var10 = 2053531301 ^ 1589128935 ^ 208344207;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1168828009) {
            var10 = 198704936 ^ var10;
            PercentageSetting var2 = this;
            byte var3 = (byte)(593667045 ^ var10);
            byte var4 = (byte)(593666945 ^ var10);
            int var5 = par0;
            int var7 = Math.min(var4, var5);
            int var6 = Math.max(var3, var7);
            var2.f1781 = var6;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 454369065) {
                var10 = 501612824 ^ var10;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 454369065) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1561035386 ^ var10));

                int var14 = 662726431 ^ var10;
                throw new IOException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -198895639) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (573372832 ^ var10)) {
                    int var10000 = 564434750 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1168828009
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1347302692 ^ var10)) {
                        var10000 = 685133247 ^ var10;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public Integer getConfigValue() {
        int var6 = 1158748837 ^ 1850289118 ^ 208344207;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 966340513) {
            var6 = 1753328924 ^ var6;
            PercentageSetting var1 = this;
            int var2 = var1.f1781;
            return var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 2106869570) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1886643307 ^ var6)) {
                int var10000 = 1807806510 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 966340513
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1626142145 ^ var6)) {
                    var10000 = 583355850 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    static {
        f1784[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f1784[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f1784[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f1784[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f1784[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f1784[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f1784[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f1784[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f1784[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f1784[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f1784[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f1784[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f1784[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f1784[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f1784[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(-7256609184808696597L).nextInt();
        f1782 = 1340804093 ^ var3;
    }

    public static String atolfpuvut(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1575() {
        return new byte[]{121, 119, 38};
    }
}
