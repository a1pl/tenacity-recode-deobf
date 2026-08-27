package dev.tenacity.module.impl.combat;


import dev.tenacity.event.impl.player.StrafeEvent;
import dev.tenacity.event.impl.player.MoveInputEvent;
import dev.tenacity.event.impl.player.UpdateEvent;
import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.utils.client.addons.mobends.util.SmoothVector3f;
import dev.tenacity.module.Category;
import dev.tenacity.module.Module;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.MovementInput;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class Stasis extends Module {
    static final int STASIS_TICKS = 45;
    static final int RELEASE_TICKS = 1;
    static final int PHASE_STASIS = 0;
    static final int PHASE_RELEASE = 1;
    private double f1084;
    private double f1085;
    private double f1086;
    private int f1087;
    private int f1088;
    private static int f1089;
    private transient int f1090;
    private static String[] f1091 = new String[15];

    public Stasis() {
        super("Stasis", Category.COMBAT, "Freezes movement and movement packets in short cycles.");
        int var7 = 1472342824 ^ 492228775;
        
        String var2 = "Stasis";
        Category var3 = Category.COMBAT;
        String var4 = "Freezes movement and movement packets in short cycles.";
        
        var7 = 1466837249 ^ var7;
        var7 = 1699962802 ^ 477907941 ^ Integer.parseInt("1691731673");
        this.f1090 = 429096788 ^ f1089;
        var7 = m956(var7, 2099888658);
        var7 = 1718787745 ^ var7;
    }

    @Override
    public void onEnable() {
        int var9 = 1552324837 ^ 1313360721 ^ 1910077491;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 415063099) {
            var9 = 1915981829 ^ var9;
            Stasis var1 = this;
            var1.m950();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1994269680) {
                var9 = 466230454 ^ var9;
                Stasis var3 = this;
                byte var2 = (byte)(183379764 ^ var9);
                var3.f1087 = var2;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1467038112) {
                    var9 = 1749730022 ^ var9;
                    Stasis var4 = this;
                    byte var6 = (byte)(1654973906 ^ var9);
                    var4.f1088 = var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 354889363) {
                        var9 = 1101492435 ^ var9;
                        Stasis var5 = this;
                        var5.onEnable();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 404531209) {
                            var9 = 902756822 ^ var9;
                        } else {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 404531209) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (14934795 ^ var9));

                            int var19 = 71416655 ^ var9;
                            throw new IllegalAccessException("double");
                        }
                    } else {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 354889363) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1342047808 ^ var9));

                        int var18 = 688684686 ^ var9;
                        throw new RuntimeException("double");
                    }
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1467038112) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (709916072 ^ var9));

                    int var17 = 1584609906 ^ var9;
                    throw new IOException("double");
                }
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1234475336) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (517426774 ^ var9)) {
                        int var15 = 605972005 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1994269680
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (982459665 ^ var9)) {
                            var15 = 573224251 ^ var9;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 415063099) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1530950006 ^ var9));

            int var10000 = 1868633702 ^ var9;
            throw new IllegalAccessException("double");
        }
    }

    @Override
    public void onDisable() {
        int var9 = 2028019633 ^ 1467310066 ^ 1910077491;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -227949694) {
            var9 ^= 468620570;
            Stasis var1 = this;
            var1.m951();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 756902738) {
                var9 = 1616433538 ^ var9;
                Stasis var3 = this;
                byte var2 = (byte)(637238504 ^ var9);
                var3.f1087 = var2;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 802940737) {
                    var9 = 721431781 ^ var9;
                    Stasis var4 = this;
                    byte var6 = (byte)(251351053 ^ var9);
                    var4.f1088 = var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 2010808424) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 2010808424) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (707013462 ^ var9));

                        int var17 = 2044926727 ^ var9;
                        throw new RuntimeException("double");
                    }

                    var9 = 1999747367 ^ var9;
                    Stasis var5 = this;
                    var5.onDisable();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -833140397) {
                        var9 = 1589964847 ^ var9;
                        return;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 802940737) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (666423677 ^ var9)) {
                        int var15 = 653869353 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -833140397
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (386167999 ^ var9)) {
                            var15 = 2029948647 ^ var9;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 946915369) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1177585177 ^ var9)) {
                int var10000 = 1623196233 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -227949694
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (376792740 ^ var9)) {
                    var10000 = 1975232804 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 756902738
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1528555191 ^ var9)) {
                        var10000 = 389525718 ^ var9;
                        throw new IOException();
                    }
                }
            }
        }
    }

    @Override
    public void onUpdateEvent(UpdateEvent par0) {
        int var40;
        label243: {
            label240: {
                label239: {
                    label238: {
                        label250: {
                            var40 = 1990985796 ^ 1563985059 ^ 1910077491;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -764434782) {
                                var40 = 375581625 ^ var40;
                                Stasis var2 = this;
                                byte var6 = (byte)((var2.isInGame()) ? 1 : 0);
                                if (var6 == (1278156653 ^ var40)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1635318634) {
                                        break label243;
                                    }

                                    var40 = 1280622286 ^ var40;
                                    Stasis var7 = this;
                                    byte var3 = (byte)(8102307 ^ var40);
                                    var7.toggleSilent((var3 != 0));
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 64818456) {
                                        var40 = 1446531239 ^ var40;
                                        return;
                                    }
                                    break label239;
                                }

                                var40 = 875541403 ^ var40;
                                Stasis var8 = this;
                                int var27 = var8.f1087;
                                byte var4 = (byte)(2013310199 ^ var40);
                                int var28 = var27 + var4;
                                var8.f1087 = var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1073387597) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -462479439) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (312611721 ^ var40)) {
                                            int var61 = 18535346 ^ var40;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1073387597
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (80032523 ^ var40)) {
                                                var61 = 1144791949 ^ var40;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                var40 = 183805903 ^ var40;
                                Stasis var9 = this;
                                int var10 = var9.f1088;
                                Stasis var29 = this;
                                int var30 = var29.f1087;
                                Stasis.PhaseStep var11 = nextPhaseStep(var10, var30);
                                Stasis.PhaseStep var5 = var11;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1751098933) {
                                    break label250;
                                }

                                var40 = 594332358 ^ var40;
                                Stasis var12 = this;
                                Stasis.PhaseStep var31 = var5;
                                int var32 = var31.phase;
                                var12.f1088 = var32;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1933176838) {
                                    break label238;
                                }

                                var40 = 870546042 ^ var40;
                                Stasis var13 = this;
                                Stasis.PhaseStep var33 = var5;
                                int var34 = var33.tickCounter;
                                var13.f1087 = var34;
                                label220:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 333306923) {
                                    var40 = 597180989 ^ var40;
                                    Stasis.PhaseStep var14 = var5;
                                    byte var15 = (byte)((var14.restoreMotion) ? 1 : 0);
                                    if (var15 != (1105459640 ^ var40)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 253742530) {
                                            break label238;
                                        }

                                        var40 = 778620938 ^ var40;
                                        Stasis var26 = this;
                                        var26.m951();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 2086227347) {
                                            break label220;
                                        }

                                        var40 = m956(var40, 1392953924);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var40) != 89314593) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var39) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var40)) {
                                                case -462479439:
                                                    var40 = 1461326751 ^ var40;
                                                    break;
                                                case 1862634952:
                                                    var40 = 1719091664 ^ var40;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1556054859) {
                                            break label243;
                                        }

                                        var40 = m956(var40, 1019540546);
                                    } else {
                                        label229:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var40)) {
                                                case 107563370:
                                                    break label229;
                                                case 134303809:
                                                    break;
                                                case 262795831:
                                                    var40 ^= 838389545;
                                                    break label229;
                                                case 1624696663:
                                                default:
                                                    break label239;
                                            }
                                        }

                                        Stasis.PhaseStep var16 = var5;
                                        byte var17 = (byte)((var16.saveMotion) ? 1 : 0);
                                        if (var17 != (1880831633 ^ var40)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -2133216117) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -2133216117) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (443305087 ^ var40)
                                                );

                                                int var54 = 1187987968 ^ var40;
                                                throw new RuntimeException("double");
                                            }

                                            var40 = 254105696 ^ var40;
                                            Stasis var18 = this;
                                            var18.m950();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -101484661) {
                                                break label220;
                                            }

                                            var40 = 678259418 ^ var40;
                                        } else {
                                            var40 = m956(var40, 659043002);
                                        }
                                    }

                                    Stasis var19 = this;
                                    byte var20 = (byte)((var19.m949()) ? 1 : 0);
                                    if (var20 == (1465058347 ^ var40)) {
                                        var40 = 1103766393 ^ var40;
                                        break label240;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1164435110) {
                                        break label239;
                                    }

                                    var40 = 1263853203 ^ var40;
                                    Stasis var21 = this;
                                    var21.m952();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -532752960) {
                                        var40 = 178191850 ^ var40;
                                        break label240;
                                    }
                                    break label250;
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 333306923) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1854873521 ^ var40)) {
                                    int var10000 = 184033389 ^ var40;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 2086227347
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1300180272 ^ var40)) {
                                        var10000 = 1836074190 ^ var40;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -101484661
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1726264118 ^ var40)) {
                                            var10000 = 1307441724 ^ var40;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1862634952
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1254728592 ^ var40)) {
                                                var10000 = 556572337 ^ var40;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -764434782
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1516141466 ^ var40)
                                                    )
                                                 {
                                                    var10000 = 1781633017 ^ var40;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -532752960) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1637296045 ^ var40)) {
                                int var59 = 410159281 ^ var40;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1751098933
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1384794744 ^ var40)) {
                                    var59 = 724874594 ^ var40;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1933176838) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (2038707166 ^ var40)) {
                            int var57 = 2037134038 ^ var40;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 253742530
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (57582065 ^ var40)) {
                                var57 = 657356517 ^ var40;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1164435110) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1949015375 ^ var40)) {
                        int var63 = 195843660 ^ var40;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1306556382
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1284922980 ^ var40)) {
                            var63 = 216723561 ^ var40;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 64818456
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (583757113 ^ var40)) {
                                var63 = 6541944 ^ var40;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 216794321
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1875669766 ^ var40)) {
                                    var63 = 1448912198 ^ var40;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }
            }

            Minecraft var22 = mc;
            EntityPlayerSP var23 = var22.thePlayer;
            byte var24 = (byte)((var23.onGround) ? 1 : 0);
            if (var24 != (379135826 ^ var40)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1261880688) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1261880688) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (1337094184 ^ var40));

                    int var56 = 1747067033 ^ var40;
                    throw new RuntimeException("double");
                }

                var40 = 523973962 ^ var40;
                Stasis var25 = this;
                byte var35 = (byte)(161616408 ^ var40);
                var25.toggleSilent((var35 != 0));
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1292931264) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1292931264) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (1432628868 ^ var40));

                    int var55 = 1415216205 ^ var40;
                    throw new IOException("double");
                }

                var40 = 675254914 ^ var40;
            } else {
                var40 = 923051976 ^ var40;
            }

            return;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1556054859) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (646207682 ^ var40)) {
                int var67 = 1797609577 ^ var40;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1635318634
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (291571227 ^ var40)) {
                    var67 = 2065198013 ^ var40;
                    throw new RuntimeException("double");
                }
            }
        }
    }


    public void onMoveInputEvent(MoveInputEvent par0) {
        int var11 = 559494437 ^ 381907967 ^ 1910077491;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 840562506) {
            var11 = 789235746 ^ var11;
            Stasis var2 = this;
            byte var3 = (byte)((var2.isInGame()) ? 1 : 0);
            if (var3 != (1766454987 ^ var11)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1246738011) {
                    var11 = 1799869180 ^ var11;
                    Stasis var4 = this;
                    byte var5 = (byte)((var4.m949()) ? 1 : 0);
                    if (var5 == (34481207 ^ var11)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 275849656) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 275849656) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (667827264 ^ var11));

                            int var21 = 1574013971 ^ var11;
                            throw new IOException("double");
                        }

                        var11 = 272815508 ^ var11;
                        return;
                    }

                    var11 = m956(var11, 327148994);
                    Minecraft var6 = mc;
                    EntityPlayerSP var7 = var6.thePlayer;
                    MovementInput var8 = var7.movementInput;
                    freezeInput(var8);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1953624152) {
                        var11 = 577422263 ^ var11;
                        return;
                    }
                }
            } else {
                label66:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                        case 201271136:
                            var11 = 2063927144 ^ var11;
                            return;
                        case 1586302329:
                            break;
                        case 1953649296:
                            return;
                        case 1963420470:
                        default:
                            break label66;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1838707432) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (2137138870 ^ var11)) {
                    int var17 = 1073690520 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1953624152
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (595117606 ^ var11)) {
                        var17 = 695962544 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1730670063
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (560829498 ^ var11)) {
                            var17 = 952788991 ^ var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1246738011
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1558871874 ^ var11)) {
                                var17 = 241660208 ^ var11;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 840562506) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (21196886 ^ var11));

            int var10000 = 342870645 ^ var11;
            throw new IllegalAccessException("double");
        }
    }


    public void onStrafeEvent(StrafeEvent par0) {
        int var9 = 905356811 ^ 561082070 ^ 1910077491;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 720734067) {
            var9 ^= 1909535627;
            Stasis var2 = this;
            byte var3 = (byte)((var2.isInGame()) ? 1 : 0);
            if (var3 == (344949605 ^ var9)) {
                var9 = m956(var9, 1682996701);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1535370456) {
                var9 = 919774230 ^ var9;
                Stasis var4 = this;
                byte var5 = (byte)((var4.m949()) ? 1 : 0);
                if (var5 == (576530291 ^ var9)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 317275033) {
                        var9 = 1384307147 ^ var9;
                        return;
                    }
                } else {
                    var9 = m956(var9, 1523832530);
                    StrafeEvent var6 = par0;
                    freezeStrafe(var6);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -998798069) {
                        var9 = 588839890 ^ var9;
                        return;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -2030045757) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1390398300 ^ var9)) {
                        int var15 = 1316063796 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -998798069
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1940142202 ^ var9)) {
                            var15 = 2015469373 ^ var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 317275033
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2115896246 ^ var9)) {
                                var15 = 1350385318 ^ var9;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 720734067) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (652422898 ^ var9)) {
                int var10000 = 446331877 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1535370456
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (497622938 ^ var9)) {
                    var10000 = 991512430 ^ var9;
                    throw new RuntimeException("double");
                }
            }
        }
    }


    public void onMoveEvent(SmoothVector3f par0) {
        int var9 = 100972179 ^ 1873614000 ^ 1910077491;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1014574976) {
            var9 = 2116666103 ^ var9;
            Stasis var2 = this;
            byte var3 = (byte)((var2.isInGame()) ? 1 : 0);
            if (var3 == (1717115111 ^ var9)) {
                var9 = m956(var9, 951044246);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 852019003) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -139033718) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (242451068 ^ var9)) {
                        int var16 = 2077656318 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 852019003
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (291314580 ^ var9)) {
                            var16 = 796398128 ^ var9;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            var9 = 1916868400 ^ var9;
            Stasis var4 = this;
            byte var5 = (byte)((var4.m949()) ? 1 : 0);
            if (var5 == (337121239 ^ var9)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1597997384) {
                    var9 = 1257168806 ^ var9;
                    return;
                }
            } else {
                var9 ^= 1881544642;
                SmoothVector3f var6 = par0;
                freezeMove(var6);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 569426091) {
                    var9 = 1269333875 ^ var9;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1597997384) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (775836203 ^ var9)) {
                int var10000 = 1302313673 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 569426091
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1703702228 ^ var9)) {
                    var10000 = 1933491278 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1014574976
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1387928884 ^ var9)) {
                        var10000 = 62232438 ^ var9;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }


    public void onPacketSendEvent(SendPacketEvent par0) {
        int var15 = 1109031610 ^ 1589554384 ^ 1910077491;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1810723531) {
            var15 = 829784460 ^ var15;
            Stasis var2 = this;
            byte var5 = (byte)((var2.isInGame()) ? 1 : 0);
            if (var5 == (1544040405 ^ var15)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -532578646) {
                    var15 = 300922570 ^ var15;
                    return;
                }
            } else {
                var15 = m956(var15, 965454089);
                SendPacketEvent var6 = par0;
                Packet var7 = var6.getPacket();
                Stasis var3 = this;
                int var10 = var3.f1088;
                Minecraft var4 = mc;
                EntityPlayerSP var11 = var4.thePlayer;
                int var12 = var11.hurtTime;
                byte var8 = (byte)((shouldCancelPacket(var7, var10, var12)) ? 1 : 0);
                if (var8 != (1703118556 ^ var15)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 740046563) {
                        var15 = 1426683596 ^ var15;
                        SendPacketEvent var9 = par0;
                        var9.cancel();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -2074640255) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -2074640255) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (2041720977 ^ var15));

                            int var21 = 1176528016 ^ var15;
                            throw new RuntimeException("double");
                        }

                        var15 = 66522254 ^ var15;
                        return;
                    }
                } else {
                    label65:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                            case 78557385:
                                var15 = 1459518018 ^ var15;
                                return;
                            case 237511508:
                                return;
                            case 1305695379:
                            default:
                                break label65;
                            case 2063503440:
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 740046563) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (845426366 ^ var15)) {
                    int var22 = 2138055979 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1866254586
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1456241922 ^ var15)) {
                        var22 = 997880754 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -532578646
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (441824779 ^ var15)) {
                            var22 = 1184620877 ^ var15;
                            throw new IOException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1810723531) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1151307342 ^ var15));

            int var10000 = 336146524 ^ var15;
            throw new IOException("double");
        }
    }

    @Override
    public String getSuffix() {
        int var6 = 401438135 ^ 48828571 ^ 1910077491;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 652798203) {
            var6 ^= 615582301;
            Stasis var1 = this;
            byte var2 = (byte)((var1.m949()) ? 1 : 0);
            if (var2 == (1080825666 ^ var6)) {
                var6 = m956(var6, 120288622);
                String var18 = vwyujwrbyw(m954(), m953(), var6);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 976949602) {
                    var6 = 1145818927 ^ var6;
                    return var18;
                }
            } else if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 56670738) {
                var6 = 216644897 ^ var6;
                String var3 = vwyujwrbyw(m955(), m953(), var6);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1680691994) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 409298968) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1449037428 ^ var6)) {
                            int var11 = 849019446 ^ var6;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1680691994
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1060075510 ^ var6)) {
                                var11 = 71747164 ^ var6;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                label98:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var6)) {
                        case 71480986:
                            var6 ^= 685412376;
                        case 1019811481:
                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var6) != 41477393) {
                                    throw null;
                                }

                                throw new IllegalAccessException();
                            } catch (IllegalAccessException var7) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var6)) {
                                    case 586798043:
                                        var6 = 766184119 ^ var6;
                                        break;
                                    case 780151994:
                                        var6 = m956(var6, 203699547);
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1335985762) {
                                var6 = 1257807311 ^ var6;
                                return var3;
                            }
                            break label98;
                        case 612133509:
                            break;
                        case 1812012018:
                        default:
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 586798043) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (1903587164 ^ var6));

                            int var10000 = 1153316294 ^ var6;
                            throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 652798203) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (965149827 ^ var6)) {
                int var13 = 882929548 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1335985762
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1516600520 ^ var6)) {
                    var13 = 2093796387 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 780151994
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (131149825 ^ var6)) {
                        var13 = 1691975817 ^ var6;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 56670738
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1598915211 ^ var6)) {
                            var13 = 1466893469 ^ var6;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 976949602
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (891370680 ^ var6)) {
                                var13 = 952416182 ^ var6;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean m949() {
        int var6 = 1601659839 ^ 1188235982 ^ 1910077491;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1139313171) {
            var6 = 628617039 ^ var6;
            Stasis var1 = this;
            int var2 = var1.f1088;
            if (var2 == (1292566029 ^ var6)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1750593642) {
                    var6 = 471215292 ^ var6;
                    byte var3 = (byte)(1360843440 ^ var6);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1998154358) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1998154358) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (1936434574 ^ var6));

                        int var14 = 13356477 ^ var6;
                        throw new IOException("double");
                    }

                    var6 = m956(var6, 1984237400);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var6) != 205404842) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var7) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var6)) {
                            case -232761173:
                                var6 = m956(var6, 938285862);
                                break;
                            case 986640201:
                                var6 = m956(var6, 1861275098);
                                break;
                            default:
                                throw new IOException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1296597402) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var6)) {
                                case 160828278:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 986640201) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (1280418012 ^ var6));

                                    int var13 = 1125593688 ^ var6;
                                    throw new IllegalAccessException("double");
                                case 246925003:
                                    var6 = 2040850651 ^ var6;
                                    return (var3 != 0);
                                case 399618605:
                                    return (var3 != 0);
                                case 791402914:
                            }
                        }
                    }
                }
            } else {
                var6 ^= 249389231;
                byte var20 = (byte)(1138204322 ^ var6);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 515699986) {
                    var6 = 1943692874 ^ var6;
                    return (var20 != 0);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1750593642) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (157556453 ^ var6)) {
                    int var15 = 230537319 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 515699986
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1588045473 ^ var6)) {
                        var15 = 770159359 ^ var6;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1296597402
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1285974145 ^ var6)) {
                            var15 = 1183086567 ^ var6;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -232761173
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (583174132 ^ var6)) {
                                var15 = 194784003 ^ var6;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -2140158143
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1906906379 ^ var6)) {
                                    var15 = 1649425917 ^ var6;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1139313171) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (1635209540 ^ var6));

            int var10000 = 1285448479 ^ var6;
            throw new IOException("double");
        }
    }

    private void m950() {
        int var19 = 1721708972 ^ 312441435 ^ 1910077491;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 784965152) {
            var19 ^= 1435957134;
            Minecraft var1 = mc;
            EntityPlayerSP var3 = var1.thePlayer;
            if (var3 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -2105662894) {
                    var19 = 1063286332 ^ var19;
                    return;
                }
            } else {
                var19 = m956(var19, 2037705240);
                Stasis var4 = this;
                Minecraft var2 = mc;
                EntityPlayerSP var7 = var2.thePlayer;
                double var8 = var7.motionX;
                var4.f1084 = var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1238987409) {
                    var19 ^= 1955100731;
                    Stasis var5 = this;
                    Minecraft var10 = mc;
                    EntityPlayerSP var11 = var10.thePlayer;
                    double var12 = var11.motionY;
                    var5.f1085 = var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -308628662) {
                        var19 ^= 1764575172;
                        Stasis var6 = this;
                        Minecraft var14 = mc;
                        EntityPlayerSP var15 = var14.thePlayer;
                        double var16 = var15.motionZ;
                        var6.f1086 = var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1527739031) {
                            var19 = 316909787 ^ var19;
                            return;
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 784965152) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (2080430833 ^ var19)) {
                int var10000 = 850821561 ^ var19;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 871222193
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (2126643519 ^ var19)) {
                    var10000 = 1537979536 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1238987409
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (532822926 ^ var19)) {
                        var10000 = 1245124510 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -2105662894
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (968038089 ^ var19)) {
                            var10000 = 818345716 ^ var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -308628662
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (2140774236 ^ var19)) {
                                var10000 = 1786201618 ^ var19;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 2038272947
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1007098260 ^ var19)) {
                                    var10000 = 924786480 ^ var19;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1527739031
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (787591739 ^ var19)) {
                                        var10000 = 362612720 ^ var19;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void m951() {
        int var19;
        label74: {
            var19 = 1890608185 ^ 1729587524 ^ 1910077491;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 871606899) {
                var19 ^= 599765618;
                Minecraft var1 = mc;
                EntityPlayerSP var3 = var1.thePlayer;
                if (var3 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 772684258) {
                        var19 = 294098274 ^ var19;
                        return;
                    }
                    break label74;
                }

                label68:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var19)) {
                        case 25660522:
                            break;
                        case 120010693:
                            var19 ^= 269425491;
                        case 1430828054:
                            Minecraft var4 = mc;
                            EntityPlayerSP var5 = var4.thePlayer;
                            Stasis var2 = this;
                            double var10 = var2.f1084;
                            var5.motionX = var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1367940230) {
                                var19 ^= 589816341;
                                Minecraft var6 = mc;
                                EntityPlayerSP var7 = var6.thePlayer;
                                Stasis var12 = this;
                                double var13 = var12.f1085;
                                var7.motionY = var13;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -1219890221) {
                                    break label74;
                                }

                                var19 ^= 907464035;
                                Minecraft var8 = mc;
                                EntityPlayerSP var9 = var8.thePlayer;
                                Stasis var15 = this;
                                double var16 = var15.f1086;
                                var9.motionZ = var16;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 134191306) {
                                    var19 = 776389557 ^ var19;
                                    return;
                                }
                            }
                        case 1610337633:
                        default:
                            break label68;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 134191306) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (956540719 ^ var19)) {
                    int var10000 = 1007943528 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1367940230
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1365250933 ^ var19)) {
                        var10000 = 2097719854 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1573743886
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1170592472 ^ var19)) {
                            var10000 = 527574205 ^ var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 871606899
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (248744804 ^ var19)) {
                                var10000 = 434228986 ^ var19;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 772684258) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (18846365 ^ var19)) {
                int var25 = 145571147 ^ var19;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1976141155
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1869780318 ^ var19)) {
                    var25 = 539569264 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1219890221
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1367829750 ^ var19)) {
                        var25 = 1453410709 ^ var19;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    private void m952() {
        int var19 = 1526801454 ^ 1412858881 ^ 1910077491;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -143212317) {
            var19 ^= 469365495;
            Stasis.MotionValues var1 = frozenMotion();
            Stasis.MotionValues var3 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 683235163) {
                var19 = 1173423294 ^ var19;
                Minecraft var4 = mc;
                EntityPlayerSP var5 = var4.thePlayer;
                Stasis.MotionValues var2 = var3;
                double var10 = var2.x;
                var5.motionX = var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 120681129) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 70200649) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (848199208 ^ var19)) {
                            int var26 = 1447924615 ^ var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 120681129
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1731298694 ^ var19)) {
                                var26 = 1527873504 ^ var19;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                var19 = 480290482 ^ var19;
                Minecraft var6 = mc;
                EntityPlayerSP var7 = var6.thePlayer;
                Stasis.MotionValues var12 = var3;
                double var13 = var12.y;
                var7.motionY = var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -499890375) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -499890375) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (45050103 ^ var19));

                    int var25 = 1826924817 ^ var19;
                    throw new RuntimeException("double");
                }

                var19 = 1769198332 ^ var19;
                Minecraft var8 = mc;
                EntityPlayerSP var9 = var8.thePlayer;
                Stasis.MotionValues var15 = var3;
                double var16 = var15.z;
                var9.motionZ = var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1448423206) {
                    var19 = 1974517682 ^ var19;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 683235163) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (756990362 ^ var19)) {
                int var10000 = 331975468 ^ var19;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -143212317
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1944205266 ^ var19)) {
                    var10000 = 169950877 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1448423206
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (976864998 ^ var19)) {
                        var10000 = 175865912 ^ var19;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    static Stasis.PhaseStep nextPhaseStep(int par0, int par1) {
        int var26 = 1623554614 ^ 2025972778 ^ 1749682023;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -2106274853) {
            label119: {
                var26 = 1940049051 ^ var26;
                int var2 = par0;
                if (var2 == (65820128 ^ var26)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 526561024) {
                        var26 ^= 435858749;
                        int var8 = par1;
                        byte var3 = (byte)(437713136 ^ var26);
                        if (var8 < var3) {
                            var26 ^= 1928555929;
                            break label119;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -793262360) {
                            var26 = 340558665 ^ var26;
                            byte var4 = (byte)(240810901 ^ var26);
                            byte var5 = (byte)(240810900 ^ var26);
                            byte var6 = (byte)(240810901 ^ var26);
                            byte var7 = (byte)(240810900 ^ var26);
                            return new Stasis.PhaseStep(var4, var5, (var6 != 0), (var7 != 0));
                        }
                    }
                } else {
                    label105:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                            case 61707118:
                                var26 ^= 1795801252;
                                break label119;
                            case 574274138:
                            default:
                                break label105;
                            case 806840650:
                                break;
                            case 1557090252:
                                break label119;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -793262360) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (21825136 ^ var26)) {
                        int var31 = 1014502570 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 526561024
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1164696859 ^ var26)) {
                            var31 = 158343535 ^ var26;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }

            int var10 = par0;
            byte var14 = (byte)(1759876421 ^ var26);
            if (var10 == var14) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1194109475) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1194109475) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (2048329470 ^ var26)) {
                            int var35 = 1247840380 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -9469536
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (671852290 ^ var26)) {
                                var35 = 66895854 ^ var26;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                var26 = 128108855 ^ var26;
                int var11 = par1;
                byte var15 = (byte)(1866947698 ^ var26);
                if (var11 >= var15) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 2050679707) {
                        var26 = 1890233415 ^ var26;
                        byte var16 = (byte)(535687220 ^ var26);
                        byte var18 = (byte)(535687220 ^ var26);
                        byte var20 = (byte)(535687220 ^ var26);
                        byte var22 = (byte)(535687221 ^ var26);
                        return new Stasis.PhaseStep(var16, var18, (var20 != 0), (var22 != 0));
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 2050679707) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (675835629 ^ var26));

                    int var34 = 1567970612 ^ var26;
                    throw new RuntimeException("double");
                }

                var26 = 2446731 ^ var26;
            } else {
                label85:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                        case 187334717:
                            break;
                        case 188529110:
                            var26 ^= 126327996;
                        case 726299891:
                            break label85;
                        case 2098493790:
                        default:
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1926487200) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1235529695 ^ var26));

                            int var33 = 1384783797 ^ var26;
                            throw new RuntimeException("double");
                    }
                }
            }

            int var17 = par0;
            int var19 = par1;
            byte var21 = (byte)(1868696056 ^ var26);
            byte var23 = (byte)(1868696056 ^ var26);
            return new Stasis.PhaseStep(var17, var19, (var21 != 0), (var23 != 0));
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -2106274853) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1548894581 ^ var26));

            int var10000 = 799298407 ^ var26;
            throw new RuntimeException("double");
        }
    }

    static boolean shouldCancelPacket(Packet<?> par0, int par1, int par2) {
        int var16 = 98855620 ^ 127418079 ^ 1749682023;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1370659811) {
            var16 = 913089476 ^ var16;
            int var3 = par1;
            byte var4 = (byte)(1549463737 ^ var16);
            if (var3 == var4) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -489191998) {
                    var16 = 264431433 ^ var16;
                    return (((byte)(1402476529 ^ var16)) != 0);
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -489191998) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (675808731 ^ var16));

                int var36 = 888070825 ^ var16;
                throw new IllegalAccessException("double");
            } else {
                var16 = m956(var16, 801339088);
                int var6 = par2;
                if (var6 != (1939441256 ^ var16)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1664339133) {
                        var16 = 1089656629 ^ var16;
                        return (((byte)(862671197 ^ var16)) != 0);
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1664339133) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (2096274779 ^ var16));

                    int var35 = 1972330538 ^ var16;
                    throw new IOException("double");
                } else {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                            case 267978736:
                                var16 ^= 180471637;
                            case 287205392:
                                label185: {
                                    Packet var7 = par0;
                                    byte var8 = (byte)((var7 instanceof C03PacketPlayer) ? 1 : 0);
                                    if (var8 == (2035827005 ^ var16)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -893253141) {
                                            var16 = 2055379103 ^ var16;
                                            return (((byte)(64674210 ^ var16)) != 0);
                                        }
                                    } else {
                                        var16 = m956(var16, 1193924710);
                                        Packet var10 = par0;
                                        byte var11 = (byte)((var10 instanceof C03PacketPlayer.C05PacketPlayerLook) ? 1 : 0);
                                        if (var11 == (1047632219 ^ var16)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -208876839) {
                                                break label185;
                                            }

                                            var16 ^= 1430333816;
                                            byte var37 = (byte)(1798352930 ^ var16);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1501921563) {
                                                var16 = m956(var16, 2130454420);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var16) != 171733054) {
                                                        throw null;
                                                    }

                                                    throw new IOException();
                                                } catch (IOException var17) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var16)) {
                                                        case -1369129544:
                                                            var16 = m956(var16, 86519097);
                                                            break;
                                                        case -525816469:
                                                            var16 = 1827778339 ^ var16;
                                                            break;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -2027563920) {
                                                    var16 = m956(var16, 1243386997);
                                                    return (var37 != 0);
                                                }
                                                break label185;
                                            }
                                        } else {
                                            label203: {
                                                label156:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                                                        case 150742865:
                                                            var16 ^= 1557522942;
                                                        case 368941012:
                                                            break label156;
                                                        case 1562204319:
                                                        default:
                                                            break label203;
                                                        case 1771806392:
                                                    }
                                                }

                                                byte var12 = (byte)(1654943909 ^ var16);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 354649387) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 354649387) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var16)
                                                            != (1116908154 ^ var16)
                                                    );

                                                    int var27 = 461932780 ^ var16;
                                                    throw new IOException("double");
                                                }

                                                var16 = 945577566 ^ var16;
                                                return (var12 != 0);
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1501921563) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (743411681 ^ var16)) {
                                            int var31 = 1598301270 ^ var16;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -525816469
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1152201926 ^ var16)) {
                                                var31 = 1440542241 ^ var16;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1665089654
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1955107324 ^ var16)
                                                    )
                                                 {
                                                    var31 = 1793665096 ^ var16;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -893253141
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16)
                                                            == (1581765072 ^ var16)) {
                                                        var31 = 1757829052 ^ var16;
                                                        throw new IOException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -208876839) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1266528982 ^ var16)) {
                                        int var28 = 274166707 ^ var16;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1369129544
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (810860037 ^ var16)) {
                                            var28 = 2047263825 ^ var16;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -2027563920
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1868353345 ^ var16)) {
                                                var28 = 194475515 ^ var16;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            case 902162806:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -675186726) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (994904254 ^ var16));

                                int var26 = 37298452 ^ var16;
                                throw new IOException("double");
                            case 1103027431:
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1370659811) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (43605371 ^ var16));

            int var10000 = 726966882 ^ var16;
            throw new IOException("double");
        }
    }

    static Stasis.MotionValues frozenMotion() {
        int var8 = 1460776991 ^ 779684328 ^ 1749682023;
        var8 = 111998122 ^ var8;
        double var1 = 0.0;
        double var3 = 0.0;
        double var5 = 0.0;
        return new Stasis.MotionValues(var1, var3, var5);
    }

    static void freezeInput(MovementInput par0) {
        int var13;
        label73: {
            var13 = 1700002349 ^ 1036566206 ^ 1749682023;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -2037768287) {
                var13 = 99774772 ^ var13;
                MovementInput var1 = par0;
                if (var1 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1457940991) {
                        var13 = 206992220 ^ var13;
                        return;
                    }
                    break label73;
                }

                var13 ^= 491038234;
                MovementInput var3 = par0;
                float var2 = 0.0F;
                var3.moveForward = var2;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1128048337) {
                    break label73;
                }

                var13 = 1271359258 ^ var13;
                MovementInput var4 = par0;
                float var7 = 0.0F;
                var4.moveStrafe = var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 487038467) {
                    var13 ^= 1363839128;
                    MovementInput var5 = par0;
                    byte var8 = (byte)(854227800 ^ var13);
                    var5.jump = (var8 != 0);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1756112191) {
                        var13 = 1706770428 ^ var13;
                        MovementInput var6 = par0;
                        byte var9 = (byte)(1464943780 ^ var13);
                        var6.sneak = (var9 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1165351646) {
                            var13 = 974524372 ^ var13;
                            return;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1165351646) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (2050953534 ^ var13));

                        int var19 = 410417186 ^ var13;
                        throw new RuntimeException("double");
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -2037768287) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1527811772 ^ var13)) {
                    int var10000 = 766781694 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1756112191
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (414272294 ^ var13)) {
                        var10000 = 981048456 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 487038467
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (990986643 ^ var13)) {
                            var10000 = 805498424 ^ var13;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1457940991) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1556209157 ^ var13)) {
                int var20 = 1752921435 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1128048337
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (951219634 ^ var13)) {
                    var20 = 1223557192 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -878048031
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (332391877 ^ var13)) {
                        var20 = 527756109 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1782209411
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1284999755 ^ var13)) {
                            var20 = 2036554813 ^ var13;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    static void freezeStrafe(StrafeEvent par0) {
        int var8 = 1864405780 ^ 502823728 ^ 1749682023;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -728270312) {
            var8 = 576351870 ^ var8;
            StrafeEvent var1 = par0;
            if (var1 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -968619543) {
                    var8 = 662667650 ^ var8;
                    return;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1256352551) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1147130399 ^ var8)) {
                        int var15 = 1552580974 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -968619543
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (161549839 ^ var8)) {
                            var15 = 1193465150 ^ var8;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            var8 = m956(var8, 1979795108);
            StrafeEvent var3 = par0;
            float var2 = 0.0F;
            var3.setForward(var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1984838858) {
                var8 ^= 372390535;
                StrafeEvent var4 = par0;
                float var5 = 0.0F;
                var4.setStrafe(var5);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -941627150) {
                    var8 = 1851281285 ^ var8;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -38271496) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (58981703 ^ var8)) {
                int var10000 = 172300518 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1984838858
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (973249156 ^ var8)) {
                    var10000 = 1288638318 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -941627150
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1575633024 ^ var8)) {
                        var10000 = 1269073703 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -728270312
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (338279786 ^ var8)) {
                            var10000 = 1174197387 ^ var8;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    static void freezeMove(SmoothVector3f par0) {
        int var12 = 1478507960 ^ 1348683893 ^ 1749682023;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 4953427) {
            var12 ^= 412080148;
            SmoothVector3f var1 = par0;
            if (var1 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1003137549) {
                    var12 = 1304212467 ^ var12;
                    return;
                }
            } else {
                var12 = m956(var12, 98853134);
                SmoothVector3f var4 = par0;
                double var2 = 0.0;
                var4.setX(var2);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -350855805) {
                    var12 = 687819279 ^ var12;
                    SmoothVector3f var5 = par0;
                    double var7 = 0.0;
                    var5.setY(var7);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1393816070) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1393816070) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (569461435 ^ var12));

                        int var20 = 465178302 ^ var12;
                        throw new RuntimeException("double");
                    }

                    var12 = 251555117 ^ var12;
                    SmoothVector3f var6 = par0;
                    double var9 = 0.0;
                    var6.setZ(var9);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -618699630) {
                        var12 = 1379226564 ^ var12;
                        return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 4953427) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (408630804 ^ var12)) {
                int var10000 = 378385593 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1445934487
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (266878060 ^ var12)) {
                    var10000 = 1157519563 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1003137549
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2137065986 ^ var12)) {
                        var10000 = 1570750452 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -618699630
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1836566020 ^ var12)) {
                            var10000 = 53881001 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -350855805
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (437275584 ^ var12)) {
                                var10000 = 41507341 ^ var12;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        f1091[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f1091[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f1091[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f1091[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f1091[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f1091[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f1091[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f1091[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f1091[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f1091[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f1091[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f1091[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f1091[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f1091[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f1091[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(-4014989234214097085L).nextInt();
        f1089 = -1729994321 ^ var3;
    }

    public static String vwyujwrbyw(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m953() {
        return new byte[]{
            48,
            85,
            117,
            60,
            65,
            77,
            3,
            121,
            51,
            72,
            33,
            47,
            66,
            41,
            24,
            78,
            27,
            14,
            90,
            34,
            105,
            112,
            126,
            115,
            2,
            61,
            120,
            8,
            76,
            94,
            111,
            95,
            16,
            41,
            16,
            73,
            101,
            52,
            36,
            43,
            54,
            96,
            24,
            20,
            12,
            96,
            54,
            49,
            88,
            70,
            24,
            88,
            86,
            123,
            34,
            90,
            54,
            106,
            101,
            74,
            22,
            27,
            99,
            23,
            27,
            84,
            117,
            72,
            8,
            18,
            85,
            32,
            87,
            57
        };
    }

    private static byte[] m954() {
        return new byte[]{-1, -101, 76, 91, 121, 30, 51, 32, 1, 25, 16, 127, 123, 111, 32, 29};
    }

    private static byte[] m955() {
        return new byte[]{-1, -104, 77, 92, 121, 11, 59, 43, 1, 8, 16, 116, 122, 105};
    }

    private static int m956(int par0, int par1) {
        return par0 ^ par1;
    }

    static final class MotionValues {
        double x;
        double y;
        double z;
        private static int f1264;
        private transient int f1265;
        private static String[] f1266 = new String[19];

        MotionValues(double par0, double par1, double par2) {
        super();
            int var18 = 1147969110 ^ 511253163;
            
            
            var18 = 1902517565 ^ var18;
            var18 = 1965701860 ^ 1618447510 ^ Integer.parseInt("1043214258");
            this.f1265 = 45586856 ^ f1264;
            var18 = 1639011848 ^ var18;
            var18 = 41682498 ^ var18;
            Stasis.MotionValues var10 = this;
            double var8 = par0;
            var10.x = var8;
            var18 = 1120542166 ^ var18;
            Stasis.MotionValues var11 = this;
            double var13 = par2;
            var11.y = var13;
            var18 = 893222509 ^ var18;
            Stasis.MotionValues var12 = this;
            double var15 = par21;
            var12.z = var15;
            var18 = 812594835 ^ var18;
        }

        static {
            f1266[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1266[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
            f1266[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
            f1266[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
            f1266[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
            f1266[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
            f1266[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
            f1266[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
            f1266[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
            f1266[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
            f1266[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
            f1266[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
            f1266[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
            f1266[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
            f1266[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
            f1266[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
            f1266[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
            f1266[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
            f1266[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            int var3 = new Random(282726113042960551L).nextInt();
            f1264 = -1238813934 ^ var3;
        }
    }

    static final class PhaseStep {
        int phase;
        int tickCounter;
        boolean restoreMotion;
        boolean saveMotion;
        private static int f1247;
        private transient int f1248;
        private static String[] f1249 = new String[19];

        PhaseStep(int par0, int par1, boolean par2, boolean par3) {
        super();
            int var16 = 1130886880 ^ 1486095530;
            
            
            var16 = m1070(var16, 643793071);
            var16 = 2059144714 ^ 388683854 ^ Integer.parseInt("1346020513");
            this.f1248 = 566545299 ^ f1247;
            var16 = m1070(var16, 856508780);
            var16 = 5528224 ^ var16;
            Stasis.PhaseStep var7 = this;
            int var6 = par0;
            var7.phase = var6;
            var16 = 221401556 ^ var16;
            Stasis.PhaseStep var8 = this;
            int var11 = par1;
            var8.tickCounter = var11;
            var16 = 516241166 ^ var16;
            Stasis.PhaseStep var9 = this;
            boolean var12 = par2;
            var9.restoreMotion = var12;
            var16 = 1885586923 ^ var16;
            Stasis.PhaseStep var10 = this;
            boolean var13 = par3;
            var10.saveMotion = var13;
            var16 = 901145349 ^ var16;
        }

        static {
            f1249[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1249[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
            f1249[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
            f1249[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
            f1249[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
            f1249[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
            f1249[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
            f1249[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
            f1249[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
            f1249[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
            f1249[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
            f1249[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
            f1249[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
            f1249[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
            f1249[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
            f1249[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
            f1249[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
            f1249[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
            f1249[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            int var3 = new Random(7732599341863093119L).nextInt();
            f1247 = 2055063175 ^ var3;
        }

        private static int m1070(int par0, int par1) {
            return par1 ^ par0;
        }
    }
}
