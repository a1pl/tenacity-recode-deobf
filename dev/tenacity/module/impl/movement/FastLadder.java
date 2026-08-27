package dev.tenacity.module.impl.movement;


import dev.tenacity.utils.client.addons.mobends.client.renderer.SwordTrail;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.play.client.C03PacketPlayer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class FastLadder extends Module {
    private ModeSetting f809;
    private NumberSetting f810;
    private static int f811;
    private transient int f812;
    private static String f813 = ByteBuffer.wrap(m608()).asCharBuffer().toString();
    private static String[] f814 = new String[15];

    public FastLadder() {
        super("FastLadder", Category.MOVEMENT, "Climbs up ladders faster than normal");
        int var38 = 1997138888 ^ 982953730;
        
        String var2 = "FastLadder";
        Category var3 = Category.MOVEMENT;
        String var4 = "Climbs up ladders faster than normal";
        
        var38 = 1178840659 ^ var38;
        var38 = 1937074085 ^ 1819611374 ^ Integer.parseInt("350002642");
        this.f812 = 1204899282 ^ f811;
        var38 = m609(var38, 1701430560);
        var38 = 295703900 ^ var38;
        FastLadder var11 = this;
        String var18 = "Mode";
        String var5 = "Motion";
        byte var6 = 3;
        String[] var28 = new String[var6];
        byte var7 = 0;
        String var8 = "Motion";
        var28[var7] = var8;
        byte var31 = 1;
        String var33 = "Timer";
        var28[var31] = var33;
        byte var32 = 2;
        String var34 = "Position";
        var28[var32] = var34;
        ModeSetting var14 = new ModeSetting(var18, var5, var28);
        var11.f809 = var14;
        var38 = 331347803 ^ var38;
        FastLadder var12 = this;
        String var19 = "Speed";
        double var22 = 1.5;
        double var29 = 5.0;
        double var35 = 0.1;
        double var9 = 0.01;
        NumberSetting var15 = new NumberSetting(var19, var22, var29, var35, var9);
        var12.f810 = var15;
        var38 = 1339586154 ^ var38;
        FastLadder var13 = this;
        byte var16 = 2;
        Setting[] var17 = new Setting[var16];
        byte var20 = 0;
        FastLadder var24 = this;
        ModeSetting var25 = var24.f809;
        var17[var20] = var25;
        byte var21 = 1;
        FastLadder var26 = this;
        NumberSetting var27 = var26.f810;
        var17[var21] = var27;
        var13.addSettings(var17);
        var38 = 2144293788 ^ var38;
    }


    public void onMotionEvent(Location par0) {
        int var97;
        label619: {
            label564: {
                label563: {
                    label620: {
                        label561: {
                            label621: {
                                label559: {
                                    label558: {
                                        label557: {
                                            label582: {
                                                var97 = 626147515 ^ 403661434 ^ 91166080;
                                                label507:
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1047414263) {
                                                    var97 = 636065474 ^ var97;
                                                    FastLadder var2 = this;
                                                    FastLadder var3 = this;
                                                    ModeSetting var40 = var3.f809;
                                                    String var41 = var40.getMode();
                                                    var2.setSuffix(var41);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -287503336) {
                                                        break label582;
                                                    }

                                                    var97 = 1435579169 ^ var97;
                                                    Minecraft var12 = mc;
                                                    EntityPlayerSP var13 = var12.thePlayer;
                                                    byte var14 = (byte)((var13.isOnLadder()) ? 1 : 0);
                                                    if (var14 != (1212846754 ^ var97)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 1112839442) {
                                                            break label558;
                                                        }

                                                        byte var11;
                                                        var97 ^= 1751386546;
                                                        FastLadder var16 = this;
                                                        ModeSetting var17 = var16.f809;
                                                        String var18 = var17.getMode();
                                                        String var10 = var18;
                                                        byte var19 = (byte)(-539925265 ^ var97);
                                                        var11 = var19;
                                                        String var20 = var10;
                                                        int var21 = var20.hashCode();
                                                        int var99 = var21 ^ var97;
                                                        label550:
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var99)) {
                                                            case 128924505:
                                                                label534:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                                        case 60604643:
                                                                        default:
                                                                            break label564;
                                                                        case 136438664:
                                                                            break label534;
                                                                        case 240806977:
                                                                            var97 ^= 519490142;
                                                                            break label534;
                                                                        case 493774918:
                                                                    }
                                                                }

                                                                String var37 = var10;
                                                                String var58 = mokuttwlyl(m606(), var97);
                                                                byte var38 = (byte)((var37.equals(var58)) ? 1 : 0);
                                                                if (var38 != (1054363982 ^ var97)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                        != -155022735) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                                    != -155022735
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                                != (1753611074 ^ var97)
                                                                        );

                                                                        int var119 = 981456766 ^ var97;
                                                                        throw new RuntimeException("double");
                                                                    }

                                                                    var97 = 2071564395 ^ var97;
                                                                    byte var39 = (byte)(1168228645 ^ var97);
                                                                    var11 = var39;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                        != 755894570) {
                                                                        break label563;
                                                                    }

                                                                    var97 = 1023933806 ^ var97;

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)
                                                                            != 163736695) {
                                                                            throw null;
                                                                        }

                                                                        throw new IOException();
                                                                    } catch (IOException var103) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var97)) {
                                                                            case -986586533:
                                                                                var97 = 1890648495 ^ var97;
                                                                                break;
                                                                            case -973911815:
                                                                                var97 = m609(var97, 816403707);
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                            != 1085927200) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var97
                                                                                        )
                                                                                        != 1085927200
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                                    != (671534027 ^ var97)
                                                                            );

                                                                            int var118 = 101015911 ^ var97;
                                                                            throw new IllegalAccessException("double");
                                                                        }

                                                                        var97 = 1973547044 ^ var97;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                                            case 31533855:
                                                                                break;
                                                                            case 163783519:
                                                                                var97 ^= 1131322510;
                                                                            case 740834334:
                                                                                break label550;
                                                                            case 1938362626:
                                                                            default:
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var97
                                                                                            )
                                                                                            != 1559721874
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var97
                                                                                        )
                                                                                        != (801895406 ^ var97)
                                                                                );

                                                                                int var120 = 1710722519 ^ var97;
                                                                                throw new IOException("double");
                                                                        }
                                                                    }
                                                                }
                                                            case 144205798:
                                                                label548:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                                        case 240806977:
                                                                            var97 ^= 2007482359;
                                                                            break label548;
                                                                        case 709076984:
                                                                            break;
                                                                        case 1018732765:
                                                                            break label548;
                                                                        case 1020377340:
                                                                        default:
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var97
                                                                                        )
                                                                                        != -986586533
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                                    != (45702441 ^ var97)
                                                                            );

                                                                            int var115 = 2047697245 ^ var97;
                                                                            throw new IllegalAccessException("double");
                                                                    }
                                                                }

                                                                String var34 = var10;
                                                                String var57 = mokuttwlyl(m605(), var97);
                                                                byte var35 = (byte)((var34.equals(var57)) ? 1 : 0);
                                                                if (var35 != (1468605671 ^ var97)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                        != -1136056518) {
                                                                        break label619;
                                                                    }

                                                                    var97 = 696489014 ^ var97;
                                                                    byte var36 = (byte)(2114629840 ^ var97);
                                                                    var11 = var36;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                        != -262830453) {
                                                                        break label563;
                                                                    }

                                                                    label519:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                                            case 70568094:
                                                                                var97 ^= 29425617;
                                                                                break label519;
                                                                            case 241231250:
                                                                            default:
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var97
                                                                                            )
                                                                                            != -28149757
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var97
                                                                                        )
                                                                                        != (147882670 ^ var97)
                                                                                );

                                                                                int var116 = 427044553 ^ var97;
                                                                                throw new RuntimeException("double");
                                                                            case 1346697729:
                                                                                break label519;
                                                                            case 1980692223:
                                                                        }
                                                                    }

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)
                                                                            != 127370970) {
                                                                            throw null;
                                                                        }

                                                                        throw new IllegalAccessException();
                                                                    } catch (IllegalAccessException var104) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var97)) {
                                                                            case -28149757:
                                                                                var97 = m609(var97, 2069966396);
                                                                                break;
                                                                            case 136815289:
                                                                                var97 = m609(var97, 632264043);
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                        != 626723296) {
                                                                        break label559;
                                                                    }

                                                                    var97 = m609(var97, 2031987964);
                                                                    break;
                                                                } else {
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                                            case 91228998:
                                                                                break;
                                                                            case 95461170:
                                                                            default:
                                                                                break label619;
                                                                            case 161079542:
                                                                                var97 ^= 708831527;
                                                                            case 1325416080:
                                                                                break label550;
                                                                        }
                                                                    }
                                                                }
                                                            case 260093454:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                                        case 226730116:
                                                                            break;
                                                                        case 240806977:
                                                                            var97 ^= 1989350624;
                                                                        case 1478722132:
                                                                            String var22 = var10;
                                                                            String var42 = mokuttwlyl(m607(), var97);
                                                                            byte var23 = (byte)((var22.equals(var42)) ? 1 : 0);
                                                                            if (var23 != (1455263728 ^ var97)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var97
                                                                                    )
                                                                                    != -1242792062) {
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var97
                                                                                                )
                                                                                                != -1242792062
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var97
                                                                                            )
                                                                                            != (709411902 ^ var97)
                                                                                    );

                                                                                    int var10000 = 110568952 ^ var97;
                                                                                    throw new RuntimeException("double");
                                                                                }

                                                                                var97 ^= 1804086559;
                                                                                byte var24 = (byte)(1026925293 ^ var97);
                                                                                var11 = var24;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var97
                                                                                    )
                                                                                    != -374532231) {
                                                                                    break label557;
                                                                                }

                                                                                var97 ^= 1082355503;
                                                                            } else {
                                                                                var97 ^= 722158128;
                                                                            }
                                                                            break label550;
                                                                        case 2042190009:
                                                                        default:
                                                                            break label507;
                                                                    }
                                                                }
                                                            default:
                                                                var97 = m609(var97, 1570264784);
                                                        }

                                                        byte var25 = var11;
                                                        var99 = var25 ^ var97;
                                                        label505:
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var99)) {
                                                            case 59921169:
                                                                label483:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                                        case 25926941:
                                                                        default:
                                                                            break label557;
                                                                        case 59921170:
                                                                            var97 ^= 420358645;
                                                                            break label483;
                                                                        case 109553554:
                                                                            break;
                                                                        case 214992079:
                                                                            break label483;
                                                                    }
                                                                }

                                                                Minecraft var26 = mc;
                                                                EntityPlayerSP var27 = var26.thePlayer;
                                                                NetHandlerPlayClient var28 = var27.sendQueue;
                                                                C03PacketPlayer.C06PacketPlayerPosLook var43 = new C03PacketPlayer.C06PacketPlayerPosLook(
                                                                    var61, var72, var89, var92, var94, (boolean)var9
                                                                );
                                                                Minecraft var4 = mc;
                                                                EntityPlayerSP var60 = var4.thePlayer;
                                                                double var61 = var60.posX;
                                                                Minecraft var5 = mc;
                                                                EntityPlayerSP var69 = var5.thePlayer;
                                                                double var70 = var69.posY;
                                                                FastLadder var6 = this;
                                                                NumberSetting var83 = var6.f810;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                    != 633807275) {
                                                                    break label561;
                                                                }

                                                                var97 = 872553850 ^ var97;
                                                                Double var84 = var83.getValue();
                                                                double var85 = var84;
                                                                double var72 = var70 + var85;
                                                                Minecraft var87 = mc;
                                                                EntityPlayerSP var88 = var87.thePlayer;
                                                                double var89 = var88.posZ;
                                                                Minecraft var7 = mc;
                                                                EntityPlayerSP var91 = var7.thePlayer;
                                                                float var92 = var91.rotationYaw;
                                                                Minecraft var8 = mc;
                                                                EntityPlayerSP var93 = var8.thePlayer;
                                                                float var94 = var93.rotationPitch;
                                                                byte var9 = (byte)(1354430799 ^ var97);
                                                                
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                    != -2049455494) {
                                                                    break label620;
                                                                }

                                                                var97 = 1544850539 ^ var97;
                                                                var28.addToSendQueue(var43);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                    != 1702078752) {
                                                                    break label558;
                                                                }

                                                                var97 ^= 298265221;
                                                                Minecraft var29 = mc;
                                                                EntityPlayerSP var30 = var29.thePlayer;
                                                                Minecraft var44 = mc;
                                                                EntityPlayerSP var45 = var44.thePlayer;
                                                                double var46 = var45.posX;
                                                                Minecraft var63 = mc;
                                                                EntityPlayerSP var64 = var63.thePlayer;
                                                                double var65 = var64.posY;
                                                                FastLadder var74 = this;
                                                                NumberSetting var75 = var74.f810;
                                                                Double var76 = var75.getValue();
                                                                double var77 = var76;
                                                                double var67 = var65 + var77;
                                                                Minecraft var79 = mc;
                                                                EntityPlayerSP var80 = var79.thePlayer;
                                                                double var81 = var80.posZ;
                                                                var30.setPosition(var46, var67, var81);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                    != -347407096) {
                                                                    break label621;
                                                                }

                                                                var97 ^= 1718985218;
                                                                break;
                                                            case 59921170:
                                                                var97 = m609(var97, 1312222009);
                                                                FastLadder var31 = this;
                                                                FastLadder var48 = this;
                                                                NumberSetting var49 = var48.f810;
                                                                Double var50 = var49.getValue();
                                                                float var51 = var50.floatValue();
                                                                byte var59 = (byte)(864036555 ^ var97);
                                                                SwordTrail.request(var31, var51, var59);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                    != -1677641783) {
                                                                    break label507;
                                                                }

                                                                var97 = 460156219 ^ var97;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                    != 1198153233) {
                                                                    break label563;
                                                                }

                                                                var97 = 171874668 ^ var97;

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)
                                                                        != 58346210) {
                                                                        throw null;
                                                                    }

                                                                    throw new RuntimeException();
                                                                } catch (RuntimeException var102) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var97)) {
                                                                        case 379491697:
                                                                            var97 = 1978440071 ^ var97;
                                                                            break;
                                                                        case 1559721874:
                                                                            var97 = 480355803 ^ var97;
                                                                            break;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                    != -1174775478) {
                                                                    break label564;
                                                                }

                                                                var97 ^= 740537994;
                                                                break;
                                                            case 59921171:
                                                                label500:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                                        case 59921170:
                                                                            var97 ^= 1980641414;
                                                                            break label500;
                                                                        case 237308806:
                                                                            break;
                                                                        case 512821671:
                                                                        default:
                                                                            break label561;
                                                                        case 552142658:
                                                                            break label500;
                                                                    }
                                                                }

                                                                Minecraft var32 = mc;
                                                                EntityPlayerSP var33 = var32.thePlayer;
                                                                FastLadder var52 = this;
                                                                NumberSetting var53 = var52.f810;
                                                                Double var54 = var53.getValue();
                                                                double var55 = var54;
                                                                var33.motionY = var55;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                    != 1573382704) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                                != 1573382704
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                            != (1501092773 ^ var97)
                                                                    );

                                                                    int var125 = 1484703708 ^ var97;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var97 = 1535619013 ^ var97;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                    != -2114284518) {
                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                                != -2114284518
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                            == (1704297182 ^ var97)) {
                                                                            int var123 = 988123686 ^ var97;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                                    == 1689876459
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var97
                                                                                    )
                                                                                    == (1628865783 ^ var97)) {
                                                                                var123 = 319698200 ^ var97;
                                                                                throw new IOException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                label492:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                                        case 163369093:
                                                                            break label492;
                                                                        case 192610274:
                                                                            var97 ^= 1252484375;
                                                                            break label492;
                                                                        case 345392711:
                                                                            break;
                                                                        case 983532686:
                                                                        default:
                                                                            break label582;
                                                                    }
                                                                }

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)
                                                                        != 59175222) {
                                                                        throw null;
                                                                    }

                                                                    throw new RuntimeException();
                                                                } catch (RuntimeException var101) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var97)) {
                                                                        case -941049294:
                                                                            var97 = 899020424 ^ var97;
                                                                            break;
                                                                        case -725500768:
                                                                            var97 = 2012272218 ^ var97;
                                                                            break;
                                                                        default:
                                                                            throw new IOException("Error in hash");
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                        != 1799818867) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                                    != 1799818867
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                                != (438129724 ^ var97)
                                                                        );

                                                                        int var122 = 1900454715 ^ var97;
                                                                        throw new IOException("double");
                                                                    }
                                                                }

                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                                        case 66803735:
                                                                            var97 ^= 376708205;
                                                                            break label505;
                                                                        case 1238806890:
                                                                            break;
                                                                        case 1692765933:
                                                                        default:
                                                                            break label558;
                                                                        case 1848745324:
                                                                            break label505;
                                                                    }
                                                                }
                                                            default:
                                                                label460:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                                        case 59921170:
                                                                            var97 ^= 111816803;
                                                                            break label460;
                                                                        case 280173816:
                                                                            break;
                                                                        case 1273356573:
                                                                        default:
                                                                            break label559;
                                                                        case 1685881698:
                                                                            break label460;
                                                                    }
                                                                }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -655889125) {
                                                            var97 = m609(var97, 395039582);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)
                                                                    != 40142749) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var100) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var97)) {
                                                                    case -1026928704:
                                                                        var97 = 1623252865 ^ var97;
                                                                        break;
                                                                    case 1689876459:
                                                                        var97 = 336509060 ^ var97;
                                                                        break;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -993217589) {
                                                                var97 = 1933667483 ^ var97;
                                                                return;
                                                            }
                                                            break label620;
                                                        }
                                                        break label621;
                                                    }

                                                    var97 = m609(var97, 201874138);
                                                    FastLadder var15 = this;
                                                    SwordTrail.release(var15);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 571884482) {
                                                        var97 = 1335505562 ^ var97;
                                                        return;
                                                    }
                                                    break label557;
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -1047414263) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (574313766 ^ var97)
                                                        )
                                                     {
                                                        int var133 = 635276265 ^ var97;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1677641783
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                == (1952274555 ^ var97)) {
                                                            var133 = 1061179640 ^ var97;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -287503336) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (481275963 ^ var97)) {
                                                    int var148 = 407795224 ^ var97;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 136815289
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                            == (673460293 ^ var97)) {
                                                        var148 = 39907539 ^ var97;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -725500768
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                == (616632108 ^ var97)) {
                                                            var148 = 517077945 ^ var97;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -374532231) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (611338636 ^ var97)) {
                                                int var142 = 486010304 ^ var97;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 571884482
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1816644752 ^ var97)
                                                    )
                                                 {
                                                    var142 = 87218562 ^ var97;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -973911815) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1488011315 ^ var97)) {
                                            int var145 = 1192556772 ^ var97;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 1112839442
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1405142009 ^ var97)) {
                                                var145 = 2106624465 ^ var97;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 1702078752
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1724180552 ^ var97)
                                                    )
                                                 {
                                                    var145 = 1903572965 ^ var97;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 626723296) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != (1555722945 ^ var97));

                                int var121 = 1084189722 ^ var97;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -655889125) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (2109549645 ^ var97)) {
                                    int var135 = 1710395324 ^ var97;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -347407096
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1368283604 ^ var97)) {
                                        var135 = 405211818 ^ var97;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 633807275) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != (1712594362 ^ var97));

                        int var141 = 1494991553 ^ var97;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -2049455494) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (210221792 ^ var97)) {
                            int var137 = 19368681 ^ var97;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -993217589
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (411152898 ^ var97)) {
                                var137 = 354481035 ^ var97;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -941049294
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1693432141 ^ var97)) {
                                    var137 = 1739770444 ^ var97;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -306811389
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1498760885 ^ var97)) {
                                        var137 = 1248457684 ^ var97;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 755894570) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1833243417 ^ var97)) {
                        int var126 = 1152835449 ^ var97;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 1590155024
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1377649395 ^ var97)) {
                            var126 = 666344101 ^ var97;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1026928704
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (656641045 ^ var97)) {
                                var126 = 387132035 ^ var97;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 379491697
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (878134448 ^ var97)) {
                                    var126 = 142745877 ^ var97;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 1198153233
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (957043174 ^ var97)) {
                                        var126 = 1932845593 ^ var97;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 24434817
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (985531439 ^ var97)) {
                                            var126 = 253513785 ^ var97;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -262830453
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1212210909 ^ var97)) {
                                                var126 = 966050471 ^ var97;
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

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -1174775478) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != (1739942249 ^ var97));

            int var144 = 1417737997 ^ var97;
            throw new RuntimeException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -1136056518) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != (1224084356 ^ var97));

        int var117 = 460924380 ^ var97;
        throw new RuntimeException("double");
    }

    @Override
    public void onDisable() {
        int var5 = 1409743557 ^ 599994945 ^ 91166080;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1789466589) {
            var5 = 1852863076 ^ var5;
            FastLadder var1 = this;
            SwordTrail.release(var1);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -422216960) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -422216960) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (711380124 ^ var5));

                int var10 = 599748323 ^ var5;
                throw new RuntimeException("double");
            }

            var5 = 790992494 ^ var5;
            FastLadder var2 = this;
            var2.onDisable();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1611020175) {
                var5 = 301404690 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1789466589) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1012429674 ^ var5)) {
                int var10000 = 1294217295 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 272718049
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (266443892 ^ var5)) {
                    var10000 = 1274375120 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1611020175
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1606532274 ^ var5)) {
                        var10000 = 838453426 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f814[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f814[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f814[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f814[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f814[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f814[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f814[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f814[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f814[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f814[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f814[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f814[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f814[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f814[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f814[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(-8777090582772363511L).nextInt();
        f811 = -490049594 ^ var3;
    }

    public static String mokuttwlyl(byte[] par0, int par1) {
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
        String var29 = f813;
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
                byte[] var85 = var11;
                Charset var89 = StandardCharsets.UTF_16BE;
                return new String(var85, var89);
            }

            byte[] var35 = var11;
            int var67 = var12;
            byte var86 = var35[var67];
            byte[] var90 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var91 = var90[var92];
            int var87 = var86 ^ var91;
            byte var88 = (byte)var87;
            var35[var67] = var88;
            var12++;
        }
    }

    private static byte[] m605() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 0};
    }

    private static byte[] m606() {
        return new byte[]{0, 0, 0, 5, 0, 0, 0, 6};
    }

    private static byte[] m607() {
        return new byte[]{0, 0, 0, 8, 0, 0, 0, 11};
    }

    private static byte[] m608() {
        return new byte[]{
            49,
            121,
            54,
            87,
            54,
            68,
            53,
            95,
            55,
            94,
            49,
            90,
            49,
            100,
            53,
            93,
            51,
            91,
            51,
            92,
            56,
            64,
            49,
            100,
            53,
            90,
            50,
            69,
            51,
            94,
            50,
            76,
            49,
            93,
            53,
            90,
            50,
            88
        };
    }

    private static int m609(int par0, int par1) {
        return par0 ^ par1;
    }
}
