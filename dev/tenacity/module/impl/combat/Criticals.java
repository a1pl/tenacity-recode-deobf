package dev.tenacity.module.impl.combat;


import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.movement.Flight;
import dev.tenacity.module.impl.movement.Step;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.util.MovingObjectPosition;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class Criticals extends Module {
    private boolean f1494;
    private double f1495;
    private int f1496;
    private ModeSetting f1497;
    private ModeSetting f1498;
    private NumberSetting f1499;
    private TimerUtil f1500;
    private static int f1501;
    private transient int f1502;
    private static String[] f1503 = new String[18];

    public Criticals() {
        super("Criticals", Category.COMBAT, "Crit attacks");
        int var66 = 1545985876 ^ 1978597596;
        
        String var2 = "Criticals";
        Category var3 = Category.COMBAT;
        String var4 = "Crit attacks";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var66)) {
                case 16333021:
                    var66 = 1554873565 ^ var66;
                case 1875595476:
                    var66 = 231616105 ^ 330854851 ^ Integer.parseInt("1796340991");
                    this.f1502 = 1868588842 ^ f1501;
                    var66 = 140994616 ^ var66;
                    var66 = 541208827 ^ var66;
                    Criticals var11 = this;
                    String var33 = "Mode";
                    String var5 = "Watchdog";
                    byte var6 = 4;
                    String[] var48 = new String[var6];
                    byte var7 = 0;
                    String var8 = "Watchdog";
                    var48[var7] = var8;
                    byte var53 = 1;
                    String var58 = "Packet";
                    var48[var53] = var58;
                    byte var54 = 2;
                    String var59 = "Dev";
                    var48[var54] = var59;
                    byte var55 = 3;
                    String var60 = "Verus";
                    var48[var55] = var60;
                    ModeSetting var20 = new ModeSetting(var33, var5, var48);
                    var11.f1497 = var20;
                    var66 = 83922616 ^ var66;
                    Criticals var12 = this;
                    String var34 = "Watchdog Mode";
                    String var39 = "Packet";
                    byte var49 = 2;
                    String[] var50 = new String[var49];
                    byte var56 = 0;
                    String var61 = "Packet";
                    var50[var56] = var61;
                    byte var57 = 1;
                    String var62 = "Edit";
                    var50[var57] = var62;
                    ModeSetting var21 = new ModeSetting(var34, var39, var50);
                    var12.f1498 = var21;
                    var66 = 71572255 ^ var66;
                    Criticals var13 = this;
                    String var35 = "Delay";
                    double var40 = 1.0;
                    double var51 = 20.0;
                    double var63 = 0.0;
                    double var9 = 1.0;
                    NumberSetting var22 = new NumberSetting(var35, var40, var51, var63, var9);
                    var13.f1499 = var22;
                    var66 = 697572318 ^ var66;
                    Criticals var14 = this;
                    TimerUtil var23 = new TimerUtil();
                    var14.f1500 = var23;
                    var66 = 1731969756 ^ var66;
                    Criticals var15 = this;
                    NumberSetting var16 = var15.f1499;
                    Criticals var24 = this;
                    ModeSetting var25 = var24.f1497;
                    Criticals var30 = this;
                    Predicate var31 = par0 -> {
                        int var15x;
                        label159: {
                            label167: {
                                var15x = 1490705524 ^ 503889722 ^ 850567904;
                                label125:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == -1560146573) {
                                    var15x ^= 2004829968;
                                    ModeSetting var2x = par0;
                                    String var3x = cmjijwezyc(m1281(), m1279(), var15x);
                                    byte var4x = (byte)((var2x.is(var3x)) ? 1 : 0);
                                    label154:
                                    if (var4x == (52364990 ^ var15x)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) != 418919920) {
                                            break label159;
                                        }

                                        var15x ^= 1932402501;
                                        ModeSetting var5x = par0;
                                        String var11x = cmjijwezyc(m1282(), m1279(), var15x);
                                        byte var6x = (byte)((var5x.is(var11x)) ? 1 : 0);
                                        if (var6x != (1882266107 ^ var15x)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) != -2121740325) {
                                                break label159;
                                            }

                                            var15x ^= 1375897406;
                                            Criticals var7x = this;
                                            ModeSetting var8x = var7x.f1498;
                                            String var12x = cmjijwezyc(m1283(), m1279(), var15x);
                                            byte var9x = (byte)((var8x.is(var12x)) ? 1 : 0);
                                            if (var9x != (573808325 ^ var15x)) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15x)) {
                                                        case 38019502:
                                                            var15x ^= 1844280442;
                                                        case 742498552:
                                                            break label154;
                                                        case 1493861865:
                                                        default:
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x)
                                                                        != -621036309
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x)
                                                                    != (2112417634 ^ var15x)
                                                            );

                                                            int var22x = 1591616878 ^ var15x;
                                                            throw new RuntimeException("double");
                                                        case 1898625178:
                                                    }
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) != 295499305) {
                                                break label167;
                                            }

                                            var15x ^= 383398204;
                                        } else {
                                            label139:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15x)) {
                                                    case 157241959:
                                                        var15x ^= 1155053058;
                                                        break label139;
                                                    case 409384983:
                                                    default:
                                                        break label159;
                                                    case 615692467:
                                                        break;
                                                    case 1712059226:
                                                        break label139;
                                                }
                                            }
                                        }

                                        byte var29x = (byte)(887730168 ^ var15x);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) != -1488093239) {
                                            break label125;
                                        }

                                        var15x = m1290(var15x, 1117503319);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var15x) != 92108323) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var16x) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var15x)) {
                                                case -1282374285:
                                                    var15x = m1290(var15x, 690833098);
                                                    break;
                                                case -621036309:
                                                    var15x = 603988473 ^ var15x;
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) != -84233438) {
                                            break label159;
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15x)) {
                                                case 147384382:
                                                    var15x = 1471562983 ^ var15x;
                                                    return (var29x != 0);
                                                case 1663959750:
                                                default:
                                                    break label125;
                                                case 1936628566:
                                                    break;
                                                case 2122154446:
                                                    return (var29x != 0);
                                            }
                                        }
                                    } else {
                                        label145:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15x)) {
                                                case 49091917:
                                                    var15x ^= 1287775233;
                                                case 463612043:
                                                    break label145;
                                                case 1120345014:
                                                default:
                                                    break label167;
                                                case 1221173401:
                                            }
                                        }
                                    }

                                    byte var10 = (byte)(1340007103 ^ var15x);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == 2130122234) {
                                        var15x = 1194848316 ^ var15x;
                                        return (var10 != 0);
                                    }
                                    break label159;
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) != -1560146573) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == (1007268899 ^ var15x)) {
                                        int var23x = 1739336615 ^ var15x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == -1488093239
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == (524551240 ^ var15x)) {
                                            var23x = 12920156 ^ var15x;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) != 295499305) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == (104019273 ^ var15x)) {
                                    int var10000 = 1993084111 ^ var15x;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == 1195938840
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == (1611159738 ^ var15x)) {
                                        var10000 = 1355439179 ^ var15x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == -1282374285
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == (10469719 ^ var15x)) {
                                            var10000 = 453764985 ^ var15x;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) != 2130122234) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == (819692195 ^ var15x)) {
                                int var25x = 669736087 ^ var15x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == 418919920
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == (1859715039 ^ var15x)) {
                                    var25x = 1040446927 ^ var15x;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == -2121740325
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == (1541720663 ^ var15x)) {
                                        var25x = 1330100318 ^ var15x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == -84233438
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15x) == (234999380 ^ var15x)) {
                                            var25x = 750396741 ^ var15x;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            }
                        }
                    };
                    var16.addParent(var25, var31);
                    var66 = 1971737525 ^ var66;
                    Criticals var17 = this;
                    ModeSetting var18 = var17.f1498;
                    Criticals var26 = this;
                    ModeSetting var27 = var26.f1497;
                    Predicate var32 = par0 -> {
                        int var6x = 417654310 ^ 1036968985 ^ 1574094282;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -943308885) {
                            var6x = 1743847073 ^ var6x;
                            ModeSetting var1x = par0;
                            String var2x = cmjijwezyc(m1280(), m1279(), var6x);
                            return var1x.is(var2x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != -129906016) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1986717810 ^ var6x)) {
                                int var10000 = 53942585 ^ var6x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -943308885
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (748301041 ^ var6x)) {
                                    var10000 = 926250125 ^ var6x;
                                    throw new IOException();
                                }
                            }
                        }
                    };
                    var18.addParent(var27, var32);
                    var66 = 808969145 ^ var66;
                    Criticals var19 = this;
                    byte var28 = 3;
                    Setting[] var29 = new Setting[var28];
                    byte var36 = 0;
                    Criticals var42 = this;
                    ModeSetting var43 = var42.f1497;
                    var29[var36] = var43;
                    byte var37 = 1;
                    Criticals var44 = this;
                    ModeSetting var45 = var44.f1498;
                    var29[var37] = var45;
                    byte var38 = 2;
                    Criticals var46 = this;
                    NumberSetting var47 = var46.f1499;
                    var29[var38] = var47;
                    var19.addSettings(var29);
                    var66 = 171015701 ^ var66;
                    return;
                case 975522675:
                    break;
                case 1698646518:
                default:
                    throw new IllegalAccessException();
            }
        }
    }


    public void onPacketSendEvent(SendPacketEvent par0) {
        int var4 = 1083485976 ^ 500528643 ^ 850567904;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 2140921819) {
            var4 = 1276392406 ^ var4;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 523911529) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (376014182 ^ var4)) {
                    int var10000 = 2109512430 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 2140921819
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (303262039 ^ var4)) {
                        var10000 = 1423735278 ^ var4;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }


    public void onMotionEvent(Location par0) {
        int var309 = 1548712706 ^ 802346266 ^ 850567904;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == 158885826) {
            label1793: {
                label1794: {
                    label1617: {
                        label1765: {
                            label1766: {
                                label1614: {
                                    label1613: {
                                        label1612: {
                                            label1611: {
                                                label1610: {
                                                    label1609: {
                                                        label1767: {
                                                            label1795: {
                                                                label1605: {
                                                                    label1604: {
                                                                        label1603: {
                                                                            label1602: {
                                                                                label1601: {
                                                                                    label1600: {
                                                                                        label1599: {
                                                                                            label1598: {
                                                                                                label1597: {
                                                                                                    label1770: {
                                                                                                        label1796: {
                                                                                                            label1684: {
                                                                                                                var309 = 1876110854
                                                                                                                    ^ var309;
                                                                                                                Criticals var2 = this;
                                                                                                                Criticals var3 = this;
                                                                                                                ModeSetting var137 = var3.f1497;
                                                                                                                String var138 = var137.getMode();
                                                                                                                var2.setSuffix(
                                                                                                                    var138
                                                                                                                );
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var309
                                                                                                                    )
                                                                                                                    == 2011240433
                                                                                                                    )
                                                                                                                 {
                                                                                                                    byte var17;
                                                                                                                    var309 ^= 1201635685;
                                                                                                                    Criticals var23 = this;
                                                                                                                    ModeSetting var24 = var23.f1497;
                                                                                                                    String var25 = var24.getMode();
                                                                                                                    String var16 = var25;
                                                                                                                    byte var26 = (byte)(
                                                                                                                        -1768137628
                                                                                                                            ^ var309
                                                                                                                    );
                                                                                                                    var17 = var26;
                                                                                                                    String var27 = var16;
                                                                                                                    int var28 = var27.hashCode();
                                                                                                                    int var311 = var28
                                                                                                                        ^ var309;
                                                                                                                    label1590:
                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                        var311
                                                                                                                    )) {
                                                                                                                        case 6187992:
                                                                                                                            var309 ^= 1668524154;
                                                                                                                            String var134 = var16;
                                                                                                                            String var195 = cmjijwezyc(
                                                                                                                                m1288(),
                                                                                                                                m1279(),
                                                                                                                                var309
                                                                                                                            );
                                                                                                                            byte var135 = (byte)((var134.equals(
                                                                                                                                var195
                                                                                                                            )) ? 1 : 0);


                                                                                                                            if (var135
                                                                                                                                != (
                                                                                                                                    168823777
                                                                                                                                        ^ var309
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 1350590216
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1793;
                                                                                                                                }

                                                                                                                                var309 = 624155319
                                                                                                                                    ^ var309;
                                                                                                                                byte var136 = (byte)(
                                                                                                                                    790876503
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                var17 = var136;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 2032044721
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    do {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != 2032044721
                                                                                                                                        ) {
                                                                                                                                        }
                                                                                                                                    } while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != (
                                                                                                                                                1120622210
                                                                                                                                                    ^ var309
                                                                                                                                            )
                                                                                                                                    );

                                                                                                                                    int var393 = 595822019
                                                                                                                                        ^ var309;
                                                                                                                                    throw new RuntimeException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }

                                                                                                                                label1549:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case 190139061:
                                                                                                                                            var309 ^= 1518091777;
                                                                                                                                        case 1167650162:
                                                                                                                                            break label1549;
                                                                                                                                        case 1928133651:
                                                                                                                                            break;
                                                                                                                                        case 2072230664:
                                                                                                                                        default:
                                                                                                                                            while (true) {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        != 1260199131
                                                                                                                                                ) {
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1744934619
                                                                                                                                                            ^ var309
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    int var390 = 1634586573
                                                                                                                                                        ^ var309;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            == 160883712
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                461789953
                                                                                                                                                                    ^ var309
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var390 = 630409396
                                                                                                                                                            ^ var309;
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != 57256679
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new RuntimeException();
                                                                                                                                } catch (RuntimeException var320) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case -1426097477:
                                                                                                                                            var309 = 1362106793
                                                                                                                                                ^ var309;
                                                                                                                                            break;
                                                                                                                                        case 1204764659:
                                                                                                                                            var309 = 1284903168
                                                                                                                                                ^ var309;
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new IOException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != 595572721
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != 595572721
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    2089665908
                                                                                                                                                        ^ var309
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var392 = 1904491382
                                                                                                                                            ^ var309;
                                                                                                                                        throw new RuntimeException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var309 = 128450845
                                                                                                                                        ^ var309;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                var309 = m1290(
                                                                                                                                    var309,
                                                                                                                                    702020610
                                                                                                                                );
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 70762188:
                                                                                                                            var309 ^= 1345228451;
                                                                                                                            String var29 = var16;
                                                                                                                            String var139 = cmjijwezyc(
                                                                                                                                m1287(),
                                                                                                                                m1279(),
                                                                                                                                var309
                                                                                                                            );
                                                                                                                            byte var30 = (byte)((var29.equals(
                                                                                                                                var139
                                                                                                                            )) ? 1 : 0);


                                                                                                                            if (var30
                                                                                                                                != (
                                                                                                                                    961359160
                                                                                                                                        ^ var309
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != -899061311
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1598;
                                                                                                                                }

                                                                                                                                var309 = 75610853
                                                                                                                                    ^ var309;
                                                                                                                                byte var31 = (byte)(
                                                                                                                                    1036818398
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                var17 = var31;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != -295387415
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    do {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != -295387415
                                                                                                                                        ) {
                                                                                                                                        }
                                                                                                                                    } while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != (
                                                                                                                                                559430116
                                                                                                                                                    ^ var309
                                                                                                                                            )
                                                                                                                                    );

                                                                                                                                    int var389 = 459766023
                                                                                                                                        ^ var309;
                                                                                                                                    throw new IOException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }

                                                                                                                                var309 = 504062014
                                                                                                                                    ^ var309;
                                                                                                                            } else {
                                                                                                                                var309 = m1290(
                                                                                                                                    var309,
                                                                                                                                    445307611
                                                                                                                                );
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 94553259:
                                                                                                                            var309 = m1290(
                                                                                                                                var309,
                                                                                                                                1183340877
                                                                                                                            );
                                                                                                                            String var128 = var16;
                                                                                                                            String var193 = cmjijwezyc(
                                                                                                                                m1285(),
                                                                                                                                m1279(),
                                                                                                                                var309
                                                                                                                            );
                                                                                                                            byte var129 = (byte)((var128.equals(
                                                                                                                                var193
                                                                                                                            )) ? 1 : 0);


                                                                                                                            if (var129
                                                                                                                                != (
                                                                                                                                    803994326
                                                                                                                                        ^ var309
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 2136987313
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1612;
                                                                                                                                }

                                                                                                                                var309 = 1100345925
                                                                                                                                    ^ var309;
                                                                                                                                byte var130 = (byte)(
                                                                                                                                    1853753491
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                var17 = var130;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 1945126043
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    while (true) {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != 1463237761
                                                                                                                                        ) {
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                21730105
                                                                                                                                                    ^ var309
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            int var387 = 1579543054
                                                                                                                                                ^ var309;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    == 1945126043
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1048158860
                                                                                                                                                            ^ var309
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var387 = 1217540659
                                                                                                                                                    ^ var309;
                                                                                                                                                throw new RuntimeException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                label1558:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case 101998306:
                                                                                                                                            var309 ^= 498121700;
                                                                                                                                            break label1558;
                                                                                                                                        case 632667691:
                                                                                                                                        default:
                                                                                                                                            break label1794;
                                                                                                                                        case 1873552007:
                                                                                                                                            break label1558;
                                                                                                                                        case 1960459403:
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != 6293624
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new IOException();
                                                                                                                                } catch (IOException var319) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case -1636459589:
                                                                                                                                            var309 = 1903221036
                                                                                                                                                ^ var309;
                                                                                                                                            break;
                                                                                                                                        case 1708347568:
                                                                                                                                            var309 = 235143245
                                                                                                                                                ^ var309;
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != 368267992
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != 368267992
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    1039673735
                                                                                                                                                        ^ var309
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var386 = 1338567546
                                                                                                                                            ^ var309;
                                                                                                                                        throw new RuntimeException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var309 = 561618360
                                                                                                                                        ^ var309;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                var309 = m1290(
                                                                                                                                    var309,
                                                                                                                                    204213557
                                                                                                                                );
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 204427063:
                                                                                                                            var309 = m1290(
                                                                                                                                var309,
                                                                                                                                1172580756
                                                                                                                            );
                                                                                                                            String var131 = var16;
                                                                                                                            String var194 = cmjijwezyc(
                                                                                                                                m1289(),
                                                                                                                                m1279(),
                                                                                                                                var309
                                                                                                                            );
                                                                                                                            byte var132 = (byte)((var131.equals(
                                                                                                                                var194
                                                                                                                            )) ? 1 : 0);


                                                                                                                            if (var132
                                                                                                                                != (
                                                                                                                                    747080207
                                                                                                                                        ^ var309
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 1681674361
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    do {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != 1681674361
                                                                                                                                        ) {
                                                                                                                                        }
                                                                                                                                    } while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != (
                                                                                                                                                486389142
                                                                                                                                                    ^ var309
                                                                                                                                            )
                                                                                                                                    );

                                                                                                                                    int var385 = 651619799
                                                                                                                                        ^ var309;
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }

                                                                                                                                var309 = 1853989796
                                                                                                                                    ^ var309;
                                                                                                                                byte var133 = (byte)(
                                                                                                                                    1107700137
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                var17 = var133;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 271666522
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1610;
                                                                                                                                }

                                                                                                                                label1580:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case 267104957:
                                                                                                                                            var309 ^= 1403370775;
                                                                                                                                            break label1580;
                                                                                                                                        case 459381529:
                                                                                                                                            break;
                                                                                                                                        case 894906882:
                                                                                                                                        default:
                                                                                                                                            break label1795;
                                                                                                                                        case 1459409377:
                                                                                                                                            break label1580;
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != 36495759
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new IOException();
                                                                                                                                } catch (IOException var321) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case -1927502368:
                                                                                                                                            var309 = m1290(
                                                                                                                                                var309,
                                                                                                                                                539437313
                                                                                                                                            );
                                                                                                                                            break;
                                                                                                                                        case 160883712:
                                                                                                                                            var309 = 817258813
                                                                                                                                                ^ var309;
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new IOException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != -1943671319
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1766;
                                                                                                                                }

                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case 44411870:
                                                                                                                                            break label1590;
                                                                                                                                        case 267460122:
                                                                                                                                            var309 ^= 306399838;
                                                                                                                                            break label1590;
                                                                                                                                        case 1248511124:
                                                                                                                                        default:
                                                                                                                                            do {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        != -1636459589
                                                                                                                                                ) {
                                                                                                                                                }
                                                                                                                                            } while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != (
                                                                                                                                                        1728591127
                                                                                                                                                            ^ var309
                                                                                                                                                    )
                                                                                                                                            );

                                                                                                                                            int var384 = 930229494
                                                                                                                                                ^ var309;
                                                                                                                                            throw new RuntimeException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        case 1721855760:
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case 105297914:
                                                                                                                                            var309 ^= 255884780;
                                                                                                                                        case 553976045:
                                                                                                                                            break label1590;
                                                                                                                                        case 715245280:
                                                                                                                                        default:
                                                                                                                                            break label1765;
                                                                                                                                        case 902458237:
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        default:
                                                                                                                            label1567:
                                                                                                                            while (true) {
                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var309
                                                                                                                                )) {
                                                                                                                                    case 204563871:
                                                                                                                                        var309 ^= 1252283512;
                                                                                                                                        break label1567;
                                                                                                                                    case 423500644:
                                                                                                                                        break;
                                                                                                                                    case 922381349:
                                                                                                                                        break label1567;
                                                                                                                                    case 1818996234:
                                                                                                                                    default:
                                                                                                                                        while (true) {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != -734983661
                                                                                                                                            ) {
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    457205495
                                                                                                                                                        ^ var309
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                int var381 = 276537809
                                                                                                                                                    ^ var309;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        == 928393480
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1788822105
                                                                                                                                                                ^ var309
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var381 = 866418577
                                                                                                                                                        ^ var309;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            == 1097388602
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                1423619648
                                                                                                                                                                    ^ var309
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var381 = 680124322
                                                                                                                                                            ^ var309;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                }
                                                                                                                            }
                                                                                                                    }

                                                                                                                    byte var32 = var17;
                                                                                                                    var311 = var32
                                                                                                                        ^ var309;
                                                                                                                    label1542:
                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                        var311
                                                                                                                    )) {
                                                                                                                        case 89346944:
                                                                                                                            var309 = m1290(
                                                                                                                                var309,
                                                                                                                                1497436536
                                                                                                                            );
                                                                                                                            Criticals var33 = this;
                                                                                                                            ModeSetting var34 = var33.f1498;
                                                                                                                            String var140 = cmjijwezyc(
                                                                                                                                m1284(),
                                                                                                                                m1279(),
                                                                                                                                var309
                                                                                                                            );
                                                                                                                            byte var35 = (byte)((var34.is(
                                                                                                                                var140
                                                                                                                            )) ? 1 : 0);


                                                                                                                            if (var35
                                                                                                                                == (
                                                                                                                                    2055661211
                                                                                                                                        ^ var309
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var309 = m1290(
                                                                                                                                    var309,
                                                                                                                                    1612728638
                                                                                                                                );
                                                                                                                            } else {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != -734579493
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1598;
                                                                                                                                }

                                                                                                                                var309 = 43892742
                                                                                                                                    ^ var309;
                                                                                                                                byte var36 = (byte)((KillAura.attacking) ? 1 : 0);
                                                                                                                                if (var36
                                                                                                                                    == (
                                                                                                                                        2015045277
                                                                                                                                            ^ var309
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var309 = m1290(
                                                                                                                                        var309,
                                                                                                                                        1656588600
                                                                                                                                    );
                                                                                                                                } else {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != -1059506965
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != -1059506965
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    1229175440
                                                                                                                                                        ^ var309
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var429 = 121094231
                                                                                                                                            ^ var309;
                                                                                                                                        throw new RuntimeException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var309 = 11311071
                                                                                                                                        ^ var309;
                                                                                                                                    Location var37 = par0;
                                                                                                                                    byte var38 = var37.isOnGround();
                                                                                                                                    if (var38
                                                                                                                                        == (
                                                                                                                                            2025304386
                                                                                                                                                ^ var309
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var309 = m1290(
                                                                                                                                            var309,
                                                                                                                                            1645289191
                                                                                                                                        );
                                                                                                                                    } else {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != -977434093
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1767;
                                                                                                                                        }

                                                                                                                                        var309 ^= 1871907016;
                                                                                                                                        byte var39 = (byte)((Step.isStepping) ? 1 : 0);
                                                                                                                                        if (var39
                                                                                                                                            != (
                                                                                                                                                388282762
                                                                                                                                                    ^ var309
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var309 = m1290(
                                                                                                                                                var309,
                                                                                                                                                226629167
                                                                                                                                            );
                                                                                                                                        } else {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != -1188705200
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1609;
                                                                                                                                            }

                                                                                                                                            var309 ^= 1071411619;
                                                                                                                                            EntityLivingBase var40 = KillAura.target;
                                                                                                                                            if (var40
                                                                                                                                                == null
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var309 = 845047692
                                                                                                                                                    ^ var309;
                                                                                                                                            } else {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != 1204175177
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1602;
                                                                                                                                                }

                                                                                                                                                var309 = 403478671
                                                                                                                                                    ^ var309;
                                                                                                                                                EntityLivingBase var41 = KillAura.target;
                                                                                                                                                int var42 = var41.hurtTime;
                                                                                                                                                Criticals var141 = this;
                                                                                                                                                NumberSetting var142 = var141.f1499;
                                                                                                                                                Double var143 = var142.getValue();
                                                                                                                                                int var144 = var143.intValue();
                                                                                                                                                if (var42
                                                                                                                                                    < var144
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var309 = m1290(
                                                                                                                                                        var309,
                                                                                                                                                        710082307
                                                                                                                                                    );
                                                                                                                                                } else {
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        != -2019392207
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        while (true) {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var309
                                                                                                                                                                    )
                                                                                                                                                                    != -2019392207
                                                                                                                                                            ) {
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var309
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    494980149
                                                                                                                                                                        ^ var309
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                int var420 = 544685491
                                                                                                                                                                    ^ var309;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var309
                                                                                                                                                                        )
                                                                                                                                                                        == 459552321
                                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var309
                                                                                                                                                                        )
                                                                                                                                                                        == (
                                                                                                                                                                            1287610796
                                                                                                                                                                                ^ var309
                                                                                                                                                                        )
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    var420 = 495323486
                                                                                                                                                                        ^ var309;
                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var309 = 34530049
                                                                                                                                                        ^ var309;
                                                                                                                                                    byte var43 = (byte)(
                                                                                                                                                        855290789
                                                                                                                                                            ^ var309
                                                                                                                                                    );
                                                                                                                                                    double[] var44 = new double[var43];
                                                                                                                                                    byte var4 = (byte)(
                                                                                                                                                        855290791
                                                                                                                                                            ^ var309
                                                                                                                                                    );
                                                                                                                                                    double var5 = 0.06F;
                                                                                                                                                    var44[var4] = var5;
                                                                                                                                                    byte var196 = (byte)(
                                                                                                                                                        855290790
                                                                                                                                                            ^ var309
                                                                                                                                                    );
                                                                                                                                                    double var206 = 0.01F;
                                                                                                                                                    var44[var196] = var206;
                                                                                                                                                    double[] var18 = var44;
                                                                                                                                                    double[] var45 = var18;
                                                                                                                                                    int var46 = var45.length;
                                                                                                                                                    int var19 = var46;
                                                                                                                                                    byte var47 = (byte)(
                                                                                                                                                        855290791
                                                                                                                                                            ^ var309
                                                                                                                                                    );
                                                                                                                                                    int var20 = var47;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        != -1747608263
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1610;
                                                                                                                                                    }

                                                                                                                                                    var309 = 2120817050
                                                                                                                                                        ^ var309;

                                                                                                                                                    while (true) {
                                                                                                                                                        int var48 = var20;
                                                                                                                                                        int var145 = var19;
                                                                                                                                                        if (var48
                                                                                                                                                            >= var145
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var309 = 1446315416
                                                                                                                                                                ^ var309;
                                                                                                                                                            break;
                                                                                                                                                        }

                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            != 1688031722
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1611;
                                                                                                                                                        }

                                                                                                                                                        var309 = 673244734
                                                                                                                                                            ^ var309;
                                                                                                                                                        double[] var49 = var18;
                                                                                                                                                        int var146 = var20;
                                                                                                                                                        double var50 = var49[var146];
                                                                                                                                                        double var21 = var50;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            != 630874139
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1612;
                                                                                                                                                        }

                                                                                                                                                        var309 = 1730693086
                                                                                                                                                            ^ var309;
                                                                                                                                                        Minecraft var52 = mc;
                                                                                                                                                        EntityPlayerSP var53 = var52.thePlayer;
                                                                                                                                                        NetHandlerPlayClient var54 = var53.sendQueue;
                                                                                                                                                        Minecraft var208 = mc;
                                                                                                                                                        EntityPlayerSP var209 = var208.thePlayer;
                                                                                                                                                        double var210 = var209.posX;
                                                                                                                                                        Minecraft var9 = mc;
                                                                                                                                                        EntityPlayerSP var252 = var9.thePlayer;
                                                                                                                                                        double var253 = var252.posY;
                                                                                                                                                        double var12 = var21;
                                                                                                                                                        double var255 = var253
                                                                                                                                                            + var12;
                                                                                                                                                        double var275 = Math.random();
                                                                                                                                                        double var14 = 0.001;
                                                                                                                                                        double var277 = var275
                                                                                                                                                            * var14;
                                                                                                                                                        double var257 = var255
                                                                                                                                                            + var277;
                                                                                                                                                        Minecraft var279 = mc;
                                                                                                                                                        EntityPlayerSP var280 = var279.thePlayer;
                                                                                                                                                        double var281 = var280.posZ;
                                                                                                                                                        byte var295 = (byte)(
                                                                                                                                                            60492765
                                                                                                                                                                ^ var309
                                                                                                                                                        );
                                                                                                                                                        C03PacketPlayer.C04PacketPlayerPosition var147 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                                                                                            var210,
                                                                                                                                                            var257,
                                                                                                                                                            var281,
                                                                                                                                                            (var295 != 0)
                                                                                                                                                        );
                                                                                                                                                        var54.addToSendQueue(
                                                                                                                                                            var147
                                                                                                                                                        );
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            != 483942120
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            do {
                                                                                                                                                                while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var309
                                                                                                                                                                        )
                                                                                                                                                                        != 483942120
                                                                                                                                                                ) {
                                                                                                                                                                }
                                                                                                                                                            } while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var309
                                                                                                                                                                    )
                                                                                                                                                                    != (
                                                                                                                                                                        638268325
                                                                                                                                                                            ^ var309
                                                                                                                                                                    )
                                                                                                                                                            );

                                                                                                                                                            int var411 = 481218691
                                                                                                                                                                ^ var309;
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }

                                                                                                                                                        var309 = 1137811665
                                                                                                                                                            ^ var309;
                                                                                                                                                        var20 += 1078635277
                                                                                                                                                            ^ var309;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            != 39147618
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            do {
                                                                                                                                                                while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var309
                                                                                                                                                                        )
                                                                                                                                                                        != 39147618
                                                                                                                                                                ) {
                                                                                                                                                                }
                                                                                                                                                            } while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var309
                                                                                                                                                                    )
                                                                                                                                                                    != (
                                                                                                                                                                        2106311359
                                                                                                                                                                            ^ var309
                                                                                                                                                                    )
                                                                                                                                                            );

                                                                                                                                                            int var410 = 2122773482
                                                                                                                                                                ^ var309;
                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }

                                                                                                                                                        var309 = 2052481823
                                                                                                                                                            ^ var309;

                                                                                                                                                        try {
                                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var309
                                                                                                                                                                )
                                                                                                                                                                != 9959864
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                throw null;
                                                                                                                                                            }

                                                                                                                                                            throw new RuntimeException();
                                                                                                                                                        } catch (RuntimeException var324) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var309
                                                                                                                                                            )) {
                                                                                                                                                                case -1576724774:
                                                                                                                                                                    var309 = 336834711
                                                                                                                                                                        ^ var309;
                                                                                                                                                                    break;
                                                                                                                                                                case -790216551:
                                                                                                                                                                    var309 = 2052053599
                                                                                                                                                                        ^ var309;
                                                                                                                                                                    break;
                                                                                                                                                                default:
                                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var309
                                                                                                                                                                )
                                                                                                                                                                != 43553378
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1602;
                                                                                                                                                            }

                                                                                                                                                            var309 = m1290(
                                                                                                                                                                var309,
                                                                                                                                                                213956721
                                                                                                                                                            );
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }

                                                                                                                            Location var55 = par0;
                                                                                                                            byte var56 = var55.isPre();
                                                                                                                            if (var56
                                                                                                                                != (
                                                                                                                                    447131557
                                                                                                                                        ^ var309
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                label1466:
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    == -717914840
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var309 = 27278249
                                                                                                                                        ^ var309;
                                                                                                                                    Criticals var57 = this;
                                                                                                                                    ModeSetting var58 = var57.f1498;
                                                                                                                                    String var148 = cmjijwezyc(
                                                                                                                                        m1286(),
                                                                                                                                        m1279(),
                                                                                                                                        var309
                                                                                                                                    );
                                                                                                                                    byte var59 = (byte)((var58.is(
                                                                                                                                        var148
                                                                                                                                    )) ? 1 : 0);


                                                                                                                                    if (var59
                                                                                                                                        == (
                                                                                                                                            453415948
                                                                                                                                                ^ var309
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var309 = m1290(
                                                                                                                                            var309,
                                                                                                                                            1395363403
                                                                                                                                        );
                                                                                                                                        return;
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != -667639712
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1684;
                                                                                                                                    }

                                                                                                                                    var309 ^= 1543277704;
                                                                                                                                    Client var60 = Client.INSTANCE;
                                                                                                                                    Class<Flight> var149 = Flight.class;
                                                                                                                                    byte var61 = (byte)((var60.isEnabled(
                                                                                                                                        var149
                                                                                                                                    )) ? 1 : 0);


                                                                                                                                    if (var61
                                                                                                                                        == (
                                                                                                                                            1090132100
                                                                                                                                                ^ var309
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != 131122210
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1770;
                                                                                                                                        }

                                                                                                                                        var309 = 743582198
                                                                                                                                            ^ var309;
                                                                                                                                        byte var62 = (byte)((Step.isStepping) ? 1 : 0);
                                                                                                                                        if (var62
                                                                                                                                            != (
                                                                                                                                                1822962034
                                                                                                                                                    ^ var309
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var309 = 612707125
                                                                                                                                                ^ var309;
                                                                                                                                            return;
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != 1698794387
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1597;
                                                                                                                                        }

                                                                                                                                        var309 = 1355697438
                                                                                                                                            ^ var309;
                                                                                                                                        byte var63 = (byte)((KillAura.attacking) ? 1 : 0);
                                                                                                                                        if (var63
                                                                                                                                            == (
                                                                                                                                                1013349484
                                                                                                                                                    ^ var309
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var309 = m1290(
                                                                                                                                                var309,
                                                                                                                                                1951098411
                                                                                                                                            );
                                                                                                                                            return;
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != -483138719
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1598;
                                                                                                                                        }

                                                                                                                                        var309 ^= 1626036749;
                                                                                                                                        Location var64 = par0;
                                                                                                                                        byte var65 = var64.isOnGround();
                                                                                                                                        if (var65
                                                                                                                                            != (
                                                                                                                                                1552754273
                                                                                                                                                    ^ var309
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != -462867702
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1601;
                                                                                                                                            }

                                                                                                                                            var309 ^= 86808166;
                                                                                                                                            Criticals var66 = this;
                                                                                                                                            int var150 = var66.f1496;
                                                                                                                                            byte var197 = (byte)(
                                                                                                                                                1503768582
                                                                                                                                                    ^ var309
                                                                                                                                            );
                                                                                                                                            int var151 = var150
                                                                                                                                                + var197;
                                                                                                                                            var66.f1496 = var151;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != -854753222
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1600;
                                                                                                                                            }

                                                                                                                                            var309 = 1406530490
                                                                                                                                                ^ var309;
                                                                                                                                            Criticals var67 = this;
                                                                                                                                            int var68 = var67.f1496;
                                                                                                                                            byte var152 = (byte)(
                                                                                                                                                175391679
                                                                                                                                                    ^ var309
                                                                                                                                            );
                                                                                                                                            if (var68
                                                                                                                                                <= var152
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var309 = m1290(
                                                                                                                                                    var309,
                                                                                                                                                    1113151994
                                                                                                                                                );
                                                                                                                                                return;
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != 1403133416
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                do {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            != 1403133416
                                                                                                                                                    ) {
                                                                                                                                                    }
                                                                                                                                                } while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        != (
                                                                                                                                                            1691593162
                                                                                                                                                                ^ var309
                                                                                                                                                        )
                                                                                                                                                );

                                                                                                                                                int var461 = 1840253263
                                                                                                                                                    ^ var309;
                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }

                                                                                                                                            var309 = 40373265
                                                                                                                                                ^ var309;
                                                                                                                                            Criticals var69 = this;
                                                                                                                                            Criticals var153 = this;
                                                                                                                                            byte var154 = (byte)((var153.f1494) ? 1 : 0);
                                                                                                                                            byte var163;
                                                                                                                                            if (var154
                                                                                                                                                == (
                                                                                                                                                    136073132
                                                                                                                                                        ^ var309
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != 1088585056
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1605;
                                                                                                                                                }

                                                                                                                                                var309 = 1655533416
                                                                                                                                                    ^ var309;
                                                                                                                                                var163 = (byte)(
                                                                                                                                                    1789993157
                                                                                                                                                        ^ var309
                                                                                                                                                );
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != 1435043363
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1795;
                                                                                                                                                }

                                                                                                                                                var309 = 1929924479
                                                                                                                                                    ^ var309;

                                                                                                                                                try {
                                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        != 30888387
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        throw null;
                                                                                                                                                    }

                                                                                                                                                    throw new IOException();
                                                                                                                                                } catch (IOException var315) {
                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                        var309
                                                                                                                                                    )) {
                                                                                                                                                        case -2025681653:
                                                                                                                                                            var309 = 32175898
                                                                                                                                                                ^ var309;
                                                                                                                                                            break;
                                                                                                                                                        case -842301992:
                                                                                                                                                            var309 = 1757137152
                                                                                                                                                                ^ var309;
                                                                                                                                                            break;
                                                                                                                                                        default:
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "Error in hash"
                                                                                                                                                            );
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != -2011875877
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1793;
                                                                                                                                                }

                                                                                                                                                label1473:
                                                                                                                                                while (true) {
                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var309
                                                                                                                                                    )) {
                                                                                                                                                        case 183849480:
                                                                                                                                                            var309 ^= 396786703;
                                                                                                                                                            break label1473;
                                                                                                                                                        case 797067048:
                                                                                                                                                        default:
                                                                                                                                                            break label1605;
                                                                                                                                                        case 966432380:
                                                                                                                                                            break;
                                                                                                                                                        case 1380128208:
                                                                                                                                                            break label1473;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                var309 = 1716960762
                                                                                                                                                    ^ var309;
                                                                                                                                                var163 = (byte)(
                                                                                                                                                    1850405462
                                                                                                                                                        ^ var309
                                                                                                                                                );
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != 1918341811
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    do {
                                                                                                                                                        while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var309
                                                                                                                                                                )
                                                                                                                                                                != 1918341811
                                                                                                                                                        ) {
                                                                                                                                                        }
                                                                                                                                                    } while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            != (
                                                                                                                                                                1910145665
                                                                                                                                                                    ^ var309
                                                                                                                                                            )
                                                                                                                                                    );

                                                                                                                                                    int var460 = 714346750
                                                                                                                                                        ^ var309;
                                                                                                                                                    throw new IOException(
                                                                                                                                                        "double"
                                                                                                                                                    );
                                                                                                                                                }

                                                                                                                                                var309 = 149825762
                                                                                                                                                    ^ var309;
                                                                                                                                            }

                                                                                                                                            var69.f1494 = (var163 != 0);
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != 891737507
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1602;
                                                                                                                                            }

                                                                                                                                            var309 = 459551418
                                                                                                                                                ^ var309;
                                                                                                                                            Location var70 = par0;
                                                                                                                                            Location var155 = par0;
                                                                                                                                            double var156 = var155.getY();
                                                                                                                                            Criticals var212 = this;
                                                                                                                                            byte var213 = (byte)((var212.f1494) ? 1 : 0);
                                                                                                                                            double var214;
                                                                                                                                            if (var213
                                                                                                                                                != (
                                                                                                                                                    2109794318
                                                                                                                                                        ^ var309
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != -301514637
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1604;
                                                                                                                                                }

                                                                                                                                                var309 = 783420865
                                                                                                                                                    ^ var309;
                                                                                                                                                var214 = 0.015;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != -1684590982
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    do {
                                                                                                                                                        while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var309
                                                                                                                                                                )
                                                                                                                                                                != -1684590982
                                                                                                                                                        ) {
                                                                                                                                                        }
                                                                                                                                                    } while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            != (
                                                                                                                                                                113999070
                                                                                                                                                                    ^ var309
                                                                                                                                                            )
                                                                                                                                                    );

                                                                                                                                                    int var439 = 1386720395
                                                                                                                                                        ^ var309;
                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                        "double"
                                                                                                                                                    );
                                                                                                                                                }

                                                                                                                                                var309 = m1290(
                                                                                                                                                    var309,
                                                                                                                                                    2039743071
                                                                                                                                                );

                                                                                                                                                try {
                                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        != 52382273
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        throw null;
                                                                                                                                                    }

                                                                                                                                                    throw new RuntimeException();
                                                                                                                                                } catch (RuntimeException var314) {
                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                        var309
                                                                                                                                                    )) {
                                                                                                                                                        case -734983661:
                                                                                                                                                            var309 = 494042601
                                                                                                                                                                ^ var309;
                                                                                                                                                            break;
                                                                                                                                                        case 1463237761:
                                                                                                                                                            var309 = m1290(
                                                                                                                                                                var309,
                                                                                                                                                                1293073211
                                                                                                                                                            );
                                                                                                                                                            break;
                                                                                                                                                        default:
                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                "Error in hash"
                                                                                                                                                            );
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != 1067640155
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1603;
                                                                                                                                                }

                                                                                                                                                var309 = m1290(
                                                                                                                                                    var309,
                                                                                                                                                    801765574
                                                                                                                                                );
                                                                                                                                            } else {
                                                                                                                                                var309 = 1892330403
                                                                                                                                                    ^ var309;
                                                                                                                                                var214 = 0.01;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != 1750211944
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1466;
                                                                                                                                                }

                                                                                                                                                var309 = 1161291712
                                                                                                                                                    ^ var309;
                                                                                                                                            }

                                                                                                                                            double var158 = var156
                                                                                                                                                + var214;
                                                                                                                                            double var216 = Math.random();
                                                                                                                                            double var259 = 1.0E-4;
                                                                                                                                            double var218 = var216
                                                                                                                                                * var259;
                                                                                                                                            double var160 = var158
                                                                                                                                                - var218;
                                                                                                                                            var70.setY(
                                                                                                                                                var160
                                                                                                                                            );
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != 1106060138
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                while (true) {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            != 1106060138
                                                                                                                                                    ) {
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1693500280
                                                                                                                                                                ^ var309
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        int var453 = 1570389367
                                                                                                                                                            ^ var309;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var309
                                                                                                                                                                )
                                                                                                                                                                == -1258818440
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var309
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    2141213358
                                                                                                                                                                        ^ var309
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var453 = 474681716
                                                                                                                                                                ^ var309;
                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            var309 = 967878820
                                                                                                                                                ^ var309;
                                                                                                                                            Location var71 = par0;
                                                                                                                                            byte var162 = (byte)(
                                                                                                                                                1905069257
                                                                                                                                                    ^ var309
                                                                                                                                            );
                                                                                                                                            var71.setOnGround(
                                                                                                                                                (var162 != 0)
                                                                                                                                            );
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                == -1939315125
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var309 = m1290(
                                                                                                                                                    var309,
                                                                                                                                                    1729360454
                                                                                                                                                );

                                                                                                                                                try {
                                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        != 198450091
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        throw null;
                                                                                                                                                    }

                                                                                                                                                    throw new RuntimeException();
                                                                                                                                                } catch (RuntimeException var313) {
                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                        var309
                                                                                                                                                    )) {
                                                                                                                                                        case -1258818440:
                                                                                                                                                            var309 = m1290(
                                                                                                                                                                var309,
                                                                                                                                                                1061635114
                                                                                                                                                            );
                                                                                                                                                            break;
                                                                                                                                                        case 928393480:
                                                                                                                                                            var309 = m1290(
                                                                                                                                                                var309,
                                                                                                                                                                791904132
                                                                                                                                                            );
                                                                                                                                                            break;
                                                                                                                                                        default:
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "Error in hash"
                                                                                                                                                            );
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    == 1322112297
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    while (true) {
                                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var309
                                                                                                                                                        )) {
                                                                                                                                                            case 18214982:
                                                                                                                                                                var309 = 1643421922
                                                                                                                                                                    ^ var309;
                                                                                                                                                                return;
                                                                                                                                                            case 853876892:
                                                                                                                                                                break;
                                                                                                                                                            case 1531117092:
                                                                                                                                                                return;
                                                                                                                                                            case 2088859714:
                                                                                                                                                            default:
                                                                                                                                                                do {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var309
                                                                                                                                                                            )
                                                                                                                                                                            != 1873317168
                                                                                                                                                                    ) {
                                                                                                                                                                    }
                                                                                                                                                                } while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var309
                                                                                                                                                                        )
                                                                                                                                                                        != (
                                                                                                                                                                            367346089
                                                                                                                                                                                ^ var309
                                                                                                                                                                        )
                                                                                                                                                                );

                                                                                                                                                                int var452 = 993298171
                                                                                                                                                                    ^ var309;
                                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                break label1794;
                                                                                                                                            }
                                                                                                                                            break label1603;
                                                                                                                                        }

                                                                                                                                        label1405:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case 55650006:
                                                                                                                                                    var309 ^= 460810003;
                                                                                                                                                    break label1405;
                                                                                                                                                case 357655464:
                                                                                                                                                    break;
                                                                                                                                                case 1334175948:
                                                                                                                                                default:
                                                                                                                                                    break label1599;
                                                                                                                                                case 2056944458:
                                                                                                                                                    break label1405;
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        Criticals var72 = this;
                                                                                                                                        byte var164 = (byte)(
                                                                                                                                            1207583090
                                                                                                                                                ^ var309
                                                                                                                                        );
                                                                                                                                        var72.f1496 = var164;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != 1070730130
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            do {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        != 1070730130
                                                                                                                                                ) {
                                                                                                                                                }
                                                                                                                                            } while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != (
                                                                                                                                                        6689175
                                                                                                                                                            ^ var309
                                                                                                                                                    )
                                                                                                                                            );

                                                                                                                                            int var434 = 124307812
                                                                                                                                                ^ var309;
                                                                                                                                            throw new IOException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        }

                                                                                                                                        label1392:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case 192190774:
                                                                                                                                                    var309 ^= 904582621;
                                                                                                                                                    break label1392;
                                                                                                                                                case 1118552374:
                                                                                                                                                default:
                                                                                                                                                    break label1600;
                                                                                                                                                case 1231152768:
                                                                                                                                                    break label1392;
                                                                                                                                                case 1646210135:
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != 218124803
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new RuntimeException();
                                                                                                                                        } catch (RuntimeException var316) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case -1870355077:
                                                                                                                                                    var309 = m1290(
                                                                                                                                                        var309,
                                                                                                                                                        631024694
                                                                                                                                                    );
                                                                                                                                                    break;
                                                                                                                                                case 1564063888:
                                                                                                                                                    var309 ^= 1546325899;
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new IOException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            == -1134443318
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var309 = m1290(
                                                                                                                                                var309,
                                                                                                                                                530653918
                                                                                                                                            );
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                        break label1617;
                                                                                                                                    }

                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var309
                                                                                                                                        )) {
                                                                                                                                            case 233099141:
                                                                                                                                                var309 = 148308675
                                                                                                                                                    ^ var309;
                                                                                                                                                return;
                                                                                                                                            case 246652561:
                                                                                                                                            default:
                                                                                                                                                break label1796;
                                                                                                                                            case 710933554:
                                                                                                                                                return;
                                                                                                                                            case 844961137:
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                label1320:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case 61009641:
                                                                                                                                            var309 = 1384887778
                                                                                                                                                ^ var309;
                                                                                                                                            return;
                                                                                                                                        case 1425349865:
                                                                                                                                        default:
                                                                                                                                            break label1320;
                                                                                                                                        case 1572623579:
                                                                                                                                            return;
                                                                                                                                        case 1832204179:
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }

                                                                                                                            while (true) {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != 1750211944
                                                                                                                                ) {
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        1264587766
                                                                                                                                            ^ var309
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var455 = 1682707942
                                                                                                                                        ^ var309;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            == -717914840
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1945180838
                                                                                                                                                    ^ var309
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var455 = 593079078
                                                                                                                                            ^ var309;
                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        case 89346946:
                                                                                                                            var309 ^= 1959395530;
                                                                                                                            Minecraft var73 = mc;
                                                                                                                            MovingObjectPosition var74 = var73.objectMouseOver;
                                                                                                                            Entity var75 = var74.entityHit;
                                                                                                                            if (var75
                                                                                                                                == null
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var309 = 522251630
                                                                                                                                    ^ var309;
                                                                                                                                return;
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                != -1200637622
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1767;
                                                                                                                            }

                                                                                                                            var309 = 1725433049
                                                                                                                                ^ var309;
                                                                                                                            Minecraft var76 = mc;
                                                                                                                            EntityPlayerSP var77 = var76.thePlayer;
                                                                                                                            byte var78 = (byte)((var77.onGround) ? 1 : 0);
                                                                                                                            if (var78
                                                                                                                                == (
                                                                                                                                    836105200
                                                                                                                                        ^ var309
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var309 = m1290(
                                                                                                                                    var309,
                                                                                                                                    2046355895
                                                                                                                                );
                                                                                                                                return;
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                != -1901092991
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != -1901092991
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            1174430724
                                                                                                                                                ^ var309
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var409 = 1808830092
                                                                                                                                    ^ var309;
                                                                                                                                throw new IOException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var309 = 355598265
                                                                                                                                ^ var309;
                                                                                                                            Minecraft var79 = mc;
                                                                                                                            MovingObjectPosition var80 = var79.objectMouseOver;
                                                                                                                            Entity var81 = var80.entityHit;
                                                                                                                            int var82 = var81.hurtResistantTime;
                                                                                                                            Criticals var165 = this;
                                                                                                                            NumberSetting var166 = var165.f1499;
                                                                                                                            Double var167 = var166.getValue();
                                                                                                                            int var168 = var167.intValue();
                                                                                                                            if (var82
                                                                                                                                <= var168
                                                                                                                                )
                                                                                                                             {
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case 125432617:
                                                                                                                                            var309 = 1825117710
                                                                                                                                                ^ var309;
                                                                                                                                            return;
                                                                                                                                        case 1264778562:
                                                                                                                                            break;
                                                                                                                                        case 2035837207:
                                                                                                                                        default:
                                                                                                                                            break label1603;
                                                                                                                                        case 2077244022:
                                                                                                                                            return;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                != 656433737
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1609;
                                                                                                                            }

                                                                                                                            var309 = 158899609
                                                                                                                                ^ var309;
                                                                                                                            byte var83 = (byte)(
                                                                                                                                765235667
                                                                                                                                    ^ var309
                                                                                                                            );
                                                                                                                            double[] var84 = new double[var83];
                                                                                                                            byte var198 = (byte)(
                                                                                                                                765235664
                                                                                                                                    ^ var309
                                                                                                                            );
                                                                                                                            double var220 = 0.006253453;
                                                                                                                            var84[var198] = var220;
                                                                                                                            byte var199 = (byte)(
                                                                                                                                765235665
                                                                                                                                    ^ var309
                                                                                                                            );
                                                                                                                            double var222 = 0.002253453;
                                                                                                                            var84[var199] = var222;
                                                                                                                            byte var200 = (byte)(
                                                                                                                                765235666
                                                                                                                                    ^ var309
                                                                                                                            );
                                                                                                                            double var224 = 0.001253453;
                                                                                                                            var84[var200] = var224;
                                                                                                                            double[] var298 = var84;
                                                                                                                            double[] var85 = var298;
                                                                                                                            int var86 = var85.length;
                                                                                                                            int var300 = var86;
                                                                                                                            byte var87 = (byte)(
                                                                                                                                765235664
                                                                                                                                    ^ var309
                                                                                                                            );
                                                                                                                            int var302 = var87;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                != 1826918017
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1613;
                                                                                                                            }

                                                                                                                            var309 = 43510145
                                                                                                                                ^ var309;

                                                                                                                            while (true) {
                                                                                                                                int var88 = var302;
                                                                                                                                int var169 = var300;
                                                                                                                                if (var88
                                                                                                                                    >= var169
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    label1348:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var309
                                                                                                                                        )) {
                                                                                                                                            case 187045399:
                                                                                                                                                var309 ^= 1458904778;
                                                                                                                                                break label1348;
                                                                                                                                            case 1330621784:
                                                                                                                                                break;
                                                                                                                                            case 1483618547:
                                                                                                                                            default:
                                                                                                                                                break label1614;
                                                                                                                                            case 1695747965:
                                                                                                                                                break label1348;
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        == -806144805
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var309 = m1290(
                                                                                                                                            var309,
                                                                                                                                            1016598450
                                                                                                                                        );

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != 108408537
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new RuntimeException();
                                                                                                                                        } catch (RuntimeException var317) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case -1618990544:
                                                                                                                                                    var309 = 1315273418
                                                                                                                                                        ^ var309;
                                                                                                                                                    break;
                                                                                                                                                case 724781386:
                                                                                                                                                    var309 = 418584229
                                                                                                                                                        ^ var309;
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != -324273054
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1612;
                                                                                                                                        }

                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case 89258634:
                                                                                                                                                    var309 = 364406219
                                                                                                                                                        ^ var309;
                                                                                                                                                    return;
                                                                                                                                                case 423081342:
                                                                                                                                                    return;
                                                                                                                                                case 1534022635:
                                                                                                                                                default:
                                                                                                                                                    break label1604;
                                                                                                                                                case 1690736280:
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    break label1601;
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 2019279497
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1598;
                                                                                                                                }

                                                                                                                                var309 ^= 192495196;
                                                                                                                                double[] var89 = var298;
                                                                                                                                int var170 = var302;
                                                                                                                                double var90 = var89[var170];
                                                                                                                                double var304 = var90;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 596783209
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1598;
                                                                                                                                }

                                                                                                                                var309 ^= 645750485;
                                                                                                                                Minecraft var92 = mc;
                                                                                                                                EntityPlayerSP var93 = var92.thePlayer;
                                                                                                                                NetHandlerPlayClient var94 = var93.sendQueue;
                                                                                                                                Minecraft var226 = mc;
                                                                                                                                EntityPlayerSP var227 = var226.thePlayer;
                                                                                                                                double var228 = var227.posX;
                                                                                                                                Minecraft var261 = mc;
                                                                                                                                EntityPlayerSP var262 = var261.thePlayer;
                                                                                                                                double var263 = var262.posY;
                                                                                                                                double var283 = var304;
                                                                                                                                double var265 = var263
                                                                                                                                    + var283;
                                                                                                                                Minecraft var285 = mc;
                                                                                                                                EntityPlayerSP var286 = var285.thePlayer;
                                                                                                                                double var287 = var286.posZ;
                                                                                                                                byte var296 = (byte)(
                                                                                                                                    34543832
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                C03PacketPlayer.C04PacketPlayerPosition var171 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                                                                    var228,
                                                                                                                                    var265,
                                                                                                                                    var287,
                                                                                                                                    (var296 != 0)
                                                                                                                                );
                                                                                                                                var94.addToSendQueue(
                                                                                                                                    var171
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 276350656
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1599;
                                                                                                                                }

                                                                                                                                var309 ^= 2066707747;
                                                                                                                                var302 += 2032168442
                                                                                                                                    ^ var309;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != -922521637
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1796;
                                                                                                                                }

                                                                                                                                var309 = 2125842883
                                                                                                                                    ^ var309;

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != 119295585
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new IllegalAccessException();
                                                                                                                                } catch (IllegalAccessException var323) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case -1508479477:
                                                                                                                                            var309 = 1151711767
                                                                                                                                                ^ var309;
                                                                                                                                            break;
                                                                                                                                        case 1017979328:
                                                                                                                                            var309 = m1290(
                                                                                                                                                var309,
                                                                                                                                                938660846
                                                                                                                                            );
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != -2093236559
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1612;
                                                                                                                                    }

                                                                                                                                    var309 = m1290(
                                                                                                                                        var309,
                                                                                                                                        527175559
                                                                                                                                    );
                                                                                                                                }
                                                                                                                            }
                                                                                                                        case 89346948:
                                                                                                                            label1445:
                                                                                                                            while (true) {
                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var309
                                                                                                                                )) {
                                                                                                                                    case 89346944:
                                                                                                                                        var309 ^= 1816597402;
                                                                                                                                        break label1445;
                                                                                                                                    case 225331443:
                                                                                                                                        break;
                                                                                                                                    case 437242187:
                                                                                                                                    default:
                                                                                                                                        break label1766;
                                                                                                                                    case 1995245529:
                                                                                                                                        break label1445;
                                                                                                                                }
                                                                                                                            }

                                                                                                                            Minecraft var95 = mc;
                                                                                                                            MovingObjectPosition var96 = var95.objectMouseOver;
                                                                                                                            Entity var97 = var96.entityHit;
                                                                                                                            if (var97
                                                                                                                                == null
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var309 = 128843326
                                                                                                                                    ^ var309;
                                                                                                                                return;
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                == 2080842698
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var309 ^= 1334889422;
                                                                                                                                Minecraft var98 = mc;
                                                                                                                                EntityPlayerSP var99 = var98.thePlayer;
                                                                                                                                byte var100 = (byte)((var99.onGround) ? 1 : 0);
                                                                                                                                if (var100
                                                                                                                                    == (
                                                                                                                                        1060791
                                                                                                                                            ^ var309
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var309 = 1211971056
                                                                                                                                        ^ var309;
                                                                                                                                    return;
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 8486328
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1609;
                                                                                                                                }

                                                                                                                                var309 = 740288579
                                                                                                                                    ^ var309;
                                                                                                                                Minecraft var101 = mc;
                                                                                                                                MovingObjectPosition var102 = var101.objectMouseOver;
                                                                                                                                Entity var103 = var102.entityHit;
                                                                                                                                int var104 = var103.hurtResistantTime;
                                                                                                                                Criticals var172 = this;
                                                                                                                                NumberSetting var173 = var172.f1499;
                                                                                                                                Double var174 = var173.getValue();
                                                                                                                                int var175 = var174.intValue();
                                                                                                                                if (var104
                                                                                                                                    <= var175
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var309 = 1680006579
                                                                                                                                        ^ var309;
                                                                                                                                    return;
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 1618886561
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    while (true) {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != -1870355077
                                                                                                                                        ) {
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1094266863
                                                                                                                                                    ^ var309
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            int var404 = 1945477805
                                                                                                                                                ^ var309;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    == 1618886561
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1685488022
                                                                                                                                                            ^ var309
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var404 = 847076208
                                                                                                                                                    ^ var309;
                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                var309 = 690704936
                                                                                                                                    ^ var309;
                                                                                                                                byte var105 = (byte)(
                                                                                                                                    86283736
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                double[] var106 = new double[var105];
                                                                                                                                byte var201 = (byte)(
                                                                                                                                    86283740
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                double var230 = 0.06253453;
                                                                                                                                var106[var201] = var230;
                                                                                                                                byte var202 = (byte)(
                                                                                                                                    86283741
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                double var232 = 0.02253453;
                                                                                                                                var106[var202] = var232;
                                                                                                                                byte var203 = (byte)(
                                                                                                                                    86283742
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                double var234 = 0.001253453;
                                                                                                                                var106[var203] = var234;
                                                                                                                                byte var204 = (byte)(
                                                                                                                                    86283743
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                double var236 = 1.135346E-4;
                                                                                                                                var106[var204] = var236;
                                                                                                                                double[] var299 = var106;
                                                                                                                                double[] var107 = var299;
                                                                                                                                int var108 = var107.length;
                                                                                                                                int var301 = var108;
                                                                                                                                byte var109 = (byte)(
                                                                                                                                    86283740
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                int var303 = var109;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 690269920
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1765;
                                                                                                                                }

                                                                                                                                var309 ^= 850599516;

                                                                                                                                label1436:
                                                                                                                                while (true) {
                                                                                                                                    int var110 = var303;
                                                                                                                                    int var176 = var301;
                                                                                                                                    if (var110
                                                                                                                                        >= var176
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        label1291:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case 196454879:
                                                                                                                                                    var309 ^= 379455438;
                                                                                                                                                case 279416120:
                                                                                                                                                    break label1291;
                                                                                                                                                case 947887261:
                                                                                                                                                default:
                                                                                                                                                    while (true) {
                                                                                                                                                        while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var309
                                                                                                                                                                )
                                                                                                                                                                != -842301992
                                                                                                                                                        ) {
                                                                                                                                                        }

                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var309
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                10022393
                                                                                                                                                                    ^ var309
                                                                                                                                                            )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            int var400 = 1792429906
                                                                                                                                                                ^ var309;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var309
                                                                                                                                                                    )
                                                                                                                                                                    == 1017979328
                                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var309
                                                                                                                                                                    )
                                                                                                                                                                    == (
                                                                                                                                                                        293811159
                                                                                                                                                                            ^ var309
                                                                                                                                                                    )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                var400 = 1007863796
                                                                                                                                                                    ^ var309;
                                                                                                                                                                throw new IOException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                case 1379542864:
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != 139223665
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1609;
                                                                                                                                        }

                                                                                                                                        label1283:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case 155358:
                                                                                                                                                    var309 ^= 1965415790;
                                                                                                                                                    break label1283;
                                                                                                                                                case 1722083121:
                                                                                                                                                    break;
                                                                                                                                                case 1881718965:
                                                                                                                                                default:
                                                                                                                                                    break label1617;
                                                                                                                                                case 2001301639:
                                                                                                                                                    break label1283;
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != 51742978
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new IllegalAccessException();
                                                                                                                                        } catch (IllegalAccessException var312) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case -1587377918:
                                                                                                                                                    var309 ^= 1289628892;
                                                                                                                                                    break;
                                                                                                                                                case 459552321:
                                                                                                                                                    var309 ^= 1000274740;
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            == -946606112
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var309
                                                                                                                                                )) {
                                                                                                                                                    case 5623018:
                                                                                                                                                        var309 = 1356818363
                                                                                                                                                            ^ var309;
                                                                                                                                                        return;
                                                                                                                                                    case 733606194:
                                                                                                                                                        return;
                                                                                                                                                    case 1005502419:
                                                                                                                                                        break;
                                                                                                                                                    case 1110669769:
                                                                                                                                                    default:
                                                                                                                                                        break label1609;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        break label1603;
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != -1128506367
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1599;
                                                                                                                                    }

                                                                                                                                    var309 = 1500821960
                                                                                                                                        ^ var309;
                                                                                                                                    double[] var111 = var299;
                                                                                                                                    int var177 = var303;
                                                                                                                                    double var112 = var111[var177];
                                                                                                                                    double var306 = var112;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != 1998164547
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != 1998164547
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    46913761
                                                                                                                                                        ^ var309
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var399 = 1237853057
                                                                                                                                            ^ var309;
                                                                                                                                        throw new RuntimeException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var309 = 2008512721
                                                                                                                                        ^ var309;
                                                                                                                                    Minecraft var114 = mc;
                                                                                                                                    EntityPlayerSP var115 = var114.thePlayer;
                                                                                                                                    NetHandlerPlayClient var116 = var115.sendQueue;
                                                                                                                                    Minecraft var238 = mc;
                                                                                                                                    EntityPlayerSP var239 = var238.thePlayer;
                                                                                                                                    double var240 = var239.posX;
                                                                                                                                    Minecraft var267 = mc;
                                                                                                                                    EntityPlayerSP var268 = var267.thePlayer;
                                                                                                                                    double var269 = var268.posY;
                                                                                                                                    double var289 = var306;
                                                                                                                                    double var271 = var269
                                                                                                                                        + var289;
                                                                                                                                    Minecraft var291 = mc;
                                                                                                                                    EntityPlayerSP var292 = var291.thePlayer;
                                                                                                                                    double var293 = var292.posZ;
                                                                                                                                    byte var297 = (byte)(
                                                                                                                                        424954521
                                                                                                                                            ^ var309
                                                                                                                                    );
                                                                                                                                    C03PacketPlayer.C04PacketPlayerPosition var178 = new C03PacketPlayer.C04PacketPlayerPosition(
                                                                                                                                        var240,
                                                                                                                                        var271,
                                                                                                                                        var293,
                                                                                                                                        (var297 != 0)
                                                                                                                                    );
                                                                                                                                    var116.addToSendQueue(
                                                                                                                                        var178
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != -895331128
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        while (true) {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var309
                                                                                                                                                    )
                                                                                                                                                    != 1564063888
                                                                                                                                            ) {
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var309
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    1274511684
                                                                                                                                                        ^ var309
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                int var397 = 1496706131
                                                                                                                                                    ^ var309;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        == -895331128
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var309
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            1634851594
                                                                                                                                                                ^ var309
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var397 = 921025248
                                                                                                                                                        ^ var309;
                                                                                                                                                    throw new IOException(
                                                                                                                                                        "double"
                                                                                                                                                    );
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    var309 = 766565516
                                                                                                                                        ^ var309;
                                                                                                                                    UUID var205 = UUID.randomUUID();
                                                                                                                                    C18PacketSpectate var117 = new C18PacketSpectate(
                                                                                                                                        var205
                                                                                                                                    );
                                                                                                                                    PacketUtils.sendPacketNoEvent(
                                                                                                                                        var117
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != -1490767703
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1770;
                                                                                                                                    }

                                                                                                                                    var309 = 920406147
                                                                                                                                        ^ var309;
                                                                                                                                    var303 += 37281431
                                                                                                                                        ^ var309;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != 298251440
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1794;
                                                                                                                                    }

                                                                                                                                    var309 = m1290(
                                                                                                                                        var309,
                                                                                                                                        25717224
                                                                                                                                    );

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != 58044342
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new IllegalAccessException();
                                                                                                                                    } catch (IllegalAccessException var322) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var309
                                                                                                                                        )) {
                                                                                                                                            case 495303664:
                                                                                                                                                var309 = 940072263
                                                                                                                                                    ^ var309;
                                                                                                                                                break;
                                                                                                                                            case 1873317168:
                                                                                                                                                var309 = 911080351
                                                                                                                                                    ^ var309;
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var309
                                                                                                                                            )
                                                                                                                                            != -574139959
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1611;
                                                                                                                                        }

                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case 62291574:
                                                                                                                                                    var309 ^= 204431801;
                                                                                                                                                    continue label1436;
                                                                                                                                                case 479954749:
                                                                                                                                                default:
                                                                                                                                                    break label1611;
                                                                                                                                                case 2122409529:
                                                                                                                                                    break;
                                                                                                                                                case 2133142995:
                                                                                                                                                    continue label1436;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 89346949:
                                                                                                                            var309 ^= 155167336;
                                                                                                                            byte var118 = (byte)((KillAura.attacking) ? 1 : 0);
                                                                                                                            if (var118
                                                                                                                                == (
                                                                                                                                    720919947
                                                                                                                                        ^ var309
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var309 = m1290(
                                                                                                                                    var309,
                                                                                                                                    1658144716
                                                                                                                                );
                                                                                                                                return;
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                != 1472392281
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1601;
                                                                                                                            }

                                                                                                                            var309 = 1147593749
                                                                                                                                ^ var309;
                                                                                                                            EntityLivingBase var119 = KillAura.target;
                                                                                                                            if (var119
                                                                                                                                == null
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var309 = m1290(
                                                                                                                                    var309,
                                                                                                                                    649307097
                                                                                                                                );
                                                                                                                                return;
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                != 1962265843
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1794;
                                                                                                                            }

                                                                                                                            var309 = 36398219
                                                                                                                                ^ var309;
                                                                                                                            Location var120 = par0;
                                                                                                                            byte var121 = var120.isOnGround();
                                                                                                                            if (var121
                                                                                                                                == (
                                                                                                                                    1823857941
                                                                                                                                        ^ var309
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case 44052717:
                                                                                                                                            var309 = 613992274
                                                                                                                                                ^ var309;
                                                                                                                                            return;
                                                                                                                                        case 435559645:
                                                                                                                                            return;
                                                                                                                                        case 1666230744:
                                                                                                                                        default:
                                                                                                                                            break label1767;
                                                                                                                                        case 1731927521:
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                != 1705961643
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1601;
                                                                                                                            }

                                                                                                                            label1538: {
                                                                                                                                var309 ^= 2047920682;
                                                                                                                                EntityLivingBase var122 = KillAura.target;
                                                                                                                                int var123 = var122.hurtResistantTime;
                                                                                                                                var311 = var123
                                                                                                                                    ^ var309;
                                                                                                                                label1536:
                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var311
                                                                                                                                )) {
                                                                                                                                    case 199215680:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case 73789498:
                                                                                                                                                    break;
                                                                                                                                                case 78766085:
                                                                                                                                                    break label1538;
                                                                                                                                                case 199216047:
                                                                                                                                                    var309 ^= 1200709193;
                                                                                                                                                    break label1538;
                                                                                                                                                case 303763902:
                                                                                                                                                default:
                                                                                                                                                    break label1542;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    case 199215682:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case 199216047:
                                                                                                                                                    var309 ^= 1858227735;
                                                                                                                                                    break label1536;
                                                                                                                                                case 865401427:
                                                                                                                                                default:
                                                                                                                                                    break label1770;
                                                                                                                                                case 1226887080:
                                                                                                                                                    break label1536;
                                                                                                                                                case 1241036830:
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    case 199215686:
                                                                                                                                        var309 ^= 1858227735;
                                                                                                                                        break;
                                                                                                                                    case 199215692:
                                                                                                                                        var309 ^= 1200709193;
                                                                                                                                        break label1538;
                                                                                                                                    default:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var309
                                                                                                                                            )) {
                                                                                                                                                case 199216047:
                                                                                                                                                    var309 = 1585974648
                                                                                                                                                        ^ var309;
                                                                                                                                                    return;
                                                                                                                                                case 448479575:
                                                                                                                                                    return;
                                                                                                                                                case 1730632567:
                                                                                                                                                    break;
                                                                                                                                                case 1830131154:
                                                                                                                                                default:
                                                                                                                                                    break label1602;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                }

                                                                                                                                Location var126 = par0;
                                                                                                                                byte var185 = (byte)(
                                                                                                                                    2020038952
                                                                                                                                        ^ var309
                                                                                                                                );
                                                                                                                                var126.setOnGround(
                                                                                                                                    (var185 != 0)
                                                                                                                                );
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    == -1019557565
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var309 ^= 879346693;
                                                                                                                                    Location var127 = par0;
                                                                                                                                    Location var186 = par0;
                                                                                                                                    double var187 = var186.getY();
                                                                                                                                    double var245 = 0.03;
                                                                                                                                    double var189 = var187
                                                                                                                                        + var245;
                                                                                                                                    ThreadLocalRandom var247 = ThreadLocalRandom.current();
                                                                                                                                    double var250 = 0.001;
                                                                                                                                    double var273 = 0.0011;
                                                                                                                                    double var248 = var247.nextDouble(
                                                                                                                                        var250,
                                                                                                                                        var273
                                                                                                                                    );
                                                                                                                                    double var191 = var189
                                                                                                                                        + var248;
                                                                                                                                    var127.setY(
                                                                                                                                        var191
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        == 1618274666
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var309 = 69437290
                                                                                                                                            ^ var309;
                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                    break label1600;
                                                                                                                                }
                                                                                                                                break label1684;
                                                                                                                            }

                                                                                                                            Location var124 = par0;
                                                                                                                            byte var179 = (byte)(
                                                                                                                                1362381174
                                                                                                                                    ^ var309
                                                                                                                            );
                                                                                                                            var124.setOnGround(
                                                                                                                                (var179 != 0)
                                                                                                                            );
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                != -1985852494
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1767;
                                                                                                                            }

                                                                                                                            var309 = 1357970515
                                                                                                                                ^ var309;
                                                                                                                            Location var125 = par0;
                                                                                                                            Location var180 = par0;
                                                                                                                            double var181 = var180.getY();
                                                                                                                            ThreadLocalRandom var242 = ThreadLocalRandom.current();
                                                                                                                            double var7 = 0.001;
                                                                                                                            double var10 = 0.0011;
                                                                                                                            double var243 = var242.nextDouble(
                                                                                                                                var7,
                                                                                                                                var10
                                                                                                                            );
                                                                                                                            double var183 = var181
                                                                                                                                + var243;
                                                                                                                            var125.setY(
                                                                                                                                var183
                                                                                                                            );
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                == 237349160
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var309 = 53735403
                                                                                                                                    ^ var309;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    != 398120560
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1614;
                                                                                                                                }

                                                                                                                                var309 = 2097249558
                                                                                                                                    ^ var309;

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var309
                                                                                                                                        )
                                                                                                                                        != 132944580
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new RuntimeException();
                                                                                                                                } catch (RuntimeException var318) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var309
                                                                                                                                    )) {
                                                                                                                                        case -5161277:
                                                                                                                                            var309 = 1501920298
                                                                                                                                                ^ var309;
                                                                                                                                            break;
                                                                                                                                        case 1205377112:
                                                                                                                                            var309 = 780683513
                                                                                                                                                ^ var309;
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new IOException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var309
                                                                                                                                    )
                                                                                                                                    == 865787793
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var309 = m1290(
                                                                                                                                        var309,
                                                                                                                                        1851670965
                                                                                                                                    );
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                break label1613;
                                                                                                                            }
                                                                                                                            break label1597;
                                                                                                                        default:
                                                                                                                            var309 = 1810558372
                                                                                                                                ^ var309;
                                                                                                                            return;
                                                                                                                    }
                                                                                                                }

                                                                                                                while (true) {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var309
                                                                                                                            )
                                                                                                                            != 2011240433
                                                                                                                    ) {
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var309
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            2139053728
                                                                                                                                ^ var309
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        int var395 = 327099463
                                                                                                                            ^ var309;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                == 2080842698
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var309
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1713964307
                                                                                                                                        ^ var309
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var395 = 220057566
                                                                                                                                ^ var309;
                                                                                                                            throw new IOException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }

                                                                                                            while (true) {
                                                                                                                while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var309
                                                                                                                        )
                                                                                                                        != -667639712
                                                                                                                ) {
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var309
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        164274609
                                                                                                                            ^ var309
                                                                                                                    )) {
                                                                                                                    int var482 = 578261035
                                                                                                                        ^ var309;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var309
                                                                                                                            )
                                                                                                                            == -1019557565
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var309
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                1635179503
                                                                                                                                    ^ var309
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var482 = 1076745849
                                                                                                                            ^ var309;
                                                                                                                        throw new IOException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }

                                                                                                        do {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var309
                                                                                                                    )
                                                                                                                    != -922521637
                                                                                                            ) {
                                                                                                            }
                                                                                                        } while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var309
                                                                                                                )
                                                                                                                != (
                                                                                                                    1757512558
                                                                                                                        ^ var309
                                                                                                                )
                                                                                                        );

                                                                                                        int var430 = 1933866705
                                                                                                            ^ var309;
                                                                                                        throw new IOException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }

                                                                                                    while (true) {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var309
                                                                                                                )
                                                                                                                != 131122210
                                                                                                        ) {
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var309
                                                                                                            )
                                                                                                            == (
                                                                                                                1415137297
                                                                                                                    ^ var309
                                                                                                            )) {
                                                                                                            int var480 = 592807874
                                                                                                                ^ var309;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var309
                                                                                                                    )
                                                                                                                    == -1490767703
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var309
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1678836613
                                                                                                                            ^ var309
                                                                                                                    )) {
                                                                                                                var480 = 848931595
                                                                                                                    ^ var309;
                                                                                                                throw new IllegalAccessException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }

                                                                                                while (true) {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var309
                                                                                                            )
                                                                                                            != 237349160
                                                                                                    ) {
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var309
                                                                                                        )
                                                                                                        == (
                                                                                                            1362694238
                                                                                                                ^ var309
                                                                                                        )) {
                                                                                                        int var475 = 404615961
                                                                                                            ^ var309;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var309
                                                                                                                )
                                                                                                                == 1698794387
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var309
                                                                                                                )
                                                                                                                == (
                                                                                                                    1000962985
                                                                                                                        ^ var309
                                                                                                                )) {
                                                                                                            var475 = 1862214827
                                                                                                                ^ var309;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var309
                                                                                                                    )
                                                                                                                    == -1255622152
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var309
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        935895462
                                                                                                                            ^ var309
                                                                                                                    )) {
                                                                                                                var475 = 171210642
                                                                                                                    ^ var309;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var309
                                                                                                                        )
                                                                                                                        == 507494169
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var309
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            290161801
                                                                                                                                ^ var309
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var475 = 668020836
                                                                                                                        ^ var309;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var309
                                                                                                                            )
                                                                                                                            == -5161277
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var309
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                282716173
                                                                                                                                    ^ var309
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var475 = 177807985
                                                                                                                            ^ var309;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var309
                                                                                                        )
                                                                                                        != -899061311
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var309
                                                                                                    )
                                                                                                    == (
                                                                                                        530319506
                                                                                                            ^ var309
                                                                                                    )) {
                                                                                                    int var469 = 1531896204
                                                                                                        ^ var309;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var309
                                                                                                            )
                                                                                                            == 596783209
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var309
                                                                                                            )
                                                                                                            == (
                                                                                                                1402257260
                                                                                                                    ^ var309
                                                                                                            )) {
                                                                                                        var469 = 1148824624
                                                                                                            ^ var309;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var309
                                                                                                                )
                                                                                                                == 2019279497
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var309
                                                                                                                )
                                                                                                                == (
                                                                                                                    1051185562
                                                                                                                        ^ var309
                                                                                                                )) {
                                                                                                            var469 = 1461226560
                                                                                                                ^ var309;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var309
                                                                                                                    )
                                                                                                                    == -734579493
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var309
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1716184635
                                                                                                                            ^ var309
                                                                                                                    )) {
                                                                                                                var469 = 2132557938
                                                                                                                    ^ var309;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var309
                                                                                                                        )
                                                                                                                        == -483138719
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var309
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            397164508
                                                                                                                                ^ var309
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var469 = 329528339
                                                                                                                        ^ var309;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var309
                                                                                                                            )
                                                                                                                            == 1204764659
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var309
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                557518079
                                                                                                                                    ^ var309
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var469 = 1366275448
                                                                                                                            ^ var309;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        while (true) {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var309
                                                                                                    )
                                                                                                    != -1128506367
                                                                                            ) {
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var309
                                                                                                )
                                                                                                == (2007325233 ^ var309)
                                                                                                )
                                                                                             {
                                                                                                int var431 = 364372242
                                                                                                    ^ var309;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var309
                                                                                                        )
                                                                                                        == 276350656
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var309
                                                                                                        )
                                                                                                        == (
                                                                                                            1230611682
                                                                                                                ^ var309
                                                                                                        )) {
                                                                                                    var431 = 1369527893
                                                                                                        ^ var309;
                                                                                                    throw new IOException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var309
                                                                                                )
                                                                                                != -854753222
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var309
                                                                                            )
                                                                                            == (1910573960 ^ var309)) {
                                                                                            int var462 = 1420588383
                                                                                                ^ var309;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var309
                                                                                                    )
                                                                                                    == 1618274666
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var309
                                                                                                    )
                                                                                                    == (
                                                                                                        760397606
                                                                                                            ^ var309
                                                                                                    )) {
                                                                                                var462 = 193367589
                                                                                                    ^ var309;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var309
                                                                                            )
                                                                                            != -806144805
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var309
                                                                                        )
                                                                                        == (1076419699 ^ var309)) {
                                                                                        int var464 = 1368454782
                                                                                            ^ var309;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var309
                                                                                                )
                                                                                                == -462867702
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var309
                                                                                                )
                                                                                                == (1527178396 ^ var309)
                                                                                            )
                                                                                         {
                                                                                            var464 = 828941743 ^ var309;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var309
                                                                                                    )
                                                                                                    == 1472392281
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var309
                                                                                                    )
                                                                                                    == (
                                                                                                        266666613
                                                                                                            ^ var309
                                                                                                    )) {
                                                                                                var464 = 247510459
                                                                                                    ^ var309;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var309
                                                                                                        )
                                                                                                        == 724781386
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var309
                                                                                                        )
                                                                                                        == (
                                                                                                            1717417827
                                                                                                                ^ var309
                                                                                                        )) {
                                                                                                    var464 = 1866222028
                                                                                                        ^ var309;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var309
                                                                                                            )
                                                                                                            == 1705961643
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var309
                                                                                                            )
                                                                                                            == (
                                                                                                                140771941
                                                                                                                    ^ var309
                                                                                                            )) {
                                                                                                        var464 = 1597116099
                                                                                                            ^ var309;
                                                                                                        throw new IllegalAccessException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }

                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var309
                                                                                        )
                                                                                        != 891737507
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var309
                                                                                    )
                                                                                    == (621719325 ^ var309)) {
                                                                                    int var457 = 841560081 ^ var309;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var309
                                                                                            )
                                                                                            == 1204175177
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var309
                                                                                            )
                                                                                            == (338684207 ^ var309)) {
                                                                                        var457 = 1387378552 ^ var309;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var309
                                                                                                )
                                                                                                == 43553378
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var309
                                                                                                )
                                                                                                == (1580102114 ^ var309)
                                                                                            )
                                                                                         {
                                                                                            var457 = 73611863 ^ var309;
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
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var309
                                                                                    )
                                                                                    != -1939315125
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var309
                                                                                )
                                                                                == (1093197211 ^ var309)) {
                                                                                int var442 = 1175357343 ^ var309;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var309
                                                                                        )
                                                                                        == -2025681653
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var309
                                                                                        )
                                                                                        == (1568672877 ^ var309)) {
                                                                                    var442 = 74229714 ^ var309;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var309
                                                                                            )
                                                                                            == -946606112
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var309
                                                                                            )
                                                                                            == (1050287996 ^ var309)) {
                                                                                        var442 = 915277544 ^ var309;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var309
                                                                                                )
                                                                                                == 1067640155
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var309
                                                                                                )
                                                                                                == (769380522 ^ var309)
                                                                                            )
                                                                                         {
                                                                                            var442 = 59134161 ^ var309;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var309
                                                                                                    )
                                                                                                    == -1618990544
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var309
                                                                                                    )
                                                                                                    == (
                                                                                                        939700427
                                                                                                            ^ var309
                                                                                                    )) {
                                                                                                var442 = 233519357
                                                                                                    ^ var309;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var309
                                                                                                        )
                                                                                                        == -790216551
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var309
                                                                                                        )
                                                                                                        == (
                                                                                                            1754354790
                                                                                                                ^ var309
                                                                                                        )) {
                                                                                                    var442 = 1020104331
                                                                                                        ^ var309;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var309
                                                                                                            )
                                                                                                            == 1205377112
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var309
                                                                                                            )
                                                                                                            == (
                                                                                                                1813911432
                                                                                                                    ^ var309
                                                                                                            )) {
                                                                                                        var442 = 999642152
                                                                                                            ^ var309;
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

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                                != 495303664
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                            == (198661951 ^ var309)) {
                                                                            int var440 = 63997305 ^ var309;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var309
                                                                                    )
                                                                                    == -301514637
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var309
                                                                                    )
                                                                                    == (1003222395 ^ var309)) {
                                                                                var440 = 1391265653 ^ var309;
                                                                                throw new IOException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                            != 1088585056
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                        != (637769862 ^ var309)
                                                                );

                                                                int var438 = 1856248267 ^ var309;
                                                                throw new IOException("double");
                                                            }

                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                        != 1435043363
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                    != (1920678143 ^ var309)
                                                            );

                                                            int var437 = 2037399470 ^ var309;
                                                            throw new RuntimeException("double");
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                    != -1200637622
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                == (1761549912 ^ var309)) {
                                                                int var426 = 390008833 ^ var309;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                        == -977434093
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                        == (593332682 ^ var309)) {
                                                                    var426 = 155386925 ^ var309;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                            == -1985852494
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                            == (1315170885 ^ var309)) {
                                                                        var426 = 1400146524 ^ var309;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != -1188705200) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                            == (472842920 ^ var309)) {
                                                            int var422 = 1371942768 ^ var309;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == 139223665
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                    == (292711263 ^ var309)) {
                                                                var422 = 215742855 ^ var309;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                        == 8486328
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                        == (1390320650 ^ var309)) {
                                                                    var422 = 1383596900 ^ var309;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                            == 656433737
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                            == (1489499459 ^ var309)) {
                                                                        var422 = 928824757 ^ var309;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != -1747608263) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                        == (1424779898 ^ var309)) {
                                                        int var418 = 1689606608 ^ var309;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == 271666522
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                == (1586661026 ^ var309)) {
                                                            var418 = 963024904 ^ var309;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != 1688031722) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == (65340987 ^ var309)) {
                                                    int var416 = 281351916 ^ var309;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == -574139959
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                            == (448304387 ^ var309)) {
                                                        var416 = 2097010985 ^ var309;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != -324273054) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == (1938797998 ^ var309)) {
                                                int var412 = 2037754935 ^ var309;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == -2093236559
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                        == (1858625201 ^ var309)) {
                                                    var412 = 1237137844 ^ var309;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == 2136987313
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                            == (385930881 ^ var309)) {
                                                        var412 = 1686598458 ^ var309;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == 630874139
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309)
                                                                == (1824012720 ^ var309)) {
                                                            var412 = 1718721184 ^ var309;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != 1826918017) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == (1459300052 ^ var309)) {
                                            int var407 = 221065659 ^ var309;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == 865787793
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == (2052620676 ^ var309)) {
                                                var407 = 1047807318 ^ var309;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != 398120560) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != (958235323 ^ var309));

                                int var406 = 1304525060 ^ var309;
                                throw new IllegalAccessException("double");
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != -1943671319) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != (369250900 ^ var309));

                            int var394 = 1015463923 ^ var309;
                            throw new IOException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != 690269920) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == (1918460030 ^ var309)) {
                                int var402 = 642873400 ^ var309;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == -1426097477
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == (1217354215 ^ var309)) {
                                    var402 = 26260035 ^ var309;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != -1134443318) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != (769389060 ^ var309));

                    int var433 = 1213661509 ^ var309;
                    throw new IOException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != 1322112297) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == (1283219998 ^ var309)) {
                        int var449 = 1329260080 ^ var309;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == 298251440
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == (1403123515 ^ var309)) {
                            var449 = 1776706747 ^ var309;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == 1962265843
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == (300022302 ^ var309)) {
                                var449 = 135260429 ^ var309;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != 1350590216) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == (1359252631 ^ var309)) {
                    int var435 = 917428398 ^ var309;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == -2011875877
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) == (622833879 ^ var309)) {
                        var435 = 668534163 ^ var309;
                        throw new RuntimeException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != 158885826) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var309) != (752360195 ^ var309));

            int var10000 = 1513328073 ^ var309;
            throw new IOException("double");
        }
    }

    static {
        f1503[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1503[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(3804342481443315258L).nextInt();
        f1501 = -344372799 ^ var3;
    }

    public static String cmjijwezyc(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1279() {
        return new byte[]{
            66,
            97,
            61,
            87,
            51,
            4,
            30,
            73,
            5,
            35,
            101,
            16,
            96,
            19,
            13,
            9,
            11,
            7,
            113,
            28,
            37,
            69,
            64,
            111,
            87,
            65,
            65,
            52,
            84,
            8,
            54,
            74,
            76,
            69,
            13,
            15,
            69,
            87,
            20,
            115,
            20,
            13,
            71,
            63,
            77,
            72,
            81,
            91,
            68,
            56,
            42,
            34,
            62,
            52,
            101,
            9,
            114,
            66,
            13,
            2,
            56,
            91,
            63,
            113,
            7,
            29,
            86,
            40,
            83,
            113,
            71,
            93,
            28,
            91,
            88,
            123,
            59,
            17,
            25,
            70,
            55,
            39,
            21,
            101,
            66,
            2,
            107,
            104,
            86,
            20,
            34,
            20,
            74,
            35,
            49,
            45
        };
    }

    private static byte[] m1280() {
        return new byte[]{-119, -84, 13, 54, 0, 87, 40, 11, 53, 117, 87, 72, 86, 68, 63, 80, 61, 80};
    }

    private static byte[] m1281() {
        return new byte[]{-119, -84, 14, 55, 7, 88, 39, 11, 48, 100, 86, 85};
    }

    private static byte[] m1282() {
        return new byte[]{-115, -90, 5, 50, 1, 83, 40, 12, 53, 119, 84, 64, 88, 69, 63, 80, 61, 81};
    }

    private static byte[] m1283() {
        return new byte[]{-119, -87, 14, 42, 3, 88, 45, 18, 48, 98};
    }

    private static byte[] m1284() {
        return new byte[]{-114, -82, 8, 50, 5, 83, 47, 24, 52, 121, 87, 69, 85, 82};
    }

    private static byte[] m1285() {
        return new byte[]{-124, -82, 14, 57, 10, 81, 45, 15, 51, 120, 85, 75, 89, 78, 57, 85, 57, 86};
    }

    private static byte[] m1286() {
        return new byte[]{-120, -85, 14, 38, 2, 85, 39, 20, 61, 99};
    }

    private static byte[] m1287() {
        return new byte[]{-123, -88, 12, 50, 6, 88, 47, 13, 53, 111, 83, 82};
    }

    private static byte[] m1288() {
        return new byte[]{-115, -88, 5, 63, 1, 86, 41, 29, 50, 121, 83, 77, 88, 85};
    }

    private static byte[] m1289() {
        return new byte[]{-117, -86, 10, 35, 11, 81, 44, 15};
    }

    private static int m1290(int par0, int par1) {
        return par1 ^ par0;
    }
}
