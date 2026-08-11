package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class C379 extends C259 {
    private static int f2358;
    private transient int f2359;
    private static byte[] f2360 = m2379();
    private static String[] f2361 = new String[18];

    public C379() {
        super("vclip", "vertical clip", ".vclip [distance]", new String[var5]);
        int var9 = 570180401 ^ 1712368475;
        
        String var2 = "vclip";
        String var3 = "vertical clip";
        String var4 = ".vclip [distance]";
        byte var5 = 0;
        String[] var6 = new String[var5];
        
        var9 = m2382(var9, 1685027983);
        var9 = 1529485785 ^ 679472573 ^ Integer.parseInt("1356226689");
        this.f2359 = 170754104 ^ f2358;
        var9 = 651551809 ^ var9;
        var9 = 790299043 ^ var9;
    }

    @Override
    public void execute(String[] par0) {
        int var47 = 1038882565 ^ 1608542603 ^ 810201640;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1841928910) {
            label222: {
                label208: {
                    var47 = 1191183129 ^ var47;
                    String[] var2 = par0;
                    int var9 = var2.length;
                    byte var3 = (byte)(356962238 ^ var47);
                    if (var9 != var3) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1439269384) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1439269384) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1288582838 ^ var47));

                            int var71 = 1214187676 ^ var47;
                            throw new RuntimeException("double");
                        }

                        var47 = 1927898770 ^ var47;
                        C379 var20 = this;
                        var20.usage();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1031620971) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1031620971) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1365792802 ^ var47));

                            int var70 = 1593409214 ^ var47;
                            throw new IOException("double");
                        }

                        var47 = 1529653312 ^ var47;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var47) != 87944768) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var49) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                case -468186263:
                                    var47 = 1927941101 ^ var47;
                                    break;
                                case -31100560:
                                    var47 = m2382(var47, 1370334382);
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1934119938) {
                            var47 = m2382(var47, 79054252);
                            return;
                        }
                    } else {
                        label207: {
                            var47 = m2382(var47, 926067406);

                            try {
                                C379 var10 = this;
                                Minecraft var11 = var10.mc;
                                EntityPlayerSP var12 = var11.thePlayer;
                                C379 var21 = this;
                                Minecraft var22 = var21.mc;
                                EntityPlayerSP var23 = var22.thePlayer;
                                double var24 = var23.posX;
                                C379 var5 = this;
                                Minecraft var32 = var5.mc;
                                EntityPlayerSP var33 = var32.thePlayer;
                                double var34 = var33.posY;
                                String[] var6 = par0;
                                byte var7 = (byte)(578053489 ^ var47);
                                String var38 = var6[var7];
                                double var39 = Double.parseDouble(var38);
                                double var36 = var34 + var39;
                                C379 var41 = this;
                                Minecraft var42 = var41.mc;
                                EntityPlayerSP var43 = var42.thePlayer;
                                double var44 = var43.posZ;
                                var12.setPosition(var24, var36, var44);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 329460617) {
                                    break label207;
                                }

                                var47 ^= 642757200;
                                StringBuilder var13 = new StringBuilder();
                                String var26 = tpazucxzjn(m2380(), var47);
                                StringBuilder var14 = var13.append(var26);
                                String[] var27 = par0;
                                byte var4 = (byte)(71030561 ^ var47);
                                String var28 = var27[var4];
                                double var29 = Double.parseDouble(var28);
                                StringBuilder var15 = var14.append(var29);
                                String var31 = tpazucxzjn(m2381(), var47);
                                StringBuilder var16 = var15.append(var31);
                                String var17 = var16.toString();
                                C129.print(var17);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 568244488) {
                                    break label208;
                                }

                                var47 ^= 1463712624;
                            } catch (NumberFormatException var50) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                    case 329460617:
                                        var47 = 1997174992 ^ var47;
                                        break;
                                    case 568244488:
                                        var47 = 1363528320 ^ var47;
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1410274038) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1410274038) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1457745315 ^ var47));

                                    int var61 = 918565954 ^ var47;
                                    throw new IOException("double");
                                }

                                var47 = 1577437029 ^ var47;
                                C379 var19 = this;
                                var19.usage();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1541330464) {
                                    var47 = 1101305320 ^ var47;
                                    return;
                                }
                                break label222;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1741856118) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1741856118) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1228672241 ^ var47)) {
                                        int var65 = 2044958581 ^ var47;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1934138623
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1605460026 ^ var47)) {
                                            var65 = 1784918858 ^ var47;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }

                            var47 = 856168546 ^ var47;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var47) != 169536815) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var48) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                    case -1934138623:
                                        var47 = 1760851704 ^ var47;
                                        break;
                                    case 7184795:
                                        var47 = 963587755 ^ var47;
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -887827262) {
                                var47 = 331208116 ^ var47;
                                return;
                            }
                            break label222;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 329460617) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (456080762 ^ var47)) {
                            int var68 = 720339922 ^ var47;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1934119938
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (897878019 ^ var47)) {
                                var68 = 1975090283 ^ var47;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 568244488) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (144307455 ^ var47));

                int var67 = 621350517 ^ var47;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 7184795) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1792972701 ^ var47)) {
                    int var62 = 1832668469 ^ var47;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -887827262
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1722735697 ^ var47)) {
                        var62 = 115126182 ^ var47;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1541330464
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2086114290 ^ var47)) {
                            var62 = 1662394926 ^ var47;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1841928910) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1623786276 ^ var47));

            int var10000 = 2050769848 ^ var47;
            throw new IllegalAccessException("double");
        }
    }

    static {
        f2361[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2361[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-2743810693769294573L).nextInt();
        f2358 = 497395178 ^ var3;
    }

    public static String tpazucxzjn(byte[] par0, int par1) {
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
            byte[] var27 = f2360;
            int var31 = var7;
            byte[] var34 = f2360;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m2379() {
        return new byte[]{
            17,
            81,
            97,
            43,
            116,
            65,
            87,
            103,
            57,
            51,
            101,
            88,
            26,
            121,
            26,
            97,
            18,
            31,
            1,
            50,
            18,
            74,
            61,
            86,
            53,
            89,
            74,
            7,
            45,
            88,
            106,
            45,
            66,
            27,
            14,
            44,
            23,
            103,
            40,
            4,
            15,
            96,
            57,
            1,
            15,
            8,
            55,
            30,
            10,
            3,
            2,
            114,
            4,
            18,
            97,
            90,
            59,
            73,
            98,
            80,
            121,
            22,
            58,
            126,
            3,
            115,
            63,
            6,
            123,
            42,
            114,
            45,
            4,
            42,
            51,
            34,
            97,
            68,
            19,
            76,
            42,
            53,
            127,
            51,
            79,
            116,
            101,
            95,
            108,
            57,
            52,
            113,
            63
        };
    }

    private static byte[] m2380() {
        return new byte[]{-40, -97, 81, 91, 68, 24, 97, 63, 14, 114, 85, 27, 42, 41, 44, 52, 37, 14};
    }

    private static byte[] m2381() {
        return new byte[]{-40, -97, 81, 56, 68, 22, 97, 58, 14, 109, 85, 8, 42, 39, 44, 35, 37, 15};
    }

    private static int m2382(int par0, int par1) {
        return par0 ^ par1;
    }
}
