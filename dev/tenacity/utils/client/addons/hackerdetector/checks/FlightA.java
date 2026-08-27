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

public class FlightA extends Detection {
    private static int f1023;
    private transient int f1024;
    private static byte[] f1025 = m912();
    private static String[] f1026 = new String[19];

    public FlightA() {
        super("Flight A", Category.MOVEMENT);
        int var6 = 535703544 ^ 119403438;
        
        String var2 = "Flight A";
        Category var3 = Category.MOVEMENT;
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var6)) {
                case 5792277:
                    var6 = 81683017 ^ var6;
                case 1121017769:
                    var6 = 1686385443 ^ 1239646397 ^ Integer.parseInt("826936705");
                    this.f1024 = 1747653978 ^ f1023;
                    var6 = m913(var6, 1665469060);
                    var6 = 2032130337 ^ var6;
                    return;
                case 91310822:
                    break;
                case 1580198621:
                default:
                    throw new IOException();
            }
        }
    }

    @Override
    public boolean runCheck(EntityPlayer par0) {
        int var15 = 216468930 ^ 1891754546 ^ 959305096;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 676975554) {
            label125: {
                label124: {
                    var15 = 1228543485 ^ var15;
                    EntityPlayer var2 = par0;
                    byte var5 = (byte)((var2.onGround) ? 1 : 0);
                    if (var5 == (204550021 ^ var15)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1636400168) {
                            break label125;
                        }

                        var15 ^= 492502038;
                        EntityPlayer var6 = par0;
                        double var7 = var6.motionY;
                        double var3 = 0.0;
                        double var31;
                        int var9 = (var31 = var7 - var3) == 0.0 ? 0 : (var31 < 0.0 ? -1 : 1);
                        if (var9 == (292279187 ^ var15)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1956733800) {
                                break label125;
                            }

                            var15 = 1814622958 ^ var15;
                            EntityPlayer var10 = par0;
                            byte var11 = (byte)((MovementUtils.isMoving(var10)) ? 1 : 0);
                            if (var11 != (2101551485 ^ var15)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -367457301) {
                                    break label124;
                                }

                                var15 ^= 873076514;
                                byte var12 = (byte)(1229534814 ^ var15);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1246343930) {
                                    break label124;
                                }

                                var15 = 1070866167 ^ var15;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var15) != 97519704) {
                                        throw null;
                                    }

                                    throw new IllegalAccessException();
                                } catch (IllegalAccessException var16) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var15)) {
                                        case -2051675821:
                                            var15 = m913(var15, 1781602989);
                                            break;
                                        case -1259780797:
                                            var15 = m913(var15, 1813679919);
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -734184392) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -734184392) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1529386312 ^ var15));

                                        int var23 = 1542353527 ^ var15;
                                        throw new IllegalAccessException("double");
                                    }
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                                        case 57069074:
                                            var15 = 215103648 ^ var15;
                                            return (var12 != 0);
                                        case 1308152376:
                                            break;
                                        case 1421139143:
                                            return (var12 != 0);
                                        case 1560268149:
                                        default:
                                            break label124;
                                    }
                                }
                            }

                            var15 ^= 958397480;
                        } else {
                            var15 = m913(var15, 1429671622);
                        }
                    } else {
                        var15 = m913(var15, 1215165136);
                    }

                    byte var32 = (byte)(1146936661 ^ var15);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 585558698) {
                        var15 = 1376338546 ^ var15;
                        return (var32 != 0);
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 585558698) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1544137442 ^ var15)) {
                        int var28 = 386462749 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1246343930
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (6995415 ^ var15)) {
                            var28 = 330227357 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -367457301
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1429484927 ^ var15)) {
                                var28 = 1005089588 ^ var15;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -2051675821) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (312614724 ^ var15)) {
                    int var24 = 34983405 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1956733800
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1585284935 ^ var15)) {
                        var24 = 1292983312 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1636400168
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (459358250 ^ var15)) {
                            var24 = 111560289 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1297286856
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1290135701 ^ var15)) {
                                var24 = 333072763 ^ var15;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 676975554) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (210953355 ^ var15)) {
                    int var10000 = 130192327 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1259780797
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1762860893 ^ var15)) {
                        var10000 = 240697452 ^ var15;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    static {
        f1026[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1026[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f1026[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f1026[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f1026[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f1026[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f1026[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f1026[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f1026[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f1026[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f1026[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1026[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1026[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f1026[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f1026[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f1026[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f1026[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f1026[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f1026[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(1892235654266819785L).nextInt();
        f1023 = -919047785 ^ var3;
    }

    public static String vpnajyhyqw(byte[] par0, int par1) {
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
            byte[] var27 = f1025;
            int var31 = var7;
            byte[] var34 = f1025;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m912() {
        return new byte[]{
            54,
            51,
            22,
            99,
            118,
            32,
            34,
            71,
            63,
            31,
            90,
            15,
            62,
            5,
            120,
            23,
            65,
            2,
            109,
            107,
            15,
            18,
            89,
            74,
            79,
            115,
            12,
            50,
            7,
            17,
            112,
            62,
            23,
            68,
            36,
            89
        };
    }

    private static int m913(int par0, int par1) {
        return par0 ^ par1;
    }
}
