package dev.tenacity.utils.player;

import dev.tenacity.utils.player.RotationUtils;
import dev.tenacity.module.impl.combat.AntiBot;
import dev.tenacity.module.impl.combat.Teams;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.function.ToDoubleFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class TargetUtils {
    private static final Minecraft f2531;
    private static int f2532;
    private transient int f2533;
    private static String[] f2534 = new String[18];

    private TargetUtils() {
        super();
        int var4 = 378945793 ^ 44037468;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 114481533:
                    var4 = 1213122336 ^ var4;
                case 1210587318:
                    var4 = 619642433 ^ 255749632 ^ Integer.parseInt("2006442812");
                    this.f2533 = 1200064635 ^ f2532;
                    var4 = 1823035163 ^ var4;
                    var4 = 1201225058 ^ var4;
                    return;
                case 984321945:
                    break;
                case 1144383050:
                default:
                    throw new IOException();
            }
        }
    }

    public static EntityPlayer findClosest(double par0, boolean par1) {
        int var51 = 844600798 ^ 772676955 ^ 746006594;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -2123037127) {
            var51 = 630184471 ^ var51;
            Minecraft var3 = f2531;
            WorldClient var14 = var3.theWorld;
            if (var14 == null) {
                var51 = m2627(var51, 1114547167);
                return null;
            }

            label401: {
                label387:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1391733120) {
                    label427: {
                        label380: {
                            label379: {
                                label428: {
                                    label377: {
                                        label376: {
                                            var51 = 779927974 ^ var51;
                                            Minecraft var15 = f2531;
                                            EntityPlayerSP var16 = var15.thePlayer;
                                            if (var16 == null) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -554837071) {
                                                    var51 = 1813144185 ^ var51;
                                                    return null;
                                                }
                                            } else {
                                                var51 ^= 861623004;
                                                Object var17 = null;
                                                EntityPlayer var7 = (EntityPlayer)var17;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1144474960) {
                                                    var51 = 2015667907 ^ var51;
                                                    double var18 = Double.MAX_VALUE;
                                                    double var8 = var18;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -2062386357) {
                                                        break label376;
                                                    }

                                                    var51 = 328453348 ^ var51;
                                                    Minecraft var20 = f2531;
                                                    WorldClient var21 = var20.theWorld;
                                                    List var22 = var21.playerEntities;
                                                    Iterator var23 = var22.iterator();
                                                    Iterator var10 = var23;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 428612715) {
                                                        var51 = 823474440 ^ var51;

                                                        label370:
                                                        while (true) {
                                                            Iterator var24 = var10;
                                                            byte var25 = (byte)((var24.hasNext()) ? 1 : 0);
                                                            if (var25 == (1378138757 ^ var51)) {
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                                                                        case 254245701:
                                                                            var51 = 55348169 ^ var51;
                                                                            return var7;
                                                                        case 510369306:
                                                                        default:
                                                                            break label377;
                                                                        case 675931668:
                                                                            return var7;
                                                                        case 846722660:
                                                                    }
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1859791830
                                                                )
                                                             {
                                                                break label428;
                                                            }

                                                            var51 = 1348746901 ^ var51;
                                                            Iterator var27 = var10;
                                                            Object var28 = var27.next();
                                                            EntityPlayer var29 = (EntityPlayer)var28;
                                                            EntityPlayer var11 = var29;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 302260352) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                            != 302260352
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        != (1808883283 ^ var51)
                                                                );

                                                                int var86 = 1352399458 ^ var51;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            var51 = 735383467 ^ var51;
                                                            EntityPlayer var30 = var11;
                                                            Minecraft var4 = f2531;
                                                            EntityPlayerSP var46 = var4.thePlayer;
                                                            if (var30 == var46) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                    != 1286364633) {
                                                                    break label428;
                                                                }

                                                                var51 = 1760591364 ^ var51;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                    != 187674106) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                != 187674106
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                            != (1326686921 ^ var51)
                                                                    );

                                                                    int var85 = 1489629853 ^ var51;
                                                                    throw new IOException("double");
                                                                }

                                                                var51 = 1823029569 ^ var51;

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)
                                                                        != 146596064) {
                                                                        throw null;
                                                                    }

                                                                    throw new RuntimeException();
                                                                } catch (RuntimeException var54) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var51)) {
                                                                        case -1924890760:
                                                                            var51 = m2627(var51, 2118290362);
                                                                            break;
                                                                        case 1852205041:
                                                                            var51 = 1109837995 ^ var51;
                                                                            break;
                                                                        default:
                                                                            throw new RuntimeException("Error in hash");
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        != 2135958187) {
                                                                        break label387;
                                                                    }

                                                                    var51 = 1036959440 ^ var51;
                                                                }
                                                            } else {
                                                                var51 ^= 1476669306;
                                                                EntityPlayer var31 = var11;
                                                                boolean var47 = par1;
                                                                byte var32 = (byte)((m2624(var31, var47)) ? 1 : 0);
                                                                if (var32 == (1905370305 ^ var51)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        != -1936906741) {
                                                                        break label427;
                                                                    }

                                                                    var51 ^= 1111524073;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        != -1635176127) {
                                                                        break label427;
                                                                    }

                                                                    var51 = 161864015 ^ var51;

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)
                                                                            != 21140643) {
                                                                            throw null;
                                                                        }

                                                                        throw new IOException();
                                                                    } catch (IOException var53) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var51)) {
                                                                            case -743965895:
                                                                                var51 = 248202032 ^ var51;
                                                                                break;
                                                                            case 163066433:
                                                                                var51 = 361282079 ^ var51;
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                            != -1510088007) {
                                                                            break label427;
                                                                        }

                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var51
                                                                            )) {
                                                                                case 13370190:
                                                                                    break;
                                                                                case 104024151:
                                                                                    var51 ^= 1721435858;
                                                                                    continue label370;
                                                                                case 684548080:
                                                                                default:
                                                                                    break label401;
                                                                                case 972372664:
                                                                                    continue label370;
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    var51 = m2627(var51, 394415513);
                                                                    EntityPlayer var33 = var11;
                                                                    double var34 = m2625(var33);
                                                                    double var12 = var34;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        != 815745731) {
                                                                        break label379;
                                                                    }

                                                                    var51 ^= 1306779861;
                                                                    double var36 = var12;
                                                                    double var5 = par0;
                                                                    double var92;
                                                                    int var38 = (var92 = var36 - var5) == 0.0
                                                                        ? 0
                                                                        : (var92 < 0.0 ? -1 : 1);
                                                                    if (var38 <= (737151373 ^ var51)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                            != 1602243689) {
                                                                            break label379;
                                                                        }

                                                                        var51 = 849112981 ^ var51;
                                                                        double var39 = var12;
                                                                        double var48 = var8;
                                                                        double var93;
                                                                        int var41 = (var93 = var39 - var48) == 0.0
                                                                            ? 0
                                                                            : (var93 < 0.0 ? -1 : 1);
                                                                        if (var41 < (426534424 ^ var51)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                != -882691904) {
                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var51
                                                                                            )
                                                                                            != -882691904
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var51
                                                                                        )
                                                                                        == (674046664 ^ var51)) {
                                                                                        int var70 = 877413472 ^ var51;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var51
                                                                                                )
                                                                                                == -743965895
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var51
                                                                                                )
                                                                                                == (1701530061 ^ var51)
                                                                                            )
                                                                                         {
                                                                                            var70 = 840373502 ^ var51;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }

                                                                            var51 = 746600067 ^ var51;
                                                                            double var42 = var12;
                                                                            var8 = var42;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                != -1352497959) {
                                                                                break label376;
                                                                            }

                                                                            var51 = 1914397486 ^ var51;
                                                                            EntityPlayer var44 = var11;
                                                                            var7 = var44;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                != 1069129130) {
                                                                                break label377;
                                                                            }

                                                                            var51 = 1888240081 ^ var51;
                                                                        } else {
                                                                            var51 = m2627(var51, 773264508);
                                                                        }
                                                                    } else {
                                                                        label361:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var51
                                                                            )) {
                                                                                case 86063473:
                                                                                    var51 ^= 478903273;
                                                                                    break label361;
                                                                                case 234770039:
                                                                                default:
                                                                                    break label380;
                                                                                case 539667660:
                                                                                    break label361;
                                                                                case 1966147232:
                                                                            }
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        != -1143237855) {
                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                    != -1143237855
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                                == (390148960 ^ var51)) {
                                                                                int var73 = 1009485689 ^ var51;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var51
                                                                                        )
                                                                                        == 163066433
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var51
                                                                                        )
                                                                                        == (126408065 ^ var51)) {
                                                                                    var73 = 567600951 ^ var51;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    var51 = m2627(var51, 572285625);

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)
                                                                            != 158836171) {
                                                                            throw null;
                                                                        }

                                                                        throw new RuntimeException();
                                                                    } catch (RuntimeException var52) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var51)) {
                                                                            case -1422358808:
                                                                                var51 = 726764982 ^ var51;
                                                                                break;
                                                                            case -341180901:
                                                                                var51 = m2627(var51, 1128506024);
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                            != -239801511) {
                                                                            break label380;
                                                                        }

                                                                        var51 = m2627(var51, 1813129198);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 428612715) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (342591584 ^ var51)) {
                                                    int var10000 = 663216772 ^ var51;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1144474960
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                            == (410072456 ^ var51)) {
                                                        var10000 = 1593975695 ^ var51;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -554837071
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                == (1936292289 ^ var51)) {
                                                            var10000 = 1964548039 ^ var51;
                                                            throw new IOException();
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1352497959) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (336427617 ^ var51)) {
                                                int var90 = 1534470659 ^ var51;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -2062386357
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (567220100 ^ var51)) {
                                                    var90 = 569820874 ^ var51;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1069129130) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (2037685910 ^ var51));

                                    int var89 = 1378661027 ^ var51;
                                    throw new IllegalAccessException("double");
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1859791830) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (933935192 ^ var51)) {
                                        int var87 = 2033507002 ^ var51;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1286364633
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1708483316 ^ var51)) {
                                            var87 = 945883082 ^ var51;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1422358808) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (2080824611 ^ var51)) {
                                    int var75 = 2042009512 ^ var51;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 815745731
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1507092274 ^ var51)) {
                                        var75 = 1893477908 ^ var51;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1852205041
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1219717297 ^ var51)) {
                                            var75 = 2126023058 ^ var51;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1602243689
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (975793788 ^ var51)) {
                                                var75 = 1838691665 ^ var51;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -239801511) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (2134386769 ^ var51));

                        int var72 = 1211101621 ^ var51;
                        throw new IllegalAccessException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1510088007) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (631445137 ^ var51)) {
                            int var80 = 1927352623 ^ var51;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1635176127
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (202887347 ^ var51)) {
                                var80 = 548553923 ^ var51;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1936906741
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (609382090 ^ var51)) {
                                    var80 = 1638116530 ^ var51;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 2135958187) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (2123501448 ^ var51)) {
                        int var83 = 1920897535 ^ var51;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1391733120
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (815959471 ^ var51)) {
                            var83 = 1931903017 ^ var51;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -2123037127) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (2003460767 ^ var51));

        int var79 = 1233979737 ^ var51;
        throw new IOException("double");
    }

    public static EntityPlayer findTarget(double par0, boolean par1) {
        int var20 = 895828188 ^ 1057736520 ^ 746006594;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 818773681) {
            label198: {
                label197: {
                    label208: {
                        var20 = 736422519 ^ var20;
                        Minecraft var3 = f2531;
                        MovingObjectPosition var9 = var3.objectMouseOver;
                        EntityPlayer var17;
                        if (var9 == null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1877617928) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1877617928) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1429375072 ^ var20)) {
                                        int var33 = 585855077 ^ var20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -552130918
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1710601199 ^ var20)) {
                                            var33 = 2057727569 ^ var20;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            var20 = 432824258 ^ var20;
                            var17 = null;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1584868584) {
                                break label198;
                            }

                            var20 = m2627(var20, 241846768);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 51440567) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var22) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                    case -757425000:
                                        var20 = 1567788819 ^ var20;
                                        break;
                                    case 284213841:
                                        var20 = 1698153674 ^ var20;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 961471490) {
                                break label208;
                            }

                            var20 = m2627(var20, 1508691333);
                        } else {
                            var20 = m2627(var20, 1361293817);
                            Minecraft var14 = f2531;
                            MovingObjectPosition var15 = var14.objectMouseOver;
                            Entity var16 = var15.entityHit;
                            double var4 = par0;
                            boolean var7 = par1;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -419978558) {
                                break label208;
                            }

                            var20 = 46622894 ^ var20;
                            var17 = asValidPlayer(var16, var4, var7);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -255006798) {
                                break label197;
                            }

                            var20 = 1088196083 ^ var20;
                        }

                        EntityPlayer var8 = var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -165115864) {
                            var20 = 621408445 ^ var20;
                            EntityPlayer var10 = var8;
                            if (var10 == null) {
                                var20 = m2627(var20, 183900566);
                                double var11 = par0;
                                boolean var6 = par1;
                                EntityPlayer var47 = findClosest(var11, var6);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1982348943) {
                                    var20 = 1792548093 ^ var20;
                                    return var47;
                                }
                                break label197;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -563671615) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -563671615) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (92791542 ^ var20));

                                int var41 = 350048390 ^ var20;
                                throw new IllegalAccessException("double");
                            }

                            var20 = 157154365 ^ var20;
                            EntityPlayer var13 = var8;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1802965975) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1271073765) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (555049987 ^ var20)) {
                                        int var39 = 18504317 ^ var20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1802965975
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1304259899 ^ var20)) {
                                            var39 = 1844859328 ^ var20;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }

                            var20 = 1142326022 ^ var20;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 94811546) {
                                    throw null;
                                }

                                throw new IllegalAccessException();
                            } catch (IllegalAccessException var21) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                    case -1271073765:
                                        var20 = 1035184961 ^ var20;
                                        break;
                                    case 928617827:
                                        var20 = m2627(var20, 769591150);
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1503768082) {
                                break label198;
                            }

                            label195:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                    case 28664595:
                                        var20 = 282513681 ^ var20;
                                        return var13;
                                    case 1106705197:
                                        break;
                                    case 1362559581:
                                        return var13;
                                    case 1748507467:
                                    default:
                                        break label195;
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 961471490) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (515128275 ^ var20)) {
                            int var44 = 642539529 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -419978558
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (120611614 ^ var20)) {
                                var44 = 1267794715 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -165115864
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (570056423 ^ var20)) {
                                    var44 = 740024612 ^ var20;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1982348943) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1231776144 ^ var20)) {
                        int var42 = 664425536 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -255006798
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (626675930 ^ var20)) {
                            var42 = 1782160306 ^ var20;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1584868584) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (421760860 ^ var20)) {
                    int var35 = 794239875 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1503768082
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2062074427 ^ var20)) {
                        var35 = 1364185215 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 928617827
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1491476892 ^ var20)) {
                            var35 = 617475445 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -757425000
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (896904013 ^ var20)) {
                                var35 = 1068876996 ^ var20;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 284213841) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (872793712 ^ var20)) {
                    int var10000 = 347061337 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 818773681
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1957072292 ^ var20)) {
                        var10000 = 652160247 ^ var20;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    public static EntityPlayer getMouseOverTarget(double par0) {
        int var17 = 1729042835 ^ 1222015844 ^ 746006594;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 494032296) {
            var17 ^= 578785175;
            Minecraft var2 = f2531;
            MovingObjectPosition var5 = var2.objectMouseOver;
            if (var5 != null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 244197649) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 244197649) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (482905539 ^ var17));

                    int var24 = 1519812847 ^ var17;
                    throw new IOException("double");
                }

                var17 ^= 1191683048;
                Minecraft var6 = f2531;
                MovingObjectPosition var7 = var6.objectMouseOver;
                MovingObjectPosition.MovingObjectType var8 = var7.typeOfHit;
                MovingObjectPosition.MovingObjectType var3 = MovingObjectPosition.MovingObjectType.ENTITY;
                if (var8 == var3) {
                    var17 = 1450868636 ^ var17;
                    Minecraft var9 = f2531;
                    MovingObjectPosition var10 = var9.objectMouseOver;
                    Entity var11 = var10.entityHit;
                    double var14 = par0;
                    byte var4 = (byte)(816585047 ^ var17);
                    return asValidPlayer(var11, var14, (var4 != 0));
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 917714515) {
                    var17 = 412241111 ^ var17;
                    return null;
                }
            } else {
                label61:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                        case 17212957:
                            return null;
                        case 25578528:
                            var17 = 1603661631 ^ var17;
                            return null;
                        case 1341311097:
                        default:
                            break label61;
                        case 1500872420:
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -232697621) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (492011022 ^ var17)) {
                int var10000 = 1617807666 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 917714515
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (476462848 ^ var17)) {
                    var10000 = 1855003712 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -2057254223
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (168466265 ^ var17)) {
                        var10000 = 899379934 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 494032296
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1629132818 ^ var17)) {
                            var10000 = 880162992 ^ var17;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    public static EntityPlayer asValidPlayer(Entity par0, double par1, boolean par2) {
        int var35;
        label224: {
            label247: {
                label222: {
                    var35 = 1721212261 ^ 1017487583 ^ 746006594;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1305956413) {
                        var35 = 1660569772 ^ var35;
                        Minecraft var4 = f2531;
                        WorldClient var9 = var4.theWorld;
                        if (var9 == null) {
                            var35 = 950741594 ^ var35;
                            return null;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1510282592) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1510282592) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (486964249 ^ var35));

                            int var56 = 1828395136 ^ var35;
                            throw new RuntimeException("double");
                        }

                        var35 = 436065223 ^ var35;
                        Minecraft var10 = f2531;
                        EntityPlayerSP var11 = var10.thePlayer;
                        if (var11 == null) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var35)) {
                                    case 162593150:
                                        var35 = 559348125 ^ var35;
                                        return null;
                                    case 357665024:
                                    default:
                                        break label222;
                                    case 631007732:
                                        break;
                                    case 808697507:
                                        return null;
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1779725464) {
                            break label247;
                        }

                        var35 = 1324398096 ^ var35;
                        Entity var12 = par0;
                        byte var13 = (byte)((var12 instanceof EntityPlayer) ? 1 : 0);
                        if (var13 != (1135753347 ^ var35)) {
                            var35 = m2627(var35, 138409088);
                            Entity var15 = par0;
                            EntityPlayer var16 = (EntityPlayer)var15;
                            EntityPlayer var8 = var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1550737434) {
                                break label247;
                            }

                            var35 = 390178840 ^ var35;
                            EntityPlayer var17 = var8;
                            Minecraft var5 = f2531;
                            EntityPlayerSP var25 = var5.thePlayer;
                            if (var17 != var25) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -429711142) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -429711142) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1665386867 ^ var35));

                                    int var50 = 325513423 ^ var35;
                                    throw new IllegalAccessException("double");
                                }

                                var35 = 604463339 ^ var35;
                                EntityPlayer var18 = var8;
                                boolean var26 = par2;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -967301245) {
                                    break label224;
                                }

                                var35 = 1318546274 ^ var35;
                                byte var19 = (byte)((m2624(var18, var26)) ? 1 : 0);
                                if (var19 != (912027538 ^ var35)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1293714287) {
                                        break label222;
                                    }

                                    var35 = 1418528625 ^ var35;
                                    EntityPlayer var20 = var8;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 378226459) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 378226459) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1105349779 ^ var35));

                                        int var46 = 812700592 ^ var35;
                                        throw new IOException("double");
                                    }

                                    var35 = 1946681229 ^ var35;
                                    double var21 = m2625(var20);
                                    double var6 = par1;
                                    double var57;
                                    int var23 = (var57 = var21 - var6) == 0.0 ? 0 : (var57 < 0.0 ? -1 : 1);
                                    if (var23 <= (383162222 ^ var35)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1229669520) {
                                            var35 = 398360113 ^ var35;
                                            EntityPlayer var24 = var8;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 189221624) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1621342321) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35)
                                                        == (1031035991 ^ var35)) {
                                                        int var44 = 1941493837 ^ var35;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 189221624
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35)
                                                                == (1071758354 ^ var35)) {
                                                            var44 = 9989139 ^ var35;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var35 = 2018677538 ^ var35;

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var35) != 182531176) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var30) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var35)) {
                                                    case -908864533:
                                                        var35 = 1900781817 ^ var35;
                                                        break;
                                                    case -242723742:
                                                        var35 = 1447088136 ^ var35;
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1133433888) {
                                                var35 = m2627(var35, 1947138981);
                                                return var24;
                                            }
                                            break label224;
                                        }
                                        break label247;
                                    }

                                    var35 ^= 1808095334;
                                } else {
                                    label199:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var35)) {
                                            case 156446326:
                                                var35 ^= 1263509658;
                                                break label199;
                                            case 848151822:
                                                break;
                                            case 1491710112:
                                                break label199;
                                            case 1976973786:
                                            default:
                                                break label247;
                                        }
                                    }
                                }
                            } else {
                                var35 = 568306451 ^ var35;
                            }

                            Object var58 = null;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -392267709) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -392267709) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1433817510 ^ var35));

                                int var51 = 18206901 ^ var35;
                                throw new RuntimeException("double");
                            }

                            var35 = 23916073 ^ var35;
                            return (EntityPlayer)var58;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 496092186) {
                            var35 = 1873170317 ^ var35;
                            return null;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 496092186) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1712015634 ^ var35)) {
                            int var10000 = 1385194447 ^ var35;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1305956413
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (879174494 ^ var35)) {
                                var10000 = 1881105219 ^ var35;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1293714287) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1990965861 ^ var35));

                int var55 = 484825798 ^ var35;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1779725464) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (767152789 ^ var35)) {
                    int var52 = 1187851294 ^ var35;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1229669520
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (533868595 ^ var35)) {
                        var52 = 1905383734 ^ var35;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1550737434
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1597790704 ^ var35)) {
                            var52 = 514765781 ^ var35;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1133433888) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (237624766 ^ var35)) {
                int var47 = 182135848 ^ var35;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -242723742
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1642523675 ^ var35)) {
                    var47 = 317736795 ^ var35;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -967301245
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1704922385 ^ var35)) {
                        var47 = 192090795 ^ var35;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    public static Vec3 getClosestPlayerPos(double par0) {
        int var110;
        label504: {
            label449: {
                label494: {
                    label495: {
                        label446: {
                            label445: {
                                label496: {
                                    label443: {
                                        label469: {
                                            var110 = 685987466 ^ 725885980 ^ 746006594;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 2122503841) {
                                                var110 ^= 1890911816;
                                                Minecraft var2 = f2531;
                                                WorldClient var21 = var2.theWorld;
                                                if (var21 == null) {
                                                    var110 = m2627(var110, 591213075);
                                                    return null;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -81074974) {
                                                    break label469;
                                                }

                                                var110 ^= 1361486150;
                                                Minecraft var22 = f2531;
                                                EntityPlayerSP var23 = var22.thePlayer;
                                                if (var23 == null) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var110)) {
                                                            case 195278229:
                                                                var110 = 1914409813 ^ var110;
                                                                return null;
                                                            case 298126702:
                                                                return null;
                                                            case 550696941:
                                                            default:
                                                                break label443;
                                                            case 1623891694:
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 1914695376) {
                                                    break label469;
                                                }

                                                var110 = 1258191230 ^ var110;
                                                Minecraft var24 = f2531;
                                                NetHandlerPlayClient var25 = var24.getNetHandler();
                                                if (var25 == null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 636232994) {
                                                        var110 = 954591787 ^ var110;
                                                        return null;
                                                    }
                                                    break label494;
                                                }

                                                var110 = 1658968622 ^ var110;
                                                Object var27 = null;
                                                Vec3 var8 = (Vec3)var27;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 853734481) {
                                                    break label496;
                                                }

                                                var110 = 1013231321 ^ var110;
                                                double var28 = par0;
                                                double var9 = var28;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -775454056) {
                                                    var110 ^= 1717874679;
                                                    Minecraft var30 = f2531;
                                                    WorldClient var31 = var30.theWorld;
                                                    List var32 = var31.playerEntities;
                                                    Iterator var33 = var32.iterator();
                                                    Iterator var11 = var33;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -488440541) {
                                                        var110 ^= 1067205513;

                                                        label440:
                                                        while (true) {
                                                            Iterator var34 = var11;
                                                            byte var35 = (byte)((var34.hasNext()) ? 1 : 0);
                                                            if (var35 == (1136663597 ^ var110)) {
                                                                var110 = m2627(var110, 782493837);
                                                                return var8;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 503374186) {
                                                                break;
                                                            }

                                                            var110 ^= 725016520;
                                                            Iterator var37 = var11;
                                                            Object var38 = var37.next();
                                                            EntityPlayer var39 = (EntityPlayer)var38;
                                                            EntityPlayer var12 = var39;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 1203117867
                                                                )
                                                             {
                                                                break label445;
                                                            }

                                                            var110 ^= 1015855952;
                                                            EntityPlayer var40 = var12;
                                                            Minecraft var3 = f2531;
                                                            EntityPlayerSP var73 = var3.thePlayer;
                                                            if (var40 == var73) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                    != -1546402390) {
                                                                    break;
                                                                }

                                                                var110 ^= 1388703865;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                    != 905725536) {
                                                                    break label445;
                                                                }

                                                                label363:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var110)) {
                                                                        case 106141312:
                                                                            var110 ^= 1515828217;
                                                                        case 185539383:
                                                                            break label363;
                                                                        case 869833205:
                                                                            break;
                                                                        case 2048103241:
                                                                        default:
                                                                            break label469;
                                                                    }
                                                                }

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var110)
                                                                        != 66997840) {
                                                                        throw null;
                                                                    }

                                                                    throw new RuntimeException();
                                                                } catch (RuntimeException var113) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var110)) {
                                                                        case -416163414:
                                                                            var110 ^= 731100182;
                                                                            break;
                                                                        case 2117525849:
                                                                            var110 ^= 1488147208;
                                                                            break;
                                                                        default:
                                                                            throw new RuntimeException("Error in hash");
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        != -1146324709) {
                                                                        break;
                                                                    }

                                                                    var110 = m2627(var110, 884314894);
                                                                }
                                                            } else {
                                                                label437:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var110)) {
                                                                        case 61676964:
                                                                            var110 ^= 1046086923;
                                                                        case 784369499:
                                                                            break label437;
                                                                        case 875543814:
                                                                        default:
                                                                            break label446;
                                                                        case 1961604723:
                                                                    }
                                                                }

                                                                Minecraft var41 = f2531;
                                                                NetHandlerPlayClient var42 = var41.getNetHandler();
                                                                EntityPlayer var74 = var12;
                                                                UUID var75 = var74.getUniqueID();
                                                                NetworkPlayerInfo var43 = var42.getPlayerInfo(var75);
                                                                if (var43 == null) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        != 1359212019) {
                                                                        break;
                                                                    }

                                                                    var110 ^= 1446800373;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        != -522145191) {
                                                                        break label504;
                                                                    }

                                                                    label319:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var110
                                                                        )) {
                                                                            case 67828169:
                                                                                break;
                                                                            case 74864429:
                                                                                var110 ^= 1542326988;
                                                                            case 184240384:
                                                                                break label319;
                                                                            case 1493611012:
                                                                            default:
                                                                                break label449;
                                                                        }
                                                                    }

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var110)
                                                                            != 157642935) {
                                                                            throw null;
                                                                        }

                                                                        throw new RuntimeException();
                                                                    } catch (RuntimeException var112) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                            var110
                                                                        )) {
                                                                            case 89648467:
                                                                                var110 ^= 695523884;
                                                                                break;
                                                                            case 1066460219:
                                                                                var110 ^= 774650625;
                                                                                break;
                                                                            default:
                                                                                throw new IllegalAccessException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                            != 1324432434) {
                                                                            break label446;
                                                                        }

                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var110
                                                                            )) {
                                                                                case 204266319:
                                                                                    break;
                                                                                case 253633869:
                                                                                    var110 ^= 169753515;
                                                                                    continue label440;
                                                                                case 484773510:
                                                                                default:
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var110
                                                                                                )
                                                                                                != 1797235971
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var110
                                                                                            )
                                                                                            != (426885557 ^ var110)
                                                                                    );

                                                                                    int var124 = 2114121451 ^ var110;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                case 849417679:
                                                                                    continue label440;
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    label429:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var110
                                                                        )) {
                                                                            case 62387821:
                                                                                break;
                                                                            case 228497792:
                                                                                var110 ^= 400315660;
                                                                            case 330767733:
                                                                                break label429;
                                                                            case 374675036:
                                                                            default:
                                                                                break label495;
                                                                        }
                                                                    }

                                                                    EntityPlayer var44 = var12;
                                                                    double var45 = var44.posX;
                                                                    Minecraft var4 = f2531;
                                                                    EntityPlayerSP var76 = var4.thePlayer;
                                                                    double var77 = var76.posX;
                                                                    double var47 = var45 - var77;
                                                                    double var13 = var47;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        != -270449261) {
                                                                        break label443;
                                                                    }

                                                                    var110 = 427954913 ^ var110;
                                                                    EntityPlayer var49 = var12;
                                                                    double var50 = var49.posY;
                                                                    Minecraft var79 = f2531;
                                                                    EntityPlayerSP var80 = var79.thePlayer;
                                                                    double var81 = var80.posY;
                                                                    double var52 = var50 - var81;
                                                                    double var15 = var52;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        != 603050651) {
                                                                        break label496;
                                                                    }

                                                                    var110 = 1668536556 ^ var110;
                                                                    EntityPlayer var54 = var12;
                                                                    double var55 = var54.posZ;
                                                                    Minecraft var83 = f2531;
                                                                    EntityPlayerSP var84 = var83.thePlayer;
                                                                    double var85 = var84.posZ;
                                                                    double var57 = var55 - var85;
                                                                    double var17 = var57;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        != 946804216) {
                                                                        break label494;
                                                                    }

                                                                    var110 = 219851011 ^ var110;
                                                                    double var59 = var13;
                                                                    double var87 = var13;
                                                                    double var61 = var59 * var87;
                                                                    double var89 = var15;
                                                                    double var5 = var15;
                                                                    double var91 = var89 * var5;
                                                                    double var63 = var61 + var91;
                                                                    double var93 = var17;
                                                                    double var102 = var17;
                                                                    double var95 = var93 * var102;
                                                                    double var65 = var63 + var95;
                                                                    double var19 = var65;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        != 1354391008) {
                                                                        break label496;
                                                                    }

                                                                    var110 = 1756378979 ^ var110;
                                                                    double var67 = var19;
                                                                    double var97 = var9;
                                                                    double var151;
                                                                    int var69 = (var151 = var67 - var97) == 0.0
                                                                        ? 0
                                                                        : (var151 < 0.0 ? -1 : 1);
                                                                    if (var69 < (1655143647 ^ var110)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                            != 356247291) {
                                                                            break label449;
                                                                        }

                                                                        var110 ^= 135758607;
                                                                        double var70 = var19;
                                                                        var9 = var70;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                            != 1434975875) {
                                                                            break;
                                                                        }

                                                                        var110 = 65819625 ^ var110;
                                                                        EntityPlayer var99 = var12;
                                                                        double var100 = var99.posX;
                                                                        EntityPlayer var104 = var12;
                                                                        double var105 = var104.posY;
                                                                        EntityPlayer var7 = var12;
                                                                        double var107 = var7.posZ;
                                                                        Vec3 var72 = new Vec3(var100, var105, var107);
                                                                        var8 = var72;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                            != 1256546763) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var110
                                                                                        )
                                                                                        != 1256546763
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var110
                                                                                    )
                                                                                    != (166771934 ^ var110)
                                                                            );

                                                                            int var10000 = 954005945 ^ var110;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var110 = 1235424266 ^ var110;
                                                                    } else {
                                                                        var110 = m2627(var110, 1113113836);
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        != 134070681) {
                                                                        break;
                                                                    }

                                                                    label303:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var110
                                                                        )) {
                                                                            case 267342877:
                                                                                var110 ^= 383808755;
                                                                            case 602052734:
                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var110
                                                                                        )
                                                                                        != 148744875) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new IllegalAccessException();
                                                                                } catch (IllegalAccessException var111) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var110
                                                                                    )) {
                                                                                        case -1325505023:
                                                                                            var110 = m2627(
                                                                                                var110, 1074955254
                                                                                            );
                                                                                            break label303;
                                                                                        case -405326653:
                                                                                            var110 ^= 184002990;
                                                                                            break label303;
                                                                                        default:
                                                                                            throw new IllegalAccessException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }
                                                                            case 1309682569:
                                                                                break;
                                                                            case 1646267558:
                                                                            default:
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var110
                                                                                            )
                                                                                            != 2117525849
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var110
                                                                                        )
                                                                                        != (780491282 ^ var110)
                                                                                );

                                                                                int var121 = 938437133 ^ var110;
                                                                                throw new RuntimeException("double");
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        != -1335199309) {
                                                                        break label495;
                                                                    }

                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var110
                                                                        )) {
                                                                            case 79282037:
                                                                                var110 ^= 902648603;
                                                                                continue label440;
                                                                            case 1182415976:
                                                                                break;
                                                                            case 1522367498:
                                                                            default:
                                                                                break label504;
                                                                            case 1724346909:
                                                                                continue label440;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 1359212019) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (133556977 ^ var110)) {
                                                    int var130 = 177249890 ^ var110;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -488440541
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                            == (1436477726 ^ var110)) {
                                                        var130 = 1934260747 ^ var110;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -405326653
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                == (331512944 ^ var110)) {
                                                            var130 = 927751485 ^ var110;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                    == -1146324709
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                    == (597355489 ^ var110)) {
                                                                var130 = 1826712409 ^ var110;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        == -1546402390
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                        == (973085008 ^ var110)) {
                                                                    var130 = 1999224875 ^ var110;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                            == -416163414
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                            == (1808107497 ^ var110)) {
                                                                        var130 = 200800915 ^ var110;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                                == 1434975875
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                                                == (1495159811 ^ var110)) {
                                                                            var130 = 1963195141 ^ var110;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var110
                                                                                    )
                                                                                    == 503374186
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var110
                                                                                    )
                                                                                    == (913809424 ^ var110)) {
                                                                                var130 = 1027306875 ^ var110;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var110
                                                                                        )
                                                                                        == -775454056
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var110
                                                                                        )
                                                                                        == (491899999 ^ var110)) {
                                                                                    var130 = 1427124975 ^ var110;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var110
                                                                                            )
                                                                                            == 2122503841
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var110
                                                                                            )
                                                                                            == (898839085 ^ var110)) {
                                                                                        var130 = 1422758671 ^ var110;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var110
                                                                                                )
                                                                                                == 1066460219
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var110
                                                                                                )
                                                                                                == (1470103102 ^ var110)
                                                                                            )
                                                                                         {
                                                                                            var130 = 1785561209
                                                                                                ^ var110;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var110
                                                                                                    )
                                                                                                    == 134070681
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var110
                                                                                                    )
                                                                                                    == (
                                                                                                        1523771568
                                                                                                            ^ var110
                                                                                                    )) {
                                                                                                var130 = 842505508
                                                                                                    ^ var110;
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
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 1914695376) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (875203836 ^ var110)) {
                                                int var149 = 470029445 ^ var110;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == -81074974
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                        == (232620976 ^ var110)) {
                                                    var149 = 1170943754 ^ var110;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -270449261) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != (413530860 ^ var110));

                                    int var148 = 328030518 ^ var110;
                                    throw new RuntimeException("double");
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 853734481) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (1312655373 ^ var110)) {
                                        int var142 = 1502387035 ^ var110;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 1354391008
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (2028489640 ^ var110)) {
                                            var142 = 616588273 ^ var110;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 89648467
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (564369681 ^ var110)) {
                                                var142 = 1598462577 ^ var110;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 603050651
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110)
                                                        == (1116270064 ^ var110)) {
                                                    var142 = 951228780 ^ var110;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -1325505023) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (290819171 ^ var110)) {
                                    int var127 = 92281045 ^ var110;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 1203117867
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (1465440248 ^ var110)) {
                                        var127 = 182846829 ^ var110;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 905725536
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (335029384 ^ var110)) {
                                            var127 = 1423415516 ^ var110;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 1324432434) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != (824041759 ^ var110));

                        int var125 = 1126666306 ^ var110;
                        throw new RuntimeException("double");
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -1335199309) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != (1414418412 ^ var110));

                    int var122 = 2126545306 ^ var110;
                    throw new IllegalAccessException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 636232994) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (1777130362 ^ var110)) {
                        int var146 = 1620622253 ^ var110;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == 946804216
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) == (94149802 ^ var110)) {
                            var146 = 124067878 ^ var110;
                            throw new IOException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != 356247291) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != (432590987 ^ var110));

            int var123 = 839526503 ^ var110;
            throw new IOException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != -522145191) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var110) != (238226554 ^ var110));

        int var126 = 1938538512 ^ var110;
        throw new IOException("double");
    }

    private static boolean m2624(EntityPlayer par0, boolean par1) {
        int var24 = 1566271416 ^ 294173137 ^ 746006594;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 86487387) {
            var24 = 1846231510 ^ var24;
            EntityPlayer var2 = par0;
            byte var4 = (byte)((var2.isDead) ? 1 : 0);
            if (var4 != (246396925 ^ var24)) {
                var24 = 414673694 ^ var24;
                return (((byte)(370728163 ^ var24)) != 0);
            }

            label189: {
                label161: {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1971175400) {
                        var24 = 2013044498 ^ var24;
                        EntityPlayer var5 = par0;
                        int var6 = var5.deathTime;
                        if (var6 > (2035493103 ^ var24)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                                    case 185689628:
                                        var24 ^= 1867248652;
                                        return (((byte)(370728163 ^ var24)) != 0);
                                    case 422685779:
                                        break;
                                    case 521558620:
                                    default:
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -396669551) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (631036573 ^ var24));

                                        int var41 = 1155983896 ^ var24;
                                        throw new RuntimeException("double");
                                    case 1189766043:
                                        return (((byte)(370728163 ^ var24)) != 0);
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -895924357) {
                            break label161;
                        }

                        var24 = 304227209 ^ var24;
                        EntityPlayer var7 = par0;
                        float var8 = var7.getHealth();
                        float var3 = 0.0F;
                        float var42;
                        int var9 = (var42 = var8 - var3) == 0.0F ? 0 : (var42 < 0.0F ? -1 : 1);
                        if (var9 > (1802570598 ^ var24)) {
                            var24 = 2093874070 ^ var24;
                            EntityPlayer var11 = par0;
                            byte var12 = (byte)((TeamUtils.isFriend(var11)) ? 1 : 0);
                            if (var12 != (398258416 ^ var24)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1108899968) {
                                    var24 = 1049901098 ^ var24;
                                    return (((byte)(690538714 ^ var24)) != 0);
                                }
                                break label189;
                            }

                            label154:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                                    case 234751341:
                                        var24 ^= 600619109;
                                        break label154;
                                    case 850047937:
                                    default:
                                        break label189;
                                    case 953308334:
                                        break label154;
                                    case 1363427905:
                                }
                            }

                            EntityPlayer var13 = par0;
                            byte var14 = (byte)((AntiBot.isBot(var13)) ? 1 : 0);
                            if (var14 != (879773845 ^ var24)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1551743831) {
                                    var24 = 89390405 ^ var24;
                                    return (((byte)(824423888 ^ var24)) != 0);
                                }
                                break label189;
                            }

                            var24 ^= 611744545;
                            byte var15 = (byte)((par1) ? 1 : 0);
                            if (var15 == (268841908 ^ var24)) {
                                var24 = m2627(var24, 1980914778);
                                return (((byte)(1712615407 ^ var24)) != 0);
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -2144232032) {
                                break label189;
                            }

                            var24 = 35237108 ^ var24;
                            EntityPlayer var16 = par0;
                            byte var17 = (byte)((Teams.isSameTeam(var16)) ? 1 : 0);
                            if (var17 != (304062272 ^ var24)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1862469120) {
                                    var24 = 789903090 ^ var24;
                                    return (((byte)(1024158130 ^ var24)) != 0);
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1862469120) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1021254699 ^ var24));

                                int var33 = 1011524855 ^ var24;
                                throw new RuntimeException("double");
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                                    case 31914387:
                                        break;
                                    case 52254355:
                                        var24 ^= 1946939566;
                                        return (((byte)(1712615407 ^ var24)) != 0);
                                    case 363606537:
                                    default:
                                        break label161;
                                    case 1707688869:
                                        return (((byte)(1712615407 ^ var24)) != 0);
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1535662899) {
                            var24 = 2104088453 ^ var24;
                            return (((byte)(370728163 ^ var24)) != 0);
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1535662899) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (496839915 ^ var24)) {
                            int var31 = 880071992 ^ var24;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1971175400
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1802797580 ^ var24)) {
                                var31 = 1996734489 ^ var24;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -895924357) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1350064954 ^ var24));

                int var40 = 454562883 ^ var24;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1329141992) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (916568073 ^ var24)) {
                    int var34 = 845598998 ^ var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1994543487
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (73601700 ^ var24)) {
                        var34 = 464241413 ^ var24;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -2144232032
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1089941160 ^ var24)) {
                            var34 = 2078598220 ^ var24;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1108899968
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1434988888 ^ var24)) {
                                var34 = 1824988901 ^ var24;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 816021363
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (922713309 ^ var24)) {
                                    var34 = 1510299436 ^ var24;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1551743831
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1424447601 ^ var24)) {
                                        var34 = 610289660 ^ var24;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 86487387) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (2109064030 ^ var24));

            int var10000 = 1417801071 ^ var24;
            throw new RuntimeException("double");
        }
    }

    private static double m2625(EntityPlayer par0) {
        int var13 = 1759714024 ^ 1593427419 ^ 746006594;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -747652216) {
            var13 ^= 1674046877;
            EntityPlayer var1 = par0;
            double var6 = RotationUtils.distanceToEntity(var1);
            double var4 = var6;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -850339997) {
                var13 = 1893820996 ^ var13;
                double var8 = var4;
                double var2 = var4;
                return var8 * var2;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -747652216) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1608331881 ^ var13)) {
                int var10000 = 541980122 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -850339997
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1834258573 ^ var13)) {
                    var10000 = 655241420 ^ var13;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public static Comparator<EntityPlayer> closestFirst() {
        int var4 = 1017804369 ^ 1386498536 ^ 746006594;
        var4 = 1480835585 ^ var4;
        ToDoubleFunction var0 = TargetUtils::m2625;
        return Comparator.comparingDouble(var0);
    }

    static {
        f2534[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2534[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var6 = 1727550402 ^ 92129770 ^ Integer.parseInt("2006442812");
        int var3 = new Random(9099022188515748766L).nextInt();
        f2532 = 821217004 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1600927584) {
            var6 = 72408845 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f2531 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1600927584) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1430751004 ^ var6)) {
                    int var10000 = 826650312 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -2112540472
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1782341513 ^ var6)) {
                        var10000 = 1166359654 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static String hhncaxhjtq(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m2626() {
        return new byte[]{
            117,
            100,
            82,
            23,
            114,
            29,
            32,
            44,
            89,
            37,
            125,
            15,
            99,
            62,
            34,
            102,
            119,
            32,
            94,
            28,
            22,
            53,
            29,
            61,
            38,
            123,
            48,
            121
        };
    }

    private static int m2627(int par0, int par1) {
        return par0 ^ par1;
    }
}
