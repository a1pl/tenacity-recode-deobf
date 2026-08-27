package dev.tenacity.module.impl.misc;


import dev.tenacity.utils.misc.RawMouseUtil;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.module.ModuleManager;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.player.ChatUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MouseHelper;
import org.lwjglx.input.Mouse;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class DelayRemover extends Module {
    private static Field f3000;
    private MultipleBoolSetting f3001;
    private BooleanSetting f3002;
    private DelayRemover.RawMouseHelper f3003;
    private RawMouseUtil f3004;
    private MouseHelper f3005;
    private boolean f3006;
    private static int f3007;
    private transient int f3008;
    private static String[] f3009 = new String[15];

    public DelayRemover() {
        super("DelayRemover", Category.MISC, "Removes jump/click delays and optionally enables raw mouse input.");
        int var65 = 752212109 ^ 1684239420;
        
        String var2 = "DelayRemover";
        Category var3 = Category.MISC;
        String var4 = "Removes jump/click delays and optionally enables raw mouse input.";
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var65)) {
                case 216114720:
                    var65 = 1858787924 ^ var65;
                case 1185902026:
                    var65 = 1591081945 ^ 1772429460 ^ Integer.parseInt("286043560");
                    this.f3008 = 818308805 ^ f3007;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var65)) {
                            case 95880598:
                                break;
                            case 177274919:
                                var65 ^= 1854792034;
                            case 875388336:
                                break label25;
                            case 2020587871:
                            default:
                                throw new IllegalAccessException();
                        }
                    }
                case 1688634465:
                default:
                    throw new IllegalAccessException();
                case 1896996635:
            }
        }

        var65 = 1928842880 ^ var65;
        DelayRemover var10 = this;
        String var21 = "Settings";
        byte var5 = 8;
        BooleanSetting[] var28 = new BooleanSetting[var5];
        byte var6 = 0;
        String var8 = "NoJumpDelay";
        boolean var9 = true;
        BooleanSetting var7 = new BooleanSetting(var8, var9);
        var28[var6] = var7;
        byte var35 = 1;
        String var49 = "NoClickDelay";
        boolean var56 = true;
        BooleanSetting var42 = new BooleanSetting(var49, var56);
        var28[var35] = var42;
        byte var36 = 2;
        String var50 = "NoSwordBlockDelay";
        boolean var57 = true;
        BooleanSetting var43 = new BooleanSetting(var50, var57);
        var28[var36] = var43;
        byte var37 = 3;
        String var51 = "FastBreakStart";
        boolean var58 = false;
        BooleanSetting var44 = new BooleanSetting(var51, var58);
        var28[var37] = var44;
        byte var38 = 4;
        String var52 = "NoInventoryDelay";
        boolean var59 = true;
        BooleanSetting var45 = new BooleanSetting(var52, var59);
        var28[var38] = var45;
        byte var39 = 5;
        String var53 = "NoRodDelay";
        boolean var60 = false;
        BooleanSetting var46 = new BooleanSetting(var53, var60);
        var28[var39] = var46;
        byte var40 = 6;
        String var54 = "FastHotbarSwitch";
        boolean var61 = true;
        BooleanSetting var47 = new BooleanSetting(var54, var61);
        var28[var40] = var47;
        byte var41 = 7;
        String var55 = "RawMouseInput";
        boolean var62 = false;
        BooleanSetting var48 = new BooleanSetting(var55, var62);
        var28[var41] = var48;
        MultipleBoolSetting var15 = new MultipleBoolSetting(var21, var28);
        var10.f3001 = var15;
        var65 = 1655480875 ^ var65;
        DelayRemover var11 = this;
        String var22 = "Status Messages";
        boolean var29 = true;
        BooleanSetting var16 = new BooleanSetting(var22, var29);
        var11.f3002 = var16;
        var65 = 274509054 ^ var65;
        DelayRemover var12 = this;
        DelayRemover var23 = this;
        Object var30 = null;
        DelayRemover.RawMouseHelper var17 = new DelayRemover.RawMouseHelper(var23, var30);
        var12.f3003 = var17;
        var65 = 21554547 ^ var65;
        DelayRemover var13 = this;
        DelayRemover var24 = this;
        Consumer var25 = var24::m3137;
        RawMouseUtil var18 = new RawMouseUtil(var25);
        var13.f3004 = var18;
        var65 = 515605677 ^ var65;
        DelayRemover var14 = this;
        byte var19 = 2;
        Setting[] var20 = new Setting[var19];
        byte var26 = 0;
        DelayRemover var31 = this;
        MultipleBoolSetting var32 = var31.f3001;
        var20[var26] = var32;
        byte var27 = 1;
        DelayRemover var33 = this;
        BooleanSetting var34 = var33.f3002;
        var20[var27] = var34;
        var14.addSettings(var20);
        var65 = 820361281 ^ var65;
    }

    @Override
    public void onEnable() {
        int var9 = 1572028574 ^ 501860697 ^ 578353723;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 286498787) {
            var9 ^= 73627245;
            DelayRemover var1 = this;
            var1.onEnable();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 839396491) {
                var9 ^= 1082978204;
                DelayRemover var3 = this;
                MultipleBoolSetting var4 = var3.f3001;
                String var2 = ipoihaveij(m3143(), m3139(), var9);
                byte var5 = (byte)((var4.isEnabled(var2)) ? 1 : 0);
                if (var5 == (651029005 ^ var9)) {
                    var9 = 163569481 ^ var9;
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 913264745) {
                    var9 ^= 64304420;
                    DelayRemover var6 = this;
                    var6.m3135();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 684128585) {
                        var9 = 174778989 ^ var9;
                        return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 286498787) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1675146751 ^ var9)) {
                int var10000 = 1393671359 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 913264745
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1051308813 ^ var9)) {
                    var10000 = 1585737922 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 684128585
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (291731585 ^ var9)) {
                        var10000 = 35355447 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 839396491
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (683652876 ^ var9)) {
                            var10000 = 1044060211 ^ var9;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var5 = 1048171356 ^ 81059322 ^ 578353723;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -961567512) {
            var5 = 574938444 ^ var5;
            DelayRemover var1 = this;
            var1.m3136();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -729198967) {
                var5 = 45255867 ^ var5;
                DelayRemover var2 = this;
                var2.onDisable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1055052975) {
                    var5 = 1444029555 ^ var5;
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1055052975) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (289660568 ^ var5));

                    int var11 = 446150473 ^ var5;
                    throw new IllegalAccessException("double");
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -729198967) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (117688350 ^ var5));

                int var10 = 2040510922 ^ var5;
                throw new IOException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1905002699) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (9424218 ^ var5)) {
                    int var10000 = 1515577422 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -961567512
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (383644036 ^ var5)) {
                        var10000 = 1652544535 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        int var47;
        label229: {
            label228: {
                label227: {
                    var47 = 381570304 ^ 1781427021 ^ 578353723;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -146349134) {
                        var47 = 1797803058 ^ var47;
                        DelayRemover var2 = this;
                        var2.m3134();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1375436255) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1375436255) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1574781564 ^ var47));

                            int var74 = 322336802 ^ var47;
                            throw new RuntimeException("double");
                        }

                        var47 = 722107919 ^ var47;
                        Minecraft var4 = mc;
                        EntityPlayerSP var5 = var4.thePlayer;
                        if (var5 == null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -162041256) {
                                var47 = 780506580 ^ var47;
                                return;
                            }
                        } else {
                            label232: {
                                var47 = m3153(var47, 1686597586);
                                DelayRemover var6 = this;
                                MultipleBoolSetting var7 = var6.f3001;
                                String var3 = ipoihaveij(m3144(), m3139(), var47);
                                byte var8 = (byte)((var7.isEnabled(var3)) ? 1 : 0);
                                if (var8 != (2051899801 ^ var47)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -764670773) {
                                        break label229;
                                    }

                                    var47 ^= 965581320;
                                    byte var9 = (byte)(1136663441 ^ var47);
                                    m3133(var9);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 503372938) {
                                        break label232;
                                    }

                                    var47 ^= 517418002;
                                } else {
                                    var47 = m3153(var47, 660256282);
                                }

                                DelayRemover var10 = this;
                                MultipleBoolSetting var11 = var10.f3001;
                                String var36 = ipoihaveij(m3146(), m3139(), var47);
                                byte var12 = (byte)((var11.isEnabled(var36)) ? 1 : 0);
                                if (var12 != (1561802627 ^ var47)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -390480870) {
                                        break label228;
                                    }

                                    var47 = 1692855996 ^ var47;
                                    Minecraft var13 = mc;
                                    byte var37 = (byte)(972151103 ^ var47);
                                    var13.leftClickCounter = var37;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -812725767) {
                                        break label227;
                                    }

                                    var47 = 769385345 ^ var47;
                                } else {
                                    label215:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                            case 54823974:
                                            default:
                                                break label232;
                                            case 73180826:
                                                var47 ^= 1228737853;
                                            case 509686183:
                                                break label215;
                                            case 1414696764:
                                        }
                                    }
                                }

                                DelayRemover var14 = this;
                                MultipleBoolSetting var15 = var14.f3001;
                                String var38 = ipoihaveij(m3147(), m3139(), var47);
                                byte var16 = (byte)((var15.isEnabled(var38)) ? 1 : 0);
                                if (var16 != (338311870 ^ var47)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1588472336) {
                                        break label229;
                                    }

                                    var47 = 1283884334 ^ var47;
                                    Minecraft var17 = mc;
                                    GuiScreen var18 = var17.currentScreen;
                                    if (var18 == null) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -983171966) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -983171966) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1239946692 ^ var47));

                                            int var10000 = 802481624 ^ var47;
                                            throw new IOException("double");
                                        }

                                        var47 = 695154766 ^ var47;
                                        Minecraft var19 = mc;
                                        byte var39 = (byte)(1908639710 ^ var47);
                                        var19.leftClickCounter = var39;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1910751501) {
                                            break label227;
                                        }

                                        var47 = 1254405309 ^ var47;
                                    } else {
                                        var47 = m3153(var47, 1672187123);
                                    }
                                } else {
                                    var47 = m3153(var47, 791480797);
                                }

                                DelayRemover var20 = this;
                                MultipleBoolSetting var21 = var20.f3001;
                                String var40 = ipoihaveij(m3148(), m3139(), var47);
                                byte var22 = (byte)((var21.isEnabled(var40)) ? 1 : 0);
                                if (var22 != (990327651 ^ var47)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -667313383) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -667313383) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (454283493 ^ var47));

                                        int var61 = 543701175 ^ var47;
                                        throw new RuntimeException("double");
                                    }

                                    var47 = 1068941702 ^ var47;
                                    Minecraft var23 = mc;
                                    PlayerControllerMP var24 = var23.playerController;
                                    byte var41 = (byte)(78770917 ^ var47);
                                    var24.blockHitDelay = var41;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 630167336) {
                                        break label232;
                                    }

                                    var47 = 1193523858 ^ var47;
                                } else {
                                    var47 = 2023062292 ^ var47;
                                }

                                DelayRemover var25 = this;
                                MultipleBoolSetting var26 = var25.f3001;
                                String var42 = ipoihaveij(m3145(), m3139(), var47);
                                byte var27 = (byte)((var26.isEnabled(var42)) ? 1 : 0);
                                if (var27 == (1133660279 ^ var47)) {
                                    var47 = m3153(var47, 871518735);
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 479347642) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 479347642) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (195354928 ^ var47));

                                    int var68 = 2069679926 ^ var47;
                                    throw new RuntimeException("double");
                                }

                                var47 = 1488459536 ^ var47;
                                Minecraft var28 = mc;
                                EntityPlayerSP var29 = var28.thePlayer;
                                ItemStack var30 = var29.getHeldItem();
                                if (var30 == null) {
                                    var47 = m3153(var47, 1800029471);
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -648873160) {
                                    break label227;
                                }

                                var47 = 1846202823 ^ var47;
                                Minecraft var31 = mc;
                                EntityPlayerSP var32 = var31.thePlayer;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1459325693) {
                                    break label228;
                                }

                                var47 ^= 1265818740;
                                ItemStack var33 = var32.getHeldItem();
                                Item var34 = var33.getItem();
                                ItemFishingRod var43 = Items.fishing_rod;
                                if (var34 != var43) {
                                    var47 = m3153(var47, 1311918252);
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -225274207) {
                                    var47 = 123377070 ^ var47;
                                    Minecraft var35 = mc;
                                    byte var44 = (byte)(956876666 ^ var47);
                                    var35.rightClickDelayTimer = var44;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -934921263) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -934921263) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1711049797 ^ var47));

                                        int var62 = 1273763616 ^ var47;
                                        throw new IOException("double");
                                    }

                                    var47 = 1231609090 ^ var47;
                                    return;
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -162041256) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1437388099 ^ var47)) {
                            int var69 = 1824461380 ^ var47;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -146349134
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (997597614 ^ var47)) {
                                var69 = 930056649 ^ var47;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -225274207
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2108342593 ^ var47)) {
                                    var69 = 366681659 ^ var47;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 503372938
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (16836953 ^ var47)) {
                                        var69 = 1561689481 ^ var47;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 630167336
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (764184159 ^ var47)) {
                                            var69 = 696668073 ^ var47;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1910751501) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1885713465 ^ var47)) {
                        int var65 = 1905411765 ^ var47;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -648873160
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (8765181 ^ var47)) {
                            var65 = 2050538212 ^ var47;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -812725767
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1579318506 ^ var47)) {
                                var65 = 521505405 ^ var47;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1459325693) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (690200131 ^ var47)) {
                    int var63 = 223318504 ^ var47;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -390480870
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1919712140 ^ var47)) {
                        var63 = 187272504 ^ var47;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1588472336) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1887930744 ^ var47)) {
                int var59 = 1147536217 ^ var47;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -764670773
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1277280050 ^ var47)) {
                    var59 = 1233750608 ^ var47;
                    throw new IOException("double");
                }
            }
        }
    }

    public static boolean isDelayEnabled(String par0) {
        int var23;
        label150: {
            label158: {
                var23 = 316251939 ^ 969345274 ^ 314481918;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -855615175) {
                    var23 ^= 1184715105;
                    Client var1 = Client.INSTANCE;
                    ModuleManager var4 = var1.getModuleCollection();
                    Class<DelayRemover> var2 = DelayRemover.class;
                    Module var5 = var4.getModule(var2);
                    DelayRemover var6 = (DelayRemover)var5;
                    DelayRemover var3 = var6;
                    label145:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -102051277) {
                        var23 ^= 550644246;
                        DelayRemover var7 = var3;
                        if (var7 != null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -8682878) {
                                break label145;
                            }

                            var23 ^= 1799207743;
                            DelayRemover var8 = var3;
                            byte var9 = (byte)((var8.isEnabled()) ? 1 : 0);
                            if (var9 != (886229871 ^ var23)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1500095623) {
                                    break label145;
                                }

                                var23 = 1652616656 ^ var23;
                                DelayRemover var10 = var3;
                                MultipleBoolSetting var11 = var10.f3001;
                                String var17 = par0;
                                BooleanSetting var12 = var11.getSetting(var17);
                                if (var12 != null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1299106310) {
                                        break label158;
                                    }

                                    var23 ^= 1336581402;
                                    DelayRemover var13 = var3;
                                    MultipleBoolSetting var14 = var13.f3001;
                                    String var18 = par0;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -809116376) {
                                        break label158;
                                    }

                                    var23 ^= 230723648;
                                    byte var15 = (byte)((var14.isEnabled(var18)) ? 1 : 0);
                                    if (var15 != (339225573 ^ var23)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1581162712) {
                                            break label150;
                                        }

                                        var23 ^= 588946152;
                                        byte var16 = (byte)(925020428 ^ var23);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1189771159) {
                                            var23 = m3153(var23, 1524052679);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var23) != 84656802) {
                                                    throw null;
                                                }

                                                throw new IOException();
                                            } catch (IOException var22) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var23)) {
                                                    case -848977997:
                                                        var23 = 877643281 ^ var23;
                                                        break;
                                                    case 1873550931:
                                                        var23 = 538375725 ^ var23;
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1864085306) {
                                                var23 = m3153(var23, 88015460);
                                                return (var16 != 0);
                                            }
                                            break label150;
                                        }
                                        break label158;
                                    }

                                    label134:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                                            case 120373555:
                                                var23 ^= 1384682392;
                                                break label134;
                                            case 810275715:
                                                break;
                                            case 1168680313:
                                                break label134;
                                            case 1178477954:
                                            default:
                                                break label158;
                                        }
                                    }
                                } else {
                                    var23 ^= 283287234;
                                }
                            } else {
                                var23 = 1919054610 ^ var23;
                            }
                        } else {
                            var23 = 425707565 ^ var23;
                        }

                        byte var39 = (byte)(1185986685 ^ var23);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 897958890) {
                            var23 = 242012158 ^ var23;
                            return (var39 != 0);
                        }
                        break label158;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -102051277) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (2146135626 ^ var23)) {
                        int var28 = 1239404033 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -848977997
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (526624231 ^ var23)) {
                            var28 = 872933325 ^ var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1873550931
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1613884457 ^ var23)) {
                                var28 = 2115382256 ^ var23;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -8682878
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (2015964032 ^ var23)) {
                                    var28 = 675085427 ^ var23;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -855615175
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1565050316 ^ var23)) {
                                        var28 = 977454812 ^ var23;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1500095623
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1144829865 ^ var23)) {
                                            var28 = 474104157 ^ var23;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 897958890) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (77039573 ^ var23)) {
                    int var34 = 1820288291 ^ var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1299106310
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1410634288 ^ var23)) {
                        var34 = 753769067 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1189329946
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1172331425 ^ var23)) {
                            var34 = 930447760 ^ var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1189771159
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1653135595 ^ var23)) {
                                var34 = 931294810 ^ var23;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -809116376
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (688743271 ^ var23)) {
                                    var34 = 1598155611 ^ var23;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1864085306) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (2005237717 ^ var23)) {
                int var10000 = 1423958923 ^ var23;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1581162712
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1081714229 ^ var23)) {
                    var10000 = 1886989164 ^ var23;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    private static void m3133(int par0) {
        int var16;
        label239: {
            label206: {
                label205: {
                    label204: {
                        label203: {
                            label202: {
                                label225: {
                                    label216: {
                                        var16 = 1220346561 ^ 1500359520 ^ 314481918;
                                        label183:
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 460434168) {
                                            var16 ^= 5880783;

                                            label197: {
                                                try {
                                                    Field var1 = f3000;
                                                    if (var1 == null) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 431780992) {
                                                            break label225;
                                                        }

                                                        var16 ^= 721994868;
                                                        Class<EntityLivingBase> var5 = EntityLivingBase.class;
                                                        String var2 = ipoihaveij(m3140(), m3139(), var16);
                                                        Field var6 = var5.getDeclaredField(var2);
                                                        f3000 = var6;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1106925345) {
                                                            break label239;
                                                        }

                                                        var16 ^= 837967545;
                                                        Field var7 = f3000;
                                                        byte var10 = (byte)(432870492 ^ var16);
                                                        var7.setAccessible((var10 != 0));
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -832003352) {
                                                            break label183;
                                                        }

                                                        var16 ^= 1622831920;
                                                        break label197;
                                                    }
                                                } catch (ReflectiveOperationException var20) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var16)) {
                                                        case -876922005:
                                                            break label204;
                                                        case -832003352:
                                                            break label202;
                                                        case 431780992:
                                                            break label203;
                                                        case 1106925345:
                                                            break label205;
                                                        default:
                                                            throw new IOException("Error in hash");
                                                    }
                                                }

                                                label191:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                                                        case 50599568:
                                                            var16 ^= 2051074557;
                                                            break label191;
                                                        case 193492281:
                                                            break;
                                                        case 457020044:
                                                        default:
                                                            break label216;
                                                        case 1341439997:
                                                            break label191;
                                                    }
                                                }
                                            }

                                            try {
                                                Field var8 = f3000;
                                                Minecraft var11 = mc;
                                                EntityPlayerSP var12 = var11.thePlayer;
                                                int var3 = par0;
                                                Integer var13 = var3;
                                                var8.set(var12, var13);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -876922005) {
                                                    break label225;
                                                }

                                                var16 ^= 1079557105;
                                            } catch (ReflectiveOperationException var19) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var16)) {
                                                    case -876922005:
                                                        break label204;
                                                    case -832003352:
                                                        break label202;
                                                    case 431780992:
                                                        break label203;
                                                    case 1106925345:
                                                        break label205;
                                                    default:
                                                        throw new IOException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -914430751) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                                                        case 123646680:
                                                            break;
                                                        case 248283713:
                                                            var16 ^= 1782658614;
                                                        case 1057954252:
                                                            label240: {
                                                                label140: {
                                                                    label139: {
                                                                        try {
                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)
                                                                                != 27702727) {
                                                                                throw null;
                                                                            }
                                                                        } catch (RuntimeException var18) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var16
                                                                            )) {
                                                                                case -1686678190:
                                                                                    break label139;
                                                                                case -515135862:
                                                                                    break label140;
                                                                                default:
                                                                                    throw new IOException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }

                                                                        try {
                                                                            throw new RuntimeException();
                                                                        } catch (RuntimeException var17) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var16
                                                                            )) {
                                                                                case -1686678190:
                                                                                    break;
                                                                                case -515135862:
                                                                                    break label140;
                                                                                default:
                                                                                    throw new IOException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }
                                                                    }

                                                                    var16 ^= 787411257;
                                                                    break label240;
                                                                }

                                                                var16 = m3153(var16, 564752194);
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -335487845) {
                                                                var16 = m3153(var16, 81737922);
                                                                return;
                                                            }
                                                            break label239;
                                                        case 1889393900:
                                                        default:
                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var16)
                                                                        != -1686678190
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16)
                                                                    == (1932543924 ^ var16)) {
                                                                    int var25 = 1438349845 ^ var16;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16)
                                                                            == -515135862
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16)
                                                                            == (55524187 ^ var16)) {
                                                                        var25 = 555729776 ^ var16;
                                                                        throw new IOException("double");
                                                                    }
                                                                }
                                                            }
                                                    }
                                                }
                                            }
                                            break label216;
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 460434168) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (2001950919 ^ var16)) {
                                                int var27 = 263222035 ^ var16;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -832003352
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1614736 ^ var16)) {
                                                    var27 = 1599428894 ^ var16;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -914430751) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (72027362 ^ var16));

                                    int var24 = 960707779 ^ var16;
                                    throw new IOException("double");
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -876922005) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1969958641 ^ var16)) {
                                        int var31 = 1601639763 ^ var16;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 431780992
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (691551745 ^ var16)) {
                                            var31 = 163437680 ^ var16;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            var16 = m3153(var16, 1919506167);
                            break label206;
                        }

                        var16 = 1754516538 ^ var16;
                        break label206;
                    }

                    var16 = 315827655 ^ var16;
                    break label206;
                }

                var16 = 1134233678 ^ var16;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1562514771) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1562514771) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (1868495808 ^ var16));

                int var10000 = 601650150 ^ var16;
                throw new IOException("double");
            }

            var16 = 318464507 ^ var16;
            return;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1106925345) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1589833114 ^ var16)) {
                int var29 = 1062341011 ^ var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -335487845
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1962866246 ^ var16)) {
                    var29 = 1642453147 ^ var16;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    public void rescan() {
        int var7 = 2138713119 ^ 1495664868 ^ 578353723;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 556201472) {
            var7 = 647256288 ^ var7;
            DelayRemover var1 = this;
            RawMouseUtil var3 = var1.f3004;
            var3.requestRescan();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 360984833) {
                var7 = 38178951 ^ var7;
                DelayRemover var4 = this;
                String var2 = ipoihaveij(m3149(), m3139(), var7);
                var4.m3137(var2);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 129021241) {
                    var7 = 209926647 ^ var7;
                } else {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1672051329) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1720741158 ^ var7)) {
                            int var12 = 231769832 ^ var7;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 129021241
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (554063356 ^ var7)) {
                                var12 = 2100743103 ^ var7;
                                throw new IOException();
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 360984833) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1843041318 ^ var7));

                int var11 = 1762369374 ^ var7;
                throw new IOException("double");
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 556201472) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1429962959 ^ var7));

            int var10000 = 1954954568 ^ var7;
            throw new IllegalAccessException("double");
        }
    }

    private void m3134() {
        int var20;
        label179: {
            label178: {
                label177: {
                    var20 = 546479377 ^ 579148830 ^ 578353723;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 58448289) {
                        var20 = 1669651164 ^ var20;
                        DelayRemover var1 = this;
                        MultipleBoolSetting var3 = var1.f3001;
                        String var2 = ipoihaveij(m3150(), m3139(), var20);
                        byte var4 = (byte)((var3.isEnabled(var2)) ? 1 : 0);
                        if (var4 == (1139515880 ^ var20)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                    case 60344922:
                                        var20 ^= 1300114429;
                                    case 32624460:
                                        DelayRemover var10 = this;
                                        byte var11 = (byte)((var10.f3006) ? 1 : 0);
                                        if (var11 == (244681237 ^ var20)) {
                                            var20 = 2139455204 ^ var20;
                                            return;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1957449896) {
                                            var20 = 1547259064 ^ var20;
                                            DelayRemover var12 = this;
                                            var12.m3136();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1788463766) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1788463766) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1209380750 ^ var20)
                                                );

                                                int var36 = 1496625836 ^ var20;
                                                throw new IOException("double");
                                            }

                                            var20 = 599536220 ^ var20;
                                            return;
                                        }
                                    case 496753079:
                                    default:
                                        break label177;
                                    case 1619863817:
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 526192450) {
                            break label178;
                        }

                        var20 = 693016337 ^ var20;
                        DelayRemover var5 = this;
                        byte var6 = (byte)((var5.f3006) ? 1 : 0);
                        if (var6 != (1789212409 ^ var20)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1428797387) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1713649294) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1562434074 ^ var20)) {
                                        int var10000 = 1315673211 ^ var20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1428797387
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1340583789 ^ var20)) {
                                            var10000 = 1765194965 ^ var20;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            var20 = 2126750765 ^ var20;
                            Minecraft var7 = mc;
                            MouseHelper var8 = var7.mouseHelper;
                            DelayRemover var13 = this;
                            DelayRemover.RawMouseHelper var14 = var13.f3003;
                            if (var8 == var14) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                        case 116608377:
                                            break;
                                        case 126265372:
                                            var20 = 1702258213 ^ var20;
                                            return;
                                        case 1001153841:
                                            return;
                                        case 1724641731:
                                        default:
                                            break label178;
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1556834656) {
                                break label177;
                            }

                            var20 = 1447379295 ^ var20;
                        } else {
                            label139:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                    case 45955893:
                                        break label139;
                                    case 245395495:
                                        var20 ^= 679929202;
                                        break label139;
                                    case 998115335:
                                        break;
                                    case 1888201011:
                                    default:
                                        break label179;
                                }
                            }
                        }

                        DelayRemover var9 = this;
                        var9.m3135();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 287218778) {
                            break label179;
                        }

                        var20 = m3153(var20, 1833107332);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 197945916) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var18) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                case -1713649294:
                                    var20 = m3153(var20, 898098495);
                                    break;
                                case 2064212089:
                                    var20 = 1239265310 ^ var20;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 904192139) {
                            label164:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                    case 53466564:
                                    default:
                                        break label164;
                                    case 69845458:
                                        return;
                                    case 118294748:
                                        var20 = 397175008 ^ var20;
                                        return;
                                    case 1500495681:
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 904192139) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1555026643 ^ var20)) {
                            int var28 = 1765253702 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 58448289
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (595877970 ^ var20)) {
                                var28 = 907574522 ^ var20;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1957449896) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1528898999 ^ var20)) {
                        int var34 = 379243999 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1556834656
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (162079749 ^ var20)) {
                            var34 = 2133159771 ^ var20;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 2064212089) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1987612595 ^ var20)) {
                    int var31 = 1233952232 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 526192450
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (924978511 ^ var20)) {
                        var31 = 909171527 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -2004375669
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1844483695 ^ var20)) {
                            var31 = 217426018 ^ var20;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 287218778) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (765139194 ^ var20));

        int var30 = 624336542 ^ var20;
        throw new RuntimeException("double");
    }

    private void m3135() {
        int var24;
        label86: {
            label85: {
                var24 = 650861322 ^ 57887918 ^ 578353723;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1040674040) {
                    var24 = 608615265 ^ var24;
                    DelayRemover var1 = this;
                    RawMouseUtil var3 = var1.f3004;
                    var3.clearDeltas();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 473085937) {
                        break label85;
                    }

                    var24 ^= 72631927;
                    Minecraft var4 = mc;
                    MouseHelper var5 = var4.mouseHelper;
                    DelayRemover var2 = this;
                    DelayRemover.RawMouseHelper var12 = var2.f3003;
                    if (var5 != var12) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1049658441) {
                            break label85;
                        }

                        var24 = 1290337174 ^ var24;
                        DelayRemover var6 = this;
                        Minecraft var13 = mc;
                        MouseHelper var14 = var13.mouseHelper;
                        var6.f3005 = var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1507285243) {
                            break label86;
                        }

                        var24 = 1495360578 ^ var24;
                    } else {
                        var24 = m3153(var24, 365535188);
                    }

                    Minecraft var7 = mc;
                    DelayRemover var15 = this;
                    DelayRemover.RawMouseHelper var16 = var15.f3003;
                    var7.mouseHelper = var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1864598807) {
                        break label85;
                    }

                    var24 = 1653883406 ^ var24;
                    DelayRemover var8 = this;
                    byte var17 = (byte)(1351601490 ^ var24);
                    var8.f3006 = (var17 != 0);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -2072089958) {
                        var24 = 1454510238 ^ var24;
                        DelayRemover var9 = this;
                        RawMouseUtil var10 = var9.f3004;
                        byte var18 = (byte)(104717772 ^ var24);
                        var10.setActive((var18 != 0));
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 837742184) {
                            break label86;
                        }

                        var24 = 1612719937 ^ var24;
                        DelayRemover var11 = this;
                        String var19 = ipoihaveij(m3151(), m3139(), var24);
                        var11.m3137(var19);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 821023843) {
                            var24 = 398164773 ^ var24;
                            return;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -2072089958) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1693078412 ^ var24)) {
                        int var10000 = 542968361 ^ var24;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 821023843
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (333168307 ^ var24)) {
                            var10000 = 997046169 ^ var24;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1040674040
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (63579428 ^ var24)) {
                                var10000 = 1713539155 ^ var24;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1864598807) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1373390223 ^ var24)) {
                    int var30 = 695336918 ^ var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1925984949
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (774387498 ^ var24)) {
                        var30 = 1347608187 ^ var24;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 473085937
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1177150072 ^ var24)) {
                            var30 = 1418902509 ^ var24;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1049658441
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1871312132 ^ var24)) {
                                var30 = 1232784336 ^ var24;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 837742184) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (570534320 ^ var24)) {
                int var28 = 1885031320 ^ var24;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1507285243
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1565109264 ^ var24)) {
                    var28 = 375775021 ^ var24;
                    throw new IOException("double");
                }
            }
        }
    }

    private void m3136() {
        int var21 = 700095008 ^ 1966415519 ^ 578353723;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -138677213) {
            var21 = 1145027658 ^ var21;
            DelayRemover var1 = this;
            RawMouseUtil var3 = var1.f3004;
            byte var2 = (byte)(986235598 ^ var21);
            var3.setActive((var2 != 0));
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -700049807) {
                label171: {
                    var21 = 711915777 ^ var21;
                    Minecraft var4 = mc;
                    MouseHelper var5 = var4.mouseHelper;
                    DelayRemover var10 = this;
                    DelayRemover.RawMouseHelper var11 = var10.f3003;
                    if (var5 == var11) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -2060329352) {
                            break label171;
                        }

                        var21 = 298788505 ^ var21;
                        Minecraft var6 = mc;
                        DelayRemover var12 = this;
                        MouseHelper var13 = var12.f3005;
                        MouseHelper var18;
                        if (var13 == null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 189328048) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 189328048) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (562430855 ^ var21));

                                int var34 = 494025728 ^ var21;
                                throw new IllegalAccessException("double");
                            }

                            var21 = 1015124374 ^ var21;
                            var18 = new MouseHelper();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -280730111) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -280730111) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (1473621994 ^ var21));

                                int var33 = 1563119007 ^ var21;
                                throw new RuntimeException("double");
                            }

                            var21 = m3153(var21, 888838073);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var21) != 26418216) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var22) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var21)) {
                                    case 1217453000:
                                        var21 = 1617276191 ^ var21;
                                        break;
                                    case 1761930273:
                                        var21 = 1146563554 ^ var21;
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1270723379) {
                                break label171;
                            }

                            var21 = m3153(var21, 2088911474);
                        } else {
                            var21 = m3153(var21, 1724375578);
                            DelayRemover var14 = this;
                            var18 = var14.f3005;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1031273059) {
                                break label171;
                            }

                            var21 = 1918569304 ^ var21;
                        }

                        var6.mouseHelper = var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1347444576) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1347444576) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (2074565436 ^ var21)) {
                                    int var35 = 218382099 ^ var21;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1217453000
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1757671297 ^ var21)) {
                                        var35 = 2025642993 ^ var21;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        var21 = 1128016510 ^ var21;
                    } else {
                        var21 = 1181738405 ^ var21;
                    }

                    DelayRemover var7 = this;
                    Object var15 = null;
                    var7.f3005 = (MouseHelper)var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1236339886) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1236339886) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (1597104103 ^ var21));

                        int var44 = 1778815275 ^ var21;
                        throw new IOException("double");
                    }

                    var21 = 1695373295 ^ var21;
                    DelayRemover var8 = this;
                    byte var16 = (byte)(868518277 ^ var21);
                    var8.f3006 = (var16 != 0);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1641788375) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1641788375) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (512509869 ^ var21)) {
                                int var42 = 2060308099 ^ var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1772803871
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1104354560 ^ var21)) {
                                    var42 = 1524636307 ^ var21;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    var21 = 1174331935 ^ var21;
                    DelayRemover var9 = this;
                    String var17 = ipoihaveij(m3152(), m3139(), var21);
                    var9.m3137(var17);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1311548205) {
                        var21 = 1156632198 ^ var21;
                        return;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1031273059) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (588978413 ^ var21)) {
                        int var37 = 288501537 ^ var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1311548205
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1623300922 ^ var21)) {
                            var37 = 1126731252 ^ var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -2060329352
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (2138390606 ^ var21)) {
                                var37 = 237740378 ^ var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1761930273
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1870335807 ^ var21)) {
                                    var37 = 1050961838 ^ var21;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1270723379
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (2050275588 ^ var21)) {
                                        var37 = 40622774 ^ var21;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -700049807) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (1749783172 ^ var21));

                int var32 = 800667609 ^ var21;
                throw new IllegalAccessException("double");
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -138677213) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (1018542790 ^ var21));

            int var10000 = 172989028 ^ var21;
            throw new IOException("double");
        }
    }

    private void m3137(String par0) {
        int var11 = 864168388 ^ 547573455 ^ 578353723;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1966282367) {
            var11 ^= 708087659;
            DelayRemover var2 = this;
            BooleanSetting var4 = var2.f3002;
            byte var5 = (byte)((var4.isEnabled()) ? 1 : 0);
            if (var5 != (460132955 ^ var11)) {
                var11 = 432570674 ^ var11;
                Minecraft var6 = mc;
                String var3 = par0;
                Runnable var8 = () -> {
                    int var11x = 1455683241 ^ 1167241768 ^ 314481918;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11x) == 259965944) {
                        var11x = 1098028653 ^ var11x;
                        StringBuilder var1 = new StringBuilder();
                        String var6x = ipoihaveij(m3141(), m3139(), var11x);
                        StringBuilder var2x = var1.append(var6x);
                        String var7x = var3;
                        StringBuilder var3x = var2x.append(var7x);
                        String var8x = ipoihaveij(m3142(), m3139(), var11x);
                        StringBuilder var4x = var3x.append(var8x);
                        String var5x = var4x.toString();
                        ChatUtil.print(var5x);
                    } else {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11x) != 259965944) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11x) == (1257718001 ^ var11x)) {
                                int var10000x = 521076256 ^ var11x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11x) == 82473106
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11x) == (1210070799 ^ var11x)) {
                                    var10000x = 1104602656 ^ var11x;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                };
                ListenableFuture var7 = var6.addScheduledTask(var8);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 355244872) {
                    var11 = 2014526951 ^ var11;
                    return;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 355244872) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (505305419 ^ var11));

                int var18 = 1188346463 ^ var11;
                throw new IOException("double");
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -613903656) {
                var11 = 997924783 ^ var11;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -613903656) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (673473404 ^ var11)) {
                int var10000 = 837632242 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -709528461
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1216741750 ^ var11)) {
                    var10000 = 1751008362 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 11562913
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1219238340 ^ var11)) {
                        var10000 = 1250302520 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1966282367
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (944893440 ^ var11)) {
                            var10000 = 260210245 ^ var11;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    static {
        f3009[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f3009[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f3009[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f3009[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f3009[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f3009[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f3009[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f3009[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f3009[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f3009[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f3009[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f3009[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f3009[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f3009[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f3009[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(1971698865046760314L).nextInt();
        f3007 = 732681666 ^ var3;
    }

    public static String ipoihaveij(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m3139() {
        return new byte[]{
            99,
            60,
            7,
            88,
            63,
            96,
            125,
            121,
            14,
            14,
            77,
            73,
            108,
            7,
            47,
            18,
            118,
            36,
            47,
            23,
            99,
            118,
            82,
            80,
            20,
            54,
            104,
            94,
            17,
            95,
            101,
            18,
            22,
            89,
            75,
            91,
            96,
            68,
            15,
            31,
            117,
            117,
            11,
            78,
            99,
            78
        };
    }

    private static byte[] m3140() {
        return new byte[]{-85, -12, 50, 0, 12, 35, 72, 44, 62, 72, 122, 40, 94, 93, 25, 68, 78, 127, 25, 83};
    }

    private static byte[] m3141() {
        return new byte[]{
            -84,
            -13,
            63,
            40,
            15,
            48,
            77,
            44,
            56,
            93,
            124,
            0,
            84,
            97,
            31,
            66,
            70,
            112,
            25,
            74,
            82,
            48,
            106,
            1,
            36,
            113,
            88,
            71
        };
    }

    private static byte[] m3142() {
        return new byte[]{-84, -13, 63, 66};
    }

    private static byte[] m3143() {
        return new byte[]{
            -85,
            -10,
            54,
            58,
            13,
            56,
            77,
            62,
            59,
            117,
            120,
            23,
            92,
            64,
            22,
            81,
            70,
            116,
            25,
            107,
            82,
            40,
            96,
            25,
            36,
            115,
            93,
            28
        };
    }

    private static byte[] m3144() {
        return new byte[]{
            -81, -13, 50, 39, 7, 54, 68, 11, 62, 74, 127, 20, 89, 70, 23, 111, 79, 121, 31, 74, 81, 39, 103, 24
        };
    }

    private static byte[] m3145() {
        return new byte[]{-84, -14, 52, 37, 9, 57, 77, 25, 57, 88, 124, 28, 95, 112, 25, 65, 70, 122, 24, 79, 82, 62};
    }

    private static byte[] m3146() {
        return new byte[]{
            -84, -10, 49, 39, 7, 63, 79, 12, 60, 85, 124, 21, 90, 85, 23, 73, 68, 86, 29, 69, 82, 47, 100, 0, 44, 127
        };
    }

    private static byte[] m3147() {
        return new byte[]{
            -82,
            -16,
            63,
            37,
            14,
            62,
            69,
            7,
            62,
            83,
            126,
            7,
            95,
            83,
            30,
            68,
            65,
            96,
            28,
            75,
            91,
            55,
            99,
            24,
            44,
            69,
            88,
            8,
            34,
            11,
            86,
            66,
            39,
            24
        };
    }

    private static byte[] m3148() {
        return new byte[]{
            -92,
            -6,
            55,
            45,
            13,
            54,
            75,
            63,
            63,
            67,
            116,
            59,
            95,
            71,
            24,
            65,
            67,
            116,
            22,
            69,
            83,
            22,
            96,
            19,
            34,
            98,
            89,
            21,
            40,
            27
        };
    }

    private static byte[] m3149() {
        return new byte[]{
            -88,
            -10,
            53,
            19,
            6,
            61,
            72,
            60,
            57,
            88,
            120,
            26,
            85,
            80,
            23,
            73,
            64,
            122,
            26,
            76,
            81,
            40,
            107,
            72,
            33,
            105,
            95,
            5,
            36,
            29,
            92,
            94,
            46,
            24,
            125,
            76,
            85,
            21,
            61,
            67,
            76,
            59,
            62,
            17,
            84,
            24,
            86,
            107,
            62,
            18
        };
    }

    private static byte[] m3150() {
        return new byte[]{
            -84,
            -14,
            52,
            51,
            10,
            48,
            72,
            54,
            54,
            115,
            124,
            23,
            95,
            75,
            26,
            80,
            67,
            121,
            23,
            110,
            82,
            41,
            97,
            25,
            33,
            114,
            93,
            18
        };
    }

    private static byte[] m3151() {
        return new byte[]{-84, -12, 54, 14, 13, 58, 77, 47, 63, 90, 124, 18, 93, 81, 29, 66};
    }

    private static byte[] m3152() {
        return new byte[]{-84, -6, 63, 15, 10, 61, 77, 59, 60, 93, 124, 18, 84, 88, 26, 67, 70, 113};
    }

    private static int m3153(int par0, int par1) {
        return par1 ^ par0;
    }

    private static final class RawMouseHelper extends MouseHelper {
        private DelayRemover f802;
        private static int f803;
        private transient int f804;
        private static String[] f805 = new String[13];

        private RawMouseHelper(DelayRemover par0) {
        super();
            int var7 = 1497186083 ^ 2105589882;
            
            
            var7 = 1628938834 ^ var7;
            var7 = 1212795402 ^ 884679762 ^ Integer.parseInt("962114387");
            this.f804 = 1215278935 ^ f803;
            var7 = 1171730621 ^ var7;
            var7 = 88799850 ^ var7;
            DelayRemover.RawMouseHelper var4 = this;
            DelayRemover var3 = par0;
            var4.f802 = var3;
            var7 = 1342537106 ^ var7;
        }

        @Override
        public void mouseXYChange() {
            int var26 = 564121857 ^ 552716530 ^ 394265324;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1217341192) {
                var26 = 2014914743 ^ var26;
                DelayRemover.RawMouseHelper var1 = this;
                DelayRemover var6 = var1.f802;
                RawMouseUtil var7 = DelayRemover.access$100(var6);
                byte var8 = (byte)((var7.isReady()) ? 1 : 0);
                if (var8 == (1861694376 ^ var26)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 2008653123) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 2008653123) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1959136945 ^ var26));

                        int var10000 = 467965046 ^ var26;
                        throw new IOException("double");
                    }

                    var26 = 827080477 ^ var26;
                    DelayRemover.RawMouseHelper var9 = this;
                    var9.mouseXYChange();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -36149846) {
                        var26 = 39812570 ^ var26;
                        return;
                    }
                } else {
                    var26 = m604(var26, 126738086);
                    int var10 = Mouse.getDX();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1272408179) {
                        var26 ^= 1099227062;
                        int var11 = Mouse.getDY();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1207014849) {
                            var26 = 1453633517 ^ var26;
                            DelayRemover.RawMouseHelper var12 = this;
                            DelayRemover var13 = var12.f802;
                            RawMouseUtil var14 = DelayRemover.access$100(var13);
                            long var15 = var14.drainDeltas();
                            long var4 = var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -220927317) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -220927317) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (997674852 ^ var26));

                                int var39 = 55107998 ^ var26;
                                throw new IOException("double");
                            }

                            var26 = 1172113329 ^ var26;
                            DelayRemover.RawMouseHelper var17 = this;
                            long var2 = var4;
                            int var19 = RawMouseUtil.unpackX(var2);
                            var17.deltaX = var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -599992543) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -599992543) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1436015600 ^ var26));

                                int var38 = 890820568 ^ var26;
                                throw new IllegalAccessException("double");
                            }

                            var26 = 2106165470 ^ var26;
                            DelayRemover.RawMouseHelper var18 = this;
                            long var20 = var4;
                            int var22 = RawMouseUtil.unpackY(var20);
                            int var23 = -var22;
                            var18.deltaY = var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 812683730) {
                                var26 = 713771123 ^ var26;
                                return;
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 812683730) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (635359314 ^ var26)) {
                    int var32 = 116853922 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -282883206
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1399708714 ^ var26)) {
                        var32 = 1806724293 ^ var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -36149846
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1334294671 ^ var26)) {
                            var32 = 531363612 ^ var26;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -1217341192
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (581376042 ^ var26)) {
                                var32 = 2142739473 ^ var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1207014849
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (962797171 ^ var26)) {
                                    var32 = 1505214895 ^ var26;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1272408179
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (2075110801 ^ var26)) {
                                        var32 = 1617111808 ^ var26;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        @Override
        public void grabMouseCursor() {
            int var10 = 1591249136 ^ 1791445880 ^ 394265324;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 486411041) {
                var10 = 740969455 ^ var10;
                DelayRemover.RawMouseHelper var1 = this;
                DelayRemover var2 = var1.f802;
                RawMouseUtil var3 = DelayRemover.access$100(var2);
                var3.clearDeltas();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2108445784) {
                    var10 ^= 705688239;
                    DelayRemover.RawMouseHelper var4 = this;
                    var4.grabMouseCursor();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 768852257) {
                        var10 ^= 987554565;
                        DelayRemover.RawMouseHelper var5 = this;
                        DelayRemover var6 = var5.f802;
                        RawMouseUtil var7 = DelayRemover.access$100(var6);
                        var7.clearDeltas();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -80422648) {
                            var10 = 783336485 ^ var10;
                            return;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -80422648) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (316970547 ^ var10)) {
                        int var13 = 1847534446 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1900873695
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2065095403 ^ var10)) {
                            var13 = 1737381402 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 768852257
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1175362728 ^ var10)) {
                                var13 = 174968149 ^ var10;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2108445784
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1204830409 ^ var10)) {
                                    var13 = 909451621 ^ var10;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 486411041) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1496991531 ^ var10));

                int var10000 = 127037713 ^ var10;
                throw new IllegalAccessException("double");
            }
        }

        @Override
        public void ungrabMouseCursor() {
            int var10 = 1617721112 ^ 2037596073 ^ 394265324;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1962562280) {
                var10 ^= 1046080597;
                DelayRemover.RawMouseHelper var1 = this;
                DelayRemover var2 = var1.f802;
                RawMouseUtil var3 = DelayRemover.access$100(var2);
                var3.clearDeltas();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2043334591) {
                    var10 ^= 877894534;
                    DelayRemover.RawMouseHelper var4 = this;
                    var4.ungrabMouseCursor();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 615115888) {
                        var10 ^= 1452978791;
                        DelayRemover.RawMouseHelper var5 = this;
                        DelayRemover var6 = var5.f802;
                        RawMouseUtil var7 = DelayRemover.access$100(var6);
                        var7.clearDeltas();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1870889142) {
                            var10 = 403289738 ^ var10;
                            return;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -2043334591) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (412754970 ^ var10)) {
                    int var10000 = 1975876341 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1870889142
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (8544953 ^ var10)) {
                        var10000 = 1082648974 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 615115888
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (556405876 ^ var10)) {
                            var10000 = 983867844 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1962562280
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2059600242 ^ var10)) {
                                var10000 = 403839003 ^ var10;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        static {
            f805[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
            f805[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
            f805[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
            f805[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
            f805[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
            f805[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
            f805[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
            f805[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
            f805[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
            f805[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
            f805[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
            f805[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
            f805[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
            int var3 = new Random(-2989070821245086979L).nextInt();
            f803 = -1324129755 ^ var3;
        }

        public static String abbpuyymdv(byte[] par0, byte[] par1, int par2) {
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

        private static byte[] m603() {
            return new byte[]{
                29,
                42,
                6,
                100,
                56,
                34,
                107,
                14,
                9,
                69,
                77,
                21,
                48,
                114,
                54,
                125,
                65,
                123,
                16,
                80,
                102,
                69,
                72,
                103,
                55,
                96,
                46,
                58,
                38,
                16,
                83,
                124,
                88,
                26,
                62,
                23,
                91,
                62,
                65,
                50,
                24,
                15,
                67,
                19,
                84,
                92,
                59,
                87,
                126,
                109,
                119,
                18,
                82,
                84,
                77,
                99,
                86,
                31,
                79,
                112,
                11,
                115,
                27,
                43,
                66,
                71,
                123,
                86,
                27,
                102,
                102,
                92,
                22,
                78,
                117,
                41,
                20,
                103,
                91,
                72,
                6,
                118,
                47,
                46,
                26,
                97,
                121,
                11,
                28,
                81,
                8,
                83,
                93,
                10,
                75,
                114,
                4,
                124,
                18,
                116,
                44,
                97,
                124,
                13,
                49,
                67
            };
        }

        private static int m604(int par0, int par1) {
            return par0 ^ par1;
        }
    }
}
