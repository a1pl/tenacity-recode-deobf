package dev.tenacity.module.impl.misc;


import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.utils.player.ChatUtil;
import dev.tenacity.module.Module;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S29PacketSoundEffect;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class LightningTracker extends Module {
    private static int f363;
    private transient int f364;
    private static String f365 = ByteBuffer.wrap(m253()).asCharBuffer().toString();
    private static String[] f366 = new String[13];

    public LightningTracker() {
        super("LightningTracker", Category.MISC, "detects lightning");
        int var7 = 34188530 ^ 825396893;
        
        String var2 = "LightningTracker";
        Category var3 = Category.MISC;
        String var4 = "detects lightning";
        
        var7 = 1477616249 ^ var7;
        var7 = 327159082 ^ 1789492100 ^ Integer.parseInt("302053048");
        this.f364 = 519566137 ^ f363;
        var7 = m254(var7, 89205406);
        var7 = 1410266945 ^ var7;
    }


    public void onPacketReceiveEvent(ReceivePacketEvent par0) {
        int var37 = 1327015046 ^ 1802617970 ^ 1764310769;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1778577450) {
            var37 ^= 169092979;
            ReceivePacketEvent var2 = par0;
            Packet var7 = var2.getPacket();
            byte var8 = (byte)((var7 instanceof S29PacketSoundEffect) ? 1 : 0);
            if (var8 != (1196718454 ^ var37)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 983813042) {
                    var37 ^= 727429741;
                    ReceivePacketEvent var9 = par0;
                    Packet var10 = var9.getPacket();
                    S29PacketSoundEffect var11 = (S29PacketSoundEffect)var10;
                    S29PacketSoundEffect var6 = var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1618893019) {
                        var37 = 243278973 ^ var37;
                        S29PacketSoundEffect var12 = var6;
                        String var13 = var12.getSoundName();
                        String var3 = gaztyhykti(m251(), var37);
                        byte var14 = (byte)((var13.equals(var3)) ? 1 : 0);
                        if (var14 != (1653600102 ^ var37)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 343898931) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 343898931) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != (419317093 ^ var37));

                                int var46 = 1950436745 ^ var37;
                                throw new IOException("double");
                            }

                            var37 = 184841354 ^ var37;
                            String var15 = gaztyhykti(m252(), var37);
                            byte var17 = (byte)(1770757103 ^ var37);
                            Object[] var18 = new Object[var17];
                            byte var4 = (byte)(1770757100 ^ var37);
                            S29PacketSoundEffect var5 = var6;
                            double var21 = var5.getX();
                            int var23 = (int)var21;
                            Integer var24 = var23;
                            var18[var4] = var24;
                            byte var19 = (byte)(1770757101 ^ var37);
                            S29PacketSoundEffect var25 = var6;
                            double var26 = var25.getY();
                            int var28 = (int)var26;
                            Integer var29 = var28;
                            var18[var19] = var29;
                            byte var20 = (byte)(1770757102 ^ var37);
                            S29PacketSoundEffect var30 = var6;
                            double var31 = var30.getZ();
                            int var33 = (int)var31;
                            Integer var34 = var33;
                            var18[var20] = var34;
                            String var16 = String.format(var15, var18);
                            ChatUtil.print(var16);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1281154915) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1281154915) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != (2047010196 ^ var37));

                                int var45 = 1337116140 ^ var37;
                                throw new IllegalAccessException("double");
                            }

                            var37 = 1066681680 ^ var37;
                        } else {
                            var37 = 881865178 ^ var37;
                        }

                        return;
                    }
                }
            } else {
                label72:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var37)) {
                        case 171174912:
                            var37 = 290170826 ^ var37;
                            return;
                        case 408426699:
                        default:
                            break label72;
                        case 1629551146:
                            return;
                        case 1732161948:
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1778577450) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1682876531 ^ var37)) {
                int var10000 = 1860561434 ^ var37;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1618893019
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1702690948 ^ var37)) {
                    var10000 = 2112853545 ^ var37;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 983813042
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1287471044 ^ var37)) {
                        var10000 = 1390012811 ^ var37;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    static {
        f366[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f366[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f366[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f366[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f366[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f366[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f366[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f366[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f366[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f366[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f366[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f366[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f366[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(5385775375940957475L).nextInt();
        f363 = -59743484 ^ var3;
    }

    public static String gaztyhykti(byte[] par0, int par1) {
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
        String var29 = f365;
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
                byte[] var88 = var11;
                Charset var91 = StandardCharsets.UTF_16BE;
                return new String(var88, var91);
            }

            byte[] var34 = var11;
            int var67 = var12;
            byte var85 = var34[var67];
            byte[] var89 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var90 = var89[var92];
            int var86 = var85 ^ var90;
            byte var87 = (byte)var86;
            var34[var67] = var87;
            var12++;
        }
    }

    private static byte[] m251() {
        return new byte[]{0, 0, 0, 23, 0, 0, 0, 0};
    }

    private static byte[] m252() {
        return new byte[]{0, 0, 0, 34, 0, 0, 0, 23};
    }

    private static byte[] m253() {
        return new byte[]{
            49,
            87,
            53,
            94,
            54,
            82,
            48,
            88,
            48,
            87,
            49,
            88,
            53,
            71,
            54,
            30,
            48,
            70,
            48,
            87,
            49,
            87,
            53,
            71,
            54,
            88,
            48,
            84,
            48,
            64,
            49,
            24,
            53,
            71,
            54,
            88,
            48,
            68,
            48,
            92,
            49,
            82,
            53,
            86,
            54,
            66,
            49,
            123,
            55,
            89,
            55,
            82,
            55,
            89,
            48,
            68,
            49,
            89,
            55,
            89,
            55,
            91,
            55,
            86,
            48,
            16,
            49,
            83,
            55,
            85,
            55,
            65,
            55,
            84,
            48,
            83,
            49,
            67,
            55,
            85,
            55,
            81,
            55,
            17,
            48,
            81,
            49,
            67,
            55,
            16,
            55,
            29,
            55,
            20,
            48,
            67,
            49,
            27,
            55,
            16,
            55,
            16,
            55,
            66,
            48,
            28,
            49,
            23,
            55,
            21,
            55,
            70,
            55,
            24
        };
    }

    private static int m254(int par0, int par1) {
        return par1 ^ par0;
    }
}
