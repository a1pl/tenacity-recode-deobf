package dev.tenacity.utils.client;

import com.viaversion.viaversion.configuration.AbstractViaConfig;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class TenacityViaConfig extends AbstractViaConfig {
    private static final List<String> f3127;
    private static int f3128;
    private transient int f3129;
    private static byte[] f3130 = m3309();
    private static String[] f3131 = new String[19];

    public TenacityViaConfig(File par0) {
        super(par0);
        int var7 = 877627085 ^ 156868466;
        
        File var3 = par0;
        
        var7 = m3324(var7, 2093085648);
        var7 = 1845715341 ^ 915544244 ^ Integer.parseInt("424055638");
        this.f3129 = 678461348 ^ f3128;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                case 261232608:
                    var7 ^= 127131095;
                case 423313941:
                    var7 = 1109923954 ^ var7;
                    TenacityViaConfig var4 = this;
                    var4.reloadConfig();
                    var7 = 1977913413 ^ var7;
                    return;
                case 913800230:
                    break;
                case 2124514386:
                default:
                    throw new IOException();
            }
        }
    }

    public URL getDefaultConfigURL() {
        int var8 = 616339584 ^ 1110722257 ^ 876264895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1785520270) {
            var8 = 986536189 ^ var8;
            TenacityViaConfig var1 = this;
            Class var3 = var1.getClass();
            ClassLoader var4 = var3.getClassLoader();
            String var2 = opckkyhdtq(m3322(), var8);
            return var4.getResource(var2);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1140447387) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (808386267 ^ var8)) {
                int var10000 = 484224616 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1785520270
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1721747481 ^ var8)) {
                    var10000 = 779896184 ^ var8;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    protected void handleConfig(Map<String, Object> par0) {
        int var4 = 1711682282 ^ 856399221 ^ 876264895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 163090691) {
            var4 = 821753288 ^ var4;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 163090691) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (492001402 ^ var4)) {
                    int var10000 = 893705845 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1905311934
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1197378971 ^ var4)) {
                        var10000 = 1521875657 ^ var4;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public List<String> getUnsupportedOptions() {
        int var4 = 186624854 ^ 465902333 ^ 876264895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 654336161) {
            var4 = 1292939007 ^ var4;
            return f3127;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1334122331) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1108860469 ^ var4)) {
                int var10000 = 931438402 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 654336161
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (841736812 ^ var4)) {
                    var10000 = 1769651607 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean isAntiXRay() {
        int var4 = 1007181149 ^ 2117123490 ^ 876264895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1340937725) {
            var4 = 1628535453 ^ var4;
            return (boolean)((byte)(387131357 ^ var4));
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1340937725) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1041637187 ^ var4)) {
                int var10000 = 501172028 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1197916440
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (999400745 ^ var4)) {
                    var10000 = 718228200 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public boolean isNMSPlayerTicking() {
        int var4 = 1111533066 ^ 928866776 ^ 876264895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 154915690) {
            var4 = 1749694928 ^ var4;
            return (boolean)((byte)(695026621 ^ var4));
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1265245673) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1895506438 ^ var4)) {
                int var10000 = 1717485242 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 154915690
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1431865709 ^ var4)) {
                    var10000 = 216579828 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean is1_12QuickMoveActionFix() {
        int var4 = 1770115314 ^ 430558799 ^ 876264895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 546641938) {
            var4 = 847831324 ^ var4;
            return (boolean)((byte)(1989820958 ^ var4));
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1261301517) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (617909497 ^ var4)) {
                int var10000 = 1583489321 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 546641938
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (48193647 ^ var4)) {
                    var10000 = 1629640740 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public String getBlockConnectionMethod() {
        int var4 = 1390296584 ^ 970030931 ^ 876264895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -105912542) {
            var4 = 756011007 ^ var4;
            return opckkyhdtq(m3323(), var4);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1848534821) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (733042429 ^ var4)) {
                int var10000 = 1495575726 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -105912542
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (917978369 ^ var4)) {
                    var10000 = 865881970 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean is1_9HitboxFix() {
        int var4 = 1917431023 ^ 474368410 ^ 876264895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -777337262) {
            var4 = 803274095 ^ var4;
            return (boolean)((byte)(1976935845 ^ var4));
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1364382421) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1287643805 ^ var4)) {
                int var10000 = 1363099113 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -777337262
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (776987924 ^ var4)) {
                    var10000 = 896587138 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean is1_14HitboxFix() {
        int var4 = 1909322047 ^ 909986786 ^ 876264895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1638909165) {
            var4 = 1294546361 ^ var4;
            return (boolean)((byte)(1055077083 ^ var4));
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -149317927) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1332757017 ^ var4)) {
                int var10000 = 1882957790 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1638909165
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (319820388 ^ var4)) {
                    var10000 = 1869680056 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f3131[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f3131[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f3131[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f3131[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f3131[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f3131[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f3131[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f3131[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f3131[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f3131[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f3131[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f3131[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f3131[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f3131[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f3131[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f3131[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f3131[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f3131[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f3131[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var32 = 1852297849 ^ 605294777 ^ Integer.parseInt("424055638");
        int var29 = new Random(4394956900542405591L).nextInt();
        f3128 = -1900572397 ^ var29;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1716876110) {
            var32 = 1169917030 ^ var32;
            byte var0 = (byte)(378459644 ^ var32);
            String[] var3 = new String[var0];
            byte var1 = (byte)(378459632 ^ var32);
            String var2 = opckkyhdtq(m3310(), var32);
            var3[var1] = var2;
            byte var5 = (byte)(378459633 ^ var32);
            String var16 = opckkyhdtq(m3311(), var32);
            var3[var5] = var16;
            byte var6 = (byte)(378459634 ^ var32);
            String var17 = opckkyhdtq(m3312(), var32);
            var3[var6] = var17;
            byte var7 = (byte)(378459635 ^ var32);
            String var18 = opckkyhdtq(m3313(), var32);
            var3[var7] = var18;
            byte var8 = (byte)(378459636 ^ var32);
            String var19 = opckkyhdtq(m3314(), var32);
            var3[var8] = var19;
            byte var9 = (byte)(378459637 ^ var32);
            String var20 = opckkyhdtq(m3315(), var32);
            var3[var9] = var20;
            byte var10 = (byte)(378459638 ^ var32);
            String var21 = opckkyhdtq(m3316(), var32);
            var3[var10] = var21;
            byte var11 = (byte)(378459639 ^ var32);
            String var22 = opckkyhdtq(m3317(), var32);
            var3[var11] = var22;
            byte var12 = (byte)(378459640 ^ var32);
            String var23 = opckkyhdtq(m3318(), var32);
            var3[var12] = var23;
            byte var13 = (byte)(378459641 ^ var32);
            String var24 = opckkyhdtq(m3319(), var32);
            var3[var13] = var24;
            byte var14 = (byte)(378459642 ^ var32);
            String var25 = opckkyhdtq(m3320(), var32);
            var3[var14] = var25;
            byte var15 = (byte)(378459643 ^ var32);
            String var26 = opckkyhdtq(m3321(), var32);
            var3[var15] = var26;
            List var4 = Arrays.asList(var3);
            f3127 = var4;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1267290240) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (76870337 ^ var32)) {
                    int var10000 = 998698115 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1716876110
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1981957365 ^ var32)) {
                        var10000 = 1041438702 ^ var32;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static String opckkyhdtq(byte[] par0, int par1) {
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
            byte[] var28 = f3130;
            int var31 = var9;
            byte[] var34 = f3130;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m3309() {
        return new byte[]{
            104,
            96,
            91,
            77,
            9,
            123,
            32,
            11,
            37,
            90,
            87,
            36,
            97,
            80,
            93,
            41,
            64,
            77,
            122,
            55,
            117,
            36,
            14,
            15,
            60,
            104,
            123,
            3,
            43,
            28,
            94,
            85,
            102,
            31,
            50,
            7,
            79,
            116,
            102,
            77,
            16,
            122,
            35,
            64,
            17,
            41,
            65,
            17,
            119,
            117,
            12,
            14,
            117,
            78,
            50,
            98,
            59,
            95,
            76,
            58,
            98,
            117,
            122,
            106,
            49,
            75,
            22,
            71,
            74,
            33,
            71,
            79,
            120
        };
    }

    private static byte[] m3310() {
        return new byte[]{
            -91,
            -88,
            99,
            24,
            60,
            44,
            22,
            76,
            23,
            0,
            96,
            49,
            85,
            29,
            100,
            109,
            115,
            30,
            73,
            121,
            77,
            61,
            59,
            70,
            10,
            58,
            73,
            68,
            28,
            71,
            106,
            8
        };
    }

    private static byte[] m3311() {
        return new byte[]{
            -91,
            -88,
            99,
            27,
            60,
            55,
            22,
            86,
            23,
            14,
            96,
            121,
            85,
            0,
            100,
            50,
            115,
            15,
            73,
            105,
            77,
            126,
            59,
            81,
            10,
            118,
            73,
            89,
            28,
            74,
            106,
            20,
            95,
            76,
            1,
            71,
            124,
            53,
            94,
            24,
            37,
            47
        };
    }

    private static byte[] m3312() {
        return new byte[]{
            -91,
            -88,
            99,
            27,
            60,
            55,
            22,
            86,
            23,
            14,
            96,
            121,
            85,
            0,
            100,
            50,
            115,
            15,
            73,
            105,
            77,
            126,
            59,
            81,
            10,
            118,
            73,
            67,
            28,
            69,
            106,
            22,
            95,
            76
        };
    }

    private static byte[] m3313() {
        return new byte[]{
            -91,
            -88,
            99,
            27,
            60,
            55,
            22,
            86,
            23,
            14,
            96,
            121,
            85,
            0,
            100,
            50,
            115,
            12,
            73,
            101,
            77,
            98,
            59,
            64,
            10,
            62,
            73,
            66,
            28,
            87
        };
    }

    private static byte[] m3314() {
        return new byte[]{
            -91,
            -88,
            99,
            8,
            60,
            55,
            22,
            81,
            23,
            10,
            96,
            119,
            85,
            72,
            100,
            114,
            115,
            16,
            73,
            118,
            77,
            117,
            59,
            27,
            10,
            58,
            73,
            83,
            28,
            80,
            106,
            9,
            95,
            70,
            1,
            91,
            124,
            110,
            94,
            31,
            37,
            42,
            21,
            11
        };
    }

    private static byte[] m3315() {
        return new byte[]{
            -91,
            -88,
            99,
            23,
            60,
            47,
            22,
            75,
            23,
            68,
            96,
            108,
            85,
            9,
            100,
            126,
            115,
            6,
            73,
            101,
            77,
            98,
            59,
            27,
            10,
            47,
            73,
            89,
            28,
            71,
            106,
            11,
            95,
            64,
            1,
            91,
            124,
            36
        };
    }

    private static byte[] m3316() {
        return new byte[]{
            -91,
            -88,
            99,
            15,
            60,
            39,
            22,
            84,
            23,
            6,
            96,
            127,
            85,
            12,
            100,
            107,
            115,
            6,
            73,
            45,
            77,
            96,
            59,
            95,
            10,
            53,
            73,
            87,
            28,
            9,
            106,
            9,
            95,
            71,
            1,
            65,
            124,
            38,
            94,
            11,
            37,
            53,
            21,
            18,
            35,
            118
        };
    }

    private static byte[] m3317() {
        return new byte[]{
            -91,
            -88,
            99,
            15,
            60,
            39,
            22,
            84,
            23,
            6,
            96,
            127,
            85,
            12,
            100,
            107,
            115,
            6,
            73,
            45,
            77,
            96,
            59,
            95,
            10,
            53,
            73,
            87,
            28,
            9,
            106,
            19,
            95,
            72,
            1,
            67,
            124,
            38
        };
    }

    private static byte[] m3318() {
        return new byte[]{
            -91,
            -88,
            99,
            15,
            60,
            39,
            22,
            84,
            23,
            6,
            96,
            127,
            85,
            12,
            100,
            107,
            115,
            6,
            73,
            45,
            77,
            99,
            59,
            83,
            10,
            41,
            73,
            70,
            28,
            65,
            106,
            18,
            95,
            90
        };
    }

    private static byte[] m3319() {
        return new byte[]{
            -91,
            -88,
            99,
            27,
            60,
            46,
            22,
            87,
            23,
            10,
            96,
            119,
            85,
            6,
            100,
            112,
            115,
            17,
            73,
            110,
            77,
            117,
            59,
            85,
            10,
            47,
            73,
            89,
            28,
            75,
            106,
            14,
            95,
            4,
            1,
            88,
            124,
            38,
            94,
            13,
            37,
            43,
            21,
            28,
            35,
            126
        };
    }

    private static byte[] m3320() {
        return new byte[]{
            -91,
            -88,
            99,
            26,
            60,
            42,
            22,
            89,
            23,
            7,
            96,
            123,
            85,
            0,
            100,
            50,
            115,
            78,
            73,
            95,
            77,
            41,
            59,
            27,
            10,
            51,
            73,
            89,
            28,
            80,
            106,
            2,
            95,
            70,
            1,
            77
        };
    }

    private static byte[] m3321() {
        return new byte[]{
            -91,
            -88,
            99,
            26,
            60,
            42,
            22,
            89,
            23,
            7,
            96,
            123,
            85,
            0,
            100,
            50,
            115,
            78,
            73,
            95,
            77,
            33,
            59,
            2,
            10,
            118,
            73,
            88,
            28,
            77,
            106,
            20,
            95,
            75,
            1,
            90,
            124,
            59
        };
    }

    private static byte[] m3322() {
        return new byte[]{
            -89,
            -88,
            110,
            31,
            56,
            62,
            24,
            78,
            16,
            6,
            102,
            103,
            84,
            16,
            108,
            48,
            120,
            13,
            79,
            103,
            68,
            114,
            59,
            74,
            13,
            59,
            67,
            71,
            30,
            86,
            111,
            11,
            83,
            67,
            3,
            95,
            119,
            109,
            83,
            23,
            33,
            34,
            22,
            29,
            32,
            121,
            121,
            78,
            66,
            43,
            61,
            23,
            64,
            4,
            3,
            57,
            3,
            5
        };
    }

    private static byte[] m3323() {
        return new byte[]{-89, -90, 106, 11, 61, 43, 22, 95, 28, 4, 102, 120, 80, 18};
    }

    private static int m3324(int par0, int par1) {
        return par0 ^ par1;
    }
}
