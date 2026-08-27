package dev.tenacity.module.impl.movement;


import dev.tenacity.module.ModuleManager;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.player.NoSlow;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.FoodStats;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class Sprint extends Module {
    private BooleanSetting f2075;
    private static int f2076;
    private transient int f2077;
    private static byte[] f2078 = m2108();
    private static String[] f2079 = new String[15];

    public Sprint() {
        super("Sprint", Category.MOVEMENT, "Sprints automatically");
        int var17 = 371187957 ^ 652266985;
        
        String var2 = "Sprint";
        Category var3 = Category.MOVEMENT;
        String var4 = "Sprints automatically";
        
        var17 = m2109(var17, 1173139634);
        var17 = 230297746 ^ 1894347375 ^ Integer.parseInt("138477395");
        this.f2077 = 1453989257 ^ f2076;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                case 47608978:
                    var17 ^= 2034211332;
                case 366036399:
                    var17 = 1049881231 ^ var17;
                    Sprint var6 = this;
                    String var11 = "Omni Sprint";
                    boolean var5 = false;
                    BooleanSetting var8 = new BooleanSetting(var11, var5);
                    var6.f2075 = var8;
                    var17 = 935308439 ^ var17;
                    Sprint var7 = this;
                    byte var9 = 1;
                    Setting[] var10 = new Setting[var9];
                    byte var12 = 0;
                    Sprint var13 = this;
                    BooleanSetting var14 = var13.f2075;
                    var10[var12] = var14;
                    var7.addSettings(var10);
                    var17 = 929638329 ^ var17;
                    return;
                case 456239394:
                    break;
                case 1341567348:
                default:
                    throw new RuntimeException();
            }
        }
    }


    public void onMotionEvent(Location par0) {
        int var47;
        label350: {
            label385: {
                label386: {
                    label387: {
                        label346: {
                            label392: {
                                label361: {
                                    var47 = 1622412034 ^ 484061256 ^ 28985266;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -291248189) {
                                        var47 ^= 267187977;
                                        Sprint var2 = this;
                                        BooleanSetting var5 = var2.f2075;
                                        byte var6 = (byte)((var5.isEnabled()) ? 1 : 0);
                                        if (var6 != (1916308465 ^ var47)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1849401461) {
                                                break label392;
                                            }

                                            var47 ^= 566295974;
                                            Minecraft var38 = mc;
                                            EntityPlayerSP var39 = var38.thePlayer;
                                            byte var44 = (byte)(1408792150 ^ var47);
                                            var39.setSprinting((var44 != 0));
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1614564678) {
                                                break label350;
                                            }

                                            label282:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                    case 45168304:
                                                        var47 ^= 79458816;
                                                        break label282;
                                                    case 552963341:
                                                    default:
                                                        break label361;
                                                    case 627539768:
                                                        break;
                                                    case 1971575263:
                                                        break label282;
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var47) != 152280876) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var48) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                                    case -1828963701:
                                                        var47 = m2109(var47, 1129375799);
                                                        break;
                                                    case -1172299078:
                                                        var47 ^= 1716218673;
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -2005173455) {
                                                var47 = 1677696443 ^ var47;
                                                return;
                                            }
                                            break label350;
                                        }

                                        var47 ^= 779125002;
                                        Minecraft var7 = mc;
                                        EntityPlayerSP var8 = var7.thePlayer;
                                        byte var9 = (byte)((var8.isUsingItem()) ? 1 : 0);
                                        if (var9 != (1548225275 ^ var47)) {
                                            label323:
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -499099686) {
                                                var47 = 1117241929 ^ var47;
                                                Client var13 = Client.INSTANCE;
                                                ModuleManager var14 = var13.getModuleCollection();
                                                Class<NoSlow> var40 = NoSlow.class;
                                                Module var15 = var14.getModule(var40);
                                                NoSlow var16 = (NoSlow)var15;
                                                NoSlow var4 = var16;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -151108208) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -151108208) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (476334395 ^ var47)
                                                    );

                                                    int var70 = 304887811 ^ var47;
                                                    throw new RuntimeException("double");
                                                }

                                                var47 = 421906514 ^ var47;
                                                Minecraft var17 = mc;
                                                EntityPlayerSP var18 = var17.thePlayer;
                                                float var19 = var18.moveForward;
                                                float var41 = 0.0F;
                                                float var76;
                                                int var20 = (var76 = var19 - var41) == 0.0F
                                                    ? 0
                                                    : (var76 < 0.0F ? -1 : 1);
                                                if (var20 > (133824736 ^ var47)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1070597888) {
                                                        break label323;
                                                    }

                                                    var47 ^= 1218454472;
                                                    NoSlow var21 = var4;
                                                    if (var21 != null) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 2060523842) {
                                                            break label392;
                                                        }

                                                        var47 ^= 1649625503;
                                                        NoSlow var22 = var4;
                                                        byte var23 = (byte)((var22.isEnabled()) ? 1 : 0);
                                                        if (var23 != (755591863 ^ var47)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1749767609) {
                                                                break label387;
                                                            }

                                                            var47 ^= 1350902550;
                                                            NoSlow var24 = var4;
                                                            byte var25 = (byte)((var24.isUsingAllowedNoSlowItem()) ? 1 : 0);
                                                            if (var25 != (2106345889 ^ var47)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                    != -329102069) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                                != -329102069
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                            != (1361274471 ^ var47)
                                                                    );

                                                                    int var57 = 1065700992 ^ var47;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var47 ^= 937051618;
                                                                Minecraft var26 = mc;
                                                                EntityPlayerSP var27 = var26.thePlayer;
                                                                byte var28 = (byte)((var27.isSneaking()) ? 1 : 0);
                                                                if (var28 == (1247153219 ^ var47)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                        != 1387291162) {
                                                                        break label386;
                                                                    }

                                                                    var47 ^= 871394267;
                                                                    Minecraft var29 = mc;
                                                                    EntityPlayerSP var30 = var29.thePlayer;
                                                                    byte var31 = (byte)((var30.isCollidedHorizontally) ? 1 : 0);
                                                                    if (var31 == (2040948632 ^ var47)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                            != -852280125) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var47
                                                                                        )
                                                                                        != -852280125
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                                    != (1972709786 ^ var47)
                                                                            );

                                                                            int var55 = 1370062045 ^ var47;
                                                                            throw new IOException("double");
                                                                        }

                                                                        var47 ^= 2087224163;
                                                                        Minecraft var32 = mc;
                                                                        EntityPlayerSP var33 = var32.thePlayer;
                                                                        FoodStats var34 = var33.getFoodStats();
                                                                        int var35 = var34.getFoodLevel();
                                                                        byte var42 = (byte)(97445117 ^ var47);
                                                                        if (var35 > var42) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                                != 779560920) {
                                                                                break label346;
                                                                            }

                                                                            var47 = 1187091644 ^ var47;
                                                                            Minecraft var36 = mc;
                                                                            EntityPlayerSP var37 = var36.thePlayer;
                                                                            byte var43 = (byte)(1125085254 ^ var47);
                                                                            var37.setSprinting((var43 != 0));
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                                != 410747450) {
                                                                                break label385;
                                                                            }

                                                                            var47 = 914706976 ^ var47;
                                                                        } else {
                                                                            var47 ^= 1883555484;
                                                                        }
                                                                    } else {
                                                                        label291:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var47
                                                                            )) {
                                                                                case 196219152:
                                                                                    var47 ^= 204228095;
                                                                                case 595395202:
                                                                                    break label291;
                                                                                case 761321808:
                                                                                default:
                                                                                    break label386;
                                                                                case 2071236160:
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    var47 = m2109(var47, 1071394340);
                                                                }
                                                            } else {
                                                                label301:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                                        case 54506283:
                                                                            var47 ^= 134638534;
                                                                            break label301;
                                                                        case 220894319:
                                                                        default:
                                                                            break label387;
                                                                        case 1786572142:
                                                                            break label301;
                                                                        case 2084109316:
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            label315:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                                    case 121770955:
                                                                        var47 ^= 1484998864;
                                                                    case 340566868:
                                                                        break label315;
                                                                    case 1087379718:
                                                                    default:
                                                                        break label346;
                                                                    case 1450642441:
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        label309:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                                case 163507015:
                                                                    var47 ^= 986710351;
                                                                    break label309;
                                                                case 376369422:
                                                                default:
                                                                    break label392;
                                                                case 712787612:
                                                                    break label309;
                                                                case 993528090:
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    label335:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                            case 125462312:
                                                                var47 ^= 1919951495;
                                                                break label335;
                                                            case 1205518657:
                                                                break;
                                                            case 1231009990:
                                                                break label335;
                                                            case 1928321625:
                                                            default:
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                            != 539938051
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                        != (1252812291 ^ var47)
                                                                );

                                                                int var10000 = 338687235 ^ var47;
                                                                throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1403972805) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                            case 62641965:
                                                                var47 ^= 294648775;
                                                            case 1899017504:
                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)
                                                                        != 30093731) {
                                                                        throw null;
                                                                    }

                                                                    throw new RuntimeException();
                                                                } catch (RuntimeException var49) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                                                        case -513797933:
                                                                            var47 = 1150867472 ^ var47;
                                                                            break;
                                                                        case 539938051:
                                                                            var47 = 1555104682 ^ var47;
                                                                            break;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                    == -978923439) {
                                                                    var47 = 1782851799 ^ var47;
                                                                    return;
                                                                }
                                                                break label385;
                                                            case 542336457:
                                                                break;
                                                            case 1986448504:
                                                            default:
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                            != -1752721686
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                        != (45290241 ^ var47)
                                                                );

                                                                int var60 = 2012549827 ^ var47;
                                                                throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                                break label361;
                                            }
                                        } else {
                                            var47 = m2109(var47, 1277783171);
                                            Minecraft var10 = mc;
                                            GameSettings var11 = var10.gameSettings;
                                            KeyBinding var12 = var11.keyBindSprint;
                                            byte var3 = (byte)(274818681 ^ var47);
                                            var12.pressed = (var3 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -2096417856) {
                                                var47 = 1116837029 ^ var47;
                                                return;
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -291248189) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (687635089 ^ var47)) {
                                            int var65 = 497698972 ^ var47;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1070597888
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1408776494 ^ var47)) {
                                                var65 = 726782241 ^ var47;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -2096417856
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (849991872 ^ var47)) {
                                                    var65 = 1449708051 ^ var47;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -499099686
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                            == (541473540 ^ var47)) {
                                                        var65 = 1258048272 ^ var47;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1172299078
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                == (877334368 ^ var47)) {
                                                            var65 = 889514542 ^ var47;
                                                            throw new IOException();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1403972805) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (521782284 ^ var47));

                                int var71 = 2044304182 ^ var47;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 2060523842) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1448824446 ^ var47)) {
                                    int var74 = 1113423947 ^ var47;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1849401461
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2133183907 ^ var47)) {
                                        var74 = 2014994800 ^ var47;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 779560920) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1420349872 ^ var47));

                        int var59 = 1310681457 ^ var47;
                        throw new IllegalAccessException("double");
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1749767609) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1596326946 ^ var47));

                    int var58 = 266240911 ^ var47;
                    throw new IllegalAccessException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1387291162) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1636414062 ^ var47));

                int var56 = 246455885 ^ var47;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1828963701) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (898779112 ^ var47)) {
                    int var61 = 645077974 ^ var47;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -978923439
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (149255063 ^ var47)) {
                        var61 = 898444572 ^ var47;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -513797933
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1985104692 ^ var47)) {
                            var61 = 1792343192 ^ var47;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 410747450
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2096850605 ^ var47)) {
                                var61 = 291396693 ^ var47;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -2005173455) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1282973026 ^ var47)) {
                int var72 = 1555192561 ^ var47;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1614564678
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (240504888 ^ var47)) {
                    var72 = 926296855 ^ var47;
                    throw new IOException("double");
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var11 = 884707630 ^ 655777907 ^ 28985266;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1866614920) {
            var11 = 503675041 ^ var11;
            Minecraft var1 = mc;
            EntityPlayerSP var3 = var1.thePlayer;
            byte var2 = (byte)(202559054 ^ var11);
            var3.setSprinting((var2 != 0));
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1620472432) {
                var11 = 1166184977 ^ var11;
                Minecraft var4 = mc;
                GameSettings var5 = var4.gameSettings;
                KeyBinding var6 = var5.keyBindSprint;
                byte var8 = (byte)(1234197599 ^ var11);
                var6.pressed = (var8 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1283646202) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1283646202) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1033866669 ^ var11));

                    int var18 = 927731853 ^ var11;
                    throw new RuntimeException("double");
                }

                var11 = 1422566522 ^ var11;
                Sprint var7 = this;
                var7.onDisable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -354959064) {
                    var11 = 1900542241 ^ var11;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -354959064) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (979881129 ^ var11)) {
                    int var15 = 394225515 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1625819171
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1278046726 ^ var11)) {
                        var15 = 78591257 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1620472432
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1103681402 ^ var11)) {
                            var15 = 128415824 ^ var11;
                            throw new IOException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1866614920) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (564968965 ^ var11));

            int var10000 = 853107547 ^ var11;
            throw new RuntimeException("double");
        }
    }

    static {
        f2079[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f2079[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f2079[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f2079[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f2079[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f2079[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f2079[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f2079[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f2079[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f2079[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f2079[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f2079[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f2079[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f2079[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f2079[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(-3199936253426246308L).nextInt();
        f2076 = -1585762588 ^ var3;
    }

    public static String gexxvvzvwv(byte[] par0, int par1) {
        int var2 = par1;
        String var8 = Integer.toString(var2);
        byte[] var9 = var8.getBytes();
        byte[] var6 = var9;
        byte var10 = 0;
        int var7 = var10;

        while (true) {
            int var11 = var7;
            byte[] var3 = par0;
            int var15 = var3.length;
            if (var11 >= var15) {
                byte[] var24 = par0;
                Charset var29 = StandardCharsets.UTF_16;
                return new String(var24, var29);
            }

            byte[] var12 = par0;
            int var16 = var7;
            byte var18 = var12[var16];
            byte[] var25 = var6;
            int var4 = var7;
            byte[] var5 = var6;
            int var33 = var5.length;
            int var30 = var4 % var33;
            byte var26 = var25[var30];
            int var19 = var18 ^ var26;
            byte var20 = (byte)var19;
            var12[var16] = var20;
            byte[] var13 = par0;
            int var17 = var7;
            byte var21 = var13[var17];
            byte[] var27 = f2078;
            int var31 = var7;
            byte[] var34 = f2078;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m2108() {
        return new byte[]{
            66,
            24,
            13,
            77,
            108,
            83,
            61,
            105,
            96,
            79,
            74,
            78,
            94,
            126,
            125,
            54,
            24,
            64,
            112,
            15,
            3,
            123,
            113,
            64,
            77,
            76,
            1,
            69,
            109,
            71,
            3,
            55,
            84,
            105,
            77,
            25,
            5,
            64,
            21,
            49,
            56,
            32,
            34,
            111,
            36,
            2,
            90,
            104,
            76,
            41,
            99,
            10,
            81,
            46,
            1,
            116,
            102,
            33,
            28,
            64,
            11,
            32,
            67,
            92,
            116,
            6,
            59,
            9,
            84,
            92,
            64,
            24,
            63,
            113,
            65,
            13,
            36,
            56,
            59,
            118
        };
    }

    private static int m2109(int par0, int par1) {
        return par0 ^ par1;
    }
}
