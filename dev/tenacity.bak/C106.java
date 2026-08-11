package dev.tenacity;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

abstract class C106 implements C278 {
    private static int f632;
    private transient int f633;
    private static String[] f634 = new String[19];

    protected C106() {
        super();
        int var4 = 1117764344 ^ 76332834;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 130325829:
                    var4 = 87569617 ^ var4;
                case 197083397:
                    var4 = 998423607 ^ 1468173851 ^ Integer.parseInt("791348007");
                    this.f633 = 1644583411 ^ f632;
                    var4 = 1421142944 ^ var4;
                    var4 = 281481999 ^ var4;
                    return;
                case 425754186:
                    break;
                case 1807601037:
                default:
                    throw new RuntimeException();
            }
        }
    }

    static {
        f634[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f634[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f634[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f634[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f634[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f634[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f634[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f634[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f634[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f634[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f634[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f634[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f634[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f634[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f634[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f634[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f634[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f634[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f634[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(3516084979012573854L).nextInt();
        f632 = -1482429532 ^ var3;
    }

    static final class AndStringMatcher extends C106 {
        private final C278[] f1296;
        private static int f1297;
        private transient int f1298;
        private static String f1299 = ByteBuffer.wrap(m1087()).asCharBuffer().toString();
        private static String[] f1300 = new String[15];

        AndStringMatcher(C278... par0) {
        super();
            int var9 = 1663937456 ^ 1062785935;
            
            
            var9 = 1710188890 ^ var9;
            var9 = 1159263844 ^ 1930859918 ^ Integer.parseInt("261386895");
            this.f1298 = 1653293266 ^ f1297;
            var9 = 758624060 ^ var9;
            var9 = 1320541264 ^ var9;
            C106.AndStringMatcher var4 = this;
            C278[] var3 = par0;
            Object var5 = var3.clone();
            C278[] var6 = (C278[])var5;
            var4.f1296 = var6;
            var9 = 784694652 ^ var9;
        }

        @Override
        public int isMatch(char[] par0, int par1, int par2, int par3) {
            int var44;
            label205: {
                var44 = 419476797 ^ 2016231782 ^ 40741697;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 436402387) {
                    var44 = 839054023 ^ var44;
                    byte var5 = (byte)(1363324381 ^ var44);
                    int var10 = var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -1978306838) {
                        break label205;
                    }

                    var44 = 161786362 ^ var44;
                    int var17 = par1;
                    int var11 = var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -953147078) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 1812540745) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (940223952 ^ var44)) {
                                int var65 = 1777404906 ^ var44;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -953147078
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1939475800 ^ var44)) {
                                    var65 = 1290047772 ^ var44;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    var44 = 433013401 ^ var44;
                    C106.AndStringMatcher var18 = this;
                    C278[] var19 = var18.f1296;
                    C278[] var12 = var19;
                    C278[] var20 = var12;
                    int var21 = var20.length;
                    int var13 = var21;
                    byte var22 = (byte)(1093224126 ^ var44);
                    int var14 = var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 155858418) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 155858418) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (337629463 ^ var44));

                        int var64 = 757792364 ^ var44;
                        throw new IllegalAccessException("double");
                    }

                    var44 = 83983753 ^ var44;

                    while (true) {
                        int var23 = var14;
                        int var6 = var13;
                        if (var23 >= var6) {
                            var44 = m1088(var44, 1647287015);
                            return var10;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 557963706) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 557963706) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (1497437237 ^ var44));

                            int var63 = 1366607728 ^ var44;
                            throw new IllegalAccessException("double");
                        }

                        var44 = 1959973658 ^ var44;
                        C278[] var24 = var12;
                        int var36 = var14;
                        C278 var25 = var24[var36];
                        C278 var15 = var25;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -2015936151) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -2015936151) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (455656899 ^ var44));

                            int var62 = 314865146 ^ var44;
                            throw new IOException("double");
                        }

                        var44 = 676856848 ^ var44;
                        C278 var26 = var15;
                        if (var26 != null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -988323352) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -988323352) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (780298737 ^ var44));

                                int var10000 = 1560065513 ^ var44;
                                throw new IllegalAccessException("double");
                            }

                            var44 = 1599671139 ^ var44;
                            C278 var27 = var15;
                            char[] var37 = par0;
                            int var7 = var11;
                            int var8 = par2;
                            int var9 = par3;
                            int var28 = var27.isMatch(var37, var7, var8, var9);
                            int var16 = var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 1071594226) {
                                break;
                            }

                            var44 ^= 411579330;
                            int var29 = var16;
                            if (var29 == (1601426588 ^ var44)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -73489182) {
                                    var44 = 1856452823 ^ var44;
                                    return (byte)(836037707 ^ var44);
                                }
                                break;
                            }

                            var44 = m1088(var44, 853468138);
                            int var31 = var10;
                            int var38 = var16;
                            int var32 = var31 + var38;
                            var10 = var32;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 1835645875) {
                                break label205;
                            }

                            var44 = 1458348574 ^ var44;
                            int var33 = var11;
                            int var39 = var16;
                            int var34 = var33 + var39;
                            var11 = var34;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -636703935) {
                                break;
                            }

                            var44 ^= 568090651;
                        } else {
                            var44 = 37689678 ^ var44;
                        }

                        var14 += 446559602 ^ var44;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -722490472) {
                            break;
                        }

                        var44 = m1088(var44, 924635354);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var44) != 136975734) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var43) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var44)) {
                                case -666180198:
                                    var44 = m1088(var44, 2061483599);
                                    break;
                                case 1812540745:
                                    var44 = m1088(var44, 207079253);
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 246880225) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 246880225) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (2123722120 ^ var44)) {
                                        int var54 = 206187104 ^ var44;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -1901632935
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1535598400 ^ var44)) {
                                            var54 = 1025874662 ^ var44;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            var44 = 1711200715 ^ var44;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -722490472) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1706507624 ^ var44)) {
                        int var56 = 1982078118 ^ var44;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1071594226
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (2116053880 ^ var44)) {
                            var56 = 590679596 ^ var44;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -636703935
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1932137243 ^ var44)) {
                                var56 = 1084359493 ^ var44;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 436402387
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (155245826 ^ var44)) {
                                    var56 = 377691226 ^ var44;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -73489182
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (270840920 ^ var44)) {
                                        var56 = 599108365 ^ var44;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -666180198
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1552625512 ^ var44)) {
                                            var56 = 1917806625 ^ var44;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 1835645875) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1428150824 ^ var44)) {
                    int var67 = 431403732 ^ var44;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -1978306838
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (2093974895 ^ var44)) {
                        var67 = 1266902419 ^ var44;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        @Override
        public int isMatch(CharSequence par0, int par1, int par2, int par3) {
            int var45;
            label207: {
                label218: {
                    var45 = 1897457665 ^ 1588696433 ^ 40741697;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1848029577) {
                        var45 ^= 1326472002;
                        byte var5 = (byte)(1658097011 ^ var45);
                        int var10 = var5;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 379874203) {
                            var45 = 449138821 ^ var45;
                            int var17 = par1;
                            int var11 = var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1064374349) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1064374349) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (332808803 ^ var45));

                                int var65 = 1584566560 ^ var45;
                                throw new IOException("double");
                            }

                            var45 = 899644004 ^ var45;
                            C106.AndStringMatcher var18 = this;
                            C278[] var19 = var18.f1296;
                            C278[] var12 = var19;
                            C278[] var20 = var12;
                            int var21 = var20.length;
                            int var13 = var21;
                            byte var22 = (byte)(1301194642 ^ var45);
                            int var14 = var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1819622546) {
                                var45 ^= 230773427;

                                label204:
                                while (true) {
                                    int var23 = var14;
                                    int var6 = var13;
                                    if (var23 >= var6) {
                                        var45 = m1088(var45, 770282275);
                                        return var10;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 41920778) {
                                        break label218;
                                    }

                                    var45 = 167009256 ^ var45;
                                    C278[] var25 = var12;
                                    int var36 = var14;
                                    C278 var26 = var25[var36];
                                    C278 var15 = var26;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1306359370) {
                                        break label207;
                                    }

                                    var45 ^= 249660071;
                                    C278 var27 = var15;
                                    if (var27 != null) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 986801010) {
                                            break label207;
                                        }

                                        var45 = 1713322767 ^ var45;
                                        C278 var28 = var15;
                                        CharSequence var37 = par0;
                                        int var7 = var11;
                                        int var8 = par2;
                                        int var9 = par3;
                                        int var29 = var28.isMatch(var37, var7, var8, var9);
                                        int var16 = var29;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 170441481) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 170441481) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1592134809 ^ var45));

                                            int var52 = 1974992321 ^ var45;
                                            throw new RuntimeException("double");
                                        }

                                        var45 = 1272810415 ^ var45;
                                        int var30 = var16;
                                        if (var30 == (1788386510 ^ var45)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1422190195) {
                                                var45 = 397175322 ^ var45;
                                                return (byte)(2100623060 ^ var45);
                                            }
                                            break;
                                        }

                                        var45 = m1088(var45, 854379198);
                                        int var31 = var10;
                                        int var38 = var16;
                                        int var32 = var31 + var38;
                                        var10 = var32;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1012747390) {
                                            break label218;
                                        }

                                        var45 = 1302197337 ^ var45;
                                        int var33 = var11;
                                        int var39 = var16;
                                        int var34 = var33 + var39;
                                        var11 = var34;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1353903800) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1353903800) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1570161320 ^ var45));

                                            int var10000 = 2045165310 ^ var45;
                                            throw new IOException("double");
                                        }

                                        var45 = 1668408818 ^ var45;
                                    } else {
                                        var45 = m1088(var45, 834825141);
                                    }

                                    var14 += 1989691354 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1262338341) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1039852758) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1841603401 ^ var45)) {
                                                int var59 = 113097745 ^ var45;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1262338341
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1078129144 ^ var45)
                                                    )
                                                 {
                                                    var59 = 181469764 ^ var45;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    var45 = 785966270 ^ var45;

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 184378579) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var43) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                                            case -1250173693:
                                                var45 = 1618281859 ^ var45;
                                                break;
                                            case -1039852758:
                                                var45 = 1318772038 ^ var45;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1227624168) {
                                            break;
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                                case 205996729:
                                                    var45 ^= 1452641026;
                                                    continue label204;
                                                case 225656764:
                                                default:
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1832071187) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (447021142 ^ var45)
                                                    );

                                                    int var53 = 873485798 ^ var45;
                                                    throw new IllegalAccessException("double");
                                                case 368265715:
                                                    break;
                                                case 1492674733:
                                                    continue label204;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 379874203) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1706980179 ^ var45)) {
                            int var54 = 1777779376 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1848029577
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1987461091 ^ var45)) {
                                var54 = 1274798370 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1227624168
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (294955306 ^ var45)) {
                                    var54 = 717127371 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1819622546
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (466975592 ^ var45)) {
                                        var54 = 526941502 ^ var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1422190195
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (724482741 ^ var45)) {
                                            var54 = 1887453930 ^ var45;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 41920778) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (646885399 ^ var45)) {
                        int var63 = 1169653202 ^ var45;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1012747390
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1737871969 ^ var45)) {
                            var63 = 74031357 ^ var45;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1306359370) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1284441633 ^ var45)) {
                    int var61 = 327119084 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 986801010
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1877568183 ^ var45)) {
                        var61 = 716597891 ^ var45;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        @Override
        public int size() {
            int var29;
            label159: {
                label168: {
                    var29 = 1305763016 ^ 171568401 ^ 40741697;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 738251970) {
                        var29 ^= 985577703;
                        byte var1 = (byte)(2134811263 ^ var29);
                        int var3 = var1;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -101379077) {
                            var29 = 1841243298 ^ var29;
                            C106.AndStringMatcher var8 = this;
                            C278[] var9 = var8.f1296;
                            C278[] var4 = var9;
                            C278[] var10 = var4;
                            int var11 = var10.length;
                            int var5 = var11;
                            byte var12 = (byte)(310478557 ^ var29);
                            int var6 = var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1811138840) {
                                break label168;
                            }

                            var29 = 295290680 ^ var29;

                            while (true) {
                                int var13 = var6;
                                int var2 = var5;
                                if (var13 >= var2) {
                                    var29 = 1099427449 ^ var29;
                                    return var3;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 415371048) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 415371048) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1089936096 ^ var29));

                                    int var40 = 1190590781 ^ var29;
                                    throw new IllegalAccessException("double");
                                }

                                var29 = 1583106562 ^ var29;
                                C278[] var15 = var4;
                                int var20 = var6;
                                C278 var16 = var15[var20];
                                C278 var7 = var16;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -366977222) {
                                    break;
                                }

                                var29 = 279913579 ^ var29;
                                C278 var17 = var7;
                                if (var17 != null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1868135522) {
                                        break label159;
                                    }

                                    var29 = 142202911 ^ var29;
                                    int var18 = var3;
                                    C278 var21 = var7;
                                    int var22 = var21.size();
                                    int var19 = var18 + var22;
                                    var3 = var19;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 748141722) {
                                        break label168;
                                    }

                                    var29 = 277861759 ^ var29;
                                } else {
                                    var29 = m1088(var29, 418778464);
                                }

                                var6 += 1427972845 ^ var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1461119134) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1461119134) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1919874749 ^ var29));

                                    int var34 = 1332224508 ^ var29;
                                    throw new IllegalAccessException("double");
                                }

                                label131:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                                        case 82323124:
                                            var29 ^= 241457126;
                                            break label131;
                                        case 238570992:
                                        default:
                                            break label159;
                                        case 333758740:
                                            break label131;
                                        case 1772025971:
                                    }
                                }

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var29) != 20646330) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var26) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var29)) {
                                        case -607410094:
                                            var29 = 1105532292 ^ var29;
                                            break;
                                        case 1734885803:
                                            var29 = m1088(var29, 1987143867);
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -723319696) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -723319696) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1944537467 ^ var29));

                                        int var33 = 693123084 ^ var29;
                                        throw new IllegalAccessException("double");
                                    }

                                    var29 = 428089707 ^ var29;
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 352156898) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1205794073 ^ var29)) {
                            int var35 = 1372555652 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -366977222
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (420028786 ^ var29)) {
                                var35 = 1899850318 ^ var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 738251970
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (356525737 ^ var29)) {
                                    var35 = 1574435082 ^ var29;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -101379077
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (290135413 ^ var29)) {
                                        var35 = 1471311020 ^ var29;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1734885803
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (42124707 ^ var29)) {
                                            var35 = 123915433 ^ var29;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 748141722) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (579873438 ^ var29)) {
                        int var41 = 1023234425 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1811138840
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (293222394 ^ var29)) {
                            var41 = 1992841827 ^ var29;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -607410094) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1833189321 ^ var29)) {
                    int var10000 = 1709208504 ^ var29;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1868135522
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1028129484 ^ var29)) {
                        var10000 = 1856666932 ^ var29;
                        throw new IOException("double");
                    }
                }
            }
        }

        static {
            f1300[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
            f1300[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
            f1300[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
            f1300[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
            f1300[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
            f1300[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
            f1300[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
            f1300[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
            f1300[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
            f1300[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
            f1300[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
            f1300[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
            f1300[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
            f1300[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
            f1300[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
            int var3 = new Random(-543020179522599477L).nextInt();
            f1297 = 229524790 ^ var3;
        }

        public static String sjlwxaasim(byte[] par0, int par1) {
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
            String var29 = f1299;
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

        private static byte[] m1087() {
            return new byte[0];
        }

        private static int m1088(int par0, int par1) {
            return par1 ^ par0;
        }
    }

    static final class CharArrayMatcher extends C106 {
        private final char[] f693;
        private final String f694;
        private static int f695;
        private transient int f696;
        private static String f697 = ByteBuffer.wrap(m499()).asCharBuffer().toString();
        private static String[] f698 = new String[13];

        CharArrayMatcher(char... par0) {
        super();
            int var12 = 1135776480 ^ 451287760;
            
            

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                    case 219389577:
                        var12 = 689880168 ^ var12;
                    case 180538491:
                        var12 = 1471782239 ^ 1208683138 ^ Integer.parseInt("1878565765");
                        this.f696 = 781405343 ^ f695;
                        var12 = m500(var12, 1806736702);
                        var12 = 580783677 ^ var12;
                        C106.CharArrayMatcher var4 = this;
                        char[] var3 = par0;
                        String var6 = String.valueOf(var3);
                        var4.f694 = var6;
                        var12 = 1452541543 ^ var12;
                        C106.CharArrayMatcher var5 = this;
                        char[] var7 = par0;
                        Object var8 = var7.clone();
                        char[] var9 = (char[])var8;
                        var5.f693 = var9;
                        var12 = 386853177 ^ var12;
                        return;
                    case 630639529:
                    default:
                        throw new RuntimeException();
                    case 1103540103:
                }
            }
        }

        @Override
        public int isMatch(char[] par0, int par1, int par2, int par3) {
            int var30;
            label210: {
                label198: {
                    var30 = 255631658 ^ 1566439598 ^ 656216713;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1411229589) {
                        var30 ^= 1717824812;
                        C106.CharArrayMatcher var5 = this;
                        int var11 = var5.size();
                        int var8 = var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1728237304) {
                            break label198;
                        }

                        var30 ^= 403116074;
                        int var12 = par1;
                        int var6 = var8;
                        int var13 = var12 + var6;
                        int var23 = par3;
                        if (var13 > var23) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 1489350744) {
                                var30 = 223152391 ^ var30;
                                return (byte)(106282764 ^ var30);
                            }
                            break label210;
                        }

                        label184:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                                case 92269485:
                                    var30 ^= 1500025634;
                                case 361288256:
                                    break label184;
                                case 1348071311:
                                default:
                                    break label210;
                                case 2140985067:
                            }
                        }

                        int var15 = par1;
                        int var9 = var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1820251830) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1820251830) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (2026451377 ^ var30));

                            int var44 = 407711458 ^ var30;
                            throw new IOException("double");
                        }

                        var30 ^= 1009676574;
                        byte var16 = (byte)(1851675703 ^ var30);
                        int var10 = var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 1928503739) {
                            var30 ^= 465794899;

                            label177:
                            while (true) {
                                int var17 = var10;
                                int var24 = var8;
                                if (var17 >= var24) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                                            case 65011980:
                                                var30 = 1201197691 ^ var30;
                                                return var8;
                                            case 297149424:
                                                return var8;
                                            case 1315291056:
                                                break;
                                            case 1380554184:
                                            default:
                                                break label198;
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1394009309) {
                                    break;
                                }

                                var30 = 607033815 ^ var30;
                                C106.CharArrayMatcher var19 = this;
                                char[] var20 = var19.f693;
                                int var25 = var10;
                                char var21 = var20[var25];
                                char[] var26 = par0;
                                int var7 = var9;
                                char var27 = var26[var7];
                                if (var21 != var27) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1919036006) {
                                        var30 = 2036630825 ^ var30;
                                        return (byte)(685195162 ^ var30);
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1919036006) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (294013232 ^ var30));

                                    int var37 = 1678417283 ^ var30;
                                    throw new IOException("double");
                                }

                                var30 = 1837906414 ^ var30;
                                var10 += 1010795356 ^ var30;
                                var9 += 1010795356 ^ var30;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -503571735) {
                                    break;
                                }

                                var30 = m500(var30, 385043061);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var30) != 49082225) {
                                        throw null;
                                    }

                                    throw new IllegalAccessException();
                                } catch (IllegalAccessException var31) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var30)) {
                                        case -1983618023:
                                            var30 = m500(var30, 1252477923);
                                            break;
                                        case 1449544001:
                                            var30 = m500(var30, 1364397640);
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -587318525) {
                                        break label210;
                                    }

                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                                            case 260434389:
                                                var30 ^= 235070468;
                                                continue label177;
                                            case 1208274482:
                                                break;
                                            case 1519222858:
                                                continue label177;
                                            case 1746534976:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 1186594001) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (881551195 ^ var30)
                                                );

                                                int var10000 = 361535467 ^ var30;
                                                throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1411229589) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (687567163 ^ var30)) {
                            int var38 = 1592961362 ^ var30;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -503571735
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1566747982 ^ var30)) {
                                var38 = 1112119507 ^ var30;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1394009309
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (260719510 ^ var30)) {
                                    var38 = 1456487242 ^ var30;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 1928503739
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (973853802 ^ var30)) {
                                        var38 = 761388331 ^ var30;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 850262112
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1023628821 ^ var30)) {
                                            var38 = 1699248501 ^ var30;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1983618023
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (331490455 ^ var30)) {
                                                var38 = 1057919072 ^ var30;
                                                throw new IllegalAccessException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1728237304) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (421063363 ^ var30));

                int var47 = 1406731771 ^ var30;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 1489350744) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (910214017 ^ var30)) {
                    int var45 = 796504361 ^ var30;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -587318525
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1113845222 ^ var30)) {
                        var45 = 835257148 ^ var30;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        @Override
        public int isMatch(CharSequence par0, int par1, int par2, int par3) {
            int var33;
            label154: {
                label153: {
                    var33 = 479192162 ^ 2076257465 ^ 656216713;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 43963026) {
                        var33 = 1938301390 ^ var33;
                        C106.CharArrayMatcher var5 = this;
                        int var11 = var5.size();
                        int var8 = var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1629496095) {
                            break label153;
                        }

                        var33 = 1730813719 ^ var33;
                        int var12 = par1;
                        int var6 = var8;
                        int var13 = var12 + var6;
                        int var23 = par3;
                        if (var13 > var23) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1483791270) {
                                var33 = 989579855 ^ var33;
                                return (byte)(1846161092 ^ var33);
                            }
                            break label154;
                        }

                        var33 ^= 44166202;
                        int var14 = par1;
                        int var9 = var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1300216438) {
                            break label154;
                        }

                        var33 = 868212147 ^ var33;
                        byte var15 = (byte)(1710216450 ^ var33);
                        int var10 = var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 796829715) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 796829715) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (2005741417 ^ var33));

                            int var43 = 1691985770 ^ var33;
                            throw new IOException("double");
                        }

                        var33 = 334183067 ^ var33;

                        while (true) {
                            int var16 = var10;
                            int var24 = var8;
                            if (var16 >= var24) {
                                var33 = 438369691 ^ var33;
                                return var8;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1339589429) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1339589429) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1401052497 ^ var33));

                                int var42 = 18587494 ^ var33;
                                throw new RuntimeException("double");
                            }

                            var33 = 611619747 ^ var33;
                            C106.CharArrayMatcher var18 = this;
                            char[] var19 = var18.f693;
                            int var25 = var10;
                            char var20 = var19[var25];
                            CharSequence var26 = par0;
                            int var7 = var9;
                            char var27 = var26.charAt(var7);
                            if (var20 != var27) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1820073518) {
                                    var33 = 1717383690 ^ var33;
                                    return (byte)(875384368 ^ var33);
                                }
                                break label153;
                            }

                            var33 = 1756270478 ^ var33;
                            var10 += 987689909 ^ var33;
                            var9 += 987689909 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -688415327) {
                                break;
                            }

                            var33 = 1650798108 ^ var33;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var33) != 199992782) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var31) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var33)) {
                                    case -975246014:
                                        var33 = 158519715 ^ var33;
                                        break;
                                    case 179259986:
                                        var33 = 278717761 ^ var33;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1907859366) {
                                    break label153;
                                }

                                var33 = m500(var33, 667804562);
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -975246014) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (275235982 ^ var33)) {
                            int var10000 = 1546076246 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 43963026
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1894958948 ^ var33)) {
                                var10000 = 1389915299 ^ var33;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -688415327
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (579558548 ^ var33)) {
                                    var10000 = 1684473281 ^ var33;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1907859366) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (122512858 ^ var33)) {
                        int var47 = 1501253208 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 179259986
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (566306125 ^ var33)) {
                            var47 = 1846122877 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1629496095
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (630873262 ^ var33)) {
                                var47 = 1152444098 ^ var33;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1820073518
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (91925822 ^ var33)) {
                                    var47 = 208379652 ^ var33;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1629523987
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1322652251 ^ var33)) {
                                        var47 = 1047795263 ^ var33;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1884386851) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (349919057 ^ var33)) {
                    int var44 = 876035280 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1483791270
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (839702152 ^ var33)) {
                        var44 = 1463062009 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1300216438
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (701394783 ^ var33)) {
                            var44 = 609585541 ^ var33;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        }

        @Override
        public int size() {
            int var6 = 1119617067 ^ 793335001 ^ 656216713;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1463956442) {
                var6 = 1934988524 ^ var6;
                C106.CharArrayMatcher var1 = this;
                char[] var2 = var1.f693;
                return var2.length;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1463956442) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (198173118 ^ var6)) {
                    int var10000 = 1900115380 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -840002375
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (161983011 ^ var6)) {
                        var10000 = 1224167404 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }

        @Override
        public String toString() {
            int var15 = 233975519 ^ 1634626863 ^ 656216713;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1544195018) {
                var15 = 943986346 ^ var15;
                StringBuilder var1 = new StringBuilder();
                C106.CharArrayMatcher var7 = this;
                String var8 = var7.toString();
                StringBuilder var2 = var1.append(var8);
                String var9 = dubcdcqpwv(m497(), var15);
                StringBuilder var3 = var2.append(var9);
                C106.CharArrayMatcher var10 = this;
                String var11 = var10.f694;
                StringBuilder var4 = var3.append(var11);
                String var12 = dubcdcqpwv(m498(), var15);
                StringBuilder var5 = var4.append(var12);
                return var5.toString();
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1544195018) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1506836208 ^ var15)) {
                    int var10000 = 1066756055 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1641398629
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (2090902527 ^ var15)) {
                        var10000 = 1323921755 ^ var15;
                        throw new RuntimeException();
                    }
                }
            }
        }

        static {
            f698[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
            f698[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
            f698[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
            f698[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
            f698[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
            f698[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
            f698[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
            f698[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
            f698[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
            f698[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
            f698[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
            f698[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
            f698[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
            int var3 = new Random(3958218156973756888L).nextInt();
            f695 = -1196859196 ^ var3;
        }

        public static String dubcdcqpwv(byte[] par0, int par1) {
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
            String var29 = f697;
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

        private static byte[] m497() {
            return new byte[]{0, 0, 0, 2, 0, 0, 0, 0};
        }

        private static byte[] m498() {
            return new byte[]{0, 0, 0, 2, 0, 0, 0, 2};
        }

        private static byte[] m499() {
            return new byte[]{49, 98, 52, 16, 49, 27, 52, 111};
        }

        private static int m500(int par0, int par1) {
            return par1 ^ par0;
        }
    }

    static final class CharMatcher extends C106 {
        private final char f904;
        private static int f905;
        private transient int f906;
        private static String[] f907 = new String[15];

        CharMatcher(char par0) {
        super();
            int var7 = 851249266 ^ 1590082736;
            
            
            var7 = m752(var7, 1360394200);
            var7 = 116938359 ^ 103382397 ^ Integer.parseInt("1035954192");
            this.f906 = 1796086025 ^ f905;
            var7 = 48153425 ^ var7;
            var7 = 1019254416 ^ var7;
            C106.CharMatcher var4 = this;
            char var3 = par0;
            var4.f904 = var3;
            var7 = 1836391942 ^ var7;
        }

        @Override
        public int isMatch(char[] par0, int par1, int par2, int par3) {
            int var13 = 2073983063 ^ 1915673415 ^ 141439328;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 250909568) {
                var13 ^= 88663948;
                C106.CharMatcher var5 = this;
                char var8 = var5.f904;
                char[] var6 = par0;
                int var7 = par1;
                char var10 = var6[var7];
                if (var8 == var10) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 615755744) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1142046513) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1602143001 ^ var13)) {
                                int var25 = 1016272205 ^ var13;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 615755744
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (2000590877 ^ var13)) {
                                    var25 = 788629873 ^ var13;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    var13 = 499831686 ^ var13;
                    byte var27 = (byte)(425502331 ^ var13);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -890948656) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -890948656) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1532372457 ^ var13));

                        int var24 = 1993741595 ^ var13;
                        throw new IOException("double");
                    }

                    var13 = m752(var13, 1836036159);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var13) != 19042070) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var14) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                            case -1583828437:
                                var13 = 1122299715 ^ var13;
                                break;
                            case 889996627:
                                var13 = 1349939628 ^ var13;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1228945359) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1228945359) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (657509651 ^ var13));

                            int var23 = 674055009 ^ var13;
                            throw new IOException("double");
                        }

                        var13 = m752(var13, 508935904);
                        return var27;
                    }
                }

                label112:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                        case 72157706:
                            var13 ^= 2054588090;
                        case 190607069:
                            byte var9 = (byte)(2128671558 ^ var13);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -150496717) {
                                var13 = 1449309344 ^ var13;
                                return var9;
                            }
                            break label112;
                        case 199826211:
                            break;
                        case 831785067:
                        default:
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 889996627) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1055209764 ^ var13)) {
                                    int var10000 = 11258874 ^ var13;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1583828437
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (861783131 ^ var13)) {
                                        var10000 = 2062941645 ^ var13;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 250909568) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (284843549 ^ var13)) {
                    int var21 = 940154055 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -150496717
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1909769464 ^ var13)) {
                        var21 = 2140432578 ^ var13;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        @Override
        public int isMatch(CharSequence par0, int par1, int par2, int par3) {
            int var13;
            label106: {
                label116: {
                    var13 = 83468178 ^ 1420955472 ^ 141439328;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1054012142) {
                        var13 ^= 988674732;
                        C106.CharMatcher var5 = this;
                        char var8 = var5.f904;
                        CharSequence var6 = par0;
                        int var7 = par1;
                        char var10 = var6.charAt(var7);
                        if (var8 != var10) {
                            var13 = m752(var13, 1694540053);
                            byte var25 = (byte)(130611739 ^ var13);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1044893912) {
                                var13 = 365567476 ^ var13;
                                return var25;
                            }
                            break label116;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 373479539) {
                            break label106;
                        }

                        var13 = 1645603854 ^ var13;
                        byte var9 = (byte)(14530305 ^ var13);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 116242432) {
                            break label116;
                        }

                        var13 = m752(var13, 2137757455);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var13) != 124821931) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var14) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                                case -1998982838:
                                    var13 = m752(var13, 284860339);
                                    break;
                                case -38731653:
                                    var13 = 1045922197 ^ var13;
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 252513490) {
                            break label106;
                        }

                        label103:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                                case 262498555:
                                    var13 = 1407403637 ^ var13;
                                    return var9;
                                case 347339578:
                                    return var9;
                                case 748880546:
                                default:
                                    break label103;
                                case 2060388640:
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1054012142) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (2030706788 ^ var13));

                    int var10000 = 1708114974 ^ var13;
                    throw new IOException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 116242432) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1563686405 ^ var13)) {
                        int var21 = 1556895490 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -38731653
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1641818455 ^ var13)) {
                            var21 = 149483119 ^ var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1998982838
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (431732040 ^ var13)) {
                                var21 = 686617126 ^ var13;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1044893912
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (99467178 ^ var13)) {
                                    var21 = 1015761429 ^ var13;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 373479539) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (868908288 ^ var13)) {
                    int var19 = 638847440 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 252513490
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (589902241 ^ var13)) {
                        var19 = 1717261792 ^ var13;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        @Override
        public int size() {
            int var4 = 1928323952 ^ 3831600 ^ 141439328;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -706926333) {
                var4 = 850410884 ^ var4;
                return (byte)(1208719525 ^ var4);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -706926333) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (847268961 ^ var4)) {
                    int var10000 = 1441701395 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1079821602
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (18255639 ^ var4)) {
                        var10000 = 1947172350 ^ var4;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        @Override
        public String toString() {
            int var15 = 217890439 ^ 1310543558 ^ 141439328;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1417545994) {
                var15 = 926516178 ^ var15;
                StringBuilder var1 = new StringBuilder();
                C106.CharMatcher var7 = this;
                String var8 = var7.toString();
                StringBuilder var2 = var1.append(var8);
                String var9 = zushlawqbw(m750(), m749(), var15);
                StringBuilder var3 = var2.append(var9);
                C106.CharMatcher var10 = this;
                char var11 = var10.f904;
                StringBuilder var4 = var3.append(var11);
                String var12 = zushlawqbw(m751(), m749(), var15);
                StringBuilder var5 = var4.append(var12);
                return var5.toString();
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -307095653) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (2111194786 ^ var15)) {
                    int var10000 = 1441373879 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1417545994
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (2056430893 ^ var15)) {
                        var10000 = 1501194017 ^ var15;
                        throw new IOException();
                    }
                }
            }
        }

        static {
            f907[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
            f907[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
            f907[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
            f907[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
            f907[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
            f907[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
            f907[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
            f907[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
            f907[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
            f907[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
            f907[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
            f907[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
            f907[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
            f907[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
            f907[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
            int var3 = new Random(-9106958824765852944L).nextInt();
            f905 = -1296254876 ^ var3;
        }

        public static String zushlawqbw(byte[] par0, byte[] par1, int par2) {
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

        private static byte[] m749() {
            return new byte[]{
                89,
                100,
                21,
                47,
                87,
                55,
                109,
                55,
                42,
                32,
                63,
                110,
                5,
                82,
                15,
                32,
                27,
                30,
                91,
                17,
                78,
                77,
                93,
                8,
                66,
                113,
                87,
                77,
                118,
                125,
                35,
                31,
                16,
                77,
                122,
                127,
                78,
                85,
                11,
                49,
                103,
                61,
                50,
                25,
                34,
                79,
                19,
                94
            };
        }

        private static byte[] m750() {
            return new byte[]{-107, -86, 37, 77, 103, 41};
        }

        private static byte[] m751() {
            return new byte[]{-107, -86, 37, 49, 103, 83};
        }

        private static int m752(int par0, int par1) {
            return par1 ^ par0;
        }
    }

    static final class CharSetMatcher extends C106 {
        private final char[] f2030;
        private static int f2031;
        private transient int f2032;
        private static byte[] f2033 = m2079();
        private static String[] f2034 = new String[15];

        CharSetMatcher(char[] par0) {
        super();
            int var11 = 441381036 ^ 451708766;
            
            
            var11 = m2080(var11, 1757245212);
            var11 = 235207140 ^ 1834251395 ^ Integer.parseInt("189765001");
            this.f2032 = 771313397 ^ f2031;

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                    case 163326034:
                        var11 ^= 31456987;
                    case 1161615997:
                        var11 = 799311363 ^ var11;
                        C106.CharSetMatcher var4 = this;
                        char[] var3 = par0;
                        Object var7 = var3.clone();
                        char[] var8 = (char[])var7;
                        var4.f2030 = var8;
                        var11 = 2029557338 ^ var11;
                        C106.CharSetMatcher var5 = this;
                        char[] var6 = var5.f2030;
                        Arrays.sort(var6);
                        var11 = 327753565 ^ var11;
                        return;
                    case 507814657:
                    default:
                        throw new IOException();
                    case 1355591418:
                }
            }
        }

        @Override
        public int isMatch(char[] par0, int par1, int par2, int par3) {
            int var14 = 697751749 ^ 166988897 ^ 1941235270;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1632528622) {
                var14 = 1511305132 ^ var14;
                C106.CharSetMatcher var5 = this;
                char[] var8 = var5.f2030;
                char[] var6 = par0;
                int var7 = par1;
                char var11 = var6[var7];
                int var9 = Arrays.binarySearch(var8, var11);
                if (var9 < (163749198 ^ var14)) {
                    var14 = 169042428 ^ var14;
                    byte var27 = (byte)(64093362 ^ var14);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 512746896) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 512746896) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1747072148 ^ var14));

                        int var26 = 1894313825 ^ var14;
                        throw new IOException("double");
                    }

                    var14 = 1332249809 ^ var14;
                    return var27;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1309993584) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1309993584) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (2010547013 ^ var14)) {
                            int var24 = 337814646 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1707852570
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1724521451 ^ var14)) {
                                var24 = 1955729232 ^ var14;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                var14 = 1841877920 ^ var14;
                byte var10 = (byte)(1678397167 ^ var14);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 542275443) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 542275443) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (62480149 ^ var14));

                    int var23 = 1175959721 ^ var14;
                    throw new IOException("double");
                }

                var14 = 461988191 ^ var14;

                try {
                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var14) != 118379493) {
                        throw null;
                    }

                    throw new RuntimeException();
                } catch (RuntimeException var15) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var14)) {
                        case -407864917:
                            var14 = 520207859 ^ var14;
                            break;
                        case -65438325:
                            var14 = 477404535 ^ var14;
                            break;
                        default:
                            throw new IOException("Error in hash");
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 532518451) {
                    var14 = 793692837 ^ var14;
                    return var10;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 532518451) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1182734494 ^ var14)) {
                    int var10000 = 327780266 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1632528622
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1870476826 ^ var14)) {
                        var10000 = 1164457333 ^ var14;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        @Override
        public int isMatch(CharSequence par0, int par1, int par2, int par3) {
            int var16;
            label88: {
                var16 = 823571166 ^ 795400310 ^ 1941235270;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1851025267) {
                    var16 = 31664550 ^ var16;
                    C106.CharSetMatcher var5 = this;
                    char[] var8 = var5.f2030;
                    CharSequence var6 = par0;
                    int var7 = par1;
                    char var11 = var6.charAt(var7);
                    int var9 = Arrays.binarySearch(var8, var11);
                    if (var9 >= (1814668616 ^ var16)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1632447043) {
                            break label88;
                        }

                        var16 = 122492939 ^ var16;
                        byte var10 = (byte)(1801764162 ^ var16);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1529211419) {
                            var16 = 771859417 ^ var16;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var16) != 108244527) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var15) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var16)) {
                                    case -334364621:
                                        var16 = 1382982199 ^ var16;
                                        break;
                                    case 724104402:
                                        var16 = m2080(var16, 1787428011);
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 2137461129) {
                                var16 = m2080(var16, 1876567616);
                                return var10;
                            }
                            break label88;
                        }
                    } else {
                        var16 = 1480548179 ^ var16;
                        byte var27 = (byte)(873921051 ^ var16);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1598566183) {
                            var16 = 1948270186 ^ var16;
                            return var27;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1529211419) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (2014300699 ^ var16)) {
                        int var21 = 282689973 ^ var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1851025267
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (769898653 ^ var16)) {
                            var21 = 1048115613 ^ var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 28713866
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1352525888 ^ var16)) {
                                var21 = 2019353360 ^ var16;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 724104402
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (61433996 ^ var16)) {
                                    var21 = 620912845 ^ var16;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -334364621
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1997384156 ^ var16)) {
                                        var21 = 474008457 ^ var16;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1598566183
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (312580158 ^ var16)) {
                                            var21 = 122634056 ^ var16;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 2137461129) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (662531886 ^ var16)) {
                    int var10000 = 1644048501 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1632447043
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (451696747 ^ var16)) {
                        var10000 = 1516949238 ^ var16;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        @Override
        public int size() {
            int var4 = 645597222 ^ 2078318614 ^ 1941235270;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1903850417) {
                var4 = 591606339 ^ var4;
                return (byte)(225213492 ^ var4);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1801707944) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (620266659 ^ var4)) {
                    int var10000 = 1164460683 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1903850417
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (749403265 ^ var4)) {
                        var10000 = 417576107 ^ var4;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        @Override
        public String toString() {
            int var12 = 905605949 ^ 902273504 ^ 1941235270;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1672977189) {
                var12 = 1811619078 ^ var12;
                StringBuilder var1 = new StringBuilder();
                C106.CharSetMatcher var5 = this;
                String var6 = var5.toString();
                StringBuilder var2 = var1.append(var6);
                C106.CharSetMatcher var7 = this;
                char[] var8 = var7.f2030;
                String var9 = Arrays.toString(var8);
                StringBuilder var3 = var2.append(var9);
                return var3.toString();
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1672977189) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (434357144 ^ var12)) {
                    int var10000 = 1891754972 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1013936920
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1935668445 ^ var12)) {
                        var10000 = 1142305080 ^ var12;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        static {
            f2034[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
            f2034[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
            f2034[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
            f2034[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
            f2034[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
            f2034[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
            f2034[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
            f2034[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
            f2034[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
            f2034[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
            f2034[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
            f2034[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
            f2034[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
            f2034[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
            f2034[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
            int var3 = new Random(74592488521231388L).nextInt();
            f2031 = 403659967 ^ var3;
        }

        public static String ttqxpoajls(byte[] par0, int par1) {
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
                byte[] var28 = f2033;
                int var31 = var9;
                byte[] var34 = f2033;
                int var35 = var34.length;
                int var32 = var31 % var35;
                byte var29 = var28[var32];
                int var24 = var23 ^ var29;
                byte var25 = (byte)var24;
                var16[var19] = var25;
                var9++;
            }
        }

        private static byte[] m2079() {
            return new byte[]{
                23,
                19,
                86,
                101,
                88,
                43,
                46,
                103,
                96,
                120,
                13,
                4,
                88,
                64,
                18,
                7,
                84,
                5,
                87,
                98,
                1,
                1,
                63,
                127,
                35,
                71,
                113,
                20,
                107,
                15,
                127,
                25,
                4,
                18,
                105,
                123,
                56,
                124,
                122,
                98,
                98,
                20,
                70,
                110,
                42,
                83,
                13,
                62,
                122,
                70,
                63,
                108,
                99,
                82,
                125,
                78,
                127,
                113,
                100,
                70,
                95,
                8,
                23,
                72,
                123,
                15,
                30,
                76,
                110,
                23,
                50,
                93,
                30,
                76,
                39,
                40,
                89,
                102,
                73,
                15,
                40,
                1,
                8,
                67,
                43,
                7,
                124,
                94,
                112,
                119,
                80,
                37,
                78,
                38,
                126,
                75,
                34,
                61,
                28,
                50,
                118,
                95,
                22,
                18,
                97,
                2
            };
        }

        private static int m2080(int par0, int par1) {
            return par0 ^ par1;
        }
    }

    static final class NoneMatcher extends C106 {
        private static int f1801;
        private transient int f1802;
        private static byte[] f1803 = m1610();
        private static String[] f1804 = new String[18];

        NoneMatcher() {
        super();
            int var4 = 1141981480 ^ 1048101705;
            
            

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                    case 156965238:
                    default:
                        throw new IOException();
                    case 220993266:
                        var4 = 279298792 ^ var4;
                    case 519890773:
                        var4 = 308661685 ^ 1880545877 ^ Integer.parseInt("146757481");
                        this.f1802 = 1452665267 ^ f1801;
                        var4 = m1611(var4, 595279328);
                        var4 = 1866799376 ^ var4;
                        return;
                    case 749005081:
                }
            }
        }

        @Override
        public int isMatch(char[] par0, int par1, int par2, int par3) {
            int var8 = 512799953 ^ 1642685383 ^ 464095712;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 646117299) {
                var8 = 814083805 ^ var8;
                return (byte)(1414901803 ^ var8);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 646117299) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (249037117 ^ var8)) {
                    int var10000 = 727078806 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1565687462
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1132198872 ^ var8)) {
                        var10000 = 808483972 ^ var8;
                        throw new RuntimeException();
                    }
                }
            }
        }

        @Override
        public int isMatch(CharSequence par0, int par1, int par2, int par3) {
            int var8 = 154290224 ^ 1198897104 ^ 464095712;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1351372798) {
                var8 = 1360082932 ^ var8;
                return (byte)(83837428 ^ var8);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1351372798) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1718053780 ^ var8)) {
                    int var10000 = 1766888309 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 670699424
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1948304234 ^ var8)) {
                        var10000 = 89444929 ^ var8;
                        throw new IOException();
                    }
                }
            }
        }

        @Override
        public int size() {
            int var4 = 350919377 ^ 335400880 ^ 464095712;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -436804600) {
                var4 = 679025683 ^ var4;
                return (byte)(885506194 ^ var4);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1505885039) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1221750405 ^ var4)) {
                    int var10000 = 710292461 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -436804600
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (880515655 ^ var4)) {
                        var10000 = 319635018 ^ var4;
                        throw new RuntimeException();
                    }
                }
            }
        }

        static {
            f1804[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1804[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            int var3 = new Random(2891434283348357994L).nextInt();
            f1801 = -847420505 ^ var3;
        }

        public static String lsacukpnet(byte[] par0, int par1) {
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
                byte[] var28 = f1803;
                int var31 = var9;
                byte[] var34 = f1803;
                int var35 = var34.length;
                int var32 = var31 % var35;
                byte var29 = var28[var32];
                int var24 = var23 ^ var29;
                byte var25 = (byte)var24;
                var16[var19] = var25;
                var9++;
            }
        }

        private static byte[] m1610() {
            return new byte[]{74, 87, 126, 44, 8, 123, 44, 65, 12, 125, 80, 42};
        }

        private static int m1611(int par0, int par1) {
            return par1 ^ par0;
        }
    }

    static final class TrimMatcher extends C106 {
        private static final int f1513 = 32;
        private static int f1514;
        private transient int f1515;
        private static String f1516 = ByteBuffer.wrap(m1296()).asCharBuffer().toString();
        private static String[] f1517 = new String[15];

        TrimMatcher() {
        super();
            int var4 = 292186297 ^ 1035280423;
            
            

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                    case 116437101:
                        var4 = 1667347509 ^ var4;
                    case 1197085530:
                        var4 = 924283287 ^ 2050622880 ^ Integer.parseInt("43223196");
                        this.f1515 = 739660019 ^ f1514;
                        var4 = 2002549488 ^ var4;
                        var4 = 1177985161 ^ var4;
                        return;
                    case 471857394:
                    default:
                        throw new IOException();
                    case 639368914:
                }
            }
        }

        @Override
        public int isMatch(char[] par0, int par1, int par2, int par3) {
            int var12 = 938365973 ^ 1317125863 ^ 885085376;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1836446098) {
                var12 ^= 2020103710;
                char[] var5 = par0;
                int var6 = par1;
                char var7 = var5[var6];
                byte var9 = (byte)(902227980 ^ var12);
                if (var7 > var9) {
                    var12 = m1297(var12, 1716942746);
                    byte var23 = (byte)(1401986998 ^ var12);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1669005902) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1669005902) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1920750947 ^ var12)) {
                                int var21 = 1212436766 ^ var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -2081998013
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (409244942 ^ var12)) {
                                    var21 = 939117298 ^ var12;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    var12 = 625301053 ^ var12;
                    return var23;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1372110495) {
                    var12 ^= 925912275;
                    byte var8 = (byte)(49718526 ^ var12);
                    label84:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 397748216) {
                        label95:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                                case 46610521:
                                    var12 ^= 1114582216;
                                case 367924155:
                                    break label95;
                                case 1206562928:
                                default:
                                    break label84;
                                case 1664304514:
                            }
                        }

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 220804979) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var13) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                                case -2081998013:
                                    var12 ^= 840344558;
                                    break;
                                case 80495034:
                                    var12 = m1297(var12, 49532081);
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 324150322) {
                            var12 = 884968717 ^ var12;
                            return var8;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 324150322) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (838576748 ^ var12)) {
                    int var10000 = 1099358663 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1372110495
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (162980689 ^ var12)) {
                        var10000 = 2014694222 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1230091173
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1135667874 ^ var12)) {
                            var10000 = 1044444683 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 397748216
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1887987818 ^ var12)) {
                                var10000 = 2066244922 ^ var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1836446098
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (860803760 ^ var12)) {
                                    var10000 = 1356324386 ^ var12;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }

        @Override
        public int isMatch(CharSequence par0, int par1, int par2, int par3) {
            int var12 = 903398275 ^ 1746758384 ^ 885085376;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1210576283) {
                var12 ^= 1430180692;
                CharSequence var5 = par0;
                int var6 = par1;
                char var7 = var5.charAt(var6);
                byte var9 = (byte)(1010446023 ^ var12);
                if (var7 > var9) {
                    label108:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                            case 78677733:
                                var12 ^= 955105489;
                            case 1132420628:
                                byte var25 = (byte)(81260086 ^ var12);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 650080688) {
                                    var12 = 1506192494 ^ var12;
                                    return var25;
                                }
                                break label108;
                            case 1493610215:
                                break;
                            case 2141850771:
                            default:
                                break label108;
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 650080688) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (256328580 ^ var12));

                    int var24 = 1509147071 ^ var12;
                    throw new IllegalAccessException("double");
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -506366151) {
                    var12 ^= 570297319;
                    byte var8 = (byte)(499393793 ^ var12);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -299816960) {
                        var12 = 371605463 ^ var12;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 117841890) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var13) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                                case 1480940208:
                                    var12 = m1297(var12, 886540794);
                                    break;
                                case 1594939064:
                                    var12 = 876427387 ^ var12;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -17230495) {
                            label97:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                                    case 197160178:
                                        var12 = 1657692404 ^ var12;
                                        return var8;
                                    case 1058318199:
                                        break;
                                    case 1226397079:
                                    default:
                                        break label97;
                                    case 2018670531:
                                        return var8;
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -17230495) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1947912813 ^ var12));

                        int var23 = 1721870849 ^ var12;
                        throw new IllegalAccessException("double");
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -299816960) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2091851108 ^ var12)) {
                    int var10000 = 1985863922 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1210576283
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2096569058 ^ var12)) {
                        var10000 = 1326382938 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1480940208
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1538166364 ^ var12)) {
                            var10000 = 1625538056 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -506366151
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (239636900 ^ var12)) {
                                var10000 = 751940394 ^ var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -393604414
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (582646227 ^ var12)) {
                                    var10000 = 717895339 ^ var12;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1594939064
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (693940105 ^ var12)) {
                                        var10000 = 859552705 ^ var12;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        @Override
        public int size() {
            int var4 = 559348085 ^ 1016402576 ^ 885085376;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1209399593) {
                var4 = 1611479274 ^ var4;
                return (byte)(1225754574 ^ var4);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1209399593) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1104760159 ^ var4)) {
                    int var10000 = 700038618 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1216102010
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (2065249938 ^ var4)) {
                        var10000 = 871725322 ^ var4;
                        throw new IOException();
                    }
                }
            }
        }

        static {
            f1517[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
            f1517[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
            f1517[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
            f1517[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
            f1517[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
            f1517[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
            f1517[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
            f1517[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
            f1517[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
            f1517[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
            f1517[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
            f1517[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
            f1517[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
            f1517[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
            f1517[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
            int var3 = new Random(-5674833440913327389L).nextInt();
            f1514 = -475447581 ^ var3;
        }

        public static String jvwgtfvczb(byte[] par0, int par1) {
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
            String var29 = f1516;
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

        private static byte[] m1296() {
            return new byte[0];
        }

        private static int m1297(int par0, int par1) {
            return par1 ^ par0;
        }
    }
}
