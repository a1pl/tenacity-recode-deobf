package dev.tenacity.module.impl.misc;


import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class NoRotate extends Module {
    private ModeSetting f1949;
    private BooleanSetting f1950;
    private static int f1951;
    private transient int f1952;
    private static String[] f1953 = new String[17];


    public void onPacketReceiveEvent(ReceivePacketEvent par0) {
        int var69;
        label347: {
            label348: {
                label316: {
                    label328: {
                        var69 = 1510689846 ^ 270327315 ^ 306455696;
                        label288:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == -1029851734) {
                            var69 = 1805863589 ^ var69;
                            Minecraft var2 = mc;
                            EntityPlayerSP var13 = var2.thePlayer;
                            if (var13 == null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == -1618485119) {
                                    var69 = 959483841 ^ var69;
                                    return;
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -1618485119) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != (1846084603 ^ var69));

                                int var98 = 1860486814 ^ var69;
                                throw new IOException("double");
                            }

                            var69 = m1914(var69, 1142630539);
                            ReceivePacketEvent var14 = par0;
                            Packet var15 = var14.getPacket();
                            byte var16 = (byte)((var15 instanceof S08PacketPlayerPosLook) ? 1 : 0);
                            if (var16 == (2011944091 ^ var69)) {
                                var69 = m1914(var69, 1377715819);
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -1084316453) {
                                break label328;
                            }

                            var69 ^= 86244103;
                            ReceivePacketEvent var17 = par0;
                            Packet var18 = var17.getPacket();
                            S08PacketPlayerPosLook var19 = (S08PacketPlayerPosLook)var18;
                            S08PacketPlayerPosLook var10 = var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -1774093085) {
                                break label328;
                            }

                            var69 = 2081525667 ^ var69;
                            NoRotate var20 = this;
                            ModeSetting var21 = var20.f1949;
                            String var22 = var21.getMode();
                            String var11 = var22;
                            byte var23 = (byte)(-249143360 ^ var69);
                            byte var12 = var23;
                            String var24 = var11;
                            int var25 = var24.hashCode();
                            int var64 = var25 ^ var69;
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                case 50885742:
                                    var69 = m1914(var69, 656131094);
                                    String var37 = var11;
                                    String var46 = mygcwvwzeq(m1912(), m1911(), var69);
                                    byte var38 = (byte)((var37.equals(var46)) ? 1 : 0);
                                    if (var38 != (700605481 ^ var69)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 1309876553) {
                                            break label288;
                                        }

                                        var69 ^= 1254230961;
                                        byte var39 = (byte)(1660972952 ^ var69);
                                        var12 = var39;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 402881731) {
                                            break label288;
                                        }

                                        label302:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var69)) {
                                                case 265337654:
                                                    var69 ^= 1456149322;
                                                    break label302;
                                                case 295457899:
                                                default:
                                                    break label288;
                                                case 458949116:
                                                    break label302;
                                                case 1515999607:
                                            }
                                        }

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var69) != 138048541) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var66) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var69)) {
                                                case -1369708911:
                                                    var69 ^= 855536295;
                                                    break;
                                                case 1168429256:
                                                    var69 ^= 260150380;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 967340968) {
                                            break label288;
                                        }

                                        var69 = m1914(var69, 1167580053);
                                    } else {
                                        var69 = 1801499081 ^ var69;
                                    }
                                    break;
                                case 175992985:
                                    var69 = 1280796531 ^ var69;
                                    String var26 = var11;
                                    String var3 = mygcwvwzeq(m1913(), m1911(), var69);
                                    byte var27 = (byte)((var26.equals(var3)) ? 1 : 0);
                                    if (var27 != (1116653388 ^ var69)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 343292514) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 343292514) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != (272186955 ^ var69));

                                            int var81 = 745455944 ^ var69;
                                            throw new RuntimeException("double");
                                        }

                                        var69 = 1865243097 ^ var69;
                                        byte var28 = (byte)(765697684 ^ var69);
                                        var12 = var28;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 1830614185) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 1830614185) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != (1445623928 ^ var69));

                                            int var10000 = 1078616091 ^ var69;
                                            throw new RuntimeException("double");
                                        }

                                        var69 = 1862355829 ^ var69;
                                    } else {
                                        var69 = m1914(var69, 2888364);
                                    }
                                    break;
                                default:
                                    label311:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var69)) {
                                            case 214280355:
                                                var69 ^= 1283159519;
                                            case 690469644:
                                                break label311;
                                            case 776458412:
                                                break;
                                            case 2036564094:
                                            default:
                                                break label316;
                                        }
                                    }
                            }

                            byte var29 = var12;
                            var64 = var29 ^ var69;
                            label295:
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                case 18562240:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var69)) {
                                            case 18562240:
                                                var69 ^= 822624975;
                                            case 316144043:
                                                S08PacketPlayerPosLook var30 = var10;
                                                Minecraft var40 = mc;
                                                EntityPlayerSP var41 = var40.thePlayer;
                                                float var42 = var41.rotationYaw;
                                                var30.setYaw(var42);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -1655391877) {
                                                    break label347;
                                                }

                                                var69 ^= 1348935367;
                                                S08PacketPlayerPosLook var31 = var10;
                                                Minecraft var43 = mc;
                                                EntityPlayerSP var44 = var43.thePlayer;
                                                float var45 = var44.rotationPitch;
                                                var31.setPitch(var45);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 510414657) {
                                                    break label347;
                                                }

                                                var69 = 2077440134 ^ var69;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -1057649806) {
                                                    break label288;
                                                }

                                                var69 = 1115038336 ^ var69;

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var69) != 53118197) {
                                                        throw null;
                                                    }

                                                    throw new RuntimeException();
                                                } catch (RuntimeException var65) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var69)) {
                                                        case -750477456:
                                                            var69 = m1914(var69, 2035496979);
                                                            break;
                                                        case 1556958651:
                                                            var69 = m1914(var69, 144835146);
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 433938411) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 433938411
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var69)
                                                                != (166459910 ^ var69)
                                                        );

                                                        int var87 = 1414085005 ^ var69;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    var69 = m1914(var69, 1522629275);
                                                    break label295;
                                                }
                                            case 1246463199:
                                                break;
                                            case 1448108280:
                                            default:
                                                break label348;
                                        }
                                    }
                                case 18562241:
                                    var69 = m1914(var69, 1502309521);
                                    ReceivePacketEvent var36 = par0;
                                    var36.cancel();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -649213048) {
                                        break label348;
                                    }

                                    var69 ^= 584280087;
                                    break;
                                default:
                                    var69 = m1914(var69, 2069365894);
                            }

                            NoRotate var32 = this;
                            BooleanSetting var33 = var32.f1950;
                            byte var34 = (byte)((var33.isEnabled()) ? 1 : 0);
                            if (var34 == (972738918 ^ var69)) {
                                var69 = 470762390 ^ var69;
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == -808023247) {
                                var69 = 536253112 ^ var69;
                                C03PacketPlayer.C06PacketPlayerPosLook var35 = new C03PacketPlayer.C06PacketPlayerPosLook(
                                    var48, var51, var54, var56, var57, var59
                                );
                                Minecraft var4 = mc;
                                EntityPlayerSP var47 = var4.thePlayer;
                                double var48 = var47.posX;
                                Minecraft var5 = mc;
                                EntityPlayerSP var50 = var5.thePlayer;
                                double var51 = var50.posY;
                                Minecraft var6 = mc;
                                EntityPlayerSP var53 = var6.thePlayer;
                                double var54 = var53.posZ;
                                S08PacketPlayerPosLook var7 = var10;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 811736817) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != 811736817) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != (2116211809 ^ var69));

                                    int var86 = 584913926 ^ var69;
                                    throw new IOException("double");
                                }

                                var69 = 1577303133 ^ var69;
                                float var56 = var7.getYaw();
                                S08PacketPlayerPosLook var8 = var10;
                                float var57 = var8.getPitch();
                                Minecraft var9 = mc;
                                EntityPlayerSP var58 = var9.thePlayer;
                                boolean var59 = var58.onGround;
                                
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == -1065354213) {
                                    var69 ^= 1548382601;
                                    PacketUtils.sendPacketNoEvent(var35);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == 573337681) {
                                        var69 = 28318970 ^ var69;
                                        return;
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -1065354213) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (177702594 ^ var69)) {
                                        int var84 = 1491715215 ^ var69;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == 573337681
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (477220483 ^ var69)) {
                                            var84 = 65556277 ^ var69;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                            break label316;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -1057649806) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (611515319 ^ var69)) {
                                int var88 = 1713259126 ^ var69;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == 1309876553
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (133570279 ^ var69)) {
                                    var88 = 545968196 ^ var69;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == 967340968
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (444095437 ^ var69)) {
                                        var88 = 1835947055 ^ var69;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == -1029851734
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (1531790485 ^ var69)) {
                                            var88 = 1306681235 ^ var69;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == 402881731
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (1337999417 ^ var69)) {
                                                var88 = 1978427618 ^ var69;
                                                throw new IOException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -1774093085) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (1726117791 ^ var69)) {
                            int var96 = 1446605043 ^ var69;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == -1084316453
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (1293974434 ^ var69)) {
                                var96 = 1179236203 ^ var69;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -808023247) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != (1162020752 ^ var69));

                int var83 = 1888777439 ^ var69;
                throw new IllegalAccessException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -649213048) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != (215659318 ^ var69));

            int var82 = 145629916 ^ var69;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) != -1655391877) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (1110930249 ^ var69)) {
                int var93 = 2104257602 ^ var69;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == -1369708911
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (1596447064 ^ var69)) {
                    var93 = 266887383 ^ var69;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == 510414657
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var69) == (93691058 ^ var69)) {
                        var93 = 2066292890 ^ var69;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    public NoRotate() {
        super("NoRotate", Category.MISC, "Prevents servers from rotating you");
        int var27 = 682262289 ^ 953842953;
        
        String var2 = "NoRotate";
        Category var3 = Category.MISC;
        String var4 = "Prevents servers from rotating you";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var27)) {
                case 265884798:
                    var27 = 715516629 ^ var27;
                case 2147184571:
                    var27 = 1115448817 ^ 1461201559 ^ Integer.parseInt("800171947");
                    this.f1952 = 829118475 ^ f1951;
                    var27 = 104059553 ^ var27;
                    var27 = 627049558 ^ var27;
                    NoRotate var9 = this;
                    String var16 = "Mode";
                    String var5 = "Normal";
                    byte var6 = 2;
                    String[] var22 = new String[var6];
                    byte var7 = 0;
                    String var8 = "Normal";
                    var22[var7] = var8;
                    byte var23 = 1;
                    String var24 = "Cancel";
                    var22[var23] = var24;
                    ModeSetting var12 = new ModeSetting(var16, var5, var22);
                    var9.f1949 = var12;
                    var27 = 1421824465 ^ var27;
                    NoRotate var10 = this;
                    String var17 = "Fake Update";
                    boolean var19 = false;
                    BooleanSetting var13 = new BooleanSetting(var17, var19);
                    var10.f1950 = var13;
                    var27 = 718197942 ^ var27;
                    NoRotate var11 = this;
                    byte var14 = 1;
                    Setting[] var15 = new Setting[var14];
                    byte var18 = 0;
                    NoRotate var20 = this;
                    BooleanSetting var21 = var20.f1950;
                    var15[var18] = var21;
                    var11.addSettings(var15);
                    var27 = 850985626 ^ var27;
                    return;
                case 1610400750:
                default:
                    throw new IOException();
                case 1806740943:
            }
        }
    }

    static {
        f1953[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1953[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1953[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1953[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1953[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1953[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1953[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1953[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1953[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1953[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1953[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1953[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1953[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1953[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1953[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1953[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1953[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(6600866616067402017L).nextInt();
        f1951 = 1911456337 ^ var3;
    }

    public static String mygcwvwzeq(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1911() {
        return new byte[]{
            1, 102, 124, 52, 78, 56, 58, 115, 38, 8, 44, 22, 15, 13, 123, 114, 99, 6, 112, 114, 101, 9, 78
        };
    }

    private static byte[] m1912() {
        return new byte[]{-56, -87, 76, 76, 126, 98, 14, 57, 23, 82, 28, 71, 57, 81};
    }

    private static byte[] m1913() {
        return new byte[]{-50, -88, 77, 65, 120, 108, 9, 46, 30, 83, 29, 66, 62, 87};
    }

    private static int m1914(int par0, int par1) {
        return par0 ^ par1;
    }
}
