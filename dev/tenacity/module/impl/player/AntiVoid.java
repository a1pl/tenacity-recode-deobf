package dev.tenacity.module.impl.player;


import dev.tenacity.module.ModuleManager;
import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.movement.Speed;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class AntiVoid extends Module {
    private ModeSetting f128;
    private NumberSetting f129;
    private TimerUtil f130;
    private boolean f131;
    private double f132;
    private List<Packet> f133;
    private static int f134;
    private transient int f135;
    private static String[] f136 = new String[13];

    public AntiVoid() {
        super("AntiVoid", Category.PLAYER, "saves you from the void");
        int var38 = 945740904 ^ 1717972428;
        
        String var2 = "AntiVoid";
        Category var3 = Category.PLAYER;
        String var4 = "saves you from the void";
        
        var38 = m131(var38, 1458060595);
        var38 = 1886994859 ^ 2062005114 ^ Integer.parseInt("38682182");
        this.f135 = 201608873 ^ f134;
        var38 = m131(var38, 193315846);
        var38 = 1635326796 ^ var38;
        AntiVoid var11 = this;
        String var22 = "Mode";
        String var5 = "Watchdog";
        byte var6 = 1;
        String[] var32 = new String[var6];
        byte var7 = 0;
        String var8 = "Watchdog";
        var32[var7] = var8;
        ModeSetting var16 = new ModeSetting(var22, var5, var32);
        var11.f128 = var16;
        var38 = 1952820714 ^ var38;
        AntiVoid var12 = this;
        String var23 = "Fall Distance";
        double var26 = 3.0;
        double var33 = 20.0;
        double var35 = 1.0;
        double var9 = 0.5;
        NumberSetting var17 = new NumberSetting(var23, var26, var33, var35, var9);
        var12.f129 = var17;
        var38 = 939357267 ^ var38;
        AntiVoid var13 = this;
        TimerUtil var18 = new TimerUtil();
        var13.f130 = var18;
        var38 = 1059837468 ^ var38;
        AntiVoid var14 = this;
        ArrayList var19 = new ArrayList();
        var14.f133 = var19;
        var38 = 1956800805 ^ var38;
        AntiVoid var15 = this;
        byte var20 = 2;
        Setting[] var21 = new Setting[var20];
        byte var24 = 0;
        AntiVoid var28 = this;
        ModeSetting var29 = var28.f128;
        var21[var24] = var29;
        byte var25 = 1;
        AntiVoid var30 = this;
        NumberSetting var31 = var30.f129;
        var21[var25] = var31;
        var15.addSettings(var21);
        var38 = 406012305 ^ var38;
    }


    public void onPacketSendEvent(SendPacketEvent par0) {
        int var79;
        label466: {
            label426: {
                label425: {
                    label424: {
                        label423: {
                            label422: {
                                label421: {
                                    label420: {
                                        var79 = 746798152 ^ 354416181 ^ 980951766;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 522667352) {
                                            var79 = 1581778965 ^ var79;
                                            AntiVoid var2 = this;
                                            ModeSetting var8 = var2.f128;
                                            String var3 = htlosjtqyq(m130(), m129(), var79);
                                            byte var9 = (byte)((var8.is(var3)) ? 1 : 0);
                                            if (var9 == (1571610814 ^ var79)) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var79)) {
                                                        case 92188380:
                                                            var79 = 2044996273 ^ var79;
                                                            return;
                                                        case 474517072:
                                                            return;
                                                        case 1197428863:
                                                            break;
                                                        case 1218773323:
                                                        default:
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        != 1847697009
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                    != (1161592803 ^ var79)
                                                            );

                                                            int var124 = 2104476376 ^ var79;
                                                            throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -312015374) {
                                                break label420;
                                            }

                                            var79 = 87815232 ^ var79;
                                            Client var10 = Client.INSTANCE;
                                            ModuleManager var11 = var10.getModuleCollection();
                                            Class<Speed> var55 = Speed.class;
                                            Module var12 = var11.getModule(var55);
                                            Speed var13 = (Speed)var12;
                                            byte var14 = (byte)((var13.isEnabled()) ? 1 : 0);
                                            if (var14 != (1486296318 ^ var79)) {
                                                var79 = m131(var79, 2095046385);
                                                return;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -994531342) {
                                                break label421;
                                            }

                                            var79 = 1622368211 ^ var79;
                                            SendPacketEvent var15 = par0;
                                            Packet var16 = var15.getPacket();
                                            byte var17 = (byte)((var16 instanceof C03PacketPlayer) ? 1 : 0);
                                            if (var17 == (941902637 ^ var79)) {
                                                var79 = 476872994 ^ var79;
                                                return;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1054713495) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1054713495) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != (1862099699 ^ var79)
                                                );

                                                int var118 = 1530150616 ^ var79;
                                                throw new RuntimeException("double");
                                            }

                                            var79 = 644200171 ^ var79;
                                            AntiVoid var18 = this;
                                            byte var19 = (byte)((var18.m128()) ? 1 : 0);
                                            if (var19 == (507641286 ^ var79)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -233837008) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -233837008) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                            != (1938431587 ^ var79)
                                                    );

                                                    int var117 = 844727671 ^ var79;
                                                    throw new IOException("double");
                                                }

                                                var79 = 609425147 ^ var79;
                                                Minecraft var28 = mc;
                                                EntityPlayerSP var29 = var28.thePlayer;
                                                float var30 = var29.fallDistance;
                                                double var31 = var30;
                                                AntiVoid var4 = this;
                                                NumberSetting var66 = var4.f129;
                                                Double var67 = var66.getValue();
                                                double var68 = var67;
                                                double var125;
                                                int var33 = (var125 = var31 - var68) == 0.0
                                                    ? 0
                                                    : (var125 < 0.0 ? -1 : 1);
                                                if (var33 < (974318397 ^ var79)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -795387415) {
                                                        var79 = 328176335 ^ var79;
                                                        SendPacketEvent var34 = par0;
                                                        var34.cancel();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 1290522513) {
                                                            break label424;
                                                        }

                                                        var79 = 662040513 ^ var79;
                                                        AntiVoid var35 = this;
                                                        List var36 = var35.f133;
                                                        SendPacketEvent var61 = par0;
                                                        Packet var62 = var61.getPacket();
                                                        boolean var37 = var36.add(var62);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 2000990616) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        != 2000990616
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                    != (579623046 ^ var79)
                                                            );

                                                            int var112 = 1765469382 ^ var79;
                                                            throw new IOException("double");
                                                        }

                                                        label367:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var79)) {
                                                                case 216182250:
                                                                    var79 ^= 590128637;
                                                                case 642237616:
                                                                    break label367;
                                                                case 1113453252:
                                                                default:
                                                                    break label426;
                                                                case 1167995324:
                                                            }
                                                        }

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var79) != 145492379) {
                                                                throw null;
                                                            }

                                                            throw new RuntimeException();
                                                        } catch (RuntimeException var73) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var79)) {
                                                                case 141049753:
                                                                    var79 = m131(var79, 1200364911);
                                                                    break;
                                                                case 1847697009:
                                                                    var79 = 1262823762 ^ var79;
                                                                    break;
                                                                default:
                                                                    throw new IllegalAccessException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 872994019) {
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var79)) {
                                                                    case 110773519:
                                                                        var79 = 1120522387 ^ var79;
                                                                        return;
                                                                    case 167707026:
                                                                    default:
                                                                        break label466;
                                                                    case 1131936997:
                                                                        return;
                                                                    case 1302911441:
                                                                }
                                                            }
                                                        }
                                                        break label423;
                                                    }
                                                    break label421;
                                                }

                                                var79 = m131(var79, 158445478);
                                                AntiVoid var38 = this;
                                                List var39 = var38.f133;
                                                byte var40 = (byte)((var39.isEmpty()) ? 1 : 0);
                                                if (var40 != (862143643 ^ var79)) {
                                                    var79 = m131(var79, 388730516);
                                                    return;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1692785447) {
                                                    break label425;
                                                }

                                                var79 = 174129144 ^ var79;
                                                AntiVoid var41 = this;
                                                List var42 = var41.f133;
                                                Iterator var43 = var42.iterator();
                                                Iterator var5 = var43;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -937567463) {
                                                    break label422;
                                                }

                                                var79 = 371748936 ^ var79;

                                                while (true) {
                                                    Iterator var44 = var5;
                                                    byte var45 = (byte)((var44.hasNext()) ? 1 : 0);
                                                    if (var45 == (791399211 ^ var79)) {
                                                        var79 = 67230992 ^ var79;
                                                        AntiVoid var53 = this;
                                                        List var54 = var53.f133;
                                                        var54.clear();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 1498460633) {
                                                            var79 = m131(var79, 682060367);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var79)
                                                                    != 55879457) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var72) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var79)) {
                                                                    case -1439934582:
                                                                        var79 = 1563517425 ^ var79;
                                                                        break;
                                                                    case 476832672:
                                                                        var79 = m131(var79, 200906612);
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                    != 1135040512) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                                != 1135040512
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                            != (1700621315 ^ var79)
                                                                    );

                                                                    int var102 = 352405913 ^ var79;
                                                                    throw new IOException("double");
                                                                }

                                                                var79 = m131(var79, 742138127);
                                                                return;
                                                            }
                                                        }
                                                        break label423;
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 2036226393) {
                                                        break label425;
                                                    }

                                                    var79 = 1990001947 ^ var79;
                                                    Iterator var46 = var5;
                                                    Object var47 = var46.next();
                                                    Packet var48 = (Packet)var47;
                                                    Packet var6 = var48;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -843681406) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -843681406
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                != (985316842 ^ var79)
                                                        );

                                                        int var101 = 1861865624 ^ var79;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var79 = 1051748704 ^ var79;
                                                    Packet var49 = var6;
                                                    C03PacketPlayer var50 = (C03PacketPlayer)var49;
                                                    C03PacketPlayer var7 = var50;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 943012483) {
                                                        break label426;
                                                    }

                                                    var79 = 1798536926 ^ var79;
                                                    C03PacketPlayer var51 = var7;
                                                    AntiVoid var63 = this;
                                                    double var64 = var63.f132;
                                                    var51.setY(var64);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 1638845552) {
                                                        break label466;
                                                    }

                                                    var79 = 1671656371 ^ var79;
                                                    Packet var52 = var6;
                                                    PacketUtils.sendPacketNoEvent(var52);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 2092257771) {
                                                        var79 ^= 1539269110;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -1588699559) {
                                                            var79 = 1688642312 ^ var79;

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var79)
                                                                    != 202738294) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var74) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var79)) {
                                                                    case -2072295910:
                                                                        var79 = 242953138 ^ var79;
                                                                        break;
                                                                    case -158214045:
                                                                        var79 = m131(var79, 539392125);
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                    != -140371062) {
                                                                    break label420;
                                                                }

                                                                var79 = 1910474842 ^ var79;
                                                                continue;
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 2092257771) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                            == (309739098 ^ var79)) {
                                                            int var97 = 1456536204 ^ var79;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -1588699559
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                    == (2032455311 ^ var79)) {
                                                                var97 = 407969693 ^ var79;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        == 476832672
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        == (320275104 ^ var79)) {
                                                                    var97 = 1786737698 ^ var79;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                            == 141049753
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                            == (588125420 ^ var79)) {
                                                                        var97 = 1853153312 ^ var79;
                                                                        throw new RuntimeException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            var79 = 1448533098 ^ var79;
                                            AntiVoid var20 = this;
                                            Minecraft var56 = mc;
                                            EntityPlayerSP var57 = var56.thePlayer;
                                            double var58 = var57.posY;
                                            var20.f132 = var58;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 1085869410) {
                                                break label422;
                                            }

                                            var79 ^= 177190512;
                                            AntiVoid var21 = this;
                                            List var22 = var21.f133;
                                            byte var23 = (byte)((var22.isEmpty()) ? 1 : 0);
                                            if (var23 != (1117296604 ^ var79)) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var79)) {
                                                        case 17294498:
                                                            var79 = 1724931539 ^ var79;
                                                            return;
                                                        case 406171366:
                                                            return;
                                                        case 1443694544:
                                                            break;
                                                        case 1499761754:
                                                        default:
                                                            break label422;
                                                    }
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 348438242) {
                                                break label423;
                                            }

                                            var79 = 1138122341 ^ var79;
                                            AntiVoid var24 = this;
                                            List var25 = var24.f133;
                                            Consumer var60 = PacketUtils::sendPacketNoEvent;
                                            var25.forEach(var60);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 175525320) {
                                                var79 = 1756163003 ^ var79;
                                                AntiVoid var26 = this;
                                                List var27 = var26.f133;
                                                var27.clear();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 1326518291) {
                                                    var79 = 1303046157 ^ var79;
                                                    return;
                                                }
                                                break label424;
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 175525320) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (409910726 ^ var79)) {
                                                int var10000 = 1511743640 ^ var79;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 522667352
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (1414770711 ^ var79)
                                                    )
                                                 {
                                                    var10000 = 922123156 ^ var79;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -140371062) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (1325910348 ^ var79)) {
                                            int var122 = 209162909 ^ var79;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -312015374
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (1521218827 ^ var79)) {
                                                var122 = 1121117865 ^ var79;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -158214045) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (117611072 ^ var79)) {
                                        int var119 = 565094674 ^ var79;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -994531342
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (382989791 ^ var79)) {
                                            var119 = 1938612116 ^ var79;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -795387415
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (340755327 ^ var79)) {
                                                var119 = 1397766912 ^ var79;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 1085869410) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (184848250 ^ var79)) {
                                    int var103 = 1347874310 ^ var79;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -937567463
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (494787766 ^ var79)) {
                                        var103 = 2088332827 ^ var79;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 348438242) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (901636998 ^ var79)) {
                                int var108 = 1177669279 ^ var79;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 872994019
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (2026105081 ^ var79)) {
                                    var108 = 2072633314 ^ var79;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 1498460633
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (119889753 ^ var79)) {
                                        var108 = 1574482205 ^ var79;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1439934582) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (1167616189 ^ var79)) {
                            int var113 = 329044033 ^ var79;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -2072295910
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (841768616 ^ var79)) {
                                var113 = 469544747 ^ var79;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 1290522513
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (1198901630 ^ var79)) {
                                    var113 = 1753073469 ^ var79;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 1326518291
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (2090348362 ^ var79)) {
                                        var113 = 864720191 ^ var79;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1692785447) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (1393365503 ^ var79)) {
                        int var105 = 515410656 ^ var79;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 2036226393
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (1945305661 ^ var79)) {
                            var105 = 1559432075 ^ var79;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 943012483) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != (1009782547 ^ var79));

            int var107 = 423128597 ^ var79;
            throw new IOException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 1638845552) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != (288943239 ^ var79));

        int var111 = 1865766333 ^ var79;
        throw new RuntimeException("double");
    }

    private boolean m128() {
        int var42 = 141036889 ^ 1275779839 ^ 980951766;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -254301309) {
            var42 = 1567934626 ^ var42;
            Minecraft var1 = mc;
            EntityPlayerSP var10 = var1.thePlayer;
            double var11 = var10.posY;
            double var3 = 0.0;
            double var62;
            int var13 = (var62 = var11 - var3) == 0.0 ? 0 : (var62 < 0.0 ? -1 : 1);
            if (var13 < (594427346 ^ var42)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 460451473) {
                    var42 = 42203931 ^ var42;
                    return (((byte)(569231049 ^ var42)) != 0);
                }
            } else {
                label180: {
                    var42 ^= 265304124;
                    byte var14 = (byte)(750650862 ^ var42);
                    int var8 = var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1710239601) {
                        var42 ^= 55501357;

                        label160:
                        while (true) {
                            int var15 = var8;
                            Minecraft var2 = mc;
                            EntityPlayerSP var27 = var2.thePlayer;
                            double var28 = var27.posY;
                            int var30 = (int)var28;
                            byte var36 = (byte)(804317121 ^ var42);
                            int var31 = var30 + var36;
                            if (var15 >= var31) {
                                var42 = m131(var42, 383551765);
                                return (((byte)(959213270 ^ var42)) != 0);
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 2139569689) {
                                break;
                            }

                            var42 = 402946411 ^ var42;
                            Minecraft var17 = mc;
                            EntityPlayerSP var18 = var17.thePlayer;
                            AxisAlignedBB var19 = var18.getEntityBoundingBox();
                            double var32 = 0.0;
                            int var5 = var8;
                            int var38 = -var5;
                            double var39 = var38;
                            double var6 = 0.0;
                            AxisAlignedBB var20 = var19.offset(var32, var39, var6);
                            AxisAlignedBB var9 = var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1079708351) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1605097207) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (857865120 ^ var42)) {
                                        int var55 = 517405539 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1698016271
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1574685379 ^ var42)) {
                                            var55 = 1832459276 ^ var42;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1079708351
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (979489196 ^ var42)) {
                                                var55 = 1205603097 ^ var42;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }

                            var42 = 864363352 ^ var42;
                            Minecraft var21 = mc;
                            WorldClient var22 = var21.theWorld;
                            Minecraft var34 = mc;
                            EntityPlayerSP var35 = var34.thePlayer;
                            AxisAlignedBB var37 = var9;
                            List var23 = var22.getCollidingBoundingBoxes(var35, var37);
                            byte var24 = (byte)((var23.isEmpty()) ? 1 : 0);
                            if (var24 == (74563056 ^ var42)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 596504448) {
                                    var42 = 925431694 ^ var42;
                                    return (((byte)(861489791 ^ var42)) != 0);
                                }
                                break label180;
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                    case 69903968:
                                        var42 ^= 1751374295;
                                    case 1554706456:
                                        var8 += 1813144613 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1620255035) {
                                            var42 = 480872113 ^ var42;

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 174880697) {
                                                    throw null;
                                                }

                                                throw new IOException();
                                            } catch (IOException var43) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                                    case -2048977741:
                                                        var42 = 1179600745 ^ var42;
                                                        break;
                                                    case -1605097207:
                                                        var42 = m131(var42, 50208990);
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1213911047) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -916228431) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                            == (1888819801 ^ var42)) {
                                                            int var52 = 188707608 ^ var42;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 258881097
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                    == (609023133 ^ var42)) {
                                                                var52 = 1203061306 ^ var42;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                        == -1213911047
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                        == (1500648613 ^ var42)) {
                                                                    var52 = 1725964166 ^ var42;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                        case 175781738:
                                                            var42 ^= 419709500;
                                                            continue label160;
                                                        case 623919854:
                                                        default:
                                                            break label180;
                                                        case 847934967:
                                                            break;
                                                        case 1235235238:
                                                            continue label160;
                                                    }
                                                }
                                            }
                                        }
                                    case 69668970:
                                    default:
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1620255035) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1854261384 ^ var42)) {
                                                int var50 = 2064036543 ^ var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -2048977741
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1154114651 ^ var42)
                                                    )
                                                 {
                                                    var50 = 2102242972 ^ var42;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    case 551249467:
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 2139569689) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (132051274 ^ var42)) {
                            int var58 = 1180268449 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1710239601
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1856916485 ^ var42)) {
                                var58 = 374305271 ^ var42;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 460451473) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (97871006 ^ var42)) {
                    int var60 = 557823057 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 596504448
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (624572331 ^ var42)) {
                        var60 = 704499504 ^ var42;
                        throw new IOException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -254301309) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (907811013 ^ var42));

            int var10000 = 504404740 ^ var42;
            throw new RuntimeException("double");
        }
    }

    static {
        f136[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f136[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f136[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f136[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f136[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f136[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f136[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f136[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f136[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f136[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f136[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f136[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f136[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(-4332502037281285335L).nextInt();
        f134 = -250609061 ^ var3;
    }

    public static String htlosjtqyq(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m129() {
        return new byte[]{
            65,
            122,
            95,
            123,
            127,
            46,
            69,
            69,
            53,
            18,
            64,
            78,
            19,
            18,
            123,
            57,
            18,
            8,
            108,
            127,
            81,
            100,
            8,
            74,
            14,
            35,
            122,
            33,
            21,
            103,
            117,
            90,
            85,
            104,
            27,
            125,
            52,
            56,
            19,
            16,
            120,
            63,
            77,
            4,
            6,
            33,
            115,
            29,
            60,
            1,
            64,
            45,
            4,
            114,
            123,
            118,
            127,
            45,
            37,
            5,
            19,
            81,
            91,
            57,
            21,
            40,
            31,
            59,
            93,
            122,
            6
        };
    }

    private static byte[] m130() {
        return new byte[]{-114, -80, 104, 29, 73, 126, 117, 9, 4, 69, 113, 19, 36, 71, 77, 103, 34, 87};
    }

    private static int m131(int par0, int par1) {
        return par0 ^ par1;
    }
}
