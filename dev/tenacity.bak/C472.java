package dev.tenacity;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public enum C472 {
    PUBLIC,
    BETA,
    DEV;

    private final String f3089;
    private static byte[] f3091 = m3247();

    public String getName() {
        int var5 = 25825219 ^ 206362586 ^ 608416473;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1277908481) {
            var5 = 2068175357 ^ var5;
            C472 var1 = this;
            return var1.f3089;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1778017814) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (797582008 ^ var5)) {
                int var10000 = 576418440 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1277908481
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (967036967 ^ var5)) {
                    var10000 = 1873104073 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    C472(String par2) {
        super(par0, par1);
        int var11 = 201215968 ^ 499729512;
        
        String var5 = par0;
        int var6 = par1;
        
        var11 = 941601532 ^ var11;
        var11 = 1307131551 ^ 1318496589 ^ Integer.parseInt("760688294");
        var11 = m3254(var11, 2003955575);
        C472 var7 = this;
        String var8 = par2;
        var7.f3089 = var8;
    }

    // $VF: Failed to inline enum fields
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    static {
        int var22 = 228376819 ^ 1579695983 ^ Integer.parseInt("760688294");
        var22 = 1917471485 ^ var22;
        String var1 = igvtscetxi(m3252(), var22);
        byte var2 = (byte)(212442055 ^ var22);
        String var3 = igvtscetxi(m3253(), var22);
        C472 var0 = new C472(var3);
        PUBLIC = var0;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1699536440) {
            var22 ^= 1935998845;
            String var8 = igvtscetxi(m3248(), var22);
            byte var13 = (byte)(2144167099 ^ var22);
            String var18 = igvtscetxi(m3249(), var22);
            C472 var4 = new C472(var18);
            BETA = var4;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -26532397) {
                var22 ^= 258056085;
                String var9 = igvtscetxi(m3250(), var22);
                byte var14 = (byte)(1890384685 ^ var22);
                String var19 = igvtscetxi(m3251(), var22);
                C472 var5 = new C472(var19);
                DEV = var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -2056791685) {
                    var22 = 910682955 ^ var22;
                    byte var6 = (byte)(1189810279 ^ var22);
                    C472[] var7 = new C472[var6];
                    byte var10 = (byte)(1189810276 ^ var22);
                    C472 var15 = PUBLIC;
                    var7[var10] = var15;
                    byte var11 = (byte)(1189810277 ^ var22);
                    C472 var16 = BETA;
                    var7[var11] = var16;
                    byte var12 = (byte)(1189810278 ^ var22);
                    C472 var17 = DEV;
                    var7[var12] = var17;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1699536440) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1523742252 ^ var22)) {
                int var10000 = 1754404934 ^ var22;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 928547618
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1838729995 ^ var22)) {
                    var10000 = 1838887388 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -2056791685
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (545905507 ^ var22)) {
                        var10000 = 210014840 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -26532397
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (198799062 ^ var22)) {
                            var10000 = 1559575281 ^ var22;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }
    }

    public static String igvtscetxi(byte[] par0, int par1) {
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
            byte[] var28 = f3091;
            int var31 = var9;
            byte[] var34 = f3091;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m3247() {
        return new byte[]{
            111,
            107,
            114,
            49,
            50,
            118,
            117,
            83,
            74,
            46,
            30,
            25,
            2,
            46,
            62,
            112,
            35,
            122,
            79,
            16,
            57,
            21,
            22,
            74,
            53,
            102,
            123,
            85,
            25,
            74,
            127,
            58,
            106,
            1,
            84,
            69,
            25,
            62,
            13,
            55,
            50,
            62,
            31,
            24,
            21,
            123,
            17,
            120,
            87,
            34,
            17,
            99,
            61,
            114,
            18,
            77,
            121
        };
    }

    private static byte[] m3248() {
        return new byte[]{-93, -91, 70, 71, 3, 5, 66, 55, 115, 87};
    }

    private static byte[] m3249() {
        return new byte[]{-93, -91, 70, 71, 3, 37, 66, 23, 115, 119};
    }

    private static byte[] m3250() {
        return new byte[]{-96, -84, 75, 69, 1, 11, 65, 51};
    }

    private static byte[] m3251() {
        return new byte[]{-96, -84, 75, 69, 1, 43, 65, 19, 114, 124, 47, 77, 59, 113, 13, 56, 23, 41, 119, 85};
    }

    private static byte[] m3252() {
        return new byte[]{-93, -91, 64, 85, 6, 17, 69, 36, 127, 80, 47, 98, 54, 89};
    }

    private static byte[] m3253() {
        return new byte[]{-93, -91, 64, 85, 6, 49, 69, 4, 127, 112, 47, 66, 54, 121};
    }

    private static int m3254(int par0, int par1) {
        return par0 ^ par1;
    }
}
