package dev.tenacity.module.impl.player;


import dev.tenacity.utils.font.AbstractFontRenderer;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.player.RotationUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.event.impl.game.WorldEvent;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.player.inventory.ContainerLocalMenu;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class ChestStealer extends Module {
    private NumberSetting f1327;
    private NumberSetting f1328;
    private NumberSetting f1329;
    private NumberSetting f1330;
    private BooleanSetting f1331;
    private BooleanSetting f1332;
    private BooleanSetting f1333;
    private NumberSetting f1334;
    public static final BooleanSetting silent;
    public static BooleanSetting stealingIndicator;
    public static BooleanSetting titleCheck;
    public static BooleanSetting freeLook;
    private List<BlockPos> f1335;
    private TimerUtil f1336;
    public static boolean stealing;
    private boolean f1337;
    private long f1338;
    private static int f1339;
    private transient int f1340;
    private static String f1341 = ByteBuffer.wrap(m1115()).asCharBuffer().toString();
    private static String[] f1342 = new String[18];

    public ChestStealer() {
        super("ChestStealer", Category.PLAYER, "auto loot chests");
        int var125 = 1900018332 ^ 647736533;
        
        String var2 = "ChestStealer";
        Category var3 = Category.PLAYER;
        String var4 = "auto loot chests";
        
        var125 = m1116(var125, 2123804152);
        var125 = 1369142925 ^ 1032412300 ^ Integer.parseInt("1159778736");
        this.f1340 = 1084724318 ^ f1339;
        var125 = 425775759 ^ var125;
        var125 = 1566294578 ^ var125;
        ChestStealer var13 = this;
        String var49 = "Delay";
        double var5 = 100.0;
        double var7 = 500.0;
        double var9 = 0.0;
        double var11 = 10.0;
        NumberSetting var29 = new NumberSetting(var49, var5, var7, var9, var11);
        var13.f1327 = var29;
        var125 = 1167974162 ^ var125;
        ChestStealer var14 = this;
        String var50 = "Open Delay";
        double var69 = 100.0;
        double var100 = 500.0;
        double var108 = 0.0;
        double var116 = 10.0;
        NumberSetting var30 = new NumberSetting(var50, var69, var100, var108, var116);
        var14.f1328 = var30;
        var125 = 255629271 ^ var125;
        ChestStealer var15 = this;
        String var51 = "Close Delay";
        double var71 = 100.0;
        double var102 = 500.0;
        double var110 = 0.0;
        double var118 = 10.0;
        NumberSetting var31 = new NumberSetting(var51, var71, var102, var110, var118);
        var15.f1329 = var31;
        var125 = 982892405 ^ var125;
        ChestStealer var16 = this;
        String var52 = "Randomize";
        double var73 = 0.0;
        double var104 = 300.0;
        double var112 = 0.0;
        double var120 = 5.0;
        NumberSetting var32 = new NumberSetting(var52, var73, var104, var112, var120);
        var16.f1330 = var32;
        var125 = 1898714216 ^ var125;
        ChestStealer var17 = this;
        String var53 = "Auto Close";
        boolean var75 = true;
        BooleanSetting var33 = new BooleanSetting(var53, var75);
        var17.f1331 = var33;
        var125 = 1538415438 ^ var125;
        ChestStealer var18 = this;
        String var54 = "Smart";
        boolean var76 = true;
        BooleanSetting var34 = new BooleanSetting(var54, var76);
        var18.f1332 = var34;
        var125 = 587128510 ^ var125;
        ChestStealer var19 = this;
        String var55 = "Aura";
        boolean var77 = false;
        BooleanSetting var35 = new BooleanSetting(var55, var77);
        var19.f1333 = var35;
        var125 = 1846782264 ^ var125;
        ChestStealer var20 = this;
        String var56 = "Aura Range";
        double var78 = 3.0;
        double var106 = 6.0;
        double var114 = 1.0;
        double var122 = 1.0;
        NumberSetting var36 = new NumberSetting(var56, var78, var106, var114, var122);
        var20.f1334 = var36;
        var125 = 492996178 ^ var125;
        ChestStealer var21 = this;
        ArrayList var37 = new ArrayList();
        var21.f1335 = var37;
        var125 = 1004132249 ^ var125;
        ChestStealer var22 = this;
        TimerUtil var38 = new TimerUtil();
        var22.f1336 = var38;
        var125 = 1700270418 ^ var125;
        ChestStealer var23 = this;
        boolean var39 = true;
        var23.f1337 = var39;
        var125 = 27350369 ^ var125;
        ChestStealer var24 = this;
        long var40 = 0L;
        var24.f1338 = var40;
        var125 = 1223180123 ^ var125;
        ChestStealer var25 = this;
        NumberSetting var26 = var25.f1334;
        ChestStealer var42 = this;
        BooleanSetting var43 = var42.f1333;
        Predicate var47 = ParentAttribute.BOOLEAN_CONDITION;
        var26.addParent(var43, var47);
        var125 = 778695257 ^ var125;
        BooleanSetting var27 = stealingIndicator;
        BooleanSetting var44 = silent;
        Predicate var48 = ParentAttribute.BOOLEAN_CONDITION;
        var27.addParent(var44, var48);
        var125 = 1173723036 ^ var125;
        ChestStealer var28 = this;
        byte var45 = 12;
        Setting[] var46 = new Setting[var45];
        byte var57 = 0;
        ChestStealer var80 = this;
        NumberSetting var81 = var80.f1327;
        var46[var57] = var81;
        byte var58 = 1;
        ChestStealer var82 = this;
        NumberSetting var83 = var82.f1328;
        var46[var58] = var83;
        byte var59 = 2;
        ChestStealer var84 = this;
        NumberSetting var85 = var84.f1329;
        var46[var59] = var85;
        byte var60 = 3;
        ChestStealer var86 = this;
        NumberSetting var87 = var86.f1330;
        var46[var60] = var87;
        byte var61 = 4;
        ChestStealer var88 = this;
        BooleanSetting var89 = var88.f1331;
        var46[var61] = var89;
        byte var62 = 5;
        ChestStealer var90 = this;
        BooleanSetting var91 = var90.f1332;
        var46[var62] = var91;
        byte var63 = 6;
        ChestStealer var92 = this;
        BooleanSetting var93 = var92.f1333;
        var46[var63] = var93;
        byte var64 = 7;
        ChestStealer var94 = this;
        NumberSetting var95 = var94.f1334;
        var46[var64] = var95;
        byte var65 = 8;
        BooleanSetting var96 = titleCheck;
        var46[var65] = var96;
        byte var66 = 9;
        BooleanSetting var97 = freeLook;
        var46[var66] = var97;
        byte var67 = 10;
        BooleanSetting var98 = silent;
        var46[var67] = var98;
        byte var68 = 11;
        BooleanSetting var99 = stealingIndicator;
        var46[var68] = var99;
        var28.addSettings(var46);
        var125 = 767690595 ^ var125;
    }


    public void onMotionEvent(Location par0) {
        int var388;
        label1928: {
            label1771: {
                label1770: {
                    label1929: {
                        label1768: {
                            label1953: {
                                label1765: {
                                    label1764: {
                                        label1763: {
                                            label1762: {
                                                label1761: {
                                                    label1760: {
                                                        label1759: {
                                                            label1758: {
                                                                label1757: {
                                                                    label1756: {
                                                                        label1755: {
                                                                            label1754: {
                                                                                label1753: {
                                                                                    label1752: {
                                                                                        long var359;
                                                                                        label1751: {
                                                                                            label1932: {
                                                                                                label1933: {
                                                                                                    label1934: {
                                                                                                        label1747: {
                                                                                                            label1746: {
                                                                                                                label1745: {
                                                                                                                    label1744: {
                                                                                                                        label1743: {
                                                                                                                            label1954: {
                                                                                                                                label1955: {
                                                                                                                                    label1828: {
                                                                                                                                        var388 = 431536736
                                                                                                                                            ^ 194693444
                                                                                                                                            ^ 385531582;
                                                                                                                                        label1651:
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var388
                                                                                                                                            )
                                                                                                                                            == 650538192
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var388 = 639835120
                                                                                                                                                ^ var388;
                                                                                                                                            Location var2 = par0;
                                                                                                                                            byte var22 = var2.isPost();
                                                                                                                                            if (var22
                                                                                                                                                != (
                                                                                                                                                    586929770
                                                                                                                                                        ^ var388
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    == 400470865
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var388 = 1911679238
                                                                                                                                                        ^ var388;
                                                                                                                                                    return;
                                                                                                                                                }

                                                                                                                                                do {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != 400470865
                                                                                                                                                    ) {
                                                                                                                                                    }
                                                                                                                                                } while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != (
                                                                                                                                                            1334280829
                                                                                                                                                                ^ var388
                                                                                                                                                        )
                                                                                                                                                );

                                                                                                                                                int var561 = 877714454
                                                                                                                                                    ^ var388;
                                                                                                                                                throw new IOException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }

                                                                                                                                            label1735:
                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var388
                                                                                                                                                )) {
                                                                                                                                                    case 63425942:
                                                                                                                                                        var388 ^= 151572007;
                                                                                                                                                        break label1735;
                                                                                                                                                    case 745506281:
                                                                                                                                                    default:
                                                                                                                                                        while (true) {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 907309971
                                                                                                                                                            ) {
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    391910209
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                int var10000 = 587319181
                                                                                                                                                                    ^ var388;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == -335142663
                                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == (
                                                                                                                                                                            330633422
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    var10000 = 1540858377
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    case 1631926478:
                                                                                                                                                        break label1735;
                                                                                                                                                    case 1723526939:
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            ChestStealer var23 = this;
                                                                                                                                            ChestStealer var3 = this;
                                                                                                                                            BooleanSetting var202 = var3.f1332;
                                                                                                                                            byte var203 = (byte)((var202.isEnabled()) ? 1 : 0);
                                                                                                                                            String var204;
                                                                                                                                            if (var203
                                                                                                                                                != (
                                                                                                                                                    737351757
                                                                                                                                                        ^ var388
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != 1603846761
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1746;
                                                                                                                                                }

                                                                                                                                                var388 = 262689053
                                                                                                                                                    ^ var388;
                                                                                                                                                var204 = grizgiyaua(
                                                                                                                                                    m1112(),
                                                                                                                                                    var388
                                                                                                                                                );
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != 584731265
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1762;
                                                                                                                                                }

                                                                                                                                                var388 = 2095012757
                                                                                                                                                    ^ var388;

                                                                                                                                                try {
                                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != 192920793
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        throw null;
                                                                                                                                                    }

                                                                                                                                                    throw new IOException();
                                                                                                                                                } catch (IOException var369) {
                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                        var388
                                                                                                                                                    )) {
                                                                                                                                                        case -1004497366:
                                                                                                                                                            var388 = 877753142
                                                                                                                                                                ^ var388;
                                                                                                                                                            break;
                                                                                                                                                        case 1030189721:
                                                                                                                                                            var388 = m1116(
                                                                                                                                                                var388,
                                                                                                                                                                1266257824
                                                                                                                                                            );
                                                                                                                                                            break;
                                                                                                                                                        default:
                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                "Error in hash"
                                                                                                                                                            );
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != 1722486683
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1929;
                                                                                                                                                }

                                                                                                                                                label1726:
                                                                                                                                                while (true) {
                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var388
                                                                                                                                                    )) {
                                                                                                                                                        case 48038163:
                                                                                                                                                            var388 ^= 1386098354;
                                                                                                                                                            break label1726;
                                                                                                                                                        case 188306203:
                                                                                                                                                            break;
                                                                                                                                                        case 256085448:
                                                                                                                                                            break label1726;
                                                                                                                                                        case 1729285568:
                                                                                                                                                        default:
                                                                                                                                                            break label1755;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                var388 = m1116(
                                                                                                                                                    var388,
                                                                                                                                                    1754624904
                                                                                                                                                );
                                                                                                                                                var204 = null;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != 456351274
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1828;
                                                                                                                                                }

                                                                                                                                                var388 = 2100110468
                                                                                                                                                    ^ var388;
                                                                                                                                            }

                                                                                                                                            var23.setSuffix(
                                                                                                                                                var204
                                                                                                                                            );
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var388
                                                                                                                                                )
                                                                                                                                                != -228951543
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                while (true) {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != -532025343
                                                                                                                                                    ) {
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            590131843
                                                                                                                                                                ^ var388
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        int var557 = 734038441
                                                                                                                                                            ^ var388;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == -228951543
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    33376945
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var557 = 2027442008
                                                                                                                                                                ^ var388;
                                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            var388 = 444986303
                                                                                                                                                ^ var388;
                                                                                                                                            ChestStealer var24 = this;
                                                                                                                                            BooleanSetting var25 = var24.f1333;
                                                                                                                                            byte var26 = (byte)((var25.isEnabled()) ? 1 : 0);
                                                                                                                                            if (var26
                                                                                                                                                == (
                                                                                                                                                    617528574
                                                                                                                                                        ^ var388
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                label1681:
                                                                                                                                                while (true) {
                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var388
                                                                                                                                                    )) {
                                                                                                                                                        case 122727138:
                                                                                                                                                            var388 ^= 565600368;
                                                                                                                                                        case 641017008:
                                                                                                                                                            break label1681;
                                                                                                                                                        case 776191214:
                                                                                                                                                        default:
                                                                                                                                                            do {
                                                                                                                                                                while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != -804841128
                                                                                                                                                                ) {
                                                                                                                                                                }
                                                                                                                                                            } while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != (
                                                                                                                                                                        1856758997
                                                                                                                                                                            ^ var388
                                                                                                                                                                    )
                                                                                                                                                            );

                                                                                                                                                            int var444 = 180780034
                                                                                                                                                                ^ var388;
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        case 988948994:
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != 645261297
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1768;
                                                                                                                                                }

                                                                                                                                                var388 = 1215464179
                                                                                                                                                    ^ var388;
                                                                                                                                                ChestStealer var27 = this;
                                                                                                                                                NumberSetting var28 = var27.f1334;
                                                                                                                                                Double var29 = var28.getValue();
                                                                                                                                                int var30 = var29.intValue();
                                                                                                                                                int var10 = var30;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != 1709305963
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1746;
                                                                                                                                                }

                                                                                                                                                var388 ^= 1405917171;
                                                                                                                                                int var31 = var10;
                                                                                                                                                int var32 = -var31;
                                                                                                                                                int var11 = var32;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != -75149327
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1765;
                                                                                                                                                }

                                                                                                                                                var388 = 563132404
                                                                                                                                                    ^ var388;

                                                                                                                                                while (true) {
                                                                                                                                                    int var33 = var11;
                                                                                                                                                    int var205 = var10;
                                                                                                                                                    if (var33
                                                                                                                                                        >= var205
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var388 = 462996100
                                                                                                                                                            ^ var388;
                                                                                                                                                        break;
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != -150933424
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1758;
                                                                                                                                                    }

                                                                                                                                                    var388 = 1931337183
                                                                                                                                                        ^ var388;
                                                                                                                                                    int var34 = var10;
                                                                                                                                                    int var35 = -var34;
                                                                                                                                                    int var12 = var35;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != 1877876395
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1746;
                                                                                                                                                    }

                                                                                                                                                    var388 = 945005511
                                                                                                                                                        ^ var388;

                                                                                                                                                    while (true) {
                                                                                                                                                        int var36 = var12;
                                                                                                                                                        int var206 = var10;
                                                                                                                                                        if (var36
                                                                                                                                                            >= var206
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var388 = 1952864195
                                                                                                                                                                ^ var388;
                                                                                                                                                            var11 += 566769616
                                                                                                                                                                ^ var388;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 239189641
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                do {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 239189641
                                                                                                                                                                    ) {
                                                                                                                                                                    }
                                                                                                                                                                } while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != (
                                                                                                                                                                            284485627
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                );

                                                                                                                                                                int var442 = 798250818
                                                                                                                                                                    ^ var388;
                                                                                                                                                                throw new RuntimeException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }

                                                                                                                                                            var388 = m1116(
                                                                                                                                                                var388,
                                                                                                                                                                499190225
                                                                                                                                                            );

                                                                                                                                                            try {
                                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 72471593
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    throw null;
                                                                                                                                                                }

                                                                                                                                                                throw new IOException();
                                                                                                                                                            } catch (IOException var374) {
                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                    var388
                                                                                                                                                                )) {
                                                                                                                                                                    case -790886072:
                                                                                                                                                                        var388 = m1116(
                                                                                                                                                                            var388,
                                                                                                                                                                            208249092
                                                                                                                                                                        );
                                                                                                                                                                        break;
                                                                                                                                                                    case -532025343:
                                                                                                                                                                        var388 = 712711725
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        break;
                                                                                                                                                                    default:
                                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                                            "Error in hash"
                                                                                                                                                                        );
                                                                                                                                                                }

                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != -1282342552
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1928;
                                                                                                                                                                }

                                                                                                                                                                var388 = 143801895
                                                                                                                                                                    ^ var388;
                                                                                                                                                                break;
                                                                                                                                                            }
                                                                                                                                                        }

                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != -1384972142
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            do {
                                                                                                                                                                while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != -1384972142
                                                                                                                                                                ) {
                                                                                                                                                                }
                                                                                                                                                            } while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != (
                                                                                                                                                                        849539348
                                                                                                                                                                            ^ var388
                                                                                                                                                                    )
                                                                                                                                                            );

                                                                                                                                                            int var441 = 1085096378
                                                                                                                                                                ^ var388;
                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }

                                                                                                                                                        var388 = 2047221480
                                                                                                                                                            ^ var388;
                                                                                                                                                        int var37 = var10;
                                                                                                                                                        int var38 = -var37;
                                                                                                                                                        int var13 = var38;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != 2101606353
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1755;
                                                                                                                                                        }

                                                                                                                                                        var388 = 737623899
                                                                                                                                                            ^ var388;

                                                                                                                                                        while (true) {
                                                                                                                                                            int var39 = var13;
                                                                                                                                                            int var207 = var10;
                                                                                                                                                            if (var39
                                                                                                                                                                >= var207
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                var388 = m1116(
                                                                                                                                                                    var388,
                                                                                                                                                                    552760820
                                                                                                                                                                );
                                                                                                                                                                var12 += 615330900
                                                                                                                                                                    ^ var388;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 627679913
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1929;
                                                                                                                                                                }

                                                                                                                                                                label1513:
                                                                                                                                                                while (true) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var388
                                                                                                                                                                    )) {
                                                                                                                                                                        case 118469065:
                                                                                                                                                                            var388 ^= 497264975;
                                                                                                                                                                        case 726842793:
                                                                                                                                                                            break label1513;
                                                                                                                                                                        case 986748628:
                                                                                                                                                                        default:
                                                                                                                                                                            break label1745;
                                                                                                                                                                        case 1055434020:
                                                                                                                                                                    }
                                                                                                                                                                }

                                                                                                                                                                try {
                                                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != 244083052
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }

                                                                                                                                                                    throw new IllegalAccessException();
                                                                                                                                                                } catch (IllegalAccessException var375) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                        var388
                                                                                                                                                                    )) {
                                                                                                                                                                        case -1249806221:
                                                                                                                                                                            var388 = 194083923
                                                                                                                                                                                ^ var388;
                                                                                                                                                                            break;
                                                                                                                                                                        case -931862319:
                                                                                                                                                                            var388 = 1143983687
                                                                                                                                                                                ^ var388;
                                                                                                                                                                            break;
                                                                                                                                                                        default:
                                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                                "Error in hash"
                                                                                                                                                                            );
                                                                                                                                                                    }

                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != -385180949
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        break label1761;
                                                                                                                                                                    }

                                                                                                                                                                    var388 = m1116(
                                                                                                                                                                        var388,
                                                                                                                                                                        680473423
                                                                                                                                                                    );
                                                                                                                                                                    break;
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 586812680
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1770;
                                                                                                                                                            }

                                                                                                                                                            var388 = 1050497552
                                                                                                                                                                ^ var388;
                                                                                                                                                            Minecraft var4 = mc;
                                                                                                                                                            EntityPlayerSP var247 = var4.thePlayer;
                                                                                                                                                            double var248 = var247.posX;
                                                                                                                                                            int var6 = var11;
                                                                                                                                                            double var291 = var6;
                                                                                                                                                            double var250 = var248
                                                                                                                                                                + var291;
                                                                                                                                                            Minecraft var293 = mc;
                                                                                                                                                            EntityPlayerSP var294 = var293.thePlayer;
                                                                                                                                                            double var295 = var294.posY;
                                                                                                                                                            int var8 = var12;
                                                                                                                                                            double var322 = var8;
                                                                                                                                                            double var297 = var295
                                                                                                                                                                + var322;
                                                                                                                                                            Minecraft var324 = mc;
                                                                                                                                                            EntityPlayerSP var325 = var324.thePlayer;
                                                                                                                                                            double var326 = var325.posZ;
                                                                                                                                                            int var9 = var13;
                                                                                                                                                            double var348 = var9;
                                                                                                                                                            double var328 = var326
                                                                                                                                                                + var348;
                                                                                                                                                            BlockPos var40 = new BlockPos(
                                                                                                                                                                var250,
                                                                                                                                                                var297,
                                                                                                                                                                var328
                                                                                                                                                            );
                                                                                                                                                            BlockPos var14 = var40;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != -703554167
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1651;
                                                                                                                                                            }

                                                                                                                                                            var388 = 75776018
                                                                                                                                                                ^ var388;
                                                                                                                                                            BlockPos var41 = var14;
                                                                                                                                                            Block var42 = var41.getBlock();
                                                                                                                                                            BlockChest var208 = Blocks.chest;
                                                                                                                                                            if (var42
                                                                                                                                                                != var208
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                label1426:
                                                                                                                                                                while (true) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var388
                                                                                                                                                                    )) {
                                                                                                                                                                        case 145259597:
                                                                                                                                                                            var388 ^= 1343077354;
                                                                                                                                                                            break label1426;
                                                                                                                                                                        case 436613953:
                                                                                                                                                                        default:
                                                                                                                                                                            break label1768;
                                                                                                                                                                        case 688214680:
                                                                                                                                                                            break label1426;
                                                                                                                                                                        case 1273483302:
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != -231564007
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1759;
                                                                                                                                                                }

                                                                                                                                                                var388 ^= 562207880;
                                                                                                                                                                ChestStealer var43 = this;
                                                                                                                                                                List var44 = var43.f1335;
                                                                                                                                                                BlockPos var209 = var14;
                                                                                                                                                                byte var45 = (byte)((var44.contains(
                                                                                                                                                                    var209
                                                                                                                                                                )) ? 1 : 0);


                                                                                                                                                                if (var45
                                                                                                                                                                    == (
                                                                                                                                                                        532991787
                                                                                                                                                                            ^ var388
                                                                                                                                                                    )
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != -31033000
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        do {
                                                                                                                                                                            while (
                                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var388
                                                                                                                                                                                    )
                                                                                                                                                                                    != -31033000
                                                                                                                                                                            ) {
                                                                                                                                                                            }
                                                                                                                                                                        } while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var388
                                                                                                                                                                                )
                                                                                                                                                                                != (
                                                                                                                                                                                    1176361917
                                                                                                                                                                                        ^ var388
                                                                                                                                                                                )
                                                                                                                                                                        );

                                                                                                                                                                        int var434 = 1710770500
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                                            "double"
                                                                                                                                                                        );
                                                                                                                                                                    }

                                                                                                                                                                    var388 = 995278825
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    Minecraft var46 = mc;
                                                                                                                                                                    PlayerControllerMP var47 = var46.playerController;
                                                                                                                                                                    Minecraft var210 = mc;
                                                                                                                                                                    EntityPlayerSP var211 = var210.thePlayer;
                                                                                                                                                                    Minecraft var252 = mc;
                                                                                                                                                                    WorldClient var253 = var252.theWorld;
                                                                                                                                                                    Minecraft var5 = mc;
                                                                                                                                                                    EntityPlayerSP var283 = var5.thePlayer;
                                                                                                                                                                    ItemStack var284 = var283.getHeldItem();
                                                                                                                                                                    BlockPos var299 = var14;
                                                                                                                                                                    EnumFacing var7 = EnumFacing.UP;
                                                                                                                                                                    BlockPos var350 = var14;
                                                                                                                                                                    Vec3 var330 = new Vec3(
                                                                                                                                                                        var350
                                                                                                                                                                    );
                                                                                                                                                                    byte var48 = (byte)((var47.onPlayerRightClick(
                                                                                                                                                                        var211,
                                                                                                                                                                        var253,
                                                                                                                                                                        var284,
                                                                                                                                                                        var299,
                                                                                                                                                                        var7,
                                                                                                                                                                        var330
                                                                                                                                                                    )) ? 1 : 0);







                                                                                                                                                                    if (var48
                                                                                                                                                                        != (
                                                                                                                                                                            613839042
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 615745041
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1746;
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 773987458
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        Minecraft var49 = mc;
                                                                                                                                                                        EntityPlayerSP var50 = var49.thePlayer;
                                                                                                                                                                        var50.swingItem();
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 1436770816
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1745;
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 194994098
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        BlockPos var51 = var14;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 156868496
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1770;
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 1332083297
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        int var52 = var51.getX();
                                                                                                                                                                        double var53 = var52;
                                                                                                                                                                        double var254 = 0.5;
                                                                                                                                                                        double var55 = var53
                                                                                                                                                                            + var254;
                                                                                                                                                                        Minecraft var256 = mc;
                                                                                                                                                                        EntityPlayerSP var257 = var256.thePlayer;
                                                                                                                                                                        double var258 = var257.posX;
                                                                                                                                                                        double var57 = var55
                                                                                                                                                                            - var258;
                                                                                                                                                                        BlockPos var260 = var14;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 1920355482
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1758;
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 495448606
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        int var261 = var260.getY();
                                                                                                                                                                        double var262 = var261;
                                                                                                                                                                        double var300 = 0.5;
                                                                                                                                                                        double var264 = var262
                                                                                                                                                                            + var300;
                                                                                                                                                                        Minecraft var302 = mc;
                                                                                                                                                                        EntityPlayerSP var303 = var302.thePlayer;
                                                                                                                                                                        double var304 = var303.posY;
                                                                                                                                                                        Minecraft var331 = mc;
                                                                                                                                                                        EntityPlayerSP var332 = var331.thePlayer;
                                                                                                                                                                        float var333 = var332.getEyeHeight();
                                                                                                                                                                        double var334 = var333;
                                                                                                                                                                        double var306 = var304
                                                                                                                                                                            + var334;
                                                                                                                                                                        double var266 = var264
                                                                                                                                                                            - var306;
                                                                                                                                                                        BlockPos var308 = var14;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != -1639326614
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1955;
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 830065050
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        int var309 = var308.getZ();
                                                                                                                                                                        double var310 = var309;
                                                                                                                                                                        double var336 = 0.5;
                                                                                                                                                                        double var312 = var310
                                                                                                                                                                            + var336;
                                                                                                                                                                        Minecraft var338 = mc;
                                                                                                                                                                        EntityPlayerSP var339 = var338.thePlayer;
                                                                                                                                                                        double var340 = var339.posZ;
                                                                                                                                                                        double var314 = var312
                                                                                                                                                                            - var340;
                                                                                                                                                                        Minecraft var342 = mc;
                                                                                                                                                                        EntityPlayerSP var343 = var342.thePlayer;
                                                                                                                                                                        float var344 = var343.rotationYaw;
                                                                                                                                                                        Minecraft var345 = mc;
                                                                                                                                                                        EntityPlayerSP var346 = var345.thePlayer;
                                                                                                                                                                        float var347 = var346.rotationPitch;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 361205947
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            do {
                                                                                                                                                                                while (
                                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                            var388
                                                                                                                                                                                        )
                                                                                                                                                                                        != 361205947
                                                                                                                                                                                ) {
                                                                                                                                                                                }
                                                                                                                                                                            } while (
                                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var388
                                                                                                                                                                                    )
                                                                                                                                                                                    != (
                                                                                                                                                                                        1456653912
                                                                                                                                                                                            ^ var388
                                                                                                                                                                                    )
                                                                                                                                                                            );

                                                                                                                                                                            int var433 = 1099035128
                                                                                                                                                                                ^ var388;
                                                                                                                                                                            throw new IOException(
                                                                                                                                                                                "double"
                                                                                                                                                                            );
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 78741361
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        float[] var59 = RotationUtils.getRotationsTo(
                                                                                                                                                                            var57,
                                                                                                                                                                            var266,
                                                                                                                                                                            var314,
                                                                                                                                                                            var344,
                                                                                                                                                                            var347
                                                                                                                                                                        );
                                                                                                                                                                        float[] var15 = var59;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 806120243
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1756;
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 1844679279
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        Location var60 = par0;
                                                                                                                                                                        float[] var212 = var15;
                                                                                                                                                                        byte var268 = (byte)(
                                                                                                                                                                            200417033
                                                                                                                                                                                ^ var388
                                                                                                                                                                        );
                                                                                                                                                                        float var213 = var212[var268];
                                                                                                                                                                        float[] var269 = var15;
                                                                                                                                                                        byte var285 = (byte)(
                                                                                                                                                                            200417032
                                                                                                                                                                                ^ var388
                                                                                                                                                                        );
                                                                                                                                                                        float var270 = var269[var285];
                                                                                                                                                                        var60.setRotations(
                                                                                                                                                                            var213,
                                                                                                                                                                            var270
                                                                                                                                                                        );
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 1603336264
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            do {
                                                                                                                                                                                while (
                                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                            var388
                                                                                                                                                                                        )
                                                                                                                                                                                        != 1603336264
                                                                                                                                                                                ) {
                                                                                                                                                                                }
                                                                                                                                                                            } while (
                                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var388
                                                                                                                                                                                    )
                                                                                                                                                                                    != (
                                                                                                                                                                                        743192562
                                                                                                                                                                                            ^ var388
                                                                                                                                                                                    )
                                                                                                                                                                            );

                                                                                                                                                                            int var432 = 864937751
                                                                                                                                                                                ^ var388;
                                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                                "double"
                                                                                                                                                                            );
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 1881824851
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        Minecraft var61 = mc;
                                                                                                                                                                        EntityPlayerSP var62 = var61.thePlayer;
                                                                                                                                                                        Minecraft var214 = mc;
                                                                                                                                                                        EntityPlayerSP var215 = var214.thePlayer;
                                                                                                                                                                        float[] var271 = var15;
                                                                                                                                                                        byte var286 = (byte)(
                                                                                                                                                                            2077770074
                                                                                                                                                                                ^ var388
                                                                                                                                                                        );
                                                                                                                                                                        float var272 = var271[var286];
                                                                                                                                                                        var215.renderYawOffset = var272;
                                                                                                                                                                        var62.rotationYawHead = var272;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != -557708589
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1770;
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 2057954476
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        Minecraft var63 = mc;
                                                                                                                                                                        EntityPlayerSP var64 = var63.thePlayer;
                                                                                                                                                                        float[] var216 = var15;
                                                                                                                                                                        byte var273 = (byte)(
                                                                                                                                                                            24225271
                                                                                                                                                                                ^ var388
                                                                                                                                                                        );
                                                                                                                                                                        float var217 = var216[var273];
                                                                                                                                                                        var64.rotationPitchHead = var217;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 193802160
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1746;
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 1430613683
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        ChestStealer var65 = this;
                                                                                                                                                                        List var66 = var65.f1335;
                                                                                                                                                                        BlockPos var218 = var14;
                                                                                                                                                                        boolean var67 = var66.add(
                                                                                                                                                                            var218
                                                                                                                                                                        );
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != -1582933462
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1758;
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 981410572
                                                                                                                                                                            ^ var388;
                                                                                                                                                                    } else {
                                                                                                                                                                        var388 = m1116(
                                                                                                                                                                            var388,
                                                                                                                                                                            1256036491
                                                                                                                                                                        );
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    label1631:
                                                                                                                                                                    while (true) {
                                                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                            var388
                                                                                                                                                                        )) {
                                                                                                                                                                            case 227364519:
                                                                                                                                                                                var388 ^= 1905207138;
                                                                                                                                                                                break label1631;
                                                                                                                                                                            case 267301236:
                                                                                                                                                                                break;
                                                                                                                                                                            case 558827450:
                                                                                                                                                                            default:
                                                                                                                                                                                break label1771;
                                                                                                                                                                            case 1058276599:
                                                                                                                                                                                break label1631;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            var13 += 1850468424
                                                                                                                                                                ^ var388;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 1918845515
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1752;
                                                                                                                                                            }

                                                                                                                                                            var388 = m1116(
                                                                                                                                                                var388,
                                                                                                                                                                1553769166
                                                                                                                                                            );

                                                                                                                                                            try {
                                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 42013362
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    throw null;
                                                                                                                                                                }

                                                                                                                                                                throw new IllegalAccessException();
                                                                                                                                                            } catch (IllegalAccessException var376) {
                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                    var388
                                                                                                                                                                )) {
                                                                                                                                                                    case -1766173639:
                                                                                                                                                                        var388 = m1116(
                                                                                                                                                                            var388,
                                                                                                                                                                            2139909796
                                                                                                                                                                        );
                                                                                                                                                                        break;
                                                                                                                                                                    case -1099170623:
                                                                                                                                                                        var388 = 2056543163
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        break;
                                                                                                                                                                    default:
                                                                                                                                                                        throw new IOException(
                                                                                                                                                                            "Error in hash"
                                                                                                                                                                        );
                                                                                                                                                                }

                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 1792614682
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1746;
                                                                                                                                                                }

                                                                                                                                                                var388 = m1116(
                                                                                                                                                                    var388,
                                                                                                                                                                    1225024898
                                                                                                                                                                );
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            Minecraft var68 = mc;
                                                                                                                                            EntityPlayerSP var69 = var68.thePlayer;
                                                                                                                                            Container var70 = var69.openContainer;
                                                                                                                                            byte var71 = (byte)((var70 instanceof ContainerChest) ? 1 : 0);
                                                                                                                                            if (var71
                                                                                                                                                == (
                                                                                                                                                    91806862
                                                                                                                                                        ^ var388
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    == 734454896
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var388 = 1109579743
                                                                                                                                                        ^ var388;
                                                                                                                                                    ChestStealer var72 = this;
                                                                                                                                                    byte var73 = (byte)((var72.f1337) ? 1 : 0);
                                                                                                                                                    if (var73
                                                                                                                                                        == (
                                                                                                                                                            1197083473
                                                                                                                                                                ^ var388
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var388 = m1116(
                                                                                                                                                            var388,
                                                                                                                                                            1070710140
                                                                                                                                                        );
                                                                                                                                                        ChestStealer var74 = this;
                                                                                                                                                        byte var219 = (byte)(
                                                                                                                                                            2022422060
                                                                                                                                                                ^ var388
                                                                                                                                                        );
                                                                                                                                                        var74.f1337 = (var219 != 0);
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != -1000492693
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1953;
                                                                                                                                                        }

                                                                                                                                                        var388 = 1412301412
                                                                                                                                                            ^ var388;
                                                                                                                                                        ChestStealer var75 = this;
                                                                                                                                                        long var220 = 0L;
                                                                                                                                                        var75.f1338 = var220;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            == 1697489481
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var388 = 821891072
                                                                                                                                                                ^ var388;
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                        break label1764;
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        == 986733194
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var388 = 1081262935
                                                                                                                                                            ^ var388;
                                                                                                                                                        return;
                                                                                                                                                    }
                                                                                                                                                    break label1763;
                                                                                                                                                }
                                                                                                                                                break label1754;
                                                                                                                                            }

                                                                                                                                            var388 = 131996048
                                                                                                                                                ^ var388;
                                                                                                                                            Minecraft var76 = mc;
                                                                                                                                            EntityPlayerSP var77 = var76.thePlayer;
                                                                                                                                            Container var78 = var77.openContainer;
                                                                                                                                            ContainerChest var79 = (ContainerChest)var78;
                                                                                                                                            ContainerChest var351 = var79;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var388
                                                                                                                                                )
                                                                                                                                                != 355870960
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                do {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != 355870960
                                                                                                                                                    ) {
                                                                                                                                                    }
                                                                                                                                                } while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != (
                                                                                                                                                            1842175413
                                                                                                                                                                ^ var388
                                                                                                                                                        )
                                                                                                                                                );

                                                                                                                                                int var547 = 453131379
                                                                                                                                                    ^ var388;
                                                                                                                                                throw new IOException(
                                                                                                                                                    "double"
                                                                                                                                                );
                                                                                                                                            }

                                                                                                                                            var388 = 652610793
                                                                                                                                                ^ var388;
                                                                                                                                            ContainerChest var80 = var351;
                                                                                                                                            IInventory var81 = var80.getLowerChestInventory();
                                                                                                                                            IInventory var352 = var81;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var388
                                                                                                                                                )
                                                                                                                                                != 570838969
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                while (true) {
                                                                                                                                                    while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != -490397112
                                                                                                                                                    ) {
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            95807266
                                                                                                                                                                ^ var388
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        int var545 = 222424229
                                                                                                                                                            ^ var388;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == 570838969
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    344125276
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var545 = 913749937
                                                                                                                                                                ^ var388;
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            var388 = 1850099459
                                                                                                                                                ^ var388;
                                                                                                                                            BooleanSetting var82 = titleCheck;
                                                                                                                                            byte var83 = (byte)((var82.isEnabled()) ? 1 : 0);
                                                                                                                                            if (var83
                                                                                                                                                != (
                                                                                                                                                    1241943796
                                                                                                                                                        ^ var388
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != 1345615778
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1746;
                                                                                                                                                }

                                                                                                                                                var388 = 113312584
                                                                                                                                                    ^ var388;
                                                                                                                                                IInventory var84 = var352;
                                                                                                                                                byte var85 = (byte)((var84 instanceof ContainerLocalMenu) ? 1 : 0);
                                                                                                                                                if (var85
                                                                                                                                                    == (
                                                                                                                                                        1288146364
                                                                                                                                                            ^ var388
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var388 = m1116(
                                                                                                                                                        var388,
                                                                                                                                                        1867468028
                                                                                                                                                    );
                                                                                                                                                    return;
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != 1715236322
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1756;
                                                                                                                                                }

                                                                                                                                                var388 = 1437196501
                                                                                                                                                    ^ var388;
                                                                                                                                                IInventory var86 = var352;
                                                                                                                                                ContainerLocalMenu var87 = (ContainerLocalMenu)var86;
                                                                                                                                                byte var88 = (byte)((var87.realChest) ? 1 : 0);
                                                                                                                                                if (var88
                                                                                                                                                    == (
                                                                                                                                                        426667369
                                                                                                                                                            ^ var388
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != -881628344
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != -881628344
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    741045008
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var445 = 2043414085
                                                                                                                                                            ^ var388;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var388 = 988195881
                                                                                                                                                        ^ var388;
                                                                                                                                                    return;
                                                                                                                                                }

                                                                                                                                                var388 = m1116(
                                                                                                                                                    var388,
                                                                                                                                                    2068824418
                                                                                                                                                );
                                                                                                                                            } else {
                                                                                                                                                var388 = 673653503
                                                                                                                                                    ^ var388;
                                                                                                                                            }

                                                                                                                                            ArrayList var89 = new ArrayList();
                                                                                                                                            ArrayList var353 = var89;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var388
                                                                                                                                                )
                                                                                                                                                != 286089307
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1955;
                                                                                                                                            }

                                                                                                                                            var388 = 1795316011
                                                                                                                                                ^ var388;
                                                                                                                                            byte var90 = (byte)(
                                                                                                                                                153351456
                                                                                                                                                    ^ var388
                                                                                                                                            );
                                                                                                                                            int var354 = var90;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var388
                                                                                                                                                )
                                                                                                                                                != 1226811648
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1954;
                                                                                                                                            }

                                                                                                                                            var388 = 284791079
                                                                                                                                                ^ var388;

                                                                                                                                            label1674:
                                                                                                                                            while (true) {
                                                                                                                                                int var91 = var354;
                                                                                                                                                IInventory var222 = var352;
                                                                                                                                                int var223 = var222.getSizeInventory();
                                                                                                                                                if (var91
                                                                                                                                                    >= var223
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var388 ^= 826499773;
                                                                                                                                                    ChestStealer var97 = this;
                                                                                                                                                    byte var98 = (byte)((var97.f1337) ? 1 : 0);
                                                                                                                                                    long var355;
                                                                                                                                                    if (var98
                                                                                                                                                        != (
                                                                                                                                                            681117370
                                                                                                                                                                ^ var388
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != 1153971665
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1759;
                                                                                                                                                        }

                                                                                                                                                        var388 = 415188789
                                                                                                                                                            ^ var388;
                                                                                                                                                        ChestStealer var99 = this;
                                                                                                                                                        NumberSetting var100 = var99.f1328;
                                                                                                                                                        Double var101 = var100.getValue();
                                                                                                                                                        long var102 = var101.longValue();
                                                                                                                                                        var355 = var102;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != -2127426439
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break;
                                                                                                                                                        }

                                                                                                                                                        var388 = 427187972
                                                                                                                                                            ^ var388;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != 1249965145
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            do {
                                                                                                                                                                while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != 1249965145
                                                                                                                                                                ) {
                                                                                                                                                                }
                                                                                                                                                            } while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != (
                                                                                                                                                                        641723611
                                                                                                                                                                            ^ var388
                                                                                                                                                                    )
                                                                                                                                                            );

                                                                                                                                                            int var453 = 331179008
                                                                                                                                                                ^ var388;
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }

                                                                                                                                                        var388 = 1500573073
                                                                                                                                                            ^ var388;

                                                                                                                                                        try {
                                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 155166498
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                throw null;
                                                                                                                                                            }

                                                                                                                                                            throw new IllegalAccessException();
                                                                                                                                                        } catch (IllegalAccessException var368) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var388
                                                                                                                                                            )) {
                                                                                                                                                                case -2130208557:
                                                                                                                                                                    var388 = 1452065998
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    break;
                                                                                                                                                                case -335142663:
                                                                                                                                                                    var388 = 455930827
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    break;
                                                                                                                                                                default:
                                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 895598241
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                do {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 895598241
                                                                                                                                                                    ) {
                                                                                                                                                                    }
                                                                                                                                                                } while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != (
                                                                                                                                                                            300945534
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                );

                                                                                                                                                                int var452 = 1262843108
                                                                                                                                                                    ^ var388;
                                                                                                                                                                throw new IOException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }
                                                                                                                                                        }

                                                                                                                                                        label1618:
                                                                                                                                                        while (true) {
                                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                var388
                                                                                                                                                            )) {
                                                                                                                                                                case 183339654:
                                                                                                                                                                    var388 ^= 1060672089;
                                                                                                                                                                case 704540942:
                                                                                                                                                                    break label1618;
                                                                                                                                                                case 1129276966:
                                                                                                                                                                default:
                                                                                                                                                                    while (true) {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var388
                                                                                                                                                                                )
                                                                                                                                                                                != 2091703016
                                                                                                                                                                        ) {
                                                                                                                                                                        }

                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            == (
                                                                                                                                                                                1665169549
                                                                                                                                                                                    ^ var388
                                                                                                                                                                            )
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            int var450 = 1596457225
                                                                                                                                                                                ^ var388;
                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var388
                                                                                                                                                                                    )
                                                                                                                                                                                    == -84562120
                                                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var388
                                                                                                                                                                                    )
                                                                                                                                                                                    == (
                                                                                                                                                                                        717803658
                                                                                                                                                                                            ^ var388
                                                                                                                                                                                    )
                                                                                                                                                                                )
                                                                                                                                                                             {
                                                                                                                                                                                var450 = 2017488863
                                                                                                                                                                                    ^ var388;
                                                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                                                    "double"
                                                                                                                                                                                );
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                case 1173849402:
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        var388 = m1116(
                                                                                                                                                            var388,
                                                                                                                                                            798466860
                                                                                                                                                        );
                                                                                                                                                        ArrayList var185 = var353;
                                                                                                                                                        byte var186 = (byte)((var185.isEmpty()) ? 1 : 0);
                                                                                                                                                        if (var186
                                                                                                                                                            != (
                                                                                                                                                                118400406
                                                                                                                                                                    ^ var388
                                                                                                                                                            )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 947203248
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1764;
                                                                                                                                                            }

                                                                                                                                                            var388 = 737025699
                                                                                                                                                                ^ var388;
                                                                                                                                                            ChestStealer var197 = this;
                                                                                                                                                            NumberSetting var198 = var197.f1329;
                                                                                                                                                            Double var199 = var198.getValue();
                                                                                                                                                            long var200 = var199.longValue();
                                                                                                                                                            var355 = var200;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 1728436649
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1743;
                                                                                                                                                            }

                                                                                                                                                            var388 = 455304443
                                                                                                                                                                ^ var388;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != -1105265039
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1932;
                                                                                                                                                            }

                                                                                                                                                            var388 = m1116(
                                                                                                                                                                var388,
                                                                                                                                                                430945045
                                                                                                                                                            );

                                                                                                                                                            try {
                                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 166870148
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    throw null;
                                                                                                                                                                }

                                                                                                                                                                throw new IllegalAccessException();
                                                                                                                                                            } catch (IllegalAccessException var367) {
                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                    var388
                                                                                                                                                                )) {
                                                                                                                                                                    case 907309971:
                                                                                                                                                                        var388 = 582238897
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        break;
                                                                                                                                                                    case 1935894233:
                                                                                                                                                                        var388 = 1780129816
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        break;
                                                                                                                                                                    default:
                                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                                            "Error in hash"
                                                                                                                                                                        );
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 599156250
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1932;
                                                                                                                                                            }

                                                                                                                                                            var388 = m1116(
                                                                                                                                                                var388,
                                                                                                                                                                1575119182
                                                                                                                                                            );
                                                                                                                                                        } else {
                                                                                                                                                            var388 = m1116(
                                                                                                                                                                var388,
                                                                                                                                                                1008105977
                                                                                                                                                            );
                                                                                                                                                            ChestStealer var187 = this;
                                                                                                                                                            long var188 = var187.f1338;
                                                                                                                                                            long var281 = 0L;
                                                                                                                                                            long var562;
                                                                                                                                                            int var190 = (
                                                                                                                                                                        var562 = var188
                                                                                                                                                                            - var281
                                                                                                                                                                    )
                                                                                                                                                                    == 0L
                                                                                                                                                                ? 0
                                                                                                                                                                : (
                                                                                                                                                                    var562
                                                                                                                                                                            < 0L
                                                                                                                                                                        ? -1
                                                                                                                                                                        : 1
                                                                                                                                                                );
                                                                                                                                                            long var195;
                                                                                                                                                            if (var190
                                                                                                                                                                > (
                                                                                                                                                                    991485039
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != -658054279
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1763;
                                                                                                                                                                }

                                                                                                                                                                var388 = 1531839346
                                                                                                                                                                    ^ var388;
                                                                                                                                                                ChestStealer var191 = this;
                                                                                                                                                                var195 = var191.f1338;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 45545707
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1744;
                                                                                                                                                                }

                                                                                                                                                                var388 = 1471452196
                                                                                                                                                                    ^ var388;

                                                                                                                                                                try {
                                                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != 205932124
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }

                                                                                                                                                                    throw new IOException();
                                                                                                                                                                } catch (IOException var366) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                        var388
                                                                                                                                                                    )) {
                                                                                                                                                                        case -1089316407:
                                                                                                                                                                            var388 = m1116(
                                                                                                                                                                                var388,
                                                                                                                                                                                1464049888
                                                                                                                                                                            );
                                                                                                                                                                            break;
                                                                                                                                                                        case 2070177280:
                                                                                                                                                                            var388 = 1875732249
                                                                                                                                                                                ^ var388;
                                                                                                                                                                            break;
                                                                                                                                                                        default:
                                                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                                                "Error in hash"
                                                                                                                                                                            );
                                                                                                                                                                    }
                                                                                                                                                                }

                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 84893387
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1746;
                                                                                                                                                                }

                                                                                                                                                                var388 = 623010249
                                                                                                                                                                    ^ var388;
                                                                                                                                                            } else {
                                                                                                                                                                var388 = m1116(
                                                                                                                                                                    var388,
                                                                                                                                                                    1182974101
                                                                                                                                                                );
                                                                                                                                                                ChestStealer var192 = this;
                                                                                                                                                                NumberSetting var193 = var192.f1327;
                                                                                                                                                                Double var194 = var193.getValue();
                                                                                                                                                                var195 = var194.longValue();
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != -321853485
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1828;
                                                                                                                                                                }

                                                                                                                                                                var388 = 941201130
                                                                                                                                                                    ^ var388;
                                                                                                                                                            }

                                                                                                                                                            var355 = var195;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 740053122
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1743;
                                                                                                                                                            }

                                                                                                                                                            var388 = 1545023389
                                                                                                                                                                ^ var388;
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    ChestStealer var104 = this;
                                                                                                                                                    TimerUtil var105 = var104.f1336;
                                                                                                                                                    long var227 = var355;
                                                                                                                                                    byte var106 = (byte)((var105.hasTimeElapsed(
                                                                                                                                                        var227
                                                                                                                                                    )) ? 1 : 0);


                                                                                                                                                    if (var106
                                                                                                                                                        == (
                                                                                                                                                            429172109
                                                                                                                                                                ^ var388
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            == -861590424
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var388 = 282371494
                                                                                                                                                                ^ var388;
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                        break label1746;
                                                                                                                                                    }

                                                                                                                                                    label1610:
                                                                                                                                                    while (true) {
                                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var388
                                                                                                                                                        )) {
                                                                                                                                                            case 26220885:
                                                                                                                                                                var388 ^= 1512188902;
                                                                                                                                                            case 140322554:
                                                                                                                                                                break label1610;
                                                                                                                                                            case 1612865154:
                                                                                                                                                                break;
                                                                                                                                                            case 1712648200:
                                                                                                                                                            default:
                                                                                                                                                                break label1744;
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    ChestStealer var107 = this;
                                                                                                                                                    TimerUtil var108 = var107.f1336;
                                                                                                                                                    var108.reset();
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != 498365274
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        while (true) {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 498365274
                                                                                                                                                            ) {
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    1500666659
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                int var516 = 1383586218
                                                                                                                                                                    ^ var388;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == -1004497366
                                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == (
                                                                                                                                                                            1434751581
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    var516 = 1252958275
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var388 = 2007048096
                                                                                                                                                        ^ var388;
                                                                                                                                                    ArrayList var109 = var353;
                                                                                                                                                    byte var110 = (byte)((var109.isEmpty()) ? 1 : 0);
                                                                                                                                                    if (var110
                                                                                                                                                        != (
                                                                                                                                                            873959883
                                                                                                                                                                ^ var388
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != -1598255527
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            do {
                                                                                                                                                                while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != -1598255527
                                                                                                                                                                ) {
                                                                                                                                                                }
                                                                                                                                                            } while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != (
                                                                                                                                                                        533456490
                                                                                                                                                                            ^ var388
                                                                                                                                                                    )
                                                                                                                                                            );

                                                                                                                                                            int var515 = 289205495
                                                                                                                                                                ^ var388;
                                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                                "double"
                                                                                                                                                            );
                                                                                                                                                        }

                                                                                                                                                        var388 = 1706042670
                                                                                                                                                            ^ var388;
                                                                                                                                                        ChestStealer var177 = this;
                                                                                                                                                        BooleanSetting var178 = var177.f1331;
                                                                                                                                                        byte var179 = (byte)((var178.isEnabled()) ? 1 : 0);
                                                                                                                                                        if (var179
                                                                                                                                                            != (
                                                                                                                                                                1369945317
                                                                                                                                                                    ^ var388
                                                                                                                                                            )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != -1925339350
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                do {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != -1925339350
                                                                                                                                                                    ) {
                                                                                                                                                                    }
                                                                                                                                                                } while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != (
                                                                                                                                                                            915583439
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                );

                                                                                                                                                                int var506 = 1970681443
                                                                                                                                                                    ^ var388;
                                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }

                                                                                                                                                            var388 = 229363947
                                                                                                                                                                ^ var388;
                                                                                                                                                            byte var180 = (byte)(
                                                                                                                                                                1544315918
                                                                                                                                                                    ^ var388
                                                                                                                                                            );
                                                                                                                                                            stealing = (var180 != 0);
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != -530374542
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1746;
                                                                                                                                                            }

                                                                                                                                                            var388 = 1545181572
                                                                                                                                                                ^ var388;
                                                                                                                                                            Minecraft var181 = mc;
                                                                                                                                                            EntityPlayerSP var182 = var181.thePlayer;
                                                                                                                                                            var182.closeScreen();
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 11529296
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1760;
                                                                                                                                                            }

                                                                                                                                                            var388 = 1283545964
                                                                                                                                                                ^ var388;
                                                                                                                                                        } else {
                                                                                                                                                            var388 = m1116(
                                                                                                                                                                var388,
                                                                                                                                                                489886211
                                                                                                                                                            );
                                                                                                                                                        }

                                                                                                                                                        ChestStealer var183 = this;
                                                                                                                                                        byte var244 = (byte)(
                                                                                                                                                            1284810471
                                                                                                                                                                ^ var388
                                                                                                                                                        );
                                                                                                                                                        var183.f1337 = (var244 != 0);
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            == 1688549170
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var388 = 1175181991
                                                                                                                                                                ^ var388;
                                                                                                                                                            ChestStealer var184 = this;
                                                                                                                                                            long var245 = 0L;
                                                                                                                                                            var184.f1338 = var245;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == 1425793544
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                var388 = 989359492
                                                                                                                                                                    ^ var388;
                                                                                                                                                                return;
                                                                                                                                                            }
                                                                                                                                                            break label1760;
                                                                                                                                                        }
                                                                                                                                                        break label1757;
                                                                                                                                                    }

                                                                                                                                                    var388 = 857939399
                                                                                                                                                        ^ var388;
                                                                                                                                                    ChestStealer var111 = this;
                                                                                                                                                    byte var229 = (byte)(
                                                                                                                                                        120884236
                                                                                                                                                            ^ var388
                                                                                                                                                    );
                                                                                                                                                    var111.f1337 = (var229 != 0);
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != 967073888
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1745;
                                                                                                                                                    }

                                                                                                                                                    var388 = 76276129
                                                                                                                                                        ^ var388;
                                                                                                                                                    byte var112 = (byte)(
                                                                                                                                                        62877100
                                                                                                                                                            ^ var388
                                                                                                                                                    );
                                                                                                                                                    stealing = (var112 != 0);
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != 503016808
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 503016808
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1279058487
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var502 = 1291752466
                                                                                                                                                            ^ var388;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var388 = 784891464
                                                                                                                                                        ^ var388;
                                                                                                                                                    byte var113 = (byte)(
                                                                                                                                                        -762778598
                                                                                                                                                            ^ var388
                                                                                                                                                    );
                                                                                                                                                    int var358 = var113;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != 1807261481
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 1807261481
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    279381656
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var501 = 938335496
                                                                                                                                                            ^ var388;
                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var388 = 406928596
                                                                                                                                                        ^ var388;
                                                                                                                                                    double var114 = Double.NEGATIVE_INFINITY;
                                                                                                                                                    double var16 = var114;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != -1447986807
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1746;
                                                                                                                                                    }

                                                                                                                                                    var388 = 2076949090
                                                                                                                                                        ^ var388;
                                                                                                                                                    ArrayList var116 = var353;
                                                                                                                                                    Iterator var117 = var116.iterator();
                                                                                                                                                    Iterator var18 = var117;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != 2011998874
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        while (true) {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != -434785464
                                                                                                                                                            ) {
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    947352040
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                int var499 = 1626350460
                                                                                                                                                                    ^ var388;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == 2011998874
                                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == (
                                                                                                                                                                            1065554460
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    var499 = 1521911825
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var388 = 1820149378
                                                                                                                                                        ^ var388;

                                                                                                                                                    label1603:
                                                                                                                                                    while (true) {
                                                                                                                                                        Iterator var118 = var18;
                                                                                                                                                        byte var119 = (byte)((var118.hasNext()) ? 1 : 0);
                                                                                                                                                        if (var119
                                                                                                                                                            == (
                                                                                                                                                                578868177
                                                                                                                                                                    ^ var388
                                                                                                                                                            )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            label1554:
                                                                                                                                                            while (true) {
                                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var388
                                                                                                                                                                )) {
                                                                                                                                                                    case 47823076:
                                                                                                                                                                        var388 ^= 1196804200;
                                                                                                                                                                    case 191224748:
                                                                                                                                                                        break label1554;
                                                                                                                                                                    case 842412100:
                                                                                                                                                                    default:
                                                                                                                                                                        break label1747;
                                                                                                                                                                    case 1734802617:
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            int var120 = var358;
                                                                                                                                                            byte var230 = (byte)(
                                                                                                                                                                -1708465082
                                                                                                                                                                    ^ var388
                                                                                                                                                            );
                                                                                                                                                            if (var120
                                                                                                                                                                != var230
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 782818763
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    do {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var388
                                                                                                                                                                                )
                                                                                                                                                                                != 782818763
                                                                                                                                                                        ) {
                                                                                                                                                                        }
                                                                                                                                                                    } while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != (
                                                                                                                                                                                730302849
                                                                                                                                                                                    ^ var388
                                                                                                                                                                            )
                                                                                                                                                                    );

                                                                                                                                                                    int var492 = 1283932473
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }

                                                                                                                                                                var388 = 183247615
                                                                                                                                                                    ^ var388;
                                                                                                                                                                ChestStealer var121 = this;
                                                                                                                                                                byte var122 = (byte)((var121.m1107()) ? 1 : 0);
                                                                                                                                                                if (var122
                                                                                                                                                                    == (
                                                                                                                                                                        1866021190
                                                                                                                                                                            ^ var388
                                                                                                                                                                    )
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    var388 = 1442173426
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    Minecraft var123 = mc;
                                                                                                                                                                    PlayerControllerMP var124 = var123.playerController;
                                                                                                                                                                    ContainerChest var231 = var351;
                                                                                                                                                                    int var232 = var231.windowId;
                                                                                                                                                                    int var274 = var358;
                                                                                                                                                                    byte var287 = (byte)(
                                                                                                                                                                        986507444
                                                                                                                                                                            ^ var388
                                                                                                                                                                    );
                                                                                                                                                                    byte var316 = (byte)(
                                                                                                                                                                        986507445
                                                                                                                                                                            ^ var388
                                                                                                                                                                    );
                                                                                                                                                                    Minecraft var320 = mc;
                                                                                                                                                                    EntityPlayerSP var321 = var320.thePlayer;
                                                                                                                                                                    ItemStack var125 = var124.windowClick(
                                                                                                                                                                        var232,
                                                                                                                                                                        var274,
                                                                                                                                                                        var287,
                                                                                                                                                                        var316,
                                                                                                                                                                        var321
                                                                                                                                                                    );
                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != -697875039
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        break label1752;
                                                                                                                                                                    }

                                                                                                                                                                    var388 = 1659067070
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    ChestStealer var126 = this;
                                                                                                                                                                    NumberSetting var127 = var126.f1327;
                                                                                                                                                                    Double var128 = var127.getValue();
                                                                                                                                                                    long var129 = var128.longValue();
                                                                                                                                                                    var359 = var129;
                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != -1048735662
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        break label1753;
                                                                                                                                                                    }

                                                                                                                                                                    var388 = 1597073510
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    ChestStealer var131 = this;
                                                                                                                                                                    NumberSetting var132 = var131.f1330;
                                                                                                                                                                    Double var133 = var132.getValue();
                                                                                                                                                                    float var134 = var133.floatValue();
                                                                                                                                                                    float var233 = 0.0F;
                                                                                                                                                                    float var563;
                                                                                                                                                                    int var135 = (
                                                                                                                                                                                var563 = var134
                                                                                                                                                                                    - var233
                                                                                                                                                                            )
                                                                                                                                                                            == 0.0F
                                                                                                                                                                        ? 0
                                                                                                                                                                        : (
                                                                                                                                                                            var563
                                                                                                                                                                                    < 0.0F
                                                                                                                                                                                ? -1
                                                                                                                                                                                : 1
                                                                                                                                                                        );
                                                                                                                                                                    if (var135
                                                                                                                                                                        <= (
                                                                                                                                                                            119462508
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        var388 = 1036213209
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        break label1751;
                                                                                                                                                                    }

                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != 955700064
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        do {
                                                                                                                                                                            while (
                                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var388
                                                                                                                                                                                    )
                                                                                                                                                                                    != 955700064
                                                                                                                                                                            ) {
                                                                                                                                                                            }
                                                                                                                                                                        } while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var388
                                                                                                                                                                                )
                                                                                                                                                                                != (
                                                                                                                                                                                    1625654778
                                                                                                                                                                                        ^ var388
                                                                                                                                                                                )
                                                                                                                                                                        );

                                                                                                                                                                        int var487 = 823151954
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                                            "double"
                                                                                                                                                                        );
                                                                                                                                                                    }

                                                                                                                                                                    var388 = 758426510
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    ChestStealer var136 = this;
                                                                                                                                                                    NumberSetting var137 = var136.f1330;
                                                                                                                                                                    Double var138 = var137.getValue();
                                                                                                                                                                    float var139 = var138.floatValue();
                                                                                                                                                                    float var20 = var139;
                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == 1364430609
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        var388 = 686108804
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        ThreadLocalRandom var140 = ThreadLocalRandom.current();
                                                                                                                                                                        float var234 = var20;
                                                                                                                                                                        double var235 = var234;
                                                                                                                                                                        float var288 = var20;
                                                                                                                                                                        double var289 = var288;
                                                                                                                                                                        double var141 = var140.nextDouble(
                                                                                                                                                                            var235,
                                                                                                                                                                            var289
                                                                                                                                                                        );
                                                                                                                                                                        float var143 = (float)var141;
                                                                                                                                                                        float var21 = var143;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 377097008
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1755;
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 2056361525
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        long var144 = 0L;
                                                                                                                                                                        long var275 = var359;
                                                                                                                                                                        float var317 = var21;
                                                                                                                                                                        long var318 = (long)var317;
                                                                                                                                                                        long var277 = var275
                                                                                                                                                                            + var318;
                                                                                                                                                                        long var146 = Math.max(
                                                                                                                                                                            var144,
                                                                                                                                                                            var277
                                                                                                                                                                        );
                                                                                                                                                                        var359 = var146;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != -1024017765
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            break label1756;
                                                                                                                                                                        }

                                                                                                                                                                        var388 = 1115903718
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        break label1751;
                                                                                                                                                                    }
                                                                                                                                                                    break label1955;
                                                                                                                                                                }

                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 2043267635
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1757;
                                                                                                                                                                }

                                                                                                                                                                var388 = 1781342239
                                                                                                                                                                    ^ var388;
                                                                                                                                                            } else {
                                                                                                                                                                var388 = m1116(
                                                                                                                                                                    var388,
                                                                                                                                                                    1623261920
                                                                                                                                                                );
                                                                                                                                                            }

                                                                                                                                                            ChestStealer var149 = this;
                                                                                                                                                            BooleanSetting var150 = var149.f1331;
                                                                                                                                                            byte var151 = (byte)((var150.isEnabled()) ? 1 : 0);
                                                                                                                                                            if (var151
                                                                                                                                                                == (
                                                                                                                                                                    85203289
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                var388 = m1116(
                                                                                                                                                                    var388,
                                                                                                                                                                    516955863
                                                                                                                                                                );
                                                                                                                                                                break label1934;
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 681626312
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1933;
                                                                                                                                                            }

                                                                                                                                                            var388 = 981323332
                                                                                                                                                                ^ var388;
                                                                                                                                                            byte var152 = (byte)(
                                                                                                                                                                1063900957
                                                                                                                                                                    ^ var388
                                                                                                                                                            );
                                                                                                                                                            stealing = (var152 != 0);
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != -78726935
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1932;
                                                                                                                                                            }

                                                                                                                                                            var388 = 1322144842
                                                                                                                                                                ^ var388;
                                                                                                                                                            Minecraft var153 = mc;
                                                                                                                                                            EntityPlayerSP var154 = var153.thePlayer;
                                                                                                                                                            var154.closeScreen();
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == -1925440837
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                var388 = 1784906969
                                                                                                                                                                    ^ var388;
                                                                                                                                                                break label1934;
                                                                                                                                                            }
                                                                                                                                                            break label1747;
                                                                                                                                                        }

                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != 335978121
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1756;
                                                                                                                                                        }

                                                                                                                                                        var388 = 389551386
                                                                                                                                                            ^ var388;
                                                                                                                                                        Iterator var156 = var18;
                                                                                                                                                        Object var157 = var156.next();
                                                                                                                                                        Integer var158 = (Integer)var157;
                                                                                                                                                        int var159 = var158;
                                                                                                                                                        int var19 = var159;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != -1379518887
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1758;
                                                                                                                                                        }

                                                                                                                                                        var388 = 925636480
                                                                                                                                                            ^ var388;
                                                                                                                                                        IInventory var160 = var352;
                                                                                                                                                        int var241 = var19;
                                                                                                                                                        ItemStack var161 = var160.getStackInSlot(
                                                                                                                                                            var241
                                                                                                                                                        );
                                                                                                                                                        ItemStack var361 = var161;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != 346458712
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1746;
                                                                                                                                                        }

                                                                                                                                                        var388 = 430459789
                                                                                                                                                            ^ var388;
                                                                                                                                                        ItemStack var162 = var361;
                                                                                                                                                        if (var162
                                                                                                                                                            == null
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != -639314384
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                while (true) {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != -1614838150
                                                                                                                                                                    ) {
                                                                                                                                                                    }

                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == (
                                                                                                                                                                            1733126829
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        int var474 = 85402714
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var388
                                                                                                                                                                                )
                                                                                                                                                                                == -1363868117
                                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var388
                                                                                                                                                                                )
                                                                                                                                                                                == (
                                                                                                                                                                                    12698271
                                                                                                                                                                                        ^ var388
                                                                                                                                                                                )
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            var474 = 1287313583
                                                                                                                                                                                ^ var388;
                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var388
                                                                                                                                                                                    )
                                                                                                                                                                                    == -639314384
                                                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var388
                                                                                                                                                                                    )
                                                                                                                                                                                    == (
                                                                                                                                                                                        604902747
                                                                                                                                                                                            ^ var388
                                                                                                                                                                                    )
                                                                                                                                                                                )
                                                                                                                                                                             {
                                                                                                                                                                                var474 = 266877027
                                                                                                                                                                                    ^ var388;
                                                                                                                                                                                throw new IOException(
                                                                                                                                                                                    "double"
                                                                                                                                                                                );
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            var388 = 1590961008
                                                                                                                                                                ^ var388;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != 793103794
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1762;
                                                                                                                                                            }

                                                                                                                                                            label1448:
                                                                                                                                                            while (true) {
                                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var388
                                                                                                                                                                )) {
                                                                                                                                                                    case 60760935:
                                                                                                                                                                    default:
                                                                                                                                                                        break label1933;
                                                                                                                                                                    case 124953144:
                                                                                                                                                                        var388 ^= 371149177;
                                                                                                                                                                    case 1045079054:
                                                                                                                                                                        break label1448;
                                                                                                                                                                    case 1181451925:
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            try {
                                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 45101414
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    throw null;
                                                                                                                                                                }

                                                                                                                                                                throw new RuntimeException();
                                                                                                                                                            } catch (RuntimeException var372) {
                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                    var388
                                                                                                                                                                )) {
                                                                                                                                                                    case -1614838150:
                                                                                                                                                                        var388 = 1345217276
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        break;
                                                                                                                                                                    case -743445999:
                                                                                                                                                                        var388 = 967602033
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        break;
                                                                                                                                                                    default:
                                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                                            "Error in hash"
                                                                                                                                                                        );
                                                                                                                                                                }

                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 516723096
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1954;
                                                                                                                                                                }

                                                                                                                                                                while (true) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var388
                                                                                                                                                                    )) {
                                                                                                                                                                        case 60553942:
                                                                                                                                                                            var388 ^= 559497698;
                                                                                                                                                                            continue label1603;
                                                                                                                                                                        case 950484376:
                                                                                                                                                                        default:
                                                                                                                                                                            break label1953;
                                                                                                                                                                        case 1767501381:
                                                                                                                                                                            continue label1603;
                                                                                                                                                                        case 1994507533:
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            var388 = m1116(
                                                                                                                                                                var388,
                                                                                                                                                                276291924
                                                                                                                                                            );
                                                                                                                                                            ChestStealer var163 = this;
                                                                                                                                                            BooleanSetting var164 = var163.f1332;
                                                                                                                                                            byte var165 = (byte)((var164.isEnabled()) ? 1 : 0);
                                                                                                                                                            if (var165
                                                                                                                                                                != (
                                                                                                                                                                    189496210
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 1515969680
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1743;
                                                                                                                                                                }

                                                                                                                                                                var388 = 467742075
                                                                                                                                                                    ^ var388;
                                                                                                                                                                ChestStealer var166 = this;
                                                                                                                                                                ItemStack var242 = var361;
                                                                                                                                                                byte var167 = (byte)((var166.m1103(
                                                                                                                                                                    var242
                                                                                                                                                                )) ? 1 : 0);


                                                                                                                                                                if (var167
                                                                                                                                                                    != (
                                                                                                                                                                        279598825
                                                                                                                                                                            ^ var388
                                                                                                                                                                    )
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != -2058176696
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        break label1955;
                                                                                                                                                                    }

                                                                                                                                                                    var388 = 1006511059
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        != 1520675281
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        break label1761;
                                                                                                                                                                    }

                                                                                                                                                                    var388 = m1116(
                                                                                                                                                                        var388,
                                                                                                                                                                        873119965
                                                                                                                                                                    );

                                                                                                                                                                    try {
                                                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 214409009
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            throw null;
                                                                                                                                                                        }

                                                                                                                                                                        throw new RuntimeException();
                                                                                                                                                                    } catch (RuntimeException var370) {
                                                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                            var388
                                                                                                                                                                        )) {
                                                                                                                                                                            case -1363868117:
                                                                                                                                                                                var388 = m1116(
                                                                                                                                                                                    var388,
                                                                                                                                                                                    2107474937
                                                                                                                                                                                );
                                                                                                                                                                                break;
                                                                                                                                                                            case -84562120:
                                                                                                                                                                                var388 = 387290843
                                                                                                                                                                                    ^ var388;
                                                                                                                                                                                break;
                                                                                                                                                                            default:
                                                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                                                    "Error in hash"
                                                                                                                                                                                );
                                                                                                                                                                        }

                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != 1113135584
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            do {
                                                                                                                                                                                while (
                                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                            var388
                                                                                                                                                                                        )
                                                                                                                                                                                        != 1113135584
                                                                                                                                                                                ) {
                                                                                                                                                                                }
                                                                                                                                                                            } while (
                                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var388
                                                                                                                                                                                    )
                                                                                                                                                                                    != (
                                                                                                                                                                                        1779487809
                                                                                                                                                                                            ^ var388
                                                                                                                                                                                    )
                                                                                                                                                                            );

                                                                                                                                                                            int var460 = 1271064456
                                                                                                                                                                                ^ var388;
                                                                                                                                                                            throw new IOException(
                                                                                                                                                                                "double"
                                                                                                                                                                            );
                                                                                                                                                                        }

                                                                                                                                                                        var388 = m1116(
                                                                                                                                                                            var388,
                                                                                                                                                                            718008557
                                                                                                                                                                        );
                                                                                                                                                                        continue;
                                                                                                                                                                    }
                                                                                                                                                                }

                                                                                                                                                                var388 = 1100857516
                                                                                                                                                                    ^ var388;
                                                                                                                                                            } else {
                                                                                                                                                                var388 = 1518136791
                                                                                                                                                                    ^ var388;
                                                                                                                                                            }

                                                                                                                                                            ChestStealer var168 = this;
                                                                                                                                                            ItemStack var243 = var361;
                                                                                                                                                            double var169 = var168.m1104(
                                                                                                                                                                var243
                                                                                                                                                            );
                                                                                                                                                            double var362 = var169;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != -1984122326
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                while (true) {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != -931862319
                                                                                                                                                                    ) {
                                                                                                                                                                    }

                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == (
                                                                                                                                                                            1319274567
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        int var470 = 1216278690
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var388
                                                                                                                                                                                )
                                                                                                                                                                                == -1984122326
                                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var388
                                                                                                                                                                                )
                                                                                                                                                                                == (
                                                                                                                                                                                    452819828
                                                                                                                                                                                        ^ var388
                                                                                                                                                                                )
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            var470 = 262853025
                                                                                                                                                                                ^ var388;
                                                                                                                                                                            throw new IOException(
                                                                                                                                                                                "double"
                                                                                                                                                                            );
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            var388 = 858608958
                                                                                                                                                                ^ var388;
                                                                                                                                                            double var171 = var362;
                                                                                                                                                            double var279 = var16;
                                                                                                                                                            double var564;
                                                                                                                                                            int var173 = (
                                                                                                                                                                        var564 = var171
                                                                                                                                                                            - var279
                                                                                                                                                                    )
                                                                                                                                                                    == 0.0
                                                                                                                                                                ? 0
                                                                                                                                                                : (
                                                                                                                                                                    var564
                                                                                                                                                                            < 0.0
                                                                                                                                                                        ? -1
                                                                                                                                                                        : 1
                                                                                                                                                                );
                                                                                                                                                            if (var173
                                                                                                                                                                > (
                                                                                                                                                                    1645921147
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 282467291
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1760;
                                                                                                                                                                }

                                                                                                                                                                var388 = 1803610978
                                                                                                                                                                    ^ var388;
                                                                                                                                                                double var174 = var362;
                                                                                                                                                                var16 = var174;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 1288782024
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    do {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var388
                                                                                                                                                                                )
                                                                                                                                                                                != 1288782024
                                                                                                                                                                        ) {
                                                                                                                                                                        }
                                                                                                                                                                    } while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != (
                                                                                                                                                                                1609233900
                                                                                                                                                                                    ^ var388
                                                                                                                                                                            )
                                                                                                                                                                    );

                                                                                                                                                                    int var464 = 577887064
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }

                                                                                                                                                                var388 = 384724313
                                                                                                                                                                    ^ var388;
                                                                                                                                                                int var176 = var19;
                                                                                                                                                                var358 = var176;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != -73258496
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    do {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var388
                                                                                                                                                                                )
                                                                                                                                                                                != -73258496
                                                                                                                                                                        ) {
                                                                                                                                                                        }
                                                                                                                                                                    } while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            != (
                                                                                                                                                                                110300267
                                                                                                                                                                                    ^ var388
                                                                                                                                                                            )
                                                                                                                                                                    );

                                                                                                                                                                    int var463 = 1444096415
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "double"
                                                                                                                                                                    );
                                                                                                                                                                }

                                                                                                                                                                var388 = 1082753142
                                                                                                                                                                    ^ var388;
                                                                                                                                                            } else {
                                                                                                                                                                label1372:
                                                                                                                                                                while (true) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var388
                                                                                                                                                                    )) {
                                                                                                                                                                        case 33384590:
                                                                                                                                                                            break label1372;
                                                                                                                                                                        case 236173476:
                                                                                                                                                                            var388 ^= 1038550605;
                                                                                                                                                                            break label1372;
                                                                                                                                                                        case 630900390:
                                                                                                                                                                        default:
                                                                                                                                                                            do {
                                                                                                                                                                                while (
                                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                            var388
                                                                                                                                                                                        )
                                                                                                                                                                                        != -790886072
                                                                                                                                                                                ) {
                                                                                                                                                                                }
                                                                                                                                                                            } while (
                                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var388
                                                                                                                                                                                    )
                                                                                                                                                                                    != (
                                                                                                                                                                                        1024564407
                                                                                                                                                                                            ^ var388
                                                                                                                                                                                    )
                                                                                                                                                                            );

                                                                                                                                                                            int var465 = 168904403
                                                                                                                                                                                ^ var388;
                                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                                "double"
                                                                                                                                                                            );
                                                                                                                                                                        case 910164095:
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != -1168974
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1759;
                                                                                                                                                            }

                                                                                                                                                            var388 = m1116(
                                                                                                                                                                var388,
                                                                                                                                                                410952616
                                                                                                                                                            );

                                                                                                                                                            try {
                                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 177131857
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    throw null;
                                                                                                                                                                }

                                                                                                                                                                throw new RuntimeException();
                                                                                                                                                            } catch (RuntimeException var371) {
                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                    var388
                                                                                                                                                                )) {
                                                                                                                                                                    case -657880015:
                                                                                                                                                                        var388 = 980165841
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        break;
                                                                                                                                                                    case 1008415986:
                                                                                                                                                                        var388 = 1190556617
                                                                                                                                                                            ^ var388;
                                                                                                                                                                        break;
                                                                                                                                                                    default:
                                                                                                                                                                        throw new IOException(
                                                                                                                                                                            "Error in hash"
                                                                                                                                                                        );
                                                                                                                                                                }

                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    != 195603128
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1763;
                                                                                                                                                                }

                                                                                                                                                                while (true) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var388
                                                                                                                                                                    )) {
                                                                                                                                                                        case 22922612:
                                                                                                                                                                            var388 ^= 603309702;
                                                                                                                                                                            continue label1603;
                                                                                                                                                                        case 352105641:
                                                                                                                                                                            break;
                                                                                                                                                                        case 409233090:
                                                                                                                                                                            continue label1603;
                                                                                                                                                                        case 909800376:
                                                                                                                                                                        default:
                                                                                                                                                                            break label1928;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != -825024456
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    do {
                                                                                                                                                        while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != -825024456
                                                                                                                                                        ) {
                                                                                                                                                        }
                                                                                                                                                    } while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != (
                                                                                                                                                                966407325
                                                                                                                                                                    ^ var388
                                                                                                                                                            )
                                                                                                                                                    );

                                                                                                                                                    int var449 = 215544852
                                                                                                                                                        ^ var388;
                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                        "double"
                                                                                                                                                    );
                                                                                                                                                }

                                                                                                                                                var388 = 570698818
                                                                                                                                                    ^ var388;
                                                                                                                                                IInventory var92 = var352;
                                                                                                                                                int var224 = var354;
                                                                                                                                                ItemStack var93 = var92.getStackInSlot(
                                                                                                                                                    var224
                                                                                                                                                );
                                                                                                                                                ItemStack var357 = var93;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != -554548695
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    do {
                                                                                                                                                        while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                != -554548695
                                                                                                                                                        ) {
                                                                                                                                                        }
                                                                                                                                                    } while (
                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            != (
                                                                                                                                                                350108327
                                                                                                                                                                    ^ var388
                                                                                                                                                            )
                                                                                                                                                    );

                                                                                                                                                    int var448 = 17179826
                                                                                                                                                        ^ var388;
                                                                                                                                                    throw new IOException(
                                                                                                                                                        "double"
                                                                                                                                                    );
                                                                                                                                                }

                                                                                                                                                var388 = 317594341
                                                                                                                                                    ^ var388;
                                                                                                                                                ItemStack var94 = var357;
                                                                                                                                                if (var94
                                                                                                                                                    != null
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != 1233294593
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1746;
                                                                                                                                                    }

                                                                                                                                                    var388 = 846699341
                                                                                                                                                        ^ var388;
                                                                                                                                                    ArrayList var95 = var353;
                                                                                                                                                    int var225 = var354;
                                                                                                                                                    Integer var226 = var225;
                                                                                                                                                    boolean var96 = var95.add(
                                                                                                                                                        var226
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != -633450648
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1753;
                                                                                                                                                    }

                                                                                                                                                    var388 = 362528554
                                                                                                                                                        ^ var388;
                                                                                                                                                } else {
                                                                                                                                                    label1497:
                                                                                                                                                    while (true) {
                                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var388
                                                                                                                                                        )) {
                                                                                                                                                            case 265128230:
                                                                                                                                                                var388 ^= 669787239;
                                                                                                                                                                break label1497;
                                                                                                                                                            case 813033001:
                                                                                                                                                                break;
                                                                                                                                                            case 865404745:
                                                                                                                                                            default:
                                                                                                                                                                break label1765;
                                                                                                                                                            case 2063321832:
                                                                                                                                                                break label1497;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                var354 += 249329350
                                                                                                                                                    ^ var388;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != 1994634808
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1746;
                                                                                                                                                }

                                                                                                                                                var388 = 1738161769
                                                                                                                                                    ^ var388;

                                                                                                                                                try {
                                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != 200820119
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        throw null;
                                                                                                                                                    }

                                                                                                                                                    throw new RuntimeException();
                                                                                                                                                } catch (RuntimeException var373) {
                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                        var388
                                                                                                                                                    )) {
                                                                                                                                                        case -804841128:
                                                                                                                                                            var388 = 597736044
                                                                                                                                                                ^ var388;
                                                                                                                                                            break;
                                                                                                                                                        case 1244808563:
                                                                                                                                                            var388 = 1357255145
                                                                                                                                                                ^ var388;
                                                                                                                                                            break;
                                                                                                                                                        default:
                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                "Error in hash"
                                                                                                                                                            );
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        != -855455175
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1771;
                                                                                                                                                    }

                                                                                                                                                    while (true) {
                                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var388
                                                                                                                                                        )) {
                                                                                                                                                            case 262575449:
                                                                                                                                                                var388 ^= 544881984;
                                                                                                                                                            case 1715406935:
                                                                                                                                                                continue label1674;
                                                                                                                                                            case 1842437564:
                                                                                                                                                            default:
                                                                                                                                                                break label1754;
                                                                                                                                                            case 1856611618:
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        while (true) {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    != 1008415986
                                                                                                                                            ) {
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var388
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    1073443506
                                                                                                                                                        ^ var388
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                int var454 = 1339160566
                                                                                                                                                    ^ var388;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        == -703554167
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            505356243
                                                                                                                                                                ^ var388
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var454 = 1264955717
                                                                                                                                                        ^ var388;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            == -2127426439
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                40675263
                                                                                                                                                                    ^ var388
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var454 = 343160864
                                                                                                                                                            ^ var388;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == 650538192
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    2034413066
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var454 = 853312456
                                                                                                                                                                ^ var388;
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
                                                                                                                                                    var388
                                                                                                                                                )
                                                                                                                                                != -321853485
                                                                                                                                        ) {
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var388
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1063557592
                                                                                                                                                    ^ var388
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            int var559 = 1809828132
                                                                                                                                                ^ var388;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    == 456351274
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        230309480
                                                                                                                                                            ^ var388
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var559 = 865607222
                                                                                                                                                    ^ var388;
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
                                                                                                                                                var388
                                                                                                                                            )
                                                                                                                                            != -1739457694
                                                                                                                                    ) {
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var388
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            2087816889
                                                                                                                                                ^ var388
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        int var537 = 88426762
                                                                                                                                            ^ var388;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var388
                                                                                                                                                )
                                                                                                                                                == -743445999
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var388
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    246990198
                                                                                                                                                        ^ var388
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var537 = 1367830990
                                                                                                                                                ^ var388;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    == -2058176696
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        1837037327
                                                                                                                                                            ^ var388
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var537 = 635149450
                                                                                                                                                    ^ var388;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        == -657880015
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            2061557485
                                                                                                                                                                ^ var388
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var537 = 1508659867
                                                                                                                                                        ^ var388;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            == 286089307
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                1276333707
                                                                                                                                                                    ^ var388
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var537 = 660892933
                                                                                                                                                            ^ var388;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == 1030189721
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    254926972
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var537 = 132447470
                                                                                                                                                                ^ var388;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    == 1364430609
                                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    == (
                                                                                                                                                                        1309027867
                                                                                                                                                                            ^ var388
                                                                                                                                                                    )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                var537 = 1863884310
                                                                                                                                                                    ^ var388;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == -1639326614
                                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == (
                                                                                                                                                                            173153818
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    var537 = 1415856616
                                                                                                                                                                        ^ var388;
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
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }

                                                                                                                            while (true) {
                                                                                                                                while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var388
                                                                                                                                        )
                                                                                                                                        != 1226811648
                                                                                                                                ) {
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var388
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        1140275963
                                                                                                                                            ^ var388
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    int var535 = 264614899
                                                                                                                                        ^ var388;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var388
                                                                                                                                            )
                                                                                                                                            == 516723096
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var388
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                1877501182
                                                                                                                                                    ^ var388
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var535 = 1953156706
                                                                                                                                            ^ var388;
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
                                                                                                                                        var388
                                                                                                                                    )
                                                                                                                                    != 1728436649
                                                                                                                            ) {
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var388
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1066948738
                                                                                                                                        ^ var388
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                int var532 = 87395370
                                                                                                                                    ^ var388;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var388
                                                                                                                                        )
                                                                                                                                        == 740053122
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var388
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1751877445
                                                                                                                                                ^ var388
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var532 = 1320029287
                                                                                                                                        ^ var388;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var388
                                                                                                                                            )
                                                                                                                                            == 1515969680
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var388
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                310749648
                                                                                                                                                    ^ var388
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var532 = 1599771437
                                                                                                                                            ^ var388;
                                                                                                                                        throw new IllegalAccessException(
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
                                                                                                                                    var388
                                                                                                                                )
                                                                                                                                != 45545707
                                                                                                                        ) {
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var388
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                884728648
                                                                                                                                    ^ var388
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            int var458 = 1231415781
                                                                                                                                ^ var388;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var388
                                                                                                                                    )
                                                                                                                                    == 1241514328
                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var388
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        1085506171
                                                                                                                                            ^ var388
                                                                                                                                    )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var458 = 941848588
                                                                                                                                    ^ var388;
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
                                                                                                                                var388
                                                                                                                            )
                                                                                                                            != 960905264
                                                                                                                    ) {
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var388
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            2070351693
                                                                                                                                ^ var388
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        int var503 = 1195471668
                                                                                                                            ^ var388;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var388
                                                                                                                                )
                                                                                                                                == 967073888
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var388
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1115757375
                                                                                                                                        ^ var388
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var503 = 870892080
                                                                                                                                ^ var388;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var388
                                                                                                                                    )
                                                                                                                                    == 1436770816
                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var388
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        16986836
                                                                                                                                            ^ var388
                                                                                                                                    )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var503 = 868313427
                                                                                                                                    ^ var388;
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
                                                                                                                            var388
                                                                                                                        )
                                                                                                                        != 1603846761
                                                                                                                ) {
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var388
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        184868808
                                                                                                                            ^ var388
                                                                                                                    )) {
                                                                                                                    int var518 = 1242038026
                                                                                                                        ^ var388;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var388
                                                                                                                            )
                                                                                                                            == -530374542
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var388
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                77717873
                                                                                                                                    ^ var388
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var518 = 1991904486
                                                                                                                            ^ var388;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var388
                                                                                                                                )
                                                                                                                                == 193802160
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var388
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    1475694819
                                                                                                                                        ^ var388
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var518 = 1104821508
                                                                                                                                ^ var388;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var388
                                                                                                                                    )
                                                                                                                                    == 1877876395
                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var388
                                                                                                                                    )
                                                                                                                                    == (
                                                                                                                                        1516119099
                                                                                                                                            ^ var388
                                                                                                                                    )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var518 = 612092249
                                                                                                                                    ^ var388;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var388
                                                                                                                                        )
                                                                                                                                        == -861590424
                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var388
                                                                                                                                        )
                                                                                                                                        == (
                                                                                                                                            1156683036
                                                                                                                                                ^ var388
                                                                                                                                        )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var518 = 2048977624
                                                                                                                                        ^ var388;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var388
                                                                                                                                            )
                                                                                                                                            == 84893387
                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var388
                                                                                                                                            )
                                                                                                                                            == (
                                                                                                                                                321343307
                                                                                                                                                    ^ var388
                                                                                                                                            )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        var518 = 669989095
                                                                                                                                            ^ var388;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var388
                                                                                                                                                )
                                                                                                                                                == 615745041
                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var388
                                                                                                                                                )
                                                                                                                                                == (
                                                                                                                                                    2056194555
                                                                                                                                                        ^ var388
                                                                                                                                                )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var518 = 825405032
                                                                                                                                                ^ var388;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    == 1994634808
                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var388
                                                                                                                                                    )
                                                                                                                                                    == (
                                                                                                                                                        841873424
                                                                                                                                                            ^ var388
                                                                                                                                                    )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var518 = 1245859795
                                                                                                                                                    ^ var388;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        == 1345615778
                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var388
                                                                                                                                                        )
                                                                                                                                                        == (
                                                                                                                                                            987468811
                                                                                                                                                                ^ var388
                                                                                                                                                        )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var518 = 1438437151
                                                                                                                                                        ^ var388;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            == -1447986807
                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var388
                                                                                                                                                            )
                                                                                                                                                            == (
                                                                                                                                                                1644854566
                                                                                                                                                                    ^ var388
                                                                                                                                                            )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var518 = 1578719984
                                                                                                                                                            ^ var388;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == 1233294593
                                                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var388
                                                                                                                                                                )
                                                                                                                                                                == (
                                                                                                                                                                    1805466679
                                                                                                                                                                        ^ var388
                                                                                                                                                                )
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var518 = 638569470
                                                                                                                                                                ^ var388;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    == 1709305963
                                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var388
                                                                                                                                                                    )
                                                                                                                                                                    == (
                                                                                                                                                                        1545090732
                                                                                                                                                                            ^ var388
                                                                                                                                                                    )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                var518 = 1346998438
                                                                                                                                                                    ^ var388;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == 346458712
                                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var388
                                                                                                                                                                        )
                                                                                                                                                                        == (
                                                                                                                                                                            1374549741
                                                                                                                                                                                ^ var388
                                                                                                                                                                        )
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    var518 = 1311678165
                                                                                                                                                                        ^ var388;
                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            == 1792614682
                                                                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var388
                                                                                                                                                                            )
                                                                                                                                                                            == (
                                                                                                                                                                                1457862416
                                                                                                                                                                                    ^ var388
                                                                                                                                                                            )
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        var518 = 1737906377
                                                                                                                                                                            ^ var388;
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
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }

                                                                                                        do {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var388
                                                                                                                    )
                                                                                                                    != -1925440837
                                                                                                            ) {
                                                                                                            }
                                                                                                        } while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var388
                                                                                                                )
                                                                                                                != (
                                                                                                                    242798594
                                                                                                                        ^ var388
                                                                                                                )
                                                                                                        );

                                                                                                        int var493 = 1808600621
                                                                                                            ^ var388;
                                                                                                        throw new RuntimeException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }

                                                                                                    ChestStealer var155 = this;
                                                                                                    long var239 = 0L;
                                                                                                    var155.f1338 = var239;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var388
                                                                                                        )
                                                                                                        == -568312720) {
                                                                                                        var388 = 340892883
                                                                                                            ^ var388;
                                                                                                        return;
                                                                                                    }

                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var388
                                                                                                                )
                                                                                                                != -568312720
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var388
                                                                                                            )
                                                                                                            != (
                                                                                                                1482390110
                                                                                                                    ^ var388
                                                                                                            )
                                                                                                    );

                                                                                                    int var498 = 1022113208
                                                                                                        ^ var388;
                                                                                                    throw new IOException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }

                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var388
                                                                                                            )
                                                                                                            != 681626312
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var388
                                                                                                        )
                                                                                                        != (
                                                                                                            75245676
                                                                                                                ^ var388
                                                                                                        )
                                                                                                );

                                                                                                int var497 = 609025608
                                                                                                    ^ var388;
                                                                                                throw new RuntimeException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var388
                                                                                                        )
                                                                                                        != 599156250
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var388
                                                                                                    )
                                                                                                    == (
                                                                                                        41420960
                                                                                                            ^ var388
                                                                                                    )) {
                                                                                                    int var494 = 1534137177
                                                                                                        ^ var388;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var388
                                                                                                            )
                                                                                                            == -1105265039
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var388
                                                                                                            )
                                                                                                            == (
                                                                                                                1387890804
                                                                                                                    ^ var388
                                                                                                            )) {
                                                                                                        var494 = 189749145
                                                                                                            ^ var388;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var388
                                                                                                                )
                                                                                                                == -78726935
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var388
                                                                                                                )
                                                                                                                == (
                                                                                                                    1905069748
                                                                                                                        ^ var388
                                                                                                                )) {
                                                                                                            var494 = 1063009786
                                                                                                                ^ var388;
                                                                                                            throw new RuntimeException(
                                                                                                                "double"
                                                                                                            );
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        ChestStealer var148 = this;
                                                                                        long var237 = var359;
                                                                                        var148.f1338 = var237;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var388
                                                                                            )
                                                                                            == -689173079) {
                                                                                            var388 = 639580124 ^ var388;
                                                                                            return;
                                                                                        }
                                                                                        break label1754;
                                                                                    }

                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var388
                                                                                                )
                                                                                                != -697875039
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var388
                                                                                            )
                                                                                            == (1632974810 ^ var388)) {
                                                                                            int var490 = 1150724694
                                                                                                ^ var388;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var388
                                                                                                    )
                                                                                                    == 1918845515
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var388
                                                                                                    )
                                                                                                    == (
                                                                                                        2114384569
                                                                                                            ^ var388
                                                                                                    )) {
                                                                                                var490 = 1483408836
                                                                                                    ^ var388;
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
                                                                                                var388
                                                                                            )
                                                                                            != -1048735662
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var388
                                                                                        )
                                                                                        == (996218171 ^ var388)) {
                                                                                        int var488 = 655044302 ^ var388;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var388
                                                                                                )
                                                                                                == -633450648
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var388
                                                                                                )
                                                                                                == (520155624 ^ var388)
                                                                                            )
                                                                                         {
                                                                                            var488 = 1310937129
                                                                                                ^ var388;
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
                                                                                            var388
                                                                                        )
                                                                                        != 734454896
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var388
                                                                                    )
                                                                                    == (2120445440 ^ var388)) {
                                                                                    int var548 = 420393528 ^ var388;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var388
                                                                                            )
                                                                                            == -689173079
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var388
                                                                                            )
                                                                                            == (1580762459 ^ var388)) {
                                                                                        var548 = 718299134 ^ var388;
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
                                                                                        var388
                                                                                    )
                                                                                    != 377097008
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var388
                                                                                )
                                                                                == (886041821 ^ var388)) {
                                                                                int var485 = 46011209 ^ var388;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var388
                                                                                        )
                                                                                        == 2101606353
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var388
                                                                                        )
                                                                                        == (895046468 ^ var388)) {
                                                                                    var485 = 1710546603 ^ var388;
                                                                                    throw new IOException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                                != 335978121
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                            == (180126824 ^ var388)) {
                                                                            int var481 = 2059284958 ^ var388;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var388
                                                                                    )
                                                                                    == -1024017765
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var388
                                                                                    )
                                                                                    == (1457777606 ^ var388)) {
                                                                                var481 = 681826297 ^ var388;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var388
                                                                                        )
                                                                                        == 806120243
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var388
                                                                                        )
                                                                                        == (1672619683 ^ var388)) {
                                                                                    var481 = 1900943484 ^ var388;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var388
                                                                                            )
                                                                                            == 1715236322
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var388
                                                                                            )
                                                                                            == (1834893719 ^ var388)) {
                                                                                        var481 = 852913858 ^ var388;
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
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                            != 2043267635
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                        == (97659090 ^ var388)) {
                                                                        int var507 = 346037649 ^ var388;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                                == 1688549170
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                                == (1164339195 ^ var388)) {
                                                                            var507 = 96327004 ^ var388;
                                                                            throw new IOException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                        != -1582933462
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                    == (1712170912 ^ var388)) {
                                                                    int var477 = 1375131728 ^ var388;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                            == 1920355482
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                            == (878998302 ^ var388)) {
                                                                        var477 = 535259758 ^ var388;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                                == -1379518887
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                                == (1334820033 ^ var388)) {
                                                                            var477 = 343206421 ^ var388;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var388
                                                                                    )
                                                                                    == -150933424
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var388
                                                                                    )
                                                                                    == (101351088 ^ var388)) {
                                                                                var477 = 1748563097 ^ var388;
                                                                                throw new RuntimeException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != 1153971665
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                == (2039076399 ^ var388)) {
                                                                int var467 = 1076793153 ^ var388;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                        == -231564007
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                        == (1253723024 ^ var388)) {
                                                                    var467 = 2041724623 ^ var388;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                            == -1168974
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                            == (470855827 ^ var388)) {
                                                                        var467 = 253566341 ^ var388;
                                                                        throw new IOException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != -2093445591) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                            == (105854637 ^ var388)) {
                                                            int var509 = 420617629 ^ var388;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                    == -1089316407
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                    == (58532108 ^ var388)) {
                                                                var509 = 1413214056 ^ var388;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                        == 1244808563
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                        == (1219522864 ^ var388)) {
                                                                    var509 = 2133983781 ^ var388;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                            == 282467291
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                            == (313744929 ^ var388)) {
                                                                        var509 = 833838706 ^ var388;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                                == 11529296
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                                == (866013141 ^ var388)) {
                                                                            var509 = 41741802 ^ var388;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var388
                                                                                    )
                                                                                    == 1425793544
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var388
                                                                                    )
                                                                                    == (552634639 ^ var388)) {
                                                                                var509 = 815150136 ^ var388;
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
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != -385180949) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                        == (119717749 ^ var388)) {
                                                        int var461 = 1991244240 ^ var388;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == 1520675281
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                                == (1306054154 ^ var388)) {
                                                            var461 = 1054189527 ^ var388;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != 584731265) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (454874248 ^ var388)) {
                                                    int var472 = 825186196 ^ var388;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == 793103794
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                            == (1539448344 ^ var388)) {
                                                        var472 = 1775752945 ^ var388;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != 986733194) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (854247958 ^ var388)) {
                                                int var550 = 1109930492 ^ var388;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == -658054279
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                        == (1363850351 ^ var388)) {
                                                    var550 = 477935501 ^ var388;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == 195603128
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388)
                                                            == (1598084988 ^ var388)) {
                                                        var550 = 886583480 ^ var388;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != 1697489481) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (1711339234 ^ var388)) {
                                            int var553 = 1622407897 ^ var388;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == 947203248
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (386089551 ^ var388)) {
                                                var553 = 1043218956 ^ var388;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != -75149327) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != (415017515 ^ var388));

                                int var446 = 1864486974 ^ var388;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != 2070177280) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (1820072222 ^ var388)) {
                                    int var555 = 649230906 ^ var388;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == -1000492693
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (1661616144 ^ var388)) {
                                        var555 = 2136724047 ^ var388;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != 645261297) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != (7259436 ^ var388));

                        int var443 = 1274159689 ^ var388;
                        throw new IllegalAccessException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != 1722486683) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (2000738490 ^ var388)) {
                            int var439 = 2029479163 ^ var388;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == 627679913
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (1093279940 ^ var388)) {
                                var439 = 336193597 ^ var388;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != 474352129) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (1750817675 ^ var388)) {
                        int var435 = 1631265909 ^ var388;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == 586812680
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (87958996 ^ var388)) {
                            var435 = 1572372293 ^ var388;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == 156868496
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (631629650 ^ var388)) {
                                var435 = 1152582214 ^ var388;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == -557708589
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) == (1242254383 ^ var388)) {
                                    var435 = 945446044 ^ var388;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != -855455175) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != (1849616566 ^ var388));

            int var447 = 2145124849 ^ var388;
            throw new RuntimeException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != -1282342552) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var388) != (2001928903 ^ var388));

        int var466 = 2139092914 ^ var388;
        throw new IOException("double");
    }

    private boolean m1103(ItemStack par0) {
        int var79 = 108166040 ^ 909956925 ^ 385531582;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 899715289) {
            var79 = 819820382 ^ var79;
            ItemStack var2 = par0;
            if (var2 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -1286919640) {
                    var79 = 413412556 ^ var79;
                    return (((byte)(248334728 ^ var79)) != 0);
                }
            } else {
                label455: {
                    label490: {
                        label432: {
                            label491: {
                                label492: {
                                    label461: {
                                        var79 = m1116(var79, 1750241758);
                                        byte var9 = (byte)(2117858459 ^ var79);
                                        int var5 = var9;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -237001509) {
                                            var79 ^= 177769331;

                                            label427:
                                            while (true) {
                                                int var10 = var5;
                                                byte var3 = (byte)(1956872133 ^ var79);
                                                if (var10 >= var3) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var79)) {
                                                            case 4336677:
                                                                break;
                                                            case 33338226:
                                                                var79 ^= 466065487;
                                                            case 1748428697:
                                                                return (((byte)(1868883879 ^ var79)) != 0);
                                                            case 2016702268:
                                                            default:
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                            != 2066169147
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        != (1722459883 ^ var79)
                                                                );

                                                                int var120 = 2084498007 ^ var79;
                                                                throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1524891837) {
                                                    break label461;
                                                }

                                                var79 ^= 10473654;
                                                Minecraft var11 = mc;
                                                EntityPlayerSP var12 = var11.thePlayer;
                                                Container var13 = var12.inventoryContainer;
                                                int var60 = var5;
                                                Slot var14 = var13.getSlot(var60);
                                                ItemStack var15 = var14.getStack();
                                                ItemStack var6 = var15;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1578796301) {
                                                    break label492;
                                                }

                                                var79 = 546677469 ^ var79;
                                                ItemStack var16 = var6;
                                                if (var16 == null) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1521980390) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1521980390
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                != (2144382014 ^ var79)
                                                        );

                                                        int var95 = 1538864191 ^ var79;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    var79 = 956347392 ^ var79;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 1833815067) {
                                                        break label432;
                                                    }

                                                    var79 = m1116(var79, 18654063);

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var79) != 43944092) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var80) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var79)) {
                                                            case -1560741055:
                                                                var79 = 1692663884 ^ var79;
                                                                break;
                                                            case 1705564003:
                                                                var79 = m1116(var79, 1007551944);
                                                                break;
                                                            default:
                                                                throw new IOException("Error in hash");
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -2049378014) {
                                                        break label490;
                                                    }

                                                    var79 ^= 1487368670;
                                                } else {
                                                    var79 = 1253844890 ^ var79;
                                                    ItemStack var17 = par0;
                                                    Item var18 = var17.getItem();
                                                    byte var19 = (byte)((var18 instanceof ItemArmor) ? 1 : 0);
                                                    if (var19 != (504703513 ^ var79)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -257339192) {
                                                            break;
                                                        }

                                                        var79 = 693128351 ^ var79;
                                                        ItemStack var20 = var6;
                                                        Item var21 = var20.getItem();
                                                        byte var22 = (byte)((var21 instanceof ItemArmor) ? 1 : 0);
                                                        if (var22 != (927295110 ^ var79)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1171573711
                                                                )
                                                             {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                            != -1171573711
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        != (1839733242 ^ var79)
                                                                );

                                                                int var97 = 1348400605 ^ var79;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            var79 = 1272100751 ^ var79;
                                                            ItemStack var23 = par0;
                                                            Item var24 = var23.getItem();
                                                            ItemArmor var25 = (ItemArmor)var24;
                                                            ItemArmor var7 = var25;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -457275317) {
                                                                break label455;
                                                            }

                                                            var79 = 1780371301 ^ var79;
                                                            ItemStack var26 = var6;
                                                            Item var27 = var26.getItem();
                                                            ItemArmor var28 = (ItemArmor)var27;
                                                            ItemArmor var8 = var28;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1270025376
                                                                )
                                                             {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                            != -1270025376
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        != (297698499 ^ var79)
                                                                );

                                                                int var96 = 647668322 ^ var79;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var79 = 1039424546 ^ var79;
                                                            ItemArmor var29 = var7;
                                                            int var30 = var29.armorType;
                                                            ItemArmor var61 = var8;
                                                            int var62 = var61.armorType;
                                                            if (var30 == var62) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                    != 1542328945) {
                                                                    break;
                                                                }

                                                                var79 ^= 74639255;
                                                                ItemStack var31 = var6;
                                                                float var32 = m1105(var31);
                                                                ItemStack var63 = par0;
                                                                float var64 = m1105(var63);
                                                                float var4 = 0.05F;
                                                                float var65 = var64 - var4;
                                                                float var123;
                                                                int var33 = (var123 = var32 - var65) == 0.0F
                                                                    ? 0
                                                                    : (var123 < 0.0F ? -1 : 1);
                                                                if (var33 > (789521881 ^ var79)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        == 2021207753) {
                                                                        var79 = 710447638 ^ var79;
                                                                        return (((byte)(89634766 ^ var79)) != 0);
                                                                    }
                                                                    break;
                                                                }

                                                                var79 ^= 1584020397;
                                                            } else {
                                                                var79 ^= 1511578682;
                                                            }
                                                        } else {
                                                            var79 = m1116(var79, 1176533234);
                                                        }
                                                    } else {
                                                        var79 = m1116(var79, 1869624429);
                                                    }

                                                    ItemStack var35 = par0;
                                                    Item var36 = var35.getItem();
                                                    byte var37 = (byte)((var36 instanceof ItemSword) ? 1 : 0);
                                                    if (var37 != (1902452340 ^ var79)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1960250461) {
                                                            break label490;
                                                        }

                                                        var79 = 1569537979 ^ var79;
                                                        ItemStack var38 = var6;
                                                        Item var39 = var38.getItem();
                                                        byte var40 = (byte)((var39 instanceof ItemSword) ? 1 : 0);
                                                        if (var40 != (753410511 ^ var79)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 1732316793) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                            != 1732316793
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        != (1219570916 ^ var79)
                                                                );

                                                                int var100 = 669856790 ^ var79;
                                                                throw new IOException("double");
                                                            }

                                                            var79 = 2016527207 ^ var79;
                                                            ItemStack var41 = var6;
                                                            float var42 = InvManager.getDamageScore(var41);
                                                            ItemStack var66 = par0;
                                                            float var67 = InvManager.getDamageScore(var66);
                                                            float var75 = 0.05F;
                                                            float var68 = var67 - var75;
                                                            float var124;
                                                            int var43 = (var124 = var42 - var68) == 0.0F
                                                                ? 0
                                                                : (var124 < 0.0F ? -1 : 1);
                                                            if (var43 > (1423565480 ^ var79)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                    == -1496378046) {
                                                                    var79 = 708582565 ^ var79;
                                                                    return (((byte)(2129001996 ^ var79)) != 0);
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                            != -1496378046
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        == (2017662913 ^ var79)) {
                                                                        int var98 = 49355107 ^ var79;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                                == 1864622155
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                                == (1953203905 ^ var79)) {
                                                                            var98 = 1338982991 ^ var79;
                                                                            throw new IOException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            label395:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var79)) {
                                                                    case 73823228:
                                                                        var79 ^= 130004324;
                                                                        break label395;
                                                                    case 589914470:
                                                                        break;
                                                                    case 613312594:
                                                                    default:
                                                                        break label427;
                                                                    case 1191696228:
                                                                        break label395;
                                                                }
                                                            }
                                                        } else {
                                                            var79 = m1116(var79, 2140042755);
                                                        }
                                                    } else {
                                                        label404:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var79)) {
                                                                case 196319845:
                                                                    var79 ^= 570640824;
                                                                    break label404;
                                                                case 457669818:
                                                                    break;
                                                                case 1647774226:
                                                                default:
                                                                    break label461;
                                                                case 2051395747:
                                                                    break label404;
                                                            }
                                                        }
                                                    }

                                                    ItemStack var45 = par0;
                                                    Item var46 = var45.getItem();
                                                    byte var47 = (byte)((var46 instanceof ItemTool) ? 1 : 0);
                                                    if (var47 == (1399216076 ^ var79)) {
                                                        var79 = m1116(var79, 1534736694);
                                                    } else {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1691173278) {
                                                            break label491;
                                                        }

                                                        var79 ^= 66056305;
                                                        ItemStack var48 = var6;
                                                        Item var49 = var48.getItem();
                                                        byte var50 = (byte)((var49 instanceof ItemTool) ? 1 : 0);
                                                        if (var50 == (1351198653 ^ var79)) {
                                                            var79 = m1116(var79, 1486211399);
                                                        } else {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -2075312662
                                                                )
                                                             {
                                                                break;
                                                            }

                                                            var79 ^= 1133564253;
                                                            ItemStack var51 = par0;
                                                            Item var52 = var51.getItem();
                                                            Class var53 = var52.getClass();
                                                            ItemStack var69 = var6;
                                                            Item var70 = var69.getItem();
                                                            Class var71 = var70.getClass();
                                                            if (var53 == var71) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                    != -1731479808) {
                                                                    break label491;
                                                                }

                                                                var79 = 918453311 ^ var79;
                                                                ItemStack var54 = var6;
                                                                float var55 = m1106(var54);
                                                                ItemStack var72 = par0;
                                                                float var73 = m1106(var72);
                                                                float var76 = 0.05F;
                                                                float var74 = var73 - var76;
                                                                float var125;
                                                                int var56 = (var125 = var55 - var74) == 0.0F
                                                                    ? 0
                                                                    : (var125 < 0.0F ? -1 : 1);
                                                                if (var56 > (631704287 ^ var79)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        == 758667001) {
                                                                        var79 = 672541094 ^ var79;
                                                                        return (((byte)(229712760 ^ var79)) != 0);
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                                != 758667001
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                            == (608753815 ^ var79)) {
                                                                            int var105 = 1741724447 ^ var79;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                                    == 1986677832
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var79
                                                                                    )
                                                                                    == (812833586 ^ var79)) {
                                                                                var105 = 1189127537 ^ var79;
                                                                                throw new IOException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                var79 = 767255589 ^ var79;
                                                            } else {
                                                                label387:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var79)) {
                                                                        case 83969355:
                                                                            var79 ^= 453318682;
                                                                            break label387;
                                                                        case 345769672:
                                                                            break;
                                                                        case 1105552077:
                                                                            break label387;
                                                                        case 1296468519:
                                                                        default:
                                                                            break label432;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                var5 += 136081147 ^ var79;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 1088649168) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 1088649168) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                            != (1609702590 ^ var79)
                                                    );

                                                    int var117 = 721407142 ^ var79;
                                                    throw new RuntimeException("double");
                                                }

                                                var79 = m1116(var79, 1220478185);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var79) != 222092583) {
                                                        throw null;
                                                    }

                                                    throw new RuntimeException();
                                                } catch (RuntimeException var81) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var79)) {
                                                        case 85676186:
                                                            var79 = m1116(var79, 522075038);
                                                            break;
                                                        case 1864622155:
                                                            var79 = 844705156 ^ var79;
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -34960278) {
                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -34960278
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                == (709010386 ^ var79)) {
                                                                int var115 = 392521453 ^ var79;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        == 1705564003
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        == (134493481 ^ var79)) {
                                                                    var115 = 1647060806 ^ var79;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var79)) {
                                                            case 82833831:
                                                                continue label427;
                                                            case 159289788:
                                                                var79 ^= 723398245;
                                                                continue label427;
                                                            case 413572978:
                                                            default:
                                                                break label492;
                                                            case 947651608:
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 1837702088) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (205964056 ^ var79)) {
                                                int var107 = 510972260 ^ var79;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -237001509
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (1854655261 ^ var79)
                                                    )
                                                 {
                                                    var107 = 1629743825 ^ var79;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -2075312662
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                            == (1782909838 ^ var79)) {
                                                        var107 = 1541791961 ^ var79;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -257339192
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                == (1872482075 ^ var79)) {
                                                            var107 = 1617959516 ^ var79;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == 2021207753
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                    == (1541324666 ^ var79)) {
                                                                var107 = 1691952736 ^ var79;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        == 1542328945
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79)
                                                                        == (1647052016 ^ var79)) {
                                                                    var107 = 259138221 ^ var79;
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
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1524891837) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != (972179570 ^ var79));

                                    int var119 = 1471765294 ^ var79;
                                    throw new IllegalAccessException("double");
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1578796301) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != (1456158709 ^ var79));

                                int var118 = 1734019436 ^ var79;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1691173278) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (958426266 ^ var79)) {
                                    int var113 = 656234341 ^ var79;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -1731479808
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (1746663702 ^ var79)) {
                                        var113 = 2057614108 ^ var79;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 1833815067) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != (1141730088 ^ var79));

                        int var104 = 966563483 ^ var79;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1960250461) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (424967627 ^ var79)) {
                            int var101 = 740492760 ^ var79;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -2049378014
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (113028353 ^ var79)) {
                                var101 = 537508902 ^ var79;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -1560741055
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (1470898215 ^ var79)) {
                                    var101 = 1309014139 ^ var79;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != -1286919640) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (2135385312 ^ var79)) {
                    int var121 = 1549844981 ^ var79;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == -457275317
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) == (1959437713 ^ var79)) {
                        var121 = 1899302491 ^ var79;
                        throw new RuntimeException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != 899715289) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var79) != (1286449254 ^ var79));

            int var10000 = 778765678 ^ var79;
            throw new IOException("double");
        }
    }

    private double m1104(ItemStack par0) {
        int var29 = 1549108747 ^ 964267511 ^ 385531582;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1632261613) {
            var29 = 1001759783 ^ var29;
            ItemStack var2 = par0;
            if (var2 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1125681962) {
                    var29 = 2059005882 ^ var29;
                    return 0.0;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -714048088) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1761663470 ^ var29)) {
                        int var44 = 2030803579 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 660477123
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1452627015 ^ var29)) {
                            var44 = 666945373 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1125681962
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (700623717 ^ var29)) {
                                var44 = 491047888 ^ var29;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            } else {
                var29 = 905385240 ^ var29;
                ItemStack var5 = par0;
                Item var6 = var5.getItem();
                byte var7 = (byte)((var6 instanceof ItemArmor) ? 1 : 0);
                if (var7 != (2106852477 ^ var29)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -325049365) {
                        var29 = 427804389 ^ var29;
                        ItemStack var8 = par0;
                        float var9 = m1105(var8);
                        return var9;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1764231431) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1314700411 ^ var29)) {
                            int var41 = 749124082 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -325049365
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1373529034 ^ var29)) {
                                var41 = 1280851851 ^ var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -34480037
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1039274110 ^ var29)) {
                                    var41 = 741650769 ^ var29;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                } else {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                            case 55489830:
                                var29 ^= 1687272969;
                            case 1455385605:
                                ItemStack var12 = par0;
                                Item var13 = var12.getItem();
                                byte var14 = (byte)((var13 instanceof ItemSword) ? 1 : 0);
                                if (var14 != (419805812 ^ var29)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -936520800) {
                                        var29 = 61584833 ^ var29;
                                        ItemStack var24 = par0;
                                        float var25 = InvManager.getDamageScore(var24);
                                        return var25;
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -936520800) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1824359421 ^ var29));

                                    int var40 = 2032001146 ^ var29;
                                    throw new IllegalAccessException("double");
                                }

                                var29 = 1349326677 ^ var29;
                                ItemStack var15 = par0;
                                Item var16 = var15.getItem();
                                byte var17 = (byte)((var16 instanceof ItemTool) ? 1 : 0);
                                if (var17 == (1231596833 ^ var29)) {
                                    var29 = 1526210271 ^ var29;
                                    return 1.0;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1262840074) {
                                    var29 = 920031530 ^ var29;
                                    ItemStack var18 = par0;
                                    float var19 = m1106(var18);
                                    return var19;
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1262840074) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1896417772 ^ var29));

                                int var39 = 1508014348 ^ var29;
                                throw new IllegalAccessException("double");
                            case 1918394514:
                                break;
                            case 2083971179:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1668964368) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1741617112 ^ var29));

                                int var38 = 771330624 ^ var29;
                                throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1632261613) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (193538567 ^ var29));

            int var10000 = 1624975486 ^ var29;
            throw new RuntimeException("double");
        }
    }

    private static float m1105(ItemStack par0) {
        int var68;
        label105: {
            var68 = 809063786 ^ 1209534398 ^ 1448946400;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == 1944306081) {
                var68 = 554711132 ^ var68;
                ItemStack var1 = par0;
                Item var6 = var1.getItem();
                byte var7 = (byte)((var6 instanceof ItemArmor) ? 1 : 0);
                if (var7 == (258752616 ^ var68)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == 2070020928) {
                        var68 = 1506826671 ^ var68;
                        return 0.0F;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != 2070020928) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != (1701808846 ^ var68));

                    int var82 = 533525908 ^ var68;
                    throw new IllegalAccessException("double");
                }

                var68 = m1116(var68, 816668071);
                ItemStack var8 = par0;
                Item var9 = var8.getItem();
                ItemArmor var10 = (ItemArmor)var9;
                ItemArmor var4 = var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != -32969095) {
                    break label105;
                }

                var68 = 288301961 ^ var68;
                ItemArmor var11 = var4;
                int var12 = var11.damageReduceAmount;
                float var13 = var12;
                float var5 = var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != 2003956273) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != 2003956273) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != (1031145334 ^ var68));

                    int var78 = 627734626 ^ var68;
                    throw new RuntimeException("double");
                }

                var68 = 851875149 ^ var68;
                float var14 = var5;
                Enchantment var2 = Enchantment.protection;
                int var26 = var2.effectId;
                ItemStack var3 = par0;
                int var27 = EnchantmentHelper.getEnchantmentLevel(var26, var3);
                float var28 = var27;
                float var50 = 1.5F;
                float var29 = var28 * var50;
                float var15 = var14 + var29;
                float var59 = var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != -515549096) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != -515549096) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != (1461701413 ^ var68));

                    int var77 = 588502657 ^ var68;
                    throw new IOException("double");
                }

                var68 = 36301111 ^ var68;
                float var16 = var59;
                Enchantment var30 = Enchantment.thorns;
                int var31 = var30.effectId;
                ItemStack var51 = par0;
                int var32 = EnchantmentHelper.getEnchantmentLevel(var31, var51);
                float var33 = var32;
                float var52 = 0.5F;
                float var34 = var33 * var52;
                float var17 = var16 + var34;
                float var60 = var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == -267775520) {
                    var68 ^= 2012755246;
                    float var18 = var60;
                    Enchantment var35 = Enchantment.unbreaking;
                    int var36 = var35.effectId;
                    ItemStack var53 = par0;
                    int var37 = EnchantmentHelper.getEnchantmentLevel(var36, var53);
                    float var38 = var37;
                    float var54 = 0.25F;
                    float var39 = var38 * var54;
                    float var19 = var18 + var39;
                    float var61 = var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == 1338751123) {
                        var68 = 1310908654 ^ var68;
                        float var20 = var61;
                        Enchantment var40 = Enchantment.projectileProtection;
                        int var41 = var40.effectId;
                        ItemStack var55 = par0;
                        int var42 = EnchantmentHelper.getEnchantmentLevel(var41, var55);
                        float var43 = var42;
                        float var56 = 0.25F;
                        float var44 = var43 * var56;
                        float var21 = var20 + var44;
                        float var62 = var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != 1054654433) {
                            break label105;
                        }

                        var68 = 498503711 ^ var68;
                        float var22 = var62;
                        Enchantment var45 = Enchantment.featherFalling;
                        int var46 = var45.effectId;
                        ItemStack var57 = par0;
                        int var47 = EnchantmentHelper.getEnchantmentLevel(var46, var57);
                        float var48 = var47;
                        float var58 = 0.25F;
                        float var49 = var48 * var58;
                        float var23 = var22 + var49;
                        float var63 = var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == -748142823) {
                            var68 = 530292613 ^ var68;
                            return var63;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != 800375601) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (1417848895 ^ var68)) {
                    int var10000 = 1938185449 ^ var68;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == 1944306081
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (1422971500 ^ var68)) {
                        var10000 = 676957008 ^ var68;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == -748142823
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (1509548492 ^ var68)) {
                            var10000 = 1907137062 ^ var68;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == 1338751123
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (1019876830 ^ var68)) {
                                var10000 = 1169046038 ^ var68;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == -267775520
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (220596067 ^ var68)) {
                                    var10000 = 445811817 ^ var68;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) != -1243558342) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (314295833 ^ var68)) {
                int var79 = 2031196618 ^ var68;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == 1054654433
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (1768330283 ^ var68)) {
                    var79 = 1886663629 ^ var68;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == -32969095
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var68) == (1868000228 ^ var68)) {
                        var79 = 1660196371 ^ var68;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private static float m1106(ItemStack par0) {
        int var42 = 1709973971 ^ 1570062016 ^ 1448946400;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1898033051) {
            var42 = 1041526419 ^ var42;
            ItemStack var1 = par0;
            Item var5 = var1.getItem();
            byte var6 = (byte)((var5 instanceof ItemTool) ? 1 : 0);
            if (var6 == (1345346400 ^ var42)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -2122130686) {
                    var42 = 255775392 ^ var42;
                    return 0.0F;
                }
            } else {
                label367: {
                    var42 = 666096284 ^ var42;
                    ItemStack var8 = par0;
                    Item var9 = var8.getItem();
                    ItemTool var10 = (ItemTool)var9;
                    ItemTool var4 = var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1138995229) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1138995229) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (140965196 ^ var42));

                        int var74 = 910420075 ^ var42;
                        throw new RuntimeException("double");
                    }

                    label327: {
                        label326: {
                            label365: {
                                label324: {
                                    label323: {
                                        label322: {
                                            var42 = 1951960148 ^ var42;
                                            ItemTool var11 = var4;
                                            byte var12 = (byte)((var11 instanceof ItemPickaxe) ? 1 : 0);
                                            float var39;
                                            if (var12 != (64685480 ^ var42)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 517483840) {
                                                    break label327;
                                                }

                                                var42 = 278266601 ^ var42;
                                                ItemTool var25 = var4;
                                                ItemStack var33 = par0;
                                                Block var37 = Blocks.stone;
                                                float var26 = var25.getStrVsBlock(var33, var37);
                                                var39 = var26;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1704445432) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1704445432) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (920448108 ^ var42)
                                                    );

                                                    int var58 = 523055150 ^ var42;
                                                    throw new IOException("double");
                                                }

                                                var42 = 1171211154 ^ var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1273878886) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1220984431) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                            == (1165611672 ^ var42)) {
                                                            int var55 = 2078843110 ^ var42;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1854978513
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                    == (618808830 ^ var42)) {
                                                                var55 = 743847483 ^ var42;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                        == -1273878886
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                        == (2013251932 ^ var42)) {
                                                                    var55 = 268587496 ^ var42;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                var42 = 2085765495 ^ var42;

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 49487933) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var43) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                                        case 1451240737:
                                                            var42 = 112681214 ^ var42;
                                                            break;
                                                        case 1854978513:
                                                            var42 = 28668512 ^ var42;
                                                            break;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1664821969) {
                                                    break label327;
                                                }

                                                var42 ^= 148464289;
                                            } else {
                                                label319:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                        case 60642966:
                                                            var42 ^= 1022842550;
                                                            break label319;
                                                        case 1052218512:
                                                        default:
                                                            break label322;
                                                        case 1689968351:
                                                            break label319;
                                                        case 1912788408:
                                                    }
                                                }

                                                ItemTool var13 = var4;
                                                byte var14 = (byte)((var13 instanceof ItemSpade) ? 1 : 0);
                                                if (var14 != (1059869470 ^ var42)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -110978831) {
                                                        break label326;
                                                    }

                                                    var42 ^= 596010940;
                                                    ItemTool var15 = var4;
                                                    ItemStack var2 = par0;
                                                    Block var3 = Blocks.dirt;
                                                    float var16 = var15.getStrVsBlock(var2, var3);
                                                    var39 = var16;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -447634160) {
                                                        break label365;
                                                    }

                                                    var42 ^= 1393092631;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 2098652586) {
                                                        break label324;
                                                    }

                                                    var42 = m1116(var42, 1652660757);

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 125072885) {
                                                            throw null;
                                                        }

                                                        throw new IOException();
                                                    } catch (IOException var44) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                                            case -1858304246:
                                                                var42 = m1116(var42, 2076307553);
                                                                break;
                                                            case 1763325185:
                                                                var42 = 80029216 ^ var42;
                                                                break;
                                                            default:
                                                                throw new IllegalAccessException("Error in hash");
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1328743425) {
                                                        break label326;
                                                    }

                                                    label311:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                            case 19821342:
                                                                var42 ^= 223897467;
                                                                break label311;
                                                            case 247869675:
                                                            default:
                                                                break label367;
                                                            case 1183935505:
                                                                break label311;
                                                            case 1287230144:
                                                        }
                                                    }
                                                } else {
                                                    label304:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                            case 174448166:
                                                                var42 ^= 1928654029;
                                                            case 602899346:
                                                                break label304;
                                                            case 881743723:
                                                                break;
                                                            case 1650517866:
                                                            default:
                                                                break label323;
                                                        }
                                                    }

                                                    ItemTool var20 = var4;
                                                    byte var21 = (byte)((var20 instanceof ItemAxe) ? 1 : 0);
                                                    if (var21 != (1306050515 ^ var42)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1858469530) {
                                                            break label323;
                                                        }

                                                        var42 ^= 1647650651;
                                                        ItemTool var22 = var4;
                                                        ItemStack var32 = par0;
                                                        Block var36 = Blocks.log;
                                                        float var23 = var22.getStrVsBlock(var32, var36);
                                                        var39 = var23;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 2137834561) {
                                                            break label365;
                                                        }

                                                        var42 ^= 695225716;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 888057824) {
                                                            break label365;
                                                        }

                                                        var42 = m1116(var42, 660508985);

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 23753982) {
                                                                throw null;
                                                            }

                                                            throw new RuntimeException();
                                                        } catch (RuntimeException var45) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                                                case 236594729:
                                                                    var42 = 190372221 ^ var42;
                                                                    break;
                                                                case 1472900978:
                                                                    var42 = 1617086550 ^ var42;
                                                                    break;
                                                                default:
                                                                    throw new RuntimeException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1423764929) {
                                                            break label322;
                                                        }

                                                        var42 = m1116(var42, 237345347);
                                                    } else {
                                                        label296:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                                case 114540144:
                                                                    var42 ^= 2060322856;
                                                                    break label296;
                                                                case 689616671:
                                                                default:
                                                                    break label324;
                                                                case 1638148590:
                                                                    break label296;
                                                                case 1753645997:
                                                            }
                                                        }

                                                        float var24 = 1.0F;
                                                        var39 = var24;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1196048423) {
                                                            break label365;
                                                        }

                                                        var42 ^= 329822208;
                                                    }
                                                }
                                            }

                                            float var17 = var39;
                                            Enchantment var27 = Enchantment.efficiency;
                                            int var28 = var27.effectId;
                                            ItemStack var34 = par0;
                                            int var29 = EnchantmentHelper.getEnchantmentLevel(var28, var34);
                                            float var30 = var29;
                                            float var35 = 0.5F;
                                            float var31 = var30 * var35;
                                            float var18 = var17 + var31;
                                            float var38 = var18;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 636501977) {
                                                var42 = 307834825 ^ var42;
                                                return var38;
                                            }
                                            break label323;
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1423764929) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (115400994 ^ var42)) {
                                                int var64 = 990096992 ^ var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 236594729
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1338945129 ^ var42)
                                                    )
                                                 {
                                                    var64 = 272906852 ^ var42;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1858469530) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (775973989 ^ var42)) {
                                            int var67 = 1476790183 ^ var42;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 636501977
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2009875510 ^ var42)) {
                                                var67 = 708665499 ^ var42;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 2098652586) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1219869088 ^ var42));

                                int var66 = 1559657253 ^ var42;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -447634160) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1703460399 ^ var42)) {
                                    int var69 = 55148606 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1196048423
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (191560938 ^ var42)) {
                                        var69 = 1442107565 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 2137834561
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1493331493 ^ var42)) {
                                            var69 = 367086293 ^ var42;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 888057824
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2139019717 ^ var42)) {
                                                var69 = 446161324 ^ var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1472900978
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (701067245 ^ var42)) {
                                                    var69 = 2027800025 ^ var42;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -110978831) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (901144109 ^ var42)) {
                                int var61 = 262087637 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1763325185
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (504518490 ^ var42)) {
                                    var61 = 604043079 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1328743425
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (363771347 ^ var42)) {
                                        var61 = 1625922661 ^ var42;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 517483840) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1042322332 ^ var42)) {
                            int var59 = 436592810 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1664821969
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (835332804 ^ var42)) {
                                var59 = 1892235577 ^ var42;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -2122130686) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1689212804 ^ var42));

            int var75 = 552799730 ^ var42;
            throw new IOException("double");
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1898033051) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1144213173 ^ var42));

            int var10000 = 495369043 ^ var42;
            throw new RuntimeException("double");
        }
    }


    public void onRender2DEvent(LockedResolution par0) {
        int var38;
        label220: {
            label236: {
                label240: {
                    label237: {
                        label214: {
                            var38 = 466707512 ^ 1633217255 ^ 385531582;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1671004939) {
                                var38 ^= 851129614;
                                BooleanSetting var2 = stealingIndicator;
                                byte var8 = (byte)((var2.isEnabled()) ? 1 : 0);
                                if (var8 == (1590166895 ^ var38)) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                                            case 128177231:
                                                var38 = 1298503517 ^ var38;
                                                return;
                                            case 1075846614:
                                            default:
                                                break label214;
                                            case 1397208357:
                                                return;
                                            case 2134613945:
                                        }
                                    }
                                }

                                label211:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -163566726) {
                                    var38 = 882045491 ^ var38;
                                    byte var9 = (byte)((stealing) ? 1 : 0);
                                    if (var9 == (1784346460 ^ var38)) {
                                        var38 = 2046256494 ^ var38;
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1389869795) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1389869795) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (204675224 ^ var38));

                                        int var60 = 852804807 ^ var38;
                                        throw new IllegalAccessException("double");
                                    }

                                    var38 = 100612792 ^ var38;
                                    Minecraft var3 = mc;
                                    ScaledResolution var10 = new ScaledResolution(var3);
                                    ScaledResolution var6 = var10;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 2100195107) {
                                        break label237;
                                    }

                                    var38 ^= 1467440066;
                                    BooleanSetting var11 = HUDMod.customFont;
                                    byte var12 = (byte)((var11.isEnabled()) ? 1 : 0);
                                    AbstractFontRenderer var14;
                                    if (var12 != (953325094 ^ var38)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -963333839) {
                                            break label220;
                                        }

                                        var38 ^= 962924485;
                                        var14 = tenacityFont20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 230477592) {
                                            break label240;
                                        }

                                        var38 = 2103682463 ^ var38;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var38) != 31148516) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var39) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var38)) {
                                                case -425597981:
                                                    var38 = 1557864036 ^ var38;
                                                    break;
                                                case 1047266642:
                                                    var38 = m1116(var38, 1740808882);
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 7934145) {
                                            break label214;
                                        }

                                        label181:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                                                case 165443465:
                                                    break;
                                                case 236810753:
                                                    var38 ^= 1321122899;
                                                    break label181;
                                                case 1148317607:
                                                default:
                                                    break label220;
                                                case 1676673801:
                                                    break label181;
                                            }
                                        }
                                    } else {
                                        label206:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                                                case 236468795:
                                                    var38 ^= 1248107673;
                                                    break label206;
                                                case 829846832:
                                                default:
                                                    break label240;
                                                case 1389666543:
                                                    break label206;
                                                case 2048065430:
                                            }
                                        }

                                        Minecraft var13 = mc;
                                        var14 = var13.fontRendererObj;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1783605765) {
                                            break label211;
                                        }

                                        var38 ^= 470258932;
                                    }

                                    AbstractFontRenderer var7 = var14;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1972171355) {
                                        break label237;
                                    }

                                    var38 ^= 1053473353;
                                    AbstractFontRenderer var15 = var7;
                                    String var16 = grizgiyaua(m1113(), var38);
                                    ScaledResolution var17 = var6;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -2082922478) {
                                        var38 = 1508015240 ^ var38;
                                        int var18 = var17.getScaledWidth();
                                        float var19 = var18;
                                        float var4 = 2.0F;
                                        float var20 = var19 / var4;
                                        AbstractFontRenderer var22 = var7;
                                        String var5 = grizgiyaua(m1114(), var38);
                                        float var23 = var22.getStringWidth(var5);
                                        float var30 = 2.0F;
                                        float var24 = var23 / var30;
                                        float var21 = var20 - var24;
                                        ScaledResolution var25 = var6;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1288356944) {
                                            break label236;
                                        }

                                        var38 = 1675361167 ^ var38;
                                        int var26 = var25.getScaledHeight();
                                        float var27 = var26;
                                        float var31 = 2.0F;
                                        float var28 = var27 / var31;
                                        float var32 = 10.0F;
                                        float var29 = var28 + var32;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1377114155) {
                                            var38 ^= 882953131;
                                            Pair var33 = HUDMod.getClientColors();
                                            Object var34 = var33.getFirst();
                                            Color var35 = (Color)var34;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -149731982) {
                                                var38 = 855176572 ^ var38;
                                                var15.drawStringWithShadow(var16, var21, var29, var35);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1624567443) {
                                                    var38 = 2142703584 ^ var38;
                                                    return;
                                                }
                                                break label236;
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -149731982) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (208612426 ^ var38)) {
                                    int var51 = 482551487 ^ var38;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -2082922478
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (405798318 ^ var38)) {
                                        var51 = 886743316 ^ var38;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1377114155
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (2096040350 ^ var38)) {
                                            var51 = 156908986 ^ var38;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1671004939
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1171663404 ^ var38)) {
                                                var51 = 1771514176 ^ var38;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1653829232
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1076531758 ^ var38)
                                                    )
                                                 {
                                                    var51 = 147577209 ^ var38;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -163566726
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                            == (199072848 ^ var38)) {
                                                        var51 = 764723882 ^ var38;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1783605765
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                == (1701227447 ^ var38)) {
                                                            var51 = 130988879 ^ var38;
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

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 7934145) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (2136307468 ^ var38));

                        int var61 = 1036075859 ^ var38;
                        throw new IllegalAccessException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1972171355) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (37669419 ^ var38)) {
                            int var58 = 624911056 ^ var38;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 2100195107
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1385024026 ^ var38)) {
                                var58 = 574396552 ^ var38;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 230477592) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (1744925194 ^ var38));

                int var48 = 974060758 ^ var38;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1624567443) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1637191649 ^ var38)) {
                    int var49 = 1388705771 ^ var38;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1288356944
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1431468048 ^ var38)) {
                        var49 = 1923695768 ^ var38;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -425597981) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (486315956 ^ var38)) {
                int var10000 = 2108439592 ^ var38;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -963333839
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (971130743 ^ var38)) {
                    var10000 = 1983499797 ^ var38;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1047266642
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (504750263 ^ var38)) {
                        var10000 = 953021584 ^ var38;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    @Override
    public void onEnable() {
        int var10 = 2097303952 ^ 694914524 ^ 385531582;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 345708434) {
            var10 ^= 711967881;
            ChestStealer var1 = this;
            List var3 = var1.f1335;
            var3.clear();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1206203355) {
                var10 ^= 811777478;
                ChestStealer var4 = this;
                byte var2 = (byte)(1486756796 ^ var10);
                var4.f1337 = (var2 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -990847510) {
                    var10 = 315001345 ^ var10;
                    ChestStealer var5 = this;
                    long var7 = 0L;
                    var5.f1338 = var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1388613090) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1388613090) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1762635387 ^ var10));

                        int var17 = 1192510713 ^ var10;
                        throw new RuntimeException("double");
                    }

                    var10 = 335029841 ^ var10;
                    ChestStealer var6 = this;
                    var6.onEnable();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -855261334) {
                        var10 = 252977643 ^ var10;
                        return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1247498190) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1827030182 ^ var10)) {
                int var10000 = 592579035 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -990847510
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (687925640 ^ var10)) {
                    var10000 = 965442559 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1206203355
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (867999480 ^ var10)) {
                        var10000 = 687399075 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 345708434
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (805528098 ^ var10)) {
                            var10000 = 556085146 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -855261334
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1441849908 ^ var10)) {
                                var10000 = 1816759853 ^ var10;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var9 = 831055092 ^ 810981759 ^ 385531582;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1188685400) {
            var9 ^= 2112018360;
            ChestStealer var1 = this;
            byte var2 = (byte)(1791366284 ^ var9);
            var1.f1337 = (var2 != 0);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1446028395) {
                var9 ^= 615067918;
                ChestStealer var3 = this;
                long var6 = 0L;
                var3.f1338 = var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1937320986) {
                    var9 ^= 542833889;
                    byte var4 = (byte)(1849022818 ^ var9);
                    stealing = (var4 != 0);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1907280659) {
                        var9 ^= 1314451956;
                        ChestStealer var5 = this;
                        var5.onDisable();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 57230513) {
                            var9 = 930478615 ^ var9;
                            return;
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1907280659) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1889694038 ^ var9)) {
                int var10000 = 1388834799 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1188685400
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1731180751 ^ var9)) {
                    var10000 = 457463485 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1446028395
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (486246251 ^ var9)) {
                        var10000 = 1475071778 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 57230513
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2136568610 ^ var9)) {
                            var10000 = 358533054 ^ var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1937320986
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (24564125 ^ var9)) {
                                var10000 = 1214403905 ^ var9;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean m1107() {
        int var15 = 1948364726 ^ 1783613511 ^ 385531582;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1151781496) {
            var15 ^= 19260215;
            byte var1 = (byte)(162609777 ^ var15);
            int var3 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1300878272) {
                var15 ^= 1959229084;

                label123:
                while (true) {
                    int var4 = var3;
                    byte var2 = (byte)(2104904905 ^ var15);
                    if (var4 >= var2) {
                        var15 = 1544337546 ^ var15;
                        return (((byte)(561706095 ^ var15)) != 0);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -340629725) {
                        var15 ^= 1729612443;
                        Minecraft var5 = mc;
                        EntityPlayerSP var6 = var5.thePlayer;
                        Container var7 = var6.inventoryContainer;
                        int var12 = var3;
                        Slot var8 = var7.getSlot(var12);
                        ItemStack var9 = var8.getStack();
                        if (var9 != null) {
                            var15 = m1116(var15, 1428295981);
                            var3 += 1329829715 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 2048703122) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 2048703122) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (84368444 ^ var15));

                                int var28 = 1710472468 ^ var15;
                                throw new IOException("double");
                            }

                            var15 = 1997812371 ^ var15;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var15) != 220850546) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var16) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var15)) {
                                    case -1027789303:
                                        var15 = 1532131775 ^ var15;
                                        break;
                                    case 2097997473:
                                        var15 = 1285832874 ^ var15;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 405726195) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 405726195) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (78758093 ^ var15));

                                    int var27 = 1282903422 ^ var15;
                                    throw new IOException("double");
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                                        case 266025009:
                                            var15 ^= 510890138;
                                        case 636649577:
                                            continue label123;
                                        case 1534945041:
                                        default:
                                            break label123;
                                        case 1806651250:
                                    }
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -754174984) {
                            var15 = 829179629 ^ var15;
                            return (((byte)(722321554 ^ var15)) != 0);
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -754174984) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (2027790984 ^ var15)) {
                            int var10000 = 195226302 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -340629725
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1410908648 ^ var15)) {
                                var10000 = 832128812 ^ var15;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1151781496) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (547799250 ^ var15)) {
                int var22 = 38644464 ^ var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1483605137
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1689677665 ^ var15)) {
                    var22 = 198991849 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 2097997473
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (430975003 ^ var15)) {
                        var22 = 1124230947 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1027789303
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1516822280 ^ var15)) {
                            var22 = 779201146 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1300878272
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (434802535 ^ var15)) {
                                var22 = 934097168 ^ var15;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }

    public static boolean canSteal() {
        int var25 = 99217016 ^ 1191307595 ^ 1448946400;
        var25 = 349702648 ^ var25;
        Client var0 = Client.INSTANCE;
        Class<ChestStealer> var1 = ChestStealer.class;
        byte var4 = (byte)((var0.isEnabled(var1)) ? 1 : 0);
        if (var4 != (7152683 ^ var25)) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 57221464) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 57221464) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1547784316 ^ var25)) {
                        int var45 = 1063234960 ^ var25;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1505021952
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1018467965 ^ var25)) {
                            var45 = 382033529 ^ var25;
                            throw new IOException("double");
                        }
                    }
                }
            }

            var25 = 120685218 ^ var25;
            Minecraft var5 = mc;
            GuiScreen var6 = var5.currentScreen;
            byte var7 = (byte)((var6 instanceof GuiChest) ? 1 : 0);
            if (var7 != (123512457 ^ var25)) {
                label168: {
                    label194: {
                        label147:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 988099656) {
                            var25 ^= 1080730914;
                            Minecraft var8 = mc;
                            EntityPlayerSP var9 = var8.thePlayer;
                            Container var10 = var9.openContainer;
                            ContainerChest var11 = (ContainerChest)var10;
                            ContainerChest var2 = var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 967843162) {
                                break label194;
                            }

                            var25 ^= 1795958258;
                            ContainerChest var12 = var2;
                            IInventory var13 = var12.getLowerChestInventory();
                            IInventory var3 = var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1641099977) {
                                break label194;
                            }

                            label184: {
                                var25 ^= 980597719;
                                BooleanSetting var14 = titleCheck;
                                byte var15 = (byte)((var14.isEnabled()) ? 1 : 0);
                                if (var15 != (373857678 ^ var25)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1304105872) {
                                        break label194;
                                    }

                                    var25 = 2070857636 ^ var25;
                                    IInventory var16 = var3;
                                    byte var17 = (byte)((var16 instanceof ContainerLocalMenu) ? 1 : 0);
                                    if (var17 == (1831229994 ^ var25)) {
                                        var25 = 379141137 ^ var25;
                                        break label184;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1764938067) {
                                        break label168;
                                    }

                                    var25 = 1669626108 ^ var25;
                                    IInventory var18 = var3;
                                    ContainerLocalMenu var19 = (ContainerLocalMenu)var18;
                                    byte var20 = (byte)((var19.realChest) ? 1 : 0);
                                    if (var20 == (245506774 ^ var25)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                                case 207236572:
                                                    var25 ^= 1964852461;
                                                    break label184;
                                                case 1444505116:
                                                default:
                                                    break label147;
                                                case 1491185329:
                                                    break label184;
                                                case 1731258130:
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1964054192) {
                                        break label194;
                                    }

                                    var25 = 1904809828 ^ var25;
                                } else {
                                    var25 = 1768138812 ^ var25;
                                }

                                byte var47 = (byte)(2133538227 ^ var25);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -111563373) {
                                    break label168;
                                }

                                var25 = m1116(var25, 359824886);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var25) != 235705946) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var26) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                        case 1142867489:
                                            var25 = m1116(var25, 1666654892);
                                            break;
                                        case 1388986915:
                                            var25 = 562934316 ^ var25;
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1588056898) {
                                    var25 = 1595776104 ^ var25;
                                    return (var47 != 0);
                                }
                                break label194;
                            }

                            byte var21 = (byte)(2076141115 ^ var25);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -570740261) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1388986915) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (66776393 ^ var25)) {
                                        int var34 = 861358399 ^ var25;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -570740261
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1858321952 ^ var25)) {
                                            var34 = 2042271900 ^ var25;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }

                            var25 = 1870004283 ^ var25;
                            return (var21 != 0);
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 988099656) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (1456944448 ^ var25));

                        int var10000 = 494534187 ^ var25;
                        throw new RuntimeException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1641099977) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1666741726 ^ var25)) {
                            int var38 = 1431114424 ^ var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1964054192
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (414298652 ^ var25)) {
                                var38 = 938365448 ^ var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1304105872
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (994464498 ^ var25)) {
                                    var38 = 1888231221 ^ var25;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1142867489
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1993614156 ^ var25)) {
                                        var38 = 873085344 ^ var25;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1588056898
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (201974363 ^ var25)) {
                                            var38 = 2062316313 ^ var25;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -896554574
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (363964658 ^ var25)) {
                                                var38 = 68350605 ^ var25;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 967843162
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (270438928 ^ var25)) {
                                                    var38 = 1564781052 ^ var25;
                                                    throw new IOException();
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
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -111563373) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1353838109 ^ var25)) {
                        int var36 = 913355634 ^ var25;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1764938067
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (833742579 ^ var25)) {
                            var36 = 1818791470 ^ var25;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            var25 = m1116(var25, 1577931711);
        } else {
            var25 = 1497157917 ^ var25;
        }

        return (((byte)(1498543414 ^ var25)) != 0);
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        int var8 = 218437109 ^ 847654921 ^ 385531582;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1271716369) {
            var8 ^= 200697254;
            WorldEvent var2 = par0;
            byte var3 = (byte)((var2 instanceof WorldEvent.Load) ? 1 : 0);
            if (var3 == (579862244 ^ var8)) {
                var8 = 1501894107 ^ var8;
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 343930657) {
                var8 ^= 330347790;
                ChestStealer var4 = this;
                List var5 = var4.f1335;
                var5.clear();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1980080303) {
                    var8 = 1245028565 ^ var8;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1271716369) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (151065576 ^ var8)) {
                int var10000 = 1852996036 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -665363973
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1328929800 ^ var8)) {
                    var10000 = 1299143871 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1980080303
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (39565023 ^ var8)) {
                        var10000 = 452908910 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 343930657
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (509681264 ^ var8)) {
                            var10000 = 851003878 ^ var8;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    static {
        f1342[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1342[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var17 = 1264390511 ^ 577571205 ^ Integer.parseInt("1159778736");
        int var14 = new Random(-6968648982032299431L).nextInt();
        f1339 = -1327530964 ^ var14;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1619413713) {
            var17 = 1718594759 ^ var17;
            String var1 = grizgiyaua(m1110(), var17);
            byte var2 = (byte)(1249863069 ^ var17);
            BooleanSetting var0 = new BooleanSetting(var1, (var2 != 0));
            silent = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1408969962) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1408969962) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1901115218 ^ var17));

                int var23 = 481823445 ^ var17;
                throw new IllegalAccessException("double");
            }

            var17 = 591225043 ^ var17;
            String var6 = grizgiyaua(m1108(), var17);
            byte var9 = (byte)(1765934414 ^ var17);
            BooleanSetting var3 = new BooleanSetting(var6, (var9 != 0));
            stealingIndicator = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1242573427) {
                var17 ^= 2003472392;
                String var7 = grizgiyaua(m1109(), var17);
                byte var10 = (byte)(505976135 ^ var17);
                BooleanSetting var4 = new BooleanSetting(var7, (var10 != 0));
                titleCheck = var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -247158224) {
                    var17 = 554612119 ^ var17;
                    String var8 = grizgiyaua(m1111(), var17);
                    byte var11 = (byte)(1059463376 ^ var17);
                    BooleanSetting var5 = new BooleanSetting(var8, (var11 != 0));
                    freeLook = var5;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -114227575) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1057385789 ^ var17)) {
                int var10000 = 878865183 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -247158224
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (819558916 ^ var17)) {
                    var10000 = 576595463 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1619413713
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1610839963 ^ var17)) {
                        var10000 = 1583260276 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1242573427
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (430651546 ^ var17)) {
                            var10000 = 651066465 ^ var17;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    public static String grizgiyaua(byte[] par0, int par1) {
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
        String var29 = f1341;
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

    private static byte[] m1108() {
        return new byte[]{0, 0, 0, 18, 0, 0, 0, 0};
    }

    private static byte[] m1109() {
        return new byte[]{0, 0, 0, 11, 0, 0, 0, 18};
    }

    private static byte[] m1110() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, 29};
    }

    private static byte[] m1111() {
        return new byte[]{0, 0, 0, 9, 0, 0, 0, 35};
    }

    private static byte[] m1112() {
        return new byte[]{0, 0, 0, 5, 0, 0, 0, 44};
    }

    private static byte[] m1113() {
        return new byte[]{0, 0, 0, 13, 0, 0, 0, 49};
    }

    private static byte[] m1114() {
        return new byte[]{0, 0, 0, 13, 0, 0, 0, 62};
    }

    private static byte[] m1115() {
        return new byte[]{
            49,
            100,
            54,
            65,
            57,
            86,
            52,
            85,
            49,
            88,
            49,
            94,
            54,
            91,
            57,
            84,
            52,
            20,
            49,
            125,
            49,
            89,
            54,
            81,
            57,
            90,
            52,
            87,
            49,
            85,
            49,
            67,
            54,
            90,
            57,
            65,
            53,
            100,
            53,
            80,
            55,
            66,
            49,
            95,
            52,
            80,
            48,
            21,
            57,
            116,
            54,
            89,
            51,
            81,
            53,
            83,
            53,
            82,
            49,
            97,
            52,
            80,
            56,
            90,
            51,
            85,
            54,
            87,
            49,
            70,
            49,
            118,
            53,
            75,
            52,
            83,
            51,
            86,
            55,
            23,
            49,
            124,
            53,
            86,
            52,
            89,
            51,
            88,
            54,
            99,
            57,
            84,
            54,
            83,
            51,
            64,
            48,
            66,
            49,
            -108,
            53,
            92,
            50,
            103,
            55,
            64,
            50,
            83,
            49,
            82,
            53,
            92,
            50,
            93,
            55,
            90,
            50,
            81,
            49,
            29,
            53,
            30,
            50,
            26,
            49,
            -111,
            49,
            92,
            52,
            103,
            54,
            69,
            56,
            84,
            54,
            80,
            48,
            88,
            52,
            95,
            49,
            86,
            49,
            81,
            49,
            30,
            52,
            26,
            54,
            31
        };
    }

    private static int m1116(int par0, int par1) {
        return par0 ^ par1;
    }
}
