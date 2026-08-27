package dev.tenacity.module.impl.combat;


import dev.tenacity.utils.player.SlotSelector;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.player.MovementUtils;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.utils.time.TimerUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.movement.Scaffold;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.Block;
import net.minecraft.block.BlockGlass;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class AutoPot extends Module {
    private NumberSetting f1535;
    private NumberSetting f1536;
    private BooleanSetting f1537;
    private TimerUtil f1538;
    public static boolean isPotting;
    private float f1539;
    private static int f1540;
    private transient int f1541;
    private static byte[] f1542 = m1329();
    private static String[] f1543 = new String[19];

    public AutoPot() {
        super("AutoPot", Category.COMBAT, "auto splashes potions");
        int var46 = 1979200707 ^ 312398033;
        
        String var2 = "AutoPot";
        Category var3 = Category.COMBAT;
        String var4 = "auto splashes potions";
        
        var46 = m1332(var46, 1360054089);
        var46 = 1323282023 ^ 951142832 ^ Integer.parseInt("1075365004");
        this.f1541 = 1677453829 ^ f1540;
        var46 = 1783184367 ^ var46;
        var46 = 1539291333 ^ var46;
        AutoPot var13 = this;
        String var24 = "Delay";
        double var5 = 750.0;
        double var7 = 2000.0;
        double var9 = 0.0;
        double var11 = 50.0;
        NumberSetting var18 = new NumberSetting(var24, var5, var7, var9, var11);
        var13.f1535 = var18;
        var46 = 845055733 ^ var46;
        AutoPot var14 = this;
        String var25 = "Heal HP";
        double var30 = 12.0;
        double var39 = 20.0;
        double var41 = 1.0;
        double var43 = 0.5;
        NumberSetting var19 = new NumberSetting(var25, var30, var39, var41, var43);
        var14.f1536 = var19;
        var46 = 957067492 ^ var46;
        AutoPot var15 = this;
        String var26 = "Frog potions";
        boolean var32 = false;
        BooleanSetting var20 = new BooleanSetting(var26, var32);
        var15.f1537 = var20;
        var46 = 1943992661 ^ var46;
        AutoPot var16 = this;
        TimerUtil var21 = new TimerUtil();
        var16.f1538 = var21;
        var46 = 1850945872 ^ var46;
        AutoPot var17 = this;
        byte var22 = 3;
        Setting[] var23 = new Setting[var22];
        byte var27 = 0;
        AutoPot var33 = this;
        NumberSetting var34 = var33.f1535;
        var23[var27] = var34;
        byte var28 = 1;
        AutoPot var35 = this;
        NumberSetting var36 = var35.f1536;
        var23[var28] = var36;
        byte var29 = 2;
        AutoPot var37 = this;
        BooleanSetting var38 = var37.f1537;
        var23[var29] = var38;
        var17.addSettings(var23);
        var46 = 1216735283 ^ var46;
    }


    public void onMotionEvent(Location par0) {
        int var198 = 1758470602 ^ 951313700 ^ 634622686;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == -1383943805) {
            label1281: {
                label1280: {
                    label1382: {
                        label1278: {
                            label1277: {
                                label1383: {
                                    label1275: {
                                        label1384: {
                                            label1385: {
                                                label1272: {
                                                    label1271: {
                                                        label1397: {
                                                            label1267: {
                                                                label1266: {
                                                                    label1265: {
                                                                        label1264: {
                                                                            label1263: {
                                                                                label1262: {
                                                                                    label1261: {
                                                                                        label1260: {
                                                                                            label1386: {
                                                                                                label1258: {
                                                                                                    label1387: {
                                                                                                        label1256: {
                                                                                                            label1255: {
                                                                                                                label1388: {
                                                                                                                    var198 = 1250838255
                                                                                                                        ^ var198;
                                                                                                                    Client var2 = Client.INSTANCE;
                                                                                                                    Class<Scaffold> var3 = Scaffold.class;
                                                                                                                    byte var10 = (byte)((var2.isEnabled(
                                                                                                                        var3
                                                                                                                    )) ? 1 : 0);


                                                                                                                    label1252:
                                                                                                                    if (var10
                                                                                                                        == (
                                                                                                                            1061032159
                                                                                                                                ^ var198
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var198
                                                                                                                            )
                                                                                                                            != -101677319
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1388;
                                                                                                                        }

                                                                                                                        var198 ^= 894357392;
                                                                                                                        Minecraft var11 = mc;
                                                                                                                        GuiScreen var12 = var11.currentScreen;
                                                                                                                        byte var13 = (byte)((var12 instanceof GuiChest) ? 1 : 0);
                                                                                                                        if (var13
                                                                                                                            != (
                                                                                                                                175169359
                                                                                                                                    ^ var198
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                == 1401354872
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var198 = 738583057
                                                                                                                                    ^ var198;
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            break label1388;
                                                                                                                        }

                                                                                                                        var198 = m1332(
                                                                                                                            var198,
                                                                                                                            1824998779
                                                                                                                        );
                                                                                                                        Minecraft var14 = mc;
                                                                                                                        EntityPlayerSP var15 = var14.thePlayer;
                                                                                                                        InventoryPlayer var16 = var15.inventory;
                                                                                                                        int var17 = var16.currentItem;
                                                                                                                        int var8 = var17;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var198
                                                                                                                            )
                                                                                                                            != 901566883
                                                                                                                            )
                                                                                                                         {
                                                                                                                            break label1255;
                                                                                                                        }

                                                                                                                        var198 = 1989321664
                                                                                                                            ^ var198;
                                                                                                                        Location var18 = par0;
                                                                                                                        byte var19 = var18.isPre();
                                                                                                                        if (var19
                                                                                                                            != (
                                                                                                                                270875124
                                                                                                                                    ^ var198
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                != -2127966304
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var198
                                                                                                                                            )
                                                                                                                                            != -2127966304
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            92940725
                                                                                                                                                ^ var198
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var316 = 437250546
                                                                                                                                    ^ var198;
                                                                                                                                throw new IllegalAccessException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var198 = 1177294654
                                                                                                                                ^ var198;
                                                                                                                            double var20 = 1.0E-5;
                                                                                                                            byte var22 = (byte)((MovementUtils.isOnGround(
                                                                                                                                var20
                                                                                                                            )) ? 1 : 0);


                                                                                                                            if (var22
                                                                                                                                == (
                                                                                                                                    1443442378
                                                                                                                                        ^ var198
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var198 = 2139824600
                                                                                                                                    ^ var198;
                                                                                                                            } else {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var198
                                                                                                                                    )
                                                                                                                                    != -1337362862
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1277;
                                                                                                                                }

                                                                                                                                var198 = 2023451952
                                                                                                                                    ^ var198;
                                                                                                                                Minecraft var23 = mc;
                                                                                                                                WorldClient var24 = var23.theWorld;
                                                                                                                                BlockPos var107 = new BlockPos(
                                                                                                                                    var185,
                                                                                                                                    var189,
                                                                                                                                    var192
                                                                                                                                );
                                                                                                                                Location var4 = par0;
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var198
                                                                                                                                    )
                                                                                                                                    != 1955733457
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1261;
                                                                                                                                }

                                                                                                                                var198 = 1076406876
                                                                                                                                    ^ var198;
                                                                                                                                double var185 = var4.getX();
                                                                                                                                Location var5 = par0;
                                                                                                                                double var187 = var5.getY();
                                                                                                                                double var6 = 1.0;
                                                                                                                                double var189 = var187
                                                                                                                                    - var6;
                                                                                                                                Location var191 = par0;
                                                                                                                                double var192 = var191.getZ();
                                                                                                                                
                                                                                                                                IBlockState var25 = var24.getBlockState(
                                                                                                                                    var107
                                                                                                                                );
                                                                                                                                Block var26 = var25.getBlock();
                                                                                                                                byte var27 = (byte)((var26 instanceof BlockGlass) ? 1 : 0);
                                                                                                                                if (var27
                                                                                                                                    != (
                                                                                                                                        1857743270
                                                                                                                                            ^ var198
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var198 = 1194911412
                                                                                                                                        ^ var198;
                                                                                                                                } else {
                                                                                                                                    label1315: {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var198
                                                                                                                                            )
                                                                                                                                            != 1977044275
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1255;
                                                                                                                                        }

                                                                                                                                        var198 = 1588607313
                                                                                                                                            ^ var198;
                                                                                                                                        Minecraft var28 = mc;
                                                                                                                                        EntityPlayerSP var29 = var28.thePlayer;
                                                                                                                                        Potion var108 = Potion.moveSpeed;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var198
                                                                                                                                            )
                                                                                                                                            != -2141812807
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1280;
                                                                                                                                        }

                                                                                                                                        var198 ^= 1493951794;
                                                                                                                                        byte var30 = (byte)((var29.isPotionActive(
                                                                                                                                            var108
                                                                                                                                        )) ? 1 : 0);


                                                                                                                                        if (var30
                                                                                                                                            != (
                                                                                                                                                1761686981
                                                                                                                                                    ^ var198
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var198
                                                                                                                                                )
                                                                                                                                                != 1208593963
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1280;
                                                                                                                                            }

                                                                                                                                            var198 = 361607668
                                                                                                                                                ^ var198;
                                                                                                                                            Minecraft var31 = mc;
                                                                                                                                            EntityPlayerSP var32 = var31.thePlayer;
                                                                                                                                            Potion var109 = Potion.moveSpeed;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var198
                                                                                                                                                )
                                                                                                                                                != -463199861
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1267;
                                                                                                                                            }

                                                                                                                                            var198 ^= 57005445;
                                                                                                                                            PotionEffect var33 = var32.getActivePotionEffect(
                                                                                                                                                var109
                                                                                                                                            );
                                                                                                                                            int var34 = var33.getDuration();
                                                                                                                                            byte var110 = (byte)(
                                                                                                                                                2145997226
                                                                                                                                                    ^ var198
                                                                                                                                            );
                                                                                                                                            if (var34
                                                                                                                                                >= var110
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                while (true) {
                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var198
                                                                                                                                                    )) {
                                                                                                                                                        case 131363237:
                                                                                                                                                            var198 ^= 1449877158;
                                                                                                                                                            break label1315;
                                                                                                                                                        case 456997068:
                                                                                                                                                        default:
                                                                                                                                                            break label1384;
                                                                                                                                                        case 1092324359:
                                                                                                                                                            break label1315;
                                                                                                                                                        case 1889538469:
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var198
                                                                                                                                                )
                                                                                                                                                != -11891293
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1387;
                                                                                                                                            }

                                                                                                                                            var198 = 1643518083
                                                                                                                                                ^ var198;
                                                                                                                                        } else {
                                                                                                                                            var198 = m1332(
                                                                                                                                                var198,
                                                                                                                                                1998486770
                                                                                                                                            );
                                                                                                                                        }

                                                                                                                                        AutoPot var35 = this;
                                                                                                                                        TimerUtil var36 = var35.f1538;
                                                                                                                                        AutoPot var111 = this;
                                                                                                                                        NumberSetting var112 = var111.f1535;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var198
                                                                                                                                            )
                                                                                                                                            != -252032584
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1252;
                                                                                                                                        }

                                                                                                                                        var198 = 1935824481
                                                                                                                                            ^ var198;
                                                                                                                                        Double var113 = var112.getValue();
                                                                                                                                        long var114 = var113.longValue();
                                                                                                                                        byte var37 = (byte)((var36.hasTimeElapsed(
                                                                                                                                            var114
                                                                                                                                        )) ? 1 : 0);


                                                                                                                                        if (var37
                                                                                                                                            == (
                                                                                                                                                1836916566
                                                                                                                                                    ^ var198
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var198 = m1332(
                                                                                                                                                var198,
                                                                                                                                                1157566532
                                                                                                                                            );
                                                                                                                                        } else {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var198
                                                                                                                                                )
                                                                                                                                                != 1810430643
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1281;
                                                                                                                                            }

                                                                                                                                            var198 = 808458638
                                                                                                                                                ^ var198;
                                                                                                                                            Minecraft var38 = mc;
                                                                                                                                            EntityPlayerSP var39 = var38.thePlayer;
                                                                                                                                            byte var40 = (byte)((var39.isUsingItem()) ? 1 : 0);
                                                                                                                                            if (var40
                                                                                                                                                != (
                                                                                                                                                    1565329112
                                                                                                                                                        ^ var198
                                                                                                                                                )
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                var198 = m1332(
                                                                                                                                                    var198,
                                                                                                                                                    1959725514
                                                                                                                                                );
                                                                                                                                            } else {
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var198
                                                                                                                                                    )
                                                                                                                                                    != -362268990
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1271;
                                                                                                                                                }

                                                                                                                                                var198 = 217094559
                                                                                                                                                    ^ var198;
                                                                                                                                                AutoPot var41 = this;
                                                                                                                                                byte var42 = (byte)((var41.m1319()) ? 1 : 0);
                                                                                                                                                if (var42
                                                                                                                                                    == (
                                                                                                                                                        1371381575
                                                                                                                                                            ^ var198
                                                                                                                                                    )
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    var198 = 1994418790
                                                                                                                                                        ^ var198;
                                                                                                                                                    AutoPot var103 = this;
                                                                                                                                                    var103.m1323();
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != 988784905
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1387;
                                                                                                                                                    }

                                                                                                                                                    var198 ^= 249559603;
                                                                                                                                                } else {
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != -1913849286
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1280;
                                                                                                                                                    }

                                                                                                                                                    var198 = 1913977404
                                                                                                                                                        ^ var198;
                                                                                                                                                    byte var43 = (byte)(
                                                                                                                                                        598304095
                                                                                                                                                            ^ var198
                                                                                                                                                    );
                                                                                                                                                    int var9 = var43;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != 491465689
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var198
                                                                                                                                                                    )
                                                                                                                                                                    != 491465689
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    1159748738
                                                                                                                                                                        ^ var198
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var241 = 1814889244
                                                                                                                                                            ^ var198;
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var198 = 128431260
                                                                                                                                                        ^ var198;

                                                                                                                                                    label1242:
                                                                                                                                                    while (true) {
                                                                                                                                                        int var44 = var9;
                                                                                                                                                        byte var116 = (byte)(
                                                                                                                                                            604950986
                                                                                                                                                                ^ var198
                                                                                                                                                        );
                                                                                                                                                        if (var44
                                                                                                                                                            < var116
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != 544640825
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1258;
                                                                                                                                                            }

                                                                                                                                                            var198 = 1430512384
                                                                                                                                                                ^ var198;
                                                                                                                                                            AutoPot var45 = this;
                                                                                                                                                            Minecraft var117 = mc;
                                                                                                                                                            EntityPlayerSP var118 = var117.thePlayer;
                                                                                                                                                            Container var119 = var118.inventoryContainer;
                                                                                                                                                            int var163 = var9;
                                                                                                                                                            Slot var120 = var119.getSlot(
                                                                                                                                                                var163
                                                                                                                                                            );
                                                                                                                                                            ItemStack var121 = var120.getStack();
                                                                                                                                                            byte var46 = (byte)((var45.m1326(
                                                                                                                                                                var121
                                                                                                                                                            )) ? 1 : 0);


                                                                                                                                                            if (var46
                                                                                                                                                                == (
                                                                                                                                                                    1900884711
                                                                                                                                                                        ^ var198
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                label1040:
                                                                                                                                                                while (true) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var198
                                                                                                                                                                    )) {
                                                                                                                                                                        case 193323986:
                                                                                                                                                                            var198 ^= 587119633;
                                                                                                                                                                            break label1040;
                                                                                                                                                                        case 1183054011:
                                                                                                                                                                        default:
                                                                                                                                                                            break label1280;
                                                                                                                                                                        case 1580726800:
                                                                                                                                                                            break;
                                                                                                                                                                        case 1990352261:
                                                                                                                                                                            break label1040;
                                                                                                                                                                    }
                                                                                                                                                                }

                                                                                                                                                                var9 += 1404276471
                                                                                                                                                                    ^ var198;
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var198
                                                                                                                                                                    )
                                                                                                                                                                    != -1650690126
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label1262;
                                                                                                                                                                }

                                                                                                                                                                var198 = 983334820
                                                                                                                                                                    ^ var198;

                                                                                                                                                                try {
                                                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                            var198
                                                                                                                                                                        )
                                                                                                                                                                        != 197954209
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }

                                                                                                                                                                    throw new IllegalAccessException();
                                                                                                                                                                } catch (IllegalAccessException var208) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                        var198
                                                                                                                                                                    )) {
                                                                                                                                                                        case -878741582:
                                                                                                                                                                            var198 = 1131423154
                                                                                                                                                                                ^ var198;
                                                                                                                                                                            break;
                                                                                                                                                                        case 1233095315:
                                                                                                                                                                            var198 = 1932278294
                                                                                                                                                                                ^ var198;
                                                                                                                                                                            break;
                                                                                                                                                                        default:
                                                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                                                "Error in hash"
                                                                                                                                                                            );
                                                                                                                                                                    }

                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var198
                                                                                                                                                                        )
                                                                                                                                                                        != -803317216
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        break label1263;
                                                                                                                                                                    }

                                                                                                                                                                    while (true) {
                                                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                            var198
                                                                                                                                                                        )) {
                                                                                                                                                                            case 40322000:
                                                                                                                                                                                var198 ^= 1041046179;
                                                                                                                                                                                continue label1242;
                                                                                                                                                                            case 76345770:
                                                                                                                                                                            default:
                                                                                                                                                                                break label1271;
                                                                                                                                                                            case 390919870:
                                                                                                                                                                                break;
                                                                                                                                                                            case 409349546:
                                                                                                                                                                                continue label1242;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != -1972791493
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                do {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var198
                                                                                                                                                                            )
                                                                                                                                                                            != -1972791493
                                                                                                                                                                    ) {
                                                                                                                                                                    }
                                                                                                                                                                } while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var198
                                                                                                                                                                        )
                                                                                                                                                                        != (
                                                                                                                                                                            51961287
                                                                                                                                                                                ^ var198
                                                                                                                                                                        )
                                                                                                                                                                );

                                                                                                                                                                int var240 = 603669492
                                                                                                                                                                    ^ var198;
                                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }

                                                                                                                                                            var198 = 1928874330
                                                                                                                                                                ^ var198;
                                                                                                                                                            byte var47 = (byte)(
                                                                                                                                                                62225340
                                                                                                                                                                    ^ var198
                                                                                                                                                            );
                                                                                                                                                            isPotting = (var47 != 0);
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != 497802728
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1386;
                                                                                                                                                            }

                                                                                                                                                            var198 = 1495390532
                                                                                                                                                                ^ var198;
                                                                                                                                                            AutoPot var48 = this;
                                                                                                                                                            Minecraft var122 = mc;
                                                                                                                                                            EntityPlayerSP var123 = var122.thePlayer;
                                                                                                                                                            float var124 = var123.rotationPitch;
                                                                                                                                                            var48.f1539 = var124;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != -727377974
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                do {
                                                                                                                                                                    while (
                                                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var198
                                                                                                                                                                            )
                                                                                                                                                                            != -727377974
                                                                                                                                                                    ) {
                                                                                                                                                                    }
                                                                                                                                                                } while (
                                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                            var198
                                                                                                                                                                        )
                                                                                                                                                                        != (
                                                                                                                                                                            1580994548
                                                                                                                                                                                ^ var198
                                                                                                                                                                        )
                                                                                                                                                                );

                                                                                                                                                                int var239 = 718080242
                                                                                                                                                                    ^ var198;
                                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                                    "double"
                                                                                                                                                                );
                                                                                                                                                            }

                                                                                                                                                            var198 = 2072325447
                                                                                                                                                                ^ var198;
                                                                                                                                                            AutoPot var49 = this;
                                                                                                                                                            int var125 = var8;
                                                                                                                                                            int var164 = var9;
                                                                                                                                                            var49.m1318(
                                                                                                                                                                var125,
                                                                                                                                                                var164
                                                                                                                                                            );
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != 143425009
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1260;
                                                                                                                                                            }

                                                                                                                                                            var198 ^= 129258976;
                                                                                                                                                            Location var50 = par0;
                                                                                                                                                            float var126 = -90.0F;
                                                                                                                                                            ThreadLocalRandom var165 = ThreadLocalRandom.current();
                                                                                                                                                            float var166 = var165.nextFloat();
                                                                                                                                                            float var127 = var126
                                                                                                                                                                + var166;
                                                                                                                                                            var50.setPitch(
                                                                                                                                                                var127
                                                                                                                                                            );
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != 892261105
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1263;
                                                                                                                                                            }

                                                                                                                                                            var198 ^= 811474426;
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != -1210172128
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1383;
                                                                                                                                                            }

                                                                                                                                                            var198 = m1332(
                                                                                                                                                                var198,
                                                                                                                                                                1002512204
                                                                                                                                                            );

                                                                                                                                                            try {
                                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var198
                                                                                                                                                                    )
                                                                                                                                                                    != 128067963
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    throw null;
                                                                                                                                                                }

                                                                                                                                                                throw new IOException();
                                                                                                                                                            } catch (IOException var205) {
                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                    var198
                                                                                                                                                                )) {
                                                                                                                                                                    case -742274470:
                                                                                                                                                                        var198 = m1332(
                                                                                                                                                                            var198,
                                                                                                                                                                            1217342580
                                                                                                                                                                        );
                                                                                                                                                                        break;
                                                                                                                                                                    case 1775683393:
                                                                                                                                                                        var198 = 1070452183
                                                                                                                                                                            ^ var198;
                                                                                                                                                                        break;
                                                                                                                                                                    default:
                                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                                            "Error in hash"
                                                                                                                                                                        );
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != -1749505544
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1382;
                                                                                                                                                            }

                                                                                                                                                            var198 ^= 2005674380;
                                                                                                                                                        } else {
                                                                                                                                                            label1239:
                                                                                                                                                            while (true) {
                                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var198
                                                                                                                                                                )) {
                                                                                                                                                                    case 98341537:
                                                                                                                                                                        var198 ^= 1098247508;
                                                                                                                                                                        break label1239;
                                                                                                                                                                    case 205090469:
                                                                                                                                                                    default:
                                                                                                                                                                        break label1383;
                                                                                                                                                                    case 698031766:
                                                                                                                                                                        break label1239;
                                                                                                                                                                    case 935834024:
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }

                                                                                                                                                        AutoPot var51 = this;
                                                                                                                                                        TimerUtil var52 = var51.f1538;
                                                                                                                                                        var52.reset();
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var198
                                                                                                                                                            )
                                                                                                                                                            != 735700379
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1261;
                                                                                                                                                        }

                                                                                                                                                        var198 ^= 1795051598;
                                                                                                                                                        byte var53 = (byte)(
                                                                                                                                                            260402429
                                                                                                                                                                ^ var198
                                                                                                                                                        );
                                                                                                                                                        isPotting = (var53 != 0);
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var198
                                                                                                                                                            )
                                                                                                                                                            != 2083219432
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1272;
                                                                                                                                                        }

                                                                                                                                                        label1180:
                                                                                                                                                        while (true) {
                                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                var198
                                                                                                                                                            )) {
                                                                                                                                                                case 210281782:
                                                                                                                                                                    break label1180;
                                                                                                                                                                case 236096687:
                                                                                                                                                                    var198 ^= 1252786145;
                                                                                                                                                                    break label1180;
                                                                                                                                                                case 797759741:
                                                                                                                                                                    break;
                                                                                                                                                                case 1842115424:
                                                                                                                                                                default:
                                                                                                                                                                    break label1382;
                                                                                                                                                            }
                                                                                                                                                        }

                                                                                                                                                        try {
                                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != 101349416
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                throw null;
                                                                                                                                                            }

                                                                                                                                                            throw new IOException();
                                                                                                                                                        } catch (IOException var204) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var198
                                                                                                                                                            )) {
                                                                                                                                                                case 695507170:
                                                                                                                                                                    var198 ^= 886305577;
                                                                                                                                                                    break;
                                                                                                                                                                case 1458567608:
                                                                                                                                                                    var198 ^= 2065735426;
                                                                                                                                                                    break;
                                                                                                                                                                default:
                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }
                                                                                                                                                        }

                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var198
                                                                                                                                                            )
                                                                                                                                                            != -1880424021
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1267;
                                                                                                                                                        }

                                                                                                                                                        var198 = m1332(
                                                                                                                                                            var198,
                                                                                                                                                            1484746535
                                                                                                                                                        );
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }

                                                                                                                            Minecraft var54 = mc;
                                                                                                                            EntityPlayerSP var55 = var54.thePlayer;
                                                                                                                            Potion var128 = Potion.regeneration;
                                                                                                                            byte var56 = (byte)((var55.isPotionActive(
                                                                                                                                var128
                                                                                                                            )) ? 1 : 0);


                                                                                                                            if (var56
                                                                                                                                != (
                                                                                                                                    696389394
                                                                                                                                        ^ var198
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                label1123:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var198
                                                                                                                                    )) {
                                                                                                                                        case 7066800:
                                                                                                                                            var198 ^= 225272734;
                                                                                                                                            break label1123;
                                                                                                                                        case 1136442471:
                                                                                                                                            break;
                                                                                                                                        case 1421350889:
                                                                                                                                            break label1123;
                                                                                                                                        case 1632860830:
                                                                                                                                        default:
                                                                                                                                            break label1258;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var198
                                                                                                                                    )
                                                                                                                                    != 1276147857
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1385;
                                                                                                                                }

                                                                                                                                var198 ^= 124226983;
                                                                                                                                Minecraft var57 = mc;
                                                                                                                                EntityPlayerSP var58 = var57.thePlayer;
                                                                                                                                float var59 = var58.getHealth();
                                                                                                                                double var60 = var59;
                                                                                                                                AutoPot var167 = this;
                                                                                                                                NumberSetting var168 = var167.f1536;
                                                                                                                                Double var169 = var168.getValue();
                                                                                                                                double var170 = var169;
                                                                                                                                double var322;
                                                                                                                                int var62 = (
                                                                                                                                            var322 = var60
                                                                                                                                                - var170
                                                                                                                                        )
                                                                                                                                        == 0.0
                                                                                                                                    ? 0
                                                                                                                                    : (
                                                                                                                                        var322
                                                                                                                                                < 0.0
                                                                                                                                            ? -1
                                                                                                                                            : 1
                                                                                                                                    );
                                                                                                                                if (var62
                                                                                                                                    > (
                                                                                                                                        786793141
                                                                                                                                            ^ var198
                                                                                                                                    )
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var198 = m1332(
                                                                                                                                        var198,
                                                                                                                                        168488505
                                                                                                                                    );
                                                                                                                                } else {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != 1999377833
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1264;
                                                                                                                                    }

                                                                                                                                    var198 ^= 1761043211;
                                                                                                                                    AutoPot var63 = this;
                                                                                                                                    TimerUtil var64 = var63.f1538;
                                                                                                                                    AutoPot var129 = this;
                                                                                                                                    NumberSetting var130 = var129.f1535;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != 815205874
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1384;
                                                                                                                                    }

                                                                                                                                    var198 ^= 1940219768;
                                                                                                                                    Double var131 = var130.getValue();
                                                                                                                                    long var132 = var131.longValue();
                                                                                                                                    byte var65 = (byte)((var64.hasTimeElapsed(
                                                                                                                                        var132
                                                                                                                                    )) ? 1 : 0);


                                                                                                                                    if (var65
                                                                                                                                        == (
                                                                                                                                            901220038
                                                                                                                                                ^ var198
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        label1129:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var198
                                                                                                                                            )) {
                                                                                                                                                case 135504040:
                                                                                                                                                    var198 ^= 291039818;
                                                                                                                                                    break label1129;
                                                                                                                                                case 1284242283:
                                                                                                                                                    break;
                                                                                                                                                case 1684132680:
                                                                                                                                                default:
                                                                                                                                                    break label1275;
                                                                                                                                                case 1974796818:
                                                                                                                                                    break label1129;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var198
                                                                                                                                            )
                                                                                                                                            != -1380174287
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1260;
                                                                                                                                        }

                                                                                                                                        var198 ^= 1457424735;
                                                                                                                                        AutoPot var66 = this;
                                                                                                                                        byte var67 = (byte)((var66.m1321()) ? 1 : 0);
                                                                                                                                        if (var67
                                                                                                                                            == (
                                                                                                                                                1667829657
                                                                                                                                                    ^ var198
                                                                                                                                            )
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            var198 ^= 1816352230;
                                                                                                                                            AutoPot var68 = this;
                                                                                                                                            var68.m1325();
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var198
                                                                                                                                                )
                                                                                                                                                != 2035471352
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1383;
                                                                                                                                            }

                                                                                                                                            var198 ^= 734344947;
                                                                                                                                        } else {
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var198
                                                                                                                                                )
                                                                                                                                                != 457735371
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1266;
                                                                                                                                            }

                                                                                                                                            var198 = 1063241787
                                                                                                                                                ^ var198;
                                                                                                                                            byte var92 = (byte)(
                                                                                                                                                1547093894
                                                                                                                                                    ^ var198
                                                                                                                                            );
                                                                                                                                            int var195 = var92;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var198
                                                                                                                                                )
                                                                                                                                                != -508150510
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1277;
                                                                                                                                            }

                                                                                                                                            var198 = 707027416
                                                                                                                                                ^ var198;

                                                                                                                                            label1172:
                                                                                                                                            while (true) {
                                                                                                                                                int var93 = var195;
                                                                                                                                                byte var151 = (byte)(
                                                                                                                                                    1980933719
                                                                                                                                                        ^ var198
                                                                                                                                                );
                                                                                                                                                if (var93
                                                                                                                                                    < var151
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != -1332399149
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1278;
                                                                                                                                                    }

                                                                                                                                                    var198 ^= 937570009;
                                                                                                                                                    AutoPot var94 = this;
                                                                                                                                                    Minecraft var152 = mc;
                                                                                                                                                    EntityPlayerSP var153 = var152.thePlayer;
                                                                                                                                                    Container var154 = var153.inventoryContainer;
                                                                                                                                                    int var181 = var195;
                                                                                                                                                    Slot var155 = var154.getSlot(
                                                                                                                                                        var181
                                                                                                                                                    );
                                                                                                                                                    ItemStack var156 = var155.getStack();
                                                                                                                                                    byte var95 = (byte)((var94.m1328(
                                                                                                                                                        var156
                                                                                                                                                    )) ? 1 : 0);


                                                                                                                                                    if (var95
                                                                                                                                                        == (
                                                                                                                                                            1106282659
                                                                                                                                                                ^ var198
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var198 ^= 1273390519;
                                                                                                                                                        var195 += 169274645
                                                                                                                                                            ^ var198;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var198
                                                                                                                                                            )
                                                                                                                                                            != 1354197152
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1266;
                                                                                                                                                        }

                                                                                                                                                        var198 = 1550548385
                                                                                                                                                            ^ var198;

                                                                                                                                                        try {
                                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != 127082019
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                throw null;
                                                                                                                                                            }

                                                                                                                                                            throw new IllegalAccessException();
                                                                                                                                                        } catch (IllegalAccessException var207) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var198
                                                                                                                                                            )) {
                                                                                                                                                                case -1276344918:
                                                                                                                                                                    var198 = 1734093135
                                                                                                                                                                        ^ var198;
                                                                                                                                                                    break;
                                                                                                                                                                case 1134394209:
                                                                                                                                                                    var198 = 424810134
                                                                                                                                                                        ^ var198;
                                                                                                                                                                    break;
                                                                                                                                                                default:
                                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != -1995583535
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1382;
                                                                                                                                                            }

                                                                                                                                                            var198 ^= 1194532736;
                                                                                                                                                            continue;
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != 260326682
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1256;
                                                                                                                                                    }

                                                                                                                                                    var198 ^= 351165666;
                                                                                                                                                    byte var96 = (byte)(
                                                                                                                                                        1428083776
                                                                                                                                                            ^ var198
                                                                                                                                                    );
                                                                                                                                                    isPotting = (var96 != 0);
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != -1460231670
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1382;
                                                                                                                                                    }

                                                                                                                                                    var198 = 1509394884
                                                                                                                                                        ^ var198;
                                                                                                                                                    AutoPot var97 = this;
                                                                                                                                                    Minecraft var157 = mc;
                                                                                                                                                    EntityPlayerSP var158 = var157.thePlayer;
                                                                                                                                                    float var159 = var158.rotationPitch;
                                                                                                                                                    var97.f1539 = var159;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != 1732963368
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        do {
                                                                                                                                                            while (
                                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var198
                                                                                                                                                                    )
                                                                                                                                                                    != 1732963368
                                                                                                                                                            ) {
                                                                                                                                                            }
                                                                                                                                                        } while (
                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var198
                                                                                                                                                                )
                                                                                                                                                                != (
                                                                                                                                                                    334521510
                                                                                                                                                                        ^ var198
                                                                                                                                                                )
                                                                                                                                                        );

                                                                                                                                                        int var246 = 1092114345
                                                                                                                                                            ^ var198;
                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                            "double"
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    var198 = 2125130801
                                                                                                                                                        ^ var198;
                                                                                                                                                    AutoPot var98 = this;
                                                                                                                                                    int var160 = var8;
                                                                                                                                                    int var182 = var195;
                                                                                                                                                    var98.m1318(
                                                                                                                                                        var160,
                                                                                                                                                        var182
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != -1843556957
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1384;
                                                                                                                                                    }

                                                                                                                                                    var198 = 1568008882
                                                                                                                                                        ^ var198;
                                                                                                                                                    Location var99 = par0;
                                                                                                                                                    float var161 = -90.0F;
                                                                                                                                                    ThreadLocalRandom var183 = ThreadLocalRandom.current();
                                                                                                                                                    float var184 = var183.nextFloat();
                                                                                                                                                    float var162 = var161
                                                                                                                                                        + var184;
                                                                                                                                                    var99.setPitch(
                                                                                                                                                        var162
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != 2041763889
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1255;
                                                                                                                                                    }

                                                                                                                                                    var198 = 430247601
                                                                                                                                                        ^ var198;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != -1264931399
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1275;
                                                                                                                                                    }

                                                                                                                                                    var198 = 1501537735
                                                                                                                                                        ^ var198;

                                                                                                                                                    try {
                                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                var198
                                                                                                                                                            )
                                                                                                                                                            != 148602421
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            throw null;
                                                                                                                                                        }

                                                                                                                                                        throw new IllegalAccessException();
                                                                                                                                                    } catch (IllegalAccessException var203) {
                                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                            var198
                                                                                                                                                        )) {
                                                                                                                                                            case 20675944:
                                                                                                                                                                var198 = 2083304527
                                                                                                                                                                    ^ var198;
                                                                                                                                                                break;
                                                                                                                                                            case 2137490307:
                                                                                                                                                                var198 = 333917074
                                                                                                                                                                    ^ var198;
                                                                                                                                                                break;
                                                                                                                                                            default:
                                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                                    "Error in hash"
                                                                                                                                                                );
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != -530653421
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label1397;
                                                                                                                                                    }

                                                                                                                                                    var198 = m1332(
                                                                                                                                                        var198,
                                                                                                                                                        69851321
                                                                                                                                                    );
                                                                                                                                                } else {
                                                                                                                                                    label987:
                                                                                                                                                    while (true) {
                                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                            var198
                                                                                                                                                        )) {
                                                                                                                                                            case 50223788:
                                                                                                                                                                break;
                                                                                                                                                            case 79975582:
                                                                                                                                                                var198 ^= 238069025;
                                                                                                                                                            case 1831811879:
                                                                                                                                                                break label987;
                                                                                                                                                            case 2057375626:
                                                                                                                                                            default:
                                                                                                                                                                break label1385;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                AutoPot var100 = this;
                                                                                                                                                TimerUtil var101 = var100.f1538;
                                                                                                                                                var101.reset();
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var198
                                                                                                                                                    )
                                                                                                                                                    != -1055909157
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1384;
                                                                                                                                                }

                                                                                                                                                var198 ^= 938000858;
                                                                                                                                                byte var102 = (byte)(
                                                                                                                                                    1338688129
                                                                                                                                                        ^ var198
                                                                                                                                                );
                                                                                                                                                isPotting = (var102 != 0);
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var198
                                                                                                                                                    )
                                                                                                                                                    != 2119570442
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label1267;
                                                                                                                                                }

                                                                                                                                                while (true) {
                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var198
                                                                                                                                                    )) {
                                                                                                                                                        case 177772307:
                                                                                                                                                            var198 ^= 369036602;
                                                                                                                                                        case 378223610:
                                                                                                                                                            try {
                                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                        var198
                                                                                                                                                                    )
                                                                                                                                                                    != 247994447
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    throw null;
                                                                                                                                                                }

                                                                                                                                                                throw new IOException();
                                                                                                                                                            } catch (IOException var202) {
                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                    var198
                                                                                                                                                                )) {
                                                                                                                                                                    case -777093670:
                                                                                                                                                                        var198 = 429937767
                                                                                                                                                                            ^ var198;
                                                                                                                                                                        break;
                                                                                                                                                                    case 827426482:
                                                                                                                                                                        var198 = 96447242
                                                                                                                                                                            ^ var198;
                                                                                                                                                                        break;
                                                                                                                                                                    default:
                                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                                            "Error in hash"
                                                                                                                                                                        );
                                                                                                                                                                }

                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var198
                                                                                                                                                                    )
                                                                                                                                                                    != 481091298
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    while (true) {
                                                                                                                                                                        while (
                                                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                    var198
                                                                                                                                                                                )
                                                                                                                                                                                != 1458567608
                                                                                                                                                                        ) {
                                                                                                                                                                        }

                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                var198
                                                                                                                                                                            )
                                                                                                                                                                            == (
                                                                                                                                                                                1986494843
                                                                                                                                                                                    ^ var198
                                                                                                                                                                            )
                                                                                                                                                                            )
                                                                                                                                                                         {
                                                                                                                                                                            int var254 = 910834002
                                                                                                                                                                                ^ var198;
                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var198
                                                                                                                                                                                    )
                                                                                                                                                                                    == 20675944
                                                                                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                        var198
                                                                                                                                                                                    )
                                                                                                                                                                                    == (
                                                                                                                                                                                        2123237201
                                                                                                                                                                                            ^ var198
                                                                                                                                                                                    )
                                                                                                                                                                                )
                                                                                                                                                                             {
                                                                                                                                                                                var254 = 658703344
                                                                                                                                                                                    ^ var198;
                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                            var198
                                                                                                                                                                                        )
                                                                                                                                                                                        == 481091298
                                                                                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                            var198
                                                                                                                                                                                        )
                                                                                                                                                                                        == (
                                                                                                                                                                                            156551193
                                                                                                                                                                                                ^ var198
                                                                                                                                                                                        )
                                                                                                                                                                                    )
                                                                                                                                                                                 {
                                                                                                                                                                                    var254 = 76485622
                                                                                                                                                                                        ^ var198;
                                                                                                                                                                                    throw new IOException(
                                                                                                                                                                                        "double"
                                                                                                                                                                                    );
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }

                                                                                                                                                                var198 = m1332(
                                                                                                                                                                    var198,
                                                                                                                                                                    1736111952
                                                                                                                                                                );
                                                                                                                                                                break label1172;
                                                                                                                                                            }
                                                                                                                                                        case 1193586864:
                                                                                                                                                        default:
                                                                                                                                                            break label1278;
                                                                                                                                                        case 1194932589:
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }

                                                                                                                            Minecraft var69 = mc;
                                                                                                                            EntityPlayerSP var70 = var69.thePlayer;
                                                                                                                            float var71 = var70.getHealth();
                                                                                                                            double var72 = var71;
                                                                                                                            AutoPot var172 = this;
                                                                                                                            NumberSetting var173 = var172.f1536;
                                                                                                                            Double var174 = var173.getValue();
                                                                                                                            double var175 = var174;
                                                                                                                            double var323;
                                                                                                                            int var74 = (
                                                                                                                                        var323 = var72
                                                                                                                                            - var175
                                                                                                                                    )
                                                                                                                                    == 0.0
                                                                                                                                ? 0
                                                                                                                                : (
                                                                                                                                    var323
                                                                                                                                            < 0.0
                                                                                                                                        ? -1
                                                                                                                                        : 1
                                                                                                                                );
                                                                                                                            if (var74
                                                                                                                                > (
                                                                                                                                    619670668
                                                                                                                                        ^ var198
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var198 = 773317632
                                                                                                                                    ^ var198;
                                                                                                                                return;
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                != 662398049
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1386;
                                                                                                                            }

                                                                                                                            var198 = 245353496
                                                                                                                                ^ var198;
                                                                                                                            AutoPot var75 = this;
                                                                                                                            TimerUtil var76 = var75.f1538;
                                                                                                                            AutoPot var134 = this;
                                                                                                                            NumberSetting var135 = var134.f1535;
                                                                                                                            Double var136 = var135.getValue();
                                                                                                                            long var137 = var136.longValue();
                                                                                                                            byte var77 = (byte)((var76.hasTimeElapsed(
                                                                                                                                var137
                                                                                                                            )) ? 1 : 0);


                                                                                                                            if (var77
                                                                                                                                == (
                                                                                                                                    712024212
                                                                                                                                        ^ var198
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var198 = 545794072
                                                                                                                                    ^ var198;
                                                                                                                                return;
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                != 1401226401
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var198
                                                                                                                                            )
                                                                                                                                            != 1401226401
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            1073964993
                                                                                                                                                ^ var198
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var313 = 180359795
                                                                                                                                    ^ var198;
                                                                                                                                throw new IOException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var198 = 730840111
                                                                                                                                ^ var198;
                                                                                                                            AutoPot var78 = this;
                                                                                                                            byte var79 = (byte)((var78.m1320()) ? 1 : 0);
                                                                                                                            if (var79
                                                                                                                                == (
                                                                                                                                    33496251
                                                                                                                                        ^ var198
                                                                                                                                )
                                                                                                                                )
                                                                                                                             {
                                                                                                                                var198 = m1332(
                                                                                                                                    var198,
                                                                                                                                    1426817578
                                                                                                                                );
                                                                                                                                AutoPot var80 = this;
                                                                                                                                var80.m1324();
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var198
                                                                                                                                    )
                                                                                                                                    == -1482361718
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var198 = m1332(
                                                                                                                                        var198,
                                                                                                                                        1609400487
                                                                                                                                    );

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var198
                                                                                                                                            )
                                                                                                                                            != 92316049
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new IOException();
                                                                                                                                    } catch (IOException var199) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var198
                                                                                                                                        )) {
                                                                                                                                            case 1206294000:
                                                                                                                                                var198 = m1332(
                                                                                                                                                    var198,
                                                                                                                                                    2076302304
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            case 1489564080:
                                                                                                                                                var198 = m1332(
                                                                                                                                                    var198,
                                                                                                                                                    2015631208
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new RuntimeException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var198
                                                                                                                                            )
                                                                                                                                            != -1712829709
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            do {
                                                                                                                                                while (
                                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var198
                                                                                                                                                        )
                                                                                                                                                        != -1712829709
                                                                                                                                                ) {
                                                                                                                                                }
                                                                                                                                            } while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var198
                                                                                                                                                    )
                                                                                                                                                    != (
                                                                                                                                                        836946306
                                                                                                                                                            ^ var198
                                                                                                                                                    )
                                                                                                                                            );

                                                                                                                                            int var312 = 880314450
                                                                                                                                                ^ var198;
                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                "double"
                                                                                                                                            );
                                                                                                                                        }

                                                                                                                                        var198 = m1332(
                                                                                                                                            var198,
                                                                                                                                            2042986962
                                                                                                                                        );
                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                break label1260;
                                                                                                                            }

                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                != 267970008
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1261;
                                                                                                                            }

                                                                                                                            var198 = 469455754
                                                                                                                                ^ var198;
                                                                                                                            byte var81 = (byte)(
                                                                                                                                436490005
                                                                                                                                    ^ var198
                                                                                                                            );
                                                                                                                            int var194 = var81;
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                != -803047032
                                                                                                                                )
                                                                                                                             {
                                                                                                                                break label1262;
                                                                                                                            }

                                                                                                                            var198 = 2100369581
                                                                                                                                ^ var198;

                                                                                                                            while (true) {
                                                                                                                                int var82 = var194;
                                                                                                                                byte var139 = (byte)(
                                                                                                                                    1731549105
                                                                                                                                        ^ var198
                                                                                                                                );
                                                                                                                                if (var82
                                                                                                                                    < var139
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != 967490787
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1265;
                                                                                                                                    }

                                                                                                                                    var198 ^= 1513863065;
                                                                                                                                    AutoPot var83 = this;
                                                                                                                                    Minecraft var140 = mc;
                                                                                                                                    EntityPlayerSP var141 = var140.thePlayer;
                                                                                                                                    Container var142 = var141.inventoryContainer;
                                                                                                                                    int var177 = var194;
                                                                                                                                    Slot var143 = var142.getSlot(
                                                                                                                                        var177
                                                                                                                                    );
                                                                                                                                    ItemStack var144 = var143.getStack();
                                                                                                                                    byte var84 = (byte)((var83.m1327(
                                                                                                                                        var144
                                                                                                                                    )) ? 1 : 0);


                                                                                                                                    if (var84
                                                                                                                                        == (
                                                                                                                                            1024385029
                                                                                                                                                ^ var198
                                                                                                                                        )
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        label1002:
                                                                                                                                        while (true) {
                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var198
                                                                                                                                            )) {
                                                                                                                                                case 105705223:
                                                                                                                                                    var198 ^= 204860579;
                                                                                                                                                case 918393624:
                                                                                                                                                    break label1002;
                                                                                                                                                case 1052383785:
                                                                                                                                                    break;
                                                                                                                                                case 1093766182:
                                                                                                                                                default:
                                                                                                                                                    break label1266;
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        var194 += 825953447
                                                                                                                                            ^ var198;
                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var198
                                                                                                                                            )
                                                                                                                                            != -1982307023
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            break label1267;
                                                                                                                                        }

                                                                                                                                        var198 = m1332(
                                                                                                                                            var198,
                                                                                                                                            615215339
                                                                                                                                        );

                                                                                                                                        try {
                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var198
                                                                                                                                                )
                                                                                                                                                != 164095301
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                throw null;
                                                                                                                                            }

                                                                                                                                            throw new IllegalAccessException();
                                                                                                                                        } catch (IllegalAccessException var206) {
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var198
                                                                                                                                            )) {
                                                                                                                                                case -1400642968:
                                                                                                                                                    var198 = 444700180
                                                                                                                                                        ^ var198;
                                                                                                                                                    break;
                                                                                                                                                case -548498472:
                                                                                                                                                    var198 = m1332(
                                                                                                                                                        var198,
                                                                                                                                                        351811618
                                                                                                                                                    );
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    throw new RuntimeException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var198
                                                                                                                                                )
                                                                                                                                                != 2022658760
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label1261;
                                                                                                                                            }

                                                                                                                                            var198 = m1332(
                                                                                                                                                var198,
                                                                                                                                                1747238341
                                                                                                                                            );
                                                                                                                                            continue;
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != -394854359
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var198
                                                                                                                                                    )
                                                                                                                                                    != -394854359
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var198
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    1773602487
                                                                                                                                                        ^ var198
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var275 = 1404648484
                                                                                                                                            ^ var198;
                                                                                                                                        throw new RuntimeException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var198 ^= 1069344972;
                                                                                                                                    byte var85 = (byte)(
                                                                                                                                        45222088
                                                                                                                                            ^ var198
                                                                                                                                    );
                                                                                                                                    isPotting = (var85 != 0);
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != 361776712
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1387;
                                                                                                                                    }

                                                                                                                                    var198 ^= 1910853923;
                                                                                                                                    AutoPot var86 = this;
                                                                                                                                    Minecraft var145 = mc;
                                                                                                                                    EntityPlayerSP var146 = var145.thePlayer;
                                                                                                                                    float var147 = var146.rotationPitch;
                                                                                                                                    var86.f1539 = var147;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != -1699033261
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1267;
                                                                                                                                    }

                                                                                                                                    var198 = 223185399
                                                                                                                                        ^ var198;
                                                                                                                                    AutoPot var87 = this;
                                                                                                                                    int var148 = var8;
                                                                                                                                    int var178 = var194;
                                                                                                                                    var87.m1318(
                                                                                                                                        var148,
                                                                                                                                        var178
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != -254377749
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        do {
                                                                                                                                            while (
                                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var198
                                                                                                                                                    )
                                                                                                                                                    != -254377749
                                                                                                                                            ) {
                                                                                                                                            }
                                                                                                                                        } while (
                                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var198
                                                                                                                                                )
                                                                                                                                                != (
                                                                                                                                                    798229957
                                                                                                                                                        ^ var198
                                                                                                                                                )
                                                                                                                                        );

                                                                                                                                        int var274 = 2027937743
                                                                                                                                            ^ var198;
                                                                                                                                        throw new IOException(
                                                                                                                                            "double"
                                                                                                                                        );
                                                                                                                                    }

                                                                                                                                    var198 = 379412391
                                                                                                                                        ^ var198;
                                                                                                                                    Location var88 = par0;
                                                                                                                                    float var149 = -90.0F;
                                                                                                                                    ThreadLocalRandom var179 = ThreadLocalRandom.current();
                                                                                                                                    float var180 = var179.nextFloat();
                                                                                                                                    float var150 = var149
                                                                                                                                        + var180;
                                                                                                                                    var88.setPitch(
                                                                                                                                        var150
                                                                                                                                    );
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != 1144815059
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1397;
                                                                                                                                    }

                                                                                                                                    var198 = 2099342813
                                                                                                                                        ^ var198;
                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != -1388899528
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1271;
                                                                                                                                    }

                                                                                                                                    label1095:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var198
                                                                                                                                        )) {
                                                                                                                                            case 166937345:
                                                                                                                                                var198 ^= 223165865;
                                                                                                                                                break label1095;
                                                                                                                                            case 649914155:
                                                                                                                                            default:
                                                                                                                                                break label1272;
                                                                                                                                            case 1286331020:
                                                                                                                                                break label1095;
                                                                                                                                            case 1421066564:
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    try {
                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                var198
                                                                                                                                            )
                                                                                                                                            != 4790644
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            throw null;
                                                                                                                                        }

                                                                                                                                        throw new RuntimeException();
                                                                                                                                    } catch (RuntimeException var201) {
                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                            var198
                                                                                                                                        )) {
                                                                                                                                            case -950075792:
                                                                                                                                                var198 = m1332(
                                                                                                                                                    var198,
                                                                                                                                                    1020037234
                                                                                                                                                );
                                                                                                                                                break;
                                                                                                                                            case 1883685339:
                                                                                                                                                var198 ^= 1244630919;
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                throw new IOException(
                                                                                                                                                    "Error in hash"
                                                                                                                                                );
                                                                                                                                        }
                                                                                                                                    }

                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != 557497825
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        break label1267;
                                                                                                                                    }

                                                                                                                                    label1024:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var198
                                                                                                                                        )) {
                                                                                                                                            case 101457371:
                                                                                                                                                var198 ^= 1134723235;
                                                                                                                                                break label1024;
                                                                                                                                            case 533098695:
                                                                                                                                            default:
                                                                                                                                                break label1267;
                                                                                                                                            case 939136241:
                                                                                                                                                break label1024;
                                                                                                                                            case 1305917771:
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    label1103:
                                                                                                                                    while (true) {
                                                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var198
                                                                                                                                        )) {
                                                                                                                                            case 133643915:
                                                                                                                                                var198 ^= 11567235;
                                                                                                                                            case 576963049:
                                                                                                                                                break label1103;
                                                                                                                                            case 1167679477:
                                                                                                                                            default:
                                                                                                                                                break label1263;
                                                                                                                                            case 1969650114:
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                AutoPot var89 = this;
                                                                                                                                TimerUtil var90 = var89.f1538;
                                                                                                                                var90.reset();
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var198
                                                                                                                                    )
                                                                                                                                    != 1009694971
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1264;
                                                                                                                                }

                                                                                                                                var198 ^= 746880848;
                                                                                                                                byte var91 = (byte)(
                                                                                                                                    1258399823
                                                                                                                                        ^ var198
                                                                                                                                );
                                                                                                                                isPotting = (var91 != 0);
                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var198
                                                                                                                                    )
                                                                                                                                    != 1477263994
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    break label1265;
                                                                                                                                }

                                                                                                                                label1087:
                                                                                                                                while (true) {
                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                        var198
                                                                                                                                    )) {
                                                                                                                                        case 22248728:
                                                                                                                                            var198 ^= 1056351200;
                                                                                                                                            break label1087;
                                                                                                                                        case 869576810:
                                                                                                                                        default:
                                                                                                                                            break label1387;
                                                                                                                                        case 1050643356:
                                                                                                                                            break;
                                                                                                                                        case 1691271491:
                                                                                                                                            break label1087;
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                try {
                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != 76469076
                                                                                                                                        )
                                                                                                                                     {
                                                                                                                                        throw null;
                                                                                                                                    }

                                                                                                                                    throw new RuntimeException();
                                                                                                                                } catch (RuntimeException var200) {
                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                        var198
                                                                                                                                    )) {
                                                                                                                                        case -1346871941:
                                                                                                                                            var198 = 2037313204
                                                                                                                                                ^ var198;
                                                                                                                                            break;
                                                                                                                                        case 634937160:
                                                                                                                                            var198 = 136507122
                                                                                                                                                ^ var198;
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            throw new IllegalAccessException(
                                                                                                                                                "Error in hash"
                                                                                                                                            );
                                                                                                                                    }
                                                                                                                                }

                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var198
                                                                                                                                    )
                                                                                                                                    == 1691298008
                                                                                                                                    )
                                                                                                                                 {
                                                                                                                                    var198 = 107048343
                                                                                                                                        ^ var198;
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                break label1281;
                                                                                                                            }
                                                                                                                        }

                                                                                                                        label1138:
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var198
                                                                                                                            )) {
                                                                                                                                case 256389229:
                                                                                                                                    var198 ^= 1745393562;
                                                                                                                                    break label1138;
                                                                                                                                case 707503453:
                                                                                                                                default:
                                                                                                                                    break label1256;
                                                                                                                                case 1348017889:
                                                                                                                                    break;
                                                                                                                                case 1483246652:
                                                                                                                                    break label1138;
                                                                                                                            }
                                                                                                                        }

                                                                                                                        Location var104 = par0;
                                                                                                                        byte var105 = var104.isPost();
                                                                                                                        if (var105
                                                                                                                            == (
                                                                                                                                2016259694
                                                                                                                                    ^ var198
                                                                                                                            )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var198 = 1926571746
                                                                                                                                ^ var198;
                                                                                                                            return;
                                                                                                                        }

                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var198
                                                                                                                            )
                                                                                                                            == -1049791629
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var198 = 969289751
                                                                                                                                ^ var198;
                                                                                                                            byte var106 = (byte)(
                                                                                                                                1105960569
                                                                                                                                    ^ var198
                                                                                                                            );
                                                                                                                            isPotting = (var106 != 0);
                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                != 257749962
                                                                                                                                )
                                                                                                                             {
                                                                                                                                do {
                                                                                                                                    while (
                                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var198
                                                                                                                                            )
                                                                                                                                            != 257749962
                                                                                                                                    ) {
                                                                                                                                    }
                                                                                                                                } while (
                                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                            var198
                                                                                                                                        )
                                                                                                                                        != (
                                                                                                                                            1682545340
                                                                                                                                                ^ var198
                                                                                                                                        )
                                                                                                                                );

                                                                                                                                int var238 = 684140795
                                                                                                                                    ^ var198;
                                                                                                                                throw new RuntimeException(
                                                                                                                                    "double"
                                                                                                                                );
                                                                                                                            }

                                                                                                                            var198 = 1259542261
                                                                                                                                ^ var198;
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        break label1387;
                                                                                                                    } else {
                                                                                                                        label1010:
                                                                                                                        while (true) {
                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                var198
                                                                                                                            )) {
                                                                                                                                case 176717710:
                                                                                                                                    var198 = 424357249
                                                                                                                                        ^ var198;
                                                                                                                                    return;
                                                                                                                                case 1796366091:
                                                                                                                                    return;
                                                                                                                                case 2001075342:
                                                                                                                                default:
                                                                                                                                    break label1010;
                                                                                                                                case 2075778355:
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }

                                                                                                                    do {
                                                                                                                        while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                != -252032584
                                                                                                                        ) {
                                                                                                                        }
                                                                                                                    } while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var198
                                                                                                                            )
                                                                                                                            != (
                                                                                                                                1473169775
                                                                                                                                    ^ var198
                                                                                                                            )
                                                                                                                    );

                                                                                                                    int var242 = 1088718966
                                                                                                                        ^ var198;
                                                                                                                    throw new RuntimeException(
                                                                                                                        "double"
                                                                                                                    );
                                                                                                                }

                                                                                                                while (true) {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var198
                                                                                                                            )
                                                                                                                            != -101677319
                                                                                                                    ) {
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var198
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            287820526
                                                                                                                                ^ var198
                                                                                                                        )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        int var320 = 906471986
                                                                                                                            ^ var198;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                == 1401354872
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    2066420660
                                                                                                                                        ^ var198
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var320 = 1399214141
                                                                                                                                ^ var198;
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
                                                                                                                            var198
                                                                                                                        )
                                                                                                                        != 2041763889
                                                                                                                ) {
                                                                                                                }

                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var198
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        585383432
                                                                                                                            ^ var198
                                                                                                                    )) {
                                                                                                                    int var317 = 1107966923
                                                                                                                        ^ var198;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var198
                                                                                                                            )
                                                                                                                            == 1977044275
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var198
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                1914718402
                                                                                                                                    ^ var198
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var317 = 288524975
                                                                                                                            ^ var198;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                == 901566883
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    807127567
                                                                                                                                        ^ var198
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var317 = 1257431695
                                                                                                                                ^ var198;
                                                                                                                            throw new IOException(
                                                                                                                                "double"
                                                                                                                            );
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }

                                                                                                        do {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var198
                                                                                                                    )
                                                                                                                    != 260326682
                                                                                                            ) {
                                                                                                            }
                                                                                                        } while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var198
                                                                                                                )
                                                                                                                != (
                                                                                                                    472226253
                                                                                                                        ^ var198
                                                                                                                )
                                                                                                        );

                                                                                                        int var247 = 1916873441
                                                                                                            ^ var198;
                                                                                                        throw new IllegalAccessException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }

                                                                                                    while (true) {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var198
                                                                                                                )
                                                                                                                != -11891293
                                                                                                        ) {
                                                                                                        }

                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var198
                                                                                                            )
                                                                                                            == (
                                                                                                                867862752
                                                                                                                    ^ var198
                                                                                                            )) {
                                                                                                            int var292 = 1102477922
                                                                                                                ^ var198;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var198
                                                                                                                    )
                                                                                                                    == -742274470
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var198
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        127683021
                                                                                                                            ^ var198
                                                                                                                    )) {
                                                                                                                var292 = 570913449
                                                                                                                    ^ var198;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var198
                                                                                                                        )
                                                                                                                        == 361776712
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var198
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            898393842
                                                                                                                                ^ var198
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var292 = 944359249
                                                                                                                        ^ var198;
                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var198
                                                                                                                            )
                                                                                                                            == 988784905
                                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var198
                                                                                                                            )
                                                                                                                            == (
                                                                                                                                1809699002
                                                                                                                                    ^ var198
                                                                                                                            )
                                                                                                                        )
                                                                                                                     {
                                                                                                                        var292 = 1426888184
                                                                                                                            ^ var198;
                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                == -1049791629
                                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var198
                                                                                                                                )
                                                                                                                                == (
                                                                                                                                    157566024
                                                                                                                                        ^ var198
                                                                                                                                )
                                                                                                                            )
                                                                                                                         {
                                                                                                                            var292 = 1810635415
                                                                                                                                ^ var198;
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

                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var198
                                                                                                            )
                                                                                                            != 544640825
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var198
                                                                                                        )
                                                                                                        != (
                                                                                                            1817011972
                                                                                                                ^ var198
                                                                                                        )
                                                                                                );

                                                                                                int var268 = 1522602845
                                                                                                    ^ var198;
                                                                                                throw new RuntimeException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var198
                                                                                                        )
                                                                                                        != 497802728
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var198
                                                                                                    )
                                                                                                    == (
                                                                                                        1667225327
                                                                                                            ^ var198
                                                                                                    )) {
                                                                                                    int var314 = 1994661687
                                                                                                        ^ var198;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var198
                                                                                                            )
                                                                                                            == 662398049
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var198
                                                                                                            )
                                                                                                            == (
                                                                                                                2094185136
                                                                                                                    ^ var198
                                                                                                            )) {
                                                                                                        var314 = 462069214
                                                                                                            ^ var198;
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
                                                                                                        var198
                                                                                                    )
                                                                                                    != -1482361718
                                                                                            ) {
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var198
                                                                                                )
                                                                                                == (1117830912 ^ var198)
                                                                                                )
                                                                                             {
                                                                                                int var309 = 738742221
                                                                                                    ^ var198;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var198
                                                                                                        )
                                                                                                        == 143425009
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var198
                                                                                                        )
                                                                                                        == (
                                                                                                            1727088586
                                                                                                                ^ var198
                                                                                                        )) {
                                                                                                    var309 = 317376186
                                                                                                        ^ var198;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var198
                                                                                                            )
                                                                                                            == -1380174287
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var198
                                                                                                            )
                                                                                                            == (
                                                                                                                517743665
                                                                                                                    ^ var198
                                                                                                            )) {
                                                                                                        var309 = 1064177300
                                                                                                            ^ var198;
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
                                                                                                    var198
                                                                                                )
                                                                                                != 735700379
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var198
                                                                                            )
                                                                                            == (1254022603 ^ var198)) {
                                                                                            int var305 = 1069443678
                                                                                                ^ var198;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var198
                                                                                                    )
                                                                                                    == 267970008
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var198
                                                                                                    )
                                                                                                    == (
                                                                                                        1939957319
                                                                                                            ^ var198
                                                                                                    )) {
                                                                                                var305 = 1058413961
                                                                                                    ^ var198;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var198
                                                                                                        )
                                                                                                        == 1955733457
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var198
                                                                                                        )
                                                                                                        == (
                                                                                                            1352444383
                                                                                                                ^ var198
                                                                                                        )) {
                                                                                                    var305 = 869523186
                                                                                                        ^ var198;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var198
                                                                                                            )
                                                                                                            == 2022658760
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var198
                                                                                                            )
                                                                                                            == (
                                                                                                                429852966
                                                                                                                    ^ var198
                                                                                                            )) {
                                                                                                        var305 = 1474529458
                                                                                                            ^ var198;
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
                                                                                                var198
                                                                                            )
                                                                                            != -1650690126
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var198
                                                                                        )
                                                                                        == (281916803 ^ var198)) {
                                                                                        int var303 = 778214788 ^ var198;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var198
                                                                                                )
                                                                                                == -803047032
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var198
                                                                                                )
                                                                                                == (1118748877 ^ var198)
                                                                                            )
                                                                                         {
                                                                                            var303 = 921053484 ^ var198;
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
                                                                                            var198
                                                                                        )
                                                                                        != 892261105
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var198
                                                                                    )
                                                                                    == (788755988 ^ var198)) {
                                                                                    int var288 = 1534045063 ^ var198;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var198
                                                                                            )
                                                                                            == -803317216
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var198
                                                                                            )
                                                                                            == (1173887695 ^ var198)) {
                                                                                        var288 = 1741563847 ^ var198;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var198
                                                                                                )
                                                                                                == 1472480352
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var198
                                                                                                )
                                                                                                == (767680526 ^ var198)
                                                                                            )
                                                                                         {
                                                                                            var288 = 1277655240
                                                                                                ^ var198;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var198
                                                                                                    )
                                                                                                    == -777093670
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var198
                                                                                                    )
                                                                                                    == (
                                                                                                        350317685
                                                                                                            ^ var198
                                                                                                    )) {
                                                                                                var288 = 163761984
                                                                                                    ^ var198;
                                                                                                throw new IOException(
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
                                                                                        var198
                                                                                    )
                                                                                    != 1999377833
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var198
                                                                                )
                                                                                == (1309731038 ^ var198)) {
                                                                                int var301 = 704708453 ^ var198;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var198
                                                                                        )
                                                                                        == 1009694971
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var198
                                                                                        )
                                                                                        == (960710810 ^ var198)) {
                                                                                    var301 = 409232523 ^ var198;
                                                                                    throw new RuntimeException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                                != 1477263994
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                            == (2105194569 ^ var198)) {
                                                                            int var299 = 969147896 ^ var198;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var198
                                                                                    )
                                                                                    == 967490787
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var198
                                                                                    )
                                                                                    == (2062810561 ^ var198)) {
                                                                                var299 = 1914874282 ^ var198;
                                                                                throw new RuntimeException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                            != 1354197152
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                        == (1784663141 ^ var198)) {
                                                                        int var276 = 975488521 ^ var198;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                                == 457735371
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                                == (219830655 ^ var198)) {
                                                                            var276 = 498107654 ^ var198;
                                                                            throw new IOException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                        != 1206294000
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                    == (1175385437 ^ var198)) {
                                                                    int var278 = 781634343 ^ var198;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                            == -1346871941
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                            == (1539496810 ^ var198)) {
                                                                        var278 = 1346497404 ^ var198;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                                == -1699033261
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                                == (2119514949 ^ var198)) {
                                                                            var278 = 411125467 ^ var198;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var198
                                                                                    )
                                                                                    == 2119570442
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var198
                                                                                    )
                                                                                    == (2092401917 ^ var198)) {
                                                                                var278 = 12157696 ^ var198;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var198
                                                                                        )
                                                                                        == 1883685339
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var198
                                                                                        )
                                                                                        == (1608648042 ^ var198)) {
                                                                                    var278 = 374584563 ^ var198;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var198
                                                                                            )
                                                                                            == -463199861
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var198
                                                                                            )
                                                                                            == (1436669103 ^ var198)) {
                                                                                        var278 = 1890025912 ^ var198;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var198
                                                                                                )
                                                                                                == 557497825
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var198
                                                                                                )
                                                                                                == (66732338 ^ var198)) {
                                                                                            var278 = 2117985012
                                                                                                ^ var198;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var198
                                                                                                    )
                                                                                                    == -1982307023
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var198
                                                                                                    )
                                                                                                    == (
                                                                                                        1420985904
                                                                                                            ^ var198
                                                                                                    )) {
                                                                                                var278 = 683778441
                                                                                                    ^ var198;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var198
                                                                                                        )
                                                                                                        == 1134394209
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var198
                                                                                                        )
                                                                                                        == (
                                                                                                            1641268167
                                                                                                                ^ var198
                                                                                                        )) {
                                                                                                    var278 = 790848172
                                                                                                        ^ var198;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var198
                                                                                                            )
                                                                                                            == -1880424021
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var198
                                                                                                            )
                                                                                                            == (
                                                                                                                518443956
                                                                                                                    ^ var198
                                                                                                            )) {
                                                                                                        var278 = 787037748
                                                                                                            ^ var198;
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

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != 1144815059
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                == (1268478440 ^ var198)) {
                                                                int var272 = 1301977828 ^ var198;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                        == -530653421
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                        == (579969929 ^ var198)) {
                                                                    var272 = 259878913 ^ var198;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != -1388899528) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                            == (1513968502 ^ var198)) {
                                                            int var270 = 1029457174 ^ var198;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == -362268990
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                    == (801726171 ^ var198)) {
                                                                var270 = 2121417133 ^ var198;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != 2083219432) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != (706512711 ^ var198)
                                                );

                                                int var269 = 559926614 ^ var198;
                                                throw new IOException("double");
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != 1276147857) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != (1652515701 ^ var198));

                                            int var267 = 2075457226 ^ var198;
                                            throw new RuntimeException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != 815205874) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (1515772723 ^ var198)) {
                                                int var263 = 1825480623 ^ var198;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == -1843556957
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                        == (1194825189 ^ var198)) {
                                                    var263 = 196470573 ^ var198;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == 866773745
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                            == (107503672 ^ var198)) {
                                                        var263 = 2013040499 ^ var198;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == -1055909157
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198)
                                                                == (1353007475 ^ var198)) {
                                                            var263 = 1596993933 ^ var198;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != -1264931399) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != (1555669510 ^ var198));

                                    int var262 = 1091846354 ^ var198;
                                    throw new IllegalAccessException("double");
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != -1210172128) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (1102602516 ^ var198)) {
                                        int var260 = 4342403 ^ var198;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == 2035471352
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (1709629807 ^ var198)) {
                                            var260 = 2029333617 ^ var198;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != -1400642968) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (241555097 ^ var198)) {
                                    int var257 = 1306733679 ^ var198;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == -1337362862
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (864948127 ^ var198)) {
                                        var257 = 693868378 ^ var198;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == -508150510
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (2070495811 ^ var198)) {
                                            var257 = 1744616589 ^ var198;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != -1332399149) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != (917846755 ^ var198));

                        int var253 = 730658960 ^ var198;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != -1460231670) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (1803162338 ^ var198)) {
                            int var248 = 237075714 ^ var198;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == -950075792
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (1966801456 ^ var198)) {
                                var248 = 1797272770 ^ var198;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == -1995583535
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (601310445 ^ var198)) {
                                    var248 = 925899678 ^ var198;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == 1489564080
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (584224929 ^ var198)) {
                                        var248 = 894162012 ^ var198;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == -1749505544
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (1389856985 ^ var198)) {
                                            var248 = 243508425 ^ var198;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != -1913849286) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (1402464292 ^ var198)) {
                        int var243 = 835367131 ^ var198;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == 1208593963
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (710737958 ^ var198)) {
                            var243 = 1231023611 ^ var198;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == -2141812807
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (1698578127 ^ var198)) {
                                var243 = 1362571968 ^ var198;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != 1691298008) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (1290969365 ^ var198)) {
                    int var297 = 526553133 ^ var198;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == 1810430643
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) == (862252962 ^ var198)) {
                        var297 = 1790275742 ^ var198;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != -1383943805) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var198) != (636839864 ^ var198));

            int var10000 = 1766097057 ^ var198;
            throw new IllegalAccessException("double");
        }
    }

    private void m1318(int par0, int par1) {
        int var74;
        label140: {
            label139: {
                var74 = 1497237719 ^ 974559619 ^ 634622686;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 936909906) {
                    var74 = 633182533 ^ var74;
                    Minecraft var3 = mc;
                    EntityPlayerSP var23 = var3.thePlayer;
                    double var24 = var23.posX;
                    double var16 = var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 439670395) {
                        break label139;
                    }

                    var74 = 2028633335 ^ var74;
                    Minecraft var26 = mc;
                    EntityPlayerSP var27 = var26.thePlayer;
                    double var28 = var27.posY;
                    double var18 = var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -580439616) {
                        var74 = 1363061941 ^ var74;
                        Minecraft var30 = mc;
                        EntityPlayerSP var31 = var30.thePlayer;
                        double var32 = var31.posZ;
                        double var20 = var32;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 1418876010) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 1418876010) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != (1550944338 ^ var74));

                            int var89 = 1055171294 ^ var74;
                            throw new RuntimeException("double");
                        }

                        var74 = 41503677 ^ var74;
                        Minecraft var34 = mc;
                        EntityPlayerSP var35 = var34.thePlayer;
                        float var36 = var35.rotationYaw;
                        float var22 = var36;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 1196951938) {
                            break label140;
                        }

                        var74 = 416383532 ^ var74;
                        C03PacketPlayer.C06PacketPlayerPosLook var37 = new C03PacketPlayer.C06PacketPlayerPosLook(var4, var7, var10, var13, var59, var65);
                        double var4 = var16;
                        double var7 = var18;
                        double var10 = var20;
                        float var13 = var22;
                        float var14 = 88.8F;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -2116806430) {
                            break label139;
                        }

                        var74 = 360624453 ^ var74;
                        ThreadLocalRandom var15 = ThreadLocalRandom.current();
                        float var62 = var15.nextFloat();
                        float var59 = var14 + var62;
                        Minecraft var63 = mc;
                        EntityPlayerSP var64 = var63.thePlayer;
                        boolean var65 = var64.onGround;
                        
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 706843338) {
                            var74 ^= 277149544;
                            PacketUtils.sendPacketNoEvent(var37);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1375327862) {
                                var74 ^= 2122124868;
                                AutoPot var38 = this;
                                int var43 = par1;
                                byte var45 = (byte)(733858641 ^ var74);
                                int var44 = var43 - var45;
                                byte var46 = (byte)(733858577 ^ var74);
                                SlotSelector.Lease var39 = SlotSelector.selectSilent(var38, var44, var46);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 1575902121) {
                                    var74 = 1115497247 ^ var74;
                                    C08PacketPlayerBlockPlacement var40 = new C08PacketPlayerBlockPlacement(
                                        var47, var6, var52, var9, var55, var12
                                    );
                                    BlockPos var47 = BlockPos.NEGATIVE;
                                    short var6 = (short)(1774250133 ^ var74);
                                    Minecraft var50 = mc;
                                    EntityPlayerSP var51 = var50.thePlayer;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 1309098835) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 1309098835) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != (1550831716 ^ var74));

                                        int var86 = 142456885 ^ var74;
                                        throw new RuntimeException("double");
                                    }

                                    var74 = 1436549681 ^ var74;
                                    ItemStack var52 = var51.getHeldItem();
                                    float var9 = 0.0F;
                                    float var55 = 0.0F;
                                    float var12 = 0.0F;
                                    
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -486059303) {
                                        break label140;
                                    }

                                    var74 = 978666403 ^ var74;
                                    PacketUtils.sendPacketNoEvent(var40);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 833441728) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 833441728) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != (2122518744 ^ var74));

                                        int var85 = 1477910797 ^ var74;
                                        throw new IllegalAccessException("double");
                                    }

                                    var74 = 1358817238 ^ var74;
                                    AutoPot var41 = this;
                                    SlotSelector.release(var41);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1237159566) {
                                        var74 = 1537647092 ^ var74;
                                        double var48 = var16;
                                        double var53 = var18;
                                        double var56 = var20;
                                        float var58 = var22;
                                        AutoPot var60 = this;
                                        float var61 = var60.f1539;
                                        Minecraft var66 = mc;
                                        EntityPlayerSP var67 = var66.thePlayer;
                                        boolean var68 = var67.onGround;
                                        C03PacketPlayer.C06PacketPlayerPosLook var42 = new C03PacketPlayer.C06PacketPlayerPosLook(
                                            var48, var53, var56, var58, var61, var68
                                        );
                                        PacketUtils.sendPacketNoEvent(var42);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 1802993360) {
                                            var74 = 1220882338 ^ var74;
                                            return;
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 1802993360) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != (929455815 ^ var74));

                                        int var84 = 1986505745 ^ var74;
                                        throw new RuntimeException("double");
                                    }
                                    break label139;
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 706843338) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (782419616 ^ var74)) {
                        int var10000 = 568110803 ^ var74;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 1575902121
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1599707868 ^ var74)) {
                            var10000 = 1582647233 ^ var74;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 936909906
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (182747312 ^ var74)) {
                                var10000 = 894045651 ^ var74;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1375327862
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (220666308 ^ var74)) {
                                    var10000 = 603155260 ^ var74;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -580439616
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (446214896 ^ var74)) {
                                        var10000 = 839753402 ^ var74;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 761136066
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1956304465 ^ var74)) {
                                            var10000 = 976990889 ^ var74;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -1237159566) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (553464387 ^ var74)) {
                    int var90 = 987915613 ^ var74;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 439670395
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (224919214 ^ var74)) {
                        var90 = 965570136 ^ var74;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -2116806430
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (694397436 ^ var74)) {
                            var90 = 1778098728 ^ var74;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 1196951938) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1437346156 ^ var74)) {
                int var87 = 1491124203 ^ var74;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -486059303
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1714046311 ^ var74)) {
                    var87 = 1955265814 ^ var74;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    private boolean m1319() {
        int var17 = 2052835805 ^ 741118526 ^ 634622686;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1658435093) {
            var17 ^= 427809801;
            byte var1 = (byte)(1792742672 ^ var17);
            int var4 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1457039779) {
                var17 ^= 148231867;

                label115:
                while (true) {
                    int var5 = var4;
                    byte var2 = (byte)(1645134754 ^ var17);
                    if (var5 >= var2) {
                        var17 = 1007581634 ^ var17;
                        return (((byte)(1577105997 ^ var17)) != 0);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 276175995) {
                        break;
                    }

                    var17 = 1690985814 ^ var17;
                    AutoPot var7 = this;
                    Minecraft var10 = mc;
                    EntityPlayerSP var11 = var10.thePlayer;
                    Container var12 = var11.inventoryContainer;
                    int var3 = var4;
                    Slot var13 = var12.getSlot(var3);
                    ItemStack var14 = var13.getStack();
                    byte var8 = (byte)((var7.m1326(var14)) ? 1 : 0);
                    if (var8 != (113551065 ^ var17)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 908408520) {
                            var17 = 415230683 ^ var17;
                            return (((byte)(511396867 ^ var17)) != 0);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 774291) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (595909779 ^ var17)) {
                                int var10000 = 258954787 ^ var17;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 908408520
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1062231752 ^ var17)) {
                                    var10000 = 547204584 ^ var17;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    var17 = 812234196 ^ var17;
                    var4 += 917312268 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1251436439) {
                        break;
                    }

                    label106:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                            case 166683204:
                                var17 ^= 1454139679;
                                break label106;
                            case 1127239909:
                                break;
                            case 1522403617:
                                break label106;
                            case 2013232192:
                            default:
                                break label115;
                        }
                    }

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var17) != 167951491) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var18) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var17)) {
                            case 774291:
                                var17 = m1332(var17, 1202463331);
                                break;
                            case 932086432:
                                var17 = m1332(var17, 559712293);
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1030407049) {
                            break;
                        }

                        var17 = m1332(var17, 1168350206);
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 932086432) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1448980474 ^ var17)) {
                int var23 = 1060407201 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -268053910
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1251795506 ^ var17)) {
                    var23 = 813447372 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1658435093
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (219657948 ^ var17)) {
                        var23 = 1403725162 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1251436439
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1447387034 ^ var17)) {
                            var23 = 582770035 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -203792368
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (475766543 ^ var17)) {
                                var23 = 870948674 ^ var17;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 276175995
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (643721053 ^ var17)) {
                                    var23 = 801274643 ^ var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1457039779
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (194452179 ^ var17)) {
                                        var23 = 273263533 ^ var17;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1030407049
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (663200198 ^ var17)) {
                                            var23 = 1955535855 ^ var17;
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
    }

    private boolean m1320() {
        int var17 = 1025611287 ^ 1440963087 ^ 634622686;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1753937458) {
            var17 = 798971871 ^ var17;
            byte var1 = (byte)(1653475645 ^ var17);
            int var4 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 342902987) {
                var17 ^= 720130849;

                label127:
                while (true) {
                    int var5 = var4;
                    byte var2 = (byte)(1214405141 ^ var17);
                    if (var5 >= var2) {
                        var17 = 1710180013 ^ var17;
                        return (((byte)(764222613 ^ var17)) != 0);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1125306818) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1125306818) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1779223488 ^ var17));

                        int var32 = 709290930 ^ var17;
                        throw new IllegalAccessException("double");
                    }

                    var17 ^= 364167000;
                    AutoPot var7 = this;
                    Minecraft var10 = mc;
                    EntityPlayerSP var11 = var10.thePlayer;
                    Container var12 = var11.inventoryContainer;
                    int var3 = var4;
                    Slot var13 = var12.getSlot(var3);
                    ItemStack var14 = var13.getStack();
                    byte var8 = (byte)((var7.m1327(var14)) ? 1 : 0);
                    if (var8 != (1574364512 ^ var17)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -289985790) {
                            var17 = 174723785 ^ var17;
                            return (((byte)(1472001960 ^ var17)) != 0);
                        }
                    } else {
                        var17 = m1332(var17, 1253885871);
                        var4 += 392831694 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1152313736) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1152313736) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (996419076 ^ var17)) {
                                    int var28 = 649088536 ^ var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1234877106
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (369343908 ^ var17)) {
                                        var28 = 436533799 ^ var17;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        var17 = m1332(var17, 1582921113);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var17) != 231944197) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var18) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var17)) {
                                case 121406400:
                                    var17 = 1151179967 ^ var17;
                                    break;
                                case 1234877106:
                                    var17 = 222911377 ^ var17;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 600860218) {
                                break;
                            }
                        }

                        label122:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                case 78396603:
                                    var17 ^= 202921727;
                                    continue label127;
                                case 892494787:
                                default:
                                    break label122;
                                case 1102022402:
                                    continue label127;
                                case 1710047196:
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 121406400) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1197080713 ^ var17)) {
                            int var30 = 411646489 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -289985790
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (738467148 ^ var17)) {
                                var30 = 1710290485 ^ var17;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1818813609) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (115219280 ^ var17)) {
                    int var24 = 309505843 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 342902987
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (2017762466 ^ var17)) {
                        var24 = 1439400841 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 600860218
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1661055708 ^ var17)) {
                            var24 = 544238206 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1108886198
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1699830435 ^ var17)) {
                                var24 = 1530534750 ^ var17;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1753937458) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (2109854298 ^ var17));

            int var10000 = 2060248452 ^ var17;
            throw new IllegalAccessException("double");
        }
    }

    private boolean m1321() {
        int var17 = 2034851098 ^ 567817734 ^ 634622686;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -367538669) {
            var17 ^= 1383212479;
            byte var1 = (byte)(791731289 ^ var17);
            int var4 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 2038883305) {
                var17 ^= 718359195;

                label136:
                while (true) {
                    int var5 = var4;
                    byte var2 = (byte)(98670283 ^ var17);
                    if (var5 >= var2) {
                        var17 = 518126443 ^ var17;
                        return (((byte)(453012877 ^ var17)) != 0);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 789362480) {
                        break;
                    }

                    var17 = 916259782 ^ var17;
                    AutoPot var6 = this;
                    Minecraft var10 = mc;
                    EntityPlayerSP var11 = var10.thePlayer;
                    Container var12 = var11.inventoryContainer;
                    int var3 = var4;
                    Slot var13 = var12.getSlot(var3);
                    ItemStack var14 = var13.getStack();
                    byte var7 = (byte)((var6.m1328(var14)) ? 1 : 0);
                    if (var7 != (863802656 ^ var17)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1679513343) {
                            var17 = 559168270 ^ var17;
                            return (((byte)(304655919 ^ var17)) != 0);
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1679513343) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (255326229 ^ var17));

                        int var26 = 1573637800 ^ var17;
                        throw new IllegalAccessException("double");
                    }

                    var17 = m1332(var17, 1744502786);
                    var4 += 1418171683 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1539528430) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1539528430) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (2068416959 ^ var17));

                        int var25 = 767682243 ^ var17;
                        throw new RuntimeException("double");
                    }

                    var17 = 1336350648 ^ var17;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var17) != 76473898) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var18) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var17)) {
                            case -654043952:
                                var17 = 434188407 ^ var17;
                                break;
                            case 2073554688:
                                var17 = 229854989 ^ var17;
                                break;
                            default:
                                throw new IOException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 369989480) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 369989480) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1393843604 ^ var17));

                            int var24 = 1005620115 ^ var17;
                            throw new IllegalAccessException("double");
                        }

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                case 43357567:
                                    var17 ^= 119546891;
                                    continue label136;
                                case 881144165:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -654043952) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (771213756 ^ var17));

                                    int var10000 = 1230246736 ^ var17;
                                    throw new RuntimeException("double");
                                case 1561375668:
                                    continue label136;
                                case 1666241354:
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -670864280) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (613618949 ^ var17)) {
                int var27 = 723499337 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1857719952
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1464117879 ^ var17)) {
                    var27 = 589990652 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 789362480
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1018106175 ^ var17)) {
                        var27 = 173854202 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 2038883305
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1354511734 ^ var17)) {
                            var27 = 1968989023 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 2073554688
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1831322492 ^ var17)) {
                                var27 = 1582336002 ^ var17;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -367538669
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (749515895 ^ var17)) {
                                    var27 = 1902480188 ^ var17;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private int m1322() {
        int var31;
        label180: {
            label189: {
                var31 = 1143718235 ^ 2069492764 ^ 634622686;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -720552760) {
                    var31 = 1761679836 ^ var31;
                    byte var1 = (byte)(1939914309 ^ var31);
                    int var3 = var1;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1660554709) {
                        break label189;
                    }

                    var31 = 1170976821 ^ var31;
                    byte var6 = (byte)(912985712 ^ var31);
                    int var4 = var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1286048895) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1286048895) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1089321369 ^ var31));

                        int var44 = 364252757 ^ var31;
                        throw new IOException("double");
                    }

                    var31 = 675034296 ^ var31;

                    while (true) {
                        int var7 = var4;
                        byte var2 = (byte)(509033189 ^ var31);
                        if (var7 >= var2) {
                            var31 = 1721301629 ^ var31;
                            return var3;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -222702016) {
                            break;
                        }

                        var31 = 602391847 ^ var31;
                        Minecraft var8 = mc;
                        EntityPlayerSP var9 = var8.thePlayer;
                        Container var10 = var9.inventoryContainer;
                        int var20 = var4;
                        Slot var11 = var10.getSlot(var20);
                        ItemStack var12 = var11.getStack();
                        ItemStack var5 = var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -309854343) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -309854343) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (539412795 ^ var31));

                            int var40 = 741288052 ^ var31;
                            throw new IllegalAccessException("double");
                        }

                        label185: {
                            var31 = 1832444945 ^ var31;
                            AutoPot var13 = this;
                            ItemStack var21 = var5;
                            byte var14 = (byte)((var13.m1327(var21)) ? 1 : 0);
                            if (var14 == (1351097342 ^ var31)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -2076123150) {
                                    break label189;
                                }

                                var31 = 1550948311 ^ var31;
                                AutoPot var15 = this;
                                ItemStack var22 = var5;
                                byte var16 = (byte)((var15.m1327(var22)) ? 1 : 0);
                                if (var16 == (217680937 ^ var31)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1741447496) {
                                        break label180;
                                    }

                                    var31 ^= 2097291093;
                                    AutoPot var17 = this;
                                    ItemStack var23 = var5;
                                    byte var18 = (byte)((var17.m1328(var23)) ? 1 : 0);
                                    if (var18 == (1912312700 ^ var31)) {
                                        var31 = m1332(var31, 950616828);
                                        break label185;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1881367581) {
                                        break label180;
                                    }

                                    var31 = 1448035300 ^ var31;
                                } else {
                                    var31 = m1332(var31, 726490289);
                                }
                            } else {
                                var31 = m1332(var31, 2000472934);
                            }

                            var3 += 666161305 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1034323137) {
                                break;
                            }

                            var31 = 1860567320 ^ var31;
                        }

                        var4 += 1230164353 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1251380226) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1251380226) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (961191168 ^ var31));

                            int var39 = 491887276 ^ var31;
                            throw new RuntimeException("double");
                        }

                        var31 = m1332(var31, 1090739339);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var31) != 1968404) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var27) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var31)) {
                                case 1116498008:
                                    var31 = 925068609 ^ var31;
                                    break;
                                case 1944651504:
                                    var31 = m1332(var31, 823115924);
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -73989551) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -73989551) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1968999895 ^ var31)) {
                                        int var37 = 499381985 ^ var31;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1944651504
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1876807236 ^ var31)) {
                                            var37 = 43542779 ^ var31;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            var31 = m1332(var31, 556128898);
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -720552760) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1296828201 ^ var31)) {
                        int var41 = 1462426172 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1034323137
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1172799421 ^ var31)) {
                            var41 = 1634628268 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -222702016
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (923232975 ^ var31)) {
                                var41 = 1666879331 ^ var31;
                                throw new IOException();
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1660554709) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1079292922 ^ var31)) {
                    int var45 = 2001228870 ^ var31;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -2076123150
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (428439715 ^ var31)) {
                        var45 = 1687400940 ^ var31;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1741447496) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1935561382 ^ var31)) {
                int var10000 = 1469010351 ^ var31;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1881367581
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1592159141 ^ var31)) {
                    var10000 = 525289983 ^ var31;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    private void m1323() {
        int var37 = 984345245 ^ 2092178781 ^ 634622686;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 509815027) {
            label346: {
                label345: {
                    label344: {
                        label366: {
                            var37 = 746223913 ^ var37;
                            Minecraft var1 = mc;
                            GuiScreen var9 = var1.currentScreen;
                            byte var10 = (byte)((var9 instanceof GuiChest) ? 1 : 0);
                            if (var10 != (1337334839 ^ var37)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 2108744122) {
                                    var37 = 960480272 ^ var37;
                                    return;
                                }
                            } else {
                                label365: {
                                    label340:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var37)) {
                                            case 175151388:
                                                var37 ^= 566534295;
                                            case 758669634:
                                                byte var11 = (byte)(1853013161 ^ var37);
                                                int var7 = var11;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1939203331) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1939203331) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                            != (1821528372 ^ var37)
                                                    );

                                                    int var72 = 1674363827 ^ var37;
                                                    throw new IOException("double");
                                                }

                                                var37 ^= 1540227007;

                                                while (true) {
                                                    int var12 = var7;
                                                    byte var2 = (byte)(901727035 ^ var37);
                                                    if (var12 >= var2) {
                                                        var37 = 1953892825 ^ var37;
                                                        return;
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -1376118535) {
                                                        break label340;
                                                    }

                                                    var37 ^= 1331679279;
                                                    Minecraft var13 = mc;
                                                    EntityPlayerSP var14 = var13.thePlayer;
                                                    Container var15 = var14.inventoryContainer;
                                                    int var30 = var7;
                                                    Slot var16 = var15.getSlot(var30);
                                                    ItemStack var17 = var16.getStack();
                                                    ItemStack var8 = var17;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -687564413) {
                                                        break label365;
                                                    }

                                                    var37 = 957021938 ^ var37;
                                                    ItemStack var18 = var8;
                                                    if (var18 == null) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 525561362) {
                                                            break label346;
                                                        }

                                                        var37 = 77198730 ^ var37;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1000129090) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                        != 1000129090
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                    != (866149321 ^ var37)
                                                            );

                                                            int var55 = 935976125 ^ var37;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var37 = m1332(var37, 628340928);

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var37) != 232807687) {
                                                                throw null;
                                                            }

                                                            throw new RuntimeException();
                                                        } catch (RuntimeException var39) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var37)) {
                                                                case 268502083:
                                                                    var37 = m1332(var37, 124281848);
                                                                    break;
                                                                case 1733056955:
                                                                    var37 = 159500359 ^ var37;
                                                                    break;
                                                                default:
                                                                    throw new IOException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 725752707) {
                                                            break label366;
                                                        }

                                                        var37 = m1332(var37, 1699847474);
                                                    } else {
                                                        label360: {
                                                            var37 = m1332(var37, 53442180);
                                                            AutoPot var19 = this;
                                                            BooleanSetting var20 = var19.f1537;
                                                            byte var21 = (byte)((var20.isEnabled()) ? 1 : 0);
                                                            if (var21 == (1086659398 ^ var37)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                    != 103340594) {
                                                                    break label340;
                                                                }

                                                                var37 = 854971017 ^ var37;
                                                                ItemStack var22 = var8;
                                                                String var23 = var22.getDisplayName();
                                                                String var31 = rmcoqmuhmo(m1330(), var37);
                                                                byte var24 = (byte)((var23.contains(var31)) ? 1 : 0);
                                                                if (var24 != (1915800015 ^ var37)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                        != -1853469061) {
                                                                        break label345;
                                                                    }

                                                                    var37 = 1483802453 ^ var37;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                        != 1376679121) {
                                                                        break label346;
                                                                    }

                                                                    var37 = 611356113 ^ var37;

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var37)
                                                                            != 192904272) {
                                                                            throw null;
                                                                        }

                                                                        throw new IOException();
                                                                    } catch (IOException var40) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var37)) {
                                                                            case -914105095:
                                                                                var37 = 836699404 ^ var37;
                                                                                break;
                                                                            case 1904876120:
                                                                                var37 = 115228120 ^ var37;
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                        != 1199305880) {
                                                                        break label344;
                                                                    }

                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var37)) {
                                                                            case 22023635:
                                                                                var37 ^= 148283601;
                                                                                break label360;
                                                                            case 221489671:
                                                                            default:
                                                                                break label345;
                                                                            case 895415452:
                                                                                break;
                                                                            case 1595118445:
                                                                                break label360;
                                                                        }
                                                                    }
                                                                }

                                                                var37 = m1332(var37, 2112368156);
                                                            } else {
                                                                var37 ^= 1327365269;
                                                            }

                                                            AutoPot var25 = this;
                                                            ItemStack var32 = var8;
                                                            byte var26 = (byte)((var25.m1326(var32)) ? 1 : 0);
                                                            if (var26 != (265873363 ^ var37)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                    == 2126986904) {
                                                                    var37 ^= 1696612903;
                                                                    Minecraft var27 = mc;
                                                                    PlayerControllerMP var28 = var27.playerController;
                                                                    byte var33 = (byte)(1794680308 ^ var37);
                                                                    int var3 = var7;
                                                                    byte var4 = (byte)(1794680306 ^ var37);
                                                                    byte var5 = (byte)(1794680310 ^ var37);
                                                                    Minecraft var6 = mc;
                                                                    EntityPlayerSP var34 = var6.thePlayer;
                                                                    ItemStack var29 = var28.windowClick(
                                                                        var33, var3, var4, var5, var34
                                                                    );
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                        == 1472540579) {
                                                                        var37 = 704680560 ^ var37;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                            != 130137122) {
                                                                            break label344;
                                                                        }

                                                                        var37 = 1621787699 ^ var37;

                                                                        try {
                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var37)
                                                                                != 245374048) {
                                                                                throw null;
                                                                            }

                                                                            throw new IllegalAccessException();
                                                                        } catch (IllegalAccessException var38) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var37
                                                                            )) {
                                                                                case -1475011069:
                                                                                    var37 = 2005946448 ^ var37;
                                                                                    break;
                                                                                case 43359673:
                                                                                    var37 = 583024679 ^ var37;
                                                                                    break;
                                                                                default:
                                                                                    throw new RuntimeException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                            == 345480320) {
                                                                            var37 = m1332(var37, 1130084694);
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                                break label340;
                                                            }

                                                            var37 = 266418577 ^ var37;
                                                        }
                                                    }

                                                    var7 += 3792451 ^ var37;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 30339600) {
                                                        break label366;
                                                    }

                                                    var37 = m1332(var37, 267662242);

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var37) != 245297967) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var41) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var37)) {
                                                            case -1591100576:
                                                                var37 = m1332(var37, 354277447);
                                                                break;
                                                            case 2121232128:
                                                                var37 = 250938059 ^ var37;
                                                                break;
                                                            default:
                                                                throw new IllegalAccessException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 164067672) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                        != 164067672
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                    != (139582921 ^ var37)
                                                            );

                                                            int var61 = 571423980 ^ var37;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var37 = m1332(var37, 881306676);
                                                    }
                                                }
                                            case 1467585117:
                                                break;
                                            case 1891453767:
                                            default:
                                                break label340;
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 345480320) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1662658950 ^ var37)) {
                                            int var66 = 877279941 ^ var37;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 2121232128
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (57869905 ^ var37)) {
                                                var66 = 902260488 ^ var37;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 2126986904
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (675063790 ^ var37)) {
                                                    var66 = 716109298 ^ var37;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1472540579
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                            == (1905378718 ^ var37)) {
                                                        var66 = 1492786908 ^ var37;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 103340594
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                == (1808247970 ^ var37)) {
                                                            var66 = 2029044463 ^ var37;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1376118535
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                    == (116387271 ^ var37)) {
                                                                var66 = 2001829165 ^ var37;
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
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -687564413) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (569657537 ^ var37)) {
                                    int var73 = 802060703 ^ var37;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 2108744122
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (852715181 ^ var37)) {
                                        var73 = 2063515059 ^ var37;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 725752707) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1692054495 ^ var37)) {
                                int var62 = 1992441887 ^ var37;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 30339600
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (390081794 ^ var37)) {
                                    var62 = 1707244767 ^ var37;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 130137122) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1152470321 ^ var37)) {
                            int var64 = 1312210336 ^ var37;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1199305880
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (923977453 ^ var37)) {
                                var64 = 1440021275 ^ var37;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -1853469061) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1735007509 ^ var37)) {
                        int var59 = 76120118 ^ var37;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1904876120
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (2015661620 ^ var37)) {
                            var59 = 92455110 ^ var37;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 239752754) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (422159289 ^ var37)) {
                    int var56 = 992564832 ^ var37;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 525561362
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (466926990 ^ var37)) {
                        var56 = 573843066 ^ var37;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1376679121
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (954715494 ^ var37)) {
                            var56 = 1226324155 ^ var37;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 509815027) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (2114214345 ^ var37)) {
                    int var10000 = 1912144017 ^ var37;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 268502083
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1583284932 ^ var37)) {
                        var10000 = 1690975020 ^ var37;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private void m1324() {
        int var29 = 1652984797 ^ 1193749861 ^ 634622686;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 59876144) {
            var29 = 363700642 ^ var29;
            Minecraft var1 = mc;
            GuiScreen var9 = var1.currentScreen;
            byte var10 = (byte)((var9 instanceof GuiChest) ? 1 : 0);
            if (var10 != (366974404 ^ var29)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1359172064) {
                    var29 = 1689444736 ^ var29;
                } else {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1359172064) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1972212947 ^ var29)) {
                            int var56 = 1663033313 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 653408378
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1896815953 ^ var29)) {
                                var56 = 1410506666 ^ var29;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            } else {
                var29 = m1332(var29, 2145928934);
                byte var11 = (byte)(1782043435 ^ var29);
                int var7 = var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1371445523) {
                    var29 = 1658385 ^ var29;

                    while (true) {
                        label203:
                        while (true) {
                            int var12 = var7;
                            byte var2 = (byte)(1781439767 ^ var29);
                            if (var12 >= var2) {
                                var29 = m1332(var29, 325878823);
                                break;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1366616475) {
                                var29 = 1235884313 ^ var29;
                                Minecraft var13 = mc;
                                EntityPlayerSP var14 = var13.thePlayer;
                                Container var15 = var14.inventoryContainer;
                                int var23 = var7;
                                Slot var16 = var15.getSlot(var23);
                                ItemStack var17 = var16.getStack();
                                ItemStack var8 = var17;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 472129873) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 472129873) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1716554472 ^ var29));

                                    int var55 = 2033248802 ^ var29;
                                    throw new IllegalAccessException("double");
                                }

                                var29 = 230910349 ^ var29;
                                AutoPot var18 = this;
                                ItemStack var24 = var8;
                                byte var19 = (byte)((var18.m1327(var24)) ? 1 : 0);
                                if (var19 != (776465831 ^ var29)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1916759353) {
                                        var29 = 328097345 ^ var29;
                                        Minecraft var20 = mc;
                                        PlayerControllerMP var21 = var20.playerController;
                                        byte var25 = (byte)(1036628966 ^ var29);
                                        int var3 = var7;
                                        byte var4 = (byte)(1036628960 ^ var29);
                                        byte var5 = (byte)(1036628964 ^ var29);
                                        Minecraft var6 = mc;
                                        EntityPlayerSP var26 = var6.thePlayer;
                                        ItemStack var22 = var21.windowClick(var25, var3, var4, var5, var26);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -296902863) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -296902863) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1363426503 ^ var29)) {
                                                    int var52 = 1908212004 ^ var29;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1408899075
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29)
                                                            == (2106264758 ^ var29)) {
                                                        var52 = 245111323 ^ var29;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -904869725
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29)
                                                                == (1127200232 ^ var29)) {
                                                            var52 = 1334470284 ^ var29;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        var29 = 573226843 ^ var29;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -15178264) {
                                            var29 = 261766409 ^ var29;

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var29) != 267042869) {
                                                    throw null;
                                                }

                                                throw new IOException();
                                            } catch (IOException var31) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var29)) {
                                                    case -2083943008:
                                                        var29 = 546632356 ^ var29;
                                                        break;
                                                    case 653408378:
                                                        var29 = 1949533215 ^ var29;
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -2022827903) {
                                                var29 = m1332(var29, 1236261380);
                                                break;
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -2083943008) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (144463641 ^ var29)) {
                                            int var48 = 1015277576 ^ var29;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -2022827903
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (867227721 ^ var29)) {
                                                var48 = 266116178 ^ var29;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -15178264
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1255613667 ^ var29)
                                                    )
                                                 {
                                                    var48 = 970000528 ^ var29;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1916759353
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29)
                                                            == (1963962805 ^ var29)) {
                                                        var48 = 219652656 ^ var29;
                                                        throw new IllegalAccessException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                var29 = 1843939682 ^ var29;
                                var7 += 1135584452 ^ var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 494741034) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 494741034) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1712988533 ^ var29));

                                    int var47 = 486508422 ^ var29;
                                    throw new RuntimeException("double");
                                }

                                var29 = 701556677 ^ var29;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var29) != 240581551) {
                                        throw null;
                                    }

                                    throw new IllegalAccessException();
                                } catch (IllegalAccessException var30) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var29)) {
                                        case -1551415167:
                                            var29 = m1332(var29, 1789759375);
                                            break;
                                        case 1408899075:
                                            var29 = 883041695 ^ var29;
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -152357638) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -152357638) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1926461089 ^ var29));

                                        int var46 = 672916390 ^ var29;
                                        throw new IOException("double");
                                    }
                                }

                                label199:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                                        case 130852873:
                                            var29 ^= 888404908;
                                            continue label203;
                                        case 898827750:
                                            break;
                                        case 1455268012:
                                        default:
                                            break label199;
                                        case 1929254860:
                                            continue label203;
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1366616475) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (557654030 ^ var29));

                            int var45 = 1185898184 ^ var29;
                            throw new IllegalAccessException("double");
                        }

                        return;
                    }
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1371445523) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (846389541 ^ var29));

                    int var44 = 74652154 ^ var29;
                    throw new RuntimeException("double");
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 59876144) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (481979959 ^ var29));

            int var10000 = 1453868724 ^ var29;
            throw new RuntimeException("double");
        }
    }

    private void m1325() {
        int var29 = 584440381 ^ 1836626424 ^ 634622686;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1408747739) {
            var29 = 1643930972 ^ var29;
            Minecraft var1 = mc;
            GuiScreen var9 = var1.currentScreen;
            byte var10 = (byte)((var9 instanceof GuiChest) ? 1 : 0);
            if (var10 != (193109063 ^ var29)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1544872504) {
                    var29 = 697958025 ^ var29;
                } else {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1484057544) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (409756574 ^ var29)) {
                            int var55 = 1179021341 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1183329839
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (912318968 ^ var29)) {
                                var55 = 1908690623 ^ var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1544872504
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (457285424 ^ var29)) {
                                    var55 = 1873949120 ^ var29;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            } else {
                var29 = m1332(var29, 2009385110);
                byte var11 = (byte)(2084984024 ^ var29);
                int var7 = var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -499997045) {
                    var29 = 802708085 ^ var29;

                    while (true) {
                        int var12 = var7;
                        byte var2 = (byte)(1402867328 ^ var29);
                        if (var12 >= var2) {
                            var29 = 1699547705 ^ var29;
                            return;
                        }

                        label264: {
                            label216: {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1661962974) {
                                    var29 = 506524575 ^ var29;
                                    Minecraft var13 = mc;
                                    EntityPlayerSP var14 = var13.thePlayer;
                                    Container var15 = var14.inventoryContainer;
                                    int var23 = var7;
                                    Slot var16 = var15.getSlot(var23);
                                    ItemStack var17 = var16.getStack();
                                    ItemStack var8 = var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1836575194) {
                                        break label216;
                                    }

                                    var29 = 1042050994 ^ var29;
                                    AutoPot var18 = this;
                                    ItemStack var24 = var8;
                                    byte var19 = (byte)((var18.m1328(var24)) ? 1 : 0);
                                    if (var19 != (1941082761 ^ var29)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1651207093) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1651207093) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1782758923 ^ var29));

                                            int var53 = 1112349723 ^ var29;
                                            throw new IllegalAccessException("double");
                                        }

                                        var29 = 1082410847 ^ var29;
                                        Minecraft var20 = mc;
                                        PlayerControllerMP var21 = var20.playerController;
                                        byte var25 = (byte)(859231702 ^ var29);
                                        int var3 = var7;
                                        byte var4 = (byte)(859231696 ^ var29);
                                        byte var5 = (byte)(859231700 ^ var29);
                                        Minecraft var6 = mc;
                                        EntityPlayerSP var26 = var6.thePlayer;
                                        ItemStack var22 = var21.windowClick(var25, var3, var4, var5, var26);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1716080975) {
                                            break label264;
                                        }

                                        var29 = 1328155280 ^ var29;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -521733581) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -521733581) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1732211399 ^ var29));

                                            int var51 = 2130811549 ^ var29;
                                            throw new IOException("double");
                                        }

                                        var29 = 1760411073 ^ var29;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var29) != 143899156) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var31) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var29)) {
                                                case -1943204191:
                                                    var29 = m1332(var29, 1845490578);
                                                    break;
                                                case -1484057544:
                                                    var29 = m1332(var29, 1217081537);
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -472739278) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -472739278) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1405280412 ^ var29)
                                                );

                                                int var50 = 507664479 ^ var29;
                                                throw new RuntimeException("double");
                                            }
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                                                case 53256989:
                                                    var29 = 1789482715 ^ var29;
                                                    return;
                                                case 227913257:
                                                    break;
                                                case 1716804274:
                                                default:
                                                    break label216;
                                                case 2145372417:
                                                    return;
                                            }
                                        }
                                    }

                                    var29 = m1332(var29, 1070606850);
                                    var7 += 1281538186 ^ var29;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1662370906) {
                                        label199:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                                                case 67045871:
                                                    var29 ^= 2068595377;
                                                    break label199;
                                                case 323608723:
                                                default:
                                                    break label264;
                                                case 658590178:
                                                    break label199;
                                                case 700554755:
                                            }
                                        }

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var29) != 183186430) {
                                                throw null;
                                            }

                                            throw new IllegalAccessException();
                                        } catch (IllegalAccessException var30) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var29)) {
                                                case -1183329839:
                                                    var29 = m1332(var29, 1831293915);
                                                    break;
                                                case 596324065:
                                                    var29 = 2121845821 ^ var29;
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -800239862) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -800239862) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1289720599 ^ var29)
                                                );

                                                int var49 = 652361031 ^ var29;
                                                throw new RuntimeException("double");
                                            }

                                            var29 = m1332(var29, 160933701);
                                            continue;
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1943204191) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (62121583 ^ var29)) {
                                        int var46 = 184427542 ^ var29;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1661962974
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1472863588 ^ var29)) {
                                            var46 = 1672699799 ^ var29;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1662370906
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (420327672 ^ var29)) {
                                                var46 = 1671062516 ^ var29;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1836575194) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (79593178 ^ var29));

                            int var54 = 1190218634 ^ var29;
                            throw new IllegalAccessException("double");
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1716080975) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1869875439 ^ var29));

                        int var52 = 1111380005 ^ var29;
                        throw new IllegalAccessException("double");
                    }
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -499997045) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != (1267089233 ^ var29));

                    int var45 = 1655378520 ^ var29;
                    throw new IOException("double");
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 596324065) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1716847541 ^ var29)) {
                    int var10000 = 1842646079 ^ var29;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1231543063
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1918351874 ^ var29)) {
                        var10000 = 1993462287 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1408747739
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1999466418 ^ var29)) {
                            var10000 = 184919308 ^ var29;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }
    }

    private boolean m1326(ItemStack par0) {
        int var42;
        label293: {
            label264: {
                label263: {
                    label262: {
                        label278: {
                            var42 = 560715302 ^ 147071587 ^ 634622686;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1675834584) {
                                var42 ^= 230054960;
                                ItemStack var2 = par0;
                                if (var2 == null) {
                                    var42 = m1332(var42, 763907177);
                                    return (((byte)(742553282 ^ var42)) != 0);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 240244056) {
                                    var42 ^= 1810096012;
                                    ItemStack var6 = par0;
                                    Item var7 = var6.getItem();
                                    byte var8 = (byte)((var7 instanceof ItemPotion) ? 1 : 0);
                                    if (var8 == (1781130535 ^ var42)) {
                                        var42 ^= 1181455333;
                                        return (((byte)(742553282 ^ var42)) != 0);
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1364142395) {
                                        break label278;
                                    }

                                    var42 ^= 118382293;
                                    AutoPot var9 = this;
                                    BooleanSetting var10 = var9.f1537;
                                    byte var11 = (byte)((var10.isEnabled()) ? 1 : 0);
                                    if (var11 == (1831320562 ^ var42)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1765662611) {
                                            break label278;
                                        }

                                        var42 ^= 361826038;
                                        ItemStack var12 = par0;
                                        String var13 = var12.getDisplayName();
                                        String var3 = rmcoqmuhmo(m1331(), var42);
                                        byte var14 = (byte)((var13.contains(var3)) ? 1 : 0);
                                        if (var14 != (2025241860 ^ var42)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -977934301) {
                                                var42 = 540450372 ^ var42;
                                                return (((byte)(1484792640 ^ var42)) != 0);
                                            }
                                            break label262;
                                        }

                                        var42 ^= 1100307965;
                                    } else {
                                        label257:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                case 58495235:
                                                    var42 ^= 1409571595;
                                                case 274443526:
                                                    break label257;
                                                case 490004156:
                                                default:
                                                    break label262;
                                                case 1344992365:
                                            }
                                        }
                                    }

                                    ItemStack var15 = par0;
                                    int var16 = var15.getItemDamage();
                                    byte var17 = (byte)((ItemPotion.isSplash(var16)) ? 1 : 0);
                                    if (var17 == (958652665 ^ var42)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                case 246790849:
                                                    var42 ^= 358716987;
                                                    return (((byte)(742553282 ^ var42)) != 0);
                                                case 1474987966:
                                                    return (((byte)(742553282 ^ var42)) != 0);
                                                case 1727711056:
                                                default:
                                                    break label263;
                                                case 2071046315:
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -920713271) {
                                        break label264;
                                    }

                                    var42 ^= 280673003;
                                    ItemStack var18 = par0;
                                    Item var19 = var18.getItem();
                                    ItemPotion var20 = (ItemPotion)var19;
                                    ItemStack var35 = par0;
                                    List var21 = var20.getEffects(var35);
                                    Iterator var22 = var21.iterator();
                                    Iterator var4 = var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1288360081) {
                                        break label263;
                                    }

                                    var42 ^= 299781787;

                                    while (true) {
                                        Iterator var23 = var4;
                                        byte var24 = (byte)((var23.hasNext()) ? 1 : 0);
                                        if (var24 == (944182409 ^ var42)) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                    case 218730382:
                                                        var42 ^= 335897163;
                                                        return (((byte)(742553282 ^ var42)) != 0);
                                                    case 1062093778:
                                                    default:
                                                        break label293;
                                                    case 1568390973:
                                                        return (((byte)(742553282 ^ var42)) != 0);
                                                    case 2003020504:
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1036475319) {
                                            break label262;
                                        }

                                        var42 = 986722817 ^ var42;
                                        Iterator var26 = var4;
                                        Object var27 = var26.next();
                                        PotionEffect var28 = (PotionEffect)var27;
                                        PotionEffect var5 = var28;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 347681856) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 347681856) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1597425970 ^ var42));

                                            int var50 = 711426248 ^ var42;
                                            throw new IllegalAccessException("double");
                                        }

                                        var42 = 989354893 ^ var42;
                                        PotionEffect var29 = var5;
                                        int var30 = var29.getPotionID();
                                        Potion var36 = Potion.moveSpeed;
                                        int var37 = var36.id;
                                        if (var30 == var37) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1015289815) {
                                                break label263;
                                            }

                                            var42 ^= 354950172;
                                            PotionEffect var31 = var5;
                                            int var32 = var31.getPotionID();
                                            Potion var38 = Potion.jump;
                                            int var39 = var38.id;
                                            if (var32 != var39) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1782253769) {
                                                    var42 = 199728168 ^ var42;
                                                    return (((byte)(648084784 ^ var42)) != 0);
                                                }
                                                break label293;
                                            }

                                            var42 = m1332(var42, 1326456281);
                                        } else {
                                            label239:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                    case 223885910:
                                                        var42 ^= 1513619909;
                                                    case 692136349:
                                                        break label239;
                                                    case 843317506:
                                                    default:
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 889710985
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                != (1215951629 ^ var42)
                                                        );

                                                        int var10000 = 1081292152 ^ var42;
                                                        throw new IOException("double");
                                                    case 1810748059:
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 314304003) {
                                            break;
                                        }

                                        label197:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                                case 243917795:
                                                    var42 ^= 1251793133;
                                                case 1515711133:
                                                    break label197;
                                                case 1571223274:
                                                    break;
                                                case 1786675676:
                                                default:
                                                    break label264;
                                            }
                                        }

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 252356316) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var43) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                                case 1180508521:
                                                    var42 ^= 1697326397;
                                                    break;
                                                case 2112100754:
                                                    var42 = m1332(var42, 39584290);
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1862535298) {
                                                break label263;
                                            }

                                            var42 = m1332(var42, 1973917081);
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1675834584) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1344561440 ^ var42)) {
                                    int var47 = 1557148789 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 240244056
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (537004405 ^ var42)) {
                                        var47 = 1782761215 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 314304003
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (14400722 ^ var42)) {
                                            var47 = 941050181 ^ var42;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1364142395) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1494478553 ^ var42)) {
                                int var60 = 1746569652 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1765662611
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1753373166 ^ var42)) {
                                    var60 = 488785253 ^ var42;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -977934301) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1993152345 ^ var42)) {
                            int var51 = 656878707 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1645458961
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1965746169 ^ var42)) {
                                var51 = 1743857524 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1036475319
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (348010643 ^ var42)) {
                                    var51 = 1803958148 ^ var42;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 2112100754) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1954696050 ^ var42)) {
                        int var56 = 954730674 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1015289815
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2091064193 ^ var42)) {
                            var56 = 1336467723 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1862535298
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2025212252 ^ var42)) {
                                var56 = 1858456710 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1288360081
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1811656969 ^ var42)) {
                                    var56 = 1925346927 ^ var42;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -920713271) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (108973817 ^ var42));

            int var55 = 1901610548 ^ var42;
            throw new IOException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1782253769) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1881471569 ^ var42));

        int var54 = 973150274 ^ var42;
        throw new IllegalAccessException("double");
    }

    private boolean m1327(ItemStack par0) {
        int var30;
        label207: {
            var30 = 1951058231 ^ 2116242779 ^ 634622686;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 2110829969) {
                var30 ^= 1033273925;
                ItemStack var2 = par0;
                if (var2 == null) {
                    var30 ^= 364216748;
                    return (((byte)(127472987 ^ var30)) != 0);
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1855674440) {
                    var30 ^= 364204592;
                    ItemStack var6 = par0;
                    Item var7 = var6.getItem();
                    byte var8 = (byte)((var7 instanceof ItemPotion) ? 1 : 0);
                    if (var8 == (127518407 ^ var30)) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                                case 119549379:
                                    var30 ^= 54172;
                                    return (((byte)(127472987 ^ var30)) != 0);
                                case 733287074:
                                    return (((byte)(127472987 ^ var30)) != 0);
                                case 922205480:
                                    break;
                                case 1841827602:
                                default:
                                    break label207;
                            }
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 1020147256) {
                        var30 ^= 35300031;
                        ItemStack var9 = par0;
                        int var10 = var9.getItemDamage();
                        byte var11 = (byte)((ItemPotion.isSplash(var10)) ? 1 : 0);
                        if (var11 == (92497016 ^ var30)) {
                            var30 ^= 35287331;
                            return (((byte)(127472987 ^ var30)) != 0);
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 739976128) {
                            break label207;
                        }

                        var30 ^= 2098081892;
                        ItemStack var12 = par0;
                        Item var13 = var12.getItem();
                        ItemPotion var14 = (ItemPotion)var13;
                        ItemStack var3 = par0;
                        List var15 = var14.getEffects(var3);
                        Iterator var16 = var15.iterator();
                        Iterator var4 = var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -999644957) {
                            var30 ^= 2023782708;

                            label193:
                            while (true) {
                                Iterator var17 = var4;
                                byte var18 = (byte)((var17.hasNext()) ? 1 : 0);
                                if (var18 == (2960680 ^ var30)) {
                                    var30 ^= 129251443;
                                    return (((byte)(127472987 ^ var30)) != 0);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 23685440) {
                                    break;
                                }

                                var30 = 842519314 ^ var30;
                                Iterator var19 = var4;
                                Object var20 = var19.next();
                                PotionEffect var21 = (PotionEffect)var20;
                                PotionEffect var5 = var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1864896047) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1864896047) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (219217476 ^ var30));

                                    int var38 = 844201025 ^ var30;
                                    throw new IllegalAccessException("double");
                                }

                                var30 = 867535528 ^ var30;
                                PotionEffect var22 = var5;
                                int var23 = var22.getPotionID();
                                Potion var26 = Potion.heal;
                                int var27 = var26.id;
                                if (var23 == var27) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 226206864) {
                                        var30 = 876529081 ^ var30;
                                        return (((byte)(898740522 ^ var30)) != 0);
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 226206864) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (1926244999 ^ var30));

                                    int var37 = 1160394465 ^ var30;
                                    throw new IllegalAccessException("double");
                                }

                                label187:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                                        case 26508519:
                                            var30 ^= 425813331;
                                        case 525528345:
                                            break label187;
                                        case 1072894002:
                                            break;
                                        case 1523700762:
                                        default:
                                            break label193;
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -965702136) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -965702136) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (1942174400 ^ var30));

                                    int var36 = 1304830616 ^ var30;
                                    throw new IOException("double");
                                }

                                var30 = m1332(var30, 1147082593);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var30) != 56139847) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var31) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var30)) {
                                        case -2123743110:
                                            var30 = m1332(var30, 1236339340);
                                            break;
                                        case -460835582:
                                            var30 = 1158497315 ^ var30;
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -857598952) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -857598952) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (304761121 ^ var30));

                                        int var10000 = 1086839082 ^ var30;
                                        throw new IllegalAccessException("double");
                                    }

                                    var30 = 431058859 ^ var30;
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -460835582) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (67545710 ^ var30)) {
                    int var39 = 1841476921 ^ var30;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 23685440
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (2034238125 ^ var30)) {
                        var39 = 329924300 ^ var30;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 1019783896
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1129062141 ^ var30)) {
                            var39 = 588805718 ^ var30;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1855674440
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (599645476 ^ var30)) {
                                var39 = 1075647406 ^ var30;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -2123743110
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1666191216 ^ var30)) {
                                    var39 = 598443551 ^ var30;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 1020147256
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1116606530 ^ var30)) {
                                        var39 = 1213380317 ^ var30;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1400010407
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (302026193 ^ var30)) {
                                            var39 = 698104785 ^ var30;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -999644957
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (479678907 ^ var30)) {
                                                var39 = 1909719719 ^ var30;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 2110829969
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (954882586 ^ var30)) {
                                                    var39 = 532133128 ^ var30;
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
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 739976128) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (1223201263 ^ var30));

        int var48 = 348873916 ^ var30;
        throw new IllegalAccessException("double");
    }

    private boolean m1328(ItemStack par0) {
        int var30 = 2017960912 ^ 1136157180 ^ 634622686;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -245201008) {
            var30 = 103058853 ^ var30;
            ItemStack var2 = par0;
            if (var2 == null) {
                var30 = m1332(var30, 1631830262);
                return (((byte)(2034965921 ^ var30)) != 0);
            }

            label210: {
                label201: {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1069094216) {
                        var30 ^= 1475648922;
                        ItemStack var6 = par0;
                        Item var7 = var6.getItem();
                        byte var8 = (byte)((var7 instanceof ItemPotion) ? 1 : 0);
                        if (var8 == (1341931725 ^ var30)) {
                            var30 = 917986668 ^ var30;
                            return (((byte)(2034965921 ^ var30)) != 0);
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 2145519210) {
                            break label201;
                        }

                        var30 = 168675997 ^ var30;
                        ItemStack var9 = par0;
                        int var10 = var9.getItemDamage();
                        byte var11 = (byte)((ItemPotion.isSplash(var10)) ? 1 : 0);
                        if (var11 == (1173457488 ^ var30)) {
                            var30 = m1332(var30, 1018861553);
                            return (((byte)(2034965921 ^ var30)) != 0);
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 797725314) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 797725314) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (1254413398 ^ var30));

                            int var47 = 975248077 ^ var30;
                            throw new IllegalAccessException("double");
                        }

                        var30 = 1607793642 ^ var30;
                        ItemStack var12 = par0;
                        Item var13 = var12.getItem();
                        ItemPotion var14 = (ItemPotion)var13;
                        ItemStack var3 = par0;
                        List var15 = var14.getEffects(var3);
                        Iterator var16 = var15.iterator();
                        Iterator var4 = var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -785674800) {
                            break label210;
                        }

                        var30 ^= 747557514;

                        label178:
                        while (true) {
                            Iterator var17 = var4;
                            byte var18 = (byte)((var17.hasNext()) ? 1 : 0);
                            if (var18 == (917218096 ^ var30)) {
                                var30 = 1340128913 ^ var30;
                                return (((byte)(2034965921 ^ var30)) != 0);
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1252189823) {
                                break;
                            }

                            var30 ^= 1852867261;
                            Iterator var19 = var4;
                            Object var20 = var19.next();
                            PotionEffect var21 = (PotionEffect)var20;
                            PotionEffect var5 = var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -958854038) {
                                break;
                            }

                            var30 ^= 1663200830;
                            PotionEffect var22 = var5;
                            int var23 = var22.getPotionID();
                            Potion var26 = Potion.regeneration;
                            int var27 = var26.id;
                            if (var23 == var27) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -540377703) {
                                    var30 = 2143851484 ^ var30;
                                    return (((byte)(1144118382 ^ var30)) != 0);
                                }
                                break;
                            }

                            label145:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                                    case 70463891:
                                        var30 ^= 1208456009;
                                    case 672075274:
                                        break label145;
                                    case 1939248204:
                                    default:
                                        break label210;
                                    case 2024258612:
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1611208749) {
                                break label210;
                            }

                            var30 = 677988613 ^ var30;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var30) != 24504585) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var31) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var30)) {
                                    case -591613958:
                                        var30 = 1655987961 ^ var30;
                                        break;
                                    case 414043881:
                                        var30 = m1332(var30, 439775963);
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -920758223) {
                                    break;
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                                        case 246767736:
                                            var30 ^= 260597814;
                                        case 327202448:
                                            continue label178;
                                        case 1519629774:
                                        default:
                                            break label201;
                                        case 1798371160:
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -920758223) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (502403076 ^ var30)) {
                            int var37 = 1966182363 ^ var30;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1069094216
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1421668388 ^ var30)) {
                                var37 = 1868152745 ^ var30;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1252189823
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (749409375 ^ var30)) {
                                    var37 = 613202522 ^ var30;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -591613958
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (374275654 ^ var30)) {
                                        var37 = 1795255818 ^ var30;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 563012474
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (352895263 ^ var30)) {
                                            var37 = 2094590090 ^ var30;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -540377703
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1454513555 ^ var30)) {
                                                var37 = 389486034 ^ var30;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -958854038
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (57316850 ^ var30)) {
                                                    var37 = 161353884 ^ var30;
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
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 2145519210) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (529286159 ^ var30));

                int var48 = 919925767 ^ var30;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -785674800) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1069125245 ^ var30)) {
                    int var44 = 250775482 ^ var30;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -900141813
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (309913038 ^ var30)) {
                        var44 = 2079493975 ^ var30;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1611208749
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (455682537 ^ var30)) {
                            var44 = 748815211 ^ var30;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -245201008) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != (1437878221 ^ var30));

            int var10000 = 255242165 ^ var30;
            throw new IOException("double");
        }
    }

    static {
        f1543[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1543[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f1543[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f1543[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f1543[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f1543[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f1543[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f1543[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f1543[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f1543[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f1543[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1543[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1543[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f1543[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f1543[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f1543[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f1543[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f1543[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f1543[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-6612075101586231370L).nextInt();
        f1540 = 80885899 ^ var3;
    }

    public static String rmcoqmuhmo(byte[] par0, int par1) {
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
            byte[] var27 = f1542;
            int var31 = var7;
            byte[] var34 = f1542;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m1329() {
        return new byte[]{
            113,
            75,
            88,
            39,
            64,
            87,
            81,
            16,
            17,
            40,
            26,
            102,
            99,
            9,
            125,
            94,
            24,
            16,
            83,
            54,
            53,
            64,
            7,
            89,
            23,
            93,
            25,
            22,
            121,
            115,
            123,
            54,
            51,
            81,
            10,
            77,
            51,
            86,
            107,
            81,
            123,
            118,
            68,
            66,
            84,
            92,
            35,
            30,
            73,
            44,
            10,
            66,
            112,
            46,
            112,
            124,
            70,
            16,
            53,
            26,
            67,
            85,
            106,
            51,
            10,
            21,
            62,
            28,
            120,
            11,
            16,
            71,
            24,
            68,
            84,
            94,
            16,
            62,
            33,
            70,
            53,
            61,
            80,
            36,
            10,
            80,
            111,
            102,
            62,
            22,
            60,
            93,
            127,
            31,
            102,
            50,
            127,
            90,
            93,
            97,
            74,
            2,
            42,
            98,
            47
        };
    }

    private static byte[] m1330() {
        return new byte[]{-66, -115, 105, 84, 120, 21, 97, 79, 32, 122};
    }

    private static byte[] m1331() {
        return new byte[]{-67, -124, 106, 84, 114, 17, 96, 71, 39, 127};
    }

    private static int m1332(int par0, int par1) {
        return par1 ^ par0;
    }
}
