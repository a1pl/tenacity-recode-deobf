package dev.tenacity.utils.player;

import dev.tenacity.utils.server.PacketUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class SlotSelector {
    public static final int AUTO_TOOL = 20;
    public static final int MOVEMENT = 60;
    public static final int COMBAT = 70;
    public static final int PLACEMENT = 80;
    public static final int ACTION = 100;
    private static final Minecraft f2887;
    private static final List<SlotSelector.Lease> f2888;
    private static int f2889;
    private static int f2890;
    private static int f2891;
    private static int f2892;
    private transient int f2893;
    private static byte[] f2894 = m3018();
    private static String[] f2895 = new String[19];

    private SlotSelector() {
        super();
        int var4 = 1844955996 ^ 522022313;
        
        
        var4 = m3021(var4, 1291980564);
        var4 = 1195451613 ^ 558614016 ^ Integer.parseInt("1508002620");
        this.f2893 = 190404784 ^ f2892;
        var4 = m3021(var4, 1524832861);
    }

    public static SlotSelector.Lease selectVisible(Object par0, int par1, int par2) {
        int var10 = 1509931550 ^ 1045360024 ^ 37850218;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 797368163) {
            var10 = 1656237974 ^ var10;
            Object var3 = par0;
            int var4 = par1;
            SlotSelector.Mode var5 = SlotSelector.Mode.VISIBLE;
            int var6 = par2;
            return m3012(var3, var4, var5, var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 797368163) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1560233794 ^ var10)) {
                int var10000 = 903669451 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 977773520
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1449754514 ^ var10)) {
                    var10000 = 309228279 ^ var10;
                    throw new RuntimeException();
                }
            }
        }
    }

    public static SlotSelector.Lease selectSilent(Object par0, int par1, int par2) {
        int var10 = 186453633 ^ 1235181010 ^ 37850218;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 102693322) {
            var10 = 785534548 ^ var10;
            Object var3 = par0;
            int var4 = par1;
            SlotSelector.Mode var5 = SlotSelector.Mode.SILENT;
            int var6 = par2;
            return m3012(var3, var4, var5, var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1888258923) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (769781727 ^ var10)) {
                int var10000 = 1972555713 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 102693322
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (65474614 ^ var10)) {
                    var10000 = 948848088 ^ var10;
                    throw new IOException();
                }
            }
        }
    }

    private static SlotSelector.Lease m3012(Object par0, int par1, SlotSelector.Mode par2, int par3) {
        int var60;
        label357: {
            label356: {
                label390: {
                    label370: {
                        var60 = 966950055 ^ 1827363771 ^ 37850218;
                        label317:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == -1203414094) {
                            var60 ^= 1532498515;
                            Object var4 = par0;
                            if (var4 == null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == 1652934952) {
                                    var60 = 1874395600 ^ var60;
                                    String var52 = felcmcmptf(m3019(), var60);
                                    IllegalArgumentException var42 = new IllegalArgumentException(var52);
                                    throw var42;
                                }
                                break label357;
                            }

                            label351:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var60)) {
                                    case 131885799:
                                        var60 ^= 335200230;
                                        break label351;
                                    case 438993349:
                                    default:
                                        break label370;
                                    case 1319206840:
                                        break;
                                    case 2129598799:
                                        break label351;
                                }
                            }

                            int var13 = par1;
                            m3017(var13);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -45074920) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -45074920) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != (1834882515 ^ var60));

                                int var93 = 469495112 ^ var60;
                                throw new IllegalAccessException("double");
                            }

                            var60 ^= 1106471677;
                            List var14 = f2888;
                            byte var15 = (byte)((var14.isEmpty()) ? 1 : 0);
                            if (var15 != (1582918718 ^ var60)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -221552142) {
                                    break label317;
                                }

                                var60 ^= 1726412574;
                                Minecraft var16 = f2887;
                                EntityPlayerSP var17 = var16.thePlayer;
                                if (var17 != null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -973285119) {
                                        break label356;
                                    }

                                    var60 ^= 862152491;
                                    Minecraft var18 = f2887;
                                    EntityPlayerSP var19 = var18.thePlayer;
                                    InventoryPlayer var20 = var19.inventory;
                                    int var21 = var20.currentItem;
                                    f2890 = var21;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != 1592254552) {
                                        break label317;
                                    }

                                    var60 = 1380174465 ^ var60;
                                    int var22 = f2889;
                                    int var41;
                                    if (var22 >= (1503606410 ^ var60)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -856050606) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -856050606) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != (1205636363 ^ var60));

                                            int var72 = 1764476253 ^ var60;
                                            throw new IllegalAccessException("double");
                                        }

                                        var60 = 590720090 ^ var60;
                                        var41 = f2889;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -715860349) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -715860349) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != (1594097962 ^ var60));

                                            int var10000 = 1259191611 ^ var60;
                                            throw new IOException("double");
                                        }

                                        var60 = m3021(var60, 1469321357);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var60) != 128516394) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var61) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var60)) {
                                                case -1705649768:
                                                    var60 = 748127326 ^ var60;
                                                    break;
                                                case 1777619689:
                                                    var60 = m3021(var60, 316912944);
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -18220183) {
                                            break label317;
                                        }

                                        label285:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var60)) {
                                                case 196908350:
                                                    var60 ^= 895965016;
                                                    break label285;
                                                case 500622790:
                                                    break;
                                                case 863462847:
                                                default:
                                                    break label357;
                                                case 1621642400:
                                                    break label285;
                                            }
                                        }
                                    } else {
                                        var60 = m3021(var60, 1981359742);
                                        var41 = f2890;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != 2083555233) {
                                            break label356;
                                        }

                                        var60 ^= 624720065;
                                    }

                                    f2891 = var41;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != 1439908264) {
                                        break label357;
                                    }

                                    var60 ^= 1538377869;
                                } else {
                                    label340:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var60)) {
                                            case 234030129:
                                                var60 ^= 1773419416;
                                                break label340;
                                            case 494231476:
                                                break;
                                            case 608182931:
                                            default:
                                                break label390;
                                            case 1213643015:
                                                break label340;
                                        }
                                    }
                                }
                            } else {
                                var60 ^= 257084550;
                            }

                            byte var23 = (byte)(1359716536 ^ var60);
                            int var11 = var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -2007169598) {
                                break label390;
                            }

                            var60 = 2027933648 ^ var60;

                            while (true) {
                                int var24 = var11;
                                List var5 = f2888;
                                int var43 = var5.size();
                                if (var24 >= var43) {
                                    var60 = m3021(var60, 1453063252);
                                    Object var6 = par0;
                                    int var7 = par1;
                                    SlotSelector.Mode var8 = par2;
                                    int var9 = par3;
                                    Object var10 = null;
                                    SlotSelector.Lease var25 = new SlotSelector.Lease(var6, var7, var8, var9, var10);
                                    SlotSelector.Lease var57 = var25;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -92497437) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -1271054752) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (2012645141 ^ var60)) {
                                                int var87 = 757617148 ^ var60;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == -92497437
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (1584764938 ^ var60)
                                                    )
                                                 {
                                                    var87 = 782807334 ^ var60;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    var60 = 635177047 ^ var60;
                                    List var26 = f2888;
                                    SlotSelector.Lease var44 = var57;
                                    boolean var27 = var26.add(var44);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == -727917734) {
                                        var60 ^= 853462950;
                                        m3014();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == 1114285675) {
                                            var60 = 1754795450 ^ var60;
                                            return var57;
                                        }
                                    }
                                    break label390;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != 1319336769) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != 1319336769) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != (1142608977 ^ var60));

                                    int var86 = 1751644017 ^ var60;
                                    throw new IllegalAccessException("double");
                                }

                                var60 = 524690682 ^ var60;
                                List var29 = f2888;
                                int var45 = var11;
                                Object var30 = var29.get(var45);
                                SlotSelector.Lease var31 = (SlotSelector.Lease)var30;
                                Object var32 = SlotSelector.Lease.access$000(var31);
                                Object var46 = par0;
                                if (var32 == var46) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -1265476463) {
                                        break label356;
                                    }

                                    var60 ^= 252266340;
                                    List var33 = f2888;
                                    int var47 = var11;
                                    Object var34 = var33.get(var47);
                                    SlotSelector.Lease var35 = (SlotSelector.Lease)var34;
                                    byte var48 = (byte)(966462710 ^ var60);
                                    boolean var36 = SlotSelector.Lease.access$102(var35, (var48 != 0));
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -858232911) {
                                        break label356;
                                    }

                                    var60 = 696987929 ^ var60;
                                    Object var50 = par0;
                                    int var53 = par1;
                                    SlotSelector.Mode var54 = par2;
                                    int var55 = par3;
                                    Object var56 = null;
                                    SlotSelector.Lease var37 = new SlotSelector.Lease(
                                        var50, var53, var54, var55, var56
                                    );
                                    SlotSelector.Lease var12 = var37;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -2138968200) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -2138968200) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != (30089982 ^ var60));

                                        int var81 = 1262471665 ^ var60;
                                        throw new RuntimeException("double");
                                    }

                                    var60 = 91423136 ^ var60;
                                    List var38 = f2888;
                                    int var49 = var11;
                                    SlotSelector.Lease var51 = var12;
                                    Object var39 = var38.set(var49, var51);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -1424366984) {
                                        break label370;
                                    }

                                    var60 ^= 869212328;
                                    m3014();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == 895543097) {
                                        var60 = 60739721 ^ var60;
                                        return var12;
                                    }
                                    break;
                                }

                                var60 = m3021(var60, 504449376);
                                var11 += 679674611 ^ var60;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != 1142429585) {
                                    break;
                                }

                                label299:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var60)) {
                                        case 243137847:
                                            var60 ^= 1040491838;
                                            break label299;
                                        case 302757789:
                                            break;
                                        case 1434441441:
                                        default:
                                            break label356;
                                        case 1563511583:
                                            break label299;
                                    }
                                }

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var60) != 195478428) {
                                        throw null;
                                    }

                                    throw new IllegalAccessException();
                                } catch (IllegalAccessException var62) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var60)) {
                                        case -1271054752:
                                            var60 = m3021(var60, 1206815268);
                                            break;
                                        case 1220202658:
                                            var60 = m3021(var60, 410941436);
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -1958121662) {
                                        break label357;
                                    }

                                    var60 = 2025669248 ^ var60;
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != 895543097) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (2116148642 ^ var60)) {
                                int var73 = 213188797 ^ var60;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == -221552142
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (1278894190 ^ var60)) {
                                    var73 = 1671770075 ^ var60;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == 1142429585
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (1720996517 ^ var60)) {
                                        var73 = 299400117 ^ var60;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == 1592254552
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (1896496502 ^ var60)) {
                                            var73 = 1032223961 ^ var60;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == -1203414094
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (525597167 ^ var60)) {
                                                var73 = 408231389 ^ var60;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == -18220183
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (788161779 ^ var60)) {
                                                    var73 = 1966370613 ^ var60;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == 525191083
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60)
                                                            == (152910392 ^ var60)) {
                                                        var73 = 153680190 ^ var60;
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

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -1424366984) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != (1983765400 ^ var60));

                    int var80 = 652979923 ^ var60;
                    throw new RuntimeException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != -2007169598) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (1215305814 ^ var60)) {
                        int var89 = 828655431 ^ var60;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == -727917734
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (316445496 ^ var60)) {
                            var89 = 1846986567 ^ var60;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == 1114285675
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (1335459736 ^ var60)) {
                                var89 = 1246796826 ^ var60;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == 1220202658
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (972955507 ^ var60)) {
                                    var89 = 12666048 ^ var60;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != 2083555233) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (1871697995 ^ var60)) {
                    int var82 = 1979084115 ^ var60;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == -1265476463
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (1750847269 ^ var60)) {
                        var82 = 1956349364 ^ var60;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == -858232911
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (1895588478 ^ var60)) {
                            var82 = 285077650 ^ var60;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == -973285119
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (1830268884 ^ var60)) {
                                var82 = 2121208104 ^ var60;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) != 1652934952) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (36725741 ^ var60)) {
                int var94 = 797464817 ^ var60;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == 1777619689
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (465865561 ^ var60)) {
                    var94 = 1893006851 ^ var60;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == 1439908264
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (354076300 ^ var60)) {
                        var94 = 848498631 ^ var60;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == -1958121662
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var60) == (1282105384 ^ var60)) {
                            var94 = 446967313 ^ var60;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }
    }

    public static void release(Object par0) {
        int var26;
        label195: {
            label173: {
                label182: {
                    var26 = 579940406 ^ 43740318 ^ 37850218;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 308184593) {
                        var26 = 1387831265 ^ var26;
                        List var1 = f2888;
                        int var4 = var1.size();
                        byte var2 = (byte)(1894993698 ^ var26);
                        int var5 = var4 - var2;
                        int var3 = var5;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -2019919589) {
                            break label182;
                        }

                        var26 ^= 171893218;

                        label170:
                        while (true) {
                            int var6 = var3;
                            if (var6 < (2060299969 ^ var26)) {
                                var26 = m3021(var26, 1151291480);
                                m3014();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -224922423) {
                                    var26 = 868757641 ^ var26;
                                    return;
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -224922423) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (864754790 ^ var26));

                                int var37 = 1522367380 ^ var26;
                                throw new IllegalAccessException("double");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -697469429) {
                                break label182;
                            }

                            var26 = 1691531732 ^ var26;
                            List var7 = f2888;
                            int var17 = var3;
                            Object var8 = var7.get(var17);
                            SlotSelector.Lease var9 = (SlotSelector.Lease)var8;
                            Object var10 = SlotSelector.Lease.access$000(var9);
                            Object var18 = par0;
                            if (var10 == var18) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -252135256) {
                                    break label173;
                                }

                                var26 = 1422520867 ^ var26;
                                List var11 = f2888;
                                int var19 = var3;
                                Object var12 = var11.get(var19);
                                SlotSelector.Lease var13 = (SlotSelector.Lease)var12;
                                byte var20 = (byte)(1255597366 ^ var26);
                                boolean var14 = SlotSelector.Lease.access$102(var13, (var20 != 0));
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1454844338) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1825992832) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (864630359 ^ var26)) {
                                            int var10000 = 2027452301 ^ var26;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1454844338
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1875580543 ^ var26)) {
                                                var10000 = 648402530 ^ var26;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                var26 = 1290993849 ^ var26;
                                List var15 = f2888;
                                int var21 = var3;
                                Object var16 = var15.remove(var21);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 825175160) {
                                    break label195;
                                }

                                var26 = 1424846801 ^ var26;
                            } else {
                                label150:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                        case 173810343:
                                            var26 ^= 1289198923;
                                        case 420475727:
                                            break label150;
                                        case 576723068:
                                            break;
                                        case 1090682477:
                                        default:
                                            break label173;
                                    }
                                }
                            }

                            var3 += -1388874335 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1773907214) {
                                break;
                            }

                            var26 = 1333217921 ^ var26;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var26) != 161716239) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var25) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var26)) {
                                    case -302119176:
                                        var26 = m3021(var26, 860995381);
                                        break;
                                    case 1367321899:
                                        var26 = 1153534543 ^ var26;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 2004090705) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 2004090705) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1171424394 ^ var26));

                                    int var34 = 1356802925 ^ var26;
                                    throw new IllegalAccessException("double");
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                        case 183384379:
                                            var26 ^= 1411633451;
                                        case 398627865:
                                            continue label170;
                                        case 1753130254:
                                        default:
                                            break label195;
                                        case 2006655669:
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1773907214) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1025761704 ^ var26)) {
                            int var35 = 292708462 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 308184593
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (351568742 ^ var26)) {
                                var35 = 1776543287 ^ var26;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -697469429) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (487422263 ^ var26)) {
                        int var38 = 972058528 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -302119176
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (215609225 ^ var26)) {
                            var38 = 371993408 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -2019919589
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (817442783 ^ var26)) {
                                var38 = 866055827 ^ var26;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -252135256) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (699403694 ^ var26));

            int var32 = 1028373720 ^ var26;
            throw new IOException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 825175160) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1131731415 ^ var26));

        int var33 = 931098205 ^ var26;
        throw new IOException("double");
    }

    private static void m3013(SlotSelector.Lease par0) {
        int var11 = 158125156 ^ 1433629789 ^ 37850218;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -219045222) {
            var11 = 1139157559 ^ var11;
            SlotSelector.Lease var1 = par0;
            byte var3 = SlotSelector.Lease.access$100(var1);
            if (var3 == (498605668 ^ var11)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -306121952) {
                    var11 = 1761626815 ^ var11;
                    return;
                }
            } else {
                var11 = 1321304275 ^ var11;
                SlotSelector.Lease var4 = par0;
                byte var2 = (byte)(1400479415 ^ var11);
                boolean var5 = SlotSelector.Lease.access$102(var4, (var2 != 0));
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1681066566) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1681066566) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (2113121584 ^ var11)) {
                            int var21 = 983545286 ^ var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 670329563
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (56074540 ^ var11)) {
                                var21 = 1768880864 ^ var11;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                var11 = 226292182 ^ var11;
                List var6 = f2888;
                SlotSelector.Lease var8 = par0;
                boolean var7 = var6.remove(var8);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -265585910) {
                    var11 = 1351653363 ^ var11;
                    m3014();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1957676176) {
                        var11 = 1785427401 ^ var11;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1957676176) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1000162246 ^ var11));

                    int var20 = 846188763 ^ var11;
                    throw new IllegalAccessException("double");
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1513969957) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1532308226 ^ var11)) {
                    int var17 = 787194140 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -265585910
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (733295023 ^ var11)) {
                        var17 = 554875456 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -306121952
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1647943075 ^ var11)) {
                            var17 = 570055776 ^ var11;
                            throw new IOException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -219045222) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (722788253 ^ var11));

            int var10000 = 1613925812 ^ var11;
            throw new RuntimeException("double");
        }
    }

    public static void onPacket(Packet<?> par0) {
        int var8 = 1958681324 ^ 1410989816 ^ 37850218;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 389759985) {
            var8 ^= 870925803;
            Packet var1 = par0;
            byte var2 = (byte)((var1 instanceof C09PacketHeldItemChange) ? 1 : 0);
            if (var2 == (286141845 ^ var8)) {
                var8 = 1521797789 ^ var8;
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -2005832536) {
                var8 = 1859311567 ^ var8;
                Packet var3 = par0;
                C09PacketHeldItemChange var4 = (C09PacketHeldItemChange)var3;
                int var5 = var4.getSlotId();
                f2889 = var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -18361645) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -18361645) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1972129479 ^ var8));

                    int var14 = 854824172 ^ var8;
                    throw new IllegalAccessException("double");
                }

                var8 = 879107410 ^ var8;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 389759985) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1199453784 ^ var8)) {
                int var10000 = 2140300449 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -2005832536
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1816993504 ^ var8)) {
                    var10000 = 1645127650 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1574385730
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1452723248 ^ var8)) {
                        var10000 = 1062709244 ^ var8;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static int getServerSlot() {
        int var10 = 2019111960 ^ 59729224 ^ 37850218;
        var10 = 395772508 ^ var10;
        int var0 = f2889;
        if (var0 >= (1845550950 ^ var10)) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1879505715) {
                var10 = 590944113 ^ var10;
                return f2889;
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1879505715) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1891449177 ^ var10));

            int var23 = 1397410425 ^ var10;
            throw new RuntimeException("double");
        } else {
            var10 = 1100907519 ^ var10;
            Minecraft var2 = f2887;
            EntityPlayerSP var3 = var2.thePlayer;
            if (var3 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2096293065) {
                    var10 = 1278086865 ^ var10;
                    byte var24 = (byte)(1672499784 ^ var10);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 495096387) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 495096387) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1232115139 ^ var10));

                        int var22 = 1853848540 ^ var10;
                        throw new RuntimeException("double");
                    }

                    var10 = 695961148 ^ var10;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var10) != 15376747) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var11) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var10)) {
                            case 598004979:
                                var10 = 348399533 ^ var10;
                                break;
                            case 1449042850:
                                var10 = 981166407 ^ var10;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2054821477) {
                        var10 = 964069745 ^ var10;
                        return var24;
                    }
                }
            } else {
                label115: {
                    label105:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                            case 205716726:
                                var10 ^= 1677078797;
                                break label105;
                            case 777721465:
                            default:
                                break label115;
                            case 960509357:
                                break label105;
                            case 1717617361:
                        }
                    }

                    Minecraft var4 = f2887;
                    EntityPlayerSP var5 = var4.thePlayer;
                    InventoryPlayer var6 = var5.inventory;
                    int var7 = var6.currentItem;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1665363106) {
                        var10 = 95312342 ^ var10;
                        return var7;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 2096293065) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1535780075 ^ var10)) {
                    int var10000 = 364433324 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2054821477
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1213555476 ^ var10)) {
                        var10000 = 1991869057 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1449042850
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2050628632 ^ var10)) {
                            var10000 = 1986745989 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1665363106
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1629442095 ^ var10)) {
                                var10000 = 611082946 ^ var10;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }

    public static void withSilentSlot(Object par0, int par1, int par2, Runnable par3) {
        int var21;
        label153: {
            label160: {
                var21 = 106248696 ^ 233822466 ^ 37850218;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1339778176) {
                    var21 ^= 1569951308;
                    Object var4 = par0;
                    int var5 = par1;
                    int var6 = par2;
                    SlotSelector.Lease var9 = selectSilent(var4, var5, var6);
                    SlotSelector.Lease var7 = var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1555622174) {
                        break label160;
                    }

                    var21 = 1116007600 ^ var21;

                    try {
                        Runnable var10 = par3;
                        var10.run();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1218415776) {
                            break label153;
                        }

                        var21 ^= 577653293;
                    } catch (Throwable var20) {
                        Throwable var10000 = var20;
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var21)) {
                            case -1218415776:
                                var21 = 1246650110 ^ var21;

                                Throwable var8;
                                while (true) {
                                    try {
                                        Throwable var12 = var10000;
                                        var8 = var12;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -451771246) {
                                            var21 ^= 1477920293;
                                            break;
                                        }
                                    } catch (Throwable var18) {
                                        var10000 = var18;
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var21)) {
                                            case -451771246:
                                                var21 = m3021(var21, 0);
                                                continue;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -451771246) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (629649847 ^ var21));

                                    int var25 = 335103159 ^ var21;
                                    throw new IllegalAccessException("double");
                                }

                                SlotSelector.Lease var13 = var7;
                                var13.release();
                                Throwable var14 = var8;
                                throw var14;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }
                    }

                    SlotSelector.Lease var11 = var7;
                    var11.release();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1542315511) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1542315511) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (1459780155 ^ var21));

                        int var28 = 454482542 ^ var21;
                        throw new IllegalAccessException("double");
                    }

                    var21 = 2048206757 ^ var21;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var21) != 138747678) {
                            throw null;
                        }

                        throw new RuntimeException();
                    } catch (RuntimeException var19) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var21)) {
                            case -1863031311:
                                var21 = m3021(var21, 1741586581);
                                break;
                            case 1958420258:
                                var21 = 457666511 ^ var21;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1367318182) {
                        break label160;
                    }

                    label150:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var21)) {
                            case 71979134:
                                return;
                            case 105071171:
                                var21 = 569872980 ^ var21;
                                return;
                            case 220503848:
                            default:
                                break label150;
                            case 1519086631:
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1339778176) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (919231482 ^ var21)) {
                        int var26 = 1376275797 ^ var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 631813560
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1808542073 ^ var21)) {
                            var26 = 1445227545 ^ var21;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1555622174) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (483270575 ^ var21)) {
                    int var31 = 1282051303 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1367318182
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1172582819 ^ var21)) {
                        var31 = 786764998 ^ var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1958420258
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (821211677 ^ var21)) {
                            var31 = 1220560627 ^ var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1863031311
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1810557391 ^ var21)) {
                                var31 = 2141342084 ^ var21;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1589840901) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (30578071 ^ var21)) {
                int var29 = 879687751 ^ var21;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1218415776
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (927910247 ^ var21)) {
                    var29 = 2049069828 ^ var21;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    public static void reset() {
        int var20;
        label161: {
            label160: {
                var20 = 651034974 ^ 1892509338 ^ 37850218;
                var20 = 1876873355 ^ var20;
                List var0 = f2888;
                Iterator var4 = var0.iterator();
                Iterator var2 = var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -589178583) {
                    var20 ^= 1787406711;

                    label157:
                    while (true) {
                        Iterator var5 = var2;
                        byte var6 = (byte)((var5.hasNext()) ? 1 : 0);
                        if (var6 == (1360368210 ^ var20)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                    case 219781739:
                                        var20 ^= 79514492;
                                    case 2135581747:
                                        List var12 = f2888;
                                        var12.clear();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1387869838) {
                                            var20 = 1805223427 ^ var20;
                                            byte var13 = (byte)(-1043423022 ^ var20);
                                            f2889 = var13;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -242550423) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -242550423) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1683315447 ^ var20)
                                                );

                                                int var35 = 1063377512 ^ var20;
                                                throw new RuntimeException("double");
                                            }

                                            var20 = 603199692 ^ var20;
                                            byte var14 = (byte)(-499468258 ^ var20);
                                            f2890 = var14;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -299221240) {
                                                var20 ^= 1969408062;
                                                byte var15 = (byte)(-1755811808 ^ var20);
                                                f2891 = var15;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1161592571) {
                                                    var20 = 879503828 ^ var20;
                                                    return;
                                                }
                                            }
                                        }
                                    case 1203644443:
                                    default:
                                        break label160;
                                    case 1981227097:
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -2001956206) {
                            break;
                        }

                        var20 ^= 848824644;
                        Iterator var7 = var2;
                        Object var8 = var7.next();
                        SlotSelector.Lease var9 = (SlotSelector.Lease)var8;
                        SlotSelector.Lease var3 = var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 476895411) {
                            break label160;
                        }

                        var20 ^= 1842961211;
                        SlotSelector.Lease var10 = var3;
                        byte var1 = (byte)(240435245 ^ var20);
                        boolean var11 = SlotSelector.Lease.access$102(var10, (var1 != 0));
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1923481960) {
                            break label161;
                        }

                        var20 ^= 202517825;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 305621856) {
                            break;
                        }

                        var20 = 850662154 ^ var20;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 248970263) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var19) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                case -2121553575:
                                    var20 = m3021(var20, 968123457);
                                    break;
                                case -2020084943:
                                    var20 = m3021(var20, 964161292);
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1277725520) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1277725520) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1219958024 ^ var20));

                                int var10000 = 233298751 ^ var20;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                    case 41015352:
                                        var20 ^= 1485865784;
                                        continue label157;
                                    case 773299873:
                                    default:
                                        break label161;
                                    case 1205922855:
                                        break;
                                    case 1735271062:
                                        continue label157;
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -2001956206) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1972823776 ^ var20)) {
                        int var25 = 1048007446 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -2121553575
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (569300411 ^ var20)) {
                            var25 = 1486808518 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -589178583
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (967679142 ^ var20)) {
                                var25 = 718421425 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -430100390
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1677044693 ^ var20)) {
                                    var25 = 2094895838 ^ var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 305621856
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (250462851 ^ var20)) {
                                        var25 = 1849779414 ^ var20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -2020084943
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (70879401 ^ var20)) {
                                            var25 = 423661462 ^ var20;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1387869838) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1920905636 ^ var20)) {
                    int var31 = 1608974058 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 476895411
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (984278620 ^ var20)) {
                        var31 = 1439517796 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1161592571
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (917689037 ^ var20)) {
                            var31 = 1087211924 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -299221240
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (198691289 ^ var20)) {
                                var31 = 63954715 ^ var20;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1923481960) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1698004349 ^ var20));

        int var24 = 2105643386 ^ var20;
        throw new IllegalAccessException("double");
    }

    private static void m3014() {
        int var48;
        label377: {
            label418: {
                var48 = 1930895332 ^ 684483233 ^ 37850218;
                var48 = 1048227336 ^ var48;
                Minecraft var0 = f2887;
                EntityPlayerSP var5 = var0.thePlayer;
                if (var5 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 1057159483) {
                        var48 = 584056769 ^ var48;
                        return;
                    }
                } else {
                    label392: {
                        label419: {
                            label372: {
                                label396: {
                                    var48 = m3021(var48, 1609209240);
                                    Object var6 = null;
                                    SlotSelector.Lease var2 = (SlotSelector.Lease)var6;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1068083719) {
                                        var48 = 714895524 ^ var48;
                                        List var7 = f2888;
                                        Iterator var8 = var7.iterator();
                                        Iterator var3 = var8;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1800023848) {
                                            break label396;
                                        }

                                        var48 = 552424328 ^ var48;

                                        while (true) {
                                            Iterator var9 = var3;
                                            byte var10 = (byte)((var9.hasNext()) ? 1 : 0);
                                            if (var10 == (846981523 ^ var48)) {
                                                var48 ^= 845094198;
                                                SlotSelector.Lease var11 = var2;
                                                if (var11 == null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 19375400) {
                                                        var48 = 1919878843 ^ var48;
                                                        int var19 = f2890;
                                                        if (var19 >= (1917579806 ^ var48)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1839230733
                                                                )
                                                             {
                                                                break label377;
                                                            }

                                                            var48 = 1451602700 ^ var48;
                                                            int var20 = f2890;
                                                            m3015(var20);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 645007505) {
                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                            != 645007505
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                        == (1622936181 ^ var48)) {
                                                                        int var71 = 1160526565 ^ var48;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                                == -454266568
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                                == (892990158 ^ var48)) {
                                                                            var71 = 279135178 ^ var48;
                                                                            throw new IllegalAccessException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            var48 = 1791496835 ^ var48;
                                                        } else {
                                                            var48 = 1011720591 ^ var48;
                                                        }

                                                        int var21 = f2891;
                                                        if (var21 >= (1309037457 ^ var48)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 1882365066) {
                                                                break label418;
                                                            }

                                                            var48 = 1630744750 ^ var48;
                                                            int var22 = getServerSlot();
                                                            int var35 = f2891;
                                                            if (var22 != var35) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                    != 2041256441) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                                != 2041256441
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                            != (817785389 ^ var48)
                                                                    );

                                                                    int var76 = 1310254112 ^ var48;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var48 = 1824911872 ^ var48;
                                                                int var23 = f2891;
                                                                m3016(var23);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                    != 528779770) {
                                                                    break label418;
                                                                }

                                                                var48 ^= 64222965;
                                                            } else {
                                                                var48 = m3021(var48, 1863714037);
                                                            }
                                                        } else {
                                                            label317:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var48)) {
                                                                    case 120328174:
                                                                        var48 ^= 237319259;
                                                                    case 293733187:
                                                                        break label317;
                                                                    case 1299292911:
                                                                        break;
                                                                    case 2073869225:
                                                                    default:
                                                                        break label392;
                                                                }
                                                            }
                                                        }

                                                        byte var24 = (byte)(-1076062155 ^ var48);
                                                        f2890 = var24;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 18562642) {
                                                            var48 = 1316129719 ^ var48;
                                                            byte var25 = (byte)(-240249982 ^ var48);
                                                            f2891 = var25;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 1921999848) {
                                                                var48 = 1047920792 ^ var48;
                                                                return;
                                                            }

                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                        != 1921999848
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                    != (1663062109 ^ var48)
                                                            );

                                                            int var81 = 1852114692 ^ var48;
                                                            throw new RuntimeException("double");
                                                        }

                                                        do {
                                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 18562642) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                != (475062098 ^ var48)
                                                        );

                                                        int var80 = 1723319919 ^ var48;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                    break label419;
                                                }

                                                var48 = m3021(var48, 2045006060);
                                                SlotSelector.Lease var12 = var2;
                                                SlotSelector.Mode var13 = SlotSelector.Lease.access$400(var12);
                                                SlotSelector.Mode var1 = SlotSelector.Mode.VISIBLE;
                                                if (var13 == var1) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -838524341) {
                                                        var48 = 2081438447 ^ var48;
                                                        SlotSelector.Lease var14 = var2;
                                                        int var15 = SlotSelector.Lease.access$500(var14);
                                                        m3015(var15);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 780465456) {
                                                            var48 = m3021(var48, 805560135);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var48)
                                                                    != 139033200) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var41) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var48)) {
                                                                    case -1365635319:
                                                                        var48 = m3021(var48, 1614889964);
                                                                        break;
                                                                    case -454266568:
                                                                        var48 = 1225755690 ^ var48;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                    != -1399844758) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                                != -1399844758
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                            != (117526588 ^ var48)
                                                                    );

                                                                    int var59 = 1729664133 ^ var48;
                                                                    throw new IOException("double");
                                                                }

                                                                var48 = 1842154130 ^ var48;
                                                                return;
                                                            }
                                                        }
                                                        break label396;
                                                    }
                                                } else {
                                                    var48 ^= 220003751;
                                                    int var16 = getServerSlot();
                                                    SlotSelector.Lease var33 = var2;
                                                    int var34 = SlotSelector.Lease.access$500(var33);
                                                    if (var16 == var34) {
                                                        var48 = 1283674481 ^ var48;
                                                        return;
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1495085197) {
                                                        var48 = 1350106366 ^ var48;
                                                        SlotSelector.Lease var17 = var2;
                                                        int var18 = SlotSelector.Lease.access$500(var17);
                                                        m3016(var18);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 623192193) {
                                                            var48 = 486256015 ^ var48;
                                                            return;
                                                        }
                                                        break label372;
                                                    }
                                                }
                                                break;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1814082407) {
                                                break label419;
                                            }

                                            var48 ^= 645986535;
                                            Iterator var26 = var3;
                                            Object var27 = var26.next();
                                            SlotSelector.Lease var28 = (SlotSelector.Lease)var27;
                                            SlotSelector.Lease var4 = var28;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1478980704) {
                                                break label419;
                                            }

                                            label385: {
                                                var48 = 1609499496 ^ var48;
                                                SlotSelector.Lease var29 = var2;
                                                if (var29 != null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 1486917858) {
                                                        break label396;
                                                    }

                                                    var48 = 286678918 ^ var48;
                                                    SlotSelector.Lease var30 = var4;
                                                    int var31 = SlotSelector.Lease.access$300(var30);
                                                    SlotSelector.Lease var36 = var2;
                                                    int var37 = SlotSelector.Lease.access$300(var36);
                                                    if (var31 <= var37) {
                                                        var48 = m3021(var48, 1834822976);
                                                        break label385;
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -804098862) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -804098862
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                != (1150161195 ^ var48)
                                                        );

                                                        int var10000 = 996971421 ^ var48;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    var48 = 1324104172 ^ var48;
                                                } else {
                                                    var48 = 1610245738 ^ var48;
                                                }

                                                SlotSelector.Lease var32 = var4;
                                                var2 = var32;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1485593680) {
                                                    break label419;
                                                }

                                                var48 = 598807724 ^ var48;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1157953839) {
                                                break label418;
                                            }

                                            label340:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var48)) {
                                                    case 189332729:
                                                        var48 ^= 465104586;
                                                    case 790275113:
                                                        break label340;
                                                    case 801264231:
                                                    default:
                                                        break label372;
                                                    case 923478573:
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var48) != 117477336) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var42) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var48)) {
                                                    case 1605237521:
                                                        var48 = 343458699 ^ var48;
                                                        break;
                                                    case 1732014209:
                                                        var48 = 325776121 ^ var48;
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -60037303) {
                                                    break label377;
                                                }

                                                var48 = 234263930 ^ var48;
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -2126551255) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (951223375 ^ var48)) {
                                            int var60 = 349863626 ^ var48;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 696059698
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1865338989 ^ var48)) {
                                                var60 = 1123147604 ^ var48;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1495085197
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1813612592 ^ var48)
                                                    )
                                                 {
                                                    var60 = 1413265648 ^ var48;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -838524341
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                            == (1105668741 ^ var48)) {
                                                        var60 = 1459043659 ^ var48;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1068083719
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48)
                                                                == (16387789 ^ var48)) {
                                                            var60 = 1418082221 ^ var48;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 1486917858) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (627836331 ^ var48)) {
                                        int var82 = 801207956 ^ var48;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 780465456
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (2070602291 ^ var48)) {
                                            var82 = 874581275 ^ var48;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1800023848
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1879400431 ^ var48)) {
                                                var82 = 708866757 ^ var48;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 1605237521
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (331322923 ^ var48)) {
                                                    var82 = 1264103123 ^ var48;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 623192193) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != (1651142532 ^ var48));

                            int var65 = 1540985627 ^ var48;
                            throw new IOException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -1478980704) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (640542628 ^ var48)) {
                                int var66 = 1918789932 ^ var48;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 19375400
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1010116555 ^ var48)) {
                                    var66 = 609958873 ^ var48;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1814082407
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (925640304 ^ var48)) {
                                        var66 = 827839686 ^ var48;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1365635319
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1718928906 ^ var48)) {
                                            var66 = 906264516 ^ var48;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1485593680
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1497584061 ^ var48)) {
                                                var66 = 308185233 ^ var48;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 1057159483) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != (2031850654 ^ var48));

                int var86 = 228535422 ^ var48;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != 1882365066) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1130267312 ^ var48)) {
                    int var77 = 701849598 ^ var48;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 528779770
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1837554475 ^ var48)) {
                        var77 = 293296847 ^ var48;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1157953839
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (1686635552 ^ var48)) {
                            var77 = 1593535451 ^ var48;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) != -60037303) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (777476562 ^ var48)) {
                int var73 = 1828109129 ^ var48;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == 1732014209
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (346093732 ^ var48)) {
                    var73 = 629355149 ^ var48;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == -1839230733
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var48) == (552919657 ^ var48)) {
                        var73 = 185011114 ^ var48;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    private static void m3015(int par0) {
        int var21;
        label141: {
            label131: {
                label130: {
                    var21 = 295069764 ^ 1169871925 ^ 37850218;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1284931366) {
                        var21 ^= 1863744593;
                        Minecraft var1 = f2887;
                        EntityPlayerSP var3 = var1.thePlayer;
                        InventoryPlayer var4 = var3.inventory;
                        int var5 = var4.currentItem;
                        int var2 = par0;
                        if (var5 == var2) {
                            var21 = m3021(var21, 489731289);
                            int var13 = getServerSlot();
                            int var16 = par0;
                            if (var13 == var16) {
                                var21 = m3021(var21, 292606935);
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 576701593) {
                                var21 = 634178606 ^ var21;
                                int var14 = par0;
                                m3016(var14);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 205104616) {
                                    var21 = 884744185 ^ var21;
                                    return;
                                }
                                break label131;
                            }
                            break label130;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -874880431) {
                            var21 ^= 1946031796;
                            Minecraft var6 = f2887;
                            EntityPlayerSP var7 = var6.thePlayer;
                            InventoryPlayer var8 = var7.inventory;
                            int var15 = par0;
                            var8.currentItem = var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1412093938) {
                                var21 = 1820572012 ^ var21;
                                Minecraft var9 = f2887;
                                PlayerControllerMP var10 = var9.playerController;
                                if (var10 == null) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var21)) {
                                            case 162365164:
                                                var21 = 322816214 ^ var21;
                                                return;
                                            case 170879395:
                                                return;
                                            case 1297603956:
                                                break;
                                            case 1827213123:
                                            default:
                                                break label131;
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 808918161) {
                                    break label141;
                                }

                                var21 ^= 426623612;
                                Minecraft var11 = f2887;
                                PlayerControllerMP var12 = var11.playerController;
                                var12.callSyncCurrentPlayItem();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -78049423) {
                                    break label141;
                                }

                                var21 = m3021(var21, 1402853736);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var21) != 52358517) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var20) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var21)) {
                                        case -1395823160:
                                            var21 = m3021(var21, 1477482154);
                                            break;
                                        case 1740096563:
                                            var21 = 562021269 ^ var21;
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1816778906) {
                                    var21 = 2024935511 ^ var21;
                                    return;
                                }
                                break label130;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1284931366) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (448602043 ^ var21)) {
                            int var10000 = 442311606 ^ var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -874880431
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1332167225 ^ var21)) {
                                var10000 = 468161113 ^ var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1412093938
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1816910344 ^ var21)) {
                                    var10000 = 706482044 ^ var21;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1816778906) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (650431389 ^ var21)) {
                        int var32 = 1325004710 ^ var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 576701593
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1042947796 ^ var21)) {
                            var32 = 1396505686 ^ var21;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 205104616) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (562634915 ^ var21));

            int var34 = 1268296349 ^ var21;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -78049423) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1702421185 ^ var21)) {
                int var30 = 665558966 ^ var21;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 808918161
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (2073981003 ^ var21)) {
                    var30 = 1123694059 ^ var21;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    private static void m3016(int par0) {
        int var5 = 613520531 ^ 1467467630 ^ 37850218;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1925251909) {
            var5 ^= 324192090;
            int var2 = par0;
            C09PacketHeldItemChange var1 = new C09PacketHeldItemChange(var2);
            PacketUtils.sendPacket(var1);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 396936811) {
                var5 = 1363899566 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1925251909) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (392351536 ^ var5)) {
                int var10000 = 1000981600 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1644993767
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1931462623 ^ var5)) {
                    var10000 = 221041250 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 396936811
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (638413667 ^ var5)) {
                        var10000 = 941821875 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    private static void m3017(int par0) {
        int var15;
        label65: {
            var15 = 341881015 ^ 256406666 ^ 37850218;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -884325704) {
                var15 ^= 625458873;
                int var1 = par0;
                if (var1 < (1009710830 ^ var15)) {
                    var15 = 668946615 ^ var15;
                    break label65;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -512247951) {
                    var15 ^= 1272284972;
                    int var4 = par0;
                    byte var2 = (byte)(2012967370 ^ var15);
                    if (var4 > var2) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1076130285) {
                            var15 = 1812649883 ^ var15;
                            break label65;
                        }
                    } else {
                        label57:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                                case 142039964:
                                    var15 = 6752136 ^ var15;
                                    return;
                                case 433178563:
                                default:
                                    break label57;
                                case 788385796:
                                    break;
                                case 1482809523:
                                    return;
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1125928365) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (485005095 ^ var15)) {
                    int var10000 = 558832531 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1076130285
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (821044417 ^ var15)) {
                        var10000 = 977340811 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -512247951
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (989242485 ^ var15)) {
                            var10000 = 1571988128 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -884325704
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1061096150 ^ var15)) {
                                var10000 = 408772503 ^ var15;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        StringBuilder var3 = new StringBuilder();
        String var9 = felcmcmptf(m3020(), var15);
        StringBuilder var6 = var3.append(var9);
        int var10 = par0;
        StringBuilder var7 = var6.append(var10);
        String var8 = var7.toString();
        IllegalArgumentException var5 = new IllegalArgumentException(var8);
        throw var5;
    }

    static {
        f2895[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2895[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f2895[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f2895[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f2895[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f2895[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f2895[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f2895[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f2895[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f2895[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f2895[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2895[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2895[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f2895[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f2895[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f2895[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f2895[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f2895[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f2895[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var10 = 754643388 ^ 948368748 ^ Integer.parseInt("1508002620");
        int var7 = new Random(3842801469952660691L).nextInt();
        f2892 = 841540577 ^ var7;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1827831650) {
            var10 ^= 434639007;
            Minecraft var0 = Minecraft.getMinecraft();
            f2887 = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1548551270) {
                var10 ^= 1924042774;
                ArrayList var1 = new ArrayList();
                f2888 = var1;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 918977321) {
                    var10 ^= 674363078;
                    byte var2 = (byte)(-250165668 ^ var10);
                    f2889 = var2;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2001325336) {
                        var10 ^= 580124522;
                        byte var3 = (byte)(-746243786 ^ var10);
                        f2890 = var3;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1674982985) {
                            var10 = 67302939 ^ var10;
                            byte var4 = (byte)(-678965459 ^ var10);
                            f2891 = var4;
                            return;
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 918977321) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1160801103 ^ var10)) {
                int var10000 = 1535271835 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1674982985
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1541975142 ^ var10)) {
                    var10000 = 234742506 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1827831650
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1627580462 ^ var10)) {
                        var10000 = 1544100385 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2001325336
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (234216154 ^ var10)) {
                            var10000 = 1564052046 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1548551270
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (870939387 ^ var10)) {
                                var10000 = 863197462 ^ var10;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    public static String felcmcmptf(byte[] par0, int par1) {
        int var2 = par1;
        String var8 = Integer.toString(var2);
        byte[] var9 = var8.getBytes();
        byte[] var6 = var9;
        byte var10 = 0;
        int var7 = var10;

        while (true) {
            int var11 = var7;
            byte[] var3 = par0;
            int var15 = var3.length;
            if (var11 >= var15) {
                byte[] var24 = par0;
                Charset var29 = StandardCharsets.UTF_16;
                return new String(var24, var29);
            }

            byte[] var12 = par0;
            int var16 = var7;
            byte var18 = var12[var16];
            byte[] var25 = var6;
            int var4 = var7;
            byte[] var5 = var6;
            int var33 = var5.length;
            int var30 = var4 % var33;
            byte var26 = var25[var30];
            int var19 = var18 ^ var26;
            byte var20 = (byte)var19;
            var12[var16] = var20;
            byte[] var13 = par0;
            int var17 = var7;
            byte var21 = var13[var17];
            byte[] var27 = f2894;
            int var31 = var7;
            byte[] var34 = f2894;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m3018() {
        return new byte[]{
            10,
            17,
            48,
            9,
            54,
            36,
            117,
            83,
            56,
            31,
            83,
            90,
            113,
            85,
            3,
            42,
            41,
            94,
            112,
            28,
            95,
            22,
            119,
            65,
            107,
            77,
            44,
            86,
            56,
            50,
            106,
            22,
            31,
            82,
            92,
            118,
            82,
            40,
            117,
            55,
            22,
            87,
            24,
            66,
            122,
            122,
            102,
            57,
            98,
            19,
            97,
            111,
            122,
            66,
            79,
            27,
            117,
            75,
            5,
            14,
            25,
            52,
            47,
            100,
            65,
            38,
            73,
            111,
            72,
            52,
            41,
            9
        };
    }

    private static byte[] m3019() {
        return new byte[]{-59, -40, 7, 80, 4, 101, 68, 11, 10, 75, 98, 30};
    }

    private static byte[] m3020() {
        return new byte[]{-64, -40, 8, 66, 4, 121, 64, 5, 11, 95, 101, 88, 73, 71};
    }

    private static int m3021(int par0, int par1) {
        return par0 ^ par1;
    }

    public static final class Lease {
        private Object f2473;
        private int f2474;
        private SlotSelector.Mode f2475;
        private int f2476;
        private boolean f2477;
        private static int f2478;
        private transient int f2479;
        private static String f2480 = ByteBuffer.wrap(m2484()).asCharBuffer().toString();
        private static String[] f2481 = new String[19];

        private Lease(Object par0, int par1, SlotSelector.Mode par2, int par3) {
        super();
            int var18 = 979518062 ^ 670870741;
            
            
            var18 = m2485(var18, 1912577054);
            var18 = 1450345502 ^ 359733745 ^ Integer.parseInt("795012938");
            this.f2479 = 727841864 ^ f2478;

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var18)) {
                    case 33333886:
                        var18 ^= 1320798069;
                    case 1057201458:
                        var18 = 1637715644 ^ var18;
                        SlotSelector.Lease var7 = this;
                        boolean var6 = true;
                        var7.f2477 = var6;
                        var18 = 2001982144 ^ var18;
                        SlotSelector.Lease var8 = this;
                        Object var12 = par0;
                        var8.f2473 = var12;
                        var18 = 520956926 ^ var18;
                        SlotSelector.Lease var9 = this;
                        int var13 = par1;
                        var9.f2474 = var13;
                        var18 = 1005934247 ^ var18;
                        SlotSelector.Lease var10 = this;
                        SlotSelector.Mode var14 = par2;
                        var10.f2475 = var14;
                        var18 = 254659244 ^ var18;
                        SlotSelector.Lease var11 = this;
                        int var15 = par3;
                        var11.f2476 = var15;
                        var18 = 1394990197 ^ var18;
                        return;
                    case 108830102:
                    default:
                        throw new IllegalAccessException();
                    case 1624174669:
                }
            }
        }

        public void release() {
            int var4 = 2100361461 ^ 877289519 ^ 148874033;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 220847962) {
                var4 = 440206202 ^ var4;
                SlotSelector.Lease var1 = this;
                SlotSelector.access$600(var1);
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -591281014) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1861129700 ^ var4)) {
                        int var10000 = 1153209442 ^ var4;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 220847962
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (162768075 ^ var4)) {
                            var10000 = 1165642463 ^ var4;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }

        public boolean isActive() {
            int var5 = 573100949 ^ 478533039 ^ 148874033;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1282070439) {
                var5 = 414694811 ^ var5;
                SlotSelector.Lease var1 = this;
                return var1.f2477;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1282070439) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (365356873 ^ var5)) {
                    int var10000 = 2120898640 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1982383233
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1013754683 ^ var5)) {
                        var10000 = 1659641320 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        public int getSlot() {
            int var5 = 1553778999 ^ 592272106 ^ 148874033;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1200519325) {
                var5 = 1877946842 ^ var5;
                SlotSelector.Lease var1 = this;
                return var1.f2474;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1200519325) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1914550961 ^ var5)) {
                    int var10000 = 1994965036 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -955774544
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1295792936 ^ var5)) {
                        var10000 = 696069523 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }

        static {
            f2481[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2481[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
            f2481[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
            f2481[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
            f2481[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
            f2481[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
            f2481[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
            f2481[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
            f2481[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
            f2481[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
            f2481[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
            f2481[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
            f2481[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
            f2481[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
            f2481[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
            f2481[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
            f2481[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
            f2481[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
            f2481[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            int var3 = new Random(-7051476938363264543L).nextInt();
            f2478 = 1892619508 ^ var3;
        }

        public static String toptofwqnv(byte[] par0, int par1) {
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
            String var29 = f2480;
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

        private static byte[] m2484() {
            return new byte[0];
        }

        private static int m2485(int par0, int par1) {
            return par0 ^ par1;
        }
    }

    private enum Mode {
        VISIBLE,
        SILENT;

        private static byte[] f2376 = m2409();

        Mode() {
        super(par0, par1);
            int var8 = 1776666069 ^ 1909509981;
            
            String var4 = par0;
            int var5 = par1;
            
            var8 = m2412(var8, 284094417);
            var8 = 1938878661 ^ 643784774 ^ Integer.parseInt("1561621978");
            var8 = m2412(var8, 2128139467);
        }

        // $VF: Failed to inline enum fields
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        static {
            int var14 = 671799098 ^ 252081604 ^ Integer.parseInt("1561621978");
            var14 = 1879104119 ^ var14;
            String var1 = wgkiyhidmu(m2410(), var14);
            byte var2 = (byte)(169348435 ^ var14);
            SlotSelector.Mode var0 = new SlotSelector.Mode();
            VISIBLE = var0;
            String var6 = wgkiyhidmu(m2411(), var14);
            byte var9 = (byte)(169348434 ^ var14);
            SlotSelector.Mode var3 = new SlotSelector.Mode();
            SILENT = var3;
            byte var4 = (byte)(169348433 ^ var14);
            SlotSelector.Mode[] var5 = new SlotSelector.Mode[var4];
            byte var7 = (byte)(169348435 ^ var14);
            SlotSelector.Mode var10 = VISIBLE;
            var5[var7] = var10;
            byte var8 = (byte)(169348434 ^ var14);
            SlotSelector.Mode var11 = SILENT;
            var5[var8] = var11;
        }

        public static String wgkiyhidmu(byte[] par0, int par1) {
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
                byte[] var28 = f2376;
                int var31 = var9;
                byte[] var34 = f2376;
                int var35 = var34.length;
                int var32 = var31 % var35;
                byte var29 = var28[var32];
                int var24 = var23 ^ var29;
                byte var25 = (byte)var24;
                var16[var19] = var25;
                var9++;
            }
        }

        private static byte[] m2409() {
            return new byte[]{
                20,
                40,
                116,
                10,
                86,
                71,
                21,
                85,
                75,
                5,
                33,
                79,
                118,
                100,
                79,
                41,
                25,
                105,
                63,
                16,
                43,
                75,
                77,
                68,
                34,
                48,
                116,
                116,
                118,
                70,
                113,
                19,
                73,
                125,
                40,
                23,
                97,
                21,
                61,
                66,
                45,
                7,
                34,
                73,
                44,
                62,
                96,
                91,
                105,
                76,
                73,
                43,
                91,
                52,
                99,
                73,
                4,
                89,
                95,
                97,
                89,
                94,
                92,
                6,
                117,
                119,
                116,
                109,
                120,
                52,
                16,
                91,
                105,
                88
            };
        }

        private static byte[] m2410() {
            return new byte[]{-37, -31, 77, 111, 98, 54, 33, 53, 126, 125, 23, 52, 69, 28, 119, 88};
        }

        private static byte[] m2411() {
            return new byte[]{-37, -31, 77, 106, 98, 54, 33, 42, 126, 113, 23, 56, 69, 4};
        }

        private static int m2412(int par0, int par1) {
            return par1 ^ par0;
        }
    }
}
