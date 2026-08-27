package dev.tenacity.module.impl.player;


import dev.tenacity.event.impl.render.Render3DEvent;
import dev.tenacity.module.ModuleManager;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.module.impl.render.Breadcrumbs;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.Vec3;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class Blink extends Module {
    private PacketUtils.BlockHandle f864;
    private BooleanSetting f865;
    private NumberSetting f866;
    private EntityOtherPlayerMP f867;
    List<Vec3> path;
    private static int f868;
    private transient int f869;
    private static byte[] f870 = m731();
    private static String[] f871 = new String[15];

    public Blink() {
        super("Blink", Category.PLAYER, "holds movement packets");
        int var38 = 1116632394 ^ 876960365;
        
        String var2 = "Blink";
        Category var3 = Category.PLAYER;
        String var4 = "holds movement packets";
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                case 103406992:
                    var38 = 605264091 ^ var38;
                case 716493331:
                    var38 = 712063680 ^ 690779996 ^ Integer.parseInt("1367734880");
                    this.f869 = 1016596764 ^ f868;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                            case 8631968:
                                var38 ^= 271610917;
                            case 1579449203:
                                break label25;
                            case 1983943346:
                            default:
                                throw new RuntimeException();
                            case 2125438219:
                        }
                    }
                case 511612229:
                    break;
                case 2097854330:
                default:
                    throw new RuntimeException();
            }
        }

        var38 = 1543433695 ^ var38;
        Blink var12 = this;
        String var26 = "Pulse";
        boolean var5 = false;
        BooleanSetting var18 = new BooleanSetting(var26, var5);
        var12.f865 = var18;
        var38 = 21552594 ^ var38;
        Blink var13 = this;
        String var27 = "Tick Delay";
        double var30 = 20.0;
        double var6 = 100.0;
        double var8 = 4.0;
        double var10 = 1.0;
        NumberSetting var19 = new NumberSetting(var27, var30, var6, var8, var10);
        var13.f866 = var19;
        var38 = 1175659107 ^ var38;
        Blink var14 = this;
        ArrayList var20 = new ArrayList();
        var14.path = var20;
        var38 = 704859386 ^ var38;
        Blink var15 = this;
        NumberSetting var16 = var15.f866;
        Blink var21 = this;
        BooleanSetting var22 = var21.f865;
        Predicate var25 = ParentAttribute.BOOLEAN_CONDITION;
        var16.addParent(var22, var25);
        var38 = 555576881 ^ var38;
        Blink var17 = this;
        byte var23 = 2;
        Setting[] var24 = new Setting[var23];
        byte var28 = 0;
        Blink var32 = this;
        BooleanSetting var33 = var32.f865;
        var24[var28] = var33;
        byte var29 = 1;
        Blink var34 = this;
        NumberSetting var35 = var34.f866;
        var24[var29] = var35;
        var17.addSettings(var24);
        var38 = 873348446 ^ var38;
    }


    public void onMotionEvent(Location par0) {
        int var100;
        label438: {
            label392: {
                label391: {
                    label390: {
                        label389: {
                            label433: {
                                label387: {
                                    label386: {
                                        var100 = 1102885157 ^ 1023361536 ^ 564082170;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -421120262) {
                                            var100 = 1826925757 ^ var100;
                                            Location var2 = par0;
                                            byte var9 = var2.isPre();
                                            if (var9 == (809003618 ^ var100)) {
                                                var100 = m732(var100, 26915689);
                                                return;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -2117905647) {
                                                break label386;
                                            }

                                            var100 = 453813997 ^ var100;
                                            Minecraft var10 = mc;
                                            EntityPlayerSP var11 = var10.thePlayer;
                                            int var12 = var11.ticksExisted;
                                            byte var3 = (byte)(724880573 ^ var100);
                                            if (var12 < var3) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 1504076921) {
                                                    var100 = 315938379 ^ var100;
                                                    return;
                                                }
                                                break label438;
                                            }

                                            label383:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var100)) {
                                                    case 62285665:
                                                        var100 ^= 1161410297;
                                                    case 857316000:
                                                        Blink var13 = this;
                                                        BooleanSetting var14 = var13.f865;
                                                        byte var15 = (byte)((var14.isEnabled()) ? 1 : 0);
                                                        if (var15 != (1846377078 ^ var100)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1886114739
                                                                )
                                                             {
                                                                break label387;
                                                            }

                                                            var100 ^= 1691688987;
                                                            Blink var16 = this;
                                                            PacketUtils.BlockHandle var17 = var16.f864;
                                                            if (var17 != null) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                    != 1455608680) {
                                                                    break label438;
                                                                }

                                                                var100 ^= 369714024;
                                                                Blink var18 = this;
                                                                PacketUtils.BlockHandle var19 = var18.f864;
                                                                byte var20 = (byte)((var19.hasQueuedPackets()) ? 1 : 0);
                                                                if (var20 != (483473669 ^ var100)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        != -427177944) {
                                                                        break label433;
                                                                    }

                                                                    var100 ^= 384957024;
                                                                    Minecraft var21 = mc;
                                                                    EntityPlayerSP var22 = var21.thePlayer;
                                                                    int var23 = var22.ticksExisted;
                                                                    Blink var65 = this;
                                                                    NumberSetting var66 = var65.f866;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        != 1359354664) {
                                                                        break label389;
                                                                    }

                                                                    var100 ^= 807096474;
                                                                    Double var67 = var66.getValue();
                                                                    int var68 = var67.intValue();
                                                                    int var24 = var23 % var68;
                                                                    if (var24 == (976983039 ^ var100)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                            != -774070279) {
                                                                            break label438;
                                                                        }

                                                                        var100 ^= 494837799;
                                                                        double var25 = Math.random();
                                                                        double var4 = 0.1;
                                                                        double var132;
                                                                        int var27 = (var132 = var25 - var4) == 0.0
                                                                            ? 0
                                                                            : (var132 < 0.0 ? -1 : 1);
                                                                        if (var27 > (658846680 ^ var100)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var100
                                                                                )
                                                                                != 975806145) {
                                                                                break label383;
                                                                            }

                                                                            var100 = 344094648 ^ var100;
                                                                            Blink var28 = this;
                                                                            PacketUtils.BlockHandle var29 = var28.f864;
                                                                            List var30 = var29.flushAll();
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var100
                                                                                )
                                                                                != -1640357119) {
                                                                                break label386;
                                                                            }

                                                                            var100 = 1967267700 ^ var100;
                                                                        } else {
                                                                            var100 ^= 1639999692;
                                                                        }
                                                                    } else {
                                                                        label364:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var100
                                                                            )) {
                                                                                case 13849733:
                                                                                    var100 ^= 2092878059;
                                                                                case 442838729:
                                                                                    break label364;
                                                                                case 1023386604:
                                                                                    break;
                                                                                case 2068819425:
                                                                                default:
                                                                                    break label438;
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    label372:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var100
                                                                        )) {
                                                                            case 131416744:
                                                                                var100 ^= 1515479569;
                                                                            case 384258459:
                                                                                break label372;
                                                                            case 792509428:
                                                                                break;
                                                                            case 1300138264:
                                                                            default:
                                                                                break label392;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                var100 = m732(var100, 1281163641);
                                                            }
                                                        } else {
                                                            var100 = m732(var100, 680010082);
                                                        }

                                                        label402: {
                                                            Minecraft var31 = mc;
                                                            EntityPlayerSP var32 = var31.thePlayer;
                                                            double var33 = var32.lastTickPosX;
                                                            Minecraft var78 = mc;
                                                            EntityPlayerSP var79 = var78.thePlayer;
                                                            double var80 = var79.posX;
                                                            double var133;
                                                            int var35 = (var133 = var33 - var80) == 0.0
                                                                ? 0
                                                                : (var133 < 0.0 ? -1 : 1);
                                                            if (var35 == (1183144724 ^ var100)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                    != 875223202) {
                                                                    break label391;
                                                                }

                                                                var100 = 949256544 ^ var100;
                                                                Minecraft var36 = mc;
                                                                EntityPlayerSP var37 = var36.thePlayer;
                                                                double var38 = var37.lastTickPosY;
                                                                Minecraft var82 = mc;
                                                                EntityPlayerSP var83 = var82.thePlayer;
                                                                double var84 = var83.posY;
                                                                double var134;
                                                                int var40 = (var134 = var38 - var84) == 0.0
                                                                    ? 0
                                                                    : (var134 < 0.0 ? -1 : 1);
                                                                if (var40 == (2115099252 ^ var100)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        != -259075165) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != -259075165
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                                != (1076435524 ^ var100)
                                                                        );

                                                                        int var112 = 493096872 ^ var100;
                                                                        throw new IOException("double");
                                                                    }

                                                                    var100 = 2109986304 ^ var100;
                                                                    Minecraft var41 = mc;
                                                                    EntityPlayerSP var42 = var41.thePlayer;
                                                                    double var43 = var42.lastTickPosZ;
                                                                    Minecraft var86 = mc;
                                                                    EntityPlayerSP var87 = var86.thePlayer;
                                                                    double var88 = var87.posZ;
                                                                    double var135;
                                                                    int var45 = (var135 = var43 - var88) == 0.0
                                                                        ? 0
                                                                        : (var135 < 0.0 ? -1 : 1);
                                                                    if (var45 == (64097396 ^ var100)) {
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var100
                                                                            )) {
                                                                                case 60090494:
                                                                                    var100 ^= 860020306;
                                                                                    break label402;
                                                                                case 586432626:
                                                                                default:
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var100
                                                                                                )
                                                                                                != -97602720
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var100
                                                                                            )
                                                                                            != (2101627034 ^ var100)
                                                                                    );

                                                                                    int var111 = 758053622 ^ var100;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                case 625001186:
                                                                                    break label402;
                                                                                case 1118466843:
                                                                            }
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        != 512779168) {
                                                                        break label392;
                                                                    }

                                                                    var100 ^= 493937710;
                                                                } else {
                                                                    var100 = m732(var100, 1622356526);
                                                                }
                                                            } else {
                                                                var100 = m732(var100, 1478996814);
                                                            }

                                                            Blink var46 = this;
                                                            List var47 = var46.path;
                                                            Minecraft var6 = mc;
                                                            EntityPlayerSP var90 = var6.thePlayer;
                                                            double var91 = var90.posX;
                                                            Minecraft var7 = mc;
                                                            EntityPlayerSP var93 = var7.thePlayer;
                                                            double var94 = var93.posY;
                                                            Minecraft var8 = mc;
                                                            EntityPlayerSP var96 = var8.thePlayer;
                                                            double var97 = var96.posZ;
                                                            Vec3 var69 = new Vec3(var91, var94, var97);
                                                            boolean var48 = var47.add(var69);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -183024944
                                                                )
                                                             {
                                                                break label433;
                                                            }

                                                            var100 ^= 775043708;
                                                        }

                                                        Blink var49 = this;
                                                        BooleanSetting var50 = var49.f865;
                                                        byte var51 = (byte)((var50.isEnabled()) ? 1 : 0);
                                                        if (var51 == (814797350 ^ var100)) {
                                                            label313:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var100)) {
                                                                    case 236496825:
                                                                        var100 ^= 510804767;
                                                                        break label313;
                                                                    case 239102954:
                                                                        break;
                                                                    case 576864226:
                                                                        break label313;
                                                                    case 1081907010:
                                                                    default:
                                                                        break label389;
                                                                }
                                                            }
                                                        } else {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                != -2071555791) {
                                                                break label390;
                                                            }

                                                            var100 ^= 1572494798;

                                                            label335:
                                                            while (true) {
                                                                Blink var52 = this;
                                                                List var53 = var52.path;
                                                                int var54 = var53.size();
                                                                Blink var70 = this;
                                                                NumberSetting var71 = var70.f866;
                                                                Double var72 = var71.getValue();
                                                                int var73 = var72.intValue();
                                                                if (var54 <= var73) {
                                                                    var100 ^= 1137188561;
                                                                    break;
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                    != 1767145283) {
                                                                    break label391;
                                                                }

                                                                var100 ^= 1371751099;
                                                                Blink var55 = this;
                                                                List var56 = var55.path;
                                                                byte var74 = (byte)(1021955411 ^ var100);
                                                                Object var57 = var56.remove(var74);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                    != -414291303) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                                != -414291303
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                            != (263334155 ^ var100)
                                                                    );

                                                                    int var116 = 1875693098 ^ var100;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                label290:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var100)) {
                                                                        case 100974905:
                                                                            var100 ^= 1112197570;
                                                                        case 962040265:
                                                                            break label290;
                                                                        case 1415924770:
                                                                        default:
                                                                            break label390;
                                                                        case 2037648026:
                                                                    }
                                                                }

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var100)
                                                                        != 89892475) {
                                                                        throw null;
                                                                    }

                                                                    throw new RuntimeException();
                                                                } catch (RuntimeException var101) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var100)) {
                                                                        case -182967157:
                                                                            var100 = m732(var100, 1122029174);
                                                                            break;
                                                                        case -97602720:
                                                                            var100 = m732(var100, 587603083);
                                                                            break;
                                                                        default:
                                                                            throw new RuntimeException("Error in hash");
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        != -501328071) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != -501328071
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                                != (1922777398 ^ var100)
                                                                        );

                                                                        int var115 = 11874026 ^ var100;
                                                                        throw new IOException("double");
                                                                    }

                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var100
                                                                        )) {
                                                                            case 79914332:
                                                                                var100 ^= 1365853455;
                                                                                continue label335;
                                                                            case 115092011:
                                                                                break;
                                                                            case 1204996499:
                                                                            default:
                                                                                break label383;
                                                                            case 1961049881:
                                                                                continue label335;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        Blink var58 = this;
                                                        BooleanSetting var59 = var58.f865;
                                                        byte var60 = (byte)((var59.isEnabled()) ? 1 : 0);
                                                        if (var60 == (786600249 ^ var100)) {
                                                            var100 = 524306482 ^ var100;
                                                            return;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1997834697) {
                                                            break label390;
                                                        }

                                                        var100 = 2030735145 ^ var100;
                                                        Blink var61 = this;
                                                        EntityOtherPlayerMP var62 = var61.f867;
                                                        if (var62 == null) {
                                                            var100 = 1716176667 ^ var100;
                                                            return;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1086263166) {
                                                            var100 = 2077798631 ^ var100;
                                                            Minecraft var63 = mc;
                                                            WorldClient var64 = var63.theWorld;
                                                            Blink var75 = this;
                                                            EntityOtherPlayerMP var76 = var75.f867;
                                                            int var77 = var76.getEntityId();
                                                            var64.removeEntityFromWorld(var77);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1636136889
                                                                )
                                                             {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                            != 1636136889
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        != (2069919109 ^ var100)
                                                                );

                                                                int var121 = 37001600 ^ var100;
                                                                throw new IOException("double");
                                                            }

                                                            var100 = 496138236 ^ var100;
                                                            return;
                                                        }
                                                        break label386;
                                                    case 1476999788:
                                                    default:
                                                        break label387;
                                                    case 1862180524:
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 975806145) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1324767422 ^ var100)) {
                                                int var113 = 1696089591 ^ var100;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -421120262
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (16280809 ^ var100)
                                                    )
                                                 {
                                                    var113 = 1690116115 ^ var100;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1640357119) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (487877571 ^ var100)) {
                                            int var129 = 1207752346 ^ var100;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1086263166
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (385363814 ^ var100)) {
                                                var129 = 426177020 ^ var100;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -2117905647
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                        == (1997499036 ^ var100)) {
                                                    var129 = 1213296532 ^ var100;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1886114739) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != (492755700 ^ var100));

                                int var10000 = 1530067363 ^ var100;
                                throw new RuntimeException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -183024944) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (824707677 ^ var100)) {
                                    int var124 = 1585061921 ^ var100;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -427177944
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (629004197 ^ var100)) {
                                        var124 = 436021115 ^ var100;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1359354664) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (421122967 ^ var100)) {
                                int var119 = 206804956 ^ var100;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -182967157
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (55861250 ^ var100)) {
                                    var119 = 1624540808 ^ var100;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1997834697) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (395715608 ^ var100)) {
                            int var122 = 1035825033 ^ var100;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -2071555791
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1804578707 ^ var100)) {
                                var122 = 1127075897 ^ var100;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 875223202) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1652730483 ^ var100)) {
                        int var117 = 1104585691 ^ var100;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 1767145283
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1953375300 ^ var100)) {
                            var117 = 620657746 ^ var100;
                            throw new IOException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 512779168) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != (749819761 ^ var100));

            int var110 = 2000668218 ^ var100;
            throw new IOException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1504076921) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (888177480 ^ var100)) {
                int var126 = 309524380 ^ var100;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 1455608680
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1800082581 ^ var100)) {
                    var126 = 1706229446 ^ var100;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -774070279
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1564688116 ^ var100)) {
                        var126 = 59337139 ^ var100;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }


    public void onRender3DEvent(Render3DEvent par0) {
        int var11 = 1581871983 ^ 1766817209 ^ 564082170;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1261840032) {
            var11 ^= 1056767168;
            Client var2 = Client.INSTANCE;
            ModuleManager var4 = var2.getModuleCollection();
            Class<Breadcrumbs> var3 = Breadcrumbs.class;
            Module var5 = var4.getModule(var3);
            Breadcrumbs var6 = (Breadcrumbs)var5;
            Blink var7 = this;
            List var8 = var7.path;
            var6.renderLine(var8);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1127104353) {
                var11 = 42190044 ^ var11;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1462770049) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1798615889 ^ var11)) {
                int var10000 = 888244844 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1127104353
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (2092142428 ^ var11)) {
                    var10000 = 795587512 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1261840032
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1013816912 ^ var11)) {
                        var10000 = 173957015 ^ var11;
                        throw new IOException();
                    }
                }
            }
        }
    }

    @Override
    public void onEnable() {
        int var11 = 940930937 ^ 504235672 ^ 564082170;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1008869592) {
            var11 = 1021209655 ^ var11;
            Blink var1 = this;
            List var5 = var1.path;
            var5.clear();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -623820447) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -623820447) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1862028082 ^ var11));

                int var17 = 1435774940 ^ var11;
                throw new IllegalAccessException("double");
            }

            var11 = 1335992176 ^ var11;
            Blink var6 = this;
            Blink var2 = this;
            byte var3 = (byte)(1962653532 ^ var11);
            Predicate var4 = par0 -> {
                int var17x = 619477481 ^ 1984738117 ^ 487013606;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == 2101326418) {
                    label171: {
                        var17x = 642820586 ^ var17x;
                        Minecraft var1x = mc;
                        EntityPlayerSP var3x = var1x.thePlayer;
                        if (var3x != null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != 1337654531) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != 1337654531) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == (1027079540 ^ var17x)) {
                                        int var33 = 492444557 ^ var17x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == 1828884994
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == (1772991067 ^ var17x)) {
                                            var33 = 1991451139 ^ var17x;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            var17x = 1983486515 ^ var17x;
                            Minecraft var4x = mc;
                            EntityPlayerSP var5x = var4x.thePlayer;
                            byte var6x = (byte)((var5x.isDead) ? 1 : 0);
                            if (var6x == (533644691 ^ var17x)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != -25809768) {
                                    break label171;
                                }

                                var17x = 1306575039 ^ var17x;
                                Minecraft var7x = mc;
                                byte var8x = (byte)((var7x.isSingleplayer()) ? 1 : 0);
                                if (var8x == (1378747692 ^ var17x)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != -1854920350) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != -1854920350) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != (193523413 ^ var17x));

                                        int var28 = 1071655035 ^ var17x;
                                        throw new IllegalAccessException("double");
                                    }

                                    var17x = 902475505 ^ var17x;
                                    Minecraft var9 = mc;
                                    EntityPlayerSP var10 = var9.thePlayer;
                                    int var11x = var10.ticksExisted;
                                    byte var2x = (byte)(1743039471 ^ var17x);
                                    if (var11x >= var2x) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != 1059413739) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != 1059413739) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != (1014727701 ^ var17x));

                                            int var27 = 343652993 ^ var17x;
                                            throw new IllegalAccessException("double");
                                        }

                                        var17x = 500224384 ^ var17x;
                                        Packet var12x = par0;
                                        byte var13x = (byte)((var12x instanceof C03PacketPlayer) ? 1 : 0);
                                        if (var13x != (2050259549 ^ var17x)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == -777792789) {
                                                var17x ^= 1937112116;
                                                byte var14x = (byte)(155289192 ^ var17x);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == 1242313544) {
                                                    var17x = m732(var17x, 1119027214);

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var17x) != 52801429) {
                                                            throw null;
                                                        }

                                                        throw new RuntimeException();
                                                    } catch (RuntimeException var18) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var17x)) {
                                                            case -876077509:
                                                                var17x = m732(var17x, 49499533);
                                                                break;
                                                            case 1603547962:
                                                                var17x = 813221933 ^ var17x;
                                                                break;
                                                            default:
                                                                throw new IOException("Error in hash");
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == -598576557) {
                                                        var17x = 908729354 ^ var17x;
                                                        return (var14x != 0);
                                                    }
                                                }
                                            }
                                            break label171;
                                        }

                                        var17x = m732(var17x, 1536395300);
                                    } else {
                                        var17x = m732(var17x, 1178818980);
                                    }
                                } else {
                                    var17x = m732(var17x, 1938421589);
                                }
                            } else {
                                var17x = m732(var17x, 1047082986);
                            }
                        } else {
                            var17x = 1213246937 ^ var17x;
                        }

                        byte var36 = (byte)(564654713 ^ var17x);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != 222270409) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != 222270409) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != (1598688750 ^ var17x));

                            int var35 = 1691262379 ^ var17x;
                            throw new IllegalAccessException("double");
                        }

                        var17x = 1812439097 ^ var17x;
                        return (var36 != 0);
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != 1242313544) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == (1067879171 ^ var17x)) {
                            int var29 = 1265749131 ^ var17x;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == -777792789
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == (1745072845 ^ var17x)) {
                                var29 = 484121755 ^ var17x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == -598576557
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == (35086815 ^ var17x)) {
                                    var29 = 1170183883 ^ var17x;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == -25809768
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) == (660505197 ^ var17x)) {
                                        var29 = 419687175 ^ var17x;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != 2101326418) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17x) != (579702302 ^ var17x));

                    int var10000x = 468604866 ^ var17x;
                    throw new IllegalAccessException("double");
                }
            };
            PacketUtils.BlockHandle var8 = PacketUtils.blockOutbound(var2, var3, var4);
            var6.f864 = var8;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1478640925) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1478640925) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (238454482 ^ var11));

                int var16 = 568739098 ^ var11;
                throw new IllegalAccessException("double");
            }

            var11 = 719538776 ^ var11;
            Blink var7 = this;
            var7.onEnable();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -255334366) {
                var11 = 746234420 ^ var11;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -255334366) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (778467011 ^ var11)) {
                int var10000 = 218506877 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1008869592
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1481461450 ^ var11)) {
                    var10000 = 2041507613 ^ var11;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var10 = 1727736914 ^ 120787515 ^ 564082170;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 45636762) {
            label57: {
                var10 = 1295399759 ^ var10;
                Blink var1 = this;
                PacketUtils.BlockHandle var3 = var1.f864;
                if (var3 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1795786464) {
                        break label57;
                    }

                    var10 ^= 1069902640;
                    Blink var4 = this;
                    PacketUtils.BlockHandle var5 = var4.f864;
                    var5.release();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1792876703) {
                        break label57;
                    }

                    var10 ^= 1989133953;
                } else {
                    label55:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                            case 166478795:
                                var10 ^= 1229630897;
                                break label55;
                            case 200896338:
                                break;
                            case 1236881685:
                            default:
                                break label57;
                            case 2097474115:
                                break label55;
                        }
                    }
                }

                Blink var6 = this;
                Object var2 = null;
                var6.f864 = (PacketUtils.BlockHandle)var2;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 559737706) {
                    var10 ^= 1181446838;
                    Blink var7 = this;
                    var7.onDisable();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 302481112) {
                        var10 = 412207660 ^ var10;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 559737706) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1248736388 ^ var10)) {
                    int var13 = 451668783 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1792876703
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1378207646 ^ var10)) {
                        var13 = 1922574108 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1795786464
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1751341882 ^ var10)) {
                            var13 = 1512120842 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 302481112
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (221607878 ^ var10)) {
                                var13 = 986943087 ^ var10;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 45636762) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (803454187 ^ var10));

            int var10000 = 1959902677 ^ var10;
            throw new IllegalAccessException("double");
        }
    }

    static {
        f871[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f871[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f871[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f871[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f871[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f871[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f871[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f871[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f871[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f871[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f871[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f871[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f871[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f871[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f871[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(8302793560375568613L).nextInt();
        f868 = 16553694 ^ var3;
    }

    public static String jpufxapzgz(byte[] par0, int par1) {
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
            byte[] var28 = f870;
            int var31 = var9;
            byte[] var34 = f870;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m731() {
        return new byte[]{
            32,
            120,
            62,
            82,
            46,
            51,
            125,
            60,
            42,
            35,
            38,
            115,
            117,
            121,
            93,
            38,
            76,
            124,
            37,
            78,
            52,
            113,
            112,
            7,
            1,
            15,
            7,
            39,
            96,
            60,
            71,
            95,
            80,
            109,
            77,
            61,
            13,
            39,
            65,
            27,
            32,
            44,
            29,
            42,
            89,
            66,
            64,
            10,
            48,
            45,
            52,
            54,
            120,
            114,
            93,
            1,
            124,
            38,
            27,
            54,
            70,
            86,
            111,
            25,
            77,
            70,
            86,
            119,
            113,
            56,
            11,
            69,
            22,
            31,
            10,
            103,
            20,
            82,
            100,
            27,
            28,
            99,
            91,
            48,
            60,
            126,
            105,
            76,
            48,
            121,
            75,
            54
        };
    }

    private static int m732(int par0, int par1) {
        return par1 ^ par0;
    }
}
