package dev.tenacity.module.impl.combat;


import dev.tenacity.utils.player.TargetUtils;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import org.lwjglx.input.Mouse;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class KnockbackDelay extends Module {
    private NumberSetting f772;
    private NumberSetting f773;
    private NumberSetting f774;
    private BooleanSetting f775;
    private BooleanSetting f776;
    private BooleanSetting f777;
    private PacketUtils.BlockHandle f778;
    private boolean f779;
    private static int f780;
    private transient int f781;
    private static byte[] f782 = m578();
    private static String[] f783 = new String[15];

    public KnockbackDelay() {
        super("Knockback Delay", Category.COMBAT, "Holds inbound knockback packets briefly (Raven BS port).");
        int var60 = 211142124 ^ 1561934737;
        
        String var2 = "Knockback Delay";
        Category var3 = Category.COMBAT;
        String var4 = "Holds inbound knockback packets briefly (Raven BS port).";
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var60)) {
                case 234978462:
                    var60 = 1321072567 ^ var60;
                case 1907757457:
                    var60 = 1738048758 ^ 541387753 ^ Integer.parseInt("1491953365");
                    this.f781 = 1460915626 ^ f780;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var60)) {
                            case 208608710:
                                var60 ^= 852570845;
                                break label25;
                            case 672129120:
                                break;
                            case 716412755:
                            default:
                                throw new IOException();
                            case 1946461007:
                                break label25;
                        }
                    }
                case 1362139951:
                    break;
                case 1866045501:
                default:
                    throw new IOException();
            }
        }

        var60 = 1360849545 ^ var60;
        KnockbackDelay var16 = this;
        byte var17 = 6;
        Setting[] var18 = new Setting[var17];
        byte var19 = 0;
        KnockbackDelay var5 = this;
        String var7 = "Distance to target";
        double var8 = 6.0;
        double var10 = 12.0;
        double var12 = 3.0;
        double var14 = 0.1;
        NumberSetting var6 = new NumberSetting(var7, var8, var10, var12, var14);
        var5.f772 = var6;
        var18[var19] = var6;
        byte var20 = 1;
        KnockbackDelay var25 = this;
        String var35 = "Chance";
        double var40 = 100.0;
        double var47 = 100.0;
        double var51 = 0.0;
        double var55 = 1.0;
        NumberSetting var30 = new NumberSetting(var35, var40, var47, var51, var55);
        var25.f773 = var30;
        var18[var20] = var30;
        byte var21 = 2;
        KnockbackDelay var26 = this;
        String var36 = "Maximum delay";
        double var42 = 200.0;
        double var49 = 1000.0;
        double var53 = 50.0;
        double var57 = 10.0;
        NumberSetting var31 = new NumberSetting(var36, var42, var49, var53, var57);
        var26.f774 = var31;
        var18[var21] = var31;
        byte var22 = 3;
        KnockbackDelay var27 = this;
        String var37 = "In air";
        boolean var44 = true;
        BooleanSetting var32 = new BooleanSetting(var37, var44);
        var27.f775 = var32;
        var18[var22] = var32;
        byte var23 = 4;
        KnockbackDelay var28 = this;
        String var38 = "Looking at player";
        boolean var45 = false;
        BooleanSetting var33 = new BooleanSetting(var38, var45);
        var28.f776 = var33;
        var18[var23] = var33;
        byte var24 = 5;
        KnockbackDelay var29 = this;
        String var39 = "Require Left mouse";
        boolean var46 = false;
        BooleanSetting var34 = new BooleanSetting(var39, var46);
        var29.f777 = var34;
        var18[var24] = var34;
        var16.addSettings(var18);
        var60 = 1874542743 ^ var60;
    }

    @Override
    public String getSuffix() {
        int var14 = 1951562832 ^ 1253086521 ^ 964754833;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 990947264) {
            var14 = 1158200684 ^ var14;
            StringBuilder var1 = new StringBuilder();
            KnockbackDelay var5 = this;
            NumberSetting var6 = var5.f774;
            Double var7 = var6.getValue();
            double var8 = var7;
            int var10 = (int)var8;
            StringBuilder var2 = var1.append(var10);
            String var11 = srbpkarxje(m579(), var14);
            StringBuilder var3 = var2.append(var11);
            return var3.toString();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 324357282) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (2126274018 ^ var14)) {
                int var10000 = 595488873 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 990947264
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (301918409 ^ var14)) {
                    var10000 = 579707110 ^ var14;
                    throw new RuntimeException();
                }
            }
        }
    }

    @Override
    public void onEnable() {
        int var7 = 1545803628 ^ 101830387 ^ 964754833;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 496050291) {
            var7 ^= 658403664;
            KnockbackDelay var1 = this;
            var1.m576();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 610446066) {
                var7 = 864989385 ^ var7;
                KnockbackDelay var3 = this;
                byte var2 = (byte)(1996678551 ^ var7);
                var3.f779 = (var2 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1206440773) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1206440773) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1759518358 ^ var7));

                    int var13 = 2080162956 ^ var7;
                    throw new IllegalAccessException("double");
                }

                var7 = 2046473247 ^ var7;
                KnockbackDelay var4 = this;
                var4.onEnable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 2009238592) {
                    var7 = 1648430318 ^ var7;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 496050291) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1474755123 ^ var7)) {
                int var10000 = 416298126 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 610446066
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1718053051 ^ var7)) {
                    var10000 = 1418415253 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1707797299
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (212178115 ^ var7)) {
                        var10000 = 1833834191 ^ var7;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 2009238592
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (394440067 ^ var7)) {
                            var10000 = 1896545594 ^ var7;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var12;
        label79: {
            var12 = 640080651 ^ 523033168 ^ 964754833;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 72869456) {
                var12 ^= 1826959614;
                KnockbackDelay var1 = this;
                var1.m575();
                label69:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1669226915) {
                    var12 ^= 1691940789;
                    KnockbackDelay var3 = this;
                    PacketUtils.BlockHandle var4 = var3.f778;
                    if (var4 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1169808392) {
                            break label69;
                        }

                        var12 = 1260226451 ^ var12;
                        KnockbackDelay var5 = this;
                        PacketUtils.BlockHandle var6 = var5.f778;
                        var6.release();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 492167314) {
                            break label79;
                        }

                        var12 = 1765825884 ^ var12;
                    } else {
                        var12 = m584(var12, 576576207);
                    }

                    KnockbackDelay var7 = this;
                    Object var2 = null;
                    var7.f778 = (PacketUtils.BlockHandle)var2;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1465322097) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1465322097) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1002335049 ^ var12));

                        int var20 = 162263661 ^ var12;
                        throw new RuntimeException("double");
                    }

                    var12 = 609570907 ^ var12;
                    KnockbackDelay var8 = this;
                    var8.onDisable();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1979549864) {
                        var12 = 1809896463 ^ var12;
                        return;
                    }
                    break label79;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 721103059) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1618125685 ^ var12)) {
                    int var10000 = 148590566 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1669226915
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1770595600 ^ var12)) {
                        var10000 = 1056413861 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1169808392
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (539383655 ^ var12)) {
                            var10000 = 2126738726 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 72869456
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (875379511 ^ var12)) {
                                var10000 = 2046917357 ^ var12;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1979549864) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2095457303 ^ var12)) {
                int var18 = 191402788 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 492167314
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1979656640 ^ var12)) {
                    var18 = 310342369 ^ var12;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }


    public void onPacketReceiveEvent(ReceivePacketEvent par0) {
        int var52;
        label316: {
            label321: {
                label295: {
                    var52 = 1682455988 ^ 1004013330 ^ 964754833;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 814102971) {
                        var52 = 1891264301 ^ var52;
                        KnockbackDelay var2 = this;
                        byte var8 = (byte)((var2.isEnabled()) ? 1 : 0);
                        if (var8 == (380280858 ^ var52)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var52)) {
                                    case 199917720:
                                        var52 = 646942809 ^ var52;
                                        return;
                                    case 263151062:
                                    default:
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 239490793) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (1230693453 ^ var52));

                                        int var81 = 430609478 ^ var52;
                                        throw new RuntimeException("double");
                                    case 527767772:
                                        break;
                                    case 1582364074:
                                        return;
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1252720432) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1252720432) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (1405748842 ^ var52));

                            int var80 = 327932895 ^ var52;
                            throw new IllegalAccessException("double");
                        }

                        var52 = 532377915 ^ var52;
                        ReceivePacketEvent var9 = par0;
                        byte var10 = (byte)((var9.isCancelled()) ? 1 : 0);
                        if (var10 != (152162593 ^ var52)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1217300744) {
                                var52 = 959766882 ^ var52;
                                return;
                            }
                            break label316;
                        }

                        label277:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var52)) {
                                case 26381374:
                                    var52 ^= 1012874761;
                                case 675175886:
                                    break label277;
                                case 760341441:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1182563488) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (1582820065 ^ var52));

                                    int var10000 = 568763044 ^ var52;
                                    throw new RuntimeException("double");
                                case 1761829144:
                            }
                        }

                        ReceivePacketEvent var11 = par0;
                        Packet var12 = var11.getPacket();
                        Packet var6 = var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1435010751) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1435010751) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (263136460 ^ var52));

                            int var77 = 11789747 ^ var52;
                            throw new IOException("double");
                        }

                        var52 = 867612951 ^ var52;
                        Packet var13 = var6;
                        byte var14 = (byte)((var13 instanceof S08PacketPlayerPosLook) ? 1 : 0);
                        if (var14 != (116938303 ^ var52)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 935506424) {
                                var52 ^= 1347730830;
                                KnockbackDelay var38 = this;
                                var38.m575();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -1251517046) {
                                    var52 = 785361269 ^ var52;
                                    return;
                                }
                            }
                        } else {
                            label269:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var52)) {
                                    case 109631011:
                                        var52 ^= 520903250;
                                        break label269;
                                    case 425360388:
                                        break;
                                    case 663415756:
                                    default:
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -2127986151) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (2078379566 ^ var52));

                                        int var64 = 2144530729 ^ var52;
                                        throw new IOException("double");
                                    case 933329227:
                                        break label269;
                                }
                            }

                            Packet var15 = var6;
                            byte var16 = (byte)((var15 instanceof S12PacketEntityVelocity) ? 1 : 0);
                            if (var16 == (435424365 ^ var52)) {
                                var52 = 943507120 ^ var52;
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -811572376) {
                                var52 = 1830802953 ^ var52;
                                KnockbackDelay var17 = this;
                                byte var18 = (byte)((var17.isInGame()) ? 1 : 0);
                                if (var18 == (1961613924 ^ var52)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1486957789) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1486957789) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (186498502 ^ var52));

                                        int var71 = 1412362626 ^ var52;
                                        throw new IllegalAccessException("double");
                                    }

                                    var52 = 1428361401 ^ var52;
                                    return;
                                }

                                var52 = m584(var52, 1694893178);
                                Packet var19 = var6;
                                S12PacketEntityVelocity var20 = (S12PacketEntityVelocity)var19;
                                S12PacketEntityVelocity var7 = var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1888554768) {
                                    break label295;
                                }

                                var52 = 1389167808 ^ var52;
                                S12PacketEntityVelocity var21 = var7;
                                int var22 = var21.getEntityID();
                                Minecraft var3 = mc;
                                EntityPlayerSP var39 = var3.thePlayer;
                                int var40 = var39.getEntityId();
                                if (var22 != var40) {
                                    var52 = m584(var52, 1218995658);
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 419878642) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 419878642) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (258129095 ^ var52));

                                    int var68 = 548516297 ^ var52;
                                    throw new RuntimeException("double");
                                }

                                var52 = 1644145445 ^ var52;
                                KnockbackDelay var23 = this;
                                String var24 = var23.m574();
                                if (var24 != null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 385585113) {
                                        var52 = 693620463 ^ var52;
                                        return;
                                    }
                                } else {
                                    label294: {
                                        label261:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var52)) {
                                                case 59821577:
                                                    var52 ^= 86193285;
                                                    break label261;
                                                case 893108376:
                                                default:
                                                    break label321;
                                                case 1701670641:
                                                    break label261;
                                                case 1794319475:
                                            }
                                        }

                                        KnockbackDelay var25 = this;
                                        NumberSetting var26 = var25.f773;
                                        Double var27 = var26.getValue();
                                        double var28 = var27;
                                        double var4 = 100.0;
                                        double var82;
                                        int var30 = (var82 = var28 - var4) == 0.0 ? 0 : (var82 < 0.0 ? -1 : 1);
                                        if (var30 < (670844286 ^ var52)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1071786993) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1071786993) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (426119602 ^ var52)
                                                        )
                                                     {
                                                        int var65 = 870420723 ^ var52;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -1021700573
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52)
                                                                == (1847977816 ^ var52)) {
                                                            var65 = 1000559840 ^ var52;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var52 ^= 1032213146;
                                            double var31 = Math.random();
                                            double var42 = 100.0;
                                            double var33 = var31 * var42;
                                            KnockbackDelay var44 = this;
                                            NumberSetting var45 = var44.f773;
                                            Double var46 = var45.getValue();
                                            double var47 = var46;
                                            double var83;
                                            int var35 = (var83 = var33 - var47) == 0.0 ? 0 : (var83 < 0.0 ? -1 : 1);
                                            if (var35 >= (444209124 ^ var52)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -741294304) {
                                                    var52 = 1779649362 ^ var52;
                                                    return;
                                                }
                                                break label295;
                                            }

                                            label252:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var52)) {
                                                    case 55350323:
                                                        var52 ^= 1221096097;
                                                        break label252;
                                                    case 1054070277:
                                                        break;
                                                    case 1609906284:
                                                    default:
                                                        break label294;
                                                    case 1914653270:
                                                        break label252;
                                                }
                                            }
                                        } else {
                                            var52 ^= 1968054331;
                                        }

                                        KnockbackDelay var36 = this;
                                        byte var41 = (byte)(1387423044 ^ var52);
                                        var36.f779 = (var41 != 0);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -1785517526) {
                                            var52 = 728226643 ^ var52;
                                            KnockbackDelay var37 = this;
                                            var37.m576();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -827461453) {
                                                var52 = 1860554362 ^ var52;
                                                return;
                                            }
                                            break label316;
                                        }
                                        break label321;
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 935506424) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (459367311 ^ var52)) {
                            int var72 = 1283487740 ^ var52;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 814102971
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1620290745 ^ var52)) {
                                var72 = 1332341606 ^ var52;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -1251517046
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (63337881 ^ var52)) {
                                    var72 = 1250983354 ^ var52;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 385585113
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1689176256 ^ var52)) {
                                        var72 = 751300282 ^ var52;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -811572376
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (216145444 ^ var52)) {
                                            var72 = 254899592 ^ var52;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -741294304) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (569872251 ^ var52)) {
                        int var69 = 1732585 ^ var52;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -1888554768
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (283700436 ^ var52)) {
                            var69 = 1133007271 ^ var52;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1785517526) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (190509301 ^ var52));

            int var67 = 1032065613 ^ var52;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1217300744) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (210657527 ^ var52)) {
                int var78 = 2024336086 ^ var52;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == -827461453
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1181977157 ^ var52)) {
                    var78 = 1274015794 ^ var52;
                    throw new IOException("double");
                }
            }
        }
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        int var36 = 962175758 ^ 1909877991 ^ 964754833;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -2005298237) {
            var36 = 38620459 ^ var36;
            TickEvent var2 = par0;
            byte var4 = (byte)((var2.isPre()) ? 1 : 0);
            if (var4 == (1933737811 ^ var36)) {
                var36 = m584(var36, 2000941033);
            } else {
                label218: {
                    label195:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1709966693) {
                        var36 = 735406535 ^ var36;
                        KnockbackDelay var5 = this;
                        byte var6 = (byte)((var5.isEnabled()) ? 1 : 0);
                        if (var6 == (1486296724 ^ var36)) {
                            var36 = 1553368622 ^ var36;
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -994528094) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -994528094) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (456036202 ^ var36));

                            int var67 = 1859079785 ^ var36;
                            throw new IllegalAccessException("double");
                        }

                        var36 = 263096329 ^ var36;
                        KnockbackDelay var7 = this;
                        byte var8 = (byte)((var7.f779) ? 1 : 0);
                        if (var8 == (1463393949 ^ var36)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1177750294) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1177750294) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (894663644 ^ var36));

                                int var66 = 365682107 ^ var36;
                                throw new IOException("double");
                            }

                            var36 = 1396182567 ^ var36;
                            return;
                        }

                        var36 = 694510555 ^ var36;
                        Minecraft var9 = mc;
                        EntityPlayerSP var10 = var9.thePlayer;
                        if (var10 != null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -219682253) {
                                break label218;
                            }

                            var36 = 66769175 ^ var36;
                            Minecraft var11 = mc;
                            WorldClient var12 = var11.theWorld;
                            if (var12 != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -315530613) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -315530613) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (1550014901 ^ var36));

                                    int var62 = 65884438 ^ var36;
                                    throw new IOException("double");
                                }

                                var36 = 1668046794 ^ var36;
                                Minecraft var13 = mc;
                                EntityPlayerSP var14 = var13.thePlayer;
                                byte var15 = (byte)((var14.isDead) ? 1 : 0);
                                if (var15 == (516584347 ^ var36)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -162292520) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 537691600) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (800070381 ^ var36)) {
                                                int var59 = 1925815452 ^ var36;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1651325560
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1051887699 ^ var36)
                                                    )
                                                 {
                                                    var59 = 744314362 ^ var36;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -162292520
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36)
                                                            == (330333535 ^ var36)) {
                                                        var59 = 2040830925 ^ var36;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    var36 = 743378792 ^ var36;
                                    KnockbackDelay var16 = this;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1809061991) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1809061991) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (2099316271 ^ var36)) {
                                                int var57 = 531382483 ^ var36;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -940752599
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (841337326 ^ var36)) {
                                                    var57 = 416165901 ^ var36;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    var36 = 761564522 ^ var36;
                                    String var17 = var16.m574();
                                    if (var17 == null) {
                                        var36 = 2046489017 ^ var36;
                                        KnockbackDelay var18 = this;
                                        var18.m576();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 819462403) {
                                            var36 = 825181610 ^ var36;
                                            KnockbackDelay var19 = this;
                                            PacketUtils.BlockHandle var20 = var19.f778;
                                            KnockbackDelay var3 = this;
                                            NumberSetting var27 = var3.f774;
                                            Double var28 = var27.getValue();
                                            double var29 = var28;
                                            long var31 = (long)var29;
                                            List var21 = var20.flushOlderThan(var31);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1180554158) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1180554158) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (757386284 ^ var36)
                                                );

                                                int var56 = 433089708 ^ var36;
                                                throw new IOException("double");
                                            }

                                            var36 = 2130397359 ^ var36;
                                            KnockbackDelay var22 = this;
                                            PacketUtils.BlockHandle var23 = var22.f778;
                                            byte var24 = (byte)((var23.hasQueuedPackets()) ? 1 : 0);
                                            if (var24 != (701435173 ^ var36)) {
                                                var36 = 288531712 ^ var36;
                                                return;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 1316514089) {
                                                var36 = 753265521 ^ var36;
                                                KnockbackDelay var25 = this;
                                                byte var33 = (byte)(86697556 ^ var36);
                                                var25.f779 = (var33 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 693580448) {
                                                    var36 = 1037520497 ^ var36;
                                                    return;
                                                }
                                                break label218;
                                            }
                                        }
                                        break label195;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -15758136) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -15758136) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (793292345 ^ var36));

                                        int var52 = 378150593 ^ var36;
                                        throw new IllegalAccessException("double");
                                    }

                                    var36 = 1207921778 ^ var36;
                                } else {
                                    var36 = 1188359792 ^ var36;
                                }
                            } else {
                                var36 = m584(var36, 632861114);
                            }
                        } else {
                            var36 ^= 641884333;
                        }

                        KnockbackDelay var26 = this;
                        var26.m575();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1057689766) {
                            var36 = 1269613914 ^ var36;
                            return;
                        }
                        break label218;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 1316514089) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1433619349 ^ var36)) {
                            int var53 = 651362473 ^ var36;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1709966693
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (515414492 ^ var36)) {
                                var53 = 1624076574 ^ var36;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 819462403
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (706441044 ^ var36)) {
                                    var53 = 1143093814 ^ var36;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -219682253) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1262699140 ^ var36)) {
                        int var63 = 1304713071 ^ var36;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 693580448
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (984863155 ^ var36)) {
                            var63 = 360241944 ^ var36;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1057689766
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1574152999 ^ var36)) {
                                var63 = 302969493 ^ var36;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -2005298237) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (821830031 ^ var36));

            int var10000 = 636605708 ^ var36;
            throw new IllegalAccessException("double");
        }
    }

    private String m574() {
        int var43 = 614055687 ^ 1619089994 ^ 964754833;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -322910493) {
            label179: {
                label178: {
                    label194: {
                        var43 = 902352946 ^ var43;
                        KnockbackDelay var1 = this;
                        NumberSetting var5 = var1.f772;
                        Double var6 = var5.getValue();
                        double var7 = var6;
                        KnockbackDelay var2 = this;
                        NumberSetting var36 = var2.f772;
                        Double var37 = var36.getValue();
                        double var38 = var37;
                        double var9 = var7 * var38;
                        double var3 = var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1116096370) {
                            var43 = 1716118959 ^ var43;
                            double var11 = var3;
                            byte var40 = (byte)(773401920 ^ var43);
                            EntityPlayer var13 = TargetUtils.findTarget(var11, (var40 != 0));
                            if (var13 == null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1892248073) {
                                    var43 = 1358536381 ^ var43;
                                    return srbpkarxje(m581(), var43);
                                }
                                break label194;
                            }

                            var43 ^= 663949847;
                            KnockbackDelay var14 = this;
                            BooleanSetting var15 = var14.f775;
                            byte var16 = (byte)((var15.isEnabled()) ? 1 : 0);
                            if (var16 != (160055126 ^ var43)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1280441008) {
                                    break label194;
                                }

                                var43 = 981688013 ^ var43;
                                Minecraft var17 = mc;
                                EntityPlayerSP var18 = var17.thePlayer;
                                byte var19 = (byte)((var18.onGround) ? 1 : 0);
                                if (var19 != (856252827 ^ var43)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1739911975) {
                                        var43 = 783733541 ^ var43;
                                        return srbpkarxje(m583(), var43);
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1739911975) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (283745259 ^ var43)) {
                                            int var53 = 1952083851 ^ var43;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1182687011
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (907331228 ^ var43)) {
                                                var53 = 362417911 ^ var43;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                var43 = m584(var43, 1599117700);
                            } else {
                                label173:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                        case 41669436:
                                            var43 ^= 1708377929;
                                        case 1589780072:
                                            break label173;
                                        case 1714582375:
                                        default:
                                            break label194;
                                        case 2038291346:
                                    }
                                }
                            }

                            KnockbackDelay var21 = this;
                            BooleanSetting var22 = var21.f776;
                            byte var23 = (byte)((var22.isEnabled()) ? 1 : 0);
                            if (var23 != (1817835551 ^ var43)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1657782523) {
                                    break label178;
                                }

                                var43 ^= 1960381535;
                                double var24 = var3;
                                EntityPlayer var26 = TargetUtils.getMouseOverTarget(var24);
                                if (var26 == null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1006132736) {
                                        var43 = 2133440826 ^ var43;
                                        return srbpkarxje(m582(), var43);
                                    }
                                    break label179;
                                }

                                label147:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                        case 100636384:
                                        default:
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -150626333) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (894426662 ^ var43));

                                            int var55 = 1281572207 ^ var43;
                                            throw new RuntimeException("double");
                                        case 259637692:
                                            var43 ^= 653232172;
                                            break label147;
                                        case 632114666:
                                            break;
                                        case 1437561343:
                                            break label147;
                                    }
                                }
                            } else {
                                label165:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                        case 32390373:
                                            var43 ^= 1379304563;
                                            break label165;
                                        case 584404799:
                                            break;
                                        case 1052000841:
                                            break label165;
                                        case 1755272194:
                                        default:
                                            break label178;
                                    }
                                }
                            }

                            KnockbackDelay var27 = this;
                            BooleanSetting var28 = var27.f777;
                            byte var29 = (byte)((var28.isEnabled()) ? 1 : 0);
                            if (var29 == (1047493740 ^ var43)) {
                                var43 = m584(var43, 1465754301);
                                return null;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -209984671) {
                                break label179;
                            }

                            var43 = 849380991 ^ var43;
                            byte var30 = (byte)(214956563 ^ var43);
                            byte var31 = (byte)((Mouse.isButtonDown(var30)) ? 1 : 0);
                            if (var31 != (214956563 ^ var43)) {
                                var43 = m584(var43, 1711088834);
                                return null;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1719652504) {
                                var43 = 1677734391 ^ var43;
                                return srbpkarxje(m580(), var43);
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1028287443) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1529405331 ^ var43)) {
                                int var58 = 937810688 ^ var43;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1719652504
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1240127466 ^ var43)) {
                                    var58 = 303777514 ^ var43;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1116096370
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (729445024 ^ var43)) {
                                        var58 = 1711816721 ^ var43;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1892248073) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1093154353 ^ var43)) {
                            int var63 = 1209497587 ^ var43;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1280441008
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (759791891 ^ var43)) {
                                var63 = 1733748905 ^ var43;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1234630283) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (503487692 ^ var43)) {
                        int var56 = 2088258736 ^ var43;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1657782523
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (839700176 ^ var43)) {
                            var56 = 119287342 ^ var43;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -209984671) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (905132569 ^ var43)) {
                    int var61 = 1797531905 ^ var43;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1006132736
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (2062731078 ^ var43)) {
                        var61 = 1101101967 ^ var43;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -322910493) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (400335813 ^ var43));

            int var10000 = 2107597999 ^ var43;
            throw new IllegalAccessException("double");
        }
    }

    private void m575() {
        int var12;
        label57: {
            var12 = 1694714545 ^ 1297853843 ^ 964754833;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1899965032) {
                var12 ^= 1130486334;
                KnockbackDelay var1 = this;
                PacketUtils.BlockHandle var3 = var1.f778;
                if (var3 == null) {
                    var12 = 1740399530 ^ var12;
                    break label57;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1781660566) {
                    var12 = 1353418660 ^ var12;
                    KnockbackDelay var4 = this;
                    PacketUtils.BlockHandle var5 = var4.f778;
                    List var6 = var5.flushAll();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 278018376) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 278018376) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (227574392 ^ var12));

                        int var16 = 1767499956 ^ var12;
                        throw new IllegalAccessException("double");
                    }

                    var12 = 924312590 ^ var12;
                    break label57;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1781660566) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (601268832 ^ var12)) {
                    int var10000 = 127950063 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1899965032
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (927808892 ^ var12)) {
                        var10000 = 776746524 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1028268387
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1908687064 ^ var12)) {
                            var10000 = 59986998 ^ var12;
                            throw new IOException();
                        }
                    }
                }
            }
        }

        KnockbackDelay var7 = this;
        byte var2 = (byte)(889561895 ^ var12);
        var7.f779 = (var2 != 0);
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1473439431) {
            var12 = 1387063051 ^ var12;
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1473439431) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (191854157 ^ var12));

            int var17 = 316915156 ^ var12;
            throw new RuntimeException("double");
        }
    }

    private void m576() {
        int var14;
        label78: {
            var14 = 1539103593 ^ 2309984 ^ 964754833;
            label70:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 284740803) {
                var14 = 513240234 ^ var14;
                KnockbackDelay var1 = this;
                PacketUtils.BlockHandle var5 = var1.f778;
                if (var5 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -465327725) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -465327725) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1814620746 ^ var14));

                        int var20 = 66504511 ^ var14;
                        throw new IllegalAccessException("double");
                    }

                    var14 = 978824054 ^ var14;
                    KnockbackDelay var6 = this;
                    PacketUtils.BlockHandle var7 = var6.f778;
                    byte var8 = (byte)((var7.isActive()) ? 1 : 0);
                    if (var8 != (1189076548 ^ var14)) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                                case 156366972:
                                    var14 = 833374126 ^ var14;
                                    return;
                                case 381843588:
                                    return;
                                case 1405818073:
                                    break;
                                case 1647947344:
                                default:
                                    break label78;
                            }
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 922677794) {
                        break label70;
                    }

                    var14 ^= 1812806228;
                } else {
                    var14 = 1448775970 ^ var14;
                }

                KnockbackDelay var9 = this;
                KnockbackDelay var2 = this;
                byte var3 = (byte)(718464004 ^ var14);
                KnockbackDelay var4 = this;
                Predicate var11 = par0 -> {
                    int var6x = 1696341543 ^ 168404554 ^ 964754833;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -1263915038) {
                        var6x = 918215545 ^ var6x;
                        KnockbackDelay var2x = this;
                        return var2x.f779;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != -1263915038) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (903003268 ^ var6x)) {
                            int var10000x = 1497709487 ^ var6x;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 24966187
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1542586469 ^ var6x)) {
                                var10000x = 1045334935 ^ var6x;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                };
                PacketUtils.BlockHandle var10 = PacketUtils.blockInbound(var2, var3, var11);
                var9.f778 = var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1452744833) {
                    var14 = 1570864634 ^ var14;
                    return;
                }
                break label78;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1147351213) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1290344801 ^ var14)) {
                    int var10000 = 992595796 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 284740803
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1652990116 ^ var14)) {
                        var10000 = 316550314 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 922677794
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (287478135 ^ var14)) {
                            var10000 = 1701826570 ^ var14;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1452744833) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1877353832 ^ var14));

        int var21 = 221547036 ^ var14;
        throw new IOException("double");
    }

    static {
        f783[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f783[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f783[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f783[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f783[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f783[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f783[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f783[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f783[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f783[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f783[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f783[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f783[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f783[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f783[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(-6786935000258188046L).nextInt();
        f780 = 911558983 ^ var3;
    }

    public static String srbpkarxje(byte[] par0, int par1) {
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
            byte[] var27 = f782;
            int var31 = var7;
            byte[] var34 = f782;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m578() {
        return new byte[]{
            58, 39, 108, 63, 102, 54, 15, 44, 55, 43, 1, 43, 24, 19, 33, 18, 67, 99, 8, 112, 67, 26, 53, 7, 13
        };
    }

    private static byte[] m579() {
        return new byte[]{-11, -23, 93, 102, 84, 125};
    }

    private static byte[] m580() {
        return new byte[]{
            -11, -17, 89, 75, 82, 79, 55, 88, 6, 57, 48, 114, 45, 68, 21, 82, 123, 117, 57, 42, 114, 72, 0, 83, 57, 106
        };
    }

    private static byte[] m581() {
        return new byte[]{
            -10,
            -23,
            94,
            105,
            80,
            108,
            58,
            63,
            2,
            105,
            51,
            123,
            42,
            89,
            23,
            64,
            118,
            53,
            61,
            50,
            113,
            11,
            7,
            86,
            59,
            97,
            18,
            127,
            10,
            34,
            4,
            95,
            30,
            97,
            29,
            83,
            30,
            78
        };
    }

    private static byte[] m582() {
        return new byte[]{
            -11,
            -17,
            95,
            104,
            87,
            109,
            55,
            110,
            1,
            61,
            48,
            112,
            43,
            69,
            16,
            73,
            123,
            62,
            62,
            47,
            114,
            67,
            6,
            89,
            60,
            46,
            31,
            59,
            9,
            36,
            7,
            24,
            31,
            126,
            26,
            89,
            19,
            79,
            37,
            110,
            35,
            17,
            80,
            67
        };
    }

    private static byte[] m583() {
        return new byte[]{-16, -31, 85, 96, 86, 107, 60, 97, 15, 63, 56, 123, 41, 77, 19, 1, 122, 58, 60, 32, 122, 89};
    }

    private static int m584(int par0, int par1) {
        return par1 ^ par0;
    }
}
