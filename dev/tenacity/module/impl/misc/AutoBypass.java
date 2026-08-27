package dev.tenacity.module.impl.misc;


import dev.tenacity.event.impl.player.UpdateEvent;
import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.ui.notifications.NotificationType;
import dev.tenacity.module.Category;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.StringSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.IChatComponent;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class AutoBypass extends Module {
    private static final ModeSetting f1207;
    private static final StringSetting f1208;
    private static String f1209;
    private static long f1210;
    private static int f1211;
    private transient int f1212;
    private static String[] f1213 = new String[15];

    public AutoBypass() {
        super("Auto Bypass", Category.MISC, "");
        int var17 = 1565169522 ^ 676596702;
        
        String var2 = "Auto Bypass";
        Category var3 = Category.MISC;
        String var4 = "";
        
        var17 = m1051(var17, 576089025);
        var17 = 803306065 ^ 559619685 ^ Integer.parseInt("1509069657");
        this.f1212 = 2107172018 ^ f1211;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                case 152897579:
                    var17 ^= 1926729592;
                case 1833399551:
                    var17 = 877439010 ^ var17;
                    StringSetting var6 = f1208;
                    ModeSetting var8 = f1207;
                    Predicate var11 = par0 -> {
                        int var6x = 1693754383 ^ 1889437503 ^ 2120390990;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 1346753523) {
                            var6x = 1784136667 ^ var6x;
                            ModeSetting var1x = par0;
                            String var2x = pwiproools(m1044(), m1038(), var6x);
                            return var1x.is(var2x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != 1346753523) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1815874903 ^ var6x)) {
                                int var10000 = 1215842851 ^ var6x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 50056488
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (864323017 ^ var6x)) {
                                    var10000 = 426098598 ^ var6x;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    };
                    var6.addParent(var8, var11);
                    var17 = 108602373 ^ var17;
                    AutoBypass var7 = this;
                    byte var9 = 2;
                    Setting[] var10 = new Setting[var9];
                    byte var12 = 0;
                    ModeSetting var5 = f1207;
                    var10[var12] = var5;
                    byte var13 = 1;
                    StringSetting var14 = f1208;
                    var10[var13] = var14;
                    var7.addSettings(var10);
                    var17 = 2012726520 ^ var17;
                    return;
                case 1320676965:
                default:
                    throw new RuntimeException();
                case 1831192372:
            }
        }
    }

    @Override
    public void onDisable() {
        int var7 = 877847402 ^ 626416189 ^ 66747900;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1745476264) {
            var7 ^= 899065082;
            Object var1 = null;
            f1209 = (String)var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 994247305) {
                var7 ^= 565869285;
                long var2 = 0L;
                f1210 = var2;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 915461536) {
                    var7 ^= 105514590;
                    AutoBypass var4 = this;
                    var4.onDisable();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 79750992) {
                        var7 = 841937663 ^ var7;
                        return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 994247305) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (895207121 ^ var7)) {
                int var10000 = 912970592 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1783140183
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (8813049 ^ var7)) {
                    var10000 = 1536017842 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 79750992
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1807475978 ^ var7)) {
                        var10000 = 727396305 ^ var7;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1745476264
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1882800123 ^ var7)) {
                            var10000 = 1315618845 ^ var7;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 915461536
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (653300121 ^ var7)) {
                                var10000 = 312093505 ^ var7;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onEnable() {
        int var4 = 387688979 ^ 1013665438 ^ 66747900;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1146407817) {
            var4 = 1433850351 ^ var4;
            AutoBypass var1 = this;
            var1.onEnable();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -270383885) {
                var4 = 548952157 ^ var4;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -270383885) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (20150101 ^ var4)) {
                        int var7 = 1165061872 ^ var4;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -366967270
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1487290336 ^ var4)) {
                            var7 = 1845357046 ^ var4;
                            throw new IOException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1146407817) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != (1021069279 ^ var4));

            int var10000 = 1918888392 ^ var4;
            throw new IllegalAccessException("double");
        }
    }

    @Override
    public boolean hasMode() {
        int var4 = 660613847 ^ 582842269 ^ 66747900;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 825820592) {
            var4 = 2035980476 ^ var4;
            return (((byte)(2138945547 ^ var4)) != 0);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 825820592) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (683787962 ^ var4)) {
                int var10000 = 1594388485 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -68304813
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1855559496 ^ var4)) {
                    var10000 = 1180266104 ^ var4;
                    throw new IOException();
                }
            }
        }
    }

    @Override
    public String getSuffix() {
        int var5 = 1770342997 ^ 1892291924 ^ 66747900;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -710338584) {
            var5 = 1131447498 ^ var5;
            ModeSetting var1 = f1207;
            return var1.getMode();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -710338584) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (103640387 ^ var5)) {
                int var10000 = 1386891442 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -835898950
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1503782806 ^ var5)) {
                    var10000 = 1822719198 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    @Override
    public void onUpdateEvent(UpdateEvent par0) {
        int var23 = 1790432512 ^ 790331756 ^ 66747900;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 850480258) {
            label101: {
                label121: {
                    var23 = 1051983074 ^ var23;
                    Minecraft var2 = mc;
                    EntityPlayerSP var6 = var2.thePlayer;
                    if (var6 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -953242733) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -953242733) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (1389823221 ^ var23));

                            int var37 = 1620676591 ^ var23;
                            throw new RuntimeException("double");
                        }

                        var23 = 420504070 ^ var23;
                        String var7 = f1209;
                        if (var7 == null) {
                            var23 = 709898138 ^ var23;
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 263044003) {
                            break label121;
                        }

                        var23 = 874685952 ^ var23;
                        long var8 = System.currentTimeMillis();
                        long var4 = f1210;
                        long var38;
                        int var10 = (var38 = var8 - var4) == 0L ? 0 : (var38 < 0L ? -1 : 1);
                        if (var10 >= (1440158068 ^ var23)) {
                            var23 = m1051(var23, 941271818);
                            Minecraft var11 = mc;
                            EntityPlayerSP var12 = var11.thePlayer;
                            StringBuilder var3 = new StringBuilder();
                            String var19 = pwiproools(m1045(), m1038(), var23);
                            StringBuilder var16 = var3.append(var19);
                            String var20 = f1209;
                            StringBuilder var17 = var16.append(var20);
                            String var18 = var17.toString();
                            var12.sendChatMessage(var18);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1852691443) {
                                break label101;
                            }

                            var23 = 659326509 ^ var23;
                            Object var13 = null;
                            f1209 = (String)var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1409933978) {
                                var23 = 2046349669 ^ var23;
                                long var14 = 0L;
                                f1210 = var14;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1680905807) {
                                    var23 = 1677338043 ^ var23;
                                    return;
                                }
                                break label101;
                            }
                            break label121;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1363637342) {
                            var23 = 510822810 ^ var23;
                            return;
                        }
                    } else {
                        label98:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                                case 171783529:
                                    var23 = 859852188 ^ var23;
                                    return;
                                case 1143821559:
                                    break;
                                case 1972964532:
                                default:
                                    break label98;
                                case 1990365546:
                                    return;
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1363637342) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (1339304409 ^ var23));

                    int var31 = 636197092 ^ var23;
                    throw new IOException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -2078391190) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (125018901 ^ var23)) {
                        int var34 = 406795388 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1409933978
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (211773114 ^ var23)) {
                            var34 = 750273145 ^ var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 263044003
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1379647990 ^ var23)) {
                                var34 = 265123212 ^ var23;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1680905807) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1868842691 ^ var23)) {
                    int var32 = 515677610 ^ var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1852691443
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1427591035 ^ var23)) {
                        var32 = 1678017816 ^ var23;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 850480258) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (732328694 ^ var23));

            int var10000 = 369654215 ^ var23;
            throw new RuntimeException("double");
        }
    }


    public void onPacketReceiveEvent(ReceivePacketEvent par0) {
        int var43;
        label199: {
            label198: {
                label197: {
                    var43 = 1566426148 ^ 27428735 ^ 66747900;
                    label196:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -131467974) {
                        var43 ^= 1353065598;
                        String var2 = f1209;
                        if (var2 != null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 2098779848) {
                                var43 = 2130665272 ^ var43;
                                return;
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 2098779848) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (792399815 ^ var43)) {
                                    int var64 = 1417429148 ^ var43;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -143256704
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (169881076 ^ var43)) {
                                        var64 = 290815458 ^ var43;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        label193:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                case 128934730:
                                default:
                                    break label197;
                                case 239864743:
                                    var43 ^= 843144740;
                                    break label193;
                                case 536491126:
                                    break;
                                case 717179340:
                                    break label193;
                            }
                        }

                        ReceivePacketEvent var9 = par0;
                        Packet var10 = var9.getPacket();
                        Packet var5 = var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -284022807) {
                            break label198;
                        }

                        var43 = 588023437 ^ var43;
                        ModeSetting var11 = f1207;
                        String var12 = var11.getMode();
                        Locale var3 = Locale.ROOT;
                        String var13 = var12.toLowerCase(var3);
                        String var6 = var13;
                        byte var14 = (byte)(-518963825 ^ var43);
                        byte var7 = var14;
                        String var15 = var6;
                        int var16 = var15.hashCode();
                        int var41 = var16 ^ var43;
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                            case 82421448:
                                var43 = m1051(var43, 2108826761);
                                String var17 = var6;
                                String var33 = pwiproools(m1046(), m1038(), var43);
                                byte var18 = (byte)((var17.equals(var33)) ? 1 : 0);
                                if (var18 != (1667032825 ^ var43)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 451360715) {
                                        break label197;
                                    }

                                    var43 ^= 491530943;
                                    byte var19 = (byte)(2115030086 ^ var43);
                                    var7 = var19;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -259628493) {
                                        break label196;
                                    }

                                    var43 = 2071827019 ^ var43;
                                } else {
                                    var43 = m1051(var43, 1714534644);
                                }
                                break;
                            default:
                                var43 = m1051(var43, 461610109);
                        }

                        byte var20 = var7;
                        var41 = var20 ^ var43;
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var41)) {
                            case 85364033:
                                var43 = 482346504 ^ var43;
                                Packet var21 = var5;
                                byte var22 = (byte)((var21 instanceof S02PacketChat) ? 1 : 0);
                                if (var22 == (430790661 ^ var43)) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                            case 29344548:
                                                var43 = 1731710696 ^ var43;
                                                return;
                                            case 464833046:
                                                return;
                                            case 1018537651:
                                            default:
                                                break label198;
                                            case 1175169997:
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -848642008) {
                                    var43 ^= 1340321395;
                                    Packet var23 = var5;
                                    S02PacketChat var24 = (S02PacketChat)var23;
                                    S02PacketChat var8 = var24;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1300778062) {
                                        var43 = 1947195768 ^ var43;
                                        S02PacketChat var25 = var8;
                                        byte var26 = var25.getType();
                                        byte var34 = (byte)(574697228 ^ var43);
                                        if (var26 == var34) {
                                            var43 = 1557903843 ^ var43;
                                            return;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 302610545) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 302610545) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1637598319 ^ var43)) {
                                                    int var58 = 1999963972 ^ var43;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -187386005
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43)
                                                            == (2079739751 ^ var43)) {
                                                        var58 = 504044870 ^ var43;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var43 = 535697324 ^ var43;
                                        S02PacketChat var27 = var8;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -310786799) {
                                            break label199;
                                        }

                                        var43 = 1818851571 ^ var43;
                                        IChatComponent var28 = var27.getChatComponent();
                                        String var29 = var28.getUnformattedText();
                                        String var35 = pwiproools(m1049(), m1038(), var43);
                                        byte var30 = (byte)((var29.contains(var35)) ? 1 : 0);
                                        if (var30 == (1371947089 ^ var43)) {
                                            var43 = m1051(var43, 794613436);
                                            return;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1909325174) {
                                            var43 = 1275314281 ^ var43;
                                            String var31 = pwiproools(m1050(), m1038(), var43);
                                            f1209 = var31;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -299105856) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -299105856) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (121373158 ^ var43)
                                                );

                                                int var56 = 838929780 ^ var43;
                                                throw new IOException("double");
                                            }

                                            var43 = 1170621037 ^ var43;
                                            NotificationType var32 = NotificationType.INFO;
                                            String var36 = pwiproools(m1047(), m1038(), var43);
                                            String var4 = pwiproools(m1048(), m1038(), var43);
                                            NotificationManager.post(var32, var36, var4);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1071770966) {
                                                var43 = 647582904 ^ var43;
                                                return;
                                            }
                                            break label198;
                                        }
                                        break label197;
                                    }
                                }
                                break;
                            default:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                        case 85364033:
                                            var43 = 2079836384 ^ var43;
                                            return;
                                        case 714254697:
                                            return;
                                        case 881815100:
                                            break;
                                        case 1732175292:
                                        default:
                                            break label199;
                                    }
                                }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -131467974) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (146944216 ^ var43)) {
                            int var10000 = 60736373 ^ var43;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -848642008
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1193699270 ^ var43)) {
                                var10000 = 624460829 ^ var43;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1300778062
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1368039801 ^ var43)) {
                                    var10000 = 1899079966 ^ var43;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -259628493
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (666904564 ^ var43)) {
                                        var10000 = 1734115428 ^ var43;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1909325174) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1550846552 ^ var43)) {
                        int var62 = 923057341 ^ var43;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 451360715
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (228771712 ^ var43)) {
                            var62 = 597085459 ^ var43;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1071770966) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1410508960 ^ var43)) {
                    int var60 = 1823376741 ^ var43;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -284022807
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (34797000 ^ var43)) {
                        var60 = 1670627584 ^ var43;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -310786799) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (1267814216 ^ var43));

        int var57 = 874715339 ^ var43;
        throw new IOException("double");
    }

    static {
        f1213[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f1213[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f1213[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f1213[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f1213[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f1213[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f1213[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f1213[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f1213[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f1213[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f1213[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f1213[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f1213[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f1213[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f1213[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var18 = 548075371 ^ 915176327 ^ Integer.parseInt("1509069657");
        int var15 = new Random(-3416016253074204273L).nextInt();
        f1211 = -129150280 ^ var15;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 2124479914) {
            var18 = 318683048 ^ var18;
            String var1 = pwiproools(m1041(), m1038(), var18);
            String var2 = pwiproools(m1042(), m1038(), var18);
            byte var3 = (byte)(1563076636 ^ var18);
            String[] var12 = new String[var3];
            byte var4 = (byte)(1563076637 ^ var18);
            String var5 = pwiproools(m1043(), m1038(), var18);
            var12[var4] = var5;
            ModeSetting var0 = new ModeSetting(var1, var2, var12);
            f1207 = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -380288790) {
                var18 ^= 2005420382;
                String var10 = pwiproools(m1039(), m1038(), var18);
                String var11 = pwiproools(m1040(), m1038(), var18);
                StringSetting var6 = new StringSetting(var10, var11);
                f1208 = var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1427573273) {
                    var18 ^= 1093692164;
                    Object var7 = null;
                    f1209 = (String)var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1553224251) {
                        var18 = 1563600568 ^ var18;
                        long var8 = 0L;
                        f1210 = var8;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -380288790) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (38733487 ^ var18)) {
                    int var21 = 1183418879 ^ var18;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1553224251
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1559771227 ^ var18)) {
                        var21 = 1979747379 ^ var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1427573273
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1956004244 ^ var18)) {
                            var21 = 1660065504 ^ var18;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1258199047
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1517147559 ^ var18)) {
                                var21 = 429955626 ^ var18;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 2124479914) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (195357719 ^ var18));

            int var10000 = 1241573965 ^ var18;
            throw new RuntimeException("double");
        }
    }

    public static String pwiproools(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1038() {
        return new byte[]{22, 108, 28, 7, 21, 103, 58, 20, 44, 78, 47, 36, 45, 120, 13, 102, 14, 25};
    }

    private static byte[] m1039() {
        return new byte[]{-33, -94, 41, 100, 36, 49, 15, 80, 29, 10, 30, 102, 30, 38, 58, 33, 57, 76};
    }

    private static byte[] m1040() {
        return new byte[]{-33, -94, 41, 85, 36, 49, 15, 66, 29, 24, 30, 112, 30, 40, 58, 50, 57, 73};
    }

    private static byte[] m1041() {
        return new byte[]{-39, -90, 42, 121, 37, 63, 12, 70, 31, 28};
    }

    private static byte[] m1042() {
        return new byte[]{
            -39,
            -90,
            42,
            124,
            37,
            41,
            12,
            82,
            31,
            16,
            30,
            105,
            27,
            46,
            61,
            61,
            56,
            15,
            37,
            23,
            45,
            91,
            35,
            57,
            10,
            65,
            26,
            23
        };
    }

    private static byte[] m1043() {
        return new byte[]{
            -39,
            -90,
            42,
            124,
            37,
            41,
            12,
            82,
            31,
            16,
            30,
            105,
            27,
            46,
            61,
            61,
            56,
            15,
            37,
            23,
            45,
            91,
            35,
            57,
            10,
            65,
            26,
            23
        };
    }

    private static byte[] m1044() {
        return new byte[]{-34, -95, 41, 113, 37, 36, 11, 86, 30, 19, 24, 52, 27, 4, 59, 49};
    }

    private static byte[] m1045() {
        return new byte[]{-39, -85, 40, 26};
    }

    private static byte[] m1046() {
        return new byte[]{
            -39,
            -91,
            42,
            88,
            37,
            45,
            8,
            92,
            30,
            18,
            30,
            106,
            27,
            42,
            61,
            57,
            60,
            1,
            36,
            53,
            45,
            88,
            35,
            61,
            10,
            69,
            30,
            25
        };
    }

    private static byte[] m1047() {
        return new byte[]{
            -39,
            -89,
            43,
            112,
            35,
            38,
            11,
            83,
            26,
            20,
            30,
            48,
            26,
            12,
            59,
            43,
            63,
            90,
            32,
            56,
            45,
            64,
            34,
            34,
            12,
            83,
            29,
            93,
            25,
            124,
            28,
            53,
            58,
            112,
            56,
            105,
            39,
            54,
            42,
            90
        };
    }

    private static byte[] m1048() {
        return new byte[]{
            -39,
            -89,
            43,
            101,
            35,
            33,
            11,
            94,
            26,
            18,
            30,
            126,
            26,
            41,
            59,
            114,
            63,
            94,
            32,
            54,
            45,
            19,
            34,
            51,
            12,
            89,
            29,
            13,
            25,
            112,
            28,
            63,
            58,
            35,
            56,
            13,
            39,
            51,
            42,
            91,
            36,
            62,
            13,
            64,
            26,
            21,
            30,
            57,
            27,
            99,
            60,
            124
        };
    }

    private static byte[] m1049() {
        return new byte[]{
            -39,
            -96,
            43,
            111,
            44,
            60,
            13,
            81,
            20,
            87,
            30,
            96,
            26,
            44,
            52,
            32,
            57,
            76,
            46,
            117,
            45,
            71,
            34,
            38,
            3,
            65,
            27,
            9,
            23,
            115,
            28,
            46,
            58,
            51,
            55,
            13,
            33,
            53,
            36,
            80,
            36,
            116,
            13,
            105,
            21,
            19,
            24,
            121,
            21,
            35,
            60,
            58,
            57,
            6
        };
    }

    private static byte[] m1050() {
        return new byte[]{-36, -86, 37, 95, 45, 58, 12, 78, 28, 24, 22, 100};
    }

    private static int m1051(int par0, int par1) {
        return par0 ^ par1;
    }
}
