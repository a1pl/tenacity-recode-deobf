package dev.tenacity;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public enum C315 {
    R_1_19_1,
    R_1_19,
    R1_18_2,
    R1_18,
    R1_17_1,
    R1_17,
    R1_16_4,
    R1_16_3,
    R1_16_2,
    R1_16_1,
    R1_16,
    R1_15_2,
    R1_15_1,
    R1_15,
    R1_14_4,
    R1_14_3,
    R1_14_2,
    R1_14_1,
    R1_14,
    R1_13_2,
    R1_13_1,
    R1_13,
    R1_12_2,
    R1_12_1,
    R1_12,
    R1_11_1,
    R1_11,
    R1_10,
    R1_9_3,
    R1_9_2,
    R1_9_1,
    R1_9,
    R1_8,
    R1_7_6,
    R1_7;

    private final ProtocolVersion f1912;
    private final C164 f1913;

    C315(ProtocolVersion par2, C164 par3) {
        super(par0, par1);
        int var14 = 55269602 ^ 702779081;
        
        String var6 = par0;
        int var7 = par1;
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                case 44512347:
                    var14 = 1388235364 ^ var14;
                case 322839922:
                    var14 = 1378492753 ^ 317103246 ^ Integer.parseInt("953852304");
                    var14 = m1886(var14, 610442778);
                    var14 = 1953819980 ^ var14;
                    C315 var8 = this;
                    ProtocolVersion var10 = par2;
                    var8.f1912 = var10;
                    var14 = 1225175977 ^ var14;
                    C315 var9 = this;
                    C164 var11 = par3;
                    var9.f1913 = var11;
                    var14 = 1181406714 ^ var14;
                    return;
                case 1687782370:
                    break;
                case 2124161963:
                default:
                    throw new RuntimeException();
            }
        }
    }

    public ProtocolVersion getVersion() {
        int var5 = 1220667550 ^ 1350112905 ^ 1878545603;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1174055261) {
            var5 = 39218056 ^ var5;
            C315 var1 = this;
            return var1.f1912;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1174055261) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (639436454 ^ var5)) {
                int var10000 = 1222578578 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1464464669
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1936497714 ^ var5)) {
                    var10000 = 558990516 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C164 getInfo() {
        int var5 = 327834010 ^ 265346561 ^ 1878545603;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1659462973) {
            var5 = 1559042558 ^ var5;
            C315 var1 = this;
            return var1.f1913;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 2055099697) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1683907254 ^ var5)) {
                int var10000 = 961885157 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1659462973
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (705440464 ^ var5)) {
                    var10000 = 250823524 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public static C315 getProtocolCollectionById(int par0) {
        int var22;
        label149: {
            var22 = 980676605 ^ 372377870 ^ 1469713499;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -555788989) {
                var22 ^= 1635972871;
                C315[] var1 = values();
                C315[] var3 = var1;
                C315[] var7 = var3;
                int var8 = var7.length;
                int var4 = var8;
                byte var9 = (byte)(442047919 ^ var22);
                int var5 = var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -758583944) {
                    var22 ^= 740538282;

                    label138:
                    while (true) {
                        int var10 = var5;
                        int var2 = var4;
                        if (var10 >= var2) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                    case 160276243:
                                        var22 = 1052831922 ^ var22;
                                        return null;
                                    case 570020582:
                                        return null;
                                    case 1777192276:
                                    default:
                                        break label149;
                                    case 1857347225:
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1277865943) {
                            break label149;
                        }

                        var22 ^= 68850348;
                        C315[] var11 = var3;
                        int var18 = var5;
                        C315 var12 = var11[var18];
                        C315 var6 = var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1828600503) {
                            break;
                        }

                        var22 ^= 600604609;
                        C315 var13 = var6;
                        ProtocolVersion var14 = var13.getVersion();
                        int var15 = var14.getVersion();
                        int var19 = par0;
                        if (var15 == var19) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1922942144) {
                                var22 = 425419137 ^ var22;
                                return var6;
                            }
                            break;
                        }

                        var22 = m1886(var22, 1301058259);
                        var5 += 1545655738 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -519655974) {
                            break;
                        }

                        var22 = 46499024 ^ var22;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var22) != 131863386) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var23) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                case -1900085432:
                                    var22 = m1886(var22, 464614788);
                                    break;
                                case -148206758:
                                    var22 = 1417935622 ^ var22;
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1396003688) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1396003688) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (2087835976 ^ var22));

                                int var10000 = 177803434 ^ var22;
                                throw new RuntimeException("double");
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                    case 69656661:
                                        var22 ^= 1008468072;
                                        continue label138;
                                    case 313933274:
                                    default:
                                        break label138;
                                    case 1008482005:
                                        continue label138;
                                    case 1145077707:
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1203320648) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (154196837 ^ var22)) {
                    int var27 = 1296232741 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1828600503
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1461996199 ^ var22)) {
                        var27 = 531312242 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -758583944
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1099854894 ^ var22)) {
                            var27 = 284488817 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1171445176
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (727948357 ^ var22)) {
                                var27 = 2141119668 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1922942144
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (328527858 ^ var22)) {
                                    var27 = 1008578526 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -555788989
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1477295179 ^ var22)) {
                                        var27 = 116485824 ^ var22;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -148206758
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1465697317 ^ var22)) {
                                            var27 = 2123552354 ^ var22;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1900085432
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1532069269 ^ var22)) {
                                                var27 = 162336183 ^ var22;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -519655974
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1435280437 ^ var22)
                                                    )
                                                 {
                                                    var27 = 974292756 ^ var22;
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

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1277865943) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1008630086 ^ var22));

        int var36 = 195085666 ^ var22;
        throw new IllegalAccessException("double");
    }

    public static ProtocolVersion getProtocolById(int par0) {
        int var23 = 1593770354 ^ 199233280 ^ 1469713499;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 338170184) {
            label145: {
                var23 = 1710379497 ^ var23;
                C315[] var1 = values();
                C315[] var3 = var1;
                C315[] var7 = var3;
                int var8 = var7.length;
                int var4 = var8;
                byte var9 = (byte)(1735873472 ^ var23);
                int var5 = var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1002085891) {
                    var23 = 317930325 ^ var23;

                    label128:
                    while (true) {
                        int var10 = var5;
                        int var2 = var4;
                        if (var10 >= var2) {
                            var23 = m1886(var23, 1920436851);
                            return null;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1406974805) {
                            break label145;
                        }

                        var23 = 2115981141 ^ var23;
                        C315[] var12 = var3;
                        int var19 = var5;
                        C315 var13 = var12[var19];
                        C315 var6 = var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1557741056) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1557741056) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (305093378 ^ var23));

                            int var37 = 784889587 ^ var23;
                            throw new IOException("double");
                        }

                        var23 = 597473555 ^ var23;
                        C315 var14 = var6;
                        ProtocolVersion var15 = var14.getVersion();
                        int var16 = var15.getVersion();
                        int var20 = par0;
                        if (var16 == var20) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1077737113) {
                                var23 = 1291213726 ^ var23;
                                C315 var17 = var6;
                                return var17.getVersion();
                            }
                            break label145;
                        }

                        var23 = m1886(var23, 73431959);
                        var5 += 745006405 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1665083937) {
                            break;
                        }

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                                case 101277780:
                                    var23 ^= 1723101621;
                                case 1046750521:
                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var23) != 16366145) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var24) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var23)) {
                                            case -60704677:
                                                var23 = 1778557664 ^ var23;
                                                break;
                                            case 1453107082:
                                                var23 = m1886(var23, 1599930650);
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1401639080) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1401639080) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (190283787 ^ var23));

                                            int var32 = 1571558330 ^ var23;
                                            throw new RuntimeException("double");
                                        }

                                        var23 = 1611332990 ^ var23;
                                        continue label128;
                                    }
                                case 384517881:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 663628395) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (12035463 ^ var23));

                                    int var31 = 360859400 ^ var23;
                                    throw new IllegalAccessException("double");
                                case 1391929464:
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1665083937) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (577730845 ^ var23)) {
                        int var33 = 1439183603 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1067390768
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1166420668 ^ var23)) {
                            var33 = 1209349725 ^ var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1453107082
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (514971225 ^ var23)) {
                                var33 = 1723094036 ^ var23;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1002085891
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (2019301005 ^ var23)) {
                                    var33 = 737123578 ^ var23;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1077737113) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (2032816483 ^ var23)) {
                    int var38 = 1473545771 ^ var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1406974805
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1299816455 ^ var23)) {
                        var38 = 623165290 ^ var23;
                        throw new IOException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 338170184) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (1689887512 ^ var23));

            int var10000 = 2055724303 ^ var23;
            throw new IllegalAccessException("double");
        }
    }

    public static C164 getProtocolInfoById(int par0) {
        int var23 = 360855098 ^ 1933050182 ^ 1469713499;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1996367559) {
            label141: {
                var23 = 259947133 ^ var23;
                C315[] var1 = values();
                C315[] var3 = var1;
                C315[] var7 = var3;
                int var8 = var7.length;
                int var4 = var8;
                byte var9 = (byte)(1046364506 ^ var23);
                int var5 = var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -219018543) {
                    var23 ^= 39127;

                    label125:
                    while (true) {
                        int var10 = var5;
                        int var2 = var4;
                        if (var10 >= var2) {
                            var23 = m1886(var23, 2058739909);
                            return null;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -218706839) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -218706839) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (1247793269 ^ var23));

                            int var35 = 1665397202 ^ var23;
                            throw new RuntimeException("double");
                        }

                        var23 ^= 1143626189;
                        C315[] var11 = var3;
                        int var19 = var5;
                        C315 var12 = var11[var19];
                        C315 var6 = var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -744226301) {
                            break;
                        }

                        var23 ^= 1603887786;
                        C315 var13 = var6;
                        ProtocolVersion var14 = var13.getVersion();
                        int var15 = var14.getVersion();
                        int var20 = par0;
                        if (var15 == var20) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 795809617) {
                                var23 = 840673784 ^ var23;
                                C315 var16 = var6;
                                return var16.getInfo();
                            }
                            break label141;
                        }

                        var23 ^= 1019074280;
                        var5 += 424686595 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -897474544) {
                            break;
                        }

                        var23 = m1886(var23, 256182146);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var23) != 180946397) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var24) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var23)) {
                                case -1978613824:
                                    var23 = m1886(var23, 94068791);
                                    break;
                                case -1331061760:
                                    var23 = m1886(var23, 46941263);
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1496596872) {
                                break;
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                                    case 140856568:
                                        var23 ^= 713535042;
                                    case 241478734:
                                        continue label125;
                                    case 1076979028:
                                        break;
                                    case 1398231027:
                                    default:
                                        break label141;
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -897474544) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1086135618 ^ var23)) {
                        int var31 = 559858300 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1496596872
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (2070537739 ^ var23)) {
                            var31 = 1712763720 ^ var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -219018543
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1158983802 ^ var23)) {
                                var31 = 1748019434 ^ var23;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -744226301
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (507379333 ^ var23)) {
                                    var31 = 508503925 ^ var23;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 795809617) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (705302353 ^ var23));

            int var30 = 984999226 ^ var23;
            throw new IOException("double");
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 660195906) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1583677142 ^ var23)) {
                    int var10000 = 73947552 ^ var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1996367559
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (126768185 ^ var23)) {
                        var10000 = 1094196018 ^ var23;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    // $VF: Failed to inline enum fields
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    static {
        int var261;
        label365: {
            label364: {
                label363: {
                    label362: {
                        label361: {
                            var261 = 650063739 ^ 859485101 ^ Integer.parseInt("953852304");
                            var261 = 1603875480 ^ var261;
                            String var1 = hqhsctdjgq(m1860(), m1850(), var261);
                            byte var2 = (byte)(1925582814 ^ var261);
                            ProtocolVersion var3 = ProtocolVersion.v1_19_1;
                            C164 var4 = C401.R1_19_1;
                            C315 var0 = new C315(var3, var4);
                            R_1_19_1 = var0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == -1775206669) {
                                var261 = 2051757921 ^ var261;
                                String var41 = hqhsctdjgq(m1855(), m1850(), var261);
                                byte var110 = (byte)(143481022 ^ var261);
                                ProtocolVersion var179 = ProtocolVersion.v1_19;
                                C164 var213 = C401.R1_19;
                                C315 var5 = new C315(var179, var213);
                                R_1_19 = var5;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1147848184) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1147848184) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (838460005 ^ var261));

                                    int var306 = 1931434406 ^ var261;
                                    throw new IOException("double");
                                }

                                var261 = 970795566 ^ var261;
                                String var42 = hqhsctdjgq(m1881(), m1850(), var261);
                                byte var111 = (byte)(827355795 ^ var261);
                                ProtocolVersion var180 = ProtocolVersion.v1_18_2;
                                C164 var214 = C401.R1_18_2;
                                C315 var6 = new C315(var180, var214);
                                R1_18_2 = var6;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -1971088247) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -1971088247) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (1933361136 ^ var261));

                                    int var305 = 1818361545 ^ var261;
                                    throw new IllegalAccessException("double");
                                }

                                var261 = 1511030343 ^ var261;
                                String var43 = hqhsctdjgq(m1851(), m1850(), var261);
                                byte var112 = (byte)(1799359701 ^ var261);
                                ProtocolVersion var181 = ProtocolVersion.v1_18;
                                C164 var215 = C401.R1_18;
                                C315 var7 = new C315(var181, var215);
                                R1_18 = var7;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1509975731) {
                                    break label361;
                                }

                                var261 = 1794282509 ^ var261;
                                String var44 = hqhsctdjgq(m1863(), m1850(), var261);
                                byte var113 = (byte)(28481759 ^ var261);
                                ProtocolVersion var182 = ProtocolVersion.v1_17_1;
                                C164 var216 = C401.R1_17_1;
                                C315 var8 = new C315(var182, var216);
                                R1_17_1 = var8;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 227854040) {
                                    break label362;
                                }

                                var261 = 468382861 ^ var261;
                                String var45 = hqhsctdjgq(m1883(), m1850(), var261);
                                byte var114 = (byte)(442002515 ^ var261);
                                ProtocolVersion var183 = ProtocolVersion.v1_17;
                                C164 var217 = C401.R1_17;
                                C315 var9 = new C315(var183, var217);
                                R1_17 = var9;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -758947152) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -758947152) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (1975649314 ^ var261));

                                    int var294 = 2111081089 ^ var261;
                                    throw new RuntimeException("double");
                                }

                                var261 = 453626504 ^ var261;
                                String var46 = hqhsctdjgq(m1872(), m1850(), var261);
                                byte var115 = (byte)(22128344 ^ var261);
                                ProtocolVersion var184 = ProtocolVersion.v1_16_4;
                                C164 var218 = C401.R1_16_4;
                                C315 var10 = new C315(var184, var218);
                                R1_16_4 = var10;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 177026800) {
                                    break label361;
                                }

                                var261 = 1226191393 ^ var261;
                                String var47 = hqhsctdjgq(m1867(), m1850(), var261);
                                byte var116 = (byte)(1212650744 ^ var261);
                                ProtocolVersion var185 = ProtocolVersion.v1_16_3;
                                C164 var219 = C401.R1_16_3;
                                C315 var11 = new C315(var185, var219);
                                R1_16_3 = var11;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1111271418) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1111271418) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (1619573797 ^ var261));

                                    int var293 = 281749142 ^ var261;
                                    throw new IOException("double");
                                }

                                var261 = 1134511872 ^ var261;
                                String var48 = hqhsctdjgq(m1871(), m1850(), var261);
                                byte var117 = (byte)(198759415 ^ var261);
                                ProtocolVersion var186 = ProtocolVersion.v1_16_2;
                                C164 var220 = C401.R1_16_2;
                                C315 var12 = new C315(var186, var220);
                                R1_16_2 = var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1590075384) {
                                    break label361;
                                }

                                var261 = 72192288 ^ var261;
                                String var49 = hqhsctdjgq(m1858(), m1850(), var261);
                                byte var118 = (byte)(261440214 ^ var261);
                                ProtocolVersion var187 = ProtocolVersion.v1_16_1;
                                C164 var221 = C401.R1_16_1;
                                C315 var13 = new C315(var187, var221);
                                R1_16_1 = var13;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 2091521784) {
                                    break label363;
                                }

                                var261 = 119523769 ^ var261;
                                String var50 = hqhsctdjgq(m1875(), m1850(), var261);
                                byte var119 = (byte)(143297388 ^ var261);
                                ProtocolVersion var188 = ProtocolVersion.v1_16;
                                C164 var222 = C401.R1_16;
                                C315 var14 = new C315(var188, var222);
                                R1_16 = var14;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1146379056) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1146379056) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (1625210200 ^ var261));

                                    int var289 = 796680824 ^ var261;
                                    throw new IOException("double");
                                }

                                var261 = 447939347 ^ var261;
                                String var51 = hqhsctdjgq(m1874(), m1850(), var261);
                                byte var120 = (byte)(305760382 ^ var261);
                                ProtocolVersion var189 = ProtocolVersion.v1_15_2;
                                C164 var223 = C401.R1_15_2;
                                C315 var15 = new C315(var189, var223);
                                R1_15_2 = var15;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -1848884312) {
                                    break label363;
                                }

                                var261 = 1451143823 ^ var261;
                                String var52 = hqhsctdjgq(m1853(), m1850(), var261);
                                byte var121 = (byte)(1145518838 ^ var261);
                                ProtocolVersion var190 = ProtocolVersion.v1_15_1;
                                C164 var224 = C401.R1_15_1;
                                C315 var16 = new C315(var190, var224);
                                R1_15_1 = var16;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 574216146) {
                                    break label361;
                                }

                                var261 = 1615930601 ^ var261;
                                String var53 = hqhsctdjgq(m1865(), m1850(), var261);
                                byte var122 = (byte)(605429278 ^ var261);
                                ProtocolVersion var191 = ProtocolVersion.v1_15;
                                C164 var225 = C401.R1_15;
                                C315 var17 = new C315(var191, var225);
                                R1_15 = var17;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 548466841) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 548466841) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (932269913 ^ var261));

                                    int var288 = 1270249193 ^ var261;
                                    throw new RuntimeException("double");
                                }

                                var261 = 505504914 ^ var261;
                                String var54 = hqhsctdjgq(m1877(), m1850(), var261);
                                byte var123 = (byte)(976714383 ^ var261);
                                ProtocolVersion var192 = ProtocolVersion.v1_14_4;
                                C164 var226 = C401.R1_14_4;
                                C315 var18 = new C315(var192, var226);
                                R1_14_4 = var18;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == -776219639) {
                                    var261 = 1268305342 ^ var261;
                                    String var55 = hqhsctdjgq(m1873(), m1850(), var261);
                                    byte var124 = (byte)(1907341104 ^ var261);
                                    ProtocolVersion var193 = ProtocolVersion.v1_14_3;
                                    C164 var227 = C401.R1_14_3;
                                    C315 var19 = new C315(var193, var227);
                                    R1_14_3 = var19;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -1921140229) {
                                        break label364;
                                    }

                                    var261 ^= 1474589469;
                                    String var56 = hqhsctdjgq(m1878(), m1850(), var261);
                                    byte var125 = (byte)(642499634 ^ var261);
                                    ProtocolVersion var194 = ProtocolVersion.v1_14_2;
                                    C164 var228 = C401.R1_14_2;
                                    C315 var20 = new C315(var194, var228);
                                    R1_14_2 = var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 845029649) {
                                        break label364;
                                    }

                                    var261 ^= 113353217;
                                    String var57 = hqhsctdjgq(m1854(), m1850(), var261);
                                    byte var126 = (byte)(545941042 ^ var261);
                                    ProtocolVersion var195 = ProtocolVersion.v1_14_1;
                                    C164 var229 = C401.R1_14_1;
                                    C315 var21 = new C315(var195, var229);
                                    R1_14_1 = var21;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 72560921) {
                                        break label364;
                                    }

                                    var261 = 378023896 ^ var261;
                                    String var58 = hqhsctdjgq(m1856(), m1850(), var261);
                                    byte var127 = (byte)(906119657 ^ var261);
                                    ProtocolVersion var196 = ProtocolVersion.v1_14;
                                    C164 var230 = C401.R1_14;
                                    C315 var22 = new C315(var196, var230);
                                    R1_14 = var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -1340977191) {
                                        break label365;
                                    }

                                    var261 = 409733293 ^ var261;
                                    String var59 = hqhsctdjgq(m1859(), m1850(), var261);
                                    byte var128 = (byte)(778977605 ^ var261);
                                    ProtocolVersion var197 = ProtocolVersion.v1_13_2;
                                    C164 var231 = C401.R1_13_2;
                                    C315 var23 = new C315(var197, var231);
                                    R1_13_2 = var23;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1936853681) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1936853681) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (534661387 ^ var261));

                                        int var281 = 631077589 ^ var261;
                                        throw new IOException("double");
                                    }

                                    var261 = 40267523 ^ var261;
                                    String var60 = hqhsctdjgq(m1870(), m1850(), var261);
                                    byte var129 = (byte)(738733633 ^ var261);
                                    ProtocolVersion var198 = ProtocolVersion.v1_13_1;
                                    C164 var232 = C401.R1_13_1;
                                    C315 var24 = new C315(var198, var232);
                                    R1_13_1 = var24;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == 1614901929) {
                                        var261 ^= 1973789464;
                                        String var61 = hqhsctdjgq(m1869(), m1850(), var261);
                                        byte var130 = (byte)(1504546136 ^ var261);
                                        ProtocolVersion var199 = ProtocolVersion.v1_13;
                                        C164 var233 = C401.R1_13;
                                        C315 var25 = new C315(var199, var233);
                                        R1_13 = var25;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == -848532886) {
                                            var261 = 1079175394 ^ var261;
                                            String var62 = hqhsctdjgq(m1885(), m1850(), var261);
                                            byte var131 = (byte)(436168121 ^ var261);
                                            ProtocolVersion var200 = ProtocolVersion.v1_12_2;
                                            C164 var234 = C401.R1_12_2;
                                            C315 var26 = new C315(var200, var234);
                                            R1_12_2 = var26;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -805622408) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -805622408) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (1553851659 ^ var261)
                                                );

                                                int var280 = 549844040 ^ var261;
                                                throw new IOException("double");
                                            }

                                            var261 = 1567911013 ^ var261;
                                            String var63 = hqhsctdjgq(m1882(), m1850(), var261);
                                            byte var132 = (byte)(1149962717 ^ var261);
                                            ProtocolVersion var201 = ProtocolVersion.v1_12_1;
                                            C164 var235 = C401.R1_12_1;
                                            C315 var27 = new C315(var201, var235);
                                            R1_12_1 = var27;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 609766994) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 609766994) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (1717917382 ^ var261)
                                                );

                                                int var279 = 1719195345 ^ var261;
                                                throw new RuntimeException("double");
                                            }

                                            var261 = 704144260 ^ var261;
                                            String var64 = hqhsctdjgq(m1864(), m1850(), var261);
                                            byte var133 = (byte)(1836280406 ^ var261);
                                            ProtocolVersion var202 = ProtocolVersion.v1_12;
                                            C164 var236 = C401.R1_12;
                                            C315 var28 = new C315(var202, var236);
                                            R1_12 = var28;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1805341299) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1805341299) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (447828574 ^ var261)
                                                );

                                                int var278 = 443981490 ^ var261;
                                                throw new IllegalAccessException("double");
                                            }

                                            var261 = 1846932001 ^ var261;
                                            String var65 = hqhsctdjgq(m1861(), m1850(), var261);
                                            byte var134 = (byte)(57055350 ^ var261);
                                            ProtocolVersion var203 = ProtocolVersion.v1_11_1;
                                            C164 var237 = C401.R1_11_1;
                                            C315 var29 = new C315(var203, var237);
                                            R1_11_1 = var29;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 456442744) {
                                                break label365;
                                            }

                                            var261 = 652063497 ^ var261;
                                            String var66 = hqhsctdjgq(m1876(), m1850(), var261);
                                            byte var135 = (byte)(633023356 ^ var261);
                                            ProtocolVersion var204 = ProtocolVersion.v1_11;
                                            C164 var238 = C401.R1_11;
                                            C315 var30 = new C315(var204, var238);
                                            R1_11 = var30;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 769219377) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 769219377) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (653379221 ^ var261)
                                                );

                                                int var277 = 1973216999 ^ var261;
                                                throw new IOException("double");
                                            }

                                            var261 = 1224844067 ^ var261;
                                            String var67 = hqhsctdjgq(m1857(), m1850(), var261);
                                            byte var136 = (byte)(1824163934 ^ var261);
                                            ProtocolVersion var205 = ProtocolVersion.v1_10;
                                            C164 var239 = C401.R1_10;
                                            C315 var31 = new C315(var205, var239);
                                            R1_10 = var31;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 1708409387) {
                                                break label364;
                                            }

                                            var261 = 1890062486 ^ var261;
                                            String var68 = hqhsctdjgq(m1879(), m1850(), var261);
                                            byte var137 = (byte)(470980815 ^ var261);
                                            ProtocolVersion var206 = ProtocolVersion.v1_9_3;
                                            C164 var240 = C401.R1_9_3;
                                            C315 var32 = new C315(var206, var240);
                                            R1_9_3 = var32;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -527120744) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -527120744) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (1373760520 ^ var261)
                                                );

                                                int var276 = 1882085621 ^ var261;
                                                throw new IllegalAccessException("double");
                                            }

                                            var261 = 24863099 ^ var261;
                                            String var69 = hqhsctdjgq(m1868(), m1850(), var261);
                                            byte var138 = (byte)(493484469 ^ var261);
                                            ProtocolVersion var207 = ProtocolVersion.v1_9_2;
                                            C164 var241 = C401.R1_9_2;
                                            C315 var33 = new C315(var207, var241);
                                            R1_9_2 = var33;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -347091648) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -347091648) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != (422192904 ^ var261)
                                                );

                                                int var275 = 1144274467 ^ var261;
                                                throw new IllegalAccessException("double");
                                            }

                                            var261 = 761347023 ^ var261;
                                            String var70 = hqhsctdjgq(m1884(), m1850(), var261);
                                            byte var139 = (byte)(805880441 ^ var261);
                                            ProtocolVersion var208 = ProtocolVersion.v1_9_1;
                                            C164 var242 = C401.R1_9_1;
                                            C315 var34 = new C315(var208, var242);
                                            R1_9_1 = var34;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == -2142891207) {
                                                var261 = 800640837 ^ var261;
                                                String var71 = hqhsctdjgq(m1862(), m1850(), var261);
                                                byte var140 = (byte)(531631421 ^ var261);
                                                ProtocolVersion var209 = ProtocolVersion.v1_9;
                                                C164 var243 = C401.R1_9;
                                                C315 var35 = new C315(var209, var243);
                                                R1_9 = var35;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -41916144) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -41916144) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var261)
                                                            != (1426592912 ^ var261)
                                                    );

                                                    int var274 = 64439484 ^ var261;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var261 = 1533698612 ^ var261;
                                                String var72 = hqhsctdjgq(m1880(), m1850(), var261);
                                                byte var141 = (byte)(1155166006 ^ var261);
                                                ProtocolVersion var210 = ProtocolVersion.v1_8;
                                                C164 var244 = C401.R1_8;
                                                C315 var36 = new C315(var210, var244);
                                                R1_8 = var36;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 651393202) {
                                                    break label363;
                                                }

                                                var261 = 504332881 ^ var261;
                                                String var73 = hqhsctdjgq(m1866(), m1850(), var261);
                                                byte var142 = (byte)(1523969382 ^ var261);
                                                ProtocolVersion var211 = ProtocolVersion.v1_7_6;
                                                C164 var245 = C401.R1_7_6;
                                                C315 var37 = new C315(var211, var245);
                                                R1_7_6 = var37;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -693147078) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -693147078) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var261)
                                                            != (2056825199 ^ var261)
                                                    );

                                                    int var273 = 2051395903 ^ var261;
                                                    throw new RuntimeException("double");
                                                }

                                                var261 = 1109012292 ^ var261;
                                                String var74 = hqhsctdjgq(m1852(), m1850(), var261);
                                                byte var143 = (byte)(416268833 ^ var261);
                                                ProtocolVersion var212 = ProtocolVersion.v1_7_1;
                                                C164 var246 = C401.R1_7;
                                                C315 var38 = new C315(var212, var246);
                                                R1_7 = var38;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == -964816872) {
                                                    var261 = 919959704 ^ var261;
                                                    byte var39 = (byte)(773503672 ^ var261);
                                                    C315[] var40 = new C315[var39];
                                                    byte var75 = (byte)(773503643 ^ var261);
                                                    C315 var144 = R_1_19_1;
                                                    var40[var75] = var144;
                                                    byte var76 = (byte)(773503642 ^ var261);
                                                    C315 var145 = R_1_19;
                                                    var40[var76] = var145;
                                                    byte var77 = (byte)(773503641 ^ var261);
                                                    C315 var146 = R1_18_2;
                                                    var40[var77] = var146;
                                                    byte var78 = (byte)(773503640 ^ var261);
                                                    C315 var147 = R1_18;
                                                    var40[var78] = var147;
                                                    byte var79 = (byte)(773503647 ^ var261);
                                                    C315 var148 = R1_17_1;
                                                    var40[var79] = var148;
                                                    byte var80 = (byte)(773503646 ^ var261);
                                                    C315 var149 = R1_17;
                                                    var40[var80] = var149;
                                                    byte var81 = (byte)(773503645 ^ var261);
                                                    C315 var150 = R1_16_4;
                                                    var40[var81] = var150;
                                                    byte var82 = (byte)(773503644 ^ var261);
                                                    C315 var151 = R1_16_3;
                                                    var40[var82] = var151;
                                                    byte var83 = (byte)(773503635 ^ var261);
                                                    C315 var152 = R1_16_2;
                                                    var40[var83] = var152;
                                                    byte var84 = (byte)(773503634 ^ var261);
                                                    C315 var153 = R1_16_1;
                                                    var40[var84] = var153;
                                                    byte var85 = (byte)(773503633 ^ var261);
                                                    C315 var154 = R1_16;
                                                    var40[var85] = var154;
                                                    byte var86 = (byte)(773503632 ^ var261);
                                                    C315 var155 = R1_15_2;
                                                    var40[var86] = var155;
                                                    byte var87 = (byte)(773503639 ^ var261);
                                                    C315 var156 = R1_15_1;
                                                    var40[var87] = var156;
                                                    byte var88 = (byte)(773503638 ^ var261);
                                                    C315 var157 = R1_15;
                                                    var40[var88] = var157;
                                                    byte var89 = (byte)(773503637 ^ var261);
                                                    C315 var158 = R1_14_4;
                                                    var40[var89] = var158;
                                                    byte var90 = (byte)(773503636 ^ var261);
                                                    C315 var159 = R1_14_3;
                                                    var40[var90] = var159;
                                                    byte var91 = (byte)(773503627 ^ var261);
                                                    C315 var160 = R1_14_2;
                                                    var40[var91] = var160;
                                                    byte var92 = (byte)(773503626 ^ var261);
                                                    C315 var161 = R1_14_1;
                                                    var40[var92] = var161;
                                                    byte var93 = (byte)(773503625 ^ var261);
                                                    C315 var162 = R1_14;
                                                    var40[var93] = var162;
                                                    byte var94 = (byte)(773503624 ^ var261);
                                                    C315 var163 = R1_13_2;
                                                    var40[var94] = var163;
                                                    byte var95 = (byte)(773503631 ^ var261);
                                                    C315 var164 = R1_13_1;
                                                    var40[var95] = var164;
                                                    byte var96 = (byte)(773503630 ^ var261);
                                                    C315 var165 = R1_13;
                                                    var40[var96] = var165;
                                                    byte var97 = (byte)(773503629 ^ var261);
                                                    C315 var166 = R1_12_2;
                                                    var40[var97] = var166;
                                                    byte var98 = (byte)(773503628 ^ var261);
                                                    C315 var167 = R1_12_1;
                                                    var40[var98] = var167;
                                                    byte var99 = (byte)(773503619 ^ var261);
                                                    C315 var168 = R1_12;
                                                    var40[var99] = var168;
                                                    byte var100 = (byte)(773503618 ^ var261);
                                                    C315 var169 = R1_11_1;
                                                    var40[var100] = var169;
                                                    byte var101 = (byte)(773503617 ^ var261);
                                                    C315 var170 = R1_11;
                                                    var40[var101] = var170;
                                                    byte var102 = (byte)(773503616 ^ var261);
                                                    C315 var171 = R1_10;
                                                    var40[var102] = var171;
                                                    byte var103 = (byte)(773503623 ^ var261);
                                                    C315 var172 = R1_9_3;
                                                    var40[var103] = var172;
                                                    byte var104 = (byte)(773503622 ^ var261);
                                                    C315 var173 = R1_9_2;
                                                    var40[var104] = var173;
                                                    byte var105 = (byte)(773503621 ^ var261);
                                                    C315 var174 = R1_9_1;
                                                    var40[var105] = var174;
                                                    byte var106 = (byte)(773503620 ^ var261);
                                                    C315 var175 = R1_9;
                                                    var40[var106] = var175;
                                                    byte var107 = (byte)(773503675 ^ var261);
                                                    C315 var176 = R1_8;
                                                    var40[var107] = var176;
                                                    byte var108 = (byte)(773503674 ^ var261);
                                                    C315 var177 = R1_7_6;
                                                    var40[var108] = var177;
                                                    byte var109 = (byte)(773503673 ^ var261);
                                                    C315 var178 = R1_7;
                                                    var40[var109] = var178;
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                    break label362;
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -776219639) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (1983476375 ^ var261)) {
                                    int var10000 = 1692360604 ^ var261;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == -1775206669
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (596247030 ^ var261)) {
                                        var10000 = 954009328 ^ var261;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 177026800) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (226424382 ^ var261)) {
                                int var301 = 188597307 ^ var261;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == 1590075384
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (1673378648 ^ var261)) {
                                    var301 = 26334404 ^ var261;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == 574216146
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (1286587300 ^ var261)) {
                                        var301 = 693515464 ^ var261;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == 1509975731
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (322433512 ^ var261)) {
                                            var301 = 968118545 ^ var261;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != -2142891207) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (1311261692 ^ var261)) {
                            int var295 = 1945634753 ^ var261;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == 227854040
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (391592823 ^ var261)) {
                                var295 = 2085856875 ^ var261;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == 1893061849
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (1072253879 ^ var261)) {
                                    var295 = 1892650398 ^ var261;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == -964816872
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (1133738169 ^ var261)) {
                                        var295 = 144945044 ^ var261;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == 1614901929
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (222861366 ^ var261)) {
                                            var295 = 893301309 ^ var261;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == -848532886
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (1649689726 ^ var261)) {
                                                var295 = 435193272 ^ var261;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 651393202) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (228651181 ^ var261)) {
                        int var290 = 754103821 ^ var261;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == -1848884312
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (633594520 ^ var261)) {
                            var290 = 1092244702 ^ var261;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == 2091521784
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (1185957150 ^ var261)) {
                                var290 = 465068944 ^ var261;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 845029649) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (956812848 ^ var261)) {
                    int var284 = 1591857811 ^ var261;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == -1921140229
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (713969482 ^ var261)) {
                        var284 = 759394498 ^ var261;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == 1708409387
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (504154501 ^ var261)) {
                            var284 = 2013863736 ^ var261;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == 72560921
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (49578134 ^ var261)) {
                                var284 = 565200896 ^ var261;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) != 456442744) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (125678785 ^ var261)) {
                int var282 = 539063395 ^ var261;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == -1340977191
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var261) == (595086305 ^ var261)) {
                    var282 = 1629640587 ^ var261;
                    throw new IOException("double");
                }
            }
        }
    }

    public static String hqhsctdjgq(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1850() {
        return new byte[]{
            81,
            92,
            6,
            69,
            127,
            110,
            30,
            97,
            11,
            89,
            94,
            73,
            4,
            89,
            127,
            29,
            92,
            24,
            92,
            90,
            39,
            61,
            110,
            67,
            114,
            23,
            27,
            113,
            115,
            35,
            86,
            86,
            91,
            107,
            51,
            35,
            8,
            28,
            61,
            96,
            26,
            125,
            33,
            105,
            82,
            69,
            96,
            40,
            64,
            67,
            68,
            96,
            92,
            2,
            37,
            64,
            65,
            67,
            63,
            105,
            56,
            45,
            67,
            15,
            22,
            10,
            24,
            58,
            20,
            20,
            33,
            119,
            41
        };
    }

    private static byte[] m1851() {
        return new byte[]{-98, -108, 63, 46, 76, 106, 39, 9, 59, 90, 111, 70};
    }

    private static byte[] m1852() {
        return new byte[]{-101, -110, 48, 37, 73, 103, 38, 14, 56, 90};
    }

    private static byte[] m1853() {
        return new byte[]{-98, -110, 50, 34, 74, 110, 38, 6, 63, 90, 111, 77, 48, 51, 74, 29};
    }

    private static byte[] m1854() {
        return new byte[]{-102, -105, 51, 46, 75, 110, 46, 12, 60, 93, 106, 72, 61, 50, 78, 28};
    }

    private static byte[] m1855() {
        return new byte[]{-98, -105, 53, 35, 71, 0, 46, 98, 56, 55, 106, 75, 48, 88};
    }

    private static byte[] m1856() {
        return new byte[]{-106, -109, 48, 38, 78, 102, 40, 9, 62, 81, 110, 75};
    }

    private static byte[] m1857() {
        return new byte[]{-98, -101, 52, 35, 78, 105, 45, 7, 59, 81, 111, 65};
    }

    private static byte[] m1858() {
        return new byte[]{-99, -107, 55, 35, 75, 111, 44, 12, 56, 90, 104, 78, 48, 50, 79, 30};
    }

    private static byte[] m1859() {
        return new byte[]{-104, -108, 62, 46, 72, 104, 40, 12, 57, 95, 105, 66, 61, 49, 72, 25};
    }

    private static byte[] m1860() {
        return new byte[]{-98, -102, 52, 34, 74, 9, 44, 104, 58, 50, 111, 65, 54, 85, 74, 122, 110, 17};
    }

    private static byte[] m1861() {
        return new byte[]{-102, -108, 54, 34, 74, 108, 42, 13, 62, 95, 110, 77, 49, 53, 75, 31};
    }

    private static byte[] m1862() {
        return new byte[]{-102, -112, 55, 33, 76, 110, 45, 7, 63, 85};
    }

    private static byte[] m1863() {
        return new byte[]{-99, -101, 50, 47, 78, 104, 43, 11, 57, 80, 106, 70, 53, 49, 74, 25};
    }

    private static byte[] m1864() {
        return new byte[]{-98, -101, 53, 33, 77, 103, 46, 13, 50, 80, 111, 67};
    }

    private static byte[] m1865() {
        return new byte[]{-103, -109, 51, 35, 77, 102, 44, 8, 60, 94, 110, 73};
    }

    private static byte[] m1866() {
        return new byte[]{-98, -106, 52, 36, 70, 105, 39, 13, 62, 95, 111, 35, 54, 92};
    }

    private static byte[] m1867() {
        return new byte[]{-98, -111, 55, 37, 73, 106, 46, 9, 62, 89, 111, 77, 53, 52, 73, 27};
    }

    private static byte[] m1868() {
        return new byte[]{-101, -102, 53, 35, 71, 107, 42, 11, 61, 84, 103, 37, 48, 83};
    }

    private static byte[] m1869() {
        return new byte[]{-98, -106, 54, 35, 74, 107, 40, 15, 57, 93, 111, 79};
    }

    private static byte[] m1870() {
        return new byte[]{-104, -112, 62, 32, 76, 108, 40, 11, 56, 95, 109, 66, 51, 53, 76, 26};
    }

    private static byte[] m1871() {
        return new byte[]{-98, -102, 62, 32, 74, 102, 42, 12, 56, 89, 103, 71, 51, 51, 70, 27};
    }

    private static byte[] m1872() {
        return new byte[]{-99, -111, 55, 37, 71, 108, 43, 14, 57, 90, 111, 77, 60, 53, 74, 25};
    }

    private static byte[] m1873() {
        return new byte[]{-98, -102, 54, 32, 76, 107, 47, 15, 58, 81, 111, 68, 52, 49, 76, 26};
    }

    private static byte[] m1874() {
        return new byte[]{-100, -109, 51, 32, 73, 111, 45, 9, 56, 91, 110, 73, 51, 48, 79, 28};
    }

    private static byte[] m1875() {
        return new byte[]{-98, -105, 53, 37, 70, 104, 45, 6, 57, 89, 106, 76};
    }

    private static byte[] m1876() {
        return new byte[]{-103, -112, 53, 39, 77, 108, 45, 13, 63, 94, 109, 75};
    }

    private static byte[] m1877() {
        return new byte[]{-106, -108, 48, 32, 78, 107, 45, 8, 50, 81, 105, 75, 51, 55, 75, 26};
    }

    private static byte[] m1878() {
        return new byte[]{-103, -105, 52, 35, 70, 102, 40, 15, 51, 94, 106, 79, 48, 63, 70, 25};
    }

    private static byte[] m1879() {
        return new byte[]{-101, -108, 54, 46, 71, 111, 38, 15, 50, 84, 105, 38, 61, 82};
    }

    private static byte[] m1880() {
        return new byte[]{-98, -110, 51, 34, 78, 105, 43, 7, 60, 85};
    }

    private static byte[] m1881() {
        return new byte[]{-105, -111, 49, 36, 74, 106, 41, 7, 56, 80, 108, 70, 55, 51, 74, 24};
    }

    private static byte[] m1882() {
        return new byte[]{-98, -110, 50, 46, 70, 105, 44, 8, 50, 80, 111, 74, 48, 63, 70, 26};
    }

    private static byte[] m1883() {
        return new byte[]{-101, -105, 52, 39, 79, 109, 43, 15, 51, 92, 106, 76};
    }

    private static byte[] m1884() {
        return new byte[]{-105, -109, 51, 47, 71, 111, 42, 12, 56, 88, 110, 35, 60, 80};
    }

    private static byte[] m1885() {
        return new byte[]{-101, -112, 48, 38, 73, 103, 47, 15, 58, 92, 109, 77, 53, 48, 71, 30};
    }

    private static int m1886(int par0, int par1) {
        return par1 ^ par0;
    }
}
