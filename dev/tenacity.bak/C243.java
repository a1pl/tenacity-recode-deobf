package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Timer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class C243 {
    private static final Minecraft f1460;
    private static final List<C243.Request> f1461;
    public static final int BASE = 0;
    public static final int MOVEMENT = 50;
    public static final int MODE_OWNED = 80;
    public static final int SAFETY = 100;
    private static int f1462;
    private transient int f1463;
    private static byte[] f1464 = m1249();
    private static String[] f1465 = new String[13];

    private C243() {
        super();
        int var4 = 456175528 ^ 1737524185;
        
        
        var4 = 1755909442 ^ var4;
        var4 = 1822469135 ^ 816689685 ^ Integer.parseInt("1208237865");
        this.f1463 = 683832773 ^ f1462;
        var4 = m1250(var4, 1436551637);
    }

    public static void request(Object par0, float par1, int par2) {
        int var38 = 464533254 ^ 2133602389 ^ 779658144;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1462052762) {
            var38 = 2016122088 ^ var38;
            float var3 = par1;
            byte var11 = Float.isNaN(var3);
            if (var11 != (852439067 ^ var38)) {
                var38 = 1509420228 ^ var38;
            } else {
                label205: {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1770422055) {
                        var38 = 916846336 ^ var38;
                        float var12 = par1;
                        byte var13 = Float.isInfinite(var12);
                        if (var13 != (74106651 ^ var38)) {
                            var38 = m1250(var38, 1867652036);
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 592853208) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 592853208) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (824960160 ^ var38));

                            int var66 = 1028891861 ^ var38;
                            throw new RuntimeException("double");
                        }

                        var38 = 531881977 ^ var38;
                        float var14 = par1;
                        float var4 = 0.0F;
                        float var67;
                        int var15 = (var67 = var14 - var4) == 0.0F ? 0 : (var67 < 0.0F ? -1 : 1);
                        if (var15 <= (467212514 ^ var38)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -557267184) {
                                var38 = 1893844029 ^ var38;
                                return;
                            }
                            break label205;
                        }

                        var38 = 717915429 ^ var38;
                        byte var16 = (byte)(823369159 ^ var38);
                        int var10 = var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -2002981319) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -2002981319) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (229320686 ^ var38));

                            int var59 = 1387700529 ^ var38;
                            throw new IOException("double");
                        }

                        var38 = 205145324 ^ var38;

                        label201:
                        while (true) {
                            int var17 = var10;
                            List var26 = f1461;
                            int var27 = var26.size();
                            if (var17 >= var27) {
                                var38 = m1250(var38, 2064875404);
                                List var24 = f1461;
                                Object var32 = par0;
                                float var33 = par1;
                                int var34 = par2;
                                Object var35 = null;
                                C243.Request var31 = new C243.Request(var32, var33, var34, (<unrepresentable>)var35);
                                boolean var25 = var24.add(var31);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 836056378) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 836056378) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (548786012 ^ var38)) {
                                            int var57 = 1295018933 ^ var38;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1112017232
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (635090512 ^ var38)) {
                                                var57 = 1397657863 ^ var38;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }

                                var38 = 1559706043 ^ var38;
                                m1247();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -697501472) {
                                    var38 = 1113491723 ^ var38;
                                    return;
                                }
                                break label205;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -380712615) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -380712615) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (957278605 ^ var38));

                                int var56 = 398243268 ^ var38;
                                throw new IOException("double");
                            }

                            var38 = 1869137518 ^ var38;
                            List var18 = f1461;
                            int var28 = var10;
                            Object var19 = var18.get(var28);
                            C243.Request var20 = (C243.Request)var19;
                            Object var21 = C243.Request.access$000(var20);
                            Object var29 = par0;
                            if (var21 == var29) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1844905430) {
                                    break label205;
                                }

                                var38 ^= 488920790;
                                List var22 = f1461;
                                int var30 = var10;
                                Object var6 = par0;
                                float var7 = par1;
                                int var8 = par2;
                                Object var9 = null;
                                C243.Request var5 = new C243.Request(var6, var7, var8, (<unrepresentable>)var9);
                                Object var23 = var22.set(var30, var5);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 2066369690) {
                                    break label205;
                                }

                                var38 = 166333747 ^ var38;
                                m1247();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 880420098) {
                                    var38 = 1321616778 ^ var38;
                                    return;
                                }
                                break;
                            }

                            var38 ^= 790380027;
                            var10 += 2103255743 ^ var38;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -353823245) {
                                break label205;
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                                    case 48500237:
                                        var38 ^= 166799747;
                                    case 859084175:
                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var38) != 34414954) {
                                                throw null;
                                            }

                                            throw new IllegalAccessException();
                                        } catch (IllegalAccessException var39) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var38)) {
                                                case -1520412181:
                                                    var38 = m1250(var38, 837531204);
                                                    break;
                                                case -141287271:
                                                    var38 = m1250(var38, 2075474282);
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 708701130) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 708701130) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (769966977 ^ var38)
                                                );

                                                int var53 = 1342158023 ^ var38;
                                                throw new IllegalAccessException("double");
                                            }

                                            var38 = 2020500562 ^ var38;
                                            continue label201;
                                        }
                                    case 627329307:
                                    default:
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1520412181) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (1030528093 ^ var38));

                                        int var52 = 627641321 ^ var38;
                                        throw new RuntimeException("double");
                                    case 1420400868:
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1770422055) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1153861062 ^ var38)) {
                            int var54 = 1395972068 ^ var38;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 880420098
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1407210716 ^ var38)) {
                                var54 = 623689409 ^ var38;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -353823245) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (934258119 ^ var38)) {
                        int var60 = 1836568001 ^ var38;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -557267184
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1719610812 ^ var38)) {
                            var60 = 464625815 ^ var38;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 2066369690
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1100095557 ^ var38)) {
                                var60 = 1600392761 ^ var38;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -697501472
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1101236759 ^ var38)) {
                                    var60 = 1364924698 ^ var38;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1844905430
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1323259835 ^ var38)) {
                                        var60 = 1293482971 ^ var38;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -141287271
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1947175390 ^ var38)) {
                                            var60 = 415327803 ^ var38;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1462052762) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (749618555 ^ var38));

            int var10000 = 1788747871 ^ var38;
            throw new IllegalAccessException("double");
        }
    }

    public static void release(Object par0) {
        int var18 = 956845994 ^ 1567442281 ^ 779658144;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1357728538) {
            var18 ^= 1539990047;
            List var1 = f1461;
            int var4 = var1.size();
            byte var2 = (byte)(299355005 ^ var18);
            int var5 = var4 - var2;
            int var3 = var5;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1900127264) {
                var18 ^= 1541880168;

                label134:
                while (true) {
                    int var6 = var3;
                    if (var6 < (1244721684 ^ var18)) {
                        var18 ^= 871770224;
                        m1247();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -835267805) {
                            var18 = 1103688740 ^ var18;
                            return;
                        }
                        break;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1367838882) {
                        break;
                    }

                    var18 ^= 1259230567;
                    List var7 = f1461;
                    int var13 = var3;
                    Object var8 = var7.get(var13);
                    C243.Request var9 = (C243.Request)var8;
                    Object var10 = C243.Request.access$000(var9);
                    Object var14 = par0;
                    if (var10 == var14) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 167066520) {
                            break;
                        }

                        var18 ^= 1227826191;
                        List var11 = f1461;
                        int var15 = var3;
                        Object var12 = var11.remove(var15);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1082924002) {
                            break;
                        }

                        var18 ^= 543175084;
                    } else {
                        var18 ^= 1766790563;
                    }

                    var3 += -1752281809 ^ var18;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1133352579) {
                        break;
                    }

                    label116:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var18)) {
                            case 173810178:
                                var18 ^= 640236203;
                                break label116;
                            case 778667926:
                            default:
                                break label134;
                            case 1021874320:
                                break;
                            case 1639946742:
                                break label116;
                        }
                    }

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var18) != 130795062) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var19) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var18)) {
                            case -1090921479:
                                var18 = m1250(var18, 1100369342);
                                break;
                            case 1925465050:
                                var18 = m1250(var18, 940703418);
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -1303661045) {
                            break;
                        }

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var18)) {
                                case 86909020:
                                    var18 ^= 1014596821;
                                case 681986526:
                                    continue label134;
                                case 876644001:
                                    break;
                                case 2041454590:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1925465050) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (1145381918 ^ var18));

                                    int var10000 = 172034352 ^ var18;
                                    throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -835267805) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (277249112 ^ var18)) {
                int var21 = 1170574412 ^ var18;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1133352579
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (727632845 ^ var18)) {
                    var21 = 472457986 ^ var18;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1357728538
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1962234379 ^ var18)) {
                        var21 = 1800701449 ^ var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1082924002
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1844780110 ^ var18)) {
                            var21 = 520300023 ^ var18;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1367838882
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (389592475 ^ var18)) {
                                var21 = 1511261823 ^ var18;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1900127264
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1462482826 ^ var18)) {
                                    var21 = 965850356 ^ var18;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1303661045
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (961252885 ^ var18)) {
                                        var21 = 1528209066 ^ var18;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1090921479
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (246923319 ^ var18)) {
                                            var21 = 243926450 ^ var18;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 167066520
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1558596205 ^ var18)) {
                                                var21 = 1072457531 ^ var18;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1066307071
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1193825290 ^ var18)
                                                    )
                                                 {
                                                    var21 = 1892863003 ^ var18;
                                                    throw new IllegalAccessException();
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

    public static void beginTick() {
        int var4 = 1106294520 ^ 2097320585 ^ 779658144;
        var4 = 2120603034 ^ var4;
        List var0 = f1461;
        var0.clear();
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1736086107) {
            var4 ^= 436385814;
            float var1 = 1.0F;
            m1248(var1);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1217441045) {
                var4 = 1168684906 ^ var4;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1736086107) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1718900893 ^ var4)) {
                int var10000 = 1709754745 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1708463687
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (2093178289 ^ var4)) {
                    var10000 = 1958945667 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1217441045
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (642699301 ^ var4)) {
                        var10000 = 791303095 ^ var4;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static void reset() {
        int var3 = 358314424 ^ 424611468 ^ 779658144;
        var3 = 169054331 ^ var3;
        beginTick();
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == 1140483961) {
            var3 = 1692963146 ^ var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) != 1140483961) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (116086544 ^ var3)) {
                    int var10000 = 1611773981 ^ var3;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == 1690234154
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (994431044 ^ var3)) {
                        var10000 = 279328232 ^ var3;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    private static void m1247() {
        int var26;
        label262: {
            label261: {
                label260: {
                    float var18;
                    label290: {
                        var26 = 253854458 ^ 954097435 ^ 779658144;
                        var26 = 831564886 ^ var26;
                        Object var0 = null;
                        C243.Request var2 = (C243.Request)var0;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1086230713) {
                            var26 ^= 371875933;
                            List var5 = f1461;
                            Iterator var6 = var5.iterator();
                            Iterator var3 = var6;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -236088751) {
                                break label260;
                            }

                            var26 ^= 86629162;

                            label257:
                            while (true) {
                                Iterator var7 = var3;
                                byte var8 = var7.hasNext();
                                if (var8 == (991193440 ^ var26)) {
                                    label246:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                            case 41400126:
                                                var26 ^= 1797008644;
                                                break label246;
                                            case 420571760:
                                            default:
                                                break label260;
                                            case 1170548645:
                                                break;
                                            case 1605916323:
                                                break label246;
                                        }
                                    }

                                    C243.Request var16 = var2;
                                    if (var16 != null) {
                                        var26 = 117312368 ^ var26;
                                        C243.Request var17 = var2;
                                        var18 = C243.Request.access$300(var17);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1213040478) {
                                            break label261;
                                        }

                                        var26 = 1101924208 ^ var26;
                                        break label290;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -2143149278) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -2143149278) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (697764213 ^ var26));

                                        int var42 = 1867565495 ^ var26;
                                        throw new IllegalAccessException("double");
                                    }

                                    var26 ^= 73196134;
                                    var18 = 1.0F;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1566232558) {
                                        break label260;
                                    }

                                    label238:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                            case 56907255:
                                                var26 ^= 1374272926;
                                                break label238;
                                            case 78009105:
                                            default:
                                                break label257;
                                            case 887764520:
                                                break;
                                            case 1898276803:
                                                break label238;
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var26) != 90262623) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var23) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var26)) {
                                            case 770235616:
                                                var26 = 1354819025 ^ var26;
                                                break;
                                            case 1632951345:
                                                var26 = 2035770827 ^ var26;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1410338198) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1410338198) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (824902603 ^ var26)) {
                                                    int var40 = 1016763197 ^ var26;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -2088120847
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26)
                                                            == (622852499 ^ var26)) {
                                                        var40 = 296411883 ^ var26;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var26 = 1109767721 ^ var26;
                                        break label290;
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -660387071) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -660387071) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (551287297 ^ var26));

                                    int var38 = 1697861877 ^ var26;
                                    throw new IllegalAccessException("double");
                                }

                                var26 = 1589919753 ^ var26;
                                Iterator var9 = var3;
                                Object var10 = var9.next();
                                C243.Request var11 = (C243.Request)var10;
                                C243.Request var4 = var11;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 780225355) {
                                    break label262;
                                }

                                label268: {
                                    var26 = 1337758545 ^ var26;
                                    C243.Request var12 = var2;
                                    if (var12 != null) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1399181761) {
                                            break label260;
                                        }

                                        var26 = 1461841999 ^ var26;
                                        C243.Request var13 = var4;
                                        int var14 = C243.Request.access$200(var13);
                                        C243.Request var1 = var2;
                                        int var19 = C243.Request.access$200(var1);
                                        if (var14 <= var19) {
                                            var26 = 2109420431 ^ var26;
                                            break label268;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -362130501) {
                                            break label262;
                                        }

                                        var26 = 500209689 ^ var26;
                                    } else {
                                        var26 = m1250(var26, 1257334870);
                                    }

                                    C243.Request var15 = var4;
                                    var2 = var15;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 82744179) {
                                        break label261;
                                    }

                                    var26 = 1617669014 ^ var26;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 129224640) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 129224640) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (33098095 ^ var26));

                                    int var33 = 959233160 ^ var26;
                                    throw new IllegalAccessException("double");
                                }

                                var26 = m1250(var26, 1801350028);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var26) != 9816168) {
                                        throw null;
                                    }

                                    throw new IllegalAccessException();
                                } catch (IllegalAccessException var24) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var26)) {
                                        case 1564513187:
                                            var26 = 1769588221 ^ var26;
                                            break;
                                        case 2112619402:
                                            var26 = m1250(var26, 1298946040);
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 378453064) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 378453064) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1959573296 ^ var26));

                                        int var10000 = 694864217 ^ var26;
                                        throw new IOException("double");
                                    }

                                    var26 = m1250(var26, 969260777);
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1086230713) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (264504310 ^ var26));

                        int var39 = 1333876329 ^ var26;
                        throw new IOException("double");
                    }

                    m1248(var18);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1161673952) {
                        var26 = 657027546 ^ var26;
                        return;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1566232558) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (868850635 ^ var26)) {
                        int var46 = 1369718116 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1399181761
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1606392462 ^ var26)) {
                            var46 = 1466244164 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -236088751
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (782433906 ^ var26)) {
                                var46 = 1879494448 ^ var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 770235616
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1197819879 ^ var26)) {
                                    var46 = 850528810 ^ var26;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1161673952
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1010766659 ^ var26)) {
                                        var46 = 1648352376 ^ var26;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1213040478) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (2128176206 ^ var26)) {
                    int var43 = 1952401582 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1632951345
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1840766903 ^ var26)) {
                        var43 = 836769577 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 82744179
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1479569765 ^ var26)) {
                            var43 = 340750736 ^ var26;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1564513187) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1219204098 ^ var26)) {
                int var34 = 916049463 ^ var26;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 780225355
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (403851257 ^ var26)) {
                    var34 = 2037632370 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 2112619402
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (154282321 ^ var26)) {
                        var34 = 617029299 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -362130501
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1174126450 ^ var26)) {
                            var34 = 934998249 ^ var26;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }
    }

    private static void m1248(float par0) {
        int var8 = 813111831 ^ 1670587071 ^ 779658144;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -320546749) {
            var8 ^= 924842719;
            Minecraft var1 = f1460;
            Timer var3 = var1.timer;
            if (var3 == null) {
                var8 = m1250(var8, 2043857893);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1411059386) {
                var8 ^= 1588715586;
                Minecraft var4 = f1460;
                Timer var5 = var4.timer;
                float var2 = par0;
                var5.timerSpeed = var2;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1584132952) {
                    var8 = 660810663 ^ var8;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1584132952) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1901495701 ^ var8)) {
                int var10000 = 1470666472 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -320546749
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (2069456958 ^ var8)) {
                    var10000 = 1087145450 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1411059386
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (11567940 ^ var8)) {
                        var10000 = 646417797 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1702014575
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (2110964969 ^ var8)) {
                            var10000 = 541656260 ^ var8;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }
    }

    static {
        f1465[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1465[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f1465[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f1465[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f1465[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f1465[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f1465[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f1465[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f1465[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1465[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f1465[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f1465[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f1465[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var7 = 267152348 ^ 203722393 ^ Integer.parseInt("1208237865");
        int var4 = new Random(-6490194332458853446L).nextInt();
        f1462 = -1692207180 ^ var4;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1583797090) {
            var7 ^= 681898062;
            Minecraft var0 = Minecraft.getMinecraft();
            f1460 = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 457265427) {
                var7 = 956888319 ^ var7;
                ArrayList var1 = new ArrayList();
                f1461 = var1;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -754518294) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1294560349 ^ var7)) {
                int var10000 = 1625266375 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1583797090
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (19922066 ^ var7)) {
                    var10000 = 1503582745 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 457265427
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (438602710 ^ var7)) {
                        var10000 = 1976438876 ^ var7;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static String bbqbiifcdq(byte[] par0, int par1) {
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
            byte[] var28 = f1464;
            int var31 = var9;
            byte[] var34 = f1464;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m1249() {
        return new byte[]{
            109,
            73,
            121,
            106,
            65,
            102,
            26,
            98,
            68,
            126,
            78,
            44,
            28,
            84,
            34,
            19,
            1,
            50,
            21,
            97,
            26,
            111,
            20,
            58,
            36,
            61,
            117,
            108,
            71,
            22,
            1,
            117,
            2,
            63,
            100,
            79,
            114,
            82,
            11,
            62,
            69,
            69,
            100,
            83,
            78,
            99,
            87,
            20,
            7,
            55,
            57,
            91
        };
    }

    private static int m1250(int par0, int par1) {
        return par1 ^ par0;
    }

    private static final class Request {
        private final Object f2467;
        private final float f2468;
        private final int f2469;
        private static int f2470;
        private transient int f2471;
        private static String[] f2472 = new String[19];

        private Request(Object par0, float par1, int par2) {
        super();
            int var13 = 792289749 ^ 176115461;
            
            
            var13 = 950614012 ^ var13;
            var13 = 195136406 ^ 390801277 ^ Integer.parseInt("17151431");
            this.f2471 = 191083450 ^ f2470;

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                    case 167730474:
                        var13 ^= 1369344055;
                    case 945816485:
                        var13 = 1678924355 ^ var13;
                        C243.Request var6 = this;
                        Object var5 = par0;
                        var6.f2467 = var5;
                        var13 = 262924035 ^ var13;
                        C243.Request var7 = this;
                        float var9 = par1;
                        var7.f2468 = var9;
                        var13 = 135519671 ^ var13;
                        C243.Request var8 = this;
                        int var10 = par2;
                        var8.f2469 = var10;
                        var13 = 2071536663 ^ var13;
                        return;
                    case 556507648:
                        break;
                    case 1815896159:
                    default:
                        throw new RuntimeException();
                }
            }
        }

        static {
            f2472[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2472[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
            f2472[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
            f2472[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
            f2472[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
            f2472[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
            f2472[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
            f2472[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
            f2472[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
            f2472[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
            f2472[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
            f2472[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
            f2472[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
            f2472[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
            f2472[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
            f2472[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
            f2472[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
            f2472[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
            f2472[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            int var3 = new Random(-9038998237192309126L).nextInt();
            f2470 = 2102367488 ^ var3;
        }

        public static String jodholueaa(byte[] par0, byte[] par1, int par2) {
            int var3 = par2;
            String var11 = Integer.toString(var3);
            byte[] var12 = var11.getBytes();
            byte[] var9 = var12;
            byte var13 = 0;
            int var10 = var13;

            while (true) {
                int var14 = var10;
                byte[] var4 = par0;
                int var18 = var4.length;
                if (var14 >= var18) {
                    byte[] var5 = par0;
                    Charset var6 = StandardCharsets.UTF_16;
                    return new String(var5, var6);
                }

                byte[] var16 = par0;
                int var19 = var10;
                byte var21 = var16[var19];
                byte[] var27 = var9;
                int var7 = var10;
                byte[] var8 = var9;
                int var34 = var8.length;
                int var31 = var7 % var34;
                byte var28 = var27[var31];
                int var22 = var21 ^ var28;
                byte var23 = (byte)var22;
                var16[var19] = var23;
                byte[] var17 = par0;
                int var20 = var10;
                byte var24 = var17[var20];
                byte[] var29 = par1;
                int var32 = var10;
                byte[] var35 = par1;
                int var36 = var35.length;
                int var33 = var32 % var36;
                byte var30 = var29[var33];
                int var25 = var24 ^ var30;
                byte var26 = (byte)var25;
                var17[var20] = var26;
                var10++;
            }
        }

        private static byte[] m2482() {
            return new byte[]{
                50,
                14,
                122,
                104,
                57,
                83,
                105,
                56,
                80,
                43,
                50,
                52,
                49,
                78,
                109,
                72,
                48,
                40,
                127,
                72,
                4,
                56,
                115,
                64,
                84,
                21,
                119,
                28,
                101,
                64,
                2,
                55,
                68,
                111,
                90,
                41,
                82,
                30,
                41,
                111,
                34,
                57,
                14,
                48,
                67,
                50,
                65,
                115,
                119,
                56,
                4
            };
        }

        private static int m2483(int par0, int par1) {
            return par0 ^ par1;
        }
    }
}
