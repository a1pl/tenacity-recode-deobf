package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import org.lwjgl.input.Keyboard;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C258 extends C259 {
    private static int f1555;
    private transient int f1556;
    private static String[] f1557 = new String[18];

    public C258() {
        super("bind", "Binds a module to a certain key", ".bind [module] [key]", new String[var5]);
        int var9 = 1933260250 ^ 2118827064;
        
        String var2 = "bind";
        String var3 = "Binds a module to a certain key";
        String var4 = ".bind [module] [key]";
        byte var5 = 0;
        String[] var6 = new String[var5];
        
        var9 = 1461115753 ^ var9;
        var9 = 583983031 ^ 2086621993 ^ Integer.parseInt("83287573");
        this.f1556 = 1493756535 ^ f1555;
        var9 = m1365(var9, 1488155958);
        var9 = 53098287 ^ var9;
    }

    @Override
    public void execute(String[] par0) {
        int var48;
        label215: {
            label214: {
                var48 = 346123199 ^ 1985262559 ^ 436103292;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -664960797) {
                    var48 ^= 769735383;
                    String[] var2 = par0;
                    int var8 = var2.length;
                    byte var3 = (byte)(1458211529 ^ var48);
                    if (var8 == var3) {
                        var48 = 1873996979 ^ var48;
                        String[] var9 = par0;
                        byte var20 = (byte)(962094712 ^ var48);
                        String var10 = var9[var20];
                        String var6 = var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -893176895) {
                            var48 = 350016324 ^ var48;

                            label237: {
                                label220: {
                                    try {
                                        C361 var11 = C361.INSTANCE;
                                        C344 var12 = var11.getModuleCollection();
                                        String var21 = var6;
                                        C73 var13 = var12.getModuleByName(var21);
                                        C73 var7 = var13;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 1814407649) {
                                            break label220;
                                        }

                                        var48 ^= 861614974;
                                        C73 var14 = var7;
                                        C371 var15 = var14.getKeybind();
                                        String[] var22 = par0;
                                        byte var4 = (byte)(517965379 ^ var48);
                                        String var23 = var22[var4];
                                        String var24 = var23.toUpperCase();
                                        int var25 = Keyboard.getKeyIndex(var24);
                                        var15.setCode(var25);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -151244272) {
                                            break label237;
                                        }

                                        var48 ^= 173334757;
                                        C258 var16 = this;
                                        StringBuilder var26 = new StringBuilder();
                                        String var32 = rmpkwdznuy(m1363(), m1362(), var48);
                                        StringBuilder var27 = var26.append(var32);
                                        C73 var33 = var7;
                                        String var34 = var33.getName();
                                        StringBuilder var28 = var27.append(var34);
                                        String var35 = rmpkwdznuy(m1364(), m1362(), var48);
                                        StringBuilder var29 = var28.append(var35);
                                        String[] var36 = par0;
                                        byte var5 = (byte)(344680102 ^ var48);
                                        String var37 = var36[var5];
                                        String var38 = var37.toUpperCase();
                                        StringBuilder var30 = var29.append(var38);
                                        String var31 = var30.toString();
                                        var16.sendChatWithPrefix(var31);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1537526472) {
                                            break label214;
                                        }

                                        var48 ^= 2012583285;
                                    } catch (Exception var45) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var48)) {
                                            case -1537526472:
                                                var48 = m1365(var48, 816940607);
                                                break;
                                            case -151244272:
                                                var48 = 988112602 ^ var48;
                                                break;
                                            case 1814407649:
                                                var48 = 163468708 ^ var48;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 567739585) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 567739585) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != (1472682187 ^ var48));

                                            int var57 = 2000127980 ^ var48;
                                            throw new IllegalAccessException("double");
                                        }

                                        var48 = 1363573454 ^ var48;
                                        C258 var18 = this;
                                        var18.usage();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1411067213) {
                                            var48 = 1297122305 ^ var48;
                                            return;
                                        }
                                        break label237;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 469212819) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 469212819) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != (1240705197 ^ var48));

                                        int var60 = 2122025469 ^ var48;
                                        throw new IllegalAccessException("double");
                                    }

                                    var48 = 2113172888 ^ var48;

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var48) != 187464357) {
                                            throw null;
                                        }

                                        throw new IllegalAccessException();
                                    } catch (IllegalAccessException var44) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var48)) {
                                            case -828261558:
                                                var48 = 1268617716 ^ var48;
                                                break;
                                            case -195808688:
                                                var48 = 214114519 ^ var48;
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1840433944) {
                                        var48 = 711309514 ^ var48;
                                        return;
                                    }
                                    break label215;
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 1814407649) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != (285988333 ^ var48));

                                int var67 = 908797446 ^ var48;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1050611015) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1920668367 ^ var48)) {
                                    int var64 = 1969696621 ^ var48;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -151244272
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (770603044 ^ var48)) {
                                        var64 = 170226200 ^ var48;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1411067213
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (248613420 ^ var48)) {
                                            var64 = 1655853045 ^ var48;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -893176895) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != (1926045286 ^ var48));

                        int var56 = 1899674771 ^ var48;
                        throw new RuntimeException("double");
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1219209638) {
                        var48 = 1095921391 ^ var48;
                        C258 var19 = this;
                        var19.usage();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1111023328) {
                            var48 = 1660538152 ^ var48;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var48) != 53365446) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var43) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var48)) {
                                    case -1705134381:
                                        var48 = 164167335 ^ var48;
                                        break;
                                    case -1442232221:
                                        var48 = 264397169 ^ var48;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -736476181) {
                                var48 = 1118787114 ^ var48;
                                return;
                            }
                            break label215;
                        }
                        break label214;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1219209638) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1386692283 ^ var48)) {
                        int var10000 = 1986420181 ^ var48;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -664960797
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (253503714 ^ var48)) {
                            var10000 = 2021450875 ^ var48;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1537526472) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1038566579 ^ var48)) {
                    int var61 = 349292692 ^ var48;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1442232221
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (702238859 ^ var48)) {
                        var61 = 1099713410 ^ var48;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1111023328
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (701335949 ^ var48)) {
                            var61 = 1653912033 ^ var48;
                            throw new IOException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1840433944) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1471693953 ^ var48)) {
                int var58 = 2122330727 ^ var48;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -736476181
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1394590648 ^ var48)) {
                    var58 = 1850042514 ^ var48;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    static {
        f1557[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1557[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-4260848543198695403L).nextInt();
        f1555 = 2099289277 ^ var3;
    }

    public static String rmpkwdznuy(byte[] par0, byte[] par1, int par2) {
        int var3 = par2;
        String var9 = Integer.toString(var3);
        byte[] var10 = var9.getBytes();
        byte[] var7 = var10;
        byte var11 = 0;
        int var8 = var11;

        while (true) {
            int var12 = var8;
            byte[] var4 = par0;
            int var16 = var4.length;
            if (var12 >= var16) {
                byte[] var25 = par0;
                Charset var30 = StandardCharsets.UTF_16;
                return new String(var25, var30);
            }

            byte[] var13 = par0;
            int var17 = var8;
            byte var19 = var13[var17];
            byte[] var26 = var7;
            int var5 = var8;
            byte[] var6 = var7;
            int var34 = var6.length;
            int var31 = var5 % var34;
            byte var27 = var26[var31];
            int var20 = var19 ^ var27;
            byte var21 = (byte)var20;
            var13[var17] = var21;
            byte[] var14 = par0;
            int var18 = var8;
            byte var22 = var14[var18];
            byte[] var28 = par1;
            int var32 = var8;
            byte[] var35 = par1;
            int var36 = var35.length;
            int var33 = var32 % var36;
            byte var29 = var28[var33];
            int var23 = var22 ^ var29;
            byte var24 = (byte)var23;
            var14[var18] = var24;
            var8++;
        }
    }

    private static byte[] m1362() {
        return new byte[]{
            83,
            124,
            43,
            84,
            84,
            67,
            123,
            48,
            17,
            50,
            69,
            63,
            125,
            7,
            74,
            97,
            111,
            119,
            94,
            125,
            17,
            88,
            124,
            78,
            2,
            9,
            25,
            1,
            29,
            66,
            70,
            11,
            42,
            40,
            49,
            114,
            76,
            83,
            97,
            104,
            120,
            125,
            1,
            70,
            110,
            16,
            81,
            49,
            67,
            13,
            12,
            25,
            13
        };
    }

    private static byte[] m1363() {
        return new byte[]{
            -98,
            -73,
            31,
            49,
            108,
            22,
            74,
            116,
            34,
            33,
            113,
            96,
            75,
            90,
            122,
            41,
            95,
            38,
            109,
            32,
            37,
            0,
            68,
            26,
            51,
            25,
            42,
            84,
            41,
            25,
            112,
            65,
            26,
            57
        };
    }

    private static byte[] m1364() {
        return new byte[]{-98, -73, 31, 66, 108, 7, 74, 111, 34, 33};
    }

    private static int m1365(int par0, int par1) {
        return par1 ^ par0;
    }
}
