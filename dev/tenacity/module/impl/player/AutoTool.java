package dev.tenacity.module.impl.player;


import dev.tenacity.utils.player.SlotSelector;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.player.InventoryUtils;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.combat.KillAura;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.StringUtils;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class AutoTool extends Module {
    private BooleanSetting f2205;
    private BooleanSetting f2206;
    private static int f2207;
    private transient int f2208;
    private static String[] f2209 = new String[15];

    public AutoTool() {
        super("AutoTool", Category.PLAYER, "switches to the best tool");
        int var24 = 490232317 ^ 836973438;
        
        String var2 = "AutoTool";
        Category var3 = Category.PLAYER;
        String var4 = "switches to the best tool";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                case 115946118:
                    var24 = 1720438524 ^ var24;
                case 1293260991:
                    var24 = 855189827 ^ 1614375853 ^ Integer.parseInt("412149393");
                    this.f2208 = 1916102695 ^ f2207;
                    var24 = 1096776428 ^ var24;
                    var24 = 944411325 ^ var24;
                    AutoTool var6 = this;
                    String var13 = "AutoSword";
                    boolean var5 = true;
                    BooleanSetting var9 = new BooleanSetting(var13, var5);
                    var6.f2205 = var9;
                    var24 = 578874655 ^ var24;
                    AutoTool var7 = this;
                    String var14 = "Hypixel Mode";
                    boolean var17 = true;
                    BooleanSetting var10 = new BooleanSetting(var14, var17);
                    var7.f2206 = var10;
                    var24 = 1369249377 ^ var24;
                    AutoTool var8 = this;
                    byte var11 = 2;
                    Setting[] var12 = new Setting[var11];
                    byte var15 = 0;
                    AutoTool var18 = this;
                    BooleanSetting var19 = var18.f2205;
                    var12[var15] = var19;
                    byte var16 = 1;
                    AutoTool var20 = this;
                    BooleanSetting var21 = var20.f2206;
                    var12[var16] = var21;
                    var8.addSettings(var12);
                    var24 = 1226057803 ^ var24;
                    return;
                case 732652699:
                    break;
                case 1782350886:
                default:
                    throw new IOException();
            }
        }
    }


    public void onMotionEvent(Location par0) {
        int var51;
        label368: {
            label401: {
                label366: {
                    label365: {
                        label364: {
                            var51 = 1676259227 ^ 994972873 ^ 640574259;
                            label363:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -196164853) {
                                var51 = 1641526637 ^ var51;
                                Location var2 = par0;
                                byte var8 = var2.isPre();
                                if (var8 == (526281996 ^ var51)) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                                            case 67762646:
                                                return;
                                            case 214363161:
                                                var51 = 819355553 ^ var51;
                                                return;
                                            case 1443020512:
                                            default:
                                                break label364;
                                            case 1645055035:
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -84711328) {
                                    break label365;
                                }

                                var51 = 1039533952 ^ var51;
                                Minecraft var9 = mc;
                                MovingObjectPosition var10 = var9.objectMouseOver;
                                if (var10 != null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 356734049) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 356734049) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (1534018739 ^ var51));

                                        int var65 = 192355885 ^ var51;
                                        throw new IOException("double");
                                    }

                                    var51 = 824369869 ^ var51;
                                    Minecraft var11 = mc;
                                    GameSettings var12 = var11.gameSettings;
                                    KeyBinding var13 = var12.keyBindAttack;
                                    byte var14 = (byte)((var13.isKeyDown()) ? 1 : 0);
                                    if (var14 != (327845953 ^ var51)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1672199672) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1672199672) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (221955332 ^ var51));

                                            int var64 = 1642476851 ^ var51;
                                            throw new IllegalAccessException("double");
                                        }

                                        var51 = 1977295086 ^ var51;
                                        Minecraft var15 = mc;
                                        MovingObjectPosition var16 = var15.objectMouseOver;
                                        MovingObjectPosition var5 = var16;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 848119163) {
                                            var51 = 1562677368 ^ var51;
                                            MovingObjectPosition var17 = var5;
                                            Entity var18 = var17.entityHit;
                                            if (var18 != null) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -609630535) {
                                                    break label364;
                                                }

                                                var51 ^= 1071504889;
                                                AutoTool var30 = this;
                                                var30.m2246();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 625420656) {
                                                    break label401;
                                                }

                                                var51 = m2249(var51, 90941787);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var51) != 27727470) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var41) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var51)) {
                                                        case -387971376:
                                                            var51 = 996233109 ^ var51;
                                                            break;
                                                        case 236610472:
                                                            var51 = 666764090 ^ var51;
                                                            break;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 871004793) {
                                                    break label368;
                                                }

                                                var51 = m2249(var51, 584553422);
                                            } else {
                                                label341:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                                                        case 53683541:
                                                            var51 ^= 1776581328;
                                                            break label341;
                                                        case 615595787:
                                                        default:
                                                            break label366;
                                                        case 1629191280:
                                                            break label341;
                                                        case 2064369683:
                                                    }
                                                }

                                                MovingObjectPosition var19 = var5;
                                                BlockPos var20 = var19.getBlockPos();
                                                if (var20 != null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1802891206) {
                                                        break label401;
                                                    }

                                                    var51 ^= 1142444182;
                                                    MovingObjectPosition var21 = var5;
                                                    BlockPos var22 = var21.getBlockPos();
                                                    BlockPos var6 = var22;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1270311800) {
                                                        break label365;
                                                    }

                                                    var51 = 760162615 ^ var51;
                                                    Minecraft var23 = mc;
                                                    WorldClient var24 = var23.theWorld;
                                                    BlockPos var3 = var6;
                                                    IBlockState var25 = var24.getBlockState(var3);
                                                    Block var26 = var25.getBlock();
                                                    Block var7 = var26;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -567157455) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -567157455
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                != (740967609 ^ var51)
                                                        );

                                                        int var59 = 195145536 ^ var51;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    var51 = 1496544684 ^ var51;
                                                    AutoTool var27 = this;
                                                    Block var34 = var7;
                                                    BlockPos var4 = var6;
                                                    byte var28 = (byte)((var27.m2244(var34, var4)) ? 1 : 0);
                                                    if (var28 != (1660243466 ^ var51)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 397045843) {
                                                            var51 = 352069900 ^ var51;
                                                            return;
                                                        }
                                                        break label366;
                                                    }

                                                    var51 = m2249(var51, 1562366699);
                                                    AutoTool var29 = this;
                                                    Block var35 = var7;
                                                    var29.m2245(var35);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -11213047) {
                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -11213047
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                == (261780594 ^ var51)) {
                                                                int var10000 = 757864026 ^ var51;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        == -1757990045
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                                        == (800312253 ^ var51)) {
                                                                    var10000 = 1052692822 ^ var51;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    var51 = 994066528 ^ var51;
                                                } else {
                                                    var51 = m2249(var51, 1446747782);
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 626451464) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 626451464) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (2000273046 ^ var51)
                                                );

                                                int var60 = 250797960 ^ var51;
                                                throw new IllegalAccessException("double");
                                            }

                                            var51 = m2249(var51, 347413112);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var51) != 255689117) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var40) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var51)) {
                                                    case -2130823224:
                                                        var51 = m2249(var51, 1696751061);
                                                        break;
                                                    case -184443941:
                                                        var51 = 194881623 ^ var51;
                                                        break;
                                                    default:
                                                        throw new IOException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1444095645) {
                                                var51 = m2249(var51, 1521854849);
                                                return;
                                            }
                                            break label368;
                                        }
                                        break label363;
                                    }

                                    var51 = m2249(var51, 122300340);
                                } else {
                                    var51 = 912835961 ^ var51;
                                }

                                EntityLivingBase var31 = KillAura.target;
                                if (var31 != null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1509589080) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1509589080) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (200304619 ^ var51));

                                        int var75 = 211221270 ^ var51;
                                        throw new IOException("double");
                                    }

                                    var51 = 2014570110 ^ var51;
                                    AutoTool var32 = this;
                                    var32.m2246();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1721388123) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                                                case 47788718:
                                                    var51 ^= 1096196080;
                                                case 1279406332:
                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var51) != 137585163) {
                                                            throw null;
                                                        }

                                                        throw new RuntimeException();
                                                    } catch (RuntimeException var39) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var51)) {
                                                            case -1757990045:
                                                                var51 = 580182009 ^ var51;
                                                                break;
                                                            case 1815000025:
                                                                var51 = 2113400814 ^ var51;
                                                                break;
                                                            default:
                                                                throw new IllegalAccessException("Error in hash");
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -2087596886) {
                                                        break label368;
                                                    }

                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                                                            case 138122139:
                                                                break;
                                                            case 199040994:
                                                                var51 = 2147093304 ^ var51;
                                                                return;
                                                            case 1351053933:
                                                            default:
                                                                break label368;
                                                            case 1548177749:
                                                                return;
                                                        }
                                                    }
                                                case 231925994:
                                                default:
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -184443941) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var51)
                                                            != (1857775251 ^ var51)
                                                    );

                                                    int var69 = 1716837194 ^ var51;
                                                    throw new IllegalAccessException("double");
                                                case 1737800058:
                                            }
                                        }
                                    }
                                    break label365;
                                }

                                var51 = m2249(var51, 1394317290);
                                AutoTool var33 = this;
                                SlotSelector.release(var33);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1054458106) {
                                    var51 = 1750272690 ^ var51;
                                    return;
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -196164853) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (436016032 ^ var51)) {
                                    int var66 = 732203425 ^ var51;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1054458106
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (584416066 ^ var51)) {
                                        var66 = 984692815 ^ var51;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 848119163
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1024855013 ^ var51)) {
                                            var66 = 767920440 ^ var51;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -2130823224) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1810122347 ^ var51)) {
                                int var80 = 932805371 ^ var51;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -609630535
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (335375069 ^ var51)) {
                                    var80 = 1653334028 ^ var51;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -84711328) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (100986238 ^ var51)) {
                            int var76 = 1114219359 ^ var51;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 1721388123
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1408607575 ^ var51)) {
                                var76 = 1430451926 ^ var51;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1270311800
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (855099883 ^ var51)) {
                                    var76 = 1788377072 ^ var51;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1337247693
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (81238784 ^ var51)) {
                                        var76 = 1808302168 ^ var51;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 397045843) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (1747547678 ^ var51));

                int var58 = 266409663 ^ var51;
                throw new IllegalAccessException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 625420656) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1712381485 ^ var51)) {
                    int var61 = 868648159 ^ var51;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1802891206
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (81520305 ^ var51)) {
                        var61 = 589024481 ^ var51;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -387971376
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1030233509 ^ var51)) {
                            var61 = 1269641813 ^ var51;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 871004793) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (588300634 ^ var51)) {
                int var70 = 815270658 ^ var51;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 2084672873
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (543530695 ^ var51)) {
                    var70 = 595983475 ^ var51;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1444095645
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1494458568 ^ var51)) {
                        var70 = 1053184826 ^ var51;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -2087596886
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (297878892 ^ var51)) {
                            var70 = 1357845182 ^ var51;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 236610472
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (518906107 ^ var51)) {
                                var70 = 670627541 ^ var51;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var4 = 1442851827 ^ 8537330 ^ 640574259;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -2057281133) {
            var4 = 311073096 ^ var4;
            AutoTool var1 = this;
            SlotSelector.release(var1);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 288664531) {
                var4 = 1438259368 ^ var4;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 288664531) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != (1069280157 ^ var4));

                int var8 = 1169480845 ^ var4;
                throw new RuntimeException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -2057281133) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1086988938 ^ var4)) {
                    int var10000 = 1139571227 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1125880175
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (228059780 ^ var4)) {
                        var10000 = 822821724 ^ var4;
                        throw new IOException();
                    }
                }
            }
        }
    }

    private boolean m2244(Block par0, BlockPos par1) {
        int var55;
        label189: {
            label188: {
                label187: {
                    var55 = 1178527009 ^ 1230586221 ^ 640574259;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1246641145) {
                        var55 = 215571204 ^ var55;
                        AutoTool var3 = this;
                        BooleanSetting var12 = var3.f2206;
                        byte var13 = (byte)((var12.isEnabled()) ? 1 : 0);
                        if (var13 == (630234235 ^ var55)) {
                            var55 = m2249(var55, 256556043);
                            return (((byte)(718938224 ^ var55)) != 0);
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 746906585) {
                            break label187;
                        }

                        var55 = 1501243291 ^ var55;
                        Block var14 = par0;
                        byte var15 = (byte)((var14 instanceof BlockChest) ? 1 : 0);
                        if (var15 == (2095823840 ^ var55)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -413278461) {
                                break label188;
                            }

                            var55 = 558124062 ^ var55;
                            Block var16 = par0;
                            byte var17 = (byte)((var16 instanceof BlockEnderChest) ? 1 : 0);
                            if (var17 == (1571813374 ^ var55)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -310394894) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -310394894) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != (404714715 ^ var55));

                                    int var10000 = 1472796955 ^ var55;
                                    throw new RuntimeException("double");
                                }

                                var55 = 2004211598 ^ var55;
                                return (((byte)(718938224 ^ var55)) != 0);
                            }

                            var55 = m2249(var55, 736541561);
                        } else {
                            var55 = 178452327 ^ var55;
                        }

                        BlockPos var4 = par1;
                        BlockPos var5 = par1;
                        byte var6 = (byte)(1984515206 ^ var55);
                        byte var7 = (byte)(1984515206 ^ var55);
                        byte var8 = (byte)(1984515206 ^ var55);
                        BlockPos var41 = var5.add(var6, var7, var8);
                        AxisAlignedBB var18 = new AxisAlignedBB(var4, var41);
                        double var36 = 2.0;
                        double var42 = 2.0;
                        double var44 = 2.0;
                        AxisAlignedBB var19 = var18.expand(var36, var42, var44);
                        AxisAlignedBB var9 = var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1303747525) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1303747525) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != (131144464 ^ var55));

                            int var67 = 651942381 ^ var55;
                            throw new RuntimeException("double");
                        }

                        var55 = 2074039092 ^ var55;
                        Minecraft var20 = mc;
                        WorldClient var21 = var20.theWorld;
                        Class<Entity> var38 = Entity.class;
                        AxisAlignedBB var40 = var9;
                        List var22 = var21.getEntitiesWithinAABB(var38, var40);
                        Iterator var23 = var22.iterator();
                        Iterator var10 = var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1857093016) {
                            var55 = 1954296836 ^ var55;

                            while (true) {
                                Iterator var24 = var10;
                                byte var25 = (byte)((var24.hasNext()) ? 1 : 0);
                                if (var25 == (2041195447 ^ var55)) {
                                    var55 = m2249(var55, 541673955);
                                    return (((byte)(1508074068 ^ var55)) != 0);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -850305605) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -850305605) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (2134031785 ^ var55)) {
                                            int var65 = 248897824 ^ var55;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -891604877
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (282369653 ^ var55)) {
                                                var65 = 2092820230 ^ var55;
                                                throw new IllegalAccessException();
                                            }
                                        }
                                    }
                                }

                                var55 = 345303319 ^ var55;
                                Iterator var26 = var10;
                                Object var27 = var26.next();
                                Entity var28 = (Entity)var27;
                                Entity var11 = var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1777734915) {
                                    break label188;
                                }

                                var55 = 116224923 ^ var55;
                                Entity var29 = var11;
                                String var30 = var29.getName();
                                String var31 = StringUtils.stripControlCodes(var30);
                                String var39 = wagxgwrgcd(m2248(), m2247(), var55);
                                byte var32 = (byte)((var31.contains(var39)) ? 1 : 0);
                                if (var32 != (1809035579 ^ var55)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1587382747) {
                                        var55 = 1887916532 ^ var55;
                                        return (((byte)(458547406 ^ var55)) != 0);
                                    }
                                    break label189;
                                }

                                var55 = 630956971 ^ var55;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1916834946) {
                                    break label187;
                                }

                                var55 = 1860787630 ^ var55;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var55) != 255371561) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var48) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var55)) {
                                        case -891604877:
                                            var55 = m2249(var55, 438094163);
                                            break;
                                        case 84572657:
                                            var55 = 1139204195 ^ var55;
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 440236779) {
                                        break label189;
                                    }

                                    var55 = m2249(var55, 451773674);
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1246641145) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1420947652 ^ var55)) {
                            int var59 = 733989614 ^ var55;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1857093016
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (342721071 ^ var55)) {
                                var59 = 345900775 ^ var55;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 746906585) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1739297283 ^ var55)) {
                        int var68 = 386645613 ^ var55;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -820309342
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (621830664 ^ var55)) {
                            var68 = 750173587 ^ var55;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1916834946
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (175369920 ^ var55)) {
                                var68 = 418909261 ^ var55;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -413278461) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (171563891 ^ var55)) {
                    int var63 = 1522485022 ^ var55;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1777734915
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1012070564 ^ var55)) {
                        var63 = 1064102235 ^ var55;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1587382747) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1005794788 ^ var55)) {
                int var61 = 187306819 ^ var55;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 440236779
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1403392204 ^ var55)) {
                    var61 = 897018323 ^ var55;
                    throw new IOException("double");
                }
            }
        }
    }

    private void m2245(Block par0) {
        int var35 = 1622608113 ^ 1372444005 ^ 640574259;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1163528904) {
            label309: {
                var35 = 2110958805 ^ var35;
                float var2 = 1.0F;
                float var5 = var2;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1412469651) {
                    var35 = 949345397 ^ var35;
                    byte var10 = (byte)(-1377029640 ^ var35);
                    int var6 = var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1868664774) {
                        break label309;
                    }

                    var35 = 2086814801 ^ var35;
                    byte var11 = (byte)(779192918 ^ var35);
                    int var7 = var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1938576049) {
                        var35 = 253239394 ^ var35;

                        while (true) {
                            int var12 = var7;
                            byte var3 = (byte)(560572989 ^ var35);
                            if (var12 >= var3) {
                                var35 = m2249(var35, 1212644868);
                                int var13 = var6;
                                byte var28 = (byte)(-1764676657 ^ var35);
                                if (var13 == var28) {
                                    var35 = m2249(var35, 407828477);
                                    return;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1232511363) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1232511363) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1415644240 ^ var35));

                                    int var66 = 879223179 ^ var35;
                                    throw new IllegalAccessException("double");
                                }

                                var35 = 964680035 ^ var35;
                                AutoTool var14 = this;
                                int var29 = var6;
                                byte var4 = (byte)(1347489095 ^ var35);
                                SlotSelector.Lease var15 = SlotSelector.selectVisible(var14, var29, var4);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -2104989030) {
                                    var35 = 556871326 ^ var35;
                                    return;
                                }
                                break;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 189616545) {
                                break label309;
                            }

                            label332: {
                                label311: {
                                    var35 = 311591792 ^ var35;
                                    Minecraft var16 = mc;
                                    EntityPlayerSP var17 = var16.thePlayer;
                                    InventoryPlayer var18 = var17.inventory;
                                    ItemStack[] var19 = var18.mainInventory;
                                    int var30 = var7;
                                    ItemStack var20 = var19[var30];
                                    ItemStack var8 = var20;
                                    label245:
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1613149663) {
                                        var35 = 827112760 ^ var35;
                                        ItemStack var21 = var8;
                                        if (var21 == null) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 364684256) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 364684256) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1412330889 ^ var35)
                                                );

                                                int var53 = 1167052745 ^ var35;
                                                throw new IllegalAccessException("double");
                                            }

                                            var35 = 860996052 ^ var35;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1892504255) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1779413967) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (162869069 ^ var35)
                                                        )
                                                     {
                                                        int var51 = 1776792990 ^ var35;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1892504255
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35)
                                                                == (882899237 ^ var35)) {
                                                            var51 = 52136346 ^ var35;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var35 = 56122414 ^ var35;

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var35) != 38797517) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var36) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var35)) {
                                                    case -1779413967:
                                                        var35 = 1007531009 ^ var35;
                                                        break;
                                                    case -373486112:
                                                        var35 = 327425083 ^ var35;
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1973283896) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1973283896) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1075522230 ^ var35)
                                                );

                                                int var50 = 1505698896 ^ var35;
                                                throw new IllegalAccessException("double");
                                            }

                                            var35 = m2249(var35, 981977634);
                                        } else {
                                            var35 = 1464656239 ^ var35;
                                            ItemStack var22 = var8;
                                            Block var31 = par0;
                                            float var23 = var22.getStrVsBlock(var31);
                                            float var9 = var23;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1344558950) {
                                                break label311;
                                            }

                                            var35 ^= 1245012046;
                                            float var24 = var9;
                                            float var32 = var5;
                                            float var69;
                                            int var25 = (var69 = var24 - var32) == 0.0F ? 0 : (var69 < 0.0F ? -1 : 1);
                                            if (var25 > (533599581 ^ var35)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -26170648) {
                                                    break label245;
                                                }

                                                var35 = 356786831 ^ var35;
                                                float var26 = var9;
                                                var5 = var26;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1414643344) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1414643344) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (110820365 ^ var35)
                                                    );

                                                    int var54 = 2142477306 ^ var35;
                                                    throw new RuntimeException("double");
                                                }

                                                var35 = 939531156 ^ var35;
                                                int var27 = var7;
                                                var6 = var27;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1806605775) {
                                                    break label245;
                                                }

                                                var35 ^= 113138659;
                                            } else {
                                                label251:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var35)) {
                                                        case 228546218:
                                                            var35 ^= 737829624;
                                                        case 679700698:
                                                            break label251;
                                                        case 1615443305:
                                                        default:
                                                            break label245;
                                                        case 1645969494:
                                                    }
                                                }
                                            }
                                        }

                                        var7 += 875853732 ^ var35;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1583104727) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1583104727) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1948429187 ^ var35));

                                            int var59 = 1564177959 ^ var35;
                                            throw new RuntimeException("double");
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var35)) {
                                                case 86348795:
                                                    var35 ^= 2019739299;
                                                    break label332;
                                                case 675013845:
                                                    break;
                                                case 1486860915:
                                                    break label332;
                                                case 1559995900:
                                                default:
                                                    break label311;
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1806605775) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1175388385 ^ var35)) {
                                            int var55 = 2131338957 ^ var35;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -26170648
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1116674124 ^ var35)) {
                                                var55 = 1824554680 ^ var35;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1613149663
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (70840181 ^ var35)) {
                                                    var55 = 1607122889 ^ var35;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1344558950) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1237665230 ^ var35));

                                int var60 = 1783222255 ^ var35;
                                throw new IllegalAccessException("double");
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var35) != 65518253) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var37) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var35)) {
                                    case -1527209096:
                                        var35 = 1493665721 ^ var35;
                                        break;
                                    case 1656064050:
                                        var35 = m2249(var35, 30286544);
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1824825010) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1824825010) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (1904082317 ^ var35));

                                    int var58 = 310607405 ^ var35;
                                    throw new IOException("double");
                                }

                                var35 = 1827748322 ^ var35;
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -2104989030) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (69272618 ^ var35)) {
                        int var61 = 738624176 ^ var35;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -373486112
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1681054404 ^ var35)) {
                            var61 = 777363890 ^ var35;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1656064050
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (916068766 ^ var35)) {
                                var61 = 1745603750 ^ var35;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1938576049
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1996713147 ^ var35)) {
                                    var61 = 1046247550 ^ var35;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1412469651
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (976631544 ^ var35)) {
                                        var61 = 1527131981 ^ var35;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1868664774) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (722053105 ^ var35)) {
                    int var67 = 1866265683 ^ var35;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 189616545
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1767116642 ^ var35)) {
                        var67 = 751594212 ^ var35;
                        throw new RuntimeException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1163528904) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (509156241 ^ var35));

            int var10000 = 580886203 ^ var35;
            throw new IOException("double");
        }
    }

    private void m2246() {
        int var38 = 324955994 ^ 1695411176 ^ 640574259;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -2081473526) {
            var38 = 1874686411 ^ var38;
            AutoTool var1 = this;
            BooleanSetting var8 = var1.f2205;
            byte var9 = (byte)((var8.isEnabled()) ? 1 : 0);
            if (var9 == (1069585994 ^ var38)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -33246639) {
                    var38 = 1861223954 ^ var38;
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -33246639) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (1250818063 ^ var38));

                    int var72 = 335613717 ^ var38;
                    throw new RuntimeException("double");
                }
            } else {
                var38 = m2249(var38, 511142268);
                float var10 = 1.0F;
                float var4 = var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 230685105) {
                    var38 = 1262600351 ^ var38;
                    byte var11 = (byte)(-1794523050 ^ var38);
                    int var5 = var11;
                    label240:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1471282507) {
                        label235: {
                            label266: {
                                var38 = 557600935 ^ var38;
                                byte var12 = (byte)(1271557902 ^ var38);
                                int var6 = var12;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1582528626) {
                                    var38 = 1813538006 ^ var38;

                                    while (true) {
                                        int var13 = var6;
                                        byte var2 = (byte)(668077009 ^ var38);
                                        if (var13 >= var2) {
                                            var38 = m2249(var38, 927746102);
                                            int var29 = var5;
                                            byte var34 = (byte)(-278807535 ^ var38);
                                            if (var29 == var34) {
                                                var38 = m2249(var38, 1295308121);
                                                return;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -2064507024) {
                                                var38 = 202953664 ^ var38;
                                                AutoTool var30 = this;
                                                int var35 = var5;
                                                byte var3 = (byte)(478580794 ^ var38);
                                                SlotSelector.Lease var31 = SlotSelector.selectVisible(var30, var35, var3);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -466321040) {
                                                    var38 = 1093404313 ^ var38;
                                                    return;
                                                }
                                                break label235;
                                            }
                                            break label266;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1049648833) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1049648833) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (1372952626 ^ var38));

                                            int var67 = 559649091 ^ var38;
                                            throw new RuntimeException("double");
                                        }

                                        var38 = 449980933 ^ var38;
                                        Minecraft var14 = mc;
                                        EntityPlayerSP var15 = var14.thePlayer;
                                        InventoryPlayer var16 = var15.inventory;
                                        ItemStack[] var17 = var16.mainInventory;
                                        int var32 = var6;
                                        ItemStack var18 = var17[var32];
                                        ItemStack var7 = var18;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -402583831) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -402583831) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1947525947 ^ var38)) {
                                                    int var65 = 1410015909 ^ var38;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -794417014
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                            == (1049107117 ^ var38)) {
                                                        var65 = 1109518118 ^ var38;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var38 = 864999471 ^ var38;
                                        ItemStack var19 = var7;
                                        if (var19 != null) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1954008976) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1954008976) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (1363926602 ^ var38)
                                                );

                                                int var61 = 812776420 ^ var38;
                                                throw new IllegalAccessException("double");
                                            }

                                            var38 = 1581516976 ^ var38;
                                            ItemStack var20 = var7;
                                            Item var21 = var20.getItem();
                                            byte var22 = (byte)((var21 instanceof ItemSword) ? 1 : 0);
                                            if (var22 != (1355477314 ^ var38)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -2041083374) {
                                                    break label266;
                                                }

                                                var38 = 256258827 ^ var38;
                                                ItemStack var23 = var7;
                                                float var24 = InventoryUtils.getSwordStrength(var23);
                                                float var33 = var4;
                                                float var73;
                                                int var25 = (var73 = var24 - var33) == 0.0F
                                                    ? 0
                                                    : (var73 < 0.0F ? -1 : 1);
                                                if (var25 > (1603060297 ^ var38)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -60419510) {
                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -313215558
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                == (1970296377 ^ var38)) {
                                                                int var59 = 1280790223 ^ var38;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                        == -60419510
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                        == (840999517 ^ var38)) {
                                                                    var59 = 1029741097 ^ var38;
                                                                    throw new RuntimeException();
                                                                }
                                                            }
                                                        }
                                                    }

                                                    var38 = 1789002928 ^ var38;
                                                    ItemStack var26 = var7;
                                                    float var27 = InventoryUtils.getSwordStrength(var26);
                                                    var4 = var27;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1451870263) {
                                                        break label235;
                                                    }

                                                    var38 = 1576006121 ^ var38;
                                                    int var28 = var6;
                                                    var5 = var28;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1175042179) {
                                                        break;
                                                    }

                                                    var38 = 2034358313 ^ var38;
                                                } else {
                                                    var38 = 1309420912 ^ var38;
                                                }
                                            } else {
                                                var38 = 1095376507 ^ var38;
                                            }
                                        } else {
                                            var38 = m2249(var38, 521017035);
                                        }

                                        var6 += 293662520 ^ var38;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1945667128) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1945667128) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (137193117 ^ var38));

                                            int var64 = 55742041 ^ var38;
                                            throw new IOException("double");
                                        }

                                        var38 = m2249(var38, 1268001320);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var38) != 243820484) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var39) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var38)) {
                                                case -1509008319:
                                                    var38 = 1140397443 ^ var38;
                                                    break;
                                                case -794417014:
                                                    var38 = m2249(var38, 757865242);
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1178144677) {
                                                break label240;
                                            }

                                            var38 = m2249(var38, 1357567443);
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1509008319) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (2025074003 ^ var38)) {
                                        int var56 = 328393113 ^ var38;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1175042179
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (844506925 ^ var38)) {
                                            var56 = 1621323002 ^ var38;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1582528626
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1116057908 ^ var38)) {
                                                var56 = 1212478109 ^ var38;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -2041083374) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (230149824 ^ var38)) {
                                    int var68 = 2034354336 ^ var38;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -2064507024
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1815598965 ^ var38)) {
                                        var68 = 486314097 ^ var38;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -466321040) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (104143882 ^ var38)) {
                                int var70 = 730865911 ^ var38;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1451870263
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1851111281 ^ var38)) {
                                    var70 = 224885010 ^ var38;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1471282507) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1064216399 ^ var38)) {
                            int var62 = 1901265096 ^ var38;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1178144677
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (2092247418 ^ var38)) {
                                var62 = 353121950 ^ var38;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 230685105) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (688311768 ^ var38));

                    int var55 = 533612629 ^ var38;
                    throw new IllegalAccessException("double");
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -2081473526) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (1189725971 ^ var38));

            int var10000 = 657955988 ^ var38;
            throw new RuntimeException("double");
        }
    }

    static {
        f2209[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2209[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2209[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f2209[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f2209[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f2209[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f2209[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f2209[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2209[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2209[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2209[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f2209[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f2209[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f2209[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2209[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(-6442305752190273229L).nextInt();
        f2207 = -1768179189 ^ var3;
    }

    public static String wagxgwrgcd(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m2247() {
        return new byte[]{9, 115, 27, 27, 45, 54, 116, 39, 17, 99, 51, 36, 77, 95, 77};
    }

    private static byte[] m2248() {
        return new byte[]{-58, -76, 43, 102, 29, 64, 65, 66, 38, 21, 2, 79, 125, 47, 125, 110};
    }

    private static int m2249(int par0, int par1) {
        return par0 ^ par1;
    }
}
