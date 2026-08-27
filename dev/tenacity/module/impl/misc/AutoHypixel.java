package dev.tenacity.module.impl.misc;


import dev.tenacity.event.impl.player.ChatReceivedEvent;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.ui.notifications.NotificationType;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.player.ChatUtil;
import dev.tenacity.utils.server.ServerUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.event.impl.game.WorldEvent;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import dev.tenacity.module.settings.impl.StringSetting;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.event.ClickEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StringUtils;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class AutoHypixel extends Module {
    private BooleanSetting f1661;
    private StringSetting f1662;
    private BooleanSetting f1663;
    private NumberSetting f1664;
    private ModeSetting f1665;
    private ModeSetting f1666;
    private ModeSetting f1667;
    private ModeSetting f1668;
    private BooleanSetting f1669;
    private BooleanSetting f1670;
    private static final String f1671 = "hypixelBookOverride";
    private static final String f1672 = "Please read and agree to our policies and rules to continue playing on the Hypixel Server.";
    private static final String f1673 = "/policies accept";
    private TimerUtil f1674;
    private String f1675;
    private TimerUtil f1676;
    private TimerUtil f1677;
    private GuiScreenBook f1678;
    private static int f1679;
    private transient int f1680;
    private static byte[] f1681 = m1474();
    private static String[] f1682 = new String[17];

    public AutoHypixel() {
        super("AutoHypixel", Category.MISC, "stuff for hypixel");
        int var159 = 1533519210 ^ 619533151;
        
        String var2 = "AutoHypixel";
        Category var3 = Category.MISC;
        String var4 = "stuff for hypixel";
        
        var159 = 1309721757 ^ var159;
        var159 = 1228128148 ^ 353904653 ^ Integer.parseInt("1840358705");
        this.f1680 = 1945615841 ^ f1679;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var159)) {
                case 1766335:
                    var159 ^= 45321383;
                case 360907974:
                    var159 = 1004308050 ^ var159;
                    AutoHypixel var14 = this;
                    String var75 = "AutoGG";
                    boolean var5 = true;
                    BooleanSetting var41 = new BooleanSetting(var75, var5);
                    var14.f1661 = var41;
                    var159 = 199721302 ^ var159;
                    AutoHypixel var15 = this;
                    String var76 = "AutoGG Message";
                    String var97 = "gg";
                    StringSetting var42 = new StringSetting(var76, var97);
                    var15.f1662 = var42;
                    var159 = 483663005 ^ var159;
                    AutoHypixel var16 = this;
                    String var77 = "AutoPlay";
                    boolean var98 = true;
                    BooleanSetting var43 = new BooleanSetting(var77, var98);
                    var16.f1663 = var43;
                    var159 = 1355261271 ^ var159;
                    AutoHypixel var17 = this;
                    String var78 = "AutoPlay Delay";
                    double var99 = 2.5;
                    double var7 = 8.0;
                    double var10 = 1.0;
                    double var12 = 0.5;
                    NumberSetting var44 = new NumberSetting(var78, var99, var7, var10, var12);
                    var17.f1664 = var44;
                    var159 = 429331622 ^ var159;
                    AutoHypixel var18 = this;
                    String var79 = "Game";
                    String var101 = "Auto";
                    byte var6 = 3;
                    String[] var127 = new String[var6];
                    byte var9 = 0;
                    String var145 = "Auto";
                    var127[var9] = var145;
                    byte var134 = 1;
                    String var146 = "Skywars";
                    var127[var134] = var146;
                    byte var135 = 2;
                    String var147 = "Bedwars";
                    var127[var135] = var147;
                    ModeSetting var45 = new ModeSetting(var79, var101, var127);
                    var18.f1665 = var45;
                    var159 = 159045266 ^ var159;
                    AutoHypixel var19 = this;
                    String var80 = "SW Mode";
                    String var102 = "Solo";
                    byte var128 = 2;
                    String[] var129 = new String[var128];
                    byte var136 = 0;
                    String var148 = "Solo";
                    var129[var136] = var148;
                    byte var137 = 1;
                    String var149 = "Doubles";
                    var129[var137] = var149;
                    ModeSetting var46 = new ModeSetting(var80, var102, var129);
                    var19.f1666 = var46;
                    var159 = 146690903 ^ var159;
                    AutoHypixel var20 = this;
                    String var81 = "SW Type";
                    String var103 = "Insane";
                    byte var130 = 3;
                    String[] var131 = new String[var130];
                    byte var138 = 0;
                    String var150 = "Normal";
                    var131[var138] = var150;
                    byte var139 = 1;
                    String var151 = "Insane";
                    var131[var139] = var151;
                    byte var140 = 2;
                    String var152 = "Ranked";
                    var131[var140] = var152;
                    ModeSetting var47 = new ModeSetting(var81, var103, var131);
                    var20.f1667 = var47;
                    var159 = 1597991972 ^ var159;
                    AutoHypixel var21 = this;
                    String var82 = "BW Mode";
                    String var104 = "Solo";
                    byte var132 = 4;
                    String[] var133 = new String[var132];
                    byte var141 = 0;
                    String var153 = "Solo";
                    var133[var141] = var153;
                    byte var142 = 1;
                    String var154 = "Doubles";
                    var133[var142] = var154;
                    byte var143 = 2;
                    String var155 = "Triples";
                    var133[var143] = var155;
                    byte var144 = 3;
                    String var156 = "Quads";
                    var133[var144] = var156;
                    ModeSetting var48 = new ModeSetting(var82, var104, var133);
                    var21.f1668 = var48;
                    var159 = 1461524442 ^ var159;
                    AutoHypixel var22 = this;
                    String var83 = "Auto /l on ban";
                    boolean var105 = false;
                    BooleanSetting var49 = new BooleanSetting(var83, var105);
                    var22.f1669 = var49;
                    var159 = 1905408036 ^ var159;
                    AutoHypixel var23 = this;
                    String var84 = "Auto Agree TOS";
                    boolean var106 = false;
                    BooleanSetting var50 = new BooleanSetting(var84, var106);
                    var23.f1670 = var50;
                    var159 = 1452591122 ^ var159;
                    AutoHypixel var24 = this;
                    TimerUtil var51 = new TimerUtil();
                    var24.f1674 = var51;
                    var159 = 393274012 ^ var159;
                    AutoHypixel var25 = this;
                    Object var52 = null;
                    var25.f1675 = (String)var52;
                    var159 = 684544007 ^ var159;
                    AutoHypixel var26 = this;
                    TimerUtil var53 = new TimerUtil();
                    var26.f1676 = var53;
                    var159 = 1256887186 ^ var159;
                    AutoHypixel var27 = this;
                    long var85 = 0L;
                    TimerUtil var54 = new TimerUtil(var85);
                    var27.f1677 = var54;
                    var159 = 61423630 ^ var159;
                    AutoHypixel var28 = this;
                    StringSetting var29 = var28.f1662;
                    AutoHypixel var55 = this;
                    BooleanSetting var56 = var55.f1661;
                    Predicate var69 = ParentAttribute.BOOLEAN_CONDITION;
                    var29.addParent(var56, var69);
                    var159 = 864352219 ^ var159;
                    AutoHypixel var30 = this;
                    NumberSetting var31 = var30.f1664;
                    AutoHypixel var57 = this;
                    BooleanSetting var58 = var57.f1663;
                    Predicate var70 = ParentAttribute.BOOLEAN_CONDITION;
                    var31.addParent(var58, var70);
                    var159 = 2074836463 ^ var159;
                    AutoHypixel var32 = this;
                    ModeSetting var33 = var32.f1665;
                    AutoHypixel var59 = this;
                    BooleanSetting var60 = var59.f1663;
                    Predicate var71 = ParentAttribute.BOOLEAN_CONDITION;
                    var33.addParent(var60, var71);
                    var159 = 1202857889 ^ var159;
                    AutoHypixel var34 = this;
                    ModeSetting var35 = var34.f1666;
                    AutoHypixel var61 = this;
                    ModeSetting var62 = var61.f1665;
                    Predicate var72 = par0 -> {
                        int var6x = 411375112 ^ 396561569 ^ 954705232;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -1106378807) {
                            var6x = 619320062 ^ var6x;
                            ModeSetting var1x = par0;
                            String var2x = kxzvjphbro(m1477(), var6x);
                            return var1x.is(var2x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != -1721931720) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (310148567 ^ var6x)) {
                                int var10000 = 873962502 ^ var6x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -1106378807
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1406821990 ^ var6x)) {
                                    var10000 = 216512643 ^ var6x;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    };
                    var35.addParent(var62, var72);
                    var159 = 755041685 ^ var159;
                    AutoHypixel var36 = this;
                    ModeSetting var37 = var36.f1667;
                    AutoHypixel var63 = this;
                    ModeSetting var64 = var63.f1665;
                    Predicate var73 = par0 -> {
                        int var6x = 827833301 ^ 2001709211 ^ 954705232;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -134369037) {
                            var6x = 1688946756 ^ var6x;
                            ModeSetting var1x = par0;
                            String var2x = kxzvjphbro(m1476(), var6x);
                            return var1x.is(var2x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != -760745264) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1351547576 ^ var6x)) {
                                int var10000 = 1483833853 ^ var6x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -134369037
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1830735893 ^ var6x)) {
                                    var10000 = 1421400537 ^ var6x;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    };
                    var37.addParent(var64, var73);
                    var159 = 806994924 ^ var159;
                    AutoHypixel var38 = this;
                    ModeSetting var39 = var38.f1668;
                    AutoHypixel var65 = this;
                    ModeSetting var66 = var65.f1665;
                    Predicate var74 = par0 -> {
                        int var6x = 744871366 ^ 1142868314 ^ 954705232;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -2065314206) {
                            var6x = 2023653899 ^ var6x;
                            ModeSetting var1x = par0;
                            String var2x = kxzvjphbro(m1475(), var6x);
                            return var1x.is(var2x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != 1074912825) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1757595378 ^ var6x)) {
                                int var10000 = 188622862 ^ var6x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -2065314206
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (436600384 ^ var6x)) {
                                    var10000 = 11487501 ^ var6x;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    };
                    var39.addParent(var66, var74);
                    var159 = 1723990958 ^ var159;
                    AutoHypixel var40 = this;
                    byte var67 = 10;
                    Setting[] var68 = new Setting[var67];
                    byte var87 = 0;
                    AutoHypixel var107 = this;
                    BooleanSetting var108 = var107.f1661;
                    var68[var87] = var108;
                    byte var88 = 1;
                    AutoHypixel var109 = this;
                    StringSetting var110 = var109.f1662;
                    var68[var88] = var110;
                    byte var89 = 2;
                    AutoHypixel var111 = this;
                    BooleanSetting var112 = var111.f1663;
                    var68[var89] = var112;
                    byte var90 = 3;
                    AutoHypixel var113 = this;
                    NumberSetting var114 = var113.f1664;
                    var68[var90] = var114;
                    byte var91 = 4;
                    AutoHypixel var115 = this;
                    ModeSetting var116 = var115.f1665;
                    var68[var91] = var116;
                    byte var92 = 5;
                    AutoHypixel var117 = this;
                    ModeSetting var118 = var117.f1666;
                    var68[var92] = var118;
                    byte var93 = 6;
                    AutoHypixel var119 = this;
                    ModeSetting var120 = var119.f1667;
                    var68[var93] = var120;
                    byte var94 = 7;
                    AutoHypixel var121 = this;
                    ModeSetting var122 = var121.f1668;
                    var68[var94] = var122;
                    byte var95 = 8;
                    AutoHypixel var123 = this;
                    BooleanSetting var124 = var123.f1669;
                    var68[var95] = var124;
                    byte var96 = 9;
                    AutoHypixel var125 = this;
                    BooleanSetting var126 = var125.f1670;
                    var68[var96] = var126;
                    var40.addSettings(var68);
                    var159 = 996274899 ^ var159;
                    return;
                case 728764252:
                    break;
                case 917437586:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    @Override
    public void onEnable() {
        int var14;
        label65: {
            var14 = 1556584922 ^ 1954622419 ^ 1259346097;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 448091587) {
                var14 = 1166625036 ^ var14;
                AutoHypixel var1 = this;
                var1.onEnable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 922688929) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 922688929) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (176501182 ^ var14));

                    int var21 = 128322759 ^ var14;
                    throw new IllegalAccessException("double");
                }

                var14 = 1086936800 ^ var14;
                AutoHypixel var3 = this;
                Object var2 = null;
                var3.f1675 = (String)var2;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 817212067) {
                    break label65;
                }

                var14 ^= 274270080;
                AutoHypixel var4 = this;
                TimerUtil var5 = var4.f1674;
                var5.reset();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1300392285) {
                    break label65;
                }

                var14 = 1133948196 ^ var14;
                AutoHypixel var6 = this;
                TimerUtil var7 = var6.f1676;
                var7.reset();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1362559103) {
                    var14 ^= 1100572467;
                    AutoHypixel var8 = this;
                    Object var9 = null;
                    var8.f1678 = (GuiScreenBook)var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1576810981) {
                        var14 = 1598406762 ^ var14;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1362559103) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (932376620 ^ var14)) {
                    int var10000 = 713837256 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 448091587
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (456546250 ^ var14)) {
                        var10000 = 1252768460 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1576810981
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1071620143 ^ var14)) {
                            var10000 = 384700636 ^ var14;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1300392285) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (827088246 ^ var14)) {
                int var18 = 130560594 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 817212067
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1819019494 ^ var14)) {
                    var18 = 548263561 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1479394633
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (389560826 ^ var14)) {
                        var18 = 426377845 ^ var14;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var8 = 1219085005 ^ 1841053552 ^ 1259346097;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1882138723) {
            var8 = 722277739 ^ var8;
            AutoHypixel var1 = this;
            var1.onDisable();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 675775290) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 675775290) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1876168800 ^ var8));

                int var14 = 1817505734 ^ var8;
                throw new IOException("double");
            }

            var8 = 822454406 ^ var8;
            AutoHypixel var3 = this;
            Object var2 = null;
            var3.f1675 = (String)var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1603614965) {
                var8 ^= 445533601;
                AutoHypixel var4 = this;
                Object var5 = null;
                var4.f1678 = (GuiScreenBook)var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1947773443) {
                    var8 = 340514319 ^ var8;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -700048773) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (871649407 ^ var8)) {
                int var10000 = 1198979070 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1882138723
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (566897999 ^ var8)) {
                    var10000 = 992366518 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1947773443
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (926254378 ^ var8)) {
                        var10000 = 855306546 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1603614965
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1934399375 ^ var8)) {
                            var10000 = 1166244372 ^ var8;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        int var14 = 445291616 ^ 1869387270 ^ 1259346097;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -139422023) {
            var14 ^= 954034439;
            WorldEvent var2 = par0;
            byte var4 = (byte)((var2 instanceof WorldEvent.Load) ? 1 : 0);
            if (var4 == (103513040 ^ var14)) {
                var14 = 21480887 ^ var14;
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 828104320) {
                var14 ^= 1131727121;
                AutoHypixel var5 = this;
                Object var3 = null;
                var5.f1675 = (String)var3;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 721262090) {
                    var14 ^= 317983166;
                    AutoHypixel var6 = this;
                    TimerUtil var7 = var6.f1674;
                    var7.reset();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1117922310) {
                        var14 ^= 468126305;
                        AutoHypixel var8 = this;
                        TimerUtil var9 = var8.f1676;
                        var9.reset();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1650821362) {
                            var14 ^= 2105983797;
                            AutoHypixel var10 = this;
                            Object var11 = null;
                            var10.f1678 = (GuiScreenBook)var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1907125927) {
                                var14 = 916900940 ^ var14;
                                return;
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 828104320) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1870007796 ^ var14)) {
                int var10000 = 353491799 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 721262090
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (814248026 ^ var14)) {
                    var10000 = 462009517 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1907125927
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (919255442 ^ var14)) {
                        var10000 = 1831239262 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1650821362
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (460238674 ^ var14)) {
                            var10000 = 722150996 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -139422023
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (135242782 ^ var14)) {
                                var10000 = 1493291638 ^ var14;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1117922310
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1828832093 ^ var14)) {
                                    var10000 = 629269953 ^ var14;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 996537144
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (119305087 ^ var14)) {
                                        var10000 = 192248660 ^ var14;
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

    @Override
    public void onTickEvent(TickEvent par0) {
        int var33;
        label205: {
            label201: {
                label181: {
                    var33 = 263653010 ^ 54954439 ^ 1259346097;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1057799970) {
                        var33 = 152257672 ^ var33;
                        AutoHypixel var2 = this;
                        BooleanSetting var5 = var2.f1670;
                        byte var6 = (byte)((var5.isEnabled()) ? 1 : 0);
                        if (var6 == (1324536684 ^ var33)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 2006358882) {
                                var33 = 1235384510 ^ var33;
                                AutoHypixel var7 = this;
                                Object var3 = null;
                                var7.f1678 = (GuiScreenBook)var3;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 981819024) {
                                    var33 = 979595446 ^ var33;
                                    return;
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 981819024) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (410292753 ^ var33));

                                int var56 = 1674852083 ^ var33;
                                throw new IOException("double");
                            }
                            break label205;
                        }

                        label177:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                case 150353747:
                                    var33 ^= 2027879102;
                                    break label177;
                                case 533883308:
                                default:
                                    break label181;
                                case 1734336119:
                                    break label177;
                                case 2058778261:
                            }
                        }

                        AutoHypixel var8 = this;
                        TimerUtil var9 = var8.f1677;
                        long var23 = 1000L;
                        byte var10 = (byte)((var9.hasTimeElapsed(var23)) ? 1 : 0);
                        if (var10 == (908863954 ^ var33)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1319022959) {
                                var33 = 2128263667 ^ var33;
                                return;
                            }
                            break label201;
                        }

                        var33 = m1527(var33, 1460348562);
                        Minecraft var11 = mc;
                        GuiScreen var12 = var11.currentScreen;
                        byte var13 = (byte)((var12 instanceof GuiScreenBook) ? 1 : 0);
                        if (var13 == (1629949760 ^ var33)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 154696195) {
                                var33 = 1016438481 ^ var33;
                                AutoHypixel var22 = this;
                                Object var29 = null;
                                var22.f1678 = (GuiScreenBook)var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -309031798) {
                                    var33 = 731901155 ^ var33;
                                    return;
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -309031798) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1318247327 ^ var33));

                                int var48 = 1745796860 ^ var33;
                                throw new IllegalAccessException("double");
                            }
                            break label205;
                        }

                        var33 = m1527(var33, 831017086);
                        Minecraft var14 = mc;
                        GuiScreen var15 = var14.currentScreen;
                        GuiScreenBook var16 = (GuiScreenBook)var15;
                        GuiScreenBook var4 = var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -2055538190) {
                            var33 = 1524996994 ^ var33;
                            GuiScreenBook var17 = var4;
                            AutoHypixel var25 = this;
                            GuiScreenBook var26 = var25.f1678;
                            if (var17 == var26) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1381377504) {
                                    var33 = 1394406196 ^ var33;
                                    return;
                                }
                                break label201;
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                    case 66115430:
                                        var33 ^= 1880277523;
                                    case 783420045:
                                        AutoHypixel var18 = this;
                                        GuiScreenBook var27 = var4;
                                        byte var19 = (byte)((var18.m1468(var27)) ? 1 : 0);
                                        if (var19 == (2052589231 ^ var33)) {
                                            var33 = 111391861 ^ var33;
                                            return;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -759155333) {
                                            break label201;
                                        }

                                        var33 ^= 883364584;
                                        AutoHypixel var20 = this;
                                        GuiScreenBook var28 = var4;
                                        var20.f1678 = var28;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 2012783162) {
                                            var33 = 949023858 ^ var33;
                                            AutoHypixel var21 = this;
                                            var21.m1469();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1283522133) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1283522133) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1803136145 ^ var33)
                                                );

                                                int var47 = 1807143309 ^ var33;
                                                throw new RuntimeException("double");
                                            }

                                            var33 = 177492719 ^ var33;
                                            return;
                                        }
                                        break label181;
                                    case 616703286:
                                    default:
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -375465183) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (857694852 ^ var33)) {
                                                int var44 = 1855411108 ^ var33;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1318327405
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (137620849 ^ var33)) {
                                                    var44 = 314707311 ^ var33;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    case 1197777314:
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -2055538190) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (48870237 ^ var33)) {
                            int var10000 = 839141222 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1057799970
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1821966241 ^ var33)) {
                                var10000 = 1404149539 ^ var33;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 2012783162) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (2008988386 ^ var33));

                int var46 = 995786043 ^ var33;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -759155333) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1852321547 ^ var33)) {
                    int var49 = 694393804 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1381377504
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1363540492 ^ var33)) {
                        var49 = 168179223 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1203011850
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (560251884 ^ var33)) {
                            var49 = 1648701185 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1319022959
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (444417169 ^ var33)) {
                                var49 = 862516536 ^ var33;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -894321598
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1784066421 ^ var33)) {
                                    var49 = 426713990 ^ var33;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 2006358882) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (518301595 ^ var33)) {
                int var54 = 1894212512 ^ var33;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 154696195
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (956194533 ^ var33)) {
                    var54 = 812232306 ^ var33;
                    throw new IOException("double");
                }
            }
        }
    }


    public void onMotionEvent(Location par0) {
        int var35;
        label108: {
            label114: {
                var35 = 1462341566 ^ 1450209099 ^ 1259346097;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1380958754) {
                    var35 = 818385196 ^ var35;
                    Location var2 = par0;
                    byte var9 = var2.isPre();
                    if (var9 == (2056153448 ^ var35)) {
                        var35 = m1527(var35, 12895613);
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -730641597) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -766156629) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (193597545 ^ var35)) {
                                int var45 = 18325763 ^ var35;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -730641597
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1820837579 ^ var35)) {
                                    var45 = 1792312388 ^ var35;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    var35 = 761651438 ^ var35;
                    AutoHypixel var10 = this;
                    String var11 = var10.f1675;
                    if (var11 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1084470222) {
                            break label114;
                        }

                        var35 ^= 1492073490;
                        AutoHypixel var12 = this;
                        NumberSetting var13 = var12.f1664;
                        Double var14 = var13.getValue();
                        double var15 = var14;
                        double var5 = 1000.0;
                        double var17 = var15 * var5;
                        double var7 = var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 2015734944) {
                            var35 = 123718929 ^ var35;
                            AutoHypixel var19 = this;
                            TimerUtil var20 = var19.f1674;
                            double var3 = var7;
                            long var27 = (long)var3;
                            byte var21 = (byte)((var20.hasTimeElapsed(var27)) ? 1 : 0);
                            if (var21 == (140212357 ^ var35)) {
                                var35 = 1913771152 ^ var35;
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1121698856) {
                                break label108;
                            }

                            var35 ^= 1566297421;
                            AutoHypixel var22 = this;
                            String var23 = var22.f1675;
                            ChatUtil.send(var23);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1476022718) {
                                break label108;
                            }

                            var35 = 1565295413 ^ var35;
                            AutoHypixel var24 = this;
                            Object var29 = null;
                            var24.f1675 = (String)var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1113700328) {
                                var35 ^= 1997018106;
                                AutoHypixel var25 = this;
                                TimerUtil var26 = var25.f1674;
                                var26.reset();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -98490309) {
                                    var35 = 84838674 ^ var35;
                                    return;
                                }
                                break label114;
                            }
                        }
                    } else {
                        label105:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var35)) {
                                case 173542808:
                                    var35 = 765535635 ^ var35;
                                    return;
                                case 805356820:
                                    break;
                                case 1021449391:
                                default:
                                    break label105;
                                case 1149856902:
                                    return;
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1113700328) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1345563428 ^ var35)) {
                        int var10000 = 1478757747 ^ var35;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1380958754
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (220082620 ^ var35)) {
                            var10000 = 26579711 ^ var35;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 2015734944
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1310576363 ^ var35)) {
                                var10000 = 1667428823 ^ var35;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1084470222) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (157931691 ^ var35)) {
                    int var43 = 1028621898 ^ var35;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -98490309
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1163078545 ^ var35)) {
                        var43 = 238532685 ^ var35;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1476022718) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1131845823 ^ var35)) {
                int var41 = 1084347525 ^ var35;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1121698856
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1706069098 ^ var35)) {
                    var41 = 1508236727 ^ var35;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    @Override
    public void onChatReceivedEvent(ChatReceivedEvent par0) {
        int var78;
        label328: {
            label327: {
                label326: {
                    label355: {
                        label323: {
                            label322: {
                                var78 = 968208274 ^ 857605343 ^ 1259346097;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 232628194) {
                                    var78 = 1080565009 ^ var78;
                                    byte var2 = (byte)((ServerUtils.isGeniuneHypixel()) ? 1 : 0);
                                    if (var2 == (30650093 ^ var78)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var78)) {
                                                case 28733997:
                                                    var78 = 428206728 ^ var78;
                                                    return;
                                                case 218721641:
                                                default:
                                                    break label322;
                                                case 1000163857:
                                                    break;
                                                case 1866378153:
                                                    return;
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 245200744) {
                                        break label323;
                                    }

                                    var78 ^= 2024110971;
                                    Minecraft var8 = mc;
                                    EntityPlayerSP var9 = var8.thePlayer;
                                    if (var9 == null) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == -877220685) {
                                            var78 = 1629524467 ^ var78;
                                            return;
                                        }
                                        break label322;
                                    }

                                    var78 ^= 954066274;
                                    ChatReceivedEvent var10 = par0;
                                    IChatComponent var11 = var10.message;
                                    String var12 = var11.getUnformattedText();
                                    String var13 = StringUtils.stripControlCodes(var12);
                                    String var5 = var13;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 223971234) {
                                        break label323;
                                    }

                                    var78 ^= 1696525584;
                                    AutoHypixel var14 = this;
                                    BooleanSetting var15 = var14.f1669;
                                    byte var16 = (byte)((var15.isEnabled()) ? 1 : 0);
                                    if (var16 == (615898596 ^ var78)) {
                                        var78 = m1527(var78, 863958971);
                                    } else {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 632221473) {
                                            break label322;
                                        }

                                        var78 = 425713890 ^ var78;
                                        String var17 = var5;
                                        String var3 = kxzvjphbro(m1483(), var78);
                                        byte var18 = (byte)((var17.equals(var3)) ? 1 : 0);
                                        if (var18 != (1038761222 ^ var78)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == -279844815) {
                                                var78 = 719607184 ^ var78;
                                                String var51 = kxzvjphbro(m1481(), var78);
                                                ChatUtil.send(var51);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -1200405328) {
                                                    break label327;
                                                }

                                                var78 = 1185873156 ^ var78;
                                                NotificationType var52 = NotificationType.WARNING;
                                                String var66 = kxzvjphbro(m1479(), var78);
                                                String var4 = kxzvjphbro(m1480(), var78);
                                                NotificationManager.post(var52, var66, var4);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == -1929073518) {
                                                    var78 = 393845862 ^ var78;
                                                    return;
                                                }
                                                break label326;
                                            }
                                            break label355;
                                        }

                                        label311:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var78)) {
                                                case 58965286:
                                                    break label311;
                                                case 133557201:
                                                    var78 ^= 706811737;
                                                    break label311;
                                                case 334993127:
                                                    break;
                                                case 726909907:
                                                default:
                                                    break label326;
                                            }
                                        }
                                    }

                                    AutoHypixel var19 = this;
                                    BooleanSetting var20 = var19.f1661;
                                    byte var21 = (byte)((var20.isEnabled()) ? 1 : 0);
                                    if (var21 != (399190623 ^ var78)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -1101442312) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -1101442312) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != (753774377 ^ var78));

                                            int var88 = 1698663826 ^ var78;
                                            throw new IOException("double");
                                        }

                                        var78 = 27885766 ^ var78;
                                        AutoHypixel var22 = this;
                                        String var53 = var5;
                                        byte var23 = (byte)((var22.m1465(var53)) ? 1 : 0);
                                        if (var23 != (375564953 ^ var78)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -1290447672) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -1290447672) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != (2127468336 ^ var78)
                                                );

                                                int var87 = 1465371382 ^ var78;
                                                throw new IllegalAccessException("double");
                                            }

                                            var78 = 1357745660 ^ var78;
                                            AutoHypixel var24 = this;
                                            TimerUtil var25 = var24.f1676;
                                            long var54 = 5000L;
                                            byte var26 = (byte)((var25.hasTimeElapsed(var54)) ? 1 : 0);
                                            if (var26 != (1183786853 ^ var78)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 880360234) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 880360234) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != (20668673 ^ var78)
                                                    );

                                                    int var10000 = 930125066 ^ var78;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var78 = 250983323 ^ var78;
                                                StringBuilder var27 = new StringBuilder();
                                                String var56 = kxzvjphbro(m1482(), var78);
                                                StringBuilder var28 = var27.append(var56);
                                                AutoHypixel var57 = this;
                                                StringSetting var58 = var57.f1662;
                                                String var59 = var58.getString();
                                                StringBuilder var29 = var28.append(var59);
                                                String var30 = var29.toString();
                                                ChatUtil.send(var30);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 1138010098) {
                                                    break label322;
                                                }

                                                var78 ^= 1435542543;
                                                AutoHypixel var31 = this;
                                                TimerUtil var32 = var31.f1676;
                                                var32.reset();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -279869560) {
                                                    break label323;
                                                }

                                                var78 ^= 756941016;
                                            } else {
                                                var78 = 1987778380 ^ var78;
                                            }
                                        } else {
                                            var78 = 647404208 ^ var78;
                                        }
                                    } else {
                                        var78 = 658446966 ^ var78;
                                    }

                                    AutoHypixel var33 = this;
                                    BooleanSetting var34 = var33.f1663;
                                    byte var35 = (byte)((var34.isEnabled()) ? 1 : 0);
                                    if (var35 == (821309481 ^ var78)) {
                                        var78 = m1527(var78, 1874481481);
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -2019458743) {
                                        break label323;
                                    }

                                    var78 = 1557706903 ^ var78;
                                    AutoHypixel var36 = this;
                                    String var37 = var36.f1675;
                                    if (var37 != null) {
                                        var78 = m1527(var78, 862120414);
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 1633961459) {
                                        break label355;
                                    }

                                    var78 ^= 1312262979;
                                    AutoHypixel var38 = this;
                                    ChatReceivedEvent var60 = par0;
                                    IChatComponent var61 = var60.message;
                                    String var39 = var38.m1463(var61);
                                    String var6 = var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 282599401) {
                                        break label326;
                                    }

                                    var78 = 268566438 ^ var78;
                                    String var40 = var6;
                                    if (var40 == null) {
                                        var78 = 1538857371 ^ var78;
                                        AutoHypixel var41 = this;
                                        ModeSetting var42 = var41.f1665;
                                        String var62 = kxzvjphbro(m1478(), var78);
                                        byte var43 = (byte)((var42.is(var62)) ? 1 : 0);
                                        if (var43 != (1772348864 ^ var78)) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var78)) {
                                                    case 212722823:
                                                        var78 = 921535648 ^ var78;
                                                        return;
                                                    case 555021242:
                                                        return;
                                                    case 1019663257:
                                                    default:
                                                        break label323;
                                                    case 1393046350:
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 1293889027) {
                                            var78 = 426122230 ^ var78;
                                            AutoHypixel var44 = this;
                                            String var63 = var5;
                                            byte var45 = (byte)((var44.m1465(var63)) ? 1 : 0);
                                            if (var45 == (1892023862 ^ var78)) {
                                                var78 = m1527(var78, 797679446);
                                                return;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -2043678285) {
                                                break label327;
                                            }

                                            var78 = 882237219 ^ var78;
                                            AutoHypixel var46 = this;
                                            String var47 = var46.m1466();
                                            String var7 = var47;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 578881706) {
                                                break label328;
                                            }

                                            var78 = 703928376 ^ var78;
                                            String var48 = var7;
                                            if (var48 == null) {
                                                var78 = 854284365 ^ var78;
                                                return;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 1831455083) {
                                                var78 = 1391209955 ^ var78;
                                                AutoHypixel var49 = this;
                                                String var64 = var7;
                                                var49.m1467(var64);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == -95902095) {
                                                    var78 = 1611101614 ^ var78;
                                                    return;
                                                }
                                                break label328;
                                            }
                                            break label326;
                                        }
                                        break label322;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -1864899879) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -1864899879) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != (556292487 ^ var78));

                                        int var91 = 1857093500 ^ var78;
                                        throw new RuntimeException("double");
                                    }

                                    var78 = 1556373489 ^ var78;
                                    AutoHypixel var50 = this;
                                    String var65 = var6;
                                    var50.m1467(var65);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 1995775315) {
                                        var78 = 1678324197 ^ var78;
                                        return;
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 232628194) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (362094144 ^ var78)) {
                                        int var89 = 2003311564 ^ var78;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 1995775315
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (1147178842 ^ var78)) {
                                            var89 = 341165351 ^ var78;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 1138010098) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (2104722836 ^ var78)) {
                                    int var106 = 1935319124 ^ var78;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 632221473
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (1601347608 ^ var78)) {
                                        var106 = 2085365199 ^ var78;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 1455198840
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (205240053 ^ var78)) {
                                            var106 = 1941612710 ^ var78;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 1293889027
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (1667769980 ^ var78)) {
                                                var106 = 442952256 ^ var78;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == -1028512984
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (398494636 ^ var78)) {
                                                    var106 = 399705110 ^ var78;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == -877220685
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78)
                                                            == (1703935550 ^ var78)) {
                                                        var106 = 175721950 ^ var78;
                                                        throw new IOException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -2019458743) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (1075958766 ^ var78)) {
                                int var102 = 473033117 ^ var78;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 245200744
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (1807270270 ^ var78)) {
                                    var102 = 983921433 ^ var78;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 223971234
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (751624710 ^ var78)) {
                                        var102 = 926394712 ^ var78;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == -279869560
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (873982457 ^ var78)) {
                                            var102 = 567478486 ^ var78;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -279844815) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (1646783343 ^ var78)) {
                            int var99 = 2002678455 ^ var78;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 1633961459
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (1970805619 ^ var78)) {
                                var99 = 952025698 ^ var78;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 919097250
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (109503819 ^ var78)) {
                                    var99 = 1629054701 ^ var78;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 1831455083) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (2133745339 ^ var78)) {
                        int var96 = 1526723608 ^ var78;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == 282599401
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (1213903122 ^ var78)) {
                            var96 = 272738156 ^ var78;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == -1929073518
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (1725491719 ^ var78)) {
                                var96 = 837895219 ^ var78;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != -1200405328) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (224386025 ^ var78)) {
                    int var94 = 1927968566 ^ var78;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == -2043678285
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (251266507 ^ var78)) {
                        var94 = 554870396 ^ var78;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) != 578881706) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (526091609 ^ var78)) {
                int var92 = 1594824960 ^ var78;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == -95902095
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var78) == (154839069 ^ var78)) {
                    var92 = 668948882 ^ var78;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    private String m1463(IChatComponent par0) {
        int var29 = 484170756 ^ 966302577 ^ 1259346097;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1922760227) {
            var29 ^= 1711180957;
            AutoHypixel var2 = this;
            IChatComponent var3 = par0;
            ClickEvent var7 = var2.m1464(var3);
            ClickEvent var4 = var7;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1567529672) {
                var29 = 1011087720 ^ var29;
                ClickEvent var8 = var4;
                if (var8 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1083092599) {
                        var29 = 103614912 ^ var29;
                        ClickEvent var9 = var4;
                        return var9.getValue();
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1083092599) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (563676792 ^ var29)) {
                            int var47 = 20880404 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -20997309
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (259807288 ^ var29)) {
                                var47 = 464374006 ^ var29;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                label172: {
                    label188: {
                        var29 = m1527(var29, 41107774);
                        IChatComponent var11 = par0;
                        List var12 = var11.getSiblings();
                        Iterator var13 = var12.iterator();
                        Iterator var5 = var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1393862535) {
                            var29 ^= 1510283101;

                            label169:
                            while (true) {
                                Iterator var14 = var5;
                                byte var15 = (byte)((var14.hasNext()) ? 1 : 0);
                                if (var15 == (1872264274 ^ var29)) {
                                    var29 = m1527(var29, 686007984);
                                    return null;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 2093212307) {
                                    break;
                                }

                                var29 = 373112341 ^ var29;
                                Iterator var17 = var5;
                                Object var18 = var17.next();
                                IChatComponent var19 = (IChatComponent)var18;
                                IChatComponent var6 = var19;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -852880837) {
                                    break label188;
                                }

                                var29 ^= 973003756;
                                AutoHypixel var20 = this;
                                IChatComponent var25 = var6;
                                ClickEvent var21 = var20.m1464(var25);
                                ClickEvent var26 = var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 48024922) {
                                    break label172;
                                }

                                var29 ^= 1281340890;
                                ClickEvent var22 = var26;
                                if (var22 != null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1612800904) {
                                        var29 = 1943265049 ^ var29;
                                        ClickEvent var23 = var26;
                                        return var23.getValue();
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1612800904) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (303578698 ^ var29));

                                    int var39 = 1420042696 ^ var29;
                                    throw new IllegalAccessException("double");
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                                        case 122165790:
                                            var29 ^= 642877018;
                                        case 1538115712:
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1387090265) {
                                                break label172;
                                            }

                                            label145:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                                                    case 33936358:
                                                        var29 ^= 1273384029;
                                                    case 1256890533:
                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var29) != 223145783) {
                                                                throw null;
                                                            }

                                                            throw new RuntimeException();
                                                        } catch (RuntimeException var30) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var29)) {
                                                                case 228537267:
                                                                    var29 ^= 2049243344;
                                                                    break label145;
                                                                case 765915161:
                                                                    var29 = m1527(var29, 1042530469);
                                                                    break label145;
                                                                default:
                                                                    throw new IllegalAccessException("Error in hash");
                                                            }
                                                        }
                                                    case 783425265:
                                                    default:
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1910956151
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var29)
                                                                != (1794960726 ^ var29)
                                                        );

                                                        int var38 = 1521272205 ^ var29;
                                                        throw new IOException("double");
                                                    case 2077751752:
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -591858384) {
                                                break label172;
                                            }

                                            var29 = m1527(var29, 1947165428);
                                            continue label169;
                                        case 993533059:
                                        default:
                                            break label188;
                                        case 1720443385:
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 2093212307) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1588608349 ^ var29)) {
                                int var45 = 1845384406 ^ var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1393862535
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (256929379 ^ var29)) {
                                    var45 = 1808041172 ^ var29;
                                    throw new IOException();
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -852880837) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (2075355748 ^ var29)) {
                            int var43 = 694369298 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 765915161
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (297929233 ^ var29)) {
                                var43 = 2038884443 ^ var29;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -591858384) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (556529157 ^ var29)) {
                        int var40 = 1775780050 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 48024922
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1799538312 ^ var29)) {
                            var40 = 1284806557 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1387090265
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (804215253 ^ var29)) {
                                var40 = 1028552462 ^ var29;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1567529672) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1996286096 ^ var29)) {
                int var10000 = 1371373036 ^ var29;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1922760227
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1137889143 ^ var29)) {
                    var10000 = 442838871 ^ var29;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    private ClickEvent m1464(IChatComponent par0) {
        int var26 = 1450855340 ^ 2093995093 ^ 1259346097;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 221002307) {
            var26 = 1664011733 ^ var26;
            IChatComponent var2 = par0;
            if (var2 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 341464296) {
                    var26 = 725046504 ^ var26;
                    return null;
                }
            } else {
                label196: {
                    label166: {
                        var26 = m1527(var26, 1709581781);
                        IChatComponent var7 = par0;
                        ChatStyle var8 = var7.getChatStyle();
                        ChatStyle var4 = var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 996899395) {
                            var26 = 518486523 ^ var26;
                            ChatStyle var9 = var4;
                            if (var9 == null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -867125861) {
                                    var26 = 709642542 ^ var26;
                                    return null;
                                }
                                break label166;
                            }

                            var26 = m1527(var26, 56503136);
                            ChatStyle var11 = var4;
                            ClickEvent var12 = var11.getChatClickEvent();
                            ClickEvent var5 = var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -694030693) {
                                var26 = 55564747 ^ var26;
                                ClickEvent var13 = var5;
                                if (var13 == null) {
                                    var26 = 1761584763 ^ var26;
                                    return null;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -857792317) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -857792317) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1722335508 ^ var26));

                                    int var49 = 148709312 ^ var26;
                                    throw new IllegalAccessException("double");
                                }

                                var26 = 1041746008 ^ var26;
                                ClickEvent var14 = var5;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1013015042) {
                                    break label166;
                                }

                                var26 = 1402164919 ^ var26;
                                ClickEvent.Action var15 = var14.getAction();
                                ClickEvent.Action var3 = ClickEvent.Action.RUN_COMMAND;
                                if (var15 != var3) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var26)) {
                                            case 102017395:
                                                break;
                                            case 117238305:
                                                var26 = 91961492 ^ var26;
                                                return null;
                                            case 1574381705:
                                            default:
                                                break label196;
                                            case 1845842229:
                                                return null;
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1594107976) {
                                    var26 = 1810016940 ^ var26;
                                    ClickEvent var16 = var5;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1146149) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1146149) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1007369963 ^ var26)) {
                                                int var47 = 614087077 ^ var26;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1960701160
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (155385201 ^ var26)) {
                                                    var47 = 1373589827 ^ var26;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    var26 = 22495086 ^ var26;
                                    String var17 = var16.getValue();
                                    if (var17 == null) {
                                        var26 = 1875815766 ^ var26;
                                        return null;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -178816597) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -178816597) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1222189163 ^ var26));

                                        int var46 = 273703207 ^ var26;
                                        throw new RuntimeException("double");
                                    }

                                    var26 = 1474555359 ^ var26;
                                    ClickEvent var18 = var5;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1246238545) {
                                        var26 ^= 1150536591;
                                        String var19 = var18.getValue();
                                        String var23 = kxzvjphbro(m1484(), var26);
                                        byte var20 = (byte)((var19.startsWith(var23)) ? 1 : 0);
                                        if (var20 == (1843054949 ^ var26)) {
                                            var26 = 2092862214 ^ var26;
                                            return null;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1859537707) {
                                            var26 = 1930519720 ^ var26;
                                            return var5;
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -1594107976) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (770903504 ^ var26)) {
                                int var40 = 458334601 ^ var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1306588073
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (244283520 ^ var26)) {
                                    var40 = 921565512 ^ var26;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 996899395
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1517945777 ^ var26)) {
                                        var40 = 945276657 ^ var26;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1246238545
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1997463901 ^ var26)) {
                                            var40 = 1895649233 ^ var26;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -694030693
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (858868832 ^ var26)) {
                                                var40 = 1186176433 ^ var26;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1859537707
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (911234597 ^ var26)) {
                                                    var40 = 965090307 ^ var26;
                                                    throw new IllegalAccessException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1013015042) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (464377696 ^ var26)) {
                            int var50 = 428320790 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -867125861
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (922934070 ^ var26)) {
                                var50 = 1307918772 ^ var26;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 341464296) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1111917009 ^ var26));

            int var52 = 79201814 ^ var26;
            throw new RuntimeException("double");
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 221002307) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1678088392 ^ var26)) {
                    int var10000 = 490327968 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1640825622
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (777975964 ^ var26)) {
                        var10000 = 230925572 ^ var26;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    private boolean m1465(String par0) {
        int var46 = 480932963 ^ 228710777 ^ 1259346097;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -790778534) {
            var46 = 708961624 ^ var46;
            String var2 = par0;
            if (var2 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -2100131941) {
                    var46 = 1123382890 ^ var46;
                    return (((byte)(850339481 ^ var46)) != 0);
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -2100131941) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (2104132747 ^ var46));

                int var91 = 1591485218 ^ var46;
                throw new IOException("double");
            } else {
                label466: {
                    label410: {
                        label409: {
                            label467: {
                                label407: {
                                    label406: {
                                        label405: {
                                            label438: {
                                                var46 = 192113584 ^ var46;
                                                String var5 = par0;
                                                String var6 = var5.toLowerCase();
                                                String var4 = var6;
                                                label361:
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -649471461) {
                                                    var46 = 1870438758 ^ var46;
                                                    String var7 = var4;
                                                    String var3 = kxzvjphbro(m1496(), var46);
                                                    byte var8 = (byte)((var7.contains(var3)) ? 1 : 0);
                                                    if (var8 == (341154341 ^ var46)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1565732568) {
                                                            break label405;
                                                        }

                                                        var46 = 1616142096 ^ var46;
                                                        String var9 = var4;
                                                        String var33 = kxzvjphbro(m1490(), var46);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1609684565) {
                                                            break label406;
                                                        }

                                                        var46 = 1134213337 ^ var46;
                                                        byte var10 = (byte)((var9.contains(var33)) ? 1 : 0);
                                                        if (var10 == (932937196 ^ var46)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1126437023
                                                                )
                                                             {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                            != -1126437023
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                        != (2104021265 ^ var46)
                                                                );

                                                                int var78 = 1354092422 ^ var46;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var46 = 1714189601 ^ var46;
                                                            String var11 = var4;
                                                            String var34 = kxzvjphbro(m1494(), var46);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1917303190
                                                                )
                                                             {
                                                                break label438;
                                                            }

                                                            var46 ^= 1546641347;
                                                            byte var12 = (byte)((var11.contains(var34)) ? 1 : 0);
                                                            if (var12 == (228120334 ^ var46)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                    != 1824962672) {
                                                                    break label405;
                                                                }

                                                                var46 = 1319438756 ^ var46;
                                                                String var13 = var4;
                                                                String var35 = kxzvjphbro(m1495(), var46);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                    != 435090770) {
                                                                    break label361;
                                                                }

                                                                var46 = 1335860875 ^ var46;
                                                                byte var14 = (byte)((var13.contains(var35)) ? 1 : 0);
                                                                if (var14 == (211959841 ^ var46)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                        != 1695678728) {
                                                                        break label467;
                                                                    }

                                                                    var46 = 407685502 ^ var46;
                                                                    String var15 = var4;
                                                                    String var36 = kxzvjphbro(m1488(), var46);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                        != -1485550856) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                                    != -1485550856
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                                != (1626482073 ^ var46)
                                                                        );

                                                                        int var69 = 1399866105 ^ var46;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    var46 = 1091793520 ^ var46;
                                                                    byte var16 = (byte)((var15.contains(var36)) ? 1 : 0);
                                                                    if (var16 == (1442708271 ^ var46)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                            != -1343235718) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var46
                                                                                        )
                                                                                        != -1343235718
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                                    != (120118245 ^ var46)
                                                                            );

                                                                            int var66 = 19991315 ^ var46;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var46 ^= 745783659;
                                                                        String var17 = var4;
                                                                        String var37 = kxzvjphbro(m1491(), var46);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                            != -864955869) {
                                                                            break label438;
                                                                        }

                                                                        var46 ^= 1515690659;
                                                                        byte var18 = (byte)((var17.contains(var37)) ? 1 : 0);
                                                                        if (var18 == (601465063 ^ var46)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                                != 516753209) {
                                                                                break label410;
                                                                            }

                                                                            var46 ^= 1816802912;
                                                                            String var19 = var4;
                                                                            String var38 = kxzvjphbro(m1487(), var46);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                                != 2090644538) {
                                                                                break label467;
                                                                            }

                                                                            var46 = 1175223850 ^ var46;
                                                                            byte var20 = (byte)((var19.contains(var38)) ? 1 : 0);
                                                                            if (var20 == (161474733 ^ var46)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var46
                                                                                    )
                                                                                    != 1291797864) {
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var46
                                                                                                )
                                                                                                != 1291797864
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var46
                                                                                            )
                                                                                            != (635976356 ^ var46)
                                                                                    );

                                                                                    int var64 = 996685812 ^ var46;
                                                                                    throw new RuntimeException("double");
                                                                                }

                                                                                var46 = 1941818895 ^ var46;
                                                                                String var21 = var4;
                                                                                String var39 = kxzvjphbro(
                                                                                    m1492(), var46
                                                                                );
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var46
                                                                                    )
                                                                                    != -787401453) {
                                                                                    break label467;
                                                                                }

                                                                                var46 ^= 1217905928;
                                                                                byte var22 = (byte)((var21.contains(var39)) ? 1 : 0);
                                                                                if (var22 == (850781098 ^ var46)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var46
                                                                                        )
                                                                                        != -1783685807) {
                                                                                        break label467;
                                                                                    }

                                                                                    var46 = 729895623 ^ var46;
                                                                                    String var23 = var4;
                                                                                    String var40 = kxzvjphbro(
                                                                                        m1486(), var46
                                                                                    );
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var46
                                                                                        )
                                                                                        != -911897752) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var46
                                                                                                    )
                                                                                                    != -911897752
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var46
                                                                                                )
                                                                                                != (107290430 ^ var46)
                                                                                        );

                                                                                        int var63 = 1959654694 ^ var46;
                                                                                        throw new IllegalAccessException(
                                                                                            "double"
                                                                                        );
                                                                                    }

                                                                                    var46 = 2018734182 ^ var46;
                                                                                    byte var24 = (byte)((var23.contains(var40)) ? 1 : 0);
                                                                                    if (var24 == (1634189579 ^ var46)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var46
                                                                                            )
                                                                                            != 188614747) {
                                                                                            break label406;
                                                                                        }

                                                                                        var46 = 2009824614 ^ var46;
                                                                                        String var25 = var4;
                                                                                        String var41 = kxzvjphbro(
                                                                                            m1485(), var46
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var46
                                                                                            )
                                                                                            != -1251613848) {
                                                                                            break label467;
                                                                                        }

                                                                                        var46 = 742338760 ^ var46;
                                                                                        byte var26 = (byte)((var25.contains(
                                                                                            var41
                                                                                        )) ? 1 : 0);


                                                                                        if (var26
                                                                                            == (982748325 ^ var46)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var46
                                                                                                )
                                                                                                != -727947991) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var46
                                                                                                            )
                                                                                                            != -727947991
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var46
                                                                                                        )
                                                                                                        != (
                                                                                                            123223217
                                                                                                                ^ var46
                                                                                                        )
                                                                                                );

                                                                                                int var62 = 978767681
                                                                                                    ^ var46;
                                                                                                throw new RuntimeException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var46 = 695801593 ^ var46;
                                                                                            String var27 = var4;
                                                                                            String var42 = kxzvjphbro(
                                                                                                m1493(), var46
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var46
                                                                                                )
                                                                                                != -1621830944) {
                                                                                                break label407;
                                                                                            }

                                                                                            var46 ^= 857804228;
                                                                                            byte var28 = (byte)((var27.contains(
                                                                                                var42
                                                                                            )) ? 1 : 0);


                                                                                            if (var28
                                                                                                == (550213528 ^ var46)) {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var46
                                                                                                    )
                                                                                                    != 106740929) {
                                                                                                    break label409;
                                                                                                }

                                                                                                var46 = 715473934
                                                                                                    ^ var46;
                                                                                                String var29 = var4;
                                                                                                String var43 = kxzvjphbro(
                                                                                                    m1489(), var46
                                                                                                );
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var46
                                                                                                    )
                                                                                                    != 1400282288) {
                                                                                                    break label406;
                                                                                                }

                                                                                                var46 = 475220113
                                                                                                    ^ var46;
                                                                                                byte var30 = (byte)((var29.contains(
                                                                                                    var43
                                                                                                )) ? 1 : 0);


                                                                                                if (var30
                                                                                                    == (
                                                                                                        373136135
                                                                                                            ^ var46
                                                                                                    )) {
                                                                                                    var46 ^= 81820199;
                                                                                                    byte var32 = (byte)(
                                                                                                        316530976
                                                                                                            ^ var46
                                                                                                    );
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var46
                                                                                                        )
                                                                                                        == -1762719488) {
                                                                                                        var46 = 2047087971
                                                                                                            ^ var46;
                                                                                                        return (var32 != 0);
                                                                                                    }
                                                                                                    break label466;
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var46
                                                                                                    )
                                                                                                    != -1309878216) {
                                                                                                    break label466;
                                                                                                }

                                                                                                var46 = 421833536
                                                                                                    ^ var46;
                                                                                            } else {
                                                                                                label380:
                                                                                                while (true) {
                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var46
                                                                                                    )) {
                                                                                                        case 260724093:
                                                                                                            var46 ^= 802334687;
                                                                                                            break label380;
                                                                                                        case 1021900455:
                                                                                                        default:
                                                                                                            break label405;
                                                                                                        case 1383963620:
                                                                                                            break label380;
                                                                                                        case 2011325054:
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            var46 = 898284770 ^ var46;
                                                                                        }
                                                                                    } else {
                                                                                        var46 = m1527(var46, 1853813068);
                                                                                    }
                                                                                } else {
                                                                                    label326:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var46
                                                                                        )) {
                                                                                            case 37772204:
                                                                                                var46 ^= 1034736621;
                                                                                            case 53128973:
                                                                                                break label326;
                                                                                            case 695213798:
                                                                                            default:
                                                                                                break label410;
                                                                                            case 2046608029:
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                var46 = 109500650 ^ var46;
                                                                            }
                                                                        } else {
                                                                            var46 ^= 750817440;
                                                                        }
                                                                    } else {
                                                                        label374:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var46
                                                                            )) {
                                                                                case 110904150:
                                                                                    var46 ^= 1524943720;
                                                                                    break label374;
                                                                                case 193623045:
                                                                                    break;
                                                                                case 891120037:
                                                                                default:
                                                                                    break label409;
                                                                                case 1051582265:
                                                                                    break label374;
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    var46 = m1527(var46, 62615654);
                                                                }
                                                            } else {
                                                                label368:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                                                        case 173550899:
                                                                            var46 ^= 42067785;
                                                                            break label368;
                                                                        case 791843051:
                                                                        default:
                                                                            break label407;
                                                                        case 1558857495:
                                                                            break;
                                                                        case 1698806336:
                                                                            break label368;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            var46 = 948063659 ^ var46;
                                                        }
                                                    } else {
                                                        var46 = m1527(var46, 458009186);
                                                    }

                                                    byte var92 = (byte)(253308998 ^ var46);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 2026471992) {
                                                        var46 = 1466946953 ^ var46;

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var46) != 191235401) {
                                                                throw null;
                                                            }

                                                            throw new RuntimeException();
                                                        } catch (RuntimeException var47) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var46)) {
                                                                case -1011405198:
                                                                    var46 = 658265039 ^ var46;
                                                                    break;
                                                                case 2025994579:
                                                                    var46 = 273871147 ^ var46;
                                                                    break;
                                                                default:
                                                                    throw new IllegalAccessException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -95047669) {
                                                            var46 = 395526722 ^ var46;
                                                            return (var92 != 0);
                                                        }
                                                        break label466;
                                                    }
                                                    break label438;
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -649471461) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                        == (1548814426 ^ var46)) {
                                                        int var75 = 489037727 ^ var46;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 435090770
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                == (948815567 ^ var46)) {
                                                            var75 = 1197780271 ^ var46;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 2026471992) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (66875725 ^ var46)) {
                                                    int var85 = 1868445305 ^ var46;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1917303190
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                            == (512369588 ^ var46)) {
                                                        var85 = 803391034 ^ var46;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -864955869
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                == (28377119 ^ var46)) {
                                                            var85 = 907539576 ^ var46;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1565732568) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1242653838 ^ var46)) {
                                                int var83 = 892277575 ^ var46;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1824962672
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (2096648996 ^ var46)
                                                    )
                                                 {
                                                    var83 = 890977080 ^ var46;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1400282288) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (360505865 ^ var46)) {
                                            int var79 = 12094148 ^ var46;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 188614747
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1088579489 ^ var46)) {
                                                var79 = 160195277 ^ var46;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1787218743
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1474911598 ^ var46)
                                                    )
                                                 {
                                                    var79 = 1821455101 ^ var46;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1609684565
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                            == (839540533 ^ var46)) {
                                                        var79 = 1491052675 ^ var46;
                                                        throw new IOException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1621830944) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (1665916304 ^ var46));

                                int var77 = 2100598975 ^ var46;
                                throw new IOException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 2090644538) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1663832572 ^ var46)) {
                                    int var70 = 1048667061 ^ var46;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1783685807
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1863180564 ^ var46)) {
                                        var70 = 907967108 ^ var46;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1251613848
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1560726423 ^ var46)) {
                                            var70 = 1146848054 ^ var46;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -787401453
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (545475444 ^ var46)) {
                                                var70 = 2095285300 ^ var46;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1695678728
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1671027743 ^ var46)
                                                    )
                                                 {
                                                    var70 = 1462846651 ^ var46;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 2025994579) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1603235575 ^ var46)) {
                                int var67 = 987965552 ^ var46;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 106740929
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (588833993 ^ var46)) {
                                    var67 = 1759904027 ^ var46;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 516753209) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (1991701699 ^ var46));

                    int var65 = 1478327992 ^ var46;
                    throw new IllegalAccessException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -95047669) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1338900078 ^ var46)) {
                        int var88 = 1532438832 ^ var46;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1762719488
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1580039800 ^ var46)) {
                            var88 = 579923652 ^ var46;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1309878216
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (896972492 ^ var46)) {
                                var88 = 1453470067 ^ var46;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -790778534) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (16976337 ^ var46));

            int var10000 = 936826051 ^ var46;
            throw new RuntimeException("double");
        }
    }

    private String m1466() {
        int var98;
        label727: {
            label726: {
                label725: {
                    label724: {
                        label804: {
                            label720: {
                                byte var86;
                                label805: {
                                    label716: {
                                        label789: {
                                            var98 = 2030510786 ^ 562234192 ^ 1259346097;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -1667118824) {
                                                byte var4;
                                                label735: {
                                                    var98 = 1748500345 ^ var98;
                                                    AutoHypixel var1 = this;
                                                    ModeSetting var8 = var1.f1665;
                                                    String var9 = var8.getMode();
                                                    String var3 = var9;
                                                    byte var10 = (byte)(-2074330715 ^ var98);
                                                    var4 = var10;
                                                    String var11 = var3;
                                                    int var12 = var11.hashCode();
                                                    int var91 = var12 ^ var98;
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var91)) {
                                                        case 92522409:
                                                            var98 ^= 804989046;
                                                            String var13 = var3;
                                                            String var2 = kxzvjphbro(m1503(), var98);
                                                            byte var14 = (byte)((var13.equals(var2)) ? 1 : 0);
                                                            if (var14 != (1415114284 ^ var98)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                    != -1563987614) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                != -1563987614
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                            != (1990058653 ^ var98)
                                                                    );

                                                                    int var168 = 475484245 ^ var98;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var98 ^= 1571083653;
                                                                byte var15 = (byte)(167525289 ^ var98);
                                                                var4 = var15;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                    != 1340202312) {
                                                                    break label727;
                                                                }

                                                                var98 = m1527(var98, 1915582363);

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)
                                                                        != 266729585) {
                                                                        throw null;
                                                                    }

                                                                    throw new RuntimeException();
                                                                } catch (RuntimeException var97) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var98)) {
                                                                        case -1237415743:
                                                                            var98 = m1527(var98, 1389143440);
                                                                            break;
                                                                        case -561356397:
                                                                            var98 = 534395066 ^ var98;
                                                                            break;
                                                                        default:
                                                                            throw new RuntimeException("Error in hash");
                                                                    }
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                    != 542876739) {
                                                                    break label804;
                                                                }

                                                                var98 = m1527(var98, 676071238);
                                                                break label735;
                                                            }

                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                                                    case 20150800:
                                                                    default:
                                                                        break label724;
                                                                    case 57415981:
                                                                        var98 ^= 404725218;
                                                                    case 379350495:
                                                                        break label735;
                                                                    case 1690715357:
                                                                }
                                                            }
                                                        case 179350054:
                                                            label691:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                                                    case 260910061:
                                                                        var98 ^= 1776674174;
                                                                        break label691;
                                                                    case 298678637:
                                                                        break;
                                                                    case 548531565:
                                                                        break label691;
                                                                    case 562420122:
                                                                    default:
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                    != 960661017
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                != (1397093127 ^ var98)
                                                                        );

                                                                        int var10000 = 1027468343 ^ var98;
                                                                        throw new IOException("double");
                                                                }
                                                            }

                                                            String var70 = var3;
                                                            String var84 = kxzvjphbro(m1504(), var98);
                                                            byte var71 = (byte)((var70.equals(var84)) ? 1 : 0);
                                                            if (var71 != (306586404 ^ var98)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                    != -1842276064) {
                                                                    break label726;
                                                                }

                                                                var98 = 1242664339 ^ var98;
                                                                byte var72 = (byte)(1482141366 ^ var98);
                                                                var4 = var72;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                    != -1027770950) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                != -1027770950
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                            != (1504979212 ^ var98)
                                                                    );

                                                                    int var127 = 1047376314 ^ var98;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var98 = 336649593 ^ var98;
                                                                break label735;
                                                            } else {
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                                                        case 57144915:
                                                                            var98 ^= 1577144554;
                                                                            break label735;
                                                                        case 284143080:
                                                                        default:
                                                                            break label727;
                                                                        case 1121059472:
                                                                            break;
                                                                        case 1331565368:
                                                                            break label735;
                                                                    }
                                                                }
                                                            }
                                                    }

                                                    label710:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                                            case 260910061:
                                                                var98 ^= 937735572;
                                                                break label710;
                                                            case 816209806:
                                                            default:
                                                                break label789;
                                                            case 1501415587:
                                                                break label710;
                                                            case 1982674444:
                                                        }
                                                    }
                                                }

                                                byte var16 = var4;
                                                int var122 = var16 ^ var98;
                                                label651:
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var122)) {
                                                    case 63585304:
                                                        var98 ^= 1251919312;
                                                        AutoHypixel var17 = this;
                                                        ModeSetting var18 = var17.f1667;
                                                        String var73 = kxzvjphbro(m1507(), var98);
                                                        byte var19 = (byte)((var18.is(var73)) ? 1 : 0);
                                                        if (var19 != (114931230 ^ var98)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 919449840) {
                                                                var98 = 1834927364 ^ var98;
                                                                return kxzvjphbro(m1499(), var98);
                                                            }
                                                            break label724;
                                                        }

                                                        var98 = m1527(var98, 1853958590);
                                                        AutoHypixel var21 = this;
                                                        ModeSetting var22 = var21.f1667;
                                                        String var23 = var22.getMode();
                                                        String var24 = var23.toLowerCase();
                                                        String var5 = var24;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1120206083) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != 1120206083
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                    != (683681066 ^ var98)
                                                            );

                                                            int var156 = 561711334 ^ var98;
                                                            throw new RuntimeException("double");
                                                        }

                                                        byte var7;
                                                        var98 = 1398870872 ^ var98;
                                                        AutoHypixel var25 = this;
                                                        ModeSetting var26 = var25.f1666;
                                                        String var27 = var26.getMode();
                                                        String var6 = var27;
                                                        byte var28 = (byte)(-993627385 ^ var98);
                                                        var7 = var28;
                                                        String var29 = var6;
                                                        int var30 = var29.hashCode();
                                                        var122 = var30 ^ var98;
                                                        label648:
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var122)) {
                                                            case 42722003:
                                                                var98 = 1224730877 ^ var98;
                                                                String var44 = var6;
                                                                String var79 = kxzvjphbro(m1510(), var98);
                                                                byte var45 = (byte)((var44.equals(var79)) ? 1 : 0);
                                                                if (var45 != (1942381573 ^ var98)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != -1640816597) {
                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                    != -1640816597
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                == (250974903 ^ var98)) {
                                                                                int var150 = 2102580871 ^ var98;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var98
                                                                                        )
                                                                                        == 1110353106
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var98
                                                                                        )
                                                                                        == (289198873 ^ var98)) {
                                                                                    var150 = 522720894 ^ var98;
                                                                                    throw new IOException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    var98 = 2063133761 ^ var98;
                                                                    byte var46 = (byte)(155093060 ^ var98);
                                                                    var7 = var46;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != 1240744480) {
                                                                        break label804;
                                                                    }

                                                                    var98 = 1098603742 ^ var98;

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)
                                                                            != 201786287) {
                                                                            throw null;
                                                                        }

                                                                        throw new RuntimeException();
                                                                    } catch (RuntimeException var93) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var98)) {
                                                                            case -1453591997:
                                                                                var98 = m1527(var98, 717414839);
                                                                                break;
                                                                            case 1110353106:
                                                                                var98 = 397167461 ^ var98;
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != -11730950) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                    != -11730950
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                != (1692338389 ^ var98)
                                                                        );

                                                                        int var149 = 2026668744 ^ var98;
                                                                        throw new IOException("double");
                                                                    }

                                                                    var98 = m1527(var98, 1627011968);
                                                                } else {
                                                                    var98 = 1289076858 ^ var98;
                                                                }
                                                                break;
                                                            case 91310343:
                                                                var98 ^= 1283483652;
                                                                String var31 = var6;
                                                                String var74 = kxzvjphbro(m1505(), var98);
                                                                byte var32 = (byte)((var31.equals(var74)) ? 1 : 0);
                                                                if (var32 != (2008671484 ^ var98)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != -1110497309) {
                                                                        break label724;
                                                                    }

                                                                    var98 = 175988410 ^ var98;
                                                                    byte var33 = (byte)(2110044743 ^ var98);
                                                                    var7 = var33;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != -299511245) {
                                                                        break label725;
                                                                    }

                                                                    var98 = 1121394233 ^ var98;
                                                                    break;
                                                                } else {
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                                                            case 133717009:
                                                                                var98 ^= 1219117187;
                                                                                break label648;
                                                                            case 757178427:
                                                                            default:
                                                                                break label720;
                                                                            case 1841897836:
                                                                                break label648;
                                                                            case 1867868732:
                                                                        }
                                                                    }
                                                                }
                                                            default:
                                                                label647:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                                                        case 46119449:
                                                                            var98 ^= 69871751;
                                                                            break label647;
                                                                        case 751716159:
                                                                            break;
                                                                        case 1805689251:
                                                                        default:
                                                                            break label716;
                                                                        case 1891082441:
                                                                            break label647;
                                                                    }
                                                                }
                                                        }

                                                        byte var34 = var7;
                                                        var122 = var34 ^ var98;
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var122)) {
                                                            case 171323813:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                                                        case 171323813:
                                                                            var98 ^= 1438087810;
                                                                        case 1121579910:
                                                                            StringBuilder var40 = new StringBuilder();
                                                                            String var77 = kxzvjphbro(m1501(), var98);
                                                                            StringBuilder var41 = var40.append(var77);
                                                                            String var78 = var5;
                                                                            StringBuilder var42 = var41.append(var78);
                                                                            return var42.toString();
                                                                        case 1083147353:
                                                                        default:
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var98
                                                                                        )
                                                                                        != -536489495
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                    != (188994947 ^ var98)
                                                                            );

                                                                            int var155 = 1081629843 ^ var98;
                                                                            throw new RuntimeException("double");
                                                                        case 1596052308:
                                                                    }
                                                                }
                                                            case 171323815:
                                                                var98 = m1527(var98, 622536340);
                                                                StringBuilder var35 = new StringBuilder();
                                                                String var75 = kxzvjphbro(m1508(), var98);
                                                                StringBuilder var36 = var35.append(var75);
                                                                String var76 = var5;
                                                                StringBuilder var37 = var36.append(var76);
                                                                return var37.toString();
                                                        }

                                                        var98 = m1527(var98, 981851226);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 749977896) {
                                                            var98 = 566018641 ^ var98;

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)
                                                                    != 101903722) {
                                                                    throw null;
                                                                }

                                                                throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var92) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var98)) {
                                                                    case 559272865:
                                                                        var98 = 1914832298 ^ var98;
                                                                        break;
                                                                    case 1179226384:
                                                                        var98 = m1527(var98, 1589743100);
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                    != -1337590030) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                != -1337590030
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                            != (524438396 ^ var98)
                                                                    );

                                                                    int var154 = 1667350351 ^ var98;
                                                                    throw new IllegalAccessException("double");
                                                                }

                                                                var98 = m1527(var98, 2081121447);
                                                                return null;
                                                            }
                                                        }
                                                        break label720;
                                                    case 63585318:
                                                        var98 = 1409690502 ^ var98;
                                                        AutoHypixel var47 = this;
                                                        ModeSetting var48 = var47.f1668;
                                                        String var49 = var48.getMode();
                                                        String var85 = var49;
                                                        byte var50 = (byte)(-406935625 ^ var98);
                                                        var86 = var50;
                                                        String var51 = var85;
                                                        int var52 = var51.hashCode();
                                                        var122 = var52 ^ var98;
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var122)) {
                                                            case 81639083:
                                                                var98 = 2058574428 ^ var98;
                                                                String var64 = var85;
                                                                String var82 = kxzvjphbro(m1500(), var98);
                                                                byte var65 = (byte)((var64.equals(var82)) ? 1 : 0);
                                                                if (var65 == (1660027412 ^ var98)) {
                                                                    var98 = m1527(var98, 722875780);
                                                                    break label805;
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                    == 395317411) {
                                                                    var98 ^= 1967779486;
                                                                    byte var66 = (byte)(398191752 ^ var98);
                                                                    var86 = var66;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != -1109433264) {
                                                                        break label726;
                                                                    }

                                                                    var98 = m1527(var98, 733697719);

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)
                                                                            != 71390422) {
                                                                            throw null;
                                                                        }

                                                                        throw new IOException();
                                                                    } catch (IOException var94) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var98)) {
                                                                            case -536489495:
                                                                                var98 = m1527(var98, 905583919);
                                                                                break;
                                                                            case 1854170112:
                                                                                var98 = 69872530 ^ var98;
                                                                                break;
                                                                            default:
                                                                                throw new IllegalAccessException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                            != 1339373712) {
                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var98
                                                                                        )
                                                                                        != 1339373712
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var98
                                                                                    )
                                                                                    == (689744293 ^ var98)) {
                                                                                    int var141 = 1262381832 ^ var98;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var98
                                                                                            )
                                                                                            == -585223469
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var98
                                                                                            )
                                                                                            == (932117572 ^ var98)) {
                                                                                        var141 = 804137470 ^ var98;
                                                                                        throw new IllegalAccessException(
                                                                                            "double"
                                                                                        );
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        var98 = 1075744898 ^ var98;
                                                                        break label805;
                                                                    }
                                                                }
                                                                break label789;
                                                            case 105662868:
                                                                var98 = m1527(var98, 852369344);
                                                                String var61 = var85;
                                                                String var81 = kxzvjphbro(m1502(), var98);
                                                                byte var62 = (byte)((var61.equals(var81)) ? 1 : 0);
                                                                if (var62 == (714033032 ^ var98)) {
                                                                    var98 = m1527(var98, 1667985432);
                                                                    break label805;
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                    == 1417296961) {
                                                                    var98 = 1245597194 ^ var98;
                                                                    byte var63 = (byte)(1622215043 ^ var98);
                                                                    var86 = var63;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != 92818451) {
                                                                        break label804;
                                                                    }

                                                                    var98 = 1201232193 ^ var98;

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)
                                                                            != 199113553) {
                                                                            throw null;
                                                                        }

                                                                        throw new RuntimeException();
                                                                    } catch (RuntimeException var95) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var98)) {
                                                                            case -139615351:
                                                                                var98 = 587167511 ^ var98;
                                                                                break;
                                                                            case 960661017:
                                                                                var98 = 992121765 ^ var98;
                                                                                break;
                                                                            default:
                                                                                throw new IllegalAccessException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        == -531227856) {
                                                                        var98 = m1527(var98, 1441723638);
                                                                        break label805;
                                                                    }
                                                                    break label716;
                                                                }
                                                                break label789;
                                                            case 134993568:
                                                                label681:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                                                        case 168005731:
                                                                            break;
                                                                        case 251560778:
                                                                            var98 ^= 128106967;
                                                                            break label681;
                                                                        case 1145168763:
                                                                        default:
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var98
                                                                                        )
                                                                                        != 1648074354
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                    != (1169236963 ^ var98)
                                                                            );

                                                                            int var134 = 707804215 ^ var98;
                                                                            throw new RuntimeException("double");
                                                                        case 2045068544:
                                                                            break label681;
                                                                    }
                                                                }

                                                                String var67 = var85;
                                                                String var83 = kxzvjphbro(m1498(), var98);
                                                                byte var68 = (byte)((var67.equals(var83)) ? 1 : 0);
                                                                if (var68 != (535009695 ^ var98)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != -14889736) {
                                                                        break label725;
                                                                    }

                                                                    var98 = 742289625 ^ var98;
                                                                    byte var69 = (byte)(870181189 ^ var98);
                                                                    var86 = var69;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != -1628485071) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                    != -1628485071
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                != (102190789 ^ var98)
                                                                        );

                                                                        int var136 = 803793233 ^ var98;
                                                                        throw new RuntimeException("double");
                                                                    }

                                                                    var98 = 2050612950 ^ var98;
                                                                    break label805;
                                                                }

                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                                                        case 208135483:
                                                                            break label805;
                                                                        case 231269959:
                                                                            var98 ^= 1443343887;
                                                                            break label805;
                                                                        case 1421047443:
                                                                        default:
                                                                            break label651;
                                                                        case 1560293704:
                                                                    }
                                                                }
                                                            case 256239108:
                                                                var98 = 1657435826 ^ var98;
                                                                String var53 = var85;
                                                                String var80 = kxzvjphbro(m1512(), var98);
                                                                byte var54 = (byte)((var53.equals(var80)) ? 1 : 0);
                                                                if (var54 != (2055941882 ^ var98)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != -732334125) {
                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                    != -732334125
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                == (1876453997 ^ var98)) {
                                                                                int var132 = 854054693 ^ var98;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var98
                                                                                        )
                                                                                        == 559272865
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var98
                                                                                        )
                                                                                        == (1408416120 ^ var98)) {
                                                                                    var132 = 1342874756 ^ var98;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    var98 = 1424454772 ^ var98;
                                                                    byte var55 = (byte)(778853006 ^ var98);
                                                                    var86 = var55;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != 1935856753) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                    != 1935856753
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                                != (630926880 ^ var98)
                                                                        );

                                                                        int var131 = 1314488342 ^ var98;
                                                                        throw new RuntimeException("double");
                                                                    }

                                                                    label623:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                                                            case 53445371:
                                                                                break label623;
                                                                            case 166838559:
                                                                                var98 ^= 113039181;
                                                                                break label623;
                                                                            case 658691918:
                                                                                break;
                                                                            case 1718306229:
                                                                            default:
                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var98
                                                                                            )
                                                                                            != 1428617195
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var98
                                                                                        )
                                                                                        == (809030407 ^ var98)) {
                                                                                        int var128 = 1501626864 ^ var98;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var98
                                                                                                )
                                                                                                == 1179226384
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var98
                                                                                                )
                                                                                                == (661699978 ^ var98)) {
                                                                                            var128 = 1174696236 ^ var98;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }
                                                                                    }
                                                                                }
                                                                        }
                                                                    }

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)
                                                                            != 252983929) {
                                                                            throw null;
                                                                        }

                                                                        throw new RuntimeException();
                                                                    } catch (RuntimeException var96) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var98)) {
                                                                            case 296369560:
                                                                                var98 = 1391036585 ^ var98;
                                                                                break;
                                                                            case 1183084057:
                                                                                var98 = 2014069465 ^ var98;
                                                                                break;
                                                                            default:
                                                                                throw new RuntimeException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                        != -2031716142) {
                                                                        break label804;
                                                                    }

                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var98)) {
                                                                            case 56278397:
                                                                            default:
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var98
                                                                                            )
                                                                                            != -123919367
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var98
                                                                                        )
                                                                                        != (1324865227 ^ var98)
                                                                                );

                                                                                int var130 = 1765695906 ^ var98;
                                                                                throw new RuntimeException("double");
                                                                            case 212566430:
                                                                                var98 ^= 423164042;
                                                                                break label805;
                                                                            case 554758688:
                                                                                break;
                                                                            case 1735760629:
                                                                                break label805;
                                                                        }
                                                                    }
                                                                } else {
                                                                    var98 = 862919018 ^ var98;
                                                                    break label805;
                                                                }
                                                            default:
                                                                var98 = m1527(var98, 1369796568);
                                                                break label805;
                                                        }
                                                    default:
                                                        var98 = m1527(var98, 1715775671);
                                                        return null;
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -1667118824) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != (787148600 ^ var98));

                                            int var135 = 1277949509 ^ var98;
                                            throw new IllegalAccessException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1183084057) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (675363208 ^ var98)) {
                                                int var137 = 759235224 ^ var98;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 1417296961
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1702472588 ^ var98)
                                                    )
                                                 {
                                                    var137 = 1963040918 ^ var98;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 395317411
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                            == (1998176548 ^ var98)) {
                                                        var137 = 289973900 ^ var98;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 742086769
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98)
                                                                == (1146738956 ^ var98)) {
                                                            var137 = 603912936 ^ var98;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -531227856) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != (1254817717 ^ var98));

                                    int var145 = 284402414 ^ var98;
                                    throw new IOException("double");
                                }

                                byte var56 = var86;
                                int var124 = var56 ^ var98;
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var124)) {
                                    case 254435907:
                                        var98 = 1138907429 ^ var98;
                                        return kxzvjphbro(m1509(), var98);
                                    case 254435912:
                                        var98 = 1801594725 ^ var98;
                                        return kxzvjphbro(m1511(), var98);
                                    case 254435916:
                                        var98 = 1818451102 ^ var98;
                                        return kxzvjphbro(m1497(), var98);
                                    case 254435918:
                                        var98 = 1310517670 ^ var98;
                                        return kxzvjphbro(m1506(), var98);
                                    default:
                                        var98 = m1527(var98, 1676143849);
                                        return null;
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -800843944) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (90439623 ^ var98)) {
                                    int var152 = 849078208 ^ var98;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 749977896
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (731838615 ^ var98)) {
                                        var152 = 1671052019 ^ var98;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 338724777) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (221581756 ^ var98)) {
                                int var159 = 782065072 ^ var98;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -2031716142
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (655816035 ^ var98)) {
                                    var159 = 1131328475 ^ var98;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -1039482304
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (774020124 ^ var98)) {
                                        var159 = 744787966 ^ var98;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 542876739
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (965796929 ^ var98)) {
                                            var159 = 427911439 ^ var98;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 92818451
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1218195573 ^ var98)) {
                                                var159 = 1124379424 ^ var98;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 1240744480
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1249917966 ^ var98)
                                                    )
                                                 {
                                                    var159 = 410708619 ^ var98;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 919449840) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (430469563 ^ var98)) {
                            int var157 = 1783897858 ^ var98;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -1110497309
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (909561964 ^ var98)) {
                                var157 = 150295548 ^ var98;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1327611010) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (598548929 ^ var98)) {
                        int var146 = 287749693 ^ var98;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -299511245
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (906820157 ^ var98)) {
                            var146 = 1626349441 ^ var98;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -14889736
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1525823469 ^ var98)) {
                                var146 = 516126928 ^ var98;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != -1842276064) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1762815274 ^ var98)) {
                    int var143 = 157815309 ^ var98;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -1109433264
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1989972727 ^ var98)) {
                        var143 = 897480650 ^ var98;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) != 1340202312) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (325313991 ^ var98)) {
                int var165 = 98521733 ^ var98;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == 1070002608
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1348612558 ^ var98)) {
                    var165 = 1752490188 ^ var98;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == -561356397
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var98) == (1613593844 ^ var98)) {
                        var165 = 442894772 ^ var98;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private void m1467(String par0) {
        int var42;
        label164: {
            var42 = 1843847597 ^ 453333402 ^ 1259346097;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -274906063) {
                label177: {
                    var42 ^= 1240295514;
                    AutoHypixel var2 = this;
                    String var8 = var2.f1675;
                    if (var8 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1594489117) {
                            var42 = 1547996596 ^ var42;
                            return;
                        }
                    } else {
                        label158:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                case 16507316:
                                    var42 ^= 946626567;
                                case 1108865317:
                                    break label177;
                                case 1214904120:
                                default:
                                    break label158;
                                case 1407578195:
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1594489117) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (2068999664 ^ var42));

                    int var61 = 1446627468 ^ var42;
                    throw new IllegalAccessException("double");
                }

                AutoHypixel var9 = this;
                NumberSetting var10 = var9.f1664;
                Double var11 = var10.getValue();
                double var12 = var11;
                double var6 = var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1670711002) {
                    var42 = 1055292692 ^ var42;
                    double var14 = var6;
                    double var4 = 0.0;
                    double var62;
                    int var16 = (var62 = var14 - var4) == 0.0 ? 0 : (var62 < 0.0 ? -1 : 1);
                    if (var16 <= (1922358735 ^ var42)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1800999301) {
                            break label164;
                        }

                        var42 = 1023794959 ^ var42;
                        String var21 = par0;
                        ChatUtil.send(var21);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 2089293314) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1862249253) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (810633058 ^ var42)) {
                                    int var51 = 52508368 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 2089293314
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1782534031 ^ var42)) {
                                        var51 = 1925157602 ^ var42;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        var42 = 1072619401 ^ var42;
                        NotificationType var22 = NotificationType.INFO;
                        String var24 = kxzvjphbro(m1513(), var42);
                        String var30 = kxzvjphbro(m1514(), var42);
                        NotificationManager.post(var22, var24, var30);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -2080445877) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -590080239) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1467503647 ^ var42)) {
                                    int var10000 = 1980409212 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -2080445877
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1541195062 ^ var42)) {
                                        var10000 = 1377767879 ^ var42;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        var42 = m1527(var42, 1273323435);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 58418703) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var41) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                case -1862249253:
                                    var42 = m1527(var42, 1723362287);
                                    break;
                                case -590080239:
                                    var42 = 788718486 ^ var42;
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1530721376) {
                            var42 = m1527(var42, 1354641168);
                            return;
                        }
                    } else {
                        var42 = 1226226071 ^ var42;
                        AutoHypixel var17 = this;
                        String var3 = par0;
                        var17.f1675 = var3;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -602725695) {
                            var42 = 2136120483 ^ var42;
                            AutoHypixel var18 = this;
                            TimerUtil var19 = var18.f1674;
                            var19.reset();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 646432730) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 646432730) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (216652921 ^ var42));

                                int var60 = 450630844 ^ var42;
                                throw new RuntimeException("double");
                            }

                            var42 = 1913364291 ^ var42;
                            NotificationType var20 = NotificationType.INFO;
                            String var23 = kxzvjphbro(m1515(), var42);
                            StringBuilder var25 = new StringBuilder();
                            String var31 = kxzvjphbro(m1516(), var42);
                            StringBuilder var26 = var25.append(var31);
                            double var32 = var6;
                            StringBuilder var27 = var26.append(var32);
                            String var34 = kxzvjphbro(m1517(), var42);
                            StringBuilder var28 = var27.append(var34);
                            String var29 = var28.toString();
                            double var35 = var6;
                            float var37 = (float)var35;
                            NotificationManager.post(var20, var23, var29, var37);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1227145791) {
                                var42 = 1929193948 ^ var42;
                                return;
                            }
                            break label164;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1670711002) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1109796446 ^ var42)) {
                    int var53 = 555623920 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -602725695
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (248460236 ^ var42)) {
                        var53 = 1906832729 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1530721376
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (128225035 ^ var42)) {
                            var53 = 1055588004 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -274906063
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1958544145 ^ var42)) {
                                var53 = 1608088261 ^ var42;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1227145791) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1155492252 ^ var42)) {
                int var57 = 1184469822 ^ var42;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1800999301
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1182685844 ^ var42)) {
                    var57 = 1435099555 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 556954402
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1462999583 ^ var42)) {
                        var57 = 827720311 ^ var42;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    private boolean m1468(GuiScreenBook par0) {
        int var43 = 1558484024 ^ 1126659476 ^ 1259346097;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1499477782) {
            var43 = 874013429 ^ var43;
            AutoHypixel var2 = this;
            GuiScreenBook var3 = par0;
            ItemStack var9 = var2.m1470(var3);
            ItemStack var5 = var9;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 106749763) {
                label244: {
                    label270: {
                        var43 = 1385118695 ^ var43;
                        ItemStack var10 = var5;
                        if (var10 == null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1843068807) {
                                var43 = 911423532 ^ var43;
                                return (((byte)(68655139 ^ var43)) != 0);
                            }
                        } else {
                            label268: {
                                var43 = 2044412585 ^ var43;
                                ItemStack var11 = var5;
                                NBTTagCompound var12 = var11.getTagCompound();
                                NBTTagCompound var6 = var12;
                                label240:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1560220978) {
                                    var43 = 1353416492 ^ var43;
                                    NBTTagCompound var13 = var6;
                                    if (var13 == null) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -643503024) {
                                            var43 = 116864631 ^ var43;
                                            return (((byte)(499362813 ^ var43)) != 0);
                                        }
                                        break label270;
                                    }

                                    var43 = m1527(var43, 1622332318);
                                    NBTTagCompound var14 = var6;
                                    String var32 = kxzvjphbro(m1518(), var43);
                                    byte var15 = (byte)((var14.hasKey(var32)) ? 1 : 0);
                                    if (var15 == (2072399380 ^ var43)) {
                                        var43 = m1527(var43, 893566069);
                                        return (((byte)(1321529953 ^ var43)) != 0);
                                    }

                                    label209:
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -600674141) {
                                        var43 ^= 825141103;
                                        NBTTagCompound var16 = var6;
                                        String var33 = kxzvjphbro(m1522(), var43);
                                        byte var17 = (byte)((var16.getBoolean(var33)) ? 1 : 0);
                                        if (var17 == (1252583803 ^ var43)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1430735834) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1430735834) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (594040619 ^ var43)
                                                );

                                                int var65 = 2062822641 ^ var43;
                                                throw new IOException("double");
                                            }

                                            var43 = 74193690 ^ var43;
                                            return (((byte)(1321529953 ^ var43)) != 0);
                                        }

                                        label233:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                                case 10948342:
                                                    var43 ^= 135627642;
                                                    break label233;
                                                case 310073435:
                                                    break;
                                                case 957749784:
                                                    break label233;
                                                case 1176722831:
                                                default:
                                                    break label209;
                                            }
                                        }

                                        NBTTagCompound var18 = var6;
                                        String var34 = kxzvjphbro(m1519(), var43);
                                        byte var4 = (byte)(1119709704 ^ var43);
                                        byte var19 = (byte)((var18.hasKey(var34, var4)) ? 1 : 0);
                                        if (var19 == (1119709697 ^ var43)) {
                                            var43 = 419057102 ^ var43;
                                            return (((byte)(1514612687 ^ var43)) != 0);
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 367742986) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 367742986) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1057119025 ^ var43)) {
                                                    int var63 = 505343611 ^ var43;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -300064792
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43)
                                                            == (1301649220 ^ var43)) {
                                                        var63 = 993932869 ^ var43;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var43 = 1877862365 ^ var43;
                                        NBTTagCompound var20 = var6;
                                        String var35 = kxzvjphbro(m1521(), var43);
                                        byte var40 = (byte)(760253908 ^ var43);
                                        NBTTagList var21 = var20.getTagList(var35, var40);
                                        NBTTagList var7 = var21;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1787064033) {
                                            break label268;
                                        }

                                        var43 = 776211694 ^ var43;
                                        byte var22 = (byte)(51675442 ^ var43);
                                        int var8 = var22;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 413403536) {
                                            break label270;
                                        }

                                        var43 ^= 2122008982;

                                        while (true) {
                                            int var23 = var8;
                                            NBTTagList var36 = var7;
                                            int var37 = var36.tagCount();
                                            if (var23 >= var37) {
                                                var43 = 656994155 ^ var43;
                                                return (((byte)(1514612687 ^ var43)) != 0);
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -344046301) {
                                                break label244;
                                            }

                                            var43 ^= 47800023;
                                            NBTTagList var24 = var7;
                                            int var38 = var8;
                                            String var25 = var24.getStringTagAt(var38);
                                            String var39 = kxzvjphbro(m1520(), var43);
                                            byte var26 = (byte)((var25.contains(var39)) ? 1 : 0);
                                            if (var26 != (2142672499 ^ var43)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -38489189) {
                                                    var43 = 1844539228 ^ var43;
                                                    return (((byte)(306706734 ^ var43)) != 0);
                                                }
                                                break label270;
                                            }

                                            label216:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                                    case 124894408:
                                                        var43 ^= 958390294;
                                                        break label216;
                                                    case 1370527135:
                                                        break;
                                                    case 1438524423:
                                                        break label216;
                                                    case 1741740318:
                                                    default:
                                                        break label244;
                                                }
                                            }

                                            var8 += 1185511012 ^ var43;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 894153514) {
                                                break;
                                            }

                                            var43 = m1527(var43, 334247197);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var43) != 87451645) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var44) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var43)) {
                                                    case -1440080958:
                                                        var43 = m1527(var43, 848173740);
                                                        break;
                                                    case 1622612490:
                                                        var43 = 735951509 ^ var43;
                                                        break;
                                                    default:
                                                        throw new IOException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1046138531) {
                                                    break label240;
                                                }

                                                var43 = m1527(var43, 446992752);
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 894153514) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1425046566 ^ var43)) {
                                            int var59 = 2100686604 ^ var43;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -600674141
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (469832922 ^ var43)) {
                                                var59 = 1420481481 ^ var43;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1560220978) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1175396413 ^ var43)) {
                                        int var57 = 227239840 ^ var43;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1046138531
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (242531248 ^ var43)) {
                                            var57 = 147065956 ^ var43;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1843068807) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1388040694 ^ var43)) {
                                int var69 = 1945175293 ^ var43;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 1787064033
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (143777246 ^ var43)) {
                                    var69 = 169824550 ^ var43;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 413403536) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (249290339 ^ var43)) {
                            int var66 = 731773207 ^ var43;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -38489189
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (125776659 ^ var43)) {
                                var66 = 547339203 ^ var43;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -643503024
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1804695368 ^ var43)) {
                                    var66 = 1344053360 ^ var43;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -344046301) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (661125172 ^ var43)) {
                        int var61 = 1828195033 ^ var43;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1440080958
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1961009363 ^ var43)) {
                            var61 = 1029358649 ^ var43;
                            throw new RuntimeException("double");
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 106749763) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (1824154905 ^ var43));

                int var56 = 1102724952 ^ var43;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -768000390) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1059045703 ^ var43)) {
                    int var10000 = 345768297 ^ var43;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1499477782
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1536250903 ^ var43)) {
                        var10000 = 509813274 ^ var43;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private void m1469() {
        int var17;
        label83: {
            label88: {
                var17 = 1349685204 ^ 960041281 ^ 1259346097;
                label71:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 316420385) {
                    var17 = 179573101 ^ var17;
                    Minecraft var1 = mc;
                    EntityPlayerSP var5 = var1.thePlayer;
                    if (var5 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1199356489) {
                            break label88;
                        }

                        var17 ^= 1835220120;
                        Minecraft var6 = mc;
                        EntityPlayerSP var7 = var6.thePlayer;
                        String var2 = kxzvjphbro(m1523(), var17);
                        var7.sendChatMessage(var2);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 744840842) {
                            break label83;
                        }

                        var17 = 1231759126 ^ var17;
                        AutoHypixel var8 = this;
                        TimerUtil var9 = var8.f1677;
                        var9.reset();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1732011576) {
                            break label71;
                        }

                        var17 = 1182280965 ^ var17;
                    } else {
                        label78:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                case 256908786:
                                    var17 ^= 1651521163;
                                    break label78;
                                case 321266328:
                                default:
                                    break label88;
                                case 1143543868:
                                    break;
                                case 1303024806:
                                    break label78;
                            }
                        }
                    }

                    Minecraft var10 = mc;
                    Object var12 = null;
                    var10.displayGuiScreen((GuiScreen)var12);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1425870354) {
                        break label83;
                    }

                    var17 ^= 1946734912;
                    NotificationType var11 = NotificationType.SUCCESS;
                    String var13 = kxzvjphbro(m1524(), var17);
                    String var3 = kxzvjphbro(m1525(), var17);
                    float var4 = 2.0F;
                    NotificationManager.post(var11, var13, var3, var4);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -189037551) {
                        var17 = 1743684557 ^ var17;
                        return;
                    }
                    break label88;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1732011576) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (2076589173 ^ var17)) {
                        int var10000 = 1349772755 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 316420385
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1534444222 ^ var17)) {
                            var10000 = 1662190586 ^ var17;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -189037551) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (491226616 ^ var17)) {
                    int var20 = 2089748239 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1199356489
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (574931003 ^ var17)) {
                        var20 = 1064527779 ^ var17;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -875586950) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (814497978 ^ var17)) {
                int var22 = 1603052305 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 744840842
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (100736476 ^ var17)) {
                    var22 = 702737549 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1425870354
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (453717624 ^ var17)) {
                        var22 = 329846637 ^ var17;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    private ItemStack m1470(GuiScreenBook par0) {
        int var20 = 7049059 ^ 1837098411 ^ 1259346097;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 807637961) {
            var20 = 1807501532 ^ var20;

            label97: {
                try {
                    Class<GuiScreenBook> var2 = GuiScreenBook.class;
                    String var3 = kxzvjphbro(m1526(), var20);
                    Field var5 = var2.getDeclaredField(var3);
                    Field var4 = var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1841419562) {
                        var20 ^= 774506273;
                        Field var6 = var4;
                        byte var14 = (byte)(1670528389 ^ var20);
                        var6.setAccessible((var14 != 0));
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 479325219) {
                            break label97;
                        }

                        var20 ^= 2107256195;
                        Field var7 = var4;
                        GuiScreenBook var15 = par0;
                        Object var8 = var7.get(var15);
                        ItemStack var9 = (ItemStack)var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -264208328) {
                            var20 ^= 1588400072;
                            return var9;
                        }
                    }
                } catch (ReflectiveOperationException var21) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                        case -264208328:
                            var20 = m1527(var20, 1570190937);
                            break;
                        case 479325219:
                            var20 ^= 537730010;
                            break;
                        case 1841419562:
                            var20 ^= 237444347;
                            break;
                        default:
                            throw new IOException("Error in hash");
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 486093554) {
                        var20 = 1252435961 ^ var20;
                        return null;
                    }
                } catch (Throwable var22) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                        case -264208328:
                            var20 ^= 1534796313;
                            break;
                        case 479325219:
                            var20 ^= 652283802;
                            break;
                        case 1841419562:
                            var20 = m1527(var20, 147523771);
                            break;
                        default:
                            throw new IllegalAccessException("Error in hash");
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 731484402) {
                        var20 = 811890435 ^ var20;
                        return null;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1464194837) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (897853590 ^ var20)) {
                        int var27 = 236483421 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 486093554
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1625653652 ^ var20)) {
                            var27 = 2131447132 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 86572666
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (364530366 ^ var20)) {
                                var27 = 1892846717 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 731484402
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (362871396 ^ var20)) {
                                    var27 = 1418800230 ^ var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -264208328
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (935383320 ^ var20)) {
                                        var27 = 1178252907 ^ var20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1841419562
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (363786426 ^ var20)) {
                                            var27 = 1672399154 ^ var20;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 479325219) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (846092879 ^ var20));

            int var33 = 303316727 ^ var20;
            throw new RuntimeException("double");
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1238109496) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (36489179 ^ var20)) {
                    int var10000 = 1442239530 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 807637961
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2005969247 ^ var20)) {
                        var10000 = 982365803 ^ var20;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    static {
        f1682[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1682[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1682[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1682[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1682[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1682[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1682[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1682[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1682[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1682[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1682[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1682[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1682[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1682[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1682[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1682[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1682[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(-8689408478034348846L).nextInt();
        f1679 = 841245672 ^ var3;
    }

    public static String kxzvjphbro(byte[] par0, int par1) {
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
            byte[] var27 = f1681;
            int var31 = var7;
            byte[] var34 = f1681;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m1474() {
        return new byte[]{114, 19, 67, 91, 27, 39, 81, 102, 39, 67, 5, 27, 60, 80, 105, 34, 107, 48, 114};
    }

    private static byte[] m1475() {
        return new byte[]{-70, -37, 114, 43, 40, 119, 97, 51, 18, 2, 50, 75, 14, 17, 92, 97};
    }

    private static byte[] m1476() {
        return new byte[]{-72, -40, 114, 63, 44, 123, 102, 42, 19, 0, 49, 75, 11, 21, 94, 102};
    }

    private static byte[] m1477() {
        return new byte[]{-65, -34, 114, 62, 41, 117, 101, 43, 16, 7, 55, 75, 10, 16, 80, 101};
    }

    private static byte[] m1478() {
        return new byte[]{-67, -37, 116, 40, 40, 102, 105, 42, 17, 24};
    }

    private static byte[] m1479() {
        return new byte[]{
            -67, -33, 117, 35, 47, 101, 105, 39, 19, 26, 52, 96, 10, 16, 93, 101, 83, 108, 70, 60, 34, 21, 109, 78
        };
    }

    private static byte[] m1480() {
        return new byte[]{
            -67,
            -33,
            117,
            35,
            47,
            48,
            105,
            35,
            19,
            25,
            52,
            73,
            10,
            16,
            93,
            112,
            83,
            119,
            70,
            100,
            34,
            25,
            109,
            76,
            19,
            70,
            94,
            107,
            119,
            92,
            42,
            122,
            102,
            34,
            22,
            124,
            8,
            43,
            70,
            74,
            114,
            10,
            45,
            124,
            101,
            40,
            31,
            86,
            49,
            74,
            13,
            12,
            95,
            111,
            95,
            39,
            74,
            37,
            39,
            20,
            106,
            70,
            17,
            6,
            82,
            117,
            123,
            84,
            47,
            36
        };
    }

    private static byte[] m1481() {
        return new byte[]{-65, -44, 117, 76, 41, 123, 99, 61, 17, 18, 61, 79, 4, 27};
    }

    private static byte[] m1482() {
        return new byte[]{-67, -34, 114, 65, 34, 127, 98, 53, 31, 85};
    }

    private static byte[] m1483() {
        return new byte[]{
            -67,
            -36,
            112,
            34,
            44,
            49,
            96,
            36,
            21,
            29,
            52,
            74,
            15,
            17,
            94,
            113,
            90,
            112,
            64,
            96,
            34,
            27,
            104,
            66,
            16,
            20,
            87,
            53,
            113,
            85,
            42,
            105,
            99,
            52,
            21,
            51,
            1,
            96,
            64,
            83,
            114,
            14,
            40,
            114,
            102,
            63,
            22,
            7,
            55,
            76,
            13,
            4,
            90,
            58,
            92,
            96,
            67,
            50,
            33,
            30,
            106,
            70,
            20,
            73,
            81,
            104,
            114,
            88,
            41,
            123,
            97,
            43,
            17,
            115,
            7,
            35,
            67,
            64,
            113,
            4,
            42,
            114,
            98,
            112
        };
    }

    private static byte[] m1484() {
        return new byte[]{-67, -44, 119, 71, 43, 98, 101, 51, 19, 27, 52, 90, 8, 67};
    }

    private static byte[] m1485() {
        return new byte[]{-65, -44, 115, 92, 42, 108, 96, 58, 22, 80, 61, 91, 8, 13, 80, 114, 83, 98, 65, 47};
    }

    private static byte[] m1486() {
        return new byte[]{-72, -34, 113, 81, 35, 122, 103, 59, 20, 87, 55, 89, 4, 4, 90, 117, 82, 96, 70, 37};
    }

    private static byte[] m1487() {
        return new byte[]{-67, -33, 112, 93, 43, 98, 99, 49, 30, 82, 52, 67, 15, 12, 89, 121, 89, 111, 75, 38, 34, 2};
    }

    private static byte[] m1488() {
        return new byte[]{-65, -39, 114, 91, 44, 99, 97, 39, 18, 80, 48, 65, 13, 14, 94, 126, 94, 105, 65, 34, 34, 0};
    }

    private static byte[] m1489() {
        return new byte[]{-67, -37, 118, 12, 40, 115, 99, 51, 17, 23, 50, 14, 12, 12, 92, 102, 83, 99, 67, 55, 38, 82};
    }

    private static byte[] m1490() {
        return new byte[]{
            -67,
            -43,
            119,
            20,
            41,
            127,
            98,
            35,
            16,
            84,
            52,
            74,
            8,
            7,
            91,
            99,
            88,
            101,
            69,
            101,
            34,
            24,
            111,
            72,
            21,
            3,
            85,
            121,
            116,
            18,
            42,
            96,
            100,
            51,
            16,
            53,
            3,
            47,
            69,
            77,
            114,
            12,
            47,
            112,
            99,
            37,
            20,
            22,
            50,
            72,
            13,
            72
        };
    }

    private static byte[] m1491() {
        return new byte[]{-66, -36, 112, 80, 40, 127, 101, 51, 17, 87, 55, 64, 15, 0, 90, 120, 95, 109, 68, 35, 33, 1};
    }

    private static byte[] m1492() {
        return new byte[]{-66, -36, 119, 83, 43, 97, 105, 38, 17, 85, 55, 91, 8, 5, 89, 118, 83, 103, 68, 33};
    }

    private static byte[] m1493() {
        return new byte[]{-65, -33, 119, 26, 47, 121, 97, 51, 19, 9, 54, 15, 13, 5, 91, 117, 95, 101, 65, 40, 39, 28};
    }

    private static byte[] m1494() {
        return new byte[]{-67, -33, 116, 18, 34, 124, 104, 43, 20, 84, 52, 76, 11, 9, 80, 115, 82, 108, 65, 100};
    }

    private static byte[] m1495() {
        return new byte[]{-67, -35, 113, 26, 42, 122, 105, 34, 16, 83, 52, 93, 14, 7, 88, 126, 83, 32};
    }

    private static byte[] m1496() {
        return new byte[]{
            -65,
            -40,
            114,
            29,
            46,
            114,
            98,
            60,
            22,
            4,
            49,
            10,
            13,
            17,
            93,
            126,
            95,
            33,
            65,
            54,
            34,
            30,
            110,
            78,
            20,
            28,
            87,
            52,
            119,
            85,
            42,
            110,
            100,
            59,
            22,
            51,
            3,
            40,
            67,
            29,
            118,
            79,
            40,
            112,
            96,
            57,
            19,
            27,
            52,
            77,
            8,
            8,
            93,
            51,
            88,
            108,
            67,
            38,
            38,
            5,
            104,
            74,
            22,
            67
        };
    }

    private static byte[] m1497() {
        return new byte[]{
            -70,
            -34,
            122,
            66,
            40,
            102,
            102,
            63,
            31,
            20,
            55,
            91,
            10,
            67,
            88,
            119,
            94,
            109,
            68,
            36,
            42,
            2,
            104,
            75,
            16,
            22,
            94,
            98,
            113,
            99,
            45,
            106,
            97,
            55,
            23,
            52,
            6,
            40,
            75,
            81,
            112,
            53,
            44,
            102,
            105,
            39,
            21,
            21
        };
    }

    private static byte[] m1498() {
        return new byte[]{-71, -33, 118, 58, 43, 107, 103, 62, 18, 18, 54, 93};
    }

    private static byte[] m1499() {
        return new byte[]{
            -67,
            -44,
            115,
            64,
            43,
            100,
            105,
            51,
            20,
            26,
            52,
            90,
            12,
            68,
            89,
            99,
            83,
            104,
            65,
            36,
            34,
            16,
            107,
            74,
            23,
            6,
            94,
            65,
            112,
            83,
            42,
            107,
            96,
            47,
            18,
            53,
            8,
            42,
            65,
            71
        };
    }

    private static byte[] m1500() {
        return new byte[]{-67, -38, 117, 63, 43, 103, 102, 59, 22, 1, 52, 65, 10, 5, 89, 99};
    }

    private static byte[] m1501() {
        return new byte[]{
            -67, -37, 123, 77, 42, 111, 104, 50, 31, 23, 52, 85, 4, 73, 88, 105, 82, 103, 74, 43, 34, 27, 99, 125
        };
    }

    private static byte[] m1502() {
        return new byte[]{-69, -35, 119, 47, 40, 123, 97, 32, 21, 22, 52, 67, 12, 6, 90, 97};
    }

    private static byte[] m1503() {
        return new byte[]{-67, -40, 114, 61, 42, 125, 101, 45, 31, 0, 52, 78, 13, 23, 88, 96};
    }

    private static byte[] m1504() {
        return new byte[]{-65, -36, 117, 44, 35, 116, 101, 50, 19, 7, 53, 76, 9, 26, 95, 101};
    }

    private static byte[] m1505() {
        return new byte[]{-66, -36, 115, 39, 45, 127, 96, 39, 31, 21, 55, 71, 12, 13, 95, 102};
    }

    private static byte[] m1506() {
        return new byte[]{
            -67,
            -33,
            112,
            67,
            46,
            103,
            98,
            56,
            17,
            19,
            54,
            81,
            11,
            69,
            89,
            115,
            89,
            99,
            67,
            37,
            32,
            3,
            110,
            74,
            20,
            17,
            80,
            101,
            112,
            105,
            44,
            111,
            96,
            53,
            16,
            40,
            1,
            51,
            65,
            123,
            118,
            31,
            40,
            125,
            103,
            37,
            20,
            21,
            50,
            75
        };
    }

    private static byte[] m1507() {
        return new byte[]{-67, -35, 119, 48, 40, 119, 99, 59, 23, 25, 52, 74, 5, 7};
    }

    private static byte[] m1508() {
        return new byte[]{
            -72,
            -33,
            117,
            67,
            45,
            98,
            101,
            59,
            30,
            22,
            54,
            84,
            11,
            70,
            92,
            98,
            90,
            108,
            70,
            32,
            37,
            25,
            109,
            93,
            19,
            63
        };
    }

    private static byte[] m1509() {
        return new byte[]{
            -67,
            -38,
            123,
            69,
            34,
            100,
            102,
            59,
            16,
            19,
            51,
            90,
            13,
            73,
            90,
            119,
            90,
            98,
            67,
            32,
            43,
            5,
            98,
            73,
            16,
            18,
            81,
            101,
            117,
            98,
            42,
            96,
            99,
            55,
            19,
            59,
            1,
            44,
            74,
            86,
            122,
            55,
            44,
            121,
            102,
            57,
            17,
            30
        };
    }

    private static byte[] m1510() {
        return new byte[]{-67, -43, 119, 58, 40, 112, 96, 63, 16, 31};
    }

    private static byte[] m1511() {
        return new byte[]{
            -71,
            -37,
            122,
            70,
            42,
            102,
            100,
            58,
            30,
            23,
            50,
            91,
            14,
            65,
            88,
            117,
            91,
            108,
            71,
            33,
            42,
            6,
            106,
            75,
            18,
            19,
            95,
            97,
            116,
            99,
            41,
            107,
            97,
            51,
            18,
            39,
            5,
            55,
            75,
            126,
            114,
            12,
            46,
            120,
            104,
            38,
            16,
            8
        };
    }

    private static byte[] m1512() {
        return new byte[]{-66, -36, 118, 61, 34, 124, 96, 50, 31, 30};
    }

    private static byte[] m1513() {
        return new byte[]{-67, -44, 123, 45, 47, 96, 102, 43, 22, 31, 52, 115, 4, 11, 93, 113, 92, 112};
    }

    private static byte[] m1514() {
        return new byte[]{
            -67,
            -44,
            123,
            63,
            47,
            112,
            102,
            49,
            22,
            20,
            52,
            74,
            4,
            9,
            93,
            119,
            92,
            41,
            67,
            56,
            34,
            20,
            99,
            89,
            19,
            67,
            81,
            106,
            114,
            89,
            42,
            36,
            104,
            63,
            22,
            121,
            7,
            37,
            67,
            69,
            114,
            20,
            35,
            48,
            101,
            51,
            16,
            27,
            52,
            69,
            13,
            13,
            81,
            52
        };
    }

    private static byte[] m1515() {
        return new byte[]{-75, -34, 115, 41, 47, 106, 103, 34, 23, 21, 55, 123, 15, 8, 81, 117, 91, 121};
    }

    private static byte[] m1516() {
        return new byte[]{
            -75,
            -34,
            115,
            59,
            47,
            122,
            103,
            56,
            23,
            30,
            55,
            66,
            15,
            10,
            81,
            115,
            91,
            32,
            75,
            57,
            35,
            31,
            111,
            86,
            17,
            65,
            86,
            106,
            113,
            90,
            40,
            40,
            104,
            62,
            18,
            123,
            9,
            46,
            66,
            69,
            119,
            20,
            45,
            55,
            97,
            56,
            21,
            18,
            54,
            66,
            4,
            3,
            89,
            50,
            82,
            107,
            66,
            47,
            39,
            91
        };
    }

    private static byte[] m1517() {
        return new byte[]{-75, -34, 115, 27};
    }

    private static byte[] m1518() {
        return new byte[]{
            -66,
            -36,
            116,
            1,
            40,
            103,
            104,
            37,
            31,
            26,
            55,
            83,
            11,
            7,
            90,
            119,
            82,
            65,
            74,
            45,
            33,
            28,
            108,
            66,
            20,
            39,
            95,
            98,
            123,
            80,
            41,
            126,
            103,
            41,
            17,
            59,
            9,
            37,
            74,
            70
        };
    }

    private static byte[] m1519() {
        return new byte[]{-67, -35, 114, 18, 44, 118, 104, 55, 30, 17, 52, 89};
    }

    private static byte[] m1520() {
        return new byte[]{
            -66,
            -35,
            119,
            57,
            45,
            124,
            99,
            55,
            30,
            27,
            55,
            89,
            8,
            7,
            95,
            53,
            89,
            118,
            75,
            46,
            33,
            19,
            111,
            77,
            17,
            70,
            84,
            114,
            122,
            82,
            41,
            105,
            100,
            123,
            20,
            61,
            2,
            33,
            75,
            88,
            113,
            15,
            47,
            112,
            103,
            113,
            21,
            3,
            60,
            77,
            14,
            65,
            93,
            127,
            93,
            114,
            64,
            52,
            42,
            90,
            105,
            90,
            19,
            12,
            80,
            124,
            113,
            88,
            34,
            102,
            98,
            49,
            22,
            60,
            6,
            54,
            64,
            7,
            122,
            3,
            41,
            120,
            101,
            48,
            17,
            84,
            55,
            93,
            5,
            28,
            91,
            127,
            95,
            103,
            68,
            54,
            33,
            87,
            98,
            86,
            21,
            15,
            82,
            53,
            117,
            81,
            41,
            103,
            105,
            62,
            16,
            46,
            4,
            41,
            68,
            74,
            113,
            26,
            34,
            123,
            99,
            119,
            19,
            1,
            51,
            64,
            14,
            5,
            80,
            98,
            89,
            104,
            70,
            46,
            37,
            19,
            105,
            15,
            30,
            7,
            84,
            120,
            119,
            23,
            45,
            127,
            98,
            53,
            27,
            55,
            2,
            99,
            70,
            105,
            117,
            21,
            41,
            99,
            104,
            54,
            21,
            10,
            49,
            76,
            10,
            11,
            91,
            54,
            82,
            90,
            64,
            38,
            39,
            3,
            109,
            90,
            21,
            0,
            95,
            108,
            113,
            26
        };
    }

    private static byte[] m1521() {
        return new byte[]{-69, -38, 115, 25, 46, 117, 104, 48, 17, 17, 51, 88};
    }

    private static byte[] m1522() {
        return new byte[]{
            -67,
            -34,
            118,
            1,
            46,
            102,
            98,
            46,
            23,
            25,
            52,
            81,
            9,
            7,
            92,
            118,
            88,
            74,
            66,
            46,
            34,
            30,
            110,
            66,
            18,
            38,
            85,
            105,
            115,
            83,
            42,
            124,
            101,
            41,
            23,
            58,
            3,
            46,
            66,
            69
        };
    }

    private static byte[] m1523() {
        return new byte[]{
            -67,
            -35,
            117,
            66,
            35,
            99,
            103,
            48,
            21,
            22,
            52,
            67,
            10,
            5,
            81,
            127,
            93,
            108,
            64,
            56,
            34,
            82,
            109,
            76,
            31,
            6,
            80,
            125,
            113,
            89,
            42,
            125,
            102,
            43
        };
    }

    private static byte[] m1524() {
        return new byte[]{
            -67, -36, 118, 42, 42, 99, 99, 35, 20, 28, 52, 99, 9, 25, 88, 99, 89, 104, 65, 58, 34, 22, 110, 71
        };
    }

    private static byte[] m1525() {
        return new byte[]{
            -67,
            -36,
            118,
            42,
            42,
            117,
            99,
            52,
            20,
            22,
            52,
            91,
            9,
            20,
            88,
            118,
            89,
            101,
            65,
            98,
            34,
            59,
            110,
            82,
            22,
            16,
            84,
            127,
            112,
            77,
            42,
            105,
            101,
            53,
            19,
            122,
            2,
            51,
            65,
            76,
            114,
            7,
            46,
            126,
            96,
            52,
            21,
            27,
            54,
            78,
            13,
            19,
            92,
            50,
            90,
            96,
            64,
            45,
            32,
            23,
            106,
            11,
            18,
            19,
            87,
            99,
            113,
            88,
            40,
            105,
            97,
            42,
            23,
            117
        };
    }

    private static byte[] m1526() {
        return new byte[]{-67, -33, 115, 10, 34, 121, 104, 59, 17, 17, 52, 103, 12, 1, 80, 121};
    }

    private static int m1527(int par0, int par1) {
        return par0 ^ par1;
    }
}
