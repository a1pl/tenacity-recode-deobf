package dev.tenacity;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.IChatComponent;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class C343 extends C73 {
    private static int f2178;
    private transient int f2179;
    private static String f2180 = ByteBuffer.wrap(m2196()).asCharBuffer().toString();
    private static String[] f2181 = new String[15];

    @Override
    public void onPacketReceiveEvent(C39 par0) {
        int var66;
        label172: {
            label169: {
                label152: {
                    var66 = 5961271 ^ 1379134685 ^ 1349195358;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 269510048) {
                        var66 ^= 613439648;
                        C39 var2 = par0;
                        Packet var9 = var2.getPacket();
                        byte var10 = var9 instanceof S02PacketChat;
                        if (var10 == (647123988 ^ var66)) {
                            var66 = m2197(var66, 1802413666);
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 882024609) {
                            var66 ^= 343676447;
                            Minecraft var11 = mc;
                            EntityPlayerSP var12 = var11.thePlayer;
                            if (var12 == null) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var66)) {
                                        case 44936475:
                                            var66 = 2131931261 ^ var66;
                                            return;
                                        case 1027223504:
                                            return;
                                        case 1387165534:
                                        default:
                                            break label152;
                                        case 1704573702:
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -1754132391) {
                                break label169;
                            }

                            var66 ^= 1301234140;
                            C39 var13 = par0;
                            Packet var14 = var13.getPacket();
                            S02PacketChat var15 = (S02PacketChat)var14;
                            S02PacketChat var7 = var15;
                            label145:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -83353925) {
                                var66 ^= 2090362320;
                                S02PacketChat var16 = var7;
                                IChatComponent var17 = var16.getChatComponent();
                                String var18 = var17.getUnformattedText();
                                String var8 = var18;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 533409848) {
                                    break label172;
                                }

                                var66 ^= 1255091691;
                                String var19 = var8;
                                String var3 = uzyjxjxpfl(m2195(), var66);
                                byte var20 = var19.contains(var3);
                                if (var20 == (1228295148 ^ var66)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 1236426594) {
                                        break label172;
                                    }

                                    var66 ^= 352191978;
                                    String var21 = var8;
                                    String var33 = uzyjxjxpfl(m2193(), var66);
                                    byte var22 = var21.contains(var33);
                                    if (var22 == (1573408262 ^ var66)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var66)) {
                                                case 68744188:
                                                    return;
                                                case 95701731:
                                                    var66 = 271891568 ^ var66;
                                                    return;
                                                case 443270568:
                                                    break;
                                                case 1231515933:
                                                default:
                                                    break label145;
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -297635790) {
                                        break label172;
                                    }

                                    var66 ^= 1286180276;
                                } else {
                                    var66 = m2197(var66, 1482131550);
                                }

                                Minecraft var23 = mc;
                                EntityPlayerSP var24 = var23.thePlayer;
                                Minecraft var34 = mc;
                                EntityPlayerSP var35 = var34.thePlayer;
                                double var36 = var35.posX;
                                Minecraft var4 = mc;
                                EntityPlayerSP var44 = var4.thePlayer;
                                double var45 = var44.posY;
                                double var5 = 6.0;
                                double var47 = var45 - var5;
                                Minecraft var55 = mc;
                                EntityPlayerSP var56 = var55.thePlayer;
                                double var57 = var56.posZ;
                                var24.setPosition(var36, var47, var57);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1962009200) {
                                    var66 ^= 66239827;
                                    Minecraft var25 = mc;
                                    EntityPlayerSP var26 = var25.thePlayer;
                                    String var38 = uzyjxjxpfl(m2194(), var66);
                                    var26.sendChatMessage(var38);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1801718008) {
                                        var66 ^= 1203398595;
                                        Minecraft var27 = mc;
                                        EntityPlayerSP var28 = var27.thePlayer;
                                        int var29 = var28.ticksExisted;
                                        byte var39 = (byte)(1428756768 ^ var66);
                                        int var30 = var29 % var39;
                                        if (var30 != (1428756770 ^ var66)) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var66)) {
                                                    case 83883416:
                                                        var66 = 416672596 ^ var66;
                                                        return;
                                                    case 521630723:
                                                        break;
                                                    case 1149907478:
                                                        return;
                                                    case 1748780416:
                                                    default:
                                                        break label169;
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1454847726) {
                                            var66 ^= 1471834362;
                                            Minecraft var31 = mc;
                                            EntityPlayerSP var32 = var31.thePlayer;
                                            Minecraft var40 = mc;
                                            EntityPlayerSP var41 = var40.thePlayer;
                                            double var42 = var41.posX;
                                            Minecraft var49 = mc;
                                            EntityPlayerSP var50 = var49.thePlayer;
                                            double var51 = var50.posY;
                                            double var59 = 6.0;
                                            double var53 = var51 + var59;
                                            Minecraft var61 = mc;
                                            EntityPlayerSP var62 = var61.thePlayer;
                                            double var63 = var62.posZ;
                                            var32.setPosition(var42, var53, var63);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 345738944) {
                                                var66 = 1332708270 ^ var66;
                                                return;
                                            }
                                            break label152;
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -1801718008) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1584760512 ^ var66)) {
                            int var10000 = 254849707 ^ var66;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1454847726
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (629573795 ^ var66)) {
                                var10000 = 167362672 ^ var66;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -83353925
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (322136706 ^ var66)) {
                                    var10000 = 1244038404 ^ var66;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -1962009200
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (1873537429 ^ var66)) {
                                        var10000 = 467118349 ^ var66;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 269510048
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (312396503 ^ var66)) {
                                            var10000 = 1571297517 ^ var66;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 882024609
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (196631139 ^ var66)) {
                                                var10000 = 1071150666 ^ var66;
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
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 345738944) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (1491812178 ^ var66));

                int var82 = 1502295113 ^ var66;
                throw new RuntimeException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != -1754132391) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != (1023219128 ^ var66));

            int var81 = 52934441 ^ var66;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) != 1236426594) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (28367190 ^ var66)) {
                int var77 = 305950332 ^ var66;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 533409848
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (170029201 ^ var66)) {
                    var77 = 1503988354 ^ var66;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == 1877447602
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (887155159 ^ var66)) {
                        var77 = 1997736430 ^ var66;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == -297635790
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var66) == (250728542 ^ var66)) {
                            var77 = 1264882436 ^ var66;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }
        }
    }

    public C343() {
        super("TPAKiller", C16.EXPLOIT, "Suffocates people who /tpa to you");
        int var7 = 575511281 ^ 1808939211;
        
        String var2 = "TPAKiller";
        C16 var3 = C16.EXPLOIT;
        String var4 = "Suffocates people who /tpa to you";
        

        label25:
        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                case 245695439:
                    var7 = 1049713895 ^ var7;
                case 1340849567:
                    var7 = 262632417 ^ 352654532 ^ Integer.parseInt("1840028152");
                    this.f2179 = 1184009384 ^ f2178;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                            case 112032450:
                                var7 ^= 2019658210;
                            case 669716815:
                                break label25;
                            case 1419864024:
                                break;
                            case 1788985806:
                            default:
                                throw new IllegalAccessException();
                        }
                    }
                case 437509367:
                default:
                    throw new IllegalAccessException();
                case 581780424:
            }
        }

        var7 = 1497323812 ^ var7;
    }

    static {
        f2181[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f2181[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f2181[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f2181[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f2181[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f2181[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f2181[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f2181[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f2181[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f2181[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f2181[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f2181[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f2181[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f2181[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f2181[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(2592179738345073935L).nextInt();
        f2178 = -752262339 ^ var3;
    }

    public static String uzyjxjxpfl(byte[] par0, int par1) {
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
        String var29 = f2180;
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

    private static byte[] m2193() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, 0};
    }

    private static byte[] m2194() {
        return new byte[]{0, 0, 0, 11, 0, 0, 0, 7};
    }

    private static byte[] m2195() {
        return new byte[]{0, 0, 0, 3, 0, 0, 0, 18};
    }

    private static byte[] m2196() {
        return new byte[]{
            49,
            71,
            55,
            86,
            52,
            65,
            56,
            71,
            54,
            87,
            49,
            70,
            55,
            71,
            51,
            30,
            49,
            66,
            53,
            70,
            49,
            87,
            49,
            19,
            49,
            80,
            54,
            86,
            54,
            82,
            54,
            84,
            51,
            65,
            49,
            66,
            49,
            70,
            50,
            72,
            50,
            88
        };
    }

    private static int m2197(int par0, int par1) {
        return par1 ^ par0;
    }
}
