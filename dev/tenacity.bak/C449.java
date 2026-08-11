package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.Timer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class C449 extends C73 {
    private int f2821;
    private static int f2822;
    private transient int f2823;
    private static String[] f2824 = new String[17];

    public C449() {
        super("ResetVL", C16.EXPLOIT, "Unflags you on servers");
        int var7 = 1935747376 ^ 617237882;
        
        String var2 = "ResetVL";
        C16 var3 = C16.EXPLOIT;
        String var4 = "Unflags you on servers";
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                case 165430756:
                    var7 = 1809655317 ^ var7;
                case 1965287855:
                    var7 = 1155518307 ^ 1326934731 ^ Integer.parseInt("935258103");
                    this.f2823 = 718138933 ^ f2822;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                            case 86318318:
                                var7 ^= 1093739946;
                                break label25;
                            case 491644010:
                                break;
                            case 856585335:
                                break label25;
                            case 1280851860:
                            default:
                                throw new IOException();
                        }
                    }
                case 248135890:
                default:
                    throw new IOException();
                case 1487773448:
            }
        }

        var7 = 101747562 ^ var7;
    }

    @Override
    public void onMotionEvent(C108 par0) {
        int var51 = 727118759 ^ 1370105554 ^ 1288327464;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1313594647) {
            label163: {
                label178: {
                    var51 = 1278940894 ^ var51;
                    Minecraft var2 = mc;
                    EntityPlayerSP var5 = var2.thePlayer;
                    Minecraft var3 = mc;
                    EntityPlayerSP var26 = var3.thePlayer;
                    float var4 = 0.1F;
                    var26.cameraPitch = var4;
                    var5.cameraYaw = var4;
                    label160:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -798190565) {
                        var51 = 1936737411 ^ var51;
                        Minecraft var6 = mc;
                        EntityPlayerSP var7 = var6.thePlayer;
                        byte var8 = var7.onGround;
                        if (var8 != (159241728 ^ var51)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1273933824) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1273933824) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (1442270592 ^ var51));

                                int var61 = 949571781 ^ var51;
                                throw new IllegalAccessException("double");
                            }

                            var51 = 1236269354 ^ var51;
                            C449 var9 = this;
                            int var10 = var9.f2821;
                            byte var27 = (byte)(1087516467 ^ var51);
                            if (var10 <= var27) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 110197074) {
                                    break label178;
                                }

                                var51 = 26282661 ^ var51;
                                Minecraft var11 = mc;
                                EntityPlayerSP var12 = var11.thePlayer;
                                double var28 = 0.11;
                                var12.motionY = var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 169421946) {
                                    break label160;
                                }

                                var51 = 116031355 ^ var51;
                                C449 var13 = this;
                                int var30 = var13.f2821;
                                byte var40 = (byte)(1202281205 ^ var51);
                                int var31 = var30 + var40;
                                var13.f2821 = var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1028315042) {
                                    break label163;
                                }

                                var51 = 591600316 ^ var51;
                            } else {
                                var51 = m2840(var51, 607678306);
                            }
                        } else {
                            var51 = 1838650952 ^ var51;
                        }

                        C449 var14 = this;
                        int var15 = var14.f2821;
                        byte var32 = (byte)(1693073489 ^ var51);
                        if (var15 <= var32) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 659685955) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 659685955) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (252838697 ^ var51));

                                int var66 = 620718554 ^ var51;
                                throw new IllegalAccessException("double");
                            }

                            var51 = 2008948042 ^ var51;
                            Minecraft var16 = mc;
                            EntityPlayerSP var17 = var16.thePlayer;
                            double var18 = var17.posY;
                            Minecraft var41 = mc;
                            EntityPlayerSP var42 = var41.thePlayer;
                            double var43 = var42.posY;
                            int var45 = (int)var43;
                            double var46 = var45;
                            double var20 = var18 - var46;
                            double var48 = 0.2;
                            double var72;
                            int var22 = (var72 = var20 - var48) == 0.0 ? 0 : (var72 < 0.0 ? -1 : 1);
                            if (var22 >= (324295938 ^ var51)) {
                                var51 = 715608713 ^ var51;
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1700599792) {
                                var51 ^= 1907346113;
                                Minecraft var23 = mc;
                                EntityPlayerSP var24 = var23.thePlayer;
                                Minecraft var33 = mc;
                                EntityPlayerSP var34 = var33.thePlayer;
                                double var35 = var34.posY;
                                int var37 = (int)var35;
                                double var38 = var37;
                                var24.posY = var38;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 400342555) {
                                    var51 = m2840(var51, 444125772);

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var51) != 159264326) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var52) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var51)) {
                                            case -1004917637:
                                                var51 = 713676329 ^ var51;
                                                break;
                                            case -141152557:
                                                var51 = 754472572 ^ var51;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1873502926) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var51)) {
                                                case 214105444:
                                                default:
                                                    break label163;
                                                case 250883099:
                                                    var51 = 1811520557 ^ var51;
                                                    return;
                                                case 964503340:
                                                    break;
                                                case 1075311615:
                                                    return;
                                            }
                                        }
                                    }
                                    break label178;
                                }
                            }
                        } else {
                            var51 = 2062258506 ^ var51;
                            C449 var25 = this;
                            var25.toggle();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -267483120) {
                                var51 = 670228105 ^ var51;
                                return;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -798190565) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1198843230 ^ var51)) {
                            int var67 = 30070760 ^ var51;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1700599792
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1190526878 ^ var51)) {
                                var67 = 2043521038 ^ var51;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 169421946
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1419248867 ^ var51)) {
                                    var67 = 912032322 ^ var51;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -267483120
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1914977234 ^ var51)) {
                                        var67 = 1719601480 ^ var51;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == 400342555
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (1790325080 ^ var51)) {
                                            var67 = 813732738 ^ var51;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 110197074) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (6702761 ^ var51)) {
                        int var62 = 1993841472 ^ var51;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -812090279
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (394956557 ^ var51)) {
                            var62 = 894861883 ^ var51;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == -1873502926
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) == (504957706 ^ var51)) {
                                var62 = 890307918 ^ var51;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != 1028315042) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (1717020149 ^ var51));

            int var65 = 1702337376 ^ var51;
            throw new RuntimeException("double");
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != -1313594647) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var51) != (1079123950 ^ var51));

            int var10000 = 1876600865 ^ var51;
            throw new IOException("double");
        }
    }

    @Override
    public void onEnable() {
        int var6 = 327979852 ^ 1935368778 ^ 1288327464;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1626145137) {
            var6 = 642839718 ^ var6;
            C449 var1 = this;
            byte var2 = (byte)(172840072 ^ var6);
            var1.f2821 = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1382720576) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1382720576) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (1232624738 ^ var6));

                int var10 = 1144857830 ^ var6;
                throw new IOException("double");
            }

            var6 = 1199536016 ^ var6;
            C449 var3 = this;
            var3.onEnable();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1771116738) {
                var6 = 1914550117 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1771116738) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1874907563 ^ var6)) {
                int var10000 = 875273439 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1626145137
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1397766778 ^ var6)) {
                    var10000 = 1801369839 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var7 = 129431359 ^ 1785100009 ^ 1288327464;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 148277233) {
            var7 = 1216498859 ^ var7;
            Minecraft var1 = mc;
            Timer var3 = var1.timer;
            float var2 = 1.0F;
            var3.timerSpeed = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1287971499) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1287971499) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (305010712 ^ var7));

                int var12 = 1958336766 ^ var7;
                throw new RuntimeException("double");
            }

            var7 = 1962096162 ^ var7;
            C449 var4 = this;
            var4.onDisable();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -346205256) {
                var7 = 1147253138 ^ var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 148277233) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (421066585 ^ var7)) {
                int var10000 = 1138523251 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -346205256
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (198547284 ^ var7)) {
                    var10000 = 168457907 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -934224086
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (587988027 ^ var7)) {
                        var10000 = 1111697945 ^ var7;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f2824[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f2824[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f2824[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f2824[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f2824[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f2824[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f2824[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f2824[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f2824[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f2824[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f2824[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f2824[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f2824[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f2824[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f2824[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f2824[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f2824[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(-6236950756590048142L).nextInt();
        f2822 = -149474446 ^ var3;
    }

    public static String ofaqpodvmq(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m2839() {
        return new byte[]{
            48,
            73,
            113,
            21,
            120,
            115,
            119,
            67,
            106,
            1,
            9,
            19,
            58,
            24,
            59,
            40,
            104,
            127,
            124,
            58,
            21,
            17,
            42,
            26,
            1,
            80,
            69,
            24,
            110,
            33,
            36,
            82,
            8
        };
    }

    private static int m2840(int par0, int par1) {
        return par0 ^ par1;
    }
}
