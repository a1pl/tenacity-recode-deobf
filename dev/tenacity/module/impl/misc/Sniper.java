package dev.tenacity.module.impl.misc;


import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.ui.notifications.NotificationType;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.misc.Multithreading;
import dev.tenacity.utils.player.ChatUtil;
import dev.tenacity.utils.server.ServerUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.event.impl.game.WorldEvent;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import dev.tenacity.module.settings.impl.StringSetting;
import com.mojang.authlib.GameProfile;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class Sniper extends Module {
    public StringSetting username;
    private ModeSetting f1617;
    private ModeSetting f1618;
    private ModeSetting f1619;
    private ModeSetting f1620;
    private NumberSetting f1621;
    private TimerUtil f1622;
    boolean reset;
    private static int f1623;
    private transient int f1624;
    private static String f1625 = ByteBuffer.wrap(m1435()).asCharBuffer().toString();
    private static String[] f1626 = new String[19];

    public Sniper() {
        super("Sniper", Category.MISC, "Joins new games until you join a game with the specified username in it.");
        int var106 = 708615986 ^ 1443775126;
        
        String var2 = "Sniper";
        Category var3 = Category.MISC;
        String var4 = "Joins new games until you join a game with the specified username in it.";
        
        var106 = m1436(var106, 2031707097);
        var106 = 2105684801 ^ 288438386 ^ Integer.parseInt("1771615566");
        this.f1624 = 1557611892 ^ f1623;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var106)) {
                case 81332158:
                    var106 ^= 1385078530;
                case 573286600:
                    var106 = 1684906536 ^ var106;
                    Sniper var11 = this;
                    String var45 = "Target";
                    StringSetting var26 = new StringSetting(var45);
                    var11.username = var26;
                    var106 = 849093241 ^ var106;
                    Sniper var12 = this;
                    String var46 = "Game Type";
                    String var5 = "Skywars";
                    byte var6 = 2;
                    String[] var74 = new String[var6];
                    byte var7 = 0;
                    String var8 = "Skywars";
                    var74[var7] = var8;
                    byte var83 = 1;
                    String var93 = "Bedwars";
                    var74[var83] = var93;
                    ModeSetting var27 = new ModeSetting(var46, var5, var74);
                    var12.f1617 = var27;
                    var106 = 1373066725 ^ var106;
                    Sniper var13 = this;
                    String var47 = "Skywars Mode";
                    String var57 = "Solo";
                    byte var75 = 2;
                    String[] var76 = new String[var75];
                    byte var84 = 0;
                    String var94 = "Solo";
                    var76[var84] = var94;
                    byte var85 = 1;
                    String var95 = "Doubles";
                    var76[var85] = var95;
                    ModeSetting var28 = new ModeSetting(var47, var57, var76);
                    var13.f1618 = var28;
                    var106 = 38442722 ^ var106;
                    Sniper var14 = this;
                    String var48 = "Skywars Type";
                    String var58 = "Normal";
                    byte var77 = 3;
                    String[] var78 = new String[var77];
                    byte var86 = 0;
                    String var96 = "Normal";
                    var78[var86] = var96;
                    byte var87 = 1;
                    String var97 = "Insane";
                    var78[var87] = var97;
                    byte var88 = 2;
                    String var98 = "Ranked";
                    var78[var88] = var98;
                    ModeSetting var29 = new ModeSetting(var48, var58, var78);
                    var14.f1619 = var29;
                    var106 = 972170005 ^ var106;
                    Sniper var15 = this;
                    String var49 = "Bedwars Mode";
                    String var59 = "Solo";
                    byte var79 = 4;
                    String[] var80 = new String[var79];
                    byte var89 = 0;
                    String var99 = "Solo";
                    var80[var89] = var99;
                    byte var90 = 1;
                    String var100 = "Doubles";
                    var80[var90] = var100;
                    byte var91 = 2;
                    String var101 = "Triples";
                    var80[var91] = var101;
                    byte var92 = 3;
                    String var102 = "Quads";
                    var80[var92] = var102;
                    ModeSetting var30 = new ModeSetting(var49, var59, var80);
                    var15.f1620 = var30;
                    var106 = 887488131 ^ var106;
                    Sniper var16 = this;
                    String var50 = "Join Delay";
                    double var60 = 3.0;
                    double var81 = 10.0;
                    double var103 = 2.0;
                    double var9 = 0.5;
                    NumberSetting var31 = new NumberSetting(var50, var60, var81, var103, var9);
                    var16.f1621 = var31;
                    var106 = 574157132 ^ var106;
                    Sniper var17 = this;
                    TimerUtil var32 = new TimerUtil();
                    var17.f1622 = var32;
                    var106 = 1275386195 ^ var106;
                    Sniper var18 = this;
                    boolean var33 = false;
                    var18.reset = var33;
                    var106 = 24930964 ^ var106;
                    Sniper var19 = this;
                    ModeSetting var20 = var19.f1618;
                    Sniper var34 = this;
                    ModeSetting var35 = var34.f1617;
                    Predicate var42 = par0 -> {
                        int var6x = 1203444050 ^ 556074909 ^ 801835296;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 1252573050) {
                            var6x = 150967953 ^ var6x;
                            ModeSetting var1x = par0;
                            String var2x = cjknehuxbr(m1413(), var6x);
                            return var1x.is(var2x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != 223611890) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (55852536 ^ var6x)) {
                                int var10000 = 48097815 ^ var6x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 1252573050
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (336962881 ^ var6x)) {
                                    var10000 = 421004379 ^ var6x;
                                    throw new IOException();
                                }
                            }
                        }
                    };
                    var20.addParent(var35, var42);
                    var106 = 1852680346 ^ var106;
                    Sniper var21 = this;
                    ModeSetting var22 = var21.f1619;
                    Sniper var36 = this;
                    ModeSetting var37 = var36.f1617;
                    Predicate var43 = par0 -> {
                        int var6x = 18680376 ^ 1820553555 ^ 801835296;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 313234010) {
                            var6x = 1773182100 ^ var6x;
                            ModeSetting var1x = par0;
                            String var2x = cjknehuxbr(m1412(), var6x);
                            return var1x.is(var2x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != 1596946169) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (430173050 ^ var6x)) {
                                int var10000 = 860761313 ^ var6x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 313234010
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1165278529 ^ var6x)) {
                                    var10000 = 712510861 ^ var6x;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    };
                    var22.addParent(var37, var43);
                    var106 = 1973517114 ^ var106;
                    Sniper var23 = this;
                    ModeSetting var24 = var23.f1620;
                    Sniper var38 = this;
                    ModeSetting var39 = var38.f1617;
                    Predicate var44 = par0 -> {
                        int var6x = 1872261058 ^ 1741254961 ^ 801835296;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 1020313241) {
                            var6x = 1120510961 ^ var6x;
                            ModeSetting var1x = par0;
                            String var2x = cjknehuxbr(m1411(), var6x);
                            return var1x.is(var2x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != 1020313241) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1377330231 ^ var6x)) {
                                int var10000 = 1673809690 ^ var6x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 714973459
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (476966804 ^ var6x)) {
                                    var10000 = 1472601258 ^ var6x;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    };
                    var24.addParent(var39, var44);
                    var106 = 1898806631 ^ var106;
                    Sniper var25 = this;
                    byte var40 = 6;
                    Setting[] var41 = new Setting[var40];
                    byte var51 = 0;
                    Sniper var62 = this;
                    StringSetting var63 = var62.username;
                    var41[var51] = var63;
                    byte var52 = 1;
                    Sniper var64 = this;
                    NumberSetting var65 = var64.f1621;
                    var41[var52] = var65;
                    byte var53 = 2;
                    Sniper var66 = this;
                    ModeSetting var67 = var66.f1617;
                    var41[var53] = var67;
                    byte var54 = 3;
                    Sniper var68 = this;
                    ModeSetting var69 = var68.f1618;
                    var41[var54] = var69;
                    byte var55 = 4;
                    Sniper var70 = this;
                    ModeSetting var71 = var70.f1619;
                    var41[var55] = var71;
                    byte var56 = 5;
                    Sniper var72 = this;
                    ModeSetting var73 = var72.f1620;
                    var41[var56] = var73;
                    var25.addSettings(var41);
                    var106 = 747914816 ^ var106;
                    return;
                case 420881213:
                    break;
                case 457091042:
                default:
                    throw new IllegalAccessException();
            }
        }
    }


    public void onMotionEvent(Location par0) {
        int var54 = 1183418694 ^ 1853635502 ^ 1931234388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -548407838) {
            label356: {
                label355: {
                    label408: {
                        label353: {
                            label409: {
                                var54 = 1395311463 ^ var54;
                                Location var2 = par0;
                                byte var9 = var2.isPre();
                                label342:
                                if (var9 != (147013083 ^ var54)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1176104664) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1176104664) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (921167272 ^ var54));

                                        int var101 = 1858780692 ^ var54;
                                        throw new IOException("double");
                                    }

                                    var54 = 355690560 ^ var54;
                                    byte var10 = (byte)((ServerUtils.isGeniuneHypixel()) ? 1 : 0);
                                    if (var10 != (502289819 ^ var54)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -276648744) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -276648744) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (1561570772 ^ var54));

                                            int var94 = 1572747612 ^ var54;
                                            throw new IOException("double");
                                        }

                                        var54 = 657890939 ^ var54;
                                        Minecraft var11 = mc;
                                        byte var12 = (byte)((var11.isSingleplayer()) ? 1 : 0);
                                        if (var12 == (986106848 ^ var54)) {
                                            label334:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var54)) {
                                                    case 31527364:
                                                        var54 ^= 656102120;
                                                        break label334;
                                                    case 764432925:
                                                    default:
                                                        break label353;
                                                    case 1378879721:
                                                        break label334;
                                                    case 2028819072:
                                                }
                                            }

                                            Minecraft var13 = mc;
                                            EntityPlayerSP var14 = var13.thePlayer;
                                            NetHandlerPlayClient var15 = var14.sendQueue;
                                            Collection var16 = var15.getPlayerInfoMap();
                                            Iterator var17 = var16.iterator();
                                            Iterator var6 = var17;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -286472128) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -286472128) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                        == (1611619382 ^ var54)) {
                                                        int var91 = 2125481971 ^ var54;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1810431952
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                                == (901958194 ^ var54)) {
                                                            var91 = 1042940377 ^ var54;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -2071511031
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                                    == (1817721815 ^ var54)) {
                                                                var91 = 745751760 ^ var54;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            var54 = 1674943290 ^ var54;

                                            while (true) {
                                                Iterator var18 = var6;
                                                byte var19 = (byte)((var18.hasNext()) ? 1 : 0);
                                                if (var19 == (2114454066 ^ var54)) {
                                                    var54 = m1436(var54, 1668400111);
                                                    Sniper var33 = this;
                                                    byte var34 = (byte)((var33.reset) ? 1 : 0);
                                                    if (var34 == (494518749 ^ var54)) {
                                                        var54 = 1280887988 ^ var54;
                                                        return;
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -338817304) {
                                                        break label409;
                                                    }

                                                    var54 = 1422496786 ^ var54;
                                                    Sniper var35 = this;
                                                    Runnable var36 = () -> {
                                                        int var5x = 1418749019 ^ 978829350 ^ 1931234388;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -287358648) {
                                                            var5x = 2094351567 ^ var5x;
                                                            Sniper var1 = this;
                                                            String var2x = var1.m1406();
                                                            ChatUtil.send(var2x);
                                                        } else {
                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x)
                                                                        != -287358648
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x)
                                                                    == (1886925157 ^ var5x)) {
                                                                    int var10000x = 343466042 ^ var5x;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x)
                                                                            == 141911859
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x)
                                                                            == (1632960899 ^ var5x)) {
                                                                        var10000x = 464706735 ^ var5x;
                                                                        throw new IllegalAccessException();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    };
                                                    Sniper var44 = this;
                                                    NumberSetting var45 = var44.f1621;
                                                    Double var46 = var45.getValue();
                                                    long var47 = var46.longValue();
                                                    TimeUnit var5 = TimeUnit.SECONDS;
                                                    ScheduledFuture var37 = Multithreading.schedule(var36, var47, var5);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1300409978) {
                                                        var54 = 449325204 ^ var54;
                                                        Sniper var38 = this;
                                                        byte var49 = (byte)(1400405339 ^ var54);
                                                        var38.reset = (var49 != 0);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1681659174) {
                                                            var54 = 39415858 ^ var54;
                                                            return;
                                                        }
                                                        break label408;
                                                    }
                                                    break label342;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -264236653) {
                                                    break label409;
                                                }

                                                var54 = 1170526786 ^ var54;
                                                Iterator var20 = var6;
                                                Object var21 = var20.next();
                                                NetworkPlayerInfo var22 = (NetworkPlayerInfo)var21;
                                                NetworkPlayerInfo var7 = var22;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -563707007) {
                                                    break label355;
                                                }

                                                var54 = 82734110 ^ var54;
                                                NetworkPlayerInfo var23 = var7;
                                                GameProfile var24 = var23.getGameProfile();
                                                String var25 = var24.getName();
                                                if (var25 == null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -116006031) {
                                                        break label409;
                                                    }

                                                    var54 = 438958318 ^ var54;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 676996097) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 676996097
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                                != (653490632 ^ var54)
                                                        );

                                                        int var85 = 1047802540 ^ var54;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var54 = 1399103223 ^ var54;

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var54) != 91799849) {
                                                            throw null;
                                                        }

                                                        throw new IOException();
                                                    } catch (IOException var55) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var54)) {
                                                            case -2071511031:
                                                                var54 = 1255559731 ^ var54;
                                                                break;
                                                            case -1283533893:
                                                                var54 = 204038213 ^ var54;
                                                                break;
                                                            default:
                                                                throw new IllegalAccessException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -768224877) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                                        != -768224877
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                                    != (1384312468 ^ var54)
                                                            );

                                                            int var84 = 616824159 ^ var54;
                                                            throw new IOException("double");
                                                        }

                                                        var54 = 72267776 ^ var54;
                                                    }
                                                } else {
                                                    var54 = 1369864204 ^ var54;
                                                    NetworkPlayerInfo var26 = var7;
                                                    GameProfile var27 = var26.getGameProfile();
                                                    String var28 = var27.getName();
                                                    String var8 = var28;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1948656403) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1948656403
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                                != (876331498 ^ var54)
                                                        );

                                                        int var83 = 500275281 ^ var54;
                                                        throw new IOException("double");
                                                    }

                                                    var54 = 27277745 ^ var54;
                                                    String var29 = var8;
                                                    Sniper var3 = this;
                                                    StringSetting var41 = var3.username;
                                                    String var42 = var41.getString();
                                                    byte var30 = (byte)((var29.equalsIgnoreCase(var42)) ? 1 : 0);
                                                    if (var30 != (1864695251 ^ var54)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 2032660123) {
                                                            break label356;
                                                        }

                                                        var54 = 1455032079 ^ var54;
                                                        NotificationType var31 = NotificationType.SUCCESS;
                                                        String var43 = cjknehuxbr(m1416(), var54);
                                                        String var4 = cjknehuxbr(m1417(), var54);
                                                        NotificationManager.post(var31, var43, var4);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -856172831) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                                        != -856172831
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                                    != (1736061099 ^ var54)
                                                            );

                                                            int var80 = 1389444286 ^ var54;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var54 = 1149548020 ^ var54;
                                                        Sniper var32 = this;
                                                        var32.toggle();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -388859581) {
                                                            var54 = 879456496 ^ var54;
                                                            return;
                                                        }
                                                        break label355;
                                                    }

                                                    var54 = m1436(var54, 1888787325);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -41732752) {
                                                        break label408;
                                                    }

                                                    var54 = 221415080 ^ var54;

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var54) != 64848009) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var56) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var54)) {
                                                            case -1810431952:
                                                                var54 = 1969928800 ^ var54;
                                                                break;
                                                            case -1417632014:
                                                                var54 = 848842424 ^ var54;
                                                                break;
                                                            default:
                                                                throw new RuntimeException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1061344051) {
                                                            break label356;
                                                        }

                                                        var54 = 434133076 ^ var54;
                                                    }
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -701079807) {
                                            break label353;
                                        }

                                        var54 = 2064485027 ^ var54;
                                    } else {
                                        var54 = m1436(var54, 1547375832);
                                    }

                                    NotificationType var39 = NotificationType.WARNING;
                                    String var50 = cjknehuxbr(m1414(), var54);
                                    String var51 = cjknehuxbr(m1415(), var54);
                                    NotificationManager.post(var39, var50, var51);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 240781850) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 240781850) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (1509280134 ^ var54));

                                        int var100 = 1574244813 ^ var54;
                                        throw new RuntimeException("double");
                                    }

                                    var54 = 330659540 ^ var54;
                                    Sniper var40 = this;
                                    var40.toggleSilent();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1812874054) {
                                        var54 = 1161327665 ^ var54;
                                        return;
                                    }
                                    break label409;
                                } else {
                                    label349:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var54)) {
                                            case 16404251:
                                                var54 = 1507995826 ^ var54;
                                                return;
                                            case 98217623:
                                            default:
                                                break label349;
                                            case 450061468:
                                                return;
                                            case 1939837834:
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1300409978) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (1178837554 ^ var54));

                                int var88 = 95721507 ^ var54;
                                throw new IOException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -264236653) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1579113138 ^ var54)) {
                                    int var95 = 1692750473 ^ var54;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -116006031
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (701259732 ^ var54)) {
                                        var95 = 928703310 ^ var54;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1812874054
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (457194835 ^ var54)) {
                                            var95 = 695210719 ^ var54;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -338817304
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (630575540 ^ var54)) {
                                                var95 = 2073261246 ^ var54;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1267334850
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1882048446 ^ var54)
                                                    )
                                                 {
                                                    var95 = 772490931 ^ var54;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -701079807) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (1965569141 ^ var54));

                        int var79 = 661140671 ^ var54;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -41732752) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (704797404 ^ var54)) {
                            int var89 = 1559050025 ^ var54;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1681659174
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (579800311 ^ var54)) {
                                var89 = 1242445790 ^ var54;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -563707007) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (21188678 ^ var54)) {
                        int var86 = 522941163 ^ var54;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -388859581
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (462804654 ^ var54)) {
                            var86 = 1674164411 ^ var54;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1061344051) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (299383744 ^ var54)) {
                    int var81 = 35935912 ^ var54;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 2032660123
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (279813124 ^ var54)) {
                        var81 = 21677075 ^ var54;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -1283533893) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1867151235 ^ var54)) {
                    int var10000 = 1126725160 ^ var54;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1171120848
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (813188084 ^ var54)) {
                        var10000 = 1939762104 ^ var54;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -548407838
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1131457514 ^ var54)) {
                            var10000 = 1235582689 ^ var54;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1995936950
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (2083198487 ^ var54)) {
                                var10000 = 1120873169 ^ var54;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        int var8 = 114118537 ^ 1465959139 ^ 1931234388;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 361630193) {
            var8 ^= 401262987;
            WorldEvent var2 = par0;
            byte var4 = (byte)((var2 instanceof WorldEvent.Load) ? 1 : 0);
            if (var4 == (895158453 ^ var8)) {
                var8 = m1436(var8, 1662628595);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1428666967) {
                var8 ^= 1852024831;
                Sniper var5 = this;
                byte var3 = (byte)(1530441547 ^ var8);
                var5.reset = (var3 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -641369518) {
                    var8 = 226104588 ^ var8;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1307192782) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1498538337 ^ var8)) {
                int var10000 = 811774305 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1428666967
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1151802475 ^ var8)) {
                    var10000 = 957839404 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -641369518
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1394284027 ^ var8)) {
                        var10000 = 262338862 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 361630193
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (511567848 ^ var8)) {
                            var10000 = 356689766 ^ var8;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }
    }

    private String m1406() {
        int var100;
        label896: {
            label897: {
                label806: {
                    label875: {
                        label876: {
                            label898: {
                                label899: {
                                    label796: {
                                        label795: {
                                            label794: {
                                                label793: {
                                                    label836: {
                                                        var100 = 1614714308 ^ 140891336 ^ 1931234388;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -633836864) {
                                                            byte var4;
                                                            var100 = 802553522 ^ var100;
                                                            Sniper var1 = this;
                                                            ModeSetting var7 = var1.f1617;
                                                            String var8 = var7.getMode();
                                                            String var3 = var8;
                                                            byte var9 = (byte)(-882045931 ^ var100);
                                                            var4 = var9;
                                                            String var10 = var3;
                                                            int var11 = var10.hashCode();
                                                            int var92 = var11 ^ var100;
                                                            label789:
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var92)) {
                                                                case 68460403:
                                                                    label787:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var100
                                                                        )) {
                                                                            case 98339847:
                                                                                var100 ^= 1807175934;
                                                                            case 549067615:
                                                                                break label787;
                                                                            case 780219639:
                                                                                break;
                                                                            case 1238957637:
                                                                            default:
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var100
                                                                                            )
                                                                                            != 2114021218
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var100
                                                                                        )
                                                                                        != (663520705 ^ var100)
                                                                                );

                                                                                int var120 = 1053982477 ^ var100;
                                                                                throw new IOException("double");
                                                                        }
                                                                    }

                                                                    String var65 = var3;
                                                                    String var85 = cjknehuxbr(m1423(), var100);
                                                                    byte var66 = (byte)((var65.equals(var85)) ? 1 : 0);
                                                                    if (var66 != (1596302100 ^ var100)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                            != -114485086) {
                                                                            break label836;
                                                                        }

                                                                        var100 = 761171621 ^ var100;
                                                                        byte var67 = (byte)(1920675249 ^ var100);
                                                                        var4 = var67;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                            != -1814467189) {
                                                                            break label875;
                                                                        }

                                                                        var100 = m1436(var100, 760576550);

                                                                        try {
                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var100
                                                                                )
                                                                                != 141137562) {
                                                                                throw null;
                                                                            }

                                                                            throw new IOException();
                                                                        } catch (IOException var99) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var100
                                                                            )) {
                                                                                case -109921094:
                                                                                    var100 = 1553007350 ^ var100;
                                                                                    break;
                                                                                case 1979745881:
                                                                                    var100 = 763315626 ^ var100;
                                                                                    break;
                                                                                default:
                                                                                    throw new RuntimeException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                            != 502967048) {
                                                                            break label876;
                                                                        }

                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var100
                                                                            )) {
                                                                                case 58942389:
                                                                                    var100 ^= 202322731;
                                                                                case 1248435022:
                                                                                    break label789;
                                                                                case 1576000479:
                                                                                default:
                                                                                    break label898;
                                                                                case 2101689177:
                                                                            }
                                                                        }
                                                                    } else {
                                                                        var100 ^= 1351992670;
                                                                        break;
                                                                    }
                                                                case 232735692:
                                                                    var100 = m1436(var100, 1760459205);
                                                                    String var12 = var3;
                                                                    String var2 = cjknehuxbr(m1429(), var100);
                                                                    byte var13 = (byte)((var12.equals(var2)) ? 1 : 0);
                                                                    if (var13 != (1551665711 ^ var100)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                            != -471576198) {
                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var100
                                                                                        )
                                                                                        != -471576198
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    == (980297810 ^ var100)) {
                                                                                    int var10000 = 773561288 ^ var100;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var100
                                                                                            )
                                                                                            == -726964430
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var100
                                                                                            )
                                                                                            == (1069120032 ^ var100)) {
                                                                                        var10000 = 1327809067 ^ var100;
                                                                                        throw new IllegalAccessException(
                                                                                            "double"
                                                                                        );
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        var100 = 1046177130 ^ var100;
                                                                        byte var14 = (byte)(1646784324 ^ var100);
                                                                        var4 = var14;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                            != 289372715) {
                                                                            break label897;
                                                                        }

                                                                        var100 = 1838647567 ^ var100;
                                                                        break;
                                                                    } else {
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var100
                                                                            )) {
                                                                                case 53548999:
                                                                                    var100 ^= 1405938789;
                                                                                    break label789;
                                                                                case 205348820:
                                                                                default:
                                                                                    break label806;
                                                                                case 1591323435:
                                                                                    break label789;
                                                                                case 1962271112:
                                                                            }
                                                                        }
                                                                    }
                                                                default:
                                                                    var100 ^= 992122272;
                                                            }

                                                            byte var15 = var4;
                                                            var92 = var15 ^ var100;
                                                            label753:
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var92)) {
                                                                case 241551745:
                                                                    byte var87;
                                                                    var100 = m1436(var100, 387741178);
                                                                    Sniper var42 = this;
                                                                    ModeSetting var43 = var42.f1620;
                                                                    String var44 = var43.getMode();
                                                                    String var86 = var44;
                                                                    byte var45 = (byte)(-413930417 ^ var100);
                                                                    var87 = var45;
                                                                    String var46 = var86;
                                                                    int var47 = var46.hashCode();
                                                                    var92 = var47 ^ var100;
                                                                    label751:
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var92)) {
                                                                        case 95189877:
                                                                            label743:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var100
                                                                                )) {
                                                                                    case 265125513:
                                                                                        var100 ^= 1551412098;
                                                                                        break label743;
                                                                                    case 635166724:
                                                                                    default:
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var100
                                                                                                    )
                                                                                                    != 1001106488
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var100
                                                                                                )
                                                                                                != (1444332279 ^ var100)
                                                                                        );

                                                                                        int var147 = 1460690735
                                                                                            ^ var100;
                                                                                        throw new RuntimeException(
                                                                                            "double"
                                                                                        );
                                                                                    case 643886360:
                                                                                        break;
                                                                                    case 2117012234:
                                                                                        break label743;
                                                                                }
                                                                            }

                                                                            String var56 = var86;
                                                                            String var82 = cjknehuxbr(m1424(), var100);
                                                                            byte var57 = (byte)((var56.equals(var82)) ? 1 : 0);
                                                                            if (var57 != (1154791474 ^ var100)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != 648397202) {
                                                                                    break label796;
                                                                                }

                                                                                var100 = 1861619663 ^ var100;
                                                                                byte var58 = (byte)(706918399 ^ var100);
                                                                                var87 = var58;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != 1360379881) {
                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var100
                                                                                                )
                                                                                                != -983523968
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var100
                                                                                            )
                                                                                            == (821811789 ^ var100)) {
                                                                                            int var153 = 663498981
                                                                                                ^ var100;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var100
                                                                                                    )
                                                                                                    == 1360379881
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var100
                                                                                                    )
                                                                                                    == (
                                                                                                        577434278
                                                                                                            ^ var100
                                                                                                    )) {
                                                                                                var153 = 1680564400
                                                                                                    ^ var100;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var100
                                                                                                        )
                                                                                                        == -702402117
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var100
                                                                                                        )
                                                                                                        == (
                                                                                                            368689944
                                                                                                                ^ var100
                                                                                                        )) {
                                                                                                    var153 = 1912934988
                                                                                                        ^ var100;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var100
                                                                                                            )
                                                                                                            == 1979745881
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var100
                                                                                                            )
                                                                                                            == (
                                                                                                                1520328099
                                                                                                                    ^ var100
                                                                                                            )) {
                                                                                                        var153 = 504126169
                                                                                                            ^ var100;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var100
                                                                                                                )
                                                                                                                == 1470632346
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var100
                                                                                                                )
                                                                                                                == (
                                                                                                                    1542970343
                                                                                                                        ^ var100
                                                                                                                )) {
                                                                                                            var153 = 252245862
                                                                                                                ^ var100;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var100
                                                                                                                    )
                                                                                                                    == -1770131661
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var100
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        886650779
                                                                                                                            ^ var100
                                                                                                                    )) {
                                                                                                                var153 = 701683172
                                                                                                                    ^ var100;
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
                                                                                }

                                                                                var100 = 1357312458 ^ var100;

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var100
                                                                                        )
                                                                                        != 232534734) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                } catch (RuntimeException var93) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var100
                                                                                    )) {
                                                                                        case -1403908664:
                                                                                            var100 = 640758159 ^ var100;
                                                                                            break;
                                                                                        case -702402117:
                                                                                            var100 = 1233073665
                                                                                                ^ var100;
                                                                                            break;
                                                                                        default:
                                                                                            throw new IOException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != -1646558799) {
                                                                                    break label899;
                                                                                }

                                                                                var100 ^= 27222655;
                                                                                break;
                                                                            } else {
                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var100
                                                                                    )) {
                                                                                        case 89940020:
                                                                                            var100 ^= 1995483771;
                                                                                            break label751;
                                                                                        case 229505493:
                                                                                            break;
                                                                                        case 1228873495:
                                                                                            break label751;
                                                                                        case 1857744848:
                                                                                        default:
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var100
                                                                                                        )
                                                                                                        != 1819663058
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var100
                                                                                                    )
                                                                                                    != (
                                                                                                        1757518015
                                                                                                            ^ var100
                                                                                                    )
                                                                                            );

                                                                                            int var162 = 684536225
                                                                                                ^ var100;
                                                                                            throw new IOException(
                                                                                                "double"
                                                                                            );
                                                                                    }
                                                                                }
                                                                            }
                                                                        case 104862834:
                                                                            var100 = m1436(var100, 551624956);
                                                                            String var62 = var86;
                                                                            String var84 = cjknehuxbr(m1420(), var100);
                                                                            byte var63 = (byte)((var62.equals(var84)) ? 1 : 0);
                                                                            if (var63 != (944583500 ^ var100)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != -1033266591) {
                                                                                    break label899;
                                                                                }

                                                                                var100 ^= 1851375882;
                                                                                byte var64 = (byte)(1444213317 ^ var100);
                                                                                var87 = var64;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != -1331195342) {
                                                                                    break label898;
                                                                                }

                                                                                var100 ^= 1680924687;
                                                                            } else {
                                                                                var100 = m1436(var100, 174661893);
                                                                            }
                                                                            break;
                                                                        case 111118414:
                                                                            var100 = m1436(var100, 507299144);
                                                                            String var59 = var86;
                                                                            String var83 = cjknehuxbr(m1427(), var100);
                                                                            byte var60 = (byte)((var59.equals(var83)) ? 1 : 0);
                                                                            if (var60 != (110155512 ^ var100)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != 881244096) {
                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var100
                                                                                                )
                                                                                                != 428148520
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var100
                                                                                            )
                                                                                            == (1590779774 ^ var100)) {
                                                                                            int var144 = 1215808369
                                                                                                ^ var100;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var100
                                                                                                    )
                                                                                                    == 881244096
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var100
                                                                                                    )
                                                                                                    == (
                                                                                                        1882611436
                                                                                                            ^ var100
                                                                                                    )) {
                                                                                                var144 = 2119265798
                                                                                                    ^ var100;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                var100 = 273759190 ^ var100;
                                                                                byte var61 = (byte)(381807919 ^ var100);
                                                                                var87 = var61;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != -1240503952) {
                                                                                    break label899;
                                                                                }

                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var100
                                                                                    )) {
                                                                                        case 202878280:
                                                                                            var100 ^= 1692137979;
                                                                                        case 2015048786:
                                                                                            try {
                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var100
                                                                                                    )
                                                                                                    != 219347526) {
                                                                                                    throw null;
                                                                                                }

                                                                                                throw new IllegalAccessException();
                                                                                            } catch (IllegalAccessException var95) {
                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                    var100
                                                                                                )) {
                                                                                                    case -1865374037:
                                                                                                        var100 = m1436(
                                                                                                            var100,
                                                                                                            2124929016
                                                                                                        );
                                                                                                        break;
                                                                                                    case 973483515:
                                                                                                        var100 = m1436(
                                                                                                            var100,
                                                                                                            1811744402
                                                                                                        );
                                                                                                        break;
                                                                                                    default:
                                                                                                        throw new IOException(
                                                                                                            "Error in hash"
                                                                                                        );
                                                                                                }
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var100
                                                                                                )
                                                                                                != 1710102888) {
                                                                                                break label796;
                                                                                            }

                                                                                            var100 ^= 1050268004;
                                                                                            break label751;
                                                                                        case 682492458:
                                                                                        default:
                                                                                            break label876;
                                                                                        case 1399128122:
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                var100 = m1436(var100, 884262065);
                                                                                break;
                                                                            }
                                                                        case 260974178:
                                                                            var100 = m1436(var100, 587058805);
                                                                            String var48 = var86;
                                                                            String var81 = cjknehuxbr(m1422(), var100);
                                                                            byte var49 = (byte)((var48.equals(var81)) ? 1 : 0);
                                                                            if (var49 != (978443717 ^ var100)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != -762384855) {
                                                                                    break label875;
                                                                                }

                                                                                var100 = 994531843 ^ var100;
                                                                                byte var50 = (byte)(18253766 ^ var100);
                                                                                var87 = var50;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != 146030128) {
                                                                                    break label794;
                                                                                }

                                                                                label727:
                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var100
                                                                                    )) {
                                                                                        case 17112671:
                                                                                            var100 ^= 351561411;
                                                                                        case 968060318:
                                                                                            break label727;
                                                                                        case 2013765148:
                                                                                        default:
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var100
                                                                                                        )
                                                                                                        != -186200383
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var100
                                                                                                    )
                                                                                                    != (
                                                                                                        52917166
                                                                                                            ^ var100
                                                                                                    )
                                                                                            );

                                                                                            int var138 = 513408558
                                                                                                ^ var100;
                                                                                            throw new IOException(
                                                                                                "double"
                                                                                            );
                                                                                        case 2110511202:
                                                                                    }
                                                                                }

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var100
                                                                                        )
                                                                                        != 174556699) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                } catch (RuntimeException var94) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var100
                                                                                    )) {
                                                                                        case -1357445080:
                                                                                            var100 ^= 872687754;
                                                                                            break;
                                                                                        case 1313195184:
                                                                                            var100 ^= 674132249;
                                                                                            break;
                                                                                        default:
                                                                                            throw new IllegalAccessException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != 255216761) {
                                                                                    break label793;
                                                                                }

                                                                                var100 ^= 331537350;
                                                                            } else {
                                                                                var100 = m1436(var100, 141938572);
                                                                            }
                                                                            break;
                                                                        default:
                                                                            label750:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var100
                                                                                )) {
                                                                                    case 265125513:
                                                                                        var100 ^= 713556473;
                                                                                    case 760192376:
                                                                                        break label750;
                                                                                    case 1190646395:
                                                                                        break;
                                                                                    case 1291928796:
                                                                                    default:
                                                                                        break label836;
                                                                                }
                                                                            }
                                                                    }

                                                                    byte var51 = var87;
                                                                    var92 = var51 ^ var100;
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var92)) {
                                                                        case 19255625:
                                                                            var100 = m1436(var100, 1089187759);
                                                                            return cjknehuxbr(m1419(), var100);
                                                                        case 19255627:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var100
                                                                                )) {
                                                                                    case 19255625:
                                                                                        var100 ^= 1756462767;
                                                                                        return cjknehuxbr(
                                                                                            m1426(), var100
                                                                                        );
                                                                                    case 36622595:
                                                                                    default:
                                                                                        break label793;
                                                                                    case 544778212:
                                                                                        return cjknehuxbr(
                                                                                            m1426(), var100
                                                                                        );
                                                                                    case 935676330:
                                                                                }
                                                                            }
                                                                        case 19255631:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var100
                                                                                )) {
                                                                                    case 19255625:
                                                                                        var100 ^= 304630936;
                                                                                        return cjknehuxbr(
                                                                                            m1432(), var100
                                                                                        );
                                                                                    case 161217829:
                                                                                        return cjknehuxbr(
                                                                                            m1432(), var100
                                                                                        );
                                                                                    case 783463227:
                                                                                    default:
                                                                                        break label794;
                                                                                    case 1571974415:
                                                                                }
                                                                            }
                                                                        case 19255637:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var100
                                                                                )) {
                                                                                    case 19255625:
                                                                                        var100 ^= 1594927417;
                                                                                        return cjknehuxbr(
                                                                                            m1434(), var100
                                                                                        );
                                                                                    case 1060507222:
                                                                                        return cjknehuxbr(
                                                                                            m1434(), var100
                                                                                        );
                                                                                    case 1609997951:
                                                                                    default:
                                                                                        break label795;
                                                                                    case 1909237509:
                                                                                }
                                                                            }
                                                                        default:
                                                                            var100 = m1436(var100, 860454263);
                                                                            return cjknehuxbr(m1428(), var100);
                                                                    }
                                                                case 241551775:
                                                                    byte var6;
                                                                    var100 = 1817748334 ^ var100;
                                                                    Sniper var16 = this;
                                                                    ModeSetting var17 = var16.f1618;
                                                                    String var18 = var17.getMode();
                                                                    String var5 = var18;
                                                                    byte var19 = (byte)(-1676199205 ^ var100);
                                                                    var6 = var19;
                                                                    String var20 = var5;
                                                                    int var21 = var20.hashCode();
                                                                    var92 = var21 ^ var100;
                                                                    label764:
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var92)) {
                                                                        case 23200535:
                                                                            var100 = m1436(var100, 1128698596);
                                                                            String var22 = var5;
                                                                            String var68 = cjknehuxbr(m1431(), var100);
                                                                            byte var23 = (byte)((var22.equals(var68)) ? 1 : 0);
                                                                            if (var23 != (548296640 ^ var100)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != 91405825) {
                                                                                    break label806;
                                                                                }

                                                                                var100 ^= 2134289064;
                                                                                byte var24 = (byte)(1603861864 ^ var100);
                                                                                var6 = var24;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != -54006974) {
                                                                                    break label836;
                                                                                }

                                                                                var100 = m1436(var100, 303449650);

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var100
                                                                                        )
                                                                                        != 105170800) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new IOException();
                                                                                } catch (IOException var98) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var100
                                                                                    )) {
                                                                                        case -186200383:
                                                                                            var100 = 1858371310
                                                                                                ^ var100;
                                                                                            break;
                                                                                        case 1819663058:
                                                                                            var100 = 500571244 ^ var100;
                                                                                            break;
                                                                                        default:
                                                                                            throw new RuntimeException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != -2101003854) {
                                                                                    break label897;
                                                                                }

                                                                                var100 = 2124818737 ^ var100;
                                                                            } else {
                                                                                var100 ^= 240179655;
                                                                            }
                                                                            break;
                                                                        case 102011982:
                                                                            var100 = m1436(var100, 1155092725);
                                                                            String var39 = var5;
                                                                            String var80 = cjknehuxbr(m1430(), var100);
                                                                            byte var40 = (byte)((var39.equals(var80)) ? 1 : 0);
                                                                            if (var40 != (657561041 ^ var100)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != 965521033) {
                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var100
                                                                                                )
                                                                                                != 973483515
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var100
                                                                                            )
                                                                                            == (1110873356 ^ var100)) {
                                                                                            int var125 = 2011901975
                                                                                                ^ var100;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var100
                                                                                                    )
                                                                                                    == 965521033
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var100
                                                                                                    )
                                                                                                    == (
                                                                                                        328766997
                                                                                                            ^ var100
                                                                                                    )) {
                                                                                                var125 = 1601355868
                                                                                                    ^ var100;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                var100 = 246065241 ^ var100;
                                                                                byte var41 = (byte)(698039690 ^ var100);
                                                                                var6 = var41;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != 1289350209) {
                                                                                    break label875;
                                                                                }

                                                                                var100 = 124105615 ^ var100;
                                                                            } else {
                                                                                var100 = 164568022 ^ var100;
                                                                            }
                                                                            break;
                                                                        case 176395019:
                                                                            label762:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var100
                                                                                )) {
                                                                                    case 26385949:
                                                                                        var100 ^= 801333228;
                                                                                    case 711847538:
                                                                                        break label762;
                                                                                    case 740543010:
                                                                                    default:
                                                                                        break label753;
                                                                                    case 1195103693:
                                                                                }
                                                                            }

                                                                            String var36 = var5;
                                                                            String var79 = cjknehuxbr(m1425(), var100);
                                                                            byte var37 = (byte)((var36.equals(var79)) ? 1 : 0);
                                                                            if (var37 != (1277926088 ^ var100)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != 1633474114) {
                                                                                    break label875;
                                                                                }

                                                                                var100 = 1911074508 ^ var100;
                                                                                byte var38 = (byte)(1036203013 ^ var100);
                                                                                var6 = var38;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != -300310495) {
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var100
                                                                                                )
                                                                                                != -300310495
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var100
                                                                                            )
                                                                                            != (471214139 ^ var100)
                                                                                    );

                                                                                    int var124 = 201511112 ^ var100;
                                                                                    throw new IOException("double");
                                                                                }

                                                                                var100 = 1056150753 ^ var100;

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var100
                                                                                        )
                                                                                        != 50173414) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                } catch (RuntimeException var97) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var100
                                                                                    )) {
                                                                                        case 428148520:
                                                                                            var100 = 1757882507
                                                                                                ^ var100;
                                                                                            break;
                                                                                        case 1400137883:
                                                                                            var100 = m1436(
                                                                                                var100, 26805629
                                                                                            );
                                                                                            break;
                                                                                        default:
                                                                                            throw new RuntimeException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != 1606173555) {
                                                                                    break label793;
                                                                                }

                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var100
                                                                                    )) {
                                                                                        case 19919778:
                                                                                            var100 ^= 1158219369;
                                                                                        case 522560620:
                                                                                            break label764;
                                                                                        case 705247056:
                                                                                            break;
                                                                                        case 1046926162:
                                                                                        default:
                                                                                            break label896;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                var100 = 1658131663 ^ var100;
                                                                                break;
                                                                            }
                                                                        default:
                                                                            var100 = m1436(var100, 1293306659);
                                                                    }

                                                                    byte var25 = var6;
                                                                    var92 = var25 ^ var100;
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var92)) {
                                                                        case 185408979:
                                                                            var100 = m1436(var100, 1967051875);
                                                                            StringBuilder var32 = new StringBuilder();
                                                                            String var74 = cjknehuxbr(m1418(), var100);
                                                                            StringBuilder var33 = var32.append(var74);
                                                                            Sniper var75 = this;
                                                                            ModeSetting var76 = var75.f1619;
                                                                            String var77 = var76.getMode();
                                                                            String var78 = var77.toLowerCase();
                                                                            StringBuilder var34 = var33.append(var78);
                                                                            return var34.toString();
                                                                        case 185408981:
                                                                            var100 = 697039744 ^ var100;
                                                                            StringBuilder var26 = new StringBuilder();
                                                                            String var69 = cjknehuxbr(m1433(), var100);
                                                                            StringBuilder var27 = var26.append(var69);
                                                                            Sniper var70 = this;
                                                                            ModeSetting var71 = var70.f1619;
                                                                            String var72 = var71.getMode();
                                                                            String var73 = var72.toLowerCase();
                                                                            StringBuilder var28 = var27.append(var73);
                                                                            return var28.toString();
                                                                        case 185408983:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var100
                                                                                )) {
                                                                                    case 185408979:
                                                                                        var100 ^= 1678478388;
                                                                                        return cjknehuxbr(
                                                                                            m1421(), var100
                                                                                        );
                                                                                    case 388501759:
                                                                                    default:
                                                                                        break label899;
                                                                                    case 595404093:
                                                                                        return cjknehuxbr(
                                                                                            m1421(), var100
                                                                                        );
                                                                                    case 937968530:
                                                                                }
                                                                            }
                                                                        default:
                                                                            var100 = m1436(var100, 2144214609);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var100
                                                                                )
                                                                                == -1987804494) {
                                                                                var100 = 519093434 ^ var100;

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var100
                                                                                        )
                                                                                        != 176429257) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new IOException();
                                                                                } catch (IOException var96) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var100
                                                                                    )) {
                                                                                        case -623548325:
                                                                                            var100 = 298791037 ^ var100;
                                                                                            break;
                                                                                        case 2114021218:
                                                                                            var100 = 626373018 ^ var100;
                                                                                            break;
                                                                                        default:
                                                                                            throw new IllegalAccessException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    == 1420618675) {
                                                                                    var100 ^= 1811477064;
                                                                                    return cjknehuxbr(m1428(), var100);
                                                                                }
                                                                                break label896;
                                                                            }
                                                                            break label795;
                                                                    }
                                                                default:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var100
                                                                        )) {
                                                                            case 173439311:
                                                                                break;
                                                                            case 241551775:
                                                                                var100 ^= 249366900;
                                                                                return cjknehuxbr(m1428(), var100);
                                                                            case 842477103:
                                                                                return cjknehuxbr(m1428(), var100);
                                                                            case 851285703:
                                                                            default:
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var100
                                                                                            )
                                                                                            != -1357445080
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var100
                                                                                        )
                                                                                        != (198006072 ^ var100)
                                                                                );

                                                                                int var121 = 1533785385 ^ var100;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                        }
                                                                    }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1772477315
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                == (1976889845 ^ var100)) {
                                                                int var122 = 1792932330 ^ var100;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        == -633836864
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        == (422197462 ^ var100)) {
                                                                    var122 = 878272096 ^ var100;
                                                                    throw new IllegalAccessException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 2012508217) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                            == (465359887 ^ var100)) {
                                                            int var134 = 1291590627 ^ var100;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 2105750096
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                    == (1371994721 ^ var100)) {
                                                                var134 = 2077102785 ^ var100;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        == -114485086
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        == (1062834447 ^ var100)) {
                                                                    var134 = 660394441 ^ var100;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                            == -54006974
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                            == (1975421391 ^ var100)) {
                                                                        var134 = 2013068777 ^ var100;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1606173555) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                        == (2110227629 ^ var100)) {
                                                        int var167 = 1350466399 ^ var100;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 255216761
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                == (939340412 ^ var100)) {
                                                            var167 = 2045954887 ^ var100;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 146030128) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (348511499 ^ var100)) {
                                                    int var165 = 2113784199 ^ var100;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1860136375
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                            == (1620930184 ^ var100)) {
                                                        var165 = 2079101253 ^ var100;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 6485641) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1796133882 ^ var100)) {
                                                int var163 = 1960553085 ^ var100;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1987804494
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                        == (252065011 ^ var100)) {
                                                    var163 = 1803567134 ^ var100;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1710102888) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1515678391 ^ var100)) {
                                            int var159 = 1302537912 ^ var100;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 191592944
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (899930205 ^ var100)) {
                                                var159 = 766931091 ^ var100;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 648397202
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                        == (688283134 ^ var100)) {
                                                    var159 = 769650408 ^ var100;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1646558799) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1889575063 ^ var100)) {
                                        int var148 = 127516904 ^ var100;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1403908664
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (146425631 ^ var100)) {
                                            var148 = 1697794965 ^ var100;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1240503952
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1341902059 ^ var100)) {
                                                var148 = 237227835 ^ var100;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 524691747
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                        == (653753421 ^ var100)) {
                                                    var148 = 814661327 ^ var100;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1033266591
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                            == (576594688 ^ var100)) {
                                                        var148 = 2147369159 ^ var100;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1331195342) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != (1049295080 ^ var100));

                            int var146 = 1851254543 ^ var100;
                            throw new IllegalAccessException("double");
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 502967048) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != (2100847793 ^ var100));

                        int var143 = 2128308036 ^ var100;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1289350209) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (2067378036 ^ var100)) {
                            int var139 = 1759391776 ^ var100;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 1633474114
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (376615708 ^ var100)) {
                                var139 = 2083346199 ^ var100;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1814467189
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (893446684 ^ var100)) {
                                    var139 = 175661500 ^ var100;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -762384855
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (80730237 ^ var100)) {
                                        var139 = 65833092 ^ var100;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 91405825) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != (773544431 ^ var100));

                int var132 = 1706632507 ^ var100;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1313195184) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (2070290915 ^ var100)) {
                    int var127 = 779949366 ^ var100;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -109921094
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (646610139 ^ var100)) {
                        var127 = 418616963 ^ var100;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 289372715
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (419026441 ^ var100)) {
                            var127 = 724696217 ^ var100;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -2101003854
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (679556316 ^ var100)) {
                                var127 = 1699417253 ^ var100;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 1400137883
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1465630789 ^ var100)) {
                                    var127 = 1761839991 ^ var100;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1420618675) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != (1480282326 ^ var100));

        int var133 = 738696452 ^ var100;
        throw new IllegalAccessException("double");
    }

    static {
        f1626[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1626[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f1626[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f1626[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f1626[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f1626[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f1626[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f1626[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f1626[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f1626[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f1626[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1626[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1626[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f1626[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f1626[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f1626[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f1626[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f1626[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f1626[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-2913033215798582959L).nextInt();
        f1623 = -1775157366 ^ var3;
    }

    public static String cjknehuxbr(byte[] par0, int par1) {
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
        String var29 = f1625;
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
                byte[] var88 = var11;
                Charset var91 = StandardCharsets.UTF_16BE;
                return new String(var88, var91);
            }

            byte[] var34 = var11;
            int var67 = var12;
            byte var85 = var34[var67];
            byte[] var89 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var90 = var89[var92];
            int var86 = var85 ^ var90;
            byte var87 = (byte)var86;
            var34[var67] = var87;
            var12++;
        }
    }

    private static byte[] m1411() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, 0};
    }

    private static byte[] m1412() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, 7};
    }

    private static byte[] m1413() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, 14};
    }

    private static byte[] m1414() {
        return new byte[]{0, 0, 0, 5, 0, 0, 0, 21};
    }

    private static byte[] m1415() {
        return new byte[]{0, 0, 0, 42, 0, 0, 0, 26};
    }

    private static byte[] m1416() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, 68};
    }

    private static byte[] m1417() {
        return new byte[]{0, 0, 0, 13, 0, 0, 0, 75};
    }

    private static byte[] m1418() {
        return new byte[]{0, 0, 0, 11, 0, 0, 0, 88};
    }

    private static byte[] m1419() {
        return new byte[]{0, 0, 0, 23, 0, 0, 0, 99};
    }

    private static byte[] m1420() {
        return new byte[]{0, 0, 0, 5, 0, 0, 0, 122};
    }

    private static byte[] m1421() {
        return new byte[]{0, 0, 0, 19, 0, 0, 0, 127};
    }

    private static byte[] m1422() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, -110};
    }

    private static byte[] m1423() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, -106};
    }

    private static byte[] m1424() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, -99};
    }

    private static byte[] m1425() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, -92};
    }

    private static byte[] m1426() {
        return new byte[]{0, 0, 0, 23, 0, 0, 0, -85};
    }

    private static byte[] m1427() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, -62};
    }

    private static byte[] m1428() {
        return new byte[]{0, 0, 0, 2, 0, 0, 0, -55};
    }

    private static byte[] m1429() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, -53};
    }

    private static byte[] m1430() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, -46};
    }

    private static byte[] m1431() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, -40};
    }

    private static byte[] m1432() {
        return new byte[]{0, 0, 0, 23, 0, 0, 0, -36};
    }

    private static byte[] m1433() {
        return new byte[]{0, 0, 0, 12, 0, 0, 0, -13};
    }

    private static byte[] m1434() {
        return new byte[]{0, 0, 0, 24, 0, 0, 0, -1};
    }

    private static byte[] m1435() {
        return new byte[]{
            49,
            116,
            57,
            92,
            57,
            92,
            52,
            67,
            49,
            89,
            49,
            68,
            57,
            74,
            55,
            96,
            54,
            95,
            56,
            64,
            49,
            79,
            51,
            86,
            51,
            68,
            52,
            75,
            49,
            98,
            48,
            90,
            54,
            64,
            51,
            68,
            49,
            81,
            49,
            67,
            48,
            66,
            49,
            116,
            48,
            65,
            56,
            65,
            57,
            90,
            53,
            71,
            49,
            101,
            48,
            91,
            56,
            90,
            57,
            70,
            53,
            21,
            49,
            92,
            48,
            92,
            56,
            87,
            57,
            64,
            53,
            89,
            49,
            84,
            48,
            19,
            56,
            92,
            57,
            91,
            53,
            89,
            49,
            72,
            48,
            19,
            56,
            68,
            57,
            90,
            53,
            71,
            49,
            90,
            48,
            64,
            56,
            19,
            57,
            90,
            53,
            91,
            49,
            17,
            48,
            123,
            56,
            74,
            57,
            69,
            53,
            92,
            49,
            73,
            48,
            86,
            56,
            95,
            57,
            21,
            53,
            70,
            49,
            84,
            48,
            65,
            56,
            69,
            57,
            80,
            53,
            71,
            49,
            66,
            48,
            29,
            57,
            101,
            54,
            66,
            50,
            83,
            50,
            81,
            48,
            92,
            54,
            69,
            55,
            65,
            57,
            112,
            54,
            88,
            50,
            69,
            50,
            92,
            48,
            93,
            54,
            22,
            55,
            70,
            48,
            83,
            50,
            66,
            57,
            81,
            54,
            82,
            50,
            68,
            50,
            19,
            49,
            26,
            51,
            73,
            51,
            95,
            50,
            86,
            48,
            65,
            49,
            21,
            51,
            74,
            51,
            92,
            50,
            91,
            48,
            87,
            49,
            106,
            49,
            22,
            50,
            70,
            50,
            93,
            55,
            80,
            57,
            73,
            49,
            25,
            50,
            84,
            50,
            84,
            55,
            85,
            57,
            71,
            49,
            88,
            50,
            68,
            50,
            66,
            55,
            110,
            57,
            85,
            49,
            80,
            50,
            81,
            50,
            89,
            55,
            69,
            57,
            111,
            49,
            86,
            50,
            88,
            50,
            84,
            57,
            101,
            52,
            64,
            56,
            82,
            53,
            84,
            48,
            74,
            49,
            29,
            53,
            71,
            53,
            91,
            48,
            89,
            54,
            78,
            49,
            18,
            53,
            69,
            53,
            86,
            48,
            86,
            54,
            92,
            49,
            87,
            53,
            83,
            53,
            104,
            48,
            86,
            54,
            88,
            49,
            64,
            53,
            90,
            53,
            86,
            48,
            84,
            57,
            100,
            56,
            91,
            52,
            95,
            55,
            94,
            49,
            102,
            57,
            93,
            51,
            73,
            50,
            70,
            48,
            81,
            49,
            71,
            57,
            69,
            49,
            101,
            53,
            70,
            55,
            80,
            49,
            68,
            55,
            88,
            49,
            84,
            53,
            71,
            49,
            118,
            55,
            88,
            57,
            71,
            54,
            82,
            56,
            84,
            49,
            87,
            55,
            68,
            49,
            26,
            49,
            73,
            55,
            88,
            50,
            80,
            56,
            75,
            49,
            21,
            49,
            91,
            55,
            81,
            50,
            85,
            56,
            69,
            49,
            84,
            49,
            75,
            55,
            71,
            50,
            110,
            56,
            84,
            49,
            90,
            49,
            76,
            55,
            70,
            50,
            110,
            56,
            84,
            49,
            90,
            49,
            76,
            55,
            70,
            49,
            117,
            48,
            94,
            53,
            64,
            53,
            83,
            50,
            93,
            49,
            85,
            49,
            70,
            50,
            28,
            57,
            88,
            49,
            119,
            53,
            84,
            54,
            82,
            53,
            64,
            49,
            80,
            49,
            71,
            53,
            66,
            54,
            103,
            55,
            84,
            54,
            95,
            48,
            95,
            49,
            83,
            53,
            83,
            53,
            103,
            56,
            93,
            57,
            90,
            54,
            91,
            53,
            28,
            55,
            70,
            56,
            93,
            54,
            80,
            55,
            76,
            51,
            23,
            54,
            90,
            49,
            83,
            49,
            83,
            53,
            68,
            55,
            87,
            56,
            67,
            54,
            66,
            55,
            106,
            51,
            82,
            54,
            81,
            49,
            81,
            49,
            95,
            53,
            71,
            55,
            105,
            56,
            69,
            54,
            70,
            55,
            90,
            49,
            29,
            53,
            65,
            51,
            84,
            51,
            80,
            49,
            72,
            50,
            21,
            49,
            71,
            56,
            86,
            49,
            80,
            49,
            95,
            53,
            66,
            51,
            103,
            49,
            23,
            51,
            66,
            49,
            91,
            50,
            85,
            48,
            73,
            49,
            24,
            51,
            80,
            49,
            82,
            50,
            80,
            48,
            71,
            49,
            89,
            51,
            64,
            49,
            68,
            50,
            107,
            48,
            86,
            49,
            87,
            51,
            71,
            49,
            69,
            50,
            107,
            48,
            68,
            49,
            80,
            51,
            64,
            49,
            82,
            50,
            81
        };
    }

    private static int m1436(int par0, int par1) {
        return par1 ^ par0;
    }
}
