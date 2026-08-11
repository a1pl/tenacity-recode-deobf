package dev.tenacity.module.impl.player;


import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class SpeedMine extends Module {
    private final NumberSetting f2280;
    private EnumFacing f2281;
    private BlockPos f2282;
    private boolean f2283;
    private float f2284;
    private static int f2285;
    private transient int f2286;
    private static String f2287 = ByteBuffer.wrap(m2281()).asCharBuffer().toString();
    private static String[] f2288 = new String[17];

    public SpeedMine() {
        super("SpeedMine", Category.PLAYER, "mines blocks faster");
        int var24 = 822363177 ^ 443336154;
        
        String var2 = "SpeedMine";
        Category var3 = Category.PLAYER;
        String var4 = "mines blocks faster";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                case 68833454:
                    var24 = 1384034454 ^ var24;
                case 1429158819:
                    var24 = 29342809 ^ 245549649 ^ Integer.parseInt("1980450669");
                    this.f2286 = 4504770 ^ f2285;

                    label22:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                            case 177899173:
                                var24 ^= 193710266;
                                break label22;
                            case 1496727241:
                                break;
                            case 2129066908:
                                break label22;
                            case 2145942526:
                            default:
                                throw new IllegalAccessException();
                        }
                    }

                    var24 = 720751116 ^ var24;
                    SpeedMine var13 = this;
                    String var18 = "Speed";
                    double var5 = 1.4;
                    double var7 = 3.0;
                    double var9 = 1.0;
                    double var11 = 0.1;
                    NumberSetting var15 = new NumberSetting(var18, var5, var7, var9, var11);
                    var13.f2280 = var15;
                    var24 = 860036007 ^ var24;
                    SpeedMine var14 = this;
                    byte var16 = 1;
                    Setting[] var17 = new Setting[var16];
                    byte var19 = 0;
                    SpeedMine var20 = this;
                    NumberSetting var21 = var20.f2280;
                    var17[var19] = var21;
                    var14.addSettings(var17);
                    var24 = 464595457 ^ var24;
                    return;
                case 498438167:
                default:
                    throw new IllegalAccessException();
                case 1401368747:
            }
        }
    }

    @Override
    public void onMotionEvent(Location par0) {
        int var74;
        label355: {
            label354: {
                label378: {
                    label351: {
                        label350: {
                            label349: {
                                var74 = 1700020399 ^ 510769333 ^ 51498831;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1046365525) {
                                    var74 = 189986150 ^ var74;
                                    Location var2 = par0;
                                    byte var10 = var2.isPre();
                                    if (var10 == (1936114227 ^ var74)) {
                                        var74 = m2282(var74, 2146353509);
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -1690955365) {
                                        break label349;
                                    }

                                    var74 ^= 1748414144;
                                    Minecraft var11 = mc;
                                    PlayerControllerMP var12 = var11.playerController;
                                    byte var3 = (byte)(458255603 ^ var74);
                                    var12.blockHitDelay = var3;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -628922472) {
                                        break label350;
                                    }

                                    var74 ^= 1831719991;
                                    SpeedMine var13 = this;
                                    BlockPos var14 = var13.f2282;
                                    if (var14 == null) {
                                        var74 = 2062924690 ^ var74;
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -1276262877) {
                                        break label350;
                                    }

                                    var74 ^= 11281312;
                                    SpeedMine var15 = this;
                                    byte var16 = var15.f2283;
                                    if (var16 == (1993448292 ^ var74)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var74)) {
                                                case 104229824:
                                                    var74 = 2052692018 ^ var74;
                                                    return;
                                                case 108112004:
                                                default:
                                                    break label349;
                                                case 366151399:
                                                    return;
                                                case 1005973074:
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -1232282845) {
                                        break label351;
                                    }

                                    var74 = 644253878 ^ var74;
                                    Minecraft var17 = mc;
                                    WorldClient var18 = var17.theWorld;
                                    SpeedMine var35 = this;
                                    BlockPos var36 = var35.f2282;
                                    IBlockState var19 = var18.getBlockState(var36);
                                    IBlockState var8 = var19;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -2051498350) {
                                        break label378;
                                    }

                                    var74 = 440027945 ^ var74;
                                    IBlockState var20 = var8;
                                    if (var20 == null) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 1416284122) {
                                            var74 = 444473153 ^ var74;
                                            return;
                                        }
                                        break label349;
                                    }

                                    label300:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var74)) {
                                            case 7444203:
                                                var74 ^= 823547164;
                                                break label300;
                                            case 110919106:
                                            default:
                                                break label351;
                                            case 135455498:
                                                break;
                                            case 633515234:
                                                break label300;
                                        }
                                    }

                                    try {
                                        SpeedMine var21 = this;
                                        float var37 = var21.f2284;
                                        double var38 = var37;
                                        IBlockState var5 = var8;
                                        Block var50 = var5.getBlock();
                                        Minecraft var6 = mc;
                                        EntityPlayerSP var59 = var6.thePlayer;
                                        float var51 = var50.getPlayerRelativeBlockHardness(var59);
                                        double var52 = var51;
                                        SpeedMine var7 = this;
                                        NumberSetting var62 = var7.f2280;
                                        Double var63 = var62.getValue();
                                        double var64 = var63;
                                        double var54 = var52 * var64;
                                        double var40 = var38 + var54;
                                        float var42 = (float)var40;
                                        var21.f2284 = var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -589795525) {
                                            break label351;
                                        }

                                        var74 ^= 1330269621;
                                    } catch (Exception var73) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var74)) {
                                            case -589795525:
                                                var74 = m2282(var74, 794085645);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1501681838) {
                                                    var74 = 1635220411 ^ var74;
                                                    var73.printStackTrace();
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1379534199) {
                                                        var74 = 1015105794 ^ var74;
                                                        return;
                                                    }
                                                    break label378;
                                                }
                                                break label351;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -1500904815) {
                                        break label350;
                                    }

                                    var74 = 397266886 ^ var74;

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var74) != 79787346) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var71) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var74)) {
                                            case -843342157:
                                                var74 = m2282(var74, 1393643625);
                                                break;
                                            case 467958945:
                                                var74 = m2282(var74, 165325867);
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 1429282297) {
                                        break label350;
                                    }

                                    label335:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var74)) {
                                            case 30559731:
                                            default:
                                                break label354;
                                            case 44158948:
                                                var74 ^= 750915272;
                                                break label335;
                                            case 1399182289:
                                                break;
                                            case 2027464105:
                                                break label335;
                                        }
                                    }

                                    SpeedMine var22 = this;
                                    float var23 = var22.f2284;
                                    float var43 = 1.0F;
                                    float var111;
                                    int var24 = (var111 = var23 - var43) == 0.0F ? 0 : (var111 < 0.0F ? -1 : 1);
                                    if (var24 < (107228535 ^ var74)) {
                                        var74 = 183250465 ^ var74;
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 857828280) {
                                        break label351;
                                    }

                                    var74 ^= 1584969438;

                                    try {
                                        Minecraft var25 = mc;
                                        WorldClient var26 = var25.theWorld;
                                        SpeedMine var44 = this;
                                        BlockPos var45 = var44.f2282;
                                        Block var4 = Blocks.air;
                                        IBlockState var48 = var4.getDefaultState();
                                        byte var56 = (byte)(1478269858 ^ var74);
                                        boolean var27 = var26.setBlockState(var45, var48, var56);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -1058742966) {
                                            break label355;
                                        }

                                        var74 ^= 576248321;
                                    } catch (Exception var72) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var74)) {
                                            case -1058742966:
                                                var74 ^= 857333327;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 1479159603) {
                                                    break label354;
                                                }

                                                var74 ^= 1142242006;
                                                var72.printStackTrace();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 2021915009) {
                                                    var74 = 1100663291 ^ var74;
                                                    return;
                                                }
                                                break label351;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -769520317) {
                                        break label350;
                                    }

                                    label320:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var74)) {
                                            case 216286577:
                                                var74 ^= 1623497945;
                                                break label320;
                                            case 338849900:
                                                break;
                                            case 725621232:
                                                break label320;
                                            case 1775794078:
                                            default:
                                                break label350;
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var74) != 56211338) {
                                            throw null;
                                        }

                                        throw new IllegalAccessException();
                                    } catch (IllegalAccessException var70) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var74)) {
                                            case -737743992:
                                                var74 = 69840147 ^ var74;
                                                break;
                                            case -145662063:
                                                var74 = 541285264 ^ var74;
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -179600624) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -179600624) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (356000856 ^ var74)) {
                                                    int var87 = 844424290 ^ var74;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 467958945
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74)
                                                            == (533752825 ^ var74)) {
                                                        var87 = 763161712 ^ var74;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    var74 = 1902510664 ^ var74;
                                    C07PacketPlayerDigging.Action var49 = C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK;
                                    SpeedMine var57 = this;
                                    BlockPos var58 = var57.f2282;
                                    SpeedMine var60 = this;
                                    EnumFacing var61 = var60.f2281;
                                    C07PacketPlayerDigging var28 = new C07PacketPlayerDigging(var49, var58, var61);
                                    PacketUtils.sendPacketNoEvent(var28);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 2122027347) {
                                        var74 = 939222939 ^ var74;
                                        SpeedMine var29 = this;
                                        float var46 = 0.0F;
                                        var29.f2284 = var46;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1046434422) {
                                            var74 ^= 1388460975;
                                            SpeedMine var30 = this;
                                            byte var47 = (byte)(183905822 ^ var74);
                                            var30.f2283 = (boolean)var47;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 1471246576) {
                                                var74 = 108932424 ^ var74;
                                                return;
                                            }
                                        }
                                        break label351;
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -1046365525) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1812437040 ^ var74)) {
                                        int var10000 = 1817290 ^ var74;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 2122027347
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (385666183 ^ var74)) {
                                            var10000 = 857067781 ^ var74;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -1690955365) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (83190055 ^ var74)) {
                                    int var109 = 625930597 ^ var74;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 1416284122
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (2103668117 ^ var74)) {
                                        var109 = 2082899605 ^ var74;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -769520317) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1322994577 ^ var74)) {
                                int var103 = 1939015155 ^ var74;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 1429282297
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1941043269 ^ var74)) {
                                    var103 = 855574095 ^ var74;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 1681922736
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (565141276 ^ var74)) {
                                        var103 = 1072120462 ^ var74;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1276262877
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1260029445 ^ var74)) {
                                            var103 = 412914486 ^ var74;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1500904815
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (295589355 ^ var74)) {
                                                var103 = 356176133 ^ var74;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -628922472
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1217736767 ^ var74)
                                                    )
                                                 {
                                                    var103 = 2018006903 ^ var74;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != 1471246576) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1185045741 ^ var74)) {
                            int var94 = 1157134370 ^ var74;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -2019934766
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1727551649 ^ var74)) {
                                var94 = 413538641 ^ var74;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 857828280
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (838510187 ^ var74)) {
                                    var94 = 85063513 ^ var74;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -589795525
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (2045335092 ^ var74)) {
                                        var94 = 865402633 ^ var74;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1501681838
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (735055934 ^ var74)) {
                                            var94 = 2072058584 ^ var74;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -145662063
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1932189570 ^ var74)) {
                                                var94 = 1430766366 ^ var74;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1232282845
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1401897090 ^ var74)
                                                    )
                                                 {
                                                    var94 = 1200440746 ^ var74;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 2021915009
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74)
                                                            == (1001655105 ^ var74)) {
                                                        var94 = 1760423276 ^ var74;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -1046434422
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74)
                                                                == (559024100 ^ var74)) {
                                                            var94 = 1741041750 ^ var74;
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
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -1379534199) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1713775245 ^ var74)) {
                        int var92 = 767713131 ^ var74;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == -2051498350
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (14890461 ^ var74)) {
                            var92 = 1089896852 ^ var74;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -843342157) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (2146084422 ^ var74)) {
                    int var90 = 1861034199 ^ var74;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == 1479159603
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) == (1440236765 ^ var74)) {
                        var90 = 994966534 ^ var74;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != -1058742966) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var74) != (237003689 ^ var74));

        int var89 = 1329450938 ^ var74;
        throw new IllegalAccessException("double");
    }

    @Override
    public void onPacketSendEvent(SendPacketEvent par0) {
        int var39 = 1649714573 ^ 745937836 ^ 51498831;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1771801458) {
            var39 = 1179747293 ^ var39;
            SendPacketEvent var2 = par0;
            Packet var6 = var2.getPacket();
            byte var7 = var6 instanceof C07PacketPlayerDigging;
            if (var7 == (191034035 ^ var39)) {
                var39 = m2282(var39, 1496601904);
            } else {
                label327: {
                    label326: {
                        label325: {
                            label324: {
                                label348: {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1528272280) {
                                        var39 ^= 102630018;
                                        SendPacketEvent var8 = par0;
                                        Packet var9 = var8.getPacket();
                                        C07PacketPlayerDigging var10 = (C07PacketPlayerDigging)var9;
                                        C07PacketPlayerDigging var5 = var10;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1810334088) {
                                            break label348;
                                        }

                                        var39 = 159588005 ^ var39;
                                        C07PacketPlayerDigging var11 = var5;
                                        C07PacketPlayerDigging.Action var12 = var11.getStatus();
                                        C07PacketPlayerDigging.Action var3 = C07PacketPlayerDigging.Action.START_DESTROY_BLOCK;
                                        if (var12 == var3) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 671052960) {
                                                break label324;
                                            }

                                            var39 = 967835628 ^ var39;
                                            SpeedMine var13 = this;
                                            byte var24 = (byte)(1028657529 ^ var39);
                                            var13.f2283 = (boolean)var24;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -360674367) {
                                                var39 = 1113062458 ^ var39;
                                                SpeedMine var14 = this;
                                                C07PacketPlayerDigging var25 = var5;
                                                BlockPos var26 = var25.getPosition();
                                                var14.f2282 = var26;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -130061805) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -130061805) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var39)
                                                            != (1837134324 ^ var39)
                                                    );

                                                    int var75 = 185482139 ^ var39;
                                                    throw new IOException("double");
                                                }

                                                var39 = 659784417 ^ var39;
                                                SpeedMine var15 = this;
                                                C07PacketPlayerDigging var27 = var5;
                                                EnumFacing var28 = var27.getFacing();
                                                var15.f2281 = var28;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1029472998) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1029472998) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var39)
                                                            != (2091937357 ^ var39)
                                                    );

                                                    int var74 = 1052949608 ^ var39;
                                                    throw new IOException("double");
                                                }

                                                var39 = 1668570911 ^ var39;
                                                SpeedMine var16 = this;
                                                float var29 = 0.0F;
                                                var16.f2284 = var29;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -654211615) {
                                                    break label326;
                                                }

                                                var39 = 706807028 ^ var39;

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var39) != 15877194) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var42) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var39)) {
                                                        case -2012634560:
                                                            var39 = 1049905266 ^ var39;
                                                            break;
                                                        case 1084477714:
                                                            var39 = 1736508952 ^ var39;
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 2091639249) {
                                                    var39 = m2282(var39, 2109987769);
                                                    return;
                                                }
                                                break label325;
                                            }
                                        } else {
                                            label346: {
                                                var39 = 1874862088 ^ var39;
                                                C07PacketPlayerDigging var17 = var5;
                                                C07PacketPlayerDigging.Action var18 = var17.getStatus();
                                                C07PacketPlayerDigging.Action var30 = C07PacketPlayerDigging.Action.ABORT_DESTROY_BLOCK;
                                                byte var23;
                                                if (var18 == var30) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1509848291) {
                                                        break label327;
                                                    }

                                                    var39 = 2071288242 ^ var39;
                                                    var23 = (byte)(273323823 ^ var39);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -2108376720) {
                                                        break label348;
                                                    }

                                                    var39 = 2125650921 ^ var39;

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var39) != 117537337) {
                                                            throw null;
                                                        }

                                                        throw new IOException();
                                                    } catch (IOException var41) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var39)) {
                                                            case 751253706:
                                                                var39 = 959835052 ^ var39;
                                                                break;
                                                            case 2009228859:
                                                                var39 = 307576946 ^ var39;
                                                                break;
                                                            default:
                                                                throw new IllegalAccessException("Error in hash");
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -446143061) {
                                                        break label348;
                                                    }

                                                    label318:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var39)) {
                                                            case 26162227:
                                                                var39 ^= 1791544559;
                                                                break label318;
                                                            case 526417882:
                                                            default:
                                                                break label326;
                                                            case 1763905112:
                                                                break label318;
                                                            case 1917490735:
                                                        }
                                                    }
                                                } else {
                                                    var39 = m2282(var39, 379070350);
                                                    var23 = (byte)(2108156178 ^ var39);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -314619757) {
                                                        break label324;
                                                    }

                                                    var39 = 1807886664 ^ var39;
                                                }

                                                C07PacketPlayerDigging var31 = var5;
                                                C07PacketPlayerDigging.Action var32 = var31.getStatus();
                                                C07PacketPlayerDigging.Action var4 = C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK;
                                                byte var36;
                                                if (var32 == var4) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1288830256) {
                                                        break label346;
                                                    }

                                                    var39 = 1312984220 ^ var39;
                                                    var36 = (byte)(1478970567 ^ var39);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1053137358) {
                                                        break label327;
                                                    }

                                                    var39 = 1144430756 ^ var39;

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var39) != 107128300) {
                                                            throw null;
                                                        }

                                                        throw new IOException();
                                                    } catch (IOException var40) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var39)) {
                                                            case -527473904:
                                                                var39 = 1716797449 ^ var39;
                                                                break;
                                                            case 1339133152:
                                                                var39 = 1941937655 ^ var39;
                                                                break;
                                                            default:
                                                                throw new RuntimeException("Error in hash");
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -768777381) {
                                                        break label346;
                                                    }

                                                    var39 ^= 1681107557;
                                                } else {
                                                    var39 = 1619359093 ^ var39;
                                                    var36 = (byte)(1994437935 ^ var39);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1224365701) {
                                                        break label325;
                                                    }

                                                    var39 = 1754706721 ^ var39;
                                                }

                                                int var19 = var23 | var36;
                                                if (var19 == (511051278 ^ var39)) {
                                                    var39 = 1277206925 ^ var39;
                                                    return;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -206557072) {
                                                    break label326;
                                                }

                                                var39 = 2019299610 ^ var39;
                                                SpeedMine var20 = this;
                                                byte var33 = (byte)(1714034452 ^ var39);
                                                var20.f2283 = (boolean)var33;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 827373731) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 827373731) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (64117277 ^ var39)
                                                    );

                                                    int var61 = 898284332 ^ var39;
                                                    throw new RuntimeException("double");
                                                }

                                                var39 = 1142892261 ^ var39;
                                                SpeedMine var21 = this;
                                                Object var34 = null;
                                                var21.f2282 = (BlockPos)var34;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 296325001) {
                                                    var39 ^= 410508239;
                                                    SpeedMine var22 = this;
                                                    Object var35 = null;
                                                    var22.f2281 = (EnumFacing)var35;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -770223631) {
                                                        var39 = 1746161085 ^ var39;
                                                        return;
                                                    }
                                                    break label326;
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 296325001) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (644562804 ^ var39)) {
                                            int var62 = 410992595 ^ var39;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1288830256
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (153428483 ^ var39)) {
                                                var62 = 1683647970 ^ var39;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -360674367
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1360172146 ^ var39)
                                                    )
                                                 {
                                                    var62 = 1761842649 ^ var39;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1528272280
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39)
                                                            == (1872965163 ^ var39)) {
                                                        var62 = 207218098 ^ var39;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -768777381
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39)
                                                                == (716672091 ^ var39)) {
                                                            var62 = 1138041068 ^ var39;
                                                            throw new IOException();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1833616358) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (903674378 ^ var39)) {
                                        int var78 = 1263819978 ^ var39;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -2108376720
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (130295568 ^ var39)) {
                                            var78 = 1886913234 ^ var39;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1810334088
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (632029944 ^ var39)) {
                                                var78 = 2026649645 ^ var39;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -446143061
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1387542525 ^ var39)
                                                    )
                                                 {
                                                    var78 = 176567971 ^ var39;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 671052960) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1519653564 ^ var39)) {
                                    int var76 = 1081753081 ^ var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -314619757
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (14338761 ^ var39)) {
                                        var76 = 932514451 ^ var39;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 2091639249) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1460812737 ^ var39)) {
                                int var67 = 1433639871 ^ var39;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1224365701
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2013990792 ^ var39)) {
                                    var67 = 839410840 ^ var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1084477714
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1908235820 ^ var39)) {
                                        var67 = 407801184 ^ var39;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -770223631) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (495276244 ^ var39)) {
                            int var70 = 1593046047 ^ var39;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -206557072
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1050441090 ^ var39)) {
                                var70 = 1374527223 ^ var39;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 751253706
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1423532307 ^ var39)) {
                                    var70 = 112254377 ^ var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -654211615
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2071663893 ^ var39)) {
                                        var70 = 1542165517 ^ var39;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1509848291) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (181767168 ^ var39)) {
                        int var57 = 1359498949 ^ var39;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1053137358
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1406511075 ^ var39)) {
                            var57 = 195935526 ^ var39;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -2012634560
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (891091568 ^ var39)) {
                                var57 = 332122053 ^ var39;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -527473904
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1524972734 ^ var39)) {
                                    var57 = 2030672944 ^ var39;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1771801458) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (1620902089 ^ var39));

            int var10000 = 2144546834 ^ var39;
            throw new IOException("double");
        }
    }

    static {
        f2288[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f2288[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f2288[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f2288[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f2288[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f2288[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f2288[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f2288[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f2288[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f2288[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f2288[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f2288[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f2288[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f2288[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f2288[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f2288[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f2288[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(-7508680865009589738L).nextInt();
        f2285 = -31078958 ^ var3;
    }

    public static String lcbdcwczvk(byte[] par0, int par1) {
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
        String var29 = f2287;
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

    private static byte[] m2281() {
        return new byte[0];
    }

    private static int m2282(int par0, int par1) {
        return par0 ^ par1;
    }
}
