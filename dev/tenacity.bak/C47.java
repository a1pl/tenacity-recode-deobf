package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockBasePressurePlate;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockEndPortal;
import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockRedstoneDiode;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockSlime;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockStainedGlassPane;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTNT;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockTripWireHook;
import net.minecraft.block.BlockVine;
import net.minecraft.block.BlockWall;
import net.minecraft.block.BlockWeb;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C47 {
    private static final Minecraft f852;
    private static final Class<?>[] f853;
    private static final Class<?>[] f854;
    private static int f855;
    private transient int f856;
    private static String[] f857 = new String[13];

    public C47() {
        super();
        int var4 = 1896298484 ^ 1145411975;
        
        
        var4 = m724(var4, 195712335);
        var4 = 1178695168 ^ 1118394821 ^ Integer.parseInt("973133049");
        this.f856 = 2134664275 ^ f855;
        var4 = m724(var4, 633629278);
    }

    public static boolean isReplaceable(BlockPos par0) {
        int var9 = 1723073866 ^ 537805338 ^ 1760290895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1921874169) {
            var9 = 1011720357 ^ var9;
            Minecraft var1 = f852;
            WorldClient var3 = var1.theWorld;
            BlockPos var2 = par0;
            IBlockState var4 = var3.getBlockState(var2);
            Block var5 = var4.getBlock();
            return isReplaceable(var5);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1864335920) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (58659873 ^ var9)) {
                int var10000 = 982414178 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1921874169
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (600557922 ^ var9)) {
                    var10000 = 316945883 ^ var9;
                    throw new RuntimeException();
                }
            }
        }
    }

    public static boolean isReplaceable(Block par0) {
        int var21;
        label128: {
            var21 = 1263967051 ^ 890884255 ^ 1760290895;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1255858984) {
                var21 = 1438468374 ^ var21;
                Block var1 = par0;
                Material var4 = var1.getMaterial();
                byte var5 = var4.isReplaceable();
                if (var5 == (1125771917 ^ var21)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 416240746) {
                        var21 = 1242854806 ^ var21;
                        return (boolean)((byte)(151887643 ^ var21));
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 416240746) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1679170699 ^ var21)) {
                            int var36 = 1485169580 ^ var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1215101144
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (439976734 ^ var21)) {
                                var36 = 1921569691 ^ var21;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                var21 = m724(var21, 1803338123);
                Block var6 = par0;
                byte var7 = var6 instanceof BlockSnow;
                if (var7 == (677718790 ^ var21)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1126783025) {
                        var21 = 340929472 ^ var21;
                        return (boolean)((byte)(1010237639 ^ var21));
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1126783025) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (1957607776 ^ var21));

                    int var35 = 321486966 ^ var21;
                    throw new IOException("double");
                }

                var21 = m724(var21, 145122163);
                Block var9 = par0;
                double var10 = var9.getBlockBoundsMaxY();
                double var2 = 0.125;
                double var38;
                int var12 = (var38 = var10 - var2) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
                if (var12 > (549668981 ^ var21)) {
                    var21 = 598389589 ^ var21;
                    byte var39 = (byte)(57277216 ^ var21);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 458217728) {
                        var21 = 1424269716 ^ var21;
                        return (boolean)var39;
                    }
                    break label128;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 102384553) {
                    var21 = 1544531974 ^ var21;
                    byte var14 = (byte)(2093807730 ^ var21);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -429407333) {
                        var21 = m724(var21, 2055673360);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var21) != 99035447) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var18) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var21)) {
                                case -1534516984:
                                    var21 = 1577392825 ^ var21;
                                    break;
                                case 845116184:
                                    var21 = 1289736443 ^ var21;
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1419900098) {
                            var21 = m724(var21, 488203308);
                            return (boolean)var14;
                        }
                    }
                    break label128;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1133849182) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (998928597 ^ var21)) {
                    int var10000 = 1200272801 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -508033487
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1692370436 ^ var21)) {
                        var10000 = 1363890573 ^ var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 845116184
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (626647072 ^ var21)) {
                            var10000 = 588218192 ^ var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 102384553
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (433546612 ^ var21)) {
                                var10000 = 364006570 ^ var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1255858984
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1161709059 ^ var21)) {
                                    var10000 = 1134787513 ^ var21;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1534516984
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1914469745 ^ var21)) {
                                        var10000 = 1531322449 ^ var21;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -429407333) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (847917750 ^ var21)) {
                int var32 = 1446668906 ^ var21;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 458217728
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (899157499 ^ var21)) {
                    var32 = 106207287 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1419900098
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (261448082 ^ var21)) {
                        var32 = 1553424502 ^ var21;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    public static boolean isInteractable(BlockPos par0) {
        int var9 = 716125449 ^ 519269897 ^ 1760290895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -440558982) {
            var9 = 840175590 ^ var9;
            Minecraft var1 = f852;
            WorldClient var3 = var1.theWorld;
            BlockPos var2 = par0;
            IBlockState var4 = var3.getBlockState(var2);
            Block var5 = var4.getBlock();
            return isInteractable(var5);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1964893515) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1355305076 ^ var9)) {
                int var10000 = 1551544480 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -440558982
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2026102055 ^ var9)) {
                    var10000 = 9212619 ^ var9;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public static boolean isInteractable(Block par0) {
        int var35;
        label284: {
            label256: {
                label255: {
                    label254: {
                        var35 = 1217031871 ^ 1143404282 ^ 1760290895;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 574324819) {
                            var35 = 699517225 ^ var35;
                            Block var1 = par0;
                            byte var7 = var1 instanceof BlockDoor;
                            if (var7 == (1308014883 ^ var35)) {
                                label249:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var35)) {
                                        case 118377285:
                                            var35 ^= 225329502;
                                            break label249;
                                        case 383035210:
                                        default:
                                            break label254;
                                        case 1209332423:
                                            break;
                                        case 1763678192:
                                            break label249;
                                    }
                                }

                                Class[] var8 = f854;
                                Class[] var3 = var8;
                                Class[] var9 = var3;
                                int var10 = var9.length;
                                int var4 = var10;
                                byte var11 = (byte)(1083766909 ^ var35);
                                int var5 = var11;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 80200682) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -508492279) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (715870141 ^ var35)) {
                                            int var50 = 1758516973 ^ var35;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -537560888
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1900487468 ^ var35)) {
                                                var50 = 1421521374 ^ var35;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 146590866
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1062477353 ^ var35)
                                                    )
                                                 {
                                                    var50 = 1633610029 ^ var35;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -706563166
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35)
                                                            == (25834470 ^ var35)) {
                                                        var50 = 1403620267 ^ var35;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 80200682
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35)
                                                                == (1894693252 ^ var35)) {
                                                            var50 = 171752719 ^ var35;
                                                            throw new RuntimeException();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                var35 ^= 249540915;

                                while (true) {
                                    int var12 = var5;
                                    int var2 = var4;
                                    if (var12 >= var2) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var35)) {
                                                case 40092807:
                                                default:
                                                    break label255;
                                                case 128602176:
                                                    var35 ^= 352001850;
                                                    return (boolean)((byte)(1522292340 ^ var35));
                                                case 354191895:
                                                    return (boolean)((byte)(1522292340 ^ var35));
                                                case 884946971:
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1916422770) {
                                        break label254;
                                    }

                                    var35 = 1611026892 ^ var35;
                                    Class[] var14 = var3;
                                    int var22 = var5;
                                    Class var15 = var14[var22];
                                    Class var6 = var15;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1913177105) {
                                        break label256;
                                    }

                                    var35 = 1368174337 ^ var35;
                                    Class var16 = var6;
                                    Block var23 = par0;
                                    byte var17 = var16.isInstance(var23);
                                    if (var17 != (2144188291 ^ var35)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -26362853) {
                                            var35 = 274886973 ^ var35;
                                            return (boolean)((byte)(1873790655 ^ var35));
                                        }
                                        break label255;
                                    }

                                    var35 = 497158140 ^ var35;
                                    var5 += 1651486846 ^ var35;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 326992891) {
                                        break label284;
                                    }

                                    var35 = m724(var35, 1582928062);

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var35) != 78177091) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var29) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var35)) {
                                            case -508492279:
                                                var35 = m724(var35, 1245611210);
                                                break;
                                            case 146590866:
                                                var35 = 924794265 ^ var35;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1337647013) {
                                            break label284;
                                        }

                                        var35 = 944762181 ^ var35;
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1874184474) {
                                break label254;
                            }

                            var35 = 1272380812 ^ var35;
                            Block var19 = par0;
                            Material var20 = var19.getMaterial();
                            Material var24 = Material.iron;
                            if (var20 == var24) {
                                var35 = m724(var35, 1229350045);
                                byte var55 = (byte)(1332092978 ^ var35);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 2066809234) {
                                    var35 = 1419284267 ^ var35;
                                    return (boolean)var55;
                                }
                                break label255;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 822224248) {
                                var35 = 2020030155 ^ var35;
                                byte var21 = (byte)(2118611557 ^ var35);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -230976733) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -230976733) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (573292705 ^ var35));

                                    int var40 = 1673737733 ^ var35;
                                    throw new IOException("double");
                                }

                                label209:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var35)) {
                                        case 78255078:
                                            var35 ^= 1868104662;
                                            break label209;
                                        case 829394462:
                                        default:
                                            break label256;
                                        case 1296287905:
                                            break label209;
                                        case 1622194876:
                                    }
                                }

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var35) != 19590486) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var28) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var35)) {
                                        case -2013229709:
                                            var35 = 228929466 ^ var35;
                                            break;
                                        case -1997304432:
                                            var35 = 1840992166 ^ var35;
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -450236253) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -450236253) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (220372814 ^ var35));

                                        int var39 = 818440747 ^ var35;
                                        throw new RuntimeException("double");
                                    }

                                    var35 = 1734054157 ^ var35;
                                    return (boolean)var21;
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 822224248) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1913746659 ^ var35)) {
                                int var10000 = 1966503029 ^ var35;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 574324819
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1525599872 ^ var35)) {
                                    var10000 = 827774678 ^ var35;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1874184474) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (198468469 ^ var35)) {
                            int var44 = 1073773906 ^ var35;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1916422770
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1032320908 ^ var35)) {
                                var44 = 1399305748 ^ var35;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 2105423347
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1019209797 ^ var35)) {
                                    var44 = 1106463201 ^ var35;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -26362853) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1422278817 ^ var35)) {
                        int var47 = 1485840404 ^ var35;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 2066809234
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1372140199 ^ var35)) {
                            var47 = 1428957064 ^ var35;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1997304432
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (680801720 ^ var35)) {
                                var47 = 1048716919 ^ var35;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 1913177105) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != (459557058 ^ var35));

            int var43 = 8932158 ^ var35;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1337647013) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1509573081 ^ var35)) {
                int var41 = 543004418 ^ var35;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 326992891
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (30674357 ^ var35)) {
                    var41 = 1138240070 ^ var35;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    public static boolean isSolid(Block par0) {
        int var21;
        label172: {
            label155: {
                label164: {
                    var21 = 2004398879 ^ 894908849 ^ 1760290895;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1445140233) {
                        var21 ^= 20149462;
                        Class[] var1 = f853;
                        Class[] var3 = var1;
                        Class[] var7 = var3;
                        int var8 = var7.length;
                        int var4 = var8;
                        byte var9 = (byte)(737613367 ^ var21);
                        int var5 = var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1605939641) {
                            break label164;
                        }

                        var21 ^= 1769557946;

                        label152:
                        while (true) {
                            int var10 = var5;
                            int var2 = var4;
                            if (var10 >= var2) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var21)) {
                                        case 15961871:
                                            var21 ^= 215893829;
                                            return (boolean)((byte)(1313873609 ^ var21));
                                        case 242089915:
                                            return (boolean)((byte)(1313873609 ^ var21));
                                        case 642414280:
                                        default:
                                            break label155;
                                        case 1071047260:
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 343067754) {
                                break;
                            }

                            var21 ^= 1641186614;
                            Class[] var12 = var3;
                            int var17 = var5;
                            Class var13 = var12[var17];
                            Class var6 = var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 451339737) {
                                break label172;
                            }

                            var21 ^= 647688009;
                            Class var14 = var6;
                            Block var18 = par0;
                            byte var15 = var14.isInstance(var18);
                            if (var15 != (96875506 ^ var21)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 775004048) {
                                    var21 = 861136273 ^ var21;
                                    return (boolean)((byte)(915789411 ^ var21));
                                }
                                break;
                            }

                            var21 = m724(var21, 503074561);
                            var5 += 406486258 ^ var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1043077224) {
                                break;
                            }

                            label124:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var21)) {
                                    case 250694188:
                                        var21 ^= 1129073963;
                                        break label124;
                                    case 747453229:
                                    default:
                                        break label164;
                                    case 1399528146:
                                        break label124;
                                    case 1643905108:
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var21) != 20274148) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var22) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var21)) {
                                    case -609120574:
                                        var21 ^= 1450946498;
                                        break;
                                    case -322600400:
                                        var21 = m724(var21, 278212188);
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1751970000) {
                                    break label155;
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var21)) {
                                        case 155873119:
                                            var21 ^= 1334036375;
                                            continue label152;
                                        case 581470059:
                                        default:
                                            break label172;
                                        case 723076629:
                                            continue label152;
                                        case 1926463584:
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1445140233) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1241799295 ^ var21)) {
                            int var24 = 803865296 ^ var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1263619303
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (2048712992 ^ var21)) {
                                var24 = 1010553524 ^ var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 775004048
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1429359221 ^ var21)) {
                                    var24 = 12967716 ^ var21;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1043077224
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (639825679 ^ var21)) {
                                        var24 = 1885394700 ^ var21;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 343067754
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1080130609 ^ var21)) {
                                            var24 = 1849082515 ^ var21;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -609120574
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (897849689 ^ var21)) {
                                                var24 = 1497983985 ^ var21;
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
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1605939641) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1213253093 ^ var21)) {
                        int var31 = 1620720775 ^ var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1921054274
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1340309393 ^ var21)) {
                            var31 = 717939707 ^ var21;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1751970000) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (871281433 ^ var21));

            int var30 = 1750932546 ^ var21;
            throw new IOException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 451339737) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (1228272005 ^ var21));

        int var10000 = 516740313 ^ var21;
        throw new IllegalAccessException("double");
    }

    public static Vec3 getHitVec(BlockPos par0, EnumFacing par1, float par2, float par3) {
        int var31 = 1515554157 ^ 1916969431 ^ 1760290895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 132540330) {
            label97: {
                label109: {
                    var31 = 1982682948 ^ var31;
                    float var4 = par2;
                    float var5 = par3;
                    Minecraft var6 = f852;
                    PlayerControllerMP var26 = var6.playerController;
                    float var27 = var26.getBlockReachDistance();
                    double var28 = var27;
                    float var7 = 1.0F;
                    MovingObjectPosition var9 = C277.rayTrace(var4, var5, var28, var7);
                    MovingObjectPosition var8 = var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1232282231) {
                        var31 = 132279310 ^ var31;
                        MovingObjectPosition var10 = var8;
                        if (var10 == null) {
                            var31 = 487757471 ^ var31;
                            break label97;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1986019847) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1986019847) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1808011766 ^ var31));

                            int var44 = 536672800 ^ var31;
                            throw new IOException("double");
                        }

                        var31 = 1569557672 ^ var31;
                        MovingObjectPosition var11 = var8;
                        MovingObjectPosition.MovingObjectType var12 = var11.typeOfHit;
                        MovingObjectPosition.MovingObjectType var22 = MovingObjectPosition.MovingObjectType.BLOCK;
                        if (var12 != var22) {
                            var31 = m724(var31, 1084168759);
                            break label97;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1710479547) {
                            break label109;
                        }

                        var31 ^= 1190260224;
                        MovingObjectPosition var13 = var8;
                        BlockPos var14 = var13.getBlockPos();
                        BlockPos var23 = par0;
                        byte var15 = var14.equals(var23);
                        if (var15 != (709858583 ^ var31)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1383901369) {
                                break label109;
                            }

                            var31 ^= 505105164;
                            MovingObjectPosition var16 = var8;
                            EnumFacing var17 = var16.sideHit;
                            EnumFacing var24 = par1;
                            if (var17 != var24) {
                                var31 = m724(var31, 410369851);
                                break label97;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1566117671) {
                                var31 = 1331506840 ^ var31;
                                MovingObjectPosition var18 = var8;
                                return var18.hitVec;
                            }
                        } else {
                            label94:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                    case 33168019:
                                        var31 = 107934775 ^ var31;
                                        break label97;
                                    case 208742826:
                                    default:
                                        break label94;
                                    case 1366287670:
                                        break label97;
                                    case 1550374417:
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1566117671) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (707265868 ^ var31)) {
                            int var39 = 427230755 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1232282231
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (706778168 ^ var31)) {
                                var39 = 1157249918 ^ var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -665877477
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1679826628 ^ var31)) {
                                    var39 = 1272766654 ^ var31;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1383901369) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (2100946051 ^ var31)) {
                        int var42 = 2031924257 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1710479547
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (331661870 ^ var31)) {
                            var42 = 474223686 ^ var31;
                            throw new IOException("double");
                        }
                    }
                }
            }

            BlockPos var20 = par0;
            EnumFacing var25 = par1;
            return getClickVec(var20, var25);
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 132540330) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1455710175 ^ var31));

            int var10000 = 599424587 ^ var31;
            throw new RuntimeException("double");
        }
    }

    public static Vec3 getClickVec(BlockPos par0, EnumFacing par1) {
        Block var13;
        Vec3 var14;
        label181: {
            label182: {
                int var180;
                label173: {
                    label150: {
                        var180 = 156327701 ^ 1940641630 ^ 1760290895;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) == -1869938656) {
                            var180 = 1795738130 ^ var180;
                            Minecraft var2 = f852;
                            WorldClient var15 = var2.theWorld;
                            BlockPos var3 = par0;
                            IBlockState var16 = var15.getBlockState(var3);
                            Block var17 = var16.getBlock();
                            var13 = var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != -926068557) {
                                break label150;
                            }

                            var180 = 1558140891 ^ var180;
                            Vec3 var18 = new Vec3(var32, var68, var118);
                            BlockPos var4 = par0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != 775417449) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != 775417449) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != (1455660274 ^ var180));

                                int var196 = 2014239331 ^ var180;
                                throw new RuntimeException("double");
                            }

                            var180 = 492947343 ^ var180;
                            int var29 = var4.getX();
                            double var30 = var29;
                            double var5 = 0.0;
                            double var7 = 1.0;
                            double var58 = C418.nextDouble(var5, var7);
                            Block var100 = var13;
                            double var101 = var100.getBlockBoundsMinX();
                            double var60 = Math.max(var58, var101);
                            Block var103 = var13;
                            double var104 = var103.getBlockBoundsMaxX();
                            double var62 = Math.min(var60, var104);
                            double var32 = var30 + var62;
                            BlockPos var64 = par0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != -986066415) {
                                break label173;
                            }

                            var180 = 1130171390 ^ var180;
                            int var65 = var64.getY();
                            double var66 = var65;
                            double var106 = 0.0;
                            double var9 = 1.0;
                            double var108 = C418.nextDouble(var106, var9);
                            Block var150 = var13;
                            double var151 = var150.getBlockBoundsMinY();
                            double var110 = Math.max(var108, var151);
                            Block var153 = var13;
                            double var154 = var153.getBlockBoundsMaxY();
                            double var112 = Math.min(var110, var154);
                            double var68 = var66 + var112;
                            BlockPos var114 = par0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) == -539914781) {
                                var180 = 1600104130 ^ var180;
                                int var115 = var114.getZ();
                                double var116 = var115;
                                double var156 = 0.0;
                                double var11 = 1.0;
                                double var158 = C418.nextDouble(var156, var11);
                                Block var170 = var13;
                                double var171 = var170.getBlockBoundsMinZ();
                                double var160 = Math.max(var158, var171);
                                Block var173 = var13;
                                double var174 = var173.getBlockBoundsMaxZ();
                                double var162 = Math.min(var160, var174);
                                double var118 = var116 + var162;
                                
                                var14 = var18;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != 623688689) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != 623688689) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != (1001394917 ^ var180));

                                    int var194 = 274079883 ^ var180;
                                    throw new IllegalAccessException("double");
                                }

                                var180 = 1992395452 ^ var180;
                                int[] var19 = <unrepresentable>.$SwitchMap$net$minecraft$util$EnumFacing;
                                EnumFacing var27 = par1;
                                int var28 = var27.ordinal();
                                int var20 = var19[var28];
                                int var179 = var20 ^ var180;
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var179)) {
                                    case 262253504:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var180)) {
                                                case 66014270:
                                                    break;
                                                case 262253507:
                                                    var180 = 544842932 ^ var180;
                                                case 1175246231:
                                                    break label181;
                                                case 2061063266:
                                                default:
                                                    break label150;
                                            }
                                        }
                                    case 262253505:
                                        var180 = 805536633 ^ var180;
                                        BlockPos var46 = par0;
                                        int var47 = var46.getX();
                                        double var48 = var47;
                                        Block var85 = var13;
                                        double var86 = var85.getBlockBoundsMaxX();
                                        double var50 = var48 + var86;
                                        Vec3 var88 = var14;
                                        double var89 = var88.yCoord;
                                        Vec3 var135 = var14;
                                        double var136 = var135.zCoord;
                                        return new Vec3(var50, var89, var136);
                                    case 262253515:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var180)) {
                                                case 262253507:
                                                    var180 = 137645126 ^ var180;
                                                case 1968197468:
                                                    Vec3 var43 = var14;
                                                    double var44 = var43.xCoord;
                                                    Vec3 var82 = var14;
                                                    double var83 = var82.yCoord;
                                                    BlockPos var129 = par0;
                                                    int var130 = var129.getZ();
                                                    double var131 = var130;
                                                    Block var164 = var13;
                                                    double var165 = var164.getBlockBoundsMaxZ();
                                                    double var133 = var131 + var165;
                                                    return new Vec3(var44, var83, var133);
                                                case 1079383933:
                                                default:
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != 322762203) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180)
                                                            == (139199534 ^ var180)) {
                                                            int var192 = 1096790785 ^ var180;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180)
                                                                    == -1725359373
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var180)
                                                                    == (1279552009 ^ var180)) {
                                                                var192 = 489683983 ^ var180;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                case 2047415012:
                                            }
                                        }
                                    case 262253517:
                                        var180 = 343818814 ^ var180;
                                        Vec3 var40 = var14;
                                        double var41 = var40.xCoord;
                                        BlockPos var76 = par0;
                                        int var77 = var76.getY();
                                        double var78 = var77;
                                        Block var123 = var13;
                                        double var124 = var123.getBlockBoundsMaxY();
                                        double var80 = var78 + var124;
                                        Vec3 var126 = var14;
                                        double var127 = var126.zCoord;
                                        return new Vec3(var41, var80, var127);
                                    case 262253525:
                                        var180 = m724(var180, 557923996);
                                        BlockPos var34 = par0;
                                        int var35 = var34.getX();
                                        double var36 = var35;
                                        Block var70 = var13;
                                        double var71 = var70.getBlockBoundsMinX();
                                        double var38 = var36 + var71;
                                        Vec3 var73 = var14;
                                        double var74 = var73.yCoord;
                                        Vec3 var120 = var14;
                                        double var121 = var120.zCoord;
                                        return new Vec3(var38, var74, var121);
                                    default:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var180)) {
                                                case 262253507:
                                                    var180 = 1476831295 ^ var180;
                                                    break label182;
                                                case 963576484:
                                                default:
                                                    break label173;
                                                case 997600403:
                                                    break;
                                                case 1767995408:
                                                    break label182;
                                            }
                                        }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != 1393930216) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) == (1142947774 ^ var180)) {
                                int var10000 = 124650590 ^ var180;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) == -763196382
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) == (1031661707 ^ var180)) {
                                    var10000 = 1747211147 ^ var180;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) == -1869938656
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) == (1049279596 ^ var180)) {
                                        var10000 = 166951287 ^ var180;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) == -539914781
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) == (1031936384 ^ var180)) {
                                            var10000 = 1737285387 ^ var180;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != -926068557) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != (1413513254 ^ var180));

                    int var197 = 1400877294 ^ var180;
                    throw new RuntimeException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != -986066415) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var180) != (1002217175 ^ var180));

                int var195 = 457206850 ^ var180;
                throw new RuntimeException("double");
            }

            Vec3 var55 = var14;
            double var56 = var55.xCoord;
            BlockPos var94 = par0;
            int var95 = var94.getY();
            double var96 = var95;
            Block var144 = var13;
            double var145 = var144.getBlockBoundsMinY();
            double var98 = var96 + var145;
            Vec3 var147 = var14;
            double var148 = var147.zCoord;
            return new Vec3(var56, var98, var148);
        }

        Vec3 var52 = var14;
        double var53 = var52.xCoord;
        Vec3 var91 = var14;
        double var92 = var91.yCoord;
        BlockPos var138 = par0;
        int var139 = var138.getZ();
        double var140 = var139;
        Block var167 = var13;
        double var168 = var167.getBlockBoundsMinZ();
        double var142 = var140 + var168;
        return new Vec3(var53, var92, var142);
    }

    public static boolean isValidBlock(BlockPos par0) {
        int var10 = 944289164 ^ 1944847143 ^ 1760290895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 444266273) {
            var10 = 693260392 ^ var10;
            Minecraft var1 = f852;
            WorldClient var3 = var1.theWorld;
            BlockPos var2 = par0;
            IBlockState var4 = var3.getBlockState(var2);
            Block var5 = var4.getBlock();
            byte var7 = (byte)(169676428 ^ var10);
            return isValidBlock(var5, (boolean)var7);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1357411424) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1174112290 ^ var10)) {
                int var10000 = 107650780 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 444266273
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2081526356 ^ var10)) {
                    var10000 = 847156867 ^ var10;
                    throw new RuntimeException();
                }
            }
        }
    }

    public static Block getBlockAtPos(BlockPos par0) {
        int var10 = 379642835 ^ 917444062 ^ 1760290895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1193341458) {
            var10 ^= 752955069;
            Minecraft var1 = f852;
            WorldClient var4 = var1.theWorld;
            BlockPos var2 = par0;
            IBlockState var5 = var4.getBlockState(var2);
            IBlockState var3 = var5;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 539592699) {
                var10 = 45962310 ^ var10;
                IBlockState var6 = var3;
                return var6.getBlock();
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1193341458) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2074791752 ^ var10)) {
                int var10000 = 1585894879 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 539592699
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1447533036 ^ var10)) {
                    var10000 = 1470727780 ^ var10;
                    throw new IOException();
                }
            }
        }
    }

    public static boolean isValidBlock(Block par0, boolean par1) {
        int var46 = 1533425847 ^ 473150618 ^ 1760290895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 2113086225) {
            label415: {
                label454: {
                    label448: {
                        label407: {
                            label406: {
                                label405: {
                                    label404: {
                                        label430: {
                                            var46 = 1157717446 ^ var46;
                                            Block var2 = par0;
                                            byte var4 = var2 instanceof BlockCarpet;
                                            label401:
                                            if (var4 == (1790917028 ^ var46)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1442434339) {
                                                    break label430;
                                                }

                                                var46 = 1516015033 ^ var46;
                                                Block var5 = par0;
                                                byte var6 = var5 instanceof BlockSnow;
                                                if (var6 != (820229149 ^ var46)) {
                                                    var46 = 1634696658 ^ var46;
                                                    return (boolean)((byte)(1368181199 ^ var46));
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -2028101399) {
                                                    break label404;
                                                }

                                                var46 = 199856536 ^ var46;
                                                Block var7 = par0;
                                                byte var8 = var7 instanceof BlockContainer;
                                                if (var8 != (990520709 ^ var46)) {
                                                    var46 ^= 1787227210;
                                                    return (boolean)((byte)(1368181199 ^ var46));
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -665768919) {
                                                    break label405;
                                                }

                                                var46 ^= 2087982201;
                                                Block var9 = par0;
                                                byte var10 = var9 instanceof BlockBasePressurePlate;
                                                if (var10 != (1199452668 ^ var46)) {
                                                    var46 = m724(var46, 385022003);
                                                    return (boolean)((byte)(1368181199 ^ var46));
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1005686754) {
                                                    break label406;
                                                }

                                                var46 ^= 1050317468;
                                                Block var11 = par0;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -819651837) {
                                                    break label407;
                                                }

                                                var46 ^= 408486241;
                                                Material var12 = var11.getMaterial();
                                                byte var13 = var12.isLiquid();
                                                if (var13 != (1639817729 ^ var46)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 233639947) {
                                                        var46 ^= 808545230;
                                                        return (boolean)((byte)(1368181199 ^ var46));
                                                    }
                                                    break label405;
                                                }

                                                var46 = m724(var46, 1066608895);
                                                byte var14 = par1;
                                                if (var14 != (1580108542 ^ var46)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -244033550) {
                                                        break label454;
                                                    }

                                                    var46 = 101332523 ^ var46;
                                                    Block var15 = par0;
                                                    byte var16 = var15 instanceof BlockSlab;
                                                    if (var16 != (1478802645 ^ var46)) {
                                                        var46 = 266332076 ^ var46;
                                                        return (boolean)((byte)(1476090745 ^ var46));
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1054480726) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1054480726
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                != (1781942444 ^ var46)
                                                        );

                                                        int var60 = 810396365 ^ var46;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    var46 = 125875271 ^ var46;
                                                    Block var17 = par0;
                                                    byte var18 = var17 instanceof BlockStairs;
                                                    if (var18 != (1604585618 ^ var46)) {
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                                                case 156077886:
                                                                    var46 ^= 140465131;
                                                                    return (boolean)((byte)(1476090745 ^ var46));
                                                                case 679670635:
                                                                    break;
                                                                case 1431253722:
                                                                default:
                                                                    break label448;
                                                                case 1772261172:
                                                                    return (boolean)((byte)(1476090745 ^ var46));
                                                            }
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -48216942) {
                                                        break label406;
                                                    }

                                                    var46 = 1239316363 ^ var46;
                                                    Block var19 = par0;
                                                    byte var20 = var19 instanceof BlockLadder;
                                                    if (var20 != (377126681 ^ var46)) {
                                                        var46 = m724(var46, 1098982496);
                                                        return (boolean)((byte)(1476090745 ^ var46));
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1277953848) {
                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1099183835
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                == (2093746087 ^ var46)) {
                                                                int var58 = 67803160 ^ var46;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                        == -1277953848
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                        == (2043086257 ^ var46)) {
                                                                    var58 = 774496352 ^ var46;
                                                                    throw new IllegalAccessException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    var46 = 932090719 ^ var46;
                                                    Block var21 = par0;
                                                    byte var22 = var21 instanceof BlockStainedGlassPane;
                                                    if (var22 != (569699398 ^ var46)) {
                                                        var46 ^= 1980741439;
                                                        return (boolean)((byte)(1476090745 ^ var46));
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 262627889) {
                                                        break label401;
                                                    }

                                                    var46 ^= 95227614;
                                                    Block var23 = par0;
                                                    byte var24 = var23 instanceof BlockWall;
                                                    if (var24 != (609870488 ^ var46)) {
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                                                case 107873119:
                                                                    var46 ^= 1940044257;
                                                                    return (boolean)((byte)(1476090745 ^ var46));
                                                                case 416159711:
                                                                    return (boolean)((byte)(1476090745 ^ var46));
                                                                case 624744299:
                                                                default:
                                                                    break label405;
                                                                case 721178325:
                                                            }
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 583996609) {
                                                        break label401;
                                                    }

                                                    var46 = 416777652 ^ var46;
                                                    Block var25 = par0;
                                                    byte var26 = var25 instanceof BlockWeb;
                                                    if (var26 != (1015965484 ^ var46)) {
                                                        var46 = 1802845269 ^ var46;
                                                        return (boolean)((byte)(1476090745 ^ var46));
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -462210719) {
                                                        break label404;
                                                    }

                                                    var46 = 646360722 ^ var46;
                                                    Block var27 = par0;
                                                    byte var28 = var27 instanceof BlockCactus;
                                                    if (var28 != (436783550 ^ var46)) {
                                                        var46 = m724(var46, 1307808455);
                                                        return (boolean)((byte)(1476090745 ^ var46));
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -800698896) {
                                                        break label401;
                                                    }

                                                    var46 = 67708108 ^ var46;
                                                    Block var29 = par0;
                                                    byte var30 = var29 instanceof BlockFalling;
                                                    if (var30 != (503442802 ^ var46)) {
                                                        var46 = 1241167371 ^ var46;
                                                        return (boolean)((byte)(1476090745 ^ var46));
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -267424880) {
                                                        break label404;
                                                    }

                                                    var46 = 1498313616 ^ var46;
                                                    Block var31 = par0;
                                                    Block var3 = Blocks.glass_pane;
                                                    if (var31 == var3) {
                                                        var46 ^= 280282523;
                                                        return (boolean)((byte)(1476090745 ^ var46));
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 981268242) {
                                                        break label415;
                                                    }

                                                    var46 ^= 293182918;
                                                    Block var32 = par0;
                                                    Block var43 = Blocks.iron_bars;
                                                    if (var32 == var43) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1313859294) {
                                                            var46 ^= 30234717;
                                                            return (boolean)((byte)(1476090745 ^ var46));
                                                        }
                                                        break label415;
                                                    }

                                                    label396:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                                            case 8788678:
                                                            default:
                                                                break label407;
                                                            case 118026275:
                                                                var46 ^= 1325150246;
                                                                break label396;
                                                            case 1608669094:
                                                                break;
                                                            case 1963056503:
                                                                break label396;
                                                        }
                                                    }
                                                } else {
                                                    var46 = 1189394940 ^ var46;
                                                }

                                                Block var34 = par0;
                                                Material var35 = var34.getMaterial();
                                                byte var36 = var35.isSolid();
                                                if (var36 == (415904514 ^ var46)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -967731184) {
                                                        break label401;
                                                    }

                                                    var46 ^= 1001179740;
                                                    Block var37 = par0;
                                                    byte var38 = var37.isTranslucent();
                                                    if (var38 != (593951070 ^ var46)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 456641265) {
                                                            break label405;
                                                        }

                                                        var46 ^= 1345123557;
                                                        Block var39 = par0;
                                                        byte var40 = var39.isFullBlock();
                                                        if (var40 == (1934233019 ^ var46)) {
                                                            var46 = m724(var46, 1370072637);
                                                            byte var41 = (byte)(585345926 ^ var46);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 387800113) {
                                                                var46 = 1244446139 ^ var46;
                                                                return (boolean)var41;
                                                            }
                                                            break label405;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1706005029) {
                                                            break label430;
                                                        }

                                                        var46 ^= 1666505927;
                                                    } else {
                                                        var46 = m724(var46, 863512610);
                                                    }
                                                } else {
                                                    var46 ^= 148169342;
                                                }

                                                byte var81 = (byte)(270455165 ^ var46);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -2131325984) {
                                                    break label448;
                                                }

                                                var46 = 2021253957 ^ var46;

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var46) != 172464425) {
                                                        throw null;
                                                    }

                                                    throw new IOException();
                                                } catch (IOException var47) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var46)) {
                                                        case 1099183835:
                                                            var46 = 2125699090 ^ var46;
                                                            break;
                                                        case 1127846347:
                                                            var46 = m724(var46, 2128882928);
                                                            break;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1273432504) {
                                                    break label454;
                                                }

                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                                        case 68239023:
                                                        default:
                                                            break label404;
                                                        case 194911526:
                                                            var46 = 2118912244 ^ var46;
                                                            return (boolean)var81;
                                                        case 606691538:
                                                            return (boolean)var81;
                                                        case 1835373438:
                                                    }
                                                }
                                            } else {
                                                label359:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                                        case 248648978:
                                                            var46 ^= 993259627;
                                                            return (boolean)((byte)(1368181199 ^ var46));
                                                        case 356416982:
                                                        default:
                                                            break label359;
                                                        case 869997568:
                                                            break;
                                                        case 1944216825:
                                                            return (boolean)((byte)(1368181199 ^ var46));
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 583996609) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1964616001 ^ var46)) {
                                                    int var61 = 18254116 ^ var46;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -800698896
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                            == (120451311 ^ var46)) {
                                                        var61 = 832809235 ^ var46;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 262627889
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                == (1341955696 ^ var46)) {
                                                            var61 = 60980971 ^ var46;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -967731184
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                    == (1833203766 ^ var46)) {
                                                                var61 = 593697517 ^ var46;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                        == 1127846347
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                        == (1905045346 ^ var46)) {
                                                                    var61 = 468124127 ^ var46;
                                                                    throw new IOException();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1442434339) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1504981922 ^ var46)) {
                                                int var79 = 1440629705 ^ var46;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1706005029
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1023049144 ^ var46)
                                                    )
                                                 {
                                                    var79 = 1643930011 ^ var46;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -2028101399) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1563142854 ^ var46)) {
                                            int var76 = 1974545071 ^ var46;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -267424880
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (2092212893 ^ var46)) {
                                                var76 = 493300259 ^ var46;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -462210719
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1292515074 ^ var46)
                                                    )
                                                 {
                                                    var76 = 540316012 ^ var46;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 233639947) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (449491176 ^ var46)) {
                                        int var72 = 1207023109 ^ var46;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 387800113
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1737522876 ^ var46)) {
                                            var72 = 301513775 ^ var46;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 456641265
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (425370403 ^ var46)) {
                                                var72 = 204202052 ^ var46;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -665768919
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (672829893 ^ var46)) {
                                                    var72 = 1300492326 ^ var46;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -48216942) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (385650286 ^ var46)) {
                                    int var70 = 1323716048 ^ var46;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1005686754
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (2143655374 ^ var46)) {
                                        var70 = 689515692 ^ var46;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -819651837) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (196681704 ^ var46));

                        int var69 = 679697123 ^ var46;
                        throw new IllegalAccessException("double");
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -2131325984) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (2087110321 ^ var46));

                    int var68 = 641650177 ^ var46;
                    throw new IllegalAccessException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -244033550) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (2121682850 ^ var46)) {
                        int var66 = 283008494 ^ var46;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1273432504
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (588706798 ^ var46)) {
                            var66 = 982421863 ^ var46;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1313859294) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (752883714 ^ var46)) {
                    int var55 = 2137862878 ^ var46;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 981268242
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (2110720686 ^ var46)) {
                        var55 = 1030526518 ^ var46;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1182314987
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (939775114 ^ var46)) {
                            var55 = 596713451 ^ var46;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 2113086225) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (1807591885 ^ var46));

            int var10000 = 2110532427 ^ var46;
            throw new IOException("double");
        }
    }

    public static boolean isInLiquid() {
        int var61 = 1869563730 ^ 2041619303 ^ 1760290895;
        var61 = 500907246 ^ var61;
        Minecraft var0 = f852;
        EntityPlayerSP var14 = var0.thePlayer;
        if (var14 == null) {
            var61 = 204514688 ^ var61;
            return (boolean)((byte)(1876923668 ^ var61));
        }

        label369: {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 528057507) {
                var61 ^= 2147335149;
                Minecraft var15 = f852;
                WorldClient var16 = var15.theWorld;
                if (var16 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -527148088) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -527148088) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (2051690328 ^ var61));

                        int var94 = 866320349 ^ var61;
                        throw new IOException("double");
                    }

                    var61 = 1942822509 ^ var61;
                    return (boolean)((byte)(1876923668 ^ var61));
                }

                label326:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var61)) {
                        case 107213352:
                            var61 ^= 935290168;
                            break label369;
                        case 287562704:
                        default:
                            break label326;
                        case 685428444:
                            break label369;
                        case 1436222902:
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 528057507) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (849715776 ^ var61));

            int var10000 = 1772333047 ^ var61;
            throw new RuntimeException("double");
        }

        label302: {
            label301: {
                label348: {
                    Minecraft var17 = f852;
                    EntityPlayerSP var18 = var17.thePlayer;
                    AxisAlignedBB var19 = var18.getEntityBoundingBox();
                    AxisAlignedBB var5 = var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1567584777) {
                        var61 = 1919621846 ^ var61;
                        AxisAlignedBB var20 = var5;
                        double var21 = var20.minX;
                        int var23 = MathHelper.floor_double(var21);
                        int var6 = var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -835214150) {
                            break label348;
                        }

                        var61 = 728164954 ^ var61;
                        AxisAlignedBB var24 = var5;
                        double var25 = var24.maxX;
                        int var27 = MathHelper.floor_double(var25);
                        byte var1 = (byte)(1923096268 ^ var61);
                        int var28 = var27 + var1;
                        int var7 = var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1795099029) {
                            var61 = 190732466 ^ var61;
                            AxisAlignedBB var29 = var5;
                            double var30 = var29.minZ;
                            int var32 = MathHelper.floor_double(var30);
                            int var8 = var32;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -806210565) {
                                break label301;
                            }

                            var61 ^= 944020986;
                            AxisAlignedBB var33 = var5;
                            double var34 = var33.maxZ;
                            int var36 = MathHelper.floor_double(var34);
                            byte var55 = (byte)(1102764932 ^ var61);
                            int var37 = var36 + var55;
                            int var9 = var37;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 232184874) {
                                break label301;
                            }

                            var61 = 415285752 ^ var61;
                            AxisAlignedBB var38 = var5;
                            double var39 = var38.minY;
                            int var41 = MathHelper.floor_double(var39);
                            int var10 = var41;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -875506710) {
                                var61 = 568140218 ^ var61;
                                int var42 = var6;
                                int var11 = var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -986063301) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -986063301) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (998309833 ^ var61));

                                    int var87 = 338898878 ^ var61;
                                    throw new IllegalAccessException("double");
                                }

                                var61 = 291657649 ^ var61;

                                label298:
                                while (true) {
                                    int var43 = var11;
                                    int var56 = var7;
                                    if (var43 >= var56) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var61)) {
                                                case 216984545:
                                                    var61 ^= 723268763;
                                                    return (boolean)((byte)(1121540333 ^ var61));
                                                case 269037631:
                                                    break;
                                                case 2000951919:
                                                    return (boolean)((byte)(1121540333 ^ var61));
                                                case 2070821764:
                                                default:
                                                    break label302;
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1311466419) {
                                        break;
                                    }

                                    var61 = 633904021 ^ var61;
                                    int var44 = var8;
                                    int var12 = var44;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1617936154) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1617936154) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (1150627325 ^ var61));

                                        int var77 = 807909494 ^ var61;
                                        throw new IllegalAccessException("double");
                                    }

                                    var61 = 1096912774 ^ var61;

                                    while (true) {
                                        int var45 = var12;
                                        int var57 = var9;
                                        if (var45 >= var57) {
                                            var61 = 1311089974 ^ var61;
                                            var11 += 1128914258 ^ var61;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 441379482) {
                                                break label301;
                                            }

                                            var61 = m724(var61, 1426107207);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var61) != 187581071) {
                                                    throw null;
                                                }

                                                throw new IOException();
                                            } catch (IOException var62) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var61)) {
                                                    case -1303662432:
                                                        var61 = 2008098532 ^ var61;
                                                        break;
                                                    case -965019063:
                                                        var61 = 1496780729 ^ var61;
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 264406915) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 264406915) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                            != (1254254051 ^ var61)
                                                    );

                                                    int var76 = 81621342 ^ var61;
                                                    throw new IllegalAccessException("double");
                                                }

                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var61)) {
                                                        case 231832873:
                                                            var61 ^= 138230918;
                                                            continue label298;
                                                        case 1294906159:
                                                        default:
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                        != 783539320
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                                    != (1672842441 ^ var61)
                                                            );

                                                            int var75 = 936223763 ^ var61;
                                                            throw new IllegalAccessException("double");
                                                        case 1651955624:
                                                            break;
                                                        case 2060324697:
                                                            continue label298;
                                                    }
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1801700136) {
                                            break label298;
                                        }

                                        var61 = 1953706831 ^ var61;
                                        Minecraft var46 = f852;
                                        WorldClient var47 = var46.theWorld;
                                        int var2 = var11;
                                        int var3 = var10;
                                        int var4 = var12;
                                        BlockPos var58 = new BlockPos(var2, var3, var4);
                                        IBlockState var48 = var47.getBlockState(var58);
                                        Block var49 = var48.getBlock();
                                        Block var13 = var49;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -923117229) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -923117229) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (519326787 ^ var61));

                                            int var74 = 2042183757 ^ var61;
                                            throw new IllegalAccessException("double");
                                        }

                                        var61 = 1332661497 ^ var61;
                                        Block var50 = var13;
                                        byte var51 = var50 instanceof BlockLiquid;
                                        if (var51 != (913410003 ^ var61)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1282654567) {
                                                var61 = 866647132 ^ var61;
                                                return (boolean)((byte)(97942414 ^ var61));
                                            }
                                            break label301;
                                        }

                                        var61 = 1093259008 ^ var61;
                                        var12 += 2002274514 ^ var61;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1161673061) {
                                            break label348;
                                        }

                                        var61 = m724(var61, 198959587);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var61) != 20933454) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var63) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var61)) {
                                                case -1323620693:
                                                    var61 = m724(var61, 407547967);
                                                    break;
                                                case -467842685:
                                                    var61 = 317357530 ^ var61;
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1934534483) {
                                                break label302;
                                            }

                                            var61 ^= 1661316239;
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1567584777) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1457817020 ^ var61)) {
                            int var78 = 1537814459 ^ var61;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 2130487459
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1083384012 ^ var61)) {
                                var78 = 715371992 ^ var61;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1311466419
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (571449725 ^ var61)) {
                                    var78 = 722916543 ^ var61;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -875506710
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (2021716344 ^ var61)) {
                                        var78 = 1607798549 ^ var61;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1323620693
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (97097296 ^ var61)) {
                                            var78 = 12696369 ^ var61;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 1801700136
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1734303314 ^ var61)) {
                                                var78 = 406037230 ^ var61;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1795099029
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1272733990 ^ var61)
                                                    )
                                                 {
                                                    var78 = 739147953 ^ var61;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1303662432
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61)
                                                            == (809822401 ^ var61)) {
                                                        var78 = 165778725 ^ var61;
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

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != -1161673061) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (2126811940 ^ var61)) {
                        int var92 = 320134761 ^ var61;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -835214150
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1483295212 ^ var61)) {
                            var92 = 68049775 ^ var61;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 232184874) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (2026518782 ^ var61)) {
                    int var88 = 17390620 ^ var61;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -1282654567
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1226047935 ^ var61)) {
                        var88 = 356005202 ^ var61;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == 441379482
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1568855011 ^ var61)) {
                            var88 = 1499800727 ^ var61;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == -806210565
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) == (1638397541 ^ var61)) {
                                var88 = 1169815581 ^ var61;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != 1934534483) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var61) != (1932074344 ^ var61));

        int var86 = 1285830504 ^ var61;
        throw new RuntimeException("double");
    }

    public static boolean isOnLiquid() {
        int var82;
        label318: {
            var82 = 619356960 ^ 1043215933 ^ 1760290895;
            var82 = 1272026745 ^ var82;
            Minecraft var0 = f852;
            EntityPlayerSP var14 = var0.thePlayer;
            if (var14 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == -805873319) {
                    var82 = 82438744 ^ var82;
                    return (boolean)((byte)(1024917875 ^ var82));
                }
            } else {
                label315: {
                    label300: {
                        label319: {
                            var82 = m724(var82, 310611328);
                            Minecraft var15 = f852;
                            EntityPlayerSP var16 = var15.thePlayer;
                            AxisAlignedBB var17 = var16.getEntityBoundingBox();
                            AxisAlignedBB var8 = var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 1542141273) {
                                var82 = 407319236 ^ var82;
                                AxisAlignedBB var18 = var8;
                                if (var18 == null) {
                                    var82 = m724(var82, 582352404);
                                    return (boolean)((byte)(294627963 ^ var82));
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -1714248839) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -1714248839) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != (533993252 ^ var82));

                                    int var113 = 1338494978 ^ var82;
                                    throw new IOException("double");
                                }

                                var82 = 1410384478 ^ var82;
                                AxisAlignedBB var19 = var8;
                                double var1 = 0.01;
                                double var3 = 0.0;
                                double var6 = 0.01;
                                AxisAlignedBB var20 = var19.contract(var1, var3, var6);
                                double var49 = 0.0;
                                double var65 = -0.01;
                                double var72 = 0.0;
                                AxisAlignedBB var21 = var20.offset(var49, var65, var72);
                                AxisAlignedBB var75 = var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 961851787) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 961851787) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != (609799847 ^ var82));

                                    int var112 = 1780425026 ^ var82;
                                    throw new RuntimeException("double");
                                }

                                var82 = 1882504026 ^ var82;
                                byte var22 = (byte)(387853675 ^ var82);
                                byte var9 = var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -1192137896) {
                                    break label319;
                                }

                                var82 = 683332139 ^ var82;
                                AxisAlignedBB var23 = var75;
                                double var24 = var23.minY;
                                int var26 = (int)var24;
                                int var10 = var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -47711743) {
                                    break label300;
                                }

                                var82 = 246998926 ^ var82;
                                AxisAlignedBB var27 = var75;
                                double var28 = var27.minX;
                                int var30 = MathHelper.floor_double(var28);
                                int var11 = var30;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -1998535055) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -1998535055) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (1566410174 ^ var82)) {
                                            int var105 = 514865223 ^ var82;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 680511363
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (303679259 ^ var82)) {
                                                var105 = 849765671 ^ var82;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                var82 = 1184245720 ^ var82;

                                label297:
                                while (true) {
                                    int var31 = var11;
                                    AxisAlignedBB var51 = var75;
                                    double var52 = var51.maxX;
                                    double var67 = 1.0;
                                    double var54 = var52 + var67;
                                    int var56 = MathHelper.floor_double(var54);
                                    if (var31 >= var56) {
                                        var82 = 1872234188 ^ var82;
                                        return (boolean)var9;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -1135478605) {
                                        break label315;
                                    }

                                    var82 ^= 404136384;
                                    AxisAlignedBB var32 = var75;
                                    double var33 = var32.minZ;
                                    int var35 = MathHelper.floor_double(var33);
                                    int var12 = var35;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 2095380147) {
                                        break label315;
                                    }

                                    var82 = 719989791 ^ var82;

                                    label295:
                                    while (true) {
                                        int var36 = var12;
                                        AxisAlignedBB var57 = var75;
                                        double var58 = var57.maxZ;
                                        double var69 = 1.0;
                                        double var60 = var58 + var69;
                                        int var62 = MathHelper.floor_double(var60);
                                        if (var36 >= var62) {
                                            var82 = m724(var82, 9597142);
                                            var11 += 1172619806 ^ var82;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 791023866) {
                                                break label319;
                                            }

                                            var82 = m724(var82, 1620729335);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var82) != 145060015) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var79) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var82)) {
                                                    case 86691073:
                                                        var82 = 1187012571 ^ var82;
                                                        break;
                                                    case 737476417:
                                                        var82 = 1125882259 ^ var82;
                                                        break;
                                                    default:
                                                        throw new IOException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 858272731) {
                                                    break label297;
                                                }

                                                var82 = m724(var82, 300890477);
                                                break;
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 733320778) {
                                            break label297;
                                        }

                                        var82 = 780147775 ^ var82;
                                        Minecraft var37 = f852;
                                        WorldClient var38 = var37.theWorld;
                                        int var71 = var11;
                                        int var5 = var10;
                                        int var74 = var12;
                                        BlockPos var63 = new BlockPos(var71, var5, var74);
                                        IBlockState var39 = var38.getBlockState(var63);
                                        Block var40 = var39.getBlock();
                                        Block var13 = var40;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 1605728179) {
                                            break label315;
                                        }

                                        var82 = 1778247772 ^ var82;
                                        Block var41 = var13;
                                        Block var64 = Blocks.air;
                                        if (var41 != var64) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 274347344) {
                                                break label318;
                                            }

                                            var82 = 844156716 ^ var82;
                                            Block var42 = var13;
                                            byte var43 = var42 instanceof BlockLiquid;
                                            if (var43 == (811305350 ^ var82)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == -2099491791) {
                                                    var82 = 653235822 ^ var82;
                                                    return (boolean)((byte)(380903400 ^ var82));
                                                }
                                                break label300;
                                            }

                                            var82 = 52196933 ^ var82;
                                            byte var44 = (byte)(860356546 ^ var82);
                                            var9 = var44;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -1707082215) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -1707082215) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != (693729230 ^ var82)
                                                );

                                                int var10000 = 1933715660 ^ var82;
                                                throw new RuntimeException("double");
                                            }

                                            var82 = 1918271353 ^ var82;
                                        } else {
                                            var82 = m724(var82, 1125828112);
                                        }

                                        var12 += 1091666107 ^ var82;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 143394258) {
                                            break label297;
                                        }

                                        var82 = 604010570 ^ var82;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var82) != 64141120) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var80) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var82)) {
                                                case 97870176:
                                                    var82 = m724(var82, 56663050);
                                                    break;
                                                case 680511363:
                                                    var82 = 1724631254 ^ var82;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 517046576) {
                                                break label318;
                                            }

                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var82)) {
                                                    case 60591865:
                                                        var82 ^= 1185710831;
                                                        continue label295;
                                                    case 127139322:
                                                    default:
                                                        break label318;
                                                    case 1154190753:
                                                        continue label295;
                                                    case 1970956218:
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -390591591) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (1363354527 ^ var82)) {
                                    int var98 = 704638875 ^ var82;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 1542141273
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (895964758 ^ var82)) {
                                        var98 = 359495785 ^ var82;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 143394258
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (2077208657 ^ var82)) {
                                            var98 = 65312875 ^ var82;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 733320778
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (1957620116 ^ var82)) {
                                                var98 = 2146748726 ^ var82;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 858272731
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (11616695 ^ var82)) {
                                                    var98 = 775604305 ^ var82;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 97870176
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82)
                                                            == (454144024 ^ var82)) {
                                                        var98 = 1031582740 ^ var82;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == -1937943592
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82)
                                                                == (321395248 ^ var82)) {
                                                            var98 = 1729429176 ^ var82;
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
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -1192137896) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (1639052276 ^ var82)) {
                                int var110 = 276089971 ^ var82;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 791023866
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (1049123832 ^ var82)) {
                                    var110 = 1494094952 ^ var82;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 86691073) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (1064540857 ^ var82)) {
                            int var107 = 1611799645 ^ var82;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == -47711743
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (976709523 ^ var82)) {
                                var107 = 1779904121 ^ var82;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == -2099491791
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (1907797216 ^ var82)) {
                                    var107 = 899387658 ^ var82;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != -805873319) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (2047327157 ^ var82)) {
                    int var114 = 1315501220 ^ var82;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == -1135478605
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (1571768738 ^ var82)) {
                        var114 = 1894867722 ^ var82;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 1605728179
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (199413623 ^ var82)) {
                            var114 = 1129642654 ^ var82;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 2095380147
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (122420141 ^ var82)) {
                                var114 = 1217818976 ^ var82;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 517046576) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (1810350857 ^ var82)) {
                int var95 = 737938060 ^ var82;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 274347344
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (813774590 ^ var82)) {
                    var95 = 23619660 ^ var82;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == -1064186160
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (1198823015 ^ var82)) {
                        var95 = 1041338725 ^ var82;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    public static boolean canPlaceBlockOnSide(ItemStack par0, BlockPos par1, EnumFacing par2) {
        label66: {
            int var21 = 233377929 ^ 158277631 ^ 1760290895;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1668233675) {
                var21 ^= 1588289980;
                ItemStack var3 = par0;
                if (var3 == null) {
                    var21 = m724(var21, 2024331178);
                    return (boolean)((byte)(1248743727 ^ var21));
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1774963671) {
                    var21 ^= 1474229807;
                    ItemStack var9 = par0;
                    Item var10 = var9.getItem();
                    byte var11 = var10 instanceof ItemBlock;
                    if (var11 == (1696100522 ^ var21)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 683902291) {
                            var21 = 796270981 ^ var21;
                            return (boolean)((byte)(1248743727 ^ var21));
                        }
                    } else {
                        label58:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var21)) {
                                case 64962385:
                                    var21 = 1891929258 ^ var21;
                                case 705142324:
                                    break label66;
                                case 1260899270:
                                    break;
                                case 1765798894:
                                default:
                                    break label58;
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1668233675) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1835559272 ^ var21)) {
                    int var10000 = 1514461485 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1774963671
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (554934585 ^ var21)) {
                        var10000 = 772548632 ^ var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1360535552
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1530596587 ^ var21)) {
                            var10000 = 673247554 ^ var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1400015226
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1863671558 ^ var21)) {
                                var10000 = 1845429276 ^ var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 683902291
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1100766318 ^ var21)) {
                                    var10000 = 732419318 ^ var21;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }
        }

        ItemStack var13 = par0;
        Item var14 = var13.getItem();
        ItemBlock var15 = (ItemBlock)var14;
        Minecraft var4 = f852;
        WorldClient var17 = var4.theWorld;
        BlockPos var5 = par1;
        EnumFacing var6 = par2;
        Minecraft var7 = f852;
        EntityPlayerSP var18 = var7.thePlayer;
        ItemStack var8 = par0;
        return var15.canPlaceBlockOnSide(var17, var5, var6, var18, var8);
    }

    public static float getFistBreakTicks(Block par0) {
        int var25;
        label153: {
            var25 = 969194497 ^ 1580726142 ^ 1760290895;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 2026183040) {
                var25 = 2091490277 ^ var25;
                Block var1 = par0;
                float var4 = var1.getBlockHardness();
                float var3 = var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1651915093) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1651915093) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (1027254324 ^ var25));

                    int var39 = 759218231 ^ var25;
                    throw new RuntimeException("double");
                }

                var25 = 744498128 ^ var25;
                float var5 = var3;
                float var2 = 0.0F;
                float var40;
                int var6 = (var40 = var5 - var2) == 0.0F ? 0 : (var40 < 0.0F ? -1 : 1);
                if (var6 < (1607539461 ^ var25)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -24586198) {
                        var25 = 179094153 ^ var25;
                        return Float.MAX_VALUE;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -24586198) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (322574363 ^ var25));

                    int var38 = 507556965 ^ var25;
                    throw new RuntimeException("double");
                }

                var25 = m724(var25, 977409959);
                float var8 = var3;
                float var13 = 0.0F;
                float var41;
                int var9 = (var41 = var8 - var13) == 0.0F ? 0 : (var41 < 0.0F ? -1 : 1);
                if (var9 == (1704135842 ^ var25)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 748184851) {
                        var25 = 1229179502 ^ var25;
                        return 0.0F;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1720071777) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (331873399 ^ var25)) {
                            int var35 = 1454681111 ^ var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 748184851
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1390877494 ^ var25)) {
                                var35 = 937950015 ^ var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -776151990
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (247375172 ^ var25)) {
                                    var35 = 1499198137 ^ var25;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                label145:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                        case 80514538:
                            var25 ^= 395867255;
                        case 1398263305:
                            float var11 = var3;
                            Block var14 = par0;
                            Material var15 = var14.getMaterial();
                            byte var16 = var15.isToolNotRequired();
                            if (var16 == (1913354453 ^ var25)) {
                                var25 = 1032695422 ^ var25;
                                float var42 = 100.0F;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 2083960154) {
                                    var25 = 363941154 ^ var25;
                                    return var11 * var42;
                                }
                                break label153;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1873033557) {
                                var25 ^= 534463725;
                                float var17 = 30.0F;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1854005699) {
                                    var25 = 74202848 ^ var25;

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var25) != 215755838) {
                                            throw null;
                                        }

                                        throw new IllegalAccessException();
                                    } catch (IllegalAccessException var21) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                            case 1306531523:
                                                var25 = m724(var25, 1879577306);
                                                break;
                                            case 1906933520:
                                                var25 = m724(var25, 394346464);
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -845119472) {
                                        var25 = 1132694411 ^ var25;
                                        return var11 * var17;
                                    }
                                    break label153;
                                }
                            }
                            break label145;
                        case 1205809780:
                            break;
                        case 1601875006:
                        default:
                            break label145;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1873033557) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1632746854 ^ var25)) {
                    int var10000 = 947653051 ^ var25;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 2026183040
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1211311647 ^ var25)) {
                        var10000 = 708692216 ^ var25;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1410413470
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (995523587 ^ var25)) {
                            var10000 = 1616280557 ^ var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1854005699
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1264407056 ^ var25)) {
                                var10000 = 969098385 ^ var25;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 2083960154) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (559884282 ^ var25)) {
                int var33 = 1935829164 ^ var25;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -845119472
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (692752640 ^ var25)) {
                    var33 = 512465105 ^ var25;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    public static boolean hasAirNeighbor(BlockPos par0, BlockPos... par1) {
        int var49 = 1323056249 ^ 1841702912 ^ 1760290895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1603264946) {
            var49 = 1841932477 ^ var49;
            EnumFacing[] var2 = EnumFacing.values();
            EnumFacing[] var4 = var2;
            EnumFacing[] var14 = var4;
            int var15 = var14.length;
            int var5 = var15;
            byte var16 = (byte)(641225867 ^ var49);
            int var6 = var16;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 834839641) {
                var49 = 798667052 ^ var49;

                while (true) {
                    int var17 = var6;
                    int var3 = var5;
                    if (var17 >= var3) {
                        var49 = 1538847456 ^ var49;
                        return (boolean)((byte)(1377441607 ^ var49));
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1293364536) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1293364536) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (91935527 ^ var49));

                        int var90 = 1226348091 ^ var49;
                        throw new IOException("double");
                    }

                    label478: {
                        label410: {
                            label473: {
                                label444: {
                                    var49 = 1533961219 ^ var49;
                                    EnumFacing[] var18 = var4;
                                    int var40 = var6;
                                    EnumFacing var19 = var18[var40];
                                    EnumFacing var7 = var19;
                                    label355:
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1771827934) {
                                        var49 ^= 1150048269;
                                        BlockPos var20 = par0;
                                        EnumFacing var41 = var7;
                                        BlockPos var21 = var20.offset(var41);
                                        BlockPos var8 = var21;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1308177080) {
                                            break label444;
                                        }

                                        var49 = 1038315106 ^ var49;
                                        Minecraft var22 = f852;
                                        WorldClient var23 = var22.theWorld;
                                        BlockPos var42 = var8;
                                        IBlockState var24 = var23.getBlockState(var42);
                                        Block var25 = var24.getBlock();
                                        Block var43 = Blocks.air;
                                        if (var25 != var43) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1562230361) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1562230361) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (1584466044 ^ var49)
                                                );

                                                int var88 = 1736201316 ^ var49;
                                                throw new IllegalAccessException("double");
                                            }

                                            var49 = 2002041429 ^ var49;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -407343886) {
                                                break label355;
                                            }

                                            label342:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                                    case 69138069:
                                                        var49 ^= 425166701;
                                                    case 1592555214:
                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var49) != 115820694) {
                                                                throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                        } catch (IllegalAccessException var51) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var49)) {
                                                                case -936475094:
                                                                    var49 = m724(var49, 1661039458);
                                                                    break;
                                                                case 755259290:
                                                                    var49 = 2141464916 ^ var49;
                                                                    break;
                                                                default:
                                                                    throw new IllegalAccessException("Error in hash");
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -802874055) {
                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                            != -1179843934
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                        == (1823027663 ^ var49)) {
                                                                        int var75 = 45537727 ^ var49;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                                == -802874055
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                                == (1073438775 ^ var49)) {
                                                                            var75 = 1182529105 ^ var49;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                                    == 457273713
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var49
                                                                                    )
                                                                                    == (1344038857 ^ var49)) {
                                                                                var75 = 1407886532 ^ var49;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var49
                                                                                        )
                                                                                        == -1363054335
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var49
                                                                                        )
                                                                                        == (18274549 ^ var49)) {
                                                                                    var75 = 317785556 ^ var49;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var49
                                                                                            )
                                                                                            == 755259290
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var49
                                                                                            )
                                                                                            == (1511041222 ^ var49)) {
                                                                                        var75 = 1436523443 ^ var49;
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

                                                            var49 = m724(var49, 181863649);
                                                            break label342;
                                                        }
                                                    case 1398166013:
                                                    default:
                                                        break label478;
                                                    case 1419379019:
                                                }
                                            }
                                        } else {
                                            var49 = m724(var49, 146087316);
                                            byte var26 = (byte)(588687967 ^ var49);
                                            byte var9 = var26;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 414536441) {
                                                break label473;
                                            }

                                            var49 ^= 1331110720;
                                            BlockPos[] var27 = par1;
                                            BlockPos[] var10 = var27;
                                            BlockPos[] var28 = var10;
                                            int var29 = var28.length;
                                            int var11 = var29;
                                            byte var30 = (byte)(1816234271 ^ var49);
                                            int var12 = var30;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1644972283) {
                                                break label355;
                                            }

                                            var49 ^= 146255717;

                                            label404:
                                            while (true) {
                                                int var31 = var12;
                                                int var44 = var11;
                                                if (var31 < var44) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 665924563) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 665924563
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                != (359966609 ^ var49)
                                                        );

                                                        int var67 = 454563572 ^ var49;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var49 ^= 340558008;
                                                    BlockPos[] var32 = var10;
                                                    int var45 = var12;
                                                    BlockPos var33 = var32[var45];
                                                    BlockPos var13 = var33;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -2049624557) {
                                                        break label410;
                                                    }

                                                    var49 ^= 922096748;
                                                    BlockPos var34 = var8;
                                                    BlockPos var46 = var13;
                                                    byte var35 = var34.equals(var46);
                                                    if (var35 == (1179431598 ^ var49)) {
                                                        var49 ^= 1260406355;
                                                        var12 += 225244412 ^ var49;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1801955304) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                        != 1801955304
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                    != (766459101 ^ var49)
                                                            );

                                                            int var66 = 67389154 ^ var49;
                                                            throw new RuntimeException("double");
                                                        }

                                                        label370:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                                                case 167974854:
                                                                    var49 ^= 1218147694;
                                                                    break label370;
                                                                case 302170165:
                                                                default:
                                                                    break label355;
                                                                case 352534098:
                                                                    break label370;
                                                                case 984606879:
                                                            }
                                                        }

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var49) != 126865147) {
                                                                throw null;
                                                            }

                                                            throw new IllegalAccessException();
                                                        } catch (IllegalAccessException var53) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var49)) {
                                                                case 96575721:
                                                                    var49 = m724(var49, 1622941374);
                                                                    break;
                                                                case 800853146:
                                                                    var49 ^= 99855152;
                                                                    break;
                                                                default:
                                                                    throw new IOException("Error in hash");
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 2184474) {
                                                                break label478;
                                                            }

                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                                                    case 201872031:
                                                                        var49 ^= 619842777;
                                                                        continue label404;
                                                                    case 265308270:
                                                                    default:
                                                                        break label444;
                                                                    case 373452641:
                                                                        continue label404;
                                                                    case 1314982705:
                                                                }
                                                            }
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 845518194) {
                                                        break label355;
                                                    }

                                                    var49 ^= 1880149119;
                                                    byte var36 = (byte)(912031440 ^ var49);
                                                    var9 = var36;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1293683063) {
                                                        break label355;
                                                    }

                                                    label399:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                                            case 156435432:
                                                                var49 ^= 213693060;
                                                                break label399;
                                                            case 847780023:
                                                                break;
                                                            case 1234550523:
                                                            default:
                                                                break label473;
                                                            case 1768627441:
                                                                break label399;
                                                        }
                                                    }

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var49) != 34844932) {
                                                            throw null;
                                                        }

                                                        throw new RuntimeException();
                                                    } catch (RuntimeException var52) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var49)) {
                                                            case -1363054335:
                                                                var49 = 92828066 ^ var49;
                                                                break;
                                                            case -687447383:
                                                                var49 = 179344343 ^ var49;
                                                                break;
                                                            default:
                                                                throw new RuntimeException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -2105345007) {
                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                        != -2105345007
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                    == (276608902 ^ var49)) {
                                                                    int var64 = 363324136 ^ var49;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                            == -936475094
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                            == (771514493 ^ var49)) {
                                                                        var64 = 1625932599 ^ var49;
                                                                        throw new IOException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        var49 = m724(var49, 1787350458);
                                                    }
                                                } else {
                                                    label332:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                                            case 60591738:
                                                                var49 ^= 1043248194;
                                                            case 622279613:
                                                                break label332;
                                                            case 955062465:
                                                            default:
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                            != 96575721
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                        != (1543118055 ^ var49)
                                                                );

                                                                int var68 = 359166875 ^ var49;
                                                                throw new RuntimeException("double");
                                                            case 2070283425:
                                                        }
                                                    }
                                                }

                                                byte var37 = var9;
                                                if (var37 == (1524142648 ^ var49)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -691760702) {
                                                        var49 = 233648748 ^ var49;
                                                        return (boolean)((byte)(1463132245 ^ var49));
                                                    }
                                                    break label410;
                                                }

                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                                        case 246164:
                                                            var49 ^= 1779119486;
                                                            break label404;
                                                        case 604091691:
                                                            break;
                                                        case 940712172:
                                                        default:
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                        != -1865369030
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                    != (1571746458 ^ var49)
                                                            );

                                                            int var69 = 281195719 ^ var49;
                                                            throw new IOException("double");
                                                        case 1979635186:
                                                            break label404;
                                                    }
                                                }
                                            }
                                        }

                                        var6 += 819177287 ^ var49;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -2036516303) {
                                            break label473;
                                        }

                                        var49 = m724(var49, 331057512);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var49) != 77199889) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var50) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var49)) {
                                                case -794162264:
                                                    var49 = 163388834 ^ var49;
                                                    break;
                                                case 457273713:
                                                    var49 = 817918713 ^ var49;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1656559944) {
                                                var49 = 436910448 ^ var49;
                                                continue;
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1644972283) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1242666451 ^ var49)) {
                                            int var80 = 465457744 ^ var49;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1656559944
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (747131086 ^ var49)) {
                                                var80 = 1808049368 ^ var49;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -407343886
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1470915856 ^ var49)
                                                    )
                                                 {
                                                    var80 = 542084385 ^ var49;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1771827934
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                            == (1677559652 ^ var49)) {
                                                        var80 = 1648551487 ^ var49;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -687447383
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                == (132144690 ^ var49)) {
                                                            var80 = 1987617096 ^ var49;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 845518194
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                    == (1163334384 ^ var49)) {
                                                                var80 = 1124996652 ^ var49;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                        == -1293683063
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                        == (1055853219 ^ var49)) {
                                                                    var80 = 1134208412 ^ var49;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                            == 800853146
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                                            == (959823028 ^ var49)) {
                                                                        var80 = 1992119961 ^ var49;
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

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1308177080) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (687215583 ^ var49));

                                int var89 = 316706582 ^ var49;
                                throw new RuntimeException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -2036516303) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (890463849 ^ var49)) {
                                    int var73 = 657695603 ^ var49;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 414536441
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (309076768 ^ var49)) {
                                        var73 = 542588029 ^ var49;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -2049624557) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (732752299 ^ var49)) {
                                int var70 = 981043593 ^ var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -691760702
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (873308782 ^ var49)) {
                                    var70 = 192081052 ^ var49;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 2184474) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (110299096 ^ var49));

                    int var72 = 234013357 ^ var49;
                    throw new IOException("double");
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 834839641) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (1016052520 ^ var49));

                int var63 = 28297501 ^ var49;
                throw new IllegalAccessException("double");
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1603264946) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (430710052 ^ var49));

            int var10000 = 2120451909 ^ var49;
            throw new RuntimeException("double");
        }
    }

    public static double dist2PointAABB(Vec3 par0, BlockPos par1) {
        int var109 = 516282161 ^ 1592535659 ^ 1760290895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 1175496873) {
            var109 = 571224672 ^ var109;
            BlockPos var2 = par1;
            int var18 = var2.getX();
            double var19 = var18;
            BlockPos var3 = par1;
            int var58 = var3.getX();
            byte var4 = (byte)(181282676 ^ var109);
            int var59 = var58 + var4;
            double var60 = var59;
            Vec3 var5 = par0;
            double var96 = var5.xCoord;
            double var62 = Math.min(var60, var96);
            double var21 = Math.max(var19, var62);
            double var6 = var21;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != 1450261416) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != 1450261416) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != (256527770 ^ var109));

                int var119 = 2107963719 ^ var109;
                throw new IOException("double");
            }

            var109 = 1722082552 ^ var109;
            BlockPos var23 = par1;
            int var24 = var23.getY();
            double var25 = var24;
            BlockPos var64 = par1;
            int var65 = var64.getY();
            byte var94 = (byte)(1818936204 ^ var109);
            int var66 = var65 + var94;
            double var67 = var66;
            Vec3 var98 = par0;
            double var99 = var98.yCoord;
            double var69 = Math.min(var67, var99);
            double var27 = Math.max(var25, var69);
            double var8 = var27;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != 1666587755) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != 1666587755) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != (1216608896 ^ var109));

                int var118 = 892591065 ^ var109;
                throw new IllegalAccessException("double");
            }

            var109 = 1811437088 ^ var109;
            BlockPos var29 = par1;
            int var30 = var29.getZ();
            double var31 = var30;
            BlockPos var71 = par1;
            int var72 = var71.getZ();
            byte var95 = (byte)(127047084 ^ var109);
            int var73 = var72 + var95;
            double var74 = var73;
            Vec3 var101 = par0;
            double var102 = var101.zCoord;
            double var76 = Math.min(var74, var102);
            double var33 = Math.max(var31, var76);
            double var10 = var33;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 1016376680) {
                var109 = 456900455 ^ var109;
                Vec3 var35 = par0;
                double var36 = var35.xCoord;
                double var78 = var6;
                double var38 = var36 - var78;
                double var12 = var38;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -448178608) {
                    var109 ^= 2088085278;
                    Vec3 var40 = par0;
                    double var41 = var40.yCoord;
                    double var80 = var8;
                    double var43 = var41 - var80;
                    double var14 = var43;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 115633827) {
                        var109 ^= 1584168241;
                        Vec3 var45 = par0;
                        double var46 = var45.zCoord;
                        double var82 = var10;
                        double var48 = var46 - var82;
                        double var16 = var48;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -175667415) {
                            var109 = 59678225 ^ var109;
                            double var50 = var12;
                            double var84 = var12;
                            double var52 = var50 * var84;
                            double var86 = var14;
                            double var104 = var14;
                            double var88 = var86 * var104;
                            double var54 = var52 + var88;
                            double var90 = var16;
                            double var106 = var16;
                            double var92 = var90 * var106;
                            return var54 + var92;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != 115633827) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1026406008 ^ var109)) {
                        int var115 = 1644777154 ^ var109;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -175667415
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1544115982 ^ var109)) {
                            var115 = 133738308 ^ var109;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == -448178608
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1908861545 ^ var109)) {
                                var115 = 953759692 ^ var109;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) != 1016376680) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1624677160 ^ var109)) {
                int var10000 = 322207617 ^ var109;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == 1175496873
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var109) == (1718600557 ^ var109)) {
                    var10000 = 1245003498 ^ var109;
                    throw new IOException("double");
                }
            }
        }
    }

    public static Vec3 getLookVec(float par0, float par1) {
        int var41 = 487685293 ^ 792612494 ^ 1760290895;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -702098590) {
            var41 = 2128920521 ^ var41;
            float var2 = par0;
            float var3 = (float) (Math.PI / 180.0);
            float var13 = var2 * var3;
            float var27 = (float) Math.PI;
            float var14 = var13 - var27;
            float var15 = MathHelper.cos(var14);
            float var9 = var15;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 553856297) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 553856297) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != (911206876 ^ var41));

                int var47 = 134278872 ^ var41;
                throw new RuntimeException("double");
            }

            var41 = 405977741 ^ var41;
            float var16 = par0;
            float var28 = (float) (Math.PI / 180.0);
            float var17 = var16 * var28;
            float var29 = (float) Math.PI;
            float var18 = var17 - var29;
            float var19 = MathHelper.sin(var18);
            float var10 = var19;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -526976703) {
                var41 ^= 284383708;
                float var20 = par1;
                float var30 = (float) (Math.PI / 180.0);
                float var21 = var20 * var30;
                float var22 = MathHelper.cos(var21);
                float var11 = var22;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1728853921) {
                    var41 ^= 581114557;
                    float var23 = par1;
                    float var31 = (float) (Math.PI / 180.0);
                    float var24 = var23 * var31;
                    float var25 = MathHelper.sin(var24);
                    float var12 = var25;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1913971272) {
                        var41 = 1523814587 ^ var41;
                        float var4 = var10;
                        float var5 = var11;
                        float var32 = var4 * var5;
                        double var33 = var32;
                        float var6 = var12;
                        double var35 = var6;
                        float var7 = var9;
                        float var8 = var11;
                        float var37 = var7 * var8;
                        double var38 = var37;
                        return new Vec3(var33, var35, var38);
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) != 1913971272) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (1150260908 ^ var41)) {
                int var10000 = 594429693 ^ var41;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -702098590
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (2044771528 ^ var41)) {
                    var10000 = 686188273 ^ var41;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == 1728853921
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (771756818 ^ var41)) {
                        var10000 = 1346775088 ^ var41;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == -526976703
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var41) == (368172075 ^ var41)) {
                            var10000 = 210927962 ^ var41;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    public static MovingObjectPosition rayTraceBlock(float par0, float par1, double par2) {
        int var54;
        label100: {
            var54 = 309571241 ^ 2015141680 ^ 1760290895;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 338087600) {
                var54 = 1090150867 ^ var54;
                Minecraft var4 = f852;
                EntityPlayerSP var18 = var4.thePlayer;
                float var5 = 1.0F;
                Vec3 var19 = var18.getPositionEyes(var5);
                Vec3 var14 = var19;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 334872618) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 334872618) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (918457836 ^ var54));

                    int var67 = 2018607213 ^ var54;
                    throw new IllegalAccessException("double");
                }

                var54 = 1670893404 ^ var54;
                float var20 = par0;
                float var32 = par1;
                Vec3 var21 = getLookVec(var20, var32);
                Vec3 var15 = var21;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 256621257) {
                    break label100;
                }

                var54 = 1490192702 ^ var54;
                Vec3 var22 = var14;
                Vec3 var33 = var15;
                double var34 = var33.xCoord;
                double var7 = par2;
                double var36 = var34 * var7;
                Vec3 var40 = var15;
                double var41 = var40.yCoord;
                double var10 = par2;
                double var43 = var41 * var10;
                Vec3 var46 = var15;
                double var47 = var46.zCoord;
                double var12 = par2;
                double var49 = var47 * var12;
                Vec3 var23 = var22.addVector(var36, var43, var49);
                Vec3 var16 = var23;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -908070085) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -908070085) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (168608861 ^ var54));

                    int var65 = 137446603 ^ var54;
                    throw new IllegalAccessException("double");
                }

                var54 = 1881731199 ^ var54;
                Minecraft var24 = f852;
                WorldClient var25 = var24.theWorld;
                Vec3 var38 = var14;
                Vec3 var6 = var16;
                byte var45 = (byte)(152243736 ^ var54);
                byte var9 = (byte)(152243737 ^ var54);
                byte var51 = (byte)(152243736 ^ var54);
                MovingObjectPosition var26 = var25.rayTraceBlocks(
                    var38, var6, (boolean)var45, (boolean)var9, (boolean)var51
                );
                MovingObjectPosition var17 = var26;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1217949888) {
                    var54 ^= 681476334;
                    MovingObjectPosition var27 = var17;
                    if (var27 == null) {
                        var54 = 1190175754 ^ var54;
                        return null;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 208435121) {
                        var54 ^= 35701130;
                        MovingObjectPosition var28 = var17;
                        MovingObjectPosition.MovingObjectType var29 = var28.typeOfHit;
                        MovingObjectPosition.MovingObjectType var39 = MovingObjectPosition.MovingObjectType.BLOCK;
                        if (var29 == var39) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var54)) {
                                    case 85977517:
                                        var54 = 1202813933 ^ var54;
                                        return var17;
                                    case 592720644:
                                    default:
                                        break label100;
                                    case 1407296101:
                                        break;
                                    case 1958612061:
                                        return var17;
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 493517793) {
                            var54 = 1154508160 ^ var54;
                            return null;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1217949888) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (2095149620 ^ var54)) {
                    int var10000 = 1043814738 ^ var54;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 208435121
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1722249820 ^ var54)) {
                        var10000 = 1200231850 ^ var54;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 493517793
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (722869257 ^ var54)) {
                            var10000 = 975426126 ^ var54;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1005148131
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1291500142 ^ var54)) {
                                var10000 = 213287326 ^ var54;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 551658635
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (752852654 ^ var54)) {
                                    var10000 = 1657346342 ^ var54;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 338087600
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (745260916 ^ var54)) {
                                        var10000 = 1872246479 ^ var54;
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
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 256621257) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (216298547 ^ var54));

        int var66 = 1317923234 ^ var54;
        throw new IllegalAccessException("double");
    }

    static {
        f857[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f857[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f857[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f857[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f857[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f857[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f857[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f857[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f857[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f857[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f857[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f857[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f857[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var82 = 346553081 ^ 1797840000 ^ Integer.parseInt("973133049");
        int var79 = new Random(3659258137838867138L).nextInt();
        f855 = 898257169 ^ var79;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 746558466) {
            var82 = 1335828524 ^ var82;
            Minecraft var0 = Minecraft.getMinecraft();
            f852 = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 1350997344) {
                var82 ^= 1257497402;
                byte var3 = (byte)(1088631180 ^ var82);
                Class[] var4 = new Class[var3];
                byte var1 = (byte)(1088631190 ^ var82);
                Class<BlockStairs> var2 = BlockStairs.class;
                var4[var1] = var2;
                byte var7 = (byte)(1088631191 ^ var82);
                Class<BlockSlab> var42 = BlockSlab.class;
                var4[var7] = var42;
                byte var8 = (byte)(1088631188 ^ var82);
                Class<BlockEndPortalFrame> var43 = BlockEndPortalFrame.class;
                var4[var8] = var43;
                byte var9 = (byte)(1088631189 ^ var82);
                Class<BlockEndPortal> var44 = BlockEndPortal.class;
                var4[var9] = var44;
                byte var10 = (byte)(1088631186 ^ var82);
                Class<BlockVine> var45 = BlockVine.class;
                var4[var10] = var45;
                byte var11 = (byte)(1088631187 ^ var82);
                Class<BlockPumpkin> var46 = BlockPumpkin.class;
                var4[var11] = var46;
                byte var12 = (byte)(1088631184 ^ var82);
                Class<BlockCactus> var47 = BlockCactus.class;
                var4[var12] = var47;
                byte var13 = (byte)(1088631185 ^ var82);
                Class<BlockBush> var48 = BlockBush.class;
                var4[var13] = var48;
                byte var14 = (byte)(1088631198 ^ var82);
                Class<BlockFalling> var49 = BlockFalling.class;
                var4[var14] = var49;
                byte var15 = (byte)(1088631199 ^ var82);
                Class<BlockWeb> var50 = BlockWeb.class;
                var4[var15] = var50;
                byte var16 = (byte)(1088631196 ^ var82);
                Class<BlockPane> var51 = BlockPane.class;
                var4[var16] = var51;
                byte var17 = (byte)(1088631197 ^ var82);
                Class<BlockCarpet> var52 = BlockCarpet.class;
                var4[var17] = var52;
                byte var18 = (byte)(1088631194 ^ var82);
                Class<BlockSnow> var53 = BlockSnow.class;
                var4[var18] = var53;
                byte var19 = (byte)(1088631195 ^ var82);
                Class<BlockFence> var54 = BlockFence.class;
                var4[var19] = var54;
                byte var20 = (byte)(1088631192 ^ var82);
                Class<BlockFenceGate> var55 = BlockFenceGate.class;
                var4[var20] = var55;
                byte var21 = (byte)(1088631193 ^ var82);
                Class<BlockWall> var56 = BlockWall.class;
                var4[var21] = var56;
                byte var22 = (byte)(1088631174 ^ var82);
                Class<BlockLadder> var57 = BlockLadder.class;
                var4[var22] = var57;
                byte var23 = (byte)(1088631175 ^ var82);
                Class<BlockTorch> var58 = BlockTorch.class;
                var4[var23] = var58;
                byte var24 = (byte)(1088631172 ^ var82);
                Class<BlockRedstoneWire> var59 = BlockRedstoneWire.class;
                var4[var24] = var59;
                byte var25 = (byte)(1088631173 ^ var82);
                Class<BlockRedstoneDiode> var60 = BlockRedstoneDiode.class;
                var4[var25] = var60;
                byte var26 = (byte)(1088631170 ^ var82);
                Class<BlockBasePressurePlate> var61 = BlockBasePressurePlate.class;
                var4[var26] = var61;
                byte var27 = (byte)(1088631171 ^ var82);
                Class<BlockTripWire> var62 = BlockTripWire.class;
                var4[var27] = var62;
                byte var28 = (byte)(1088631168 ^ var82);
                Class<BlockTripWireHook> var63 = BlockTripWireHook.class;
                var4[var28] = var63;
                byte var29 = (byte)(1088631169 ^ var82);
                Class<BlockRailBase> var64 = BlockRailBase.class;
                var4[var29] = var64;
                byte var30 = (byte)(1088631182 ^ var82);
                Class<BlockSlime> var65 = BlockSlime.class;
                var4[var30] = var65;
                byte var31 = (byte)(1088631183 ^ var82);
                Class<BlockTNT> var66 = BlockTNT.class;
                var4[var31] = var66;
                f853 = var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 119114930) {
                    var82 = 1578139987 ^ var82;
                    byte var5 = (byte)(519286991 ^ var82);
                    Class[] var6 = new Class[var5];
                    byte var32 = (byte)(519286981 ^ var82);
                    Class<BlockContainer> var67 = BlockContainer.class;
                    var6[var32] = var67;
                    byte var33 = (byte)(519286980 ^ var82);
                    Class<BlockWorkbench> var68 = BlockWorkbench.class;
                    var6[var33] = var68;
                    byte var34 = (byte)(519286983 ^ var82);
                    Class<BlockAnvil> var69 = BlockAnvil.class;
                    var6[var34] = var69;
                    byte var35 = (byte)(519286982 ^ var82);
                    Class<BlockBed> var70 = BlockBed.class;
                    var6[var35] = var70;
                    byte var36 = (byte)(519286977 ^ var82);
                    Class<BlockTrapDoor> var71 = BlockTrapDoor.class;
                    var6[var36] = var71;
                    byte var37 = (byte)(519286976 ^ var82);
                    Class<BlockFenceGate> var72 = BlockFenceGate.class;
                    var6[var37] = var72;
                    byte var38 = (byte)(519286979 ^ var82);
                    Class<BlockFence> var73 = BlockFence.class;
                    var6[var38] = var73;
                    byte var39 = (byte)(519286978 ^ var82);
                    Class<BlockButton> var74 = BlockButton.class;
                    var6[var39] = var74;
                    byte var40 = (byte)(519286989 ^ var82);
                    Class<BlockLever> var75 = BlockLever.class;
                    var6[var40] = var75;
                    byte var41 = (byte)(519286988 ^ var82);
                    Class<BlockJukebox> var76 = BlockJukebox.class;
                    var6[var41] = var76;
                    f854 = var6;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 1350997344) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (530085762 ^ var82)) {
                    int var85 = 57098341 ^ var82;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == 119114930
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (757285435 ^ var82)) {
                        var85 = 1335957404 ^ var82;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == -140671448
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) == (2043631926 ^ var82)) {
                            var85 = 1740932386 ^ var82;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != 746558466) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var82) != (2123050888 ^ var82));

            int var10000 = 1049350321 ^ var82;
            throw new RuntimeException("double");
        }
    }

    public static String adslsgnjdd(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m723() {
        return new byte[]{
            114,
            59,
            119,
            94,
            81,
            52,
            55,
            106,
            123,
            90,
            78,
            74,
            61,
            43,
            89,
            64,
            77,
            38,
            115,
            3,
            66,
            35,
            7,
            80,
            66,
            123,
            103,
            65,
            56,
            59,
            104,
            19,
            20,
            121,
            60,
            11,
            9,
            125,
            100,
            19,
            13,
            51,
            104,
            81,
            42,
            28,
            118,
            112,
            127,
            122,
            124,
            68,
            12,
            47,
            84,
            98,
            9,
            33,
            52,
            52,
            86,
            105,
            97,
            55,
            111,
            118,
            62,
            25,
            98,
            21,
            40,
            72,
            7,
            17,
            56,
            113,
            54,
            74,
            100,
            123,
            99,
            46,
            59,
            94,
            83,
            90,
            82,
            4,
            2,
            116,
            23,
            97,
            34,
            64,
            94,
            1,
            15,
            88,
            87,
            43,
            32,
            43,
            92,
            103,
            17,
            125,
            6,
            89,
            37,
            94,
            103,
            57,
            11,
            106,
            4,
            5,
            23,
            103,
            98,
            123,
            2,
            93,
            127
        };
    }

    private static int m724(int par0, int par1) {
        return par1 ^ par0;
    }
}
