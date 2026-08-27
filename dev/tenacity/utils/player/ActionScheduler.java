package dev.tenacity.utils.player;
import dev.tenacity.Client;

import dev.tenacity.event.impl.player.AttackTargetEvent;
import dev.tenacity.event.impl.player.AttackEvent;
import dev.tenacity.event.impl.player.ClickEvent;
import dev.tenacity.event.EventManager;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MovingObjectPosition;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class ActionScheduler {
    private static final ThreadLocal<Boolean> f2797;
    private static int f2798;
    private transient int f2799;
    private static byte[] f2800 = m2819();
    private static String[] f2801 = new String[13];

    private ActionScheduler() {
        super();
        int var4 = 1162707050 ^ 999020732;
        
        
        var4 = 92258771 ^ var4;
        var4 = 51385401 ^ 776763591 ^ Integer.parseInt("1457911291");
        this.f2799 = 1704728091 ^ f2798;
        var4 = 1439772613 ^ var4;
        var4 = 1874725364 ^ var4;
    }

    public static boolean runClick(MovingObjectPosition par0, Runnable par1) {
        int var26;
        label164: {
            var26 = 958370059 ^ 382863715 ^ 557279673;
            label155:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 2010615432) {
                var26 = 1988219934 ^ var26;
                Runnable var2 = par1;
                String var3 = wxatroyzzm(m2820(), var26);
                Object var6 = Objects.requireNonNull(var2, var3);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1009176965) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1725505338) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (840825480 ^ var26)) {
                            int var42 = 886942860 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1117184586
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1634674886 ^ var26)) {
                                var42 = 1601187337 ^ var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1009176965
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1612716087 ^ var26)) {
                                    var42 = 426599151 ^ var26;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                var26 = 1864895805 ^ var26;
                byte var7 = (byte)((m2818()) ? 1 : 0);
                if (var7 != (391325938 ^ var26)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1164359792) {
                        var26 ^= 1637495915;
                        Runnable var16 = par1;
                        var16.run();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1236736821) {
                            var26 = 974274430 ^ var26;
                            return (((byte)(1289429990 ^ var26)) != 0);
                        }
                    }
                    break label164;
                }

                var26 = m2822(var26, 473069866);
                byte var4 = (byte)(190927320 ^ var26);
                ClickEvent var8 = new ClickEvent((var4 != 0));
                ClickEvent var5 = var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1527418560) {
                    break label164;
                }

                var26 ^= 358634280;
                Client var9 = Client.INSTANCE;
                EventManager var10 = var9.getEventProtocol();
                ClickEvent var19 = var5;
                var10.handleEvent(var19);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -267905152) {
                    break label164;
                }

                var26 = 250225944 ^ var26;
                ClickEvent var11 = var5;
                byte var12 = (byte)((var11.isCancelled()) ? 1 : 0);
                if (var12 == (283846632 ^ var26)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -2024194240) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -2024194240) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (599759561 ^ var26));

                        int var33 = 1782355895 ^ var26;
                        throw new IllegalAccessException("double");
                    }

                    var26 = 1558430050 ^ var26;
                    MovingObjectPosition var13 = par0;
                    AttackTargetEvent var14 = AttackTargetEvent.click(var13);
                    Runnable var20 = par1;
                    byte var15 = (byte)((m2817(var14, var20)) ? 1 : 0);
                    if (var15 != (1275651722 ^ var26)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1615279186) {
                            var26 = 1159248102 ^ var26;
                            byte var18 = (byte)(152067693 ^ var26);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1216541536) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1216541536) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1474249948 ^ var26));

                                int var10000 = 261053086 ^ var26;
                                throw new RuntimeException("double");
                            }

                            var26 = 1094877733 ^ var26;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var26) != 203473567) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var24) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var26)) {
                                    case -1931668520:
                                        var26 = m2822(var26, 2109197095);
                                        break;
                                    case 1117184586:
                                        var26 = 612283669 ^ var26;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1633897187) {
                                var26 = 242207206 ^ var26;
                                return (var18 != 0);
                            }
                        }
                        break label155;
                    }

                    var26 ^= 500661837;
                } else {
                    var26 = m2822(var26, 1093975855);
                }

                byte var45 = (byte)(1373608135 ^ var26);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1896036806) {
                    var26 = 865876093 ^ var26;
                    return (var45 != 0);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1896036806) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1256821770 ^ var26)) {
                    int var34 = 7889272 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1615279186
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1272435232 ^ var26)) {
                        var34 = 1340313338 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 2010615432
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (325092664 ^ var26)) {
                            var34 = 1465781157 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1633897187
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (496673161 ^ var26)) {
                                var34 = 498657643 ^ var26;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -267905152) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1033586523 ^ var26)) {
                int var38 = 315102785 ^ var26;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1164359792
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (2028674381 ^ var26)) {
                    var38 = 486462986 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1236736821
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1168212828 ^ var26)) {
                        var38 = 1317195611 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1527418560
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (44744975 ^ var26)) {
                            var38 = 1566509966 ^ var26;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    public static boolean runAttack(Entity par0, Runnable par1) {
        label70: {
            int var14;
            label63: {
                var14 = 1928784974 ^ 1619567713 ^ 557279673;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1706488655) {
                    var14 ^= 1731028928;
                    Runnable var2 = par1;
                    String var3 = wxatroyzzm(m2821(), var14);
                    Object var4 = Objects.requireNonNull(var2, var3);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1558039886) {
                        break label63;
                    }

                    var14 ^= 136860331;
                    byte var5 = (byte)((m2818()) ? 1 : 0);
                    if (var5 == (1548489981 ^ var14)) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                                case 47396070:
                                    var14 = 517099210 ^ var14;
                                case 580758549:
                                    break label70;
                                case 1273510312:
                                    break;
                                case 1920611215:
                                default:
                                    break label63;
                            }
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -496982038) {
                        var14 ^= 1709055118;
                        Runnable var6 = par1;
                        var6.run();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -862960743) {
                            var14 = 1007434819 ^ var14;
                            return (((byte)(94254129 ^ var14)) != 0);
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -496982038) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (935345262 ^ var14)) {
                        int var10000 = 1252004024 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1706488655
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1102518218 ^ var14)) {
                            var10000 = 899258001 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -862960743
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1873640970 ^ var14)) {
                                var10000 = 309739783 ^ var14;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 351457722
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (69380208 ^ var14)) {
                                    var10000 = 2136742794 ^ var14;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1558039886) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (2100895560 ^ var14));

            int var20 = 1708781748 ^ var14;
            throw new RuntimeException("double");
        }

        Entity var8 = par0;
        AttackTargetEvent var9 = AttackTargetEvent.direct(var8);
        Runnable var11 = par1;
        return m2817(var9, var11);
    }

    private static boolean m2817(AttackTargetEvent par0, Runnable par1) {
        int var38 = 1394539648 ^ 1773156985 ^ 557279673;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -590513664) {
            label244: {
                label243: {
                    label274: {
                        label256: {
                            var38 = 1459610059 ^ var38;
                            Client var2 = Client.INSTANCE;
                            EventManager var7 = var2.getEventProtocol();
                            AttackTargetEvent var3 = par0;
                            var7.handleEvent(var3);
                            label229:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1798468698) {
                                var38 = 1018893567 ^ var38;
                                AttackTargetEvent var8 = par0;
                                byte var9 = (byte)((var8.isCancelled()) ? 1 : 0);
                                if (var9 != (1910332020 ^ var38)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1897213021) {
                                        var38 = 1672404006 ^ var38;
                                        return (((byte)(309560914 ^ var38)) != 0);
                                    }
                                    break label243;
                                }

                                var38 = m2822(var38, 301295083);
                                AttackTargetEvent var11 = par0;
                                Entity var12 = var11.getTargetEntity();
                                byte var13 = (byte)((var12 instanceof EntityLivingBase) ? 1 : 0);
                                if (var13 != (1613250463 ^ var38)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 21101819) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 21101819) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (638366739 ^ var38));

                                        int var58 = 1192008570 ^ var38;
                                        throw new IOException("double");
                                    }

                                    var38 = 404797090 ^ var38;
                                    AttackTargetEvent var4 = par0;
                                    Entity var34 = var4.getTargetEntity();
                                    EntityLivingBase var35 = (EntityLivingBase)var34;
                                    AttackEvent var14 = new AttackEvent(var35);
                                    AttackEvent var5 = var14;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1069266453) {
                                        break label229;
                                    }

                                    var38 = 1468452515 ^ var38;
                                    Client var15 = Client.INSTANCE;
                                    EventManager var16 = var15.getEventProtocol();
                                    AttackEvent var30 = var5;
                                    var16.handleEvent(var30);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 2087861489) {
                                        break label244;
                                    }

                                    var38 = 397081109 ^ var38;
                                    AttackEvent var17 = var5;
                                    byte var18 = (byte)((var17.isCancelled()) ? 1 : 0);
                                    if (var18 != (941931915 ^ var38)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1054479271) {
                                            var38 = 639017057 ^ var38;
                                            return (((byte)(506600938 ^ var38)) != 0);
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1678896803) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1994367937 ^ var38)) {
                                                int var53 = 1989617021 ^ var38;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1164943424
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (2081047524 ^ var38)
                                                    )
                                                 {
                                                    var53 = 1795483907 ^ var38;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1054479271
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                            == (924180472 ^ var38)) {
                                                        var53 = 2084533242 ^ var38;
                                                        throw new IllegalAccessException();
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    var38 = m2822(var38, 1715026227);
                                } else {
                                    label237:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                                            case 172858220:
                                                var38 ^= 1043708711;
                                                break label237;
                                            case 394041397:
                                            default:
                                                break label256;
                                            case 1778821706:
                                                break;
                                            case 1870037171:
                                                break label237;
                                        }
                                    }
                                }

                                ThreadLocal var19 = f2797;
                                byte var31 = (byte)(1578992825 ^ var38);
                                Boolean var32 = Boolean.valueOf((var31 != 0));
                                var19.set(var32);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -252959294) {
                                    break label274;
                                }

                                var38 ^= 1574573115;

                                try {
                                    Runnable var20 = par1;
                                    var20.run();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 507282456) {
                                        break label274;
                                    }

                                    var38 ^= 1514900490;
                                } catch (Throwable var40) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var38)) {
                                        case 507282456:
                                            var38 = m2822(var38, 407903661);
                                            ThreadLocal var27 = f2797;
                                            var27.remove();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -591632016) {
                                                var38 = 322599206 ^ var38;
                                                throw var40;
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -591632016) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (1746094176 ^ var38));

                                            int var59 = 2006722506 ^ var38;
                                            throw new RuntimeException("double");
                                        default:
                                            throw new IOException("Error in hash");
                                    }
                                }

                                ThreadLocal var21 = f2797;
                                var21.remove();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -866065334) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -866065334) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (405156779 ^ var38));

                                    int var65 = 1092020506 ^ var38;
                                    throw new IOException("double");
                                }

                                var38 = 362301964 ^ var38;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1621275690) {
                                    break label243;
                                }

                                var38 = 546728785 ^ var38;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var38) != 37501768) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var39) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var38)) {
                                        case -546374366:
                                            var38 = 990741333 ^ var38;
                                            break;
                                        case 1678896803:
                                            var38 = 207773989 ^ var38;
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 117630859) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 117630859) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (1363100970 ^ var38));

                                        int var64 = 1811600112 ^ var38;
                                        throw new IllegalAccessException("double");
                                    }
                                }

                                var38 = m2822(var38, 1077041127);
                                AttackTargetEvent var22 = par0;
                                var22.setPost();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 110123185) {
                                    break label244;
                                }

                                var38 = 1430909934 ^ var38;
                                Client var23 = Client.INSTANCE;
                                EventManager var24 = var23.getEventProtocol();
                                AttackTargetEvent var33 = par0;
                                var24.handleEvent(var33);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1394620477) {
                                    var38 = 479711217 ^ var38;
                                    return (((byte)(1762408200 ^ var38)) != 0);
                                }
                                break label256;
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1798468698) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (586972344 ^ var38)) {
                                    int var56 = 1976351906 ^ var38;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1069266453
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (146602158 ^ var38)) {
                                        var56 = 281415187 ^ var38;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1394620477) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (2097950389 ^ var38));

                        int var60 = 263987286 ^ var38;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 507282456) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1816814120 ^ var38)) {
                            int var66 = 143851622 ^ var38;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -252959294
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (414015777 ^ var38)) {
                                var66 = 454500816 ^ var38;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1621275690) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (787579782 ^ var38)) {
                        int var68 = 773293763 ^ var38;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1897213021
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1648576917 ^ var38)) {
                            var68 = 1813847881 ^ var38;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 2087861489) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1111614974 ^ var38)) {
                    int var61 = 859532110 ^ var38;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1214363723
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (186850463 ^ var38)) {
                        var61 = 531957040 ^ var38;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 110123185
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1757748212 ^ var38)) {
                            var61 = 1921278468 ^ var38;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -590513664) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (481215560 ^ var38));

            int var10000 = 552132010 ^ var38;
            throw new IOException("double");
        }
    }

    private static boolean m2818() {
        int var6 = 1116709830 ^ 1741766966 ^ 557279673;
        var6 = 1789680834 ^ var6;
        Boolean var0 = Boolean.TRUE;
        ThreadLocal var1 = f2797;
        Object var3 = var1.get();
        return var0.equals(var3);
    }

    static {
        f2801[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f2801[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f2801[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f2801[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f2801[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f2801[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f2801[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f2801[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f2801[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f2801[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f2801[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f2801[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f2801[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var6 = 823383952 ^ 739821825 ^ Integer.parseInt("1457911291");
        int var3 = new Random(5759998110377606410L).nextInt();
        f2798 = 1974683275 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1601657682) {
            var6 = 1233093024 ^ var6;
            ThreadLocal var0 = new ThreadLocal();
            f2797 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1601657682) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1645544730 ^ var6)) {
                    int var10000 = 637679599 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 344675920
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (213413775 ^ var6)) {
                        var10000 = 1526783832 ^ var6;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static String wxatroyzzm(byte[] par0, int par1) {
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
            byte[] var27 = f2800;
            int var31 = var7;
            byte[] var34 = f2800;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m2819() {
        return new byte[]{
            114,
            19,
            8,
            127,
            6,
            116,
            69,
            64,
            32,
            70,
            55,
            14,
            87,
            41,
            78,
            41,
            72,
            43,
            116,
            27,
            72,
            53,
            88,
            1,
            110,
            127,
            47,
            21,
            86,
            6,
            77,
            118,
            118,
            17,
            118,
            23,
            23,
            36,
            57,
            1,
            126,
            82,
            15,
            88,
            40,
            118,
            107,
            102,
            122,
            108,
            9,
            46,
            87,
            12,
            15,
            19,
            91,
            76,
            51,
            113,
            46,
            9,
            61,
            54,
            87,
            60,
            118,
            9,
            114,
            5,
            96,
            64,
            22,
            10,
            117,
            64,
            20,
            77
        };
    }

    private static byte[] m2820() {
        return new byte[]{-66, -36, 58, 47, 53, 36, 115, 1, 18, 24, 5, 81, 101, 118};
    }

    private static byte[] m2821() {
        return new byte[]{-67, -40, 57, 43, 62, 34, 114, 3, 21, 31, 6, 85, 102, 114};
    }

    private static int m2822(int par0, int par1) {
        return par1 ^ par0;
    }
}
