package dev.tenacity.module.impl.combat;


import dev.tenacity.event.impl.player.UpdateEvent;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.event.impl.game.WorldEvent;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.combat.KillAura;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import org.lwjglx.input.Mouse;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class Clicker extends Module {
    private BooleanSetting f737;
    private BooleanSetting f738;
    private MultipleBoolSetting f739;
    private ModeSetting f740;
    private NumberSetting f741;
    private NumberSetting f742;
    private BooleanSetting f743;
    private BooleanSetting f744;
    private BooleanSetting f745;
    private BooleanSetting f746;
    private BooleanSetting f747;
    private BooleanSetting f748;
    private BooleanSetting f749;
    private Clicker.ClickPatternScheduler f750;
    private Clicker.ClickPatternScheduler f751;
    private static int f752;
    private transient int f753;
    private static String[] f754 = new String[15];

    public Clicker() {
        super("Clicker", Category.COMBAT, "Automatically clicks with technique-specific left and right timing.");
        int var156 = 1222186598 ^ 726135038;
        
        String var2 = "Clicker";
        Category var3 = Category.COMBAT;
        String var4 = "Automatically clicks with technique-specific left and right timing.";
        
        var156 = m542(var156, 1787430963);
        var156 = 1908237207 ^ 719986915 ^ Integer.parseInt("1380167135");
        this.f753 = 1267233507 ^ f752;
        var156 = m542(var156, 946156010);
        var156 = 1322194419 ^ var156;
        Clicker var11 = this;
        String var69 = "Left";
        boolean var5 = true;
        BooleanSetting var37 = new BooleanSetting(var69, var5);
        var11.f737 = var37;
        var156 = 806452082 ^ var156;
        Clicker var12 = this;
        String var70 = "Right";
        boolean var95 = false;
        BooleanSetting var38 = new BooleanSetting(var70, var95);
        var12.f738 = var38;
        var156 = 1692966513 ^ var156;
        Clicker var13 = this;
        String var71 = "Buttons";
        byte var96 = 2;
        BooleanSetting[] var97 = new BooleanSetting[var96];
        byte var6 = 0;
        Clicker var7 = this;
        BooleanSetting var139 = var7.f737;
        var97[var6] = var139;
        byte var134 = 1;
        Clicker var140 = this;
        BooleanSetting var141 = var140.f738;
        var97[var134] = var141;
        MultipleBoolSetting var39 = new MultipleBoolSetting(var71, var97);
        var13.f739 = var39;
        var156 = 972368643 ^ var156;
        Clicker var14 = this;
        String var72 = "Click Mode";
        String var98 = "Normal";
        byte var132 = 4;
        String[] var133 = new String[var132];
        byte var142 = 0;
        String var8 = "Normal";
        var133[var142] = var8;
        byte var143 = 1;
        String var146 = "Drag";
        var133[var143] = var146;
        byte var144 = 2;
        String var147 = "Jitter";
        var133[var144] = var147;
        byte var145 = 3;
        String var148 = "Butterfly";
        var133[var145] = var148;
        ModeSetting var40 = new ModeSetting(var72, var98, var133);
        var14.f740 = var40;
        var156 = 428515736 ^ var156;
        Clicker var15 = this;
        String var73 = "Min CPS";
        double var99 = 8.0;
        double var135 = 20.0;
        double var149 = 1.0;
        double var9 = 0.1;
        NumberSetting var41 = new NumberSetting(var73, var99, var135, var149, var9);
        var15.f741 = var41;
        var156 = 1126822301 ^ var156;
        Clicker var16 = this;
        String var74 = "Max CPS";
        double var101 = 12.0;
        double var137 = 20.0;
        double var151 = 1.0;
        double var153 = 0.1;
        NumberSetting var42 = new NumberSetting(var74, var101, var137, var151, var153);
        var16.f742 = var42;
        var156 = 693155833 ^ var156;
        Clicker var17 = this;
        String var75 = "Weapons only";
        boolean var103 = false;
        BooleanSetting var43 = new BooleanSetting(var75, var103);
        var17.f743 = var43;
        var156 = 622575417 ^ var156;
        Clicker var18 = this;
        String var76 = "Blocks only";
        boolean var104 = false;
        BooleanSetting var44 = new BooleanSetting(var76, var104);
        var18.f744 = var44;
        var156 = 1747708194 ^ var156;
        Clicker var19 = this;
        String var77 = "Require pressed";
        boolean var105 = true;
        BooleanSetting var45 = new BooleanSetting(var77, var105);
        var19.f745 = var45;
        var156 = 234300635 ^ var156;
        Clicker var20 = this;
        String var78 = "Allow Mining";
        boolean var106 = true;
        BooleanSetting var46 = new BooleanSetting(var78, var106);
        var20.f746 = var46;
        var156 = 1095783807 ^ var156;
        Clicker var21 = this;
        String var79 = "Click While Using Item";
        boolean var107 = false;
        BooleanSetting var47 = new BooleanSetting(var79, var107);
        var21.f747 = var47;
        var156 = 110009238 ^ var156;
        Clicker var22 = this;
        String var80 = "Inventory";
        boolean var108 = false;
        BooleanSetting var48 = new BooleanSetting(var80, var108);
        var22.f748 = var48;
        var156 = 937219575 ^ var156;
        Clicker var23 = this;
        String var81 = "Pause on KillAura";
        boolean var109 = true;
        BooleanSetting var49 = new BooleanSetting(var81, var109);
        var23.f749 = var49;
        var156 = 1726556228 ^ var156;
        Clicker var24 = this;
        Random var82 = new Random();
        Clicker.ClickPatternScheduler var50 = new Clicker.ClickPatternScheduler(var82);
        var24.f750 = var50;
        var156 = 2119964411 ^ var156;
        Clicker var25 = this;
        Random var83 = new Random();
        Clicker.ClickPatternScheduler var51 = new Clicker.ClickPatternScheduler(var83);
        var25.f751 = var51;
        var156 = 1967951356 ^ var156;
        Clicker var26 = this;
        NumberSetting var27 = var26.f741;
        Clicker var52 = this;
        ModeSetting var53 = var52.f740;
        Predicate var64 = par0 -> {
            int var6x = 1904185555 ^ 1607742748 ^ 2063952619;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -1384744670) {
                var6x = 476591655 ^ var6x;
                ModeSetting var1x = par0;
                String var2x = etsirgwsng(m537(), m532(), var6x);
                return var1x.is(var2x);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != 1312278554) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1758540517 ^ var6x)) {
                    int var10000 = 707618228 ^ var6x;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -1384744670
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1690754466 ^ var6x)) {
                        var10000 = 1500125327 ^ var6x;
                        throw new IOException();
                    }
                }
            }
        };
        var27.addParent(var53, var64);
        var156 = 648007608 ^ var156;
        Clicker var28 = this;
        NumberSetting var29 = var28.f742;
        Clicker var54 = this;
        ModeSetting var55 = var54.f740;
        Predicate var65 = par0 -> {
            int var6x = 1678472004 ^ 238052217 ^ 2063952619;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -1980508496) {
                var6x = 104328873 ^ var6x;
                ModeSetting var1x = par0;
                String var2x = etsirgwsng(m536(), m532(), var6x);
                return var1x.is(var2x);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != -1202936840) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1424325961 ^ var6x)) {
                    int var10000 = 42646392 ^ var6x;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -1980508496
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (603674084 ^ var6x)) {
                        var10000 = 282302116 ^ var6x;
                        throw new IllegalAccessException();
                    }
                }
            }
        };
        var29.addParent(var55, var65);
        var156 = 1403226784 ^ var156;
        Clicker var30 = this;
        BooleanSetting var31 = var30.f743;
        Clicker var56 = this;
        MultipleBoolSetting var57 = var56.f739;
        Predicate var66 = par0 -> {
            int var6x = 37752034 ^ 217386651 ^ 2063952619;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -1383906157) {
                var6x = 63563573 ^ var6x;
                MultipleBoolSetting var1x = par0;
                String var2x = etsirgwsng(m535(), m532(), var6x);
                return var1x.isEnabled(var2x);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != -1383906157) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1995360221 ^ var6x)) {
                    int var10000 = 193617132 ^ var6x;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -1278444229
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (538485285 ^ var6x)) {
                        var10000 = 860791258 ^ var6x;
                        throw new IllegalAccessException();
                    }
                }
            }
        };
        var31.addParent(var57, var66);
        var156 = 886408206 ^ var156;
        Clicker var32 = this;
        BooleanSetting var33 = var32.f746;
        Clicker var58 = this;
        MultipleBoolSetting var59 = var58.f739;
        Predicate var67 = par0 -> {
            int var6x = 1126900084 ^ 1391413614 ^ 2063952619;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 1443370891) {
                var6x = 1575595998 ^ var6x;
                MultipleBoolSetting var1x = par0;
                String var2x = etsirgwsng(m534(), m532(), var6x);
                return var1x.isEnabled(var2x);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != -1186633351) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (2122529963 ^ var6x)) {
                    int var10000 = 81336689 ^ var6x;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 1443370891
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (964998901 ^ var6x)) {
                        var10000 = 1053282682 ^ var6x;
                        throw new IllegalAccessException();
                    }
                }
            }
        };
        var33.addParent(var59, var67);
        var156 = 1130126346 ^ var156;
        Clicker var34 = this;
        BooleanSetting var35 = var34.f744;
        Clicker var60 = this;
        MultipleBoolSetting var61 = var60.f739;
        Predicate var68 = par0 -> {
            int var6x = 1087235363 ^ 1481720059 ^ 2063952619;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == 483293595) {
                var6x = 519989814 ^ var6x;
                MultipleBoolSetting var1x = par0;
                String var2x = etsirgwsng(m533(), m532(), var6x);
                return var1x.isEnabled(var2x);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) != 483293595) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (376526732 ^ var6x)) {
                    int var10000 = 1338907286 ^ var6x;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == -348313557
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6x) == (1031388319 ^ var6x)) {
                        var10000 = 820461214 ^ var6x;
                        throw new RuntimeException();
                    }
                }
            }
        };
        var35.addParent(var61, var68);
        var156 = 1193975744 ^ var156;
        Clicker var36 = this;
        byte var62 = 11;
        Setting[] var63 = new Setting[var62];
        byte var84 = 0;
        Clicker var110 = this;
        MultipleBoolSetting var111 = var110.f739;
        var63[var84] = var111;
        byte var85 = 1;
        Clicker var112 = this;
        ModeSetting var113 = var112.f740;
        var63[var85] = var113;
        byte var86 = 2;
        Clicker var114 = this;
        NumberSetting var115 = var114.f741;
        var63[var86] = var115;
        byte var87 = 3;
        Clicker var116 = this;
        NumberSetting var117 = var116.f742;
        var63[var87] = var117;
        byte var88 = 4;
        Clicker var118 = this;
        BooleanSetting var119 = var118.f743;
        var63[var88] = var119;
        byte var89 = 5;
        Clicker var120 = this;
        BooleanSetting var121 = var120.f744;
        var63[var89] = var121;
        byte var90 = 6;
        Clicker var122 = this;
        BooleanSetting var123 = var122.f745;
        var63[var90] = var123;
        byte var91 = 7;
        Clicker var124 = this;
        BooleanSetting var125 = var124.f746;
        var63[var91] = var125;
        byte var92 = 8;
        Clicker var126 = this;
        BooleanSetting var127 = var126.f747;
        var63[var92] = var127;
        byte var93 = 9;
        Clicker var128 = this;
        BooleanSetting var129 = var128.f748;
        var63[var93] = var129;
        byte var94 = 10;
        Clicker var130 = this;
        BooleanSetting var131 = var130.f749;
        var63[var94] = var131;
        var36.addSettings(var63);
        var156 = 847418611 ^ var156;
    }

    @Override
    public void onEnable() {
        int var5 = 302266643 ^ 253504362 ^ 814553096;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1822970761) {
            var5 ^= 1621512022;
            Clicker var1 = this;
            var1.m526();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1771710778) {
                var5 = 1072095452 ^ var5;
                Clicker var2 = this;
                var2.onEnable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1767034917) {
                    var5 = 1910638155 ^ var5;
                    return;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1767034917) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (1656187679 ^ var5));

                int var10 = 880795526 ^ var5;
                throw new RuntimeException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1771710778) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (813353792 ^ var5)) {
                int var10000 = 631354798 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 431824256
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1802589996 ^ var5)) {
                    var10000 = 1835557083 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1822970761
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1880717802 ^ var5)) {
                        var10000 = 843956462 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var7 = 778521289 ^ 371277769 ^ 814553096;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1180395584) {
            var7 = 1324263610 ^ var7;
            Clicker var1 = this;
            var1.m526();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 825109906) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 825109906) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1615626425 ^ var7));

                int var13 = 266300582 ^ var7;
                throw new IOException("double");
            }

            var7 = 947253049 ^ var7;
            Clicker var3 = this;
            Object var2 = null;
            var3.setSuffix((String)var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -226405285) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -226405285) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (478702606 ^ var7));

                int var12 = 914670304 ^ var7;
                throw new IOException("double");
            }

            var7 = 123394716 ^ var7;
            Clicker var4 = this;
            var4.onDisable();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -933789509) {
                var7 = 283769630 ^ var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -933789509) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (923466240 ^ var7)) {
                int var10000 = 1636270692 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1180395584
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1275364329 ^ var7)) {
                    var10000 = 1004006916 ^ var7;
                    throw new RuntimeException();
                }
            }
        }
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        int var5 = 1002395193 ^ 351377087 ^ 814553096;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -31538064) {
            var5 ^= 531460830;
            Clicker var2 = this;
            var2.m526();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 58020480) {
                var5 = 1125929003 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -31538064) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1615871358 ^ var5)) {
                int var10000 = 6338690 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 462935002
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1769771709 ^ var5)) {
                    var10000 = 1419892624 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 58020480
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1936643389 ^ var5)) {
                        var10000 = 172471799 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    @Override
    public void onUpdateEvent(UpdateEvent par0) {
        int var31 = 182247210 ^ 476898456 ^ 814553096;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 837361105) {
            label209: {
                label225: {
                    var31 = 1518651351 ^ var31;
                    Clicker var2 = this;
                    Clicker var3 = this;
                    ModeSetting var24 = var3.f740;
                    String var25 = var24.getMode();
                    var2.setSuffix(var25);
                    label196:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -439409813) {
                        var31 = 315440233 ^ var31;
                        Clicker var4 = this;
                        byte var5 = (byte)((var4.isInGame()) ? 1 : 0);
                        if (var5 != (1853151236 ^ var31)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1940308003) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1940308003) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1582908964 ^ var31));

                                int var57 = 1466031562 ^ var31;
                                throw new IllegalAccessException("double");
                            }

                            var31 = 441834504 ^ var31;
                            Clicker var6 = this;
                            byte var7 = (byte)((var6.m522()) ? 1 : 0);
                            if (var7 == (1948320780 ^ var31)) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                        case 16745462:
                                            var31 ^= 533240083;
                                        case 741054157:
                                            Minecraft var8 = mc;
                                            GuiScreen var9 = var8.currentScreen;
                                            byte var10 = (byte)((var9 instanceof GuiContainer) ? 1 : 0);
                                            if (var10 != (1810472223 ^ var31)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1598875899) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1598875899) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                            != (1726912088 ^ var31)
                                                    );

                                                    int var56 = 1533466952 ^ var31;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var31 = 2038409646 ^ var31;
                                                Clicker var11 = this;
                                                BooleanSetting var12 = var11.f748;
                                                byte var13 = (byte)((var12.isEnabled()) ? 1 : 0);
                                                if (var13 != (311833777 ^ var31)) {
                                                    var31 = 1633229155 ^ var31;
                                                    Clicker var14 = this;
                                                    Minecraft var26 = mc;
                                                    GuiScreen var27 = var26.currentScreen;
                                                    GuiContainer var28 = (GuiContainer)var27;
                                                    var14.m518(var28);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1636209005) {
                                                        var31 = 1066165933 ^ var31;
                                                        return;
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1636209005) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                            != (2131552806 ^ var31)
                                                    );

                                                    int var55 = 1991730228 ^ var31;
                                                    throw new RuntimeException("double");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1800297080) {
                                                    var31 ^= 2142753770;
                                                    Clicker var15 = this;
                                                    var15.m526();
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1762605787) {
                                                        var31 = 1246884092 ^ var31;
                                                        return;
                                                    }
                                                }
                                                break label225;
                                            }

                                            var31 = m542(var31, 943492595);
                                            Minecraft var16 = mc;
                                            GuiScreen var17 = var16.currentScreen;
                                            if (var17 != null) {
                                                var31 = m542(var31, 397841878);
                                                break label209;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1633122462) {
                                                var31 = 112122776 ^ var31;
                                                Minecraft var18 = mc;
                                                byte var19 = (byte)((var18.inGameHasFocus) ? 1 : 0);
                                                if (var19 != (1434176372 ^ var31)) {
                                                    var31 = 1635290663 ^ var31;
                                                    Clicker var20 = this;
                                                    var20.m516();
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1608897895) {
                                                        var31 = 2109133564 ^ var31;
                                                        Clicker var21 = this;
                                                        var21.m517();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1303166330) {
                                                            var31 = 577581642 ^ var31;
                                                            return;
                                                        }

                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1303166330
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                                != (1052080053 ^ var31)
                                                        );

                                                        int var52 = 1633131219 ^ var31;
                                                        throw new RuntimeException("double");
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1608897895) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                            != (1781053908 ^ var31)
                                                    );

                                                    int var51 = 919861511 ^ var31;
                                                    throw new IllegalAccessException("double");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1411490910) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1411490910) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (115842878 ^ var31)
                                                    );

                                                    int var50 = 467611133 ^ var31;
                                                    throw new RuntimeException("double");
                                                }

                                                var31 = 286805582 ^ var31;
                                                break label209;
                                            }
                                            break label196;
                                        case 388358527:
                                            break;
                                        case 1675110330:
                                        default:
                                            break label196;
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1593302941) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1593302941) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (715408872 ^ var31));

                                int var45 = 1327607608 ^ var31;
                                throw new IllegalAccessException("double");
                            }

                            var31 = 735152897 ^ var31;
                        } else {
                            var31 = 830756617 ^ var31;
                        }

                        Clicker var23 = this;
                        var23.m526();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -8095638) {
                            var31 = 921315687 ^ var31;
                            return;
                        }
                        break label225;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1221931859) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1249780544 ^ var31)) {
                            int var46 = 1450605765 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1990842909
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (38219521 ^ var31)) {
                                var46 = 1392006710 ^ var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1633122462
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1975479742 ^ var31)) {
                                    var46 = 1920780270 ^ var31;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -439409813
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1702785914 ^ var31)) {
                                        var46 = 70336440 ^ var31;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -8095638) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (495641782 ^ var31)) {
                        int var58 = 387315613 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1800297080
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (66677415 ^ var31)) {
                            var58 = 945284563 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1762605787
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (655920312 ^ var31)) {
                                var58 = 1635506945 ^ var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1645894650
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (2063498971 ^ var31)) {
                                    var58 = 1371031762 ^ var31;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }
            }

            Clicker var22 = this;
            var22.m526();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 589048274) {
                var31 = 893993350 ^ var31;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 998292793) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (765295435 ^ var31)) {
                        int var53 = 675799099 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 589048274
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1656418228 ^ var31)) {
                            var53 = 135150833 ^ var31;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 837361105) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (959295434 ^ var31));

            int var10000 = 1370206930 ^ var31;
            throw new IllegalAccessException("double");
        }
    }

    private void m516() {
        int var45;
        label296: {
            label295: {
                label294: {
                    label293: {
                        label308: {
                            var45 = 461626943 ^ 775072967 ^ 814553096;
                            label258:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 702764928) {
                                var45 = 710280921 ^ var45;
                                Clicker var1 = this;
                                MultipleBoolSetting var5 = var1.f739;
                                String var2 = etsirgwsng(m538(), m532(), var45);
                                byte var6 = (byte)((var5.isEnabled(var2)) ? 1 : 0);
                                if (var6 != (795503657 ^ var45)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 2069061961) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -405773054) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (125623395 ^ var45)) {
                                                int var72 = 127083693 ^ var45;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 2069061961
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (985203429 ^ var45)) {
                                                    var72 = 126275724 ^ var45;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -64760013
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45)
                                                            == (1587732323 ^ var45)) {
                                                        var72 = 1832849772 ^ var45;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    var45 = 64986005 ^ var45;
                                    Clicker var7 = this;
                                    byte var33 = (byte)(750122940 ^ var45);
                                    byte var8 = (byte)((var7.m521(var33)) ? 1 : 0);
                                    label285:
                                    if (var8 != (750122940 ^ var45)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1706016225) {
                                            break label258;
                                        }

                                        var45 = 1184288462 ^ var45;
                                        Clicker var9 = this;
                                        BooleanSetting var10 = var9.f747;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1360645011) {
                                            break label293;
                                        }

                                        var45 = 1667278915 ^ var45;
                                        byte var11 = (byte)((var10.isEnabled()) ? 1 : 0);
                                        if (var11 == (155423025 ^ var45)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1243384200) {
                                                break label296;
                                            }

                                            var45 ^= 1694304777;
                                            Minecraft var12 = mc;
                                            EntityPlayerSP var13 = var12.thePlayer;
                                            byte var14 = (byte)((var13.isUsingItem()) ? 1 : 0);
                                            if (var14 != (1841208120 ^ var45)) {
                                                var45 = 1160640880 ^ var45;
                                                break label285;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1844763075) {
                                                break label296;
                                            }

                                            var45 ^= 685938511;
                                        } else {
                                            label281:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                                    case 32694285:
                                                        var45 ^= 1277140294;
                                                    case 870682844:
                                                        break label281;
                                                    case 1655093815:
                                                        break;
                                                    case 1861476539:
                                                    default:
                                                        break label294;
                                                }
                                            }
                                        }

                                        Clicker var15 = this;
                                        BooleanSetting var16 = var15.f743;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 719348666) {
                                            break label294;
                                        }

                                        var45 ^= 1594526109;
                                        byte var17 = (byte)((var16.isEnabled()) ? 1 : 0);
                                        if (var17 != (441877994 ^ var45)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -759943344) {
                                                break label294;
                                            }

                                            var45 = 409160713 ^ var45;
                                            Clicker var18 = this;
                                            byte var19 = (byte)((var18.m523()) ? 1 : 0);
                                            if (var19 == (37079523 ^ var45)) {
                                                var45 = m542(var45, 715565995);
                                                break label285;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 296636184) {
                                                break label308;
                                            }

                                            var45 ^= 2085066351;
                                        } else {
                                            var45 = m542(var45, 1680136806);
                                        }

                                        Clicker var20 = this;
                                        BooleanSetting var21 = var20.f746;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -208470941) {
                                            break label308;
                                        }

                                        var45 = 342213773 ^ var45;
                                        byte var22 = (byte)((var21.isEnabled()) ? 1 : 0);
                                        if (var22 != (1779931905 ^ var45)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1354553355) {
                                                break label293;
                                            }

                                            var45 = 1197930787 ^ var45;
                                            Clicker var23 = this;
                                            byte var24 = (byte)((var23.m525()) ? 1 : 0);
                                            if (var24 != (762405410 ^ var45)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1804275985) {
                                                    break label295;
                                                }

                                                var45 = 98697322 ^ var45;
                                                break label285;
                                            }

                                            var45 = m542(var45, 917592835);
                                        } else {
                                            var45 = 1909957152 ^ var45;
                                        }

                                        Clicker var25 = this;
                                        Clicker var34 = this;
                                        Clicker.ClickPatternScheduler var35 = var34.f750;
                                        int var26 = var25.m520(var35);
                                        int var3 = var26;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -570308344) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -570308344) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1954139373 ^ var45));

                                            int var58 = 968351407 ^ var45;
                                            throw new RuntimeException("double");
                                        }

                                        var45 = 1967772807 ^ var45;
                                        byte var27 = (byte)(1854533030 ^ var45);
                                        int var4 = var27;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1951362355) {
                                            var45 = 1744329485 ^ var45;

                                            while (true) {
                                                int var28 = var4;
                                                int var36 = var3;
                                                if (var28 >= var36) {
                                                    var45 = m542(var45, 346718543);
                                                    return;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1267578200) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1267578200) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var45)
                                                            != (1552338264 ^ var45)
                                                    );

                                                    int var57 = 1097462930 ^ var45;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var45 = 248504927 ^ var45;
                                                Minecraft var29 = mc;
                                                byte var37 = (byte)(129914100 ^ var45);
                                                var29.leftClickCounter = var37;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1039312800) {
                                                    break label294;
                                                }

                                                var45 = 876314781 ^ var45;
                                                Minecraft var30 = mc;
                                                var30.clickMouse();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1674665143) {
                                                    break label293;
                                                }

                                                var45 = 58157475 ^ var45;
                                                var4 += 821214667 ^ var45;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -2020217263) {
                                                    break label295;
                                                }

                                                var45 = m542(var45, 863745031);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 55605945) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var41) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                                                        case -405773054:
                                                            var45 = 416821473 ^ var45;
                                                            break;
                                                        case 474500712:
                                                            var45 = 1202402700 ^ var45;
                                                            break;
                                                        default:
                                                            throw new IOException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 554820106) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 554820106
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var45)
                                                                != (1382410534 ^ var45)
                                                        );

                                                        int var54 = 1422676234 ^ var45;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var45 = m542(var45, 1297320682);
                                                }
                                            }
                                        }
                                        break label308;
                                    } else {
                                        var45 = m542(var45, 69637620);
                                    }
                                } else {
                                    var45 = m542(var45, 133762657);
                                }

                                Clicker var31 = this;
                                Clicker.ClickPatternScheduler var32 = var31.f750;
                                var32.reset();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1151013441) {
                                    var45 = 1461131438 ^ var45;
                                    return;
                                }
                                break label308;
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 702764928) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (599269328 ^ var45)) {
                                    int var70 = 805477703 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1706016225
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (990817071 ^ var45)) {
                                        var70 = 1876579434 ^ var45;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1951362355) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1200899415 ^ var45)) {
                                int var59 = 1613275275 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 296636184
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1014025370 ^ var45)) {
                                    var59 = 1062264018 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1151013441
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1539515549 ^ var45)) {
                                        var59 = 863984788 ^ var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -208470941
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1636234667 ^ var45)) {
                                            var59 = 581539320 ^ var45;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -287719648
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (267106191 ^ var45)) {
                                                var59 = 1021952094 ^ var45;
                                                throw new IllegalAccessException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1354553355) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (625592579 ^ var45)) {
                            int var67 = 1062709129 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1360645011
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (101895966 ^ var45)) {
                                var67 = 1088296539 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1674665143
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (979827205 ^ var45)) {
                                    var67 = 1822273513 ^ var45;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 719348666) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (65940521 ^ var45)) {
                        int var64 = 1816023002 ^ var45;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -759943344
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1898474469 ^ var45)) {
                            var64 = 1402371421 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1039312800
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1484790273 ^ var45)) {
                                var64 = 259403397 ^ var45;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1804275985) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (603093868 ^ var45)) {
                    int var55 = 787041571 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -2020217263
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (841184976 ^ var45)) {
                        var55 = 339553752 ^ var45;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1844763075) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1436628265 ^ var45)) {
                int var10000 = 799711885 ^ var45;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1243384200
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (145565903 ^ var45)) {
                    var10000 = 1682922398 ^ var45;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    private void m517() {
        int var35 = 1522304292 ^ 1263304665 ^ 814553096;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 200218537) {
            label245: {
                label244: {
                    label243: {
                        label261: {
                            var35 = 1363941428 ^ var35;
                            Clicker var1 = this;
                            MultipleBoolSetting var5 = var1.f739;
                            String var2 = etsirgwsng(m539(), m532(), var35);
                            byte var6 = (byte)((var5.isEnabled(var2)) ? 1 : 0);
                            if (var6 != (1882323649 ^ var35)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -2121279989) {
                                    break label261;
                                }

                                var35 ^= 2012639562;
                                Clicker var7 = this;
                                byte var28 = (byte)(130517898 ^ var35);
                                byte var8 = (byte)((var7.m521(var28)) ? 1 : 0);
                                label237:
                                if (var8 != (130517899 ^ var35)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1044143192) {
                                        break label261;
                                    }

                                    var35 = 560472001 ^ var35;
                                    Clicker var9 = this;
                                    BooleanSetting var10 = var9.f747;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 897360465) {
                                        break label243;
                                    }

                                    var35 ^= 87435221;
                                    byte var11 = (byte)((var10.isEnabled()) ? 1 : 0);
                                    if (var11 == (597275551 ^ var35)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 483237113) {
                                            break label243;
                                        }

                                        var35 = 1731556690 ^ var35;
                                        Minecraft var12 = mc;
                                        EntityPlayerSP var13 = var12.thePlayer;
                                        byte var14 = (byte)((var13.isUsingItem()) ? 1 : 0);
                                        if (var14 != (1152173773 ^ var35)) {
                                            var35 = m542(var35, 755377174);
                                            break label237;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 627455594) {
                                            break label245;
                                        }

                                        var35 ^= 873812825;
                                    } else {
                                        var35 = m542(var35, 1394615819);
                                    }

                                    Clicker var15 = this;
                                    BooleanSetting var16 = var15.f744;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -2050184029) {
                                        break label261;
                                    }

                                    var35 = 1157551290 ^ var35;
                                    byte var17 = (byte)((var16.isEnabled()) ? 1 : 0);
                                    if (var17 != (877084974 ^ var35)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1573254799) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1573254799) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (265762432 ^ var35));

                                            int var46 = 1996215742 ^ var35;
                                            throw new IllegalAccessException("double");
                                        }

                                        var35 = 1367922722 ^ var35;
                                        Clicker var18 = this;
                                        byte var19 = (byte)((var18.m524()) ? 1 : 0);
                                        if (var19 == (1708103948 ^ var35)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 779929699) {
                                                break label261;
                                            }

                                            var35 ^= 207977431;
                                            break label237;
                                        }

                                        label198:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var35)) {
                                                case 88235336:
                                                    var35 ^= 1029100246;
                                                case 254620143:
                                                    break label198;
                                                case 635257934:
                                                    break;
                                                case 725050436:
                                                default:
                                                    break label245;
                                            }
                                        }
                                    } else {
                                        var35 = m542(var35, 1826491124);
                                    }

                                    Clicker var20 = this;
                                    Clicker var29 = this;
                                    Clicker.ClickPatternScheduler var30 = var29.f751;
                                    int var21 = var20.m520(var30);
                                    int var3 = var21;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -993370414) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -993370414) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1147669116 ^ var35));

                                        int var51 = 1304245887 ^ var35;
                                        throw new IllegalAccessException("double");
                                    }

                                    var35 = 1432410472 ^ var35;
                                    byte var22 = (byte)(234459826 ^ var35);
                                    int var4 = var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1875678608) {
                                        break label244;
                                    }

                                    var35 = 1480919972 ^ var35;

                                    while (true) {
                                        int var23 = var4;
                                        int var31 = var3;
                                        if (var23 >= var31) {
                                            var35 = 293047247 ^ var35;
                                            return;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1377515342) {
                                            break label243;
                                        }

                                        var35 = 797725276 ^ var35;
                                        Minecraft var24 = mc;
                                        byte var32 = (byte)(2050018122 ^ var35);
                                        var24.rightClickDelayTimer = var32;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -779724205) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -779724205) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1391580832 ^ var35));

                                            int var47 = 1441270079 ^ var35;
                                            throw new IOException("double");
                                        }

                                        var35 = 1111027455 ^ var35;
                                        Minecraft var25 = mc;
                                        var25.rightClickMouse();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1069470295) {
                                            break label244;
                                        }

                                        var35 = 1775953125 ^ var35;
                                        var4 += 1372766545 ^ var35;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1902769534) {
                                            break label261;
                                        }

                                        var35 = m542(var35, 140609659);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var35) != 231408752) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var36) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var35)) {
                                                case -845526694:
                                                    var35 = 1647751221 ^ var35;
                                                    break;
                                                case 715833897:
                                                    var35 = m542(var35, 516989275);
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -600848143) {
                                                break label244;
                                            }

                                            var35 = m542(var35, 1849253896);
                                        }
                                    }
                                } else {
                                    var35 = m542(var35, 1852664144);
                                }
                            } else {
                                var35 = m542(var35, 429594650);
                            }

                            Clicker var26 = this;
                            Clicker.ClickPatternScheduler var27 = var26.f751;
                            var27.reset();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1297553115) {
                                var35 = 1882976899 ^ var35;
                                return;
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1902769534) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1358797076 ^ var35)) {
                                int var55 = 409136671 ^ var35;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1044143192
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1247576593 ^ var35)) {
                                    var55 = 1698373008 ^ var35;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -2121279989
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1205741196 ^ var35)) {
                                        var55 = 1600548535 ^ var35;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 779929699
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (756067612 ^ var35)) {
                                            var55 = 1753969868 ^ var35;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -2050184029
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (388566739 ^ var35)) {
                                                var55 = 1905115253 ^ var35;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -845526694
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (467469463 ^ var35)) {
                                                    var55 = 1779276421 ^ var35;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1297553115
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35)
                                                            == (693057429 ^ var35)) {
                                                        var55 = 744414543 ^ var35;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 643339978
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35)
                                                                == (92350133 ^ var35)) {
                                                            var55 = 974405809 ^ var35;
                                                            throw new RuntimeException();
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
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 483237113) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (840468262 ^ var35)) {
                            int var52 = 1359742917 ^ var35;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1377515342
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (507214030 ^ var35)) {
                                var52 = 612415690 ^ var35;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 897360465
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (390782859 ^ var35)) {
                                    var52 = 359276789 ^ var35;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -600848143) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (252655603 ^ var35)) {
                        int var48 = 377694960 ^ var35;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1875678608
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (505170666 ^ var35)) {
                            var48 = 1761186306 ^ var35;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1069470295
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1441318142 ^ var35)) {
                                var48 = 779072953 ^ var35;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 627455594) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (58889537 ^ var35));

            int var45 = 16632159 ^ var35;
            throw new RuntimeException("double");
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 200218537) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1393677810 ^ var35));

            int var10000 = 1245505072 ^ var35;
            throw new IllegalAccessException("double");
        }
    }

    private void m518(GuiContainer par0) {
        int var21 = 1783115337 ^ 323383946 ^ 814553096;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1276782170) {
            var21 = 245039686 ^ var21;
            GuiContainer var2 = par0;
            Slot var9 = var2.getHoveredSlot();
            Slot var8 = var9;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 952251498) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 952251498) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (58146052 ^ var21));

                int var28 = 739781073 ^ var21;
                throw new RuntimeException("double");
            }

            var21 = 2027518536 ^ var21;
            Clicker var10 = this;
            Clicker var3 = this;
            Clicker.ClickPatternScheduler var12 = var3.f750;
            String var4 = etsirgwsng(m541(), m532(), var21);
            byte var5 = (byte)(1069628613 ^ var21);
            Slot var6 = var8;
            GuiContainer var7 = par0;
            var10.m519(var12, var4, var5, var6, var7);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -32905687) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -32905687) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (1904728255 ^ var21));

                int var27 = 589983355 ^ var21;
                throw new RuntimeException("double");
            }

            var21 = 614018656 ^ var21;
            Clicker var11 = this;
            Clicker var13 = this;
            Clicker.ClickPatternScheduler var14 = var13.f751;
            String var15 = etsirgwsng(m540(), m532(), var21);
            byte var16 = (byte)(458756772 ^ var21);
            Slot var17 = var8;
            GuiContainer var18 = par0;
            var11.m519(var14, var15, var16, var17, var18);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -624913112) {
                var21 = 726811297 ^ var21;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -2142076895) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (917888920 ^ var21)) {
                int var10000 = 87879448 ^ var21;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1276782170
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (931217318 ^ var21)) {
                    var10000 = 4112687 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -624913112
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1470093292 ^ var21)) {
                        var10000 = 1339210004 ^ var21;
                        throw new IOException();
                    }
                }
            }
        }
    }

    private void m519(Clicker.ClickPatternScheduler par0, String par1, int par2, Slot par3, GuiContainer par4) {
        int var42;
        label333: {
            label332: {
                label363: {
                    label330: {
                        label329: {
                            label346: {
                                var42 = 1135336943 ^ 944254306 ^ 814553096;
                                label303:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1534542890) {
                                    var42 = 1515991467 ^ var42;
                                    Clicker var6 = this;
                                    MultipleBoolSetting var15 = var6.f739;
                                    String var7 = par1;
                                    byte var16 = (byte)((var15.isEnabled(var7)) ? 1 : 0);
                                    if (var16 != (288545070 ^ var42)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1986606736) {
                                            break label329;
                                        }

                                        var42 ^= 1983226110;
                                        Clicker var17 = this;
                                        int var32 = par2;
                                        byte var18 = (byte)((var17.m521(var32)) ? 1 : 0);
                                        if (var18 != (1728543184 ^ var42)) {
                                            label320:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                    case 127802116:
                                                        var42 ^= 1380508204;
                                                        break label320;
                                                    case 388018964:
                                                        break;
                                                    case 988598514:
                                                        break label320;
                                                    case 1377116249:
                                                    default:
                                                        break label330;
                                                }
                                            }

                                            Clicker var20 = this;
                                            Clicker.ClickPatternScheduler var33 = par0;
                                            int var21 = var20.m520(var33);
                                            int var12 = var21;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1434656799) {
                                                break label363;
                                            }

                                            var42 ^= 204530033;
                                            Slot var22 = par3;
                                            if (var22 == null) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                        case 25496947:
                                                        default:
                                                            break label363;
                                                        case 258393102:
                                                            var42 = 411220553 ^ var42;
                                                            return;
                                                        case 432564020:
                                                            return;
                                                        case 688141327:
                                                    }
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -872688535) {
                                                break label346;
                                            }

                                            var42 ^= 1608339645;
                                            Slot var23 = par3;
                                            int var24 = var23.slotNumber;
                                            if (var24 < (1721903664 ^ var42)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 890327427) {
                                                    var42 = 1197468404 ^ var42;
                                                    return;
                                                }
                                                break label346;
                                            }

                                            var42 = m542(var42, 851822158);
                                            byte var25 = (byte)((GuiScreen.isShiftKeyDown()) ? 1 : 0);
                                            byte var31;
                                            if (var25 != (1416096894 ^ var42)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1556126734) {
                                                    break label332;
                                                }

                                                var42 ^= 1545036627;
                                                var31 = (byte)(141594412 ^ var42);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1132755304) {
                                                    break label303;
                                                }

                                                var42 = m542(var42, 1401912100);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 37729070) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var44) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                                        case -536895414:
                                                            var42 = 1622568148 ^ var42;
                                                            break;
                                                        case 2012253411:
                                                            var42 = m542(var42, 1438091585);
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -632502551) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -632502551
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                != (975275824 ^ var42)
                                                        );

                                                        int var10000 = 1020364511 ^ var42;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    var42 = m542(var42, 2005986732);
                                                }
                                            } else {
                                                label310:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                        case 59313747:
                                                            var42 ^= 73505825;
                                                        case 523867918:
                                                            break label310;
                                                        case 646021647:
                                                        default:
                                                            break label303;
                                                        case 1842441792:
                                                    }
                                                }

                                                var31 = (byte)(1342599263 ^ var42);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -2144107782) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -2144107782) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                            != (1070884292 ^ var42)
                                                    );

                                                    int var67 = 1184562153 ^ var42;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var42 ^= 484377902;
                                            }

                                            byte var13 = var31;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1724623754) {
                                                break label332;
                                            }

                                            var42 ^= 448100993;
                                            byte var26 = (byte)(1449922544 ^ var42);
                                            int var14 = var26;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1285521534) {
                                                break label332;
                                            }

                                            var42 ^= 1405205486;

                                            while (true) {
                                                int var27 = var14;
                                                int var34 = var12;
                                                if (var27 >= var34) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                            case 89316721:
                                                                var42 = 1717362098 ^ var42;
                                                                return;
                                                            case 153708916:
                                                            default:
                                                                break label333;
                                                            case 1200898343:
                                                                return;
                                                            case 1383436437:
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 762159344) {
                                                    break label303;
                                                }

                                                var42 = 403857144 ^ var42;
                                                Minecraft var28 = mc;
                                                PlayerControllerMP var29 = var28.playerController;
                                                GuiContainer var35 = par4;
                                                Container var36 = var35.inventorySlots;
                                                int var37 = var36.windowId;
                                                Slot var8 = par3;
                                                int var38 = var8.slotNumber;
                                                int var9 = par2;
                                                byte var10 = var13;
                                                Minecraft var11 = mc;
                                                EntityPlayerSP var39 = var11.thePlayer;
                                                ItemStack var30 = var29.windowClick(var37, var38, var9, var10, var39);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -302033104) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -302033104) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (882275772 ^ var42)
                                                    );

                                                    int var55 = 907314079 ^ var42;
                                                    throw new IOException("double");
                                                }

                                                var42 = 152258440 ^ var42;
                                                var14 += 346860911 ^ var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1520080016) {
                                                    break label333;
                                                }

                                                label242:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                        case 135169193:
                                                            var42 ^= 1541314000;
                                                        case 222475680:
                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)
                                                                    != 166527618) {
                                                                    throw null;
                                                                }

                                                                throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var43) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                                                    case -1827225701:
                                                                        var42 = 208202821 ^ var42;
                                                                        break label242;
                                                                    case 2073150962:
                                                                        var42 = 829948680 ^ var42;
                                                                        break label242;
                                                                    default:
                                                                        throw new IOException("Error in hash");
                                                                }
                                                            }
                                                        case 1486144234:
                                                        default:
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                        != 1510824240
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                    != (337839729 ^ var42)
                                                            );

                                                            int var53 = 1675355514 ^ var42;
                                                            throw new IOException("double");
                                                        case 1774487344:
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -263070285) {
                                                    break label330;
                                                }

                                                var42 = 2074578856 ^ var42;
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 943443587) {
                                            break label329;
                                        }

                                        var42 ^= 737190463;
                                    } else {
                                        var42 = m542(var42, 1573192385);
                                    }

                                    Clicker.ClickPatternScheduler var19 = par0;
                                    var19.reset();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1740562298) {
                                        var42 = 1203138761 ^ var42;
                                        return;
                                    }
                                    break label346;
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1534542890) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (804619862 ^ var42)) {
                                        int var56 = 1738171548 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 267257377
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (970810006 ^ var42)) {
                                            var56 = 1120692505 ^ var42;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 762159344
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (923714611 ^ var42)) {
                                                var56 = 983168331 ^ var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1132755304
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (967052394 ^ var42)) {
                                                    var56 = 940552306 ^ var42;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -872688535) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (290869816 ^ var42)) {
                                    int var72 = 1064281365 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1827225701
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (56061833 ^ var42)) {
                                        var72 = 951453196 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 890327427
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1056488323 ^ var42)) {
                                            var72 = 115711185 ^ var42;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1740562298
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2146505268 ^ var42)) {
                                                var72 = 106335453 ^ var42;
                                                throw new IllegalAccessException();
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1986606736) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1908657993 ^ var42)) {
                                int var70 = 685919505 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 943443587
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1397690733 ^ var42)) {
                                    var70 = 1280458627 ^ var42;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -263070285) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (323286152 ^ var42));

                    int var54 = 1412027606 ^ var42;
                    throw new RuntimeException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 2012253411) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2085273950 ^ var42)) {
                        int var68 = 664373560 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1434656799
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2139240772 ^ var42)) {
                            var68 = 969026012 ^ var42;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 529223011) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (560280048 ^ var42)) {
                    int var62 = 2061948004 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1556126734
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1936363968 ^ var42)) {
                        var62 = 824104482 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1724623754
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1651691570 ^ var42)) {
                            var62 = 628624383 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 2073150962
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (397106485 ^ var42)) {
                                var62 = 832667375 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1285521534
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (514421061 ^ var42)) {
                                    var62 = 1791559577 ^ var42;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -536895414) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1173173246 ^ var42)) {
                int var60 = 2139365029 ^ var42;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1520080016
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1848983948 ^ var42)) {
                    var60 = 1197204230 ^ var42;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    private int m520(Clicker.ClickPatternScheduler par0) {
        int var20 = 546828694 ^ 1848015861 ^ 814553096;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -236678309) {
            var20 = 1534806489 ^ var20;
            Clicker.ClickPatternScheduler var2 = par0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 708763025) {
                var20 = 200433859 ^ var20;
                long var3 = System.nanoTime();
                Clicker var5 = this;
                ModeSetting var9 = var5.f740;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1974328201) {
                    var20 ^= 1595999507;
                    String var10 = var9.getMode();
                    Clicker var6 = this;
                    NumberSetting var11 = var6.f741;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1935281389) {
                        var20 ^= 2123607921;
                        Double var12 = var11.getValue();
                        double var13 = var12;
                        Clicker var7 = this;
                        NumberSetting var15 = var7.f742;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2016970904) {
                            var20 ^= 540541955;
                            Double var16 = var15.getValue();
                            double var17 = var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2046339201) {
                                var20 = 1093787194 ^ var20;
                                return var2.poll(var3, var10, var13, var17);
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1935281389) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1784639797 ^ var20)) {
                        int var26 = 685178319 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2016970904
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (490463440 ^ var20)) {
                            var26 = 362619621 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1974328201
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (863920796 ^ var20)) {
                                var26 = 625730900 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2046339201
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (405425573 ^ var20)) {
                                    var26 = 29723484 ^ var20;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 708763025) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (515929411 ^ var20));

                int var25 = 1945144021 ^ var20;
                throw new RuntimeException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1886804307) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1456752521 ^ var20)) {
                    int var10000 = 1266290229 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -236678309
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (953197945 ^ var20)) {
                        var10000 = 881465027 ^ var20;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private boolean m521(int par0) {
        int var10;
        label134: {
            label149: {
                var10 = 255455947 ^ 318219368 ^ 814553096;
                label122:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1780118873) {
                    var10 ^= 744428216;
                    Clicker var2 = this;
                    BooleanSetting var3 = var2.f745;
                    byte var4 = (byte)((var3.isEnabled()) ? 1 : 0);
                    if (var4 != (18635795 ^ var10)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 149086360) {
                            break label134;
                        }

                        var10 ^= 4952034;
                        int var5 = par0;
                        byte var6 = (byte)((Mouse.isButtonDown(var5)) ? 1 : 0);
                        if (var6 == (22533105 ^ var10)) {
                            var10 = m542(var10, 2044302269);
                            byte var7 = (byte)(2022588492 ^ var10);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -999161245) {
                                var10 = 912554248 ^ var10;
                                return (var7 != 0);
                            }
                            break label149;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 180264840) {
                            break label149;
                        }

                        var10 ^= 1064256276;
                    } else {
                        label129:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                                case 17471309:
                                    var10 ^= 1059376374;
                                    break label129;
                                case 342491746:
                                default:
                                    break label122;
                                case 1157067330:
                                    break;
                                case 1493081005:
                                    break label129;
                            }
                        }
                    }

                    byte var22 = (byte)(1043894500 ^ var10);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -238778583) {
                        label112:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                                case 143500931:
                                    var10 ^= 1694826107;
                                case 1412967539:
                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var10) != 12930414) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var11) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var10)) {
                                            case -1801954496:
                                                var10 ^= 369086678;
                                                break;
                                            case -639404814:
                                                var10 ^= 1548793120;
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 996597232) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                                                case 116787566:
                                                    var10 = 1233576698 ^ var10;
                                                    return (var22 != 0);
                                                case 798894357:
                                                    return (var22 != 0);
                                                case 1383924810:
                                                    break;
                                                case 1658547263:
                                                default:
                                                    break label134;
                                            }
                                        }
                                    }
                                    break label112;
                                case 962367998:
                                    break;
                                case 1356068924:
                                default:
                                    break label112;
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 996597232) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1946191515 ^ var10));

                        int var20 = 286017028 ^ var10;
                        throw new IOException("double");
                    }
                    break label149;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1780118873) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (324614329 ^ var10));

                int var10000 = 943042135 ^ var10;
                throw new IllegalAccessException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -999161245) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (92748866 ^ var10)) {
                    int var14 = 1970184154 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -639404814
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1486939928 ^ var10)) {
                        var14 = 154017523 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 180264840
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (166529769 ^ var10)) {
                            var14 = 1514429343 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2001848866
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1692898894 ^ var10)) {
                                var14 = 325156817 ^ var10;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -238778583
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1840401045 ^ var10)) {
                                    var14 = 1960028418 ^ var10;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1801954496
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (184032106 ^ var10)) {
                                        var14 = 1417156950 ^ var10;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 149086360) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (365482536 ^ var10));

        int var21 = 1903392454 ^ var10;
        throw new IOException("double");
    }

    private boolean m522() {
        int var11 = 368729236 ^ 1348852196 ^ 814553096;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1466635325) {
            label132: {
                label131: {
                    var11 = 1759909524 ^ var11;
                    Clicker var1 = this;
                    BooleanSetting var3 = var1.f749;
                    byte var4 = (byte)((var3.isEnabled()) ? 1 : 0);
                    if (var4 != (502565868 ^ var11)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -274440352) {
                            break label132;
                        }

                        var11 = 633454807 ^ var11;
                        Client var5 = Client.INSTANCE;
                        Class<KillAura> var2 = KillAura.class;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1045800487) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1045800487) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1536937985 ^ var11));

                            int var23 = 1983039365 ^ var11;
                            throw new RuntimeException("double");
                        }

                        var11 = 1863466909 ^ var11;
                        byte var6 = (byte)((var5.isEnabled(var2)) ? 1 : 0);
                        if (var6 != (1462203558 ^ var11)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1187273422) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1187273422) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1034492262 ^ var11));

                                int var22 = 229812734 ^ var11;
                                throw new IllegalAccessException("double");
                            }

                            var11 = 1603965049 ^ var11;
                            EntityLivingBase var7 = KillAura.target;
                            if (var7 != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1173300984) {
                                    var11 = 1639682483 ^ var11;
                                    byte var8 = (byte)(1762030957 ^ var11);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1211345763) {
                                        var11 = 878321840 ^ var11;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var11) != 81967878) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var12) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var11)) {
                                                case -354242846:
                                                    var11 = m542(var11, 1995077470);
                                                    break;
                                                case 1607738793:
                                                    var11 = 5023287 ^ var11;
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1571886097) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1571886097) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1579142220 ^ var11)
                                                );

                                                int var21 = 1109005889 ^ var11;
                                                throw new IllegalAccessException("double");
                                            }

                                            var11 = 1278428568 ^ var11;
                                            return (var8 != 0);
                                        }
                                    }
                                    break label132;
                                }
                                break label131;
                            }

                            var11 = m542(var11, 403862957);
                        } else {
                            var11 = m542(var11, 1200154068);
                        }
                    } else {
                        var11 = m542(var11, 224074398);
                    }

                    byte var30 = (byte)(279941490 ^ var11);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -2055435376) {
                        var11 = 1999304296 ^ var11;
                        return (var30 != 0);
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1173300984) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (262011562 ^ var11)) {
                        int var27 = 1352824360 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -2055435376
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (640622790 ^ var11)) {
                            var27 = 1103066328 ^ var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -354242846
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (2101044814 ^ var11)) {
                                var27 = 1641821253 ^ var11;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1211345763) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (47197737 ^ var11)) {
                    int var24 = 830311617 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -274440352
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (175991868 ^ var11)) {
                        var24 = 534041706 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1009465555
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1662618346 ^ var11)) {
                            var24 = 1246890847 ^ var11;
                            throw new IOException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1466635325) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (71786970 ^ var11));

            int var10000 = 1358525199 ^ var11;
            throw new IllegalAccessException("double");
        }
    }

    private boolean m523() {
        int var12 = 1414808125 ^ 507100967 ^ 814553096;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -687396717) {
            var12 = 756251734 ^ var12;
            Minecraft var1 = mc;
            EntityPlayerSP var3 = var1.thePlayer;
            ItemStack var4 = var3.getHeldItem();
            ItemStack var2 = var4;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1080243678) {
                label127: {
                    label126: {
                        label125: {
                            var12 = 1060583972 ^ var12;
                            ItemStack var5 = var2;
                            if (var5 != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1176836867) {
                                    break label126;
                                }

                                var12 ^= 1284348908;
                                ItemStack var6 = var2;
                                Item var7 = var6.getItem();
                                byte var8 = (byte)((var7 instanceof ItemSword) ? 1 : 0);
                                if (var8 != (608778380 ^ var12)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 575259745) {
                                        break label127;
                                    }

                                    var12 ^= 1161740113;
                                    byte var9 = (byte)(1635223516 ^ var12);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 196886251) {
                                        break label126;
                                    }

                                    label107:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                                            case 75047614:
                                                break;
                                            case 215479883:
                                                var12 ^= 1258855032;
                                                break label107;
                                            case 1837922799:
                                            default:
                                                break label127;
                                            case 2123192724:
                                                break label107;
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 39215888) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var13) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                                            case -547929726:
                                                var12 = m542(var12, 1142063641);
                                                break;
                                            case 1408822569:
                                                var12 ^= 898070412;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -3976888) {
                                        var12 = 2062985352 ^ var12;
                                        return (var9 != 0);
                                    }
                                    break label125;
                                }

                                label122:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                                        case 105773510:
                                            var12 ^= 1225694923;
                                            break label122;
                                        case 939074202:
                                        default:
                                            break label126;
                                        case 1056339101:
                                            break;
                                        case 1812109541:
                                            break label122;
                                    }
                                }
                            } else {
                                var12 ^= 92472615;
                            }

                            byte var26 = (byte)(1833412167 ^ var12);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1782395451) {
                                var12 = 139027686 ^ var12;
                                return (var26 != 0);
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1408822569) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1551123249 ^ var12)) {
                                int var23 = 1938554854 ^ var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1782395451
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1954274776 ^ var12)) {
                                    var23 = 988690905 ^ var12;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -3976888
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1299641082 ^ var12)) {
                                        var23 = 1406029385 ^ var12;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 196886251) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (942568583 ^ var12)) {
                            int var20 = 1673447721 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -547929726
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1804798260 ^ var12)) {
                                var20 = 1370360692 ^ var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1176836867
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1889777259 ^ var12)) {
                                    var20 = 1890676345 ^ var12;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 575259745) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (480931015 ^ var12));

                int var19 = 16389578 ^ var12;
                throw new RuntimeException("double");
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1080243678) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (28138382 ^ var12));

                int var18 = 304816326 ^ var12;
                throw new IOException("double");
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -687396717) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (634920653 ^ var12));

            int var10000 = 934328262 ^ var12;
            throw new RuntimeException("double");
        }
    }

    private boolean m524() {
        int var15;
        label137: {
            var15 = 290360464 ^ 2095494692 ^ 814553096;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -383183390) {
                var15 = 446678159 ^ var15;
                Minecraft var1 = mc;
                EntityPlayerSP var3 = var1.thePlayer;
                ItemStack var4 = var3.getHeldItem();
                ItemStack var2 = var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1037513114) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1037513114) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1016074293 ^ var15)) {
                            int var28 = 251335514 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1421553416
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (255556967 ^ var15)) {
                                var28 = 1526365262 ^ var15;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                var15 = 1225476203 ^ var15;
                ItemStack var5 = var2;
                if (var5 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1972204224) {
                        break label137;
                    }

                    var15 = 908049402 ^ var15;
                    ItemStack var6 = var2;
                    Item var7 = var6.getItem();
                    byte var8 = (byte)((var7 instanceof ItemBlock) ? 1 : 0);
                    if (var8 != (950932898 ^ var15)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -982471407) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -982471407) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1726890823 ^ var15));

                            int var22 = 825873693 ^ var15;
                            throw new IllegalAccessException("double");
                        }

                        var15 = 1180480180 ^ var15;
                        byte var9 = (byte)(2129831703 ^ var15);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -141215565) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -141215565) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1659140510 ^ var15));

                            int var21 = 697102286 ^ var15;
                            throw new IllegalAccessException("double");
                        }

                        var15 = m542(var15, 1805270281);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var15) != 159039476) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var13) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var15)) {
                                case -1504295367:
                                    var15 = m542(var15, 1523810441);
                                    break;
                                case -1421553416:
                                    var15 = 2071056977 ^ var15;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1892303475) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1892303475) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1068952237 ^ var15));

                                int var10000 = 1043984271 ^ var15;
                                throw new IOException("double");
                            }
                        }

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                                case 89166350:
                                    var15 = 205221614 ^ var15;
                                    return (var9 != 0);
                                case 607661760:
                                default:
                                    break label137;
                                case 622630218:
                                    return (var9 != 0);
                                case 1991747107:
                            }
                        }
                    }

                    var15 = m542(var15, 1075094400);
                } else {
                    var15 = 1980438650 ^ var15;
                }

                byte var30 = (byte)(2025502242 ^ var15);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -975851245) {
                    var15 = 446206082 ^ var15;
                    return (var30 != 0);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 286340355) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (400565012 ^ var15)) {
                    int var25 = 299038605 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -383183390
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1492385855 ^ var15)) {
                        var25 = 966725202 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -975851245
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (315522789 ^ var15)) {
                            var25 = 433944602 ^ var15;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1504295367) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (403996912 ^ var15)) {
                int var23 = 362674730 ^ var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1972204224
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1446278429 ^ var15)) {
                    var23 = 790114510 ^ var15;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    private boolean m525() {
        int var23;
        label203: {
            label178: {
                label177: {
                    var23 = 153576181 ^ 1894485384 ^ 814553096;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1242545066) {
                        var23 ^= 263510614;
                        Minecraft var1 = mc;
                        MovingObjectPosition var4 = var1.objectMouseOver;
                        if (var4 == null) {
                            var23 = m542(var23, 192583252);
                            return (((byte)(1301265271 ^ var23)) != 0);
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 933849370) {
                            var23 = 2038072940 ^ var23;
                            Minecraft var5 = mc;
                            MovingObjectPosition var6 = var5.objectMouseOver;
                            MovingObjectPosition.MovingObjectType var7 = var6.typeOfHit;
                            MovingObjectPosition.MovingObjectType var2 = MovingObjectPosition.MovingObjectType.BLOCK;
                            if (var7 != var2) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -58893703) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -58893703) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (1886462466 ^ var23));

                                    int var42 = 888034241 ^ var23;
                                    throw new RuntimeException("double");
                                }

                                var23 = 1912606776 ^ var23;
                                return (((byte)(1301265271 ^ var23)) != 0);
                            }

                            var23 = 53352203 ^ var23;
                            Minecraft var8 = mc;
                            MovingObjectPosition var9 = var8.objectMouseOver;
                            BlockPos var10 = var9.getBlockPos();
                            BlockPos var3 = var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -452074975) {
                                break label177;
                            }

                            var23 = 192524803 ^ var23;
                            BlockPos var11 = var3;
                            if (var11 == null) {
                                var23 = 1505421697 ^ var23;
                                break label178;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1094684103) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1094684103) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (1503845783 ^ var23));

                                int var37 = 226102165 ^ var23;
                                throw new IllegalAccessException("double");
                            }

                            var23 = 569512151 ^ var23;
                            Minecraft var12 = mc;
                            WorldClient var13 = var12.theWorld;
                            BlockPos var19 = var3;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1320094592) {
                                break label203;
                            }

                            var23 ^= 1159091152;
                            IBlockState var14 = var13.getBlockState(var19);
                            Block var15 = var14.getBlock();
                            Material var16 = var15.getMaterial();
                            Material var20 = Material.air;
                            if (var16 == var20) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                                        case 21268112:
                                            var23 ^= 1029614214;
                                        case 966691696:
                                            break label178;
                                        case 1083487788:
                                        default:
                                            break label177;
                                        case 1561281764:
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1713214974) {
                                var23 ^= 354313286;
                                byte var17 = (byte)(1176643847 ^ var23);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 823216178) {
                                    label154:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                                            case 13632956:
                                            default:
                                                break label203;
                                            case 132278617:
                                                var23 ^= 544137210;
                                                break label154;
                                            case 641185075:
                                                break;
                                            case 973372723:
                                                break label154;
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var23) != 104167620) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var24) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var23)) {
                                            case 845658083:
                                                var23 ^= 989291358;
                                                break;
                                            case 1727164994:
                                                var23 ^= 275110890;
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -438522606) {
                                        var23 = 782023896 ^ var23;
                                        return (var17 != 0);
                                    }
                                    break label203;
                                }
                                break label177;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1727164994) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (113506019 ^ var23)) {
                            int var10000 = 271684570 ^ var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1242545066
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1890097627 ^ var23)) {
                                var10000 = 2029309651 ^ var23;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 933849370
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (111742375 ^ var23)) {
                                    var10000 = 1104206897 ^ var23;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1820187578
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (927248618 ^ var23)) {
                                        var10000 = 2026964487 ^ var23;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1713214974
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (921617942 ^ var23)) {
                                            var10000 = 1169604317 ^ var23;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -452074975) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1017349489 ^ var23)) {
                        int var40 = 1320706572 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 823216178
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1860370610 ^ var23)) {
                            var40 = 2085686216 ^ var23;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            byte var43 = (byte)(1851975622 ^ var23);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1930903091) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1930903091) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1910306221 ^ var23)) {
                        int var38 = 681244009 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1858516013
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1272027991 ^ var23)) {
                            var38 = 255047005 ^ var23;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            var23 = 474336956 ^ var23;
            return (var43 != 0);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -438522606) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1233384661 ^ var23)) {
                int var34 = 1485838759 ^ var23;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1320094592
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (55182438 ^ var23)) {
                    var34 = 1486960403 ^ var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 845658083
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (4026664 ^ var23)) {
                        var34 = 668096233 ^ var23;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    private void m526() {
        int var7 = 1626172132 ^ 720538269 ^ 814553096;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -728251509) {
            var7 ^= 1577417510;
            Clicker var1 = this;
            Clicker.ClickPatternScheduler var2 = var1.f750;
            var2.reset();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 616307385) {
                var7 ^= 851236401;
                Clicker var3 = this;
                Clicker.ClickPatternScheduler var4 = var3.f751;
                var4.reset();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1319458000) {
                    var7 = 466947004 ^ var7;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1319458000) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1173994493 ^ var7)) {
                int var10000 = 1204147122 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -728251509
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1458515160 ^ var7)) {
                    var10000 = 1494187566 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 616307385
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1900601000 ^ var7)) {
                        var10000 = 667280752 ^ var7;
                        throw new IOException();
                    }
                }
            }
        }
    }

    static {
        f754[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f754[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f754[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f754[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f754[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f754[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f754[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f754[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f754[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f754[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f754[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f754[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f754[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f754[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f754[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(535267304876759493L).nextInt();
        f752 = -1937055262 ^ var3;
    }

    public static String etsirgwsng(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m532() {
        return new byte[]{
            94,
            93,
            101,
            54,
            108,
            44,
            122,
            23,
            34,
            93,
            21,
            60,
            40,
            9,
            98,
            13,
            7,
            3,
            39,
            89,
            86,
            102,
            86,
            58,
            96,
            121,
            7,
            77,
            85,
            70,
            73,
            70,
            42,
            19,
            5,
            55,
            115,
            91,
            34,
            112,
            49,
            124,
            87,
            115,
            24,
            1,
            17,
            44,
            102,
            59,
            103,
            81,
            125,
            24,
            44,
            115,
            5,
            88,
            9,
            40,
            28,
            116,
            29
        };
    }

    private static byte[] m533() {
        return new byte[]{-110, -109, 85, 87, 85, 113, 78, 68, 23, 6, 39, 121};
    }

    private static byte[] m534() {
        return new byte[]{-103, -112, 80, 78, 93, 123, 76, 68, 23, 16};
    }

    private static byte[] m535() {
        return new byte[]{-111, -101, 93, 77, 90, 126, 66, 64, 19, 16};
    }

    private static byte[] m536() {
        return new byte[]{-109, -102, 83, 77, 92, 112, 66, 85, 21, 3, 45, 107, 29, 85};
    }

    private static byte[] m537() {
        return new byte[]{-111, -112, 86, 79, 91, 116, 76, 83, 22, 3, 36, 111, 27, 82};
    }

    private static byte[] m538() {
        return new byte[]{-105, -101, 80, 79, 92, 122, 76, 68, 21, 30};
    }

    private static byte[] m539() {
        return new byte[]{-111, -102, 93, 86, 95, 119, 73, 70, 22, 12, 36, 112};
    }

    private static byte[] m540() {
        return new byte[]{-108, -105, 93, 83, 89, 115, 77, 71, 17, 1, 32, 112};
    }

    private static byte[] m541() {
        return new byte[]{-111, -110, 83, 67, 90, 123, 66, 71, 19, 26};
    }

    private static int m542(int par0, int par1) {
        return par1 ^ par0;
    }

    static final class ClickPatternScheduler {
        private enum ButterflyPhase {
            FIRST,
            SECOND,
            BOUNCE
        }

        static final int MAX_CATCH_UP_CLICKS = 4;
        private static final long f206 = Long.MIN_VALUE;
        private static final double f207 = 1.0E9;
        private static final long f208 = 1000000L;
        private static final double f209 = 20.0;
        private static final double f210 = 35.0;
        private static final double f211 = 15.0;
        private static final double f212 = 16.0;
        private static final double f213 = 0.1;
        private static final double f214 = 0.985;
        private static final double f215 = 1.015;
        private static final double f216 = 0.2;
        private static final long f217 = 18000L;
        private static final int f218 = 9;
        private Random f219;
        private String f220;
        private long f221;
        private double f222;
        private double f223;
        private long f224;
        private double f225;
        private double f226;
        private long f227;
        private long f228;
        private long f229;
        private long f230;
        private long f231;
        private boolean f232;
        private double f233;
        private double f234;
        private double f235;
        private double f236;
        private ButterflyPhase f237;
        private static int f238;
        private transient int f239;
        private static String f240 = ByteBuffer.wrap(m184()).asCharBuffer().toString();
        private static String[] f241 = new String[15];

        ClickPatternScheduler(Random par0) {
        super();
            int var34 = 1166808450 ^ 458284445;
            
            
            var34 = 1792148890 ^ var34;
            var34 = 1263068149 ^ 812924979 ^ Integer.parseInt("1328705091");
            this.f239 = 1619205784 ^ f238;

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                    case 81566271:
                        var34 ^= 244084098;
                    case 1306682139:
                        var34 = 625876094 ^ var34;
                        Clicker.ClickPatternScheduler var6 = this;
                        long var3 = Long.MIN_VALUE;
                        var6.f221 = var3;
                        var34 = 1767311102 ^ var34;
                        Clicker.ClickPatternScheduler var7 = this;
                        double var17 = Double.NaN;
                        var7.f222 = var17;
                        var34 = 800744914 ^ var34;
                        Clicker.ClickPatternScheduler var8 = this;
                        long var19 = Long.MIN_VALUE;
                        var8.f224 = var19;
                        var34 = 1017498894 ^ var34;
                        Clicker.ClickPatternScheduler var9 = this;
                        double var21 = Double.NaN;
                        var9.f225 = var21;
                        var34 = 1881969023 ^ var34;
                        Clicker.ClickPatternScheduler var10 = this;
                        long var23 = Long.MIN_VALUE;
                        var10.f227 = var23;
                        var34 = 1838415793 ^ var34;
                        Clicker.ClickPatternScheduler var11 = this;
                        long var25 = Long.MIN_VALUE;
                        var11.f228 = var25;
                        var34 = 55845021 ^ var34;
                        Clicker.ClickPatternScheduler var12 = this;
                        long var27 = Long.MIN_VALUE;
                        var12.f229 = var27;
                        var34 = 760040449 ^ var34;
                        Clicker.ClickPatternScheduler var13 = this;
                        long var29 = Long.MIN_VALUE;
                        var13.f231 = var29;
                        var34 = 241651716 ^ var34;
                        Random var14 = par0;
                        if (var14 == null) {
                            var34 = 130301751 ^ var34;
                            String var5 = "random";
                            IllegalArgumentException var16 = new IllegalArgumentException(var5);
                            throw var16;
                        }

                        var34 = m185(var34, 863800406);
                        Clicker.ClickPatternScheduler var15 = this;
                        Random var31 = par0;
                        var15.f219 = var31;
                        var34 = 134225570 ^ var34;
                        return;
                    case 257214692:
                        break;
                    case 2108371528:
                    default:
                        throw new IllegalAccessException();
                }
            }
        }

        int poll(long par0, String par1, double par2, double par3) {
            int var100;
            label317: {
                label316: {
                    label315: {
                        label314: {
                            label313: {
                                var100 = 1084833076 ^ 1620797354 ^ 589335314;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 412519520) {
                                    var100 = 1975824046 ^ var100;
                                    String var8 = par2;
                                    String var24 = m177(var8);
                                    String var20 = var24;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1229719277) {
                                        break label313;
                                    }

                                    var100 = 1742726829 ^ var100;
                                    String var25 = var20;
                                    Clicker.ClickPatternScheduler var9 = this;
                                    String var50 = var9.f220;
                                    byte var26 = (byte)((var25.equals(var50)) ? 1 : 0);
                                    if (var26 == (285841807 ^ var100)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -2008232840) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -2008232840) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != (1326498256 ^ var100));

                                            int var10000 = 1615350720 ^ var100;
                                            throw new IllegalAccessException("double");
                                        }

                                        var100 = 1537175663 ^ var100;
                                        Clicker.ClickPatternScheduler var27 = this;
                                        var27.reset();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1421299458) {
                                            break label315;
                                        }

                                        var100 = 1321240272 ^ var100;
                                        Clicker.ClickPatternScheduler var28 = this;
                                        String var51 = var20;
                                        var28.f220 = var51;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 582187392) {
                                            break label313;
                                        }

                                        var100 = 281097433 ^ var100;
                                    } else {
                                        var100 = 94290534 ^ var100;
                                    }

                                    Clicker.ClickPatternScheduler var29 = this;
                                    long var30 = var29.f221;
                                    long var10 = Long.MIN_VALUE;
                                    long var137;
                                    int var32 = (var137 = var30 - var10) == 0L ? 0 : (var137 < 0L ? -1 : 1);
                                    if (var32 == (345463785 ^ var100)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1531257016) {
                                            var100 = 2140374667 ^ var100;
                                            Clicker.ClickPatternScheduler var33 = this;
                                            long var52 = par0;
                                            Clicker.ClickPatternScheduler var12 = this;
                                            long var13 = par0;
                                            String var15 = var20;
                                            double var16 = par3;
                                            double var18 = par3;
                                            long var72 = var12.m162(var13, var15, var16, var18);
                                            long var54 = m178(var52, var72);
                                            var33.f221 = var54;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 1478945555) {
                                                var100 = 1606621976 ^ var100;
                                                return (byte)(885507706 ^ var100);
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1478945555) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != (525923687 ^ var100));

                                            int var134 = 1094048774 ^ var100;
                                            throw new RuntimeException("double");
                                        }
                                    } else {
                                        var100 = m185(var100, 590552313);
                                        byte var35 = (byte)(933512976 ^ var100);
                                        int var21 = var35;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1121830783) {
                                            var100 = 1319490092 ^ var100;

                                            label310:
                                            while (true) {
                                                long var36 = par0;
                                                Clicker.ClickPatternScheduler var66 = this;
                                                long var67 = var66.f221;
                                                long var138;
                                                int var38 = (var138 = var36 - var67) == 0L ? 0 : (var138 < 0L ? -1 : 1);
                                                if (var38 >= (2030146876 ^ var100)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -938694173) {
                                                        break label317;
                                                    }

                                                    var100 = 736809147 ^ var100;
                                                    int var39 = var21;
                                                    byte var56 = (byte)(1391150467 ^ var100);
                                                    if (var39 < var56) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1755698118) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        != -1755698118
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                    != (1208770734 ^ var100)
                                                            );

                                                            int var114 = 1106364702 ^ var100;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var100 = 800392134 ^ var100;
                                                        Clicker.ClickPatternScheduler var40 = this;
                                                        long var41 = var40.f221;
                                                        long var22 = var41;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -353226229) {
                                                            break;
                                                        }

                                                        var100 = 273102751 ^ var100;
                                                        var21 += 1830384095 ^ var100;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1758170867) {
                                                            break label314;
                                                        }

                                                        var100 = 1057965957 ^ var100;
                                                        Clicker.ClickPatternScheduler var43 = this;
                                                        long var57 = var22;
                                                        Clicker.ClickPatternScheduler var74 = this;
                                                        long var80 = var22;
                                                        String var84 = var20;
                                                        double var86 = par3;
                                                        double var90 = par3;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1867402534) {
                                                            break;
                                                        }

                                                        var100 = 1687803435 ^ var100;
                                                        long var75 = var74.m162(var80, var84, var86, var90);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1266744447) {
                                                            break label316;
                                                        }

                                                        var100 = 1924587836 ^ var100;
                                                        long var59 = m178(var57, var75);
                                                        var43.f221 = var59;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 566757986) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        != 566757986
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                    != (282835667 ^ var100)
                                                            );

                                                            int var113 = 2118763380 ^ var100;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var100 = 1306478909 ^ var100;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1328694152) {
                                                            break label315;
                                                        }

                                                        var100 = 63412719 ^ var100;

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var100) != 60918787) {
                                                                throw null;
                                                            }

                                                            throw new RuntimeException();
                                                        } catch (RuntimeException var96) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var100)) {
                                                                case -758373455:
                                                                    var100 = m185(var100, 819410973);
                                                                    break;
                                                                case 1359908080:
                                                                    var100 = 11496949 ^ var100;
                                                                    break;
                                                                default:
                                                                    throw new RuntimeException("Error in hash");
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1417012056
                                                                )
                                                             {
                                                                break label317;
                                                            }

                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var100)) {
                                                                    case 74745729:
                                                                        var100 ^= 1938762071;
                                                                        continue label310;
                                                                    case 978132079:
                                                                        break;
                                                                    case 1119612318:
                                                                    default:
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var100
                                                                                    )
                                                                                    != 1359908080
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                                != (1199017452 ^ var100)
                                                                        );

                                                                        int var112 = 1656238976 ^ var100;
                                                                        throw new RuntimeException("double");
                                                                    case 1702900245:
                                                                        continue label310;
                                                                }
                                                            }
                                                        }
                                                    }

                                                    var100 = m185(var100, 2113481209);
                                                } else {
                                                    var100 = 1444149570 ^ var100;
                                                }

                                                int var44 = var21;
                                                byte var61 = (byte)(789736570 ^ var100);
                                                if (var44 != var61) {
                                                    var100 = 307237614 ^ var100;
                                                    return var21;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 2022925297) {
                                                    var100 = 387370923 ^ var100;
                                                    long var45 = par0;
                                                    Clicker.ClickPatternScheduler var69 = this;
                                                    long var70 = var69.f221;
                                                    long var139;
                                                    int var47 = (var139 = var45 - var70) == 0L
                                                        ? 0
                                                        : (var139 < 0L ? -1 : 1);
                                                    if (var47 >= (939828181 ^ var100)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1071309143) {
                                                            var100 = 252228074 ^ var100;
                                                            Clicker.ClickPatternScheduler var48 = this;
                                                            long var62 = par0;
                                                            Clicker.ClickPatternScheduler var77 = this;
                                                            long var82 = par0;
                                                            String var85 = var20;
                                                            double var88 = par3;
                                                            double var92 = par3;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                == -1201630727) {
                                                                var100 = 1424146024 ^ var100;
                                                                long var78 = var77.m162(var82, var85, var88, var92);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                    == 527786683) {
                                                                    var100 = 314118807 ^ var100;
                                                                    long var64 = m178(var62, var78);
                                                                    var48.f221 = var64;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        == -1967262205) {
                                                                        var100 = 1276493904 ^ var100;
                                                                        return var21;
                                                                    }
                                                                    break label316;
                                                                }
                                                                break label315;
                                                            }
                                                            break label314;
                                                        }
                                                    } else {
                                                        label264:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var100)) {
                                                                case 114602365:
                                                                default:
                                                                    break label264;
                                                                case 210290024:
                                                                    var100 = 88530245 ^ var100;
                                                                    return var21;
                                                                case 860061063:
                                                                    break;
                                                                case 1292309415:
                                                                    return var21;
                                                            }
                                                        }
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1071309143) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                            != (1757630764 ^ var100)
                                                    );

                                                    int var118 = 2111449050 ^ var100;
                                                    throw new RuntimeException("double");
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1121830783) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1414381739 ^ var100)) {
                                        int var126 = 132882770 ^ var100;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 412519520
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1130021512 ^ var100)) {
                                            var126 = 694879019 ^ var100;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -353226229
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1882630520 ^ var100)) {
                                                var126 = 161251822 ^ var100;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1531257016
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                        == (1978778486 ^ var100)) {
                                                    var126 = 384468168 ^ var100;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -758373455
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                            == (203974063 ^ var100)) {
                                                        var126 = 1085397119 ^ var100;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1867402534
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                == (962738032 ^ var100)) {
                                                            var126 = 2036928317 ^ var100;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -367790975
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                    == (969754940 ^ var100)) {
                                                                var126 = 1852525543 ^ var100;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        == 2022925297
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100)
                                                                        == (1505838265 ^ var100)) {
                                                                    var126 = 1562591302 ^ var100;
                                                                    throw new RuntimeException();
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
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 582187392) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (991638717 ^ var100)) {
                                    int var135 = 281902416 ^ var100;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1229719277
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1162177885 ^ var100)) {
                                        var135 = 768523220 ^ var100;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1201630727) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (671205179 ^ var100)) {
                                int var119 = 53979662 ^ var100;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 1758170867
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (59721181 ^ var100)) {
                                    var119 = 616043593 ^ var100;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != 1328694152) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1894611301 ^ var100)) {
                            int var121 = 832010925 ^ var100;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 1421299458
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1859124388 ^ var100)) {
                                var121 = 143278236 ^ var100;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 527786683
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (2111095312 ^ var100)) {
                                    var121 = 753775552 ^ var100;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1967262205) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (1137156227 ^ var100)) {
                        int var124 = 50706340 ^ var100;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -1266744447
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (820520378 ^ var100)) {
                            var124 = 554189346 ^ var100;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) != -1505872943) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (2058229694 ^ var100)) {
                    int var115 = 1024789034 ^ var100;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == 1417012056
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (2116589252 ^ var100)) {
                        var115 = 914667305 ^ var100;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == -938694173
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var100) == (2040829407 ^ var100)) {
                            var115 = 677447331 ^ var100;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        void reset() {
            int var54 = 1808021623 ^ 1190983489 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1891770656) {
                var54 = 1803101142 ^ var54;
                Clicker.ClickPatternScheduler var1 = this;
                Object var2 = null;
                var1.f220 = (String)var2;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 722157459) {
                    label200: {
                        label199: {
                            label198: {
                                label197: {
                                    label196: {
                                        var54 = 610181048 ^ var54;
                                        Clicker.ClickPatternScheduler var3 = this;
                                        long var20 = Long.MIN_VALUE;
                                        var3.f221 = var20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 167756370) {
                                            var54 = 1901556415 ^ var54;
                                            Clicker.ClickPatternScheduler var4 = this;
                                            double var22 = Double.NaN;
                                            var4.f222 = var22;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -2092673111) {
                                                break label196;
                                            }

                                            var54 = 1926334394 ^ var54;
                                            Clicker.ClickPatternScheduler var5 = this;
                                            double var24 = 0.0;
                                            var5.f223 = var24;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 365455994) {
                                                break label197;
                                            }

                                            var54 = 1660557619 ^ var54;
                                            Clicker.ClickPatternScheduler var6 = this;
                                            long var26 = Long.MIN_VALUE;
                                            var6.f224 = var26;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 35169249) {
                                                break label198;
                                            }

                                            var54 = 129559162 ^ var54;
                                            Clicker.ClickPatternScheduler var7 = this;
                                            double var28 = Double.NaN;
                                            var7.f225 = var28;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1071640625) {
                                                break label199;
                                            }

                                            var54 = 634373190 ^ var54;
                                            Clicker.ClickPatternScheduler var8 = this;
                                            double var30 = 0.0;
                                            var8.f226 = var30;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 295817728) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 295817728) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (1089519201 ^ var54)
                                                );

                                                int var78 = 599159403 ^ var54;
                                                throw new RuntimeException("double");
                                            }

                                            var54 = 1320427567 ^ var54;
                                            Clicker.ClickPatternScheduler var9 = this;
                                            long var32 = Long.MIN_VALUE;
                                            var9.f227 = var32;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1677775738) {
                                                var54 = 90634372 ^ var54;
                                                Clicker.ClickPatternScheduler var10 = this;
                                                long var34 = Long.MIN_VALUE;
                                                var10.f228 = var34;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1329010522) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1329010522) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (764044890 ^ var54)
                                                    );

                                                    int var77 = 1428621590 ^ var54;
                                                    throw new RuntimeException("double");
                                                }

                                                var54 = 1977214325 ^ var54;
                                                Clicker.ClickPatternScheduler var11 = this;
                                                long var36 = Long.MIN_VALUE;
                                                var11.f229 = var36;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -503825167) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -503825167) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (639234059 ^ var54)
                                                    );

                                                    int var76 = 1069513770 ^ var54;
                                                    throw new IOException("double");
                                                }

                                                var54 = 234308614 ^ var54;
                                                Clicker.ClickPatternScheduler var12 = this;
                                                long var38 = 0L;
                                                var12.f230 = var38;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -1908269887) {
                                                    break label200;
                                                }

                                                var54 = 860924207 ^ var54;
                                                Clicker.ClickPatternScheduler var13 = this;
                                                long var40 = Long.MIN_VALUE;
                                                var13.f231 = var40;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 348607928) {
                                                    break label199;
                                                }

                                                var54 = 1905425803 ^ var54;
                                                Clicker.ClickPatternScheduler var14 = this;
                                                byte var42 = (byte)(1930073916 ^ var54);
                                                var14.f232 = (var42 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -1739277853) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -1739277853) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var54)
                                                            != (1150177619 ^ var54)
                                                    );

                                                    int var72 = 979158180 ^ var54;
                                                    throw new RuntimeException("double");
                                                }

                                                var54 = 1329282564 ^ var54;
                                                Clicker.ClickPatternScheduler var15 = this;
                                                double var43 = 0.0;
                                                var15.f233 = var43;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -510834239) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -510834239) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (826690785 ^ var54)
                                                    );

                                                    int var71 = 1870165281 ^ var54;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var54 = 1171423312 ^ var54;
                                                Clicker.ClickPatternScheduler var16 = this;
                                                double var45 = 0.0;
                                                var16.f234 = var45;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -820425917) {
                                                    var54 = 336904687 ^ var54;
                                                    Clicker.ClickPatternScheduler var17 = this;
                                                    double var47 = 0.0;
                                                    var17.f235 = var47;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1874805819) {
                                                        var54 = 2142679297 ^ var54;
                                                        Clicker.ClickPatternScheduler var18 = this;
                                                        double var49 = 0.0;
                                                        var18.f236 = var49;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1844786128) {
                                                            var54 = 844545220 ^ var54;
                                                            Clicker.ClickPatternScheduler var19 = this;
                                                            Object var51 = null;
                                                            var19.f237 = (ButterflyPhase)var51;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 12528145) {
                                                                var54 = 1187107243 ^ var54;
                                                                return;
                                                            }
                                                            break label200;
                                                        }
                                                        break label198;
                                                    }
                                                    break label197;
                                                }
                                                break label196;
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 167756370) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (349215556 ^ var54)) {
                                                int var69 = 1105054598 ^ var54;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1677775738
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (479217236 ^ var54)) {
                                                    var69 = 2091531790 ^ var54;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -2092673111) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (363815813 ^ var54)) {
                                            int var85 = 1802502609 ^ var54;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -820425917
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (965807045 ^ var54)) {
                                                var85 = 1602844214 ^ var54;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 365455994) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (960762847 ^ var54)) {
                                        int var83 = 858440726 ^ var54;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1874805819
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (404317136 ^ var54)) {
                                            var83 = 790217003 ^ var54;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -1844786128) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1144933299 ^ var54)) {
                                    int var81 = 812277022 ^ var54;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 35169249
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (2136855438 ^ var54)) {
                                        var81 = 1314791669 ^ var54;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1071640625) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (2045441532 ^ var54)) {
                                int var79 = 245048528 ^ var54;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 348607928
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1231311650 ^ var54)) {
                                    var79 = 1755744788 ^ var54;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -1908269887) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1972170582 ^ var54)) {
                            int var73 = 1032668696 ^ var54;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 917612363
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (815041332 ^ var54)) {
                                var73 = 1380877697 ^ var54;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 12528145
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (931651573 ^ var54)) {
                                    var73 = 1493331587 ^ var54;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 722157459) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (303191883 ^ var54));

                    int var68 = 404501368 ^ var54;
                    throw new IOException("double");
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1891770656) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (1108063399 ^ var54));

                int var10000 = 1328001149 ^ var54;
                throw new RuntimeException("double");
            }
        }

        long getNextClickNanos() {
            int var5 = 1059623584 ^ 1749787017 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1575108133) {
                var5 = 301857507 ^ var5;
                Clicker.ClickPatternScheduler var1 = this;
                return var1.f221;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 770840259) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2007905429 ^ var5)) {
                    int var10000 = 25425341 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1575108133
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (845406237 ^ var5)) {
                        var10000 = 697378737 ^ var5;
                        throw new IOException();
                    }
                }
            }
        }

        boolean isDragLowPhase() {
            int var5 = 1167429998 ^ 1773026388 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 2027499840) {
                var5 = 460906534 ^ var5;
                Clicker.ClickPatternScheduler var1 = this;
                return var1.f232;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 2027499840) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (849893277 ^ var5)) {
                    int var10000 = 1660979013 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1558302608
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (778446441 ^ var5)) {
                        var10000 = 71000170 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        long getDragPhaseStartNanos() {
            int var5 = 1836073234 ^ 439823267 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1556148966) {
                var5 = 268420384 ^ var5;
                Clicker.ClickPatternScheduler var1 = this;
                return var1.f229;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -591322086) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (455321559 ^ var5)) {
                    int var10000 = 739238907 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1556148966
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (438313418 ^ var5)) {
                        var10000 = 1359781919 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        long getDragPhaseDurationNanos() {
            int var5 = 1157141050 ^ 1943362798 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1603654096) {
                var5 = 1580512900 ^ var5;
                Clicker.ClickPatternScheduler var1 = this;
                return var1.f230;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1372559890) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (425735637 ^ var5)) {
                    int var10000 = 2043299759 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1603654096
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2129101507 ^ var5)) {
                        var10000 = 635025252 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }

        long getDragLowEligibleNanos() {
            int var5 = 1835178332 ^ 1436237204 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -557220144) {
                var5 = 1169960186 ^ var5;
                Clicker.ClickPatternScheduler var1 = this;
                return var1.f231;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -557220144) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1496599075 ^ var5)) {
                    int var10000 = 1847816802 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -215475966
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1219664853 ^ var5)) {
                        var10000 = 1885251917 ^ var5;
                        throw new IOException();
                    }
                }
            }
        }

        private long m162(long par0, String par1, double par2, double par3) {
            label402: {
                label432: {
                    int var55;
                    label447: {
                        label448: {
                            label395: {
                                label436: {
                                    label449: {
                                        label437: {
                                            label413: {
                                                var55 = 1591287826 ^ 1703728582 ^ 589335314;
                                                label376:
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -1012140496) {
                                                    byte var15;
                                                    var55 ^= 2031436895;
                                                    String var8 = par2;
                                                    String var14 = var8;
                                                    byte var16 = (byte)(-1633696410 ^ var55);
                                                    var15 = var16;
                                                    String var17 = var14;
                                                    int var18 = var17.hashCode();
                                                    int var57 = var18 ^ var55;
                                                    label378:
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var57)) {
                                                        case 163778045:
                                                            label385:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                                                    case 212472040:
                                                                        var55 ^= 1413062235;
                                                                        break label385;
                                                                    case 771453262:
                                                                    default:
                                                                        break label449;
                                                                    case 1442437623:
                                                                        break;
                                                                    case 1767503594:
                                                                        break label385;
                                                                }
                                                            }

                                                            String var35 = var14;
                                                            String var50 = ywhytjpylx(m182(), var55);
                                                            byte var36 = (byte)((var35.equals(var50)) ? 1 : 0);
                                                            if (var36 != (895067330 ^ var55)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                    != -1429395951) {
                                                                    break label376;
                                                                }

                                                                var55 ^= 1573369148;
                                                                byte var37 = (byte)(1755189759 ^ var55);
                                                                var15 = var37;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                    != 1156616179) {
                                                                    break label436;
                                                                }

                                                                label346:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                                                        case 179448386:
                                                                            var55 ^= 1157536756;
                                                                            break label346;
                                                                        case 1392008249:
                                                                            break;
                                                                        case 1896013938:
                                                                            break label346;
                                                                        case 2060806038:
                                                                        default:
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var55
                                                                                        )
                                                                                        != 1216114320
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                                    != (892891971 ^ var55)
                                                                            );

                                                                            int var77 = 1019924421 ^ var55;
                                                                            throw new RuntimeException("double");
                                                                    }
                                                                }

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)
                                                                        != 100345619) {
                                                                        throw null;
                                                                    }

                                                                    throw new RuntimeException();
                                                                } catch (RuntimeException var58) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var55)) {
                                                                        case -228093766:
                                                                            var55 ^= 1499748118;
                                                                            break;
                                                                        case 1661227089:
                                                                            var55 ^= 726150923;
                                                                            break;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                        != 960833544) {
                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                                    != 521066899
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                                == (787314654 ^ var55)) {
                                                                                int var78 = 690101554 ^ var55;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var55
                                                                                        )
                                                                                        == 960833544
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var55
                                                                                        )
                                                                                        == (991910621 ^ var55)) {
                                                                                    var78 = 85153784 ^ var55;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var55
                                                                                            )
                                                                                            == 184669387
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var55
                                                                                            )
                                                                                            == (1678592495 ^ var55)) {
                                                                                        var78 = 1751636569 ^ var55;
                                                                                        throw new IOException("double");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                                                        case 112598424:
                                                                            var55 ^= 350078064;
                                                                            break label378;
                                                                        case 144232238:
                                                                        default:
                                                                            break label436;
                                                                        case 667360597:
                                                                            break;
                                                                        case 1204475722:
                                                                            break label378;
                                                                    }
                                                                }
                                                            } else {
                                                                var55 = m185(var55, 648857011);
                                                                break;
                                                            }
                                                        case 209092928:
                                                            var55 ^= 845718173;
                                                            String var41 = var14;
                                                            String var52 = ywhytjpylx(m183(), var55);
                                                            byte var42 = (byte)((var41.equals(var52)) ? 1 : 0);
                                                            if (var42 != (1393072132 ^ var55)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                    != -1740324830) {
                                                                    break label413;
                                                                }

                                                                var55 ^= 1107674416;
                                                                byte var43 = (byte)(286088502 ^ var55);
                                                                var15 = var43;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                    != -2006259296) {
                                                                    break label395;
                                                                }

                                                                label361:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                                                        case 17429913:
                                                                            var55 ^= 1928103430;
                                                                        case 481984744:
                                                                            break label361;
                                                                        case 885772648:
                                                                        default:
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var55
                                                                                        )
                                                                                        != 1516212362
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                                    != (1436166677 ^ var55)
                                                                            );

                                                                            int var70 = 416513371 ^ var55;
                                                                            throw new IOException("double");
                                                                        case 1465672354:
                                                                    }
                                                                }

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)
                                                                        != 25557841) {
                                                                        throw null;
                                                                    }

                                                                    throw new IllegalAccessException();
                                                                } catch (IllegalAccessException var59) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var55)) {
                                                                        case -1915255982:
                                                                            var55 = m185(var55, 977048469);
                                                                            break;
                                                                        case 521066899:
                                                                            var55 ^= 141015245;
                                                                            break;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                    != 1546854395) {
                                                                    break label447;
                                                                }

                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                                                        case 5507640:
                                                                            var55 ^= 2020803214;
                                                                            break label378;
                                                                        case 1208409277:
                                                                            break;
                                                                        case 1481528462:
                                                                        default:
                                                                            break label447;
                                                                        case 2097876676:
                                                                            break label378;
                                                                    }
                                                                }
                                                            } else {
                                                                var55 ^= 1090386293;
                                                                break;
                                                            }
                                                        case 210328720:
                                                            var55 ^= 1119934037;
                                                            String var38 = var14;
                                                            String var51 = ywhytjpylx(m180(), var55);
                                                            byte var39 = (byte)((var38.equals(var51)) ? 1 : 0);
                                                            if (var39 != (597748940 ^ var55)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                    != 487024225) {
                                                                    break label395;
                                                                }

                                                                var55 = 58810163 ^ var55;
                                                                byte var40 = (byte)(539079679 ^ var55);
                                                                var15 = var40;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                    != 17670137) {
                                                                    break label448;
                                                                }

                                                                label331:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                                                        case 239168671:
                                                                            var55 ^= 1802125806;
                                                                            break label331;
                                                                        case 295757026:
                                                                        default:
                                                                            break label448;
                                                                        case 745853138:
                                                                            break;
                                                                        case 2110108799:
                                                                            break label331;
                                                                    }
                                                                }

                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)
                                                                        != 31682123) {
                                                                        throw null;
                                                                    }

                                                                    throw new IllegalAccessException();
                                                                } catch (IllegalAccessException var60) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var55)) {
                                                                        case 72245610:
                                                                            var55 = m185(var55, 1078552106);
                                                                            break;
                                                                        case 1516212362:
                                                                            var55 ^= 1267423254;
                                                                            break;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                    != 101011512) {
                                                                    break label448;
                                                                }

                                                                var55 = m185(var55, 322292598);
                                                                break;
                                                            } else {
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                                                        case 84404587:
                                                                            var55 ^= 810913213;
                                                                        case 173658625:
                                                                            break label378;
                                                                        case 642827647:
                                                                        default:
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var55
                                                                                        )
                                                                                        != 1661227089
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                                    != (786539036 ^ var55)
                                                                            );

                                                                            int var69 = 1340551654 ^ var55;
                                                                            throw new IOException("double");
                                                                        case 1902942460:
                                                                    }
                                                                }
                                                            }
                                                        case 211159026:
                                                            label324:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                                                    case 115867216:
                                                                        break label324;
                                                                    case 212472040:
                                                                        var55 ^= 1614294346;
                                                                        break label324;
                                                                    case 312636895:
                                                                    default:
                                                                        break label395;
                                                                    case 1109641540:
                                                                }
                                                            }

                                                            String var19 = var14;
                                                            String var9 = ywhytjpylx(m181(), var55);
                                                            byte var20 = (byte)((var19.equals(var9)) ? 1 : 0);
                                                            if (var20 != (22550483 ^ var55)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                    != 180403864) {
                                                                    break label437;
                                                                }

                                                                var55 ^= 473505063;
                                                                byte var21 = (byte)(492899063 ^ var55);
                                                                var15 = var21;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                    != -351774816) {
                                                                    break label449;
                                                                }

                                                                var55 ^= 244607877;
                                                            } else {
                                                                var55 ^= 313357986;
                                                            }
                                                            break;
                                                        default:
                                                            var55 ^= 1922391016;
                                                    }

                                                    byte var22 = var15;
                                                    var57 = var22 ^ var55;
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var57)) {
                                                        case 111902523:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                                                    case 111902527:
                                                                        var55 = 31222479 ^ var55;
                                                                    case 286067803:
                                                                        break label402;
                                                                    case 659644641:
                                                                    default:
                                                                        break label413;
                                                                    case 1223024388:
                                                                }
                                                            }
                                                        case 111902524:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                                                    case 111902527:
                                                                        var55 = 452652195 ^ var55;
                                                                    case 428331048:
                                                                        break label432;
                                                                    case 524437835:
                                                                        break;
                                                                    case 1272911999:
                                                                    default:
                                                                        break label437;
                                                                }
                                                            }
                                                        case 111902527:
                                                            var55 = 531573057 ^ var55;
                                                            Clicker.ClickPatternScheduler var32 = this;
                                                            long var48 = par0;
                                                            return var32.m164(var48);
                                                        default:
                                                            var55 = m185(var55, 1971302383);
                                                            Clicker.ClickPatternScheduler var23 = this;
                                                            long var44 = par0;
                                                            double var10 = par3;
                                                            double var12 = par3;
                                                            return var23.m163(var44, var10, var12);
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 878081267) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                        == (1045400759 ^ var55)) {
                                                        int var83 = 2042184024 ^ var55;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -1012140496
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                == (703481568 ^ var55)) {
                                                            var83 = 2093851506 ^ var55;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -1429395951
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                                    == (1906351602 ^ var55)) {
                                                                var83 = 1878788952 ^ var55;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1740324830) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != (1430640216 ^ var55));

                                            int var89 = 632902911 ^ var55;
                                            throw new IllegalAccessException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1915255982) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1045461763 ^ var55)) {
                                                int var86 = 1254100070 ^ var55;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 72245610
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (642291909 ^ var55)) {
                                                    var86 = 604967087 ^ var55;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 180403864
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55)
                                                            == (1735134718 ^ var55)) {
                                                        var86 = 781252232 ^ var55;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -351774816) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != (833900392 ^ var55));

                                    int var76 = 869585979 ^ var55;
                                    throw new IOException("double");
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1156616179) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (548380094 ^ var55)) {
                                        int var81 = 1961470006 ^ var55;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -228093766
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (2026862787 ^ var55)) {
                                            var81 = 291047311 ^ var55;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1616180344) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (868813047 ^ var55)) {
                                    int var72 = 2070038721 ^ var55;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -1857528336
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (2129528232 ^ var55)) {
                                        var72 = 1191182214 ^ var55;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -2006259296
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1004001965 ^ var55)) {
                                            var72 = 991311690 ^ var55;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 487024225
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (382583400 ^ var55)) {
                                                var72 = 124147212 ^ var55;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1657946496) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1511211280 ^ var55)) {
                                int var10000 = 1920940607 ^ var55;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 17670137
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1181893444 ^ var55)) {
                                    var10000 = 1826300579 ^ var55;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 101011512
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (190517233 ^ var55)) {
                                        var10000 = 1464527451 ^ var55;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1546854395) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != (43433792 ^ var55));

                    int var71 = 1033512465 ^ var55;
                    throw new IllegalAccessException("double");
                }

                Clicker.ClickPatternScheduler var26 = this;
                long var46 = par0;
                return var26.m171(var46);
            }

            Clicker.ClickPatternScheduler var29 = this;
            return var29.m172();
        }

        private long m163(long par0, double par1, double par2) {
            int var166;
            label207: {
                label225: {
                    label205: {
                        label204: {
                            var166 = 1672831756 ^ 1489073937 ^ 589335314;
                            label203:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == -1029375880) {
                                var166 = 2040208110 ^ var166;
                                double var7 = 0.1;
                                double var11 = par2;
                                double var15 = par2;
                                double var92 = Math.min(var11, var15);
                                double var27 = Math.max(var7, var92);
                                double var21 = var27;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 243019531) {
                                    break label204;
                                }

                                var166 = 569783628 ^ var166;
                                double var29 = var21;
                                double var94 = par2;
                                double var131 = par2;
                                double var96 = Math.max(var94, var131);
                                double var31 = Math.max(var29, var96);
                                double var23 = var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 30246250) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 30246250) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != (2052407677 ^ var166));

                                    int var181 = 14776142 ^ var166;
                                    throw new RuntimeException("double");
                                }

                                var166 = 258894891 ^ var166;
                                Clicker.ClickPatternScheduler var33 = this;
                                double var34 = var33.f222;
                                byte var36 = (byte)((Double.isNaN(var34)) ? 1 : 0);
                                if (var36 != (1331158150 ^ var166)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 2059330610) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 2059330610) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != (171484386 ^ var166));

                                        int var171 = 404329582 ^ var166;
                                        throw new IllegalAccessException("double");
                                    }

                                    var166 = 135709096 ^ var166;
                                    Clicker.ClickPatternScheduler var37 = this;
                                    double var9 = var21;
                                    double var13 = var23;
                                    double var58 = var9 + var13;
                                    double var110 = 0.5;
                                    double var60 = var58 * var110;
                                    var37.f222 = var60;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 973662578) {
                                        break label207;
                                    }

                                    var166 = 1019197644 ^ var166;
                                    Clicker.ClickPatternScheduler var38 = this;
                                    Clicker.ClickPatternScheduler var62 = this;
                                    double var98 = var21;
                                    double var133 = var23;
                                    double var63 = var62.m175(var98, var133);
                                    var38.f223 = var63;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != -537579757) {
                                        break label225;
                                    }

                                    var166 = 1894436868 ^ var166;
                                    Clicker.ClickPatternScheduler var39 = this;
                                    long var65 = par0;
                                    Clicker.ClickPatternScheduler var112 = this;
                                    Clicker.ClickPatternScheduler var135 = this;
                                    double var17 = 350.0;
                                    double var19 = 900.0;
                                    double var136 = var135.m175(var17, var19);
                                    long var113 = var112.m174(var136);
                                    long var67 = m178(var65, var113);
                                    var39.f224 = var67;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 1487122224) {
                                        break label207;
                                    }

                                    var166 = m185(var166, 1843229130);

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var166) != 119873244) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var162) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var166)) {
                                            case 821477528:
                                                var166 = 1132167392 ^ var166;
                                                break;
                                            case 910696803:
                                                var166 = m185(var166, 598498527);
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 724223898) {
                                        break label225;
                                    }

                                    var166 = m185(var166, 271526991);
                                } else {
                                    var166 = 1547032099 ^ var166;
                                    Clicker.ClickPatternScheduler var56 = this;
                                    Clicker.ClickPatternScheduler var82 = this;
                                    double var83 = var82.f222;
                                    double var127 = var21;
                                    double var154 = var23;
                                    double var85 = m176(var83, var127, var154);
                                    var56.f222 = var85;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != -1693428440) {
                                        break label203;
                                    }

                                    var166 = 2097700620 ^ var166;
                                    Clicker.ClickPatternScheduler var57 = this;
                                    Clicker.ClickPatternScheduler var87 = this;
                                    double var88 = var87.f223;
                                    double var129 = var21;
                                    double var156 = var23;
                                    double var90 = m176(var88, var129, var156);
                                    var57.f223 = var90;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 1934798155) {
                                        break label204;
                                    }

                                    var166 ^= 991961365;
                                }

                                long var40 = par0;
                                Clicker.ClickPatternScheduler var100 = this;
                                long var101 = var100.f224;
                                long var186;
                                int var42 = (var186 = var40 - var101) == 0L ? 0 : (var186 < 0L ? -1 : 1);
                                if (var42 >= (1430942908 ^ var166)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != -1437358622) {
                                        break label225;
                                    }

                                    var166 ^= 1547885158;
                                    Clicker.ClickPatternScheduler var43 = this;
                                    Clicker.ClickPatternScheduler var69 = this;
                                    double var103 = var21;
                                    double var138 = var23;
                                    double var70 = var69.m175(var103, var138);
                                    var43.f223 = var70;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 1212511952) {
                                        break label205;
                                    }

                                    var166 = 1477756276 ^ var166;
                                    Clicker.ClickPatternScheduler var44 = this;
                                    long var72 = par0;
                                    Clicker.ClickPatternScheduler var115 = this;
                                    Clicker.ClickPatternScheduler var140 = this;
                                    double var145 = 350.0;
                                    double var158 = 900.0;
                                    double var141 = var140.m175(var145, var158);
                                    long var116 = var115.m174(var141);
                                    long var74 = m178(var72, var116);
                                    var44.f224 = var74;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != -1998365326) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != -1998365326) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != (313889803 ^ var166));

                                        int var172 = 1171108552 ^ var166;
                                        throw new IllegalAccessException("double");
                                    }

                                    var166 = 1717209042 ^ var166;
                                } else {
                                    label194:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var166)) {
                                            case 88086374:
                                                var166 ^= 1644992704;
                                                break label194;
                                            case 126450637:
                                            default:
                                                break label205;
                                            case 166346040:
                                                break label194;
                                            case 635654602:
                                        }
                                    }
                                }

                                Clicker.ClickPatternScheduler var45 = this;
                                double var76 = var45.f222;
                                Clicker.ClickPatternScheduler var118 = this;
                                double var119 = var118.f223;
                                Clicker.ClickPatternScheduler var147 = this;
                                double var148 = var147.f222;
                                double var121 = var119 - var148;
                                double var150 = 0.28;
                                double var123 = var121 * var150;
                                double var78 = var76 + var123;
                                var45.f222 = var78;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != -1170775071) {
                                    break label204;
                                }

                                var166 = 1476690815 ^ var166;
                                Clicker.ClickPatternScheduler var46 = this;
                                double var47 = var46.f222;
                                Clicker.ClickPatternScheduler var105 = this;
                                double var125 = 0.97;
                                double var152 = 1.03;
                                double var106 = var105.m175(var125, var152);
                                double var49 = var47 * var106;
                                double var108 = var21;
                                double var143 = var23;
                                double var51 = m176(var49, var108, var143);
                                double var25 = var51;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == 2048096283) {
                                    var166 = 2020693965 ^ var166;
                                    Clicker.ClickPatternScheduler var53 = this;
                                    double var80 = var25;
                                    return var53.m173(var80);
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 2048096283) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (477859486 ^ var166)) {
                                    int var177 = 346436683 ^ var166;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == -1693428440
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (1379774128 ^ var166)) {
                                        var177 = 907833322 ^ var166;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == -1029375880
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (837509251 ^ var166)) {
                                            var177 = 1096507809 ^ var166;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == 910696803
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (1961969471 ^ var166)) {
                                                var177 = 139372151 ^ var166;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 243019531) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (1525975788 ^ var166)) {
                                int var182 = 1855545315 ^ var166;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == -1170775071
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (31100622 ^ var166)) {
                                    var182 = 643262308 ^ var166;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == -1181104528
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (683341652 ^ var166)) {
                                        var182 = 2141641057 ^ var166;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == 1934798155
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (51540826 ^ var166)) {
                                            var182 = 2108320756 ^ var166;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 1212511952) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != (2110038394 ^ var166));

                    int var176 = 787453205 ^ var166;
                    throw new RuntimeException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != -537579757) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (970082264 ^ var166)) {
                        int var173 = 1464104679 ^ var166;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == 724223898
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (18851770 ^ var166)) {
                            var173 = 1202630540 ^ var166;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == -1437358622
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (1076130062 ^ var166)) {
                                var173 = 1967858986 ^ var166;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) != 1487122224) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (617898855 ^ var166)) {
                    int var10000 = 884538096 ^ var166;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == 973662578
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var166) == (2060680346 ^ var166)) {
                        var10000 = 236901670 ^ var166;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        private long m164(long par0) {
            int var138;
            label552: {
                label551: {
                    label550: {
                        label589: {
                            label548: {
                                label547: {
                                    label590: {
                                        label591: {
                                            label544: {
                                                label592: {
                                                    var138 = 571884514 ^ 2067623537 ^ 589335314;
                                                    label469:
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == -799198197) {
                                                        var138 ^= 708952357;
                                                        Clicker.ClickPatternScheduler var3 = this;
                                                        long var22 = var3.f229;
                                                        long var6 = Long.MIN_VALUE;
                                                        long var189;
                                                        int var24 = (var189 = var22 - var6) == 0L
                                                            ? 0
                                                            : (var189 < 0L ? -1 : 1);
                                                        if (var24 == (1347053476 ^ var138)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                != -2108474078) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                            != -2108474078
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                        != (660360505 ^ var138)
                                                                );

                                                                int var10000 = 838281700 ^ var138;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var138 ^= 1072975479;
                                                            Clicker.ClickPatternScheduler var70 = this;
                                                            long var82 = par0;
                                                            Clicker.ClickPatternScheduler var117 = this;
                                                            double var131 = 20.0;
                                                            double var135 = 24.0;
                                                            double var118 = var117.m175(var131, var135);
                                                            var70.m165(var82, var118);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != 2112966299
                                                                )
                                                             {
                                                                break label547;
                                                            }

                                                            var138 ^= 1995492940;
                                                            Clicker.ClickPatternScheduler var71 = this;
                                                            long var84 = par0;
                                                            Clicker.ClickPatternScheduler var120 = this;
                                                            double var133 = 18000.0;
                                                            long var121 = var120.m174(var133);
                                                            long var86 = m178(var84, var121);
                                                            var71.f231 = var86;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -898155272
                                                                )
                                                             {
                                                                break label544;
                                                            }

                                                            var138 = m185(var138, 656605369);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var138)
                                                                    != 150262196) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var143) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var138)) {
                                                                    case -969392101:
                                                                        var138 = 1984642256 ^ var138;
                                                                        break;
                                                                    case -210814671:
                                                                        var138 = 820106229 ^ var138;
                                                                        break;
                                                                    default:
                                                                        throw new IOException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != 1952556696
                                                                )
                                                             {
                                                                break label550;
                                                            }

                                                            label538:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var138)) {
                                                                    case 27329:
                                                                        break;
                                                                    case 78562222:
                                                                        break label538;
                                                                    case 204450004:
                                                                        var138 ^= 722609256;
                                                                        break label538;
                                                                    case 404151620:
                                                                    default:
                                                                        break label589;
                                                                }
                                                            }
                                                        } else {
                                                            label531:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var138)) {
                                                                    case 98395951:
                                                                    default:
                                                                        break label592;
                                                                    case 194017415:
                                                                        var138 ^= 1808661141;
                                                                    case 1919599894:
                                                                        break label531;
                                                                    case 1978495338:
                                                                }
                                                            }

                                                            long var25 = par0;
                                                            Clicker.ClickPatternScheduler var88 = this;
                                                            long var89 = var88.f229;
                                                            Clicker.ClickPatternScheduler var9 = this;
                                                            long var123 = var9.f230;
                                                            long var91 = m178(var89, var123);
                                                            long var190;
                                                            int var27 = (var190 = var25 - var91) == 0L
                                                                ? 0
                                                                : (var190 < 0L ? -1 : 1);
                                                            if (var27 >= (998743345 ^ var138)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                    != -599987831) {
                                                                    break label590;
                                                                }

                                                                var138 ^= 1664336124;
                                                                Clicker.ClickPatternScheduler var28 = this;
                                                                byte var29 = (byte)((var28.f232) ? 1 : 0);
                                                                if (var29 != (1488215501 ^ var138)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                        != -979177878) {
                                                                        break label591;
                                                                    }

                                                                    var138 ^= 341332674;
                                                                    Clicker.ClickPatternScheduler var69 = this;
                                                                    long var80 = par0;
                                                                    var69.m167(var80);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                        != 1734375546) {
                                                                        break label592;
                                                                    }

                                                                    var138 = 1810955629 ^ var138;

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var138)
                                                                            != 197669505) {
                                                                            throw null;
                                                                        }

                                                                        throw new RuntimeException();
                                                                    } catch (RuntimeException var142) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                            var138
                                                                        )) {
                                                                            case -890609528:
                                                                                var138 = m185(var138, 1153533961);
                                                                                break;
                                                                            case 954700561:
                                                                                var138 = 2055222906 ^ var138;
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                        != -320462654) {
                                                                        break label550;
                                                                    }

                                                                    label521:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var138
                                                                        )) {
                                                                            case 90170994:
                                                                                var138 ^= 2013451427;
                                                                            case 580301242:
                                                                                break label521;
                                                                            case 697059251:
                                                                            default:
                                                                                break label547;
                                                                            case 1816232452:
                                                                        }
                                                                    }
                                                                } else {
                                                                    label557: {
                                                                        var138 = 1319086757 ^ var138;
                                                                        long var30 = par0;
                                                                        Clicker.ClickPatternScheduler var93 = this;
                                                                        long var94 = var93.f231;
                                                                        long var191;
                                                                        int var32 = (var191 = var30 - var94) == 0L
                                                                            ? 0
                                                                            : (var191 < 0L ? -1 : 1);
                                                                        if (var32 >= (371980136 ^ var138)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var138
                                                                                )
                                                                                != -1319126208) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var138
                                                                                            )
                                                                                            != -1319126208
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var138
                                                                                        )
                                                                                        != (1206263213 ^ var138)
                                                                                );

                                                                                int var155 = 939406965 ^ var138;
                                                                                throw new RuntimeException("double");
                                                                            }

                                                                            var138 = 8795096 ^ var138;
                                                                            Clicker.ClickPatternScheduler var33 = this;
                                                                            Random var34 = var33.f219;
                                                                            double var35 = var34.nextDouble();
                                                                            double var96 = 0.1;
                                                                            double var192;
                                                                            int var37 = (var192 = var35 - var96) == 0.0
                                                                                ? 0
                                                                                : (var192 < 0.0 ? -1 : 1);
                                                                            if (var37 < (380486832 ^ var138)) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var138
                                                                                    )
                                                                                    != -1251072640) {
                                                                                    break label590;
                                                                                }

                                                                                var138 ^= 456026104;
                                                                                Clicker.ClickPatternScheduler var68 = this;
                                                                                long var78 = par0;
                                                                                var68.m166(var78);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var138
                                                                                    )
                                                                                    != 1813846592) {
                                                                                    break label551;
                                                                                }

                                                                                var138 = m185(var138, 1365047453);

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var138
                                                                                        )
                                                                                        != 66100531) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new RuntimeException();
                                                                                } catch (RuntimeException var141) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var138
                                                                                    )) {
                                                                                        case -419766614:
                                                                                            var138 = 1381184565
                                                                                                ^ var138;
                                                                                            break;
                                                                                        case 337307650:
                                                                                            var138 = 1276064480
                                                                                                ^ var138;
                                                                                            break;
                                                                                        default:
                                                                                            throw new RuntimeException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var138
                                                                                    )
                                                                                    != 1952677632) {
                                                                                    break label547;
                                                                                }

                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var138
                                                                                    )) {
                                                                                        case 204478030:
                                                                                            var138 ^= 722632539;
                                                                                            break label557;
                                                                                        case 648934337:
                                                                                        default:
                                                                                            break label552;
                                                                                        case 1376005995:
                                                                                            break;
                                                                                        case 1668025780:
                                                                                            break label557;
                                                                                    }
                                                                                }
                                                                            }

                                                                            label512:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var138
                                                                                )) {
                                                                                    case 200326072:
                                                                                        var138 ^= 1322789026;
                                                                                        break label512;
                                                                                    case 375684272:
                                                                                        break;
                                                                                    case 881075610:
                                                                                    default:
                                                                                        break label551;
                                                                                    case 986830583:
                                                                                        break label512;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            var138 = m185(var138, 1314790266);
                                                                        }

                                                                        Clicker.ClickPatternScheduler var38 = this;
                                                                        long var4 = par0;
                                                                        Clicker.ClickPatternScheduler var8 = this;
                                                                        double var125 = 20.0;
                                                                        double var12 = 24.0;
                                                                        double var113 = var8.m175(var125, var12);
                                                                        var38.m165(var4, var113);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                            != -1011916654) {
                                                                            break label589;
                                                                        }

                                                                        var138 ^= 2112617641;
                                                                    }
                                                                }
                                                            } else {
                                                                label496:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var138)) {
                                                                        case 56032009:
                                                                            var138 ^= 504991114;
                                                                            break label496;
                                                                        case 679740587:
                                                                        default:
                                                                            break label544;
                                                                        case 1005622250:
                                                                            break label496;
                                                                        case 1609781384:
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        long var39 = par0;
                                                        Clicker.ClickPatternScheduler var98 = this;
                                                        long var99 = var98.f229;
                                                        long var41 = var39 - var99;
                                                        double var43 = var41;
                                                        Clicker.ClickPatternScheduler var101 = this;
                                                        long var102 = var101.f230;
                                                        double var104 = var102;
                                                        double var45 = var43 / var104;
                                                        double var106 = 0.0;
                                                        double var127 = 1.0;
                                                        double var47 = m176(var45, var106, var127);
                                                        double var14 = var47;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != 753960409) {
                                                            break label592;
                                                        }

                                                        var138 ^= 145359228;
                                                        Clicker.ClickPatternScheduler var49 = this;
                                                        byte var50 = (byte)((var49.f232) ? 1 : 0);
                                                        double var52;
                                                        if (var50 != (758387143 ^ var138)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != 1772129849
                                                                )
                                                             {
                                                                break label550;
                                                            }

                                                            var138 ^= 444459401;
                                                            Clicker.ClickPatternScheduler var67 = this;
                                                            double var76 = var14;
                                                            var52 = var67.m169(var76);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                != -1169177999) {
                                                                break label589;
                                                            }

                                                            label485:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var138)) {
                                                                    case 186607198:
                                                                        var138 ^= 385082086;
                                                                    case 595305337:
                                                                        break label485;
                                                                    case 636601103:
                                                                        break;
                                                                    case 1404360664:
                                                                    default:
                                                                        break label548;
                                                                }
                                                            }

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var138)
                                                                    != 22589983) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var140) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var138)) {
                                                                    case 231789889:
                                                                        var138 = 470409249 ^ var138;
                                                                        break;
                                                                    case 1971099338:
                                                                        var138 = 1931241552 ^ var138;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -308292535
                                                                )
                                                             {
                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                            != -308292535
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                        == (1508773538 ^ var138)) {
                                                                        int var157 = 1539800560 ^ var138;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                                == 1971099338
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                                == (2135242461 ^ var138)) {
                                                                            var157 = 1222779485 ^ var138;
                                                                            throw new IOException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            var138 = 1121306188 ^ var138;
                                                        } else {
                                                            var138 = 90033235 ^ var138;
                                                            Clicker.ClickPatternScheduler var51 = this;
                                                            double var72 = var14;
                                                            var52 = var51.m168(var72);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != 1129245857
                                                                )
                                                             {
                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                            != 1129245857
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                        == (435825514 ^ var138)) {
                                                                        int var184 = 1494044522 ^ var138;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                                == -419766614
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                                == (113678897 ^ var138)) {
                                                                            var184 = 20060665 ^ var138;
                                                                            throw new IllegalAccessException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            var138 = 1460658513 ^ var138;
                                                        }

                                                        double var16 = var52;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -80615893) {
                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                        != 1934384128
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                    == (848937572 ^ var138)) {
                                                                    int var182 = 2100601283 ^ var138;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                            == -80615893
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                            == (1916518648 ^ var138)) {
                                                                        var182 = 1837387462 ^ var138;
                                                                        throw new RuntimeException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        var138 = 723634658 ^ var138;
                                                        Clicker.ClickPatternScheduler var54 = this;
                                                        byte var55 = (byte)((var54.f232) ? 1 : 0);
                                                        double var56;
                                                        if (var55 != (1414001959 ^ var138)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                != -1572886214) {
                                                                break label548;
                                                            }

                                                            var138 ^= 312777383;
                                                            var56 = 15.0;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != 924548098) {
                                                                break label589;
                                                            }

                                                            var138 = m185(var138, 340533019);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var138)
                                                                    != 3389571) {
                                                                    throw null;
                                                                }

                                                                throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var139) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var138)) {
                                                                    case -1787067174:
                                                                        var138 = 1003922931 ^ var138;
                                                                        break;
                                                                    case -1267097096:
                                                                        var138 = 2146885975 ^ var138;
                                                                        break;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != 1271835459
                                                                )
                                                             {
                                                                break label552;
                                                            }

                                                            label475:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var138)) {
                                                                    case 53272083:
                                                                    default:
                                                                        break label469;
                                                                    case 207381504:
                                                                        var138 ^= 1545260216;
                                                                    case 738012953:
                                                                        break label475;
                                                                    case 1042791342:
                                                                }
                                                            }
                                                        } else {
                                                            label458:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var138)) {
                                                                    case 55262908:
                                                                        var138 ^= 1312605726;
                                                                    case 228832572:
                                                                        var56 = 20.0;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                            != -740714040) {
                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var138
                                                                                        )
                                                                                        != -740714040
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var138
                                                                                    )
                                                                                    == (1947139177 ^ var138)) {
                                                                                    int var180 = 877065610 ^ var138;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var138
                                                                                            )
                                                                                            == -1787067174
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var138
                                                                                            )
                                                                                            == (308753226 ^ var138)) {
                                                                                        var180 = 331779162 ^ var138;
                                                                                        throw new IOException("double");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        var138 ^= 790113001;
                                                                        break label458;
                                                                    case 1702342095:
                                                                    default:
                                                                        break label591;
                                                                    case 1987265249:
                                                                }
                                                            }
                                                        }

                                                        double var18 = var56;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -1424437631) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                        != -1424437631
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                    != (211508240 ^ var138)
                                                            );

                                                            int var179 = 196088215 ^ var138;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var138 ^= 935146424;
                                                        double var58 = var16;
                                                        Clicker.ClickPatternScheduler var108 = this;
                                                        double var115 = 0.985;
                                                        double var10 = 1.015;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == 384914240) {
                                                            var138 ^= 435659615;
                                                            double var109 = var108.m175(var115, var10);
                                                            double var60 = var58 * var109;
                                                            double var111 = var18;
                                                            double var129 = 35.0;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -649311816
                                                                )
                                                             {
                                                                break label547;
                                                            }

                                                            var138 ^= 711767696;
                                                            double var62 = m176(var60, var111, var129);
                                                            double var20 = var62;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                == -1976959687) {
                                                                var138 = 1059894311 ^ var138;
                                                                Clicker.ClickPatternScheduler var64 = this;
                                                                double var74 = var20;
                                                                return var64.m173(var74);
                                                            }
                                                        }
                                                        break label590;
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -799198197) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                            != (304998062 ^ var138)
                                                    );

                                                    int var162 = 739782493 ^ var138;
                                                    throw new RuntimeException("double");
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != 337307650) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                        == (2145135935 ^ var138)) {
                                                        int var186 = 908032001 ^ var138;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == 1734375546
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                == (1930725485 ^ var138)) {
                                                            var186 = 509304330 ^ var138;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == 753960409
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                    == (1529670873 ^ var138)) {
                                                                var186 = 523151142 ^ var138;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -898155272) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != (992860742 ^ var138));

                                            int var156 = 378515442 ^ var138;
                                            throw new IOException("double");
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -979177878) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != (1259212132 ^ var138));

                                        int var169 = 1149281917 ^ var138;
                                        throw new RuntimeException("double");
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -599987831) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (700549436 ^ var138)) {
                                            int var170 = 1331658856 ^ var138;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == 231789889
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (802755246 ^ var138)) {
                                                var170 = 629366335 ^ var138;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == -1251072640
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                        == (216084161 ^ var138)) {
                                                    var170 = 1566551281 ^ var138;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == 384914240
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                            == (9198272 ^ var138)) {
                                                        var170 = 1073713074 ^ var138;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == -1976959687
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                == (688270235 ^ var138)) {
                                                            var170 = 1452117380 ^ var138;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == -969392101
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138)
                                                                    == (418167588 ^ var138)) {
                                                                var170 = 1899333322 ^ var138;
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
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -649311816) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (1742691656 ^ var138)) {
                                        int var176 = 275789999 ^ var138;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == 2112966299
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (1597164632 ^ var138)) {
                                            var176 = 1926544001 ^ var138;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == 1952677632
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (1710973839 ^ var138)) {
                                                var176 = 1820196258 ^ var138;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -1572886214) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != (2031321387 ^ var138));

                            int var168 = 1254122020 ^ var138;
                            throw new IOException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != -1011916654) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (131824471 ^ var138)) {
                                int var165 = 1844943940 ^ var138;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == -1169177999
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (1779108599 ^ var138)) {
                                    var165 = 507903290 ^ var138;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == 924548098
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (742280329 ^ var138)) {
                                        var165 = 1008239181 ^ var138;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != 1772129849) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (562007060 ^ var138)) {
                            int var159 = 108902177 ^ var138;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == 1952556696
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (1610918449 ^ var138)) {
                                var159 = 1401583156 ^ var138;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == -320462654
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (1827585769 ^ var138)) {
                                    var159 = 1064466632 ^ var138;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != 1813846592) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (1851154793 ^ var138)) {
                        int var153 = 1800527212 ^ var138;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == -1267097096
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (1727988546 ^ var138)) {
                            var153 = 891415641 ^ var138;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) != 1271835459) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (108078009 ^ var138)) {
                    int var163 = 386459220 ^ var138;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == -210814671
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var138) == (1798731453 ^ var138)) {
                        var163 = 2046749623 ^ var138;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        private void m165(long par0, double par1) {
            int var39 = 49468650 ^ 952779200 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -926879296) {
                var39 ^= 145068844;
                Clicker.ClickPatternScheduler var5 = this;
                long var6 = par0;
                var5.f229 = var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1913886560) {
                    var39 = 1058089477 ^ var39;
                    Clicker.ClickPatternScheduler var15 = this;
                    Clicker.ClickPatternScheduler var19 = this;
                    Clicker.ClickPatternScheduler var8 = this;
                    double var9 = 650.0;
                    double var13 = 900.0;
                    double var30 = var8.m175(var9, var13);
                    long var20 = var19.m174(var30);
                    var15.f230 = var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1969567881) {
                        var39 = 1923348506 ^ var39;
                        Clicker.ClickPatternScheduler var16 = this;
                        byte var22 = (byte)(1544511243 ^ var39);
                        var16.f232 = (var22 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -528811942) {
                            var39 = 211948638 ^ var39;
                            Clicker.ClickPatternScheduler var17 = this;
                            double var23 = par1;
                            double var34 = 20.0;
                            double var36 = 24.0;
                            double var25 = m176(var23, var34, var36);
                            var17.f233 = var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -2056627542) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -2056627542) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (1380021291 ^ var39));

                                int var49 = 1028393262 ^ var39;
                                throw new RuntimeException("double");
                            }

                            var39 = 1057920710 ^ var39;
                            Clicker.ClickPatternScheduler var18 = this;
                            Clicker.ClickPatternScheduler var27 = this;
                            double var32 = 30.0;
                            double var11 = 35.0;
                            double var28 = var27.m175(var32, var11);
                            var18.f234 = var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 2099178651) {
                                var39 = 350253565 ^ var39;
                                return;
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 2099178651) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (312772489 ^ var39)) {
                                int var47 = 268900407 ^ var39;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -528811942
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1622281495 ^ var39)) {
                                    var47 = 1994145295 ^ var39;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1969567881) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (717067919 ^ var39));

                    int var46 = 279322973 ^ var39;
                    throw new IllegalAccessException("double");
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -635608205) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2023273925 ^ var39)) {
                    int var10000 = 202106601 ^ var39;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1913886560
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (451342867 ^ var39)) {
                        var10000 = 1036074414 ^ var39;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -926879296
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (553539023 ^ var39)) {
                            var10000 = 1583244163 ^ var39;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }

        private void m166(long par0) {
            int var37;
            label58: {
                var37 = 1994382984 ^ 1768047198 ^ 589335314;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -454509023) {
                    var37 ^= 1604299305;
                    Clicker.ClickPatternScheduler var3 = this;
                    long var4 = par0;
                    var3.f229 = var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 404090731) {
                        var37 = 1895122069 ^ var37;
                        Clicker.ClickPatternScheduler var13 = this;
                        Clicker.ClickPatternScheduler var17 = this;
                        Clicker.ClickPatternScheduler var6 = this;
                        double var7 = 1400.0;
                        double var11 = 1800.0;
                        double var27 = var6.m175(var7, var11);
                        long var18 = var17.m174(var27);
                        var13.f230 = var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -1614820416) {
                            break label58;
                        }

                        var37 = 1713443359 ^ var37;
                        Clicker.ClickPatternScheduler var14 = this;
                        byte var20 = (byte)(1977019238 ^ var37);
                        var14.f232 = (var20 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1363715269) {
                            var37 ^= 508897239;
                            Clicker.ClickPatternScheduler var15 = this;
                            Clicker.ClickPatternScheduler var21 = this;
                            double var29 = 15.0;
                            double var9 = 16.0;
                            double var22 = var21.m175(var29, var9);
                            var15.f235 = var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1545495939) {
                                var37 = 1396725945 ^ var37;
                                Clicker.ClickPatternScheduler var16 = this;
                                Clicker.ClickPatternScheduler var24 = this;
                                double var31 = 20.0;
                                double var33 = 24.0;
                                double var25 = var24.m175(var31, var33);
                                var16.f236 = var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -971202487) {
                                    var37 = 1679659398 ^ var37;
                                    return;
                                }
                                break label58;
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -420467590) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1405469403 ^ var37)) {
                        int var10000 = 1318458248 ^ var37;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1545495939
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1972549588 ^ var37)) {
                            var10000 = 1924719717 ^ var37;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1363715269
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (2042989552 ^ var37)) {
                                var10000 = 1450951888 ^ var37;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 404090731
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (5674284 ^ var37)) {
                                    var10000 = 17575024 ^ var37;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -454509023
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1420547365 ^ var37)) {
                                        var10000 = 1149797699 ^ var37;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -1614820416) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (603463284 ^ var37)) {
                    int var43 = 453675505 ^ var37;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -971202487
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (116910846 ^ var37)) {
                        var43 = 1503952906 ^ var37;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        private void m167(long par0) {
            int var38 = 761792878 ^ 63476552 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1811974560) {
                var38 = 996849983 ^ var38;
                long var3 = 1L;
                long var7 = par0;
                Clicker.ClickPatternScheduler var11 = this;
                long var35 = var11.f229;
                long var28 = var7 - var35;
                long var16 = Math.max(var3, var28);
                long var12 = var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1219149735) {
                    var38 ^= 1880958058;
                    long var18 = var12;
                    long var30 = 9L;
                    long var20 = var18 * var30;
                    long var14 = var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 935093002) {
                        var38 ^= 842113955;
                        Clicker.ClickPatternScheduler var22 = this;
                        long var5 = par0;
                        long var9 = var14;
                        long var24 = m178(var5, var9);
                        var22.f231 = var24;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1506705901) {
                            var38 = 381061859 ^ var38;
                            Clicker.ClickPatternScheduler var23 = this;
                            long var26 = par0;
                            Clicker.ClickPatternScheduler var32 = this;
                            double var33 = var32.f236;
                            var23.m165(var26, var33);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 327493899) {
                                var38 = 2036865873 ^ var38;
                                return;
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 327493899) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (2140738725 ^ var38));

                            int var46 = 407098478 ^ var38;
                            throw new IllegalAccessException("double");
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1219149735) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (397750159 ^ var38)) {
                        int var42 = 931138609 ^ var38;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1506705901
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1131816528 ^ var38)) {
                            var42 = 587851584 ^ var38;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -658115712
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1790264132 ^ var38)) {
                                var42 = 1013297313 ^ var38;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 935093002
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1219360452 ^ var38)) {
                                    var42 = 1064490430 ^ var38;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1811974560) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (890607644 ^ var38));

                int var10000 = 849223331 ^ var38;
                throw new IllegalAccessException("double");
            }
        }

        private double m168(double par0) {
            int var27 = 420882885 ^ 1679251677 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -250621870) {
                var27 = 901381692 ^ var27;
                Clicker.ClickPatternScheduler var3 = this;
                double var8 = var3.f233;
                Clicker.ClickPatternScheduler var4 = this;
                double var12 = var4.f234;
                Clicker.ClickPatternScheduler var5 = this;
                double var18 = var5.f233;
                double var14 = var12 - var18;
                double var20 = Math.PI;
                double var6 = par0;
                double var22 = var20 * var6;
                double var24 = Math.sin(var22);
                double var16 = var14 * var24;
                return var8 + var16;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -250621870) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (787294303 ^ var27)) {
                    int var10000 = 298532917 ^ var27;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1556095411
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1270559222 ^ var27)) {
                        var10000 = 1923736952 ^ var27;
                        throw new IOException();
                    }
                }
            }
        }

        private double m169(double par0) {
            int var75 = 1541039312 ^ 321062870 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 1590640803) {
                var75 ^= 1482413947;
                double var3 = par0;
                double var5 = 0.2;
                double var87;
                int var10 = (var87 = var3 - var5) == 0.0 ? 0 : (var87 < 0.0 ? -1 : 1);
                if (var10 >= (864173935 ^ var75)) {
                    var75 = m185(var75, 486895660);
                    double var11 = par0;
                    double var41 = 0.8;
                    double var88;
                    int var13 = (var88 = var11 - var41) == 0.0 ? 0 : (var88 < 0.0 ? -1 : 1);
                    if (var13 <= (780619587 ^ var75)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 1949989401) {
                            var75 = 821403071 ^ var75;
                            Clicker.ClickPatternScheduler var14 = this;
                            return var14.f235;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1949989401) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (680055372 ^ var75));

                        int var86 = 1828046757 ^ var75;
                        throw new RuntimeException("double");
                    }

                    var75 = 835171981 ^ var75;
                    double var17 = par0;
                    double var43 = 0.8;
                    double var19 = var17 - var43;
                    double var45 = 0.2;
                    double var21 = var19 / var45;
                    double var23 = m170(var21);
                    double var8 = var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -100151696) {
                        var75 = 822610997 ^ var75;
                        Clicker.ClickPatternScheduler var25 = this;
                        double var26 = var25.f235;
                        Clicker.ClickPatternScheduler var47 = this;
                        double var48 = var47.f236;
                        Clicker.ClickPatternScheduler var7 = this;
                        double var63 = var7.f235;
                        double var50 = var48 - var63;
                        double var65 = var8;
                        double var52 = var50 * var65;
                        return var26 + var52;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -100151696) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (2101721874 ^ var75));

                    int var85 = 1086676455 ^ var75;
                    throw new RuntimeException("double");
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1676543111) {
                    var75 ^= 1147411427;
                    double var30 = par0;
                    double var54 = 0.2;
                    double var32 = var30 / var54;
                    double var34 = m170(var32);
                    double var72 = var34;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1087298461) {
                        var75 = 1342633993 ^ var75;
                        Clicker.ClickPatternScheduler var36 = this;
                        double var37 = var36.f233;
                        Clicker.ClickPatternScheduler var56 = this;
                        double var57 = var56.f235;
                        Clicker.ClickPatternScheduler var67 = this;
                        double var68 = var67.f233;
                        double var59 = var57 - var68;
                        double var70 = var72;
                        double var61 = var59 * var70;
                        return var37 + var61;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -1087298461) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (713283982 ^ var75)) {
                    int var10000 = 82927006 ^ var75;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1676543111
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (191081996 ^ var75)) {
                        var10000 = 716858449 ^ var75;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 1590640803
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1688115181 ^ var75)) {
                            var10000 = 26356112 ^ var75;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -208234528
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (2105805960 ^ var75)) {
                                var10000 = 1503714101 ^ var75;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 1917300697
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1415604056 ^ var75)) {
                                    var10000 = 1898470206 ^ var75;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }
        }

        private static double m170(double par0) {
            int var25 = 1403843568 ^ 1841718128 ^ 1134794122;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -297260973) {
                var25 = 1772180413 ^ var25;
                double var2 = 1.0;
                double var4 = Math.PI;
                double var6 = par0;
                double var8 = 0.0;
                double var10 = 1.0;
                double var22 = m176(var6, var8, var10);
                double var16 = var4 * var22;
                double var18 = Math.cos(var16);
                double var12 = var2 - var18;
                double var20 = 0.5;
                return var12 * var20;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -297260973) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (535883272 ^ var25)) {
                    int var10000 = 1258538654 ^ var25;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1555909192
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1435220690 ^ var25)) {
                        var10000 = 1051709967 ^ var25;
                        throw new RuntimeException();
                    }
                }
            }
        }

        private long m171(long par0) {
            int var157;
            label165: {
                label180: {
                    label163: {
                        var157 = 1572010774 ^ 1244845668 ^ 589335314;
                        label162:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == -1526385919) {
                            var157 ^= 966101264;
                            Clicker.ClickPatternScheduler var3 = this;
                            double var16 = var3.f225;
                            byte var18 = (byte)((Double.isNaN(var16)) ? 1 : 0);
                            if (var18 != (221589360 ^ var157)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != 1772714880) {
                                    break label162;
                                }

                                var157 = 494729597 ^ var157;
                                Clicker.ClickPatternScheduler var19 = this;
                                Clicker.ClickPatternScheduler var4 = this;
                                double var5 = 10.5;
                                double var8 = 13.5;
                                double var46 = var4.m175(var5, var8);
                                var19.f225 = var46;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != -2108772248) {
                                    break label165;
                                }

                                var157 = 2090764261 ^ var157;
                                Clicker.ClickPatternScheduler var20 = this;
                                Clicker.ClickPatternScheduler var48 = this;
                                double var79 = 10.5;
                                double var116 = 13.5;
                                double var49 = var48.m175(var79, var116);
                                var20.f226 = var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != 1723502403) {
                                    break label180;
                                }

                                var157 = 1345125356 ^ var157;
                                Clicker.ClickPatternScheduler var21 = this;
                                long var51 = par0;
                                Clicker.ClickPatternScheduler var7 = this;
                                Clicker.ClickPatternScheduler var118 = this;
                                double var10 = 250.0;
                                double var12 = 600.0;
                                double var119 = var118.m175(var10, var12);
                                long var96 = var7.m174(var119);
                                long var53 = m178(var51, var96);
                                var21.f227 = var53;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != -404926431) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != -404926431) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != (755055276 ^ var157));

                                    int var10000 = 503002813 ^ var157;
                                    throw new RuntimeException("double");
                                }

                                var157 = 697852667 ^ var157;
                                Clicker.ClickPatternScheduler var22 = this;
                                long var55 = par0;
                                Clicker.ClickPatternScheduler var98 = this;
                                Clicker.ClickPatternScheduler var121 = this;
                                double var136 = 2500.0;
                                double var149 = 5000.0;
                                double var122 = var121.m175(var136, var149);
                                long var99 = var98.m174(var122);
                                long var57 = m178(var55, var99);
                                var22.f228 = var57;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != -1424078856) {
                                    break label165;
                                }

                                var157 = 378392135 ^ var157;
                            } else {
                                label156:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var157)) {
                                        case 160892636:
                                            var157 ^= 249244104;
                                        case 363493519:
                                            break label156;
                                        case 1565247217:
                                            break;
                                        case 1630831222:
                                        default:
                                            break label163;
                                    }
                                }
                            }

                            long var23 = par0;
                            Clicker.ClickPatternScheduler var81 = this;
                            long var82 = var81.f228;
                            long var177;
                            int var25 = (var177 = var23 - var82) == 0L ? 0 : (var177 < 0L ? -1 : 1);
                            if (var25 >= (65930936 ^ var157)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == 527447488) {
                                    var157 = 1715709598 ^ var157;
                                    Clicker.ClickPatternScheduler var26 = this;
                                    long var59 = par0;
                                    Clicker.ClickPatternScheduler var101 = this;
                                    Clicker.ClickPatternScheduler var124 = this;
                                    double var138 = 2500.0;
                                    double var151 = 5000.0;
                                    double var125 = var124.m175(var138, var151);
                                    long var102 = var101.m174(var125);
                                    long var61 = m178(var59, var102);
                                    var26.f228 = var61;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == 762118451) {
                                        var157 = 92228240 ^ var157;
                                        Clicker.ClickPatternScheduler var27 = this;
                                        Clicker.ClickPatternScheduler var63 = this;
                                        double var84 = 120.0;
                                        double var127 = 180.0;
                                        double var64 = var63.m175(var84, var127);
                                        return var27.m174(var64);
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != 762118451) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (1533572455 ^ var157)) {
                                            int var175 = 1028382676 ^ var157;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == -1789009197
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (1908990521 ^ var157)) {
                                                var175 = 1751745694 ^ var157;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }
                                break label180;
                            }

                            var157 ^= 14889783;
                            long var30 = par0;
                            Clicker.ClickPatternScheduler var86 = this;
                            long var87 = var86.f227;
                            long var178;
                            int var32 = (var178 = var30 - var87) == 0L ? 0 : (var178 < 0L ? -1 : 1);
                            if (var32 >= (51197327 ^ var157)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != 409578616) {
                                    break label163;
                                }

                                var157 ^= 2724458;
                                Clicker.ClickPatternScheduler var33 = this;
                                Clicker.ClickPatternScheduler var66 = this;
                                double var89 = 10.5;
                                double var129 = 13.5;
                                double var67 = var66.m175(var89, var129);
                                var33.f226 = var67;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != 421871400) {
                                    break label180;
                                }

                                var157 = 1689520021 ^ var157;
                                Clicker.ClickPatternScheduler var34 = this;
                                long var69 = par0;
                                Clicker.ClickPatternScheduler var104 = this;
                                Clicker.ClickPatternScheduler var131 = this;
                                double var140 = 250.0;
                                double var153 = 600.0;
                                double var132 = var131.m175(var140, var153);
                                long var105 = var104.m174(var132);
                                long var71 = m178(var69, var105);
                                var34.f227 = var71;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != 1015350147) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != 1015350147) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != (1137130589 ^ var157));

                                    int var165 = 1471720253 ^ var157;
                                    throw new RuntimeException("double");
                                }

                                var157 = 1946500591 ^ var157;
                            } else {
                                var157 ^= 278439952;
                            }

                            Clicker.ClickPatternScheduler var35 = this;
                            double var73 = var35.f225;
                            Clicker.ClickPatternScheduler var107 = this;
                            double var108 = var107.f226;
                            Clicker.ClickPatternScheduler var142 = this;
                            double var143 = var142.f225;
                            double var110 = var108 - var143;
                            double var145 = 0.35;
                            double var112 = var110 * var145;
                            double var75 = var73 + var112;
                            var35.f225 = var75;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != -1666388744) {
                                break label180;
                            }

                            var157 ^= 1169614914;
                            Clicker.ClickPatternScheduler var36 = this;
                            double var37 = var36.f225;
                            Clicker.ClickPatternScheduler var91 = this;
                            double var114 = 0.94;
                            double var147 = 1.06;
                            double var92 = var91.m175(var114, var147);
                            double var39 = var37 * var92;
                            double var94 = 10.5;
                            double var134 = 13.5;
                            double var41 = m176(var39, var94, var134);
                            double var14 = var41;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == -1323585814) {
                                var157 = 612944263 ^ var157;
                                Clicker.ClickPatternScheduler var43 = this;
                                double var77 = var14;
                                return var43.m173(var77);
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != 1772714880) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (502234725 ^ var157)) {
                                int var167 = 637042935 ^ var157;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == -1526385919
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (1180230096 ^ var157)) {
                                    var167 = 449894019 ^ var157;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == -1323585814
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (716385189 ^ var157)) {
                                        var167 = 235051863 ^ var157;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != 409578616) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != (23737516 ^ var157));

                    int var166 = 1629356829 ^ var157;
                    throw new IllegalAccessException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != 527447488) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (664785570 ^ var157)) {
                        int var170 = 447192702 ^ var157;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == 421871400
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (594811351 ^ var157)) {
                            var170 = 2097036366 ^ var157;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == -1666388744
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (407505463 ^ var157)) {
                                var170 = 1788301822 ^ var157;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == 1723502403
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (1616092012 ^ var157)) {
                                    var170 = 1637682086 ^ var157;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == 110581171
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (215750360 ^ var157)) {
                                        var170 = 1906724025 ^ var157;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) != -2108772248) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (1149747264 ^ var157)) {
                    int var163 = 1810187577 ^ var157;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == -1424078856
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var157) == (1695340476 ^ var157)) {
                        var163 = 572727757 ^ var157;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        private long m172() {
            int var102;
            label179: {
                label164: {
                    var102 = 76020505 ^ 1603872772 ^ 589335314;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -1041055621) {
                        var102 = 361861348 ^ var102;
                        Clicker.ClickPatternScheduler var1 = this;
                        ButterflyPhase var7 = var1.f237;
                        if (var7 == null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 1836992347) {
                                var102 = 1735325221 ^ var102;
                                Clicker.ClickPatternScheduler var40 = this;
                                ButterflyPhase var66 = ButterflyPhase.FIRST;
                                var40.f237 = var66;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 1443493488) {
                                    var102 = 1782129137 ^ var102;
                                    Clicker.ClickPatternScheduler var41 = this;
                                    Clicker.ClickPatternScheduler var67 = this;
                                    double var82 = 65.0;
                                    double var92 = 105.0;
                                    double var68 = var67.m175(var82, var92);
                                    return var41.m174(var68);
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != 1443493488) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != (135750476 ^ var102));

                                int var121 = 1875361453 ^ var102;
                                throw new IOException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != 1836992347) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (2101225026 ^ var102)) {
                                    int var119 = 38928416 ^ var102;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -263832488
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (305077806 ^ var102)) {
                                        var119 = 381315234 ^ var102;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        label160:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var102)) {
                                case 75823336:
                                    var102 ^= 1940328288;
                                    break label160;
                                case 535236641:
                                default:
                                    break label164;
                                case 1556272093:
                                    break;
                                case 2015040524:
                                    break label160;
                            }
                        }

                        int[] var8 = new int[]{1, 2, 3}; // TODO: placeholder - Vineflower could not resugar the real $SwitchMap table for ButterflyPhase (3 constants)
                        Clicker.ClickPatternScheduler var2 = this;
                        ButterflyPhase var44 = var2.f237;
                        int var45 = var44.ordinal();
                        int var9 = var8[var45];
                        int var97 = var9 ^ var102;
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                            case 170990737:
                                var102 = m185(var102, 1896543536);
                                Clicker.ClickPatternScheduler var23 = this;
                                Random var24 = var23.f219;
                                double var25 = var24.nextDouble();
                                double var74 = 0.1;
                                double var123;
                                int var27 = (var123 = var25 - var74) == 0.0 ? 0 : (var123 < 0.0 ? -1 : 1);
                                if (var27 < (1862415035 ^ var102)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != 2014418395) {
                                        break label179;
                                    }

                                    var102 = 80709153 ^ var102;
                                    Clicker.ClickPatternScheduler var28 = this;
                                    ButterflyPhase var54 = ButterflyPhase.BOUNCE;
                                    var28.f237 = var54;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 1584243923) {
                                        var102 = 1821884978 ^ var102;
                                        Clicker.ClickPatternScheduler var29 = this;
                                        Clicker.ClickPatternScheduler var55 = this;
                                        double var76 = 6.0;
                                        double var86 = 12.0;
                                        double var56 = var55.m175(var76, var86);
                                        return var29.m174(var56);
                                    }
                                    break label164;
                                }

                                var102 = m185(var102, 1653441857);
                                Clicker.ClickPatternScheduler var32 = this;
                                ButterflyPhase var58 = ButterflyPhase.FIRST;
                                var32.f237 = var58;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 1820180432) {
                                    var102 = 1696445694 ^ var102;
                                    Clicker.ClickPatternScheduler var33 = this;
                                    Clicker.ClickPatternScheduler var59 = this;
                                    double var78 = 65.0;
                                    double var88 = 105.0;
                                    double var60 = var59.m175(var78, var88);
                                    return var33.m174(var60);
                                }
                                break;
                            case 170990739:
                                var102 = m185(var102, 1311321812);
                                Clicker.ClickPatternScheduler var10 = this;
                                Random var11 = var10.f219;
                                double var12 = var11.nextDouble();
                                double var3 = 0.08;
                                double var122;
                                int var14 = (var122 = var12 - var3) == 0.0 ? 0 : (var122 < 0.0 ? -1 : 1);
                                if (var14 < (1344399711 ^ var102)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != -2129704198) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != -2129704198) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != (770832268 ^ var102));

                                        int var109 = 1872498903 ^ var102;
                                        throw new IllegalAccessException("double");
                                    }

                                    var102 = 327388967 ^ var102;
                                    Clicker.ClickPatternScheduler var19 = this;
                                    ButterflyPhase var50 = ButterflyPhase.FIRST;
                                    var19.f237 = var50;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 487797698) {
                                        var102 = 360526921 ^ var102;
                                        Clicker.ClickPatternScheduler var20 = this;
                                        Clicker.ClickPatternScheduler var51 = this;
                                        double var72 = 65.0;
                                        double var84 = 105.0;
                                        double var52 = var51.m175(var72, var84);
                                        return var20.m174(var52);
                                    }
                                } else {
                                    var102 = m185(var102, 24079391);
                                    Clicker.ClickPatternScheduler var15 = this;
                                    ButterflyPhase var46 = ButterflyPhase.SECOND;
                                    var15.f237 = var46;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -1972098558) {
                                        var102 = 1557381841 ^ var102;
                                        Clicker.ClickPatternScheduler var16 = this;
                                        Clicker.ClickPatternScheduler var47 = this;
                                        double var70 = 28.0;
                                        double var5 = 42.0;
                                        double var48 = var47.m175(var70, var5);
                                        return var16.m174(var48);
                                    }
                                }
                                break label179;
                            default:
                                var102 = 740720971 ^ var102;
                                Clicker.ClickPatternScheduler var36 = this;
                                ButterflyPhase var62 = ButterflyPhase.FIRST;
                                var36.f237 = var62;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -1854786047) {
                                    var102 = 1460393585 ^ var102;
                                    Clicker.ClickPatternScheduler var37 = this;
                                    Clicker.ClickPatternScheduler var63 = this;
                                    double var80 = 65.0;
                                    double var90 = 105.0;
                                    double var64 = var63.m175(var80, var90);
                                    return var37.m174(var64);
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != -1854786047) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != (1966161910 ^ var102));

                                int var10000 = 1049490084 ^ var102;
                                throw new IOException("double");
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != 1820180432) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (990913715 ^ var102)) {
                            int var110 = 1007726478 ^ var102;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 1827290248
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (306805854 ^ var102)) {
                                var110 = 789830679 ^ var102;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -1041055621
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (717968970 ^ var102)) {
                                    var110 = 328714324 ^ var102;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != 1584243923) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != (1266404865 ^ var102));

                int var113 = 1952011376 ^ var102;
                throw new IllegalAccessException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != 2014418395) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (2142318734 ^ var102)) {
                    int var114 = 2143280709 ^ var102;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 130087419
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (1166853063 ^ var102)) {
                        var114 = 222924292 ^ var102;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -1972098558
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (2143742693 ^ var102)) {
                            var114 = 1206534196 ^ var102;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 487797698
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (554481262 ^ var102)) {
                                var114 = 608021667 ^ var102;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 986953024
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (231726210 ^ var102)) {
                                    var114 = 1684163789 ^ var102;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }

        private long m173(double par0) {
            int var20 = 244439346 ^ 2119685822 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1623972622) {
                var20 = 2016691145 ^ var20;
                long var3 = 1L;
                double var5 = 1.0E9;
                double var7 = 0.1;
                double var9 = par0;
                double var17 = Math.max(var7, var9);
                double var13 = var5 / var17;
                long var15 = Math.round(var13);
                return Math.max(var3, var15);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1623972622) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2016845856 ^ var20)) {
                    int var10000 = 1568744366 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1586903737
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2549230 ^ var20)) {
                        var10000 = 450476575 ^ var20;
                        throw new IOException();
                    }
                }
            }
        }

        private long m174(double par0) {
            int var16 = 398673632 ^ 2002454318 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 499537634) {
                var16 = 411398732 ^ var16;
                long var3 = 1L;
                double var5 = par0;
                double var7 = 1000000.0;
                double var11 = var5 * var7;
                long var13 = Math.round(var11);
                return Math.max(var3, var13);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 499537634) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1959753875 ^ var16)) {
                    int var10000 = 1804759381 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -638729086
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1207304333 ^ var16)) {
                        var10000 = 307465026 ^ var16;
                        throw new IOException();
                    }
                }
            }
        }

        private double m175(double par0, double par1) {
            int var29 = 880096553 ^ 1601537195 ^ 589335314;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1090638978) {
                var29 ^= 75500728;
                double var5 = par1;
                double var7 = par0;
                double var35;
                int var13 = (var35 = var5 - var7) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
                if (var13 > (1285568040 ^ var29)) {
                    var29 = m185(var29, 1367956556);
                    double var14 = par0;
                    Clicker.ClickPatternScheduler var20 = this;
                    Random var21 = var20.f219;
                    double var22 = var21.nextDouble();
                    double var9 = par1;
                    double var11 = par0;
                    double var26 = var9 - var11;
                    double var24 = var22 * var26;
                    return var14 + var24;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1694609730) {
                    var29 = 1993110179 ^ var29;
                    return par0;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1694609730) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (263615830 ^ var29)) {
                    int var10000 = 942164724 ^ var29;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -748542887
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1456246184 ^ var29)) {
                        var10000 = 1895324723 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1090638978
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (859317322 ^ var29)) {
                            var10000 = 1522963379 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -380939488
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (381629757 ^ var29)) {
                                var10000 = 1643077409 ^ var29;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        private static double m176(double par0, double par1, double par2) {
            int var17 = 1778971034 ^ 1446698143 ^ 1134794122;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -57817989) {
                var17 = 486376889 ^ var17;
                double var6 = par2;
                double var8 = par2;
                double var10 = par0;
                double var14 = Math.min(var8, var10);
                return Math.max(var6, var14);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 459401651) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1047127745 ^ var17)) {
                    int var10000 = 1629064326 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -57817989
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (878227831 ^ var17)) {
                        var10000 = 164786 ^ var17;
                        throw new IOException();
                    }
                }
            }
        }

        private static String m177(String par0) {
            int var7;
            label117: {
                var7 = 1225107833 ^ 311031003 ^ 1134794122;
                label97:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1048690368) {
                    var7 ^= 710696621;
                    String var1 = par0;
                    if (var1 == null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1818446807) {
                            break label117;
                        }

                        var7 ^= 1875278457;
                        String var19 = ywhytjpylx(m179(), var7);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -307271710) {
                            break label117;
                        }

                        var7 = 338508187 ^ var7;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var7) != 244864239) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var8) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var7)) {
                                case 1288088378:
                                    var7 = 970248339 ^ var7;
                                    break;
                                case 1985622482:
                                    var7 = 1049052110 ^ var7;
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -2107625565) {
                            break label117;
                        }

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                                case 62224905:
                                    return var19;
                                case 160644036:
                                    var7 = 1404198342 ^ var7;
                                    return var19;
                                case 520963395:
                                default:
                                    break label117;
                                case 1725648864:
                            }
                        }
                    }

                    label104:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                            case 29344210:
                                var7 ^= 1988382926;
                                break label104;
                            case 106417473:
                            default:
                                break label97;
                            case 1044925990:
                                break label104;
                            case 1963387731:
                        }
                    }

                    String var4 = par0;
                    Locale var2 = Locale.ROOT;
                    String var3 = var4.toLowerCase(var2);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 666776154) {
                        var7 = 1728683641 ^ var7;
                        return var3;
                    }
                    break label117;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1048690368) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1302508039 ^ var7));

                int var10000 = 206377915 ^ var7;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 536002961) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2123853752 ^ var7)) {
                    int var12 = 794341239 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1288088378
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (201436387 ^ var7)) {
                        var12 = 2114801699 ^ var7;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -307271710
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1515522972 ^ var7)) {
                            var12 = 568443557 ^ var7;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -2107625565
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (250571940 ^ var7)) {
                                var12 = 1150706588 ^ var7;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1818446807
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1355510285 ^ var7)) {
                                    var12 = 1365965941 ^ var7;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1985622482
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2099984092 ^ var7)) {
                                        var12 = 1285026404 ^ var7;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 666776154
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1099453137 ^ var7)) {
                                            var12 = 801897968 ^ var7;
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

        private static long m178(long par0, long par1) {
            int var27 = 1917520269 ^ 1998522246 ^ 1134794122;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 935123978) {
                var27 = 2116083154 ^ var27;
                long var4 = par1;
                long var6 = 0L;
                long var36;
                int var10 = (var36 = var4 - var6) == 0L ? 0 : (var36 < 0L ? -1 : 1);
                label47:
                if (var10 > (953632339 ^ var27)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -960875879) {
                        var27 ^= 1210780211;
                        long var11 = par0;
                        long var20 = Long.MAX_VALUE;
                        long var8 = par1;
                        long var22 = var20 - var8;
                        long var37;
                        int var13 = (var37 = var11 - var22) == 0L ? 0 : (var37 < 0L ? -1 : 1);
                        if (var13 <= (1895582816 ^ var27)) {
                            var27 = 972252007 ^ var27;
                            break label47;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -2015206653) {
                            var27 = 338565802 ^ var27;
                            return Long.MAX_VALUE;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -2015206653) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (524785580 ^ var27)) {
                            int var32 = 1403310960 ^ var27;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 647149139
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1923399583 ^ var27)) {
                                var32 = 41159511 ^ var27;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1215920186
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (303699779 ^ var27)) {
                                    var32 = 1634360807 ^ var27;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -960875879
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (617115055 ^ var27)) {
                                        var32 = 1798410533 ^ var27;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }
                } else {
                    var27 = m185(var27, 1910008148);
                }

                long var16 = par0;
                long var24 = par1;
                return var16 + var24;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 935123978) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (53726679 ^ var27));

                int var10000 = 1418874416 ^ var27;
                throw new RuntimeException("double");
            }
        }

        static {
            f241[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
            f241[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
            f241[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
            f241[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
            f241[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
            f241[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
            f241[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
            f241[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
            f241[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
            f241[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
            f241[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
            f241[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
            f241[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
            f241[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
            f241[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
            int var3 = new Random(7076606011385149436L).nextInt();
            f238 = -96239087 ^ var3;
        }

        public static String ywhytjpylx(byte[] par0, int par1) {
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
            String var29 = f240;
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

        private static byte[] m179() {
            return new byte[]{0, 0, 0, 6, 0, 0, 0, 0};
        }

        private static byte[] m180() {
            return new byte[]{0, 0, 0, 4, 0, 0, 0, 6};
        }

        private static byte[] m181() {
            return new byte[]{0, 0, 0, 6, 0, 0, 0, 10};
        }

        private static byte[] m182() {
            return new byte[]{0, 0, 0, 6, 0, 0, 0, 16};
        }

        private static byte[] m183() {
            return new byte[]{0, 0, 0, 9, 0, 0, 0, 22};
        }

        private static byte[] m184() {
            return new byte[]{
                49,
                91,
                55,
                93,
                50,
                66,
                51,
                90,
                55,
                83,
                49,
                89,
                53,
                93,
                55,
                69,
                52,
                89,
                57,
                83,
                50,
                92,
                53,
                90,
                48,
                70,
                56,
                94,
                50,
                83,
                53,
                89,
                56,
                83,
                53,
                89,
                54,
                67,
                51,
                71,
                48,
                93,
                57,
                71,
                49,
                81,
                57,
                70,
                48,
                67,
                50,
                69,
                51,
                87,
                49,
                65,
                57,
                85,
                48,
                91,
                50,
                72
            };
        }

        private static int m185(int par0, int par1) {
            return par0 ^ par1;
        }
    }
}
