package dev.tenacity.module.impl.combat;


import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C03PacketPlayer;
import org.lwjglx.input.Mouse;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class FastBow extends Module {
    private ModeSetting f542;
    private NumberSetting f543;
    private TimerUtil f544;
    private static int f545;
    private transient int f546;
    private static String[] f547 = new String[13];


    public void onMotionEvent(Location par0) {
        int var90;
        label629: {
            label585: {
                label584: {
                    label583: {
                        label582: {
                            label581: {
                                label580: {
                                    label630: {
                                        label578: {
                                            label607: {
                                                var90 = 2079171191 ^ 187608578 ^ 374266360;
                                                label472:
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 879668331) {
                                                    var90 = 173414856 ^ var90;
                                                    Minecraft var2 = mc;
                                                    EntityPlayerSP var13 = var2.thePlayer;
                                                    ItemStack var14 = var13.getCurrentEquippedItem();
                                                    if (var14 == null) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 1725850155) {
                                                            var90 = 1830568041 ^ var90;
                                                            return;
                                                        }
                                                        break label582;
                                                    }

                                                    var90 = m380(var90, 2006576988);
                                                    FastBow var15 = this;
                                                    TimerUtil var16 = var15.f544;
                                                    FastBow var3 = this;
                                                    NumberSetting var59 = var3.f543;
                                                    Double var60 = var59.getValue();
                                                    long var61 = var60.longValue();
                                                    long var5 = 250L;
                                                    long var63 = var61 * var5;
                                                    byte var17 = (byte)((var16.hasTimeElapsed(var63)) ? 1 : 0);
                                                    if (var17 != (457319193 ^ var90)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != -636413752) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                        != -636413752
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                    != (703122805 ^ var90)
                                                            );

                                                            int var137 = 1774766318 ^ var90;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var90 = 43311328 ^ var90;
                                                        FastBow var18 = this;
                                                        ModeSetting var19 = var18.f542;
                                                        String var20 = var19.getMode();
                                                        String var10 = var20;
                                                        byte var21 = (byte)(-433505274 ^ var90);
                                                        byte var11 = var21;
                                                        String var22 = var10;
                                                        int var23 = var22.hashCode();
                                                        int var92 = var23 ^ var90;
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var92)) {
                                                            case 185257714:
                                                                label569:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var90)) {
                                                                        case 34603620:
                                                                            var90 ^= 589250234;
                                                                            break label569;
                                                                        case 605744981:
                                                                        default:
                                                                            break label583;
                                                                        case 1614150543:
                                                                            break label569;
                                                                        case 1661838727:
                                                                    }
                                                                }

                                                                String var56 = var10;
                                                                String var74 = gwqxyjhqvu(m378(), m377(), var90);
                                                                byte var57 = (byte)((var56.equals(var74)) ? 1 : 0);
                                                                if (var57 != (986316099 ^ var90)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                        != -699405799) {
                                                                        break label581;
                                                                    }

                                                                    var90 ^= 1990952313;
                                                                    byte var58 = (byte)(1281521722 ^ var90);
                                                                    var11 = var58;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                        != 1662239186) {
                                                                        break label581;
                                                                    }

                                                                    label560:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var90)) {
                                                                            case 67011730:
                                                                                var90 ^= 251582585;
                                                                            case 634880953:
                                                                                break label560;
                                                                            case 1081850346:
                                                                                break;
                                                                            case 1209664895:
                                                                            default:
                                                                                break label584;
                                                                        }
                                                                    }

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var90)
                                                                            != 17773597) {
                                                                            throw null;
                                                                        }

                                                                        throw new IllegalAccessException();
                                                                    } catch (IllegalAccessException var94) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var90)) {
                                                                            case 350552602:
                                                                                var90 = m380(var90, 189124429);
                                                                                break;
                                                                            case 1335232457:
                                                                                var90 ^= 1613475831;
                                                                                break;
                                                                            default:
                                                                                throw new RuntimeException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                        != 1321957490) {
                                                                        break label629;
                                                                    }

                                                                    var90 = m380(var90, 1480279189);
                                                                } else {
                                                                    var90 = m380(var90, 724293336);
                                                                }
                                                                break;
                                                            case 222153407:
                                                                var90 = m380(var90, 438356411);
                                                                String var24 = var10;
                                                                String var65 = gwqxyjhqvu(m379(), m377(), var90);
                                                                byte var25 = (byte)((var24.equals(var65)) ? 1 : 0);
                                                                if (var25 != (66456130 ^ var90)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                        != 531649040) {
                                                                        break label472;
                                                                    }

                                                                    var90 = 1936260921 ^ var90;
                                                                    byte var26 = (byte)(1889465722 ^ var90);
                                                                    var11 = var26;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                        != -2064143397) {
                                                                        break label582;
                                                                    }

                                                                    var90 = 1635573472 ^ var90;
                                                                } else {
                                                                    var90 = m380(var90, 303309273);
                                                                }
                                                                break;
                                                            default:
                                                                var90 = m380(var90, 137685090);
                                                        }

                                                        byte var27 = var11;
                                                        var92 = var27 ^ var90;
                                                        label533:
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var92)) {
                                                            case 44443032:
                                                                var90 = m380(var90, 1602673134);
                                                                byte var28 = (byte)(1315238516 ^ var90);
                                                                byte var29 = (byte)((Mouse.isButtonDown(var28)) ? 1 : 0);
                                                                if (var29 == (1315238517 ^ var90)) {
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var90)) {
                                                                            case 5903329:
                                                                                break;
                                                                            case 132373414:
                                                                                var90 ^= 253542439;
                                                                                break label533;
                                                                            case 1322244077:
                                                                            default:
                                                                                break label472;
                                                                            case 1568085367:
                                                                                break label533;
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                        != 1931973546) {
                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                                    != -494806957
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                                == (488389174 ^ var90)) {
                                                                                int var127 = 766987493 ^ var90;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var90
                                                                                        )
                                                                                        == 1931973546
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var90
                                                                                        )
                                                                                        == (2099522737 ^ var90)) {
                                                                                    var127 = 2091392479 ^ var90;
                                                                                    throw new IOException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    var90 ^= 879116093;
                                                                    Minecraft var30 = mc;
                                                                    EntityPlayerSP var31 = var30.thePlayer;
                                                                    ItemStack var32 = var31.getCurrentEquippedItem();
                                                                    Item var33 = var32.getItem();
                                                                    byte var34 = (byte)((var33 instanceof ItemBow) ? 1 : 0);
                                                                    if (var34 == (2047003976 ^ var90)) {
                                                                        var90 = m380(var90, 997916442);
                                                                        break;
                                                                    } else {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                            != -803837373) {
                                                                            break label580;
                                                                        }

                                                                        var90 ^= 958026992;
                                                                        byte var35 = (byte)(1125685688 ^ var90);
                                                                        int var12 = var35;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                            != 415550914) {
                                                                            break label581;
                                                                        }

                                                                        var90 ^= 1887314125;

                                                                        label552:
                                                                        while (true) {
                                                                            int var36 = var12;
                                                                            byte var66 = (byte)(862370145 ^ var90);
                                                                            if (var36 >= var66) {
                                                                                var90 ^= 972465870;
                                                                                Minecraft var37 = mc;
                                                                                byte var67 = (byte)(177217467 ^ var90);
                                                                                var37.rightClickDelayTimer = var67;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var90
                                                                                    )
                                                                                    != 1417739736) {
                                                                                    break label580;
                                                                                }

                                                                                var90 ^= 450200445;
                                                                                Minecraft var38 = mc;
                                                                                PlayerControllerMP var39 = var38.playerController;
                                                                                Minecraft var68 = mc;
                                                                                EntityPlayerSP var69 = var68.thePlayer;
                                                                                var39.onStoppedUsingItem(var69);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var90
                                                                                    )
                                                                                    != -2110986704) {
                                                                                    break label630;
                                                                                }

                                                                                var90 ^= 1362996884;
                                                                                break label533;
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                                != -1690973271) {
                                                                                break label630;
                                                                            }

                                                                            var90 = 1583542666 ^ var90;
                                                                            Minecraft var4 = mc;
                                                                            EntityPlayerSP var75 = var4.thePlayer;
                                                                            double var76 = var75.posX;
                                                                            Minecraft var7 = mc;
                                                                            EntityPlayerSP var79 = var7.thePlayer;
                                                                            double var80 = var79.posY;
                                                                            Minecraft var8 = mc;
                                                                            EntityPlayerSP var82 = var8.thePlayer;
                                                                            double var83 = var82.posZ;
                                                                            Minecraft var9 = mc;
                                                                            EntityPlayerSP var85 = var9.thePlayer;
                                                                            boolean var86 = var85.onGround;
                                                                            C03PacketPlayer.C04PacketPlayerPosition var42 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                var76, var80, var83, var86
                                                                            );
                                                                            PacketUtils.sendPacketNoEvent(var42);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                                != 1747077115) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var90
                                                                                            )
                                                                                            != 1747077115
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var90
                                                                                        )
                                                                                        != (2097834760 ^ var90)
                                                                                );

                                                                                int var117 = 2004407478 ^ var90;
                                                                                throw new IOException("double");
                                                                            }

                                                                            var90 = 1025065507 ^ var90;
                                                                            var12 += 1344080605 ^ var90;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                                != -2132257054) {
                                                                                break label607;
                                                                            }

                                                                            label434:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var90
                                                                                )) {
                                                                                    case 188224791:
                                                                                        var90 ^= 1751408979;
                                                                                        break label434;
                                                                                    case 421715156:
                                                                                    default:
                                                                                        break label582;
                                                                                    case 444774550:
                                                                                        break label434;
                                                                                    case 1154071642:
                                                                                }
                                                                            }

                                                                            try {
                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var90
                                                                                    )
                                                                                    != 225146908) {
                                                                                    throw null;
                                                                                }

                                                                                throw new IllegalAccessException();
                                                                            } catch (IllegalAccessException var96) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var90
                                                                                )) {
                                                                                    case -1452141533:
                                                                                        var90 = m380(var90, 305820326);
                                                                                        break;
                                                                                    case -1010082695:
                                                                                        var90 = m380(var90, 1601002413);
                                                                                        break;
                                                                                    default:
                                                                                        throw new IOException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var90
                                                                                    )
                                                                                    != 950108435) {
                                                                                    break label584;
                                                                                }

                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var90
                                                                                    )) {
                                                                                        case 129464917:
                                                                                            var90 ^= 1416792407;
                                                                                            continue label552;
                                                                                        case 211226451:
                                                                                            break;
                                                                                        case 1514982078:
                                                                                            continue label552;
                                                                                        case 1833571826:
                                                                                        default:
                                                                                            break label581;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            case 44443038:
                                                                label531:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var90)) {
                                                                        case 44443038:
                                                                            var90 ^= 799958661;
                                                                            break label531;
                                                                        case 911711502:
                                                                            break;
                                                                        case 1403188221:
                                                                            break label531;
                                                                        case 1787757573:
                                                                        default:
                                                                            break label580;
                                                                    }
                                                                }

                                                                byte var43 = (byte)(1045187871 ^ var90);
                                                                byte var44 = (byte)((Mouse.isButtonDown(var43)) ? 1 : 0);
                                                                if (var44 == (1045187870 ^ var90)) {
                                                                    var90 = m380(var90, 2134146892);
                                                                    break;
                                                                } else {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                        != -228431631) {
                                                                        break label583;
                                                                    }

                                                                    var90 ^= 2000511662;
                                                                    Minecraft var45 = mc;
                                                                    EntityPlayerSP var46 = var45.thePlayer;
                                                                    ItemStack var47 = var46.getCurrentEquippedItem();
                                                                    Item var48 = var47.getItem();
                                                                    byte var49 = (byte)((var48 instanceof ItemBow) ? 1 : 0);
                                                                    if (var49 == (1232154544 ^ var90)) {
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var90
                                                                            )) {
                                                                                case 205522936:
                                                                                    break label533;
                                                                                case 239797524:
                                                                                    var90 ^= 134815202;
                                                                                    break label533;
                                                                                case 297625957:
                                                                                default:
                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var90
                                                                                                )
                                                                                                != 1335232457
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var90
                                                                                            )
                                                                                            == (885469867 ^ var90)) {
                                                                                            int var108 = 2083922253
                                                                                                ^ var90;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var90
                                                                                                    )
                                                                                                    == -1452141533
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var90
                                                                                                    )
                                                                                                    == (
                                                                                                        855870670
                                                                                                            ^ var90
                                                                                                    )) {
                                                                                                var108 = 294212133
                                                                                                    ^ var90;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                case 636281033:
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                            != 1267301762) {
                                                                            break label584;
                                                                        }

                                                                        var90 ^= 1858972061;
                                                                        byte var50 = (byte)(666666541 ^ var90);
                                                                        int var87 = var50;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                            != 1038365033) {
                                                                            break label630;
                                                                        }

                                                                        var90 ^= 1950111398;

                                                                        label524:
                                                                        while (true) {
                                                                            int var51 = var87;
                                                                            byte var70 = (byte)(1400950943 ^ var90);
                                                                            if (var51 >= var70) {
                                                                                var90 = m380(var90, 1277521946);
                                                                                Minecraft var52 = mc;
                                                                                byte var71 = (byte)(530948241 ^ var90);
                                                                                var52.rightClickDelayTimer = var71;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var90
                                                                                    )
                                                                                    != -47381368) {
                                                                                    break label585;
                                                                                }

                                                                                var90 ^= 1626557221;
                                                                                Minecraft var53 = mc;
                                                                                PlayerControllerMP var54 = var53.playerController;
                                                                                Minecraft var72 = mc;
                                                                                EntityPlayerSP var73 = var72.thePlayer;
                                                                                var54.onStoppedUsingItem(var73);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var90
                                                                                    )
                                                                                    != -88646237) {
                                                                                    break label581;
                                                                                }

                                                                                label480:
                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var90
                                                                                    )) {
                                                                                        case 112728058:
                                                                                            var90 ^= 50778302;
                                                                                            break label480;
                                                                                        case 612350333:
                                                                                        default:
                                                                                            break label629;
                                                                                        case 1165894322:
                                                                                            break;
                                                                                        case 1230645331:
                                                                                            break label480;
                                                                                    }
                                                                                }

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var90
                                                                                        )
                                                                                        != 14356019) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new IllegalAccessException();
                                                                                } catch (IllegalAccessException var93) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var90
                                                                                    )) {
                                                                                        case -494806957:
                                                                                            var90 = m380(
                                                                                                var90, 1309923092
                                                                                            );
                                                                                            break;
                                                                                        case 1533446554:
                                                                                            var90 = 2033138989 ^ var90;
                                                                                            break;
                                                                                        default:
                                                                                            throw new IllegalAccessException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var90
                                                                                    )
                                                                                    != -1843437327) {
                                                                                    break label607;
                                                                                }

                                                                                var90 = m380(var90, 1933303372);
                                                                                break label533;
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                                != -1677294502) {
                                                                                break label629;
                                                                            }

                                                                            var90 ^= 1023042568;
                                                                            byte var78 = (byte)(1870312578 ^ var90);
                                                                            C03PacketPlayer var55 = new C03PacketPlayer(
                                                                                (var78 != 0)
                                                                            );
                                                                            PacketUtils.sendPacketNoEvent(var55);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                                != 2077598747) {
                                                                                break label581;
                                                                            }

                                                                            var90 ^= 195581196;
                                                                            var87 += 1691541902 ^ var90;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                                != 647433339) {
                                                                                break label629;
                                                                            }

                                                                            label411:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var90
                                                                                )) {
                                                                                    case 26820707:
                                                                                    default:
                                                                                        break label585;
                                                                                    case 56160727:
                                                                                        var90 ^= 251851865;
                                                                                        break label411;
                                                                                    case 268548973:
                                                                                        break;
                                                                                    case 1744239889:
                                                                                        break label411;
                                                                                }
                                                                            }

                                                                            try {
                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var90
                                                                                    )
                                                                                    != 14893470) {
                                                                                    throw null;
                                                                                }

                                                                                throw new IllegalAccessException();
                                                                            } catch (IllegalAccessException var95) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var90
                                                                                )) {
                                                                                    case 1585491635:
                                                                                        var90 ^= 1571614190;
                                                                                        break;
                                                                                    case 2108745530:
                                                                                        var90 ^= 2043339999;
                                                                                        break;
                                                                                    default:
                                                                                        throw new RuntimeException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var90
                                                                                    )
                                                                                    != -1276657215) {
                                                                                    break label578;
                                                                                }

                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var90
                                                                                    )) {
                                                                                        case 160568976:
                                                                                            var90 ^= 1711024307;
                                                                                            continue label524;
                                                                                        case 801420590:
                                                                                        default:
                                                                                            break label630;
                                                                                        case 930979660:
                                                                                            break;
                                                                                        case 2002517985:
                                                                                            continue label524;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            default:
                                                                label494:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var90)) {
                                                                        case 44443038:
                                                                            var90 ^= 1352276425;
                                                                            break label494;
                                                                        case 1088210273:
                                                                        default:
                                                                            break label578;
                                                                        case 1651010526:
                                                                            break label494;
                                                                        case 1927578142:
                                                                    }
                                                                }
                                                        }

                                                        FastBow var40 = this;
                                                        TimerUtil var41 = var40.f544;
                                                        var41.reset();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 197235346) {
                                                            var90 = 2066662073 ^ var90;
                                                            return;
                                                        }
                                                        break label630;
                                                    }

                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var90)) {
                                                            case 57807952:
                                                            default:
                                                                break label607;
                                                            case 80756546:
                                                                var90 = 555013106 ^ var90;
                                                                return;
                                                            case 360688271:
                                                                return;
                                                            case 678393518:
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != 350552602) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                        == (1665136628 ^ var90)) {
                                                        int var129 = 1045084415 ^ var90;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == -1894687528
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                == (1392863033 ^ var90)) {
                                                            var129 = 910633866 ^ var90;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 531649040
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                    == (1885684877 ^ var90)) {
                                                                var129 = 97694840 ^ var90;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                        == 879668331
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                                        == (312689984 ^ var90)) {
                                                                    var129 = 529710413 ^ var90;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != -2132257054) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (234170881 ^ var90)) {
                                                    int var115 = 662686269 ^ var90;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == -1843437327
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                            == (1505254179 ^ var90)) {
                                                        var115 = 1332623578 ^ var90;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != -1276657215) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != (1344882779 ^ var90));

                                        int var10000 = 2084951071 ^ var90;
                                        throw new IOException("double");
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != -1690973271) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1083209502 ^ var90)) {
                                            int var133 = 2055437161 ^ var90;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == -2110986704
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1346191740 ^ var90)) {
                                                var133 = 1354312508 ^ var90;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 197235346
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1904835845 ^ var90)
                                                    )
                                                 {
                                                    var133 = 1291178978 ^ var90;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 1038365033
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                            == (1182480451 ^ var90)) {
                                                        var133 = 811493802 ^ var90;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != -803837373) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (128496578 ^ var90)) {
                                        int var124 = 73852064 ^ var90;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 1417739736
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1020873920 ^ var90)) {
                                            var124 = 514274145 ^ var90;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 1585491635
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1386120508 ^ var90)) {
                                                var124 = 1501108724 ^ var90;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != 415550914) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1836145795 ^ var90)) {
                                    int var118 = 1714694716 ^ var90;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 2077598747
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1111173347 ^ var90)) {
                                        var118 = 1728021274 ^ var90;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == -1010082695
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1396174718 ^ var90)) {
                                            var118 = 441151936 ^ var90;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 1662239186
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1883231741 ^ var90)) {
                                                var118 = 1920317964 ^ var90;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == -88646237
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (693027266 ^ var90)) {
                                                    var118 = 1436543240 ^ var90;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == -699405799
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90)
                                                            == (318729827 ^ var90)) {
                                                        var118 = 1922313807 ^ var90;
                                                        throw new IOException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != 238838112) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1622939421 ^ var90)) {
                                int var138 = 1170761287 ^ var90;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 1725850155
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1188754467 ^ var90)) {
                                    var138 = 574155552 ^ var90;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == -2064143397
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (771859171 ^ var90)) {
                                        var138 = 167127118 ^ var90;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 2108745530
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (840817286 ^ var90)) {
                                            var138 = 849380490 ^ var90;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != -759724199) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (2066858120 ^ var90)) {
                            int var110 = 1119979963 ^ var90;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == -228431631
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1704422094 ^ var90)) {
                                var110 = 506412070 ^ var90;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != 950108435) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (439742312 ^ var90)) {
                        int var112 = 444825118 ^ var90;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == -826925112
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1359964125 ^ var90)) {
                            var112 = 659288921 ^ var90;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 1267301762
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1997457195 ^ var90)) {
                                var112 = 1020549546 ^ var90;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != -47381368) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != (1499785514 ^ var90));

            int var107 = 7372698 ^ var90;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) != 647433339) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1652157299 ^ var90)) {
                int var103 = 1817455642 ^ var90;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == -1677294502
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1847341415 ^ var90)) {
                    var103 = 606750151 ^ var90;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 1321957490
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1947997410 ^ var90)) {
                        var103 = 1556750620 ^ var90;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == 1533446554
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var90) == (1601209495 ^ var90)) {
                            var103 = 1669409920 ^ var90;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var6 = 513913497 ^ 820182585 ^ 374266360;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1066620223) {
            var6 ^= 189278990;
            Minecraft var1 = mc;
            byte var2 = (byte)(860208722 ^ var6);
            var1.rightClickDelayTimer = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1708264783) {
                var6 = 456734215 ^ var6;
                FastBow var3 = this;
                var3.onDisable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1139032713) {
                    var6 = 808540166 ^ var6;
                    return;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1139032713) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (1614326613 ^ var6));

                int var11 = 757767748 ^ var6;
                throw new IOException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1032944968) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (993110647 ^ var6)) {
                int var10000 = 288672843 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1708264783
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (539575187 ^ var6)) {
                    var10000 = 1616094512 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1066620223
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (563420700 ^ var6)) {
                        var10000 = 1740496468 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public FastBow() {
        super("FastBow", Category.COMBAT, "shoot bows faster");
        int var38 = 1065282670 ^ 1042875860;
        
        String var2 = "FastBow";
        Category var3 = Category.COMBAT;
        String var4 = "shoot bows faster";
        
        var38 = m380(var38, 648900600);
        var38 = 1599277950 ^ 199018660 ^ Integer.parseInt("1937065368");
        this.f546 = 1563774763 ^ f545;
        var38 = 874172872 ^ var38;
        var38 = 243083725 ^ var38;
        FastBow var11 = this;
        String var20 = "Mode";
        String var5 = "Vanilla";
        byte var6 = 2;
        String[] var30 = new String[var6];
        byte var7 = 0;
        String var8 = "Vanilla";
        var30[var7] = var8;
        byte var33 = 1;
        String var34 = "Ghostly";
        var30[var33] = var34;
        ModeSetting var15 = new ModeSetting(var20, var5, var30);
        var11.f542 = var15;
        var38 = 117839439 ^ var38;
        FastBow var12 = this;
        String var21 = "Shot Delay";
        double var24 = 0.0;
        double var31 = 2.0;
        double var35 = 0.0;
        double var9 = 0.1;
        NumberSetting var16 = new NumberSetting(var21, var24, var31, var35, var9);
        var12.f543 = var16;
        var38 = 239336152 ^ var38;
        FastBow var13 = this;
        TimerUtil var17 = new TimerUtil();
        var13.f544 = var17;
        var38 = 1039193411 ^ var38;
        FastBow var14 = this;
        byte var18 = 2;
        Setting[] var19 = new Setting[var18];
        byte var22 = 0;
        FastBow var26 = this;
        ModeSetting var27 = var26.f542;
        var19[var22] = var27;
        byte var23 = 1;
        FastBow var28 = this;
        NumberSetting var29 = var28.f543;
        var19[var23] = var29;
        var14.addSettings(var19);
        var38 = 1506065540 ^ var38;
    }

    static {
        f547[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f547[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f547[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f547[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f547[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f547[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f547[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f547[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f547[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f547[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f547[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f547[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f547[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(7047536529308309169L).nextInt();
        f545 = 1672822771 ^ var3;
    }

    public static String gwqxyjhqvu(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m377() {
        return new byte[]{
            89,
            69,
            67,
            6,
            12,
            26,
            8,
            55,
            63,
            105,
            62,
            62,
            79,
            104,
            78,
            20,
            47,
            1,
            121,
            110,
            24,
            1,
            116,
            86,
            43,
            126,
            90,
            40,
            59,
            71,
            61,
            103,
            71,
            124,
            3,
            69,
            106,
            73,
            102,
            98,
            96
        };
    }

    private static byte[] m378() {
        return new byte[]{-98, -126, 117, 99, 61, 77, 56, 96, 6, 57, 6, 100, 124, 53, 120, 69};
    }

    private static byte[] m379() {
        return new byte[]{-111, -116, 119, 116, 58, 67, 59, 104, 9, 44, 10, 127, 121, 53, 125, 93};
    }

    private static int m380(int par0, int par1) {
        return par1 ^ par0;
    }
}
