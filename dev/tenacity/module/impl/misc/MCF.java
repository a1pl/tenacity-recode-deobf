package dev.tenacity.module.impl.misc;


import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.ui.notifications.NotificationType;
import dev.tenacity.module.Category;
import dev.tenacity.commands.impl.FriendCommand;
import dev.tenacity.module.Module;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.StringUtils;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class MCF extends Module {
    private boolean f3121;
    private static int f3122;
    private transient int f3123;
    private static String[] f3124 = new String[15];

    public MCF() {
        super("MCF", Category.MISC, "middle click friends");
        int var7 = 1314940665 ^ 387234986;
        
        String var2 = "MCF";
        Category var3 = Category.MISC;
        String var4 = "middle click friends";
        
        var7 = m3308(var7, 1412625507);
        var7 = 1978639116 ^ 1026189609 ^ Integer.parseInt("1166271509");
        this.f3123 = 1179362880 ^ f3122;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                case 163050555:
                    var7 ^= 187320106;
                case 1350989040:
                    var7 = 302168389 ^ var7;
                    return;
                case 682631287:
                default:
                    throw new IOException();
                case 1891489594:
            }
        }
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        int var75;
        label343: {
            label342: {
                label341: {
                    label382: {
                        label398: {
                            byte var5;
                            label356: {
                                var75 = 864177427 ^ 598040741 ^ 1811149267;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -559488213) {
                                    var75 ^= 1328336034;
                                    Minecraft var2 = mc;
                                    byte var8 = (byte)((var2.inGameHasFocus) ? 1 : 0);
                                    if (var8 == (888672455 ^ var75)) {
                                        var75 = m3308(var75, 1179185180);
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1480554951) {
                                        var75 ^= 101302442;
                                        Minecraft var9 = mc;
                                        GameSettings var10 = var9.gameSettings;
                                        KeyBinding var11 = var10.keyBindPickBlock;
                                        byte var12 = (byte)((var11.isKeyDown()) ? 1 : 0);
                                        var5 = var12;
                                        label331:
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1752267927) {
                                            var75 ^= 1318503685;
                                            byte var13 = var5;
                                            if (var13 != (2087130472 ^ var75)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -482825405) {
                                                    break label398;
                                                }

                                                var75 ^= 1273136163;
                                                MCF var14 = this;
                                                byte var15 = (byte)((var14.f3121) ? 1 : 0);
                                                if (var15 != (931500363 ^ var75)) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var75)) {
                                                            case 194182660:
                                                                var75 ^= 2032005885;
                                                                break label356;
                                                            case 444285182:
                                                                break;
                                                            case 928178110:
                                                            default:
                                                                break label398;
                                                            case 1197618387:
                                                                break label356;
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -1137931687) {
                                                    break label331;
                                                }

                                                var75 = 1820845172 ^ var75;
                                                Minecraft var16 = mc;
                                                MovingObjectPosition var17 = var16.objectMouseOver;
                                                if (var17 == null) {
                                                    var75 = 699569636 ^ var75;
                                                    return;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -669799942) {
                                                    break label382;
                                                }

                                                var75 = 2035546597 ^ var75;
                                                Minecraft var18 = mc;
                                                MovingObjectPosition var19 = var18.objectMouseOver;
                                                Entity var20 = var19.entityHit;
                                                byte var21 = (byte)((var20 instanceof EntityPlayer) ? 1 : 0);
                                                if (var21 == (575769818 ^ var75)) {
                                                    var75 = m3308(var75, 1356950529);
                                                    return;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 311191249) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 311191249) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                            != (1875068657 ^ var75)
                                                    );

                                                    int var98 = 21426434 ^ var75;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var75 = 1600374930 ^ var75;
                                                Minecraft var22 = mc;
                                                MovingObjectPosition var23 = var22.objectMouseOver;
                                                Entity var24 = var23.entityHit;
                                                EntityPlayer var25 = (EntityPlayer)var24;
                                                EntityPlayer var6 = var25;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -376298941) {
                                                    break label341;
                                                }

                                                var75 ^= 711181815;
                                                EntityPlayer var26 = var6;
                                                String var27 = var26.getName();
                                                String var28 = StringUtils.stripControlCodes(var27);
                                                String var7 = var28;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -1165226502) {
                                                    break label341;
                                                }

                                                var75 = 1567285941 ^ var75;
                                                String var29 = var7;
                                                byte var30 = (byte)((FriendCommand.isFriend(var29)) ? 1 : 0);
                                                if (var30 != (171664138 ^ var75)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1373313104) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1373313104
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                != (916096863 ^ var75)
                                                        );

                                                        int var86 = 50286811 ^ var75;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var75 = 1282472755 ^ var75;
                                                    List var36 = FriendCommand.friends;
                                                    String var43 = var7;
                                                    Predicate var44 = par1 -> {
                                                        int var7x = 881609500 ^ 872294451 ^ 767055763;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 1448191457) {
                                                            var7x = 2141167325 ^ var7x;
                                                            String var2x = par1;
                                                            String var3x = var43;
                                                            return var2x.equalsIgnoreCase(var3x);
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -1431481590
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x)
                                                                == (190106678 ^ var7x)) {
                                                                int var10000x = 1127861547 ^ var7x;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x)
                                                                        == 1448191457
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x)
                                                                        == (1231973554 ^ var7x)) {
                                                                    var10000x = 1179141246 ^ var7x;
                                                                    throw new IOException();
                                                                }
                                                            }
                                                        }
                                                    };
                                                    boolean var37 = var36.removeIf(var44);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 844939722) {
                                                        break label382;
                                                    }

                                                    var75 = 494806520 ^ var75;
                                                    NotificationType var38 = NotificationType.SUCCESS;
                                                    String var45 = mkquuigvnx(m3305(), m3301(), var75);
                                                    StringBuilder var51 = new StringBuilder();
                                                    String var60 = mkquuigvnx(m3306(), m3301(), var75);
                                                    StringBuilder var52 = var51.append(var60);
                                                    String var61 = var7;
                                                    StringBuilder var53 = var52.append(var61);
                                                    String var62 = mkquuigvnx(m3307(), m3301(), var75);
                                                    StringBuilder var54 = var53.append(var62);
                                                    String var55 = var54.toString();
                                                    float var63 = 2.0F;
                                                    NotificationManager.post(var38, var45, var55, var63);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -642912758) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -642912758
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                != (317137989 ^ var75)
                                                        );

                                                        int var10000 = 1218143237 ^ var75;
                                                        throw new IOException("double");
                                                    }

                                                    var75 = 1505612602 ^ var75;

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var75) != 39840387) {
                                                            throw null;
                                                        }

                                                        throw new IOException();
                                                    } catch (IOException var68) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var75)) {
                                                            case 339965912:
                                                                var75 = 1169831183 ^ var75;
                                                                break;
                                                            case 1232475568:
                                                                var75 = 1310497090 ^ var75;
                                                                break;
                                                            default:
                                                                throw new IllegalAccessException("Error in hash");
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 965926818) {
                                                        break label343;
                                                    }

                                                    var75 = m3308(var75, 1403092057);
                                                } else {
                                                    var75 = m3308(var75, 588336506);
                                                    List var31 = FriendCommand.friends;
                                                    String var3 = var7;
                                                    boolean var32 = var31.add(var3);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1230074753) {
                                                        break label342;
                                                    }

                                                    var75 = 1680549576 ^ var75;
                                                    NotificationType var33 = NotificationType.SUCCESS;
                                                    String var41 = mkquuigvnx(m3302(), m3301(), var75);
                                                    StringBuilder var4 = new StringBuilder();
                                                    String var56 = mkquuigvnx(m3303(), m3301(), var75);
                                                    StringBuilder var47 = var4.append(var56);
                                                    String var57 = var7;
                                                    StringBuilder var48 = var47.append(var57);
                                                    String var58 = mkquuigvnx(m3304(), m3301(), var75);
                                                    StringBuilder var49 = var48.append(var58);
                                                    String var50 = var49.toString();
                                                    float var59 = 2.0F;
                                                    NotificationManager.post(var33, var41, var50, var59);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1745372610) {
                                                        break label331;
                                                    }

                                                    var75 = 1502752533 ^ var75;
                                                }

                                                boolean var34 = FriendCommand.save();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -1533461144) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -1533461144) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (560154073 ^ var75)
                                                    );

                                                    int var91 = 1723666418 ^ var75;
                                                    throw new IOException("double");
                                                }

                                                var75 = 439961545 ^ var75;
                                                MCF var35 = this;
                                                byte var42 = (byte)(246046821 ^ var75);
                                                var35.f3121 = (var42 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1968374560) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1968374560) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                            == (406402990 ^ var75)) {
                                                            int var89 = 2142750443 ^ var75;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 339965912
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                    == (1968787735 ^ var75)) {
                                                                var89 = 1005566194 ^ var75;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                var75 = 553860227 ^ var75;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 2102060857) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 2102060857) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (760943464 ^ var75)
                                                    );

                                                    int var88 = 253746442 ^ var75;
                                                    throw new IOException("double");
                                                }

                                                label288:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var75)) {
                                                        case 207096918:
                                                            var75 ^= 1130031205;
                                                            break label288;
                                                        case 793342859:
                                                        default:
                                                            break label343;
                                                        case 1334876826:
                                                            break;
                                                        case 1814557808:
                                                            break label288;
                                                    }
                                                }

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var75) != 51921224) {
                                                        throw null;
                                                    }

                                                    throw new RuntimeException();
                                                } catch (RuntimeException var67) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var75)) {
                                                        case 1738384403:
                                                            var75 = 488116711 ^ var75;
                                                            break;
                                                        case 1744692330:
                                                            var75 = 1024727528 ^ var75;
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1889719509) {
                                                    var75 = m3308(var75, 56313278);
                                                    return;
                                                }
                                                break label342;
                                            }

                                            var75 ^= 855602910;
                                            break label356;
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -1137931687) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1187548534 ^ var75)) {
                                        int var102 = 424487304 ^ var75;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1752267927
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (26615662 ^ var75)) {
                                            var102 = 1488305438 ^ var75;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 1745372610
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (313880650 ^ var75)) {
                                                var102 = 764845783 ^ var75;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1480554951
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (288156959 ^ var75)) {
                                                    var102 = 2141834705 ^ var75;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -559488213
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                            == (1238382278 ^ var75)) {
                                                        var102 = 1719001253 ^ var75;
                                                        throw new IOException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            byte var39 = var5;
                            if (var39 == (1318609846 ^ var75)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1958944178) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1958944178) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (765450998 ^ var75));

                                    int var108 = 781742006 ^ var75;
                                    throw new RuntimeException("double");
                                }

                                var75 = 75020556 ^ var75;
                                MCF var40 = this;
                                byte var46 = (byte)(1256250042 ^ var75);
                                var40.f3121 = (var46 != 0);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1460065746) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1460065746) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (2098719620 ^ var75));

                                    int var107 = 450929757 ^ var75;
                                    throw new RuntimeException("double");
                                }

                                var75 = 944781921 ^ var75;
                            } else {
                                var75 = m3308(var75, 1009288045);
                            }

                            return;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -482825405) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (1464795164 ^ var75));

                        int var109 = 1498312375 ^ var75;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 844939722) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1193205134 ^ var75)) {
                            int var99 = 1019256013 ^ var75;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -669799942
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1184723979 ^ var75)) {
                                var99 = 1391646359 ^ var75;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1786312997
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1956282940 ^ var75)) {
                                    var99 = 1039261039 ^ var75;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1744692330) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1553770523 ^ var75)) {
                        int var95 = 639280692 ^ var75;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1165226502
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (271701545 ^ var75)) {
                            var95 = 463478806 ^ var75;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -376298941
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (804899148 ^ var75)) {
                                var95 = 1364237936 ^ var75;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -1889719509) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (999884874 ^ var75)) {
                    int var92 = 1935982049 ^ var75;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 1230074753
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1931106953 ^ var75)) {
                        var92 = 199299772 ^ var75;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 1738384403
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (139146677 ^ var75)) {
                            var92 = 1709829082 ^ var75;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 965926818) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (2062870131 ^ var75));

        int var87 = 457275107 ^ var75;
        throw new IllegalAccessException("double");
    }

    static {
        f3124[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f3124[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f3124[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f3124[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f3124[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f3124[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f3124[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f3124[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f3124[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f3124[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f3124[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f3124[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f3124[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f3124[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f3124[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(-9022985718819594971L).nextInt();
        f3122 = -1778837229 ^ var3;
    }

    public static String mkquuigvnx(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m3301() {
        return new byte[]{
            104,
            11,
            73,
            116,
            102,
            24,
            106,
            121,
            112,
            81,
            104,
            66,
            39,
            36,
            121,
            37,
            67,
            105,
            101,
            63,
            90,
            54,
            102,
            36,
            110,
            8,
            124,
            76
        };
    }

    private static byte[] m3302() {
        return new byte[]{
            -89,
            -58,
            112,
            3,
            95,
            91,
            89,
            36,
            64,
            4,
            89,
            30,
            30,
            113,
            64,
            52,
            112,
            16,
            85,
            110,
            107,
            106,
            95,
            116,
            87,
            94,
            79,
            29,
            88,
            73
        };
    }

    private static byte[] m3303() {
        return new byte[]{
            -89,
            -58,
            112,
            28,
            95,
            70,
            89,
            56,
            64,
            65,
            89,
            17,
            30,
            103,
            64,
            113,
            112,
            125,
            85,
            97,
            107,
            107,
            95,
            98,
            87,
            25,
            79,
            30,
            88,
            73,
            120,
            47,
            95,
            76,
            83,
            38,
            67,
            1,
            88,
            1,
            22,
            54,
            64,
            99,
            122,
            49,
            86,
            127,
            106,
            110,
            87,
            54
        };
    }

    private static byte[] m3304() {
        return new byte[]{-89, -58, 112, 100};
    }

    private static byte[] m3305() {
        return new byte[]{
            -89,
            -63,
            122,
            2,
            84,
            94,
            82,
            38,
            68,
            5,
            89,
            25,
            20,
            112,
            75,
            49,
            123,
            18,
            81,
            111,
            107,
            109,
            85,
            117,
            92,
            91,
            68,
            31,
            92,
            72
        };
    }

    private static byte[] m3306() {
        return new byte[]{
            -89,
            -63,
            122,
            29,
            84,
            67,
            82,
            58,
            68,
            64,
            89,
            22,
            20,
            102,
            75,
            116,
            123,
            127,
            81,
            96,
            107,
            108,
            85,
            52,
            92,
            80,
            68,
            21,
            92,
            84,
            120,
            38,
            85,
            77,
            88,
            63,
            72,
            71,
            92,
            21,
            22,
            99,
            74,
            124,
            113,
            56,
            93,
            103,
            110,
            99,
            87,
            98,
            93,
            24,
            78,
            15,
            80,
            84,
            125,
            49,
            87,
            69,
            89,
            105
        };
    }

    private static byte[] m3307() {
        return new byte[]{-89, -63, 122, 101};
    }

    private static int m3308(int par0, int par1) {
        return par1 ^ par0;
    }
}
