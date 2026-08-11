package dev.tenacity.module.settings.impl;


import dev.tenacity.module.settings.Setting;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.function.Supplier;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class DynamicBooleanSetting extends Setting {
    private boolean f1316;
    private final Supplier<Boolean> f1317;
    private static int f1318;
    private transient int f1319;
    private static String f1320 = ByteBuffer.wrap(m1102()).asCharBuffer().toString();
    private static String[] f1321 = new String[17];

    public DynamicBooleanSetting(String par0, boolean par1) {
        super();
        int var12 = 788280733 ^ 1173094766;
        
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                case 258936198:
                    var12 = 1024869564 ^ var12;
                case 134405387:
                    var12 = 517074672 ^ 907601697 ^ Integer.parseInt("2127526302");
                    this.f1319 = 1014011307 ^ f1318;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                            case 104725156:
                            default:
                                throw new IllegalAccessException();
                            case 111947679:
                                var12 ^= 1992465756;
                            case 531607575:
                                break label25;
                            case 1161966391:
                        }
                    }
                case 1535768979:
                    break;
                case 1572439314:
                default:
                    throw new IllegalAccessException();
            }
        }

        var12 = 288519327 ^ var12;
        DynamicBooleanSetting var5 = this;
        String var4 = par0;
        var5.name = var4;
        var12 = 968401258 ^ var12;
        DynamicBooleanSetting var6 = this;
        boolean var8 = par1;
        var6.f1316 = var8;
        var12 = 1729722845 ^ var12;
        DynamicBooleanSetting var7 = this;
        Object var9 = null;
        var7.f1317 = (Supplier<Boolean>)var9;
        var12 = 1497664955 ^ var12;
    }

    public DynamicBooleanSetting(String par0, boolean par1, Supplier<Boolean> par2) {
        super();
        int var13 = 2071409484 ^ 193560965;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                case 183306907:
                    var13 = 1010606999 ^ var13;
                case 1440868485:
                    var13 = 934412855 ^ 96430839 ^ Integer.parseInt("2127526302");
                    this.f1319 = 1014011307 ^ f1318;
                    var13 = 430195547 ^ var13;
                    var13 = 662242619 ^ var13;
                    DynamicBooleanSetting var6 = this;
                    String var5 = par0;
                    var6.name = var5;
                    var13 = 1193055198 ^ var13;
                    DynamicBooleanSetting var7 = this;
                    boolean var9 = par1;
                    var7.f1316 = var9;
                    var13 = 938338641 ^ var13;
                    DynamicBooleanSetting var8 = this;
                    Supplier var10 = par2;
                    var8.f1317 = var10;
                    var13 = 1067161469 ^ var13;
                    return;
                case 636242341:
                    break;
                case 873106809:
                default:
                    throw new IOException();
            }
        }
    }

    public Boolean getValue() {
        int var6 = 377440096 ^ 797251118 ^ 781085647;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1147022328) {
            var6 = 293188129 ^ var6;
            DynamicBooleanSetting var1 = this;
            boolean var2 = var1.f1316;
            return var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 812401920) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (426718898 ^ var6)) {
                int var10000 = 978256169 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1147022328
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (416303004 ^ var6)) {
                    var10000 = 256718228 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public void setValue(boolean par0) {
        int var6 = 1960298656 ^ 1554824685 ^ 781085647;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 933819408) {
            var6 ^= 266853898;
            DynamicBooleanSetting var2 = this;
            boolean var3 = par0;
            var2.f1316 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1217791040) {
                var6 = 722601969 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1217791040) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (810653281 ^ var6)) {
                int var10000 = 2082695442 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 933819408
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1917433957 ^ var6)) {
                    var10000 = 1236468253 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public Boolean getConfigValue() {
        int var6 = 402224958 ^ 837831705 ^ 781085647;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1144686400) {
            var6 = 1034501654 ^ var6;
            DynamicBooleanSetting var1 = this;
            boolean var2 = var1.f1316;
            return var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1452050447) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1158419477 ^ var6)) {
                int var10000 = 1957208931 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1144686400
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1620879479 ^ var6)) {
                    var10000 = 449970691 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    static {
        f1321[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1321[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1321[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1321[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1321[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1321[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1321[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1321[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1321[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1321[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1321[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1321[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1321[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1321[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1321[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1321[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1321[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(7743578332071592845L).nextInt();
        f1318 = -1120693837 ^ var3;
    }

    public static String lsbjfigwsw(byte[] par0, int par1) {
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
        String var29 = f1320;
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

    private static byte[] m1102() {
        return new byte[0];
    }
}
