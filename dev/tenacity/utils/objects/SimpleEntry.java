package dev.tenacity.utils.objects;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Map.Entry;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class SimpleEntry<K, V> implements Entry<K, V> {
    private final K f1078;
    private V f1079;
    private static int f1080;
    private transient int f1081;
    private static byte[] f1082 = m948();
    private static String[] f1083 = new String[15];

    public SimpleEntry(K par0, V par1) {
        super();
        int var10 = 137325562 ^ 1610002313;
        
        
        var10 = 1566679483 ^ var10;
        var10 = 1427690398 ^ 612761541 ^ Integer.parseInt("2066041235");
        this.f1081 = 2106203500 ^ f1080;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                case 80039819:
                    var10 ^= 486582267;
                case 1441242841:
                    var10 = 1984654805 ^ var10;
                    SimpleEntry var5 = this;
                    Object var4 = par0;
                    var5.f1078 = (K)var4;
                    var10 = 1068651531 ^ var10;
                    SimpleEntry var6 = this;
                    Object var7 = par1;
                    var6.f1079 = (V)var7;
                    var10 = 1707512998 ^ var10;
                    return;
                case 1212749688:
                    break;
                case 1421178071:
                default:
                    throw new RuntimeException();
            }
        }
    }

    @Override
    public K getKey() {
        int var5 = 1806742257 ^ 1401543495 ^ 1116717277;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -709538981) {
            var5 = 1730664719 ^ var5;
            SimpleEntry var1 = this;
            return var1.f1078;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -326401248) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (68530965 ^ var5)) {
                int var10000 = 2102431701 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -709538981
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (372447826 ^ var5)) {
                    var10000 = 1681837959 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    @Override
    public V getValue() {
        int var5 = 1107988954 ^ 1042023231 ^ 1116717277;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -188051007) {
            var5 = 162419799 ^ var5;
            SimpleEntry var1 = this;
            return var1.f1079;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1179110535) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1646598457 ^ var5)) {
                int var10000 = 1960149241 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -188051007
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1262990173 ^ var5)) {
                    var10000 = 1804984525 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    @Override
    public V setValue(V par0) {
        int var10 = 1280864769 ^ 1366791889 ^ 1116717277;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -50257814) {
            var10 = 1501753476 ^ var10;
            SimpleEntry var2 = this;
            Object var5 = var2.f1079;
            Object var4 = var5;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 823567432) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 823567432) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1688338440 ^ var10));

                int var14 = 2129668457 ^ var10;
                throw new IllegalAccessException("double");
            }

            var10 = 109872877 ^ var10;
            SimpleEntry var6 = this;
            Object var3 = par0;
            var6.f1079 = (V)var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 91394848) {
                var10 = 1490078899 ^ var10;
                return (V)var4;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 91394848) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (715896406 ^ var10)) {
                int var10000 = 998340945 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -50257814
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (836098599 ^ var10)) {
                    var10000 = 629538628 ^ var10;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f1083[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1083[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1083[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f1083[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f1083[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f1083[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f1083[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f1083[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1083[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1083[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1083[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f1083[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f1083[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f1083[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1083[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(632697228496667239L).nextInt();
        f1080 = -1360763196 ^ var3;
    }

    public static String ukpegclqaf(byte[] par0, int par1) {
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
            byte[] var27 = f1082;
            int var31 = var7;
            byte[] var34 = f1082;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m948() {
        return new byte[]{110, 5, 102, 118};
    }
}
