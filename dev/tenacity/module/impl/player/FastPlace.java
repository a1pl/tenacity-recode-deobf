package dev.tenacity.module.impl.player;


import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemStack;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class FastPlace extends Module {
    private NumberSetting f2946;
    private BooleanSetting f2947;
    private BooleanSetting f2948;
    private static int f2949;
    private transient int f2950;
    private static byte[] f2951 = m3116();
    private static String[] f2952 = new String[13];


    public void onMotionEvent(Location par0) {
        int var14 = 1361061413 ^ 475229249 ^ 20126651;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1644334842) {
            var14 ^= 207486272;
            FastPlace var2 = this;
            byte var5 = (byte)((var2.m3115()) ? 1 : 0);
            if (var5 != (1075686559 ^ var14)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 15557882) {
                    var14 ^= 1508901203;
                    Minecraft var6 = mc;
                    Minecraft var3 = mc;
                    int var7 = var3.rightClickDelayTimer;
                    FastPlace var4 = this;
                    NumberSetting var9 = var4.f2946;
                    Double var10 = var9.getValue();
                    int var11 = var10.intValue();
                    int var8 = Math.min(var7, var11);
                    var6.rightClickDelayTimer = var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -814911904) {
                        var14 = 1234246926 ^ var14;
                        return;
                    }
                }
            } else {
                label46:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                        case 205078121:
                            var14 = 274799709 ^ var14;
                            return;
                        case 241563217:
                            return;
                        case 504804896:
                        default:
                            break label46;
                        case 1984550972:
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 15557882) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (2086076360 ^ var14)) {
                int var10000 = 868496776 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1644334842
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (945084998 ^ var14)) {
                    var10000 = 1038218976 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -814911904
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1763233789 ^ var14)) {
                        var10000 = 159512952 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -2082109934
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (765331845 ^ var14)) {
                            var10000 = 839855751 ^ var14;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var6 = 1468552277 ^ 664747130 ^ 20126651;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1994154845) {
            var6 ^= 1663487475;
            Minecraft var1 = mc;
            byte var2 = (byte)(302169699 ^ var6);
            var1.rightClickDelayTimer = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1877609672) {
                var6 ^= 1201629664;
                FastPlace var3 = this;
                var3.onDisable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1393640390) {
                    var6 = 939759257 ^ var6;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1877609672) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (640462791 ^ var6)) {
                int var10000 = 1278881880 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1994154845
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1695270205 ^ var6)) {
                    var10000 = 1363285228 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1393640390
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (891510973 ^ var6)) {
                        var10000 = 103576821 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    private boolean m3115() {
        int var31 = 628522786 ^ 687136948 ^ 20126651;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1703682408) {
            var31 = 1081519896 ^ var31;
            Minecraft var1 = mc;
            EntityPlayerSP var3 = var1.thePlayer;
            if (var3 == null) {
                var31 = m3117(var31, 697541046);
                return (((byte)(1700039299 ^ var31)) != 0);
            }

            label229: {
                label228: {
                    label227:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1715034538) {
                        var31 = 29394730 ^ var31;
                        Minecraft var4 = mc;
                        EntityPlayerSP var5 = var4.thePlayer;
                        ItemStack var6 = var5.getCurrentEquippedItem();
                        if (var6 == null) {
                            var31 = 676538012 ^ var31;
                            return (((byte)(1700039299 ^ var31)) != 0);
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1748852986) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1748852986) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1877111223 ^ var31));

                            int var53 = 1109520047 ^ var31;
                            throw new RuntimeException("double");
                        }

                        var31 = 1701372175 ^ var31;
                        Minecraft var7 = mc;
                        EntityPlayerSP var8 = var7.thePlayer;
                        ItemStack var9 = var8.getCurrentEquippedItem();
                        Item var10 = var9.getItem();
                        if (var10 == null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1132095617) {
                                var31 = 1295763347 ^ var31;
                                return (((byte)(1700039299 ^ var31)) != 0);
                            }
                            break label228;
                        }

                        var31 = m3117(var31, 2100296894);
                        Minecraft var12 = mc;
                        EntityPlayerSP var13 = var12.thePlayer;
                        ItemStack var14 = var13.getCurrentEquippedItem();
                        Item var15 = var14.getItem();
                        Item var2 = var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1442476686) {
                            break label228;
                        }

                        label244: {
                            label245: {
                                var31 ^= 117878455;
                                FastPlace var16 = this;
                                BooleanSetting var17 = var16.f2947;
                                byte var18 = (byte)((var17.isEnabled()) ? 1 : 0);
                                if (var18 != (1380327193 ^ var31)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1842284342) {
                                        break label228;
                                    }

                                    var31 ^= 1064243371;
                                    Item var19 = var2;
                                    byte var20 = (byte)((var19 instanceof ItemBlock) ? 1 : 0);
                                    if (var20 != (1831407538 ^ var31)) {
                                        var31 ^= 1468217724;
                                        break label245;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1766358419) {
                                        break label228;
                                    }

                                    var31 ^= 518487544;
                                } else {
                                    var31 ^= 562589011;
                                }

                                FastPlace var21 = this;
                                BooleanSetting var22 = var21.f2948;
                                byte var23 = (byte)((var22.isEnabled()) ? 1 : 0);
                                if (var23 == (1942909514 ^ var31)) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                            case 6262433:
                                                var31 ^= 605140072;
                                                break label244;
                                            case 1287206369:
                                                break;
                                            case 1565274366:
                                                break label244;
                                            case 1755396002:
                                            default:
                                                break label229;
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1636593069) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 715412507) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1350315528 ^ var31)) {
                                            int var41 = 702296452 ^ var31;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1636593069
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (972263341 ^ var31)) {
                                                var41 = 1648883038 ^ var31;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                var31 ^= 965772425;
                                Item var24 = var2;
                                byte var25 = (byte)((var24 instanceof ItemSnowball) ? 1 : 0);
                                if (var25 == (1247737539 ^ var31)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1391965722) {
                                        break label227;
                                    }

                                    var31 ^= 1517326904;
                                    Item var26 = var2;
                                    byte var27 = (byte)((var26 instanceof ItemEgg) ? 1 : 0);
                                    if (var27 == (271475963 ^ var31)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                                case 156799848:
                                                    break label244;
                                                case 257553288:
                                                    var31 ^= 1207018201;
                                                    break label244;
                                                case 965794086:
                                                default:
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 723515515) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                            != (1867676314 ^ var31)
                                                    );

                                                    int var38 = 1121684463 ^ var31;
                                                    throw new RuntimeException("double");
                                                case 1340958788:
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -2123159592) {
                                        break label229;
                                    }

                                    var31 ^= 713314869;
                                } else {
                                    var31 ^= 1895088141;
                                }
                            }

                            byte var28 = (byte)(984233679 ^ var31);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -716065167) {
                                break label229;
                            }

                            label191:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                    case 27914373:
                                        var31 ^= 924178871;
                                    case 457439799:
                                        break label191;
                                    case 615475973:
                                    default:
                                        break label227;
                                    case 923629221:
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var31) != 178508357) {
                                    throw null;
                                }

                                throw new IllegalAccessException();
                            } catch (IllegalAccessException var32) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var31)) {
                                    case 723515515:
                                        var31 ^= 2013772316;
                                        break;
                                    case 1845459912:
                                        var31 = m3117(var31, 282831466);
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -350082920) {
                                var31 = 294562319 ^ var31;
                                return (var28 != 0);
                            }
                            break label229;
                        }

                        byte var54 = (byte)(1474283042 ^ var31);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1090637550) {
                            var31 = 1530210622 ^ var31;
                            return (var54 != 0);
                        }
                        break label228;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1391965722) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (138547789 ^ var31)) {
                            int var39 = 1217852972 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1715034538
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (15675709 ^ var31)) {
                                var39 = 792667144 ^ var31;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1090637550) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (666449541 ^ var31)) {
                        int var47 = 2127500554 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1766358419
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1334712639 ^ var31)) {
                            var47 = 1985729381 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1842284342
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (842475675 ^ var31)) {
                                var47 = 542017549 ^ var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1845459912
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1861796327 ^ var31)) {
                                    var47 = 67368684 ^ var31;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1442476686
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (614114450 ^ var31)) {
                                        var47 = 78409771 ^ var31;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1132095617
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (906841153 ^ var31)) {
                                            var47 = 783953519 ^ var31;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -2123159592) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (8373258 ^ var31)) {
                    int var43 = 1958306894 ^ var31;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -350082920
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (461993924 ^ var31)) {
                        var43 = 1810392763 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -716065167
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (2141448640 ^ var31)) {
                            var43 = 1125583298 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1733785824
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1418690452 ^ var31)) {
                                var43 = 1368306329 ^ var31;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1703682408) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1860362669 ^ var31));

            int var10000 = 1870655508 ^ var31;
            throw new RuntimeException("double");
        }
    }

    public FastPlace() {
        super("FastPlace", Category.PLAYER, "place blocks fast");
        int var38 = 284777876 ^ 103934639;
        
        String var2 = "FastPlace";
        Category var3 = Category.PLAYER;
        String var4 = "place blocks fast";
        
        var38 = m3117(var38, 1161685772);
        var38 = 727503115 ^ 224532620 ^ Integer.parseInt("1976276400");
        this.f2950 = 651547400 ^ f2949;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var38)) {
                case 44773727:
                    var38 ^= 1066157837;
                case 919470822:
                    var38 = 657338720 ^ var38;
                    FastPlace var13 = this;
                    String var22 = "Ticks";
                    double var5 = 0.0;
                    double var7 = 4.0;
                    double var9 = 0.0;
                    double var11 = 1.0;
                    NumberSetting var17 = new NumberSetting(var22, var5, var7, var9, var11);
                    var13.f2946 = var17;
                    var38 = 1140280939 ^ var38;
                    FastPlace var14 = this;
                    String var23 = "Blocks";
                    boolean var28 = true;
                    BooleanSetting var18 = new BooleanSetting(var23, var28);
                    var14.f2947 = var18;
                    var38 = 2098225891 ^ var38;
                    FastPlace var15 = this;
                    String var24 = "Projectiles";
                    boolean var29 = true;
                    BooleanSetting var19 = new BooleanSetting(var24, var29);
                    var15.f2948 = var19;
                    var38 = 690148964 ^ var38;
                    FastPlace var16 = this;
                    byte var20 = 3;
                    Setting[] var21 = new Setting[var20];
                    byte var25 = 0;
                    FastPlace var30 = this;
                    NumberSetting var31 = var30.f2946;
                    var21[var25] = var31;
                    byte var26 = 1;
                    FastPlace var32 = this;
                    BooleanSetting var33 = var32.f2947;
                    var21[var26] = var33;
                    byte var27 = 2;
                    FastPlace var34 = this;
                    BooleanSetting var35 = var34.f2948;
                    var21[var27] = var35;
                    var16.addSettings(var21);
                    var38 = 1172959391 ^ var38;
                    return;
                case 1211988374:
                default:
                    throw new IllegalAccessException();
                case 1975952381:
            }
        }
    }

    static {
        f2952[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f2952[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f2952[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f2952[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f2952[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f2952[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f2952[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f2952[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f2952[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f2952[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f2952[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f2952[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f2952[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(-6636640188283683488L).nextInt();
        f2949 = 1710593646 ^ var3;
    }

    public static String udkmldcaxw(byte[] par0, int par1) {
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
            byte[] var27 = f2951;
            int var31 = var7;
            byte[] var34 = f2951;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m3116() {
        return new byte[]{79, 31, 20, 109, 5, 88, 27, 120, 96, 40, 14, 54};
    }

    private static int m3117(int par0, int par1) {
        return par1 ^ par0;
    }
}
