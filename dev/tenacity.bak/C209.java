package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class C209 extends C259 {
    private static int f1255;
    private transient int f1256;
    private static byte[] f1257 = m1073();
    private static String[] f1258 = new String[19];

    public C209() {
        super("unbind", "unbinds a module", ".unbind [module]", new String[var5]);
        int var9 = 1133164023 ^ 188414225;
        
        String var2 = "unbind";
        String var3 = "unbinds a module";
        String var4 = ".unbind [module]";
        byte var5 = 0;
        String[] var6 = new String[var5];
        
        var9 = m1076(var9, 444443356);
        var9 = 711224070 ^ 1128829820 ^ Integer.parseInt("1004609088");
        this.f1256 = 1552656065 ^ f1255;
        var9 = m1076(var9, 1377886531);
        var9 = 1429352255 ^ var9;
    }

    @Override
    public void execute(String[] par0) {
        int var38;
        label259: {
            label233: {
                label232: {
                    label244: {
                        var38 = 1614656370 ^ 1806749067 ^ 68818472;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 2092648072) {
                            var38 ^= 1798525211;
                            String[] var2 = par0;
                            int var6 = var2.length;
                            byte var3 = (byte)(1688484299 ^ var38);
                            if (var6 != var3) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 622972499) {
                                    var38 = 817544777 ^ var38;
                                    C209 var17 = this;
                                    var17.usage();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1594606566) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                                                case 50033299:
                                                    var38 ^= 548944015;
                                                case 502214462:
                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var38) != 33777281) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var34) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var38)) {
                                                            case -1523189661:
                                                                var38 = 1999604616 ^ var38;
                                                                break;
                                                            case 1701066761:
                                                                var38 = 790999941 ^ var38;
                                                                break;
                                                            default:
                                                                throw new IOException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 474588192) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                        != 474588192
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                    != (954717360 ^ var38)
                                                            );

                                                            int var58 = 652111872 ^ var38;
                                                            throw new IOException("double");
                                                        }

                                                        var38 = 900291769 ^ var38;
                                                        return;
                                                    }
                                                case 158843476:
                                                default:
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1701066761) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (613628726 ^ var38)
                                                    );

                                                    int var57 = 1520913177 ^ var38;
                                                    throw new RuntimeException("double");
                                                case 1174850446:
                                            }
                                        }
                                    }
                                    break label259;
                                }
                            } else {
                                var38 = m1076(var38, 595365591);
                                String[] var7 = par0;
                                byte var18 = (byte)(1205384989 ^ var38);
                                String var8 = var7[var18];
                                String var4 = var8;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1053145322) {
                                    break label244;
                                }

                                var38 ^= 1787141813;

                                try {
                                    C361 var9 = C361.INSTANCE;
                                    C344 var10 = var9.getModuleCollection();
                                    String var19 = var4;
                                    C73 var11 = var10.getModuleByName(var19);
                                    C73 var5 = var11;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1793674561) {
                                        break label244;
                                    }

                                    var38 ^= 1063640387;
                                    C73 var12 = var5;
                                    C371 var13 = var12.getKeybind();
                                    byte var20 = (byte)(305722603 ^ var38);
                                    var13.setCode(var20);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1849186472) {
                                        break label232;
                                    }

                                    var38 ^= 1510253834;
                                    C209 var14 = this;
                                    StringBuilder var21 = new StringBuilder();
                                    String var26 = wxgxynbrik(m1074(), var38);
                                    StringBuilder var22 = var21.append(var26);
                                    C73 var27 = var5;
                                    String var28 = var27.getName();
                                    StringBuilder var23 = var22.append(var28);
                                    String var29 = wxgxynbrik(m1075(), var38);
                                    StringBuilder var24 = var23.append(var29);
                                    String var25 = var24.toString();
                                    var14.sendChatWithPrefix(var25);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1105366794) {
                                        break label233;
                                    }

                                    var38 ^= 102526167;
                                } catch (Exception var36) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var38)) {
                                        case -1849186472:
                                            var38 = 1495630736 ^ var38;
                                            break;
                                        case 1105366794:
                                            var38 = 52504218 ^ var38;
                                            break;
                                        case 1793674561:
                                            var38 = 1715494611 ^ var38;
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1491844058) {
                                        var38 = 1923504189 ^ var38;
                                        C209 var16 = this;
                                        var16.usage();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -841385423) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1523189661) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1158116316 ^ var38)) {
                                                    int var10000 = 1539424596 ^ var38;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -841385423
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                            == (1297184762 ^ var38)) {
                                                        var10000 = 42313987 ^ var38;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var38 = 261834619 ^ var38;
                                        return;
                                    }
                                    break label259;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1895950770) {
                                    break label232;
                                }

                                label229:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                                        case 123615416:
                                            var38 ^= 698390693;
                                        case 631898622:
                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var38) != 143206220) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var35) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var38)) {
                                                    case -640944871:
                                                        var38 = m1076(var38, 1021728479);
                                                        break;
                                                    case 1006972059:
                                                        var38 = 1616874991 ^ var38;
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1056523232) {
                                                var38 = m1076(var38, 838811713);
                                                return;
                                            }
                                            break label229;
                                        case 538330758:
                                            break;
                                        case 1052362463:
                                        default:
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -640944871) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (1554485121 ^ var38));

                                            int var45 = 1611611257 ^ var38;
                                            throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 2092648072) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1953238645 ^ var38)) {
                                int var51 = 1590063590 ^ var38;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1056523232
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (2076226075 ^ var38)) {
                                    var51 = 1178548475 ^ var38;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 622972499
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1573805074 ^ var38)) {
                                        var51 = 1996278802 ^ var38;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1793674561) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (245864078 ^ var38)) {
                            int var49 = 2056564635 ^ var38;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1053145322
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1363369860 ^ var38)) {
                                var49 = 942070380 ^ var38;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1849186472) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (481057994 ^ var38)) {
                        int var47 = 125269963 ^ var38;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1895950770
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (806489332 ^ var38)) {
                            var47 = 1567219628 ^ var38;
                            throw new IOException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1105366794) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (1048676624 ^ var38));

            int var46 = 1280595595 ^ var38;
            throw new IOException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1006972059) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (244590584 ^ var38)) {
                int var54 = 1502500583 ^ var38;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1594606566
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1172536470 ^ var38)) {
                    var54 = 1686093954 ^ var38;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1491844058
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1904118682 ^ var38)) {
                        var54 = 421095801 ^ var38;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    static {
        f1258[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1258[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f1258[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f1258[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f1258[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f1258[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f1258[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f1258[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f1258[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f1258[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f1258[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1258[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1258[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f1258[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f1258[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f1258[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f1258[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f1258[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f1258[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-8204244647107113958L).nextInt();
        f1255 = 1810973394 ^ var3;
    }

    public static String wxgxynbrik(byte[] par0, int par1) {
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
            byte[] var28 = f1257;
            int var31 = var9;
            byte[] var34 = f1257;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m1073() {
        return new byte[]{80, 38, 59, 112, 90, 40, 122, 89, 56, 12, 60, 45, 70, 100, 36, 67, 53, 97, 1, 24, 25};
    }

    private static byte[] m1074() {
        return new byte[]{
            -97,
            -21,
            10,
            18,
            99,
            124,
            72,
            27,
            15,
            31,
            13,
            116,
            119,
            48,
            29,
            11,
            7,
            53,
            54,
            66,
            40,
            12,
            23,
            110,
            73,
            75,
            26,
            42,
            110,
            100,
            61,
            124,
            28,
            87
        };
    }

    private static byte[] m1075() {
        return new byte[]{-97, -21, 10, 97, 99, 109, 72, 0, 15, 31, 13, 81, 119, 26, 29, 60, 7, 18};
    }

    private static int m1076(int par0, int par1) {
        return par0 ^ par1;
    }
}
