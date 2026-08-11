package dev.tenacity.ui.sidegui.utils;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public enum VoteDirection {
    UP,
    DOWN,
    UNVOTE;

    private final String f88;
    private static String f90 = ByteBuffer.wrap(m88()).asCharBuffer().toString();

    public String getActionName() {
        int var5 = 1827720764 ^ 1626318966 ^ 598011926;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 2111615713) {
            var5 = 1435412226 ^ var5;
            VoteDirection var1 = this;
            return var1.f88;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 2111615713) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2098670871 ^ var5)) {
                int var10000 = 376981782 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -777417997
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (498403446 ^ var5)) {
                    var10000 = 111881434 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    VoteDirection(String par2) {
        super(par0, par1);
        int var11 = 466585197 ^ 1167179404;
        
        String var5 = par0;
        int var6 = par1;
        
        var11 = 861364341 ^ var11;
        var11 = 2071424603 ^ 425478151 ^ Integer.parseInt("253918920");
        var11 = m89(var11, 1896763181);
        VoteDirection var7 = this;
        String var8 = par2;
        var7.f88 = var8;
    }

    // $VF: Failed to inline enum fields
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    static {
        int var22 = 1830124800 ^ 1412727499 ^ Integer.parseInt("253918920");
        var22 = 915621800 ^ var22;
        String var1 = syzslvnakd(m82(), var22);
        byte var2 = (byte)(9488043 ^ var22);
        String var3 = syzslvnakd(m83(), var22);
        VoteDirection var0 = new VoteDirection(var3);
        UP = var0;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 75904344) {
            var22 ^= 1232783441;
            String var8 = syzslvnakd(m86(), var22);
            byte var13 = (byte)(1240076027 ^ var22);
            String var18 = syzslvnakd(m87(), var22);
            VoteDirection var4 = new VoteDirection(var18);
            DOWN = var4;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1330673618) {
                var22 ^= 630532254;
                String var9 = syzslvnakd(m84(), var22);
                byte var14 = (byte)(1820272230 ^ var22);
                String var19 = syzslvnakd(m85(), var22);
                VoteDirection var5 = new VoteDirection(var19);
                UNVOTE = var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1677275939) {
                    var22 = 1731356552 ^ var22;
                    byte var6 = (byte)(189612527 ^ var22);
                    VoteDirection[] var7 = new VoteDirection[var6];
                    byte var10 = (byte)(189612524 ^ var22);
                    VoteDirection var15 = UP;
                    var7[var10] = var15;
                    byte var11 = (byte)(189612525 ^ var22);
                    VoteDirection var16 = DOWN;
                    var7[var11] = var16;
                    byte var12 = (byte)(189612526 ^ var22);
                    VoteDirection var17 = UNVOTE;
                    var7[var12] = var17;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1330673618) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1573462336 ^ var22)) {
                int var10000 = 668329055 ^ var22;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1677275939
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1687889921 ^ var22)) {
                    var10000 = 1101471480 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 75904344
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1910990221 ^ var22)) {
                        var10000 = 1754222355 ^ var22;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static String syzslvnakd(byte[] par0, int par1) {
        int var2 = par1;
        String var13 = Integer.toString(var2);
        byte[] var14 = var13.getBytes();
        byte[] var8 = var14;
        byte[] var15 = par0;
        byte var3 = 0;
        byte var16 = var15[var3];
        short var36 = 255;
        int var17 = var16 & var36;
        byte var37 = 24;
        int var18 = var17 << var37;
        byte[] var38 = par0;
        byte var4 = 1;
        byte var39 = var38[var4];
        short var68 = 255;
        int var40 = var39 & var68;
        byte var69 = 16;
        int var41 = var40 << var69;
        int var19 = var18 | var41;
        byte[] var42 = par0;
        byte var70 = 2;
        byte var43 = var42[var70];
        short var71 = 255;
        int var44 = var43 & var71;
        byte var72 = 8;
        int var45 = var44 << var72;
        int var20 = var19 | var45;
        byte[] var46 = par0;
        byte var73 = 3;
        byte var47 = var46[var73];
        short var74 = 255;
        int var48 = var47 & var74;
        int var21 = var20 | var48;
        int var9 = var21;
        byte[] var22 = par0;
        byte var49 = 4;
        byte var23 = var22[var49];
        short var50 = 255;
        int var24 = var23 & var50;
        byte var51 = 24;
        int var25 = var24 << var51;
        byte[] var52 = par0;
        byte var75 = 5;
        byte var53 = var52[var75];
        short var76 = 255;
        int var54 = var53 & var76;
        byte var77 = 16;
        int var55 = var54 << var77;
        int var26 = var25 | var55;
        byte[] var56 = par0;
        byte var78 = 6;
        byte var57 = var56[var78];
        short var79 = 255;
        int var58 = var57 & var79;
        byte var80 = 8;
        int var59 = var58 << var80;
        int var27 = var26 | var59;
        byte[] var60 = par0;
        byte var81 = 7;
        byte var61 = var60[var81];
        short var82 = 255;
        int var62 = var61 & var82;
        int var28 = var27 | var62;
        int var10 = var28;
        String var29 = f90;
        int var63 = var10;
        int var83 = var10;
        int var5 = var9;
        int var84 = var83 + var5;
        String var30 = var29.substring(var63, var84);
        Charset var64 = StandardCharsets.UTF_16BE;
        byte[] var31 = var30.getBytes(var64);
        byte[] var11 = var31;
        byte var32 = 0;
        int var12 = var32;

        while (true) {
            int var33 = var12;
            byte[] var65 = var11;
            int var66 = var65.length;
            if (var33 >= var66) {
                byte[] var88 = var11;
                Charset var91 = StandardCharsets.UTF_16BE;
                return new String(var88, var91);
            }

            byte[] var34 = var11;
            int var67 = var12;
            byte var85 = var34[var67];
            byte[] var89 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var90 = var89[var92];
            int var86 = var85 ^ var90;
            byte var87 = (byte)var86;
            var34[var67] = var87;
            var12++;
        }
    }

    private static byte[] m82() {
        return new byte[]{0, 0, 0, 2, 0, 0, 0, 0};
    }

    private static byte[] m83() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 2};
    }

    private static byte[] m84() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 8};
    }

    private static byte[] m85() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 14};
    }

    private static byte[] m86() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 20};
    }

    private static byte[] m87() {
        return new byte[]{0, 0, 0, 8, 0, 0, 0, 24};
    }

    private static byte[] m88() {
        return new byte[]{
            57,
            97,
            56,
            104,
            57,
            65,
            56,
            72,
            48,
            66,
            51,
            86,
            52,
            76,
            56,
            85,
            49,
            109,
            50,
            126,
            50,
            97,
            50,
            125,
            50,
            108,
            49,
            125,
            49,
            77,
            50,
            94,
            50,
            65,
            50,
            93,
            50,
            76,
            49,
            93,
            49,
            118,
            52,
            127,
            48,
            96,
            54,
            126,
            49,
            86,
            52,
            95,
            48,
            64,
            54,
            94,
            50,
            64,
            49,
            93,
            52,
            68,
            48,
            82
        };
    }

    private static int m89(int par0, int par1) {
        return par1 ^ par0;
    }
}
