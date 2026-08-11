package dev.tenacity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apache.logging.log4j.Logger;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C295 extends C259 {
    private static final Gson f1791;
    private static final File f1792;
    public static final List<String> friends;
    private static int f1793;
    private transient int f1794;
    private static String f1795 = ByteBuffer.wrap(m1600()).asCharBuffer().toString();
    private static String[] f1796 = new String[15];

    public C295() {
        super("friend", "Manage friends", ".f [add/remove] [username]", new String[var5]);
        int var12 = 1296733670 ^ 1669992116;
        
        String var2 = "friend";
        String var3 = "Manage friends";
        String var4 = ".f [add/remove] [username]";
        byte var5 = 1;
        String[] var9 = new String[var5];
        byte var6 = 0;
        String var7 = "f";
        var9[var6] = var7;
        
        var12 = 373920076 ^ var12;
        var12 = 1075873570 ^ 731781773 ^ Integer.parseInt("1396152241");
        this.f1794 = 1142750688 ^ f1793;
        var12 = m1601(var12, 2009229057);
        var12 = 1040850169 ^ var12;
        C295 var8 = this;
        var8.m1577();
        var12 = 226209211 ^ var12;
    }

    @Override
    public void execute(String[] par0) {
        int var107;
        label867: {
            label868: {
                label806: {
                    label805: {
                        label804: {
                            label803: {
                                label802: {
                                    label801: {
                                        label869: {
                                            label870: {
                                                label798: {
                                                    label880: {
                                                        label795: {
                                                            label794: {
                                                                label830: {
                                                                    var107 = 1267004484 ^ 1443226050 ^ 967785057;
                                                                    label689:
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                        == 561086265) {
                                                                        var107 = 1587320311 ^ var107;
                                                                        byte var2 = (byte)(2058533392 ^ var107);
                                                                        byte var6 = var2;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                            != -711602045) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var107
                                                                                        )
                                                                                        != -711602045
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    != (427932954 ^ var107)
                                                                            );

                                                                            int var172 = 1477176319 ^ var107;
                                                                            throw new IOException("double");
                                                                        }

                                                                        var107 = 500123267 ^ var107;
                                                                        String[] var10 = par0;
                                                                        int var11 = var10.length;
                                                                        if (var11 == (1736309907 ^ var107)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var107
                                                                                )
                                                                                != 1005577371) {
                                                                                break label795;
                                                                            }

                                                                            var107 = 705167651 ^ var107;
                                                                            StringBuilder var58 = new StringBuilder();
                                                                            String var85 = nhqjxmfacj(m1588(), var107);
                                                                            StringBuilder var59 = var58.append(var85);
                                                                            List var86 = friends;
                                                                            int var87 = var86.size();
                                                                            StringBuilder var60 = var59.append(var87);
                                                                            String var88 = nhqjxmfacj(m1589(), var107);
                                                                            StringBuilder var61 = var60.append(var88);
                                                                            String var62 = var61.toString();
                                                                            C129.print(var62);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var107
                                                                                )
                                                                                != 1806691714) {
                                                                                break label830;
                                                                            }

                                                                            var107 ^= 2087469318;
                                                                            List var63 = friends;
                                                                            byte var64 = var63.isEmpty();
                                                                            if (var64 != (823770294 ^ var107)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    != -1999772239) {
                                                                                    break label801;
                                                                                }

                                                                                var107 = 1065691907 ^ var107;
                                                                                byte var65 = (byte)(245143477 ^ var107);
                                                                                String var89 = nhqjxmfacj(
                                                                                    m1592(), var107
                                                                                );
                                                                                C129.print((boolean)var65, var89);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    != 1961147816) {
                                                                                    break label803;
                                                                                }

                                                                                label785:
                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var107
                                                                                    )) {
                                                                                        case 190824206:
                                                                                            break;
                                                                                        case 206531442:
                                                                                            var107 ^= 401900347;
                                                                                            break label785;
                                                                                        case 589871981:
                                                                                        default:
                                                                                            break label868;
                                                                                        case 1091569886:
                                                                                            break label785;
                                                                                    }
                                                                                }

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var107
                                                                                        )
                                                                                        != 20561595) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                } catch (RuntimeException var97) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var107
                                                                                    )) {
                                                                                        case -884956048:
                                                                                            var107 = 677870717 ^ var107;
                                                                                            break;
                                                                                        case 1424045993:
                                                                                            var107 = 462638598 ^ var107;
                                                                                            break;
                                                                                        default:
                                                                                            throw new IOException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var107
                                                                                        )
                                                                                        != -2005186663) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var107
                                                                                                    )
                                                                                                    != -2005186663
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != (1917214788 ^ var107)
                                                                                        );

                                                                                        int var10000 = 1836476795
                                                                                            ^ var107;
                                                                                        throw new IOException("double");
                                                                                    }

                                                                                    var107 = 592482721 ^ var107;
                                                                                }
                                                                            } else {
                                                                                label679:
                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var107
                                                                                    )) {
                                                                                        case 253881529:
                                                                                            var107 ^= 265047633;
                                                                                        case 366493449:
                                                                                            List var66 = friends;
                                                                                            Consumer var90 = par0x -> {
                                                                                                int var10x = 1067533523
                                                                                                    ^ 916659524
                                                                                                    ^ 2108934017;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var10x
                                                                                                    )
                                                                                                    == -1517489997) {
                                                                                                    var10x = 476657727
                                                                                                        ^ var10x;
                                                                                                    byte var1 = (byte)(
                                                                                                        1759028777
                                                                                                            ^ var10x
                                                                                                    );
                                                                                                    StringBuilder var2x = new StringBuilder();
                                                                                                    String var6x = nhqjxmfacj(
                                                                                                        m1584(), var10x
                                                                                                    );
                                                                                                    StringBuilder var3x = var2x.append(
                                                                                                        var6x
                                                                                                    );
                                                                                                    String var7x = par0x;
                                                                                                    StringBuilder var4x = var3x.append(
                                                                                                        var7x
                                                                                                    );
                                                                                                    String var5x = var4x.toString();
                                                                                                    C129.print(
                                                                                                        (boolean)var1,
                                                                                                        var5x
                                                                                                    );
                                                                                                } else {
                                                                                                    while (true) {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var10x
                                                                                                                )
                                                                                                                != -1517489997
                                                                                                        ) {
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var10x
                                                                                                            )
                                                                                                            == (
                                                                                                                631545171
                                                                                                                    ^ var10x
                                                                                                            )) {
                                                                                                            int var10000x = 2001847755
                                                                                                                ^ var10x;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var10x
                                                                                                                    )
                                                                                                                    == 1187328331
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var10x
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        403976322
                                                                                                                            ^ var10x
                                                                                                                    )) {
                                                                                                                var10000x = 723089684
                                                                                                                    ^ var10x;
                                                                                                                throw new IOException();
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            };
                                                                                            var66.forEach(var90);
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != -156264647) {
                                                                                                while (true) {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var107
                                                                                                            )
                                                                                                            != -139654005
                                                                                                    ) {
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var107
                                                                                                        )
                                                                                                        == (
                                                                                                            297939030
                                                                                                                ^ var107
                                                                                                        )) {
                                                                                                        int var122 = 1486199755
                                                                                                            ^ var107;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var107
                                                                                                                )
                                                                                                                == -156264647
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var107
                                                                                                                )
                                                                                                                == (
                                                                                                                    1018796805
                                                                                                                        ^ var107
                                                                                                                )) {
                                                                                                            var122 = 1587600286
                                                                                                                ^ var107;
                                                                                                            throw new IOException(
                                                                                                                "double"
                                                                                                            );
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            var107 = m1601(
                                                                                                var107, 1813810756
                                                                                            );

                                                                                            try {
                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var107
                                                                                                    )
                                                                                                    != 6697906) {
                                                                                                    throw null;
                                                                                                }

                                                                                                throw new IllegalAccessException();
                                                                                            } catch (IllegalAccessException var102) {
                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                    var107
                                                                                                )) {
                                                                                                    case -2055606735:
                                                                                                        var107 = 1484441919
                                                                                                            ^ var107;
                                                                                                        break;
                                                                                                    case -1773411046:
                                                                                                        var107 = 974948442
                                                                                                            ^ var107;
                                                                                                        break;
                                                                                                    default:
                                                                                                        throw new IllegalAccessException(
                                                                                                            "Error in hash"
                                                                                                        );
                                                                                                }
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != 1185916875) {
                                                                                                break label801;
                                                                                            }

                                                                                            var107 = 2055867819
                                                                                                ^ var107;
                                                                                            break label679;
                                                                                        case 1494748809:
                                                                                        default:
                                                                                            break label805;
                                                                                        case 2074827360:
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            var107 = m1601(var107, 1142405047);
                                                                            String[] var12 = par0;
                                                                            int var13 = var12.length;
                                                                            byte var3 = (byte)(594168614 ^ var107);
                                                                            if (var13 >= var3) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    != 458381601) {
                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != 458381601
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var107
                                                                                            )
                                                                                            == (541295089 ^ var107)) {
                                                                                            int var161 = 895874893
                                                                                                ^ var107;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var107
                                                                                                    )
                                                                                                    == 420306401
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var107
                                                                                                    )
                                                                                                    == (
                                                                                                        1234813461
                                                                                                            ^ var107
                                                                                                    )) {
                                                                                                var161 = 591086333
                                                                                                    ^ var107;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                var107 = 2128545815 ^ var107;
                                                                                String var14 = nhqjxmfacj(
                                                                                    m1597(), var107
                                                                                );
                                                                                String[] var67 = par0;
                                                                                byte var4 = (byte)(1572160306 ^ var107);
                                                                                String[] var5 = par0;
                                                                                int var91 = var5.length;
                                                                                Object[] var68 = Arrays.copyOfRange(
                                                                                    var67, var4, var91
                                                                                );
                                                                                CharSequence[] var69 = (CharSequence[])var68;
                                                                                String var15 = String.join(var14, var69);
                                                                                String var7 = var15;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    != -307619430) {
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != -307619430
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var107
                                                                                            )
                                                                                            != (1708558922 ^ var107)
                                                                                    );

                                                                                    int var160 = 1054459380 ^ var107;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                }

                                                                                byte var9;
                                                                                var107 = 571340397 ^ var107;
                                                                                String[] var16 = par0;
                                                                                byte var70 = (byte)(2142811486 ^ var107);
                                                                                String var17 = var16[var70];
                                                                                String var18 = var17.toLowerCase();
                                                                                String var8 = var18;
                                                                                byte var19 = (byte)(
                                                                                    -2142811487 ^ var107
                                                                                );
                                                                                var9 = var19;
                                                                                String var20 = var8;
                                                                                int var21 = var20.hashCode();
                                                                                int var96 = var21 ^ var107;
                                                                                label767:
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var96
                                                                                )) {
                                                                                    case 73777444:
                                                                                        var107 = m1601(
                                                                                            var107, 1636901360
                                                                                        );
                                                                                        String var22 = var8;
                                                                                        String var71 = nhqjxmfacj(
                                                                                            m1585(), var107
                                                                                        );
                                                                                        byte var23 = var22.equals(var71);
                                                                                        if (var23
                                                                                            != (506041518 ^ var107)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != -246635152) {
                                                                                                break label801;
                                                                                            }

                                                                                            var107 ^= 1388561894;
                                                                                            byte var24 = (byte)(
                                                                                                1290424649 ^ var107
                                                                                            );
                                                                                            var9 = var24;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != 1733462594) {
                                                                                                break label798;
                                                                                            }

                                                                                            var107 ^= 840954073;
                                                                                            break;
                                                                                        } else {
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var107
                                                                                                )) {
                                                                                                    case 175148600:
                                                                                                        var107 ^= 1625044287;
                                                                                                        break label767;
                                                                                                    case 329169967:
                                                                                                        break;
                                                                                                    case 932553388:
                                                                                                        break label767;
                                                                                                    case 1713853309:
                                                                                                    default:
                                                                                                        break label806;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    case 125272231:
                                                                                        var107 = 863851130 ^ var107;
                                                                                        String var54 = var8;
                                                                                        String var84 = nhqjxmfacj(
                                                                                            m1593(), var107
                                                                                        );
                                                                                        byte var55 = var54.equals(var84);
                                                                                        if (var55
                                                                                            == (1288038180 ^ var107)) {
                                                                                            var107 = 842024629 ^ var107;
                                                                                            break;
                                                                                        } else {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != 1714370850) {
                                                                                                break label868;
                                                                                            }

                                                                                            var107 = 1916555094
                                                                                                ^ var107;
                                                                                            byte var56 = (byte)(
                                                                                                1056548978 ^ var107
                                                                                            );
                                                                                            var9 = var56;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != -137542767) {
                                                                                                break label794;
                                                                                            }

                                                                                            label764:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var107
                                                                                                )) {
                                                                                                    case 168003749:
                                                                                                        var107 ^= 321606206;
                                                                                                    case 664952506:
                                                                                                        break label764;
                                                                                                    case 1421272393:
                                                                                                    default:
                                                                                                        break label869;
                                                                                                    case 1527317695:
                                                                                                }
                                                                                            }

                                                                                            try {
                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var107
                                                                                                    )
                                                                                                    != 147384609) {
                                                                                                    throw null;
                                                                                                }

                                                                                                throw new IllegalAccessException();
                                                                                            } catch (IllegalAccessException var104) {
                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                    var107
                                                                                                )) {
                                                                                                    case 1635678410:
                                                                                                        var107 = m1601(
                                                                                                            var107,
                                                                                                            1514205487
                                                                                                        );
                                                                                                        break;
                                                                                                    case 1855443553:
                                                                                                        var107 ^= 1002292346;
                                                                                                        break;
                                                                                                    default:
                                                                                                        throw new IllegalAccessException(
                                                                                                            "Error in hash"
                                                                                                        );
                                                                                                }
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != -1283853904) {
                                                                                                break label806;
                                                                                            }

                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var107
                                                                                                )) {
                                                                                                    case 192388839:
                                                                                                        var107 ^= 1754963879;
                                                                                                    case 1078649253:
                                                                                                        break label767;
                                                                                                    case 1814066633:
                                                                                                    default:
                                                                                                        break label830;
                                                                                                    case 1933892111:
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    default:
                                                                                        var107 = m1601(var107, 21828815);
                                                                                }

                                                                                byte var25 = var9;
                                                                                var96 = var25 ^ var107;
                                                                                label717:
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var96
                                                                                )) {
                                                                                    case 100374514:
                                                                                        label742:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var107
                                                                                            )) {
                                                                                                case 46258561:
                                                                                                    break;
                                                                                                case 60680675:
                                                                                                    break label742;
                                                                                                case 100374525:
                                                                                                    var107 ^= 809151939;
                                                                                                    break label742;
                                                                                                case 1923140445:
                                                                                                default:
                                                                                                    break label794;
                                                                                            }
                                                                                        }

                                                                                        String var26 = var7;
                                                                                        byte var27 = isFriend(var26);
                                                                                        if (var27
                                                                                            != (1322191954 ^ var107)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != 1987601042) {
                                                                                                break label802;
                                                                                            }

                                                                                            var107 = 2023540175
                                                                                                ^ var107;
                                                                                            List var28 = friends;
                                                                                            String var72 = var7;
                                                                                            Predicate var73 = par1 -> {
                                                                                                int var7x = 1303043662
                                                                                                    ^ 43347146
                                                                                                    ^ 2108934017;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var7x
                                                                                                    )
                                                                                                    == -1805408215) {
                                                                                                    var7x = 17277138
                                                                                                        ^ var7x;
                                                                                                    String var2x = par1;
                                                                                                    String var3x = var72;
                                                                                                    return var2x.equalsIgnoreCase(
                                                                                                        var3x
                                                                                                    );
                                                                                                }

                                                                                                while (true) {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var7x
                                                                                                            )
                                                                                                            != -1671516487
                                                                                                    ) {
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var7x
                                                                                                        )
                                                                                                        == (
                                                                                                            1417136767
                                                                                                                ^ var7x
                                                                                                        )) {
                                                                                                        int var10000x = 1154380721
                                                                                                            ^ var7x;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var7x
                                                                                                                )
                                                                                                                == -1805408215
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var7x
                                                                                                                )
                                                                                                                == (
                                                                                                                    554379301
                                                                                                                        ^ var7x
                                                                                                                )) {
                                                                                                            var10000x = 1935083147
                                                                                                                ^ var7x;
                                                                                                            throw new RuntimeException();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            };
                                                                                            boolean var29 = var28.removeIf(
                                                                                                var73
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != -1298248471) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var107
                                                                                                            )
                                                                                                            != -1298248471
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var107
                                                                                                        )
                                                                                                        != (
                                                                                                            1141954163
                                                                                                                ^ var107
                                                                                                        )
                                                                                                );

                                                                                                int var141 = 1574847974
                                                                                                    ^ var107;
                                                                                                throw new IllegalAccessException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var107 = 711658529 ^ var107;
                                                                                            StringBuilder var30 = new StringBuilder();
                                                                                            String var74 = nhqjxmfacj(
                                                                                                m1595(), var107
                                                                                            );
                                                                                            StringBuilder var31 = var30.append(
                                                                                                var74
                                                                                            );
                                                                                            String var75 = var7;
                                                                                            StringBuilder var32 = var31.append(
                                                                                                var75
                                                                                            );
                                                                                            String var76 = nhqjxmfacj(
                                                                                                m1596(), var107
                                                                                            );
                                                                                            StringBuilder var33 = var32.append(
                                                                                                var76
                                                                                            );
                                                                                            String var34 = var33.toString();
                                                                                            C129.print(var34);
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != -507105824) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var107
                                                                                                            )
                                                                                                            != -507105824
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var107
                                                                                                        )
                                                                                                        != (
                                                                                                            1221411565
                                                                                                                ^ var107
                                                                                                        )
                                                                                                );

                                                                                                int var140 = 1871434167
                                                                                                    ^ var107;
                                                                                                throw new IllegalAccessException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            label652:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var107
                                                                                                )) {
                                                                                                    case 110242443:
                                                                                                    default:
                                                                                                        break label802;
                                                                                                    case 112059172:
                                                                                                        var107 ^= 792047133;
                                                                                                    case 1222121645:
                                                                                                        try {
                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                    var107
                                                                                                                )
                                                                                                                != 48903050
                                                                                                                )
                                                                                                             {
                                                                                                                throw null;
                                                                                                            }

                                                                                                            throw new RuntimeException();
                                                                                                        } catch (RuntimeException var101) {
                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                var107
                                                                                                            )) {
                                                                                                                case -1737794295:
                                                                                                                    var107 ^= 665252515;
                                                                                                                    break;
                                                                                                                case 420306401:
                                                                                                                    var107 = m1601(
                                                                                                                        var107,
                                                                                                                        931803838
                                                                                                                    );
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    throw new IllegalAccessException(
                                                                                                                        "Error in hash"
                                                                                                                    );
                                                                                                            }
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var107
                                                                                                            )
                                                                                                            != -1520646128
                                                                                                            )
                                                                                                         {
                                                                                                            break label870;
                                                                                                        }

                                                                                                        var107 ^= 2022836189;
                                                                                                        break label652;
                                                                                                    case 1631707264:
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            label733:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var107
                                                                                                )) {
                                                                                                    case 145844497:
                                                                                                        var107 ^= 845946483;
                                                                                                    case 265852497:
                                                                                                        break label733;
                                                                                                    case 836415827:
                                                                                                    default:
                                                                                                        break label870;
                                                                                                    case 1565900344:
                                                                                                }
                                                                                            }

                                                                                            String var41 = nhqjxmfacj(
                                                                                                m1590(), var107
                                                                                            );
                                                                                            C129.print(var41);
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != -451374837) {
                                                                                                break label869;
                                                                                            }

                                                                                            var107 ^= 278564094;
                                                                                        }

                                                                                        boolean var35 = save();
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var107
                                                                                            )
                                                                                            != 1640822523) {
                                                                                            break label869;
                                                                                        }

                                                                                        var107 ^= 37069401;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var107
                                                                                            )
                                                                                            != 1885463603) {
                                                                                            break label801;
                                                                                        }

                                                                                        var107 = 1434025917 ^ var107;

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var107
                                                                                                )
                                                                                                != 53676343) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new IOException();
                                                                                        } catch (IOException var100) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var107
                                                                                            )) {
                                                                                                case -609609255:
                                                                                                    var107 = 1029210588
                                                                                                        ^ var107;
                                                                                                    break;
                                                                                                case -168927903:
                                                                                                    var107 = m1601(
                                                                                                        var107,
                                                                                                        948963659
                                                                                                    );
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new IOException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var107
                                                                                            )
                                                                                            != 829298488) {
                                                                                            break label801;
                                                                                        }

                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var107
                                                                                            )) {
                                                                                                case 3652592:
                                                                                                default:
                                                                                                    break label867;
                                                                                                case 97181845:
                                                                                                    var107 ^= 857635787;
                                                                                                    break label717;
                                                                                                case 103647390:
                                                                                                    break;
                                                                                                case 278924972:
                                                                                                    break label717;
                                                                                            }
                                                                                        }
                                                                                    case 100374525:
                                                                                        var107 = 353470666 ^ var107;
                                                                                        String var42 = var7;
                                                                                        byte var43 = isFriend(var42);
                                                                                        if (var43
                                                                                            != (1810114907 ^ var107)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != 1596017371) {
                                                                                                break label804;
                                                                                            }

                                                                                            var107 = 1074633530
                                                                                                ^ var107;
                                                                                            String var52 = nhqjxmfacj(
                                                                                                m1594(), var107
                                                                                            );
                                                                                            C129.print(var52);
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != 1598919433) {
                                                                                                break label805;
                                                                                            }

                                                                                            label695:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var107
                                                                                                )) {
                                                                                                    case 85254770:
                                                                                                        var107 ^= 595873568;
                                                                                                    case 1805441212:
                                                                                                        try {
                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                    var107
                                                                                                                )
                                                                                                                != 5575360
                                                                                                                )
                                                                                                             {
                                                                                                                throw null;
                                                                                                            }

                                                                                                            throw new RuntimeException();
                                                                                                        } catch (RuntimeException var103) {
                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                var107
                                                                                                            )) {
                                                                                                                case 1131407880:
                                                                                                                    var107 = 573187491
                                                                                                                        ^ var107;
                                                                                                                    break;
                                                                                                                case 2042702483:
                                                                                                                    var107 = 1166015920
                                                                                                                        ^ var107;
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    throw new RuntimeException(
                                                                                                                        "Error in hash"
                                                                                                                    );
                                                                                                            }
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var107
                                                                                                            )
                                                                                                            != 1379845905
                                                                                                            )
                                                                                                         {
                                                                                                            break label804;
                                                                                                        }

                                                                                                        var107 = m1601(
                                                                                                            var107,
                                                                                                            924591224
                                                                                                        );
                                                                                                        break label695;
                                                                                                    case 1324883649:
                                                                                                        break;
                                                                                                    case 1384622095:
                                                                                                    default:
                                                                                                        break label880;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            var107 = 1233535974
                                                                                                ^ var107;
                                                                                            List var44 = friends;
                                                                                            String var80 = var7;
                                                                                            boolean var45 = var44.add(
                                                                                                var80
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != 320034281) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var107
                                                                                                            )
                                                                                                            != 320034281
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var107
                                                                                                        )
                                                                                                        != (
                                                                                                            1997809074
                                                                                                                ^ var107
                                                                                                        )
                                                                                                );

                                                                                                int var139 = 1585185968
                                                                                                    ^ var107;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var107 = 382766832 ^ var107;
                                                                                            StringBuilder var46 = new StringBuilder();
                                                                                            String var81 = nhqjxmfacj(
                                                                                                m1586(), var107
                                                                                            );
                                                                                            StringBuilder var47 = var46.append(
                                                                                                var81
                                                                                            );
                                                                                            String var82 = var7;
                                                                                            StringBuilder var48 = var47.append(
                                                                                                var82
                                                                                            );
                                                                                            String var83 = nhqjxmfacj(
                                                                                                m1587(), var107
                                                                                            );
                                                                                            StringBuilder var49 = var48.append(
                                                                                                var83
                                                                                            );
                                                                                            String var50 = var49.toString();
                                                                                            C129.print(var50);
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var107
                                                                                                )
                                                                                                != -1516821911) {
                                                                                                break label795;
                                                                                            }

                                                                                            var107 = 703142103 ^ var107;
                                                                                        }

                                                                                        boolean var51 = save();
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var107
                                                                                            )
                                                                                            != -354425648) {
                                                                                            break label803;
                                                                                        }

                                                                                        var107 = 966160101 ^ var107;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var107
                                                                                            )
                                                                                            != 644649977) {
                                                                                            break label689;
                                                                                        }

                                                                                        var107 = 397596077 ^ var107;

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var107
                                                                                                )
                                                                                                != 63350873) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new IllegalAccessException();
                                                                                        } catch (IllegalAccessException var99) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var107
                                                                                            )) {
                                                                                                case -1678098799:
                                                                                                    var107 = 81401589
                                                                                                        ^ var107;
                                                                                                    break;
                                                                                                case 458031171:
                                                                                                    var107 = 1422717231
                                                                                                        ^ var107;
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new IllegalAccessException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var107
                                                                                            )
                                                                                            != -1121285831) {
                                                                                            break label867;
                                                                                        }

                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var107
                                                                                            )) {
                                                                                                case 198212254:
                                                                                                    var107 ^= 43444235;
                                                                                                    break label717;
                                                                                                case 449689820:
                                                                                                default:
                                                                                                    break label801;
                                                                                                case 1078253088:
                                                                                                    break;
                                                                                                case 2057088914:
                                                                                                    break label717;
                                                                                            }
                                                                                        }
                                                                                    default:
                                                                                        var107 = 1088137842 ^ var107;
                                                                                        byte var53 = (byte)(
                                                                                            1043205090 ^ var107
                                                                                        );
                                                                                        var6 = var53;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var107
                                                                                            )
                                                                                            != -244293863) {
                                                                                            break label795;
                                                                                        }

                                                                                        var107 = 186495695 ^ var107;
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    != -1449277087) {
                                                                                    break label880;
                                                                                }

                                                                                label704:
                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var107
                                                                                    )) {
                                                                                        case 118752246:
                                                                                            var107 ^= 2007832207;
                                                                                            break label704;
                                                                                        case 646461066:
                                                                                            break;
                                                                                        case 2014614963:
                                                                                            break label704;
                                                                                        case 2105894372:
                                                                                        default:
                                                                                            break label798;
                                                                                    }
                                                                                }

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var107
                                                                                        )
                                                                                        != 18036437) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                } catch (RuntimeException var98) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var107
                                                                                    )) {
                                                                                        case 351632666:
                                                                                            var107 ^= 1433035356;
                                                                                            break;
                                                                                        case 1676654211:
                                                                                            var107 ^= 2072591151;
                                                                                            break;
                                                                                        default:
                                                                                            throw new RuntimeException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    != -1079611400) {
                                                                                    break label801;
                                                                                }

                                                                                var107 = m1601(var107, 95106221);
                                                                            } else {
                                                                                var107 = 2117285115 ^ var107;
                                                                                byte var57 = (byte)(1566146526 ^ var107);
                                                                                var6 = var57;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    != -355729670) {
                                                                                    break label830;
                                                                                }

                                                                                var107 = 1325827725 ^ var107;
                                                                            }
                                                                        }

                                                                        byte var36 = var6;
                                                                        if (var36 == (308279634 ^ var107)) {
                                                                            var107 = m1601(var107, 1395482728);
                                                                            return;
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                            == -1828730224) {
                                                                            var107 = 417020911 ^ var107;
                                                                            StringBuilder var37 = new StringBuilder();
                                                                            String var77 = nhqjxmfacj(m1591(), var107);
                                                                            StringBuilder var38 = var37.append(var77);
                                                                            C295 var78 = this;
                                                                            String var79 = var78.getUsage();
                                                                            StringBuilder var39 = var38.append(var79);
                                                                            String var40 = var39.toString();
                                                                            C129.print(var40);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var107
                                                                                )
                                                                                == 1411782120) {
                                                                                var107 = 1274436487 ^ var107;
                                                                                return;
                                                                            }
                                                                            break label794;
                                                                        }
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                                != -37377293
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                            == (337437547 ^ var107)) {
                                                                            int var163 = 1240979194 ^ var107;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    == 561086265
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    == (606284557 ^ var107)) {
                                                                                var163 = 504794985 ^ var107;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var107
                                                                                        )
                                                                                        == 644649977
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var107
                                                                                        )
                                                                                        == (829543533 ^ var107)) {
                                                                                    var163 = 662974541 ^ var107;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var107
                                                                                            )
                                                                                            == -1828730224
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var107
                                                                                            )
                                                                                            == (1543492098 ^ var107)) {
                                                                                        var163 = 1978270970 ^ var107;
                                                                                        throw new IOException("double");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                            != 458031171
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                        == (20159615 ^ var107)) {
                                                                        int var169 = 63357561 ^ var107;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                                == 1806691714
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                                == (1746327521 ^ var107)) {
                                                                            var169 = 861261441 ^ var107;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    == -355729670
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    == (1139995469 ^ var107)) {
                                                                                var169 = 329012154 ^ var107;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                        != -137542767
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                    == (1764978716 ^ var107)) {
                                                                    int var167 = 248513598 ^ var107;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                            == 1411782120
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                            == (996968835 ^ var107)) {
                                                                        var167 = 1452253451 ^ var107;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != 1131407880
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                == (1894971682 ^ var107)) {
                                                                int var134 = 1799513816 ^ var107;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                        == -1773411046
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                        == (412702455 ^ var107)) {
                                                                    var134 = 1649321169 ^ var107;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                            == -244293863
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                            == (1863396768 ^ var107)) {
                                                                        var134 = 1533549840 ^ var107;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                                == -1516821911
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                                == (1631339916 ^ var107)) {
                                                                            var134 = 356642968 ^ var107;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    == 1005577371
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var107
                                                                                    )
                                                                                    == (1581016451 ^ var107)) {
                                                                                var134 = 2134834053 ^ var107;
                                                                                throw new RuntimeException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != -1449277087) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                            == (451925787 ^ var107)) {
                                                            int var146 = 1629385274 ^ var107;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                    == -1737794295
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                    == (1230808085 ^ var107)) {
                                                                var146 = 450911208 ^ var107;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != 1733462594) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != (1906900898 ^ var107)
                                                );

                                                int var151 = 234083874 ^ var107;
                                                throw new IOException("double");
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != -1520646128) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != (269096878 ^ var107));

                                            int var145 = 2063249658 ^ var107;
                                            throw new IllegalAccessException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != 1640822523) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (564791362 ^ var107)) {
                                                int var149 = 1619323752 ^ var107;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == -451374837
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                        == (510997022 ^ var107)) {
                                                    var149 = 957377278 ^ var107;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != 1885463603) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (1402864060 ^ var107)) {
                                            int var152 = 298196077 ^ var107;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == -2055606735
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (24469620 ^ var107)) {
                                                var152 = 1287436800 ^ var107;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == -1079611400
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                        == (281332360 ^ var107)) {
                                                    var152 = 1480160147 ^ var107;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == 829298488
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                            == (1207928363 ^ var107)) {
                                                        var152 = 1461778687 ^ var107;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == -246635152
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                == (1203998338 ^ var107)) {
                                                            var152 = 1842455882 ^ var107;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                    == -1999772239
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                    == (1946681299 ^ var107)) {
                                                                var152 = 1019544128 ^ var107;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                        == 1676654211
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                        == (648602321 ^ var107)) {
                                                                    var152 = 1099542025 ^ var107;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                            == 1185916875
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107)
                                                                            == (242802596 ^ var107)) {
                                                                        var152 = 802962791 ^ var107;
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

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != 1635678410) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (473172289 ^ var107)) {
                                        int var142 = 1293255127 ^ var107;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == 1987601042
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (1023785548 ^ var107)) {
                                            var142 = 1685235839 ^ var107;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == -168927903
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (1938389716 ^ var107)) {
                                                var142 = 955935981 ^ var107;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != 1961147816) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (187063085 ^ var107)) {
                                    int var132 = 1644398153 ^ var107;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == -354425648
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (1587629945 ^ var107)) {
                                        var132 = 1858041138 ^ var107;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != 1379845905) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (1457576516 ^ var107)) {
                                int var129 = 1731829365 ^ var107;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == 351632666
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (841619508 ^ var107)) {
                                    var129 = 1176461532 ^ var107;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == 1596017371
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (856594923 ^ var107)) {
                                        var129 = 578045314 ^ var107;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != 1598919433) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (1748288863 ^ var107)) {
                            int var126 = 1842702352 ^ var107;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == -1678098799
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (24882236 ^ var107)) {
                                var126 = 510351515 ^ var107;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == -609609255
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) == (983626704 ^ var107)) {
                                    var126 = 1747969948 ^ var107;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != -1283853904) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != (1206832074 ^ var107));

                int var125 = 2127666237 ^ var107;
                throw new IllegalAccessException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != 1714370850) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != (378419354 ^ var107));

            int var124 = 48595867 ^ var107;
            throw new IllegalAccessException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != -1121285831) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var107) != (647870622 ^ var107));

        int var148 = 1796659292 ^ var107;
        throw new RuntimeException("double");
    }

    private void m1577() {
        int var30;
        label153: {
            label163: {
                var30 = 105814929 ^ 1762902706 ^ 967785057;
                label143:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1215096302) {
                    var30 = 1170656464 ^ var30;
                    File var1 = f1792;
                    byte var5 = var1.exists();
                    if (var5 == (322219922 ^ var30)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1717207920) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1717207920) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (1542041827 ^ var30));

                            int var40 = 1032608966 ^ var30;
                            throw new IOException("double");
                        }

                        var30 = 751645880 ^ var30;
                        boolean var6 = save();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -3352239) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -3352239) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1665327385 ^ var30)) {
                                    int var10000 = 277454934 ^ var30;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 240642555
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (5085244 ^ var30)) {
                                        var10000 = 1100079115 ^ var30;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        var30 = 1360438834 ^ var30;
                    } else {
                        var30 = m1601(var30, 2111541898);
                    }

                    try {
                        Gson var7 = f1791;
                        File var3 = f1792;
                        Path var25 = var3.toPath();
                        byte[] var26 = Files.readAllBytes(var25);
                        String var2 = new String(var26);
                        Class<JsonObject> var21 = JsonObject.class;
                        Object var8 = var7.fromJson(var2, var21);
                        JsonObject var9 = (JsonObject)var8;
                        JsonObject var4 = var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 2004478147) {
                            break label163;
                        }

                        var30 ^= 1831454079;
                        JsonObject var10 = var4;
                        String var15 = nhqjxmfacj(m1599(), var30);
                        JsonElement var11 = var10.get(var15);
                        JsonArray var12 = var11.getAsJsonArray();
                        Consumer var16 = par0 -> {
                            int var7x = 301331514 ^ 106758723 ^ 2108934017;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 1356435395) {
                                var7x = 537392228 ^ var7x;
                                List var1x = friends;
                                JsonElement var2x = par0;
                                String var4x = var2x.getAsString();
                                boolean var3x = var1x.add(var4x);
                            } else {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != 1356435395) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (1971989320 ^ var7x)) {
                                        int var10000x = 1117849034 ^ var7x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 1357262050
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (1572573534 ^ var7x)) {
                                            var10000x = 1794712945 ^ var7x;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        };
                        var12.forEach(var16);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 506970936) {
                            break label153;
                        }

                        var30 ^= 220491157;
                    } catch (Exception var32) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var30)) {
                            case 506970936:
                                var30 = m1601(var30, 427264972);
                                break;
                            case 2004478147:
                                var30 = 1952337587 ^ var30;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -712270504) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -712270504) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (1478381614 ^ var30));

                            int var41 = 1927474344 ^ var30;
                            throw new IOException("double");
                        }

                        var30 = 1966945810 ^ var30;
                        Logger var14 = C361.LOGGER;
                        StringBuilder var17 = new StringBuilder();
                        String var22 = nhqjxmfacj(m1598(), var30);
                        StringBuilder var18 = var17.append(var22);
                        File var23 = f1792;
                        StringBuilder var19 = var18.append(var23);
                        String var20 = var19.toString();
                        var14.error(var20, var32);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 2086809035) {
                            var30 = 1386091585 ^ var30;
                            return;
                        }
                        break label143;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 1997844368) {
                        var30 = 180139694 ^ var30;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var30) != 68699512) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var31) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var30)) {
                                case 240642555:
                                    var30 = m1601(var30, 1365616750);
                                    break;
                                case 586226400:
                                    var30 = 888239629 ^ var30;
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -2055558519) {
                            var30 = 230491305 ^ var30;
                            return;
                        }
                        break label163;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 1997844368) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (25404602 ^ var30)) {
                        int var42 = 1809258649 ^ var30;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1215096302
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (899631323 ^ var30)) {
                            var42 = 855814816 ^ var30;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 2086809035
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1806280772 ^ var30)) {
                                var42 = 501086235 ^ var30;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 2004478147) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (909672565 ^ var30)) {
                    int var46 = 1384270090 ^ var30;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -2055558519
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1745688760 ^ var30)) {
                        var46 = 1733752557 ^ var30;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 506970936) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (878492896 ^ var30));

        int var45 = 64847877 ^ var30;
        throw new IOException("double");
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    public static boolean save() {
        int var22 = 242672917 ^ 614416607 ^ 2108934017;
        var22 = 1439649534 ^ var22;

        label138: {
            label137: {
                IOException var10000;
                label136: {
                    label135: {
                        label134: {
                            label133: {
                                label132: {
                                    label131: {
                                        label130: {
                                            label129: {
                                                try {
                                                    File var0 = f1792;
                                                    byte var4 = var0.exists();
                                                    if (var4 == (43330741 ^ var22)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 346645928) {
                                                            break label137;
                                                        }

                                                        var22 ^= 225612352;
                                                        File var5 = f1792;
                                                        File var6 = var5.getParentFile();
                                                        byte var7 = var6.mkdirs();
                                                        if (var7 == (266845941 ^ var22)) {
                                                            break label129;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 2134767528) {
                                                            break label138;
                                                        }

                                                        var22 ^= 851858979;
                                                        File var8 = f1792;
                                                        boolean var9 = var8.createNewFile();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -384874831) {
                                                            break label137;
                                                        }

                                                        var22 ^= 1919564131;
                                                        break label130;
                                                    }
                                                } catch (IOException var24) {
                                                    var10000 = var24;
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                                        case -384874831:
                                                            break label132;
                                                        case 346645928:
                                                            break label133;
                                                        case 1007017291:
                                                            break label135;
                                                        case 2053017002:
                                                            break label134;
                                                        case 2134767528:
                                                            break label131;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }
                                                }

                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                                        case 13040433:
                                                            break label130;
                                                        case 40622972:
                                                            var22 ^= 1306459392;
                                                            break label130;
                                                        case 2026449113:
                                                            break;
                                                        case 2101947315:
                                                        default:
                                                            break label137;
                                                    }
                                                }
                                            }

                                            var22 = m1601(var22, 1085042496);
                                        }

                                        try {
                                            File var10 = f1792;
                                            Path var11 = var10.toPath();
                                            String var1 = m1578();
                                            Charset var2 = StandardCharsets.UTF_8;
                                            byte[] var17 = var1.getBytes(var2);
                                            byte var18 = (byte)(1330368949 ^ var22);
                                            OpenOption[] var19 = new OpenOption[var18];
                                            Path var12 = Files.write(var11, var17, var19);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 2053017002) {
                                                var22 ^= 684419612;
                                                byte var13 = (byte)(1736489896 ^ var22);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1007017291) {
                                                    var22 ^= 1894319602;
                                                    return (boolean)var13;
                                                }
                                            }
                                            break label137;
                                        } catch (IOException var23) {
                                            var10000 = var23;
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                                case -384874831:
                                                    break label132;
                                                case 346645928:
                                                    break label133;
                                                case 1007017291:
                                                    break label135;
                                                case 2053017002:
                                                    break label134;
                                                case 2134767528:
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }
                                        }
                                    }

                                    var22 = m1601(var22, 1449396571);
                                    break label136;
                                }

                                var22 ^= 1688362872;
                                break label136;
                            }

                            var22 ^= 1528208155;
                            break label136;
                        }

                        var22 = m1601(var22, 382232091);
                        break label136;
                    }

                    var22 ^= 1040387079;
                }

                IOException var14 = var10000;
                IOException var3 = var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -870466190) {
                    var22 ^= 1382896826;
                    IOException var15 = var3;
                    var15.printStackTrace();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1601640608) {
                        var22 = 226247104 ^ var22;
                        return (boolean)((byte)(110273236 ^ var22));
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -870466190) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (680949191 ^ var22)) {
                    int var28 = 1393777950 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1007017291
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (35010656 ^ var22)) {
                        var28 = 529044015 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 2053017002
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (208331851 ^ var22)) {
                            var28 = 247023280 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 882185888
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (63541677 ^ var22)) {
                                var28 = 1918024992 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1601640608
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (201261762 ^ var22)) {
                                    var28 = 905994921 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -384874831
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1273530445 ^ var22)) {
                                        var28 = 534783745 ^ var22;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 346645928
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1234013928 ^ var22)) {
                                            var28 = 173274203 ^ var22;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1152519464
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1824170566 ^ var22)) {
                                                var28 = 1868614334 ^ var22;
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

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 2134767528) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (718953916 ^ var22));

        int var27 = 291454080 ^ var22;
        throw new IOException("double");
    }

    private static String m1578() {
        int var16 = 1838852438 ^ 954735972 ^ 2108934017;
        var16 = 150094867 ^ var16;
        JsonObject var0 = new JsonObject();
        JsonObject var1 = var0;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 26852609) {
            var16 = 589844179 ^ var16;
            JsonArray var3 = new JsonArray();
            JsonArray var2 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 417057688) {
                var16 ^= 242159494;
                List var4 = friends;
                JsonArray var8 = var2;
                Class var12 = var8.getClass();
                Consumer var9 = var8::add;
                var4.forEach(var9);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1805891496) {
                    var16 = 767362346 ^ var16;
                    JsonObject var5 = var1;
                    String var10 = nhqjxmfacj(m1583(), var16);
                    JsonArray var13 = var2;
                    var5.add(var10, var13);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 105619193) {
                        var16 = 504770046 ^ var16;
                        Gson var6 = f1791;
                        JsonObject var11 = var1;
                        return var6.toJson(var11);
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -151326455) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (430496418 ^ var16)) {
                            int var23 = 520494968 ^ var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 105619193
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1915357422 ^ var16)) {
                                var23 = 83251153 ^ var16;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1805891496) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (854847180 ^ var16)) {
                    int var21 = 220679906 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 417057688
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1302229475 ^ var16)) {
                        var21 = 1836088185 ^ var16;
                        throw new IOException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 26852609) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (1606792020 ^ var16));

            int var10000 = 1848541602 ^ var16;
            throw new IllegalAccessException("double");
        }
    }

    public static boolean isFriend(String par0) {
        label50: {
            int var11 = 377352249 ^ 1460380433 ^ 2108934017;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -433281719) {
                var11 ^= 110036029;
                String var1 = par0;
                if (var1 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -766212959) {
                        var11 = 1109593661 ^ var11;
                        return (boolean)((byte)(2020187817 ^ var11));
                    }
                } else {
                    label44:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                            case 15745620:
                                var11 = 2007874110 ^ var11;
                            case 383917461:
                                break label50;
                            case 1400132968:
                                break;
                            case 1668016198:
                            default:
                                break label44;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1018366645) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1875406794 ^ var11)) {
                    int var10000 = 1933673585 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -433281719
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (343316942 ^ var11)) {
                        var10000 = 1737216284 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -766212959
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (951670096 ^ var11)) {
                            var10000 = 1270219197 ^ var11;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        List var3 = friends;
        Stream var4 = var3.stream();
        String var2 = par0;
        Class var8 = var2.getClass();
        Predicate var7 = var2::equalsIgnoreCase;
        return var4.anyMatch(var7);
    }

    static {
        f1796[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f1796[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f1796[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f1796[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f1796[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f1796[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f1796[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f1796[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f1796[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f1796[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f1796[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f1796[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f1796[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f1796[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f1796[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var13 = 1795318572 ^ 25928294 ^ Integer.parseInt("1396152241");
        int var10 = new Random(-5924413546239667860L).nextInt();
        f1793 = 127178202 ^ var10;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -839731239) {
            var13 = 140231335 ^ var13;
            GsonBuilder var0 = new GsonBuilder();
            GsonBuilder var3 = var0.excludeFieldsWithoutExposeAnnotation();
            GsonBuilder var4 = var3.setPrettyPrinting();
            Gson var5 = var4.create();
            f1791 = var5;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1892900127) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1892900127) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1679398053 ^ var13));

                int var18 = 1310314795 ^ var13;
                throw new IllegalAccessException("double");
            }

            var13 = 1464935815 ^ var13;
            File var1 = C361.DIRECTORY;
            String var2 = nhqjxmfacj(m1582(), var13);
            File var6 = new File(var1, var2);
            f1792 = var6;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 900042459) {
                var13 = 6273126 ^ var13;
                ArrayList var7 = new ArrayList();
                friends = var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -839731239) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1890013975 ^ var13)) {
                int var10000 = 1376376027 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 928533995
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (852645653 ^ var13)) {
                    var10000 = 1941039750 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 900042459
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (741651245 ^ var13)) {
                        var10000 = 517021131 ^ var13;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static String nhqjxmfacj(byte[] par0, int par1) {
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
        String var29 = f1795;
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

    private static byte[] m1582() {
        return new byte[]{0, 0, 0, 12, 0, 0, 0, 0};
    }

    private static byte[] m1583() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, 12};
    }

    private static byte[] m1584() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 19};
    }

    private static byte[] m1585() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 23};
    }

    private static byte[] m1586() {
        return new byte[]{0, 0, 0, 8, 0, 0, 0, 29};
    }

    private static byte[] m1587() {
        return new byte[]{0, 0, 0, 24, 0, 0, 0, 37};
    }

    private static byte[] m1588() {
        return new byte[]{0, 0, 0, 15, 0, 0, 0, 61};
    }

    private static byte[] m1589() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 76};
    }

    private static byte[] m1590() {
        return new byte[]{0, 0, 0, 40, 0, 0, 0, 80};
    }

    private static byte[] m1591() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, 120};
    }

    private static byte[] m1592() {
        return new byte[]{0, 0, 0, 35, 0, 0, 0, 127};
    }

    private static byte[] m1593() {
        return new byte[]{0, 0, 0, 3, 0, 0, 0, -94};
    }

    private static byte[] m1594() {
        return new byte[]{0, 0, 0, 44, 0, 0, 0, -91};
    }

    private static byte[] m1595() {
        return new byte[]{0, 0, 0, 10, 0, 0, 0, -47};
    }

    private static byte[] m1596() {
        return new byte[]{0, 0, 0, 26, 0, 0, 0, -37};
    }

    private static byte[] m1597() {
        return new byte[]{0, 0, 0, 1, 0, 0, 0, -11};
    }

    private static byte[] m1598() {
        return new byte[]{0, 0, 0, 15, 0, 0, 0, -10};
    }

    private static byte[] m1599() {
        return new byte[]{0, 0, 0, 7, 0, 0, 1, 5};
    }

    private static byte[] m1600() {
        return new byte[]{
            49,
            113,
            50,
            65,
            49,
            88,
            56,
            85,
            52,
            93,
            49,
            83,
            50,
            64,
            49,
            31,
            56,
            90,
            52,
            64,
            49,
            88,
            50,
            93,
            53,
            83,
            48,
            66,
            55,
            90,
            51,
            84,
            49,
            91,
            53,
            84,
            48,
            68,
            49,
            -112,
            53,
            14,
            48,
            31,
            56,
            23,
            53,
            66,
            54,
            85,
            52,
            92,
            53,
            94,
            56,
            67,
            48,
            83,
            56,
            121,
            52,
            85,
            51,
            93,
            48,
            93,
            53,
            92,
            56,
            20,
            49,
            -108,
            57,
            84,
            56,
            24,
            52,
            -106,
            51,
            14,
            48,
            76,
            53,
            87,
            56,
            20,
            49,
            74,
            57,
            95,
            56,
            64,
            56,
            74,
            52,
            17,
            51,
            95,
            48,
            74,
            53,
            81,
            56,
            81,
            49,
            93,
            57,
            84,
            56,
            70,
            56,
            24,
            52,
            93,
            51,
            80,
            48,
            75,
            53,
            76,
            56,
            21,
            49,
            116,
            57,
            75,
            53,
            94,
            56,
            87,
            56,
            86,
            49,
            86,
            57,
            25,
            53,
            91,
            56,
            91,
            56,
            75,
            49,
            70,
            57,
            25,
            53,
            31,
            56,
            -107,
            56,
            92,
            49,
            -107,
            57,
            14,
            53,
            30,
            56,
            8,
            50,
            100,
            57,
            89,
            48,
            87,
            49,
            67,
            57,
            19,
            50,
            64,
            57,
            93,
            48,
            87,
            49,
            78,
            57,
            86,
            50,
            66,
            57,
            17,
            48,
            95,
            49,
            68,
            57,
            19,
            50,
            94,
            57,
            94,
            48,
            66,
            49,
            23,
            57,
            90,
            50,
            94,
            57,
            17,
            48,
            79,
            49,
            88,
            57,
            70,
            50,
            66,
            57,
            17,
            48,
            80,
            49,
            69,
            57,
            90,
            50,
            85,
            57,
            95,
            48,
            82,
            49,
            68,
            57,
            19,
            50,
            92,
            57,
            88,
            48,
            69,
            49,
            67,
            57,
            18,
            49,
            98,
            54,
            71,
            55,
            83,
            55,
            81,
            53,
            84,
            55,
            12,
            52,
            23,
            50,
            -109,
            53,
            6,
            52,
            30,
            52,
            23,
            55,
            107,
            52,
            90,
            49,
            65,
            51,
            20,
            55,
            83,
            50,
            91,
            53,
            17,
            52,
            93,
            52,
            88,
            55,
            70,
            52,
            21,
            49,
            92,
            51,
            85,
            55,
            65,
            50,
            81,
            53,
            17,
            52,
            82,
            52,
            89,
            55,
            75,
            52,
            21,
            49,
            82,
            51,
            70,
            55,
            94,
            50,
            81,
            53,
            95,
            52,
            87,
            52,
            68,
            55,
            19,
            52,
            21,
            49,
            14,
            51,
            28,
            49,
            83,
            56,
            92,
            48,
            87,
            55,
            103,
            54,
            95,
            51,
            84,
            56,
            64,
            49,
            23,
            51,
            70,
            55,
            95,
            53,
            89,
            52,
            72,
            55,
            86,
            54,
            69,
            51,
            21,
            56,
            93,
            49,
            68,
            51,
            22,
            55,
            82,
            53,
            84,
            52,
            67,
            55,
            86,
            54,
            86,
            51,
            81,
            56,
            77,
            49,
            23,
            51,
            95,
            55,
            93,
            53,
            24,
            52,
            72,
            55,
            92,
            54,
            66,
            51,
            71,
            56,
            20,
            49,
            81,
            51,
            68,
            55,
            90,
            53,
            93,
            52,
            95,
            55,
            87,
            54,
            68,
            51,
            21,
            56,
            88,
            49,
            94,
            51,
            69,
            55,
            71,
            53,
            25,
            52,
            101,
            51,
            81,
            56,
            95,
            54,
            87,
            52,
            66,
            55,
            86,
            52,
            92,
            50,
            22,
            56,
            -109,
            52,
            83,
            52,
            23,
            51,
            -109,
            56,
            5,
            54,
            94,
            52,
            70,
            55,
            92,
            52,
            85,
            50,
            22,
            56,
            77,
            52,
            88,
            51,
            65,
            56,
            64,
            54,
            24,
            52,
            82,
            55,
            65,
            52,
            81,
            50,
            83,
            56,
            90,
            52,
            83,
            51,
            71,
            56,
            18,
            54,
            84,
            52,
            93,
            55,
            64,
            52,
            76,
            50,
            24,
            49,
            21,
            49,
            126,
            55,
            80,
            52,
            95,
            51,
            84,
            54,
            80,
            49,
            92,
            55,
            17,
            52,
            66,
            51,
            87,
            54,
            21,
            49,
            84,
            55,
            94,
            52,
            87,
            51,
            92,
            54,
            21,
            54,
            85,
            51,
            69,
            49,
            90,
            54,
            82,
            54,
            93,
            51,
            83,
            49,
            64
        };
    }

    private static int m1601(int par0, int par1) {
        return par1 ^ par0;
    }
}
