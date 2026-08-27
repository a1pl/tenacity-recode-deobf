package dev.tenacity.module.impl.movement;


import dev.tenacity.utils.player.PlayerUtils;
import dev.tenacity.event.impl.player.UpdateEvent;
import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.event.impl.player.BoundingBoxEvent;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class Jesus extends Module {
    private ModeSetting f2193;
    private boolean f2194;
    private boolean f2195;
    private static int f2196;
    private transient int f2197;
    private static byte[] f2198 = m2216();
    private static String[] f2199 = new String[19];

    public Jesus() {
        super("Jesus", Category.MOVEMENT, "Walks on water, like jesus");
        int var25 = 31613327 ^ 1618738087;
        
        String var2 = "Jesus";
        Category var3 = Category.MOVEMENT;
        String var4 = "Walks on water, like jesus";
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                case 219806516:
                    var25 = 2113609843 ^ var25;
                case 870861881:
                    var25 = 1691039591 ^ 298550154 ^ Integer.parseInt("1768033974");
                    this.f2197 = 1113277336 ^ f2196;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                            case 11573223:
                                break label25;
                            case 82729524:
                                break;
                            case 117396850:
                                var25 ^= 525289438;
                                break label25;
                            case 541960654:
                            default:
                                throw new IOException();
                        }
                    }
                case 433188798:
                    break;
                case 855398181:
                default:
                    throw new IOException();
            }
        }

        var25 = 1572524200 ^ var25;
        Jesus var9 = this;
        String var14 = "Mode";
        String var5 = "Vanilla";
        byte var6 = 3;
        String[] var18 = new String[var6];
        byte var7 = 0;
        String var8 = "Vanilla";
        var18[var7] = var8;
        byte var19 = 1;
        String var21 = "Verus";
        var18[var19] = var21;
        byte var20 = 2;
        String var22 = "NCP";
        var18[var20] = var22;
        ModeSetting var11 = new ModeSetting(var14, var5, var18);
        var9.f2193 = var11;
        var25 = 905561159 ^ var25;
        Jesus var10 = this;
        byte var12 = 1;
        Setting[] var13 = new Setting[var12];
        byte var15 = 0;
        Jesus var16 = this;
        ModeSetting var17 = var16.f2193;
        var13[var15] = var17;
        var10.addSettings(var13);
        var25 = 1757337150 ^ var25;
    }


    public void onBoundingBoxEvent(BoundingBoxEvent par0) {
        int var104;
        label309: {
            label308: {
                label307: {
                    label336: {
                        label305: {
                            label304: {
                                label318: {
                                    var104 = 1820767155 ^ 823582137 ^ 1093505077;
                                    label291:
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == -437259784) {
                                        var104 = 46430924 ^ var104;
                                        BoundingBoxEvent var2 = par0;
                                        Block var21 = var2.getBlock();
                                        Material var22 = var21.getMaterial();
                                        byte var23 = (byte)((var22.isLiquid()) ? 1 : 0);
                                        if (var23 != (511280371 ^ var104)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -204724328) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -204724328) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != (1051978311 ^ var104)
                                                );

                                                int var10000 = 2014846480 ^ var104;
                                                throw new IllegalAccessException("double");
                                            }

                                            var104 = 1853044864 ^ var104;
                                            Jesus var24 = this;
                                            ModeSetting var25 = var24.f2193;
                                            String var3 = rdtgiunyvz(m2217(), var104);
                                            byte var26 = (byte)((var25.is(var3)) ? 1 : 0);
                                            if (var26 != (1879751795 ^ var104)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -2141854821) {
                                                    break label304;
                                                }

                                                var104 ^= 1398872203;
                                                double var27 = -5.0;
                                                double var4 = -1.0;
                                                double var7 = -5.0;
                                                double var10 = 5.0;
                                                double var13 = 1.0;
                                                double var16 = 5.0;
                                                AxisAlignedBB var29 = AxisAlignedBB.fromBounds(
                                                    var27, var4, var7, var10, var13, var16
                                                );
                                                BoundingBoxEvent var55 = par0;
                                                BlockPos var56 = var55.getBlockPos();
                                                int var57 = var56.getX();
                                                double var58 = var57;
                                                BoundingBoxEvent var6 = par0;
                                                BlockPos var69 = var6.getBlockPos();
                                                int var70 = var69.getY();
                                                double var71 = var70;
                                                BoundingBoxEvent var9 = par0;
                                                BlockPos var77 = var9.getBlockPos();
                                                int var78 = var77.getZ();
                                                double var79 = var78;
                                                AxisAlignedBB var30 = var29.offset(var58, var71, var79);
                                                AxisAlignedBB var20 = var30;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 459089857) {
                                                    break label309;
                                                }

                                                var104 = 275240975 ^ var104;
                                                Jesus var31 = this;
                                                byte var60 = (byte)(856456438 ^ var104);
                                                var31.f2194 = (var60 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -1738283079) {
                                                    break label336;
                                                }

                                                var104 ^= 336336700;
                                                BoundingBoxEvent var32 = par0;
                                                AxisAlignedBB var61 = var20;
                                                var32.setBoundingBox(var61);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 939744857) {
                                                    break label336;
                                                }

                                                var104 = 2083931518 ^ var104;
                                            } else {
                                                label297:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var104)) {
                                                        case 152354068:
                                                            var104 ^= 725390022;
                                                            break label297;
                                                        case 158683835:
                                                            break;
                                                        case 996786287:
                                                        default:
                                                            break label305;
                                                        case 1005364563:
                                                            break label297;
                                                    }
                                                }
                                            }
                                        } else {
                                            var104 = m2221(var104, 1162848838);
                                        }

                                        Jesus var33 = this;
                                        ModeSetting var34 = var33.f2193;
                                        String var62 = rdtgiunyvz(m2218(), var104);
                                        byte var35 = (byte)((var34.is(var62)) ? 1 : 0);
                                        if (var35 != (1530277557 ^ var104)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -642681430) {
                                                break label307;
                                            }

                                            var104 ^= 1970570688;
                                            Jesus var36 = this;
                                            byte var37 = (byte)((var36.isEnabled()) ? 1 : 0);
                                            if (var37 != (776121205 ^ var104)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 1914002345) {
                                                    break label308;
                                                }

                                                var104 ^= 638190557;
                                                Minecraft var38 = mc;
                                                EntityPlayerSP var39 = var38.thePlayer;
                                                byte var40 = (byte)((var39.isSneaking()) ? 1 : 0);
                                                if (var40 != (138979496 ^ var104)) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var104)) {
                                                            case 839309:
                                                                var104 = 419953409 ^ var104;
                                                                return;
                                                            case 549880492:
                                                                break;
                                                            case 1485247627:
                                                            default:
                                                                break label307;
                                                            case 1692902024:
                                                                return;
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 1111835968) {
                                                    break label308;
                                                }

                                                var104 = 1470067179 ^ var104;
                                                Minecraft var41 = mc;
                                                EntityPlayerSP var42 = var41.thePlayer;
                                                float var43 = var42.fallDistance;
                                                float var63 = 3.0F;
                                                float var139;
                                                int var44 = (var139 = var43 - var63) == 0.0F
                                                    ? 0
                                                    : (var139 < 0.0F ? -1 : 1);
                                                if (var44 > (1607981379 ^ var104)) {
                                                    var104 = m2221(var104, 1318619882);
                                                    return;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -21050854) {
                                                    break label291;
                                                }

                                                var104 = 81680056 ^ var104;
                                                Minecraft var45 = mc;
                                                EntityPlayerSP var46 = var45.thePlayer;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -666075174) {
                                                    break label336;
                                                }

                                                var104 = 2061537670 ^ var104;
                                                byte var47 = (byte)((var46.isBurning()) ? 1 : 0);
                                                if (var47 != (568925821 ^ var104)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == 256439273) {
                                                        var104 = 816205268 ^ var104;
                                                        return;
                                                    }
                                                    break label304;
                                                }

                                                label278:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var104)) {
                                                        case 28543739:
                                                            var104 ^= 110164615;
                                                            break label278;
                                                        case 203505318:
                                                        default:
                                                            break label309;
                                                        case 858549009:
                                                            break label278;
                                                        case 1358512572:
                                                    }
                                                }
                                            } else {
                                                var104 ^= 154881935;
                                            }
                                        } else {
                                            var104 ^= 2085603919;
                                        }

                                        BoundingBoxEvent var48 = par0;
                                        Block var49 = var48.getBlock();
                                        byte var50 = (byte)((var49 instanceof BlockLiquid) ? 1 : 0);
                                        if (var50 == (662299898 ^ var104)) {
                                            var104 = m2221(var104, 2022534900);
                                            return;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 1003431889) {
                                            break label318;
                                        }

                                        var104 ^= 571295882;
                                        byte var51 = (byte)((PlayerUtils.isOnLiquid()) ? 1 : 0);
                                        if (var51 != (91532400 ^ var104)) {
                                            var104 = 1518347902 ^ var104;
                                            return;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 732259200) {
                                            break label304;
                                        }

                                        var104 = 1772737083 ^ var104;
                                        BoundingBoxEvent var52 = par0;
                                        BlockPos var53 = var52.getBlockPos();
                                        BlockPos var99 = var53;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 1726739035) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 1726739035) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != (94559000 ^ var104));

                                            int var129 = 1196615844 ^ var104;
                                            throw new IllegalAccessException("double");
                                        }

                                        var104 = 2085365788 ^ var104;
                                        BoundingBoxEvent var54 = par0;
                                        BlockPos var64 = var99;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -2071285064) {
                                            break label305;
                                        }

                                        var104 = 770438673 ^ var104;
                                        int var65 = var64.getX();
                                        double var66 = var65;
                                        BlockPos var73 = var99;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -338361807) {
                                            break label336;
                                        }

                                        var104 = 257507927 ^ var104;
                                        int var74 = var73.getY();
                                        double var75 = var74;
                                        BlockPos var81 = var99;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -1860235127) {
                                            break label304;
                                        }

                                        var104 ^= 1808422783;
                                        int var82 = var81.getZ();
                                        double var83 = var82;
                                        BlockPos var12 = var99;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -816993422) {
                                            break label318;
                                        }

                                        var104 = 1665037009 ^ var104;
                                        int var85 = var12.getX();
                                        byte var89 = (byte)(987219902 ^ var104);
                                        int var86 = var85 + var89;
                                        double var87 = var86;
                                        BlockPos var15 = var99;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == -692175367) {
                                            var104 = 366733558 ^ var104;
                                            int var90 = var15.getY();
                                            byte var94 = (byte)(789327688 ^ var104);
                                            int var91 = var90 + var94;
                                            double var92 = var91;
                                            BlockPos var18 = var99;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == 2019654217) {
                                                var104 = 305598377 ^ var104;
                                                int var95 = var18.getZ();
                                                byte var19 = (byte)(1027285217 ^ var104);
                                                int var96 = var95 + var19;
                                                double var97 = var96;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -371652863) {
                                                    break label336;
                                                }

                                                var104 = 1441854629 ^ var104;
                                                AxisAlignedBB var68 = AxisAlignedBB.fromBounds(
                                                    var66, var75, var83, var87, var92, var97
                                                );
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 1180607019) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 1180607019) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var104)
                                                            != (862062653 ^ var104)
                                                    );

                                                    int var122 = 1642692723 ^ var104;
                                                    throw new IOException("double");
                                                }

                                                var104 = 1081891545 ^ var104;
                                                var54.setBoundingBox(var68);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == 1169978593) {
                                                    var104 = 2000880786 ^ var104;
                                                    return;
                                                }
                                                break label304;
                                            }
                                            break label318;
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -437259784) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (35608761 ^ var104)) {
                                            int var119 = 362702939 ^ var104;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == -21050854
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (1807266666 ^ var104)) {
                                                var119 = 1315617316 ^ var104;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == -692175367
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104)
                                                        == (340374037 ^ var104)) {
                                                    var119 = 411764173 ^ var104;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -816993422) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (1637570077 ^ var104)) {
                                        int var136 = 948910730 ^ var104;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == 2019654217
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (190015582 ^ var104)) {
                                            var136 = 399548714 ^ var104;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == 1003431889
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (1153466259 ^ var104)) {
                                                var136 = 1790602521 ^ var104;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -1860235127) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (558042936 ^ var104)) {
                                    int var130 = 169376339 ^ var104;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == -6008718
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (2048390056 ^ var104)) {
                                        var130 = 2147383895 ^ var104;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == -2141854821
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (686567039 ^ var104)) {
                                            var130 = 1540359243 ^ var104;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == 256439273
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (1454803373 ^ var104)) {
                                                var130 = 1939935667 ^ var104;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == 732259200
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104)
                                                        == (1203334167 ^ var104)) {
                                                    var130 = 1859097329 ^ var104;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == 1169978593
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104)
                                                            == (287855003 ^ var104)) {
                                                        var130 = 1564290756 ^ var104;
                                                        throw new RuntimeException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -2071285064) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != (1741432557 ^ var104));

                        int var128 = 1537823863 ^ var104;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -666075174) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (289815805 ^ var104)) {
                            int var123 = 1066636974 ^ var104;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == -371652863
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (47739914 ^ var104)) {
                                var123 = 2098804810 ^ var104;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == -1738283079
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (1052634620 ^ var104)) {
                                    var123 = 1389454644 ^ var104;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == -338361807
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (649257277 ^ var104)) {
                                        var123 = 62868843 ^ var104;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == 939744857
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (797837490 ^ var104)) {
                                            var123 = 1612759363 ^ var104;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != -1971675832) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (103819841 ^ var104)) {
                        int var117 = 56640268 ^ var104;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == -642681430
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (1137185227 ^ var104)) {
                            var117 = 678486300 ^ var104;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 1111835968) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (1023185962 ^ var104)) {
                    int var115 = 1157452092 ^ var104;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == 1914002345
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) == (1706932185 ^ var104)) {
                        var115 = 397854187 ^ var104;
                        throw new IOException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != 459089857) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var104) != (1268632140 ^ var104));

        int var114 = 542929991 ^ var104;
        throw new RuntimeException("double");
    }

    @Override
    public void onUpdateEvent(UpdateEvent par0) {
        int var19;
        label99: {
            var19 = 2062469268 ^ 1842113701 ^ 1093505077;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1334206430) {
                var19 = 2081876840 ^ var19;
                byte var2 = (byte)((PlayerUtils.isOnLiquid()) ? 1 : 0);
                if (var2 == (706338668 ^ var19)) {
                    var19 = m2221(var19, 2147100176);
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1355742049) {
                    break label99;
                }

                var19 ^= 847747322;
                Jesus var4 = this;
                byte var5 = (byte)((var4.isEnabled()) ? 1 : 0);
                if (var5 == (413026198 ^ var19)) {
                    var19 = m2221(var19, 1300086506);
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -990757712) {
                    break label99;
                }

                var19 = 1960595577 ^ var19;
                Jesus var6 = this;
                ModeSetting var7 = var6.f2193;
                String var3 = rdtgiunyvz(m2219(), var19);
                byte var8 = (byte)((var7.is(var3)) ? 1 : 0);
                if (var8 != (1816270831 ^ var19)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1645264763) {
                        var19 ^= 538485784;
                        Minecraft var9 = mc;
                        GameSettings var10 = var9.gameSettings;
                        KeyBinding var11 = var10.keyBindSneak;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1658167226) {
                            var19 ^= 1776951744;
                            byte var12 = (byte)((var11.isKeyDown()) ? 1 : 0);
                            if (var12 != (632328759 ^ var19)) {
                                var19 = m2221(var19, 1884515147);
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 763662777) {
                                var19 = 1237700778 ^ var19;
                                Minecraft var13 = mc;
                                EntityPlayerSP var14 = var13.thePlayer;
                                double var15 = 0.08;
                                var14.motionY = var15;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1672090859) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1672090859) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (917255274 ^ var19)) {
                                            int var29 = 842243010 ^ var19;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1356870686
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1979019146 ^ var19)) {
                                                var29 = 1652529216 ^ var19;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                var19 = 966179809 ^ var19;
                                return;
                            }
                        }
                    }
                } else {
                    label95:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var19)) {
                            case 29385245:
                                var19 = 966913683 ^ var19;
                                return;
                            case 483315581:
                                return;
                            case 1051921597:
                                break;
                            case 1769562465:
                            default:
                                break label95;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1658167226) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (2137452061 ^ var19)) {
                    int var10000 = 1438869794 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1334206430
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (702747666 ^ var19)) {
                        var10000 = 1731829292 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1645264763
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1678226400 ^ var19)) {
                            var10000 = 587293910 ^ var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 763662777
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1318978725 ^ var19)) {
                                var10000 = 348600907 ^ var19;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -990757712) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (936592896 ^ var19)) {
                int var31 = 1912551186 ^ var19;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1355742049
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (725348802 ^ var19)) {
                    var31 = 132183251 ^ var19;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }


    public void onPacketSendEvent(SendPacketEvent par0) {
        int var33;
        label299: {
            label321: {
                label297: {
                    var33 = 469338930 ^ 1850361046 ^ 1093505077;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1527578999) {
                        var33 ^= 583800871;
                        SendPacketEvent var2 = par0;
                        Packet var5 = var2.getPacket();
                        byte var6 = (byte)((var5 instanceof C03PacketPlayer) ? 1 : 0);
                        if (var6 == (374491126 ^ var33)) {
                            var33 = 506868727 ^ var33;
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1299038288) {
                            var33 ^= 429093160;
                            SendPacketEvent var7 = par0;
                            Packet var8 = var7.getPacket();
                            C03PacketPlayer var9 = (C03PacketPlayer)var8;
                            C03PacketPlayer var4 = var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 2114565872) {
                                break label297;
                            }

                            var33 ^= 346353871;
                            Minecraft var10 = mc;
                            GameSettings var11 = var10.gameSettings;
                            KeyBinding var12 = var11.keyBindSneak;
                            byte var13 = (byte)((var12.isKeyDown()) ? 1 : 0);
                            if (var13 != (459654673 ^ var33)) {
                                var33 = 318878224 ^ var33;
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -617729912) {
                                var33 ^= 1638014191;
                                Minecraft var14 = mc;
                                EntityPlayerSP var15 = var14.thePlayer;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -700524557) {
                                    var33 = 1942226691 ^ var33;
                                    byte var16 = (byte)((var15.isInWater()) ? 1 : 0);
                                    if (var16 != (151248381 ^ var33)) {
                                        var33 = m2221(var33, 23570940);
                                        return;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1209987048) {
                                        break label321;
                                    }

                                    var33 = 538509752 ^ var33;
                                    byte var17 = (byte)((PlayerUtils.isOnLiquid()) ? 1 : 0);
                                    if (var17 == (689626181 ^ var33)) {
                                        var33 = m2221(var33, 561948740);
                                        return;
                                    }

                                    label289:
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1222042153) {
                                        var33 ^= 1875555809;
                                        Jesus var18 = this;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 914574626) {
                                            break label299;
                                        }

                                        var33 = 1153833245 ^ var33;
                                        byte var19 = (byte)((var18.m2215()) ? 1 : 0);
                                        if (var19 != (35025081 ^ var33)) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                                    case 32836539:
                                                        var33 = 175244472 ^ var33;
                                                        return;
                                                    case 526984360:
                                                        break;
                                                    case 1739683673:
                                                        return;
                                                    case 2006525602:
                                                    default:
                                                        break label321;
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 280200648) {
                                            break label321;
                                        }

                                        var33 = 964021584 ^ var33;
                                        C03PacketPlayer var20 = var4;
                                        double var22 = var20.y;
                                        Jesus var3 = this;
                                        byte var29 = (byte)((var3.f2195) ? 1 : 0);
                                        double var30;
                                        if (var29 != (996392425 ^ var33)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -618795191) {
                                                break label289;
                                            }

                                            var33 ^= 829096463;
                                            var30 = 0.001;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1346764592) {
                                                break label299;
                                            }

                                            label273:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                                    case 57735621:
                                                        var33 ^= 2138921410;
                                                        break label273;
                                                    case 207491389:
                                                    default:
                                                        break label289;
                                                    case 840592708:
                                                        break;
                                                    case 864753131:
                                                        break label273;
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var33) != 60037264) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var35) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var33)) {
                                                    case -2132871205:
                                                        var33 = m2221(var33, 1952868007);
                                                        break;
                                                    case -1414581981:
                                                        var33 = m2221(var33, 1896373880);
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 602784480) {
                                                break label321;
                                            }

                                            var33 = 1067573582 ^ var33;
                                        } else {
                                            label281:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                                    case 51446928:
                                                        var33 ^= 1332038271;
                                                        break label281;
                                                    case 55646814:
                                                        break;
                                                    case 319778030:
                                                    default:
                                                        break label297;
                                                    case 623243774:
                                                        break label281;
                                                }
                                            }

                                            var30 = 0.0;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1606959949) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1606959949) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33)
                                                        == (1462277828 ^ var33)) {
                                                        int var59 = 2142368207 ^ var33;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1126408200
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33)
                                                                == (1689029452 ^ var33)) {
                                                            var59 = 500147777 ^ var33;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var33 = 1339731588 ^ var33;
                                        }

                                        double var24 = var22 - var30;
                                        var20.y = var24;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -555562863) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -555562863) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (698547597 ^ var33));

                                            int var58 = 679445135 ^ var33;
                                            throw new RuntimeException("double");
                                        }

                                        var33 = 1324570167 ^ var33;
                                        Jesus var21 = this;
                                        Jesus var26 = this;
                                        byte var27 = (byte)((var26.f2195) ? 1 : 0);
                                        byte var28;
                                        if (var27 == (1966018341 ^ var33)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1451722453) {
                                                break label299;
                                            }

                                            var33 = 494699312 ^ var33;
                                            var28 = (byte)(1750305812 ^ var33);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1117544619) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1117544619) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (1102898059 ^ var33)
                                                );

                                                int var10000 = 178724029 ^ var33;
                                                throw new RuntimeException("double");
                                            }

                                            var33 = 1313760411 ^ var33;

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var33) != 165270670) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var34) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var33)) {
                                                    case 557109274:
                                                        var33 = m2221(var33, 1877008198);
                                                        break;
                                                    case 820986993:
                                                        var33 = 232500683 ^ var33;
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1580345897) {
                                                break label289;
                                            }

                                            var33 ^= 331881131;
                                        } else {
                                            var33 = m2221(var33, 1501771116);
                                            var28 = (byte)(749484617 ^ var33);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1700909641) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1414581981) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (863152891 ^ var33)
                                                        )
                                                     {
                                                        int var56 = 1827032369 ^ var33;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1700909641
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33)
                                                                == (1267602694 ^ var33)) {
                                                            var56 = 1351886913 ^ var33;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var33 = 346187175 ^ var33;
                                        }

                                        var21.f2195 = (var28 != 0);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1066205327) {
                                            var33 = 812264431 ^ var33;
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -617729912) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1408399646 ^ var33)) {
                            int var47 = 293470625 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1527578999
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1093150035 ^ var33)) {
                                var47 = 1463180774 ^ var33;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1066205327
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (366027850 ^ var33)) {
                                    var47 = 881776478 ^ var33;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1222042153
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (148749677 ^ var33)) {
                                        var47 = 1776092250 ^ var33;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -2132871205
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1088605500 ^ var33)) {
                                            var47 = 6511190 ^ var33;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1580345897
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (512634700 ^ var33)) {
                                                var47 = 1702926770 ^ var33;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -618795191
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (285204852 ^ var33)) {
                                                    var47 = 1749026312 ^ var33;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -700524557
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33)
                                                            == (501139119 ^ var33)) {
                                                        var47 = 1820542211 ^ var33;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1299038288
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33)
                                                                == (37217388 ^ var33)) {
                                                            var47 = 1382548134 ^ var33;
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
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 2114565872) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (197482063 ^ var33));

                int var69 = 125996595 ^ var33;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 280200648) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1858901062 ^ var33)) {
                    int var65 = 1812258985 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 602784480
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (2139863133 ^ var33)) {
                        var65 = 364686317 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 557109274
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (420522015 ^ var33)) {
                            var65 = 1818650634 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1209987048
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (537857189 ^ var33)) {
                                var65 = 1220490698 ^ var33;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 914574626) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1537457125 ^ var33)) {
                int var61 = 1467964597 ^ var33;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 820986993
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1225850617 ^ var33)) {
                    var61 = 1780752527 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1451722453
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (384002807 ^ var33)) {
                        var61 = 1237365434 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1346764592
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1848862504 ^ var33)) {
                            var61 = 1547580503 ^ var33;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }
    }


    public void onMotionEvent(Location par0) {
        int var49;
        label157: {
            label166: {
                var49 = 565450309 ^ 1548609487 ^ 1093505077;
                label129:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -425521671) {
                    var49 ^= 1719552764;
                    Jesus var2 = this;
                    Jesus var3 = this;
                    ModeSetting var30 = var3.f2193;
                    String var31 = var30.getMode();
                    var2.setSuffix(var31);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -716088806) {
                        break label166;
                    }

                    var49 ^= 1547100742;
                    Location var9 = par0;
                    byte var10 = var9.isPre();
                    if (var10 == (110938373 ^ var49)) {
                        var49 = 583513170 ^ var49;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 887506984) {
                        break label157;
                    }

                    var49 ^= 268733914;
                    Jesus var11 = this;
                    byte var12 = (byte)((var11.f2194) ? 1 : 0);
                    if (var12 != (379077855 ^ var49)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1262344456) {
                            break label157;
                        }

                        byte var8;
                        var49 = 1094754270 ^ var49;
                        Jesus var13 = this;
                        ModeSetting var14 = var13.f2193;
                        String var15 = var14.getMode();
                        String var7 = var15;
                        byte var16 = (byte)(-1473829634 ^ var49);
                        var8 = var16;
                        String var17 = var7;
                        int var18 = var17.hashCode();
                        int var51 = var18 ^ var49;
                        label141:
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                            case 20135081:
                                var49 = 1583989689 ^ var49;
                                String var19 = var7;
                                String var32 = rdtgiunyvz(m2220(), var49);
                                byte var20 = (byte)((var19.equals(var32)) ? 1 : 0);
                                if (var20 != (162601144 ^ var49)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1300809152) {
                                        break label157;
                                    }

                                    var49 ^= 253153385;
                                    byte var21 = (byte)(111659217 ^ var49);
                                    var8 = var21;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 893273736) {
                                        break label166;
                                    }

                                    var49 ^= 1663038337;
                                    break;
                                } else {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                            case 46601813:
                                                var49 ^= 1812538344;
                                                break label141;
                                            case 145478403:
                                                break;
                                            case 1036729578:
                                                break label141;
                                            case 1617144050:
                                            default:
                                                break label129;
                                        }
                                    }
                                }
                            default:
                                var49 = m2221(var49, 845209681);
                        }

                        byte var22 = var8;
                        var51 = var22 ^ var49;
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                            case 85235539:
                                var49 = m2221(var49, 220946759);
                                Minecraft var23 = mc;
                                EntityPlayerSP var24 = var23.thePlayer;
                                int var25 = var24.ticksExisted;
                                byte var33 = (byte)(1754487314 ^ var49);
                                int var26 = var25 % var33;
                                if (var26 == (1754487319 ^ var49)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1150996667) {
                                        break label166;
                                    }

                                    var49 = 307058798 ^ var49;
                                    Minecraft var27 = mc;
                                    EntityPlayerSP var28 = var27.thePlayer;
                                    Minecraft var34 = mc;
                                    EntityPlayerSP var35 = var34.thePlayer;
                                    double var36 = var35.posX;
                                    Minecraft var4 = mc;
                                    EntityPlayerSP var39 = var4.thePlayer;
                                    double var40 = var39.posY;
                                    double var5 = 0.1;
                                    double var42 = var40 + var5;
                                    Minecraft var44 = mc;
                                    EntityPlayerSP var45 = var44.thePlayer;
                                    double var46 = var45.posZ;
                                    var28.setPosition(var36, var42, var46);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -688909365) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -688909365) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (658693155 ^ var49));

                                        int var58 = 703349964 ^ var49;
                                        throw new IOException("double");
                                    }

                                    var49 = 1299746020 ^ var49;
                                } else {
                                    var49 = m2221(var49, 1597363338);
                                }
                                break;
                            default:
                                label137:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                        case 85235539:
                                            var49 ^= 1377744333;
                                        case 100577338:
                                            break label137;
                                        case 1414860443:
                                        default:
                                            break label166;
                                        case 2048749472:
                                    }
                                }
                        }
                    } else {
                        var49 ^= 557763138;
                    }

                    Jesus var29 = this;
                    byte var38 = (byte)(933662365 ^ var49);
                    var29.f2194 = (var38 != 0);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1120635671) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1120635671) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (1422426674 ^ var49));

                        int var59 = 1157992509 ^ var49;
                        throw new RuntimeException("double");
                    }

                    var49 = 335410122 ^ var49;
                    return;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 767679107) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (642995670 ^ var49)) {
                        int var10000 = 1729950322 ^ var49;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -425521671
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (496090886 ^ var49)) {
                            var10000 = 683159954 ^ var49;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1150996667) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1570011337 ^ var49)) {
                    int var63 = 221822643 ^ var49;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 893273736
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (727186759 ^ var49)) {
                        var63 = 1449051018 ^ var49;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -716088806
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2007408292 ^ var49)) {
                            var63 = 1018880230 ^ var49;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1094264822
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (931385666 ^ var49)) {
                                var63 = 174365569 ^ var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 584837817
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (909753074 ^ var49)) {
                                    var63 = 94532917 ^ var49;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 887506984) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (138213381 ^ var49)) {
                int var60 = 410958590 ^ var49;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1300809152
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (584343527 ^ var49)) {
                    var60 = 1826020052 ^ var49;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1262344456
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (891723490 ^ var49)) {
                        var60 = 1052207302 ^ var49;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    private boolean m2215() {
        int var58;
        label280: {
            label254: {
                label267: {
                    var58 = 1613434437 ^ 872274557 ^ 1093505077;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -1747312536) {
                        var58 = 85290763 ^ var58;
                        Minecraft var1 = mc;
                        EntityPlayerSP var14 = var1.thePlayer;
                        AxisAlignedBB var15 = var14.getEntityBoundingBox();
                        double var2 = 0.0;
                        double var5 = -0.01;
                        double var7 = 0.0;
                        AxisAlignedBB var16 = var15.offset(var2, var5, var7);
                        AxisAlignedBB var10 = var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -1083090896) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -1083090896) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != (1193327184 ^ var58));

                            int var83 = 1616869194 ^ var58;
                            throw new IllegalAccessException("double");
                        }

                        var58 = 1817151260 ^ var58;
                        AxisAlignedBB var17 = var10;
                        double var18 = var17.minX;
                        int var20 = MathHelper.floor_double(var18);
                        int var11 = var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -586325805) {
                            var58 = 859173723 ^ var58;

                            label251:
                            while (true) {
                                int var21 = var11;
                                AxisAlignedBB var37 = var10;
                                double var38 = var37.maxX;
                                int var40 = MathHelper.floor_double(var38);
                                byte var4 = (byte)(1217683264 ^ var58);
                                int var41 = var40 + var4;
                                if (var21 >= var41) {
                                    var58 = m2221(var58, 1931161521);
                                    return (((byte)(999256304 ^ var58)) != 0);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != 1151531530) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != 1151531530) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != (1721436881 ^ var58));

                                    int var82 = 10857155 ^ var58;
                                    throw new IOException("double");
                                }

                                var58 = 1382649017 ^ var58;
                                AxisAlignedBB var23 = var10;
                                double var24 = var23.minZ;
                                int var26 = MathHelper.floor_double(var24);
                                int var12 = var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -672227392) {
                                    break;
                                }

                                var58 ^= 286619074;

                                label249:
                                while (true) {
                                    int var27 = var12;
                                    AxisAlignedBB var42 = var10;
                                    double var43 = var42.maxZ;
                                    int var45 = MathHelper.floor_double(var43);
                                    byte var48 = (byte)(199796283 ^ var58);
                                    int var46 = var45 + var48;
                                    if (var27 >= var46) {
                                        var58 = m2221(var58, 677693896);
                                        var11 += 596406259 ^ var58;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != 476282769) {
                                            break label267;
                                        }

                                        label190:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var58)) {
                                                case 81804136:
                                                    var58 ^= 2003986896;
                                                case 40798027:
                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var58) != 78413599) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var59) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var58)) {
                                                            case -1477431022:
                                                                var58 ^= 1786251887;
                                                                break label190;
                                                            case 1381348152:
                                                                var58 ^= 885832234;
                                                                break label190;
                                                            default:
                                                                throw new IOException("Error in hash");
                                                        }
                                                    }
                                                case 679756454:
                                                    break;
                                                case 1620159680:
                                                default:
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != 1381348152) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != (937971467 ^ var58)
                                                    );

                                                    int var69 = 840236725 ^ var58;
                                                    throw new RuntimeException("double");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -198155671) {
                                            break label267;
                                        }

                                        var58 = m2221(var58, 1980912396);
                                        break;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != 1598370256) {
                                        break label251;
                                    }

                                    var58 ^= 1259030366;
                                    Minecraft var28 = mc;
                                    WorldClient var29 = var28.theWorld;
                                    int var49 = var11;
                                    double var50 = var49;
                                    AxisAlignedBB var52 = var10;
                                    double var53 = var52.minY;
                                    int var9 = var12;
                                    double var55 = var9;
                                    BlockPos var47 = new BlockPos(var50, var53, var55);
                                    IBlockState var30 = var29.getBlockState(var47);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != 119474978) {
                                        break label251;
                                    }

                                    var58 ^= 1865925502;
                                    Block var31 = var30.getBlock();
                                    Block var13 = var31;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != 2124484817) {
                                        break label254;
                                    }

                                    var58 ^= 149034774;
                                    Block var32 = var13;
                                    byte var33 = (byte)((var32 instanceof BlockLiquid) ? 1 : 0);
                                    if (var33 == (657863948 ^ var58)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != 967944289) {
                                            break label251;
                                        }

                                        var58 ^= 819531080;
                                        Block var34 = var13;
                                        byte var35 = (byte)((var34 instanceof BlockAir) ? 1 : 0);
                                        if (var35 == (401553476 ^ var58)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -1082539488) {
                                                var58 = 821569321 ^ var58;
                                                return (((byte)(655826796 ^ var58)) != 0);
                                            }
                                            break label251;
                                        }

                                        var58 = m2221(var58, 2310834);
                                    } else {
                                        var58 ^= 821710842;
                                    }

                                    var12 += 399276791 ^ var58;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -1100752976) {
                                        break label280;
                                    }

                                    label202:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var58)) {
                                            case 236730864:
                                                var58 ^= 475194442;
                                                break label202;
                                            case 590118792:
                                                break;
                                            case 1347020683:
                                                break label202;
                                            case 1779110248:
                                            default:
                                                break label254;
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var58) != 109271058) {
                                            throw null;
                                        }

                                        throw new IllegalAccessException();
                                    } catch (IllegalAccessException var60) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var58)) {
                                            case 203964025:
                                                var58 ^= 2029769238;
                                                break;
                                            case 1559557600:
                                                var58 ^= 1390431077;
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -873025846) {
                                            break label280;
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var58)) {
                                                case 224782122:
                                                    var58 ^= 1385591779;
                                                    continue label249;
                                                case 789400010:
                                                    break;
                                                case 1274215950:
                                                default:
                                                    break label251;
                                                case 1399324095:
                                                    continue label249;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -1747312536) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (694328410 ^ var58)) {
                            int var72 = 1772061821 ^ var58;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -1477431022
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (501297745 ^ var58)) {
                                var72 = 420049047 ^ var58;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -1082539488
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (2093881141 ^ var58)) {
                                    var72 = 1873221337 ^ var58;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == 967944289
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (1526971243 ^ var58)) {
                                        var72 = 1522937563 ^ var58;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -595884159
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (1791215437 ^ var58)) {
                                            var72 = 281794777 ^ var58;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -586325805
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (1165576675 ^ var58)) {
                                                var72 = 1385417447 ^ var58;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == 1598370256
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (123315092 ^ var58)) {
                                                    var72 = 1431046298 ^ var58;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -672227392
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58)
                                                            == (2100368742 ^ var58)) {
                                                        var72 = 1495879918 ^ var58;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == 119474978
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58)
                                                                == (1170540056 ^ var58)) {
                                                            var72 = 109875217 ^ var58;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == 1559557600
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58)
                                                                    == (1927807253 ^ var58)) {
                                                                var72 = 231753534 ^ var58;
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
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -198155671) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (1035905084 ^ var58)) {
                        int var70 = 106435408 ^ var58;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == 476282769
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (544308473 ^ var58)) {
                            var70 = 1608776877 ^ var58;
                            throw new IOException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != 2124484817) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != (1232646469 ^ var58));

            int var68 = 353825990 ^ var58;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) != -873025846) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (1153912764 ^ var58)) {
                int var10000 = 816468995 ^ var58;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == 203964025
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (823792010 ^ var58)) {
                    var10000 = 1047614310 ^ var58;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == -1100752976
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var58) == (1524101605 ^ var58)) {
                        var10000 = 1360355276 ^ var58;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    static {
        f2199[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2199[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f2199[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f2199[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f2199[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f2199[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f2199[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f2199[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f2199[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f2199[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f2199[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2199[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2199[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f2199[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f2199[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f2199[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f2199[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f2199[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f2199[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(2532959742206892407L).nextInt();
        f2196 = 2067952904 ^ var3;
    }

    public static String rdtgiunyvz(byte[] par0, int par1) {
        int var2 = par1;
        String var10 = Integer.toString(var2);
        byte[] var11 = var10.getBytes();
        byte[] var8 = var11;
        byte var12 = 0;
        int var9 = var12;

        while (true) {
            int var13 = var9;
            byte[] var3 = par0;
            int var17 = var3.length;
            if (var13 >= var17) {
                byte[] var4 = par0;
                Charset var5 = StandardCharsets.UTF_16;
                return new String(var4, var5);
            }

            byte[] var15 = par0;
            int var18 = var9;
            byte var20 = var15[var18];
            byte[] var26 = var8;
            int var6 = var9;
            byte[] var7 = var8;
            int var33 = var7.length;
            int var30 = var6 % var33;
            byte var27 = var26[var30];
            int var21 = var20 ^ var27;
            byte var22 = (byte)var21;
            var15[var18] = var22;
            byte[] var16 = par0;
            int var19 = var9;
            byte var23 = var16[var19];
            byte[] var28 = f2198;
            int var31 = var9;
            byte[] var34 = f2198;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m2216() {
        return new byte[]{
            58,
            21,
            22,
            63,
            74,
            59,
            69,
            20,
            35,
            85,
            62,
            91,
            38,
            98,
            77,
            53,
            111,
            21,
            91,
            117,
            13,
            71,
            73,
            74,
            111,
            61,
            101,
            42,
            23,
            48,
            126,
            121,
            9
        };
    }

    private static byte[] m2217() {
        return new byte[]{-11, -46, 33, 80, 125, 107, 116, 81, 26, 21, 15, 16};
    }

    private static byte[] m2218() {
        return new byte[]{-11, -33, 37, 65, 120, 79, 114, 113};
    }

    private static byte[] m2219() {
        return new byte[]{-11, -46, 39, 71, 120, 79, 117, 124};
    }

    private static byte[] m2220() {
        return new byte[]{-11, -36, 36, 95, 122, 111, 116, 82, 23, 17, 8, 26};
    }

    private static int m2221(int par0, int par1) {
        return par1 ^ par0;
    }
}
