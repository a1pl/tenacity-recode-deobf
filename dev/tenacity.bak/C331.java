package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StringUtils;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C331 extends C428 implements C389 {
    private final C5 f2056;
    private static int f2057;
    private transient int f2058;
    private static byte[] f2059 = m2095();
    private static String[] f2060 = new String[19];

    public C331() {
        super();
        int var10 = 103748702 ^ 1625770716;
        
        
        var10 = 1312078066 ^ var10;
        var10 = 1347775308 ^ 2092230774 ^ Integer.parseInt("69035338");
        this.f2058 = 923844819 ^ f2057;
        var10 = m2101(var10, 1154233001);
        var10 = 1686901400 ^ var10;
        C331 var4 = this;
        C361 var2 = C361.INSTANCE;
        C344 var5 = var2.getModuleCollection();
        Class<C5> var3 = C5.class;
        C73 var6 = var5.get(var3);
        C5 var7 = (C5)var6;
        var4.f2056 = var7;
    }

    @Override
    public void onKeyPressEvent(C321 par0) {
        int var23;
        label158: {
            var23 = 105449632 ^ 1993944051 ^ 866412271;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 430058978) {
                var23 ^= 670764977;
                C361 var2 = C361.INSTANCE;
                C344 var6 = var2.getModuleCollection();
                List var7 = var6.getModules();
                Iterator var8 = var7.iterator();
                Iterator var4 = var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 645550187) {
                    var23 = 1934189322 ^ var23;

                    label147:
                    while (true) {
                        Iterator var9 = var4;
                        byte var10 = var9.hasNext();
                        if (var10 == (394668295 ^ var23)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                                    case 227801339:
                                        var23 = 1672285396 ^ var23;
                                    case 1127752481:
                                        return;
                                    case 1218924387:
                                        break;
                                    case 2030534475:
                                    default:
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -2018092805) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (1810858018 ^ var23));

                                        int var36 = 1890353034 ^ var23;
                                        throw new IllegalAccessException("double");
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1137620936) {
                            break label158;
                        }

                        var23 = 1969489344 ^ var23;
                        Iterator var11 = var4;
                        Object var12 = var11.next();
                        C73 var13 = (C73)var12;
                        C73 var5 = var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 387016251) {
                            break;
                        }

                        var23 = 1612128656 ^ var23;
                        C73 var14 = var5;
                        C371 var15 = var14.getKeybind();
                        int var16 = var15.getCode();
                        C321 var3 = par0;
                        int var18 = var3.getKey();
                        if (var16 == var18) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 396913336) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 396913336) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (13883253 ^ var23));

                                int var10000 = 1216781270 ^ var23;
                                throw new RuntimeException("double");
                            }

                            var23 = 774748148 ^ var23;
                            C73 var17 = var5;
                            var17.toggle();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1724241177) {
                                break label158;
                            }

                            var23 = 771502879 ^ var23;
                        } else {
                            var23 = m2101(var23, 64062699);
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 153374176) {
                            break;
                        }

                        label142:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                                case 17973252:
                                    var23 ^= 1909605027;
                                    break label142;
                                case 661067720:
                                default:
                                    break label147;
                                case 1413193321:
                                    break label142;
                                case 1548101599:
                            }
                        }

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var23) != 182344058) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var22) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var23)) {
                                case -2018092805:
                                    var23 = m2101(var23, 1847879055);
                                    break;
                                case -801637549:
                                    var23 = 1691636218 ^ var23;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -157977472) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -157977472) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (1723896927 ^ var23));

                                int var27 = 1836580670 ^ var23;
                                throw new IOException("double");
                            }

                            var23 = 156534679 ^ var23;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 430058978) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (89741857 ^ var23)) {
                    int var28 = 827516247 ^ var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 645550187
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1491117122 ^ var23)) {
                        var28 = 1123745516 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -801637549
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (213702105 ^ var23)) {
                            var28 = 1546668188 ^ var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 153374176
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1285944871 ^ var23)) {
                                var28 = 1069453458 ^ var23;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1587990885
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1985755309 ^ var23)) {
                                    var28 = 183817779 ^ var23;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 387016251
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1105071734 ^ var23)) {
                                        var28 = 848016154 ^ var23;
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
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1137620936) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1024406 ^ var23)) {
                int var34 = 552349586 ^ var23;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1724241177
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1621763656 ^ var23)) {
                    var34 = 124515737 ^ var23;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    @Override
    public void onGameCloseEvent(C170 par0) {
        int var4 = 1434531577 ^ 2087114473 ^ 866412271;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -769902600) {
            var4 = 1312033773 ^ var4;
            C123.flushDirty();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1547933550) {
                var4 = 632332784 ^ var4;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1547933550) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1925329492 ^ var4)) {
                        int var7 = 2051369309 ^ var4;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1908840685
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (2023808628 ^ var4)) {
                            var7 = 391670911 ^ var4;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -769902600) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != (1518824881 ^ var4));

            int var10000 = 358679411 ^ var4;
            throw new IOException("double");
        }
    }

    @Override
    public void onChatReceivedEvent(C239 par0) {
        int var52;
        label260: {
            label239: {
                label238: {
                    label237: {
                        label250: {
                            var52 = 1178558819 ^ 1269463681 ^ 866412271;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -242489239) {
                                var52 ^= 195704316;
                                Minecraft var2 = mc;
                                EntityPlayerSP var9 = var2.thePlayer;
                                if (var9 == null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -1394980983) {
                                        var52 = 1962190254 ^ var52;
                                        return;
                                    }
                                    break label250;
                                }

                                label233:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var52)) {
                                        case 131918025:
                                            var52 ^= 522448217;
                                            break label233;
                                        case 630681211:
                                            break;
                                        case 637131706:
                                        default:
                                            break label250;
                                        case 1725124078:
                                            break label233;
                                    }
                                }

                                C239 var10 = par0;
                                IChatComponent var11 = var10.message;
                                String var12 = var11.getUnformattedText();
                                String var6 = var12;
                                label224:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1438985537) {
                                    var52 = 503862135 ^ var52;
                                    String var13 = var6;
                                    String var14 = StringUtils.stripControlCodes(var13);
                                    String var7 = var14;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1517832455) {
                                        break label237;
                                    }

                                    var52 ^= 173639196;
                                    C239 var15 = par0;
                                    IChatComponent var16 = var15.message;
                                    String var17 = var16.toString();
                                    String var8 = var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -146045415) {
                                        break label238;
                                    }

                                    var52 = 1382464741 ^ var52;
                                    String var18 = var7;
                                    String var3 = wotwuwpxad(m2100(), var52);
                                    byte var19 = var18.contains(var3);
                                    if (var19 == (1821363238 ^ var52)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1686004019) {
                                            break label260;
                                        }

                                        var52 = 2117282398 ^ var52;
                                        String[] var20 = C372.KILL_TRIGGERS;
                                        Stream var21 = Arrays.stream(var20);
                                        String var35 = var7;
                                        Minecraft var4 = mc;
                                        EntityPlayerSP var44 = var4.thePlayer;
                                        String var45 = var44.getName();
                                        String var5 = wotwuwpxad(m2096(), var52);
                                        String var36 = var35.replace(var45, var5);
                                        Class var46 = var36.getClass();
                                        Predicate var37 = var36::contains;
                                        byte var22 = var21.anyMatch(var37);
                                        if (var22 != (314369656 ^ var52)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1780010048) {
                                                break label237;
                                            }

                                            var52 ^= 2023198539;
                                            int var23 = C372.killCount;
                                            byte var38 = (byte)(1781229874 ^ var52);
                                            int var24 = var23 + var38;
                                            C372.killCount = var24;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1364937115) {
                                                break label238;
                                            }

                                            label207:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var52)) {
                                                    case 191842708:
                                                    default:
                                                        break label237;
                                                    case 229929465:
                                                        var52 ^= 1191134041;
                                                        break label207;
                                                    case 1277818945:
                                                        break;
                                                    case 1374075465:
                                                        break label207;
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var52) != 115031801) {
                                                    throw null;
                                                }

                                                throw new IOException();
                                            } catch (IOException var50) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var52)) {
                                                    case 1715368283:
                                                        var52 = m2101(var52, 57412820);
                                                        break;
                                                    case 1721848657:
                                                        var52 = m2101(var52, 1132456085);
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 2103318523) {
                                                var52 = 806662096 ^ var52;
                                                return;
                                            }
                                            break label224;
                                        }

                                        var52 = 126912847 ^ var52;
                                    } else {
                                        var52 ^= 2040767249;
                                    }

                                    String var25 = var8;
                                    String var39 = wotwuwpxad(m2099(), var52);
                                    byte var26 = var25.contains(var39);
                                    if (var26 == (355233591 ^ var52)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1453098568) {
                                            break label260;
                                        }

                                        var52 = 944565261 ^ var52;
                                        String var27 = var8;
                                        String var40 = wotwuwpxad(m2098(), var52);
                                        byte var28 = var27.contains(var40);
                                        if (var28 == (761299770 ^ var52)) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var52)) {
                                                    case 132829984:
                                                        var52 = 1927278101 ^ var52;
                                                        return;
                                                    case 523644607:
                                                    default:
                                                        break label239;
                                                    case 1335265122:
                                                        break;
                                                    case 1865730332:
                                                        return;
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1795430865) {
                                            break label250;
                                        }

                                        var52 ^= 1695201885;
                                    } else {
                                        var52 = m2101(var52, 1564890704);
                                    }

                                    int var29 = C372.gamesPlayed;
                                    byte var41 = (byte)(1214921062 ^ var52);
                                    int var30 = var29 + var41;
                                    C372.gamesPlayed = var30;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1129433914) {
                                        var52 = 1171094789 ^ var52;
                                        String var31 = var8;
                                        String var42 = wotwuwpxad(m2097(), var52);
                                        byte var32 = var31.contains(var42);
                                        if (var32 != (229065826 ^ var52)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1832526608) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1832526608) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52)
                                                        == (1301198348 ^ var52)) {
                                                        int var67 = 1134630128 ^ var52;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 192899834
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52)
                                                                == (811530083 ^ var52)) {
                                                            var67 = 959137980 ^ var52;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var52 = 233968788 ^ var52;
                                            int var33 = C372.deathCount;
                                            byte var43 = (byte)(5591287 ^ var52);
                                            int var34 = var33 + var43;
                                            C372.deathCount = var34;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 44730288) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1715368283) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52)
                                                        == (1293527371 ^ var52)) {
                                                        int var65 = 874625889 ^ var52;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 44730288
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52)
                                                                == (1446231613 ^ var52)) {
                                                            var65 = 1314369707 ^ var52;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var52 = 1609186777 ^ var52;
                                        } else {
                                            var52 = 1377315149 ^ var52;
                                        }

                                        return;
                                    }
                                    break label239;
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 2103318523) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (490442264 ^ var52)) {
                                    int var10000 = 281755815 ^ var52;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1438985537
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1063020024 ^ var52)) {
                                        var10000 = 711413595 ^ var52;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -242489239
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (306401789 ^ var52)) {
                                            var10000 = 268223308 ^ var52;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1394980983) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1664906196 ^ var52)) {
                                int var74 = 795916600 ^ var52;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1795430865
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1758369647 ^ var52)) {
                                    var74 = 1165191373 ^ var52;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -33855110
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1167191717 ^ var52)) {
                                        var74 = 1962794652 ^ var52;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1780010048) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1385591422 ^ var52)) {
                            int var71 = 733167277 ^ var52;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -1517832455
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (773998611 ^ var52)) {
                                var71 = 1094442663 ^ var52;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1721848657
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (719046872 ^ var52)) {
                                    var71 = 995127578 ^ var52;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1364937115) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1086958938 ^ var52)) {
                        int var69 = 1938571370 ^ var52;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -146045415
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1100550132 ^ var52)) {
                            var69 = 1309696745 ^ var52;
                            throw new IOException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1129433914) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (1930725893 ^ var52));

            int var64 = 1683352418 ^ var52;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1686004019) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1539225152 ^ var52)) {
                int var62 = 2086955841 ^ var52;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -1453098568
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (268067817 ^ var52)) {
                    var62 = 937697326 ^ var52;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    @Override
    public void onTickEvent(C322 par0) {
        int var32;
        label258: {
            label257: {
                label256: {
                    label267: {
                        var32 = 1663321117 ^ 2079520665 ^ 866412271;
                        label198:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1536600921) {
                            label261: {
                                label251: {
                                    var32 ^= 837385401;
                                    long var2 = C372.endTime;
                                    long var4 = -1L;
                                    long var51;
                                    int var6 = (var51 = var2 - var4) == 0L ? 0 : (var51 < 0L ? -1 : 1);
                                    if (var6 == (446409170 ^ var32)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -723693936) {
                                            break label256;
                                        }

                                        var32 ^= 1768784820;
                                        Minecraft var7 = mc;
                                        byte var8 = var7.isSingleplayer();
                                        if (var8 == (1945512550 ^ var32)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1615768781) {
                                                break label258;
                                            }

                                            var32 = 1348071574 ^ var32;
                                            Minecraft var9 = mc;
                                            ServerData var10 = var9.getCurrentServerData();
                                            if (var10 == null) {
                                                var32 = 1770089334 ^ var32;
                                                break label251;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 494851969) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 494851969) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1842347082 ^ var32)
                                                );

                                                int var10000 = 2021777345 ^ var32;
                                                throw new RuntimeException("double");
                                            }

                                            var32 = 791960384 ^ var32;
                                        } else {
                                            var32 = m2101(var32, 2137893846);
                                        }

                                        Minecraft var11 = mc;
                                        GuiScreen var12 = var11.currentScreen;
                                        byte var13 = var12 instanceof C58;
                                        if (var13 != (211517872 ^ var32)) {
                                            var32 ^= 1186279478;
                                            break label251;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1692142976) {
                                            break label256;
                                        }

                                        var32 ^= 1458093602;
                                        Minecraft var14 = mc;
                                        GuiScreen var15 = var14.currentScreen;
                                        byte var16 = var15 instanceof GuiMultiplayer;
                                        if (var16 != (1517502354 ^ var32)) {
                                            var32 = m2101(var32, 274566676);
                                            break label251;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -744883054) {
                                            break label267;
                                        }

                                        var32 ^= 1699081292;
                                        Minecraft var17 = mc;
                                        GuiScreen var18 = var17.currentScreen;
                                        byte var19 = var18 instanceof GuiDisconnected;
                                        if (var19 != (1060557790 ^ var32)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -105472271) {
                                                break label258;
                                            }

                                            var32 ^= 1964532312;
                                            break label251;
                                        }

                                        var32 ^= 819247064;
                                    } else {
                                        label234:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                                case 59605917:
                                                    var32 ^= 360304084;
                                                    break label234;
                                                case 579865177:
                                                default:
                                                    break label267;
                                                case 1452157296:
                                                    break label234;
                                                case 1668477970:
                                            }
                                        }
                                    }

                                    long var22 = C372.endTime;
                                    long var29 = -1L;
                                    long var52;
                                    int var24 = (var52 = var22 - var29) == 0L ? 0 : (var52 < 0L ? -1 : 1);
                                    if (var24 != (266494982 ^ var32)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 2131959856) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 2131959856) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1624276821 ^ var32));

                                            int var46 = 1629536890 ^ var32;
                                            throw new RuntimeException("double");
                                        }

                                        var32 ^= 478723800;
                                        Minecraft var25 = mc;
                                        byte var26 = var25.isSingleplayer();
                                        if (var26 == (325769950 ^ var32)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1688807696) {
                                                break label198;
                                            }

                                            var32 ^= 457601895;
                                            Minecraft var27 = mc;
                                            ServerData var28 = var27.getCurrentServerData();
                                            if (var28 == null) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                                        case 128571185:
                                                            var32 ^= 1728866537;
                                                            break label261;
                                                        case 189782126:
                                                        default:
                                                            break label258;
                                                        case 1752349504:
                                                            break;
                                                        case 2115050665:
                                                            break label261;
                                                    }
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1097158088) {
                                                break label258;
                                            }

                                            var32 ^= 1465259330;
                                        } else {
                                            label223:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                                    case 94313316:
                                                        var32 ^= 1276143141;
                                                        break label223;
                                                    case 327825126:
                                                    default:
                                                        break label257;
                                                    case 675762109:
                                                        break label223;
                                                    case 1295000855:
                                                }
                                            }
                                        }

                                        C372.reset();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -69867558) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -69867558) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1660241834 ^ var32));

                                            int var45 = 2087015203 ^ var32;
                                            throw new IllegalAccessException("double");
                                        }

                                        var32 ^= 811236779;
                                    } else {
                                        var32 = m2101(var32, 1623369046);
                                    }
                                    break label261;
                                }

                                long var20 = System.currentTimeMillis();
                                C372.endTime = var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1366658098) {
                                    break label256;
                                }

                                label205:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                        case 263863773:
                                            var32 ^= 1439754497;
                                            break label205;
                                        case 335892332:
                                        default:
                                            break label198;
                                        case 1427786125:
                                            break;
                                        case 1602548761:
                                            break label205;
                                    }
                                }

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var32) != 234673275) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var33) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var32)) {
                                        case -867272:
                                            var32 ^= 545462093;
                                            break;
                                        case 1553125169:
                                            var32 ^= 351213100;
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -68518319) {
                                    break label257;
                                }

                                var32 = m2101(var32, 1348308634);
                            }

                            C123.tick();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 2030439043) {
                                var32 = 2082735536 ^ var32;
                                return;
                            }
                            break label256;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1536600921) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (31881761 ^ var32)) {
                                int var41 = 1599206793 ^ var32;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1688807696
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1599658128 ^ var32)) {
                                    var41 = 69524946 ^ var32;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -867272) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1910652768 ^ var32)) {
                            int var36 = 2006258997 ^ var32;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -744883054
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1077060288 ^ var32)) {
                                var36 = 1548883689 ^ var32;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -723693936) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (541304031 ^ var32)) {
                        int var47 = 1382014007 ^ var32;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1366658098
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (184455445 ^ var32)) {
                            var47 = 1872266246 ^ var32;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 2030439043
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (361938377 ^ var32)) {
                                var47 = 1995965484 ^ var32;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1692142976
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (777543730 ^ var32)) {
                                    var47 = 1687440522 ^ var32;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1742330112) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1808555462 ^ var32)) {
                    int var43 = 544273784 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -68518319
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1216476826 ^ var32)) {
                        var43 = 1009450562 ^ var32;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1615768781) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (2031681984 ^ var32)) {
                int var38 = 890885565 ^ var32;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1097158088
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1453432056 ^ var32)) {
                    var38 = 684662289 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -105472271
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (915546004 ^ var32)) {
                        var38 = 1358329531 ^ var32;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    @Override
    public void onShaderEvent(C214 par0) {
        int var8 = 1390332587 ^ 986818864 ^ 866412271;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -581424222) {
            var8 = 341653016 ^ var8;
            Minecraft var2 = mc;
            EntityPlayerSP var3 = var2.thePlayer;
            if (var3 != null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 2142346082) {
                    var8 ^= 486993697;
                    C331 var4 = this;
                    C5 var5 = var4.f2056;
                    var5.renderCounterBlur();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1752767894) {
                        var8 = 986268052 ^ var8;
                        return;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1752767894) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (344992729 ^ var8)) {
                        int var12 = 1542571778 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 2142346082
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1551888321 ^ var8)) {
                            var12 = 1030125565 ^ var8;
                            throw new RuntimeException();
                        }
                    }
                }
            } else {
                var8 = 667922101 ^ var8;
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -581424222) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (197610453 ^ var8));

            int var10000 = 1437086953 ^ var8;
            throw new RuntimeException("double");
        }
    }

    @Override
    public void onRender2DEvent(C438 par0) {
        int var8 = 1040857834 ^ 1141256886 ^ 866412271;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1296266650) {
            var8 ^= 165014545;
            Minecraft var2 = mc;
            EntityPlayerSP var3 = var2.thePlayer;
            if (var3 != null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 65803538) {
                    var8 ^= 1545707595;
                    C331 var4 = this;
                    C5 var5 = var4.f2056;
                    var5.renderCounter();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -488564920) {
                        var8 = 221915382 ^ var8;
                        return;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 65803538) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1518830662 ^ var8)) {
                        int var11 = 889663831 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -488564920
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1460109161 ^ var8)) {
                            var11 = 847630432 ^ var8;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1959767816
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (785485406 ^ var8)) {
                                var11 = 308437296 ^ var8;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }

            label52:
            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var8)) {
                    case 70718692:
                    default:
                        break label52;
                    case 217279844:
                        var8 = 1360758973 ^ var8;
                        return;
                    case 770946896:
                        return;
                    case 991068995:
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1296266650) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (960242442 ^ var8));

        int var10000 = 325483520 ^ var8;
        throw new IOException("double");
    }

    @Override
    public void onWorldEvent(C102 par0) {
        int var15 = 463320215 ^ 400091224 ^ 866412271;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -16133887) {
            var15 ^= 1591690293;
            C102 var2 = par0;
            byte var4 = var2 instanceof C102.Load;
            if (var4 == (1631485461 ^ var15)) {
                var15 = 1371754690 ^ var15;
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 166981803) {
                var15 ^= 896716780;
                Set var5 = C96.hiddenBlocks;
                var5.clear();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1570402358) {
                    var15 ^= 1390437384;
                    Minecraft var6 = mc;
                    GameSettings var7 = var6.gameSettings;
                    KeyBinding var8 = var7.keyBindSprint;
                    byte var3 = (byte)(111990257 ^ var15);
                    var8.pressed = (boolean)var3;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 895922056) {
                        var15 ^= 1899869759;
                        Minecraft var9 = mc;
                        GameSettings var10 = var9.gameSettings;
                        KeyBinding var11 = var10.keyBindSneak;
                        byte var12 = (byte)(2006016974 ^ var15);
                        var11.pressed = (boolean)var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1131733389) {
                            var15 = 1198279961 ^ var15;
                            return;
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1131733389) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (514542511 ^ var15)) {
                int var10000 = 2025674986 ^ var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -2014742855
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1198717988 ^ var15)) {
                    var10000 = 2019515923 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 895922056
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1517268368 ^ var15)) {
                        var10000 = 1503183917 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 166981803
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (847011583 ^ var15)) {
                            var10000 = 1068486402 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -16133887
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (721704445 ^ var15)) {
                                var10000 = 422904166 ^ var15;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1570402358
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (2024374875 ^ var15)) {
                                    var10000 = 858326749 ^ var15;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        f2060[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2060[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f2060[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f2060[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f2060[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f2060[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f2060[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f2060[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f2060[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f2060[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f2060[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2060[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2060[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f2060[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f2060[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f2060[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f2060[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f2060[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f2060[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(5098659410957453457L).nextInt();
        f2057 = -353785846 ^ var3;
    }

    public static String wotwuwpxad(byte[] par0, int par1) {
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
            byte[] var28 = f2059;
            int var31 = var9;
            byte[] var34 = f2059;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m2095() {
        return new byte[]{
            9, 37, 8, 69, 73, 45, 84, 89, 41, 105, 83, 69, 61, 71, 17, 95, 27, 101, 85, 37, 27, 67, 83, 28, 14, 13, 99
        };
    }

    private static byte[] m2096() {
        return new byte[]{-60, -21, 60, 92};
    }

    private static byte[] m2097() {
        return new byte[]{-59, -24, 49, 44, 127, 119, 108, 30, 31, 123, 97, 24, 13, 24, 36, 2, 41, 55, 103, 54};
    }

    private static byte[] m2098() {
        return new byte[]{
            -64,
            -20,
            57,
            32,
            112,
            117,
            99,
            0,
            25,
            42,
            101,
            84,
            15,
            10,
            40,
            7,
            44,
            117,
            98,
            99,
            42,
            29,
            106,
            68,
            57,
            67,
            83,
            30,
            19,
            88,
            119,
            23,
            20,
            2,
            110,
            112,
            94,
            11,
            116,
            48
        };
    }

    private static byte[] m2099() {
        return new byte[]{
            -60,
            -17,
            61,
            52,
            122,
            114,
            97,
            9,
            24,
            57,
            102,
            27,
            15,
            49,
            34,
            28,
            34,
            49,
            102,
            126,
            46,
            5,
            96,
            84,
            59,
            85,
            82,
            89,
            16,
            73,
            119,
            19,
            30,
            14,
            96,
            118,
            90,
            91,
            112,
            93,
            116,
            119,
            106,
            108,
            84,
            57,
            16,
            109,
            113,
            47,
            47,
            118,
            52,
            31,
            58,
            81,
            61,
            57,
            122,
            90,
            97,
            76,
            24,
            122,
            102,
            6,
            15,
            21,
            34,
            6,
            34,
            33,
            102,
            117,
            46,
            76,
            96,
            8,
            59,
            27,
            82,
            74,
            16,
            81,
            119,
            27,
            30,
            24,
            96,
            56
        };
    }

    private static byte[] m2100() {
        return new byte[]{-58, -30, 58, 78};
    }

    private static int m2101(int par0, int par1) {
        return par1 ^ par0;
    }
}
