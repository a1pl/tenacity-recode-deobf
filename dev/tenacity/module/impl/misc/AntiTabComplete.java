package dev.tenacity.module.impl.misc;


import dev.tenacity.event.impl.network.ReceivePacketEvent;
import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.module.Module;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.server.S3APacketTabComplete;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class AntiTabComplete extends Module {
    private static int f529;
    private transient int f530;
    private static String[] f531 = new String[15];

    public AntiTabComplete() {
        super("AntiTabComplete", Category.MISC, "prevents you from tab completing");
        int var7 = 162192642 ^ 2055131566;
        
        String var2 = "AntiTabComplete";
        Category var3 = Category.MISC;
        String var4 = "prevents you from tab completing";
        
        var7 = m373(var7, 9541410);
        var7 = 200021682 ^ 1824802440 ^ Integer.parseInt("342739892");
        this.f530 = 976889943 ^ f529;
        var7 = 637926697 ^ var7;
        var7 = 286382242 ^ var7;
    }


    public void onPacketSendEvent(SendPacketEvent par0) {
        int var8 = 724660437 ^ 249190710 ^ 566070741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 582295984) {
            var8 ^= 280115822;
            SendPacketEvent var2 = par0;
            Packet var3 = var2.getPacket();
            byte var4 = (byte)((var3 instanceof C14PacketTabComplete) ? 1 : 0);
            if (var4 != (350527064 ^ var8)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1490750784) {
                    var8 ^= 1471548651;
                    SendPacketEvent var5 = par0;
                    var5.cancel();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 445945242) {
                        var8 = 2075836327 ^ var8;
                        return;
                    }
                }
            } else {
                label45:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var8)) {
                        case 142272046:
                            var8 = 739029836 ^ var8;
                            return;
                        case 806861708:
                        default:
                            break label45;
                        case 1050773563:
                            return;
                        case 1995356803:
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1490750784) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1327826598 ^ var8)) {
                int var10000 = 766405119 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 582295984
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (262184614 ^ var8)) {
                    var10000 = 689207163 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 445945242
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (224697747 ^ var8)) {
                        var10000 = 646716363 ^ var8;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }


    public void onPacketReceiveEvent(ReceivePacketEvent par0) {
        int var8 = 507386730 ^ 602240854 ^ 566070741;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -482930872) {
            var8 ^= 555505017;
            ReceivePacketEvent var2 = par0;
            Packet var3 = var2.getPacket();
            byte var4 = (byte)((var3 instanceof S3APacketTabComplete) ? 1 : 0);
            if (var4 == (1031451792 ^ var8)) {
                var8 = m373(var8, 1841185552);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -338320255) {
                var8 = 799821458 ^ var8;
                ReceivePacketEvent var5 = par0;
                var5.cancel();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1766338544) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1766338544) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1757199750 ^ var8));

                    int var14 = 1972289121 ^ var8;
                    throw new IllegalAccessException("double");
                }

                var8 = 1108479362 ^ var8;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -482930872) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1783092845 ^ var8)) {
                int var10000 = 591066159 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -338320255
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1026646140 ^ var8)) {
                    var10000 = 606504660 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -2044216318
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1865821914 ^ var8)) {
                        var10000 = 1130403497 ^ var8;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    static {
        f531[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f531[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f531[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f531[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f531[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f531[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f531[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f531[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f531[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f531[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f531[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f531[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f531[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f531[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f531[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(-6091433068378310589L).nextInt();
        f529 = -1704656305 ^ var3;
    }

    public static String lfjpokcytg(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m372() {
        return new byte[]{114, 85, 21, 90};
    }

    private static int m373(int par0, int par1) {
        return par1 ^ par0;
    }
}
