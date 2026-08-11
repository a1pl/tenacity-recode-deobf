package dev.tenacity.module.settings.impl;


import dev.tenacity.module.settings.Setting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class FloatSetting extends Setting {
    private float f446;
    private final float f447;
    private final float f448;
    private static int f449;
    private transient int f450;
    private static byte[] f451 = m311();
    private static String[] f452 = new String[15];

    public FloatSetting(String par0, float par1, float par2, float par3) {
        super();
        int var16 = 156542850 ^ 1192474841;
        
        
        var16 = 1288262100 ^ var16;
        var16 = 1243231336 ^ 302390903 ^ Integer.parseInt("1519543440");
        this.f450 = 1486212303 ^ f449;
        var16 = m312(var16, 1405024443);
        var16 = 413168121 ^ var16;
        FloatSetting var7 = this;
        String var6 = par0;
        var7.name = var6;
        var16 = 127205871 ^ var16;
        FloatSetting var8 = this;
        float var11 = par1;
        var8.f446 = var11;
        var16 = 1371474435 ^ var16;
        FloatSetting var9 = this;
        float var12 = par2;
        var9.f447 = var12;
        var16 = 2051537251 ^ var16;
        FloatSetting var10 = this;
        float var13 = par3;
        var10.f448 = var13;
        var16 = 1715226942 ^ var16;
    }

    public Float getValue() {
        int var6 = 524816178 ^ 1026246510 ^ 1540572939;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -847217989) {
            var6 = 1670919418 ^ var6;
            FloatSetting var1 = this;
            float var2 = var1.f446;
            return var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -847217989) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (97973658 ^ var6)) {
                int var10000 = 1397475971 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -784212632
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2103834334 ^ var6)) {
                    var10000 = 234000667 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public void setValue(float par0) {
        int var12 = 83569466 ^ 747217765 ^ 1540572939;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1659995485) {
            var12 = 3420287 ^ var12;
            FloatSetting var2 = this;
            FloatSetting var3 = this;
            float var6 = var3.f447;
            FloatSetting var4 = this;
            float var8 = var4.f448;
            float var5 = par0;
            float var9 = Math.min(var8, var5);
            float var7 = Math.max(var6, var9);
            var2.f446 = var7;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1666188965) {
                var12 = 1536840361 ^ var12;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1666188965) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (801560745 ^ var12));

                int var16 = 40324200 ^ var12;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1659995485) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (917245215 ^ var12)) {
                    int var10000 = 1675817911 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1081961489
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1107422879 ^ var12)) {
                        var10000 = 670315033 ^ var12;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public float getMin() {
        int var5 = 230495901 ^ 1298201049 ^ 1540572939;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -663403912) {
            var5 = 1249474770 ^ var5;
            FloatSetting var1 = this;
            return var1.f447;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1950448406) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1672982135 ^ var5)) {
                int var10000 = 1237097642 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -663403912
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (795363092 ^ var5)) {
                    var10000 = 1297952371 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public float getMax() {
        int var5 = 1048647882 ^ 143988803 ^ 1540572939;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1849310227) {
            var5 = 608551952 ^ var5;
            FloatSetting var1 = this;
            return var1.f448;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1276386450) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (799403016 ^ var5)) {
                int var10000 = 1487069922 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1849310227
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (59756038 ^ var5)) {
                    var10000 = 1408699231 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public Float getConfigValue() {
        int var6 = 794183728 ^ 1693928207 ^ 1540572939;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -2087575136) {
            var6 = 1633248995 ^ var6;
            FloatSetting var1 = this;
            float var2 = var1.f446;
            return var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1990650181) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1616283185 ^ var6)) {
                int var10000 = 852227827 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -2087575136
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1523193019 ^ var6)) {
                    var10000 = 402264636 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    static {
        f452[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f452[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f452[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f452[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f452[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f452[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f452[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f452[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f452[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f452[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f452[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f452[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f452[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f452[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f452[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(5032795139984309288L).nextInt();
        f449 = 1485802155 ^ var3;
    }

    public static String onpaugncxj(byte[] par0, int par1) {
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
            byte[] var28 = f451;
            int var31 = var9;
            byte[] var34 = f451;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m311() {
        return new byte[]{
            7,
            121,
            121,
            37,
            88,
            31,
            54,
            17,
            85,
            42,
            95,
            75,
            53,
            55,
            21,
            126,
            101,
            15,
            40,
            17,
            102,
            127,
            90,
            7,
            84,
            22,
            49,
            127,
            115,
            85,
            89,
            46,
            46,
            111,
            100,
            91,
            24,
            92,
            33,
            112,
            63,
            25,
            27,
            82,
            10,
            109,
            31,
            13,
            81,
            120,
            91,
            125,
            32,
            58,
            88,
            62,
            75,
            73,
            22,
            49,
            60,
            78,
            92,
            74,
            105,
            53,
            43,
            81,
            95,
            112,
            71,
            100,
            61,
            8,
            32,
            81,
            93,
            14
        };
    }

    private static int m312(int par0, int par1) {
        return par0 ^ par1;
    }
}
