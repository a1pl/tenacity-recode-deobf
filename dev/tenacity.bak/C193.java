package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C193 implements C389 {
    private static int f1133;
    private transient int f1134;
    private static String[] f1135 = new String[15];

    public C193() {
        super();
        int var4 = 1059105003 ^ 1963043089;
        
        
        var4 = 444584704 ^ var4;
        var4 = 687300550 ^ 1230475783 ^ Integer.parseInt("838737723");
        this.f1134 = 1329853286 ^ f1133;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 196602010:
                    var4 = 305359860 ^ var4;
                case 832621111:
                    return;
                case 1407798129:
                    break;
                case 1459543652:
                default:
                    throw new IOException();
            }
        }
    }

    public static int getItemSlot(Item par0) {
        int var20;
        label172: {
            var20 = 677096681 ^ 8737384 ^ 206769296;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 611291273) {
                var20 = 1017553981 ^ var20;
                byte var1 = (byte)(405493292 ^ var20);
                int var3 = var1;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1051020960) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1051020960) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (224495766 ^ var20));

                    int var34 = 1078211389 ^ var20;
                    throw new IllegalAccessException("double");
                }

                var20 = 1175440081 ^ var20;

                label154:
                while (true) {
                    int var5 = var3;
                    byte var2 = (byte)(1579457780 ^ var20);
                    if (var5 >= var2) {
                        var20 = 847583872 ^ var20;
                        return (byte)(-1822525054 ^ var20);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -249239574) {
                        break label172;
                    }

                    var20 ^= 16449976;
                    Minecraft var6 = mc;
                    EntityPlayerSP var7 = var6.thePlayer;
                    InventoryPlayer var8 = var7.inventory;
                    ItemStack[] var9 = var8.mainInventory;
                    int var16 = var3;
                    ItemStack var10 = var9[var16];
                    ItemStack var4 = var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -151197142) {
                        break label172;
                    }

                    var20 ^= 1453579054;
                    ItemStack var11 = var4;
                    if (var11 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1138897752) {
                            break label172;
                        }

                        var20 ^= 2008047961;
                        ItemStack var12 = var4;
                        Item var13 = var12.getItem();
                        Item var17 = par0;
                        if (var13 == var17) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -27182701) {
                                var20 = 727617520 ^ var20;
                                return var3;
                            }
                            break label172;
                        }

                        var20 = m973(var20, 265013710);
                    } else {
                        var20 = m973(var20, 2021370007);
                    }

                    var3 += 1879568125 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -2143324189) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1695298539) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (278232446 ^ var20)) {
                                int var28 = 1633715883 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -2143324189
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1243495050 ^ var20)) {
                                    var28 = 1382202410 ^ var20;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                            case 53419393:
                                break;
                            case 151990031:
                                var20 ^= 492345143;
                            case 264103604:
                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 65574566) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var21) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                        case 1400384320:
                                            var20 = 990909264 ^ var20;
                                            break;
                                        case 1794887259:
                                            var20 = m973(var20, 1545629683);
                                            break;
                                        default:
                                            throw new IllegalAccessException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1946635839) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1946635839) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (719897414 ^ var20));

                                        int var27 = 2115897706 ^ var20;
                                        throw new IOException("double");
                                    }

                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                            case 266734195:
                                                var20 ^= 1868270277;
                                            case 1361200174:
                                                continue label154;
                                            case 1878671059:
                                            default:
                                                break label154;
                                            case 2042512894:
                                        }
                                    }
                                }
                            case 896502295:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1400384320) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (1629914744 ^ var20));

                                int var10000 = 920528206 ^ var20;
                                throw new RuntimeException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 611291273) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (348011665 ^ var20));

            int var26 = 695252681 ^ var20;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -249239574) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1750136091 ^ var20)) {
                int var30 = 316569179 ^ var20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -151197142
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1253496137 ^ var20)) {
                    var30 = 534845761 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -27182701
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1638042416 ^ var20)) {
                        var30 = 407803566 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1138897752
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (892896924 ^ var20)) {
                            var30 = 1980332074 ^ var20;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    public static int getBlockSlot(Block par0) {
        int var25;
        label196: {
            label176: {
                label185: {
                    var25 = 49812848 ^ 1750493607 ^ 206769296;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 938181179) {
                        var25 = 1209448536 ^ var25;
                        byte var1 = (byte)(787204127 ^ var25);
                        int var3 = var1;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 2002665721) {
                            break label185;
                        }

                        var25 = 824417939 ^ var25;

                        while (true) {
                            int var5 = var3;
                            byte var2 = (byte)(533223045 ^ var25);
                            if (var5 >= var2) {
                                var25 = m973(var25, 123823194);
                                return (byte)(-413741783 ^ var25);
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -29182880) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -29182880) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (35616442 ^ var25));

                                int var40 = 552457553 ^ var25;
                                throw new IllegalAccessException("double");
                            }

                            var25 = 577396028 ^ var25;
                            Minecraft var6 = mc;
                            EntityPlayerSP var7 = var6.thePlayer;
                            InventoryPlayer var8 = var7.inventory;
                            ItemStack[] var9 = var8.mainInventory;
                            int var21 = var3;
                            ItemStack var10 = var9[var21];
                            ItemStack var4 = var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -317694591) {
                                break label185;
                            }

                            var25 = 1662436275 ^ var25;
                            ItemStack var11 = var4;
                            if (var11 != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -173653990) {
                                    break label176;
                                }

                                var25 ^= 808986716;
                                ItemStack var12 = var4;
                                Item var13 = var12.getItem();
                                byte var14 = var13 instanceof ItemBlock;
                                if (var14 != (1854726239 ^ var25)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1952908027) {
                                        break label196;
                                    }

                                    var25 = 1682735097 ^ var25;
                                    ItemStack var15 = var4;
                                    Item var16 = var15.getItem();
                                    ItemBlock var17 = (ItemBlock)var16;
                                    Block var18 = var17.getBlock();
                                    Block var22 = par0;
                                    if (var18 == var22) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1443167536) {
                                            var25 = 1385759651 ^ var25;
                                            return var3;
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1443167536) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1347760707 ^ var25)) {
                                                int var10000 = 366022339 ^ var25;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1026760662
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1821552016 ^ var25)
                                                    )
                                                 {
                                                    var10000 = 1355069029 ^ var25;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    var25 = 825502916 ^ var25;
                                } else {
                                    label160:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                            case 56344899:
                                                break label160;
                                            case 103849012:
                                                var25 ^= 1433948989;
                                                break label160;
                                            case 214743155:
                                            default:
                                                break label196;
                                            case 553950952:
                                        }
                                    }
                                }
                            } else {
                                var25 = m973(var25, 1698724705);
                            }

                            var3 += 1005892451 ^ var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -542794991) {
                                break;
                            }

                            label142:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                    case 69869689:
                                        var25 ^= 1716948435;
                                    case 1608268090:
                                        break label142;
                                    case 1736335141:
                                        break;
                                    case 1909061425:
                                    default:
                                        break label176;
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var25) != 90834132) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var26) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                    case -317590134:
                                        var25 ^= 31239116;
                                        break;
                                    case 152338171:
                                        var25 ^= 1029446306;
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -470504470) {
                                    break;
                                }

                                var25 = m973(var25, 1136051185);
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -542794991) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1526251829 ^ var25)) {
                            int var35 = 823958572 ^ var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -470504470
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (231450884 ^ var25)) {
                                var35 = 1099599071 ^ var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 938181179
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1510310355 ^ var25)) {
                                    var35 = 1497603402 ^ var25;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 152338171
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1096483036 ^ var25)) {
                                        var35 = 881941441 ^ var25;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -985033040
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1850143227 ^ var25)) {
                                            var35 = 1436670599 ^ var25;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 2002665721) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (711722918 ^ var25)) {
                        int var41 = 1613657935 ^ var25;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -317694591
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1561096370 ^ var25)) {
                            var41 = 263484470 ^ var25;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -173653990) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (1222650234 ^ var25));

            int var34 = 549449525 ^ var25;
            throw new RuntimeException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1952908027) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (2035683857 ^ var25));

        int var33 = 1811477926 ^ var25;
        throw new RuntimeException("double");
    }

    public static Item getHeldItem() {
        int var12 = 1732100060 ^ 1102575311 ^ 206769296;
        var12 = 1200950702 ^ var12;
        Minecraft var0 = mc;
        EntityPlayerSP var1 = var0.thePlayer;
        if (var1 != null) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1784824171) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1784824171) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1312471341 ^ var12)) {
                        int var18 = 1312173788 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -652306453
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1920703655 ^ var12)) {
                            var18 = 54448996 ^ var12;
                            throw new IOException();
                        }
                    }
                }
            }

            var12 = 214131766 ^ var12;
            Minecraft var2 = mc;
            EntityPlayerSP var3 = var2.thePlayer;
            ItemStack var4 = var3.getCurrentEquippedItem();
            if (var4 != null) {
                var12 = 1598669644 ^ var12;
                Minecraft var5 = mc;
                EntityPlayerSP var6 = var5.thePlayer;
                ItemStack var7 = var6.getCurrentEquippedItem();
                return var7.getItem();
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 209281243) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 209281243) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (683451121 ^ var12));

                int var10000 = 191590978 ^ var12;
                throw new IllegalAccessException("double");
            }

            var12 = 447545062 ^ var12;
        } else {
            var12 = m973(var12, 376412880);
        }

        return null;
    }

    public static boolean isHoldingSword() {
        int var4 = 1822001509 ^ 1830859557 ^ 206769296;
        var4 = 1649464245 ^ var4;
        Item var0 = getHeldItem();
        return var0 instanceof ItemSword;
    }

    public static void click(int par0, int par1, boolean par2) {
        int var18 = 1508470362 ^ 1936526761 ^ 206769296;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 918256409) {
            label105: {
                label104: {
                    var18 = 2037954946 ^ var18;
                    Minecraft var3 = mc;
                    PlayerControllerMP var9 = var3.playerController;
                    Minecraft var4 = mc;
                    EntityPlayerSP var11 = var4.thePlayer;
                    Container var12 = var11.inventoryContainer;
                    int var13 = var12.windowId;
                    int var5 = par0;
                    int var6 = par1;
                    byte var7 = par2;
                    byte var14;
                    if (var7 != (1605359329 ^ var18)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -42027254) {
                            break label105;
                        }

                        var18 ^= 160475492;
                        var14 = (byte)(1447001988 ^ var18);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -1308885974) {
                            break label105;
                        }

                        var18 = m973(var18, 781436329);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var18) != 164548633) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var19) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var18)) {
                                case -983183005:
                                    var18 = m973(var18, 1992816367);
                                    break;
                                case 885405449:
                                    var18 = m973(var18, 687049250);
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1935304216) {
                            break label104;
                        }

                        label101:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var18)) {
                                case 138586077:
                                default:
                                    break label104;
                                case 200272594:
                                    var18 ^= 1308867307;
                                case 780162849:
                                    break label101;
                                case 991428707:
                            }
                        }
                    } else {
                        var18 = 893242919 ^ var18;
                        var14 = (byte)(1787959494 ^ var18);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1418774067) {
                            break label104;
                        }

                        var18 ^= 721088238;
                    }

                    Minecraft var8 = mc;
                    EntityPlayerSP var15 = var8.thePlayer;
                    ItemStack var10 = var9.windowClick(var13, var5, var6, var14, var15);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 55030082) {
                        var18 = 1136874520 ^ var18;
                        return;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -983183005) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (31891457 ^ var18)) {
                        int var26 = 657232785 ^ var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 885405449
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (750161877 ^ var18)) {
                            var26 = 2005747193 ^ var18;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1935304216
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1645601625 ^ var18)) {
                                var26 = 106484829 ^ var18;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1418774067
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1165147112 ^ var18)) {
                                    var26 = 153955385 ^ var18;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 492638592
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (2002816972 ^ var18)) {
                                        var26 = 1009625749 ^ var18;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 55030082
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (882621219 ^ var18)) {
                                            var26 = 403363886 ^ var18;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -42027254) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1536402623 ^ var18)) {
                    int var24 = 1916882399 ^ var18;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1308885974
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (2096812926 ^ var18)) {
                        var24 = 856597366 ^ var18;
                        throw new RuntimeException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 918256409) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (1031731083 ^ var18));

            int var10000 = 1049238734 ^ var18;
            throw new IOException("double");
        }
    }

    public static void drop(int par0) {
        int var12 = 729633586 ^ 302436074 ^ 206769296;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1455125951) {
            var12 = 60623650 ^ var12;
            Minecraft var1 = mc;
            PlayerControllerMP var7 = var1.playerController;
            byte var2 = (byte)(917871210 ^ var12);
            int var3 = par0;
            byte var4 = (byte)(917871211 ^ var12);
            byte var5 = (byte)(917871214 ^ var12);
            Minecraft var6 = mc;
            EntityPlayerSP var9 = var6.thePlayer;
            ItemStack var8 = var7.windowClick(var2, var3, var4, var5, var9);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1246964911) {
                var12 = 522644956 ^ var12;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1246964911) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (1813894222 ^ var12));

                int var16 = 1979118029 ^ var12;
                throw new RuntimeException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1285275057) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (202157090 ^ var12)) {
                    int var10000 = 1082996423 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1455125951
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1112894581 ^ var12)) {
                        var10000 = 1915180663 ^ var12;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static void swap(int par0, int par1) {
        int var16 = 1798029697 ^ 684717038 ^ 206769296;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 2109339642) {
            var16 = 257012452 ^ var16;
            Minecraft var2 = mc;
            PlayerControllerMP var8 = var2.playerController;
            Minecraft var3 = mc;
            EntityPlayerSP var10 = var3.thePlayer;
            Container var11 = var10.inventoryContainer;
            int var12 = var11.windowId;
            int var4 = par0;
            int var5 = par1;
            byte var6 = (byte)(1088850969 ^ var16);
            Minecraft var7 = mc;
            EntityPlayerSP var13 = var7.thePlayer;
            ItemStack var9 = var8.windowClick(var12, var4, var5, var6, var13);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 120873178) {
                var16 = 90058987 ^ var16;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 120873178) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1506399828 ^ var16)) {
                        int var19 = 1521906402 ^ var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 767944578
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1353350309 ^ var16)) {
                            var19 = 340602665 ^ var16;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 2109339642) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (1558739738 ^ var16));

            int var10000 = 1286866143 ^ var16;
            throw new RuntimeException("double");
        }
    }

    public static void robustSwap(int par0, int par1) {
        int var70;
        label341: {
            label310: {
                label342: {
                    label321: {
                        var70 = 1736780651 ^ 1789157655 ^ 206769296;
                        label283:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 194131808) {
                            var70 ^= 2054449686;
                            Minecraft var2 = mc;
                            EntityPlayerSP var11 = var2.thePlayer;
                            Container var12 = var11.inventoryContainer;
                            int var13 = var12.windowId;
                            int var8 = var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -667850797) {
                                break label321;
                            }

                            var70 = 610512754 ^ var70;
                            byte var14 = (byte)(-1600488329 ^ var70);
                            int var9 = var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -80995262) {
                                break label342;
                            }

                            var70 = 645107108 ^ var70;
                            byte var15 = (byte)(-2031488557 ^ var70);
                            int var10 = var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -927960733) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -927960733) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (1078613813 ^ var70));

                                int var95 = 2053788519 ^ var70;
                                throw new IllegalAccessException("double");
                            }

                            label305: {
                                var70 = 1677371909 ^ var70;
                                int var16 = par1;
                                byte var3 = (byte)(451716109 ^ var70);
                                if (var16 >= var3) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -681238200) {
                                        break label310;
                                    }

                                    var70 = 956655322 ^ var70;
                                    int var17 = par1;
                                    byte var39 = (byte)(602522335 ^ var70);
                                    if (var17 <= var39) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 525211545) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 525211545) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (1007135624 ^ var70)) {
                                                    int var82 = 2046924536 ^ var70;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 2057964947
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                            == (611030513 ^ var70)) {
                                                        var82 = 579081708 ^ var70;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1643564456
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                == (717490324 ^ var70)) {
                                                            var82 = 1300674770 ^ var70;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        var70 = 1684405925 ^ var70;
                                        int var36 = par1;
                                        byte var48 = (byte)(1200372850 ^ var70);
                                        int var37 = var36 - var48;
                                        var9 = var37;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 1013047986) {
                                            break label342;
                                        }

                                        var70 = 714433607 ^ var70;
                                        int var38 = par0;
                                        var10 = var38;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 1758118027) {
                                            break label283;
                                        }

                                        label291:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var70)) {
                                                case 56719289:
                                                    var70 ^= 1925873290;
                                                    break label291;
                                                case 1385340133:
                                                default:
                                                    break label321;
                                                case 1508898250:
                                                    break label291;
                                                case 1632558652:
                                            }
                                        }

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var70) != 229180703) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var69) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var70)) {
                                                case -1643564456:
                                                    var70 = m973(var70, 794284561);
                                                    break;
                                                case -23513896:
                                                    var70 = 591778497 ^ var70;
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -457727279) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -457727279) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (367673625 ^ var70)
                                                );

                                                int var10000 = 1171786050 ^ var70;
                                                throw new IllegalAccessException("double");
                                            }

                                            var70 = 1348413365 ^ var70;
                                            break label305;
                                        }
                                    }

                                    var70 = 1517910369 ^ var70;
                                } else {
                                    label303:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var70)) {
                                            case 69887203:
                                                var70 ^= 1669078971;
                                                break label303;
                                            case 845048197:
                                            default:
                                                break label310;
                                            case 1260037730:
                                                break label303;
                                            case 1764980973:
                                        }
                                    }
                                }

                                int var18 = par0;
                                byte var40 = (byte)(2039528374 ^ var70);
                                if (var18 >= var40) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -863642477) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -863642477) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (1691381524 ^ var70));

                                        int var87 = 1515620822 ^ var70;
                                        throw new IOException("double");
                                    }

                                    var70 = 1021132343 ^ var70;
                                    int var19 = par0;
                                    byte var41 = (byte)(1162708361 ^ var70);
                                    if (var19 <= var41) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 711732522) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 711732522) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (1865950423 ^ var70));

                                            int var86 = 849013799 ^ var70;
                                            throw new IOException("double");
                                        }

                                        var70 = 1324292565 ^ var70;
                                        int var20 = par0;
                                        byte var42 = (byte)(195206228 ^ var70);
                                        int var21 = var20 - var42;
                                        var9 = var21;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 1561650048) {
                                            break label341;
                                        }

                                        var70 ^= 50494519;
                                        int var22 = par1;
                                        var10 = var22;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 1158087224) {
                                            break label342;
                                        }

                                        var70 = 1684616104 ^ var70;
                                    } else {
                                        var70 = m973(var70, 696538698);
                                    }
                                } else {
                                    var70 = 358180989 ^ var70;
                                }
                            }

                            int var23 = var9;
                            byte var43 = (byte)(-1825166320 ^ var70);
                            if (var23 != var43) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 1716428667) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 1716428667) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (254842531 ^ var70));

                                    int var88 = 1002619720 ^ var70;
                                    throw new IOException("double");
                                }

                                var70 = 2130181266 ^ var70;
                                Minecraft var24 = mc;
                                PlayerControllerMP var25 = var24.playerController;
                                int var44 = var8;
                                int var4 = var10;
                                int var5 = var9;
                                byte var6 = (byte)(306065279 ^ var70);
                                Minecraft var7 = mc;
                                EntityPlayerSP var58 = var7.thePlayer;
                                ItemStack var26 = var25.windowClick(var44, var4, var5, var6, var58);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1846445080) {
                                    label259:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var70)) {
                                            case 56127036:
                                                var70 ^= 2115934990;
                                                break label259;
                                            case 727388183:
                                                break;
                                            case 1516748528:
                                                break label259;
                                            case 1871997617:
                                            default:
                                                break label341;
                                        }
                                    }

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var70) != 25113022) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var68) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var70)) {
                                            case -1224391072:
                                                var70 = m973(var70, 88481068);
                                                break;
                                            case 1627759515:
                                                var70 ^= 2139488659;
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1657426176) {
                                        var70 = 2096362578 ^ var70;
                                        return;
                                    }
                                    break label341;
                                }
                            } else {
                                var70 = m973(var70, 631221006);
                                Minecraft var27 = mc;
                                PlayerControllerMP var28 = var27.playerController;
                                int var45 = var8;
                                int var49 = par0;
                                byte var52 = (byte)(1230403809 ^ var70);
                                byte var55 = (byte)(1230403809 ^ var70);
                                Minecraft var59 = mc;
                                EntityPlayerSP var60 = var59.thePlayer;
                                ItemStack var29 = var28.windowClick(var45, var49, var52, var55, var60);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1253295882) {
                                    var70 ^= 1048242021;
                                    Minecraft var30 = mc;
                                    PlayerControllerMP var31 = var30.playerController;
                                    int var46 = var8;
                                    int var50 = par1;
                                    byte var53 = (byte)(1999413124 ^ var70);
                                    byte var56 = (byte)(1999413124 ^ var70);
                                    Minecraft var61 = mc;
                                    EntityPlayerSP var62 = var61.thePlayer;
                                    ItemStack var32 = var31.windowClick(var46, var50, var53, var56, var62);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1184564189) {
                                        var70 = 648902984 ^ var70;
                                        Minecraft var33 = mc;
                                        PlayerControllerMP var34 = var33.playerController;
                                        int var47 = var8;
                                        int var51 = par0;
                                        byte var54 = (byte)(1367467724 ^ var70);
                                        byte var57 = (byte)(1367467724 ^ var70);
                                        Minecraft var63 = mc;
                                        EntityPlayerSP var64 = var63.thePlayer;
                                        ItemStack var35 = var34.windowClick(var47, var51, var54, var57, var64);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -1945160094) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -1224391072) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (283899888 ^ var70)) {
                                                    int var92 = 994781553 ^ var70;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -23513896
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                            == (1029923793 ^ var70)) {
                                                        var92 = 1923114160 ^ var70;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1945160094
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70)
                                                                == (1849698544 ^ var70)) {
                                                            var92 = 1646082110 ^ var70;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        var70 = 1054123902 ^ var70;
                                        return;
                                    }
                                    break label341;
                                }
                            }
                            break label342;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 1758118027) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (538801665 ^ var70)) {
                                int var80 = 178849049 ^ var70;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 194131808
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (1457510033 ^ var70)) {
                                    var80 = 1930999291 ^ var70;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -667850797) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (1455357643 ^ var70));

                    int var102 = 1017055997 ^ var70;
                    throw new IllegalAccessException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -1846445080) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (434469829 ^ var70)) {
                        int var96 = 1136531987 ^ var70;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1253295882
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (613685057 ^ var70)) {
                            var96 = 1445084150 ^ var70;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1013047986
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (2095282362 ^ var70)) {
                                var96 = 557697224 ^ var70;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1627759515
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (1407702740 ^ var70)) {
                                    var96 = 1156477072 ^ var70;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -80995262
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (1100198805 ^ var70)) {
                                        var96 = 92258053 ^ var70;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1158087224
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (280514906 ^ var70)) {
                                            var96 = 1863381566 ^ var70;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -681238200) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (112841206 ^ var70));

            int var85 = 913488531 ^ var70;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -1184564189) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (887568878 ^ var70)) {
                int var89 = 723902314 ^ var70;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1561650048
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (1004578184 ^ var70)) {
                    var89 = 1297890014 ^ var70;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1657426176
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (9903838 ^ var70)) {
                        var89 = 564078925 ^ var70;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    public static float getSwordStrength(ItemStack par0) {
        int var34;
        label76: {
            var34 = 1715943224 ^ 602699531 ^ 206769296;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 1338139930) {
                var34 = 1007616556 ^ var34;
                ItemStack var1 = par0;
                Item var6 = var1.getItem();
                byte var7 = var6 instanceof ItemSword;
                if (var7 == (1979141775 ^ var34)) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                            case 76504514:
                                var34 = 1459744340 ^ var34;
                                return 0.0F;
                            case 683030519:
                                return 0.0F;
                            case 1361496965:
                            default:
                                break label76;
                            case 1867174689:
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1346734981) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1346734981) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1129856181 ^ var34)) {
                            int var39 = 1421033222 ^ var34;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 397739737
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1191231217 ^ var34)) {
                                var39 = 1339922387 ^ var34;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                var34 ^= 751545432;
                ItemStack var8 = par0;
                Item var9 = var8.getItem();
                ItemSword var10 = (ItemSword)var9;
                ItemSword var3 = var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -907602246) {
                    break label76;
                }

                var34 = 1571828766 ^ var34;
                Enchantment var11 = Enchantment.sharpness;
                int var12 = var11.effectId;
                ItemStack var2 = par0;
                int var13 = EnchantmentHelper.getEnchantmentLevel(var12, var2);
                float var14 = var13;
                float var26 = 1.25F;
                float var15 = var14 * var26;
                float var4 = var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 610711112) {
                    var34 = 1935685791 ^ var34;
                    Enchantment var16 = Enchantment.fireAspect;
                    int var17 = var16.effectId;
                    ItemStack var27 = par0;
                    int var18 = EnchantmentHelper.getEnchantmentLevel(var17, var27);
                    float var19 = var18;
                    float var28 = 1.5F;
                    float var20 = var19 * var28;
                    float var5 = var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1083739469) {
                        var34 = 312719917 ^ var34;
                        ItemSword var21 = var3;
                        float var22 = var21.getDamageVsEntity();
                        float var29 = var4;
                        float var23 = var22 + var29;
                        float var30 = var5;
                        return var23 + var30;
                    }
                    break label76;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 712680411) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (413495245 ^ var34)) {
                    int var10000 = 1084117915 ^ var34;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 610711112
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (459699901 ^ var34)) {
                        var10000 = 2090253741 ^ var34;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 1338139930
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1607059921 ^ var34)) {
                            var10000 = 2063310219 ^ var34;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -907602246) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1169917999 ^ var34)) {
                int var41 = 1119363250 ^ var34;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1083739469
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1829827433 ^ var34)) {
                    var41 = 102154802 ^ var34;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    static {
        f1135[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1135[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1135[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f1135[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f1135[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f1135[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f1135[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f1135[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1135[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1135[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1135[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f1135[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f1135[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f1135[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1135[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(3187100129903581719L).nextInt();
        f1133 = 1037325490 ^ var3;
    }

    public static String guxfxxyxsx(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m972() {
        return new byte[]{
            109,
            107,
            80,
            8,
            109,
            17,
            122,
            17,
            21,
            22,
            120,
            52,
            46,
            91,
            98,
            68,
            32,
            1,
            93,
            59,
            55,
            13,
            78,
            74,
            110,
            71,
            104,
            63,
            77,
            6,
            110,
            107,
            82,
            98,
            12,
            81,
            17,
            23,
            106,
            74,
            94,
            94,
            83,
            88,
            99,
            113,
            7,
            2,
            111,
            33,
            89,
            103,
            113,
            40,
            30,
            28,
            71,
            90,
            41,
            24,
            124,
            75,
            64,
            37,
            118,
            86
        };
    }

    private static int m973(int par0, int par1) {
        return par1 ^ par0;
    }
}
