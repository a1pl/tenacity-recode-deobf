package dev.tenacity.module.impl.player;


import dev.tenacity.event.impl.player.SlowDownEvent;
import dev.tenacity.event.impl.player.SprintEvent;
import dev.tenacity.event.impl.player.MoveInputEvent;
import dev.tenacity.utils.player.FakeRotationUtil;
import dev.tenacity.utils.player.SlotSelector;
import dev.tenacity.utils.client.addons.api.bindings.PlayerBinding;
import dev.tenacity.utils.client.addons.rise.RotationUtils;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.player.MovementUtils;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class NoSlow extends Module {
    private static final int f660 = 2;
    private ModeSetting f661;
    private MultipleBoolSetting f662;
    private boolean f663;
    private boolean f664;
    public int tick;
    public boolean block;
    private static int f665;
    private transient int f666;
    private static String f667 = ByteBuffer.wrap(m483()).asCharBuffer().toString();
    private static String[] f668 = new String[19];

    public NoSlow() {
        super("NoSlow", Category.PLAYER, "prevent item slowdown");
        int var55 = 190560692 ^ 116572534;
        
        String var2 = "NoSlow";
        Category var3 = Category.PLAYER;
        String var4 = "prevent item slowdown";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                case 165580517:
                    break;
                case 175658078:
                    var55 = 1739234778 ^ var55;
                case 1793338618:
                    var55 = 313157668 ^ 2094289997 ^ Integer.parseInt("75356529");
                    this.f666 = 96833360 ^ f665;
                    var55 = m484(var55, 1141412801);
                    var55 = 1841026446 ^ var55;
                    NoSlow var11 = this;
                    String var18 = "Mode";
                    String var5 = "Watchdog";
                    byte var6 = 6;
                    String[] var28 = new String[var6];
                    byte var7 = 0;
                    String var8 = "Vanilla";
                    var28[var7] = var8;
                    byte var33 = 1;
                    String var42 = "NCP";
                    var28[var33] = var42;
                    byte var34 = 2;
                    String var43 = "Watchdog";
                    var28[var34] = var43;
                    byte var35 = 3;
                    String var44 = "Watchdog2";
                    var28[var35] = var44;
                    byte var36 = 4;
                    String var45 = "Watchdog Prediction";
                    var28[var36] = var45;
                    byte var37 = 5;
                    String var46 = "Grim2364";
                    var28[var37] = var46;
                    ModeSetting var14 = new ModeSetting(var18, var5, var28);
                    var11.f661 = var14;
                    var55 = 1169193284 ^ var55;
                    NoSlow var12 = this;
                    String var19 = "Tools";
                    byte var22 = 4;
                    BooleanSetting[] var23 = new BooleanSetting[var22];
                    byte var29 = 0;
                    String var9 = "Sword";
                    boolean var10 = true;
                    BooleanSetting var38 = new BooleanSetting(var9, var10);
                    var23[var29] = var38;
                    byte var30 = 1;
                    String var47 = "Food";
                    boolean var50 = true;
                    BooleanSetting var39 = new BooleanSetting(var47, var50);
                    var23[var30] = var39;
                    byte var31 = 2;
                    String var48 = "Potion";
                    boolean var51 = true;
                    BooleanSetting var40 = new BooleanSetting(var48, var51);
                    var23[var31] = var40;
                    byte var32 = 3;
                    String var49 = "Bow";
                    boolean var52 = true;
                    BooleanSetting var41 = new BooleanSetting(var49, var52);
                    var23[var32] = var41;
                    MultipleBoolSetting var15 = new MultipleBoolSetting(var19, var23);
                    var12.f662 = var15;
                    var55 = 1113852537 ^ var55;
                    NoSlow var13 = this;
                    byte var16 = 2;
                    Setting[] var17 = new Setting[var16];
                    byte var20 = 0;
                    NoSlow var24 = this;
                    ModeSetting var25 = var24.f661;
                    var17[var20] = var25;
                    byte var21 = 1;
                    NoSlow var26 = this;
                    MultipleBoolSetting var27 = var26.f662;
                    var17[var21] = var27;
                    var13.addSettings(var17);
                    var55 = 376462001 ^ var55;
                    return;
                case 519055515:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    public boolean isUsingAllowedNoSlowItem() {
        int var47;
        label390: {
            label429: {
                label424: {
                    label386: {
                        label425: {
                            label426: {
                                label383: {
                                    label405: {
                                        var47 = 281666842 ^ 136363216 ^ 1781263726;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1776966365) {
                                            var47 ^= 963251852;
                                            Minecraft var1 = mc;
                                            EntityPlayerSP var5 = var1.thePlayer;
                                            if (var5 == null) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                        case 43426565:
                                                            var47 ^= 695773903;
                                                            return (((byte)(1657802983 ^ var47)) != 0);
                                                        case 786820763:
                                                            break;
                                                        case 1199501596:
                                                            return (((byte)(1657802983 ^ var47)) != 0);
                                                        case 1981323114:
                                                        default:
                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                        != -1527918319
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                    == (65793536 ^ var47)) {
                                                                    int var84 = 1690275911 ^ var47;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                            == -692515215
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                            == (790544876 ^ var47)) {
                                                                        var84 = 974004486 ^ var47;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                    }
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1564856642) {
                                                break label405;
                                            }

                                            var47 ^= 1631542226;
                                            Minecraft var6 = mc;
                                            EntityPlayerSP var7 = var6.thePlayer;
                                            byte var8 = (byte)((var7.isUsingItem()) ? 1 : 0);
                                            if (var8 == (714596858 ^ var47)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1421807569) {
                                                    var47 ^= 1212674333;
                                                    return (((byte)(1657802983 ^ var47)) != 0);
                                                }
                                                break label425;
                                            }

                                            var47 = m484(var47, 1443626426);
                                            Minecraft var9 = mc;
                                            EntityPlayerSP var10 = var9.thePlayer;
                                            ItemStack var11 = var10.getHeldItem();
                                            ItemStack var3 = var11;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -455024125) {
                                                break label405;
                                            }

                                            var47 ^= 1776092807;
                                            ItemStack var12 = var3;
                                            if (var12 == null) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1442261448) {
                                                    var47 = 208498477 ^ var47;
                                                    return (((byte)(422344170 ^ var47)) != 0);
                                                }
                                                break label386;
                                            }

                                            label379:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                    case 154023584:
                                                        var47 ^= 1062026767;
                                                        break label379;
                                                    case 314910610:
                                                        break;
                                                    case 1956245220:
                                                    default:
                                                        break label383;
                                                    case 1996679463:
                                                        break label379;
                                                }
                                            }

                                            ItemStack var14 = var3;
                                            Item var15 = var14.getItem();
                                            Item var4 = var15;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1348544065) {
                                                break label426;
                                            }

                                            var47 ^= 1819655270;
                                            Item var16 = var4;
                                            byte var17 = (byte)((var16 instanceof ItemSword) ? 1 : 0);
                                            if (var17 != (1182374062 ^ var47)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 869057906) {
                                                    var47 = 1932358976 ^ var47;
                                                    NoSlow var37 = this;
                                                    MultipleBoolSetting var38 = var37.f662;
                                                    String var44 = wsuhkspvbh(m472(), var47);
                                                    return var38.isEnabled(var44);
                                                }
                                                break label390;
                                            }

                                            var47 = 393330682 ^ var47;
                                            Item var18 = var4;
                                            byte var19 = (byte)((var18 instanceof ItemFood) ? 1 : 0);
                                            if (var19 != (1359488852 ^ var47)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -2008991070) {
                                                    var47 = 1704303990 ^ var47;
                                                    NoSlow var20 = this;
                                                    MultipleBoolSetting var21 = var20.f662;
                                                    String var2 = wsuhkspvbh(m469(), var47);
                                                    return var21.isEnabled(var2);
                                                }
                                                break label429;
                                            }

                                            var47 = m484(var47, 910764779);
                                            Item var23 = var4;
                                            byte var24 = (byte)((var23 instanceof ItemPotion) ? 1 : 0);
                                            label369:
                                            if (var24 != (1732316607 ^ var47)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 973630971) {
                                                    break label425;
                                                }

                                                var47 ^= 2030946168;
                                                ItemStack var30 = var3;
                                                int var31 = var30.getMetadata();
                                                byte var32 = (byte)((ItemPotion.isSplash(var31)) ? 1 : 0);
                                                if (var32 == (508349127 ^ var47)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -228174280) {
                                                        break label369;
                                                    }

                                                    var47 ^= 568244492;
                                                    NoSlow var33 = this;
                                                    MultipleBoolSetting var34 = var33.f662;
                                                    String var43 = wsuhkspvbh(m471(), var47);
                                                    byte var35 = (byte)((var34.isEnabled(var43)) ? 1 : 0);
                                                    if (var35 != (1066562507 ^ var47)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -57434535) {
                                                            break label383;
                                                        }

                                                        var47 = 1640362757 ^ var47;
                                                        byte var36 = (byte)(1582792911 ^ var47);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -222558606) {
                                                            break label429;
                                                        }

                                                        var47 = 1986645249 ^ var47;

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var47) != 234397439) {
                                                                throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                        } catch (IllegalAccessException var49) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                                                case -2104152903:
                                                                    var47 = 784556620 ^ var47;
                                                                    break;
                                                                case 1106407033:
                                                                    var47 = m484(var47, 917473812);
                                                                    break;
                                                                default:
                                                                    throw new RuntimeException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -192004392) {
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                                    case 11808702:
                                                                    default:
                                                                        break label426;
                                                                    case 188378537:
                                                                        var47 = 445348319 ^ var47;
                                                                        return (var36 != 0);
                                                                    case 485597585:
                                                                        break;
                                                                    case 2145395600:
                                                                        return (var36 != 0);
                                                                }
                                                            }
                                                        }
                                                        break label405;
                                                    }

                                                    label349:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                            case 187432907:
                                                                var47 ^= 399154760;
                                                                break label349;
                                                            case 461436873:
                                                                break;
                                                            case 1113236511:
                                                                break label349;
                                                            case 1345050360:
                                                            default:
                                                                break label405;
                                                        }
                                                    }
                                                } else {
                                                    label313:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                            case 179623597:
                                                                var47 ^= 907290436;
                                                                break label313;
                                                            case 404430593:
                                                            default:
                                                                break label386;
                                                            case 853716237:
                                                                break;
                                                            case 861156258:
                                                                break label313;
                                                        }
                                                    }
                                                }

                                                byte var86 = (byte)(676916611 ^ var47);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1120365593) {
                                                    var47 = 742544263 ^ var47;
                                                    return (var86 != 0);
                                                }
                                                break label424;
                                            } else {
                                                var47 ^= 2137931139;
                                                Item var25 = var4;
                                                byte var26 = (byte)((var25 instanceof ItemBow) ? 1 : 0);
                                                if (var26 != (405745724 ^ var47)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1049001504) {
                                                        break label405;
                                                    }

                                                    var47 ^= 892996141;
                                                    NoSlow var27 = this;
                                                    MultipleBoolSetting var28 = var27.f662;
                                                    String var42 = wsuhkspvbh(m470(), var47);
                                                    byte var29 = (byte)((var28.isEnabled(var42)) ? 1 : 0);
                                                    if (var29 != (756365841 ^ var47)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1755959433) {
                                                            var47 = 998050601 ^ var47;
                                                            byte var87 = (byte)(375927097 ^ var47);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1287550528
                                                                )
                                                             {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                            != -1287550528
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                        != (333168068 ^ var47)
                                                                );

                                                                int var10000 = 921221140 ^ var47;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            var47 = m484(var47, 750719222);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)
                                                                    != 33614760) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var48) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                                                    case -2068161344:
                                                                        var47 = 101600412 ^ var47;
                                                                        break;
                                                                    case -692515215:
                                                                        var47 = 743319242 ^ var47;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1261946848
                                                                )
                                                             {
                                                                break label390;
                                                            }

                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                                    case 197683982:
                                                                        var47 = 770421651 ^ var47;
                                                                        return (var87 != 0);
                                                                    case 1063994032:
                                                                        return (var87 != 0);
                                                                    case 1542546217:
                                                                        break;
                                                                    case 1636870064:
                                                                    default:
                                                                        break label424;
                                                                }
                                                            }
                                                        }
                                                        break label405;
                                                    }

                                                    var47 ^= 608380019;
                                                } else {
                                                    label359:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                            case 249263451:
                                                                var47 ^= 293154398;
                                                                break label359;
                                                            case 632320331:
                                                                break;
                                                            case 1322159450:
                                                            default:
                                                                break label425;
                                                            case 1377460077:
                                                                break label359;
                                                        }
                                                    }
                                                }

                                                byte var41 = (byte)(156638818 ^ var47);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1253110544) {
                                                    var47 = 841263861 ^ var47;
                                                    return (var41 != 0);
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -228174280) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1321124236 ^ var47)) {
                                                int var62 = 2122078726 ^ var47;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 377521979
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (592891471 ^ var47)) {
                                                    var62 = 97631193 ^ var47;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 550891552
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                            == (562320934 ^ var47)) {
                                                        var62 = 825009905 ^ var47;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1253110544
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                == (468428752 ^ var47)) {
                                                            var62 = 668414160 ^ var47;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1776966365
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                    == (1315484842 ^ var47)) {
                                                                var62 = 855966580 ^ var47;
                                                                throw new IllegalAccessException();
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1755959433) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2043754909 ^ var47)) {
                                            int var79 = 466316113 ^ var47;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -455024125
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1620559729 ^ var47)) {
                                                var79 = 516546346 ^ var47;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1564856642
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1500267700 ^ var47)
                                                    )
                                                 {
                                                    var79 = 1256993668 ^ var47;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -192004392
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                            == (259763716 ^ var47)) {
                                                        var79 = 523146338 ^ var47;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1049001504
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                == (394428759 ^ var47)) {
                                                            var79 = 1126534816 ^ var47;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -57434535) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1270448599 ^ var47));

                                int var61 = 1292874746 ^ var47;
                                throw new IOException("double");
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1348544065) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (758458184 ^ var47));

                            int var73 = 2005381293 ^ var47;
                            throw new IllegalAccessException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 973630971) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1748926365 ^ var47)) {
                                int var75 = 821857989 ^ var47;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -916213936
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2126274956 ^ var47)) {
                                    var75 = 684228715 ^ var47;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -2104152903
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1465778490 ^ var47)) {
                                        var75 = 596348265 ^ var47;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1421807569
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (858673083 ^ var47)) {
                                            var75 = 2112600378 ^ var47;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1442261448) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1207993059 ^ var47));

                    int var74 = 771409171 ^ var47;
                    throw new IllegalAccessException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1120365593) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1453817782 ^ var47));

                int var67 = 102770281 ^ var47;
                throw new IllegalAccessException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -222558606) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1141376182 ^ var47)) {
                    int var68 = 55146570 ^ var47;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -2008991070
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (71292023 ^ var47)) {
                        var68 = 284152400 ^ var47;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 869057906) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1648265717 ^ var47)) {
                int var70 = 132151685 ^ var47;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -2068161344
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2035464584 ^ var47)) {
                    var70 = 1295365566 ^ var47;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1261946848
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1672615300 ^ var47)) {
                        var70 = 99102395 ^ var47;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }


    public void onSlowDownEvent(SlowDownEvent par0) {
        int var11;
        label92: {
            var11 = 142279912 ^ 1166603094 ^ 1781263726;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1052825217) {
                var11 ^= 2022720261;
                NoSlow var2 = this;
                byte var4 = (byte)((var2.isUsingAllowedNoSlowItem()) ? 1 : 0);
                if (var4 == (1598577109 ^ var11)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -96285014) {
                        var11 = 570910536 ^ var11;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -96285014) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (595243809 ^ var11));

                    int var19 = 1945680317 ^ var11;
                    throw new IOException("double");
                }

                label76:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                        case 144470340:
                            var11 ^= 1276279180;
                        case 379038263:
                            break label92;
                        case 1366742540:
                        default:
                            break label76;
                        case 1376324424:
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1052825217) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (2087804596 ^ var11));

            int var10000 = 186538524 ^ var11;
            throw new IOException("double");
        }

        NoSlow var5 = this;
        ModeSetting var6 = var5.f661;
        String var3 = wsuhkspvbh(m473(), var11);
        byte var7 = (byte)((var6.is(var3)) ? 1 : 0);
        if (var7 == (324673625 ^ var11)) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1697578296) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1697578296) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (650302840 ^ var11));

                int var18 = 1531917733 ^ var11;
                throw new IOException("double");
            }

            var11 = 750380091 ^ var11;
            SlowDownEvent var8 = par0;
            var8.cancel();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -14802159) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1643636135) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (783179562 ^ var11)) {
                        int var16 = 1829025554 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -14802159
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1336871067 ^ var11)) {
                            var16 = 1099299296 ^ var11;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }

            var11 = 203605801 ^ var11;
        } else {
            var11 = 547037970 ^ var11;
        }
    }


    public void onSprintEvent(SprintEvent par0) {
        int var29 = 1229312402 ^ 1882258131 ^ 1781263726;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1695141510) {
            var29 = 1300394973 ^ var29;
            NoSlow var2 = this;
            byte var6 = (byte)((var2.isUsingAllowedNoSlowItem()) ? 1 : 0);
            if (var6 == (517780978 ^ var29)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -152719472) {
                    var29 = 1240731023 ^ var29;
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -152719472) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1992723323 ^ var29));

                    int var47 = 1738468760 ^ var29;
                    throw new IllegalAccessException("double");
                }
            } else {
                label141: {
                    var29 = 140372859 ^ var29;
                    NoSlow var7 = this;
                    ModeSetting var8 = var7.f661;
                    String var3 = wsuhkspvbh(m475(), var29);
                    byte var9 = (byte)((var8.is(var3)) ? 1 : 0);
                    if (var9 == (377577097 ^ var29)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1274350520) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1274350520) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1980493290 ^ var29));

                            int var39 = 1671148814 ^ var29;
                            throw new IllegalAccessException("double");
                        }

                        var29 = 2133269392 ^ var29;
                        NoSlow var10 = this;
                        ModeSetting var11 = var10.f661;
                        String var25 = wsuhkspvbh(m474(), var29);
                        byte var12 = (byte)((var11.is(var25)) ? 1 : 0);
                        if (var12 == (1772504345 ^ var29)) {
                            var29 = m484(var29, 1534815854);
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1295132875) {
                            break label141;
                        }

                        var29 ^= 370774015;
                    } else {
                        var29 = m484(var29, 1765708911);
                    }

                    Minecraft var13 = mc;
                    EntityPlayerSP var14 = var13.thePlayer;
                    MovementInput var15 = var14.movementInput;
                    float var16 = var15.moveForward;
                    double var17 = var16;
                    double var4 = 0.05;
                    double var48;
                    int var19 = (var48 = var17 - var4) == 0.0 ? 0 : (var48 < 0.0 ? -1 : 1);
                    if (var19 >= (2143275750 ^ var29)) {
                        var29 = 589186240 ^ var29;
                        Minecraft var20 = mc;
                        EntityPlayerSP var21 = var20.thePlayer;
                        byte var22 = (byte)((var21.isCollidedHorizontally) ? 1 : 0);
                        if (var22 != (1554091558 ^ var29)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -452169422) {
                                var29 = 1611617607 ^ var29;
                                return;
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -445195511) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1866436670 ^ var29)) {
                                    int var44 = 354310542 ^ var29;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -452169422
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1560881566 ^ var29)) {
                                        var44 = 528771504 ^ var29;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1186610198
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1379399123 ^ var29)) {
                                            var44 = 22408764 ^ var29;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                                case 58286024:
                                    var29 ^= 1757450442;
                                case 881246020:
                                    Minecraft var23 = mc;
                                    EntityPlayerSP var24 = var23.thePlayer;
                                    byte var26 = (byte)(878780141 ^ var29);
                                    var24.setSprinting((var26 != 0));
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1559693471) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1559693471) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1325406258 ^ var29));

                                        int var43 = 490770778 ^ var29;
                                        throw new IOException("double");
                                    }

                                    var29 = 112997787 ^ var29;
                                    return;
                                case 609002745:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1763091527) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (699802974 ^ var29));

                                    int var42 = 2031390380 ^ var29;
                                    throw new IllegalAccessException("double");
                                case 1174531275:
                            }
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -33663181) {
                        var29 = 603188475 ^ var29;
                        return;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -33663181) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (554435383 ^ var29)) {
                        int var40 = 1614088421 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1295132875
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (809236646 ^ var29)) {
                            var40 = 559017138 ^ var29;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1695141510) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (769785628 ^ var29));

            int var10000 = 279339329 ^ var29;
            throw new IOException("double");
        }
    }


    public void onMoveInputEvent(MoveInputEvent par0) {
        int var49;
        label199: {
            label198: {
                label197: {
                    label208: {
                        var49 = 830079697 ^ 221374114 ^ 1781263726;
                        label180:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1291826966) {
                            var49 = 1453990471 ^ var49;
                            NoSlow var2 = this;
                            byte var5 = (byte)((var2.isUsingAllowedNoSlowItem()) ? 1 : 0);
                            if (var5 == (13249370 ^ var49)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 105994960) {
                                    var49 = 1020085062 ^ var49;
                                    return;
                                }
                                break label197;
                            }

                            var49 = m484(var49, 1402676012);
                            NoSlow var6 = this;
                            ModeSetting var7 = var6.f661;
                            String var3 = wsuhkspvbh(m476(), var49);
                            byte var8 = (byte)((var7.is(var3)) ? 1 : 0);
                            if (var8 != (1397819510 ^ var49)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1702345806) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1702345806) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (345062739 ^ var49));

                                    int var63 = 513507712 ^ var49;
                                    throw new IllegalAccessException("double");
                                }

                                var49 = 963623975 ^ var49;
                                Minecraft var9 = mc;
                                EntityPlayerSP var10 = var9.thePlayer;
                                byte var11 = (byte)((var10.isUsingItem()) ? 1 : 0);
                                if (var11 != (1782494289 ^ var49)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1375052427) {
                                        break label198;
                                    }

                                    var49 = 856836112 ^ var49;
                                    byte var12 = (byte)((MovementUtils.isMoving()) ? 1 : 0);
                                    if (var12 != (1496120385 ^ var49)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -915938806) {
                                            break label180;
                                        }

                                        var49 = 232268025 ^ var49;
                                        byte var13 = (byte)((FakeRotationUtil.isActived()) ? 1 : 0);
                                        if (var13 != (1425333432 ^ var49)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1482234430) {
                                                break label199;
                                            }

                                            var49 = 345570710 ^ var49;
                                            float var14 = FakeRotationUtil.getPriority();
                                            float var34 = 2.0F;
                                            float var69;
                                            int var15 = (var69 = var14 - var34) == 0.0F ? 0 : (var69 < 0.0F ? -1 : 1);
                                            if (var15 == (1080828206 ^ var49)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 56691058) {
                                                    break label208;
                                                }

                                                var49 = 191591518 ^ var49;
                                                float var16 = FakeRotationUtil.getSmoothedYaw();
                                                PlayerBinding.fixStrafe(var16);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1480240002) {
                                                    break label199;
                                                }

                                                var49 = 1271163834 ^ var49;
                                            } else {
                                                var49 = m484(var49, 1085218788);
                                            }
                                        } else {
                                            var49 = 1412948594 ^ var49;
                                        }

                                        Minecraft var17 = mc;
                                        EntityPlayerSP var18 = var17.thePlayer;
                                        MovementInput var19 = var18.movementInput;
                                        float var35 = var19.moveForward;
                                        float var4 = 0.2F;
                                        float var36 = var35 * var4;
                                        var19.moveForward = var36;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 102364752) {
                                            break label198;
                                        }

                                        var49 ^= 1820489520;
                                        Minecraft var20 = mc;
                                        EntityPlayerSP var21 = var20.thePlayer;
                                        MovementInput var22 = var21.movementInput;
                                        float var37 = var22.moveStrafe;
                                        float var42 = 0.2F;
                                        float var38 = var37 * var42;
                                        var22.moveStrafe = var38;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1644842963) {
                                            break label198;
                                        }

                                        var49 = 1549727892 ^ var49;
                                        Minecraft var23 = mc;
                                        GameSettings var24 = var23.gameSettings;
                                        KeyBinding var25 = var24.keyBindSprint;
                                        byte var39 = (byte)(807383407 ^ var49);
                                        var25.pressed = (var39 != 0);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -2130867343) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -2130867343) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (1971251920 ^ var49));

                                            int var56 = 1644584044 ^ var49;
                                            throw new IllegalAccessException("double");
                                        }

                                        var49 = 534951882 ^ var49;
                                    } else {
                                        label188:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                                case 214397329:
                                                    var49 ^= 1993472741;
                                                    break label188;
                                                case 364447709:
                                                    break;
                                                case 1871032128:
                                                    break label188;
                                                case 2027702003:
                                                default:
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -532987679) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (967407406 ^ var49)
                                                    );

                                                    int var59 = 1951546112 ^ var49;
                                                    throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                } else {
                                    var49 = 1170453237 ^ var49;
                                }
                            } else {
                                var49 = 2091650770 ^ var49;
                            }

                            NoSlow var26 = this;
                            ModeSetting var27 = var26.f661;
                            String var40 = wsuhkspvbh(m477(), var49);
                            byte var28 = (byte)((var27.is(var40)) ? 1 : 0);
                            if (var28 == (805111460 ^ var49)) {
                                var49 = m484(var49, 1169629650);
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 2145924385) {
                                var49 = 444897417 ^ var49;
                                NoSlow var29 = this;
                                byte var30 = (byte)((var29.f664) ? 1 : 0);
                                if (var30 == (897162797 ^ var49)) {
                                    var49 = 1597225307 ^ var49;
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1412632215) {
                                    break label197;
                                }

                                var49 = 1901618574 ^ var49;
                                Minecraft var31 = mc;
                                EntityPlayerSP var32 = var31.thePlayer;
                                MovementInput var33 = var32.movementInput;
                                byte var41 = (byte)(1143077795 ^ var49);
                                var33.jump = (var41 != 0);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 554687770) {
                                    var49 = 778820821 ^ var49;
                                    return;
                                }
                            }
                            break label208;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1291826966) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (757893839 ^ var49)) {
                                int var57 = 213176547 ^ var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -915938806
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (301000170 ^ var49)) {
                                    var57 = 28379802 ^ var49;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 554687770) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1491794375 ^ var49)) {
                            int var64 = 1425782089 ^ var49;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 56691058
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2123499889 ^ var49)) {
                                var64 = 1588583981 ^ var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 2145924385
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (915904158 ^ var49)) {
                                    var64 = 505878556 ^ var49;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 105994960) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1777529087 ^ var49)) {
                        int var67 = 794693322 ^ var49;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1412632215
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1579177235 ^ var49)) {
                            var67 = 1868218543 ^ var49;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1644842963) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1587320953 ^ var49)) {
                    int var60 = 1432157553 ^ var49;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 102364752
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (297361435 ^ var49)) {
                        var60 = 822562471 ^ var49;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1375052427
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1035762943 ^ var49)) {
                            var60 = 790593394 ^ var49;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1480240002) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1836288084 ^ var49)) {
                int var10000 = 2144040421 ^ var49;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1482234430
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2145259667 ^ var49)) {
                    var10000 = 1140239521 ^ var49;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }


    public void onMotionEvent(Location par0) {
        int var191;
        label1206: {
            label1123: {
                label1122: {
                    label1121: {
                        label1207: {
                            label1118: {
                                label1117: {
                                    label1116: {
                                        label1208: {
                                            label1113: {
                                                label1199: {
                                                    label1111: {
                                                        label1110: {
                                                            label1109: {
                                                                label1108: {
                                                                    label1107: {
                                                                        label1106: {
                                                                            label1105: {
                                                                                label1104: {
                                                                                    label1200: {
                                                                                        label1102: {
                                                                                            label1152: {
                                                                                                var191 = 1989158024
                                                                                                    ^ 2001443476
                                                                                                    ^ 1781263726;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var191
                                                                                                    )
                                                                                                    == 1602395027) {
                                                                                                    var191 ^= 928983051;
                                                                                                    NoSlow var2 = this;
                                                                                                    NoSlow var3 = this;
                                                                                                    ModeSetting var117 = var3.f661;
                                                                                                    String var118 = var117.getMode();
                                                                                                    var2.setSuffix(
                                                                                                        var118
                                                                                                    );
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var191
                                                                                                        )
                                                                                                        != -444867638) {
                                                                                                        break label1152;
                                                                                                    }

                                                                                                    var191 = 983469517
                                                                                                        ^ var191;
                                                                                                    NoSlow var11 = this;
                                                                                                    byte var12 = (byte)((var11.isUsingAllowedNoSlowItem()) ? 1 : 0);
                                                                                                    if (var12
                                                                                                        == (
                                                                                                            1714550452
                                                                                                                ^ var191
                                                                                                        )) {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var191
                                                                                                            )
                                                                                                            != 831501731
                                                                                                            )
                                                                                                         {
                                                                                                            while (true) {
                                                                                                                while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var191
                                                                                                                        )
                                                                                                                        != 831501731
                                                                                                                ) {
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var191
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        2069343238
                                                                                                                            ^ var191
                                                                                                                    )) {
                                                                                                                    int var288 = 410529936
                                                                                                                        ^ var191;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            == 155361010
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                364839521
                                                                                                                                    ^ var191
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var288 = 1256146423
                                                                                                                            ^ var191;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }

                                                                                                        var191 = 836221144
                                                                                                            ^ var191;
                                                                                                        NoSlow var13 = this;
                                                                                                        byte var119 = (byte)(
                                                                                                            1474711148
                                                                                                                ^ var191
                                                                                                        );
                                                                                                        var13.f664 = (var119 != 0);
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var191
                                                                                                            )
                                                                                                            != -1087212702
                                                                                                            )
                                                                                                         {
                                                                                                            break label1123;
                                                                                                        }

                                                                                                        var191 ^= 1960439985;
                                                                                                        NoSlow var14 = this;
                                                                                                        byte var120 = (byte)(
                                                                                                            591380189
                                                                                                                ^ var191
                                                                                                        );
                                                                                                        var14.tick = var120;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var191
                                                                                                            )
                                                                                                            == 436074217
                                                                                                            )
                                                                                                         {
                                                                                                            var191 = 1034083306
                                                                                                                ^ var191;
                                                                                                            return;
                                                                                                        }
                                                                                                    } else {
                                                                                                        label1151: {
                                                                                                            byte var9;
                                                                                                            var191 = 232356518
                                                                                                                ^ var191;
                                                                                                            NoSlow var15 = this;
                                                                                                            ModeSetting var16 = var15.f661;
                                                                                                            String var17 = var16.getMode();
                                                                                                            String var8 = var17;
                                                                                                            byte var18 = (byte)(
                                                                                                                -1810402323
                                                                                                                    ^ var191
                                                                                                            );
                                                                                                            var9 = var18;
                                                                                                            String var19 = var8;
                                                                                                            int var20 = var19.hashCode();
                                                                                                            int var177 = var20
                                                                                                                ^ var191;
                                                                                                            label1098:
                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                var177
                                                                                                            )) {
                                                                                                                case 18138070:
                                                                                                                    label1088:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var191
                                                                                                                        )) {
                                                                                                                            case 18015370:
                                                                                                                                var191 ^= 497422403;
                                                                                                                            case 774133338:
                                                                                                                                break label1088;
                                                                                                                            case 923389512:
                                                                                                                            default:
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var191
                                                                                                                                            )
                                                                                                                                            != 2073077921
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var191
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            1564413089
                                                                                                                                                ^ var191
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var220 = 936956400
                                                                                                                                    ^ var191;
                                                                                                                                throw new IOException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            case 1792139897:
                                                                                                                        }
                                                                                                                    }

                                                                                                                    String var114 = var8;
                                                                                                                    String var156 = wsuhkspvbh(
                                                                                                                        m479(),
                                                                                                                        var191
                                                                                                                    );
                                                                                                                    byte var115 = (byte)((var114.equals(
                                                                                                                        var156
                                                                                                                    )) ? 1 : 0);


                                                                                                                    if (var115
                                                                                                                        != (
                                                                                                                            1984863313
                                                                                                                                ^ var191
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != -1300962677
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1208;
                                                                                                                        }

                                                                                                                        var191 ^= 1330146939;
                                                                                                                        byte var116 = (byte)(
                                                                                                                            956756521
                                                                                                                                ^ var191
                                                                                                                        );
                                                                                                                        var9 = var116;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != -935882415
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1117;
                                                                                                                        }

                                                                                                                        var191 = m484(
                                                                                                                            var191,
                                                                                                                            2016322036
                                                                                                                        );

                                                                                                                        try {
                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 238969686
                                                                                                                                )
                                                                                                                             {
                                                                                                                                throw null;
                                                                                                                            }

                                                                                                                            throw new IllegalAccessException();
                                                                                                                        } catch (IllegalAccessException var183) {
                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                var191
                                                                                                                            )) {
                                                                                                                                case 155361010:
                                                                                                                                    var191 = 1149201867
                                                                                                                                        ^ var191;
                                                                                                                                    break;
                                                                                                                                case 2073077921:
                                                                                                                                    var191 = m484(
                                                                                                                                        var191,
                                                                                                                                        707078913
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                        "Error in hash"
                                                                                                                                    );
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 716828840
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var191
                                                                                                                                            )
                                                                                                                                            != 716828840
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var191
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            639995173
                                                                                                                                                ^ var191
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var221 = 1563341590
                                                                                                                                    ^ var191;
                                                                                                                                throw new IOException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var191 = 484220237
                                                                                                                                ^ var191;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var191
                                                                                                                            )) {
                                                                                                                                case 87570578:
                                                                                                                                    var191 ^= 1875197705;
                                                                                                                                    break label1098;
                                                                                                                                case 201940815:
                                                                                                                                default:
                                                                                                                                    break label1121;
                                                                                                                                case 382743104:
                                                                                                                                    break label1098;
                                                                                                                                case 895862643:
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 31486330:
                                                                                                                    var191 = m484(
                                                                                                                        var191,
                                                                                                                        1184482246
                                                                                                                    );
                                                                                                                    String var108 = var8;
                                                                                                                    String var154 = wsuhkspvbh(
                                                                                                                        m482(),
                                                                                                                        var191
                                                                                                                    );
                                                                                                                    byte var109 = (byte)((var108.equals(
                                                                                                                        var154
                                                                                                                    )) ? 1 : 0);


                                                                                                                    if (var109
                                                                                                                        != (
                                                                                                                            762400724
                                                                                                                                ^ var191
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != 1804238497
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1107;
                                                                                                                        }

                                                                                                                        var191 ^= 240497411;
                                                                                                                        byte var110 = (byte)(
                                                                                                                            589626581
                                                                                                                                ^ var191
                                                                                                                        );
                                                                                                                        var9 = var110;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != 422045369
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1121;
                                                                                                                        }

                                                                                                                        var191 = m484(
                                                                                                                            var191,
                                                                                                                            1470884663
                                                                                                                        );

                                                                                                                        try {
                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 30755533
                                                                                                                                )
                                                                                                                             {
                                                                                                                                throw null;
                                                                                                                            }

                                                                                                                            throw new RuntimeException();
                                                                                                                        } catch (RuntimeException var184) {
                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                var191
                                                                                                                            )) {
                                                                                                                                case -1535590653:
                                                                                                                                    var191 = m484(
                                                                                                                                        var191,
                                                                                                                                        1122972721
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                case 1937754592:
                                                                                                                                    var191 = m484(
                                                                                                                                        var191,
                                                                                                                                        940563181
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    throw new IOException(
                                                                                                                                        "Error in hash"
                                                                                                                                    );
                                                                                                                            }
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != -1291772279
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1122;
                                                                                                                        }

                                                                                                                        var191 = 803963017
                                                                                                                            ^ var191;
                                                                                                                    } else {
                                                                                                                        var191 ^= 888859788;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 165254117:
                                                                                                                    var191 = m484(
                                                                                                                        var191,
                                                                                                                        314845640
                                                                                                                    );
                                                                                                                    String var105 = var8;
                                                                                                                    String var153 = wsuhkspvbh(
                                                                                                                        m480(),
                                                                                                                        var191
                                                                                                                    );
                                                                                                                    byte var106 = (byte)((var105.equals(
                                                                                                                        var153
                                                                                                                    )) ? 1 : 0);


                                                                                                                    if (var106
                                                                                                                        != (
                                                                                                                            2032969178
                                                                                                                                ^ var191
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != -916115757
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1206;
                                                                                                                        }

                                                                                                                        var191 = 1634229094
                                                                                                                            ^ var191;
                                                                                                                        byte var107 = (byte)(
                                                                                                                            407174845
                                                                                                                                ^ var191
                                                                                                                        );
                                                                                                                        var9 = var107;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != -1037568544
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1123;
                                                                                                                        }

                                                                                                                        var191 = 339692054
                                                                                                                            ^ var191;

                                                                                                                        try {
                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 137339506
                                                                                                                                )
                                                                                                                             {
                                                                                                                                throw null;
                                                                                                                            }

                                                                                                                            throw new IllegalAccessException();
                                                                                                                        } catch (IllegalAccessException var186) {
                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                var191
                                                                                                                            )) {
                                                                                                                                case -1625690574:
                                                                                                                                    var191 = 1540198418
                                                                                                                                        ^ var191;
                                                                                                                                    break;
                                                                                                                                case 1675470160:
                                                                                                                                    var191 = 72685950
                                                                                                                                        ^ var191;
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    throw new IOException(
                                                                                                                                        "Error in hash"
                                                                                                                                    );
                                                                                                                            }
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != 1098215072
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1107;
                                                                                                                        }

                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var191
                                                                                                                            )) {
                                                                                                                                case 128699096:
                                                                                                                                    var191 ^= 296029836;
                                                                                                                                    break label1098;
                                                                                                                                case 642863715:
                                                                                                                                default:
                                                                                                                                    break label1111;
                                                                                                                                case 1352607958:
                                                                                                                                    break;
                                                                                                                                case 1697179965:
                                                                                                                                    break label1098;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        var191 = m484(
                                                                                                                            var191,
                                                                                                                            1621558914
                                                                                                                        );
                                                                                                                        break;
                                                                                                                    }
                                                                                                                case 174403306:
                                                                                                                    var191 = m484(
                                                                                                                        var191,
                                                                                                                        995629253
                                                                                                                    );
                                                                                                                    String var111 = var8;
                                                                                                                    String var155 = wsuhkspvbh(
                                                                                                                        m481(),
                                                                                                                        var191
                                                                                                                    );
                                                                                                                    byte var112 = (byte)((var111.equals(
                                                                                                                        var155
                                                                                                                    )) ? 1 : 0);


                                                                                                                    if (var112
                                                                                                                        != (
                                                                                                                            1353749719
                                                                                                                                ^ var191
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != -2054904134
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1206;
                                                                                                                        }

                                                                                                                        var191 = 628619866
                                                                                                                            ^ var191;
                                                                                                                        byte var113 = (byte)(
                                                                                                                            1976004233
                                                                                                                                ^ var191
                                                                                                                        );
                                                                                                                        var9 = var113;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != -1371835285
                                                                                                                            )
                                                                                                                         {
                                                                                                                            while (true) {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var191
                                                                                                                                        )
                                                                                                                                        != 1937754592
                                                                                                                                ) {
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var191
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        850371798
                                                                                                                                            ^ var191
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var10000 = 768119543
                                                                                                                                        ^ var191;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var191
                                                                                                                                            )
                                                                                                                                            == -1371835285
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var191
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1887080027
                                                                                                                                                    ^ var191
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var10000 = 1493127549
                                                                                                                                            ^ var191;
                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }

                                                                                                                        var191 = 1816972757
                                                                                                                            ^ var191;
                                                                                                                    } else {
                                                                                                                        var191 = m484(
                                                                                                                            var191,
                                                                                                                            1228617615
                                                                                                                        );
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 216909954:
                                                                                                                    var191 = 792721993
                                                                                                                        ^ var191;
                                                                                                                    String var21 = var8;
                                                                                                                    String var121 = wsuhkspvbh(
                                                                                                                        m478(),
                                                                                                                        var191
                                                                                                                    );
                                                                                                                    byte var22 = (byte)((var21.equals(
                                                                                                                        var121
                                                                                                                    )) ? 1 : 0);


                                                                                                                    if (var22
                                                                                                                        != (
                                                                                                                            1154971227
                                                                                                                                ^ var191
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != 649835226
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1122;
                                                                                                                        }

                                                                                                                        var191 = 1733752565
                                                                                                                            ^ var191;
                                                                                                                        byte var23 = (byte)(
                                                                                                                            595689646
                                                                                                                                ^ var191
                                                                                                                        );
                                                                                                                        var9 = var23;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != 470549873
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1108;
                                                                                                                        }

                                                                                                                        var191 = m484(
                                                                                                                            var191,
                                                                                                                            386614926
                                                                                                                        );

                                                                                                                        try {
                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 97315668
                                                                                                                                )
                                                                                                                             {
                                                                                                                                throw null;
                                                                                                                            }

                                                                                                                            throw new IllegalAccessException();
                                                                                                                        } catch (IllegalAccessException var185) {
                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                var191
                                                                                                                            )) {
                                                                                                                                case -1537855231:
                                                                                                                                    var191 = 891657461
                                                                                                                                        ^ var191;
                                                                                                                                    break;
                                                                                                                                case 1286268450:
                                                                                                                                    var191 = m484(
                                                                                                                                        var191,
                                                                                                                                        1211762193
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                        "Error in hash"
                                                                                                                                    );
                                                                                                                            }
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != 226154152
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1207;
                                                                                                                        }

                                                                                                                        var191 = 405076365
                                                                                                                            ^ var191;
                                                                                                                    } else {
                                                                                                                        var191 = 1566364931
                                                                                                                            ^ var191;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    var191 ^= 1919102794;
                                                                                                            }

                                                                                                            byte var24 = var9;
                                                                                                            var177 = var24
                                                                                                                ^ var191;
                                                                                                            label1070:
                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                var177
                                                                                                            )) {
                                                                                                                case 25072905:
                                                                                                                    var191 = m484(
                                                                                                                        var191,
                                                                                                                        113073125
                                                                                                                    );
                                                                                                                    Location var80 = par0;
                                                                                                                    byte var81 = var80.isPre();
                                                                                                                    if (var81
                                                                                                                        != (
                                                                                                                            523696317
                                                                                                                                ^ var191
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != -105396760
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1200;
                                                                                                                        }

                                                                                                                        var191 ^= 1054411625;
                                                                                                                        Minecraft var82 = mc;
                                                                                                                        EntityPlayerSP var83 = var82.thePlayer;
                                                                                                                        byte var84 = (byte)((var83.isUsingItem()) ? 1 : 0);
                                                                                                                        if (var84
                                                                                                                            != (
                                                                                                                                569373652
                                                                                                                                    ^ var191
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 260021921
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1104;
                                                                                                                            }

                                                                                                                            var191 = 1491276682
                                                                                                                                ^ var191;
                                                                                                                            NoSlow var85 = this;
                                                                                                                            int var86 = var85.tick;
                                                                                                                            byte var142 = (byte)(
                                                                                                                                2030887007
                                                                                                                                    ^ var191
                                                                                                                            );
                                                                                                                            if (var86
                                                                                                                                == var142
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var191
                                                                                                                                    )
                                                                                                                                    != -932773133
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1105;
                                                                                                                                }

                                                                                                                                var191 ^= 247500204;
                                                                                                                                byte var87 = (byte)((MovementUtils.isMoving()) ? 1 : 0);
                                                                                                                                if (var87
                                                                                                                                    != (
                                                                                                                                        2009886194
                                                                                                                                            ^ var191
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var191
                                                                                                                                        )
                                                                                                                                        != -1100779629
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1108;
                                                                                                                                    }

                                                                                                                                    var191 ^= 1651511072;
                                                                                                                                    Minecraft var88 = mc;
                                                                                                                                    EntityPlayerSP var89 = var88.thePlayer;
                                                                                                                                    byte var90 = (byte)((var89.isCollidedHorizontally) ? 1 : 0);
                                                                                                                                    if (var90
                                                                                                                                        == (
                                                                                                                                            364667602
                                                                                                                                                ^ var191
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var191
                                                                                                                                            )
                                                                                                                                            != -1377626480
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1105;
                                                                                                                                        }

                                                                                                                                        var191 = 1191126309
                                                                                                                                            ^ var191;
                                                                                                                                        Minecraft var91 = mc;
                                                                                                                                        EntityPlayerSP var92 = var91.thePlayer;
                                                                                                                                        byte var93 = (byte)((var92.isSneaking()) ? 1 : 0);
                                                                                                                                        if (var93
                                                                                                                                            == (
                                                                                                                                                1396918263
                                                                                                                                                    ^ var191
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var191
                                                                                                                                                )
                                                                                                                                                != -1709555782
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1109;
                                                                                                                                            }

                                                                                                                                            var191 = 2020017525
                                                                                                                                                ^ var191;
                                                                                                                                            Minecraft var94 = mc;
                                                                                                                                            GameSettings var95 = var94.gameSettings;
                                                                                                                                            KeyBinding var96 = var95.keyBindForward;
                                                                                                                                            byte var97 = (byte)((var96.isKeyDown()) ? 1 : 0);
                                                                                                                                            if (var97
                                                                                                                                                != (
                                                                                                                                                    723796610
                                                                                                                                                        ^ var191
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var191
                                                                                                                                                    )
                                                                                                                                                    != 1495405585
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    while (true) {
                                                                                                                                                        while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var191
                                                                                                                                                                )
                                                                                                                                                                != 1495405585
                                                                                                                                                        ) {
                                                                                                                                                        }

                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var191
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                591547222
                                                                                                                                                                    ^ var191
                                                                                                                                                            )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            int var258 = 824691116
                                                                                                                                                                ^ var191;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var191
                                                                                                                                                                    )
                                                                                                                                                                    == 1951251728
                                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var191
                                                                                                                                                                    )
                                                                                                                                                                    == (
                                                                                                                                                                        2010136512
                                                                                                                                                                            ^ var191
                                                                                                                                                                    )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                var258 = 601153152
                                                                                                                                                                    ^ var191;
                                                                                                                                                                throw new RuntimeException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                var191 = 221098209
                                                                                                                                                    ^ var191;
                                                                                                                                                Minecraft var98 = mc;
                                                                                                                                                EntityPlayerSP var99 = var98.thePlayer;
                                                                                                                                                byte var143 = (byte)(
                                                                                                                                                    638186082
                                                                                                                                                        ^ var191
                                                                                                                                                );
                                                                                                                                                var99.setSprinting(
                                                                                                                                                    (var143 != 0)
                                                                                                                                                );
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var191
                                                                                                                                                    )
                                                                                                                                                    != 810521369
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1109;
                                                                                                                                                }

                                                                                                                                                var191 = 658992894
                                                                                                                                                    ^ var191;
                                                                                                                                                NoSlow var100 = this;
                                                                                                                                                Minecraft var144 = mc;
                                                                                                                                                EntityPlayerSP var145 = var144.thePlayer;
                                                                                                                                                InventoryPlayer var146 = var145.inventory;
                                                                                                                                                int var147 = var146.currentItem;
                                                                                                                                                byte var164 = (byte)(
                                                                                                                                                    21929116
                                                                                                                                                        ^ var191
                                                                                                                                                );
                                                                                                                                                int var148 = var147
                                                                                                                                                    + var164;
                                                                                                                                                byte var165 = (byte)(
                                                                                                                                                    21929108
                                                                                                                                                        ^ var191
                                                                                                                                                );
                                                                                                                                                int var149 = var148
                                                                                                                                                    % var165;
                                                                                                                                                byte var166 = (byte)(
                                                                                                                                                    21929121
                                                                                                                                                        ^ var191
                                                                                                                                                );
                                                                                                                                                SlotSelector.Lease var101 = SlotSelector.selectSilent(
                                                                                                                                                    var100,
                                                                                                                                                    var149,
                                                                                                                                                    var166
                                                                                                                                                );
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var191
                                                                                                                                                    )
                                                                                                                                                    != 175432936
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1110;
                                                                                                                                                }

                                                                                                                                                var191 = 652062973
                                                                                                                                                    ^ var191;
                                                                                                                                                NoSlow var102 = this;
                                                                                                                                                SlotSelector.release(
                                                                                                                                                    var102
                                                                                                                                                );
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var191
                                                                                                                                                    )
                                                                                                                                                    != 1016685313
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1111;
                                                                                                                                                }

                                                                                                                                                var191 ^= 1575458705;
                                                                                                                                            } else {
                                                                                                                                                var191 = 1364261235
                                                                                                                                                    ^ var191;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            var191 = m484(
                                                                                                                                                var191,
                                                                                                                                                691534854
                                                                                                                                            );
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        label1003:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var191
                                                                                                                                            )) {
                                                                                                                                                case 105122816:
                                                                                                                                                    break label1003;
                                                                                                                                                case 111606746:
                                                                                                                                                default:
                                                                                                                                                    break label1151;
                                                                                                                                                case 169667274:
                                                                                                                                                    var191 ^= 1875433763;
                                                                                                                                                    break label1003;
                                                                                                                                                case 583161104:
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    label997:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var191
                                                                                                                                        )) {
                                                                                                                                            case 136078024:
                                                                                                                                                var191 ^= 230217219;
                                                                                                                                            case 562774064:
                                                                                                                                                break label997;
                                                                                                                                            case 723323058:
                                                                                                                                                break;
                                                                                                                                            case 1650386506:
                                                                                                                                            default:
                                                                                                                                                break label1106;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                NoSlow var103 = this;
                                                                                                                                int var150 = var103.tick;
                                                                                                                                byte var167 = (byte)(
                                                                                                                                    2054470640
                                                                                                                                        ^ var191
                                                                                                                                );
                                                                                                                                int var151 = var150
                                                                                                                                    + var167;
                                                                                                                                var103.tick = var151;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var191
                                                                                                                                    )
                                                                                                                                    == -744104053
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    label967:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var191
                                                                                                                                        )) {
                                                                                                                                            case 222451286:
                                                                                                                                                var191 ^= 1962740819;
                                                                                                                                                break label967;
                                                                                                                                            case 1102409105:
                                                                                                                                            default:
                                                                                                                                                break label1107;
                                                                                                                                            case 1213094031:
                                                                                                                                                break;
                                                                                                                                            case 1315732500:
                                                                                                                                                break label967;
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var191
                                                                                                                                            )
                                                                                                                                            != 204135744
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new RuntimeException();
                                                                                                                                    } catch (RuntimeException var181) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var191
                                                                                                                                        )) {
                                                                                                                                            case -1101866621:
                                                                                                                                                var191 ^= 1108906030;
                                                                                                                                                break;
                                                                                                                                            case 1951251728:
                                                                                                                                                var191 ^= 995851452;
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new IOException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var191
                                                                                                                                        )
                                                                                                                                        == -1365878543
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var191 = 2112788631
                                                                                                                                            ^ var191;
                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                    break label1116;
                                                                                                                                }
                                                                                                                                break label1105;
                                                                                                                            }

                                                                                                                            var191 = m484(
                                                                                                                                var191,
                                                                                                                                1912187215
                                                                                                                            );
                                                                                                                        } else {
                                                                                                                            var191 = m484(
                                                                                                                                var191,
                                                                                                                                689617605
                                                                                                                            );
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        label1030:
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var191
                                                                                                                            )) {
                                                                                                                                case 209362648:
                                                                                                                                    var191 ^= 398700972;
                                                                                                                                    break label1030;
                                                                                                                                case 252964235:
                                                                                                                                default:
                                                                                                                                    break label1200;
                                                                                                                                case 916959044:
                                                                                                                                    break label1030;
                                                                                                                                case 1463209233:
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }

                                                                                                                    NoSlow var104 = this;
                                                                                                                    byte var152 = (byte)(
                                                                                                                        150292753
                                                                                                                            ^ var191
                                                                                                                    );
                                                                                                                    var104.tick = var152;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var191
                                                                                                                        )
                                                                                                                        == 1202342024
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var191 = 1086921368
                                                                                                                            ^ var191;
                                                                                                                        return;
                                                                                                                    }
                                                                                                                    break label1104;
                                                                                                                case 25072907:
                                                                                                                    var191 = m484(
                                                                                                                        var191,
                                                                                                                        1944143966
                                                                                                                    );
                                                                                                                    break;
                                                                                                                case 25073137:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var191
                                                                                                                        )) {
                                                                                                                            case 25073137:
                                                                                                                                var191 ^= 522974987;
                                                                                                                            case 939586007:
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var191
                                                                                                                                    )
                                                                                                                                    == 889365144
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    label899:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var191
                                                                                                                                        )) {
                                                                                                                                            case 104221101:
                                                                                                                                                var191 ^= 820518194;
                                                                                                                                                break label899;
                                                                                                                                            case 946202338:
                                                                                                                                                break;
                                                                                                                                            case 1507820651:
                                                                                                                                            default:
                                                                                                                                                break label1117;
                                                                                                                                            case 1707424299:
                                                                                                                                                break label899;
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var191
                                                                                                                                            )
                                                                                                                                            != 153892963
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new IllegalAccessException();
                                                                                                                                    } catch (IllegalAccessException var178) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var191
                                                                                                                                        )) {
                                                                                                                                            case -1304278263:
                                                                                                                                                var191 = m484(
                                                                                                                                                    var191,
                                                                                                                                                    1852701374
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            case 971779234:
                                                                                                                                                var191 = 521680459
                                                                                                                                                    ^ var191;
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var191
                                                                                                                                            )
                                                                                                                                            != -1053974790
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            while (true) {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var191
                                                                                                                                                        )
                                                                                                                                                        != -1625690574
                                                                                                                                                ) {
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var191
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        645645376
                                                                                                                                                            ^ var191
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    int var239 = 2046779390
                                                                                                                                                        ^ var191;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var191
                                                                                                                                                            )
                                                                                                                                                            == -1053974790
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var191
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                1149479818
                                                                                                                                                                    ^ var191
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var239 = 498054504
                                                                                                                                                            ^ var191;
                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        var191 = m484(
                                                                                                                                            var191,
                                                                                                                                            270131286
                                                                                                                                        );
                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            case 983640330:
                                                                                                                            default:
                                                                                                                                break label1116;
                                                                                                                            case 1752613253:
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 25073141:
                                                                                                                    label1060:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var191
                                                                                                                        )) {
                                                                                                                            case 25073137:
                                                                                                                                var191 ^= 530470444;
                                                                                                                            case 291658603:
                                                                                                                                break label1060;
                                                                                                                            case 737099715:
                                                                                                                            default:
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var191
                                                                                                                                            )
                                                                                                                                            != -1101866621
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var191
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            5290181
                                                                                                                                                ^ var191
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var225 = 508157488
                                                                                                                                    ^ var191;
                                                                                                                                throw new RuntimeException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            case 1943746086:
                                                                                                                        }
                                                                                                                    }

                                                                                                                    Location var25 = par0;
                                                                                                                    byte var26 = var25.isPre();
                                                                                                                    if (var26
                                                                                                                        != (
                                                                                                                            102102388
                                                                                                                                ^ var191
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != 816819104
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1118;
                                                                                                                        }

                                                                                                                        var191 = 48868901
                                                                                                                            ^ var191;
                                                                                                                        Minecraft var27 = mc;
                                                                                                                        EntityPlayerSP var28 = var27.thePlayer;
                                                                                                                        byte var29 = (byte)((var28.isUsingItem()) ? 1 : 0);
                                                                                                                        if (var29
                                                                                                                            != (
                                                                                                                                83647313
                                                                                                                                    ^ var191
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 669178504
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1207;
                                                                                                                            }

                                                                                                                            var191 = 1076964575
                                                                                                                                ^ var191;
                                                                                                                            Minecraft var30 = mc;
                                                                                                                            EntityPlayerSP var31 = var30.thePlayer;
                                                                                                                            InventoryPlayer var32 = var31.inventory;
                                                                                                                            int var33 = var32.currentItem;
                                                                                                                            int var10 = var33;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 644594802
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1109;
                                                                                                                            }

                                                                                                                            var191 = 1080684269
                                                                                                                                ^ var191;
                                                                                                                            NoSlow var34 = this;
                                                                                                                            int var122 = var10;
                                                                                                                            byte var4 = (byte)(
                                                                                                                                77896043
                                                                                                                                    ^ var191
                                                                                                                            );
                                                                                                                            int var123 = var122
                                                                                                                                % var4;
                                                                                                                            byte var157 = (byte)(
                                                                                                                                77896034
                                                                                                                                    ^ var191
                                                                                                                            );
                                                                                                                            int var124 = var123
                                                                                                                                + var157;
                                                                                                                            byte var158 = (byte)(
                                                                                                                                77896031
                                                                                                                                    ^ var191
                                                                                                                            );
                                                                                                                            SlotSelector.Lease var35 = SlotSelector.selectSilent(
                                                                                                                                var34,
                                                                                                                                var124,
                                                                                                                                var158
                                                                                                                            );
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 623168280
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1121;
                                                                                                                            }

                                                                                                                            var191 ^= 1668539956;
                                                                                                                            NoSlow var36 = this;
                                                                                                                            int var125 = var10;
                                                                                                                            byte var159 = (byte)(
                                                                                                                                1742176080
                                                                                                                                    ^ var191
                                                                                                                            );
                                                                                                                            int var126 = var125
                                                                                                                                % var159;
                                                                                                                            byte var160 = (byte)(
                                                                                                                                1742176085
                                                                                                                                    ^ var191
                                                                                                                            );
                                                                                                                            int var127 = var126
                                                                                                                                + var160;
                                                                                                                            byte var161 = (byte)(
                                                                                                                                1742176107
                                                                                                                                    ^ var191
                                                                                                                            );
                                                                                                                            SlotSelector.Lease var37 = SlotSelector.selectSilent(
                                                                                                                                var36,
                                                                                                                                var127,
                                                                                                                                var161
                                                                                                                            );
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 1052506811
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1152;
                                                                                                                            }

                                                                                                                            var191 = 2080338983
                                                                                                                                ^ var191;
                                                                                                                            NoSlow var38 = this;
                                                                                                                            SlotSelector.release(
                                                                                                                                var38
                                                                                                                            );
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != -515875968
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1122;
                                                                                                                            }

                                                                                                                            var191 = 1984094326
                                                                                                                                ^ var191;
                                                                                                                        } else {
                                                                                                                            var191 = 1855369303
                                                                                                                                ^ var191;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    } else {
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var191
                                                                                                                            )) {
                                                                                                                                case 95719433:
                                                                                                                                    var191 ^= 1820270194;
                                                                                                                                case 346114695:
                                                                                                                                    break label1070;
                                                                                                                                case 756764924:
                                                                                                                                default:
                                                                                                                                    break label1152;
                                                                                                                                case 1159886189:
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                case 25073143:
                                                                                                                    label1039:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var191
                                                                                                                        )) {
                                                                                                                            case 25073137:
                                                                                                                                var191 ^= 1208267073;
                                                                                                                                break label1039;
                                                                                                                            case 935407011:
                                                                                                                            default:
                                                                                                                                break label1113;
                                                                                                                            case 1206990073:
                                                                                                                                break label1039;
                                                                                                                            case 1873477824:
                                                                                                                        }
                                                                                                                    }

                                                                                                                    NoSlow var52 = this;
                                                                                                                    byte var131 = (byte)(
                                                                                                                        1368330777
                                                                                                                            ^ var191
                                                                                                                    );
                                                                                                                    var52.f664 = (var131 != 0);
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var191
                                                                                                                        )
                                                                                                                        != -1938255670
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1102;
                                                                                                                    }

                                                                                                                    var191 = 484371423
                                                                                                                        ^ var191;
                                                                                                                    Location var53 = par0;
                                                                                                                    byte var54 = var53.isPre();
                                                                                                                    if (var54
                                                                                                                        == (
                                                                                                                            1297217990
                                                                                                                                ^ var191
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var191 = 91073103
                                                                                                                            ^ var191;
                                                                                                                        return;
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var191
                                                                                                                        )
                                                                                                                        != 1787809330
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1122;
                                                                                                                    }

                                                                                                                    var191 = 738720797
                                                                                                                        ^ var191;
                                                                                                                    Minecraft var55 = mc;
                                                                                                                    EntityPlayerSP var56 = var55.thePlayer;
                                                                                                                    byte var57 = (byte)((var56.isUsingItem()) ? 1 : 0);
                                                                                                                    if (var57
                                                                                                                        == (
                                                                                                                            1633027547
                                                                                                                                ^ var191
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var191 = m484(
                                                                                                                            var191,
                                                                                                                            694834770
                                                                                                                        );
                                                                                                                        return;
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var191
                                                                                                                        )
                                                                                                                        != 179318491
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1110;
                                                                                                                    }

                                                                                                                    var191 = 2023280449
                                                                                                                        ^ var191;
                                                                                                                    Minecraft var58 = mc;
                                                                                                                    EntityPlayerSP var59 = var58.thePlayer;
                                                                                                                    float var60 = var59.rotationYaw;
                                                                                                                    int var132 = PlayerBinding.getForwardValue();
                                                                                                                    float var133 = var132;
                                                                                                                    int var162 = PlayerBinding.getLeftValue();
                                                                                                                    float var163 = var162;
                                                                                                                    float var61 = PlayerBinding.adjustYaw(
                                                                                                                        var60,
                                                                                                                        var133,
                                                                                                                        var163
                                                                                                                    );
                                                                                                                    float var171 = var61;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var191
                                                                                                                        )
                                                                                                                        == -831105840
                                                                                                                        )
                                                                                                                     {
                                                                                                                        label1140: {
                                                                                                                            var191 = 1595289983
                                                                                                                                ^ var191;
                                                                                                                            Minecraft var62 = mc;
                                                                                                                            GameSettings var63 = var62.gameSettings;
                                                                                                                            KeyBinding var64 = var63.keyBindJump;
                                                                                                                            byte var65 = (byte)((var64.isKeyDown()) ? 1 : 0);
                                                                                                                            if (var65
                                                                                                                                != (
                                                                                                                                    1188625381
                                                                                                                                        ^ var191
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var191
                                                                                                                                    )
                                                                                                                                    != 919068458
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1200;
                                                                                                                                }

                                                                                                                                var191 ^= 1084512697;
                                                                                                                                Minecraft var66 = mc;
                                                                                                                                EntityPlayerSP var67 = var66.thePlayer;
                                                                                                                                byte var68 = (byte)((var67.onGround) ? 1 : 0);
                                                                                                                                if (var68
                                                                                                                                    != (
                                                                                                                                        108831324
                                                                                                                                            ^ var191
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var191
                                                                                                                                        )) {
                                                                                                                                            case 102030922:
                                                                                                                                                var191 ^= 1650718813;
                                                                                                                                                break label1140;
                                                                                                                                            case 663865476:
                                                                                                                                            default:
                                                                                                                                                break label1110;
                                                                                                                                            case 1501279975:
                                                                                                                                                break label1140;
                                                                                                                                            case 2001506318:
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var191
                                                                                                                                    )
                                                                                                                                    != 870650592
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1200;
                                                                                                                                }

                                                                                                                                var191 = 1264728088
                                                                                                                                    ^ var191;
                                                                                                                            } else {
                                                                                                                                var191 = 197550497
                                                                                                                                    ^ var191;
                                                                                                                            }

                                                                                                                            float var69 = var171;
                                                                                                                            float var134 = 45.0F;
                                                                                                                            float var70 = var69
                                                                                                                                - var134;
                                                                                                                            var171 = var70;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 1760875042
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1118;
                                                                                                                            }

                                                                                                                            var191 = 1433541831
                                                                                                                                ^ var191;
                                                                                                                            NoSlow var71 = this;
                                                                                                                            byte var135 = (byte)(
                                                                                                                                409765506
                                                                                                                                    ^ var191
                                                                                                                            );
                                                                                                                            var71.f664 = (var135 != 0);
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != -1016843240
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1207;
                                                                                                                            }

                                                                                                                            var191 = 2087967874
                                                                                                                                ^ var191;
                                                                                                                        }

                                                                                                                        float var72 = var171;
                                                                                                                        float var73 = MathHelper.wrapAngleTo180_float(
                                                                                                                            var72
                                                                                                                        );
                                                                                                                        float var172 = var73;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            != 553308171
                                                                                                                            )
                                                                                                                         {
                                                                                                                            do {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var191
                                                                                                                                        )
                                                                                                                                        != 553308171
                                                                                                                                ) {
                                                                                                                                }
                                                                                                                            } while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var191
                                                                                                                                    )
                                                                                                                                    != (
                                                                                                                                        170859500
                                                                                                                                            ^ var191
                                                                                                                                    )
                                                                                                                            );

                                                                                                                            int var223 = 357055332
                                                                                                                                ^ var191;
                                                                                                                            throw new RuntimeException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }

                                                                                                                        var191 = 1392964436
                                                                                                                            ^ var191;
                                                                                                                        float var74 = var172;
                                                                                                                        Minecraft var136 = mc;
                                                                                                                        EntityPlayerSP var137 = var136.thePlayer;
                                                                                                                        float var138 = var137.rotationPitch;
                                                                                                                        RotationUtils.Request var75 = RotationUtils.request(
                                                                                                                            var74,
                                                                                                                            var138
                                                                                                                        );
                                                                                                                        NoSlow var139 = this;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            == -1194505559
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var191 = 1596593713
                                                                                                                                ^ var191;
                                                                                                                            RotationUtils.Request var76 = var75.owner(
                                                                                                                                var139
                                                                                                                            );
                                                                                                                            byte var140 = (byte)(
                                                                                                                                1748221798
                                                                                                                                    ^ var191
                                                                                                                            );
                                                                                                                            RotationUtils.Request var77 = var76.priority(
                                                                                                                                var140
                                                                                                                            );
                                                                                                                            float var141 = 180.0F;
                                                                                                                            RotationUtils.Request var78 = var77.speed(
                                                                                                                                var141
                                                                                                                            );
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 1100872483
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var191
                                                                                                                                            )
                                                                                                                                            != 1100872483
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var191
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            1080104520
                                                                                                                                                ^ var191
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var222 = 115646740
                                                                                                                                    ^ var191;
                                                                                                                                throw new RuntimeException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var191 = 1220619086
                                                                                                                                ^ var191;
                                                                                                                            RotationUtils.Rotation var79 = RotationUtils.submit(
                                                                                                                                var78
                                                                                                                            );
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 127181137
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1199;
                                                                                                                            }

                                                                                                                            var191 = 758293145
                                                                                                                                ^ var191;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                == 1845605784
                                                                                                                                )
                                                                                                                             {
                                                                                                                                label860:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var191
                                                                                                                                    )) {
                                                                                                                                        case 178545722:
                                                                                                                                            var191 ^= 497033945;
                                                                                                                                            break label860;
                                                                                                                                        case 543767887:
                                                                                                                                        default:
                                                                                                                                            break label1123;
                                                                                                                                        case 925195002:
                                                                                                                                            break;
                                                                                                                                        case 1332741835:
                                                                                                                                            break label860;
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var191
                                                                                                                                        )
                                                                                                                                        != 263862253
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new RuntimeException();
                                                                                                                                } catch (RuntimeException var182) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var191
                                                                                                                                    )) {
                                                                                                                                        case -2097110192:
                                                                                                                                            var191 ^= 263552679;
                                                                                                                                            break;
                                                                                                                                        case 221160674:
                                                                                                                                            var191 = m484(
                                                                                                                                                var191,
                                                                                                                                                1584447057
                                                                                                                                            );
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var191
                                                                                                                                    )
                                                                                                                                    == -22325656
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var191 = 1474902340
                                                                                                                                        ^ var191;
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                break label1121;
                                                                                                                            }
                                                                                                                            break label1106;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    break label1152;
                                                                                                                default:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var191
                                                                                                                        )) {
                                                                                                                            case 25073137:
                                                                                                                                var191 = 1371009233
                                                                                                                                    ^ var191;
                                                                                                                                return;
                                                                                                                            case 448533323:
                                                                                                                                return;
                                                                                                                            case 523988749:
                                                                                                                            default:
                                                                                                                                break label1102;
                                                                                                                            case 1927221056:
                                                                                                                        }
                                                                                                                    }
                                                                                                            }

                                                                                                            Minecraft var39 = mc;
                                                                                                            EntityPlayerSP var40 = var39.thePlayer;
                                                                                                            byte var41 = (byte)((var40.isUsingItem()) ? 1 : 0);
                                                                                                            if (var41
                                                                                                                == (
                                                                                                                    1785391878
                                                                                                                        ^ var191
                                                                                                                )) {
                                                                                                                var191 = m484(
                                                                                                                    var191,
                                                                                                                    576108687
                                                                                                                );
                                                                                                                return;
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var191
                                                                                                                )
                                                                                                                != 1398233139
                                                                                                                )
                                                                                                             {
                                                                                                                break label1108;
                                                                                                            }

                                                                                                            var191 ^= 1779483498;
                                                                                                            Minecraft var42 = mc;
                                                                                                            EntityPlayerSP var43 = var42.thePlayer;
                                                                                                            int var44 = var43.ticksExisted;
                                                                                                            byte var128 = (byte)(
                                                                                                                8005743
                                                                                                                    ^ var191
                                                                                                            );
                                                                                                            int var45 = var44
                                                                                                                % var128;
                                                                                                            if (var45
                                                                                                                == (
                                                                                                                    8005740
                                                                                                                        ^ var191
                                                                                                                )) {
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var191
                                                                                                                    )
                                                                                                                    == 64045920
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var191 ^= 925112110;
                                                                                                                    Minecraft var46 = mc;
                                                                                                                    EntityPlayerSP var47 = var46.thePlayer;
                                                                                                                    NetHandlerPlayClient var48 = var47.sendQueue;
                                                                                                                    C07PacketPlayerDigging.Action var5 = C07PacketPlayerDigging.Action.RELEASE_USE_ITEM;
                                                                                                                    BlockPos var6 = BlockPos.ORIGIN;
                                                                                                                    EnumFacing var7 = EnumFacing.DOWN;
                                                                                                                    C07PacketPlayerDigging var129 = new C07PacketPlayerDigging(
                                                                                                                        var5,
                                                                                                                        var6,
                                                                                                                        var7
                                                                                                                    );
                                                                                                                    var48.addToSendQueue(
                                                                                                                        var129
                                                                                                                    );
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var191
                                                                                                                        )
                                                                                                                        == -1158546927
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var191 = m484(
                                                                                                                            var191,
                                                                                                                            1335864645
                                                                                                                        );

                                                                                                                        try {
                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != 167211564
                                                                                                                                )
                                                                                                                             {
                                                                                                                                throw null;
                                                                                                                            }

                                                                                                                            throw new IllegalAccessException();
                                                                                                                        } catch (IllegalAccessException var180) {
                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                var191
                                                                                                                            )) {
                                                                                                                                case -1376873344:
                                                                                                                                    var191 = m484(
                                                                                                                                        var191,
                                                                                                                                        1412413549
                                                                                                                                    );
                                                                                                                                    break;
                                                                                                                                case -972255173:
                                                                                                                                    var191 = 961804538
                                                                                                                                        ^ var191;
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    throw new IOException(
                                                                                                                                        "Error in hash"
                                                                                                                                    );
                                                                                                                            }
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var191
                                                                                                                            )
                                                                                                                            == 210982890
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var191 = m484(
                                                                                                                                var191,
                                                                                                                                162412916
                                                                                                                            );
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        break label1121;
                                                                                                                    }
                                                                                                                    break label1208;
                                                                                                                }
                                                                                                                break label1113;
                                                                                                            }

                                                                                                            var191 = m484(
                                                                                                                var191,
                                                                                                                2098428841
                                                                                                            );
                                                                                                            Minecraft var49 = mc;
                                                                                                            EntityPlayerSP var50 = var49.thePlayer;
                                                                                                            NetHandlerPlayClient var51 = var50.sendQueue;
                                                                                                            Minecraft var168 = mc;
                                                                                                            EntityPlayerSP var169 = var168.thePlayer;
                                                                                                            ItemStack var170 = var169.getHeldItem();
                                                                                                            C08PacketPlayerBlockPlacement var130 = new C08PacketPlayerBlockPlacement(
                                                                                                                var170
                                                                                                            );
                                                                                                            var51.addToSendQueue(
                                                                                                                var130
                                                                                                            );
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var191
                                                                                                                )
                                                                                                                != -347431381
                                                                                                                )
                                                                                                             {
                                                                                                                break label1199;
                                                                                                            }

                                                                                                            label975:
                                                                                                            while (true) {
                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                    var191
                                                                                                                )) {
                                                                                                                    case 50097956:
                                                                                                                        var191 ^= 819925013;
                                                                                                                        break label975;
                                                                                                                    case 306451646:
                                                                                                                    default:
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var191
                                                                                                                                    )
                                                                                                                                    != -185914952
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var191
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    2065904809
                                                                                                                                        ^ var191
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var241 = 1038445150
                                                                                                                            ^ var191;
                                                                                                                        throw new RuntimeException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    case 682571644:
                                                                                                                        break;
                                                                                                                    case 1944789726:
                                                                                                                        break label975;
                                                                                                                }
                                                                                                            }

                                                                                                            try {
                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                        var191
                                                                                                                    )
                                                                                                                    != 110194389
                                                                                                                    )
                                                                                                                 {
                                                                                                                    throw null;
                                                                                                                }

                                                                                                                throw new IOException();
                                                                                                            } catch (IOException var179) {
                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                    var191
                                                                                                                )) {
                                                                                                                    case -610622455:
                                                                                                                        var191 = 1379102205
                                                                                                                            ^ var191;
                                                                                                                        break;
                                                                                                                    case 1840389762:
                                                                                                                        var191 = 620133036
                                                                                                                            ^ var191;
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        throw new RuntimeException(
                                                                                                                            "Error in hash"
                                                                                                                        );
                                                                                                                }
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var191
                                                                                                                )
                                                                                                                == 1241631715
                                                                                                                )
                                                                                                             {
                                                                                                                var191 = 561801973
                                                                                                                    ^ var191;
                                                                                                                return;
                                                                                                            }
                                                                                                            break label1106;
                                                                                                        }
                                                                                                    }
                                                                                                }

                                                                                                while (true) {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var191
                                                                                                            )
                                                                                                            != 436074217
                                                                                                    ) {
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var191
                                                                                                        )
                                                                                                        == (
                                                                                                            2145292515
                                                                                                                ^ var191
                                                                                                        )) {
                                                                                                        int var284 = 648217464
                                                                                                            ^ var191;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var191
                                                                                                                )
                                                                                                                == 1602395027
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var191
                                                                                                                )
                                                                                                                == (
                                                                                                                    1434851135
                                                                                                                        ^ var191
                                                                                                                )) {
                                                                                                            var284 = 535805932
                                                                                                                ^ var191;
                                                                                                            throw new IOException(
                                                                                                                "double"
                                                                                                            );
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var191
                                                                                                        )
                                                                                                        != -1537855231
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var191
                                                                                                    )
                                                                                                    == (
                                                                                                        274134937
                                                                                                            ^ var191
                                                                                                    )) {
                                                                                                    int var290 = 1961096380
                                                                                                        ^ var191;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var191
                                                                                                            )
                                                                                                            == 1052506811
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var191
                                                                                                            )
                                                                                                            == (
                                                                                                                1706653847
                                                                                                                    ^ var191
                                                                                                            )) {
                                                                                                        var290 = 1722246229
                                                                                                            ^ var191;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var191
                                                                                                                )
                                                                                                                == -1194505559
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var191
                                                                                                                )
                                                                                                                == (
                                                                                                                    1337181946
                                                                                                                        ^ var191
                                                                                                                )) {
                                                                                                            var290 = 1078431359
                                                                                                                ^ var191;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var191
                                                                                                                    )
                                                                                                                    == -831105840
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var191
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1942659019
                                                                                                                            ^ var191
                                                                                                                    )) {
                                                                                                                var290 = 985567418
                                                                                                                    ^ var191;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var191
                                                                                                                        )
                                                                                                                        == -444867638
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var191
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            830489076
                                                                                                                                ^ var191
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var290 = 960965861
                                                                                                                        ^ var191;
                                                                                                                    throw new IllegalAccessException();
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var191
                                                                                                    )
                                                                                                    != -1938255670
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var191
                                                                                                )
                                                                                                != (1136826100 ^ var191)
                                                                                        );

                                                                                        int var224 = 1488410840
                                                                                            ^ var191;
                                                                                        throw new RuntimeException(
                                                                                            "double"
                                                                                        );
                                                                                    }

                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var191
                                                                                                )
                                                                                                != -1535590653
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var191
                                                                                            )
                                                                                            == (1049670988 ^ var191)) {
                                                                                            int var277 = 1106853775
                                                                                                ^ var191;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var191
                                                                                                    )
                                                                                                    == -105396760
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var191
                                                                                                    )
                                                                                                    == (
                                                                                                        495535598
                                                                                                            ^ var191
                                                                                                    )) {
                                                                                                var277 = 104469451
                                                                                                    ^ var191;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var191
                                                                                                        )
                                                                                                        == 870650592
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var191
                                                                                                        )
                                                                                                        == (
                                                                                                            1730661707
                                                                                                                ^ var191
                                                                                                        )) {
                                                                                                    var277 = 2140105540
                                                                                                        ^ var191;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var191
                                                                                                            )
                                                                                                            == 1598316691
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var191
                                                                                                            )
                                                                                                            == (
                                                                                                                374614548
                                                                                                                    ^ var191
                                                                                                            )) {
                                                                                                        var277 = 1960399659
                                                                                                            ^ var191;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var191
                                                                                                                )
                                                                                                                == 919068458
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var191
                                                                                                                )
                                                                                                                == (
                                                                                                                    1040946748
                                                                                                                        ^ var191
                                                                                                                )) {
                                                                                                            var277 = 711357435
                                                                                                                ^ var191;
                                                                                                            throw new IOException(
                                                                                                                "double"
                                                                                                            );
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var191
                                                                                            )
                                                                                            != 260021921
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var191
                                                                                        )
                                                                                        == (1081398102 ^ var191)) {
                                                                                        int var282 = 1961935567
                                                                                            ^ var191;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var191
                                                                                                )
                                                                                                == 1202342024
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var191
                                                                                                )
                                                                                                == (1278463361 ^ var191)
                                                                                            )
                                                                                         {
                                                                                            var282 = 505894188 ^ var191;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }

                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var191
                                                                                        )
                                                                                        != -932773133
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var191
                                                                                    )
                                                                                    == (1309400859 ^ var191)) {
                                                                                    int var274 = 2109322658 ^ var191;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var191
                                                                                            )
                                                                                            == -744104053
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var191
                                                                                            )
                                                                                            == (1339178887 ^ var191)) {
                                                                                        var274 = 1046572903 ^ var191;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var191
                                                                                                )
                                                                                                == -1377626480
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var191
                                                                                                )
                                                                                                == (825416103 ^ var191)
                                                                                            )
                                                                                         {
                                                                                            var274 = 90278089 ^ var191;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var191
                                                                                    )
                                                                                    != 1241631715
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var191
                                                                                )
                                                                                == (1576724710 ^ var191)) {
                                                                                int var267 = 1434518995 ^ var191;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var191
                                                                                        )
                                                                                        == 1845605784
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var191
                                                                                        )
                                                                                        == (882472970 ^ var191)) {
                                                                                    var267 = 1951154743 ^ var191;
                                                                                    throw new RuntimeException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                                != 1098215072
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                            == (1314216439 ^ var191)) {
                                                                            int var269 = 370057872 ^ var191;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var191
                                                                                    )
                                                                                    == 1804238497
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var191
                                                                                    )
                                                                                    == (387560128 ^ var191)) {
                                                                                var269 = 142225431 ^ var191;
                                                                                throw new IOException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                            != 1398233139
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                        == (228512809 ^ var191)) {
                                                                        int var264 = 2054780538 ^ var191;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                                == 470549873
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                                == (1742142928 ^ var191)) {
                                                                            var264 = 1441990778 ^ var191;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var191
                                                                                    )
                                                                                    == -1100779629
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var191
                                                                                    )
                                                                                    == (9243523 ^ var191)) {
                                                                                var264 = 71164986 ^ var191;
                                                                                throw new RuntimeException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                        != 644594802
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                    == (4253241 ^ var191)) {
                                                                    int var260 = 350680846 ^ var191;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                            == -1709555782
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                            == (251355786 ^ var191)) {
                                                                        var260 = 1875058138 ^ var191;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                                == -1304278263
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                                == (1670944022 ^ var191)) {
                                                                            var260 = 348420872 ^ var191;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var191
                                                                                    )
                                                                                    == 810521369
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var191
                                                                                    )
                                                                                    == (605121842 ^ var191)) {
                                                                                var260 = 1457947922 ^ var191;
                                                                                throw new RuntimeException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != 175432936
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                == (1490103747 ^ var191)) {
                                                                int var256 = 1758974003 ^ var191;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                        == 179318491
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                        == (1094825277 ^ var191)) {
                                                                    var256 = 1007688195 ^ var191;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != 1016685313) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                            != (1928950484 ^ var191)
                                                    );

                                                    int var255 = 1692007482 ^ var191;
                                                    throw new IllegalAccessException("double");
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != -347431381) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                        == (560938934 ^ var191)) {
                                                        int var242 = 1289221531 ^ var191;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -610622455
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                == (880463636 ^ var191)) {
                                                            var242 = 1842428207 ^ var191;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                    == -1376873344
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                    == (29032375 ^ var191)) {
                                                                var242 = 23224361 ^ var191;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                        == 127181137
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                        == (2085007366 ^ var191)) {
                                                                    var242 = 1487139326 ^ var191;
                                                                    throw new IllegalAccessException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != 64045920) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != (1820198086 ^ var191));

                                            int var246 = 916690533 ^ var191;
                                            throw new IOException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != -2097110192) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (2145888679 ^ var191)) {
                                                int var247 = 353954369 ^ var191;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -1300962677
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                        == (1226582971 ^ var191)) {
                                                    var247 = 1041900579 ^ var191;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -972255173
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                            == (1574721526 ^ var191)) {
                                                        var247 = 1461206353 ^ var191;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -1158546927
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                                == (997299161 ^ var191)) {
                                                            var247 = 1779487939 ^ var191;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != 889365144) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1035525309 ^ var191)) {
                                            int var271 = 1321217443 ^ var191;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -1365878543
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1351834235 ^ var191)) {
                                                var271 = 567062995 ^ var191;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == 1840389762
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191)
                                                        == (1343625676 ^ var191)) {
                                                    var271 = 950297912 ^ var191;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != -935882415) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1213251481 ^ var191)) {
                                        int var237 = 388335504 ^ var191;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -866313536
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (155541448 ^ var191)) {
                                            var237 = 1253945389 ^ var191;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != 816819104) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1159331358 ^ var191)) {
                                    int var235 = 187744341 ^ var191;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == 1760875042
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (337325313 ^ var191)) {
                                        var235 = 580616569 ^ var191;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != 971779234) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1104233997 ^ var191)) {
                                int var231 = 2069455491 ^ var191;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == 669178504
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1273128302 ^ var191)) {
                                    var231 = 1564137403 ^ var191;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == 226154152
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (708550533 ^ var191)) {
                                        var231 = 394606363 ^ var191;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -1016843240
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (407991185 ^ var191)) {
                                            var231 = 2048600128 ^ var191;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != 210982890) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1270007290 ^ var191)) {
                            int var251 = 1520228103 ^ var191;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == 623168280
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1127065341 ^ var191)) {
                                var251 = 1023219114 ^ var191;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -22325656
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1049630857 ^ var191)) {
                                    var251 = 2069983439 ^ var191;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == 422045369
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1172949586 ^ var191)) {
                                        var251 = 1419533359 ^ var191;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != 221160674) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (248293119 ^ var191)) {
                        int var226 = 1652597384 ^ var191;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -515875968
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (2136981319 ^ var191)) {
                            var226 = 1653195247 ^ var191;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == 1787809330
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1827195886 ^ var191)) {
                                var226 = 1969449246 ^ var191;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -1291772279
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (169083770 ^ var191)) {
                                    var226 = 272396006 ^ var191;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == 649835226
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (661911249 ^ var191)) {
                                        var226 = 921624740 ^ var191;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != -1037568544) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (138780194 ^ var191)) {
                    int var286 = 1620684687 ^ var191;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -1087212702
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (511401278 ^ var191)) {
                        var286 = 1348203590 ^ var191;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) != -916115757) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (896764354 ^ var191)) {
                int var217 = 598192437 ^ var191;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == 1675470160
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1122452020 ^ var191)) {
                    var217 = 1686171392 ^ var191;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == -2054904134
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var191) == (1997235450 ^ var191)) {
                        var217 = 915102094 ^ var191;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    static {
        f668[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f668[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f668[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f668[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f668[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f668[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f668[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f668[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f668[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f668[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f668[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f668[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f668[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f668[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f668[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f668[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f668[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f668[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f668[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-520632946446018153L).nextInt();
        f665 = -1706664138 ^ var3;
    }

    public static String wsuhkspvbh(byte[] par0, int par1) {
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
        String var29 = f667;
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

    private static byte[] m469() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 0};
    }

    private static byte[] m470() {
        return new byte[]{0, 0, 0, 3, 0, 0, 0, 4};
    }

    private static byte[] m471() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 7};
    }

    private static byte[] m472() {
        return new byte[]{0, 0, 0, 5, 0, 0, 0, 13};
    }

    private static byte[] m473() {
        return new byte[]{0, 0, 0, 19, 0, 0, 0, 18};
    }

    private static byte[] m474() {
        return new byte[]{0, 0, 0, 9, 0, 0, 0, 37};
    }

    private static byte[] m475() {
        return new byte[]{0, 0, 0, 19, 0, 0, 0, 46};
    }

    private static byte[] m476() {
        return new byte[]{0, 0, 0, 9, 0, 0, 0, 65};
    }

    private static byte[] m477() {
        return new byte[]{0, 0, 0, 9, 0, 0, 0, 74};
    }

    private static byte[] m478() {
        return new byte[]{0, 0, 0, 19, 0, 0, 0, 83};
    }

    private static byte[] m479() {
        return new byte[]{0, 0, 0, 3, 0, 0, 0, 102};
    }

    private static byte[] m480() {
        return new byte[]{0, 0, 0, 9, 0, 0, 0, 105};
    }

    private static byte[] m481() {
        return new byte[]{0, 0, 0, 8, 0, 0, 0, 114};
    }

    private static byte[] m482() {
        return new byte[]{0, 0, 0, 8, 0, 0, 0, 122};
    }

    private static byte[] m483() {
        return new byte[]{
            56,
            126,
            50,
            88,
            53,
            93,
            48,
            87,
            55,
            119,
            54,
            92,
            54,
            66,
            49,
            96,
            54,
            89,
            53,
            66,
            50,
            92,
            48,
            88,
            49,
            94,
            56,
            106,
            52,
            64,
            53,
            87,
            51,
            74,
            50,
            92,
            51,
            101,
            52,
            87,
            55,
            71,
            54,
            81,
            53,
            91,
            50,
            80,
            54,
            88,
            51,
            81,
            50,
            21,
            51,
            98,
            52,
            68,
            55,
            86,
            54,
            86,
            53,
            90,
            50,
            87,
            54,
            67,
            51,
            95,
            50,
            90,
            51,
            92,
            49,
            96,
            55,
            83,
            53,
            68,
            52,
            80,
            52,
            93,
            49,
            83,
            55,
            93,
            53,
            87,
            52,
            1,
            51,
            96,
            55,
            84,
            55,
            67,
            48,
            90,
            55,
            91,
            55,
            83,
            53,
            88,
            55,
            87,
            57,
            23,
            51,
            103,
            55,
            71,
            55,
            82,
            48,
            93,
            55,
            90,
            55,
            84,
            53,
            67,
            55,
            89,
            57,
            88,
            51,
            89,
            49,
            100,
            57,
            86,
            56,
            69,
            57,
            86,
            49,
            88,
            49,
            87,
            57,
            88,
            56,
            86,
            57,
            7,
            56,
            103,
            53,
            80,
            49,
            69,
            52,
            85,
            48,
            80,
            48,
            81,
            49,
            94,
            49,
            83,
            54,
            2,
            49,
            102,
            53,
            85,
            57,
            67,
            49,
            81,
            50,
            95,
            49,
            85,
            53,
            91,
            57,
            80,
            49,
            18,
            50,
            103,
            49,
            67,
            53,
            81,
            57,
            83,
            49,
            91,
            50,
            84,
            49,
            69,
            53,
            93,
            57,
            88,
            49,
            92,
            49,
            119,
            56,
            119,
            56,
            102,
            50,
            103,
            51,
            83,
            57,
            66,
            57,
            82,
            55,
            80,
            50,
            84,
            51,
            93,
            57,
            81,
            57,
            3,
            49,
            100,
            53,
            82,
            55,
            64,
            57,
            84,
            49,
            81,
            49,
            87,
            53,
            92,
            55,
            83,
            55,
            113,
            50,
            70,
            48,
            89,
            55,
            95,
            52,
            5,
            54,
            1,
            52,
            6,
            48,
            3
        };
    }

    private static int m484(int par0, int par1) {
        return par1 ^ par0;
    }
}
