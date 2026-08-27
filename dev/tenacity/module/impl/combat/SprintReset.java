package dev.tenacity.module.impl.combat;


import dev.tenacity.event.impl.player.AttackEvent;
import dev.tenacity.module.ModuleManager;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.combat.KillAura;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.EntityLivingBase;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class SprintReset extends Module {
    private ModeSetting f994;
    private NumberSetting f995;
    private int f996;
    private int f997;
    private static int f998;
    private transient int f999;
    private static String f1000 = ByteBuffer.wrap(m900()).asCharBuffer().toString();
    private static String[] f1001 = new String[15];

    public SprintReset() {
        super("SprintReset", Category.COMBAT, "Resets sprint on attack for extra knockback (port of Cryptix)");
        int var36 = 1738104062 ^ 92990573;
        
        String var2 = "SprintReset";
        Category var3 = Category.COMBAT;
        String var4 = "Resets sprint on attack for extra knockback (port of Cryptix)";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var36)) {
                case 235291663:
                    var36 = 1137495466 ^ var36;
                case 154681625:
                    var36 = 1500966917 ^ 857464607 ^ Integer.parseInt("1269977635");
                    this.f999 = 342758441 ^ f998;
                    var36 = m901(var36, 141678853);
                    var36 = 54973545 ^ var36;
                    SprintReset var11 = this;
                    String var18 = "Mode";
                    String var5 = "WTap/Legit";
                    byte var6 = 2;
                    String[] var28 = new String[var6];
                    byte var7 = 0;
                    String var8 = "WTap/Legit";
                    var28[var7] = var8;
                    byte var31 = 1;
                    String var32 = "Packet";
                    var28[var31] = var32;
                    ModeSetting var14 = new ModeSetting(var18, var5, var28);
                    var11.f994 = var14;
                    var36 = 291120107 ^ var36;
                    SprintReset var12 = this;
                    String var19 = "Delay";
                    double var22 = 5.0;
                    double var29 = 10.0;
                    double var33 = 1.0;
                    double var9 = 1.0;
                    NumberSetting var15 = new NumberSetting(var19, var22, var29, var33, var9);
                    var12.f995 = var15;
                    var36 = 754283595 ^ var36;
                    SprintReset var13 = this;
                    byte var16 = 2;
                    Setting[] var17 = new Setting[var16];
                    byte var20 = 0;
                    SprintReset var24 = this;
                    ModeSetting var25 = var24.f994;
                    var17[var20] = var25;
                    byte var21 = 1;
                    SprintReset var26 = this;
                    NumberSetting var27 = var26.f995;
                    var17[var21] = var27;
                    var13.addSettings(var17);
                    var36 = 1578194545 ^ var36;
                    return;
                case 1275198924:
                    break;
                case 1839237060:
                default:
                    throw new IllegalAccessException();
            }
        }
    }


    public void onAttackEvent(AttackEvent par0) {
        int var22 = 1851991007 ^ 2085046608 ^ 2131718865;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1767424755) {
            var22 = 1880851752 ^ var22;
            AttackEvent var2 = par0;
            EntityLivingBase var4 = var2.getTargetEntity();
            if (var4 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -377164880) {
                    var22 = 622080760 ^ var22;
                    return;
                }
            } else {
                var22 = m901(var22, 701163266);
                SprintReset var5 = this;
                byte var6 = (byte)((var5.m898()) ? 1 : 0);
                if (var6 != (888830580 ^ var22)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1479289951) {
                        var22 = 1845469653 ^ var22;
                        return;
                    }
                } else {
                    label108:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                            case 111507898:
                                var22 ^= 1060347916;
                            case 1773060799:
                                SprintReset var7 = this;
                                int var12 = var7.f997;
                                byte var3 = (byte)(197778041 ^ var22);
                                int var13 = var12 + var3;
                                var7.f997 = var13;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1582224320) {
                                    var22 = 1250022494 ^ var22;
                                    SprintReset var8 = this;
                                    int var9 = var8.f997;
                                    SprintReset var14 = this;
                                    NumberSetting var15 = var14.f995;
                                    Double var16 = var15.getValue();
                                    int var17 = var16.intValue();
                                    if (var9 >= var17) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 171995442) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 171995442) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1866295178 ^ var22));

                                            int var35 = 1785917911 ^ var22;
                                            throw new IllegalAccessException("double");
                                        }

                                        var22 = 495739539 ^ var22;
                                        SprintReset var10 = this;
                                        byte var18 = (byte)(1556376757 ^ var22);
                                        var10.f997 = var18;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -433887830) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -433887830) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (937871812 ^ var22));

                                            int var34 = 1503091177 ^ var22;
                                            throw new IllegalAccessException("double");
                                        }

                                        var22 = 802981960 ^ var22;
                                        SprintReset var11 = this;
                                        byte var19 = (byte)(1931011324 ^ var22);
                                        var11.f996 = var19;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1731778581) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1731778581) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1132545084 ^ var22));

                                            int var33 = 1394779832 ^ var22;
                                            throw new IllegalAccessException("double");
                                        }

                                        var22 = 960379464 ^ var22;
                                    } else {
                                        var22 = 191811731 ^ var22;
                                    }

                                    return;
                                }
                                break label108;
                            case 1390481292:
                                break;
                            case 2000854074:
                            default:
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1362556330) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (880726970 ^ var22)) {
                                        int var31 = 653077380 ^ var22;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1054507919
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1033692506 ^ var22)) {
                                            var31 = 1776152384 ^ var22;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1582224320) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1415680884 ^ var22)) {
                    int var36 = 1432840605 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -377164880
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1436634203 ^ var22)) {
                        var36 = 415569407 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1479289951
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (514231247 ^ var22)) {
                            var36 = 363304306 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -936452854
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (551647066 ^ var22)) {
                                var36 = 1625116255 ^ var22;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1767424755) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (515376526 ^ var22));

            int var10000 = 1944392184 ^ var22;
            throw new IllegalAccessException("double");
        }
    }


    public void onMotionEvent(Location par0) {
        int var53;
        label432: {
            label437: {
                label398: {
                    label397: {
                        label396: {
                            label395: {
                                var53 = 1596583003 ^ 1651442987 ^ 2131718865;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 307027210) {
                                    var53 ^= 208497848;
                                    Location var2 = par0;
                                    byte var5 = var2.isPre();
                                    if (var5 == (1311045401 ^ var53)) {
                                        var53 = m901(var53, 1745021195);
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1898428618) {
                                        break label395;
                                    }

                                    var53 = 1201009809 ^ var53;
                                    Minecraft var6 = mc;
                                    EntityPlayerSP var7 = var6.thePlayer;
                                    if (var7 == null) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1300765760) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1300765760) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != (456292015 ^ var53));

                                            int var83 = 162160126 ^ var53;
                                            throw new RuntimeException("double");
                                        }

                                        var53 = 798432666 ^ var53;
                                        return;
                                    }

                                    label391:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var53)) {
                                            case 46595942:
                                                var53 ^= 1106869996;
                                            case 628590182:
                                                break label391;
                                            case 1197032737:
                                            default:
                                                break label396;
                                            case 1700636586:
                                        }
                                    }

                                    SprintReset var8 = this;
                                    SprintReset var3 = this;
                                    ModeSetting var30 = var3.f994;
                                    String var31 = var30.getMode();
                                    var8.setSuffix(var31);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1111747362) {
                                        break label397;
                                    }

                                    var53 = 387489199 ^ var53;
                                    SprintReset var9 = this;
                                    int var10 = var9.f996;
                                    if (var10 == (1599135947 ^ var53)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -91814310) {
                                            var53 = 540607851 ^ var53;
                                            return;
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -91814310) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != (34787960 ^ var53));

                                        int var80 = 2054532261 ^ var53;
                                        throw new IOException("double");
                                    }

                                    var53 = m901(var53, 901560957);
                                    SprintReset var11 = this;
                                    ModeSetting var12 = var11.f994;
                                    String var32 = pqplxljlqp(m899(), var53);
                                    byte var13 = (byte)((var12.is(var32)) ? 1 : 0);
                                    if (var13 != (1793874614 ^ var53)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1466095027) {
                                            break label398;
                                        }

                                        var53 = 1819635815 ^ var53;
                                        SprintReset var14 = this;
                                        int var15 = var14.f996;
                                        int var49 = var15 ^ var53;
                                        label367:
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                            case 103784122:
                                                label365:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var53)) {
                                                        case 103784122:
                                                            var53 ^= 717330901;
                                                        case 282393210:
                                                            break label365;
                                                        case 648130774:
                                                        default:
                                                            break label397;
                                                        case 657247220:
                                                    }
                                                }

                                                Minecraft var20 = mc;
                                                GameSettings var21 = var20.gameSettings;
                                                KeyBinding var22 = var21.keyBindForward;
                                                byte var38 = (byte)(744010500 ^ var53);
                                                var22.pressed = (var38 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1657116705) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1657116705) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53)
                                                            == (281617893 ^ var53)) {
                                                            int var77 = 1807554770 ^ var53;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1378388497
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53)
                                                                    == (1083711806 ^ var53)) {
                                                                var77 = 381638283 ^ var53;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                var53 = 1911058481 ^ var53;
                                                SprintReset var23 = this;
                                                byte var39 = (byte)(1571865399 ^ var53);
                                                var23.f996 = var39;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -309978710) {
                                                    break label395;
                                                }

                                                var53 = 1940666608 ^ var53;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1894243881) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1894243881) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var53)
                                                            != (2132777395 ^ var53)
                                                    );

                                                    int var76 = 757545944 ^ var53;
                                                    throw new IOException("double");
                                                }

                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var53)) {
                                                        case 156764625:
                                                            var53 ^= 890960846;
                                                        case 526182319:
                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var53)
                                                                    != 73120531) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var51) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var53)) {
                                                                    case -667942824:
                                                                        var53 = 1151769779 ^ var53;
                                                                        break;
                                                                    case -110541870:
                                                                        var53 = 9286850 ^ var53;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -50010686) {
                                                                break label396;
                                                            }

                                                            var53 = 1616329640 ^ var53;
                                                            break label367;
                                                        case 1102137611:
                                                            break;
                                                        case 1817745587:
                                                        default:
                                                            break label398;
                                                    }
                                                }
                                            case 103784124:
                                                label358:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var53)) {
                                                        case 12484216:
                                                            break;
                                                        case 86756925:
                                                        default:
                                                            break label437;
                                                        case 103784122:
                                                            var53 ^= 801403632;
                                                        case 1076510875:
                                                            break label358;
                                                    }
                                                }

                                                Minecraft var16 = mc;
                                                GameSettings var17 = var16.gameSettings;
                                                KeyBinding var18 = var17.keyBindForward;
                                                Minecraft var33 = mc;
                                                GameSettings var34 = var33.gameSettings;
                                                KeyBinding var35 = var34.keyBindForward;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1256898825) {
                                                    break label432;
                                                }

                                                var53 ^= 1415997948;
                                                boolean var36 = GameSettings.isKeyDown(var35);
                                                var18.pressed = var36;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -371618069) {
                                                    break label432;
                                                }

                                                var53 = 2033273542 ^ var53;
                                                SprintReset var19 = this;
                                                byte var37 = (byte)(67795739 ^ var53);
                                                var19.f996 = var37;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 542365912) {
                                                    break label395;
                                                }

                                                var53 ^= 1006492683;
                                                break;
                                            default:
                                                var53 = m901(var53, 963546561);
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -4376447) {
                                            var53 = 364033618 ^ var53;

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var53) != 31849258) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var50) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var53)) {
                                                    case 781737338:
                                                        var53 = 1123465887 ^ var53;
                                                        break;
                                                    case 1378388497:
                                                        var53 = m901(var53, 761307250);
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 959285632) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var53)) {
                                                        case 112415032:
                                                            var53 = 258441545 ^ var53;
                                                            return;
                                                        case 405204653:
                                                            break;
                                                        case 1043820665:
                                                            return;
                                                        case 2033761738:
                                                        default:
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var53)
                                                                        != 1108444104
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var53)
                                                                    != (567502782 ^ var53)
                                                            );

                                                            int var73 = 1129842816 ^ var53;
                                                            throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                            break label437;
                                        }
                                        break label395;
                                    }

                                    var53 = 2039011132 ^ var53;
                                    SprintReset var24 = this;
                                    int var25 = var24.f996;
                                    byte var40 = (byte)(325356936 ^ var53);
                                    if (var25 <= var40) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -1692111792) {
                                            var53 = 44808381 ^ var53;
                                            Minecraft var27 = mc;
                                            EntityPlayerSP var28 = var27.thePlayer;
                                            byte var42 = (byte)(298792247 ^ var53);
                                            var28.setSprinting((var42 != 0));
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -1904629320) {
                                                break label397;
                                            }

                                            var53 = 1016192228 ^ var53;
                                            SprintReset var29 = this;
                                            int var43 = var29.f996;
                                            byte var4 = (byte)(761194962 ^ var53);
                                            int var44 = var43 + var4;
                                            var29.f996 = var44;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1794592409) {
                                                var53 = m901(var53, 1735012745);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var53) != 264644890) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var52) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var53)) {
                                                        case -1918071622:
                                                            var53 = 1798799118 ^ var53;
                                                            break;
                                                        case 1369883346:
                                                            var53 = 1890989763 ^ var53;
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -736660279) {
                                                    var53 = 851500768 ^ var53;
                                                    return;
                                                }
                                            }
                                        }
                                        break label395;
                                    }

                                    label375:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var53)) {
                                            case 93503839:
                                                var53 ^= 1914613850;
                                                break label375;
                                            case 163121742:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -667942824) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != (1229074555 ^ var53)
                                                );

                                                int var10000 = 1786732487 ^ var53;
                                                throw new IllegalAccessException("double");
                                            case 231410501:
                                                break label375;
                                            case 2133526654:
                                        }
                                    }

                                    SprintReset var26 = this;
                                    byte var41 = (byte)(1635401168 ^ var53);
                                    var26.f996 = var41;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 198307459) {
                                        var53 = 1765281193 ^ var53;
                                        return;
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 198307459) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (966302590 ^ var53)) {
                                        int var64 = 1330661746 ^ var53;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 307027210
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (816656241 ^ var53)) {
                                            var64 = 751518532 ^ var53;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -1692111792) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1181194125 ^ var53)) {
                                    int var84 = 847902773 ^ var53;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 781737338
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1037935509 ^ var53)) {
                                        var84 = 2079330572 ^ var53;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -4376447
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1679050490 ^ var53)) {
                                            var84 = 1933293569 ^ var53;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1794592409
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1352929889 ^ var53)) {
                                                var84 = 362365067 ^ var53;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -309978710
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (548226113 ^ var53)) {
                                                    var84 = 130107818 ^ var53;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1898428618
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53)
                                                            == (1062310835 ^ var53)) {
                                                        var84 = 1402103379 ^ var53;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 542365912
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53)
                                                                == (985161435 ^ var53)) {
                                                            var84 = 799302643 ^ var53;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 825290897
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53)
                                                                    == (310743721 ^ var53)) {
                                                                var84 = 1282475487 ^ var53;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53)
                                                                        == -736660279
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53)
                                                                        == (1097409892 ^ var53)) {
                                                                    var84 = 1688794925 ^ var53;
                                                                    throw new IOException();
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
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -50010686) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (654717868 ^ var53)) {
                                int var74 = 2045304944 ^ var53;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -110541870
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (857745574 ^ var53)) {
                                    var74 = 1550865924 ^ var53;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1111747362) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (275082124 ^ var53)) {
                            int var81 = 8792986 ^ var53;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -1904629320
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1274841047 ^ var53)) {
                                var81 = 1242819281 ^ var53;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 1466095027) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != (1447614336 ^ var53));

                int var79 = 185706637 ^ var53;
                throw new IllegalAccessException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != 959285632) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != (1164599380 ^ var53));

            int var72 = 1300332575 ^ var53;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) != -78697213) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (823787273 ^ var53)) {
                int var66 = 1872670331 ^ var53;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1256898825
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (495042930 ^ var53)) {
                    var66 = 1004576339 ^ var53;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -1918071622
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (1163656716 ^ var53)) {
                        var66 = 266460251 ^ var53;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == -371618069
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (596026766 ^ var53)) {
                            var66 = 1670447139 ^ var53;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 1369883346
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (674173696 ^ var53)) {
                                var66 = 421875993 ^ var53;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == 885610120
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var53) == (802377620 ^ var53)) {
                                    var66 = 13044552 ^ var53;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean m898() {
        int var16 = 1103577314 ^ 1146298671 ^ 2131718865;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -724002589) {
            var16 = 1550850258 ^ var16;
            Client var1 = Client.INSTANCE;
            ModuleManager var4 = var1.getModuleCollection();
            Class<KillAura> var2 = KillAura.class;
            Module var5 = var4.get(var2);
            KillAura var6 = (KillAura)var5;
            KillAura var3 = var6;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 928538225) {
                var16 ^= 204477426;
                KillAura var7 = var3;
                if (var7 == null) {
                    var16 = m901(var16, 1578552266);
                    return (((byte)(1959646198 ^ var16)) != 0);
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1457045985) {
                    var16 ^= 2007374026;
                    KillAura var8 = var3;
                    byte var9 = (byte)((var8.isEnabled()) ? 1 : 0);
                    if (var9 != (1568473334 ^ var16)) {
                        var16 = 914200018 ^ var16;
                        KillAura var10 = var3;
                        BooleanSetting var11 = var10.watchdogKeepSprint;
                        return var11.isEnabled();
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -337115214) {
                        var16 = 699454208 ^ var16;
                        return (((byte)(1959646198 ^ var16)) != 0);
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 928538225) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (657386137 ^ var16)) {
                    int var21 = 1078535977 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1457045985
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (651201780 ^ var16)) {
                        var21 = 1887038537 ^ var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -337115214
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1663186858 ^ var16)) {
                            var21 = 541318208 ^ var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1502699597
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (897720823 ^ var16)) {
                                var21 = 52238876 ^ var16;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1476700451) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1566853997 ^ var16)) {
                    int var10000 = 387736479 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -724002589
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (56305968 ^ var16)) {
                        var10000 = 1086386959 ^ var16;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var12 = 14644712 ^ 1503876368 ^ 2131718865;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 865767753) {
            var12 = 161989636 ^ var12;
            SprintReset var1 = this;
            byte var2 = (byte)(802461229 ^ var12);
            var1.f996 = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 2124722537) {
                var12 ^= 44158984;
                SprintReset var3 = this;
                byte var8 = (byte)(762660389 ^ var12);
                var3.f997 = var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1806315817) {
                    var12 = 1207595483 ^ var12;
                    Minecraft var4 = mc;
                    GameSettings var5 = var4.gameSettings;
                    KeyBinding var6 = var5.keyBindForward;
                    byte var9 = (byte)(1787770878 ^ var12);
                    var6.pressed = (var9 != 0);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1417265139) {
                        var12 = 528879888 ^ var12;
                        SprintReset var7 = this;
                        var7.onDisable();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1471596685) {
                            var12 = 438165451 ^ var12;
                            return;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1471596685) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (398696486 ^ var12));

                        int var21 = 1786081995 ^ var12;
                        throw new RuntimeException("double");
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1417265139) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (921157616 ^ var12));

                    int var20 = 2137559656 ^ var12;
                    throw new IOException("double");
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1806315817) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (220900477 ^ var12)) {
                    int var18 = 760667525 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 2124722537
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1376561129 ^ var12)) {
                        var18 = 1551166885 ^ var12;
                        throw new RuntimeException("double");
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 865767753) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1762644931 ^ var12)) {
                    int var10000 = 1669881854 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 2024261931
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1843390095 ^ var12)) {
                        var10000 = 422455216 ^ var12;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    static {
        f1001[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f1001[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f1001[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f1001[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f1001[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f1001[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f1001[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f1001[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f1001[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f1001[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f1001[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f1001[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f1001[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f1001[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f1001[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(5547705277369332307L).nextInt();
        f998 = -35085161 ^ var3;
    }

    public static String pqplxljlqp(byte[] par0, int par1) {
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
        String var29 = f1000;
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

    private static byte[] m899() {
        return new byte[]{0, 0, 0, 10, 0, 0, 0, 0};
    }

    private static byte[] m900() {
        return new byte[]{49, 96, 57, 103, 56, 86, 52, 70, 49, 27, 49, 123, 57, 86, 56, 80, 52, 95, 49, 64};
    }

    private static int m901(int par0, int par1) {
        return par0 ^ par1;
    }
}
