package dev.tenacity.utils.player;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class PlayerStateManager {
    public boolean attacking;
    public boolean digging;
    public boolean placing;
    public boolean swapping;
    public boolean swinging;
    public boolean inventory;
    private static int f1634;
    private transient int f1635;
    private static byte[] f1636 = m1438();
    private static String[] f1637 = new String[13];

    public PlayerStateManager() {
        super();
        int var16 = 1792664337 ^ 321651269;
        
        
        var16 = 215973488 ^ var16;
        var16 = 226693656 ^ 1559281618 ^ Integer.parseInt("609825518");
        this.f1635 = 1797288134 ^ f1634;
        var16 = m1439(var16, 1132596366);
        var16 = 1247912583 ^ var16;
        PlayerStateManager var3 = this;
        boolean var2 = false;
        var3.attacking = var2;
        var16 = 1398980853 ^ var16;
        PlayerStateManager var4 = this;
        boolean var9 = false;
        var4.digging = var9;
        var16 = 1094005107 ^ var16;
        PlayerStateManager var5 = this;
        boolean var10 = false;
        var5.placing = var10;
        var16 = 1982418407 ^ var16;
        PlayerStateManager var6 = this;
        boolean var11 = false;
        var6.swapping = var11;
        var16 = 1925356376 ^ var16;
        PlayerStateManager var7 = this;
        boolean var12 = false;
        var7.swinging = var12;
        var16 = 1333779876 ^ var16;
        PlayerStateManager var8 = this;
        boolean var13 = false;
        var8.inventory = var13;
    }

    public void handlePacket(Packet<?> par0) {
        int var54 = 515682895 ^ 473714259 ^ 437653245;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -994601208) {
            label318: {
                label317: {
                    label316: {
                        label315: {
                            label314: {
                                label328: {
                                    var54 = 1636587459 ^ var54;
                                    Packet var2 = par0;
                                    byte var4 = (byte)((var2 instanceof C02PacketUseEntity) ? 1 : 0);
                                    if (var4 != (2031789346 ^ var54)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -925554413) {
                                            break label318;
                                        }

                                        var54 = 1775044466 ^ var54;
                                        Packet var5 = par0;
                                        C02PacketUseEntity var6 = (C02PacketUseEntity)var5;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -2034429312) {
                                            break label317;
                                        }

                                        var54 ^= 285566129;
                                        C02PacketUseEntity.Action var7 = var6.getAction();
                                        byte var8 = (byte)((isAttackAction(var7)) ? 1 : 0);
                                        if (var8 != (30590689 ^ var54)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 244725512) {
                                                break label314;
                                            }

                                            var54 ^= 264364436;
                                            PlayerStateManager var9 = this;
                                            byte var3 = (byte)(236136308 ^ var54);
                                            var9.attacking = (var3 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1889090472) {
                                                break label328;
                                            }

                                            var54 ^= 1401884387;
                                        } else {
                                            var54 ^= 1548676983;
                                        }
                                    } else {
                                        var54 = m1439(var54, 612797620);
                                    }

                                    Packet var10 = par0;
                                    byte var11 = (byte)((var10 instanceof C07PacketPlayerDigging) ? 1 : 0);
                                    if (var11 != (1570515350 ^ var54)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -320779086) {
                                            break label314;
                                        }

                                        var54 = 1972721579 ^ var54;
                                        PlayerStateManager var12 = this;
                                        byte var40 = (byte)(671710780 ^ var54);
                                        var12.digging = (var40 != 0);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1078718953) {
                                            break label318;
                                        }

                                        var54 = 1279523049 ^ var54;
                                    } else {
                                        var54 = m1439(var54, 970370882);
                                    }

                                    label332: {
                                        Packet var13 = par0;
                                        byte var14 = (byte)((var13 instanceof C08PacketPlayerBlockPlacement) ? 1 : 0);
                                        if (var14 != (1682605780 ^ var54)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 575944355) {
                                                break label317;
                                            }

                                            var54 ^= 1374801674;
                                            PlayerStateManager var15 = this;
                                            byte var41 = (byte)(901466591 ^ var54);
                                            var15.placing = (var41 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -1378201871) {
                                                break label328;
                                            }

                                            var54 ^= 1703859729;
                                        } else {
                                            label301:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var54)) {
                                                    case 38797680:
                                                        var54 ^= 880744731;
                                                        break label301;
                                                    case 589988305:
                                                        break;
                                                    case 951879958:
                                                    default:
                                                        break label332;
                                                    case 1963368128:
                                                        break label301;
                                                }
                                            }
                                        }

                                        Packet var16 = par0;
                                        byte var17 = (byte)((var16 instanceof C09PacketHeldItemChange) ? 1 : 0);
                                        if (var17 != (1345691599 ^ var54)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -2119369094) {
                                                break label314;
                                            }

                                            var54 = 1524459697 ^ var54;
                                            PlayerStateManager var18 = this;
                                            byte var42 = (byte)(183039871 ^ var54);
                                            var18.swapping = (var42 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1464318960) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1464318960) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (702871990 ^ var54)
                                                );

                                                int var67 = 1008924469 ^ var54;
                                                throw new RuntimeException("double");
                                            }

                                            var54 = 1908570546 ^ var54;
                                        } else {
                                            var54 = m1439(var54, 723456259);
                                        }

                                        Packet var19 = par0;
                                        byte var20 = (byte)((var19 instanceof C0APacketAnimation) ? 1 : 0);
                                        if (var20 != (2066386636 ^ var54)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -648776093) {
                                                break label332;
                                            }

                                            var54 = 1995311107 ^ var54;
                                            PlayerStateManager var21 = this;
                                            byte var43 = (byte)(230983374 ^ var54);
                                            var21.swinging = (var43 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1847867000) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1847867000) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (1025383319 ^ var54)
                                                );

                                                int var68 = 2004323878 ^ var54;
                                                throw new RuntimeException("double");
                                            }

                                            var54 = 854959592 ^ var54;
                                        } else {
                                            var54 = m1439(var54, 1142664683);
                                        }

                                        label336: {
                                            Packet var22 = par0;
                                            byte var23 = (byte)((var22 instanceof C0DPacketCloseWindow) ? 1 : 0);
                                            if (var23 == (1060184871 ^ var54)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -108455623) {
                                                    break label316;
                                                }

                                                var54 ^= 2004433407;
                                                Packet var24 = par0;
                                                byte var25 = (byte)((var24 instanceof C0EPacketClickWindow) ? 1 : 0);
                                                if (var25 == (1212685016 ^ var54)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1111545538) {
                                                        break label314;
                                                    }

                                                    var54 = 377887854 ^ var54;
                                                    Packet var26 = par0;
                                                    byte var27 = (byte)((var26 instanceof C16PacketClientStatus) ? 1 : 0);
                                                    if (var27 == (1590560438 ^ var54)) {
                                                        var54 = m1439(var54, 1826971728);
                                                        break label336;
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -160418382) {
                                                        break label315;
                                                    }

                                                    var54 = 1414160919 ^ var54;
                                                    Packet var28 = par0;
                                                    C16PacketClientStatus var29 = (C16PacketClientStatus)var28;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1411589384) {
                                                        break label314;
                                                    }

                                                    var54 ^= 1097590101;
                                                    C16PacketClientStatus.EnumState var30 = var29.getStatus();
                                                    C16PacketClientStatus.EnumState var44 = C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT;
                                                    if (var30 != var44) {
                                                        var54 ^= 2042947346;
                                                        break label336;
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1601965986) {
                                                        break label316;
                                                    }

                                                    var54 ^= 1665892957;
                                                } else {
                                                    label283:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var54)) {
                                                            case 3467730:
                                                                break label283;
                                                            case 202112074:
                                                                var54 ^= 1626085745;
                                                                break label283;
                                                            case 1271084416:
                                                            default:
                                                                break label316;
                                                            case 1464131045:
                                                        }
                                                    }
                                                }
                                            } else {
                                                var54 = m1439(var54, 395649166);
                                            }

                                            PlayerStateManager var31 = this;
                                            byte var45 = (byte)(681837480 ^ var54);
                                            var31.inventory = (var45 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1159732553) {
                                                break label328;
                                            }

                                            var54 ^= 445605199;
                                        }

                                        Packet var32 = par0;
                                        byte var33 = (byte)((var32 instanceof C03PacketPlayer) ? 1 : 0);
                                        if (var33 == (841705190 ^ var54)) {
                                            var54 = m1439(var54, 1915043755);
                                            return;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -1856293071) {
                                            break label328;
                                        }

                                        var54 ^= 699623344;
                                        PlayerStateManager var34 = this;
                                        byte var46 = (byte)(462946646 ^ var54);
                                        var34.attacking = (var46 != 0);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -591394128) {
                                            var54 ^= 1115167087;
                                            PlayerStateManager var35 = this;
                                            byte var47 = (byte)(1507858489 ^ var54);
                                            var35.digging = (var47 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -822033974) {
                                                break label314;
                                            }

                                            var54 = 1434008645 ^ var54;
                                            PlayerStateManager var36 = this;
                                            byte var48 = (byte)(211362940 ^ var54);
                                            var36.placing = (var48 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1690903520) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1690903520) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (774954978 ^ var54)
                                                );

                                                int var75 = 325098110 ^ var54;
                                                throw new RuntimeException("double");
                                            }

                                            var54 = 2102737263 ^ var54;
                                            PlayerStateManager var37 = this;
                                            byte var49 = (byte)(1909202195 ^ var54);
                                            var37.swapping = (var49 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1906251621) {
                                                var54 = 907043027 ^ var54;
                                                PlayerStateManager var38 = this;
                                                byte var50 = (byte)(1205632448 ^ var54);
                                                var38.swinging = (var50 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1055124994) {
                                                    break label315;
                                                }

                                                var54 = 49085279 ^ var54;
                                                PlayerStateManager var39 = this;
                                                byte var51 = (byte)(1160808095 ^ var54);
                                                var39.inventory = (var51 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 696530170) {
                                                    var54 = 88006610 ^ var54;
                                                    return;
                                                }
                                                break label314;
                                            }
                                            break label328;
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -648776093) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (361156193 ^ var54)) {
                                            int var71 = 1242293055 ^ var54;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -591394128
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1489823166 ^ var54)) {
                                                var71 = 885154831 ^ var54;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -1856293071) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (989425318 ^ var54)) {
                                        int var83 = 1169472363 ^ var54;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1906251621
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (623229132 ^ var54)) {
                                            var83 = 2089739052 ^ var54;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1159732553
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (678167584 ^ var54)) {
                                                var83 = 728783286 ^ var54;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1378201871
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1684144801 ^ var54)
                                                    )
                                                 {
                                                    var83 = 166849050 ^ var54;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1889090472
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                            == (1401967712 ^ var54)) {
                                                        var83 = 688075994 ^ var54;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 696530170) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1699263381 ^ var54)) {
                                    int var76 = 1016693435 ^ var54;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 244725512
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (311670294 ^ var54)) {
                                        var76 = 485023985 ^ var54;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -822033974
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1962663129 ^ var54)) {
                                            var76 = 520401047 ^ var54;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -2119369094
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (871346117 ^ var54)) {
                                                var76 = 984490985 ^ var54;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1411589384
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (523442853 ^ var54)) {
                                                    var76 = 735611004 ^ var54;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1111545538
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                            == (1977913582 ^ var54)) {
                                                        var76 = 770722694 ^ var54;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -320779086
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                                == (1867837181 ^ var54)) {
                                                            var76 = 459379513 ^ var54;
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

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -160418382) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1811773284 ^ var54)) {
                                int var73 = 129607599 ^ var54;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1055124994
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (478710494 ^ var54)) {
                                    var73 = 333045698 ^ var54;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1601965986) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (320030831 ^ var54)) {
                            int var69 = 1206493223 ^ var54;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -108455623
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1842652143 ^ var54)) {
                                var69 = 875750750 ^ var54;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 575944355) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1018694193 ^ var54)) {
                        int var65 = 533793174 ^ var54;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -2034429312
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1181195638 ^ var54)) {
                            var65 = 1749984668 ^ var54;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1078718953) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1883009322 ^ var54)) {
                    int var63 = 2143333937 ^ var54;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -925554413
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (2077689648 ^ var54)) {
                        var63 = 1241700018 ^ var54;
                        throw new IOException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -994601208) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (503290285 ^ var54));

            int var10000 = 1381239787 ^ var54;
            throw new IllegalAccessException("double");
        }
    }

    static boolean isAttackAction(C02PacketUseEntity.Action par0) {
        int var6;
        label125: {
            var6 = 802900554 ^ 1055692258 ^ 1899396667;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 855195) {
                var6 ^= 546920637;
                C02PacketUseEntity.Action var1 = par0;
                C02PacketUseEntity.Action var2 = C02PacketUseEntity.Action.ATTACK;
                if (var1 != var2) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var6)) {
                            case 135027165:
                                break;
                            case 220734033:
                                var6 ^= 1543612238;
                            case 66399375:
                                byte var18 = (byte)(479813216 ^ var6);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -456461568) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -456461568) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (381565197 ^ var6));

                                    int var17 = 829691425 ^ var6;
                                    throw new RuntimeException("double");
                                }

                                var6 = 2002426631 ^ var6;
                                return (var18 != 0);
                            case 1602279253:
                            default:
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 515082699) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (36244103 ^ var6)) {
                                        int var15 = 1641709076 ^ var6;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 587550616
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1977397932 ^ var6)) {
                                            var15 = 843951237 ^ var6;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 80202098) {
                    var6 ^= 995630299;
                    byte var3 = (byte)(2076239348 ^ var6);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -569954389) {
                        break label125;
                    }

                    var6 = 404133068 ^ var6;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var6) != 24057992) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var7) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var6)) {
                            case 515082699:
                                var6 = 372130035 ^ var6;
                                break;
                            case 587550616:
                                var6 = 1905825849 ^ var6;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1346269613) {
                        break label125;
                    }

                    label116:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var6)) {
                            case 76584335:
                                var6 = 507245741 ^ var6;
                                return (var3 != 0);
                            case 327501138:
                            default:
                                break label116;
                            case 610528703:
                                break;
                            case 985327630:
                                return (var3 != 0);
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 855195) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (187922502 ^ var6)) {
                    int var10000 = 373119740 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 80202098
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1548754344 ^ var6)) {
                        var10000 = 1089298033 ^ var6;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1579035451
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (889643456 ^ var6)) {
                            var10000 = 1461899514 ^ var6;
                            throw new IOException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1346269613) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (336454573 ^ var6)) {
                int var13 = 592027741 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -569954389
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (106241837 ^ var6)) {
                    var13 = 1295317043 ^ var6;
                    throw new IOException("double");
                }
            }
        }
    }

    static {
        f1637[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1637[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f1637[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f1637[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f1637[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f1637[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f1637[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f1637[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f1637[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1637[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f1637[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f1637[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f1637[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(-6891035252426894650L).nextInt();
        f1634 = 2117226322 ^ var3;
    }

    public static String syuohbwavf(byte[] par0, int par1) {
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
            byte[] var27 = f1636;
            int var31 = var7;
            byte[] var34 = f1636;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m1438() {
        return new byte[]{65, 77, 122, 11, 5, 26, 121, 102, 2, 39, 36, 125, 45, 7, 78, 17, 42, 116, 38, 115, 71};
    }

    private static int m1439(int par0, int par1) {
        return par0 ^ par1;
    }
}
