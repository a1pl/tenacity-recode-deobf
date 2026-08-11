package dev.tenacity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Collection;
import java.util.HashMap;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C323 {
    public static HashMap<String, C338> draggables;
    private static final File f1980;
    private static final Gson f1981;
    private static int f1982;
    private transient int f1983;
    private static String f1984 = ByteBuffer.wrap(m2027()).asCharBuffer().toString();
    private static String[] f1985 = new String[15];

    public C323() {
        super();
        int var4 = 2121491504 ^ 1939267813;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 183286969:
                    var4 = 976508790 ^ var4;
                case 991110273:
                    var4 = 1333288607 ^ 67319472 ^ Integer.parseInt("2091563916");
                    this.f1983 = 52498253 ^ f1982;
                    var4 = 852618698 ^ var4;
                    return;
                case 1427795522:
                    break;
                case 1534093258:
                default:
                    throw new RuntimeException();
            }
        }
    }

    public static void markDirty() {
        int var3 = 1685196664 ^ 1419010603 ^ 748330245;
        var3 = 511103105 ^ var3;
        C123.markDragDirty();
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == 273745592) {
            var3 = 1592712108 ^ var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) != 273745592) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (1381743018 ^ var3)) {
                    int var10000 = 611323018 ^ var3;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == -416818214
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (1040319229 ^ var3)) {
                        var10000 = 1154090145 ^ var3;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static synchronized boolean saveDragData() {
        int var27;
        label99: {
            label98: {
                var27 = 590414735 ^ 728269320 ^ 748330245;
                var27 = 489900069 ^ var27;
                File var0 = f1980;
                byte var4 = var0.exists();
                if (var4 == (972051623 ^ var27)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -813521607) {
                        break label98;
                    }

                    var27 ^= 2080953879;
                    File var5 = f1980;
                    File var6 = var5.getParentFile();
                    boolean var7 = var6.mkdirs();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 801379714) {
                        break label98;
                    }

                    var27 ^= 1873932849;
                } else {
                    label96:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var27)) {
                            case 4300275:
                                var27 ^= 330900518;
                                break label96;
                            case 49550867:
                            default:
                                break label98;
                            case 552211176:
                                break label96;
                            case 2142566820:
                        }
                    }
                }

                try {
                    File var8 = f1980;
                    Path var9 = var8.toPath();
                    Gson var1 = f1981;
                    HashMap var2 = draggables;
                    Collection var19 = var2.values();
                    String var16 = var1.toJson(var19);
                    Charset var20 = StandardCharsets.UTF_8;
                    byte[] var17 = var16.getBytes(var20);
                    byte var21 = (byte)(709456001 ^ var27);
                    OpenOption[] var22 = new OpenOption[var21];
                    Path var10 = Files.write(var9, var17, var22);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1380680713) {
                        var27 ^= 130248393;
                        byte var11 = (byte)(764026441 ^ var27);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1817244225) {
                            var27 ^= 1465530836;
                            return (boolean)var11;
                        }
                        break label99;
                    }
                } catch (IOException var26) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var27)) {
                        case 1380680713:
                            var27 ^= 1821760256;
                            break;
                        case 1817244225:
                            var27 = m2028(var27, 1800844745);
                            break;
                        default:
                            throw new RuntimeException("Error in hash");
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 921000970) {
                        break label99;
                    }

                    var27 ^= 1518807490;
                    var26.printStackTrace();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -488893928) {
                        var27 ^= 478057944;
                        PrintStream var14 = System.out;
                        String var18 = lvsoauoavg(m2024(), var27);
                        var14.println(var18);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 19447000) {
                            var27 = 88810292 ^ var27;
                            return (boolean)((byte)(91108527 ^ var27));
                        }
                        break label99;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 801379714) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1810552269 ^ var27)) {
                    int var10000 = 742034875 ^ var27;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 728868216
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1368585141 ^ var27)) {
                        var10000 = 1122111924 ^ var27;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -813521607
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1629277203 ^ var27)) {
                            var10000 = 278793932 ^ var27;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -488893928
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1427088564 ^ var27)) {
                                var10000 = 271474162 ^ var27;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1380680713
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (914966111 ^ var27)) {
                                    var10000 = 6356234 ^ var27;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 921000970) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1067680936 ^ var27)) {
                int var33 = 577830226 ^ var27;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1817244225
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1887659134 ^ var27)) {
                    var33 = 381055371 ^ var27;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -696173341
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (35988085 ^ var27)) {
                        var33 = 1877645797 ^ var27;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 19447000
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1015041865 ^ var27)) {
                            var33 = 283288948 ^ var27;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }
    }

    public static void loadDragData() {
        int var66;
        label353: {
            label352: {
                label366: {
                    var66 = 226509012 ^ 1219935668 ^ 748330245;
                    var66 = 697211416 ^ var66;
                    File var0 = f1980;
                    byte var10 = var0.exists();
                    if (var10 == (1076034173 ^ var66)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 18338794) {
                            var66 = 13420082 ^ var66;
                            PrintStream var33 = System.out;
                            String var47 = lvsoauoavg(m2026(), var66);
                            var33.println(var47);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 124904058) {
                                var66 = 1137263135 ^ var66;
                                return;
                            }
                            break label366;
                        }
                    } else {
                        label365: {
                            var66 ^= 1716525939;

                            label358: {
                                C338[] var4;
                                try {
                                    Gson var11 = f1981;
                                    File var2 = f1980;
                                    Path var50 = var2.toPath();
                                    byte[] var51 = Files.readAllBytes(var50);
                                    Charset var3 = StandardCharsets.UTF_8;
                                    String var1 = new String(var51, var3);
                                    Class<C338[]> var48 = C338[].class;
                                    Object var12 = var11.fromJson(var1, var48);
                                    C338[] var13 = (C338[])var12;
                                    var4 = var13;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 865536113) {
                                        break label358;
                                    }

                                    var66 ^= 96715786;
                                } catch (IOException var59) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var66)) {
                                        case 865536113:
                                            var66 = m2028(var66, 251930417);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 1270231545) {
                                                break label352;
                                            }

                                            var66 ^= 2004037047;
                                            var59.printStackTrace();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -265331646) {
                                                break label352;
                                            }

                                            var66 = 215600141 ^ var66;
                                            PrintStream var32 = System.out;
                                            String var46 = lvsoauoavg(m2025(), var66);
                                            var32.println(var46);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1763623894) {
                                                var66 = 1448943883 ^ var66;
                                                return;
                                            }
                                            break label365;
                                        default:
                                            throw new IOException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 495527969) {
                                    break label365;
                                }

                                var66 = m2028(var66, 833252720);

                                C338[] var5;
                                int var6;
                                int var7;
                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var66) != 51695227) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var56) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var66)) {
                                        case -1864744032:
                                            var66 = 389545747 ^ var66;
                                            break;
                                        case -1732375958:
                                            var66 = m2028(var66, 1446737450);
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 694532920) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 694532920) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (1504281805 ^ var66));

                                        int var85 = 72081582 ^ var66;
                                        throw new RuntimeException("double");
                                    }

                                    var66 = 1176437453 ^ var66;
                                    C338[] var14 = var4;
                                    var5 = var14;
                                    C338[] var15 = var5;
                                    int var16 = var15.length;
                                    var6 = var16;
                                    byte var17 = (byte)(1127462314 ^ var66);
                                    var7 = var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 429763922) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 429763922) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (1628354093 ^ var66));

                                        int var84 = 987803898 ^ var66;
                                        throw new IOException("double");
                                    }

                                    var66 = 543107379 ^ var66;
                                }

                                label339:
                                while (true) {
                                    int var18 = var7;
                                    int var34 = var6;
                                    if (var18 >= var34) {
                                        var66 = 1396688139 ^ var66;
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 459597003) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 459597003) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (1291319221 ^ var66));

                                        int var83 = 2045294604 ^ var66;
                                        throw new RuntimeException("double");
                                    }

                                    var66 = 2021430962 ^ var66;
                                    C338[] var19 = var5;
                                    int var35 = var7;
                                    C338 var20 = var19[var35];
                                    C338 var8 = var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -662679208) {
                                        break label353;
                                    }

                                    var66 = 1510530436 ^ var66;
                                    HashMap var21 = draggables;
                                    C338 var36 = var8;
                                    String var37 = var36.getName();
                                    byte var22 = var21.containsKey(var37);
                                    if (var22 == (1092147119 ^ var66)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 147242362) {
                                            break label352;
                                        }

                                        var66 = 2006419984 ^ var66;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -1267012103) {
                                            break label366;
                                        }

                                        var66 = 1642536760 ^ var66;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var66) != 156915597) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var57) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var66)) {
                                                case -1153297350:
                                                    var66 = 1175002474 ^ var66;
                                                    break;
                                                case 1604446305:
                                                    var66 = m2028(var66, 982868705);
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -1962213528) {
                                            break label353;
                                        }

                                        var66 = m2028(var66, 772665033);
                                    } else {
                                        var66 = m2028(var66, 334711525);
                                        HashMap var23 = draggables;
                                        C338 var38 = var8;
                                        String var39 = var38.getName();
                                        Object var24 = var23.get(var39);
                                        C338 var25 = (C338)var24;
                                        C338 var9 = var25;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -1755518382) {
                                            break label365;
                                        }

                                        var66 = 194547598 ^ var66;
                                        C338 var26 = var9;
                                        C338 var40 = var8;
                                        float var41 = var40.getX();
                                        var26.setX(var41);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -879192542) {
                                            break label353;
                                        }

                                        var66 = 1434216321 ^ var66;
                                        C338 var27 = var9;
                                        C338 var42 = var8;
                                        float var43 = var42.getY();
                                        var27.setY(var43);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 1618717224) {
                                            break label366;
                                        }

                                        var66 = 1341167900 ^ var66;
                                        HashMap var28 = draggables;
                                        C338 var44 = var8;
                                        String var45 = var44.getName();
                                        C338 var49 = var9;
                                        Object var29 = var28.put(var45, var49);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 536830666) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 536830666) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (2140314952 ^ var66));

                                            int var79 = 1375048887 ^ var66;
                                            throw new IOException("double");
                                        }

                                        var66 = 2090032509 ^ var66;
                                    }

                                    var7 += 1064087845 ^ var66;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -77231839) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -77231839) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (1805016951 ^ var66));

                                        int var78 = 1485856814 ^ var66;
                                        throw new IOException("double");
                                    }

                                    var66 = 2024595840 ^ var66;

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var66) != 184867837) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var58) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var66)) {
                                            case -411221760:
                                                var66 = 672713916 ^ var66;
                                                break;
                                            case 1040352546:
                                                var66 = m2028(var66, 1932997688);
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -1480907551) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -1480907551) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (858472124 ^ var66));

                                            int var77 = 83765990 ^ var66;
                                            throw new IllegalAccessException("double");
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var66)) {
                                                case 111109657:
                                                    var66 ^= 1469839365;
                                                    continue label339;
                                                case 323331541:
                                                default:
                                                    break label365;
                                                case 980876369:
                                                    break;
                                                case 1084930143:
                                                    continue label339;
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 423359104) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1864895155 ^ var66)) {
                                    int var86 = 733701310 ^ var66;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 865536113
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (616403332 ^ var66)) {
                                        var86 = 1520147476 ^ var66;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -2103784303) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1382808260 ^ var66)) {
                            int var88 = 1408735446 ^ var66;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 1040352546
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (780009690 ^ var66)) {
                                var88 = 1445345530 ^ var66;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1755518382
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (465095328 ^ var66)) {
                                    var88 = 833439727 ^ var66;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 1604446305
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (46264045 ^ var66)) {
                                        var88 = 1925103003 ^ var66;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1153297350
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (308907425 ^ var66)) {
                                            var88 = 1368330892 ^ var66;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1864744032
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (827484869 ^ var66)) {
                                                var88 = 722465070 ^ var66;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -411221760
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1162618454 ^ var66)
                                                    )
                                                 {
                                                    var88 = 1086811017 ^ var66;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1763623894
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66)
                                                            == (1772675434 ^ var66)) {
                                                        var88 = 1461572298 ^ var66;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 495527969
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66)
                                                                == (700027072 ^ var66)) {
                                                            var88 = 1184375377 ^ var66;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 18338794
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66)
                                                                    == (25763787 ^ var66)) {
                                                                var88 = 1794981241 ^ var66;
                                                                throw new RuntimeException();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 124904058) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (2048449755 ^ var66)) {
                        int var98 = 1025721714 ^ var66;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 604517488
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1932041978 ^ var66)) {
                            var98 = 653072697 ^ var66;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1267012103
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1564863077 ^ var66)) {
                                var98 = 1118132988 ^ var66;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 1618717224
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1071608548 ^ var66)) {
                                    var98 = 336183911 ^ var66;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 1270231545) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1908266306 ^ var66)) {
                    int var10000 = 1860052009 ^ var66;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1732375958
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1885051558 ^ var66)) {
                        var10000 = 1066164941 ^ var66;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 147242362
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (134921683 ^ var66)) {
                            var10000 = 518651683 ^ var66;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -265331646
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (732416150 ^ var66)) {
                                var10000 = 576135079 ^ var66;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -879192542) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (432192484 ^ var66)) {
                int var80 = 713990368 ^ var66;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1962213528
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1819129663 ^ var66)) {
                    var80 = 144399802 ^ var66;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -662679208
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (222089453 ^ var66)) {
                        var80 = 967943225 ^ var66;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    static {
        f1985[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f1985[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f1985[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f1985[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f1985[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f1985[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f1985[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f1985[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f1985[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f1985[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f1985[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f1985[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f1985[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f1985[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f1985[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var14 = 1847418234 ^ 576562934 ^ Integer.parseInt("2091563916");
        int var11 = new Random(-6618571118855705018L).nextInt();
        f1982 = 1115099792 ^ var11;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -2024669183) {
            var14 = 1690142121 ^ var14;
            HashMap var0 = new HashMap();
            draggables = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1564594870) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1564594870) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (403506762 ^ var14));

                int var19 = 383440844 ^ var14;
                throw new IOException("double");
            }

            var14 = 755130812 ^ var14;
            File var1 = C361.DIRECTORY;
            String var2 = lvsoauoavg(m2023(), var14);
            File var3 = new File(var1, var2);
            f1980 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -894623573) {
                var14 = 96144615 ^ var14;
                GsonBuilder var4 = new GsonBuilder();
                GsonBuilder var5 = var4.setPrettyPrinting();
                GsonBuilder var6 = var5.excludeFieldsWithoutExposeAnnotation();
                GsonBuilder var7 = var6.setLenient();
                Gson var8 = var7.create();
                f1981 = var8;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -894623573) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1248924843 ^ var14)) {
                int var10000 = 90490155 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -2024669183
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1746068544 ^ var14)) {
                    var10000 = 572553037 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -411744365
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1592358176 ^ var14)) {
                        var10000 = 36307821 ^ var14;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static String lvsoauoavg(byte[] par0, int par1) {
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
        String var29 = f1984;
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

    private static byte[] m2023() {
        return new byte[]{0, 0, 0, 9, 0, 0, 0, 0};
    }

    private static byte[] m2024() {
        return new byte[]{0, 0, 0, 25, 0, 0, 0, 9};
    }

    private static byte[] m2025() {
        return new byte[]{0, 0, 0, 25, 0, 0, 0, 34};
    }

    private static byte[] m2026() {
        return new byte[]{0, 0, 0, 18, 0, 0, 0, 59};
    }

    private static byte[] m2027() {
        return new byte[]{
            50,
            116,
            51,
            71,
            54,
            84,
            53,
            80,
            48,
            31,
            50,
            90,
            51,
            70,
            54,
            90,
            53,
            89,
            50,
            114,
            51,
            81,
            56,
            94,
            53,
            94,
            52,
            86,
            48,
            92,
            55,
            21,
            50,
            64,
            51,
            95,
            56,
            23,
            53,
            65,
            52,
            82,
            48,
            78,
            55,
            80,
            50,
            20,
            51,
            84,
            56,
            69,
            53,
            83,
            52,
            84,
            48,
            95,
            55,
            84,
            50,
            86,
            51,
            92,
            56,
            82,
            53,
            65,
            49,
            117,
            57,
            81,
            49,
            92,
            57,
            91,
            52,
            92,
            49,
            87,
            57,
            16,
            49,
            65,
            57,
            88,
            52,
            25,
            49,
            95,
            57,
            95,
            49,
            84,
            57,
            83,
            52,
            25,
            49,
            87,
            57,
            66,
            49,
            84,
            57,
            80,
            52,
            94,
            49,
            82,
            57,
            82,
            49,
            89,
            57,
            82,
            52,
            74,
            49,
            126,
            56,
            86,
            51,
            21,
            52,
            92,
            51,
            67,
            49,
            81,
            56,
            94,
            51,
            21,
            52,
            92,
            51,
            80,
            49,
            68,
            56,
            88,
            51,
            21,
            52,
            94,
            51,
            94,
            49,
            69,
            56,
            87,
            51,
            81
        };
    }

    private static int m2028(int par0, int par1) {
        return par1 ^ par0;
    }
}
