package dev.tenacity.module.impl.combat;


import dev.tenacity.event.impl.player.AttackTargetEvent;
import dev.tenacity.utils.player.TargetUtils;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.module.Category;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.MovingObjectPosition;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class HitSelect extends Module {
    private static final double f1919 = 9.0;
    private static final int f1920 = 10;
    private static final int f1921 = 10;
    private static final int f1922 = 30;
    private static final int f1923 = 1;
    private static final int f1924 = 8;
    private static final int f1925 = 16;
    private static final int f1926 = 32;
    private NumberSetting f1927;
    private ModeSetting f1928;
    private NumberSetting f1929;
    private BooleanSetting f1930;
    private BooleanSetting f1931;
    private BooleanSetting f1932;
    private BooleanSetting f1933;
    private NumberSetting f1934;
    private NumberSetting f1935;
    private Map<Integer, HitSelect.TargetState> f1936;
    private EntityPlayer f1937;
    private int f1938;
    private boolean f1939;
    private boolean f1940;
    private int f1941;
    private boolean f1942;
    private int f1943;
    private AttackTargetEvent f1944;
    private EntityPlayer f1945;
    private static int f1946;
    private transient int f1947;
    private static String[] f1948 = new String[17];

    public HitSelect() {
        super("Hit Select", Category.COMBAT, "Filters unnecessary clicks.");
        int var92 = 2115800217 ^ 33531739;
        
        String var2 = "Hit Select";
        Category var3 = Category.COMBAT;
        String var4 = "Filters unnecessary clicks.";
        
        var92 = 2125383046 ^ var92;
        var92 = 2045010808 ^ 1751314986 ^ Integer.parseInt("281771798");
        this.f1947 = 1483367137 ^ f1946;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var92)) {
                case 20516370:
                    var92 ^= 782971488;
                case 1509065175:
                    var92 = 1133951019 ^ var92;
                    HitSelect var18 = this;
                    HashMap var21 = new HashMap();
                    var18.f1936 = var21;
                    var92 = 1412001820 ^ var92;
                    HitSelect var19 = this;
                    byte var22 = -1;
                    var19.f1941 = var22;
                    var92 = 1903147410 ^ var92;
                    HitSelect var20 = this;
                    byte var23 = 9;
                    Setting[] var24 = new Setting[var23];
                    byte var25 = 0;
                    HitSelect var5 = this;
                    String var7 = "Pause duration";
                    double var8 = 500.0;
                    double var11 = 500.0;
                    double var14 = 0.0;
                    double var16 = 50.0;
                    NumberSetting var6 = new NumberSetting(var7, var8, var11, var14, var16);
                    var5.f1927 = var6;
                    var24[var25] = var6;
                    byte var26 = 1;
                    HitSelect var34 = this;
                    String var50 = "Mode";
                    String var58 = "Burst";
                    byte var10 = 2;
                    String[] var69 = new String[var10];
                    byte var13 = 0;
                    String var77 = "Burst";
                    var69[var13] = var77;
                    byte var76 = 1;
                    String var78 = "Criticals";
                    var69[var76] = var78;
                    ModeSetting var42 = new ModeSetting(var50, var58, var69);
                    var34.f1928 = var42;
                    var24[var26] = var42;
                    byte var27 = 2;
                    HitSelect var35 = this;
                    String var51 = "Wait for first hit";
                    double var59 = 0.0;
                    double var70 = 500.0;
                    double var79 = 0.0;
                    double var85 = 50.0;
                    NumberSetting var43 = new NumberSetting(var51, var59, var70, var79, var85);
                    var35.f1929 = var43;
                    var24[var27] = var43;
                    byte var28 = 3;
                    HitSelect var36 = this;
                    String var52 = "Disable during knockback";
                    boolean var61 = false;
                    BooleanSetting var44 = new BooleanSetting(var52, var61);
                    var36.f1930 = var44;
                    var24[var28] = var44;
                    byte var29 = 4;
                    HitSelect var37 = this;
                    String var53 = "Only while damaged";
                    boolean var62 = false;
                    BooleanSetting var45 = new BooleanSetting(var53, var62);
                    var37.f1931 = var45;
                    var24[var29] = var45;
                    byte var30 = 5;
                    HitSelect var38 = this;
                    String var54 = "Use server attack time";
                    boolean var63 = false;
                    BooleanSetting var46 = new BooleanSetting(var54, var63);
                    var38.f1932 = var46;
                    var24[var30] = var46;
                    byte var31 = 6;
                    HitSelect var39 = this;
                    String var55 = "Fake swing";
                    boolean var64 = false;
                    BooleanSetting var47 = new BooleanSetting(var55, var64);
                    var39.f1933 = var47;
                    var24[var31] = var47;
                    byte var32 = 7;
                    HitSelect var40 = this;
                    String var56 = "In combat";
                    double var65 = 100.0;
                    double var72 = 100.0;
                    double var81 = 0.0;
                    double var87 = 1.0;
                    NumberSetting var48 = new NumberSetting(var56, var65, var72, var81, var87);
                    var40.f1934 = var48;
                    var24[var32] = var48;
                    byte var33 = 8;
                    HitSelect var41 = this;
                    String var57 = "Missed swings";
                    double var67 = 0.0;
                    double var74 = 100.0;
                    double var83 = 0.0;
                    double var89 = 1.0;
                    NumberSetting var49 = new NumberSetting(var57, var67, var74, var83, var89);
                    var41.f1935 = var49;
                    var24[var33] = var49;
                    var20.addSettings(var24);
                    var92 = 1532247555 ^ var92;
                    return;
                case 398890617:
                    break;
                case 1294203632:
                default:
                    throw new IOException();
            }
        }
    }

    @Override
    public String getSuffix() {
        int var6 = 650853276 ^ 353697962 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1344628318) {
            var6 = 1945756653 ^ var6;
            HitSelect var1 = this;
            ModeSetting var2 = var1.f1928;
            return var2.getMode();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1344628318) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (88289440 ^ var6)) {
                int var10000 = 947610620 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 806717129
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (33398572 ^ var6)) {
                    var10000 = 735115586 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    @Override
    public void onEnable() {
        int var7 = 2126883545 ^ 1504992096 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 178572762) {
            var7 ^= 1162465766;
            HitSelect var1 = this;
            byte var2 = (byte)(69027933 ^ var7);
            var1.f1943 = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 552223464) {
                var7 ^= 1717540690;
                HitSelect var3 = this;
                var3.m1907();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 303495291) {
                    var7 = 1011740097 ^ var7;
                    HitSelect var4 = this;
                    var4.onEnable();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -260467086) {
                        var7 = 299738169 ^ var7;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -260467086) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (906781277 ^ var7));

                    int var12 = 1540011560 ^ var7;
                    throw new IOException("double");
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 552223464) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1864448437 ^ var7)) {
                int var10000 = 429383896 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 303495291
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1291918020 ^ var7)) {
                    var10000 = 1660660281 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 178572762
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1059777713 ^ var7)) {
                        var10000 = 1339312861 ^ var7;
                        throw new IOException();
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var5 = 95167009 ^ 1082740675 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 402665217) {
            var5 = 608361620 ^ var5;
            HitSelect var1 = this;
            var1.m1907();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 974572448) {
                var5 ^= 1045866019;
                HitSelect var2 = this;
                var2.onDisable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -928777543) {
                    var5 = 1920880401 ^ var5;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -928777543) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (219001004 ^ var5)) {
                    int var8 = 777842519 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 974572448
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1155843068 ^ var5)) {
                        var8 = 2045332722 ^ var5;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1532068402
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1647864408 ^ var5)) {
                            var8 = 358635541 ^ var5;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 402665217) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (188859843 ^ var5));

            int var10000 = 482658957 ^ var5;
            throw new IOException("double");
        }
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        int var28 = 941017555 ^ 779352436 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -2113747669) {
            var28 ^= 1267375926;
            TickEvent var2 = par0;
            byte var5 = (byte)((var2.isPre()) ? 1 : 0);
            if (var5 == (1003145107 ^ var28)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -564773735) {
                    var28 = 1052690464 ^ var28;
                    return;
                }
            } else {
                var28 = 1467521441 ^ var28;
                HitSelect var6 = this;
                var6.m1906();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1704128915) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1704128915) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (941194480 ^ var28));

                    int var46 = 1117411233 ^ var28;
                    throw new IllegalAccessException("double");
                }

                var28 = 453202840 ^ var28;
                HitSelect var7 = this;
                byte var8 = (byte)((var7.m1887()) ? 1 : 0);
                if (var8 == (2008092074 ^ var28)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1115132589) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1115132589) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (871689507 ^ var28));

                        int var10000 = 994220865 ^ var28;
                        throw new IOException("double");
                    }

                    var28 = 555365844 ^ var28;
                    HitSelect var14 = this;
                    var14.m1907();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1252408334) {
                        var28 = 71175221 ^ var28;
                        return;
                    }
                } else {
                    var28 = 1024713496 ^ var28;
                    HitSelect var9 = this;
                    int var15 = var9.f1943;
                    byte var3 = (byte)(1252191923 ^ var28);
                    int var16 = var15 + var3;
                    var9.f1943 = var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1427600786) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1041440027) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1909157613 ^ var28)) {
                                int var43 = 2067419274 ^ var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1427600786
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1702372990 ^ var28)) {
                                    var43 = 1139192599 ^ var28;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1800822182
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1056601874 ^ var28)) {
                                        var43 = 502506575 ^ var28;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }

                    var28 = 2022375179 ^ var28;
                    HitSelect var10 = this;
                    var10.m1905();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1858040375) {
                        var28 ^= 623854703;
                        HitSelect var11 = this;
                        double var17 = 9.0;
                        byte var4 = (byte)(386356695 ^ var28);
                        EntityPlayer var19 = TargetUtils.findTarget(var17, (var4 != 0));
                        HitSelect var24 = this;
                        int var25 = var24.f1943;
                        var11.m1891(var19, var25);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1204113744) {
                            var28 ^= 308984258;
                            HitSelect var12 = this;
                            HitSelect var20 = this;
                            int var21 = var20.f1943;
                            var12.m1892(var21);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 728719520) {
                                var28 ^= 2069554569;
                                HitSelect var13 = this;
                                HitSelect var22 = this;
                                int var23 = var22.f1943;
                                var13.m1893(var23);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -239579925) {
                                    var28 = 435513918 ^ var28;
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -2113747669) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1066391569 ^ var28)) {
                int var35 = 1004674582 ^ var28;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -239579925
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (2075388015 ^ var28)) {
                    var35 = 1868697107 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 731938200
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (486861008 ^ var28)) {
                        var35 = 552159293 ^ var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1204113744
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1889800189 ^ var28)) {
                            var35 = 356471841 ^ var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -564773735
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (658968329 ^ var28)) {
                                var35 = 132336963 ^ var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 728719520
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1653050168 ^ var28)) {
                                    var35 = 2045968681 ^ var28;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1858040375
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1048218325 ^ var28)) {
                                        var35 = 63679320 ^ var28;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1252408334
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1479987017 ^ var28)) {
                                            var35 = 1071735017 ^ var28;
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
    }


    public void onAttackAttemptEvent(AttackTargetEvent par0) {
        int var102;
        label585: {
            label586: {
                label534: {
                    label533: {
                        label592: {
                            label530: {
                                label587: {
                                    label528: {
                                        label588: {
                                            label526: {
                                                label525: {
                                                    label524: {
                                                        label547: {
                                                            var102 = 1983286565 ^ 1552396217 ^ 1713727490;
                                                            label495:
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 1688360178
                                                                )
                                                             {
                                                                var102 = 476573419 ^ var102;
                                                                AttackTargetEvent var2 = par0;
                                                                byte var13 = (byte)((var2.isPost()) ? 1 : 0);
                                                                if (var13 != (1358144629 ^ var102)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        == -2019744854) {
                                                                        var102 = 432054636 ^ var102;
                                                                        AttackTargetEvent var14 = par0;
                                                                        HitSelect var3 = this;
                                                                        AttackTargetEvent var59 = var3.f1944;
                                                                        if (var14 == var59) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var102
                                                                                )
                                                                                != 1234708682) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var102
                                                                                            )
                                                                                            != 1234708682
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var102
                                                                                        )
                                                                                        != (591606056 ^ var102)
                                                                                );

                                                                                int var153 = 2134672747 ^ var102;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }

                                                                            var102 ^= 609146749;
                                                                            HitSelect var15 = this;
                                                                            EntityPlayer var16 = var15.f1945;
                                                                            if (var16 != null) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var102
                                                                                    )
                                                                                    != 1810797347) {
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var102
                                                                                                )
                                                                                                != 1810797347
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var102
                                                                                            )
                                                                                            != (110918621 ^ var102)
                                                                                    );

                                                                                    int var151 = 1697704564 ^ var102;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                }

                                                                                var102 = 1208436520 ^ var102;
                                                                                HitSelect var17 = this;
                                                                                HitSelect var60 = this;
                                                                                EntityPlayer var61 = var60.f1945;
                                                                                HitSelect var4 = this;
                                                                                int var77 = var4.f1943;
                                                                                var17.m1901(var61, var77);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var102
                                                                                    )
                                                                                    != 735357537) {
                                                                                    break label585;
                                                                                }

                                                                                var102 = 2030995260 ^ var102;
                                                                                break label533;
                                                                            } else {
                                                                                while (true) {
                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var102
                                                                                    )) {
                                                                                        case 13099565:
                                                                                        default:
                                                                                            break label586;
                                                                                        case 69446364:
                                                                                            var102 ^= 822722580;
                                                                                            break label533;
                                                                                        case 616885189:
                                                                                            break;
                                                                                        case 1471893713:
                                                                                            break label533;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var102
                                                                            )) {
                                                                                case 231903443:
                                                                                    var102 ^= 356980585;
                                                                                    break label533;
                                                                                case 1509944328:
                                                                                default:
                                                                                    break label528;
                                                                                case 1795341671:
                                                                                    break label533;
                                                                                case 2005607511:
                                                                            }
                                                                        }
                                                                    }
                                                                    break label524;
                                                                }

                                                                var102 = m1910(var102, 1267005215);
                                                                HitSelect var19 = this;
                                                                var19.m1906();
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    != -608527536) {
                                                                    break label547;
                                                                }

                                                                var102 = 275078745 ^ var102;
                                                                HitSelect var20 = this;
                                                                byte var21 = (byte)((var20.m1887()) ? 1 : 0);
                                                                if (var21 == (185732403 ^ var102)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        == 1485859224) {
                                                                        var102 = 1064446971 ^ var102;
                                                                        return;
                                                                    }
                                                                    break label530;
                                                                }

                                                                label520:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var102)) {
                                                                        case 91419264:
                                                                            var102 ^= 228415264;
                                                                        case 185656520:
                                                                            break label520;
                                                                        case 504834708:
                                                                            break;
                                                                        case 2098702966:
                                                                        default:
                                                                            break label524;
                                                                    }
                                                                }

                                                                HitSelect var22 = this;
                                                                AttackTargetEvent var62 = par0;
                                                                HitSelect.ClickType var23 = var22.m1888(var62);
                                                                HitSelect.ClickType var8 = var23;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    != 880464024) {
                                                                    break label525;
                                                                }

                                                                var102 = 1540640928 ^ var102;
                                                                HitSelect.ClickType var24 = var8;
                                                                HitSelect.ClickType var63 = HitSelect.ClickType.BLOCK_INTERACTION;
                                                                if (var24 == var63) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        == -354921062) {
                                                                        var102 = 1016988263 ^ var102;
                                                                        return;
                                                                    }
                                                                    break label526;
                                                                }

                                                                var102 = 1920552021 ^ var102;
                                                                HitSelect.ClickType var25 = var8;
                                                                HitSelect.ClickType var64 = HitSelect.ClickType.MISSED_SWING;
                                                                if (var25 == var64) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        != 2031236913) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var102
                                                                                    )
                                                                                    != 2031236913
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                                != (1316401886 ^ var102)
                                                                        );

                                                                        int var135 = 553449879 ^ var102;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    var102 = 1371018081 ^ var102;
                                                                    HitSelect var26 = this;
                                                                    NumberSetting var27 = var26.f1935;
                                                                    Double var28 = var27.getValue();
                                                                    double var29 = var28;
                                                                    double var78 = Math.random();
                                                                    double var6 = 100.0;
                                                                    double var80 = var78 * var6;
                                                                    byte var31 = (byte)((shouldCancel(var29, var80)) ? 1 : 0);
                                                                    if (var31 == (2124043655 ^ var102)) {
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var102
                                                                            )) {
                                                                                case 76563442:
                                                                                    break;
                                                                                case 88832815:
                                                                                    var102 = 1024547864 ^ var102;
                                                                                    return;
                                                                                case 1318658288:
                                                                                    return;
                                                                                case 1910147057:
                                                                                default:
                                                                                    break label534;
                                                                            }
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        == -187519941) {
                                                                        var102 = 1521803792 ^ var102;
                                                                        HitSelect var32 = this;
                                                                        AttackTargetEvent var65 = par0;
                                                                        var32.m1889(var65);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                            == 561364153) {
                                                                            var102 = 1738915336 ^ var102;
                                                                            return;
                                                                        }
                                                                        break label587;
                                                                    }
                                                                    break label525;
                                                                }

                                                                var102 = 2030986071 ^ var102;
                                                                AttackTargetEvent var33 = par0;
                                                                Entity var34 = var33.getTargetEntity();
                                                                double var66 = 9.0;
                                                                byte var5 = (byte)(1445733808 ^ var102);
                                                                EntityPlayer var35 = TargetUtils.asValidPlayer(
                                                                    var34, var66, (var5 != 0)
                                                                );
                                                                EntityPlayer var9 = var35;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    != -1319031414) {
                                                                    break label547;
                                                                }

                                                                var102 = 1180912953 ^ var102;
                                                                EntityPlayer var36 = var9;
                                                                if (var36 == null) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        == -2105850816) {
                                                                        var102 = 1048188138 ^ var102;
                                                                        return;
                                                                    }

                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                                != -2105850816
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                            != (1285712699 ^ var102)
                                                                    );

                                                                    int var131 = 906018423 ^ var102;
                                                                    throw new IllegalAccessException("double");
                                                                }

                                                                label512:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var102)) {
                                                                        case 261737160:
                                                                            var102 ^= 221171822;
                                                                            break label512;
                                                                        case 635742044:
                                                                        default:
                                                                            break label526;
                                                                        case 866953676:
                                                                            break label512;
                                                                        case 1581946951:
                                                                    }
                                                                }

                                                                HitSelect var37 = this;
                                                                EntityPlayer var68 = var9;
                                                                HitSelect var82 = this;
                                                                int var83 = var82.f1943;
                                                                var37.m1891(var68, var83);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    != -351418576) {
                                                                    break label588;
                                                                }

                                                                var102 = 1133553362 ^ var102;
                                                                HitSelect var38 = this;
                                                                EntityPlayer var69 = var9;
                                                                HitSelect var84 = this;
                                                                int var85 = var84.f1943;
                                                                HitSelect.TargetState var39 = var38.m1904(var69, var85);
                                                                HitSelect.TargetState var10 = var39;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    != -142020190) {
                                                                    break label528;
                                                                }

                                                                var102 = 1645522766 ^ var102;
                                                                HitSelect var40 = this;
                                                                HitSelect.TargetState var70 = var10;
                                                                HitSelect var86 = this;
                                                                int var87 = var86.f1943;
                                                                int var41 = var40.m1894(var70, var87);
                                                                int var11 = var41;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    != -416445487) {
                                                                    break label587;
                                                                }

                                                                byte var58;
                                                                label542: {
                                                                    var102 = 2102009261 ^ var102;
                                                                    int var42 = var11;
                                                                    byte var71 = (byte)(1102032086 ^ var102);
                                                                    int var43 = var42 & var71;
                                                                    if (var43 == (1102032087 ^ var102)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                            != 226322106) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var102
                                                                                        )
                                                                                        != 226322106
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var102
                                                                                    )
                                                                                    != (1800512488 ^ var102)
                                                                            );

                                                                            int var121 = 723579575 ^ var102;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var102 = 736338840 ^ var102;
                                                                        int var44 = var11;
                                                                        byte var72 = (byte)(1783369567 ^ var102);
                                                                        int var45 = var44 & var72;
                                                                        if (var45 == (1783369551 ^ var102)) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var102
                                                                                )
                                                                                != 1382054523) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var102
                                                                                            )
                                                                                            != 1382054523
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var102
                                                                                        )
                                                                                        != (2038280979 ^ var102)
                                                                                );

                                                                                int var120 = 176221995 ^ var102;
                                                                                throw new IOException("double");
                                                                            }

                                                                            var102 = 160752327 ^ var102;
                                                                            HitSelect var46 = this;
                                                                            HitSelect.TargetState var73 = var10;
                                                                            int var88 = var11;
                                                                            byte var94 = (byte)(-1675160985 ^ var102);
                                                                            int var89 = var88 & var94;
                                                                            HitSelect var95 = this;
                                                                            int var96 = var95.f1943;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var102
                                                                                )
                                                                                != 516385859) {
                                                                                break label495;
                                                                            }

                                                                            var102 = 1947928732 ^ var102;
                                                                            byte var47 = (byte)((var46.m1900(
                                                                                var73, var89, var96
                                                                            )) ? 1 : 0);


                                                                            if (var47 == (398714132 ^ var102)) {
                                                                                var102 = m1910(var102, 492286155);
                                                                                var58 = (byte)(177493471 ^ var102);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var102
                                                                                    )
                                                                                    != 1419947768) {
                                                                                    break label495;
                                                                                }

                                                                                var102 = 391554010 ^ var102;
                                                                                break label542;
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var102
                                                                                )
                                                                                != -1105254240) {
                                                                                break label547;
                                                                            }

                                                                            var102 = 1729007927 ^ var102;
                                                                        } else {
                                                                            var102 = 444693356 ^ var102;
                                                                        }
                                                                    } else {
                                                                        label426:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var102
                                                                            )) {
                                                                                case 256122703:
                                                                                    var102 ^= 828561652;
                                                                                case 328933004:
                                                                                    break label426;
                                                                                case 477940653:
                                                                                    break;
                                                                                case 690213199:
                                                                                default:
                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var102
                                                                                                )
                                                                                                != 538168056
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var102
                                                                                            )
                                                                                            != (1179888100 ^ var102)
                                                                                    );

                                                                                    int var122 = 599518679 ^ var102;
                                                                                    throw new RuntimeException("double");
                                                                            }
                                                                        }
                                                                    }

                                                                    var58 = (byte)(1892512802 ^ var102);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        != -2039766757) {
                                                                        break label530;
                                                                    }

                                                                    var102 = 616638209 ^ var102;

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var102)
                                                                            != 47691037) {
                                                                            throw null;
                                                                        }

                                                                        throw new IllegalAccessException();
                                                                    } catch (IllegalAccessException var101) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                            var102
                                                                        )) {
                                                                            case -1604151022:
                                                                                var102 = 996907773 ^ var102;
                                                                                break;
                                                                            case 229803760:
                                                                                var102 = m1910(var102, 1859229953);
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        != 2067681019) {
                                                                        break label525;
                                                                    }

                                                                    label477:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var102
                                                                        )) {
                                                                            case 131692615:
                                                                                var102 ^= 1923432410;
                                                                                break label477;
                                                                            case 338414339:
                                                                            default:
                                                                                break label585;
                                                                            case 624003241:
                                                                                break label477;
                                                                            case 888270194:
                                                                        }
                                                                    }
                                                                }

                                                                byte var12 = var58;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    != -300437464) {
                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                                != 856657952
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                            == (990222088 ^ var102)) {
                                                                            int var127 = 367269021 ^ var102;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var102
                                                                                    )
                                                                                    == -300437464
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var102
                                                                                    )
                                                                                    == (2088160995 ^ var102)) {
                                                                                var127 = 486806465 ^ var102;
                                                                                throw new IOException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                var102 ^= 632533302;
                                                                byte var48 = var12;
                                                                if (var48 == (946947891 ^ var102)) {
                                                                    var102 = 1108227233 ^ var102;
                                                                } else {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        != -1014351463) {
                                                                        break label525;
                                                                    }

                                                                    var102 = 570060584 ^ var102;
                                                                    HitSelect var49 = this;
                                                                    NumberSetting var50 = var49.f1934;
                                                                    Double var51 = var50.getValue();
                                                                    double var52 = var51;
                                                                    double var90 = Math.random();
                                                                    double var97 = 100.0;
                                                                    double var92 = var90 * var97;
                                                                    byte var54 = (byte)((shouldCancel(var52, var92)) ? 1 : 0);
                                                                    if (var54 != (428550171 ^ var102)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                            != -866565928) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var102
                                                                                        )
                                                                                        != -866565928
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var102
                                                                                    )
                                                                                    != (881945794 ^ var102)
                                                                            );

                                                                            int var123 = 821927696 ^ var102;
                                                                            throw new IOException("double");
                                                                        }

                                                                        var102 = 798848014 ^ var102;
                                                                        HitSelect var55 = this;
                                                                        AttackTargetEvent var74 = par0;
                                                                        var55.m1889(var74);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                            == -1330454359) {
                                                                            var102 = 1212670877 ^ var102;
                                                                            return;
                                                                        }
                                                                        break label534;
                                                                    }

                                                                    label467:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                            var102
                                                                        )) {
                                                                            case 25003071:
                                                                                var102 ^= 1676958601;
                                                                            case 577767006:
                                                                                break label467;
                                                                            case 1029352246:
                                                                                break;
                                                                            case 2007983717:
                                                                            default:
                                                                                break label592;
                                                                        }
                                                                    }
                                                                }

                                                                HitSelect var56 = this;
                                                                AttackTargetEvent var75 = par0;
                                                                var56.f1944 = var75;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    == -738485101) {
                                                                    var102 ^= 245483112;
                                                                    HitSelect var57 = this;
                                                                    EntityPlayer var76 = var9;
                                                                    var57.f1945 = var76;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        == -1493848109) {
                                                                        var102 = 1925138430 ^ var102;
                                                                        return;
                                                                    }
                                                                    break label592;
                                                                }
                                                                break label588;
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        != 516385859
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    == (283104881 ^ var102)) {
                                                                    int var10000 = 878950911 ^ var102;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                            == 1688360178
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                            == (1056930751 ^ var102)) {
                                                                        var10000 = 887278048 ^ var102;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                                == 1419947768
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                                == (98732815 ^ var102)) {
                                                                            var10000 = 2095877218 ^ var102;
                                                                            throw new IOException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    != -1319031414
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                == (740383533 ^ var102)) {
                                                                int var144 = 1621900848 ^ var102;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        == -1105254240
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        == (847580198 ^ var102)) {
                                                                    var144 = 1476358484 ^ var102;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                            == -608527536
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                            == (491772358 ^ var102)) {
                                                                        var144 = 1788130165 ^ var102;
                                                                        throw new RuntimeException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != -2019744854) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                            == (1928494140 ^ var102)) {
                                                            int var147 = 174473497 ^ var102;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 237520547
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    == (1433788231 ^ var102)) {
                                                                var147 = 1604495302 ^ var102;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != -1014351463) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                        == (1134203235 ^ var102)) {
                                                        int var137 = 655982279 ^ var102;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 2067681019
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                == (917196368 ^ var102)) {
                                                            var137 = 1724618468 ^ var102;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 880464024
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                    == (500313766 ^ var102)) {
                                                                var137 = 947465485 ^ var102;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        == -187519941
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                                        == (1259834455 ^ var102)) {
                                                                    var137 = 487891533 ^ var102;
                                                                    throw new IllegalAccessException();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != -354921062) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != (563126358 ^ var102));

                                            int var136 = 1371910529 ^ var102;
                                            throw new IllegalAccessException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != -351418576) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (1110246330 ^ var102)) {
                                                int var129 = 1465052527 ^ var102;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -738485101
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102)
                                                        == (1427271527 ^ var102)) {
                                                    var129 = 1941151578 ^ var102;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != -142020190) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != (1181174733 ^ var102));

                                    int var149 = 1095544992 ^ var102;
                                    throw new IllegalAccessException("double");
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != 561364153) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (401590930 ^ var102)) {
                                        int var132 = 1490780232 ^ var102;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -416445487
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (1409094967 ^ var102)) {
                                            var132 = 1079018565 ^ var102;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != 1485859224) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (163328946 ^ var102)) {
                                    int var141 = 855835378 ^ var102;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -2039766757
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (1551372048 ^ var102)) {
                                        var141 = 1692600519 ^ var102;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -1604151022
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (1123754088 ^ var102)) {
                                            var141 = 1738658151 ^ var102;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != -1493848109) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (78443058 ^ var102)) {
                                int var124 = 421298082 ^ var102;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -225575869
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (1620558271 ^ var102)) {
                                    var124 = 2005883583 ^ var102;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == 229803760
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == (1991226974 ^ var102)) {
                                        var124 = 725221852 ^ var102;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    HitSelect var18 = this;
                    var18.m1906();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) == -476015742) {
                        var102 = 1484155695 ^ var102;
                        return;
                    }
                    break label586;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != -1330454359) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != (808433818 ^ var102));

                int var134 = 1745308349 ^ var102;
                throw new IllegalAccessException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != -476015742) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != (183844857 ^ var102));

            int var152 = 1119687524 ^ var102;
            throw new IOException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != 735357537) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var102) != (1735127717 ^ var102));

        int var150 = 216720659 ^ var102;
        throw new IllegalAccessException("double");
    }

    static int msToTicks(double par0) {
        int var17 = 382379626 ^ 800547162 ^ 1045367523;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 966160024) {
            label131: {
                var17 = 681654240 ^ var17;
                double var2 = par0;
                double var4 = 0.0;
                double var30;
                int var6 = (var30 = var2 - var4) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
                if (var6 <= (798226995 ^ var17)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 2090848665) {
                        break label131;
                    }

                    var17 ^= 242196104;
                    byte var31 = (byte)(570188987 ^ var17);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 266544601) {
                        label97:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                case 31007446:
                                    var17 ^= 1692577472;
                                    break label97;
                                case 1088810351:
                                default:
                                    break label131;
                                case 1097805642:
                                    break;
                                case 2076461961:
                                    break label97;
                            }
                        }

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var17) != 99347792) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var18) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var17)) {
                                case -2125779823:
                                    var17 = 1022520063 ^ var17;
                                    break;
                                case 687231962:
                                    var17 = 1237697814 ^ var17;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1725463400) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1534901735) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (967641270 ^ var17)) {
                                        int var24 = 2041045428 ^ var17;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1725463400
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1155287305 ^ var17)) {
                                            var24 = 2030489062 ^ var17;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            var17 = m1910(var17, 944465710);
                            return var31;
                        }
                    }
                } else {
                    label123: {
                        label108:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                case 204381009:
                                    var17 ^= 658884065;
                                    break label108;
                                case 614615671:
                                    break;
                                case 1329347501:
                                default:
                                    break label123;
                                case 1570121861:
                                    break label108;
                            }
                        }

                        double var7 = par0;
                        double var14 = 50.0;
                        double var9 = var7 / var14;
                        double var11 = Math.ceil(var9);
                        int var13 = (int)var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1186070160) {
                            var17 = 1011242897 ^ var17;
                            return var13;
                        }
                        break label131;
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 266544601) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1142971627 ^ var17));

                int var23 = 159759318 ^ var17;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 687231962) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (962252936 ^ var17)) {
                    int var26 = 523881070 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -2125779823
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1164038067 ^ var17)) {
                        var26 = 1786018658 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1186070160
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (526452359 ^ var17)) {
                            var26 = 410926219 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 2090848665
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (649751871 ^ var17)) {
                                var26 = 930837937 ^ var17;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 966160024) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (825817748 ^ var17));

            int var10000 = 1807620338 ^ var17;
            throw new IOException("double");
        }
    }

    static boolean shouldCancel(double par0, double par1) {
        int var23;
        label148: {
            var23 = 983634840 ^ 2145462769 ^ 1045367523;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -663124909) {
                var23 ^= 845214024;
                double var4 = par0;
                double var6 = 0.0;
                double var42;
                int var8 = (var42 = var4 - var6) == 0.0 ? 0 : (var42 < 0.0 ? -1 : 1);
                if (var8 <= (1232060866 ^ var23)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1266552338) {
                        var23 = 2113891585 ^ var23;
                        return (((byte)(881896643 ^ var23)) != 0);
                    }
                } else {
                    label138:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                            case 239652360:
                                var23 ^= 890509851;
                            case 996845793:
                                double var10 = par0;
                                double var18 = 100.0;
                                double var43;
                                int var12 = (var43 = var10 - var18) == 0.0 ? 0 : (var43 < 0.0 ? -1 : 1);
                                if (var12 >= (2088491993 ^ var23)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -471933237) {
                                        var23 = 1631558646 ^ var23;
                                        return (((byte)(491012142 ^ var23)) != 0);
                                    }
                                    break label148;
                                }

                                var23 = m1910(var23, 772645534);
                                double var14 = par1;
                                double var20 = par0;
                                double var44;
                                int var16 = (var44 = var14 - var20) == 0.0 ? 0 : (var44 < 0.0 ? -1 : 1);
                                if (var16 >= (1383496007 ^ var23)) {
                                    var23 ^= 463251551;
                                    byte var45 = (byte)(1240125720 ^ var23);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1331071170) {
                                        var23 = 1014815528 ^ var23;
                                        return (var45 != 0);
                                    }
                                    break label148;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1816933830) {
                                    var23 ^= 1754407647;
                                    byte var17 = (byte)(988044185 ^ var23);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -685581119) {
                                        var23 = 382686967 ^ var23;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var23) != 93537836) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var24) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var23)) {
                                                case -374674791:
                                                    var23 = m1910(var23, 1257008387);
                                                    break;
                                                case 1633184633:
                                                    var23 = m1910(var23, 1542602047);
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1094090109) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1094090109) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (881108305 ^ var23)
                                                );

                                                int var31 = 733928973 ^ var23;
                                                throw new RuntimeException("double");
                                            }

                                            var23 = m1910(var23, 38746720);
                                            return (var17 != 0);
                                        }
                                    }
                                }
                                break label138;
                            case 311106878:
                                break;
                            case 1979160070:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1633184633) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (1689908692 ^ var23));

                                int var10000 = 145872414 ^ var23;
                                throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1397730941) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (526401483 ^ var23)) {
                    int var36 = 1352181547 ^ var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -685581119
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (501185308 ^ var23)) {
                        var36 = 677501082 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -663124909
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1783476892 ^ var23)) {
                            var36 = 1974421959 ^ var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1266552338
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (95443882 ^ var23)) {
                                var36 = 77121946 ^ var23;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -374674791
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1993887869 ^ var23)) {
                                    var36 = 1754978475 ^ var23;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1816933830
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1735560593 ^ var23)) {
                                        var36 = 1921871065 ^ var23;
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
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1331071170) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1862933097 ^ var23)) {
                int var32 = 1174388539 ^ var23;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -471933237
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (733958108 ^ var23)) {
                    var32 = 212698149 ^ var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -366870152
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1835479241 ^ var23)) {
                        var32 = 1271476194 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1534761447
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1607218780 ^ var23)) {
                            var32 = 610913561 ^ var23;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }
    }

    static boolean isWindowActive(int par0, int par1) {
        int var8 = 477634370 ^ 1597378306 ^ 1045367523;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -402074341) {
            label133: {
                var8 = 1399588334 ^ var8;
                int var2 = par0;
                if (var2 >= (778903373 ^ var8)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1936259689) {
                        break label133;
                    }

                    var8 = 1749595570 ^ var8;
                    int var4 = par1;
                    int var3 = par0;
                    if (var4 < var3) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 825055226) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 825055226) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1325575956 ^ var8));

                            int var16 = 438801691 ^ var8;
                            throw new IOException("double");
                        }

                        var8 = 1349550099 ^ var8;
                        byte var5 = (byte)(374680301 ^ var8);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1297524896) {
                            var8 = m1910(var8, 121210009);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var8) != 29524846) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var9) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var8)) {
                                    case -1956285528:
                                        var8 = m1910(var8, 1244519872);
                                        break;
                                    case 1807337201:
                                        var8 = 1983269739 ^ var8;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -636772950) {
                                var8 = m1910(var8, 686348386);
                                return (var5 != 0);
                            }
                        }
                        break label133;
                    }

                    var8 = 1653374335 ^ var8;
                } else {
                    label108:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var8)) {
                            case 166937288:
                                var8 ^= 180668621;
                                break label108;
                            case 262863335:
                                break;
                            case 336542293:
                                break label108;
                            case 2091877612:
                            default:
                                break label133;
                        }
                    }
                }

                byte var22 = (byte)(615110528 ^ var8);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 625916929) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 625916929) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (649137091 ^ var8)) {
                            int var20 = 1047012894 ^ var8;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1655873861
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1879920272 ^ var8)) {
                                var20 = 1474356531 ^ var8;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                var8 = 1459649623 ^ var8;
                return (var22 != 0);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -636772950) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1706697971 ^ var8)) {
                    int var17 = 393001861 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1297524896
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (31813067 ^ var8)) {
                        var17 = 1992772640 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1936259689
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1240741091 ^ var8)) {
                            var17 = 398793614 ^ var8;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1807337201) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1344936129 ^ var8)) {
                    int var10000 = 773252673 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -402074341
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1647522636 ^ var8)) {
                        var10000 = 286069322 ^ var8;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    static boolean isCooldownActive(int par0, int par1, int par2) {
        int var11;
        label113: {
            label120: {
                var11 = 794312404 ^ 1439410855 ^ 1045367523;
                label110:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 652539010) {
                    var11 ^= 1872099902;
                    int var3 = par0;
                    if (var3 >= (726230190 ^ var11)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1514874225) {
                            break label120;
                        }

                        var11 ^= 300226644;
                        int var5 = par1;
                        int var4 = par0;
                        int var6 = var5 - var4;
                        int var8 = par2;
                        if (var6 < var8) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -714872879) {
                                var11 ^= 1736089036;
                                byte var7 = (byte)(1574363447 ^ var11);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -289994318) {
                                    var11 = m1910(var11, 999992482);

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var11) != 104050690) {
                                            throw null;
                                        }

                                        throw new IllegalAccessException();
                                    } catch (IllegalAccessException var12) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var11)) {
                                            case 35156377:
                                                var11 = 1704854099 ^ var11;
                                                break;
                                            case 845311139:
                                                var11 = 596722164 ^ var11;
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 786981634) {
                                        var11 = 1011153285 ^ var11;
                                        return (var7 != 0);
                                    }
                                    break label113;
                                }
                                break label120;
                            }
                            break label110;
                        }

                        label100:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                                case 28182664:
                                    var11 ^= 1543638104;
                                case 371587701:
                                    break label100;
                                case 438751627:
                                    break;
                                case 487666359:
                                default:
                                    break label113;
                            }
                        }
                    } else {
                        var11 ^= 1306989580;
                    }

                    byte var22 = (byte)(1722708130 ^ var11);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 896763155) {
                        var11 = 523732295 ^ var11;
                        return (var22 != 0);
                    }
                    break label120;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 652539010) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1427012837 ^ var11)) {
                        int var10000 = 131597798 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -714872879
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (526565721 ^ var11)) {
                            var10000 = 58023520 ^ var11;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1514874225) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1368501540 ^ var11)) {
                    int var18 = 2116031243 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 896763155
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1168153844 ^ var11)) {
                        var18 = 2071425254 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -858804437
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (315328748 ^ var11)) {
                            var18 = 1965593638 ^ var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -289994318
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1792977250 ^ var11)) {
                                var18 = 1048167431 ^ var11;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 786981634) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (831173630 ^ var11));

        int var17 = 1628551416 ^ var11;
        throw new IOException("double");
    }

    private boolean m1887() {
        int var11;
        label138: {
            var11 = 593489141 ^ 386761754 ^ 1713727490;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1816656022) {
                var11 ^= 1884430964;
                Minecraft var1 = mc;
                WorldClient var2 = var1.theWorld;
                if (var2 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 287904969) {
                        break label138;
                    }

                    var11 = 1156398320 ^ var11;
                    Minecraft var3 = mc;
                    EntityPlayerSP var4 = var3.thePlayer;
                    if (var4 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 910226251) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 910226251) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (694677962 ^ var11));

                            int var21 = 2137912720 ^ var11;
                            throw new IOException("double");
                        }

                        var11 = 808346960 ^ var11;
                        Minecraft var5 = mc;
                        EntityPlayerSP var6 = var5.thePlayer;
                        byte var7 = (byte)((var6.isDead) ? 1 : 0);
                        if (var7 == (1457945401 ^ var11)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1221338678) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1221338678) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1904471615 ^ var11));

                                int var20 = 443133568 ^ var11;
                                throw new RuntimeException("double");
                            }

                            var11 = 366516462 ^ var11;
                            byte var8 = (byte)(1128195030 ^ var11);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 435625658) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 435625658) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1849627688 ^ var11));

                                int var19 = 731557285 ^ var11;
                                throw new IllegalAccessException("double");
                            }

                            var11 = m1910(var11, 430258560);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var11) != 260943251) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var12) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var11)) {
                                    case -1650951807:
                                        var11 = 1253785322 ^ var11;
                                        break;
                                    case -723594566:
                                        var11 = m1910(var11, 596896653);
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -935227693) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -935227693) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1086163553 ^ var11));

                                    int var10000 = 1831415213 ^ var11;
                                    throw new IOException("double");
                                }

                                var11 = 1819198231 ^ var11;
                                return (var8 != 0);
                            }
                        }

                        label131:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                                case 140433496:
                                    var11 ^= 1256124600;
                                    break label131;
                                case 536586238:
                                    break;
                                case 1944399904:
                                    break label131;
                                case 2060531517:
                                default:
                                    break label138;
                            }
                        }
                    } else {
                        var11 = m1910(var11, 2062587368);
                    }
                } else {
                    var11 ^= 1042131224;
                }

                byte var27 = (byte)(473467777 ^ var11);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -507225080) {
                    var11 = 157186380 ^ var11;
                    return (var27 != 0);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1816656022) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1012844365 ^ var11)) {
                    int var25 = 577206075 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -507225080
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1547423748 ^ var11)) {
                        var25 = 746654208 ^ var11;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1650951807) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1695222264 ^ var11)) {
                int var22 = 8562740 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 287904969
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (288007148 ^ var11)) {
                    var22 = 2008724752 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -723594566
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (474437997 ^ var11)) {
                        var22 = 1037055578 ^ var11;
                        throw new IOException();
                    }
                }
            }
        }
    }

    private HitSelect.ClickType m1888(AttackTargetEvent par0) {
        int var21 = 449785297 ^ 916589058 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1380089482) {
            var21 ^= 324069388;
            AttackTargetEvent var2 = par0;
            MovingObjectPosition var6 = var2.getHitResult();
            MovingObjectPosition var5 = var6;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -926597398) {
                label159: {
                    var21 = 198769880 ^ var21;
                    AttackTargetEvent var7 = par0;
                    AttackTargetEvent.Source var8 = var7.getSource();
                    AttackTargetEvent.Source var3 = AttackTargetEvent.Source.CLICK;
                    if (var8 == var3) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1778198486) {
                            break label159;
                        }

                        var21 ^= 1659307614;
                        MovingObjectPosition var9 = var5;
                        if (var9 != null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -2126845223) {
                                break label159;
                            }

                            var21 = 1916205240 ^ var21;
                            MovingObjectPosition var10 = var5;
                            MovingObjectPosition.MovingObjectType var11 = var10.typeOfHit;
                            MovingObjectPosition.MovingObjectType var17 = MovingObjectPosition.MovingObjectType.BLOCK;
                            if (var11 == var17) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 277688090) {
                                    var21 = 1519639882 ^ var21;
                                    return HitSelect.ClickType.BLOCK_INTERACTION;
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 277688090) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1986870305 ^ var21)) {
                                        int var32 = 1418964803 ^ var21;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1074891809
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1099454934 ^ var21)) {
                                            var32 = 9034587 ^ var21;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            var21 = m1910(var21, 472273990);
                        } else {
                            var21 ^= 1846586622;
                        }
                    } else {
                        label145:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var21)) {
                                case 5563033:
                                    var21 ^= 217557664;
                                case 163826228:
                                    break label145;
                                case 723374860:
                                    break;
                                case 1412865670:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1005337272) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (537422562 ^ var21));

                                    int var34 = 1036651022 ^ var21;
                                    throw new IOException("double");
                            }
                        }
                    }

                    AttackTargetEvent var13 = par0;
                    Entity var14 = var13.getTargetEntity();
                    double var18 = 9.0;
                    byte var4 = (byte)(1580724644 ^ var21);
                    EntityPlayer var15 = TargetUtils.asValidPlayer(var14, var18, (var4 != 0));
                    if (var15 == null) {
                        var21 = 272687217 ^ var21;
                        HitSelect.ClickType var42 = HitSelect.ClickType.MISSED_SWING;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1941474978) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1941474978) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (1361546137 ^ var21));

                            int var41 = 1734164963 ^ var21;
                            throw new IOException("double");
                        }

                        var21 = 1718952016 ^ var21;
                        return var42;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -239104726) {
                        var21 ^= 1378963298;
                        HitSelect.ClickType var16 = HitSelect.ClickType.VALID_HIT;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1614149176) {
                            var21 = m1910(var21, 96932398);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var21) != 48707266) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var22) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var21)) {
                                    case 299707098:
                                        var21 = 1982637625 ^ var21;
                                        break;
                                    case 1309501256:
                                        var21 = 1037479819 ^ var21;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1598547183) {
                                var21 = m1910(var21, 471151334);
                                return var16;
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1778198486) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (777672177 ^ var21)) {
                        int var35 = 20620330 ^ var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1309501256
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (133449614 ^ var21)) {
                            var35 = 960337290 ^ var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -2126845223
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1452810808 ^ var21)) {
                                var35 = 1107177240 ^ var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1598547183
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (137054176 ^ var21)) {
                                    var35 = 1645243227 ^ var21;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -239104726
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (220154530 ^ var21)) {
                                        var35 = 932455347 ^ var21;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1614149176
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (221882804 ^ var21)) {
                                            var35 = 287392077 ^ var21;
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

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -926597398) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1777696184 ^ var21)) {
                int var10000 = 1287423346 ^ var21;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1380089482
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1986025289 ^ var21)) {
                    var10000 = 1121838263 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 299707098
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1515894219 ^ var21)) {
                        var10000 = 1723899739 ^ var21;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private void m1889(AttackTargetEvent par0) {
        int var12;
        label73: {
            var12 = 1261083828 ^ 1533961949 ^ 1713727490;
            label66:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1291021477) {
                var12 = 1691720621 ^ var12;
                HitSelect var2 = this;
                BooleanSetting var3 = var2.f1933;
                byte var4 = (byte)((var3.isEnabled()) ? 1 : 0);
                if (var4 != (313788870 ^ var12)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1784656336) {
                        break label73;
                    }

                    var12 = 760421275 ^ var12;
                    HitSelect var5 = this;
                    byte var6 = (byte)((var5.m1887()) ? 1 : 0);
                    if (var6 != (1072108125 ^ var12)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -13069591) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -13069591) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1410749968 ^ var12));

                            int var16 = 709885538 ^ var12;
                            throw new IllegalAccessException("double");
                        }

                        var12 = 931167698 ^ var12;
                        HitSelect var7 = this;
                        var7.m1890();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1127971960) {
                            break label66;
                        }

                        var12 = 1635495923 ^ var12;
                    } else {
                        var12 = m1910(var12, 1459343905);
                    }
                } else {
                    var12 ^= 2074659258;
                }

                AttackTargetEvent var8 = par0;
                var8.cancel();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1223033827) {
                    var12 = 216108378 ^ var12;
                    return;
                }
                break label73;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1127971960) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (708592049 ^ var12)) {
                    int var10000 = 468822640 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1291021477
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1003330268 ^ var12)) {
                        var10000 = 1553645189 ^ var12;
                        throw new IOException();
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1784656336) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1529673411 ^ var12)) {
                int var17 = 1004224756 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1223033827
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (313477426 ^ var12)) {
                    var17 = 1091454105 ^ var12;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    private void m1890() {
        int var49 = 303345160 ^ 399085590 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 532852963) {
            label339: {
                label301: {
                    label300: {
                        label299: {
                            label298: {
                                label312: {
                                    var49 = 1046428575 ^ var49;
                                    Minecraft var1 = mc;
                                    EntityPlayerSP var6 = var1.thePlayer;
                                    Potion var2 = Potion.digSpeed;
                                    byte var7 = (byte)((var6.isPotionActive(var2)) ? 1 : 0);
                                    int var26;
                                    if (var7 != (1571253635 ^ var49)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -314872806) {
                                            break label300;
                                        }

                                        var49 = 731468239 ^ var49;
                                        byte var25 = (byte)(1983790154 ^ var49);
                                        byte var35 = (byte)(1983790157 ^ var49);
                                        Minecraft var42 = mc;
                                        EntityPlayerSP var43 = var42.thePlayer;
                                        Potion var46 = Potion.digSpeed;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1309547933) {
                                            break label301;
                                        }

                                        var49 ^= 1382168381;
                                        PotionEffect var44 = var43.getActivePotionEffect(var46);
                                        int var45 = var44.getAmplifier();
                                        int var36 = var35 + var45;
                                        var26 = var25 - var36;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 585128841) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 585128841) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (387738911 ^ var49));

                                            int var66 = 755940817 ^ var49;
                                            throw new IllegalAccessException("double");
                                        }

                                        label293:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                                case 108163702:
                                                    var49 ^= 1290479727;
                                                    break label293;
                                                case 222898097:
                                                    break;
                                                case 573665956:
                                                default:
                                                    break label301;
                                                case 1447658129:
                                                    break label293;
                                            }
                                        }

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var49) != 182631613) {
                                                throw null;
                                            }

                                            throw new IllegalAccessException();
                                        } catch (IllegalAccessException var51) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var49)) {
                                                case -1063131320:
                                                    var49 = 2096373125 ^ var49;
                                                    break;
                                                case 1169758451:
                                                    var49 = m1910(var49, 207028850);
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 654379875) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 460688240) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (796453824 ^ var49)
                                                        )
                                                     {
                                                        int var64 = 1050691547 ^ var49;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 654379875
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                == (55456335 ^ var49)) {
                                                            var64 = 636149454 ^ var49;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        label286:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                                case 57812001:
                                                    var49 ^= 1589960642;
                                                    break label286;
                                                case 1417573129:
                                                default:
                                                    break label339;
                                                case 1555850843:
                                                    break;
                                                case 1636101607:
                                                    break label286;
                                            }
                                        }
                                    } else {
                                        var49 = 1801352489 ^ var49;
                                        Minecraft var8 = mc;
                                        EntityPlayerSP var9 = var8.thePlayer;
                                        Potion var27 = Potion.digSlowdown;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1211579055) {
                                            break label312;
                                        }

                                        var49 = 191117572 ^ var49;
                                        byte var10 = (byte)((var9.isPotionActive(var27)) ? 1 : 0);
                                        if (var10 != (1033707950 ^ var49)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -320270991) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -320270991) {
                                                    }
                                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (79783256 ^ var49));

                                                int var70 = 977569358 ^ var49;
                                                throw new RuntimeException("double");
                                            }

                                            var49 = 786002569 ^ var49;
                                            byte var24 = (byte)(323244833 ^ var49);
                                            byte var32 = (byte)(323244838 ^ var49);
                                            Minecraft var37 = mc;
                                            EntityPlayerSP var38 = var37.thePlayer;
                                            Potion var4 = Potion.digSlowdown;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1709008584) {
                                                break label299;
                                            }

                                            var49 = 107122960 ^ var49;
                                            PotionEffect var39 = var38.getActivePotionEffect(var4);
                                            int var40 = var39.getAmplifier();
                                            int var33 = var32 + var40;
                                            byte var41 = (byte)(354861621 ^ var49);
                                            int var34 = var33 * var41;
                                            var26 = var24 + var34;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1456074312) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1456074312) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (658108625 ^ var49)
                                                );

                                                int var69 = 1491907130 ^ var49;
                                                throw new RuntimeException("double");
                                            }

                                            var49 = m1910(var49, 1404664084);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var49) != 148192268) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var50) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var49)) {
                                                    case 460688240:
                                                        var49 = 2012190781 ^ var49;
                                                        break;
                                                    case 889051418:
                                                        var49 = 840864368 ^ var49;
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1542894949) {
                                                break label339;
                                            }

                                            var49 ^= 1319491581;
                                        } else {
                                            var49 = 15568145 ^ var49;
                                            var26 = (byte)(1030794425 ^ var49);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -343579143) {
                                                break label298;
                                            }

                                            var49 = 122966545 ^ var49;
                                        }
                                    }

                                    int var5 = var26;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -785910415) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -785910415) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (302011306 ^ var49));

                                        int var77 = 2070928266 ^ var49;
                                        throw new IllegalAccessException("double");
                                    }

                                    var49 = 826976139 ^ var49;
                                    Minecraft var11 = mc;
                                    EntityPlayerSP var12 = var11.thePlayer;
                                    byte var13 = (byte)((var12.isSwingInProgress) ? 1 : 0);
                                    if (var13 != (191781157 ^ var49)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1534249256) {
                                            break label312;
                                        }

                                        var49 = 928939429 ^ var49;
                                        Minecraft var14 = mc;
                                        EntityPlayerSP var15 = var14.thePlayer;
                                        int var16 = var15.swingProgressInt;
                                        int var28 = var5;
                                        byte var3 = (byte)(1009788034 ^ var49);
                                        int var29 = var28 / var3;
                                        if (var16 < var29) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -511630335) {
                                                break label300;
                                            }

                                            var49 = 941143222 ^ var49;
                                            Minecraft var17 = mc;
                                            EntityPlayerSP var18 = var17.thePlayer;
                                            int var19 = var18.swingProgressInt;
                                            if (var19 >= (69767222 ^ var49)) {
                                                var49 = 1516481774 ^ var49;
                                                return;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 558137776) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 558137776) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (526864429 ^ var49)
                                                );

                                                int var71 = 1053015297 ^ var49;
                                                throw new IllegalAccessException("double");
                                            }

                                            var49 = 1956499087 ^ var49;
                                        } else {
                                            label267:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                                    case 9243035:
                                                    default:
                                                        break label299;
                                                    case 77429384:
                                                        var49 ^= 1283815993;
                                                    case 977996863:
                                                        break label267;
                                                    case 1883283987:
                                                }
                                            }
                                        }
                                    } else {
                                        var49 = m1910(var49, 2077951900);
                                    }

                                    Minecraft var20 = mc;
                                    EntityPlayerSP var21 = var20.thePlayer;
                                    byte var30 = (byte)(-1890934458 ^ var49);
                                    var21.swingProgressInt = var30;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -2052393525) {
                                        var49 = 2106864803 ^ var49;
                                        Minecraft var22 = mc;
                                        EntityPlayerSP var23 = var22.thePlayer;
                                        byte var31 = (byte)(220293659 ^ var49);
                                        var23.isSwingInProgress = (var31 != 0);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1762349264) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1762349264) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (138110048 ^ var49));

                                            int var76 = 1622225894 ^ var49;
                                            throw new IOException("double");
                                        }

                                        var49 = 1399477954 ^ var49;
                                        return;
                                    }
                                    break label298;
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1534249256) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1074336286 ^ var49)) {
                                        int var81 = 1899329819 ^ var49;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1211579055
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (235328014 ^ var49)) {
                                            var81 = 268415032 ^ var49;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -343579143) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1459496401 ^ var49)) {
                                    int var78 = 1667714303 ^ var49;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -2052393525
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1281603711 ^ var49)) {
                                        var78 = 2090131741 ^ var49;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1169758451
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (239470574 ^ var49)) {
                                            var78 = 1451538117 ^ var49;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1063131320) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (392157391 ^ var49)) {
                                int var74 = 994813972 ^ var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1709008584
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (817622376 ^ var49)) {
                                    var74 = 116966010 ^ var49;
                                    throw new IOException();
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -314872806) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1714602268 ^ var49)) {
                            int var72 = 1174688395 ^ var49;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -511630335
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2028422268 ^ var49)) {
                                var72 = 598072067 ^ var49;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1309547933) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (434694793 ^ var49));

                int var67 = 1203877804 ^ var49;
                throw new IllegalAccessException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1542894949) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (2021256378 ^ var49));

            int var68 = 1241729309 ^ var49;
            throw new IOException("double");
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 532852963) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (615519380 ^ var49)) {
                    int var10000 = 1144676295 ^ var49;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 889051418
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1074875531 ^ var49)) {
                        var10000 = 761134309 ^ var49;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private void m1891(EntityPlayer par0, int par1) {
        int var32 = 1172665987 ^ 1459580140 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1443130517) {
            label264: {
                var32 = 1120072185 ^ var32;
                HitSelect var3 = this;
                EntityPlayer var4 = par0;
                byte var6 = (byte)((var3.m1902(var4)) ? 1 : 0);
                if (var6 != (939361172 ^ var32)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1075045215) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1075045215) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1543646395 ^ var32));

                        int var64 = 1826846927 ^ var32;
                        throw new IllegalAccessException("double");
                    }

                    var32 = 359195825 ^ var32;
                    EntityPlayer var7 = par0;
                    if (var7 == null) {
                        var32 = 2130656439 ^ var32;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 346765609) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 346765609) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1857891957 ^ var32));

                        int var63 = 1020609412 ^ var32;
                        throw new RuntimeException("double");
                    }

                    var32 = 724268955 ^ var32;
                    HitSelect var8 = this;
                    EntityPlayer var22 = par0;
                    var8.f1937 = var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1307608560) {
                        var32 = 32250682 ^ var32;
                        HitSelect var9 = this;
                        EntityPlayer var23 = par0;
                        int var5 = par1;
                        HitSelect.TargetState var10 = var9.m1904(var23, var5);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1116757024) {
                            var32 = 1412976662 ^ var32;
                            return;
                        }
                        break label264;
                    }
                } else {
                    label262: {
                        label265: {
                            var32 = m1910(var32, 658652859);
                            HitSelect var11 = this;
                            EntityPlayer var24 = par0;
                            var11.f1937 = var24;
                            label229:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -2046957192) {
                                var32 = 1019022492 ^ var32;
                                EntityPlayer var12 = par0;
                                if (var12 == null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1612025241) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1612025241) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (2117347664 ^ var32));

                                        int var51 = 1719661688 ^ var32;
                                        throw new IllegalAccessException("double");
                                    }

                                    var32 = 1677731883 ^ var32;
                                    HitSelect var21 = this;
                                    var21.m1903();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1075104962) {
                                        break label229;
                                    }

                                    label236:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                            case 193282452:
                                                var32 ^= 586953742;
                                                break label236;
                                            case 904161698:
                                                break;
                                            case 950766967:
                                            default:
                                                break label229;
                                            case 1981828486:
                                                break label236;
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var32) != 256711340) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var33) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var32)) {
                                            case -1474975839:
                                                var32 = m1910(var32, 1038351259);
                                                break;
                                            case 1475701939:
                                                var32 = m1910(var32, 1646256889);
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1191869304) {
                                        break label265;
                                    }

                                    var32 = 357645592 ^ var32;
                                } else {
                                    var32 = 1336712246 ^ var32;
                                    HitSelect var13 = this;
                                    byte var14 = (byte)((var13.f1940) ? 1 : 0);
                                    if (var14 == (1672359301 ^ var32)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 493972523) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 493972523) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1010042160 ^ var32));

                                            int var53 = 2064722841 ^ var32;
                                            throw new IllegalAccessException("double");
                                        }

                                        var32 = 1235318789 ^ var32;
                                        HitSelect var15 = this;
                                        byte var25 = (byte)(705648001 ^ var32);
                                        var15.f1940 = (var25 != 0);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1350216705) {
                                            break label262;
                                        }

                                        var32 = 560383279 ^ var32;
                                        HitSelect var16 = this;
                                        int var26 = par1;
                                        var16.f1941 = var26;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1531741560) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1531741560) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1353620924 ^ var32));

                                            int var52 = 304840564 ^ var32;
                                            throw new IOException("double");
                                        }

                                        var32 = 624693741 ^ var32;
                                        HitSelect var17 = this;
                                        byte var27 = (byte)(777355586 ^ var32);
                                        var17.f1942 = (var27 != 0);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1923877393) {
                                            break label264;
                                        }

                                        var32 = 870708021 ^ var32;
                                    } else {
                                        var32 = m1910(var32, 2115919858);
                                    }
                                }

                                EntityPlayer var18 = par0;
                                if (var18 == null) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                            case 159760502:
                                                var32 = 1558358300 ^ var32;
                                                return;
                                            case 1077234492:
                                                return;
                                            case 1760342864:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1475701939) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1312168819 ^ var32)
                                                );

                                                int var58 = 903811997 ^ var32;
                                                throw new IllegalAccessException("double");
                                            case 1824389435:
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -310144072) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -310144072) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (573498522 ^ var32));

                                    int var57 = 397183294 ^ var32;
                                    throw new RuntimeException("double");
                                }

                                var32 = 12303474 ^ var32;
                                HitSelect var19 = this;
                                EntityPlayer var28 = par0;
                                int var29 = par1;
                                HitSelect.TargetState var20 = var19.m1904(var28, var29);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -396464088) {
                                    var32 = 1549342062 ^ var32;
                                    return;
                                }
                                break label265;
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -2046957192) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1051494208 ^ var32)) {
                                    int var49 = 439332597 ^ var32;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1075104962
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1743922972 ^ var32)) {
                                        var49 = 1772872280 ^ var32;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1474975839) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1719284361 ^ var32)) {
                                int var54 = 1843963652 ^ var32;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1191869304
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (680686528 ^ var32)) {
                                    var54 = 1694312956 ^ var32;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -396464088
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (745709511 ^ var32)) {
                                        var54 = 1747600327 ^ var32;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1350216705) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (400453172 ^ var32)) {
                        int var59 = 1670168226 ^ var32;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1307608560
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (930672377 ^ var32)) {
                            var59 = 1489117841 ^ var32;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1116757024) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1040830497 ^ var32)) {
                    int var61 = 1219346290 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1923877393
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (655269739 ^ var32)) {
                        var61 = 1143243818 ^ var32;
                        throw new RuntimeException("double");
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -481108846) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (106966562 ^ var32)) {
                    int var10000 = 2003273002 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1443130517
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1234843858 ^ var32)) {
                        var10000 = 823222704 ^ var32;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    private void m1892(int par0) {
        int var43;
        label291: {
            label290: {
                label289: {
                    label288: {
                        label287: {
                            label286: {
                                var43 = 2063323181 ^ 512463119 ^ 1713727490;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 313084160) {
                                    var43 ^= 424371356;
                                    Minecraft var2 = mc;
                                    EntityPlayerSP var7 = var2.thePlayer;
                                    int var8 = var7.hurtTime;
                                    int var5 = var8;
                                    label284:
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -655200800) {
                                        var43 = 1519708909 ^ var43;
                                        int var9 = var5;
                                        HitSelect var3 = this;
                                        int var31 = var3.f1938;
                                        byte var10;
                                        if (var9 > var31) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 206912138) {
                                                break label291;
                                            }

                                            var43 = 1256535711 ^ var43;
                                            var10 = (byte)(191861199 ^ var43);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1534889584) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1534889584) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (1365169454 ^ var43)
                                                );

                                                int var49 = 1879837155 ^ var43;
                                                throw new IllegalAccessException("double");
                                            }

                                            label279:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                                    case 103293200:
                                                        var43 ^= 1883216401;
                                                        break label279;
                                                    case 150156119:
                                                        break;
                                                    case 383728639:
                                                        break label279;
                                                    case 1544494229:
                                                    default:
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -828270720
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var43)
                                                                != (1785493655 ^ var43)
                                                        );

                                                        int var10000 = 1376926625 ^ var43;
                                                        throw new IllegalAccessException("double");
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var43) != 250309712) {
                                                    throw null;
                                                }

                                                throw new IOException();
                                            } catch (IOException var42) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var43)) {
                                                    case -629121285:
                                                        var43 = m1910(var43, 1115715707);
                                                        break;
                                                    case 674388120:
                                                        var43 = m1910(var43, 1020672183);
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -830235359) {
                                                break label288;
                                            }

                                            var43 = m1910(var43, 550492579);
                                        } else {
                                            var43 = m1910(var43, 1386553062);
                                            var10 = (byte)(321894839 ^ var43);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1719808584) {
                                                break label286;
                                            }

                                            var43 = 170922928 ^ var43;
                                        }

                                        byte var6 = var10;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -922922952) {
                                            break label287;
                                        }

                                        var43 ^= 576272986;
                                        byte var11 = var6;
                                        if (var11 != (994480221 ^ var43)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -634092823) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -634092823) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43)
                                                        == (1998643838 ^ var43)) {
                                                        int var55 = 1314134125 ^ var43;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 674388120
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43)
                                                                == (301248344 ^ var43)) {
                                                            var55 = 189316950 ^ var43;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var43 ^= 1971028747;
                                            HitSelect var12 = this;
                                            byte var13 = (byte)((var12.f1940) ? 1 : 0);
                                            if (var13 != (1312625494 ^ var43)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1911069362) {
                                                    break label287;
                                                }

                                                var43 = 2127324515 ^ var43;
                                                HitSelect var14 = this;
                                                byte var15 = (byte)((var14.f1942) ? 1 : 0);
                                                if (var15 == (821130805 ^ var43)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -2020888151) {
                                                        break label290;
                                                    }

                                                    var43 = 1687611083 ^ var43;
                                                    HitSelect var16 = this;
                                                    byte var32 = (byte)(1416073471 ^ var43);
                                                    var16.f1942 = (var32 != 0);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1556314126) {
                                                        break label287;
                                                    }

                                                    var43 = 368932495 ^ var43;
                                                } else {
                                                    var43 = 1902874692 ^ var43;
                                                }
                                            } else {
                                                var43 = m1910(var43, 262665511);
                                            }

                                            HitSelect var17 = this;
                                            byte var33 = (byte)(1100670576 ^ var43);
                                            var17.f1939 = (var33 != 0);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 215430026) {
                                                break label291;
                                            }

                                            var43 = 1879677472 ^ var43;
                                            HitSelect var18 = this;
                                            EntityPlayer var19 = var18.f1937;
                                            if (var19 != null) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1935940983) {
                                                    break label284;
                                                }

                                                var43 = 80198385 ^ var43;
                                                HitSelect var20 = this;
                                                HitSelect var34 = this;
                                                EntityPlayer var35 = var34.f1937;
                                                int var4 = par0;
                                                HitSelect.TargetState var21 = var20.m1904(var35, var4);
                                                byte var36 = (byte)(894748321 ^ var43);
                                                boolean var22 = HitSelect.TargetState.access$002(var21, (var36 != 0));
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1431948031) {
                                                    break label289;
                                                }

                                                var43 ^= 1712310709;
                                            } else {
                                                var43 = m1910(var43, 1657303876);
                                            }
                                        } else {
                                            label269:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                                    case 47746290:
                                                        var43 ^= 1746771784;
                                                        break label269;
                                                    case 1557131944:
                                                    default:
                                                        break label288;
                                                    case 1924393628:
                                                        break label269;
                                                    case 2102532118:
                                                }
                                            }
                                        }

                                        HitSelect var23 = this;
                                        byte var24 = (byte)((var23.f1939) ? 1 : 0);
                                        if (var24 != (1398476565 ^ var43)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1697089366) {
                                                break label289;
                                            }

                                            var43 ^= 989641122;
                                            Minecraft var25 = mc;
                                            EntityPlayerSP var26 = var25.thePlayer;
                                            byte var27 = (byte)((var26.onGround) ? 1 : 0);
                                            if (var27 != (1772598967 ^ var43)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1295889851) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1295889851) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != (820047179 ^ var43)
                                                    );

                                                    int var59 = 871555063 ^ var43;
                                                    throw new IOException("double");
                                                }

                                                var43 = 1496382915 ^ var43;
                                                byte var28 = var6;
                                                if (var28 == (815221620 ^ var43)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -2068161631) {
                                                        break label290;
                                                    }

                                                    var43 = 1435898633 ^ var43;
                                                    HitSelect var29 = this;
                                                    byte var37 = (byte)(1694587005 ^ var43);
                                                    var29.f1939 = (var37 != 0);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 671794155) {
                                                        break label286;
                                                    }

                                                    var43 = 460888590 ^ var43;
                                                } else {
                                                    var43 = m1910(var43, 1324255495);
                                                }
                                            } else {
                                                label251:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var43)) {
                                                        case 213162917:
                                                            var43 ^= 400454852;
                                                            break label251;
                                                        case 930185527:
                                                        default:
                                                            break label287;
                                                        case 1200851556:
                                                            break label251;
                                                        case 1432181257:
                                                    }
                                                }
                                            }
                                        } else {
                                            var43 = m1910(var43, 757255526);
                                        }

                                        HitSelect var30 = this;
                                        int var38 = var5;
                                        var30.f1938 = var38;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -204598373) {
                                            var43 = 1739452547 ^ var43;
                                            return;
                                        }
                                        break label288;
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1935940983) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1707151180 ^ var43)) {
                                        int var50 = 391728817 ^ var43;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -655200800
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1568173317 ^ var43)) {
                                            var50 = 1104403378 ^ var43;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 313084160
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (382028189 ^ var43)) {
                                                var50 = 973912468 ^ var43;
                                                throw new IllegalAccessException();
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1719808584) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (299719125 ^ var43)) {
                                    int var67 = 1282387764 ^ var43;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 671794155
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1691255930 ^ var43)) {
                                        var67 = 696082057 ^ var43;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 1911069362) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (2099028454 ^ var43)) {
                                int var64 = 655362736 ^ var43;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1556314126
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (838273043 ^ var43)) {
                                    var64 = 1091676964 ^ var43;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -922922952
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1256733599 ^ var43)) {
                                        var64 = 209230576 ^ var43;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -204598373) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (754699790 ^ var43)) {
                            int var62 = 629625751 ^ var43;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -830235359
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1675420744 ^ var43)) {
                                var62 = 95718652 ^ var43;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -1697089366) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1590036653 ^ var43)) {
                        int var60 = 145300651 ^ var43;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -1431948031
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (1851354954 ^ var43)) {
                            var60 = 1481579176 ^ var43;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != -2020888151) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (465102132 ^ var43)) {
                    int var57 = 989975146 ^ var43;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == -2068161631
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (52855187 ^ var43)) {
                        var57 = 1945479119 ^ var43;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) != 206912138) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (373714980 ^ var43)) {
                int var53 = 1547789458 ^ var43;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == 215430026
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var43) == (265981507 ^ var43)) {
                    var53 = 1464596623 ^ var43;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    private void m1893(int par0) {
        int var51;
        label211: {
            label210: {
                label209: {
                    label221: {
                        var51 = 1096521559 ^ 1216219951 ^ 1713727490;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 2013766611) {
                            var51 = 22772924 ^ var51;
                            HitSelect var2 = this;
                            EntityPlayer var7 = var2.f1937;
                            if (var7 == null) {
                                var51 = 447944632 ^ var51;
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1927038515) {
                                break label221;
                            }

                            var51 = 1002691829 ^ var51;
                            HitSelect var8 = this;
                            BooleanSetting var9 = var8.f1932;
                            byte var10 = (byte)((var9.isEnabled()) ? 1 : 0);
                            if (var10 == (1436046387 ^ var51)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1396530790) {
                                    var51 = 561040205 ^ var51;
                                    return;
                                }
                            } else {
                                label219: {
                                    label205:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                                            case 98006714:
                                                var51 ^= 356789728;
                                            case 701360714:
                                                break label205;
                                            case 1471511708:
                                            default:
                                                break label219;
                                            case 1593292979:
                                        }
                                    }

                                    HitSelect var11 = this;
                                    HitSelect var3 = this;
                                    EntityPlayer var35 = var3.f1937;
                                    int var4 = par0;
                                    HitSelect.TargetState var12 = var11.m1904(var35, var4);
                                    HitSelect.TargetState var5 = var12;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 115592858) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 115592858) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (1622085863 ^ var51));

                                        int var64 = 1731873069 ^ var51;
                                        throw new RuntimeException("double");
                                    }

                                    var51 ^= 806275891;
                                    HitSelect var13 = this;
                                    EntityPlayer var14 = var13.f1937;
                                    int var15 = var14.hurtTime;
                                    int var6 = var15;
                                    label181:
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -2037016829) {
                                        var51 = 1645273053 ^ var51;
                                        HitSelect.TargetState var16 = var5;
                                        int var17 = HitSelect.TargetState.access$100(var16);
                                        if (var17 >= (314731837 ^ var51)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1777112600) {
                                                break label211;
                                            }

                                            var51 = 862252908 ^ var51;
                                            int var18 = par0;
                                            HitSelect.TargetState var36 = var5;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 221516425) {
                                                break label221;
                                            }

                                            var51 = 353224991 ^ var51;
                                            int var37 = HitSelect.TargetState.access$100(var36);
                                            int var19 = var18 - var37;
                                            byte var38 = (byte)(883641168 ^ var51);
                                            if (var19 > var38) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1520805263) {
                                                    break label181;
                                                }

                                                var51 ^= 1837716510;
                                                HitSelect.TargetState var20 = var5;
                                                byte var39 = (byte)(-1495408465 ^ var51);
                                                int var21 = HitSelect.TargetState.access$102(var20, var39);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -921634174) {
                                                    break label181;
                                                }

                                                var51 = 1582468049 ^ var51;
                                            } else {
                                                var51 = m1910(var51, 870047695);
                                            }
                                        } else {
                                            var51 ^= 364050876;
                                        }

                                        HitSelect.TargetState var22 = var5;
                                        int var23 = HitSelect.TargetState.access$100(var22);
                                        if (var23 >= (124818561 ^ var51)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 998548488) {
                                                break label210;
                                            }

                                            var51 ^= 1946106488;
                                            int var24 = var6;
                                            HitSelect.TargetState var40 = var5;
                                            int var41 = HitSelect.TargetState.access$200(var40);
                                            if (var24 > var41) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1535281205) {
                                                    break label210;
                                                }

                                                var51 ^= 213013531;
                                                HitSelect.TargetState var25 = var5;
                                                byte var42 = (byte)(-2017327843 ^ var51);
                                                int var26 = HitSelect.TargetState.access$102(var25, var42);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1041246445) {
                                                    break label209;
                                                }

                                                var51 ^= 1148767615;
                                                HitSelect.TargetState var27 = var5;
                                                int var43 = par0;
                                                int var28 = HitSelect.TargetState.access$302(var27, var43);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -500581143) {
                                                    break label211;
                                                }

                                                var51 = 1454775931 ^ var51;
                                                HitSelect.TargetState var29 = var5;
                                                byte var44 = (byte)(1794320878 ^ var51);
                                                int var30 = HitSelect.TargetState.access$402(var29, var44);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1469665075) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1469665075) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (8403517 ^ var51)
                                                    );

                                                    int var10000 = 445442964 ^ var51;
                                                    throw new IOException("double");
                                                }

                                                var51 = 1520454988 ^ var51;
                                                HitSelect.TargetState var31 = var5;
                                                int var45 = par0;
                                                int var32 = HitSelect.TargetState.access$502(var31, var45);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -2103761583) {
                                                    break label181;
                                                }

                                                var51 = 1783025757 ^ var51;
                                            } else {
                                                label194:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                                                        case 30807949:
                                                            var51 ^= 781851150;
                                                        case 312118203:
                                                            break label194;
                                                        case 1524142516:
                                                            break;
                                                        case 1650154647:
                                                        default:
                                                            break label211;
                                                    }
                                                }
                                            }
                                        } else {
                                            var51 = m1910(var51, 1566908534);
                                        }

                                        HitSelect.TargetState var33 = var5;
                                        int var46 = var6;
                                        int var34 = HitSelect.TargetState.access$202(var33, var46);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -793925702) {
                                            var51 = 269665116 ^ var51;
                                            return;
                                        }
                                        break label209;
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 2013766611) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (682020311 ^ var51)) {
                                int var65 = 1363279063 ^ var51;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1520805263
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (240504145 ^ var51)) {
                                    var65 = 1685827536 ^ var51;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1396530790
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1963299000 ^ var51)) {
                                        var65 = 2085169542 ^ var51;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -2037016829
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1764997498 ^ var51)) {
                                            var65 = 1003675989 ^ var51;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -2103761583
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1482629663 ^ var51)) {
                                                var65 = 1809447361 ^ var51;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -921634174
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1345899021 ^ var51)
                                                    )
                                                 {
                                                    var65 = 948654056 ^ var51;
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
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1927038515) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1195852936 ^ var51)) {
                            int var71 = 906935375 ^ var51;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 221516425
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (2141723421 ^ var51)) {
                                var71 = 2061472061 ^ var51;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1041246445) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (100709345 ^ var51)) {
                        int var62 = 304856429 ^ var51;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -793925702
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1552936348 ^ var51)) {
                            var62 = 852672598 ^ var51;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1535281205) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1051013331 ^ var51)) {
                    int var59 = 136834856 ^ var51;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1346092378
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1561578097 ^ var51)) {
                        var59 = 1586550159 ^ var51;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 998548488
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (50805937 ^ var51)) {
                            var59 = 297351129 ^ var51;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -500581143) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1676601570 ^ var51)) {
                int var56 = 1330558858 ^ var51;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1488651277
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1214148085 ^ var51)) {
                    var56 = 80720036 ^ var51;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1777112600
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (999735492 ^ var51)) {
                        var56 = 563150559 ^ var51;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    private int m1894(HitSelect.TargetState par0, int par1) {
        int var33;
        label225: {
            label224: {
                var33 = 1288347224 ^ 1182168458 ^ 1713727490;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1691098755) {
                    var33 ^= 1643171417;
                    HitSelect var3 = this;
                    EntityPlayer var8 = var3.f1937;
                    if (var8 == null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1800039496) {
                            var33 = 645112621 ^ var33;
                            return (byte)(723185316 ^ var33);
                        }
                    } else {
                        label235: {
                            label220:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                    case 167512912:
                                        var33 ^= 292806938;
                                        break label220;
                                    case 293888576:
                                        break;
                                    case 786640143:
                                    default:
                                        break label224;
                                    case 2102651262:
                                        break label220;
                                }
                            }

                            HitSelect var10 = this;
                            BooleanSetting var11 = var10.f1930;
                            byte var12 = (byte)((var11.isEnabled()) ? 1 : 0);
                            if (var12 == (471510163 ^ var33)) {
                                var33 ^= 644034608;
                            } else {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -522885992) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -522885992) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (367227934 ^ var33));

                                    int var40 = 1119523685 ^ var33;
                                    throw new IllegalAccessException("double");
                                }

                                var33 ^= 997727275;
                                HitSelect var13 = this;
                                byte var14 = (byte)((var13.m1899()) ? 1 : 0);
                                if (var14 != (660779192 ^ var33)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 991266241) {
                                        var33 = 1520245325 ^ var33;
                                        return (byte)(2113907445 ^ var33);
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 991266241) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1217720788 ^ var33));

                                    int var10000 = 1573519628 ^ var33;
                                    throw new IllegalAccessException("double");
                                }

                                label211:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                        case 206508294:
                                            var33 ^= 488320027;
                                            break label211;
                                        case 598029741:
                                        default:
                                            break label225;
                                        case 1464820361:
                                            break label211;
                                        case 1906015903:
                                    }
                                }
                            }

                            HitSelect var16 = this;
                            int var4 = par1;
                            byte var17 = (byte)((var16.m1897(var4)) ? 1 : 0);
                            byte var25;
                            if (var17 != (981048483 ^ var33)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -741546727) {
                                    break label224;
                                }

                                var33 ^= 1670244436;
                                var25 = (byte)(1509192950 ^ var33);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -811358278) {
                                    break label235;
                                }

                                label186:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                        case 239729514:
                                            var33 ^= 641754429;
                                        case 46698513:
                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var33) != 124558787) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var34) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var33)) {
                                                    case -920795837:
                                                        var33 = m1910(var33, 299951841);
                                                        break;
                                                    case -39809453:
                                                        var33 ^= 393695107;
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1176171083) {
                                                break label224;
                                            }

                                            var33 = m1910(var33, 1344908567);
                                            break label186;
                                        case 786583199:
                                        default:
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -39809453) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1936959348 ^ var33));

                                            int var41 = 1979176992 ^ var33;
                                            throw new IOException("double");
                                        case 1084262136:
                                    }
                                }
                            } else {
                                label198:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                        case 21734658:
                                            var33 ^= 694205926;
                                            break label198;
                                        case 956077217:
                                        default:
                                            break label235;
                                        case 1065071331:
                                            break label198;
                                        case 1574875309:
                                    }
                                }

                                var25 = (byte)(320414021 ^ var33);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1731655128) {
                                    break label235;
                                }

                                var33 ^= 737399323;
                            }

                            byte var7 = var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -950560015) {
                                break label224;
                            }

                            var33 ^= 1353227872;
                            byte var18 = var7;
                            HitSelect var26 = this;
                            HitSelect.TargetState var5 = par0;
                            int var6 = par1;
                            int var27 = var26.m1895(var5, var6);
                            int var19 = var18 | var27;
                            int var30 = var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1108568563) {
                                var33 ^= 1086096677;
                                HitSelect var20 = this;
                                HitSelect.TargetState var28 = par0;
                                byte var21 = (byte)((var20.m1896(var28)) ? 1 : 0);
                                if (var21 == (687794203 ^ var33)) {
                                    var33 = 889427066 ^ var33;
                                    return var30;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1207386329) {
                                    var33 = 109692158 ^ var33;
                                    int var22 = var30;
                                    byte var29 = (byte)(779562181 ^ var33);
                                    int var23 = var22 | var29;
                                    var30 = var23;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1941530409) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1941530409) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1467199406 ^ var33));

                                        int var43 = 824456158 ^ var33;
                                        throw new IOException("double");
                                    }

                                    var33 = 864702596 ^ var33;
                                    return var30;
                                }
                                break label225;
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1490515233) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (487140369 ^ var33)) {
                        int var47 = 107198699 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -920795837
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1646997410 ^ var33)) {
                            var47 = 521217794 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -811358278
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (2085569607 ^ var33)) {
                                var47 = 350298688 ^ var33;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1691098755
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1902043551 ^ var33)) {
                                    var47 = 420233016 ^ var33;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -268609621
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (2061469922 ^ var33)) {
                                        var47 = 1689156214 ^ var33;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1731655128
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1989147580 ^ var33)) {
                                            var47 = 263884543 ^ var33;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1108568563
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1711964835 ^ var33)) {
                                                var47 = 1030395526 ^ var33;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1800039496
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (593046760 ^ var33)) {
                                                    var47 = 1284151976 ^ var33;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -741546727) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1548985702 ^ var33)) {
                    int var44 = 1433740310 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1176171083
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (661089386 ^ var33)) {
                        var44 = 1798670639 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -950560015
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (533513211 ^ var33)) {
                            var44 = 355222891 ^ var33;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1207386329) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (225862569 ^ var33));

        int var42 = 1192451635 ^ var33;
        throw new IOException("double");
    }

    private int m1895(HitSelect.TargetState par0, int par1) {
        int var36;
        label283: {
            label253: {
                label279: {
                    label267: {
                        var36 = 1682259469 ^ 2016814684 ^ 1713727490;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -759987557) {
                            var36 = 431249149 ^ var36;
                            HitSelect var3 = this;
                            BooleanSetting var7 = var3.f1932;
                            byte var8 = (byte)((var7.isEnabled()) ? 1 : 0);
                            if (var8 != (1675765422 ^ var36)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 521221491) {
                                    break label283;
                                }

                                var36 ^= 1506814255;
                                HitSelect.TargetState var9 = par0;
                                int var10 = HitSelect.TargetState.access$300(var9);
                                int var4 = par1;
                                byte var5 = (byte)(976359307 ^ var36);
                                byte var11 = (byte)((isCooldownActive(var10, var4, var5)) ? 1 : 0);
                                if (var11 == (976359297 ^ var36)) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var36)) {
                                            case 12633147:
                                                var36 ^= 1371557324;
                                            case 780523473:
                                                byte var62 = (byte)(1811038797 ^ var36);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 1603408491) {
                                                    var36 = 294468789 ^ var36;
                                                    return var62;
                                                }
                                                break label253;
                                            case 458246243:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 400153841) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (1926020128 ^ var36)
                                                );

                                                int var54 = 884582651 ^ var36;
                                                throw new RuntimeException("double");
                                            case 2034183954:
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -779060215) {
                                    break label283;
                                }

                                var36 = 1182809173 ^ var36;
                                byte var26 = (byte)(2092053468 ^ var36);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -443441501) {
                                    var36 = 1581844554 ^ var36;

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var36) != 63365497) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var34) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var36)) {
                                            case -236866565:
                                                var36 = 724915841 ^ var36;
                                                break;
                                            case 400153841:
                                                var36 = 2012371808 ^ var36;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1471477774) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1471477774) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (208911512 ^ var36));

                                            int var53 = 1047416835 ^ var36;
                                            throw new RuntimeException("double");
                                        }

                                        var36 = 796270086 ^ var36;
                                        return var26;
                                    }
                                }
                                break label279;
                            }

                            var36 = m1910(var36, 914749895);
                            HitSelect.TargetState var12 = par0;
                            int var13 = HitSelect.TargetState.access$600(var12);
                            int var27 = par1;
                            byte var14 = (byte)((isWindowActive(var13, var27)) ? 1 : 0);
                            if (var14 == (1432870761 ^ var36)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1421935798) {
                                    var36 = 1604858903 ^ var36;
                                    return (byte)(181398398 ^ var36);
                                }
                            } else {
                                label266: {
                                    label248:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var36)) {
                                            case 91821500:
                                                var36 ^= 1913497345;
                                            case 333575471:
                                                break label248;
                                            case 754160586:
                                            default:
                                                break label267;
                                            case 1365773060:
                                        }
                                    }

                                    HitSelect var16 = this;
                                    NumberSetting var17 = var16.f1927;
                                    Double var18 = var17.getValue();
                                    double var19 = var18;
                                    int var21 = msToTicks(var19);
                                    int var6 = var21;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 995345217) {
                                        break label279;
                                    }

                                    var36 ^= 1453644676;
                                    int var22 = var6;
                                    if (var22 > (1909367788 ^ var36)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1904926877) {
                                            break label266;
                                        }

                                        var36 ^= 970932264;
                                        int var23 = par1;
                                        HitSelect.TargetState var28 = par0;
                                        int var29 = HitSelect.TargetState.access$700(var28);
                                        int var24 = var23 - var29;
                                        int var30 = var6;
                                        if (var24 < var30) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 1083121186) {
                                                break label267;
                                            }

                                            var36 ^= 807995690;
                                            byte var25 = (byte)(2016996094 ^ var36);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1043900557) {
                                                break label279;
                                            }

                                            var36 = m1910(var36, 232111398);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var36) != 75214846) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var35) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var36)) {
                                                    case -1351958973:
                                                        var36 = m1910(var36, 62950116);
                                                        break;
                                                    case -337180192:
                                                        var36 = m1910(var36, 1800485904);
                                                        break;
                                                    default:
                                                        throw new IOException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1318131357) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var36)) {
                                                        case 60146363:
                                                            break;
                                                        case 83405480:
                                                            var36 = 475202084 ^ var36;
                                                            return var25;
                                                        case 145801230:
                                                        default:
                                                            break label279;
                                                        case 1463441473:
                                                            return var25;
                                                    }
                                                }
                                            }
                                            break label266;
                                        }

                                        var36 = 1453523553 ^ var36;
                                    } else {
                                        var36 = 1870414409 ^ var36;
                                    }

                                    byte var61 = (byte)(515039653 ^ var36);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -174650072) {
                                        var36 = 1959542445 ^ var36;
                                        return var61;
                                    }
                                    break label253;
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1421935798) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (2083302933 ^ var36)) {
                                int var45 = 1440088534 ^ var36;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1318131357
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (250860796 ^ var36)) {
                                    var45 = 1056020891 ^ var36;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -236866565
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (2144315805 ^ var36)) {
                                        var45 = 1370358670 ^ var36;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1904926877
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1630378239 ^ var36)) {
                                            var45 = 1305140110 ^ var36;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -759987557
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (799947326 ^ var36)) {
                                                var45 = 434082466 ^ var36;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 1083121186) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != (144639669 ^ var36));

                    int var10000 = 499993143 ^ var36;
                    throw new IllegalAccessException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -443441501) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (2058769028 ^ var36)) {
                        int var50 = 600755365 ^ var36;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 995345217
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (670693864 ^ var36)) {
                            var50 = 19723110 ^ var36;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1043900557
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1613428374 ^ var36)) {
                                var50 = 89533105 ^ var36;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 1408694339) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (908224341 ^ var36)) {
                    int var55 = 1797495165 ^ var36;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -174650072
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (325556081 ^ var36)) {
                        var55 = 390504971 ^ var36;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -337180192
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1402941599 ^ var36)) {
                            var55 = 100653531 ^ var36;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 1603408491
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (228329563 ^ var36)) {
                                var55 = 150431915 ^ var36;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 521221491) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1059673692 ^ var36)) {
                int var59 = 670234956 ^ var36;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -779060215
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1148266410 ^ var36)) {
                    var59 = 2031046987 ^ var36;
                    throw new IOException("double");
                }
            }
        }
    }

    private boolean m1896(HitSelect.TargetState par0) {
        int var27 = 1230806962 ^ 393782249 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1073044791) {
            var27 = 640211703 ^ var27;
            HitSelect var2 = this;
            ModeSetting var4 = var2.f1928;
            String var3 = nigxfskeqo(m1909(), m1908(), var27);
            byte var5 = (byte)((var4.is(var3)) ? 1 : 0);
            if (var5 == (506039982 ^ var27)) {
                var27 = m1910(var27, 1957427934);
                return (((byte)(1786934384 ^ var27)) != 0);
            }

            label201: {
                label200: {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -246647440) {
                        var27 = 1528499292 ^ var27;
                        Minecraft var6 = mc;
                        EntityPlayerSP var7 = var6.thePlayer;
                        byte var8 = (byte)((var7.onGround) ? 1 : 0);
                        if (var8 != (1160938226 ^ var27)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 697571218) {
                                var27 = 800126594 ^ var27;
                                return (((byte)(1786934384 ^ var27)) != 0);
                            }
                            break label201;
                        }

                        var27 ^= 311640347;
                        HitSelect var9 = this;
                        BooleanSetting var10 = var9.f1931;
                        byte var11 = (byte)((var10.isEnabled()) ? 1 : 0);
                        if (var11 != (1470219241 ^ var27)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1123147958) {
                                break label200;
                            }

                            var27 ^= 916475172;
                            HitSelect.TargetState var12 = par0;
                            byte var13 = HitSelect.TargetState.access$000(var12);
                            if (var13 == (1627492045 ^ var27)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 135034475) {
                                    var27 = 338120570 ^ var27;
                                    return (((byte)(1965474231 ^ var27)) != 0);
                                }
                                break label200;
                            }

                            var27 ^= 116456940;
                        } else {
                            var27 ^= 810594504;
                        }

                        HitSelect var15 = this;
                        BooleanSetting var16 = var15.f1930;
                        byte var17 = (byte)((var16.isEnabled()) ? 1 : 0);
                        if (var17 != (1743876897 ^ var27)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 1066113291) {
                                break label200;
                            }

                            var27 ^= 761763009;
                            HitSelect var18 = this;
                            byte var19 = (byte)((var18.m1899()) ? 1 : 0);
                            if (var19 != (1251403744 ^ var27)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1421295362) {
                                    var27 = 304554072 ^ var27;
                                    return (((byte)(1488046008 ^ var27)) != 0);
                                }
                                break label200;
                            }

                            label194:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var27)) {
                                    case 8661972:
                                        var27 ^= 635591319;
                                        break label194;
                                    case 1348579138:
                                    default:
                                        break label201;
                                    case 1356465368:
                                        break;
                                    case 1726253192:
                                        break label194;
                                }
                            }
                        } else {
                            var27 = m1910(var27, 142986838);
                        }

                        HitSelect var21 = this;
                        byte var22 = (byte)((var21.m1898()) ? 1 : 0);
                        if (var22 == (1869921655 ^ var27)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 2074471355) {
                                var27 = 1626387560 ^ var27;
                                byte var53 = (byte)(260311326 ^ var27);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 2082490616) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -971204501) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (508913931 ^ var27)) {
                                            int var49 = 35980739 ^ var27;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -980533822
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1565844241 ^ var27)) {
                                                var49 = 2092439049 ^ var27;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 2082490616
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1971455086 ^ var27)
                                                    )
                                                 {
                                                    var49 = 1552079318 ^ var27;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var27)) {
                                        case 235920936:
                                            var27 ^= 2001181202;
                                        case 1847695416:
                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var27) != 167416874) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var28) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var27)) {
                                                    case -971204501:
                                                        var27 = 704089703 ^ var27;
                                                        break;
                                                    case 1277456442:
                                                        var27 = m1910(var27, 414225261);
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1985942702) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1985942702) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (105300405 ^ var27)
                                                    );

                                                    int var48 = 1010734895 ^ var27;
                                                    throw new RuntimeException("double");
                                                }

                                                var27 = m1910(var27, 21479949);
                                                return (var53 != 0);
                                            }
                                        case 898698177:
                                        default:
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1456075333) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (526939083 ^ var27));

                                            int var47 = 1828490122 ^ var27;
                                            throw new IllegalAccessException("double");
                                        case 2124666652:
                                    }
                                }
                            }
                            break label200;
                        }

                        var27 = 370697165 ^ var27;
                        byte var23 = (byte)(2037178042 ^ var27);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -882444845) {
                            var27 = 689897949 ^ var27;
                            return (var23 != 0);
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -246647440) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (315478653 ^ var27)) {
                            int var38 = 428628078 ^ var27;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -882444845
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (480319836 ^ var27)) {
                                var38 = 2008438561 ^ var27;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 1421295362) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1068324429 ^ var27)) {
                        int var40 = 1078531287 ^ var27;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -2086732998
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1357521866 ^ var27)) {
                            var40 = 1232785892 ^ var27;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1410573187
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (612941486 ^ var27)) {
                                var40 = 187171081 ^ var27;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 2074471355
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1142645116 ^ var27)) {
                                    var40 = 1679264598 ^ var27;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1066113291
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (768095000 ^ var27)) {
                                        var40 = 304424131 ^ var27;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1123147958
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (333983583 ^ var27)) {
                                            var40 = 2069407934 ^ var27;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 135034475
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1150900221 ^ var27)) {
                                                var40 = 998341128 ^ var27;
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

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 697571218) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (781953607 ^ var27));

            int var52 = 98082129 ^ var27;
            throw new IllegalAccessException("double");
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1073044791) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (1760127433 ^ var27));

            int var10000 = 1888389041 ^ var27;
            throw new IOException("double");
        }
    }

    private boolean m1897(int par0) {
        int var39;
        label246: {
            label221: {
                label220: {
                    label233: {
                        var39 = 389223672 ^ 437336328 ^ 1713727490;
                        label217:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1480208275) {
                            var39 = 1993179948 ^ var39;
                            HitSelect var2 = this;
                            NumberSetting var7 = var2.f1929;
                            Double var8 = var7.getValue();
                            double var9 = var8;
                            double var4 = 0.0;
                            double var57;
                            int var11 = (var57 = var9 - var4) == 0.0 ? 0 : (var57 < 0.0 ? -1 : 1);
                            if (var11 <= (499828446 ^ var39)) {
                                var39 = 1885409454 ^ var39;
                                return (((byte)(1839978096 ^ var39)) != 0);
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -296339728) {
                                break label233;
                            }

                            var39 = 467589751 ^ var39;
                            HitSelect var12 = this;
                            EntityPlayer var13 = var12.f1937;
                            if (var13 == null) {
                                var39 = 1807731417 ^ var39;
                                return (((byte)(1839978096 ^ var39)) != 0);
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 815850824) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 815850824) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (130494108 ^ var39));

                                int var54 = 1237995160 ^ var39;
                                throw new RuntimeException("double");
                            }

                            var39 = 445055692 ^ var39;
                            HitSelect var14 = this;
                            byte var15 = (byte)((var14.f1940) ? 1 : 0);
                            if (var15 != (479403621 ^ var39)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -459738328) {
                                    break label220;
                                }

                                var39 = 1578764319 ^ var39;
                                HitSelect var16 = this;
                                byte var17 = (byte)((var16.f1942) ? 1 : 0);
                                if (var17 != (1116280442 ^ var39)) {
                                    var39 = m1910(var39, 790806538);
                                    return (((byte)(1839978096 ^ var39)) != 0);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 340308946) {
                                    break label217;
                                }

                                var39 = 1430562086 ^ var39;
                                HitSelect var18 = this;
                                int var19 = var18.f1941;
                                if (var19 < (399356764 ^ var39)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1100113184) {
                                        var39 = 2053530924 ^ var39;
                                        return (((byte)(1839978096 ^ var39)) != 0);
                                    }
                                    break label233;
                                }

                                var39 = 1614421036 ^ var39;
                                HitSelect var20 = this;
                                NumberSetting var21 = var20.f1929;
                                Double var22 = var21.getValue();
                                double var23 = var22;
                                int var25 = msToTicks(var23);
                                int var6 = var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1078101117) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1078101117) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (1002191514 ^ var39));

                                    int var45 = 70893537 ^ var39;
                                    throw new IOException("double");
                                }

                                var39 = 1543619160 ^ var39;
                                int var26 = var6;
                                if (var26 > (737570088 ^ var39)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1605593409) {
                                        break label220;
                                    }

                                    var39 = 1956229201 ^ var39;
                                    int var27 = par0;
                                    HitSelect var3 = this;
                                    int var31 = var3.f1941;
                                    int var28 = var27 - var31;
                                    int var32 = var6;
                                    if (var28 < var32) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -75568182) {
                                            var39 = 1914118472 ^ var39;
                                            byte var30 = (byte)(762903600 ^ var39);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1808261513) {
                                                var39 = m1910(var39, 989452031);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var39) != 227169646) {
                                                        throw null;
                                                    }

                                                    throw new RuntimeException();
                                                } catch (RuntimeException var36) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var39)) {
                                                        case -1140238736:
                                                            var39 = 509446300 ^ var39;
                                                            break;
                                                        case -527437376:
                                                            var39 = m1910(var39, 365780074);
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1323635344) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var39)) {
                                                            case 52130722:
                                                                var39 = 966327786 ^ var39;
                                                                return (var30 != 0);
                                                            case 109188404:
                                                                return (var30 != 0);
                                                            case 194219097:
                                                            default:
                                                                break label246;
                                                            case 306233689:
                                                        }
                                                    }
                                                }
                                                break label221;
                                            }
                                            break label220;
                                        }
                                        break label217;
                                    }

                                    var39 = m1910(var39, 1121421039);
                                } else {
                                    label185:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var39)) {
                                            case 86857867:
                                                var39 ^= 911095486;
                                                break label185;
                                            case 809160542:
                                                break;
                                            case 1457793008:
                                                break label185;
                                            case 2106453421:
                                            default:
                                                break label221;
                                        }
                                    }
                                }

                                byte var58 = (byte)(498621334 ^ var39);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -305996624) {
                                    var39 = 771490862 ^ var39;
                                    return (var58 != 0);
                                }
                                break label246;
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var39)) {
                                    case 123541104:
                                        var39 ^= 1899546645;
                                        return (((byte)(1839978096 ^ var39)) != 0);
                                    case 1082705120:
                                        break;
                                    case 1358182605:
                                    default:
                                        break label220;
                                    case 1702281499:
                                        return (((byte)(1839978096 ^ var39)) != 0);
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1140238736) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1389490583 ^ var39)) {
                                int var46 = 365942540 ^ var39;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -527437376
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (971841974 ^ var39)) {
                                    var46 = 618463041 ^ var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1480208275
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1557940914 ^ var39)) {
                                        var46 = 515099540 ^ var39;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -75568182
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (44966974 ^ var39)) {
                                            var46 = 1856802296 ^ var39;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 340308946
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (719136201 ^ var39)) {
                                                var46 = 831379614 ^ var39;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -296339728) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (622918032 ^ var39)) {
                            int var55 = 1122098131 ^ var39;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1100113184
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1671788409 ^ var39)) {
                                var55 = 809214508 ^ var39;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1605593409) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1131455932 ^ var39)) {
                        int var51 = 900770630 ^ var39;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -459738328
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2045831125 ^ var39)) {
                            var51 = 1083137798 ^ var39;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1808261513
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2137378613 ^ var39)) {
                                var51 = 1483901738 ^ var39;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1323635344) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (1011113441 ^ var39));

            int var10000 = 1489663058 ^ var39;
            throw new IllegalAccessException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -305996624) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (941546894 ^ var39));

        int var44 = 1388836530 ^ var39;
        throw new RuntimeException("double");
    }

    private boolean m1898() {
        int var30;
        label257: {
            label228: {
                label227: {
                    label255: {
                        var30 = 538269759 ^ 577777442 ^ 1713727490;
                        label197:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 570489083) {
                            var30 = 1919294812 ^ var30;
                            Minecraft var1 = mc;
                            EntityPlayerSP var3 = var1.thePlayer;
                            float var4 = var3.fallDistance;
                            float var2 = 0.0F;
                            float var48;
                            int var5 = (var48 = var4 - var2) == 0.0F ? 0 : (var48 < 0.0F ? -1 : 1);
                            if (var5 > (371589699 ^ var30)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1322249704) {
                                    break label255;
                                }

                                var30 = 770136310 ^ var30;
                                Minecraft var6 = mc;
                                EntityPlayerSP var7 = var6.thePlayer;
                                byte var8 = (byte)((var7.onGround) ? 1 : 0);
                                if (var8 == (1002527413 ^ var30)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -569715287) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -569715287) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (1800506000 ^ var30));

                                        int var44 = 2035034098 ^ var30;
                                        throw new RuntimeException("double");
                                    }

                                    var30 = 50395243 ^ var30;
                                    Minecraft var9 = mc;
                                    EntityPlayerSP var10 = var9.thePlayer;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -972220687) {
                                        break label255;
                                    }

                                    var30 ^= 770457138;
                                    byte var11 = (byte)((var10.isOnLadder()) ? 1 : 0);
                                    if (var11 == (355310828 ^ var30)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1452480672) {
                                            break label227;
                                        }

                                        var30 ^= 2030626210;
                                        Minecraft var12 = mc;
                                        EntityPlayerSP var13 = var12.thePlayer;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 1630259827) {
                                            break label227;
                                        }

                                        var30 = 128978541 ^ var30;
                                        byte var14 = (byte)((var13.isInWater()) ? 1 : 0);
                                        if (var14 == (1804957475 ^ var30)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 1554757915) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 1554757915) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (659929926 ^ var30)
                                                );

                                                int var41 = 624858879 ^ var30;
                                                throw new IOException("double");
                                            }

                                            var30 = 95873805 ^ var30;
                                            Minecraft var15 = mc;
                                            EntityPlayerSP var16 = var15.thePlayer;
                                            Potion var22 = Potion.blindness;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 1897718131) {
                                                break label228;
                                            }

                                            var30 ^= 1755592749;
                                            byte var17 = (byte)((var16.isPotionActive(var22)) ? 1 : 0);
                                            if (var17 == (109552643 ^ var30)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 876421144) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 876421144) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var30)
                                                            != (1939309818 ^ var30)
                                                    );

                                                    int var38 = 302978345 ^ var30;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var30 = 896460613 ^ var30;
                                                Minecraft var18 = mc;
                                                EntityPlayerSP var19 = var18.thePlayer;
                                                Entity var20 = var19.ridingEntity;
                                                if (var20 == null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1622533583) {
                                                        break label257;
                                                    }

                                                    var30 ^= 1852821361;
                                                    byte var21 = (byte)(1569098806 ^ var30);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -332111430) {
                                                        break label257;
                                                    }

                                                    var30 = m1910(var30, 1034527724);

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var30) != 173739159) {
                                                            throw null;
                                                        }

                                                        throw new RuntimeException();
                                                    } catch (RuntimeException var26) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var30)) {
                                                            case 24739547:
                                                                var30 = 909469239 ^ var30;
                                                                break;
                                                            case 405639825:
                                                                var30 = m1910(var30, 1965030334);
                                                                break;
                                                            default:
                                                                throw new IllegalAccessException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1328394398) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var30)
                                                                        != -1328394398
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var30)
                                                                    != (1208868942 ^ var30)
                                                            );

                                                            int var34 = 175133262 ^ var30;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }

                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                                                            case 114473251:
                                                                var30 = 1200079980 ^ var30;
                                                                return (var21 != 0);
                                                            case 1245029638:
                                                                return (var21 != 0);
                                                            case 1375041239:
                                                            default:
                                                                break label197;
                                                            case 1382786301:
                                                        }
                                                    }
                                                }

                                                var30 = m1910(var30, 1432955102);
                                            } else {
                                                label186:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                                                        case 77502512:
                                                            break;
                                                        case 102707013:
                                                            var30 ^= 1611124635;
                                                        case 173726219:
                                                            break label186;
                                                        case 1246747105:
                                                        default:
                                                            break label228;
                                                    }
                                                }
                                            }
                                        } else {
                                            var30 = m1910(var30, 219487419);
                                        }
                                    } else {
                                        label218:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                                                case 151549220:
                                                    var30 ^= 1940780916;
                                                    break label218;
                                                case 948389974:
                                                default:
                                                    break label227;
                                                case 1557831473:
                                                    break label218;
                                                case 1750554107:
                                            }
                                        }
                                    }
                                } else {
                                    var30 = m1910(var30, 1564553517);
                                }
                            } else {
                                var30 = m1910(var30, 1889954267);
                            }

                            byte var49 = (byte)(1719692184 ^ var30);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 872635587) {
                                var30 = 1998448152 ^ var30;
                                return (var49 != 0);
                            }
                            break label255;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 570489083) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (1543255423 ^ var30));

                        int var10000 = 1071059824 ^ var30;
                        throw new IllegalAccessException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -972220687) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1630030726 ^ var30)) {
                            int var45 = 1310693281 ^ var30;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1322249704
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (679588102 ^ var30)) {
                                var45 = 650947399 ^ var30;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 872635587
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (982046911 ^ var30)) {
                                    var45 = 738021064 ^ var30;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1452480672) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1418051326 ^ var30)) {
                        int var42 = 851597832 ^ var30;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 1630259827
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1312865718 ^ var30)) {
                            var42 = 263311237 ^ var30;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 1897718131) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (790513253 ^ var30)) {
                    int var39 = 192608408 ^ var30;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 24739547
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (474688369 ^ var30)) {
                        var39 = 1354589443 ^ var30;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1622533583) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (548456504 ^ var30)) {
                int var35 = 1280226750 ^ var30;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -332111430
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (893063148 ^ var30)) {
                    var35 = 781891794 ^ var30;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1930662912
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (505289249 ^ var30)) {
                        var35 = 1471214613 ^ var30;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    private boolean m1899() {
        int var9 = 59966544 ^ 981299423 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -27728790) {
            var9 = 1342567781 ^ var9;
            HitSelect var1 = this;
            byte var2 = (byte)((var1.f1939) ? 1 : 0);
            label104:
            if (var2 == (265218536 ^ var9)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 2121748288) {
                    var9 = 2023184264 ^ var9;
                    Minecraft var3 = mc;
                    EntityPlayerSP var4 = var3.thePlayer;
                    int var5 = var4.hurtTime;
                    if (var5 > (2002370144 ^ var9)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1160908029) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1160908029) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (584004135 ^ var9));

                            int var21 = 1074967496 ^ var9;
                            throw new IOException("double");
                        }

                        var9 = 1571114568 ^ var9;
                        break label104;
                    }

                    var9 = 1567287578 ^ var9;
                    byte var6 = (byte)(708007802 ^ var9);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1369095121) {
                        var9 = 1940447159 ^ var9;
                        return (var6 != 0);
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1369095121) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (129892072 ^ var9)) {
                        int var18 = 831377906 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 2121748288
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (653698835 ^ var9)) {
                            var18 = 666946585 ^ var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -234825366
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (657241744 ^ var9)) {
                                var18 = 478703102 ^ var9;
                                throw new IOException();
                            }
                        }
                    }
                }
            } else {
                var9 = m1910(var9, 624040384);
            }

            byte var24 = (byte)(721219625 ^ var9);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1474789697) {
                var9 = m1910(var9, 913487161);

                try {
                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var9) != 122927454) {
                        throw null;
                    }

                    throw new RuntimeException();
                } catch (RuntimeException var10) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9)) {
                        case -462280568:
                            var9 = 1558192237 ^ var9;
                            break;
                        case -234825366:
                            var9 = 506363473 ^ var9;
                            break;
                        default:
                            throw new IOException("Error in hash");
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 57879522) {
                    var9 = m1910(var9, 435547569);
                    return (var24 != 0);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 57879522) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1792741544 ^ var9)) {
                    int var22 = 876676101 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1474789697
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (89386799 ^ var9)) {
                        var22 = 1462033937 ^ var9;
                        throw new IOException("double");
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -857979286) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (93516940 ^ var9)) {
                    int var10000 = 643622919 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -27728790
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1385584392 ^ var9)) {
                        var10000 = 1752293927 ^ var9;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private boolean m1900(HitSelect.TargetState par0, int par1, int par2) {
        int var64;
        label378: {
            label389: {
                label338: {
                    label379: {
                        label380: {
                            label352: {
                                var64 = 1655297706 ^ 1752085064 ^ 1713727490;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1729128195) {
                                    var64 = 85441517 ^ var64;
                                    int var4 = par1;
                                    if (var4 == (1777710861 ^ var64)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1336785003) {
                                            break label389;
                                        }

                                        var64 = 1995561326 ^ var64;
                                        HitSelect.TargetState var38 = par0;
                                        byte var53 = (byte)(520384099 ^ var64);
                                        int var39 = HitSelect.TargetState.access$402(var38, var53);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -131894504) {
                                            var64 ^= 1238464064;
                                            HitSelect.TargetState var40 = par0;
                                            byte var54 = (byte)(-1456805924 ^ var64);
                                            int var41 = HitSelect.TargetState.access$502(var40, var54);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1230454502) {
                                                var64 = 1383664593 ^ var64;
                                                return (((byte)(78386162 ^ var64)) != 0);
                                            }
                                        }
                                    } else {
                                        label351: {
                                            var64 = 1458354298 ^ var64;
                                            HitSelect var9 = this;
                                            NumberSetting var10 = var9.f1927;
                                            Double var11 = var10.getValue();
                                            double var12 = var11;
                                            double var6 = 0.0;
                                            double var91;
                                            int var14 = (var91 = var12 - var6) == 0.0 ? 0 : (var91 < 0.0 ? -1 : 1);
                                            if (var14 <= (1058606967 ^ var64)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -121078855) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -121078855) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                            != (1485278338 ^ var64)
                                                    );

                                                    int var80 = 732718905 ^ var64;
                                                    throw new RuntimeException("double");
                                                }

                                                var64 = 322502181 ^ var64;
                                                HitSelect.TargetState var33 = par0;
                                                int var51 = par1;
                                                int var34 = HitSelect.TargetState.access$402(var33, var51);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1628408465) {
                                                    var64 ^= 378248937;
                                                    HitSelect.TargetState var35 = par0;
                                                    int var52 = par2;
                                                    int var36 = HitSelect.TargetState.access$502(var35, var52);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -715948583) {
                                                        var64 = 1116249244 ^ var64;
                                                        return (((byte)(2015556391 ^ var64)) != 0);
                                                    }
                                                    break label379;
                                                }
                                                break label352;
                                            }

                                            var64 = m1910(var64, 1580002326);
                                            int var15 = par1;
                                            HitSelect.TargetState var5 = par0;
                                            int var44 = HitSelect.TargetState.access$400(var5);
                                            if (var15 != var44) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 162470667) {
                                                    break label380;
                                                }

                                                var64 ^= 1227657840;
                                                HitSelect.TargetState var29 = par0;
                                                int var49 = par1;
                                                int var30 = HitSelect.TargetState.access$402(var29, var49);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1087080585) {
                                                    break label379;
                                                }

                                                var64 = 1178985699 ^ var64;
                                                HitSelect.TargetState var31 = par0;
                                                int var50 = par2;
                                                int var32 = HitSelect.TargetState.access$502(var31, var50);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1927589779) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1927589779) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (772049332 ^ var64)
                                                    );

                                                    int var69 = 1401921061 ^ var64;
                                                    throw new RuntimeException("double");
                                                }

                                                var64 = 813371306 ^ var64;

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var64) != 107799853) {
                                                        throw null;
                                                    }

                                                    throw new IOException();
                                                } catch (IOException var59) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var64)) {
                                                        case -247672126:
                                                            var64 = m1910(var64, 772319768);
                                                            break;
                                                        case 29521128:
                                                            var64 = m1910(var64, 1880587997);
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -2122743293) {
                                                    break label351;
                                                }

                                                label300:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                                        case 39793329:
                                                            break label300;
                                                        case 156966227:
                                                            var64 ^= 1031016179;
                                                            break label300;
                                                        case 524202106:
                                                            break;
                                                        case 1638373082:
                                                        default:
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                        != -840490333
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                    != (1726790533 ^ var64)
                                                            );

                                                            int var10000 = 1242925481 ^ var64;
                                                            throw new IllegalAccessException("double");
                                                    }
                                                }
                                            } else {
                                                label327:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                                        case 207096254:
                                                            var64 ^= 1139095942;
                                                        case 1277413893:
                                                            break label327;
                                                        case 1821630106:
                                                        default:
                                                            break label352;
                                                        case 1983895631:
                                                    }
                                                }

                                                HitSelect.TargetState var16 = par0;
                                                int var17 = HitSelect.TargetState.access$500(var16);
                                                if (var17 < (584112871 ^ var64)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 377935673) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 377935673
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                != (174063146 ^ var64)
                                                        );

                                                        int var70 = 293548146 ^ var64;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var64 ^= 367727932;
                                                    HitSelect.TargetState var18 = par0;
                                                    int var45 = par2;
                                                    int var19 = HitSelect.TargetState.access$502(var18, var45);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1176600871) {
                                                        break label351;
                                                    }

                                                    var64 ^= 2053173608;
                                                } else {
                                                    label320:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                                            case 57969359:
                                                                var64 ^= 1871438932;
                                                            case 642190192:
                                                                break label320;
                                                            case 1338792543:
                                                            default:
                                                                break label380;
                                                            case 1697851512:
                                                        }
                                                    }
                                                }
                                            }

                                            HitSelect var20 = this;
                                            NumberSetting var21 = var20.f1927;
                                            Double var22 = var21.getValue();
                                            double var23 = var22;
                                            int var25 = msToTicks(var23);
                                            int var8 = var25;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1792669082) {
                                                break label379;
                                            }

                                            var64 ^= 2122745298;
                                            int var26 = var8;
                                            if (var26 <= (870169441 ^ var64)) {
                                                var64 = 1921274532 ^ var64;
                                                break label338;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1628579063) {
                                                var64 = 2121796450 ^ var64;
                                                int var27 = par2;
                                                HitSelect.TargetState var46 = par0;
                                                int var47 = HitSelect.TargetState.access$500(var46);
                                                int var28 = var27 - var47;
                                                int var48 = var8;
                                                if (var28 >= var48) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                                            case 108087456:
                                                                var64 ^= 217864646;
                                                                break label338;
                                                            case 723205631:
                                                            default:
                                                                break label389;
                                                            case 1401191251:
                                                                break;
                                                            case 1624466016:
                                                                break label338;
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1831698458) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1831698458) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (475310254 ^ var64)
                                                    );

                                                    int var73 = 815255637 ^ var64;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var64 = 1340171757 ^ var64;
                                                byte var43 = (byte)(38065647 ^ var64);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 304525168) {
                                                    break label378;
                                                }

                                                label270:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                                        case 35687115:
                                                            var64 ^= 152175231;
                                                        case 1206636202:
                                                            break label270;
                                                        case 1955488248:
                                                            break;
                                                        case 2136696783:
                                                        default:
                                                            break label378;
                                                    }
                                                }

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var64) != 100158206) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var58) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var64)) {
                                                        case 1204153675:
                                                            var64 = m1910(var64, 565626253);
                                                            break;
                                                        case 1521925256:
                                                            var64 = 1108914101 ^ var64;
                                                            break;
                                                        default:
                                                            throw new IOException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1249100066) {
                                                    var64 = 821206128 ^ var64;
                                                    return (var43 != 0);
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -131894504) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1740136193 ^ var64)) {
                                        int var81 = 577688025 ^ var64;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1230454502
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1271709973 ^ var64)) {
                                            var81 = 659259755 ^ var64;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1729128195
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1698663596 ^ var64)) {
                                                var81 = 1119282906 ^ var64;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1628579063
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (492152432 ^ var64)) {
                                                    var81 = 747287214 ^ var64;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -2122743293
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                            == (124424679 ^ var64)) {
                                                        var81 = 1229257493 ^ var64;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1176600871
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                == (710450442 ^ var64)) {
                                                            var81 = 1384030163 ^ var64;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1249100066
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                    == (1069840196 ^ var64)) {
                                                                var81 = 1228326384 ^ var64;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                        == -1055418053
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                        == (1244342324 ^ var64)) {
                                                                    var81 = 604636335 ^ var64;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                            == 627089296
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                            == (47796296 ^ var64)) {
                                                                        var81 = 1381707456 ^ var64;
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
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1628408465) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (1737756029 ^ var64));

                            int var75 = 245844316 ^ var64;
                            throw new IllegalAccessException("double");
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 162470667) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (2101765652 ^ var64));

                        int var71 = 132635306 ^ var64;
                        throw new RuntimeException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1521925256) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1933298784 ^ var64)) {
                            int var76 = 893713671 ^ var64;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1792669082
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1137427641 ^ var64)) {
                                var76 = 664976452 ^ var64;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -715948583
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1946156443 ^ var64)) {
                                    var76 = 35607375 ^ var64;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1087080585
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (737022717 ^ var64)) {
                                        var76 = 1538860021 ^ var64;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                byte var92 = (byte)(1096411589 ^ var64);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 181358122) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 181358122) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (897563219 ^ var64));

                    int var74 = 1763591202 ^ var64;
                    throw new IOException("double");
                }

                var64 = 954535313 ^ var64;
                return (var92 != 0);
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1336785003) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (1372740219 ^ var64));

            int var90 = 139766622 ^ var64;
            throw new IllegalAccessException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 304525168) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (1368070498 ^ var64));

        int var72 = 1628835824 ^ var64;
        throw new IOException("double");
    }

    private void m1901(EntityPlayer par0, int par1) {
        int var34 = 1072876006 ^ 1124393121 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -694547928) {
            label179: {
                var34 = 506268221 ^ var34;
                HitSelect var3 = this;
                EntityPlayer var4 = par0;
                int var5 = par1;
                var3.m1891(var4, var5);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 670194624) {
                    var34 = 119724883 ^ var34;
                    HitSelect var7 = this;
                    EntityPlayer var23 = par0;
                    int var30 = par1;
                    HitSelect.TargetState var8 = var7.m1904(var23, var30);
                    HitSelect.TargetState var6 = var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 518291800) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 518291800) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (1055416473 ^ var34));

                        int var54 = 433952167 ^ var34;
                        throw new IllegalAccessException("double");
                    }

                    var34 = 1900119450 ^ var34;
                    HitSelect var9 = this;
                    BooleanSetting var10 = var9.f1932;
                    byte var11 = (byte)((var10.isEnabled()) ? 1 : 0);
                    if (var11 != (1922897329 ^ var34)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1796690549) {
                            var34 = 771566422 ^ var34;
                            HitSelect.TargetState var19 = var6;
                            int var28 = par1;
                            int var20 = HitSelect.TargetState.access$102(var19, var28);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -83757254) {
                                break label179;
                            }

                            var34 ^= 45034257;
                            HitSelect.TargetState var21 = var6;
                            byte var29 = (byte)(-1573852663 ^ var34);
                            int var22 = HitSelect.TargetState.access$302(var21, var29);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -294080590) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -294080590) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (1850994940 ^ var34));

                                int var49 = 2133093131 ^ var34;
                                throw new IOException("double");
                            }

                            label147:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                                    case 96560963:
                                        var34 ^= 2065527724;
                                        break label147;
                                    case 690908939:
                                        break;
                                    case 1127891982:
                                        break label147;
                                    case 1738379641:
                                    default:
                                        break label179;
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var34) != 188186780) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var35) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var34)) {
                                    case -1640332581:
                                        var34 = m1910(var34, 167631646);
                                        break;
                                    case 915616465:
                                        var34 = 1558768927 ^ var34;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -774612437) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -774612437) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (1284761406 ^ var34));

                                    int var48 = 1893307313 ^ var34;
                                    throw new RuntimeException("double");
                                }

                                var34 = 1772753671 ^ var34;
                                return;
                            }
                        }
                    } else {
                        label178: {
                            label161:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                                    case 235939995:
                                        var34 ^= 2034770141;
                                        break label161;
                                    case 1801015954:
                                        break;
                                    case 1858532684:
                                    default:
                                        break label178;
                                    case 1942251056:
                                        break label161;
                                }
                            }

                            HitSelect.TargetState var12 = var6;
                            int var13 = HitSelect.TargetState.access$600(var12);
                            int var24 = par1;
                            byte var14 = (byte)((isWindowActive(var13, var24)) ? 1 : 0);
                            if (var14 != (198522220 ^ var34)) {
                                var34 = m1910(var34, 407219502);
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 1588177760) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 1588177760) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (1920244807 ^ var34));

                                int var44 = 1501308201 ^ var34;
                                throw new IOException("double");
                            }

                            var34 = 51144336 ^ var34;
                            HitSelect.TargetState var15 = var6;
                            int var25 = par1;
                            int var16 = HitSelect.TargetState.access$702(var15, var25);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 1187684320) {
                                var34 ^= 1506461389;
                                HitSelect.TargetState var17 = var6;
                                int var26 = par1;
                                byte var31 = (byte)(1360237883 ^ var34);
                                int var27 = var26 + var31;
                                int var18 = HitSelect.TargetState.access$602(var17, var27);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -2002998902) {
                                    var34 = 1115884915 ^ var34;
                                    return;
                                }
                            }
                            break label179;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 670194624) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1643077567 ^ var34)) {
                        int var45 = 179377490 ^ var34;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 915616465
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1092193043 ^ var34)) {
                            var45 = 526593099 ^ var34;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1796690549
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (843711449 ^ var34)) {
                                var45 = 980302773 ^ var34;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1640332581) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1205862670 ^ var34)) {
                    int var50 = 63520157 ^ var34;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -83757254
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1413937709 ^ var34)) {
                        var50 = 1950405101 ^ var34;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 1187684320
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (568229053 ^ var34)) {
                            var50 = 550835605 ^ var34;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -2002998902
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1299536328 ^ var34)) {
                                var50 = 780160468 ^ var34;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1669021168) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (383384179 ^ var34)) {
                    int var10000 = 1822492277 ^ var34;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -694547928
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (653919717 ^ var34)) {
                        var10000 = 1867793594 ^ var34;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    private boolean m1902(EntityPlayer par0) {
        int var20;
        label242: {
            label267: {
                label253: {
                    var20 = 1709587944 ^ 139682062 ^ 1713727490;
                    label229:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1552000800) {
                        var20 ^= 1761603989;
                        HitSelect var2 = this;
                        EntityPlayer var4 = var2.f1937;
                        if (var4 != null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 461253515) {
                                break label267;
                            }

                            var20 ^= 1345591902;
                            EntityPlayer var5 = par0;
                            if (var5 != null) {
                                label222:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                        case 58864432:
                                            var20 ^= 780421448;
                                            break label222;
                                        case 313144176:
                                            break;
                                        case 1141612674:
                                        default:
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 151844731) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1662776616 ^ var20));

                                            int var10000 = 294065440 ^ var20;
                                            throw new IOException("double");
                                        case 1853915855:
                                            break label222;
                                    }
                                }

                                HitSelect var6 = this;
                                EntityPlayer var7 = var6.f1937;
                                int var8 = var7.getEntityId();
                                EntityPlayer var3 = par0;
                                int var13 = var3.getEntityId();
                                if (var8 == var13) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -285428936) {
                                        var20 = 1042169645 ^ var20;
                                        byte var12 = (byte)(599894347 ^ var20);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 504187473) {
                                            break label242;
                                        }

                                        label199:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                                case 88544318:
                                                    var20 ^= 209997585;
                                                    break label199;
                                                case 202943230:
                                                    break;
                                                case 1083868360:
                                                    break label199;
                                                case 1146055920:
                                                default:
                                                    break label242;
                                            }
                                        }

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 194461973) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var19) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                                case 575461241:
                                                    var20 = 1649181820 ^ var20;
                                                    break;
                                                case 2049913561:
                                                    var20 = 1765865672 ^ var20;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 807990426) {
                                            var20 = m1910(var20, 1257298873);
                                            return (var12 != 0);
                                        }
                                        break label267;
                                    }
                                } else {
                                    label207:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                            case 165752504:
                                                var20 ^= 1568080275;
                                            case 815499510:
                                                break label207;
                                            case 864932595:
                                                break;
                                            case 1630756349:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1739467088) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1079325798 ^ var20)
                                                );

                                                int var27 = 873840013 ^ var20;
                                                throw new IOException("double");
                                        }
                                    }

                                    byte var44 = (byte)(1084790772 ^ var20);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 88391586) {
                                        var20 = 1281184478 ^ var20;
                                        return (var44 != 0);
                                    }
                                }
                                break label229;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1696663175) {
                                break label267;
                            }

                            var20 ^= 1422122058;
                        } else {
                            label236:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                    case 11070949:
                                        var20 ^= 83346964;
                                    case 521547922:
                                        break label236;
                                    case 735619208:
                                        break;
                                    case 1431447616:
                                    default:
                                        break label253;
                                }
                            }
                        }

                        HitSelect var9 = this;
                        EntityPlayer var10 = var9.f1937;
                        EntityPlayer var14 = par0;
                        if (var10 != var14) {
                            var20 = m1910(var20, 1506862970);
                            byte var43 = (byte)(1044964383 ^ var20);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -230219527) {
                                var20 = 429715013 ^ var20;
                                return (var43 != 0);
                            }
                            break label267;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1019222827) {
                            var20 = 1750277737 ^ var20;
                            byte var11 = (byte)(264969485 ^ var20);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2119755872) {
                                var20 = 404147975 ^ var20;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 238932264) {
                                        throw null;
                                    }

                                    throw new IllegalAccessException();
                                } catch (IllegalAccessException var18) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                        case -1091661736:
                                            var20 = 1369132143 ^ var20;
                                            break;
                                        case 151844731:
                                            var20 = 661061771 ^ var20;
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 842330914) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 842330914) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1319062452 ^ var20));

                                        int var35 = 316344212 ^ var20;
                                        throw new IllegalAccessException("double");
                                    }

                                    var20 = m1910(var20, 1636996158);
                                    return (var11 != 0);
                                }
                            }
                            break label242;
                        }
                        break label253;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1552000800) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2076532732 ^ var20)) {
                            int var28 = 1346585696 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -285428936
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1161926223 ^ var20)) {
                                var28 = 1654448758 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 88391586
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (470774745 ^ var20)) {
                                    var28 = 2022857505 ^ var20;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1019222827) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1841762177 ^ var20));

                int var31 = 663472698 ^ var20;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 2049913561) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1270968668 ^ var20)) {
                    int var36 = 1319674764 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 461253515
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1655509519 ^ var20)) {
                        var36 = 662093702 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 575461241
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1052830445 ^ var20)) {
                            var36 = 1225185434 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1696663175
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (749974156 ^ var20)) {
                                var36 = 1075934583 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -230219527
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (13764748 ^ var20)) {
                                    var36 = 900881989 ^ var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1091661736
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (303123913 ^ var20)) {
                                        var36 = 2083228722 ^ var20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 807990426
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (781598567 ^ var20)) {
                                            var36 = 1368013910 ^ var20;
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

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 2119755872) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1901080888 ^ var20)) {
                int var32 = 1231244978 ^ var20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1050694353
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (89638860 ^ var20)) {
                    var32 = 2009804485 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 504187473
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1427890678 ^ var20)) {
                        var32 = 1984524792 ^ var20;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    private void m1903() {
        int var9 = 672115313 ^ 1979541242 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -558029751) {
            var9 = 2058506872 ^ var9;
            HitSelect var1 = this;
            byte var2 = (byte)(1097201393 ^ var9);
            var1.f1940 = (var2 != 0);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 187676554) {
                var9 = 1094080670 ^ var9;
                HitSelect var3 = this;
                byte var5 = (byte)(-5484144 ^ var9);
                var3.f1941 = var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 43873144) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 43873144) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (397222332 ^ var9));

                    int var16 = 1726713756 ^ var9;
                    throw new RuntimeException("double");
                }

                var9 = 1780887377 ^ var9;
                HitSelect var4 = this;
                byte var6 = (byte)(1786085694 ^ var9);
                var4.f1942 = (var6 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1403783667) {
                    var9 = 505987282 ^ var9;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1561718941) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (528331630 ^ var9)) {
                    int var13 = 1383131481 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 187676554
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (946119940 ^ var9)) {
                        var13 = 1149295867 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1403783667
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (185800683 ^ var9)) {
                            var13 = 1958426454 ^ var9;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -558029751) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1207851452 ^ var9));

            int var10000 = 1572212086 ^ var9;
            throw new IOException("double");
        }
    }

    private HitSelect.TargetState m1904(EntityPlayer par0, int par1) {
        int var31;
        label142: {
            label120: {
                var31 = 371651470 ^ 527848538 ^ 1713727490;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 2075033267) {
                    var31 = 2046106235 ^ var31;
                    HitSelect var3 = this;
                    Map var7 = var3.f1936;
                    EntityPlayer var4 = par0;
                    int var21 = var4.getEntityId();
                    Integer var22 = var21;
                    Object var8 = var7.get(var22);
                    HitSelect.TargetState var9 = (HitSelect.TargetState)var8;
                    HitSelect.TargetState var6 = var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1274630808) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1274630808) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1585138502 ^ var31));

                        int var42 = 1361724044 ^ var31;
                        throw new IOException("double");
                    }

                    var31 = 523315565 ^ var31;
                    HitSelect.TargetState var10 = var6;
                    if (var10 != null) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                case 46714885:
                                    var31 = 192963164 ^ var31;
                                    return var6;
                                case 1124354773:
                                    break;
                                case 1263834099:
                                default:
                                    break label120;
                                case 1751334451:
                                    return var6;
                            }
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1301276160) {
                        var31 ^= 1174512496;
                        Object var5 = null;
                        HitSelect.TargetState var11 = new HitSelect.TargetState(var5);
                        var6 = var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 2105736578) {
                            break label142;
                        }

                        var31 ^= 1507910677;
                        HitSelect var12 = this;
                        BooleanSetting var13 = var12.f1932;
                        byte var14 = (byte)((var13.isEnabled()) ? 1 : 0);
                        if (var14 != (374389669 ^ var31)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1299849944) {
                                break label120;
                            }

                            var31 = 247058982 ^ var31;
                            HitSelect.TargetState var15 = var6;
                            EntityPlayer var23 = par0;
                            int var24 = var23.hurtTime;
                            int var16 = HitSelect.TargetState.access$202(var15, var24);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -951366632) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -951366632) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (215325865 ^ var31));

                                int var39 = 799405436 ^ var31;
                                throw new IllegalAccessException("double");
                            }

                            var31 = 1631612992 ^ var31;
                        } else {
                            label102:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                    case 188513759:
                                        var31 ^= 1878631014;
                                        break label102;
                                    case 641579998:
                                        break;
                                    case 1484144225:
                                    default:
                                        break label142;
                                    case 2095852258:
                                        break label102;
                                }
                            }
                        }

                        HitSelect var17 = this;
                        Map var18 = var17.f1936;
                        EntityPlayer var25 = par0;
                        int var26 = var25.getEntityId();
                        Integer var27 = var26;
                        HitSelect.TargetState var28 = var6;
                        Object var19 = var18.put(var27, var28);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -850866661) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -850866661) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1233291090 ^ var31));

                            int var38 = 303397911 ^ var31;
                            throw new IllegalAccessException("double");
                        }

                        var31 = 2073593695 ^ var31;
                        return var6;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1301276160) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1341116516 ^ var31)) {
                        int var10000 = 336051054 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 294450400
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1233525224 ^ var31)) {
                            var10000 = 1213402170 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 2075033267
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (477879108 ^ var31)) {
                                var10000 = 951290442 ^ var31;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1299849944) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (651722501 ^ var31));

            int var41 = 1723758203 ^ var31;
            throw new RuntimeException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 2105736578) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (589027031 ^ var31));

        int var40 = 1679361586 ^ var31;
        throw new IllegalAccessException("double");
    }

    private void m1905() {
        int var32;
        label209: {
            label232: {
                label218: {
                    var32 = 496656208 ^ 135415232 ^ 1713727490;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1653893997) {
                        var32 = 60184595 ^ var32;
                        HitSelect var1 = this;
                        Map var6 = var1.f1936;
                        Set var7 = var6.entrySet();
                        Iterator var8 = var7.iterator();
                        Iterator var3 = var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -2116463605) {
                            break label218;
                        }

                        var32 ^= 70875556;

                        label205:
                        while (true) {
                            Iterator var9 = var3;
                            byte var10 = (byte)((var9.hasNext()) ? 1 : 0);
                            if (var10 == (1946309413 ^ var32)) {
                                var32 = m1910(var32, 1609643276);
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1609393877) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1609393877) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (885515543 ^ var32));

                                int var42 = 499209887 ^ var32;
                                throw new RuntimeException("double");
                            }

                            var32 = 164237135 ^ var32;
                            Iterator var11 = var3;
                            Object var12 = var11.next();
                            Entry var13 = (Entry)var12;
                            Entry var4 = var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -297606317) {
                                break label232;
                            }

                            var32 ^= 599272700;
                            Minecraft var14 = mc;
                            WorldClient var15 = var14.theWorld;
                            Entry var2 = var4;
                            Object var25 = var2.getKey();
                            Integer var26 = (Integer)var25;
                            int var27 = var26;
                            Entity var16 = var15.getEntityByID(var27);
                            Entity var5 = var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -209484622) {
                                break;
                            }

                            label214: {
                                var32 ^= 1653523102;
                                Entity var17 = var5;
                                byte var18 = (byte)((var17 instanceof EntityPlayer) ? 1 : 0);
                                if (var18 != (1023324680 ^ var32)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -403337151) {
                                        break label232;
                                    }

                                    var32 ^= 1968707527;
                                    Entity var19 = var5;
                                    byte var20 = (byte)((var19.isDead) ? 1 : 0);
                                    if (var20 == (1235658191 ^ var32)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1295330938) {
                                            break;
                                        }

                                        var32 ^= 2101466683;
                                        Entity var21 = var5;
                                        EntityPlayer var22 = (EntityPlayer)var21;
                                        int var23 = var22.deathTime;
                                        if (var23 == (887583732 ^ var32)) {
                                            var32 = m1910(var32, 1226954958);
                                            break label214;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1489264735) {
                                            break;
                                        }

                                        var32 ^= 667956196;
                                    } else {
                                        label182:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                                case 57380207:
                                                    break label182;
                                                case 246589671:
                                                    var32 ^= 1519511007;
                                                    break label182;
                                                case 463200447:
                                                    break;
                                                case 1170938570:
                                                default:
                                                    break label232;
                                            }
                                        }
                                    }
                                } else {
                                    label176:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                            case 88797722:
                                                break;
                                            case 103629841:
                                                var32 ^= 801763864;
                                            case 1576181731:
                                                break label176;
                                            case 1958854535:
                                            default:
                                                break label205;
                                        }
                                    }
                                }

                                Iterator var24 = var3;
                                var24.remove();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1715863424) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1715863424) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (768732956 ^ var32));

                                    int var35 = 1669781465 ^ var32;
                                    throw new IllegalAccessException("double");
                                }

                                var32 = 1861348138 ^ var32;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -298493485) {
                                break label209;
                            }

                            label157:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                    case 61904390:
                                        var32 ^= 1175077472;
                                        break label157;
                                    case 1004182581:
                                        break;
                                    case 1511246539:
                                    default:
                                        break label218;
                                    case 1700727776:
                                        break label157;
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var32) != 64831442) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var31) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var32)) {
                                    case -563655983:
                                        var32 ^= 2109735181;
                                        break;
                                    case 1928544443:
                                        var32 ^= 676495424;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 812073658) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 812073658) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1704504083 ^ var32));

                                    int var10000 = 1180150283 ^ var32;
                                    throw new IllegalAccessException("double");
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                        case 116899675:
                                        default:
                                            break label209;
                                        case 129582116:
                                            var32 ^= 839826290;
                                        case 1188371113:
                                            continue label205;
                                        case 1497443771:
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1653893997) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1366376325 ^ var32)) {
                            int var36 = 1056627049 ^ var32;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1489264735
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1221809769 ^ var32)) {
                                var36 = 1694206755 ^ var32;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1295330938
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1044762104 ^ var32)) {
                                    var36 = 1159525533 ^ var32;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -209484622
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (347390092 ^ var32)) {
                                        var36 = 1719170826 ^ var32;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -2116463605) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (705910201 ^ var32));

                int var43 = 589866445 ^ var32;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -403337151) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1415062185 ^ var32)) {
                    int var40 = 1172593729 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -297606317
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (521638844 ^ var32)) {
                        var40 = 1621569482 ^ var32;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -298493485) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1513790474 ^ var32));

        int var34 = 1410618739 ^ var32;
        throw new RuntimeException("double");
    }

    private void m1906() {
        int var7 = 816664468 ^ 1967353906 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 509263137) {
            var7 = 100385655 ^ var7;
            HitSelect var1 = this;
            Object var2 = null;
            var1.f1944 = (AttackTargetEvent)var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 830776985) {
                var7 ^= 260554502;
                HitSelect var3 = this;
                Object var4 = null;
                var3.f1945 = (EntityPlayer)var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1303994025) {
                    var7 = 1368788645 ^ var7;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1056363645) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2001641338 ^ var7)) {
                    int var10 = 1840840732 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1303994025
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (320362634 ^ var7)) {
                        var10 = 1667348023 ^ var7;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 830776985
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1144130559 ^ var7)) {
                            var10 = 1020125186 ^ var7;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 509263137) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (133006364 ^ var7));

            int var10000 = 600270325 ^ var7;
            throw new RuntimeException("double");
        }
    }

    private void m1907() {
        int var13 = 1111174246 ^ 1313658557 ^ 1713727490;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1385469643) {
            var13 = 1010268967 ^ var13;
            HitSelect var1 = this;
            Object var2 = null;
            var1.f1937 = (EntityPlayer)var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1288744974) {
                var13 = 1199921620 ^ var13;
                HitSelect var3 = this;
                Map var4 = var3.f1936;
                var4.clear();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1895464624) {
                    var13 = 321863760 ^ var13;
                    HitSelect var5 = this;
                    byte var9 = (byte)(47181946 ^ var13);
                    var5.f1938 = var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 377455568) {
                        var13 ^= 671022851;
                        HitSelect var6 = this;
                        byte var10 = (byte)(623972217 ^ var13);
                        var6.f1939 = (var10 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 696810441) {
                            var13 = 1537491525 ^ var13;
                            HitSelect var7 = this;
                            var7.m1903();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -190158365) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -190158365) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1834820657 ^ var13));

                                int var24 = 1297387553 ^ var13;
                                throw new IllegalAccessException("double");
                            }

                            var13 = 768887594 ^ var13;
                            HitSelect var8 = this;
                            var8.m1906();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1710739278) {
                                var13 = 1385352696 ^ var13;
                                return;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1710739278) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (541872683 ^ var13)) {
                            int var21 = 1235145843 ^ var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 696810441
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1813518941 ^ var13)) {
                                var21 = 871929457 ^ var13;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 377455568
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1847369125 ^ var13)) {
                                    var21 = 392496417 ^ var13;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1895464624) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1060647031 ^ var13));

                    int var20 = 851967054 ^ var13;
                    throw new IOException("double");
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1288744974) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (850307086 ^ var13));

                int var19 = 742333879 ^ var13;
                throw new IllegalAccessException("double");
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1385469643) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1425934011 ^ var13));

            int var10000 = 1457784125 ^ var13;
            throw new RuntimeException("double");
        }
    }

    static {
        f1948[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1948[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1948[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1948[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1948[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1948[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1948[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1948[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1948[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1948[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1948[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1948[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1948[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1948[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1948[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1948[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1948[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(-7914689629169844344L).nextInt();
        f1946 = 1572776249 ^ var3;
    }

    public static String nigxfskeqo(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1908() {
        return new byte[]{72, 88, 59, 73, 105, 50, 63, 30, 99, 69, 117, 99, 86, 8};
    }

    private static byte[] m1909() {
        return new byte[]{-125, -105, 13, 58, 90, 121, 6, 79, 81, 4, 69, 60, 102, 88, 113, 0, 3, 23, 92, 113};
    }

    private static int m1910(int par0, int par1) {
        return par0 ^ par1;
    }

    private enum ClickType {
        VALID_HIT,
        BLOCK_INTERACTION,
        MISSED_SWING;

        private static String f1508 = ByteBuffer.wrap(m1294()).asCharBuffer().toString();

        ClickType() {
        super(par0, par1);
            int var8 = 414764935 ^ 1143672485;
            
            String var4 = par0;
            int var5 = par1;
            

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var8)) {
                    case 56498850:
                        var8 = 1940810297 ^ var8;
                    case 367350841:
                        var8 = 1417068167 ^ 2007585436 ^ Integer.parseInt("216155904");
                        var8 = m1295(var8, 410711520);
                        return;
                    case 379685673:
                        break;
                    case 2009330007:
                    default:
                        throw new IOException();
                }
            }
        }

        // $VF: Failed to inline enum fields
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        static {
            int var19 = 1978822140 ^ 371924077 ^ Integer.parseInt("216155904");
            var19 = 534112065 ^ var19;
            String var1 = yefwjyedes(m1292(), var19);
            byte var2 = (byte)(1894699472 ^ var19);
            HitSelect.ClickType var0 = new HitSelect.ClickType();
            VALID_HIT = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -2022273405) {
                var19 ^= 1024827627;
                String var7 = yefwjyedes(m1291(), var19);
                byte var12 = (byte)(1308324154 ^ var19);
                HitSelect.ClickType var3 = new HitSelect.ClickType();
                BLOCK_INTERACTION = var3;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1876658650) {
                    var19 = 45168609 ^ var19;
                    String var8 = yefwjyedes(m1293(), var19);
                    byte var13 = (byte)(1330267864 ^ var19);
                    HitSelect.ClickType var4 = new HitSelect.ClickType();
                    MISSED_SWING = var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 2052208338) {
                        var19 = 1527114802 ^ var19;
                        byte var5 = (byte)(340765419 ^ var19);
                        HitSelect.ClickType[] var6 = new HitSelect.ClickType[var5];
                        byte var9 = (byte)(340765416 ^ var19);
                        HitSelect.ClickType var14 = VALID_HIT;
                        var6[var9] = var14;
                        byte var10 = (byte)(340765417 ^ var19);
                        HitSelect.ClickType var15 = BLOCK_INTERACTION;
                        var6[var10] = var15;
                        byte var11 = (byte)(340765418 ^ var19);
                        HitSelect.ClickType var16 = MISSED_SWING;
                        var6[var11] = var16;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 2052208338) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (17012082 ^ var19));

                    int var25 = 1203902904 ^ var19;
                    throw new IllegalAccessException("double");
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -2022273405) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1810153062 ^ var19)) {
                    int var10000 = 1118316428 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1568843968
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (473683940 ^ var19)) {
                        var10000 = 1633012730 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1876658650
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1143137313 ^ var19)) {
                            var10000 = 2064812081 ^ var19;
                            throw new IOException();
                        }
                    }
                }
            }
        }

        public static String yefwjyedes(byte[] par0, int par1) {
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
            String var29 = f1508;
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

        private static byte[] m1291() {
            return new byte[]{0, 0, 0, 17, 0, 0, 0, 0};
        }

        private static byte[] m1292() {
            return new byte[]{0, 0, 0, 9, 0, 0, 0, 17};
        }

        private static byte[] m1293() {
            return new byte[]{0, 0, 0, 12, 0, 0, 0, 26};
        }

        private static byte[] m1294() {
            return new byte[]{
                49,
                113,
                48,
                116,
                51,
                125,
                52,
                114,
                53,
                126,
                49,
                108,
                48,
                113,
                51,
                124,
                52,
                101,
                53,
                112,
                49,
                97,
                48,
                121,
                51,
                113,
                52,
                101,
                53,
                124,
                49,
                124,
                48,
                118,
                49,
                110,
                57,
                117,
                54,
                117,
                57,
                125,
                55,
                118,
                49,
                103,
                57,
                124,
                54,
                112,
                57,
                96,
                49,
                126,
                51,
                121,
                50,
                101,
                55,
                107,
                54,
                115,
                49,
                119,
                51,
                111,
                50,
                101,
                55,
                111,
                54,
                127,
                49,
                125,
                51,
                119
            };
        }

        private static int m1295(int par0, int par1) {
            return par1 ^ par0;
        }
    }

    private static final class TargetState {
        private boolean f2538;
        private int f2539;
        private int f2540;
        private int f2541;
        private int f2542;
        private int f2543;
        private int f2544;
        private int f2545;
        private static int f2546;
        private transient int f2547;
        private static String[] f2548 = new String[15];

        private TargetState() {
        super();
            int var14 = 1933448512 ^ 1658983740;
            
            
            var14 = m2630(var14, 435017209);
            var14 = 1889032377 ^ 695693971 ^ Integer.parseInt("1373568943");
            this.f2547 = 1444689181 ^ f2546;

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                    case 128888861:
                        var14 ^= 1551793306;
                    case 526071046:
                        var14 = 2090962218 ^ var14;
                        HitSelect.TargetState var3 = this;
                        byte var2 = -1;
                        var3.f2539 = var2;
                        var14 = 897701934 ^ var14;
                        HitSelect.TargetState var4 = this;
                        byte var8 = -1;
                        var4.f2540 = var8;
                        var14 = 779132197 ^ var14;
                        HitSelect.TargetState var5 = this;
                        byte var9 = -1;
                        var5.f2541 = var9;
                        var14 = 1443933930 ^ var14;
                        HitSelect.TargetState var6 = this;
                        byte var10 = -1;
                        var6.f2542 = var10;
                        var14 = 1945915636 ^ var14;
                        HitSelect.TargetState var7 = this;
                        byte var11 = -1;
                        var7.f2544 = var11;
                        return;
                    case 1422190944:
                        break;
                    case 1939446373:
                    default:
                        throw new RuntimeException();
                }
            }
        }

        static {
            f2548[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2548[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2548[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
            f2548[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
            f2548[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
            f2548[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
            f2548[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
            f2548[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f2548[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f2548[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f2548[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
            f2548[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
            f2548[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
            f2548[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2548[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
            int var3 = new Random(9075262090575916823L).nextInt();
            f2546 = 964343390 ^ var3;
        }

        public static String scdacteojq(byte[] par0, byte[] par1, int par2) {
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

        private static byte[] m2629() {
            return new byte[]{
                2,
                70,
                17,
                14,
                125,
                64,
                16,
                56,
                60,
                26,
                109,
                13,
                12,
                53,
                16,
                10,
                88,
                14,
                14,
                74,
                28,
                8,
                123,
                80,
                79,
                57,
                52,
                107,
                26,
                61,
                59,
                6,
                93,
                107,
                107,
                59,
                89,
                119,
                24,
                5,
                83,
                73,
                61,
                24,
                94,
                59,
                40,
                73
            };
        }

        private static int m2630(int par0, int par1) {
            return par1 ^ par0;
        }
    }
}
