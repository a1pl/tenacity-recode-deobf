package dev.tenacity;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

enum C43$ClickPatternScheduler$ButterflyPhase {
    FIRST,
    SECOND,
    BOUNCE;

    private static byte[] f636 = m441();

    C43$ClickPatternScheduler$ButterflyPhase() {
        super(par0, par1);
        int var8 = 1429010820 ^ 748130225;
        C43$ClickPatternScheduler$
        String var4 = par0;
        int var5 = par1;
        
        var8 = m445(var8, 1968312843);
        var8 = 2007134626 ^ 736916367 ^ Integer.parseInt("1353147923");

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var8)) {
                case 151273169:
                    var8 = 562449966 ^ var8;
                case 799151927:
                    return;
                case 229303398:
                    break;
                case 2086160821:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    // $VF: Failed to inline enum fields
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    static {
        int var19 = 1954512342 ^ 1738259854 ^ Integer.parseInt("1353147923");
        var19 = 141373565 ^ var19;
        String var1 = lrwmjvfwlz(m444(), var19);
        byte var2 = (byte)(1261344310 ^ var19);
        C43$ClickPatternScheduler$ButterflyPhase var0 = new C43$ClickPatternScheduler$ButterflyPhase();
        FIRST = var0;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1500819890) {
            var19 = 1405364007 ^ var19;
            String var7 = lrwmjvfwlz(m442(), var19);
            byte var12 = (byte)(418033936 ^ var19);
            C43$ClickPatternScheduler$ButterflyPhase var3 = new C43$ClickPatternScheduler$ButterflyPhase();
            SECOND = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -950695800) {
                var19 ^= 1998917739;
                String var8 = lrwmjvfwlz(m443(), var19);
                byte var13 = (byte)(1875878264 ^ var19);
                C43$ClickPatternScheduler$ButterflyPhase var4 = new C43$ClickPatternScheduler$ButterflyPhase();
                BOUNCE = var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 2122124243) {
                    var19 = 776250009 ^ var19;
                    byte var5 = (byte)(1099629536 ^ var19);
                    C43$ClickPatternScheduler$ButterflyPhase[] var6 = new C43$ClickPatternScheduler$ButterflyPhase[var5];
                    byte var9 = (byte)(1099629539 ^ var19);
                    C43$ClickPatternScheduler$ButterflyPhase var14 = FIRST;
                    var6[var9] = var14;
                    byte var10 = (byte)(1099629538 ^ var19);
                    C43$ClickPatternScheduler$ButterflyPhase var15 = SECOND;
                    var6[var10] = var15;
                    byte var11 = (byte)(1099629537 ^ var19);
                    C43$ClickPatternScheduler$ButterflyPhase var16 = BOUNCE;
                    var6[var11] = var16;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 207101722) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (650839582 ^ var19)) {
                    int var23 = 209084220 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 2122124243
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (524200216 ^ var19)) {
                        var23 = 449835267 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -950695800
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1859899062 ^ var19)) {
                            var23 = 673112259 ^ var19;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1500819890) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (1782985178 ^ var19));

            int var10000 = 1622428155 ^ var19;
            throw new IllegalAccessException("double");
        }
    }

    public static String lrwmjvfwlz(byte[] par0, int par1) {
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
            byte[] var27 = f636;
            int var31 = var7;
            byte[] var34 = f636;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m441() {
        return new byte[]{
            119,
            30,
            82,
            118,
            50,
            49,
            31,
            125,
            121,
            62,
            80,
            108,
            72,
            81,
            120,
            13,
            126,
            47,
            82,
            61,
            62,
            33,
            81,
            94,
            120,
            30,
            91,
            58,
            58,
            42,
            115,
            85,
            120,
            82,
            43,
            5,
            22,
            65,
            21,
            20,
            95,
            21,
            58,
            124,
            103,
            12,
            10,
            36,
            67,
            31,
            42,
            112,
            27,
            70,
            92,
            2,
            82,
            65,
            90,
            41,
            33,
            116,
            82,
            32,
            21,
            28,
            24,
            118,
            15,
            63,
            88,
            119,
            34,
            55,
            45,
            87,
            2,
            99,
            92,
            27,
            117,
            10,
            106,
            70,
            53,
            73,
            92,
            126,
            40,
            57,
            41,
            11,
            120,
            83,
            12,
            55,
            8,
            98,
            44,
            23,
            19
        };
    }

    private static byte[] m442() {
        return new byte[]{-67, -48, 106, 21, 1, 71, 38, 13, 78, 69, 97, 26, 120, 38};
    }

    private static byte[] m443() {
        return new byte[]{-72, -39, 101, 1, 10, 73, 39, 26, 79, 70, 97, 23, 127, 33};
    }

    private static byte[] m444() {
        return new byte[]{-72, -45, 100, 1, 1, 76, 43, 28, 72, 93, 97, 10};
    }

    private static int m445(int par0, int par1) {
        return par1 ^ par0;
    }
}
