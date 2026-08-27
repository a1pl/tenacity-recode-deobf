package dev.tenacity.module.impl.misc;


import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.network.play.server.S2DPacketOpenWindow;
import net.minecraft.util.IChatComponent;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class AntiFreeze extends Module {
    private ModeSetting f2397;
    private static int f2398;
    private transient int f2399;
    private static String[] f2400 = new String[15];


    public void onPacketReceiveEvent(ReceivePacketEvent par0) {
        int var33;
        label213: {
            label212: {
                label225: {
                    var33 = 134089369 ^ 415023817 ^ 451164234;
                    label199:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 758612176) {
                        var33 ^= 1002356873;
                        ReceivePacketEvent var2 = par0;
                        Packet var4 = var2.getPacket();
                        byte var5 = (byte)((var4 instanceof S2DPacketOpenWindow) ? 1 : 0);
                        if (var5 != (1041772691 ^ var33)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -255753063) {
                                break label212;
                            }

                            var33 = 244529166 ^ var33;
                            ReceivePacketEvent var6 = par0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -2074589975) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -2074589975) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1614913829 ^ var33)) {
                                        int var44 = 288040000 ^ var33;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1791357638
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1654881771 ^ var33)) {
                                            var44 = 400301724 ^ var33;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }

                            var33 = 451968666 ^ var33;
                            Packet var7 = var6.getPacket();
                            S2DPacketOpenWindow var8 = (S2DPacketOpenWindow)var7;
                            IChatComponent var9 = var8.getWindowTitle();
                            String var10 = var9.getUnformattedText();
                            String var3 = hpamqqgifl(m2422(), m2419(), var33);
                            byte var11 = (byte)((var10.contains(var3)) ? 1 : 0);
                            if (var11 != (712734215 ^ var33)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1406906425) {
                                    var33 ^= 822896448;
                                    ReceivePacketEvent var12 = par0;
                                    var12.cancel();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -608662984) {
                                        break label213;
                                    }

                                    var33 = m2423(var33, 1238388960);

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var33) != 2383252) {
                                            throw null;
                                        }

                                        throw new RuntimeException();
                                    } catch (RuntimeException var34) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var33)) {
                                            case -1791357638:
                                                var33 = 1178544392 ^ var33;
                                                break;
                                            case 96407418:
                                                var33 = 1412401472 ^ var33;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1530706568) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                                case 132580089:
                                                default:
                                                    break label213;
                                                case 132603467:
                                                    var33 = 1921429739 ^ var33;
                                                    return;
                                                case 1225114126:
                                                    break;
                                                case 1715042427:
                                                    return;
                                            }
                                        }
                                    }
                                    break label225;
                                }
                                break label199;
                            }

                            label206:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                    case 38739670:
                                        var33 ^= 1459396073;
                                        break label206;
                                    case 52503329:
                                        break;
                                    case 989252206:
                                    default:
                                        break label212;
                                    case 1057587443:
                                        break label206;
                                }
                            }
                        } else {
                            var33 ^= 1117772669;
                        }

                        ReceivePacketEvent var13 = par0;
                        Packet var14 = var13.getPacket();
                        byte var15 = (byte)((var14 instanceof S02PacketChat) ? 1 : 0);
                        if (var15 != (2089282542 ^ var33)) {
                            label226: {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -465608845) {
                                    var33 ^= 942138748;
                                    ReceivePacketEvent var16 = par0;
                                    label179:
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 620786834) {
                                        var33 = 1630991323 ^ var33;
                                        Packet var17 = var16.getPacket();
                                        S02PacketChat var18 = (S02PacketChat)var17;
                                        IChatComponent var19 = var18.getChatComponent();
                                        String var20 = var19.getUnformattedText();
                                        String var28 = hpamqqgifl(m2421(), m2419(), var33);
                                        byte var21 = (byte)((var20.contains(var28)) ? 1 : 0);
                                        if (var21 == (630652233 ^ var33)) {
                                            var33 = m2423(var33, 1132995853);
                                            return;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 750250569) {
                                            break label226;
                                        }

                                        var33 = 239169674 ^ var33;
                                        AntiFreeze var22 = this;
                                        ModeSetting var23 = var22.f2397;
                                        String var29 = hpamqqgifl(m2420(), m2419(), var33);
                                        byte var24 = (byte)((var23.is(var29)) ? 1 : 0);
                                        if (var24 != (735546819 ^ var33)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1589407257) {
                                                break label179;
                                            }

                                            var33 ^= 456310822;
                                            Minecraft var25 = mc;
                                            EntityPlayerSP var26 = var25.thePlayer;
                                            double var30 = -999.0;
                                            var26.posY = var30;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -2027262167) {
                                                break label212;
                                            }

                                            var33 = 393695608 ^ var33;
                                        } else {
                                            var33 = 205885790 ^ var33;
                                        }

                                        ReceivePacketEvent var27 = par0;
                                        var27.cancel();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1016128745) {
                                            var33 = 1099744473 ^ var33;
                                            return;
                                        }
                                        break label226;
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -465608845) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1018668220 ^ var33)) {
                                        int var50 = 466948514 ^ var33;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1589407257
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (312237194 ^ var33)) {
                                            var50 = 380486921 ^ var33;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 620786834
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (156822622 ^ var33)) {
                                                var50 = 724438000 ^ var33;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1016128745) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (40532347 ^ var33)) {
                                    int var53 = 58796658 ^ var33;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 750250569
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (100467567 ^ var33)) {
                                        var53 = 1537368552 ^ var33;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var33)) {
                                case 21439898:
                                    var33 = 446247850 ^ var33;
                                    return;
                                case 425622191:
                                    break;
                                case 1901998554:
                                default:
                                    break label225;
                                case 1973735727:
                                    return;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1406906425) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1068112937 ^ var33)) {
                            int var10000 = 1434197370 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 758612176
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (948356705 ^ var33)) {
                                var10000 = 103635750 ^ var33;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 96407418) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (850501148 ^ var33)) {
                        int var46 = 946700277 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1530706568
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (452183863 ^ var33)) {
                            var46 = 1811493660 ^ var33;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -255753063) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (933373223 ^ var33)) {
                    int var48 = 90104036 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -2027262167
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (586301759 ^ var33)) {
                        var48 = 1757693773 ^ var33;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -608662984) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (844155584 ^ var33));

        int var43 = 814871292 ^ var33;
        throw new IOException("double");
    }

    public AntiFreeze() {
        super("AntiFreeze", Category.MISC, "prevents server plugins from freezing you");
        int var17 = 84374307 ^ 799110700;
        
        String var2 = "AntiFreeze";
        Category var3 = Category.MISC;
        String var4 = "prevents server plugins from freezing you";
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                case 44139371:
                    var17 = 470392094 ^ var17;
                case 1540828278:
                    var17 = 1309021485 ^ 1543522564 ^ Integer.parseInt("615105592");
                    this.f2399 = 1734544318 ^ f2398;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                            case 166985743:
                                var17 ^= 948339373;
                                break label25;
                            case 453161749:
                                break;
                            case 2086234991:
                            default:
                                throw new IllegalAccessException();
                            case 2134614252:
                                break label25;
                        }
                    }
                case 548945820:
                    break;
                case 1372716279:
                default:
                    throw new IllegalAccessException();
            }
        }

        var17 = 733832545 ^ var17;
        AntiFreeze var9 = this;
        String var11 = "Mode";
        String var5 = "Normal";
        byte var6 = 2;
        String[] var12 = new String[var6];
        byte var7 = 0;
        String var8 = "Normal";
        var12[var7] = var8;
        byte var13 = 1;
        String var14 = "Teleport";
        var12[var13] = var14;
        ModeSetting var10 = new ModeSetting(var11, var5, var12);
        var9.f2397 = var10;
        var17 = 881256681 ^ var17;
    }

    static {
        f2400[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f2400[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f2400[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f2400[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f2400[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f2400[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f2400[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f2400[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f2400[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f2400[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f2400[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f2400[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f2400[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f2400[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f2400[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(6696146854085122339L).nextInt();
        f2398 = 949111222 ^ var3;
    }

    public static String hpamqqgifl(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m2419() {
        return new byte[]{
            113,
            110,
            77,
            70,
            27,
            9,
            83,
            119,
            115,
            91,
            99,
            105,
            89,
            41,
            127,
            73,
            78,
            11,
            16,
            9,
            77,
            91,
            87,
            72,
            57,
            43,
            96,
            123,
            107,
            107,
            87,
            66,
            66,
            8,
            7,
            110,
            60,
            107,
            101,
            26,
            4,
            30,
            116,
            90,
            28,
            4,
            7,
            32,
            93,
            49,
            65,
            54,
            5,
            19,
            58,
            123,
            98,
            37,
            121,
            109,
            16,
            67,
            104,
            42,
            45,
            116,
            51,
            27,
            1,
            88,
            17,
            88,
            17,
            54,
            5,
            10,
            124,
            99,
            91,
            87,
            61,
            108,
            31,
            44,
            93,
            9,
            63,
            85,
            61,
            77,
            101,
            77,
            89,
            68,
            81,
            65,
            72,
            121,
            28,
            8,
            117,
            10,
            23,
            91,
            55,
            49,
            55,
            113,
            82,
            125,
            23
        };
    }

    private static byte[] m2420() {
        return new byte[]{-72, -94, 120, 39, 47, 90, 107, 42, 74, 9, 80, 44, 108, 114, 73, 3, 127, 70};
    }

    private static byte[] m2421() {
        return new byte[]{-71, -94, 125, 22, 46, 73, 97, 43, 64, 23, 80, 60, 111, 114};
    }

    private static byte[] m2422() {
        return new byte[]{-72, -96, 127, 23, 40, 79, 97, 41, 70, 22, 82, 62, 110, 116};
    }

    private static int m2423(int par0, int par1) {
        return par0 ^ par1;
    }
}
