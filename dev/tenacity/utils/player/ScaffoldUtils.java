package dev.tenacity.utils.player;

import dev.tenacity.utils.Utils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBeacon;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockSand;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class ScaffoldUtils implements Utils {
    private static int f699;
    private transient int f700;
    private static String[] f701 = new String[18];

    public ScaffoldUtils() {
        super();
        int var4 = 1359023031 ^ 40412657;
        
        
        var4 = m502(var4, 502707623);
        var4 = 909547229 ^ 1394973862 ^ Integer.parseInt("730599834");
        this.f700 = 891805627 ^ f699;
        var4 = m502(var4, 975356146);
    }

    public static double getYLevel() {
        int var9 = 758860367 ^ 1404680646 ^ 1850181158;
        var9 = 1564855630 ^ var9;
        Minecraft var0 = mc;
        EntityPlayerSP var3 = var0.thePlayer;
        double var4 = var3.posY;
        double var1 = 1.0;
        return var4 - var1;
    }

    public static ScaffoldUtils.BlockCache getBlockInfo() {
        int var85;
        label497: {
            label550: {
                label551: {
                    label552: {
                        label493: {
                            label492: {
                                label522: {
                                    var85 = 975439617 ^ 1021926678 ^ 1850181158;
                                    var85 = 1134315881 ^ var85;
                                    Minecraft var1 = mc;
                                    EntityPlayerSP var66 = var1.thePlayer;
                                    double var67 = var66.posX;
                                    double var3 = getYLevel();
                                    Minecraft var5 = mc;
                                    EntityPlayerSP var76 = var5.thePlayer;
                                    double var77 = var76.posZ;
                                    BlockPos var0 = new BlockPos(var67, var3, var77);
                                    BlockPos var6 = var0;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == 1488235201) {
                                        var85 = 84616089 ^ var85;
                                        Minecraft var17 = mc;
                                        WorldClient var18 = var17.theWorld;
                                        BlockPos var55 = var6;
                                        IBlockState var19 = var18.getBlockState(var55);
                                        Block var20 = var19.getBlock();
                                        byte var21 = (byte)((var20 instanceof BlockAir) ? 1 : 0);
                                        if (var21 == (773699265 ^ var85)) {
                                            var85 = m502(var85, 45990159);
                                            return null;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 1894626825) {
                                            break label522;
                                        }

                                        var85 = 466077501 ^ var85;
                                        byte var22 = (byte)(903508476 ^ var85);
                                        int var7 = var22;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1361866783) {
                                            break label492;
                                        }

                                        var85 = 1120271220 ^ var85;

                                        label489:
                                        while (true) {
                                            int var23 = var7;
                                            byte var56 = (byte)(1998555788 ^ var85);
                                            if (var23 >= var56) {
                                                var85 = m502(var85, 1539308870);
                                                return null;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1191422909) {
                                                break label493;
                                            }

                                            var85 = 9067770 ^ var85;
                                            byte var25 = (byte)(2006308466 ^ var85);
                                            int var8 = var25;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1129401453) {
                                                break label552;
                                            }

                                            var85 = 1301676457 ^ var85;

                                            while (true) {
                                                int var26 = var8;
                                                byte var57 = (byte)(973330399 ^ var85);
                                                if (var26 >= var57) {
                                                    label382:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var85)) {
                                                            case 6768699:
                                                                var85 ^= 1090957230;
                                                                break label382;
                                                            case 112726652:
                                                            default:
                                                                break label551;
                                                            case 709286494:
                                                                break;
                                                            case 1879458660:
                                                                break label382;
                                                        }
                                                    }

                                                    var7 += 2063956084 ^ var85;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -668220501) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -668220501
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                != (632264936 ^ var85)
                                                        );

                                                        int var120 = 1368921611 ^ var85;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var85 = m502(var85, 829032100);

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var85) != 3690459) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var81) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var85)) {
                                                            case -44206087:
                                                                var85 = m502(var85, 1746114908);
                                                                break;
                                                            case 1400632970:
                                                                var85 = 500648306 ^ var85;
                                                                break;
                                                            default:
                                                                throw new IllegalAccessException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1111376614) {
                                                            break label522;
                                                        }

                                                        var85 = 547863851 ^ var85;
                                                        break;
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -803291431) {
                                                    break label550;
                                                }

                                                var85 = 1948438621 ^ var85;
                                                byte var27 = (byte)(1310787463 ^ var85);
                                                int var9 = var27;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 1896365106) {
                                                    break label492;
                                                }

                                                var85 ^= 828694598;

                                                while (true) {
                                                    int var28 = var9;
                                                    byte var58 = (byte)(-2135287747 ^ var85);
                                                    if (var28 <= var58) {
                                                        label392:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var85)) {
                                                                case 110562881:
                                                                    var85 ^= 188050480;
                                                                case 194003840:
                                                                    break label392;
                                                                case 953207487:
                                                                    break;
                                                                case 1627710497:
                                                                default:
                                                                    break label552;
                                                            }
                                                        }

                                                        var8 += 1953532913 ^ var85;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1551605885) {
                                                            break label497;
                                                        }

                                                        var85 = m502(var85, 619031191);

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var85) != 203464738) {
                                                                throw null;
                                                            }

                                                            throw new RuntimeException();
                                                        } catch (RuntimeException var82) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var85)) {
                                                                case -2069296326:
                                                                    var85 = m502(var85, 1694840848);
                                                                    break;
                                                                case 839615323:
                                                                    var85 = 1406232860 ^ var85;
                                                                    break;
                                                                default:
                                                                    throw new RuntimeException("Error in hash");
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1400845383
                                                                )
                                                             {
                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                            != -1400845383
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                        == (1000669136 ^ var85)) {
                                                                        int var111 = 1695293159 ^ var85;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                                == -44206087
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                                == (28902051 ^ var85)) {
                                                                            var111 = 148775569 ^ var85;
                                                                            throw new IllegalAccessException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            var85 = m502(var85, 261344940);
                                                            break;
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -97567229) {
                                                        break label489;
                                                    }

                                                    var85 = 1730575029 ^ var85;
                                                    BlockPos var29 = var6;
                                                    int var59 = var7;
                                                    int var69 = var9;
                                                    int var60 = var59 * var69;
                                                    byte var70 = (byte)(409181557 ^ var85);
                                                    int var2 = var8;
                                                    int var75 = var9;
                                                    int var72 = var2 * var75;
                                                    BlockPos var30 = var29.add(var60, var70, var72);
                                                    BlockPos var10 = var30;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1021514840) {
                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1021514840
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                == (948556113 ^ var85)) {
                                                                int var106 = 1233957477 ^ var85;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                        == 839615323
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                        == (1016728250 ^ var85)) {
                                                                    var106 = 19369161 ^ var85;
                                                                    throw new IllegalAccessException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    var85 = 228087991 ^ var85;
                                                    Minecraft var31 = mc;
                                                    WorldClient var32 = var31.theWorld;
                                                    BlockPos var61 = var10;
                                                    IBlockState var33 = var32.getBlockState(var61);
                                                    Block var34 = var33.getBlock();
                                                    byte var35 = (byte)((var34 instanceof BlockAir) ? 1 : 0);
                                                    if (var35 == (368821698 ^ var85)) {
                                                        label465:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var85)) {
                                                                case 177724124:
                                                                    var85 ^= 1519645367;
                                                                    break label465;
                                                                case 1591642302:
                                                                default:
                                                                    break label493;
                                                                case 1742241679:
                                                                    break label465;
                                                                case 1814982347:
                                                            }
                                                        }
                                                    } else {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1344393712) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                        != -1344393712
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                    != (177234192 ^ var85)
                                                            );

                                                            int var102 = 259485737 ^ var85;
                                                            throw new IOException("double");
                                                        }

                                                        var85 = 253466033 ^ var85;
                                                        EnumFacing[] var36 = EnumFacing.values();
                                                        EnumFacing[] var11 = var36;
                                                        EnumFacing[] var37 = var11;
                                                        int var38 = var37.length;
                                                        int var12 = var38;
                                                        byte var39 = (byte)(450908275 ^ var85);
                                                        int var13 = var39;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -687701096) {
                                                            break label551;
                                                        }

                                                        var85 = 1148584447 ^ var85;

                                                        while (true) {
                                                            int var40 = var13;
                                                            int var62 = var12;
                                                            if (var40 >= var62) {
                                                                var85 = m502(var85, 301885177);
                                                                break;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -189625246) {
                                                                break label497;
                                                            }

                                                            var85 ^= 2124640378;
                                                            EnumFacing[] var41 = var11;
                                                            int var63 = var13;
                                                            EnumFacing var42 = var41[var63];
                                                            EnumFacing var14 = var42;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 27856817) {
                                                                break label492;
                                                            }

                                                            var85 = 1313930228 ^ var85;
                                                            BlockPos var43 = var10;
                                                            EnumFacing var64 = var14;
                                                            BlockPos var44 = var43.offset(var64);
                                                            BlockPos var15 = var44;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 1932447763) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                            != 1932447763
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                        != (919888338 ^ var85)
                                                                );

                                                                int var101 = 805620890 ^ var85;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            var85 = 508170580 ^ var85;
                                                            Minecraft var45 = mc;
                                                            WorldClient var46 = var45.theWorld;
                                                            BlockPos var65 = var15;
                                                            IBlockState var47 = var46.getBlockState(var65);
                                                            Block var48 = var47.getBlock();
                                                            Material var49 = var48.getMaterial();
                                                            Material var16 = var49;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -2122425677
                                                                )
                                                             {
                                                                break label550;
                                                            }

                                                            var85 = 1619841132 ^ var85;
                                                            Material var50 = var16;
                                                            byte var51 = (byte)((var50.isSolid()) ? 1 : 0);
                                                            if (var51 != (279124794 ^ var85)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                    != -2061968944) {
                                                                    break label492;
                                                                }

                                                                var85 = 1692404813 ^ var85;
                                                                Material var52 = var16;
                                                                byte var53 = (byte)((var52.isLiquid()) ? 1 : 0);
                                                                if (var53 == (1950553975 ^ var85)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                        == -1575437381) {
                                                                        var85 = 1641876011 ^ var85;
                                                                        BlockPos var71 = var15;
                                                                        EnumFacing var73 = var14;
                                                                        EnumFacing var74 = var73.getOpposite();
                                                                        return new ScaffoldUtils.BlockCache(var71, var74);
                                                                    }
                                                                    break label522;
                                                                }

                                                                var85 = 1222623253 ^ var85;
                                                            } else {
                                                                label455:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var85)) {
                                                                        case 3937379:
                                                                            var85 ^= 742378584;
                                                                        case 576146678:
                                                                            break label455;
                                                                        case 618691754:
                                                                        default:
                                                                            break label492;
                                                                        case 1976599477:
                                                                    }
                                                                }
                                                            }

                                                            var13 += 1016911715 ^ var85;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -454640879) {
                                                                break label489;
                                                            }

                                                            var85 = m502(var85, 881538342);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var85)
                                                                    != 127298568) {
                                                                    throw null;
                                                                }

                                                                throw new IllegalAccessException();
                                                            } catch (IllegalAccessException var84) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var85)) {
                                                                    case -1015794967:
                                                                        var85 = 1518978779 ^ var85;
                                                                        break;
                                                                    case 1086263840:
                                                                        var85 = 1794155202 ^ var85;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                    != 389678131) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                                != 389678131
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                            != (894684058 ^ var85)
                                                                    );

                                                                    int var10000 = 1874585620 ^ var85;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var85 = 1014042890 ^ var85;
                                                            }
                                                        }
                                                    }

                                                    var9 += -1332230005 ^ var85;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 2067905450) {
                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != 2067905450
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                == (858039451 ^ var85)) {
                                                                int var104 = 1919245223 ^ var85;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                        == -2069296326
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                        == (997840189 ^ var85)) {
                                                                    var104 = 1616666211 ^ var85;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    var85 = 257044652 ^ var85;

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var85) != 208678670) {
                                                            throw null;
                                                        }

                                                        throw new RuntimeException();
                                                    } catch (RuntimeException var83) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var85)) {
                                                            case 30424778:
                                                                var85 = 921754136 ^ var85;
                                                                break;
                                                            case 1087416162:
                                                                var85 = m502(var85, 1053870381);
                                                                break;
                                                            default:
                                                                throw new IOException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1235816949) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                        != -1235816949
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                                    != (1281380360 ^ var85)
                                                            );

                                                            int var103 = 1714561497 ^ var85;
                                                            throw new IOException("double");
                                                        }

                                                        var85 = m502(var85, 160381441);
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -454640879) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (402564442 ^ var85)) {
                                            int var108 = 1672008117 ^ var85;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == -97567229
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (770864499 ^ var85)) {
                                                var108 = 2092480693 ^ var85;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == 1488235201
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1585901135 ^ var85)
                                                    )
                                                 {
                                                    var108 = 1208638458 ^ var85;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1575437381) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (229807490 ^ var85)) {
                                        int var129 = 1727458872 ^ var85;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == -1111376614
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1219668048 ^ var85)) {
                                            var129 = 957992884 ^ var85;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == 1894626825
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (475146035 ^ var85)) {
                                                var129 = 1273498350 ^ var85;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -2061968944) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (753773211 ^ var85)) {
                                    int var123 = 296637865 ^ var85;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == -1393497376
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1291217046 ^ var85)) {
                                        var123 = 1033749549 ^ var85;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == 27856817
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (221747697 ^ var85)) {
                                            var123 = 1285506952 ^ var85;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == 1896365106
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (351354557 ^ var85)) {
                                                var123 = 1644421016 ^ var85;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == -1361866783
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (343165453 ^ var85)) {
                                                    var123 = 1748667455 ^ var85;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == 1086263840
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85)
                                                            == (524661737 ^ var85)) {
                                                        var123 = 1259607257 ^ var85;
                                                        throw new IllegalAccessException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1191422909) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != (1538235701 ^ var85));

                        int var122 = 831388094 ^ var85;
                        throw new IllegalAccessException("double");
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1129401453) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != (1056514057 ^ var85));

                    int var121 = 168214813 ^ var85;
                    throw new RuntimeException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -687701096) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != (1742325666 ^ var85));

                int var119 = 1573337715 ^ var85;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -2122425677) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1309860949 ^ var85)) {
                    int var116 = 167240186 ^ var85;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == 1694744177
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1553441333 ^ var85)) {
                        var116 = 1936648367 ^ var85;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == -803291431
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1337089047 ^ var85)) {
                            var116 = 535816108 ^ var85;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) != -1551605885) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (722070231 ^ var85)) {
                int var113 = 105215157 ^ var85;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == -189625246
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1354750854 ^ var85)) {
                    var113 = 904778658 ^ var85;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == 1400632970
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var85) == (1184048554 ^ var85)) {
                        var113 = 2053918561 ^ var85;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    public static int getBlockSlot() {
        int var20;
        label123: {
            var20 = 1337934003 ^ 2063503216 ^ 1850181158;
            var20 = 748179220 ^ var20;
            byte var0 = (byte)(2006845169 ^ var20);
            int var2 = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1125107829) {
                var20 = 1208059585 ^ var20;

                while (true) {
                    int var4 = var2;
                    byte var1 = (byte)(1067417657 ^ var20);
                    if (var4 >= var1) {
                        var20 = 1297821821 ^ var20;
                        return (byte)(-1925492814 ^ var20);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -50593407) {
                        break label123;
                    }

                    var20 ^= 1994065122;
                    Minecraft var5 = mc;
                    EntityPlayerSP var6 = var5.thePlayer;
                    InventoryPlayer var7 = var6.inventory;
                    ItemStack[] var8 = var7.mainInventory;
                    int var14 = var2;
                    ItemStack var9 = var8[var14];
                    ItemStack var3 = var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1243883154) {
                        break label123;
                    }

                    var20 = 496445102 ^ var20;
                    ItemStack var10 = var3;
                    byte var11 = (byte)((isValidItemStack(var10)) ? 1 : 0);
                    if (var11 != (1423155836 ^ var20)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1499655198) {
                            var20 = 1394273949 ^ var20;
                            return var2;
                        }
                        break;
                    }

                    var20 = 1756286905 ^ var20;
                    var2 += 1014853060 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -471110103) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -471110103) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1390074167 ^ var20)) {
                                int var10000 = 1586942250 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1045063432
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (890727205 ^ var20)) {
                                    var10000 = 655324530 ^ var20;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    var20 = m502(var20, 2056189642);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 158841502) {
                            throw null;
                        }

                        throw new RuntimeException();
                    } catch (RuntimeException var18) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                            case 933025914:
                                var20 = 887215145 ^ var20;
                                break;
                            case 1809361688:
                                var20 = m502(var20, 2137610821);
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1869448909) {
                            break label123;
                        }

                        var20 = m502(var20, 1301139222);
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1125107829) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1620215792 ^ var20)) {
                    int var26 = 32735695 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1499655198
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (613318651 ^ var20)) {
                        var26 = 972367451 ^ var20;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1869448909) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2026930711 ^ var20)) {
                int var28 = 748638449 ^ var20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1243883154
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (458220685 ^ var20)) {
                    var28 = 215204314 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 933025914
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1713887117 ^ var20)) {
                        var28 = 716473453 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -50593407
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (976968910 ^ var20)) {
                            var28 = 2070585544 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1775926677
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (738576739 ^ var20)) {
                                var28 = 855150331 ^ var20;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }
    }

    public static int getBlockCount() {
        int var24;
        label149: {
            label167: {
                int var22 = 1457047843 ^ 2131366427 ^ 1850181158;
                var24 = 515254628 ^ var22;
                byte var0 = (byte)(1495495802 ^ var24);
                int var2 = var0;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -920935470) {
                    var24 ^= 1145892248;
                    byte var5 = (byte)(493853154 ^ var24);
                    int var3 = var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -344142064) {
                        break label167;
                    }

                    var24 ^= 1899061948;

                    label146:
                    while (true) {
                        int var6 = var3;
                        byte var1 = (byte)(1818164055 ^ var24);
                        if (var6 >= var1) {
                            var24 = m502(var24, 446179283);
                            return var2;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1660410611) {
                            break label167;
                        }

                        var24 ^= 1782048898;
                        Minecraft var7 = mc;
                        EntityPlayerSP var8 = var7.thePlayer;
                        InventoryPlayer var9 = var8.inventory;
                        ItemStack[] var10 = var9.mainInventory;
                        int var17 = var3;
                        ItemStack var11 = var10[var17];
                        ItemStack var4 = var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 860397280) {
                            break label167;
                        }

                        var24 ^= 1101015225;
                        ItemStack var12 = var4;
                        byte var13 = (byte)((isValidItemStack(var12)) ? 1 : 0);
                        if (var13 != (1204370277 ^ var24)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1045027626) {
                                break label167;
                            }

                            var24 ^= 1320516543;
                            int var14 = var2;
                            ItemStack var18 = var4;
                            int var19 = var18.stackSize;
                            int var15 = var14 + var19;
                            var2 = var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1273104080) {
                                break label149;
                            }

                            var24 ^= 308107944;
                        } else {
                            label138:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                                    case 185967834:
                                        var24 ^= 1558716695;
                                        break label138;
                                    case 351957919:
                                    default:
                                        break label146;
                                    case 990004030:
                                        break label138;
                                    case 1672662795:
                                }
                            }
                        }

                        var3 += 455154291 ^ var24;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -653732976) {
                            break label149;
                        }

                        label112:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                                case 76560413:
                                    var24 ^= 1116814565;
                                case 169497463:
                                    break label112;
                                case 1465716823:
                                    break;
                                case 2017440066:
                                default:
                                    break label149;
                            }
                        }

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var24) != 231019380) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var23) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var24)) {
                                case -1610360294:
                                    var24 = 469873942 ^ var24;
                                    break;
                                case -847170374:
                                    var24 = 296872130 ^ var24;
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1074688682) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1074688682) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1865338888 ^ var24));

                                int var27 = 542143464 ^ var24;
                                throw new IOException("double");
                            }

                            var24 = m502(var24, 610219275);
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -920935470) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1053047197 ^ var24));

                int var10000 = 1808304709 ^ var24;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -344142064) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (275181109 ^ var24)) {
                    int var30 = 2004998710 ^ var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1045027626
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1382863444 ^ var24)) {
                        var30 = 383032286 ^ var24;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1660410611
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (692504321 ^ var24)) {
                            var30 = 164136679 ^ var24;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 860397280
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1255715608 ^ var24)) {
                                var30 = 1834886447 ^ var24;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -653732976) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (580317194 ^ var24)) {
                int var28 = 1494566125 ^ var24;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1273104080
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (506771413 ^ var24)) {
                    var28 = 1165803382 ^ var24;
                    throw new IOException("double");
                }
            }
        }
    }

    public static boolean isValidItemStack(ItemStack par0) {
        int var16;
        label75: {
            var16 = 403991032 ^ 1042402596 ^ 1850181158;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1133582290) {
                var16 = 710636928 ^ var16;
                ItemStack var1 = par0;
                if (var1 == null) {
                    var16 = m502(var16, 744692334);
                    return (((byte)(1313492244 ^ var16)) != 0);
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 290110419) {
                    break label75;
                }

                var16 = 2089486137 ^ var16;
                ItemStack var2 = par0;
                Item var3 = var2.getItem();
                byte var4 = (byte)((var3 instanceof ItemBlock) ? 1 : 0);
                if (var4 == (513953859 ^ var16)) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                            case 190473507:
                                var16 ^= 1357389143;
                                return (((byte)(1313492244 ^ var16)) != 0);
                            case 631138972:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1918003362) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (1358359702 ^ var16));

                                int var19 = 1210077447 ^ var16;
                                throw new IOException("double");
                            case 1128264367:
                                return (((byte)(1313492244 ^ var16)) != 0);
                            case 1294516677:
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -183336424) {
                    var16 = 1066113780 ^ var16;
                    ItemStack var5 = par0;
                    int var6 = var5.stackSize;
                    if (var6 > (556386999 ^ var16)) {
                        var16 = m502(var16, 1292744687);
                        ItemStack var7 = par0;
                        Item var8 = var7.getItem();
                        ItemBlock var9 = (ItemBlock)var8;
                        Block var10 = var9.getBlock();
                        return isBlockValid(var10);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 156128697) {
                        var16 = 1868793763 ^ var16;
                        return (((byte)(1313492244 ^ var16)) != 0);
                    }
                    break label75;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -183336424) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1455599399 ^ var16)) {
                    int var10000 = 543524294 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1133582290
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1698579527 ^ var16)) {
                        var10000 = 1545217815 ^ var16;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 290110419) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (162203078 ^ var16)) {
                int var20 = 1213561891 ^ var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 156128697
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (647035495 ^ var16)) {
                    var20 = 868823790 ^ var16;
                    throw new IOException();
                }
            }
        }
    }

    public static boolean isBlockValid(Block par0) {
        int var40 = 584619115 ^ 1536238832 ^ 1850181158;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1200507416) {
            label398: {
                label359: {
                    label358: {
                        label357: {
                            label356: {
                                label355: {
                                    label354: {
                                        label353: {
                                            var40 = 807803491 ^ var40;
                                            Block var1 = par0;
                                            byte var3 = (byte)((var1.isFullBlock()) ? 1 : 0);
                                            if (var3 == (656944350 ^ var40)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 960587505) {
                                                    break label357;
                                                }

                                                var40 = 314285266 ^ var40;
                                                Block var4 = par0;
                                                Block var2 = Blocks.glass;
                                                if (var4 != var2) {
                                                    var40 = m502(var40, 1966540151);
                                                    break label353;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1398964127) {
                                                    break label358;
                                                }

                                                var40 = 1314821199 ^ var40;
                                            } else {
                                                var40 = m502(var40, 1558513821);
                                            }

                                            Block var5 = par0;
                                            BlockSand var22 = Blocks.sand;
                                            if (var5 != var22) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -563535333) {
                                                    break label355;
                                                }

                                                var40 ^= 1896074045;
                                                Block var6 = par0;
                                                Block var23 = Blocks.gravel;
                                                if (var6 != var23) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1450671088) {
                                                        break label356;
                                                    }

                                                    var40 = 109946897 ^ var40;
                                                    Block var7 = par0;
                                                    Block var24 = Blocks.dispenser;
                                                    if (var7 != var24) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1645886328) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var40)
                                                                        != 1645886328
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var40)
                                                                    != (1679704864 ^ var40)
                                                            );

                                                            int var64 = 1468778708 ^ var40;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var40 = 1384844278 ^ var40;
                                                        Block var8 = par0;
                                                        Block var25 = Blocks.command_block;
                                                        if (var8 != var25) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -163420982) {
                                                                break label354;
                                                            }

                                                            var40 ^= 2039739259;
                                                            Block var9 = par0;
                                                            Block var26 = Blocks.noteblock;
                                                            if (var9 != var26) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40)
                                                                    != 987627281) {
                                                                    break label354;
                                                                }

                                                                var40 = 1504237742 ^ var40;
                                                                Block var10 = par0;
                                                                Block var27 = Blocks.furnace;
                                                                if (var10 != var27) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40)
                                                                        != -140821917) {
                                                                        break label357;
                                                                    }

                                                                    var40 = 1415061934 ^ var40;
                                                                    Block var11 = par0;
                                                                    Block var28 = Blocks.crafting_table;
                                                                    if (var11 != var28) {
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40)
                                                                            != 1431975697) {
                                                                            break label354;
                                                                        }

                                                                        var40 = 1961206306 ^ var40;
                                                                        Block var12 = par0;
                                                                        Block var29 = Blocks.tnt;
                                                                        if (var12 != var29) {
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40)
                                                                                != -227072510) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var40
                                                                                            )
                                                                                            != -227072510
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var40
                                                                                        )
                                                                                        != (1824549085 ^ var40)
                                                                                );

                                                                                int var59 = 2129364019 ^ var40;
                                                                                throw new RuntimeException("double");
                                                                            }

                                                                            var40 = 2004475590 ^ var40;
                                                                            Block var13 = par0;
                                                                            Block var30 = Blocks.dropper;
                                                                            if (var13 != var30) {
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var40
                                                                                    )
                                                                                    != 1236914225) {
                                                                                    break label357;
                                                                                }

                                                                                var40 = 859967712 ^ var40;
                                                                                Block var14 = par0;
                                                                                BlockBeacon var31 = Blocks.beacon;
                                                                                if (var14 != var31) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var40
                                                                                        )
                                                                                        != -743876816) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var40
                                                                                                    )
                                                                                                    != -743876816
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var40
                                                                                                )
                                                                                                != (738322094 ^ var40)
                                                                                        );

                                                                                        int var58 = 458581268 ^ var40;
                                                                                        throw new IOException("double");
                                                                                    }

                                                                                    var40 ^= 1348575146;
                                                                                    Block var15 = par0;
                                                                                    Block var32 = Blocks.obsidian;
                                                                                    if (var15 != var32) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var40
                                                                                            )
                                                                                            != 1353034338) {
                                                                                            break label356;
                                                                                        }

                                                                                        var40 ^= 73963287;
                                                                                        Block var16 = par0;
                                                                                        Block var33 = Blocks.ladder;
                                                                                        if (var16 != var33) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var40
                                                                                                )
                                                                                                != 1944130266) {
                                                                                                break label355;
                                                                                            }

                                                                                            var40 = 1952391110 ^ var40;
                                                                                            Block var17 = par0;
                                                                                            Block var34 = Blocks.slime_block;
                                                                                            if (var17 != var34) {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var40
                                                                                                    )
                                                                                                    != -786830103) {
                                                                                                    break label358;
                                                                                                }

                                                                                                var40 = 1148029808
                                                                                                    ^ var40;
                                                                                                Block var18 = par0;
                                                                                                BlockChest var35 = Blocks.chest;
                                                                                                if (var18 != var35) {
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var40
                                                                                                        )
                                                                                                        != -227166357) {
                                                                                                        do {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var40
                                                                                                                    )
                                                                                                                    != -227166357
                                                                                                            ) {
                                                                                                            }
                                                                                                        } while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var40
                                                                                                                )
                                                                                                                != (
                                                                                                                    2104210029
                                                                                                                        ^ var40
                                                                                                                )
                                                                                                        );

                                                                                                        int var53 = 808890951
                                                                                                            ^ var40;
                                                                                                        throw new RuntimeException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }

                                                                                                    var40 ^= 1109982203;
                                                                                                    Block var19 = par0;
                                                                                                    Block var36 = Blocks.trapped_chest;
                                                                                                    if (var19 != var36) {
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var40
                                                                                                            )
                                                                                                            != -483235663
                                                                                                            )
                                                                                                         {
                                                                                                            break label359;
                                                                                                        }

                                                                                                        var40 = 1163177561
                                                                                                            ^ var40;
                                                                                                        Block var20 = par0;
                                                                                                        Block var37 = Blocks.ender_chest;
                                                                                                        if (var20
                                                                                                            != var37) {
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var40
                                                                                                                )
                                                                                                                != -912844165
                                                                                                                )
                                                                                                             {
                                                                                                                break label398;
                                                                                                            }

                                                                                                            var40 = 1970783370
                                                                                                                ^ var40;
                                                                                                            byte var21 = (byte)(
                                                                                                                205858756
                                                                                                                    ^ var40
                                                                                                            );
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var40
                                                                                                                )
                                                                                                                == 1646870056
                                                                                                                )
                                                                                                             {
                                                                                                                var40 = m502(
                                                                                                                    var40,
                                                                                                                    631709448
                                                                                                                );

                                                                                                                try {
                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var40
                                                                                                                        )
                                                                                                                        != 19294191
                                                                                                                        )
                                                                                                                     {
                                                                                                                        throw null;
                                                                                                                    }

                                                                                                                    throw new IOException();
                                                                                                                } catch (IOException var41) {
                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                        var40
                                                                                                                    )) {
                                                                                                                        case 1326564969:
                                                                                                                            var40 = 1101742014
                                                                                                                                ^ var40;
                                                                                                                            break;
                                                                                                                        case 1825004112:
                                                                                                                            var40 = m502(
                                                                                                                                var40,
                                                                                                                                1708256313
                                                                                                                            );
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            throw new IOException(
                                                                                                                                "Error in hash"
                                                                                                                            );
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var40
                                                                                                                        )
                                                                                                                        != 1112030107
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var40
                                                                                                                                    )
                                                                                                                                    != 1112030107
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var40
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    1570326122
                                                                                                                                        ^ var40
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var51 = 1430507862
                                                                                                                            ^ var40;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }
                                                                                                                }

                                                                                                                while (true) {
                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                        var40
                                                                                                                    )) {
                                                                                                                        case 168629799:
                                                                                                                            var40 = 153777674
                                                                                                                                ^ var40;
                                                                                                                            return (var21 != 0);
                                                                                                                        case 341013378:
                                                                                                                            return (var21 != 0);
                                                                                                                        case 365143588:
                                                                                                                            break;
                                                                                                                        case 1503175650:
                                                                                                                        default:
                                                                                                                            break label398;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            break label356;
                                                                                                        }

                                                                                                        var40 = m502(
                                                                                                            var40,
                                                                                                            966153780
                                                                                                        );
                                                                                                    } else {
                                                                                                        var40 = m502(
                                                                                                            var40,
                                                                                                            2093152365
                                                                                                        );
                                                                                                    }
                                                                                                } else {
                                                                                                    label314:
                                                                                                    while (true) {
                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                            var40
                                                                                                        )) {
                                                                                                            case 79232037:
                                                                                                                var40 ^= 1055523734;
                                                                                                                break label314;
                                                                                                            case 1089464893:
                                                                                                            default:
                                                                                                                break label359;
                                                                                                            case 1569258102:
                                                                                                                break label314;
                                                                                                            case 1591836895:
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                var40 = 2055702758
                                                                                                    ^ var40;
                                                                                            }
                                                                                        } else {
                                                                                            var40 = m502(
                                                                                                var40, 249075488
                                                                                            );
                                                                                        }
                                                                                    } else {
                                                                                        label270:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var40
                                                                                            )) {
                                                                                                case 260592983:
                                                                                                    var40 ^= 179306551;
                                                                                                    break label270;
                                                                                                case 669840130:
                                                                                                default:
                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var40
                                                                                                                )
                                                                                                                != 1825004112
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var40
                                                                                                            )
                                                                                                            != (
                                                                                                                1344474931
                                                                                                                    ^ var40
                                                                                                            )
                                                                                                    );

                                                                                                    int var57 = 493288046
                                                                                                        ^ var40;
                                                                                                    throw new RuntimeException(
                                                                                                        "double"
                                                                                                    );
                                                                                                case 1535656350:
                                                                                                    break;
                                                                                                case 2065425900:
                                                                                                    break label270;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    label328:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var40
                                                                                        )) {
                                                                                            case 54729064:
                                                                                                var40 ^= 1523687325;
                                                                                                break label328;
                                                                                            case 549566707:
                                                                                            default:
                                                                                                break label355;
                                                                                            case 1212469658:
                                                                                                break label328;
                                                                                            case 1476674558:
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                var40 = 1771278205 ^ var40;
                                                                            }
                                                                        } else {
                                                                            var40 = 518672827 ^ var40;
                                                                        }
                                                                    } else {
                                                                        var40 = m502(var40, 1779430297);
                                                                    }
                                                                } else {
                                                                    var40 = 1045942839 ^ var40;
                                                                }
                                                            } else {
                                                                var40 ^= 1744767641;
                                                            }
                                                        } else {
                                                            var40 ^= 510458338;
                                                        }
                                                    } else {
                                                        var40 = 1290269204 ^ var40;
                                                    }
                                                } else {
                                                    var40 = m502(var40, 1248483845);
                                                }
                                            } else {
                                                var40 = m502(var40, 996774200);
                                            }
                                        }

                                        byte var75 = (byte)(1084536187 ^ var40);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 86354906) {
                                            var40 = 566739970 ^ var40;
                                            return (var75 != 0);
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 987627281) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1068835817 ^ var40)) {
                                            int var71 = 1008591013 ^ var40;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1431975697
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (472371421 ^ var40)) {
                                                var71 = 1323421985 ^ var40;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 86354906
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1535517429 ^ var40)
                                                    )
                                                 {
                                                    var71 = 432908513 ^ var40;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -163420982
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40)
                                                            == (1695584804 ^ var40)) {
                                                        var71 = 1543642358 ^ var40;
                                                        throw new RuntimeException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1944130266) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (463431859 ^ var40)) {
                                        int var69 = 742866080 ^ var40;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -563535333
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (932348890 ^ var40)) {
                                            var69 = 1017256594 ^ var40;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 186354635) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (3407713 ^ var40)) {
                                    int var65 = 1398093597 ^ var40;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1353034338
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (164310735 ^ var40)) {
                                        var65 = 1334177708 ^ var40;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1646870056
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1271808915 ^ var40)) {
                                            var65 = 1733309862 ^ var40;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1450671088
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1807252753 ^ var40)) {
                                                var65 = 1787597085 ^ var40;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 960587505) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (2124128643 ^ var40)) {
                                int var60 = 853575131 ^ var40;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -140821917
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (946862664 ^ var40)) {
                                    var60 = 1898917164 ^ var40;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1326564969
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1238728886 ^ var40)) {
                                        var60 = 246249770 ^ var40;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1236914225
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1016291507 ^ var40)) {
                                            var60 = 2054942076 ^ var40;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -786830103) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1502439799 ^ var40)) {
                            int var55 = 1339220349 ^ var40;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1398964127
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1954360459 ^ var40)) {
                                var55 = 1455490185 ^ var40;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -483235663) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (1220668647 ^ var40));

                int var54 = 987056162 ^ var40;
                throw new RuntimeException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -912844165) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (629907793 ^ var40));

            int var52 = 447827498 ^ var40;
            throw new IOException("double");
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1200507416) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (1234609126 ^ var40));

            int var10000 = 1151260928 ^ var40;
            throw new IllegalAccessException("double");
        }
    }

    public static Vec3 getHypixelVec3(ScaffoldUtils.BlockCache par0) {
        double var11;
        double var13;
        double var15;
        label297: {
            int var93;
            label300: {
                label264: {
                    label279: {
                        var93 = 1334367505 ^ 1640192024 ^ 1850181158;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 6314362) {
                            var93 ^= 293554971;
                            ScaffoldUtils.BlockCache var1 = par0;
                            BlockPos var17 = ScaffoldUtils.BlockCache.access$000(var1);
                            BlockPos var9 = var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1952841310) {
                                var93 ^= 1705220849;
                                ScaffoldUtils.BlockCache var18 = par0;
                                EnumFacing var19 = ScaffoldUtils.BlockCache.access$100(var18);
                                EnumFacing var10 = var19;
                                label234:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1501112791) {
                                    var93 = 334707747 ^ var93;
                                    BlockPos var20 = var9;
                                    int var21 = var20.getX();
                                    double var22 = var21;
                                    double var3 = 0.5;
                                    double var24 = var22 + var3;
                                    var11 = var24;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 958347057) {
                                        break label279;
                                    }

                                    var93 = 826578411 ^ var93;
                                    BlockPos var26 = var9;
                                    int var27 = var26.getY();
                                    double var28 = var27;
                                    double var70 = 0.5;
                                    double var30 = var28 + var70;
                                    var13 = var30;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1287939992) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1287939992) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (39205074 ^ var93));

                                        int var114 = 1835864220 ^ var93;
                                        throw new IOException("double");
                                    }

                                    var93 = 206608681 ^ var93;
                                    BlockPos var32 = var9;
                                    int var33 = var32.getZ();
                                    double var34 = var33;
                                    double var72 = 0.5;
                                    double var36 = var34 + var72;
                                    var15 = var36;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -775991008) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -775991008) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (2086230006 ^ var93));

                                        int var113 = 1688754480 ^ var93;
                                        throw new IllegalAccessException("double");
                                    }

                                    label270: {
                                        var93 = 260012260 ^ var93;
                                        EnumFacing var38 = var10;
                                        EnumFacing var2 = EnumFacing.UP;
                                        if (var38 != var2) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1438345728) {
                                                break label279;
                                            }

                                            var93 = 2010694133 ^ var93;
                                            EnumFacing var39 = var10;
                                            EnumFacing var65 = EnumFacing.DOWN;
                                            if (var39 != var65) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 344103339) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 344103339) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (424788392 ^ var93)
                                                    );

                                                    int var99 = 284912976 ^ var93;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var93 = 2097379336 ^ var93;
                                                double var61 = var13;
                                                double var84 = 0.5;
                                                double var63 = var61 + var84;
                                                var13 = var63;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -57058840) {
                                                    break label264;
                                                }

                                                var93 = m502(var93, 1258672985);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var93) != 65328599) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var88) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var93)) {
                                                        case -1531460830:
                                                            var93 = 944454380 ^ var93;
                                                            break;
                                                        case -760469423:
                                                            var93 = m502(var93, 1451771778);
                                                            break;
                                                        default:
                                                            throw new IOException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1726878787) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1726878787
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var93)
                                                                != (1979474430 ^ var93)
                                                        );

                                                        int var10000 = 351642352 ^ var93;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }

                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var93)) {
                                                        case 49136698:
                                                            var93 ^= 1374176980;
                                                            break label270;
                                                        case 1553342997:
                                                        default:
                                                            break label300;
                                                        case 1746793664:
                                                            break;
                                                        case 1918189220:
                                                            break label270;
                                                    }
                                                }
                                            }

                                            var93 = m502(var93, 153945227);
                                        } else {
                                            var93 = 2130036094 ^ var93;
                                        }

                                        double var40 = var11;
                                        double var74 = 0.3;
                                        double var42 = var40 + var74;
                                        var11 = var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1575665139) {
                                            break label264;
                                        }

                                        var93 = 1768758770 ^ var93;
                                        double var44 = var15;
                                        double var76 = 0.3;
                                        double var46 = var44 + var76;
                                        var15 = var46;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 377639520) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 377639520) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (572297185 ^ var93));

                                            int var108 = 1357054100 ^ var93;
                                            throw new RuntimeException("double");
                                        }

                                        var93 = 1072025104 ^ var93;
                                    }

                                    label273: {
                                        EnumFacing var48 = var10;
                                        EnumFacing var66 = EnumFacing.WEST;
                                        if (var48 != var66) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -374594847) {
                                                break label264;
                                            }

                                            var93 = 203549164 ^ var93;
                                            EnumFacing var49 = var10;
                                            EnumFacing var67 = EnumFacing.EAST;
                                            if (var49 != var67) {
                                                var93 = m502(var93, 1444939605);
                                                break label273;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -2002555519) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -2002555519) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (1204979992 ^ var93)
                                                );

                                                int var100 = 1684954650 ^ var93;
                                                throw new IllegalAccessException("double");
                                            }

                                            var93 = 487693046 ^ var93;
                                        } else {
                                            var93 = m502(var93, 288387866);
                                        }

                                        double var50 = var15;
                                        double var78 = 0.15;
                                        double var52 = var50 + var78;
                                        var15 = var52;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 1613740593) {
                                            break label234;
                                        }

                                        var93 = 1261542819 ^ var93;
                                    }

                                    EnumFacing var54 = var10;
                                    EnumFacing var68 = EnumFacing.SOUTH;
                                    if (var54 != var68) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 967005995) {
                                            break label300;
                                        }

                                        var93 ^= 345576320;
                                        EnumFacing var55 = var10;
                                        EnumFacing var69 = EnumFacing.NORTH;
                                        if (var55 != var69) {
                                            var93 = m502(var93, 971572277);
                                            break label297;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1653880021) {
                                            break label264;
                                        }

                                        var93 = 1201015792 ^ var93;
                                    } else {
                                        var93 = 1393498224 ^ var93;
                                    }

                                    double var56 = var11;
                                    double var80 = 0.15;
                                    double var58 = var56 + var80;
                                    var11 = var58;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1579445079) {
                                        var93 = 2122256325 ^ var93;
                                        break label297;
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -1501112791) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1483499006 ^ var93)) {
                                int var102 = 1791944609 ^ var93;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1952841310
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (2130441740 ^ var93)) {
                                    var102 = 1413218028 ^ var93;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 6314362
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1207633031 ^ var93)) {
                                        var102 = 1310221310 ^ var93;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1579445079
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1905997047 ^ var93)) {
                                            var102 = 1672110509 ^ var93;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 1613740593
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1991165886 ^ var93)) {
                                                var102 = 894446002 ^ var93;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1531460830
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1610016516 ^ var93)
                                                    )
                                                 {
                                                    var102 = 143725401 ^ var93;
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
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -760469423) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1211316508 ^ var93)) {
                            int var115 = 1962796847 ^ var93;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 958347057
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (715028549 ^ var93)) {
                                var115 = 1930418051 ^ var93;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1438345728
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1130476208 ^ var93)) {
                                    var115 = 1226505842 ^ var93;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != -374594847) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1884714419 ^ var93)) {
                        int var109 = 1325690722 ^ var93;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == 1575665139
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (40582156 ^ var93)) {
                            var109 = 646311653 ^ var93;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -1653880021
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1421716558 ^ var93)) {
                                var109 = 156818544 ^ var93;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == -57058840
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) == (1021546176 ^ var93)) {
                                    var109 = 1394427097 ^ var93;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != 967005995) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var93) != (1323227754 ^ var93));

            int var101 = 1710489750 ^ var93;
            throw new IllegalAccessException("double");
        }

        double var82 = var11;
        double var5 = var13;
        double var7 = var15;
        return new Vec3(var82, var5, var7);
    }

    static {
        f701[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f701[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-6097380002888449404L).nextInt();
        f699 = 1143765765 ^ var3;
    }

    public static String rfnvpaihrj(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m501() {
        return new byte[]{
            74,
            113,
            106,
            54,
            115,
            57,
            94,
            16,
            120,
            76,
            77,
            34,
            84,
            10,
            106,
            111,
            3,
            126,
            126,
            59,
            127,
            86,
            52,
            53,
            107,
            53,
            39,
            33,
            118,
            1,
            65,
            26,
            16,
            80,
            100,
            36
        };
    }

    private static int m502(int par0, int par1) {
        return par0 ^ par1;
    }

    public static class BlockCache {
        private BlockPos f1785;
        private EnumFacing f1786;
        private static int f1787;
        private transient int f1788;
        private static byte[] f1789 = m1576();
        private static String[] f1790 = new String[17];

        public BlockCache(BlockPos par0, EnumFacing par1) {
        super();
            int var10 = 1901802219 ^ 916960752;
            
            

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                    case 192479800:
                        var10 = 2054445416 ^ var10;
                    case 1598672628:
                        var10 = 1665474843 ^ 1627811365 ^ Integer.parseInt("1070305613");
                        this.f1788 = 1894062653 ^ f1787;
                        var10 = 209112904 ^ var10;
                        var10 = 1619076145 ^ var10;
                        ScaffoldUtils.BlockCache var5 = this;
                        BlockPos var4 = par0;
                        var5.f1785 = var4;
                        var10 = 1479922762 ^ var10;
                        ScaffoldUtils.BlockCache var6 = this;
                        EnumFacing var7 = par1;
                        var6.f1786 = var7;
                        var10 = 628742341 ^ var10;
                        return;
                    case 1082523447:
                        break;
                    case 1878528742:
                    default:
                        throw new IllegalAccessException();
                }
            }
        }

        public BlockPos getPosition() {
            int var5 = 161502508 ^ 283748885 ^ 2049899301;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 456663267) {
                var5 = 1954610384 ^ var5;
                ScaffoldUtils.BlockCache var1 = this;
                return var1.f1785;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 456663267) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (434776607 ^ var5)) {
                    int var10000 = 978563736 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1086339488
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (568745274 ^ var5)) {
                        var10000 = 283418016 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        public EnumFacing getFacing() {
            int var5 = 837477486 ^ 2090139869 ^ 2049899301;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1165427535) {
                var5 = 1296780779 ^ var5;
                ScaffoldUtils.BlockCache var1 = this;
                return var1.f1786;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -791505941) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (414820063 ^ var5)) {
                    int var10000 = 580531689 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1165427535
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2064238763 ^ var5)) {
                        var10000 = 157890210 ^ var5;
                        throw new IOException();
                    }
                }
            }
        }

        static {
            f1790[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
            f1790[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
            f1790[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
            f1790[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
            f1790[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
            f1790[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
            f1790[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
            f1790[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
            f1790[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
            f1790[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
            f1790[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
            f1790[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
            f1790[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
            f1790[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
            f1790[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
            f1790[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
            f1790[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
            int var3 = new Random(-279620364720630494L).nextInt();
            f1787 = 1618841622 ^ var3;
        }

        public static String xmkgvguxcb(byte[] par0, int par1) {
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
                byte[] var27 = f1789;
                int var31 = var7;
                byte[] var34 = f1789;
                int var35 = var34.length;
                int var32 = var31 % var35;
                byte var28 = var27[var32];
                int var22 = var21 ^ var28;
                byte var23 = (byte)var22;
                var13[var17] = var23;
                var7++;
            }
        }

        private static byte[] m1576() {
            return new byte[]{
                57,
                30,
                102,
                23,
                51,
                122,
                86,
                37,
                34,
                28,
                105,
                36,
                50,
                9,
                107,
                45,
                30,
                123,
                122,
                118,
                57,
                39,
                57,
                102,
                58,
                65,
                96,
                32,
                59,
                19,
                42,
                42,
                56,
                57,
                98,
                53,
                65,
                19,
                83,
                96,
                34,
                30,
                25,
                3,
                37,
                19,
                116,
                50,
                47,
                2,
                19,
                105,
                117,
                121,
                78,
                108,
                40,
                105,
                14,
                95,
                33,
                125,
                55,
                34,
                26,
                28,
                21,
                62,
                75,
                112,
                113,
                124,
                40,
                34,
                117,
                69,
                80,
                5,
                91,
                91,
                106,
                27,
                66,
                56,
                108,
                28,
                95,
                94
            };
        }
    }
}
