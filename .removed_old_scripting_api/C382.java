package dev.tenacity;

import dev.tenacity.module.impl.display.Statistics;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C382 {
    private static int f2377;
    private transient int f2378;
    private static String f2379 = ByteBuffer.wrap(m2413()).asCharBuffer().toString();
    private static String[] f2380 = new String[15];

    public C382() {
        int var4 = 1423192814 ^ 629775970;
        C382 var1 = this;
        var1./* $VF: Unable to resugar constructor */<init>();

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 195366674:
                    var4 = 610649653 ^ var4;
                case 1274445308:
                    var4 = 764536709 ^ 1145075180 ^ Integer.parseInt("1021966544");
                    this.f2378 = 1863439531 ^ f2377;
                    var4 = 1220804274 ^ var4;
                    return;
                case 1343107736:
                default:
                    throw new RuntimeException();
                case 2103464365:
            }
        }
    }

    public int getKills() {
        int var4 = 976885560 ^ 1136343765 ^ 301052636;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1132788107) {
            var4 = 1454509059 ^ var4;
            return Statistics.killCount;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1132788107) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1387162886 ^ var4)) {
                int var10000 = 1633391583 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -166422127
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (557717026 ^ var4)) {
                    var10000 = 645632312 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public int getDeaths() {
        int var4 = 1738452561 ^ 1009095936 ^ 301052636;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1381256298) {
            var4 = 170479156 ^ var4;
            return Statistics.deathCount;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1381256298) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1467098796 ^ var4)) {
                int var10000 = 1402267322 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 52313546
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1742508922 ^ var4)) {
                    var10000 = 1126111570 ^ var4;
                    throw new RuntimeException();
                }
            }
        }
    }

    public double getKD() {
        int var20 = 75038042 ^ 605947419 ^ 301052636;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1933947671) {
            var20 = 362137167 ^ var20;
            C382 var1 = this;
            int var3 = var1.getDeaths();
            double var12;
            if (var3 == (604147666 ^ var20)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 538214033) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 538214033) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (2103725846 ^ var20));

                    int var32 = 1392211651 ^ var20;
                    throw new RuntimeException("double");
                }

                var20 = 927912580 ^ var20;
                C382 var4 = this;
                int var5 = var4.getKills();
                var12 = var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1704793424) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1704793424) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (881602637 ^ var20));

                    int var31 = 662766741 ^ var20;
                    throw new IllegalAccessException("double");
                }

                var20 = m2414(var20, 775015175);

                try {
                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 119762497) {
                        throw null;
                    }

                    throw new IOException();
                } catch (IOException var21) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                        case -336809335:
                            var20 = 1759449591 ^ var20;
                            break;
                        case 559411152:
                            var20 = m2414(var20, 1367898716);
                            break;
                        default:
                            throw new IllegalAccessException("Error in hash");
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1391182542) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1391182542) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1148454877 ^ var20));

                        int var30 = 210723005 ^ var20;
                        throw new RuntimeException("double");
                    }

                    var20 = m2414(var20, 1695805596);
                }
            } else {
                var20 = m2414(var20, 1568569210);
                C382 var6 = this;
                int var7 = var6.getKills();
                double var8 = var7;
                C382 var2 = this;
                int var14 = var2.getDeaths();
                double var15 = var14;
                double var10 = var8 / var15;
                byte var17 = (byte)(2038233258 ^ var20);
                var12 = C42.round(var10, var17);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -874003133) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -874003133) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1116757653 ^ var20));

                    int var33 = 45189433 ^ var20;
                    throw new IOException("double");
                }

                var20 = 1238208402 ^ var20;
            }

            return var12;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1933947671) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (66535721 ^ var20)) {
                    int var10000 = 1459809622 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 559411152
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (739458345 ^ var20)) {
                        var10000 = 1626966456 ^ var20;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public int getGamesPlayed() {
        int var4 = 1495373926 ^ 1442724164 ^ 301052636;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -378494992) {
            var4 = 223964674 ^ var4;
            return Statistics.gamesPlayed;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -2084835360) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (620461020 ^ var4)) {
                int var10000 = 85701203 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -378494992
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (288000904 ^ var4)) {
                    var10000 = 762379525 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    public int[] getPlayTime() {
        int var4 = 544716559 ^ 89983750 ^ 301052636;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1495763287) {
            var4 = 91042603 ^ var4;
            return Statistics.getPlayTime();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1917718543) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1308787753 ^ var4)) {
                int var10000 = 71491698 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1495763287
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1006191159 ^ var4)) {
                    var10000 = 224880091 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    static {
        f2380[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f2380[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f2380[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f2380[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f2380[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f2380[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f2380[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f2380[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f2380[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f2380[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f2380[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f2380[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f2380[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f2380[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f2380[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(1064507592728236200L).nextInt();
        f2377 = 924708778 ^ var3;
    }

    public static String ymkhmgtujr(byte[] par0, int par1) {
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
        String var29 = f2379;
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

    private static byte[] m2413() {
        return new byte[0];
    }

    private static int m2414(int par0, int par1) {
        return par1 ^ par0;
    }
}
