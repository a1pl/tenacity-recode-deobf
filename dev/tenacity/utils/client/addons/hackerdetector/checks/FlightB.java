package dev.tenacity.utils.client.addons.hackerdetector.checks;

import dev.tenacity.utils.client.addons.hackerdetector.Detection;
import dev.tenacity.utils.client.addons.hackerdetector.Category;
import dev.tenacity.utils.client.addons.hackerdetector.utils.MovementUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class FlightB extends Detection {
    private static int f1723;
    private transient int f1724;
    private static String[] f1725 = new String[17];

    public FlightB() {
        super("Flight B", Category.MOVEMENT);
        int var6 = 1453172567 ^ 152446693;
        
        String var2 = "Flight B";
        Category var3 = Category.MOVEMENT;
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var6)) {
                case 152966339:
                    var6 = 1973339522 ^ var6;
                case 1697919162:
                    var6 = 1388103948 ^ 598213462 ^ Integer.parseInt("1526828650");
                    this.f1724 = 1687684866 ^ f1723;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var6)) {
                            case 25763336:
                                var6 ^= 1044587100;
                                break label25;
                            case 382281227:
                            default:
                                throw new IOException();
                            case 586343349:
                                break;
                            case 2027475641:
                                break label25;
                        }
                    }
                case 837934433:
                    break;
                case 1585818335:
                default:
                    throw new IOException();
            }
        }

        var6 = 1273016778 ^ var6;
    }

    @Override
    public boolean runCheck(EntityPlayer par0) {
        int var16;
        label132: {
            var16 = 2074134960 ^ 985104382 ^ 1935362116;
            label113:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1838682031) {
                var16 ^= 44787930;
                EntityPlayer var2 = par0;
                int var6 = var2.airTicks;
                byte var3 = (byte)(820483780 ^ var16);
                if (var6 > var3) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -2026064255) {
                        break label132;
                    }

                    var16 ^= 759339121;
                    EntityPlayer var7 = par0;
                    double var8 = var7.motionY;
                    double var4 = 0.0;
                    double var31;
                    int var10 = (var31 = var8 - var4) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
                    if (var10 == (497356449 ^ var16)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -316115704) {
                            break label132;
                        }

                        var16 ^= 396400453;
                        EntityPlayer var11 = par0;
                        byte var12 = (byte)((MovementUtils.isMoving(var11)) ? 1 : 0);
                        if (var12 != (168139236 ^ var16)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1345113888) {
                                break label132;
                            }

                            var16 = 1002869697 ^ var16;
                            byte var13 = (byte)(834865700 ^ var16);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1911008983) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1911008983) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (1890880861 ^ var16));

                                int var10000 = 1706482239 ^ var16;
                                throw new RuntimeException("double");
                            }

                            var16 = 248102509 ^ var16;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var16) != 170164801) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var17) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var16)) {
                                    case -128605631:
                                        var16 = 1188042112 ^ var16;
                                        break;
                                    case 639332936:
                                        var16 = 2098843521 ^ var16;
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -824897981) {
                                var16 = m1533(var16, 1100961039);
                                return (var13 != 0);
                            }
                            break label113;
                        }

                        var16 ^= 569493024;
                    } else {
                        label119:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                                case 158323186:
                                    var16 ^= 911298917;
                                case 233951973:
                                    break label119;
                                case 559567657:
                                default:
                                    break label113;
                                case 673981399:
                            }
                        }
                    }
                } else {
                    var16 = m1533(var16, 454281492);
                }

                byte var32 = (byte)(737435588 ^ var16);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1604517409) {
                    var16 = 330410755 ^ var16;
                    return (var32 != 0);
                }
                break label132;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1838682031) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (2026631014 ^ var16)) {
                    int var22 = 1370847725 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 639332936
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (485026894 ^ var16)) {
                        var22 = 1346161781 ^ var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -824897981
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1313528417 ^ var16)) {
                            var22 = 384378702 ^ var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -128605631
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1005066376 ^ var16)) {
                                var22 = 1432130055 ^ var16;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1345113888) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (230781336 ^ var16)) {
                int var26 = 311019773 ^ var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -2026064255
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (501186665 ^ var16)) {
                    var26 = 2033530148 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1604517409
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1429531838 ^ var16)) {
                        var26 = 1790531452 ^ var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -316115704
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1972797614 ^ var16)) {
                            var26 = 128295320 ^ var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1037064647
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (967467783 ^ var16)) {
                                var26 = 1770201127 ^ var16;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        f1725[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1725[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1725[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1725[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1725[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1725[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1725[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1725[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1725[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1725[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1725[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1725[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1725[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1725[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1725[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1725[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1725[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(2729132687088646238L).nextInt();
        f1723 = -435969158 ^ var3;
    }

    public static String mejpztnqtw(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1532() {
        return new byte[]{
            23,
            110,
            75,
            88,
            41,
            66,
            57,
            122,
            74,
            37,
            127,
            22,
            52,
            40,
            98,
            102,
            116,
            78,
            41,
            114,
            101,
            31,
            65,
            2,
            41,
            102,
            49,
            18,
            35,
            75,
            111,
            114,
            109,
            82,
            120,
            48,
            117,
            7,
            80,
            124,
            2,
            80,
            83,
            71,
            11,
            36,
            86,
            73,
            84,
            109,
            1,
            9,
            57,
            119,
            57,
            40,
            118,
            59,
            79,
            101,
            20,
            41,
            88,
            2
        };
    }

    private static int m1533(int par0, int par1) {
        return par1 ^ par0;
    }
}
