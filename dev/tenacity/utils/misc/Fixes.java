package dev.tenacity.utils.misc;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class Fixes {
    public static boolean keepShadersOnPerspectiveChange;
    public static boolean parallaxFix;
    public static boolean cullingFix;
    public static boolean resourceExploitFix;
    public static boolean layersInTab;
    public static boolean playerVoidRendering;
    public static boolean fixedAlexArms;
    public static boolean fixActionbarOverlap;
    public static boolean skipActionbarFadeInOnRefresh;
    private static int f2670;
    private transient int f2671;
    private static String f2672;
    private static String[] f2673;

    public Fixes() {
        super();
        int var4 = 1520869499 ^ 980327022;
        
        
        var4 = m2740(var4, 1055947639);
        var4 = 647089246 ^ 524202194 ^ Integer.parseInt("1737965038");
        this.f2671 = 1457579826 ^ f2670;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 18105630:
                default:
                    throw new IOException();
                case 109879445:
                    var4 = 389550221 ^ var4;
                case 1027047400:
                    return;
                case 1738184998:
            }
        }
    }

    static {
        int var15;
        label95: {
            f2673 = new String[15];
            f2673[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2673[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2673[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
            f2673[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
            f2673[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
            f2673[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
            f2673[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
            f2673[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f2673[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f2673[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f2673[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
            f2673[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
            f2673[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
            f2673[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2673[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
            var15 = 1984614793 ^ 473378108 ^ Integer.parseInt("1737965038");
            f2672 = ByteBuffer.wrap(m2739()).asCharBuffer().toString();
            int var11 = new Random(-6768037607971239218L).nextInt();
            f2670 = 2098115632 ^ var11;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1867909848) {
                var15 = 705545816 ^ var15;
                byte var0 = (byte)(669452034 ^ var15);
                keepShadersOnPerspectiveChange = (boolean)var0;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1060648985) {
                    break label95;
                }

                var15 = 843906035 ^ var15;
                byte var1 = (byte)(363592944 ^ var15);
                parallaxFix = (boolean)var1;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1386223744) {
                    var15 ^= 1672192970;
                    byte var2 = (byte)(1979735867 ^ var15);
                    cullingFix = (boolean)var2;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1341982253) {
                        var15 = 276014708 ^ var15;
                        byte var3 = (byte)(1718876495 ^ var15);
                        resourceExploitFix = (boolean)var3;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 866110067) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 866110067) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1046795544 ^ var15));

                            int var26 = 699823887 ^ var15;
                            throw new RuntimeException("double");
                        }

                        var15 = 1865868551 ^ var15;
                        byte var4 = (byte)(155524168 ^ var15);
                        layersInTab = (boolean)var4;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1244193352) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -371015742) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (612709013 ^ var15)) {
                                    int var24 = 1920012024 ^ var15;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1244193352
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (783715271 ^ var15)) {
                                        var24 = 89262794 ^ var15;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        var15 = 1323536564 ^ var15;
                        byte var5 = (byte)(1202097404 ^ var15);
                        playerVoidRendering = (boolean)var5;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1026844650) {
                            var15 = 359683898 ^ var15;
                            byte var6 = (byte)(1389812678 ^ var15);
                            fixedAlexArms = (boolean)var6;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1766400454) {
                                var15 = 629167613 ^ var15;
                                byte var7 = (byte)(2002161211 ^ var15);
                                fixActionbarOverlap = (boolean)var7;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1162579501) {
                                    var15 = 711645634 ^ var15;
                                    byte var8 = (byte)(1564235769 ^ var15);
                                    skipActionbarFadeInOnRefresh = (boolean)var8;
                                    return;
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1162579501) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (870707940 ^ var15));

                                int var23 = 1355903200 ^ var15;
                                throw new RuntimeException("double");
                            }
                            break label95;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1026844650) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1897857557 ^ var15)) {
                    int var10000 = 1483598979 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1867909848
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (317925515 ^ var15)) {
                        var10000 = 458306496 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1341982253
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1415136957 ^ var15)) {
                            var10000 = 1716734896 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1386223744
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (770719581 ^ var15)) {
                                var10000 = 2021641642 ^ var15;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1060648985) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1466917581 ^ var15)) {
                int var27 = 1242178627 ^ var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1766400454
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (457886817 ^ var15)) {
                    var27 = 1848720159 ^ var15;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    public static String aunnkfdpui(byte[] par0, int par1) {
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
        String var29 = f2672;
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
                byte[] var85 = var11;
                Charset var89 = StandardCharsets.UTF_16BE;
                return new String(var85, var89);
            }

            byte[] var35 = var11;
            int var67 = var12;
            byte var86 = var35[var67];
            byte[] var90 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var91 = var90[var92];
            int var87 = var86 ^ var91;
            byte var88 = (byte)var87;
            var35[var67] = var88;
            var12++;
        }
    }

    private static byte[] m2739() {
        return new byte[0];
    }

    private static int m2740(int par0, int par1) {
        return par1 ^ par0;
    }
}
