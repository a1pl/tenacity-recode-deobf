package dev.tenacity.module.impl.movement;


import dev.tenacity.ui.clickguis.OldTenacityClickGui;
import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.module.ModuleManager;
import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.ui.clickguis.compact.CompactClickgui;
import dev.tenacity.ui.clickguis.dropdown.DropdownClickGUI;
import dev.tenacity.ui.clickguis.modern.ModernClickGui;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C0EPacketClickWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class InventoryMove extends Module {
    private static final List<KeyBinding> f1366;
    private ModeSetting f1367;
    private BooleanSetting f1368;
    private Queue<C0EPacketClickWindow> f1369;
    private C16PacketClientStatus f1370;
    private boolean f1371;
    private int f1372;
    private static int f1373;
    private transient int f1374;
    private static byte[] f1375 = m1161();
    private static String[] f1376 = new String[18];

    public InventoryMove() {
        super("InventoryMove", Category.MOVEMENT, "lets you move in your inventory");
        int var34 = 868920772 ^ 122918001;
        
        String var2 = "InventoryMove";
        Category var3 = Category.MOVEMENT;
        String var4 = "lets you move in your inventory";
        
        var34 = m1167(var34, 1781491693);
        var34 = 639619940 ^ 1450473917 ^ Integer.parseInt("786297985");
        this.f1374 = 291610511 ^ f1373;
        var34 = 1646578005 ^ var34;
        var34 = 1530975540 ^ var34;
        InventoryMove var9 = this;
        String var18 = "Mode";
        String var5 = "Vanilla";
        byte var6 = 3;
        String[] var27 = new String[var6];
        byte var7 = 0;
        String var8 = "Vanilla";
        var27[var7] = var8;
        byte var28 = 1;
        String var30 = "Legit";
        var27[var28] = var30;
        byte var29 = 2;
        String var31 = "Hypixel";
        var27[var29] = var31;
        ModeSetting var13 = new ModeSetting(var18, var5, var27);
        var9.f1367 = var13;
        var34 = 25307525 ^ var34;
        InventoryMove var10 = this;
        String var19 = "ClickGUI";
        boolean var22 = true;
        BooleanSetting var14 = new BooleanSetting(var19, var22);
        var10.f1368 = var14;
        var34 = 2050503765 ^ var34;
        InventoryMove var11 = this;
        ConcurrentLinkedQueue var15 = new ConcurrentLinkedQueue();
        var11.f1369 = var15;
        var34 = 1566015660 ^ var34;
        InventoryMove var12 = this;
        byte var16 = 2;
        Setting[] var17 = new Setting[var16];
        byte var20 = 0;
        InventoryMove var23 = this;
        ModeSetting var24 = var23.f1367;
        var17[var20] = var24;
        byte var21 = 1;
        InventoryMove var25 = this;
        BooleanSetting var26 = var25.f1368;
        var17[var21] = var26;
        var12.addSettings(var17);
        var34 = 1173500416 ^ var34;
    }

    public static void updateStates() {
        int var16 = 2127285768 ^ 279678386 ^ 1717379224;
        var16 = 1058077151 ^ var16;
        Minecraft var0 = mc;
        GuiScreen var2 = var0.currentScreen;
        if (var2 != null) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1184049175) {
                var16 = 1021487496 ^ var16;
                List var3 = f1366;
                Consumer var1 = par0 -> {
                    int var7x = 2104863062 ^ 657095752 ^ 1717379224;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -535319503) {
                        var7x = 677535497 ^ var7x;
                        KeyBinding var1x = par0;
                        int var3x = var1x.getKeyCode();
                        KeyBinding var2x = par0;
                        boolean var4x = GameSettings.isKeyDown(var2x);
                        KeyBinding.setKeyBindState(var3x, var4x);
                    } else {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -535319503) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (1459185070 ^ var7x)) {
                                int var10000x = 967954610 ^ var7x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -1559931784
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (843606412 ^ var7x)) {
                                    var10000x = 1286011074 ^ var7x;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                };
                var3.forEach(var1);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1585028008) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1585028008) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (901888956 ^ var16));

                    int var28 = 805340917 ^ var16;
                    throw new RuntimeException("double");
                }

                var16 = 489800430 ^ var16;
                Client var4 = Client.INSTANCE;
                ModuleManager var5 = var4.getModuleCollection();
                if (var5 == null) {
                    var16 = 482928855 ^ var16;
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1208513320) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1208513320) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (1631702778 ^ var16));

                    int var27 = 433306928 ^ var16;
                    throw new RuntimeException("double");
                }

                var16 = 1168539948 ^ var16;
                Client var6 = Client.INSTANCE;
                Class<Sprint> var12 = Sprint.class;
                byte var7 = (byte)((var6.isEnabled(var12)) ? 1 : 0);
                if (var7 == (1398304951 ^ var16)) {
                    var16 = 1500408315 ^ var16;
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1698462278) {
                    var16 = 1396243470 ^ var16;
                    Minecraft var8 = mc;
                    GameSettings var9 = var8.gameSettings;
                    KeyBinding var10 = var9.keyBindSprint;
                    int var11 = var10.getKeyCode();
                    byte var13 = (byte)(6327480 ^ var16);
                    KeyBinding.setKeyBindState(var11, (var13 != 0));
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 50619848) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 50619848) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (197158117 ^ var16));

                        int var26 = 1174942477 ^ var16;
                        throw new IOException("double");
                    }

                    var16 = 173446645 ^ var16;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1184049175) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (376656852 ^ var16)) {
                    int var10000 = 833446564 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1698462278
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (109277541 ^ var16)) {
                        var10000 = 685231270 ^ var16;
                        throw new RuntimeException();
                    }
                }
            }
        } else {
            var16 = 1025213361 ^ var16;
        }
    }

    @Override
    public void onTickEvent(TickEvent par0) {
        int var5 = 61189199 ^ 1063923297 ^ 2000469783;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1603922378) {
            var5 ^= 1667528667;
            InventoryMove var2 = this;
            var2.m1159();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1153062673) {
                var5 = 1375226970 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1603922378) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2031384303 ^ var5)) {
                int var10000 = 984394810 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1153062673
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1869911000 ^ var5)) {
                    var10000 = 1752137087 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }


    public void onMotionEvent(Location par0) {
        int var28;
        label238: {
            var28 = 1159281803 ^ 1784465645 ^ 2000469783;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1010148470) {
                var28 ^= 1361621010;
                Location var2 = par0;
                byte var5 = var2.isPre();
                if (var5 == (156367715 ^ var28)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1250941720) {
                        var28 = 1501614527 ^ var28;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1250941720) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (641248840 ^ var28));

                    int var55 = 1511703065 ^ var28;
                    throw new IOException("double");
                }

                label227:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                        case 34528862:
                            var28 ^= 1586745700;
                        case 998255115:
                            break label238;
                        case 1358324921:
                            break;
                        case 1372154986:
                        default:
                            break label227;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1010148470) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1372659229 ^ var28)) {
                    int var10000 = 99957327 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1830222881
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1561055771 ^ var28)) {
                        var10000 = 807828394 ^ var28;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        label239: {
            InventoryMove var6 = this;
            InventoryMove var3 = this;
            ModeSetting var22 = var3.f1367;
            String var23 = var22.getMode();
            var6.setSuffix(var23);
            label197:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1106161606) {
                var28 = 866548769 ^ var28;
                byte var7 = (byte)((m1156()) ? 1 : 0);
                if (var7 != (1684297254 ^ var28)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 589476147) {
                        break label239;
                    }

                    var28 = 1896849336 ^ var28;
                    InventoryMove var8 = this;
                    BooleanSetting var9 = var8.f1368;
                    byte var10 = (byte)((var9.isEnabled()) ? 1 : 0);
                    if (var10 != (359385502 ^ var28)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1419883280) {
                            var28 = 792480605 ^ var28;
                            InventoryMove var21 = this;
                            var21.m1153();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -759425511) {
                                var28 = 1992490593 ^ var28;
                                return;
                            }
                            break label239;
                        }
                        break label197;
                    }

                    label204:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                            case 159433673:
                                var28 ^= 1349015298;
                            case 189887912:
                                break label204;
                            case 792062804:
                                break;
                            case 1686652057:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -2037819678) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (1448158970 ^ var28));

                                int var41 = 1550588316 ^ var28;
                                throw new IllegalAccessException("double");
                        }
                    }
                } else {
                    var28 = 560449722 ^ var28;
                }

                InventoryMove var11 = this;
                byte var12 = (byte)((var11.m1155()) ? 1 : 0);
                if (var12 != (1157865116 ^ var28)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 672986338) {
                        break label197;
                    }

                    var28 = 1029320506 ^ var28;
                    InventoryMove var13 = this;
                    int var14 = var13.f1372;
                    if (var14 == (2019144102 ^ var28)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1026716365) {
                            var28 = 1486373328 ^ var28;
                            InventoryMove var15 = this;
                            var15.m1153();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 101680049) {
                                var28 = 224604146 ^ var28;
                                return;
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 101680049) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (1696475483 ^ var28));

                            int var45 = 1700769725 ^ var28;
                            throw new IllegalAccessException("double");
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1026716365) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (922729858 ^ var28));

                        int var44 = 1474573729 ^ var28;
                        throw new IllegalAccessException("double");
                    }

                    var28 = m1167(var28, 1008114803);
                } else {
                    var28 = 21803849 ^ var28;
                }

                InventoryMove var16 = this;
                var16.m1154();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 578383530) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1654390478) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1042233869 ^ var28)) {
                            int var53 = 2077617085 ^ var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 578383530
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (950403171 ^ var28)) {
                                var53 = 1687289669 ^ var28;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                var28 = 18527754 ^ var28;
                InventoryMove var17 = this;
                var17.m1158();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 715972346) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 715972346) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (103207952 ^ var28));

                    int var52 = 1720516482 ^ var28;
                    throw new RuntimeException("double");
                }

                var28 = 1008855878 ^ var28;
                InventoryMove var18 = this;
                int var19 = var18.f1372;
                if (var19 <= (2037674137 ^ var28)) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                            case 189915996:
                                var28 = 718860479 ^ var28;
                                return;
                            case 388752965:
                                return;
                            case 1745913520:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1688986898) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (1555479709 ^ var28));

                                int var51 = 357313030 ^ var28;
                                throw new IOException("double");
                            case 1908781852:
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -878476085) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -878476085) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (1739692252 ^ var28));

                    int var50 = 1721435 ^ var28;
                    throw new RuntimeException("double");
                }

                var28 = 712794816 ^ var28;
                InventoryMove var20 = this;
                int var24 = var20.f1372;
                byte var4 = (byte)(1393037912 ^ var28);
                int var25 = var24 - var4;
                var20.f1372 = var25;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1740598582) {
                    var28 = 10785407 ^ var28;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 672986338) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (2136493240 ^ var28)) {
                    int var46 = 1675505372 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1740598582
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1454196901 ^ var28)) {
                        var46 = 454199274 ^ var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1419883280
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1134596015 ^ var28)) {
                            var46 = 1543640972 ^ var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1106161606
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1482964337 ^ var28)) {
                                var46 = 1264457482 ^ var28;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 589476147) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1723245667 ^ var28)) {
                int var42 = 833379328 ^ var28;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -759425511
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1301235009 ^ var28)) {
                    var42 = 560205881 ^ var28;
                    throw new IOException("double");
                }
            }
        }
    }


    public void onPacketSendEvent(SendPacketEvent par0) {
        int var77;
        label538: {
            label491: {
                label532: {
                    label489: {
                        label488: {
                            label487: {
                                label486: {
                                    label485: {
                                        label533: {
                                            label483: {
                                                var77 = 492518745 ^ 1482386420 ^ 2000469783;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -1847112239) {
                                                    var77 = 1730036016 ^ var77;
                                                    SendPacketEvent var2 = par0;
                                                    Packet var5 = var2.getPacket();
                                                    byte var6 = (byte)((var5 instanceof C16PacketClientStatus) ? 1 : 0);
                                                    if (var6 != (1428334730 ^ var77)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -1458224046) {
                                                            break label488;
                                                        }

                                                        var77 = 232436761 ^ var77;
                                                        SendPacketEvent var7 = par0;
                                                        Packet var8 = var7.getPacket();
                                                        C16PacketClientStatus var9 = (C16PacketClientStatus)var8;
                                                        C16PacketClientStatus var4 = var9;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -943659878) {
                                                            var77 = 1738457038 ^ var77;
                                                            InventoryMove var10 = this;
                                                            ModeSetting var11 = var10.f1367;
                                                            String var3 = eicxueslaj(m1164(), var77);
                                                            byte var12 = (byte)((var11.is(var3)) ? 1 : 0);
                                                            if (var12 == (1063691101 ^ var77)) {
                                                                var77 = 348612799 ^ var77;
                                                                return;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -80405783) {
                                                                break label538;
                                                            }

                                                            var77 = 1146247025 ^ var77;
                                                            C16PacketClientStatus var13 = var4;
                                                            C16PacketClientStatus.EnumState var14 = var13.getStatus();
                                                            C16PacketClientStatus.EnumState var61 = C16PacketClientStatus.EnumState.OPEN_INVENTORY_ACHIEVEMENT;
                                                            if (var14 != var61) {
                                                                var77 = m1167(var77, 1351958478);
                                                                return;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -643325597) {
                                                                break label487;
                                                            }

                                                            var77 = 1408303279 ^ var77;
                                                            SendPacketEvent var15 = par0;
                                                            var15.cancel();
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 1177527321) {
                                                                var77 = 1402314852 ^ var77;
                                                                InventoryMove var16 = this;
                                                                C16PacketClientStatus var62 = var4;
                                                                var16.f1370 = var62;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                    == -628971717) {
                                                                    var77 = 1358012165 ^ var77;
                                                                    return;
                                                                }
                                                                break label538;
                                                            }
                                                            break label486;
                                                        }
                                                    } else {
                                                        var77 = 1352397477 ^ var77;
                                                        SendPacketEvent var17 = par0;
                                                        Packet var18 = var17.getPacket();
                                                        byte var19 = (byte)((var18 instanceof C0DPacketCloseWindow) ? 1 : 0);
                                                        if (var19 != (96033327 ^ var77)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 768266616) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                            != 768266616
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != (1924720249 ^ var77)
                                                                );

                                                                int var137 = 1774988535 ^ var77;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var77 = 49538581 ^ var77;
                                                            SendPacketEvent var20 = par0;
                                                            Packet var21 = var20.getPacket();
                                                            C0DPacketCloseWindow var22 = (C0DPacketCloseWindow)var21;
                                                            C0DPacketCloseWindow var69 = var22;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 978706896) {
                                                                break label486;
                                                            }

                                                            var77 = 163944452 ^ var77;
                                                            InventoryMove var23 = this;
                                                            C16PacketClientStatus var24 = var23.f1370;
                                                            if (var24 == null) {
                                                                var77 = m1167(var77, 1569088275);
                                                                return;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 1954095600) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                            != 1954095600
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != (758297385 ^ var77)
                                                                );

                                                                int var133 = 1445802801 ^ var77;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            var77 = 112648558 ^ var77;
                                                            C0DPacketCloseWindow var25 = var69;
                                                            int var26 = var25.getWindowId();
                                                            if (var26 != (138003792 ^ var77)) {
                                                                var77 = m1167(var77, 1529905789);
                                                                return;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 1104030336) {
                                                                break label491;
                                                            }

                                                            var77 = 1347901329 ^ var77;
                                                            InventoryMove var27 = this;
                                                            Object var63 = null;
                                                            var27.f1370 = (C16PacketClientStatus)var63;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -1015769590
                                                                )
                                                             {
                                                                var77 = 619282724 ^ var77;
                                                                SendPacketEvent var28 = par0;
                                                                var28.cancel();
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                    == -466051285) {
                                                                    var77 = 797856968 ^ var77;
                                                                    return;
                                                                }
                                                                break label488;
                                                            }
                                                            break label533;
                                                        }

                                                        var77 = m1167(var77, 1155658122);
                                                        SendPacketEvent var29 = par0;
                                                        Packet var30 = var29.getPacket();
                                                        byte var31 = (byte)((var30 instanceof C0EPacketClickWindow) ? 1 : 0);
                                                        if (var31 == (1096330149 ^ var77)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 180706602) {
                                                                var77 = 775669870 ^ var77;
                                                                return;
                                                            }

                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != 180706602
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                    != (1816846012 ^ var77)
                                                            );

                                                            int var122 = 495357760 ^ var77;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var77 = 16761102 ^ var77;
                                                        SendPacketEvent var32 = par0;
                                                        Packet var33 = var32.getPacket();
                                                        C0EPacketClickWindow var34 = (C0EPacketClickWindow)var33;
                                                        C0EPacketClickWindow var70 = var34;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 221992282) {
                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != 221992282
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                    == (835415136 ^ var77)) {
                                                                    int var120 = 55774566 ^ var77;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                            == 474164579
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                            == (173945525 ^ var77)) {
                                                                        var120 = 1973765832 ^ var77;
                                                                        throw new RuntimeException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        var77 = 1537107164 ^ var77;
                                                        InventoryMove var35 = this;
                                                        ModeSetting var36 = var35.f1367;
                                                        String var64 = eicxueslaj(m1163(), var77);
                                                        byte var37 = (byte)((var36.is(var64)) ? 1 : 0);
                                                        if (var37 == (439946871 ^ var77)) {
                                                            var77 = 1734854692 ^ var77;
                                                            InventoryMove var50 = this;
                                                            ModeSetting var51 = var50.f1367;
                                                            String var66 = eicxueslaj(m1162(), var77);
                                                            byte var52 = (byte)((var51.is(var66)) ? 1 : 0);
                                                            if (var52 != (2103363155 ^ var77)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                    != -352963941) {
                                                                    break label533;
                                                                }

                                                                var77 = 21271951 ^ var77;
                                                                C0EPacketClickWindow var53 = var70;
                                                                byte var54 = (byte)((m1157(var53)) ? 1 : 0);
                                                                if (var54 != (2082100188 ^ var77)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != -523067677) {
                                                                        break label489;
                                                                    }

                                                                    var77 ^= 1796336162;
                                                                    SendPacketEvent var60 = par0;
                                                                    var60.cancel();
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != -1201811472) {
                                                                        break label487;
                                                                    }

                                                                    label427:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var77)) {
                                                                            case 166326034:
                                                                            default:
                                                                                break label489;
                                                                            case 212250455:
                                                                                var77 ^= 156837815;
                                                                            case 1806999276:
                                                                                break label427;
                                                                            case 1843951271:
                                                                        }
                                                                    }

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var77)
                                                                            != 180358399) {
                                                                            throw null;
                                                                        }

                                                                        throw new IllegalAccessException();
                                                                    } catch (IllegalAccessException var74) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var77)) {
                                                                            case -225119672:
                                                                                var77 = m1167(var77, 997641269);
                                                                                break;
                                                                            case 197508707:
                                                                                var77 = 1146938800 ^ var77;
                                                                                break;
                                                                            default:
                                                                                throw new IllegalAccessException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                            != 690131937) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var77
                                                                                        )
                                                                                        != 690131937
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                                    != (721606075 ^ var77)
                                                                            );

                                                                            int var111 = 1779211141 ^ var77;
                                                                            throw new IOException("double");
                                                                        }
                                                                    }

                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var77)) {
                                                                            case 133593844:
                                                                                var77 ^= 1691597823;
                                                                                break label483;
                                                                            case 919834209:
                                                                                break;
                                                                            case 1400246449:
                                                                                break label483;
                                                                            case 1750516260:
                                                                            default:
                                                                                break label491;
                                                                        }
                                                                    }
                                                                } else {
                                                                    var77 = m1167(var77, 628941832);
                                                                    KeyBinding.unPressAllKeys();
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != -885670238) {
                                                                        break label485;
                                                                    }

                                                                    var77 = 1855640977 ^ var77;
                                                                    SendPacketEvent var55 = par0;
                                                                    var55.cancel();
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != -1075637719) {
                                                                        break label486;
                                                                    }

                                                                    var77 = 350304626 ^ var77;
                                                                    InventoryMove var56 = this;
                                                                    Queue var57 = var56.f1369;
                                                                    C0EPacketClickWindow var67 = var70;
                                                                    boolean var58 = var57.offer(var67);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != 418044345) {
                                                                        break label487;
                                                                    }

                                                                    var77 = 1138606705 ^ var77;
                                                                    InventoryMove var59 = this;
                                                                    byte var68 = (byte)(1623234894 ^ var77);
                                                                    var59.f1372 = var68;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != 100977203) {
                                                                        break label488;
                                                                    }

                                                                    var77 = 557281477 ^ var77;
                                                                }
                                                            } else {
                                                                var77 = 1017720784 ^ var77;
                                                            }
                                                            break label483;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -775392328) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != -775392328
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                    != (1450167864 ^ var77)
                                                            );

                                                            int var110 = 1303409396 ^ var77;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var77 = 1014276710 ^ var77;
                                                        C0EPacketClickWindow var38 = var70;
                                                        int var39 = var38.getWindowId();
                                                        if (var39 != (642624529 ^ var77)) {
                                                            var77 = 1740260754 ^ var77;
                                                            break label483;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 846028937) {
                                                            break label488;
                                                        }

                                                        var77 = 775828743 ^ var77;
                                                        C0EPacketClickWindow var40 = var70;
                                                        byte var41 = (byte)((m1157(var40)) ? 1 : 0);
                                                        if (var41 != (141793558 ^ var77)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 1134348464) {
                                                                var77 = 758663273 ^ var77;
                                                                SendPacketEvent var49 = par0;
                                                                var49.cancel();
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                    == 710839289) {
                                                                    var77 = 1793499248 ^ var77;
                                                                    return;
                                                                }

                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                            != 710839289
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != (1363276332 ^ var77)
                                                                );

                                                                int var109 = 1020207890 ^ var77;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        != 1134348464
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                    != (1893565406 ^ var77)
                                                            );

                                                            int var108 = 1899979487 ^ var77;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var77 = 1288646009 ^ var77;
                                                        InventoryMove var42 = this;
                                                        C16PacketClientStatus var43 = var42.f1370;
                                                        if (var43 == null) {
                                                            var77 = m1167(var77, 88825324);
                                                            break label483;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 635806586) {
                                                            break label532;
                                                        }

                                                        var77 ^= 1310900512;
                                                        KeyBinding.unPressAllKeys();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 1425255032) {
                                                            break label532;
                                                        }

                                                        var77 = 1665658873 ^ var77;
                                                        SendPacketEvent var44 = par0;
                                                        var44.cancel();
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 1322046899) {
                                                            var77 = 1889447661 ^ var77;
                                                            InventoryMove var45 = this;
                                                            Queue var46 = var45.f1369;
                                                            C0EPacketClickWindow var65 = var70;
                                                            boolean var47 = var46.offer(var65);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -902192424) {
                                                                break label485;
                                                            }

                                                            var77 = 1658588219 ^ var77;

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var77)
                                                                    != 259835553) {
                                                                    throw null;
                                                                }

                                                                throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var75) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var77)) {
                                                                    case -1880148344:
                                                                        var77 = 890396795 ^ var77;
                                                                        break;
                                                                    case -589708541:
                                                                        var77 = 1601486538 ^ var77;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 662451537) {
                                                                break label488;
                                                            }

                                                            var77 = m1167(var77, 1696100137);
                                                            break label483;
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -589708541) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (632241293 ^ var77)
                                                        )
                                                     {
                                                        int var102 = 1362185387 ^ var77;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -943659878
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                == (1693053476 ^ var77)) {
                                                            var102 = 1063981466 ^ var77;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -1847112239
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                    == (617339400 ^ var77)) {
                                                                var102 = 1972363116 ^ var77;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        == 1322046899
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77)
                                                                        == (903618001 ^ var77)) {
                                                                    var102 = 1977867007 ^ var77;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            InventoryMove var48 = this;
                                            var48.m1158();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 264195098) {
                                                var77 = 578784303 ^ var77;
                                                return;
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 264195098) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != (893587473 ^ var77));

                                            int var119 = 1321756335 ^ var77;
                                            throw new IOException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -1015769590) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1134558887 ^ var77)) {
                                                int var123 = 225677370 ^ var77;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -352963941
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1513694703 ^ var77)
                                                    )
                                                 {
                                                    var123 = 891734769 ^ var77;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -902192424) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1749122940 ^ var77)) {
                                            int var117 = 874198387 ^ var77;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -885670238
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (763839896 ^ var77)) {
                                                var117 = 271986718 ^ var77;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 978706896) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (103078386 ^ var77)) {
                                        int var134 = 1420799765 ^ var77;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 1177527321
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1221681707 ^ var77)) {
                                            var134 = 477241994 ^ var77;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -1075637719
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (2062305496 ^ var77)) {
                                                var134 = 79696283 ^ var77;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -643325597) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (201153119 ^ var77)) {
                                    int var113 = 1816582378 ^ var77;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -1880148344
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (298091540 ^ var77)) {
                                        var113 = 961474942 ^ var77;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -1201811472
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1343727678 ^ var77)) {
                                            var113 = 1445346321 ^ var77;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 418044345
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1427447829 ^ var77)) {
                                                var113 = 618252192 ^ var77;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 100977203) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (240331369 ^ var77)) {
                                int var125 = 1735358343 ^ var77;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -466051285
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1550765820 ^ var77)) {
                                    var125 = 1689557594 ^ var77;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -1458224046
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (540481856 ^ var77)) {
                                        var125 = 49487448 ^ var77;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 846028937
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1671492415 ^ var77)) {
                                            var125 = 804019221 ^ var77;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -225119672
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (410995549 ^ var77)) {
                                                var125 = 68638992 ^ var77;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 662451537
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1842699825 ^ var77)
                                                    )
                                                 {
                                                    var125 = 1436770669 ^ var77;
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
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -523067677) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != (624455517 ^ var77));

                    int var112 = 782596989 ^ var77;
                    throw new IllegalAccessException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 635806586) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (30982995 ^ var77)) {
                        int var106 = 42260062 ^ var77;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 1425255032
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (330285725 ^ var77)) {
                            var106 = 302457096 ^ var77;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != 2104199290) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (320758866 ^ var77)) {
                    int var131 = 1155404659 ^ var77;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == 1104030336
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1988156879 ^ var77)) {
                        var131 = 923429177 ^ var77;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) != -80405783) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (1926530272 ^ var77)) {
                int var10000 = 913810603 ^ var77;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == -628971717
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var77) == (85841712 ^ var77)) {
                    var10000 = 2097146022 ^ var77;
                    throw new IOException("double");
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var10;
        label65: {
            var10 = 1643052678 ^ 1368430806 ^ 2000469783;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 974572090) {
                var10 = 649400231 ^ var10;
                InventoryMove var1 = this;
                var1.m1154();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 264156931) {
                    break label65;
                }

                var10 ^= 969400018;
                InventoryMove var3 = this;
                var3.m1158();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1048559214) {
                    break label65;
                }

                var10 = 1785747074 ^ var10;
                InventoryMove var4 = this;
                var4.m1159();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1845299839) {
                    var10 = 2127522982 ^ var10;
                    InventoryMove var5 = this;
                    byte var2 = (byte)(1284452886 ^ var10);
                    var5.f1372 = var2;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1685688498) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1685688498) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1421221114 ^ var10));

                        int var15 = 409333930 ^ var10;
                        throw new IllegalAccessException("double");
                    }

                    var10 = 1831778276 ^ var10;
                    InventoryMove var6 = this;
                    var6.onDisable();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 218902417) {
                        var10 = 198619839 ^ var10;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 974572090) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (798667228 ^ var10)) {
                    int var10000 = 1675982192 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1845299839
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1909298852 ^ var10)) {
                        var10000 = 1561569565 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 218902417
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (42094721 ^ var10)) {
                            var10000 = 978462238 ^ var10;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1048559214) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1546976851 ^ var10)) {
                int var16 = 44800672 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1404680809
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (928505053 ^ var10)) {
                    var16 = 2053438804 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 264156931
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1120531629 ^ var10)) {
                        var16 = 766016961 ^ var10;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private void m1153() {
        int var5 = 1520702679 ^ 1814359683 ^ 2000469783;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 232925722) {
            var5 ^= 2038808070;
            updateStates();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1043342807) {
                var5 ^= 222121493;
                InventoryMove var1 = this;
                byte var2 = (byte)(889501009 ^ var5);
                var1.f1371 = (var2 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1473926527) {
                    var5 = 656672261 ^ var5;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1043342807) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1940824705 ^ var5)) {
                int var10000 = 751307354 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 232925722
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (464975650 ^ var5)) {
                    var10000 = 377444111 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1473926527
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1682833066 ^ var5)) {
                        var10000 = 1457181671 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    private void m1154() {
        int var10;
        label65: {
            var10 = 950465520 ^ 1730081582 ^ 2000469783;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1143340617) {
                var10 = 472507513 ^ var10;
                InventoryMove var1 = this;
                byte var3 = (byte)((var1.f1371) ? 1 : 0);
                if (var3 == (883776432 ^ var10)) {
                    var10 = m1167(var10, 1100518660);
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1519723135) {
                    break label65;
                }

                var10 ^= 1438232730;
                Minecraft var4 = mc;
                GuiScreen var5 = var4.currentScreen;
                if (var5 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 145185107) {
                        break label65;
                    }

                    var10 ^= 1081162270;
                    KeyBinding.unPressAllKeys();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 187599265) {
                        break label65;
                    }

                    var10 = 1423302816 ^ var10;
                } else {
                    var10 = m1167(var10, 346348222);
                }

                InventoryMove var6 = this;
                byte var2 = (byte)(1974481300 ^ var10);
                var6.f1371 = (var2 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1384018781) {
                    var10 = 8781600 ^ var10;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1143340617) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (961685447 ^ var10)) {
                    int var10000 = 59290339 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1384018781
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2084838531 ^ var10)) {
                        var10000 = 912181907 ^ var10;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1519723135) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1482205220 ^ var10)) {
                int var14 = 1169154249 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1448184413
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1975046474 ^ var10)) {
                    var14 = 331183848 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 187599265
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1227736690 ^ var10)) {
                        var14 = 1849124459 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 145185107
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1089840353 ^ var10)) {
                            var14 = 1786777577 ^ var10;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    private boolean m1155() {
        int var32;
        label243: {
            var32 = 1347498911 ^ 406711804 ^ 2000469783;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -92075103) {
                var32 ^= 416676975;
                Minecraft var1 = mc;
                GuiScreen var3 = var1.currentScreen;
                byte var4 = (byte)((var3 instanceof GuiContainer) ? 1 : 0);
                if (var4 == (663067931 ^ var32)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1009576153) {
                        var32 = 703389687 ^ var32;
                        return (((byte)(241779436 ^ var32)) != 0);
                    }
                    break label243;
                }

                label230:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                        case 210946017:
                            var32 ^= 1086025508;
                        case 738850126:
                            Minecraft var6 = mc;
                            GuiScreen var7 = var6.currentScreen;
                            byte var8 = (byte)((var7 instanceof GuiContainerCreative) ? 1 : 0);
                            if (var8 == (1732178495 ^ var32)) {
                                label237: {
                                    label253: {
                                        label216: {
                                            label215:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                                    case 134845028:
                                                        var32 ^= 1769332473;
                                                    case 761455676:
                                                        InventoryMove var10 = this;
                                                        ModeSetting var11 = var10.f1367;
                                                        String var2 = eicxueslaj(m1165(), var32);
                                                        byte var12 = (byte)((var11.is(var2)) ? 1 : 0);
                                                        if (var12 == (239807686 ^ var32)) {
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                                                    case 105471717:
                                                                        break;
                                                                    case 196192500:
                                                                        var32 ^= 1738403973;
                                                                    case 1121573117:
                                                                        break label253;
                                                                    case 1768354971:
                                                                    default:
                                                                        break label216;
                                                                }
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1918461488) {
                                                            var32 ^= 254584951;
                                                            Minecraft var13 = mc;
                                                            GuiScreen var14 = var13.currentScreen;
                                                            byte var15 = (byte)((var14 instanceof GuiInventory) ? 1 : 0);
                                                            if (var15 != (23561393 ^ var32)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32)
                                                                    != 188491144) {
                                                                    break label216;
                                                                }

                                                                var32 ^= 323837071;
                                                                InventoryMove var16 = this;
                                                                C16PacketClientStatus var17 = var16.f1370;
                                                                if (var17 != null) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32)
                                                                        != -1856585232) {
                                                                        break label243;
                                                                    }

                                                                    var32 ^= 1007861125;
                                                                    InventoryMove var18 = this;
                                                                    Queue var19 = var18.f1369;
                                                                    byte var20 = (byte)((var19.isEmpty()) ? 1 : 0);
                                                                    if (var20 != (775447995 ^ var32)) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32)
                                                                            != 1908616665) {
                                                                            break label243;
                                                                        }

                                                                        var32 ^= 1971007846;
                                                                        byte var21 = (byte)(1531139292 ^ var32);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32)
                                                                            == -635787542) {
                                                                            label187:
                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var32
                                                                                )) {
                                                                                    case 13774639:
                                                                                        var32 ^= 618899523;
                                                                                        break label187;
                                                                                    case 98867790:
                                                                                    default:
                                                                                        break label237;
                                                                                    case 235027800:
                                                                                        break label187;
                                                                                    case 1001741380:
                                                                                }
                                                                            }

                                                                            try {
                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var32
                                                                                    )
                                                                                    != 122132178) {
                                                                                    throw null;
                                                                                }

                                                                                throw new RuntimeException();
                                                                            } catch (RuntimeException var33) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var32
                                                                                )) {
                                                                                    case -49814285:
                                                                                        var32 = m1167(var32, 1138940303);
                                                                                        break;
                                                                                    case 1546751017:
                                                                                        var32 = m1167(var32, 398726292);
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalAccessException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32)
                                                                                == -502191991) {
                                                                                var32 = 2086689521 ^ var32;
                                                                                return (var21 != 0);
                                                                            }
                                                                        }
                                                                        break label215;
                                                                    }

                                                                    var32 = m1167(var32, 2073241007);
                                                                } else {
                                                                    label179:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var32)) {
                                                                            case 53678290:
                                                                                var32 ^= 1199675434;
                                                                            case 764217605:
                                                                                break label179;
                                                                            case 1062397731:
                                                                                break;
                                                                            case 1234111992:
                                                                            default:
                                                                                break label243;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                var32 ^= 1422705829;
                                                            }

                                                            byte var53 = (byte)(1437286420 ^ var32);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1386610526
                                                                )
                                                             {
                                                                var32 = 361316340 ^ var32;
                                                                return (var53 != 0);
                                                            }
                                                            break label243;
                                                        }
                                                    case 1073609841:
                                                    default:
                                                        break label215;
                                                    case 1153799143:
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -502191991) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1627619634 ^ var32)) {
                                                    int var42 = 334914305 ^ var32;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 18087682
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32)
                                                            == (1744286214 ^ var32)) {
                                                        var42 = 1724953936 ^ var32;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -635787542
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32)
                                                                == (1507464969 ^ var32)) {
                                                            var42 = 1093051449 ^ var32;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1918461488
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32)
                                                                    == (1986169701 ^ var32)) {
                                                                var42 = 1212803767 ^ var32;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 188491144) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (626775699 ^ var32));

                                        int var46 = 703009060 ^ var32;
                                        throw new IllegalAccessException("double");
                                    }

                                    InventoryMove var22 = this;
                                    ModeSetting var23 = var22.f1367;
                                    String var29 = eicxueslaj(m1166(), var32);
                                    byte var24 = (byte)((var23.is(var29)) ? 1 : 0);
                                    if (var24 == (1775688771 ^ var32)) {
                                        var32 = 1496598474 ^ var32;
                                        return (((byte)(820157320 ^ var32)) != 0);
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1320608283) {
                                        var32 = 984981977 ^ var32;
                                        InventoryMove var25 = this;
                                        Queue var26 = var25.f1369;
                                        return var26.isEmpty();
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1546751017) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (405209547 ^ var32)) {
                                        int var47 = 1678307169 ^ var32;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1320608283
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1538325857 ^ var32)) {
                                            var47 = 251491467 ^ var32;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 972526075) {
                                var32 = 741652348 ^ var32;
                                return (((byte)(1258964291 ^ var32)) != 0);
                            }
                            break label230;
                        case 1645614193:
                        default:
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1934235488) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (110579357 ^ var32));

                            int var10000 = 149387870 ^ var32;
                            throw new IllegalAccessException("double");
                        case 2109328987:
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 972526075) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (869611319 ^ var32)) {
                    int var40 = 2121807188 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -92075103
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (802344944 ^ var32)) {
                        var40 = 340723398 ^ var32;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1856585232) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1309063498 ^ var32)) {
                int var49 = 1412411024 ^ var32;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1386610526
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1522611084 ^ var32)) {
                    var49 = 231124500 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1908616665
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (2054086189 ^ var32)) {
                        var49 = 826457287 ^ var32;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1009576153
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1601946831 ^ var32)) {
                            var49 = 396356884 ^ var32;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    private static boolean m1156() {
        int var20;
        label126: {
            label125: {
                label124: {
                    var20 = 2038243913 ^ 223100332 ^ 1717379224;
                    var20 = 682854867 ^ var20;
                    Minecraft var0 = mc;
                    GuiScreen var1 = var0.currentScreen;
                    byte var2 = (byte)((var1 instanceof DropdownClickGUI) ? 1 : 0);
                    if (var2 == (987739822 ^ var20)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -688016015) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -688016015) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (662083311 ^ var20)) {
                                    int var26 = 876297101 ^ var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 54528219
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1487268594 ^ var20)) {
                                        var26 = 598209450 ^ var20;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        var20 = 1048619610 ^ var20;
                        Minecraft var3 = mc;
                        GuiScreen var4 = var3.currentScreen;
                        byte var5 = (byte)((var4 instanceof OldTenacityClickGui) ? 1 : 0);
                        if (var5 == (73342196 ^ var20)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 586737568) {
                                break label125;
                            }

                            var20 ^= 566462168;
                            Minecraft var6 = mc;
                            GuiScreen var7 = var6.currentScreen;
                            byte var8 = (byte)((var7 instanceof CompactClickgui) ? 1 : 0);
                            if (var8 == (631020076 ^ var20)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 753193313) {
                                    break label125;
                                }

                                var20 = 955134285 ^ var20;
                                Minecraft var9 = mc;
                                GuiScreen var10 = var9.currentScreen;
                                byte var11 = (byte)((var10 instanceof ModernClickGui) ? 1 : 0);
                                if (var11 == (494054241 ^ var20)) {
                                    var20 = 748107235 ^ var20;
                                    byte var12 = (byte)(837131906 ^ var20);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1892879343) {
                                        var20 = 1368235929 ^ var20;
                                        return (var12 != 0);
                                    }
                                    break label126;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -342533368) {
                                    break label124;
                                }

                                var20 ^= 1042149330;
                            } else {
                                var20 = 116645535 ^ var20;
                            }
                        } else {
                            var20 = 657479751 ^ var20;
                        }
                    } else {
                        var20 = 431026717 ^ var20;
                    }

                    byte var33 = (byte)(594494642 ^ var20);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 460989849) {
                        var20 = 1790169871 ^ var20;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 253439008) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var16) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                case 610675921:
                                    var20 = 538455157 ^ var20;
                                    break;
                                case 1323613666:
                                    var20 = 1296596563 ^ var20;
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 614944632) {
                            var20 = m1167(var20, 1694296308);
                            return (var33 != 0);
                        }
                        break label126;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 460989849) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1640640191 ^ var20)) {
                        int var28 = 863265272 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -342533368
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1868399792 ^ var20)) {
                            var28 = 657437162 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1323613666
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (858926730 ^ var20)) {
                                var28 = 524733200 ^ var20;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 610675921) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (948397188 ^ var20)) {
                    int var10000 = 484213314 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 753193313
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1019793927 ^ var20)) {
                        var10000 = 392974462 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 586737568
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1653324755 ^ var20)) {
                            var10000 = 1621692487 ^ var20;
                            throw new IOException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1892879343) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (72376088 ^ var20)) {
                int var31 = 1473216186 ^ var20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 614944632
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (723951056 ^ var20)) {
                    var31 = 760943618 ^ var20;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    private static boolean m1157(C0EPacketClickWindow par0) {
        int var13;
        label148: {
            var13 = 1021143145 ^ 80923897 ^ 1717379224;
            label125:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -225173438) {
                label144: {
                    var13 ^= 1591989113;
                    C0EPacketClickWindow var1 = par0;
                    int var3 = var1.getMode();
                    byte var2 = (byte)(11622258 ^ var13);
                    if (var3 != var2) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 92978056) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -595910062) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1686627815 ^ var13)) {
                                    int var10000 = 485053822 ^ var13;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 92978056
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1103035545 ^ var13)) {
                                        var10000 = 743441868 ^ var13;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        var13 ^= 1535038565;
                        C0EPacketClickWindow var4 = par0;
                        int var5 = var4.getMode();
                        byte var9 = (byte)(1540326160 ^ var13);
                        if (var5 != var9) {
                            var13 ^= 682064677;
                            break label144;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -562292574) {
                            break label148;
                        }

                        var13 ^= 936790781;
                    } else {
                        label131:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                                case 10895688:
                                    var13 ^= 1822989976;
                                    break label131;
                                case 1162708208:
                                    break;
                                case 1402904946:
                                default:
                                    break label125;
                                case 1610905571:
                                    break label131;
                            }
                        }
                    }

                    C0EPacketClickWindow var6 = par0;
                    int var7 = var6.getSlotId();
                    short var10 = (short)(-1813629456 ^ var13);
                    if (var7 == var10) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1624133451) {
                            var13 ^= 227464990;
                            byte var27 = (byte)(1637293814 ^ var13);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 213448635) {
                                var13 = m1167(var13, 1271615124);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var13) != 34796003) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var14) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                                        case -1596173152:
                                            var13 = 1277570279 ^ var13;
                                            break;
                                        case 1390576409:
                                            var13 = 1919022608 ^ var13;
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1041419366) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1041419366) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1769504117 ^ var13));

                                        int var26 = 997986205 ^ var13;
                                        throw new IOException("double");
                                    }

                                    var13 = 62046777 ^ var13;
                                    return (var27 != 0);
                                }
                            }
                        }
                        break label125;
                    }

                    label121:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                            case 24222506:
                                var13 ^= 527512024;
                            case 32221572:
                                break label121;
                            case 541880309:
                            default:
                                break label148;
                            case 1032624765:
                        }
                    }
                }

                byte var8 = (byte)(1936259121 ^ var13);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1689796213) {
                    var13 = 686267515 ^ var13;
                    return (var8 != 0);
                }
                break label148;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1624133451) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1925445091 ^ var13)) {
                    int var22 = 466315306 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1596173152
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (905860300 ^ var13)) {
                        var22 = 514033794 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 213448635
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1611045473 ^ var13)) {
                            var22 = 1107184923 ^ var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -225173438
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1711736290 ^ var13)) {
                                var22 = 103389627 ^ var13;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1689796213) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1660632489 ^ var13)) {
                int var20 = 846269156 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -562292574
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (764719622 ^ var13)) {
                    var20 = 744952962 ^ var13;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    private void m1158() {
        int var9 = 1471490826 ^ 1800909500 ^ 2000469783;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1592866058) {
            var9 ^= 8088694;
            InventoryMove var1 = this;
            C16PacketClientStatus var3 = var1.f1370;
            if (var3 == null) {
                var9 = m1167(var9, 130862948);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1563055802) {
                var9 ^= 1000363891;
                InventoryMove var4 = this;
                C16PacketClientStatus var5 = var4.f1370;
                PacketUtils.sendPacketNoEvent(var5);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -2144801501) {
                    var9 ^= 1214029333;
                    InventoryMove var6 = this;
                    Object var2 = null;
                    var6.f1370 = (C16PacketClientStatus)var2;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1026810487) {
                        var9 = 1949304322 ^ var9;
                        return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1592866058) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1346810270 ^ var9)) {
                int var10000 = 940366173 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1665936794
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1677082477 ^ var9)) {
                    var10000 = 1840656514 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1026810487
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1791057369 ^ var9)) {
                        var10000 = 1597507215 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1563055802
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2061669456 ^ var9)) {
                            var10000 = 519243661 ^ var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -2144801501
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1758219122 ^ var9)) {
                                var10000 = 781983822 ^ var9;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }
    }

    private void m1159() {
        int var10 = 1170038951 ^ 336183132 ^ 2000469783;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 876808033) {
            var10 ^= 659207383;

            label86:
            while (true) {
                InventoryMove var1 = this;
                Queue var2 = var1.f1369;
                byte var3 = (byte)((var2.isEmpty()) ? 1 : 0);
                if (var3 != (29545531 ^ var10)) {
                    var10 = 1453285811 ^ var10;
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 236364248) {
                    break;
                }

                var10 ^= 1721255764;
                InventoryMove var4 = this;
                Queue var5 = var4.f1369;
                Object var6 = var5.poll();
                Packet var7 = (Packet)var6;
                PacketUtils.sendPacketNoEvent(var7);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 987011963) {
                    break;
                }

                label77:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                        case 138353405:
                            var10 ^= 1171856536;
                        case 615069726:
                            break label77;
                        case 1116705708:
                        default:
                            break label86;
                        case 1605151193:
                    }
                }

                try {
                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var10) != 48153709) {
                        throw null;
                    }

                    throw new RuntimeException();
                } catch (RuntimeException var11) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var10)) {
                        case -1478268734:
                            var10 = m1167(var10, 113746602);
                            break;
                        case 337412025:
                            var10 ^= 1891123269;
                            break;
                        default:
                            throw new RuntimeException("Error in hash");
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1847689838) {
                        break;
                    }

                    var10 = m1167(var10, 1408834441);
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 236364248) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (224368818 ^ var10)) {
                int var10000 = 1068768559 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 987011963
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2019901094 ^ var10)) {
                    var10000 = 1852284202 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 876808033
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1407158902 ^ var10)) {
                        var10000 = 703068155 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1847689838
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1944393240 ^ var10)) {
                            var10000 = 2066428925 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1158828990
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (617298498 ^ var10)) {
                                var10000 = 581697518 ^ var10;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        f1376[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1376[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var32 = 2126919856 ^ 1492964817 ^ Integer.parseInt("786297985");
        int var29 = new Random(6896338991405162282L).nextInt();
        f1373 = 1517644761 ^ var29;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1194905344) {
            var32 = 1938441890 ^ var32;
            byte var0 = (byte)(2070765380 ^ var32);
            KeyBinding[] var3 = new KeyBinding[var0];
            byte var1 = (byte)(2070765378 ^ var32);
            Minecraft var2 = mc;
            GameSettings var10 = var2.gameSettings;
            KeyBinding var11 = var10.keyBindForward;
            var3[var1] = var11;
            byte var5 = (byte)(2070765379 ^ var32);
            Minecraft var12 = mc;
            GameSettings var13 = var12.gameSettings;
            KeyBinding var14 = var13.keyBindBack;
            var3[var5] = var14;
            byte var6 = (byte)(2070765376 ^ var32);
            Minecraft var15 = mc;
            GameSettings var16 = var15.gameSettings;
            KeyBinding var17 = var16.keyBindLeft;
            var3[var6] = var17;
            byte var7 = (byte)(2070765377 ^ var32);
            Minecraft var18 = mc;
            GameSettings var19 = var18.gameSettings;
            KeyBinding var20 = var19.keyBindRight;
            var3[var7] = var20;
            byte var8 = (byte)(2070765382 ^ var32);
            Minecraft var21 = mc;
            GameSettings var22 = var21.gameSettings;
            KeyBinding var23 = var22.keyBindJump;
            var3[var8] = var23;
            byte var9 = (byte)(2070765383 ^ var32);
            Minecraft var24 = mc;
            GameSettings var25 = var24.gameSettings;
            KeyBinding var26 = var25.keyBindSprint;
            var3[var9] = var26;
            List var4 = Arrays.asList(var3);
            f1366 = var4;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1194905344) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (502677258 ^ var32)) {
                    int var10000 = 164001037 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -613746157
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (846588849 ^ var32)) {
                        var10000 = 465839592 ^ var32;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static String eicxueslaj(byte[] par0, int par1) {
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
            byte[] var27 = f1375;
            int var31 = var7;
            byte[] var34 = f1375;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m1161() {
        return new byte[]{
            111,
            20,
            1,
            126,
            82,
            4,
            50,
            121,
            9,
            59,
            61,
            112,
            91,
            126,
            82,
            50,
            36,
            101,
            23,
            61,
            123,
            32,
            8,
            72,
            73,
            81,
            14,
            50,
            5,
            17,
            89,
            125,
            29,
            28,
            109,
            75,
            41,
            19,
            46,
            13,
            44,
            35,
            63,
            70,
            119,
            89,
            30,
            1,
            57,
            28,
            89,
            20,
            89,
            69,
            103,
            86,
            76,
            118,
            19,
            56
        };
    }

    private static byte[] m1162() {
        return new byte[]{-93, -38, 49, 1, 97, 87, 1, 47, 60, 103, 15, 53};
    }

    private static byte[] m1163() {
        return new byte[]{-91, -40, 56, 17, 102, 83, 10, 32, 56, 102, 14, 37, 98, 38, 100, 107};
    }

    private static byte[] m1164() {
        return new byte[]{-96, -37, 55, 27, 100, 92, 3, 38, 57, 99, 12, 44, 109, 33, 100, 106};
    }

    private static byte[] m1165() {
        return new byte[]{-93, -40, 56, 16, 98, 82, 4, 47, 63, 96, 14, 37, 99, 34, 101, 101};
    }

    private static byte[] m1166() {
        return new byte[]{-96, -36, 54, 7, 100, 89, 10, 41, 62, 99, 12, 51};
    }

    private static int m1167(int par0, int par1) {
        return par0 ^ par1;
    }
}
