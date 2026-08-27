package dev.tenacity.module.impl.misc;


import dev.tenacity.event.impl.player.ChatReceivedEvent;
import dev.tenacity.utils.misc.FileUtils;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.misc.NetworkingUtils;
import dev.tenacity.utils.player.ChatUtil;
import dev.tenacity.utils.server.ServerUtils;
import dev.tenacity.module.Module;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StringUtils;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class Killsults extends Module {
    public static final File INSULT_DIR;
    private List<String> f2504;
    private int f2505;
    private static int f2506;
    private transient int f2507;
    private static String[] f2508 = new String[15];

    public Killsults() {
        super("Killsults", Category.MISC, "Insults the player that you just killed");
        int var9 = 1678103402 ^ 1971023417;
        
        String var2 = "Killsults";
        Category var3 = Category.MISC;
        String var4 = "Insults the player that you just killed";
        
        var9 = 1671203537 ^ var9;
        var9 = 172735166 ^ 1337281137 ^ Integer.parseInt("924632909");
        this.f2507 = 1856753081 ^ f2506;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                case 145783805:
                    break;
                case 244726121:
                    var9 ^= 1749688984;
                case 315679252:
                    var9 = 1792989390 ^ var9;
                    Killsults var5 = this;
                    ArrayList var6 = new ArrayList();
                    var5.f2504 = var6;
                    var9 = 1725578776 ^ var9;
                    return;
                case 424067006:
                default:
                    throw new IOException();
            }
        }
    }

    @Override
    public void onChatReceivedEvent(ChatReceivedEvent par0) {
        int var77;
        label261: {
            label260: {
                label259: {
                    label273: {
                        var77 = 1248340214 ^ 863112080 ^ 1266423806;
                        label245:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -1825463103) {
                            var77 = 2011210228 ^ var77;
                            ChatReceivedEvent var2 = par0;
                            IChatComponent var7 = var2.message;
                            String var8 = var7.getUnformattedText();
                            String var9 = StringUtils.stripControlCodes(var8);
                            String var6 = var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 741649250) {
                                break label273;
                            }

                            var77 = 866635569 ^ var77;
                            String var10 = var6;
                            String var3 = uryytghphp(m2503(), m2500(), var77);
                            byte var11 = (byte)((var10.contains(var3)) ? 1 : 0);
                            if (var11 != (1981897309 ^ var77)) {
                                var77 = 540475555 ^ var77;
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -1324690709) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -1324690709) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != (2054215738 ^ var77));

                                int var98 = 1104306318 ^ var77;
                                throw new IllegalAccessException("double");
                            }

                            var77 = 1897544944 ^ var77;
                            String var12 = var6;
                            StringBuilder var26 = new StringBuilder();
                            String var51 = uryytghphp(m2506(), m2500(), var77);
                            StringBuilder var27 = var26.append(var51);
                            Minecraft var52 = mc;
                            EntityPlayerSP var53 = var52.thePlayer;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 970667368) {
                                break label259;
                            }

                            var77 ^= 1169830710;
                            String var54 = var53.getName();
                            StringBuilder var28 = var27.append(var54);
                            String var29 = var28.toString();
                            byte var13 = (byte)((var12.contains(var29)) ? 1 : 0);
                            if (var13 == (1115772315 ^ var77)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 336243930) {
                                    break label261;
                                }

                                var77 = 1299092481 ^ var77;
                                String var14 = var6;
                                StringBuilder var30 = new StringBuilder();
                                String var55 = uryytghphp(m2509(), m2500(), var77);
                                StringBuilder var31 = var30.append(var55);
                                Minecraft var56 = mc;
                                EntityPlayerSP var57 = var56.thePlayer;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 2138967248) {
                                    break label273;
                                }

                                var77 ^= 940777240;
                                String var58 = var57.getName();
                                StringBuilder var32 = var31.append(var58);
                                String var33 = var32.toString();
                                byte var15 = (byte)((var14.contains(var33)) ? 1 : 0);
                                if (var15 == (939318914 ^ var77)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -1075383279) {
                                        break label273;
                                    }

                                    var77 = 525954422 ^ var77;
                                    String var16 = var6;
                                    StringBuilder var34 = new StringBuilder();
                                    String var59 = uryytghphp(m2502(), m2500(), var77);
                                    StringBuilder var35 = var34.append(var59);
                                    Minecraft var60 = mc;
                                    EntityPlayerSP var61 = var60.thePlayer;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 1160617889) {
                                        break label260;
                                    }

                                    var77 ^= 1236432197;
                                    String var62 = var61.getName();
                                    StringBuilder var36 = var35.append(var62);
                                    String var37 = var36.toString();
                                    byte var17 = (byte)((var16.contains(var37)) ? 1 : 0);
                                    if (var17 == (1628948145 ^ var77)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var77)) {
                                                case 203321825:
                                                    var77 = 922852431 ^ var77;
                                                    return;
                                                case 590512168:
                                                    break;
                                                case 1114043643:
                                                default:
                                                    break label261;
                                                case 1844155332:
                                                    return;
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 146683275) {
                                        break label260;
                                    }

                                    var77 = 571972258 ^ var77;
                                } else {
                                    label252:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var77)) {
                                            case 209311975:
                                                var77 ^= 1962705553;
                                                break label252;
                                            case 223990683:
                                            default:
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 5698314) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (933159699 ^ var77)
                                                        )
                                                     {
                                                        int var10000 = 1328314441 ^ var77;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -706683615
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                == (1116482537 ^ var77)) {
                                                            var10000 = 1190400768 ^ var77;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            case 1712648452:
                                                break label252;
                                            case 1769358440:
                                        }
                                    }
                                }
                            } else {
                                var77 = m2513(var77, 25233800);
                            }

                            Killsults var18 = this;
                            int var19 = var18.f2505;
                            Killsults var38 = this;
                            List var39 = var38.f2504;
                            int var40 = var39.size();
                            if (var19 >= var40) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 402841754) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 402841754) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != (1407870416 ^ var77));

                                    int var85 = 684454683 ^ var77;
                                    throw new RuntimeException("double");
                                }

                                var77 = 1785090338 ^ var77;
                                Killsults var20 = this;
                                byte var41 = (byte)(694553905 ^ var77);
                                var20.f2505 = var41;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 1261463945) {
                                    break label260;
                                }

                                var77 ^= 1533043624;
                            } else {
                                var77 = 822489738 ^ var77;
                            }

                            StringBuilder var21 = new StringBuilder();
                            byte var42 = (byte)((ServerUtils.isGeniuneHypixel()) ? 1 : 0);
                            String var50;
                            if (var42 != (1913024153 ^ var77)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -1875675957) {
                                    break label260;
                                }

                                var77 = 1074529598 ^ var77;
                                var50 = uryytghphp(m2504(), m2500(), var77);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -1873584839) {
                                    break label245;
                                }

                                var77 = 1912649158 ^ var77;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var77) != 202723025) {
                                        throw null;
                                    }

                                    throw new IllegalAccessException();
                                } catch (IllegalAccessException var74) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var77)) {
                                        case -706683615:
                                            var77 = 105997120 ^ var77;
                                            break;
                                        case 5698314:
                                            var77 = 2095556229 ^ var77;
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -412367071) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -412367071) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != (2063431068 ^ var77));

                                        int var86 = 1027466712 ^ var77;
                                        throw new IOException("double");
                                    }

                                    var77 = m2513(var77, 1108180398);
                                }
                            } else {
                                label230:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var77)) {
                                        case 1028354:
                                            break;
                                        case 216794190:
                                            var77 ^= 2097828634;
                                        case 1396848762:
                                            var50 = uryytghphp(m2505(), m2500(), var77);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 2019683352) {
                                                var77 ^= 1911306441;
                                                break label230;
                                            }
                                        case 572427613:
                                        default:
                                            break label259;
                                    }
                                }
                            }

                            StringBuilder var22 = var21.append(var50);
                            Killsults var43 = this;
                            List var44 = var43.f2504;
                            Killsults var63 = this;
                            int var64 = var63.f2505;
                            Object var45 = var44.get(var64);
                            String var46 = (String)var45;
                            String var65 = uryytghphp(m2507(), m2500(), var77);
                            String var4 = var6;
                            String var67 = var4.trim();
                            String var5 = uryytghphp(m2508(), m2500(), var77);
                            String[] var68 = var67.split(var5);
                            byte var70 = (byte)(2128610634 ^ var77);
                            String var69 = var68[var70];
                            String var47 = var46.replace(var65, var69);
                            StringBuilder var23 = var22.append(var47);
                            String var24 = var23.toString();
                            ChatUtil.send(var24);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -150984109) {
                                var77 ^= 853574262;
                                Killsults var25 = this;
                                int var48 = var25.f2505;
                                byte var66 = (byte)(1275103037 ^ var77);
                                int var49 = var48 + var66;
                                var25.f2505 = var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 1610889698) {
                                    var77 = 437706178 ^ var77;
                                    return;
                                }
                                break label260;
                            }
                            break label259;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -1330456590) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1211067071 ^ var77)) {
                                int var87 = 1803851767 ^ var77;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -1873584839
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1908151989 ^ var77)) {
                                    var87 = 1599264196 ^ var77;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -1825463103
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (268410380 ^ var77)) {
                                        var87 = 131039171 ^ var77;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -1075383279) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (2053472172 ^ var77)) {
                            int var99 = 1559143511 ^ var77;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 2138967248
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1441322484 ^ var77)) {
                                var99 = 1929167165 ^ var77;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 741649250
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (843412645 ^ var77)) {
                                    var99 = 1687800014 ^ var77;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 2019683352) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (250641931 ^ var77)) {
                        int var95 = 1205050627 ^ var77;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -150984109
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1848849876 ^ var77)) {
                            var95 = 165790151 ^ var77;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 970667368
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1471936858 ^ var77)) {
                                var95 = 623507584 ^ var77;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 1261463945) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1188343494 ^ var77)) {
                    int var90 = 460904613 ^ var77;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 1610889698
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1209786418 ^ var77)) {
                        var90 = 1968828414 ^ var77;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 1160617889
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1056932043 ^ var77)) {
                            var90 = 1943915049 ^ var77;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -1875675957
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1660447858 ^ var77)) {
                                var90 = 1235214867 ^ var77;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 146683275
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (451417069 ^ var77)) {
                                    var90 = 537889596 ^ var77;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 336243930) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != (1147443395 ^ var77));

        int var84 = 1216277770 ^ var77;
        throw new IOException("double");
    }

    @Override
    public void onEnable() {
        int var20 = 1057928545 ^ 1961698460 ^ 1266423806;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 83636248) {
            label160: {
                label150: {
                    label174: {
                        var20 = 449351360 ^ var20;
                        Killsults var1 = this;
                        List var5 = var1.f2504;
                        var5.clear();
                        label139:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -759675368) {
                            var20 ^= 228050037;
                            File var6 = INSULT_DIR;
                            byte var7 = (byte)((var6.exists()) ? 1 : 0);
                            if (var7 != (398511286 ^ var20)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1106877008) {
                                    break label160;
                                }

                                var20 ^= 954122826;
                                File var8 = INSULT_DIR;
                                String var9 = FileUtils.readFile(var8);
                                String var4 = var9;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2029025249) {
                                    var20 = 183249290 ^ var20;
                                    Killsults var10 = this;
                                    List var11 = var10.f2504;
                                    String var2 = var4;
                                    String var3 = uryytghphp(m2510(), m2500(), var20);
                                    String[] var16 = var2.split(var3);
                                    List var17 = Arrays.asList(var16);
                                    boolean var12 = var11.addAll(var17);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 798047153) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 798047153) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1651836423 ^ var20));

                                        int var35 = 483064089 ^ var20;
                                        throw new RuntimeException("double");
                                    }

                                    var20 = 1846909844 ^ var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1597892370) {
                                        break label160;
                                    }

                                    var20 = 1922503835 ^ var20;

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 256540442) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var21) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                            case -880458807:
                                                var20 = 1411663212 ^ var20;
                                                break;
                                            case -561080103:
                                                var20 = m2513(var20, 1451572750);
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1789356203) {
                                        break label160;
                                    }

                                    var20 = m2513(var20, 1678824351);
                                    break label150;
                                }
                                break label174;
                            }

                            label146:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                    case 235248480:
                                        var20 ^= 560501961;
                                        break label146;
                                    case 501860604:
                                    default:
                                        break label139;
                                    case 529251283:
                                        break;
                                    case 944611827:
                                        break label146;
                                }
                            }

                            Killsults var14 = this;
                            var14.m2498();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1253915655) {
                                var20 ^= 2035348699;
                                Killsults var15 = this;
                                var15.m2499();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2143642914) {
                                    var20 = 1186763310 ^ var20;
                                    break label150;
                                }
                            }
                            break label174;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -759675368) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1562770573 ^ var20));

                        int var27 = 471438369 ^ var20;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -880458807) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (176945692 ^ var20)) {
                            int var28 = 443761603 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2029025249
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1568456614 ^ var20)) {
                                var28 = 273997245 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2143642914
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1931700934 ^ var20)) {
                                    var28 = 1727084474 ^ var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -561080103
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (31319080 ^ var20)) {
                                        var28 = 1986588383 ^ var20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1253915655
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (512285104 ^ var20)) {
                                            var28 = 2119229354 ^ var20;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Killsults var13 = this;
                var13.onEnable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1243739216) {
                    var20 = 722877201 ^ var20;
                    return;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 311438553) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (629432538 ^ var20)) {
                        int var33 = 1655200484 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1243739216
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1228163461 ^ var20)) {
                            var33 = 32267444 ^ var20;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1597892370) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2037031780 ^ var20)) {
                    int var36 = 1532365665 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1789356203
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1227233894 ^ var20)) {
                        var36 = 2127028198 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1106877008
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (45516597 ^ var20)) {
                            var36 = 2016691550 ^ var20;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 83636248) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1056688574 ^ var20));

            int var10000 = 1111854068 ^ var20;
            throw new IllegalAccessException("double");
        }
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    private void m2498() {
        int var25;
        label362: {
            label338: {
                label337: {
                    label351: {
                        var25 = 200788776 ^ 763701293 ^ 1266423806;
                        label239:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1752672219) {
                            var25 ^= 790551057;

                            Exception var10000;
                            label333: {
                                label332: {
                                    label331: {
                                        label330: {
                                            label329: {
                                                label328: {
                                                    label327: {
                                                        label326: {
                                                            label325: {
                                                                label324: {
                                                                    label346: {
                                                                        Scanner var5;
                                                                        try {
                                                                            String var1 = uryytghphp(
                                                                                m2511(), m2500(), var25
                                                                            );
                                                                            NetworkingUtils.HttpResponse var6 = NetworkingUtils.httpsConnection(
                                                                                var1
                                                                            );
                                                                            NetworkingUtils.HttpResponse var4 = var6;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                                != 276920146) {
                                                                                break label351;
                                                                            }

                                                                            var25 ^= 117274869;
                                                                            NetworkingUtils.HttpResponse var7 = var4;
                                                                            if (var7 == null) {
                                                                                break label346;
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                                != 661303546) {
                                                                                break label337;
                                                                            }

                                                                            var25 ^= 1672298373;
                                                                            NetworkingUtils.HttpResponse var8 = var4;
                                                                            int var9 = var8.getResponse();
                                                                            short var2 = (short)(658532690 ^ var25);
                                                                            if (var9 != var2) {
                                                                                break label324;
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                                != 973294801) {
                                                                                break label337;
                                                                            }

                                                                            var25 ^= 1674306214;
                                                                            NetworkingUtils.HttpResponse var3 = var4;
                                                                            String var21 = var3.getContent();
                                                                            Scanner var10 = new Scanner(var21);
                                                                            var5 = var10;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                                != 610032098) {
                                                                                break label338;
                                                                            }

                                                                            var25 ^= 2042859036;
                                                                        } catch (Exception var32) {
                                                                            var10000 = var32;
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var25
                                                                            )) {
                                                                                case -1513714070:
                                                                                    break label329;
                                                                                case -1176519840:
                                                                                    break label330;
                                                                                case -364893951:
                                                                                    break label326;
                                                                                case 276920146:
                                                                                    break label328;
                                                                                case 610032098:
                                                                                    break label331;
                                                                                case 661303546:
                                                                                    break label332;
                                                                                case 973294801:
                                                                                    break label327;
                                                                                default:
                                                                                    throw new IOException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }

                                                                        while (true) {
                                                                            try {
                                                                                Scanner var11 = var5;
                                                                                byte var12 = (byte)((var11.hasNextLine()) ? 1 : 0);
                                                                                if (var12 == (1028130080 ^ var25)) {
                                                                                    break;
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var25
                                                                                    )
                                                                                    != -364893951) {
                                                                                    break label239;
                                                                                }

                                                                                var25 ^= 712241740;
                                                                                Killsults var13 = this;
                                                                                List var14 = var13.f2504;
                                                                                Scanner var19 = var5;
                                                                                String var20 = var19.nextLine();
                                                                                boolean var15 = var14.add(var20);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var25
                                                                                    )
                                                                                    != -1176519840) {
                                                                                    break label362;
                                                                                }
                                                                            } catch (Exception var31) {
                                                                                var10000 = var31;
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var25
                                                                                )) {
                                                                                    case -1513714070:
                                                                                        break label329;
                                                                                    case -1176519840:
                                                                                        break label330;
                                                                                    case -364893951:
                                                                                        break label326;
                                                                                    case 276920146:
                                                                                        break label328;
                                                                                    case 610032098:
                                                                                        break label331;
                                                                                    case 661303546:
                                                                                        break label332;
                                                                                    case 973294801:
                                                                                        break label327;
                                                                                    default:
                                                                                        throw new IOException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }

                                                                            var25 = m2513(var25, 1230231367);

                                                                            label304: {
                                                                                label303: {
                                                                                    label302: {
                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var25
                                                                                                )
                                                                                                != 115990587) {
                                                                                                throw null;
                                                                                            }
                                                                                        } catch (IllegalAccessException var30) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var25
                                                                                            )) {
                                                                                                case -1702606301:
                                                                                                    break label302;
                                                                                                case -213843622:
                                                                                                    break label303;
                                                                                                default:
                                                                                                    throw new IOException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        try {
                                                                                            throw new IllegalAccessException();
                                                                                        } catch (IllegalAccessException var29) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var25
                                                                                            )) {
                                                                                                case -1702606301:
                                                                                                    break;
                                                                                                case -213843622:
                                                                                                    break label303;
                                                                                                default:
                                                                                                    throw new IOException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    var25 = 1681551607 ^ var25;
                                                                                    break label304;
                                                                                }

                                                                                var25 = 1224923544 ^ var25;
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                                != -1151873640) {
                                                                                break label351;
                                                                            }

                                                                            var25 ^= 706935955;
                                                                        }

                                                                        var25 = m2513(var25, 1777390829);

                                                                        try {
                                                                            Scanner var18 = var5;
                                                                            var18.close();
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                                != -1513714070) {
                                                                                break label362;
                                                                            }

                                                                            var25 ^= 2008704948;
                                                                            break label325;
                                                                        } catch (Exception var28) {
                                                                            var10000 = var28;
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var25
                                                                            )) {
                                                                                case -1513714070:
                                                                                    break label329;
                                                                                case -1176519840:
                                                                                    break label330;
                                                                                case -364893951:
                                                                                    break label326;
                                                                                case 276920146:
                                                                                    break label328;
                                                                                case 610032098:
                                                                                    break label331;
                                                                                case 661303546:
                                                                                    break label332;
                                                                                case 973294801:
                                                                                    break label327;
                                                                                default:
                                                                                    throw new IOException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }
                                                                    }

                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                                                            case 93033009:
                                                                                var25 ^= 1743773798;
                                                                                break label325;
                                                                            case 108221392:
                                                                                break;
                                                                            case 1529014901:
                                                                            default:
                                                                                break label337;
                                                                            case 1853165906:
                                                                                break label325;
                                                                        }
                                                                    }
                                                                }

                                                                var25 ^= 71491555;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 404075465) {
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                                                        case 64316040:
                                                                            var25 ^= 1462856140;
                                                                        case 1943165607:
                                                                            label204: {
                                                                                label203: {
                                                                                    label380: {
                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var25
                                                                                                )
                                                                                                != 19199325) {
                                                                                                throw null;
                                                                                            }
                                                                                        } catch (IOException var27) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var25
                                                                                            )) {
                                                                                                case -1583415893:
                                                                                                    break label380;
                                                                                                case 1740033145:
                                                                                                    break label203;
                                                                                                default:
                                                                                                    throw new IOException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        try {
                                                                                            throw new IOException();
                                                                                        } catch (IOException var26) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var25
                                                                                            )) {
                                                                                                case -1583415893:
                                                                                                    break;
                                                                                                case 1740033145:
                                                                                                    break label203;
                                                                                                default:
                                                                                                    throw new IOException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    var25 ^= 1690886834;
                                                                                    break label204;
                                                                                }

                                                                                var25 ^= 1007543432;
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                                == -2015762376) {
                                                                                var25 = m2513(var25, 956117629);
                                                                                return;
                                                                            }
                                                                            break label337;
                                                                        case 508317351:
                                                                        default:
                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var25
                                                                                        )
                                                                                        != 1076919249
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var25
                                                                                    )
                                                                                    == (2101727844 ^ var25)) {
                                                                                    int var45 = 803182555 ^ var25;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var25
                                                                                            )
                                                                                            == -1702606301
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var25
                                                                                            )
                                                                                            == (1963550438 ^ var25)) {
                                                                                        int var46 = 1777686831 ^ var25;
                                                                                        throw new IllegalAccessException(
                                                                                            "double"
                                                                                        );
                                                                                    }
                                                                                }
                                                                            }
                                                                        case 1995509607:
                                                                    }
                                                                }
                                                            }
                                                            break label351;
                                                        }

                                                        var25 ^= 734165995;
                                                        break label333;
                                                    }

                                                    var25 ^= 835327825;
                                                    break label333;
                                                }

                                                var25 = m2513(var25, 1419399201);
                                                break label333;
                                            }

                                            var25 ^= 1110617862;
                                            break label333;
                                        }

                                        var25 = m2513(var25, 28412327);
                                        break label333;
                                    }

                                    var25 ^= 1375860215;
                                    break label333;
                                }

                                var25 ^= 1382492372;
                            }

                            Exception var16 = var10000;
                            Exception var22 = var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1269565864) {
                                var25 = 414996671 ^ var25;
                                Exception var17 = var22;
                                var17.printStackTrace();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1907438496) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -213843622) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1364727673 ^ var25)) {
                                            int var39 = 1070984315 ^ var25;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1907438496
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1311246235 ^ var25)) {
                                                int var40 = 360361897 ^ var25;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                var25 = 640690446 ^ var25;
                                return;
                            }
                            break label351;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1752672219) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1092471939 ^ var25)) {
                                int var37 = 613574165 ^ var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -364893951
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (724900264 ^ var25)) {
                                    var37 = 1492998547 ^ var25;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1740033145) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (811813695 ^ var25)) {
                            int var50 = 2061362545 ^ var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1151873640
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1814507817 ^ var25)) {
                                var50 = 1725880836 ^ var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1269565864
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1517712885 ^ var25)) {
                                    var50 = 1427160451 ^ var25;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 404075465
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (357465731 ^ var25)) {
                                        var50 = 211038760 ^ var25;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 276920146
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (452811829 ^ var25)) {
                                            var50 = 1375515789 ^ var25;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 973294801) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (37058593 ^ var25)) {
                        int var47 = 1851404963 ^ var25;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 661303546
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (2089789136 ^ var25)) {
                            var47 = 516252892 ^ var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -2015762376
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (18581845 ^ var25)) {
                                var47 = 1622207795 ^ var25;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 610032098) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (1082642152 ^ var25));

            int var44 = 419880983 ^ var25;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1513714070) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (446010842 ^ var25)) {
                int var41 = 1061870085 ^ var25;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1176519840
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (613023430 ^ var25)) {
                    var41 = 1078870903 ^ var25;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1583415893
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (162320349 ^ var25)) {
                        var41 = 1846476172 ^ var25;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    private void m2499() {
        int var8 = 654015399 ^ 729565209 ^ 1266423806;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 936976898) {
            var8 = 373071290 ^ var8;
            File var1 = INSULT_DIR;
            String var2 = uryytghphp(m2512(), m2500(), var8);
            Killsults var3 = this;
            List var5 = var3.f2504;
            String var4 = String.join(var2, var5);
            FileUtils.writeFile(var1, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -2042769454) {
                var8 = 919181690 ^ var8;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 812712963) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1368808893 ^ var8)) {
                        int var11 = 503792699 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -2042769454
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1950089450 ^ var8)) {
                            var11 = 654157400 ^ var8;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 936976898) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (122749948 ^ var8));

            int var10000 = 1748557239 ^ var8;
            throw new IllegalAccessException("double");
        }
    }

    static {
        f2508[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2508[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2508[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f2508[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f2508[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f2508[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f2508[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f2508[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2508[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2508[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2508[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f2508[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f2508[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f2508[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2508[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var8 = 507436931 ^ 212446948 ^ Integer.parseInt("924632909");
        int var5 = new Random(7298125346474328118L).nextInt();
        f2506 = -1480384154 ^ var5;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 744337745) {
            var8 = 1536574922 ^ var8;
            File var1 = Client.DIRECTORY;
            String var2 = uryytghphp(m2501(), m2500(), var8);
            File var0 = new File(var1, var2);
            INSULT_DIR = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -252731645) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (756235319 ^ var8)) {
                    int var10000 = 1114724632 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 744337745
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (956880504 ^ var8)) {
                        var10000 = 1111485546 ^ var8;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static String uryytghphp(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m2500() {
        return new byte[]{
            6,
            90,
            63,
            7,
            56,
            3,
            81,
            115,
            60,
            53,
            110,
            75,
            19,
            8,
            68,
            85,
            72,
            35,
            83,
            96,
            17,
            74,
            74,
            123,
            74,
            72,
            120,
            85,
            15,
            22,
            37,
            21,
            78,
            41,
            35,
            5,
            26,
            121,
            69,
            50,
            58,
            11,
            70,
            26,
            106,
            94,
            88,
            76,
            23,
            69,
            38,
            125,
            115,
            100,
            63
        };
    }

    private static byte[] m2501() {
        return new byte[]{
            -54,
            -108,
            14,
            121,
            0,
            83,
            99,
            46,
            5,
            107,
            92,
            9,
            34,
            72,
            124,
            0,
            122,
            102,
            106,
            33,
            35,
            85,
            123,
            58,
            114,
            9,
            74,
            16
        };
    }

    private static byte[] m2502() {
        return new byte[]{
            -50,
            -99,
            14,
            88,
            12,
            78,
            96,
            34,
            4,
            35,
            86,
            30,
            42,
            89,
            124,
            23,
            124,
            111,
            101,
            42,
            32,
            28,
            126,
            57,
            123,
            29,
            64,
            7,
            55,
            72,
            28,
            1,
            118,
            121,
            23,
            29,
            44,
            44,
            116,
            106,
            14,
            93,
            119,
            65,
            82,
            27,
            96,
            93,
            46,
            21,
            30,
            41,
            71,
            124
        };
    }

    private static byte[] m2503() {
        return new byte[]{-55, -100, 7, 12};
    }

    private static byte[] m2504() {
        return new byte[]{-64, -106, 6, 29, 12, 81, 102, 33, 5, 45};
    }

    private static byte[] m2505() {
        return new byte[0];
    }

    private static byte[] m2506() {
        return new byte[]{-55, -105, 14, 86, 11, 73, 101, 97};
    }

    private static byte[] m2507() {
        return new byte[]{-54, -108, 13, 68, 14, 66, 97, 41, 15, 96, 92, 3, 33, 85, 114, 22, 120, 104};
    }

    private static byte[] m2508() {
        return new byte[]{-54, -108, 13, 31};
    }

    private static byte[] m2509() {
        return new byte[]{-54, -109, 8, 68, 15, 82, 104, 49, 10, 102, 88, 92};
    }

    private static byte[] m2510() {
        return new byte[]{-50, -106, 9, 59};
    }

    private static byte[] m2511() {
        return new byte[]{
            -55,
            -108,
            15,
            87,
            11,
            66,
            103,
            63,
            8,
            119,
            95,
            9,
            35,
            10,
            119,
            79,
            126,
            52,
            103,
            32,
            32,
            26,
            122,
            52,
            121,
            83,
            78,
            10,
            59,
            77,
            20,
            80,
            126,
            121,
            16,
            69,
            44,
            35,
            113,
            117,
            11,
            73,
            118,
            71,
            89,
            25,
            110,
            23,
            35,
            24,
            23,
            34,
            67,
            40,
            12,
            86,
            108,
            105,
            51,
            126,
            50,
            78,
            67,
            103,
            6,
            52,
            125,
            70,
            60,
            89,
            100,
            45,
            19,
            14,
            83,
            74,
            124,
            19,
            79,
            27,
            121,
            32,
            101,
            67,
            37,
            105,
            35,
            91,
            29,
            82,
            52,
            71,
            73,
            20,
            1,
            106,
            61,
            16,
            46,
            44,
            111,
            70,
            124,
            127,
            118,
            102,
            75,
            41,
            80,
            97,
            55,
            2,
            15,
            92,
            11,
            27,
            103,
            25,
            8,
            98,
            95,
            10,
            35,
            95,
            119,
            79,
            126,
            118,
            103,
            51,
            32,
            18,
            122,
            45,
            121,
            82,
            78,
            6,
            59,
            77,
            20,
            72,
            126,
            125,
            16,
            67,
            44,
            52,
            113,
            108,
            11,
            78,
            118,
            81,
            89,
            69,
            110,
            0,
            35,
            15,
            23,
            56
        };
    }

    private static byte[] m2512() {
        return new byte[]{-55, -106, 10, 56};
    }

    private static int m2513(int par0, int par1) {
        return par0 ^ par1;
    }
}
