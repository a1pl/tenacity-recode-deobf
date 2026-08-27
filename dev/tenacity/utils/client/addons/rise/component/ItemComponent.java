package dev.tenacity.utils.client.addons.rise.component;

import dev.tenacity.utils.player.ScaffoldUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockBeacon;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockEnchantmentTable;
import net.minecraft.block.BlockFurnace;
import net.minecraft.block.BlockHopper;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class ItemComponent {
    private static final Minecraft f523;
    private static final ArrayList<Integer> f524;
    private static int f525;
    private transient int f526;
    private static String f527 = ByteBuffer.wrap(m370()).asCharBuffer().toString();
    private static String[] f528 = new String[15];

    public ItemComponent() {
        super();
        int var4 = 739911166 ^ 1675415348;
        
        
        var4 = 715014510 ^ var4;
        var4 = 502343320 ^ 841149756 ^ Integer.parseInt("1250648064");
        this.f526 = 2008216497 ^ f525;
        var4 = m371(var4, 1955598453);
    }

    public static boolean isNotSpecialItem(ItemStack par0) {
        int var38 = 1482548071 ^ 1005203600 ^ 788555606;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1706927370) {
            var38 ^= 1093002306;
            ItemStack var1 = par0;
            if (var1 != null) {
                label335: {
                    label334: {
                        label370: {
                            label371: {
                                label354: {
                                    var38 = m371(var38, 1961809421);
                                    ItemStack var5 = par0;
                                    Item var6 = var5.getItem();
                                    Item var3 = var6;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -874236045) {
                                        var38 ^= 2111052708;
                                        Item var7 = var3;
                                        byte var8 = (byte)((var7 instanceof ItemBlock) ? 1 : 0);
                                        if (var8 != (78159178 ^ var38)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 625273424) {
                                                break label370;
                                            }

                                            var38 = 1739154409 ^ var38;
                                            Item var26 = var3;
                                            ItemBlock var27 = (ItemBlock)var26;
                                            byte var28 = (byte)((isContainerBlock(var27)) ? 1 : 0);
                                            if (var28 != (1661075107 ^ var38)) {
                                                var38 = 1733573270 ^ var38;
                                                byte var80 = (byte)(72729653 ^ var38);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 581837224) {
                                                    var38 = 226917446 ^ var38;
                                                    return (var80 != 0);
                                                }
                                                break label334;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 403698971) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1318962072) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                        == (1132171684 ^ var38)) {
                                                        int var71 = 1408698071 ^ var38;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 403698971
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                == (675008597 ^ var38)) {
                                                            var71 = 2132248119 ^ var38;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 753049730
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                    == (708546951 ^ var38)) {
                                                                var71 = 2062717198 ^ var38;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            var38 = 247882796 ^ var38;
                                            byte var29 = (byte)(1841797774 ^ var38);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1849480315) {
                                                break label335;
                                            }

                                            var38 = 1071826106 ^ var38;

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var38) != 254293155) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var40) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var38)) {
                                                    case -1859456598:
                                                        var38 = 1097991831 ^ var38;
                                                        break;
                                                    case 1584189626:
                                                        var38 = 1486537397 ^ var38;
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1699035888) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                                                        case 91826414:
                                                            var38 = 444915921 ^ var38;
                                                            return (var29 != 0);
                                                        case 1041568258:
                                                            return (var29 != 0);
                                                        case 1167538079:
                                                        default:
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                        != -1912339087
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                    != (1344018927 ^ var38)
                                                            );

                                                            int var68 = 2004946003 ^ var38;
                                                            throw new RuntimeException("double");
                                                        case 1899132080:
                                                    }
                                                }
                                            }
                                            break label354;
                                        }

                                        var38 = m371(var38, 269808330);
                                        Item var9 = var3;
                                        byte var10 = (byte)((var9 instanceof ItemPotion) ? 1 : 0);
                                        if (var10 != (347893632 ^ var38)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1511818240) {
                                                break label334;
                                            }

                                            var38 ^= 1856190575;
                                            Item var11 = var3;
                                            ItemPotion var12 = (ItemPotion)var11;
                                            ItemStack var2 = par0;
                                            List var13 = var12.getEffects(var2);
                                            Stream var14 = var13.stream();
                                            Function var30 = PotionEffect::getPotionID;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -788873349) {
                                                var38 = 639836552 ^ var38;
                                                Stream var15 = var14.map(var30);
                                                ArrayList var31 = f524;
                                                Class var35 = var31.getClass();
                                                Predicate var32 = var31::contains;
                                                boolean var16 = var15.noneMatch(var32);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -505171142) {
                                                    var38 = 2029661820 ^ var38;
                                                    return var16;
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -505171142) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (294733420 ^ var38)
                                                        )
                                                     {
                                                        int var65 = 754776519 ^ var38;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 50913113
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                == (186761262 ^ var38)) {
                                                            var65 = 1665013894 ^ var38;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            label353: {
                                                var38 = 1701086902 ^ var38;
                                                Item var17 = var3;
                                                byte var18 = (byte)((var17 instanceof ItemEnderPearl) ? 1 : 0);
                                                if (var18 != (1910040886 ^ var38)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1899542093) {
                                                        var38 = 1137338561 ^ var38;
                                                        return (((byte)(840073719 ^ var38)) != 0);
                                                    }
                                                    break label335;
                                                }

                                                var38 = 1083972074 ^ var38;
                                                Item var19 = var3;
                                                byte var20 = (byte)((var19 instanceof ItemFood) ? 1 : 0);
                                                if (var20 != (826601692 ^ var38)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1977121055) {
                                                        break label353;
                                                    }

                                                    var38 ^= 593960722;
                                                    Item var21 = var3;
                                                    Item var33 = Items.spider_eye;
                                                    if (var21 != var33) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1860206992) {
                                                            var38 = 1430225559 ^ var38;
                                                            return (((byte)(1193045337 ^ var38)) != 0);
                                                        }
                                                        break label371;
                                                    }

                                                    var38 ^= 1721167813;
                                                } else {
                                                    label319:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                                                            case 259367918:
                                                                var38 ^= 1173483735;
                                                                break label319;
                                                            case 617991232:
                                                                break;
                                                            case 935933762:
                                                            default:
                                                                break label354;
                                                            case 1108992552:
                                                                break label319;
                                                        }
                                                    }
                                                }

                                                Item var22 = var3;
                                                Item var34 = Items.nether_star;
                                                if (var22 != var34) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1515716517) {
                                                        var38 = 1464751702 ^ var38;
                                                        byte var79 = (byte)(603674204 ^ var38);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 534426345) {
                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                        != 534426345
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                    == (529943211 ^ var38)) {
                                                                    int var59 = 907505342 ^ var38;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                            == 1584189626
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                            == (587074799 ^ var38)) {
                                                                        var59 = 2071949236 ^ var38;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        label274:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                                                                case 95868079:
                                                                    var38 ^= 305911539;
                                                                case 1249098759:
                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)
                                                                            != 6604945) {
                                                                            throw null;
                                                                        }

                                                                        throw new RuntimeException();
                                                                    } catch (RuntimeException var39) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var38)) {
                                                                            case -1912339087:
                                                                                var38 ^= 880733102;
                                                                                break;
                                                                            case 753049730:
                                                                                var38 = m371(var38, 1075986192);
                                                                                break;
                                                                            default:
                                                                                throw new RuntimeException(
                                                                                    "Error in hash"
                                                                                );
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                        == 770922496) {
                                                                        var38 = m371(var38, 1445020055);
                                                                        return (var79 != 0);
                                                                    }
                                                                    break label274;
                                                                case 556198720:
                                                                    break;
                                                                case 1568432796:
                                                                default:
                                                                    break label274;
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 770922496
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                == (1048290859 ^ var38)) {
                                                                int var57 = 2052324748 ^ var38;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                        == 640860377
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                                        == (657323649 ^ var38)) {
                                                                    var57 = 112097339 ^ var38;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                    break label334;
                                                }

                                                label309:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                                                        case 35570848:
                                                            var38 ^= 1578593508;
                                                        case 210138014:
                                                            break label309;
                                                        case 343763100:
                                                        default:
                                                            break label371;
                                                        case 1802968587:
                                                    }
                                                }

                                                byte var23 = (byte)(715287791 ^ var38);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1427335033) {
                                                    var38 = 2034058872 ^ var38;
                                                    return (var23 != 0);
                                                }
                                                break label370;
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -788873349) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (190027306 ^ var38)) {
                                            int var61 = 506293200 ^ var38;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -874236045
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (666472400 ^ var38)) {
                                                var61 = 438776956 ^ var38;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 954428106
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1685433038 ^ var38)
                                                    )
                                                 {
                                                    var61 = 533271163 ^ var38;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1977121055
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38)
                                                            == (360101147 ^ var38)) {
                                                        var61 = 599947447 ^ var38;
                                                        throw new RuntimeException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1699035888) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (1551378283 ^ var38));

                                int var67 = 72696918 ^ var38;
                                throw new IllegalAccessException("double");
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1860206992) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != (608489342 ^ var38));

                            int var56 = 901078814 ^ var38;
                            throw new RuntimeException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 625273424) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1346415234 ^ var38)) {
                                int var77 = 1628681334 ^ var38;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1427335033
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1944540986 ^ var38)) {
                                    var77 = 1975918029 ^ var38;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1515716517) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1180247098 ^ var38)) {
                            int var74 = 1799897111 ^ var38;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == -1511818240
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (210816350 ^ var38)) {
                                var74 = 579792383 ^ var38;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 581837224
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (1849335043 ^ var38)) {
                                    var74 = 982017827 ^ var38;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != -1899542093) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (925936066 ^ var38)) {
                        int var69 = 341080249 ^ var38;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1849480315
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (245249591 ^ var38)) {
                            var69 = 549305038 ^ var38;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1821542168) {
                var38 = 770919176 ^ var38;
                return (((byte)(543235051 ^ var38)) != 0);
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) != 1821542168) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (468165881 ^ var38)) {
                int var10000 = 488666502 ^ var38;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == 1706927370
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var38) == (898047978 ^ var38)) {
                    var10000 = 726616583 ^ var38;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    public static boolean isBlock(ItemStack par0) {
        int var17;
        label98: {
            var17 = 1739292385 ^ 647313196 ^ 788555606;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1911649499) {
                var17 ^= 1644516582;
                ItemStack var1 = par0;
                if (var1 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1641796584) {
                        break label98;
                    }

                    var17 = 749842522 ^ var17;
                    ItemStack var4 = par0;
                    int var5 = var4.stackSize;
                    byte var2 = (byte)(545966630 ^ var17);
                    if (var5 < var2) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 72765753) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 72765753) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (2007179340 ^ var17)) {
                                    int var24 = 2072967526 ^ var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 2014605329
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (90472540 ^ var17)) {
                                        var24 = 1011269229 ^ var17;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        var17 = 1329768561 ^ var17;
                        return (((byte)(1875403350 ^ var17)) != 0);
                    }

                    var17 = 1196895208 ^ var17;
                    ItemStack var6 = par0;
                    Item var7 = var6.getItem();
                    Item var3 = var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1055854203) {
                        break label98;
                    }

                    var17 ^= 1221634107;
                    Item var8 = var3;
                    byte var9 = (byte)((var8 instanceof ItemBlock) ? 1 : 0);
                    if (var9 == (789400052 ^ var17)) {
                        var17 = m371(var17, 1034230);
                        return (((byte)(788696578 ^ var17)) != 0);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 2020233121) {
                        var17 = 1673508340 ^ var17;
                        Item var10 = var3;
                        ItemBlock var11 = (ItemBlock)var10;
                        return isContainerBlock(var11);
                    }
                } else {
                    label90:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                            case 129184105:
                                var17 ^= 1676875819;
                                return (((byte)(1875403350 ^ var17)) != 0);
                            case 843154657:
                                return (((byte)(1875403350 ^ var17)) != 0);
                            case 976705969:
                            default:
                                break label90;
                            case 2005068512:
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1911649499) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (298177200 ^ var17)) {
                    int var10000 = 1848926621 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 2118324915
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1181470757 ^ var17)) {
                        var10000 = 1680139370 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1704452098
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1283828788 ^ var17)) {
                            var10000 = 1676652825 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 2020233121
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1272430018 ^ var17)) {
                                var10000 = 1176503413 ^ var17;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1055854203) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (836968984 ^ var17)) {
                int var26 = 284382623 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1641796584
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (631166340 ^ var17)) {
                    var26 = 1902771936 ^ var17;
                    throw new IOException("double");
                }
            }
        }
    }

    public static boolean isContainerBlock(ItemBlock par0) {
        int var6 = 778274543 ^ 206382118 ^ 788555606;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1769352440) {
            var6 = 578167508 ^ var6;
            ItemBlock var1 = par0;
            Block var2 = var1.getBlock();
            return ScaffoldUtils.isBlockValid(var2);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1769352440) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (147585318 ^ var6)) {
                int var10000 = 985588416 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 2059876953
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (310713997 ^ var6)) {
                    var10000 = 1891842186 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    private static boolean m363(Block par0) {
        int var22;
        label218: {
            label217: {
                label216: {
                    var22 = 506701826 ^ 2121024937 ^ 788555606;
                    label215:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 2063357930) {
                        var22 ^= 1937839198;
                        Block var1 = par0;
                        byte var2 = (byte)((var1 instanceof BlockChest) ? 1 : 0);
                        if (var2 == (1021222563 ^ var22)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -420154087) {
                                break label216;
                            }

                            var22 ^= 1435409201;
                            Block var3 = par0;
                            byte var4 = (byte)((var3 instanceof BlockWorkbench) ? 1 : 0);
                            if (var4 == (1766851986 ^ var22)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1249914003) {
                                    break label217;
                                }

                                var22 ^= 1406208204;
                                Block var5 = par0;
                                byte var6 = (byte)((var5 instanceof BlockEnchantmentTable) ? 1 : 0);
                                if (var6 == (981536094 ^ var22)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -737645839) {
                                        break label216;
                                    }

                                    var22 ^= 1057271250;
                                    Block var7 = par0;
                                    byte var8 = (byte)((var7 instanceof BlockFurnace) ? 1 : 0);
                                    if (var8 == (92643468 ^ var22)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 741147744) {
                                            break label215;
                                        }

                                        var22 ^= 945189751;
                                        Block var9 = par0;
                                        byte var10 = (byte)((var9 instanceof BlockAnvil) ? 1 : 0);
                                        if (var10 == (1037292539 ^ var22)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -291594279) {
                                                break label218;
                                            }

                                            var22 ^= 788523805;
                                            Block var11 = par0;
                                            byte var12 = (byte)((var11 instanceof BlockBeacon) ? 1 : 0);
                                            if (var12 == (321665254 ^ var22)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1721645264) {
                                                    break label216;
                                                }

                                                var22 ^= 1436696388;
                                                Block var13 = par0;
                                                byte var14 = (byte)((var13 instanceof BlockDoor) ? 1 : 0);
                                                if (var14 == (1183713186 ^ var22)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 879770898) {
                                                        break label216;
                                                    }

                                                    var22 ^= 1429936966;
                                                    Block var15 = par0;
                                                    byte var16 = (byte)((var15 instanceof BlockDispenser) ? 1 : 0);
                                                    if (var16 == (330636516 ^ var22)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1649875168) {
                                                            break label216;
                                                        }

                                                        var22 ^= 2096114255;
                                                        Block var17 = par0;
                                                        byte var18 = (byte)((var17 instanceof BlockHopper) ? 1 : 0);
                                                        if (var18 == (1866806955 ^ var22)) {
                                                            var22 = m371(var22, 1365441395);
                                                            byte var19 = (byte)(1042795992 ^ var22);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -247566655) {
                                                                var22 = 820544778 ^ var22;
                                                                return (var19 != 0);
                                                            }
                                                            break label217;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 2049553755) {
                                                            break label217;
                                                        }

                                                        var22 ^= 994146292;
                                                    } else {
                                                        var22 ^= 1202806203;
                                                    }
                                                } else {
                                                    label194:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                                            case 145975367:
                                                                var22 ^= 311052029;
                                                                break label194;
                                                            case 527853821:
                                                            default:
                                                                break label217;
                                                            case 1298358356:
                                                                break label194;
                                                            case 2071642256:
                                                        }
                                                    }
                                                }
                                            } else {
                                                label188:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                                        case 86359313:
                                                            var22 ^= 1193834937;
                                                            break label188;
                                                        case 799524077:
                                                            break;
                                                        case 1079230116:
                                                        default:
                                                            break label218;
                                                        case 1678956948:
                                                            break label188;
                                                    }
                                                }
                                            }
                                        } else {
                                            var22 = m371(var22, 1775735460);
                                        }
                                    } else {
                                        var22 = m371(var22, 1367466451);
                                    }
                                } else {
                                    var22 ^= 1854229505;
                                }
                            } else {
                                label210:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                        case 202072986:
                                            var22 ^= 1028932813;
                                        case 664019186:
                                            break label210;
                                        case 1182495684:
                                            break;
                                        case 1238510144:
                                        default:
                                            break label216;
                                    }
                                }
                            }
                        } else {
                            var22 = m371(var22, 1759174652);
                        }

                        byte var41 = (byte)(1409565022 ^ var22);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1608381702) {
                            break label216;
                        }

                        label179:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                case 46688940:
                                    var22 ^= 673954820;
                                case 1083665301:
                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var22) != 10258127) {
                                            throw null;
                                        }

                                        throw new IllegalAccessException();
                                    } catch (IllegalAccessException var23) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                            case -1054390383:
                                                var22 = m371(var22, 1197980137);
                                                break;
                                            case -511710501:
                                                var22 ^= 57453632;
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -98924325) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                                case 110236263:
                                                    var22 = 1905007049 ^ var22;
                                                    return (var41 != 0);
                                                case 262379860:
                                                    return (var41 != 0);
                                                case 1235504098:
                                                    break;
                                                case 1554973868:
                                                default:
                                                    break label216;
                                            }
                                        }
                                    }
                                    break label179;
                                case 1685973490:
                                    break;
                                case 2078858229:
                                default:
                                    break label179;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 2063357930) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (269922705 ^ var22)) {
                            int var29 = 989095939 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 741147744
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (403394257 ^ var22)) {
                                var29 = 1919557252 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -98924325
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1771504070 ^ var22)) {
                                    var29 = 1605270294 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1987724944
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (501995756 ^ var22)) {
                                        var29 = 1846025850 ^ var22;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1608381702) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1787643645 ^ var22)) {
                        int var33 = 1035654498 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -737645839
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (681580323 ^ var22)) {
                            var33 = 501121416 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1649875168
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1177662634 ^ var22)) {
                                var33 = 1994378189 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1054390383
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1536747349 ^ var22)) {
                                    var33 = 1777054607 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 879770898
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (757531243 ^ var22)) {
                                        var33 = 1035548306 ^ var22;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -420154087
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (887813820 ^ var22)) {
                                            var33 = 922154161 ^ var22;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -511710501
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1406059410 ^ var22)) {
                                                var33 = 1512180452 ^ var22;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1721645264
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1346897116 ^ var22)
                                                    )
                                                 {
                                                    var33 = 957623791 ^ var22;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 2049553755) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1289201795 ^ var22)) {
                    int var26 = 1284396695 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1249914003
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (398142739 ^ var22)) {
                        var26 = 2087943784 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -247566655
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1696462838 ^ var22)) {
                            var26 = 1512426148 ^ var22;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -291594279) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1252394722 ^ var22));

        int var10000 = 2031181216 ^ var22;
        throw new IllegalAccessException("double");
    }

    private static boolean m364(Block par0) {
        int var12 = 48422324 ^ 590338113 ^ 788555606;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1986729240) {
            label142: {
                label165: {
                    label140: {
                        var12 = 1186419122 ^ var12;
                        Block var1 = par0;
                        Material var3 = var1.getMaterial();
                        byte var4 = (byte)((var3.blocksMovement()) ? 1 : 0);
                        if (var4 != (1215968017 ^ var12)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1137809546) {
                                break label165;
                            }

                            var12 = 835498154 ^ var12;
                            Block var5 = par0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -843833893) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -843833893) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (627189025 ^ var12));

                                int var24 = 1238653204 ^ var12;
                                throw new IllegalAccessException("double");
                            }

                            var12 = 692980932 ^ var12;
                            Material var6 = var5.getMaterial();
                            byte var7 = (byte)((var6.isOpaque()) ? 1 : 0);
                            if (var7 != (1358466943 ^ var12)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -2017166342) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -2017166342) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (825863771 ^ var12));

                                    int var23 = 1331214981 ^ var12;
                                    throw new RuntimeException("double");
                                }

                                var12 = 107912669 ^ var12;
                                Block var8 = par0;
                                Block var2 = Blocks.air;
                                if (var8 != var2) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1263495918) {
                                        break label165;
                                    }

                                    var12 = 257525483 ^ var12;
                                    byte var9 = (byte)(1506776136 ^ var12);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -830692790) {
                                        break label142;
                                    }

                                    var12 = m371(var12, 1487783739);

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 21770072) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var13) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                                            case -1693074286:
                                                var12 = 1024158177 ^ var12;
                                                break;
                                            case 185768848:
                                                var12 = m371(var12, 1863027969);
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1934554011) {
                                        break label142;
                                    }

                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                                            case 99446935:
                                                var12 = 1471148022 ^ var12;
                                                return (var9 != 0);
                                            case 534648359:
                                            default:
                                                break label140;
                                            case 632233823:
                                                return (var9 != 0);
                                            case 2072303769:
                                        }
                                    }
                                }

                                var12 = 991755090 ^ var12;
                            } else {
                                var12 = 1030907535 ^ var12;
                            }
                        } else {
                            var12 = m371(var12, 636541665);
                        }

                        byte var29 = (byte)(1837820400 ^ var12);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1817661315) {
                            var12 = 1414322293 ^ var12;
                            return (var29 != 0);
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1817661315) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1574717516 ^ var12));

                    int var28 = 1390854709 ^ var12;
                    throw new IllegalAccessException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1693074286) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (557958316 ^ var12)) {
                        int var25 = 942236458 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1263495918
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1388950558 ^ var12)) {
                            var25 = 306457007 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1137809546
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1874086161 ^ var12)) {
                                var25 = 293813636 ^ var12;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1934554011) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1872280333 ^ var12)) {
                    int var21 = 113099764 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -830692790
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1475837058 ^ var12)) {
                        var21 = 513141570 ^ var12;
                        throw new IOException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1986729240) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1711510956 ^ var12));

            int var10000 = 536300135 ^ var12;
            throw new IOException("double");
        }
    }

    public static boolean hasRawUnbreakingEnchant() {
        ItemStack var4;
        label287: {
            int var66;
            label286: {
                label321: {
                    label283: {
                        label282: {
                            label299: {
                                var66 = 704179673 ^ 39985999 ^ 788555606;
                                var66 = 557900050 ^ var66;
                                Minecraft var0 = f523;
                                EntityPlayerSP var9 = var0.thePlayer;
                                ItemStack var10 = var9.getHeldItem();
                                var4 = var10;
                                label256:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 785532561) {
                                    var66 = 1819381215 ^ var66;
                                    ItemStack var11 = var4;
                                    if (var11 == null) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 1298016362) {
                                            var66 = 781804350 ^ var66;
                                            return (((byte)(1731372595 ^ var66)) != 0);
                                        }
                                        break label286;
                                    }

                                    var66 = m371(var66, 1642878843);
                                    ItemStack var13 = var4;
                                    byte var14 = (byte)((var13.hasTagCompound()) ? 1 : 0);
                                    if (var14 != (675779190 ^ var66)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 1111266225) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 1340718018) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1980752269 ^ var66)) {
                                                    int var89 = 143571311 ^ var66;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 1111266225
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66)
                                                            == (1313557710 ^ var66)) {
                                                        var89 = 792149772 ^ var66;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var66 = 1600530199 ^ var66;
                                        ItemStack var15 = var4;
                                        NBTTagCompound var16 = var15.getTagCompound();
                                        NBTTagCompound var5 = var16;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -1190286581) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -1190286581) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (1185350869 ^ var66));

                                            int var88 = 45363515 ^ var66;
                                            throw new IOException("double");
                                        }

                                        var66 = 1980349964 ^ var66;
                                        NBTTagCompound var17 = var5;
                                        String var1 = cdzdcepuol(m368(), var66);
                                        byte var18 = (byte)((var17.hasKey(var1)) ? 1 : 0);
                                        if (var18 != (19401581 ^ var66)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 155212648) {
                                                break label321;
                                            }

                                            var66 = 529791407 ^ var66;
                                            NBTTagCompound var19 = var5;
                                            String var54 = cdzdcepuol(m369(), var66);
                                            NBTTagCompound var20 = var19.getCompoundTag(var54);
                                            NBTTagCompound var6 = var20;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -169896432) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -169896432) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (551617141 ^ var66)
                                                );

                                                int var85 = 622513179 ^ var66;
                                                throw new IOException("double");
                                            }

                                            var66 = 810521842 ^ var66;
                                            NBTTagCompound var21 = var6;
                                            String var55 = cdzdcepuol(m366(), var66);
                                            byte var22 = (byte)((var21.hasKey(var55)) ? 1 : 0);
                                            if (var22 != (787768880 ^ var66)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 2007183745) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 2007183745) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var66)
                                                            != (1392066977 ^ var66)
                                                    );

                                                    int var83 = 1721259380 ^ var66;
                                                    throw new IOException("double");
                                                }

                                                var66 = 85827844 ^ var66;
                                                NBTTagCompound var23 = var6;
                                                String var56 = cdzdcepuol(m365(), var66);
                                                long var24 = var23.getLong(var56);
                                                long var7 = var24;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 1598962081) {
                                                    break label286;
                                                }

                                                var66 = 1325211177 ^ var66;
                                                long var26 = var7;
                                                long var2 = 50006L;
                                                long var102;
                                                int var28 = (var102 = var26 - var2) == 0L ? 0 : (var102 < 0L ? -1 : 1);
                                                if (var28 == (1695865117 ^ var66)) {
                                                    var66 = 753528421 ^ var66;
                                                    return (((byte)(1241331577 ^ var66)) != 0);
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 682019051) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -482986831) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66)
                                                            == (1931749857 ^ var66)) {
                                                            int var80 = 2347688 ^ var66;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 682019051
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66)
                                                                    == (110264751 ^ var66)) {
                                                                var80 = 521181248 ^ var66;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66)
                                                                        == 966078875
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66)
                                                                        == (1091861443 ^ var66)) {
                                                                    var80 = 1527846915 ^ var66;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                var66 = 1674471097 ^ var66;
                                                long var29 = var7;
                                                long var61 = 50009L;
                                                long var103;
                                                int var31 = (var103 = var29 - var61) == 0L ? 0 : (var103 < 0L ? -1 : 1);
                                                if (var31 == (114999204 ^ var66)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 919993632) {
                                                        var66 = 1327991004 ^ var66;
                                                        return (((byte)(1241331577 ^ var66)) != 0);
                                                    }
                                                    break label283;
                                                }

                                                var66 = m371(var66, 1023351428);
                                            } else {
                                                var66 = m371(var66, 349291280);
                                            }
                                        } else {
                                            label273:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var66)) {
                                                    case 18189214:
                                                        var66 ^= 990752333;
                                                    case 269833850:
                                                        break label273;
                                                    case 422106297:
                                                    default:
                                                        break label283;
                                                    case 1787153574:
                                                }
                                            }
                                        }

                                        NBTTagCompound var33 = var5;
                                        String var57 = cdzdcepuol(m367(), var66);
                                        byte var34 = (byte)((var33.hasKey(var57)) ? 1 : 0);
                                        if (var34 != (975545632 ^ var66)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -785569535) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -785569535) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (944690219 ^ var66)
                                                );

                                                int var84 = 580354430 ^ var66;
                                                throw new RuntimeException("double");
                                            }

                                            var66 = 1001713837 ^ var66;
                                            ItemStack var35 = var4;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 210414696) {
                                                break label299;
                                            }

                                            var66 ^= 1710015460;
                                            Item var36 = var35.getItem();
                                            byte var37 = (byte)((var36 instanceof ItemSpade) ? 1 : 0);
                                            if (var37 != (1685952105 ^ var66)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 602714955) {
                                                    break label256;
                                                }

                                                var66 = 880734930 ^ var66;
                                                ItemStack var38 = var4;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -2145704486) {
                                                    break label282;
                                                }

                                                var66 = 2143268212 ^ var66;
                                                Item var39 = var38.getItem();
                                                ItemSpade var40 = (ItemSpade)var39;
                                                Item.ToolMaterial var41 = var40.getToolMaterial();
                                                Item.ToolMaterial var58 = Item.ToolMaterial.EMERALD;
                                                if (var41 == var58) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 2112245369) {
                                                        var66 = 41156379 ^ var66;
                                                        return (((byte)(768554709 ^ var66)) != 0);
                                                    }
                                                    break label321;
                                                }

                                                var66 = m371(var66, 97219532);
                                            } else {
                                                var66 = 1309289578 ^ var66;
                                            }
                                        } else {
                                            var66 = m371(var66, 273817379);
                                        }
                                    } else {
                                        var66 = m371(var66, 36710517);
                                    }

                                    ItemStack var43 = var4;
                                    Item var44 = var43.getItem();
                                    byte var45 = (byte)((var44 instanceof ItemEnchantedBook) ? 1 : 0);
                                    if (var45 != (712489475 ^ var66)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 1404948505) {
                                            var66 = 361353539 ^ var66;
                                            return (((byte)(1073638208 ^ var66)) != 0);
                                        }
                                        break label282;
                                    }

                                    var66 = 1483281684 ^ var66;
                                    ItemStack var46 = var4;
                                    Map var47 = EnchantmentHelper.getEnchantments(var46);
                                    byte var59 = (byte)(1914613508 ^ var66);
                                    Integer var60 = Integer.valueOf(var59);
                                    byte var48 = (byte)((var47.containsKey(var60)) ? 1 : 0);
                                    if (var48 != (1914613527 ^ var66)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1862960965) {
                                            var66 = 1316514177 ^ var66;
                                            return (((byte)(1013368471 ^ var66)) != 0);
                                        }
                                        break label299;
                                    }

                                    label263:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var66)) {
                                            case 219873570:
                                                var66 = 1959376515 ^ var66;
                                            case 954302884:
                                                break label287;
                                            case 1073354829:
                                            default:
                                                break label263;
                                            case 1197471315:
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 602714955) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1673275239 ^ var66)) {
                                        int var91 = 690651393 ^ var66;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 785532561
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (2109145333 ^ var66)) {
                                            var91 = 483547021 ^ var66;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 1853470369
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (861726499 ^ var66)) {
                                                var91 = 295754658 ^ var66;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -828927
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (822510066 ^ var66)) {
                                                    var91 = 604060632 ^ var66;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -1862960965) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (988200629 ^ var66)) {
                                    int var95 = 566450116 ^ var66;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 210414696
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (3178962 ^ var66)) {
                                        var95 = 33161646 ^ var66;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -2145704486) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (974831838 ^ var66)) {
                                int var97 = 2013664283 ^ var66;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 1404948505
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (876698268 ^ var66)) {
                                    var97 = 1155393379 ^ var66;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 918080672
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (740635485 ^ var66)) {
                                        var97 = 734338828 ^ var66;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 919993632) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (549393630 ^ var66));

                    int var10000 = 1250713269 ^ var66;
                    throw new RuntimeException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 155212648) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1357876670 ^ var66)) {
                        int var86 = 1036883188 ^ var66;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 2112245369
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (75281382 ^ var66)) {
                            var86 = 810459048 ^ var66;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 1298016362) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1559488698 ^ var66)) {
                    int var100 = 143548293 ^ var66;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 1598962081
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1609440823 ^ var66)) {
                        var100 = 2101719189 ^ var66;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        ItemStack var49 = var4;
        Item var50 = var49.getItem();
        return var50 instanceof ItemSword;
    }

    public static boolean isHoldingSword() {
        int var11 = 1447974559 ^ 2000322944 ^ 788555606;
        var11 = 1377216952 ^ var11;
        Minecraft var0 = f523;
        EntityPlayerSP var2 = var0.thePlayer;
        ItemStack var3 = var2.getHeldItem();
        ItemStack var1 = var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -485437558) {
            var11 = 1853532480 ^ var11;
            ItemStack var4 = var1;
            if (var4 != null) {
                var11 = m371(var11, 880888046);
                ItemStack var6 = var1;
                Item var7 = var6.getItem();
                return var7 instanceof ItemSword;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1866103415) {
                var11 = 2116676993 ^ var11;
                return (((byte)(1278303536 ^ var11)) != 0);
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1866103415) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1212885563 ^ var11));

            int var17 = 271534064 ^ var11;
            throw new RuntimeException("double");
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1636493698) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1223985960 ^ var11)) {
                    int var10000 = 135842939 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -485437558
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1061537029 ^ var11)) {
                        var10000 = 1313508357 ^ var11;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static boolean isHoldingTool() {
        int var11 = 1190096795 ^ 234657096 ^ 788555606;
        var11 = 1938776261 ^ var11;
        Minecraft var0 = f523;
        EntityPlayerSP var2 = var0.thePlayer;
        ItemStack var3 = var2.getHeldItem();
        ItemStack var1 = var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1125651968) {
            var11 ^= 887782297;
            ItemStack var4 = var1;
            if (var4 != null) {
                var11 = m371(var11, 1095697934);
                ItemStack var6 = var1;
                Item var7 = var6.getItem();
                return var7 instanceof ItemTool;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 464795337) {
                var11 = 536124534 ^ var11;
                return (((byte)(1015159471 ^ var11)) != 0);
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 464795337) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1976514174 ^ var11)) {
                int var10000 = 1076917356 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 298583739
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (847803820 ^ var11)) {
                    var10000 = 2022514346 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1125651968
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (2068281434 ^ var11)) {
                        var10000 = 902881309 ^ var11;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static boolean isEating() {
        int var19 = 1021306204 ^ 564735905 ^ 788555606;
        var19 = 427910265 ^ var19;
        Minecraft var0 = f523;
        EntityPlayerSP var3 = var0.thePlayer;
        ItemStack var4 = var3.getHeldItem();
        ItemStack var2 = var4;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1606307473) {
            label156: {
                label155: {
                    var19 = 442720150 ^ var19;
                    ItemStack var5 = var2;
                    if (var5 == null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1935363551) {
                            var19 = 1165297920 ^ var19;
                            return (((byte)(1960943428 ^ var19)) != 0);
                        }
                    } else {
                        label166: {
                            var19 = 239658843 ^ var19;
                            ItemStack var6 = var2;
                            int var7 = var6.getMetadata();
                            byte var8 = (byte)((ItemPotion.isSplash(var7)) ? 1 : 0);
                            if (var8 != (1071411487 ^ var19)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -18642695) {
                                    var19 = 1297732817 ^ var19;
                                    return (((byte)(1921361358 ^ var19)) != 0);
                                }
                                break label155;
                            }

                            var19 = m371(var19, 819712322);
                            ItemStack var10 = var2;
                            EnumAction var11 = var10.getItemUseAction();
                            EnumAction var1 = EnumAction.EAT;
                            if (var11 != var1) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 2017264360) {
                                    break label155;
                                }

                                var19 = 1368518039 ^ var19;
                                ItemStack var12 = var2;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -189632942) {
                                    break label166;
                                }

                                var19 = 2003337115 ^ var19;
                                EnumAction var13 = var12.getItemUseAction();
                                EnumAction var16 = EnumAction.DRINK;
                                if (var13 != var16) {
                                    label140:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var19)) {
                                            case 22849666:
                                                var19 ^= 1217548838;
                                                break label140;
                                            case 569966184:
                                                break;
                                            case 1639356978:
                                            default:
                                                break label156;
                                            case 1930999285:
                                                break label140;
                                        }
                                    }

                                    byte var14 = (byte)(1634492535 ^ var19);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 191038395) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 191038395) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1590244950 ^ var19)) {
                                                int var32 = 1117625117 ^ var19;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -383343717
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (432614590 ^ var19)) {
                                                    var32 = 1024264939 ^ var19;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    var19 = 474526724 ^ var19;
                                    return (var14 != 0);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1341231753) {
                                    break label156;
                                }

                                var19 = 44227495 ^ var19;
                            } else {
                                var19 = 609962411 ^ var19;
                            }

                            byte var41 = (byte)(727509495 ^ var19);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1525108657) {
                                var19 = m371(var19, 1321066413);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var19) != 90455217) {
                                        throw null;
                                    }

                                    throw new IOException();
                                } catch (IOException var20) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                        case 789164763:
                                            var19 = 678004945 ^ var19;
                                            break;
                                        case 1540968856:
                                            var19 = m371(var19, 1190368441);
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1816523858) {
                                    var19 = 816605945 ^ var19;
                                    return (var41 != 0);
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -1935363551) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1933128392 ^ var19)) {
                            int var34 = 1300138337 ^ var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1808978317
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1056370902 ^ var19)) {
                                var34 = 1299266488 ^ var19;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1816523858
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1513312266 ^ var19)) {
                                    var34 = 785006988 ^ var19;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1525108657
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (377099575 ^ var19)) {
                                        var34 = 67832614 ^ var19;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -189632942
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1312320595 ^ var19)) {
                                            var34 = 759270596 ^ var19;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 2017264360) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1208786968 ^ var19)) {
                        int var39 = 83710376 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -18642695
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (93162108 ^ var19)) {
                            var39 = 2018463094 ^ var19;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1540968856) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (465145844 ^ var19)) {
                    int var30 = 1646862569 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1341231753
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1270226858 ^ var19)) {
                        var30 = 1029465157 ^ var19;
                        throw new RuntimeException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1606307473) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (178896265 ^ var19));

            int var10000 = 854343494 ^ var19;
            throw new IllegalAccessException("double");
        }
    }

    public static boolean isUsingBow() {
        ItemStack var1;
        label51: {
            int var11 = 1779637921 ^ 1047472117 ^ 788555606;
            var11 = 786165195 ^ var11;
            Minecraft var0 = f523;
            EntityPlayerSP var2 = var0.thePlayer;
            ItemStack var3 = var2.getHeldItem();
            var1 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1388470710) {
                var11 ^= 1693978126;
                ItemStack var4 = var1;
                if (var4 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1963069895) {
                        var11 = 638242686 ^ var11;
                        return (((byte)(391475897 ^ var11)) != 0);
                    }
                } else {
                    label45:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                            case 262754030:
                                var11 = 1715607970 ^ var11;
                                break label51;
                            case 544847246:
                            default:
                                break label45;
                            case 859541743:
                                break;
                            case 1360481195:
                                break label51;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1192418518) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (144278199 ^ var11)) {
                    int var10000 = 1742027742 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1163160120
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (849038639 ^ var11)) {
                        var10000 = 1464874257 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1963069895
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (276567034 ^ var11)) {
                            var10000 = 1764883143 ^ var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1388470710
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1283805852 ^ var11)) {
                                var10000 = 1244096468 ^ var11;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        ItemStack var6 = var1;
        Item var7 = var6.getItem();
        return var7 instanceof ItemBow;
    }

    public static boolean isHoldingNonEmpty() {
        int var14 = 1556749765 ^ 198080382 ^ 788555606;
        var14 = 2142799816 ^ var14;
        Minecraft var0 = f523;
        EntityPlayerSP var3 = var0.thePlayer;
        ItemStack var4 = var3.getHeldItem();
        ItemStack var2 = var4;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1038373160) {
            var14 ^= 656284655;
            ItemStack var5 = var2;
            if (var5 == null) {
                var14 = m371(var14, 716405000);
                return (((byte)(168945858 ^ var14)) != 0);
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 85233233) {
                var14 ^= 1224749198;
                ItemStack var6 = var2;
                int var7 = var6.stackSize;
                byte var1 = (byte)(1772265797 ^ var14);
                if (var7 >= var1) {
                    var14 = m371(var14, 1394896181);
                    ItemStack var8 = var2;
                    Item var9 = var8.getItem();
                    return var9 instanceof ItemBlock;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1293224483) {
                    var14 = 1672694150 ^ var14;
                    return (((byte)(168945858 ^ var14)) != 0);
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1293224483) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1428590161 ^ var14)) {
                int var10000 = 1383321640 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -734633079
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (2132711603 ^ var14)) {
                    var10000 = 245100763 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 85233233
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (301523308 ^ var14)) {
                        var10000 = 1284844274 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1038373160
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (477832273 ^ var14)) {
                            var10000 = 1010669675 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1351566864
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (861794795 ^ var14)) {
                                var10000 = 1541973716 ^ var14;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }
    }

    public static boolean isHoldingBlock() {
        int var6 = 1649578456 ^ 760570269 ^ 788555606;
        var6 = 651372711 ^ var6;
        Minecraft var0 = f523;
        EntityPlayerSP var1 = var0.thePlayer;
        ItemStack var2 = var1.getHeldItem();
        return isBlock(var2);
    }

    static {
        f528[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f528[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f528[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f528[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f528[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f528[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f528[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f528[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f528[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f528[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f528[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f528[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f528[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f528[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f528[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var7 = 82135590 ^ 1601435274 ^ Integer.parseInt("1250648064");
        int var4 = new Random(3490558731671303463L).nextInt();
        f525 = -1124013803 ^ var4;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1997609632) {
            var7 ^= 483345080;
            Minecraft var0 = Minecraft.getMinecraft();
            f523 = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1855254688) {
                var7 = 749801347 ^ var7;
                ItemComponent.SpecialItems var1 = new ItemComponent.SpecialItems();
                f524 = var1;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1855254688) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (108319504 ^ var7)) {
                int var10000 = 1550223469 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1997609632
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1218772634 ^ var7)) {
                    var10000 = 554358395 ^ var7;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public static String cdzdcepuol(byte[] par0, int par1) {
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
        String var29 = f527;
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

    private static byte[] m365() {
        return new byte[]{0, 0, 0, 5, 0, 0, 0, 0};
    }

    private static byte[] m366() {
        return new byte[]{0, 0, 0, 5, 0, 0, 0, 5};
    }

    private static byte[] m367() {
        return new byte[]{0, 0, 0, 9, 0, 0, 0, 10};
    }

    private static byte[] m368() {
        return new byte[]{0, 0, 0, 15, 0, 0, 0, 19};
    }

    private static byte[] m369() {
        return new byte[]{0, 0, 0, 15, 0, 0, 0, 34};
    }

    private static byte[] m370() {
        return new byte[]{
            55,
            102,
            54,
            127,
            52,
            114,
            49,
            94,
            50,
            83,
            55,
            109,
            55,
            127,
            54,
            123,
            56,
            81,
            48,
            83,
            57,
            127,
            53,
            92,
            52,
            81,
            54,
            86,
            50,
            127,
            55,
            89,
            53,
            85,
            53,
            81,
            51,
            65,
            49,
            124,
            52,
            72,
            49,
            65,
            56,
            67,
            49,
            88,
            52,
            113,
            49,
            65,
            56,
            69,
            49,
            75,
            52,
            89,
            49,
            87,
            56,
            68,
            49,
            77,
            52,
            85,
            49,
            70,
            53,
            116,
            53,
            78,
            51,
            71,
            56,
            71,
            56,
            84,
            49,
            116,
            54,
            71,
            51,
            76,
            53,
            74,
            53,
            88,
            53,
            84,
            51,
            70,
            56,
            65,
            56,
            80,
            49,
            70
        };
    }

    private static int m371(int par0, int par1) {
        return par1 ^ par0;
    }

    static final class SpecialItems extends ArrayList<Integer> {
        private static int f2896;
        private transient int f2897;
        private static String[] f2898 = new String[19];

        SpecialItems() {
        super();
            int var48 = 1437609214 ^ 2059420414;
            
            
            var48 = m3022(var48, 1890862083);
            var48 = 661497663 ^ 1419591500 ^ Integer.parseInt("741651056");
            this.f2897 = 2131942991 ^ f2896;
            var48 = m3022(var48, 285053789);
            var48 = 754526760 ^ var48;
            ItemComponent.SpecialItems var3 = this;
            byte var2 = 1;
            Integer var25 = Integer.valueOf(var2);
            boolean var4 = var3.add(var25);
            ItemComponent.SpecialItems var5 = this;
            byte var26 = 3;
            Integer var27 = Integer.valueOf(var26);
            boolean var6 = var5.add(var27);
            ItemComponent.SpecialItems var7 = this;
            byte var28 = 5;
            Integer var29 = Integer.valueOf(var28);
            boolean var8 = var7.add(var29);
            ItemComponent.SpecialItems var9 = this;
            byte var30 = 6;
            Integer var31 = Integer.valueOf(var30);
            boolean var10 = var9.add(var31);
            ItemComponent.SpecialItems var11 = this;
            byte var32 = 8;
            Integer var33 = Integer.valueOf(var32);
            boolean var12 = var11.add(var33);
            var48 = 72542618 ^ var48;
            ItemComponent.SpecialItems var13 = this;
            byte var34 = 10;
            Integer var35 = Integer.valueOf(var34);
            boolean var14 = var13.add(var35);
            ItemComponent.SpecialItems var15 = this;
            byte var36 = 11;
            Integer var37 = Integer.valueOf(var36);
            boolean var16 = var15.add(var37);
            ItemComponent.SpecialItems var17 = this;
            byte var38 = 12;
            Integer var39 = Integer.valueOf(var38);
            boolean var18 = var17.add(var39);
            ItemComponent.SpecialItems var19 = this;
            byte var40 = 14;
            Integer var41 = Integer.valueOf(var40);
            boolean var20 = var19.add(var41);
            ItemComponent.SpecialItems var21 = this;
            byte var42 = 21;
            Integer var43 = Integer.valueOf(var42);
            boolean var22 = var21.add(var43);
            ItemComponent.SpecialItems var23 = this;
            byte var44 = 22;
            Integer var45 = Integer.valueOf(var44);
            boolean var24 = var23.add(var45);
            var48 = 1397203105 ^ var48;
        }

        static {
            f2898[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
            f2898[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
            f2898[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
            f2898[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
            f2898[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
            f2898[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
            f2898[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
            f2898[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
            f2898[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
            f2898[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
            f2898[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
            f2898[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
            f2898[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
            f2898[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
            f2898[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
            f2898[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
            f2898[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
            f2898[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
            f2898[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            int var3 = new Random(4818338407102739020L).nextInt();
            f2896 = 1483389541 ^ var3;
        }

        private static int m3022(int par0, int par1) {
            return par1 ^ par0;
        }
    }
}
