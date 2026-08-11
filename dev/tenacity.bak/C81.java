package dev.tenacity;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C81 extends C259 {
    private static int f442;
    private transient int f443;
    private static String f444 = ByteBuffer.wrap(m309()).asCharBuffer().toString();
    private static String[] f445 = new String[15];

    public C81() {
        super("clearbinds", "Clears all of your keybinds", ".clearbinds", new String[var5]);
        int var9 = 942464994 ^ 95826394;
        
        String var2 = "clearbinds";
        String var3 = "Clears all of your keybinds";
        String var4 = ".clearbinds";
        byte var5 = 0;
        String[] var6 = new String[var5];
        
        var9 = 2092529630 ^ var9;
        var9 = 965350618 ^ 988114290 ^ Integer.parseInt("1112334414");
        this.f443 = 1768832804 ^ f442;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                case 238336782:
                    var9 ^= 1199225858;
                case 819032915:
                    var9 = 377104163 ^ var9;
                    return;
                case 243741729:
                    break;
                case 713365638:
                default:
                    throw new RuntimeException();
            }
        }
    }

    @Override
    public void execute(String[] par0) {
        int var39;
        label170: {
            label180: {
                var39 = 1334369005 ^ 169092696 ^ 1707015675;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 17828465) {
                    var39 ^= 423402305;
                    byte var2 = (byte)(958306831 ^ var39);
                    int var4 = var2;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -923479943) {
                        var39 = 1268994142 ^ var39;
                        C361 var8 = C361.INSTANCE;
                        C344 var9 = var8.getModuleCollection();
                        List var10 = var9.getModules();
                        Iterator var11 = var10.iterator();
                        Iterator var5 = var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1779543413) {
                            break label180;
                        }

                        var39 = 1879154422 ^ var39;

                        while (true) {
                            Iterator var12 = var5;
                            byte var13 = var12.hasNext();
                            if (var13 == (45896871 ^ var39)) {
                                var39 ^= 490694352;
                                C81 var22 = this;
                                StringBuilder var23 = new StringBuilder();
                                String var28 = cybajnbmju(m307(), var39);
                                StringBuilder var24 = var23.append(var28);
                                int var29 = var4;
                                StringBuilder var25 = var24.append(var29);
                                String var30 = cybajnbmju(m308(), var39);
                                StringBuilder var26 = var25.append(var30);
                                String var27 = var26.toString();
                                var22.sendChatWithPrefix(var27);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -65432648) {
                                    var39 = 94989669 ^ var39;
                                    return;
                                }
                                break;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 367174968) {
                                break;
                            }

                            var39 = 258083714 ^ var39;
                            Iterator var14 = var5;
                            Object var15 = var14.next();
                            C73 var16 = (C73)var15;
                            C73 var6 = var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1861417256) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1861417256) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (619056261 ^ var39));

                                int var45 = 2114427376 ^ var39;
                                throw new IOException("double");
                            }

                            var39 = 1035946146 ^ var39;
                            C73 var17 = var6;
                            C371 var18 = var17.getKeybind();
                            C371 var7 = var18;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -2096579527) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -2096579527) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (1393855993 ^ var39));

                                int var44 = 1522522806 ^ var39;
                                throw new RuntimeException("double");
                            }

                            var39 = 42791349 ^ var39;
                            C371 var19 = var7;
                            int var20 = var19.getCode();
                            if (var20 != (854451762 ^ var39)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1754320495) {
                                    break;
                                }

                                var39 = 178801844 ^ var39;
                                C371 var21 = var7;
                                byte var3 = (byte)(944089734 ^ var39);
                                var21.setCode(var3);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1037216719) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1037216719) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (1721192194 ^ var39));

                                    int var10000 = 814932500 ^ var39;
                                    throw new IllegalAccessException("double");
                                }

                                var39 = 28097151 ^ var39;
                                var4 += 971575544 ^ var39;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -817330231) {
                                    break label170;
                                }

                                var39 = 705302771 ^ var39;
                            } else {
                                var39 = 554624568 ^ var39;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1625817008) {
                                break label180;
                            }

                            var39 = m310(var39, 383799786);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var39) != 78846401) {
                                    throw null;
                                }

                                throw new IllegalAccessException();
                            } catch (IllegalAccessException var34) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var39)) {
                                    case -1758439358:
                                        var39 = 107171202 ^ var39;
                                        break;
                                    case 672829184:
                                        var39 = m310(var39, 1367742314);
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1540737966) {
                                    break label170;
                                }

                                var39 = m310(var39, 1446580781);
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 367174968) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1583559064 ^ var39)) {
                        int var46 = 1777461487 ^ var39;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -65432648
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1216104045 ^ var39)) {
                            var46 = 563042097 ^ var39;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1754320495
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1550063299 ^ var39)) {
                                var46 = 1160760468 ^ var39;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 17828465
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (391865992 ^ var39)) {
                                    var46 = 22869721 ^ var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -783091568
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2008631913 ^ var39)) {
                                        var46 = 1718668495 ^ var39;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -923479943
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (48062819 ^ var39)) {
                                            var46 = 925089095 ^ var39;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1779543413) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (324925674 ^ var39)) {
                    int var52 = 1607360498 ^ var39;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1625817008
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1122728112 ^ var39)) {
                        var52 = 879020660 ^ var39;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -817330231) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (410983630 ^ var39)) {
                int var42 = 2041634439 ^ var39;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1540737966
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1647103067 ^ var39)) {
                    var42 = 718183463 ^ var39;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    static {
        f445[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f445[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f445[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f445[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f445[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f445[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f445[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f445[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f445[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f445[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f445[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f445[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f445[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f445[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f445[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(-6054091497259682205L).nextInt();
        f442 = 1560155826 ^ var3;
    }

    public static String cybajnbmju(byte[] par0, int par1) {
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
        String var29 = f444;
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

    private static byte[] m307() {
        return new byte[]{0, 0, 0, 15, 0, 0, 0, 0};
    }

    private static byte[] m308() {
        return new byte[]{0, 0, 0, 18, 0, 0, 0, 15};
    }

    private static byte[] m309() {
        return new byte[]{
            53,
            112,
            56,
            95,
            57,
            95,
            56,
            87,
            49,
            70,
            50,
            24,
            54,
            90,
            49,
            84,
            51,
            84,
            53,
            83,
            56,
            68,
            57,
            84,
            56,
            87,
            49,
            20,
            50,
            24,
            53,
            18,
            56,
            91,
            57,
            94,
            56,
            87,
            49,
            64,
            50,
            84,
            54,
            92,
            49,
            75,
            51,
            17,
            53,
            83,
            56,
            80,
            57,
            87,
            56,
            86,
            49,
            86,
            50,
            76,
            54,
            92,
            49,
            92,
            51,
            31
        };
    }

    private static int m310(int par0, int par1) {
        return par1 ^ par0;
    }
}
