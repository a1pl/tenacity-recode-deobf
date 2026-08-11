package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumChatFormatting;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public abstract class C259 {
    protected final Minecraft mc;
    private final String f1558;
    private final String f1559;
    private final String f1560;
    private final String[] f1561;
    public static boolean sendSuccess;
    private static int f1562;
    private transient int f1563;
    private static byte[] f1564 = m1366();
    private static String[] f1565 = new String[15];

    public C259(String par0, String par1, String par2, String... par3) {
        super();
        int var18 = 1835246815 ^ 2107595802;
        
        
        var18 = 934086642 ^ var18;
        var18 = 227525091 ^ 1600832956 ^ Integer.parseInt("1974795112");
        this.f1563 = 714373389 ^ f1562;
        var18 = m1370(var18, 1151237705);
        var18 = 1659045873 ^ var18;
        C259 var7 = this;
        Minecraft var6 = Minecraft.getMinecraft();
        var7.mc = var6;
        var18 = 1653683866 ^ var18;
        C259 var8 = this;
        String var12 = par0;
        var8.f1558 = var12;
        var18 = 1178398368 ^ var18;
        C259 var9 = this;
        String var13 = par1;
        var9.f1559 = var13;
        var18 = 1615027961 ^ var18;
        C259 var10 = this;
        String var14 = par2;
        var10.f1560 = var14;
        var18 = 1287900341 ^ var18;
        C259 var11 = this;
        String[] var15 = par3;
        var11.f1561 = var15;
        var18 = 956915951 ^ var18;
    }

    public abstract void execute(String[] par0);

    public String getName() {
        int var5 = 1780712003 ^ 914214235 ^ 2068846469;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 947045609) {
            var5 = 158344187 ^ var5;
            C259 var1 = this;
            return var1.f1558;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1945361201) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (933586469 ^ var5)) {
                int var10000 = 1752686374 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 947045609
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1266820605 ^ var5)) {
                    var10000 = 20956639 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void sendChatWithPrefix(String par0) {
        int var6 = 1045227394 ^ 1502196981 ^ 2068846469;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -458610800) {
            var6 ^= 1657195451;
            byte var2 = sendSuccess;
            if (var2 == (2119405385 ^ var6)) {
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var6)) {
                        case 79797198:
                            var6 = 1818166283 ^ var6;
                            return;
                        case 1899617437:
                        default:
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1872471536) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (2006467952 ^ var6));

                            int var12 = 2026840169 ^ var6;
                            throw new RuntimeException("double");
                        case 2063990122:
                            break;
                        case 2124056974:
                            return;
                    }
                }
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -224626101) {
                var6 = 408351676 ^ var6;
                String var3 = par0;
                C129.print(var3);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 808183723) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 808183723) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (156878796 ^ var6));

                    int var11 = 1395896579 ^ var6;
                    throw new RuntimeException("double");
                }

                var6 = 1946810295 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -458610800) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1391141873 ^ var6)) {
                int var10000 = 1450998693 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -224626101
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (86090414 ^ var6)) {
                    var10000 = 484679892 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void sendChatError(String par0) {
        int var7 = 1781339037 ^ 2039634288 ^ 2068846469;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1199237955) {
            var7 ^= 93313475;
            String var2 = wrmkmlidtd(m1367(), var7);
            EnumChatFormatting var3 = EnumChatFormatting.RED;
            String var4 = par0;
            C129.print(var2, var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1795433819) {
                var7 = 2095722314 ^ var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1795433819) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1248724822 ^ var7)) {
                int var10000 = 953172734 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1199237955
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (356963401 ^ var7)) {
                    var10000 = 1963118886 ^ var7;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void sendChatWithInfo(String par0) {
        int var8 = 484469113 ^ 1798794681 ^ 2068846469;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1681431080) {
            var8 ^= 421685428;
            byte var2 = sendSuccess;
            if (var2 != (363166705 ^ var8)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1389633656) {
                    var8 ^= 494002926;
                    String var5 = wrmkmlidtd(m1368(), var8);
                    EnumChatFormatting var3 = EnumChatFormatting.BLUE;
                    String var4 = par0;
                    C129.print(var5, var3, var4);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1185204472) {
                        var8 = 2100815962 ^ var8;
                        return;
                    }
                }
            } else {
                label46:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var8)) {
                        case 127539491:
                        default:
                            break label46;
                        case 166770055:
                            var8 = 1615202996 ^ var8;
                            return;
                        case 690943566:
                            break;
                        case 844868883:
                            return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1357149653) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1943712709 ^ var8)) {
                int var10000 = 2009417117 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1681431080
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (528088292 ^ var8)) {
                    var10000 = 1709339981 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1185204472
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1032865054 ^ var8)) {
                        var10000 = 982257953 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1389633656
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (306221305 ^ var8)) {
                            var10000 = 1569966457 ^ var8;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    public void usage() {
        int var10 = 415806558 ^ 2070080484 ^ 2068846469;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -942521864) {
            var10 ^= 1933269556;
            StringBuilder var1 = new StringBuilder();
            String var5 = wrmkmlidtd(m1369(), var10);
            StringBuilder var2 = var1.append(var5);
            C259 var6 = this;
            String var7 = var6.f1560;
            StringBuilder var3 = var2.append(var7);
            String var4 = var3.toString();
            C129.error(var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1577619547) {
                var10 = 756575162 ^ var10;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -942521864) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1459120492 ^ var10)) {
                int var10000 = 296257807 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1577619547
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (850567228 ^ var10)) {
                    var10000 = 1322724152 ^ var10;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public String getUsage() {
        int var5 = 71740749 ^ 42291439 ^ 2068846469;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -325103301) {
            var5 = 1497470643 ^ var5;
            C259 var1 = this;
            return var1.f1560;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 647226529) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1176088618 ^ var5)) {
                int var10000 = 82769626 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -325103301
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1510321823 ^ var5)) {
                    var10000 = 612419397 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public String getDescription() {
        int var5 = 1172213827 ^ 800285540 ^ 2068846469;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1980816112) {
            var5 = 1199265540 ^ var5;
            C259 var1 = this;
            return var1.f1559;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1305109198) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1510406604 ^ var5)) {
                int var10000 = 1953720558 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1980816112
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1008813244 ^ var5)) {
                    var10000 = 933100639 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public String[] getOtherPrefixes() {
        int var5 = 571753198 ^ 1540180428 ^ 2068846469;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 340321592) {
            var5 = 406088963 ^ var5;
            C259 var1 = this;
            return var1.f1561;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 340321592) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1087653652 ^ var5)) {
                int var10000 = 53069008 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -705983200
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1874562801 ^ var5)) {
                    var10000 = 528333132 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    static {
        f1565[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1565[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1565[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f1565[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f1565[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f1565[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f1565[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f1565[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1565[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1565[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1565[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f1565[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f1565[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f1565[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1565[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var6 = 1719529597 ^ 701558252 ^ Integer.parseInt("1974795112");
        int var3 = new Random(-4540420841283852176L).nextInt();
        f1562 = -1194444014 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -791726135) {
            var6 = 261237391 ^ var6;
            byte var0 = (byte)(898354295 ^ var6);
            sendSuccess = (boolean)var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1403100239) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (328444865 ^ var6)) {
                    int var10000 = 745272978 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -791726135
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1171362505 ^ var6)) {
                        var10000 = 1424741282 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static String wrmkmlidtd(byte[] par0, int par1) {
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
            byte[] var28 = f1564;
            int var31 = var9;
            byte[] var34 = f1564;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m1366() {
        return new byte[]{
            17,
            16,
            29,
            102,
            2,
            80,
            64,
            93,
            19,
            93,
            80,
            67,
            89,
            13,
            126,
            34,
            5,
            54,
            105,
            57,
            92,
            123,
            26,
            121,
            17,
            48,
            127,
            32,
            84,
            57,
            82,
            79,
            114,
            81,
            66,
            9,
            23,
            24,
            32,
            19,
            40,
            5,
            18,
            46,
            75,
            108,
            106,
            37,
            40,
            61,
            8,
            104,
            112,
            39,
            36,
            99,
            100,
            34,
            120,
            57,
            126,
            112
        };
    }

    private static byte[] m1367() {
        return new byte[]{-34, -41, 46, 22, 50, 22, 113, 22, 37, 1, 97, 9};
    }

    private static byte[] m1368() {
        return new byte[]{-34, -37, 37, 30, 55, 14, 117, 14, 42, 3};
    }

    private static byte[] m1369() {
        return new byte[]{-34, -41, 45, 4, 58, 18, 117, 13, 36, 3, 97, 30, 105, 0, 70, 51};
    }

    private static int m1370(int par0, int par1) {
        return par0 ^ par1;
    }
}
