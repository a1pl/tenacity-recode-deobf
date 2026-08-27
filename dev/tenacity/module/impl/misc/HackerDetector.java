package dev.tenacity.module.impl.misc;


import dev.tenacity.utils.client.addons.hackerdetector.Detection;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.ui.notifications.NotificationType;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.hackerdetector.DetectionManager;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumChatFormatting;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class HackerDetector extends Module {
    private DetectionManager f1072;
    private TimerUtil f1073;
    private MultipleBoolSetting f1074;
    private static int f1075;
    private transient int f1076;
    private static String[] f1077 = new String[19];

    public HackerDetector() {
        super("HackerDetector", Category.MISC, "Detects people using cheats inside your game");
        int var34 = 1017065405 ^ 1783570445;
        
        String var2 = "HackerDetector";
        Category var3 = Category.MISC;
        String var4 = "Detects people using cheats inside your game";
        
        var34 = m947(var34, 474249354);
        var34 = 842922502 ^ 1879725020 ^ Integer.parseInt("144957152");
        this.f1076 = 1214901774 ^ f1075;
        var34 = m947(var34, 442283227);
        var34 = 436523234 ^ var34;
        HackerDetector var10 = this;
        DetectionManager var14 = new DetectionManager();
        var10.f1072 = var14;
        var34 = 228938261 ^ var34;
        HackerDetector var11 = this;
        TimerUtil var15 = new TimerUtil();
        var11.f1073 = var15;
        var34 = 234850253 ^ var34;
        HackerDetector var12 = this;
        String var19 = "Detections";
        byte var5 = 3;
        BooleanSetting[] var21 = new BooleanSetting[var5];
        byte var6 = 0;
        String var8 = "Flight A";
        boolean var9 = true;
        BooleanSetting var7 = new BooleanSetting(var8, var9);
        var21[var6] = var7;
        byte var24 = 1;
        String var28 = "Flight B";
        boolean var30 = true;
        BooleanSetting var26 = new BooleanSetting(var28, var30);
        var21[var24] = var26;
        byte var25 = 2;
        String var29 = "Reach A";
        boolean var31 = true;
        BooleanSetting var27 = new BooleanSetting(var29, var31);
        var21[var25] = var27;
        MultipleBoolSetting var16 = new MultipleBoolSetting(var19, var21);
        var12.f1074 = var16;
        var34 = 1730533865 ^ var34;
        HackerDetector var13 = this;
        byte var17 = 1;
        Setting[] var18 = new Setting[var17];
        byte var20 = 0;
        HackerDetector var22 = this;
        MultipleBoolSetting var23 = var22.f1074;
        var18[var20] = var23;
        var13.addSettings(var18);
        var34 = 942254163 ^ var34;
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        int var81 = 774112431 ^ 842882496 ^ 2053885110;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == 865382091) {
            var81 = 467922090 ^ var81;
            Minecraft var2 = mc;
            WorldClient var12 = var2.theWorld;
            if (var12 == null) {
                var81 = m947(var81, 847895885);
            } else {
                label493: {
                    label419: {
                        label494: {
                            label486: {
                                label415: {
                                    label414: {
                                        label450: {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == -326382693) {
                                                var81 ^= 1393438750;
                                                Minecraft var13 = mc;
                                                EntityPlayerSP var14 = var13.thePlayer;
                                                if (var14 == null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == 1962560361) {
                                                        var81 = 1636298067 ^ var81;
                                                        return;
                                                    }
                                                } else {
                                                    label410:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var81)) {
                                                            case 166057307:
                                                            default:
                                                                break label450;
                                                            case 173322460:
                                                                var81 ^= 1287170236;
                                                            case 1242649201:
                                                                break label410;
                                                            case 1448254798:
                                                        }
                                                    }

                                                    Minecraft var15 = mc;
                                                    WorldClient var16 = var15.theWorld;
                                                    List var17 = var16.getLoadedEntityList();
                                                    Iterator var18 = var17.iterator();
                                                    Iterator var7 = var18;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != 289345163) {
                                                        break label414;
                                                    }

                                                    var81 = 537060465 ^ var81;

                                                    label403:
                                                    while (true) {
                                                        Iterator var19 = var7;
                                                        byte var20 = (byte)((var19.hasNext()) ? 1 : 0);
                                                        if (var20 == (1109722528 ^ var81)) {
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var81)) {
                                                                    case 2619587:
                                                                        var81 = 1736387665 ^ var81;
                                                                        return;
                                                                    case 82492445:
                                                                    default:
                                                                        break label415;
                                                                    case 894221339:
                                                                        return;
                                                                    case 1203021436:
                                                                }
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != 287845634) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                        != 287845634
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                    != (2009836625 ^ var81)
                                                            );

                                                            int var109 = 2127461716 ^ var81;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var81 = 1591671823 ^ var81;
                                                        Iterator var21 = var7;
                                                        Object var22 = var21.next();
                                                        Entity var23 = (Entity)var22;
                                                        Entity var8 = var23;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != -404763272) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                        != -404763272
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                    != (277886522 ^ var81)
                                                            );

                                                            int var108 = 863267274 ^ var81;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var81 = 1868945439 ^ var81;
                                                        Entity var24 = var8;
                                                        byte var25 = (byte)((var24 instanceof EntityPlayer) ? 1 : 0);
                                                        if (var25 == (1939743152 ^ var81)) {
                                                            label380:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var81)) {
                                                                    case 135899:
                                                                        var81 ^= 1528825901;
                                                                        break label380;
                                                                    case 346245404:
                                                                    default:
                                                                        break label486;
                                                                    case 819368523:
                                                                        break label380;
                                                                    case 1573297622:
                                                                }
                                                            }
                                                        } else {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != -1661923965
                                                                )
                                                             {
                                                                break label494;
                                                            }

                                                            var81 ^= 405101070;
                                                            Entity var26 = var8;
                                                            EntityPlayer var27 = (EntityPlayer)var26;
                                                            EntityPlayer var9 = var27;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != 1574690291) {
                                                                break label494;
                                                            }

                                                            var81 ^= 888652066;
                                                            EntityPlayer var28 = var9;
                                                            Minecraft var3 = mc;
                                                            EntityPlayerSP var50 = var3.thePlayer;
                                                            if (var28 == var50) {
                                                                var81 ^= 2012386049;
                                                            } else {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                    != -93989662) {
                                                                    break label419;
                                                                }

                                                                var81 = 1557224809 ^ var81;
                                                                HackerDetector var29 = this;
                                                                DetectionManager var30 = var29.f1072;
                                                                ArrayList var31 = var30.getDetections();
                                                                Iterator var32 = var31.iterator();
                                                                Iterator var10 = var32;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                    != 485441448) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                                != 485441448
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                            != (921369162 ^ var81)
                                                                    );

                                                                    int var100 = 747567562 ^ var81;
                                                                    throw new IOException("double");
                                                                }

                                                                var81 = 1555898254 ^ var81;

                                                                label397:
                                                                while (true) {
                                                                    Iterator var33 = var10;
                                                                    byte var34 = (byte)((var33.hasNext()) ? 1 : 0);
                                                                    if (var34 == (1595996283 ^ var81)) {
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var81
                                                                            )) {
                                                                                case 55777931:
                                                                                default:
                                                                                    break label493;
                                                                                case 139443790:
                                                                                    var81 ^= 2006897126;
                                                                                    break label397;
                                                                                case 682019384:
                                                                                    break;
                                                                                case 1948461060:
                                                                                    break label397;
                                                                            }
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                        != -116931622) {
                                                                        break label450;
                                                                    }

                                                                    var81 ^= 739508223;
                                                                    Iterator var35 = var10;
                                                                    Object var36 = var35.next();
                                                                    Detection var37 = (Detection)var36;
                                                                    Detection var11 = var37;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                        != -1718076381) {
                                                                        break label493;
                                                                    }

                                                                    var81 ^= 32380586;
                                                                    HackerDetector var38 = this;
                                                                    MultipleBoolSetting var39 = var38.f1074;
                                                                    Detection var51 = var11;
                                                                    String var52 = var51.getName();
                                                                    BooleanSetting var40 = var39.getSetting(var52);
                                                                    byte var41 = (byte)((var40.isEnabled()) ? 1 : 0);
                                                                    if (var41 != (1927090478 ^ var81)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                            != -1763145357) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var81
                                                                                        )
                                                                                        != -1763145357
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                                    != (2142076262 ^ var81)
                                                                            );

                                                                            int var95 = 1859044161 ^ var81;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var81 ^= 501985454;
                                                                        Detection var42 = var11;
                                                                        EntityPlayer var53 = var9;
                                                                        byte var43 = (byte)((var42.runCheck(var53)) ? 1 : 0);
                                                                        if (var43 != (1865851264 ^ var81)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                                != 2041908227) {
                                                                                break label450;
                                                                            }

                                                                            var81 ^= 842049974;
                                                                            long var44 = System.currentTimeMillis();
                                                                            Detection var4 = var11;
                                                                            long var60 = var4.getLastViolated();
                                                                            long var5 = 500L;
                                                                            long var62 = var60 + var5;
                                                                            long var118;
                                                                            int var46 = (var118 = var44 - var62) == 0L
                                                                                ? 0
                                                                                : (var118 < 0L ? -1 : 1);
                                                                            if (var46 > (1560676406 ^ var81)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var81
                                                                                    )
                                                                                    != -399490638) {
                                                                                    break label486;
                                                                                }

                                                                                var81 ^= 1860876362;
                                                                                NotificationType var47 = NotificationType.WARNING;
                                                                                EntityPlayer var54 = var9;
                                                                                String var55 = var54.getName();
                                                                                StringBuilder var64 = new StringBuilder();
                                                                                String var72 = rrhpswshdd(
                                                                                    m945(), m944(), var81
                                                                                );
                                                                                StringBuilder var65 = var64.append(
                                                                                    var72
                                                                                );
                                                                                Detection var73 = var11;
                                                                                String var74 = var73.getName();
                                                                                StringBuilder var66 = var65.append(
                                                                                    var74
                                                                                );
                                                                                String var75 = rrhpswshdd(
                                                                                    m946(), m944(), var81
                                                                                );
                                                                                StringBuilder var67 = var66.append(
                                                                                    var75
                                                                                );
                                                                                EnumChatFormatting var76 = EnumChatFormatting.BOLD;
                                                                                StringBuilder var68 = var67.append(
                                                                                    var76
                                                                                );
                                                                                EntityPlayer var77 = var9;
                                                                                int var78 = var77.VL;
                                                                                StringBuilder var69 = var68.append(
                                                                                    var78
                                                                                );
                                                                                String var70 = var69.toString();
                                                                                NotificationManager.post(var47, var55, var70);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var81
                                                                                    )
                                                                                    != -1620737055) {
                                                                                    break label414;
                                                                                }

                                                                                var81 = 403735808 ^ var81;
                                                                                EntityPlayer var48 = var9;
                                                                                int var56 = var48.VL;
                                                                                byte var71 = (byte)(737949053 ^ var81);
                                                                                int var57 = var56 + var71;
                                                                                var48.VL = var57;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var81
                                                                                    )
                                                                                    != 1608625121) {
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var81
                                                                                                )
                                                                                                != 1608625121
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var81
                                                                                            )
                                                                                            != (2118994374 ^ var81)
                                                                                    );

                                                                                    int var94 = 663761446 ^ var81;
                                                                                    throw new IOException("double");
                                                                                }

                                                                                var81 = 102966595 ^ var81;
                                                                                Detection var49 = var11;
                                                                                long var58 = System.currentTimeMillis();
                                                                                var49.setLastViolated(var58);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var81
                                                                                    )
                                                                                    != 1861779961) {
                                                                                    break label403;
                                                                                }

                                                                                var81 ^= 99030967;
                                                                            } else {
                                                                                var81 ^= 1967001534;
                                                                            }
                                                                        } else {
                                                                            var81 ^= 1192142344;
                                                                        }
                                                                    } else {
                                                                        label322:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var81
                                                                            )) {
                                                                                case 244065172:
                                                                                    var81 ^= 1524962982;
                                                                                    break label322;
                                                                                case 539409605:
                                                                                default:
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var81
                                                                                                )
                                                                                                != -990566200
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var81
                                                                                            )
                                                                                            != (105176729 ^ var81)
                                                                                    );

                                                                                    int var96 = 1848781230 ^ var81;
                                                                                    throw new RuntimeException("double");
                                                                                case 1584939600:
                                                                                    break label322;
                                                                                case 2113587508:
                                                                            }
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                        != 1103117377) {
                                                                        break label494;
                                                                    }

                                                                    label309:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var81)) {
                                                                            case 233612975:
                                                                                var81 ^= 816226961;
                                                                                break label309;
                                                                            case 271442509:
                                                                                break;
                                                                            case 787776763:
                                                                                break label309;
                                                                            case 1666980208:
                                                                            default:
                                                                                break label419;
                                                                        }
                                                                    }

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var81)
                                                                            != 263407486) {
                                                                            throw null;
                                                                        }

                                                                        throw new IllegalAccessException();
                                                                    } catch (IllegalAccessException var83) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var81)) {
                                                                            case -990566200:
                                                                                var81 = 1283239904 ^ var81;
                                                                                break;
                                                                            case -218345894:
                                                                                var81 = 180192050 ^ var81;
                                                                                break;
                                                                            default:
                                                                                throw new IllegalAccessException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                            != -1492101174) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var81
                                                                                        )
                                                                                        != -1492101174
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                                    != (179152632 ^ var81)
                                                                            );

                                                                            int var97 = 194843956 ^ var81;
                                                                            throw new IOException("double");
                                                                        }

                                                                        var81 = 197325442 ^ var81;
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != 1173441769) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                        != 1173441769
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                    != (1283773016 ^ var81)
                                                            );

                                                            int var107 = 1393392095 ^ var81;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var81 = 1154135260 ^ var81;

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var81) != 35757273) {
                                                                throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                        } catch (IllegalAccessException var82) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var81)) {
                                                                case -739025216:
                                                                    var81 = 732828915 ^ var81;
                                                                    break;
                                                                case 1671752203:
                                                                    var81 = m947(var81, 1571086954);
                                                                    break;
                                                                default:
                                                                    throw new IOException("Error in hash");
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != -1903953575
                                                                )
                                                             {
                                                                break label415;
                                                            }

                                                            var81 = m947(var81, 1945467531);
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != 1962560361) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == (1875875653 ^ var81)) {
                                                    int var115 = 928909138 ^ var81;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == -326382693
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                            == (332997038 ^ var81)) {
                                                        var115 = 1029996222 ^ var81;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == 1861779961
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var81)
                                                                == (181917451 ^ var81)) {
                                                            var115 = 974922960 ^ var81;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != -116931622) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == (965403225 ^ var81)) {
                                                int var113 = 1779150602 ^ var81;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == 2041908227
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == (689314730 ^ var81)) {
                                                    var113 = 947963139 ^ var81;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != 289345163) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == (721528259 ^ var81)) {
                                            int var111 = 922840714 ^ var81;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == -1620737055
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == (1574651224 ^ var81)) {
                                                var111 = 1802342994 ^ var81;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != -1903953575) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != (531923957 ^ var81));

                                int var110 = 96613790 ^ var81;
                                throw new IOException("double");
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != -399490638) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != (1637180369 ^ var81));

                            int var106 = 1323238535 ^ var81;
                            throw new IllegalAccessException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != -739025216) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == (1833060940 ^ var81)) {
                                int var102 = 1504164681 ^ var81;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == 1574690291
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == (1562960203 ^ var81)) {
                                    var102 = 672405361 ^ var81;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == 1103117377
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == (1020342488 ^ var81)) {
                                        var102 = 852619987 ^ var81;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == -1661923965
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == (399669263 ^ var81)) {
                                            var102 = 1062847204 ^ var81;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != -93989662) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != (339577393 ^ var81));

                    int var101 = 517765256 ^ var81;
                    throw new IllegalAccessException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != -1718076381) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == (1051198050 ^ var81)) {
                        int var98 = 583138096 ^ var81;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == -218345894
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) == (2064766364 ^ var81)) {
                            var98 = 1058958945 ^ var81;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != 865382091) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var81) != (51599275 ^ var81));

            int var10000 = 1157393663 ^ var81;
            throw new IllegalAccessException("double");
        }
    }

    static {
        f1077[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1077[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f1077[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f1077[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f1077[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f1077[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f1077[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f1077[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f1077[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f1077[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f1077[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1077[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1077[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f1077[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f1077[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f1077[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f1077[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f1077[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f1077[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-5962190179941931664L).nextInt();
        f1075 = -1084091168 ^ var3;
    }

    public static String rrhpswshdd(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m944() {
        return new byte[]{
            89,
            28,
            79,
            63,
            71,
            46,
            42,
            35,
            18,
            113,
            123,
            29,
            49,
            51,
            63,
            53,
            33,
            122,
            9,
            80,
            68,
            123,
            30,
            36,
            2,
            44,
            113,
            97,
            28,
            93,
            30,
            56,
            100,
            47,
            67,
            66,
            118,
            119,
            10,
            45,
            102,
            22,
            41,
            54,
            45,
            43,
            19,
            91,
            36,
            83,
            70,
            79,
            67,
            86,
            38,
            12,
            126,
            93,
            13,
            10,
            85
        };
    }

    private static byte[] m945() {
        return new byte[]{
            -97,
            -44,
            126,
            102,
            115,
            118,
            28,
            105,
            32,
            105,
            76,
            74,
            0,
            107,
            6,
            98,
            24,
            47,
            49,
            0,
            117,
            47,
            42,
            121,
            52,
            53
        };
    }

    private static byte[] m946() {
        return new byte[]{-97, -44, 126, 46, 115, 107, 28, 58};
    }

    private static int m947(int par0, int par1) {
        return par1 ^ par0;
    }
}
