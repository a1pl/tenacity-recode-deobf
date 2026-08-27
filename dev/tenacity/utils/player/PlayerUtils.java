package dev.tenacity.utils.player;
import dev.tenacity.Client;


import dev.tenacity.module.ModuleManager;
import dev.tenacity.utils.client.addons.api.bindings.ClientBinding;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.combat.KeepSprint;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.item.ItemStack;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class PlayerUtils {
    private static final Minecraft f2240;
    private static int f2241;
    private transient int f2242;
    private static byte[] f2243 = m2253();
    private static String[] f2244 = new String[15];

    public PlayerUtils() {
        super();
        int var4 = 429617615 ^ 1621639546;
        
        
        var4 = m2254(var4, 1528414306);
        var4 = 1518566891 ^ 759020722 ^ Integer.parseInt("1435775374");
        this.f2242 = 1159969846 ^ f2241;
        var4 = 1862541718 ^ var4;
    }

    public static boolean isJumping() {
        int var12;
        label119: {
            label108: {
                var12 = 926388390 ^ 1102773517 ^ 1137509005;
                var12 = 1854948138 ^ var12;
                Minecraft var0 = f2240;
                GuiScreen var1 = var0.currentScreen;
                if (var1 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -561946526) {
                        break label119;
                    }

                    var12 ^= 188956965;
                    Minecraft var2 = f2240;
                    GameSettings var3 = var2.gameSettings;
                    KeyBinding var4 = var3.keyBindJump;
                    int var5 = var4.getKeyCode();
                    byte var6 = (byte)((ClientBinding.isKeyDown(var5)) ? 1 : 0);
                    if (var6 != (1351839017 ^ var12)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -2070189750) {
                            break label119;
                        }

                        var12 = 1900959530 ^ var12;
                        byte var7 = (byte)(568146434 ^ var12);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 250204185) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 250204185) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1081407225 ^ var12));

                            int var10000 = 776468339 ^ var12;
                            throw new RuntimeException("double");
                        }

                        var12 = m2254(var12, 1501384597);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 162962290) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var11) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                                case -989614925:
                                    var12 = 702742522 ^ var12;
                                    break;
                                case 674832192:
                                    var12 = 1413851524 ^ var12;
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1978379422) {
                            var12 = m2254(var12, 2016745993);
                            return (var7 != 0);
                        }
                        break label108;
                    }

                    var12 ^= 794905368;
                } else {
                    label106:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                            case 31657607:
                                var12 ^= 606210621;
                                break label106;
                            case 1396984153:
                                break;
                            case 1655378693:
                                break label106;
                            case 1659941309:
                            default:
                                break label108;
                        }
                    }
                }

                byte var24 = (byte)(2146575921 ^ var12);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -7261813) {
                    var12 = 1451603540 ^ var12;
                    return (var24 != 0);
                }
                break label119;
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1978379422) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (86100349 ^ var12));

            int var17 = 1032280201 ^ var12;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -2070189750) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (663395273 ^ var12)) {
                int var18 = 130265568 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -989614925
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (363897751 ^ var12)) {
                    var18 = 2126991492 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 674832192
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1909181455 ^ var12)) {
                        var18 = 1720844911 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -7261813
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (414076613 ^ var12)) {
                            var18 = 2138086560 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -561946526
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1017551478 ^ var12)) {
                                var18 = 1402252970 ^ var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1270645545
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1288386537 ^ var12)) {
                                    var18 = 516101012 ^ var12;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static boolean isSneaking() {
        int var12;
        label112: {
            label111: {
                var12 = 1538036202 ^ 1247465957 ^ 1137509005;
                var12 = 1866821651 ^ var12;
                Minecraft var0 = f2240;
                GuiScreen var1 = var0.currentScreen;
                if (var1 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -336489335) {
                        break label112;
                    }

                    var12 ^= 1276731070;
                    Minecraft var2 = f2240;
                    GameSettings var3 = var2.gameSettings;
                    KeyBinding var4 = var3.keyBindSneak;
                    int var5 = var4.getKeyCode();
                    byte var6 = (byte)((ClientBinding.isKeyDown(var5)) ? 1 : 0);
                    if (var6 != (1902603311 ^ var12)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1959042693) {
                            break label112;
                        }

                        var12 ^= 1097393127;
                        byte var7 = (byte)(806326217 ^ var12);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -2139324863) {
                            var12 = m2254(var12, 2107510530);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 105489430) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var11) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                                    case 142114505:
                                        var12 = 1787955953 ^ var12;
                                        break;
                                    case 1821115986:
                                        var12 = 101484002 ^ var12;
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1558718786) {
                                var12 = 1936096018 ^ var12;
                                return (var7 != 0);
                            }
                            break label112;
                        }
                        break label111;
                    }

                    label108:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                            case 196612348:
                                var12 ^= 42973267;
                                break label108;
                            case 1225691354:
                            default:
                                break label112;
                            case 1414459356:
                                break;
                            case 1694939001:
                                break label108;
                        }
                    }
                } else {
                    label94:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                            case 119848070:
                                var12 ^= 1318512365;
                            case 190886187:
                                break label94;
                            case 363852710:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 142114505) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1481157541 ^ var12));

                                int var18 = 2103239797 ^ var12;
                                throw new RuntimeException("double");
                            case 721258837:
                        }
                    }
                }

                byte var22 = (byte)(1944638588 ^ var12);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1622760477) {
                    var12 = 1259579974 ^ var12;
                    return (var22 != 0);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -2139324863) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1523790304 ^ var12)) {
                    int var19 = 608294976 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -941887023
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1537506481 ^ var12)) {
                        var19 = 467624981 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1622760477
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2104320339 ^ var12)) {
                            var19 = 449227864 ^ var12;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1959042693) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1103101794 ^ var12)) {
                int var10000 = 1248721404 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -336489335
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1764871332 ^ var12)) {
                    var10000 = 355847260 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1558718786
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (918254704 ^ var12)) {
                        var10000 = 540951106 ^ var12;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    public static boolean isMovingLeft() {
        int var12;
        label130: {
            var12 = 1718351241 ^ 1252282188 ^ 1137509005;
            var12 = 1188869643 ^ var12;
            Minecraft var0 = f2240;
            GuiScreen var1 = var0.currentScreen;
            if (var1 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1324380697) {
                    break label130;
                }

                var12 ^= 1005767192;
                Minecraft var2 = f2240;
                GameSettings var3 = var2.gameSettings;
                KeyBinding var4 = var3.keyBindLeft;
                int var5 = var4.getKeyCode();
                byte var6 = (byte)((ClientBinding.isKeyDown(var5)) ? 1 : 0);
                if (var6 != (304923739 ^ var12)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1855577384) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1855577384) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (2142311075 ^ var12));

                        int var19 = 618681412 ^ var12;
                        throw new IOException("double");
                    }

                    var12 = 155443831 ^ var12;
                    byte var7 = (byte)(460269101 ^ var12);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -612814496) {
                        var12 = 859273894 ^ var12;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 237706003) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var11) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                                case 125866833:
                                    var12 = m2254(var12, 39170211);
                                    break;
                                case 1120068689:
                                    var12 = m2254(var12, 184417859);
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 355276361) {
                            var12 = 1217105124 ^ var12;
                            return (var7 != 0);
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -612814496) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1966749076 ^ var12)) {
                            int var10000 = 1600918925 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 355276361
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1015055564 ^ var12)) {
                                var10000 = 530462569 ^ var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1366389099
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (631974454 ^ var12)) {
                                    var10000 = 1160622823 ^ var12;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }

                label108:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                        case 53915228:
                            var12 ^= 1770159908;
                        case 450281196:
                            break label108;
                        case 1268911285:
                        default:
                            break label130;
                        case 1296706074:
                    }
                }
            } else {
                var12 ^= 1383118140;
            }

            byte var23 = (byte)(2075048831 ^ var12);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -579478533) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1120068689) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1376005400 ^ var12)) {
                        int var21 = 1453013614 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -579478533
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (624232427 ^ var12)) {
                            var21 = 1688773216 ^ var12;
                            throw new IOException("double");
                        }
                    }
                }
            }

            var12 = 293639506 ^ var12;
            return (var23 != 0);
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1324380697) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1586667963 ^ var12));

        int var20 = 38960695 ^ var12;
        throw new RuntimeException("double");
    }

    public static boolean isMovingRight() {
        int var12;
        label127: {
            label138: {
                label125: {
                    var12 = 939605347 ^ 93127335 ^ 1137509005;
                    var12 = 285758368 ^ var12;
                    Minecraft var0 = f2240;
                    GuiScreen var1 = var0.currentScreen;
                    if (var1 == null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 2051766091) {
                            break label138;
                        }

                        var12 ^= 2008118988;
                        Minecraft var2 = f2240;
                        GameSettings var3 = var2.gameSettings;
                        KeyBinding var4 = var3.keyBindRight;
                        int var5 = var4.getKeyCode();
                        byte var6 = (byte)((ClientBinding.isKeyDown(var5)) ? 1 : 0);
                        if (var6 != (418912293 ^ var12)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -943668952) {
                                break label127;
                            }

                            var12 ^= 1995476946;
                            byte var7 = (byte)(1846056950 ^ var12);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1883553723) {
                                break label138;
                            }

                            label111:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                                    case 87083110:
                                        var12 ^= 556134169;
                                    case 555137530:
                                        break label111;
                                    case 1718790937:
                                    default:
                                        break label138;
                                    case 2057300734:
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 157832544) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var11) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                                    case 1341831160:
                                        var12 ^= 926188188;
                                        break;
                                    case 2037106546:
                                        var12 ^= 1910942861;
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -161570023) {
                                var12 = 679087955 ^ var12;
                                return (var7 != 0);
                            }
                            break label127;
                        }

                        label122:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                                case 6338111:
                                    var12 ^= 2011935996;
                                    break label122;
                                case 254904443:
                                    break;
                                case 1262469273:
                                default:
                                    break label125;
                                case 1771767404:
                                    break label122;
                            }
                        }
                    } else {
                        label99:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                                case 2376502:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1248929408) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1964058632 ^ var12));

                                    int var21 = 5195847 ^ var12;
                                    throw new IllegalAccessException("double");
                                case 127805866:
                                    var12 ^= 5947952;
                                case 1262720108:
                                    break label99;
                                case 2021429936:
                            }
                        }
                    }

                    byte var22 = (byte)(1863560409 ^ var12);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 2023581387) {
                        var12 = 2040690665 ^ var12;
                        return (var22 != 0);
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 2023581387) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (2088187604 ^ var12));

                int var20 = 745620225 ^ var12;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 2037106546) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (938669819 ^ var12)) {
                    int var16 = 158926450 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 2051766091
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (391814717 ^ var12)) {
                        var16 = 668551686 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1341831160
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (179969483 ^ var12)) {
                            var16 = 364085697 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1883553723
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2005252653 ^ var12)) {
                                var16 = 783150408 ^ var12;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -943668952) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (822370754 ^ var12)) {
                int var10000 = 1465611367 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -161570023
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1378490310 ^ var12)) {
                    var10000 = 1383321492 ^ var12;
                    throw new IOException("double");
                }
            }
        }
    }

    public static boolean isAttacking() {
        int var14;
        label98: {
            var14 = 1009326771 ^ 854786865 ^ 1137509005;
            var14 = 1294681632 ^ var14;
            Minecraft var0 = f2240;
            GuiScreen var1 = var0.currentScreen;
            if (var1 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 31648120) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 472050025) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (997728438 ^ var14)) {
                            int var18 = 1914871324 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 31648120
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1130789937 ^ var14)) {
                                var18 = 251262650 ^ var14;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                var14 = 2031160878 ^ var14;
                Minecraft var2 = f2240;
                GameSettings var3 = var2.gameSettings;
                KeyBinding var4 = var3.keyBindAttack;
                int var5 = var4.getKeyCode();
                byte var6 = (byte)((ClientBinding.isKeyDown(var5)) ? 1 : 0);
                if (var6 != (2033013505 ^ var14)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -915761141) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -915761141) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1370876389 ^ var14));

                        int var10000 = 1198255723 ^ var14;
                        throw new RuntimeException("double");
                    }

                    var14 = 1003914988 ^ var14;
                    byte var7 = (byte)(1123800556 ^ var14);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 400469866) {
                        var14 = m2254(var14, 1635748032);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var14) != 80762627) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var11) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var14)) {
                                case -780199197:
                                    var14 = 2060255443 ^ var14;
                                    break;
                                case 472050025:
                                    var14 = 593936034 ^ var14;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 118955128) {
                            var14 = 1920492119 ^ var14;
                            return (var7 != 0);
                        }
                    }
                    break label98;
                }

                var14 = 602605521 ^ var14;
            } else {
                var14 = 1526335999 ^ var14;
            }

            byte var25 = (byte)(1522947280 ^ var14);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -701323646) {
                var14 = 677172488 ^ var14;
                return (var25 != 0);
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -701323646) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (815191920 ^ var14)) {
                int var20 = 2033387015 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 400469866
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1640419448 ^ var14)) {
                    var20 = 1161375437 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -780199197
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (2118666885 ^ var14)) {
                        var20 = 1547613044 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1798041917
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (2042405461 ^ var14)) {
                            var20 = 893176184 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 118955128
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (396741081 ^ var14)) {
                                var20 = 1480281586 ^ var14;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    public static boolean isUsingItem() {
        int var12;
        label109: {
            var12 = 1136096135 ^ 1155715909 ^ 1137509005;
            var12 = 1013657963 ^ var12;
            Minecraft var0 = f2240;
            GuiScreen var1 = var0.currentScreen;
            if (var1 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -946038493) {
                    break label109;
                }

                var12 ^= 1722123741;
                Minecraft var2 = f2240;
                GameSettings var3 = var2.gameSettings;
                KeyBinding var4 = var3.keyBindUseItem;
                int var5 = var4.getKeyCode();
                byte var6 = (byte)((ClientBinding.isKeyDown(var5)) ? 1 : 0);
                if (var6 != (508958457 ^ var12)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -223299640) {
                        var12 ^= 459691339;
                        byte var7 = (byte)(87049139 ^ var12);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 696393104) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                                    case 81607238:
                                        var12 ^= 196581447;
                                    case 236881391:
                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 203895981) {
                                                throw null;
                                            }

                                            throw new IllegalAccessException();
                                        } catch (IllegalAccessException var11) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                                                case -638597037:
                                                    var12 = m2254(var12, 599579622);
                                                    break;
                                                case 1950277544:
                                                    var12 = 1443297561 ^ var12;
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1006037150) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1006037150) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (780218898 ^ var12)
                                                );

                                                int var17 = 799776482 ^ var12;
                                                throw new RuntimeException("double");
                                            }

                                            var12 = m2254(var12, 2097712256);
                                            return (var7 != 0);
                                        }
                                    case 650743116:
                                    default:
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1950277544) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1714607652 ^ var12)) {
                                                int var10000 = 798227385 ^ var12;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 743273313
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1828067044 ^ var12)
                                                    )
                                                 {
                                                    var10000 = 1559587085 ^ var12;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    case 973459863:
                                }
                            }
                        }
                    }
                    break label109;
                }

                var12 ^= 1511662440;
            } else {
                label107:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                        case 173512166:
                            var12 ^= 1019193013;
                            break label107;
                        case 348949901:
                        default:
                            break label109;
                        case 1089492122:
                            break;
                        case 1579066880:
                            break label107;
                    }
                }
            }

            byte var22 = (byte)(1145845137 ^ var12);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 576826506) {
                var12 = 1640340477 ^ var12;
                return (var22 != 0);
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 696393104) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (71226866 ^ var12)) {
                int var18 = 644715154 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -946038493
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1319763755 ^ var12)) {
                    var18 = 645609690 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 576826506
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (877617497 ^ var12)) {
                        var18 = 667080017 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -223299640
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1262173539 ^ var12)) {
                            var18 = 734265044 ^ var12;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    public static boolean canFly(float par0) {
        int var50;
        var50 = 1895748614 ^ 1045370577 ^ 1137509005;
        label347:
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 1810236112) {
            label378: {
                label340: {
                    label339: {
                        label379: {
                            label337: {
                                label336: {
                                    var50 = 1787740164 ^ var50;
                                    Minecraft var1 = f2240;
                                    EntityPlayerSP var8 = var1.thePlayer;
                                    PlayerCapabilities var9 = var8.capabilities;
                                    byte var10 = (byte)((var9.allowFlying) ? 1 : 0);
                                    label335:
                                    if (var10 == (1743913054 ^ var50)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1066402547) {
                                            break label336;
                                        }

                                        var50 ^= 252367539;
                                        Minecraft var11 = f2240;
                                        EntityPlayerSP var12 = var11.thePlayer;
                                        PlayerCapabilities var13 = var12.capabilities;
                                        byte var14 = (byte)((var13.disableDamage) ? 1 : 0);
                                        if (var14 != (1761137389 ^ var50)) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var50)) {
                                                    case 191000659:
                                                        var50 ^= 446299186;
                                                        return (((byte)(1918971615 ^ var50)) != 0);
                                                    case 1082735943:
                                                    default:
                                                        break label337;
                                                    case 1471777914:
                                                        return (((byte)(1918971615 ^ var50)) != 0);
                                                    case 1517952352:
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1204197227) {
                                            break label379;
                                        }

                                        var50 = 944019164 ^ var50;
                                        Minecraft var16 = f2240;
                                        EntityPlayerSP var17 = var16.thePlayer;
                                        Potion var2 = Potion.jump;
                                        PotionEffect var18 = var17.getActivePotionEffect(var2);
                                        PotionEffect var5 = var18;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -2048777846) {
                                            break label339;
                                        }

                                        var50 ^= 36521727;
                                        PotionEffect var19 = var5;
                                        float var23;
                                        if (var19 == null) {
                                            var50 = 2029835870 ^ var50;
                                            var23 = 0.0F;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1399760001) {
                                                break label340;
                                            }

                                            var50 ^= 906294913;
                                        } else {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -1803020686) {
                                                break label339;
                                            }

                                            var50 = 1843019118 ^ var50;
                                            PotionEffect var20 = var5;
                                            int var21 = var20.getAmplifier();
                                            byte var40 = (byte)(1061896097 ^ var50);
                                            int var22 = var21 + var40;
                                            var23 = var22;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -94765823) {
                                                break label337;
                                            }

                                            label327:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var50)) {
                                                    case 178385933:
                                                        var50 ^= 1214652876;
                                                    case 234073863:
                                                        break label327;
                                                    case 1307709508:
                                                        break;
                                                    case 1949513242:
                                                    default:
                                                        break label340;
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var50) != 115809756) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var52) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var50)) {
                                                    case -1184304285:
                                                        var50 = m2254(var50, 416812567);
                                                        break;
                                                    case -158842965:
                                                        var50 = m2254(var50, 287577998);
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 2141750235) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 2141750235) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var50)
                                                            != (1766684580 ^ var50)
                                                    );

                                                    int var10000 = 1463917213 ^ var50;
                                                    throw new RuntimeException("double");
                                                }
                                            }

                                            label317:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var50)) {
                                                    case 149594139:
                                                        var50 ^= 1939616362;
                                                        break label317;
                                                    case 395532175:
                                                    default:
                                                        break label379;
                                                    case 548472121:
                                                        break;
                                                    case 1657151544:
                                                        break label317;
                                                }
                                            }
                                        }

                                        float var6 = var23;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -481750904) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -481750904) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != (567803931 ^ var50));

                                            int var68 = 2023350763 ^ var50;
                                            throw new IllegalAccessException("double");
                                        }

                                        var50 ^= 380072843;
                                        Minecraft var24 = f2240;
                                        EntityPlayerSP var25 = var24.thePlayer;
                                        float var26 = var25.fallDistance;
                                        float var7 = var26;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1450347728) {
                                            break label336;
                                        }

                                        label353: {
                                            var50 ^= 245366039;
                                            Minecraft var27 = f2240;
                                            EntityPlayerSP var28 = var27.thePlayer;
                                            double var29 = var28.motionY;
                                            double var3 = -0.67;
                                            double var80;
                                            int var31 = (var80 = var29 - var3) == 0.0 ? 0 : (var80 < 0.0 ? -1 : 1);
                                            if (var31 >= (72461453 ^ var50)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 579691624) {
                                                    break label378;
                                                }

                                                var50 ^= 286679713;
                                                byte var32 = (byte)((isAirBelow()) ? 1 : 0);
                                                if (var32 == (357027372 ^ var50)) {
                                                    var50 = m2254(var50, 584121765);
                                                    break label353;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -1438748320) {
                                                    break label335;
                                                }

                                                var50 = 1667178218 ^ var50;
                                            } else {
                                                var50 = m2254(var50, 1917418571);
                                            }

                                            float var33 = var7;
                                            Minecraft var41 = f2240;
                                            EntityPlayerSP var42 = var41.thePlayer;
                                            double var43 = var42.motionY;
                                            float var45 = (float)var43;
                                            float var34 = var33 - var45;
                                            var7 = var34;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -1329166797) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -1329166797) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != (729185960 ^ var50)
                                                );

                                                int var67 = 2094600958 ^ var50;
                                                throw new IOException("double");
                                            }

                                            var50 = 1099948879 ^ var50;
                                        }

                                        float var35 = var7;
                                        float var46 = par0;
                                        float var36 = var35 - var46;
                                        float var47 = var6;
                                        float var37 = var36 - var47;
                                        int var38 = MathHelper.ceiling_float_int(var37);
                                        if (var38 > (932656009 ^ var50)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -1128686519) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -1128686519) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != (2126304929 ^ var50)
                                                );

                                                int var66 = 269242466 ^ var50;
                                                throw new RuntimeException("double");
                                            }

                                            var50 = 2130570075 ^ var50;
                                            byte var81 = (byte)(1231739091 ^ var50);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1263978130) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1263978130) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (229958837 ^ var50)
                                                        )
                                                     {
                                                        int var64 = 801060142 ^ var50;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 797796155
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50)
                                                                == (1763560739 ^ var50)) {
                                                            var64 = 1087148574 ^ var50;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var50 = m2254(var50, 748385333);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var50) != 92560142) {
                                                    throw null;
                                                }

                                                throw new IOException();
                                            } catch (IOException var51) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var50)) {
                                                    case 797796155:
                                                        var50 = 91804410 ^ var50;
                                                        break;
                                                    case 2083756019:
                                                        var50 = 252644579 ^ var50;
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 72085739) {
                                                var50 = m2254(var50, 515910351);
                                                return (var81 != 0);
                                            }
                                            break label347;
                                        }

                                        label266:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var50)) {
                                                case 166122422:
                                                    break;
                                                case 196396110:
                                                    var50 ^= 357866264;
                                                    break label266;
                                                case 531022157:
                                                default:
                                                    break label378;
                                                case 1765030147:
                                                    break label266;
                                            }
                                        }

                                        byte var39 = (byte)(583248017 ^ var50);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 371016841) {
                                            var50 = 1552612419 ^ var50;
                                            return (var39 != 0);
                                        }
                                    } else {
                                        label306:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var50)) {
                                                case 157583172:
                                                    var50 ^= 361967233;
                                                    return (((byte)(1918971615 ^ var50)) != 0);
                                                case 728601378:
                                                    return (((byte)(1918971615 ^ var50)) != 0);
                                                case 806461001:
                                                    break;
                                                case 2145057331:
                                                default:
                                                    break label306;
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -1438748320) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (1873402124 ^ var50)) {
                                            int var78 = 162025805 ^ var50;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 371016841
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (1795228636 ^ var50)) {
                                                var78 = 402966987 ^ var50;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1450347728) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (1213490185 ^ var50)) {
                                        int var75 = 518053925 ^ var50;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -1828096261
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (278753495 ^ var50)) {
                                            var75 = 1489536809 ^ var50;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 1066402547
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (2086153663 ^ var50)) {
                                                var75 = 289740877 ^ var50;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -94765823) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != (815943518 ^ var50));

                            int var74 = 198054270 ^ var50;
                            throw new RuntimeException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1204197227) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (280065549 ^ var50)) {
                                int var72 = 1854488268 ^ var50;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -1184304285
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (1541529978 ^ var50)) {
                                    var72 = 368587362 ^ var50;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != -1803020686) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (1430217271 ^ var50)) {
                            int var70 = 1416713819 ^ var50;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == -2048777846
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (1120787266 ^ var50)) {
                                var70 = 1078474702 ^ var50;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1399760001) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != (742448566 ^ var50));

                int var69 = 2142827352 ^ var50;
                throw new RuntimeException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 579691624) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != (797443162 ^ var50));

            int var60 = 719180324 ^ var50;
            throw new IOException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) != 1810236112) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (467100472 ^ var50)) {
                int var61 = 578822742 ^ var50;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 2083756019
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (711624649 ^ var50)) {
                    var61 = 1770891467 ^ var50;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == 72085739
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var50) == (1596644938 ^ var50)) {
                        var61 = 1230354628 ^ var50;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    public static boolean canFly(int par0) {
        int var47;
        label276: {
            label287: {
                var47 = 1007979465 ^ 1751731853 ^ 1137509005;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1115275704) {
                    var47 ^= 499693316;
                    Minecraft var1 = f2240;
                    EntityPlayerSP var10 = var1.thePlayer;
                    PlayerCapabilities var11 = var10.capabilities;
                    byte var12 = (byte)((var11.allowFlying) ? 1 : 0);
                    if (var12 != (175665357 ^ var47)) {
                        var47 = m2254(var47, 967888003);
                        return (((byte)(868793422 ^ var47)) != 0);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1405322856) {
                        break label287;
                    }

                    var47 = 1521307889 ^ var47;
                    Minecraft var13 = f2240;
                    EntityPlayerSP var14 = var13.thePlayer;
                    PlayerCapabilities var15 = var14.capabilities;
                    byte var16 = (byte)((var15.disableDamage) ? 1 : 0);
                    if (var16 != (1356144700 ^ var47)) {
                        var47 = 1662884978 ^ var47;
                        return (((byte)(868793422 ^ var47)) != 0);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -2035744286) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -904222325) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1786019118 ^ var47)) {
                                int var75 = 2057822575 ^ var47;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -2035744286
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2114761338 ^ var47)) {
                                    var75 = 432919421 ^ var47;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    var47 = 1673891017 ^ var47;
                    Minecraft var18 = f2240;
                    EntityPlayerSP var19 = var18.thePlayer;
                    double var20 = var19.posY;
                    int var22 = MathHelper.floor_double(var20);
                    int var6 = var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1736087639) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1736087639) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (700831583 ^ var47));

                        int var74 = 1573983141 ^ var47;
                        throw new IOException("double");
                    }

                    var47 = 2078121501 ^ var47;
                    byte var23 = (byte)(1221407464 ^ var47);
                    int var7 = var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1181325122) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1181325122) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1073266092 ^ var47));

                        int var73 = 1350903697 ^ var47;
                        throw new IOException("double");
                    }

                    var47 = 172374471 ^ var47;

                    while (true) {
                        int var24 = var7;
                        int var2 = par0;
                        if (var24 > var2) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                    case 15542048:
                                        var47 ^= 1803597468;
                                        return (((byte)(688635314 ^ var47)) != 0);
                                    case 773795704:
                                    default:
                                        break label287;
                                    case 1502548308:
                                        return (((byte)(688635314 ^ var47)) != 0);
                                    case 2103167015:
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 341334394) {
                            break;
                        }

                        var47 ^= 1677258369;
                        int var25 = var6;
                        int var36 = var7;
                        int var26 = var25 - var36;
                        int var8 = var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 194981233) {
                            break label287;
                        }

                        var47 ^= 1908885352;
                        int var27 = var8;
                        if (var27 < (1354015430 ^ var47)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -2052778446) {
                                break label276;
                            }

                            var47 ^= 1046709986;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1991844131) {
                                var47 = 1918617887 ^ var47;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var47) != 122754862) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var48) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                        case -2135054504:
                                            var47 = 1623710589 ^ var47;
                                            break;
                                        case -462984744:
                                            var47 = m2254(var47, 1818002093);
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -2038203213) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -2038203213) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (666710779 ^ var47)) {
                                                int var61 = 73581075 ^ var47;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 774461402
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (872759178 ^ var47)) {
                                                    var61 = 659386781 ^ var47;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1214115225
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                            == (806759427 ^ var47)) {
                                                        var61 = 1809160431 ^ var47;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    var47 = m2254(var47, 1507578405);
                                    return (((byte)(688635314 ^ var47)) != 0);
                                }
                            }
                            break;
                        }

                        label270:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                case 25685267:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1639587215) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (989745264 ^ var47));

                                    int var60 = 1060129830 ^ var47;
                                    throw new IllegalAccessException("double");
                                case 207465451:
                                    var47 ^= 969845114;
                                    break label270;
                                case 1675144095:
                                    break;
                                case 1932541029:
                                    break label270;
                            }
                        }

                        Minecraft var28 = f2240;
                        WorldClient var29 = var28.theWorld;
                        Minecraft var3 = f2240;
                        EntityPlayerSP var38 = var3.thePlayer;
                        double var39 = var38.posX;
                        int var4 = var8;
                        double var41 = var4;
                        Minecraft var5 = f2240;
                        EntityPlayerSP var43 = var5.thePlayer;
                        double var44 = var43.posZ;
                        BlockPos var37 = new BlockPos(var39, var41, var44);
                        IBlockState var30 = var29.getBlockState(var37);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1271946723) {
                            break;
                        }

                        var47 ^= 1569028233;
                        Block var31 = var30.getBlock();
                        Block var9 = var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1476683351) {
                            break label276;
                        }

                        var47 ^= 1382300875;
                        Block var32 = var9;
                        byte var33 = (byte)((var32 instanceof BlockAir) ? 1 : 0);
                        if (var33 == (1721454590 ^ var47)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 886734835) {
                                var47 = 593388805 ^ var47;
                                return (((byte)(1170549499 ^ var47)) != 0);
                            }
                            break;
                        }

                        var47 ^= 189030759;
                        var7 += 1843343000 ^ var47;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1861842123) {
                            break label287;
                        }

                        var47 = m2254(var47, 345799592);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var47) != 183635021) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var49) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                case -904222325:
                                    var47 = 1362793318 ^ var47;
                                    break;
                                case 2125259091:
                                    var47 = 1202477693 ^ var47;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1137586873) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1137586873) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (128070900 ^ var47)) {
                                        int var10000 = 231375977 ^ var47;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -2135054504
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1836848734 ^ var47)) {
                                            var10000 = 1596306893 ^ var47;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }

                            var47 = 1794297208 ^ var47;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1115275704) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1742638781 ^ var47)) {
                        int var66 = 519658184 ^ var47;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 886734835
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1118287616 ^ var47)) {
                            var66 = 389358721 ^ var47;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 2125259091
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1981405163 ^ var47)) {
                                var66 = 1884744304 ^ var47;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 341334394
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2087571757 ^ var47)) {
                                    var66 = 278418930 ^ var47;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1271946723
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1596452015 ^ var47)) {
                                        var66 = 1142297108 ^ var47;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1991844131
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1870875898 ^ var47)) {
                                            var66 = 1305841777 ^ var47;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -462984744
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1319564122 ^ var47)) {
                                                var66 = 1520455832 ^ var47;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1861842123) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (318080544 ^ var47)) {
                    int var77 = 428575520 ^ var47;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 194981233
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (700950068 ^ var47)) {
                        var77 = 376912957 ^ var47;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1405322856
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1467475586 ^ var47)) {
                            var77 = 827504786 ^ var47;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -2052778446) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1620993978 ^ var47)) {
                int var64 = 1623179350 ^ var47;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1476683351
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1029453479 ^ var47)) {
                    var64 = 76386944 ^ var47;
                    throw new IOException("double");
                }
            }
        }
    }

    public static boolean isInWater() {
        int var16 = 517231652 ^ 2069396654 ^ 1137509005;
        var16 = 1250532557 ^ var16;
        Minecraft var0 = f2240;
        EntityPlayerSP var7 = var0.thePlayer;
        if (var7 != null) {
            var16 = 509517256 ^ var16;
            Minecraft var8 = f2240;
            EntityPlayerSP var9 = var8.thePlayer;
            AxisAlignedBB var10 = var9.getEntityBoundingBox();
            double var1 = -1.0E-6;
            double var3 = 0.0;
            double var5 = -1.0E-6;
            AxisAlignedBB var11 = var10.expand(var1, var3, var5);
            return checkInWater(var11);
        }

        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1715844691) {
            var16 = 625176910 ^ var16;
            return (((byte)(1233897348 ^ var16)) != 0);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1715844691) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (52835438 ^ var16)) {
                int var10000 = 964498958 ^ var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1800316909
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (2003943279 ^ var16)) {
                    var10000 = 1726438956 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1281244194
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1545019634 ^ var16)) {
                        var10000 = 1676679678 ^ var16;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static boolean checkInWater(AxisAlignedBB par0) {
        int var80;
        label479: {
            label426: {
                label425: {
                    label424: {
                        label449: {
                            var80 = 1218735851 ^ 352480299 ^ 1137509005;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -212336024) {
                                var80 = 188458030 ^ var80;
                                Minecraft var1 = f2240;
                                EntityPlayerSP var18 = var1.thePlayer;
                                if (var18 == null) {
                                    var80 = 900475220 ^ var80;
                                    return (((byte)(553422135 ^ var80)) != 0);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1434115304) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1434115304) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != (1442010552 ^ var80));

                                    int var118 = 865427546 ^ var80;
                                    throw new IllegalAccessException("double");
                                }

                                var80 = 893791845 ^ var80;
                                Minecraft var19 = f2240;
                                WorldClient var20 = var19.theWorld;
                                if (var20 == null) {
                                    var80 = 15337265 ^ var80;
                                    return (((byte)(553422135 ^ var80)) != 0);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != 11817009) {
                                    break label449;
                                }

                                var80 = 936234052 ^ var80;
                                AxisAlignedBB var21 = par0;
                                if (var21 == null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -1092996592) {
                                        var80 = 925354869 ^ var80;
                                        return (((byte)(553422135 ^ var80)) != 0);
                                    }
                                    break label424;
                                }

                                label420:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var80)) {
                                        case 238604228:
                                            var80 ^= 2041324937;
                                        case 561692241:
                                            break label420;
                                        case 1586681976:
                                        default:
                                            break label424;
                                        case 2137804129:
                                    }
                                }

                                AxisAlignedBB var22 = par0;
                                double var23 = var22.minX;
                                int var25 = MathHelper.floor_double(var23);
                                int var8 = var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != 1941642843) {
                                    break label425;
                                }

                                var80 = 1113093585 ^ var80;
                                AxisAlignedBB var26 = par0;
                                double var27 = var26.maxX;
                                double var3 = 1.0;
                                double var29 = var27 + var3;
                                int var31 = MathHelper.floor_double(var29);
                                int var9 = var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == 1635299537) {
                                    var80 = 1285037681 ^ var80;
                                    AxisAlignedBB var32 = par0;
                                    double var33 = var32.minY;
                                    int var35 = MathHelper.floor_double(var33);
                                    int var10 = var35;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != 95961947) {
                                        break label449;
                                    }

                                    var80 = 508547421 ^ var80;
                                    AxisAlignedBB var36 = par0;
                                    double var37 = var36.maxY;
                                    double var70 = 1.0;
                                    double var39 = var37 + var70;
                                    int var41 = MathHelper.floor_double(var39);
                                    int var11 = var41;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -137967181) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -137967181) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != (664650676 ^ var80));

                                        int var104 = 1864131867 ^ var80;
                                        throw new IOException("double");
                                    }

                                    var80 = 647990117 ^ var80;
                                    AxisAlignedBB var42 = par0;
                                    double var43 = var42.minZ;
                                    int var45 = MathHelper.floor_double(var43);
                                    int var12 = var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1019571558) {
                                        break label449;
                                    }

                                    var80 ^= 728638726;
                                    AxisAlignedBB var46 = par0;
                                    double var47 = var46.maxZ;
                                    double var72 = 1.0;
                                    double var49 = var47 + var72;
                                    int var51 = MathHelper.floor_double(var49);
                                    int var13 = var51;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1739867477) {
                                        break label449;
                                    }

                                    var80 ^= 1196277453;
                                    int var52 = var8;
                                    int var14 = var52;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1574548287) {
                                        break label449;
                                    }

                                    var80 = 45153052 ^ var80;

                                    label413:
                                    while (true) {
                                        int var53 = var14;
                                        int var2 = var9;
                                        if (var53 >= var2) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var80)) {
                                                    case 112355934:
                                                        break;
                                                    case 175707947:
                                                        var80 ^= 1835935619;
                                                        return (((byte)(1536824583 ^ var80)) != 0);
                                                    case 733873021:
                                                        return (((byte)(1536824583 ^ var80)) != 0);
                                                    case 1824525507:
                                                    default:
                                                        break label425;
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1214147551) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -590305222) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (334258917 ^ var80)) {
                                                    int var102 = 1108433204 ^ var80;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -1214147551
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80)
                                                            == (1082633536 ^ var80)) {
                                                        var102 = 199062832 ^ var80;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var80 ^= 660543841;
                                        int var55 = var10;
                                        int var15 = var55;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1923522776) {
                                            break label425;
                                        }

                                        var80 = 1682797045 ^ var80;

                                        while (true) {
                                            int var56 = var15;
                                            int var67 = var11;
                                            if (var56 >= var67) {
                                                var80 = m2254(var80, 949480839);
                                                var14 += 1299298198 ^ var80;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != 1804451002) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != 622735450) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80)
                                                            == (463296501 ^ var80)) {
                                                            int var100 = 244906400 ^ var80;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == 1804451002
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80)
                                                                    == (1875215919 ^ var80)) {
                                                                var100 = 1114959907 ^ var80;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                var80 = 1437766556 ^ var80;

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var80) != 268045590) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var76) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var80)) {
                                                        case -1689781640:
                                                            var80 = m2254(var80, 1091130173);
                                                            break;
                                                        case -971431848:
                                                            var80 = 1252165753 ^ var80;
                                                            break;
                                                        default:
                                                            throw new IOException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1827839086) {
                                                        break label479;
                                                    }

                                                    var80 = 1687527158 ^ var80;
                                                    break;
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1355624317) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1355624317) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != (684420776 ^ var80)
                                                );

                                                int var97 = 1173582242 ^ var80;
                                                throw new RuntimeException("double");
                                            }

                                            var80 = 117938981 ^ var80;
                                            int var57 = var12;
                                            int var16 = var57;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1760687701) {
                                                break label449;
                                            }

                                            var80 ^= 67502430;

                                            label409:
                                            while (true) {
                                                int var58 = var16;
                                                int var68 = var13;
                                                if (var58 >= var68) {
                                                    var80 = m2254(var80, 254350189);
                                                    var15 += 2043597575 ^ var80;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -831088589) {
                                                        break label413;
                                                    }

                                                    var80 = m2254(var80, 821872756);

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var80) != 231824414) {
                                                            throw null;
                                                        }

                                                        throw new IOException();
                                                    } catch (IOException var77) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var80)) {
                                                            case -1436939448:
                                                                var80 = 2040016217 ^ var80;
                                                                break;
                                                            case 1234230162:
                                                                var80 = 635533122 ^ var80;
                                                                break;
                                                            default:
                                                                throw new IOException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != 1721459075) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var80)
                                                                        != 1721459075
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var80)
                                                                    != (1511989142 ^ var80)
                                                            );

                                                            int var92 = 610304774 ^ var80;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var80 = 422917664 ^ var80;
                                                        break;
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1220672677) {
                                                    break label449;
                                                }

                                                var80 = 158200022 ^ var80;
                                                Minecraft var59 = f2240;
                                                WorldClient var60 = var59.theWorld;
                                                int var5 = var14;
                                                int var6 = var15;
                                                int var7 = var16;
                                                BlockPos var69 = new BlockPos(var5, var6, var7);
                                                IBlockState var61 = var60.getBlockState(var69);
                                                Block var62 = var61.getBlock();
                                                Block var17 = var62;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -61766165) {
                                                    break label425;
                                                }

                                                var80 ^= 1160310666;
                                                Block var63 = var17;
                                                byte var64 = (byte)((var63 instanceof BlockLiquid) ? 1 : 0);
                                                if (var64 != (983752503 ^ var80)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -719914567) {
                                                        var80 = 2043810592 ^ var80;
                                                        return (((byte)(1131465750 ^ var80)) != 0);
                                                    }
                                                    break label426;
                                                }

                                                var80 = m2254(var80, 907939737);
                                                var16 += 213700783 ^ var80;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != 1709606256) {
                                                    break label424;
                                                }

                                                label323:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var80)) {
                                                        case 28519874:
                                                        default:
                                                            break label426;
                                                        case 38860336:
                                                            break;
                                                        case 145610989:
                                                            var80 ^= 1740253556;
                                                        case 1438746389:
                                                            break label323;
                                                    }
                                                }

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var80) != 257814288) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var78) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var80)) {
                                                        case 622735450:
                                                            var80 = m2254(var80, 1717096472);
                                                            break;
                                                        case 1480052435:
                                                            var80 = 1241378761 ^ var80;
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != 400076953) {
                                                        break label479;
                                                    }

                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var80)) {
                                                            case 63330367:
                                                                var80 ^= 1411176056;
                                                                continue label409;
                                                            case 661128271:
                                                            default:
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var80)
                                                                            != 132409785
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var80)
                                                                        != (494074198 ^ var80)
                                                                );

                                                                int var10000 = 2032171651 ^ var80;
                                                                throw new IOException("double");
                                                            case 914303837:
                                                                break;
                                                            case 995013706:
                                                                continue label409;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != 1635299537) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1069516385 ^ var80)) {
                                    int var93 = 545121798 ^ var80;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -212336024
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1057545225 ^ var80)) {
                                        var93 = 771608512 ^ var80;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -831088589
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (697799810 ^ var80)) {
                                            var93 = 1220633692 ^ var80;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == 461791418
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1008178654 ^ var80)) {
                                                var93 = 923849934 ^ var80;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1574548287) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1433641216 ^ var80)) {
                                int var110 = 819762927 ^ var80;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -1739867477
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (19763219 ^ var80)) {
                                    var110 = 1388702243 ^ var80;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -1019571558
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1784559055 ^ var80)) {
                                        var110 = 1228130739 ^ var80;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == 11817009
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1383473287 ^ var80)) {
                                            var110 = 1210039014 ^ var80;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == 95961947
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1892741202 ^ var80)) {
                                                var110 = 1520994869 ^ var80;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == 1234230162
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1737325356 ^ var80)
                                                    )
                                                 {
                                                    var110 = 17370736 ^ var80;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -1220672677
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80)
                                                            == (1793092668 ^ var80)) {
                                                        var110 = 722609273 ^ var80;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -1760687701
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80)
                                                                == (137580685 ^ var80)) {
                                                            var110 = 479278811 ^ var80;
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

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1092996592) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1146020809 ^ var80)) {
                            int var108 = 1164127261 ^ var80;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == 1709606256
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (173990894 ^ var80)) {
                                var108 = 568744754 ^ var80;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1923522776) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1037326532 ^ var80)) {
                        int var105 = 114094385 ^ var80;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == 1941642843
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1003118028 ^ var80)) {
                            var105 = 845436592 ^ var80;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -61766165
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1517841223 ^ var80)) {
                                var105 = 38948426 ^ var80;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -971431848) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1999574115 ^ var80)) {
                    int var90 = 1952950577 ^ var80;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == -719914567
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (1764268295 ^ var80)) {
                        var90 = 1474621754 ^ var80;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) != -1827839086) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (427660047 ^ var80)) {
                int var98 = 1190064181 ^ var80;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == 400076953
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var80) == (968316913 ^ var80)) {
                    var98 = 260298266 ^ var80;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    public static boolean canMove(double par0, double par1) {
        int var13 = 959887784 ^ 1903185136 ^ 1137509005;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1549778600) {
            var13 = 872555526 ^ var13;
            double var4 = par0;
            double var6 = par1;
            double var8 = -1.0;
            return canMove(var4, var6, var8);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -61956455) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (222844019 ^ var13)) {
                int var10000 = 247807886 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1549778600
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1692752371 ^ var13)) {
                    var10000 = 131606681 ^ var13;
                    throw new IOException();
                }
            }
        }
    }

    public static boolean canMove(double par0, double par1, double par2) {
        int var26 = 182326265 ^ 1635550395 ^ 1137509005;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == 1132244601) {
            var26 = 870820365 ^ var26;
            Minecraft var6 = f2240;
            EntityPlayerSP var15 = var6.thePlayer;
            AxisAlignedBB var16 = var15.getEntityBoundingBox();
            double var7 = par0;
            double var10 = par2;
            double var12 = par2;
            AxisAlignedBB var17 = var16.offset(var7, var10, var12);
            AxisAlignedBB var14 = var17;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -599654896) {
                var26 = 1250537344 ^ var26;
                Minecraft var18 = f2240;
                WorldClient var19 = var18.theWorld;
                Minecraft var22 = f2240;
                EntityPlayerSP var23 = var22.thePlayer;
                AxisAlignedBB var9 = var14;
                List var20 = var19.getCollidingBoundingBoxes(var23, var9);
                return var20.isEmpty();
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != -599654896) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (584869173 ^ var26)) {
                    int var29 = 506703923 ^ var26;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == -2012446190
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) == (1006065414 ^ var26)) {
                        var29 = 574700383 ^ var26;
                        throw new IllegalAccessException();
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != 1132244601) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var26) != (1307441995 ^ var26));

            int var10000 = 510206071 ^ var26;
            throw new IOException("double");
        }
    }

    public static boolean isAirBelow() {
        int var20 = 1200913133 ^ 786266764 ^ 1137509005;
        var20 = 649427931 ^ var20;
        Minecraft var0 = f2240;
        EntityPlayerSP var9 = var0.thePlayer;
        AxisAlignedBB var10 = var9.getEntityBoundingBox();
        double var1 = 0.0;
        double var4 = -1.0;
        double var6 = 0.0;
        AxisAlignedBB var11 = var10.offset(var1, var4, var6);
        AxisAlignedBB var8 = var11;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1636551096) {
            var20 = 1300002492 ^ var20;
            Minecraft var12 = f2240;
            WorldClient var13 = var12.theWorld;
            Minecraft var16 = f2240;
            EntityPlayerSP var17 = var16.thePlayer;
            AxisAlignedBB var3 = var8;
            List var14 = var13.getCollidingBoundingBoxes(var17, var3);
            return var14.isEmpty();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1636551096) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1562832601 ^ var20)) {
                int var10000 = 752484185 ^ var20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 174619738
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (373284744 ^ var20)) {
                    var10000 = 219878075 ^ var20;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public static boolean isAirAbove() {
        int var20 = 1353468055 ^ 1934852091 ^ 1137509005;
        var20 = 1786059393 ^ var20;
        Minecraft var0 = f2240;
        EntityPlayerSP var9 = var0.thePlayer;
        AxisAlignedBB var10 = var9.getEntityBoundingBox();
        double var1 = 0.0;
        double var4 = 1.0;
        double var6 = 0.0;
        AxisAlignedBB var11 = var10.offset(var1, var4, var6);
        AxisAlignedBB var8 = var11;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1379498752) {
            var20 = 1242952335 ^ var20;
            Minecraft var12 = f2240;
            WorldClient var13 = var12.theWorld;
            Minecraft var16 = f2240;
            EntityPlayerSP var17 = var16.thePlayer;
            AxisAlignedBB var3 = var8;
            List var14 = var13.getCollidingBoundingBoxes(var17, var3);
            return var14.isEmpty();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 43446138) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1454084888 ^ var20)) {
                int var10000 = 704900314 ^ var20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1379498752
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (320505988 ^ var20)) {
                    var10000 = 210967919 ^ var20;
                    throw new RuntimeException();
                }
            }
        }
    }

    public static boolean canReach(BlockPos par0, double par1) {
        int var27 = 2060537373 ^ 263633488 ^ 1137509005;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1252542975) {
            var27 = 51892089 ^ var27;
            BlockPos var3 = par0;
            Minecraft var4 = f2240;
            EntityPlayerSP var10 = var4.thePlayer;
            double var11 = var10.posX;
            Minecraft var5 = f2240;
            EntityPlayerSP var13 = var5.thePlayer;
            double var14 = var13.posY;
            Minecraft var6 = f2240;
            EntityPlayerSP var18 = var6.thePlayer;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1377186359) {
                var27 ^= 1276895352;
                float var19 = var18.getEyeHeight();
                double var20 = var19;
                double var16 = var14 + var20;
                Minecraft var22 = f2240;
                EntityPlayerSP var23 = var22.thePlayer;
                double var24 = var23.posZ;
                double var7 = par1;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -852046325) {
                    var27 = 83768875 ^ var27;
                    return isBlockWithinReach(var3, var11, var16, var24, var7);
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -356024493) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1784903368 ^ var27)) {
                    int var30 = 1897320384 ^ var27;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1377186359
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1223851181 ^ var27)) {
                        var30 = 1664756873 ^ var27;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -852046325
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1884548257 ^ var27)) {
                            var30 = 1472656893 ^ var27;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1252542975) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (42808514 ^ var27));

            int var10000 = 686370105 ^ var27;
            throw new IllegalAccessException("double");
        }
    }

    public static boolean isBlockWithinReach(BlockPos par0, double par1, double par2, double par3, double par4) {
        int var29;
        label99: {
            label98: {
                var29 = 216369948 ^ 549858989 ^ 1137509005;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 2138388963) {
                    var29 ^= 1228269156;
                    BlockPos var9 = par0;
                    double var10 = par1;
                    double var14 = par3;
                    double var18 = par3;
                    double var20 = var9.distanceSqToCenter(var10, var14, var18);
                    double var12 = par4;
                    double var16 = 2.0;
                    double var24 = Math.pow(var12, var16);
                    double var38;
                    int var22 = (var38 = var20 - var24) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
                    if (var22 >= (651903320 ^ var29)) {
                        var29 = m2254(var29, 395945141);
                        byte var39 = (byte)(826467821 ^ var29);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1978192023) {
                            var29 = 1447338679 ^ var29;
                            return (var39 != 0);
                        }
                        break label98;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 920259265) {
                        var29 = 1827919046 ^ var29;
                        byte var23 = (byte)(1244173727 ^ var29);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1363455218) {
                            break label99;
                        }

                        var29 = m2254(var29, 40907362);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var29) != 204180768) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var28) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var29)) {
                                case -1832130846:
                                    var29 = m2254(var29, 87300429);
                                    break;
                                case 1120223202:
                                    var29 = 523616877 ^ var29;
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1150604150) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                                    case 57600888:
                                        break;
                                    case 60177468:
                                        return (var23 != 0);
                                    case 157524901:
                                        var29 = 812327627 ^ var29;
                                        return (var23 != 0);
                                    case 2050468654:
                                    default:
                                        break label99;
                                }
                            }
                        }
                        break label98;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 920259265) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (263521918 ^ var29)) {
                        int var10000 = 683336434 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1120223202
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (418137796 ^ var29)) {
                            var10000 = 1747326651 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 2138388963
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (204671714 ^ var29)) {
                                var10000 = 262779580 ^ var29;
                                throw new IOException();
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1150604150) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (632075545 ^ var29)) {
                    int var36 = 724953058 ^ var29;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1978192023
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (434544353 ^ var29)) {
                        var36 = 368531716 ^ var29;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1363455218) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1267135899 ^ var29));

        int var35 = 511935006 ^ var29;
        throw new IOException("double");
    }

    public static void attackEntity(Entity par0) {
        int var243;
        label1183: {
            label1182: {
                label1181: {
                    label1268: {
                        label1179: {
                            label1178: {
                                label1177: {
                                    label1176: {
                                        label1175: {
                                            label1174: {
                                                label1269: {
                                                    label1172: {
                                                        label1274: {
                                                            label1169: {
                                                                label1168: {
                                                                    label1167: {
                                                                        label1166: {
                                                                            label1165: {
                                                                                label1164: {
                                                                                    label1163: {
                                                                                        label1162: {
                                                                                            label1161: {
                                                                                                label1160: {
                                                                                                    label1159: {
                                                                                                        label1211: {
                                                                                                            var243 = 752950681
                                                                                                                ^ 891829195
                                                                                                                ^ 1137509005;
                                                                                                            label1068:
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var243
                                                                                                                )
                                                                                                                == -803133702
                                                                                                                )
                                                                                                             {
                                                                                                                var243 = 468782342
                                                                                                                    ^ var243;
                                                                                                                Entity var1 = par0;
                                                                                                                byte var21 = (byte)((var1.canAttackWithItem()) ? 1 : 0);
                                                                                                                if (var21
                                                                                                                    == (
                                                                                                                        1106586073
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    var243 = 678025415
                                                                                                                        ^ var243;
                                                                                                                    return;
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != 262753994
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1211;
                                                                                                                }

                                                                                                                var243 ^= 2068564055;
                                                                                                                Entity var22 = par0;
                                                                                                                Minecraft var2 = f2240;
                                                                                                                EntityPlayerSP var148 = var2.thePlayer;
                                                                                                                byte var23 = (byte)((var22.hitByEntity(
                                                                                                                    var148
                                                                                                                )) ? 1 : 0);


                                                                                                                if (var23
                                                                                                                    != (
                                                                                                                        985588110
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        == -705229711
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var243 = 1394741392
                                                                                                                            ^ var243;
                                                                                                                        return;
                                                                                                                    }
                                                                                                                    break label1211;
                                                                                                                }

                                                                                                                label1155:
                                                                                                                while (true) {
                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                        var243
                                                                                                                    )) {
                                                                                                                        case 30535613:
                                                                                                                            var243 ^= 1500044282;
                                                                                                                        case 500413364:
                                                                                                                            break label1155;
                                                                                                                        case 1299566385:
                                                                                                                        default:
                                                                                                                            break label1159;
                                                                                                                        case 1788594822:
                                                                                                                    }
                                                                                                                }

                                                                                                                Minecraft var24 = f2240;
                                                                                                                EntityPlayerSP var25 = var24.thePlayer;
                                                                                                                IAttribute var149 = SharedMonsterAttributes.attackDamage;
                                                                                                                IAttributeInstance var26 = var25.getEntityAttribute(
                                                                                                                    var149
                                                                                                                );
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != 514970531
                                                                                                                    )
                                                                                                                 {
                                                                                                                    do {
                                                                                                                        while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != 514970531
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                    } while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != (
                                                                                                                                574224471
                                                                                                                                    ^ var243
                                                                                                                            )
                                                                                                                    );

                                                                                                                    int var356 = 1143272
                                                                                                                        ^ var243;
                                                                                                                    throw new IllegalAccessException(
                                                                                                                        "double"
                                                                                                                    );
                                                                                                                }

                                                                                                                var243 = 1567149533
                                                                                                                    ^ var243;
                                                                                                                double var27 = var26.getAttributeValue();
                                                                                                                float var29 = (float)var27;
                                                                                                                float var8 = var29;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != -168313527
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1160;
                                                                                                                }

                                                                                                                var243 = 467048084
                                                                                                                    ^ var243;
                                                                                                                Minecraft var30 = f2240;
                                                                                                                EntityPlayerSP var31 = var30.thePlayer;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != 725813737
                                                                                                                    )
                                                                                                                 {
                                                                                                                    do {
                                                                                                                        while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != 725813737
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                    } while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != (
                                                                                                                                1474633291
                                                                                                                                    ^ var243
                                                                                                                            )
                                                                                                                    );

                                                                                                                    int var351 = 1763654866
                                                                                                                        ^ var243;
                                                                                                                    throw new IOException(
                                                                                                                        "double"
                                                                                                                    );
                                                                                                                }

                                                                                                                var243 = 1913031315
                                                                                                                    ^ var243;
                                                                                                                ItemStack var32 = var31.getHeldItem();
                                                                                                                Entity var150 = par0;
                                                                                                                byte var151 = (byte)((var150 instanceof EntityLivingBase) ? 1 : 0);
                                                                                                                EnumCreatureAttribute var206;
                                                                                                                if (var151
                                                                                                                    != (
                                                                                                                        1466887086
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -1149805198
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1166;
                                                                                                                    }

                                                                                                                    var243 = 627282158
                                                                                                                        ^ var243;
                                                                                                                    Entity var204 = par0;
                                                                                                                    EntityLivingBase var205 = (EntityLivingBase)var204;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -1871980029
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1268;
                                                                                                                    }

                                                                                                                    var243 = 1417407012
                                                                                                                        ^ var243;
                                                                                                                    var206 = var205.getCreatureAttribute();
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 867470113
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1172;
                                                                                                                    }

                                                                                                                    var243 = 2131922315
                                                                                                                        ^ var243;

                                                                                                                    try {
                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != 221356395
                                                                                                                            )
                                                                                                                         {
                                                                                                                            throw null;
                                                                                                                        }

                                                                                                                        throw new IOException();
                                                                                                                    } catch (IOException var242) {
                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                            var243
                                                                                                                        )) {
                                                                                                                            case -1173033727:
                                                                                                                                var243 = 2043914426
                                                                                                                                    ^ var243;
                                                                                                                                break;
                                                                                                                            case -887036038:
                                                                                                                                var243 = 401943029
                                                                                                                                    ^ var243;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                throw new IOException(
                                                                                                                                    "Error in hash"
                                                                                                                                );
                                                                                                                        }
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 1955178706
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1182;
                                                                                                                    }

                                                                                                                    var243 = 30578219
                                                                                                                        ^ var243;
                                                                                                                } else {
                                                                                                                    var243 = m2254(
                                                                                                                        var243,
                                                                                                                        86098600
                                                                                                                    );
                                                                                                                    var206 = EnumCreatureAttribute.UNDEFINED;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -1837545422
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1161;
                                                                                                                    }

                                                                                                                    var243 = 487361079
                                                                                                                        ^ var243;
                                                                                                                }

                                                                                                                float var33 = EnchantmentHelper.getModifierForCreature(
                                                                                                                    var32,
                                                                                                                    var206
                                                                                                                );
                                                                                                                float var9 = var33;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != 2048727434
                                                                                                                    )
                                                                                                                 {
                                                                                                                    do {
                                                                                                                        while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != 2048727434
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                    } while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != (
                                                                                                                                536941219
                                                                                                                                    ^ var243
                                                                                                                            )
                                                                                                                    );

                                                                                                                    int var341 = 459954274
                                                                                                                        ^ var243;
                                                                                                                    throw new RuntimeException(
                                                                                                                        "double"
                                                                                                                    );
                                                                                                                }

                                                                                                                var243 = 2025488743
                                                                                                                    ^ var243;
                                                                                                                Minecraft var34 = f2240;
                                                                                                                EntityPlayerSP var35 = var34.thePlayer;
                                                                                                                int var36 = EnchantmentHelper.getKnockbackModifier(
                                                                                                                    var35
                                                                                                                );
                                                                                                                int var10 = var36;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != -1077341519
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1161;
                                                                                                                }

                                                                                                                var243 = 1383748374
                                                                                                                    ^ var243;
                                                                                                                Minecraft var37 = f2240;
                                                                                                                EntityPlayerSP var38 = var37.thePlayer;
                                                                                                                byte var39 = (byte)((var38.isSprinting()) ? 1 : 0);
                                                                                                                if (var39
                                                                                                                    != (
                                                                                                                        1703113024
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 740002307
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var243
                                                                                                                                    )
                                                                                                                                    != 740002307
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    530027314
                                                                                                                                        ^ var243
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var10000 = 411485262
                                                                                                                            ^ var243;
                                                                                                                        throw new RuntimeException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }

                                                                                                                    var243 = 1584110474
                                                                                                                        ^ var243;
                                                                                                                    var10 += 1005120203
                                                                                                                        ^ var243;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -548972975
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1166;
                                                                                                                    }

                                                                                                                    var243 = 69527087
                                                                                                                        ^ var243;
                                                                                                                } else {
                                                                                                                    var243 = 1515158949
                                                                                                                        ^ var243;
                                                                                                                }

                                                                                                                float var40 = var8;
                                                                                                                float var152 = 0.0F;
                                                                                                                float var362;
                                                                                                                int var41 = (
                                                                                                                            var362 = var40
                                                                                                                                - var152
                                                                                                                        )
                                                                                                                        == 0.0F
                                                                                                                    ? 0
                                                                                                                    : (
                                                                                                                        var362
                                                                                                                                < 0.0F
                                                                                                                            ? -1
                                                                                                                            : 1
                                                                                                                    );
                                                                                                                if (var41
                                                                                                                    <= (
                                                                                                                        1070337253
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -27236567
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1176;
                                                                                                                    }

                                                                                                                    var243 = 697675878
                                                                                                                        ^ var243;
                                                                                                                    float var42 = var9;
                                                                                                                    float var153 = 0.0F;
                                                                                                                    float var363;
                                                                                                                    int var43 = (
                                                                                                                                var363 = var42
                                                                                                                                    - var153
                                                                                                                            )
                                                                                                                            == 0.0F
                                                                                                                        ? 0
                                                                                                                        : (
                                                                                                                            var363
                                                                                                                                    < 0.0F
                                                                                                                                ? -1
                                                                                                                                : 1
                                                                                                                        );
                                                                                                                    if (var43
                                                                                                                        <= (
                                                                                                                            374979715
                                                                                                                                ^ var243
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            == -1295129576
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var243 = 1219988534
                                                                                                                                ^ var243;
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        break label1183;
                                                                                                                    }

                                                                                                                    var243 = m2254(
                                                                                                                        var243,
                                                                                                                        1652339370
                                                                                                                    );
                                                                                                                } else {
                                                                                                                    var243 = 1273561804
                                                                                                                        ^ var243;
                                                                                                                }

                                                                                                                byte var147;
                                                                                                                label1192: {
                                                                                                                    Minecraft var44 = f2240;
                                                                                                                    EntityPlayerSP var45 = var44.thePlayer;
                                                                                                                    float var46 = var45.fallDistance;
                                                                                                                    float var154 = 0.0F;
                                                                                                                    float var364;
                                                                                                                    int var47 = (
                                                                                                                                var364 = var46
                                                                                                                                    - var154
                                                                                                                            )
                                                                                                                            == 0.0F
                                                                                                                        ? 0
                                                                                                                        : (
                                                                                                                            var364
                                                                                                                                    < 0.0F
                                                                                                                                ? -1
                                                                                                                                : 1
                                                                                                                        );
                                                                                                                    if (var47
                                                                                                                        > (
                                                                                                                            1948585513
                                                                                                                                ^ var243
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != -1591185077
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1167;
                                                                                                                        }

                                                                                                                        var243 = 482181945
                                                                                                                            ^ var243;
                                                                                                                        Minecraft var48 = f2240;
                                                                                                                        EntityPlayerSP var49 = var48.thePlayer;
                                                                                                                        byte var50 = (byte)((var49.onGround) ? 1 : 0);
                                                                                                                        if (var50
                                                                                                                            == (
                                                                                                                                1754828048
                                                                                                                                    ^ var243
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != 1153722499
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var243
                                                                                                                                            )
                                                                                                                                            != 1153722499
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var243
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            308471451
                                                                                                                                                ^ var243
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var279 = 1908343998
                                                                                                                                    ^ var243;
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var243 = 1541544300
                                                                                                                                ^ var243;
                                                                                                                            Minecraft var51 = f2240;
                                                                                                                            EntityPlayerSP var52 = var51.thePlayer;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != -1680563231
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1183;
                                                                                                                            }

                                                                                                                            var243 = 2012659994
                                                                                                                                ^ var243;
                                                                                                                            byte var53 = (byte)((var52.isOnLadder()) ? 1 : 0);
                                                                                                                            if (var53
                                                                                                                                == (
                                                                                                                                    1150047590
                                                                                                                                        ^ var243
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var243
                                                                                                                                    )
                                                                                                                                    != 610446130
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    do {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var243
                                                                                                                                                )
                                                                                                                                                != 610446130
                                                                                                                                        ) {
                                                                                                                                        }
                                                                                                                                    } while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var243
                                                                                                                                            )
                                                                                                                                            != (
                                                                                                                                                524085140
                                                                                                                                                    ^ var243
                                                                                                                                            )
                                                                                                                                    );

                                                                                                                                    int var276 = 7909926
                                                                                                                                        ^ var243;
                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                        "double"
                                                                                                                                    );
                                                                                                                                }

                                                                                                                                var243 = 1190543382
                                                                                                                                    ^ var243;
                                                                                                                                Minecraft var54 = f2240;
                                                                                                                                EntityPlayerSP var55 = var54.thePlayer;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var243
                                                                                                                                    )
                                                                                                                                    != 332442496
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    while (true) {
                                                                                                                                        while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var243
                                                                                                                                                )
                                                                                                                                                != -887036038
                                                                                                                                        ) {
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var243
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1254588238
                                                                                                                                                    ^ var243
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            int var274 = 336298549
                                                                                                                                                ^ var243;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var243
                                                                                                                                                    )
                                                                                                                                                    == 332442496
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var243
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1173250368
                                                                                                                                                            ^ var243
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var274 = 1051636846
                                                                                                                                                    ^ var243;
                                                                                                                                                throw new IOException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                var243 = 1646268145
                                                                                                                                    ^ var243;
                                                                                                                                byte var56 = (byte)((var55.isInWater()) ? 1 : 0);
                                                                                                                                if (var56
                                                                                                                                    == (
                                                                                                                                        1616518017
                                                                                                                                            ^ var243
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var243
                                                                                                                                        )
                                                                                                                                        != 47242251
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1174;
                                                                                                                                    }

                                                                                                                                    var243 = 1997876028
                                                                                                                                        ^ var243;
                                                                                                                                    Minecraft var57 = f2240;
                                                                                                                                    EntityPlayerSP var58 = var57.thePlayer;
                                                                                                                                    Potion var155 = Potion.blindness;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var243
                                                                                                                                        )
                                                                                                                                        != -1166440984
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var243
                                                                                                                                                    )
                                                                                                                                                    != -1166440984
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var243
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    2018190363
                                                                                                                                                        ^ var243
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var273 = 385977511
                                                                                                                                            ^ var243;
                                                                                                                                        throw new RuntimeException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var243 = 1929604820
                                                                                                                                        ^ var243;
                                                                                                                                    byte var59 = (byte)((var58.isPotionActive(
                                                                                                                                        var155
                                                                                                                                    )) ? 1 : 0);


                                                                                                                                    if (var59
                                                                                                                                        == (
                                                                                                                                            1682726505
                                                                                                                                                ^ var243
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var243
                                                                                                                                            )
                                                                                                                                            != 576910155
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1177;
                                                                                                                                        }

                                                                                                                                        var243 ^= 1383532508;
                                                                                                                                        Minecraft var60 = f2240;
                                                                                                                                        EntityPlayerSP var61 = var60.thePlayer;
                                                                                                                                        Entity var62 = var61.ridingEntity;
                                                                                                                                        if (var62
                                                                                                                                            == null
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var243
                                                                                                                                                )
                                                                                                                                                != -1311060567
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1177;
                                                                                                                                            }

                                                                                                                                            var243 ^= 1053166229;
                                                                                                                                            var147 = (byte)(
                                                                                                                                                150819617
                                                                                                                                                    ^ var243
                                                                                                                                            );
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var243
                                                                                                                                                )
                                                                                                                                                != 1206556928
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1174;
                                                                                                                                            }

                                                                                                                                            label1119:
                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var243
                                                                                                                                                )) {
                                                                                                                                                    case 23779827:
                                                                                                                                                        var243 ^= 1027423040;
                                                                                                                                                        break label1119;
                                                                                                                                                    case 67712602:
                                                                                                                                                        break;
                                                                                                                                                    case 85164317:
                                                                                                                                                    default:
                                                                                                                                                        break label1211;
                                                                                                                                                    case 1316334020:
                                                                                                                                                        break label1119;
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            try {
                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var243
                                                                                                                                                    )
                                                                                                                                                    != 136642554
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    throw null;
                                                                                                                                                }

                                                                                                                                                throw new IllegalAccessException();
                                                                                                                                            } catch (IllegalAccessException var241) {
                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                    var243
                                                                                                                                                )) {
                                                                                                                                                    case -1375517951:
                                                                                                                                                        var243 = 1905720379
                                                                                                                                                            ^ var243;
                                                                                                                                                        break;
                                                                                                                                                    case -1271755278:
                                                                                                                                                        var243 = 315672037
                                                                                                                                                            ^ var243;
                                                                                                                                                        break;
                                                                                                                                                    default:
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                        );
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var243
                                                                                                                                                )
                                                                                                                                                != 582263514
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1161;
                                                                                                                                            }

                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var243
                                                                                                                                                )) {
                                                                                                                                                    case 73923366:
                                                                                                                                                        var243 ^= 861777467;
                                                                                                                                                    case 1270077041:
                                                                                                                                                        break label1192;
                                                                                                                                                    case 1508022035:
                                                                                                                                                        break;
                                                                                                                                                    case 1555779765:
                                                                                                                                                    default:
                                                                                                                                                        break label1169;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        label1130:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var243
                                                                                                                                            )) {
                                                                                                                                                case 50837633:
                                                                                                                                                default:
                                                                                                                                                    break label1177;
                                                                                                                                                case 152226805:
                                                                                                                                                    var243 ^= 1865255849;
                                                                                                                                                    break label1130;
                                                                                                                                                case 1449697442:
                                                                                                                                                    break;
                                                                                                                                                case 1538936256:
                                                                                                                                                    break label1130;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        label1137:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var243
                                                                                                                                            )) {
                                                                                                                                                case 39031463:
                                                                                                                                                    var243 ^= 1029344373;
                                                                                                                                                    break label1137;
                                                                                                                                                case 159979534:
                                                                                                                                                default:
                                                                                                                                                    break label1183;
                                                                                                                                                case 1676910721:
                                                                                                                                                    break;
                                                                                                                                                case 1688267612:
                                                                                                                                                    break label1137;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    var243 = m2254(
                                                                                                                                        var243,
                                                                                                                                        961333661
                                                                                                                                    );
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                var243 = m2254(
                                                                                                                                    var243,
                                                                                                                                    496666490
                                                                                                                                );
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            var243 = 831414028
                                                                                                                                ^ var243;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        var243 = 758373429
                                                                                                                            ^ var243;
                                                                                                                    }

                                                                                                                    var147 = (byte)(
                                                                                                                        1494667804
                                                                                                                            ^ var243
                                                                                                                    );
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -927559454
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1159;
                                                                                                                    }

                                                                                                                    var243 = 773711996
                                                                                                                        ^ var243;
                                                                                                                }

                                                                                                                byte var11 = var147;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != -1202072829
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1161;
                                                                                                                }

                                                                                                                var243 = 760026888
                                                                                                                    ^ var243;
                                                                                                                byte var63 = var11;
                                                                                                                if (var63
                                                                                                                    != (
                                                                                                                        1514548584
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -768513214
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1168;
                                                                                                                    }

                                                                                                                    var243 ^= 1243507438;
                                                                                                                    float var64 = var8;
                                                                                                                    float var156 = 0.0F;
                                                                                                                    float var365;
                                                                                                                    int var65 = (
                                                                                                                                var365 = var64
                                                                                                                                    - var156
                                                                                                                            )
                                                                                                                            == 0.0F
                                                                                                                        ? 0
                                                                                                                        : (
                                                                                                                            var365
                                                                                                                                    < 0.0F
                                                                                                                                ? -1
                                                                                                                                : 1
                                                                                                                        );
                                                                                                                    if (var65
                                                                                                                        > (
                                                                                                                            274220934
                                                                                                                                ^ var243
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != -2101199824
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1178;
                                                                                                                        }

                                                                                                                        var243 ^= 1526990344;
                                                                                                                        float var66 = var8;
                                                                                                                        float var157 = 1.5F;
                                                                                                                        float var67 = var66
                                                                                                                            * var157;
                                                                                                                        var8 = var67;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != 1524763762
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1166;
                                                                                                                        }

                                                                                                                        var243 ^= 30985110;
                                                                                                                    } else {
                                                                                                                        label1101:
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var243
                                                                                                                            )) {
                                                                                                                                case 262871755:
                                                                                                                                    var243 ^= 1524419998;
                                                                                                                                    break label1101;
                                                                                                                                case 936909834:
                                                                                                                                    break;
                                                                                                                                case 1110888001:
                                                                                                                                default:
                                                                                                                                    break label1179;
                                                                                                                                case 1597189661:
                                                                                                                                    break label1101;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    label1046:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var243
                                                                                                                        )) {
                                                                                                                            case 250064319:
                                                                                                                                var243 ^= 281192304;
                                                                                                                            case 657776328:
                                                                                                                                break label1046;
                                                                                                                            case 846211997:
                                                                                                                            default:
                                                                                                                                break label1162;
                                                                                                                            case 899126878:
                                                                                                                        }
                                                                                                                    }
                                                                                                                }

                                                                                                                float var68 = var8;
                                                                                                                float var158 = var9;
                                                                                                                float var69 = var68
                                                                                                                    + var158;
                                                                                                                float var235 = var69;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != 1411666114
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1159;
                                                                                                                }

                                                                                                                var243 ^= 2082464593;
                                                                                                                byte var70 = (byte)(
                                                                                                                    916154697
                                                                                                                        ^ var243
                                                                                                                );
                                                                                                                byte var12 = var70;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != -1260697015
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1162;
                                                                                                                }

                                                                                                                var243 = 1637969066
                                                                                                                    ^ var243;
                                                                                                                Minecraft var71 = f2240;
                                                                                                                EntityPlayerSP var72 = var71.thePlayer;
                                                                                                                int var73 = EnchantmentHelper.getFireAspectModifier(
                                                                                                                    var72
                                                                                                                );
                                                                                                                int var13 = var73;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != -1177538790
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1161;
                                                                                                                }

                                                                                                                var243 = 1762469202
                                                                                                                    ^ var243;
                                                                                                                Entity var74 = par0;
                                                                                                                byte var75 = (byte)((var74 instanceof EntityLivingBase) ? 1 : 0);
                                                                                                                if (var75
                                                                                                                    != (
                                                                                                                        1043800241
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -239532663
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var243
                                                                                                                                    )
                                                                                                                                    != -239532663
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    1862647811
                                                                                                                                        ^ var243
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var283 = 165176421
                                                                                                                            ^ var243;
                                                                                                                        throw new IOException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }

                                                                                                                    var243 = 93045555
                                                                                                                        ^ var243;
                                                                                                                    int var76 = var13;
                                                                                                                    if (var76
                                                                                                                        > (
                                                                                                                            1002234754
                                                                                                                                ^ var243
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != -572056559
                                                                                                                            )
                                                                                                                         {
                                                                                                                            do {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var243
                                                                                                                                        )
                                                                                                                                        != -572056559
                                                                                                                                ) {
                                                                                                                                }
                                                                                                                            } while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var243
                                                                                                                                    )
                                                                                                                                    != (
                                                                                                                                        862097556
                                                                                                                                            ^ var243
                                                                                                                                    )
                                                                                                                            );

                                                                                                                            int var282 = 182157031
                                                                                                                                ^ var243;
                                                                                                                            throw new IllegalAccessException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }

                                                                                                                        var243 = 962240130
                                                                                                                            ^ var243;
                                                                                                                        Entity var77 = par0;
                                                                                                                        byte var78 = (byte)((var77.isBurning()) ? 1 : 0);
                                                                                                                        if (var78
                                                                                                                            == (
                                                                                                                                48659712
                                                                                                                                    ^ var243
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != 389277696
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1161;
                                                                                                                            }

                                                                                                                            var243 = 697247719
                                                                                                                                ^ var243;
                                                                                                                            byte var79 = (byte)(
                                                                                                                                728324838
                                                                                                                                    ^ var243
                                                                                                                            );
                                                                                                                            var12 = var79;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != 1531631417
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1175;
                                                                                                                            }

                                                                                                                            var243 = 1829561081
                                                                                                                                ^ var243;
                                                                                                                            Entity var80 = par0;
                                                                                                                            byte var159 = (byte)(
                                                                                                                                1181071391
                                                                                                                                    ^ var243
                                                                                                                            );
                                                                                                                            var80.setFire(
                                                                                                                                var159
                                                                                                                            );
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != 858636530
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1182;
                                                                                                                            }

                                                                                                                            var243 = 1105793664
                                                                                                                                ^ var243;
                                                                                                                        } else {
                                                                                                                            var243 = m2254(
                                                                                                                                var243,
                                                                                                                                90888094
                                                                                                                            );
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        var243 = 1009797404
                                                                                                                            ^ var243;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    var243 = 968591919
                                                                                                                        ^ var243;
                                                                                                                }

                                                                                                                Entity var81 = par0;
                                                                                                                double var82 = var81.motionX;
                                                                                                                double var14 = var82;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != 1013273840
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1163;
                                                                                                                }

                                                                                                                var243 = 1362156606
                                                                                                                    ^ var243;
                                                                                                                Entity var84 = par0;
                                                                                                                double var85 = var84.motionY;
                                                                                                                double var16 = var85;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != -1243368190
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1164;
                                                                                                                }

                                                                                                                var243 = 1416642655
                                                                                                                    ^ var243;
                                                                                                                Entity var87 = par0;
                                                                                                                double var88 = var87.motionZ;
                                                                                                                double var18 = var88;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != 375502840
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1165;
                                                                                                                }

                                                                                                                var243 ^= 660090779;
                                                                                                                Entity var90 = par0;
                                                                                                                Minecraft var160 = f2240;
                                                                                                                EntityPlayerSP var161 = var160.thePlayer;
                                                                                                                DamageSource var162 = DamageSource.causePlayerDamage(
                                                                                                                    var161
                                                                                                                );
                                                                                                                float var3 = var235;
                                                                                                                byte var91 = (byte)((var90.attackEntityFrom(
                                                                                                                    var162,
                                                                                                                    var3
                                                                                                                )) ? 1 : 0);



                                                                                                                if (var91
                                                                                                                    == (
                                                                                                                        630462820
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    var243 = 773795234
                                                                                                                        ^ var243;
                                                                                                                    byte var145 = var12;
                                                                                                                    if (var145
                                                                                                                        == (
                                                                                                                            193672390
                                                                                                                                ^ var243
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var243 = m2254(
                                                                                                                            var243,
                                                                                                                            54346680
                                                                                                                        );
                                                                                                                        return;
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        == 1549379120
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var243 = 594162902
                                                                                                                            ^ var243;
                                                                                                                        Entity var146 = par0;
                                                                                                                        var146.extinguish();
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            == 1191706753
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var243 = 542603118
                                                                                                                                ^ var243;
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        break label1167;
                                                                                                                    }
                                                                                                                    break label1166;
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != 748735265
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1165;
                                                                                                                }

                                                                                                                var243 = 1043993245
                                                                                                                    ^ var243;
                                                                                                                int var92 = var10;
                                                                                                                label1093:
                                                                                                                if (var92
                                                                                                                    > (
                                                                                                                        464391161
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -579838008
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1168;
                                                                                                                    }

                                                                                                                    var243 ^= 387920852;
                                                                                                                    Entity var93 = par0;
                                                                                                                    Minecraft var163 = f2240;
                                                                                                                    EntityPlayerSP var164 = var163.thePlayer;
                                                                                                                    float var165 = var164.rotationYaw;
                                                                                                                    float var207 = (float) Math.PI;
                                                                                                                    float var166 = var165
                                                                                                                        * var207;
                                                                                                                    float var208 = 180.0F;
                                                                                                                    float var167 = var166
                                                                                                                        / var208;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 1703526760
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1177;
                                                                                                                    }

                                                                                                                    var243 = 570746227
                                                                                                                        ^ var243;
                                                                                                                    float var168 = MathHelper.sin(
                                                                                                                        var167
                                                                                                                    );
                                                                                                                    int var209 = var10;
                                                                                                                    float var210 = var209;
                                                                                                                    float var169 = var168
                                                                                                                        * var210;
                                                                                                                    float var211 = 0.5F;
                                                                                                                    float var170 = var169
                                                                                                                        * var211;
                                                                                                                    double var171 = var170;
                                                                                                                    double var4 = 0.1;
                                                                                                                    Minecraft var6 = f2240;
                                                                                                                    EntityPlayerSP var222 = var6.thePlayer;
                                                                                                                    float var223 = var222.rotationYaw;
                                                                                                                    float var7 = (float) Math.PI;
                                                                                                                    float var224 = var223
                                                                                                                        * var7;
                                                                                                                    float var231 = 180.0F;
                                                                                                                    float var225 = var224
                                                                                                                        / var231;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 1974397681
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1165;
                                                                                                                    }

                                                                                                                    var243 = 777037587
                                                                                                                        ^ var243;
                                                                                                                    float var226 = MathHelper.cos(
                                                                                                                        var225
                                                                                                                    );
                                                                                                                    int var232 = var10;
                                                                                                                    float var233 = var232;
                                                                                                                    float var227 = var226
                                                                                                                        * var233;
                                                                                                                    float var234 = 0.5F;
                                                                                                                    float var228 = var227
                                                                                                                        * var234;
                                                                                                                    double var229 = var228;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 120312424
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1178;
                                                                                                                    }

                                                                                                                    var243 ^= 1762746939;
                                                                                                                    var93.addVelocity(
                                                                                                                        var171,
                                                                                                                        var4,
                                                                                                                        var229
                                                                                                                    );
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 1335935923
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1274;
                                                                                                                    }

                                                                                                                    var243 ^= 1112936394;
                                                                                                                    Client var94 = Client.INSTANCE;
                                                                                                                    ModuleManager var95 = var94.getModuleCollection();
                                                                                                                    Class<KeepSprint> var173 = KeepSprint.class;
                                                                                                                    Module var96 = var95.getModule(
                                                                                                                        var173
                                                                                                                    );
                                                                                                                    KeepSprint var97 = (KeepSprint)var96;
                                                                                                                    KeepSprint var20 = var97;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 1561378273
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1179;
                                                                                                                    }

                                                                                                                    var243 = 733592012
                                                                                                                        ^ var243;
                                                                                                                    KeepSprint var98 = var20;
                                                                                                                    if (var98
                                                                                                                        != null
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != 14513024
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1181;
                                                                                                                        }

                                                                                                                        var243 = 155122720
                                                                                                                            ^ var243;
                                                                                                                        KeepSprint var99 = var20;
                                                                                                                        byte var100 = (byte)((var99.isEnabled()) ? 1 : 0);
                                                                                                                        if (var100
                                                                                                                            != (
                                                                                                                                153440848
                                                                                                                                    ^ var243
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != 1227526784
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var243
                                                                                                                                            )
                                                                                                                                            != 1227526784
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var243
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            939318251
                                                                                                                                                ^ var243
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var285 = 529664002
                                                                                                                                    ^ var243;
                                                                                                                                throw new IOException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var243 = 1285898332
                                                                                                                                ^ var243;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != 738234466
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var243
                                                                                                                                            )
                                                                                                                                            != 738234466
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var243
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            1578763485
                                                                                                                                                ^ var243
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var284 = 721887401
                                                                                                                                    ^ var243;
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            label1083:
                                                                                                                            while (true) {
                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                    var243
                                                                                                                                )) {
                                                                                                                                    case 111699831:
                                                                                                                                        var243 ^= 1144086236;
                                                                                                                                        break label1083;
                                                                                                                                    case 309851963:
                                                                                                                                        break;
                                                                                                                                    case 1013470354:
                                                                                                                                        break label1083;
                                                                                                                                    case 1875227897:
                                                                                                                                    default:
                                                                                                                                        break label1181;
                                                                                                                                }
                                                                                                                            }

                                                                                                                            try {
                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var243
                                                                                                                                    )
                                                                                                                                    != 26622386
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    throw null;
                                                                                                                                }

                                                                                                                                throw new IllegalAccessException();
                                                                                                                            } catch (IllegalAccessException var240) {
                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                    var243
                                                                                                                                )) {
                                                                                                                                    case 15149192:
                                                                                                                                        var243 = m2254(
                                                                                                                                            var243,
                                                                                                                                            968742550
                                                                                                                                        );
                                                                                                                                        break;
                                                                                                                                    case 227174016:
                                                                                                                                        var243 = m2254(
                                                                                                                                            var243,
                                                                                                                                            940605271
                                                                                                                                        );
                                                                                                                                        break;
                                                                                                                                    default:
                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                            "Error in hash"
                                                                                                                                        );
                                                                                                                                }
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != -855008199
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1068;
                                                                                                                            }

                                                                                                                            var243 = m2254(
                                                                                                                                var243,
                                                                                                                                1002476202
                                                                                                                            );
                                                                                                                            break label1093;
                                                                                                                        }

                                                                                                                        label968:
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var243
                                                                                                                            )) {
                                                                                                                                case 28853854:
                                                                                                                                    var243 ^= 1910798227;
                                                                                                                                case 419038430:
                                                                                                                                    break label968;
                                                                                                                                case 754868906:
                                                                                                                                default:
                                                                                                                                    break label1268;
                                                                                                                                case 1003635244:
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        var243 = 2027588531
                                                                                                                            ^ var243;
                                                                                                                    }

                                                                                                                    Minecraft var139 = f2240;
                                                                                                                    EntityPlayerSP var140 = var139.thePlayer;
                                                                                                                    double var195 = var140.motionX;
                                                                                                                    double var218 = 0.6;
                                                                                                                    double var197 = var195
                                                                                                                        * var218;
                                                                                                                    var140.motionX = var197;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -972476901
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1164;
                                                                                                                    }

                                                                                                                    var243 = 1546962820
                                                                                                                        ^ var243;
                                                                                                                    Minecraft var141 = f2240;
                                                                                                                    EntityPlayerSP var142 = var141.thePlayer;
                                                                                                                    double var199 = var142.motionZ;
                                                                                                                    double var220 = 0.6;
                                                                                                                    double var201 = var199
                                                                                                                        * var220;
                                                                                                                    var142.motionZ = var201;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 665784889
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var243
                                                                                                                                    )
                                                                                                                                    != 665784889
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    11257212
                                                                                                                                        ^ var243
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var290 = 1073523497
                                                                                                                            ^ var243;
                                                                                                                        throw new IOException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }

                                                                                                                    var243 = 113000280
                                                                                                                        ^ var243;
                                                                                                                    Minecraft var143 = f2240;
                                                                                                                    EntityPlayerSP var144 = var143.thePlayer;
                                                                                                                    byte var203 = (byte)(
                                                                                                                        575266079
                                                                                                                            ^ var243
                                                                                                                    );
                                                                                                                    var144.setSprinting(
                                                                                                                        (var203 != 0)
                                                                                                                    );
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 307161337
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1268;
                                                                                                                    }

                                                                                                                    var243 = 539524146
                                                                                                                        ^ var243;
                                                                                                                } else {
                                                                                                                    var243 = m2254(
                                                                                                                        var243,
                                                                                                                        433040084
                                                                                                                    );
                                                                                                                }

                                                                                                                Entity var101 = par0;
                                                                                                                byte var102 = (byte)((var101 instanceof EntityPlayerMP) ? 1 : 0);
                                                                                                                if (var102
                                                                                                                    != (
                                                                                                                        39952685
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 319621480
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1274;
                                                                                                                    }

                                                                                                                    var243 = 466996896
                                                                                                                        ^ var243;
                                                                                                                    Entity var103 = par0;
                                                                                                                    byte var104 = (byte)((var103.velocityChanged) ? 1 : 0);
                                                                                                                    if (var104
                                                                                                                        != (
                                                                                                                            431255437
                                                                                                                                ^ var243
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != -844923800
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1175;
                                                                                                                        }

                                                                                                                        var243 = 151523534
                                                                                                                            ^ var243;
                                                                                                                        Entity var105 = par0;
                                                                                                                        EntityPlayerMP var106 = (EntityPlayerMP)var105;
                                                                                                                        NetHandlerPlayServer var107 = var106.playerNetServerHandler;
                                                                                                                        Entity var216 = par0;
                                                                                                                        S12PacketEntityVelocity var174 = new S12PacketEntityVelocity(
                                                                                                                            var216
                                                                                                                        );
                                                                                                                        var107.sendPacket(
                                                                                                                            var174
                                                                                                                        );
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != -2048656872
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1211;
                                                                                                                        }

                                                                                                                        var243 ^= 1250818262;
                                                                                                                        Entity var108 = par0;
                                                                                                                        byte var175 = (byte)(
                                                                                                                            1513195413
                                                                                                                                ^ var243
                                                                                                                        );
                                                                                                                        var108.velocityChanged = (var175 != 0);
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != -779338582
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1211;
                                                                                                                        }

                                                                                                                        var243 = 925004858
                                                                                                                            ^ var243;
                                                                                                                        Entity var109 = par0;
                                                                                                                        double var176 = var14;
                                                                                                                        var109.motionX = var176;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != 1755291003
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1269;
                                                                                                                        }

                                                                                                                        var243 = 1591642241
                                                                                                                            ^ var243;
                                                                                                                        Entity var110 = par0;
                                                                                                                        double var178 = var16;
                                                                                                                        var110.motionY = var178;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != -1637099151
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1176;
                                                                                                                        }

                                                                                                                        var243 = 1376403785
                                                                                                                            ^ var243;
                                                                                                                        Entity var111 = par0;
                                                                                                                        double var180 = var18;
                                                                                                                        var111.motionZ = var180;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != 238670651
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1163;
                                                                                                                        }

                                                                                                                        var243 = 1581244366
                                                                                                                            ^ var243;
                                                                                                                    } else {
                                                                                                                        var243 = m2254(
                                                                                                                            var243,
                                                                                                                            642550308
                                                                                                                        );
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    label1075:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var243
                                                                                                                        )) {
                                                                                                                            case 37455227:
                                                                                                                                var243 ^= 1033454724;
                                                                                                                                break label1075;
                                                                                                                            case 116366856:
                                                                                                                                break;
                                                                                                                            case 1201485574:
                                                                                                                            default:
                                                                                                                                break label1168;
                                                                                                                            case 1426146871:
                                                                                                                                break label1075;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }

                                                                                                                byte var112 = var11;
                                                                                                                if (var112
                                                                                                                    != (
                                                                                                                        1073276329
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -3723959
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1174;
                                                                                                                    }

                                                                                                                    var243 = 1841671449
                                                                                                                        ^ var243;
                                                                                                                    Minecraft var113 = f2240;
                                                                                                                    EntityPlayerSP var114 = var113.thePlayer;
                                                                                                                    Entity var182 = par0;
                                                                                                                    var114.onCriticalHit(
                                                                                                                        var182
                                                                                                                    );
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -1846917758
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1068;
                                                                                                                    }

                                                                                                                    var243 = 668425225
                                                                                                                        ^ var243;
                                                                                                                } else {
                                                                                                                    var243 = m2254(
                                                                                                                        var243,
                                                                                                                        1242755344
                                                                                                                    );
                                                                                                                }

                                                                                                                float var115 = var9;
                                                                                                                float var183 = 0.0F;
                                                                                                                float var366;
                                                                                                                int var116 = (
                                                                                                                            var366 = var115
                                                                                                                                - var183
                                                                                                                        )
                                                                                                                        == 0.0F
                                                                                                                    ? 0
                                                                                                                    : (
                                                                                                                        var366
                                                                                                                                < 0.0F
                                                                                                                            ? -1
                                                                                                                            : 1
                                                                                                                    );
                                                                                                                if (var116
                                                                                                                    > (
                                                                                                                        1978275001
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -1353669173
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1274;
                                                                                                                    }

                                                                                                                    var243 = 619487427
                                                                                                                        ^ var243;
                                                                                                                    Minecraft var117 = f2240;
                                                                                                                    EntityPlayerSP var118 = var117.thePlayer;
                                                                                                                    Entity var184 = par0;
                                                                                                                    var118.onEnchantmentCritical(
                                                                                                                        var184
                                                                                                                    );
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -2009750574
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1160;
                                                                                                                    }

                                                                                                                    var243 = 983949864
                                                                                                                        ^ var243;
                                                                                                                } else {
                                                                                                                    var243 = 508117739
                                                                                                                        ^ var243;
                                                                                                                }

                                                                                                                float var119 = var235;
                                                                                                                float var185 = 18.0F;
                                                                                                                float var367;
                                                                                                                int var120 = (
                                                                                                                            var367 = var119
                                                                                                                                - var185
                                                                                                                        )
                                                                                                                        == 0.0F
                                                                                                                    ? 0
                                                                                                                    : (
                                                                                                                        var367
                                                                                                                                < 0.0F
                                                                                                                            ? -1
                                                                                                                            : 1
                                                                                                                    );
                                                                                                                if (var120
                                                                                                                    >= (
                                                                                                                        1805866578
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 1562030739
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1161;
                                                                                                                    }

                                                                                                                    var243 = 1388804165
                                                                                                                        ^ var243;
                                                                                                                    Minecraft var121 = f2240;
                                                                                                                    EntityPlayerSP var122 = var121.thePlayer;
                                                                                                                    Achievement var186 = AchievementList.overkill;
                                                                                                                    var122.triggerAchievement(
                                                                                                                        var186
                                                                                                                    );
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -887000903
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1269;
                                                                                                                    }

                                                                                                                    var243 = 1683154400
                                                                                                                        ^ var243;
                                                                                                                } else {
                                                                                                                    label1032:
                                                                                                                    while (true) {
                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var243
                                                                                                                        )) {
                                                                                                                            case 9182365:
                                                                                                                                var243 ^= 915774885;
                                                                                                                                break label1032;
                                                                                                                            case 260753736:
                                                                                                                                break;
                                                                                                                            case 671066942:
                                                                                                                            default:
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var243
                                                                                                                                            )
                                                                                                                                            != -1271755278
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var243
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            1153642031
                                                                                                                                                ^ var243
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var312 = 1188259367
                                                                                                                                    ^ var243;
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            case 1127647463:
                                                                                                                                break label1032;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }

                                                                                                                Minecraft var123 = f2240;
                                                                                                                EntityPlayerSP var124 = var123.thePlayer;
                                                                                                                Entity var187 = par0;
                                                                                                                var124.setLastAttacker(
                                                                                                                    var187
                                                                                                                );
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != -373923910
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1169;
                                                                                                                }

                                                                                                                var243 = 2072210511
                                                                                                                    ^ var243;
                                                                                                                Entity var125 = par0;
                                                                                                                byte var126 = (byte)((var125 instanceof EntityLivingBase) ? 1 : 0);
                                                                                                                if (var126
                                                                                                                    != (
                                                                                                                        649439160
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 900545985
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1160;
                                                                                                                    }

                                                                                                                    var243 = 895369398
                                                                                                                        ^ var243;
                                                                                                                    Entity var127 = par0;
                                                                                                                    EntityLivingBase var128 = (EntityLivingBase)var127;
                                                                                                                    Minecraft var188 = f2240;
                                                                                                                    EntityPlayerSP var189 = var188.thePlayer;
                                                                                                                    EnchantmentHelper.applyThornEnchantments(
                                                                                                                        var128,
                                                                                                                        var189
                                                                                                                    );
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -1621149584
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1163;
                                                                                                                    }

                                                                                                                    var243 = 2120497522
                                                                                                                        ^ var243;
                                                                                                                } else {
                                                                                                                    var243 = 1262123460
                                                                                                                        ^ var243;
                                                                                                                }

                                                                                                                Minecraft var129 = f2240;
                                                                                                                EntityPlayerSP var130 = var129.thePlayer;
                                                                                                                Entity var190 = par0;
                                                                                                                EnchantmentHelper.applyArthropodEnchantments(
                                                                                                                    var130,
                                                                                                                    var190
                                                                                                                );
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != 1820259299
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1169;
                                                                                                                }

                                                                                                                var243 ^= 211686222;
                                                                                                                Entity var131 = par0;
                                                                                                                byte var132 = (byte)((var131 instanceof EntityLivingBase) ? 1 : 0);
                                                                                                                if (var132
                                                                                                                    != (
                                                                                                                        1628556594
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 143550867
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1161;
                                                                                                                    }

                                                                                                                    var243 = 593051264
                                                                                                                        ^ var243;
                                                                                                                    Minecraft var133 = f2240;
                                                                                                                    EntityPlayerSP var134 = var133.thePlayer;
                                                                                                                    StatBase var191 = StatList.damageDealtStat;
                                                                                                                    float var212 = var235;
                                                                                                                    float var217 = 10.0F;
                                                                                                                    float var213 = var212
                                                                                                                        * var217;
                                                                                                                    int var214 = Math.round(
                                                                                                                        var213
                                                                                                                    );
                                                                                                                    var134.addStat(
                                                                                                                        var191,
                                                                                                                        var214
                                                                                                                    );
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 306683282
                                                                                                                        )
                                                                                                                     {
                                                                                                                        break label1274;
                                                                                                                    }

                                                                                                                    var243 ^= 181599712;
                                                                                                                    int var135 = var13;
                                                                                                                    if (var135
                                                                                                                        > (
                                                                                                                            1218055762
                                                                                                                                ^ var243
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != 1154511506
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1274;
                                                                                                                        }

                                                                                                                        var243 = 1526981453
                                                                                                                            ^ var243;
                                                                                                                        Entity var136 = par0;
                                                                                                                        int var192 = var13;
                                                                                                                        byte var215 = (byte)(
                                                                                                                            328854811
                                                                                                                                ^ var243
                                                                                                                        );
                                                                                                                        int var193 = var192
                                                                                                                            * var215;
                                                                                                                        var136.setFire(
                                                                                                                            var193
                                                                                                                        );
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            != -1664128776
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1163;
                                                                                                                        }

                                                                                                                        var243 = 346095180
                                                                                                                            ^ var243;
                                                                                                                    } else {
                                                                                                                        label949:
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var243
                                                                                                                            )) {
                                                                                                                                case 212480804:
                                                                                                                                    var243 ^= 1336089857;
                                                                                                                                    break label949;
                                                                                                                                case 1347043702:
                                                                                                                                default:
                                                                                                                                    break label1172;
                                                                                                                                case 1432681361:
                                                                                                                                    break label949;
                                                                                                                                case 1582157248:
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    var243 = m2254(
                                                                                                                        var243,
                                                                                                                        1713954401
                                                                                                                    );
                                                                                                                }

                                                                                                                Minecraft var137 = f2240;
                                                                                                                EntityPlayerSP var138 = var137.thePlayer;
                                                                                                                float var194 = 0.3F;
                                                                                                                var138.addExhaustion(
                                                                                                                    var194
                                                                                                                );
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != 969448088
                                                                                                                    )
                                                                                                                 {
                                                                                                                    break label1166;
                                                                                                                }

                                                                                                                var243 = 769685629
                                                                                                                    ^ var243;

                                                                                                                try {
                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != 50664816
                                                                                                                        )
                                                                                                                     {
                                                                                                                        throw null;
                                                                                                                    }

                                                                                                                    throw new RuntimeException();
                                                                                                                } catch (RuntimeException var239) {
                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                        var243
                                                                                                                    )) {
                                                                                                                        case 1244657651:
                                                                                                                            var243 = m2254(
                                                                                                                                var243,
                                                                                                                                765431136
                                                                                                                            );
                                                                                                                            break;
                                                                                                                        case 1456167281:
                                                                                                                            var243 = m2254(
                                                                                                                                var243,
                                                                                                                                1845696688
                                                                                                                            );
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            throw new IllegalAccessException(
                                                                                                                                "Error in hash"
                                                                                                                            );
                                                                                                                    }
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    == 651402482
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var243 = 1282147552
                                                                                                                        ^ var243;
                                                                                                                    return;
                                                                                                                }
                                                                                                                break label1162;
                                                                                                            }

                                                                                                            while (true) {
                                                                                                                while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        != -855008199
                                                                                                                ) {
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        803424523
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                    int var303 = 1804141241
                                                                                                                        ^ var243;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            == -1846917758
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                1489908427
                                                                                                                                    ^ var243
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var303 = 1750533984
                                                                                                                            ^ var243;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                == -803133702
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1424804614
                                                                                                                                        ^ var243
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var303 = 254032527
                                                                                                                                ^ var243;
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
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    != -705229711
                                                                                                            ) {
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var243
                                                                                                                )
                                                                                                                == (
                                                                                                                    81633701
                                                                                                                        ^ var243
                                                                                                                )) {
                                                                                                                int var357 = 1641656188
                                                                                                                    ^ var243;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        == 262753994
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            984826812
                                                                                                                                ^ var243
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var357 = 1166205668
                                                                                                                        ^ var243;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            == 1456167281
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                349492733
                                                                                                                                    ^ var243
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var357 = 1311262750
                                                                                                                            ^ var243;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                == -2048656872
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1467601634
                                                                                                                                        ^ var243
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var357 = 1080742951
                                                                                                                                ^ var243;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var243
                                                                                                                                    )
                                                                                                                                    == -779338582
                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var243
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        492049873
                                                                                                                                            ^ var243
                                                                                                                                    )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var357 = 1225484641
                                                                                                                                    ^ var243;
                                                                                                                                throw new RuntimeException(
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
                                                                                                                    var243
                                                                                                                )
                                                                                                                != -927559454
                                                                                                        ) {
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var243
                                                                                                            )
                                                                                                            == (
                                                                                                                327150230
                                                                                                                    ^ var243
                                                                                                            )) {
                                                                                                            int var339 = 1171040149
                                                                                                                ^ var243;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    == 1411666114
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        2024796083
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                var339 = 1564672663
                                                                                                                    ^ var243;
                                                                                                                throw new RuntimeException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }

                                                                                                while (true) {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var243
                                                                                                            )
                                                                                                            != -143555158
                                                                                                    ) {
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var243
                                                                                                        )
                                                                                                        == (
                                                                                                            127195867
                                                                                                                ^ var243
                                                                                                        )) {
                                                                                                        int var352 = 1340585445
                                                                                                            ^ var243;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var243
                                                                                                                )
                                                                                                                == 900545985
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var243
                                                                                                                )
                                                                                                                == (
                                                                                                                    294107963
                                                                                                                        ^ var243
                                                                                                                )) {
                                                                                                            var352 = 343257743
                                                                                                                ^ var243;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    == -2009750574
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        694018328
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                var352 = 580054799
                                                                                                                    ^ var243;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        == -168313527
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            1350080787
                                                                                                                                ^ var243
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var352 = 1039628101
                                                                                                                        ^ var243;
                                                                                                                    throw new IllegalAccessException(
                                                                                                                        "double"
                                                                                                                    );
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var243
                                                                                                        )
                                                                                                        != 143550867
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var243
                                                                                                    )
                                                                                                    == (
                                                                                                        1190285086
                                                                                                            ^ var243
                                                                                                    )) {
                                                                                                    int var342 = 1784398990
                                                                                                        ^ var243;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var243
                                                                                                            )
                                                                                                            == -1177538790
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var243
                                                                                                            )
                                                                                                            == (
                                                                                                                112802900
                                                                                                                    ^ var243
                                                                                                            )) {
                                                                                                        var342 = 1282720792
                                                                                                            ^ var243;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var243
                                                                                                                )
                                                                                                                == -1202072829
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var243
                                                                                                                )
                                                                                                                == (
                                                                                                                    765066130
                                                                                                                        ^ var243
                                                                                                                )) {
                                                                                                            var342 = 382810753
                                                                                                                ^ var243;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    == 227174016
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var243
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1969837342
                                                                                                                            ^ var243
                                                                                                                    )) {
                                                                                                                var342 = 1844767580
                                                                                                                    ^ var243;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        == 1562030739
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var243
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            1223764925
                                                                                                                                ^ var243
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var342 = 1392436616
                                                                                                                        ^ var243;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            == 389277696
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var243
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                1633979753
                                                                                                                                    ^ var243
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var342 = 1552477951
                                                                                                                            ^ var243;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                == 582263514
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var243
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1842521177
                                                                                                                                        ^ var243
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var342 = 1964937633
                                                                                                                                ^ var243;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var243
                                                                                                                                    )
                                                                                                                                    == -1077341519
                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var243
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        713838268
                                                                                                                                            ^ var243
                                                                                                                                    )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var342 = 1286238317
                                                                                                                                    ^ var243;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var243
                                                                                                                                        )
                                                                                                                                        == -1837545422
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var243
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1264793330
                                                                                                                                                ^ var243
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var342 = 975518310
                                                                                                                                        ^ var243;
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

                                                                                        while (true) {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var243
                                                                                                    )
                                                                                                    != -1260697015
                                                                                            ) {
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var243
                                                                                                )
                                                                                                == (35201710 ^ var243)) {
                                                                                                int var337 = 1139958418
                                                                                                    ^ var243;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var243
                                                                                                        )
                                                                                                        == 651402482
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var243
                                                                                                        )
                                                                                                        == (
                                                                                                            1331790110
                                                                                                                ^ var243
                                                                                                        )) {
                                                                                                    var337 = 284432413
                                                                                                        ^ var243;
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
                                                                                                    var243
                                                                                                )
                                                                                                != -1664128776
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var243
                                                                                            )
                                                                                            == (1739902099 ^ var243)) {
                                                                                            int var333 = 876746205
                                                                                                ^ var243;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var243
                                                                                                    )
                                                                                                    == 238670651
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var243
                                                                                                    )
                                                                                                    == (
                                                                                                        153101900
                                                                                                            ^ var243
                                                                                                    )) {
                                                                                                var333 = 2096955760
                                                                                                    ^ var243;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var243
                                                                                                        )
                                                                                                        == -1621149584
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var243
                                                                                                        )
                                                                                                        == (
                                                                                                            1783559814
                                                                                                                ^ var243
                                                                                                        )) {
                                                                                                    var333 = 1859741718
                                                                                                        ^ var243;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var243
                                                                                                            )
                                                                                                            == 1013273840
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var243
                                                                                                            )
                                                                                                            == (
                                                                                                                1399337326
                                                                                                                    ^ var243
                                                                                                            )) {
                                                                                                        var333 = 1070054882
                                                                                                            ^ var243;
                                                                                                        throw new RuntimeException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var243
                                                                                            )
                                                                                            != -972476901
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var243
                                                                                        )
                                                                                        == (887210090 ^ var243)) {
                                                                                        int var331 = 341580303 ^ var243;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var243
                                                                                                )
                                                                                                == -1243368190
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var243
                                                                                                )
                                                                                                == (1324329671 ^ var243)
                                                                                            )
                                                                                         {
                                                                                            var331 = 793560892 ^ var243;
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
                                                                                            var243
                                                                                        )
                                                                                        != 748735265
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var243
                                                                                    )
                                                                                    == (333631246 ^ var243)) {
                                                                                    int var328 = 1326858828 ^ var243;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var243
                                                                                            )
                                                                                            == 1974397681
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var243
                                                                                            )
                                                                                            == (439617479 ^ var243)) {
                                                                                        var328 = 1743018236 ^ var243;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var243
                                                                                                )
                                                                                                == 375502840
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var243
                                                                                                )
                                                                                                == (784021338 ^ var243)
                                                                                            )
                                                                                         {
                                                                                            var328 = 621206491 ^ var243;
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
                                                                                        var243
                                                                                    )
                                                                                    != -548972975
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var243
                                                                                )
                                                                                == (2003832694 ^ var243)) {
                                                                                int var321 = 459699785 ^ var243;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var243
                                                                                        )
                                                                                        == -1149805198
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var243
                                                                                        )
                                                                                        == (1182044827 ^ var243)) {
                                                                                    var321 = 1118179572 ^ var243;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var243
                                                                                            )
                                                                                            == 969448088
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var243
                                                                                            )
                                                                                            == (434258401 ^ var243)) {
                                                                                        var321 = 975728430 ^ var243;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var243
                                                                                                )
                                                                                                == 1524763762
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var243
                                                                                                )
                                                                                                == (652795779 ^ var243)
                                                                                            )
                                                                                         {
                                                                                            var321 = 530992764 ^ var243;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var243
                                                                                                    )
                                                                                                    == 1549379120
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var243
                                                                                                    )
                                                                                                    == (
                                                                                                        1312798558
                                                                                                            ^ var243
                                                                                                    )) {
                                                                                                var321 = 321796138
                                                                                                    ^ var243;
                                                                                                throw new IllegalAccessException(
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
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                                != 1191706753
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                            == (879621673 ^ var243)) {
                                                                            int var326 = 1225836860 ^ var243;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var243
                                                                                    )
                                                                                    == -1591185077
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var243
                                                                                    )
                                                                                    == (360966227 ^ var243)) {
                                                                                var326 = 1861805004 ^ var243;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                            != -768513214
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                        == (560635837 ^ var243)) {
                                                                        int var301 = 1965422104 ^ var243;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                                == -579838008
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                                == (361929294 ^ var243)) {
                                                                            var301 = 842423291 ^ var243;
                                                                            throw new IOException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                        != 1820259299
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                    == (1350043630 ^ var243)) {
                                                                    int var319 = 864249183 ^ var243;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                            == -373923910
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                            == (1050835603 ^ var243)) {
                                                                        var319 = 89993238 ^ var243;
                                                                        throw new RuntimeException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                    != -1353669173
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                == (352295904 ^ var243)) {
                                                                int var314 = 2119277599 ^ var243;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                        == 1335935923
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                        == (1791183751 ^ var243)) {
                                                                    var314 = 505514350 ^ var243;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                            == 306683282
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                            == (306916807 ^ var243)) {
                                                                        var314 = 726763884 ^ var243;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                                == 1154511506
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                                == (685869795 ^ var243)) {
                                                                            var314 = 1199361058 ^ var243;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var243
                                                                                    )
                                                                                    == 319621480
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var243
                                                                                    )
                                                                                    == (644683033 ^ var243)) {
                                                                                var314 = 1937416947 ^ var243;
                                                                                throw new IOException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != 867470113) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                            != (1575907012 ^ var243)
                                                    );

                                                    int var313 = 1869260083 ^ var243;
                                                    throw new RuntimeException("double");
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != -887000903) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                        == (25160684 ^ var243)) {
                                                        int var310 = 485038035 ^ var243;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == 1755291003
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                == (1540254878 ^ var243)) {
                                                            var310 = 715950604 ^ var243;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != 47242251) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (401989334 ^ var243)) {
                                                    int var306 = 1501977857 ^ var243;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == 1206556928
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                            == (247335681 ^ var243)) {
                                                        var306 = 624199844 ^ var243;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == -3723959
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                == (182101548 ^ var243)) {
                                                            var306 = 974129082 ^ var243;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == 1290242291
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243)
                                                                    == (403092804 ^ var243)) {
                                                                var306 = 670158033 ^ var243;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != -844923800) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (935389614 ^ var243)) {
                                                int var299 = 394060905 ^ var243;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == 1531631417
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (3094143 ^ var243)) {
                                                    var299 = 1787366655 ^ var243;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != -1637099151) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (1964404140 ^ var243)) {
                                            int var297 = 1812405177 ^ var243;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == -27236567
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (362217442 ^ var243)) {
                                                var297 = 201314013 ^ var243;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != 1703526760) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (83978096 ^ var243)) {
                                        int var294 = 1915503049 ^ var243;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == 576910155
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (427998512 ^ var243)) {
                                            var294 = 985605863 ^ var243;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == -1311060567
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (583747143 ^ var243)) {
                                                var294 = 337629765 ^ var243;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != -2101199824) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (1139357338 ^ var243)) {
                                    int var292 = 117923189 ^ var243;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == 120312424
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (1625877354 ^ var243)) {
                                        var292 = 1404911996 ^ var243;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != 1561378273) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != (824111908 ^ var243));

                        int var291 = 1534404812 ^ var243;
                        throw new IllegalAccessException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != 307161337) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (944107731 ^ var243)) {
                            int var288 = 1335113801 ^ var243;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == -1871980029
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (1962433084 ^ var243)) {
                                var288 = 1177782001 ^ var243;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != 14513024) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (548791604 ^ var243)) {
                        int var286 = 399205782 ^ var243;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == 1244657651
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (589571888 ^ var243)) {
                            var286 = 1146855410 ^ var243;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != 858636530) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (2011943021 ^ var243)) {
                    int var280 = 2083419530 ^ var243;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == 1955178706
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (890494822 ^ var243)) {
                        var280 = 1187091502 ^ var243;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) != -1295129576) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (322709529 ^ var243)) {
                int var277 = 1271571260 ^ var243;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == -1680563231
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var243) == (2070054881 ^ var243)) {
                    var277 = 1324596576 ^ var243;
                    throw new IOException("double");
                }
            }
        }
    }

    public static boolean isOnLiquid() {
        int var55 = 523984380 ^ 1564294984 ^ 1137509005;
        var55 = 199927336 ^ var55;
        Minecraft var0 = f2240;
        EntityPlayerSP var14 = var0.thePlayer;
        AxisAlignedBB var15 = var14.getEntityBoundingBox();
        double var1 = 0.0;
        double var4 = -0.01;
        double var7 = 0.0;
        AxisAlignedBB var16 = var15.offset(var1, var4, var7);
        AxisAlignedBB var9 = var16;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1359884424) {
            label283: {
                label242: {
                    label264: {
                        var55 = 1786756926 ^ var55;
                        AxisAlignedBB var17 = var9;
                        double var18 = var17.minY;
                        int var20 = (int)var18;
                        int var10 = var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 49531259) {
                            var55 = 654058105 ^ var55;
                            AxisAlignedBB var21 = var9;
                            double var22 = var21.minX;
                            int var24 = MathHelper.floor_double(var22);
                            int var11 = var24;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 890428082) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 890428082) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != (2002133301 ^ var55));

                                int var81 = 1073856749 ^ var55;
                                throw new IOException("double");
                            }

                            var55 = 1922478222 ^ var55;

                            label239:
                            while (true) {
                                int var25 = var11;
                                AxisAlignedBB var39 = var9;
                                double var40 = var39.maxX;
                                int var42 = MathHelper.floor_double(var40);
                                byte var3 = (byte)(875883481 ^ var55);
                                int var43 = var42 + var3;
                                if (var25 >= var43) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                            case 86424774:
                                                var55 ^= 553093504;
                                                return (((byte)(348349016 ^ var55)) != 0);
                                            case 158950947:
                                                break;
                                            case 741137053:
                                                return (((byte)(348349016 ^ var55)) != 0);
                                            case 908292429:
                                            default:
                                                break label264;
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1582866751) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1057244200) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (7283034 ^ var55)) {
                                            int var74 = 583584406 ^ var55;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -1582866751
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1327384786 ^ var55)) {
                                                var74 = 2065155914 ^ var55;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                var55 ^= 1870556306;
                                AxisAlignedBB var26 = var9;
                                double var27 = var26.minZ;
                                int var29 = MathHelper.floor_double(var27);
                                int var12 = var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -632014254) {
                                    break label264;
                                }

                                var55 ^= 1961453315;

                                while (true) {
                                    int var30 = var12;
                                    AxisAlignedBB var44 = var9;
                                    double var45 = var44.maxZ;
                                    int var47 = MathHelper.floor_double(var45);
                                    byte var50 = (byte)(799268936 ^ var55);
                                    int var48 = var47 + var50;
                                    if (var30 >= var48) {
                                        var55 ^= 964739366;
                                        var11 += 371401070 ^ var55;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1323758728) {
                                            break label264;
                                        }

                                        var55 = m2254(var55, 389329409);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var55) != 17177376) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var56) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var55)) {
                                                case 146578288:
                                                    var55 = m2254(var55, 1277231088);
                                                    break;
                                                case 218702786:
                                                    var55 = m2254(var55, 211175654);
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1773888754) {
                                                break label242;
                                            }

                                            var55 = m2254(var55, 2030274374);
                                            break;
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 2099184201) {
                                        break label264;
                                    }

                                    var55 ^= 172005557;
                                    Minecraft var31 = f2240;
                                    WorldClient var32 = var31.theWorld;
                                    int var51 = var11;
                                    int var6 = var10;
                                    int var52 = var12;
                                    BlockPos var49 = new BlockPos(var51, var6, var52);
                                    IBlockState var33 = var32.getBlockState(var49);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 790349793) {
                                        break label264;
                                    }

                                    var55 = 471587989 ^ var55;
                                    Block var34 = var33.getBlock();
                                    Block var13 = var34;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -809163959) {
                                        break label239;
                                    }

                                    var55 = 1577558435 ^ var55;
                                    Block var35 = var13;
                                    byte var36 = (byte)((var35 instanceof BlockLiquid) ? 1 : 0);
                                    if (var36 != (1744766410 ^ var55)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1073229395) {
                                            var55 = 895738114 ^ var55;
                                            return (((byte)(1386013897 ^ var55)) != 0);
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1073229395) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != (1169152725 ^ var55));

                                        int var70 = 1755029788 ^ var55;
                                        throw new IllegalAccessException("double");
                                    }

                                    label193:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                            case 159284424:
                                                var55 ^= 1219950325;
                                                break label193;
                                            case 1742203193:
                                                break;
                                            case 1991597559:
                                            default:
                                                break label242;
                                            case 2046850475:
                                                break label193;
                                        }
                                    }

                                    var12 += 793375550 ^ var55;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 2052037113) {
                                        break label283;
                                    }

                                    var55 = 778165366 ^ var55;

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var55) != 18197884) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var57) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var55)) {
                                            case 155286088:
                                                var55 = 1474087814 ^ var55;
                                                break;
                                            case 1057244200:
                                                var55 = 1360292938 ^ var55;
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1213782406) {
                                            break label283;
                                        }

                                        var55 = m2254(var55, 2035745926);
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -809163959) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (310345946 ^ var55)) {
                                int var71 = 1026579722 ^ var55;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 49531259
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (309427504 ^ var55)) {
                                    var71 = 1571177216 ^ var55;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -632014254) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (761594378 ^ var55)) {
                            int var76 = 965040400 ^ var55;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 2099184201
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1743746708 ^ var55)) {
                                var76 = 1781873270 ^ var55;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 790349793
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (119581681 ^ var55)) {
                                    var76 = 361880842 ^ var55;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 218702786
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1952515441 ^ var55)) {
                                        var76 = 647711313 ^ var55;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -1323758728
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (913883367 ^ var55)) {
                                            var76 = 698183013 ^ var55;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1773888754) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != (1024292729 ^ var55));

                int var73 = 1399927975 ^ var55;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1213782406) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1338881695 ^ var55)) {
                    int var67 = 658093631 ^ var55;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 2052037113
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (926081770 ^ var55)) {
                        var67 = 302930496 ^ var55;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 146578288
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (550216718 ^ var55)) {
                            var67 = 1901235031 ^ var55;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 155286088) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (873365850 ^ var55)) {
                    int var10000 = 1548249944 ^ var55;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1359884424
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (2136591077 ^ var55)) {
                        var10000 = 830074579 ^ var55;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    static {
        f2244[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2244[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2244[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f2244[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f2244[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f2244[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f2244[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f2244[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2244[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2244[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2244[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f2244[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f2244[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f2244[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2244[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var6 = 1321465028 ^ 1116723799 ^ Integer.parseInt("1435775374");
        int var3 = new Random(7168998823652906870L).nextInt();
        f2241 = -2132877214 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -826214166) {
            var6 = 339212744 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f2240 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -826214166) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (916947194 ^ var6)) {
                    int var10000 = 1234623188 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1870608042
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (121624969 ^ var6)) {
                        var10000 = 387067460 ^ var6;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static String xmndolfbow(byte[] par0, int par1) {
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
            byte[] var27 = f2243;
            int var31 = var7;
            byte[] var34 = f2243;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m2253() {
        return new byte[]{
            121,
            34,
            43,
            102,
            7,
            56,
            63,
            52,
            47,
            4,
            7,
            78,
            111,
            101,
            72,
            117,
            41,
            53,
            110,
            46,
            73,
            106,
            100,
            1,
            40,
            88,
            54,
            25,
            83,
            86,
            119,
            98,
            91,
            57,
            59,
            91,
            95,
            103,
            94,
            103,
            67,
            66,
            18,
            16,
            104,
            35,
            123
        };
    }

    private static int m2254(int par0, int par1) {
        return par0 ^ par1;
    }
}
