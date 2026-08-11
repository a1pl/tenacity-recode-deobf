package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class C76 extends C73 {
    private static int f417;
    private transient int f418;
    private static String[] f419 = new String[15];

    public C76() {
        super("AntiInvis", C16.EXPLOIT, "Shows invisible people");
        int var7 = 1895174857 ^ 815542970;
        
        String var2 = "AntiInvis";
        C16 var3 = C16.EXPLOIT;
        String var4 = "Shows invisible people";
        
        var7 = m289(var7, 34173443);
        var7 = 986373964 ^ 879606499 ^ Integer.parseInt("1287927775");
        this.f418 = 900816851 ^ f417;
        var7 = m289(var7, 1044407297);
        var7 = 1393258564 ^ var7;
    }

    @Override
    public void onMotionEvent(C108 par0) {
        int var11 = 653799762 ^ 1112113664 ^ 1596585466;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -591252159) {
            var11 = 601649866 ^ var11;
            Minecraft var2 = mc;
            WorldClient var4 = var2.theWorld;
            List var5 = var4.playerEntities;
            Stream var6 = var5.stream();
            Predicate var3 = par0x -> {
                int var10;
                var10 = 282206047 ^ 1718761151 ^ 1788389929;
                label110:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -507240888) {
                    var10 = 1677963185 ^ var10;
                    EntityPlayer var1 = par0x;
                    Minecraft var2x = mc;
                    EntityPlayerSP var6x = var2x.thePlayer;
                    if (var1 != var6x) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1042717757) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1042717757) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (904186056 ^ var10));

                            int var24 = 1853817286 ^ var10;
                            throw new IOException("double");
                        }

                        var10 = 1041624688 ^ var10;
                        EntityPlayer var3x = par0x;
                        Potion var7x = Potion.invisibility;
                        byte var4x = var3x.isPotionActive(var7x);
                        if (var4x != (1177469448 ^ var10)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 829820994) {
                                var10 ^= 1962081717;
                                byte var5x = (byte)(853295036 ^ var10);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1763574295) {
                                    var10 = m289(var10, 498115828);

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var10) != 199377841) {
                                            throw null;
                                        }

                                        throw new IllegalAccessException();
                                    } catch (IllegalAccessException var11x) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var10)) {
                                            case -376409805:
                                                var10 = 2087395127 ^ var10;
                                                break;
                                            case 2070207049:
                                                var10 = m289(var10, 775260760);
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 180914312) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 180914312) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1230399475 ^ var10));

                                            int var23 = 21111567 ^ var10;
                                            throw new RuntimeException("double");
                                        }

                                        var10 = 763238751 ^ var10;
                                        return (boolean)var5x;
                                    }
                                }
                            }
                            break label110;
                        }

                        var10 = 920725108 ^ var10;
                    } else {
                        var10 = m289(var10, 150259716);
                    }

                    byte var26 = (byte)(1892672636 ^ var10);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -2038488093) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -2038488093) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (2099079121 ^ var10));

                        int var25 = 841740651 ^ var10;
                        throw new IOException("double");
                    }

                    var10 = 1558768690 ^ var10;
                    return (boolean)var26;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 2070207049) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (760910125 ^ var10)) {
                        int var10000x = 856382712 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1763574295
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2003570705 ^ var10)) {
                            var10000x = 1740875511 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 829820994
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1342751274 ^ var10)) {
                                var10000x = 665860192 ^ var10;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -507240888
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1712256161 ^ var10)) {
                                    var10000x = 1440316136 ^ var10;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -376409805
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (434094243 ^ var10)) {
                                        var10000x = 1361636187 ^ var10;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1631076977
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1935220581 ^ var10)) {
                                            var10000x = 2044236062 ^ var10;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            };
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1037982960) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1770943635) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (304219950 ^ var11)) {
                        int var16 = 581377461 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1037982960
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1669655635 ^ var11)) {
                            var16 = 2031727338 ^ var11;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            var11 = 1001750249 ^ var11;
            Stream var7 = var6.filter(var3);
            Consumer var8 = par0x -> {
                int var8x = 1301375271 ^ 1926506620 ^ 1788389929;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == -1360045166) {
                    var8x ^= 2143080839;
                    EntityPlayer var1 = par0x;
                    Potion var2x = Potion.invisibility;
                    int var4x = var2x.getId();
                    var1.removePotionEffect(var4x);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == 1393153961) {
                        var8x = 608851098 ^ var8x;
                        EntityPlayer var3x = par0x;
                        byte var5x = (byte)(237727343 ^ var8x);
                        var3x.setInvisible((boolean)var5x);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == 1901818744) {
                            var8x = 719754277 ^ var8x;
                            return;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) != 1901818744) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) != (1616218249 ^ var8x));

                        int var13x = 1113121180 ^ var8x;
                        throw new RuntimeException("double");
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) != -1360045166) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (1152188392 ^ var8x)) {
                        int var10000x = 1420110124 ^ var8x;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == 644862545
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (552677776 ^ var8x)) {
                            var10000x = 262935445 ^ var8x;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == 1393153961
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (1478414414 ^ var8x)) {
                                var10000x = 1721686369 ^ var8x;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            };
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 529159257) {
                var11 ^= 1522137936;
                var7.forEach(var8);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -901411109) {
                    var11 = 343506761 ^ var11;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -901411109) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1989459367 ^ var11)) {
                int var10000 = 738674241 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 529159257
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (827097110 ^ var11)) {
                    var10000 = 1558406297 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -591252159
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1658653487 ^ var11)) {
                        var10000 = 582709520 ^ var11;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    static {
        f419[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f419[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f419[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f419[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f419[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f419[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f419[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f419[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f419[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f419[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f419[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f419[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f419[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f419[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f419[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(-5094897980497467774L).nextInt();
        f417 = 1915517603 ^ var3;
    }

    public static String fawapcroth(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m288() {
        return new byte[]{
            51,
            48,
            29,
            111,
            90,
            51,
            112,
            50,
            103,
            87,
            104,
            122,
            113,
            65,
            8,
            78,
            111,
            92,
            85,
            38,
            88,
            101,
            110,
            36,
            12,
            109,
            50,
            123,
            48,
            21,
            44,
            59,
            15,
            42,
            48,
            44,
            71,
            111,
            60,
            52,
            103,
            72,
            82,
            103,
            14,
            78,
            111,
            82,
            103,
            39,
            21,
            56,
            36,
            6,
            95,
            73,
            96,
            63,
            94,
            39,
            29,
            123,
            104,
            1,
            116,
            13,
            23,
            77,
            38,
            26,
            112,
            110,
            120,
            48,
            15,
            55,
            49,
            84,
            52,
            64,
            91,
            2,
            41,
            127,
            47,
            12,
            57,
            71,
            108
        };
    }

    private static int m289(int par0, int par1) {
        return par0 ^ par1;
    }
}
