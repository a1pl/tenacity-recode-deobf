package dev.tenacity.utils.misc;

import com.viaversion.viaversion.api.platform.PlatformTask;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.Future;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class AsyncTask implements PlatformTask<Future<?>> {
    private final Future<?> f989;
    private static int f990;
    private transient int f991;
    private static String f992 = ByteBuffer.wrap(m897()).asCharBuffer().toString();
    private static String[] f993 = new String[15];

    public AsyncTask(Future<?> par0) {
        super();
        int var7 = 1670406715 ^ 1452932279;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                case 113415718:
                    var7 = 452616952 ^ var7;
                case 1560463816:
                    var7 = 453668489 ^ 639796063 ^ Integer.parseInt("316346786");
                    this.f991 = 1081042392 ^ f990;
                    var7 = 1715469576 ^ var7;
                    var7 = 977102739 ^ var7;
                    AsyncTask var4 = this;
                    Future var3 = par0;
                    var4.f989 = var3;
                    var7 = 994716609 ^ var7;
                    return;
                case 1551741347:
                    break;
                case 1766747854:
                default:
                    throw new RuntimeException();
            }
        }
    }

    public Future<?> getObject() {
        int var5 = 1196217983 ^ 684459453 ^ 320262161;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -458219877) {
            var5 = 259745173 ^ var5;
            AsyncTask var1 = this;
            return var1.f989;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1620364749) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (492796045 ^ var5)) {
                int var10000 = 719215718 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -458219877
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (607435800 ^ var5)) {
                    var10000 = 898485898 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public void cancel() {
        int var7 = 1090555617 ^ 752144296 ^ 320262161;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -166425917) {
            var7 = 2006823477 ^ var7;
            AsyncTask var1 = this;
            Future var3 = var1.f989;
            byte var2 = (byte)(157229933 ^ var7);
            boolean var4 = var3.cancel((boolean)var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1257839464) {
                var7 = 632455817 ^ var7;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1257839464) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (206330765 ^ var7));

                int var11 = 993929048 ^ var7;
                throw new RuntimeException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -166425917) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (27343241 ^ var7)) {
                    int var10000 = 513822334 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1735200545
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2108939246 ^ var7)) {
                        var10000 = 74980966 ^ var7;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    static {
        f993[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f993[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f993[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f993[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f993[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f993[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f993[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f993[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f993[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f993[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f993[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f993[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f993[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f993[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f993[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(-4072839148117139229L).nextInt();
        f990 = 1910467853 ^ var3;
    }

    public static String ifmjsagfwz(byte[] par0, int par1) {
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
        String var29 = f992;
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

    private static byte[] m897() {
        return new byte[0];
    }
}
